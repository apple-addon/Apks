package io.jsonwebtoken.impl;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class DefaultJwtBuilder implements io.jsonwebtoken.JwtBuilder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p307oh.e f59934a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p307oh.a f59935b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.lang.String f59936c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p307oh.h f59937d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public java.security.Key f59938e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public p406th.n<java.util.Map<java.lang.String, ?>> f59939f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public p406th.g<byte[], java.lang.String> f59940g;

    public DefaultJwtBuilder() {
            r1 = this;
            r1.<init>()
            th.k r0 = p406th.h.f76294a
            r1.f59940g = r0
            return
    }

    public final p307oh.a a() {
            r1 = this;
            oh.a r0 = r1.f59935b
            if (r0 != 0) goto Lb
            ph.a r0 = new ph.a
            r0.<init>()
            r1.f59935b = r0
        Lb:
            oh.a r1 = r1.f59935b
            return r1
    }

    @Override // io.jsonwebtoken.JwtBuilder
    public final io.jsonwebtoken.JwtBuilder addClaims(java.util.Map<java.lang.String, java.lang.Object> r2) {
            r1 = this;
            oh.a r0 = r1.a()
            r0.putAll(r2)
            return r1
    }

    @Override // io.jsonwebtoken.JwtBuilder
    public final io.jsonwebtoken.JwtBuilder base64UrlEncodeWith(p406th.g<byte[], java.lang.String> r2) {
            r1 = this;
            java.lang.String r0 = "base64UrlEncoder cannot be null."
            E1.M.n(r2, r0)
            r1.f59940g = r2
            return r1
    }

    @Override // io.jsonwebtoken.JwtBuilder
    public final io.jsonwebtoken.JwtBuilder claim(java.lang.String r2, java.lang.Object r3) {
            r1 = this;
            boolean r0 = p444vh.c.a(r2)
            if (r0 == 0) goto L1e
            oh.a r0 = r1.f59935b
            if (r0 != 0) goto L14
            if (r3 == 0) goto L13
            oh.a r0 = r1.a()
            r0.put(r2, r3)
        L13:
            return r1
        L14:
            if (r3 != 0) goto L1a
            r0.remove(r2)
            return r1
        L1a:
            r0.put(r2, r3)
            return r1
        L1e:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "Claim property name cannot be null or empty."
            r1.<init>(r2)
            throw r1
    }

    @Override // io.jsonwebtoken.JwtBuilder
    public final java.lang.String compact() {
            r5 = this;
            th.n<java.util.Map<java.lang.String, ?>> r0 = r5.f59939f
            if (r0 != 0) goto L18
            java.lang.Object r0 = p386sh.a.a()     // Catch: p386sh.b -> Ld
            th.n r0 = (p406th.n) r0
            r5.f59939f = r0
            goto L18
        Ld:
            r5 = move-exception
            vh.d r0 = new vh.d
            java.lang.String r1 = r5.getMessage()
            r0.<init>(r1, r5)
            throw r0
        L18:
            java.lang.String r0 = r5.f59936c
            if (r0 != 0) goto L2a
            oh.a r0 = r5.f59935b
            if (r0 == 0) goto L26
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L2a
        L26:
            java.lang.String r0 = ""
            r5.f59936c = r0
        L2a:
            java.lang.String r0 = r5.f59936c
            if (r0 == 0) goto L41
            oh.a r0 = r5.f59935b
            if (r0 == 0) goto L41
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L39
            goto L41
        L39:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "Both 'payload' and 'claims' cannot both be specified. Choose either one."
            r5.<init>(r0)
            throw r5
        L41:
            oh.e r0 = r5.f59934a
            if (r0 != 0) goto L4c
            ph.b r0 = new ph.b
            r0.<init>()
            r5.f59934a = r0
        L4c:
            oh.e r0 = r5.f59934a
            boolean r1 = r0 instanceof p307oh.f
            if (r1 == 0) goto L55
            oh.f r0 = (p307oh.f) r0
            goto L5b
        L55:
            ph.c r1 = new ph.c
            r1.<init>(r0)
            r0 = r1
        L5b:
            java.security.Key r1 = r5.f59938e
            if (r1 == 0) goto L69
            oh.h r1 = r5.f59937d
            java.lang.String r1 = r1.o()
            r0.e(r1)
            goto L72
        L69:
            oh.h r1 = p307oh.h.NONE
            java.lang.String r1 = r1.o()
            r0.e(r1)
        L72:
            E1.M.l(r0)
            E1.M.l(r0)     // Catch: p406th.m -> L115
            th.n<java.util.Map<java.lang.String, ?>> r1 = r5.f59939f     // Catch: p406th.m -> L115
            byte[] r0 = r1.serialize(r0)     // Catch: p406th.m -> L115
            th.g<byte[], java.lang.String> r1 = r5.f59940g
            java.lang.Object r0 = r1.a(r0)
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r1 = r5.f59936c     // Catch: p406th.m -> Lfc
            if (r1 == 0) goto L91
            java.nio.charset.Charset r2 = p444vh.c.f77885a     // Catch: p406th.m -> Lfc
            byte[] r1 = r1.getBytes(r2)     // Catch: p406th.m -> Lfc
            goto L9c
        L91:
            oh.a r1 = r5.f59935b     // Catch: p406th.m -> Lfc
            E1.M.l(r1)     // Catch: p406th.m -> Lfc
            th.n<java.util.Map<java.lang.String, ?>> r2 = r5.f59939f     // Catch: p406th.m -> Lfc
            byte[] r1 = r2.serialize(r1)     // Catch: p406th.m -> Lfc
        L9c:
            th.g<byte[], java.lang.String> r2 = r5.f59940g
            java.lang.Object r1 = r2.a(r1)
            java.lang.String r1 = (java.lang.String) r1
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r0)
            r0 = 46
            r2.append(r0)
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            java.security.Key r2 = r5.f59938e
            if (r2 == 0) goto Lec
            oh.h r3 = r5.f59937d
            rh.a r4 = new rh.a
            th.g<byte[], java.lang.String> r5 = r5.f59940g
            r4.<init>(r3, r2, r5)
            java.nio.charset.Charset r5 = p367rh.a.f75140c
            byte[] r5 = r1.getBytes(r5)
            rh.g r2 = r4.f75141a
            byte[] r5 = r2.a(r5)
            th.g<byte[], java.lang.String> r2 = r4.f75142b
            java.lang.Object r5 = r2.a(r5)
            java.lang.String r5 = (java.lang.String) r5
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r1)
            r2.append(r0)
            r2.append(r5)
            java.lang.String r5 = r2.toString()
            return r5
        Lec:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r1)
            r5.append(r0)
            java.lang.String r5 = r5.toString()
            return r5
        Lfc:
            r5 = move-exception
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Unable to serialize claims object to json: "
            r1.<init>(r2)
            java.lang.String r2 = r5.getMessage()
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1, r5)
            throw r0
        L115:
            r5 = move-exception
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Unable to serialize header to json."
            r0.<init>(r1, r5)
            throw r0
    }

    @Override // io.jsonwebtoken.JwtBuilder
    public final io.jsonwebtoken.JwtBuilder compressWith(p307oh.c r2) {
            r1 = this;
            java.lang.String r0 = "compressionCodec cannot be null"
            E1.M.n(r2, r0)
            return r1
    }

    @Override // io.jsonwebtoken.JwtBuilder
    public final io.jsonwebtoken.JwtBuilder serializeToJsonWith(p406th.n<java.util.Map<java.lang.String, ?>> r2) {
            r1 = this;
            java.lang.String r0 = "Serializer cannot be null."
            E1.M.n(r2, r0)
            r1.f59939f = r2
            return r1
    }

    @Override // io.jsonwebtoken.JwtBuilder
    public final io.jsonwebtoken.JwtBuilder setAudience(java.lang.String r3) {
            r2 = this;
            boolean r0 = p444vh.c.a(r3)
            java.lang.String r1 = "aud"
            if (r0 == 0) goto L12
            oh.a r0 = r2.a()
            ph.a r0 = (p327ph.a) r0
            r0.c(r1, r3)
            return r2
        L12:
            oh.a r0 = r2.f59935b
            if (r0 == 0) goto L1b
            ph.a r0 = (p327ph.a) r0
            r0.c(r1, r3)
        L1b:
            return r2
    }

    @Override // io.jsonwebtoken.JwtBuilder
    /* JADX INFO: renamed from: setAudience */
    public final /* bridge */ /* synthetic */ p307oh.b mo563setAudience(java.lang.String r1) {
            r0 = this;
            r0.setAudience(r1)
            return r0
    }

    @Override // io.jsonwebtoken.JwtBuilder
    public final io.jsonwebtoken.JwtBuilder setClaims(java.util.Map<java.lang.String, ?> r2) {
            r1 = this;
            ph.a r0 = new ph.a
            r0.<init>(r2)
            r1.f59935b = r0
            return r1
    }

    @Override // io.jsonwebtoken.JwtBuilder
    public final io.jsonwebtoken.JwtBuilder setClaims(p307oh.a r1) {
            r0 = this;
            r0.f59935b = r1
            return r0
    }

    @Override // io.jsonwebtoken.JwtBuilder
    public final io.jsonwebtoken.JwtBuilder setExpiration(java.util.Date r3) {
            r2 = this;
            java.lang.String r0 = "exp"
            if (r3 == 0) goto Le
            oh.a r1 = r2.a()
            ph.a r1 = (p327ph.a) r1
            r1.b(r0, r3)
            return r2
        Le:
            oh.a r1 = r2.f59935b
            if (r1 == 0) goto L17
            ph.a r1 = (p327ph.a) r1
            r1.b(r0, r3)
        L17:
            return r2
    }

    @Override // io.jsonwebtoken.JwtBuilder
    /* JADX INFO: renamed from: setExpiration */
    public final /* bridge */ /* synthetic */ p307oh.b mo564setExpiration(java.util.Date r1) {
            r0 = this;
            r0.setExpiration(r1)
            return r0
    }

    @Override // io.jsonwebtoken.JwtBuilder
    public final io.jsonwebtoken.JwtBuilder setHeader(java.util.Map<java.lang.String, java.lang.Object> r2) {
            r1 = this;
            ph.b r0 = new ph.b
            r0.<init>(r2)
            r1.f59934a = r0
            return r1
    }

    @Override // io.jsonwebtoken.JwtBuilder
    public final io.jsonwebtoken.JwtBuilder setHeader(p307oh.e r1) {
            r0 = this;
            r0.f59934a = r1
            return r0
    }

    @Override // io.jsonwebtoken.JwtBuilder
    public final io.jsonwebtoken.JwtBuilder setHeaderParam(java.lang.String r2, java.lang.Object r3) {
            r1 = this;
            oh.e r0 = r1.f59934a
            if (r0 != 0) goto Lb
            ph.b r0 = new ph.b
            r0.<init>()
            r1.f59934a = r0
        Lb:
            oh.e r0 = r1.f59934a
            r0.put(r2, r3)
            return r1
    }

    @Override // io.jsonwebtoken.JwtBuilder
    public final io.jsonwebtoken.JwtBuilder setHeaderParams(java.util.Map<java.lang.String, java.lang.Object> r4) {
            r3 = this;
            if (r4 == 0) goto L36
            boolean r0 = r4.isEmpty()
            if (r0 == 0) goto L9
            goto L36
        L9:
            oh.e r0 = r3.f59934a
            if (r0 != 0) goto L14
            ph.b r0 = new ph.b
            r0.<init>()
            r3.f59934a = r0
        L14:
            oh.e r0 = r3.f59934a
            java.util.Set r4 = r4.entrySet()
            java.util.Iterator r4 = r4.iterator()
        L1e:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L36
            java.lang.Object r1 = r4.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getKey()
            java.lang.Object r1 = r1.getValue()
            r0.put(r2, r1)
            goto L1e
        L36:
            return r3
    }

    @Override // io.jsonwebtoken.JwtBuilder
    public final io.jsonwebtoken.JwtBuilder setId(java.lang.String r3) {
            r2 = this;
            boolean r0 = p444vh.c.a(r3)
            java.lang.String r1 = "jti"
            if (r0 == 0) goto L12
            oh.a r0 = r2.a()
            ph.a r0 = (p327ph.a) r0
            r0.c(r1, r3)
            return r2
        L12:
            oh.a r0 = r2.f59935b
            if (r0 == 0) goto L1b
            ph.a r0 = (p327ph.a) r0
            r0.c(r1, r3)
        L1b:
            return r2
    }

    @Override // io.jsonwebtoken.JwtBuilder
    /* JADX INFO: renamed from: setId */
    public final /* bridge */ /* synthetic */ p307oh.b mo565setId(java.lang.String r1) {
            r0 = this;
            r0.setId(r1)
            return r0
    }

    @Override // io.jsonwebtoken.JwtBuilder
    public final io.jsonwebtoken.JwtBuilder setIssuedAt(java.util.Date r3) {
            r2 = this;
            java.lang.String r0 = "iat"
            if (r3 == 0) goto Le
            oh.a r1 = r2.a()
            ph.a r1 = (p327ph.a) r1
            r1.b(r0, r3)
            return r2
        Le:
            oh.a r1 = r2.f59935b
            if (r1 == 0) goto L17
            ph.a r1 = (p327ph.a) r1
            r1.b(r0, r3)
        L17:
            return r2
    }

    @Override // io.jsonwebtoken.JwtBuilder
    /* JADX INFO: renamed from: setIssuedAt */
    public final /* bridge */ /* synthetic */ p307oh.b mo566setIssuedAt(java.util.Date r1) {
            r0 = this;
            r0.setIssuedAt(r1)
            return r0
    }

    @Override // io.jsonwebtoken.JwtBuilder
    public final io.jsonwebtoken.JwtBuilder setIssuer(java.lang.String r3) {
            r2 = this;
            boolean r0 = p444vh.c.a(r3)
            java.lang.String r1 = "iss"
            if (r0 == 0) goto L12
            oh.a r0 = r2.a()
            ph.a r0 = (p327ph.a) r0
            r0.c(r1, r3)
            return r2
        L12:
            oh.a r0 = r2.f59935b
            if (r0 == 0) goto L1b
            ph.a r0 = (p327ph.a) r0
            r0.c(r1, r3)
        L1b:
            return r2
    }

    @Override // io.jsonwebtoken.JwtBuilder
    /* JADX INFO: renamed from: setIssuer */
    public final /* bridge */ /* synthetic */ p307oh.b mo567setIssuer(java.lang.String r1) {
            r0 = this;
            r0.setIssuer(r1)
            return r0
    }

    @Override // io.jsonwebtoken.JwtBuilder
    public final io.jsonwebtoken.JwtBuilder setNotBefore(java.util.Date r3) {
            r2 = this;
            java.lang.String r0 = "nbf"
            if (r3 == 0) goto Le
            oh.a r1 = r2.a()
            ph.a r1 = (p327ph.a) r1
            r1.b(r0, r3)
            return r2
        Le:
            oh.a r1 = r2.f59935b
            if (r1 == 0) goto L17
            ph.a r1 = (p327ph.a) r1
            r1.b(r0, r3)
        L17:
            return r2
    }

    @Override // io.jsonwebtoken.JwtBuilder
    /* JADX INFO: renamed from: setNotBefore */
    public final /* bridge */ /* synthetic */ p307oh.b mo568setNotBefore(java.util.Date r1) {
            r0 = this;
            r0.setNotBefore(r1)
            return r0
    }

    @Override // io.jsonwebtoken.JwtBuilder
    public final io.jsonwebtoken.JwtBuilder setPayload(java.lang.String r1) {
            r0 = this;
            r0.f59936c = r1
            return r0
    }

    @Override // io.jsonwebtoken.JwtBuilder
    public final io.jsonwebtoken.JwtBuilder setSubject(java.lang.String r3) {
            r2 = this;
            boolean r0 = p444vh.c.a(r3)
            java.lang.String r1 = "sub"
            if (r0 == 0) goto L12
            oh.a r0 = r2.a()
            ph.a r0 = (p327ph.a) r0
            r0.c(r1, r3)
            return r2
        L12:
            oh.a r0 = r2.f59935b
            if (r0 == 0) goto L1b
            ph.a r0 = (p327ph.a) r0
            r0.c(r1, r3)
        L1b:
            return r2
    }

    @Override // io.jsonwebtoken.JwtBuilder
    /* JADX INFO: renamed from: setSubject */
    public final /* bridge */ /* synthetic */ p307oh.b mo569setSubject(java.lang.String r1) {
            r0 = this;
            r0.setSubject(r1)
            return r0
    }

    @Override // io.jsonwebtoken.JwtBuilder
    public final io.jsonwebtoken.JwtBuilder signWith(java.security.Key r2) throws p463wh.a {
            r1 = this;
            java.lang.String r0 = "Key argument cannot be null."
            E1.M.n(r2, r0)
            oh.h r0 = p307oh.h.e(r2)
            r1.signWith(r2, r0)
            return r1
    }

    @Override // io.jsonwebtoken.JwtBuilder
    public final io.jsonwebtoken.JwtBuilder signWith(java.security.Key r2, p307oh.h r3) throws p463wh.a {
            r1 = this;
            java.lang.String r0 = "Key argument cannot be null."
            E1.M.n(r2, r0)
            java.lang.String r0 = "SignatureAlgorithm cannot be null."
            E1.M.n(r3, r0)
            r3.a(r2)
            r1.f59937d = r3
            r1.f59938e = r2
            return r1
    }

    @Override // io.jsonwebtoken.JwtBuilder
    public final io.jsonwebtoken.JwtBuilder signWith(p307oh.h r3, java.lang.String r4) throws p463wh.a {
            r2 = this;
            boolean r0 = p444vh.c.a(r4)
            if (r0 == 0) goto L40
            boolean r0 = r3.q()
            java.lang.String r1 = "Base64-encoded key bytes may only be specified for HMAC signatures.  If using RSA or Elliptic Curve, use the signWith(SignatureAlgorithm, Key) method instead."
            E1.M.m(r1, r0)
            th.j r0 = p406th.e.f76293a
            r0.getClass()
            java.lang.String r1 = "Decode argument cannot be null."
            E1.M.n(r4, r1)
            th.b r0 = r0.f76295a     // Catch: java.lang.Exception -> L25 p406th.f -> L3e
            java.lang.Object r4 = r0.c(r4)     // Catch: java.lang.Exception -> L25 p406th.f -> L3e
            byte[] r4 = (byte[]) r4
            r2.signWith(r3, r4)
            return r2
        L25:
            r2 = move-exception
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "Unable to decode input: "
            r3.<init>(r4)
            java.lang.String r4 = r2.getMessage()
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            th.f r4 = new th.f
            r4.<init>(r3, r2)
            throw r4
        L3e:
            r2 = move-exception
            throw r2
        L40:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "base64-encoded secret key cannot be null or empty."
            r2.<init>(r3)
            throw r2
    }

    @Override // io.jsonwebtoken.JwtBuilder
    public final io.jsonwebtoken.JwtBuilder signWith(p307oh.h r1, java.security.Key r2) {
            r0 = this;
            r0.signWith(r2, r1)
            return r0
    }

    @Override // io.jsonwebtoken.JwtBuilder
    public final io.jsonwebtoken.JwtBuilder signWith(p307oh.h r3, byte[] r4) throws p463wh.a {
            r2 = this;
            java.lang.String r0 = "SignatureAlgorithm cannot be null."
            E1.M.n(r3, r0)
            if (r4 == 0) goto L20
            int r0 = r4.length
            if (r0 == 0) goto L20
            boolean r0 = r3.q()
            java.lang.String r1 = "Key bytes may only be specified for HMAC signatures.  If using RSA or Elliptic Curve, use the signWith(SignatureAlgorithm, Key) method instead."
            E1.M.m(r1, r0)
            javax.crypto.spec.SecretKeySpec r0 = new javax.crypto.spec.SecretKeySpec
            java.lang.String r1 = r3.n()
            r0.<init>(r4, r1)
            r2.signWith(r0, r3)
            return r2
        L20:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "secret key byte array cannot be null or empty."
            r2.<init>(r3)
            throw r2
    }
}
