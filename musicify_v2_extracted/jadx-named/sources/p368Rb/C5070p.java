package p368Rb;

import com.apple.android.music.figarometrics.events.ComponentRenderEvent;
import com.apple.android.music.playback.controller.SimpleMediaPlayerController;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21222a;
import p987z3.C25703D;
import p987z3.InterfaceC25705F;

/* JADX INFO: renamed from: Rb.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5070p implements InterfaceC25705F.c {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C5071q f17237a;

    public C5070p(C5071q c5071q) {
        this.f17237a = c5071q;
    }

    @Override // p987z3.InterfaceC25705F.c
    public final void onPlaybackStateChanged(int i10) {
        C5071q c5071q = this.f17237a;
        String str = c5071q.f17243e;
        if (i10 != 3 || c5071q.f17245g) {
            return;
        }
        c5071q.f17245g = true;
        SimpleMediaPlayerController simpleMediaPlayerController = c5071q.f17239a;
        simpleMediaPlayerController.play();
        if (c5071q.f17246h) {
            c5071q.f17246h = false;
        } else {
            simpleMediaPlayerController.pause();
        }
        ComponentRenderEvent componentRenderEvent = c5071q.f17242d;
        if (componentRenderEvent != null) {
            componentRenderEvent.setComponentEndTime(System.currentTimeMillis());
        }
        InterfaceC21222a<Unit> interfaceC21222a = c5071q.f17244f;
        if (interfaceC21222a != null) {
            interfaceC21222a.invoke();
        }
    }

    @Override // p987z3.InterfaceC25705F.c
    public final void onPlayerError(C25703D error) {
        C19981l.m26525g(error, "error");
        String str = this.f17237a.f17243e;
    }
}
