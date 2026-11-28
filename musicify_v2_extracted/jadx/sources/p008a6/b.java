package p008a6;

import Gj.A;
import Gj.n;
import J3.J;
import Nj.C1699g;
import Nj.G;
import Nj.H;
import Uj.C2505d;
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
import kotlin.jvm.internal.l;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p276n6.g;
import p308oi.p;
import wk.B;
import wk.C;
import wk.C6715e;
import wk.t;
import wk.v;
import wk.w;
import wk.y;
import wk.z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b implements Closeable, Flushable {

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public static final n f28780Q = new n("[a-z0-9_-]{1,120}");

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public boolean f28781H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public boolean f28782L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final p008a6.c f28783M;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z f28784a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f28785b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final z f28786c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final z f28787d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final z f28788e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final LinkedHashMap<String, C0331b> f28789f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C2505d f28790g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f28791h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f28792j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public B f28793k;
    public boolean l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f28794x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f28795y;

    /* JADX INFO: compiled from: MusicApp */
    public final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final C0331b f28796a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f28797b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean[] f28798c;

        public a(C0331b c0331b) {
            this.f28796a = c0331b;
            b.this.getClass();
            this.f28798c = new boolean[2];
        }

        public final void a(boolean z10) {
            b bVar = b.this;
            synchronized (bVar) {
                try {
                    if (this.f28797b) {
                        throw new IllegalStateException("editor is closed");
                    }
                    if (l.c(this.f28796a.f28806g, this)) {
                        b.a(bVar, this, z10);
                    }
                    this.f28797b = true;
                    Unit unit = Unit.f62964a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public final z b(int i10) {
            z zVar;
            b bVar = b.this;
            synchronized (bVar) {
                if (this.f28797b) {
                    throw new IllegalStateException("editor is closed");
                }
                this.f28798c[i10] = true;
                z zVar2 = this.f28796a.f28803d.get(i10);
                p008a6.c cVar = bVar.f28783M;
                z zVar3 = zVar2;
                if (!cVar.c(zVar3)) {
                    g.a(cVar.h(zVar3));
                }
                zVar = zVar2;
            }
            return zVar;
        }
    }

    /* JADX INFO: renamed from: a6.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public final class C0331b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f28800a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long[] f28801b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final ArrayList<z> f28802c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final ArrayList<z> f28803d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f28804e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f28805f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public a f28806g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f28807h;

        public C0331b(String str) {
            this.f28800a = str;
            b.this.getClass();
            this.f28801b = new long[2];
            b.this.getClass();
            this.f28802c = new ArrayList<>(2);
            b.this.getClass();
            this.f28803d = new ArrayList<>(2);
            StringBuilder sb2 = new StringBuilder(str);
            sb2.append('.');
            int length = sb2.length();
            b.this.getClass();
            for (int i10 = 0; i10 < 2; i10++) {
                sb2.append(i10);
                this.f28802c.add(b.this.f28784a.n(sb2.toString()));
                sb2.append(".tmp");
                this.f28803d.add(b.this.f28784a.n(sb2.toString()));
                sb2.setLength(length);
            }
        }

        public final c a() {
            if (this.f28804e && this.f28806g == null && !this.f28805f) {
                ArrayList<z> arrayList = this.f28802c;
                int size = arrayList.size();
                int i10 = 0;
                while (true) {
                    b bVar = b.this;
                    if (i10 >= size) {
                        this.f28807h++;
                        return bVar.new c(this);
                    }
                    if (bVar.f28783M.c(arrayList.get(i10))) {
                        i10++;
                    } else {
                        try {
                            bVar.n(this);
                            return null;
                        } catch (IOException unused) {
                        }
                    }
                }
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class c implements Closeable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final C0331b f28809a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f28810b;

        public c(C0331b c0331b) {
            this.f28809a = c0331b;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            if (this.f28810b) {
                return;
            }
            this.f28810b = true;
            b bVar = b.this;
            synchronized (bVar) {
                C0331b c0331b = this.f28809a;
                int i10 = c0331b.f28807h - 1;
                c0331b.f28807h = i10;
                if (i10 == 0 && c0331b.f28805f) {
                    n nVar = b.f28780Q;
                    bVar.n(c0331b);
                }
                Unit unit = Unit.f62964a;
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "coil.disk.DiskLruCache$launchCleanup$1", f = "DiskLruCache.kt", l = {}, m = "invokeSuspend")
    public static final class d extends i implements p<G, Continuation<? super Unit>, Object> {
        public d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return b.this.new d(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((d) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            r.b(obj);
            b bVar = b.this;
            synchronized (bVar) {
                if (!bVar.f28794x || bVar.f28795y) {
                    return Unit.f62964a;
                }
                try {
                    bVar.o();
                } catch (IOException unused) {
                    bVar.f28781H = true;
                }
                try {
                    if (bVar.f28792j >= 2000) {
                        bVar.r();
                    }
                } catch (IOException unused2) {
                    bVar.f28782L = true;
                    bVar.f28793k = v.a(new C6715e());
                }
                return Unit.f62964a;
            }
        }
    }

    public b(long j10, Xj.b bVar, t tVar, z zVar) {
        this.f28784a = zVar;
        this.f28785b = j10;
        if (j10 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        this.f28786c = zVar.n("journal");
        this.f28787d = zVar.n("journal.tmp");
        this.f28788e = zVar.n("journal.bkp");
        this.f28789f = new LinkedHashMap<>(0, 0.75f, true);
        this.f28790g = H.a(ei.e.a.C0675a.c(Gj.p.c(), bVar.v0(1, null)));
        this.f28783M = new p008a6.c(tVar);
    }

    /* JADX WARN: Code duplicated, block: B:58:0x0115 A[Catch: all -> 0x0031, TRY_LEAVE, TryCatch #0 {, blocks: (B:3:0x0001, B:7:0x000f, B:11:0x0016, B:13:0x001c, B:15:0x002c, B:23:0x003a, B:25:0x0052, B:29:0x006f, B:31:0x007d, B:33:0x0084, B:26:0x0058, B:28:0x0068, B:37:0x00a4, B:39:0x00ab, B:42:0x00b0, B:44:0x00c1, B:47:0x00c6, B:52:0x0101, B:54:0x010c, B:58:0x0115, B:48:0x00de, B:50:0x00f3, B:51:0x00fe, B:36:0x0094, B:61:0x011a, B:62:0x0121), top: B:65:0x0001 }] */
    public static final void a(b bVar, a aVar, boolean z10) {
        synchronized (bVar) {
            C0331b c0331b = aVar.f28796a;
            if (!l.c(c0331b.f28806g, aVar)) {
                throw new IllegalStateException("Check failed.");
            }
            if (!z10 || c0331b.f28805f) {
                for (int i10 = 0; i10 < 2; i10++) {
                    bVar.f28783M.b(c0331b.f28803d.get(i10));
                }
            } else {
                for (int i11 = 0; i11 < 2; i11++) {
                    if (aVar.f28798c[i11] && !bVar.f28783M.c(c0331b.f28803d.get(i11))) {
                        aVar.a(false);
                        return;
                    }
                }
                for (int i12 = 0; i12 < 2; i12++) {
                    z zVar = c0331b.f28803d.get(i12);
                    z zVar2 = c0331b.f28802c.get(i12);
                    if (bVar.f28783M.c(zVar)) {
                        bVar.f28783M.j(zVar, zVar2);
                    } else {
                        p008a6.c cVar = bVar.f28783M;
                        z zVar3 = c0331b.f28802c.get(i12);
                        if (!cVar.c(zVar3)) {
                            g.a(cVar.h(zVar3));
                        }
                    }
                    long j10 = c0331b.f28801b[i12];
                    Long l = bVar.f28783M.e(zVar2).f82429d;
                    long jLongValue = l != null ? l.longValue() : 0L;
                    c0331b.f28801b[i12] = jLongValue;
                    bVar.f28791h = (bVar.f28791h - j10) + jLongValue;
                }
            }
            c0331b.f28806g = null;
            if (c0331b.f28805f) {
                bVar.n(c0331b);
                return;
            }
            bVar.f28792j++;
            B b10 = bVar.f28793k;
            l.d(b10);
            if (z10 || c0331b.f28804e) {
                c0331b.f28804e = true;
                b10.P("CLEAN");
                b10.k0(32);
                b10.P(c0331b.f28800a);
                for (long j11 : c0331b.f28801b) {
                    b10.k0(32);
                    b10.Z(j11);
                }
                b10.k0(10);
            } else {
                bVar.f28789f.remove(c0331b.f28800a);
                b10.P("REMOVE");
                b10.k0(32);
                b10.P(c0331b.f28800a);
                b10.k0(10);
            }
            b10.flush();
            if (bVar.f28791h > bVar.f28785b) {
                bVar.i();
            } else if (bVar.f28792j >= 2000) {
                bVar.i();
            }
        }
    }

    public static void p(String str) {
        if (!f28780Q.e(str)) {
            throw new IllegalArgumentException(J.c('\"', "keys must match regex [a-z0-9_-]{1,120}: \"", str).toString());
        }
    }

    public final synchronized a b(String str) {
        try {
            if (this.f28795y) {
                throw new IllegalStateException("cache is closed");
            }
            p(str);
            h();
            C0331b c0331b = this.f28789f.get(str);
            if ((c0331b != null ? c0331b.f28806g : null) != null) {
                return null;
            }
            if (c0331b != null && c0331b.f28807h != 0) {
                return null;
            }
            if (!this.f28781H && !this.f28782L) {
                B b10 = this.f28793k;
                l.d(b10);
                b10.P("DIRTY");
                b10.k0(32);
                b10.P(str);
                b10.k0(10);
                b10.flush();
                if (this.l) {
                    return null;
                }
                if (c0331b == null) {
                    c0331b = new C0331b(str);
                    this.f28789f.put(str, c0331b);
                }
                a aVar = new a(c0331b);
                c0331b.f28806g = aVar;
                return aVar;
            }
            i();
            return null;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized c c(String str) {
        c cVarA;
        if (this.f28795y) {
            throw new IllegalStateException("cache is closed");
        }
        p(str);
        h();
        C0331b c0331b = this.f28789f.get(str);
        if (c0331b != null && (cVarA = c0331b.a()) != null) {
            boolean z10 = true;
            this.f28792j++;
            B b10 = this.f28793k;
            l.d(b10);
            b10.P("READ");
            b10.k0(32);
            b10.P(str);
            b10.k0(10);
            if (this.f28792j < 2000) {
                z10 = false;
            }
            if (z10) {
                i();
            }
            return cVarA;
        }
        return null;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        try {
            if (this.f28794x && !this.f28795y) {
                for (C0331b c0331b : (C0331b[]) this.f28789f.values().toArray(new C0331b[0])) {
                    a aVar = c0331b.f28806g;
                    if (aVar != null) {
                        C0331b c0331b2 = aVar.f28796a;
                        if (l.c(c0331b2.f28806g, aVar)) {
                            c0331b2.f28805f = true;
                        }
                    }
                }
                o();
                H.d(this.f28790g, null);
                B b10 = this.f28793k;
                l.d(b10);
                b10.close();
                this.f28793k = null;
                this.f28795y = true;
                return;
            }
            this.f28795y = true;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // java.io.Flushable
    public final synchronized void flush() {
        if (this.f28794x) {
            if (this.f28795y) {
                throw new IllegalStateException("cache is closed");
            }
            o();
            B b10 = this.f28793k;
            l.d(b10);
            b10.flush();
        }
    }

    public final synchronized void h() {
        try {
            if (this.f28794x) {
                return;
            }
            this.f28783M.b(this.f28787d);
            if (this.f28783M.c(this.f28788e)) {
                if (this.f28783M.c(this.f28786c)) {
                    this.f28783M.b(this.f28788e);
                } else {
                    this.f28783M.j(this.f28788e, this.f28786c);
                }
            }
            if (this.f28783M.c(this.f28786c)) {
                try {
                    l();
                    k();
                    this.f28794x = true;
                    return;
                } catch (IOException unused) {
                    try {
                        close();
                        D1.c.i(this.f28783M, this.f28784a);
                        this.f28795y = false;
                        r();
                        this.f28794x = true;
                    } catch (Throwable th2) {
                        this.f28795y = false;
                        throw th2;
                    }
                }
            }
            r();
            this.f28794x = true;
        } catch (Throwable th3) {
            throw th3;
        }
    }

    public final void i() {
        C1699g.c(this.f28790g, null, null, new d(null), 3);
    }

    public final B j() {
        p008a6.c cVar = this.f28783M;
        cVar.getClass();
        z file = this.f28786c;
        l.g(file, "file");
        cVar.getClass();
        l.g(file, "file");
        cVar.f28813b.getClass();
        File fileO = file.o();
        Logger logger = w.f82450a;
        return v.a(new e(new y(new FileOutputStream(fileO, true), new wk.J()), new p008a6.d(this, 0)));
    }

    public final void k() throws IOException {
        Iterator<C0331b> it = this.f28789f.values().iterator();
        long j10 = 0;
        while (it.hasNext()) {
            C0331b next = it.next();
            int i10 = 0;
            if (next.f28806g == null) {
                while (i10 < 2) {
                    j10 += next.f28801b[i10];
                    i10++;
                }
            } else {
                next.f28806g = null;
                while (i10 < 2) {
                    z zVar = next.f28802c.get(i10);
                    p008a6.c cVar = this.f28783M;
                    cVar.b(zVar);
                    cVar.b(next.f28803d.get(i10));
                    i10++;
                }
                it.remove();
            }
        }
        this.f28791h = j10;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:37:0x00c4  */
    public final void l() throws Throwable {
        Unit unit;
        C cB = v.b(this.f28783M.i(this.f28786c));
        Throwable th2 = null;
        try {
            String strO = cB.o(Long.MAX_VALUE);
            String strO2 = cB.o(Long.MAX_VALUE);
            String strO3 = cB.o(Long.MAX_VALUE);
            String strO4 = cB.o(Long.MAX_VALUE);
            String strO5 = cB.o(Long.MAX_VALUE);
            if (!"libcore.io.DiskLruCache".equals(strO) || !"1".equals(strO2) || !l.c(String.valueOf(1), strO3) || !l.c(String.valueOf(2), strO4) || strO5.length() > 0) {
                throw new IOException("unexpected journal header: [" + strO + ", " + strO2 + ", " + strO3 + ", " + strO4 + ", " + strO5 + ']');
            }
            int i10 = 0;
            while (true) {
                try {
                    m(cB.o(Long.MAX_VALUE));
                    i10++;
                } catch (EOFException unused) {
                    this.f28792j = i10 - this.f28789f.size();
                    if (cB.a()) {
                        this.f28793k = j();
                    } else {
                        r();
                    }
                    unit = Unit.f62964a;
                    try {
                        cB.close();
                    } catch (Throwable th3) {
                        th2 = th3;
                    }
                    if (th2 == null) {
                        throw th2;
                    }
                    l.d(unit);
                }
            }
        } catch (Throwable th4) {
            try {
                cB.close();
            } catch (Throwable th5) {
                L0.a.g(th4, th5);
            }
            th2 = th4;
            unit = null;
            if (th2 == null) {
                throw th2;
            }
            l.d(unit);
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
        LinkedHashMap<String, C0331b> linkedHashMap = this.f28789f;
        if (iN2 == -1) {
            strSubstring = str.substring(i10);
            l.f(strSubstring, "substring(...)");
            if (iN == 6 && Gj.w.E(str, "REMOVE", false)) {
                linkedHashMap.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i10, iN2);
            l.f(strSubstring, "substring(...)");
        }
        C0331b c0331b = linkedHashMap.get(strSubstring);
        if (c0331b == null) {
            c0331b = new C0331b(strSubstring);
            linkedHashMap.put(strSubstring, c0331b);
        }
        C0331b c0331b2 = c0331b;
        if (iN2 == -1 || iN != 5 || !Gj.w.E(str, "CLEAN", false)) {
            if (iN2 == -1 && iN == 5 && Gj.w.E(str, "DIRTY", false)) {
                c0331b2.f28806g = new a(c0331b2);
                return;
            } else {
                if (iN2 != -1 || iN != 4 || !Gj.w.E(str, "READ", false)) {
                    throw new IOException("unexpected journal line: ".concat(str));
                }
                return;
            }
        }
        String strSubstring2 = str.substring(iN2 + 1);
        l.f(strSubstring2, "substring(...)");
        List listB0 = A.b0(strSubstring2, new char[]{' '});
        c0331b2.f28804e = true;
        c0331b2.f28806g = null;
        int size = listB0.size();
        b.this.getClass();
        if (size != 2) {
            throw new IOException("unexpected journal line: " + listB0);
        }
        try {
            int size2 = listB0.size();
            for (int i11 = 0; i11 < size2; i11++) {
                c0331b2.f28801b[i11] = Long.parseLong((String) listB0.get(i11));
            }
        } catch (NumberFormatException unused) {
            throw new IOException("unexpected journal line: " + listB0);
        }
    }

    public final void n(C0331b c0331b) throws IOException {
        B b10;
        int i10 = c0331b.f28807h;
        String str = c0331b.f28800a;
        if (i10 > 0 && (b10 = this.f28793k) != null) {
            b10.P("DIRTY");
            b10.k0(32);
            b10.P(str);
            b10.k0(10);
            b10.flush();
        }
        if (c0331b.f28807h > 0 || c0331b.f28806g != null) {
            c0331b.f28805f = true;
            return;
        }
        for (int i11 = 0; i11 < 2; i11++) {
            this.f28783M.b(c0331b.f28802c.get(i11));
            long j10 = this.f28791h;
            long[] jArr = c0331b.f28801b;
            this.f28791h = j10 - jArr[i11];
            jArr[i11] = 0;
        }
        this.f28792j++;
        B b11 = this.f28793k;
        if (b11 != null) {
            b11.P("REMOVE");
            b11.k0(32);
            b11.P(str);
            b11.k0(10);
        }
        this.f28789f.remove(str);
        if (this.f28792j >= 2000) {
            i();
        }
    }

    public final void o() throws IOException {
        while (this.f28791h > this.f28785b) {
            for (C0331b c0331b : this.f28789f.values()) {
                if (!c0331b.f28805f) {
                    n(c0331b);
                }
            }
            return;
        }
        this.f28781H = false;
    }

    public final synchronized void r() {
        Unit unit;
        try {
            B b10 = this.f28793k;
            if (b10 != null) {
                b10.close();
            }
            B bA = v.a(this.f28783M.h(this.f28787d));
            Throwable th2 = null;
            try {
                bA.P("libcore.io.DiskLruCache");
                bA.k0(10);
                bA.P("1");
                bA.k0(10);
                bA.Z(1);
                bA.k0(10);
                bA.Z(2);
                bA.k0(10);
                bA.k0(10);
                for (C0331b c0331b : this.f28789f.values()) {
                    if (c0331b.f28806g != null) {
                        bA.P("DIRTY");
                        bA.k0(32);
                        bA.P(c0331b.f28800a);
                        bA.k0(10);
                    } else {
                        bA.P("CLEAN");
                        bA.k0(32);
                        bA.P(c0331b.f28800a);
                        for (long j10 : c0331b.f28801b) {
                            bA.k0(32);
                            bA.Z(j10);
                        }
                        bA.k0(10);
                    }
                }
                unit = Unit.f62964a;
                try {
                    bA.close();
                } catch (Throwable th3) {
                    th2 = th3;
                }
            } catch (Throwable th4) {
                try {
                    bA.close();
                } catch (Throwable th5) {
                    L0.a.g(th4, th5);
                }
                unit = null;
                th2 = th4;
            }
            if (th2 != null) {
                throw th2;
            }
            l.d(unit);
            if (this.f28783M.c(this.f28786c)) {
                this.f28783M.j(this.f28786c, this.f28788e);
                this.f28783M.j(this.f28787d, this.f28786c);
                this.f28783M.b(this.f28788e);
            } else {
                this.f28783M.j(this.f28787d, this.f28786c);
            }
            this.f28793k = j();
            this.f28792j = 0;
            this.l = false;
            this.f28782L = false;
        } catch (Throwable th6) {
            throw th6;
        }
    }
}
