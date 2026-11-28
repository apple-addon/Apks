package p031b7;

import com.apple.android.music.playback.BR;
import p150gi.c;
import p150gi.e;

/* JADX INFO: renamed from: b7.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.androidauto.LibraryMediaProvider", f = "LibraryMediaProvider.kt", l = {BR.isLaunchAsLibraryItem}, m = "fetchRecentLibraryItems")
public final class C3077o extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f35315a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ B f35316b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f35317c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3077o(B b10, c cVar) {
        super(cVar);
        this.f35316b = b10;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f35315a = obj;
        this.f35317c |= Integer.MIN_VALUE;
        return this.f35316b.f(null, 0, this);
    }
}
