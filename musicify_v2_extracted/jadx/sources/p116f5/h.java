package p116f5;

import F.C1095c;
import Zj.g;
import Zj.i;
import Zj.j;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p020ai.r;
import p042bi.v;
import p064ci.b;
import p150gi.c;
import p308oi.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f57946a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a<p295o5.a> f57947b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ReentrantLock f57948c = new ReentrantLock();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f57949d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f57950e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final e[] f57951f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final i f57952g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C1095c<e> f57953h;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2, types: [E[], java.lang.Object[]] */
    public h(int i10, a<? extends p295o5.a> aVar) {
        this.f57946a = i10;
        this.f57947b = aVar;
        this.f57951f = new e[i10];
        int i11 = j.f28621a;
        this.f57952g = new i(i10, 0);
        C1095c<e> c1095c = new C1095c<>();
        if (i10 < 1) {
            E.a.l("capacity must be >= 1");
            throw null;
        }
        if (i10 > 1073741824) {
            E.a.l("capacity must be <= 2^30");
            throw null;
        }
        i10 = Integer.bitCount(i10) != 1 ? Integer.highestOneBit(i10 - 1) << 1 : i10;
        c1095c.f3594d = i10 - 1;
        c1095c.f3591a = new Object[i10];
        this.f57953h = c1095c;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(c cVar) {
        g gVar;
        if (cVar instanceof g) {
            gVar = (g) cVar;
            int i10 = gVar.f57945d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                gVar.f57945d = i10 - Integer.MIN_VALUE;
            } else {
                gVar = new g(this, cVar);
            }
        } else {
            gVar = new g(this, cVar);
        }
        Object obj = gVar.f57943b;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = gVar.f57945d;
        if (i11 == 0) {
            r.b(obj);
            gVar.f57942a = this;
            gVar.f57945d = 1;
            if (this.f57952g.c(gVar) == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = gVar.f57942a;
            r.b(obj);
        }
        try {
            ReentrantLock reentrantLock = this.f57948c;
            C1095c<e> c1095c = this.f57953h;
            reentrantLock.lock();
            try {
                if (this.f57950e) {
                    H1.a.o(21, "Connection pool is closed");
                    throw null;
                }
                if (c1095c.f3592b == c1095c.f3593c && this.f57949d < this.f57946a) {
                    e eVar = new e(this.f57947b.invoke());
                    int i12 = this.f57949d;
                    this.f57949d = i12 + 1;
                    this.f57951f[i12] = eVar;
                    c1095c.a(eVar);
                }
                int i13 = c1095c.f3592b;
                if (i13 == c1095c.f3593c) {
                    throw new ArrayIndexOutOfBoundsException();
                }
                e[] eVarArr = c1095c.f3591a;
                e eVar2 = eVarArr[i13];
                eVarArr[i13] = null;
                c1095c.f3592b = (i13 + 1) & c1095c.f3594d;
                e eVar3 = eVar2;
                reentrantLock.unlock();
                return eVar3;
            } catch (Throwable th2) {
                reentrantLock.unlock();
                throw th2;
            }
        } catch (Throwable th3) {
            this.f57952g.release();
            throw th3;
        }
    }

    public final void b() {
        ReentrantLock reentrantLock = this.f57948c;
        reentrantLock.lock();
        try {
            this.f57950e = true;
            for (e eVar : this.f57951f) {
                if (eVar != null) {
                    eVar.close();
                }
            }
            Unit unit = Unit.f62964a;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void c(StringBuilder sb2) {
        C1095c<e> c1095c = this.f57953h;
        ReentrantLock reentrantLock = this.f57948c;
        reentrantLock.lock();
        try {
            b bVarI = Bd.c.i();
            int i10 = (c1095c.f3593c - c1095c.f3592b) & c1095c.f3594d;
            for (int i11 = 0; i11 < i10; i11++) {
                if (i11 >= 0) {
                    int i12 = c1095c.f3593c;
                    int i13 = c1095c.f3592b;
                    int i14 = c1095c.f3594d;
                    if (i11 < ((i12 - i13) & i14)) {
                        e eVar = c1095c.f3591a[(i13 + i11) & i14];
                        l.d(eVar);
                        bVarI.add(eVar);
                    }
                }
                throw new ArrayIndexOutOfBoundsException();
            }
            b bVarD = Bd.c.d(bVarI);
            sb2.append('\t' + toString() + " (");
            sb2.append("capacity=" + this.f57946a + ", ");
            StringBuilder sb3 = new StringBuilder();
            sb3.append("permits=");
            i iVar = this.f57952g;
            iVar.getClass();
            sb3.append(Math.max(g.f28616g.get(iVar), 0));
            sb3.append(", ");
            sb2.append(sb3.toString());
            sb2.append("queue=(size=" + bVarD.d() + ")[" + v.j0(bVarD, null, null, null, null, 63) + "], ");
            sb2.append(")");
            sb2.append('\n');
            e[] eVarArr = this.f57951f;
            int length = eVarArr.length;
            int i15 = 0;
            for (int i16 = 0; i16 < length; i16++) {
                e eVar2 = eVarArr[i16];
                i15++;
                StringBuilder sb4 = new StringBuilder();
                sb4.append("\t\t[");
                sb4.append(i15);
                sb4.append("] - ");
                sb4.append(eVar2 != null ? eVar2.f57928a.toString() : null);
                sb2.append(sb4.toString());
                sb2.append('\n');
                if (eVar2 != null) {
                    eVar2.c(sb2);
                }
            }
            Unit unit = Unit.f62964a;
            reentrantLock.unlock();
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public final void d(e eVar) {
        ReentrantLock reentrantLock = this.f57948c;
        reentrantLock.lock();
        try {
            this.f57953h.a(eVar);
            Unit unit = Unit.f62964a;
            reentrantLock.unlock();
            this.f57952g.release();
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }
}
