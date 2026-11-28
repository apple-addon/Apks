package p253M0;

import com.apple.android.music.playback.controller.MediaPlayerController;
import java.util.Collection;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p507Y9.C7955f;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: M0.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C3583p implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f12057a = 0;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f12058b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f12059c;

    public /* synthetic */ C3583p(int i10, Collection collection) {
        this.f12058b = i10;
        this.f12059c = collection;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f12057a) {
            case 0:
                return Boolean.valueOf(((List) obj).addAll(this.f12058b, (Collection) this.f12059c));
            default:
                MediaPlayerController.Listener listener = (MediaPlayerController.Listener) obj;
                C19981l.m26525g(listener, "listener");
                listener.onPlaybackRepeatModeChanged((C7955f) this.f12059c, this.f12058b);
                return Unit.f64582a;
        }
    }

    public /* synthetic */ C3583p(C7955f c7955f, int i10) {
        this.f12059c = c7955f;
        this.f12058b = i10;
    }
}
