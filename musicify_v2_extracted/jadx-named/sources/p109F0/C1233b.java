package p109F0;

import bi.AbstractC10071j;
import java.util.Iterator;
import kotlin.jvm.internal.C19981l;
import p044C0.InterfaceC0461b;
import p088E0.C0918d;
import p088E0.C0934t;
import p130G0.C1480b;
import p984z0.C25554U0;

/* JADX INFO: renamed from: F0.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1233b<E> extends AbstractC10071j<E> implements InterfaceC0461b<E> {

    /* JADX INFO: renamed from: d */
    public static final C1233b f3704d;

    /* JADX INFO: renamed from: a */
    public final Object f3705a;

    /* JADX INFO: renamed from: b */
    public final Object f3706b;

    /* JADX INFO: renamed from: c */
    public final C0918d<E, C1232a> f3707c;

    static {
        C1480b c1480b = C1480b.f4551a;
        f3704d = new C1233b(c1480b, c1480b, C0918d.f3015c);
    }

    public C1233b(Object obj, Object obj2, C0918d<E, C1232a> c0918d) {
        this.f3705a = obj;
        this.f3706b = obj2;
        this.f3707c = c0918d;
    }

    @Override // java.util.Collection, java.util.Set, p044C0.InterfaceC0461b
    public final C1233b add(Object obj) {
        C0918d<E, C1232a> c0918d = this.f3707c;
        if (c0918d.containsKey(obj)) {
            return this;
        }
        if (isEmpty()) {
            return new C1233b(obj, obj, c0918d.m1595h(obj, new C1232a()));
        }
        Object obj2 = this.f3706b;
        C1232a c1232a = c0918d.get(obj2);
        C19981l.m26522d(c1232a);
        return new C1233b(this.f3705a, obj, c0918d.m1595h(obj2, new C1232a(c1232a.f3702a, obj)).m1595h(obj, new C1232a(obj2, C1480b.f4551a)));
    }

    @Override // bi.AbstractC10062a, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.f3707c.containsKey(obj);
    }

    @Override // bi.AbstractC10062a
    /* JADX INFO: renamed from: d */
    public final int mo822d() {
        return this.f3707c.mo1593d();
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator<E> iterator() {
        return new C1234c(this.f3705a, this.f3707c);
    }

    @Override // p044C0.InterfaceC0461b
    /* JADX INFO: renamed from: o0 */
    public final C1233b mo823o0(C25554U0.c cVar) {
        C0918d<E, C1232a> c0918dM1595h = this.f3707c;
        C1232a c1232a = c0918dM1595h.get(cVar);
        if (c1232a == null) {
            return this;
        }
        int iHashCode = cVar != null ? cVar.hashCode() : 0;
        C0934t<E, C1232a> c0934t = c0918dM1595h.f3016a;
        C0934t<E, C1232a> c0934tM1629v = c0934t.m1629v(iHashCode, cVar, 0);
        if (c0934t != c0934tM1629v) {
            c0918dM1595h = c0934tM1629v == null ? C0918d.f3015c : new C0918d<>(c0934tM1629v, c0918dM1595h.f3017b - 1);
        }
        C1480b c1480b = C1480b.f4551a;
        Object obj = c1232a.f3702a;
        boolean z10 = obj != c1480b;
        Object obj2 = c1232a.f3703b;
        if (z10) {
            C1232a c1232a2 = c0918dM1595h.get(obj);
            C19981l.m26522d(c1232a2);
            c0918dM1595h = c0918dM1595h.m1595h(obj, new C1232a(c1232a2.f3702a, obj2));
        }
        if (obj2 != c1480b) {
            C1232a c1232a3 = c0918dM1595h.get(obj2);
            C19981l.m26522d(c1232a3);
            c0918dM1595h = c0918dM1595h.m1595h(obj2, new C1232a(obj, c1232a3.f3703b));
        }
        Object obj3 = obj != c1480b ? this.f3705a : obj2;
        if (obj2 != c1480b) {
            obj = this.f3706b;
        }
        return new C1233b(obj3, obj, c0918dM1595h);
    }
}
