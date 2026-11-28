package com.apple.mediaservices.amskit.device;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u0000 \"2\u00020\u0001:\u0001\"B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016JI\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0002\u0010\u0010J\u0018\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\fH\u0002J\u0012\u0010\u0015\u001a\u00020\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010\fH\u0002J\u0010\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\fH\u0002J\u0010\u0010\u0019\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\tH\u0016J\u001c\u0010\u001a\u001a\u0004\u0018\u00010\t2\u0006\u0010\b\u001a\u00020\t2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0016J/\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\b\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bH\u0016¢\u0006\u0002\u0010\u001fJ9\u0010 \u001a\u00020\u001e2\u0006\u0010\b\u001a\u00020\t2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bH\u0016¢\u0006\u0002\u0010!¨\u0006#"}, d2 = {"Lcom/apple/mediaservices/amskit/device/AMSStableIdentifier;", "Landroid/content/ContentProvider;", "<init>", "()V", "onCreate", "", "query", "Landroid/database/Cursor;", "uri", "Landroid/net/Uri;", "projection", "", "", "selection", "selectionArgs", "sortOrder", "(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;", "isSignatureAuthorized", "context", "Landroid/content/Context;", "packageName", "createSuccessCursor", "identifier", "createErrorCursor", "errorMessage", "getType", "insert", "values", "Landroid/content/ContentValues;", "delete", "", "(Landroid/net/Uri;Ljava/lang/String;[Ljava/lang/String;)I", "update", "(Landroid/net/Uri;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I", "Companion", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AMSStableIdentifier extends android.content.ContentProvider {
    private static final java.lang.String BNI_DEBUG_CERT = "A9:44:4C:DA:E1:F4:2C:11:B7:68:EF:3F:A8:B1:C5:77:5F:23:E6:7F:DE:ED:66:DB:33:17:ED:E8:9E:1E:00:1B";
    private static final java.lang.String BNI_RELEASE_CERT = "77:1D:86:74:D3:D9:83:7C:9E:DF:11:B1:18:73:44:39:98:F1:91:05:AB:CE:CA:B4:25:ED:9B:8E:6F:EF:FF:9B";
    private static final java.lang.String COLUMN_ERROR = "error";
    public static final java.lang.String COLUMN_IDENTIFIER = "identifier";
    public static final com.apple.mediaservices.amskit.device.AMSStableIdentifier.Companion Companion = null;
    private static final java.lang.String DEBUG_CERT = "66:CF:4F:E8:43:BE:88:8B:C0:D3:2A:DD:46:3D:68:D9:A6:00:F1:1C:A9:8B:DA:65:F3:F3:2D:9B:F4:35:FC:9C";
    public static final java.lang.String KEY_STABLE_ID = "stable_identifier";
    private static final p020ai.k<java.util.Map<java.lang.String, java.util.List<java.lang.String>>> KNOWN_APPLE_APPS$delegate = null;
    public static final java.lang.String PREFS_NAME = "ams_stable_identifier_prefs";
    public static final java.lang.String TAG = "AMSStableIdentifier";

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0010\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ+\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00062\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\f¢\u0006\u0004\b\u000f\u0010\u0010R3\u0010\u0017\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\f0\u00118FX\u0086\u0084\u0002¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u0012\u0004\b\u0016\u0010\u0003\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001a\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001a\u0010\u0019R\u0014\u0010\u001b\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001b\u0010\u0019R\u0014\u0010\u001c\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001c\u0010\u0019R\u0014\u0010\u001d\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001d\u0010\u0019R\u0014\u0010\u001e\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001e\u0010\u0019R\u0014\u0010\u001f\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001f\u0010\u0019R\u0014\u0010 \u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b \u0010\u0019¨\u0006!"}, d2 = {"Lcom/apple/mediaservices/amskit/device/AMSStableIdentifier$Companion;", "", "<init>", "()V", "Landroid/content/pm/Signature;", "signature", "", "getSignatureHash", "(Landroid/content/pm/Signature;)Ljava/lang/String;", "Landroid/content/Context;", "context", "packageName", "", "expectedHashes", "", "verifyPackageSignature", "(Landroid/content/Context;Ljava/lang/String;Ljava/util/List;)Z", "", "KNOWN_APPLE_APPS$delegate", "Lai/k;", "getKNOWN_APPLE_APPS", "()Ljava/util/Map;", "getKNOWN_APPLE_APPS$annotations", "KNOWN_APPLE_APPS", "TAG", "Ljava/lang/String;", "PREFS_NAME", "KEY_STABLE_ID", "COLUMN_IDENTIFIER", "COLUMN_ERROR", "DEBUG_CERT", "BNI_DEBUG_CERT", "BNI_RELEASE_CERT", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public static /* synthetic */ void getKNOWN_APPLE_APPS$annotations() {
                return
        }

        private final java.lang.String getSignatureHash(android.content.pm.Signature r23) {
                r22 = this;
                Gj.e r0 = Gj.e.f5532d
                boolean r0 = r0.f5533a
                Gj.e$a r0 = Gj.e.a.f5536i
                int r2 = r0.f5537a
                Gj.e r8 = new Gj.e
                Gj.e$a r1 = new Gj.e$a
                r3 = 1
                java.lang.String r4 = ":"
                java.lang.String r5 = r0.f5540d
                java.lang.String r6 = r0.f5541e
                java.lang.String r7 = r0.f5542f
                r1.<init>(r2, r3, r4, r5, r6, r7)
                Gj.e$b r0 = Gj.e.b.f5545b
                r8.<init>(r3, r1, r0)
                java.lang.String r0 = "SHA-256"
                java.security.MessageDigest r0 = java.security.MessageDigest.getInstance(r0)
                byte[] r8 = r23.toByteArray()
                r0.update(r8)
                byte[] r0 = r0.digest()
                kotlin.jvm.internal.l.d(r0)
                int[] r8 = Gj.d.f5529a
                int r8 = r0.length
                int r9 = r0.length
                r10 = 0
                p042bi.AbstractC3139c.a.a(r10, r8, r9)
                if (r8 != 0) goto L3e
                java.lang.String r0 = ""
                return r0
            L3e:
                int[] r9 = Gj.d.f5530b
                boolean r11 = r1.f5543g
                r12 = 2
                java.lang.String r14 = "Failed requirement."
                if (r11 == 0) goto Le4
                boolean r1 = r1.f5544h
                if (r1 == 0) goto L9a
                int r1 = r5.length()
                if (r1 > r3) goto L94
                if (r1 != 0) goto L6c
                long r1 = (long) r8
                long r1 = r1 * r12
                int r1 = Gj.d.a(r1)
                char[] r1 = new char[r1]
                r2 = r10
            L5d:
                if (r10 >= r8) goto L66
                int r2 = Gj.d.c(r0, r10, r9, r1, r2)
                int r10 = r10 + 1
                goto L5d
            L66:
                java.lang.String r0 = new java.lang.String
                r0.<init>(r1)
                return r0
            L6c:
                r1 = 3
                long r6 = (long) r8
                long r6 = r6 * r1
                r1 = 1
                long r6 = r6 - r1
                int r1 = Gj.d.a(r6)
                char[] r1 = new char[r1]
                char r2 = r5.charAt(r10)
                int r4 = Gj.d.c(r0, r10, r9, r1, r10)
            L81:
                if (r3 >= r8) goto L8e
                int r5 = r4 + 1
                r1[r4] = r2
                int r4 = Gj.d.c(r0, r3, r9, r1, r5)
                int r3 = r3 + 1
                goto L81
            L8e:
                java.lang.String r0 = new java.lang.String
                r0.<init>(r1)
                return r0
            L94:
                java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
                r0.<init>(r14)
                throw r0
            L9a:
                int r1 = r5.length()
                int r2 = r6.length()
                int r4 = r7.length()
                if (r8 <= 0) goto Lde
                long r14 = (long) r2
                long r14 = r14 + r12
                long r11 = (long) r4
                long r14 = r14 + r11
                long r1 = (long) r1
                long r14 = r14 + r1
                long r11 = (long) r8
                long r11 = r11 * r14
                long r11 = r11 - r1
                int r1 = Gj.d.a(r11)
                char[] r1 = new char[r1]
                int r2 = Gj.d.f(r6, r1, r10)
                int r2 = Gj.d.c(r0, r10, r9, r1, r2)
                int r2 = Gj.d.f(r7, r1, r2)
            Lc3:
                if (r3 >= r8) goto Ld8
                int r2 = Gj.d.f(r5, r1, r2)
                int r2 = Gj.d.f(r6, r1, r2)
                int r2 = Gj.d.c(r0, r3, r9, r1, r2)
                int r2 = Gj.d.f(r7, r1, r2)
                int r3 = r3 + 1
                goto Lc3
            Ld8:
                java.lang.String r0 = new java.lang.String
                r0.<init>(r1)
                return r0
            Lde:
                java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
                r0.<init>(r14)
                throw r0
            Le4:
                int r1 = r4.length()
                int r11 = r5.length()
                int r15 = r6.length()
                int r10 = r7.length()
                if (r8 <= 0) goto L17b
                int r14 = r8 + (-1)
                r16 = r12
                int r12 = r14 / r2
                int r13 = r2 + (-1)
                int r13 = r13 / r3
                int r18 = r8 % r2
                if (r18 != 0) goto L105
                r18 = r2
            L105:
                int r18 = r18 + (-1)
                int r18 = r18 / 1
                int r13 = r13 * r12
                int r13 = r13 + r18
                int r14 = r14 - r12
                int r14 = r14 - r13
                r18 = r4
                long r3 = (long) r12
                long r12 = (long) r13
                r20 = r3
                long r3 = (long) r1
                long r12 = r12 * r3
                long r12 = r12 + r20
                long r3 = (long) r14
                r20 = r3
                long r3 = (long) r11
                long r3 = r3 * r20
                long r3 = r3 + r12
                long r11 = (long) r8
                long r13 = (long) r15
                long r13 = r13 + r16
                r15 = r3
                long r3 = (long) r10
                long r13 = r13 + r3
                long r13 = r13 * r11
                long r13 = r13 + r15
                int r1 = Gj.d.a(r13)
                char[] r3 = new char[r1]
                r4 = 0
                r10 = 0
                r11 = 0
                r12 = 0
            L132:
                if (r4 >= r8) goto L16b
                if (r11 != r2) goto L142
                int r11 = r10 + 1
                r12 = 10
                r3[r10] = r12
                r10 = r11
                r13 = r18
                r11 = 0
            L140:
                r12 = 0
                goto L14e
            L142:
                r13 = 1
                if (r12 != r13) goto L14c
                r13 = r18
                int r10 = Gj.d.f(r13, r3, r10)
                goto L140
            L14c:
                r13 = r18
            L14e:
                if (r12 == 0) goto L154
                int r10 = Gj.d.f(r5, r3, r10)
            L154:
                int r10 = Gj.d.f(r6, r3, r10)
                int r10 = Gj.d.c(r0, r4, r9, r3, r10)
                int r10 = Gj.d.f(r7, r3, r10)
                int r12 = r12 + 1
                r19 = 1
                int r11 = r11 + 1
                int r4 = r4 + 1
                r18 = r13
                goto L132
            L16b:
                if (r10 != r1) goto L173
                java.lang.String r0 = new java.lang.String
                r0.<init>(r3)
                return r0
            L173:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "Check failed."
                r0.<init>(r1)
                throw r0
            L17b:
                java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
                r0.<init>(r14)
                throw r0
        }

        public final java.util.Map<java.lang.String, java.util.List<java.lang.String>> getKNOWN_APPLE_APPS() {
                r0 = this;
                ai.k r0 = com.apple.mediaservices.amskit.device.AMSStableIdentifier.access$getKNOWN_APPLE_APPS$delegate$cp()
                java.lang.Object r0 = r0.getValue()
                java.util.Map r0 = (java.util.Map) r0
                return r0
        }

        public final boolean verifyPackageSignature(android.content.Context r2, java.lang.String r3, java.util.List<java.lang.String> r4) {
                r1 = this;
                java.lang.String r0 = "context"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "packageName"
                kotlin.jvm.internal.l.g(r3, r0)
                java.lang.String r0 = "expectedHashes"
                kotlin.jvm.internal.l.g(r4, r0)
                android.content.pm.PackageManager r2 = r2.getPackageManager()     // Catch: java.lang.Throwable -> L53
                r0 = 134217728(0x8000000, float:3.85186E-34)
                android.content.pm.PackageInfo r2 = r2.getPackageInfo(r3, r0)     // Catch: java.lang.Throwable -> L53
                android.content.pm.SigningInfo r2 = r2.signingInfo     // Catch: java.lang.Throwable -> L53
                if (r2 == 0) goto L2d
                boolean r3 = r2.hasMultipleSigners()     // Catch: java.lang.Throwable -> L53
                if (r3 == 0) goto L28
                android.content.pm.Signature[] r2 = r2.getApkContentsSigners()     // Catch: java.lang.Throwable -> L53
                goto L2e
            L28:
                android.content.pm.Signature[] r2 = r2.getSigningCertificateHistory()     // Catch: java.lang.Throwable -> L53
                goto L2e
            L2d:
                r2 = 0
            L2e:
                if (r2 == 0) goto L53
                int r3 = r2.length     // Catch: java.lang.Throwable -> L53
                if (r3 != 0) goto L34
                goto L53
            L34:
                kotlin.jvm.internal.b r2 = D1.c.s(r2)     // Catch: java.lang.Throwable -> L53
            L38:
                boolean r3 = r2.hasNext()     // Catch: java.lang.Throwable -> L53
                if (r3 == 0) goto L53
                java.lang.Object r3 = r2.next()     // Catch: java.lang.Throwable -> L53
                android.content.pm.Signature r3 = (android.content.pm.Signature) r3     // Catch: java.lang.Throwable -> L53
                kotlin.jvm.internal.l.d(r3)     // Catch: java.lang.Throwable -> L53
                java.lang.String r3 = r1.getSignatureHash(r3)     // Catch: java.lang.Throwable -> L53
                boolean r3 = r4.contains(r3)     // Catch: java.lang.Throwable -> L53
                if (r3 == 0) goto L38
                r1 = 1
                return r1
            L53:
                r1 = 0
                return r1
        }
    }

    static {
            com.apple.mediaservices.amskit.device.AMSStableIdentifier$Companion r0 = new com.apple.mediaservices.amskit.device.AMSStableIdentifier$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.mediaservices.amskit.device.AMSStableIdentifier.Companion = r0
            K.V0 r0 = new K.V0
            r1 = 5
            r0.<init>(r1)
            ai.t r0 = p020ai.l.b(r0)
            com.apple.mediaservices.amskit.device.AMSStableIdentifier.KNOWN_APPLE_APPS$delegate = r0
            return
    }

    public AMSStableIdentifier() {
            r0 = this;
            r0.<init>()
            return
    }

    private static final java.util.Map KNOWN_APPLE_APPS_delegate$lambda$0() {
            java.lang.String r0 = "BF:FE:B1:49:03:FB:C9:2F:FF:E6:40:4A:36:54:09:8A:3F:85:C8:1A:35:13:AF:D5:DC:EA:C1:21:CD:67:8D:1C"
            java.lang.String r1 = "66:CF:4F:E8:43:BE:88:8B:C0:D3:2A:DD:46:3D:68:D9:A6:00:F1:1C:A9:8B:DA:65:F3:F3:2D:9B:F4:35:FC:9C"
            java.lang.String r2 = "A9:44:4C:DA:E1:F4:2C:11:B7:68:EF:3F:A8:B1:C5:77:5F:23:E6:7F:DE:ED:66:DB:33:17:ED:E8:9E:1E:00:1B"
            java.lang.String[] r0 = new java.lang.String[]{r0, r1, r2}
            java.util.List r0 = p042bi.o.t(r0)
            kotlin.Pair r3 = new kotlin.Pair
            java.lang.String r4 = "com.shazam.android"
            r3.<init>(r4, r0)
            java.lang.String r0 = "77:1D:86:74:D3:D9:83:7C:9E:DF:11:B1:18:73:44:39:98:F1:91:05:AB:CE:CA:B4:25:ED:9B:8E:6F:EF:FF:9B"
            java.lang.String[] r4 = new java.lang.String[]{r0, r1, r2}
            java.util.List r4 = p042bi.o.t(r4)
            kotlin.Pair r5 = new kotlin.Pair
            java.lang.String r6 = "com.apple.atve.androidtv.appletv"
            r5.<init>(r6, r4)
            java.lang.String r4 = "88:BA:59:0E:C2:E1:EA:33:C4:45:8D:AF:59:48:9F:AE:E2:CE:F2:97:A9:B4:07:1E:18:CF:82:EF:53:11:00:AA"
            java.lang.String[] r0 = new java.lang.String[]{r0, r4, r1, r2}
            java.util.List r0 = p042bi.o.t(r0)
            kotlin.Pair r4 = new kotlin.Pair
            java.lang.String r6 = "com.apple.android.music"
            r4.<init>(r6, r0)
            java.lang.String[] r0 = new java.lang.String[]{r1, r2}
            java.util.List r0 = p042bi.o.t(r0)
            kotlin.Pair r1 = new kotlin.Pair
            java.lang.String r2 = "com.apple.mediaservices.androidtestapp"
            r1.<init>(r2, r0)
            kotlin.Pair[] r0 = new kotlin.Pair[]{r3, r5, r4, r1}
            java.util.Map r0 = p042bi.H.s(r0)
            return r0
    }

    public static /* synthetic */ java.util.Map a() {
            java.util.Map r0 = KNOWN_APPLE_APPS_delegate$lambda$0()
            return r0
    }

    public static final /* synthetic */ p020ai.k access$getKNOWN_APPLE_APPS$delegate$cp() {
            ai.k<java.util.Map<java.lang.String, java.util.List<java.lang.String>>> r0 = com.apple.mediaservices.amskit.device.AMSStableIdentifier.KNOWN_APPLE_APPS$delegate
            return r0
    }

    private final android.database.Cursor createErrorCursor(java.lang.String r2) {
            r1 = this;
            android.database.MatrixCursor r1 = new android.database.MatrixCursor
            java.lang.String r0 = "error"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            r1.<init>(r0)
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.addRow(r2)
            return r1
    }

    private final android.database.Cursor createSuccessCursor(java.lang.String r2) {
            r1 = this;
            android.database.MatrixCursor r1 = new android.database.MatrixCursor
            java.lang.String r0 = "identifier"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            r1.<init>(r0)
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.addRow(r2)
            return r1
    }

    private final boolean isSignatureAuthorized(android.content.Context r3, java.lang.String r4) {
            r2 = this;
            com.apple.mediaservices.amskit.device.AMSStableIdentifier$Companion r2 = com.apple.mediaservices.amskit.device.AMSStableIdentifier.Companion
            java.util.Map r0 = r2.getKNOWN_APPLE_APPS()
            java.lang.Object r0 = r0.get(r4)
            java.util.List r0 = (java.util.List) r0
            if (r0 == 0) goto L1a
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto L15
            goto L1a
        L15:
            boolean r2 = r2.verifyPackageSignature(r3, r4, r0)
            return r2
        L1a:
            r2 = 0
            return r2
    }

    @Override // android.content.ContentProvider
    public int delete(android.net.Uri r1, java.lang.String r2, java.lang.String[] r3) {
            r0 = this;
            java.lang.String r0 = "uri"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Delete operation is not supported"
            r0.<init>(r1)
            throw r0
    }

    @Override // android.content.ContentProvider
    public java.lang.String getType(android.net.Uri r1) {
            r0 = this;
            java.lang.String r0 = "uri"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "vnd.android.cursor.item/vnd.com.apple.mediaservices.stable_identifier"
            return r0
    }

    @Override // android.content.ContentProvider
    public android.net.Uri insert(android.net.Uri r1, android.content.ContentValues r2) {
            r0 = this;
            java.lang.String r0 = "uri"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Insert operation is not supported"
            r0.<init>(r1)
            throw r0
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // android.content.ContentProvider
    public android.database.Cursor query(android.net.Uri r1, java.lang.String[] r2, java.lang.String r3, java.lang.String[] r4, java.lang.String r5) {
            r0 = this;
            java.lang.String r2 = "uri"
            kotlin.jvm.internal.l.g(r1, r2)
            android.content.Context r1 = r0.getContext()
            if (r1 != 0) goto L12
            java.lang.String r1 = "Context not available"
            android.database.Cursor r0 = r0.createErrorCursor(r1)
            return r0
        L12:
            java.lang.String r2 = r0.getCallingPackage()
            if (r2 == 0) goto L3f
            int r3 = r2.length()
            if (r3 != 0) goto L1f
            goto L3f
        L1f:
            boolean r2 = r0.isSignatureAuthorized(r1, r2)
            if (r2 != 0) goto L2c
            java.lang.String r1 = "Unauthorized: Invalid signature"
            android.database.Cursor r0 = r0.createErrorCursor(r1)
            return r0
        L2c:
            java.lang.String r2 = "ams_stable_identifier_prefs"
            r3 = 0
            android.content.SharedPreferences r1 = r1.getSharedPreferences(r2, r3)
            java.lang.String r2 = "stable_identifier"
            r3 = 0
            java.lang.String r1 = r1.getString(r2, r3)
            android.database.Cursor r0 = r0.createSuccessCursor(r1)
            return r0
        L3f:
            java.lang.String r1 = "Unauthorized access"
            android.database.Cursor r0 = r0.createErrorCursor(r1)
            return r0
    }

    @Override // android.content.ContentProvider
    public int update(android.net.Uri r1, android.content.ContentValues r2, java.lang.String r3, java.lang.String[] r4) {
            r0 = this;
            java.lang.String r0 = "uri"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Update operation is not supported"
            r0.<init>(r1)
            throw r0
    }
}
