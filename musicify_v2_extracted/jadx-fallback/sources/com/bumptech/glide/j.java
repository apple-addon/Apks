package com.bumptech.glide;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j {
    public static com.bumptech.glide.h a(com.bumptech.glide.c r27, java.util.List<Yc.b> r28, Yc.a r29) {
            r0 = r27
            Lc.b r2 = r0.f52344a
            com.bumptech.glide.e r3 = r0.f52346c
            android.content.Context r4 = r3.getApplicationContext()
            com.bumptech.glide.f r3 = r3.f52374h
            com.bumptech.glide.h r5 = new com.bumptech.glide.h
            r5.<init>()
            Rc.l r6 = new Rc.l
            r6.<init>()
            Jd.c r7 = r5.f52385g
            monitor-enter(r7)
            java.lang.Object r8 = r7.f9321a     // Catch: java.lang.Throwable -> L36f
            java.util.ArrayList r8 = (java.util.ArrayList) r8     // Catch: java.lang.Throwable -> L36f
            r8.add(r6)     // Catch: java.lang.Throwable -> L36f
            monitor-exit(r7)
            Rc.q r6 = new Rc.q
            r6.<init>()
            Jd.c r8 = r5.f52385g
            monitor-enter(r8)
            java.lang.Object r7 = r8.f9321a     // Catch: java.lang.Throwable -> L36b
            java.util.ArrayList r7 = (java.util.ArrayList) r7     // Catch: java.lang.Throwable -> L36b
            r7.add(r6)     // Catch: java.lang.Throwable -> L36b
            monitor-exit(r8)
            android.content.res.Resources r6 = r4.getResources()
            java.util.ArrayList r7 = r5.e()
            Vc.a r8 = new Vc.a
            Lc.g r9 = r0.f52347d
            r8.<init>(r4, r7, r2, r9)
            Rc.D r10 = new Rc.D
            Rc.D$g r11 = new Rc.D$g
            r11.<init>()
            r10.<init>(r2, r11)
            Rc.n r11 = new Rc.n
            java.util.ArrayList r12 = r5.e()
            android.util.DisplayMetrics r13 = r6.getDisplayMetrics()
            r11.<init>(r12, r13, r2, r9)
            java.util.Map<java.lang.Class<?>, java.lang.Object> r3 = r3.f52377a
            java.lang.Class<com.bumptech.glide.d$b> r12 = com.bumptech.glide.d.b.class
            boolean r3 = r3.containsKey(r12)
            if (r3 == 0) goto L6c
            Rc.u r3 = new Rc.u
            r3.<init>()
            Rc.h r12 = new Rc.h
            r12.<init>()
            goto L76
        L6c:
            Rc.g r12 = new Rc.g
            r12.<init>(r11)
            Rc.A r3 = new Rc.A
            r3.<init>(r11, r9)
        L76:
            Tc.a$c r13 = new Tc.a$c
            Tc.a r14 = new Tc.a
            r14.<init>(r7, r9)
            r13.<init>(r14)
            java.lang.String r14 = "Animation"
            java.lang.Class<java.io.InputStream> r15 = java.io.InputStream.class
            java.lang.Class<android.graphics.drawable.Drawable> r1 = android.graphics.drawable.Drawable.class
            r5.d(r14, r15, r1, r13)
            Tc.a$b r13 = new Tc.a$b
            Tc.a r0 = new Tc.a
            r0.<init>(r7, r9)
            r13.<init>(r0)
            java.lang.Class<java.nio.ByteBuffer> r0 = java.nio.ByteBuffer.class
            r5.d(r14, r0, r1, r13)
            Tc.e r13 = new Tc.e
            r13.<init>(r4)
            r16 = r4
            Rc.c r4 = new Rc.c
            r4.<init>(r9)
            r17 = r1
            Wc.a r1 = new Wc.a
            r1.<init>()
            r18 = r1
            com.apple.android.music.library3.librarypin.j r1 = new com.apple.android.music.library3.librarypin.j
            r19 = r13
            r13 = 6
            r1.<init>(r13)
            android.content.ContentResolver r13 = r16.getContentResolver()
            r20 = r1
            Oc.c r1 = new Oc.c
            r21 = r13
            r13 = 0
            r1.<init>(r13)
            r5.a(r0, r1)
            Di.s r1 = new Di.s
            r13 = 1
            r1.<init>(r9, r13)
            r5.a(r15, r1)
            java.lang.String r1 = "Bitmap"
            java.lang.Class<android.graphics.Bitmap> r13 = android.graphics.Bitmap.class
            r5.d(r1, r0, r13, r12)
            r5.d(r1, r15, r13, r3)
            r22 = r14
            java.lang.String r14 = "robolectric"
            r23 = r7
            java.lang.String r7 = android.os.Build.FINGERPRINT
            boolean r14 = r14.equals(r7)
            r24 = r14
            java.lang.Class<android.os.ParcelFileDescriptor> r14 = android.os.ParcelFileDescriptor.class
            if (r24 != 0) goto Lf6
            r24 = r7
            Rc.w r7 = new Rc.w
            r7.<init>(r11)
            r5.d(r1, r14, r13, r7)
            goto Lf8
        Lf6:
            r24 = r7
        Lf8:
            Rc.D r7 = new Rc.D
            Rc.D$c r11 = new Rc.D$c
            r11.<init>()
            r7.<init>(r2, r11)
            java.lang.Class<android.content.res.AssetFileDescriptor> r11 = android.content.res.AssetFileDescriptor.class
            r5.d(r1, r11, r13, r7)
            r5.d(r1, r14, r13, r10)
            Oc.z$a<?> r7 = Oc.z.a.f15009a
            r5.c(r13, r13, r7)
            r25 = r11
            Rc.C r11 = new Rc.C
            r11.<init>()
            r5.d(r1, r13, r13, r11)
            r5.b(r13, r4)
            Rc.a r11 = new Rc.a
            r11.<init>(r6, r12)
            java.lang.String r12 = "BitmapDrawable"
            r26 = r1
            java.lang.Class<android.graphics.drawable.BitmapDrawable> r1 = android.graphics.drawable.BitmapDrawable.class
            r5.d(r12, r0, r1, r11)
            Rc.a r11 = new Rc.a
            r11.<init>(r6, r3)
            r5.d(r12, r15, r1, r11)
            Rc.a r3 = new Rc.a
            r3.<init>(r6, r10)
            r5.d(r12, r14, r1, r3)
            Rc.b r3 = new Rc.b
            r3.<init>(r2, r4)
            r5.b(r1, r3)
            Vc.i r3 = new Vc.i
            r4 = r23
            r3.<init>(r4, r8, r9)
            java.lang.Class<Vc.c> r4 = Vc.c.class
            r10 = r22
            r5.d(r10, r15, r4, r3)
            r5.d(r10, r0, r4, r8)
            Gj.f r3 = new Gj.f
            r8 = 6
            r3.<init>(r8)
            r5.b(r4, r3)
            java.lang.Class<Gc.a> r3 = Gc.a.class
            r5.c(r3, r3, r7)
            Vc.g r8 = new Vc.g
            r8.<init>(r2)
            r10 = r26
            r5.d(r10, r3, r13, r8)
            java.lang.String r3 = "legacy_append"
            java.lang.Class<android.net.Uri> r8 = android.net.Uri.class
            r10 = r17
            r11 = r19
            r5.d(r3, r8, r10, r11)
            Rc.y r12 = new Rc.y
            r12.<init>(r11, r2)
            r5.d(r3, r8, r13, r12)
            Sc.a$a r11 = new Sc.a$a
            r11.<init>()
            r5.h(r11)
            Oc.d$b r11 = new Oc.d$b
            r11.<init>()
            java.lang.Class<java.io.File> r12 = java.io.File.class
            r5.c(r12, r0, r11)
            Oc.g$e r11 = new Oc.g$e
            r17 = r4
            Oc.i r4 = new Oc.i
            r4.<init>()
            r11.<init>(r4)
            r5.c(r12, r15, r11)
            Uc.a r4 = new Uc.a
            r4.<init>()
            r5.d(r3, r12, r12, r4)
            Oc.g$b r4 = new Oc.g$b
            Oc.h r11 = new Oc.h
            r11.<init>()
            r4.<init>(r11)
            r5.c(r12, r14, r4)
            r5.c(r12, r12, r7)
            com.bumptech.glide.load.data.k$a r4 = new com.bumptech.glide.load.data.k$a
            r4.<init>(r9)
            r5.h(r4)
            java.lang.String r4 = "robolectric"
            r9 = r24
            boolean r4 = r4.equals(r9)
            if (r4 != 0) goto L1d1
            com.bumptech.glide.load.data.ParcelFileDescriptorRewinder$a r4 = new com.bumptech.glide.load.data.ParcelFileDescriptorRewinder$a
            r4.<init>()
            r5.h(r4)
        L1d1:
            Oc.f$c r4 = new Oc.f$c
            r9 = r16
            r4.<init>(r9)
            Oc.f$a r11 = new Oc.f$a
            r11.<init>(r9)
            r16 = r2
            Oc.f$b r2 = new Oc.f$b
            r2.<init>(r9)
            r19 = r1
            java.lang.Class r1 = java.lang.Integer.TYPE
            r5.c(r1, r15, r4)
            r22 = r13
            java.lang.Class<java.lang.Integer> r13 = java.lang.Integer.class
            r5.c(r13, r15, r4)
            r4 = r25
            r5.c(r1, r4, r11)
            r5.c(r13, r4, r11)
            r5.c(r1, r10, r2)
            r5.c(r13, r10, r2)
            Oc.x$b r2 = new Oc.x$b
            r2.<init>(r9)
            r5.c(r8, r15, r2)
            Oc.x$a r2 = new Oc.x$a
            r2.<init>(r9)
            r5.c(r8, r4, r2)
            Oc.w$c r2 = new Oc.w$c
            r2.<init>(r6)
            Oc.w$a r11 = new Oc.w$a
            r11.<init>(r6)
            r23 = r3
            Oc.w$b r3 = new Oc.w$b
            r3.<init>(r6)
            r5.c(r13, r8, r2)
            r5.c(r1, r8, r2)
            r5.c(r13, r4, r11)
            r5.c(r1, r4, r11)
            r5.c(r13, r15, r3)
            r5.c(r1, r15, r3)
            Oc.e$b r1 = new Oc.e$b
            r1.<init>()
            java.lang.Class<java.lang.String> r2 = java.lang.String.class
            r5.c(r2, r15, r1)
            Oc.e$b r1 = new Oc.e$b
            r1.<init>()
            r5.c(r8, r15, r1)
            Oc.y$c r1 = new Oc.y$c
            r1.<init>()
            r5.c(r2, r15, r1)
            Oc.y$b r1 = new Oc.y$b
            r1.<init>()
            r5.c(r2, r14, r1)
            Oc.y$a r1 = new Oc.y$a
            r1.<init>()
            r5.c(r2, r4, r1)
            Oc.a$c r1 = new Oc.a$c
            android.content.res.AssetManager r2 = r9.getAssets()
            r1.<init>(r2)
            r5.c(r8, r15, r1)
            Oc.a$b r1 = new Oc.a$b
            android.content.res.AssetManager r2 = r9.getAssets()
            r1.<init>(r2)
            r5.c(r8, r4, r1)
            Pc.c$a r1 = new Pc.c$a
            r1.<init>(r9)
            r5.c(r8, r15, r1)
            Pc.d$a r1 = new Pc.d$a
            r1.<init>(r9)
            r5.c(r8, r15, r1)
            Pc.e$c r1 = new Pc.e$c
            r1.<init>(r9, r15)
            r5.c(r8, r15, r1)
            Pc.e$b r1 = new Pc.e$b
            r1.<init>(r9, r14)
            r5.c(r8, r14, r1)
            Oc.A$d r1 = new Oc.A$d
            r2 = r21
            r1.<init>(r2)
            r5.c(r8, r15, r1)
            Oc.A$b r1 = new Oc.A$b
            r1.<init>(r2)
            r5.c(r8, r14, r1)
            Oc.A$a r1 = new Oc.A$a
            r1.<init>(r2)
            r5.c(r8, r4, r1)
            Oc.B$a r1 = new Oc.B$a
            r1.<init>()
            r5.c(r8, r15, r1)
            Pc.f$a r1 = new Pc.f$a
            r1.<init>()
            java.lang.Class<java.net.URL> r2 = java.net.URL.class
            r5.c(r2, r15, r1)
            Oc.n$a r1 = new Oc.n$a
            r1.<init>(r9)
            r5.c(r8, r12, r1)
            Pc.b$a r1 = new Pc.b$a
            r1.<init>()
            java.lang.Class<Oc.j> r2 = Oc.j.class
            r5.c(r2, r15, r1)
            Oc.b$a r1 = new Oc.b$a
            r1.<init>()
            java.lang.Class<byte[]> r2 = byte[].class
            r5.c(r2, r0, r1)
            Oc.b$d r0 = new Oc.b$d
            r0.<init>()
            r5.c(r2, r15, r0)
            r5.c(r8, r8, r7)
            r5.c(r10, r10, r7)
            Tc.f r0 = new Tc.f
            r0.<init>()
            r1 = r23
            r5.d(r1, r10, r10, r0)
            G8.b r0 = new G8.b
            r0.<init>(r6)
            r3 = r19
            r1 = r22
            r5.i(r1, r3, r0)
            r0 = r18
            r5.i(r1, r2, r0)
            Wc.b r4 = new Wc.b
            r7 = r16
            r8 = r20
            r4.<init>(r7, r0, r8)
            r5.i(r10, r2, r4)
            r0 = r17
            r5.i(r0, r2, r8)
            Rc.D r0 = new Rc.D
            Rc.D$d r2 = new Rc.D$d
            r2.<init>()
            r0.<init>(r7, r2)
            java.lang.Class<java.nio.ByteBuffer> r2 = java.nio.ByteBuffer.class
            java.lang.String r4 = "legacy_append"
            r5.d(r4, r2, r1, r0)
            Rc.a r1 = new Rc.a
            r1.<init>(r6, r0)
            java.lang.Class<java.nio.ByteBuffer> r0 = java.nio.ByteBuffer.class
            java.lang.String r2 = "legacy_append"
            r5.d(r2, r0, r3, r1)
            java.util.Iterator r0 = r28.iterator()
        L338:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L35f
            java.lang.Object r1 = r0.next()
            Yc.b r1 = (Yc.b) r1
            r2 = r27
            r1.a(r9, r2, r5)     // Catch: java.lang.AbstractMethodError -> L34a
            goto L338
        L34a:
            r0 = move-exception
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.Class r1 = r1.getClass()
            java.lang.String r1 = r1.getName()
            java.lang.String r3 = "Attempting to register a Glide v3 module. If you see this, you or one of your dependencies may be including Glide v3 even though you're using Glide v4. You'll need to find and remove (or update) the offending dependency. The v3 module name is: "
            java.lang.String r1 = r3.concat(r1)
            r2.<init>(r1, r0)
            throw r2
        L35f:
            r2 = r27
            if (r29 == 0) goto L368
            r1 = r29
            r1.a(r9, r2, r5)
        L368:
            return r5
        L369:
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L36b
            throw r0
        L36b:
            r0 = move-exception
            goto L369
        L36d:
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L36f
            throw r0
        L36f:
            r0 = move-exception
            goto L36d
    }
}
