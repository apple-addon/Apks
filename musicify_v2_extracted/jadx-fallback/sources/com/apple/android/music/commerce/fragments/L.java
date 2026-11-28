package com.apple.android.music.commerce.fragments;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class L implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40087a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f40088b;

    public /* synthetic */ L(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f40087a = r2
            r0.f40088b = r1
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r3 = this;
            java.lang.Object r0 = r3.f40088b
            int r3 = r3.f40087a
            switch(r3) {
                case 0: goto L1a;
                case 1: goto L11;
                default: goto L7;
            }
        L7:
            g0.b r0 = (p132g0.C4984b) r0
            android.view.ActionMode r3 = r0.f58399h
            if (r3 == 0) goto L10
            r3.finish()
        L10:
            return
        L11:
            com.apple.android.music.common.SwipingAddDownloadStateButton r0 = (com.apple.android.music.common.SwipingAddDownloadStateButton) r0
            int r3 = com.apple.android.music.common.SwipingAddDownloadStateButton.f40662L
            r3 = 0
            r0.p(r3)
            return
        L1a:
            com.apple.android.music.commerce.fragments.StorePageFragment r0 = (com.apple.android.music.commerce.fragments.StorePageFragment) r0
            com.apple.android.music.commerce.WebViewModel r3 = r0.A1()
            java.lang.String r3 = r3.getCurrentlyLoadedUrl()
            com.apple.android.music.commerce.WebViewModel r1 = r0.A1()
            android.os.Bundle r1 = r1.getRemoveButtonForUrl(r3)
            if (r1 == 0) goto L32
            r2 = 2
            r0.u1(r2, r1)
        L32:
            com.apple.android.music.commerce.WebViewModel r1 = r0.A1()
            android.os.Bundle r3 = r1.getCreateButtonForUrl(r3)
            if (r3 == 0) goto L41
            r1 = 1
            r0.u1(r1, r3)
            goto L4a
        L41:
            androidx.appcompat.widget.Toolbar r3 = r0.f40142h
            if (r3 == 0) goto L4a
            r0 = 8
            r3.setVisibility(r0)
        L4a:
            return
    }
}
