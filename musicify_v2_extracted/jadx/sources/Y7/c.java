package Y7;

import com.apple.android.music.figarometrics.events.ComponentRenderEvent;
import com.apple.android.music.playback.controller.SimpleMediaPlayerController;
import com.apple.android.music.player.fragment.PlayerSongViewFragment;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p509z3.D;
import p509z3.F;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class c implements F.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f26790a;

    public c(d dVar) {
        this.f26790a = dVar;
    }

    @Override // z3.F.c
    public final void onPlaybackStateChanged(int i10) {
        d dVar = this.f26790a;
        String str = dVar.f26795d;
        if (i10 != 3 || dVar.f26798g) {
            return;
        }
        dVar.f26798g = true;
        SimpleMediaPlayerController simpleMediaPlayerController = dVar.f26800j;
        simpleMediaPlayerController.play();
        if (dVar.f26799h) {
            dVar.f26799h = false;
        } else {
            simpleMediaPlayerController.pause();
        }
        ComponentRenderEvent componentRenderEvent = dVar.f26794c;
        if (componentRenderEvent != null) {
            componentRenderEvent.setComponentEndTime(System.currentTimeMillis());
        }
        p308oi.a<Unit> aVar = dVar.f26796e;
        if (aVar != null) {
            aVar.invoke();
        }
    }

    @Override // z3.F.c
    public final void onPlayerError(D error) {
        l.g(error, "error");
        d dVar = this.f26790a;
        String str = dVar.f26795d;
        if (dVar.f26797f != null) {
            String str2 = PlayerSongViewFragment.f46687t0;
            Unit unit = Unit.f62964a;
        }
    }
}
