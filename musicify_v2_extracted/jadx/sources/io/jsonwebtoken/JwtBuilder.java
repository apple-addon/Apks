package io.jsonwebtoken;

import java.security.Key;
import java.util.Date;
import java.util.Map;
import p307oh.a;
import p307oh.b;
import p307oh.c;
import p307oh.e;
import p307oh.h;
import p406th.g;
import p406th.n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface JwtBuilder extends b<JwtBuilder> {
    JwtBuilder addClaims(Map<String, Object> map);

    JwtBuilder base64UrlEncodeWith(g<byte[], String> gVar);

    JwtBuilder claim(String str, Object obj);

    String compact();

    JwtBuilder compressWith(c cVar);

    JwtBuilder serializeToJsonWith(n<Map<String, ?>> nVar);

    JwtBuilder setAudience(String str);

    /* JADX INFO: renamed from: setAudience, reason: collision with other method in class */
    /* synthetic */ b mo563setAudience(String str);

    JwtBuilder setClaims(Map<String, ?> map);

    JwtBuilder setClaims(a aVar);

    JwtBuilder setExpiration(Date date);

    /* JADX INFO: renamed from: setExpiration, reason: collision with other method in class */
    /* synthetic */ b mo564setExpiration(Date date);

    JwtBuilder setHeader(Map<String, Object> map);

    JwtBuilder setHeader(e eVar);

    JwtBuilder setHeaderParam(String str, Object obj);

    JwtBuilder setHeaderParams(Map<String, Object> map);

    JwtBuilder setId(String str);

    /* JADX INFO: renamed from: setId, reason: collision with other method in class */
    /* synthetic */ b mo565setId(String str);

    JwtBuilder setIssuedAt(Date date);

    /* JADX INFO: renamed from: setIssuedAt, reason: collision with other method in class */
    /* synthetic */ b mo566setIssuedAt(Date date);

    JwtBuilder setIssuer(String str);

    /* JADX INFO: renamed from: setIssuer, reason: collision with other method in class */
    /* synthetic */ b mo567setIssuer(String str);

    JwtBuilder setNotBefore(Date date);

    /* JADX INFO: renamed from: setNotBefore, reason: collision with other method in class */
    /* synthetic */ b mo568setNotBefore(Date date);

    JwtBuilder setPayload(String str);

    JwtBuilder setSubject(String str);

    /* JADX INFO: renamed from: setSubject, reason: collision with other method in class */
    /* synthetic */ b mo569setSubject(String str);

    JwtBuilder signWith(Key key) throws p463wh.a;

    JwtBuilder signWith(Key key, h hVar) throws p463wh.a;

    @Deprecated
    JwtBuilder signWith(h hVar, String str) throws p463wh.a;

    @Deprecated
    JwtBuilder signWith(h hVar, Key key) throws p463wh.a;

    @Deprecated
    JwtBuilder signWith(h hVar, byte[] bArr) throws p463wh.a;
}
