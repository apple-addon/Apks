package J4;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.video.VideoRendererEventListener;

/* JADX INFO: renamed from: J4.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC1399g implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8578a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8579b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f8580c;

    public /* synthetic */ RunnableC1399g(Object obj, int i10, Object obj2) {
        this.f8578a = i10;
        this.f8579b = obj;
        this.f8580c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f8578a) {
            case 0:
                G2 g10 = (G2) this.f8579b;
                if (!g10.p()) {
                    g10.u((C1452q2.e) this.f8580c);
                    break;
                }
                break;
            default:
                ((VideoRendererEventListener.EventDispatcher) this.f8579b).lambda$inputFormatChanged$2((Format) this.f8580c);
                break;
        }
    }
}
