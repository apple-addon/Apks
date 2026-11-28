package p196J4;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.video.VideoRendererEventListener;

/* JADX INFO: renamed from: J4.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC2704g implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f8676a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f8677b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f8678c;

    public /* synthetic */ RunnableC2704g(Object obj, int i10, Object obj2) {
        this.f8676a = i10;
        this.f8677b = obj;
        this.f8678c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f8676a) {
            case 0:
                C2572G2 c2572g2 = (C2572G2) this.f8677b;
                if (!c2572g2.m4226p()) {
                    c2572g2.mo4230u((C2767q2.e) this.f8678c);
                    break;
                }
                break;
            default:
                ((VideoRendererEventListener.EventDispatcher) this.f8677b).lambda$inputFormatChanged$2((Format) this.f8678c);
                break;
        }
    }
}
