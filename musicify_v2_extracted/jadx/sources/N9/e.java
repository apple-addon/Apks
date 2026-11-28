package N9;

import androidx.fragment.app.ActivityC2871t;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.navigation.deeplink.handlers.LyricsShareDeepLinkHandler", f = "LyricsShareDeepLinkHandler.kt", l = {BR.hideTitle, BR.highlighted}, m = "queueSongPaused")
public final class e extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public CollectionItemView f13332a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ActivityC2871t f13333b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f13334c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f13335d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h f13336e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f13337f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(h hVar, p150gi.c cVar) {
        super(cVar);
        this.f13336e = hVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f13335d = obj;
        this.f13337f |= Integer.MIN_VALUE;
        return h.a(this.f13336e, null, 0, null, this);
    }
}
