package p421uc;

import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.music.widget.recentlyplayed.RecentlyPlayedWidgetRepository", f = "RecentlyPlayedWidgetRepository.kt", l = {86, 88}, m = "queryRecentlyPlayed")
public final class I extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f76571a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ J f76572b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f76573c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I(J j10, c cVar) {
        super(cVar);
        this.f76572b = j10;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f76571a = obj;
        this.f76573c |= Integer.MIN_VALUE;
        return this.f76572b.k(false, this);
    }
}
