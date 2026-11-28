package Rc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final android.graphics.Paint f17084a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final android.graphics.Paint f17085b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final android.graphics.Paint f17086c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final java.util.concurrent.locks.Lock f17087d = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements java.util.concurrent.locks.Lock {
        @Override // java.util.concurrent.locks.Lock
        public final void lock() {
                r0 = this;
                return
        }

        @Override // java.util.concurrent.locks.Lock
        public final void lockInterruptibly() throws java.lang.InterruptedException {
                r0 = this;
                return
        }

        @Override // java.util.concurrent.locks.Lock
        public final java.util.concurrent.locks.Condition newCondition() {
                r1 = this;
                java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
                java.lang.String r0 = "Should not be called"
                r1.<init>(r0)
                throw r1
        }

        @Override // java.util.concurrent.locks.Lock
        public final boolean tryLock() {
                r0 = this;
                r0 = 1
                return r0
        }

        @Override // java.util.concurrent.locks.Lock
        public final boolean tryLock(long r1, java.util.concurrent.TimeUnit r3) throws java.lang.InterruptedException {
                r0 = this;
                r0 = 1
                return r0
        }

        @Override // java.util.concurrent.locks.Lock
        public final void unlock() {
                r0 = this;
                return
        }
    }

    static {
            android.graphics.Paint r0 = new android.graphics.Paint
            r1 = 6
            r0.<init>(r1)
            Rc.B.f17084a = r0
            android.graphics.Paint r0 = new android.graphics.Paint
            r1 = 7
            r0.<init>(r1)
            Rc.B.f17085b = r0
            java.util.HashSet r0 = new java.util.HashSet
            java.lang.String r27 = "XT1072"
            java.lang.String r28 = "XT1077"
            java.lang.String r2 = "XT1085"
            java.lang.String r3 = "XT1092"
            java.lang.String r4 = "XT1093"
            java.lang.String r5 = "XT1094"
            java.lang.String r6 = "XT1095"
            java.lang.String r7 = "XT1096"
            java.lang.String r8 = "XT1097"
            java.lang.String r9 = "XT1098"
            java.lang.String r10 = "XT1031"
            java.lang.String r11 = "XT1028"
            java.lang.String r12 = "XT937C"
            java.lang.String r13 = "XT1032"
            java.lang.String r14 = "XT1008"
            java.lang.String r15 = "XT1033"
            java.lang.String r16 = "XT1035"
            java.lang.String r17 = "XT1034"
            java.lang.String r18 = "XT939G"
            java.lang.String r19 = "XT1039"
            java.lang.String r20 = "XT1040"
            java.lang.String r21 = "XT1042"
            java.lang.String r22 = "XT1045"
            java.lang.String r23 = "XT1063"
            java.lang.String r24 = "XT1064"
            java.lang.String r25 = "XT1068"
            java.lang.String r26 = "XT1069"
            java.lang.String r29 = "XT1078"
            java.lang.String r30 = "XT1079"
            java.lang.String[] r2 = new java.lang.String[]{r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30}
            java.util.List r2 = java.util.Arrays.asList(r2)
            r0.<init>(r2)
            java.lang.String r2 = android.os.Build.MODEL
            boolean r0 = r0.contains(r2)
            if (r0 == 0) goto L65
            java.util.concurrent.locks.ReentrantLock r0 = new java.util.concurrent.locks.ReentrantLock
            r0.<init>()
            goto L6a
        L65:
            Rc.B$a r0 = new Rc.B$a
            r0.<init>()
        L6a:
            Rc.B.f17087d = r0
            android.graphics.Paint r0 = new android.graphics.Paint
            r0.<init>(r1)
            Rc.B.f17086c = r0
            android.graphics.PorterDuffXfermode r1 = new android.graphics.PorterDuffXfermode
            android.graphics.PorterDuff$Mode r2 = android.graphics.PorterDuff.Mode.SRC_IN
            r1.<init>(r2)
            r0.setXfermode(r1)
            return
    }

    public static void a(android.graphics.Bitmap r2, android.graphics.Bitmap r3, android.graphics.Matrix r4) {
            java.util.concurrent.locks.Lock r0 = Rc.B.f17087d
            r0.lock()
            android.graphics.Canvas r1 = new android.graphics.Canvas     // Catch: java.lang.Throwable -> L17
            r1.<init>(r3)     // Catch: java.lang.Throwable -> L17
            android.graphics.Paint r3 = Rc.B.f17084a     // Catch: java.lang.Throwable -> L17
            r1.drawBitmap(r2, r4, r3)     // Catch: java.lang.Throwable -> L17
            r2 = 0
            r1.setBitmap(r2)     // Catch: java.lang.Throwable -> L17
            r0.unlock()
            return
        L17:
            r2 = move-exception
            r0.unlock()
            throw r2
    }

    public static android.graphics.Bitmap b(Lc.b r4, android.graphics.Bitmap r5, int r6, int r7) {
            int r0 = r5.getWidth()
            r1 = 2
            java.lang.String r2 = "TransformationUtils"
            if (r0 != r6) goto L13
            int r0 = r5.getHeight()
            if (r0 != r7) goto L13
            android.util.Log.isLoggable(r2, r1)
            return r5
        L13:
            float r6 = (float) r6
            int r0 = r5.getWidth()
            float r0 = (float) r0
            float r6 = r6 / r0
            float r7 = (float) r7
            int r0 = r5.getHeight()
            float r0 = (float) r0
            float r7 = r7 / r0
            float r6 = java.lang.Math.min(r6, r7)
            int r7 = r5.getWidth()
            float r7 = (float) r7
            float r7 = r7 * r6
            int r7 = java.lang.Math.round(r7)
            int r0 = r5.getHeight()
            float r0 = (float) r0
            float r0 = r0 * r6
            int r0 = java.lang.Math.round(r0)
            int r3 = r5.getWidth()
            if (r3 != r7) goto L49
            int r7 = r5.getHeight()
            if (r7 != r0) goto L49
            android.util.Log.isLoggable(r2, r1)
            return r5
        L49:
            int r7 = r5.getWidth()
            float r7 = (float) r7
            float r7 = r7 * r6
            int r7 = (int) r7
            int r0 = r5.getHeight()
            float r0 = (float) r0
            float r0 = r0 * r6
            int r0 = (int) r0
            android.graphics.Bitmap$Config r3 = r5.getConfig()
            if (r3 == 0) goto L62
            android.graphics.Bitmap$Config r3 = r5.getConfig()
            goto L64
        L62:
            android.graphics.Bitmap$Config r3 = android.graphics.Bitmap.Config.ARGB_8888
        L64:
            android.graphics.Bitmap r4 = r4.e(r7, r0, r3)
            boolean r7 = r5.hasAlpha()
            r4.setHasAlpha(r7)
            boolean r7 = android.util.Log.isLoggable(r2, r1)
            if (r7 == 0) goto L81
            r5.getWidth()
            r5.getHeight()
            r4.getWidth()
            r4.getHeight()
        L81:
            android.graphics.Matrix r7 = new android.graphics.Matrix
            r7.<init>()
            r7.setScale(r6, r6)
            a(r5, r4, r7)
            return r4
    }

    public static android.graphics.Bitmap c(Lc.b r3, android.graphics.Bitmap r4) {
            android.graphics.Bitmap$Config r0 = android.graphics.Bitmap.Config.RGBA_F16
            android.graphics.Bitmap$Config r1 = r4.getConfig()
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto Ld
            goto Lf
        Ld:
            android.graphics.Bitmap$Config r0 = android.graphics.Bitmap.Config.ARGB_8888
        Lf:
            android.graphics.Bitmap$Config r1 = r4.getConfig()
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto L1a
            return r4
        L1a:
            int r1 = r4.getWidth()
            int r2 = r4.getHeight()
            android.graphics.Bitmap r3 = r3.e(r1, r2, r0)
            android.graphics.Canvas r0 = new android.graphics.Canvas
            r0.<init>(r3)
            r1 = 0
            r2 = 0
            r0.drawBitmap(r4, r2, r2, r1)
            return r3
    }
}
