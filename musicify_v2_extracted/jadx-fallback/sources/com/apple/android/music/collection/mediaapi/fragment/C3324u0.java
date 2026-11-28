package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.u0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3324u0 implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p312p1.InterfaceC5645a1 f39297a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment f39298b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0 f39299c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0<java.lang.Boolean> f39300d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0<java.lang.String> f39301e;

    public C3324u0(p312p1.InterfaceC5645a1 r1, com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment r2, p506z0.InterfaceC7000t0 r3, p506z0.InterfaceC7000t0 r4, p506z0.InterfaceC7000t0 r5) {
            r0 = this;
            r0.<init>()
            r0.f39297a = r1
            r0.f39298b = r2
            r0.f39299c = r3
            r0.f39300d = r4
            r0.f39301e = r5
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r13, java.lang.Integer r14) {
            r12 = this;
            r5 = r13
            z0.n r5 = (p506z0.InterfaceC6988n) r5
            java.lang.Number r14 = (java.lang.Number) r14
            int r13 = r14.intValue()
            r13 = r13 & 3
            r14 = 2
            if (r13 != r14) goto L19
            boolean r13 = r5.j()
            if (r13 != 0) goto L15
            goto L19
        L15:
            r5.I()
            goto L76
        L19:
            java.util.HashMap<java.lang.String, java.lang.String> r13 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment.f38841g
            z0.t0 r13 = r12.f39299c
            java.lang.Object r13 = r13.getValue()
            java.lang.String r13 = (java.lang.String) r13
            boolean r13 = Gj.A.Q(r13)
            r14 = 1
            r2 = r13 ^ 1
            z0.E1 r13 = Rb.n.f17009d
            java.lang.Object r13 = r5.y(r13)
            bc.a r13 = (p036bc.a) r13
            long r3 = r13.l
            com.apple.android.music.collection.mediaapi.fragment.t0 r13 = new com.apple.android.music.collection.mediaapi.fragment.t0
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment r8 = r12.f39298b
            r13.<init>(r8)
            r0 = -1113439485(0xffffffffbda24303, float:-0.07922938)
            H0.h r0 = H0.i.c(r0, r14, r13, r5)
            r13 = -852571910(0xffffffffcd2ec8fa, float:-1.8327542E8)
            r5.P(r13)
            p1.a1 r7 = r12.f39297a
            boolean r13 = r5.O(r7)
            boolean r14 = r5.C(r8)
            r13 = r13 | r14
            java.lang.Object r14 = r5.A()
            if (r13 != 0) goto L5d
            z0.n$a$a r13 = p506z0.InterfaceC6988n.a.f86081a
            if (r14 != r13) goto L6b
        L5d:
            com.apple.android.music.collection.mediaapi.fragment.s0 r6 = new com.apple.android.music.collection.mediaapi.fragment.s0
            z0.t0<java.lang.Boolean> r9 = r12.f39300d
            z0.t0<java.lang.String> r10 = r12.f39301e
            r11 = 0
            r6.<init>(r7, r8, r9, r10, r11)
            r5.t(r6)
            r14 = r6
        L6b:
            r1 = r14
            oi.a r1 = (p308oi.a) r1
            r5.J()
            r6 = 6
            r7 = 0
            Sb.C2208i.a(r0, r1, r2, r3, r5, r6, r7)
        L76:
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
    }
}
