package p348qj;

import Yi.c;
import Yi.f;
import Yi.m;
import Yi.r;
import Yi.t;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.l;
import p042bi.p;
import p042bi.x;
import p109ej.h;
import p369rj.a;

/* JADX INFO: renamed from: qj.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC6238a<A> implements InterfaceC6244g<A> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f74420a;

    /* JADX INFO: renamed from: qj.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C0816a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f74421a;

        static {
            int[] iArr = new int[EnumC6240c.values().length];
            try {
                iArr[EnumC6240c.PROPERTY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC6240c.PROPERTY_GETTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC6240c.PROPERTY_SETTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f74421a = iArr;
        }
    }

    public AbstractC6238a(a protocol) {
        l.g(protocol, "protocol");
        this.f74420a = protocol;
    }

    @Override // p348qj.InterfaceC6244g
    public final ArrayList a(H.a container) {
        l.g(container, "container");
        Iterable iterable = (List) container.f74395d.f(this.f74420a.f68617c);
        if (iterable == null) {
            iterable = x.f36258a;
        }
        Iterable iterable2 = iterable;
        ArrayList arrayList = new ArrayList(p.A(iterable2, 10));
        Iterator it = iterable2.iterator();
        while (it.hasNext()) {
            arrayList.add(((C6242e) this).l((Yi.a) it.next(), container.f74392a));
        }
        return arrayList;
    }

    @Override // p348qj.InterfaceC6244g
    public final List<A> b(H h3, m proto) {
        l.g(proto, "proto");
        this.f74420a.getClass();
        x xVar = x.f36258a;
        ArrayList arrayList = new ArrayList(p.A(xVar, 10));
        Iterator<E> it = xVar.iterator();
        while (it.hasNext()) {
            arrayList.add(((C6242e) this).l((Yi.a) it.next(), h3.f74392a));
        }
        return arrayList;
    }

    @Override // p348qj.InterfaceC6244g
    public final List<A> c(H h3, m proto) {
        l.g(proto, "proto");
        this.f74420a.getClass();
        x xVar = x.f36258a;
        ArrayList arrayList = new ArrayList(p.A(xVar, 10));
        Iterator<E> it = xVar.iterator();
        while (it.hasNext()) {
            arrayList.add(((C6242e) this).l((Yi.a) it.next(), h3.f74392a));
        }
        return arrayList;
    }

    @Override // p348qj.InterfaceC6244g
    public final List d(H h3, h.d proto, EnumC6240c kind) {
        List list;
        l.g(proto, "proto");
        l.g(kind, "kind");
        boolean z10 = proto instanceof c;
        a aVar = this.f74420a;
        if (z10) {
            list = (List) ((c) proto).f(aVar.f68616b);
        } else if (proto instanceof Yi.h) {
            list = (List) ((Yi.h) proto).f(aVar.f68618d);
        } else {
            if (!(proto instanceof m)) {
                throw new IllegalStateException(("Unknown message: " + proto).toString());
            }
            int i10 = C0816a.f74421a[kind.ordinal()];
            if (i10 == 1) {
                list = (List) ((m) proto).f(aVar.f68619e);
            } else if (i10 == 2) {
                list = (List) ((m) proto).f(aVar.f68620f);
            } else {
                if (i10 != 3) {
                    throw new IllegalStateException("Unsupported callable kind with property proto");
                }
                list = (List) ((m) proto).f(aVar.f68621g);
            }
        }
        if (list == null) {
            list = x.f36258a;
        }
        List list2 = list;
        ArrayList arrayList = new ArrayList(p.A(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(((C6242e) this).l((Yi.a) it.next(), h3.f74392a));
        }
        return arrayList;
    }

    @Override // p348qj.InterfaceC6244g
    public final ArrayList f(Yi.p proto, p021aj.c nameResolver) {
        l.g(proto, "proto");
        l.g(nameResolver, "nameResolver");
        Iterable iterable = (List) proto.f(this.f74420a.f68625k);
        if (iterable == null) {
            iterable = x.f36258a;
        }
        Iterable iterable2 = iterable;
        ArrayList arrayList = new ArrayList(p.A(iterable2, 10));
        Iterator it = iterable2.iterator();
        while (it.hasNext()) {
            arrayList.add(((C6242e) this).l((Yi.a) it.next(), nameResolver));
        }
        return arrayList;
    }

    @Override // p348qj.InterfaceC6244g
    public final List h(H h3, h.d proto, EnumC6240c kind) {
        l.g(proto, "proto");
        l.g(kind, "kind");
        boolean z10 = proto instanceof Yi.h;
        a aVar = this.f74420a;
        if (z10) {
            aVar.getClass();
        } else {
            if (!(proto instanceof m)) {
                throw new IllegalStateException(("Unknown message: " + proto).toString());
            }
            int i10 = C0816a.f74421a[kind.ordinal()];
            if (i10 != 1 && i10 != 2 && i10 != 3) {
                throw new IllegalStateException(("Unsupported callable kind with property proto for receiver annotations: " + kind).toString());
            }
            aVar.getClass();
        }
        x xVar = x.f36258a;
        ArrayList arrayList = new ArrayList(p.A(xVar, 10));
        Iterator<E> it = xVar.iterator();
        while (it.hasNext()) {
            arrayList.add(((C6242e) this).l((Yi.a) it.next(), h3.f74392a));
        }
        return arrayList;
    }

    @Override // p348qj.InterfaceC6244g
    public final List<A> i(H container, f fVar) {
        l.g(container, "container");
        Iterable iterable = (List) fVar.f(this.f74420a.f68622h);
        if (iterable == null) {
            iterable = x.f36258a;
        }
        Iterable iterable2 = iterable;
        ArrayList arrayList = new ArrayList(p.A(iterable2, 10));
        Iterator it = iterable2.iterator();
        while (it.hasNext()) {
            arrayList.add(((C6242e) this).l((Yi.a) it.next(), container.f74392a));
        }
        return arrayList;
    }

    @Override // p348qj.InterfaceC6244g
    public final List j(H h3, h.d callableProto, EnumC6240c kind, int i10, t tVar) {
        l.g(callableProto, "callableProto");
        l.g(kind, "kind");
        Iterable iterable = (List) tVar.f(this.f74420a.f68624j);
        if (iterable == null) {
            iterable = x.f36258a;
        }
        Iterable iterable2 = iterable;
        ArrayList arrayList = new ArrayList(p.A(iterable2, 10));
        Iterator it = iterable2.iterator();
        while (it.hasNext()) {
            arrayList.add(((C6242e) this).l((Yi.a) it.next(), h3.f74392a));
        }
        return arrayList;
    }

    @Override // p348qj.InterfaceC6244g
    public final ArrayList k(r proto, p021aj.c nameResolver) {
        l.g(proto, "proto");
        l.g(nameResolver, "nameResolver");
        Iterable iterable = (List) proto.f(this.f74420a.l);
        if (iterable == null) {
            iterable = x.f36258a;
        }
        Iterable iterable2 = iterable;
        ArrayList arrayList = new ArrayList(p.A(iterable2, 10));
        Iterator it = iterable2.iterator();
        while (it.hasNext()) {
            arrayList.add(((C6242e) this).l((Yi.a) it.next(), nameResolver));
        }
        return arrayList;
    }
}
