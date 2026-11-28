package p980yi;

import ai.C8537n;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19969K;
import kotlin.jvm.internal.C19981l;
import kotlin.jvm.internal.C19993x;
import ni.C20883a;
import p106Ei.InterfaceC1132b;
import p106Ei.InterfaceC1138e;
import p106Ei.InterfaceC1143g0;
import p106Ei.InterfaceC1144h;
import p106Ei.InterfaceC1150k;
import p210Ji.C2934f;
import p238L4.C3466h;
import p375Ri.C5463f;
import p476Wi.C7502p;
import p476Wi.InterfaceC7507u;
import p903uj.EnumC23596p0;
import sj.InterfaceC23224o;
import sj.InterfaceC23225p;
import vi.EnumC23830s;
import vi.InterfaceC23823l;
import vi.InterfaceC23827p;
import vi.InterfaceC23828q;

/* JADX INFO: renamed from: yi.f0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25469f0 implements InterfaceC23828q, InterfaceC25433A {

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ InterfaceC23823l<Object>[] f87635d = {C19965G.f64588a.mo26499g(new C19993x(C25469f0.class, "upperBounds", "getUpperBounds()Ljava/util/List;", 0))};

    /* JADX INFO: renamed from: a */
    public final InterfaceC1143g0 f87636a;

    /* JADX INFO: renamed from: b */
    public final C25477j0.a f87637b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC25471g0 f87638c;

    /* JADX INFO: renamed from: yi.f0$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f87639a;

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
            f87639a = iArr;
        }
    }

    public C25469f0(InterfaceC25471g0 interfaceC25471g0, InterfaceC1143g0 descriptor) {
        Class<?> cls;
        C25499y c25499yM31605a;
        Object objMo1862D0;
        C19981l.m26525g(descriptor, "descriptor");
        this.f87636a = descriptor;
        this.f87637b = C25477j0.m31609a(null, new C5463f(this, 1));
        if (interfaceC25471g0 == null) {
            InterfaceC1150k interfaceC1150kMo1223d = descriptor.mo1223d();
            C19981l.m26524f(interfaceC1150kMo1223d, "getContainingDeclaration(...)");
            if (interfaceC1150kMo1223d instanceof InterfaceC1138e) {
                objMo1862D0 = m31605a((InterfaceC1138e) interfaceC1150kMo1223d);
            } else {
                if (!(interfaceC1150kMo1223d instanceof InterfaceC1132b)) {
                    throw new C25473h0("Unknown type parameter container: " + interfaceC1150kMo1223d);
                }
                InterfaceC1150k interfaceC1150kMo1223d2 = ((InterfaceC1132b) interfaceC1150kMo1223d).mo1223d();
                C19981l.m26524f(interfaceC1150kMo1223d2, "getContainingDeclaration(...)");
                if (interfaceC1150kMo1223d2 instanceof InterfaceC1138e) {
                    c25499yM31605a = m31605a((InterfaceC1138e) interfaceC1150kMo1223d2);
                } else {
                    InterfaceC23225p interfaceC23225p = interfaceC1150kMo1223d instanceof InterfaceC23225p ? (InterfaceC23225p) interfaceC1150kMo1223d : null;
                    if (interfaceC23225p == null) {
                        throw new C25473h0("Non-class callable descriptor must be deserialized: " + interfaceC1150kMo1223d);
                    }
                    InterfaceC23224o interfaceC23224oMo29508J = interfaceC23225p.mo29508J();
                    C7502p c7502p = interfaceC23224oMo29508J instanceof C7502p ? (C7502p) interfaceC23224oMo29508J : null;
                    InterfaceC7507u interfaceC7507u = c7502p != null ? c7502p.f25472d : null;
                    C2934f c2934f = interfaceC7507u instanceof C2934f ? (C2934f) interfaceC7507u : null;
                    if (c2934f == null || (cls = c2934f.f9524a) == null) {
                        throw new C25473h0("Container of deserialized member is not resolved: " + interfaceC23225p);
                    }
                    c25499yM31605a = (C25499y) C20883a.m27454k(cls);
                }
                objMo1862D0 = interfaceC1150kMo1223d.mo1862D0(new C3466h(c25499yM31605a), Unit.f64582a);
            }
            interfaceC25471g0 = (InterfaceC25471g0) objMo1862D0;
        }
        this.f87638c = interfaceC25471g0;
    }

    /* JADX INFO: renamed from: a */
    public static C25499y m31605a(InterfaceC1138e interfaceC1138e) {
        Class<?> clsM31632k = C25489p0.m31632k(interfaceC1138e);
        C25499y c25499y = (C25499y) (clsM31632k != null ? C20883a.m27454k(clsM31632k) : null);
        if (c25499y != null) {
            return c25499y;
        }
        throw new C25473h0("Type parameter container is not resolved: " + interfaceC1138e.mo1223d());
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C25469f0)) {
            return false;
        }
        C25469f0 c25469f0 = (C25469f0) obj;
        return C19981l.m26521c(this.f87638c, c25469f0.f87638c) && getName().equals(c25469f0.getName());
    }

    @Override // p980yi.InterfaceC25433A
    public final InterfaceC1144h getDescriptor() {
        return this.f87636a;
    }

    @Override // vi.InterfaceC23828q
    public final String getName() {
        String strM24185e = this.f87636a.getName().m24185e();
        C19981l.m26524f(strM24185e, "asString(...)");
        return strM24185e;
    }

    @Override // vi.InterfaceC23828q
    public final List<InterfaceC23827p> getUpperBounds() {
        InterfaceC23823l<Object> interfaceC23823l = f87635d[0];
        Object objInvoke = this.f87637b.invoke();
        C19981l.m26524f(objInvoke, "getValue(...)");
        return (List) objInvoke;
    }

    public final int hashCode() {
        return getName().hashCode() + (this.f87638c.hashCode() * 31);
    }

    public final String toString() {
        EnumC23830s enumC23830s;
        StringBuilder sb2 = new StringBuilder();
        int i10 = a.f87639a[this.f87636a.mo1861B().ordinal()];
        if (i10 == 1) {
            enumC23830s = EnumC23830s.INVARIANT;
        } else if (i10 == 2) {
            enumC23830s = EnumC23830s.f79655IN;
        } else {
            if (i10 != 3) {
                throw new C8537n();
            }
            enumC23830s = EnumC23830s.OUT;
        }
        int i11 = C19969K.f64590a[enumC23830s.ordinal()];
        if (i11 == 1) {
            Unit unit = Unit.f64582a;
        } else if (i11 == 2) {
            sb2.append("in ");
        } else {
            if (i11 != 3) {
                throw new C8537n();
            }
            sb2.append("out ");
        }
        sb2.append(getName());
        return sb2.toString();
    }
}
