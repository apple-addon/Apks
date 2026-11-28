package com.apple.android.music.common.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class r implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.fragment.MusicContentFragment f41588a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ O4.H f41589b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ F7.p f41590c;

    public r(com.apple.android.music.common.fragment.MusicContentFragment r1, O4.H r2, F7.p r3) {
            r0 = this;
            r0.<init>()
            r0.f41588a = r1
            r0.f41589b = r2
            r0.f41590c = r3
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
            goto L22
        L18:
            F7.p r4 = r2.f41590c
            com.apple.android.music.common.fragment.MusicContentFragment r0 = r2.f41588a
            O4.H r2 = r2.f41589b
            r1 = 0
            r0.h1(r2, r4, r3, r1)
        L22:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
