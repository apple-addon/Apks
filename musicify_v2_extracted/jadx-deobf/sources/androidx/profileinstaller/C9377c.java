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
import p563b5.C9788b;
import p563b5.C9789c;
import p563b5.C9792f;

/* JADX INFO: renamed from: androidx.profileinstaller.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9377c {

    /* JADX INFO: renamed from: a */
    public static final a f33535a = new a();

    /* JADX INFO: renamed from: androidx.profileinstaller.c$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b implements c {
        @Override // androidx.profileinstaller.C9377c.c
        /* JADX INFO: renamed from: a */
        public final void mo13274a(int i10, Serializable serializable) {
            if (i10 == 6 || i10 == 7 || i10 == 8) {
            }
        }
    }

    /* JADX INFO: renamed from: androidx.profileinstaller.c$c */
    /* JADX INFO: compiled from: MusicApp */
    public interface c {
        /* JADX INFO: renamed from: a */
        void mo13274a(int i10, Serializable serializable);
    }

    /* JADX INFO: renamed from: a */
    public static void m13278a(PackageInfo packageInfo, File file) {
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
    /* JADX INFO: renamed from: b */
    public static void m13279b(Context context, Executor executor, c cVar, boolean z10) throws IOException {
        char c10;
        byte[] bArr;
        FileInputStream fileInputStreamM13276a;
        C9788b[] c9788bArrM14102g;
        C9788b[] c9788bArr;
        c cVar2;
        C9788b[] c9788bArr2;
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
        C9376b c9376b;
        FileInputStream fileInputStreamM13276a2;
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
                                cVar.mo13274a(2, null);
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
                    C9378d.m13282c(context, false);
                    return;
                }
            }
            context.getPackageName();
            File file2 = new File(new File("/data/misc/profiles/cur/0", packageName), "primary.prof");
            C9376b c9376b2 = new C9376b(assets, executor, cVar, name, file2);
            byte[] bArr5 = c9376b2.f33529c;
            if (bArr5 != null) {
                if (!file2.exists()) {
                    try {
                        if (file2.createNewFile()) {
                            c9376b2.f33532f = true;
                            bArr = C9792f.f35634a;
                            fileInputStreamM13276a = c9376b2.m13276a(assets, "dexopt/baseline.prof");
                            c10 = '\b';
                            if (fileInputStreamM13276a != null) {
                                if (Arrays.equals(bArr, C9789c.m14090b(4, fileInputStreamM13276a))) {
                                    throw new IllegalStateException("Invalid magic");
                                }
                                c9788bArrM14102g = C9792f.m14102g(fileInputStreamM13276a, C9789c.m14090b(4, fileInputStreamM13276a), c9376b2.f33531e);
                                fileInputStreamM13276a.close();
                                c9376b2.f33533g = c9788bArrM14102g;
                            }
                            c9788bArr = c9376b2.f33533g;
                            if (c9788bArr != null) {
                                fileInputStreamM13276a2 = c9376b2.m13276a(assets, "dexopt/baseline.profm");
                                if (fileInputStreamM13276a2 == null) {
                                    if (fileInputStreamM13276a2 != null) {
                                        fileInputStreamM13276a2.close();
                                    }
                                    c9376b = null;
                                } else {
                                    if (Arrays.equals(C9792f.f35635b, C9789c.m14090b(4, fileInputStreamM13276a2))) {
                                        throw new IllegalStateException("Invalid magic");
                                    }
                                    c9376b2.f33533g = C9792f.m14099d(fileInputStreamM13276a2, C9789c.m14090b(4, fileInputStreamM13276a2), bArr5, c9788bArr);
                                    fileInputStreamM13276a2.close();
                                    c9376b = c9376b2;
                                }
                                if (c9376b != null) {
                                    c9376b2 = c9376b;
                                }
                            }
                            cVar2 = c9376b2.f33528b;
                            c9788bArr2 = c9376b2.f33533g;
                            if (c9788bArr2 != null) {
                                if (c9376b2.f33532f) {
                                    throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                }
                                byteArrayOutputStream = new ByteArrayOutputStream();
                                byteArrayOutputStream.write(bArr);
                                byteArrayOutputStream.write(bArr4);
                                if (C9792f.m14104i(byteArrayOutputStream, bArr4, c9788bArr2)) {
                                    c9376b2.f33534h = byteArrayOutputStream.toByteArray();
                                    byteArrayOutputStream.close();
                                    c9376b2.f33533g = null;
                                } else {
                                    cVar2.mo13274a(5, null);
                                    c9376b2.f33533g = null;
                                    byteArrayOutputStream.close();
                                }
                            }
                            bArr2 = c9376b2.f33534h;
                            if (bArr2 != null) {
                                if (c9376b2.f33532f) {
                                    throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                }
                                byteArrayInputStream = new ByteArrayInputStream(bArr2);
                                fileOutputStream = new FileOutputStream(c9376b2.f33530d);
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
                                        c9376b2.m13277b(1, null);
                                        fileLockTryLock.close();
                                        channel.close();
                                        fileOutputStream.close();
                                        byteArrayInputStream.close();
                                        c9376b2.f33534h = null;
                                        c9376b2.f33533g = null;
                                        z11 = true;
                                    }
                                }
                                throw new IOException("Unable to acquire a lock on the underlying file channel.");
                            }
                            z11 = false;
                            c10 = 1;
                            if (z11) {
                                m13278a(packageInfo, filesDir);
                            }
                            z12 = z11;
                        } else {
                            c9376b2.m13277b(4, null);
                        }
                    } catch (IOException unused2) {
                        c10 = 1;
                        c9376b2.m13277b(4, null);
                    }
                } else if (file2.canWrite()) {
                    c9376b2.f33532f = true;
                    bArr = C9792f.f35634a;
                    try {
                        fileInputStreamM13276a = c9376b2.m13276a(assets, "dexopt/baseline.prof");
                    } catch (FileNotFoundException e10) {
                        cVar.mo13274a(6, e10);
                        fileInputStreamM13276a = null;
                    } catch (IOException e11) {
                        cVar.mo13274a(7, e11);
                        fileInputStreamM13276a = null;
                    }
                    c10 = '\b';
                    try {
                        try {
                            if (fileInputStreamM13276a != null) {
                                try {
                                    if (Arrays.equals(bArr, C9789c.m14090b(4, fileInputStreamM13276a))) {
                                        throw new IllegalStateException("Invalid magic");
                                    }
                                    c9788bArrM14102g = C9792f.m14102g(fileInputStreamM13276a, C9789c.m14090b(4, fileInputStreamM13276a), c9376b2.f33531e);
                                    try {
                                        fileInputStreamM13276a.close();
                                    } catch (IOException e12) {
                                        cVar.mo13274a(7, e12);
                                    }
                                    c9376b2.f33533g = c9788bArrM14102g;
                                } catch (IOException e13) {
                                    cVar.mo13274a(7, e13);
                                    fileInputStreamM13276a.close();
                                    c9788bArrM14102g = null;
                                } catch (IllegalStateException e14) {
                                    cVar.mo13274a(8, e14);
                                    fileInputStreamM13276a.close();
                                    c9788bArrM14102g = null;
                                }
                            }
                        } catch (Throwable th6) {
                            try {
                                fileInputStreamM13276a.close();
                                throw th6;
                            } catch (IOException e15) {
                                cVar.mo13274a(7, e15);
                                throw th6;
                            }
                        }
                    } catch (IOException e16) {
                        cVar.mo13274a(7, e16);
                    }
                    c9788bArr = c9376b2.f33533g;
                    if (c9788bArr != null && Build.VERSION.SDK_INT >= 31) {
                        try {
                            fileInputStreamM13276a2 = c9376b2.m13276a(assets, "dexopt/baseline.profm");
                            if (fileInputStreamM13276a2 == null) {
                                try {
                                    if (Arrays.equals(C9792f.f35635b, C9789c.m14090b(4, fileInputStreamM13276a2))) {
                                        throw new IllegalStateException("Invalid magic");
                                    }
                                    c9376b2.f33533g = C9792f.m14099d(fileInputStreamM13276a2, C9789c.m14090b(4, fileInputStreamM13276a2), bArr5, c9788bArr);
                                    fileInputStreamM13276a2.close();
                                    c9376b = c9376b2;
                                } catch (Throwable th7) {
                                    try {
                                        fileInputStreamM13276a2.close();
                                        throw th7;
                                    } catch (Throwable th8) {
                                        th7.addSuppressed(th8);
                                        throw th7;
                                    }
                                }
                            } else {
                                if (fileInputStreamM13276a2 != null) {
                                    fileInputStreamM13276a2.close();
                                }
                                c9376b = null;
                            }
                        } catch (FileNotFoundException e17) {
                            cVar.mo13274a(9, e17);
                        } catch (IOException e18) {
                            cVar.mo13274a(7, e18);
                        } catch (IllegalStateException e19) {
                            c9376b2.f33533g = null;
                            cVar.mo13274a(8, e19);
                        }
                        if (c9376b != null) {
                            c9376b2 = c9376b;
                        }
                    }
                    cVar2 = c9376b2.f33528b;
                    c9788bArr2 = c9376b2.f33533g;
                    if (c9788bArr2 != null && (bArr4 = c9376b2.f33529c) != null) {
                        if (c9376b2.f33532f) {
                            throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                        }
                        try {
                            byteArrayOutputStream = new ByteArrayOutputStream();
                            try {
                                byteArrayOutputStream.write(bArr);
                                byteArrayOutputStream.write(bArr4);
                                if (C9792f.m14104i(byteArrayOutputStream, bArr4, c9788bArr2)) {
                                    cVar2.mo13274a(5, null);
                                    c9376b2.f33533g = null;
                                    byteArrayOutputStream.close();
                                } else {
                                    c9376b2.f33534h = byteArrayOutputStream.toByteArray();
                                    byteArrayOutputStream.close();
                                    c9376b2.f33533g = null;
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
                            cVar2.mo13274a(7, e20);
                        } catch (IllegalStateException e21) {
                            cVar2.mo13274a(8, e21);
                        }
                    }
                    bArr2 = c9376b2.f33534h;
                    if (bArr2 != null) {
                        z11 = false;
                        c10 = 1;
                    } else {
                        try {
                            if (c9376b2.f33532f) {
                                throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                            }
                            try {
                                try {
                                    byteArrayInputStream = new ByteArrayInputStream(bArr2);
                                    try {
                                        try {
                                            fileOutputStream = new FileOutputStream(c9376b2.f33530d);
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
                                                                            c9376b2.m13277b(1, null);
                                                                            fileLockTryLock.close();
                                                                            channel.close();
                                                                            fileOutputStream.close();
                                                                            byteArrayInputStream.close();
                                                                            c9376b2.f33534h = null;
                                                                            c9376b2.f33533g = null;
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
                                    c9376b2.m13277b(6, e);
                                    c9376b2.f33534h = null;
                                    c9376b2.f33533g = null;
                                    z11 = false;
                                } catch (IOException e23) {
                                    e = e23;
                                    c9376b2.m13277b(7, e);
                                    c9376b2.f33534h = null;
                                    c9376b2.f33533g = null;
                                    z11 = false;
                                }
                            } catch (FileNotFoundException e24) {
                                e = e24;
                                c10 = 1;
                                c9376b2.m13277b(6, e);
                                c9376b2.f33534h = null;
                                c9376b2.f33533g = null;
                                z11 = false;
                            } catch (IOException e25) {
                                e = e25;
                                c10 = 1;
                                c9376b2.m13277b(7, e);
                                c9376b2.f33534h = null;
                                c9376b2.f33533g = null;
                                z11 = false;
                            }
                        } catch (Throwable th25) {
                            c9376b2.f33534h = null;
                            c9376b2.f33533g = null;
                            throw th25;
                        }
                    }
                    if (z11) {
                        m13278a(packageInfo, filesDir);
                    }
                    z12 = z11;
                } else {
                    c9376b2.m13277b(4, null);
                }
                if (z12 || !z10) {
                    z13 = 0;
                } else {
                    z13 = c10;
                }
                C9378d.m13282c(context, z13);
            }
            c9376b2.m13277b(3, Integer.valueOf(Build.VERSION.SDK_INT));
            c10 = 1;
            z12 = false;
            if (z12) {
                z13 = 0;
            } else {
                z13 = 0;
            }
            C9378d.m13282c(context, z13);
        } catch (PackageManager.NameNotFoundException e26) {
            cVar.mo13274a(7, e26);
            C9378d.m13282c(context, false);
        }
    }

    /* JADX INFO: renamed from: androidx.profileinstaller.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements c {
        @Override // androidx.profileinstaller.C9377c.c
        /* JADX INFO: renamed from: a */
        public final void mo13274a(int i10, Serializable serializable) {
        }
    }
}
