package androidx.profileinstaller;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import android.os.Build;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.Serializable;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.Arrays;
import java.util.concurrent.Executor;
import p029b5.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f33034a = new a();

    /* JADX INFO: compiled from: MusicApp */
    public class b implements InterfaceC0396c {
        @Override // androidx.profileinstaller.c.InterfaceC0396c
        public final void a(int i10, Serializable serializable) {
            if (i10 == 6 || i10 == 7 || i10 == 8) {
            }
        }
    }

    /* JADX INFO: renamed from: androidx.profileinstaller.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC0396c {
        void a(int i10, Serializable serializable);
    }

    public static void a(PackageInfo packageInfo, File file) {
        try {
            DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(new File(file, "profileinstaller_profileWrittenFor_lastUpdateTime.dat")));
            try {
                dataOutputStream.writeLong(packageInfo.lastUpdateTime);
                dataOutputStream.close();
            } catch (Throwable th2) {
                try {
                    dataOutputStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        } catch (IOException unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x015f A[Catch: all -> 0x015c, TRY_ENTER, TryCatch #38 {all -> 0x015c, blocks: (B:89:0x013b, B:91:0x0147, B:102:0x015f, B:103:0x0164), top: B:288:0x013b }] */
    /* JADX WARN: Code duplicated, block: B:109:0x016e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:110:0x0170 A[Catch: IllegalStateException -> 0x0156, IOException -> 0x0158, FileNotFoundException -> 0x015a, TRY_LEAVE, TryCatch #33 {FileNotFoundException -> 0x015a, IOException -> 0x0158, IllegalStateException -> 0x0156, blocks: (B:87:0x0133, B:92:0x0151, B:110:0x0170, B:108:0x016d, B:107:0x016a), top: B:295:0x0133 }] */
    /* JADX WARN: Code duplicated, block: B:117:0x0186  */
    /* JADX WARN: Code duplicated, block: B:128:0x01a9 A[Catch: all -> 0x01b7, TRY_LEAVE, TryCatch #15 {all -> 0x01b7, blocks: (B:126:0x019d, B:128:0x01a9, B:137:0x01ba), top: B:266:0x019d }] */
    /* JADX WARN: Code duplicated, block: B:137:0x01ba A[Catch: all -> 0x01b7, TRY_ENTER, TRY_LEAVE, TryCatch #15 {all -> 0x01b7, blocks: (B:126:0x019d, B:128:0x01a9, B:137:0x01ba), top: B:266:0x019d }] */
    /* JADX WARN: Code duplicated, block: B:148:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:152:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:153:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:162:0x0205 A[Catch: all -> 0x0243, TryCatch #25 {all -> 0x0243, blocks: (B:160:0x01ff, B:162:0x0205, B:163:0x0209, B:165:0x020f), top: B:274:0x01ff }] */
    /* JADX WARN: Code duplicated, block: B:165:0x020f A[Catch: all -> 0x0243, TRY_LEAVE, TryCatch #25 {all -> 0x0243, blocks: (B:160:0x01ff, B:162:0x0205, B:163:0x0209, B:165:0x020f), top: B:274:0x01ff }] */
    /* JADX WARN: Code duplicated, block: B:231:0x0294  */
    /* JADX WARN: Code duplicated, block: B:235:0x029e  */
    /* JADX WARN: Code duplicated, block: B:242:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:274:0x01ff A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:288:0x013b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:289:0x0198 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:290:0x01e9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:293:0x00df A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:296:0x0214 A[EDGE_INSN: B:296:0x0214->B:167:0x0214 BREAK  A[LOOP:0: B:163:0x0209->B:297:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:55:0x00e9 A[Catch: all -> 0x00fe, IllegalStateException -> 0x0100, IOException -> 0x0102, TRY_LEAVE, TryCatch #35 {IOException -> 0x0102, IllegalStateException -> 0x0100, blocks: (B:53:0x00df, B:55:0x00e9, B:67:0x0104, B:68:0x0109), top: B:293:0x00df, outer: #24 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x0104 A[Catch: all -> 0x00fe, IllegalStateException -> 0x0100, IOException -> 0x0102, TRY_ENTER, TryCatch #35 {IOException -> 0x0102, IllegalStateException -> 0x0100, blocks: (B:53:0x00df, B:55:0x00e9, B:67:0x0104, B:68:0x0109), top: B:293:0x00df, outer: #24 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x0147 A[Catch: all -> 0x015c, TRY_LEAVE, TryCatch #38 {all -> 0x015c, blocks: (B:89:0x013b, B:91:0x0147, B:102:0x015f, B:103:0x0164), top: B:288:0x013b }] */
    /* JADX WARN: Multi-variable type inference failed */
    public static void b(Context context, Executor executor, InterfaceC0396c interfaceC0396c, boolean z10) throws IOException {
        char c10;
        byte[] bArr;
        FileInputStream fileInputStreamA;
        p029b5.b[] bVarArrG;
        p029b5.b[] bVarArr;
        InterfaceC0396c interfaceC0396c2;
        p029b5.b[] bVarArr2;
        byte[] bArr2;
        boolean z11;
        ByteArrayInputStream byteArrayInputStream;
        Throwable th2;
        FileOutputStream fileOutputStream;
        Throwable th3;
        FileChannel channel;
        FileLock fileLockTryLock;
        byte[] bArr3;
        int i10;
        boolean z12;
        byte[] bArr4;
        ByteArrayOutputStream byteArrayOutputStream;
        androidx.profileinstaller.b bVar;
        FileInputStream fileInputStreamA2;
        boolean z13;
        boolean z14;
        Context applicationContext = context.getApplicationContext();
        String packageName = applicationContext.getPackageName();
        ApplicationInfo applicationInfo = applicationContext.getApplicationInfo();
        AssetManager assets = applicationContext.getAssets();
        String name = new File(applicationInfo.sourceDir).getName();
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
            File filesDir = context.getFilesDir();
            if (!z10) {
                File file = new File(filesDir, "profileinstaller_profileWrittenFor_lastUpdateTime.dat");
                if (file.exists()) {
                    try {
                        DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
                        try {
                            long j10 = dataInputStream.readLong();
                            dataInputStream.close();
                            z14 = j10 == packageInfo.lastUpdateTime;
                            if (z14) {
                                interfaceC0396c.a(2, null);
                            }
                        } catch (Throwable th4) {
                            try {
                                dataInputStream.close();
                                throw th4;
                            } catch (Throwable th5) {
                                th4.addSuppressed(th5);
                                throw th4;
                            }
                        }
                    } catch (IOException unused) {
                        z14 = false;
                    }
                } else {
                    z14 = false;
                }
                if (z14) {
                    context.getPackageName();
                    d.c(context, false);
                    return;
                }
            }
            context.getPackageName();
            File file2 = new File(new File("/data/misc/profiles/cur/0", packageName), "primary.prof");
            androidx.profileinstaller.b bVar2 = new androidx.profileinstaller.b(assets, executor, interfaceC0396c, name, file2);
            byte[] bArr5 = bVar2.f33028c;
            if (bArr5 != null) {
                if (!file2.exists()) {
                    try {
                        if (file2.createNewFile()) {
                            bVar2.f33031f = true;
                            bArr = f.f35088a;
                            fileInputStreamA = bVar2.a(assets, "dexopt/baseline.prof");
                            c10 = '\b';
                            if (fileInputStreamA != null) {
                                if (Arrays.equals(bArr, p029b5.c.b(4, fileInputStreamA))) {
                                    throw new IllegalStateException("Invalid magic");
                                }
                                bVarArrG = f.g(fileInputStreamA, p029b5.c.b(4, fileInputStreamA), bVar2.f33030e);
                                fileInputStreamA.close();
                                bVar2.f33032g = bVarArrG;
                            }
                            bVarArr = bVar2.f33032g;
                            if (bVarArr != null) {
                                fileInputStreamA2 = bVar2.a(assets, "dexopt/baseline.profm");
                                if (fileInputStreamA2 == null) {
                                    if (fileInputStreamA2 != null) {
                                        fileInputStreamA2.close();
                                    }
                                    bVar = null;
                                } else {
                                    if (Arrays.equals(f.f35089b, p029b5.c.b(4, fileInputStreamA2))) {
                                        throw new IllegalStateException("Invalid magic");
                                    }
                                    bVar2.f33032g = f.d(fileInputStreamA2, p029b5.c.b(4, fileInputStreamA2), bArr5, bVarArr);
                                    fileInputStreamA2.close();
                                    bVar = bVar2;
                                }
                                if (bVar != null) {
                                    bVar2 = bVar;
                                }
                            }
                            interfaceC0396c2 = bVar2.f33027b;
                            bVarArr2 = bVar2.f33032g;
                            if (bVarArr2 != null) {
                                if (bVar2.f33031f) {
                                    throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                }
                                byteArrayOutputStream = new ByteArrayOutputStream();
                                byteArrayOutputStream.write(bArr);
                                byteArrayOutputStream.write(bArr4);
                                if (f.i(byteArrayOutputStream, bArr4, bVarArr2)) {
                                    bVar2.f33033h = byteArrayOutputStream.toByteArray();
                                    byteArrayOutputStream.close();
                                    bVar2.f33032g = null;
                                } else {
                                    interfaceC0396c2.a(5, null);
                                    bVar2.f33032g = null;
                                    byteArrayOutputStream.close();
                                }
                            }
                            bArr2 = bVar2.f33033h;
                            if (bArr2 != null) {
                                if (bVar2.f33031f) {
                                    throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                }
                                byteArrayInputStream = new ByteArrayInputStream(bArr2);
                                fileOutputStream = new FileOutputStream(bVar2.f33029d);
                                channel = fileOutputStream.getChannel();
                                fileLockTryLock = channel.tryLock();
                                if (fileLockTryLock != null) {
                                    if (fileLockTryLock.isValid()) {
                                        bArr3 = new byte[512];
                                        while (true) {
                                            i10 = byteArrayInputStream.read(bArr3);
                                            if (i10 > 0) {
                                                break;
                                                break;
                                            }
                                            fileOutputStream.write(bArr3, 0, i10);
                                        }
                                        c10 = 1;
                                        bVar2.b(1, null);
                                        fileLockTryLock.close();
                                        channel.close();
                                        fileOutputStream.close();
                                        byteArrayInputStream.close();
                                        bVar2.f33033h = null;
                                        bVar2.f33032g = null;
                                        z11 = true;
                                    }
                                }
                                throw new IOException("Unable to acquire a lock on the underlying file channel.");
                            }
                            z11 = false;
                            c10 = 1;
                            if (z11) {
                                a(packageInfo, filesDir);
                            }
                            z12 = z11;
                        } else {
                            bVar2.b(4, null);
                        }
                    } catch (IOException unused2) {
                        c10 = 1;
                        bVar2.b(4, null);
                    }
                } else if (file2.canWrite()) {
                    bVar2.f33031f = true;
                    bArr = f.f35088a;
                    try {
                        fileInputStreamA = bVar2.a(assets, "dexopt/baseline.prof");
                    } catch (FileNotFoundException e10) {
                        interfaceC0396c.a(6, e10);
                        fileInputStreamA = null;
                    } catch (IOException e11) {
                        interfaceC0396c.a(7, e11);
                        fileInputStreamA = null;
                    }
                    c10 = '\b';
                    try {
                        try {
                            if (fileInputStreamA != null) {
                                try {
                                    if (Arrays.equals(bArr, p029b5.c.b(4, fileInputStreamA))) {
                                        throw new IllegalStateException("Invalid magic");
                                    }
                                    bVarArrG = f.g(fileInputStreamA, p029b5.c.b(4, fileInputStreamA), bVar2.f33030e);
                                    try {
                                        fileInputStreamA.close();
                                    } catch (IOException e12) {
                                        interfaceC0396c.a(7, e12);
                                    }
                                    bVar2.f33032g = bVarArrG;
                                } catch (IOException e13) {
                                    interfaceC0396c.a(7, e13);
                                    fileInputStreamA.close();
                                    bVarArrG = null;
                                } catch (IllegalStateException e14) {
                                    interfaceC0396c.a(8, e14);
                                    fileInputStreamA.close();
                                    bVarArrG = null;
                                }
                            }
                        } catch (Throwable th6) {
                            try {
                                fileInputStreamA.close();
                                throw th6;
                            } catch (IOException e15) {
                                interfaceC0396c.a(7, e15);
                                throw th6;
                            }
                        }
                    } catch (IOException e16) {
                        interfaceC0396c.a(7, e16);
                    }
                    bVarArr = bVar2.f33032g;
                    if (bVarArr != null && Build.VERSION.SDK_INT >= 31) {
                        try {
                            fileInputStreamA2 = bVar2.a(assets, "dexopt/baseline.profm");
                            if (fileInputStreamA2 == null) {
                                try {
                                    if (Arrays.equals(f.f35089b, p029b5.c.b(4, fileInputStreamA2))) {
                                        throw new IllegalStateException("Invalid magic");
                                    }
                                    bVar2.f33032g = f.d(fileInputStreamA2, p029b5.c.b(4, fileInputStreamA2), bArr5, bVarArr);
                                    fileInputStreamA2.close();
                                    bVar = bVar2;
                                } catch (Throwable th7) {
                                    try {
                                        fileInputStreamA2.close();
                                        throw th7;
                                    } catch (Throwable th8) {
                                        th7.addSuppressed(th8);
                                        throw th7;
                                    }
                                }
                            } else {
                                if (fileInputStreamA2 != null) {
                                    fileInputStreamA2.close();
                                }
                                bVar = null;
                            }
                        } catch (FileNotFoundException e17) {
                            interfaceC0396c.a(9, e17);
                        } catch (IOException e18) {
                            interfaceC0396c.a(7, e18);
                        } catch (IllegalStateException e19) {
                            bVar2.f33032g = null;
                            interfaceC0396c.a(8, e19);
                        }
                        if (bVar != null) {
                            bVar2 = bVar;
                        }
                    }
                    interfaceC0396c2 = bVar2.f33027b;
                    bVarArr2 = bVar2.f33032g;
                    if (bVarArr2 != null && (bArr4 = bVar2.f33028c) != null) {
                        if (bVar2.f33031f) {
                            throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                        }
                        try {
                            byteArrayOutputStream = new ByteArrayOutputStream();
                            try {
                                byteArrayOutputStream.write(bArr);
                                byteArrayOutputStream.write(bArr4);
                                if (f.i(byteArrayOutputStream, bArr4, bVarArr2)) {
                                    interfaceC0396c2.a(5, null);
                                    bVar2.f33032g = null;
                                    byteArrayOutputStream.close();
                                } else {
                                    bVar2.f33033h = byteArrayOutputStream.toByteArray();
                                    byteArrayOutputStream.close();
                                    bVar2.f33032g = null;
                                }
                            } catch (Throwable th9) {
                                try {
                                    byteArrayOutputStream.close();
                                    throw th9;
                                } catch (Throwable th10) {
                                    th9.addSuppressed(th10);
                                    throw th9;
                                }
                            }
                        } catch (IOException e20) {
                            interfaceC0396c2.a(7, e20);
                        } catch (IllegalStateException e21) {
                            interfaceC0396c2.a(8, e21);
                        }
                    }
                    bArr2 = bVar2.f33033h;
                    if (bArr2 != null) {
                        z11 = false;
                        c10 = 1;
                    } else {
                        try {
                            if (bVar2.f33031f) {
                                throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                            }
                            try {
                                try {
                                    byteArrayInputStream = new ByteArrayInputStream(bArr2);
                                    try {
                                        try {
                                            fileOutputStream = new FileOutputStream(bVar2.f33029d);
                                            try {
                                                try {
                                                    channel = fileOutputStream.getChannel();
                                                    try {
                                                        fileLockTryLock = channel.tryLock();
                                                        try {
                                                            try {
                                                                if (fileLockTryLock != null) {
                                                                    try {
                                                                        if (fileLockTryLock.isValid()) {
                                                                            bArr3 = new byte[512];
                                                                            while (true) {
                                                                                i10 = byteArrayInputStream.read(bArr3);
                                                                                if (i10 > 0) {
                                                                                    break;
                                                                                } else {
                                                                                    fileOutputStream.write(bArr3, 0, i10);
                                                                                }
                                                                            }
                                                                            c10 = 1;
                                                                            bVar2.b(1, null);
                                                                            fileLockTryLock.close();
                                                                            channel.close();
                                                                            fileOutputStream.close();
                                                                            byteArrayInputStream.close();
                                                                            bVar2.f33033h = null;
                                                                            bVar2.f33032g = null;
                                                                            z11 = true;
                                                                        }
                                                                    } catch (Throwable th11) {
                                                                        th = th11;
                                                                        Throwable th12 = th;
                                                                        if (fileLockTryLock == null) {
                                                                            throw th12;
                                                                        }
                                                                        try {
                                                                            fileLockTryLock.close();
                                                                            throw th12;
                                                                        } catch (Throwable th13) {
                                                                            th12.addSuppressed(th13);
                                                                            throw th12;
                                                                        }
                                                                    }
                                                                }
                                                                throw new IOException("Unable to acquire a lock on the underlying file channel.");
                                                            } catch (Throwable th14) {
                                                                th = th14;
                                                                Throwable th15 = th;
                                                                if (channel == null) {
                                                                    throw th15;
                                                                }
                                                                try {
                                                                    channel.close();
                                                                    throw th15;
                                                                } catch (Throwable th16) {
                                                                    th15.addSuppressed(th16);
                                                                    throw th15;
                                                                }
                                                            }
                                                        } catch (Throwable th17) {
                                                            th = th17;
                                                        }
                                                    } catch (Throwable th18) {
                                                        th = th18;
                                                    }
                                                } catch (Throwable th19) {
                                                    th = th19;
                                                    th3 = th;
                                                    try {
                                                        fileOutputStream.close();
                                                        throw th3;
                                                    } catch (Throwable th20) {
                                                        th3.addSuppressed(th20);
                                                        throw th3;
                                                    }
                                                }
                                            } catch (Throwable th21) {
                                                th = th21;
                                                th3 = th;
                                                fileOutputStream.close();
                                                throw th3;
                                            }
                                        } catch (Throwable th22) {
                                            th = th22;
                                            th2 = th;
                                            try {
                                                byteArrayInputStream.close();
                                                throw th2;
                                            } catch (Throwable th23) {
                                                th2.addSuppressed(th23);
                                                throw th2;
                                            }
                                        }
                                    } catch (Throwable th24) {
                                        th = th24;
                                        th2 = th;
                                        byteArrayInputStream.close();
                                        throw th2;
                                    }
                                } catch (FileNotFoundException e22) {
                                    e = e22;
                                    bVar2.b(6, e);
                                    bVar2.f33033h = null;
                                    bVar2.f33032g = null;
                                    z11 = false;
                                } catch (IOException e23) {
                                    e = e23;
                                    bVar2.b(7, e);
                                    bVar2.f33033h = null;
                                    bVar2.f33032g = null;
                                    z11 = false;
                                }
                            } catch (FileNotFoundException e24) {
                                e = e24;
                                c10 = 1;
                                bVar2.b(6, e);
                                bVar2.f33033h = null;
                                bVar2.f33032g = null;
                                z11 = false;
                            } catch (IOException e25) {
                                e = e25;
                                c10 = 1;
                                bVar2.b(7, e);
                                bVar2.f33033h = null;
                                bVar2.f33032g = null;
                                z11 = false;
                            }
                        } catch (Throwable th25) {
                            bVar2.f33033h = null;
                            bVar2.f33032g = null;
                            throw th25;
                        }
                    }
                    if (z11) {
                        a(packageInfo, filesDir);
                    }
                    z12 = z11;
                } else {
                    bVar2.b(4, null);
                }
                if (z12 || !z10) {
                    z13 = 0;
                } else {
                    z13 = c10;
                }
                d.c(context, z13);
            }
            bVar2.b(3, Integer.valueOf(Build.VERSION.SDK_INT));
            c10 = 1;
            z12 = false;
            if (z12) {
                z13 = 0;
            } else {
                z13 = 0;
            }
            d.c(context, z13);
        } catch (PackageManager.NameNotFoundException e26) {
            interfaceC0396c.a(7, e26);
            d.c(context, false);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class a implements InterfaceC0396c {
        @Override // androidx.profileinstaller.c.InterfaceC0396c
        public final void a(int i10, Serializable serializable) {
        }
    }
}
