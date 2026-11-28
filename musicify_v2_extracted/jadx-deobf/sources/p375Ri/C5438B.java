package p375Ri;

import ai.C8537n;
import dj.C18163b;
import dj.C18164c;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p106Ei.InterfaceC1138e;
import p149Gj.C1732w;
import p210Ji.C2932d;
import p210Ji.C2933e;
import p210Ji.C2934f;
import p210Ji.C2935g;
import p231Ki.C3361f;
import p231Ki.C3375t;
import p354Qi.C4813c;
import p354Qi.C4819i;
import p435Ui.EnumC6839B;
import p435Ui.InterfaceC6846g;
import p456Vi.C7237Q;
import p456Vi.C7245Z;
import p476Wi.C7499m;
import p476Wi.C7506t;
import p476Wi.InterfaceC7505s;
import p495Xi.C7849a;
import p583cj.C10371e;
import p803oi.InterfaceC21233l;
import p838qj.C22852h;

/* JADX INFO: renamed from: Ri.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5438B implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18546a;

    /* JADX INFO: renamed from: b */
    public final Object f18547b;

    /* JADX INFO: renamed from: c */
    public final Object f18548c;

    public /* synthetic */ C5438B(Object obj, int i10, Object obj2) {
        this.f18546a = i10;
        this.f18547b = obj;
        this.f18548c = obj2;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        InterfaceC7505s.a.b bVarMo4770a;
        C5439C.b aVar;
        InterfaceC1138e interfaceC1138eM29161a;
        switch (this.f18546a) {
            case 0:
                C5439C.a request = (C5439C.a) obj;
                C19981l.m26525g(request, "request");
                C5439C c5439c = (C5439C) this.f18547b;
                C18163b c18163b = new C18163b(c5439c.f18550o.f6477e, request.f18553a);
                C4819i c4819i = (C4819i) this.f18548c;
                C4813c c4813c = c4819i.f16106a;
                InterfaceC6846g javaClass = request.f18554b;
                if (javaClass != null) {
                    bVarMo4770a = c4813c.f16073c.m4771b(javaClass, c5439c.m8073w());
                } else {
                    bVarMo4770a = c4813c.f16073c.mo4770a(c18163b, c5439c.m8073w());
                }
                C2934f c2934f = bVarMo4770a != null ? bVarMo4770a.f25485a : null;
                C18163b c18163bM5235a = c2934f != null ? C3361f.m5235a(c2934f.f9524a) : null;
                if (c18163bM5235a != null && (c18163bM5235a.m24165g() || c18163bM5235a.f58404c)) {
                    return null;
                }
                if (c2934f == null) {
                    aVar = C5439C.b.C26016b.f18556a;
                } else if (c2934f.f9525b.f26786a == C7849a.a.CLASS) {
                    C7499m c7499m = c5439c.f18574b.f16106a.f16074d;
                    c7499m.getClass();
                    C22852h c22852hM9951f = c7499m.m9951f(c2934f);
                    if (c22852hM9951f == null) {
                        interfaceC1138eM29161a = null;
                    } else {
                        interfaceC1138eM29161a = c7499m.m9948c().f76174t.m29161a(C3361f.m5235a(c2934f.f9524a), c22852hM9951f);
                    }
                    aVar = interfaceC1138eM29161a != null ? new C5439C.b.a(interfaceC1138eM29161a) : C5439C.b.C26016b.f18556a;
                } else {
                    aVar = C5439C.b.c.f18557a;
                }
                if (aVar instanceof C5439C.b.a) {
                    return ((C5439C.b.a) aVar).f18555a;
                }
                if (aVar instanceof C5439C.b.c) {
                    return null;
                }
                if (!(aVar instanceof C5439C.b.C26016b)) {
                    throw new C8537n();
                }
                if (javaClass == null) {
                    C2932d c2932d = c4813c.f16072b;
                    c2932d.getClass();
                    String strM2971C = C1732w.m2971C(c18163b.f58403b.f58406a.f58409a, '.', '$');
                    C18164c c18164c = c18163b.f58402a;
                    if (!c18164c.f58406a.m24175c()) {
                        strM2971C = c18164c.f58406a.f58409a + '.' + strM2971C;
                    }
                    Class clsM4763i = C2933e.m4763i((ClassLoader) c2932d.f9522a, strM2971C);
                    javaClass = clsM4763i != null ? new C3375t(clsM4763i) : null;
                }
                if (EnumC6839B.BINARY != null) {
                    C18164c c18164cMo5245c = javaClass != null ? javaClass.mo5245c() : null;
                    if (c18164cMo5245c == null || c18164cMo5245c.f58406a.m24175c()) {
                        return null;
                    }
                    C18164c c18164cM24169b = c18164cMo5245c.m24169b();
                    C5483z c5483z = c5439c.f18550o;
                    if (!c18164cM24169b.equals(c5483z.f6477e)) {
                        return null;
                    }
                    C5471n c5471n = new C5471n(c4819i, c5483z, javaClass, null);
                    c4813c.f16089s.getClass();
                    return c5471n;
                }
                StringBuilder sb2 = new StringBuilder("Couldn't find kotlin binary class for light class created by kotlin binary file\nJavaClass: ");
                sb2.append(javaClass);
                sb2.append("\nClassId: ");
                sb2.append(c18163b);
                sb2.append("\nfindKotlinClass(JavaClass) = ");
                C10371e jvmMetadataVersion = c5439c.m8073w();
                C2935g c2935g = c4813c.f16073c;
                C19981l.m26525g(c2935g, "<this>");
                C19981l.m26525g(javaClass, "javaClass");
                C19981l.m26525g(jvmMetadataVersion, "jvmMetadataVersion");
                InterfaceC7505s.a.b bVarM4771b = c2935g.m4771b(javaClass, jvmMetadataVersion);
                sb2.append(bVarM4771b != null ? bVarM4771b.f25485a : null);
                sb2.append("\nfindKotlinClass(ClassId) = ");
                sb2.append(C7506t.m9957a(c4813c.f16073c, c18163b, c5439c.m8073w()));
                sb2.append('\n');
                throw new IllegalStateException(sb2.toString());
            default:
                C7245Z.a.C26052a function = (C7245Z.a.C26052a) obj;
                C19981l.m26525g(function, "$this$function");
                function.m9707a((String) this.f18547b, C7237Q.f24587a);
                function.m9708b((String) this.f18548c, C7237Q.f24588b, C7237Q.f24589c);
                return Unit.f64582a;
        }
    }
}
