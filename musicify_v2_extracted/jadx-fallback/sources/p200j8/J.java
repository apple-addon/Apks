package p200j8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p200j8.J f60277a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final java.lang.String f60278b = null;

    static {
            j8.J r0 = new j8.J
            r0.<init>()
            p200j8.J.f60277a = r0
            java.lang.Class<j8.J> r0 = p200j8.J.class
            java.lang.String r0 = r0.getSimpleName()
            p200j8.J.f60278b = r0
            return
    }

    public J() {
            r0 = this;
            r0.<init>()
            return
    }

    public static p200j8.C a(p222k9.m r7, p200j8.B r8) {
            j8.K r0 = r8.f60243d
            j8.K r1 = p200j8.K.ADMINISTRATIVE_AREA
            if (r0 != r1) goto La
            java.lang.String r0 = r7.f62640e
        L8:
            r4 = r0
            goto Ld
        La:
            java.lang.String r0 = r7.f62642g
            goto L8
        Ld:
            java.lang.String r3 = f(r8)
            java.lang.String r6 = r7.f62643h
            if (r4 == 0) goto L2e
            if (r6 == 0) goto L2e
            if (r3 == 0) goto L2e
            j8.C r1 = new j8.C
            java.lang.String r7 = r7.f62641f
            if (r7 == 0) goto L28
            java.lang.String r0 = ", "
            java.lang.String r7 = J3.C1334e.a(r4, r0, r7)
            r5 = r7
        L26:
            r2 = r8
            goto L2a
        L28:
            r5 = r4
            goto L26
        L2a:
            r1.<init>(r2, r3, r4, r5, r6)
            return r1
        L2e:
            java.lang.String r7 = "convertMapApiResultToLocationOption(): city = "
            java.lang.String r8 = " country = "
            java.lang.String r0 = " geohash = "
            java.lang.StringBuilder r7 = A6.m.b(r7, r4, r8, r6, r0)
            r7.append(r3)
            java.lang.String r7 = r7.toString()
            java.lang.String r8 = p200j8.J.f60278b
            com.google.android.exoplayer2.util.Log.d(r8, r7)
            r7 = 0
            return r7
    }

    public static final java.lang.String f(p200j8.B r21) {
            r0 = r21
            r1 = 0
            if (r0 == 0) goto Lc1
            j8.J r2 = p200j8.J.f60277a
            r2.getClass()
            double r2 = r0.f60240a
            double r4 = java.lang.Math.abs(r2)
            r6 = 4636033603912859648(0x4056800000000000, double:90.0)
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            double r8 = r0.f60241b
            if (r4 > 0) goto La6
            double r4 = java.lang.Math.abs(r8)
            r10 = 4640537203540230144(0x4066800000000000, double:180.0)
            int r0 = (r4 > r10 ? 1 : (r4 == r10 ? 0 : -1))
            if (r0 <= 0) goto L2a
            goto La6
        L2a:
            r4 = -4587338432941916160(0xc056800000000000, double:-90.0)
            r12 = -4582834833314545664(0xc066800000000000, double:-180.0)
            java.lang.String r14 = ""
            r21 = 1
            r0 = 0
            r15 = 1
        L3a:
            r16 = 0
        L3c:
            int r1 = r14.length()
            r17 = r4
            r4 = 4
            if (r1 >= r4) goto La5
            r1 = 2
            if (r15 == 0) goto L65
            double r19 = r12 + r10
            double r4 = (double) r1
            double r19 = r19 / r4
            int r1 = (r8 > r19 ? 1 : (r8 == r19 ? 0 : -1))
            if (r1 < 0) goto L5e
            int r1 = 4 - r0
            int r1 = r21 << r1
            r16 = r16 | r1
            r1 = r16
            r4 = r17
            r12 = r19
            goto L7e
        L5e:
            r1 = r16
            r4 = r17
            r10 = r19
            goto L7e
        L65:
            double r4 = r17 + r6
            r19 = r4
            double r4 = (double) r1
            double r4 = r19 / r4
            int r1 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r1 < 0) goto L79
            int r1 = 4 - r0
            int r1 = r21 << r1
            r16 = r16 | r1
            r1 = r16
            goto L7e
        L79:
            r6 = r4
            r1 = r16
            r4 = r17
        L7e:
            r15 = r15 ^ 1
            r17 = r4
            r4 = 4
            if (r0 >= r4) goto L8c
            int r0 = r0 + 1
            r16 = r1
            r4 = r17
            goto L3c
        L8c:
            java.lang.String r0 = "0123456789bcdefghjkmnpqrstuvwxyz"
            char r0 = r0.charAt(r1)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r14)
            r1.append(r0)
            java.lang.String r14 = r1.toString()
            r4 = r17
            r0 = 0
            goto L3a
        La5:
            return r14
        La6:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r4 = "latitude/longitude given is out of range with values "
            r0.<init>(r4)
            r0.append(r2)
            java.lang.String r2 = "/"
            r0.append(r2)
            r0.append(r8)
            java.lang.String r0 = r0.toString()
            java.lang.String r2 = p200j8.J.f60278b
            com.google.android.exoplayer2.util.Log.e(r2, r0)
        Lc1:
            return r1
    }

    public static p200j8.K i(java.lang.String r3) {
            hi.a r0 = p200j8.K.a()
            java.util.Iterator r0 = r0.iterator()
        L8:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L20
            java.lang.Object r1 = r0.next()
            r2 = r1
            j8.K r2 = (p200j8.K) r2
            java.lang.String r2 = r2.name()
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            if (r2 == 0) goto L8
            goto L21
        L20:
            r1 = 0
        L21:
            j8.K r1 = (p200j8.K) r1
            if (r1 != 0) goto L28
            j8.K r3 = p200j8.K.LOCALITY
            return r3
        L28:
            return r1
    }

    public final java.io.Serializable b(java.util.List r12, p150gi.c r13) {
            r11 = this;
            r0 = 1
            boolean r1 = r13 instanceof p200j8.D
            if (r1 == 0) goto L14
            r1 = r13
            j8.D r1 = (p200j8.D) r1
            int r2 = r1.f60252d
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L14
            int r2 = r2 - r3
            r1.f60252d = r2
            goto L19
        L14:
            j8.D r1 = new j8.D
            r1.<init>(r11, r13)
        L19:
            java.lang.Object r11 = r1.f60250b
            fi.a r13 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r1.f60252d
            r3 = 0
            java.lang.String r4 = p200j8.J.f60278b
            if (r2 == 0) goto L36
            if (r2 != r0) goto L2e
            java.util.List r12 = r1.f60249a
            java.util.List r12 = (java.util.List) r12
            p020ai.r.b(r11)
            goto L86
        L2e:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L36:
            p020ai.r.b(r11)
            r11 = r12
            java.util.Collection r11 = (java.util.Collection) r11
            boolean r11 = r11.isEmpty()
            if (r11 != 0) goto L118
            int r11 = r12.size()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r5 = "fetchBulkReverseGeocode: fetching bulk reverse geocode > size "
            r2.<init>(r5)
            r2.append(r11)
            java.lang.String r11 = r2.toString()
            com.google.android.exoplayer2.util.Log.d(r4, r11)
            j8.u r11 = new j8.u
            r11.<init>()
            r11 = r12
            java.util.List r11 = (java.util.List) r11
            r1.f60249a = r11
            r1.f60252d = r0
            r5 = r12
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            O.d r9 = new O.d
            r11 = 7
            r9.<init>(r11)
            r8 = 0
            r10 = 30
            java.lang.String r6 = ","
            r7 = 0
            java.lang.String r11 = p042bi.v.j0(r5, r6, r7, r8, r9, r10)
            Xj.c r2 = Nj.Y.f13596a
            Xj.b r2 = Xj.b.f26480b
            j8.o r5 = new j8.o
            r5.<init>(r11, r3)
            java.lang.Object r11 = Nj.C1699g.f(r2, r5, r1)
            if (r11 != r13) goto L86
            return r13
        L86:
            k9.b r11 = (p222k9.b) r11
            r13 = 0
            if (r11 == 0) goto Lac
            k9.l[] r1 = r11.f62589a
            if (r1 == 0) goto Lac
            java.util.ArrayList r2 = new java.util.ArrayList
            int r5 = r1.length
            r2.<init>(r5)
            int r5 = r1.length
            r6 = r13
        L97:
            if (r6 >= r5) goto Lad
            r7 = r1[r6]
            k9.m[] r7 = r7.f62632a
            if (r7 == 0) goto La6
            java.lang.Object r7 = p042bi.n.S(r7)
            k9.m r7 = (p222k9.m) r7
            goto La7
        La6:
            r7 = r3
        La7:
            r2.add(r7)
            int r6 = r6 + r0
            goto L97
        Lac:
            r2 = r3
        Lad:
            if (r11 == 0) goto Lb2
            com.apple.android.music.mediaapi.models.Error[] r1 = r11.f62590b
            goto Lb3
        Lb2:
            r1 = r3
        Lb3:
            if (r1 == 0) goto Ld0
            int r1 = r1.length
            if (r1 != 0) goto Lb9
            goto Ld0
        Lb9:
            if (r11 == 0) goto Lbe
            com.apple.android.music.mediaapi.models.Error[] r11 = r11.f62590b
            goto Lbf
        Lbe:
            r11 = r3
        Lbf:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r5 = "fetchBulkReverseGeocode: reverseBulkGeocode errors "
            r1.<init>(r5)
            r1.append(r11)
            java.lang.String r11 = r1.toString()
            com.google.android.exoplayer2.util.Log.e(r4, r11)
        Ld0:
            if (r2 == 0) goto L113
            boolean r11 = r2.isEmpty()
            if (r11 == 0) goto Ld9
            goto L113
        Ld9:
            java.lang.Iterable r12 = (java.lang.Iterable) r12
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>()
            java.util.Iterator r12 = r12.iterator()
        Le4:
            boolean r1 = r12.hasNext()
            if (r1 == 0) goto L112
            java.lang.Object r1 = r12.next()
            int r4 = r13 + 1
            if (r13 < 0) goto L10e
            j8.B r1 = (p200j8.B) r1
            java.lang.Object r13 = p042bi.v.e0(r13, r2)
            k9.m r13 = (p222k9.m) r13
            if (r13 == 0) goto L106
            j8.J r5 = p200j8.J.f60277a
            r5.getClass()
            j8.C r13 = a(r13, r1)
            goto L107
        L106:
            r13 = r3
        L107:
            if (r13 == 0) goto L10c
            r11.add(r13)
        L10c:
            r13 = r4
            goto Le4
        L10e:
            p042bi.o.z()
            throw r3
        L112:
            return r11
        L113:
            java.lang.String r11 = "fetchBulkReverseGeocode: reverseBulkGeocode has null or empty address"
            com.google.android.exoplayer2.util.Log.d(r4, r11)
        L118:
            bi.x r11 = p042bi.x.f36258a
            return r11
    }

    public final java.lang.Object c(p200j8.B r7, p150gi.c r8) {
            r6 = this;
            boolean r0 = r8 instanceof p200j8.E
            if (r0 == 0) goto L13
            r0 = r8
            j8.E r0 = (p200j8.E) r0
            int r1 = r0.f60257e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f60257e = r1
            goto L18
        L13:
            j8.E r0 = new j8.E
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.f60255c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f60257e
            r3 = 1
            java.lang.String r4 = p200j8.J.f60278b
            r5 = 0
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            j8.B r7 = r0.f60254b
            j8.J r6 = r0.f60253a
            p020ai.r.b(r8)
            goto L73
        L2e:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L36:
            p020ai.r.b(r8)
            if (r7 == 0) goto Lb4
            java.lang.String r8 = "fetchReverseGeocode: fetching reverse geocode from server"
            com.google.android.exoplayer2.util.Log.d(r4, r8)
            j8.u r8 = new j8.u
            r8.<init>()
            r0.f60253a = r6
            r0.f60254b = r7
            r0.f60257e = r3
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            double r2 = r7.f60240a
            r8.append(r2)
            java.lang.String r2 = ","
            r8.append(r2)
            double r2 = r7.f60241b
            r8.append(r2)
            java.lang.String r8 = r8.toString()
            Xj.c r2 = Nj.Y.f13596a
            Xj.b r2 = Xj.b.f26480b
            j8.t r3 = new j8.t
            r3.<init>(r8, r5)
            java.lang.Object r8 = Nj.C1699g.f(r2, r3, r0)
            if (r8 != r1) goto L73
            return r1
        L73:
            k9.l r8 = (p222k9.l) r8
            if (r8 == 0) goto L7a
            k9.m[] r0 = r8.f62632a
            goto L7b
        L7a:
            r0 = r5
        L7b:
            if (r8 == 0) goto L80
            com.apple.android.music.mediaapi.models.Error[] r1 = r8.f62633b
            goto L81
        L80:
            r1 = r5
        L81:
            if (r1 == 0) goto L9e
            int r1 = r1.length
            if (r1 != 0) goto L87
            goto L9e
        L87:
            if (r8 == 0) goto L8c
            com.apple.android.music.mediaapi.models.Error[] r8 = r8.f62633b
            goto L8d
        L8c:
            r8 = r5
        L8d:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "fetchReverseGeocode: reverseGeocode errors "
            r1.<init>(r2)
            r1.append(r8)
            java.lang.String r8 = r1.toString()
            com.google.android.exoplayer2.util.Log.e(r4, r8)
        L9e:
            if (r0 == 0) goto Laf
            int r8 = r0.length
            if (r8 != 0) goto La4
            goto Laf
        La4:
            r8 = 0
            r8 = r0[r8]
            r6.getClass()
            j8.C r6 = a(r8, r7)
            return r6
        Laf:
            java.lang.String r6 = "fetchReverseGeocode: reverseGeocode has null or empty address"
            com.google.android.exoplayer2.util.Log.d(r4, r6)
        Lb4:
            return r5
    }

    public final java.lang.Object d(p200j8.B r7, p150gi.c r8) {
            r6 = this;
            boolean r0 = r8 instanceof p200j8.F
            if (r0 == 0) goto L13
            r0 = r8
            j8.F r0 = (p200j8.F) r0
            int r1 = r0.f60262e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f60262e = r1
            goto L18
        L13:
            j8.F r0 = new j8.F
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r6 = r0.f60260c
            fi.a r8 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r0.f60262e
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L3e
            if (r1 == r3) goto L38
            if (r1 != r2) goto L30
            java.lang.String r7 = r0.f60259b
            j8.B r8 = r0.f60258a
            p020ai.r.b(r6)
            r2 = r7
            r1 = r8
            goto L79
        L30:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L38:
            j8.B r7 = r0.f60258a
            p020ai.r.b(r6)
            goto L4e
        L3e:
            p020ai.r.b(r6)
            ja.r r6 = p202ja.r.f60901a
            r0.f60258a = r7
            r0.f60262e = r3
            java.lang.Object r6 = r6.d(r0)
            if (r6 != r8) goto L4e
            goto L75
        L4e:
            j8.B r6 = (p200j8.B) r6
            if (r7 == 0) goto L8d
            boolean r6 = kotlin.jvm.internal.l.c(r6, r7)
            if (r6 == 0) goto L8d
            java.lang.String r6 = f(r7)
            ja.r r1 = p202ja.r.f60901a
            r0.f60258a = r7
            r0.f60259b = r6
            r0.f60262e = r2
            r1.getClass()
            ja.E0 r1 = p202ja.r.f()
            O2.e$a<java.lang.String> r2 = p202ja.r.f60903c
            java.lang.String r3 = ""
            java.lang.Object r0 = r1.e(r2, r3, r0)
            if (r0 != r8) goto L76
        L75:
            return r8
        L76:
            r2 = r6
            r1 = r7
            r6 = r0
        L79:
            r3 = r6
            java.lang.String r3 = (java.lang.String) r3
            if (r2 == 0) goto L8d
            int r6 = r3.length()
            if (r6 <= 0) goto L8d
            j8.C r0 = new j8.C
            java.lang.String r5 = ""
            r4 = r3
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
        L8d:
            r6 = 0
            return r6
    }

    public final java.lang.Object e(p200j8.B r7, p150gi.c r8) {
            r6 = this;
            boolean r0 = r8 instanceof p200j8.G
            if (r0 == 0) goto L13
            r0 = r8
            j8.G r0 = (p200j8.G) r0
            int r1 = r0.f60267e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f60267e = r1
            goto L18
        L13:
            j8.G r0 = new j8.G
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r6 = r0.f60265c
            fi.a r8 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r0.f60267e
            r2 = 1
            if (r1 == 0) goto L35
            if (r1 != r2) goto L2d
            java.lang.String r7 = r0.f60264b
            j8.B r8 = r0.f60263a
            p020ai.r.b(r6)
            r2 = r7
            r1 = r8
            goto L5b
        L2d:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L35:
            p020ai.r.b(r6)
            if (r7 == 0) goto L6f
            java.lang.String r6 = f(r7)
            ja.r r1 = p202ja.r.f60901a
            r0.f60263a = r7
            r0.f60264b = r6
            r0.f60267e = r2
            r1.getClass()
            ja.E0 r1 = p202ja.r.f()
            O2.e$a<java.lang.String> r2 = p202ja.r.f60909i
            java.lang.String r3 = ""
            java.lang.Object r0 = r1.e(r2, r3, r0)
            if (r0 != r8) goto L58
            return r8
        L58:
            r2 = r6
            r1 = r7
            r6 = r0
        L5b:
            r3 = r6
            java.lang.String r3 = (java.lang.String) r3
            if (r2 == 0) goto L6f
            int r6 = r3.length()
            if (r6 <= 0) goto L6f
            j8.C r0 = new j8.C
            java.lang.String r5 = ""
            r4 = r3
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
        L6f:
            r6 = 0
            return r6
    }

    public final java.lang.Object g(p150gi.c r6) {
            r5 = this;
            boolean r0 = r6 instanceof p200j8.H
            if (r0 == 0) goto L13
            r0 = r6
            j8.H r0 = (p200j8.H) r0
            int r1 = r0.f60271d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f60271d = r1
            goto L18
        L13:
            j8.H r0 = new j8.H
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.f60269b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f60271d
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L38
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            p020ai.r.b(r6)
            return r6
        L2a:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L32:
            j8.J r5 = r0.f60268a
            p020ai.r.b(r6)
            goto L48
        L38:
            p020ai.r.b(r6)
            ja.r r6 = p202ja.r.f60901a
            r0.f60268a = r5
            r0.f60271d = r4
            java.io.Serializable r6 = r6.e(r0)
            if (r6 != r1) goto L48
            goto L68
        L48:
            java.util.List r6 = (java.util.List) r6
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r4 = "getRecentLocationOptions(): "
            r2.<init>(r4)
            r2.append(r6)
            java.lang.String r2 = r2.toString()
            java.lang.String r4 = p200j8.J.f60278b
            com.google.android.exoplayer2.util.Log.d(r4, r2)
            r2 = 0
            r0.f60268a = r2
            r0.f60271d = r3
            java.io.Serializable r5 = r5.b(r6, r0)
            if (r5 != r1) goto L69
        L68:
            return r1
        L69:
            return r5
    }

    public final java.lang.Object h(p150gi.c r8) {
            r7 = this;
            boolean r0 = r8 instanceof p200j8.I
            if (r0 == 0) goto L13
            r0 = r8
            j8.I r0 = (p200j8.I) r0
            int r1 = r0.f60276e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f60276e = r1
            goto L18
        L13:
            j8.I r0 = new j8.I
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.f60274c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f60276e
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L43
            if (r2 == r5) goto L3d
            if (r2 == r4) goto L35
            if (r2 != r3) goto L2d
            p020ai.r.b(r8)
            return r8
        L2d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L35:
            j8.B r7 = r0.f60273b
            j8.J r2 = r0.f60272a
            p020ai.r.b(r8)
            goto L77
        L3d:
            j8.J r7 = r0.f60272a
            p020ai.r.b(r8)
            goto L51
        L43:
            p020ai.r.b(r8)
            r0.f60272a = r7
            r0.f60276e = r5
            java.lang.Object r8 = p202ja.r.a(r0)
            if (r8 != r1) goto L51
            goto L88
        L51:
            j8.B r8 = (p200j8.B) r8
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r5 = "getSelectedLocationOption(): "
            r2.<init>(r5)
            r2.append(r8)
            java.lang.String r2 = r2.toString()
            java.lang.String r5 = p200j8.J.f60278b
            com.google.android.exoplayer2.util.Log.d(r5, r2)
            r0.f60272a = r7
            r0.f60273b = r8
            r0.f60276e = r4
            java.lang.Object r2 = r7.c(r8, r0)
            if (r2 != r1) goto L73
            goto L88
        L73:
            r6 = r2
            r2 = r7
            r7 = r8
            r8 = r6
        L77:
            j8.C r8 = (p200j8.C) r8
            if (r8 != 0) goto L8a
            r8 = 0
            r0.f60272a = r8
            r0.f60273b = r8
            r0.f60276e = r3
            java.lang.Object r7 = r2.e(r7, r0)
            if (r7 != r1) goto L89
        L88:
            return r1
        L89:
            return r7
        L8a:
            return r8
    }
}
