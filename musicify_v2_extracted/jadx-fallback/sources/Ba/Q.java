package Ba;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class Q implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Ba.C.d f1044a;

    public Q(Ba.C.d r1) {
            r0 = this;
            r0.<init>()
            r0.f1044a = r1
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
            if (r1 != r2) goto L17
            boolean r1 = r0.j()
            if (r1 != 0) goto L1a
        L17:
            r1 = r25
            goto L1e
        L1a:
            r0.I()
            goto L5c
        L1e:
            Ba.C$d r1 = r1.f1044a
            java.lang.String r1 = r1.f1002a
            z0.E1 r2 = Rb.n.f17009d
            java.lang.Object r2 = r0.y(r2)
            bc.a r2 = (p036bc.a) r2
            long r2 = r2.f35667z
            z0.E1 r4 = Rb.n.f17010e
            java.lang.Object r4 = r0.y(r4)
            bc.g r4 = (p036bc.g) r4
            g8.a r4 = r4.f35716t
            z1.X r20 = r4.d(r0)
            r23 = 0
            r24 = 131066(0x1fffa, float:1.83663E-40)
            r21 = r0
            r0 = r1
            r1 = 0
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
        L5c:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
