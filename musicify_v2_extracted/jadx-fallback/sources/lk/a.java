package lk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements jk.v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final jk.C5164c f64551a;

    /* JADX INFO: renamed from: lk.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0764a {
        public static final jk.D a(jk.D r2) {
                r0 = 0
                if (r2 == 0) goto L6
                jk.F r1 = r2.f61299g
                goto L7
            L6:
                r1 = r0
            L7:
                if (r1 == 0) goto L13
                jk.D$a r2 = r2.h()
                r2.f61311g = r0
                jk.D r2 = r2.a()
            L13:
                return r2
        }

        public static boolean b(java.lang.String r1) {
                java.lang.String r0 = "Connection"
                boolean r0 = r0.equalsIgnoreCase(r1)
                if (r0 != 0) goto L42
                java.lang.String r0 = "Keep-Alive"
                boolean r0 = r0.equalsIgnoreCase(r1)
                if (r0 != 0) goto L42
                java.lang.String r0 = "Proxy-Authenticate"
                boolean r0 = r0.equalsIgnoreCase(r1)
                if (r0 != 0) goto L42
                java.lang.String r0 = "Proxy-Authorization"
                boolean r0 = r0.equalsIgnoreCase(r1)
                if (r0 != 0) goto L42
                java.lang.String r0 = "TE"
                boolean r0 = r0.equalsIgnoreCase(r1)
                if (r0 != 0) goto L42
                java.lang.String r0 = "Trailers"
                boolean r0 = r0.equalsIgnoreCase(r1)
                if (r0 != 0) goto L42
                java.lang.String r0 = "Transfer-Encoding"
                boolean r0 = r0.equalsIgnoreCase(r1)
                if (r0 != 0) goto L42
                java.lang.String r0 = "Upgrade"
                boolean r1 = r0.equalsIgnoreCase(r1)
                if (r1 != 0) goto L42
                r1 = 1
                return r1
            L42:
                r1 = 0
                return r1
        }
    }

    static {
            return
    }

    public a(jk.C5164c r1) {
            r0 = this;
            r0.<init>()
            r0.f64551a = r1
            return
    }

    @Override // jk.v
    public final jk.D a(ok.f r32) throws java.io.IOException {
            r31 = this;
            r0 = r31
            r1 = r32
            nk.e r3 = r1.f67434a
            jk.c r4 = r0.f64551a
            r5 = 0
            r6 = 0
            if (r4 == 0) goto Le1
            jk.A r7 = r1.f67438e
            java.lang.String r8 = "request"
            kotlin.jvm.internal.l.g(r7, r8)
            jk.u r8 = r7.f61278a
            java.lang.String r9 = jk.C5164c.b.a(r8)
            lk.d r4 = r4.f61335a     // Catch: java.io.IOException -> Le1
            lk.d$c r4 = r4.h(r9)     // Catch: java.io.IOException -> Le1
            if (r4 != 0) goto L24
            r2 = r5
            goto Le2
        L24:
            jk.c$c r9 = new jk.c$c     // Catch: java.io.IOException -> Lde
            java.util.ArrayList r10 = r4.f64598c     // Catch: java.io.IOException -> Lde
            java.lang.Object r10 = r10.get(r6)     // Catch: java.io.IOException -> Lde
            wk.I r10 = (wk.I) r10     // Catch: java.io.IOException -> Lde
            r9.<init>(r10)     // Catch: java.io.IOException -> Lde
            jk.t r10 = r9.f61343b     // Catch: java.io.IOException -> Lde
            java.lang.String r11 = r9.f61344c     // Catch: java.io.IOException -> Lde
            jk.u r12 = r9.f61342a     // Catch: java.io.IOException -> Lde
            jk.t r13 = r9.f61348g
            java.lang.String r14 = "Content-Type"
            java.lang.String r14 = r13.d(r14)
            java.lang.String r15 = "Content-Length"
            java.lang.String r15 = r13.d(r15)
            jk.A$a r6 = new jk.A$a
            r6.<init>()
            java.lang.String r2 = "url"
            kotlin.jvm.internal.l.g(r12, r2)
            r6.f61284a = r12
            r6.f(r11, r5)
            r6.e(r10)
            jk.A r2 = r6.b()
            jk.D$a r6 = new jk.D$a
            r6.<init>()
            r6.f61305a = r2
            jk.z r2 = r9.f61345d
            java.lang.String r5 = "protocol"
            kotlin.jvm.internal.l.g(r2, r5)
            r6.f61306b = r2
            int r2 = r9.f61346e
            r6.f61307c = r2
            java.lang.String r2 = r9.f61347f
            java.lang.String r5 = "message"
            kotlin.jvm.internal.l.g(r2, r5)
            r6.f61308d = r2
            r6.c(r13)
            jk.c$a r2 = new jk.c$a
            r2.<init>(r4, r14, r15)
            r6.f61311g = r2
            jk.s r2 = r9.f61349h
            r6.f61309e = r2
            long r4 = r9.f61350i
            r6.f61315k = r4
            long r4 = r9.f61351j
            r6.l = r4
            jk.D r2 = r6.a()
            boolean r4 = r12.equals(r8)
            if (r4 == 0) goto Ld6
            java.lang.String r4 = r7.f61279b
            boolean r4 = r11.equals(r4)
            if (r4 == 0) goto Ld6
            jk.t r4 = r2.f61298f
            java.util.Set r4 = jk.C5164c.b.c(r4)
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            boolean r5 = r4 instanceof java.util.Collection
            if (r5 == 0) goto Lb6
            r5 = r4
            java.util.Collection r5 = (java.util.Collection) r5
            boolean r5 = r5.isEmpty()
            if (r5 == 0) goto Lb6
            goto Le2
        Lb6:
            java.util.Iterator r4 = r4.iterator()
        Lba:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto Le2
            java.lang.Object r5 = r4.next()
            java.lang.String r5 = (java.lang.String) r5
            java.util.List r6 = r10.s(r5)
            jk.t r8 = r7.f61280c
            java.util.List r5 = r8.s(r5)
            boolean r5 = r6.equals(r5)
            if (r5 != 0) goto Lba
        Ld6:
            jk.F r2 = r2.f61299g
            if (r2 == 0) goto Le1
            kk.b.d(r2)
            goto Le1
        Lde:
            kk.b.d(r4)
        Le1:
            r2 = 0
        Le2:
            long r4 = java.lang.System.currentTimeMillis()
            jk.A r6 = r1.f67438e
            java.lang.String r7 = "request"
            kotlin.jvm.internal.l.g(r6, r7)
            if (r2 == 0) goto L168
            long r10 = r2.l
            long r12 = r2.f61303x
            jk.t r14 = r2.f61298f
            int r15 = r14.size()
            r8 = 0
            r9 = -1
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
        L107:
            if (r8 >= r15) goto L165
            java.lang.String r7 = r14.e(r8)
            r25 = r4
            java.lang.String r4 = r14.q(r8)
            java.lang.String r5 = "Date"
            r27 = r8
            r8 = 1
            boolean r5 = Gj.w.y(r7, r5, r8)
            if (r5 == 0) goto L127
            java.util.Date r5 = ok.c.a(r4)
            r22 = r4
            r17 = r5
            goto L15f
        L127:
            java.lang.String r5 = "Expires"
            boolean r5 = Gj.w.y(r7, r5, r8)
            if (r5 == 0) goto L136
            java.util.Date r4 = ok.c.a(r4)
            r19 = r4
            goto L15f
        L136:
            java.lang.String r5 = "Last-Modified"
            boolean r5 = Gj.w.y(r7, r5, r8)
            if (r5 == 0) goto L147
            java.util.Date r5 = ok.c.a(r4)
            r21 = r4
            r18 = r5
            goto L15f
        L147:
            java.lang.String r5 = "ETag"
            boolean r5 = Gj.w.y(r7, r5, r8)
            if (r5 == 0) goto L152
            r20 = r4
            goto L15f
        L152:
            java.lang.String r5 = "Age"
            boolean r5 = Gj.w.y(r7, r5, r8)
            if (r5 == 0) goto L15f
            r5 = -1
            int r9 = kk.b.y(r5, r4)
        L15f:
            int r4 = r27 + 1
            r8 = r4
            r4 = r25
            goto L107
        L165:
            r25 = r4
            goto L17a
        L168:
            r9 = -1
            r10 = 0
            r12 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            goto L165
        L17a:
            if (r2 != 0) goto L184
            lk.c r4 = new lk.c
            r5 = 0
            r4.<init>(r6, r5)
            goto L318
        L184:
            r5 = 0
            jk.u r4 = r6.f61278a
            boolean r4 = r4.f61461j
            if (r4 == 0) goto L196
            jk.s r4 = r2.f61297e
            if (r4 != 0) goto L196
            lk.c r4 = new lk.c
            r4.<init>(r6, r5)
            goto L318
        L196:
            boolean r4 = lk.c.a.a(r6, r2)
            if (r4 != 0) goto L1a3
            lk.c r4 = new lk.c
            r4.<init>(r6, r5)
            goto L318
        L1a3:
            jk.d r4 = r6.a()
            boolean r5 = r4.f61361a
            if (r5 != 0) goto L312
            java.lang.String r5 = "If-Modified-Since"
            jk.t r7 = r6.f61280c
            java.lang.String r7 = r7.d(r5)
            if (r7 != 0) goto L312
            java.lang.String r7 = "If-None-Match"
            jk.t r8 = r6.f61280c
            java.lang.String r8 = r8.d(r7)
            if (r8 == 0) goto L1c1
            goto L312
        L1c1:
            jk.d r8 = r2.a()
            if (r17 == 0) goto L1d7
            long r14 = r17.getTime()
            long r14 = r12 - r14
            r27 = r10
            r10 = 0
            long r14 = java.lang.Math.max(r10, r14)
        L1d5:
            r10 = -1
            goto L1dc
        L1d7:
            r27 = r10
            r14 = 0
            goto L1d5
        L1dc:
            if (r9 == r10) goto L1ec
            java.util.concurrent.TimeUnit r10 = java.util.concurrent.TimeUnit.SECONDS
            r29 = r12
            long r11 = (long) r9
            long r9 = r10.toMillis(r11)
            long r14 = java.lang.Math.max(r14, r9)
            goto L1ee
        L1ec:
            r29 = r12
        L1ee:
            long r12 = r29 - r27
            long r9 = r25 - r29
            long r14 = r14 + r12
            long r14 = r14 + r9
            jk.d r9 = r2.a()
            int r9 = r9.f61363c
            r10 = -1
            if (r9 == r10) goto L208
            java.util.concurrent.TimeUnit r10 = java.util.concurrent.TimeUnit.SECONDS
            long r11 = (long) r9
            long r9 = r10.toMillis(r11)
            r10 = r9
        L205:
            r23 = 0
            goto L25c
        L208:
            if (r19 == 0) goto L223
            if (r17 == 0) goto L211
            long r12 = r17.getTime()
            goto L213
        L211:
            r12 = r29
        L213:
            long r9 = r19.getTime()
            long r10 = r9 - r12
            r23 = 0
            int r9 = (r10 > r23 ? 1 : (r10 == r23 ? 0 : -1))
            if (r9 <= 0) goto L220
            goto L205
        L220:
            r10 = 0
            goto L205
        L223:
            if (r18 == 0) goto L259
            jk.A r9 = r2.f61293a
            jk.u r9 = r9.f61278a
            java.util.ArrayList r9 = r9.f61458g
            if (r9 != 0) goto L22f
            r9 = 0
            goto L23b
        L22f:
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            jk.u.b.e(r9, r10)
            java.lang.String r9 = r10.toString()
        L23b:
            if (r9 != 0) goto L259
            if (r17 == 0) goto L244
            long r10 = r17.getTime()
            goto L246
        L244:
            r10 = r27
        L246:
            long r12 = r18.getTime()
            long r10 = r10 - r12
            r23 = 0
            int r9 = (r10 > r23 ? 1 : (r10 == r23 ? 0 : -1))
            if (r9 <= 0) goto L256
            r9 = 10
            long r12 = (long) r9
            long r10 = r10 / r12
            goto L25c
        L256:
            r10 = r23
            goto L25c
        L259:
            r23 = 0
            goto L256
        L25c:
            int r9 = r4.f61363c
            r12 = -1
            if (r9 == r12) goto L26f
            java.util.concurrent.TimeUnit r13 = java.util.concurrent.TimeUnit.SECONDS
            r25 = r14
            long r14 = (long) r9
            long r13 = r13.toMillis(r14)
            long r10 = java.lang.Math.min(r10, r13)
            goto L271
        L26f:
            r25 = r14
        L271:
            int r9 = r4.f61369i
            if (r9 == r12) goto L27d
            java.util.concurrent.TimeUnit r13 = java.util.concurrent.TimeUnit.SECONDS
            long r14 = (long) r9
            long r13 = r13.toMillis(r14)
            goto L27f
        L27d:
            r13 = r23
        L27f:
            boolean r9 = r8.f61367g
            if (r9 != 0) goto L290
            int r4 = r4.f61368h
            if (r4 == r12) goto L290
            java.util.concurrent.TimeUnit r9 = java.util.concurrent.TimeUnit.SECONDS
            r12 = r5
            long r4 = (long) r4
            long r4 = r9.toMillis(r4)
            goto L293
        L290:
            r12 = r5
            r4 = r23
        L293:
            boolean r8 = r8.f61361a
            if (r8 != 0) goto L2d7
            long r14 = r25 + r13
            long r4 = r4 + r10
            int r4 = (r14 > r4 ? 1 : (r14 == r4 ? 0 : -1))
            if (r4 >= 0) goto L2d7
            jk.D$a r4 = r2.h()
            int r5 = (r14 > r10 ? 1 : (r14 == r10 ? 0 : -1))
            if (r5 < 0) goto L2af
            java.lang.String r5 = "110 HttpURLConnection \"Response is stale\""
            java.lang.String r7 = "Warning"
            jk.t$a r8 = r4.f61310f
            r8.a(r7, r5)
        L2af:
            r7 = 86400000(0x5265c00, double:4.2687272E-316)
            int r5 = (r25 > r7 ? 1 : (r25 == r7 ? 0 : -1))
            if (r5 <= 0) goto L2ca
            jk.d r5 = r2.a()
            int r5 = r5.f61363c
            r10 = -1
            if (r5 != r10) goto L2ca
            if (r19 != 0) goto L2ca
            java.lang.String r5 = "113 HttpURLConnection \"Heuristic expiration\""
            java.lang.String r7 = "Warning"
            jk.t$a r8 = r4.f61310f
            r8.a(r7, r5)
        L2ca:
            lk.c r5 = new lk.c
            jk.D r4 = r4.a()
            r7 = 0
            r5.<init>(r7, r4)
            r4 = r5
            r5 = r7
            goto L318
        L2d7:
            if (r20 == 0) goto L2dd
            r5 = r7
            r4 = r20
            goto L2e8
        L2dd:
            if (r18 == 0) goto L2e3
            r5 = r12
            r4 = r21
            goto L2e8
        L2e3:
            if (r17 == 0) goto L30b
            r5 = r12
            r4 = r22
        L2e8:
            jk.t r7 = r6.f61280c
            jk.t$a r7 = r7.f()
            kotlin.jvm.internal.l.d(r4)
            r7.c(r5, r4)
            jk.A$a r4 = r6.b()
            jk.t r5 = r7.e()
            r4.e(r5)
            jk.A r4 = r4.b()
            lk.c r5 = new lk.c
            r5.<init>(r4, r2)
            r4 = r5
            r5 = 0
            goto L318
        L30b:
            lk.c r4 = new lk.c
            r5 = 0
            r4.<init>(r6, r5)
            goto L318
        L312:
            r5 = 0
            lk.c r4 = new lk.c
            r4.<init>(r6, r5)
        L318:
            jk.A r7 = r4.f64556a
            if (r7 == 0) goto L329
            jk.d r6 = r6.a()
            boolean r6 = r6.f61370j
            if (r6 == 0) goto L329
            lk.c r4 = new lk.c
            r4.<init>(r5, r5)
        L329:
            jk.A r6 = r4.f64556a
            jk.D r4 = r4.f64557b
            jk.c r7 = r0.f64551a
            if (r7 == 0) goto L333
            monitor-enter(r7)
            monitor-exit(r7)
        L333:
            if (r3 == 0) goto L337
            r7 = r3
            goto L338
        L337:
            r7 = r5
        L338:
            if (r7 == 0) goto L33e
            jk.p r7 = r7.f66190d
            if (r7 != 0) goto L340
        L33e:
            jk.p r7 = jk.p.NONE
        L340:
            if (r2 == 0) goto L34b
            if (r4 != 0) goto L34b
            jk.F r8 = r2.f61299g
            if (r8 == 0) goto L34b
            kk.b.d(r8)
        L34b:
            r8 = -1
            if (r6 != 0) goto L384
            if (r4 != 0) goto L384
            jk.D$a r0 = new jk.D$a
            r0.<init>()
            jk.A r1 = r1.f67438e
            java.lang.String r2 = "request"
            kotlin.jvm.internal.l.g(r1, r2)
            r0.f61305a = r1
            jk.z r1 = jk.z.HTTP_1_1
            java.lang.String r2 = "protocol"
            kotlin.jvm.internal.l.g(r1, r2)
            r0.f61306b = r1
            r1 = 504(0x1f8, float:7.06E-43)
            r0.f61307c = r1
            java.lang.String r1 = "Unsatisfiable Request (only-if-cached)"
            r0.f61308d = r1
            jk.E r1 = kk.b.f62959c
            r0.f61311g = r1
            r0.f61315k = r8
            long r1 = java.lang.System.currentTimeMillis()
            r0.l = r1
            jk.D r0 = r0.a()
            r7.satisfactionFailure(r3, r0)
            return r0
        L384:
            if (r6 != 0) goto L3a0
            kotlin.jvm.internal.l.d(r4)
            jk.D$a r0 = r4.h()
            jk.D r1 = lk.a.C0764a.a(r4)
            java.lang.String r2 = "cacheResponse"
            jk.D.a.b(r2, r1)
            r0.f61313i = r1
            jk.D r0 = r0.a()
            r7.cacheHit(r3, r0)
            return r0
        L3a0:
            if (r4 == 0) goto L3a6
            r7.cacheConditionalHit(r3, r4)
            goto L3ad
        L3a6:
            jk.c r10 = r0.f64551a
            if (r10 == 0) goto L3ad
            r7.cacheMiss(r3)
        L3ad:
            jk.D r1 = r1.b(r6)     // Catch: java.lang.Throwable -> L5d5
            if (r4 == 0) goto L4bd
            int r2 = r1.f61296d
            r10 = 304(0x130, float:4.26E-43)
            if (r2 != r10) goto L4b6
            jk.D$a r2 = r4.h()
            jk.t r6 = r4.f61298f
            jk.t r8 = r1.f61298f
            jk.t$a r9 = new jk.t$a
            r9.<init>()
            int r10 = r6.size()
            r11 = 0
        L3cb:
            if (r11 >= r10) goto L416
            java.lang.String r12 = r6.e(r11)
            java.lang.String r13 = r6.q(r11)
            java.lang.String r14 = "Warning"
            boolean r14 = r14.equalsIgnoreCase(r12)
            if (r14 == 0) goto L3e9
            java.lang.String r14 = "1"
            r15 = 0
            boolean r14 = Gj.w.E(r13, r14, r15)
            if (r14 == 0) goto L3ea
        L3e6:
            r16 = 1
            goto L413
        L3e9:
            r15 = 0
        L3ea:
            java.lang.String r14 = "Content-Length"
            boolean r14 = r14.equalsIgnoreCase(r12)
            if (r14 != 0) goto L40f
            java.lang.String r14 = "Content-Encoding"
            boolean r14 = r14.equalsIgnoreCase(r12)
            if (r14 != 0) goto L40f
            java.lang.String r14 = "Content-Type"
            boolean r14 = r14.equalsIgnoreCase(r12)
            if (r14 == 0) goto L403
            goto L40f
        L403:
            boolean r14 = lk.a.C0764a.b(r12)
            if (r14 == 0) goto L40f
            java.lang.String r14 = r8.d(r12)
            if (r14 != 0) goto L3e6
        L40f:
            r9.c(r12, r13)
            goto L3e6
        L413:
            int r11 = r11 + 1
            goto L3cb
        L416:
            r15 = 0
            int r6 = r8.size()
        L41b:
            if (r15 >= r6) goto L44c
            java.lang.String r10 = r8.e(r15)
            java.lang.String r11 = "Content-Length"
            boolean r11 = r11.equalsIgnoreCase(r10)
            if (r11 != 0) goto L447
            java.lang.String r11 = "Content-Encoding"
            boolean r11 = r11.equalsIgnoreCase(r10)
            if (r11 != 0) goto L447
            java.lang.String r11 = "Content-Type"
            boolean r11 = r11.equalsIgnoreCase(r10)
            if (r11 == 0) goto L43a
            goto L447
        L43a:
            boolean r11 = lk.a.C0764a.b(r10)
            if (r11 == 0) goto L447
            java.lang.String r11 = r8.q(r15)
            r9.c(r10, r11)
        L447:
            r16 = 1
            int r15 = r15 + 1
            goto L41b
        L44c:
            jk.t r6 = r9.e()
            r2.c(r6)
            long r8 = r1.l
            r2.f61315k = r8
            long r8 = r1.f61303x
            r2.l = r8
            jk.D r6 = lk.a.C0764a.a(r4)
            java.lang.String r8 = "cacheResponse"
            jk.D.a.b(r8, r6)
            r2.f61313i = r6
            jk.D r6 = lk.a.C0764a.a(r1)
            java.lang.String r8 = "networkResponse"
            jk.D.a.b(r8, r6)
            r2.f61312h = r6
            jk.D r2 = r2.a()
            jk.F r1 = r1.f61299g
            kotlin.jvm.internal.l.d(r1)
            r1.close()
            jk.c r1 = r0.f64551a
            kotlin.jvm.internal.l.d(r1)
            monitor-enter(r1)
            monitor-exit(r1)
            jk.c r0 = r0.f64551a
            r0.getClass()
            jk.c$c r0 = new jk.c$c
            r0.<init>(r2)
            java.lang.String r1 = "null cannot be cast to non-null type okhttp3.Cache.CacheResponseBody"
            jk.F r4 = r4.f61299g
            kotlin.jvm.internal.l.e(r4, r1)
            jk.c$a r4 = (jk.C5164c.a) r4
            lk.d$c r1 = r4.f61336a
            java.lang.String r4 = r1.f64596a     // Catch: java.io.IOException -> L4ad
            long r8 = r1.f64597b     // Catch: java.io.IOException -> L4ad
            lk.d r1 = r1.f64599d     // Catch: java.io.IOException -> L4ad
            lk.d$a r5 = r1.c(r8, r4)     // Catch: java.io.IOException -> L4ad
            if (r5 != 0) goto L4a6
            goto L4b2
        L4a6:
            r0.c(r5)     // Catch: java.io.IOException -> L4ad
            r5.b()     // Catch: java.io.IOException -> L4ad
            goto L4b2
        L4ad:
            if (r5 == 0) goto L4b2
            r5.a()     // Catch: java.io.IOException -> L4b2
        L4b2:
            r7.cacheHit(r3, r2)
            return r2
        L4b6:
            jk.F r2 = r4.f61299g
            if (r2 == 0) goto L4bd
            kk.b.d(r2)
        L4bd:
            jk.D$a r2 = r1.h()
            jk.D r10 = lk.a.C0764a.a(r4)
            java.lang.String r11 = "cacheResponse"
            jk.D.a.b(r11, r10)
            r2.f61313i = r10
            jk.D r1 = lk.a.C0764a.a(r1)
            java.lang.String r10 = "networkResponse"
            jk.D.a.b(r10, r1)
            r2.f61312h = r1
            jk.D r1 = r2.a()
            jk.c r2 = r0.f64551a
            if (r2 == 0) goto L5d4
            boolean r2 = ok.e.a(r1)
            if (r2 == 0) goto L5a0
            boolean r2 = lk.c.a.a(r6, r1)
            if (r2 == 0) goto L5a0
            jk.c r0 = r0.f64551a
            r0.getClass()
            jk.A r2 = r1.f61293a
            java.lang.String r6 = r2.f61279b
            java.lang.String r10 = "method"
            kotlin.jvm.internal.l.g(r6, r10)
            java.lang.String r10 = "POST"
            boolean r10 = r6.equals(r10)
            if (r10 != 0) goto L561
            java.lang.String r10 = "PATCH"
            boolean r10 = r6.equals(r10)
            if (r10 != 0) goto L561
            java.lang.String r10 = "PUT"
            boolean r10 = r6.equals(r10)
            if (r10 != 0) goto L561
            java.lang.String r10 = "DELETE"
            boolean r10 = r6.equals(r10)
            if (r10 != 0) goto L561
            java.lang.String r10 = "MOVE"
            boolean r10 = r6.equals(r10)
            if (r10 == 0) goto L522
            goto L561
        L522:
            java.lang.String r10 = "GET"
            boolean r6 = r6.equals(r10)
            if (r6 != 0) goto L52b
            goto L564
        L52b:
            jk.t r6 = r1.f61298f
            java.util.Set r6 = jk.C5164c.b.c(r6)
            java.lang.String r10 = "*"
            boolean r6 = r6.contains(r10)
            if (r6 == 0) goto L53a
            goto L564
        L53a:
            jk.c$c r6 = new jk.c$c
            r6.<init>(r1)
            lk.d r10 = r0.f61335a     // Catch: java.io.IOException -> L55a
            jk.u r2 = r2.f61278a     // Catch: java.io.IOException -> L55a
            java.lang.String r2 = jk.C5164c.b.a(r2)     // Catch: java.io.IOException -> L55a
            Gj.n r11 = lk.d.f64558U     // Catch: java.io.IOException -> L55a
            lk.d$a r2 = r10.c(r8, r2)     // Catch: java.io.IOException -> L55a
            if (r2 != 0) goto L550
            goto L564
        L550:
            r6.c(r2)     // Catch: java.io.IOException -> L55b
            jk.c$d r6 = new jk.c$d     // Catch: java.io.IOException -> L55b
            r6.<init>(r0, r2)     // Catch: java.io.IOException -> L55b
            r5 = r6
            goto L564
        L55a:
            r2 = r5
        L55b:
            if (r2 == 0) goto L564
            r2.a()     // Catch: java.io.IOException -> L564
            goto L564
        L561:
            r0.a(r2)     // Catch: java.io.IOException -> L564
        L564:
            if (r5 != 0) goto L567
            goto L59a
        L567:
            jk.c$d$a r0 = r5.f61354c
            jk.F r2 = r1.f61299g
            kotlin.jvm.internal.l.d(r2)
            wk.h r2 = r2.h()
            wk.B r0 = wk.v.a(r0)
            lk.b r6 = new lk.b
            r6.<init>(r2, r5, r0)
            java.lang.String r0 = "Content-Type"
            java.lang.String r0 = jk.D.b(r0, r1)
            jk.F r2 = r1.f61299g
            long r8 = r2.b()
            jk.D$a r1 = r1.h()
            ok.g r2 = new ok.g
            wk.C r5 = wk.v.b(r6)
            r2.<init>(r0, r8, r5)
            r1.f61311g = r2
            jk.D r1 = r1.a()
        L59a:
            if (r4 == 0) goto L59f
            r7.cacheMiss(r3)
        L59f:
            return r1
        L5a0:
            java.lang.String r2 = r6.f61279b
            java.lang.String r3 = "method"
            kotlin.jvm.internal.l.g(r2, r3)
            java.lang.String r3 = "POST"
            boolean r3 = r2.equals(r3)
            if (r3 != 0) goto L5cf
            java.lang.String r3 = "PATCH"
            boolean r3 = r2.equals(r3)
            if (r3 != 0) goto L5cf
            java.lang.String r3 = "PUT"
            boolean r3 = r2.equals(r3)
            if (r3 != 0) goto L5cf
            java.lang.String r3 = "DELETE"
            boolean r3 = r2.equals(r3)
            if (r3 != 0) goto L5cf
            java.lang.String r3 = "MOVE"
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L5d4
        L5cf:
            jk.c r0 = r0.f64551a     // Catch: java.io.IOException -> L5d4
            r0.a(r6)     // Catch: java.io.IOException -> L5d4
        L5d4:
            return r1
        L5d5:
            r0 = move-exception
            if (r2 == 0) goto L5df
            jk.F r1 = r2.f61299g
            if (r1 == 0) goto L5df
            kk.b.d(r1)
        L5df:
            throw r0
    }
}
