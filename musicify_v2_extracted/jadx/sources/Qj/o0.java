package Qj;

import Nj.C1690b0;
import Nj.C1709l;
import Nj.InterfaceC1688a0;
import Rj.AbstractC2044b;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class o0<T> extends AbstractC2044b<r0> implements i0<T>, InterfaceC1832g, Rj.r<T> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f16143e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f16144f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Pj.a f16145g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object[] f16146h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f16147j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f16148k;
    public int l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f16149x;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC1688a0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final o0<?> f16150a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f16151b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Object f16152c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final C1709l f16153d;

        public a(o0 o0Var, long j10, Object obj, C1709l c1709l) {
            this.f16150a = o0Var;
            this.f16151b = j10;
            this.f16152c = obj;
            this.f16153d = c1709l;
        }

        @Override // Nj.InterfaceC1688a0
        public final void dispose() {
            o0<?> o0Var = this.f16150a;
            synchronized (o0Var) {
                if (this.f16151b < o0Var.p()) {
                    return;
                }
                Object[] objArr = o0Var.f16146h;
                kotlin.jvm.internal.l.d(objArr);
                long j10 = this.f16151b;
                if (objArr[((int) j10) & (objArr.length - 1)] != this) {
                    return;
                }
                q0.c(objArr, j10, q0.f16186a);
                o0Var.k();
                Unit unit = Unit.f62964a;
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f16154a;

        static {
            int[] iArr = new int[Pj.a.values().length];
            try {
                iArr[Pj.a.SUSPEND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Pj.a.DROP_LATEST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Pj.a.DROP_OLDEST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f16154a = iArr;
        }
    }

    public o0(int i10, int i11, Pj.a aVar) {
        this.f16143e = i10;
        this.f16144f = i11;
        this.f16145g = aVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0079, code lost:
    
        if (((Qj.C0) r9).c(r0) == r1) goto L54;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static p129fi.a l(Qj.o0 r8, Qj.InterfaceC1833h r9, kotlin.coroutines.Continuation r10) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 210
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Qj.o0.l(Qj.o0, Qj.h, kotlin.coroutines.Continuation):fi.a");
    }

    @Override // Qj.i0
    public final boolean a(T t9) {
        int i10;
        boolean z10;
        Continuation<Unit>[] continuationArrO = Rj.c.f18466a;
        synchronized (this) {
            if (r(t9)) {
                continuationArrO = o(continuationArrO);
                z10 = true;
            } else {
                z10 = false;
            }
        }
        for (Continuation<Unit> continuation : continuationArrO) {
            if (continuation != null) {
                continuation.resumeWith(Unit.f62964a);
            }
        }
        return z10;
    }

    @Override // Rj.r
    public final InterfaceC1832g<T> c(p108ei.e eVar, int i10, Pj.a aVar) {
        return q0.d(this, eVar, i10, aVar);
    }

    @Override // Qj.InterfaceC1832g
    public final Object collect(InterfaceC1833h<? super T> interfaceC1833h, Continuation<?> continuation) {
        return l(this, interfaceC1833h, continuation);
    }

    @Override // Qj.n0
    public final List<T> d() {
        synchronized (this) {
            int iP = (int) ((p() + ((long) this.l)) - this.f16147j);
            if (iP == 0) {
                return p042bi.x.f36258a;
            }
            ArrayList arrayList = new ArrayList(iP);
            Object[] objArr = this.f16146h;
            kotlin.jvm.internal.l.d(objArr);
            for (int i10 = 0; i10 < iP; i10++) {
                arrayList.add(objArr[((int) (this.f16147j + ((long) i10))) & (objArr.length - 1)]);
            }
            return arrayList;
        }
    }

    @Override // Qj.i0, Qj.InterfaceC1833h
    public final Object emit(T t9, Continuation<? super Unit> continuation) throws Throwable {
        o0<T> o0Var;
        Throwable th2;
        Continuation<Unit>[] continuationArrO;
        a aVar;
        if (a(t9)) {
            return Unit.f62964a;
        }
        C1709l c1709l = new C1709l(1, com.apple.android.music.library3.W.c(continuation));
        c1709l.s();
        Continuation<Unit>[] continuationArrO2 = Rj.c.f18466a;
        synchronized (this) {
            try {
                if (r(t9)) {
                    try {
                        c1709l.resumeWith(Unit.f62964a);
                        continuationArrO = o(continuationArrO2);
                        aVar = null;
                        o0Var = this;
                    } catch (Throwable th3) {
                        th2 = th3;
                        o0Var = this;
                        throw th2;
                    }
                } else {
                    try {
                        o0Var = this;
                        try {
                            a aVar2 = new a(o0Var, p() + ((long) (this.l + this.f16149x)), t9, c1709l);
                            o0Var.n(aVar2);
                            o0Var.f16149x++;
                            if (o0Var.f16144f == 0) {
                                continuationArrO2 = o0Var.o(continuationArrO2);
                            }
                            continuationArrO = continuationArrO2;
                            aVar = aVar2;
                        } catch (Throwable th4) {
                            th = th4;
                            th2 = th;
                            throw th2;
                        }
                    } catch (Throwable th5) {
                        o0Var = this;
                        th2 = th5;
                        throw th2;
                    }
                }
                if (aVar != null) {
                    c1709l.v(new C1690b0(aVar));
                }
                for (Continuation<Unit> continuation2 : continuationArrO) {
                    if (continuation2 != null) {
                        continuation2.resumeWith(Unit.f62964a);
                    }
                }
                Object objR = c1709l.r();
                p129fi.a aVar3 = p129fi.a.COROUTINE_SUSPENDED;
                if (objR != aVar3) {
                    objR = Unit.f62964a;
                }
                return objR == aVar3 ? objR : Unit.f62964a;
            } catch (Throwable th6) {
                th = th6;
                o0Var = this;
            }
        }
    }

    @Override // Rj.AbstractC2044b
    public final Rj.d f() {
        return new r0();
    }

    @Override // Rj.AbstractC2044b
    public final Rj.d[] g() {
        return new r0[2];
    }

    @Override // Qj.i0
    public final void h() throws Throwable {
        o0<T> o0Var;
        synchronized (this) {
            try {
                o0Var = this;
                try {
                    o0Var.u(p() + ((long) this.l), this.f16148k, p() + ((long) this.l), p() + ((long) this.l) + ((long) this.f16149x));
                    Unit unit = Unit.f62964a;
                } catch (Throwable th2) {
                    th = th2;
                    Throwable th3 = th;
                    throw th3;
                }
            } catch (Throwable th4) {
                th = th4;
                o0Var = this;
            }
        }
    }

    public final Object j(r0 r0Var, p0 p0Var) throws Throwable {
        C1709l c1709l = new C1709l(1, com.apple.android.music.library3.W.c(p0Var));
        c1709l.s();
        synchronized (this) {
            if (s(r0Var) < 0) {
                r0Var.f16207b = c1709l;
            } else {
                c1709l.resumeWith(Unit.f62964a);
            }
            Unit unit = Unit.f62964a;
        }
        Object objR = c1709l.r();
        return objR == p129fi.a.COROUTINE_SUSPENDED ? objR : Unit.f62964a;
    }

    public final void k() {
        if (this.f16144f != 0 || this.f16149x > 1) {
            Object[] objArr = this.f16146h;
            kotlin.jvm.internal.l.d(objArr);
            while (this.f16149x > 0) {
                long jP = p();
                int i10 = this.l;
                int i11 = this.f16149x;
                if (objArr[((int) ((jP + ((long) (i10 + i11))) - 1)) & (objArr.length - 1)] != q0.f16186a) {
                    return;
                }
                this.f16149x = i11 - 1;
                q0.c(objArr, p() + ((long) (this.l + this.f16149x)), null);
            }
        }
    }

    public final void m() {
        Object[] objArr;
        Object[] objArr2 = this.f16146h;
        kotlin.jvm.internal.l.d(objArr2);
        q0.c(objArr2, p(), null);
        this.l--;
        long jP = p() + 1;
        if (this.f16147j < jP) {
            this.f16147j = jP;
        }
        if (this.f16148k < jP) {
            if (this.f18463b != 0 && (objArr = this.f18462a) != null) {
                for (Object obj : objArr) {
                    if (obj != null) {
                        r0 r0Var = (r0) obj;
                        long j10 = r0Var.f16206a;
                        if (j10 >= 0 && j10 < jP) {
                            r0Var.f16206a = jP;
                        }
                    }
                }
            }
            this.f16148k = jP;
        }
    }

    public final void n(Object obj) {
        int i10 = this.l + this.f16149x;
        Object[] objArrQ = this.f16146h;
        if (objArrQ == null) {
            objArrQ = q(null, 0, 2);
        } else if (i10 >= objArrQ.length) {
            objArrQ = q(objArrQ, i10, objArrQ.length * 2);
        }
        q0.c(objArrQ, p() + ((long) i10), obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [kotlin.coroutines.Continuation<kotlin.Unit>[]] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r6v3 */
    public final Continuation<Unit>[] o(Continuation<Unit>[] continuationArr) {
        Object[] objArr;
        r0 r0Var;
        C1709l c1709l;
        int length = continuationArr.length;
        if (this.f18463b != 0 && (objArr = this.f18462a) != null) {
            int length2 = objArr.length;
            int i10 = 0;
            continuationArr = continuationArr;
            while (i10 < length2) {
                Object obj = objArr[i10];
                if (obj != null && (c1709l = (r0Var = (r0) obj).f16207b) != null && s(r0Var) >= 0) {
                    int length3 = continuationArr.length;
                    continuationArr = continuationArr;
                    if (length >= length3) {
                        Object[] objArrCopyOf = Arrays.copyOf((Object[]) continuationArr, Math.max(2, continuationArr.length * 2));
                        kotlin.jvm.internal.l.f(objArrCopyOf, "copyOf(...)");
                        continuationArr = objArrCopyOf;
                    }
                    ((Continuation[]) continuationArr)[length] = c1709l;
                    r0Var.f16207b = null;
                    length++;
                }
                i10++;
                continuationArr = continuationArr;
            }
        }
        return (Continuation[]) continuationArr;
    }

    public final long p() {
        return Math.min(this.f16148k, this.f16147j);
    }

    public final Object[] q(Object[] objArr, int i10, int i11) {
        if (i11 <= 0) {
            throw new IllegalStateException("Buffer size overflow");
        }
        Object[] objArr2 = new Object[i11];
        this.f16146h = objArr2;
        if (objArr != null) {
            long jP = p();
            for (int i12 = 0; i12 < i10; i12++) {
                long j10 = ((long) i12) + jP;
                q0.c(objArr2, j10, objArr[((int) j10) & (objArr.length - 1)]);
            }
        }
        return objArr2;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0056  */
    /* JADX WARN: Code duplicated, block: B:31:0x0067  */
    public final boolean r(T t9) {
        int i10;
        long jP;
        long j10;
        int i11 = this.f18463b;
        int i12 = this.f16143e;
        if (i11 != 0) {
            int i13 = this.l;
            int i14 = this.f16144f;
            if (i13 < i14 || this.f16148k > this.f16147j) {
                n(t9);
                i10 = this.l + 1;
                this.l = i10;
                if (i10 > i14) {
                    m();
                }
                jP = p() + ((long) this.l);
                j10 = this.f16147j;
                if (((int) (jP - j10)) > i12) {
                    u(1 + j10, this.f16148k, p() + ((long) this.l), p() + ((long) this.l) + ((long) this.f16149x));
                }
            } else {
                int i15 = b.f16154a[this.f16145g.ordinal()];
                if (i15 == 1) {
                    return false;
                }
                if (i15 != 2) {
                    if (i15 != 3) {
                        throw new p020ai.n();
                    }
                    n(t9);
                    i10 = this.l + 1;
                    this.l = i10;
                    if (i10 > i14) {
                        m();
                    }
                    jP = p() + ((long) this.l);
                    j10 = this.f16147j;
                    if (((int) (jP - j10)) > i12) {
                        u(1 + j10, this.f16148k, p() + ((long) this.l), p() + ((long) this.l) + ((long) this.f16149x));
                    }
                }
            }
        } else if (i12 != 0) {
            n(t9);
            int i16 = this.l + 1;
            this.l = i16;
            if (i16 > i12) {
                m();
            }
            this.f16148k = p() + ((long) this.l);
            return true;
        }
        return true;
    }

    public final long s(r0 r0Var) {
        long j10 = r0Var.f16206a;
        if (j10 >= p() + ((long) this.l) && (this.f16144f > 0 || j10 > p() || this.f16149x == 0)) {
            return -1L;
        }
        return j10;
    }

    public final Object t(r0 r0Var) {
        Object obj;
        Continuation<Unit>[] continuationArrV = Rj.c.f18466a;
        synchronized (this) {
            try {
                long jS = s(r0Var);
                if (jS < 0) {
                    obj = q0.f16186a;
                } else {
                    long j10 = r0Var.f16206a;
                    Object[] objArr = this.f16146h;
                    kotlin.jvm.internal.l.d(objArr);
                    Object obj2 = objArr[((int) jS) & (objArr.length - 1)];
                    if (obj2 instanceof a) {
                        obj2 = ((a) obj2).f16152c;
                    }
                    r0Var.f16206a = jS + 1;
                    Object obj3 = obj2;
                    continuationArrV = v(j10);
                    obj = obj3;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        for (Continuation<Unit> continuation : continuationArrV) {
            if (continuation != null) {
                continuation.resumeWith(Unit.f62964a);
            }
        }
        return obj;
    }

    public final void u(long j10, long j11, long j12, long j13) {
        long jMin = Math.min(j11, j10);
        for (long jP = p(); jP < jMin; jP++) {
            Object[] objArr = this.f16146h;
            kotlin.jvm.internal.l.d(objArr);
            q0.c(objArr, jP, null);
        }
        this.f16147j = j10;
        this.f16148k = j11;
        this.l = (int) (j12 - jMin);
        this.f16149x = (int) (j13 - j12);
    }

    public final Continuation<Unit>[] v(long j10) {
        long j11;
        long j12;
        long j13;
        Continuation<Unit>[] continuationArr;
        Object[] objArr;
        long j14 = this.f16148k;
        Continuation<Unit>[] continuationArr2 = Rj.c.f18466a;
        if (j10 <= j14) {
            long jP = p();
            long j15 = ((long) this.l) + jP;
            int i10 = this.f16144f;
            if (i10 == 0 && this.f16149x > 0) {
                j15++;
            }
            int i11 = 0;
            if (this.f18463b != 0 && (objArr = this.f18462a) != null) {
                for (Object obj : objArr) {
                    if (obj != null) {
                        long j16 = ((r0) obj).f16206a;
                        if (j16 >= 0 && j16 < j15) {
                            j15 = j16;
                        }
                    }
                }
            }
            if (j15 > this.f16148k) {
                long jP2 = p() + ((long) this.l);
                int iMin = this.f18463b > 0 ? Math.min(this.f16149x, i10 - ((int) (jP2 - j15))) : this.f16149x;
                long j17 = ((long) this.f16149x) + jP2;
                Uj.y yVar = q0.f16186a;
                if (iMin > 0) {
                    Continuation<Unit>[] continuationArr3 = new Continuation[iMin];
                    j13 = 1;
                    Object[] objArr2 = this.f16146h;
                    kotlin.jvm.internal.l.d(objArr2);
                    long j18 = jP2;
                    while (true) {
                        if (jP2 >= j17) {
                            j11 = jP;
                            j12 = j15;
                            break;
                        }
                        j11 = jP;
                        Object obj2 = objArr2[((int) jP2) & (objArr2.length - 1)];
                        if (obj2 != yVar) {
                            kotlin.jvm.internal.l.e(obj2, "null cannot be cast to non-null type kotlinx.coroutines.flow.SharedFlowImpl.Emitter");
                            a aVar = (a) obj2;
                            int i12 = i11 + 1;
                            j12 = j15;
                            continuationArr3[i11] = aVar.f16153d;
                            q0.c(objArr2, jP2, yVar);
                            q0.c(objArr2, j18, aVar.f16152c);
                            j18++;
                            if (i12 >= iMin) {
                                break;
                            }
                            i11 = i12;
                        } else {
                            j12 = j15;
                        }
                        jP2++;
                        jP = j11;
                        j15 = j12;
                    }
                    jP2 = j18;
                    continuationArr = continuationArr3;
                } else {
                    j11 = jP;
                    j12 = j15;
                    j13 = 1;
                    continuationArr = continuationArr2;
                }
                int i13 = (int) (jP2 - j11);
                long j19 = this.f18463b == 0 ? jP2 : j12;
                long jMax = Math.max(this.f16147j, jP2 - ((long) Math.min(this.f16143e, i13)));
                if (i10 == 0 && jMax < j17) {
                    Object[] objArr3 = this.f16146h;
                    kotlin.jvm.internal.l.d(objArr3);
                    if (kotlin.jvm.internal.l.c(objArr3[((int) jMax) & (objArr3.length - 1)], yVar)) {
                        jP2 += j13;
                        jMax += j13;
                    }
                }
                u(jMax, j19, jP2, j17);
                k();
                return continuationArr.length == 0 ? continuationArr : o(continuationArr);
            }
        }
        return continuationArr2;
    }
}
