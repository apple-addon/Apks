package p031b7;

/* JADX INFO: renamed from: b7.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.androidauto.LibraryMediaProvider", f = "LibraryMediaProvider.kt", l = {252, 251}, m = "provideChildrenForArtist")
public final class C3079q extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.util.List f35327a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p031b7.B f35328b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f35329c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p031b7.B f35330d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f35331e;

    public C3079q(p031b7.B r1, p150gi.c r2) {
            r0 = this;
            r0.f35330d = r1
            r0.<init>(r2)
            return
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            r1.f35329c = r2
            int r2 = r1.f35331e
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r2 | r0
            r1.f35331e = r2
            b7.B r2 = r1.f35330d
            r0 = 0
            java.io.Serializable r1 = r2.h(r0, r0, r1)
            return r1
    }
}
