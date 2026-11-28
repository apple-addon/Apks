package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.v0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3327v0 implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment f39307a;

    public C3327v0(com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment r1) {
            r0 = this;
            r0.<init>()
            r0.f39307a = r1
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r26, java.lang.Integer r27) {
            r25 = this;
            r0 = r26
            z0.n r0 = (p506z0.InterfaceC6988n) r0
            r1 = r27
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            r1 = r1 & 3
            r2 = 2
            if (r1 != r2) goto L1c
            boolean r1 = r0.j()
            if (r1 != 0) goto L18
            goto L1c
        L18:
            r0.I()
            goto L89
        L1c:
            O0.i$a r1 = O0.i.a.f14365a
            r2 = -1541425023(0xffffffffa41fb881, float:-3.463391E-17)
            r0.P(r2)
            java.lang.Object r2 = r0.A()
            z0.n$a$a r3 = p506z0.InterfaceC6988n.a.f86081a
            if (r2 != r3) goto L35
            K.o r2 = new K.o
            r3 = 5
            r2.<init>(r3)
            r0.t(r2)
        L35:
            oi.l r2 = (p308oi.l) r2
            r0.J()
            r3 = 0
            O0.i r1 = p447w1.v.b(r1, r3, r2)
            r2 = r25
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment r2 = r2.f39307a
            r3 = 2132019463(0x7f140907, float:1.9677262E38)
            java.lang.String r2 = r2.getString(r3)
            java.lang.String r3 = "getString(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            z0.E1 r3 = Rb.n.f17009d
            java.lang.Object r3 = r0.y(r3)
            bc.a r3 = (p036bc.a) r3
            long r3 = r3.l
            z0.E1 r5 = Rb.n.f17010e
            java.lang.Object r5 = r0.y(r5)
            bc.g r5 = (p036bc.g) r5
            g8.a r5 = r5.f35710n
            z1.X r20 = r5.d(r0)
            r23 = 0
            r24 = 131064(0x1fff8, float:1.8366E-40)
            r21 = r0
            r0 = r2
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
            r22 = 0
            p446w0.S5.b(r0, r1, r2, r4, r6, r7, r8, r9, r11, r12, r13, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
        L89:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
