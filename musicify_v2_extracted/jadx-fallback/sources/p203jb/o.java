package p203jb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.storeapi.TokenProvider", f = "TokenProvider.kt", l = {37, 38}, m = "fetchMusicMut")
public final class o extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f61075a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p203jb.s f61076b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f61077c;

    public o(p203jb.s r1, p150gi.c r2) {
            r0 = this;
            r0.f61076b = r1
            r0.<init>(r2)
            return
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            r1.f61075a = r2
            int r2 = r1.f61077c
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r2 | r0
            r1.f61077c = r2
            jb.s r2 = r1.f61076b
            java.lang.Object r1 = r2.a(r1)
            return r1
    }
}
