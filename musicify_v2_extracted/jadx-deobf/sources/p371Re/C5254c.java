package p371Re;

import com.google.android.gms.internal.measurement.C17064T1;
import com.google.android.gms.internal.measurement.C17109Z4;
import com.google.android.gms.internal.measurement.C17189k1;
import com.google.android.gms.internal.measurement.C17196l1;
import com.google.android.gms.internal.measurement.C17203m1;
import java.math.BigDecimal;

/* JADX INFO: renamed from: Re.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5254c extends AbstractC5260d {

    /* JADX INFO: renamed from: g */
    public final C17203m1 f17961g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C5355s4 f17962h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5254c(C5355s4 c5355s4, String str, int i10, C17203m1 c17203m1) {
        super(str, i10);
        this.f17962h = c5355s4;
        this.f17961g = c17203m1;
    }

    @Override // p371Re.AbstractC5260d
    /* JADX INFO: renamed from: a */
    public final int mo7648a() {
        return this.f17961g.m21595t();
    }

    @Override // p371Re.AbstractC5260d
    /* JADX INFO: renamed from: f */
    public final boolean mo7649f() {
        return false;
    }

    @Override // p371Re.AbstractC5260d
    /* JADX INFO: renamed from: g */
    public final boolean mo7650g() {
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
    /* JADX INFO: renamed from: h */
    public final boolean m7651h(Long l, Long l10, C17064T1 c17064t1, boolean z10) {
        C17109Z4.m21390a();
        C5355s4 c5355s4 = this.f17962h;
        boolean zM7745r = c5355s4.f18376a.f17823g.m7745r(this.f18021a, C5153I.f17520B0);
        C17203m1 c17203m1 = this.f17961g;
        boolean zM21598z = c17203m1.m21598z();
        boolean zM21591A = c17203m1.m21591A();
        boolean zM21592B = c17203m1.m21592B();
        Object[] objArr = zM21598z || zM21591A || zM21592B;
        Boolean boolM7715c = null;
        boolM7717e = null;
        Boolean boolM7717e = null;
        boolM7715c = null;
        boolM7715c = null;
        boolM7715c = null;
        Boolean boolM7717e2 = null;
        boolM7715c = null;
        if (z10 && objArr != true) {
            c5355s4.mo7589j().f18220H.m7869c("Property filter already evaluated true and it is not associated with an enhanced audience. audience ID, filter ID", Integer.valueOf(this.f18022b), c17203m1.m21593C() ? Integer.valueOf(c17203m1.m21595t()) : null);
            return true;
        }
        C17189k1 c17189k1M21596v = c17203m1.m21596v();
        boolean zM21568z = c17189k1M21596v.m21568z();
        if (c17064t1.m21308L()) {
            if (c17189k1M21596v.m21562B()) {
                boolM7715c = AbstractC5260d.m7715c(AbstractC5260d.m7714b(c17064t1.m21302C(), c17189k1M21596v.m21565w()), zM21568z);
            } else {
                c5355s4.mo7589j().f18227j.m7867a(c5355s4.f18376a.f17832y.m7735g(c17064t1.m21304H()), "No number filter for long property. property");
            }
        } else if (c17064t1.m21306J()) {
            if (c17189k1M21596v.m21562B()) {
                double dM21311t = c17064t1.m21311t();
                try {
                    boolM7717e = AbstractC5260d.m7717e(new BigDecimal(dM21311t), c17189k1M21596v.m21565w(), Math.ulp(dM21311t));
                } catch (NumberFormatException unused) {
                }
                boolM7715c = AbstractC5260d.m7715c(boolM7717e, zM21568z);
            } else {
                c5355s4.mo7589j().f18227j.m7867a(c5355s4.f18376a.f17832y.m7735g(c17064t1.m21304H()), "No number filter for double property. property");
            }
        } else if (!c17064t1.m21310N()) {
            c5355s4.mo7589j().f18227j.m7867a(c5355s4.f18376a.f17832y.m7735g(c17064t1.m21304H()), "User property has no value, property");
        } else if (c17189k1M21596v.m21564D()) {
            boolM7715c = AbstractC5260d.m7715c(AbstractC5260d.m7716d(c17064t1.m21305I(), c17189k1M21596v.m21566x(), c5355s4.mo7589j()), zM21568z);
        } else if (!c17189k1M21596v.m21562B()) {
            c5355s4.mo7589j().f18227j.m7867a(c5355s4.f18376a.f17832y.m7735g(c17064t1.m21304H()), "No string or number filter defined. property");
        } else if (C5301j4.m7763S(c17064t1.m21305I())) {
            String strM21305I = c17064t1.m21305I();
            C17196l1 c17196l1M21565w = c17189k1M21596v.m21565w();
            if (C5301j4.m7763S(strM21305I)) {
                try {
                    boolM7717e2 = AbstractC5260d.m7717e(new BigDecimal(strM21305I), c17196l1M21565w, 0.0d);
                } catch (NumberFormatException unused2) {
                }
            }
            boolM7715c = AbstractC5260d.m7715c(boolM7717e2, zM21568z);
        } else {
            c5355s4.mo7589j().f18227j.m7869c("Invalid user property value for Numeric number filter. property, value", c5355s4.f18376a.f17832y.m7735g(c17064t1.m21304H()), c17064t1.m21305I());
        }
        c5355s4.mo7589j().f18220H.m7867a(boolM7715c == null ? "null" : boolM7715c, "Property filter result");
        if (boolM7715c == null) {
            return false;
        }
        this.f18023c = Boolean.TRUE;
        if (!zM21592B || boolM7715c.booleanValue()) {
            if (!z10 || c17203m1.m21598z()) {
                this.f18024d = boolM7715c;
            }
            if (boolM7715c.booleanValue() && objArr != false && c17064t1.m21309M()) {
                long jM21303E = c17064t1.m21303E();
                if (l != null) {
                    jM21303E = l.longValue();
                }
                if (zM7745r && c17203m1.m21598z() && !c17203m1.m21591A() && l10 != null) {
                    jM21303E = l10.longValue();
                }
                if (c17203m1.m21591A()) {
                    this.f18026f = Long.valueOf(jM21303E);
                } else {
                    this.f18025e = Long.valueOf(jM21303E);
                }
            }
        }
        return true;
    }
}
