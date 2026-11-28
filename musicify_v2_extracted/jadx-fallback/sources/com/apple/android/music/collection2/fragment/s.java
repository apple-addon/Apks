package com.apple.android.music.collection2.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class s implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m7.d.a f39806a;

    public s(m7.d.a r1) {
            r0 = this;
            r0.<init>()
            r0.f39806a = r1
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
            goto L25
        L18:
            m7.d$a r2 = r2.f39806a
            int r2 = r2.f65136b
            long r0 = F3.m.c(r2)
            r2 = 0
            r4 = 0
            Sb.P0.a(r2, r0, r3, r4)
        L25:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
