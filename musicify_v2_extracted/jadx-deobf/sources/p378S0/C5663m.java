package p378S0;

import kotlin.Metadata;
import p294O0.InterfaceC4280i;
import p753lh.C20394f;
import p786o1.AbstractC20986Y;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: S0.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m26487d2 = {"LS0/m;", "Lo1/Y;", "LS0/d;", "ui"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
final class C5663m extends AbstractC20986Y<C5654d> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC21233l<C5656f, C20394f> f19176a;

    /* JADX WARN: Multi-variable type inference failed */
    public C5663m(InterfaceC21233l<? super C5656f, C20394f> interfaceC21233l) {
        this.f19176a = interfaceC21233l;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: a */
    public final InterfaceC4280i.c mo3013a() {
        return new C5654d(new C5656f(), this.f19176a);
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: c */
    public final void mo3014c(InterfaceC4280i.c cVar) {
        C5654d c5654d = (C5654d) cVar;
        c5654d.f19159T = this.f19176a;
        c5654d.mo8251W0();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C5663m) {
            return this.f19176a == ((C5663m) obj).f19176a;
        }
        return false;
    }

    public final int hashCode() {
        return this.f19176a.hashCode();
    }
}
