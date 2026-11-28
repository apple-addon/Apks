package p031b7;

/* JADX INFO: renamed from: b7.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.androidauto.HomeMediaProvider", f = "HomeMediaProvider.kt", l = {67}, m = "createListenNowQueueProvider")
public final class C3066d extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.lang.String f35261a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f35262b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p031b7.C3071i f35263c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f35264d;

    public C3066d(p031b7.C3071i r1, kotlin.coroutines.Continuation<? super p031b7.C3066d> r2) {
            r0 = this;
            r0.f35263c = r1
            r0.<init>(r2)
            return
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            r6 = this;
            r6.f35262b = r7
            int r7 = r6.f35264d
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r7 | r0
            r6.f35264d = r7
            r1 = 0
            r2 = 0
            b7.i r0 = r6.f35263c
            r3 = 0
            r4 = 0
            r5 = r6
            java.io.Serializable r6 = r0.b(r1, r2, r3, r4, r5)
            return r6
    }
}
