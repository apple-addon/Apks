package p031b7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.androidauto.RadioMediaProvider", f = "RadioMediaProvider.kt", l = {168}, m = "createRadioQueueProvider")
public final class K extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.lang.String f35158a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.lang.String[] f35159b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.lang.String f35160c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f35161d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p031b7.Y f35162e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f35163f;

    public K(p031b7.Y r1, kotlin.coroutines.Continuation<? super p031b7.K> r2) {
            r0 = this;
            r0.f35162e = r1
            r0.<init>(r2)
            return
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            r1.f35161d = r2
            int r2 = r1.f35163f
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r2 | r0
            r1.f35163f = r2
            b7.Y r2 = r1.f35162e
            r0 = 0
            java.io.Serializable r1 = r2.c(r0, r0, r1)
            return r1
    }
}
