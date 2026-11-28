package p456wa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class L {
    public static final android.graphics.Bitmap a(long r4, long r6) {
            r0 = 32
            long r0 = r6 >> r0
            int r0 = (int) r0
            float r1 = java.lang.Float.intBitsToFloat(r0)
            int r1 = (int) r1
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r6 = r6 & r2
            int r6 = (int) r6
            float r7 = java.lang.Float.intBitsToFloat(r6)
            int r7 = (int) r7
            android.graphics.Bitmap$Config r2 = android.graphics.Bitmap.Config.ARGB_8888
            android.graphics.Bitmap r7 = android.graphics.Bitmap.createBitmap(r1, r7, r2)
            android.graphics.Canvas r1 = new android.graphics.Canvas
            r1.<init>(r7)
            android.graphics.Paint r2 = new android.graphics.Paint
            r2.<init>()
            int r4 = F3.m.L(r4)
            r2.setColor(r4)
            r4 = 255(0xff, float:3.57E-43)
            float r4 = (float) r4
            r5 = 1065353216(0x3f800000, float:1.0)
            float r5 = r5 * r4
            int r4 = (int) r5
            r2.setAlpha(r4)
            android.graphics.Paint$Style r4 = android.graphics.Paint.Style.FILL
            r2.setStyle(r4)
            android.graphics.RectF r4 = new android.graphics.RectF
            float r5 = java.lang.Float.intBitsToFloat(r0)
            float r6 = java.lang.Float.intBitsToFloat(r6)
            r0 = 0
            r4.<init>(r0, r0, r5, r6)
            r1.drawOval(r4, r2)
            return r7
    }

    public static final android.graphics.Bitmap b(android.content.Context r4, int r5) {
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 31
            if (r0 >= r1) goto L5b
            android.graphics.drawable.Drawable r4 = r4.getDrawable(r5)
            if (r4 != 0) goto Ld
            goto L61
        Ld:
            int r5 = r4.getIntrinsicWidth()
            int r0 = r4.getIntrinsicHeight()
            android.graphics.Bitmap$Config r1 = android.graphics.Bitmap.Config.ARGB_8888
            android.graphics.Bitmap r5 = android.graphics.Bitmap.createBitmap(r5, r0, r1)
            android.graphics.Canvas r0 = new android.graphics.Canvas
            r0.<init>(r5)
            int r1 = r0.getWidth()
            int r2 = r0.getHeight()
            r3 = 0
            r4.setBounds(r3, r3, r1, r2)
            r4.draw(r0)
            int r4 = r5.getWidth()
            float r4 = (float) r4
            r0 = 4
            float r1 = (float) r0
            float r4 = r4 / r1
            int r4 = (int) r4
            int r2 = r5.getHeight()
            float r2 = (float) r2
            float r2 = r2 / r1
            int r1 = (int) r2
            r2 = 1
            android.graphics.Bitmap r4 = android.graphics.Bitmap.createScaledBitmap(r5, r4, r1, r2)
            com.google.android.renderscript.Toolkit r5 = com.google.android.renderscript.Toolkit.f55374a
            r1 = 25
            android.graphics.Bitmap r4 = com.google.android.renderscript.Toolkit.a(r5, r4, r1)
            int r5 = r4.getWidth()
            int r5 = r5 * r0
            int r1 = r4.getHeight()
            int r1 = r1 * r0
            android.graphics.Bitmap r4 = android.graphics.Bitmap.createScaledBitmap(r4, r5, r1, r2)
            return r4
        L5b:
            android.graphics.drawable.Drawable r5 = r4.getDrawable(r5)
            if (r5 != 0) goto L63
        L61:
            r4 = 0
            return r4
        L63:
            android.graphics.Bitmap r4 = com.apple.android.music.common.coil.ImageUtilKt.c(r4, r5)
            return r4
    }
}
