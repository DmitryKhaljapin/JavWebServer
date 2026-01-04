function log(event) {
    const modalOverlay = document.createElement('div');
    modalOverlay.classList.add("modal-overlay");

    const modal = document.createElement('div');
    modal.classList.add("modal");

    const button = document.createElement('button');
    button.classList.add('modal-close');
    button.innerHTML = '&times;';
    button.addEventListener('click', () => modalOverlay.remove());

    const text = document.createElement('h3');
    text.textContent = event.target.textContent;

    modal.append(button);
    modal.append(text);

    modalOverlay.append(modal);

    console.log(event.target.textContent);
    document.body.append(modalOverlay);
}

const listItems = document.querySelectorAll("li");

Array.from(listItems).forEach(item => item.addEventListener('click', log));