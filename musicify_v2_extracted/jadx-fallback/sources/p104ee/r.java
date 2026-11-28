package p104ee;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class r {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final p146ge.C4993b f57290v = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.content.Context f57291a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p060ce.C3203c f57292b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.gms.internal.cast.Z f57293c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p060ce.C3210j f57294d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p082de.C4928g f57295e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final android.content.ComponentName f57296f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final android.content.ComponentName f57297g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p104ee.b f57298h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final p104ee.b f57299i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final p104ee.k f57300j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final com.google.android.gms.internal.cast.HandlerC4496s0 f57301k;
    public final com.apple.android.music.player.fragment.RunnableC3900d l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final p104ee.q f57302m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public p082de.C4929h f57303n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public com.google.android.gms.cast.CastDevice f57304o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public android.support.v4.media.session.MediaSessionCompat f57305p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f57306q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public android.support.v4.media.session.PlaybackStateCompat.CustomAction f57307r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public android.support.v4.media.session.PlaybackStateCompat.CustomAction f57308s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public android.support.v4.media.session.PlaybackStateCompat.CustomAction f57309t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public android.support.v4.media.session.PlaybackStateCompat.CustomAction f57310u;

    static {
            ge.b r0 = new ge.b
            r1 = 0
            java.lang.String r2 = "MediaSessionManager"
            r0.<init>(r2, r1)
            p104ee.r.f57290v = r0
            return
    }

    public r(android.content.Context r9, p060ce.C3203c r10, com.google.android.gms.internal.cast.Z r11) {
            r8 = this;
            r0 = 1
            r8.<init>()
            r8.f57291a = r9
            r8.f57292b = r10
            r8.f57293c = r11
            ge.b r11 = p060ce.C3202b.f37221n
            java.lang.String r11 = "Must be called from the main thread."
            p283ne.C5538m.d(r11)
            ce.b r11 = p060ce.C3202b.f37223p
            r1 = 0
            if (r11 == 0) goto L1b
            ce.j r11 = r11.c()
            goto L1c
        L1b:
            r11 = r1
        L1c:
            r8.f57294d = r11
            de.a r11 = r10.f37249f
            if (r11 != 0) goto L24
            r2 = r1
            goto L26
        L24:
            de.g r2 = r11.f56773d
        L26:
            r8.f57295e = r2
            ee.q r2 = new ee.q
            r2.<init>(r8)
            r8.f57302m = r2
            if (r11 != 0) goto L33
            r2 = r1
            goto L35
        L33:
            java.lang.String r2 = r11.f56771b
        L35:
            boolean r3 = android.text.TextUtils.isEmpty(r2)
            if (r3 != 0) goto L41
            android.content.ComponentName r3 = new android.content.ComponentName
            r3.<init>(r9, r2)
            goto L42
        L41:
            r3 = r1
        L42:
            r8.f57296f = r3
            if (r11 != 0) goto L48
            r11 = r1
            goto L4a
        L48:
            java.lang.String r11 = r11.f56770a
        L4a:
            boolean r2 = android.text.TextUtils.isEmpty(r11)
            if (r2 != 0) goto L56
            android.content.ComponentName r2 = new android.content.ComponentName
            r2.<init>(r9, r11)
            goto L57
        L56:
            r2 = r1
        L57:
            r8.f57297g = r2
            ee.b r11 = new ee.b
            r11.<init>(r9)
            r8.f57298h = r11
            E8.c r2 = new E8.c
            r2.<init>(r8)
            r11.f57250e = r2
            ee.b r11 = new ee.b
            r11.<init>(r9)
            r8.f57299i = r11
            lh.f r2 = new lh.f
            r2.<init>()
            java.util.Objects.requireNonNull(r8)
            r2.f64508a = r8
            r11.f57250e = r2
            com.google.android.gms.internal.cast.s0 r11 = new com.google.android.gms.internal.cast.s0
            android.os.Looper r2 = android.os.Looper.getMainLooper()
            r11.<init>(r2)
            r8.f57301k = r11
            ge.b r11 = p104ee.k.w
            de.a r10 = r10.f37249f
            if (r10 != 0) goto L8d
            goto L12a
        L8d:
            de.g r10 = r10.f56773d
            if (r10 != 0) goto L93
            goto L12a
        L93:
            de.L r10 = r10.f56824h0
            if (r10 != 0) goto L99
            goto L105
        L99:
            java.util.List r11 = p104ee.s.a(r10)
            int[] r10 = r10.h()     // Catch: android.os.RemoteException -> La2
            goto Lb6
        La2:
            java.lang.Class<de.L> r10 = p082de.L.class
            java.lang.String r10 = r10.getSimpleName()
            java.lang.String r2 = "getCompactViewActionIndices"
            java.lang.Object[] r10 = new java.lang.Object[]{r2, r10}
            ge.b r2 = p104ee.s.f57311a
            java.lang.String r3 = "Unable to call %s on %s."
            r2.c(r3, r10)
            r10 = r1
        Lb6:
            r2 = 0
            if (r11 != 0) goto Lbb
            r3 = r2
            goto Lbf
        Lbb:
            int r3 = r11.size()
        Lbf:
            ge.b r4 = p104ee.k.w
            java.lang.Class<de.f> r5 = p082de.AbstractC4927f.class
            if (r11 == 0) goto L11b
            boolean r6 = r11.isEmpty()
            if (r6 == 0) goto Lcc
            goto L11b
        Lcc:
            int r11 = r11.size()
            r6 = 5
            if (r11 <= r6) goto Le3
            java.lang.String r9 = r5.getSimpleName()
            java.lang.Object[] r10 = new java.lang.Object[r2]
            java.lang.String r11 = " provides more than 5 actions."
            java.lang.String r9 = r9.concat(r11)
            r4.c(r9, r10)
            goto L12a
        Le3:
            if (r10 == 0) goto L10b
            int r11 = r10.length
            if (r11 != 0) goto Le9
            goto L10b
        Le9:
            r6 = r2
        Lea:
            if (r6 >= r11) goto L105
            r7 = r10[r6]
            if (r7 < 0) goto Lf5
            if (r7 < r3) goto Lf3
            goto Lf5
        Lf3:
            int r6 = r6 + r0
            goto Lea
        Lf5:
            java.lang.String r9 = r5.getSimpleName()
            java.lang.Object[] r10 = new java.lang.Object[r2]
            java.lang.String r11 = "provides a compact view action whose index is out of bounds."
            java.lang.String r9 = r9.concat(r11)
            r4.c(r9, r10)
            goto L12a
        L105:
            ee.k r1 = new ee.k
            r1.<init>(r9)
            goto L12a
        L10b:
            java.lang.String r9 = r5.getSimpleName()
            java.lang.Object[] r10 = new java.lang.Object[r2]
            java.lang.String r11 = " doesn't provide any actions for compact view."
            java.lang.String r9 = r9.concat(r11)
            r4.c(r9, r10)
            goto L12a
        L11b:
            java.lang.String r9 = r5.getSimpleName()
            java.lang.Object[] r10 = new java.lang.Object[r2]
            java.lang.String r11 = " doesn't provide any action."
            java.lang.String r9 = r9.concat(r11)
            r4.c(r9, r10)
        L12a:
            r8.f57300j = r1
            com.apple.android.music.player.fragment.d r9 = new com.apple.android.music.player.fragment.d
            r9.<init>(r8, r0)
            r8.l = r9
            return
    }

    public final void a(p082de.C4929h r7, com.google.android.gms.cast.CastDevice r8) {
            r6 = this;
            r0 = 0
            ce.c r1 = r6.f57292b
            if (r1 != 0) goto L7
            r2 = r0
            goto L9
        L7:
            de.a r2 = r1.f37249f
        L9:
            boolean r3 = r6.f57306q
            r4 = 0
            if (r3 != 0) goto Lae
            if (r1 == 0) goto Lae
            if (r2 == 0) goto Lae
            de.g r1 = r6.f57295e
            if (r1 == 0) goto Lae
            if (r7 == 0) goto Lae
            if (r8 == 0) goto Lae
            android.content.ComponentName r1 = r6.f57297g
            if (r1 != 0) goto L20
            goto Lae
        L20:
            r6.f57303n = r7
            ee.q r3 = r6.f57302m
            r7.t(r3)
            r6.f57304o = r8
            android.content.Intent r7 = new android.content.Intent
            java.lang.String r8 = "android.intent.action.MEDIA_BUTTON"
            r7.<init>(r8)
            r7.setComponent(r1)
            android.content.Context r8 = r6.f57291a
            r3 = 67108864(0x4000000, float:1.5046328E-36)
            android.app.PendingIntent r7 = android.app.PendingIntent.getBroadcast(r8, r4, r7, r3)
            boolean r2 = r2.f56775f
            r3 = 1
            if (r2 == 0) goto La8
            android.support.v4.media.session.MediaSessionCompat r2 = new android.support.v4.media.session.MediaSessionCompat
            r2.<init>(r8, r1, r7)
            r6.f57305p = r2
            r6.d(r4, r0)
            com.google.android.gms.cast.CastDevice r7 = r6.f57304o
            if (r7 == 0) goto L98
            java.lang.String r7 = r7.f52752d
            boolean r7 = android.text.TextUtils.isEmpty(r7)
            if (r7 != 0) goto L98
            android.os.Bundle r7 = new android.os.Bundle
            r7.<init>()
            android.content.res.Resources r8 = r8.getResources()
            com.google.android.gms.cast.CastDevice r1 = r6.f57304o
            java.lang.String r1 = r1.f52752d
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            r4 = 2132017839(0x7f1402af, float:1.9673968E38)
            java.lang.String r8 = r8.getString(r4, r1)
            F.a<java.lang.String, java.lang.Integer> r1 = android.support.v4.media.MediaMetadataCompat.f29195d
            java.lang.String r4 = "android.media.metadata.ALBUM_ARTIST"
            boolean r5 = r1.containsKey(r4)
            if (r5 == 0) goto L8d
            java.lang.Object r1 = r1.get(r4)
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r1 = r1.intValue()
            if (r1 != r3) goto L85
            goto L8d
        L85:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.String r7 = "The android.media.metadata.ALBUM_ARTIST key cannot be used to put a String"
            r6.<init>(r7)
            throw r6
        L8d:
            r7.putCharSequence(r4, r8)
            android.support.v4.media.MediaMetadataCompat r8 = new android.support.v4.media.MediaMetadataCompat
            r8.<init>(r7)
            r2.d(r8)
        L98:
            ee.p r7 = new ee.p
            r7.<init>(r6)
            r2.c(r7, r0)
            r2.b(r3)
            com.google.android.gms.internal.cast.Z r7 = r6.f57293c
            r7.j1(r2)
        La8:
            r6.f57306q = r3
            r6.b()
            return
        Lae:
            java.lang.Object[] r6 = new java.lang.Object[r4]
            java.lang.String r7 = "skip attaching media session"
            ge.b r8 = p104ee.r.f57290v
            r8.a(r7, r6)
            return
    }

    public final void b() {
            r22 = this;
            r0 = r22
            de.h r1 = r0.f57303n
            if (r1 != 0) goto L8
            goto L140
        L8:
            int r2 = r1.z()
            com.google.android.gms.cast.MediaInfo r3 = r1.e()
            boolean r4 = r1.m()
            if (r4 == 0) goto L21
            be.n r4 = r1.d()
            if (r4 == 0) goto L21
            com.google.android.gms.cast.MediaInfo r4 = r4.f36041a
            if (r4 == 0) goto L21
            r3 = r4
        L21:
            r0.d(r2, r3)
            boolean r3 = r1.j()
            if (r3 != 0) goto L31
            r0.h()
            r0.j()
            return
        L31:
            if (r2 == 0) goto L140
            r2 = 1
            ee.k r3 = r0.f57300j
            if (r3 == 0) goto L137
            r4 = 0
            java.lang.Object[] r5 = new java.lang.Object[r4]
            ge.b r6 = p104ee.r.f57290v
            java.lang.String r7 = "Update media notification."
            r6.a(r7, r5)
            com.google.android.gms.cast.CastDevice r5 = r0.f57304o
            de.h r6 = r0.f57303n
            android.support.v4.media.session.MediaSessionCompat r7 = r0.f57305p
            if (r5 == 0) goto L137
            if (r6 == 0) goto L137
            if (r7 != 0) goto L50
            goto L137
        L50:
            com.google.android.gms.cast.MediaInfo r8 = r6.e()
            if (r8 == 0) goto L137
            be.k r9 = r8.f52775d
            if (r9 == 0) goto L137
            be.p r10 = r6.g()
            r11 = 2
            if (r10 == 0) goto L95
            int r12 = r10.f36056M
            if (r12 == r2) goto L9a
            if (r12 == r11) goto L9a
            r13 = 3
            if (r12 == r13) goto L9a
            int r12 = r10.f36067c
            android.util.SparseArray r13 = r10.f36064Z
            java.lang.Object r12 = r13.get(r12)
            java.lang.Integer r12 = (java.lang.Integer) r12
            if (r12 == 0) goto L95
            int r13 = r12.intValue()
            if (r13 <= 0) goto L7e
            r13 = r2
            goto L7f
        L7e:
            r13 = r4
        L7f:
            int r12 = r12.intValue()
            java.util.ArrayList r10 = r10.f36057Q
            int r10 = r10.size()
            int r10 = r10 + (-1)
            if (r12 >= r10) goto L92
            r20 = r2
        L8f:
            r21 = r13
            goto L9d
        L92:
            r20 = r4
            goto L8f
        L95:
            r20 = r4
        L97:
            r21 = r20
            goto L9d
        L9a:
            r20 = r2
            goto L97
        L9d:
            int r6 = r6.h()
            if (r6 != r11) goto La5
            r15 = r2
            goto La6
        La5:
            r15 = r4
        La6:
            ee.i r14 = new ee.i
            java.lang.String r6 = "com.google.android.gms.cast.metadata.TITLE"
            p038be.C3122k.b0(r2, r6)
            android.os.Bundle r10 = r9.f36022b
            java.lang.String r17 = r10.getString(r6)
            android.support.v4.media.session.MediaSessionCompat$f r6 = r7.f29221a
            android.support.v4.media.session.MediaSessionCompat$Token r6 = r6.f29238b
            int r7 = r8.f52773b
            java.lang.String r5 = r5.f52752d
            r18 = r5
            r19 = r6
            r16 = r7
            r14.<init>(r15, r16, r17, r18, r19, r20, r21)
            r6 = r17
            r8 = r18
            r5 = r20
            r13 = r21
            ee.i r10 = r3.f57278m
            if (r10 == 0) goto Lf0
            boolean r11 = r10.f57259b
            if (r15 != r11) goto Lf0
            int r11 = r10.f57260c
            if (r7 != r11) goto Lf0
            java.lang.String r7 = r10.f57261d
            boolean r6 = p146ge.C4992a.d(r6, r7)
            if (r6 == 0) goto Lf0
            java.lang.String r6 = r10.f57262e
            boolean r6 = p146ge.C4992a.d(r8, r6)
            if (r6 == 0) goto Lf0
            boolean r6 = r10.f57263f
            if (r5 != r6) goto Lf0
            boolean r5 = r10.f57264g
            if (r13 == r5) goto Lf5
        Lf0:
            r3.f57278m = r14
            r3.a()
        Lf5:
            ee.j r5 = new ee.j
            de.c r6 = r3.f57270d
            if (r6 == 0) goto L104
            de.b r4 = r3.f57277k
            int r4 = r4.f56776a
            me.a r4 = p082de.C4924c.a(r9)
            goto L116
        L104:
            java.util.ArrayList r6 = r9.f36021a
            if (r6 == 0) goto L115
            boolean r7 = r6.isEmpty()
            if (r7 != 0) goto L115
            java.lang.Object r4 = r6.get(r4)
            me.a r4 = (p265me.a) r4
            goto L116
        L115:
            r4 = 0
        L116:
            r5.<init>(r4)
            ee.j r4 = r3.f57279n
            java.lang.Object r6 = r5.f57265a
            android.net.Uri r6 = (android.net.Uri) r6
            if (r4 == 0) goto L12b
            java.lang.Object r4 = r4.f57265a
            android.net.Uri r4 = (android.net.Uri) r4
            boolean r4 = p146ge.C4992a.d(r6, r4)
            if (r4 != 0) goto L137
        L12b:
            ee.h r4 = new ee.h
            r4.<init>(r3, r5)
            ee.b r3 = r3.f57276j
            r3.f57250e = r4
            r3.a(r6)
        L137:
            boolean r1 = r1.m()
            if (r1 != 0) goto L140
            r0.i(r2)
        L140:
            return
    }

    public final void c(android.graphics.Bitmap r5, int r6) {
            r4 = this;
            android.support.v4.media.session.MediaSessionCompat r0 = r4.f57305p
            if (r0 != 0) goto L5
            return
        L5:
            r1 = 2
            if (r5 == 0) goto L15
            int r2 = r5.getWidth()
            r3 = 1
            if (r2 <= r3) goto L15
            int r2 = r5.getHeight()
            if (r2 > r3) goto L1f
        L15:
            android.graphics.Bitmap$Config r5 = android.graphics.Bitmap.Config.ARGB_8888
            android.graphics.Bitmap r5 = android.graphics.Bitmap.createBitmap(r1, r1, r5)
            r2 = 0
            r5.eraseColor(r2)
        L1f:
            android.support.v4.media.session.MediaSessionCompat r4 = r4.f57305p
            if (r4 != 0) goto L25
            r4 = 0
            goto L2b
        L25:
            android.support.v4.media.session.MediaControllerCompat r4 = r4.f29222b
            android.support.v4.media.MediaMetadataCompat r4 = r4.b()
        L2b:
            if (r4 != 0) goto L33
            android.support.v4.media.MediaMetadataCompat$b r4 = new android.support.v4.media.MediaMetadataCompat$b
            r4.<init>()
            goto L39
        L33:
            android.support.v4.media.MediaMetadataCompat$b r2 = new android.support.v4.media.MediaMetadataCompat$b
            r2.<init>(r4)
            r4 = r2
        L39:
            if (r6 != 0) goto L3e
            java.lang.String r6 = "android.media.metadata.DISPLAY_ICON"
            goto L40
        L3e:
            java.lang.String r6 = "android.media.metadata.ALBUM_ART"
        L40:
            F.a<java.lang.String, java.lang.Integer> r2 = android.support.v4.media.MediaMetadataCompat.f29195d
            boolean r3 = r2.containsKey(r6)
            if (r3 == 0) goto L63
            java.lang.Object r2 = r2.get(r6)
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            if (r2 != r1) goto L55
            goto L63
        L55:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r5 = "The "
            java.lang.String r0 = " key cannot be used to put a Bitmap"
            java.lang.String r5 = F9.j.c(r5, r6, r0)
            r4.<init>(r5)
            throw r4
        L63:
            android.os.Bundle r4 = r4.f29202a
            r4.putParcelable(r6, r5)
            android.support.v4.media.MediaMetadataCompat r5 = new android.support.v4.media.MediaMetadataCompat
            r5.<init>(r4)
            r0.d(r5)
            return
    }

    public final void d(int r21, com.google.android.gms.cast.MediaInfo r22) {
            r20 = this;
            r0 = r20
            r1 = r21
            r2 = r22
            android.support.v4.media.session.MediaSessionCompat r3 = r0.f57305p
            if (r3 != 0) goto Lc
            goto L27e
        Lc:
            android.os.Bundle r4 = new android.os.Bundle
            r4.<init>()
            android.support.v4.media.session.PlaybackStateCompat$d r5 = new android.support.v4.media.session.PlaybackStateCompat$d
            r5.<init>()
            de.h r6 = r0.f57303n
            r7 = 0
            if (r6 == 0) goto Le8
            ee.k r10 = r0.f57300j
            if (r10 != 0) goto L21
            goto Le8
        L21:
            int r10 = r6.z()
            if (r10 == 0) goto L2d
            boolean r10 = r6.l()
            if (r10 == 0) goto L30
        L2d:
            r10 = 0
            goto L34
        L30:
            long r10 = r6.b()
        L34:
            long r12 = android.os.SystemClock.elapsedRealtime()
            r5.f29268b = r1
            r5.f29269c = r10
            r5.f29272f = r12
            r6 = 1065353216(0x3f800000, float:1.0)
            r5.f29270d = r6
            if (r1 != 0) goto L4a
            android.support.v4.media.session.PlaybackStateCompat r5 = r5.a()
            goto Lec
        L4a:
            de.g r6 = r0.f57295e
            if (r6 == 0) goto L51
            de.L r10 = r6.f56824h0
            goto L52
        L51:
            r10 = r7
        L52:
            de.h r11 = r0.f57303n
            if (r11 == 0) goto L64
            boolean r11 = r11.l()
            if (r11 != 0) goto L64
            de.h r11 = r0.f57303n
            boolean r11 = r11.p()
            if (r11 == 0) goto L67
        L64:
            r11 = 0
            goto L69
        L67:
            r11 = 256(0x100, double:1.265E-321)
        L69:
            if (r10 == 0) goto La8
            java.util.List r6 = p104ee.s.a(r10)
            if (r6 == 0) goto Le1
            java.util.Iterator r6 = r6.iterator()
        L75:
            boolean r10 = r6.hasNext()
            if (r10 == 0) goto Le1
            java.lang.Object r10 = r6.next()
            de.e r10 = (p082de.C4926e) r10
            java.lang.String r13 = r10.f56792a
            java.lang.String r14 = "com.google.android.gms.cast.framework.action.TOGGLE_PLAYBACK"
            boolean r14 = android.text.TextUtils.equals(r13, r14)
            if (r14 != 0) goto La0
            java.lang.String r14 = "com.google.android.gms.cast.framework.action.SKIP_PREV"
            boolean r14 = android.text.TextUtils.equals(r13, r14)
            if (r14 != 0) goto La0
            java.lang.String r14 = "com.google.android.gms.cast.framework.action.SKIP_NEXT"
            boolean r14 = android.text.TextUtils.equals(r13, r14)
            if (r14 == 0) goto L9c
            goto La0
        L9c:
            r0.f(r5, r13, r10)
            goto L75
        La0:
            long r13 = r0.e(r13, r1, r4)
            long r10 = r11 | r13
            r11 = r10
            goto L75
        La8:
            if (r6 == 0) goto Le1
            java.util.ArrayList r6 = r6.f56809a
            java.util.Iterator r6 = r6.iterator()
        Lb0:
            boolean r10 = r6.hasNext()
            if (r10 == 0) goto Le1
            java.lang.Object r10 = r6.next()
            java.lang.String r10 = (java.lang.String) r10
            java.lang.String r13 = "com.google.android.gms.cast.framework.action.TOGGLE_PLAYBACK"
            boolean r13 = android.text.TextUtils.equals(r10, r13)
            if (r13 != 0) goto Ld9
            java.lang.String r13 = "com.google.android.gms.cast.framework.action.SKIP_PREV"
            boolean r13 = android.text.TextUtils.equals(r10, r13)
            if (r13 != 0) goto Ld9
            java.lang.String r13 = "com.google.android.gms.cast.framework.action.SKIP_NEXT"
            boolean r13 = android.text.TextUtils.equals(r10, r13)
            if (r13 == 0) goto Ld5
            goto Ld9
        Ld5:
            r0.f(r5, r10, r7)
            goto Lb0
        Ld9:
            long r13 = r0.e(r10, r1, r4)
            long r10 = r11 | r13
            r11 = r10
            goto Lb0
        Le1:
            r5.f29271e = r11
            android.support.v4.media.session.PlaybackStateCompat r5 = r5.a()
            goto Lec
        Le8:
            android.support.v4.media.session.PlaybackStateCompat r5 = r5.a()
        Lec:
            android.support.v4.media.session.MediaSessionCompat$f r6 = r3.f29221a
            r6.f29242f = r5
            java.lang.Object r10 = r6.f29239c
            monitor-enter(r10)
            android.os.RemoteCallbackList<android.support.v4.media.session.a> r11 = r6.f29241e     // Catch: java.lang.Throwable -> L109
            int r11 = r11.beginBroadcast()     // Catch: java.lang.Throwable -> L109
            r12 = 1
            int r11 = r11 - r12
        Lfb:
            if (r11 < 0) goto L10f
            android.os.RemoteCallbackList<android.support.v4.media.session.a> r13 = r6.f29241e     // Catch: java.lang.Throwable -> L109
            android.os.IInterface r13 = r13.getBroadcastItem(r11)     // Catch: java.lang.Throwable -> L109
            android.support.v4.media.session.a r13 = (android.support.v4.media.session.a) r13     // Catch: java.lang.Throwable -> L109
            r13.I3(r5)     // Catch: java.lang.Throwable -> L109 android.os.RemoteException -> L10c
            goto L10c
        L109:
            r0 = move-exception
            goto L28d
        L10c:
            int r11 = r11 + (-1)
            goto Lfb
        L10f:
            android.os.RemoteCallbackList<android.support.v4.media.session.a> r11 = r6.f29241e     // Catch: java.lang.Throwable -> L109
            r11.finishBroadcast()     // Catch: java.lang.Throwable -> L109
            monitor-exit(r10)     // Catch: java.lang.Throwable -> L109
            android.media.session.MediaSession r6 = r6.f29237a
            android.media.session.PlaybackState r10 = r5.f29261x
            if (r10 != 0) goto L17b
            android.media.session.PlaybackState$Builder r13 = android.support.v4.media.session.PlaybackStateCompat.b.d()
            float r10 = r5.f29254d
            long r14 = r5.f29258h
            r18 = r14
            int r14 = r5.f29251a
            long r8 = r5.f29252b
            r15 = r8
            r17 = r10
            android.support.v4.media.session.PlaybackStateCompat.b.x(r13, r14, r15, r17, r18)
            long r8 = r5.f29253c
            android.support.v4.media.session.PlaybackStateCompat.b.u(r13, r8)
            long r8 = r5.f29255e
            android.support.v4.media.session.PlaybackStateCompat.b.s(r13, r8)
            java.lang.CharSequence r8 = r5.f29257g
            android.support.v4.media.session.PlaybackStateCompat.b.v(r13, r8)
            java.util.ArrayList r8 = r5.f29259j
            java.util.Iterator r8 = r8.iterator()
        L144:
            boolean r9 = r8.hasNext()
            if (r9 == 0) goto L16b
            java.lang.Object r9 = r8.next()
            android.support.v4.media.session.PlaybackStateCompat$CustomAction r9 = (android.support.v4.media.session.PlaybackStateCompat.CustomAction) r9
            android.media.session.PlaybackState$CustomAction r10 = r9.f29266e
            if (r10 != 0) goto L167
            int r10 = r9.f29264c
            java.lang.String r11 = r9.f29262a
            java.lang.CharSequence r14 = r9.f29263b
            android.media.session.PlaybackState$CustomAction$Builder r10 = android.support.v4.media.session.PlaybackStateCompat.b.e(r11, r14, r10)
            android.os.Bundle r9 = r9.f29265d
            android.support.v4.media.session.PlaybackStateCompat.b.w(r10, r9)
            android.media.session.PlaybackState$CustomAction r10 = android.support.v4.media.session.PlaybackStateCompat.b.b(r10)
        L167:
            android.support.v4.media.session.PlaybackStateCompat.b.a(r13, r10)
            goto L144
        L16b:
            long r8 = r5.f29260k
            android.support.v4.media.session.PlaybackStateCompat.b.t(r13, r8)
            android.os.Bundle r8 = r5.l
            android.support.v4.media.session.PlaybackStateCompat.c.b(r13, r8)
            android.media.session.PlaybackState r8 = android.support.v4.media.session.PlaybackStateCompat.b.c(r13)
            r5.f29261x = r8
        L17b:
            android.media.session.PlaybackState r5 = r5.f29261x
            r6.setPlaybackState(r5)
            de.g r5 = r0.f57295e
            if (r5 == 0) goto L18d
            boolean r6 = r5.f56825i0
            if (r6 == 0) goto L18d
            java.lang.String r6 = "android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS"
            r4.putBoolean(r6, r12)
        L18d:
            if (r5 == 0) goto L198
            boolean r5 = r5.f56827j0
            if (r5 == 0) goto L198
            java.lang.String r5 = "android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT"
            r4.putBoolean(r5, r12)
        L198:
            java.lang.String r5 = "android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS"
            boolean r5 = r4.containsKey(r5)
            if (r5 != 0) goto L1a8
            java.lang.String r5 = "android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT"
            boolean r5 = r4.containsKey(r5)
            if (r5 == 0) goto L1af
        L1a8:
            android.support.v4.media.session.MediaSessionCompat$f r5 = r3.f29221a
            android.media.session.MediaSession r5 = r5.f29237a
            r5.setExtras(r4)
        L1af:
            if (r1 == 0) goto L27f
            de.h r1 = r0.f57303n
            r4 = 0
            if (r1 == 0) goto L1d5
            android.content.ComponentName r1 = r0.f57296f
            if (r1 != 0) goto L1bc
            r1 = r7
            goto L1cc
        L1bc:
            android.content.Intent r5 = new android.content.Intent
            r5.<init>()
            r5.setComponent(r1)
            android.content.Context r1 = r0.f57291a
            r6 = 201326592(0xc000000, float:9.8607613E-32)
            android.app.PendingIntent r1 = android.app.PendingIntent.getActivity(r1, r4, r5, r6)
        L1cc:
            if (r1 == 0) goto L1d5
            android.support.v4.media.session.MediaSessionCompat$f r3 = r3.f29221a
            android.media.session.MediaSession r3 = r3.f29237a
            r3.setSessionActivity(r1)
        L1d5:
            de.h r1 = r0.f57303n
            if (r1 == 0) goto L27e
            android.support.v4.media.session.MediaSessionCompat r3 = r0.f57305p
            if (r3 == 0) goto L27e
            if (r2 == 0) goto L27e
            be.k r5 = r2.f52775d
            if (r5 == 0) goto L27e
            boolean r1 = r1.l()
            if (r1 == 0) goto L1ec
            r8 = 0
            goto L1ee
        L1ec:
            long r8 = r2.f52776e
        L1ee:
            java.lang.String r1 = "com.google.android.gms.cast.metadata.TITLE"
            p038be.C3122k.b0(r12, r1)
            android.os.Bundle r2 = r5.f36022b
            java.lang.String r1 = r2.getString(r1)
            java.lang.String r2 = "com.google.android.gms.cast.metadata.SUBTITLE"
            p038be.C3122k.b0(r12, r2)
            android.os.Bundle r6 = r5.f36022b
            java.lang.String r2 = r6.getString(r2)
            android.support.v4.media.session.MediaSessionCompat r6 = r0.f57305p
            if (r6 != 0) goto L20a
            r6 = r7
            goto L210
        L20a:
            android.support.v4.media.session.MediaControllerCompat r6 = r6.f29222b
            android.support.v4.media.MediaMetadataCompat r6 = r6.b()
        L210:
            if (r6 != 0) goto L218
            android.support.v4.media.MediaMetadataCompat$b r6 = new android.support.v4.media.MediaMetadataCompat$b
            r6.<init>()
            goto L21e
        L218:
            android.support.v4.media.MediaMetadataCompat$b r10 = new android.support.v4.media.MediaMetadataCompat$b
            r10.<init>(r6)
            r6 = r10
        L21e:
            java.lang.String r10 = "android.media.metadata.DURATION"
            F.a<java.lang.String, java.lang.Integer> r11 = android.support.v4.media.MediaMetadataCompat.f29195d
            boolean r12 = r11.containsKey(r10)
            if (r12 == 0) goto L23d
            java.lang.Object r11 = r11.get(r10)
            java.lang.Integer r11 = (java.lang.Integer) r11
            int r11 = r11.intValue()
            if (r11 != 0) goto L235
            goto L23d
        L235:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "The android.media.metadata.DURATION key cannot be used to put a long"
            r0.<init>(r1)
            throw r0
        L23d:
            android.os.Bundle r11 = r6.f29202a
            r11.putLong(r10, r8)
            if (r1 == 0) goto L24e
            java.lang.String r8 = "android.media.metadata.TITLE"
            r6.a(r8, r1)
            java.lang.String r8 = "android.media.metadata.DISPLAY_TITLE"
            r6.a(r8, r1)
        L24e:
            if (r2 == 0) goto L255
            java.lang.String r1 = "android.media.metadata.DISPLAY_SUBTITLE"
            r6.a(r1, r2)
        L255:
            android.support.v4.media.MediaMetadataCompat r1 = new android.support.v4.media.MediaMetadataCompat
            android.os.Bundle r2 = r6.f29202a
            r1.<init>(r2)
            r3.d(r1)
            android.net.Uri r1 = r0.g(r5)
            if (r1 == 0) goto L26b
            ee.b r2 = r0.f57298h
            r2.a(r1)
            goto L26e
        L26b:
            r0.c(r7, r4)
        L26e:
            android.net.Uri r1 = r0.g(r5)
            if (r1 == 0) goto L27a
            ee.b r0 = r0.f57299i
            r0.a(r1)
            return
        L27a:
            r1 = 3
            r0.c(r7, r1)
        L27e:
            return
        L27f:
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            android.support.v4.media.MediaMetadataCompat r1 = new android.support.v4.media.MediaMetadataCompat
            r1.<init>(r0)
            r3.d(r1)
            return
        L28d:
            monitor-exit(r10)     // Catch: java.lang.Throwable -> L109
            throw r0
    }

    public final long e(java.lang.String r10, int r11, android.os.Bundle r12) {
            r9 = this;
            int r0 = r10.hashCode()
            r1 = -945151566(0xffffffffc7aa21b2, float:-87107.39)
            r2 = -1
            r3 = 2
            r4 = 1
            if (r0 == r1) goto L2b
            r1 = -945080078(0xffffffffc7ab38f2, float:-87665.89)
            if (r0 == r1) goto L21
            r1 = 235550565(0xe0a3765, float:1.7036485E-30)
            if (r0 == r1) goto L17
            goto L35
        L17:
            java.lang.String r0 = "com.google.android.gms.cast.framework.action.TOGGLE_PLAYBACK"
            boolean r10 = r10.equals(r0)
            if (r10 == 0) goto L35
            r10 = 0
            goto L36
        L21:
            java.lang.String r0 = "com.google.android.gms.cast.framework.action.SKIP_PREV"
            boolean r10 = r10.equals(r0)
            if (r10 == 0) goto L35
            r10 = r4
            goto L36
        L2b:
            java.lang.String r0 = "com.google.android.gms.cast.framework.action.SKIP_NEXT"
            boolean r10 = r10.equals(r0)
            if (r10 == 0) goto L35
            r10 = r3
            goto L36
        L35:
            r10 = r2
        L36:
            if (r10 == 0) goto Lbc
            r0 = 0
            if (r10 == r4) goto L81
            if (r10 == r3) goto L3f
            return r0
        L3f:
            de.h r9 = r9.f57303n
            if (r9 == 0) goto L7b
            boolean r10 = r9.j()
            if (r10 != 0) goto L4a
            goto L7b
        L4a:
            be.p r9 = r9.g()
            p283ne.C5538m.h(r9)
            long r10 = r9.f36072h
            r5 = 64
            long r10 = r10 & r5
            int r10 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r10 == 0) goto L5b
            goto L78
        L5b:
            int r10 = r9.f36056M
            if (r10 != 0) goto L78
            int r10 = r9.f36067c
            android.util.SparseArray r11 = r9.f36064Z
            java.lang.Object r10 = r11.get(r10)
            java.lang.Integer r10 = (java.lang.Integer) r10
            if (r10 == 0) goto L7b
            int r10 = r10.intValue()
            java.util.ArrayList r9 = r9.f36057Q
            int r9 = r9.size()
            int r9 = r9 + r2
            if (r10 >= r9) goto L7b
        L78:
            r9 = 32
            return r9
        L7b:
            java.lang.String r9 = "android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT"
            r12.putBoolean(r9, r4)
            return r0
        L81:
            de.h r9 = r9.f57303n
            if (r9 == 0) goto Lb6
            boolean r10 = r9.j()
            if (r10 != 0) goto L8c
            goto Lb6
        L8c:
            be.p r9 = r9.g()
            p283ne.C5538m.h(r9)
            long r10 = r9.f36072h
            r2 = 128(0x80, double:6.3E-322)
            long r10 = r10 & r2
            int r10 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r10 == 0) goto L9d
            goto Lb3
        L9d:
            int r10 = r9.f36056M
            if (r10 != 0) goto Lb3
            int r10 = r9.f36067c
            android.util.SparseArray r9 = r9.f36064Z
            java.lang.Object r9 = r9.get(r10)
            java.lang.Integer r9 = (java.lang.Integer) r9
            if (r9 == 0) goto Lb6
            int r9 = r9.intValue()
            if (r9 <= 0) goto Lb6
        Lb3:
            r9 = 16
            return r9
        Lb6:
            java.lang.String r9 = "android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS"
            r12.putBoolean(r9, r4)
            return r0
        Lbc:
            r9 = 3
            if (r11 != r9) goto Lc2
            r10 = 514(0x202, double:2.54E-321)
            goto Lc7
        Lc2:
            r9 = 512(0x200, double:2.53E-321)
            r7 = r9
            r9 = r11
            r10 = r7
        Lc7:
            if (r9 == r3) goto Lca
            return r10
        Lca:
            r9 = 516(0x204, double:2.55E-321)
            return r9
    }

    public final void f(android.support.v4.media.session.PlaybackStateCompat.d r21, java.lang.String r22, p082de.C4926e r23) {
            r20 = this;
            r0 = r20
            r1 = r22
            r2 = r23
            int r3 = r1.hashCode()
            r4 = 1
            java.lang.String r5 = "com.google.android.gms.cast.framework.action.REWIND"
            r6 = 2
            java.lang.String r7 = "com.google.android.gms.cast.framework.action.STOP_CASTING"
            java.lang.String r9 = "com.google.android.gms.cast.framework.action.DISCONNECT"
            java.lang.String r10 = "com.google.android.gms.cast.framework.action.FORWARD"
            switch(r3) {
                case -1699820260: goto L30;
                case -668151673: goto L28;
                case -124479363: goto L20;
                case 1362116196: goto L18;
                default: goto L17;
            }
        L17:
            goto L38
        L18:
            boolean r3 = r1.equals(r10)
            if (r3 == 0) goto L38
            r3 = 0
            goto L39
        L20:
            boolean r3 = r1.equals(r9)
            if (r3 == 0) goto L38
            r3 = 3
            goto L39
        L28:
            boolean r3 = r1.equals(r7)
            if (r3 == 0) goto L38
            r3 = r6
            goto L39
        L30:
            boolean r3 = r1.equals(r5)
            if (r3 == 0) goto L38
            r3 = r4
            goto L39
        L38:
            r3 = -1
        L39:
            android.content.Context r15 = r0.f57291a
            r16 = 10000(0x2710, double:4.9407E-320)
            de.g r11 = r0.f57295e
            java.lang.String r12 = "You must specify an action to build a CustomAction"
            r18 = 30000(0x7530, double:1.4822E-319)
            java.lang.String r13 = "You must specify a name to build a CustomAction"
            java.lang.String r14 = "You must specify an icon resource id to build a CustomAction"
            r8 = 0
            if (r3 == 0) goto L156
            if (r3 == r4) goto Lfb
            if (r3 == r6) goto Lbd
            r4 = 3
            if (r3 == r4) goto L7f
            if (r2 == 0) goto L1b0
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto L79
            java.lang.String r0 = r2.f56794c
            boolean r3 = android.text.TextUtils.isEmpty(r0)
            if (r3 != 0) goto L73
            int r2 = r2.f56793b
            if (r2 == 0) goto L6d
            android.support.v4.media.session.PlaybackStateCompat$CustomAction r3 = new android.support.v4.media.session.PlaybackStateCompat$CustomAction
            r3.<init>(r1, r0, r2, r8)
            r8 = r3
            goto L1b0
        L6d:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r14)
            throw r0
        L73:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r13)
            throw r0
        L79:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r12)
            throw r0
        L7f:
            android.support.v4.media.session.PlaybackStateCompat$CustomAction r1 = r0.f57310u
            if (r1 != 0) goto Lb9
            if (r11 == 0) goto Lb9
            android.content.res.Resources r1 = r15.getResources()
            int r2 = r11.f56822g0
            java.lang.String r1 = r1.getString(r2)
            boolean r2 = android.text.TextUtils.isEmpty(r9)
            if (r2 != 0) goto Lb3
            boolean r2 = android.text.TextUtils.isEmpty(r1)
            if (r2 != 0) goto Lad
            int r2 = r11.f56801Q
            if (r2 == 0) goto La7
            android.support.v4.media.session.PlaybackStateCompat$CustomAction r3 = new android.support.v4.media.session.PlaybackStateCompat$CustomAction
            r3.<init>(r9, r1, r2, r8)
            r0.f57310u = r3
            goto Lb9
        La7:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r14)
            throw r0
        Lad:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r13)
            throw r0
        Lb3:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r12)
            throw r0
        Lb9:
            android.support.v4.media.session.PlaybackStateCompat$CustomAction r8 = r0.f57310u
            goto L1b0
        Lbd:
            android.support.v4.media.session.PlaybackStateCompat$CustomAction r1 = r0.f57309t
            if (r1 != 0) goto Lf7
            if (r11 == 0) goto Lf7
            android.content.res.Resources r1 = r15.getResources()
            int r2 = r11.f56822g0
            java.lang.String r1 = r1.getString(r2)
            boolean r2 = android.text.TextUtils.isEmpty(r7)
            if (r2 != 0) goto Lf1
            boolean r2 = android.text.TextUtils.isEmpty(r1)
            if (r2 != 0) goto Leb
            int r2 = r11.f56801Q
            if (r2 == 0) goto Le5
            android.support.v4.media.session.PlaybackStateCompat$CustomAction r3 = new android.support.v4.media.session.PlaybackStateCompat$CustomAction
            r3.<init>(r7, r1, r2, r8)
            r0.f57309t = r3
            goto Lf7
        Le5:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r14)
            throw r0
        Leb:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r13)
            throw r0
        Lf1:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r12)
            throw r0
        Lf7:
            android.support.v4.media.session.PlaybackStateCompat$CustomAction r8 = r0.f57309t
            goto L1b0
        Lfb:
            android.support.v4.media.session.PlaybackStateCompat$CustomAction r1 = r0.f57308s
            if (r1 != 0) goto L153
            if (r11 == 0) goto L153
            ge.b r1 = p104ee.s.f57311a
            long r1 = r11.f56813c
            int r3 = (r1 > r16 ? 1 : (r1 == r16 ? 0 : -1))
            if (r3 != 0) goto L10c
            int r4 = r11.f56818e0
            goto L115
        L10c:
            int r4 = (r1 > r18 ? 1 : (r1 == r18 ? 0 : -1))
            if (r4 == 0) goto L113
            int r4 = r11.f56816d0
            goto L115
        L113:
            int r4 = r11.f56820f0
        L115:
            if (r3 != 0) goto L11a
            int r1 = r11.f56799L
            goto L123
        L11a:
            int r1 = (r1 > r18 ? 1 : (r1 == r18 ? 0 : -1))
            if (r1 == 0) goto L121
            int r1 = r11.f56798H
            goto L123
        L121:
            int r1 = r11.f56800M
        L123:
            android.content.res.Resources r2 = r15.getResources()
            java.lang.String r2 = r2.getString(r4)
            boolean r3 = android.text.TextUtils.isEmpty(r5)
            if (r3 != 0) goto L14d
            boolean r3 = android.text.TextUtils.isEmpty(r2)
            if (r3 != 0) goto L147
            if (r1 == 0) goto L141
            android.support.v4.media.session.PlaybackStateCompat$CustomAction r3 = new android.support.v4.media.session.PlaybackStateCompat$CustomAction
            r3.<init>(r5, r2, r1, r8)
            r0.f57308s = r3
            goto L153
        L141:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r14)
            throw r0
        L147:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r13)
            throw r0
        L14d:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r12)
            throw r0
        L153:
            android.support.v4.media.session.PlaybackStateCompat$CustomAction r8 = r0.f57308s
            goto L1b0
        L156:
            android.support.v4.media.session.PlaybackStateCompat$CustomAction r1 = r0.f57307r
            if (r1 != 0) goto L1ae
            if (r11 == 0) goto L1ae
            ge.b r1 = p104ee.s.f57311a
            long r1 = r11.f56813c
            int r3 = (r1 > r16 ? 1 : (r1 == r16 ? 0 : -1))
            if (r3 != 0) goto L167
            int r4 = r11.f56812b0
            goto L170
        L167:
            int r4 = (r1 > r18 ? 1 : (r1 == r18 ? 0 : -1))
            if (r4 == 0) goto L16e
            int r4 = r11.f56810a0
            goto L170
        L16e:
            int r4 = r11.f56814c0
        L170:
            if (r3 != 0) goto L175
            int r1 = r11.f56829x
            goto L17e
        L175:
            int r1 = (r1 > r18 ? 1 : (r1 == r18 ? 0 : -1))
            if (r1 == 0) goto L17c
            int r1 = r11.l
            goto L17e
        L17c:
            int r1 = r11.f56830y
        L17e:
            android.content.res.Resources r2 = r15.getResources()
            java.lang.String r2 = r2.getString(r4)
            boolean r3 = android.text.TextUtils.isEmpty(r10)
            if (r3 != 0) goto L1a8
            boolean r3 = android.text.TextUtils.isEmpty(r2)
            if (r3 != 0) goto L1a2
            if (r1 == 0) goto L19c
            android.support.v4.media.session.PlaybackStateCompat$CustomAction r3 = new android.support.v4.media.session.PlaybackStateCompat$CustomAction
            r3.<init>(r10, r2, r1, r8)
            r0.f57307r = r3
            goto L1ae
        L19c:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r14)
            throw r0
        L1a2:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r13)
            throw r0
        L1a8:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r12)
            throw r0
        L1ae:
            android.support.v4.media.session.PlaybackStateCompat$CustomAction r8 = r0.f57307r
        L1b0:
            if (r8 == 0) goto L1b9
            r0 = r21
            java.util.ArrayList r0 = r0.f29267a
            r0.add(r8)
        L1b9:
            return
    }

    public final android.net.Uri g(p038be.C3122k r2) {
            r1 = this;
            ce.c r1 = r1.f57292b
            de.a r1 = r1.f37249f
            r0 = 0
            if (r1 != 0) goto L9
            r1 = r0
            goto Ld
        L9:
            de.c r1 = r1.a0()
        Ld:
            if (r1 == 0) goto L14
            me.a r1 = p082de.C4924c.a(r2)
            goto L29
        L14:
            java.util.ArrayList r1 = r2.f36021a
            if (r1 == 0) goto L28
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L28
            r1 = 0
            java.util.ArrayList r2 = r2.f36021a
            java.lang.Object r1 = r2.get(r1)
            me.a r1 = (p265me.a) r1
            goto L29
        L28:
            r1 = r0
        L29:
            if (r1 != 0) goto L2c
            return r0
        L2c:
            android.net.Uri r1 = r1.f65467b
            return r1
    }

    public final void h() {
            r3 = this;
            ee.k r3 = r3.f57300j
            if (r3 == 0) goto L20
            r0 = 0
            java.lang.Object[] r0 = new java.lang.Object[r0]
            ge.b r1 = p104ee.r.f57290v
            java.lang.String r2 = "Stopping media notification."
            r1.a(r2, r0)
            ee.b r0 = r3.f57276j
            r0.b()
            r1 = 0
            r0.f57250e = r1
            android.app.NotificationManager r3 = r3.f57268b
            if (r3 == 0) goto L20
            java.lang.String r0 = "castMediaNotification"
            r1 = 1
            r3.cancel(r0, r1)
        L20:
            return
    }

    public final void i(boolean r5) {
            r4 = this;
            ce.c r0 = r4.f57292b
            boolean r0 = r0.f37250g
            if (r0 != 0) goto L7
            goto L2b
        L7:
            com.apple.android.music.player.fragment.d r0 = r4.l
            com.google.android.gms.internal.cast.s0 r1 = r4.f57301k
            if (r0 == 0) goto L10
            r1.removeCallbacks(r0)
        L10:
            android.content.Intent r2 = new android.content.Intent
            java.lang.Class<com.google.android.gms.cast.framework.ReconnectionService> r3 = com.google.android.gms.cast.framework.ReconnectionService.class
            android.content.Context r4 = r4.f57291a
            r2.<init>(r4, r3)
            java.lang.String r3 = r4.getPackageName()
            r2.setPackage(r3)
            r4.startService(r2)     // Catch: java.lang.IllegalStateException -> L24
            return
        L24:
            if (r5 == 0) goto L2b
            r4 = 1000(0x3e8, double:4.94E-321)
            r1.postDelayed(r0, r4)
        L2b:
            return
    }

    public final void j() {
            r2 = this;
            ce.c r0 = r2.f57292b
            boolean r0 = r0.f37250g
            if (r0 != 0) goto L7
            return
        L7:
            com.google.android.gms.internal.cast.s0 r0 = r2.f57301k
            com.apple.android.music.player.fragment.d r1 = r2.l
            r0.removeCallbacks(r1)
            android.content.Intent r0 = new android.content.Intent
            java.lang.Class<com.google.android.gms.cast.framework.ReconnectionService> r1 = com.google.android.gms.cast.framework.ReconnectionService.class
            android.content.Context r2 = r2.f57291a
            r0.<init>(r2, r1)
            java.lang.String r1 = r2.getPackageName()
            r0.setPackage(r1)
            r2.stopService(r0)
            return
    }
}
