package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class K implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38761a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ android.view.View f38762b;

    public /* synthetic */ K(android.view.View r1, int r2) {
            r0 = this;
            r0.f38761a = r2
            r0.f38762b = r1
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r2 = this;
            int r0 = r2.f38761a
            switch(r0) {
                case 0: goto L18;
                default: goto L5;
            }
        L5:
            android.view.View r2 = r2.f38762b
            android.content.Context r0 = r2.getContext()
            java.lang.String r1 = "input_method"
            java.lang.Object r0 = r0.getSystemService(r1)
            android.view.inputmethod.InputMethodManager r0 = (android.view.inputmethod.InputMethodManager) r0
            r1 = 0
            r0.showSoftInput(r2, r1)
            return
        L18:
            android.view.View r2 = r2.f38762b
            android.widget.CompoundButton r2 = (android.widget.CompoundButton) r2
            com.apple.android.music.collection.mediaapi.fragment.ManageCollabEpoxyController.g(r2)
            return
    }
}
