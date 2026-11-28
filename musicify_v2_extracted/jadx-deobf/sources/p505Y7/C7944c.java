package p505Y7;

import com.apple.android.music.figarometrics.events.ComponentRenderEvent;
import com.apple.android.music.playback.controller.SimpleMediaPlayerController;
import com.apple.android.music.player.fragment.PlayerSongViewFragment;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21222a;
import p987z3.C25703D;
import p987z3.InterfaceC25705F;

/* JADX INFO: renamed from: Y7.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C7944c implements InterfaceC25705F.c {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ TextureViewSurfaceTextureListenerC7945d f27154a;

    public C7944c(TextureViewSurfaceTextureListenerC7945d textureViewSurfaceTextureListenerC7945d) {
        this.f27154a = textureViewSurfaceTextureListenerC7945d;
    }

    @Override // p987z3.InterfaceC25705F.c
    public final void onPlaybackStateChanged(int i10) {
        TextureViewSurfaceTextureListenerC7945d textureViewSurfaceTextureListenerC7945d = this.f27154a;
        String str = textureViewSurfaceTextureListenerC7945d.f27159d;
        if (i10 != 3 || textureViewSurfaceTextureListenerC7945d.f27162g) {
            return;
        }
        textureViewSurfaceTextureListenerC7945d.f27162g = true;
        SimpleMediaPlayerController simpleMediaPlayerController = textureViewSurfaceTextureListenerC7945d.f27164j;
        simpleMediaPlayerController.play();
        if (textureViewSurfaceTextureListenerC7945d.f27163h) {
            textureViewSurfaceTextureListenerC7945d.f27163h = false;
        } else {
            simpleMediaPlayerController.pause();
        }
        ComponentRenderEvent componentRenderEvent = textureViewSurfaceTextureListenerC7945d.f27158c;
        if (componentRenderEvent != null) {
            componentRenderEvent.setComponentEndTime(System.currentTimeMillis());
        }
        InterfaceC21222a<Unit> interfaceC21222a = textureViewSurfaceTextureListenerC7945d.f27160e;
        if (interfaceC21222a != null) {
            interfaceC21222a.invoke();
        }
    }

    @Override // p987z3.InterfaceC25705F.c
    public final void onPlayerError(C25703D error) {
        C19981l.m26525g(error, "error");
        TextureViewSurfaceTextureListenerC7945d textureViewSurfaceTextureListenerC7945d = this.f27154a;
        String str = textureViewSurfaceTextureListenerC7945d.f27159d;
        if (textureViewSurfaceTextureListenerC7945d.f27161f != null) {
            String str2 = PlayerSongViewFragment.f47959t0;
            Unit unit = Unit.f64582a;
        }
    }
}
