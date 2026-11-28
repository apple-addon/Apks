package V0;

import G4.C1135c;
import kotlin.Unit;
import p252m1.InterfaceC5436b0;
import p252m1.InterfaceC5440d0;
import p252m1.y0;
import p291o1.G0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h0 extends O0.i.c implements p291o1.B, G0 {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public float f23257L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public float f23258M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public float f23259Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public float f23260T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public float f23261U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public float f23262V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public long f23263W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public f0 f23264X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public boolean f23265Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public long f23266Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public long f23267a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public int f23268b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public int f23269c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public g0 f23270d0;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.l<y0.a, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ y0 f23271a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ h0 f23272b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(y0 y0Var, h0 h0Var) {
            super(1);
            this.f23271a = y0Var;
            this.f23272b = h0Var;
        }

        @Override // p308oi.l
        public final Unit invoke(y0.a aVar) {
            y0.a.p(aVar, this.f23271a, 0, 0, this.f23272b.f23270d0, 4);
            return Unit.f62964a;
        }
    }

    @Override // p291o1.G0
    public final void I0(p447w1.L l) {
        if (this.f23265Y) {
            p447w1.H.o(l, this.f23264X);
        }
    }

    @Override // O0.i.c
    public final boolean g2() {
        return false;
    }

    @Override // p291o1.B
    public final InterfaceC5436b0 o(InterfaceC5440d0 interfaceC5440d0, p252m1.Z z10, long j10) {
        y0 y0VarZ = z10.z(j10);
        return interfaceC5440d0.G0(y0VarZ.f65019a, y0VarZ.f65020b, p042bi.y.f36259a, new a(y0VarZ, this));
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SimpleGraphicsLayerModifier(scaleX=");
        sb2.append(this.f23257L);
        sb2.append(", scaleY=");
        sb2.append(this.f23258M);
        sb2.append(", alpha = ");
        sb2.append(this.f23259Q);
        sb2.append(", translationX=0.0, translationY=0.0, shadowElevation=");
        sb2.append(this.f23260T);
        sb2.append(", rotationX=0.0, rotationY=0.0, rotationZ=");
        sb2.append(this.f23261U);
        sb2.append(", cameraDistance=");
        sb2.append(this.f23262V);
        sb2.append(", transformOrigin=");
        sb2.append((Object) l0.d(this.f23263W));
        sb2.append(", shape=");
        sb2.append(this.f23264X);
        sb2.append(", clip=");
        sb2.append(this.f23265Y);
        sb2.append(", renderEffect=null, ambientShadowColor=");
        C1135c.f(this.f23266Z, ", spotShadowColor=", sb2);
        C1135c.f(this.f23267a0, ", compositingStrategy=", sb2);
        sb2.append((Object) ("CompositingStrategy(value=" + this.f23268b0 + ')'));
        sb2.append(", blendMode=");
        sb2.append((Object) C2551q.b(this.f23269c0));
        sb2.append(", colorFilter=null)");
        return sb2.toString();
    }

    @Override // p291o1.G0
    public final boolean w() {
        return false;
    }
}
