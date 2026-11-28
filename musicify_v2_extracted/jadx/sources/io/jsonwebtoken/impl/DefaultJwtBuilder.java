package io.jsonwebtoken.impl;

import E1.M;
import io.jsonwebtoken.JwtBuilder;
import java.security.Key;
import java.util.Date;
import java.util.Map;
import javax.crypto.spec.SecretKeySpec;
import p307oh.a;
import p307oh.e;
import p307oh.f;
import p307oh.h;
import p386sh.b;
import p406th.g;
import p406th.j;
import p406th.m;
import p406th.n;
import p444vh.c;
import p444vh.d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class DefaultJwtBuilder implements JwtBuilder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public e f59934a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public a f59935b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f59936c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public h f59937d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Key f59938e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public n<Map<String, ?>> f59939f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public g<byte[], String> f59940g = p406th.h.f76294a;

    public final a a() {
        if (this.f59935b == null) {
            this.f59935b = new p327ph.a();
        }
        return this.f59935b;
    }

    @Override // io.jsonwebtoken.JwtBuilder
    public final JwtBuilder addClaims(Map<String, Object> map) {
        a().putAll(map);
        return this;
    }

    @Override // io.jsonwebtoken.JwtBuilder
    public final JwtBuilder base64UrlEncodeWith(g<byte[], String> gVar) {
        M.n(gVar, "base64UrlEncoder cannot be null.");
        this.f59940g = gVar;
        return this;
    }

    @Override // io.jsonwebtoken.JwtBuilder
    public final JwtBuilder claim(String str, Object obj) {
        if (!c.a(str)) {
            throw new IllegalArgumentException("Claim property name cannot be null or empty.");
        }
        a aVar = this.f59935b;
        if (aVar == null) {
            if (obj != null) {
                a().put(str, obj);
            }
            return this;
        }
        if (obj == null) {
            aVar.remove(str);
            return this;
        }
        aVar.put(str, obj);
        return this;
    }

    /* JADX WARN: Type inference failed for: r2v6, types: [rh.g, rh.h] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // io.jsonwebtoken.JwtBuilder
    public final String compact() {
        byte[] bArrSerialize;
        a aVar;
        a aVar2;
        if (this.f59939f == null) {
            try {
                this.f59939f = (n) p386sh.a.a();
            } catch (b e10) {
                throw new d(e10.getMessage(), e10);
            }
        }
        if (this.f59936c == null && ((aVar2 = this.f59935b) == null || aVar2.isEmpty())) {
            this.f59936c = "";
        }
        if (this.f59936c != null && (aVar = this.f59935b) != null && !aVar.isEmpty()) {
            throw new IllegalStateException("Both 'payload' and 'claims' cannot both be specified. Choose either one.");
        }
        if (this.f59934a == null) {
            this.f59934a = new p327ph.b();
        }
        e eVar = this.f59934a;
        f cVar = eVar instanceof f ? (f) eVar : new p327ph.c(eVar);
        if (this.f59938e != null) {
            cVar.e(this.f59937d.o());
        } else {
            cVar.e(h.NONE.o());
        }
        M.l(cVar);
        try {
            M.l(cVar);
            String strA = this.f59940g.a(this.f59939f.serialize(cVar));
            try {
                String str = this.f59936c;
                if (str != null) {
                    bArrSerialize = str.getBytes(c.f77885a);
                } else {
                    a aVar3 = this.f59935b;
                    M.l(aVar3);
                    bArrSerialize = this.f59939f.serialize(aVar3);
                }
                String str2 = strA + '.' + this.f59940g.a(bArrSerialize);
                Key key = this.f59938e;
                if (key == null) {
                    return str2 + '.';
                }
                p367rh.a aVar4 = new p367rh.a(this.f59937d, key, this.f59940g);
                return str2 + '.' + aVar4.f75142b.a(aVar4.f75141a.a(str2.getBytes(p367rh.a.f75140c)));
            } catch (m e11) {
                throw new IllegalArgumentException("Unable to serialize claims object to json: " + e11.getMessage(), e11);
            }
        } catch (m e12) {
            throw new IllegalStateException("Unable to serialize header to json.", e12);
        }
    }

    @Override // io.jsonwebtoken.JwtBuilder
    public final JwtBuilder compressWith(p307oh.c cVar) {
        M.n(cVar, "compressionCodec cannot be null");
        return this;
    }

    @Override // io.jsonwebtoken.JwtBuilder
    public final JwtBuilder serializeToJsonWith(n<Map<String, ?>> nVar) {
        M.n(nVar, "Serializer cannot be null.");
        this.f59939f = nVar;
        return this;
    }

    @Override // io.jsonwebtoken.JwtBuilder
    /* JADX INFO: renamed from: setAudience */
    public final /* bridge */ /* synthetic */ p307oh.b mo563setAudience(String str) {
        setAudience(str);
        return this;
    }

    @Override // io.jsonwebtoken.JwtBuilder
    public final JwtBuilder setClaims(a aVar) {
        this.f59935b = aVar;
        return this;
    }

    @Override // io.jsonwebtoken.JwtBuilder
    /* JADX INFO: renamed from: setExpiration */
    public final /* bridge */ /* synthetic */ p307oh.b mo564setExpiration(Date date) {
        setExpiration(date);
        return this;
    }

    @Override // io.jsonwebtoken.JwtBuilder
    public final JwtBuilder setHeader(e eVar) {
        this.f59934a = eVar;
        return this;
    }

    @Override // io.jsonwebtoken.JwtBuilder
    public final JwtBuilder setHeaderParam(String str, Object obj) {
        if (this.f59934a == null) {
            this.f59934a = new p327ph.b();
        }
        this.f59934a.put(str, obj);
        return this;
    }

    @Override // io.jsonwebtoken.JwtBuilder
    public final JwtBuilder setHeaderParams(Map<String, Object> map) {
        if (map != null && !map.isEmpty()) {
            if (this.f59934a == null) {
                this.f59934a = new p327ph.b();
            }
            e eVar = this.f59934a;
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                eVar.put(entry.getKey(), entry.getValue());
            }
        }
        return this;
    }

    @Override // io.jsonwebtoken.JwtBuilder
    /* JADX INFO: renamed from: setId */
    public final /* bridge */ /* synthetic */ p307oh.b mo565setId(String str) {
        setId(str);
        return this;
    }

    @Override // io.jsonwebtoken.JwtBuilder
    /* JADX INFO: renamed from: setIssuedAt */
    public final /* bridge */ /* synthetic */ p307oh.b mo566setIssuedAt(Date date) {
        setIssuedAt(date);
        return this;
    }

    @Override // io.jsonwebtoken.JwtBuilder
    /* JADX INFO: renamed from: setIssuer */
    public final /* bridge */ /* synthetic */ p307oh.b mo567setIssuer(String str) {
        setIssuer(str);
        return this;
    }

    @Override // io.jsonwebtoken.JwtBuilder
    /* JADX INFO: renamed from: setNotBefore */
    public final /* bridge */ /* synthetic */ p307oh.b mo568setNotBefore(Date date) {
        setNotBefore(date);
        return this;
    }

    @Override // io.jsonwebtoken.JwtBuilder
    public final JwtBuilder setPayload(String str) {
        this.f59936c = str;
        return this;
    }

    @Override // io.jsonwebtoken.JwtBuilder
    /* JADX INFO: renamed from: setSubject */
    public final /* bridge */ /* synthetic */ p307oh.b mo569setSubject(String str) {
        setSubject(str);
        return this;
    }

    @Override // io.jsonwebtoken.JwtBuilder
    public final JwtBuilder signWith(Key key) throws p463wh.a {
        M.n(key, "Key argument cannot be null.");
        signWith(key, h.e(key));
        return this;
    }

    @Override // io.jsonwebtoken.JwtBuilder
    public final JwtBuilder setAudience(String str) {
        if (c.a(str)) {
            ((p327ph.a) a()).c("aud", str);
            return this;
        }
        a aVar = this.f59935b;
        if (aVar != null) {
            ((p327ph.a) aVar).c("aud", str);
        }
        return this;
    }

    @Override // io.jsonwebtoken.JwtBuilder
    public final JwtBuilder setClaims(Map<String, ?> map) {
        this.f59935b = new p327ph.a(map);
        return this;
    }

    @Override // io.jsonwebtoken.JwtBuilder
    public final JwtBuilder setExpiration(Date date) {
        if (date != null) {
            ((p327ph.a) a()).b("exp", date);
            return this;
        }
        a aVar = this.f59935b;
        if (aVar != null) {
            ((p327ph.a) aVar).b("exp", date);
        }
        return this;
    }

    @Override // io.jsonwebtoken.JwtBuilder
    public final JwtBuilder setHeader(Map<String, Object> map) {
        this.f59934a = new p327ph.b(map);
        return this;
    }

    @Override // io.jsonwebtoken.JwtBuilder
    public final JwtBuilder setId(String str) {
        if (c.a(str)) {
            ((p327ph.a) a()).c("jti", str);
            return this;
        }
        a aVar = this.f59935b;
        if (aVar != null) {
            ((p327ph.a) aVar).c("jti", str);
        }
        return this;
    }

    @Override // io.jsonwebtoken.JwtBuilder
    public final JwtBuilder setIssuedAt(Date date) {
        if (date != null) {
            ((p327ph.a) a()).b("iat", date);
            return this;
        }
        a aVar = this.f59935b;
        if (aVar != null) {
            ((p327ph.a) aVar).b("iat", date);
        }
        return this;
    }

    @Override // io.jsonwebtoken.JwtBuilder
    public final JwtBuilder setIssuer(String str) {
        if (c.a(str)) {
            ((p327ph.a) a()).c("iss", str);
            return this;
        }
        a aVar = this.f59935b;
        if (aVar != null) {
            ((p327ph.a) aVar).c("iss", str);
        }
        return this;
    }

    @Override // io.jsonwebtoken.JwtBuilder
    public final JwtBuilder setNotBefore(Date date) {
        if (date != null) {
            ((p327ph.a) a()).b("nbf", date);
            return this;
        }
        a aVar = this.f59935b;
        if (aVar != null) {
            ((p327ph.a) aVar).b("nbf", date);
        }
        return this;
    }

    @Override // io.jsonwebtoken.JwtBuilder
    public final JwtBuilder setSubject(String str) {
        if (c.a(str)) {
            ((p327ph.a) a()).c("sub", str);
            return this;
        }
        a aVar = this.f59935b;
        if (aVar != null) {
            ((p327ph.a) aVar).c("sub", str);
        }
        return this;
    }

    @Override // io.jsonwebtoken.JwtBuilder
    public final JwtBuilder signWith(Key key, h hVar) throws p463wh.a {
        M.n(key, "Key argument cannot be null.");
        M.n(hVar, "SignatureAlgorithm cannot be null.");
        hVar.a(key);
        this.f59937d = hVar;
        this.f59938e = key;
        return this;
    }

    @Override // io.jsonwebtoken.JwtBuilder
    public final JwtBuilder signWith(h hVar, byte[] bArr) throws p463wh.a {
        M.n(hVar, "SignatureAlgorithm cannot be null.");
        if (bArr != null && bArr.length != 0) {
            M.m("Key bytes may only be specified for HMAC signatures.  If using RSA or Elliptic Curve, use the signWith(SignatureAlgorithm, Key) method instead.", hVar.q());
            signWith(new SecretKeySpec(bArr, hVar.n()), hVar);
            return this;
        }
        throw new IllegalArgumentException("secret key byte array cannot be null or empty.");
    }

    @Override // io.jsonwebtoken.JwtBuilder
    public final JwtBuilder signWith(h hVar, String str) throws p463wh.a {
        if (c.a(str)) {
            M.m("Base64-encoded key bytes may only be specified for HMAC signatures.  If using RSA or Elliptic Curve, use the signWith(SignatureAlgorithm, Key) method instead.", hVar.q());
            j jVar = p406th.e.f76293a;
            jVar.getClass();
            M.n(str, "Decode argument cannot be null.");
            try {
                signWith(hVar, (byte[]) jVar.f76295a.c(str));
                return this;
            } catch (p406th.f e10) {
                throw e10;
            } catch (Exception e11) {
                throw new p406th.f("Unable to decode input: " + e11.getMessage(), e11);
            }
        }
        throw new IllegalArgumentException("base64-encoded secret key cannot be null or empty.");
    }

    @Override // io.jsonwebtoken.JwtBuilder
    public final JwtBuilder signWith(h hVar, Key key) {
        signWith(key, hVar);
        return this;
    }
}
