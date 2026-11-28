package J4;

import C3.C0988f;
import C3.RunnableC0986d;
import F.C1094b;
import K3.C1614q;
import android.os.Looper;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class U0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8283a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f8284b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f8285c;

    public /* synthetic */ U0(int i10, int i11, Object obj) {
        this.f8283a = i11;
        this.f8285c = obj;
        this.f8284b = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f8284b;
        Object obj = this.f8285c;
        int i11 = 0;
        switch (this.f8283a) {
            case 0:
                Integer numValueOf = Integer.valueOf(i10);
                C1391e1 c1391e1 = (C1391e1) obj;
                C1094b<Integer> c1094b = c1391e1.f8507k;
                c1094b.remove(numValueOf);
                c1391e1.l.delete(i10);
                w4 w4Var = c1391e1.f8509n;
                if (w4Var != null && w4Var.f9097a.y() < 5 && c1094b.isEmpty()) {
                    c1391e1.f8508m.postDelayed(new Z0(c1391e1, i11), 500L);
                    break;
                }
                break;
            default:
                C1614q c1614q = (C1614q) obj;
                c1614q.getClass();
                int i12 = C3.d0.f1720a;
                C0988f<Integer> c0988f = androidx.media3.exoplayer.c.this.f31686C;
                I3.N n10 = new I3.N(i10);
                c0988f.getClass();
                F3.m.y(Looper.myLooper() == c0988f.f1742b.getLooper());
                c0988f.f1746f++;
                c0988f.a(new RunnableC0986d(c0988f, i11, n10));
                Integer num = c0988f.f1744d;
                c0988f.b(Integer.valueOf(i10));
                break;
        }
    }
}
