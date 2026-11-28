package p238l6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements p238l6.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f63430a;

    public a() {
            r1 = this;
            r1.<init>()
            java.lang.Class<l6.a> r0 = p238l6.a.class
            java.lang.String r0 = r0.getName()
            r1.f63430a = r0
            return
    }

    @Override // p238l6.c
    public final java.lang.String a() {
            r0 = this;
            java.lang.String r0 = r0.f63430a
            return r0
    }

    @Override // p238l6.c
    public final android.graphics.Bitmap b(android.graphics.Bitmap r6, p198j6.g r7) {
            r5 = this;
            android.graphics.Paint r5 = new android.graphics.Paint
            r7 = 3
            r5.<init>(r7)
            int r7 = r6.getWidth()
            int r0 = r6.getHeight()
            int r7 = java.lang.Math.min(r7, r0)
            float r0 = (float) r7
            r1 = 1073741824(0x40000000, float:2.0)
            float r0 = r0 / r1
            android.graphics.Bitmap$Config r2 = r6.getConfig()
            if (r2 != 0) goto L1e
            android.graphics.Bitmap$Config r2 = android.graphics.Bitmap.Config.ARGB_8888
        L1e:
            android.graphics.Bitmap r7 = android.graphics.Bitmap.createBitmap(r7, r7, r2)
            android.graphics.Canvas r2 = new android.graphics.Canvas
            r2.<init>(r7)
            r2.drawCircle(r0, r0, r0, r5)
            android.graphics.PorterDuffXfermode r3 = new android.graphics.PorterDuffXfermode
            android.graphics.PorterDuff$Mode r4 = android.graphics.PorterDuff.Mode.SRC_IN
            r3.<init>(r4)
            r5.setXfermode(r3)
            int r3 = r6.getWidth()
            float r3 = (float) r3
            float r3 = r3 / r1
            float r3 = r0 - r3
            int r4 = r6.getHeight()
            float r4 = (float) r4
            float r4 = r4 / r1
            float r0 = r0 - r4
            r2.drawBitmap(r6, r3, r0, r5)
            return r7
    }

    public final boolean equals(java.lang.Object r1) {
            r0 = this;
            boolean r0 = r1 instanceof p238l6.a
            return r0
    }

    public final int hashCode() {
            r0 = this;
            java.lang.Class<l6.a> r0 = p238l6.a.class
            int r0 = r0.hashCode()
            return r0
    }
}
