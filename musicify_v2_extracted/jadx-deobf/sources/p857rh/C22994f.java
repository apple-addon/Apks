package p857rh;

import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.spec.MGF1ParameterSpec;
import java.security.spec.PSSParameterSpec;
import java.util.HashMap;
import p802oh.EnumC21221h;
import p917vh.C23809b;
import p936wh.C24708c;

/* JADX INFO: renamed from: rh.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C22994f extends AbstractC22995g implements InterfaceC22996h {

    /* JADX INFO: renamed from: c */
    public static final HashMap f76871c;

    static {
        HashMap map = new HashMap();
        MGF1ParameterSpec mGF1ParameterSpec = MGF1ParameterSpec.SHA256;
        map.put(EnumC21221h.PS256, new PSSParameterSpec(mGF1ParameterSpec.getDigestAlgorithm(), "MGF1", mGF1ParameterSpec, 32, 1));
        MGF1ParameterSpec mGF1ParameterSpec2 = MGF1ParameterSpec.SHA384;
        map.put(EnumC21221h.PS384, new PSSParameterSpec(mGF1ParameterSpec2.getDigestAlgorithm(), "MGF1", mGF1ParameterSpec2, 48, 1));
        MGF1ParameterSpec mGF1ParameterSpec3 = MGF1ParameterSpec.SHA512;
        map.put(EnumC21221h.PS512, new PSSParameterSpec(mGF1ParameterSpec3.getDigestAlgorithm(), "MGF1", mGF1ParameterSpec3, 64, 1));
        f76871c = map;
        C23809b.m30174a();
    }

    @Override // p857rh.InterfaceC22996h
    /* JADX INFO: renamed from: a */
    public final byte[] mo29326a(byte[] bArr) {
        try {
            PrivateKey privateKey = (PrivateKey) this.f76873b;
            Signature signatureMo29328b = mo29328b();
            signatureMo29328b.initSign(privateKey);
            signatureMo29328b.update(bArr);
            return signatureMo29328b.sign();
        } catch (InvalidKeyException e10) {
            throw new C24708c("Invalid RSA PrivateKey. " + e10.getMessage(), e10);
        } catch (SignatureException e11) {
            throw new C24708c("Unable to calculate signature using RSA PrivateKey. " + e11.getMessage(), e11);
        }
    }

    @Override // p857rh.AbstractC22995g
    /* JADX INFO: renamed from: b */
    public final Signature mo29328b() {
        Signature signatureMo29328b = super.mo29328b();
        PSSParameterSpec pSSParameterSpec = (PSSParameterSpec) f76871c.get(this.f76872a);
        if (pSSParameterSpec == null) {
            return signatureMo29328b;
        }
        try {
            signatureMo29328b.setParameter(pSSParameterSpec);
            return signatureMo29328b;
        } catch (InvalidAlgorithmParameterException e10) {
            throw new C24708c("Unsupported RSASSA-PSS parameter '" + pSSParameterSpec + "': " + e10.getMessage(), e10);
        }
    }
}
