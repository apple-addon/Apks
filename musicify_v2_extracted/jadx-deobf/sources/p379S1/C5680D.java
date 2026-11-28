package p379S1;

import android.window.OnBackInvokedDispatcher;

/* JADX INFO: renamed from: S1.D */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5680D {
    /* JADX INFO: renamed from: a */
    public static final void m8273a(C5688L c5688l, C5679C c5679c) {
        OnBackInvokedDispatcher onBackInvokedDispatcherFindOnBackInvokedDispatcher;
        if (c5679c == null || (onBackInvokedDispatcherFindOnBackInvokedDispatcher = c5688l.findOnBackInvokedDispatcher()) == null) {
            return;
        }
        onBackInvokedDispatcherFindOnBackInvokedDispatcher.registerOnBackInvokedCallback(1000000, c5679c);
    }

    /* JADX INFO: renamed from: b */
    public static final void m8274b(C5688L c5688l, C5679C c5679c) {
        OnBackInvokedDispatcher onBackInvokedDispatcherFindOnBackInvokedDispatcher;
        if (c5679c == null || (onBackInvokedDispatcherFindOnBackInvokedDispatcher = c5688l.findOnBackInvokedDispatcher()) == null) {
            return;
        }
        onBackInvokedDispatcherFindOnBackInvokedDispatcher.unregisterOnBackInvokedCallback(c5679c);
    }
}
