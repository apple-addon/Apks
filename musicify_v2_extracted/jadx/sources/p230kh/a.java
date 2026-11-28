package p230kh;

import F9.j;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements Closeable {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public static final Pattern f62913L = Pattern.compile("[a-z0-9_-]{1,64}");

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public static final b f62914M = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f62916a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final File f62917b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final File f62918c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final File f62919d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f62920e;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public BufferedWriter f62924j;
    public int l;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f62923h = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final LinkedHashMap<String, d> f62925k = new LinkedHashMap<>(0, 0.75f, true);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public long f62926x = 0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final ThreadPoolExecutor f62927y = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue());

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final CallableC0743a f62915H = new CallableC0743a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f62922g = 1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f62921f = 104857600;

    /* JADX INFO: renamed from: kh.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public class CallableC0743a implements Callable<Void> {
        public CallableC0743a() {
        }

        @Override // java.util.concurrent.Callable
        public final Void call() throws Exception {
            synchronized (a.this) {
                try {
                    a aVar = a.this;
                    if (aVar.f62924j == null) {
                        return null;
                    }
                    aVar.r();
                    if (a.this.i()) {
                        a.this.n();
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
    public final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final d f62929a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean[] f62930b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f62931c;

        public c(d dVar) {
            this.f62929a = dVar;
            this.f62930b = dVar.f62936c ? null : new boolean[a.this.f62922g];
        }

        public final void a() throws IOException {
            a.a(a.this, this, false);
        }

        public final OutputStream b() throws IOException {
            FileOutputStream fileOutputStream;
            C0744a c0744a;
            synchronized (a.this) {
                try {
                    d dVar = this.f62929a;
                    if (dVar.f62937d != this) {
                        throw new IllegalStateException();
                    }
                    if (!dVar.f62936c) {
                        this.f62930b[0] = true;
                    }
                    File fileB = dVar.b(0);
                    try {
                        fileOutputStream = new FileOutputStream(fileB);
                    } catch (FileNotFoundException unused) {
                        a.this.f62916a.mkdirs();
                        try {
                            fileOutputStream = new FileOutputStream(fileB);
                        } catch (FileNotFoundException unused2) {
                            return a.f62914M;
                        }
                    }
                    c0744a = new C0744a(fileOutputStream);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return c0744a;
        }

        public final void c(String str) throws Throwable {
            OutputStreamWriter outputStreamWriter = null;
            try {
                OutputStreamWriter outputStreamWriter2 = new OutputStreamWriter(b(), p230kh.c.f62947b);
                try {
                    outputStreamWriter2.write(str);
                    p230kh.c.a(outputStreamWriter2);
                } catch (Throwable th2) {
                    th = th2;
                    outputStreamWriter = outputStreamWriter2;
                    p230kh.c.a(outputStreamWriter);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }

        /* JADX INFO: renamed from: kh.a$c$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public class C0744a extends FilterOutputStream {
            public C0744a(FileOutputStream fileOutputStream) {
                super(fileOutputStream);
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
            public final void close() {
                try {
                    ((FilterOutputStream) this).out.close();
                } catch (IOException unused) {
                    c.this.f62931c = true;
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Flushable
            public final void flush() {
                try {
                    ((FilterOutputStream) this).out.flush();
                } catch (IOException unused) {
                    c.this.f62931c = true;
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public final void write(int i10) {
                try {
                    ((FilterOutputStream) this).out.write(i10);
                } catch (IOException unused) {
                    c.this.f62931c = true;
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public final void write(byte[] bArr, int i10, int i11) {
                try {
                    ((FilterOutputStream) this).out.write(bArr, i10, i11);
                } catch (IOException unused) {
                    c.this.f62931c = true;
                }
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f62934a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long[] f62935b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f62936c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public c f62937d;

        public d(String str) {
            this.f62934a = str;
            this.f62935b = new long[a.this.f62922g];
        }

        public final File a(int i10) {
            return new File(a.this.f62916a, this.f62934a + "." + i10);
        }

        public final File b(int i10) {
            return new File(a.this.f62916a, this.f62934a + "." + i10 + ".tmp");
        }

        public final String c() throws IOException {
            StringBuilder sb2 = new StringBuilder();
            for (long j10 : this.f62935b) {
                sb2.append(' ');
                sb2.append(j10);
            }
            return sb2.toString();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class e implements Closeable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final InputStream[] f62939a;

        public e(InputStream[] inputStreamArr) {
            this.f62939a = inputStreamArr;
        }

        public final String a() throws IOException {
            InputStreamReader inputStreamReader = new InputStreamReader(this.f62939a[0], p230kh.c.f62947b);
            try {
                StringWriter stringWriter = new StringWriter();
                char[] cArr = new char[1024];
                while (true) {
                    int i10 = inputStreamReader.read(cArr);
                    if (i10 == -1) {
                        return stringWriter.toString();
                    }
                    stringWriter.write(cArr, 0, i10);
                }
            } finally {
                inputStreamReader.close();
            }
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            for (InputStream inputStream : this.f62939a) {
                p230kh.c.a(inputStream);
            }
        }
    }

    public a(int i10, File file) {
        this.f62916a = file;
        this.f62920e = i10;
        this.f62917b = new File(file, "journal");
        this.f62918c = new File(file, "journal.tmp");
        this.f62919d = new File(file, "journal.bkp");
    }

    public static void a(a aVar, c cVar, boolean z10) throws IOException {
        synchronized (aVar) {
            d dVar = cVar.f62929a;
            if (dVar.f62937d != cVar) {
                throw new IllegalStateException();
            }
            if (z10 && !dVar.f62936c) {
                for (int i10 = 0; i10 < aVar.f62922g; i10++) {
                    if (!cVar.f62930b[i10]) {
                        cVar.a();
                        throw new IllegalStateException("Newly created entry didn't create value for index " + i10);
                    }
                    if (!dVar.b(i10).exists()) {
                        cVar.a();
                        return;
                    }
                }
            }
            for (int i11 = 0; i11 < aVar.f62922g; i11++) {
                File fileB = dVar.b(i11);
                if (!z10) {
                    b(fileB);
                } else if (fileB.exists()) {
                    File fileA = dVar.a(i11);
                    fileB.renameTo(fileA);
                    long j10 = dVar.f62935b[i11];
                    long length = fileA.length();
                    dVar.f62935b[i11] = length;
                    aVar.f62923h = (aVar.f62923h - j10) + length;
                }
            }
            aVar.l++;
            dVar.f62937d = null;
            if (dVar.f62936c || z10) {
                dVar.f62936c = true;
                aVar.f62924j.write("CLEAN " + dVar.f62934a + dVar.c() + '\n');
                if (z10) {
                    aVar.f62926x++;
                }
            } else {
                aVar.f62925k.remove(dVar.f62934a);
                aVar.f62924j.write("REMOVE " + dVar.f62934a + '\n');
            }
            aVar.f62924j.flush();
            if (aVar.f62923h > aVar.f62921f || aVar.i()) {
                aVar.f62927y.submit(aVar.f62915H);
            }
        }
    }

    public static void b(File file) throws IOException {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    public static a j(int i10, File file) throws IOException {
        File file2 = new File(file, "journal.bkp");
        if (file2.exists()) {
            File file3 = new File(file, "journal");
            if (file3.exists()) {
                file2.delete();
            } else {
                p(file2, file3, false);
            }
        }
        a aVar = new a(i10, file);
        File file4 = aVar.f62917b;
        if (file4.exists()) {
            try {
                aVar.l();
                aVar.k();
                aVar.f62924j = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file4, true), p230kh.c.f62946a));
                return aVar;
            } catch (IOException e10) {
                System.out.println("DiskLruCache " + file + " is corrupt: " + e10.getMessage() + ", removing");
                aVar.close();
                p230kh.c.b(aVar.f62916a);
            }
        }
        file.mkdirs();
        a aVar2 = new a(i10, file);
        aVar2.n();
        return aVar2;
    }

    public static void p(File file, File file2, boolean z10) throws IOException {
        if (z10) {
            b(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }

    public static void t(String str) {
        if (!f62913L.matcher(str).matches()) {
            throw new IllegalArgumentException(j.c("keys must match regex [a-z0-9_-]{1,64}: \"", str, "\""));
        }
    }

    public final c c(String str) throws IOException {
        synchronized (this) {
            try {
                if (this.f62924j == null) {
                    throw new IllegalStateException("cache is closed");
                }
                t(str);
                d dVar = this.f62925k.get(str);
                if (dVar == null) {
                    dVar = new d(str);
                    this.f62925k.put(str, dVar);
                } else if (dVar.f62937d != null) {
                    return null;
                }
                c cVar = new c(dVar);
                dVar.f62937d = cVar;
                this.f62924j.write("DIRTY " + str + '\n');
                this.f62924j.flush();
                return cVar;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() throws IOException {
        try {
            if (this.f62924j == null) {
                return;
            }
            Iterator it = new ArrayList(this.f62925k.values()).iterator();
            while (it.hasNext()) {
                c cVar = ((d) it.next()).f62937d;
                if (cVar != null) {
                    cVar.a();
                }
            }
            r();
            this.f62924j.close();
            this.f62924j = null;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized e h(String str) throws IOException {
        InputStream inputStream;
        if (this.f62924j == null) {
            throw new IllegalStateException("cache is closed");
        }
        t(str);
        d dVar = this.f62925k.get(str);
        if (dVar == null) {
            return null;
        }
        if (!dVar.f62936c) {
            return null;
        }
        InputStream[] inputStreamArr = new InputStream[this.f62922g];
        for (int i10 = 0; i10 < this.f62922g; i10++) {
            try {
                inputStreamArr[i10] = new FileInputStream(dVar.a(i10));
            } catch (FileNotFoundException unused) {
                for (int i11 = 0; i11 < this.f62922g && (inputStream = inputStreamArr[i11]) != null; i11++) {
                    p230kh.c.a(inputStream);
                }
                return null;
            }
        }
        this.l++;
        this.f62924j.append((CharSequence) ("READ " + str + '\n'));
        if (i()) {
            this.f62927y.submit(this.f62915H);
        }
        return new e(inputStreamArr);
    }

    public final boolean i() {
        int i10 = this.l;
        return i10 >= 2000 && i10 >= this.f62925k.size();
    }

    public final void k() throws IOException {
        b(this.f62918c);
        Iterator<d> it = this.f62925k.values().iterator();
        while (it.hasNext()) {
            d next = it.next();
            c cVar = next.f62937d;
            int i10 = this.f62922g;
            int i11 = 0;
            if (cVar == null) {
                while (i11 < i10) {
                    this.f62923h += next.f62935b[i11];
                    i11++;
                }
            } else {
                next.f62937d = null;
                while (i11 < i10) {
                    b(next.a(i11));
                    b(next.b(i11));
                    i11++;
                }
                it.remove();
            }
        }
    }

    public final void l() throws IOException {
        p230kh.b bVar = new p230kh.b(new FileInputStream(this.f62917b), p230kh.c.f62946a);
        try {
            String strA = bVar.a();
            String strA2 = bVar.a();
            String strA3 = bVar.a();
            String strA4 = bVar.a();
            String strA5 = bVar.a();
            if (!"libcore.io.DiskLruCache".equals(strA) || !"1".equals(strA2) || !Integer.toString(this.f62920e).equals(strA3) || !Integer.toString(this.f62922g).equals(strA4) || !"".equals(strA5)) {
                throw new IOException("unexpected journal header: [" + strA + ", " + strA2 + ", " + strA4 + ", " + strA5 + "]");
            }
            int i10 = 0;
            while (true) {
                try {
                    m(bVar.a());
                    i10++;
                } catch (EOFException unused) {
                    this.l = i10 - this.f62925k.size();
                    p230kh.c.a(bVar);
                    return;
                }
            }
        } catch (Throwable th2) {
            p230kh.c.a(bVar);
            throw th2;
        }
    }

    public final void m(String str) throws IOException {
        String strSubstring;
        int iIndexOf = str.indexOf(32);
        if (iIndexOf == -1) {
            throw new IOException("unexpected journal line: ".concat(str));
        }
        int i10 = iIndexOf + 1;
        int iIndexOf2 = str.indexOf(32, i10);
        LinkedHashMap<String, d> linkedHashMap = this.f62925k;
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
                dVar.f62937d = new c(dVar);
                return;
            } else {
                if (iIndexOf2 != -1 || iIndexOf != 4 || !str.startsWith("READ")) {
                    throw new IOException("unexpected journal line: ".concat(str));
                }
                return;
            }
        }
        String[] strArrSplit = str.substring(iIndexOf2 + 1).split(" ");
        dVar.f62936c = true;
        dVar.f62937d = null;
        if (strArrSplit.length != a.this.f62922g) {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArrSplit));
        }
        for (int i11 = 0; i11 < strArrSplit.length; i11++) {
            try {
                dVar.f62935b[i11] = Long.parseLong(strArrSplit[i11]);
            } catch (NumberFormatException unused) {
                throw new IOException("unexpected journal line: " + Arrays.toString(strArrSplit));
            }
        }
    }

    public final synchronized void n() throws IOException {
        try {
            BufferedWriter bufferedWriter = this.f62924j;
            if (bufferedWriter != null) {
                bufferedWriter.close();
            }
            BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f62918c), p230kh.c.f62946a));
            try {
                bufferedWriter2.write("libcore.io.DiskLruCache");
                bufferedWriter2.write("\n");
                bufferedWriter2.write("1");
                bufferedWriter2.write("\n");
                bufferedWriter2.write(Integer.toString(this.f62920e));
                bufferedWriter2.write("\n");
                bufferedWriter2.write(Integer.toString(this.f62922g));
                bufferedWriter2.write("\n");
                bufferedWriter2.write("\n");
                for (d dVar : this.f62925k.values()) {
                    if (dVar.f62937d != null) {
                        bufferedWriter2.write("DIRTY " + dVar.f62934a + '\n');
                    } else {
                        bufferedWriter2.write("CLEAN " + dVar.f62934a + dVar.c() + '\n');
                    }
                }
                bufferedWriter2.close();
                if (this.f62917b.exists()) {
                    p(this.f62917b, this.f62919d, true);
                }
                p(this.f62918c, this.f62917b, false);
                this.f62919d.delete();
                this.f62924j = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f62917b, true), p230kh.c.f62946a));
            } catch (Throwable th2) {
                bufferedWriter2.close();
                throw th2;
            }
        } catch (Throwable th3) {
            throw th3;
        }
    }

    public final synchronized void o(String str) throws IOException {
        try {
            if (this.f62924j == null) {
                throw new IllegalStateException("cache is closed");
            }
            t(str);
            d dVar = this.f62925k.get(str);
            if (dVar != null && dVar.f62937d == null) {
                for (int i10 = 0; i10 < this.f62922g; i10++) {
                    File fileA = dVar.a(i10);
                    if (fileA.exists() && !fileA.delete()) {
                        throw new IOException("failed to delete " + fileA);
                    }
                    long j10 = this.f62923h;
                    long[] jArr = dVar.f62935b;
                    this.f62923h = j10 - jArr[i10];
                    jArr[i10] = 0;
                }
                this.l++;
                this.f62924j.append((CharSequence) ("REMOVE " + str + '\n'));
                this.f62925k.remove(str);
                if (i()) {
                    this.f62927y.submit(this.f62915H);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final void r() throws IOException {
        while (this.f62923h > this.f62921f) {
            o(this.f62925k.entrySet().iterator().next().getKey());
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b extends OutputStream {
        @Override // java.io.OutputStream
        public final void write(int i10) throws IOException {
        }
    }
}
