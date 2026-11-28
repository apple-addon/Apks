package p367rh;

import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.spec.MGF1ParameterSpec;
import java.security.spec.PSSParameterSpec;
import java.util.HashMap;
import p307oh.h;
import p444vh.b;
import p463wh.c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f extends g implements h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final HashMap f75145c;

    static {
        HashMap map = new HashMap();
        MGF1ParameterSpec mGF1ParameterSpec = MGF1ParameterSpec.SHA256;
        map.put(h.PS256, new PSSParameterSpec(mGF1ParameterSpec.getDigestAlgorithm(), "MGF1", mGF1ParameterSpec, 32, 1));
        MGF1ParameterSpec mGF1ParameterSpec2 = MGF1ParameterSpec.SHA384;
        map.put(h.PS384, new PSSParameterSpec(mGF1ParameterSpec2.getDigestAlgorithm(), "MGF1", mGF1ParameterSpec2, 48, 1));
        MGF1ParameterSpec mGF1ParameterSpec3 = MGF1ParameterSpec.SHA512;
        map.put(h.PS512, new PSSParameterSpec(mGF1ParameterSpec3.getDigestAlgorithm(), "MGF1", mGF1ParameterSpec3, 64, 1));
        f75145c = map;
        b.a();
    }

    @Override // p367rh.h
    public final byte[] a(byte[] bArr) {
        try {
            PrivateKey privateKey = (PrivateKey) this.f75147b;
            Signature signatureB = b();
            signatureB.initSign(privateKey);
            signatureB.update(bArr);
            return signatureB.sign();
        } catch (InvalidKeyException e10) {
            throw new c("Invalid RSA PrivateKey. " + e10.getMessage(), e10);
        } catch (SignatureException e11) {
            throw new c("Unable to calculate signature using RSA PrivateKey. " + e11.getMessage(), e11);
        }
    }

    @Override // p367rh.g
    public final Signature b() {
        Signature signatureB = super.b();
        PSSParameterSpec pSSParameterSpec = (PSSParameterSpec) f75145c.get(this.f75146a);
        if (pSSParameterSpec == null) {
            return signatureB;
        }
        try {
            signatureB.setParameter(pSSParameterSpec);
            return signatureB;
        } catch (InvalidAlgorithmParameterException e10) {
            throw new c("Unsupported RSASSA-PSS parameter '" + pSSParameterSpec + "': " + e10.getMessage(), e10);
        }
    }
}
