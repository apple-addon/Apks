package p064Ck;

import android.os.Build;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p067D1.C0748c;
import p127Fi.InterfaceC1435a;
import p127Fi.InterfaceC1441g;
import p149Gj.C1732w;
import p170I.C2126l0;
import p268Mf.C3736p;
import p268Mf.C3740t;
import p292Nj.C4101g;
import p372Rf.C5417p;
import p372Rf.InterfaceC5418q;
import p437V.C6907H;
import p437V.C6923Y;
import p437V.C6924Z;

/* JADX INFO: renamed from: Ck.b0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C0681b0 implements InterfaceC0704n, InterfaceC1435a, InterfaceC5418q {

    /* JADX INFO: renamed from: a */
    public final Object f2300a;

    public /* synthetic */ C0681b0(Object obj) {
        this.f2300a = obj;
    }

    /* JADX INFO: renamed from: I0 */
    public static /* synthetic */ void m1276I0(int i10) {
        String str = i10 != 1 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i10 != 1 ? 3 : 2];
        if (i10 != 1) {
            objArr[0] = "annotations";
        } else {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotatedImpl";
        }
        if (i10 != 1) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotatedImpl";
        } else {
            objArr[1] = "getAnnotations";
        }
        if (i10 != 1) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i10 == 1) {
            throw new IllegalStateException(str2);
        }
    }

    /* JADX INFO: renamed from: J0 */
    public String m1277J0() {
        String str = Build.MANUFACTURER;
        String str2 = Build.MODEL;
        C19981l.m26522d(str2);
        C19981l.m26522d(str);
        return C1732w.m2973E(str2, str, false) ? str2 : str.concat(str2);
    }

    @Override // p064Ck.InterfaceC0704n
    /* JADX INFO: renamed from: U */
    public Object mo1278U(float f10, C2126l0 c2126l0, C0671T c0671t) {
        return C0748c.m1362c((C6924Z) this.f2300a, f10, c2126l0, c0671t);
    }

    @Override // p127Fi.InterfaceC1435a
    public InterfaceC1441g getAnnotations() {
        InterfaceC1441g interfaceC1441g = (InterfaceC1441g) this.f2300a;
        if (interfaceC1441g != null) {
            return interfaceC1441g;
        }
        m1276I0(1);
        throw null;
    }

    @Override // p064Ck.InterfaceC0704n
    /* JADX INFO: renamed from: n0 */
    public InterfaceC0702m mo1279n0() {
        return new C0679a0(((C6924Z) this.f2300a).m9318i());
    }

    @Override // p372Rf.InterfaceC5420s
    /* JADX INFO: renamed from: o */
    public /* bridge */ /* synthetic */ Object mo1280o() {
        return new C3740t((C3736p) ((C5417p) this.f2300a).mo1280o());
    }

    @Override // p064Ck.InterfaceC0704n
    /* JADX INFO: renamed from: t */
    public int mo1281t() {
        return ((C6924Z) this.f2300a).m9317h();
    }

    @Override // p064Ck.InterfaceC0704n
    /* JADX INFO: renamed from: u */
    public int mo1282u() {
        return ((C6924Z) this.f2300a).m9316g();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p064Ck.InterfaceC0704n
    /* JADX INFO: renamed from: y */
    public Unit mo1283y(int i10, int i11) {
        C6924Z c6924z = (C6924Z) this.f2300a;
        if (c6924z.f23383h.mo4864b()) {
            C4101g.m6221c(((C6907H) c6924z.f23380e.getValue()).f23289h, null, null, new C6923Y(c6924z, null), 3);
        }
        c6924z.m9319j(i10, i11, false);
        return Unit.f64582a;
    }

    public C0681b0(InterfaceC1441g interfaceC1441g) {
        if (interfaceC1441g != null) {
            this.f2300a = interfaceC1441g;
        } else {
            m1276I0(0);
            throw null;
        }
    }
}
