package com.apple.android.music.player2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class F implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ H0.h f47213a;

    public F(H0.h r1) {
            r0 = this;
            r0.<init>()
            r0.f47213a = r1
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r2, java.lang.Integer r3) {
            r1 = this;
            z0.n r2 = (p506z0.InterfaceC6988n) r2
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            r3 = r3 & 3
            r0 = 2
            if (r3 != r0) goto L18
            boolean r3 = r2.j()
            if (r3 != 0) goto L14
            goto L18
        L14:
            r2.I()
            goto L22
        L18:
            r3 = 0
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            H0.h r1 = r1.f47213a
            r1.invoke(r2, r3)
        L22:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
