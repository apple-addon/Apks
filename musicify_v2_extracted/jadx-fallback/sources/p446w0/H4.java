package p446w0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class H4 implements p252m1.InterfaceC5434a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p446w0.M4 f78252a;

    public H4(p446w0.M4 r1) {
            r0 = this;
            r0.<init>()
            r0.f78252a = r1
            return
    }

    @Override // p252m1.InterfaceC5434a0
    public final p252m1.InterfaceC5436b0 h(p252m1.InterfaceC5440d0 r23, java.util.List<? extends p252m1.Z> r24, long r25) {
            r22 = this;
            r0 = r24
            r1 = r25
            r3 = r0
            java.util.Collection r3 = (java.util.Collection) r3
            int r3 = r3.size()
            r4 = 0
            r5 = r4
        Ld:
            java.lang.String r6 = "Collection contains no element matching the predicate."
            if (r5 >= r3) goto L14e
            java.lang.Object r7 = r0.get(r5)
            m1.Z r7 = (p252m1.Z) r7
            java.lang.Object r8 = p252m1.D.a(r7)
            w0.s4 r9 = p446w0.EnumC6495s4.THUMB
            if (r8 != r9) goto L146
            m1.y0 r14 = r7.z(r1)
            r3 = r0
            java.util.Collection r3 = (java.util.Collection) r3
            int r3 = r3.size()
            r5 = r4
        L2b:
            if (r5 >= r3) goto L13d
            java.lang.Object r7 = r0.get(r5)
            m1.Z r7 = (p252m1.Z) r7
            java.lang.Object r8 = p252m1.D.a(r7)
            w0.s4 r9 = p446w0.EnumC6495s4.TRACK
            if (r8 != r9) goto L135
            r8 = r22
            w0.M4 r0 = r8.f78252a
            O.D0 r3 = r0.f78395m
            O.D0 r5 = O.D0.Vertical
            r6 = 2
            r8 = 1
            if (r3 != r5) goto L62
            int r3 = r14.f65020b
            int r3 = -r3
            long r15 = O1.b.j(r4, r3, r1, r8)
            r19 = 0
            r20 = 0
            r17 = 0
            r18 = 0
            r21 = 14
            long r1 = O1.a.a(r15, r17, r18, r19, r20, r21)
            m1.y0 r1 = r7.z(r1)
        L60:
            r11 = r1
            goto L7c
        L62:
            int r3 = r14.f65019a
            int r3 = -r3
            long r15 = O1.b.j(r3, r4, r1, r6)
            r19 = 0
            r20 = 0
            r17 = 0
            r18 = 0
            r21 = 11
            long r1 = O1.a.a(r15, r17, r18, r19, r20, r21)
            m1.y0 r1 = r7.z(r1)
            goto L60
        L7c:
            kotlin.jvm.internal.D r1 = new kotlin.jvm.internal.D
            r1.<init>()
            float r2 = r0.c()
            float[] r3 = r0.f78390g
            java.lang.Float r7 = p042bi.n.R(r3)
            boolean r7 = kotlin.jvm.internal.l.a(r2, r7)
            if (r7 != 0) goto L9d
            java.lang.Float r3 = p042bi.n.d0(r3)
            boolean r3 = kotlin.jvm.internal.l.a(r2, r3)
            if (r3 == 0) goto L9c
            goto L9d
        L9c:
            r8 = r4
        L9d:
            m1.Q0 r3 = p446w0.D4.f78061f
            int r3 = r11.h(r3)
            r7 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r3 == r7) goto La8
            r4 = r3
        La8:
            O.D0 r3 = r0.f78395m
            int r7 = r0.f78384a
            if (r3 != r5) goto Le2
            int r3 = r11.f65019a
            int r5 = r14.f65019a
            int r3 = java.lang.Math.max(r3, r5)
            int r5 = r14.f65020b
            int r9 = r11.f65020b
            int r10 = r5 + r9
            int r12 = r11.f65019a
            int r12 = r3 - r12
            int r12 = r12 / r6
            int r5 = r5 / r6
            int r13 = r14.f65019a
            int r13 = r3 - r13
            int r13 = r13 / r6
            if (r7 <= 0) goto Ld6
            if (r8 != 0) goto Ld6
            int r6 = r4 * 2
            int r9 = r9 - r6
            float r6 = (float) r9
            float r6 = r6 * r2
            int r2 = p347qi.a.b(r6)
            int r2 = r2 + r4
            goto Ldc
        Ld6:
            float r4 = (float) r9
            float r4 = r4 * r2
            int r2 = p347qi.a.b(r4)
        Ldc:
            r1.f62967a = r2
        Lde:
            r2 = r10
            r15 = r13
            r13 = r5
            goto L11b
        Le2:
            int r3 = r14.f65019a
            int r5 = r11.f65019a
            int r3 = r3 + r5
            int r5 = r11.f65020b
            int r9 = r14.f65020b
            int r10 = java.lang.Math.max(r5, r9)
            int r5 = r14.f65019a
            int r12 = r5 / 2
            int r5 = r11.f65020b
            int r5 = r10 - r5
            int r5 = r5 / r6
            if (r7 <= 0) goto L10a
            if (r8 != 0) goto L10a
            int r7 = r11.f65019a
            int r8 = r4 * 2
            int r7 = r7 - r8
            float r7 = (float) r7
            float r7 = r7 * r2
            int r2 = p347qi.a.b(r7)
            int r2 = r2 + r4
        L108:
            r13 = r2
            goto L113
        L10a:
            int r4 = r11.f65019a
            float r4 = (float) r4
            float r4 = r4 * r2
            int r2 = p347qi.a.b(r4)
            goto L108
        L113:
            int r2 = r14.f65020b
            int r2 = r10 - r2
            int r2 = r2 / r6
            r1.f62967a = r2
            goto Lde
        L11b:
            z0.A0 r4 = r0.f78391h
            r4.f(r3)
            z0.A0 r0 = r0.f78392i
            r0.f(r2)
            w0.G4 r10 = new w0.G4
            r16 = r1
            r10.<init>(r11, r12, r13, r14, r15, r16)
            bi.y r0 = p042bi.y.f36259a
            r7 = r23
            m1.b0 r0 = r7.G0(r3, r2, r0, r10)
            return r0
        L135:
            r8 = r22
            r7 = r23
            int r5 = r5 + 1
            goto L2b
        L13d:
            Q1.a.c(r6)
            ai.h r0 = new ai.h
            r0.<init>()
            throw r0
        L146:
            r8 = r22
            r7 = r23
            int r5 = r5 + 1
            goto Ld
        L14e:
            Q1.a.c(r6)
            ai.h r0 = new ai.h
            r0.<init>()
            throw r0
    }
}
