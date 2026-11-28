package p170I;

import kotlin.jvm.internal.C19981l;
import p081Df.C0853d;
import p118F9.C1361g;

/* JADX INFO: renamed from: I.l0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2126l0<T> implements InterfaceC2049E<T> {

    /* JADX INFO: renamed from: a */
    public final float f6858a;

    /* JADX INFO: renamed from: b */
    public final float f6859b;

    /* JADX INFO: renamed from: c */
    public final T f6860c;

    public C2126l0() {
        this(null, 7);
    }

    @Override // p170I.InterfaceC2125l
    /* JADX INFO: renamed from: a */
    public final InterfaceC2121j1 mo3389a(InterfaceC2077S0 interfaceC2077S0) {
        T t9 = this.f6860c;
        return new C0853d(this.f6858a, this.f6859b, t9 == null ? null : (AbstractC2146s) interfaceC2077S0.mo3465a().invoke(t9));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C2126l0) {
            C2126l0 c2126l0 = (C2126l0) obj;
            if (c2126l0.f6858a == this.f6858a && c2126l0.f6859b == this.f6859b && C19981l.m26521c(c2126l0.f6860c, this.f6860c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        T t9 = this.f6860c;
        return Float.hashCode(this.f6859b) + C1361g.m2290b(this.f6858a, (t9 != null ? t9.hashCode() : 0) * 31, 31);
    }

    public C2126l0(float f10, float f11, T t9) {
        this.f6858a = f10;
        this.f6859b = f11;
        this.f6860c = t9;
    }

    public /* synthetic */ C2126l0(Object obj, int i10) {
        this(1.0f, 1500.0f, (i10 & 4) != 0 ? null : obj);
    }
}
