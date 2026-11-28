package p519ze;

/* JADX INFO: renamed from: ze.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7094j extends p519ze.AbstractC7101q {
    public static final android.os.Parcelable.Creator<p519ze.C7094j> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p519ze.C7097m f87477a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p519ze.C7099o f87478b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f87479c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.ArrayList f87480d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.lang.Double f87481e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.util.ArrayList f87482f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p519ze.C7089e f87483g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final java.lang.Integer f87484h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final p519ze.C7102s f87485j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final p519ze.EnumC7087c f87486k;
    public final p519ze.C7088d l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final java.lang.String f87487x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final android.os.ResultReceiver f87488y;

    static {
            ze.I r0 = new ze.I
            r0.<init>()
            p519ze.C7094j.CREATOR = r0
            return
    }

    public C7094j(p519ze.C7097m r1, p519ze.C7099o r2, byte[] r3, java.util.ArrayList r4, java.lang.Double r5, java.util.ArrayList r6, p519ze.C7089e r7, java.lang.Integer r8, p519ze.C7102s r9, java.lang.String r10, p519ze.C7088d r11, java.lang.String r12, android.os.ResultReceiver r13) {
            r0 = this;
            r0.<init>()
            r0.f87488y = r13
            if (r12 == 0) goto L46
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: org.json.JSONException -> L3f
            r1.<init>(r12)     // Catch: org.json.JSONException -> L3f
            ze.j r1 = a0(r1)     // Catch: org.json.JSONException -> L3f
            ze.m r2 = r1.f87477a
            r0.f87477a = r2
            ze.o r2 = r1.f87478b
            r0.f87478b = r2
            byte[] r2 = r1.f87479c
            r0.f87479c = r2
            java.util.ArrayList r2 = r1.f87480d
            r0.f87480d = r2
            java.lang.Double r2 = r1.f87481e
            r0.f87481e = r2
            java.util.ArrayList r2 = r1.f87482f
            r0.f87482f = r2
            ze.e r2 = r1.f87483g
            r0.f87483g = r2
            java.lang.Integer r2 = r1.f87484h
            r0.f87484h = r2
            ze.s r2 = r1.f87485j
            r0.f87485j = r2
            ze.c r2 = r1.f87486k
            r0.f87486k = r2
            ze.d r1 = r1.l
            r0.l = r1
            r0.f87487x = r12
            return
        L3f:
            r0 = move-exception
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            r1.<init>(r0)
            throw r1
        L46:
            p283ne.C5538m.h(r1)
            r0.f87477a = r1
            p283ne.C5538m.h(r2)
            r0.f87478b = r2
            p283ne.C5538m.h(r3)
            r0.f87479c = r3
            p283ne.C5538m.h(r4)
            r0.f87480d = r4
            r0.f87481e = r5
            r0.f87482f = r6
            r0.f87483g = r7
            r0.f87484h = r8
            r0.f87485j = r9
            r1 = 0
            if (r10 == 0) goto L75
            ze.c r2 = p519ze.EnumC7087c.a(r10)     // Catch: p519ze.EnumC7087c.a -> L6e
            r0.f87486k = r2     // Catch: p519ze.EnumC7087c.a -> L6e
            goto L77
        L6e:
            r0 = move-exception
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            r1.<init>(r0)
            throw r1
        L75:
            r0.f87486k = r1
        L77:
            r0.l = r11
            r0.f87487x = r1
            return
    }

    public static p519ze.C7094j a0(org.json.JSONObject r33) throws org.json.JSONException {
            r0 = r33
            r1 = 1
            java.lang.String r2 = "rp"
            org.json.JSONObject r2 = r0.getJSONObject(r2)
            java.lang.String r3 = "id"
            java.lang.String r4 = r2.getString(r3)
            java.lang.String r5 = "name"
            java.lang.String r6 = r2.getString(r5)
            java.lang.String r7 = "icon"
            boolean r8 = r2.has(r7)
            if (r8 == 0) goto L22
            java.lang.String r2 = r2.optString(r7)
            goto L23
        L22:
            r2 = 0
        L23:
            ze.m r11 = new ze.m
            r11.<init>(r4, r6, r2)
            java.lang.String r2 = "user"
            org.json.JSONObject r2 = r0.getJSONObject(r2)
            java.lang.String r4 = r2.getString(r3)
            byte[] r4 = com.apple.android.music.library3.librarypin.j.d(r4)
            java.lang.String r5 = r2.getString(r5)
            java.lang.String r6 = "displayName"
            java.lang.String r6 = r2.optString(r6)
            boolean r8 = r2.has(r7)
            if (r8 == 0) goto L4b
            java.lang.String r2 = r2.optString(r7)
            goto L4c
        L4b:
            r2 = 0
        L4c:
            ze.o r12 = new ze.o
            r12.<init>(r5, r2, r6, r4)
            java.lang.String r2 = "challenge"
            java.lang.String r2 = r0.getString(r2)
            byte[] r13 = com.apple.android.music.library3.librarypin.j.d(r2)
            p283ne.C5538m.h(r13)
            java.lang.String r2 = "pubKeyCredParams"
            org.json.JSONArray r2 = r0.getJSONArray(r2)
            java.util.ArrayList r14 = new java.util.ArrayList
            r14.<init>()
            r5 = 0
        L6a:
            int r6 = r2.length()
            java.lang.String r7 = "type"
            if (r5 >= r6) goto L9c
            org.json.JSONObject r6 = r2.getJSONObject(r5)
            ze.l r8 = new ze.l     // Catch: java.lang.IllegalArgumentException -> L8b
            java.lang.String r7 = r6.getString(r7)     // Catch: java.lang.IllegalArgumentException -> L8b
            java.lang.String r10 = "alg"
            int r6 = r6.getInt(r10)     // Catch: java.lang.IllegalArgumentException -> L8b
            r8.<init>(r7, r6)     // Catch: java.lang.IllegalArgumentException -> L8b
            Je.k r6 = new Je.k     // Catch: java.lang.IllegalArgumentException -> L8b
            r6.<init>(r8)     // Catch: java.lang.IllegalArgumentException -> L8b
            goto L8d
        L8b:
            Je.g r6 = Je.C1504g.f9354a
        L8d:
            boolean r7 = r6.b()
            if (r7 == 0) goto L9a
            java.lang.Object r6 = r6.a()
            r14.add(r6)
        L9a:
            int r5 = r5 + r1
            goto L6a
        L9c:
            java.lang.String r2 = "timeout"
            boolean r5 = r0.has(r2)
            if (r5 == 0) goto Lb4
            double r5 = r0.getDouble(r2)
            r15 = 4652007308841189376(0x408f400000000000, double:1000.0)
            double r5 = r5 / r15
            java.lang.Double r2 = java.lang.Double.valueOf(r5)
            r15 = r2
            goto Lb5
        Lb4:
            r15 = 0
        Lb5:
            java.lang.String r2 = "excludeCredentials"
            boolean r5 = r0.has(r2)
            r6 = 11
            if (r5 == 0) goto L14a
            org.json.JSONArray r2 = r0.getJSONArray(r2)
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            r8 = 0
        Lc9:
            int r10 = r2.length()
            if (r8 >= r10) goto L147
            org.json.JSONObject r10 = r2.getJSONObject(r8)
            android.os.Parcelable$Creator<ze.k> r16 = p519ze.C7095k.CREATOR
            java.lang.String r9 = r10.getString(r7)
            r17 = r1
            java.lang.String r1 = r10.getString(r3)
            byte[] r1 = android.util.Base64.decode(r1, r6)
            java.lang.String r6 = "transports"
            boolean r19 = r10.has(r6)
            if (r19 == 0) goto L12f
            org.json.JSONArray r6 = r10.getJSONArray(r6)
            if (r6 != 0) goto Lf2
            goto L12f
        Lf2:
            java.util.HashSet r10 = new java.util.HashSet
            int r4 = r6.length()
            r10.<init>(r4)
            r20 = r2
            r4 = 0
        Lfe:
            int r2 = r6.length()
            if (r4 >= r2) goto L127
            java.lang.String r2 = r6.getString(r4)
            if (r2 == 0) goto L120
            boolean r21 = r2.isEmpty()
            if (r21 != 0) goto L120
            r21 = r3
            com.google.android.gms.fido.common.Transport r3 = com.google.android.gms.fido.common.Transport.a(r2)     // Catch: com.google.android.gms.fido.common.Transport.a -> L11a
            r10.add(r3)     // Catch: com.google.android.gms.fido.common.Transport.a -> L11a
            goto L122
        L11a:
            java.lang.String r3 = "Ignoring unrecognized transport "
            r3.concat(r2)
            goto L122
        L120:
            r21 = r3
        L122:
            int r4 = r4 + 1
            r3 = r21
            goto Lfe
        L127:
            r21 = r3
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>(r10)
            goto L134
        L12f:
            r20 = r2
            r21 = r3
            r2 = 0
        L134:
            ze.k r3 = new ze.k
            r3.<init>(r9, r1, r2)
            r5.add(r3)
            int r8 = r8 + 1
            r1 = r17
            r2 = r20
            r3 = r21
            r6 = 11
            goto Lc9
        L147:
            r17 = r1
            goto L14c
        L14a:
            r5 = 0
            goto L147
        L14c:
            java.lang.String r1 = "authenticatorSelection"
            boolean r2 = r0.has(r1)
            if (r2 == 0) goto L19a
            org.json.JSONObject r1 = r0.getJSONObject(r1)
            java.lang.String r2 = "authenticatorAttachment"
            boolean r3 = r1.has(r2)
            if (r3 == 0) goto L165
            java.lang.String r2 = r1.optString(r2)
            goto L166
        L165:
            r2 = 0
        L166:
            java.lang.String r3 = "residentKey"
            boolean r4 = r1.has(r3)
            if (r4 == 0) goto L173
            java.lang.String r3 = r1.optString(r3)
            goto L174
        L173:
            r3 = 0
        L174:
            java.lang.String r4 = "requireResidentKey"
            boolean r6 = r1.has(r4)
            if (r6 == 0) goto L185
            boolean r4 = r1.optBoolean(r4)
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            goto L186
        L185:
            r4 = 0
        L186:
            java.lang.String r6 = "userVerification"
            boolean r7 = r1.has(r6)
            if (r7 == 0) goto L193
            java.lang.String r1 = r1.optString(r6)
            goto L194
        L193:
            r1 = 0
        L194:
            ze.e r6 = new ze.e
            r6.<init>(r2, r4, r1, r3)
            goto L19b
        L19a:
            r6 = 0
        L19b:
            java.lang.String r1 = "extensions"
            boolean r2 = r0.has(r1)
            if (r2 == 0) goto L347
            org.json.JSONObject r1 = r0.getJSONObject(r1)
            java.lang.String r2 = "fidoAppIdExtension"
            boolean r3 = r1.has(r2)
            java.lang.String r4 = "appid"
            if (r3 == 0) goto L1bf
            org.json.JSONObject r2 = r1.getJSONObject(r2)
            ze.h r3 = new ze.h
            java.lang.String r2 = r2.getString(r4)
            r3.<init>(r2)
            goto L1c0
        L1bf:
            r3 = 0
        L1c0:
            boolean r2 = r1.has(r4)
            if (r2 == 0) goto L1cf
            java.lang.String r2 = r1.getString(r4)
            ze.h r3 = new ze.h
            r3.<init>(r2)
        L1cf:
            r21 = r3
            java.lang.String r2 = "prf"
            boolean r3 = r1.has(r2)
            java.lang.String r4 = "prfAlreadyHashed"
            if (r3 == 0) goto L1f5
            boolean r3 = r1.has(r4)
            if (r3 != 0) goto L1ed
            org.json.JSONObject r2 = r1.getJSONObject(r2)
            r3 = 0
            ze.G r2 = p519ze.G.a0(r2, r3)
        L1ea:
            r30 = r2
            goto L209
        L1ed:
            org.json.JSONException r0 = new org.json.JSONException
            java.lang.String r1 = "both prf and prfAlreadyHashed extensions found"
            r0.<init>(r1)
            throw r0
        L1f5:
            r3 = 0
            boolean r2 = r1.has(r4)
            if (r2 == 0) goto L207
            org.json.JSONObject r2 = r1.getJSONObject(r4)
            r4 = r17
            ze.G r2 = p519ze.G.a0(r2, r4)
            goto L1ea
        L207:
            r30 = 0
        L209:
            java.lang.String r2 = "cableAuthenticationExtension"
            boolean r4 = r1.has(r2)
            if (r4 == 0) goto L261
            org.json.JSONArray r2 = r1.getJSONArray(r2)
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
        L21a:
            int r7 = r2.length()
            if (r3 >= r7) goto L259
            org.json.JSONObject r7 = r2.getJSONObject(r3)
            ze.b0 r22 = new ze.b0
            java.lang.String r8 = "version"
            long r23 = r7.getLong(r8)
            java.lang.String r8 = "clientEid"
            java.lang.String r8 = r7.getString(r8)
            r9 = 11
            byte[] r25 = android.util.Base64.decode(r8, r9)
            java.lang.String r8 = "authenticatorEid"
            java.lang.String r8 = r7.getString(r8)
            byte[] r26 = android.util.Base64.decode(r8, r9)
            java.lang.String r8 = "sessionPreKey"
            java.lang.String r7 = r7.getString(r8)
            byte[] r27 = android.util.Base64.decode(r7, r9)
            r22.<init>(r23, r25, r26, r27)
            r7 = r22
            r4.add(r7)
            r17 = 1
            int r3 = r3 + 1
            goto L21a
        L259:
            ze.d0 r2 = new ze.d0
            r2.<init>(r4)
            r22 = r2
            goto L263
        L261:
            r22 = 0
        L263:
            java.lang.String r2 = "userVerificationMethodExtension"
            boolean r3 = r1.has(r2)
            if (r3 == 0) goto L27d
            org.json.JSONObject r2 = r1.getJSONObject(r2)
            ze.t r3 = new ze.t
            java.lang.String r4 = "uvm"
            boolean r2 = r2.getBoolean(r4)
            r3.<init>(r2)
            r23 = r3
            goto L27f
        L27d:
            r23 = 0
        L27f:
            java.lang.String r2 = "google_multiAssertionExtension"
            boolean r3 = r1.has(r2)
            if (r3 == 0) goto L299
            org.json.JSONObject r2 = r1.getJSONObject(r2)
            ze.i0 r3 = new ze.i0
            java.lang.String r4 = "requestForMultiAssertion"
            boolean r2 = r2.getBoolean(r4)
            r3.<init>(r2)
            r24 = r3
            goto L29b
        L299:
            r24 = 0
        L29b:
            java.lang.String r2 = "google_sessionIdExtension"
            boolean r3 = r1.has(r2)
            if (r3 == 0) goto L2b6
            org.json.JSONObject r2 = r1.getJSONObject(r2)
            ze.x r3 = new ze.x
            java.lang.String r4 = "sessionId"
            int r2 = r2.getInt(r4)
            long r7 = (long) r2
            r3.<init>(r7)
            r25 = r3
            goto L2b8
        L2b6:
            r25 = 0
        L2b8:
            java.lang.String r2 = "google_silentVerificationExtension"
            boolean r3 = r1.has(r2)
            if (r3 == 0) goto L2d2
            org.json.JSONObject r2 = r1.getJSONObject(r2)
            ze.z r3 = new ze.z
            java.lang.String r4 = "silentVerification"
            boolean r2 = r2.getBoolean(r4)
            r3.<init>(r2)
            r26 = r3
            goto L2d4
        L2d2:
            r26 = 0
        L2d4:
            java.lang.String r2 = "devicePublicKeyExtension"
            boolean r3 = r1.has(r2)
            if (r3 == 0) goto L2ed
            org.json.JSONObject r2 = r1.getJSONObject(r2)
            ze.f0 r3 = new ze.f0
            java.lang.String r4 = "devicePublicKey"
            r2.getBoolean(r4)
            r3.<init>()
            r27 = r3
            goto L2ef
        L2ed:
            r27 = 0
        L2ef:
            java.lang.String r2 = "google_tunnelServerIdExtension"
            boolean r3 = r1.has(r2)
            if (r3 == 0) goto L309
            org.json.JSONObject r2 = r1.getJSONObject(r2)
            ze.C r3 = new ze.C
            java.lang.String r4 = "tunnelServerId"
            java.lang.String r2 = r2.getString(r4)
            r3.<init>(r2)
            r28 = r3
            goto L30b
        L309:
            r28 = 0
        L30b:
            java.lang.String r2 = "google_thirdPartyPaymentExtension"
            boolean r3 = r1.has(r2)
            if (r3 == 0) goto L325
            org.json.JSONObject r2 = r1.getJSONObject(r2)
            ze.i r3 = new ze.i
            java.lang.String r4 = "thirdPartyPayment"
            boolean r2 = r2.getBoolean(r4)
            r3.<init>(r2)
            r29 = r3
            goto L327
        L325:
            r29 = 0
        L327:
            java.lang.String r2 = "txAuthSimple"
            boolean r3 = r1.has(r2)
            if (r3 == 0) goto L33b
            ze.P r3 = new ze.P
            java.lang.String r1 = r1.getString(r2)
            r3.<init>(r1)
            r31 = r3
            goto L33d
        L33b:
            r31 = 0
        L33d:
            ze.d r20 = new ze.d
            r32 = 0
            r20.<init>(r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32)
            r21 = r20
            goto L349
        L347:
            r21 = 0
        L349:
            java.lang.String r1 = "attestation"
            boolean r2 = r0.has(r1)
            if (r2 == 0) goto L35d
            java.lang.String r0 = r0.getString(r1)     // Catch: p519ze.EnumC7087c.a -> L35a
            ze.c r0 = p519ze.EnumC7087c.a(r0)     // Catch: p519ze.EnumC7087c.a -> L35a
            goto L35e
        L35a:
            ze.c r0 = p519ze.EnumC7087c.NONE
            goto L35e
        L35d:
            r0 = 0
        L35e:
            ze.j r10 = new ze.j
            if (r0 != 0) goto L365
            r20 = 0
            goto L36b
        L365:
            java.lang.String r9 = r0.toString()
            r20 = r9
        L36b:
            r18 = 0
            r19 = 0
            r22 = 0
            r23 = 0
            r16 = r5
            r17 = r6
            r10.<init>(r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23)
            return r10
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            boolean r0 = r4 instanceof p519ze.C7094j
            if (r0 != 0) goto L6
            goto L96
        L6:
            ze.j r4 = (p519ze.C7094j) r4
            ze.m r0 = r4.f87477a
            ze.m r1 = r3.f87477a
            boolean r0 = p283ne.C5537l.a(r1, r0)
            if (r0 == 0) goto L96
            ze.o r0 = r3.f87478b
            ze.o r1 = r4.f87478b
            boolean r0 = p283ne.C5537l.a(r0, r1)
            if (r0 == 0) goto L96
            byte[] r0 = r3.f87479c
            byte[] r1 = r4.f87479c
            boolean r0 = java.util.Arrays.equals(r0, r1)
            if (r0 == 0) goto L96
            java.lang.Double r0 = r3.f87481e
            java.lang.Double r1 = r4.f87481e
            boolean r0 = p283ne.C5537l.a(r0, r1)
            if (r0 == 0) goto L96
            java.util.ArrayList r0 = r3.f87480d
            java.util.ArrayList r1 = r4.f87480d
            boolean r2 = r0.containsAll(r1)
            if (r2 == 0) goto L96
            boolean r0 = r1.containsAll(r0)
            if (r0 == 0) goto L96
            java.util.ArrayList r0 = r3.f87482f
            java.util.ArrayList r1 = r4.f87482f
            if (r0 != 0) goto L48
            if (r1 == 0) goto L58
        L48:
            if (r0 == 0) goto L96
            if (r1 == 0) goto L96
            boolean r2 = r0.containsAll(r1)
            if (r2 == 0) goto L96
            boolean r0 = r1.containsAll(r0)
            if (r0 == 0) goto L96
        L58:
            ze.e r0 = r3.f87483g
            ze.e r1 = r4.f87483g
            boolean r0 = p283ne.C5537l.a(r0, r1)
            if (r0 == 0) goto L96
            java.lang.Integer r0 = r3.f87484h
            java.lang.Integer r1 = r4.f87484h
            boolean r0 = p283ne.C5537l.a(r0, r1)
            if (r0 == 0) goto L96
            ze.s r0 = r3.f87485j
            ze.s r1 = r4.f87485j
            boolean r0 = p283ne.C5537l.a(r0, r1)
            if (r0 == 0) goto L96
            ze.c r0 = r3.f87486k
            ze.c r1 = r4.f87486k
            boolean r0 = p283ne.C5537l.a(r0, r1)
            if (r0 == 0) goto L96
            ze.d r0 = r3.l
            ze.d r1 = r4.l
            boolean r0 = p283ne.C5537l.a(r0, r1)
            if (r0 == 0) goto L96
            java.lang.String r3 = r3.f87487x
            java.lang.String r4 = r4.f87487x
            boolean r3 = p283ne.C5537l.a(r3, r4)
            if (r3 == 0) goto L96
            r3 = 1
            return r3
        L96:
            r3 = 0
            return r3
    }

    public final int hashCode() {
            r13 = this;
            byte[] r0 = r13.f87479c
            int r0 = java.util.Arrays.hashCode(r0)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
            ze.s r9 = r13.f87485j
            ze.c r10 = r13.f87486k
            ze.m r1 = r13.f87477a
            ze.o r2 = r13.f87478b
            java.util.ArrayList r4 = r13.f87480d
            java.lang.Double r5 = r13.f87481e
            java.util.ArrayList r6 = r13.f87482f
            ze.e r7 = r13.f87483g
            java.lang.Integer r8 = r13.f87484h
            ze.d r11 = r13.l
            java.lang.String r12 = r13.f87487x
            java.lang.Object[] r13 = new java.lang.Object[]{r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12}
            int r13 = java.util.Arrays.hashCode(r13)
            return r13
    }

    public final java.lang.String toString() {
            r12 = this;
            ze.m r0 = r12.f87477a
            java.lang.String r0 = java.lang.String.valueOf(r0)
            ze.o r1 = r12.f87478b
            java.lang.String r1 = java.lang.String.valueOf(r1)
            byte[] r2 = r12.f87479c
            java.lang.String r2 = com.apple.android.music.library3.librarypin.j.e(r2)
            java.util.ArrayList r3 = r12.f87480d
            java.lang.String r3 = java.lang.String.valueOf(r3)
            java.util.ArrayList r4 = r12.f87482f
            java.lang.String r4 = java.lang.String.valueOf(r4)
            ze.e r5 = r12.f87483g
            java.lang.String r5 = java.lang.String.valueOf(r5)
            ze.s r6 = r12.f87485j
            java.lang.String r6 = java.lang.String.valueOf(r6)
            ze.c r7 = r12.f87486k
            java.lang.String r7 = java.lang.String.valueOf(r7)
            ze.d r8 = r12.l
            java.lang.String r8 = java.lang.String.valueOf(r8)
            java.lang.String r9 = "PublicKeyCredentialCreationOptions{\n rp="
            java.lang.String r10 = ", \n user="
            java.lang.String r11 = ", \n challenge="
            java.lang.StringBuilder r0 = A6.m.b(r9, r0, r10, r1, r11)
            java.lang.String r1 = ", \n parameters="
            java.lang.String r9 = ", \n timeoutSeconds="
            G4.A.c(r0, r2, r1, r3, r9)
            java.lang.Double r1 = r12.f87481e
            r0.append(r1)
            java.lang.String r1 = ", \n excludeList="
            r0.append(r1)
            r0.append(r4)
            java.lang.String r1 = ", \n authenticatorSelection="
            r0.append(r1)
            r0.append(r5)
            java.lang.String r1 = ", \n requestId="
            r0.append(r1)
            java.lang.Integer r12 = r12.f87484h
            r0.append(r12)
            java.lang.String r12 = ", \n tokenBinding="
            r0.append(r12)
            r0.append(r6)
            java.lang.String r12 = ", \n attestationConveyancePreference="
            r0.append(r12)
            java.lang.String r12 = ", \n authenticationExtensions="
            java.lang.String r1 = "}"
            java.lang.String r12 = I3.C1283d.e(r0, r7, r12, r8, r1)
            return r12
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r5, int r6) {
            r4 = this;
            r0 = 20293(0x4f45, float:2.8437E-41)
            int r0 = com.google.android.gms.internal.measurement.C4609h0.x(r5, r0)
            r1 = 2
            ze.m r2 = r4.f87477a
            com.google.android.gms.internal.measurement.C4609h0.r(r5, r1, r2, r6)
            r1 = 3
            ze.o r2 = r4.f87478b
            com.google.android.gms.internal.measurement.C4609h0.r(r5, r1, r2, r6)
            r1 = 4
            byte[] r2 = r4.f87479c
            com.google.android.gms.internal.measurement.C4609h0.l(r5, r1, r2)
            r1 = 5
            java.util.ArrayList r2 = r4.f87480d
            com.google.android.gms.internal.measurement.C4609h0.v(r5, r1, r2)
            r1 = 8
            java.lang.Double r2 = r4.f87481e
            if (r2 != 0) goto L25
            goto L30
        L25:
            r3 = 6
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r3, r1)
            double r2 = r2.doubleValue()
            r5.writeDouble(r2)
        L30:
            r2 = 7
            java.util.ArrayList r3 = r4.f87482f
            com.google.android.gms.internal.measurement.C4609h0.v(r5, r2, r3)
            ze.e r2 = r4.f87483g
            com.google.android.gms.internal.measurement.C4609h0.r(r5, r1, r2, r6)
            r1 = 9
            java.lang.Integer r2 = r4.f87484h
            com.google.android.gms.internal.measurement.C4609h0.p(r5, r1, r2)
            r1 = 10
            ze.s r2 = r4.f87485j
            com.google.android.gms.internal.measurement.C4609h0.r(r5, r1, r2, r6)
            ze.c r1 = r4.f87486k
            if (r1 != 0) goto L4f
            r1 = 0
            goto L53
        L4f:
            java.lang.String r1 = r1.toString()
        L53:
            r2 = 11
            com.google.android.gms.internal.measurement.C4609h0.s(r5, r2, r1)
            r1 = 12
            ze.d r2 = r4.l
            com.google.android.gms.internal.measurement.C4609h0.r(r5, r1, r2, r6)
            r1 = 13
            java.lang.String r2 = r4.f87487x
            com.google.android.gms.internal.measurement.C4609h0.s(r5, r1, r2)
            r1 = 14
            android.os.ResultReceiver r4 = r4.f87488y
            com.google.android.gms.internal.measurement.C4609h0.r(r5, r1, r4, r6)
            com.google.android.gms.internal.measurement.C4609h0.y(r5, r0)
            return
    }
}
