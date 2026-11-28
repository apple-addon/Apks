package androidx.work.impl;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/work/impl/WorkDatabase_Impl;", "Landroidx/work/impl/WorkDatabase;", "<init>", "()V", "work-runtime_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WorkDatabase_Impl extends androidx.work.impl.WorkDatabase {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p020ai.t f34067a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p020ai.t f34068b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p020ai.t f34069c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p020ai.t f34070d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p020ai.t f34071e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p020ai.t f34072f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p020ai.t f34073g;

    public WorkDatabase_Impl() {
            r2 = this;
            r2.<init>()
            N5.P r0 = new N5.P
            r1 = 0
            r0.<init>(r2, r1)
            ai.t r0 = p020ai.l.b(r0)
            r2.f34067a = r0
            N5.Q r0 = new N5.Q
            r0.<init>(r2, r1)
            ai.t r0 = p020ai.l.b(r0)
            r2.f34068b = r0
            N5.S r0 = new N5.S
            r0.<init>(r2, r1)
            ai.t r0 = p020ai.l.b(r0)
            r2.f34069c = r0
            N5.T r0 = new N5.T
            r0.<init>(r2, r1)
            ai.t r0 = p020ai.l.b(r0)
            r2.f34070d = r0
            Fj.m r0 = new Fj.m
            r1 = 2
            r0.<init>(r2, r1)
            ai.t r0 = p020ai.l.b(r0)
            r2.f34071e = r0
            I.q0 r0 = new I.q0
            r1 = 1
            r0.<init>(r2, r1)
            ai.t r0 = p020ai.l.b(r0)
            r2.f34072f = r0
            F5.j r0 = new F5.j
            r0.<init>(r2, r1)
            ai.t r0 = p020ai.l.b(r0)
            r2.f34073g = r0
            N5.U r0 = new N5.U
            r0.<init>(r2)
            p020ai.l.b(r0)
            return
    }

    @Override // androidx.work.impl.WorkDatabase
    public final U5.InterfaceC2428b b() {
            r0 = this;
            ai.t r0 = r0.f34068b
            java.lang.Object r0 = r0.getValue()
            U5.b r0 = (U5.InterfaceC2428b) r0
            return r0
    }

    @Override // androidx.work.impl.WorkDatabase
    public final U5.InterfaceC2434h c() {
            r0 = this;
            ai.t r0 = r0.f34073g
            java.lang.Object r0 = r0.getValue()
            U5.h r0 = (U5.InterfaceC2434h) r0
            return r0
    }

    @Override // androidx.room.w
    public final void clearAllTables() {
            r7 = this;
            java.lang.String r5 = "WorkProgress"
            java.lang.String r6 = "Preference"
            java.lang.String r0 = "Dependency"
            java.lang.String r1 = "WorkSpec"
            java.lang.String r2 = "WorkTag"
            java.lang.String r3 = "SystemIdInfo"
            java.lang.String r4 = "WorkName"
            java.lang.String[] r0 = new java.lang.String[]{r0, r1, r2, r3, r4, r5, r6}
            r1 = 1
            r7.performClear(r1, r0)
            return
    }

    @Override // androidx.room.w
    public final java.util.List<p157h5.a> createAutoMigrations(java.util.Map<p445vi.d<java.lang.Object>, java.lang.Object> r3) {
            r2 = this;
            java.lang.String r2 = "autoMigrationSpecs"
            kotlin.jvm.internal.l.g(r3, r2)
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            N5.G r3 = new N5.G
            r0 = 13
            r1 = 14
            r3.<init>(r0, r1)
            r2.add(r3)
            N5.H r3 = new N5.H
            r3.<init>()
            r2.add(r3)
            N5.I r3 = new N5.I
            r0 = 16
            r1 = 17
            r3.<init>(r0, r1)
            r2.add(r3)
            N5.J r3 = new N5.J
            r0 = 18
            r3.<init>(r1, r0)
            r2.add(r3)
            N5.K r3 = new N5.K
            r1 = 19
            r3.<init>(r0, r1)
            r2.add(r3)
            N5.L r3 = new N5.L
            r3.<init>()
            r2.add(r3)
            N5.M r3 = new N5.M
            r0 = 20
            r1 = 21
            r3.<init>(r0, r1)
            r2.add(r3)
            N5.N r3 = new N5.N
            r0 = 22
            r1 = 23
            r3.<init>(r0, r1)
            r2.add(r3)
            N5.O r3 = new N5.O
            r0 = 24
            r3.<init>(r1, r0)
            r2.add(r3)
            return r2
    }

    @Override // androidx.room.w
    public final androidx.room.C2976j createInvalidationTracker() {
            r10 = this;
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
            androidx.room.j r2 = new androidx.room.j
            java.lang.String r6 = "SystemIdInfo"
            java.lang.String r7 = "WorkName"
            java.lang.String r3 = "Dependency"
            java.lang.String r4 = "WorkSpec"
            java.lang.String r5 = "WorkTag"
            java.lang.String r8 = "WorkProgress"
            java.lang.String r9 = "Preference"
            java.lang.String[] r3 = new java.lang.String[]{r3, r4, r5, r6, r7, r8, r9}
            r2.<init>(r10, r0, r1, r3)
            return r2
    }

    @Override // androidx.room.w
    public final androidx.room.y createOpenDelegate() {
            r1 = this;
            N5.V r0 = new N5.V
            r0.<init>(r1)
            return r0
    }

    @Override // androidx.work.impl.WorkDatabase
    public final U5.InterfaceC2440n d() {
            r0 = this;
            ai.t r0 = r0.f34070d
            java.lang.Object r0 = r0.getValue()
            U5.n r0 = (U5.InterfaceC2440n) r0
            return r0
    }

    @Override // androidx.work.impl.WorkDatabase
    public final U5.InterfaceC2445t e() {
            r0 = this;
            ai.t r0 = r0.f34071e
            java.lang.Object r0 = r0.getValue()
            U5.t r0 = (U5.InterfaceC2445t) r0
            return r0
    }

    @Override // androidx.work.impl.WorkDatabase
    public final U5.InterfaceC2448w f() {
            r0 = this;
            ai.t r0 = r0.f34072f
            java.lang.Object r0 = r0.getValue()
            U5.w r0 = (U5.InterfaceC2448w) r0
            return r0
    }

    @Override // androidx.work.impl.WorkDatabase
    public final U5.A g() {
            r0 = this;
            ai.t r0 = r0.f34067a
            java.lang.Object r0 = r0.getValue()
            U5.A r0 = (U5.A) r0
            return r0
    }

    @Override // androidx.room.w
    public final java.util.Set<p445vi.d<java.lang.Object>> getRequiredAutoMigrationSpecClasses() {
            r0 = this;
            java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
            r0.<init>()
            return r0
    }

    @Override // androidx.room.w
    public final java.util.Map<p445vi.d<?>, java.util.List<p445vi.d<?>>> getRequiredTypeConverterClasses() {
            r3 = this;
            java.util.LinkedHashMap r3 = new java.util.LinkedHashMap
            r3.<init>()
            kotlin.jvm.internal.H r0 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<U5.A> r1 = U5.A.class
            vi.d r1 = r0.b(r1)
            bi.x r2 = p042bi.x.f36258a
            r3.put(r1, r2)
            java.lang.Class<U5.b> r1 = U5.InterfaceC2428b.class
            vi.d r1 = r0.b(r1)
            r3.put(r1, r2)
            java.lang.Class<U5.U> r1 = U5.U.class
            vi.d r1 = r0.b(r1)
            r3.put(r1, r2)
            java.lang.Class<U5.n> r1 = U5.InterfaceC2440n.class
            vi.d r1 = r0.b(r1)
            r3.put(r1, r2)
            java.lang.Class<U5.t> r1 = U5.InterfaceC2445t.class
            vi.d r1 = r0.b(r1)
            r3.put(r1, r2)
            java.lang.Class<U5.w> r1 = U5.InterfaceC2448w.class
            vi.d r1 = r0.b(r1)
            r3.put(r1, r2)
            java.lang.Class<U5.h> r1 = U5.InterfaceC2434h.class
            vi.d r1 = r0.b(r1)
            r3.put(r1, r2)
            java.lang.Class<U5.k> r1 = U5.InterfaceC2437k.class
            vi.d r0 = r0.b(r1)
            r3.put(r0, r2)
            return r3
    }

    @Override // androidx.work.impl.WorkDatabase
    public final U5.U h() {
            r0 = this;
            ai.t r0 = r0.f34069c
            java.lang.Object r0 = r0.getValue()
            U5.U r0 = (U5.U) r0
            return r0
    }
}
