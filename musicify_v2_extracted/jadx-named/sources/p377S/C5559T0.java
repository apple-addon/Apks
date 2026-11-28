package p377S;

import p118F9.C1361g;
import p195J3.C2519q;
import p295O1.C4292f;
import p295O1.EnumC4300n;
import p397T.C6218a;

/* JADX INFO: renamed from: S.T0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5559T0 implements InterfaceC5555R0 {

    /* JADX INFO: renamed from: b */
    public final float f18911b;

    /* JADX INFO: renamed from: c */
    public final float f18912c;

    /* JADX INFO: renamed from: d */
    public final float f18913d;

    /* JADX INFO: renamed from: e */
    public final float f18914e;

    public C5559T0(float f10, float f11, float f12, float f13) {
        this.f18911b = f10;
        this.f18912c = f11;
        this.f18913d = f12;
        this.f18914e = f13;
        if (!((f10 >= 0.0f) & (f11 >= 0.0f) & (f12 >= 0.0f)) || !(f13 >= 0.0f)) {
            C6218a.m8500a("Padding must be non-negative");
        }
    }

    @Override // p377S.InterfaceC5555R0
    /* JADX INFO: renamed from: a */
    public final float mo8153a() {
        return this.f18914e;
    }

    @Override // p377S.InterfaceC5555R0
    /* JADX INFO: renamed from: b */
    public final float mo8154b(EnumC4300n enumC4300n) {
        return enumC4300n == EnumC4300n.Ltr ? this.f18913d : this.f18911b;
    }

    @Override // p377S.InterfaceC5555R0
    /* JADX INFO: renamed from: c */
    public final float mo8155c(EnumC4300n enumC4300n) {
        return enumC4300n == EnumC4300n.Ltr ? this.f18911b : this.f18913d;
    }

    @Override // p377S.InterfaceC5555R0
    /* JADX INFO: renamed from: d */
    public final float mo8156d() {
        return this.f18912c;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C5559T0)) {
            return false;
        }
        C5559T0 c5559t0 = (C5559T0) obj;
        return C4292f.m6472e(this.f18911b, c5559t0.f18911b) && C4292f.m6472e(this.f18912c, c5559t0.f18912c) && C4292f.m6472e(this.f18913d, c5559t0.f18913d) && C4292f.m6472e(this.f18914e, c5559t0.f18914e);
    }

    public final int hashCode() {
        return Float.hashCode(this.f18914e) + C1361g.m2290b(this.f18913d, C1361g.m2290b(this.f18912c, Float.hashCode(this.f18911b) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("PaddingValues(start=");
        C2519q.m4022e(this.f18911b, ", top=", sb2);
        C2519q.m4022e(this.f18912c, ", end=", sb2);
        C2519q.m4022e(this.f18913d, ", bottom=", sb2);
        sb2.append((Object) C4292f.m6473g(this.f18914e));
        sb2.append(')');
        return sb2.toString();
    }
}
