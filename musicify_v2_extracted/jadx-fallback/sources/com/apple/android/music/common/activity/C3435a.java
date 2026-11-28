package com.apple.android.music.common.activity;

/* JADX INFO: renamed from: com.apple.android.music.common.activity.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3435a implements androidx.lifecycle.InterfaceC2910h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.activity.C3437c f41302a;

    public C3435a(com.apple.android.music.common.activity.C3437c r1) {
            r0 = this;
            r0.<init>()
            r0.f41302a = r1
            return
    }

    @Override // androidx.lifecycle.InterfaceC2910h
    public final void onPause(androidx.lifecycle.C r3) {
            r2 = this;
            com.apple.android.music.common.activity.c r3 = r2.f41302a
            java.lang.ref.WeakReference<android.view.View> r0 = r3.f41307c
            java.lang.Object r0 = r0.get()
            android.view.View r0 = (android.view.View) r0
            if (r0 == 0) goto L17
            android.view.ViewTreeObserver r0 = r0.getViewTreeObserver()
            if (r0 == 0) goto L17
            com.apple.android.music.common.activity.b r1 = r3.f41308d
            r0.removeOnGlobalLayoutListener(r1)
        L17:
            androidx.lifecycle.C r3 = r3.f41305a
            androidx.lifecycle.u r3 = r3.getLifecycle()
            r3.d(r2)
            return
    }
}
