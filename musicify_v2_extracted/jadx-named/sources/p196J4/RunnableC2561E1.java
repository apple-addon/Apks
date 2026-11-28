package p196J4;

import androidx.media3.exoplayer.C9200c;
import p047C3.C0519d0;
import p174I3.C2214e;
import p216K3.C3192q;
import p237L3.C3448g;
import p237L3.C3454m;
import p533Zf.AbstractC8282b;
import p533Zf.C8302v;
import p533Zf.InterfaceFutureC8297q;

/* JADX INFO: renamed from: J4.E1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC2561E1 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f8131a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f8132b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f8133c;

    public /* synthetic */ RunnableC2561E1(Object obj, int i10, Object obj2) {
        this.f8131a = i10;
        this.f8132b = obj;
        this.f8133c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f8131a) {
            case 0:
                C8302v c8302v = (C8302v) this.f8132b;
                InterfaceFutureC8297q interfaceFutureC8297q = (InterfaceFutureC8297q) this.f8133c;
                if (c8302v.f28798a instanceof AbstractC8282b.b) {
                    interfaceFutureC8297q.cancel(false);
                }
                break;
            case 1:
                C3192q c3192q = (C3192q) this.f8132b;
                C2214e c2214e = (C2214e) this.f8133c;
                c3192q.getClass();
                synchronized (c2214e) {
                }
                C9200c.b bVar = c3192q.f10538b;
                int i10 = C0519d0.f1713a;
                C9200c.this.f32213s.mo3908r(c2214e);
                break;
            default:
                ((C3454m) this.f8132b).f11631c.f11607a.f11594b.m5593q(((C3448g) this.f8133c).f11566m);
                break;
        }
    }
}
