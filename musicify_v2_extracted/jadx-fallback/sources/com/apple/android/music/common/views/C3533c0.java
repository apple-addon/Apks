package com.apple.android.music.common.views;

/* JADX INFO: renamed from: com.apple.android.music.common.views.c0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3533c0 extends com.apple.android.music.common.views.H {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.Set<p037bd.g<android.graphics.Bitmap>> f42566b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public android.graphics.Bitmap f42567c;

    /* JADX INFO: renamed from: com.apple.android.music.common.views.c0$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends p037bd.g<android.graphics.Bitmap> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f42568b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f42569c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final android.graphics.Canvas f42570d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.views.C3533c0 f42571e;

        /* JADX INFO: renamed from: com.apple.android.music.common.views.c0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public class RunnableC0511a implements java.lang.Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.common.views.C3533c0.a f42572a;

            public RunnableC0511a(com.apple.android.music.common.views.C3533c0.a r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f42572a = r1
                    return
            }

            @Override // java.lang.Runnable
            public final void run() {
                    r0 = this;
                    com.apple.android.music.common.views.c0$a r0 = r0.f42572a
                    com.apple.android.music.common.views.c0 r0 = r0.f42571e
                    android.view.View r0 = r0.f42341a
                    r0.c()
                    return
            }
        }

        public a(com.apple.android.music.common.views.C3533c0 r1, android.graphics.Canvas r2, int r3, int r4) {
                r0 = this;
                r0.f42571e = r1
                r0.<init>()
                r0.f42570d = r2
                r0.f42568b = r3
                r0.f42569c = r4
                return
        }

        @Override // p037bd.i
        public final void d(java.lang.Object r6) {
                r5 = this;
                android.graphics.Bitmap r6 = (android.graphics.Bitmap) r6
                com.apple.android.music.common.views.c0 r0 = r5.f42571e
                java.util.Set<bd.g<android.graphics.Bitmap>> r0 = r0.f42566b
                monitor-enter(r0)
                com.apple.android.music.common.views.c0 r1 = r5.f42571e     // Catch: java.lang.Throwable -> L48
                java.util.Set<bd.g<android.graphics.Bitmap>> r1 = r1.f42566b     // Catch: java.lang.Throwable -> L48
                boolean r1 = r1.isEmpty()     // Catch: java.lang.Throwable -> L48
                if (r1 != 0) goto L5b
                int r1 = r5.f42568b     // Catch: java.lang.Throwable -> L48
                int r2 = r1 % 2
                int r1 = r1 / 2
                int r3 = r5.f42569c     // Catch: java.lang.Throwable -> L48
                int r2 = r2 * r3
                float r2 = (float) r2     // Catch: java.lang.Throwable -> L48
                int r1 = r1 * r3
                float r1 = (float) r1     // Catch: java.lang.Throwable -> L48
                android.graphics.Canvas r3 = r5.f42570d     // Catch: java.lang.Throwable -> L48
                r4 = 0
                r3.drawBitmap(r6, r2, r1, r4)     // Catch: java.lang.Throwable -> L48
                com.apple.android.music.common.views.c0 r6 = r5.f42571e     // Catch: java.lang.Throwable -> L48
                java.util.Set<bd.g<android.graphics.Bitmap>> r6 = r6.f42566b     // Catch: java.lang.Throwable -> L48
                r6.remove(r5)     // Catch: java.lang.Throwable -> L48
                com.apple.android.music.common.views.c0 r6 = r5.f42571e     // Catch: java.lang.Throwable -> L48
                java.util.Set<bd.g<android.graphics.Bitmap>> r6 = r6.f42566b     // Catch: java.lang.Throwable -> L48
                boolean r6 = r6.isEmpty()     // Catch: java.lang.Throwable -> L48
                if (r6 == 0) goto L5b
                android.os.Looper r6 = android.os.Looper.myLooper()     // Catch: java.lang.Throwable -> L48
                android.os.Looper r1 = android.os.Looper.getMainLooper()     // Catch: java.lang.Throwable -> L48
                if (r6 != r1) goto L4a
                com.apple.android.music.common.views.c0 r5 = r5.f42571e     // Catch: java.lang.Throwable -> L48
                android.view.View r6 = r5.f42341a     // Catch: java.lang.Throwable -> L48
                android.graphics.Bitmap r5 = r5.f42567c     // Catch: java.lang.Throwable -> L48
                r6.d(r5)     // Catch: java.lang.Throwable -> L48
                goto L5b
            L48:
                r5 = move-exception
                goto L5d
            L4a:
                android.os.Handler r6 = new android.os.Handler     // Catch: java.lang.Throwable -> L48
                android.os.Looper r1 = android.os.Looper.getMainLooper()     // Catch: java.lang.Throwable -> L48
                r6.<init>(r1)     // Catch: java.lang.Throwable -> L48
                com.apple.android.music.common.views.d0 r1 = new com.apple.android.music.common.views.d0     // Catch: java.lang.Throwable -> L48
                r1.<init>(r5)     // Catch: java.lang.Throwable -> L48
                r6.post(r1)     // Catch: java.lang.Throwable -> L48
            L5b:
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L48
                return
            L5d:
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L48
                throw r5
        }

        @Override // p037bd.a, p037bd.i
        public final void g(android.graphics.drawable.Drawable r1) {
                r0 = this;
                android.graphics.Canvas r0 = r0.f42570d
                r1 = 0
                r0.drawColor(r1)
                return
        }

        @Override // p037bd.a, p037bd.i
        public final void i(android.graphics.drawable.Drawable r3) {
                r2 = this;
                com.apple.android.music.common.views.c0 r3 = r2.f42571e
                java.util.Set<bd.g<android.graphics.Bitmap>> r3 = r3.f42566b
                monitor-enter(r3)
                com.apple.android.music.common.views.c0 r0 = r2.f42571e     // Catch: java.lang.Throwable -> L32
                java.util.Set<bd.g<android.graphics.Bitmap>> r0 = r0.f42566b     // Catch: java.lang.Throwable -> L32
                boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L32
                if (r0 != 0) goto L45
                com.apple.android.music.common.views.c0 r0 = r2.f42571e     // Catch: java.lang.Throwable -> L32
                java.util.Set<bd.g<android.graphics.Bitmap>> r0 = r0.f42566b     // Catch: java.lang.Throwable -> L32
                r0.remove(r2)     // Catch: java.lang.Throwable -> L32
                com.apple.android.music.common.views.c0 r0 = r2.f42571e     // Catch: java.lang.Throwable -> L32
                java.util.Set<bd.g<android.graphics.Bitmap>> r0 = r0.f42566b     // Catch: java.lang.Throwable -> L32
                boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L32
                if (r0 == 0) goto L45
                android.os.Looper r0 = android.os.Looper.myLooper()     // Catch: java.lang.Throwable -> L32
                android.os.Looper r1 = android.os.Looper.getMainLooper()     // Catch: java.lang.Throwable -> L32
                if (r0 != r1) goto L34
                com.apple.android.music.common.views.c0 r2 = r2.f42571e     // Catch: java.lang.Throwable -> L32
                android.view.View r2 = r2.f42341a     // Catch: java.lang.Throwable -> L32
                r2.c()     // Catch: java.lang.Throwable -> L32
                goto L45
            L32:
                r2 = move-exception
                goto L47
            L34:
                android.os.Handler r0 = new android.os.Handler     // Catch: java.lang.Throwable -> L32
                android.os.Looper r1 = android.os.Looper.getMainLooper()     // Catch: java.lang.Throwable -> L32
                r0.<init>(r1)     // Catch: java.lang.Throwable -> L32
                com.apple.android.music.common.views.c0$a$a r1 = new com.apple.android.music.common.views.c0$a$a     // Catch: java.lang.Throwable -> L32
                r1.<init>(r2)     // Catch: java.lang.Throwable -> L32
                r0.post(r1)     // Catch: java.lang.Throwable -> L32
            L45:
                monitor-exit(r3)     // Catch: java.lang.Throwable -> L32
                return
            L47:
                monitor-exit(r3)     // Catch: java.lang.Throwable -> L32
                throw r2
        }
    }

    public C3533c0(com.apple.android.music.common.CustomImageView r1) {
            r0 = this;
            r0.<init>(r1)
            java.util.HashSet r1 = new java.util.HashSet
            r1.<init>()
            java.util.Set r1 = java.util.Collections.synchronizedSet(r1)
            r0.f42566b = r1
            return
    }

    @Override // com.apple.android.music.common.views.H, com.apple.android.music.common.views.InterfaceC3539f0
    public final void b(android.widget.ImageView r9, int r10, int r11, java.lang.String... r12) {
            r8 = this;
            r8.e()
            if (r10 <= 0) goto L9
            if (r11 <= 0) goto L9
            if (r12 != 0) goto Lb
        L9:
            r1 = r8
            goto L48
        Lb:
            int r0 = r12.length
            r1 = 4
            int r0 = java.lang.Math.min(r0, r1)
            java.lang.String[] r5 = new java.lang.String[r0]
            r1 = 0
            r2 = r1
            r6 = r2
        L16:
            if (r2 >= r0) goto L38
            r3 = r12[r2]
            if (r3 == 0) goto L35
            boolean r4 = r3.isEmpty()
            if (r4 != 0) goto L35
            r4 = r1
        L23:
            if (r4 >= r6) goto L31
            r7 = r5[r4]
            boolean r7 = r7.equals(r3)
            if (r7 == 0) goto L2e
            goto L35
        L2e:
            int r4 = r4 + 1
            goto L23
        L31:
            r5[r6] = r3
            int r6 = r6 + 1
        L35:
            int r2 = r2 + 1
            goto L16
        L38:
            java.util.Set<bd.g<android.graphics.Bitmap>> r12 = r8.f42566b
            monitor-enter(r12)
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r11
            r1.f(r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L44
            monitor-exit(r12)     // Catch: java.lang.Throwable -> L44
            return
        L44:
            r0 = move-exception
            r8 = r0
            monitor-exit(r12)     // Catch: java.lang.Throwable -> L44
            throw r8
        L48:
            android.view.View r8 = r1.f42341a
            r8.c()
            return
    }

    public final void e() {
            r5 = this;
            java.util.Set<bd.g<android.graphics.Bitmap>> r0 = r5.f42566b
            monitor-enter(r0)
            java.util.Set<bd.g<android.graphics.Bitmap>> r1 = r5.f42566b     // Catch: java.lang.Throwable -> L27
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> L27
        L9:
            boolean r2 = r1.hasNext()     // Catch: java.lang.Throwable -> L27
            if (r2 == 0) goto L29
            java.lang.Object r2 = r1.next()     // Catch: java.lang.Throwable -> L27
            bd.g r2 = (p037bd.g) r2     // Catch: java.lang.Throwable -> L27
            com.apple.android.music.AppleMusicApplication r3 = com.apple.android.music.AppleMusicApplication.f37873Q     // Catch: java.lang.Throwable -> L27
            android.content.Context r3 = com.apple.android.music.AppleMusicApplication.a.a()     // Catch: java.lang.Throwable -> L27
            Xc.i r4 = com.bumptech.glide.c.b(r3)     // Catch: java.lang.Throwable -> L27
            com.bumptech.glide.l r3 = r4.c(r3)     // Catch: java.lang.Throwable -> L27
            r3.n(r2)     // Catch: java.lang.Throwable -> L27
            goto L9
        L27:
            r5 = move-exception
            goto L37
        L29:
            java.util.Set<bd.g<android.graphics.Bitmap>> r1 = r5.f42566b     // Catch: java.lang.Throwable -> L27
            r1.clear()     // Catch: java.lang.Throwable -> L27
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L27
            android.graphics.Bitmap r0 = r5.f42567c
            if (r0 == 0) goto L36
            r0 = 0
            r5.f42567c = r0
        L36:
            return
        L37:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L27
            throw r5
    }

    public final void f(android.widget.ImageView r10, int r11, int r12, java.lang.String[] r13, int r14) {
            r9 = this;
            android.graphics.Bitmap r0 = r9.f42567c
            if (r0 != 0) goto L10
            if (r11 <= 0) goto L10
            if (r12 <= 0) goto L10
            android.graphics.Bitmap$Config r0 = android.graphics.Bitmap.Config.ARGB_8888
            android.graphics.Bitmap r12 = android.graphics.Bitmap.createBitmap(r11, r12, r0)
            r9.f42567c = r12
        L10:
            int r11 = r11 / 2
            android.graphics.Canvas r12 = new android.graphics.Canvas
            android.graphics.Bitmap r0 = r9.f42567c
            r12.<init>(r0)
            ad.h r0 = new ad.h
            r0.<init>()
            ad.a r0 = r0.t(r11, r11)
            ad.h r0 = (p015ad.h) r0
            ad.a r0 = r0.c()
            ad.h r0 = (p015ad.h) r0
            r1 = 0
            r2 = 4
            r3 = r1
            r4 = r2
        L2e:
            java.util.Set<bd.g<android.graphics.Bitmap>> r5 = r9.f42566b
            if (r3 >= r14) goto L51
            r6 = r13[r3]
            if (r6 == 0) goto L4e
            com.apple.android.music.common.views.c0$a r6 = new com.apple.android.music.common.views.c0$a
            r6.<init>(r9, r12, r3, r11)
            r5.add(r6)
            i7.e$c r5 = new i7.e$c
            r7 = r13[r3]
            r5.<init>(r7, r11, r11, r6)
            r5.f59706g = r10
            r5.f59703d = r0
            p179i7.e.f(r5)
            int r4 = r4 + (-1)
        L4e:
            int r3 = r3 + 1
            goto L2e
        L51:
            r3 = 3
        L52:
            int r6 = 4 - r4
            if (r3 < r6) goto L79
            r6 = r13[r1]
            if (r6 == 0) goto L76
            com.apple.android.music.common.views.c0$a r6 = new com.apple.android.music.common.views.c0$a
            r6.<init>(r9, r12, r3, r11)
            r5.add(r6)
            i7.e$c r7 = new i7.e$c
            r8 = r13[r3]
            r7.<init>(r8, r11, r11, r6)
            r7.f59706g = r10
            r7.f59703d = r0
            p179i7.e.f(r7)
            int r6 = r14 + (-1)
            if (r1 >= r6) goto L76
            int r1 = r1 + 1
        L76:
            int r3 = r3 + (-1)
            goto L52
        L79:
            return
    }
}
