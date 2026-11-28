package p377S;

import p118F9.C1361g;
import p195J3.C2519q;
import p295O1.C4292f;
import p295O1.EnumC4300n;
import p295O1.InterfaceC4289c;

/* JADX INFO: renamed from: S.K */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5541K implements InterfaceC5631t1 {

    /* JADX INFO: renamed from: a */
    public final float f18841a;

    /* JADX INFO: renamed from: b */
    public final float f18842b;

    /* JADX INFO: renamed from: c */
    public final float f18843c;

    /* JADX INFO: renamed from: d */
    public final float f18844d;

    public C5541K(float f10, float f11, float f12, float f13) {
        this.f18841a = f10;
        this.f18842b = f11;
        this.f18843c = f12;
        this.f18844d = f13;
    }

    @Override // p377S.InterfaceC5631t1
    /* JADX INFO: renamed from: a */
    public final int mo8132a(InterfaceC4289c interfaceC4289c) {
        return interfaceC4289c.mo6324x0(this.f18844d);
    }

    @Override // p377S.InterfaceC5631t1
    /* JADX INFO: renamed from: b */
    public final int mo8133b(InterfaceC4289c interfaceC4289c, EnumC4300n enumC4300n) {
        return interfaceC4289c.mo6324x0(this.f18843c);
    }

    @Override // p377S.InterfaceC5631t1
    /* JADX INFO: renamed from: c */
    public final int mo8134c(InterfaceC4289c interfaceC4289c, EnumC4300n enumC4300n) {
        return interfaceC4289c.mo6324x0(this.f18841a);
    }

    @Override // p377S.InterfaceC5631t1
    /* JADX INFO: renamed from: d */
    public final int mo8135d(InterfaceC4289c interfaceC4289c) {
        return interfaceC4289c.mo6324x0(this.f18842b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5541K)) {
            return false;
        }
        C5541K c5541k = (C5541K) obj;
        return C4292f.m6472e(this.f18841a, c5541k.f18841a) && C4292f.m6472e(this.f18842b, c5541k.f18842b) && C4292f.m6472e(this.f18843c, c5541k.f18843c) && C4292f.m6472e(this.f18844d, c5541k.f18844d);
    }

    public final int hashCode() {
        return Float.hashCode(this.f18844d) + C1361g.m2290b(this.f18843c, C1361g.m2290b(this.f18842b, Float.hashCode(this.f18841a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Insets(left=");
        C2519q.m4022e(this.f18841a, ", top=", sb2);
        C2519q.m4022e(this.f18842b, ", right=", sb2);
        C2519q.m4022e(this.f18843c, ", bottom=", sb2);
        sb2.append((Object) C4292f.m6473g(this.f18844d));
        sb2.append(')');
        return sb2.toString();
    }
}
