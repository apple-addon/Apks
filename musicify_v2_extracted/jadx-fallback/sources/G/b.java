package G;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class b implements R3.J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f4528a = 0;

    public static final void b(N8.d r18, java.lang.String r19, java.lang.Object r20, p308oi.a r21, p308oi.a r22, p308oi.a r23, p506z0.InterfaceC6988n r24, int r25, int r26) {
            r1 = r18
            r2 = r19
            r6 = r20
            r4 = r21
            r5 = r22
            r7 = r25
            java.lang.String r0 = "id"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "debugLabel"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "logImpression"
            kotlin.jvm.internal.l.g(r5, r0)
            r0 = 721179898(0x2afc54fa, float:4.4823157E-13)
            r3 = r24
            z0.q r8 = r3.i(r0)
            r0 = r7 & 6
            if (r0 != 0) goto L33
            boolean r0 = r8.C(r1)
            if (r0 == 0) goto L30
            r0 = 4
            goto L31
        L30:
            r0 = 2
        L31:
            r0 = r0 | r7
            goto L34
        L33:
            r0 = r7
        L34:
            r3 = r7 & 48
            r9 = 32
            if (r3 != 0) goto L45
            boolean r3 = r8.O(r2)
            if (r3 == 0) goto L42
            r3 = r9
            goto L44
        L42:
            r3 = 16
        L44:
            r0 = r0 | r3
        L45:
            r3 = r7 & 384(0x180, float:5.38E-43)
            if (r3 != 0) goto L55
            boolean r3 = r8.C(r6)
            if (r3 == 0) goto L52
            r3 = 256(0x100, float:3.59E-43)
            goto L54
        L52:
            r3 = 128(0x80, float:1.8E-43)
        L54:
            r0 = r0 | r3
        L55:
            r3 = r7 & 3072(0xc00, float:4.305E-42)
            r10 = 2048(0x800, float:2.87E-42)
            if (r3 != 0) goto L66
            boolean r3 = r8.C(r4)
            if (r3 == 0) goto L63
            r3 = r10
            goto L65
        L63:
            r3 = 1024(0x400, float:1.435E-42)
        L65:
            r0 = r0 | r3
        L66:
            r3 = r7 & 24576(0x6000, float:3.4438E-41)
            r11 = 16384(0x4000, float:2.2959E-41)
            if (r3 != 0) goto L77
            boolean r3 = r8.C(r5)
            if (r3 == 0) goto L74
            r3 = r11
            goto L76
        L74:
            r3 = 8192(0x2000, float:1.148E-41)
        L76:
            r0 = r0 | r3
        L77:
            r3 = 196608(0x30000, float:2.75506E-40)
            r12 = r7 & r3
            if (r12 != 0) goto L92
            r12 = r26 & 32
            if (r12 != 0) goto L8c
            r12 = r23
            boolean r14 = r8.C(r12)
            if (r14 == 0) goto L8e
            r14 = 131072(0x20000, float:1.83671E-40)
            goto L90
        L8c:
            r12 = r23
        L8e:
            r14 = 65536(0x10000, float:9.1835E-41)
        L90:
            r0 = r0 | r14
            goto L94
        L92:
            r12 = r23
        L94:
            r14 = 74899(0x12493, float:1.04956E-40)
            r14 = r14 & r0
            r15 = 74898(0x12492, float:1.04954E-40)
            if (r14 != r15) goto Laa
            boolean r14 = r8.j()
            if (r14 != 0) goto La4
            goto Laa
        La4:
            r8.I()
            r6 = r12
            goto L166
        Laa:
            r8.z0()
            r14 = r7 & 1
            z0.n$a$a r15 = p506z0.InterfaceC6988n.a.f86081a
            r16 = 1
            r13 = 0
            r17 = -458753(0xfffffffffff8ffff, float:NaN)
            if (r14 == 0) goto Lca
            boolean r14 = r8.g0()
            if (r14 == 0) goto Lc0
            goto Lca
        Lc0:
            r8.I()
            r14 = r26 & 32
            if (r14 == 0) goto Lf9
        Lc7:
            r0 = r0 & r17
            goto Lf9
        Lca:
            r14 = r26 & 32
            if (r14 == 0) goto Lf9
            r12 = 1198976242(0x4776ecf2, float:63212.945)
            r8.P(r12)
            boolean r12 = r8.C(r1)
            r14 = r0 & 112(0x70, float:1.57E-43)
            if (r14 != r9) goto Ldf
            r14 = r16
            goto Le0
        Ldf:
            r14 = r13
        Le0:
            r12 = r12 | r14
            java.lang.Object r14 = r8.A()
            if (r12 != 0) goto Le9
            if (r14 != r15) goto Lf2
        Le9:
            Rb.r r14 = new Rb.r
            r12 = 0
            r14.<init>(r1, r12, r2)
            r8.t(r14)
        Lf2:
            r12 = r14
            oi.a r12 = (p308oi.a) r12
            r8.Y(r13)
            goto Lc7
        Lf9:
            r8.Z()
            if (r1 == 0) goto L104
            boolean r14 = Gj.A.Q(r2)
            if (r14 == 0) goto L107
        L104:
            r5 = r12
            goto L17e
        L107:
            r14 = 1198981741(0x4777026d, float:63234.426)
            r8.P(r14)
            r14 = r0 & 7168(0x1c00, float:1.0045E-41)
            if (r14 != r10) goto L114
            r10 = r16
            goto L115
        L114:
            r10 = r13
        L115:
            r14 = r0 & 112(0x70, float:1.57E-43)
            if (r14 != r9) goto L11c
            r9 = r16
            goto L11d
        L11c:
            r9 = r13
        L11d:
            r9 = r9 | r10
            r10 = 57344(0xe000, float:8.0356E-41)
            r10 = r10 & r0
            if (r10 != r11) goto L127
            r10 = r16
            goto L128
        L127:
            r10 = r13
        L128:
            r9 = r9 | r10
            boolean r10 = r8.C(r1)
            r9 = r9 | r10
            r10 = 458752(0x70000, float:6.42848E-40)
            r10 = r10 & r0
            r10 = r10 ^ r3
            r11 = 131072(0x20000, float:1.83671E-40)
            if (r10 <= r11) goto L13c
            boolean r10 = r8.O(r12)
            if (r10 != 0) goto L142
        L13c:
            r0 = r0 & r3
            if (r0 != r11) goto L140
            goto L142
        L140:
            r16 = r13
        L142:
            r0 = r9 | r16
            java.lang.Object r3 = r8.A()
            if (r0 != 0) goto L14f
            if (r3 != r15) goto L14d
            goto L14f
        L14d:
            r5 = r12
            goto L15d
        L14f:
            Rb.t r0 = new Rb.t
            r3 = r4
            r4 = r1
            r1 = r3
            r3 = r5
            r5 = r12
            r0.<init>(r1, r2, r3, r4, r5)
            r8.t(r0)
            r3 = r0
        L15d:
            oi.l r3 = (p308oi.l) r3
            r8.Y(r13)
            p506z0.V.a(r2, r6, r3, r8)
            r6 = r5
        L166:
            z0.S0 r9 = r8.a0()
            if (r9 == 0) goto L19a
            Rb.u r0 = new Rb.u
            r1 = r18
            r3 = r20
            r4 = r21
            r5 = r22
            r8 = r26
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r9.f85921d = r0
            return
        L17e:
            z0.S0 r9 = r8.a0()
            if (r9 == 0) goto L19a
            Rb.s r0 = new Rb.s
            r1 = r18
            r2 = r19
            r3 = r20
            r4 = r21
            r7 = r25
            r8 = r26
            r6 = r5
            r5 = r22
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r9.f85921d = r0
        L19a:
            return
    }

    public static final void c(mk.a r2, mk.c r3, java.lang.String r4) {
            java.util.logging.Logger r0 = mk.d.f65636i
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r3 = r3.f65630b
            r1.append(r3)
            r3 = 32
            r1.append(r3)
            r3 = 1
            java.lang.Object[] r4 = new java.lang.Object[]{r4}
            java.lang.Object[] r3 = java.util.Arrays.copyOf(r4, r3)
            java.lang.String r4 = "%-22s"
            java.lang.String r3 = java.lang.String.format(r4, r3)
            r1.append(r3)
            java.lang.String r3 = ": "
            r1.append(r3)
            java.lang.String r2 = r2.f65624a
            r1.append(r2)
            java.lang.String r2 = r1.toString()
            r0.fine(r2)
            return
    }

    public static final java.lang.Object d(java.util.Collection r8, p150gi.i r9) {
            r0 = 1
            boolean r1 = r8.isEmpty()
            if (r1 == 0) goto La
            bi.x r8 = p042bi.x.f36258a
            return r8
        La:
            Nj.c r1 = new Nj.c
            r2 = 0
            Nj.N[] r3 = new Nj.N[r2]
            java.lang.Object[] r8 = r8.toArray(r3)
            Nj.N[] r8 = (Nj.N[]) r8
            r1.<init>(r8)
            Nj.l r3 = new Nj.l
            kotlin.coroutines.Continuation r9 = com.apple.android.music.library3.W.c(r9)
            r3.<init>(r0, r9)
            r3.s()
            int r9 = r8.length
            Nj.c$a[] r4 = new Nj.C1691c.a[r9]
            r5 = r2
        L28:
            if (r5 >= r9) goto L40
            r6 = r8[r5]
            r6.start()
            Nj.c$a r7 = new Nj.c$a
            r7.<init>(r1, r3)
            Nj.a0 r6 = Nj.C1727u0.l(r6, r7)
            r7.f13606f = r6
            kotlin.Unit r6 = kotlin.Unit.f62964a
            r4[r5] = r7
            int r5 = r5 + r0
            goto L28
        L40:
            Nj.c$b r8 = new Nj.c$b
            r8.<init>(r4)
        L45:
            if (r2 >= r9) goto L53
            r1 = r4[r2]
            r1.getClass()
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r5 = Nj.C1691c.a.f13604h
            r5.set(r1, r8)
            int r2 = r2 + r0
            goto L45
        L53:
            boolean r9 = r3.w()
            if (r9 == 0) goto L5d
            r8.b()
            goto L60
        L5d:
            r3.v(r8)
        L60:
            java.lang.Object r8 = r3.r()
            fi.a r9 = p129fi.a.COROUTINE_SUSPENDED
            return r8
    }

    public static p064ci.i e(p064ci.i r1) {
            ci.c<E, ?> r0 = r1.f37345a
            r0.b()
            int r0 = r0.f37327j
            if (r0 <= 0) goto La
            return r1
        La:
            ci.i r1 = p064ci.i.f37344b
            return r1
    }

    public static final void f(int r1) {
            r0 = 1
            if (r1 < r0) goto L4
            return
        L4:
            java.lang.String r0 = "Expected positive parallelism level, but got "
            java.lang.String r1 = F9.c.a(r1, r0)
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
    }

    public static final H8.b g(android.database.Cursor r28) {
            r0 = r28
            if (r0 == 0) goto L113
            H8.a r1 = new H8.a
            java.lang.String r2 = "persistent_id"
            int r2 = r0.getColumnIndex(r2)
            long r2 = r0.getLong(r2)
            java.lang.String r4 = "playback_id"
            int r4 = r0.getColumnIndex(r4)
            long r4 = r0.getLong(r4)
            java.lang.String r6 = "playback_endpoint_type"
            int r6 = r0.getColumnIndex(r6)
            int r6 = r0.getInt(r6)
            java.lang.String r7 = "media_type"
            int r7 = r0.getColumnIndex(r7)
            int r7 = r0.getInt(r7)
            java.lang.String r8 = "title"
            int r8 = r0.getColumnIndex(r8)
            java.lang.String r8 = r0.getString(r8)
            if (r8 != 0) goto L3c
            java.lang.String r8 = "null"
        L3c:
            java.lang.String r9 = "album_persistent_id"
            int r9 = r0.getColumnIndex(r9)
            long r9 = r0.getLong(r9)
            java.lang.String r11 = "playlist_persistent_id"
            int r11 = r0.getColumnIndex(r11)
            long r11 = r0.getLong(r11)
            java.lang.String r13 = "artist_id"
            int r13 = r0.getColumnIndex(r13)
            long r13 = r0.getLong(r13)
            java.lang.String r15 = "artist_name"
            int r15 = r0.getColumnIndex(r15)
            java.lang.String r15 = r0.getString(r15)
            r16 = r1
            java.lang.String r1 = "track_number"
            int r1 = r0.getColumnIndex(r1)
            int r1 = r0.getInt(r1)
            r17 = r1
            java.lang.String r1 = "disc_number"
            int r1 = r0.getColumnIndex(r1)
            int r1 = r0.getInt(r1)
            r18 = r1
            java.lang.String r1 = "download_state"
            int r1 = r0.getColumnIndex(r1)
            int r1 = r0.getInt(r1)
            r19 = r1
            java.lang.String r1 = "download_progress"
            int r1 = r0.getColumnIndex(r1)
            int r1 = r0.getInt(r1)
            r20 = r1
            java.lang.String r1 = "file_size"
            int r1 = r0.getColumnIndex(r1)
            int r1 = r0.getInt(r1)
            r21 = r1
            java.lang.String r1 = "retry_count"
            int r1 = r0.getColumnIndex(r1)
            int r1 = r0.getInt(r1)
            r22 = r1
            java.lang.String r1 = "artwork_token"
            int r1 = r0.getColumnIndex(r1)
            java.lang.String r1 = r0.getString(r1)
            r23 = r1
            java.lang.String r1 = "explicit_content"
            int r1 = r0.getColumnIndex(r1)
            int r1 = r0.getInt(r1)
            r24 = 0
            r25 = 1
            r26 = r16
            r16 = r18
            r18 = r20
            r20 = r22
            if (r1 <= 0) goto Ld5
            r22 = r25
            goto Ld7
        Ld5:
            r22 = r24
        Ld7:
            java.lang.String r1 = "download_params"
            int r1 = r0.getColumnIndex(r1)
            java.lang.String r1 = r0.getString(r1)
            if (r1 != 0) goto Le5
            java.lang.String r1 = ""
        Le5:
            r27 = r1
            java.lang.String r1 = "has_lyrics"
            int r1 = r0.getColumnIndex(r1)
            int r0 = r0.getInt(r1)
            if (r0 <= 0) goto Lf5
            r24 = r25
        Lf5:
            r1 = r2
            r3 = r4
            r5 = r6
            r6 = r7
            r7 = r8
            r8 = r9
            r10 = r11
            r12 = r13
            r14 = r15
            r15 = r17
            r17 = r19
            r19 = r21
            r21 = r23
            r0 = r26
            r23 = r27
            r0.<init>(r1, r3, r5, r6, r7, r8, r10, r12, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
            H8.b r1 = new H8.b
            r1.<init>(r0)
            return r1
        L113:
            r0 = 0
            return r0
    }

    public static final H8.b h(com.apple.android.music.model.BasePlaybackItem r27) {
            r0 = r27
            java.lang.String r1 = "playbackItem"
            kotlin.jvm.internal.l.g(r0, r1)
            H8.a r2 = new H8.a
            long r3 = r0.getPersistentId()
            java.lang.String r1 = r0.getId()
            java.lang.String r5 = "getId(...)"
            kotlin.jvm.internal.l.f(r1, r5)
            long r5 = java.lang.Long.parseLong(r1)
            int r7 = r0.getPlaybackEndpointType()
            int r8 = r0.getContentType()
            java.lang.String r9 = r0.getTitle()
            java.lang.String r1 = "getTitle(...)"
            kotlin.jvm.internal.l.f(r9, r1)
            long r10 = r0.getCollectionPersistentId()
            long r12 = r0.getCollectionPersistentId()
            java.lang.String r1 = r0.getArtistId()
            if (r1 == 0) goto L3e
            long r14 = java.lang.Long.parseLong(r1)
            goto L40
        L3e:
            r14 = 0
        L40:
            java.lang.String r16 = r0.getArtistName()
            int r1 = r0.trackNumber
            r17 = r1
            int r1 = r0.discNumber
            G8.A r18 = G8.A.NONE
            int r19 = r18.a()
            java.lang.String r23 = r0.getArtworkToken()
            boolean r24 = r0.isExplicit()
            java.lang.String r25 = r0.getDownloadParams()
            boolean r26 = r0.hasLyrics()
            r20 = 0
            r21 = 0
            r22 = 0
            r18 = r1
            r2.<init>(r3, r5, r7, r8, r9, r10, r12, r14, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)
            H8.b r0 = new H8.b
            r0.<init>(r2)
            return r0
    }

    public static final java.util.ArrayList i(N0.a r9) {
            r0 = 9
            int[] r0 = new int[r0]
            r0 = {x0048: FILL_ARRAY_DATA , data: [201, 202, 204, 206, 207, 125, -127, 126665345, 200} // fill-array
            java.lang.Object r1 = r9.f12643a
            int r1 = r1.size()
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r3 = 0
        L13:
            if (r3 >= r1) goto L47
            int r4 = r3 + 1
            java.lang.Object r5 = r9.f12643a
            java.lang.Object r6 = r5.get(r3)
            N0.d r6 = (N0.d) r6
            int r7 = r6.f12645a
            boolean r7 = p042bi.n.M(r7, r0)
            if (r7 != 0) goto L45
            r7 = 100
            int r8 = r6.f12645a
            if (r8 != r7) goto L42
            int r3 = r3 + 2
            if (r3 >= r1) goto L3e
            java.lang.Object r3 = r5.get(r3)
            N0.d r3 = (N0.d) r3
            int r3 = r3.f12645a
            r5 = 1000(0x3e8, float:1.401E-42)
            if (r3 != r5) goto L3e
            goto L47
        L3e:
            p042bi.s.N(r2)
            goto L45
        L42:
            r2.add(r6)
        L45:
            r3 = r4
            goto L13
        L47:
            return r2
    }

    public static final int j(int r1, W.L r2, java.lang.Object r3) {
            if (r3 == 0) goto L22
            int r0 = r2.getItemCount()
            if (r0 != 0) goto L9
            goto L22
        L9:
            int r0 = r2.getItemCount()
            if (r1 >= r0) goto L1a
            java.lang.Object r0 = r2.f(r1)
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L1a
            goto L22
        L1a:
            int r2 = r2.b(r3)
            r3 = -1
            if (r2 == r3) goto L22
            return r2
        L22:
            return r1
    }

    public static final java.lang.String k(long r12) {
            r0 = -999500000(0xffffffffc46cd720, double:NaN)
            int r0 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            java.lang.String r1 = " s "
            r2 = 1000000000(0x3b9aca00, float:0.0047237873)
            r3 = 500000000(0x1dcd6500, float:5.436748E-21)
            if (r0 > 0) goto L1d
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            long r3 = (long) r3
            long r12 = r12 - r3
            long r2 = (long) r2
            long r12 = r12 / r2
            java.lang.String r12 = F9.k.b(r12, r1, r0)
            goto L8b
        L1d:
            r4 = -999500(0xfffffffffff0bfb4, double:NaN)
            int r0 = (r12 > r4 ? 1 : (r12 == r4 ? 0 : -1))
            java.lang.String r4 = " ms"
            r5 = 1000000(0xf4240, float:1.401298E-39)
            r6 = 500000(0x7a120, float:7.00649E-40)
            if (r0 > 0) goto L3a
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            long r1 = (long) r6
            long r12 = r12 - r1
            long r1 = (long) r5
            long r12 = r12 / r1
            java.lang.String r12 = F9.k.b(r12, r4, r0)
            goto L8b
        L3a:
            r7 = 0
            int r0 = (r12 > r7 ? 1 : (r12 == r7 ? 0 : -1))
            java.lang.String r7 = " µs"
            r8 = 1000(0x3e8, float:1.401E-42)
            r9 = 500(0x1f4, float:7.0E-43)
            if (r0 > 0) goto L54
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            long r1 = (long) r9
            long r12 = r12 - r1
            long r1 = (long) r8
            long r12 = r12 / r1
            java.lang.String r12 = F9.k.b(r12, r7, r0)
            goto L8b
        L54:
            r10 = 999500(0xf404c, double:4.938186E-318)
            int r0 = (r12 > r10 ? 1 : (r12 == r10 ? 0 : -1))
            if (r0 >= 0) goto L69
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            long r1 = (long) r9
            long r12 = r12 + r1
            long r1 = (long) r8
            long r12 = r12 / r1
            java.lang.String r12 = F9.k.b(r12, r7, r0)
            goto L8b
        L69:
            r7 = 999500000(0x3b9328e0, double:4.93818613E-315)
            int r0 = (r12 > r7 ? 1 : (r12 == r7 ? 0 : -1))
            if (r0 >= 0) goto L7e
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            long r1 = (long) r6
            long r12 = r12 + r1
            long r1 = (long) r5
            long r12 = r12 / r1
            java.lang.String r12 = F9.k.b(r12, r4, r0)
            goto L8b
        L7e:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            long r3 = (long) r3
            long r12 = r12 + r3
            long r2 = (long) r2
            long r12 = r12 / r2
            java.lang.String r12 = F9.k.b(r12, r1, r0)
        L8b:
            r13 = 1
            java.lang.Object[] r12 = new java.lang.Object[]{r12}
            java.lang.Object[] r12 = java.util.Arrays.copyOf(r12, r13)
            java.lang.String r13 = "%6s"
            java.lang.String r12 = java.lang.String.format(r13, r12)
            return r12
    }

    public static final java.lang.Object l(java.util.Collection r4, p150gi.c r5) {
            boolean r0 = r5 instanceof Nj.C1693d
            if (r0 == 0) goto L13
            r0 = r5
            Nj.d r0 = (Nj.C1693d) r0
            int r1 = r0.f13612c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f13612c = r1
            goto L18
        L13:
            Nj.d r0 = new Nj.d
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.f13611b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f13612c
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            java.util.Iterator r4 = r0.f13610a
            p020ai.r.b(r5)
            goto L3a
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            p020ai.r.b(r5)
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.Iterator r4 = r4.iterator()
        L3a:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L51
            java.lang.Object r5 = r4.next()
            Nj.r0 r5 = (Nj.InterfaceC1721r0) r5
            r0.f13610a = r4
            r0.f13612c = r3
            java.lang.Object r5 = r5.L(r0)
            if (r5 != r1) goto L3a
            return r1
        L51:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }

    public static java.util.Set m(java.lang.Object r1) {
            java.util.Set r1 = java.util.Collections.singleton(r1)
            java.lang.String r0 = "singleton(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
    }

    public static final void n(p173i1.C5058o r4, long r5, p308oi.l r7, boolean r8) {
            android.view.MotionEvent r4 = r4.a()
            if (r4 == 0) goto L3b
            int r0 = r4.getAction()
            if (r8 == 0) goto L10
            r8 = 3
            r4.setAction(r8)
        L10:
            r8 = 32
            long r1 = r5 >> r8
            int r8 = (int) r1
            float r1 = java.lang.Float.intBitsToFloat(r8)
            float r1 = -r1
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r5 = r5 & r2
            int r5 = (int) r5
            float r6 = java.lang.Float.intBitsToFloat(r5)
            float r6 = -r6
            r4.offsetLocation(r1, r6)
            r7.invoke(r4)
            float r6 = java.lang.Float.intBitsToFloat(r8)
            float r5 = java.lang.Float.intBitsToFloat(r5)
            r4.offsetLocation(r6, r5)
            r4.setAction(r0)
            return
        L3b:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r5 = "The PointerEvent receiver cannot have a null MotionEvent."
            r4.<init>(r5)
            throw r4
    }

    public static final boolean o(java.lang.Throwable r5, p308oi.a r6) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r5, r0)
            ki.a r0 = p189ii.b.f59901a
            java.util.List r0 = r0.b(r5)
            r1 = r0
            java.util.Collection r1 = (java.util.Collection) r1
            int r1 = r1.size()
            r2 = 0
            r3 = r2
        L14:
            if (r3 >= r1) goto L24
            java.lang.Object r4 = r0.get(r3)
            java.lang.Throwable r4 = (java.lang.Throwable) r4
            boolean r4 = r4 instanceof N0.k
            if (r4 == 0) goto L21
            return r2
        L21:
            int r3 = r3 + 1
            goto L14
        L24:
            java.lang.Object r6 = r6.invoke()     // Catch: java.lang.Throwable -> L38
            N0.a r6 = (N0.a) r6     // Catch: java.lang.Throwable -> L38
            if (r6 == 0) goto L3a
            java.lang.Object r0 = r6.f12643a     // Catch: java.lang.Throwable -> L38
            java.util.Collection r0 = (java.util.Collection) r0     // Catch: java.lang.Throwable -> L38
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L38
            if (r0 != 0) goto L3a
            r2 = 1
            goto L3a
        L38:
            r6 = move-exception
            goto L47
        L3a:
            if (r2 == 0) goto L45
            N0.k r0 = new N0.k     // Catch: java.lang.Throwable -> L38
            kotlin.jvm.internal.l.d(r6)     // Catch: java.lang.Throwable -> L38
            r0.<init>(r6)     // Catch: java.lang.Throwable -> L38
            goto L48
        L45:
            r0 = 0
            goto L48
        L47:
            r0 = r6
        L48:
            if (r0 == 0) goto L4d
            L0.a.g(r5, r0)
        L4d:
            return r2
    }

    @Override // R3.J
    public int a(I3.C1281b0 r1, H3.f r2, int r3) {
            r0 = this;
            r0 = 4
            r2.f6053a = r0
            r0 = -4
            return r0
    }

    @Override // R3.J
    public boolean isReady() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // R3.J
    public void maybeThrowError() {
            r0 = this;
            return
    }

    @Override // R3.J
    public int skipData(long r1) {
            r0 = this;
            r0 = 0
            return r0
    }
}
