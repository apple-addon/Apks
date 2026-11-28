package Tb;

import H1.n;
import I.C1251m;
import I.D;
import I.EnumC1242h0;
import I.O;
import I.V;
import O0.i;
import X0.e;
import X0.j;
import com.apple.android.music.library3.librarypin.o;
import kotlin.Unit;
import p308oi.l;
import p308oi.p;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class c {
    public static final void a(final i iVar, final long j10, final long j11, final j jVar, float f10, int i10, InterfaceC6988n interfaceC6988n, final int i11) {
        final float f11;
        final int i12;
        C6994q c6994qI = interfaceC6988n.i(161820036);
        int i13 = i11 | (c6994qI.O(iVar) ? 4 : 2) | (c6994qI.f(j10) ? 32 : 16) | (c6994qI.f(j11) ? 256 : 128) | (c6994qI.C(jVar) ? 2048 : 1024) | 221184;
        if ((74899 & i13) == 74898 && c6994qI.j()) {
            c6994qI.I();
            f11 = f10;
            i12 = i10;
        } else {
            final O.a aVarA = V.a(V.c("downloadProgressLoop", c6994qI, 0), 0.0f, 360.0f, C1251m.a(C1251m.f(500, 0, D.f6597d, 2), EnumC1242h0.Restart, 4), "downloadRotation", c6994qI, 29112, 0);
            c6994qI.P(243512581);
            boolean zO = ((i13 & 7168) == 2048 || c6994qI.C(jVar)) | ((i13 & 112) == 32) | ((i13 & 896) == 256) | c6994qI.O(aVarA);
            Object objA = c6994qI.A();
            final float f12 = 90.0f;
            if (zO || objA == InterfaceC6988n.a.f86081a) {
                l lVar = new l() { // from class: Tb.a
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // p308oi.l
                    public final Object invoke(Object obj) {
                        e Canvas = (e) obj;
                        kotlin.jvm.internal.l.g(Canvas, "$this$Canvas");
                        j jVar2 = jVar;
                        j jVar3 = new j(0, 0, jVar2.f25383a, 0.0f, 26);
                        float f13 = jVar2.f25383a;
                        float f14 = f13 / 2.0f;
                        float fIntBitsToFloat = Float.intBitsToFloat((int) (Canvas.c() >> 32)) - f13;
                        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (Canvas.c() & 4294967295L)) - f13)) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32);
                        long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(f14)) & 4294967295L) | (Float.floatToRawIntBits(f14) << 32);
                        e.w1(Canvas, j10, 0.0f, 360.0f, false, jFloatToRawIntBits2, jFloatToRawIntBits, 0.0f, jVar3, 0, 832);
                        e.w1(Canvas, j11, ((Number) aVarA.f6645d.getValue()).floatValue() - 90.0f, f12, false, jFloatToRawIntBits2, jFloatToRawIntBits, 0.0f, jVar3, 0, 832);
                        return Unit.f62964a;
                    }
                };
                c6994qI.t(lVar);
                objA = lVar;
            }
            c6994qI.Y(false);
            n.c(iVar, (l) objA, c6994qI, i13 & 14);
            f11 = 90.0f;
            i12 = 500;
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(j10, j11, jVar, f11, i12, i11) { // from class: Tb.b

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ long f21440b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ long f21441c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ j f21442d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ float f21443e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ int f21444f;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(4097);
                    j jVar2 = this.f21442d;
                    float f13 = this.f21443e;
                    int i14 = this.f21444f;
                    c.a(this.f21439a, this.f21440b, this.f21441c, jVar2, f13, i14, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
