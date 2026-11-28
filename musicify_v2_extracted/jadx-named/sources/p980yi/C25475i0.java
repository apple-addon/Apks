package p980yi;

import bi.C10075n;
import bi.C10076o;
import bi.C10085x;
import com.google.android.gms.internal.cast.C16500B0;
import dj.C18167f;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;
import p040Bi.AbstractC0422m;
import p040Bi.C0427r;
import p062Ci.C0644a;
import p084Di.C0884g;
import p084Di.C0886i;
import p084Di.C0888k;
import p084Di.C0897t;
import p084Di.C0901x;
import p106Ei.C1112H;
import p106Ei.InterfaceC1139e0;
import p148Gi.InterfaceC1704a;
import p148Gi.InterfaceC1706c;
import p168Hi.C1987K;
import p168Hi.C1990N;
import p168Hi.C2026r;
import p210Ji.C2929a;
import p210Ji.C2932d;
import p210Ji.C2935g;
import p210Ji.C2937i;
import p210Ji.C2938j;
import p210Ji.C2939k;
import p231Ki.C3361f;
import p237L3.C3457p;
import p271Mi.C3766b;
import p291Ni.C4016c;
import p291Ni.C4029p;
import p291Ni.C4036w;
import p312Oi.C4528i;
import p312Oi.InterfaceC4533n;
import p354Qi.C4813c;
import p354Qi.C4814d;
import p354Qi.C4818h;
import p371Re.C5173M;
import p456Vi.C7244Y;
import p457W.C7296K;
import p476Wi.C7496j;
import p476Wi.C7499m;
import p476Wi.C7500n;
import p476Wi.C7501o;
import p476Wi.InterfaceC7512z;
import p583cj.C10371e;
import p583cj.C10374h;
import p838qj.C22849e;
import p838qj.C22856l;
import p838qj.C22865u;
import p859rj.C22998a;
import p903uj.C23589m;
import p918vj.C23851o;
import p918vj.InterfaceC23850n;
import sa.C23136d;
import tj.C23360c;
import tj.InterfaceC23368k;

/* JADX INFO: renamed from: yi.i0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25475i0 {

    /* JADX INFO: renamed from: a */
    public static final ConcurrentHashMap f87644a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a */
    public static final C2938j m31607a(Class<?> cls) {
        InterfaceC1704a interfaceC1704aM1544L;
        InterfaceC1706c interfaceC1706cM1544L;
        C19981l.m26525g(cls, "<this>");
        ClassLoader classLoaderM5238d = C3361f.m5238d(cls);
        C25491q0 c25491q0 = new C25491q0(classLoaderM5238d);
        ConcurrentHashMap concurrentHashMap = f87644a;
        WeakReference weakReference = (WeakReference) concurrentHashMap.get(c25491q0);
        if (weakReference != null) {
            C2938j c2938j = (C2938j) weakReference.get();
            if (c2938j != null) {
                return c2938j;
            }
            concurrentHashMap.remove(c25491q0, weakReference);
        }
        C2935g c2935g = new C2935g(classLoaderM5238d);
        ClassLoader classLoader = Unit.class.getClassLoader();
        C19981l.m26524f(classLoader, "getClassLoader(...)");
        C2935g c2935g2 = new C2935g(classLoader);
        C2932d c2932d = new C2932d(classLoaderM5238d);
        String moduleName = "runtime module for " + classLoaderM5238d;
        C2937i c2937i = C2937i.f9529b;
        C2939k c2939k = C2939k.f9532a;
        C19981l.m26525g(moduleName, "moduleName");
        C23360c c23360c = new C23360c("DeserializationComponentsForJava.ModuleData");
        C0888k c0888k = new C0888k(c23360c, C0888k.a.FROM_DEPENDENCIES);
        C1990N c1990n = new C1990N(C18167f.m24184q("<" + moduleName + '>'), c23360c, c0888k, 56);
        InterfaceC23368k interfaceC23368k = c23360c.f78046a;
        interfaceC23368k.lock();
        try {
            if (c0888k.f1449a != null) {
                throw new AssertionError("Built-ins module is already set: " + c0888k.f1449a + " (attempting to reset to " + c1990n + ")");
            }
            c0888k.f1449a = c1990n;
            interfaceC23368k.unlock();
            c0888k.f2938f = new C0886i(c1990n, 0);
            C7499m c7499m = new C7499m();
            C23136d c23136d = new C23136d(2);
            C1112H c1112h = new C1112H(c23360c, c1990n);
            InterfaceC7512z.a aVar = InterfaceC7512z.a.f25490a;
            InterfaceC4533n.a aVar2 = InterfaceC4533n.f15377a;
            C4528i c4528i = C4528i.f15369a;
            C10085x c10085x = C10085x.f36819a;
            C7296K c7296k = new C7296K(c23360c);
            InterfaceC1139e0.a aVar3 = InterfaceC1139e0.a.f3444a;
            C3766b c3766b = C3766b.f12743a;
            C0427r c0427r = new C0427r(c1990n, c1112h);
            C4036w javaTypeEnhancementState = C4036w.f13719d;
            C19981l.m26525g(javaTypeEnhancementState, "javaTypeEnhancementState");
            C4016c c4016c = new C4016c(javaTypeEnhancementState);
            C4814d c4814d = C4814d.f16095a;
            C7244Y c7244y = new C7244Y();
            C4029p c4029p = C4029p.f13698a;
            InterfaceC23850n.f79687b.getClass();
            C23851o c23851o = InterfaceC23850n.a.f79689b;
            C4818h c4818h = new C4818h(new C4813c(c23360c, c2932d, c2935g, c7499m, aVar2, c2937i, c4528i, c7296k, c2939k, c23136d, aVar, aVar3, c3766b, c1990n, c0427r, c4016c, c7244y, c4029p, c4814d, c23851o, javaTypeEnhancementState, new C5173M(3)));
            C10371e jvmMetadataVersion = C10371e.f37936g;
            C19981l.m26525g(jvmMetadataVersion, "jvmMetadataVersion");
            C7500n c7500n = new C7500n(c2935g, c7499m);
            C7496j c7496j = new C7496j(c1990n, c1112h, c23360c, c2935g);
            c7496j.f25440f = jvmMetadataVersion;
            List listM568l = C0354c.m568l(C23589m.f78820a);
            AbstractC0422m abstractC0422m = c1990n.f6462d;
            C0888k c0888k2 = abstractC0422m instanceof C0888k ? (C0888k) abstractC0422m : null;
            C7501o c7501o = C7501o.f25469a;
            if (c0888k2 == null || (interfaceC1704aM1544L = c0888k2.m1544L()) == null) {
                interfaceC1704aM1544L = InterfaceC1704a.a.f5553a;
            }
            InterfaceC1704a interfaceC1704a = interfaceC1704aM1544L;
            if (c0888k2 == null || (interfaceC1706cM1544L = c0888k2.m1544L()) == null) {
                interfaceC1706cM1544L = InterfaceC1706c.b.f5555a;
            }
            C22856l c22856l = new C22856l(c23360c, c1990n, c7500n, c7496j, c4818h, c2937i, c7501o, c10085x, c1112h, interfaceC1704a, interfaceC1706cM1544L, C10374h.f37944a, c23851o, new C7296K(c23360c), listM568l, C22865u.f76199a);
            c7499m.f25466a = c22856l;
            c23136d.f77236b = new C3457p(c4818h);
            C0897t additionalClassPartsProvider = c0888k.m1544L();
            C0897t platformDependentDeclarationFilter = c0888k.m1544L();
            C7296K c7296k2 = new C7296K(c23360c);
            C19981l.m26525g(additionalClassPartsProvider, "additionalClassPartsProvider");
            C19981l.m26525g(platformDependentDeclarationFilter, "platformDependentDeclarationFilter");
            C0901x c0901x = new C0901x(c23360c, c2935g2, c1990n);
            C16500B0 c16500b0 = new C16500B0(c0901x);
            C22998a c22998a = C22998a.f76875m;
            c0901x.f76139d = new C22856l(c23360c, c1990n, c16500b0, new C22849e(c1990n, c1112h, c22998a), c0901x, C10076o.m14390t(new C0644a(c23360c, c1990n), new C0884g(c23360c, c1990n)), c1112h, additionalClassPartsProvider, platformDependentDeclarationFilter, c22998a.f70306a, c23851o, c7296k2, 262144);
            c1990n.f6465g = new C1987K(C10075n.m14379m0(new C1990N[]{c1990n}), 0);
            c1990n.f6466h = new C2026r(C10076o.m14390t(c4818h, c0901x), "CompositeProvider@RuntimeModuleData for " + c1990n);
            C2938j c2938j2 = new C2938j(c22856l, new C2929a(c2935g, c7499m));
            while (true) {
                WeakReference weakReference2 = (WeakReference) concurrentHashMap.putIfAbsent(c25491q0, new WeakReference(c2938j2));
                if (weakReference2 == null) {
                    return c2938j2;
                }
                C2938j c2938j3 = (C2938j) weakReference2.get();
                if (c2938j3 != null) {
                    return c2938j3;
                }
                concurrentHashMap.remove(c25491q0, weakReference2);
            }
        } catch (Throwable th2) {
            try {
                c23360c.f78047b.getClass();
                throw th2;
            } catch (Throwable th3) {
                interfaceC23368k.unlock();
                throw th3;
            }
        }
    }
}
