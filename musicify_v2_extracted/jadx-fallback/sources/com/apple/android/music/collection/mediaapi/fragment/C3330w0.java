package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.w0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3330w0 implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment f39313a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.util.ArrayList f39314b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0<java.lang.String> f39315c;

    public C3330w0(com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment r1, java.util.ArrayList r2, p506z0.InterfaceC7000t0 r3) {
            r0 = this;
            r0.<init>()
            r0.f39313a = r1
            r0.f39314b = r2
            r0.f39315c = r3
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r9, java.lang.Integer r10) {
            r8 = this;
            r5 = r9
            z0.n r5 = (p506z0.InterfaceC6988n) r5
            java.lang.Number r10 = (java.lang.Number) r10
            int r9 = r10.intValue()
            r9 = r9 & 3
            r10 = 2
            if (r9 != r10) goto L19
            boolean r9 = r5.j()
            if (r9 != 0) goto L15
            goto L19
        L15:
            r5.I()
            goto L80
        L19:
            r9 = -852492242(0xffffffffcd30002e, float:-1.8455011E8)
            r5.P(r9)
            java.lang.Object r9 = r5.A()
            z0.n$a$a r10 = p506z0.InterfaceC6988n.a.f86081a
            if (r9 != r10) goto L2c
            java.util.ArrayList r9 = r8.f39314b
            r5.t(r9)
        L2c:
            r1 = r9
            java.util.List r1 = (java.util.List) r1
            r5.J()
            com.apple.android.music.collection.mediaapi.fragment.v0 r9 = new com.apple.android.music.collection.mediaapi.fragment.v0
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment r0 = r8.f39313a
            r9.<init>(r0)
            r2 = -185543646(0xfffffffff4f0d422, float:-1.5264329E32)
            r3 = 1
            H0.h r9 = H0.i.c(r2, r3, r9, r5)
            r2 = -852488232(0xffffffffcd300fd8, float:-1.8461427E8)
            r5.P(r2)
            boolean r2 = r5.C(r0)
            java.lang.Object r3 = r5.A()
            if (r2 != 0) goto L53
            if (r3 != r10) goto L5e
        L53:
            b9.N r3 = new b9.N
            z0.t0<java.lang.String> r8 = r8.f39315c
            r2 = 2
            r3.<init>(r0, r2, r8)
            r5.t(r3)
        L5e:
            oi.a r3 = (p308oi.a) r3
            r8 = -852489959(0xffffffffcd300919, float:-1.8458664E8)
            java.lang.Object r8 = A.b.c(r5, r8)
            if (r8 != r10) goto L72
            b0.A r8 = new b0.A
            r10 = 1
            r8.<init>(r10)
            r5.t(r8)
        L72:
            r4 = r8
            oi.l r4 = (p308oi.l) r4
            r5.J()
            r2 = 0
            r6 = 24582(0x6006, float:3.4447E-41)
            r7 = 4
            r0 = r9
            Sb.E.a(r0, r1, r2, r3, r4, r5, r6, r7)
        L80:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
    }
}
