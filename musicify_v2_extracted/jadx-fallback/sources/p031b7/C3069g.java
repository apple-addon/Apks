package p031b7;

/* JADX INFO: renamed from: b7.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.androidauto.HomeMediaProvider", f = "HomeMediaProvider.kt", l = {287}, m = "getRecommendations")
public final class C3069g extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f35277a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p031b7.C3071i f35278b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f35279c;

    public C3069g(p031b7.C3071i r1, p150gi.c r2) {
            r0 = this;
            r0.f35278b = r1
            r0.<init>(r2)
            return
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            r1.f35277a = r2
            int r2 = r1.f35279c
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r2 | r0
            r1.f35279c = r2
            b7.i r2 = r1.f35278b
            r0 = 0
            java.io.Serializable r1 = r2.e(r0, r0, r1)
            return r1
    }
}
