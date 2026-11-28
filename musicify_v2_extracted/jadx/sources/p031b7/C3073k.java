package p031b7;

import p150gi.c;
import p150gi.e;

/* JADX INFO: renamed from: b7.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.androidauto.LibraryMediaProvider", f = "LibraryMediaProvider.kt", l = {539}, m = "checkLibraryForPlaylists")
public final class C3073k extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f35295a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ B f35296b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f35297c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3073k(B b10, c cVar) {
        super(cVar);
        this.f35296b = b10;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f35295a = obj;
        this.f35297c |= Integer.MIN_VALUE;
        return this.f35296b.b(null, false, this);
    }
}
