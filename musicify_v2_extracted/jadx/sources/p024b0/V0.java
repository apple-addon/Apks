package p024b0;

import F.H;
import Q.d;
import Q.e;
import Q.g;
import Q.h;
import Q.j;
import Q.m;
import Qj.InterfaceC1833h;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class V0<T> implements InterfaceC1833h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ H<j> f34417a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ W0 f34418b;

    public V0(H<j> h3, W0 w10) {
        this.f34417a = h3;
        this.f34418b = w10;
    }

    @Override // Qj.InterfaceC1833h
    public final Object emit(Object obj, Continuation continuation) {
        j jVar = (j) obj;
        boolean z10 = jVar instanceof g;
        H<j> h3 = this.f34417a;
        if (z10 || (jVar instanceof d) || (jVar instanceof m.b)) {
            h3.g(jVar);
        } else if (jVar instanceof h) {
            h3.k(((h) jVar).f15569a);
        } else if (jVar instanceof e) {
            h3.k(((e) jVar).f15563a);
        } else if (jVar instanceof m.c) {
            h3.k(((m.c) jVar).f15578a);
        } else if (jVar instanceof m.a) {
            h3.k(((m.a) jVar).f15576a);
        }
        Object[] objArr = h3.f3526a;
        int i10 = h3.f3527b;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            W0 w10 = this.f34418b;
            if (i11 >= i10) {
                w10.f34426b.f(i12);
                return Unit.f62964a;
            }
            j jVar2 = (j) objArr[i11];
            if (jVar2 instanceof g) {
                w10.getClass();
                i12 |= 2;
            } else if (jVar2 instanceof d) {
                w10.getClass();
                i12 |= 1;
            } else if (jVar2 instanceof m.b) {
                w10.getClass();
                i12 |= 4;
            }
            i11++;
        }
    }
}
