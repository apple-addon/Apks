package com.apple.android.music.collection2.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class t implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.util.List<A7.b> f39807a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ m7.d.a f39808b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.collection2.fragment.AlbumPageFragment f39809c;

    public t(java.util.List<A7.b> r1, m7.d.a r2, com.apple.android.music.collection2.fragment.AlbumPageFragment r3) {
            r0 = this;
            r0.<init>()
            r0.f39807a = r1
            r0.f39808b = r2
            r0.f39809c = r3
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
            goto L4c
        L19:
            m7.d$a r7 = r6.f39808b
            int r7 = r7.f65136b
            long r1 = F3.m.c(r7)
            r7 = -675526887(0xffffffffd7bc4719, float:-4.140271E14)
            r4.P(r7)
            com.apple.android.music.collection2.fragment.AlbumPageFragment r7 = r6.f39809c
            boolean r8 = r4.C(r7)
            java.lang.Object r0 = r4.A()
            if (r8 != 0) goto L37
            z0.n$a$a r8 = p506z0.InterfaceC6988n.a.f86081a
            if (r0 != r8) goto L40
        L37:
            Ck.l0 r0 = new Ck.l0
            r8 = 3
            r0.<init>(r7, r8)
            r4.t(r0)
        L40:
            r3 = r0
            oi.l r3 = (p308oi.l) r3
            r4.J()
            java.util.List<A7.b> r0 = r6.f39807a
            r5 = 0
            Sb.H2.a(r0, r1, r3, r4, r5)
        L4c:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
