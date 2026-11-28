package Rc;

/* JADX INFO: renamed from: Rc.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1883c implements Ic.l<android.graphics.Bitmap> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Ic.h<java.lang.Integer> f17103b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Ic.h<android.graphics.Bitmap.CompressFormat> f17104c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lc.g f17105a;

    static {
            r0 = 90
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.String r1 = "com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionQuality"
            Ic.h r0 = Ic.h.a(r0, r1)
            Rc.C1883c.f17103b = r0
            Ic.h r0 = new Ic.h
            Ic.h$a r1 = Ic.h.f7589e
            r2 = 0
            java.lang.String r3 = "com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionFormat"
            r0.<init>(r3, r2, r1)
            Rc.C1883c.f17104c = r0
            return
    }

    public C1883c(Lc.g r1) {
            r0 = this;
            r0.<init>()
            r0.f17105a = r1
            return
    }

    @Override // Ic.l
    public final Ic.c b(Ic.i r1) {
            r0 = this;
            Ic.c r0 = Ic.c.TRANSFORMED
            return r0
    }

    @Override // Ic.d
    public final boolean c(java.lang.Object r7, java.io.File r8, Ic.i r9) {
            r6 = this;
            Kc.v r7 = (Kc.v) r7
            java.lang.String r0 = "BitmapEncoder"
            java.lang.Object r7 = r7.get()
            android.graphics.Bitmap r7 = (android.graphics.Bitmap) r7
            Ic.h<android.graphics.Bitmap$CompressFormat> r1 = Rc.C1883c.f17104c
            java.lang.Object r2 = r9.c(r1)
            android.graphics.Bitmap$CompressFormat r2 = (android.graphics.Bitmap.CompressFormat) r2
            if (r2 == 0) goto L15
            goto L20
        L15:
            boolean r2 = r7.hasAlpha()
            if (r2 == 0) goto L1e
            android.graphics.Bitmap$CompressFormat r2 = android.graphics.Bitmap.CompressFormat.PNG
            goto L20
        L1e:
            android.graphics.Bitmap$CompressFormat r2 = android.graphics.Bitmap.CompressFormat.JPEG
        L20:
            r7.getWidth()
            r7.getHeight()
            int r3 = p103ed.h.f57232a
            android.os.SystemClock.elapsedRealtimeNanos()
            Ic.h<java.lang.Integer> r3 = Rc.C1883c.f17103b
            java.lang.Object r3 = r9.c(r3)
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            r4 = 0
            java.io.FileOutputStream r5 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L5a java.io.IOException -> L5c
            r5.<init>(r8)     // Catch: java.lang.Throwable -> L5a java.io.IOException -> L5c
            Lc.g r6 = r6.f17105a
            if (r6 == 0) goto L4e
            com.bumptech.glide.load.data.c r8 = new com.bumptech.glide.load.data.c     // Catch: java.io.IOException -> L4a java.lang.Throwable -> L4c
            r8.<init>(r5, r6)     // Catch: java.io.IOException -> L4a java.lang.Throwable -> L4c
            r4 = r8
            goto L4f
        L48:
            r4 = r5
            goto L81
        L4a:
            r4 = r5
            goto L5c
        L4c:
            r6 = move-exception
            goto L48
        L4e:
            r4 = r5
        L4f:
            r7.compress(r2, r3, r4)     // Catch: java.lang.Throwable -> L5a java.io.IOException -> L5c
            r4.close()     // Catch: java.lang.Throwable -> L5a java.io.IOException -> L5c
            r4.close()     // Catch: java.io.IOException -> L58 java.lang.Throwable -> L87
        L58:
            r6 = 1
            goto L66
        L5a:
            r6 = move-exception
            goto L81
        L5c:
            r6 = 3
            android.util.Log.isLoggable(r0, r6)     // Catch: java.lang.Throwable -> L5a
            if (r4 == 0) goto L65
            r4.close()     // Catch: java.io.IOException -> L65 java.lang.Throwable -> L87
        L65:
            r6 = 0
        L66:
            r8 = 2
            boolean r8 = android.util.Log.isLoggable(r0, r8)
            if (r8 == 0) goto L80
            java.util.Objects.toString(r2)
            p103ed.l.c(r7)
            android.os.SystemClock.elapsedRealtimeNanos()
            java.lang.Object r8 = r9.c(r1)
            java.util.Objects.toString(r8)
            r7.hasAlpha()
        L80:
            return r6
        L81:
            if (r4 == 0) goto L89
            r4.close()     // Catch: java.lang.Throwable -> L87 java.io.IOException -> L89
            goto L89
        L87:
            r6 = move-exception
            throw r6
        L89:
            throw r6
    }
}
