package androidx.media3.exoplayer.drm;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class t implements androidx.media3.exoplayer.drm.p {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final F9.g f31961d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.UUID f31962a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.media.MediaDrm f31963b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f31964c;

    static {
            F9.g r0 = new F9.g
            r1 = 8
            r0.<init>(r1)
            androidx.media3.exoplayer.drm.t.f31961d = r0
            return
    }

    public t(java.util.UUID r4) throws android.media.UnsupportedSchemeException {
            r3 = this;
            r3.<init>()
            r4.getClass()
            java.util.UUID r0 = p509z3.C7048k.f86766c
            boolean r0 = r0.equals(r4)
            r1 = 1
            r0 = r0 ^ r1
            java.lang.String r2 = "Use C.CLEARKEY_UUID instead"
            F3.m.m(r2, r0)
            r3.f31962a = r4
            android.media.MediaDrm r0 = new android.media.MediaDrm
            r0.<init>(r4)
            r3.f31963b = r0
            r3.f31964c = r1
            java.util.UUID r3 = p509z3.C7048k.f86768e
            boolean r3 = r3.equals(r4)
            if (r3 == 0) goto L37
            java.lang.String r3 = "ASUS_Z00AD"
            java.lang.String r4 = android.os.Build.MODEL
            boolean r3 = r3.equals(r4)
            if (r3 == 0) goto L37
            java.lang.String r3 = "securityLevel"
            java.lang.String r4 = "L3"
            r0.setPropertyString(r3, r4)
        L37:
            return
    }

    public static p509z3.C7053p.b k(java.util.UUID r13, java.util.List<p509z3.C7053p.b> r14) {
            java.util.UUID r0 = p509z3.C7048k.f86768e
            boolean r13 = r0.equals(r13)
            r0 = 0
            if (r13 != 0) goto L10
            java.lang.Object r13 = r14.get(r0)
            z3.p$b r13 = (p509z3.C7053p.b) r13
            return r13
        L10:
            int r13 = r14.size()
            r1 = 1
            if (r13 <= r1) goto L99
            java.lang.Object r13 = r14.get(r0)
            z3.p$b r13 = (p509z3.C7053p.b) r13
            r2 = r0
            r3 = r2
            r4 = r1
        L20:
            int r5 = r14.size()
            if (r2 >= r5) goto L5d
            java.lang.Object r5 = r14.get(r2)
            z3.p$b r5 = (p509z3.C7053p.b) r5
            java.util.UUID r6 = p509z3.C7048k.f86770g
            java.util.UUID r7 = r5.f86825b
            boolean r6 = r6.equals(r7)
            if (r6 == 0) goto L38
            r4 = r0
            goto L59
        L38:
            byte[] r6 = r5.f86828e
            r6.getClass()
            java.lang.String r7 = r13.f86827d
            java.lang.String r8 = r5.f86827d
            boolean r7 = java.util.Objects.equals(r8, r7)
            if (r7 == 0) goto L5c
            java.lang.String r5 = r5.f86826c
            java.lang.String r7 = r13.f86826c
            boolean r5 = java.util.Objects.equals(r5, r7)
            if (r5 == 0) goto L5c
            t4.i$a r5 = p394t4.i.c(r6)
            if (r5 == 0) goto L5c
            int r5 = r6.length
            int r3 = r3 + r5
        L59:
            int r2 = r2 + 1
            goto L20
        L5c:
            r4 = r0
        L5d:
            if (r4 == 0) goto L99
            byte[] r9 = new byte[r3]
            r1 = r0
            r2 = r1
        L63:
            int r3 = r14.size()
            if (r1 >= r3) goto L87
            java.lang.Object r3 = r14.get(r1)
            z3.p$b r3 = (p509z3.C7053p.b) r3
            java.util.UUID r4 = p509z3.C7048k.f86770g
            java.util.UUID r5 = r3.f86825b
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L7a
            goto L84
        L7a:
            byte[] r3 = r3.f86828e
            r3.getClass()
            int r4 = r3.length
            java.lang.System.arraycopy(r3, r0, r9, r2, r4)
            int r2 = r2 + r4
        L84:
            int r1 = r1 + 1
            goto L63
        L87:
            z3.p$b r5 = new z3.p$b
            byte[] r11 = r13.f86830g
            java.lang.String r8 = r13.f86827d
            java.lang.String r10 = r13.f86829f
            java.util.UUID r6 = r13.f86825b
            java.lang.String r7 = r13.f86826c
            byte[] r12 = r13.f86831h
            r5.<init>(r6, r7, r8, r9, r10, r11, r12)
            return r5
        L99:
            r13 = r0
        L9a:
            int r2 = r14.size()
            if (r13 >= r2) goto Lc6
            java.lang.Object r2 = r14.get(r13)
            z3.p$b r2 = (p509z3.C7053p.b) r2
            java.util.UUID r3 = p509z3.C7048k.f86770g
            java.util.UUID r4 = r2.f86825b
            boolean r3 = r3.equals(r4)
            if (r3 == 0) goto Lb1
            goto Lc3
        Lb1:
            byte[] r3 = r2.f86828e
            r3.getClass()
            t4.i$a r3 = p394t4.i.c(r3)
            if (r3 != 0) goto Lbe
            r3 = -1
            goto Lc0
        Lbe:
            int r3 = r3.f76010b
        Lc0:
            if (r3 != r1) goto Lc3
            return r2
        Lc3:
            int r13 = r13 + 1
            goto L9a
        Lc6:
            java.lang.Object r13 = r14.get(r0)
            z3.p$b r13 = (p509z3.C7053p.b) r13
            return r13
    }

    @Override // androidx.media3.exoplayer.drm.p
    public final void a(byte[] r2) {
            r1 = this;
            java.lang.String r0 = "serviceCertificate"
            android.media.MediaDrm r1 = r1.f31963b
            r1.setPropertyByteArray(r0, r2)
            return
    }

    @Override // androidx.media3.exoplayer.drm.p
    public final androidx.media3.exoplayer.drm.p.a b(byte[] r13, byte[] r14, java.util.List<p509z3.C7053p.b> r15, int r16, java.util.HashMap<java.lang.String, java.lang.String> r17) throws android.media.NotProvisionedException {
            r12 = this;
            java.lang.String r0 = "<LA_URL>https://x</LA_URL>"
            java.util.UUID r1 = r12.f31962a
            if (r15 == 0) goto Le5
            z3.p$b r2 = k(r1, r15)
            byte[] r3 = r2.f86828e
            r3.getClass()
            java.util.UUID r4 = p509z3.C7048k.f86769f
            boolean r5 = r4.equals(r1)
            if (r5 == 0) goto La7
            byte[] r5 = p394t4.i.d(r3, r1)
            if (r5 != 0) goto L1e
            goto L1f
        L1e:
            r3 = r5
        L1f:
            C3.K r5 = new C3.K
            r5.<init>(r3)
            int r6 = r5.o()
            short r7 = r5.q()
            short r8 = r5.q()
            r9 = 1
            if (r7 != r9) goto L9e
            if (r8 == r9) goto L36
            goto L9e
        L36:
            short r9 = r5.q()
            java.nio.charset.Charset r10 = java.nio.charset.StandardCharsets.UTF_16LE
            java.lang.String r5 = r5.y(r9, r10)
            java.lang.String r9 = "<LA_URL>"
            boolean r9 = r5.contains(r9)
            if (r9 == 0) goto L49
            goto La3
        L49:
            java.lang.String r3 = "</DATA>"
            int r3 = r5.indexOf(r3)
            r9 = -1
            if (r3 != r9) goto L57
            java.lang.String r9 = "Could not find the </DATA> tag. Skipping LA_URL workaround."
            C3.C1005x.g(r9)
        L57:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            r11 = 0
            java.lang.String r11 = r5.substring(r11, r3)
            r9.append(r11)
            r9.append(r0)
            java.lang.String r3 = r5.substring(r3)
            r9.append(r3)
            java.lang.String r3 = r9.toString()
            int r6 = r6 + 52
            java.nio.ByteBuffer r5 = java.nio.ByteBuffer.allocate(r6)
            java.nio.ByteOrder r9 = java.nio.ByteOrder.LITTLE_ENDIAN
            r5.order(r9)
            r5.putInt(r6)
            short r6 = (short) r7
            r5.putShort(r6)
            short r6 = (short) r8
            r5.putShort(r6)
            int r6 = r3.length()
            int r6 = r6 * 2
            short r6 = (short) r6
            r5.putShort(r6)
            byte[] r3 = r3.getBytes(r10)
            r5.put(r3)
            byte[] r3 = r5.array()
            goto La3
        L9e:
            java.lang.String r5 = "Unexpected record count or type. Skipping LA_URL workaround."
            C3.C1005x.f(r5)
        La3:
            byte[] r3 = p394t4.i.a(r4, r3)
        La7:
            boolean r4 = r4.equals(r1)
            if (r4 == 0) goto Le0
            java.lang.String r4 = "Amazon"
            java.lang.String r5 = android.os.Build.MANUFACTURER
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto Le0
            java.lang.String r4 = android.os.Build.MODEL
            java.lang.String r5 = "AFTB"
            boolean r5 = r5.equals(r4)
            if (r5 != 0) goto Ld9
            java.lang.String r5 = "AFTS"
            boolean r5 = r5.equals(r4)
            if (r5 != 0) goto Ld9
            java.lang.String r5 = "AFTM"
            boolean r5 = r5.equals(r4)
            if (r5 != 0) goto Ld9
            java.lang.String r5 = "AFTT"
            boolean r4 = r5.equals(r4)
            if (r4 == 0) goto Le0
        Ld9:
            byte[] r4 = p394t4.i.d(r3, r1)
            if (r4 == 0) goto Le0
            r3 = r4
        Le0:
            java.lang.String r4 = r2.f86827d
            r5 = r3
            r6 = r4
            goto Le8
        Le5:
            r2 = 0
            r5 = r2
            r6 = r5
        Le8:
            android.media.MediaDrm r3 = r12.f31963b
            r4 = r14
            r7 = r16
            r8 = r17
            android.media.MediaDrm$KeyRequest r3 = r3.getKeyRequest(r4, r5, r6, r7, r8)
            byte[] r4 = r3.getData()
            java.util.UUID r5 = p509z3.C7048k.f86767d
            r5.equals(r1)
            java.lang.String r1 = r3.getDefaultUrl()
            boolean r0 = r0.equals(r1)
            android.media.MediaDrm r12 = r12.f31963b
            java.lang.String r5 = ""
            if (r0 == 0) goto L10c
        L10a:
            r1 = r5
            goto L131
        L10c:
            int r0 = android.os.Build.VERSION.SDK_INT
            r6 = 33
            if (r0 < r6) goto L131
            java.lang.String r0 = "https://default.url"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L131
            java.lang.String r0 = "version"
            java.lang.String r0 = r12.getPropertyString(r0)
            java.lang.String r6 = "1.2"
            boolean r6 = java.util.Objects.equals(r0, r6)
            if (r6 != 0) goto L10a
            java.lang.String r6 = "aidl-1"
            boolean r0 = java.util.Objects.equals(r0, r6)
            if (r0 == 0) goto L131
            goto L10a
        L131:
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 == 0) goto L142
            if (r2 == 0) goto L142
            java.lang.String r0 = r2.f86826c
            boolean r2 = android.text.TextUtils.isEmpty(r0)
            if (r2 != 0) goto L142
            r1 = r0
        L142:
            int r0 = r3.getRequestType()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "getKeyRequest() DRM Capabilities securityLevel: "
            r2.<init>(r3)
            java.lang.String r3 = "securityLevel"
            java.lang.String r3 = r12.getPropertyString(r3)
            r2.append(r3)
            java.lang.String r3 = " maxHdcpLevel: "
            r2.append(r3)
            int r3 = r12.getMaxHdcpLevel()
            r2.append(r3)
            java.lang.String r3 = " connectedHdcpLevel: "
            r2.append(r3)
            int r12 = r12.getConnectedHdcpLevel()
            r2.append(r12)
            java.lang.String r12 = r2.toString()
            C3.C1005x.b(r12)
            androidx.media3.exoplayer.drm.p$a r12 = new androidx.media3.exoplayer.drm.p$a
            r12.<init>(r0, r1, r15, r4)
            return r12
    }

    @Override // androidx.media3.exoplayer.drm.p
    public final void c(byte[] r3, J3.R0 r4) {
            r2 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 31
            if (r0 < r1) goto L29
            android.media.MediaDrm r2 = r2.f31963b     // Catch: java.lang.UnsupportedOperationException -> L24
            android.media.metrics.LogSessionId r4 = r4.a()     // Catch: java.lang.UnsupportedOperationException -> L24
            J3.P0.a()     // Catch: java.lang.UnsupportedOperationException -> L24
            boolean r0 = J3.Q0.a(r4)     // Catch: java.lang.UnsupportedOperationException -> L24
            if (r0 != 0) goto L29
            android.media.MediaDrm$PlaybackComponent r2 = J4.C1447p2.a(r2, r3)     // Catch: java.lang.UnsupportedOperationException -> L24
            r2.getClass()     // Catch: java.lang.UnsupportedOperationException -> L24
            android.media.MediaDrm$PlaybackComponent r2 = Q0.b.a(r2)     // Catch: java.lang.UnsupportedOperationException -> L24
            K3.U.d(r2, r4)     // Catch: java.lang.UnsupportedOperationException -> L24
            return
        L24:
            java.lang.String r2 = "setLogSessionId failed."
            C3.C1005x.g(r2)
        L29:
            return
    }

    @Override // androidx.media3.exoplayer.drm.p
    public final void closeSession(byte[] r1) {
            r0 = this;
            android.media.MediaDrm r0 = r0.f31963b
            r0.closeSession(r1)
            return
    }

    @Override // androidx.media3.exoplayer.drm.p
    public final byte[] d() {
            r1 = this;
            java.lang.String r0 = "serviceCertificate"
            android.media.MediaDrm r1 = r1.f31963b
            byte[] r1 = r1.getPropertyByteArray(r0)
            return r1
    }

    @Override // androidx.media3.exoplayer.drm.p
    public final void e(androidx.media3.exoplayer.drm.b.a r2) {
            r1 = this;
            androidx.media3.exoplayer.drm.s r0 = new androidx.media3.exoplayer.drm.s
            r0.<init>(r1, r2)
            android.media.MediaDrm r1 = r1.f31963b
            r1.setOnEventListener(r0)
            return
    }

    @Override // androidx.media3.exoplayer.drm.p
    public final int f() {
            r0 = this;
            r0 = 2
            return r0
    }

    @Override // androidx.media3.exoplayer.drm.p
    public final int g() {
            r0 = this;
            android.media.MediaDrm r0 = r0.f31963b
            int r0 = r0.getMaxHdcpLevel()
            return r0
    }

    @Override // androidx.media3.exoplayer.drm.p
    public final java.lang.String getPropertyString(java.lang.String r1) {
            r0 = this;
            android.media.MediaDrm r0 = r0.f31963b
            java.lang.String r0 = r0.getPropertyString(r1)
            return r0
    }

    @Override // androidx.media3.exoplayer.drm.p
    public final androidx.media3.exoplayer.drm.p.b getProvisionRequest() {
            r2 = this;
            android.media.MediaDrm r2 = r2.f31963b
            android.media.MediaDrm$ProvisionRequest r2 = r2.getProvisionRequest()
            androidx.media3.exoplayer.drm.p$b r0 = new androidx.media3.exoplayer.drm.p$b
            byte[] r1 = r2.getData()
            java.lang.String r2 = r2.getDefaultUrl()
            r0.<init>(r1, r2)
            return r0
    }

    @Override // androidx.media3.exoplayer.drm.p
    public final H3.b h(byte[] r2) throws android.media.MediaCryptoException {
            r1 = this;
            androidx.media3.exoplayer.drm.q r0 = new androidx.media3.exoplayer.drm.q
            java.util.UUID r1 = r1.f31962a
            r0.<init>(r1, r2)
            return r0
    }

    @Override // androidx.media3.exoplayer.drm.p
    public final int i() {
            r0 = this;
            android.media.MediaDrm r0 = r0.f31963b
            int r0 = r0.getConnectedHdcpLevel()
            return r0
    }

    @Override // androidx.media3.exoplayer.drm.p
    public final boolean j(java.lang.String r5, byte[] r6) {
            r4 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 31
            r2 = 1
            java.util.UUID r3 = r4.f31962a
            if (r0 < r1) goto L4e
            java.util.UUID r0 = p509z3.C7048k.f86768e
            boolean r0 = r3.equals(r0)
            android.media.MediaDrm r4 = r4.f31963b
            if (r0 == 0) goto L3d
            java.lang.String r0 = "version"
            java.lang.String r0 = r4.getPropertyString(r0)
            java.lang.String r1 = "v5."
            boolean r1 = r0.startsWith(r1)
            if (r1 != 0) goto L3b
            java.lang.String r1 = "14."
            boolean r1 = r0.startsWith(r1)
            if (r1 != 0) goto L3b
            java.lang.String r1 = "15."
            boolean r1 = r0.startsWith(r1)
            if (r1 != 0) goto L3b
            java.lang.String r1 = "16.0"
            boolean r0 = r0.startsWith(r1)
            if (r0 != 0) goto L3b
            r0 = r2
            goto L43
        L3b:
            r0 = 0
            goto L43
        L3d:
            java.util.UUID r0 = p509z3.C7048k.f86767d
            boolean r0 = r3.equals(r0)
        L43:
            if (r0 == 0) goto L4e
            int r6 = r4.getSecurityLevel(r6)
            boolean r4 = J4.C1413i3.c(r4, r5, r6)
            return r4
        L4e:
            r4 = 0
            android.media.MediaCrypto r0 = new android.media.MediaCrypto     // Catch: java.lang.Throwable -> L60 android.media.MediaCryptoException -> L64
            r0.<init>(r3, r6)     // Catch: java.lang.Throwable -> L60 android.media.MediaCryptoException -> L64
            boolean r4 = r0.requiresSecureDecoderComponent(r5)     // Catch: java.lang.Throwable -> L5c android.media.MediaCryptoException -> L5e
            r0.release()
            return r4
        L5c:
            r4 = move-exception
            goto L71
        L5e:
            r4 = r0
            goto L64
        L60:
            r5 = move-exception
            r0 = r4
            r4 = r5
            goto L71
        L64:
            java.util.UUID r5 = p509z3.C7048k.f86767d     // Catch: java.lang.Throwable -> L60
            boolean r5 = r3.equals(r5)     // Catch: java.lang.Throwable -> L60
            r5 = r5 ^ r2
            if (r4 == 0) goto L70
            r4.release()
        L70:
            return r5
        L71:
            if (r0 == 0) goto L76
            r0.release()
        L76:
            throw r4
    }

    @Override // androidx.media3.exoplayer.drm.p
    public final byte[] openSession() throws android.media.MediaDrmException {
            r0 = this;
            android.media.MediaDrm r0 = r0.f31963b
            byte[] r0 = r0.openSession()
            return r0
    }

    @Override // androidx.media3.exoplayer.drm.p
    public final byte[] provideKeyResponse(byte[] r4, byte[] r5) throws android.media.NotProvisionedException, android.media.DeniedByServerException {
            r3 = this;
            java.util.UUID r0 = p509z3.C7048k.f86767d
            java.util.UUID r1 = r3.f31962a
            r0.equals(r1)
            android.media.MediaDrm r3 = r3.f31963b
            byte[] r5 = r3.provideKeyResponse(r4, r5)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "provideKeyResponse() scope: "
            r0.<init>(r1)
            r1 = 2
            java.lang.String r2 = android.util.Base64.encodeToString(r4, r1)
            r0.append(r2)
            java.lang.String r2 = " result: "
            r0.append(r2)
            java.lang.String r1 = android.util.Base64.encodeToString(r5, r1)
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            C3.C1005x.b(r0)
            java.util.HashMap r3 = r3.queryKeyStatus(r4)
            androidx.media3.exoplayer.drm.r r4 = new androidx.media3.exoplayer.drm.r
            r4.<init>()
            r3.forEach(r4)
            return r5
    }

    @Override // androidx.media3.exoplayer.drm.p
    public final void provideProvisionResponse(byte[] r1) throws android.media.DeniedByServerException {
            r0 = this;
            android.media.MediaDrm r0 = r0.f31963b
            r0.provideProvisionResponse(r1)
            return
    }

    @Override // androidx.media3.exoplayer.drm.p
    public final java.util.Map<java.lang.String, java.lang.String> queryKeyStatus(byte[] r1) {
            r0 = this;
            android.media.MediaDrm r0 = r0.f31963b
            java.util.HashMap r0 = r0.queryKeyStatus(r1)
            return r0
    }

    @Override // androidx.media3.exoplayer.drm.p
    public final synchronized void release() {
            r1 = this;
            monitor-enter(r1)
            int r0 = r1.f31964c     // Catch: java.lang.Throwable -> Lf
            int r0 = r0 + (-1)
            r1.f31964c = r0     // Catch: java.lang.Throwable -> Lf
            if (r0 != 0) goto L11
            android.media.MediaDrm r0 = r1.f31963b     // Catch: java.lang.Throwable -> Lf
            r0.release()     // Catch: java.lang.Throwable -> Lf
            goto L11
        Lf:
            r0 = move-exception
            goto L13
        L11:
            monitor-exit(r1)
            return
        L13:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lf
            throw r0
    }

    @Override // androidx.media3.exoplayer.drm.p
    public final void restoreKeys(byte[] r1, byte[] r2) {
            r0 = this;
            android.media.MediaDrm r0 = r0.f31963b
            r0.restoreKeys(r1, r2)
            return
    }
}
