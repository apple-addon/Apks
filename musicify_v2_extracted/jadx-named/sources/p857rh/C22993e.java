package p857rh;

import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Mac;
import p802oh.EnumC21221h;
import p936wh.C24708c;

/* JADX INFO: renamed from: rh.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C22993e extends AbstractC22995g implements InterfaceC22996h {
    @Override // p857rh.InterfaceC22996h
    /* JADX INFO: renamed from: a */
    public final byte[] mo29326a(byte[] bArr) {
        EnumC21221h enumC21221h = this.f76872a;
        try {
            Mac mac = Mac.getInstance(enumC21221h.m28016n());
            mac.init(this.f76873b);
            return mac.doFinal(bArr);
        } catch (InvalidKeyException e10) {
            throw new C24708c("The specified signing key is not a valid " + enumC21221h.name() + " key: " + e10.getMessage(), e10);
        } catch (NoSuchAlgorithmException e11) {
            throw new C24708c("Unable to obtain JCA MAC algorithm '" + enumC21221h.m28016n() + "': " + e11.getMessage(), e11);
        }
    }
}
