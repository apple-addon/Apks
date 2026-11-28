package p032b8;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.apple.android.music.playback.controller.SimpleMediaPlayerController;
import com.google.android.exoplayer2.trackselection.AdaptiveTrackSelection;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f35387a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(c cVar, Looper looper) {
        super(looper);
        this.f35387a = cVar;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message msg) {
        l.g(msg, "msg");
        int i10 = msg.what;
        c cVar = this.f35387a;
        cVar.getClass();
        if (i10 == 0) {
            SimpleMediaPlayerController simpleMediaPlayerController = cVar.f35390b;
            float duration = simpleMediaPlayerController.getDuration();
            c.a aVar = cVar.f35389a;
            if (aVar != null) {
                aVar.a((simpleMediaPlayerController.getCurrentPosition() / duration) * 100.0f);
            }
            if (simpleMediaPlayerController.isPlaying()) {
                sendEmptyMessageDelayed(0, AdaptiveTrackSelection.DEFAULT_MIN_TIME_BETWEEN_BUFFER_REEVALUTATION_MS);
            }
        }
    }
}
