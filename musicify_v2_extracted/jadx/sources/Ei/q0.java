package Ei;

import java.io.Serializable;
import java.util.ArrayList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class q0 implements ek.c, ek.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3468a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f3469b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Serializable f3470c;

    public q0(String str, boolean z10) {
        this.f3468a = 0;
        this.f3470c = str;
        this.f3469b = z10;
    }

    @Override // ek.c
    public byte A0() {
        return f(v());
    }

    @Override // ek.c
    public int B() {
        return m(v());
    }

    @Override // ek.a
    public byte B0(fk.e0 descriptor, int i10) {
        kotlin.jvm.internal.l.g(descriptor, "descriptor");
        return f(t(descriptor, i10));
    }

    @Override // ek.a
    public int C(p088dk.e descriptor, int i10) {
        kotlin.jvm.internal.l.g(descriptor, "descriptor");
        return m(t(descriptor, i10));
    }

    @Override // ek.a
    public long C0(p088dk.e descriptor, int i10) {
        kotlin.jvm.internal.l.g(descriptor, "descriptor");
        return n(t(descriptor, i10));
    }

    @Override // ek.c
    public long I() {
        return n(v());
    }

    @Override // ek.a
    public boolean K(p088dk.e descriptor, int i10) {
        kotlin.jvm.internal.l.g(descriptor, "descriptor");
        return d(t(descriptor, i10));
    }

    @Override // ek.a
    public String M(p088dk.e descriptor, int i10) {
        kotlin.jvm.internal.l.g(descriptor, "descriptor");
        return q(t(descriptor, i10));
    }

    @Override // ek.c
    public int O(p088dk.e enumDescriptor) {
        kotlin.jvm.internal.l.g(enumDescriptor, "enumDescriptor");
        return j(v(), enumDescriptor);
    }

    @Override // ek.a
    public double Q(p088dk.e descriptor, int i10) {
        kotlin.jvm.internal.l.g(descriptor, "descriptor");
        return i(t(descriptor, i10));
    }

    @Override // ek.a
    public ek.c R(fk.e0 descriptor, int i10) {
        kotlin.jvm.internal.l.g(descriptor, "descriptor");
        return l(t(descriptor, i10), descriptor.g(i10));
    }

    @Override // ek.c
    public short U() {
        return o(v());
    }

    @Override // ek.c
    public float V() {
        return k(v());
    }

    @Override // ek.c
    public double X() {
        return i(v());
    }

    public Integer b(q0 visibility) {
        kotlin.jvm.internal.l.g(visibility, "visibility");
        p064ci.c cVar = p0.f3442a;
        if (this == visibility) {
            return 0;
        }
        p064ci.c cVar2 = p0.f3442a;
        Integer num = (Integer) cVar2.get(this);
        Integer num2 = (Integer) cVar2.get(visibility);
        if (num == null || num2 == null || num.equals(num2)) {
            return null;
        }
        return Integer.valueOf(num.intValue() - num2.intValue());
    }

    public abstract boolean d(Object obj);

    @Override // ek.c
    public boolean d0() {
        return d(v());
    }

    @Override // ek.c
    public char e0() {
        return h(v());
    }

    public abstract byte f(Object obj);

    @Override // ek.a
    public short g0(fk.e0 descriptor, int i10) {
        kotlin.jvm.internal.l.g(descriptor, "descriptor");
        return o(t(descriptor, i10));
    }

    public abstract char h(Object obj);

    public abstract double i(Object obj);

    @Override // ek.a
    public Object i0(p088dk.e descriptor, int i10, p044bk.b deserializer, Object obj) {
        kotlin.jvm.internal.l.g(descriptor, "descriptor");
        kotlin.jvm.internal.l.g(deserializer, "deserializer");
        ((ArrayList) this.f3470c).add(t(descriptor, i10));
        kotlin.jvm.internal.l.g(deserializer, "deserializer");
        Object objA0 = a0(deserializer);
        if (!this.f3469b) {
            v();
        }
        this.f3469b = false;
        return objA0;
    }

    public abstract int j(Object obj, p088dk.e eVar);

    public abstract float k(Object obj);

    public abstract ek.c l(Object obj, p088dk.e eVar);

    public abstract int m(Object obj);

    public abstract long n(Object obj);

    public abstract short o(Object obj);

    @Override // ek.a
    public char p(fk.e0 descriptor, int i10) {
        kotlin.jvm.internal.l.g(descriptor, "descriptor");
        return h(t(descriptor, i10));
    }

    @Override // ek.c
    public String p0() {
        return q(v());
    }

    public abstract String q(Object obj);

    public String r(p088dk.e descriptor, int i10) {
        kotlin.jvm.internal.l.g(descriptor, "descriptor");
        return descriptor.e(i10);
    }

    @Override // ek.a
    public float r0(p088dk.e descriptor, int i10) {
        kotlin.jvm.internal.l.g(descriptor, "descriptor");
        return k(t(descriptor, i10));
    }

    public String s() {
        return (String) this.f3470c;
    }

    @Override // ek.c
    public ek.c s0(p088dk.e descriptor) {
        kotlin.jvm.internal.l.g(descriptor, "descriptor");
        return l(v(), descriptor);
    }

    public String t(p088dk.e eVar, int i10) {
        kotlin.jvm.internal.l.g(eVar, "<this>");
        String nestedName = r(eVar, i10);
        kotlin.jvm.internal.l.g(nestedName, "nestedName");
        return nestedName;
    }

    public String toString() {
        switch (this.f3468a) {
            case 0:
                return s();
            default:
                return super.toString();
        }
    }

    public Object v() {
        ArrayList arrayList = (ArrayList) this.f3470c;
        Object objRemove = arrayList.remove(p042bi.o.s(arrayList));
        this.f3469b = true;
        return objRemove;
    }

    public String w() {
        ArrayList arrayList = (ArrayList) this.f3470c;
        return arrayList.isEmpty() ? "$" : p042bi.v.j0(arrayList, ".", "$.", null, null, 60);
    }

    @Override // ek.a
    public Object z0(p088dk.e descriptor, int i10, p044bk.b deserializer, Object obj) {
        kotlin.jvm.internal.l.g(descriptor, "descriptor");
        kotlin.jvm.internal.l.g(deserializer, "deserializer");
        ((ArrayList) this.f3470c).add(t(descriptor, i10));
        Object objA0 = (deserializer.getDescriptor().b() || t0()) ? a0(deserializer) : null;
        if (!this.f3469b) {
            v();
        }
        this.f3469b = false;
        return objA0;
    }

    public q0() {
        this.f3468a = 1;
        this.f3470c = new ArrayList();
    }

    public q0 u() {
        return this;
    }
}
