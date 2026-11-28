package com.apple.android.music.collection2.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class q implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p435v7.F f39795a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ B7.c f39796b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p268mh.C5525w f39797c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0 f39798d;

    public q(p435v7.F r1, B7.c r2, p268mh.C5525w r3, p506z0.InterfaceC7000t0 r4) {
            r0 = this;
            r0.<init>()
            r0.f39795a = r1
            r0.f39796b = r2
            r0.f39797c = r3
            r0.f39798d = r4
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r7, java.lang.Integer r8) {
            r6 = this;
            r4 = r7
            z0.n r4 = (p506z0.InterfaceC6988n) r4
            java.lang.Number r8 = (java.lang.Number) r8
            int r7 = r8.intValue()
            r7 = r7 & 3
            r8 = 2
            if (r7 != r8) goto L19
            boolean r7 = r4.j()
            if (r7 != 0) goto L15
            goto L19
        L15:
            r4.I()
            goto L2f
        L19:
            int r7 = com.apple.android.music.collection2.fragment.AlbumPageFragment.f39671k
            z0.t0 r7 = r6.f39798d
            java.lang.Object r7 = r7.getValue()
            r1 = r7
            com.apple.android.music.collection.mediaapi.viewmodel.b r1 = (com.apple.android.music.collection.mediaapi.viewmodel.C3348b) r1
            v7.F r0 = r6.f39795a
            mh.w r3 = r6.f39797c
            r5 = 384(0x180, float:5.38E-43)
            B7.c r2 = r6.f39796b
            p435v7.r.a(r0, r1, r2, r3, r4, r5)
        L2f:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
