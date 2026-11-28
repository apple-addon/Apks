package p106Ei;

import bi.C10076o;
import bi.C10083v;
import ci.C10360c;
import dk.InterfaceC18177e;
import fk.C18546e0;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.jvm.internal.C19981l;
import p569bk.InterfaceC10090b;
import p627ek.InterfaceC18338a;
import p627ek.InterfaceC18340c;

/* JADX INFO: renamed from: Ei.q0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC1163q0 implements InterfaceC18340c, InterfaceC18338a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3477a;

    /* JADX INFO: renamed from: b */
    public boolean f3478b;

    /* JADX INFO: renamed from: c */
    public final Serializable f3479c;

    public AbstractC1163q0(String str, boolean z10) {
        this.f3477a = 0;
        this.f3479c = str;
        this.f3478b = z10;
    }

    @Override // p627ek.InterfaceC18340c
    /* JADX INFO: renamed from: A0 */
    public byte mo1924A0() {
        return mo1942f(m1961v());
    }

    @Override // p627ek.InterfaceC18340c
    /* JADX INFO: renamed from: B */
    public int mo1925B() {
        return mo1950m(m1961v());
    }

    @Override // p627ek.InterfaceC18338a
    /* JADX INFO: renamed from: B0 */
    public byte mo1926B0(C18546e0 descriptor, int i10) {
        C19981l.m26525g(descriptor, "descriptor");
        return mo1942f(m1959t(descriptor, i10));
    }

    @Override // p627ek.InterfaceC18338a
    /* JADX INFO: renamed from: C */
    public int mo1927C(InterfaceC18177e descriptor, int i10) {
        C19981l.m26525g(descriptor, "descriptor");
        return mo1950m(m1959t(descriptor, i10));
    }

    @Override // p627ek.InterfaceC18338a
    /* JADX INFO: renamed from: C0 */
    public long mo1928C0(InterfaceC18177e descriptor, int i10) {
        C19981l.m26525g(descriptor, "descriptor");
        return mo1951n(m1959t(descriptor, i10));
    }

    @Override // p627ek.InterfaceC18340c
    /* JADX INFO: renamed from: I */
    public long mo1929I() {
        return mo1951n(m1961v());
    }

    @Override // p627ek.InterfaceC18338a
    /* JADX INFO: renamed from: K */
    public boolean mo1930K(InterfaceC18177e descriptor, int i10) {
        C19981l.m26525g(descriptor, "descriptor");
        return mo1939d(m1959t(descriptor, i10));
    }

    @Override // p627ek.InterfaceC18338a
    /* JADX INFO: renamed from: M */
    public String mo1931M(InterfaceC18177e descriptor, int i10) {
        C19981l.m26525g(descriptor, "descriptor");
        return mo1955q(m1959t(descriptor, i10));
    }

    @Override // p627ek.InterfaceC18340c
    /* JADX INFO: renamed from: O */
    public int mo1932O(InterfaceC18177e enumDescriptor) {
        C19981l.m26525g(enumDescriptor, "enumDescriptor");
        return mo1947j(m1961v(), enumDescriptor);
    }

    @Override // p627ek.InterfaceC18338a
    /* JADX INFO: renamed from: Q */
    public double mo1933Q(InterfaceC18177e descriptor, int i10) {
        C19981l.m26525g(descriptor, "descriptor");
        return mo1945i(m1959t(descriptor, i10));
    }

    @Override // p627ek.InterfaceC18338a
    /* JADX INFO: renamed from: R */
    public InterfaceC18340c mo1934R(C18546e0 descriptor, int i10) {
        C19981l.m26525g(descriptor, "descriptor");
        return mo1949l(m1959t(descriptor, i10), descriptor.mo24200g(i10));
    }

    @Override // p627ek.InterfaceC18340c
    /* JADX INFO: renamed from: U */
    public short mo1935U() {
        return mo1952o(m1961v());
    }

    @Override // p627ek.InterfaceC18340c
    /* JADX INFO: renamed from: V */
    public float mo1936V() {
        return mo1948k(m1961v());
    }

    @Override // p627ek.InterfaceC18340c
    /* JADX INFO: renamed from: X */
    public double mo1937X() {
        return mo1945i(m1961v());
    }

    /* JADX INFO: renamed from: b */
    public Integer mo1938b(AbstractC1163q0 visibility) {
        C19981l.m26525g(visibility, "visibility");
        C10360c c10360c = C1161p0.f3450a;
        if (this == visibility) {
            return 0;
        }
        C10360c c10360c2 = C1161p0.f3450a;
        Integer num = (Integer) c10360c2.get(this);
        Integer num2 = (Integer) c10360c2.get(visibility);
        if (num == null || num2 == null || num.equals(num2)) {
            return null;
        }
        return Integer.valueOf(num.intValue() - num2.intValue());
    }

    /* JADX INFO: renamed from: d */
    public abstract boolean mo1939d(Object obj);

    @Override // p627ek.InterfaceC18340c
    /* JADX INFO: renamed from: d0 */
    public boolean mo1940d0() {
        return mo1939d(m1961v());
    }

    @Override // p627ek.InterfaceC18340c
    /* JADX INFO: renamed from: e0 */
    public char mo1941e0() {
        return mo1944h(m1961v());
    }

    /* JADX INFO: renamed from: f */
    public abstract byte mo1942f(Object obj);

    @Override // p627ek.InterfaceC18338a
    /* JADX INFO: renamed from: g0 */
    public short mo1943g0(C18546e0 descriptor, int i10) {
        C19981l.m26525g(descriptor, "descriptor");
        return mo1952o(m1959t(descriptor, i10));
    }

    /* JADX INFO: renamed from: h */
    public abstract char mo1944h(Object obj);

    /* JADX INFO: renamed from: i */
    public abstract double mo1945i(Object obj);

    @Override // p627ek.InterfaceC18338a
    /* JADX INFO: renamed from: i0 */
    public Object mo1946i0(InterfaceC18177e descriptor, int i10, InterfaceC10090b deserializer, Object obj) {
        C19981l.m26525g(descriptor, "descriptor");
        C19981l.m26525g(deserializer, "deserializer");
        ((ArrayList) this.f3479c).add(m1959t(descriptor, i10));
        C19981l.m26525g(deserializer, "deserializer");
        Object objMo24453a0 = mo24453a0(deserializer);
        if (!this.f3478b) {
            m1961v();
        }
        this.f3478b = false;
        return objMo24453a0;
    }

    /* JADX INFO: renamed from: j */
    public abstract int mo1947j(Object obj, InterfaceC18177e interfaceC18177e);

    /* JADX INFO: renamed from: k */
    public abstract float mo1948k(Object obj);

    /* JADX INFO: renamed from: l */
    public abstract InterfaceC18340c mo1949l(Object obj, InterfaceC18177e interfaceC18177e);

    /* JADX INFO: renamed from: m */
    public abstract int mo1950m(Object obj);

    /* JADX INFO: renamed from: n */
    public abstract long mo1951n(Object obj);

    /* JADX INFO: renamed from: o */
    public abstract short mo1952o(Object obj);

    @Override // p627ek.InterfaceC18338a
    /* JADX INFO: renamed from: p */
    public char mo1953p(C18546e0 descriptor, int i10) {
        C19981l.m26525g(descriptor, "descriptor");
        return mo1944h(m1959t(descriptor, i10));
    }

    @Override // p627ek.InterfaceC18340c
    /* JADX INFO: renamed from: p0 */
    public String mo1954p0() {
        return mo1955q(m1961v());
    }

    /* JADX INFO: renamed from: q */
    public abstract String mo1955q(Object obj);

    /* JADX INFO: renamed from: r */
    public String mo1956r(InterfaceC18177e descriptor, int i10) {
        C19981l.m26525g(descriptor, "descriptor");
        return descriptor.mo24198e(i10);
    }

    @Override // p627ek.InterfaceC18338a
    /* JADX INFO: renamed from: r0 */
    public float mo1957r0(InterfaceC18177e descriptor, int i10) {
        C19981l.m26525g(descriptor, "descriptor");
        return mo1948k(m1959t(descriptor, i10));
    }

    /* JADX INFO: renamed from: s */
    public String mo1915s() {
        return (String) this.f3479c;
    }

    @Override // p627ek.InterfaceC18340c
    /* JADX INFO: renamed from: s0 */
    public InterfaceC18340c mo1958s0(InterfaceC18177e descriptor) {
        C19981l.m26525g(descriptor, "descriptor");
        return mo1949l(m1961v(), descriptor);
    }

    /* JADX INFO: renamed from: t */
    public String m1959t(InterfaceC18177e interfaceC18177e, int i10) {
        C19981l.m26525g(interfaceC18177e, "<this>");
        String nestedName = mo1956r(interfaceC18177e, i10);
        C19981l.m26525g(nestedName, "nestedName");
        return nestedName;
    }

    public String toString() {
        switch (this.f3477a) {
            case 0:
                return mo1915s();
            default:
                return super.toString();
        }
    }

    /* JADX INFO: renamed from: v */
    public Object m1961v() {
        ArrayList arrayList = (ArrayList) this.f3479c;
        Object objRemove = arrayList.remove(C10076o.m14389s(arrayList));
        this.f3478b = true;
        return objRemove;
    }

    /* JADX INFO: renamed from: w */
    public String m1962w() {
        ArrayList arrayList = (ArrayList) this.f3479c;
        return arrayList.isEmpty() ? "$" : C10083v.m14454j0(arrayList, ".", "$.", null, null, 60);
    }

    @Override // p627ek.InterfaceC18338a
    /* JADX INFO: renamed from: z0 */
    public Object mo1963z0(InterfaceC18177e descriptor, int i10, InterfaceC10090b deserializer, Object obj) {
        C19981l.m26525g(descriptor, "descriptor");
        C19981l.m26525g(deserializer, "deserializer");
        ((ArrayList) this.f3479c).add(m1959t(descriptor, i10));
        Object objMo24453a0 = (deserializer.getDescriptor().mo24195b() || mo24120t0()) ? mo24453a0(deserializer) : null;
        if (!this.f3478b) {
            m1961v();
        }
        this.f3478b = false;
        return objMo24453a0;
    }

    public AbstractC1163q0() {
        this.f3477a = 1;
        this.f3479c = new ArrayList();
    }

    /* JADX INFO: renamed from: u */
    public AbstractC1163q0 mo1960u() {
        return this;
    }
}
