package p031b7;

import p150gi.c;
import p150gi.e;

/* JADX INFO: renamed from: b7.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.androidauto.LibraryMediaProvider", f = "LibraryMediaProvider.kt", l = {545}, m = "checkLibraryForSongs")
public final class C3074l extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f35298a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ B f35299b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f35300c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3074l(B b10, c cVar) {
        super(cVar);
        this.f35299b = b10;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f35298a = obj;
        this.f35300c |= Integer.MIN_VALUE;
        return this.f35299b.c(null, false, this);
    }
}
