package com.apple.android.music.common;

/* JADX INFO: renamed from: com.apple.android.music.common.o0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3483o0 extends kotlin.jvm.internal.n implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41679a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f41680b;

    public /* synthetic */ C3483o0(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f41679a = r2
            r0.f41680b = r1
            r1 = 0
            r0.<init>(r1)
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r2 = this;
            int r0 = r2.f41679a
            switch(r0) {
                case 0: goto L23;
                case 1: goto L16;
                default: goto L5;
            }
        L5:
            java.lang.Object r2 = r2.f41680b
            o1.d0 r2 = (p291o1.AbstractC5558d0) r2
            V0.x r0 = r2.f66729m0
            kotlin.jvm.internal.l.d(r0)
            Y0.e r1 = r2.f66728l0
            r2.d1(r0, r1)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L16:
            java.lang.Object r2 = r2.f41680b
            com.apple.android.music.library2.LibraryTabbedContentFragment r2 = (com.apple.android.music.library2.LibraryTabbedContentFragment) r2
            androidx.fragment.app.t r2 = r2.requireActivity()
            s3.a r2 = r2.getDefaultViewModelCreationExtras()
            return r2
        L23:
            java.lang.Object r2 = r2.f41680b
            com.apple.android.music.common.BaseActivityFragment r2 = (com.apple.android.music.common.BaseActivityFragment) r2
            return r2
    }
}
