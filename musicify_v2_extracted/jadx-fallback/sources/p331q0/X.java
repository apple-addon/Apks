package p331q0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class X {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f69045a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f69046b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f69047c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f69048d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final I.C1231c<O1.f, I.C1255o> f69049e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Q.j f69050f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Q.j f69051g;

    public X(float r2, float r3, float r4, float r5) {
            r1 = this;
            r1.<init>()
            r1.f69045a = r2
            r1.f69046b = r3
            r1.f69047c = r4
            r1.f69048d = r5
            I.c r3 = new I.c
            O1.f r4 = new O1.f
            r4.<init>(r2)
            I.T0 r2 = I.i1.f6770c
            r5 = 0
            r0 = 12
            r3.<init>(r4, r2, r5, r0)
            r1.f69049e = r3
            return
    }

    public final java.lang.Object a(Q.j r6, p150gi.c r7) {
            r5 = this;
            I.c<O1.f, I.o> r0 = r5.f69049e
            boolean r1 = r7 instanceof p331q0.V
            if (r1 == 0) goto L15
            r1 = r7
            q0.V r1 = (p331q0.V) r1
            int r2 = r1.f69033d
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.f69033d = r2
            goto L1a
        L15:
            q0.V r1 = new q0.V
            r1.<init>(r5, r7)
        L1a:
            java.lang.Object r7 = r1.f69031b
            fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
            int r3 = r1.f69033d
            r4 = 1
            if (r3 == 0) goto L35
            if (r3 != r4) goto L2d
            Q.j r6 = r1.f69030a
            p020ai.r.b(r7)     // Catch: java.lang.Throwable -> L2b
            goto L6e
        L2b:
            r7 = move-exception
            goto L73
        L2d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L35:
            p020ai.r.b(r7)
            boolean r7 = r6 instanceof Q.m.b
            if (r7 == 0) goto L3f
            float r7 = r5.f69046b
            goto L4f
        L3f:
            boolean r7 = r6 instanceof Q.g
            if (r7 == 0) goto L46
            float r7 = r5.f69047c
            goto L4f
        L46:
            boolean r7 = r6 instanceof Q.d
            if (r7 == 0) goto L4d
            float r7 = r5.f69048d
            goto L4f
        L4d:
            float r7 = r5.f69045a
        L4f:
            r5.f69051g = r6
            z0.C0 r3 = r0.f6719e     // Catch: java.lang.Throwable -> L2b
            java.lang.Object r3 = r3.getValue()     // Catch: java.lang.Throwable -> L2b
            O1.f r3 = (O1.f) r3     // Catch: java.lang.Throwable -> L2b
            float r3 = r3.f14397a     // Catch: java.lang.Throwable -> L2b
            boolean r3 = O1.f.e(r3, r7)     // Catch: java.lang.Throwable -> L2b
            if (r3 != 0) goto L6e
            Q.j r3 = r5.f69050f     // Catch: java.lang.Throwable -> L2b
            r1.f69030a = r6     // Catch: java.lang.Throwable -> L2b
            r1.f69033d = r4     // Catch: java.lang.Throwable -> L2b
            java.lang.Object r7 = p331q0.O.a(r0, r7, r3, r6, r1)     // Catch: java.lang.Throwable -> L2b
            if (r7 != r2) goto L6e
            return r2
        L6e:
            r5.f69050f = r6
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        L73:
            r5.f69050f = r6
            throw r7
    }

    public final java.lang.Object b(p150gi.c r6) {
            r5 = this;
            boolean r0 = r6 instanceof p331q0.W
            if (r0 == 0) goto L13
            r0 = r6
            q0.W r0 = (p331q0.W) r0
            int r1 = r0.f69037c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f69037c = r1
            goto L18
        L13:
            q0.W r0 = new q0.W
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.f69035a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f69037c
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            p020ai.r.b(r6)     // Catch: java.lang.Throwable -> L27
            goto L6d
        L27:
            r6 = move-exception
            goto L72
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            p020ai.r.b(r6)
            Q.j r6 = r5.f69051g
            boolean r2 = r6 instanceof Q.m.b
            if (r2 == 0) goto L3d
            float r6 = r5.f69046b
            goto L4d
        L3d:
            boolean r2 = r6 instanceof Q.g
            if (r2 == 0) goto L44
            float r6 = r5.f69047c
            goto L4d
        L44:
            boolean r6 = r6 instanceof Q.d
            if (r6 == 0) goto L4b
            float r6 = r5.f69048d
            goto L4d
        L4b:
            float r6 = r5.f69045a
        L4d:
            I.c<O1.f, I.o> r2 = r5.f69049e
            z0.C0 r4 = r2.f6719e
            java.lang.Object r4 = r4.getValue()
            O1.f r4 = (O1.f) r4
            float r4 = r4.f14397a
            boolean r4 = O1.f.e(r4, r6)
            if (r4 != 0) goto L77
            O1.f r4 = new O1.f     // Catch: java.lang.Throwable -> L27
            r4.<init>(r6)     // Catch: java.lang.Throwable -> L27
            r0.f69037c = r3     // Catch: java.lang.Throwable -> L27
            java.lang.Object r6 = r2.e(r4, r0)     // Catch: java.lang.Throwable -> L27
            if (r6 != r1) goto L6d
            return r1
        L6d:
            Q.j r6 = r5.f69051g
            r5.f69050f = r6
            goto L77
        L72:
            Q.j r0 = r5.f69051g
            r5.f69050f = r0
            throw r6
        L77:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
    }
}
