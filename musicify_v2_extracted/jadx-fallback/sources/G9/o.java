package G9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.medialibrary.playlistedit.anthem.AnthemSessionRepository", f = "AnthemSessionRepository.kt", l = {151}, m = "fetchAnthemSong")
public final class o extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public G9.s f5205a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f5206b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ G9.s f5207c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f5208d;

    public o(G9.s r1, p150gi.c r2) {
            r0 = this;
            r0.f5207c = r1
            r0.<init>(r2)
            return
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            r1.f5206b = r2
            int r2 = r1.f5208d
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r2 | r0
            r1.f5208d = r2
            G9.s r2 = r1.f5207c
            r0 = 0
            java.io.Serializable r1 = r2.a(r0, r1)
            return r1
    }
}
