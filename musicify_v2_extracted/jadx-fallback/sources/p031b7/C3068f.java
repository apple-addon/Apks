package p031b7;

/* JADX INFO: renamed from: b7.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.androidauto.HomeMediaProvider", f = "HomeMediaProvider.kt", l = {220}, m = "fetchListenNowModuleTypes")
public final class C3068f extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p031b7.C3071i f35273a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f35274b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p031b7.C3071i f35275c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f35276d;

    public C3068f(p031b7.C3071i r1, p150gi.c r2) {
            r0 = this;
            r0.f35275c = r1
            r0.<init>(r2)
            return
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            r1.f35274b = r2
            int r2 = r1.f35276d
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r2 | r0
            r1.f35276d = r2
            b7.i r2 = r1.f35275c
            java.io.Serializable r1 = r2.d(r1)
            return r1
    }
}
