package p153h0;

import C4.f;
import I.Q;
import Nj.J0;
import U0.d;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p090e0.c;
import p150gi.i;
import p172i0.h;
import p252m1.A;
import p291o1.AbstractC5575m;
import p291o1.InterfaceC5565h;
import p308oi.l;
import p506z0.M;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class o extends AbstractC5575m implements InterfaceC5565h, h {

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public q f58998Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public i f58999T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public i f59000U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public l<? super A, d> f59001V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public J0 f59002W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final M f59003X = f.f(new Q(this, 9));

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public d f59004Y = d.f21744e;

    /* JADX WARN: Multi-variable type inference failed */
    public o(q qVar, l<? super Continuation<? super Unit>, ? extends Object> lVar, l<? super Continuation<? super Unit>, ? extends Object> lVar2, l<? super A, d> lVar3) {
        this.f58998Q = qVar;
        this.f58999T = (i) lVar;
        this.f59000U = (i) lVar2;
        this.f59001V = lVar3;
    }

    @Override // p172i0.h
    public final d I(A a10) {
        if (!this.f14366H) {
            return this.f59004Y;
        }
        d dVarInvoke = this.f59001V.invoke(a10);
        if (dVarInvoke == null) {
            return this.f59004Y;
        }
        this.f59004Y = dVarInvoke;
        return dVarInvoke;
    }

    @Override // p172i0.h
    public final long N(A a10) {
        return I(a10).f();
    }

    @Override // p172i0.h
    public final c Y() {
        return (c) this.f59003X.getValue();
    }

    @Override // O0.i.c
    public final void j2() {
        q qVar = this.f58998Q;
        qVar.f59006b = p.Attached;
        qVar.f59005a = this;
    }

    @Override // O0.i.c
    public final void k2() {
        q qVar = this.f58998Q;
        qVar.f59006b = p.Detached;
        qVar.f59005a = null;
    }
}
