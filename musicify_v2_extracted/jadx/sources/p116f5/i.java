package p116f5;

import N5.b0;
import androidx.room.F;
import androidx.room.G;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p020ai.n;
import p020ai.r;
import p042bi.C3148l;
import p042bi.s;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i implements G, n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f57954a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f57955b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C3148l<c> f57956c = new C3148l<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicBoolean f57957d = new AtomicBoolean(false);

    /* JADX INFO: compiled from: MusicApp */
    public final class a implements p295o5.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p295o5.c f57958a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f57959b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ i f57960c;

        public a(i iVar, p295o5.c delegate) {
            l.g(delegate, "delegate");
            this.f57960c = iVar;
            this.f57958a = delegate;
            this.f57959b = p095e5.d.a();
        }

        @Override // p295o5.c
        public final void A(int i10, byte[] bArr) {
            if (this.f57960c.f57957d.get()) {
                H1.a.o(21, "Statement is recycled");
                throw null;
            }
            if (this.f57959b == p095e5.d.a()) {
                this.f57958a.A(i10, bArr);
            } else {
                H1.a.o(21, "Attempted to use statement on a different thread");
                throw null;
            }
        }

        @Override // p295o5.c
        public final void B(int i10) {
            if (this.f57960c.f57957d.get()) {
                H1.a.o(21, "Statement is recycled");
                throw null;
            }
            if (this.f57959b == p095e5.d.a()) {
                this.f57958a.B(i10);
            } else {
                H1.a.o(21, "Attempted to use statement on a different thread");
                throw null;
            }
        }

        @Override // p295o5.c
        public final boolean H0() {
            if (this.f57960c.f57957d.get()) {
                H1.a.o(21, "Statement is recycled");
                throw null;
            }
            if (this.f57959b == p095e5.d.a()) {
                return this.f57958a.H0();
            }
            H1.a.o(21, "Attempted to use statement on a different thread");
            throw null;
        }

        @Override // p295o5.c
        public final void J(int i10, String value) {
            l.g(value, "value");
            if (this.f57960c.f57957d.get()) {
                H1.a.o(21, "Statement is recycled");
                throw null;
            }
            if (this.f57959b == p095e5.d.a()) {
                this.f57958a.J(i10, value);
            } else {
                H1.a.o(21, "Attempted to use statement on a different thread");
                throw null;
            }
        }

        @Override // p295o5.c
        public final boolean N(int i10) {
            if (this.f57960c.f57957d.get()) {
                H1.a.o(21, "Statement is recycled");
                throw null;
            }
            if (this.f57959b == p095e5.d.a()) {
                return this.f57958a.N(i10);
            }
            H1.a.o(21, "Attempted to use statement on a different thread");
            throw null;
        }

        @Override // p295o5.c
        public final int R() {
            if (this.f57960c.f57957d.get()) {
                H1.a.o(21, "Statement is recycled");
                throw null;
            }
            if (this.f57959b == p095e5.d.a()) {
                return this.f57958a.R();
            }
            H1.a.o(21, "Attempted to use statement on a different thread");
            throw null;
        }

        @Override // java.lang.AutoCloseable
        public final void close() throws Exception {
            if (this.f57960c.f57957d.get()) {
                H1.a.o(21, "Statement is recycled");
                throw null;
            }
            if (this.f57959b == p095e5.d.a()) {
                this.f57958a.close();
            } else {
                H1.a.o(21, "Attempted to use statement on a different thread");
                throw null;
            }
        }

        @Override // p295o5.c
        public final void f(int i10, double d10) {
            if (this.f57960c.f57957d.get()) {
                H1.a.o(21, "Statement is recycled");
                throw null;
            }
            if (this.f57959b == p095e5.d.a()) {
                this.f57958a.f(i10, d10);
            } else {
                H1.a.o(21, "Attempted to use statement on a different thread");
                throw null;
            }
        }

        @Override // p295o5.c
        public final byte[] i0(int i10) {
            if (this.f57960c.f57957d.get()) {
                H1.a.o(21, "Statement is recycled");
                throw null;
            }
            if (this.f57959b == p095e5.d.a()) {
                return this.f57958a.i0(i10);
            }
            H1.a.o(21, "Attempted to use statement on a different thread");
            throw null;
        }

        @Override // p295o5.c
        public final long n0(int i10) {
            if (this.f57960c.f57957d.get()) {
                H1.a.o(21, "Statement is recycled");
                throw null;
            }
            if (this.f57959b == p095e5.d.a()) {
                return this.f57958a.n0(i10);
            }
            H1.a.o(21, "Attempted to use statement on a different thread");
            throw null;
        }

        @Override // p295o5.c
        public final void reset() {
            if (this.f57960c.f57957d.get()) {
                H1.a.o(21, "Statement is recycled");
                throw null;
            }
            if (this.f57959b == p095e5.d.a()) {
                this.f57958a.reset();
            } else {
                H1.a.o(21, "Attempted to use statement on a different thread");
                throw null;
            }
        }

        @Override // p295o5.c
        public final String s0(int i10) {
            if (this.f57960c.f57957d.get()) {
                H1.a.o(21, "Statement is recycled");
                throw null;
            }
            if (this.f57959b == p095e5.d.a()) {
                return this.f57958a.s0(i10);
            }
            H1.a.o(21, "Attempted to use statement on a different thread");
            throw null;
        }

        @Override // p295o5.c
        public final void y(int i10, long j10) {
            if (this.f57960c.f57957d.get()) {
                H1.a.o(21, "Statement is recycled");
                throw null;
            }
            if (this.f57959b == p095e5.d.a()) {
                this.f57958a.y(i10, j10);
            } else {
                H1.a.o(21, "Attempted to use statement on a different thread");
                throw null;
            }
        }

        @Override // p295o5.c
        public final String y0(int i10) {
            if (this.f57960c.f57957d.get()) {
                H1.a.o(21, "Statement is recycled");
                throw null;
            }
            if (this.f57959b == p095e5.d.a()) {
                return this.f57958a.y0(i10);
            }
            H1.a.o(21, "Attempted to use statement on a different thread");
            throw null;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class b<T> implements F<T>, n {
        public b() {
        }

        @Override // androidx.room.InterfaceC2984s
        public final Object c(String str, p308oi.l lVar, p150gi.c cVar) {
            return i.this.c(str, lVar, cVar);
        }

        @Override // p116f5.n
        public final p295o5.a d() {
            return i.this.f57954a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f57962a;

        public c(int i10) {
            this.f57962a = i10;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f57963a;

        static {
            int[] iArr = new int[G.a.values().length];
            try {
                iArr[G.a.DEFERRED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[G.a.IMMEDIATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[G.a.EXCLUSIVE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f57963a = iArr;
        }
    }

    public i(e eVar, boolean z10) {
        this.f57954a = eVar;
        this.f57955b = z10;
    }

    @Override // androidx.room.G
    public final Object a(G.a aVar, p pVar, p150gi.i iVar) {
        if (this.f57957d.get()) {
            H1.a.o(21, "Connection is recycled");
            throw null;
        }
        p116f5.a aVar2 = (p116f5.a) iVar.getContext().get(p116f5.a.f57901b);
        if (aVar2 != null && aVar2.f57902a == this) {
            return g(aVar, pVar, iVar);
        }
        H1.a.o(21, "Attempted to use connection on a different coroutine");
        throw null;
    }

    @Override // androidx.room.G
    public final Object b(p150gi.i iVar) {
        if (this.f57957d.get()) {
            H1.a.o(21, "Connection is recycled");
            throw null;
        }
        p116f5.a aVar = (p116f5.a) iVar.getContext().get(p116f5.a.f57901b);
        if (aVar != null && aVar.f57902a == this) {
            return Boolean.valueOf(!this.f57956c.isEmpty());
        }
        H1.a.o(21, "Attempted to use connection on a different coroutine");
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.room.InterfaceC2984s
    public final Object c(String str, p308oi.l lVar, p150gi.c cVar) {
        m mVar;
        e eVar;
        if (cVar instanceof m) {
            mVar = (m) cVar;
            int i10 = mVar.f57988g;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                mVar.f57988g = i10 - Integer.MIN_VALUE;
            } else {
                mVar = new m(this, cVar);
            }
        } else {
            mVar = new m(this, cVar);
        }
        Object obj = mVar.f57986e;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = mVar.f57988g;
        if (i11 == 0) {
            r.b(obj);
            if (this.f57957d.get()) {
                H1.a.o(21, "Connection is recycled");
                throw null;
            }
            p116f5.a aVar2 = (p116f5.a) mVar.getContext().get(p116f5.a.f57901b);
            if (aVar2 == null || aVar2.f57902a != this) {
                H1.a.o(21, "Attempted to use connection on a different coroutine");
                throw null;
            }
            mVar.f57982a = this;
            mVar.f57983b = str;
            mVar.f57984c = lVar;
            eVar = this.f57954a;
            mVar.f57985d = eVar;
            mVar.f57988g = 1;
            if (eVar.f57929b.a(mVar) == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            e eVar2 = mVar.f57985d;
            lVar = mVar.f57984c;
            str = mVar.f57983b;
            i iVar = mVar.f57982a;
            r.b(obj);
            eVar = eVar2;
            this = iVar;
        }
        try {
            a aVar3 = new a(this, this.f57954a.J0(str));
            try {
                Object objInvoke = lVar.invoke(aVar3);
                aVar3.close();
                eVar.b(null);
                return objInvoke;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    b0.b(aVar3, th2);
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            eVar.b(null);
            throw th4;
        }
    }

    @Override // p116f5.n
    public final p295o5.a d() {
        return this.f57954a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object e(G.a aVar, p150gi.c cVar) {
        j jVar;
        e eVar;
        if (cVar instanceof j) {
            jVar = (j) cVar;
            int i10 = jVar.f57969f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                jVar.f57969f = i10 - Integer.MIN_VALUE;
            } else {
                jVar = new j(this, cVar);
            }
        } else {
            jVar = new j(this, cVar);
        }
        Object obj = jVar.f57967d;
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = jVar.f57969f;
        if (i11 == 0) {
            r.b(obj);
            jVar.f57964a = this;
            jVar.f57965b = aVar;
            eVar = this.f57954a;
            jVar.f57966c = eVar;
            jVar.f57969f = 1;
            if (eVar.f57929b.a(jVar) == aVar2) {
                return aVar2;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            e eVar2 = jVar.f57966c;
            aVar = jVar.f57965b;
            i iVar = jVar.f57964a;
            r.b(obj);
            eVar = eVar2;
            this = iVar;
        }
        try {
            C3148l<c> c3148l = this.f57956c;
            int i12 = c3148l.f36250c;
            boolean zIsEmpty = c3148l.isEmpty();
            e eVar3 = this.f57954a;
            if (zIsEmpty) {
                int i13 = d.f57963a[aVar.ordinal()];
                if (i13 == 1) {
                    H1.a.j("BEGIN DEFERRED TRANSACTION", eVar3);
                } else if (i13 == 2) {
                    H1.a.j("BEGIN IMMEDIATE TRANSACTION", eVar3);
                } else {
                    if (i13 != 3) {
                        throw new n();
                    }
                    H1.a.j("BEGIN EXCLUSIVE TRANSACTION", eVar3);
                }
            } else {
                H1.a.j("SAVEPOINT '" + i12 + '\'', eVar3);
            }
            c3148l.addLast(new c(i12));
            Unit unit = Unit.f62964a;
            eVar.b(null);
            return unit;
        } catch (Throwable th2) {
            eVar.b(null);
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object f(boolean z10, p150gi.c cVar) {
        k kVar;
        e eVar;
        if (cVar instanceof k) {
            kVar = (k) cVar;
            int i10 = kVar.f57975f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                kVar.f57975f = i10 - Integer.MIN_VALUE;
            } else {
                kVar = new k(this, cVar);
            }
        } else {
            kVar = new k(this, cVar);
        }
        Object obj = kVar.f57973d;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = kVar.f57975f;
        if (i11 == 0) {
            r.b(obj);
            kVar.f57970a = this;
            eVar = this.f57954a;
            kVar.f57971b = eVar;
            kVar.f57972c = z10;
            kVar.f57975f = 1;
            if (eVar.f57929b.a(kVar) == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z10 = kVar.f57972c;
            e eVar2 = kVar.f57971b;
            i iVar = kVar.f57970a;
            r.b(obj);
            eVar = eVar2;
            this = iVar;
        }
        try {
            C3148l<c> c3148l = this.f57956c;
            if (c3148l.isEmpty()) {
                throw new IllegalStateException("Not in a transaction");
            }
            c cVar2 = (c) s.M(c3148l);
            e eVar3 = this.f57954a;
            if (z10) {
                cVar2.getClass();
                if (c3148l.isEmpty()) {
                    H1.a.j("END TRANSACTION", eVar3);
                } else {
                    H1.a.j("RELEASE SAVEPOINT '" + cVar2.f57962a + '\'', eVar3);
                }
            } else if (c3148l.isEmpty()) {
                H1.a.j("ROLLBACK TRANSACTION", eVar3);
            } else {
                H1.a.j("ROLLBACK TRANSACTION TO SAVEPOINT '" + cVar2.f57962a + '\'', eVar3);
            }
            Unit unit = Unit.f62964a;
            eVar.b(null);
            return unit;
        } catch (Throwable th2) {
            eVar.b(null);
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:43:0x009a  */
    /* JADX WARN: Code duplicated, block: B:47:0x00a6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:52:0x00af  */
    /* JADX WARN: Code duplicated, block: B:55:0x00bc A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:67:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:69:0x00da  */
    /* JADX WARN: Code duplicated, block: B:76:0x00bd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00cd, code lost:
    
        if (r12.f(false, r0) == r1) goto L62;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object g(androidx.room.G.a r12, p308oi.p r13, p150gi.c r14) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 219
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p116f5.i.g(androidx.room.G$a, oi.p, gi.c):java.lang.Object");
    }
}
