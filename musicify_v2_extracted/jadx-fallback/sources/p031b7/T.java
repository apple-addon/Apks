package p031b7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.androidauto.RadioMediaProvider", f = "RadioMediaProvider.kt", l = {411}, m = "parseStationsForBroadcasters")
public final class T extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.util.ArrayList f35203a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f35204b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p031b7.Y f35205c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f35206d;

    public T(p031b7.Y r1, p150gi.c r2) {
            r0 = this;
            r0.f35205c = r1
            r0.<init>(r2)
            return
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            r1.f35204b = r2
            int r2 = r1.f35206d
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r2 | r0
            r1.f35206d = r2
            b7.Y r2 = r1.f35205c
            r0 = 0
            java.io.Serializable r1 = r2.k(r0, r1)
            return r1
    }
}
