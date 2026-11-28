package com.apple.android.music.common.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class s implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.fragment.MusicContentFragment f41591a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ O4.H f41592b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ F7.p f41593c;

    public s(com.apple.android.music.common.fragment.MusicContentFragment r1, O4.H r2, F7.p r3) {
            r0 = this;
            r0.<init>()
            r0.f41591a = r1
            r0.f41592b = r2
            r0.f41593c = r3
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r3, java.lang.Integer r4) {
            r2 = this;
            z0.n r3 = (p506z0.InterfaceC6988n) r3
            java.lang.Number r4 = (java.lang.Number) r4
            int r4 = r4.intValue()
            r4 = r4 & 3
            r0 = 2
            if (r4 != r0) goto L18
            boolean r4 = r3.j()
            if (r4 != 0) goto L14
            goto L18
        L14:
            r3.I()
            goto L31
        L18:
            com.apple.android.music.common.fragment.r r4 = new com.apple.android.music.common.fragment.r
            F7.p r0 = r2.f41593c
            com.apple.android.music.common.fragment.MusicContentFragment r1 = r2.f41591a
            O4.H r2 = r2.f41592b
            r4.<init>(r1, r2, r0)
            r2 = -854913987(0xffffffffcd0b0c3d, float:-1.4580219E8)
            r0 = 1
            H0.h r2 = H0.i.c(r2, r0, r4, r3)
            r4 = 48
            r1 = 0
            p036bc.e.b(r1, r2, r3, r4, r0)
        L31:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
