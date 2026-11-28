package p196J4;

import android.view.KeyEvent;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.MediaSourceEventListener;
import p138G8.C1597r;
import p217K4.C3203B;

/* JADX INFO: renamed from: J4.I2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC2582I2 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f8230a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f8231b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f8232c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f8233d;

    public /* synthetic */ RunnableC2582I2(Object obj, Object obj2, Object obj3, int i10) {
        this.f8230a = i10;
        this.f8231b = obj;
        this.f8232c = obj2;
        this.f8233d = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f8230a) {
            case 0:
                C2572G2.b bVar = (C2572G2.b) this.f8231b;
                C2572G2 c2572g2 = C2572G2.this;
                C2767q2.e eVar = (C2767q2.e) this.f8232c;
                if (c2572g2.m4225o(eVar)) {
                    c2572g2.m4213b((KeyEvent) this.f8233d, false, false);
                } else {
                    C3203B.b bVar2 = eVar.f9065a;
                    bVar2.getClass();
                    C2672a3 c2672a3 = c2572g2.f8175h;
                    c2672a3.getClass();
                    c2672a3.m4260F(1, new C1597r(c2672a3, 4), bVar2, true);
                }
                bVar.f8197a = null;
                break;
            default:
                ((MediaSourceEventListener.EventDispatcher) this.f8231b).lambda$readingStarted$6((MediaSourceEventListener) this.f8232c, (MediaSource.MediaPeriodId) this.f8233d);
                break;
        }
    }
}
