package p443vg;

import com.google.android.exoplayer2.C;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.GZIPOutputStream;
import p501yg.C6927g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class I implements N {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f77768a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f77769b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f77770c;

    public I(File file, String str, String str2) {
        this.f77769b = str;
        this.f77770c = str2;
        this.f77768a = file;
    }

    @Override // p443vg.N
    public final C6927g a() {
        byte[] byteArray;
        byte[] bArr = new byte[C.ROLE_FLAG_EASY_TO_READ];
        try {
            InputStream stream = getStream();
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                    if (stream == null) {
                        gZIPOutputStream.close();
                        byteArrayOutputStream.close();
                        if (stream != null) {
                            stream.close();
                        }
                        byteArray = null;
                    } else {
                        while (true) {
                            try {
                                int i10 = stream.read(bArr);
                                if (i10 <= 0) {
                                    break;
                                }
                                gZIPOutputStream.write(bArr, 0, i10);
                            } catch (Throwable th2) {
                                try {
                                    gZIPOutputStream.close();
                                } catch (Throwable th3) {
                                    th2.addSuppressed(th3);
                                }
                                throw th2;
                            }
                            try {
                                byteArrayOutputStream.close();
                            } catch (Throwable th4) {
                                th.addSuppressed(th4);
                            }
                            throw th;
                        }
                        gZIPOutputStream.finish();
                        byteArray = byteArrayOutputStream.toByteArray();
                        gZIPOutputStream.close();
                        byteArrayOutputStream.close();
                        stream.close();
                    }
                } catch (Throwable th5) {
                    byteArrayOutputStream.close();
                    throw th5;
                }
            } catch (Throwable th6) {
                if (stream != null) {
                    try {
                        stream.close();
                    } catch (Throwable th7) {
                        th6.addSuppressed(th7);
                    }
                }
                throw th6;
            }
        } catch (IOException unused) {
        }
        if (byteArray != null) {
            return new C6927g(this.f77769b, byteArray);
        }
        return null;
    }

    @Override // p443vg.N
    public final String b() {
        return this.f77770c;
    }

    @Override // p443vg.N
    public final InputStream getStream() {
        File file = this.f77768a;
        if (file.exists() && file.isFile()) {
            try {
                return new FileInputStream(file);
            } catch (FileNotFoundException unused) {
            }
        }
        return null;
    }
}
