package lk;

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
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19981l;
import mk.C20710c;
import mk.C20711d;
import p035Bd.C0354c;
import p149Gj.C1708A;
import p149Gj.C1723n;
import p149Gj.C1732w;
import p195J3.C2446B;
import p195J3.C2456G;
import p195J3.C2462J;
import p438V0.C6993g0;
import p739kk.C19958b;
import p803oi.InterfaceC21233l;
import p860rk.C23002a;
import p939wk.C24727B;
import p939wk.C24728C;
import p939wk.C24735J;
import p939wk.C24741e;
import p939wk.C24754r;
import p939wk.C24758v;
import p939wk.C24759w;
import p939wk.C24761y;
import p939wk.InterfaceC24732G;
import p939wk.InterfaceC24734I;
import sk.C23242h;

/* JADX INFO: renamed from: lk.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20414d implements Closeable, Flushable {

    /* JADX INFO: renamed from: U */
    public static final C1723n f66204U = new C1723n("[a-z0-9_-]{1,120}");

    /* JADX INFO: renamed from: V */
    public static final String f66205V = "CLEAN";

    /* JADX INFO: renamed from: W */
    public static final String f66206W = "DIRTY";

    /* JADX INFO: renamed from: X */
    public static final String f66207X = "REMOVE";

    /* JADX INFO: renamed from: Y */
    public static final String f66208Y = "READ";

    /* JADX INFO: renamed from: H */
    public boolean f66209H;

    /* JADX INFO: renamed from: L */
    public boolean f66210L;

    /* JADX INFO: renamed from: M */
    public long f66211M;

    /* JADX INFO: renamed from: Q */
    public final C20710c f66212Q;

    /* JADX INFO: renamed from: T */
    public final C20416f f66213T;

    /* JADX INFO: renamed from: a */
    public final File f66214a;

    /* JADX INFO: renamed from: b */
    public final long f66215b;

    /* JADX INFO: renamed from: c */
    public final File f66216c;

    /* JADX INFO: renamed from: d */
    public final File f66217d;

    /* JADX INFO: renamed from: e */
    public final File f66218e;

    /* JADX INFO: renamed from: f */
    public long f66219f;

    /* JADX INFO: renamed from: g */
    public C24727B f66220g;

    /* JADX INFO: renamed from: h */
    public final LinkedHashMap<String, b> f66221h;

    /* JADX INFO: renamed from: j */
    public int f66222j;

    /* JADX INFO: renamed from: k */
    public boolean f66223k;

    /* JADX INFO: renamed from: l */
    public boolean f66224l;

    /* JADX INFO: renamed from: x */
    public boolean f66225x;

    /* JADX INFO: renamed from: y */
    public boolean f66226y;

    /* JADX INFO: renamed from: lk.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a {

        /* JADX INFO: renamed from: a */
        public final b f66227a;

        /* JADX INFO: renamed from: b */
        public final boolean[] f66228b;

        /* JADX INFO: renamed from: c */
        public boolean f66229c;

        /* JADX INFO: renamed from: lk.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C26248a extends AbstractC19983n implements InterfaceC21233l<IOException, Unit> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C20414d f66231a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ a f66232b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C26248a(C20414d c20414d, a aVar) {
                super(1);
                this.f66231a = c20414d;
                this.f66232b = aVar;
            }

            @Override // p803oi.InterfaceC21233l
            public final Unit invoke(IOException iOException) {
                IOException it = iOException;
                C19981l.m26525g(it, "it");
                C20414d c20414d = this.f66231a;
                a aVar = this.f66232b;
                synchronized (c20414d) {
                    aVar.m26927c();
                }
                return Unit.f64582a;
            }
        }

        public a(b bVar) {
            boolean[] zArr;
            this.f66227a = bVar;
            if (bVar.f66237e) {
                zArr = null;
            } else {
                C20414d.this.getClass();
                zArr = new boolean[2];
            }
            this.f66228b = zArr;
        }

        /* JADX INFO: renamed from: a */
        public final void m26925a() throws IOException {
            C20414d c20414d = C20414d.this;
            synchronized (c20414d) {
                try {
                    if (this.f66229c) {
                        throw new IllegalStateException("Check failed.");
                    }
                    if (C19981l.m26521c(this.f66227a.f66239g, this)) {
                        c20414d.m26914b(this, false);
                    }
                    this.f66229c = true;
                    Unit unit = Unit.f64582a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        /* JADX INFO: renamed from: b */
        public final void m26926b() throws IOException {
            C20414d c20414d = C20414d.this;
            synchronized (c20414d) {
                try {
                    if (this.f66229c) {
                        throw new IllegalStateException("Check failed.");
                    }
                    if (C19981l.m26521c(this.f66227a.f66239g, this)) {
                        c20414d.m26914b(this, true);
                    }
                    this.f66229c = true;
                    Unit unit = Unit.f64582a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        /* JADX INFO: renamed from: c */
        public final void m26927c() throws IOException {
            b bVar = this.f66227a;
            if (C19981l.m26521c(bVar.f66239g, this)) {
                C20414d c20414d = C20414d.this;
                if (c20414d.f66224l) {
                    c20414d.m26914b(this, false);
                } else {
                    bVar.f66238f = true;
                }
            }
        }

        /* JADX INFO: renamed from: d */
        public final InterfaceC24732G m26928d(int i10) {
            C24761y c24761y;
            C20414d c20414d = C20414d.this;
            synchronized (c20414d) {
                try {
                    if (this.f66229c) {
                        throw new IllegalStateException("Check failed.");
                    }
                    if (!C19981l.m26521c(this.f66227a.f66239g, this)) {
                        return new C24741e();
                    }
                    if (!this.f66227a.f66237e) {
                        boolean[] zArr = this.f66228b;
                        C19981l.m26522d(zArr);
                        zArr[i10] = true;
                    }
                    File file = (File) this.f66227a.f66236d.get(i10);
                    try {
                        C19981l.m26525g(file, "file");
                        try {
                            Logger logger = C24759w.f84295a;
                            c24761y = new C24761y(new FileOutputStream(file, false), new C24735J());
                        } catch (FileNotFoundException unused) {
                            file.getParentFile().mkdirs();
                            Logger logger2 = C24759w.f84295a;
                            c24761y = new C24761y(new FileOutputStream(file, false), new C24735J());
                        }
                        return new C20417g(c24761y, new C26248a(c20414d, this));
                    } catch (FileNotFoundException unused2) {
                        return new C24741e();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: renamed from: lk.d$b */
    /* JADX INFO: compiled from: MusicApp */
    public final class b {

        /* JADX INFO: renamed from: a */
        public final String f66233a;

        /* JADX INFO: renamed from: b */
        public final long[] f66234b;

        /* JADX INFO: renamed from: c */
        public final ArrayList f66235c;

        /* JADX INFO: renamed from: d */
        public final ArrayList f66236d;

        /* JADX INFO: renamed from: e */
        public boolean f66237e;

        /* JADX INFO: renamed from: f */
        public boolean f66238f;

        /* JADX INFO: renamed from: g */
        public a f66239g;

        /* JADX INFO: renamed from: h */
        public int f66240h;

        /* JADX INFO: renamed from: i */
        public long f66241i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C20414d f66242j;

        public b(C20414d c20414d, String key) {
            C19981l.m26525g(key, "key");
            this.f66242j = c20414d;
            this.f66233a = key;
            c20414d.getClass();
            this.f66234b = new long[2];
            this.f66235c = new ArrayList();
            this.f66236d = new ArrayList();
            StringBuilder sb2 = new StringBuilder(key);
            sb2.append('.');
            int length = sb2.length();
            for (int i10 = 0; i10 < 2; i10++) {
                sb2.append(i10);
                this.f66235c.add(new File(this.f66242j.f66214a, sb2.toString()));
                sb2.append(".tmp");
                this.f66236d.add(new File(this.f66242j.f66214a, sb2.toString()));
                sb2.setLength(length);
            }
        }

        /* JADX INFO: renamed from: a */
        public final c m26929a() {
            byte[] bArr = C19958b.f64575a;
            if (!this.f66237e) {
                return null;
            }
            C20414d c20414d = this.f66242j;
            if (!c20414d.f66224l && (this.f66239g != null || this.f66238f)) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            long[] jArr = (long[]) this.f66234b.clone();
            for (int i10 = 0; i10 < 2; i10++) {
                try {
                    File file = (File) this.f66235c.get(i10);
                    C19981l.m26525g(file, "file");
                    Logger logger = C24759w.f84295a;
                    InterfaceC24734I c24754r = new C24754r(new FileInputStream(file), C24735J.f84237d);
                    if (!c20414d.f66224l) {
                        this.f66240h++;
                        c24754r = new C20415e(c24754r, c20414d, this);
                    }
                    arrayList.add(c24754r);
                } catch (FileNotFoundException unused) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        C19958b.m26462d((InterfaceC24734I) it.next());
                    }
                    try {
                        c20414d.m26923o(this);
                        return null;
                    } catch (IOException unused2) {
                        return null;
                    }
                }
            }
            return new c(this.f66242j, this.f66233a, this.f66241i, arrayList, jArr);
        }
    }

    /* JADX INFO: renamed from: lk.d$c */
    /* JADX INFO: compiled from: MusicApp */
    public final class c implements Closeable {

        /* JADX INFO: renamed from: a */
        public final String f66243a;

        /* JADX INFO: renamed from: b */
        public final long f66244b;

        /* JADX INFO: renamed from: c */
        public final ArrayList f66245c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C20414d f66246d;

        public c(C20414d c20414d, String key, long j10, ArrayList arrayList, long[] lengths) {
            C19981l.m26525g(key, "key");
            C19981l.m26525g(lengths, "lengths");
            this.f66246d = c20414d;
            this.f66243a = key;
            this.f66244b = j10;
            this.f66245c = arrayList;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            Iterator it = this.f66245c.iterator();
            while (it.hasNext()) {
                C19958b.m26462d((InterfaceC24734I) it.next());
            }
        }
    }

    public C20414d(File file, long j10, C20711d taskRunner) {
        C19981l.m26525g(taskRunner, "taskRunner");
        this.f66214a = file;
        this.f66215b = j10;
        this.f66221h = new LinkedHashMap<>(0, 0.75f, true);
        this.f66212Q = taskRunner.m27277e();
        this.f66213T = new C20416f(this, C2446B.m3847a(new StringBuilder(), C19958b.f64581g, " Cache"));
        if (j10 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        this.f66216c = new File(file, "journal");
        this.f66217d = new File(file, "journal.tmp");
        this.f66218e = new File(file, "journal.bkp");
    }

    /* JADX INFO: renamed from: r */
    public static void m26912r(String str) {
        if (!f66204U.m2938e(str)) {
            throw new IllegalArgumentException(C2462J.m3878c('\"', "keys must match regex [a-z0-9_-]{1,120}: \"", str).toString());
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m26913a() {
        if (this.f66226y) {
            throw new IllegalStateException("cache is closed");
        }
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m26914b(a editor, boolean z10) throws IOException {
        C19981l.m26525g(editor, "editor");
        b bVar = editor.f66227a;
        if (!C19981l.m26521c(bVar.f66239g, editor)) {
            throw new IllegalStateException("Check failed.");
        }
        if (z10 && !bVar.f66237e) {
            for (int i10 = 0; i10 < 2; i10++) {
                boolean[] zArr = editor.f66228b;
                C19981l.m26522d(zArr);
                if (!zArr[i10]) {
                    editor.m26925a();
                    throw new IllegalStateException("Newly created entry didn't create value for index " + i10);
                }
                File file = (File) bVar.f66236d.get(i10);
                C19981l.m26525g(file, "file");
                if (!file.exists()) {
                    editor.m26925a();
                    return;
                }
            }
        }
        for (int i11 = 0; i11 < 2; i11++) {
            File file2 = (File) bVar.f66236d.get(i11);
            if (!z10 || bVar.f66238f) {
                C19981l.m26525g(file2, "file");
                if (!file2.delete() && file2.exists()) {
                    throw new IOException("failed to delete " + file2);
                }
            } else {
                C23002a c23002a = C23002a.f76877a;
                if (c23002a.m29336c(file2)) {
                    File file3 = (File) bVar.f66235c.get(i11);
                    c23002a.m29337d(file2, file3);
                    long j10 = bVar.f66234b[i11];
                    long length = file3.length();
                    bVar.f66234b[i11] = length;
                    this.f66219f = (this.f66219f - j10) + length;
                }
            }
        }
        bVar.f66239g = null;
        if (bVar.f66238f) {
            m26923o(bVar);
            return;
        }
        this.f66222j++;
        C24727B c24727b = this.f66220g;
        C19981l.m26522d(c24727b);
        if (bVar.f66237e || z10) {
            bVar.f66237e = true;
            c24727b.mo30720P(f66205V);
            c24727b.mo30727k0(32);
            c24727b.mo30720P(bVar.f66233a);
            for (long j11 : bVar.f66234b) {
                c24727b.mo30727k0(32);
                c24727b.mo30723Z(j11);
            }
            c24727b.mo30727k0(10);
            if (z10) {
                long j12 = this.f66211M;
                this.f66211M = 1 + j12;
                bVar.f66241i = j12;
            }
        } else {
            this.f66221h.remove(bVar.f66233a);
            c24727b.mo30720P(f66207X);
            c24727b.mo30727k0(32);
            c24727b.mo30720P(bVar.f66233a);
            c24727b.mo30727k0(10);
        }
        c24727b.flush();
        if (this.f66219f > this.f66215b || m26918j()) {
            this.f66212Q.m27270c(this.f66213T, 0L);
        }
    }

    /* JADX INFO: renamed from: c */
    public final synchronized a m26915c(long j10, String key) throws IOException {
        try {
            C19981l.m26525g(key, "key");
            m26917i();
            m26913a();
            m26912r(key);
            b bVar = this.f66221h.get(key);
            if (j10 != -1 && (bVar == null || bVar.f66241i != j10)) {
                return null;
            }
            if ((bVar != null ? bVar.f66239g : null) != null) {
                return null;
            }
            if (bVar != null && bVar.f66240h != 0) {
                return null;
            }
            if (!this.f66209H && !this.f66210L) {
                C24727B c24727b = this.f66220g;
                C19981l.m26522d(c24727b);
                c24727b.mo30720P(f66206W);
                c24727b.mo30727k0(32);
                c24727b.mo30720P(key);
                c24727b.mo30727k0(10);
                c24727b.flush();
                if (this.f66223k) {
                    return null;
                }
                if (bVar == null) {
                    bVar = new b(this, key);
                    this.f66221h.put(key, bVar);
                }
                a aVar = new a(bVar);
                bVar.f66239g = aVar;
                return aVar;
            }
            this.f66212Q.m27270c(this.f66213T, 0L);
            return null;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() throws IOException {
        try {
            if (this.f66225x && !this.f66226y) {
                Collection<b> collectionValues = this.f66221h.values();
                C19981l.m26524f(collectionValues, "lruEntries.values");
                for (b bVar : (b[]) collectionValues.toArray(new b[0])) {
                    a aVar = bVar.f66239g;
                    if (aVar != null) {
                        aVar.m26927c();
                    }
                }
                m26924p();
                C24727B c24727b = this.f66220g;
                C19981l.m26522d(c24727b);
                c24727b.close();
                this.f66220g = null;
                this.f66226y = true;
                return;
            }
            this.f66226y = true;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // java.io.Flushable
    public final synchronized void flush() throws IOException {
        if (this.f66225x) {
            m26913a();
            m26924p();
            C24727B c24727b = this.f66220g;
            C19981l.m26522d(c24727b);
            c24727b.flush();
        }
    }

    /* JADX INFO: renamed from: h */
    public final synchronized c m26916h(String key) throws IOException {
        C19981l.m26525g(key, "key");
        m26917i();
        m26913a();
        m26912r(key);
        b bVar = this.f66221h.get(key);
        if (bVar == null) {
            return null;
        }
        c cVarM26929a = bVar.m26929a();
        if (cVarM26929a == null) {
            return null;
        }
        this.f66222j++;
        C24727B c24727b = this.f66220g;
        C19981l.m26522d(c24727b);
        c24727b.mo30720P(f66208Y);
        c24727b.mo30727k0(32);
        c24727b.mo30720P(key);
        c24727b.mo30727k0(10);
        if (m26918j()) {
            this.f66212Q.m27270c(this.f66213T, 0L);
        }
        return cVarM26929a;
    }

    /* JADX INFO: renamed from: i */
    public final synchronized void m26917i() throws IOException {
        boolean z10;
        try {
            byte[] bArr = C19958b.f64575a;
            if (this.f66225x) {
                return;
            }
            C23002a c23002a = C23002a.f76877a;
            if (c23002a.m29336c(this.f66218e)) {
                if (c23002a.m29336c(this.f66216c)) {
                    c23002a.m29334a(this.f66218e);
                } else {
                    c23002a.m29337d(this.f66218e, this.f66216c);
                }
            }
            File file = this.f66218e;
            C19981l.m26525g(file, "file");
            C24761y c24761yM29338e = c23002a.m29338e(file);
            try {
                try {
                    c23002a.m29334a(file);
                    c24761yM29338e.close();
                    z10 = true;
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        C0354c.m563g(c24761yM29338e, th2);
                        throw th3;
                    }
                }
            } catch (IOException unused) {
                Unit unit = Unit.f64582a;
                c24761yM29338e.close();
                c23002a.m29334a(file);
                z10 = false;
            }
            this.f66224l = z10;
            File file2 = this.f66216c;
            C19981l.m26525g(file2, "file");
            if (file2.exists()) {
                try {
                    m26920l();
                    m26919k();
                    this.f66225x = true;
                    return;
                } catch (IOException e10) {
                    C23242h c23242h = C23242h.f77556a;
                    C23242h c23242h2 = C23242h.f77556a;
                    String str = "DiskLruCache " + this.f66214a + " is corrupt: " + e10.getMessage() + ", removing";
                    c23242h2.getClass();
                    C23242h.m29543g(5, str, e10);
                    try {
                        close();
                        C23002a.f76877a.m29335b(this.f66214a);
                        this.f66226y = false;
                        m26922n();
                        this.f66225x = true;
                    } catch (Throwable th4) {
                        this.f66226y = false;
                        throw th4;
                    }
                }
            }
            m26922n();
            this.f66225x = true;
        } catch (Throwable th5) {
            throw th5;
        }
    }

    /* JADX INFO: renamed from: j */
    public final boolean m26918j() {
        int i10 = this.f66222j;
        return i10 >= 2000 && i10 >= this.f66221h.size();
    }

    /* JADX INFO: renamed from: k */
    public final void m26919k() throws IOException {
        File file = this.f66217d;
        C23002a c23002a = C23002a.f76877a;
        c23002a.m29334a(file);
        Iterator<b> it = this.f66221h.values().iterator();
        while (it.hasNext()) {
            b next = it.next();
            C19981l.m26524f(next, "i.next()");
            b bVar = next;
            int i10 = 0;
            if (bVar.f66239g == null) {
                while (i10 < 2) {
                    this.f66219f += bVar.f66234b[i10];
                    i10++;
                }
            } else {
                bVar.f66239g = null;
                while (i10 < 2) {
                    c23002a.m29334a((File) bVar.f66235c.get(i10));
                    c23002a.m29334a((File) bVar.f66236d.get(i10));
                    i10++;
                }
                it.remove();
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m26920l() throws IOException {
        C24761y c24761y;
        int i10 = 2;
        File file = this.f66216c;
        C19981l.m26525g(file, "file");
        Logger logger = C24759w.f84295a;
        C24728C c24728cM30835b = C24758v.m30835b(new C24754r(new FileInputStream(file), C24735J.f84237d));
        try {
            String strM30743o = c24728cM30835b.m30743o(Long.MAX_VALUE);
            String strM30743o2 = c24728cM30835b.m30743o(Long.MAX_VALUE);
            String strM30743o3 = c24728cM30835b.m30743o(Long.MAX_VALUE);
            String strM30743o4 = c24728cM30835b.m30743o(Long.MAX_VALUE);
            String strM30743o5 = c24728cM30835b.m30743o(Long.MAX_VALUE);
            if (!"libcore.io.DiskLruCache".equals(strM30743o) || !"1".equals(strM30743o2) || !C19981l.m26521c(String.valueOf(201105), strM30743o3) || !C19981l.m26521c(String.valueOf(2), strM30743o4) || strM30743o5.length() > 0) {
                throw new IOException("unexpected journal header: [" + strM30743o + ", " + strM30743o2 + ", " + strM30743o4 + ", " + strM30743o5 + ']');
            }
            int i11 = 0;
            while (true) {
                try {
                    m26921m(c24728cM30835b.m30743o(Long.MAX_VALUE));
                    i11++;
                } catch (EOFException unused) {
                    this.f66222j = i11 - this.f66221h.size();
                    if (c24728cM30835b.m30731a()) {
                        C19981l.m26525g(file, "file");
                        try {
                            Logger logger2 = C24759w.f84295a;
                            c24761y = new C24761y(new FileOutputStream(file, true), new C24735J());
                        } catch (FileNotFoundException unused2) {
                            file.getParentFile().mkdirs();
                            Logger logger3 = C24759w.f84295a;
                            c24761y = new C24761y(new FileOutputStream(file, true), new C24735J());
                        }
                        this.f66220g = C24758v.m30834a(new C20417g(c24761y, new C6993g0(this, i10)));
                    } else {
                        m26922n();
                    }
                    Unit unit = Unit.f64582a;
                    c24728cM30835b.close();
                    return;
                }
            }
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C0354c.m563g(c24728cM30835b, th2);
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m26921m(String str) throws IOException {
        String strSubstring;
        int iM2857N = C1708A.m2857N(str, ' ', 0, 6);
        if (iM2857N == -1) {
            throw new IOException("unexpected journal line: ".concat(str));
        }
        int i10 = iM2857N + 1;
        int iM2857N2 = C1708A.m2857N(str, ' ', i10, 4);
        LinkedHashMap<String, b> linkedHashMap = this.f66221h;
        if (iM2857N2 == -1) {
            strSubstring = str.substring(i10);
            C19981l.m26524f(strSubstring, "this as java.lang.String).substring(startIndex)");
            String str2 = f66207X;
            if (iM2857N == str2.length() && C1732w.m2973E(str, str2, false)) {
                linkedHashMap.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i10, iM2857N2);
            C19981l.m26524f(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        }
        b bVar = linkedHashMap.get(strSubstring);
        if (bVar == null) {
            bVar = new b(this, strSubstring);
            linkedHashMap.put(strSubstring, bVar);
        }
        if (iM2857N2 != -1) {
            String str3 = f66205V;
            if (iM2857N == str3.length() && C1732w.m2973E(str, str3, false)) {
                String strSubstring2 = str.substring(iM2857N2 + 1);
                C19981l.m26524f(strSubstring2, "this as java.lang.String).substring(startIndex)");
                List listM2871b0 = C1708A.m2871b0(strSubstring2, new char[]{' '});
                bVar.f66237e = true;
                bVar.f66239g = null;
                int size = listM2871b0.size();
                bVar.f66242j.getClass();
                if (size != 2) {
                    throw new IOException("unexpected journal line: " + listM2871b0);
                }
                try {
                    int size2 = listM2871b0.size();
                    for (int i11 = 0; i11 < size2; i11++) {
                        bVar.f66234b[i11] = Long.parseLong((String) listM2871b0.get(i11));
                    }
                    return;
                } catch (NumberFormatException unused) {
                    throw new IOException("unexpected journal line: " + listM2871b0);
                }
            }
        }
        if (iM2857N2 == -1) {
            String str4 = f66206W;
            if (iM2857N == str4.length() && C1732w.m2973E(str, str4, false)) {
                bVar.f66239g = new a(bVar);
                return;
            }
        }
        if (iM2857N2 == -1) {
            String str5 = f66208Y;
            if (iM2857N == str5.length() && C1732w.m2973E(str, str5, false)) {
                return;
            }
        }
        throw new IOException("unexpected journal line: ".concat(str));
    }

    /* JADX INFO: renamed from: n */
    public final synchronized void m26922n() throws IOException {
        C24761y c24761y;
        C24761y c24761y2;
        int i10 = 2;
        synchronized (this) {
            try {
                C24727B c24727b = this.f66220g;
                if (c24727b != null) {
                    c24727b.close();
                }
                File file = this.f66217d;
                C19981l.m26525g(file, "file");
                try {
                    Logger logger = C24759w.f84295a;
                    c24761y = new C24761y(new FileOutputStream(file, false), new C24735J());
                } catch (FileNotFoundException unused) {
                    file.getParentFile().mkdirs();
                    Logger logger2 = C24759w.f84295a;
                    c24761y = new C24761y(new FileOutputStream(file, false), new C24735J());
                }
                C24727B c24727bM30834a = C24758v.m30834a(c24761y);
                try {
                    c24727bM30834a.mo30720P("libcore.io.DiskLruCache");
                    c24727bM30834a.mo30727k0(10);
                    c24727bM30834a.mo30720P("1");
                    c24727bM30834a.mo30727k0(10);
                    c24727bM30834a.mo30723Z(201105);
                    c24727bM30834a.mo30727k0(10);
                    c24727bM30834a.mo30723Z(2);
                    c24727bM30834a.mo30727k0(10);
                    c24727bM30834a.mo30727k0(10);
                    for (b bVar : this.f66221h.values()) {
                        if (bVar.f66239g != null) {
                            c24727bM30834a.mo30720P(f66206W);
                            c24727bM30834a.mo30727k0(32);
                            c24727bM30834a.mo30720P(bVar.f66233a);
                            c24727bM30834a.mo30727k0(10);
                        } else {
                            c24727bM30834a.mo30720P(f66205V);
                            c24727bM30834a.mo30727k0(32);
                            c24727bM30834a.mo30720P(bVar.f66233a);
                            for (long j10 : bVar.f66234b) {
                                c24727bM30834a.mo30727k0(32);
                                c24727bM30834a.mo30723Z(j10);
                            }
                            c24727bM30834a.mo30727k0(10);
                        }
                    }
                    Unit unit = Unit.f64582a;
                    c24727bM30834a.close();
                    C23002a c23002a = C23002a.f76877a;
                    if (c23002a.m29336c(this.f66216c)) {
                        c23002a.m29337d(this.f66216c, this.f66218e);
                    }
                    c23002a.m29337d(this.f66217d, this.f66216c);
                    c23002a.m29334a(this.f66218e);
                    File file2 = this.f66216c;
                    C19981l.m26525g(file2, "file");
                    try {
                        Logger logger3 = C24759w.f84295a;
                        c24761y2 = new C24761y(new FileOutputStream(file2, true), new C24735J());
                    } catch (FileNotFoundException unused2) {
                        file2.getParentFile().mkdirs();
                        Logger logger4 = C24759w.f84295a;
                        c24761y2 = new C24761y(new FileOutputStream(file2, true), new C24735J());
                    }
                    this.f66220g = C24758v.m30834a(new C20417g(c24761y2, new C6993g0(this, i10)));
                    this.f66223k = false;
                    this.f66210L = false;
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        C0354c.m563g(c24727bM30834a, th2);
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m26923o(b entry) throws IOException {
        C24727B c24727b;
        C19981l.m26525g(entry, "entry");
        boolean z10 = this.f66224l;
        String str = entry.f66233a;
        if (!z10) {
            if (entry.f66240h > 0 && (c24727b = this.f66220g) != null) {
                c24727b.mo30720P(f66206W);
                c24727b.mo30727k0(32);
                c24727b.mo30720P(str);
                c24727b.mo30727k0(10);
                c24727b.flush();
            }
            if (entry.f66240h > 0 || entry.f66239g != null) {
                entry.f66238f = true;
                return;
            }
        }
        a aVar = entry.f66239g;
        if (aVar != null) {
            aVar.m26927c();
        }
        for (int i10 = 0; i10 < 2; i10++) {
            File file = (File) entry.f66235c.get(i10);
            C19981l.m26525g(file, "file");
            if (!file.delete() && file.exists()) {
                throw new IOException(C2456G.m3868b(file, "failed to delete "));
            }
            long j10 = this.f66219f;
            long[] jArr = entry.f66234b;
            this.f66219f = j10 - jArr[i10];
            jArr[i10] = 0;
        }
        this.f66222j++;
        C24727B c24727b2 = this.f66220g;
        if (c24727b2 != null) {
            c24727b2.mo30720P(f66207X);
            c24727b2.mo30727k0(32);
            c24727b2.mo30720P(str);
            c24727b2.mo30727k0(10);
        }
        this.f66221h.remove(str);
        if (m26918j()) {
            this.f66212Q.m27270c(this.f66213T, 0L);
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m26924p() throws IOException {
        while (this.f66219f > this.f66215b) {
            for (b bVar : this.f66221h.values()) {
                if (!bVar.f66238f) {
                    m26923o(bVar);
                }
            }
            return;
        }
        this.f66209H = false;
    }
}
