package Fc;

import android.annotation.TargetApi;
import android.os.StrictMode;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f4341a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final File f4342b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final File f4343c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final File f4344d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f4346f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public BufferedWriter f4349j;
    public int l;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f4348h = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final LinkedHashMap<String, d> f4350k = new LinkedHashMap<>(0, 0.75f, true);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public long f4351x = 0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final ThreadPoolExecutor f4352y = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), new b());

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final CallableC0049a f4340H = new CallableC0049a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f4345e = 1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f4347g = 1;

    /* JADX INFO: renamed from: Fc.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public class CallableC0049a implements Callable<Void> {
        public CallableC0049a() {
        }

        @Override // java.util.concurrent.Callable
        public final Void call() throws Exception {
            synchronized (a.this) {
                try {
                    a aVar = a.this;
                    if (aVar.f4349j == null) {
                        return null;
                    }
                    aVar.t();
                    if (a.this.k()) {
                        a.this.p();
                        a.this.l = 0;
                    }
                    return null;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements ThreadFactory {
        @Override // java.util.concurrent.ThreadFactory
        public final synchronized Thread newThread(Runnable runnable) {
            Thread thread;
            thread = new Thread(runnable, "glide-disk-lru-cache-thread");
            thread.setPriority(1);
            return thread;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final d f4354a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean[] f4355b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f4356c;

        public c(d dVar) {
            this.f4354a = dVar;
            this.f4355b = dVar.f4362e ? null : new boolean[a.this.f4347g];
        }

        public final void a() throws IOException {
            a.a(a.this, this, false);
        }

        public final File b() throws IOException {
            File file;
            synchronized (a.this) {
                try {
                    d dVar = this.f4354a;
                    if (dVar.f4363f != this) {
                        throw new IllegalStateException();
                    }
                    if (!dVar.f4362e) {
                        this.f4355b[0] = true;
                    }
                    file = dVar.f4361d[0];
                    a.this.f4341a.mkdirs();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return file;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f4358a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long[] f4359b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final File[] f4360c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final File[] f4361d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f4362e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public c f4363f;

        public d(String str) {
            this.f4358a = str;
            int i10 = a.this.f4347g;
            this.f4359b = new long[i10];
            this.f4360c = new File[i10];
            this.f4361d = new File[i10];
            StringBuilder sb2 = new StringBuilder(str);
            sb2.append('.');
            int length = sb2.length();
            for (int i11 = 0; i11 < a.this.f4347g; i11++) {
                sb2.append(i11);
                File[] fileArr = this.f4360c;
                String string = sb2.toString();
                File file = a.this.f4341a;
                fileArr[i11] = new File(file, string);
                sb2.append(".tmp");
                this.f4361d[i11] = new File(file, sb2.toString());
                sb2.setLength(length);
            }
        }

        public final String a() throws IOException {
            StringBuilder sb2 = new StringBuilder();
            for (long j10 : this.f4359b) {
                sb2.append(' ');
                sb2.append(j10);
            }
            return sb2.toString();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final File[] f4365a;

        public e(File[] fileArr) {
            this.f4365a = fileArr;
        }
    }

    public a(File file, long j10) {
        this.f4341a = file;
        this.f4342b = new File(file, "journal");
        this.f4343c = new File(file, "journal.tmp");
        this.f4344d = new File(file, "journal.bkp");
        this.f4346f = j10;
    }

    public static void a(a aVar, c cVar, boolean z10) throws IOException {
        synchronized (aVar) {
            d dVar = cVar.f4354a;
            if (dVar.f4363f != cVar) {
                throw new IllegalStateException();
            }
            if (z10 && !dVar.f4362e) {
                for (int i10 = 0; i10 < aVar.f4347g; i10++) {
                    if (!cVar.f4355b[i10]) {
                        cVar.a();
                        throw new IllegalStateException("Newly created entry didn't create value for index " + i10);
                    }
                    if (!dVar.f4361d[i10].exists()) {
                        cVar.a();
                        return;
                    }
                }
            }
            for (int i11 = 0; i11 < aVar.f4347g; i11++) {
                File file = dVar.f4361d[i11];
                if (!z10) {
                    c(file);
                } else if (file.exists()) {
                    File file2 = dVar.f4360c[i11];
                    file.renameTo(file2);
                    long j10 = dVar.f4359b[i11];
                    long length = file2.length();
                    dVar.f4359b[i11] = length;
                    aVar.f4348h = (aVar.f4348h - j10) + length;
                }
            }
            aVar.l++;
            dVar.f4363f = null;
            if (dVar.f4362e || z10) {
                dVar.f4362e = true;
                aVar.f4349j.append((CharSequence) "CLEAN");
                aVar.f4349j.append(' ');
                aVar.f4349j.append((CharSequence) dVar.f4358a);
                aVar.f4349j.append((CharSequence) dVar.a());
                aVar.f4349j.append('\n');
                if (z10) {
                    aVar.f4351x++;
                }
            } else {
                aVar.f4350k.remove(dVar.f4358a);
                aVar.f4349j.append((CharSequence) "REMOVE");
                aVar.f4349j.append(' ');
                aVar.f4349j.append((CharSequence) dVar.f4358a);
                aVar.f4349j.append('\n');
            }
            i(aVar.f4349j);
            if (aVar.f4348h > aVar.f4346f || aVar.k()) {
                aVar.f4352y.submit(aVar.f4340H);
            }
        }
    }

    @TargetApi(26)
    public static void b(BufferedWriter bufferedWriter) throws IOException {
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            bufferedWriter.close();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    public static void c(File file) throws IOException {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    @TargetApi(26)
    public static void i(BufferedWriter bufferedWriter) throws IOException {
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            bufferedWriter.flush();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    public static a l(File file, long j10) throws IOException {
        if (j10 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        File file2 = new File(file, "journal.bkp");
        if (file2.exists()) {
            File file3 = new File(file, "journal");
            if (file3.exists()) {
                file2.delete();
            } else {
                r(file2, file3, false);
            }
        }
        a aVar = new a(file, j10);
        if (aVar.f4342b.exists()) {
            try {
                aVar.n();
                aVar.m();
                return aVar;
            } catch (IOException e10) {
                System.out.println("DiskLruCache " + file + " is corrupt: " + e10.getMessage() + ", removing");
                aVar.close();
                Fc.c.a(aVar.f4341a);
            }
        }
        file.mkdirs();
        a aVar2 = new a(file, j10);
        aVar2.p();
        return aVar2;
    }

    public static void r(File file, File file2, boolean z10) throws IOException {
        if (z10) {
            c(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() throws IOException {
        try {
            if (this.f4349j == null) {
                return;
            }
            Iterator it = new ArrayList(this.f4350k.values()).iterator();
            while (it.hasNext()) {
                c cVar = ((d) it.next()).f4363f;
                if (cVar != null) {
                    cVar.a();
                }
            }
            t();
            b(this.f4349j);
            this.f4349j = null;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final c h(String str) throws IOException {
        synchronized (this) {
            try {
                if (this.f4349j == null) {
                    throw new IllegalStateException("cache is closed");
                }
                d dVar = this.f4350k.get(str);
                if (dVar == null) {
                    dVar = new d(str);
                    this.f4350k.put(str, dVar);
                } else if (dVar.f4363f != null) {
                    return null;
                }
                c cVar = new c(dVar);
                dVar.f4363f = cVar;
                this.f4349j.append((CharSequence) "DIRTY");
                this.f4349j.append(' ');
                this.f4349j.append((CharSequence) str);
                this.f4349j.append('\n');
                i(this.f4349j);
                return cVar;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final synchronized e j(String str) throws IOException {
        if (this.f4349j == null) {
            throw new IllegalStateException("cache is closed");
        }
        d dVar = this.f4350k.get(str);
        if (dVar == null) {
            return null;
        }
        if (!dVar.f4362e) {
            return null;
        }
        for (File file : dVar.f4360c) {
            if (!file.exists()) {
                return null;
            }
        }
        this.l++;
        this.f4349j.append((CharSequence) "READ");
        this.f4349j.append(' ');
        this.f4349j.append((CharSequence) str);
        this.f4349j.append('\n');
        if (k()) {
            this.f4352y.submit(this.f4340H);
        }
        return new e(dVar.f4360c);
    }

    public final boolean k() {
        int i10 = this.l;
        return i10 >= 2000 && i10 >= this.f4350k.size();
    }

    public final void m() throws IOException {
        c(this.f4343c);
        Iterator<d> it = this.f4350k.values().iterator();
        while (it.hasNext()) {
            d next = it.next();
            c cVar = next.f4363f;
            int i10 = this.f4347g;
            int i11 = 0;
            if (cVar == null) {
                while (i11 < i10) {
                    this.f4348h += next.f4359b[i11];
                    i11++;
                }
            } else {
                next.f4363f = null;
                while (i11 < i10) {
                    c(next.f4360c[i11]);
                    c(next.f4361d[i11]);
                    i11++;
                }
                it.remove();
            }
        }
    }

    public final void n() throws IOException {
        File file = this.f4342b;
        Fc.b bVar = new Fc.b(new FileInputStream(file), Fc.c.f4372a);
        try {
            String strA = bVar.a();
            String strA2 = bVar.a();
            String strA3 = bVar.a();
            String strA4 = bVar.a();
            String strA5 = bVar.a();
            if (!"libcore.io.DiskLruCache".equals(strA) || !"1".equals(strA2) || !Integer.toString(this.f4345e).equals(strA3) || !Integer.toString(this.f4347g).equals(strA4) || !"".equals(strA5)) {
                throw new IOException("unexpected journal header: [" + strA + ", " + strA2 + ", " + strA4 + ", " + strA5 + "]");
            }
            int i10 = 0;
            while (true) {
                try {
                    o(bVar.a());
                    i10++;
                } catch (EOFException unused) {
                    this.l = i10 - this.f4350k.size();
                    if (bVar.f4370e == -1) {
                        p();
                    } else {
                        this.f4349j = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file, true), Fc.c.f4372a));
                    }
                    try {
                        bVar.close();
                        return;
                    } catch (RuntimeException e10) {
                        throw e10;
                    } catch (Exception unused2) {
                        return;
                    }
                }
            }
        } catch (Throwable th2) {
            try {
                bVar.close();
            } catch (RuntimeException e11) {
                throw e11;
            } catch (Exception unused3) {
            }
            throw th2;
        }
    }

    public final void o(String str) throws IOException {
        String strSubstring;
        int iIndexOf = str.indexOf(32);
        if (iIndexOf == -1) {
            throw new IOException("unexpected journal line: ".concat(str));
        }
        int i10 = iIndexOf + 1;
        int iIndexOf2 = str.indexOf(32, i10);
        LinkedHashMap<String, d> linkedHashMap = this.f4350k;
        if (iIndexOf2 == -1) {
            strSubstring = str.substring(i10);
            if (iIndexOf == 6 && str.startsWith("REMOVE")) {
                linkedHashMap.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i10, iIndexOf2);
        }
        d dVar = linkedHashMap.get(strSubstring);
        if (dVar == null) {
            dVar = new d(strSubstring);
            linkedHashMap.put(strSubstring, dVar);
        }
        if (iIndexOf2 == -1 || iIndexOf != 5 || !str.startsWith("CLEAN")) {
            if (iIndexOf2 == -1 && iIndexOf == 5 && str.startsWith("DIRTY")) {
                dVar.f4363f = new c(dVar);
                return;
            } else {
                if (iIndexOf2 != -1 || iIndexOf != 4 || !str.startsWith("READ")) {
                    throw new IOException("unexpected journal line: ".concat(str));
                }
                return;
            }
        }
        String[] strArrSplit = str.substring(iIndexOf2 + 1).split(" ");
        dVar.f4362e = true;
        dVar.f4363f = null;
        if (strArrSplit.length != a.this.f4347g) {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArrSplit));
        }
        for (int i11 = 0; i11 < strArrSplit.length; i11++) {
            try {
                dVar.f4359b[i11] = Long.parseLong(strArrSplit[i11]);
            } catch (NumberFormatException unused) {
                throw new IOException("unexpected journal line: " + Arrays.toString(strArrSplit));
            }
        }
    }

    public final synchronized void p() throws IOException {
        try {
            BufferedWriter bufferedWriter = this.f4349j;
            if (bufferedWriter != null) {
                b(bufferedWriter);
            }
            BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f4343c), Fc.c.f4372a));
            try {
                bufferedWriter2.write("libcore.io.DiskLruCache");
                bufferedWriter2.write("\n");
                bufferedWriter2.write("1");
                bufferedWriter2.write("\n");
                bufferedWriter2.write(Integer.toString(this.f4345e));
                bufferedWriter2.write("\n");
                bufferedWriter2.write(Integer.toString(this.f4347g));
                bufferedWriter2.write("\n");
                bufferedWriter2.write("\n");
                for (d dVar : this.f4350k.values()) {
                    if (dVar.f4363f != null) {
                        bufferedWriter2.write("DIRTY " + dVar.f4358a + '\n');
                    } else {
                        bufferedWriter2.write("CLEAN " + dVar.f4358a + dVar.a() + '\n');
                    }
                }
                b(bufferedWriter2);
                if (this.f4342b.exists()) {
                    r(this.f4342b, this.f4344d, true);
                }
                r(this.f4343c, this.f4342b, false);
                this.f4344d.delete();
                this.f4349j = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f4342b, true), Fc.c.f4372a));
            } catch (Throwable th2) {
                b(bufferedWriter2);
                throw th2;
            }
        } catch (Throwable th3) {
            throw th3;
        }
    }

    public final void t() throws IOException {
        while (this.f4348h > this.f4346f) {
            String key = this.f4350k.entrySet().iterator().next().getKey();
            synchronized (this) {
                try {
                    if (this.f4349j == null) {
                        throw new IllegalStateException("cache is closed");
                    }
                    d dVar = this.f4350k.get(key);
                    if (dVar != null && dVar.f4363f == null) {
                        for (int i10 = 0; i10 < this.f4347g; i10++) {
                            File file = dVar.f4360c[i10];
                            if (file.exists() && !file.delete()) {
                                throw new IOException("failed to delete " + file);
                            }
                            long j10 = this.f4348h;
                            long[] jArr = dVar.f4359b;
                            this.f4348h = j10 - jArr[i10];
                            jArr[i10] = 0;
                        }
                        this.l++;
                        this.f4349j.append((CharSequence) "REMOVE");
                        this.f4349j.append(' ');
                        this.f4349j.append((CharSequence) key);
                        this.f4349j.append('\n');
                        this.f4350k.remove(key);
                        if (k()) {
                            this.f4352y.submit(this.f4340H);
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }
}
