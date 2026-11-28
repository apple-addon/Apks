package E8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class c implements Dh.e, p104ee.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Object f3263a;

    public c(p104ee.r r1) {
            r0 = this;
            r0.<init>()
            java.util.Objects.requireNonNull(r1)
            r0.f3263a = r1
            return
    }

    public /* synthetic */ c(java.lang.Object r1) {
            r0 = this;
            r0.f3263a = r1
            r0.<init>()
            return
    }

    public static E8.c a(java.lang.String r2) {
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 != 0) goto L18
            int r0 = r2.length()
            r1 = 1
            if (r0 <= r1) goto Le
            goto L18
        Le:
            r0 = 0
            char r2 = r2.charAt(r0)
            Re.A1 r2 = Re.C2007y1.e(r2)
            goto L1a
        L18:
            Re.A1 r2 = Re.A1.zza
        L1a:
            E8.c r0 = new E8.c
            r0.<init>(r2)
            return r0
    }

    @Override // Dh.e
    public void accept(java.lang.Object r8) {
            r7 = this;
            C8.h r8 = (C8.h) r8
            java.lang.String r0 = "event"
            kotlin.jvm.internal.l.g(r8, r0)
            java.lang.Object r7 = r7.f3263a
            E8.e r7 = (E8.e) r7
            r7.getClass()
            C8.h$a r0 = r8.f1945a
            java.util.Objects.toString(r0)
            C8.h$a r0 = r8.f1945a
            int[] r1 = E8.e.a.f3280a
            int r0 = r0.ordinal()
            r0 = r1[r0]
            r1 = 0
            r2 = 0
            switch(r0) {
                case 1: goto L21a;
                case 2: goto L1d2;
                case 3: goto L1a3;
                case 4: goto L18b;
                case 5: goto L187;
                case 6: goto L11b;
                case 7: goto L104;
                case 8: goto Lce;
                case 9: goto Lc1;
                case 10: goto L9d;
                case 11: goto L7b;
                case 12: goto L56;
                case 13: goto L41;
                case 14: goto L28;
                case 15: goto L219;
                default: goto L22;
            }
        L22:
            C8.h$a r7 = r8.f1945a
            java.util.Objects.toString(r7)
            return
        L28:
            com.apple.android.music.model.BaseContentItem r7 = r8.f1947c
            if (r7 == 0) goto L2f
            r7.getTitle()
        L2f:
            com.apple.android.music.model.BaseContentItem r7 = r8.f1947c
            if (r7 == 0) goto L219
            D8.f r8 = D8.f.f2775a
            D8.b r0 = new D8.b
            r0.<init>(r7, r2)
            r8.getClass()
            D8.f.b(r0)
            return
        L41:
            com.apple.android.music.model.BaseContentItem r7 = r8.f1947c
            java.util.Objects.toString(r7)
            if (r7 == 0) goto L219
            r7.getContentType()
            r7.getId()
            java.lang.Thread r7 = java.lang.Thread.currentThread()
            java.util.Objects.toString(r7)
            return
        L56:
            com.apple.android.music.model.BaseContentItem r8 = r8.f1947c
            if (r8 == 0) goto L219
            r8.getContentType()
            r8.getPersistentId()
            Xh.b r0 = r7.l
            boolean r0 = r0.p()
            if (r0 == 0) goto L219
            Xh.b r7 = r7.l
            C8.e r0 = new C8.e
            com.apple.android.music.model.BasePlaybackItem r8 = (com.apple.android.music.model.BasePlaybackItem) r8
            H8.b r8 = G.b.h(r8)
            C8.c$a r1 = C8.c.a.DOWNLOAD_PAUSED
            r0.<init>(r1, r8)
            r7.c(r0)
            return
        L7b:
            Ah.b r8 = r7.f3265H
            if (r8 != 0) goto L219
            O7.g r8 = O7.g.c()
            r8.g()
            O7.g r8 = O7.g.c()
            Xh.b r8 = r8.f14795e
            Oh.d r0 = r7.f3275h
            Kh.p r8 = r8.i(r0)
            r8.d(r7)
            O7.g r7 = O7.g.c()
            r7.e()
            return
        L9d:
            com.apple.android.music.model.BaseContentItem r8 = r8.f1947c
            if (r8 == 0) goto L219
            r8.getContentType()
            r8.getPersistentId()
            s8.g r7 = r7.f3269b
            t8.b r0 = new t8.b
            r0.<init>(r8)
            r0.getId()
            t8.d r1 = p398t8.d.COMPLETE
            r7.f(r0, r1)
            Xh.b r7 = r7.f75481i
            com.apple.android.mediaservices.utils.b r0 = new com.apple.android.mediaservices.utils.b
            r0.<init>(r8)
            r7.c(r0)
            return
        Lc1:
            s8.g r7 = r7.f3269b
            Xh.b r7 = r7.f75481i
            com.apple.android.mediaservices.utils.b r8 = new com.apple.android.mediaservices.utils.b
            r8.<init>()
            r7.c(r8)
            return
        Lce:
            com.apple.android.music.model.BaseContentItem r8 = r8.f1947c
            if (r8 == 0) goto L219
            r8.getContentType()
            r8.getPersistentId()
            s8.g r7 = r7.f3269b
            t8.b r0 = new t8.b
            r0.<init>(r8)
            t8.d r1 = p398t8.d.START
            r7.f(r0, r1)
            C8.d r7 = r7.f75473a
            t8.b r0 = new t8.b
            java.lang.String r1 = r8.getId()
            long r2 = r8.getPersistentId()
            r0.<init>(r1, r2)
            r7.getClass()
            monitor-enter(r7)
            java.util.HashMap<t8.b, java.lang.Long> r8 = r7.f1927b     // Catch: java.lang.Throwable -> L101
            java.lang.Object r8 = r8.remove(r0)     // Catch: java.lang.Throwable -> L101
            java.lang.Long r8 = (java.lang.Long) r8     // Catch: java.lang.Throwable -> L101
            monitor-exit(r7)
            return
        L101:
            r8 = move-exception
            monitor-exit(r7)
            throw r8
        L104:
            r7.f3266L = r1
            s8.g r8 = r7.f3269b
            r8.a()
            r7.e()
            w8.a r8 = new w8.a
            w8.c$a r0 = w8.c.a.CANCELALL
            r8.<init>(r0)
            Xh.b<w8.c> r7 = r7.f3277k
            r7.c(r8)
            return
        L11b:
            java.util.List<H8.b> r8 = r8.f1946b
            java.util.Iterator r8 = r8.iterator()
        L121:
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto L169
            java.lang.Object r0 = r8.next()
            H8.b r0 = (H8.b) r0
            java.util.LinkedHashMap r3 = r7.f3278x
            monitor-enter(r3)
            java.util.LinkedHashMap r4 = r7.f3278x     // Catch: java.lang.Throwable -> L144
            long r5 = r0.f6179a     // Catch: java.lang.Throwable -> L144
            java.lang.Long r5 = java.lang.Long.valueOf(r5)     // Catch: java.lang.Throwable -> L144
            java.lang.Object r4 = r4.remove(r5)     // Catch: java.lang.Throwable -> L144
            Ah.b r4 = (Ah.b) r4     // Catch: java.lang.Throwable -> L144
            if (r4 == 0) goto L146
            r4.e()     // Catch: java.lang.Throwable -> L144
            goto L146
        L144:
            r7 = move-exception
            goto L167
        L146:
            if (r4 == 0) goto L14b
            r4.dispose()     // Catch: java.lang.Throwable -> L144
        L14b:
            kotlin.Unit r4 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L144
            monitor-exit(r3)
            w8.b r3 = new w8.b
            w8.c$a r4 = w8.c.a.CANCEL
            r3.<init>(r4)
            r3.f80571b = r0
            Xh.b<w8.c> r4 = r7.f3277k
            r4.c(r3)
            s8.g r3 = r7.f3269b
            t8.b r4 = new t8.b
            r4.<init>(r0)
            r3.c(r4)
            goto L121
        L167:
            monitor-exit(r3)
            throw r7
        L169:
            G8.x r8 = r7.f3273f
            android.database.sqlite.SQLiteDatabase r0 = r8.getReadableDatabase()
            if (r0 == 0) goto L17b
            android.database.sqlite.SQLiteDatabase r8 = r8.getReadableDatabase()
            java.lang.String r0 = "SELECT * FROM  downloadable_item "
            android.database.Cursor r2 = r8.rawQuery(r0, r2)
        L17b:
            if (r2 == 0) goto L181
            int r1 = r2.getCount()
        L181:
            s8.g r7 = r7.f3269b
            r7.h(r1)
            return
        L187:
            r7.d()
            return
        L18b:
            int r8 = r7.f3266L
            if (r8 <= 0) goto L19d
            s8.a r0 = r7.f3271d
            B8.a r2 = new B8.a
            B8.a$a r3 = B8.a.EnumC0014a.SERVER_ERROR_ITEMS
            r2.<init>(r3, r8)
            r0.b(r2)
            r7.f3266L = r1
        L19d:
            s8.g r7 = r7.f3269b
            r7.d()
            return
        L1a3:
            int r0 = r8.f1948d
            if (r0 <= 0) goto L1ae
            Hh.i r0 = r7.f3267M
            if (r0 == 0) goto L1ae
            Eh.b.a(r0)
        L1ae:
            s8.g r0 = r7.f3269b
            int r8 = r8.f1948d
            if (r8 > 0) goto L1b8
            r0.d()
            goto L1cb
        L1b8:
            monitor-enter(r0)
            int r1 = r0.f75484m     // Catch: java.lang.Throwable -> L1cf
            int r1 = r1 + r8
            r0.f75484m = r1     // Catch: java.lang.Throwable -> L1cf
            Ih.e$b r8 = r0.f75475c     // Catch: java.lang.Throwable -> L1cf
            w2.b r1 = new w2.b     // Catch: java.lang.Throwable -> L1cf
            t8.d r3 = p398t8.d.SERVICE_DOWNLOAD_NUMBER_UPDATE     // Catch: java.lang.Throwable -> L1cf
            r1.<init>(r2, r3)     // Catch: java.lang.Throwable -> L1cf
            r8.c(r1)     // Catch: java.lang.Throwable -> L1cf
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1cf
        L1cb:
            r7.d()
            return
        L1cf:
            r7 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1cf
            throw r7
        L1d2:
            com.apple.android.music.model.BaseContentItem r0 = r8.f1947c
            java.util.List<H8.b> r8 = r8.f1946b
            r2 = r8
            java.util.Collection r2 = (java.util.Collection) r2
            boolean r2 = r2.isEmpty()
            if (r2 != 0) goto L219
            Hh.i r2 = r7.f3267M
            if (r2 == 0) goto L1e6
            Eh.b.a(r2)
        L1e6:
            if (r0 != 0) goto L204
            s8.g r7 = r7.f3269b
            t8.b r0 = new t8.b
            java.lang.Object r2 = r8.get(r1)
            com.apple.android.music.model.BaseContentItem r2 = (com.apple.android.music.model.BaseContentItem) r2
            r0.<init>(r2)
            t8.b r2 = new t8.b
            java.lang.Object r8 = r8.get(r1)
            com.apple.android.music.model.BaseContentItem r8 = (com.apple.android.music.model.BaseContentItem) r8
            r2.<init>(r8)
            r7.e(r0, r2)
            return
        L204:
            s8.g r7 = r7.f3269b
            t8.b r2 = new t8.b
            r2.<init>(r0)
            t8.b r0 = new t8.b
            java.lang.Object r8 = r8.get(r1)
            com.apple.android.music.model.BaseContentItem r8 = (com.apple.android.music.model.BaseContentItem) r8
            r0.<init>(r8)
            r7.e(r2, r0)
        L219:
            return
        L21a:
            v8.b r0 = r7.f3274g
            r0.f()
            java.util.LinkedHashMap r0 = r7.f3278x
            r0.size()
            r7.e()
            s8.g r0 = r7.f3269b
            int r1 = r8.f1948d
            r0.h(r1)
            int r8 = r8.f1948d
            if (r8 <= 0) goto L236
            r7.d()
            return
        L236:
            s8.g r8 = r7.f3269b
            Kh.n r8 = p522zh.i.h(r8)
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.SECONDS
            Oh.b r1 = Wh.a.f25061b
            java.lang.String r2 = "unit is null"
            java.util.Objects.requireNonNull(r0, r2)
            java.lang.String r0 = "scheduler is null"
            java.util.Objects.requireNonNull(r1, r0)
            Kh.d r0 = new Kh.d
            r0.<init>(r8, r1)
            E8.f<T> r8 = E8.f.f3283a
            Fh.a$j r1 = Fh.a.f4432e
            Hh.i r8 = r0.j(r8, r1)
            r7.f3267M = r8
            return
    }

    @Override // p104ee.a
    public void b(android.graphics.Bitmap r9) {
            r8 = this;
            ge.b r0 = p104ee.r.f57290v
            r0 = 0
            if (r9 != 0) goto L6
            goto L3c
        L6:
            int r1 = r9.getWidth()
            float r2 = (float) r1
            int r3 = r9.getHeight()
            r4 = 1091567616(0x41100000, float:9.0)
            float r4 = r4 * r2
            r5 = 1098907648(0x41800000, float:16.0)
            float r4 = r4 / r5
            r5 = 1056964608(0x3f000000, float:0.5)
            float r4 = r4 + r5
            int r4 = (int) r4
            int r5 = r4 - r3
            float r5 = (float) r5
            r6 = 1073741824(0x40000000, float:2.0)
            float r5 = r5 / r6
            float r3 = (float) r3
            float r3 = r3 + r5
            android.graphics.RectF r6 = new android.graphics.RectF
            r7 = 0
            r6.<init>(r7, r5, r2, r3)
            android.graphics.Bitmap$Config r2 = r9.getConfig()
            if (r2 != 0) goto L2f
            android.graphics.Bitmap$Config r2 = android.graphics.Bitmap.Config.ARGB_8888
        L2f:
            android.graphics.Bitmap r1 = android.graphics.Bitmap.createBitmap(r1, r4, r2)
            android.graphics.Canvas r2 = new android.graphics.Canvas
            r2.<init>(r1)
            r2.drawBitmap(r9, r0, r6, r0)
            r0 = r1
        L3c:
            java.lang.Object r8 = r8.f3263a
            ee.r r8 = (p104ee.r) r8
            r9 = 0
            r8.c(r0, r9)
            return
    }
}
