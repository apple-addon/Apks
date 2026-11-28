package T7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class d implements p238l6.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f21165a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f21166b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f21167c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.String f21168d;

    public d(float r3, float r4, int r5) {
            r2 = this;
            r2.<init>()
            r2.f21165a = r3
            r2.f21166b = r4
            r2.f21167c = r5
            java.lang.Class<T7.d> r0 = T7.d.class
            java.lang.String r0 = r0.getName()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            java.lang.String r0 = "-"
            r1.append(r0)
            r1.append(r3)
            r1.append(r0)
            r1.append(r4)
            java.lang.String r3 = C3.c0.a(r5, r0, r1)
            r2.f21168d = r3
            return
    }

    @Override // p238l6.c
    public final java.lang.String a() {
            r0 = this;
            java.lang.String r0 = r0.f21168d
            return r0
    }

    @Override // p238l6.c
    public final android.graphics.Bitmap b(android.graphics.Bitmap r7, p198j6.g r8) {
            r6 = this;
            int r8 = r7.getWidth()
            int r0 = r7.getHeight()
            android.graphics.Bitmap$Config r1 = r7.getConfig()
            if (r1 != 0) goto L10
            android.graphics.Bitmap$Config r1 = android.graphics.Bitmap.Config.ARGB_8888
        L10:
            android.graphics.Bitmap r8 = android.graphics.Bitmap.createBitmap(r8, r0, r1)
            android.graphics.Canvas r0 = new android.graphics.Canvas
            r0.<init>(r8)
            r1 = 0
            r2 = 0
            r0.drawBitmap(r7, r1, r1, r2)
            android.graphics.Paint r2 = new android.graphics.Paint
            r3 = 1
            r2.<init>(r3)
            android.graphics.Paint$Style r3 = android.graphics.Paint.Style.STROKE
            r2.setStyle(r3)
            float r3 = r6.f21166b
            r2.setStrokeWidth(r3)
            int r4 = r6.f21167c
            r2.setColor(r4)
            r4 = 1073741824(0x40000000, float:2.0)
            float r3 = r3 / r4
            android.graphics.RectF r4 = new android.graphics.RectF
            int r5 = r7.getWidth()
            float r5 = (float) r5
            float r5 = r5 - r3
            int r7 = r7.getHeight()
            float r7 = (float) r7
            float r7 = r7 - r3
            r4.<init>(r3, r3, r5, r7)
            float r6 = r6.f21165a
            int r7 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r7 <= 0) goto L51
            r0.drawRoundRect(r4, r6, r6, r2)
            return r8
        L51:
            r0.drawRect(r4, r2)
            return r8
    }
}
