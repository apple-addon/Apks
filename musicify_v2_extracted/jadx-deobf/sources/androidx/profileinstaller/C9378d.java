package androidx.profileinstaller;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.AssetFileDescriptor;
import android.os.Build;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Objects;
import p399T1.C6268f;

/* JADX INFO: renamed from: androidx.profileinstaller.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9378d {

    /* JADX INFO: renamed from: a */
    public static final C6268f<c> f33536a = new C6268f<>();

    /* JADX INFO: renamed from: b */
    public static final Object f33537b = new Object();

    /* JADX INFO: renamed from: c */
    public static c f33538c = null;

    /* JADX INFO: renamed from: androidx.profileinstaller.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static PackageInfo m13283a(PackageManager packageManager, Context context) throws PackageManager.NameNotFoundException {
            return packageManager.getPackageInfo(context.getPackageName(), PackageManager.PackageInfoFlags.of(0L));
        }
    }

    /* JADX INFO: renamed from: androidx.profileinstaller.d$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: a */
        public final int f33539a;

        /* JADX INFO: renamed from: b */
        public final int f33540b;

        /* JADX INFO: renamed from: c */
        public final long f33541c;

        /* JADX INFO: renamed from: d */
        public final long f33542d;

        public b(long j10, int i10, int i11, long j11) {
            this.f33539a = i10;
            this.f33540b = i11;
            this.f33541c = j10;
            this.f33542d = j11;
        }

        /* JADX INFO: renamed from: a */
        public static b m13284a(File file) throws IOException {
            DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
            try {
                b bVar = new b(dataInputStream.readLong(), dataInputStream.readInt(), dataInputStream.readInt(), dataInputStream.readLong());
                dataInputStream.close();
                return bVar;
            } catch (Throwable th2) {
                try {
                    dataInputStream.close();
                    throw th2;
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                    throw th2;
                }
            }
        }

        /* JADX INFO: renamed from: b */
        public final void m13285b(File file) throws IOException {
            file.delete();
            DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(file));
            try {
                dataOutputStream.writeInt(this.f33539a);
                dataOutputStream.writeInt(this.f33540b);
                dataOutputStream.writeLong(this.f33541c);
                dataOutputStream.writeLong(this.f33542d);
                dataOutputStream.close();
            } catch (Throwable th2) {
                try {
                    dataOutputStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && (obj instanceof b)) {
                b bVar = (b) obj;
                if (this.f33540b == bVar.f33540b && this.f33541c == bVar.f33541c && this.f33539a == bVar.f33539a && this.f33542d == bVar.f33542d) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            return Objects.hash(Integer.valueOf(this.f33540b), Long.valueOf(this.f33541c), Integer.valueOf(this.f33539a), Long.valueOf(this.f33542d));
        }
    }

    /* JADX INFO: renamed from: androidx.profileinstaller.d$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class c {
    }

    /* JADX INFO: renamed from: a */
    public static long m13280a(Context context) throws PackageManager.NameNotFoundException {
        PackageManager packageManager = context.getApplicationContext().getPackageManager();
        return Build.VERSION.SDK_INT >= 33 ? a.m13283a(packageManager, context).lastUpdateTime : packageManager.getPackageInfo(context.getPackageName(), 0).lastUpdateTime;
    }

    /* JADX INFO: renamed from: b */
    public static c m13281b() {
        c cVar = new c();
        f33538c = cVar;
        f33536a.m8597u(cVar);
        return f33538c;
    }

    /* JADX WARN: Code duplicated, block: B:106:0x00a8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:20:0x002c  */
    /* JADX WARN: Code duplicated, block: B:21:0x002e  */
    /* JADX WARN: Code duplicated, block: B:35:0x0047 A[Catch: all -> 0x0013, TryCatch #2 {, blocks: (B:9:0x000d, B:11:0x0011, B:16:0x001a, B:22:0x002f, B:33:0x0041, B:35:0x0047, B:36:0x004a, B:38:0x004d, B:44:0x0070, B:50:0x0093, B:51:0x0097, B:53:0x00a8, B:61:0x00b6, B:63:0x00bc, B:78:0x00d8, B:81:0x00de, B:84:0x00e5, B:86:0x00ef, B:89:0x00f8, B:90:0x00fb, B:88:0x00f5, B:55:0x00ad, B:56:0x00b0, B:92:0x00fd, B:93:0x0100, B:31:0x003f, B:30:0x003c), top: B:102:0x000d, inners: #5, #6 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x004d A[Catch: all -> 0x0013, TryCatch #2 {, blocks: (B:9:0x000d, B:11:0x0011, B:16:0x001a, B:22:0x002f, B:33:0x0041, B:35:0x0047, B:36:0x004a, B:38:0x004d, B:44:0x0070, B:50:0x0093, B:51:0x0097, B:53:0x00a8, B:61:0x00b6, B:63:0x00bc, B:78:0x00d8, B:81:0x00de, B:84:0x00e5, B:86:0x00ef, B:89:0x00f8, B:90:0x00fb, B:88:0x00f5, B:55:0x00ad, B:56:0x00b0, B:92:0x00fd, B:93:0x0100, B:31:0x003f, B:30:0x003c), top: B:102:0x000d, inners: #5, #6 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x006f  */
    /* JADX WARN: Code duplicated, block: B:49:0x0092  */
    /* JADX WARN: Code duplicated, block: B:58:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:68:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:70:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:71:0x00cc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:98:0x00f5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: c */
    public static void m13282c(Context context, boolean z10) {
        int i10;
        boolean z11;
        File file;
        boolean z12;
        File file2;
        long length;
        boolean z13;
        File file3;
        b bVarM13284a;
        b bVar;
        int i11;
        AssetFileDescriptor assetFileDescriptorOpenFd;
        if (z10 || f33538c == null) {
            synchronized (f33537b) {
                if (z10) {
                    i10 = 0;
                    assetFileDescriptorOpenFd = context.getAssets().openFd("dexopt/baseline.prof");
                    if (assetFileDescriptorOpenFd.getLength() > 0) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    assetFileDescriptorOpenFd.close();
                    if (Build.VERSION.SDK_INT == 30) {
                        m13281b();
                        return;
                    }
                    file = new File(new File("/data/misc/profiles/ref/", context.getPackageName()), "primary.prof");
                    long length2 = file.length();
                    if (file.exists()) {
                        z12 = false;
                    } else {
                        z12 = false;
                    }
                    file2 = new File(new File("/data/misc/profiles/cur/0/", context.getPackageName()), "primary.prof");
                    length = file2.length();
                    if (file2.exists()) {
                        z13 = false;
                    } else {
                        z13 = false;
                    }
                    long jM13280a = m13280a(context);
                    file3 = new File(context.getFilesDir(), "profileInstalled");
                    if (file3.exists()) {
                        bVarM13284a = b.m13284a(file3);
                    } else {
                        bVarM13284a = null;
                    }
                    if (bVarM13284a == null) {
                        if (!z11) {
                            i10 = 327680;
                        } else if (z12) {
                            i10 = 1;
                        } else if (z13) {
                            i10 = 2;
                        }
                    } else if (!z11) {
                        i10 = 327680;
                    } else if (z12) {
                        i10 = 1;
                    } else if (z13) {
                        i10 = 2;
                    }
                    if (z10) {
                        i10 = 2;
                    }
                    if (bVarM13284a != null) {
                        i10 = 3;
                    }
                    bVar = new b(jM13280a, 1, i10, length);
                    if (bVarM13284a != null) {
                        bVar.m13285b(file3);
                    } else {
                        bVar.m13285b(file3);
                    }
                    m13281b();
                    return;
                }
                if (f33538c != null) {
                    return;
                }
                i10 = 0;
                try {
                    assetFileDescriptorOpenFd = context.getAssets().openFd("dexopt/baseline.prof");
                    try {
                        if (assetFileDescriptorOpenFd.getLength() > 0) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        assetFileDescriptorOpenFd.close();
                    } catch (Throwable th2) {
                        if (assetFileDescriptorOpenFd == null) {
                            throw th2;
                        }
                        try {
                            assetFileDescriptorOpenFd.close();
                            throw th2;
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                            throw th2;
                        }
                    }
                } catch (IOException unused) {
                    z11 = false;
                }
                if (Build.VERSION.SDK_INT == 30) {
                    m13281b();
                    return;
                }
                file = new File(new File("/data/misc/profiles/ref/", context.getPackageName()), "primary.prof");
                long length3 = file.length();
                if (file.exists() || length3 <= 0) {
                    z12 = false;
                } else {
                    z12 = true;
                }
                file2 = new File(new File("/data/misc/profiles/cur/0/", context.getPackageName()), "primary.prof");
                length = file2.length();
                if (file2.exists() || length <= 0) {
                    z13 = false;
                } else {
                    z13 = true;
                }
                try {
                    long jM13280a2 = m13280a(context);
                    file3 = new File(context.getFilesDir(), "profileInstalled");
                    if (file3.exists()) {
                        try {
                            bVarM13284a = b.m13284a(file3);
                        } catch (IOException unused2) {
                            m13281b();
                            return;
                        }
                    } else {
                        bVarM13284a = null;
                    }
                    if (bVarM13284a == null && bVarM13284a.f33541c == jM13280a2 && (i11 = bVarM13284a.f33540b) != 2) {
                        i10 = i11;
                    } else if (!z11) {
                        i10 = 327680;
                    } else if (z12) {
                        i10 = 1;
                    } else if (z13) {
                        i10 = 2;
                    }
                    if (z10 && z13 && i10 != 1) {
                        i10 = 2;
                    }
                    if (bVarM13284a != null && bVarM13284a.f33540b == 2 && i10 == 1 && length3 < bVarM13284a.f33542d) {
                        i10 = 3;
                    }
                    bVar = new b(jM13280a2, 1, i10, length);
                    if (bVarM13284a != null || !bVarM13284a.equals(bVar)) {
                        try {
                            bVar.m13285b(file3);
                        } catch (IOException unused3) {
                        }
                    }
                    m13281b();
                    return;
                } catch (PackageManager.NameNotFoundException unused4) {
                    m13281b();
                    return;
                }
                throw th;
            }
        }
    }
}
