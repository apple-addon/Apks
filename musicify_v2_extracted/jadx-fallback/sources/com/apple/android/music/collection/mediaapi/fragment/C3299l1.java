package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.l1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3299l1 implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment f39217a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0 f39218b;

    public C3299l1(com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment r1, p506z0.InterfaceC7000t0 r2) {
            r0 = this;
            r0.<init>()
            r0.f39217a = r1
            r0.f39218b = r2
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r26, java.lang.Integer r27) {
            r25 = this;
            r0 = r25
            r1 = r26
            z0.n r1 = (p506z0.InterfaceC6988n) r1
            r2 = r27
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            r2 = r2 & 3
            r3 = 2
            if (r2 != r3) goto L1f
            boolean r2 = r1.j()
            if (r2 != 0) goto L1a
            goto L1f
        L1a:
            r1.I()
            goto L96
        L1f:
            O0.i$a r2 = O0.i.a.f14365a
            r3 = -1070591440(0xffffffffc0301230, float:-2.75111)
            r1.P(r3)
            java.lang.Object r3 = r1.A()
            z0.n$a$a r4 = p506z0.InterfaceC6988n.a.f86081a
            if (r3 != r4) goto L38
            Ck.J r3 = new Ck.J
            r4 = 5
            r3.<init>(r4)
            r1.t(r3)
        L38:
            oi.l r3 = (p308oi.l) r3
            r1.J()
            r4 = 0
            O0.i r2 = p447w1.v.b(r2, r4, r3)
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment r3 = r0.f39217a
            android.content.res.Resources r3 = r3.getResources()
            z0.t0 r0 = r0.f39218b
            java.lang.Object r4 = r0.getValue()
            java.lang.Number r4 = (java.lang.Number) r4
            int r4 = r4.intValue()
            java.lang.Object r0 = r0.getValue()
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            r5 = 2131886115(0x7f120023, float:1.94068E38)
            java.lang.String r0 = r3.getQuantityString(r5, r4, r0)
            java.lang.String r3 = "getQuantityString(...)"
            kotlin.jvm.internal.l.f(r0, r3)
            z0.E1 r3 = Rb.n.f17009d
            java.lang.Object r3 = r1.y(r3)
            bc.a r3 = (p036bc.a) r3
            long r3 = r3.l
            r23 = 0
            r24 = 262136(0x3fff8, float:3.67331E-40)
            r21 = r1
            r1 = r2
            r2 = r3
            r4 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r22 = 0
            p446w0.S5.b(r0, r1, r2, r4, r6, r7, r8, r9, r11, r12, r13, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
        L96:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
