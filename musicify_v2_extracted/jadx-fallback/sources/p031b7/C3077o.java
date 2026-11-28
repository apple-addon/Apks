package p031b7;

/* JADX INFO: renamed from: b7.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.androidauto.LibraryMediaProvider", f = "LibraryMediaProvider.kt", l = {235}, m = "fetchRecentLibraryItems")
public final class C3077o extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f35315a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p031b7.B f35316b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f35317c;

    public C3077o(p031b7.B r1, p150gi.c r2) {
            r0 = this;
            r0.f35316b = r1
            r0.<init>(r2)
            return
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r3) {
            r2 = this;
            r2.f35315a = r3
            int r3 = r2.f35317c
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r3 | r0
            r2.f35317c = r3
            r3 = 0
            r0 = 0
            b7.B r1 = r2.f35316b
            java.lang.Object r2 = r1.f(r3, r0, r2)
            return r2
    }
}
