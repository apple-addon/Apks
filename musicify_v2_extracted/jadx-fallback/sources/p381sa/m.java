package p381sa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.remoteclient.transport.ProtoTransport", f = "ProtoTransport.kt", l = {256}, m = "sendWithReply-8Mi8wO0")
public final class m extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p381sa.l f75551a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf f75552b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f75553c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f75554d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p381sa.l f75555e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f75556f;

    public m(p381sa.l r1, p150gi.c r2) {
            r0 = this;
            r0.f75555e = r1
            r0.<init>(r2)
            return
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            r3 = this;
            r3.f75554d = r4
            int r4 = r3.f75556f
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r4 | r0
            r3.f75556f = r4
            r0 = 0
            sa.l r4 = r3.f75555e
            r2 = 0
            java.io.Serializable r3 = r4.b(r2, r0, r3)
            return r3
    }
}
