package com.apple.android.music.navigation.deeplink;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.navigation.deeplink.SongAlbumResolver", f = "SongAlbumResolver.kt", l = {45}, m = "resolveParentAlbum")
public final class G extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f45580a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.navigation.deeplink.E f45581b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f45582c;

    public G(com.apple.android.music.navigation.deeplink.E r1, p150gi.c r2) {
            r0 = this;
            r0.f45581b = r1
            r0.<init>(r2)
            return
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            r1.f45580a = r2
            int r2 = r1.f45582c
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r2 | r0
            r1.f45582c = r2
            com.apple.android.music.navigation.deeplink.E r2 = r1.f45581b
            r0 = 0
            java.lang.Object r1 = r2.a(r0, r0, r1)
            return r1
    }
}
