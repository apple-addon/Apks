package X2;

/* JADX INFO: renamed from: X2.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2703e implements X2.E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.graphics.Bitmap f25511a;

    public C2703e(android.graphics.Bitmap r1) {
            r0 = this;
            r0.<init>()
            r0.f25511a = r1
            return
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "BitmapImageProvider(bitmap=Bitmap("
            r0.<init>(r1)
            android.graphics.Bitmap r2 = r2.f25511a
            int r1 = r2.getWidth()
            r0.append(r1)
            java.lang.String r1 = "px x "
            r0.append(r1)
            int r2 = r2.getHeight()
            r0.append(r2)
            java.lang.String r2 = "px))"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
