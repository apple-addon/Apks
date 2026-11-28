package com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class d implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41748a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f41749b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f41750c;

    public /* synthetic */ d(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f41748a = r2
            r0.f41749b = r1
            r0.f41750c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r4) {
            r3 = this;
            int r0 = r3.f41748a
            switch(r0) {
                case 0: goto L3a;
                case 1: goto L1c;
                default: goto L5;
            }
        L5:
            java.lang.Throwable r4 = (java.lang.Throwable) r4
            java.lang.Object r4 = r3.f41749b
            w0.n4 r4 = (p446w0.C6461n4) r4
            boolean r4 = r4.d()
            if (r4 != 0) goto L19
            r4 = 0
            java.lang.Object r3 = r3.f41750c
            com.apple.android.music.player2.FullScreenVideoViewModel r3 = (com.apple.android.music.player2.FullScreenVideoViewModel) r3
            r3.setShowBottomSheet(r4)
        L19:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L1c:
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r0 = r4.booleanValue()
            java.lang.Object r1 = r3.f41750c
            z0.t0 r1 = (p506z0.InterfaceC7000t0) r1
            r1.setValue(r4)
            java.lang.Object r3 = r3.f41749b
            com.apple.android.music.library.model.LibrarySections r3 = (com.apple.android.music.library.model.LibrarySections) r3
            r3.setEnabled(r0)
            com.apple.android.music.library.model.LibrarySections r4 = com.apple.android.music.library.model.LibrarySections.DOWNLOADED
            if (r3 != r4) goto L37
            p202ja.Y.s()
        L37:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L3a:
            java.lang.Integer r4 = (java.lang.Integer) r4
            java.lang.Object r0 = r3.f41750c
            androidx.lifecycle.d0 r0 = (androidx.lifecycle.d0) r0
            java.lang.Object r1 = r0.getValue()
            com.apple.android.music.common.MainActivityViewModel r1 = (com.apple.android.music.common.MainActivityViewModel) r1
            androidx.lifecycle.MutableLiveData r1 = r1.getLiveNavBarHeight()
            java.lang.Object r1 = r1.getValue()
            java.lang.Integer r1 = (java.lang.Integer) r1
            r2 = 0
            if (r1 == 0) goto L58
            int r1 = r1.intValue()
            goto L59
        L58:
            r1 = r2
        L59:
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.common.MainActivityViewModel r0 = (com.apple.android.music.common.MainActivityViewModel) r0
            androidx.lifecycle.MutableLiveData r0 = r0.getLiveNavTabsHeight()
            java.lang.Object r0 = r0.getValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L6f
            int r2 = r0.intValue()
        L6f:
            int r1 = r1 + r2
            kotlin.jvm.internal.l.d(r4)
            int r4 = r4.intValue()
            int r4 = r4 + r1
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            java.lang.Object r3 = r3.f41749b
            androidx.lifecycle.MediatorLiveData r3 = (androidx.lifecycle.MediatorLiveData) r3
            com.apple.android.music.utils.ExtensionsKt.x(r3, r4)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
