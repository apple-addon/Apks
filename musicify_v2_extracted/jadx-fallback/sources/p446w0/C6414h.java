package p446w0;

/* JADX INFO: renamed from: w0.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6414h implements p252m1.InterfaceC5434a0 {
    public static final void a(java.util.ArrayList r2, kotlin.jvm.internal.D r3, p252m1.InterfaceC5440d0 r4, java.util.ArrayList r5, java.util.ArrayList r6, kotlin.jvm.internal.D r7, java.util.ArrayList r8, kotlin.jvm.internal.D r9, kotlin.jvm.internal.D r10) {
            float r0 = p446w0.C6442l.f79337d
            boolean r1 = r2.isEmpty()
            if (r1 != 0) goto L11
            int r1 = r3.f62967a
            int r4 = r4.x0(r0)
            int r4 = r4 + r1
            r3.f62967a = r4
        L11:
            java.util.List r4 = p042bi.v.M0(r5)
            r0 = 0
            r2.add(r0, r4)
            int r2 = r7.f62967a
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r6.add(r2)
            int r2 = r3.f62967a
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r8.add(r2)
            int r2 = r3.f62967a
            int r4 = r7.f62967a
            int r2 = r2 + r4
            r3.f62967a = r2
            int r2 = r9.f62967a
            int r3 = r10.f62967a
            int r2 = java.lang.Math.max(r2, r3)
            r9.f62967a = r2
            r5.clear()
            r10.f62967a = r0
            r7.f62967a = r0
            return
    }

    @Override // p252m1.InterfaceC5434a0
    public final p252m1.InterfaceC5436b0 h(p252m1.InterfaceC5440d0 r18, java.util.List<? extends p252m1.Z> r19, long r20) {
            r17 = this;
            r2 = r18
            r9 = r19
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            kotlin.jvm.internal.D r7 = new kotlin.jvm.internal.D
            r7.<init>()
            kotlin.jvm.internal.D r1 = new kotlin.jvm.internal.D
            r1.<init>()
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            kotlin.jvm.internal.D r8 = new kotlin.jvm.internal.D
            r8.<init>()
            kotlin.jvm.internal.D r5 = new kotlin.jvm.internal.D
            r5.<init>()
            r10 = r9
            java.util.Collection r10 = (java.util.Collection) r10
            int r10 = r10.size()
            r11 = 0
        L34:
            if (r11 >= r10) goto L90
            java.lang.Object r12 = r9.get(r11)
            m1.Z r12 = (p252m1.Z) r12
            r13 = r20
            m1.y0 r12 = r12.z(r13)
            boolean r15 = r3.isEmpty()
            float r9 = p446w0.C6442l.f79336c
            if (r15 != 0) goto L68
            int r15 = r8.f62967a
            int r16 = r2.x0(r9)
            int r16 = r16 + r15
            int r15 = r12.f65019a
            int r15 = r16 + r15
            r17 = r0
            int r0 = O1.a.h(r13)
            if (r15 > r0) goto L61
            r0 = r17
            goto L68
        L61:
            float r0 = p446w0.C6442l.f79334a
            r0 = r17
            a(r0, r1, r2, r3, r4, r5, r6, r7, r8)
        L68:
            boolean r15 = r3.isEmpty()
            if (r15 != 0) goto L77
            int r15 = r8.f62967a
            int r9 = r2.x0(r9)
            int r9 = r9 + r15
            r8.f62967a = r9
        L77:
            r3.add(r12)
            int r9 = r8.f62967a
            int r15 = r12.f65019a
            int r9 = r9 + r15
            r8.f62967a = r9
            int r9 = r5.f62967a
            int r12 = r12.f65020b
            int r9 = java.lang.Math.max(r9, r12)
            r5.f62967a = r9
            int r11 = r11 + 1
            r9 = r19
            goto L34
        L90:
            r13 = r20
            boolean r9 = r3.isEmpty()
            if (r9 != 0) goto L9d
            float r9 = p446w0.C6442l.f79334a
            a(r0, r1, r2, r3, r4, r5, r6, r7, r8)
        L9d:
            int r3 = r7.f62967a
            int r4 = O1.a.j(r13)
            int r3 = java.lang.Math.max(r3, r4)
            int r1 = r1.f62967a
            int r4 = O1.a.i(r13)
            int r1 = java.lang.Math.max(r1, r4)
            w0.g r4 = new w0.g
            float r5 = p446w0.C6442l.f79334a
            r4.<init>(r0, r2, r3, r6)
            bi.y r0 = p042bi.y.f36259a
            m1.b0 r0 = r2.G0(r3, r1, r0, r4)
            return r0
    }
}
