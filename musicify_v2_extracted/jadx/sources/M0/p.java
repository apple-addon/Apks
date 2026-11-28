package M0;

import com.apple.android.music.playback.controller.MediaPlayerController;
import java.util.Collection;
import java.util.List;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class p implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11917a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f11918b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f11919c;

    public /* synthetic */ p(int i10, Collection collection) {
        this.f11918b = i10;
        this.f11919c = collection;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        switch (this.f11917a) {
            case 0:
                return Boolean.valueOf(((List) obj).addAll(this.f11918b, (Collection) this.f11919c));
            default:
                MediaPlayerController.Listener listener = (MediaPlayerController.Listener) obj;
                kotlin.jvm.internal.l.g(listener, "listener");
                listener.onPlaybackRepeatModeChanged((Y9.f) this.f11919c, this.f11918b);
                return Unit.f62964a;
        }
    }

    public /* synthetic */ p(Y9.f fVar, int i10) {
        this.f11919c = fVar;
        this.f11918b = i10;
    }
}
