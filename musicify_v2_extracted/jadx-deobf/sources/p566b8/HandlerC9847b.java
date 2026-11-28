package p566b8;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.apple.android.music.playback.controller.SimpleMediaPlayerController;
import com.google.android.exoplayer2.trackselection.AdaptiveTrackSelection;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: b8.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class HandlerC9847b extends Handler {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C9848c f35934a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC9847b(C9848c c9848c, Looper looper) {
        super(looper);
        this.f35934a = c9848c;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message msg) {
        C19981l.m26525g(msg, "msg");
        int i10 = msg.what;
        C9848c c9848c = this.f35934a;
        c9848c.getClass();
        if (i10 == 0) {
            SimpleMediaPlayerController simpleMediaPlayerController = c9848c.f35937b;
            float duration = simpleMediaPlayerController.getDuration();
            C9848c.a aVar = c9848c.f35936a;
            if (aVar != null) {
                aVar.mo14168a((simpleMediaPlayerController.getCurrentPosition() / duration) * 100.0f);
            }
            if (simpleMediaPlayerController.isPlaying()) {
                sendEmptyMessageDelayed(0, AdaptiveTrackSelection.DEFAULT_MIN_TIME_BETWEEN_BUFFER_REEVALUTATION_MS);
            }
        }
    }
}
