package p838qj;

import bi.C10077p;
import bi.C10085x;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p515Yi.C7996a;
import p515Yi.C7998c;
import p515Yi.C8001f;
import p515Yi.C8003h;
import p515Yi.C8008m;
import p515Yi.C8011p;
import p515Yi.C8013r;
import p515Yi.C8015t;
import p552aj.InterfaceC8552c;
import p626ej.AbstractC18320h;
import p859rj.C22998a;

/* JADX INFO: renamed from: qj.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC22845a<A> implements InterfaceC22851g<A> {

    /* JADX INFO: renamed from: a */
    public final C22998a f76134a;

    /* JADX INFO: renamed from: qj.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f76135a;

        static {
            int[] iArr = new int[EnumC22847c.values().length];
            try {
                iArr[EnumC22847c.PROPERTY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC22847c.PROPERTY_GETTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC22847c.PROPERTY_SETTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f76135a = iArr;
        }
    }

    public AbstractC22845a(C22998a protocol) {
        C19981l.m26525g(protocol, "protocol");
        this.f76134a = protocol;
    }

    @Override // p838qj.InterfaceC22851g
    /* JADX INFO: renamed from: a */
    public final ArrayList mo9917a(AbstractC22837H.a container) {
        C19981l.m26525g(container, "container");
        Iterable iterable = (List) container.f76109d.m24422f(this.f76134a.f70308c);
        if (iterable == null) {
            iterable = C10085x.f36819a;
        }
        Iterable iterable2 = iterable;
        ArrayList arrayList = new ArrayList(C10077p.m14397A(iterable2, 10));
        Iterator it = iterable2.iterator();
        while (it.hasNext()) {
            arrayList.add(((C22849e) this).m29157l((C7996a) it.next(), container.f76106a));
        }
        return arrayList;
    }

    @Override // p838qj.InterfaceC22851g
    /* JADX INFO: renamed from: b */
    public final List<A> mo9918b(AbstractC22837H abstractC22837H, C8008m proto) {
        C19981l.m26525g(proto, "proto");
        this.f76134a.getClass();
        C10085x c10085x = C10085x.f36819a;
        ArrayList arrayList = new ArrayList(C10077p.m14397A(c10085x, 10));
        Iterator<E> it = c10085x.iterator();
        while (it.hasNext()) {
            arrayList.add(((C22849e) this).m29157l((C7996a) it.next(), abstractC22837H.f76106a));
        }
        return arrayList;
    }

    @Override // p838qj.InterfaceC22851g
    /* JADX INFO: renamed from: c */
    public final List<A> mo9919c(AbstractC22837H abstractC22837H, C8008m proto) {
        C19981l.m26525g(proto, "proto");
        this.f76134a.getClass();
        C10085x c10085x = C10085x.f36819a;
        ArrayList arrayList = new ArrayList(C10077p.m14397A(c10085x, 10));
        Iterator<E> it = c10085x.iterator();
        while (it.hasNext()) {
            arrayList.add(((C22849e) this).m29157l((C7996a) it.next(), abstractC22837H.f76106a));
        }
        return arrayList;
    }

    @Override // p838qj.InterfaceC22851g
    /* JADX INFO: renamed from: d */
    public final List mo9920d(AbstractC22837H abstractC22837H, AbstractC18320h.d proto, EnumC22847c kind) {
        List list;
        C19981l.m26525g(proto, "proto");
        C19981l.m26525g(kind, "kind");
        boolean z10 = proto instanceof C7998c;
        C22998a c22998a = this.f76134a;
        if (z10) {
            list = (List) ((C7998c) proto).m24422f(c22998a.f70307b);
        } else if (proto instanceof C8003h) {
            list = (List) ((C8003h) proto).m24422f(c22998a.f70309d);
        } else {
            if (!(proto instanceof C8008m)) {
                throw new IllegalStateException(("Unknown message: " + proto).toString());
            }
            int i10 = a.f76135a[kind.ordinal()];
            if (i10 == 1) {
                list = (List) ((C8008m) proto).m24422f(c22998a.f70310e);
            } else if (i10 == 2) {
                list = (List) ((C8008m) proto).m24422f(c22998a.f70311f);
            } else {
                if (i10 != 3) {
                    throw new IllegalStateException("Unsupported callable kind with property proto");
                }
                list = (List) ((C8008m) proto).m24422f(c22998a.f70312g);
            }
        }
        if (list == null) {
            list = C10085x.f36819a;
        }
        List list2 = list;
        ArrayList arrayList = new ArrayList(C10077p.m14397A(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(((C22849e) this).m29157l((C7996a) it.next(), abstractC22837H.f76106a));
        }
        return arrayList;
    }

    @Override // p838qj.InterfaceC22851g
    /* JADX INFO: renamed from: f */
    public final ArrayList mo9921f(C8011p proto, InterfaceC8552c nameResolver) {
        C19981l.m26525g(proto, "proto");
        C19981l.m26525g(nameResolver, "nameResolver");
        Iterable iterable = (List) proto.m24422f(this.f76134a.f70316k);
        if (iterable == null) {
            iterable = C10085x.f36819a;
        }
        Iterable iterable2 = iterable;
        ArrayList arrayList = new ArrayList(C10077p.m14397A(iterable2, 10));
        Iterator it = iterable2.iterator();
        while (it.hasNext()) {
            arrayList.add(((C22849e) this).m29157l((C7996a) it.next(), nameResolver));
        }
        return arrayList;
    }

    @Override // p838qj.InterfaceC22851g
    /* JADX INFO: renamed from: h */
    public final List mo9922h(AbstractC22837H abstractC22837H, AbstractC18320h.d proto, EnumC22847c kind) {
        C19981l.m26525g(proto, "proto");
        C19981l.m26525g(kind, "kind");
        boolean z10 = proto instanceof C8003h;
        C22998a c22998a = this.f76134a;
        if (z10) {
            c22998a.getClass();
        } else {
            if (!(proto instanceof C8008m)) {
                throw new IllegalStateException(("Unknown message: " + proto).toString());
            }
            int i10 = a.f76135a[kind.ordinal()];
            if (i10 != 1 && i10 != 2 && i10 != 3) {
                throw new IllegalStateException(("Unsupported callable kind with property proto for receiver annotations: " + kind).toString());
            }
            c22998a.getClass();
        }
        C10085x c10085x = C10085x.f36819a;
        ArrayList arrayList = new ArrayList(C10077p.m14397A(c10085x, 10));
        Iterator<E> it = c10085x.iterator();
        while (it.hasNext()) {
            arrayList.add(((C22849e) this).m29157l((C7996a) it.next(), abstractC22837H.f76106a));
        }
        return arrayList;
    }

    @Override // p838qj.InterfaceC22851g
    /* JADX INFO: renamed from: i */
    public final List<A> mo9923i(AbstractC22837H container, C8001f c8001f) {
        C19981l.m26525g(container, "container");
        Iterable iterable = (List) c8001f.m24422f(this.f76134a.f70313h);
        if (iterable == null) {
            iterable = C10085x.f36819a;
        }
        Iterable iterable2 = iterable;
        ArrayList arrayList = new ArrayList(C10077p.m14397A(iterable2, 10));
        Iterator it = iterable2.iterator();
        while (it.hasNext()) {
            arrayList.add(((C22849e) this).m29157l((C7996a) it.next(), container.f76106a));
        }
        return arrayList;
    }

    @Override // p838qj.InterfaceC22851g
    /* JADX INFO: renamed from: j */
    public final List mo9924j(AbstractC22837H abstractC22837H, AbstractC18320h.d callableProto, EnumC22847c kind, int i10, C8015t c8015t) {
        C19981l.m26525g(callableProto, "callableProto");
        C19981l.m26525g(kind, "kind");
        Iterable iterable = (List) c8015t.m24422f(this.f76134a.f70315j);
        if (iterable == null) {
            iterable = C10085x.f36819a;
        }
        Iterable iterable2 = iterable;
        ArrayList arrayList = new ArrayList(C10077p.m14397A(iterable2, 10));
        Iterator it = iterable2.iterator();
        while (it.hasNext()) {
            arrayList.add(((C22849e) this).m29157l((C7996a) it.next(), abstractC22837H.f76106a));
        }
        return arrayList;
    }

    @Override // p838qj.InterfaceC22851g
    /* JADX INFO: renamed from: k */
    public final ArrayList mo9925k(C8013r proto, InterfaceC8552c nameResolver) {
        C19981l.m26525g(proto, "proto");
        C19981l.m26525g(nameResolver, "nameResolver");
        Iterable iterable = (List) proto.m24422f(this.f76134a.f70317l);
        if (iterable == null) {
            iterable = C10085x.f36819a;
        }
        Iterable iterable2 = iterable;
        ArrayList arrayList = new ArrayList(C10077p.m14397A(iterable2, 10));
        Iterator it = iterable2.iterator();
        while (it.hasNext()) {
            arrayList.add(((C22849e) this).m29157l((C7996a) it.next(), nameResolver));
        }
        return arrayList;
    }
}
