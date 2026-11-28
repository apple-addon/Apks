package p276n6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i {
    public static android.graphics.Bitmap a(android.graphics.drawable.Drawable r5, android.graphics.Bitmap.Config r6, p198j6.g r7, p198j6.f r8, boolean r9) {
            boolean r0 = r5 instanceof android.graphics.drawable.BitmapDrawable
            if (r0 == 0) goto L56
            r0 = r5
            android.graphics.drawable.BitmapDrawable r0 = (android.graphics.drawable.BitmapDrawable) r0
            android.graphics.Bitmap r0 = r0.getBitmap()
            android.graphics.Bitmap$Config r1 = r0.getConfig()
            if (r6 == 0) goto L18
            android.graphics.Bitmap$Config r2 = android.graphics.Bitmap.Config.HARDWARE
            if (r6 != r2) goto L16
            goto L18
        L16:
            r2 = r6
            goto L1a
        L18:
            android.graphics.Bitmap$Config r2 = android.graphics.Bitmap.Config.ARGB_8888
        L1a:
            if (r1 != r2) goto L56
            if (r9 == 0) goto L1f
            goto L55
        L1f:
            int r9 = r0.getWidth()
            int r1 = r0.getHeight()
            j6.g r2 = p198j6.g.f60224c
            boolean r3 = kotlin.jvm.internal.l.c(r7, r2)
            if (r3 == 0) goto L34
            int r3 = r0.getWidth()
            goto L3a
        L34:
            j6.a r3 = r7.f60225a
            int r3 = p276n6.g.e(r3, r8)
        L3a:
            boolean r2 = kotlin.jvm.internal.l.c(r7, r2)
            if (r2 == 0) goto L45
            int r2 = r0.getHeight()
            goto L4b
        L45:
            j6.a r2 = r7.f60226b
            int r2 = p276n6.g.e(r2, r8)
        L4b:
            double r1 = Z5.h.a(r9, r1, r3, r2, r8)
            r3 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            int r9 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r9 != 0) goto L56
        L55:
            return r0
        L56:
            android.graphics.drawable.Drawable r5 = r5.mutate()
            android.graphics.Bitmap$Config[] r9 = p276n6.g.f65741a
            boolean r9 = r5 instanceof android.graphics.drawable.BitmapDrawable
            r0 = 0
            if (r9 == 0) goto L65
            r1 = r5
            android.graphics.drawable.BitmapDrawable r1 = (android.graphics.drawable.BitmapDrawable) r1
            goto L66
        L65:
            r1 = r0
        L66:
            if (r1 == 0) goto L73
            android.graphics.Bitmap r1 = r1.getBitmap()
            if (r1 == 0) goto L73
            int r1 = r1.getWidth()
            goto L77
        L73:
            int r1 = r5.getIntrinsicWidth()
        L77:
            r2 = 512(0x200, float:7.17E-43)
            if (r1 <= 0) goto L7c
            goto L7d
        L7c:
            r1 = r2
        L7d:
            if (r9 == 0) goto L82
            r0 = r5
            android.graphics.drawable.BitmapDrawable r0 = (android.graphics.drawable.BitmapDrawable) r0
        L82:
            if (r0 == 0) goto L8f
            android.graphics.Bitmap r9 = r0.getBitmap()
            if (r9 == 0) goto L8f
            int r9 = r9.getHeight()
            goto L93
        L8f:
            int r9 = r5.getIntrinsicHeight()
        L93:
            if (r9 <= 0) goto L96
            r2 = r9
        L96:
            j6.g r9 = p198j6.g.f60224c
            boolean r0 = kotlin.jvm.internal.l.c(r7, r9)
            if (r0 == 0) goto La0
            r0 = r1
            goto La6
        La0:
            j6.a r0 = r7.f60225a
            int r0 = p276n6.g.e(r0, r8)
        La6:
            boolean r9 = kotlin.jvm.internal.l.c(r7, r9)
            if (r9 == 0) goto Lae
            r7 = r2
            goto Lb4
        Lae:
            j6.a r7 = r7.f60226b
            int r7 = p276n6.g.e(r7, r8)
        Lb4:
            double r7 = Z5.h.a(r1, r2, r0, r7, r8)
            double r0 = (double) r1
            double r0 = r0 * r7
            int r9 = p347qi.a.a(r0)
            double r0 = (double) r2
            double r7 = r7 * r0
            int r7 = p347qi.a.a(r7)
            if (r6 == 0) goto Lca
            android.graphics.Bitmap$Config r8 = android.graphics.Bitmap.Config.HARDWARE
            if (r6 != r8) goto Lcc
        Lca:
            android.graphics.Bitmap$Config r6 = android.graphics.Bitmap.Config.ARGB_8888
        Lcc:
            android.graphics.Bitmap r6 = android.graphics.Bitmap.createBitmap(r9, r7, r6)
            android.graphics.Rect r8 = r5.getBounds()
            int r0 = r8.left
            int r1 = r8.top
            int r2 = r8.right
            int r8 = r8.bottom
            r3 = 0
            r5.setBounds(r3, r3, r9, r7)
            android.graphics.Canvas r7 = new android.graphics.Canvas
            r7.<init>(r6)
            r5.draw(r7)
            r5.setBounds(r0, r1, r2, r8)
            return r6
    }
}
