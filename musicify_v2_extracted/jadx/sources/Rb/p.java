package Rb;

import com.apple.android.music.figarometrics.events.ComponentRenderEvent;
import com.apple.android.music.playback.controller.SimpleMediaPlayerController;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class p implements z3.F.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q f17020a;

    public p(q qVar) {
        this.f17020a = qVar;
    }

    @Override // z3.F.c
    public final void onPlaybackStateChanged(int i10) {
        q qVar = this.f17020a;
        String str = qVar.f17026e;
        if (i10 != 3 || qVar.f17028g) {
            return;
        }
        qVar.f17028g = true;
        SimpleMediaPlayerController simpleMediaPlayerController = qVar.f17022a;
        simpleMediaPlayerController.play();
        if (qVar.f17029h) {
            qVar.f17029h = false;
        } else {
            simpleMediaPlayerController.pause();
        }
        ComponentRenderEvent componentRenderEvent = qVar.f17025d;
        if (componentRenderEvent != null) {
            componentRenderEvent.setComponentEndTime(System.currentTimeMillis());
        }
        p308oi.a<Unit> aVar = qVar.f17027f;
        if (aVar != null) {
            aVar.invoke();
        }
    }

    @Override // z3.F.c
    public final void onPlayerError(p509z3.D error) {
        kotlin.jvm.internal.l.g(error, "error");
        String str = this.f17020a.f17026e;
    }
}
