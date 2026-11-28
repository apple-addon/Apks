package androidx.work.impl;

import F5.j;
import Fj.m;
import I.C1260q0;
import N5.G;
import N5.H;
import N5.I;
import N5.J;
import N5.K;
import N5.L;
import N5.M;
import N5.N;
import N5.O;
import N5.P;
import N5.Q;
import N5.S;
import N5.T;
import N5.U;
import N5.V;
import U5.A;
import U5.InterfaceC2428b;
import U5.InterfaceC2434h;
import U5.InterfaceC2437k;
import U5.InterfaceC2440n;
import U5.InterfaceC2445t;
import U5.InterfaceC2448w;
import androidx.room.C2976j;
import androidx.room.y;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import p020ai.l;
import p020ai.t;
import p042bi.x;
import p157h5.a;
import p445vi.d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/work/impl/WorkDatabase_Impl;", "Landroidx/work/impl/WorkDatabase;", "<init>", "()V", "work-runtime_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WorkDatabase_Impl extends WorkDatabase {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final t f34068b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final t f34069c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final t f34070d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f34067a = l.b(new P(this, 0));

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final t f34071e = l.b(new m(this, 2));

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final t f34072f = l.b(new C1260q0(this, 1));

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final t f34073g = l.b(new j(this, 1));

    public WorkDatabase_Impl() {
        int i10 = 0;
        this.f34068b = l.b(new Q(this, i10));
        this.f34069c = l.b(new S(this, i10));
        this.f34070d = l.b(new T(this, i10));
        l.b(new U(this));
    }

    @Override // androidx.work.impl.WorkDatabase
    public final InterfaceC2428b b() {
        return (InterfaceC2428b) this.f34068b.getValue();
    }

    @Override // androidx.work.impl.WorkDatabase
    public final InterfaceC2434h c() {
        return (InterfaceC2434h) this.f34073g.getValue();
    }

    @Override // androidx.room.w
    public final void clearAllTables() {
        performClear(true, "Dependency", "WorkSpec", "WorkTag", "SystemIdInfo", "WorkName", "WorkProgress", "Preference");
    }

    @Override // androidx.room.w
    public final List<a> createAutoMigrations(Map<d<Object>, Object> autoMigrationSpecs) {
        kotlin.jvm.internal.l.g(autoMigrationSpecs, "autoMigrationSpecs");
        ArrayList arrayList = new ArrayList();
        arrayList.add(new G(13, 14));
        arrayList.add(new H());
        arrayList.add(new I(16, 17));
        arrayList.add(new J(17, 18));
        arrayList.add(new K(18, 19));
        arrayList.add(new L());
        arrayList.add(new M(20, 21));
        arrayList.add(new N(22, 23));
        arrayList.add(new O(23, 24));
        return arrayList;
    }

    @Override // androidx.room.w
    public final C2976j createInvalidationTracker() {
        return new C2976j(this, new LinkedHashMap(), new LinkedHashMap(), "Dependency", "WorkSpec", "WorkTag", "SystemIdInfo", "WorkName", "WorkProgress", "Preference");
    }

    @Override // androidx.room.w
    public final y createOpenDelegate() {
        return new V(this);
    }

    @Override // androidx.work.impl.WorkDatabase
    public final InterfaceC2440n d() {
        return (InterfaceC2440n) this.f34070d.getValue();
    }

    @Override // androidx.work.impl.WorkDatabase
    public final InterfaceC2445t e() {
        return (InterfaceC2445t) this.f34071e.getValue();
    }

    @Override // androidx.work.impl.WorkDatabase
    public final InterfaceC2448w f() {
        return (InterfaceC2448w) this.f34072f.getValue();
    }

    @Override // androidx.work.impl.WorkDatabase
    public final A g() {
        return (A) this.f34067a.getValue();
    }

    @Override // androidx.room.w
    public final Set<d<Object>> getRequiredAutoMigrationSpecClasses() {
        return new LinkedHashSet();
    }

    @Override // androidx.room.w
    public final Map<d<?>, List<d<?>>> getRequiredTypeConverterClasses() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        kotlin.jvm.internal.H h3 = kotlin.jvm.internal.G.f62970a;
        d dVarB = h3.b(A.class);
        x xVar = x.f36258a;
        linkedHashMap.put(dVarB, xVar);
        linkedHashMap.put(h3.b(InterfaceC2428b.class), xVar);
        linkedHashMap.put(h3.b(U5.U.class), xVar);
        linkedHashMap.put(h3.b(InterfaceC2440n.class), xVar);
        linkedHashMap.put(h3.b(InterfaceC2445t.class), xVar);
        linkedHashMap.put(h3.b(InterfaceC2448w.class), xVar);
        linkedHashMap.put(h3.b(InterfaceC2434h.class), xVar);
        linkedHashMap.put(h3.b(InterfaceC2437k.class), xVar);
        return linkedHashMap;
    }

    @Override // androidx.work.impl.WorkDatabase
    public final U5.U h() {
        return (U5.U) this.f34069c.getValue();
    }
}
