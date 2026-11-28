package p480X2;

import kotlin.jvm.internal.C19981l;
import p150H.C1787a;
import p376Rj.C5507v;
import p377S.C5649z1;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: X2.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7605h implements InterfaceC7616s {

    /* JADX INFO: renamed from: a */
    public final InterfaceC7616s f25858a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC7616s f25859b;

    public C7605h(InterfaceC7616s interfaceC7616s, InterfaceC7616s interfaceC7616s2) {
        this.f25858a = interfaceC7616s;
        this.f25859b = interfaceC7616s2;
    }

    @Override // p480X2.InterfaceC7616s
    /* JADX INFO: renamed from: a */
    public final boolean mo10103a(InterfaceC21233l<? super InterfaceC7616s.b, Boolean> interfaceC21233l) {
        return this.f25858a.mo10103a(interfaceC21233l) || this.f25859b.mo10103a(interfaceC21233l);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p480X2.InterfaceC7616s
    /* JADX INFO: renamed from: b */
    public final <R> R mo10104b(R r10, InterfaceC21237p<? super R, ? super InterfaceC7616s.b, ? extends R> interfaceC21237p) {
        return (R) this.f25859b.mo10104b(this.f25858a.mo10104b(r10, interfaceC21237p), interfaceC21237p);
    }

    @Override // p480X2.InterfaceC7616s
    /* JADX INFO: renamed from: c */
    public final boolean mo10105c(C5649z1 c5649z1) {
        return this.f25858a.mo10105c(c5649z1) && this.f25859b.mo10105c(c5649z1);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C7605h)) {
            return false;
        }
        C7605h c7605h = (C7605h) obj;
        return C19981l.m26521c(this.f25858a, c7605h.f25858a) && C19981l.m26521c(this.f25859b, c7605h.f25859b);
    }

    public final int hashCode() {
        return (this.f25859b.hashCode() * 31) + this.f25858a.hashCode();
    }

    public final String toString() {
        return C1787a.m3020f(new StringBuilder("["), (String) mo10104b("", new C5507v(1)), ']');
    }
}
