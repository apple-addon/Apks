package p202ja;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.preferences.EncryptedTokenStore", f = "EncryptedTokenStore.kt", l = {216, 236}, m = "writeSuspending")
public final class P extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f60543a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p202ja.T f60544b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f60545c;

    public P(p202ja.T r1, p150gi.c r2) {
            r0 = this;
            r0.f60544b = r1
            r0.<init>(r2)
            return
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            r1.f60543a = r2
            int r2 = r1.f60545c
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r2 | r0
            r1.f60545c = r2
            ja.T r2 = p202ja.T.f60556a
            ja.T r2 = r1.f60544b
            r0 = 0
            java.lang.Object r1 = r2.g(r0, r0, r1)
            return r1
    }
}
