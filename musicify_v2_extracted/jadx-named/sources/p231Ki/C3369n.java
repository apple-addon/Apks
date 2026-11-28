package p231Ki;

import dj.C18163b;
import dj.C18167f;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p106Ei.C1118N;
import p106Ei.InterfaceC1113I;
import p106Ei.InterfaceC1138e;
import p148Gi.InterfaceC1705b;
import p456Vi.C7237Q;
import p456Vi.C7245Z;
import p515Yi.C7997b;
import p515Yi.C8014s;
import p515Yi.C8017v;
import p552aj.AbstractC8550a;
import p552aj.C8556g;
import p552aj.C8557h;
import p552aj.InterfaceC8552c;
import p683i1.C19044F;
import p757m1.InterfaceC20458A;
import p803oi.InterfaceC21233l;
import p838qj.AbstractC22859o;
import p838qj.AbstractC22860p;
import p838qj.C22852h;
import p838qj.C22854j;
import p838qj.C22856l;
import p838qj.C22858n;
import p984z0.InterfaceC25614q0;
import sj.AbstractC23226q;
import sj.C23219j;

/* JADX INFO: renamed from: Ki.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3369n implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f11379a;

    /* JADX INFO: renamed from: b */
    public Object f11380b;

    public /* synthetic */ C3369n() {
        this.f11379a = 2;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:65:0x0168  */
    /* JADX WARN: Code duplicated, block: B:70:0x0182  */
    /* JADX WARN: Code duplicated, block: B:84:? A[RETURN, SYNTHETIC] */
    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        boolean zEquals;
        Object next;
        InterfaceC1113I interfaceC1113I;
        C22858n c22858nM29162a;
        AbstractC22859o abstractC22859o;
        C18167f c18167fM24164f;
        InterfaceC1138e interfaceC1138eMo1215c;
        switch (this.f11379a) {
            case 0:
                Method method = (Method) obj;
                boolean z10 = false;
                if (!method.isSynthetic()) {
                    if (((C3375t) this.f11380b).f11386a.isEnum()) {
                        String name = method.getName();
                        if (C19981l.m26521c(name, "values")) {
                            Class<?>[] parameterTypes = method.getParameterTypes();
                            C19981l.m26524f(parameterTypes, "getParameterTypes(...)");
                            if (parameterTypes.length == 0) {
                                zEquals = true;
                            } else {
                                zEquals = false;
                            }
                        } else if (C19981l.m26521c(name, "valueOf")) {
                            zEquals = Arrays.equals(method.getParameterTypes(), new Class[]{String.class});
                        } else {
                            zEquals = false;
                        }
                        if (!zEquals) {
                            z10 = true;
                        }
                    } else {
                        z10 = true;
                    }
                }
                return Boolean.valueOf(z10);
            case 1:
                C7245Z.a.C26052a function = (C7245Z.a.C26052a) obj;
                C19981l.m26525g(function, "$this$function");
                function.m9708b((String) this.f11380b, C7237Q.f24588b);
                return Unit.f64582a;
            case 2:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                C19044F c19044f = (C19044F) this.f11380b;
                if (c19044f != null) {
                    c19044f.f60988c = zBooleanValue;
                }
                return Unit.f64582a;
            case 3:
                C22854j.a key = (C22854j.a) obj;
                C19981l.m26525g(key, "key");
                C22854j c22854j = (C22854j) this.f11380b;
                c22854j.getClass();
                C22856l c22856l = c22854j.f76150a;
                Iterator<InterfaceC1705b> it = c22856l.f76165k.iterator();
                do {
                    boolean zHasNext = it.hasNext();
                    C18163b c18163b = key.f76152a;
                    if (!zHasNext) {
                        if (C22854j.f76149c.contains(c18163b)) {
                            return null;
                        }
                        C22852h c22852hMo9952a = key.f76153b;
                        if (c22852hMo9952a == null && (c22852hMo9952a = c22856l.f76158d.mo9952a(c18163b)) == null) {
                            return null;
                        }
                        C18163b c18163bM24163e = c18163b.m24163e();
                        InterfaceC8552c interfaceC8552c = c22852hMo9952a.f76145a;
                        C7997b c7997b = c22852hMo9952a.f76146b;
                        AbstractC8550a abstractC8550a = c22852hMo9952a.f76147c;
                        if (c18163bM24163e != null) {
                            InterfaceC1138e interfaceC1138eM29161a = c22854j.m29161a(c18163bM24163e, null);
                            C23219j c23219j = interfaceC1138eM29161a instanceof C23219j ? (C23219j) interfaceC1138eM29161a : null;
                            if (c23219j == null) {
                                return null;
                            }
                            if (!c23219j.m29511U().m29523m().contains(c18163b.m24164f())) {
                                return null;
                            }
                            c22858nM29162a = c23219j.f77474x;
                        } else {
                            Iterator it2 = C1118N.m1834g(c22856l.f76160f, c18163b.f58402a).iterator();
                            do {
                                if (it2.hasNext()) {
                                    next = it2.next();
                                    InterfaceC1113I interfaceC1113I2 = (InterfaceC1113I) next;
                                    if (interfaceC1113I2 instanceof AbstractC22859o) {
                                        abstractC22859o = (AbstractC22859o) interfaceC1113I2;
                                        c18167fM24164f = c18163b.m24164f();
                                        abstractC22859o.getClass();
                                    }
                                } else {
                                    next = null;
                                }
                                interfaceC1113I = (InterfaceC1113I) next;
                                if (interfaceC1113I == null) {
                                    return null;
                                }
                                C8014s c8014s = c7997b.f27430g0;
                                C19981l.m26524f(c8014s, "getTypeTable(...)");
                                C8556g c8556g = new C8556g(c8014s);
                                C8557h c8557h = C8557h.f29597b;
                                C8017v c8017v = c7997b.f27433i0;
                                C19981l.m26524f(c8017v, "getVersionRequirementTable(...)");
                                c22858nM29162a = c22854j.f76150a.m29162a(interfaceC1113I, interfaceC8552c, c8556g, C8557h.a.m11053a(c8017v), abstractC8550a, null);
                                abstractC8550a = abstractC8550a;
                            } while (!((AbstractC23226q) ((AbstractC22860p) abstractC22859o).mo1554l()).m29523m().contains(c18167fM24164f));
                            interfaceC1113I = (InterfaceC1113I) next;
                            if (interfaceC1113I == null) {
                                return null;
                            }
                            C8014s c8014s2 = c7997b.f27430g0;
                            C19981l.m26524f(c8014s2, "getTypeTable(...)");
                            C8556g c8556g2 = new C8556g(c8014s2);
                            C8557h c8557h2 = C8557h.f29597b;
                            C8017v c8017v2 = c7997b.f27433i0;
                            C19981l.m26524f(c8017v2, "getVersionRequirementTable(...)");
                            c22858nM29162a = c22854j.f76150a.m29162a(interfaceC1113I, interfaceC8552c, c8556g2, C8557h.a.m11053a(c8017v2), abstractC8550a, null);
                            abstractC8550a = abstractC8550a;
                        }
                        return new C23219j(c22858nM29162a, c7997b, interfaceC8552c, abstractC8550a, c22852hMo9952a.f76148d);
                    }
                    interfaceC1138eMo1215c = it.next().mo1215c(c18163b);
                } while (interfaceC1138eMo1215c == null);
                return interfaceC1138eMo1215c;
            default:
                InterfaceC20458A coordinates = (InterfaceC20458A) obj;
                C19981l.m26525g(coordinates, "coordinates");
                ((InterfaceC25614q0) this.f11380b).mo31896o(Float.intBitsToFloat((int) (coordinates.mo26995I(0L) & 4294967295L)));
                return Unit.f64582a;
        }
    }

    public /* synthetic */ C3369n(Object obj, int i10) {
        this.f11379a = i10;
        this.f11380b = obj;
    }
}
