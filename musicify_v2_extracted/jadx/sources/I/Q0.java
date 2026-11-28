package I;

import F.C1104l;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class Q0 implements ek.d, ek.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f6668a;

    public Q0(int i10) {
        switch (i10) {
            case 1:
                char[] cArr = p103ed.l.f57242a;
                this.f6668a = new ArrayDeque(20);
                break;
            case 2:
                F.B b10 = C1104l.f3644a;
                this.f6668a = new F.B();
                break;
            case 3:
                this.f6668a = new ArrayList();
                break;
            case 4:
                break;
            default:
                this.f6668a = C4.f.h(Boolean.FALSE);
                break;
        }
    }

    public void A(Lc.i iVar) {
        ArrayDeque arrayDeque = (ArrayDeque) this.f6668a;
        if (arrayDeque.size() < 20) {
            arrayDeque.offer(iVar);
        }
    }

    public Object B() {
        ArrayList arrayList = (ArrayList) this.f6668a;
        if (arrayList.isEmpty()) {
            throw new p044bk.i("No tag in stack for requested element");
        }
        return arrayList.remove(p042bi.o.s(arrayList));
    }

    @Override // ek.b
    public void D(p088dk.e descriptor, int i10, float f10) {
        kotlin.jvm.internal.l.g(descriptor, "descriptor");
        k(z(descriptor, i10), f10);
    }

    @Override // ek.d
    public void D0(String value) {
        kotlin.jvm.internal.l.g(value, "value");
        p(B(), value);
    }

    @Override // ek.d
    public void G(p088dk.e enumDescriptor, int i10) {
        kotlin.jvm.internal.l.g(enumDescriptor, "enumDescriptor");
        j(B(), enumDescriptor, i10);
    }

    @Override // ek.d
    public ek.d H(p088dk.e descriptor) {
        kotlin.jvm.internal.l.g(descriptor, "descriptor");
        return l(B(), descriptor);
    }

    @Override // ek.b
    public void L(fk.e0 descriptor, int i10, short s10) {
        kotlin.jvm.internal.l.g(descriptor, "descriptor");
        o(z(descriptor, i10), s10);
    }

    @Override // ek.b
    public void N(p088dk.e descriptor, int i10, double d10) {
        kotlin.jvm.internal.l.g(descriptor, "descriptor");
        i(z(descriptor, i10), d10);
    }

    @Override // ek.b
    public void S(p088dk.e descriptor, int i10, long j10) {
        kotlin.jvm.internal.l.g(descriptor, "descriptor");
        n(j10, z(descriptor, i10));
    }

    @Override // ek.d
    public void T(long j10) {
        n(j10, B());
    }

    @Override // ek.b
    public void Y(int i10, int i11, p088dk.e descriptor) {
        kotlin.jvm.internal.l.g(descriptor, "descriptor");
        m(i11, z(descriptor, i10));
    }

    @Override // ek.b
    public void Z(p088dk.e descriptor, int i10, p044bk.j serializer, Object obj) {
        kotlin.jvm.internal.l.g(descriptor, "descriptor");
        kotlin.jvm.internal.l.g(serializer, "serializer");
        ((ArrayList) this.f6668a).add(z(descriptor, i10));
        x(serializer, obj);
    }

    public abstract String b(p088dk.e eVar, int i10);

    @Override // ek.b
    public void c(p088dk.e descriptor) {
        kotlin.jvm.internal.l.g(descriptor, "descriptor");
        if (!((ArrayList) this.f6668a).isEmpty()) {
            B();
        }
        q(descriptor);
    }

    public abstract void d(Object obj, boolean z10);

    public abstract void f(byte b10, Object obj);

    @Override // ek.d
    public void f0(short s10) {
        o(B(), s10);
    }

    public abstract void h(Object obj, char c10);

    @Override // ek.d
    public void h0(boolean z10) {
        d(B(), z10);
    }

    public abstract void i(Object obj, double d10);

    public abstract void j(Object obj, p088dk.e eVar, int i10);

    @Override // ek.b
    public void j0(fk.e0 descriptor, int i10, char c10) {
        kotlin.jvm.internal.l.g(descriptor, "descriptor");
        h(z(descriptor, i10), c10);
    }

    public abstract void k(Object obj, float f10);

    @Override // ek.d
    public void k0(float f10) {
        k(B(), f10);
    }

    public abstract ek.d l(Object obj, p088dk.e eVar);

    @Override // ek.d
    public void l0(char c10) {
        h(B(), c10);
    }

    public abstract void m(int i10, Object obj);

    public abstract void n(long j10, Object obj);

    public abstract void o(Object obj, short s10);

    @Override // ek.b
    public ek.d o0(fk.e0 descriptor, int i10) {
        kotlin.jvm.internal.l.g(descriptor, "descriptor");
        return l(z(descriptor, i10), descriptor.g(i10));
    }

    public abstract void p(Object obj, String str);

    public abstract void q(p088dk.e eVar);

    @Override // ek.d
    public void r(double d10) {
        i(B(), d10);
    }

    public abstract W.Y s(int i10, int i11, long j10, int i12);

    public List u(W.X x10, int i10, long j10) {
        F.B b10 = (F.B) this.f6668a;
        List list = (List) b10.b(i10);
        if (list != null) {
            return list;
        }
        List<p252m1.Z> listB = x10.b(i10);
        int size = listB.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i11 = 0; i11 < size; i11++) {
            arrayList.add(listB.get(i11).z(j10));
        }
        b10.i(i10, arrayList);
        return arrayList;
    }

    @Override // ek.b
    public void v(p088dk.e descriptor, int i10, p044bk.j serializer, Object obj) {
        kotlin.jvm.internal.l.g(descriptor, "descriptor");
        kotlin.jvm.internal.l.g(serializer, "serializer");
        ((ArrayList) this.f6668a).add(z(descriptor, i10));
        P(serializer, obj);
    }

    @Override // ek.d
    public void w(byte b10) {
        f(b10, B());
    }

    @Override // ek.b
    public void w0(p088dk.e descriptor, int i10, String value) {
        kotlin.jvm.internal.l.g(descriptor, "descriptor");
        kotlin.jvm.internal.l.g(value, "value");
        p(z(descriptor, i10), value);
    }

    @Override // ek.d
    public void x0(int i10) {
        m(i10, B());
    }

    @Override // ek.b
    public void y(p088dk.e descriptor, int i10, boolean z10) {
        kotlin.jvm.internal.l.g(descriptor, "descriptor");
        d(z(descriptor, i10), z10);
    }

    @Override // ek.b
    public void y0(fk.e0 descriptor, int i10, byte b10) {
        kotlin.jvm.internal.l.g(descriptor, "descriptor");
        f(b10, z(descriptor, i10));
    }

    public String z(p088dk.e eVar, int i10) {
        kotlin.jvm.internal.l.g(eVar, "<this>");
        String nestedName = b(eVar, i10);
        kotlin.jvm.internal.l.g(nestedName, "nestedName");
        return nestedName;
    }
}
