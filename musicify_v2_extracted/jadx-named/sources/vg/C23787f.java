package vg;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.GZIPOutputStream;
import p978yg.C25411g;

/* JADX INFO: renamed from: vg.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23787f implements InterfaceC23776N {

    /* JADX INFO: renamed from: a */
    public final byte[] f79573a;

    /* JADX INFO: renamed from: b */
    public final String f79574b;

    /* JADX INFO: renamed from: c */
    public final String f79575c;

    public C23787f(byte[] bArr, String str, String str2) {
        this.f79574b = str;
        this.f79575c = str2;
        this.f79573a = bArr;
    }

    @Override // vg.InterfaceC23776N
    /* JADX INFO: renamed from: a */
    public final C25411g mo30129a() {
        byte[] byteArray;
        byte[] bArr = this.f79573a;
        if (bArr == null || bArr.length == 0) {
            byteArray = null;
        } else {
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                    try {
                        gZIPOutputStream.write(bArr);
                        gZIPOutputStream.finish();
                        byteArray = byteArrayOutputStream.toByteArray();
                        gZIPOutputStream.close();
                        byteArrayOutputStream.close();
                    } catch (Throwable th2) {
                        try {
                            gZIPOutputStream.close();
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                        }
                        throw th2;
                    }
                } catch (Throwable th4) {
                    try {
                        byteArrayOutputStream.close();
                    } catch (Throwable th5) {
                        th4.addSuppressed(th5);
                    }
                    throw th4;
                }
            } catch (IOException unused) {
            }
        }
        if (byteArray == null) {
            return null;
        }
        return new C25411g(this.f79574b, byteArray);
    }

    @Override // vg.InterfaceC23776N
    /* JADX INFO: renamed from: b */
    public final String mo30130b() {
        return this.f79575c;
    }

    @Override // vg.InterfaceC23776N
    public final InputStream getStream() {
        byte[] bArr = this.f79573a;
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        return new ByteArrayInputStream(bArr);
    }
}
