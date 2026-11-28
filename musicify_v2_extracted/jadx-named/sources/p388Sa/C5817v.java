package p388Sa;

import com.apple.android.music.data.emoji.p584db.dao.EmojiSubGroupDao_Impl;
import com.apple.android.music.data.emoji.p584db.entities.EmojiSubGroup;
import com.apple.android.music.model.Song;
import com.apple.android.music.player.C13653e;
import com.apple.android.music.player.RunnableC13650d;
import com.apple.android.music.settings2.model.DownloadedMusicViewModel;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p790o5.InterfaceC21050a;
import p803oi.InterfaceC21233l;
import p987z3.C25746y;

/* JADX INFO: renamed from: Sa.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C5817v implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f19564a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f19565b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f19566c;

    public /* synthetic */ C5817v(Object obj, int i10, Object obj2) {
        this.f19564a = i10;
        this.f19565b = obj;
        this.f19566c = obj2;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f19564a) {
            case 0:
                return DownloadedMusicViewModel.getPreferenceItems$lambda$27$lambda$26$lambda$25((DownloadedMusicViewModel) this.f19565b, (DownloadedMusicViewModel.C15034b) this.f19566c, ((Boolean) obj).booleanValue());
            case 1:
                return Long.valueOf(EmojiSubGroupDao_Impl.insert$lambda$0((EmojiSubGroupDao_Impl) this.f19565b, (EmojiSubGroup) this.f19566c, (InterfaceC21050a) obj));
            default:
                Song enrichedSong = (Song) obj;
                C19981l.m26525g(enrichedSong, "enrichedSong");
                C13653e.f47633d.post(new RunnableC13650d(enrichedSong, (String) this.f19565b, (C25746y) this.f19566c, 0));
                return Unit.f64582a;
        }
    }
}
