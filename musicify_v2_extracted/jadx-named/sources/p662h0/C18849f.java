package p662h0;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p294O0.InterfaceC4280i;
import p419U0.C6543c;
import p786o1.AbstractC20986Y;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: h0.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m26487d2 = {"Lh0/f;", "Lo1/Y;", "Lh0/g;", "foundation"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
final class C18849f extends AbstractC20986Y<C18850g> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC21237p<C6543c, Continuation<? super Unit>, Object> f60539a;

    /* JADX WARN: Multi-variable type inference failed */
    public C18849f(InterfaceC21237p<? super C6543c, ? super Continuation<? super Unit>, ? extends Object> interfaceC21237p) {
        this.f60539a = interfaceC21237p;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: a */
    public final InterfaceC4280i.c mo3013a() {
        return new C18850g(this.f60539a);
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: c */
    public final void mo3014c(InterfaceC4280i.c cVar) {
        ((C18850g) cVar).f60540Q = this.f60539a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C18849f) {
            return this.f60539a == ((C18849f) obj).f60539a;
        }
        return false;
    }

    public final int hashCode() {
        InterfaceC21237p<C6543c, Continuation<? super Unit>, Object> interfaceC21237p = this.f60539a;
        if (interfaceC21237p != null) {
            return interfaceC21237p.hashCode();
        }
        return 0;
    }
}
