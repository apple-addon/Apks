package O;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class B1 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final I.C1255o f13706f = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final I.j1<I.C1255o> f13707a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f13708b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public I.C1255o f13709c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f13710d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f13711e;

    static {
            I.o r0 = new I.o
            r1 = 0
            r0.<init>(r1)
            O.B1.f13706f = r0
            return
    }

    public B1(I.InterfaceC1249l<java.lang.Float> r3) {
            r2 = this;
            r2.<init>()
            I.T0 r0 = I.i1.f6768a
            I.j1 r3 = r3.a(r0)
            r2.f13707a = r3
            r0 = -9223372036854775808
            r2.f13708b = r0
            I.o r3 = O.B1.f13706f
            r2.f13709c = r3
            return
    }

    public final java.lang.Object a(O.C1783x r13, O.C1785y r14, p150gi.c r15) {
            r12 = this;
            boolean r0 = r15 instanceof O.A1
            if (r0 == 0) goto L13
            r0 = r15
            O.A1 r0 = (O.A1) r0
            int r1 = r0.f13699f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f13699f = r1
            goto L18
        L13:
            O.A1 r0 = new O.A1
            r0.<init>(r12, r15)
        L18:
            java.lang.Object r15 = r0.f13697d
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f13699f
            I.o r3 = O.B1.f13706f
            r4 = -9223372036854775808
            r6 = 0
            r7 = 2
            r8 = 0
            r9 = 1
            if (r2 == 0) goto L4e
            if (r2 == r9) goto L40
            if (r2 != r7) goto L38
            ai.f r13 = r0.f13694a
            oi.a r13 = (p308oi.a) r13
            p020ai.r.b(r15)     // Catch: java.lang.Throwable -> L35
            goto Lcf
        L35:
            r13 = move-exception
            goto Ldb
        L38:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L40:
            float r13 = r0.f13696c
            oi.a r14 = r0.f13695b
            ai.f r2 = r0.f13694a
            oi.l r2 = (p308oi.l) r2
            p020ai.r.b(r15)     // Catch: java.lang.Throwable -> L35
            r15 = r14
            r14 = r2
            goto La0
        L4e:
            p020ai.r.b(r15)
            boolean r15 = r12.f13710d
            if (r15 == 0) goto L5a
            java.lang.String r15 = "animateToZero called while previous animation is running"
            R.d.c(r15)
        L5a:
            ei.e r15 = r0.getContext()
            O0.k$a r2 = O0.k.a.f14379a
            ei.e$a r15 = r15.get(r2)
            O0.k r15 = (O0.k) r15
            if (r15 == 0) goto L6d
            float r15 = r15.m()
            goto L6f
        L6d:
            r15 = 1065353216(0x3f800000, float:1.0)
        L6f:
            r12.f13710d = r9
            r11 = r14
            r14 = r13
            r13 = r15
            r15 = r11
        L75:
            float r2 = r12.f13711e     // Catch: java.lang.Throwable -> L35
            float r2 = java.lang.Math.abs(r2)     // Catch: java.lang.Throwable -> L35
            r10 = 1008981770(0x3c23d70a, float:0.01)
            int r2 = (r2 > r10 ? 1 : (r2 == r10 ? 0 : -1))
            if (r2 >= 0) goto L84
        L82:
            r13 = r15
            goto La8
        L84:
            O.y1 r2 = new O.y1     // Catch: java.lang.Throwable -> L35
            r2.<init>(r12, r13, r14)     // Catch: java.lang.Throwable -> L35
            r0.f13694a = r14     // Catch: java.lang.Throwable -> L35
            r0.f13695b = r15     // Catch: java.lang.Throwable -> L35
            r0.f13696c = r13     // Catch: java.lang.Throwable -> L35
            r0.f13699f = r9     // Catch: java.lang.Throwable -> L35
            ei.e r10 = r0.getContext()     // Catch: java.lang.Throwable -> L35
            z0.k0 r10 = p506z0.C6987m0.a(r10)     // Catch: java.lang.Throwable -> L35
            java.lang.Object r2 = r10.o(r2, r0)     // Catch: java.lang.Throwable -> L35
            if (r2 != r1) goto La0
            goto Lce
        La0:
            r15.invoke()     // Catch: java.lang.Throwable -> L35
            int r2 = (r13 > r6 ? 1 : (r13 == r6 ? 0 : -1))
            if (r2 != 0) goto L75
            goto L82
        La8:
            float r15 = r12.f13711e     // Catch: java.lang.Throwable -> L35
            float r15 = java.lang.Math.abs(r15)     // Catch: java.lang.Throwable -> L35
            int r15 = (r15 > r6 ? 1 : (r15 == r6 ? 0 : -1))
            if (r15 != 0) goto Lb3
            goto Ld2
        Lb3:
            O.z1 r15 = new O.z1     // Catch: java.lang.Throwable -> L35
            r2 = 0
            r15.<init>(r12, r2, r14)     // Catch: java.lang.Throwable -> L35
            r0.f13694a = r13     // Catch: java.lang.Throwable -> L35
            r14 = 0
            r0.f13695b = r14     // Catch: java.lang.Throwable -> L35
            r0.f13699f = r7     // Catch: java.lang.Throwable -> L35
            ei.e r14 = r0.getContext()     // Catch: java.lang.Throwable -> L35
            z0.k0 r14 = p506z0.C6987m0.a(r14)     // Catch: java.lang.Throwable -> L35
            java.lang.Object r14 = r14.o(r15, r0)     // Catch: java.lang.Throwable -> L35
            if (r14 != r1) goto Lcf
        Lce:
            return r1
        Lcf:
            r13.invoke()     // Catch: java.lang.Throwable -> L35
        Ld2:
            r12.f13708b = r4
            r12.f13709c = r3
            r12.f13710d = r8
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
        Ldb:
            r12.f13708b = r4
            r12.f13709c = r3
            r12.f13710d = r8
            throw r13
    }
}
