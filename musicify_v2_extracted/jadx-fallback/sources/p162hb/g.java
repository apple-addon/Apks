package p162hb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class g implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f59150a;

    public g(java.lang.String r1) {
            r0 = this;
            r0.<init>()
            r0.f59150a = r1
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
            if (r2 != r3) goto L1e
            boolean r2 = r1.j()
            if (r2 != 0) goto L1a
            goto L1e
        L1a:
            r1.I()
            goto L70
        L1e:
            java.lang.String r2 = r0.f59150a
            if (r2 == 0) goto L70
            int r2 = r2.length()
            if (r2 != 0) goto L29
            goto L70
        L29:
            z0.E1 r2 = Rb.n.f17010e
            java.lang.Object r2 = r1.y(r2)
            bc.g r2 = (p036bc.g) r2
            g8.a r2 = r2.f35707j
            z1.X r20 = r2.d(r1)
            z0.E1 r2 = Rb.n.f17009d
            java.lang.Object r2 = r1.y(r2)
            bc.a r2 = (p036bc.a) r2
            long r2 = r2.f35614A
            O0.i$a r4 = O0.i.a.f14365a
            float r5 = p162hb.a.f59126h
            float r6 = p162hb.a.f59124f
            float r7 = p162hb.a.f59125g
            O0.i r4 = S.O0.i(r4, r5, r6, r5, r7)
            r23 = 0
            r24 = 131064(0x1fff8, float:1.8366E-40)
            java.lang.String r0 = r0.f59150a
            r21 = r1
            r1 = r4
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
        L70:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
