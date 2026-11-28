package p421uc;

/* JADX INFO: renamed from: uc.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.widget.recentlyplayed.RecentlyPlayedWidget", f = "RecentlyPlayedWidget.kt", l = {48, 73}, m = "provideGlance")
public final class C6294b extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public android.content.Context f76586a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f76587b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p421uc.C6297e f76588c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f76589d;

    public C6294b(p421uc.C6297e r1, p150gi.c r2) {
            r0 = this;
            r0.f76588c = r1
            r0.<init>(r2)
            return
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            r1.f76587b = r2
            int r2 = r1.f76589d
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r2 | r0
            r1.f76589d = r2
            uc.e r2 = r1.f76588c
            r0 = 0
            fi.a r1 = r2.e(r0, r0, r1)
            return r1
    }
}
