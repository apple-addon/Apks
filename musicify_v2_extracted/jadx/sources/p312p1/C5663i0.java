package p312p1;

import p020ai.h;
import p020ai.r;
import p129fi.a;
import p150gi.c;
import p291o1.q0;
import p308oi.p;

/* JADX INFO: renamed from: p1.i0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5663i0 {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final a a(q0 q0Var, p pVar, c cVar) {
        C5653d0 c5653d0;
        if (cVar instanceof C5653d0) {
            c5653d0 = (C5653d0) cVar;
            int i10 = c5653d0.f67900c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c5653d0.f67900c = i10 - Integer.MIN_VALUE;
            } else {
                c5653d0 = new C5653d0(this, cVar);
            }
        } else {
            c5653d0 = new C5653d0(this, cVar);
        }
        Object obj = c5653d0.f67898a;
        a aVar = a.COROUTINE_SUSPENDED;
        int i11 = c5653d0.f67900c;
        if (i11 == 0) {
            r.b(obj);
            C5661h0 c5661h0 = new C5661h0(pVar, this, null);
            c5653d0.f67900c = 1;
            if (R0.b(q0Var, null, c5661h0, c5653d0) == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
        }
        throw new h();
    }
}
