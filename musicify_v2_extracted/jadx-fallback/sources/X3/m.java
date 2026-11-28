package X3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m implements Tf.r {
    @Override // Tf.r
    public final java.lang.Object get() {
            r1 = this;
            java.lang.String r1 = "androidx.media3.effect.DefaultVideoFrameProcessor$Factory$Builder"
            java.lang.Class r1 = java.lang.Class.forName(r1)     // Catch: java.lang.Exception -> L7
            return r1
        L7:
            r1 = move-exception
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>(r1)
            throw r0
    }
}
