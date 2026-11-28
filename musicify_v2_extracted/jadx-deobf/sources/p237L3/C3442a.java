package p237L3;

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
import p112F3.C1254l;
import p112F3.C1256n;
import p112F3.InterfaceC1241C;
import p112F3.InterfaceC1248f;

/* JADX INFO: renamed from: L3.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3442a implements InterfaceC1248f {

    /* JADX INFO: renamed from: a */
    public final InterfaceC1248f f11506a;

    /* JADX INFO: renamed from: b */
    public final byte[] f11507b;

    /* JADX INFO: renamed from: c */
    public final byte[] f11508c;

    /* JADX INFO: renamed from: d */
    public CipherInputStream f11509d;

    public C3442a(InterfaceC1248f interfaceC1248f, byte[] bArr, byte[] bArr2) {
        this.f11506a = interfaceC1248f;
        this.f11507b = bArr;
        this.f11508c = bArr2;
    }

    @Override // p112F3.InterfaceC1248f
    /* JADX INFO: renamed from: a */
    public final void mo2165a(InterfaceC1241C interfaceC1241C) {
        interfaceC1241C.getClass();
        this.f11506a.mo2165a(interfaceC1241C);
    }

    @Override // p112F3.InterfaceC1248f
    /* JADX INFO: renamed from: b */
    public final long mo2166b(C1256n c1256n) throws IOException {
        try {
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
            try {
                cipher.init(2, new SecretKeySpec(this.f11507b, "AES"), new IvParameterSpec(this.f11508c));
                C1254l c1254l = new C1254l(this.f11506a, c1256n);
                this.f11509d = new CipherInputStream(c1254l, cipher);
                c1254l.m2175a();
                return -1L;
            } catch (InvalidAlgorithmParameterException | InvalidKeyException e10) {
                throw new RuntimeException(e10);
            }
        } catch (NoSuchAlgorithmException | NoSuchPaddingException e11) {
            throw new RuntimeException(e11);
        }
    }

    @Override // p112F3.InterfaceC1248f
    public final void close() throws IOException {
        if (this.f11509d != null) {
            this.f11509d = null;
            this.f11506a.close();
        }
    }

    @Override // p112F3.InterfaceC1248f
    public final Map<String, List<String>> getResponseHeaders() {
        return this.f11506a.getResponseHeaders();
    }

    @Override // p112F3.InterfaceC1248f
    public final Uri getUri() {
        return this.f11506a.getUri();
    }

    @Override // p987z3.InterfaceC25734m
    public final int read(byte[] bArr, int i10, int i11) throws IOException {
        this.f11509d.getClass();
        int i12 = this.f11509d.read(bArr, i10, i11);
        if (i12 < 0) {
            return -1;
        }
        return i12;
    }
}
