package Nj;

import Gj.C1149a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class S {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final p129fi.a a(p150gi.c cVar) {
        Q q2;
        if (cVar instanceof Q) {
            q2 = (Q) cVar;
            int i10 = q2.f13580b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                q2.f13580b = i10 - Integer.MIN_VALUE;
            } else {
                q2 = new Q(cVar);
            }
        } else {
            q2 = new Q(cVar);
        }
        Object obj = q2.f13579a;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = q2.f13580b;
        if (i11 == 0) {
            p020ai.r.b(obj);
            q2.f13580b = 1;
            C1709l c1709l = new C1709l(1, com.apple.android.music.library3.W.c(q2));
            c1709l.s();
            if (c1709l.r() == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
        }
        throw new p020ai.h();
    }

    public static final Object b(long j10, Continuation<? super Unit> continuation) throws Throwable {
        if (j10 <= 0) {
            return Unit.f62964a;
        }
        C1709l c1709l = new C1709l(1, com.apple.android.music.library3.W.c(continuation));
        c1709l.s();
        if (j10 < Long.MAX_VALUE) {
            d(c1709l.f13641e).n(j10, c1709l);
        }
        Object objR = c1709l.r();
        return objR == p129fi.a.COROUTINE_SUSPENDED ? objR : Unit.f62964a;
    }

    public static final Object c(long j10, p150gi.i iVar) throws Throwable {
        Object objB = b(e(j10), iVar);
        return objB == p129fi.a.COROUTINE_SUSPENDED ? objB : Unit.f62964a;
    }

    public static final P d(p108ei.e eVar) {
        ei.e.a aVar = eVar.get(ei.d.a.f57340a);
        P p8 = aVar instanceof P ? (P) aVar : null;
        return p8 == null ? M.f13573a : p8;
    }

    public static final long e(long j10) {
        int i10 = Hj.a.f6551d;
        boolean z10 = j10 > 0;
        if (z10) {
            return Hj.a.n(Hj.a.s(j10, C1149a.v(999999L, Hj.c.NANOSECONDS)));
        }
        if (z10) {
            throw new p020ai.n();
        }
        return 0L;
    }
}
