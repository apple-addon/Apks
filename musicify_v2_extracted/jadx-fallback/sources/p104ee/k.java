package p104ee;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class k {
    public static final p146ge.C4993b w = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.content.Context f57267a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.app.NotificationManager f57268b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p082de.C4928g f57269c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p082de.C4924c f57270d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final android.content.ComponentName f57271e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final android.content.ComponentName f57272f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public java.util.ArrayList f57273g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int[] f57274h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f57275i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final p104ee.b f57276j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final p082de.C4923b f57277k;
    public final android.content.res.Resources l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public p104ee.i f57278m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public p104ee.j f57279n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public p215k2.j f57280o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public p215k2.j f57281p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public p215k2.j f57282q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public p215k2.j f57283r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public p215k2.j f57284s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public p215k2.j f57285t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public p215k2.j f57286u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public p215k2.j f57287v;

    static {
            ge.b r0 = new ge.b
            r1 = 0
            java.lang.String r2 = "MediaNotificationProxy"
            r0.<init>(r2, r1)
            p104ee.k.w = r0
            return
    }

    public k(android.content.Context r7) {
            r6 = this;
            r6.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r6.f57273g = r0
            r6.f57267a = r7
            java.lang.String r0 = "notification"
            java.lang.Object r0 = r7.getSystemService(r0)
            android.app.NotificationManager r0 = (android.app.NotificationManager) r0
            r6.f57268b = r0
            ge.b r1 = p060ce.C3202b.f37221n
            java.lang.String r1 = "Must be called from the main thread."
            p283ne.C5538m.d(r1)
            ce.b r2 = p060ce.C3202b.f37223p
            p283ne.C5538m.h(r2)
            p283ne.C5538m.d(r1)
            ce.c r1 = r2.f37228e
            p283ne.C5538m.h(r1)
            de.a r1 = r1.f37249f
            p283ne.C5538m.h(r1)
            de.g r2 = r1.f56773d
            p283ne.C5538m.h(r2)
            r6.f57269c = r2
            de.c r3 = r1.a0()
            r6.f57270d = r3
            android.content.res.Resources r3 = r7.getResources()
            r6.l = r3
            android.content.ComponentName r4 = new android.content.ComponentName
            android.content.Context r5 = r7.getApplicationContext()
            java.lang.String r1 = r1.f56770a
            r4.<init>(r5, r1)
            r6.f57271e = r4
            java.lang.String r1 = r2.f56815d
            boolean r4 = android.text.TextUtils.isEmpty(r1)
            if (r4 != 0) goto L63
            android.content.ComponentName r4 = new android.content.ComponentName
            android.content.Context r5 = r7.getApplicationContext()
            r4.<init>(r5, r1)
            r6.f57272f = r4
            goto L66
        L63:
            r1 = 0
            r6.f57272f = r1
        L66:
            long r4 = r2.f56813c
            r6.f57275i = r4
            int r1 = r2.f56802T
            int r1 = r3.getDimensionPixelSize(r1)
            de.b r2 = new de.b
            r3 = 1
            r2.<init>(r3, r1, r1)
            r6.f57277k = r2
            ee.b r1 = new ee.b
            android.content.Context r3 = r7.getApplicationContext()
            r1.<init>(r3, r2)
            r6.f57276j = r1
            if (r0 == 0) goto L9f
            android.content.res.Resources r6 = r7.getResources()
            r7 = 2132018901(0x7f1406d5, float:1.9676122E38)
            java.lang.String r6 = r6.getString(r7)
            android.app.NotificationChannel r7 = new android.app.NotificationChannel
            java.lang.String r1 = "cast_media_notification"
            r2 = 2
            r7.<init>(r1, r6, r2)
            r6 = 0
            r7.setShowBadge(r6)
            r0.createNotificationChannel(r7)
        L9f:
            com.google.android.gms.internal.cast.N2 r6 = com.google.android.gms.internal.cast.N2.zzad
            com.google.android.gms.internal.cast.C4507t3.a(r6)
            return
    }

    public final void a() {
            r11 = this;
            android.app.NotificationManager r0 = r11.f57268b
            if (r0 == 0) goto L210
            ee.i r1 = r11.f57278m
            if (r1 != 0) goto La
            goto L210
        La:
            ee.j r1 = r11.f57279n
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L22
            java.lang.Object r1 = r1.f57266b
            android.graphics.Bitmap r1 = (android.graphics.Bitmap) r1
            if (r1 == 0) goto L22
            int r4 = r1.getWidth()
            if (r4 <= r2) goto L22
            int r4 = r1.getHeight()
            if (r4 > r2) goto L23
        L22:
            r1 = r3
        L23:
            k2.m r4 = new k2.m
            java.lang.String r5 = "cast_media_notification"
            android.content.Context r6 = r11.f57267a
            r4.<init>(r6, r5)
            r4.e(r1)
            de.g r1 = r11.f57269c
            int r5 = r1.f56817e
            android.app.Notification r7 = r4.w
            r7.icon = r5
            ee.i r5 = r11.f57278m
            java.lang.String r5 = r5.f57261d
            java.lang.CharSequence r5 = p215k2.m.b(r5)
            r4.f61789e = r5
            ee.i r5 = r11.f57278m
            java.lang.String r5 = r5.f57262e
            java.lang.Object[] r5 = new java.lang.Object[]{r5}
            android.content.res.Resources r7 = r11.l
            int r8 = r1.f56803U
            java.lang.String r5 = r7.getString(r8, r5)
            java.lang.CharSequence r5 = p215k2.m.b(r5)
            r4.f61790f = r5
            r5 = 2
            r4.d(r5, r2)
            r5 = 0
            r4.f61795k = r5
            r4.f61802s = r2
            android.content.ComponentName r7 = r11.f57272f
            if (r7 != 0) goto L66
            r7 = r3
            goto Ld3
        L66:
            android.content.Intent r8 = new android.content.Intent
            r8.<init>()
            java.lang.String r9 = "targetActivity"
            r8.putExtra(r9, r7)
            java.lang.String r9 = r7.flattenToString()
            r8.setAction(r9)
            r8.setComponent(r7)
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            android.content.ComponentName r9 = r8.getComponent()
            if (r9 != 0) goto L8d
            android.content.pm.PackageManager r9 = r6.getPackageManager()
            android.content.ComponentName r9 = r8.resolveActivity(r9)
        L8d:
            if (r9 == 0) goto Lac
            int r10 = r7.size()
            android.content.Intent r9 = p215k2.i.a(r6, r9)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> La5
        L97:
            if (r9 == 0) goto Lac
            r7.add(r10, r9)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> La5
            android.content.ComponentName r9 = r9.getComponent()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> La5
            android.content.Intent r9 = p215k2.i.a(r6, r9)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> La5
            goto L97
        La5:
            r11 = move-exception
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r11)
            throw r0
        Lac:
            r7.add(r8)
            boolean r8 = r7.isEmpty()
            if (r8 != 0) goto L208
            android.content.Intent[] r8 = new android.content.Intent[r5]
            java.lang.Object[] r7 = r7.toArray(r8)
            android.content.Intent[] r7 = (android.content.Intent[]) r7
            android.content.Intent r8 = new android.content.Intent
            r9 = r7[r5]
            r8.<init>(r9)
            r9 = 268484608(0x1000c000, float:2.539146E-29)
            android.content.Intent r8 = r8.addFlags(r9)
            r7[r5] = r8
            r8 = 201326592(0xc000000, float:9.8607613E-32)
            android.app.PendingIntent r7 = android.app.PendingIntent.getActivities(r6, r2, r7, r8, r3)
        Ld3:
            if (r7 == 0) goto Ld7
            r4.f61791g = r7
        Ld7:
            ge.b r7 = p104ee.k.w
            de.L r8 = r1.f56824h0
            if (r8 == 0) goto L191
            java.lang.Object[] r1 = new java.lang.Object[r5]
            java.lang.String r9 = "actionsProvider != null"
            r7.a(r9, r1)
            ge.b r1 = p104ee.s.f57311a
            int[] r1 = r8.h()     // Catch: android.os.RemoteException -> Leb
            goto Lff
        Leb:
            java.lang.Class<de.L> r1 = p082de.L.class
            java.lang.String r1 = r1.getSimpleName()
            java.lang.String r7 = "getCompactViewActionIndices"
            java.lang.Object[] r1 = new java.lang.Object[]{r7, r1}
            ge.b r7 = p104ee.s.f57311a
            java.lang.String r9 = "Unable to call %s on %s."
            r7.c(r9, r1)
            r1 = r3
        Lff:
            if (r1 != 0) goto L103
            r1 = r3
            goto L109
        L103:
            java.lang.Object r1 = r1.clone()
            int[] r1 = (int[]) r1
        L109:
            r11.f57274h = r1
            java.util.List r1 = p104ee.s.a(r8)
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            r11.f57273g = r7
            if (r1 != 0) goto L11a
            goto L1cc
        L11a:
            java.util.Iterator r1 = r1.iterator()
        L11e:
            boolean r7 = r1.hasNext()
            if (r7 == 0) goto L1cc
            java.lang.Object r7 = r1.next()
            de.e r7 = (p082de.C4926e) r7
            java.lang.String r8 = r7.f56792a
            java.lang.String r9 = "com.google.android.gms.cast.framework.action.TOGGLE_PLAYBACK"
            boolean r9 = r8.equals(r9)
            java.lang.String r10 = r7.f56792a
            if (r9 != 0) goto L185
            java.lang.String r9 = "com.google.android.gms.cast.framework.action.SKIP_NEXT"
            boolean r9 = r8.equals(r9)
            if (r9 != 0) goto L185
            java.lang.String r9 = "com.google.android.gms.cast.framework.action.SKIP_PREV"
            boolean r9 = r8.equals(r9)
            if (r9 != 0) goto L185
            java.lang.String r9 = "com.google.android.gms.cast.framework.action.FORWARD"
            boolean r9 = r8.equals(r9)
            if (r9 != 0) goto L185
            java.lang.String r9 = "com.google.android.gms.cast.framework.action.REWIND"
            boolean r9 = r8.equals(r9)
            if (r9 != 0) goto L185
            java.lang.String r9 = "com.google.android.gms.cast.framework.action.STOP_CASTING"
            boolean r9 = r8.equals(r9)
            if (r9 != 0) goto L185
            java.lang.String r9 = "com.google.android.gms.cast.framework.action.DISCONNECT"
            boolean r8 = r8.equals(r9)
            if (r8 == 0) goto L167
            goto L185
        L167:
            android.content.Intent r8 = new android.content.Intent
            r8.<init>(r10)
            android.content.ComponentName r9 = r11.f57271e
            r8.setComponent(r9)
            r9 = 67108864(0x4000000, float:1.5046328E-36)
            android.app.PendingIntent r8 = android.app.PendingIntent.getBroadcast(r6, r5, r8, r9)
            k2.j$a r9 = new k2.j$a
            int r10 = r7.f56793b
            java.lang.String r7 = r7.f56794c
            r9.<init>(r10, r8, r7)
            k2.j r7 = r9.a()
            goto L189
        L185:
            k2.j r7 = r11.b(r10)
        L189:
            if (r7 == 0) goto L11e
            java.util.ArrayList r8 = r11.f57273g
            r8.add(r7)
            goto L11e
        L191:
            java.lang.Object[] r5 = new java.lang.Object[r5]
            java.lang.String r6 = "actionsProvider == null"
            r7.a(r6, r5)
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            r11.f57273g = r5
            java.util.ArrayList r5 = r1.f56809a
            java.util.Iterator r5 = r5.iterator()
        L1a5:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L1bd
            java.lang.Object r6 = r5.next()
            java.lang.String r6 = (java.lang.String) r6
            k2.j r6 = r11.b(r6)
            if (r6 == 0) goto L1a5
            java.util.ArrayList r7 = r11.f57273g
            r7.add(r6)
            goto L1a5
        L1bd:
            int[] r1 = r1.f56811b
            int r5 = r1.length
            int[] r1 = java.util.Arrays.copyOf(r1, r5)
            java.lang.Object r1 = r1.clone()
            int[] r1 = (int[]) r1
            r11.f57274h = r1
        L1cc:
            java.util.ArrayList r1 = r11.f57273g
            java.util.Iterator r1 = r1.iterator()
        L1d2:
            boolean r5 = r1.hasNext()
            if (r5 == 0) goto L1e6
            java.lang.Object r5 = r1.next()
            k2.j r5 = (p215k2.j) r5
            if (r5 == 0) goto L1d2
            java.util.ArrayList<k2.j> r6 = r4.f61786b
            r6.add(r5)
            goto L1d2
        L1e6:
            x3.b r1 = new x3.b
            r1.<init>()
            r1.f82898b = r3
            int[] r3 = r11.f57274h
            if (r3 == 0) goto L1f3
            r1.f82898b = r3
        L1f3:
            ee.i r11 = r11.f57278m
            android.support.v4.media.session.MediaSessionCompat$Token r11 = r11.f57258a
            if (r11 == 0) goto L1fb
            r1.f82899c = r11
        L1fb:
            r4.f(r1)
            android.app.Notification r11 = r4.a()
            java.lang.String r1 = "castMediaNotification"
            r0.notify(r1, r2, r11)
            return
        L208:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "No intents added to TaskStackBuilder; cannot getPendingIntent"
            r11.<init>(r0)
            throw r11
        L210:
            return
    }

    public final p215k2.j b(java.lang.String r22) {
            r21 = this;
            r0 = r21
            r1 = r22
            int r2 = r1.hashCode()
            java.lang.String r3 = "com.google.android.gms.cast.framework.action.REWIND"
            java.lang.String r4 = "com.google.android.gms.cast.framework.action.SKIP_NEXT"
            java.lang.String r6 = "com.google.android.gms.cast.framework.action.SKIP_PREV"
            java.lang.String r7 = "com.google.android.gms.cast.framework.action.STOP_CASTING"
            java.lang.String r8 = "com.google.android.gms.cast.framework.action.DISCONNECT"
            java.lang.String r9 = "com.google.android.gms.cast.framework.action.FORWARD"
            java.lang.String r10 = "com.google.android.gms.cast.framework.action.TOGGLE_PLAYBACK"
            switch(r2) {
                case -1699820260: goto L4a;
                case -945151566: goto L42;
                case -945080078: goto L3a;
                case -668151673: goto L32;
                case -124479363: goto L2a;
                case 235550565: goto L22;
                case 1362116196: goto L1a;
                default: goto L19;
            }
        L19:
            goto L52
        L1a:
            boolean r2 = r1.equals(r9)
            if (r2 == 0) goto L52
            r2 = 3
            goto L53
        L22:
            boolean r2 = r1.equals(r10)
            if (r2 == 0) goto L52
            r2 = 0
            goto L53
        L2a:
            boolean r2 = r1.equals(r8)
            if (r2 == 0) goto L52
            r2 = 6
            goto L53
        L32:
            boolean r2 = r1.equals(r7)
            if (r2 == 0) goto L52
            r2 = 5
            goto L53
        L3a:
            boolean r2 = r1.equals(r6)
            if (r2 == 0) goto L52
            r2 = 2
            goto L53
        L42:
            boolean r2 = r1.equals(r4)
            if (r2 == 0) goto L52
            r2 = 1
            goto L53
        L4a:
            boolean r2 = r1.equals(r3)
            if (r2 == 0) goto L52
            r2 = 4
            goto L53
        L52:
            r2 = -1
        L53:
            r16 = 10000(0x2710, double:4.9407E-320)
            java.lang.String r13 = "googlecast-extra_skip_step_ms"
            r18 = 30000(0x7530, double:1.4822E-319)
            long r14 = r0.f57275i
            r20 = 0
            android.content.res.Resources r12 = r0.l
            android.content.Context r5 = r0.f57267a
            android.content.ComponentName r11 = r0.f57271e
            de.g r1 = r0.f57269c
            switch(r2) {
                case 0: goto L1be;
                case 1: goto L18d;
                case 2: goto L15c;
                case 3: goto L114;
                case 4: goto Lcc;
                case 5: goto La3;
                case 6: goto L74;
                default: goto L68;
            }
        L68:
            java.lang.Object[] r0 = new java.lang.Object[]{r22}
            ge.b r1 = p104ee.k.w
            java.lang.String r2 = "Action: %s is not a pre-defined action."
            r1.c(r2, r0)
            return r20
        L74:
            k2.j r2 = r0.f57286u
            if (r2 != 0) goto La0
            android.content.Intent r2 = new android.content.Intent
            r2.<init>(r8)
            r2.setComponent(r11)
            r3 = 0
            r4 = 67108864(0x4000000, float:1.5046328E-36)
            android.app.PendingIntent r2 = android.app.PendingIntent.getBroadcast(r5, r3, r2, r4)
            k2.j$a r3 = new k2.j$a
            int r4 = r1.f56801Q
            java.lang.String r5 = ""
            java.lang.Object[] r5 = new java.lang.Object[]{r5}
            int r1 = r1.f56822g0
            java.lang.String r1 = r12.getString(r1, r5)
            r3.<init>(r4, r2, r1)
            k2.j r1 = r3.a()
            r0.f57286u = r1
        La0:
            k2.j r0 = r0.f57286u
            return r0
        La3:
            k2.j r2 = r0.f57287v
            if (r2 != 0) goto Lc9
            android.content.Intent r2 = new android.content.Intent
            r2.<init>(r7)
            r2.setComponent(r11)
            r3 = 0
            r4 = 67108864(0x4000000, float:1.5046328E-36)
            android.app.PendingIntent r2 = android.app.PendingIntent.getBroadcast(r5, r3, r2, r4)
            k2.j$a r3 = new k2.j$a
            int r4 = r1.f56801Q
            int r1 = r1.f56822g0
            java.lang.String r1 = r12.getString(r1)
            r3.<init>(r4, r2, r1)
            k2.j r1 = r3.a()
            r0.f57287v = r1
        Lc9:
            k2.j r0 = r0.f57287v
            return r0
        Lcc:
            k2.j r2 = r0.f57285t
            if (r2 != 0) goto L111
            android.content.Intent r2 = new android.content.Intent
            r2.<init>(r3)
            r2.setComponent(r11)
            r2.putExtra(r13, r14)
            r3 = 0
            r4 = 201326592(0xc000000, float:9.8607613E-32)
            android.app.PendingIntent r2 = android.app.PendingIntent.getBroadcast(r5, r3, r2, r4)
            ge.b r3 = p104ee.s.f57311a
            int r3 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            int r4 = r1.f56798H
            if (r3 != 0) goto Led
            int r4 = r1.f56799L
            goto Lf4
        Led:
            int r5 = (r14 > r18 ? 1 : (r14 == r18 ? 0 : -1))
            if (r5 == 0) goto Lf2
            goto Lf4
        Lf2:
            int r4 = r1.f56800M
        Lf4:
            if (r3 != 0) goto Lf9
            int r1 = r1.f56818e0
            goto L102
        Lf9:
            int r3 = (r14 > r18 ? 1 : (r14 == r18 ? 0 : -1))
            if (r3 == 0) goto L100
            int r1 = r1.f56816d0
            goto L102
        L100:
            int r1 = r1.f56820f0
        L102:
            k2.j$a r3 = new k2.j$a
            java.lang.String r1 = r12.getString(r1)
            r3.<init>(r4, r2, r1)
            k2.j r1 = r3.a()
            r0.f57285t = r1
        L111:
            k2.j r0 = r0.f57285t
            return r0
        L114:
            k2.j r2 = r0.f57284s
            if (r2 != 0) goto L159
            android.content.Intent r2 = new android.content.Intent
            r2.<init>(r9)
            r2.setComponent(r11)
            r2.putExtra(r13, r14)
            r3 = 0
            r4 = 201326592(0xc000000, float:9.8607613E-32)
            android.app.PendingIntent r2 = android.app.PendingIntent.getBroadcast(r5, r3, r2, r4)
            ge.b r3 = p104ee.s.f57311a
            int r3 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            int r4 = r1.l
            if (r3 != 0) goto L135
            int r4 = r1.f56829x
            goto L13c
        L135:
            int r5 = (r14 > r18 ? 1 : (r14 == r18 ? 0 : -1))
            if (r5 == 0) goto L13a
            goto L13c
        L13a:
            int r4 = r1.f56830y
        L13c:
            if (r3 != 0) goto L141
            int r1 = r1.f56812b0
            goto L14a
        L141:
            int r3 = (r14 > r18 ? 1 : (r14 == r18 ? 0 : -1))
            if (r3 == 0) goto L148
            int r1 = r1.f56810a0
            goto L14a
        L148:
            int r1 = r1.f56814c0
        L14a:
            k2.j$a r3 = new k2.j$a
            java.lang.String r1 = r12.getString(r1)
            r3.<init>(r4, r2, r1)
            k2.j r1 = r3.a()
            r0.f57284s = r1
        L159:
            k2.j r0 = r0.f57284s
            return r0
        L15c:
            ee.i r2 = r0.f57278m
            boolean r2 = r2.f57264g
            k2.j r3 = r0.f57283r
            if (r3 != 0) goto L18a
            if (r2 == 0) goto L175
            android.content.Intent r2 = new android.content.Intent
            r2.<init>(r6)
            r2.setComponent(r11)
            r3 = 0
            r4 = 67108864(0x4000000, float:1.5046328E-36)
            android.app.PendingIntent r20 = android.app.PendingIntent.getBroadcast(r5, r3, r2, r4)
        L175:
            r2 = r20
            k2.j$a r3 = new k2.j$a
            int r4 = r1.f56828k
            int r1 = r1.f56808Z
            java.lang.String r1 = r12.getString(r1)
            r3.<init>(r4, r2, r1)
            k2.j r1 = r3.a()
            r0.f57283r = r1
        L18a:
            k2.j r0 = r0.f57283r
            return r0
        L18d:
            ee.i r2 = r0.f57278m
            boolean r2 = r2.f57263f
            k2.j r3 = r0.f57282q
            if (r3 != 0) goto L1bb
            if (r2 == 0) goto L1a6
            android.content.Intent r2 = new android.content.Intent
            r2.<init>(r4)
            r2.setComponent(r11)
            r3 = 0
            r4 = 67108864(0x4000000, float:1.5046328E-36)
            android.app.PendingIntent r20 = android.app.PendingIntent.getBroadcast(r5, r3, r2, r4)
        L1a6:
            r2 = r20
            k2.j$a r3 = new k2.j$a
            int r4 = r1.f56826j
            int r1 = r1.f56807Y
            java.lang.String r1 = r12.getString(r1)
            r3.<init>(r4, r2, r1)
            k2.j r1 = r3.a()
            r0.f57282q = r1
        L1bb:
            k2.j r0 = r0.f57282q
            return r0
        L1be:
            ee.i r2 = r0.f57278m
            int r3 = r2.f57260c
            boolean r2 = r2.f57259b
            if (r2 == 0) goto L1f7
            k2.j r2 = r0.f57281p
            if (r2 != 0) goto L1f4
            r2 = 2
            if (r3 != r2) goto L1d2
            int r2 = r1.f56819f
            int r1 = r1.f56804V
            goto L1d6
        L1d2:
            int r2 = r1.f56821g
            int r1 = r1.f56805W
        L1d6:
            android.content.Intent r3 = new android.content.Intent
            r3.<init>(r10)
            r3.setComponent(r11)
            r4 = 0
            r6 = 67108864(0x4000000, float:1.5046328E-36)
            android.app.PendingIntent r3 = android.app.PendingIntent.getBroadcast(r5, r4, r3, r6)
            k2.j$a r4 = new k2.j$a
            java.lang.String r1 = r12.getString(r1)
            r4.<init>(r2, r3, r1)
            k2.j r1 = r4.a()
            r0.f57281p = r1
        L1f4:
            k2.j r0 = r0.f57281p
            return r0
        L1f7:
            k2.j r2 = r0.f57280o
            if (r2 != 0) goto L21d
            android.content.Intent r2 = new android.content.Intent
            r2.<init>(r10)
            r2.setComponent(r11)
            r3 = 0
            r4 = 67108864(0x4000000, float:1.5046328E-36)
            android.app.PendingIntent r2 = android.app.PendingIntent.getBroadcast(r5, r3, r2, r4)
            k2.j$a r3 = new k2.j$a
            int r4 = r1.f56823h
            int r1 = r1.f56806X
            java.lang.String r1 = r12.getString(r1)
            r3.<init>(r4, r2, r1)
            k2.j r1 = r3.a()
            r0.f57280o = r1
        L21d:
            k2.j r0 = r0.f57280o
            return r0
    }
}
