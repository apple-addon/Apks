package com.apple.android.music.library.fragments;

/* JADX INFO: renamed from: com.apple.android.music.library.fragments.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3628k implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ eightbitlab.com.blurview.BlurTarget f44020a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.library.fragments.LibraryDetailsPageFragment f44021b;

    public C3628k(eightbitlab.com.blurview.BlurTarget r1, com.apple.android.music.library.fragments.LibraryDetailsPageFragment r2) {
            r0 = this;
            r0.<init>()
            r0.f44020a = r1
            r0.f44021b = r2
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r5, java.lang.Integer r6) {
            r4 = this;
            z0.n r5 = (p506z0.InterfaceC6988n) r5
            java.lang.Number r6 = (java.lang.Number) r6
            int r6 = r6.intValue()
            r6 = r6 & 3
            r0 = 2
            if (r6 != r0) goto L18
            boolean r6 = r5.j()
            if (r6 != 0) goto L14
            goto L18
        L14:
            r5.I()
            goto L7e
        L18:
            z0.E1 r6 = Rb.n.f17006a
            eightbitlab.com.blurview.BlurTarget r0 = r4.f44020a
            z0.P0 r6 = r6.b(r0)
            cb.w r0 = new cb.w
            com.apple.android.music.library.fragments.LibraryDetailsPageFragment r4 = r4.f44021b
            r1 = 1
            r0.<init>(r4, r1)
            r1 = -1397351306(0xffffffffacb61c76, float:-5.175911E-12)
            r2 = 1
            H0.h r0 = H0.i.c(r1, r2, r0, r5)
            r1 = 56
            p506z0.F.a(r6, r0, r5, r1)
            com.apple.android.music.library.fragments.h r6 = com.apple.android.music.library.fragments.C3625h.f44011a
            r0 = 549360656(0x20be9410, float:3.2285232E-19)
            r5.P(r0)
            boolean r0 = r5.C(r4)
            java.lang.Object r1 = r5.A()
            z0.n$a$a r2 = p506z0.InterfaceC6988n.a.f86081a
            if (r0 != 0) goto L4b
            if (r1 != r2) goto L54
        L4b:
            Gj.l r1 = new Gj.l
            r0 = 6
            r1.<init>(r4, r0)
            r5.t(r1)
        L54:
            oi.l r1 = (p308oi.l) r1
            r5.J()
            r0 = 549366279(0x20beaa07, float:3.2299767E-19)
            r5.P(r0)
            boolean r0 = r5.C(r4)
            java.lang.Object r3 = r5.A()
            if (r0 != 0) goto L6b
            if (r3 != r2) goto L74
        L6b:
            U5.V r3 = new U5.V
            r0 = 6
            r3.<init>(r4, r0)
            r5.t(r3)
        L74:
            oi.l r3 = (p308oi.l) r3
            r5.J()
            r4 = 384(0x180, float:5.38E-43)
            r6.b(r1, r3, r5, r4)
        L7e:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
