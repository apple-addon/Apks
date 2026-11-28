package p371Re;

import be.C10015y;
import be.C9984d;
import ge.BinderC18728I;
import ge.C18729J;
import ge.C18731a;
import ge.C18732b;
import ge.C18736f;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import p582ce.C10306W;

/* JADX INFO: renamed from: Re.Q1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class RunnableC5195Q1 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f17792a = 0;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f17793b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f17794c;

    public /* synthetic */ RunnableC5195Q1() {
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z10;
        boolean z11;
        switch (this.f17792a) {
            case 0:
                C5166K2 c5166k2M7598s = ((C5155I1) this.f17793b).f18376a.m7598s();
                C5216U3 c5216u3M7630a0 = C5216U3.m7630a0(EnumC5121B2.SGTM_CLIENT);
                c5166k2M7598s.mo7517g();
                c5166k2M7598s.m7749n();
                C5307k4 c5307k4M7489B = c5166k2M7598s.m7489B(false);
                RunnableC5200R2 runnableC5200R2 = new RunnableC5200R2();
                runnableC5200R2.f17834a = c5166k2M7598s;
                runnableC5200R2.f17835b = (AtomicReference) this.f17794c;
                runnableC5200R2.f17836c = c5307k4M7489B;
                runnableC5200R2.f17837d = c5216u3M7630a0;
                c5166k2M7598s.m7494t(runnableC5200R2);
                break;
            default:
                C18729J c18729j = (C18729J) this.f17793b;
                C18736f c18736f = (C18736f) this.f17794c;
                C9984d c9984d = c18736f.f60345d;
                boolean zM24853d = C18731a.m24853d(c9984d, c18729j.f60302f0);
                C10306W c10306w = c18729j.f60304h0;
                if (!zM24853d) {
                    c18729j.f60302f0 = c9984d;
                    c10306w.onApplicationMetadataChanged(c9984d);
                }
                double d10 = c18736f.f60342a;
                boolean z12 = true;
                if (Double.isNaN(d10) || Math.abs(d10 - c18729j.f60313q0) <= 1.0E-7d) {
                    z10 = false;
                } else {
                    c18729j.f60313q0 = d10;
                    z10 = true;
                }
                boolean z13 = c18729j.f60310n0;
                boolean z14 = c18736f.f60343b;
                if (z14 != z13) {
                    c18729j.f60310n0 = z14;
                    z10 = true;
                }
                Double.isNaN(c18736f.f60348g);
                Object[] objArr = {Boolean.valueOf(z10), Boolean.valueOf(c18729j.f60312p0)};
                C18732b c18732b = C18729J.f60300y0;
                c18732b.m24856a("hasVolumeChanged=%b, mFirstDeviceStatusUpdate=%b", objArr);
                if (c10306w != null && (z10 || c18729j.f60312p0)) {
                    c10306w.onVolumeChanged();
                }
                int i10 = c18729j.f60315s0;
                int i11 = c18736f.f60344c;
                if (i11 != i10) {
                    c18729j.f60315s0 = i11;
                    z11 = true;
                } else {
                    z11 = false;
                }
                c18732b.m24856a("hasActiveInputChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z11), Boolean.valueOf(c18729j.f60312p0));
                if (c10306w != null && (z11 || c18729j.f60312p0)) {
                    c10306w.onActiveInputStateChanged(c18729j.f60315s0);
                }
                int i12 = c18729j.f60316t0;
                int i13 = c18736f.f60346e;
                if (i13 != i12) {
                    c18729j.f60316t0 = i13;
                } else {
                    z12 = false;
                }
                c18732b.m24856a("hasStandbyStateChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z12), Boolean.valueOf(c18729j.f60312p0));
                if (c10306w != null && (z12 || c18729j.f60312p0)) {
                    c10306w.onStandbyStateChanged(c18729j.f60316t0);
                }
                C10015y c10015y = c18729j.f60314r0;
                C10015y c10015y2 = c18736f.f60347f;
                if (!C18731a.m24853d(c10015y, c10015y2)) {
                    c18729j.f60314r0 = c10015y2;
                }
                c18729j.f60312p0 = false;
                break;
        }
    }

    public RunnableC5195Q1(BinderC18728I binderC18728I, C18729J c18729j, C18736f c18736f) {
        this.f17793b = c18729j;
        this.f17794c = c18736f;
        Objects.requireNonNull(binderC18728I);
    }
}
