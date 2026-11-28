package p443vg;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.GZIPOutputStream;
import p501yg.C6927g;

/* JADX INFO: renamed from: vg.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6351f implements N {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f77811a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f77812b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f77813c;

    public C6351f(byte[] bArr, String str, String str2) {
        this.f77812b = str;
        this.f77813c = str2;
        this.f77811a = bArr;
    }

    @Override // p443vg.N
    public final C6927g a() {
        byte[] byteArray;
        byte[] bArr = this.f77811a;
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
        return new C6927g(this.f77812b, byteArray);
    }

    @Override // p443vg.N
    public final String b() {
        return this.f77813c;
    }

    @Override // p443vg.N
    public final InputStream getStream() {
        byte[] bArr = this.f77811a;
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        return new ByteArrayInputStream(bArr);
    }
}
