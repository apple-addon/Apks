package p320pa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.remoteclient.QueueCoordinator", f = "QueueCoordinator.kt", l = {198, 199}, m = "getQueue")
public final class c extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p320pa.d f68210a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.util.List f68211b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.Builder f68212c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f68213d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f68214e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f68215f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f68216g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f68217h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f68218j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f68219k;
    public final /* synthetic */ p320pa.d l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f68220x;

    public c(p320pa.d r1, p150gi.c r2) {
            r0 = this;
            r0.l = r1
            r0.<init>(r2)
            return
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            r6 = this;
            r6.f68219k = r7
            int r7 = r6.f68220x
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r7 | r0
            r6.f68220x = r7
            r3 = 0
            r4 = 0
            pa.d r0 = r6.l
            r1 = 0
            r2 = 0
            r5 = r6
            java.io.Serializable r6 = r0.c(r1, r2, r3, r4, r5)
            return r6
    }
}
