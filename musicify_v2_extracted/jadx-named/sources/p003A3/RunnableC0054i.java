package p003A3;

import android.content.Context;
import android.media.AudioManager;
import android.view.View;
import com.apple.android.music.playback.queue.MediaQueueItemsFactory;
import com.apple.android.music.player.mediarouter.cast.CastRemoteClient;
import com.google.android.exoplayer2.util.MimeTypes;
import p047C3.C0538n;
import p631f2.C18381x;

/* JADX INFO: renamed from: A3.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0054i implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f154a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f155b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f156c;

    public /* synthetic */ RunnableC0054i(Object obj, int i10, Object obj2) {
        this.f154a = i10;
        this.f155b = obj;
        this.f156c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f154a) {
            case 0:
                C0055j.f157a = (AudioManager) ((Context) this.f155b).getSystemService(MimeTypes.BASE_TYPE_AUDIO);
                ((C0538n) this.f156c).m1038d();
                break;
            case 1:
                ((CastRemoteClient) this.f155b).lambda$addMediaQueueItems$4((MediaQueueItemsFactory.MediaQueueItems) this.f156c);
                break;
            default:
                C18381x c18381x = (C18381x) this.f155b;
                int i10 = c18381x.f59360p;
                View[] viewArr = (View[]) this.f156c;
                if (i10 != -1) {
                    for (View view : viewArr) {
                        view.setTag(c18381x.f59360p, Long.valueOf(System.nanoTime()));
                    }
                }
                if (c18381x.f59361q != -1) {
                    for (View view2 : viewArr) {
                        view2.setTag(c18381x.f59361q, null);
                    }
                }
                break;
        }
    }
}
