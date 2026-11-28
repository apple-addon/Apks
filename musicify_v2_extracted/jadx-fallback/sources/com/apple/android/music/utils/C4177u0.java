package com.apple.android.music.utils;

/* JADX INFO: renamed from: com.apple.android.music.utils.u0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C4177u0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.content.pm.PackageManager f51440a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.LinkedHashMap f51441b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f51442c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.LinkedHashMap f51443d;

    /* JADX INFO: renamed from: com.apple.android.music.utils.u0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f51444a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.lang.String f51445b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f51446c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final java.lang.String f51447d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final java.util.Set<java.lang.String> f51448e;

        public a(java.lang.String r1, java.lang.String r2, int r3, java.lang.String r4, java.util.Set<java.lang.String> r5) {
                r0 = this;
                r0.<init>()
                r0.f51444a = r1
                r0.f51445b = r2
                r0.f51446c = r3
                r0.f51447d = r4
                r0.f51448e = r5
                return
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof com.apple.android.music.utils.C4177u0.a
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.android.music.utils.u0$a r5 = (com.apple.android.music.utils.C4177u0.a) r5
                java.lang.String r1 = r5.f51444a
                java.lang.String r3 = r4.f51444a
                boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
                if (r1 != 0) goto L17
                return r2
            L17:
                java.lang.String r1 = r4.f51445b
                java.lang.String r3 = r5.f51445b
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L22
                return r2
            L22:
                int r1 = r4.f51446c
                int r3 = r5.f51446c
                if (r1 == r3) goto L29
                return r2
            L29:
                java.lang.String r1 = r4.f51447d
                java.lang.String r3 = r5.f51447d
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L34
                return r2
            L34:
                java.util.Set<java.lang.String> r4 = r4.f51448e
                java.util.Set<java.lang.String> r5 = r5.f51448e
                boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
                if (r4 != 0) goto L3f
                return r2
            L3f:
                return r0
        }

        public final int hashCode() {
                r3 = this;
                java.lang.String r0 = r3.f51444a
                int r0 = r0.hashCode()
                r1 = 31
                int r0 = r0 * r1
                java.lang.String r2 = r3.f51445b
                int r0 = J3.C.a(r0, r1, r2)
                int r2 = r3.f51446c
                int r0 = I.W.a(r2, r0, r1)
                java.lang.String r2 = r3.f51447d
                if (r2 != 0) goto L1b
                r2 = 0
                goto L1f
            L1b:
                int r2 = r2.hashCode()
            L1f:
                int r0 = r0 + r2
                int r0 = r0 * r1
                java.util.Set<java.lang.String> r3 = r3.f51448e
                int r3 = r3.hashCode()
                int r3 = r3 + r0
                return r3
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "CallerPackageInfo(name="
                r0.<init>(r1)
                java.lang.String r1 = r2.f51444a
                r0.append(r1)
                java.lang.String r1 = ", packageName="
                r0.append(r1)
                java.lang.String r1 = r2.f51445b
                r0.append(r1)
                java.lang.String r1 = ", uid="
                r0.append(r1)
                int r1 = r2.f51446c
                r0.append(r1)
                java.lang.String r1 = ", signature="
                r0.append(r1)
                java.lang.String r1 = r2.f51447d
                r0.append(r1)
                java.lang.String r1 = ", permissions="
                r0.append(r1)
                java.util.Set<java.lang.String> r2 = r2.f51448e
                r0.append(r2)
                java.lang.String r2 = ")"
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.utils.u0$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f51449a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.lang.String f51450b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.util.Set<com.apple.android.music.utils.C4177u0.c> f51451c;

        public b(java.lang.String r1, java.lang.String r2, java.util.Set<com.apple.android.music.utils.C4177u0.c> r3) {
                r0 = this;
                r0.<init>()
                r0.f51449a = r1
                r0.f51450b = r2
                r0.f51451c = r3
                return
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof com.apple.android.music.utils.C4177u0.b
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.android.music.utils.u0$b r5 = (com.apple.android.music.utils.C4177u0.b) r5
                java.lang.String r1 = r5.f51449a
                java.lang.String r3 = r4.f51449a
                boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
                if (r1 != 0) goto L17
                return r2
            L17:
                java.lang.String r1 = r4.f51450b
                java.lang.String r3 = r5.f51450b
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L22
                return r2
            L22:
                java.util.Set<com.apple.android.music.utils.u0$c> r4 = r4.f51451c
                java.util.Set<com.apple.android.music.utils.u0$c> r5 = r5.f51451c
                boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
                if (r4 != 0) goto L2d
                return r2
            L2d:
                return r0
        }

        public final int hashCode() {
                r3 = this;
                java.lang.String r0 = r3.f51449a
                int r0 = r0.hashCode()
                r1 = 31
                int r0 = r0 * r1
                java.lang.String r2 = r3.f51450b
                int r0 = J3.C.a(r0, r1, r2)
                java.util.Set<com.apple.android.music.utils.u0$c> r3 = r3.f51451c
                int r3 = r3.hashCode()
                int r3 = r3 + r0
                return r3
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "KnownCallerInfo(name="
                r0.<init>(r1)
                java.lang.String r1 = r2.f51449a
                r0.append(r1)
                java.lang.String r1 = ", packageName="
                r0.append(r1)
                java.lang.String r1 = r2.f51450b
                r0.append(r1)
                java.lang.String r1 = ", signatures="
                r0.append(r1)
                java.util.Set<com.apple.android.music.utils.u0$c> r2 = r2.f51451c
                r0.append(r2)
                java.lang.String r2 = ")"
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.utils.u0$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f51452a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f51453b;

        public c(java.lang.String r2, boolean r3) {
                r1 = this;
                java.lang.String r0 = "signature"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.f51452a = r2
                r1.f51453b = r3
                return
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof com.apple.android.music.utils.C4177u0.c
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.android.music.utils.u0$c r5 = (com.apple.android.music.utils.C4177u0.c) r5
                java.lang.String r1 = r5.f51452a
                java.lang.String r3 = r4.f51452a
                boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
                if (r1 != 0) goto L17
                return r2
            L17:
                boolean r4 = r4.f51453b
                boolean r5 = r5.f51453b
                if (r4 == r5) goto L1e
                return r2
            L1e:
                return r0
        }

        public final int hashCode() {
                r1 = this;
                java.lang.String r0 = r1.f51452a
                int r0 = r0.hashCode()
                int r0 = r0 * 31
                boolean r1 = r1.f51453b
                int r1 = java.lang.Boolean.hashCode(r1)
                int r1 = r1 + r0
                return r1
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "KnownSignature(signature="
                r0.<init>(r1)
                java.lang.String r1 = r2.f51452a
                r0.append(r1)
                java.lang.String r1 = ", release="
                r0.append(r1)
                boolean r2 = r2.f51453b
                r0.append(r2)
                java.lang.String r2 = ")"
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    public C4177u0(com.apple.android.music.player.MediaPlaybackService r5) {
            r4 = this;
            r4.<init>()
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            r4.f51443d = r0
            android.content.res.Resources r0 = r5.getResources()
            r1 = 2132279297(0x7f180001, float:2.0204268E38)
            android.content.res.XmlResourceParser r0 = r0.getXml(r1)
            java.lang.String r1 = "getXml(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            android.content.Context r5 = r5.getApplicationContext()
            android.content.pm.PackageManager r5 = r5.getPackageManager()
            r4.f51440a = r5
            java.util.LinkedHashMap r5 = new java.util.LinkedHashMap
            r5.<init>()
            int r1 = r0.next()     // Catch: java.lang.Throwable -> L72
        L2d:
            r2 = 1
            if (r1 == r2) goto L72
            r2 = 2
            if (r1 != r2) goto L6d
            java.lang.String r1 = r0.getName()     // Catch: java.lang.Throwable -> L72
            java.lang.String r2 = "signing_certificate"
            boolean r2 = kotlin.jvm.internal.l.c(r1, r2)     // Catch: java.lang.Throwable -> L72
            if (r2 == 0) goto L44
            com.apple.android.music.utils.u0$b r1 = e(r0)     // Catch: java.lang.Throwable -> L72
            goto L52
        L44:
            java.lang.String r2 = "signature"
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)     // Catch: java.lang.Throwable -> L72
            if (r1 == 0) goto L51
            com.apple.android.music.utils.u0$b r1 = f(r0)     // Catch: java.lang.Throwable -> L72
            goto L52
        L51:
            r1 = 0
        L52:
            if (r1 == 0) goto L6d
            java.lang.String r2 = r1.f51450b     // Catch: java.lang.Throwable -> L72
            java.lang.Object r3 = r5.get(r2)     // Catch: java.lang.Throwable -> L72
            com.apple.android.music.utils.u0$b r3 = (com.apple.android.music.utils.C4177u0.b) r3     // Catch: java.lang.Throwable -> L72
            if (r3 == 0) goto L6a
            java.util.Set<com.apple.android.music.utils.u0$c> r2 = r3.f51451c     // Catch: java.lang.Throwable -> L72
            java.util.Collection r2 = (java.util.Collection) r2     // Catch: java.lang.Throwable -> L72
            java.util.Set<com.apple.android.music.utils.u0$c> r1 = r1.f51451c     // Catch: java.lang.Throwable -> L72
            java.lang.Iterable r1 = (java.lang.Iterable) r1     // Catch: java.lang.Throwable -> L72
            p042bi.s.D(r1, r2)     // Catch: java.lang.Throwable -> L72
            goto L6d
        L6a:
            r5.put(r2, r1)     // Catch: java.lang.Throwable -> L72
        L6d:
            int r1 = r0.next()     // Catch: java.lang.Throwable -> L72
            goto L2d
        L72:
            r4.f51441b = r5
            android.content.pm.PackageManager r5 = r4.f51440a
            r0 = 64
            java.lang.String r1 = "android"
            android.content.pm.PackageInfo r5 = r5.getPackageInfo(r1, r0)
            if (r5 == 0) goto L89
            java.lang.String r5 = b(r5)
            if (r5 == 0) goto L89
            r4.f51442c = r5
            return
        L89:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "Platform signature not found"
            r4.<init>(r5)
            throw r4
    }

    public static java.lang.String b(android.content.pm.PackageInfo r2) {
            android.content.pm.Signature[] r2 = r2.signatures
            if (r2 == 0) goto L1b
            int r0 = r2.length
            r1 = 1
            if (r0 == r1) goto L9
            goto L1b
        L9:
            kotlin.jvm.internal.l.d(r2)
            r0 = 0
            r2 = r2[r0]
            byte[] r2 = r2.toByteArray()
            kotlin.jvm.internal.l.d(r2)
            java.lang.String r2 = c(r2)
            return r2
        L1b:
            r2 = 0
            return r2
    }

    public static java.lang.String c(byte[] r3) {
            java.lang.String r0 = "SHA256"
            java.security.MessageDigest r0 = java.security.MessageDigest.getInstance(r0)     // Catch: java.security.NoSuchAlgorithmException -> L21
            r0.update(r3)
            byte[] r3 = r0.digest()
            java.lang.String r0 = "digest(...)"
            kotlin.jvm.internal.l.f(r3, r0)
            K.p r0 = new K.p
            r1 = 2
            r0.<init>(r1)
            r1 = 30
            java.lang.String r2 = ":"
            java.lang.String r3 = p042bi.n.a0(r3, r2, r0, r1)
            return r3
        L21:
            r3 = move-exception
            r3.toString()
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.String r1 = "Could not find SHA256 hash algorithm"
            r0.<init>(r1, r3)
            throw r0
    }

    public static com.apple.android.music.utils.C4177u0.b e(android.content.res.XmlResourceParser r6) {
            r0 = 0
            java.lang.String r1 = "name"
            java.lang.String r1 = r6.getAttributeValue(r0, r1)
            java.lang.String r2 = "package"
            java.lang.String r2 = r6.getAttributeValue(r0, r2)
            java.lang.String r3 = "release"
            r4 = 0
            boolean r0 = r6.getAttributeBooleanValue(r0, r3, r4)
            java.lang.String r6 = r6.nextText()
            java.lang.String r3 = "nextText(...)"
            kotlin.jvm.internal.l.f(r6, r3)
            Gj.n r3 = com.apple.android.music.utils.C4179v0.f51457a
            java.lang.String r5 = ""
            java.lang.String r6 = r3.f(r6, r5)
            byte[] r6 = android.util.Base64.decode(r6, r4)
            java.lang.String r3 = "decode(...)"
            kotlin.jvm.internal.l.f(r6, r3)
            java.lang.String r6 = c(r6)
            com.apple.android.music.utils.u0$c r3 = new com.apple.android.music.utils.u0$c
            r3.<init>(r6, r0)
            com.apple.android.music.utils.u0$b r6 = new com.apple.android.music.utils.u0$b
            kotlin.jvm.internal.l.d(r1)
            kotlin.jvm.internal.l.d(r2)
            com.apple.android.music.utils.u0$c[] r0 = new com.apple.android.music.utils.C4177u0.c[]{r3}
            java.util.Set r0 = p042bi.L.t(r0)
            r6.<init>(r1, r2, r0)
            return r6
    }

    public static com.apple.android.music.utils.C4177u0.b f(android.content.res.XmlResourceParser r8) {
            r0 = 0
            java.lang.String r1 = "name"
            java.lang.String r1 = r8.getAttributeValue(r0, r1)
            java.lang.String r2 = "package"
            java.lang.String r2 = r8.getAttributeValue(r0, r2)
            java.util.LinkedHashSet r3 = new java.util.LinkedHashSet
            r3.<init>()
            int r4 = r8.next()
        L16:
            r5 = 3
            if (r4 == r5) goto L49
            java.lang.String r4 = "release"
            r5 = 0
            boolean r4 = r8.getAttributeBooleanValue(r0, r4, r5)
            java.lang.String r5 = r8.nextText()
            java.lang.String r6 = "nextText(...)"
            kotlin.jvm.internal.l.f(r5, r6)
            Gj.n r6 = com.apple.android.music.utils.C4179v0.f51457a
            java.lang.String r7 = ""
            java.lang.String r5 = r6.f(r5, r7)
            java.util.Locale r6 = java.util.Locale.ROOT
            java.lang.String r5 = r5.toLowerCase(r6)
            java.lang.String r6 = "toLowerCase(...)"
            kotlin.jvm.internal.l.f(r5, r6)
            com.apple.android.music.utils.u0$c r6 = new com.apple.android.music.utils.u0$c
            r6.<init>(r5, r4)
            r3.add(r6)
            int r4 = r8.next()
            goto L16
        L49:
            com.apple.android.music.utils.u0$b r8 = new com.apple.android.music.utils.u0$b
            kotlin.jvm.internal.l.d(r1)
            kotlin.jvm.internal.l.d(r2)
            r8.<init>(r1, r2, r3)
            return r8
    }

    public final com.apple.android.music.utils.C4177u0.a a(java.lang.String r11) {
            r10 = this;
            r0 = 64
            android.content.pm.PackageManager r10 = r10.f51440a
            android.content.pm.PackageInfo r0 = r10.getPackageInfo(r11, r0)
            r1 = 0
            if (r0 != 0) goto Lc
            return r1
        Lc:
            android.content.pm.ApplicationInfo r2 = r0.applicationInfo
            if (r2 == 0) goto L15
            java.lang.CharSequence r10 = r2.loadLabel(r10)
            goto L16
        L15:
            r10 = r1
        L16:
            java.lang.String r3 = java.lang.String.valueOf(r10)
            android.content.pm.ApplicationInfo r10 = r0.applicationInfo
            if (r10 == 0) goto L24
            int r10 = r10.uid
            java.lang.Integer r1 = java.lang.Integer.valueOf(r10)
        L24:
            java.lang.String r6 = b(r0)
            java.lang.String[] r10 = r0.requestedPermissions
            int[] r0 = r0.requestedPermissionsFlags
            java.util.LinkedHashSet r2 = new java.util.LinkedHashSet
            r2.<init>()
            if (r10 == 0) goto L4c
            int r4 = r10.length
            r5 = 0
            r7 = r5
        L36:
            if (r5 >= r4) goto L4c
            r8 = r10[r5]
            int r9 = r7 + 1
            if (r0 == 0) goto L45
            r7 = r0[r7]
            r7 = r7 & 2
            if (r7 != 0) goto L45
            goto L48
        L45:
            r2.add(r8)
        L48:
            int r5 = r5 + 1
            r7 = r9
            goto L36
        L4c:
            r10 = r2
            com.apple.android.music.utils.u0$a r2 = new com.apple.android.music.utils.u0$a
            kotlin.jvm.internal.l.d(r1)
            int r5 = r1.intValue()
            java.util.Set r7 = p042bi.v.R0(r10)
            r4 = r11
            r2.<init>(r3, r4, r5, r6, r7)
            return r2
    }

    public final boolean d(int r2, java.lang.String r3) {
            r1 = this;
            com.apple.android.music.utils.u0$a r3 = r1.a(r3)
            if (r3 == 0) goto L1b
            int r0 = r3.f51446c
            if (r0 != r2) goto L13
            java.lang.String r1 = r1.f51442c
            java.lang.String r2 = r3.f51447d
            boolean r1 = kotlin.jvm.internal.l.c(r2, r1)
            return r1
        L13:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "Caller's package UID doesn't match caller's actual UID?"
            r1.<init>(r2)
            throw r1
        L1b:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "Caller wasn't found in the system?"
            r1.<init>(r2)
            throw r1
    }
}
