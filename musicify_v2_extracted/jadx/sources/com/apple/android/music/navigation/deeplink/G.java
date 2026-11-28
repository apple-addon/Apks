package com.apple.android.music.navigation.deeplink;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.navigation.deeplink.SongAlbumResolver", f = "SongAlbumResolver.kt", l = {45}, m = "resolveParentAlbum")
public final class G extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f45580a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ E f45581b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f45582c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G(E e10, p150gi.c cVar) {
        super(cVar);
        this.f45581b = e10;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f45580a = obj;
        this.f45582c |= Integer.MIN_VALUE;
        return this.f45581b.a(null, null, this);
    }
}
