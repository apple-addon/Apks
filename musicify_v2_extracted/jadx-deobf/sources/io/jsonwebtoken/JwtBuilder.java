package io.jsonwebtoken;

import java.security.Key;
import java.util.Date;
import java.util.Map;
import p802oh.EnumC21221h;
import p802oh.InterfaceC21214a;
import p802oh.InterfaceC21215b;
import p802oh.InterfaceC21216c;
import p802oh.InterfaceC21218e;
import p936wh.C24706a;
import th.InterfaceC23349g;
import th.InterfaceC23356n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface JwtBuilder extends InterfaceC21215b<JwtBuilder> {
    JwtBuilder addClaims(Map<String, Object> map);

    JwtBuilder base64UrlEncodeWith(InterfaceC23349g<byte[], String> interfaceC23349g);

    JwtBuilder claim(String str, Object obj);

    String compact();

    JwtBuilder compressWith(InterfaceC21216c interfaceC21216c);

    JwtBuilder serializeToJsonWith(InterfaceC23356n<Map<String, ?>> interfaceC23356n);

    JwtBuilder setAudience(String str);

    /* JADX INFO: renamed from: setAudience, reason: collision with other method in class */
    /* synthetic */ InterfaceC21215b mo32865setAudience(String str);

    JwtBuilder setClaims(Map<String, ?> map);

    JwtBuilder setClaims(InterfaceC21214a interfaceC21214a);

    JwtBuilder setExpiration(Date date);

    /* JADX INFO: renamed from: setExpiration, reason: collision with other method in class */
    /* synthetic */ InterfaceC21215b mo32866setExpiration(Date date);

    JwtBuilder setHeader(Map<String, Object> map);

    JwtBuilder setHeader(InterfaceC21218e interfaceC21218e);

    JwtBuilder setHeaderParam(String str, Object obj);

    JwtBuilder setHeaderParams(Map<String, Object> map);

    JwtBuilder setId(String str);

    /* JADX INFO: renamed from: setId, reason: collision with other method in class */
    /* synthetic */ InterfaceC21215b mo32867setId(String str);

    JwtBuilder setIssuedAt(Date date);

    /* JADX INFO: renamed from: setIssuedAt, reason: collision with other method in class */
    /* synthetic */ InterfaceC21215b mo32868setIssuedAt(Date date);

    JwtBuilder setIssuer(String str);

    /* JADX INFO: renamed from: setIssuer, reason: collision with other method in class */
    /* synthetic */ InterfaceC21215b mo32869setIssuer(String str);

    JwtBuilder setNotBefore(Date date);

    /* JADX INFO: renamed from: setNotBefore, reason: collision with other method in class */
    /* synthetic */ InterfaceC21215b mo32870setNotBefore(Date date);

    JwtBuilder setPayload(String str);

    JwtBuilder setSubject(String str);

    /* JADX INFO: renamed from: setSubject, reason: collision with other method in class */
    /* synthetic */ InterfaceC21215b mo32871setSubject(String str);

    JwtBuilder signWith(Key key) throws C24706a;

    JwtBuilder signWith(Key key, EnumC21221h enumC21221h) throws C24706a;

    @Deprecated
    JwtBuilder signWith(EnumC21221h enumC21221h, String str) throws C24706a;

    @Deprecated
    JwtBuilder signWith(EnumC21221h enumC21221h, Key key) throws C24706a;

    @Deprecated
    JwtBuilder signWith(EnumC21221h enumC21221h, byte[] bArr) throws C24706a;
}
