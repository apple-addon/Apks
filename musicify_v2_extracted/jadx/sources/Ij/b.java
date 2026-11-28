package Ij;

import Ei.g0;
import Gj.d;
import H.C1166h0;
import J3.C1334e;
import Nj.A;
import Nj.C1699g;
import Nj.C1709l;
import Nj.U0;
import Pj.n;
import Pj.v;
import Pj.w;
import Re.Q;
import Uj.C;
import Uj.C2508g;
import com.google.android.gms.internal.measurement.I4;
import com.google.android.gms.internal.measurement.L4;
import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.r;
import p042bi.p;
import p108ei.e;
import p108ei.f;
import p426uj.C6330w;
import p426uj.E;
import p426uj.W;
import p426uj.d0;
import p426uj.f0;
import p426uj.p0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class b implements Q {
    public static final long b(float f10, boolean z10, boolean z11) {
        return (((z10 ? 1L : 0L) | (z11 ? 2L : 0L)) & 4294967295L) | (((long) Float.floatToRawIntBits(f10)) << 32);
    }

    public static final void c(v vVar, Throwable th2) {
        CancellationException cancellationExceptionC = th2 instanceof CancellationException ? (CancellationException) th2 : null;
        if (cancellationExceptionC == null) {
            cancellationExceptionC = L0.a.c("Channel was consumed, consumer had failed", th2);
        }
        vVar.a(cancellationExceptionC);
    }

    public static final void d(int i10, String str) {
        if (str.charAt(i10) == '-') {
            return;
        }
        StringBuilder sbC = C1334e.c(i10, "Expected '-' (hyphen) at index ", ", but was '");
        sbC.append(str.charAt(i10));
        sbC.append('\'');
        throw new IllegalArgumentException(sbC.toString().toString());
    }

    public static final d0 e(d0 d0Var, g0 g0Var) {
        if (g0Var == null || d0Var.c() == p0.INVARIANT) {
            return d0Var;
        }
        if (g0Var.B() != d0Var.c()) {
            p170hj.c cVar = new p170hj.c(d0Var);
            W.f77019b.getClass();
            return new f0(new p170hj.a(d0Var, cVar, false, W.f77020c));
        }
        if (!d0Var.b()) {
            return new f0(d0Var.getType());
        }
        tj.c.a NO_LOCKS = p408tj.c.f76299e;
        l.f(NO_LOCKS, "NO_LOCKS");
        return new f0(new E(NO_LOCKS, new C1166h0(d0Var, 2)));
    }

    public static final void f(long j10, byte[] bArr, int i10, int i11, int i12) {
        int i13 = 7 - i11;
        int i14 = 8 - i12;
        if (i14 > i13) {
            return;
        }
        while (true) {
            int i15 = d.f5529a[(int) ((j10 >> (i13 << 3)) & 255)];
            int i16 = i10 + 1;
            bArr[i10] = (byte) (i15 >> 8);
            i10 += 2;
            bArr[i16] = (byte) i15;
            if (i13 == i14) {
                return;
            } else {
                i13--;
            }
        }
    }

    public static final void g(C1709l c1709l, Continuation continuation, boolean z10) {
        Object obj = C1709l.f13638g.get(c1709l);
        Throwable thE = c1709l.e(obj);
        Object objA = thE != null ? r.a(thE) : c1709l.h(obj);
        if (!z10) {
            continuation.resumeWith(objA);
            return;
        }
        l.e(continuation, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTaskKt.resume>");
        C2508g c2508g = (C2508g) continuation;
        p150gi.c cVar = c2508g.f22928e;
        e context = cVar.getContext();
        Object objC = C.c(context, c2508g.f22930g);
        U0<?> u0C = objC != C.f22905a ? A.c(cVar, context, objC) : null;
        try {
            cVar.resumeWith(objA);
            Unit unit = Unit.f62964a;
        } finally {
            if (u0C == null || u0C.D0()) {
                C.a(context, objC);
            }
        }
    }

    public static final void h(CharSequence charSequence, char[] cArr, int i10, int i11, int i12) {
        if (charSequence instanceof p213k0.b) {
            h(((p213k0.b) charSequence).f61738c, cArr, i10, i11, i12);
            return;
        }
        while (i11 < i12) {
            cArr[i10] = charSequence.charAt(i11);
            i11++;
            i10++;
        }
    }

    public static final void i(w wVar, Object obj) {
        Object objE = wVar.e(obj);
        if (objE instanceof Pj.l.b) {
            Object obj2 = ((Pj.l) C1699g.d(f.f57341a, new n(wVar, obj, null))).f15546a;
        } else {
            Unit unit = Unit.f62964a;
        }
    }

    public static p426uj.g0 j(p426uj.g0 g0Var) {
        if (!(g0Var instanceof C6330w)) {
            return new p170hj.d(g0Var);
        }
        C6330w c6330w = (C6330w) g0Var;
        d0[] d0VarArr = c6330w.f77082c;
        g0[] g0VarArr = c6330w.f77081b;
        ArrayList<Pair> arrayListS0 = p042bi.n.s0(d0VarArr, g0VarArr);
        ArrayList arrayList = new ArrayList(p.A(arrayListS0, 10));
        for (Pair pair : arrayListS0) {
            arrayList.add(e((d0) pair.getFirst(), (g0) pair.getSecond()));
        }
        return new C6330w(g0VarArr, (d0[]) arrayList.toArray(new d0[0]), true);
    }

    @Override // Re.Q
    public Object a() {
        return Long.valueOf(((L4) I4.f53457b.get()).G());
    }
}
