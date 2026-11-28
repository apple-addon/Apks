package p377S;

import android.os.Bundle;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.player.fragment.PlayerSongViewFragment;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p294O0.InterfaceC4274c;
import p295O1.C4296j;
import p295O1.C4298l;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: S.E1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C5526E1 implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18807a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f18808b;

    public /* synthetic */ C5526E1(Object obj, int i10) {
        this.f18807a = i10;
        this.f18808b = obj;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        Attributes attributes;
        Attributes attributes2;
        Object obj3 = this.f18808b;
        switch (this.f18807a) {
            case 0:
                return new C4296j((((long) 0) << 32) | (((long) ((InterfaceC4274c.c) obj3).mo6430a(0, (int) (((C4298l) obj).f14589a & 4294967295L))) & 4294967295L));
            default:
                String key = (String) obj;
                Bundle listenerBundle = (Bundle) obj2;
                String str = PlayerSongViewFragment.f47959t0;
                C19981l.m26525g(key, "key");
                C19981l.m26525g(listenerBundle, "listenerBundle");
                String string = listenerBundle.getString("reaction_fragment_latest");
                PlayerSongViewFragment playerSongViewFragment = (PlayerSongViewFragment) obj3;
                MediaEntity latestReaction = playerSongViewFragment.m17415R1().getLatestReaction();
                if (latestReaction != null && (attributes2 = latestReaction.getAttributes()) != null) {
                    attributes2.getReaction();
                }
                MediaEntity latestReaction2 = playerSongViewFragment.m17415R1().getLatestReaction();
                if (!C19981l.m26521c((latestReaction2 == null || (attributes = latestReaction2.getAttributes()) == null) ? null : attributes.getReaction(), string)) {
                    playerSongViewFragment.m17415R1().updateReaction(string);
                }
                return Unit.f64582a;
        }
    }
}
