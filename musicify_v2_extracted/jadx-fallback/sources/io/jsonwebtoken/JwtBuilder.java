package io.jsonwebtoken;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface JwtBuilder extends p307oh.b<io.jsonwebtoken.JwtBuilder> {
    io.jsonwebtoken.JwtBuilder addClaims(java.util.Map<java.lang.String, java.lang.Object> r1);

    io.jsonwebtoken.JwtBuilder base64UrlEncodeWith(p406th.g<byte[], java.lang.String> r1);

    io.jsonwebtoken.JwtBuilder claim(java.lang.String r1, java.lang.Object r2);

    java.lang.String compact();

    io.jsonwebtoken.JwtBuilder compressWith(p307oh.c r1);

    io.jsonwebtoken.JwtBuilder serializeToJsonWith(p406th.n<java.util.Map<java.lang.String, ?>> r1);

    io.jsonwebtoken.JwtBuilder setAudience(java.lang.String r1);

    /* JADX INFO: renamed from: setAudience, reason: collision with other method in class */
    /* synthetic */ p307oh.b mo563setAudience(java.lang.String r1);

    io.jsonwebtoken.JwtBuilder setClaims(java.util.Map<java.lang.String, ?> r1);

    io.jsonwebtoken.JwtBuilder setClaims(p307oh.a r1);

    io.jsonwebtoken.JwtBuilder setExpiration(java.util.Date r1);

    /* JADX INFO: renamed from: setExpiration, reason: collision with other method in class */
    /* synthetic */ p307oh.b mo564setExpiration(java.util.Date r1);

    io.jsonwebtoken.JwtBuilder setHeader(java.util.Map<java.lang.String, java.lang.Object> r1);

    io.jsonwebtoken.JwtBuilder setHeader(p307oh.e r1);

    io.jsonwebtoken.JwtBuilder setHeaderParam(java.lang.String r1, java.lang.Object r2);

    io.jsonwebtoken.JwtBuilder setHeaderParams(java.util.Map<java.lang.String, java.lang.Object> r1);

    io.jsonwebtoken.JwtBuilder setId(java.lang.String r1);

    /* JADX INFO: renamed from: setId, reason: collision with other method in class */
    /* synthetic */ p307oh.b mo565setId(java.lang.String r1);

    io.jsonwebtoken.JwtBuilder setIssuedAt(java.util.Date r1);

    /* JADX INFO: renamed from: setIssuedAt, reason: collision with other method in class */
    /* synthetic */ p307oh.b mo566setIssuedAt(java.util.Date r1);

    io.jsonwebtoken.JwtBuilder setIssuer(java.lang.String r1);

    /* JADX INFO: renamed from: setIssuer, reason: collision with other method in class */
    /* synthetic */ p307oh.b mo567setIssuer(java.lang.String r1);

    io.jsonwebtoken.JwtBuilder setNotBefore(java.util.Date r1);

    /* JADX INFO: renamed from: setNotBefore, reason: collision with other method in class */
    /* synthetic */ p307oh.b mo568setNotBefore(java.util.Date r1);

    io.jsonwebtoken.JwtBuilder setPayload(java.lang.String r1);

    io.jsonwebtoken.JwtBuilder setSubject(java.lang.String r1);

    /* JADX INFO: renamed from: setSubject, reason: collision with other method in class */
    /* synthetic */ p307oh.b mo569setSubject(java.lang.String r1);

    io.jsonwebtoken.JwtBuilder signWith(java.security.Key r1) throws p463wh.a;

    io.jsonwebtoken.JwtBuilder signWith(java.security.Key r1, p307oh.h r2) throws p463wh.a;

    @java.lang.Deprecated
    io.jsonwebtoken.JwtBuilder signWith(p307oh.h r1, java.lang.String r2) throws p463wh.a;

    @java.lang.Deprecated
    io.jsonwebtoken.JwtBuilder signWith(p307oh.h r1, java.security.Key r2) throws p463wh.a;

    @java.lang.Deprecated
    io.jsonwebtoken.JwtBuilder signWith(p307oh.h r1, byte[] r2) throws p463wh.a;
}
