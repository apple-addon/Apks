package p004a1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements p004a1.k, p004a1.f, p004a1.i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public F.K<p004a1.a.C0327a, p004a1.e> f28636c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public F.K<p004a1.a.C0327a, p004a1.h> f28637d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public p004a1.a.C0327a f28638e;

    /* JADX INFO: renamed from: a1.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0327a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public V0.f0 f28639a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f28640b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public O1.n f28641c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f28642d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public p004a1.j f28643e;

        public C0327a(V0.f0 r1, long r2, O1.n r4, float r5, p004a1.j r6) {
                r0 = this;
                r0.<init>()
                r0.f28639a = r1
                r0.f28640b = r2
                r0.f28641c = r4
                r0.f28642d = r5
                r0.f28643e = r6
                return
        }

        public static p004a1.a.C0327a a(p004a1.a.C0327a r7) {
                V0.f0 r1 = r7.f28639a
                long r2 = r7.f28640b
                O1.n r4 = r7.f28641c
                float r5 = r7.f28642d
                a1.j r6 = r7.f28643e
                a1.a$a r0 = new a1.a$a
                r0.<init>(r1, r2, r4, r5, r6)
                return r0
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                if (r4 != r5) goto L3
                goto L3e
            L3:
                boolean r0 = r5 instanceof p004a1.a.C0327a
                if (r0 != 0) goto L8
                goto L3c
            L8:
                a1.a$a r5 = (p004a1.a.C0327a) r5
                V0.f0 r0 = r4.f28639a
                V0.f0 r1 = r5.f28639a
                boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
                if (r0 != 0) goto L15
                goto L3c
            L15:
                long r0 = r4.f28640b
                long r2 = r5.f28640b
                boolean r0 = U0.f.a(r0, r2)
                if (r0 != 0) goto L20
                goto L3c
            L20:
                O1.n r0 = r4.f28641c
                O1.n r1 = r5.f28641c
                if (r0 == r1) goto L27
                goto L3c
            L27:
                float r0 = r4.f28642d
                float r1 = r5.f28642d
                int r0 = java.lang.Float.compare(r0, r1)
                if (r0 == 0) goto L32
                goto L3c
            L32:
                a1.j r4 = r4.f28643e
                a1.j r5 = r5.f28643e
                boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
                if (r4 != 0) goto L3e
            L3c:
                r4 = 0
                return r4
            L3e:
                r4 = 1
                return r4
        }

        public final int hashCode() {
                r4 = this;
                V0.f0 r0 = r4.f28639a
                int r0 = r0.hashCode()
                r1 = 31
                int r0 = r0 * r1
                long r2 = r4.f28640b
                int r0 = F9.h.b(r0, r1, r2)
                O1.n r2 = r4.f28641c
                int r2 = r2.hashCode()
                int r2 = r2 + r0
                int r2 = r2 * r1
                float r0 = r4.f28642d
                int r0 = F9.g.b(r0, r2, r1)
                a1.j r4 = r4.f28643e
                if (r4 != 0) goto L23
                r4 = 0
                goto L27
            L23:
                int r4 = r4.hashCode()
            L27:
                int r0 = r0 + r4
                return r0
        }

        public final java.lang.String toString() {
                r3 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "ShadowKey(shape="
                r0.<init>(r1)
                V0.f0 r1 = r3.f28639a
                r0.append(r1)
                java.lang.String r1 = ", size="
                r0.append(r1)
                long r1 = r3.f28640b
                java.lang.String r1 = U0.f.g(r1)
                r0.append(r1)
                java.lang.String r1 = ", layoutDirection="
                r0.append(r1)
                O1.n r1 = r3.f28641c
                r0.append(r1)
                java.lang.String r1 = ", density="
                r0.append(r1)
                float r1 = r3.f28642d
                r0.append(r1)
                java.lang.String r1 = ", shadow="
                r0.append(r1)
                a1.j r3 = r3.f28643e
                r0.append(r3)
                r3 = 41
                r0.append(r3)
                java.lang.String r3 = r0.toString()
                return r3
        }
    }

    @Override // p004a1.k
    public final p004a1.g a(V0.f0 r2, p004a1.j r3) {
            r1 = this;
            a1.g r0 = new a1.g
            r0.<init>(r2, r3, r1)
            return r0
    }

    @Override // p004a1.i
    public final p004a1.h b(V0.f0 r9, long r10, O1.n r12, X0.e r13, p004a1.j r14) {
            r8 = this;
            monitor-enter(r8)
            a1.a$a r0 = r8.f28638e     // Catch: java.lang.Throwable -> L54
            if (r0 != 0) goto L16
            a1.a$a r1 = new a1.a$a     // Catch: java.lang.Throwable -> L54
            V0.a0$a r2 = V0.a0.f23213a     // Catch: java.lang.Throwable -> L54
            O1.n r5 = O1.n.Ltr     // Catch: java.lang.Throwable -> L54
            r7 = 0
            r3 = 0
            r6 = 1065353216(0x3f800000, float:1.0)
            r1.<init>(r2, r3, r5, r6, r7)     // Catch: java.lang.Throwable -> L54
            r8.f28638e = r1     // Catch: java.lang.Throwable -> L54
            r0 = r1
        L16:
            r0.f28639a = r9     // Catch: java.lang.Throwable -> L54
            r0.f28640b = r10     // Catch: java.lang.Throwable -> L54
            r0.f28641c = r12     // Catch: java.lang.Throwable -> L54
            float r1 = r13.getDensity()     // Catch: java.lang.Throwable -> L54
            r0.f28642d = r1     // Catch: java.lang.Throwable -> L54
            r0.f28643e = r14     // Catch: java.lang.Throwable -> L54
            F.K<a1.a$a, a1.h> r1 = r8.f28637d     // Catch: java.lang.Throwable -> L54
            r2 = 0
            if (r1 != 0) goto L30
            F.K r1 = new F.K     // Catch: java.lang.Throwable -> L54
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L54
            r8.f28637d = r1     // Catch: java.lang.Throwable -> L54
        L30:
            java.lang.Object r1 = r1.d(r0)     // Catch: java.lang.Throwable -> L54
            a1.h r1 = (p004a1.h) r1     // Catch: java.lang.Throwable -> L54
            if (r1 != 0) goto L57
            V0.U r9 = r9.a(r10, r12, r13)     // Catch: java.lang.Throwable -> L54
            a1.h r1 = new a1.h     // Catch: java.lang.Throwable -> L54
            r1.<init>(r14, r9)     // Catch: java.lang.Throwable -> L54
            F.K<a1.a$a, a1.h> r9 = r8.f28637d     // Catch: java.lang.Throwable -> L54
            if (r9 != 0) goto L4c
            F.K r9 = new F.K     // Catch: java.lang.Throwable -> L54
            r9.<init>(r2)     // Catch: java.lang.Throwable -> L54
            r8.f28637d = r9     // Catch: java.lang.Throwable -> L54
        L4c:
            a1.a$a r10 = p004a1.a.C0327a.a(r0)     // Catch: java.lang.Throwable -> L54
            r9.m(r10, r1)     // Catch: java.lang.Throwable -> L54
            goto L57
        L54:
            r0 = move-exception
            r9 = r0
            goto L59
        L57:
            monitor-exit(r8)
            return r1
        L59:
            monitor-exit(r8)
            throw r9
    }

    @Override // p004a1.k
    public final p004a1.d c(V0.f0 r2, p004a1.j r3) {
            r1 = this;
            a1.d r0 = new a1.d
            r0.<init>(r2, r3, r1)
            return r0
    }

    @Override // p004a1.f
    public final p004a1.e d(V0.f0 r18, long r19, O1.n r21, X0.e r22, p004a1.j r23) {
            r17 = this;
            r1 = r17
            r0 = r23
            monitor-enter(r17)
            a1.a$a r2 = r1.f28638e     // Catch: java.lang.Throwable -> L71
            if (r2 != 0) goto L1a
            a1.a$a r3 = new a1.a$a     // Catch: java.lang.Throwable -> L71
            V0.a0$a r4 = V0.a0.f23213a     // Catch: java.lang.Throwable -> L71
            O1.n r7 = O1.n.Ltr     // Catch: java.lang.Throwable -> L71
            r9 = 0
            r5 = 0
            r8 = 1065353216(0x3f800000, float:1.0)
            r3.<init>(r4, r5, r7, r8, r9)     // Catch: java.lang.Throwable -> L71
            r1.f28638e = r3     // Catch: java.lang.Throwable -> L71
            r2 = r3
        L1a:
            r3 = r18
            r2.f28639a = r3     // Catch: java.lang.Throwable -> L71
            r4 = r19
            r2.f28640b = r4     // Catch: java.lang.Throwable -> L71
            r6 = r21
            r2.f28641c = r6     // Catch: java.lang.Throwable -> L71
            float r7 = r22.getDensity()     // Catch: java.lang.Throwable -> L71
            r2.f28642d = r7     // Catch: java.lang.Throwable -> L71
            a1.j r8 = new a1.j     // Catch: java.lang.Throwable -> L71
            int r7 = r0.f28669d     // Catch: java.lang.Throwable -> L71
            float r9 = r0.f28666a     // Catch: java.lang.Throwable -> L71
            float r10 = r0.f28667b     // Catch: java.lang.Throwable -> L71
            long r13 = r0.f28670e     // Catch: java.lang.Throwable -> L71
            float r15 = r0.f28671f     // Catch: java.lang.Throwable -> L71
            r11 = 0
            r16 = r7
            r8.<init>(r9, r10, r11, r13, r15, r16)     // Catch: java.lang.Throwable -> L71
            r2.f28643e = r8     // Catch: java.lang.Throwable -> L71
            F.K<a1.a$a, a1.e> r7 = r1.f28636c     // Catch: java.lang.Throwable -> L71
            r8 = 0
            if (r7 != 0) goto L4d
            F.K r7 = new F.K     // Catch: java.lang.Throwable -> L71
            r7.<init>(r8)     // Catch: java.lang.Throwable -> L71
            r1.f28636c = r7     // Catch: java.lang.Throwable -> L71
        L4d:
            java.lang.Object r7 = r7.d(r2)     // Catch: java.lang.Throwable -> L71
            a1.e r7 = (p004a1.e) r7     // Catch: java.lang.Throwable -> L71
            if (r7 != 0) goto L73
            V0.U r3 = r18.a(r19, r21, r22)     // Catch: java.lang.Throwable -> L71
            a1.e r7 = new a1.e     // Catch: java.lang.Throwable -> L71
            r7.<init>(r0, r3)     // Catch: java.lang.Throwable -> L71
            F.K<a1.a$a, a1.e> r0 = r1.f28636c     // Catch: java.lang.Throwable -> L71
            if (r0 != 0) goto L69
            F.K r0 = new F.K     // Catch: java.lang.Throwable -> L71
            r0.<init>(r8)     // Catch: java.lang.Throwable -> L71
            r1.f28636c = r0     // Catch: java.lang.Throwable -> L71
        L69:
            a1.a$a r2 = p004a1.a.C0327a.a(r2)     // Catch: java.lang.Throwable -> L71
            r0.m(r2, r7)     // Catch: java.lang.Throwable -> L71
            goto L73
        L71:
            r0 = move-exception
            goto L75
        L73:
            monitor-exit(r17)
            return r7
        L75:
            monitor-exit(r17)
            throw r0
    }
}
