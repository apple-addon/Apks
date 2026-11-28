package p031b7;

/* JADX INFO: renamed from: b7.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.androidauto.LibraryMediaProvider", f = "LibraryMediaProvider.kt", l = {539}, m = "checkLibraryForPlaylists")
public final class C3073k extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f35295a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p031b7.B f35296b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f35297c;

    public C3073k(p031b7.B r1, p150gi.c r2) {
            r0 = this;
            r0.f35296b = r1
            r0.<init>(r2)
            return
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r3) {
            r2 = this;
            r2.f35295a = r3
            int r3 = r2.f35297c
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r3 | r0
            r2.f35297c = r3
            r3 = 0
            r0 = 0
            b7.B r1 = r2.f35296b
            java.lang.Object r2 = r1.b(r3, r0, r2)
            return r2
    }
}
