package J4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class D2 implements Tf.r {
    @Override // Tf.r
    public final java.lang.Object get() {
            r4 = this;
            android.content.res.Resources r4 = android.content.res.Resources.getSystem()
            android.util.DisplayMetrics r0 = r4.getDisplayMetrics()
            int r0 = r0.widthPixels
            java.lang.String r1 = "config_mediaMetadataBitmapMaxSize"
            java.lang.String r2 = "dimen"
            java.lang.String r3 = "android"
            int r1 = r4.getIdentifier(r1, r2, r3)     // Catch: android.content.res.Resources.NotFoundException -> L18
            int r0 = r4.getDimensionPixelSize(r1)     // Catch: android.content.res.Resources.NotFoundException -> L18
        L18:
            java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
            return r4
    }
}
