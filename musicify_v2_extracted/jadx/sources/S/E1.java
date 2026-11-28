package S;

import android.os.Bundle;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.player.fragment.PlayerSongViewFragment;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class E1 implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18566a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f18567b;

    public /* synthetic */ E1(Object obj, int i10) {
        this.f18566a = i10;
        this.f18567b = obj;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        Attributes attributes;
        Attributes attributes2;
        Object obj3 = this.f18567b;
        switch (this.f18566a) {
            case 0:
                return new O1.j((((long) 0) << 32) | (((long) ((O0.c.InterfaceC0144c) obj3).a(0, (int) (((O1.l) obj).f14406a & 4294967295L))) & 4294967295L));
            default:
                String key = (String) obj;
                Bundle listenerBundle = (Bundle) obj2;
                String str = PlayerSongViewFragment.f46687t0;
                kotlin.jvm.internal.l.g(key, "key");
                kotlin.jvm.internal.l.g(listenerBundle, "listenerBundle");
                String string = listenerBundle.getString("reaction_fragment_latest");
                PlayerSongViewFragment playerSongViewFragment = (PlayerSongViewFragment) obj3;
                MediaEntity latestReaction = playerSongViewFragment.R1().getLatestReaction();
                if (latestReaction != null && (attributes2 = latestReaction.getAttributes()) != null) {
                    attributes2.getReaction();
                }
                MediaEntity latestReaction2 = playerSongViewFragment.R1().getLatestReaction();
                if (!kotlin.jvm.internal.l.c((latestReaction2 == null || (attributes = latestReaction2.getAttributes()) == null) ? null : attributes.getReaction(), string)) {
                    playerSongViewFragment.R1().updateReaction(string);
                }
                return Unit.f62964a;
        }
    }
}
