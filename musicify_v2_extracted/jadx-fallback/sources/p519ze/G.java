package p519ze;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class G extends p304oe.a {
    public static final android.os.Parcelable.Creator<p519ze.G> CREATOR = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f87450b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[][] f87451a;

    static {
            ze.H r0 = new ze.H
            r0.<init>()
            p519ze.G.CREATOR = r0
            java.lang.String r0 = "WebAuthn PRF\u0000"
            java.nio.charset.Charset r1 = java.nio.charset.StandardCharsets.UTF_8
            byte[] r0 = r0.getBytes(r1)
            p519ze.G.f87450b = r0
            return
    }

    public G(byte[][] r6) {
            r5 = this;
            r5.<init>()
            r0 = 0
            r1 = 1
            if (r6 == 0) goto L9
            r2 = r1
            goto La
        L9:
            r2 = r0
        La:
            p283ne.C5538m.b(r2)
            int r2 = r6.length
            r2 = r2 & r1
            r2 = r2 ^ r1
            if (r1 == r2) goto L14
            r2 = r0
            goto L15
        L14:
            r2 = r1
        L15:
            p283ne.C5538m.b(r2)
            r2 = r0
        L19:
            int r3 = r6.length
            if (r2 >= r3) goto L48
            if (r2 == 0) goto L22
            r3 = r6[r2]
            if (r3 == 0) goto L24
        L22:
            r3 = r1
            goto L25
        L24:
            r3 = r0
        L25:
            p283ne.C5538m.b(r3)
            int r3 = r2 + 1
            r4 = r6[r3]
            if (r4 == 0) goto L30
            r4 = r1
            goto L31
        L30:
            r4 = r0
        L31:
            p283ne.C5538m.b(r4)
            r3 = r6[r3]
            int r3 = r3.length
            r4 = 32
            if (r3 == r4) goto L3f
            r4 = 64
            if (r3 != r4) goto L41
        L3f:
            r3 = r1
            goto L42
        L41:
            r3 = r0
        L42:
            p283ne.C5538m.b(r3)
            int r2 = r2 + 2
            goto L19
        L48:
            r5.f87451a = r6
            return
    }

    public static p519ze.G a0(org.json.JSONObject r4, boolean r5) throws org.json.JSONException {
            java.lang.String r0 = "evalByCredential"
            java.lang.String r1 = "eval"
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            boolean r3 = r4.has(r1)     // Catch: java.lang.IllegalArgumentException -> L76
            if (r3 == 0) goto L2c
            r3 = 0
            r2.add(r3)     // Catch: java.lang.IllegalArgumentException -> L76
            if (r5 == 0) goto L21
            org.json.JSONObject r1 = r4.getJSONObject(r1)     // Catch: java.lang.IllegalArgumentException -> L76
            byte[] r1 = f0(r1)     // Catch: java.lang.IllegalArgumentException -> L76
            r2.add(r1)     // Catch: java.lang.IllegalArgumentException -> L76
            goto L2c
        L21:
            org.json.JSONObject r1 = r4.getJSONObject(r1)     // Catch: java.lang.IllegalArgumentException -> L76
            byte[] r1 = g0(r1)     // Catch: java.lang.IllegalArgumentException -> L76
            r2.add(r1)     // Catch: java.lang.IllegalArgumentException -> L76
        L2c:
            boolean r1 = r4.has(r0)     // Catch: java.lang.IllegalArgumentException -> L76
            if (r1 == 0) goto L67
            org.json.JSONObject r4 = r4.getJSONObject(r0)     // Catch: java.lang.IllegalArgumentException -> L76
            java.util.Iterator r0 = r4.keys()     // Catch: java.lang.IllegalArgumentException -> L76
        L3a:
            boolean r1 = r0.hasNext()     // Catch: java.lang.IllegalArgumentException -> L76
            if (r1 == 0) goto L67
            java.lang.Object r1 = r0.next()     // Catch: java.lang.IllegalArgumentException -> L76
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.IllegalArgumentException -> L76
            byte[] r3 = com.apple.android.music.library3.librarypin.j.d(r1)     // Catch: java.lang.IllegalArgumentException -> L76
            r2.add(r3)     // Catch: java.lang.IllegalArgumentException -> L76
            if (r5 == 0) goto L5b
            org.json.JSONObject r1 = r4.getJSONObject(r1)     // Catch: java.lang.IllegalArgumentException -> L76
            byte[] r1 = f0(r1)     // Catch: java.lang.IllegalArgumentException -> L76
            r2.add(r1)     // Catch: java.lang.IllegalArgumentException -> L76
            goto L3a
        L5b:
            org.json.JSONObject r1 = r4.getJSONObject(r1)     // Catch: java.lang.IllegalArgumentException -> L76
            byte[] r1 = g0(r1)     // Catch: java.lang.IllegalArgumentException -> L76
            r2.add(r1)     // Catch: java.lang.IllegalArgumentException -> L76
            goto L3a
        L67:
            ze.G r4 = new ze.G
            r5 = 0
            byte[][] r5 = new byte[r5][]
            java.lang.Object[] r5 = r2.toArray(r5)
            byte[][] r5 = (byte[][]) r5
            r4.<init>(r5)
            return r4
        L76:
            org.json.JSONException r4 = new org.json.JSONException
            java.lang.String r5 = "invalid base64url value"
            r4.<init>(r5)
            throw r4
    }

    public static org.json.JSONObject b0(byte[] r5) throws org.json.JSONException {
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
            int r1 = r5.length
            java.lang.String r2 = "first"
            r3 = 11
            r4 = 32
            if (r1 != r4) goto L16
            java.lang.String r5 = android.util.Base64.encodeToString(r5, r3)
            r0.put(r2, r5)
            return r0
        L16:
            r1 = 0
            java.lang.String r1 = android.util.Base64.encodeToString(r5, r1, r4, r3)
            r0.put(r2, r1)
            java.lang.String r5 = android.util.Base64.encodeToString(r5, r4, r4, r3)
            java.lang.String r1 = "second"
            r0.put(r1, r5)
            return r0
    }

    public static byte[] d0(byte[] r6) {
            int r0 = Je.C.f9324a
            Je.E r0 = Je.B.f9323a
            boolean r1 = r0.f9330c
            int r2 = r0.f9329b
            java.security.MessageDigest r0 = r0.f9328a
            if (r1 == 0) goto L18
            Je.D r1 = new Je.D     // Catch: java.lang.CloneNotSupportedException -> L18
            java.lang.Object r3 = r0.clone()     // Catch: java.lang.CloneNotSupportedException -> L18
            java.security.MessageDigest r3 = (java.security.MessageDigest) r3     // Catch: java.lang.CloneNotSupportedException -> L18
            r1.<init>(r3, r2)     // Catch: java.lang.CloneNotSupportedException -> L18
            goto L25
        L18:
            Je.D r1 = new Je.D
            java.lang.String r0 = r0.getAlgorithm()
            java.security.MessageDigest r0 = java.security.MessageDigest.getInstance(r0)     // Catch: java.security.NoSuchAlgorithmException -> L87
            r1.<init>(r0, r2)
        L25:
            byte[] r0 = p519ze.G.f87450b
            r0.getClass()
            int r2 = r0.length
            boolean r3 = r1.f9327c
            java.lang.String r4 = "Cannot re-use a Hasher after calling hash() on it"
            if (r3 != 0) goto L81
            java.security.MessageDigest r3 = r1.f9325a
            r5 = 0
            r3.update(r0, r5, r2)
            r6.getClass()
            int r0 = r6.length
            boolean r2 = r1.f9327c
            if (r2 != 0) goto L7b
            r3.update(r6, r5, r0)
            boolean r6 = r1.f9327c
            if (r6 != 0) goto L75
            r6 = 1
            r1.f9327c = r6
            int r6 = r3.getDigestLength()
            int r0 = r1.f9326b
            if (r0 != r6) goto L5d
            byte[] r6 = r3.digest()
            char[] r0 = Je.A.f9322a
            Je.z r0 = new Je.z
            r0.<init>(r6)
            goto L6c
        L5d:
            byte[] r6 = r3.digest()
            byte[] r6 = java.util.Arrays.copyOf(r6, r0)
            char[] r0 = Je.A.f9322a
            Je.z r0 = new Je.z
            r0.<init>(r6)
        L6c:
            byte[] r6 = r0.f9381b
            java.lang.Object r6 = r6.clone()
            byte[] r6 = (byte[]) r6
            return r6
        L75:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            r6.<init>(r4)
            throw r6
        L7b:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            r6.<init>(r4)
            throw r6
        L81:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            r6.<init>(r4)
            throw r6
        L87:
            r6 = move-exception
            java.lang.AssertionError r0 = new java.lang.AssertionError
            r0.<init>(r6)
            throw r0
    }

    public static byte[] f0(org.json.JSONObject r5) throws org.json.JSONException {
            java.lang.String r0 = "first"
            java.lang.String r0 = r5.getString(r0)
            byte[] r0 = com.apple.android.music.library3.librarypin.j.d(r0)
            int r1 = r0.length
            java.lang.String r2 = "hashed PRF value with wrong length"
            r3 = 32
            if (r1 != r3) goto L34
            java.lang.String r1 = "second"
            boolean r4 = r5.has(r1)
            if (r4 != 0) goto L1a
            return r0
        L1a:
            java.lang.String r5 = r5.getString(r1)
            byte[] r5 = com.apple.android.music.library3.librarypin.j.d(r5)
            int r1 = r5.length
            if (r1 != r3) goto L2e
            byte[][] r5 = new byte[][]{r0, r5}
            byte[] r5 = com.apple.android.music.library3.X0.k(r5)
            return r5
        L2e:
            org.json.JSONException r5 = new org.json.JSONException
            r5.<init>(r2)
            throw r5
        L34:
            org.json.JSONException r5 = new org.json.JSONException
            r5.<init>(r2)
            throw r5
    }

    public static byte[] g0(org.json.JSONObject r3) throws org.json.JSONException {
            java.lang.String r0 = "first"
            java.lang.String r0 = r3.getString(r0)
            byte[] r0 = com.apple.android.music.library3.librarypin.j.d(r0)
            byte[] r0 = d0(r0)
            java.lang.String r1 = "second"
            boolean r2 = r3.has(r1)
            if (r2 != 0) goto L17
            return r0
        L17:
            java.lang.String r3 = r3.getString(r1)
            byte[] r3 = com.apple.android.music.library3.librarypin.j.d(r3)
            byte[] r3 = d0(r3)
            byte[][] r3 = new byte[][]{r0, r3}
            byte[] r3 = com.apple.android.music.library3.X0.k(r3)
            return r3
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof p519ze.G
            if (r0 != 0) goto L6
            r1 = 0
            return r1
        L6:
            ze.G r2 = (p519ze.G) r2
            byte[][] r1 = r1.f87451a
            byte[][] r2 = r2.f87451a
            boolean r1 = java.util.Arrays.deepEquals(r1, r2)
            return r1
    }

    public final int hashCode() {
            r4 = this;
            byte[][] r4 = r4.f87451a
            int r0 = r4.length
            r1 = 0
            r2 = r1
        L5:
            if (r1 >= r0) goto L17
            r3 = r4[r1]
            if (r3 == 0) goto L14
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            int r3 = java.util.Arrays.hashCode(r3)
            r2 = r2 ^ r3
        L14:
            int r1 = r1 + 1
            goto L5
        L17:
            return r2
    }

    public final java.lang.String toString() {
            r6 = this;
            java.lang.String r0 = "}"
            byte[][] r6 = r6.f87451a
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: org.json.JSONException -> L20
            r1.<init>()     // Catch: org.json.JSONException -> L20
            r2 = 0
            r3 = 0
        Lb:
            int r4 = r6.length     // Catch: org.json.JSONException -> L20
            if (r2 >= r4) goto L42
            r4 = r6[r2]     // Catch: org.json.JSONException -> L20
            if (r4 != 0) goto L22
            java.lang.String r4 = "eval"
            int r5 = r2 + 1
            r5 = r6[r5]     // Catch: org.json.JSONException -> L20
            org.json.JSONObject r5 = b0(r5)     // Catch: org.json.JSONException -> L20
            r1.put(r4, r5)     // Catch: org.json.JSONException -> L20
            goto L3f
        L20:
            r6 = move-exception
            goto L5b
        L22:
            if (r3 != 0) goto L2e
            org.json.JSONObject r3 = new org.json.JSONObject     // Catch: org.json.JSONException -> L20
            r3.<init>()     // Catch: org.json.JSONException -> L20
            java.lang.String r4 = "evalByCredential"
            r1.put(r4, r3)     // Catch: org.json.JSONException -> L20
        L2e:
            r4 = r6[r2]     // Catch: org.json.JSONException -> L20
            java.lang.String r4 = com.apple.android.music.library3.librarypin.j.e(r4)     // Catch: org.json.JSONException -> L20
            int r5 = r2 + 1
            r5 = r6[r5]     // Catch: org.json.JSONException -> L20
            org.json.JSONObject r5 = b0(r5)     // Catch: org.json.JSONException -> L20
            r3.put(r4, r5)     // Catch: org.json.JSONException -> L20
        L3f:
            int r2 = r2 + 2
            goto Lb
        L42:
            java.lang.String r6 = r1.toString()     // Catch: org.json.JSONException -> L20
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: org.json.JSONException -> L20
            r1.<init>()     // Catch: org.json.JSONException -> L20
            java.lang.String r2 = "PrfExtension{"
            r1.append(r2)     // Catch: org.json.JSONException -> L20
            r1.append(r6)     // Catch: org.json.JSONException -> L20
            r1.append(r0)     // Catch: org.json.JSONException -> L20
            java.lang.String r6 = r1.toString()     // Catch: org.json.JSONException -> L20
            return r6
        L5b:
            java.lang.String r6 = r6.getMessage()
            java.lang.String r1 = "PrfExtension{Exception:"
            java.lang.String r6 = F9.j.c(r1, r6, r0)
            return r6
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r5, int r6) {
            r4 = this;
            r6 = 20293(0x4f45, float:2.8437E-41)
            int r6 = com.google.android.gms.internal.measurement.C4609h0.x(r5, r6)
            byte[][] r4 = r4.f87451a
            if (r4 != 0) goto Lb
            goto L22
        Lb:
            r0 = 1
            int r0 = com.google.android.gms.internal.measurement.C4609h0.x(r5, r0)
            int r1 = r4.length
            r5.writeInt(r1)
            r2 = 0
        L15:
            if (r2 >= r1) goto L1f
            r3 = r4[r2]
            r5.writeByteArray(r3)
            int r2 = r2 + 1
            goto L15
        L1f:
            com.google.android.gms.internal.measurement.C4609h0.y(r5, r0)
        L22:
            com.google.android.gms.internal.measurement.C4609h0.y(r5, r6)
            return
    }
}
