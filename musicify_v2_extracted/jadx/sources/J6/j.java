package J6;

import com.apple.android.music.model.CollectionItemView;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.audio.AudioRendererEventListener;
import java.util.LinkedList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9196a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f9197b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f9198c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f9199d;

    public /* synthetic */ j(Object obj, Object obj2, Object obj3, int i10) {
        this.f9196a = i10;
        this.f9197b = obj;
        this.f9198c = obj2;
        this.f9199d = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f9196a) {
            case 0:
                ((q) this.f9197b).a((LinkedList) this.f9198c, (CollectionItemView) this.f9199d);
                break;
            default:
                ((AudioRendererEventListener.EventDispatcher) this.f9197b).lambda$inputFormatChanged$2(this.f9198c, (Format) this.f9199d);
                break;
        }
    }
}
