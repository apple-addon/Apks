package p506z0;

import N0.h;
import Nj.C1699g;
import Nj.C1727u0;
import Nj.D;
import Nj.G;
import Nj.H;
import Nj.J0;
import Uj.C2505d;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p108ei.e;
import p308oi.p;

/* JADX INFO: renamed from: z0.h0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6975h0 implements InterfaceC6961c1, D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f86033a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p<G, Continuation<? super Unit>, Object> f86034b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C2505d f86035c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public J0 f86036d;

    /* JADX WARN: Multi-variable type inference failed */
    public C6975h0(e eVar, p<? super G, ? super Continuation<? super Unit>, ? extends Object> pVar) {
        this.f86033a = eVar;
        this.f86034b = pVar;
        this.f86035c = H.a(eVar.plus(this));
    }

    @Override // p506z0.InterfaceC6961c1
    public final void d() {
        J0 j10 = this.f86036d;
        if (j10 != null) {
            C1727u0.f(j10, "Old job was still running!");
        }
        this.f86036d = C1699g.c(this.f86035c, null, null, this.f86034b, 3);
    }

    @Override // p506z0.InterfaceC6961c1
    public final void e() {
        J0 j10 = this.f86036d;
        if (j10 != null) {
            j10.Q(new C6981j0());
        }
        this.f86036d = null;
    }

    @Override // p506z0.InterfaceC6961c1
    public final void f() {
        J0 j10 = this.f86036d;
        if (j10 != null) {
            j10.Q(new C6981j0());
        }
        this.f86036d = null;
    }

    @Override // p108ei.e
    public final <R> R fold(R r10, p<? super R, ? super e.a, ? extends R> pVar) {
        return pVar.invoke(r10, this);
    }

    @Override // p108ei.e
    public final <E extends e.a> E get(e.b<E> bVar) {
        return (E) e.a.C0675a.a(this, bVar);
    }

    @Override // ei.e.a
    public final e.b<?> getKey() {
        return D.a.f13561a;
    }

    @Override // Nj.D
    public final void handleException(e eVar, Throwable th2) throws Throwable {
        h hVar = (h) eVar.get(h.f12650b);
        if (hVar != null) {
            hVar.e(this, th2);
        }
        D d10 = (D) this.f86033a.get(D.a.f13561a);
        if (d10 == null) {
            throw th2;
        }
        d10.handleException(eVar, th2);
    }

    @Override // p108ei.e
    public final e minusKey(e.b<?> bVar) {
        return e.a.C0675a.b(this, bVar);
    }

    @Override // p108ei.e
    public final e plus(e eVar) {
        return e.a.C0675a.c(this, eVar);
    }
}
