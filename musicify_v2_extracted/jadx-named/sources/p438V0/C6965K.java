package p438V0;

import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p118F9.C1361g;
import p118F9.C1362h;
import p118F9.C1364j;
import p134G4.C1521c;
import p170I.C2084W;
import p294O0.InterfaceC4280i;
import p786o1.AbstractC20986Y;
import p786o1.AbstractC20995d0;
import p786o1.C21008k;

/* JADX INFO: renamed from: V0.K */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m26487d2 = {"LV0/K;", "Lo1/Y;", "LV0/h0;", "ui"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
final /* data */ class C6965K extends AbstractC20986Y<C6995h0> {

    /* JADX INFO: renamed from: a */
    public final float f23483a;

    /* JADX INFO: renamed from: b */
    public final float f23484b;

    /* JADX INFO: renamed from: c */
    public final float f23485c;

    /* JADX INFO: renamed from: d */
    public final float f23486d;

    /* JADX INFO: renamed from: e */
    public final float f23487e;

    /* JADX INFO: renamed from: f */
    public final float f23488f = 8.0f;

    /* JADX INFO: renamed from: g */
    public final long f23489g;

    /* JADX INFO: renamed from: h */
    public final InterfaceC6991f0 f23490h;

    /* JADX INFO: renamed from: j */
    public final boolean f23491j;

    /* JADX INFO: renamed from: k */
    public final long f23492k;

    /* JADX INFO: renamed from: l */
    public final long f23493l;

    /* JADX INFO: renamed from: x */
    public final int f23494x;

    /* JADX INFO: renamed from: y */
    public final int f23495y;

    public C6965K(float f10, float f11, float f12, float f13, float f14, long j10, InterfaceC6991f0 interfaceC6991f0, boolean z10, long j11, long j12, int i10, int i11) {
        this.f23483a = f10;
        this.f23484b = f11;
        this.f23485c = f12;
        this.f23486d = f13;
        this.f23487e = f14;
        this.f23489g = j10;
        this.f23490h = interfaceC6991f0;
        this.f23491j = z10;
        this.f23492k = j11;
        this.f23493l = j12;
        this.f23494x = i10;
        this.f23495y = i11;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: a */
    public final InterfaceC4280i.c mo3013a() {
        C6995h0 c6995h0 = new C6995h0();
        c6995h0.f23558L = this.f23483a;
        c6995h0.f23559M = this.f23484b;
        c6995h0.f23560Q = this.f23485c;
        c6995h0.f23561T = this.f23486d;
        c6995h0.f23562U = this.f23487e;
        c6995h0.f23563V = this.f23488f;
        c6995h0.f23564W = this.f23489g;
        c6995h0.f23565X = this.f23490h;
        c6995h0.f23566Y = this.f23491j;
        c6995h0.f23567Z = this.f23492k;
        c6995h0.f23568a0 = this.f23493l;
        c6995h0.f23569b0 = this.f23494x;
        c6995h0.f23570c0 = this.f23495y;
        c6995h0.f23571d0 = new C6993g0(c6995h0, 0);
        return c6995h0;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: c */
    public final void mo3014c(InterfaceC4280i.c cVar) {
        AbstractC20995d0 abstractC20995d0;
        C6995h0 c6995h0 = (C6995h0) cVar;
        c6995h0.f23558L = this.f23483a;
        c6995h0.f23559M = this.f23484b;
        c6995h0.f23560Q = this.f23485c;
        c6995h0.f23561T = this.f23486d;
        c6995h0.f23562U = this.f23487e;
        c6995h0.f23563V = this.f23488f;
        c6995h0.f23564W = this.f23489g;
        c6995h0.f23565X = this.f23490h;
        c6995h0.f23566Y = this.f23491j;
        c6995h0.f23567Z = this.f23492k;
        c6995h0.f23568a0 = this.f23493l;
        c6995h0.f23569b0 = this.f23494x;
        c6995h0.f23570c0 = this.f23495y;
        C6993g0 c6993g0 = c6995h0.f23571d0;
        if (c6995h0.f14549a.f14548H && (abstractC20995d0 = C21008k.m27768e(c6995h0, 2).f68385U) != null) {
            abstractC20995d0.m27738g2(c6993g0, true);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6965K)) {
            return false;
        }
        C6965K c6965k = (C6965K) obj;
        return Float.compare(this.f23483a, c6965k.f23483a) == 0 && Float.compare(this.f23484b, c6965k.f23484b) == 0 && Float.compare(this.f23485c, c6965k.f23485c) == 0 && Float.compare(0.0f, 0.0f) == 0 && Float.compare(0.0f, 0.0f) == 0 && Float.compare(this.f23486d, c6965k.f23486d) == 0 && Float.compare(0.0f, 0.0f) == 0 && Float.compare(0.0f, 0.0f) == 0 && Float.compare(this.f23487e, c6965k.f23487e) == 0 && Float.compare(this.f23488f, c6965k.f23488f) == 0 && C7003l0.m9445a(this.f23489g, c6965k.f23489g) && C19981l.m26521c(this.f23490h, c6965k.f23490h) && this.f23491j == c6965k.f23491j && C7017y.m9470c(this.f23492k, c6965k.f23492k) && C7017y.m9470c(this.f23493l, c6965k.f23493l) && this.f23494x == c6965k.f23494x && this.f23495y == c6965k.f23495y;
    }

    public final int hashCode() {
        int iM2290b = C1361g.m2290b(this.f23488f, C1361g.m2290b(this.f23487e, C1361g.m2290b(0.0f, C1361g.m2290b(0.0f, C1361g.m2290b(this.f23486d, C1361g.m2290b(0.0f, C1361g.m2290b(0.0f, C1361g.m2290b(this.f23485c, C1361g.m2290b(this.f23484b, Float.hashCode(this.f23483a) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31);
        int i10 = C7003l0.f23590c;
        int iM2296b = C1364j.m2296b((this.f23490h.hashCode() + C1362h.m2292b(iM2290b, 31, this.f23489g)) * 31, 961, this.f23491j);
        int i11 = C7017y.f23613j;
        return C2084W.m3470a(this.f23495y, C2084W.m3470a(this.f23494x, C1362h.m2292b(C1362h.m2292b(iM2296b, 31, this.f23492k), 31, this.f23493l), 31), 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("GraphicsLayerElement(scaleX=");
        sb2.append(this.f23483a);
        sb2.append(", scaleY=");
        sb2.append(this.f23484b);
        sb2.append(", alpha=");
        sb2.append(this.f23485c);
        sb2.append(", translationX=0.0, translationY=0.0, shadowElevation=");
        sb2.append(this.f23486d);
        sb2.append(", rotationX=0.0, rotationY=0.0, rotationZ=");
        sb2.append(this.f23487e);
        sb2.append(", cameraDistance=");
        sb2.append(this.f23488f);
        sb2.append(", transformOrigin=");
        sb2.append((Object) C7003l0.m9448d(this.f23489g));
        sb2.append(", shape=");
        sb2.append(this.f23490h);
        sb2.append(", clip=");
        sb2.append(this.f23491j);
        sb2.append(", renderEffect=null, ambientShadowColor=");
        C1521c.m2626f(this.f23492k, ", spotShadowColor=", sb2);
        sb2.append((Object) C7017y.m9476i(this.f23493l));
        sb2.append(", compositingStrategy=");
        sb2.append((Object) ("CompositingStrategy(value=" + this.f23494x + ')'));
        sb2.append(", blendMode=");
        sb2.append((Object) C7009q.m9457b(this.f23495y));
        sb2.append(", colorFilter=null)");
        return sb2.toString();
    }
}
