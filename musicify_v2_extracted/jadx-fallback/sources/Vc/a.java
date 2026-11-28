package Vc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements Ic.k<java.nio.ByteBuffer, Vc.c> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Vc.a.C0250a f24109f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Vc.a.b f24110g = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.content.Context f24111a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.ArrayList f24112b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Vc.a.b f24113c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Vc.a.C0250a f24114d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Vc.b f24115e;

    /* JADX INFO: renamed from: Vc.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static class C0250a {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.util.ArrayDeque f24116a;

        public b() {
                r2 = this;
                r2.<init>()
                char[] r0 = p103ed.l.f57242a
                java.util.ArrayDeque r0 = new java.util.ArrayDeque
                r1 = 0
                r0.<init>(r1)
                r2.f24116a = r0
                return
        }

        public final synchronized void a(Gc.d r2) {
                r1 = this;
                monitor-enter(r1)
                r0 = 0
                r2.f5277b = r0     // Catch: java.lang.Throwable -> Ld
                r2.f5278c = r0     // Catch: java.lang.Throwable -> Ld
                java.util.ArrayDeque r0 = r1.f24116a     // Catch: java.lang.Throwable -> Ld
                r0.offer(r2)     // Catch: java.lang.Throwable -> Ld
                monitor-exit(r1)
                return
            Ld:
                r2 = move-exception
                monitor-exit(r1)     // Catch: java.lang.Throwable -> Ld
                throw r2
        }
    }

    static {
            Vc.a$a r0 = new Vc.a$a
            r0.<init>()
            Vc.a.f24109f = r0
            Vc.a$b r0 = new Vc.a$b
            r0.<init>()
            Vc.a.f24110g = r0
            return
    }

    public a(android.content.Context r2, java.util.ArrayList r3, Lc.b r4, Lc.g r5) {
            r1 = this;
            Vc.a$a r0 = Vc.a.f24109f
            r1.<init>()
            android.content.Context r2 = r2.getApplicationContext()
            r1.f24111a = r2
            r1.f24112b = r3
            r1.f24114d = r0
            Vc.b r2 = new Vc.b
            r2.<init>(r4, r5)
            r1.f24115e = r2
            Vc.a$b r2 = Vc.a.f24110g
            r1.f24113c = r2
            return
    }

    @Override // Ic.k
    public final boolean a(java.nio.ByteBuffer r2, Ic.i r3) throws java.io.IOException {
            r1 = this;
            java.nio.ByteBuffer r2 = (java.nio.ByteBuffer) r2
            Ic.h<java.lang.Boolean> r0 = Vc.h.f24154b
            java.lang.Object r3 = r3.c(r0)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            if (r3 != 0) goto L1c
            java.util.ArrayList r1 = r1.f24112b
            com.bumptech.glide.load.ImageHeaderParser$ImageType r1 = com.bumptech.glide.load.a.c(r1, r2)
            com.bumptech.glide.load.ImageHeaderParser$ImageType r2 = com.bumptech.glide.load.ImageHeaderParser.ImageType.GIF
            if (r1 != r2) goto L1c
            r1 = 1
            return r1
        L1c:
            r1 = 0
            return r1
    }

    @Override // Ic.k
    public final Kc.v<Vc.c> b(java.nio.ByteBuffer r8, int r9, int r10, Ic.i r11) throws java.io.IOException {
            r7 = this;
            r2 = r8
            java.nio.ByteBuffer r2 = (java.nio.ByteBuffer) r2
            Vc.a$b r8 = r7.f24113c
            monitor-enter(r8)
            java.util.ArrayDeque r0 = r8.f24116a     // Catch: java.lang.Throwable -> L17
            java.lang.Object r0 = r0.poll()     // Catch: java.lang.Throwable -> L17
            Gc.d r0 = (Gc.d) r0     // Catch: java.lang.Throwable -> L17
            if (r0 != 0) goto L15
            Gc.d r0 = new Gc.d     // Catch: java.lang.Throwable -> L17
            r0.<init>()     // Catch: java.lang.Throwable -> L17
        L15:
            r5 = r0
            goto L1a
        L17:
            r0 = move-exception
            r7 = r0
            goto L53
        L1a:
            r0 = 0
            r5.f5277b = r0     // Catch: java.lang.Throwable -> L17
            byte[] r0 = r5.f5276a     // Catch: java.lang.Throwable -> L17
            r1 = 0
            java.util.Arrays.fill(r0, r1)     // Catch: java.lang.Throwable -> L17
            Gc.c r0 = new Gc.c     // Catch: java.lang.Throwable -> L17
            r0.<init>()     // Catch: java.lang.Throwable -> L17
            r5.f5278c = r0     // Catch: java.lang.Throwable -> L17
            r5.f5279d = r1     // Catch: java.lang.Throwable -> L17
            java.nio.ByteBuffer r0 = r2.asReadOnlyBuffer()     // Catch: java.lang.Throwable -> L17
            r5.f5277b = r0     // Catch: java.lang.Throwable -> L17
            r0.position(r1)     // Catch: java.lang.Throwable -> L17
            java.nio.ByteBuffer r0 = r5.f5277b     // Catch: java.lang.Throwable -> L17
            java.nio.ByteOrder r1 = java.nio.ByteOrder.LITTLE_ENDIAN     // Catch: java.lang.Throwable -> L17
            r0.order(r1)     // Catch: java.lang.Throwable -> L17
            monitor-exit(r8)
            r1 = r7
            r3 = r9
            r4 = r10
            r6 = r11
            Vc.d r7 = r1.c(r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L4b
            Vc.a$b r8 = r1.f24113c
            r8.a(r5)
            return r7
        L4b:
            r0 = move-exception
            r7 = r0
            Vc.a$b r8 = r1.f24113c
            r8.a(r5)
            throw r7
        L53:
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L17
            throw r7
    }

    public final Vc.d c(java.nio.ByteBuffer r17, int r18, int r19, Gc.d r20, Ic.i r21) {
            r16 = this;
            r0 = r16
            java.lang.String r1 = "BufferGifDecoder"
            int r2 = p103ed.h.f57232a
            android.os.SystemClock.elapsedRealtimeNanos()
            r2 = 2
            Gc.c r3 = r20.b()     // Catch: java.lang.Throwable -> L28
            int r4 = r3.f5267c     // Catch: java.lang.Throwable -> L28
            r5 = 0
            if (r4 <= 0) goto L97
            int r4 = r3.f5266b     // Catch: java.lang.Throwable -> L28
            if (r4 == 0) goto L19
            goto L97
        L19:
            Ic.h<Ic.b> r4 = Vc.h.f24153a     // Catch: java.lang.Throwable -> L28
            r6 = r21
            java.lang.Object r4 = r6.c(r4)     // Catch: java.lang.Throwable -> L28
            Ic.b r6 = Ic.b.PREFER_RGB_565     // Catch: java.lang.Throwable -> L28
            if (r4 != r6) goto L2b
            android.graphics.Bitmap$Config r4 = android.graphics.Bitmap.Config.RGB_565     // Catch: java.lang.Throwable -> L28
            goto L2d
        L28:
            r0 = move-exception
            goto La1
        L2b:
            android.graphics.Bitmap$Config r4 = android.graphics.Bitmap.Config.ARGB_8888     // Catch: java.lang.Throwable -> L28
        L2d:
            int r6 = r3.f5271g     // Catch: java.lang.Throwable -> L28
            int r6 = r6 / r19
            int r7 = r3.f5270f     // Catch: java.lang.Throwable -> L28
            int r7 = r7 / r18
            int r6 = java.lang.Math.min(r6, r7)     // Catch: java.lang.Throwable -> L28
            if (r6 != 0) goto L3d
            r6 = 0
            goto L41
        L3d:
            int r6 = java.lang.Integer.highestOneBit(r6)     // Catch: java.lang.Throwable -> L28
        L41:
            r7 = 1
            int r6 = java.lang.Math.max(r7, r6)     // Catch: java.lang.Throwable -> L28
            android.util.Log.isLoggable(r1, r2)     // Catch: java.lang.Throwable -> L28
            Vc.a$a r7 = r0.f24114d     // Catch: java.lang.Throwable -> L28
            Vc.b r8 = r0.f24115e     // Catch: java.lang.Throwable -> L28
            r7.getClass()     // Catch: java.lang.Throwable -> L28
            Gc.e r11 = new Gc.e     // Catch: java.lang.Throwable -> L28
            r7 = r17
            r11.<init>(r8, r3, r7, r6)     // Catch: java.lang.Throwable -> L28
            r11.d(r4)     // Catch: java.lang.Throwable -> L28
            r11.b()     // Catch: java.lang.Throwable -> L28
            android.graphics.Bitmap r15 = r11.a()     // Catch: java.lang.Throwable -> L28
            if (r15 != 0) goto L6d
            boolean r0 = android.util.Log.isLoggable(r1, r2)
            if (r0 == 0) goto La0
            android.os.SystemClock.elapsedRealtimeNanos()
            return r5
        L6d:
            Qc.b r14 = Qc.b.f15819b     // Catch: java.lang.Throwable -> L28
            Vc.c r3 = new Vc.c     // Catch: java.lang.Throwable -> L28
            android.content.Context r0 = r0.f24111a     // Catch: java.lang.Throwable -> L28
            Vc.c$a r4 = new Vc.c$a     // Catch: java.lang.Throwable -> L28
            Vc.f r9 = new Vc.f     // Catch: java.lang.Throwable -> L28
            com.bumptech.glide.c r10 = com.bumptech.glide.c.a(r0)     // Catch: java.lang.Throwable -> L28
            r12 = r18
            r13 = r19
            r9.<init>(r10, r11, r12, r13, r14, r15)     // Catch: java.lang.Throwable -> L28
            r4.<init>(r9)     // Catch: java.lang.Throwable -> L28
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L28
            Vc.d r0 = new Vc.d     // Catch: java.lang.Throwable -> L28
            r0.<init>(r3)     // Catch: java.lang.Throwable -> L28
            boolean r1 = android.util.Log.isLoggable(r1, r2)
            if (r1 == 0) goto L96
            android.os.SystemClock.elapsedRealtimeNanos()
        L96:
            return r0
        L97:
            boolean r0 = android.util.Log.isLoggable(r1, r2)
            if (r0 == 0) goto La0
            android.os.SystemClock.elapsedRealtimeNanos()
        La0:
            return r5
        La1:
            boolean r1 = android.util.Log.isLoggable(r1, r2)
            if (r1 == 0) goto Laa
            android.os.SystemClock.elapsedRealtimeNanos()
        Laa:
            throw r0
    }
}
