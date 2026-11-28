package J4;

/* JADX INFO: renamed from: J4.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1439o implements Tf.r {
    @Override // Tf.r
    public final java.lang.Object get() {
            r6 = this;
            java.lang.String r6 = "android"
            java.lang.String r0 = "dimen"
            android.content.res.Resources r1 = android.content.res.Resources.getSystem()
            r2 = 31
            java.lang.String r3 = "notification_right_icon_size"
            int r3 = r1.getIdentifier(r3, r0, r6)     // Catch: android.content.res.Resources.NotFoundException -> L35
            int r3 = r1.getDimensionPixelSize(r3)     // Catch: android.content.res.Resources.NotFoundException -> L35
            int r4 = android.os.Build.VERSION.SDK_INT     // Catch: android.content.res.Resources.NotFoundException -> L35
            if (r4 >= r2) goto L47
            java.lang.String r4 = "notification_media_image_max_height"
            int r4 = r1.getIdentifier(r4, r0, r6)     // Catch: android.content.res.Resources.NotFoundException -> L35
            int r4 = r1.getDimensionPixelSize(r4)     // Catch: android.content.res.Resources.NotFoundException -> L35
            java.lang.String r5 = "notification_media_image_max_width"
            int r6 = r1.getIdentifier(r5, r0, r6)     // Catch: android.content.res.Resources.NotFoundException -> L35
            int r6 = r1.getDimensionPixelSize(r6)     // Catch: android.content.res.Resources.NotFoundException -> L35
            int r6 = java.lang.Integer.max(r3, r6)     // Catch: android.content.res.Resources.NotFoundException -> L35
            int r3 = java.lang.Integer.max(r6, r4)     // Catch: android.content.res.Resources.NotFoundException -> L35
            goto L47
        L35:
            int r6 = android.os.Build.VERSION.SDK_INT
            if (r6 >= r2) goto L3c
            r6 = 280(0x118, float:3.92E-43)
            goto L3e
        L3c:
            r6 = 48
        L3e:
            float r6 = (float) r6
            android.util.DisplayMetrics r0 = r1.getDisplayMetrics()
            float r0 = r0.density
            float r6 = r6 * r0
            int r3 = (int) r6
        L47:
            java.lang.Integer r6 = java.lang.Integer.valueOf(r3)
            return r6
    }
}
