package O3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements Tf.r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14433a;

    public /* synthetic */ c(int r1) {
            r0 = this;
            r0.<init>()
            r0.f14433a = r1
            return
    }

    @Override // Tf.r
    public final java.lang.Object get() {
            r2 = this;
            android.os.HandlerThread r0 = new android.os.HandlerThread
            java.lang.String r1 = "ExoPlayer:MediaCodecAsyncAdapter:"
            int r2 = r2.f14433a
            java.lang.String r2 = O3.e.s(r2, r1)
            r0.<init>(r2)
            return r0
    }
}
