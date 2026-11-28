package O5;

import J3.C1344j;
import M5.r;
import Re.C2001x0;
import Re.C2005y;
import Re.C2007y1;
import Re.I1;
import Re.K2;
import Re.M2;
import Re.N1;
import Re.R0;
import Re.V0;
import Re.k4;
import U5.z;
import android.content.SharedPreferences;
import p038be.C3115d;
import p038be.C3135y;
import p038be.P;
import p038be.Q;
import p060ce.W;
import p146ge.C4992a;
import p146ge.C4993b;
import p146ge.C4997f;
import p245le.C5403h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14749a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f14750b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f14751c;

    public /* synthetic */ a() {
        this.f14749a = 1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z10;
        boolean z11;
        boolean z12 = true;
        char c10 = 1;
        switch (this.f14749a) {
            case 0:
                r rVarA = r.a();
                int i10 = b.f14752e;
                z zVar = (z) this.f14750b;
                rVarA.getClass();
                ((b) this.f14751c).f14753a.b(zVar);
                break;
            case 1:
                V0 v9 = (V0) this.f14750b;
                v9.f17654f.i0();
                v9.f17654f.c0((k4) this.f14751c);
                break;
            case 2:
                I1 i11 = (I1) this.f14751c;
                C2001x0 c2001x0D = i11.d();
                c2001x0D.g();
                c2001x0D.g();
                C2005y c2005yB = C2005y.b(c2001x0D.q().getString("dma_consent_settings", null));
                C2005y c2005y = (C2005y) this.f14750b;
                int i12 = c2005yB.f18218a;
                int i13 = c2005y.f18218a;
                if (!C2007y1.h(i13, i12)) {
                    i11.j().f17996x.a(Integer.valueOf(i13), "Lower precedence consent source ignored, proposed source");
                } else {
                    SharedPreferences.Editor editorEdit = c2001x0D.q().edit();
                    editorEdit.putString("dma_consent_settings", c2005y.f18219b);
                    editorEdit.apply();
                    i11.j().f17987H.a(c2005y, "Setting DMA consent(FE)");
                    R0 r10 = i11.f18141a;
                    K2 k2D = C1344j.d(r10);
                    if (!k2D.y() || k2D.e().n0() >= 241200) {
                        K2 k2D2 = C1344j.d(r10);
                        M2 m10 = new M2();
                        m10.f17479a = k2D2;
                        k2D2.t(m10);
                    } else {
                        K2 k2D3 = C1344j.d(r10);
                        if (k2D3.x()) {
                            k2D3.t(new N1(k2D3, c10 == true ? 1 : 0, k2D3.B(false)));
                        }
                    }
                }
                break;
            case 3:
                Q q2 = ((P) this.f14750b).f35929f;
                q2.getClass();
                C4997f c4997f = (C4997f) this.f14751c;
                C3115d c3115d = c4997f.f58787d;
                boolean zD = C4992a.d(c3115d, q2.f35947u);
                W w = q2.f35936E;
                if (!zD) {
                    q2.f35947u = c3115d;
                    w.onApplicationMetadataChanged(c3115d);
                }
                double d10 = c4997f.f58784a;
                if (Double.isNaN(d10) || Math.abs(d10 - q2.w) <= 1.0E-7d) {
                    z10 = false;
                } else {
                    q2.w = d10;
                    z10 = true;
                }
                boolean z13 = q2.f35949x;
                boolean z14 = c4997f.f58785b;
                if (z14 != z13) {
                    q2.f35949x = z14;
                    z10 = true;
                }
                Object[] objArr = {Boolean.valueOf(z10), Boolean.valueOf(q2.f35940n)};
                C4993b c4993b = Q.f35930H;
                c4993b.a("hasVolumeChanged=%b, mFirstDeviceStatusUpdate=%b", objArr);
                if (w != null && (z10 || q2.f35940n)) {
                    w.onVolumeChanged();
                }
                Double.isNaN(c4997f.f58790g);
                int i14 = q2.f35950y;
                int i15 = c4997f.f58786c;
                if (i15 != i14) {
                    q2.f35950y = i15;
                    z11 = true;
                } else {
                    z11 = false;
                }
                c4993b.a("hasActiveInputChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z11), Boolean.valueOf(q2.f35940n));
                if (w != null && (z11 || q2.f35940n)) {
                    w.onActiveInputStateChanged(q2.f35950y);
                }
                int i16 = q2.f35951z;
                int i17 = c4997f.f58788e;
                if (i17 != i16) {
                    q2.f35951z = i17;
                } else {
                    z12 = false;
                }
                c4993b.a("hasStandbyStateChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z12), Boolean.valueOf(q2.f35940n));
                if (w != null && (z12 || q2.f35940n)) {
                    w.onStandbyStateChanged(q2.f35951z);
                }
                C3135y c3135y = q2.f35932A;
                C3135y c3135y2 = c4997f.f58789f;
                if (!C4992a.d(c3135y, c3135y2)) {
                    q2.f35932A = c3135y2;
                }
                q2.f35940n = false;
                break;
            default:
                C5403h c5403h = (C5403h) this.f14750b;
                C5403h.b bVar = (C5403h.b) this.f14751c;
                Object obj = c5403h.f64424b;
                if (obj != null) {
                    bVar.a(obj);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ a(int i10, Object obj, Object obj2, boolean z10) {
        this.f14749a = i10;
        this.f14750b = obj;
        this.f14751c = obj2;
    }

    public /* synthetic */ a(Object obj, int i10, Object obj2) {
        this.f14749a = i10;
        this.f14751c = obj;
        this.f14750b = obj2;
    }
}
