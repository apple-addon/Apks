package p293O;

import com.apple.android.music.data.emoji.p584db.dao.EmojiSubGroupDao_Impl;
import com.apple.android.music.data.emoji.p584db.entities.EmojiSubGroup;
import com.apple.android.music.playback.controller.MediaPlayerController;
import com.apple.android.music.playback.queue.PlaybackQueueItemsAdded;
import com.apple.android.music.social.fragments.onboarding.ProfileSetupStepFragment;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p507Y9.C7955f;
import p790o5.InterfaceC21050a;
import p803oi.InterfaceC21233l;
import p921w1.C24249H;
import p921w1.InterfaceC24253L;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: O.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C4245r implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f14398a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f14399b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f14400c;

    public /* synthetic */ C4245r(Object obj, int i10, Object obj2) {
        this.f14398a = i10;
        this.f14399b = obj;
        this.f14400c = obj2;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f14398a) {
            case 0:
                ((C4248s) this.f14399b).f14411a.m411s((C4260w.a) this.f14400c);
                return Unit.f64582a;
            case 1:
                MediaPlayerController.Listener listener = (MediaPlayerController.Listener) obj;
                C19981l.m26525g(listener, "listener");
                listener.onPlaybackQueueItemsAdded((C7955f) this.f14399b, (PlaybackQueueItemsAdded) this.f14400c);
                return Unit.f64582a;
            case 2:
                return EmojiSubGroupDao_Impl.delete$lambda$2((EmojiSubGroupDao_Impl) this.f14399b, (EmojiSubGroup) this.f14400c, (InterfaceC21050a) obj);
            case 3:
                String it = (String) obj;
                C19981l.m26525g(it, "it");
                ((InterfaceC25623t0) this.f14400c).setValue(it);
                ((ProfileSetupStepFragment) this.f14399b).m19151h1().setHasProfileChanged(true);
                return Unit.f64582a;
            default:
                C24249H.m30468h(((String) this.f14399b) + ", " + ((String) this.f14400c), (InterfaceC24253L) obj);
                return Unit.f64582a;
        }
    }
}
