package Re;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import p038be.C3115d;
import p038be.C3135y;
import p146ge.C4992a;
import p146ge.C4993b;
import p146ge.C4997f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class Q1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17564a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f17565b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f17566c;

    public /* synthetic */ Q1() {
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z10;
        boolean z11;
        switch (this.f17564a) {
            case 0:
                K2 k2S = ((I1) this.f17565b).f18141a.s();
                U3 u3A0 = U3.a0(B2.SGTM_CLIENT);
                k2S.g();
                k2S.n();
                k4 k4VarB = k2S.B(false);
                R2 r10 = new R2();
                r10.f17605a = k2S;
                r10.f17606b = (AtomicReference) this.f17566c;
                r10.f17607c = k4VarB;
                r10.f17608d = u3A0;
                k2S.t(r10);
                break;
            default:
                p146ge.J j10 = (p146ge.J) this.f17565b;
                C4997f c4997f = (C4997f) this.f17566c;
                C3115d c3115d = c4997f.f58787d;
                boolean zD = C4992a.d(c3115d, j10.f58744f0);
                p060ce.W w = j10.f58746h0;
                if (!zD) {
                    j10.f58744f0 = c3115d;
                    w.onApplicationMetadataChanged(c3115d);
                }
                double d10 = c4997f.f58784a;
                boolean z12 = true;
                if (Double.isNaN(d10) || Math.abs(d10 - j10.f58755q0) <= 1.0E-7d) {
                    z10 = false;
                } else {
                    j10.f58755q0 = d10;
                    z10 = true;
                }
                boolean z13 = j10.f58752n0;
                boolean z14 = c4997f.f58785b;
                if (z14 != z13) {
                    j10.f58752n0 = z14;
                    z10 = true;
                }
                Double.isNaN(c4997f.f58790g);
                Object[] objArr = {Boolean.valueOf(z10), Boolean.valueOf(j10.f58754p0)};
                C4993b c4993b = p146ge.J.f58742y0;
                c4993b.a("hasVolumeChanged=%b, mFirstDeviceStatusUpdate=%b", objArr);
                if (w != null && (z10 || j10.f58754p0)) {
                    w.onVolumeChanged();
                }
                int i10 = j10.f58757s0;
                int i11 = c4997f.f58786c;
                if (i11 != i10) {
                    j10.f58757s0 = i11;
                    z11 = true;
                } else {
                    z11 = false;
                }
                c4993b.a("hasActiveInputChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z11), Boolean.valueOf(j10.f58754p0));
                if (w != null && (z11 || j10.f58754p0)) {
                    w.onActiveInputStateChanged(j10.f58757s0);
                }
                int i12 = j10.f58758t0;
                int i13 = c4997f.f58788e;
                if (i13 != i12) {
                    j10.f58758t0 = i13;
                } else {
                    z12 = false;
                }
                c4993b.a("hasStandbyStateChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z12), Boolean.valueOf(j10.f58754p0));
                if (w != null && (z12 || j10.f58754p0)) {
                    w.onStandbyStateChanged(j10.f58758t0);
                }
                C3135y c3135y = j10.f58756r0;
                C3135y c3135y2 = c4997f.f58789f;
                if (!C4992a.d(c3135y, c3135y2)) {
                    j10.f58756r0 = c3135y2;
                }
                j10.f58754p0 = false;
                break;
        }
    }

    public Q1(p146ge.I i10, p146ge.J j10, C4997f c4997f) {
        this.f17565b = j10;
        this.f17566c = c4997f;
        Objects.requireNonNull(i10);
    }
}
