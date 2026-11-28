package p213k0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p270n0.e<p270n0.d> f61756a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p506z0.C0 f61757b;

    public h(int r2) {
            r1 = this;
            n0.e r2 = new n0.e
            r0 = 0
            r2.<init>(r0)
            r1.<init>()
            r1.f61756a = r2
            r2 = 0
            z0.C0 r2 = C4.f.h(r2)
            r1.f61757b = r2
            return
    }

    public final void a() {
            r7 = this;
            z0.C0 r0 = r7.f61757b
            M0.g r1 = M0.g.a.a()
            r2 = 0
            if (r1 == 0) goto Le
            oi.l r3 = r1.e()
            goto Lf
        Le:
            r3 = r2
        Lf:
            M0.g r4 = M0.g.a.b(r1)
            java.lang.Object r5 = r0.getValue()     // Catch: java.lang.Throwable -> L41
            n0.d r5 = (p270n0.d) r5     // Catch: java.lang.Throwable -> L41
            M0.g.a.d(r1, r4, r3)
            if (r5 == 0) goto L3d
            n0.e<n0.d> r7 = r7.f61756a
            M0.q<T> r1 = r7.f65657c
            r1.clear()
        L25:
            M0.q<T> r3 = r7.f65656b
            int r4 = r3.size()
            int r6 = r1.size()
            int r6 = r6 + r4
            int r4 = r7.f65655a
            int r4 = r4 + (-1)
            if (r6 <= r4) goto L3a
            p042bi.s.L(r3)
            goto L25
        L3a:
            r3.add(r5)
        L3d:
            r0.setValue(r2)
            return
        L41:
            r7 = move-exception
            M0.g.a.d(r1, r4, r3)
            throw r7
    }

    public final void b(p270n0.d r25) {
            r24 = this;
            r0 = r24
            r1 = r25
            z0.C0 r2 = r0.f61757b
            M0.g r3 = M0.g.a.a()
            r4 = 0
            if (r3 == 0) goto L12
            oi.l r5 = r3.e()
            goto L13
        L12:
            r5 = r4
        L13:
            M0.g r6 = M0.g.a.b(r3)
            java.lang.Object r7 = r2.getValue()     // Catch: java.lang.Throwable -> L10e
            n0.d r7 = (p270n0.d) r7     // Catch: java.lang.Throwable -> L10e
            M0.g.a.d(r3, r6, r5)
            if (r7 != 0) goto L26
            r2.setValue(r1)
            return
        L26:
            boolean r3 = r7.f65653g
            if (r3 == 0) goto L101
            boolean r3 = r1.f65653g
            if (r3 != 0) goto L30
            goto L101
        L30:
            long r5 = r1.f65652f
            long r8 = r7.f65652f
            int r3 = (r5 > r8 ? 1 : (r5 == r8 ? 0 : -1))
            if (r3 < 0) goto L101
            long r5 = r5 - r8
            r3 = 5000(0x1388, float:7.006E-42)
            long r8 = (long) r3
            int r3 = (r5 > r8 ? 1 : (r5 == r8 ? 0 : -1))
            if (r3 < 0) goto L42
            goto L101
        L42:
            java.lang.String r3 = r7.f65649c
            java.lang.String r5 = "\n"
            boolean r6 = kotlin.jvm.internal.l.c(r3, r5)
            if (r6 != 0) goto L101
            java.lang.String r6 = "\r\n"
            boolean r8 = kotlin.jvm.internal.l.c(r3, r6)
            if (r8 == 0) goto L56
            goto L101
        L56:
            java.lang.String r8 = r1.f65649c
            boolean r5 = kotlin.jvm.internal.l.c(r8, r5)
            if (r5 != 0) goto L101
            boolean r5 = kotlin.jvm.internal.l.c(r8, r6)
            if (r5 == 0) goto L66
            goto L101
        L66:
            n0.b r5 = r1.f65654h
            n0.b r6 = r7.f65654h
            if (r6 == r5) goto L6e
            goto L101
        L6e:
            n0.b r5 = p270n0.b.Insert
            int r9 = r7.f65647a
            int r10 = r1.f65647a
            if (r6 != r5) goto L9b
            int r5 = r3.length()
            int r5 = r5 + r9
            if (r5 != r10) goto L9b
            n0.d r11 = new n0.d
            java.lang.String r14 = A.c.d(r3, r8)
            long r3 = r1.f65651e
            r22 = 64
            int r12 = r7.f65647a
            java.lang.String r13 = ""
            long r5 = r7.f65650d
            long r7 = r7.f65652f
            r21 = 0
            r17 = r3
            r15 = r5
            r19 = r7
            r11.<init>(r12, r13, r14, r15, r17, r19, r21, r22)
        L99:
            r4 = r11
            goto L101
        L9b:
            n0.b r3 = p270n0.b.Delete
            if (r6 != r3) goto L101
            n0.a r3 = r7.a()
            n0.a r5 = r1.a()
            if (r3 != r5) goto L101
            n0.a r3 = r7.a()
            n0.a r5 = p270n0.a.Start
            if (r3 == r5) goto Lb9
            n0.a r3 = r7.a()
            n0.a r5 = p270n0.a.End
            if (r3 != r5) goto L101
        Lb9:
            java.lang.String r3 = r1.f65648b
            int r5 = r3.length()
            int r5 = r5 + r10
            java.lang.String r6 = r7.f65648b
            if (r9 != r5) goto Le1
            n0.d r11 = new n0.d
            java.lang.String r13 = A.c.d(r3, r6)
            long r3 = r1.f65651e
            r22 = 64
            int r12 = r1.f65647a
            java.lang.String r14 = ""
            long r5 = r7.f65650d
            long r7 = r7.f65652f
            r21 = 0
            r17 = r3
            r15 = r5
            r19 = r7
            r11.<init>(r12, r13, r14, r15, r17, r19, r21, r22)
            goto L99
        Le1:
            int r13 = r7.f65647a
            if (r13 != r10) goto L101
            n0.d r12 = new n0.d
            java.lang.String r14 = A.c.d(r6, r3)
            long r3 = r1.f65651e
            r23 = 64
            java.lang.String r15 = ""
            long r5 = r7.f65650d
            long r7 = r7.f65652f
            r22 = 0
            r18 = r3
            r16 = r5
            r20 = r7
            r12.<init>(r13, r14, r15, r16, r18, r20, r22, r23)
            r4 = r12
        L101:
            if (r4 == 0) goto L107
            r2.setValue(r4)
            return
        L107:
            r0.a()
            r2.setValue(r1)
            return
        L10e:
            r0 = move-exception
            M0.g.a.d(r3, r6, r5)
            throw r0
    }
}
