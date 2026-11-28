package p299O5;

import android.content.SharedPreferences;
import be.BinderC9968P;
import be.C10015y;
import be.C9969Q;
import be.C9984d;
import ge.C18731a;
import ge.C18732b;
import ge.C18736f;
import p195J3.C2505j;
import p258M5.AbstractC3639r;
import p371Re.BinderC5218V0;
import p371Re.C5155I1;
import p371Re.C5166K2;
import p371Re.C5198R0;
import p371Re.C5307k4;
import p371Re.C5381x0;
import p371Re.C5385y;
import p371Re.C5387y1;
import p371Re.RunnableC5176M2;
import p371Re.RunnableC5180N1;
import p424U5.C6665z;
import p582ce.C10306W;
import p750le.C20366h;

/* JADX INFO: renamed from: O5.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC4394a implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f14937a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f14938b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f14939c;

    public /* synthetic */ RunnableC4394a() {
        this.f14937a = 1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z10;
        boolean z11;
        boolean z12 = true;
        char c10 = 1;
        switch (this.f14937a) {
            case 0:
                AbstractC3639r abstractC3639rM5643a = AbstractC3639r.m5643a();
                int i10 = C4395b.f14940e;
                C6665z c6665z = (C6665z) this.f14938b;
                abstractC3639rM5643a.getClass();
                ((C4395b) this.f14939c).f14941a.mo5981b(c6665z);
                break;
            case 1:
                BinderC5218V0 binderC5218V0 = (BinderC5218V0) this.f14938b;
                binderC5218V0.f17883f.m7696i0();
                binderC5218V0.f17883f.m7688c0((C5307k4) this.f14939c);
                break;
            case 2:
                C5155I1 c5155i1 = (C5155I1) this.f14939c;
                C5381x0 c5381x0M7964d = c5155i1.m7964d();
                c5381x0M7964d.mo7517g();
                c5381x0M7964d.mo7517g();
                C5385y c5385yM7995b = C5385y.m7995b(c5381x0M7964d.m7989q().getString("dma_consent_settings", null));
                C5385y c5385y = (C5385y) this.f14938b;
                int i11 = c5385yM7995b.f18454a;
                int i12 = c5385y.f18454a;
                if (!C5387y1.m8007h(i12, i11)) {
                    c5155i1.mo7589j().f18230x.m7867a(Integer.valueOf(i12), "Lower precedence consent source ignored, proposed source");
                } else {
                    SharedPreferences.Editor editorEdit = c5381x0M7964d.m7989q().edit();
                    editorEdit.putString("dma_consent_settings", c5385y.f18455b);
                    editorEdit.apply();
                    c5155i1.mo7589j().f18220H.m7867a(c5385y, "Setting DMA consent(FE)");
                    C5198R0 c5198r0 = c5155i1.f18376a;
                    C5166K2 c5166k2M3998d = C2505j.m3998d(c5198r0);
                    if (!c5166k2M3998d.m7499y() || c5166k2M3998d.m7965e().m7920n0() >= 241200) {
                        C5166K2 c5166k2M3998d2 = C2505j.m3998d(c5198r0);
                        RunnableC5176M2 runnableC5176M2 = new RunnableC5176M2();
                        runnableC5176M2.f17704a = c5166k2M3998d2;
                        c5166k2M3998d2.m7494t(runnableC5176M2);
                    } else {
                        C5166K2 c5166k2M3998d3 = C2505j.m3998d(c5198r0);
                        if (c5166k2M3998d3.m7498x()) {
                            c5166k2M3998d3.m7494t(new RunnableC5180N1(c5166k2M3998d3, c10 == true ? 1 : 0, c5166k2M3998d3.m7489B(false)));
                        }
                    }
                }
                break;
            case 3:
                C9969Q c9969q = ((BinderC9968P) this.f14938b).f36484f;
                c9969q.getClass();
                C18736f c18736f = (C18736f) this.f14939c;
                C9984d c9984d = c18736f.f60345d;
                boolean zM24853d = C18731a.m24853d(c9984d, c9969q.f36503u);
                C10306W c10306w = c9969q.f36491E;
                if (!zM24853d) {
                    c9969q.f36503u = c9984d;
                    c10306w.onApplicationMetadataChanged(c9984d);
                }
                double d10 = c18736f.f60342a;
                if (Double.isNaN(d10) || Math.abs(d10 - c9969q.f36505w) <= 1.0E-7d) {
                    z10 = false;
                } else {
                    c9969q.f36505w = d10;
                    z10 = true;
                }
                boolean z13 = c9969q.f36506x;
                boolean z14 = c18736f.f60343b;
                if (z14 != z13) {
                    c9969q.f36506x = z14;
                    z10 = true;
                }
                Object[] objArr = {Boolean.valueOf(z10), Boolean.valueOf(c9969q.f36496n)};
                C18732b c18732b = C9969Q.f36485H;
                c18732b.m24856a("hasVolumeChanged=%b, mFirstDeviceStatusUpdate=%b", objArr);
                if (c10306w != null && (z10 || c9969q.f36496n)) {
                    c10306w.onVolumeChanged();
                }
                Double.isNaN(c18736f.f60348g);
                int i13 = c9969q.f36507y;
                int i14 = c18736f.f60344c;
                if (i14 != i13) {
                    c9969q.f36507y = i14;
                    z11 = true;
                } else {
                    z11 = false;
                }
                c18732b.m24856a("hasActiveInputChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z11), Boolean.valueOf(c9969q.f36496n));
                if (c10306w != null && (z11 || c9969q.f36496n)) {
                    c10306w.onActiveInputStateChanged(c9969q.f36507y);
                }
                int i15 = c9969q.f36508z;
                int i16 = c18736f.f60346e;
                if (i16 != i15) {
                    c9969q.f36508z = i16;
                } else {
                    z12 = false;
                }
                c18732b.m24856a("hasStandbyStateChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z12), Boolean.valueOf(c9969q.f36496n));
                if (c10306w != null && (z12 || c9969q.f36496n)) {
                    c10306w.onStandbyStateChanged(c9969q.f36508z);
                }
                C10015y c10015y = c9969q.f36487A;
                C10015y c10015y2 = c18736f.f60347f;
                if (!C18731a.m24853d(c10015y, c10015y2)) {
                    c9969q.f36487A = c10015y2;
                }
                c9969q.f36496n = false;
                break;
            default:
                C20366h c20366h = (C20366h) this.f14938b;
                C20366h.b bVar = (C20366h.b) this.f14939c;
                Object obj = c20366h.f66068b;
                if (obj != null) {
                    bVar.mo5451a(obj);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ RunnableC4394a(int i10, Object obj, Object obj2, boolean z10) {
        this.f14937a = i10;
        this.f14938b = obj;
        this.f14939c = obj2;
    }

    public /* synthetic */ RunnableC4394a(Object obj, int i10, Object obj2) {
        this.f14937a = i10;
        this.f14939c = obj;
        this.f14938b = obj2;
    }
}
