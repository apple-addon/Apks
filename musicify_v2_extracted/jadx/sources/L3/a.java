package L3;

import F3.C;
import android.net.Uri;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements F3.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F3.f f11380a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f11381b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f11382c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public CipherInputStream f11383d;

    public a(F3.f fVar, byte[] bArr, byte[] bArr2) {
        this.f11380a = fVar;
        this.f11381b = bArr;
        this.f11382c = bArr2;
    }

    @Override // F3.f
    public final void a(C c10) {
        c10.getClass();
        this.f11380a.a(c10);
    }

    @Override // F3.f
    public final long b(F3.n nVar) throws IOException {
        try {
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
            try {
                cipher.init(2, new SecretKeySpec(this.f11381b, "AES"), new IvParameterSpec(this.f11382c));
                F3.l lVar = new F3.l(this.f11380a, nVar);
                this.f11383d = new CipherInputStream(lVar, cipher);
                lVar.a();
                return -1L;
            } catch (InvalidAlgorithmParameterException | InvalidKeyException e10) {
                throw new RuntimeException(e10);
            }
        } catch (NoSuchAlgorithmException | NoSuchPaddingException e11) {
            throw new RuntimeException(e11);
        }
    }

    @Override // F3.f
    public final void close() throws IOException {
        if (this.f11383d != null) {
            this.f11383d = null;
            this.f11380a.close();
        }
    }

    @Override // F3.f
    public final Map<String, List<String>> getResponseHeaders() {
        return this.f11380a.getResponseHeaders();
    }

    @Override // F3.f
    public final Uri getUri() {
        return this.f11380a.getUri();
    }

    @Override // p509z3.InterfaceC7050m
    public final int read(byte[] bArr, int i10, int i11) throws IOException {
        this.f11383d.getClass();
        int i12 = this.f11383d.read(bArr, i10, i11);
        if (i12 < 0) {
            return -1;
        }
        return i12;
    }
}
