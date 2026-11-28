package p286nh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static android.graphics.Paint f66063a;

    public static void a(android.graphics.Canvas r9, android.content.Context r10, int r11, int r12) {
            android.graphics.Paint r0 = p286nh.c.f66063a
            if (r0 != 0) goto L53
            android.content.res.Resources r10 = r10.getResources()
            r0 = 2131231637(0x7f080395, float:1.807936E38)
            android.graphics.Bitmap r10 = android.graphics.BitmapFactory.decodeResource(r10, r0)
            int r0 = r10.getWidth()
            int r1 = r10.getHeight()
            android.graphics.Bitmap$Config r2 = android.graphics.Bitmap.Config.ARGB_8888
            android.graphics.Bitmap r0 = android.graphics.Bitmap.createBitmap(r0, r1, r2)
            android.graphics.Canvas r1 = new android.graphics.Canvas
            r1.<init>(r0)
            android.graphics.Paint r2 = new android.graphics.Paint
            r2.<init>()
            r3 = 38
            r2.setAlpha(r3)
            r3 = 0
            r1.drawBitmap(r10, r3, r3, r2)
            android.graphics.Paint r10 = new android.graphics.Paint
            r10.<init>()
            p286nh.c.f66063a = r10
            r1 = 1
            r10.setAntiAlias(r1)
            android.graphics.Paint r10 = p286nh.c.f66063a
            android.graphics.PorterDuffXfermode r1 = new android.graphics.PorterDuffXfermode
            android.graphics.PorterDuff$Mode r2 = android.graphics.PorterDuff.Mode.SRC_ATOP
            r1.<init>(r2)
            r10.setXfermode(r1)
            android.graphics.Paint r10 = p286nh.c.f66063a
            android.graphics.BitmapShader r1 = new android.graphics.BitmapShader
            android.graphics.Shader$TileMode r2 = android.graphics.Shader.TileMode.REPEAT
            r1.<init>(r0, r2, r2)
            r10.setShader(r1)
        L53:
            float r6 = (float) r11
            float r7 = (float) r12
            android.graphics.Paint r8 = p286nh.c.f66063a
            r4 = 0
            r5 = 0
            r3 = r9
            r3.drawRect(r4, r5, r6, r7, r8)
            return
    }
}
