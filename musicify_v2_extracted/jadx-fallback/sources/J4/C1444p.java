package J4;

/* JADX INFO: renamed from: J4.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1444p implements J4.C1382c2.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Tf.r<java.lang.Integer> f8907h = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.content.Context f8908a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f8909b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final android.app.NotificationManager f8910c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public J4.C1444p.b f8911d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f8912e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public C3.InterfaceC0989g f8913f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public J4.C1389e f8914g;

    /* JADX INFO: renamed from: J4.p$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.content.Context f8915a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final F9.g f8916b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f8917c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f8918d;

        public a(android.content.Context r2) {
                r1 = this;
                r1.<init>()
                r1.f8915a = r2
                F9.g r2 = new F9.g
                r0 = 8
                r2.<init>(r0)
                r1.f8916b = r2
                Tf.r<java.lang.Integer> r2 = J4.C1444p.f8907h
                r2 = 2132018186(0x7f14040a, float:1.9674672E38)
                r1.f8917c = r2
                return
        }
    }

    /* JADX INFO: renamed from: J4.p$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b implements Zf.l<android.graphics.Bitmap> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p215k2.m f8919a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final J4.C1417j2 f8920b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f8921c;

        public b(p215k2.m r1, J4.C1417j2 r2) {
                r0 = this;
                r0.<init>()
                r0.f8919a = r1
                r0.f8920b = r2
                return
        }

        @Override // Zf.l
        public final void a(java.lang.Throwable r2) {
                r1 = this;
                boolean r1 = r1.f8921c
                if (r1 != 0) goto L19
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r0 = "Failed to load bitmap: "
                r1.<init>(r0)
                java.lang.String r2 = r2.getMessage()
                r1.append(r2)
                java.lang.String r1 = r1.toString()
                C3.C1005x.g(r1)
            L19:
                return
        }

        @Override // Zf.l
        public final void onSuccess(android.graphics.Bitmap r4) {
                r3 = this;
                android.graphics.Bitmap r4 = (android.graphics.Bitmap) r4
                boolean r0 = r3.f8921c
                if (r0 != 0) goto L26
                k2.m r0 = r3.f8919a
                r0.e(r4)
                J4.c2 r4 = new J4.c2
                android.app.Notification r0 = r0.a()
                r4.<init>(r0)
                J4.j2 r3 = r3.f8920b
                J4.o2 r0 = r3.f8644a
                J4.m2 r1 = new J4.m2
                int r2 = r3.f8645b
                J4.q2 r3 = r3.f8646c
                r1.<init>(r0, r2, r3, r4)
                J4.e2 r3 = r0.f8884e
                r3.execute(r1)
            L26:
                return
        }
    }

    static {
            J4.o r0 = new J4.o
            r0.<init>()
            Tf.r r0 = Tf.s.a(r0)
            J4.C1444p.f8907h = r0
            return
    }

    public C1444p(J4.C1444p.a r2) {
            r1 = this;
            F9.g r0 = r2.f8916b
            r1.<init>()
            android.content.Context r0 = r2.f8915a
            r1.f8908a = r0
            int r2 = r2.f8917c
            r1.f8909b = r2
            java.lang.String r2 = "notification"
            java.lang.Object r2 = r0.getSystemService(r2)
            android.app.NotificationManager r2 = (android.app.NotificationManager) r2
            r2.getClass()
            r1.f8910c = r2
            r2 = 2131232485(0x7f0806e5, float:1.808108E38)
            r1.f8912e = r2
            return
    }

    public final J4.C1382c2 a(J4.C1452q2 r28, Uf.E r29, J4.C1434n r30, J4.C1417j2 r31) {
            r27 = this;
            r1 = r27
            r0 = r28
            r2 = r30
            r3 = 1
            android.content.Context r4 = r1.f8908a
            int r5 = r1.f8909b
            java.lang.String r5 = r4.getString(r5)
            int r6 = C3.d0.f1720a
            android.app.NotificationManager r6 = r1.f8910c
            java.lang.String r7 = "default_channel_id"
            android.app.NotificationChannel r8 = r6.getNotificationChannel(r7)
            r9 = 2
            if (r8 == 0) goto L1d
            goto L25
        L1d:
            android.app.NotificationChannel r8 = new android.app.NotificationChannel
            r8.<init>(r7, r5, r9)
            r6.createNotificationChannel(r8)
        L25:
            z3.F r5 = r0.c()
            k2.m r6 = new k2.m
            r6.<init>(r4, r7)
            java.util.ArrayList<k2.j> r7 = r6.f61786b
            android.app.Notification r8 = r6.w
            J4.j4 r10 = new J4.j4
            r10.<init>(r0)
            z3.F$a r11 = r5.L()
            J4.G2 r12 = r0.f8937a
            boolean r13 = r12.f8091p
            boolean r13 = C3.d0.X(r5, r13)
            r14 = 9
            r15 = r29
            Uf.l0 r15 = J4.C1394f.j(r15, r3, r3, r14)
            boolean r16 = J4.C1394f.c(r9, r15)
            r9 = 3
            boolean r17 = J4.C1394f.c(r9, r15)
            Uf.E$a r9 = new Uf.E$a
            r9.<init>()
            r14 = 0
            if (r16 == 0) goto L69
            java.lang.Object r16 = r15.get(r14)
            r14 = r16
            J4.f r14 = (J4.C1394f) r14
            r9.c(r14)
            r14 = r3
            goto L95
        L69:
            r14 = 7
            r3 = 6
            int[] r14 = new int[]{r14, r3}
            z3.q r3 = r11.f86459a
            boolean r3 = r3.a(r14)
            if (r3 == 0) goto L93
            J4.f$a r3 = new J4.f$a
            r14 = 57413(0xe045, float:8.0453E-41)
            r3.<init>(r14)
            r14 = 6
            r3.c(r14)
            r14 = 2132018900(0x7f1406d4, float:1.967612E38)
            java.lang.String r14 = r4.getString(r14)
            r3.f8558f = r14
            J4.f r3 = r3.a()
            r9.c(r3)
        L93:
            r3 = 0
            r14 = 1
        L95:
            boolean r16 = r11.a(r14)
            if (r16 == 0) goto Ld5
            if (r13 != 0) goto Lb9
            J4.f$a r13 = new J4.f$a
            r0 = 57396(0xe034, float:8.0429E-41)
            r13.<init>(r0)
            r13.c(r14)
            r0 = 2132018895(0x7f1406cf, float:1.967611E38)
            java.lang.String r0 = r4.getString(r0)
            r13.f8558f = r0
            J4.f r0 = r13.a()
            r9.c(r0)
            goto Ld5
        Lb9:
            J4.f$a r0 = new J4.f$a
            r13 = 57399(0xe037, float:8.0433E-41)
            r0.<init>(r13)
            r14 = 1
            r0.c(r14)
            r13 = 2132018896(0x7f1406d0, float:1.9676112E38)
            java.lang.String r13 = r4.getString(r13)
            r0.f8558f = r13
            J4.f r0 = r0.a()
            r9.c(r0)
        Ld5:
            r13 = 8
            if (r17 == 0) goto Le8
            r16 = 1
            int r0 = r3 + 1
            java.lang.Object r3 = r15.get(r3)
            J4.f r3 = (J4.C1394f) r3
            r9.c(r3)
            r3 = r0
            goto L111
        Le8:
            r0 = 9
            int[] r0 = new int[]{r0, r13}
            z3.q r11 = r11.f86459a
            boolean r0 = r11.a(r0)
            if (r0 == 0) goto L111
            J4.f$a r0 = new J4.f$a
            r11 = 57412(0xe044, float:8.0451E-41)
            r0.<init>(r11)
            r0.c(r13)
            r11 = 2132018899(0x7f1406d3, float:1.9676118E38)
            java.lang.String r11 = r4.getString(r11)
            r0.f8558f = r11
            J4.f r0 = r0.a()
            r9.c(r0)
        L111:
            int r0 = r15.f22822d
            if (r3 >= r0) goto L123
            java.lang.Object r0 = r15.get(r3)
            J4.f r0 = (J4.C1394f) r0
            r9.c(r0)
            r16 = 1
            int r3 = r3 + 1
            goto L111
        L123:
            Uf.l0 r0 = r9.g()
            r3 = 3
            int[] r9 = new int[r3]
            int[] r11 = new int[r3]
            r3 = -1
            java.util.Arrays.fill(r9, r3)
            java.util.Arrays.fill(r11, r3)
            r14 = 0
            r15 = 0
        L135:
            int r13 = r0.f22822d
            java.lang.String r3 = r12.f8085i
            if (r15 >= r13) goto L270
            java.lang.Object r13 = r0.get(r15)
            J4.f r13 = (J4.C1394f) r13
            r18 = r0
            J4.r4 r0 = r13.f8543a
            r19 = r11
            java.lang.CharSequence r11 = r13.f8548f
            r20 = r14
            int r14 = r13.f8546d
            if (r0 == 0) goto L1c7
            r2.getClass()
            r21 = r15
            int r15 = r0.f8989a
            if (r15 != 0) goto L15b
            r22 = 1
            goto L15d
        L15b:
            r22 = 0
        L15d:
            F3.m.n(r22)
            r22 = r15
            k2.j r15 = new k2.j
            r23 = r3
            java.lang.Object r3 = r2.f8827a
            J4.k3 r3 = (J4.AbstractServiceC1423k3) r3
            androidx.core.graphics.drawable.IconCompat r14 = androidx.core.graphics.drawable.IconCompat.b(r3, r14)
            r24 = r8
            java.lang.Class r8 = r3.getClass()
            if (r22 != 0) goto L179
            r25 = 1
            goto L17b
        L179:
            r25 = 0
        L17b:
            F3.m.n(r25)
            java.util.concurrent.ThreadLocalRandom r25 = java.util.concurrent.ThreadLocalRandom.current()
            int r1 = r25.nextInt()
            if (r22 != 0) goto L18b
            r22 = 1
            goto L18d
        L18b:
            r22 = 0
        L18d:
            F3.m.n(r22)
            r22 = r6
            android.content.Intent r6 = new android.content.Intent
            r25 = r5
            java.lang.String r5 = "androidx.media3.session.CUSTOM_NOTIFICATION_ACTION"
            r6.<init>(r5)
            android.net.Uri r5 = J4.G2.d(r23)
            r6.setData(r5)
            android.content.ComponentName r5 = new android.content.ComponentName
            r5.<init>(r3, r8)
            r6.setComponent(r5)
            java.lang.String r5 = "androidx.media3.session.EXTRAS_KEY_CUSTOM_NOTIFICATION_ACTION"
            java.lang.String r8 = r0.f8990b
            r6.putExtra(r5, r8)
            java.lang.String r5 = "androidx.media3.session.EXTRAS_KEY_CUSTOM_NOTIFICATION_ACTION_EXTRAS"
            android.os.Bundle r0 = r0.f8991c
            r6.putExtra(r5, r0)
            r5 = 201326592(0xc000000, float:9.8607613E-32)
            android.app.PendingIntent r0 = android.app.PendingIntent.getService(r3, r1, r6, r5)
            r15.<init>(r14, r11, r0)
            r7.add(r15)
            r26 = r4
            goto L221
        L1c7:
            r25 = r5
            r22 = r6
            r24 = r8
            r21 = r15
            int r0 = r13.f8544b
            r1 = -1
            if (r0 == r1) goto L1d6
            r1 = 1
            goto L1d7
        L1d6:
            r1 = 0
        L1d7:
            F3.m.y(r1)
            androidx.core.graphics.drawable.IconCompat r1 = androidx.core.graphics.drawable.IconCompat.b(r4, r14)
            k2.j r3 = new k2.j
            java.lang.Object r5 = r2.f8827a
            J4.k3 r5 = (J4.AbstractServiceC1423k3) r5
            java.lang.Class r6 = r5.getClass()
            int r8 = J4.l4.c(r0)
            boolean r14 = J4.l4.b(r8)
            F3.m.n(r14)
            android.os.Bundle r14 = android.os.Bundle.EMPTY
            z3.F r15 = r28.c()
            boolean r15 = r15.getPlayWhenReady()
            r26 = r4
            java.lang.String r4 = r12.f8085i
            if (r15 != 0) goto L211
            r15 = 1
            if (r0 != r15) goto L211
            android.content.Intent r0 = J4.l4.a(r5, r8, r14, r4, r6)
            r15 = 201326592(0xc000000, float:9.8607613E-32)
            android.app.PendingIntent r0 = android.app.PendingIntent.getForegroundService(r5, r8, r0, r15)
            goto L21b
        L211:
            r15 = 201326592(0xc000000, float:9.8607613E-32)
            android.content.Intent r0 = J4.l4.a(r5, r8, r14, r4, r6)
            android.app.PendingIntent r0 = android.app.PendingIntent.getService(r5, r8, r0, r15)
        L21b:
            r3.<init>(r1, r11, r0)
            r7.add(r3)
        L221:
            android.os.Bundle r0 = r13.f8549g
            java.lang.String r1 = "androidx.media3.session.command.COMPACT_VIEW_INDEX"
            r3 = -1
            int r0 = r0.getInt(r1, r3)
            if (r0 < 0) goto L236
            r3 = 3
            if (r0 >= r3) goto L236
            r9[r0] = r21
            r3 = 3
            r14 = 1
            r16 = 1
            goto L25b
        L236:
            Yf.a r0 = r13.f8550h
            r1 = 0
            int r3 = r0.a(r1)
            r4 = 2
            if (r3 != r4) goto L245
            r19[r1] = r21
            r3 = 3
            r14 = 1
            goto L259
        L245:
            int r3 = r0.a(r1)
            r14 = 1
            if (r3 != r14) goto L250
            r19[r14] = r21
            r3 = 3
            goto L259
        L250:
            int r0 = r0.a(r1)
            r3 = 3
            if (r0 != r3) goto L259
            r19[r4] = r21
        L259:
            r16 = r20
        L25b:
            int r15 = r21 + 1
            r1 = r27
            r14 = r16
            r0 = r18
            r11 = r19
            r6 = r22
            r8 = r24
            r5 = r25
            r4 = r26
            r3 = -1
            goto L135
        L270:
            r23 = r3
            r25 = r5
            r22 = r6
            r24 = r8
            r19 = r11
            r20 = r14
            r3 = 3
            r14 = 1
            if (r20 != 0) goto L290
            r0 = 0
            r1 = 0
        L282:
            if (r1 >= r3) goto L290
            r3 = r19[r1]
            r4 = -1
            if (r3 != r4) goto L28a
            goto L28d
        L28a:
            r9[r0] = r3
            int r0 = r0 + r14
        L28d:
            int r1 = r1 + r14
            r3 = 3
            goto L282
        L290:
            r1 = 0
            r3 = 3
        L292:
            if (r1 >= r3) goto L2a0
            r0 = r9[r1]
            r4 = -1
            if (r0 != r4) goto L29e
            int[] r9 = java.util.Arrays.copyOf(r9, r1)
            goto L2a0
        L29e:
            int r1 = r1 + r14
            goto L292
        L2a0:
            r10.f8650c = r9
            r0 = 18
            r1 = r25
            boolean r0 = r1.h(r0)
            if (r0 == 0) goto L33f
            z3.y r0 = r1.i0()
            java.lang.CharSequence r3 = r0.f87169a
            java.lang.CharSequence r3 = p215k2.m.b(r3)
            r4 = r22
            r4.f61789e = r3
            java.lang.CharSequence r3 = r0.f87170b
            r4.c(r3)
            r3 = r27
            J4.e r5 = r3.f8914g
            C3.g r6 = r12.f8088m
            if (r5 == 0) goto L2cf
            C3.g r5 = r3.f8913f
            boolean r5 = r6.equals(r5)
            if (r5 != 0) goto L2e9
        L2cf:
            r3.f8913f = r6
            J4.e r5 = new J4.e
            J4.z4 r7 = new J4.z4
            Tf.r<java.lang.Integer> r8 = J4.C1444p.f8907h
            java.lang.Object r8 = r8.get()
            java.lang.Integer r8 = (java.lang.Integer) r8
            int r8 = r8.intValue()
            r7.<init>(r6, r8)
            r5.<init>(r7)
            r3.f8914g = r5
        L2e9:
            J4.e r5 = r3.f8914g
            Zf.q r0 = r5.a(r0)
            if (r0 == 0) goto L343
            J4.p$b r5 = r3.f8911d
            if (r5 == 0) goto L2f8
            r14 = 1
            r5.f8921c = r14
        L2f8:
            boolean r5 = r0.isDone()
            if (r5 == 0) goto L31f
            java.lang.Object r0 = Zf.m.i1(r0)     // Catch: java.lang.Throwable -> L308
            android.graphics.Bitmap r0 = (android.graphics.Bitmap) r0     // Catch: java.lang.Throwable -> L308
            r4.e(r0)     // Catch: java.lang.Throwable -> L308
            goto L343
        L308:
            r0 = move-exception
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "Failed to load bitmap: "
            r5.<init>(r6)
            java.lang.String r0 = r0.getMessage()
            r5.append(r0)
            java.lang.String r0 = r5.toString()
            C3.C1005x.g(r0)
            goto L343
        L31f:
            J4.p$b r5 = new J4.p$b
            r6 = r31
            r5.<init>(r4, r6)
            r3.f8911d = r5
            J4.G2 r6 = r28.b()
            android.os.Handler r6 = r6.l
            java.util.Objects.requireNonNull(r6)
            K3.A r7 = new K3.A
            r7.<init>(r6)
            Zf.m$a r6 = new Zf.m$a
            r6.<init>(r0, r5)
            r0.o(r6, r7)
            goto L343
        L33f:
            r3 = r27
            r4 = r22
        L343:
            boolean r0 = r1.isPlaying()
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r0 == 0) goto L370
            boolean r0 = r1.isPlayingAd()
            if (r0 != 0) goto L370
            boolean r0 = r1.i()
            if (r0 != 0) goto L370
            z3.E r0 = r1.getPlaybackParameters()
            float r0 = r0.f86454a
            r7 = 1065353216(0x3f800000, float:1.0)
            int r0 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r0 != 0) goto L370
            long r7 = java.lang.System.currentTimeMillis()
            long r0 = r1.getContentPosition()
            long r7 = r7 - r0
            goto L371
        L370:
            r7 = r5
        L371:
            int r0 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r0 == 0) goto L377
            r0 = 1
            goto L378
        L377:
            r0 = 0
        L378:
            if (r0 == 0) goto L37d
        L37a:
            r1 = r24
            goto L380
        L37d:
            r7 = 0
            goto L37a
        L380:
            r1.when = r7
            r4.f61795k = r0
            r4.l = r0
            int r0 = android.os.Build.VERSION.SDK_INT
            r5 = 31
            if (r0 < r5) goto L38f
            r14 = 1
            r4.f61804u = r14
        L38f:
            android.app.PendingIntent r0 = r12.f8096u
            r4.f61791g = r0
            r2.getClass()
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.lang.String r5 = "androidx.media3.session.NOTIFICATION_DISMISSED_EVENT_KEY"
            r14 = 1
            r0.putBoolean(r5, r14)
            java.lang.Object r2 = r2.f8827a
            J4.k3 r2 = (J4.AbstractServiceC1423k3) r2
            java.lang.Class r5 = r2.getClass()
            r6 = 86
            boolean r7 = J4.l4.b(r6)
            F3.m.n(r7)
            android.os.Bundle r7 = android.os.Bundle.EMPTY
            r7 = r23
            android.content.Intent r0 = J4.l4.a(r2, r6, r0, r7, r5)
            r15 = 201326592(0xc000000, float:9.8607613E-32)
            android.app.PendingIntent r0 = android.app.PendingIntent.getService(r2, r6, r0, r15)
            r1.deleteIntent = r0
            r2 = 8
            r14 = 1
            r4.d(r2, r14)
            int r0 = r3.f8912e
            r1.icon = r0
            r4.f(r10)
            r4.f61802s = r14
            r1 = 2
            r2 = 0
            r4.d(r1, r2)
            java.lang.String r0 = "media3_group_key"
            r4.f61797n = r0
            android.app.Notification r0 = r4.a()
            J4.c2 r1 = new J4.c2
            r1.<init>(r0)
            return r1
    }
}
