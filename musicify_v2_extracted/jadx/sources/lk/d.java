package lk;

import Gj.A;
import Gj.n;
import V0.g0;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.Flushable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.logging.Logger;
import kotlin.Unit;
import p308oi.l;
import sk.h;
import wk.B;
import wk.C;
import wk.C6715e;
import wk.G;
import wk.I;
import wk.J;
import wk.r;
import wk.v;
import wk.w;
import wk.y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements Closeable, Flushable {

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public static final n f64558U = new n("[a-z0-9_-]{1,120}");

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public static final String f64559V = "CLEAN";

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public static final String f64560W = "DIRTY";

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public static final String f64561X = "REMOVE";

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public static final String f64562Y = "READ";

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public boolean f64563H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public boolean f64564L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public long f64565M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final mk.c f64566Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final f f64567T;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f64568a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f64569b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final File f64570c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final File f64571d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final File f64572e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f64573f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public B f64574g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final LinkedHashMap<String, b> f64575h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f64576j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f64577k;
    public boolean l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f64578x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f64579y;

    /* JADX INFO: compiled from: MusicApp */
    public final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final b f64580a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean[] f64581b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f64582c;

        /* JADX INFO: renamed from: lk.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0765a extends kotlin.jvm.internal.n implements l<IOException, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ d f64584a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ a f64585b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0765a(d dVar, a aVar) {
                super(1);
                this.f64584a = dVar;
                this.f64585b = aVar;
            }

            @Override // p308oi.l
            public final Unit invoke(IOException iOException) {
                IOException it = iOException;
                kotlin.jvm.internal.l.g(it, "it");
                d dVar = this.f64584a;
                a aVar = this.f64585b;
                synchronized (dVar) {
                    aVar.c();
                }
                return Unit.f62964a;
            }
        }

        public a(b bVar) {
            boolean[] zArr;
            this.f64580a = bVar;
            if (bVar.f64590e) {
                zArr = null;
            } else {
                d.this.getClass();
                zArr = new boolean[2];
            }
            this.f64581b = zArr;
        }

        public final void a() throws IOException {
            d dVar = d.this;
            synchronized (dVar) {
                try {
                    if (this.f64582c) {
                        throw new IllegalStateException("Check failed.");
                    }
                    if (kotlin.jvm.internal.l.c(this.f64580a.f64592g, this)) {
                        dVar.b(this, false);
                    }
                    this.f64582c = true;
                    Unit unit = Unit.f62964a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public final void b() throws IOException {
            d dVar = d.this;
            synchronized (dVar) {
                try {
                    if (this.f64582c) {
                        throw new IllegalStateException("Check failed.");
                    }
                    if (kotlin.jvm.internal.l.c(this.f64580a.f64592g, this)) {
                        dVar.b(this, true);
                    }
                    this.f64582c = true;
                    Unit unit = Unit.f62964a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public final void c() throws IOException {
            b bVar = this.f64580a;
            if (kotlin.jvm.internal.l.c(bVar.f64592g, this)) {
                d dVar = d.this;
                if (dVar.l) {
                    dVar.b(this, false);
                } else {
                    bVar.f64591f = true;
                }
            }
        }

        public final G d(int i10) {
            y yVar;
            d dVar = d.this;
            synchronized (dVar) {
                try {
                    if (this.f64582c) {
                        throw new IllegalStateException("Check failed.");
                    }
                    if (!kotlin.jvm.internal.l.c(this.f64580a.f64592g, this)) {
                        return new C6715e();
                    }
                    if (!this.f64580a.f64590e) {
                        boolean[] zArr = this.f64581b;
                        kotlin.jvm.internal.l.d(zArr);
                        zArr[i10] = true;
                    }
                    File file = (File) this.f64580a.f64589d.get(i10);
                    try {
                        kotlin.jvm.internal.l.g(file, "file");
                        try {
                            Logger logger = w.f82450a;
                            yVar = new y(new FileOutputStream(file, false), new J());
                        } catch (FileNotFoundException unused) {
                            file.getParentFile().mkdirs();
                            Logger logger2 = w.f82450a;
                            yVar = new y(new FileOutputStream(file, false), new J());
                        }
                        return new g(yVar, new C0765a(dVar, this));
                    } catch (FileNotFoundException unused2) {
                        return new C6715e();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f64586a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long[] f64587b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final ArrayList f64588c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final ArrayList f64589d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f64590e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f64591f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public a f64592g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f64593h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public long f64594i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ d f64595j;

        public b(d dVar, String key) {
            kotlin.jvm.internal.l.g(key, "key");
            this.f64595j = dVar;
            this.f64586a = key;
            dVar.getClass();
            this.f64587b = new long[2];
            this.f64588c = new ArrayList();
            this.f64589d = new ArrayList();
            StringBuilder sb2 = new StringBuilder(key);
            sb2.append('.');
            int length = sb2.length();
            for (int i10 = 0; i10 < 2; i10++) {
                sb2.append(i10);
                this.f64588c.add(new File(this.f64595j.f64568a, sb2.toString()));
                sb2.append(".tmp");
                this.f64589d.add(new File(this.f64595j.f64568a, sb2.toString()));
                sb2.setLength(length);
            }
        }

        public final c a() {
            byte[] bArr = kk.b.f62957a;
            if (!this.f64590e) {
                return null;
            }
            d dVar = this.f64595j;
            if (!dVar.l && (this.f64592g != null || this.f64591f)) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            long[] jArr = (long[]) this.f64587b.clone();
            for (int i10 = 0; i10 < 2; i10++) {
                try {
                    File file = (File) this.f64588c.get(i10);
                    kotlin.jvm.internal.l.g(file, "file");
                    Logger logger = w.f82450a;
                    I rVar = new r(new FileInputStream(file), J.f82393d);
                    if (!dVar.l) {
                        this.f64593h++;
                        rVar = new e(rVar, dVar, this);
                    }
                    arrayList.add(rVar);
                } catch (FileNotFoundException unused) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        kk.b.d((I) it.next());
                    }
                    try {
                        dVar.o(this);
                        return null;
                    } catch (IOException unused2) {
                        return null;
                    }
                }
            }
            return new c(this.f64595j, this.f64586a, this.f64594i, arrayList, jArr);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class c implements Closeable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f64596a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f64597b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final ArrayList f64598c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ d f64599d;

        public c(d dVar, String key, long j10, ArrayList arrayList, long[] lengths) {
            kotlin.jvm.internal.l.g(key, "key");
            kotlin.jvm.internal.l.g(lengths, "lengths");
            this.f64599d = dVar;
            this.f64596a = key;
            this.f64597b = j10;
            this.f64598c = arrayList;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            Iterator it = this.f64598c.iterator();
            while (it.hasNext()) {
                kk.b.d((I) it.next());
            }
        }
    }

    public d(File file, long j10, mk.d taskRunner) {
        kotlin.jvm.internal.l.g(taskRunner, "taskRunner");
        this.f64568a = file;
        this.f64569b = j10;
        this.f64575h = new LinkedHashMap<>(0, 0.75f, true);
        this.f64566Q = taskRunner.e();
        this.f64567T = new f(this, J3.B.a(new StringBuilder(), kk.b.f62963g, " Cache"));
        if (j10 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        this.f64570c = new File(file, "journal");
        this.f64571d = new File(file, "journal.tmp");
        this.f64572e = new File(file, "journal.bkp");
    }

    public static void r(String str) {
        if (!f64558U.e(str)) {
            throw new IllegalArgumentException(J3.J.c('\"', "keys must match regex [a-z0-9_-]{1,120}: \"", str).toString());
        }
    }

    public final synchronized void a() {
        if (this.f64579y) {
            throw new IllegalStateException("cache is closed");
        }
    }

    public final synchronized void b(a editor, boolean z10) throws IOException {
        kotlin.jvm.internal.l.g(editor, "editor");
        b bVar = editor.f64580a;
        if (!kotlin.jvm.internal.l.c(bVar.f64592g, editor)) {
            throw new IllegalStateException("Check failed.");
        }
        if (z10 && !bVar.f64590e) {
            for (int i10 = 0; i10 < 2; i10++) {
                boolean[] zArr = editor.f64581b;
                kotlin.jvm.internal.l.d(zArr);
                if (!zArr[i10]) {
                    editor.a();
                    throw new IllegalStateException("Newly created entry didn't create value for index " + i10);
                }
                File file = (File) bVar.f64589d.get(i10);
                kotlin.jvm.internal.l.g(file, "file");
                if (!file.exists()) {
                    editor.a();
                    return;
                }
            }
        }
        for (int i11 = 0; i11 < 2; i11++) {
            File file2 = (File) bVar.f64589d.get(i11);
            if (!z10 || bVar.f64591f) {
                kotlin.jvm.internal.l.g(file2, "file");
                if (!file2.delete() && file2.exists()) {
                    throw new IOException("failed to delete " + file2);
                }
            } else {
                rk.a aVar = rk.a.f75151a;
                if (aVar.c(file2)) {
                    File file3 = (File) bVar.f64588c.get(i11);
                    aVar.d(file2, file3);
                    long j10 = bVar.f64587b[i11];
                    long length = file3.length();
                    bVar.f64587b[i11] = length;
                    this.f64573f = (this.f64573f - j10) + length;
                }
            }
        }
        bVar.f64592g = null;
        if (bVar.f64591f) {
            o(bVar);
            return;
        }
        this.f64576j++;
        B b10 = this.f64574g;
        kotlin.jvm.internal.l.d(b10);
        if (bVar.f64590e || z10) {
            bVar.f64590e = true;
            b10.P(f64559V);
            b10.k0(32);
            b10.P(bVar.f64586a);
            for (long j11 : bVar.f64587b) {
                b10.k0(32);
                b10.Z(j11);
            }
            b10.k0(10);
            if (z10) {
                long j12 = this.f64565M;
                this.f64565M = 1 + j12;
                bVar.f64594i = j12;
            }
        } else {
            this.f64575h.remove(bVar.f64586a);
            b10.P(f64561X);
            b10.k0(32);
            b10.P(bVar.f64586a);
            b10.k0(10);
        }
        b10.flush();
        if (this.f64573f > this.f64569b || j()) {
            this.f64566Q.c(this.f64567T, 0L);
        }
    }

    public final synchronized a c(long j10, String key) throws IOException {
        try {
            kotlin.jvm.internal.l.g(key, "key");
            i();
            a();
            r(key);
            b bVar = this.f64575h.get(key);
            if (j10 != -1 && (bVar == null || bVar.f64594i != j10)) {
                return null;
            }
            if ((bVar != null ? bVar.f64592g : null) != null) {
                return null;
            }
            if (bVar != null && bVar.f64593h != 0) {
                return null;
            }
            if (!this.f64563H && !this.f64564L) {
                B b10 = this.f64574g;
                kotlin.jvm.internal.l.d(b10);
                b10.P(f64560W);
                b10.k0(32);
                b10.P(key);
                b10.k0(10);
                b10.flush();
                if (this.f64577k) {
                    return null;
                }
                if (bVar == null) {
                    bVar = new b(this, key);
                    this.f64575h.put(key, bVar);
                }
                a aVar = new a(bVar);
                bVar.f64592g = aVar;
                return aVar;
            }
            this.f64566Q.c(this.f64567T, 0L);
            return null;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() throws IOException {
        try {
            if (this.f64578x && !this.f64579y) {
                Collection<b> collectionValues = this.f64575h.values();
                kotlin.jvm.internal.l.f(collectionValues, "lruEntries.values");
                for (b bVar : (b[]) collectionValues.toArray(new b[0])) {
                    a aVar = bVar.f64592g;
                    if (aVar != null) {
                        aVar.c();
                    }
                }
                p();
                B b10 = this.f64574g;
                kotlin.jvm.internal.l.d(b10);
                b10.close();
                this.f64574g = null;
                this.f64579y = true;
                return;
            }
            this.f64579y = true;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // java.io.Flushable
    public final synchronized void flush() throws IOException {
        if (this.f64578x) {
            a();
            p();
            B b10 = this.f64574g;
            kotlin.jvm.internal.l.d(b10);
            b10.flush();
        }
    }

    public final synchronized c h(String key) throws IOException {
        kotlin.jvm.internal.l.g(key, "key");
        i();
        a();
        r(key);
        b bVar = this.f64575h.get(key);
        if (bVar == null) {
            return null;
        }
        c cVarA = bVar.a();
        if (cVarA == null) {
            return null;
        }
        this.f64576j++;
        B b10 = this.f64574g;
        kotlin.jvm.internal.l.d(b10);
        b10.P(f64562Y);
        b10.k0(32);
        b10.P(key);
        b10.k0(10);
        if (j()) {
            this.f64566Q.c(this.f64567T, 0L);
        }
        return cVarA;
    }

    public final synchronized void i() throws IOException {
        boolean z10;
        try {
            byte[] bArr = kk.b.f62957a;
            if (this.f64578x) {
                return;
            }
            rk.a aVar = rk.a.f75151a;
            if (aVar.c(this.f64572e)) {
                if (aVar.c(this.f64570c)) {
                    aVar.a(this.f64572e);
                } else {
                    aVar.d(this.f64572e, this.f64570c);
                }
            }
            File file = this.f64572e;
            kotlin.jvm.internal.l.g(file, "file");
            y yVarE = aVar.e(file);
            try {
                try {
                    aVar.a(file);
                    yVarE.close();
                    z10 = true;
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        Bd.c.g(yVarE, th2);
                        throw th3;
                    }
                }
            } catch (IOException unused) {
                Unit unit = Unit.f62964a;
                yVarE.close();
                aVar.a(file);
                z10 = false;
            }
            this.l = z10;
            File file2 = this.f64570c;
            kotlin.jvm.internal.l.g(file2, "file");
            if (file2.exists()) {
                try {
                    l();
                    k();
                    this.f64578x = true;
                    return;
                } catch (IOException e10) {
                    h hVar = h.f75819a;
                    h hVar2 = h.f75819a;
                    String str = "DiskLruCache " + this.f64568a + " is corrupt: " + e10.getMessage() + ", removing";
                    hVar2.getClass();
                    h.g(5, str, e10);
                    try {
                        close();
                        rk.a.f75151a.b(this.f64568a);
                        this.f64579y = false;
                        n();
                        this.f64578x = true;
                    } catch (Throwable th4) {
                        this.f64579y = false;
                        throw th4;
                    }
                }
            }
            n();
            this.f64578x = true;
        } catch (Throwable th5) {
            throw th5;
        }
    }

    public final boolean j() {
        int i10 = this.f64576j;
        return i10 >= 2000 && i10 >= this.f64575h.size();
    }

    public final void k() throws IOException {
        File file = this.f64571d;
        rk.a aVar = rk.a.f75151a;
        aVar.a(file);
        Iterator<b> it = this.f64575h.values().iterator();
        while (it.hasNext()) {
            b next = it.next();
            kotlin.jvm.internal.l.f(next, "i.next()");
            b bVar = next;
            int i10 = 0;
            if (bVar.f64592g == null) {
                while (i10 < 2) {
                    this.f64573f += bVar.f64587b[i10];
                    i10++;
                }
            } else {
                bVar.f64592g = null;
                while (i10 < 2) {
                    aVar.a((File) bVar.f64588c.get(i10));
                    aVar.a((File) bVar.f64589d.get(i10));
                    i10++;
                }
                it.remove();
            }
        }
    }

    public final void l() throws IOException {
        y yVar;
        int i10 = 2;
        File file = this.f64570c;
        kotlin.jvm.internal.l.g(file, "file");
        Logger logger = w.f82450a;
        C cB = v.b(new r(new FileInputStream(file), J.f82393d));
        try {
            String strO = cB.o(Long.MAX_VALUE);
            String strO2 = cB.o(Long.MAX_VALUE);
            String strO3 = cB.o(Long.MAX_VALUE);
            String strO4 = cB.o(Long.MAX_VALUE);
            String strO5 = cB.o(Long.MAX_VALUE);
            if (!"libcore.io.DiskLruCache".equals(strO) || !"1".equals(strO2) || !kotlin.jvm.internal.l.c(String.valueOf(201105), strO3) || !kotlin.jvm.internal.l.c(String.valueOf(2), strO4) || strO5.length() > 0) {
                throw new IOException("unexpected journal header: [" + strO + ", " + strO2 + ", " + strO4 + ", " + strO5 + ']');
            }
            int i11 = 0;
            while (true) {
                try {
                    m(cB.o(Long.MAX_VALUE));
                    i11++;
                } catch (EOFException unused) {
                    this.f64576j = i11 - this.f64575h.size();
                    if (cB.a()) {
                        kotlin.jvm.internal.l.g(file, "file");
                        try {
                            Logger logger2 = w.f82450a;
                            yVar = new y(new FileOutputStream(file, true), new J());
                        } catch (FileNotFoundException unused2) {
                            file.getParentFile().mkdirs();
                            Logger logger3 = w.f82450a;
                            yVar = new y(new FileOutputStream(file, true), new J());
                        }
                        this.f64574g = v.a(new g(yVar, new g0(this, i10)));
                    } else {
                        n();
                    }
                    Unit unit = Unit.f62964a;
                    cB.close();
                    return;
                }
            }
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                Bd.c.g(cB, th2);
                throw th3;
            }
        }
    }

    public final void m(String str) throws IOException {
        String strSubstring;
        int iN = A.N(str, ' ', 0, 6);
        if (iN == -1) {
            throw new IOException("unexpected journal line: ".concat(str));
        }
        int i10 = iN + 1;
        int iN2 = A.N(str, ' ', i10, 4);
        LinkedHashMap<String, b> linkedHashMap = this.f64575h;
        if (iN2 == -1) {
            strSubstring = str.substring(i10);
            kotlin.jvm.internal.l.f(strSubstring, "this as java.lang.String).substring(startIndex)");
            String str2 = f64561X;
            if (iN == str2.length() && Gj.w.E(str, str2, false)) {
                linkedHashMap.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i10, iN2);
            kotlin.jvm.internal.l.f(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        }
        b bVar = linkedHashMap.get(strSubstring);
        if (bVar == null) {
            bVar = new b(this, strSubstring);
            linkedHashMap.put(strSubstring, bVar);
        }
        if (iN2 != -1) {
            String str3 = f64559V;
            if (iN == str3.length() && Gj.w.E(str, str3, false)) {
                String strSubstring2 = str.substring(iN2 + 1);
                kotlin.jvm.internal.l.f(strSubstring2, "this as java.lang.String).substring(startIndex)");
                List listB0 = A.b0(strSubstring2, new char[]{' '});
                bVar.f64590e = true;
                bVar.f64592g = null;
                int size = listB0.size();
                bVar.f64595j.getClass();
                if (size != 2) {
                    throw new IOException("unexpected journal line: " + listB0);
                }
                try {
                    int size2 = listB0.size();
                    for (int i11 = 0; i11 < size2; i11++) {
                        bVar.f64587b[i11] = Long.parseLong((String) listB0.get(i11));
                    }
                    return;
                } catch (NumberFormatException unused) {
                    throw new IOException("unexpected journal line: " + listB0);
                }
            }
        }
        if (iN2 == -1) {
            String str4 = f64560W;
            if (iN == str4.length() && Gj.w.E(str, str4, false)) {
                bVar.f64592g = new a(bVar);
                return;
            }
        }
        if (iN2 == -1) {
            String str5 = f64562Y;
            if (iN == str5.length() && Gj.w.E(str, str5, false)) {
                return;
            }
        }
        throw new IOException("unexpected journal line: ".concat(str));
    }

    public final synchronized void n() throws IOException {
        y yVar;
        y yVar2;
        int i10 = 2;
        synchronized (this) {
            try {
                B b10 = this.f64574g;
                if (b10 != null) {
                    b10.close();
                }
                File file = this.f64571d;
                kotlin.jvm.internal.l.g(file, "file");
                try {
                    Logger logger = w.f82450a;
                    yVar = new y(new FileOutputStream(file, false), new J());
                } catch (FileNotFoundException unused) {
                    file.getParentFile().mkdirs();
                    Logger logger2 = w.f82450a;
                    yVar = new y(new FileOutputStream(file, false), new J());
                }
                B bA = v.a(yVar);
                try {
                    bA.P("libcore.io.DiskLruCache");
                    bA.k0(10);
                    bA.P("1");
                    bA.k0(10);
                    bA.Z(201105);
                    bA.k0(10);
                    bA.Z(2);
                    bA.k0(10);
                    bA.k0(10);
                    for (b bVar : this.f64575h.values()) {
                        if (bVar.f64592g != null) {
                            bA.P(f64560W);
                            bA.k0(32);
                            bA.P(bVar.f64586a);
                            bA.k0(10);
                        } else {
                            bA.P(f64559V);
                            bA.k0(32);
                            bA.P(bVar.f64586a);
                            for (long j10 : bVar.f64587b) {
                                bA.k0(32);
                                bA.Z(j10);
                            }
                            bA.k0(10);
                        }
                    }
                    Unit unit = Unit.f62964a;
                    bA.close();
                    rk.a aVar = rk.a.f75151a;
                    if (aVar.c(this.f64570c)) {
                        aVar.d(this.f64570c, this.f64572e);
                    }
                    aVar.d(this.f64571d, this.f64570c);
                    aVar.a(this.f64572e);
                    File file2 = this.f64570c;
                    kotlin.jvm.internal.l.g(file2, "file");
                    try {
                        Logger logger3 = w.f82450a;
                        yVar2 = new y(new FileOutputStream(file2, true), new J());
                    } catch (FileNotFoundException unused2) {
                        file2.getParentFile().mkdirs();
                        Logger logger4 = w.f82450a;
                        yVar2 = new y(new FileOutputStream(file2, true), new J());
                    }
                    this.f64574g = v.a(new g(yVar2, new g0(this, i10)));
                    this.f64577k = false;
                    this.f64564L = false;
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        Bd.c.g(bA, th2);
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    public final void o(b entry) throws IOException {
        B b10;
        kotlin.jvm.internal.l.g(entry, "entry");
        boolean z10 = this.l;
        String str = entry.f64586a;
        if (!z10) {
            if (entry.f64593h > 0 && (b10 = this.f64574g) != null) {
                b10.P(f64560W);
                b10.k0(32);
                b10.P(str);
                b10.k0(10);
                b10.flush();
            }
            if (entry.f64593h > 0 || entry.f64592g != null) {
                entry.f64591f = true;
                return;
            }
        }
        a aVar = entry.f64592g;
        if (aVar != null) {
            aVar.c();
        }
        for (int i10 = 0; i10 < 2; i10++) {
            File file = (File) entry.f64588c.get(i10);
            kotlin.jvm.internal.l.g(file, "file");
            if (!file.delete() && file.exists()) {
                throw new IOException(J3.G.b(file, "failed to delete "));
            }
            long j10 = this.f64573f;
            long[] jArr = entry.f64587b;
            this.f64573f = j10 - jArr[i10];
            jArr[i10] = 0;
        }
        this.f64576j++;
        B b11 = this.f64574g;
        if (b11 != null) {
            b11.P(f64561X);
            b11.k0(32);
            b11.P(str);
            b11.k0(10);
        }
        this.f64575h.remove(str);
        if (j()) {
            this.f64566Q.c(this.f64567T, 0L);
        }
    }

    public final void p() throws IOException {
        while (this.f64573f > this.f64569b) {
            for (b bVar : this.f64575h.values()) {
                if (!bVar.f64591f) {
                    o(bVar);
                }
            }
            return;
        }
        this.f64563H = false;
    }
}
