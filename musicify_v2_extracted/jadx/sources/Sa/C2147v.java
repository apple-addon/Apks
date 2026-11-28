package Sa;

import com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao_Impl;
import com.apple.android.music.data.emoji.db.entities.EmojiSubGroup;
import com.apple.android.music.model.Song;
import com.apple.android.music.player.C3890e;
import com.apple.android.music.player.RunnableC3888d;
import com.apple.android.music.settings2.model.DownloadedMusicViewModel;
import kotlin.Unit;

/* JADX INFO: renamed from: Sa.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2147v implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19317a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f19318b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f19319c;

    public /* synthetic */ C2147v(Object obj, int i10, Object obj2) {
        this.f19317a = i10;
        this.f19318b = obj;
        this.f19319c = obj2;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        switch (this.f19317a) {
            case 0:
                return DownloadedMusicViewModel.getPreferenceItems$lambda$27$lambda$26$lambda$25((DownloadedMusicViewModel) this.f19318b, (DownloadedMusicViewModel.b) this.f19319c, ((Boolean) obj).booleanValue());
            case 1:
                return Long.valueOf(EmojiSubGroupDao_Impl.insert$lambda$0((EmojiSubGroupDao_Impl) this.f19318b, (EmojiSubGroup) this.f19319c, (p295o5.a) obj));
            default:
                Song enrichedSong = (Song) obj;
                kotlin.jvm.internal.l.g(enrichedSong, "enrichedSong");
                C3890e.f46362d.post(new RunnableC3888d(enrichedSong, (String) this.f19318b, (p509z3.y) this.f19319c, 0));
                return Unit.f62964a;
        }
    }
}
