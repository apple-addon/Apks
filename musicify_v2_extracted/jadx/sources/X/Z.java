package X;

import Nj.C1699g;
import O.InterfaceC1749f0;
import O.i1;
import O.v1;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Z implements InterfaceC1749f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v1 f25273a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C2677d f25274b;

    public Z(v1 v1Var, C2677d c2677d) {
        this.f25273a = v1Var;
        this.f25274b = c2677d;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // O.InterfaceC1749f0
    public final Object a(i1.a aVar, float f10, Continuation continuation) {
        Y y10;
        if (continuation instanceof Y) {
            y10 = (Y) continuation;
            int i10 = y10.f25272c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                y10.f25272c = i10 - Integer.MIN_VALUE;
            } else {
                y10 = new Y(this, (p150gi.c) continuation);
            }
        } else {
            y10 = new Y(this, (p150gi.c) continuation);
        }
        Object objB = y10.f25270a;
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = y10.f25272c;
        if (i11 == 0) {
            p020ai.r.b(objB);
            Ba.W w = new Ba.W(this, aVar);
            y10.f25272c = 1;
            objB = this.f25273a.b(aVar, f10, w, y10);
            if (objB == aVar2) {
                return aVar2;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(objB);
        }
        float fFloatValue = ((Number) objB).floatValue();
        C2677d c2677d = this.f25274b;
        if (c2677d.m() != 0.0f && Math.abs(c2677d.m()) < 0.001d) {
            int iL = c2677d.l();
            if (c2677d.f25242k.b()) {
                C1699g.c(((J) c2677d.f25246p.getValue()).f25196s, null, null, new T(c2677d, null), 3);
            }
            c2677d.v(0.0f, iL, false);
        } else {
            new Float(c2677d.m());
        }
        return new Float(fFloatValue);
    }
}
