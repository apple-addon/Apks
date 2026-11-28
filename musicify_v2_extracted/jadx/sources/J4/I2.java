package J4;

import android.view.KeyEvent;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.MediaSourceEventListener;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class I2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8137a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8138b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f8139c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f8140d;

    public /* synthetic */ I2(Object obj, Object obj2, Object obj3, int i10) {
        this.f8137a = i10;
        this.f8138b = obj;
        this.f8139c = obj2;
        this.f8140d = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f8137a) {
            case 0:
                G2.b bVar = (G2.b) this.f8138b;
                G2 g10 = G2.this;
                C1452q2.e eVar = (C1452q2.e) this.f8139c;
                if (g10.o(eVar)) {
                    g10.b((KeyEvent) this.f8140d, false, false);
                } else {
                    K4.B.b bVar2 = eVar.f8957a;
                    bVar2.getClass();
                    C1373a3 c1373a3 = g10.f8084h;
                    c1373a3.getClass();
                    c1373a3.F(1, new G8.r(c1373a3, 4), bVar2, true);
                }
                bVar.f8104a = null;
                break;
            default:
                ((MediaSourceEventListener.EventDispatcher) this.f8138b).lambda$readingStarted$6((MediaSourceEventListener) this.f8139c, (MediaSource.MediaPeriodId) this.f8140d);
                break;
        }
    }
}
