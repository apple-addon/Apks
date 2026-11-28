package V0;

import G4.C1135c;
import kotlin.Metadata;
import p291o1.AbstractC5558d0;
import p291o1.C5571k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LV0/K;", "Lo1/Y;", "LV0/h0;", "ui"}, k = 1, mv = {2, 0, 0}, xi = 48)
final /* data */ class K extends p291o1.Y<h0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f23184a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f23185b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f23186c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f23187d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f23188e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f23189f = 8.0f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f23190g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final f0 f23191h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f23192j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f23193k;
    public final long l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final int f23194x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int f23195y;

    public K(float f10, float f11, float f12, float f13, float f14, long j10, f0 f0Var, boolean z10, long j11, long j12, int i10, int i11) {
        this.f23184a = f10;
        this.f23185b = f11;
        this.f23186c = f12;
        this.f23187d = f13;
        this.f23188e = f14;
        this.f23190g = j10;
        this.f23191h = f0Var;
        this.f23192j = z10;
        this.f23193k = j11;
        this.l = j12;
        this.f23194x = i10;
        this.f23195y = i11;
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
        h0 h0Var = new h0();
        h0Var.f23257L = this.f23184a;
        h0Var.f23258M = this.f23185b;
        h0Var.f23259Q = this.f23186c;
        h0Var.f23260T = this.f23187d;
        h0Var.f23261U = this.f23188e;
        h0Var.f23262V = this.f23189f;
        h0Var.f23263W = this.f23190g;
        h0Var.f23264X = this.f23191h;
        h0Var.f23265Y = this.f23192j;
        h0Var.f23266Z = this.f23193k;
        h0Var.f23267a0 = this.l;
        h0Var.f23268b0 = this.f23194x;
        h0Var.f23269c0 = this.f23195y;
        h0Var.f23270d0 = new g0(h0Var, 0);
        return h0Var;
    }

    @Override // p291o1.Y
    public final void c(O0.i.c cVar) {
        AbstractC5558d0 abstractC5558d0;
        h0 h0Var = (h0) cVar;
        h0Var.f23257L = this.f23184a;
        h0Var.f23258M = this.f23185b;
        h0Var.f23259Q = this.f23186c;
        h0Var.f23260T = this.f23187d;
        h0Var.f23261U = this.f23188e;
        h0Var.f23262V = this.f23189f;
        h0Var.f23263W = this.f23190g;
        h0Var.f23264X = this.f23191h;
        h0Var.f23265Y = this.f23192j;
        h0Var.f23266Z = this.f23193k;
        h0Var.f23267a0 = this.l;
        h0Var.f23268b0 = this.f23194x;
        h0Var.f23269c0 = this.f23195y;
        g0 g0Var = h0Var.f23270d0;
        if (h0Var.f14367a.f14366H && (abstractC5558d0 = C5571k.e(h0Var, 2).f66711U) != null) {
            abstractC5558d0.g2(g0Var, true);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof K)) {
            return false;
        }
        K k10 = (K) obj;
        return Float.compare(this.f23184a, k10.f23184a) == 0 && Float.compare(this.f23185b, k10.f23185b) == 0 && Float.compare(this.f23186c, k10.f23186c) == 0 && Float.compare(0.0f, 0.0f) == 0 && Float.compare(0.0f, 0.0f) == 0 && Float.compare(this.f23187d, k10.f23187d) == 0 && Float.compare(0.0f, 0.0f) == 0 && Float.compare(0.0f, 0.0f) == 0 && Float.compare(this.f23188e, k10.f23188e) == 0 && Float.compare(this.f23189f, k10.f23189f) == 0 && l0.a(this.f23190g, k10.f23190g) && kotlin.jvm.internal.l.c(this.f23191h, k10.f23191h) && this.f23192j == k10.f23192j && C2558y.c(this.f23193k, k10.f23193k) && C2558y.c(this.l, k10.l) && this.f23194x == k10.f23194x && this.f23195y == k10.f23195y;
    }

    public final int hashCode() {
        int iB = F9.g.b(this.f23189f, F9.g.b(this.f23188e, F9.g.b(0.0f, F9.g.b(0.0f, F9.g.b(this.f23187d, F9.g.b(0.0f, F9.g.b(0.0f, F9.g.b(this.f23186c, F9.g.b(this.f23185b, Float.hashCode(this.f23184a) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31);
        int i10 = l0.f23289c;
        int iB2 = F9.j.b((this.f23191h.hashCode() + F9.h.b(iB, 31, this.f23190g)) * 31, 961, this.f23192j);
        int i11 = C2558y.f23312j;
        return I.W.a(this.f23195y, I.W.a(this.f23194x, F9.h.b(F9.h.b(iB2, 31, this.f23193k), 31, this.l), 31), 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("GraphicsLayerElement(scaleX=");
        sb2.append(this.f23184a);
        sb2.append(", scaleY=");
        sb2.append(this.f23185b);
        sb2.append(", alpha=");
        sb2.append(this.f23186c);
        sb2.append(", translationX=0.0, translationY=0.0, shadowElevation=");
        sb2.append(this.f23187d);
        sb2.append(", rotationX=0.0, rotationY=0.0, rotationZ=");
        sb2.append(this.f23188e);
        sb2.append(", cameraDistance=");
        sb2.append(this.f23189f);
        sb2.append(", transformOrigin=");
        sb2.append((Object) l0.d(this.f23190g));
        sb2.append(", shape=");
        sb2.append(this.f23191h);
        sb2.append(", clip=");
        sb2.append(this.f23192j);
        sb2.append(", renderEffect=null, ambientShadowColor=");
        C1135c.f(this.f23193k, ", spotShadowColor=", sb2);
        sb2.append((Object) C2558y.i(this.l));
        sb2.append(", compositingStrategy=");
        sb2.append((Object) ("CompositingStrategy(value=" + this.f23194x + ')'));
        sb2.append(", blendMode=");
        sb2.append((Object) C2551q.b(this.f23195y));
        sb2.append(", colorFilter=null)");
        return sb2.toString();
    }
}
