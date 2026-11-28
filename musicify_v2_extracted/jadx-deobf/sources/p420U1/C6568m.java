package p420U1;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p757m1.InterfaceC20468F;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: U1.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6568m implements InterfaceC20468F {

    /* JADX INFO: renamed from: a */
    public final C6562g f22085a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC21233l<C6561f, Unit> f22086b;

    /* JADX INFO: renamed from: c */
    public final Object f22087c;

    /* JADX WARN: Multi-variable type inference failed */
    public C6568m(C6562g c6562g, InterfaceC21233l<? super C6561f, Unit> interfaceC21233l) {
        this.f22085a = c6562g;
        this.f22086b = interfaceC21233l;
        this.f22087c = c6562g.f22069c;
    }

    @Override // p757m1.InterfaceC20468F
    /* JADX INFO: renamed from: Y0 */
    public final Object mo8868Y0() {
        return this.f22087c;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C6568m)) {
            return false;
        }
        C6568m c6568m = (C6568m) obj;
        return C19981l.m26521c(this.f22085a.f22069c, c6568m.f22085a.f22069c) && this.f22086b == c6568m.f22086b;
    }

    public final int hashCode() {
        return this.f22086b.hashCode() + (this.f22085a.f22069c.hashCode() * 31);
    }
}
