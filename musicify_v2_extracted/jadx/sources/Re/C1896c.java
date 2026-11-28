package Re;

import com.google.android.gms.internal.measurement.C4631k1;
import com.google.android.gms.internal.measurement.C4638l1;
import com.google.android.gms.internal.measurement.C4645m1;
import com.google.android.gms.internal.measurement.Z4;
import java.math.BigDecimal;

/* JADX INFO: renamed from: Re.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1896c extends AbstractC1901d {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C4645m1 f17731g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ s4 f17732h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1896c(s4 s4Var, String str, int i10, C4645m1 c4645m1) {
        super(str, i10);
        this.f17732h = s4Var;
        this.f17731g = c4645m1;
    }

    @Override // Re.AbstractC1901d
    public final int a() {
        return this.f17731g.t();
    }

    @Override // Re.AbstractC1901d
    public final boolean f() {
        return false;
    }

    @Override // Re.AbstractC1901d
    public final boolean g() {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final boolean h(Long l, Long l10, com.google.android.gms.internal.measurement.T1 t9, boolean z10) {
        Z4.a();
        s4 s4Var = this.f17732h;
        boolean zR = s4Var.f18141a.f17595g.r(this.f17790a, I.f17299B0);
        C4645m1 c4645m1 = this.f17731g;
        boolean z11 = c4645m1.z();
        boolean zA = c4645m1.A();
        boolean zB = c4645m1.B();
        Object[] objArr = z11 || zA || zB;
        Boolean boolC = null;
        boolE = null;
        Boolean boolE = null;
        boolC = null;
        boolC = null;
        boolC = null;
        Boolean boolE2 = null;
        boolC = null;
        if (z10 && objArr != true) {
            s4Var.j().f17987H.c("Property filter already evaluated true and it is not associated with an enhanced audience. audience ID, filter ID", Integer.valueOf(this.f17791b), c4645m1.C() ? Integer.valueOf(c4645m1.t()) : null);
            return true;
        }
        C4631k1 c4631k1V = c4645m1.v();
        boolean z12 = c4631k1V.z();
        if (t9.L()) {
            if (c4631k1V.B()) {
                boolC = AbstractC1901d.c(AbstractC1901d.b(t9.C(), c4631k1V.w()), z12);
            } else {
                s4Var.j().f17994j.a(s4Var.f18141a.f17603y.g(t9.H()), "No number filter for long property. property");
            }
        } else if (t9.J()) {
            if (c4631k1V.B()) {
                double dT = t9.t();
                try {
                    boolE = AbstractC1901d.e(new BigDecimal(dT), c4631k1V.w(), Math.ulp(dT));
                } catch (NumberFormatException unused) {
                }
                boolC = AbstractC1901d.c(boolE, z12);
            } else {
                s4Var.j().f17994j.a(s4Var.f18141a.f17603y.g(t9.H()), "No number filter for double property. property");
            }
        } else if (!t9.N()) {
            s4Var.j().f17994j.a(s4Var.f18141a.f17603y.g(t9.H()), "User property has no value, property");
        } else if (c4631k1V.D()) {
            boolC = AbstractC1901d.c(AbstractC1901d.d(t9.I(), c4631k1V.x(), s4Var.j()), z12);
        } else if (!c4631k1V.B()) {
            s4Var.j().f17994j.a(s4Var.f18141a.f17603y.g(t9.H()), "No string or number filter defined. property");
        } else if (j4.S(t9.I())) {
            String strI = t9.I();
            C4638l1 c4638l1W = c4631k1V.w();
            if (j4.S(strI)) {
                try {
                    boolE2 = AbstractC1901d.e(new BigDecimal(strI), c4638l1W, 0.0d);
                } catch (NumberFormatException unused2) {
                }
            }
            boolC = AbstractC1901d.c(boolE2, z12);
        } else {
            s4Var.j().f17994j.c("Invalid user property value for Numeric number filter. property, value", s4Var.f18141a.f17603y.g(t9.H()), t9.I());
        }
        s4Var.j().f17987H.a(boolC == null ? "null" : boolC, "Property filter result");
        if (boolC == null) {
            return false;
        }
        this.f17792c = Boolean.TRUE;
        if (!zB || boolC.booleanValue()) {
            if (!z10 || c4645m1.z()) {
                this.f17793d = boolC;
            }
            if (boolC.booleanValue() && objArr != false && t9.M()) {
                long jE = t9.E();
                if (l != null) {
                    jE = l.longValue();
                }
                if (zR && c4645m1.z() && !c4645m1.A() && l10 != null) {
                    jE = l10.longValue();
                }
                if (c4645m1.A()) {
                    this.f17795f = Long.valueOf(jE);
                } else {
                    this.f17794e = Long.valueOf(jE);
                }
            }
        }
        return true;
    }
}
