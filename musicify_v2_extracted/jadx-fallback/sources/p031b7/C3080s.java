package p031b7;

/* JADX INFO: renamed from: b7.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.androidauto.LibraryMediaProvider", f = "LibraryMediaProvider.kt", l = {400, 401, 402, 403}, m = "provideChildrenForDownloadsLink")
public final class C3080s extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p031b7.B f35340a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.util.List f35341b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.lang.String f35342c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f35343d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p031b7.B f35344e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f35345f;

    public C3080s(p031b7.B r1, p150gi.c r2) {
            r0 = this;
            r0.f35344e = r1
            r0.<init>(r2)
            return
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r3) {
            r2 = this;
            r2.f35343d = r3
            int r3 = r2.f35345f
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r3 | r0
            r2.f35345f = r3
            r3 = 0
            r0 = 0
            b7.B r1 = r2.f35344e
            java.io.Serializable r2 = r1.j(r3, r0, r3, r2)
            return r2
    }
}
