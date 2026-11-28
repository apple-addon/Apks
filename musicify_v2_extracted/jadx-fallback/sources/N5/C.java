package N5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C extends p082de.AbstractC4927f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final N5.Z f12977b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f12978c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final M5.j f12979d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.util.List<? extends M5.E> f12980e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.util.ArrayList f12981f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final java.util.ArrayList f12982g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f12983h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public M5.w f12984j;

    static {
            java.lang.String r0 = "WorkContinuationImpl"
            M5.r.b(r0)
            return
    }

    public C() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public C(N5.Z r5, java.lang.String r6, M5.j r7, java.util.List r8) {
            r4 = this;
            r0 = 4
            r4.<init>(r0)
            r4.f12977b = r5
            r4.f12978c = r6
            r4.f12979d = r7
            r4.f12980e = r8
            java.util.ArrayList r5 = new java.util.ArrayList
            int r6 = r8.size()
            r5.<init>(r6)
            r4.f12981f = r5
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            r4.f12982g = r5
            r5 = 0
        L1f:
            int r6 = r8.size()
            if (r5 >= r6) goto L63
            M5.j r6 = M5.j.REPLACE
            if (r7 != r6) goto L45
            java.lang.Object r6 = r8.get(r5)
            M5.E r6 = (M5.E) r6
            U5.z r6 = r6.f12241b
            long r0 = r6.f22188u
            r2 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            int r6 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r6 != 0) goto L3d
            goto L45
        L3d:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r5 = "Next Schedule Time Override must be used with ExistingPeriodicWorkPolicyUPDATE (preferably) or KEEP"
            r4.<init>(r5)
            throw r4
        L45:
            java.lang.Object r6 = r8.get(r5)
            M5.E r6 = (M5.E) r6
            java.util.UUID r6 = r6.f12240a
            java.lang.String r6 = r6.toString()
            java.lang.String r0 = "toString(...)"
            kotlin.jvm.internal.l.f(r6, r0)
            java.util.ArrayList r0 = r4.f12981f
            r0.add(r6)
            java.util.ArrayList r0 = r4.f12982g
            r0.add(r6)
            int r5 = r5 + 1
            goto L1f
        L63:
            return
    }

    public static java.util.HashSet i1(N5.C r1) {
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            r1.getClass()
            return r0
    }

    public final M5.v h1() {
            r5 = this;
            boolean r0 = r5.f12983h
            if (r0 != 0) goto L31
            N5.Z r0 = r5.f12977b
            androidx.work.a r1 = r0.f13010b
            M5.c r1 = r1.f34061m
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "EnqueueRunnable_"
            r2.<init>(r3)
            M5.j r3 = r5.f12979d
            java.lang.String r3 = r3.name()
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            V5.b r0 = r0.f13012d
            androidx.work.impl.utils.m r0 = r0.b()
            N5.B r3 = new N5.B
            r4 = 0
            r3.<init>(r5, r4)
            M5.w r0 = M5.z.a(r1, r2, r0, r3)
            r5.f12984j = r0
            goto L3f
        L31:
            M5.r r0 = M5.r.a()
            java.util.ArrayList r1 = r5.f12981f
            java.lang.String r2 = ", "
            android.text.TextUtils.join(r2, r1)
            r0.getClass()
        L3f:
            M5.w r5 = r5.f12984j
            return r5
    }
}
