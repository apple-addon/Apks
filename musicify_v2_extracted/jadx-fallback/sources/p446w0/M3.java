package p446w0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class M3 implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f78382a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f78383b;

    public /* synthetic */ M3(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f78382a = r2
            r0.f78383b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r28, java.lang.Object r29) {
            r27 = this;
            r0 = r27
            int r1 = r0.f78382a
            switch(r1) {
                case 0: goto L99;
                default: goto L7;
            }
        L7:
            r1 = r28
            z0.n r1 = (p506z0.InterfaceC6988n) r1
            r2 = r29
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            r2 = r2 & 3
            r3 = 2
            if (r2 != r3) goto L24
            boolean r2 = r1.j()
            if (r2 != 0) goto L1f
            goto L24
        L1f:
            r1.I()
            goto L96
        L24:
            java.lang.Object r0 = r0.f78383b
            com.apple.android.music.mediaapi.models.MediaEntity r0 = (com.apple.android.music.mediaapi.models.MediaEntity) r0
            com.apple.android.music.mediaapi.models.internals.Attributes r2 = r0.getAttributes()
            r3 = 0
            if (r2 == 0) goto L34
            java.lang.Integer r2 = r2.getYear()
            goto L35
        L34:
            r2 = r3
        L35:
            com.apple.android.music.mediaapi.models.internals.Attributes r4 = r0.getAttributes()
            if (r4 == 0) goto L40
            java.lang.String r4 = r4.getPeriod()
            goto L41
        L40:
            r4 = r3
        L41:
            java.lang.String r5 = "all-time"
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 == 0) goto L4f
            java.lang.String r3 = r0.getTitle()
        L4d:
            r2 = r3
            goto L5a
        L4f:
            if (r2 == 0) goto L4d
            int r0 = r2.intValue()
            java.lang.String r3 = com.apple.android.music.utils.C4153i.p(r0)
            goto L4d
        L5a:
            if (r2 == 0) goto L96
            z0.E1 r0 = Rb.n.f17010e
            java.lang.Object r0 = r1.y(r0)
            bc.g r0 = (p036bc.g) r0
            g8.a r0 = r0.l
            z1.X r22 = r0.d(r1)
            z0.E1 r0 = Rb.n.f17009d
            java.lang.Object r0 = r1.y(r0)
            bc.a r0 = (p036bc.a) r0
            long r4 = r0.f35667z
            r25 = 0
            r26 = 131066(0x1fffa, float:1.83663E-40)
            r3 = 0
            r6 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r24 = 0
            r23 = r1
            p446w0.S5.b(r2, r3, r4, r6, r8, r9, r10, r11, r13, r14, r15, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)
        L96:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L99:
            r1 = r28
            z0.n r1 = (p506z0.InterfaceC6988n) r1
            r2 = r29
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            r3 = r2 & 3
            r4 = 2
            r5 = 1
            r6 = 0
            if (r3 == r4) goto Lae
            r3 = r5
            goto Laf
        Lae:
            r3 = r6
        Laf:
            r2 = r2 & r5
            boolean r2 = r1.s(r2, r3)
            if (r2 == 0) goto L123
            O0.i$a r2 = O0.i.a.f14365a
            O0.e r3 = O0.c.a.f14339a
            m1.a0 r3 = S.C2076l.d(r3, r6)
            int r4 = r1.K()
            z0.J0 r5 = r1.q()
            O0.i r2 = O0.h.c(r2, r1)
            o1.g$a r7 = p291o1.InterfaceC5563g.f66765I
            r7.getClass()
            o1.E$a r7 = p291o1.InterfaceC5563g.a.f66767b
            z0.c r8 = r1.k()
            if (r8 == 0) goto L11e
            r1.G()
            boolean r8 = r1.g()
            if (r8 == 0) goto Le4
            r1.H(r7)
            goto Le7
        Le4:
            r1.r()
        Le7:
            o1.g$a$c r7 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r3, r7, r1)
            o1.g$a$e r3 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r5, r3, r1)
            o1.g$a$b r3 = p291o1.InterfaceC5563g.a.f66772g
            boolean r5 = r1.g()
            if (r5 != 0) goto L107
            java.lang.Object r5 = r1.A()
            java.lang.Integer r7 = java.lang.Integer.valueOf(r4)
            boolean r5 = kotlin.jvm.internal.l.c(r5, r7)
            if (r5 != 0) goto L10a
        L107:
            F9.f.d(r4, r1, r4, r3)
        L10a:
            o1.g$a$d r3 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r2, r3, r1)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r6)
            java.lang.Object r0 = r0.f78383b
            H0.h r0 = (H0.h) r0
            r0.invoke(r1, r2)
            r1.u()
            goto L126
        L11e:
            Nj.K.g()
            r0 = 0
            throw r0
        L123:
            r1.I()
        L126:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
