package p941x0;

import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.C19981l;
import p293O.EnumC4150D0;
import p294O0.InterfaceC4280i;
import p295O1.C4287a;
import p295O1.C4298l;
import p786o1.AbstractC20986Y;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: x0.W */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0002¨\u0006\u0004"}, m26487d2 = {"Lx0/W;", "T", "Lo1/Y;", "Lx0/X;", "material3"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
final class C24795W<T> extends AbstractC20986Y<C24796X<T>> {

    /* JADX INFO: renamed from: a */
    public final C24841v<T> f84409a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC21237p<C4298l, C4287a, Pair<InterfaceC24794V<T>, T>> f84410b;

    /* JADX INFO: renamed from: c */
    public final EnumC4150D0 f84411c;

    /* JADX WARN: Multi-variable type inference failed */
    public C24795W(C24841v<T> c24841v, InterfaceC21237p<? super C4298l, ? super C4287a, ? extends Pair<? extends InterfaceC24794V<T>, ? extends T>> interfaceC21237p, EnumC4150D0 enumC4150D0) {
        this.f84409a = c24841v;
        this.f84410b = interfaceC21237p;
        this.f84411c = enumC4150D0;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: a */
    public final InterfaceC4280i.c mo3013a() {
        C24796X c24796x = new C24796X();
        c24796x.f84412L = this.f84409a;
        c24796x.f84413M = this.f84410b;
        c24796x.f84414Q = this.f84411c;
        return c24796x;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: c */
    public final void mo3014c(InterfaceC4280i.c cVar) {
        C24796X c24796x = (C24796X) cVar;
        c24796x.f84412L = this.f84409a;
        c24796x.f84413M = this.f84410b;
        c24796x.f84414Q = this.f84411c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C24795W)) {
            return false;
        }
        C24795W c24795w = (C24795W) obj;
        return C19981l.m26521c(this.f84409a, c24795w.f84409a) && this.f84410b == c24795w.f84410b && this.f84411c == c24795w.f84411c;
    }

    public final int hashCode() {
        return this.f84411c.hashCode() + ((this.f84410b.hashCode() + (this.f84409a.hashCode() * 31)) * 31);
    }
}
