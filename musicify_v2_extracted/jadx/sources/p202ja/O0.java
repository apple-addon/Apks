package p202ja;

import com.apple.android.music.playback.BR;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.preferences.SearchPreferencesManager", f = "SearchPreferencesManager.kt", l = {BR.isAddMusicMode}, m = "getRecentSearchesMediaEntity")
public final class O0 extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f60540a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ M0 f60541b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f60542c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O0(M0 m10, c cVar) {
        super(cVar);
        this.f60541b = m10;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f60540a = obj;
        this.f60542c |= Integer.MIN_VALUE;
        return M0.a(this.f60541b, this);
    }
}
