package J4;

/* JADX INFO: renamed from: J4.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1463t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Uf.L<java.lang.String> f9003a = null;

    /* JADX INFO: renamed from: J4.t$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends java.lang.Exception {
    }

    static {
            java.lang.String r25 = "android.media.metadata.DOWNLOAD_STATUS"
            java.lang.String r26 = "androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT"
            java.lang.String r1 = "android.media.metadata.COMPOSER"
            java.lang.String r2 = "android.media.metadata.COMPILATION"
            java.lang.String r3 = "android.media.metadata.DATE"
            java.lang.String r4 = "android.media.metadata.YEAR"
            java.lang.String r5 = "android.media.metadata.GENRE"
            java.lang.String r6 = "android.media.metadata.TRACK_NUMBER"
            java.lang.String r7 = "android.media.metadata.NUM_TRACKS"
            java.lang.String r8 = "android.media.metadata.DISC_NUMBER"
            java.lang.String r9 = "android.media.metadata.ALBUM_ARTIST"
            java.lang.String r10 = "android.media.metadata.ART"
            java.lang.String r11 = "android.media.metadata.ART_URI"
            java.lang.String r12 = "android.media.metadata.ALBUM_ART"
            java.lang.String r13 = "android.media.metadata.ALBUM_ART_URI"
            java.lang.String r14 = "android.media.metadata.USER_RATING"
            java.lang.String r15 = "android.media.metadata.RATING"
            java.lang.String r16 = "android.media.metadata.DISPLAY_TITLE"
            java.lang.String r17 = "android.media.metadata.DISPLAY_SUBTITLE"
            java.lang.String r18 = "android.media.metadata.DISPLAY_DESCRIPTION"
            java.lang.String r19 = "android.media.metadata.DISPLAY_ICON"
            java.lang.String r20 = "android.media.metadata.DISPLAY_ICON_URI"
            java.lang.String r21 = "android.media.metadata.MEDIA_ID"
            java.lang.String r22 = "android.media.metadata.MEDIA_URI"
            java.lang.String r23 = "android.media.metadata.BT_FOLDER_TYPE"
            java.lang.String r24 = "android.media.metadata.ADVERTISEMENT"
            java.lang.String[] r33 = new java.lang.String[]{r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26}
            java.lang.String r27 = "android.media.metadata.TITLE"
            java.lang.String r28 = "android.media.metadata.ARTIST"
            java.lang.String r29 = "android.media.metadata.DURATION"
            java.lang.String r30 = "android.media.metadata.ALBUM"
            java.lang.String r31 = "android.media.metadata.AUTHOR"
            java.lang.String r32 = "android.media.metadata.WRITER"
            Uf.L r0 = Uf.L.B(r27, r28, r29, r30, r31, r32, r33)
            J4.C1463t.f9003a = r0
            return
    }

    public static K4.C1624d.h a(p509z3.C7059w r1, android.graphics.Bitmap r2) {
            K4.y r2 = i(r1, r2)
            z3.y r1 = r1.f86992d
            java.lang.Boolean r0 = r1.f87185r
            if (r0 == 0) goto L12
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L12
            r0 = 1
            goto L13
        L12:
            r0 = 0
        L13:
            java.lang.Boolean r1 = r1.f87186s
            if (r1 == 0) goto L1f
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L1f
            r0 = r0 | 2
        L1f:
            K4.d$h r1 = new K4.d$h
            r1.<init>(r2, r0)
            return r1
    }

    public static long b(K4.C r8, K4.z r9, long r10) {
            if (r8 != 0) goto L6
            r0 = 0
        L4:
            r2 = r0
            goto L9
        L6:
            long r0 = r8.f10509c
            goto L4
        L9:
            long r4 = c(r8, r9, r10)
            long r6 = d(r9)
            r8 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r8 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r8 != 0) goto L1f
            long r8 = java.lang.Math.max(r4, r2)
            return r8
        L1f:
            long r8 = C3.d0.k(r2, r4, r6)
            return r8
    }

    public static long c(K4.C r13, K4.z r14, long r15) {
            r0 = 0
            if (r13 != 0) goto L5
            return r0
        L5:
            r2 = 3
            r3 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            long r5 = r13.f10508b
            int r7 = r13.f10507a
            if (r7 != r2) goto L33
            int r2 = (r15 > r3 ? 1 : (r15 == r3 ? 0 : -1))
            if (r2 != 0) goto L17
            r2 = 0
            goto L1b
        L17:
            java.lang.Long r2 = java.lang.Long.valueOf(r15)
        L1b:
            if (r2 == 0) goto L22
            long r7 = r2.longValue()
            goto L29
        L22:
            long r7 = android.os.SystemClock.elapsedRealtime()
            long r9 = r13.f10514h
            long r7 = r7 - r9
        L29:
            float r2 = (float) r7
            float r13 = r13.f10510d
            float r13 = r13 * r2
            long r7 = (long) r13
            long r5 = r5 + r7
            long r5 = java.lang.Math.max(r0, r5)
        L33:
            r7 = r5
            long r11 = d(r14)
            int r13 = (r11 > r3 ? 1 : (r11 == r3 ? 0 : -1))
            if (r13 != 0) goto L41
            long r13 = java.lang.Math.max(r0, r7)
            return r13
        L41:
            r9 = 0
            long r13 = C3.d0.k(r7, r9, r11)
            return r13
    }

    public static long d(K4.z r6) {
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r6 == 0) goto L1e
            android.os.Bundle r2 = r6.f10684a
            java.lang.String r3 = "android.media.metadata.DURATION"
            boolean r2 = r2.containsKey(r3)
            if (r2 != 0) goto L12
            goto L1e
        L12:
            long r2 = r6.a(r3)
            r4 = 0
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r6 > 0) goto L1d
            return r0
        L1d:
            return r2
        L1e:
            return r0
    }

    public static long e(int r2) {
            switch(r2) {
                case 0: goto L21;
                case 1: goto L1e;
                case 2: goto L1b;
                case 3: goto L18;
                case 4: goto L15;
                case 5: goto L12;
                case 6: goto Lf;
                default: goto L3;
            }
        L3:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Unrecognized FolderType: "
            java.lang.String r2 = F9.c.a(r2, r1)
            r0.<init>(r2)
            throw r0
        Lf:
            r0 = 6
            return r0
        L12:
            r0 = 5
            return r0
        L15:
            r0 = 4
            return r0
        L18:
            r0 = 3
            return r0
        L1b:
            r0 = 2
            return r0
        L1e:
            r0 = 1
            return r0
        L21:
            r0 = 0
            return r0
    }

    public static int f(long r4) {
            r0 = 0
            int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            r2 = 1
            int r0 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r0 != 0) goto L10
            r4 = 1
            return r4
        L10:
            r2 = 2
            int r0 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r0 != 0) goto L18
            r4 = 2
            return r4
        L18:
            r2 = 3
            int r0 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r0 != 0) goto L20
            r4 = 3
            return r4
        L20:
            r2 = 4
            int r0 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r0 != 0) goto L28
            r4 = 4
            return r4
        L28:
            r2 = 5
            int r0 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r0 != 0) goto L30
            r4 = 5
            return r4
        L30:
            r2 = 6
            int r4 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r4 != 0) goto L38
            r4 = 6
            return r4
        L38:
            return r1
    }

    public static int g(int r2) {
            r0 = -110(0xffffffffffffff92, float:NaN)
            if (r2 == r0) goto L2c
            r0 = -109(0xffffffffffffff93, float:NaN)
            if (r2 == r0) goto L29
            r0 = -6
            if (r2 == r0) goto L27
            r0 = -2
            r1 = 1
            if (r2 == r0) goto L26
            if (r2 == r1) goto L23
            switch(r2) {
                case -107: goto L20;
                case -106: goto L1e;
                case -105: goto L1c;
                case -104: goto L1a;
                case -103: goto L18;
                case -102: goto L16;
                default: goto L14;
            }
        L14:
            r2 = 0
            return r2
        L16:
            r2 = 3
            return r2
        L18:
            r2 = 4
            return r2
        L1a:
            r2 = 5
            return r2
        L1c:
            r2 = 6
            return r2
        L1e:
            r2 = 7
            return r2
        L20:
            r2 = 9
            return r2
        L23:
            r2 = 10
            return r2
        L26:
            return r1
        L27:
            r2 = 2
            return r2
        L29:
            r2 = 11
            return r2
        L2c:
            r2 = 8
            return r2
    }

    public static J4.A1.a h(android.content.Context r4, android.os.Bundle r5) {
            java.lang.String r0 = "androidx.media.MediaBrowserCompat.Extras.KEY_ROOT_CHILDREN_SUPPORTED_FLAGS"
            if (r5 != 0) goto L6
            r4 = 0
            return r4
        L6:
            r1 = 0
            java.lang.ClassLoader r4 = r4.getClassLoader()     // Catch: java.lang.Exception -> L3c
            r5.setClassLoader(r4)     // Catch: java.lang.Exception -> L3c
            r4 = -1
            int r4 = r5.getInt(r0, r4)     // Catch: java.lang.Exception -> L3c
            if (r4 < 0) goto L22
            r5.remove(r0)     // Catch: java.lang.Exception -> L3c
            java.lang.String r0 = "androidx.media3.session.LibraryParams.Extras.KEY_ROOT_CHILDREN_BROWSABLE_ONLY"
            r2 = 1
            if (r4 != r2) goto L1e
            goto L1f
        L1e:
            r2 = r1
        L1f:
            r5.putBoolean(r0, r2)     // Catch: java.lang.Exception -> L3c
        L22:
            android.os.Bundle r4 = android.os.Bundle.EMPTY     // Catch: java.lang.Exception -> L3c
            java.lang.String r4 = "android.service.media.extra.RECENT"
            boolean r4 = r5.getBoolean(r4)     // Catch: java.lang.Exception -> L3c
            java.lang.String r0 = "android.service.media.extra.OFFLINE"
            boolean r0 = r5.getBoolean(r0)     // Catch: java.lang.Exception -> L3c
            java.lang.String r2 = "android.service.media.extra.SUGGESTED"
            boolean r2 = r5.getBoolean(r2)     // Catch: java.lang.Exception -> L3c
            J4.A1$a r3 = new J4.A1$a     // Catch: java.lang.Exception -> L3c
            r3.<init>(r5, r4, r0, r2)     // Catch: java.lang.Exception -> L3c
            return r3
        L3c:
            android.os.Bundle r4 = android.os.Bundle.EMPTY
            J4.A1$a r4 = new J4.A1$a
            r4.<init>(r5, r1, r1, r1)
            return r4
    }

    public static K4.y i(p509z3.C7059w r17, android.graphics.Bitmap r18) {
            r0 = r17
            r2 = 3
            r3 = -1
            r4 = 0
            r5 = 1
            java.lang.String r6 = r0.f86989a
            java.lang.String r7 = ""
            boolean r6 = r6.equals(r7)
            r7 = 0
            if (r6 == 0) goto L13
            r9 = r7
            goto L16
        L13:
            java.lang.String r6 = r0.f86989a
            r9 = r6
        L16:
            if (r18 == 0) goto L1b
            r13 = r18
            goto L1c
        L1b:
            r13 = r7
        L1c:
            z3.y r6 = r0.f86992d
            android.os.Bundle r8 = r6.f87167J
            if (r8 == 0) goto L28
            android.os.Bundle r10 = new android.os.Bundle
            r10.<init>(r8)
            r8 = r10
        L28:
            java.lang.Integer r10 = r6.f87184q
            if (r10 == 0) goto L34
            int r11 = r10.intValue()
            if (r11 == r3) goto L34
            r11 = r5
            goto L35
        L34:
            r11 = r4
        L35:
            java.lang.Integer r12 = r6.f87166I
            if (r12 == 0) goto L3b
            r14 = r5
            goto L3c
        L3b:
            r14 = r4
        L3c:
            if (r11 != 0) goto L40
            if (r14 == 0) goto L68
        L40:
            if (r8 != 0) goto L47
            android.os.Bundle r8 = new android.os.Bundle
            r8.<init>()
        L47:
            if (r11 == 0) goto L59
            r10.getClass()
            int r10 = r10.intValue()
            long r10 = e(r10)
            java.lang.String r15 = "android.media.extra.BT_FOLDER_TYPE"
            r8.putLong(r15, r10)
        L59:
            if (r14 == 0) goto L68
            r12.getClass()
            int r10 = r12.intValue()
            long r10 = (long) r10
            java.lang.String r12 = "androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT"
            r8.putLong(r12, r10)
        L68:
            Uf.E<java.lang.String> r10 = r6.f87168K
            boolean r11 = r10.isEmpty()
            if (r11 != 0) goto L81
            if (r8 != 0) goto L77
            android.os.Bundle r8 = new android.os.Bundle
            r8.<init>()
        L77:
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>(r10)
            java.lang.String r10 = "androidx.media.utils.extras.CUSTOM_BROWSER_ACTION_ID_LIST"
            r8.putStringArrayList(r10, r11)
        L81:
            java.lang.CharSequence r10 = r6.f87169a
            java.lang.CharSequence r11 = r6.f87175g
            java.lang.CharSequence r12 = r6.f87174f
            java.lang.CharSequence r14 = r6.f87173e
            if (r14 == 0) goto L9e
            if (r8 != 0) goto L92
            android.os.Bundle r8 = new android.os.Bundle
            r8.<init>()
        L92:
            java.lang.String r1 = "androidx.media3.mediadescriptioncompat.title"
            r8.putCharSequence(r1, r10)
            r10 = r12
            r12 = r11
            r11 = r10
            r10 = r14
        L9b:
            r15 = r8
            goto L156
        L9e:
            java.lang.CharSequence[] r14 = new java.lang.CharSequence[r2]
            r1 = r4
            r15 = r1
            r16 = 2
        La4:
            if (r15 >= r2) goto L14a
            java.lang.String[] r2 = K4.z.f10683e
            int r3 = r2.length
            if (r1 >= r3) goto L14a
            int r3 = r1 + 1
            r1 = r2[r1]
            r1.getClass()
            int r2 = r1.hashCode()
            switch(r2) {
                case -1853648227: goto L117;
                case -1850878751: goto L10c;
                case -1224124471: goto L100;
                case 194702059: goto Lf5;
                case 1058837545: goto Lea;
                case 1684534006: goto Ldf;
                case 1879671865: goto Ld4;
                case 1897146402: goto Lc9;
                case 1965214221: goto Lbc;
                default: goto Lb9;
            }
        Lb9:
            r1 = -1
            goto L121
        Lbc:
            java.lang.String r2 = "android.media.metadata.ALBUM_ARTIST"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto Lc5
            goto Lb9
        Lc5:
            r1 = 8
            goto L121
        Lc9:
            java.lang.String r2 = "android.media.metadata.TITLE"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto Ld2
            goto Lb9
        Ld2:
            r1 = 7
            goto L121
        Ld4:
            java.lang.String r2 = "android.media.metadata.ALBUM"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto Ldd
            goto Lb9
        Ldd:
            r1 = 6
            goto L121
        Ldf:
            java.lang.String r2 = "android.media.metadata.COMPOSER"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto Le8
            goto Lb9
        Le8:
            r1 = 5
            goto L121
        Lea:
            java.lang.String r2 = "android.media.metadata.DISPLAY_DESCRIPTION"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto Lf3
            goto Lb9
        Lf3:
            r1 = 4
            goto L121
        Lf5:
            java.lang.String r2 = "android.media.metadata.DISPLAY_SUBTITLE"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto Lfe
            goto Lb9
        Lfe:
            r1 = 3
            goto L121
        L100:
            java.lang.String r2 = "android.media.metadata.WRITER"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L109
            goto Lb9
        L109:
            r1 = r16
            goto L121
        L10c:
            java.lang.String r2 = "android.media.metadata.AUTHOR"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L115
            goto Lb9
        L115:
            r1 = r5
            goto L121
        L117:
            java.lang.String r2 = "android.media.metadata.ARTIST"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L120
            goto Lb9
        L120:
            r1 = r4
        L121:
            switch(r1) {
                case 0: goto L138;
                case 1: goto L124;
                case 2: goto L135;
                case 3: goto L133;
                case 4: goto L131;
                case 5: goto L12e;
                case 6: goto L12b;
                case 7: goto L129;
                case 8: goto L126;
                default: goto L124;
            }
        L124:
            r1 = r7
            goto L13a
        L126:
            java.lang.CharSequence r1 = r6.f87172d
            goto L13a
        L129:
            r1 = r10
            goto L13a
        L12b:
            java.lang.CharSequence r1 = r6.f87171c
            goto L13a
        L12e:
            java.lang.CharSequence r1 = r6.f87159B
            goto L13a
        L131:
            r1 = r11
            goto L13a
        L133:
            r1 = r12
            goto L13a
        L135:
            java.lang.CharSequence r1 = r6.f87158A
            goto L13a
        L138:
            java.lang.CharSequence r1 = r6.f87170b
        L13a:
            boolean r2 = android.text.TextUtils.isEmpty(r1)
            if (r2 != 0) goto L145
            int r2 = r15 + 1
            r14[r15] = r1
            r15 = r2
        L145:
            r1 = r3
            r2 = 3
            r3 = -1
            goto La4
        L14a:
            r1 = r14[r4]
            r12 = r14[r5]
            r11 = r14[r16]
            r10 = r12
            r12 = r11
            r11 = r10
            r10 = r1
            goto L9b
        L156:
            z3.w$h r0 = r0.f86994f
            android.net.Uri r0 = r0.f87094a
            K4.y r8 = new K4.y
            android.net.Uri r14 = r6.f87181n
            r16 = r0
            r8.<init>(r9, r10, r11, r12, r13, r14, r15, r16)
            return r8
    }

    public static p509z3.C7059w j(K4.y r10) {
            r10.getClass()
            z3.w$c$a r0 = new z3.w$c$a
            r0.<init>()
            Uf.m0 r1 = Uf.m0.f22823g
            Uf.E$b r1 = Uf.E.f22670b
            Uf.l0 r1 = Uf.l0.f22820e
            java.util.List r1 = java.util.Collections.EMPTY_LIST
            z3.w$f$a r1 = new z3.w$f$a
            r1.<init>()
            z3.w$h r2 = p509z3.C7059w.h.f87090d
            java.lang.String r2 = r10.f10672a
            if (r2 != 0) goto L1d
            java.lang.String r2 = ""
        L1d:
            r4 = r2
            z3.w$h$a r2 = new z3.w$h$a
            r2.<init>()
            android.net.Uri r3 = r10.f10680j
            r2.f87097a = r3
            z3.w$h r9 = new z3.w$h
            r9.<init>(r2)
            r2 = 0
            z3.y r10 = l(r10, r2)
            z3.w r3 = new z3.w
            z3.w$d r5 = new z3.w$d
            r5.<init>(r0)
            z3.w$f r7 = new z3.w$f
            r7.<init>(r1)
            if (r10 == 0) goto L41
        L3f:
            r8 = r10
            goto L44
        L41:
            z3.y r10 = p509z3.y.f87122L
            goto L3f
        L44:
            r6 = 0
            r3.<init>(r4, r5, r6, r7, r8, r9)
            return r3
    }

    public static p509z3.C7059w k(java.lang.String r11, K4.z r12, int r13) {
            z3.w$c$a r0 = new z3.w$c$a
            r0.<init>()
            Uf.m0 r1 = Uf.m0.f22823g
            Uf.E$b r1 = Uf.E.f22670b
            Uf.l0 r1 = Uf.l0.f22820e
            java.util.List r1 = java.util.Collections.EMPTY_LIST
            Uf.l0 r1 = Uf.l0.f22820e
            z3.w$f$a r1 = new z3.w$f$a
            r1.<init>()
            z3.w$h r2 = p509z3.C7059w.h.f87090d
            r3 = 0
            if (r11 == 0) goto L1a
            goto L1b
        L1a:
            r11 = r3
        L1b:
            android.os.Bundle r4 = r12.f10684a
            java.lang.String r5 = "android.media.metadata.MEDIA_URI"
            java.lang.CharSequence r4 = r4.getCharSequence(r5)
            if (r4 == 0) goto L29
            java.lang.String r3 = r4.toString()
        L29:
            if (r3 == 0) goto L3d
            z3.w$h$a r2 = new z3.w$h$a
            r2.<init>()
            android.net.Uri r3 = android.net.Uri.parse(r3)
            r2.f87097a = r3
            z3.w$h r3 = new z3.w$h
            r3.<init>(r2)
            r10 = r3
            goto L3e
        L3d:
            r10 = r2
        L3e:
            z3.y r12 = m(r12, r13)
            z3.w r4 = new z3.w
            if (r11 == 0) goto L48
        L46:
            r5 = r11
            goto L4b
        L48:
            java.lang.String r11 = ""
            goto L46
        L4b:
            z3.w$d r6 = new z3.w$d
            r6.<init>(r0)
            z3.w$f r8 = new z3.w$f
            r8.<init>(r1)
            if (r12 == 0) goto L59
        L57:
            r9 = r12
            goto L5c
        L59:
            z3.y r12 = p509z3.y.f87122L
            goto L57
        L5c:
            r7 = 0
            r4.<init>(r5, r6, r7, r8, r9, r10)
            return r4
    }

    public static p509z3.y l(K4.y r5, int r6) {
            if (r5 != 0) goto L5
            z3.y r5 = p509z3.y.f87122L
            return r5
        L5:
            z3.y$a r0 = new z3.y$a
            r0.<init>()
            java.lang.CharSequence r1 = r5.f10674c
            r0.f87208f = r1
            java.lang.CharSequence r1 = r5.f10675d
            r0.f87209g = r1
            android.net.Uri r1 = r5.f10678g
            r0.f87215n = r1
            r1 = 0
            switch(r6) {
                case 1: goto L1c;
                case 2: goto L1c;
                case 3: goto L1c;
                case 4: goto L1c;
                case 5: goto L1c;
                case 6: goto L1c;
                default: goto L1a;
            }
        L1a:
            r2 = r1
            goto L23
        L1c:
            K4.D r2 = new K4.D
            r3 = -1082130432(0xffffffffbf800000, float:-1.0)
            r2.<init>(r6, r3)
        L23:
            z3.G r6 = q(r2)
            r0.f87211i = r6
            android.graphics.Bitmap r6 = r5.f10676e
            if (r6 != 0) goto L2f
            r6 = r1
            goto L5b
        L2f:
            byte[] r2 = r5.f10677f
            if (r2 != 0) goto L59
            java.io.ByteArrayOutputStream r2 = new java.io.ByteArrayOutputStream     // Catch: java.io.IOException -> L48
            r2.<init>()     // Catch: java.io.IOException -> L48
            android.graphics.Bitmap$CompressFormat r3 = android.graphics.Bitmap.CompressFormat.PNG     // Catch: java.lang.Throwable -> L4a
            r4 = 0
            r6.compress(r3, r4, r2)     // Catch: java.lang.Throwable -> L4a
            byte[] r6 = r2.toByteArray()     // Catch: java.lang.Throwable -> L4a
            r5.f10677f = r6     // Catch: java.lang.Throwable -> L4a
            r2.close()     // Catch: java.io.IOException -> L48
            goto L59
        L48:
            r6 = move-exception
            goto L54
        L4a:
            r6 = move-exception
            r2.close()     // Catch: java.lang.Throwable -> L4f
            goto L53
        L4f:
            r2 = move-exception
            r6.addSuppressed(r2)     // Catch: java.io.IOException -> L48
        L53:
            throw r6     // Catch: java.io.IOException -> L48
        L54:
            java.lang.String r2 = "Failed to compress MediaDescriptionCompat artwork"
            C3.C1005x.h(r2, r6)
        L59:
            byte[] r6 = r5.f10677f
        L5b:
            if (r6 == 0) goto L65
            r2 = 3
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r0.b(r6, r2)
        L65:
            android.os.Bundle r6 = r5.f10679h
            if (r6 != 0) goto L6a
            goto L6f
        L6a:
            android.os.Bundle r1 = new android.os.Bundle
            r1.<init>(r6)
        L6f:
            if (r1 == 0) goto L8a
            java.lang.String r6 = "android.media.extra.BT_FOLDER_TYPE"
            boolean r2 = r1.containsKey(r6)
            if (r2 == 0) goto L8a
            long r2 = r1.getLong(r6)
            int r2 = f(r2)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r0.f87218q = r2
            r1.remove(r6)
        L8a:
            java.lang.Boolean r6 = java.lang.Boolean.FALSE
            r0.f87219r = r6
            if (r1 == 0) goto La6
            java.lang.String r6 = "androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT"
            boolean r2 = r1.containsKey(r6)
            if (r2 == 0) goto La6
            long r2 = r1.getLong(r6)
            int r2 = (int) r2
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r0.f87200H = r2
            r1.remove(r6)
        La6:
            if (r1 == 0) goto Lc1
            java.lang.String r6 = "androidx.media.utils.extras.CUSTOM_BROWSER_ACTION_ID_LIST"
            boolean r2 = r1.containsKey(r6)
            if (r2 == 0) goto Lc1
            java.util.ArrayList r6 = r1.getStringArrayList(r6)
            r6.getClass()
            Uf.E r6 = Uf.E.y(r6)
            Uf.E r6 = Uf.E.y(r6)
            r0.f87202J = r6
        Lc1:
            java.lang.CharSequence r5 = r5.f10673b
            if (r1 == 0) goto Ld9
            java.lang.String r6 = "androidx.media3.mediadescriptioncompat.title"
            boolean r2 = r1.containsKey(r6)
            if (r2 == 0) goto Ld9
            java.lang.CharSequence r2 = r1.getCharSequence(r6)
            r0.f87203a = r2
            r0.f87207e = r5
            r1.remove(r6)
            goto Ldb
        Ld9:
            r0.f87203a = r5
        Ldb:
            if (r1 == 0) goto Le5
            boolean r5 = r1.isEmpty()
            if (r5 != 0) goto Le5
            r0.f87201I = r1
        Le5:
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            r0.f87220s = r5
            z3.y r5 = new z3.y
            r5.<init>(r0)
            return r5
    }

    public static p509z3.y m(K4.z r12, int r13) {
            java.lang.String r0 = "Failed to retrieve a key as Rating."
            if (r12 != 0) goto L7
            z3.y r12 = p509z3.y.f87122L
            return r12
        L7:
            z3.y$a r1 = new z3.y$a
            r1.<init>()
            java.lang.String r2 = "android.media.metadata.DISPLAY_TITLE"
            android.os.Bundle r3 = r12.f10684a
            java.lang.CharSequence r2 = r3.getCharSequence(r2)
            r4 = 3
            r5 = 0
            if (r2 == 0) goto L25
            java.lang.String r6 = "android.media.metadata.DISPLAY_SUBTITLE"
            java.lang.CharSequence r6 = r3.getCharSequence(r6)
            java.lang.String r7 = "android.media.metadata.DISPLAY_DESCRIPTION"
            java.lang.CharSequence r7 = r3.getCharSequence(r7)
            goto L51
        L25:
            java.lang.CharSequence[] r2 = new java.lang.CharSequence[r4]
            r6 = r5
            r7 = r6
        L29:
            if (r6 >= r4) goto L45
            java.lang.String[] r8 = K4.z.f10683e
            int r9 = r8.length
            if (r7 >= r9) goto L45
            int r9 = r7 + 1
            r7 = r8[r7]
            java.lang.CharSequence r7 = r3.getCharSequence(r7)
            boolean r8 = android.text.TextUtils.isEmpty(r7)
            if (r8 != 0) goto L43
            int r8 = r6 + 1
            r2[r6] = r7
            r6 = r8
        L43:
            r7 = r9
            goto L29
        L45:
            r6 = r2[r5]
            r7 = 1
            r7 = r2[r7]
            r8 = 2
            r2 = r2[r8]
            r11 = r7
            r7 = r2
            r2 = r6
            r6 = r11
        L51:
            java.lang.String r8 = "android.media.metadata.TITLE"
            java.lang.CharSequence r8 = r3.getCharSequence(r8)
            if (r8 == 0) goto L5a
            goto L5b
        L5a:
            r8 = r2
        L5b:
            r1.f87203a = r8
            r1.f87207e = r2
            r1.f87208f = r6
            r1.f87209g = r7
            java.lang.String r2 = "android.media.metadata.ARTIST"
            java.lang.CharSequence r2 = r3.getCharSequence(r2)
            r1.f87204b = r2
            java.lang.String r2 = "android.media.metadata.ALBUM"
            java.lang.CharSequence r2 = r3.getCharSequence(r2)
            r1.f87205c = r2
            java.lang.String r2 = "android.media.metadata.ALBUM_ARTIST"
            java.lang.CharSequence r2 = r3.getCharSequence(r2)
            r1.f87206d = r2
            java.lang.String r2 = "android.media.metadata.RATING"
            r6 = 0
            android.os.Parcelable r2 = r3.getParcelable(r2)     // Catch: java.lang.Exception -> L87
            K4.D r2 = K4.D.a(r2)     // Catch: java.lang.Exception -> L87
            goto L8c
        L87:
            r2 = move-exception
            C3.C1005x.h(r0, r2)
            r2 = r6
        L8c:
            z3.G r2 = q(r2)
            r1.f87212j = r2
            java.lang.String r2 = "android.media.metadata.DURATION"
            boolean r7 = r3.containsKey(r2)
            if (r7 == 0) goto Lab
            long r7 = r12.a(r2)
            r9 = 0
            int r2 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r2 < 0) goto Lab
            java.lang.Long r2 = java.lang.Long.valueOf(r7)
            r1.c(r2)
        Lab:
            java.lang.String r2 = "android.media.metadata.USER_RATING"
            android.os.Parcelable r2 = r3.getParcelable(r2)     // Catch: java.lang.Exception -> Lb6
            K4.D r0 = K4.D.a(r2)     // Catch: java.lang.Exception -> Lb6
            goto Lbb
        Lb6:
            r2 = move-exception
            C3.C1005x.h(r0, r2)
            r0 = r6
        Lbb:
            z3.G r0 = q(r0)
            if (r0 == 0) goto Lc4
            r1.f87211i = r0
            goto Ld6
        Lc4:
            switch(r13) {
                case 1: goto Lc9;
                case 2: goto Lc9;
                case 3: goto Lc9;
                case 4: goto Lc9;
                case 5: goto Lc9;
                case 6: goto Lc9;
                default: goto Lc7;
            }
        Lc7:
            r0 = r6
            goto Ld0
        Lc9:
            K4.D r0 = new K4.D
            r2 = -1082130432(0xffffffffbf800000, float:-1.0)
            r0.<init>(r13, r2)
        Ld0:
            z3.G r13 = q(r0)
            r1.f87211i = r13
        Ld6:
            java.lang.String r13 = "android.media.metadata.YEAR"
            boolean r0 = r3.containsKey(r13)
            if (r0 == 0) goto Le9
            long r7 = r12.a(r13)
            int r13 = (int) r7
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)
            r1.f87221t = r13
        Le9:
            java.lang.String r13 = "android.media.metadata.DISPLAY_ICON_URI"
            java.lang.String r0 = "android.media.metadata.ALBUM_ART_URI"
            java.lang.String r2 = "android.media.metadata.ART_URI"
            java.lang.String[] r13 = new java.lang.String[]{r13, r0, r2}
            r0 = r5
        Lf4:
            if (r0 >= r4) goto L10c
            r2 = r13[r0]
            boolean r7 = r3.containsKey(r2)
            if (r7 == 0) goto L109
            java.lang.CharSequence r13 = r3.getCharSequence(r2)
            if (r13 == 0) goto L10c
            java.lang.String r13 = r13.toString()
            goto L10d
        L109:
            int r0 = r0 + 1
            goto Lf4
        L10c:
            r13 = r6
        L10d:
            if (r13 == 0) goto L114
            android.net.Uri r13 = android.net.Uri.parse(r13)
            goto L115
        L114:
            r13 = r6
        L115:
            if (r13 == 0) goto L119
            r1.f87215n = r13
        L119:
            android.graphics.Bitmap r13 = r12.b()
            if (r13 != 0) goto L120
            goto L14b
        L120:
            byte[] r0 = r12.f10686c
            if (r0 != 0) goto L149
            java.io.ByteArrayOutputStream r0 = new java.io.ByteArrayOutputStream     // Catch: java.io.IOException -> L138
            r0.<init>()     // Catch: java.io.IOException -> L138
            android.graphics.Bitmap$CompressFormat r2 = android.graphics.Bitmap.CompressFormat.PNG     // Catch: java.lang.Throwable -> L13a
            r13.compress(r2, r5, r0)     // Catch: java.lang.Throwable -> L13a
            byte[] r13 = r0.toByteArray()     // Catch: java.lang.Throwable -> L13a
            r12.f10686c = r13     // Catch: java.lang.Throwable -> L13a
            r0.close()     // Catch: java.io.IOException -> L138
            goto L149
        L138:
            r13 = move-exception
            goto L144
        L13a:
            r13 = move-exception
            r0.close()     // Catch: java.lang.Throwable -> L13f
            goto L143
        L13f:
            r0 = move-exception
            r13.addSuppressed(r0)     // Catch: java.io.IOException -> L138
        L143:
            throw r13     // Catch: java.io.IOException -> L138
        L144:
            java.lang.String r0 = "Failed to compress MediaMetadataCompat artwork"
            C3.C1005x.h(r0, r13)
        L149:
            byte[] r6 = r12.f10686c
        L14b:
            if (r6 == 0) goto L154
            java.lang.Integer r13 = java.lang.Integer.valueOf(r4)
            r1.b(r6, r13)
        L154:
            java.lang.String r13 = "android.media.metadata.BT_FOLDER_TYPE"
            boolean r0 = r3.containsKey(r13)
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r0)
            r1.f87219r = r2
            if (r0 == 0) goto L170
            long r4 = r12.a(r13)
            int r13 = f(r4)
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)
            r1.f87218q = r13
        L170:
            java.lang.String r13 = "androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT"
            boolean r0 = r3.containsKey(r13)
            if (r0 == 0) goto L183
            long r12 = r12.a(r13)
            int r12 = (int) r12
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            r1.f87200H = r12
        L183:
            java.lang.Boolean r12 = java.lang.Boolean.TRUE
            r1.f87220s = r12
            android.os.Bundle r12 = new android.os.Bundle
            r12.<init>(r3)
            Uf.L<java.lang.String> r13 = J4.C1463t.f9003a
            Uf.z0 r13 = r13.r()
        L192:
            boolean r0 = r13.hasNext()
            if (r0 == 0) goto L1a2
            java.lang.Object r0 = r13.next()
            java.lang.String r0 = (java.lang.String) r0
            r12.remove(r0)
            goto L192
        L1a2:
            boolean r13 = r12.isEmpty()
            if (r13 != 0) goto L1aa
            r1.f87201I = r12
        L1aa:
            z3.y r12 = new z3.y
            r12.<init>(r1)
            return r12
    }

    public static K4.z n(p509z3.y r3, java.lang.String r4, android.net.Uri r5, long r6, android.graphics.Bitmap r8) {
            K4.z$b r0 = new K4.z$b
            r0.<init>()
            java.lang.String r1 = "android.media.metadata.MEDIA_ID"
            r0.d(r1, r4)
            java.lang.CharSequence r4 = r3.f87169a
            if (r4 == 0) goto L13
            java.lang.String r1 = "android.media.metadata.TITLE"
            r0.e(r4, r1)
        L13:
            java.lang.CharSequence r4 = r3.f87173e
            if (r4 == 0) goto L1c
            java.lang.String r1 = "android.media.metadata.DISPLAY_TITLE"
            r0.e(r4, r1)
        L1c:
            java.lang.CharSequence r4 = r3.f87174f
            if (r4 == 0) goto L25
            java.lang.String r1 = "android.media.metadata.DISPLAY_SUBTITLE"
            r0.e(r4, r1)
        L25:
            java.lang.CharSequence r4 = r3.f87175g
            if (r4 == 0) goto L2e
            java.lang.String r1 = "android.media.metadata.DISPLAY_DESCRIPTION"
            r0.e(r4, r1)
        L2e:
            java.lang.CharSequence r4 = r3.f87170b
            if (r4 == 0) goto L37
            java.lang.String r1 = "android.media.metadata.ARTIST"
            r0.e(r4, r1)
        L37:
            java.lang.CharSequence r4 = r3.f87171c
            if (r4 == 0) goto L40
            java.lang.String r1 = "android.media.metadata.ALBUM"
            r0.e(r4, r1)
        L40:
            java.lang.CharSequence r4 = r3.f87172d
            if (r4 == 0) goto L49
            java.lang.String r1 = "android.media.metadata.ALBUM_ARTIST"
            r0.e(r4, r1)
        L49:
            java.lang.Integer r4 = r3.f87188u
            if (r4 == 0) goto L57
            int r4 = r4.intValue()
            long r1 = (long) r4
            java.lang.String r4 = "android.media.metadata.YEAR"
            r0.b(r4, r1)
        L57:
            java.lang.CharSequence r4 = r3.f87158A
            if (r4 == 0) goto L60
            java.lang.String r1 = "android.media.metadata.WRITER"
            r0.e(r4, r1)
        L60:
            java.lang.CharSequence r4 = r3.f87159B
            if (r4 == 0) goto L69
            java.lang.String r1 = "android.media.metadata.COMPOSER"
            r0.e(r4, r1)
        L69:
            if (r5 == 0) goto L74
            java.lang.String r4 = "android.media.metadata.MEDIA_URI"
            java.lang.String r5 = r5.toString()
            r0.d(r4, r5)
        L74:
            android.net.Uri r4 = r3.f87181n
            if (r4 == 0) goto L93
            java.lang.String r5 = "android.media.metadata.DISPLAY_ICON_URI"
            java.lang.String r1 = r4.toString()
            r0.d(r5, r1)
            java.lang.String r5 = "android.media.metadata.ALBUM_ART_URI"
            java.lang.String r1 = r4.toString()
            r0.d(r5, r1)
            java.lang.String r5 = "android.media.metadata.ART_URI"
            java.lang.String r4 = r4.toString()
            r0.d(r5, r4)
        L93:
            if (r8 == 0) goto L9f
            java.lang.String r4 = "android.media.metadata.DISPLAY_ICON"
            r0.a(r4, r8)
            java.lang.String r4 = "android.media.metadata.ALBUM_ART"
            r0.a(r4, r8)
        L9f:
            java.lang.Integer r4 = r3.f87184q
            if (r4 == 0) goto Lb7
            int r5 = r4.intValue()
            r8 = -1
            if (r5 == r8) goto Lb7
            int r4 = r4.intValue()
            long r4 = e(r4)
            java.lang.String r8 = "android.media.metadata.BT_FOLDER_TYPE"
            r0.b(r8, r4)
        Lb7:
            r4 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r8 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r8 != 0) goto Lc8
            java.lang.Long r8 = r3.f87176h
            if (r8 == 0) goto Lc8
            long r6 = r8.longValue()
        Lc8:
            int r4 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r4 == 0) goto Lcd
            goto Lcf
        Lcd:
            r6 = -1
        Lcf:
            java.lang.String r4 = "android.media.metadata.DURATION"
            r0.b(r4, r6)
            z3.G r4 = r3.f87177i
            K4.D r4 = r(r4)
            if (r4 == 0) goto Le1
            java.lang.String r5 = "android.media.metadata.USER_RATING"
            r0.c(r5, r4)
        Le1:
            z3.G r4 = r3.f87178j
            K4.D r4 = r(r4)
            if (r4 == 0) goto Lee
            java.lang.String r5 = "android.media.metadata.RATING"
            r0.c(r5, r4)
        Lee:
            java.lang.Integer r4 = r3.f87166I
            if (r4 == 0) goto Lfc
            int r4 = r4.intValue()
            long r4 = (long) r4
            java.lang.String r6 = "androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT"
            r0.b(r6, r4)
        Lfc:
            android.os.Bundle r3 = r3.f87167J
            if (r3 == 0) goto L13f
            java.util.Set r4 = r3.keySet()
            java.util.Iterator r4 = r4.iterator()
        L108:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L13f
            java.lang.Object r5 = r4.next()
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r6 = r3.get(r5)
            if (r6 == 0) goto L139
            boolean r7 = r6 instanceof java.lang.CharSequence
            if (r7 == 0) goto L11f
            goto L139
        L11f:
            boolean r7 = r6 instanceof java.lang.Byte
            if (r7 != 0) goto L12f
            boolean r7 = r6 instanceof java.lang.Short
            if (r7 != 0) goto L12f
            boolean r7 = r6 instanceof java.lang.Integer
            if (r7 != 0) goto L12f
            boolean r7 = r6 instanceof java.lang.Long
            if (r7 == 0) goto L108
        L12f:
            java.lang.Number r6 = (java.lang.Number) r6
            long r6 = r6.longValue()
            r0.b(r5, r6)
            goto L108
        L139:
            java.lang.CharSequence r6 = (java.lang.CharSequence) r6
            r0.e(r6, r5)
            goto L108
        L13f:
            K4.z r3 = new K4.z
            android.os.Bundle r4 = r0.f10687a
            r3.<init>(r4)
            return r3
    }

    public static p509z3.D o(K4.C r10, android.content.Context r11) {
            r0 = 0
            if (r10 == 0) goto L44
            r1 = 7
            int r2 = r10.f10507a
            if (r2 == r1) goto L9
            goto L44
        L9:
            int r1 = r10.f10512f
            java.lang.CharSequence r2 = r10.f10513g
            if (r2 != 0) goto L17
            int r2 = t(r1)
            java.lang.String r2 = x(r11, r2)
        L17:
            z3.D r3 = new z3.D
            if (r2 == 0) goto L1f
            java.lang.String r0 = r2.toString()
        L1f:
            r4 = r0
            int r11 = t(r1)
            r0 = -5
            if (r11 == r0) goto L2f
            r0 = -1
            if (r11 == r0) goto L2c
        L2a:
            r6 = r11
            goto L32
        L2c:
            r11 = 1000(0x3e8, float:1.401E-42)
            goto L2a
        L2f:
            r11 = 2000(0x7d0, float:2.803E-42)
            goto L2a
        L32:
            android.os.Bundle r10 = r10.l
            if (r10 == 0) goto L38
        L36:
            r7 = r10
            goto L3b
        L38:
            android.os.Bundle r10 = android.os.Bundle.EMPTY
            goto L36
        L3b:
            long r8 = android.os.SystemClock.elapsedRealtime()
            r5 = 0
            r3.<init>(r4, r5, r6, r7, r8)
            return r3
        L44:
            return r0
    }

    public static int p(int r3) {
            r0 = 0
            if (r3 == 0) goto L21
            r1 = 1
            if (r3 == r1) goto L20
            r1 = 2
            if (r3 == r1) goto L20
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Unrecognized RepeatMode: "
            r1.<init>(r2)
            r1.append(r3)
            java.lang.String r3 = " was converted to `PlaybackStateCompat.REPEAT_MODE_NONE`"
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            C3.C1005x.g(r3)
            return r0
        L20:
            return r1
        L21:
            return r0
    }

    public static p509z3.G q(K4.D r6) {
            if (r6 != 0) goto L3
            goto Le
        L3:
            r0 = 1
            r1 = 1065353216(0x3f800000, float:1.0)
            r2 = 0
            float r3 = r6.f10524b
            int r4 = r6.f10523a
            switch(r4) {
                case 1: goto L8d;
                case 2: goto L72;
                case 3: goto L5b;
                case 4: goto L44;
                case 5: goto L2d;
                case 6: goto L10;
                default: goto Le;
            }
        Le:
            r6 = 0
            return r6
        L10:
            boolean r0 = r6.c()
            if (r0 == 0) goto L27
            z3.C r0 = new z3.C
            r1 = 6
            if (r4 != r1) goto L21
            boolean r6 = r6.c()
            if (r6 != 0) goto L23
        L21:
            r3 = -1082130432(0xffffffffbf800000, float:-1.0)
        L23:
            r0.<init>(r3)
            return r0
        L27:
            z3.C r6 = new z3.C
            r6.<init>()
            return r6
        L2d:
            boolean r0 = r6.c()
            r1 = 5
            if (r0 == 0) goto L3e
            z3.H r0 = new z3.H
            float r6 = r6.b()
            r0.<init>(r1, r6)
            return r0
        L3e:
            z3.H r6 = new z3.H
            r6.<init>(r1)
            return r6
        L44:
            boolean r0 = r6.c()
            r1 = 4
            if (r0 == 0) goto L55
            z3.H r0 = new z3.H
            float r6 = r6.b()
            r0.<init>(r1, r6)
            return r0
        L55:
            z3.H r6 = new z3.H
            r6.<init>(r1)
            return r6
        L5b:
            boolean r0 = r6.c()
            r1 = 3
            if (r0 == 0) goto L6c
            z3.H r0 = new z3.H
            float r6 = r6.b()
            r0.<init>(r1, r6)
            return r0
        L6c:
            z3.H r6 = new z3.H
            r6.<init>(r1)
            return r6
        L72:
            boolean r6 = r6.c()
            if (r6 == 0) goto L87
            z3.J r6 = new z3.J
            r5 = 2
            if (r4 == r5) goto L7f
        L7d:
            r0 = r2
            goto L83
        L7f:
            int r1 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r1 != 0) goto L7d
        L83:
            r6.<init>(r0)
            return r6
        L87:
            z3.J r6 = new z3.J
            r6.<init>()
            return r6
        L8d:
            boolean r6 = r6.c()
            if (r6 == 0) goto La1
            z3.t r6 = new z3.t
            if (r4 == r0) goto L99
        L97:
            r0 = r2
            goto L9d
        L99:
            int r1 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r1 != 0) goto L97
        L9d:
            r6.<init>(r0)
            return r6
        La1:
            z3.t r6 = new z3.t
            r6.<init>()
            return r6
    }

    @android.annotation.SuppressLint({"WrongConstant"})
    public static K4.D r(p509z3.G r4) {
            r0 = 0
            if (r4 != 0) goto L4
            goto L20
        L4:
            int r1 = w(r4)
            boolean r2 = r4.b()
            if (r2 != 0) goto L1a
            switch(r1) {
                case 1: goto L12;
                case 2: goto L12;
                case 3: goto L12;
                case 4: goto L12;
                case 5: goto L12;
                case 6: goto L12;
                default: goto L11;
            }
        L11:
            return r0
        L12:
            K4.D r4 = new K4.D
            r0 = -1082130432(0xffffffffbf800000, float:-1.0)
            r4.<init>(r1, r0)
            return r4
        L1a:
            r2 = 0
            r3 = 1065353216(0x3f800000, float:1.0)
            switch(r1) {
                case 1: goto L41;
                case 2: goto L33;
                case 3: goto L2a;
                case 4: goto L2a;
                case 5: goto L2a;
                case 6: goto L21;
                default: goto L20;
            }
        L20:
            return r0
        L21:
            z3.C r4 = (p509z3.C) r4
            float r4 = r4.f86441b
            K4.D r4 = K4.D.d(r4)
            return r4
        L2a:
            z3.H r4 = (p509z3.H) r4
            float r4 = r4.f86482c
            K4.D r4 = K4.D.f(r4, r1)
            return r4
        L33:
            z3.J r4 = (p509z3.J) r4
            K4.D r0 = new K4.D
            boolean r4 = r4.f86492c
            if (r4 == 0) goto L3c
            r2 = r3
        L3c:
            r4 = 2
            r0.<init>(r4, r2)
            return r0
        L41:
            z3.t r4 = (p509z3.C7056t) r4
            K4.D r0 = new K4.D
            boolean r4 = r4.f86978c
            if (r4 == 0) goto L4a
            r2 = r3
        L4a:
            r4 = 1
            r0.<init>(r4, r2)
            return r0
    }

    public static int s(int r3) {
            r0 = -1
            r1 = 0
            if (r3 == r0) goto L27
            if (r3 == 0) goto L27
            r0 = 1
            if (r3 == r0) goto L26
            r0 = 2
            if (r3 == r0) goto L26
            r2 = 3
            if (r3 == r2) goto L26
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "Unrecognized PlaybackStateCompat.RepeatMode: "
            r0.<init>(r2)
            r0.append(r3)
            java.lang.String r3 = " was converted to `Player.REPEAT_MODE_OFF`"
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            C3.C1005x.g(r3)
            return r1
        L26:
            return r0
        L27:
            return r1
    }

    public static int t(int r0) {
            switch(r0) {
                case 1: goto L21;
                case 2: goto L1f;
                case 3: goto L1c;
                case 4: goto L19;
                case 5: goto L16;
                case 6: goto L13;
                case 7: goto L10;
                case 8: goto Ld;
                case 9: goto La;
                case 10: goto L8;
                case 11: goto L5;
                default: goto L3;
            }
        L3:
            r0 = -1
            return r0
        L5:
            r0 = -109(0xffffffffffffff93, float:NaN)
            return r0
        L8:
            r0 = 1
            return r0
        La:
            r0 = -107(0xffffffffffffff95, float:NaN)
            return r0
        Ld:
            r0 = -110(0xffffffffffffff92, float:NaN)
            return r0
        L10:
            r0 = -106(0xffffffffffffff96, float:NaN)
            return r0
        L13:
            r0 = -105(0xffffffffffffff97, float:NaN)
            return r0
        L16:
            r0 = -104(0xffffffffffffff98, float:NaN)
            return r0
        L19:
            r0 = -103(0xffffffffffffff99, float:NaN)
            return r0
        L1c:
            r0 = -102(0xffffffffffffff9a, float:NaN)
            return r0
        L1f:
            r0 = -6
            return r0
        L21:
            r0 = -2
            return r0
    }

    public static boolean u(int r2) {
            r0 = -1
            if (r2 == r0) goto L19
            if (r2 == 0) goto L19
            r0 = 1
            if (r2 == r0) goto L18
            r1 = 2
            if (r2 != r1) goto Lc
            goto L18
        Lc:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Unrecognized ShuffleMode: "
            java.lang.String r2 = F9.c.a(r2, r1)
            r0.<init>(r2)
            throw r0
        L18:
            return r0
        L19:
            r2 = 0
            return r2
    }

    public static void v(Zf.q r8) throws java.util.concurrent.ExecutionException, java.util.concurrent.TimeoutException {
            long r0 = android.os.SystemClock.elapsedRealtime()
            r2 = 3000(0xbb8, double:1.482E-320)
            r4 = 0
            r5 = r2
        L8:
            java.util.concurrent.TimeUnit r7 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch: java.lang.Throwable -> L17 java.lang.InterruptedException -> L19
            r8.get(r5, r7)     // Catch: java.lang.Throwable -> L17 java.lang.InterruptedException -> L19
            if (r4 == 0) goto L16
            java.lang.Thread r8 = java.lang.Thread.currentThread()
            r8.interrupt()
        L16:
            return
        L17:
            r8 = move-exception
            goto L2c
        L19:
            r4 = 1
            long r5 = android.os.SystemClock.elapsedRealtime()     // Catch: java.lang.Throwable -> L17
            long r5 = r5 - r0
            int r7 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r7 >= 0) goto L26
            long r5 = r2 - r5
            goto L8
        L26:
            java.util.concurrent.TimeoutException r8 = new java.util.concurrent.TimeoutException     // Catch: java.lang.Throwable -> L17
            r8.<init>()     // Catch: java.lang.Throwable -> L17
            throw r8     // Catch: java.lang.Throwable -> L17
        L2c:
            if (r4 == 0) goto L35
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            r0.interrupt()
        L35:
            throw r8
    }

    public static int w(p509z3.G r1) {
            boolean r0 = r1 instanceof p509z3.C7056t
            if (r0 == 0) goto L6
            r1 = 1
            return r1
        L6:
            boolean r0 = r1 instanceof p509z3.J
            if (r0 == 0) goto Lc
            r1 = 2
            return r1
        Lc:
            boolean r0 = r1 instanceof p509z3.H
            if (r0 == 0) goto L1f
            z3.H r1 = (p509z3.H) r1
            int r1 = r1.f86481b
            r0 = 3
            if (r1 == r0) goto L1e
            r0 = 4
            if (r1 == r0) goto L1e
            r0 = 5
            if (r1 == r0) goto L1e
            goto L25
        L1e:
            return r0
        L1f:
            boolean r1 = r1 instanceof p509z3.C
            if (r1 == 0) goto L25
            r1 = 6
            return r1
        L25:
            r1 = 0
            return r1
    }

    public static java.lang.String x(android.content.Context r1, int r2) {
            r0 = -100
            if (r2 == r0) goto L96
            r0 = 1
            if (r2 == r0) goto L8e
            r0 = -6
            if (r2 == r0) goto L86
            r0 = -5
            if (r2 == r0) goto L7e
            r0 = -4
            if (r2 == r0) goto L76
            r0 = -3
            if (r2 == r0) goto L6e
            r0 = -2
            if (r2 == r0) goto L66
            r0 = 2132018384(0x7f1404d0, float:1.9675073E38)
            switch(r2) {
                case -110: goto L5e;
                case -109: goto L56;
                case -108: goto L4e;
                case -107: goto L46;
                case -106: goto L3e;
                case -105: goto L36;
                case -104: goto L2e;
                case -103: goto L29;
                case -102: goto L21;
                default: goto L1c;
            }
        L1c:
            java.lang.String r1 = r1.getString(r0)
            return r1
        L21:
            r2 = 2132018378(0x7f1404ca, float:1.967506E38)
            java.lang.String r1 = r1.getString(r2)
            return r1
        L29:
            java.lang.String r1 = r1.getString(r0)
            return r1
        L2e:
            r2 = 2132018380(0x7f1404cc, float:1.9675065E38)
            java.lang.String r1 = r1.getString(r2)
            return r1
        L36:
            r2 = 2132018390(0x7f1404d6, float:1.9675085E38)
            java.lang.String r1 = r1.getString(r2)
            return r1
        L3e:
            r2 = 2132018388(0x7f1404d4, float:1.9675081E38)
            java.lang.String r1 = r1.getString(r2)
            return r1
        L46:
            r2 = 2132018393(0x7f1404d9, float:1.9675091E38)
            java.lang.String r1 = r1.getString(r2)
            return r1
        L4e:
            r2 = 2132018392(0x7f1404d8, float:1.967509E38)
            java.lang.String r1 = r1.getString(r2)
            return r1
        L56:
            r2 = 2132018383(0x7f1404cf, float:1.9675071E38)
            java.lang.String r1 = r1.getString(r2)
            return r1
        L5e:
            r2 = 2132018381(0x7f1404cd, float:1.9675067E38)
            java.lang.String r1 = r1.getString(r2)
            return r1
        L66:
            r2 = 2132018386(0x7f1404d2, float:1.9675077E38)
            java.lang.String r1 = r1.getString(r2)
            return r1
        L6e:
            r2 = 2132018379(0x7f1404cb, float:1.9675063E38)
            java.lang.String r1 = r1.getString(r2)
            return r1
        L76:
            r2 = 2132018391(0x7f1404d7, float:1.9675087E38)
            java.lang.String r1 = r1.getString(r2)
            return r1
        L7e:
            r2 = 2132018387(0x7f1404d3, float:1.967508E38)
            java.lang.String r1 = r1.getString(r2)
            return r1
        L86:
            r2 = 2132018389(0x7f1404d5, float:1.9675083E38)
            java.lang.String r1 = r1.getString(r2)
            return r1
        L8e:
            r2 = 2132018385(0x7f1404d1, float:1.9675075E38)
            java.lang.String r1 = r1.getString(r2)
            return r1
        L96:
            r2 = 2132018382(0x7f1404ce, float:1.967507E38)
            java.lang.String r1 = r1.getString(r2)
            return r1
    }

    public static boolean y(long r0, long r2) {
            long r0 = r0 & r2
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L9
            r0 = 1
            return r0
        L9:
            r0 = 0
            return r0
    }
}
