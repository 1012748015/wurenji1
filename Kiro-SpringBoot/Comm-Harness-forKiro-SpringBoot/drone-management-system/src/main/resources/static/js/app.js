/**
 * 无人机管理系统 - 主JavaScript文件
 */

$(document).ready(function () {
    // 初始化工具提示
    $('[data-toggle="tooltip"]').tooltip();

    // 初始化弹出框
    $('[data-toggle="popover"]').popover();

    // 表单验证增强
    enhanceFormValidation();

    // AJAX全局配置
    configureAjax();

    // 页面加载动画
    pageLoadAnimation();
});

/**
 * 表单验证增强
 */
function enhanceFormValidation() {
    // 为必填字段添加星号
    $('form').find('input[required], select[required], textarea[required]').each(function () {
        var $label = $('label[for="' + $(this).attr('id') + '"]');
        if ($label.length) {
            $label.append('<span class="text-danger"> *</span>');
        }
    });

    // 实时验证
    $('form input, form select, form textarea').on('blur', function () {
        validateField($(this));
    });

    // 表单提交前验证
    $('form').on('submit', function (e) {
        if (!validateForm($(this))) {
            e.preventDefault();
            showFormErrors($(this));
        }
    });
}

/**
 * 验证单个字段
 */
function validateField($field) {
    var value = $field.val();
    var isValid = true;
    var errorMessage = '';

    // 必填验证
    if ($field.attr('required') && !value.trim()) {
        isValid = false;
        errorMessage = '此字段为必填项';
    }

    // 邮箱验证
    if ($field.attr('type') === 'email' && value) {
        var emailRegex = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
        if (!emailRegex.test(value)) {
            isValid = false;
            errorMessage = '请输入有效的邮箱地址';
        }
    }

    // 数字验证
    if ($field.attr('type') === 'number' && value) {
        if (isNaN(value)) {
            isValid = false;
            errorMessage = '请输入有效的数字';
        }
    }

    // 最大长度验证
    if ($field.attr('maxlength') && value.length > parseInt($field.attr('maxlength'))) {
        isValid = false;
        errorMessage = '长度不能超过' + $field.attr('maxlength') + '个字符';
    }

    // 显示验证结果
    var $formGroup = $field.closest('.form-group');
    if (!isValid) {
        $formGroup.addClass('has-error');
        var $errorSpan = $formGroup.find('.help-block');
        if ($errorSpan.length === 0) {
            $errorSpan = $('<span class="help-block text-danger"></span>');
            $formGroup.append($errorSpan);
        }
        $errorSpan.text(errorMessage);
    } else {
        $formGroup.removeClass('has-error');
        $formGroup.find('.help-block').remove();
        $formGroup.addClass('has-success');
    }

    return isValid;
}

/**
 * 验证整个表单
 */
function validateForm($form) {
    var isValid = true;

    $form.find('input[required], select[required], textarea[required]').each(function () {
        if (!validateField($(this))) {
            isValid = false;
        }
    });

    return isValid;
}

/**
 * 显示表单错误
 */
function showFormErrors($form) {
    // 滚动到第一个错误字段
    var $firstError = $form.find('.has-error').first();
    if ($firstError.length) {
        $('html, body').animate({
            scrollTop: $firstError.offset().top - 100
        }, 500);
    }

    // 显示错误提示
    showAlert('请检查表单中的错误字段', 'danger');
}

/**
 * AJAX全局配置
 */
function configureAjax() {
    // 设置CSRF令牌
    var token = $('meta[name="_csrf"]').attr('content');
    var header = $('meta[name="_csrf_header"]').attr('content');

    if (token && header) {
        $.ajaxSetup({
            beforeSend: function (xhr) {
                xhr.setRequestHeader(header, token);
            }
        });
    }

    // AJAX错误处理
    $(document).ajaxError(function (event, jqxhr, settings, thrownError) {
        console.error('AJAX请求失败:', settings.url, thrownError);

        var errorMessage = '请求失败，请稍后重试';
        if (jqxhr.responseJSON && jqxhr.responseJSON.message) {
            errorMessage = jqxhr.responseJSON.message;
        } else if (jqxhr.status === 0) {
            errorMessage = '网络连接失败，请检查网络设置';
        } else if (jqxhr.status === 403) {
            errorMessage = '权限不足，无法执行此操作';
        } else if (jqxhr.status === 404) {
            errorMessage = '请求的资源不存在';
        } else if (jqxhr.status === 500) {
            errorMessage = '服务器内部错误';
        }

        showAlert(errorMessage, 'danger');
    });
}

/**
 * 显示提示消息
 */
function showAlert(message, type) {
    var alertClass = 'alert-' + (type || 'info');
    var $alert = $('<div class="alert ' + alertClass + ' alert-dismissible fade in" role="alert">' +
        '<button type="button" class="close" data-dismiss="alert" aria-label="Close">' +
        '<span aria-hidden="true">&times;</span></button>' +
        '<i class="fa fa-info-circle"></i> ' + message + '</div>');

    // 添加到页面顶部
    $('.container').prepend($alert);

    // 5秒后自动消失
    setTimeout(function () {
        $alert.alert('close');
    }, 5000);
}

/**
 * 页面加载动画
 */
function pageLoadAnimation() {
    // 添加淡入效果
    $('.fade-in').hide().fadeIn(500);

    // 表格行悬停效果
    $('table tbody tr').hover(
        function () {
            $(this).addClass('active');
        },
        function () {
            $(this).removeClass('active');
        }
    );
}

/**
 * 加载数据
 */
function loadData(url, callback) {
    $.ajax({
        url: url,
        type: 'GET',
        dataType: 'json',
        success: function (data) {
            if (callback && typeof callback === 'function') {
                callback(data);
            }
        },
        error: function (xhr, status, error) {
            console.error('数据加载失败:', error);
            showAlert('数据加载失败: ' + error, 'danger');
        }
    });
}

/**
 * 提交表单数据
 */
function submitForm(url, data, callback) {
    $.ajax({
        url: url,
        type: 'POST',
        contentType: 'application/json',
        data: JSON.stringify(data),
        success: function (response) {
            if (callback && typeof callback === 'function') {
                callback(response);
            }
        },
        error: function (xhr, status, error) {
            console.error('表单提交失败:', error);
            showAlert('表单提交失败: ' + error, 'danger');
        }
    });
}

/**
 * 检查无人机序列号是否可用
 */
function checkDroneSnAvailability(droneSn, excludeId, callback) {
    var url = '/drone/checkDroneSn?droneSn=' + encodeURIComponent(droneSn);
    if (excludeId) {
        url += '&excludeId=' + excludeId;
    }

    loadData(url, function (data) {
        if (callback && typeof callback === 'function') {
            callback(data.available, data.message);
        }
    });
}

/**
 * 生成AI属性
 */
function generateAiProperties(droneData, callback) {
    submitForm('/drone/generateAiProperties', droneData, function (response) {
        if (callback && typeof callback === 'function') {
            callback(response.success, response.aiProperties);
        }
    });
}

/**
 * 格式化日期
 */
function formatDate(date, format) {
    if (!date) return '';

    var d = new Date(date);
    var year = d.getFullYear();
    var month = ('0' + (d.getMonth() + 1)).slice(-2);
    var day = ('0' + d.getDate()).slice(-2);
    var hours = ('0' + d.getHours()).slice(-2);
    var minutes = ('0' + d.getMinutes()).slice(-2);
    var seconds = ('0' + d.getSeconds()).slice(-2);

    format = format || 'yyyy-MM-dd HH:mm:ss';

    return format
        .replace('yyyy', year)
        .replace('MM', month)
        .replace('dd', day)
        .replace('HH', hours)
        .replace('mm', minutes)
        .replace('ss', seconds);
}

/**
 * 防抖函数
 */
function debounce(func, wait) {
    var timeout;
    return function () {
        var context = this;
        var args = arguments;
        clearTimeout(timeout);
        timeout = setTimeout(function () {
            func.apply(context, args);
        }, wait);
    };
}

/**
 * 节流函数
 */
function throttle(func, limit) {
    var inThrottle;
    return function () {
        var args = arguments;
        var context = this;
        if (!inThrottle) {
            func.apply(context, args);
            inThrottle = true;
            setTimeout(function () {
                inThrottle = false;
            }, limit);
        }
    };
}