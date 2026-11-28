package p202ja;

import p150gi.c;
import p150gi.e;

/* JADX INFO: renamed from: ja.c0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.preferences.LibraryPreferencesManager", f = "LibraryPreferencesManager.kt", l = {912}, m = "getAddToPlaylistsBehavior")
public final class C5108c0 extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Y f60768a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f60769b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Y f60770c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f60771d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5108c0(Y y10, c cVar) {
        super(cVar);
        this.f60770c = y10;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f60769b = obj;
        this.f60771d |= Integer.MIN_VALUE;
        return this.f60770c.d(this);
    }
}
