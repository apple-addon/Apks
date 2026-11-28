package p446w0;

/* JADX INFO: renamed from: w0.n0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6457n0 implements p252m1.InterfaceC5434a0 {
    public C6457n0() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // p252m1.InterfaceC5434a0
    public final int g(p252m1.InterfaceC5474v r3, java.util.List<? extends p252m1.InterfaceC5472u> r4, int r5) {
            r2 = this;
            r2 = r4
            java.util.Collection r2 = (java.util.Collection) r2
            int r2 = r2.size()
            r3 = 0
            r0 = r3
        L9:
            if (r3 >= r2) goto L19
            java.lang.Object r1 = r4.get(r3)
            m1.u r1 = (p252m1.InterfaceC5472u) r1
            int r1 = r1.v(r5)
            int r0 = r0 + r1
            int r3 = r3 + 1
            goto L9
        L19:
            return r0
    }

    @Override // p252m1.InterfaceC5434a0
    public final p252m1.InterfaceC5436b0 h(p252m1.InterfaceC5440d0 r19, java.util.List<? extends p252m1.Z> r20, long r21) {
            r18 = this;
            r0 = r20
            r1 = r0
            java.util.Collection r1 = (java.util.Collection) r1
            int r2 = r1.size()
            r3 = 0
            r4 = r3
        Lb:
            r5 = 0
            if (r4 >= r2) goto L25
            java.lang.Object r6 = r0.get(r4)
            r7 = r6
            m1.Z r7 = (p252m1.Z) r7
            java.lang.Object r7 = p252m1.D.a(r7)
            java.lang.String r8 = "leadingIcon"
            boolean r7 = kotlin.jvm.internal.l.c(r7, r8)
            if (r7 == 0) goto L22
            goto L26
        L22:
            int r4 = r4 + 1
            goto Lb
        L25:
            r6 = r5
        L26:
            m1.Z r6 = (p252m1.Z) r6
            if (r6 == 0) goto L3c
            r11 = 0
            r12 = 0
            r9 = 0
            r10 = 0
            r13 = 10
            r7 = r21
            long r9 = O1.a.a(r7, r9, r10, r11, r12, r13)
            m1.y0 r2 = r6.z(r9)
            r7 = r2
            goto L3d
        L3c:
            r7 = r5
        L3d:
            if (r7 == 0) goto L42
            int r2 = r7.f65019a
            goto L43
        L42:
            r2 = r3
        L43:
            if (r7 == 0) goto L49
            int r4 = r7.f65020b
            r8 = r4
            goto L4a
        L49:
            r8 = r3
        L4a:
            int r4 = r1.size()
            r6 = r3
        L4f:
            if (r6 >= r4) goto L68
            java.lang.Object r9 = r0.get(r6)
            r10 = r9
            m1.Z r10 = (p252m1.Z) r10
            java.lang.Object r10 = p252m1.D.a(r10)
            java.lang.String r11 = "trailingIcon"
            boolean r10 = kotlin.jvm.internal.l.c(r10, r11)
            if (r10 == 0) goto L65
            goto L69
        L65:
            int r6 = r6 + 1
            goto L4f
        L68:
            r9 = r5
        L69:
            m1.Z r9 = (p252m1.Z) r9
            if (r9 == 0) goto L7e
            r15 = 0
            r16 = 0
            r13 = 0
            r14 = 0
            r17 = 10
            r11 = r21
            long r4 = O1.a.a(r11, r13, r14, r15, r16, r17)
            m1.y0 r5 = r9.z(r4)
        L7e:
            r12 = r5
            if (r12 == 0) goto L84
            int r4 = r12.f65019a
            goto L85
        L84:
            r4 = r3
        L85:
            if (r12 == 0) goto L8b
            int r5 = r12.f65020b
            r13 = r5
            goto L8c
        L8b:
            r13 = r3
        L8c:
            int r1 = r1.size()
            r5 = r3
        L91:
            if (r5 >= r1) goto Ld9
            java.lang.Object r6 = r0.get(r5)
            m1.Z r6 = (p252m1.Z) r6
            java.lang.Object r9 = p252m1.D.a(r6)
            java.lang.String r10 = "label"
            boolean r9 = kotlin.jvm.internal.l.c(r9, r10)
            if (r9 == 0) goto Ld0
            int r0 = r2 + r4
            int r0 = -r0
            r1 = 2
            r9 = r21
            long r0 = O1.b.j(r0, r3, r9, r1)
            m1.y0 r10 = r6.z(r0)
            int r0 = r10.f65019a
            int r0 = r0 + r2
            int r0 = r0 + r4
            int r1 = r10.f65020b
            int r1 = java.lang.Math.max(r1, r13)
            int r9 = java.lang.Math.max(r8, r1)
            w0.m0 r6 = new w0.m0
            r11 = r2
            r6.<init>(r7, r8, r9, r10, r11, r12, r13)
            bi.y r1 = p042bi.y.f36259a
            r2 = r19
            m1.b0 r0 = r2.G0(r0, r9, r1, r6)
            return r0
        Ld0:
            r9 = r21
            r11 = r2
            r2 = r19
            int r5 = r5 + 1
            r2 = r11
            goto L91
        Ld9:
            java.lang.String r0 = "Collection contains no element matching the predicate."
            Q1.a.c(r0)
            ai.h r0 = new ai.h
            r0.<init>()
            throw r0
    }

    @Override // p252m1.InterfaceC5434a0
    public final int j(p252m1.InterfaceC5474v r5, java.util.List<? extends p252m1.InterfaceC5472u> r6, int r7) {
            r4 = this;
            boolean r4 = r6.isEmpty()
            r5 = 0
            if (r4 == 0) goto L9
            r4 = 0
            goto L38
        L9:
            java.lang.Object r4 = r6.get(r5)
            m1.u r4 = (p252m1.InterfaceC5472u) r4
            int r4 = r4.o(r7)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            int r0 = p042bi.o.s(r6)
            r1 = 1
            if (r1 > r0) goto L38
        L1e:
            java.lang.Object r2 = r6.get(r1)
            m1.u r2 = (p252m1.InterfaceC5472u) r2
            int r2 = r2.o(r7)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            int r3 = r2.compareTo(r4)
            if (r3 <= 0) goto L33
            r4 = r2
        L33:
            if (r1 == r0) goto L38
            int r1 = r1 + 1
            goto L1e
        L38:
            if (r4 == 0) goto L3f
            int r4 = r4.intValue()
            return r4
        L3f:
            return r5
    }

    @Override // p252m1.InterfaceC5434a0
    public final int k(p252m1.InterfaceC5474v r5, java.util.List<? extends p252m1.InterfaceC5472u> r6, int r7) {
            r4 = this;
            boolean r4 = r6.isEmpty()
            r5 = 0
            if (r4 == 0) goto L9
            r4 = 0
            goto L38
        L9:
            java.lang.Object r4 = r6.get(r5)
            m1.u r4 = (p252m1.InterfaceC5472u) r4
            int r4 = r4.f(r7)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            int r0 = p042bi.o.s(r6)
            r1 = 1
            if (r1 > r0) goto L38
        L1e:
            java.lang.Object r2 = r6.get(r1)
            m1.u r2 = (p252m1.InterfaceC5472u) r2
            int r2 = r2.f(r7)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            int r3 = r2.compareTo(r4)
            if (r3 <= 0) goto L33
            r4 = r2
        L33:
            if (r1 == r0) goto L38
            int r1 = r1 + 1
            goto L1e
        L38:
            if (r4 == 0) goto L3f
            int r4 = r4.intValue()
            return r4
        L3f:
            return r5
    }

    @Override // p252m1.InterfaceC5434a0
    public final int l(p252m1.InterfaceC5474v r3, java.util.List<? extends p252m1.InterfaceC5472u> r4, int r5) {
            r2 = this;
            r2 = r4
            java.util.Collection r2 = (java.util.Collection) r2
            int r2 = r2.size()
            r3 = 0
            r0 = r3
        L9:
            if (r3 >= r2) goto L19
            java.lang.Object r1 = r4.get(r3)
            m1.u r1 = (p252m1.InterfaceC5472u) r1
            int r1 = r1.x(r5)
            int r0 = r0 + r1
            int r3 = r3 + 1
            goto L9
        L19:
            return r0
    }
}
