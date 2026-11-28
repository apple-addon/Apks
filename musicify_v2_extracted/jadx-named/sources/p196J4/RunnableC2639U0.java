package p196J4;

import android.os.Looper;
import androidx.media3.exoplayer.C9200c;
import p047C3.C0519d0;
import p047C3.C0522f;
import p047C3.RunnableC0518d;
import p108F.C1201b;
import p112F3.C1255m;
import p174I3.C2194N;
import p216K3.C3192q;

/* JADX INFO: renamed from: J4.U0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC2639U0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f8376a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f8377b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f8378c;

    public /* synthetic */ RunnableC2639U0(int i10, int i11, Object obj) {
        this.f8376a = i11;
        this.f8378c = obj;
        this.f8377b = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f8377b;
        Object obj = this.f8378c;
        int i11 = 0;
        switch (this.f8376a) {
            case 0:
                Integer numValueOf = Integer.valueOf(i10);
                C2694e1 c2694e1 = (C2694e1) obj;
                C1201b<Integer> c1201b = c2694e1.f8602k;
                c1201b.remove(numValueOf);
                c2694e1.f8603l.delete(i10);
                C2805w4 c2805w4 = c2694e1.f8605n;
                if (c2805w4 != null && c2805w4.f9207a.mo4665y() < 5 && c1201b.isEmpty()) {
                    c2694e1.f8604m.postDelayed(new RunnableC2664Z0(c2694e1, i11), 500L);
                    break;
                }
                break;
            default:
                C3192q c3192q = (C3192q) obj;
                c3192q.getClass();
                int i12 = C0519d0.f1713a;
                C0522f<Integer> c0522f = C9200c.this.f32155C;
                C2194N c2194n = new C2194N(i10);
                c0522f.getClass();
                C1255m.m2211y(Looper.myLooper() == c0522f.f1736b.getLooper());
                c0522f.f1740f++;
                c0522f.m1013a(new RunnableC0518d(c0522f, i11, c2194n));
                Integer num = c0522f.f1738d;
                c0522f.m1014b(Integer.valueOf(i10));
                break;
        }
    }
}
