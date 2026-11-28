package T7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b implements p238l6.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f21160a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f21161b;

    public b(int r3) {
            r2 = this;
            r2.<init>()
            r2.f21160a = r3
            java.lang.Class<T7.b> r0 = T7.b.class
            java.lang.String r0 = r0.getName()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            java.lang.String r0 = "-"
            r1.append(r0)
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            r2.f21161b = r3
            return
    }

    @Override // p238l6.c
    public final java.lang.String a() {
            r0 = this;
            java.lang.String r0 = r0.f21161b
            return r0
    }

    @Override // p238l6.c
    public final android.graphics.Bitmap b(android.graphics.Bitmap r5, p198j6.g r6) {
            r4 = this;
            int r6 = r5.getWidth()
            int r0 = r5.getHeight()
            android.graphics.Bitmap$Config r1 = android.graphics.Bitmap.Config.ARGB_8888
            android.graphics.Bitmap r6 = android.graphics.Bitmap.createBitmap(r6, r0, r1)
            android.graphics.Canvas r0 = new android.graphics.Canvas
            r0.<init>(r6)
            android.graphics.Paint r1 = new android.graphics.Paint
            r1.<init>()
            r2 = 1
            r1.setAntiAlias(r2)
            android.graphics.PorterDuffColorFilter r2 = new android.graphics.PorterDuffColorFilter
            int r4 = r4.f21160a
            android.graphics.PorterDuff$Mode r3 = android.graphics.PorterDuff.Mode.SRC_ATOP
            r2.<init>(r4, r3)
            r1.setColorFilter(r2)
            r4 = 0
            r0.drawBitmap(r5, r4, r4, r1)
            return r6
    }
}
