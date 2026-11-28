package p121Fc;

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

/* JADX INFO: renamed from: Fc.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1411a implements Closeable {

    /* JADX INFO: renamed from: a */
    public final File f4360a;

    /* JADX INFO: renamed from: b */
    public final File f4361b;

    /* JADX INFO: renamed from: c */
    public final File f4362c;

    /* JADX INFO: renamed from: d */
    public final File f4363d;

    /* JADX INFO: renamed from: f */
    public final long f4365f;

    /* JADX INFO: renamed from: j */
    public BufferedWriter f4368j;

    /* JADX INFO: renamed from: l */
    public int f4370l;

    /* JADX INFO: renamed from: h */
    public long f4367h = 0;

    /* JADX INFO: renamed from: k */
    public final LinkedHashMap<String, d> f4369k = new LinkedHashMap<>(0, 0.75f, true);

    /* JADX INFO: renamed from: x */
    public long f4371x = 0;

    /* JADX INFO: renamed from: y */
    public final ThreadPoolExecutor f4372y = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), new b());

    /* JADX INFO: renamed from: H */
    public final a f4359H = new a();

    /* JADX INFO: renamed from: e */
    public final int f4364e = 1;

    /* JADX INFO: renamed from: g */
    public final int f4366g = 1;

    /* JADX INFO: renamed from: Fc.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements Callable<Void> {
        public a() {
        }

        @Override // java.util.concurrent.Callable
        public final Void call() throws Exception {
            synchronized (C1411a.this) {
                try {
                    C1411a c1411a = C1411a.this;
                    if (c1411a.f4368j == null) {
                        return null;
                    }
                    c1411a.m2424t();
                    if (C1411a.this.m2419k()) {
                        C1411a.this.m2423p();
                        C1411a.this.f4370l = 0;
                    }
                    return null;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: renamed from: Fc.a$b */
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

    /* JADX INFO: renamed from: Fc.a$c */
    /* JADX INFO: compiled from: MusicApp */
    public final class c {

        /* JADX INFO: renamed from: a */
        public final d f4374a;

        /* JADX INFO: renamed from: b */
        public final boolean[] f4375b;

        /* JADX INFO: renamed from: c */
        public boolean f4376c;

        public c(d dVar) {
            this.f4374a = dVar;
            this.f4375b = dVar.f4382e ? null : new boolean[C1411a.this.f4366g];
        }

        /* JADX INFO: renamed from: a */
        public final void m2425a() throws IOException {
            C1411a.m2411a(C1411a.this, this, false);
        }

        /* JADX INFO: renamed from: b */
        public final File m2426b() throws IOException {
            File file;
            synchronized (C1411a.this) {
                try {
                    d dVar = this.f4374a;
                    if (dVar.f4383f != this) {
                        throw new IllegalStateException();
                    }
                    if (!dVar.f4382e) {
                        this.f4375b[0] = true;
                    }
                    file = dVar.f4381d[0];
                    C1411a.this.f4360a.mkdirs();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return file;
        }
    }

    /* JADX INFO: renamed from: Fc.a$d */
    /* JADX INFO: compiled from: MusicApp */
    public final class d {

        /* JADX INFO: renamed from: a */
        public final String f4378a;

        /* JADX INFO: renamed from: b */
        public final long[] f4379b;

        /* JADX INFO: renamed from: c */
        public final File[] f4380c;

        /* JADX INFO: renamed from: d */
        public final File[] f4381d;

        /* JADX INFO: renamed from: e */
        public boolean f4382e;

        /* JADX INFO: renamed from: f */
        public c f4383f;

        public d(String str) {
            this.f4378a = str;
            int i10 = C1411a.this.f4366g;
            this.f4379b = new long[i10];
            this.f4380c = new File[i10];
            this.f4381d = new File[i10];
            StringBuilder sb2 = new StringBuilder(str);
            sb2.append('.');
            int length = sb2.length();
            for (int i11 = 0; i11 < C1411a.this.f4366g; i11++) {
                sb2.append(i11);
                File[] fileArr = this.f4380c;
                String string = sb2.toString();
                File file = C1411a.this.f4360a;
                fileArr[i11] = new File(file, string);
                sb2.append(".tmp");
                this.f4381d[i11] = new File(file, sb2.toString());
                sb2.setLength(length);
            }
        }

        /* JADX INFO: renamed from: a */
        public final String m2427a() throws IOException {
            StringBuilder sb2 = new StringBuilder();
            for (long j10 : this.f4379b) {
                sb2.append(' ');
                sb2.append(j10);
            }
            return sb2.toString();
        }
    }

    /* JADX INFO: renamed from: Fc.a$e */
    /* JADX INFO: compiled from: MusicApp */
    public final class e {

        /* JADX INFO: renamed from: a */
        public final File[] f4385a;

        public e(File[] fileArr) {
            this.f4385a = fileArr;
        }
    }

    public C1411a(File file, long j10) {
        this.f4360a = file;
        this.f4361b = new File(file, "journal");
        this.f4362c = new File(file, "journal.tmp");
        this.f4363d = new File(file, "journal.bkp");
        this.f4365f = j10;
    }

    /* JADX INFO: renamed from: a */
    public static void m2411a(C1411a c1411a, c cVar, boolean z10) throws IOException {
        synchronized (c1411a) {
            d dVar = cVar.f4374a;
            if (dVar.f4383f != cVar) {
                throw new IllegalStateException();
            }
            if (z10 && !dVar.f4382e) {
                for (int i10 = 0; i10 < c1411a.f4366g; i10++) {
                    if (!cVar.f4375b[i10]) {
                        cVar.m2425a();
                        throw new IllegalStateException("Newly created entry didn't create value for index " + i10);
                    }
                    if (!dVar.f4381d[i10].exists()) {
                        cVar.m2425a();
                        return;
                    }
                }
            }
            for (int i11 = 0; i11 < c1411a.f4366g; i11++) {
                File file = dVar.f4381d[i11];
                if (!z10) {
                    m2413c(file);
                } else if (file.exists()) {
                    File file2 = dVar.f4380c[i11];
                    file.renameTo(file2);
                    long j10 = dVar.f4379b[i11];
                    long length = file2.length();
                    dVar.f4379b[i11] = length;
                    c1411a.f4367h = (c1411a.f4367h - j10) + length;
                }
            }
            c1411a.f4370l++;
            dVar.f4383f = null;
            if (dVar.f4382e || z10) {
                dVar.f4382e = true;
                c1411a.f4368j.append((CharSequence) "CLEAN");
                c1411a.f4368j.append(' ');
                c1411a.f4368j.append((CharSequence) dVar.f4378a);
                c1411a.f4368j.append((CharSequence) dVar.m2427a());
                c1411a.f4368j.append('\n');
                if (z10) {
                    c1411a.f4371x++;
                }
            } else {
                c1411a.f4369k.remove(dVar.f4378a);
                c1411a.f4368j.append((CharSequence) "REMOVE");
                c1411a.f4368j.append(' ');
                c1411a.f4368j.append((CharSequence) dVar.f4378a);
                c1411a.f4368j.append('\n');
            }
            m2414i(c1411a.f4368j);
            if (c1411a.f4367h > c1411a.f4365f || c1411a.m2419k()) {
                c1411a.f4372y.submit(c1411a.f4359H);
            }
        }
    }

    @TargetApi(26)
    /* JADX INFO: renamed from: b */
    public static void m2412b(BufferedWriter bufferedWriter) throws IOException {
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            bufferedWriter.close();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m2413c(File file) throws IOException {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    @TargetApi(26)
    /* JADX INFO: renamed from: i */
    public static void m2414i(BufferedWriter bufferedWriter) throws IOException {
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            bufferedWriter.flush();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    /* JADX INFO: renamed from: l */
    public static C1411a m2415l(File file, long j10) throws IOException {
        if (j10 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        File file2 = new File(file, "journal.bkp");
        if (file2.exists()) {
            File file3 = new File(file, "journal");
            if (file3.exists()) {
                file2.delete();
            } else {
                m2416r(file2, file3, false);
            }
        }
        C1411a c1411a = new C1411a(file, j10);
        if (c1411a.f4361b.exists()) {
            try {
                c1411a.m2421n();
                c1411a.m2420m();
                return c1411a;
            } catch (IOException e10) {
                System.out.println("DiskLruCache " + file + " is corrupt: " + e10.getMessage() + ", removing");
                c1411a.close();
                C1413c.m2429a(c1411a.f4360a);
            }
        }
        file.mkdirs();
        C1411a c1411a2 = new C1411a(file, j10);
        c1411a2.m2423p();
        return c1411a2;
    }

    /* JADX INFO: renamed from: r */
    public static void m2416r(File file, File file2, boolean z10) throws IOException {
        if (z10) {
            m2413c(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() throws IOException {
        try {
            if (this.f4368j == null) {
                return;
            }
            Iterator it = new ArrayList(this.f4369k.values()).iterator();
            while (it.hasNext()) {
                c cVar = ((d) it.next()).f4383f;
                if (cVar != null) {
                    cVar.m2425a();
                }
            }
            m2424t();
            m2412b(this.f4368j);
            this.f4368j = null;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: h */
    public final c m2417h(String str) throws IOException {
        synchronized (this) {
            try {
                if (this.f4368j == null) {
                    throw new IllegalStateException("cache is closed");
                }
                d dVar = this.f4369k.get(str);
                if (dVar == null) {
                    dVar = new d(str);
                    this.f4369k.put(str, dVar);
                } else if (dVar.f4383f != null) {
                    return null;
                }
                c cVar = new c(dVar);
                dVar.f4383f = cVar;
                this.f4368j.append((CharSequence) "DIRTY");
                this.f4368j.append(' ');
                this.f4368j.append((CharSequence) str);
                this.f4368j.append('\n');
                m2414i(this.f4368j);
                return cVar;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public final synchronized e m2418j(String str) throws IOException {
        if (this.f4368j == null) {
            throw new IllegalStateException("cache is closed");
        }
        d dVar = this.f4369k.get(str);
        if (dVar == null) {
            return null;
        }
        if (!dVar.f4382e) {
            return null;
        }
        for (File file : dVar.f4380c) {
            if (!file.exists()) {
                return null;
            }
        }
        this.f4370l++;
        this.f4368j.append((CharSequence) "READ");
        this.f4368j.append(' ');
        this.f4368j.append((CharSequence) str);
        this.f4368j.append('\n');
        if (m2419k()) {
            this.f4372y.submit(this.f4359H);
        }
        return new e(dVar.f4380c);
    }

    /* JADX INFO: renamed from: k */
    public final boolean m2419k() {
        int i10 = this.f4370l;
        return i10 >= 2000 && i10 >= this.f4369k.size();
    }

    /* JADX INFO: renamed from: m */
    public final void m2420m() throws IOException {
        m2413c(this.f4362c);
        Iterator<d> it = this.f4369k.values().iterator();
        while (it.hasNext()) {
            d next = it.next();
            c cVar = next.f4383f;
            int i10 = this.f4366g;
            int i11 = 0;
            if (cVar == null) {
                while (i11 < i10) {
                    this.f4367h += next.f4379b[i11];
                    i11++;
                }
            } else {
                next.f4383f = null;
                while (i11 < i10) {
                    m2413c(next.f4380c[i11]);
                    m2413c(next.f4381d[i11]);
                    i11++;
                }
                it.remove();
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m2421n() throws IOException {
        File file = this.f4361b;
        C1412b c1412b = new C1412b(new FileInputStream(file), C1413c.f4392a);
        try {
            String strM2428a = c1412b.m2428a();
            String strM2428a2 = c1412b.m2428a();
            String strM2428a3 = c1412b.m2428a();
            String strM2428a4 = c1412b.m2428a();
            String strM2428a5 = c1412b.m2428a();
            if (!"libcore.io.DiskLruCache".equals(strM2428a) || !"1".equals(strM2428a2) || !Integer.toString(this.f4364e).equals(strM2428a3) || !Integer.toString(this.f4366g).equals(strM2428a4) || !"".equals(strM2428a5)) {
                throw new IOException("unexpected journal header: [" + strM2428a + ", " + strM2428a2 + ", " + strM2428a4 + ", " + strM2428a5 + "]");
            }
            int i10 = 0;
            while (true) {
                try {
                    m2422o(c1412b.m2428a());
                    i10++;
                } catch (EOFException unused) {
                    this.f4370l = i10 - this.f4369k.size();
                    if (c1412b.f4390e == -1) {
                        m2423p();
                    } else {
                        this.f4368j = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file, true), C1413c.f4392a));
                    }
                    try {
                        c1412b.close();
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
                c1412b.close();
            } catch (RuntimeException e11) {
                throw e11;
            } catch (Exception unused3) {
            }
            throw th2;
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m2422o(String str) throws IOException {
        String strSubstring;
        int iIndexOf = str.indexOf(32);
        if (iIndexOf == -1) {
            throw new IOException("unexpected journal line: ".concat(str));
        }
        int i10 = iIndexOf + 1;
        int iIndexOf2 = str.indexOf(32, i10);
        LinkedHashMap<String, d> linkedHashMap = this.f4369k;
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
                dVar.f4383f = new c(dVar);
                return;
            } else {
                if (iIndexOf2 != -1 || iIndexOf != 4 || !str.startsWith("READ")) {
                    throw new IOException("unexpected journal line: ".concat(str));
                }
                return;
            }
        }
        String[] strArrSplit = str.substring(iIndexOf2 + 1).split(" ");
        dVar.f4382e = true;
        dVar.f4383f = null;
        if (strArrSplit.length != C1411a.this.f4366g) {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArrSplit));
        }
        for (int i11 = 0; i11 < strArrSplit.length; i11++) {
            try {
                dVar.f4379b[i11] = Long.parseLong(strArrSplit[i11]);
            } catch (NumberFormatException unused) {
                throw new IOException("unexpected journal line: " + Arrays.toString(strArrSplit));
            }
        }
    }

    /* JADX INFO: renamed from: p */
    public final synchronized void m2423p() throws IOException {
        try {
            BufferedWriter bufferedWriter = this.f4368j;
            if (bufferedWriter != null) {
                m2412b(bufferedWriter);
            }
            BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f4362c), C1413c.f4392a));
            try {
                bufferedWriter2.write("libcore.io.DiskLruCache");
                bufferedWriter2.write("\n");
                bufferedWriter2.write("1");
                bufferedWriter2.write("\n");
                bufferedWriter2.write(Integer.toString(this.f4364e));
                bufferedWriter2.write("\n");
                bufferedWriter2.write(Integer.toString(this.f4366g));
                bufferedWriter2.write("\n");
                bufferedWriter2.write("\n");
                for (d dVar : this.f4369k.values()) {
                    if (dVar.f4383f != null) {
                        bufferedWriter2.write("DIRTY " + dVar.f4378a + '\n');
                    } else {
                        bufferedWriter2.write("CLEAN " + dVar.f4378a + dVar.m2427a() + '\n');
                    }
                }
                m2412b(bufferedWriter2);
                if (this.f4361b.exists()) {
                    m2416r(this.f4361b, this.f4363d, true);
                }
                m2416r(this.f4362c, this.f4361b, false);
                this.f4363d.delete();
                this.f4368j = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f4361b, true), C1413c.f4392a));
            } catch (Throwable th2) {
                m2412b(bufferedWriter2);
                throw th2;
            }
        } catch (Throwable th3) {
            throw th3;
        }
    }

    /* JADX INFO: renamed from: t */
    public final void m2424t() throws IOException {
        while (this.f4367h > this.f4365f) {
            String key = this.f4369k.entrySet().iterator().next().getKey();
            synchronized (this) {
                try {
                    if (this.f4368j == null) {
                        throw new IllegalStateException("cache is closed");
                    }
                    d dVar = this.f4369k.get(key);
                    if (dVar != null && dVar.f4383f == null) {
                        for (int i10 = 0; i10 < this.f4366g; i10++) {
                            File file = dVar.f4380c[i10];
                            if (file.exists() && !file.delete()) {
                                throw new IOException("failed to delete " + file);
                            }
                            long j10 = this.f4367h;
                            long[] jArr = dVar.f4379b;
                            this.f4367h = j10 - jArr[i10];
                            jArr[i10] = 0;
                        }
                        this.f4370l++;
                        this.f4368j.append((CharSequence) "REMOVE");
                        this.f4368j.append(' ');
                        this.f4368j.append((CharSequence) key);
                        this.f4368j.append('\n');
                        this.f4369k.remove(key);
                        if (m2419k()) {
                            this.f4372y.submit(this.f4359H);
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }
}
