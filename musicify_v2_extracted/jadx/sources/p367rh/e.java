package p367rh;

import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Mac;
import p307oh.h;
import p463wh.c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e extends g implements h {
    @Override // p367rh.h
    public final byte[] a(byte[] bArr) {
        h hVar = this.f75146a;
        try {
            Mac mac = Mac.getInstance(hVar.n());
            mac.init(this.f75147b);
            return mac.doFinal(bArr);
        } catch (InvalidKeyException e10) {
            throw new c("The specified signing key is not a valid " + hVar.name() + " key: " + e10.getMessage(), e10);
        } catch (NoSuchAlgorithmException e11) {
            throw new c("Unable to obtain JCA MAC algorithm '" + hVar.n() + "': " + e11.getMessage(), e11);
        }
    }
}
