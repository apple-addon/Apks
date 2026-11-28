package p140g8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class c {
    public static final int a(p507z1.L r3) {
            D1.p r0 = r3.f86283c
            D1.p r1 = D1.p.f2515b
            D1.p r1 = D1.p.f2519f
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            r1 = 0
            r2 = 1
            D1.n r3 = r3.f86284d
            if (r3 != 0) goto L12
        L10:
            r3 = r1
            goto L17
        L12:
            int r3 = r3.f2513a
            if (r3 != r2) goto L10
            r3 = r2
        L17:
            if (r0 == 0) goto L1d
            if (r3 == 0) goto L1d
            r3 = 3
            return r3
        L1d:
            if (r0 == 0) goto L20
            return r2
        L20:
            if (r3 == 0) goto L24
            r3 = 2
            return r3
        L24:
            return r1
    }

    public static final p507z1.C7015c b(java.lang.String r33, p140g8.a r34, p506z0.InterfaceC6988n r35) {
            r0 = r33
            r1 = r34
            r2 = r35
            r3 = 2
            java.lang.String r4 = "html"
            kotlin.jvm.internal.l.g(r0, r4)
            r4 = -205184065(0xfffffffff3c523bf, float:-3.1238022E31)
            r2.P(r4)
            z0.E1 r4 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29972b
            java.lang.Object r4 = r2.y(r4)
            android.content.Context r4 = (android.content.Context) r4
            r5 = 0
            C4.f.j(r5, r2)
            r6 = -39453527(0xfffffffffda5fca9, float:-2.7579313E37)
            r2.P(r6)
            boolean r6 = r2.O(r0)
            boolean r7 = r2.O(r1)
            r6 = r6 | r7
            boolean r7 = r2.O(r5)
            r6 = r6 | r7
            r7 = 0
            boolean r8 = r2.c(r7)
            r6 = r6 | r8
            java.lang.Object r8 = r2.A()
            if (r6 != 0) goto L42
            z0.n$a$a r6 = p506z0.InterfaceC6988n.a.f86081a
            if (r8 != r6) goto L18d
        L42:
            int r6 = p507z1.C7015c.f86345e
            r6 = 6
            z1.c r0 = p507z1.C7026n.a(r0, r5, r6)
            O.u r5 = new O.u
            r6 = 5
            r5.<init>(r6)
            z1.c r0 = r0.a(r5)
            java.util.ArrayList r5 = r0.f86348c
            if (r5 != 0) goto L59
            bi.x r5 = p042bi.x.f36258a
        L59:
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.util.Iterator r5 = r5.iterator()
        L64:
            boolean r8 = r5.hasNext()
            if (r8 == 0) goto L7f
            java.lang.Object r8 = r5.next()
            r9 = r8
            z1.c$d r9 = (p507z1.C7015c.d) r9
            T r9 = r9.f86357a
            z1.L r9 = (p507z1.L) r9
            int r9 = a(r9)
            if (r9 == 0) goto L64
            r6.add(r8)
            goto L64
        L7f:
            boolean r5 = r6.isEmpty()
            if (r5 == 0) goto L88
        L85:
            r8 = r0
            goto L18a
        L88:
            g8.e r5 = new g8.e
            r5.<init>(r1, r4)
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Iterator r4 = r6.iterator()
        L96:
            boolean r8 = r4.hasNext()
            if (r8 == 0) goto Lbc
            java.lang.Object r8 = r4.next()
            z1.c$d r8 = (p507z1.C7015c.d) r8
            int r9 = r8.f86358b
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            int r8 = r8.f86359c
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            java.lang.Integer[] r8 = new java.lang.Integer[]{r9, r8}
            java.util.List r8 = p042bi.o.t(r8)
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            p042bi.s.D(r8, r1)
            goto L96
        Lbc:
            java.util.List r1 = p042bi.v.U(r1)
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.List r1 = p042bi.v.D0(r1)
            z1.c$b r4 = new z1.c$b
            r4.<init>(r0)
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Iterator r0 = r1.iterator()
            boolean r1 = r0.hasNext()
            if (r1 != 0) goto Ld9
            goto L184
        Ld9:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.lang.Object r8 = r0.next()
        Le2:
            boolean r9 = r0.hasNext()
            if (r9 == 0) goto L184
            java.lang.Object r9 = r0.next()
            r10 = r9
            java.lang.Number r10 = (java.lang.Number) r10
            int r10 = r10.intValue()
            java.lang.Number r8 = (java.lang.Number) r8
            int r8 = r8.intValue()
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>()
            java.util.Iterator r12 = r6.iterator()
        L102:
            boolean r13 = r12.hasNext()
            if (r13 == 0) goto L11b
            java.lang.Object r13 = r12.next()
            r14 = r13
            z1.c$d r14 = (p507z1.C7015c.d) r14
            int r15 = r14.f86358b
            if (r15 > r8) goto L102
            int r14 = r14.f86359c
            if (r10 > r14) goto L102
            r11.add(r13)
            goto L102
        L11b:
            java.util.Iterator r11 = r11.iterator()
            r12 = r7
        L120:
            boolean r13 = r11.hasNext()
            if (r13 == 0) goto L136
            java.lang.Object r13 = r11.next()
            z1.c$d r13 = (p507z1.C7015c.d) r13
            T r13 = r13.f86357a
            z1.L r13 = (p507z1.L) r13
            int r13 = a(r13)
            r12 = r12 | r13
            goto L120
        L136:
            if (r12 == 0) goto L17c
            z1.L r13 = new z1.L
            r11 = r12 & 1
            if (r11 == 0) goto L147
            ai.t r11 = r5.f58673b
            java.lang.Object r11 = r11.getValue()
            android.graphics.Typeface r11 = (android.graphics.Typeface) r11
            goto L149
        L147:
            android.graphics.Typeface r11 = r5.f58672a
        L149:
            r12 = r12 & r3
            if (r12 == 0) goto L155
            android.graphics.Typeface r11 = android.graphics.Typeface.create(r11, r3)
            java.lang.String r12 = "create(...)"
            kotlin.jvm.internal.l.f(r11, r12)
        L155:
            D1.s r21 = D1.b.b(r11)
            r31 = 0
            r32 = 65503(0xffdf, float:9.1789E-41)
            r14 = 0
            r16 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r22 = 0
            r23 = 0
            r25 = 0
            r26 = 0
            r27 = 0
            r28 = 0
            r30 = 0
            r13.<init>(r14, r16, r18, r19, r20, r21, r22, r23, r25, r26, r27, r28, r30, r31, r32)
            r4.a(r13, r8, r10)
        L17c:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            r1.add(r8)
            r8 = r9
            goto Le2
        L184:
            z1.c r0 = r4.i()
            goto L85
        L18a:
            r2.t(r8)
        L18d:
            z1.c r8 = (p507z1.C7015c) r8
            r2.J()
            r2.J()
            return r8
    }
}
