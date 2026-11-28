package io.jsonwebtoken.impl;

import io.jsonwebtoken.JwtBuilder;
import java.security.Key;
import java.util.Date;
import java.util.Map;
import javax.crypto.spec.SecretKeySpec;
import p089E1.C0953M;
import p802oh.EnumC21221h;
import p802oh.InterfaceC21214a;
import p802oh.InterfaceC21215b;
import p802oh.InterfaceC21216c;
import p802oh.InterfaceC21218e;
import p802oh.InterfaceC21219f;
import p857rh.C22989a;
import p917vh.C23810c;
import p917vh.C23811d;
import p936wh.C24706a;
import ph.C21661a;
import ph.C21662b;
import ph.C21663c;
import sh.C23205a;
import sh.C23206b;
import th.C23347e;
import th.C23348f;
import th.C23350h;
import th.C23352j;
import th.C23355m;
import th.InterfaceC23349g;
import th.InterfaceC23356n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class DefaultJwtBuilder implements JwtBuilder {

    /* JADX INFO: renamed from: a */
    public InterfaceC21218e f61502a;

    /* JADX INFO: renamed from: b */
    public InterfaceC21214a f61503b;

    /* JADX INFO: renamed from: c */
    public String f61504c;

    /* JADX INFO: renamed from: d */
    public EnumC21221h f61505d;

    /* JADX INFO: renamed from: e */
    public Key f61506e;

    /* JADX INFO: renamed from: f */
    public InterfaceC23356n<Map<String, ?>> f61507f;

    /* JADX INFO: renamed from: g */
    public InterfaceC23349g<byte[], String> f61508g = C23350h.f78040a;

    /* JADX INFO: renamed from: a */
    public final InterfaceC21214a m25610a() {
        if (this.f61503b == null) {
            this.f61503b = new C21661a();
        }
        return this.f61503b;
    }

    @Override // io.jsonwebtoken.JwtBuilder
    public final JwtBuilder addClaims(Map<String, Object> map) {
        m25610a().putAll(map);
        return this;
    }

    @Override // io.jsonwebtoken.JwtBuilder
    public final JwtBuilder base64UrlEncodeWith(InterfaceC23349g<byte[], String> interfaceC23349g) {
        C0953M.m1673n(interfaceC23349g, "base64UrlEncoder cannot be null.");
        this.f61508g = interfaceC23349g;
        return this;
    }

    @Override // io.jsonwebtoken.JwtBuilder
    public final JwtBuilder claim(String str, Object obj) {
        if (!C23810c.m30175a(str)) {
            throw new IllegalArgumentException("Claim property name cannot be null or empty.");
        }
        InterfaceC21214a interfaceC21214a = this.f61503b;
        if (interfaceC21214a == null) {
            if (obj != null) {
                m25610a().put(str, obj);
            }
            return this;
        }
        if (obj == null) {
            interfaceC21214a.remove(str);
            return this;
        }
        interfaceC21214a.put(str, obj);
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
        InterfaceC21214a interfaceC21214a;
        InterfaceC21214a interfaceC21214a2;
        if (this.f61507f == null) {
            try {
                this.f61507f = (InterfaceC23356n) C23205a.m29499a();
            } catch (C23206b e10) {
                throw new C23811d(e10.getMessage(), e10);
            }
        }
        if (this.f61504c == null && ((interfaceC21214a2 = this.f61503b) == null || interfaceC21214a2.isEmpty())) {
            this.f61504c = "";
        }
        if (this.f61504c != null && (interfaceC21214a = this.f61503b) != null && !interfaceC21214a.isEmpty()) {
            throw new IllegalStateException("Both 'payload' and 'claims' cannot both be specified. Choose either one.");
        }
        if (this.f61502a == null) {
            this.f61502a = new C21662b();
        }
        InterfaceC21218e interfaceC21218e = this.f61502a;
        InterfaceC21219f c21663c = interfaceC21218e instanceof InterfaceC21219f ? (InterfaceC21219f) interfaceC21218e : new C21663c(interfaceC21218e);
        if (this.f61506e != null) {
            c21663c.mo28012e(this.f61505d.m28017o());
        } else {
            c21663c.mo28012e(EnumC21221h.NONE.m28017o());
        }
        C0953M.m1671l(c21663c);
        try {
            C0953M.m1671l(c21663c);
            String strMo29652a = this.f61508g.mo29652a(this.f61507f.serialize(c21663c));
            try {
                String str = this.f61504c;
                if (str != null) {
                    bArrSerialize = str.getBytes(C23810c.f79649a);
                } else {
                    InterfaceC21214a interfaceC21214a3 = this.f61503b;
                    C0953M.m1671l(interfaceC21214a3);
                    bArrSerialize = this.f61507f.serialize(interfaceC21214a3);
                }
                String str2 = strMo29652a + '.' + this.f61508g.mo29652a(bArrSerialize);
                Key key = this.f61506e;
                if (key == null) {
                    return str2 + '.';
                }
                C22989a c22989a = new C22989a(this.f61505d, key, this.f61508g);
                return str2 + '.' + c22989a.f76868b.mo29652a(c22989a.f76867a.mo29326a(str2.getBytes(C22989a.f76866c)));
            } catch (C23355m e11) {
                throw new IllegalArgumentException("Unable to serialize claims object to json: " + e11.getMessage(), e11);
            }
        } catch (C23355m e12) {
            throw new IllegalStateException("Unable to serialize header to json.", e12);
        }
    }

    @Override // io.jsonwebtoken.JwtBuilder
    public final JwtBuilder compressWith(InterfaceC21216c interfaceC21216c) {
        C0953M.m1673n(interfaceC21216c, "compressionCodec cannot be null");
        return this;
    }

    @Override // io.jsonwebtoken.JwtBuilder
    public final JwtBuilder serializeToJsonWith(InterfaceC23356n<Map<String, ?>> interfaceC23356n) {
        C0953M.m1673n(interfaceC23356n, "Serializer cannot be null.");
        this.f61507f = interfaceC23356n;
        return this;
    }

    @Override // io.jsonwebtoken.JwtBuilder
    /* JADX INFO: renamed from: setAudience */
    public final /* bridge */ /* synthetic */ InterfaceC21215b mo32865setAudience(String str) {
        setAudience(str);
        return this;
    }

    @Override // io.jsonwebtoken.JwtBuilder
    public final JwtBuilder setClaims(InterfaceC21214a interfaceC21214a) {
        this.f61503b = interfaceC21214a;
        return this;
    }

    @Override // io.jsonwebtoken.JwtBuilder
    /* JADX INFO: renamed from: setExpiration */
    public final /* bridge */ /* synthetic */ InterfaceC21215b mo32866setExpiration(Date date) {
        setExpiration(date);
        return this;
    }

    @Override // io.jsonwebtoken.JwtBuilder
    public final JwtBuilder setHeader(InterfaceC21218e interfaceC21218e) {
        this.f61502a = interfaceC21218e;
        return this;
    }

    @Override // io.jsonwebtoken.JwtBuilder
    public final JwtBuilder setHeaderParam(String str, Object obj) {
        if (this.f61502a == null) {
            this.f61502a = new C21662b();
        }
        this.f61502a.put(str, obj);
        return this;
    }

    @Override // io.jsonwebtoken.JwtBuilder
    public final JwtBuilder setHeaderParams(Map<String, Object> map) {
        if (map != null && !map.isEmpty()) {
            if (this.f61502a == null) {
                this.f61502a = new C21662b();
            }
            InterfaceC21218e interfaceC21218e = this.f61502a;
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                interfaceC21218e.put(entry.getKey(), entry.getValue());
            }
        }
        return this;
    }

    @Override // io.jsonwebtoken.JwtBuilder
    /* JADX INFO: renamed from: setId */
    public final /* bridge */ /* synthetic */ InterfaceC21215b mo32867setId(String str) {
        setId(str);
        return this;
    }

    @Override // io.jsonwebtoken.JwtBuilder
    /* JADX INFO: renamed from: setIssuedAt */
    public final /* bridge */ /* synthetic */ InterfaceC21215b mo32868setIssuedAt(Date date) {
        setIssuedAt(date);
        return this;
    }

    @Override // io.jsonwebtoken.JwtBuilder
    /* JADX INFO: renamed from: setIssuer */
    public final /* bridge */ /* synthetic */ InterfaceC21215b mo32869setIssuer(String str) {
        setIssuer(str);
        return this;
    }

    @Override // io.jsonwebtoken.JwtBuilder
    /* JADX INFO: renamed from: setNotBefore */
    public final /* bridge */ /* synthetic */ InterfaceC21215b mo32870setNotBefore(Date date) {
        setNotBefore(date);
        return this;
    }

    @Override // io.jsonwebtoken.JwtBuilder
    public final JwtBuilder setPayload(String str) {
        this.f61504c = str;
        return this;
    }

    @Override // io.jsonwebtoken.JwtBuilder
    /* JADX INFO: renamed from: setSubject */
    public final /* bridge */ /* synthetic */ InterfaceC21215b mo32871setSubject(String str) {
        setSubject(str);
        return this;
    }

    @Override // io.jsonwebtoken.JwtBuilder
    public final JwtBuilder signWith(Key key) throws C24706a {
        C0953M.m1673n(key, "Key argument cannot be null.");
        signWith(key, EnumC21221h.m28013e(key));
        return this;
    }

    @Override // io.jsonwebtoken.JwtBuilder
    public final JwtBuilder setAudience(String str) {
        if (C23810c.m30175a(str)) {
            ((C21661a) m25610a()).m28321c("aud", str);
            return this;
        }
        InterfaceC21214a interfaceC21214a = this.f61503b;
        if (interfaceC21214a != null) {
            ((C21661a) interfaceC21214a).m28321c("aud", str);
        }
        return this;
    }

    @Override // io.jsonwebtoken.JwtBuilder
    public final JwtBuilder setClaims(Map<String, ?> map) {
        this.f61503b = new C21661a(map);
        return this;
    }

    @Override // io.jsonwebtoken.JwtBuilder
    public final JwtBuilder setExpiration(Date date) {
        if (date != null) {
            ((C21661a) m25610a()).m28320b("exp", date);
            return this;
        }
        InterfaceC21214a interfaceC21214a = this.f61503b;
        if (interfaceC21214a != null) {
            ((C21661a) interfaceC21214a).m28320b("exp", date);
        }
        return this;
    }

    @Override // io.jsonwebtoken.JwtBuilder
    public final JwtBuilder setHeader(Map<String, Object> map) {
        this.f61502a = new C21662b(map);
        return this;
    }

    @Override // io.jsonwebtoken.JwtBuilder
    public final JwtBuilder setId(String str) {
        if (C23810c.m30175a(str)) {
            ((C21661a) m25610a()).m28321c("jti", str);
            return this;
        }
        InterfaceC21214a interfaceC21214a = this.f61503b;
        if (interfaceC21214a != null) {
            ((C21661a) interfaceC21214a).m28321c("jti", str);
        }
        return this;
    }

    @Override // io.jsonwebtoken.JwtBuilder
    public final JwtBuilder setIssuedAt(Date date) {
        if (date != null) {
            ((C21661a) m25610a()).m28320b("iat", date);
            return this;
        }
        InterfaceC21214a interfaceC21214a = this.f61503b;
        if (interfaceC21214a != null) {
            ((C21661a) interfaceC21214a).m28320b("iat", date);
        }
        return this;
    }

    @Override // io.jsonwebtoken.JwtBuilder
    public final JwtBuilder setIssuer(String str) {
        if (C23810c.m30175a(str)) {
            ((C21661a) m25610a()).m28321c("iss", str);
            return this;
        }
        InterfaceC21214a interfaceC21214a = this.f61503b;
        if (interfaceC21214a != null) {
            ((C21661a) interfaceC21214a).m28321c("iss", str);
        }
        return this;
    }

    @Override // io.jsonwebtoken.JwtBuilder
    public final JwtBuilder setNotBefore(Date date) {
        if (date != null) {
            ((C21661a) m25610a()).m28320b("nbf", date);
            return this;
        }
        InterfaceC21214a interfaceC21214a = this.f61503b;
        if (interfaceC21214a != null) {
            ((C21661a) interfaceC21214a).m28320b("nbf", date);
        }
        return this;
    }

    @Override // io.jsonwebtoken.JwtBuilder
    public final JwtBuilder setSubject(String str) {
        if (C23810c.m30175a(str)) {
            ((C21661a) m25610a()).m28321c("sub", str);
            return this;
        }
        InterfaceC21214a interfaceC21214a = this.f61503b;
        if (interfaceC21214a != null) {
            ((C21661a) interfaceC21214a).m28321c("sub", str);
        }
        return this;
    }

    @Override // io.jsonwebtoken.JwtBuilder
    public final JwtBuilder signWith(Key key, EnumC21221h enumC21221h) throws C24706a {
        C0953M.m1673n(key, "Key argument cannot be null.");
        C0953M.m1673n(enumC21221h, "SignatureAlgorithm cannot be null.");
        enumC21221h.m28014a(key);
        this.f61505d = enumC21221h;
        this.f61506e = key;
        return this;
    }

    @Override // io.jsonwebtoken.JwtBuilder
    public final JwtBuilder signWith(EnumC21221h enumC21221h, byte[] bArr) throws C24706a {
        C0953M.m1673n(enumC21221h, "SignatureAlgorithm cannot be null.");
        if (bArr != null && bArr.length != 0) {
            C0953M.m1672m("Key bytes may only be specified for HMAC signatures.  If using RSA or Elliptic Curve, use the signWith(SignatureAlgorithm, Key) method instead.", enumC21221h.m28019q());
            signWith(new SecretKeySpec(bArr, enumC21221h.m28016n()), enumC21221h);
            return this;
        }
        throw new IllegalArgumentException("secret key byte array cannot be null or empty.");
    }

    @Override // io.jsonwebtoken.JwtBuilder
    public final JwtBuilder signWith(EnumC21221h enumC21221h, String str) throws C24706a {
        if (C23810c.m30175a(str)) {
            C0953M.m1672m("Base64-encoded key bytes may only be specified for HMAC signatures.  If using RSA or Elliptic Curve, use the signWith(SignatureAlgorithm, Key) method instead.", enumC21221h.m28019q());
            C23352j c23352j = C23347e.f78039a;
            c23352j.getClass();
            C0953M.m1673n(str, "Decode argument cannot be null.");
            try {
                signWith(enumC21221h, (byte[]) c23352j.f78041a.m29651c(str));
                return this;
            } catch (C23348f e10) {
                throw e10;
            } catch (Exception e11) {
                throw new C23348f("Unable to decode input: " + e11.getMessage(), e11);
            }
        }
        throw new IllegalArgumentException("base64-encoded secret key cannot be null or empty.");
    }

    @Override // io.jsonwebtoken.JwtBuilder
    public final JwtBuilder signWith(EnumC21221h enumC21221h, Key key) {
        signWith(key, enumC21221h);
        return this;
    }
}
