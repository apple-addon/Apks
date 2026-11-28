package p980yi;

import ai.C8538o;
import bi.C10083v;
import fj.C18499q;
import java.lang.reflect.Array;
import java.lang.reflect.Type;
import java.util.List;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19966H;
import kotlin.jvm.internal.C19981l;
import kotlin.jvm.internal.C19993x;
import kotlin.jvm.internal.InterfaceC19982m;
import ni.C20883a;
import p106Ei.InterfaceC1138e;
import p106Ei.InterfaceC1141f0;
import p106Ei.InterfaceC1143g0;
import p106Ei.InterfaceC1144h;
import p149Gj.C1725p;
import p155H4.C1893a;
import p231Ki.C3361f;
import p803oi.InterfaceC21222a;
import p903uj.AbstractC23607z;
import p903uj.C23590m0;
import p903uj.EnumC23596p0;
import p903uj.InterfaceC23572d0;
import sj.C23216g;
import vi.C23829r;
import vi.InterfaceC23816e;
import vi.InterfaceC23823l;

/* JADX INFO: renamed from: yi.e0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25467e0 implements InterfaceC19982m {

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ InterfaceC23823l<Object>[] f87628e;

    /* JADX INFO: renamed from: a */
    public final AbstractC23607z f87629a;

    /* JADX INFO: renamed from: b */
    public final C25477j0.a<Type> f87630b;

    /* JADX INFO: renamed from: c */
    public final C25477j0.a f87631c;

    /* JADX INFO: renamed from: d */
    public final C25477j0.a f87632d;

    /* JADX INFO: renamed from: yi.e0$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f87633a;

        static {
            int[] iArr = new int[EnumC23596p0.values().length];
            try {
                iArr[EnumC23596p0.INVARIANT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC23596p0.IN_VARIANCE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC23596p0.OUT_VARIANCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f87633a = iArr;
        }
    }

    static {
        C19993x c19993x = new C19993x(C25467e0.class, "classifier", "getClassifier()Lkotlin/reflect/KClassifier;", 0);
        C19966H c19966h = C19965G.f64588a;
        f87628e = new InterfaceC23823l[]{c19966h.mo26499g(c19993x), C1893a.m3195c(C25467e0.class, "arguments", "getArguments()Ljava/util/List;", 0, c19966h)};
    }

    public C25467e0(AbstractC23607z type, InterfaceC21222a<? extends Type> interfaceC21222a) {
        C19981l.m26525g(type, "type");
        this.f87629a = type;
        C25477j0.a<Type> aVar = interfaceC21222a instanceof C25477j0.a ? (C25477j0.a) interfaceC21222a : null;
        this.f87630b = aVar == null ? interfaceC21222a != null ? C25477j0.m31609a(null, interfaceC21222a) : null : aVar;
        this.f87631c = C25477j0.m31609a(null, new C23216g(this, 1));
        this.f87632d = C25477j0.m31609a(null, new C25463c0(this, interfaceC21222a));
    }

    @Override // vi.InterfaceC23827p
    /* JADX INFO: renamed from: a */
    public final InterfaceC23816e mo30179a() {
        InterfaceC23823l<Object> interfaceC23823l = f87628e[0];
        return (InterfaceC23816e) this.f87631c.invoke();
    }

    @Override // kotlin.jvm.internal.InterfaceC19982m
    /* JADX INFO: renamed from: b */
    public final Type mo26532b() {
        C25477j0.a<Type> aVar = this.f87630b;
        if (aVar != null) {
            return aVar.invoke();
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C25467e0)) {
            return false;
        }
        C25467e0 c25467e0 = (C25467e0) obj;
        return C19981l.m26521c(this.f87629a, c25467e0.f87629a) && C19981l.m26521c(mo30179a(), c25467e0.mo30179a()) && getArguments().equals(c25467e0.getArguments());
    }

    /* JADX INFO: renamed from: g */
    public final InterfaceC23816e m31604g(AbstractC23607z abstractC23607z) {
        AbstractC23607z type;
        InterfaceC1144h interfaceC1144hMo1235d = abstractC23607z.mo25157n0().mo1235d();
        if (interfaceC1144hMo1235d instanceof InterfaceC1138e) {
            Class<?> clsM31632k = C25489p0.m31632k((InterfaceC1138e) interfaceC1144hMo1235d);
            if (clsM31632k != null) {
                if (!clsM31632k.isArray()) {
                    if (C23590m0.m29947e(abstractC23607z)) {
                        return new C25499y(clsM31632k);
                    }
                    Class<? extends Object> cls = C3361f.f11367b.get(clsM31632k);
                    if (cls != null) {
                        clsM31632k = cls;
                    }
                    return new C25499y(clsM31632k);
                }
                InterfaceC23572d0 interfaceC23572d0 = (InterfaceC23572d0) C10083v.m14415B0(abstractC23607z.mo25158y());
                if (interfaceC23572d0 == null || (type = interfaceC23572d0.getType()) == null) {
                    return new C25499y(clsM31632k);
                }
                InterfaceC23816e interfaceC23816eM31604g = m31604g(type);
                if (interfaceC23816eM31604g != null) {
                    return new C25499y(Array.newInstance((Class<?>) C20883a.m27451h(C1725p.m2946f(interfaceC23816eM31604g)), 0).getClass());
                }
                throw new C25473h0("Cannot determine classifier for array element type: " + this);
            }
        } else {
            if (interfaceC1144hMo1235d instanceof InterfaceC1143g0) {
                return new C25469f0(null, (InterfaceC1143g0) interfaceC1144hMo1235d);
            }
            if (interfaceC1144hMo1235d instanceof InterfaceC1141f0) {
                throw new C8538o("An operation is not implemented: Type alias classifiers are not yet supported");
            }
        }
        return null;
    }

    @Override // vi.InterfaceC23827p
    public final List<C23829r> getArguments() {
        InterfaceC23823l<Object> interfaceC23823l = f87628e[1];
        Object objInvoke = this.f87632d.invoke();
        C19981l.m26524f(objInvoke, "getValue(...)");
        return (List) objInvoke;
    }

    public final int hashCode() {
        int iHashCode = this.f87629a.hashCode() * 31;
        InterfaceC23816e interfaceC23816eMo30179a = mo30179a();
        return getArguments().hashCode() + ((iHashCode + (interfaceC23816eMo30179a != null ? interfaceC23816eMo30179a.hashCode() : 0)) * 31);
    }

    public final String toString() {
        C18499q c18499q = C25483m0.f87671a;
        return C25483m0.m31615d(this.f87629a);
    }
}
