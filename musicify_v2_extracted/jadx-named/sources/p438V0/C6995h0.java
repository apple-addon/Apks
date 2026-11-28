package p438V0;

import bi.C10086y;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import p134G4.C1521c;
import p294O0.InterfaceC4280i;
import p757m1.AbstractC20556y0;
import p757m1.InterfaceC20506Z;
import p757m1.InterfaceC20510b0;
import p757m1.InterfaceC20514d0;
import p786o1.InterfaceC20950B;
import p786o1.InterfaceC20961G0;
import p803oi.InterfaceC21233l;
import p921w1.C24249H;
import p921w1.InterfaceC24253L;

/* JADX INFO: renamed from: V0.h0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6995h0 extends InterfaceC4280i.c implements InterfaceC20950B, InterfaceC20961G0 {

    /* JADX INFO: renamed from: L */
    public float f23558L;

    /* JADX INFO: renamed from: M */
    public float f23559M;

    /* JADX INFO: renamed from: Q */
    public float f23560Q;

    /* JADX INFO: renamed from: T */
    public float f23561T;

    /* JADX INFO: renamed from: U */
    public float f23562U;

    /* JADX INFO: renamed from: V */
    public float f23563V;

    /* JADX INFO: renamed from: W */
    public long f23564W;

    /* JADX INFO: renamed from: X */
    public InterfaceC6991f0 f23565X;

    /* JADX INFO: renamed from: Y */
    public boolean f23566Y;

    /* JADX INFO: renamed from: Z */
    public long f23567Z;

    /* JADX INFO: renamed from: a0 */
    public long f23568a0;

    /* JADX INFO: renamed from: b0 */
    public int f23569b0;

    /* JADX INFO: renamed from: c0 */
    public int f23570c0;

    /* JADX INFO: renamed from: d0 */
    public C6993g0 f23571d0;

    /* JADX INFO: renamed from: V0.h0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC19983n implements InterfaceC21233l<AbstractC20556y0.a, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ AbstractC20556y0 f23572a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C6995h0 f23573b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC20556y0 abstractC20556y0, C6995h0 c6995h0) {
            super(1);
            this.f23572a = abstractC20556y0;
            this.f23573b = c6995h0;
        }

        @Override // p803oi.InterfaceC21233l
        public final Unit invoke(AbstractC20556y0.a aVar) {
            AbstractC20556y0.a.m27092p(aVar, this.f23572a, 0, 0, this.f23573b.f23571d0, 4);
            return Unit.f64582a;
        }
    }

    @Override // p786o1.InterfaceC20961G0
    /* JADX INFO: renamed from: I0 */
    public final void mo4787I0(InterfaceC24253L interfaceC24253L) {
        if (this.f23566Y) {
            C24249H.m30475o(interfaceC24253L, this.f23565X);
        }
    }

    @Override // p294O0.InterfaceC4280i.c
    /* JADX INFO: renamed from: g2 */
    public final boolean mo4788g2() {
        return false;
    }

    @Override // p786o1.InterfaceC20950B
    /* JADX INFO: renamed from: o */
    public final InterfaceC20510b0 mo2988o(InterfaceC20514d0 interfaceC20514d0, InterfaceC20506Z interfaceC20506Z, long j10) {
        AbstractC20556y0 abstractC20556y0Mo27057z = interfaceC20506Z.mo27057z(j10);
        return interfaceC20514d0.mo9770G0(abstractC20556y0Mo27057z.f66670a, abstractC20556y0Mo27057z.f66671b, C10086y.f36820a, new a(abstractC20556y0Mo27057z, this));
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SimpleGraphicsLayerModifier(scaleX=");
        sb2.append(this.f23558L);
        sb2.append(", scaleY=");
        sb2.append(this.f23559M);
        sb2.append(", alpha = ");
        sb2.append(this.f23560Q);
        sb2.append(", translationX=0.0, translationY=0.0, shadowElevation=");
        sb2.append(this.f23561T);
        sb2.append(", rotationX=0.0, rotationY=0.0, rotationZ=");
        sb2.append(this.f23562U);
        sb2.append(", cameraDistance=");
        sb2.append(this.f23563V);
        sb2.append(", transformOrigin=");
        sb2.append((Object) C7003l0.m9448d(this.f23564W));
        sb2.append(", shape=");
        sb2.append(this.f23565X);
        sb2.append(", clip=");
        sb2.append(this.f23566Y);
        sb2.append(", renderEffect=null, ambientShadowColor=");
        C1521c.m2626f(this.f23567Z, ", spotShadowColor=", sb2);
        C1521c.m2626f(this.f23568a0, ", compositingStrategy=", sb2);
        sb2.append((Object) ("CompositingStrategy(value=" + this.f23569b0 + ')'));
        sb2.append(", blendMode=");
        sb2.append((Object) C7009q.m9457b(this.f23570c0));
        sb2.append(", colorFilter=null)");
        return sb2.toString();
    }

    @Override // p786o1.InterfaceC20961G0
    /* JADX INFO: renamed from: w */
    public final boolean mo4789w() {
        return false;
    }
}
