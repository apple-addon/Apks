package p375Ri;

import bi.C10049A;
import bi.C10050B;
import bi.C10051C;
import bi.C10077p;
import bi.C10083v;
import bi.C10085x;
import bi.C10086y;
import com.apple.android.music.library3.C12960X0;
import dj.C18167f;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19966H;
import kotlin.jvm.internal.C19981l;
import kotlin.jvm.internal.C19993x;
import p067D1.C0767v;
import p106Ei.EnumC1106B;
import p106Ei.InterfaceC1124U;
import p106Ei.InterfaceC1127X;
import p106Ei.InterfaceC1131a0;
import p106Ei.InterfaceC1143g0;
import p106Ei.InterfaceC1150k;
import p106Ei.InterfaceC1157n0;
import p118F9.C1363i;
import p118F9.C1364j;
import p155H4.C1893a;
import p168Hi.AbstractC1980D;
import p168Hi.C1979C;
import p168Hi.C1983G;
import p168Hi.C1988L;
import p168Hi.C1990N;
import p168Hi.C2009d0;
import p168Hi.C2011e0;
import p271Mi.EnumC3767c;
import p271Mi.InterfaceC3765a;
import p291Ni.C4013L;
import p333Pi.C4672e;
import p354Qi.C4813c;
import p354Qi.C4816f;
import p354Qi.C4819i;
import p354Qi.C4820j;
import p395Si.C6208a;
import p395Si.C6211d;
import p435Ui.InterfaceC6845f;
import p435Ui.InterfaceC6856q;
import p435Ui.InterfaceC6862w;
import p435Ui.InterfaceC6863x;
import p435Ui.InterfaceC6865z;
import p782nj.AbstractC20898m;
import p782nj.C20889d;
import p782nj.C20896k;
import p803oi.InterfaceC21233l;
import p903uj.AbstractC23594o0;
import p903uj.AbstractC23607z;
import p903uj.EnumC23588l0;
import tj.C23360c;
import tj.C23361d;
import tj.InterfaceC23364g;
import tj.InterfaceC23365h;
import tj.InterfaceC23366i;
import vi.InterfaceC23823l;

/* JADX INFO: renamed from: Ri.L */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC5448L extends AbstractC20898m {

    /* JADX INFO: renamed from: m */
    public static final /* synthetic */ InterfaceC23823l<Object>[] f18573m;

    /* JADX INFO: renamed from: b */
    public final C4819i f18574b;

    /* JADX INFO: renamed from: c */
    public final C5479v f18575c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC23366i<Collection<InterfaceC1150k>> f18576d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC23366i<InterfaceC5460c> f18577e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC23364g<C18167f, Collection<InterfaceC1131a0>> f18578f;

    /* JADX INFO: renamed from: g */
    public final InterfaceC23365h<C18167f, InterfaceC1124U> f18579g;

    /* JADX INFO: renamed from: h */
    public final InterfaceC23364g<C18167f, Collection<InterfaceC1131a0>> f18580h;

    /* JADX INFO: renamed from: i */
    public final InterfaceC23366i f18581i;

    /* JADX INFO: renamed from: j */
    public final InterfaceC23366i f18582j;

    /* JADX INFO: renamed from: k */
    public final InterfaceC23366i f18583k;

    /* JADX INFO: renamed from: l */
    public final InterfaceC23364g<C18167f, List<InterfaceC1124U>> f18584l;

    /* JADX INFO: renamed from: Ri.L$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final AbstractC23607z f18585a;

        /* JADX INFO: renamed from: b */
        public final List<InterfaceC1157n0> f18586b;

        /* JADX INFO: renamed from: c */
        public final ArrayList f18587c;

        /* JADX INFO: renamed from: d */
        public final List<String> f18588d;

        public a(AbstractC23607z abstractC23607z, List list, ArrayList arrayList, List list2) {
            this.f18585a = abstractC23607z;
            this.f18586b = list;
            this.f18587c = arrayList;
            this.f18588d = list2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f18585a.equals(aVar.f18585a) && this.f18586b.equals(aVar.f18586b) && this.f18587c.equals(aVar.f18587c) && this.f18588d.equals(aVar.f18588d);
        }

        public final int hashCode() {
            return this.f18588d.hashCode() + C1364j.m2296b((this.f18587c.hashCode() + C1363i.m2293d(this.f18585a.hashCode() * 961, 31, this.f18586b)) * 31, 31, false);
        }

        public final String toString() {
            return "MethodSignatureData(returnType=" + this.f18585a + ", receiverType=null, valueParameters=" + this.f18586b + ", typeParameters=" + this.f18587c + ", hasStableParameterNames=false, errors=" + this.f18588d + ')';
        }
    }

    /* JADX INFO: renamed from: Ri.L$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final List<InterfaceC1157n0> f18589a;

        /* JADX INFO: renamed from: b */
        public final boolean f18590b;

        /* JADX WARN: Multi-variable type inference failed */
        public b(List<? extends InterfaceC1157n0> list, boolean z10) {
            this.f18589a = list;
            this.f18590b = z10;
        }
    }

    static {
        C19993x c19993x = new C19993x(AbstractC5448L.class, "functionNamesLazy", "getFunctionNamesLazy()Ljava/util/Set;", 0);
        C19966H c19966h = C19965G.f64588a;
        f18573m = new InterfaceC23823l[]{c19966h.mo26499g(c19993x), C1893a.m3195c(AbstractC5448L.class, "propertyNamesLazy", "getPropertyNamesLazy()Ljava/util/Set;", 0, c19966h), C1893a.m3195c(AbstractC5448L.class, "classNamesLazy", "getClassNamesLazy()Ljava/util/Set;", 0, c19966h)};
    }

    public AbstractC5448L(C4819i c10, C5479v c5479v) {
        C19981l.m26525g(c10, "c");
        this.f18574b = c10;
        this.f18575c = c5479v;
        C23360c c23360c = c10.f16106a.f16071a;
        C1979C c1979c = new C1979C(this, 1);
        c23360c.getClass();
        this.f18576d = new C23361d(c23360c, c1979c);
        C1983G c1983g = new C1983G(this, 2);
        c23360c.getClass();
        this.f18577e = new C23360c.h(c23360c, c1983g);
        this.f18578f = c23360c.m29658e(new C5442F(this, 0));
        this.f18579g = c23360c.m29659f(new C1988L(this, 1));
        this.f18580h = c23360c.m29658e(new C5443G(this, 0));
        C5444H c5444h = new C5444H(this);
        c23360c.getClass();
        this.f18581i = new C23360c.h(c23360c, c5444h);
        C5445I c5445i = new C5445I(this);
        c23360c.getClass();
        this.f18582j = new C23360c.h(c23360c, c5445i);
        C2009d0 c2009d0 = new C2009d0(this, 1);
        c23360c.getClass();
        this.f18583k = new C23360c.h(c23360c, c2009d0);
        this.f18584l = c23360c.m29658e(new C5446J(this, 0));
    }

    /* JADX INFO: renamed from: l */
    public static AbstractC23607z m8074l(InterfaceC6856q method, C4819i c4819i) {
        C19981l.m26525g(method, "method");
        C6208a c6208aM16706h = C12960X0.m16706h(EnumC23588l0.COMMON, method.mo5223i().f11386a.isAnnotation(), null, 6);
        return c4819i.f16109d.m8486d(method.mo5227y(), c6208aM16706h);
    }

    /* JADX INFO: renamed from: u */
    public static b m8075u(C4819i c4819i, AbstractC1980D abstractC1980D, List jValueParameters) {
        Pair pair;
        C18167f name;
        C19981l.m26525g(jValueParameters, "jValueParameters");
        C10050B c10050bM14437T0 = C10083v.m14437T0(jValueParameters);
        ArrayList arrayList = new ArrayList(C10077p.m14397A(c10050bM14437T0, 10));
        Iterator it = c10050bM14437T0.iterator();
        boolean z10 = false;
        boolean z11 = false;
        while (true) {
            C10051C c10051c = (C10051C) it;
            if (!c10051c.f36773a.hasNext()) {
                return new b(C10083v.m14426M0(arrayList), z11);
            }
            C10049A c10049a = (C10049A) c10051c.next();
            int i10 = c10049a.f36769a;
            InterfaceC6865z interfaceC6865z = (InterfaceC6865z) c10049a.f36770b;
            C4816f c4816fM1397i = C0767v.m1397i(c4819i, interfaceC6865z);
            C6208a c6208aM16706h = C12960X0.m16706h(EnumC23588l0.COMMON, z10, null, 7);
            boolean zMo5231d = interfaceC6865z.mo5231d();
            C4813c c4813c = c4819i.f16106a;
            C6211d c6211d = c4819i.f16109d;
            C1990N c1990n = c4813c.f16085o;
            if (zMo5231d) {
                InterfaceC6862w type = interfaceC6865z.getType();
                InterfaceC6845f interfaceC6845f = type instanceof InterfaceC6845f ? (InterfaceC6845f) type : null;
                if (interfaceC6845f == null) {
                    throw new AssertionError("Vararg parameter should be an array: " + interfaceC6865z);
                }
                AbstractC23594o0 abstractC23594o0M8485c = c6211d.m8485c(interfaceC6845f, c6208aM16706h, true);
                pair = new Pair(abstractC23594o0M8485c, c1990n.f6462d.m774f(abstractC23594o0M8485c));
            } else {
                pair = new Pair(c6211d.m8486d(interfaceC6865z.getType(), c6208aM16706h), null);
            }
            AbstractC23607z abstractC23607z = (AbstractC23607z) pair.component1();
            AbstractC23607z abstractC23607z2 = (AbstractC23607z) pair.component2();
            if (C19981l.m26521c(abstractC1980D.getName().m24185e(), "equals") && jValueParameters.size() == 1 && c1990n.f6462d.m784p().equals(abstractC23607z)) {
                name = C18167f.m24182o("other");
            } else {
                name = interfaceC6865z.getName();
                if (name == null) {
                    z11 = true;
                }
                if (name == null) {
                    name = C18167f.m24182o("p" + i10);
                }
            }
            arrayList.add(new C2011e0(abstractC1980D, null, i10, c4816fM1397i, name, abstractC23607z, false, false, false, abstractC23607z2, c4813c.f16080j.m4774a(interfaceC6865z)));
            z10 = false;
        }
    }

    @Override // p782nj.AbstractC20898m, p782nj.InterfaceC20897l
    /* JADX INFO: renamed from: a */
    public final Set<C18167f> mo3364a() {
        return (Set) C0767v.m1395f(this.f18581i, f18573m[0]);
    }

    @Override // p782nj.AbstractC20898m, p782nj.InterfaceC20897l
    /* JADX INFO: renamed from: b */
    public Collection mo3365b(C18167f name, EnumC3767c location) {
        C19981l.m26525g(name, "name");
        C19981l.m26525g(location, "location");
        return !mo3366c().contains(name) ? C10085x.f36819a : (Collection) ((C23360c.k) this.f18584l).invoke(name);
    }

    @Override // p782nj.AbstractC20898m, p782nj.InterfaceC20897l
    /* JADX INFO: renamed from: c */
    public final Set<C18167f> mo3366c() {
        return (Set) C0767v.m1395f(this.f18582j, f18573m[1]);
    }

    @Override // p782nj.AbstractC20898m, p782nj.InterfaceC20900o
    /* JADX INFO: renamed from: d */
    public Collection<InterfaceC1150k> mo3318d(C20889d kindFilter, InterfaceC21233l<? super C18167f, Boolean> interfaceC21233l) {
        C19981l.m26525g(kindFilter, "kindFilter");
        return this.f18576d.invoke();
    }

    @Override // p782nj.AbstractC20898m, p782nj.InterfaceC20897l
    /* JADX INFO: renamed from: e */
    public final Set<C18167f> mo3319e() {
        return (Set) C0767v.m1395f(this.f18583k, f18573m[2]);
    }

    @Override // p782nj.AbstractC20898m, p782nj.InterfaceC20897l
    /* JADX INFO: renamed from: f */
    public Collection<InterfaceC1131a0> mo3367f(C18167f name, InterfaceC3765a location) {
        C19981l.m26525g(name, "name");
        C19981l.m26525g(location, "location");
        return !mo3364a().contains(name) ? C10085x.f36819a : (Collection) ((C23360c.k) this.f18580h).invoke(name);
    }

    /* JADX INFO: renamed from: h */
    public abstract Set mo8066h(C20889d c20889d, C20896k c20896k);

    /* JADX INFO: renamed from: i */
    public abstract Set mo8067i(C20889d c20889d, C20896k c20896k);

    /* JADX INFO: renamed from: j */
    public void mo8076j(C18167f name, ArrayList arrayList) {
        C19981l.m26525g(name, "name");
    }

    /* JADX INFO: renamed from: k */
    public abstract InterfaceC5460c mo8068k();

    /* JADX INFO: renamed from: m */
    public abstract void mo8069m(LinkedHashSet linkedHashSet, C18167f c18167f);

    /* JADX INFO: renamed from: n */
    public abstract void mo8077n(C18167f c18167f, ArrayList arrayList);

    /* JADX INFO: renamed from: o */
    public abstract Set mo8070o(C20889d c20889d);

    /* JADX INFO: renamed from: p */
    public abstract InterfaceC1127X mo8078p();

    /* JADX INFO: renamed from: q */
    public abstract InterfaceC1150k mo8071q();

    /* JADX INFO: renamed from: r */
    public boolean mo8079r(C4672e c4672e) {
        return true;
    }

    /* JADX INFO: renamed from: s */
    public abstract a mo8080s(InterfaceC6856q interfaceC6856q, ArrayList arrayList, AbstractC23607z abstractC23607z, List list);

    /* JADX WARN: Type inference failed for: r3v2, types: [ai.k, java.lang.Object] */
    /* JADX INFO: renamed from: t */
    public final C4672e m8081t(InterfaceC6856q method) {
        EnumC1106B enumC1106B;
        C19981l.m26525g(method, "method");
        C4819i c4819i = this.f18574b;
        C4672e c4672eM6925b1 = C4672e.m6925b1(mo8071q(), C0767v.m1397i(c4819i, method), method.getName(), c4819i.f16106a.f16080j.m4774a(method), this.f18577e.invoke().mo8088f(method.getName()) != null && ((ArrayList) method.mo5226g()).isEmpty());
        C19981l.m26525g(c4819i, "<this>");
        C4819i c4819i2 = new C4819i(c4819i.f16106a, new C4820j(c4819i, c4672eM6925b1, method, 0), c4819i.f16108c);
        ArrayList typeParameters = method.getTypeParameters();
        ArrayList arrayList = new ArrayList(C10077p.m14397A(typeParameters, 10));
        Iterator it = typeParameters.iterator();
        while (it.hasNext()) {
            InterfaceC1143g0 interfaceC1143g0Mo7093a = c4819i2.f16107b.mo7093a((InterfaceC6863x) it.next());
            C19981l.m26522d(interfaceC1143g0Mo7093a);
            arrayList.add(interfaceC1143g0Mo7093a);
        }
        b bVarM8075u = m8075u(c4819i2, c4672eM6925b1, method.mo5226g());
        a aVarMo8080s = mo8080s(method, arrayList, m8074l(method, c4819i2), bVarM8075u.f18589a);
        InterfaceC1127X interfaceC1127XMo8078p = mo8078p();
        C10085x c10085x = C10085x.f36819a;
        EnumC1106B.a aVar = EnumC1106B.Companion;
        boolean zIsAbstract = method.isAbstract();
        boolean zIsFinal = method.isFinal();
        aVar.getClass();
        if (zIsAbstract) {
            enumC1106B = EnumC1106B.ABSTRACT;
        } else {
            enumC1106B = !zIsFinal ? EnumC1106B.OPEN : EnumC1106B.FINAL;
        }
        c4672eM6925b1.mo3317a1(null, interfaceC1127XMo8078p, c10085x, aVarMo8080s.f18587c, aVarMo8080s.f18586b, aVarMo8080s.f18585a, enumC1106B, C4013L.m6092a(method.getVisibility()), C10086y.f36820a);
        c4672eM6925b1.m6926c1(false, bVarM8075u.f18590b);
        if (aVarMo8080s.f18588d.isEmpty()) {
            return c4672eM6925b1;
        }
        c4819i2.f16106a.f16075e.getClass();
        throw new UnsupportedOperationException("Should not be called");
    }

    public String toString() {
        return "Lazy scope for " + mo8071q();
    }
}
