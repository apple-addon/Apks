package p409Tb;

import com.apple.android.music.library3.librarypin.C13017o;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p152H1.C1878n;
import p170I.C2047D;
import p170I.C2069O;
import p170I.C2082V;
import p170I.C2128m;
import p170I.EnumC2114h0;
import p294O0.InterfaceC4280i;
import p478X0.C7573j;
import p478X0.InterfaceC7568e;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Tb.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C6439c {
    /* JADX INFO: renamed from: a */
    public static final void m8684a(final InterfaceC4280i interfaceC4280i, final long j10, final long j11, final C7573j c7573j, float f10, int i10, InterfaceC25604n interfaceC25604n, final int i11) {
        final float f11;
        final int i12;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(161820036);
        int i13 = i11 | (c25613qMo31819i.mo31809O(interfaceC4280i) ? 4 : 2) | (c25613qMo31819i.mo31816f(j10) ? 32 : 16) | (c25613qMo31819i.mo31816f(j11) ? 256 : 128) | (c25613qMo31819i.mo31797C(c7573j) ? 2048 : 1024) | 221184;
        if ((74899 & i13) == 74898 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            f11 = f10;
            i12 = i10;
        } else {
            final C2069O.a aVarM3467a = C2082V.m3467a(C2082V.m3469c("downloadProgressLoop", c25613qMo31819i, 0), 0.0f, 360.0f, C2128m.m3504a(C2128m.m3509f(500, 0, C2047D.f6662d, 2), EnumC2114h0.Restart, 4), "downloadRotation", c25613qMo31819i, 29112, 0);
            c25613qMo31819i.mo31810P(243512581);
            boolean zMo31809O = ((i13 & 7168) == 2048 || c25613qMo31819i.mo31797C(c7573j)) | ((i13 & 112) == 32) | ((i13 & 896) == 256) | c25613qMo31819i.mo31809O(aVarM3467a);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            final float f12 = 90.0f;
            if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                InterfaceC21233l interfaceC21233l = new InterfaceC21233l() { // from class: Tb.a
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj) {
                        InterfaceC7568e Canvas = (InterfaceC7568e) obj;
                        C19981l.m26525g(Canvas, "$this$Canvas");
                        C7573j c7573j2 = c7573j;
                        C7573j c7573j3 = new C7573j(0, 0, c7573j2.f25726a, 0.0f, 26);
                        float f13 = c7573j2.f25726a;
                        float f14 = f13 / 2.0f;
                        float fIntBitsToFloat = Float.intBitsToFloat((int) (Canvas.mo10050c() >> 32)) - f13;
                        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (Canvas.mo10050c() & 4294967295L)) - f13)) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32);
                        long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(f14)) & 4294967295L) | (Float.floatToRawIntBits(f14) << 32);
                        InterfaceC7568e.m10049w1(Canvas, j10, 0.0f, 360.0f, false, jFloatToRawIntBits2, jFloatToRawIntBits, 0.0f, c7573j3, 0, 832);
                        InterfaceC7568e.m10049w1(Canvas, j11, ((Number) aVarM3467a.f6710d.getValue()).floatValue() - 90.0f, f12, false, jFloatToRawIntBits2, jFloatToRawIntBits, 0.0f, c7573j3, 0, 832);
                        return Unit.f64582a;
                    }
                };
                c25613qMo31819i.mo31830t(interfaceC21233l);
                objMo31795A = interfaceC21233l;
            }
            c25613qMo31819i.m31917Y(false);
            C1878n.m3120c(interfaceC4280i, (InterfaceC21233l) objMo31795A, c25613qMo31819i, i13 & 14);
            f11 = 90.0f;
            i12 = 500;
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(j10, j11, c7573j, f11, i12, i11) { // from class: Tb.b

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ long f21706b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ long f21707c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ C7573j f21708d;

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ float f21709e;

                /* JADX INFO: renamed from: f */
                public final /* synthetic */ int f21710f;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(4097);
                    C7573j c7573j2 = this.f21708d;
                    float f13 = this.f21709e;
                    int i14 = this.f21710f;
                    C6439c.m8684a(this.f21705a, this.f21706b, this.f21707c, c7573j2, f13, i14, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
