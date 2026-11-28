package p421uc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.widget.recentlyplayed.RecentlyPlayedWidgetRepository", f = "RecentlyPlayedWidgetRepository.kt", l = {86, 88}, m = "queryRecentlyPlayed")
public final class I extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f76571a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p421uc.J f76572b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f76573c;

    public I(p421uc.J r1, p150gi.c r2) {
            r0 = this;
            r0.f76572b = r1
            r0.<init>(r2)
            return
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            r1.f76571a = r2
            int r2 = r1.f76573c
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r2 | r0
            r1.f76573c = r2
            uc.J r2 = r1.f76572b
            r0 = 0
            java.io.Serializable r1 = r2.k(r0, r1)
            return r1
    }
}
