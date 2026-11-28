package p466x0;

import Nj.H;
import O.D0;
import O0.i;
import O1.l;
import kotlin.Pair;
import kotlin.Unit;
import p020ai.r;
import p150gi.c;
import p308oi.a;
import p308oi.p;

/* JADX INFO: renamed from: x0.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6745n {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(a aVar, p pVar, c cVar) {
        C6743l c6743l;
        if (cVar instanceof C6743l) {
            c6743l = (C6743l) cVar;
            int i10 = c6743l.f82630b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c6743l.f82630b = i10 - Integer.MIN_VALUE;
            } else {
                c6743l = new C6743l(cVar);
            }
        } else {
            c6743l = new C6743l(cVar);
        }
        Object obj = c6743l.f82629a;
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = c6743l.f82630b;
        try {
            if (i11 == 0) {
                r.b(obj);
                C6744m c6744m = new C6744m(aVar, pVar, null);
                c6743l.f82630b = 1;
                if (H.e(c6744m, c6743l) == aVar2) {
                    return aVar2;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
        } catch (C6736h unused) {
        }
        return Unit.f62964a;
    }

    public static final <T> i b(i iVar, C6752v<T> c6752v, D0 d10, p<? super l, ? super O1.a, ? extends Pair<? extends V<T>, ? extends T>> pVar) {
        return iVar.d1(new W(c6752v, pVar, d10));
    }
}
