package sj;

import bi.C10055G;
import bi.C10077p;
import bi.C10080s;
import bi.C10085x;
import com.apple.android.music.library3.C13027p0;
import dj.C18163b;
import dj.C18167f;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19966H;
import kotlin.jvm.internal.C19981l;
import kotlin.jvm.internal.C19993x;
import p025B3.C0236h;
import p067D1.C0767v;
import p106Ei.InterfaceC1124U;
import p106Ei.InterfaceC1131a0;
import p106Ei.InterfaceC1141f0;
import p106Ei.InterfaceC1144h;
import p155H4.C1893a;
import p271Mi.EnumC3767c;
import p271Mi.InterfaceC3765a;
import p375Ri.C5469l;
import p375Ri.C5472o;
import p456Vi.C7269t;
import p456Vi.C7270u;
import p515Yi.C8003h;
import p515Yi.C8008m;
import p515Yi.C8012q;
import p626ej.AbstractC18313a;
import p626ej.AbstractC18314b;
import p626ej.C18317e;
import p626ej.C18318f;
import p626ej.InterfaceC18328p;
import p659gj.C18792k;
import p782nj.AbstractC20898m;
import p782nj.C20889d;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p838qj.C22835F;
import p838qj.C22856l;
import p838qj.C22858n;
import tj.C23360c;
import tj.InterfaceC23364g;
import tj.InterfaceC23365h;
import tj.InterfaceC23366i;
import tj.InterfaceC23367j;
import vi.InterfaceC23823l;

/* JADX INFO: renamed from: sj.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC23226q extends AbstractC20898m {

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ InterfaceC23823l<Object>[] f77490f;

    /* JADX INFO: renamed from: b */
    public final C22858n f77491b;

    /* JADX INFO: renamed from: c */
    public final a f77492c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC23366i f77493d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC23367j f77494e;

    /* JADX INFO: renamed from: sj.q$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        /* JADX INFO: renamed from: a */
        Set<C18167f> mo29525a();

        /* JADX INFO: renamed from: b */
        Collection mo29526b(C18167f c18167f, EnumC3767c enumC3767c);

        /* JADX INFO: renamed from: c */
        Set<C18167f> mo29527c();

        /* JADX INFO: renamed from: d */
        InterfaceC1141f0 mo29528d(C18167f c18167f);

        /* JADX INFO: renamed from: e */
        Set<C18167f> mo29529e();

        /* JADX INFO: renamed from: f */
        Collection mo29530f(C18167f c18167f, EnumC3767c enumC3767c);

        /* JADX INFO: renamed from: g */
        void mo29531g(ArrayList arrayList, C20889d c20889d, InterfaceC21233l interfaceC21233l, EnumC3767c enumC3767c);
    }

    /* JADX INFO: renamed from: sj.q$b */
    /* JADX INFO: compiled from: MusicApp */
    public final class b implements a {

        /* JADX INFO: renamed from: j */
        public static final /* synthetic */ InterfaceC23823l<Object>[] f77495j;

        /* JADX INFO: renamed from: a */
        public final LinkedHashMap f77496a;

        /* JADX INFO: renamed from: b */
        public final LinkedHashMap f77497b;

        /* JADX INFO: renamed from: c */
        public final Object f77498c;

        /* JADX INFO: renamed from: d */
        public final InterfaceC23364g<C18167f, Collection<InterfaceC1131a0>> f77499d;

        /* JADX INFO: renamed from: e */
        public final InterfaceC23364g<C18167f, Collection<InterfaceC1124U>> f77500e;

        /* JADX INFO: renamed from: f */
        public final InterfaceC23365h<C18167f, InterfaceC1141f0> f77501f;

        /* JADX INFO: renamed from: g */
        public final InterfaceC23366i f77502g;

        /* JADX INFO: renamed from: h */
        public final InterfaceC23366i f77503h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ AbstractC23226q f77504i;

        /* JADX INFO: renamed from: sj.q$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a implements InterfaceC21222a {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ AbstractC18314b f77505a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ ByteArrayInputStream f77506b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ AbstractC23226q f77507c;

            public a(AbstractC18314b abstractC18314b, ByteArrayInputStream byteArrayInputStream, AbstractC23226q abstractC23226q) {
                this.f77505a = abstractC18314b;
                this.f77506b = byteArrayInputStream;
                this.f77507c = abstractC23226q;
            }

            @Override // p803oi.InterfaceC21222a
            public final Object invoke() {
                C18318f c18318f = this.f77507c.f77491b.f76176a.f76170p;
                return this.f77505a.m24337c(this.f77506b, c18318f);
            }
        }

        static {
            C19993x c19993x = new C19993x(b.class, "functionNames", "getFunctionNames()Ljava/util/Set;", 0);
            C19966H c19966h = C19965G.f64588a;
            f77495j = new InterfaceC23823l[]{c19966h.mo26499g(c19993x), C1893a.m3195c(b.class, "variableNames", "getVariableNames()Ljava/util/Set;", 0, c19966h)};
        }

        public b(AbstractC23226q abstractC23226q, List<C8003h> functionList, List<C8008m> propertyList, List<C8012q> typeAliasList) {
            C19981l.m26525g(functionList, "functionList");
            C19981l.m26525g(propertyList, "propertyList");
            C19981l.m26525g(typeAliasList, "typeAliasList");
            this.f77504i = abstractC23226q;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj : functionList) {
                C18167f c18167fM29144b = C22835F.m29144b(abstractC23226q.f77491b.f76177b, ((C8003h) ((InterfaceC18328p) obj)).f27545f);
                Object arrayList = linkedHashMap.get(c18167fM29144b);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(c18167fM29144b, arrayList);
                }
                ((List) arrayList).add(obj);
            }
            this.f77496a = m29532h(linkedHashMap);
            AbstractC23226q abstractC23226q2 = this.f77504i;
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Object obj2 : propertyList) {
                C18167f c18167fM29144b2 = C22835F.m29144b(abstractC23226q2.f77491b.f76177b, ((C8008m) ((InterfaceC18328p) obj2)).f27613f);
                Object arrayList2 = linkedHashMap2.get(c18167fM29144b2);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                    linkedHashMap2.put(c18167fM29144b2, arrayList2);
                }
                ((List) arrayList2).add(obj2);
            }
            this.f77497b = m29532h(linkedHashMap2);
            this.f77504i.f77491b.f76176a.f76157c.getClass();
            AbstractC23226q abstractC23226q3 = this.f77504i;
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            for (Object obj3 : typeAliasList) {
                C18167f c18167fM29144b3 = C22835F.m29144b(abstractC23226q3.f77491b.f76177b, ((C8012q) ((InterfaceC18328p) obj3)).f27720e);
                Object arrayList3 = linkedHashMap3.get(c18167fM29144b3);
                if (arrayList3 == null) {
                    arrayList3 = new ArrayList();
                    linkedHashMap3.put(c18167fM29144b3, arrayList3);
                }
                ((List) arrayList3).add(obj3);
            }
            this.f77498c = m29532h(linkedHashMap3);
            this.f77499d = this.f77504i.f77491b.f76176a.f76155a.m29658e(new C7269t(this, 1));
            this.f77500e = this.f77504i.f77491b.f76176a.f76155a.m29658e(new C7270u(this, 2));
            this.f77501f = this.f77504i.f77491b.f76176a.f76155a.m29659f(new C23227r(this, 0));
            AbstractC23226q abstractC23226q4 = this.f77504i;
            C23360c c23360c = abstractC23226q4.f77491b.f76176a.f76155a;
            C5472o c5472o = new C5472o(this, abstractC23226q4, 1);
            c23360c.getClass();
            this.f77502g = new C23360c.h(c23360c, c5472o);
            AbstractC23226q abstractC23226q5 = this.f77504i;
            C23360c c23360c2 = abstractC23226q5.f77491b.f76176a.f76155a;
            C23228s c23228s = new C23228s(this, abstractC23226q5);
            c23360c2.getClass();
            this.f77503h = new C23360c.h(c23360c2, c23228s);
        }

        /* JADX INFO: renamed from: h */
        public static LinkedHashMap m29532h(LinkedHashMap linkedHashMap) throws IOException {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(C10055G.m14317n(linkedHashMap.size()));
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                Object key = entry.getKey();
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                Iterable<AbstractC18313a> iterable = (Iterable) entry.getValue();
                ArrayList arrayList = new ArrayList(C10077p.m14397A(iterable, 10));
                for (AbstractC18313a abstractC18313a : iterable) {
                    int serializedSize = abstractC18313a.getSerializedSize();
                    int iM24380f = C18317e.m24380f(serializedSize) + serializedSize;
                    if (iM24380f > 4096) {
                        iM24380f = 4096;
                    }
                    C18317e c18317eM24383j = C18317e.m24383j(byteArrayOutputStream, iM24380f);
                    c18317eM24383j.m24396v(serializedSize);
                    abstractC18313a.mo10459a(c18317eM24383j);
                    c18317eM24383j.m24384i();
                    arrayList.add(Unit.f64582a);
                }
                linkedHashMap2.put(key, byteArrayOutputStream.toByteArray());
            }
            return linkedHashMap2;
        }

        @Override // sj.AbstractC23226q.a
        /* JADX INFO: renamed from: a */
        public final Set<C18167f> mo29525a() {
            return (Set) C0767v.m1395f(this.f77502g, f77495j[0]);
        }

        @Override // sj.AbstractC23226q.a
        /* JADX INFO: renamed from: b */
        public final Collection mo29526b(C18167f name, EnumC3767c location) {
            C19981l.m26525g(name, "name");
            C19981l.m26525g(location, "location");
            return !mo29527c().contains(name) ? C10085x.f36819a : (Collection) ((C23360c.k) this.f77500e).invoke(name);
        }

        @Override // sj.AbstractC23226q.a
        /* JADX INFO: renamed from: c */
        public final Set<C18167f> mo29527c() {
            return (Set) C0767v.m1395f(this.f77503h, f77495j[1]);
        }

        @Override // sj.AbstractC23226q.a
        /* JADX INFO: renamed from: d */
        public final InterfaceC1141f0 mo29528d(C18167f name) {
            C19981l.m26525g(name, "name");
            return this.f77501f.invoke(name);
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.Map] */
        @Override // sj.AbstractC23226q.a
        /* JADX INFO: renamed from: e */
        public final Set<C18167f> mo29529e() {
            return this.f77498c.keySet();
        }

        @Override // sj.AbstractC23226q.a
        /* JADX INFO: renamed from: f */
        public final Collection mo29530f(C18167f name, EnumC3767c location) {
            C19981l.m26525g(name, "name");
            C19981l.m26525g(location, "location");
            return !mo29525a().contains(name) ? C10085x.f36819a : (Collection) ((C23360c.k) this.f77499d).invoke(name);
        }

        @Override // sj.AbstractC23226q.a
        /* JADX INFO: renamed from: g */
        public final void mo29531g(ArrayList arrayList, C20889d kindFilter, InterfaceC21233l interfaceC21233l, EnumC3767c location) {
            C19981l.m26525g(kindFilter, "kindFilter");
            C19981l.m26525g(location, "location");
            boolean zM27460a = kindFilter.m27460a(C20889d.f67767j);
            C18792k c18792k = C18792k.f60435a;
            if (zM27460a) {
                Set<C18167f> setMo29527c = mo29527c();
                ArrayList arrayList2 = new ArrayList();
                for (C18167f c18167f : setMo29527c) {
                    if (((Boolean) interfaceC21233l.invoke(c18167f)).booleanValue()) {
                        arrayList2.addAll(mo29526b(c18167f, location));
                    }
                }
                C10080s.m14412P(arrayList2, c18792k);
                arrayList.addAll(arrayList2);
            }
            if (kindFilter.m27460a(C20889d.f67766i)) {
                Set<C18167f> setMo29525a = mo29525a();
                ArrayList arrayList3 = new ArrayList();
                for (C18167f c18167f2 : setMo29525a) {
                    if (((Boolean) interfaceC21233l.invoke(c18167f2)).booleanValue()) {
                        arrayList3.addAll(mo29530f(c18167f2, location));
                    }
                }
                C10080s.m14412P(arrayList3, c18792k);
                arrayList.addAll(arrayList3);
            }
        }
    }

    static {
        C19993x c19993x = new C19993x(AbstractC23226q.class, "classNames", "getClassNames$deserialization()Ljava/util/Set;", 0);
        C19966H c19966h = C19965G.f64588a;
        f77490f = new InterfaceC23823l[]{c19966h.mo26499g(c19993x), C1893a.m3195c(AbstractC23226q.class, "classifierNamesLazy", "getClassifierNamesLazy()Ljava/util/Set;", 0, c19966h)};
    }

    public AbstractC23226q(C22858n c10, List<C8003h> functionList, List<C8008m> propertyList, List<C8012q> typeAliasList, InterfaceC21222a<? extends Collection<C18167f>> interfaceC21222a) {
        C19981l.m26525g(c10, "c");
        C19981l.m26525g(functionList, "functionList");
        C19981l.m26525g(propertyList, "propertyList");
        C19981l.m26525g(typeAliasList, "typeAliasList");
        this.f77491b = c10;
        C22856l c22856l = c10.f76176a;
        c22856l.f76157c.getClass();
        this.f77492c = new b(this, functionList, propertyList, typeAliasList);
        C23360c c23360c = c22856l.f76155a;
        C13027p0 c13027p0 = new C13027p0(interfaceC21222a, 1);
        c23360c.getClass();
        this.f77493d = new C23360c.h(c23360c, c13027p0);
        C5469l c5469l = new C5469l(this, 2);
        c23360c.getClass();
        this.f77494e = new C23360c.f(c23360c, c5469l);
    }

    @Override // p782nj.AbstractC20898m, p782nj.InterfaceC20897l
    /* JADX INFO: renamed from: a */
    public final Set<C18167f> mo3364a() {
        return this.f77492c.mo29525a();
    }

    @Override // p782nj.AbstractC20898m, p782nj.InterfaceC20897l
    /* JADX INFO: renamed from: b */
    public Collection mo3365b(C18167f name, EnumC3767c location) {
        C19981l.m26525g(name, "name");
        C19981l.m26525g(location, "location");
        return this.f77492c.mo29526b(name, location);
    }

    @Override // p782nj.AbstractC20898m, p782nj.InterfaceC20897l
    /* JADX INFO: renamed from: c */
    public final Set<C18167f> mo3366c() {
        return this.f77492c.mo29527c();
    }

    @Override // p782nj.AbstractC20898m, p782nj.InterfaceC20897l
    /* JADX INFO: renamed from: e */
    public final Set<C18167f> mo3319e() {
        InterfaceC23823l<Object> p8 = f77490f[1];
        InterfaceC23367j interfaceC23367j = this.f77494e;
        C19981l.m26525g(interfaceC23367j, "<this>");
        C19981l.m26525g(p8, "p");
        return (Set) interfaceC23367j.invoke();
    }

    @Override // p782nj.AbstractC20898m, p782nj.InterfaceC20897l
    /* JADX INFO: renamed from: f */
    public Collection<InterfaceC1131a0> mo3367f(C18167f name, InterfaceC3765a location) {
        C19981l.m26525g(name, "name");
        C19981l.m26525g(location, "location");
        return this.f77492c.mo29530f(name, (EnumC3767c) location);
    }

    @Override // p782nj.AbstractC20898m, p782nj.InterfaceC20900o
    /* JADX INFO: renamed from: g */
    public InterfaceC1144h mo8065g(C18167f name, InterfaceC3765a location) {
        C19981l.m26525g(name, "name");
        C19981l.m26525g(location, "location");
        if (mo29524q(name)) {
            return this.f77491b.f76176a.m29163b(mo29516l(name));
        }
        a aVar = this.f77492c;
        if (aVar.mo29529e().contains(name)) {
            return aVar.mo29528d(name);
        }
        return null;
    }

    /* JADX INFO: renamed from: h */
    public abstract void mo29513h(ArrayList arrayList, InterfaceC21233l interfaceC21233l);

    /* JADX INFO: renamed from: i */
    public final Collection m29522i(C20889d kindFilter, InterfaceC21233l interfaceC21233l, EnumC3767c location) {
        C19981l.m26525g(kindFilter, "kindFilter");
        C19981l.m26525g(location, "location");
        ArrayList arrayList = new ArrayList(0);
        if (kindFilter.m27460a(C20889d.f67763f)) {
            mo29513h(arrayList, interfaceC21233l);
        }
        a aVar = this.f77492c;
        aVar.mo29531g(arrayList, kindFilter, interfaceC21233l, location);
        if (kindFilter.m27460a(C20889d.f67769l)) {
            for (C18167f c18167f : m29523m()) {
                if (((Boolean) interfaceC21233l.invoke(c18167f)).booleanValue()) {
                    C0236h.m484e(arrayList, this.f77491b.f76176a.m29163b(mo29516l(c18167f)));
                }
            }
        }
        if (kindFilter.m27460a(C20889d.f67764g)) {
            for (C18167f c18167f2 : aVar.mo29529e()) {
                if (((Boolean) interfaceC21233l.invoke(c18167f2)).booleanValue()) {
                    C0236h.m484e(arrayList, aVar.mo29528d(c18167f2));
                }
            }
        }
        return C0236h.m487h(arrayList);
    }

    /* JADX INFO: renamed from: j */
    public void mo29514j(C18167f name, ArrayList arrayList) {
        C19981l.m26525g(name, "name");
    }

    /* JADX INFO: renamed from: k */
    public void mo29515k(C18167f name, ArrayList arrayList) {
        C19981l.m26525g(name, "name");
    }

    /* JADX INFO: renamed from: l */
    public abstract C18163b mo29516l(C18167f c18167f);

    /* JADX INFO: renamed from: m */
    public final Set<C18167f> m29523m() {
        return (Set) C0767v.m1395f(this.f77493d, f77490f[0]);
    }

    /* JADX INFO: renamed from: n */
    public abstract Set<C18167f> mo29517n();

    /* JADX INFO: renamed from: o */
    public abstract Set<C18167f> mo29518o();

    /* JADX INFO: renamed from: p */
    public abstract Set<C18167f> mo29519p();

    /* JADX INFO: renamed from: q */
    public boolean mo29524q(C18167f name) {
        C19981l.m26525g(name, "name");
        return m29523m().contains(name);
    }

    /* JADX INFO: renamed from: r */
    public boolean mo29520r(C23231v c23231v) {
        return true;
    }
}
