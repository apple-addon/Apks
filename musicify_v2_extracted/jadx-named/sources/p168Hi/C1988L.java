package p168Hi;

import bi.C10085x;
import com.apple.android.music.library3.C12960X0;
import dj.C18164c;
import dj.C18167f;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19964F;
import kotlin.jvm.internal.C19981l;
import p040Bi.AbstractC0422m;
import p040Bi.C0432w;
import p067D1.C0767v;
import p106Ei.AbstractC1164r;
import p106Ei.EnumC1106B;
import p106Ei.InterfaceC1124U;
import p106Ei.InterfaceC1138e;
import p106Ei.InterfaceC1150k;
import p106Ei.InterfaceC1159o0;
import p210Ji.C2939k;
import p291Ni.C4013L;
import p333Pi.C4673f;
import p354Qi.C4813c;
import p354Qi.C4816f;
import p354Qi.C4819i;
import p375Ri.AbstractC5448L;
import p375Ri.C5440D;
import p375Ri.C5479v;
import p435Ui.InterfaceC6853n;
import p456Vi.C7237Q;
import p456Vi.C7245Z;
import p649g1.C18623c;
import p659gj.C18789h;
import p738kj.C19955d;
import p803oi.InterfaceC21233l;
import p903uj.AbstractC23607z;
import p903uj.C23590m0;
import p903uj.EnumC23588l0;
import p918vj.C23851o;
import p918vj.InterfaceC23840d;

/* JADX INFO: renamed from: Hi.L */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1988L implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6458a;

    /* JADX INFO: renamed from: b */
    public final Object f6459b;

    public /* synthetic */ C1988L(Object obj, int i10) {
        this.f6458a = i10;
        this.f6459b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:55:0x015b  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v8, types: [Hi.T, T] */
    /* JADX WARN: Type inference failed for: r8v1, types: [Hi.T, Pi.f, T] */
    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        char c10;
        boolean z10;
        Object obj2 = this.f6459b;
        switch (this.f6458a) {
            case 0:
                C18164c fqName = (C18164c) obj;
                C19981l.m26525g(fqName, "fqName");
                C1990N c1990n = (C1990N) obj2;
                return c1990n.f6464f.mo3292a(c1990n, fqName, c1990n.f6461c);
            case 1:
                C18167f name = (C18167f) obj;
                C19981l.m26525g(name, "name");
                AbstractC5448L abstractC5448L = (AbstractC5448L) obj2;
                C5479v c5479v = abstractC5448L.f18575c;
                if (c5479v != null) {
                    return c5479v.f18579g.invoke(name);
                }
                InterfaceC6853n interfaceC6853nMo8086d = abstractC5448L.f18577e.invoke().mo8086d(name);
                if (interfaceC6853nMo8086d == null || interfaceC6853nMo8086d.mo5266C()) {
                    return null;
                }
                C19964F c19964f = new C19964F();
                boolean z11 = !interfaceC6853nMo8086d.isFinal();
                C4819i c4819i = abstractC5448L.f18574b;
                C4816f c4816fM1397i = C0767v.m1397i(c4819i, interfaceC6853nMo8086d);
                InterfaceC1150k interfaceC1150kMo8071q = abstractC5448L.mo8071q();
                EnumC1106B enumC1106B = EnumC1106B.FINAL;
                AbstractC1164r abstractC1164rM6092a = C4013L.m6092a(interfaceC6853nMo8086d.getVisibility());
                C18167f name2 = interfaceC6853nMo8086d.getName();
                C4813c c4813c = c4819i.f16106a;
                C2939k.a aVarM4774a = c4813c.f16080j.m4774a(interfaceC6853nMo8086d);
                if (interfaceC6853nMo8086d.isFinal() && interfaceC6853nMo8086d.mo5220G()) {
                    c10 = 1;
                    z10 = true;
                } else {
                    c10 = 1;
                    z10 = false;
                }
                ?? M6928T0 = C4673f.m6928T0(interfaceC1150kMo8071q, c4816fM1397i, enumC1106B, abstractC1164rM6092a, z11, name2, aVarM4774a, z10);
                c19964f.f64587a = M6928T0;
                M6928T0.m3300Q0(null, null, null, null);
                AbstractC23607z abstractC23607zM8486d = c4819i.f16109d.m8486d(interfaceC6853nMo8086d.getType(), C12960X0.m16706h(EnumC23588l0.COMMON, false, null, 7));
                if ((AbstractC0422m.m761H(abstractC23607zM8486d) || AbstractC0422m.m762I(abstractC23607zM8486d)) && interfaceC6853nMo8086d.isFinal()) {
                    interfaceC6853nMo8086d.mo5220G();
                }
                C1995T c1995t = (C1995T) c19964f.f64587a;
                C10085x c10085x = C10085x.f36819a;
                c1995t.m3302S0(abstractC23607zM8486d, c10085x, abstractC5448L.mo8078p(), null, c10085x);
                InterfaceC1150k interfaceC1150kMo8071q2 = abstractC5448L.mo8071q();
                InterfaceC1138e interfaceC1138e = interfaceC1150kMo8071q2 instanceof InterfaceC1138e ? (InterfaceC1138e) interfaceC1150kMo8071q2 : null;
                if (interfaceC1138e != null) {
                    c19964f.f64587a = c4813c.f16094x.mo26889b(interfaceC1138e, (C1995T) c19964f.f64587a, c4819i);
                }
                T t9 = c19964f.f64587a;
                InterfaceC1159o0 interfaceC1159o0 = (InterfaceC1159o0) t9;
                AbstractC23607z type = ((C1995T) t9).getType();
                if (interfaceC1159o0 == null) {
                    C18789h.m24925a(66);
                    throw null;
                }
                if (type == null) {
                    C18789h.m24925a(67);
                    throw null;
                }
                int i10 = C18789h.f60434a;
                if (!interfaceC1159o0.mo1909N() && !C18623c.m24757l(type)) {
                    if (C23590m0.m29944b(type)) {
                        ((C1995T) c19964f.f64587a).m3336M0(null, new C5440D(abstractC5448L, interfaceC6853nMo8086d, c19964f));
                    } else {
                        AbstractC0422m abstractC0422mM26451e = C19955d.m26451e(interfaceC1159o0);
                        if (AbstractC0422m.m761H(type)) {
                            ((C1995T) c19964f.f64587a).m3336M0(null, new C5440D(abstractC5448L, interfaceC6853nMo8086d, c19964f));
                        } else {
                            C23851o c23851o = InterfaceC23840d.f79668a;
                            if (c23851o.m30246c(abstractC0422mM26451e.m788v(), type) || c23851o.m30246c(abstractC0422mM26451e.m779k("Number").mo1865m(), type) || c23851o.m30246c(abstractC0422mM26451e.m773e(), type) || C0432w.m805a(type)) {
                                ((C1995T) c19964f.f64587a).m3336M0(null, new C5440D(abstractC5448L, interfaceC6853nMo8086d, c19964f));
                            }
                        }
                    }
                }
                InterfaceC1124U interfaceC1124U = (InterfaceC1124U) c19964f.f64587a;
                c4813c.f16077g.getClass();
                if (interfaceC1124U != null) {
                    return (InterfaceC1124U) c19964f.f64587a;
                }
                Object[] objArr = new Object[3];
                switch (6) {
                    case 1:
                        objArr[0] = "member";
                        break;
                    case 2:
                    case 4:
                    case 6:
                    case 8:
                        objArr[0] = "descriptor";
                        break;
                    case 3:
                        objArr[0] = "element";
                        break;
                    case 5:
                        objArr[0] = "field";
                        break;
                    case 7:
                        objArr[0] = "javaClass";
                        break;
                    default:
                        objArr[0] = "fqName";
                        break;
                }
                objArr[c10] = "kotlin/reflect/jvm/internal/impl/load/java/components/JavaResolverCache$1";
                switch (6) {
                    case 1:
                    case 2:
                        objArr[2] = "recordMethod";
                        break;
                    case 3:
                    case 4:
                        objArr[2] = "recordConstructor";
                        break;
                    case 5:
                    case 6:
                        objArr[2] = "recordField";
                        break;
                    case 7:
                    case 8:
                        objArr[2] = "recordClass";
                        break;
                    default:
                        objArr[2] = "getClassResolvedFromSource";
                        break;
                }
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
            case 2:
                C7245Z.a.C26052a function = (C7245Z.a.C26052a) obj;
                C19981l.m26525g(function, "$this$function");
                function.m9707a((String) obj2, C7237Q.f24588b);
                return Unit.f64582a;
            default:
                ((List) obj2).get(((Number) obj).intValue());
                return null;
        }
    }
}
