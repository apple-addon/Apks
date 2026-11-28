package kh;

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
import p118F9.C1364j;

/* JADX INFO: renamed from: kh.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C19948a implements Closeable {

    /* JADX INFO: renamed from: L */
    public static final Pattern f64530L = Pattern.compile("[a-z0-9_-]{1,64}");

    /* JADX INFO: renamed from: M */
    public static final b f64531M = new b();

    /* JADX INFO: renamed from: a */
    public final File f64533a;

    /* JADX INFO: renamed from: b */
    public final File f64534b;

    /* JADX INFO: renamed from: c */
    public final File f64535c;

    /* JADX INFO: renamed from: d */
    public final File f64536d;

    /* JADX INFO: renamed from: e */
    public final int f64537e;

    /* JADX INFO: renamed from: j */
    public BufferedWriter f64541j;

    /* JADX INFO: renamed from: l */
    public int f64543l;

    /* JADX INFO: renamed from: h */
    public long f64540h = 0;

    /* JADX INFO: renamed from: k */
    public final LinkedHashMap<String, d> f64542k = new LinkedHashMap<>(0, 0.75f, true);

    /* JADX INFO: renamed from: x */
    public long f64544x = 0;

    /* JADX INFO: renamed from: y */
    public final ThreadPoolExecutor f64545y = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue());

    /* JADX INFO: renamed from: H */
    public final a f64532H = new a();

    /* JADX INFO: renamed from: g */
    public final int f64539g = 1;

    /* JADX INFO: renamed from: f */
    public final long f64538f = 104857600;

    /* JADX INFO: renamed from: kh.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements Callable<Void> {
        public a() {
        }

        @Override // java.util.concurrent.Callable
        public final Void call() throws Exception {
            synchronized (C19948a.this) {
                try {
                    C19948a c19948a = C19948a.this;
                    if (c19948a.f64541j == null) {
                        return null;
                    }
                    c19948a.m26436r();
                    if (C19948a.this.m26430i()) {
                        C19948a.this.m26434n();
                        C19948a.this.f64543l = 0;
                    }
                    return null;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: renamed from: kh.a$c */
    /* JADX INFO: compiled from: MusicApp */
    public final class c {

        /* JADX INFO: renamed from: a */
        public final d f64547a;

        /* JADX INFO: renamed from: b */
        public final boolean[] f64548b;

        /* JADX INFO: renamed from: c */
        public boolean f64549c;

        public c(d dVar) {
            this.f64547a = dVar;
            this.f64548b = dVar.f64554c ? null : new boolean[C19948a.this.f64539g];
        }

        /* JADX INFO: renamed from: a */
        public final void m26437a() throws IOException {
            C19948a.m26423a(C19948a.this, this, false);
        }

        /* JADX INFO: renamed from: b */
        public final OutputStream m26438b() throws IOException {
            FileOutputStream fileOutputStream;
            a aVar;
            synchronized (C19948a.this) {
                try {
                    d dVar = this.f64547a;
                    if (dVar.f64555d != this) {
                        throw new IllegalStateException();
                    }
                    if (!dVar.f64554c) {
                        this.f64548b[0] = true;
                    }
                    File fileM26441b = dVar.m26441b(0);
                    try {
                        fileOutputStream = new FileOutputStream(fileM26441b);
                    } catch (FileNotFoundException unused) {
                        C19948a.this.f64533a.mkdirs();
                        try {
                            fileOutputStream = new FileOutputStream(fileM26441b);
                        } catch (FileNotFoundException unused2) {
                            return C19948a.f64531M;
                        }
                    }
                    aVar = new a(fileOutputStream);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return aVar;
        }

        /* JADX INFO: renamed from: c */
        public final void m26439c(String str) throws Throwable {
            OutputStreamWriter outputStreamWriter = null;
            try {
                OutputStreamWriter outputStreamWriter2 = new OutputStreamWriter(m26438b(), C19950c.f64565b);
                try {
                    outputStreamWriter2.write(str);
                    C19950c.m26445a(outputStreamWriter2);
                } catch (Throwable th2) {
                    th = th2;
                    outputStreamWriter = outputStreamWriter2;
                    C19950c.m26445a(outputStreamWriter);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }

        /* JADX INFO: renamed from: kh.a$c$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a extends FilterOutputStream {
            public a(FileOutputStream fileOutputStream) {
                super(fileOutputStream);
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
            public final void close() {
                try {
                    ((FilterOutputStream) this).out.close();
                } catch (IOException unused) {
                    c.this.f64549c = true;
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Flushable
            public final void flush() {
                try {
                    ((FilterOutputStream) this).out.flush();
                } catch (IOException unused) {
                    c.this.f64549c = true;
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public final void write(int i10) {
                try {
                    ((FilterOutputStream) this).out.write(i10);
                } catch (IOException unused) {
                    c.this.f64549c = true;
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public final void write(byte[] bArr, int i10, int i11) {
                try {
                    ((FilterOutputStream) this).out.write(bArr, i10, i11);
                } catch (IOException unused) {
                    c.this.f64549c = true;
                }
            }
        }
    }

    /* JADX INFO: renamed from: kh.a$d */
    /* JADX INFO: compiled from: MusicApp */
    public final class d {

        /* JADX INFO: renamed from: a */
        public final String f64552a;

        /* JADX INFO: renamed from: b */
        public final long[] f64553b;

        /* JADX INFO: renamed from: c */
        public boolean f64554c;

        /* JADX INFO: renamed from: d */
        public c f64555d;

        public d(String str) {
            this.f64552a = str;
            this.f64553b = new long[C19948a.this.f64539g];
        }

        /* JADX INFO: renamed from: a */
        public final File m26440a(int i10) {
            return new File(C19948a.this.f64533a, this.f64552a + "." + i10);
        }

        /* JADX INFO: renamed from: b */
        public final File m26441b(int i10) {
            return new File(C19948a.this.f64533a, this.f64552a + "." + i10 + ".tmp");
        }

        /* JADX INFO: renamed from: c */
        public final String m26442c() throws IOException {
            StringBuilder sb2 = new StringBuilder();
            for (long j10 : this.f64553b) {
                sb2.append(' ');
                sb2.append(j10);
            }
            return sb2.toString();
        }
    }

    /* JADX INFO: renamed from: kh.a$e */
    /* JADX INFO: compiled from: MusicApp */
    public final class e implements Closeable {

        /* JADX INFO: renamed from: a */
        public final InputStream[] f64557a;

        public e(InputStream[] inputStreamArr) {
            this.f64557a = inputStreamArr;
        }

        /* JADX INFO: renamed from: a */
        public final String m26443a() throws IOException {
            InputStreamReader inputStreamReader = new InputStreamReader(this.f64557a[0], C19950c.f64565b);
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
            for (InputStream inputStream : this.f64557a) {
                C19950c.m26445a(inputStream);
            }
        }
    }

    public C19948a(int i10, File file) {
        this.f64533a = file;
        this.f64537e = i10;
        this.f64534b = new File(file, "journal");
        this.f64535c = new File(file, "journal.tmp");
        this.f64536d = new File(file, "journal.bkp");
    }

    /* JADX INFO: renamed from: a */
    public static void m26423a(C19948a c19948a, c cVar, boolean z10) throws IOException {
        synchronized (c19948a) {
            d dVar = cVar.f64547a;
            if (dVar.f64555d != cVar) {
                throw new IllegalStateException();
            }
            if (z10 && !dVar.f64554c) {
                for (int i10 = 0; i10 < c19948a.f64539g; i10++) {
                    if (!cVar.f64548b[i10]) {
                        cVar.m26437a();
                        throw new IllegalStateException("Newly created entry didn't create value for index " + i10);
                    }
                    if (!dVar.m26441b(i10).exists()) {
                        cVar.m26437a();
                        return;
                    }
                }
            }
            for (int i11 = 0; i11 < c19948a.f64539g; i11++) {
                File fileM26441b = dVar.m26441b(i11);
                if (!z10) {
                    m26424b(fileM26441b);
                } else if (fileM26441b.exists()) {
                    File fileM26440a = dVar.m26440a(i11);
                    fileM26441b.renameTo(fileM26440a);
                    long j10 = dVar.f64553b[i11];
                    long length = fileM26440a.length();
                    dVar.f64553b[i11] = length;
                    c19948a.f64540h = (c19948a.f64540h - j10) + length;
                }
            }
            c19948a.f64543l++;
            dVar.f64555d = null;
            if (dVar.f64554c || z10) {
                dVar.f64554c = true;
                c19948a.f64541j.write("CLEAN " + dVar.f64552a + dVar.m26442c() + '\n');
                if (z10) {
                    c19948a.f64544x++;
                }
            } else {
                c19948a.f64542k.remove(dVar.f64552a);
                c19948a.f64541j.write("REMOVE " + dVar.f64552a + '\n');
            }
            c19948a.f64541j.flush();
            if (c19948a.f64540h > c19948a.f64538f || c19948a.m26430i()) {
                c19948a.f64545y.submit(c19948a.f64532H);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m26424b(File file) throws IOException {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    /* JADX INFO: renamed from: j */
    public static C19948a m26425j(int i10, File file) throws IOException {
        File file2 = new File(file, "journal.bkp");
        if (file2.exists()) {
            File file3 = new File(file, "journal");
            if (file3.exists()) {
                file2.delete();
            } else {
                m26426p(file2, file3, false);
            }
        }
        C19948a c19948a = new C19948a(i10, file);
        File file4 = c19948a.f64534b;
        if (file4.exists()) {
            try {
                c19948a.m26432l();
                c19948a.m26431k();
                c19948a.f64541j = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file4, true), C19950c.f64564a));
                return c19948a;
            } catch (IOException e10) {
                System.out.println("DiskLruCache " + file + " is corrupt: " + e10.getMessage() + ", removing");
                c19948a.close();
                C19950c.m26446b(c19948a.f64533a);
            }
        }
        file.mkdirs();
        C19948a c19948a2 = new C19948a(i10, file);
        c19948a2.m26434n();
        return c19948a2;
    }

    /* JADX INFO: renamed from: p */
    public static void m26426p(File file, File file2, boolean z10) throws IOException {
        if (z10) {
            m26424b(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }

    /* JADX INFO: renamed from: t */
    public static void m26427t(String str) {
        if (!f64530L.matcher(str).matches()) {
            throw new IllegalArgumentException(C1364j.m2297c("keys must match regex [a-z0-9_-]{1,64}: \"", str, "\""));
        }
    }

    /* JADX INFO: renamed from: c */
    public final c m26428c(String str) throws IOException {
        synchronized (this) {
            try {
                if (this.f64541j == null) {
                    throw new IllegalStateException("cache is closed");
                }
                m26427t(str);
                d dVar = this.f64542k.get(str);
                if (dVar == null) {
                    dVar = new d(str);
                    this.f64542k.put(str, dVar);
                } else if (dVar.f64555d != null) {
                    return null;
                }
                c cVar = new c(dVar);
                dVar.f64555d = cVar;
                this.f64541j.write("DIRTY " + str + '\n');
                this.f64541j.flush();
                return cVar;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() throws IOException {
        try {
            if (this.f64541j == null) {
                return;
            }
            Iterator it = new ArrayList(this.f64542k.values()).iterator();
            while (it.hasNext()) {
                c cVar = ((d) it.next()).f64555d;
                if (cVar != null) {
                    cVar.m26437a();
                }
            }
            m26436r();
            this.f64541j.close();
            this.f64541j = null;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: h */
    public final synchronized e m26429h(String str) throws IOException {
        InputStream inputStream;
        if (this.f64541j == null) {
            throw new IllegalStateException("cache is closed");
        }
        m26427t(str);
        d dVar = this.f64542k.get(str);
        if (dVar == null) {
            return null;
        }
        if (!dVar.f64554c) {
            return null;
        }
        InputStream[] inputStreamArr = new InputStream[this.f64539g];
        for (int i10 = 0; i10 < this.f64539g; i10++) {
            try {
                inputStreamArr[i10] = new FileInputStream(dVar.m26440a(i10));
            } catch (FileNotFoundException unused) {
                for (int i11 = 0; i11 < this.f64539g && (inputStream = inputStreamArr[i11]) != null; i11++) {
                    C19950c.m26445a(inputStream);
                }
                return null;
            }
        }
        this.f64543l++;
        this.f64541j.append((CharSequence) ("READ " + str + '\n'));
        if (m26430i()) {
            this.f64545y.submit(this.f64532H);
        }
        return new e(inputStreamArr);
    }

    /* JADX INFO: renamed from: i */
    public final boolean m26430i() {
        int i10 = this.f64543l;
        return i10 >= 2000 && i10 >= this.f64542k.size();
    }

    /* JADX INFO: renamed from: k */
    public final void m26431k() throws IOException {
        m26424b(this.f64535c);
        Iterator<d> it = this.f64542k.values().iterator();
        while (it.hasNext()) {
            d next = it.next();
            c cVar = next.f64555d;
            int i10 = this.f64539g;
            int i11 = 0;
            if (cVar == null) {
                while (i11 < i10) {
                    this.f64540h += next.f64553b[i11];
                    i11++;
                }
            } else {
                next.f64555d = null;
                while (i11 < i10) {
                    m26424b(next.m26440a(i11));
                    m26424b(next.m26441b(i11));
                    i11++;
                }
                it.remove();
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m26432l() throws IOException {
        C19949b c19949b = new C19949b(new FileInputStream(this.f64534b), C19950c.f64564a);
        try {
            String strM26444a = c19949b.m26444a();
            String strM26444a2 = c19949b.m26444a();
            String strM26444a3 = c19949b.m26444a();
            String strM26444a4 = c19949b.m26444a();
            String strM26444a5 = c19949b.m26444a();
            if (!"libcore.io.DiskLruCache".equals(strM26444a) || !"1".equals(strM26444a2) || !Integer.toString(this.f64537e).equals(strM26444a3) || !Integer.toString(this.f64539g).equals(strM26444a4) || !"".equals(strM26444a5)) {
                throw new IOException("unexpected journal header: [" + strM26444a + ", " + strM26444a2 + ", " + strM26444a4 + ", " + strM26444a5 + "]");
            }
            int i10 = 0;
            while (true) {
                try {
                    m26433m(c19949b.m26444a());
                    i10++;
                } catch (EOFException unused) {
                    this.f64543l = i10 - this.f64542k.size();
                    C19950c.m26445a(c19949b);
                    return;
                }
            }
        } catch (Throwable th2) {
            C19950c.m26445a(c19949b);
            throw th2;
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m26433m(String str) throws IOException {
        String strSubstring;
        int iIndexOf = str.indexOf(32);
        if (iIndexOf == -1) {
            throw new IOException("unexpected journal line: ".concat(str));
        }
        int i10 = iIndexOf + 1;
        int iIndexOf2 = str.indexOf(32, i10);
        LinkedHashMap<String, d> linkedHashMap = this.f64542k;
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
                dVar.f64555d = new c(dVar);
                return;
            } else {
                if (iIndexOf2 != -1 || iIndexOf != 4 || !str.startsWith("READ")) {
                    throw new IOException("unexpected journal line: ".concat(str));
                }
                return;
            }
        }
        String[] strArrSplit = str.substring(iIndexOf2 + 1).split(" ");
        dVar.f64554c = true;
        dVar.f64555d = null;
        if (strArrSplit.length != C19948a.this.f64539g) {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArrSplit));
        }
        for (int i11 = 0; i11 < strArrSplit.length; i11++) {
            try {
                dVar.f64553b[i11] = Long.parseLong(strArrSplit[i11]);
            } catch (NumberFormatException unused) {
                throw new IOException("unexpected journal line: " + Arrays.toString(strArrSplit));
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public final synchronized void m26434n() throws IOException {
        try {
            BufferedWriter bufferedWriter = this.f64541j;
            if (bufferedWriter != null) {
                bufferedWriter.close();
            }
            BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f64535c), C19950c.f64564a));
            try {
                bufferedWriter2.write("libcore.io.DiskLruCache");
                bufferedWriter2.write("\n");
                bufferedWriter2.write("1");
                bufferedWriter2.write("\n");
                bufferedWriter2.write(Integer.toString(this.f64537e));
                bufferedWriter2.write("\n");
                bufferedWriter2.write(Integer.toString(this.f64539g));
                bufferedWriter2.write("\n");
                bufferedWriter2.write("\n");
                for (d dVar : this.f64542k.values()) {
                    if (dVar.f64555d != null) {
                        bufferedWriter2.write("DIRTY " + dVar.f64552a + '\n');
                    } else {
                        bufferedWriter2.write("CLEAN " + dVar.f64552a + dVar.m26442c() + '\n');
                    }
                }
                bufferedWriter2.close();
                if (this.f64534b.exists()) {
                    m26426p(this.f64534b, this.f64536d, true);
                }
                m26426p(this.f64535c, this.f64534b, false);
                this.f64536d.delete();
                this.f64541j = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f64534b, true), C19950c.f64564a));
            } catch (Throwable th2) {
                bufferedWriter2.close();
                throw th2;
            }
        } catch (Throwable th3) {
            throw th3;
        }
    }

    /* JADX INFO: renamed from: o */
    public final synchronized void m26435o(String str) throws IOException {
        try {
            if (this.f64541j == null) {
                throw new IllegalStateException("cache is closed");
            }
            m26427t(str);
            d dVar = this.f64542k.get(str);
            if (dVar != null && dVar.f64555d == null) {
                for (int i10 = 0; i10 < this.f64539g; i10++) {
                    File fileM26440a = dVar.m26440a(i10);
                    if (fileM26440a.exists() && !fileM26440a.delete()) {
                        throw new IOException("failed to delete " + fileM26440a);
                    }
                    long j10 = this.f64540h;
                    long[] jArr = dVar.f64553b;
                    this.f64540h = j10 - jArr[i10];
                    jArr[i10] = 0;
                }
                this.f64543l++;
                this.f64541j.append((CharSequence) ("REMOVE " + str + '\n'));
                this.f64542k.remove(str);
                if (m26430i()) {
                    this.f64545y.submit(this.f64532H);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: r */
    public final void m26436r() throws IOException {
        while (this.f64540h > this.f64538f) {
            m26435o(this.f64542k.entrySet().iterator().next().getKey());
        }
    }

    /* JADX INFO: renamed from: kh.a$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b extends OutputStream {
        @Override // java.io.OutputStream
        public final void write(int i10) throws IOException {
        }
    }
}
