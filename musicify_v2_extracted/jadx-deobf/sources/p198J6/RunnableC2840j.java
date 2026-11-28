package p198J6;

import com.apple.android.music.model.CollectionItemView;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.audio.AudioRendererEventListener;
import java.util.LinkedList;

/* JADX INFO: renamed from: J6.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC2840j implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f9307a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f9308b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f9309c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f9310d;

    public /* synthetic */ RunnableC2840j(Object obj, Object obj2, Object obj3, int i10) {
        this.f9307a = i10;
        this.f9308b = obj;
        this.f9309c = obj2;
        this.f9310d = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f9307a) {
            case 0:
                ((C2847q) this.f9308b).m4693a((LinkedList) this.f9309c, (CollectionItemView) this.f9310d);
                break;
            default:
                ((AudioRendererEventListener.EventDispatcher) this.f9308b).lambda$inputFormatChanged$2(this.f9309c, (Format) this.f9310d);
                break;
        }
    }
}
