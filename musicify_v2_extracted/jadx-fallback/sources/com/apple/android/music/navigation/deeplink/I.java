package com.apple.android.music.navigation.deeplink;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.apple.android.music.navigation.deeplink.I f45586a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final java.util.List<com.apple.android.music.navigation.deeplink.j> f45587b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final java.util.Set<java.lang.String> f45588c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final java.util.Set<java.lang.String> f45589d = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final com.apple.android.music.navigation.deeplink.y f45590a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f45591b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final com.apple.android.music.common.EnumC3570z f45592c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final java.lang.String f45593d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final java.util.Set<com.apple.android.music.navigation.deeplink.EnumC3834c> f45594e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final N9.a f45595f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final com.apple.android.music.navigation.deeplink.EnumC3832a f45596g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final java.lang.Class<?> f45597h;

        public a(com.apple.android.music.navigation.deeplink.y r2, int r3, com.apple.android.music.common.EnumC3570z r4, java.lang.String r5, java.util.Set<? extends com.apple.android.music.navigation.deeplink.EnumC3834c> r6, N9.a r7, com.apple.android.music.navigation.deeplink.EnumC3832a r8, java.lang.Class<?> r9) {
                r1 = this;
                java.lang.String r0 = "type"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "gates"
                kotlin.jvm.internal.l.g(r6, r0)
                r1.<init>()
                r1.f45590a = r2
                r1.f45591b = r3
                r1.f45592c = r4
                r1.f45593d = r5
                r1.f45594e = r6
                r1.f45595f = r7
                r1.f45596g = r8
                r1.f45597h = r9
                return
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof com.apple.android.music.navigation.deeplink.I.a
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.android.music.navigation.deeplink.I$a r5 = (com.apple.android.music.navigation.deeplink.I.a) r5
                com.apple.android.music.navigation.deeplink.y r1 = r5.f45590a
                com.apple.android.music.navigation.deeplink.y r3 = r4.f45590a
                if (r3 == r1) goto L13
                return r2
            L13:
                int r1 = r4.f45591b
                int r3 = r5.f45591b
                if (r1 == r3) goto L1a
                return r2
            L1a:
                com.apple.android.music.common.z r1 = r4.f45592c
                com.apple.android.music.common.z r3 = r5.f45592c
                if (r1 == r3) goto L21
                return r2
            L21:
                java.lang.String r1 = r4.f45593d
                java.lang.String r3 = r5.f45593d
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L2c
                return r2
            L2c:
                java.util.Set<com.apple.android.music.navigation.deeplink.c> r1 = r4.f45594e
                java.util.Set<com.apple.android.music.navigation.deeplink.c> r3 = r5.f45594e
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L37
                return r2
            L37:
                N9.a r1 = r4.f45595f
                N9.a r3 = r5.f45595f
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L42
                return r2
            L42:
                com.apple.android.music.navigation.deeplink.a r1 = r4.f45596g
                com.apple.android.music.navigation.deeplink.a r3 = r5.f45596g
                if (r1 == r3) goto L49
                return r2
            L49:
                java.lang.Class<?> r4 = r4.f45597h
                java.lang.Class<?> r5 = r5.f45597h
                boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
                if (r4 != 0) goto L54
                return r2
            L54:
                return r0
        }

        public final int hashCode() {
                r4 = this;
                com.apple.android.music.navigation.deeplink.y r0 = r4.f45590a
                int r0 = r0.hashCode()
                r1 = 31
                int r0 = r0 * r1
                int r2 = r4.f45591b
                int r0 = I.W.a(r2, r0, r1)
                r2 = 0
                com.apple.android.music.common.z r3 = r4.f45592c
                if (r3 != 0) goto L16
                r3 = r2
                goto L1a
            L16:
                int r3 = r3.hashCode()
            L1a:
                int r0 = r0 + r3
                int r0 = r0 * r1
                java.lang.String r3 = r4.f45593d
                if (r3 != 0) goto L22
                r3 = r2
                goto L26
            L22:
                int r3 = r3.hashCode()
            L26:
                int r0 = r0 + r3
                int r0 = r0 * r1
                java.util.Set<com.apple.android.music.navigation.deeplink.c> r3 = r4.f45594e
                int r3 = r3.hashCode()
                int r3 = r3 + r0
                int r3 = r3 * r1
                N9.a r0 = r4.f45595f
                if (r0 != 0) goto L36
                r0 = r2
                goto L3a
            L36:
                int r0 = r0.hashCode()
            L3a:
                int r3 = r3 + r0
                int r3 = r3 * r1
                com.apple.android.music.navigation.deeplink.a r0 = r4.f45596g
                if (r0 != 0) goto L42
                r0 = r2
                goto L46
            L42:
                int r0 = r0.hashCode()
            L46:
                int r3 = r3 + r0
                int r3 = r3 * r1
                java.lang.Class<?> r4 = r4.f45597h
                if (r4 != 0) goto L4d
                goto L51
            L4d:
                int r2 = r4.hashCode()
            L51:
                int r3 = r3 + r2
                return r3
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "RouteMatch(type="
                r0.<init>(r1)
                com.apple.android.music.navigation.deeplink.y r1 = r2.f45590a
                r0.append(r1)
                java.lang.String r1 = ", navId="
                r0.append(r1)
                int r1 = r2.f45591b
                r0.append(r1)
                java.lang.String r1 = ", bottomTab="
                r0.append(r1)
                com.apple.android.music.common.z r1 = r2.f45592c
                r0.append(r1)
                java.lang.String r1 = ", urlKey="
                r0.append(r1)
                java.lang.String r1 = r2.f45593d
                r0.append(r1)
                java.lang.String r1 = ", gates="
                r0.append(r1)
                java.util.Set<com.apple.android.music.navigation.deeplink.c> r1 = r2.f45594e
                r0.append(r1)
                java.lang.String r1 = ", handlerOverride="
                r0.append(r1)
                N9.a r1 = r2.f45595f
                r0.append(r1)
                java.lang.String r1 = ", commerceAction="
                r0.append(r1)
                com.apple.android.music.navigation.deeplink.a r1 = r2.f45596g
                r0.append(r1)
                java.lang.String r1 = ", activityClass="
                r0.append(r1)
                java.lang.Class<?> r2 = r2.f45597h
                r0.append(r2)
                java.lang.String r2 = ")"
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    static {
            com.apple.android.music.navigation.deeplink.I r0 = new com.apple.android.music.navigation.deeplink.I
            r0.<init>()
            com.apple.android.music.navigation.deeplink.I.f45586a = r0
            kotlin.jvm.internal.H r0 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.navigation.deeplink.I> r1 = com.apple.android.music.navigation.deeplink.I.class
            vi.d r0 = r0.b(r1)
            r0.i()
            java.util.List<com.apple.android.music.navigation.deeplink.j> r0 = com.apple.android.music.navigation.deeplink.x.f45640c
            com.apple.android.music.navigation.deeplink.I.f45587b = r0
            java.lang.String r0 = "applemusic.com"
            java.lang.String r1 = "itun.es"
            java.lang.String[] r0 = new java.lang.String[]{r0, r1}
            java.util.Set r0 = p042bi.n.q0(r0)
            com.apple.android.music.navigation.deeplink.I.f45588c = r0
            java.lang.String r0 = "apple.com"
            java.lang.String r1 = "icloud.com"
            java.lang.String[] r0 = new java.lang.String[]{r0, r1}
            java.util.Set r0 = p042bi.n.q0(r0)
            com.apple.android.music.navigation.deeplink.I.f45589d = r0
            return
    }

    public I() {
            r0 = this;
            r0.<init>()
            return
    }

    public static boolean a(android.net.Uri r6) {
            java.lang.String r0 = "uri"
            kotlin.jvm.internal.l.g(r6, r0)
            java.util.List r6 = r6.getPathSegments()
            kotlin.jvm.internal.l.d(r6)
            java.lang.Object r0 = p042bi.v.d0(r6)
            java.lang.String r1 = "deeplink"
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            r2 = 1
            if (r0 != 0) goto L53
            int r0 = r6.size()
            r3 = 2
            r4 = 0
            if (r0 < r3) goto L52
            java.lang.Object r0 = r6.get(r4)
            java.lang.String r5 = "get(...)"
            kotlin.jvm.internal.l.f(r0, r5)
            java.lang.String r0 = (java.lang.String) r0
            int r5 = r0.length()
            if (r5 != r3) goto L52
            r3 = r4
        L33:
            int r5 = r0.length()
            if (r3 >= r5) goto L47
            char r5 = r0.charAt(r3)
            boolean r5 = java.lang.Character.isLetter(r5)
            if (r5 != 0) goto L44
            goto L52
        L44:
            int r3 = r3 + 1
            goto L33
        L47:
            java.lang.Object r6 = r6.get(r2)
            boolean r6 = kotlin.jvm.internal.l.c(r6, r1)
            if (r6 == 0) goto L52
            goto L53
        L52:
            return r4
        L53:
            return r2
    }

    public static kotlin.Pair b(android.net.Uri r17) {
            java.lang.String r0 = "app"
            r1 = r17
            java.lang.String r0 = r1.getQueryParameter(r0)
            r2 = 1
            r3 = 0
            if (r0 == 0) goto L16
            java.lang.String r4 = "itunes"
            boolean r0 = r0.equalsIgnoreCase(r4)
            if (r0 != r2) goto L16
            goto L1a8
        L16:
            java.lang.String r0 = d(r1)
            if (r0 != 0) goto L1e
            goto L1a8
        L1e:
            java.lang.String r1 = r1.getHost()
            int r4 = r0.length()
            if (r4 != 0) goto L90
            if (r1 == 0) goto L90
            java.util.Set<java.lang.String> r4 = com.apple.android.music.navigation.deeplink.I.f45588c
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            boolean r5 = r4 instanceof java.util.Collection
            if (r5 == 0) goto L3c
            r5 = r4
            java.util.Collection r5 = (java.util.Collection) r5
            boolean r5 = r5.isEmpty()
            if (r5 == 0) goto L3c
            goto L53
        L3c:
            java.util.Iterator r4 = r4.iterator()
        L40:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L53
            java.lang.Object r5 = r4.next()
            java.lang.String r5 = (java.lang.String) r5
            boolean r5 = Gj.w.y(r5, r1, r2)
            if (r5 == 0) goto L40
            goto L90
        L53:
            java.util.Set<java.lang.String> r4 = com.apple.android.music.navigation.deeplink.I.f45589d
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            boolean r5 = r4 instanceof java.util.Collection
            if (r5 == 0) goto L66
            r5 = r4
            java.util.Collection r5 = (java.util.Collection) r5
            boolean r5 = r5.isEmpty()
            if (r5 == 0) goto L66
            goto L1a8
        L66:
            java.util.Iterator r4 = r4.iterator()
        L6a:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L1a8
            java.lang.Object r5 = r4.next()
            java.lang.String r5 = (java.lang.String) r5
            boolean r6 = r1.equalsIgnoreCase(r5)
            if (r6 != 0) goto L90
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "."
            r6.<init>(r7)
            r6.append(r5)
            java.lang.String r5 = r6.toString()
            boolean r5 = Gj.w.x(r1, r5, r2)
            if (r5 == 0) goto L6a
        L90:
            java.util.List<com.apple.android.music.navigation.deeplink.j> r4 = com.apple.android.music.navigation.deeplink.I.f45587b
            java.util.Iterator r4 = r4.iterator()
            r5 = r3
        L97:
            boolean r6 = r4.hasNext()
            if (r6 == 0) goto L19e
            java.lang.Object r6 = r4.next()
            com.apple.android.music.navigation.deeplink.j r6 = (com.apple.android.music.navigation.deeplink.j) r6
            java.lang.String[] r7 = r6.f45626a
            int r8 = r7.length
            r9 = 0
            r10 = r9
        La8:
            if (r10 >= r8) goto L16c
            r11 = r7[r10]
            java.lang.String r12 = "/"
            java.lang.String[] r13 = new java.lang.String[]{r12}
            r14 = 6
            java.util.List r11 = Gj.A.a0(r11, r13, r14)
            java.lang.Iterable r11 = (java.lang.Iterable) r11
            java.util.ArrayList r13 = new java.util.ArrayList
            r13.<init>()
            java.util.Iterator r11 = r11.iterator()
        Lc2:
            boolean r15 = r11.hasNext()
            if (r15 == 0) goto Lda
            java.lang.Object r15 = r11.next()
            r16 = r15
            java.lang.String r16 = (java.lang.String) r16
            int r16 = r16.length()
            if (r16 <= 0) goto Lc2
            r13.add(r15)
            goto Lc2
        Lda:
            java.lang.String[] r11 = new java.lang.String[]{r12}
            java.util.List r11 = Gj.A.a0(r0, r11, r14)
            java.lang.Iterable r11 = (java.lang.Iterable) r11
            java.util.ArrayList r12 = new java.util.ArrayList
            r12.<init>()
            java.util.Iterator r11 = r11.iterator()
        Led:
            boolean r14 = r11.hasNext()
            if (r14 == 0) goto L104
            java.lang.Object r14 = r11.next()
            r15 = r14
            java.lang.String r15 = (java.lang.String) r15
            int r15 = r15.length()
            if (r15 <= 0) goto Led
            r12.add(r14)
            goto Led
        L104:
            int r11 = r13.size()
            int r14 = r12.size()
            if (r11 == r14) goto L110
        L10e:
            r11 = r3
            goto L160
        L110:
            java.util.LinkedHashMap r11 = new java.util.LinkedHashMap
            r11.<init>()
            java.util.ArrayList r12 = p042bi.v.U0(r13, r12)
            java.util.Iterator r12 = r12.iterator()
        L11d:
            boolean r13 = r12.hasNext()
            if (r13 == 0) goto L160
            java.lang.Object r13 = r12.next()
            kotlin.Pair r13 = (kotlin.Pair) r13
            java.lang.Object r14 = r13.component1()
            java.lang.String r14 = (java.lang.String) r14
            java.lang.Object r13 = r13.component2()
            java.lang.String r13 = (java.lang.String) r13
            java.lang.String r15 = "{"
            boolean r15 = Gj.w.E(r14, r15, r9)
            if (r15 == 0) goto L159
            java.lang.String r15 = "}"
            boolean r15 = Gj.w.x(r14, r15, r9)
            if (r15 == 0) goto L159
            java.lang.String r14 = Gj.B.m0(r2, r14)
            int r15 = r14.length()
            int r15 = r15 - r2
            if (r15 >= 0) goto L151
            r15 = r9
        L151:
            java.lang.String r14 = Gj.B.q0(r15, r14)
            r11.put(r14, r13)
            goto L11d
        L159:
            boolean r13 = r14.equalsIgnoreCase(r13)
            if (r13 != 0) goto L11d
            goto L10e
        L160:
            if (r11 == 0) goto L168
            kotlin.Pair r0 = new kotlin.Pair
            r0.<init>(r6, r11)
            return r0
        L168:
            int r10 = r10 + 1
            goto La8
        L16c:
            if (r5 != 0) goto L97
            if (r1 == 0) goto L97
            java.util.Set<java.lang.String> r7 = r6.f45633h
            if (r7 == 0) goto L97
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            boolean r8 = r7 instanceof java.util.Collection
            if (r8 == 0) goto L185
            r8 = r7
            java.util.Collection r8 = (java.util.Collection) r8
            boolean r8 = r8.isEmpty()
            if (r8 == 0) goto L185
            goto L97
        L185:
            java.util.Iterator r7 = r7.iterator()
        L189:
            boolean r8 = r7.hasNext()
            if (r8 == 0) goto L97
            java.lang.Object r8 = r7.next()
            java.lang.String r8 = (java.lang.String) r8
            boolean r8 = Gj.w.y(r8, r1, r2)
            if (r8 == 0) goto L189
            r5 = r6
            goto L97
        L19e:
            if (r5 == 0) goto L1a8
            bi.y r0 = p042bi.y.f36259a
            kotlin.Pair r1 = new kotlin.Pair
            r1.<init>(r5, r0)
            return r1
        L1a8:
            return r3
    }

    public static void c(android.net.Uri r6, android.os.Bundle r7) {
            java.lang.String r0 = "uri"
            kotlin.jvm.internal.l.g(r6, r0)
            kotlin.Pair r0 = b(r6)
            if (r0 != 0) goto Lf
            r6.toString()
            return
        Lf:
            java.lang.Object r1 = r0.component1()
            com.apple.android.music.navigation.deeplink.j r1 = (com.apple.android.music.navigation.deeplink.j) r1
            java.lang.Object r0 = r0.component2()
            java.util.Map r0 = (java.util.Map) r0
            oi.p<android.net.Uri, android.os.Bundle, kotlin.Unit> r2 = r1.l
            if (r2 == 0) goto L23
            r2.invoke(r6, r7)
            return
        L23:
            java.lang.String r2 = "content_uri"
            java.lang.String r3 = r6.toString()
            r7.putString(r2, r3)
            java.lang.String r2 = r1.f45630e
            if (r2 == 0) goto L37
            java.lang.String r3 = r6.toString()
            r7.putString(r2, r3)
        L37:
            java.lang.String r2 = "autoplay"
            java.lang.String r2 = r6.getQueryParameter(r2)
            java.lang.String r3 = "true"
            r4 = 1
            boolean r2 = Gj.w.y(r2, r3, r4)
            if (r2 != 0) goto L52
            java.lang.String r2 = "playnow"
            java.lang.String r2 = r6.getQueryParameter(r2)
            boolean r2 = Gj.w.y(r2, r3, r4)
            if (r2 == 0) goto L57
        L52:
            java.lang.String r2 = "intent_key_automatic_play"
            r7.putBoolean(r2, r4)
        L57:
            java.lang.String r2 = "id"
            java.lang.Object r3 = r0.get(r2)
            java.lang.String r3 = (java.lang.String) r3
            r4 = 0
            if (r3 != 0) goto Lb9
            java.lang.String r3 = "i"
            java.lang.String r3 = r6.getQueryParameter(r3)
            if (r3 != 0) goto Lb9
            java.lang.String r3 = r6.getQueryParameter(r2)
            if (r3 != 0) goto Lb9
            java.lang.String r3 = "fcId"
            java.lang.String r3 = r6.getQueryParameter(r3)
            if (r3 != 0) goto Lb9
            java.lang.String[] r3 = r1.f45626a
            java.lang.String r5 = "/song/{id}"
            boolean r5 = p042bi.n.N(r3, r5)
            if (r5 != 0) goto Lb5
            java.lang.String r5 = "/apple-curator/{id}"
            boolean r5 = p042bi.n.N(r3, r5)
            if (r5 != 0) goto Lb5
            java.lang.String r5 = "/concerts/artist/{id}"
            boolean r5 = p042bi.n.N(r3, r5)
            if (r5 == 0) goto L93
            goto Lb5
        L93:
            java.lang.String r5 = "/concerts/{id}"
            boolean r5 = p042bi.n.N(r3, r5)
            if (r5 != 0) goto La6
            java.lang.String r5 = "/concerts"
            boolean r3 = p042bi.n.N(r3, r5)
            if (r3 == 0) goto La4
            goto La6
        La4:
            r3 = r4
            goto Lb9
        La6:
            java.lang.String r3 = r6.getLastPathSegment()
            if (r3 == 0) goto La4
            java.lang.String r5 = "concerts"
            boolean r5 = r3.equals(r5)
            if (r5 != 0) goto La4
            goto Lb9
        Lb5:
            java.lang.String r3 = r6.getLastPathSegment()
        Lb9:
            if (r3 == 0) goto Ldf
            r4 = 0
            boolean r2 = Gj.w.E(r3, r2, r4)
            if (r2 == 0) goto Lde
            int r2 = r3.length()
            r4 = 2
            if (r2 <= r4) goto Lde
            char r2 = r3.charAt(r4)
            boolean r2 = java.lang.Character.isDigit(r2)
            if (r2 == 0) goto Lde
            java.lang.String r2 = r3.substring(r4)
            java.lang.String r3 = "substring(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            r4 = r2
            goto Ldf
        Lde:
            r4 = r3
        Ldf:
            if (r4 == 0) goto Le6
            java.lang.String r2 = "item_id"
            r7.putString(r2, r4)
        Le6:
            oi.r<android.net.Uri, java.util.Map<java.lang.String, java.lang.String>, java.lang.String, android.os.Bundle, kotlin.Unit> r1 = r1.f45636k
            r1.invoke(r6, r0, r4, r7)
            return
    }

    public static java.lang.String d(android.net.Uri r11) {
            r0 = 0
            r1 = 1
            java.lang.String r2 = "uri"
            kotlin.jvm.internal.l.g(r11, r2)
            java.lang.String r2 = r11.getPath()
            if (r2 == 0) goto L8f
            char[] r3 = new char[r1]
            r4 = 47
            r3[r0] = r4
            java.lang.String r2 = Gj.A.l0(r2, r3)
            if (r2 != 0) goto L1b
            goto L8f
        L1b:
            boolean r3 = a(r11)
            java.lang.String r4 = "/"
            if (r3 == 0) goto L3c
            java.lang.String r3 = "p"
            java.lang.String r11 = r11.getQueryParameter(r3)
            if (r11 == 0) goto L3c
            r3 = 63
            java.lang.String r11 = Gj.A.h0(r11, r3)
            java.lang.String r11 = Gj.A.V(r11, r4)
            java.lang.String r11 = r4.concat(r11)
            if (r11 == 0) goto L3c
            r2 = r11
        L3c:
            java.lang.String r11 = Gj.A.V(r2, r4)
            java.lang.String[] r3 = new java.lang.String[]{r4}
            r5 = 6
            java.util.List r11 = Gj.A.a0(r11, r3, r5)
            int r3 = r11.size()
            r5 = 2
            if (r3 < r5) goto L8e
            java.lang.Object r3 = r11.get(r0)
            java.lang.String r3 = (java.lang.String) r3
            int r3 = r3.length()
            if (r3 != r5) goto L8e
            java.lang.Object r3 = r11.get(r0)
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3
        L62:
            int r5 = r3.length()
            if (r0 >= r5) goto L75
            char r5 = r3.charAt(r0)
            boolean r5 = java.lang.Character.isLetter(r5)
            if (r5 != 0) goto L73
            goto L8e
        L73:
            int r0 = r0 + r1
            goto L62
        L75:
            java.lang.Iterable r11 = (java.lang.Iterable) r11
            java.util.List r11 = p042bi.v.V(r11, r1)
            r5 = r11
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            r8 = 0
            r9 = 0
            java.lang.String r6 = "/"
            r7 = 0
            r10 = 62
            java.lang.String r11 = p042bi.v.j0(r5, r6, r7, r8, r9, r10)
            java.lang.String r11 = A.b.e(r4, r11)
            return r11
        L8e:
            return r2
        L8f:
            r11 = 0
            return r11
    }
}
