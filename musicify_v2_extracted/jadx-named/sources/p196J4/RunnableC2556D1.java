package p196J4;

import androidx.media3.exoplayer.C9200c;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import p047C3.C0519d0;
import p047C3.C0550x;
import p112F3.C1255m;
import p216K3.C3192q;
import p217K4.C3217j;
import p533Zf.InterfaceFutureC8297q;

/* JADX INFO: renamed from: J4.D1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC2556D1 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f8122a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f8123b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f8124c;

    public /* synthetic */ RunnableC2556D1(Object obj, int i10, Object obj2) {
        this.f8122a = i10;
        this.f8123b = obj;
        this.f8124c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.f8124c;
        Object obj2 = this.f8123b;
        switch (this.f8122a) {
            case 0:
                C3217j c3217j = (C3217j) obj;
                try {
                    C2799v4 c2799v4 = (C2799v4) ((InterfaceFutureC8297q) obj2).get();
                    C1255m.m2207u(c2799v4, "SessionResult must not be null");
                    c3217j.m5076f(c2799v4.f9189b);
                } catch (InterruptedException | CancellationException | ExecutionException e10) {
                    C0550x.m1063h("Custom action failed", e10);
                    c3217j.m5075e();
                    return;
                }
                break;
            case 1:
                C2672a3 c2672a3 = (C2672a3) obj2;
                c2672a3.f8488l.m5042b(c2672a3.m4259E((C2751n4) obj));
                break;
            default:
                C3192q c3192q = (C3192q) obj2;
                c3192q.getClass();
                int i10 = C0519d0.f1713a;
                C9200c.this.f32213s.mo3883B((Exception) obj);
                break;
        }
    }
}
