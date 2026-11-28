package com.apple.android.music.browse;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class p implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ eightbitlab.com.blurview.BlurTarget f38392a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.browse.TopChartsFragment f38393b;

    public p(eightbitlab.com.blurview.BlurTarget r1, com.apple.android.music.browse.TopChartsFragment r2) {
            r0 = this;
            r0.<init>()
            r0.f38392a = r1
            r0.f38393b = r2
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
            goto L2f
        L18:
            com.apple.android.music.browse.o r4 = new com.apple.android.music.browse.o
            com.apple.android.music.browse.TopChartsFragment r0 = r2.f38393b
            eightbitlab.com.blurview.BlurTarget r2 = r2.f38392a
            r1 = 0
            r4.<init>(r2, r1, r0)
            r2 = -1596506746(0xffffffffa0d73d86, float:-3.646313E-19)
            r0 = 1
            H0.h r2 = H0.i.c(r2, r0, r4, r3)
            r4 = 48
            p036bc.e.b(r1, r2, r3, r4, r0)
        L2f:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
