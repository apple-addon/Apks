package p545a6;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileOutputStream;
import java.io.Flushable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.logging.Logger;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p067D1.C0748c;
import p149Gj.C1708A;
import p149Gj.C1723n;
import p149Gj.C1725p;
import p149Gj.C1732w;
import p195J3.C2462J;
import p234L0.C3408a;
import p292Nj.C4054H;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p436Uj.C6877d;
import p496Xj.ExecutorC7857b;
import p625ei.InterfaceC18310e;
import p775n6.C20758g;
import p803oi.InterfaceC21237p;
import p939wk.C24727B;
import p939wk.C24728C;
import p939wk.C24735J;
import p939wk.C24741e;
import p939wk.C24756t;
import p939wk.C24758v;
import p939wk.C24759w;
import p939wk.C24761y;
import p939wk.C24762z;

/* JADX INFO: renamed from: a6.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8423b implements Closeable, Flushable {

    /* JADX INFO: renamed from: Q */
    public static final C1723n f29189Q = new C1723n("[a-z0-9_-]{1,120}");

    /* JADX INFO: renamed from: H */
    public boolean f29190H;

    /* JADX INFO: renamed from: L */
    public boolean f29191L;

    /* JADX INFO: renamed from: M */
    public final C8424c f29192M;

    /* JADX INFO: renamed from: a */
    public final C24762z f29193a;

    /* JADX INFO: renamed from: b */
    public final long f29194b;

    /* JADX INFO: renamed from: c */
    public final C24762z f29195c;

    /* JADX INFO: renamed from: d */
    public final C24762z f29196d;

    /* JADX INFO: renamed from: e */
    public final C24762z f29197e;

    /* JADX INFO: renamed from: f */
    public final LinkedHashMap<String, b> f29198f;

    /* JADX INFO: renamed from: g */
    public final C6877d f29199g;

    /* JADX INFO: renamed from: h */
    public long f29200h;

    /* JADX INFO: renamed from: j */
    public int f29201j;

    /* JADX INFO: renamed from: k */
    public C24727B f29202k;

    /* JADX INFO: renamed from: l */
    public boolean f29203l;

    /* JADX INFO: renamed from: x */
    public boolean f29204x;

    /* JADX INFO: renamed from: y */
    public boolean f29205y;

    /* JADX INFO: renamed from: a6.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a {

        /* JADX INFO: renamed from: a */
        public final b f29206a;

        /* JADX INFO: renamed from: b */
        public boolean f29207b;

        /* JADX INFO: renamed from: c */
        public final boolean[] f29208c;

        public a(b bVar) {
            this.f29206a = bVar;
            C8423b.this.getClass();
            this.f29208c = new boolean[2];
        }

        /* JADX INFO: renamed from: a */
        public final void m10949a(boolean z10) {
            C8423b c8423b = C8423b.this;
            synchronized (c8423b) {
                try {
                    if (this.f29207b) {
                        throw new IllegalStateException("editor is closed");
                    }
                    if (C19981l.m26521c(this.f29206a.f29216g, this)) {
                        C8423b.m10936a(c8423b, this, z10);
                    }
                    this.f29207b = true;
                    Unit unit = Unit.f64582a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        /* JADX INFO: renamed from: b */
        public final C24762z m10950b(int i10) {
            C24762z c24762z;
            C8423b c8423b = C8423b.this;
            synchronized (c8423b) {
                if (this.f29207b) {
                    throw new IllegalStateException("editor is closed");
                }
                this.f29208c[i10] = true;
                C24762z c24762z2 = this.f29206a.f29213d.get(i10);
                C8424c c8424c = c8423b.f29192M;
                C24762z c24762z3 = c24762z2;
                if (!c8424c.m30828c(c24762z3)) {
                    C20758g.m27349a(c8424c.mo10956h(c24762z3));
                }
                c24762z = c24762z2;
            }
            return c24762z;
        }
    }

    /* JADX INFO: renamed from: a6.b$b */
    /* JADX INFO: compiled from: MusicApp */
    public final class b {

        /* JADX INFO: renamed from: a */
        public final String f29210a;

        /* JADX INFO: renamed from: b */
        public final long[] f29211b;

        /* JADX INFO: renamed from: c */
        public final ArrayList<C24762z> f29212c;

        /* JADX INFO: renamed from: d */
        public final ArrayList<C24762z> f29213d;

        /* JADX INFO: renamed from: e */
        public boolean f29214e;

        /* JADX INFO: renamed from: f */
        public boolean f29215f;

        /* JADX INFO: renamed from: g */
        public a f29216g;

        /* JADX INFO: renamed from: h */
        public int f29217h;

        public b(String str) {
            this.f29210a = str;
            C8423b.this.getClass();
            this.f29211b = new long[2];
            C8423b.this.getClass();
            this.f29212c = new ArrayList<>(2);
            C8423b.this.getClass();
            this.f29213d = new ArrayList<>(2);
            StringBuilder sb2 = new StringBuilder(str);
            sb2.append('.');
            int length = sb2.length();
            C8423b.this.getClass();
            for (int i10 = 0; i10 < 2; i10++) {
                sb2.append(i10);
                this.f29212c.add(C8423b.this.f29193a.m30844n(sb2.toString()));
                sb2.append(".tmp");
                this.f29213d.add(C8423b.this.f29193a.m30844n(sb2.toString()));
                sb2.setLength(length);
            }
        }

        /* JADX INFO: renamed from: a */
        public final c m10951a() {
            if (this.f29214e && this.f29216g == null && !this.f29215f) {
                ArrayList<C24762z> arrayList = this.f29212c;
                int size = arrayList.size();
                int i10 = 0;
                while (true) {
                    C8423b c8423b = C8423b.this;
                    if (i10 >= size) {
                        this.f29217h++;
                        return c8423b.new c(this);
                    }
                    if (c8423b.f29192M.m30828c(arrayList.get(i10))) {
                        i10++;
                    } else {
                        try {
                            c8423b.m10946n(this);
                            return null;
                        } catch (IOException unused) {
                        }
                    }
                }
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: a6.b$c */
    /* JADX INFO: compiled from: MusicApp */
    public final class c implements Closeable {

        /* JADX INFO: renamed from: a */
        public final b f29219a;

        /* JADX INFO: renamed from: b */
        public boolean f29220b;

        public c(b bVar) {
            this.f29219a = bVar;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            if (this.f29220b) {
                return;
            }
            this.f29220b = true;
            C8423b c8423b = C8423b.this;
            synchronized (c8423b) {
                b bVar = this.f29219a;
                int i10 = bVar.f29217h - 1;
                bVar.f29217h = i10;
                if (i10 == 0 && bVar.f29215f) {
                    C1723n c1723n = C8423b.f29189Q;
                    c8423b.m10946n(bVar);
                }
                Unit unit = Unit.f64582a;
            }
        }
    }

    /* JADX INFO: renamed from: a6.b$d */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "coil.disk.DiskLruCache$launchCleanup$1", m24904f = "DiskLruCache.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class d extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        public d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C8423b.this.new d(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            C8423b c8423b = C8423b.this;
            synchronized (c8423b) {
                try {
                    if (!c8423b.f29204x || c8423b.f29205y) {
                        return Unit.f64582a;
                    }
                    try {
                        c8423b.m10947o();
                    } catch (IOException unused) {
                        c8423b.f29190H = true;
                    }
                    try {
                        if (c8423b.f29201j >= 2000) {
                            c8423b.m10948r();
                        }
                    } catch (IOException unused2) {
                        c8423b.f29191L = true;
                        c8423b.f29202k = C24758v.m30834a(new C24741e());
                    }
                    return Unit.f64582a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public C8423b(long j10, ExecutorC7857b executorC7857b, C24756t c24756t, C24762z c24762z) {
        this.f29193a = c24762z;
        this.f29194b = j10;
        if (j10 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        this.f29195c = c24762z.m30844n("journal");
        this.f29196d = c24762z.m30844n("journal.tmp");
        this.f29197e = c24762z.m30844n("journal.bkp");
        this.f29198f = new LinkedHashMap<>(0, 0.75f, true);
        this.f29199g = C4054H.m6142a(InterfaceC18310e.a.C26213a.m24332c(C1725p.m2943c(), executorC7857b.mo6127v0(1, null)));
        this.f29192M = new C8424c(c24756t);
    }

    /* JADX WARN: Code duplicated, block: B:58:0x0115 A[Catch: all -> 0x0031, TRY_LEAVE, TryCatch #0 {, blocks: (B:3:0x0001, B:7:0x000f, B:11:0x0016, B:13:0x001c, B:15:0x002c, B:23:0x003a, B:25:0x0052, B:29:0x006f, B:31:0x007d, B:33:0x0084, B:26:0x0058, B:28:0x0068, B:37:0x00a4, B:39:0x00ab, B:42:0x00b0, B:44:0x00c1, B:47:0x00c6, B:52:0x0101, B:54:0x010c, B:58:0x0115, B:48:0x00de, B:50:0x00f3, B:51:0x00fe, B:36:0x0094, B:61:0x011a, B:62:0x0121), top: B:65:0x0001 }] */
    /* JADX INFO: renamed from: a */
    public static final void m10936a(C8423b c8423b, a aVar, boolean z10) {
        synchronized (c8423b) {
            b bVar = aVar.f29206a;
            if (!C19981l.m26521c(bVar.f29216g, aVar)) {
                throw new IllegalStateException("Check failed.");
            }
            if (!z10 || bVar.f29215f) {
                for (int i10 = 0; i10 < 2; i10++) {
                    c8423b.f29192M.m30827b(bVar.f29213d.get(i10));
                }
            } else {
                for (int i11 = 0; i11 < 2; i11++) {
                    if (aVar.f29208c[i11] && !c8423b.f29192M.m30828c(bVar.f29213d.get(i11))) {
                        aVar.m10949a(false);
                        return;
                    }
                }
                for (int i12 = 0; i12 < 2; i12++) {
                    C24762z c24762z = bVar.f29213d.get(i12);
                    C24762z c24762z2 = bVar.f29212c.get(i12);
                    if (c8423b.f29192M.m30828c(c24762z)) {
                        c8423b.f29192M.m10958j(c24762z, c24762z2);
                    } else {
                        C8424c c8424c = c8423b.f29192M;
                        C24762z c24762z3 = bVar.f29212c.get(i12);
                        if (!c8424c.m30828c(c24762z3)) {
                            C20758g.m27349a(c8424c.mo10956h(c24762z3));
                        }
                    }
                    long j10 = bVar.f29211b[i12];
                    Long l = c8423b.f29192M.m30829e(c24762z2).f84274d;
                    long jLongValue = l != null ? l.longValue() : 0L;
                    bVar.f29211b[i12] = jLongValue;
                    c8423b.f29200h = (c8423b.f29200h - j10) + jLongValue;
                }
            }
            bVar.f29216g = null;
            if (bVar.f29215f) {
                c8423b.m10946n(bVar);
                return;
            }
            c8423b.f29201j++;
            C24727B c24727b = c8423b.f29202k;
            C19981l.m26522d(c24727b);
            if (z10 || bVar.f29214e) {
                bVar.f29214e = true;
                c24727b.mo30720P("CLEAN");
                c24727b.mo30727k0(32);
                c24727b.mo30720P(bVar.f29210a);
                for (long j11 : bVar.f29211b) {
                    c24727b.mo30727k0(32);
                    c24727b.mo30723Z(j11);
                }
                c24727b.mo30727k0(10);
            } else {
                c8423b.f29198f.remove(bVar.f29210a);
                c24727b.mo30720P("REMOVE");
                c24727b.mo30727k0(32);
                c24727b.mo30720P(bVar.f29210a);
                c24727b.mo30727k0(10);
            }
            c24727b.flush();
            if (c8423b.f29200h > c8423b.f29194b) {
                c8423b.m10941i();
            } else if (c8423b.f29201j >= 2000) {
                c8423b.m10941i();
            }
        }
    }

    /* JADX INFO: renamed from: p */
    public static void m10937p(String str) {
        if (!f29189Q.m2938e(str)) {
            throw new IllegalArgumentException(C2462J.m3878c('\"', "keys must match regex [a-z0-9_-]{1,120}: \"", str).toString());
        }
    }

    /* JADX INFO: renamed from: b */
    public final synchronized a m10938b(String str) {
        try {
            if (this.f29205y) {
                throw new IllegalStateException("cache is closed");
            }
            m10937p(str);
            m10940h();
            b bVar = this.f29198f.get(str);
            if ((bVar != null ? bVar.f29216g : null) != null) {
                return null;
            }
            if (bVar != null && bVar.f29217h != 0) {
                return null;
            }
            if (!this.f29190H && !this.f29191L) {
                C24727B c24727b = this.f29202k;
                C19981l.m26522d(c24727b);
                c24727b.mo30720P("DIRTY");
                c24727b.mo30727k0(32);
                c24727b.mo30720P(str);
                c24727b.mo30727k0(10);
                c24727b.flush();
                if (this.f29203l) {
                    return null;
                }
                if (bVar == null) {
                    bVar = new b(str);
                    this.f29198f.put(str, bVar);
                }
                a aVar = new a(bVar);
                bVar.f29216g = aVar;
                return aVar;
            }
            m10941i();
            return null;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: c */
    public final synchronized c m10939c(String str) {
        c cVarM10951a;
        if (this.f29205y) {
            throw new IllegalStateException("cache is closed");
        }
        m10937p(str);
        m10940h();
        b bVar = this.f29198f.get(str);
        if (bVar != null && (cVarM10951a = bVar.m10951a()) != null) {
            boolean z10 = true;
            this.f29201j++;
            C24727B c24727b = this.f29202k;
            C19981l.m26522d(c24727b);
            c24727b.mo30720P("READ");
            c24727b.mo30727k0(32);
            c24727b.mo30720P(str);
            c24727b.mo30727k0(10);
            if (this.f29201j < 2000) {
                z10 = false;
            }
            if (z10) {
                m10941i();
            }
            return cVarM10951a;
        }
        return null;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        try {
            if (this.f29204x && !this.f29205y) {
                for (b bVar : (b[]) this.f29198f.values().toArray(new b[0])) {
                    a aVar = bVar.f29216g;
                    if (aVar != null) {
                        b bVar2 = aVar.f29206a;
                        if (C19981l.m26521c(bVar2.f29216g, aVar)) {
                            bVar2.f29215f = true;
                        }
                    }
                }
                m10947o();
                C4054H.m6145d(this.f29199g, null);
                C24727B c24727b = this.f29202k;
                C19981l.m26522d(c24727b);
                c24727b.close();
                this.f29202k = null;
                this.f29205y = true;
                return;
            }
            this.f29205y = true;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // java.io.Flushable
    public final synchronized void flush() {
        if (this.f29204x) {
            if (this.f29205y) {
                throw new IllegalStateException("cache is closed");
            }
            m10947o();
            C24727B c24727b = this.f29202k;
            C19981l.m26522d(c24727b);
            c24727b.flush();
        }
    }

    /* JADX INFO: renamed from: h */
    public final synchronized void m10940h() {
        try {
            if (this.f29204x) {
                return;
            }
            this.f29192M.m30827b(this.f29196d);
            if (this.f29192M.m30828c(this.f29197e)) {
                if (this.f29192M.m30828c(this.f29195c)) {
                    this.f29192M.m30827b(this.f29197e);
                } else {
                    this.f29192M.m10958j(this.f29197e, this.f29195c);
                }
            }
            if (this.f29192M.m30828c(this.f29195c)) {
                try {
                    m10944l();
                    m10943k();
                    this.f29204x = true;
                    return;
                } catch (IOException unused) {
                    try {
                        close();
                        C0748c.m1368i(this.f29192M, this.f29193a);
                        this.f29205y = false;
                        m10948r();
                        this.f29204x = true;
                    } catch (Throwable th2) {
                        this.f29205y = false;
                        throw th2;
                    }
                }
            }
            m10948r();
            this.f29204x = true;
        } catch (Throwable th3) {
            throw th3;
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m10941i() {
        C4101g.m6221c(this.f29199g, null, null, new d(null), 3);
    }

    /* JADX INFO: renamed from: j */
    public final C24727B m10942j() {
        C8424c c8424c = this.f29192M;
        c8424c.getClass();
        C24762z file = this.f29195c;
        C19981l.m26525g(file, "file");
        c8424c.getClass();
        C19981l.m26525g(file, "file");
        c8424c.f29223b.getClass();
        File fileM30845o = file.m30845o();
        Logger logger = C24759w.f84295a;
        return C24758v.m30834a(new C8426e(new C24761y(new FileOutputStream(fileM30845o, true), new C24735J()), new C8425d(this, 0)));
    }

    /* JADX INFO: renamed from: k */
    public final void m10943k() throws IOException {
        Iterator<b> it = this.f29198f.values().iterator();
        long j10 = 0;
        while (it.hasNext()) {
            b next = it.next();
            int i10 = 0;
            if (next.f29216g == null) {
                while (i10 < 2) {
                    j10 += next.f29211b[i10];
                    i10++;
                }
            } else {
                next.f29216g = null;
                while (i10 < 2) {
                    C24762z c24762z = next.f29212c.get(i10);
                    C8424c c8424c = this.f29192M;
                    c8424c.m30827b(c24762z);
                    c8424c.m30827b(next.f29213d.get(i10));
                    i10++;
                }
                it.remove();
            }
        }
        this.f29200h = j10;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:37:0x00c4  */
    /* JADX INFO: renamed from: l */
    public final void m10944l() throws Throwable {
        Unit unit;
        C24728C c24728cM30835b = C24758v.m30835b(this.f29192M.mo10957i(this.f29195c));
        Throwable th2 = null;
        try {
            String strM30743o = c24728cM30835b.m30743o(Long.MAX_VALUE);
            String strM30743o2 = c24728cM30835b.m30743o(Long.MAX_VALUE);
            String strM30743o3 = c24728cM30835b.m30743o(Long.MAX_VALUE);
            String strM30743o4 = c24728cM30835b.m30743o(Long.MAX_VALUE);
            String strM30743o5 = c24728cM30835b.m30743o(Long.MAX_VALUE);
            if (!"libcore.io.DiskLruCache".equals(strM30743o) || !"1".equals(strM30743o2) || !C19981l.m26521c(String.valueOf(1), strM30743o3) || !C19981l.m26521c(String.valueOf(2), strM30743o4) || strM30743o5.length() > 0) {
                throw new IOException("unexpected journal header: [" + strM30743o + ", " + strM30743o2 + ", " + strM30743o3 + ", " + strM30743o4 + ", " + strM30743o5 + ']');
            }
            int i10 = 0;
            while (true) {
                try {
                    m10945m(c24728cM30835b.m30743o(Long.MAX_VALUE));
                    i10++;
                } catch (EOFException unused) {
                    this.f29201j = i10 - this.f29198f.size();
                    if (c24728cM30835b.m30731a()) {
                        this.f29202k = m10942j();
                    } else {
                        m10948r();
                    }
                    unit = Unit.f64582a;
                    try {
                        c24728cM30835b.close();
                    } catch (Throwable th3) {
                        th2 = th3;
                    }
                    if (th2 == null) {
                        throw th2;
                    }
                    C19981l.m26522d(unit);
                }
            }
        } catch (Throwable th4) {
            try {
                c24728cM30835b.close();
            } catch (Throwable th5) {
                C3408a.m5302g(th4, th5);
            }
            th2 = th4;
            unit = null;
            if (th2 == null) {
                throw th2;
            }
            C19981l.m26522d(unit);
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m10945m(String str) throws IOException {
        String strSubstring;
        int iM2857N = C1708A.m2857N(str, ' ', 0, 6);
        if (iM2857N == -1) {
            throw new IOException("unexpected journal line: ".concat(str));
        }
        int i10 = iM2857N + 1;
        int iM2857N2 = C1708A.m2857N(str, ' ', i10, 4);
        LinkedHashMap<String, b> linkedHashMap = this.f29198f;
        if (iM2857N2 == -1) {
            strSubstring = str.substring(i10);
            C19981l.m26524f(strSubstring, "substring(...)");
            if (iM2857N == 6 && C1732w.m2973E(str, "REMOVE", false)) {
                linkedHashMap.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i10, iM2857N2);
            C19981l.m26524f(strSubstring, "substring(...)");
        }
        b bVar = linkedHashMap.get(strSubstring);
        if (bVar == null) {
            bVar = new b(strSubstring);
            linkedHashMap.put(strSubstring, bVar);
        }
        b bVar2 = bVar;
        if (iM2857N2 == -1 || iM2857N != 5 || !C1732w.m2973E(str, "CLEAN", false)) {
            if (iM2857N2 == -1 && iM2857N == 5 && C1732w.m2973E(str, "DIRTY", false)) {
                bVar2.f29216g = new a(bVar2);
                return;
            } else {
                if (iM2857N2 != -1 || iM2857N != 4 || !C1732w.m2973E(str, "READ", false)) {
                    throw new IOException("unexpected journal line: ".concat(str));
                }
                return;
            }
        }
        String strSubstring2 = str.substring(iM2857N2 + 1);
        C19981l.m26524f(strSubstring2, "substring(...)");
        List listM2871b0 = C1708A.m2871b0(strSubstring2, new char[]{' '});
        bVar2.f29214e = true;
        bVar2.f29216g = null;
        int size = listM2871b0.size();
        C8423b.this.getClass();
        if (size != 2) {
            throw new IOException("unexpected journal line: " + listM2871b0);
        }
        try {
            int size2 = listM2871b0.size();
            for (int i11 = 0; i11 < size2; i11++) {
                bVar2.f29211b[i11] = Long.parseLong((String) listM2871b0.get(i11));
            }
        } catch (NumberFormatException unused) {
            throw new IOException("unexpected journal line: " + listM2871b0);
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m10946n(b bVar) throws IOException {
        C24727B c24727b;
        int i10 = bVar.f29217h;
        String str = bVar.f29210a;
        if (i10 > 0 && (c24727b = this.f29202k) != null) {
            c24727b.mo30720P("DIRTY");
            c24727b.mo30727k0(32);
            c24727b.mo30720P(str);
            c24727b.mo30727k0(10);
            c24727b.flush();
        }
        if (bVar.f29217h > 0 || bVar.f29216g != null) {
            bVar.f29215f = true;
            return;
        }
        for (int i11 = 0; i11 < 2; i11++) {
            this.f29192M.m30827b(bVar.f29212c.get(i11));
            long j10 = this.f29200h;
            long[] jArr = bVar.f29211b;
            this.f29200h = j10 - jArr[i11];
            jArr[i11] = 0;
        }
        this.f29201j++;
        C24727B c24727b2 = this.f29202k;
        if (c24727b2 != null) {
            c24727b2.mo30720P("REMOVE");
            c24727b2.mo30727k0(32);
            c24727b2.mo30720P(str);
            c24727b2.mo30727k0(10);
        }
        this.f29198f.remove(str);
        if (this.f29201j >= 2000) {
            m10941i();
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m10947o() throws IOException {
        while (this.f29200h > this.f29194b) {
            for (b bVar : this.f29198f.values()) {
                if (!bVar.f29215f) {
                    m10946n(bVar);
                }
            }
            return;
        }
        this.f29190H = false;
    }

    /* JADX INFO: renamed from: r */
    public final synchronized void m10948r() {
        Unit unit;
        try {
            C24727B c24727b = this.f29202k;
            if (c24727b != null) {
                c24727b.close();
            }
            C24727B c24727bM30834a = C24758v.m30834a(this.f29192M.mo10956h(this.f29196d));
            Throwable th2 = null;
            try {
                c24727bM30834a.mo30720P("libcore.io.DiskLruCache");
                c24727bM30834a.mo30727k0(10);
                c24727bM30834a.mo30720P("1");
                c24727bM30834a.mo30727k0(10);
                c24727bM30834a.mo30723Z(1);
                c24727bM30834a.mo30727k0(10);
                c24727bM30834a.mo30723Z(2);
                c24727bM30834a.mo30727k0(10);
                c24727bM30834a.mo30727k0(10);
                for (b bVar : this.f29198f.values()) {
                    if (bVar.f29216g != null) {
                        c24727bM30834a.mo30720P("DIRTY");
                        c24727bM30834a.mo30727k0(32);
                        c24727bM30834a.mo30720P(bVar.f29210a);
                        c24727bM30834a.mo30727k0(10);
                    } else {
                        c24727bM30834a.mo30720P("CLEAN");
                        c24727bM30834a.mo30727k0(32);
                        c24727bM30834a.mo30720P(bVar.f29210a);
                        for (long j10 : bVar.f29211b) {
                            c24727bM30834a.mo30727k0(32);
                            c24727bM30834a.mo30723Z(j10);
                        }
                        c24727bM30834a.mo30727k0(10);
                    }
                }
                unit = Unit.f64582a;
                try {
                    c24727bM30834a.close();
                } catch (Throwable th3) {
                    th2 = th3;
                }
            } catch (Throwable th4) {
                try {
                    c24727bM30834a.close();
                } catch (Throwable th5) {
                    C3408a.m5302g(th4, th5);
                }
                unit = null;
                th2 = th4;
            }
            if (th2 != null) {
                throw th2;
            }
            C19981l.m26522d(unit);
            if (this.f29192M.m30828c(this.f29195c)) {
                this.f29192M.m10958j(this.f29195c, this.f29197e);
                this.f29192M.m10958j(this.f29196d, this.f29195c);
                this.f29192M.m30827b(this.f29197e);
            } else {
                this.f29192M.m10958j(this.f29196d, this.f29195c);
            }
            this.f29202k = m10942j();
            this.f29201j = 0;
            this.f29203l = false;
            this.f29191L = false;
        } catch (Throwable th6) {
            throw th6;
        }
    }
}
