/**
 * RentFinder — app.js
 * Persists "Reached Out" checkbox state in localStorage per listing ID.
 * State survives page reloads and navigation within the same browser.
 */

const STORAGE_PREFIX = 'rentfinder_reachout_';

function getReachoutState(listingId) {
    return localStorage.getItem(STORAGE_PREFIX + listingId) === 'true';
}

function setReachoutState(listingId, checked) {
    if (checked) {
        localStorage.setItem(STORAGE_PREFIX + listingId, 'true');
    } else {
        localStorage.removeItem(STORAGE_PREFIX + listingId);
    }
}

document.addEventListener('DOMContentLoaded', () => {

    // --- Dark mode toggle ---
    const toggle = document.getElementById('themeToggle');
    if (toggle) {
        toggle.addEventListener('click', () => {
            const html = document.documentElement;
            const current = html.getAttribute('data-bs-theme');
            const next = current === 'dark' ? 'light' : 'dark';
            html.setAttribute('data-bs-theme', next);
            localStorage.setItem('rf-theme', next);
        });
    }

    // --- Reachout checkbox persistence ---
    document.querySelectorAll('.reachout-check').forEach(cb => {
        const listingId = cb.dataset.listingId;
        if (!listingId) return;

        cb.checked = getReachoutState(listingId);
        updateLabelStyle(cb);

        cb.addEventListener('change', () => {
            setReachoutState(listingId, cb.checked);
            updateLabelStyle(cb);
        });
    });

    // --- Mobile expand/collapse for card details ---
    document.querySelectorAll('.mobile-expand-btn').forEach(btn => {
        btn.addEventListener('click', (e) => {
            e.preventDefault();
            e.stopPropagation();

            const card = btn.closest('.listing-card');
            const isOpen = card.classList.toggle('details-open');

            // Update button label
            const label = btn.querySelector('.expand-label');
            if (label) label.textContent = isOpen ? 'Hide details' : 'Show details';
        });
    });
});

function updateLabelStyle(cb) {
    const label = cb.nextElementSibling;
    if (!label) return;
    if (cb.checked) {
        label.classList.add('fw-bold');
    } else {
        label.classList.remove('fw-bold');
    }
}
