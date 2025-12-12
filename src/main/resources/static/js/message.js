/**
 * 留言板交互功能
 */

// 字符限制
const MAX_LENGTH = 500;

// DOM Ready
document.addEventListener('DOMContentLoaded', function () {
    initMessageForm();
});

/**
 * 初始化留言表单
 */
function initMessageForm() {
    const textarea = document.querySelector('.message-input');
    const form = document.querySelector('.message-form');

    if (textarea) {
        // 创建字符计数器
        const counter = document.createElement('div');
        counter.className = 'char-counter';
        counter.textContent = `0/${MAX_LENGTH}`;
        textarea.parentElement.appendChild(counter);

        // 监听输入
        textarea.addEventListener('input', function () {
            updateCharCounter(textarea, counter);
        });

        // 初始化计数
        updateCharCounter(textarea, counter);
    }

    if (form) {
        // 表单提交处理
        form.addEventListener('submit', function (e) {
            const submitBtn = form.querySelector('.message-submit');
            if (submitBtn) {
                submitBtn.disabled = true;
                submitBtn.textContent = '发表中...';
            }
        });
    }
}

/**
 * 更新字符计数器
 */
function updateCharCounter(textarea, counter) {
    const length = textarea.value.length;
    counter.textContent = `${length}/${MAX_LENGTH}`;

    // 根据长度变化颜色
    counter.classList.remove('warning', 'error');
    if (length > MAX_LENGTH * 0.9) {
        counter.classList.add('warning');
    }
    if (length >= MAX_LENGTH) {
        counter.classList.add('error');
    }
}

/**
 * 编辑留言
 */
function editMessage(id, content) {
    const newContent = prompt('修改留言内容：', content);

    if (newContent === null) {
        return; // 用户取消
    }

    if (newContent.trim() === '') {
        alert('留言内容不能为空');
        return;
    }

    if (newContent.length > MAX_LENGTH) {
        alert(`留言内容不能超过${MAX_LENGTH}个字符`);
        return;
    }

    if (newContent === content) {
        return; // 内容未改变
    }

    // 创建并提交表单
    const form = document.createElement('form');
    form.method = 'POST';
    form.action = '/message/edit';

    const idInput = document.createElement('input');
    idInput.type = 'hidden';
    idInput.name = 'id';
    idInput.value = id;

    const contentInput = document.createElement('input');
    contentInput.type = 'hidden';
    contentInput.name = 'content';
    contentInput.value = newContent;

    form.appendChild(idInput);
    form.appendChild(contentInput);
    document.body.appendChild(form);
    form.submit();
}
