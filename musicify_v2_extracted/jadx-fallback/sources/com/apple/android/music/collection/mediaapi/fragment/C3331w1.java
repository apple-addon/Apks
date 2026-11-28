package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.w1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3331w1 implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment f39316a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0 f39317b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Nj.G f39318c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<java.lang.Boolean, kotlin.Unit> f39319d;

    public C3331w1(com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment r1, p506z0.InterfaceC7000t0 r2, Nj.G r3, p308oi.l r4) {
            r0 = this;
            r0.<init>()
            r0.f39316a = r1
            r0.f39317b = r2
            r0.f39318c = r3
            r0.f39319d = r4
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
            goto L54
        L18:
            r6 = -1070619961(0xffffffffc02fa2c7, float:-2.7443101)
            r5.P(r6)
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment r6 = r4.f39316a
            boolean r0 = r5.C(r6)
            z0.t0 r1 = r4.f39317b
            boolean r2 = r5.O(r1)
            r0 = r0 | r2
            Nj.G r2 = r4.f39318c
            boolean r3 = r5.C(r2)
            r0 = r0 | r3
            oi.l<java.lang.Boolean, kotlin.Unit> r4 = r4.f39319d
            boolean r3 = r5.O(r4)
            r0 = r0 | r3
            java.lang.Object r3 = r5.A()
            if (r0 != 0) goto L43
            z0.n$a$a r0 = p506z0.InterfaceC6988n.a.f86081a
            if (r3 != r0) goto L4b
        L43:
            com.apple.android.music.collection.mediaapi.fragment.t1 r3 = new com.apple.android.music.collection.mediaapi.fragment.t1
            r3.<init>(r6, r1, r2, r4)
            r5.t(r3)
        L4b:
            oi.a r3 = (p308oi.a) r3
            r5.J()
            r4 = 0
            p453w7.I.a(r3, r5, r4)
        L54:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
