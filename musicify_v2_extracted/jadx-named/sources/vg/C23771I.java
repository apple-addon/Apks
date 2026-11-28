package vg;

import com.google.android.exoplayer2.C16311C;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.GZIPOutputStream;
import p978yg.C25411g;

/* JADX INFO: renamed from: vg.I */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23771I implements InterfaceC23776N {

    /* JADX INFO: renamed from: a */
    public final File f79530a;

    /* JADX INFO: renamed from: b */
    public final String f79531b;

    /* JADX INFO: renamed from: c */
    public final String f79532c;

    public C23771I(File file, String str, String str2) {
        this.f79531b = str;
        this.f79532c = str2;
        this.f79530a = file;
    }

    @Override // vg.InterfaceC23776N
    /* JADX INFO: renamed from: a */
    public final C25411g mo30129a() {
        byte[] byteArray;
        byte[] bArr = new byte[C16311C.ROLE_FLAG_EASY_TO_READ];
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
            return new C25411g(this.f79531b, byteArray);
        }
        return null;
    }

    @Override // vg.InterfaceC23776N
    /* JADX INFO: renamed from: b */
    public final String mo30130b() {
        return this.f79532c;
    }

    @Override // vg.InterfaceC23776N
    public final InputStream getStream() {
        File file = this.f79530a;
        if (file.exists() && file.isFile()) {
            try {
                return new FileInputStream(file);
            } catch (FileNotFoundException unused) {
            }
        }
        return null;
    }
}
