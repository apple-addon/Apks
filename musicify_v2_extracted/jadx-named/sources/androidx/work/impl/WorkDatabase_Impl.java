package androidx.work.impl;

import ai.C8535l;
import ai.C8543t;
import androidx.room.C9491j;
import androidx.room.InterfaceC9506y;
import bi.C10085x;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19966H;
import kotlin.jvm.internal.C19981l;
import p114F5.C1288j;
import p128Fj.C1464m;
import p170I.C2141q0;
import p279N5.C3852G;
import p279N5.C3853H;
import p279N5.C3854I;
import p279N5.C3855J;
import p279N5.C3856K;
import p279N5.C3857L;
import p279N5.C3858M;
import p279N5.C3859N;
import p279N5.C3860O;
import p279N5.C3861P;
import p279N5.C3862Q;
import p279N5.C3863S;
import p279N5.C3864T;
import p279N5.C3865U;
import p279N5.C3866V;
import p424U5.InterfaceC6617A;
import p424U5.InterfaceC6636U;
import p424U5.InterfaceC6641b;
import p424U5.InterfaceC6647h;
import p424U5.InterfaceC6650k;
import p424U5.InterfaceC6653n;
import p424U5.InterfaceC6659t;
import p424U5.InterfaceC6662w;
import p666h5.AbstractC18874a;
import vi.InterfaceC23815d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Landroidx/work/impl/WorkDatabase_Impl;", "Landroidx/work/impl/WorkDatabase;", "<init>", "()V", "work-runtime_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class WorkDatabase_Impl extends WorkDatabase {

    /* JADX INFO: renamed from: b */
    public final C8543t f34589b;

    /* JADX INFO: renamed from: c */
    public final C8543t f34590c;

    /* JADX INFO: renamed from: d */
    public final C8543t f34591d;

    /* JADX INFO: renamed from: a */
    public final C8543t f34588a = C8535l.m11031b(new C3861P(this, 0));

    /* JADX INFO: renamed from: e */
    public final C8543t f34592e = C8535l.m11031b(new C1464m(this, 2));

    /* JADX INFO: renamed from: f */
    public final C8543t f34593f = C8535l.m11031b(new C2141q0(this, 1));

    /* JADX INFO: renamed from: g */
    public final C8543t f34594g = C8535l.m11031b(new C1288j(this, 1));

    public WorkDatabase_Impl() {
        int i10 = 0;
        this.f34589b = C8535l.m11031b(new C3862Q(this, i10));
        this.f34590c = C8535l.m11031b(new C3863S(this, i10));
        this.f34591d = C8535l.m11031b(new C3864T(this, i10));
        C8535l.m11031b(new C3865U(this));
    }

    @Override // androidx.work.impl.WorkDatabase
    /* JADX INFO: renamed from: b */
    public final InterfaceC6641b mo13935b() {
        return (InterfaceC6641b) this.f34589b.getValue();
    }

    @Override // androidx.work.impl.WorkDatabase
    /* JADX INFO: renamed from: c */
    public final InterfaceC6647h mo13936c() {
        return (InterfaceC6647h) this.f34594g.getValue();
    }

    @Override // androidx.room.AbstractC9504w
    public final void clearAllTables() {
        performClear(true, "Dependency", "WorkSpec", "WorkTag", "SystemIdInfo", "WorkName", "WorkProgress", "Preference");
    }

    @Override // androidx.room.AbstractC9504w
    public final List<AbstractC18874a> createAutoMigrations(Map<InterfaceC23815d<Object>, Object> autoMigrationSpecs) {
        C19981l.m26525g(autoMigrationSpecs, "autoMigrationSpecs");
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C3852G(13, 14));
        arrayList.add(new C3853H());
        arrayList.add(new C3854I(16, 17));
        arrayList.add(new C3855J(17, 18));
        arrayList.add(new C3856K(18, 19));
        arrayList.add(new C3857L());
        arrayList.add(new C3858M(20, 21));
        arrayList.add(new C3859N(22, 23));
        arrayList.add(new C3860O(23, 24));
        return arrayList;
    }

    @Override // androidx.room.AbstractC9504w
    public final C9491j createInvalidationTracker() {
        return new C9491j(this, new LinkedHashMap(), new LinkedHashMap(), "Dependency", "WorkSpec", "WorkTag", "SystemIdInfo", "WorkName", "WorkProgress", "Preference");
    }

    @Override // androidx.room.AbstractC9504w
    public final InterfaceC9506y createOpenDelegate() {
        return new C3866V(this);
    }

    @Override // androidx.work.impl.WorkDatabase
    /* JADX INFO: renamed from: d */
    public final InterfaceC6653n mo13937d() {
        return (InterfaceC6653n) this.f34591d.getValue();
    }

    @Override // androidx.work.impl.WorkDatabase
    /* JADX INFO: renamed from: e */
    public final InterfaceC6659t mo13938e() {
        return (InterfaceC6659t) this.f34592e.getValue();
    }

    @Override // androidx.work.impl.WorkDatabase
    /* JADX INFO: renamed from: f */
    public final InterfaceC6662w mo13939f() {
        return (InterfaceC6662w) this.f34593f.getValue();
    }

    @Override // androidx.work.impl.WorkDatabase
    /* JADX INFO: renamed from: g */
    public final InterfaceC6617A mo13940g() {
        return (InterfaceC6617A) this.f34588a.getValue();
    }

    @Override // androidx.room.AbstractC9504w
    public final Set<InterfaceC23815d<Object>> getRequiredAutoMigrationSpecClasses() {
        return new LinkedHashSet();
    }

    @Override // androidx.room.AbstractC9504w
    public final Map<InterfaceC23815d<?>, List<InterfaceC23815d<?>>> getRequiredTypeConverterClasses() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C19966H c19966h = C19965G.f64588a;
        InterfaceC23815d interfaceC23815dMo26494b = c19966h.mo26494b(InterfaceC6617A.class);
        C10085x c10085x = C10085x.f36819a;
        linkedHashMap.put(interfaceC23815dMo26494b, c10085x);
        linkedHashMap.put(c19966h.mo26494b(InterfaceC6641b.class), c10085x);
        linkedHashMap.put(c19966h.mo26494b(InterfaceC6636U.class), c10085x);
        linkedHashMap.put(c19966h.mo26494b(InterfaceC6653n.class), c10085x);
        linkedHashMap.put(c19966h.mo26494b(InterfaceC6659t.class), c10085x);
        linkedHashMap.put(c19966h.mo26494b(InterfaceC6662w.class), c10085x);
        linkedHashMap.put(c19966h.mo26494b(InterfaceC6647h.class), c10085x);
        linkedHashMap.put(c19966h.mo26494b(InterfaceC6650k.class), c10085x);
        return linkedHashMap;
    }

    @Override // androidx.work.impl.WorkDatabase
    /* JADX INFO: renamed from: h */
    public final InterfaceC6636U mo13941h() {
        return (InterfaceC6636U) this.f34590c.getValue();
    }
}
