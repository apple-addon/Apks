package com.apple.android.music.library3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b1 implements p308oi.q<V.InterfaceC2530v, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f44569a;

    public b1(java.lang.String r1) {
            r0 = this;
            r0.<init>()
            r0.f44569a = r1
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(V.InterfaceC2530v r27, p506z0.InterfaceC6988n r28, java.lang.Integer r29) {
            r26 = this;
            r0 = r27
            V.v r0 = (V.InterfaceC2530v) r0
            r1 = r28
            z0.n r1 = (p506z0.InterfaceC6988n) r1
            r2 = r29
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            java.lang.String r3 = "$this$item"
            kotlin.jvm.internal.l.g(r0, r3)
            r0 = r2 & 17
            r2 = 16
            if (r0 != r2) goto L26
            boolean r0 = r1.j()
            if (r0 != 0) goto L22
            goto L26
        L22:
            r1.I()
            goto L81
        L26:
            O0.i$a r0 = O0.i.a.f14365a
            java.lang.String r2 = "recently_added_header"
            O0.i r3 = com.apple.android.music.utils.ExtensionsKt.b(r0, r2, r1)
            r0 = 2131165414(0x7f0700e6, float:1.7945044E38)
            float r5 = E1.M.f(r1, r0)
            r0 = 2131166474(0x7f07050a, float:1.7947194E38)
            float r7 = E1.M.f(r1, r0)
            r6 = 0
            r8 = 5
            r4 = 0
            O0.i r2 = S.O0.j(r3, r4, r5, r6, r7, r8)
            z0.E1 r0 = Rb.n.f17010e
            java.lang.Object r0 = r1.y(r0)
            bc.g r0 = (p036bc.g) r0
            g8.a r0 = r0.f35703f
            z1.X r21 = r0.d(r1)
            z0.E1 r0 = Rb.n.f17009d
            java.lang.Object r0 = r1.y(r0)
            bc.a r0 = (p036bc.a) r0
            long r3 = r0.f35667z
            r0 = r26
            java.lang.String r0 = r0.f44569a
            r24 = 0
            r25 = 131064(0x1fff8, float:1.8366E-40)
            r5 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r23 = 0
            r22 = r1
            r1 = r0
            p446w0.S5.b(r1, r2, r3, r5, r7, r8, r9, r10, r12, r13, r14, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25)
        L81:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
