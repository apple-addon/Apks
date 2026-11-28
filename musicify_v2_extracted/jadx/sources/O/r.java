package O;

import com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao_Impl;
import com.apple.android.music.data.emoji.db.entities.EmojiSubGroup;
import com.apple.android.music.playback.controller.MediaPlayerController;
import com.apple.android.music.playback.queue.PlaybackQueueItemsAdded;
import com.apple.android.music.social.fragments.onboarding.ProfileSetupStepFragment;
import kotlin.Unit;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class r implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14218a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f14219b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f14220c;

    public /* synthetic */ r(Object obj, int i10, Object obj2) {
        this.f14218a = i10;
        this.f14219b = obj;
        this.f14220c = obj2;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        switch (this.f14218a) {
            case 0:
                ((C1773s) this.f14219b).f14231a.s((C1781w.a) this.f14220c);
                return Unit.f62964a;
            case 1:
                MediaPlayerController.Listener listener = (MediaPlayerController.Listener) obj;
                kotlin.jvm.internal.l.g(listener, "listener");
                listener.onPlaybackQueueItemsAdded((Y9.f) this.f14219b, (PlaybackQueueItemsAdded) this.f14220c);
                return Unit.f62964a;
            case 2:
                return EmojiSubGroupDao_Impl.delete$lambda$2((EmojiSubGroupDao_Impl) this.f14219b, (EmojiSubGroup) this.f14220c, (p295o5.a) obj);
            case 3:
                String it = (String) obj;
                kotlin.jvm.internal.l.g(it, "it");
                ((InterfaceC7000t0) this.f14220c).setValue(it);
                ((ProfileSetupStepFragment) this.f14219b).h1().setHasProfileChanged(true);
                return Unit.f62964a;
            default:
                p447w1.H.h(((String) this.f14219b) + ", " + ((String) this.f14220c), (p447w1.L) obj);
                return Unit.f62964a;
        }
    }
}
