package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.b1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3269b1 implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment f39090a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0 f39091b;

    public C3269b1(com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment r1, p506z0.InterfaceC7000t0 r2) {
            r0 = this;
            r0.<init>()
            r0.f39090a = r1
            r0.f39091b = r2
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
            goto L4e
        L18:
            r4 = -1449016319(0xffffffffa9a1c401, float:-7.1838375E-14)
            r3.P(r4)
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment r4 = r2.f39090a
            boolean r0 = r3.C(r4)
            java.lang.Object r1 = r3.A()
            if (r0 != 0) goto L2e
            z0.n$a$a r0 = p506z0.InterfaceC6988n.a.f86081a
            if (r1 != r0) goto L37
        L2e:
            Ac.a r1 = new Ac.a
            r0 = 4
            r1.<init>(r4, r0)
            r3.t(r1)
        L37:
            oi.l r1 = (p308oi.l) r1
            r3.J()
            z0.t0 r2 = r2.f39091b
            java.util.HashMap<java.lang.String, java.lang.String> r0 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment.f38861e
            java.lang.Object r2 = r2.getValue()
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            r0 = 0
            r4.v1(r1, r2, r3, r0)
        L4e:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
