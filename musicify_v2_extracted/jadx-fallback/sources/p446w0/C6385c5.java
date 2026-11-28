package p446w0;

/* JADX INFO: renamed from: w0.c5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6385c5 implements p252m1.InterfaceC5434a0 {
    @Override // p252m1.InterfaceC5434a0
    public final p252m1.InterfaceC5436b0 h(p252m1.InterfaceC5440d0 r20, java.util.List<? extends p252m1.Z> r21, long r22) {
            r19 = this;
            r0 = r20
            r1 = r21
            r2 = r22
            int r4 = O1.a.h(r2)
            float r5 = p446w0.C6427i5.f79258a
            int r5 = r0.x0(r5)
            int r8 = java.lang.Math.min(r4, r5)
            r4 = r1
            java.util.Collection r4 = (java.util.Collection) r4
            int r5 = r4.size()
            r6 = 0
        L1c:
            r7 = 0
            if (r6 >= r5) goto L36
            java.lang.Object r10 = r1.get(r6)
            r11 = r10
            m1.Z r11 = (p252m1.Z) r11
            java.lang.Object r11 = p252m1.D.a(r11)
            java.lang.String r12 = "action"
            boolean r11 = kotlin.jvm.internal.l.c(r11, r12)
            if (r11 == 0) goto L33
            goto L37
        L33:
            int r6 = r6 + 1
            goto L1c
        L36:
            r10 = r7
        L37:
            m1.Z r10 = (p252m1.Z) r10
            if (r10 == 0) goto L41
            m1.y0 r5 = r10.z(r2)
            r10 = r5
            goto L42
        L41:
            r10 = r7
        L42:
            int r5 = r4.size()
            r6 = 0
        L47:
            if (r6 >= r5) goto L60
            java.lang.Object r11 = r1.get(r6)
            r12 = r11
            m1.Z r12 = (p252m1.Z) r12
            java.lang.Object r12 = p252m1.D.a(r12)
            java.lang.String r13 = "dismissAction"
            boolean r12 = kotlin.jvm.internal.l.c(r12, r13)
            if (r12 == 0) goto L5d
            goto L61
        L5d:
            int r6 = r6 + 1
            goto L47
        L60:
            r11 = r7
        L61:
            m1.Z r11 = (p252m1.Z) r11
            if (r11 == 0) goto L69
            m1.y0 r7 = r11.z(r2)
        L69:
            r13 = r7
            if (r10 == 0) goto L70
            int r5 = r10.f65019a
            r11 = r5
            goto L71
        L70:
            r11 = 0
        L71:
            if (r10 == 0) goto L77
            int r5 = r10.f65020b
            r12 = r5
            goto L78
        L77:
            r12 = 0
        L78:
            if (r13 == 0) goto L7e
            int r5 = r13.f65019a
            r14 = r5
            goto L7f
        L7e:
            r14 = 0
        L7f:
            if (r13 == 0) goto L85
            int r5 = r13.f65020b
            r15 = r5
            goto L86
        L85:
            r15 = 0
        L86:
            if (r14 != 0) goto L8f
            float r5 = p446w0.C6427i5.f79263f
            int r5 = r0.x0(r5)
            goto L90
        L8f:
            r5 = 0
        L90:
            int r6 = r8 - r11
            int r6 = r6 - r14
            int r6 = r6 - r5
            int r5 = O1.a.j(r2)
            if (r6 >= r5) goto L9b
            r6 = r5
        L9b:
            int r4 = r4.size()
            r5 = 0
        La0:
            if (r5 >= r4) goto L150
            java.lang.Object r7 = r1.get(r5)
            m1.Z r7 = (p252m1.Z) r7
            java.lang.Object r9 = p252m1.D.a(r7)
            java.lang.String r1 = "text"
            boolean r1 = kotlin.jvm.internal.l.c(r9, r1)
            if (r1 == 0) goto L146
            r5 = 0
            r4 = r6
            r6 = 0
            r3 = 0
            r1 = r7
            r7 = 9
            r9 = r1
            r1 = r22
            long r1 = O1.a.a(r1, r3, r4, r5, r6, r7)
            m1.y0 r1 = r9.z(r1)
            m1.o r2 = p252m1.C5435b.f64951a
            int r3 = r1.h(r2)
            m1.o r4 = p252m1.C5435b.f64952b
            int r4 = r1.h(r4)
            r5 = 1
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r3 == r6) goto Ldb
            if (r4 == r6) goto Ldb
            r7 = r5
            goto Ldc
        Ldb:
            r7 = 0
        Ldc:
            if (r3 == r4) goto Le2
            if (r7 != 0) goto Le1
            goto Le2
        Le1:
            r5 = 0
        Le2:
            int r14 = r8 - r14
            int r17 = r14 - r11
            if (r5 == 0) goto L10c
            float r4 = p486y0.O.f84318i
            int r4 = r0.x0(r4)
            int r5 = java.lang.Math.max(r12, r15)
            int r4 = java.lang.Math.max(r4, r5)
            int r5 = r1.f65020b
            int r5 = r4 - r5
            int r5 = r5 / 2
            if (r10 == 0) goto L107
            int r2 = r10.h(r2)
            if (r2 == r6) goto L107
            int r3 = r3 + r5
            int r3 = r3 - r2
            goto L108
        L107:
            r3 = 0
        L108:
            r18 = r3
            r12 = r5
            goto L12b
        L10c:
            float r2 = p446w0.C6427i5.f79259b
            int r2 = r0.x0(r2)
            int r5 = r2 - r3
            float r2 = p486y0.O.f84319j
            int r2 = r0.x0(r2)
            int r3 = r1.f65020b
            int r3 = r3 + r5
            int r4 = java.lang.Math.max(r2, r3)
            if (r10 == 0) goto L107
            int r2 = r10.f65020b
            int r2 = r4 - r2
            int r2 = r2 / 2
            r3 = r2
            goto L108
        L12b:
            if (r13 == 0) goto L137
            int r2 = r13.f65020b
            int r2 = r4 - r2
            int r9 = r2 / 2
            r15 = r9
        L134:
            r16 = r10
            goto L139
        L137:
            r15 = 0
            goto L134
        L139:
            w0.b5 r10 = new w0.b5
            r11 = r1
            r10.<init>(r11, r12, r13, r14, r15, r16, r17, r18)
            bi.y r1 = p042bi.y.f36259a
            m1.b0 r0 = r0.G0(r8, r4, r1, r10)
            return r0
        L146:
            r16 = r10
            int r5 = r5 + 1
            r1 = r21
            r2 = r22
            goto La0
        L150:
            java.lang.String r0 = "Collection contains no element matching the predicate."
            Q1.a.c(r0)
            ai.h r0 = new ai.h
            r0.<init>()
            throw r0
    }
}
