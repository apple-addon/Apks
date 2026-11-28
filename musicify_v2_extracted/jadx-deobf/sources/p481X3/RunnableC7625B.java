package p481X3;

import androidx.media3.exoplayer.C9200c;
import androidx.media3.exoplayer.drm.InterfaceC9211j;
import com.google.android.exoplayer2.decoder.DecoderCounters;
import com.google.android.exoplayer2.video.VideoRendererEventListener;
import p047C3.C0519d0;

/* JADX INFO: renamed from: X3.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC7625B implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f25898a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f25899b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f25900c;

    public /* synthetic */ RunnableC7625B(Object obj, int i10, Object obj2) {
        this.f25898a = i10;
        this.f25899b = obj;
        this.f25900c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.f25900c;
        Object obj2 = this.f25899b;
        switch (this.f25898a) {
            case 0:
                C7632I c7632i = (C7632I) obj2;
                c7632i.getClass();
                int i10 = C0519d0.f1713a;
                C9200c.this.f32213s.mo3907q((Exception) obj);
                break;
            case 1:
                InterfaceC9211j.a aVar = (InterfaceC9211j.a) obj2;
                ((InterfaceC9211j) obj).onDrmSessionReleased(aVar.f32417a, aVar.f32418b);
                break;
            default:
                ((VideoRendererEventListener.EventDispatcher) obj2).lambda$disabled$6((DecoderCounters) obj);
                break;
        }
    }
}
