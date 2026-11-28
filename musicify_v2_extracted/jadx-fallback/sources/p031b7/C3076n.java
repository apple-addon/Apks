package p031b7;

/* JADX INFO: renamed from: b7.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.androidauto.LibraryMediaProvider", f = "LibraryMediaProvider.kt", l = {184}, m = "createLibraryQueueProvider")
public final class C3076n extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.lang.String f35310a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f35311b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f35312c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p031b7.B f35313d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f35314e;

    public C3076n(p031b7.B r1, kotlin.coroutines.Continuation<? super p031b7.C3076n> r2) {
            r0 = this;
            r0.f35313d = r1
            r0.<init>(r2)
            return
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r3) {
            r2 = this;
            r2.f35312c = r3
            int r3 = r2.f35314e
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r3 | r0
            r2.f35314e = r3
            r3 = 0
            b7.B r0 = r2.f35313d
            r1 = 0
            java.io.Serializable r2 = r0.e(r1, r1, r3, r2)
            return r2
    }
}
