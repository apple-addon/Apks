package p215k2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class k extends p215k2.o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public androidx.core.graphics.drawable.IconCompat f61781b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public androidx.core.graphics.drawable.IconCompat f61782c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f61783d;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {
        public static void a(android.app.Notification.BigPictureStyle r0, android.graphics.drawable.Icon r1) {
                r0.bigLargeIcon(r1)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b {
        public static void a(android.app.Notification.BigPictureStyle r0, android.graphics.drawable.Icon r1) {
                r0.bigPicture(r1)
                return
        }

        public static void b(android.app.Notification.BigPictureStyle r0, java.lang.CharSequence r1) {
                r0.setContentDescription(r1)
                return
        }

        public static void c(android.app.Notification.BigPictureStyle r0, boolean r1) {
                r0.showBigPictureWhenCollapsed(r1)
                return
        }
    }

    @Override // p215k2.o
    public final void b(p215k2.p r15) {
            r14 = this;
            android.app.Notification$Builder r15 = r15.f61808a
            android.app.Notification$BigPictureStyle r0 = new android.app.Notification$BigPictureStyle
            r0.<init>(r15)
            r15 = 0
            android.app.Notification$BigPictureStyle r0 = r0.setBigContentTitle(r15)
            androidx.core.graphics.drawable.IconCompat r1 = r14.f61781b
            r2 = 0
            r3 = 31
            if (r1 == 0) goto Le0
            int r4 = android.os.Build.VERSION.SDK_INT
            if (r4 < r3) goto L20
            android.graphics.drawable.Icon r1 = r1.i()
            k2.k.b.a(r0, r1)
            goto Le0
        L20:
            int r1 = r1.f()
            r4 = 1
            if (r1 != r4) goto Le0
            androidx.core.graphics.drawable.IconCompat r1 = r14.f61781b
            int r5 = r1.f30492a
            r6 = -1
            if (r5 != r6) goto L3b
            java.lang.Object r1 = r1.f30493b
            boolean r4 = r1 instanceof android.graphics.Bitmap
            if (r4 == 0) goto L38
            android.graphics.Bitmap r1 = (android.graphics.Bitmap) r1
            goto Lc7
        L38:
            r1 = r15
            goto Lc7
        L3b:
            if (r5 != r4) goto L43
            java.lang.Object r1 = r1.f30493b
            android.graphics.Bitmap r1 = (android.graphics.Bitmap) r1
            goto Lc7
        L43:
            r4 = 5
            if (r5 != r4) goto Lcc
            java.lang.Object r1 = r1.f30493b
            android.graphics.Bitmap r1 = (android.graphics.Bitmap) r1
            int r4 = r1.getWidth()
            int r5 = r1.getHeight()
            int r4 = java.lang.Math.min(r4, r5)
            float r4 = (float) r4
            r5 = 1059760811(0x3f2aaaab, float:0.6666667)
            float r4 = r4 * r5
            int r4 = (int) r4
            android.graphics.Bitmap$Config r5 = android.graphics.Bitmap.Config.ARGB_8888
            android.graphics.Bitmap r5 = android.graphics.Bitmap.createBitmap(r4, r4, r5)
            android.graphics.Canvas r6 = new android.graphics.Canvas
            r6.<init>(r5)
            android.graphics.Paint r7 = new android.graphics.Paint
            r8 = 3
            r7.<init>(r8)
            float r8 = (float) r4
            r9 = 1056964608(0x3f000000, float:0.5)
            float r9 = r9 * r8
            r10 = 1063955115(0x3f6aaaab, float:0.9166667)
            float r10 = r10 * r9
            r11 = 1009429163(0x3c2aaaab, float:0.010416667)
            float r11 = r11 * r8
            r7.setColor(r2)
            r12 = 1017817771(0x3caaaaab, float:0.020833334)
            float r8 = r8 * r12
            r12 = 0
            r13 = 1023410176(0x3d000000, float:0.03125)
            r7.setShadowLayer(r11, r12, r8, r13)
            r6.drawCircle(r9, r9, r10, r7)
            r8 = 503316480(0x1e000000, float:6.7762636E-21)
            r7.setShadowLayer(r11, r12, r12, r8)
            r6.drawCircle(r9, r9, r10, r7)
            r7.clearShadowLayer()
            r8 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            r7.setColor(r8)
            android.graphics.BitmapShader r8 = new android.graphics.BitmapShader
            android.graphics.Shader$TileMode r11 = android.graphics.Shader.TileMode.CLAMP
            r8.<init>(r1, r11, r11)
            android.graphics.Matrix r11 = new android.graphics.Matrix
            r11.<init>()
            int r12 = r1.getWidth()
            int r12 = r12 - r4
            int r12 = -r12
            float r12 = (float) r12
            r13 = 1073741824(0x40000000, float:2.0)
            float r12 = r12 / r13
            int r1 = r1.getHeight()
            int r1 = r1 - r4
            int r1 = -r1
            float r1 = (float) r1
            float r1 = r1 / r13
            r11.setTranslate(r12, r1)
            r8.setLocalMatrix(r11)
            r7.setShader(r8)
            r6.drawCircle(r9, r9, r10, r7)
            r6.setBitmap(r15)
            r1 = r5
        Lc7:
            android.app.Notification$BigPictureStyle r0 = r0.bigPicture(r1)
            goto Le0
        Lcc:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.StringBuilder r15 = new java.lang.StringBuilder
            java.lang.String r0 = "called getBitmap() on "
            r15.<init>(r0)
            r15.append(r1)
            java.lang.String r15 = r15.toString()
            r14.<init>(r15)
            throw r14
        Le0:
            boolean r1 = r14.f61783d
            if (r1 == 0) goto Lf3
            androidx.core.graphics.drawable.IconCompat r14 = r14.f61782c
            if (r14 != 0) goto Lec
            r0.bigLargeIcon(r15)
            goto Lf3
        Lec:
            android.graphics.drawable.Icon r14 = r14.i()
            k2.k.a.a(r0, r14)
        Lf3:
            int r14 = android.os.Build.VERSION.SDK_INT
            if (r14 < r3) goto Lfd
            k2.k.b.c(r0, r2)
            k2.k.b.b(r0, r15)
        Lfd:
            return
    }

    @Override // p215k2.o
    public final java.lang.String c() {
            r0 = this;
            java.lang.String r0 = "androidx.core.app.NotificationCompat$BigPictureStyle"
            return r0
    }
}
