package p331q0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class T0 implements p252m1.InterfaceC5434a0 {
    @Override // p252m1.InterfaceC5434a0
    public final p252m1.InterfaceC5436b0 h(p252m1.InterfaceC5440d0 r15, java.util.List<? extends p252m1.Z> r16, long r17) {
            r14 = this;
            r0 = r16
            r1 = r0
            java.util.Collection r1 = (java.util.Collection) r1
            int r1 = r1.size()
            r2 = 0
            r3 = r2
        Lb:
            java.lang.String r4 = "Collection contains no element matching the predicate."
            if (r3 >= r1) goto Lec
            java.lang.Object r5 = r0.get(r3)
            m1.Z r5 = (p252m1.Z) r5
            java.lang.Object r6 = p252m1.D.a(r5)
            java.lang.String r7 = "action"
            boolean r6 = kotlin.jvm.internal.l.c(r6, r7)
            if (r6 == 0) goto Le8
            r7 = r17
            m1.y0 r1 = r5.z(r7)
            int r3 = O1.a.h(r7)
            int r5 = r1.f65019a
            int r3 = r3 - r5
            float r5 = p331q0.W0.f69042e
            int r5 = r15.x0(r5)
            int r3 = r3 - r5
            int r5 = O1.a.j(r7)
            if (r3 >= r5) goto L3d
            r10 = r5
            goto L3e
        L3d:
            r10 = r3
        L3e:
            r3 = r0
            java.util.Collection r3 = (java.util.Collection) r3
            int r3 = r3.size()
            r5 = r2
        L46:
            if (r5 >= r3) goto Ldf
            java.lang.Object r6 = r0.get(r5)
            m1.Z r6 = (p252m1.Z) r6
            java.lang.Object r9 = p252m1.D.a(r6)
            java.lang.String r11 = "text"
            boolean r9 = kotlin.jvm.internal.l.c(r9, r11)
            if (r9 == 0) goto Ld8
            r11 = 0
            r12 = 0
            r9 = 0
            r13 = 9
            long r3 = O1.a.a(r7, r9, r10, r11, r12, r13)
            m1.y0 r7 = r6.z(r3)
            m1.o r0 = p252m1.C5435b.f64951a
            int r3 = r7.h(r0)
            m1.o r4 = p252m1.C5435b.f64952b
            int r4 = r7.h(r4)
            r5 = 1
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r3 == r6) goto L7c
            if (r4 == r6) goto L7c
            r8 = r5
            goto L7d
        L7c:
            r8 = r2
        L7d:
            if (r3 == r4) goto L83
            if (r8 != 0) goto L82
            goto L83
        L82:
            r5 = r2
        L83:
            int r4 = O1.a.h(r17)
            int r8 = r1.f65019a
            int r10 = r4 - r8
            if (r5 == 0) goto Lab
            float r4 = p331q0.W0.f69043f
            int r4 = r15.x0(r4)
            int r5 = r1.f65020b
            int r4 = java.lang.Math.max(r4, r5)
            int r5 = r7.f65020b
            int r5 = r4 - r5
            int r5 = r5 / 2
            int r0 = r1.h(r0)
            if (r0 == r6) goto La8
            int r3 = r3 + r5
            int r2 = r3 - r0
        La8:
            r11 = r2
            r8 = r5
            goto Lc7
        Lab:
            float r0 = p331q0.W0.f69038a
            int r0 = r15.x0(r0)
            int r5 = r0 - r3
            float r0 = p331q0.W0.f69044g
            int r0 = r15.x0(r0)
            int r2 = r7.f65020b
            int r2 = r2 + r5
            int r4 = java.lang.Math.max(r0, r2)
            int r0 = r1.f65020b
            int r0 = r4 - r0
            int r2 = r0 / 2
            goto La8
        Lc7:
            int r0 = O1.a.h(r17)
            q0.S0 r6 = new q0.S0
            r9 = r1
            r6.<init>(r7, r8, r9, r10, r11)
            bi.y r1 = p042bi.y.f36259a
            m1.b0 r14 = r15.G0(r0, r4, r1, r6)
            return r14
        Ld8:
            r9 = r1
            int r5 = r5 + 1
            r7 = r17
            goto L46
        Ldf:
            Q1.a.c(r4)
            ai.h r14 = new ai.h
            r14.<init>()
            throw r14
        Le8:
            int r3 = r3 + 1
            goto Lb
        Lec:
            Q1.a.c(r4)
            ai.h r14 = new ai.h
            r14.<init>()
            throw r14
    }
}
