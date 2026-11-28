package Sb;

/* JADX INFO: renamed from: Sb.j2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2218j2 implements p308oi.q<U.InterfaceC2404d, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.CharSequence f20253a;

    public C2218j2(java.lang.CharSequence r1) {
            r0 = this;
            r0.<init>()
            r0.f20253a = r1
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(U.InterfaceC2404d r27, p506z0.InterfaceC6988n r28, java.lang.Integer r29) {
            r26 = this;
            r0 = r27
            U.d r0 = (U.InterfaceC2404d) r0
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
            goto L82
        L26:
            O0.i$a r0 = O0.i.a.f14365a
            java.lang.String r2 = "preference_summary"
            O0.i r0 = com.apple.android.music.utils.ExtensionsKt.b(r0, r2, r1)
            r2 = 2131165414(0x7f0700e6, float:1.7945044E38)
            float r2 = E1.M.f(r1, r2)
            r3 = 2131166477(0x7f07050d, float:1.79472E38)
            float r3 = E1.M.f(r1, r3)
            O0.i r2 = S.O0.g(r0, r2, r3)
            r0 = r26
            java.lang.CharSequence r0 = r0.f20253a
            java.lang.String r0 = r0.toString()
            z0.E1 r3 = Rb.n.f17010e
            java.lang.Object r3 = r1.y(r3)
            bc.g r3 = (p036bc.g) r3
            g8.a r3 = r3.f35716t
            z1.X r21 = r3.d(r1)
            z0.E1 r3 = Rb.n.f17009d
            java.lang.Object r3 = r1.y(r3)
            bc.a r3 = (p036bc.a) r3
            long r3 = r3.f35614A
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
        L82:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
