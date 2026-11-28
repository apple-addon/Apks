package p202ja;

import com.apple.android.music.playback.BR;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.preferences.RestrictionsPreferencesManager", f = "RestrictionsPreferencesManager.kt", l = {BR.skipTopPadding}, m = "getMoviesRating")
public final class J0 extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f60494a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ L0 f60495b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f60496c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J0(L0 l10, c cVar) {
        super(cVar);
        this.f60495b = l10;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f60494a = obj;
        this.f60496c |= Integer.MIN_VALUE;
        return this.f60495b.b(this);
    }
}
