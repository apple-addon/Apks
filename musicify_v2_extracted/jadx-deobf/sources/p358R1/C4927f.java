package p358R1;

import kotlin.Metadata;
import p294O0.InterfaceC4280i;
import p786o1.AbstractC20986Y;

/* JADX INFO: renamed from: R1.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m26487d2 = {"LR1/f;", "Lo1/Y;", "LR1/i;", "ui"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
final class C4927f extends AbstractC20986Y<C4930i> {

    /* JADX INFO: renamed from: a */
    public final C4923b.k f16602a;

    public C4927f(C4923b.k kVar) {
        this.f16602a = kVar;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: a */
    public final InterfaceC4280i.c mo3013a() {
        return new C4930i(this.f16602a);
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: c */
    public final void mo3014c(InterfaceC4280i.c cVar) {
        C4930i c4930i = (C4930i) cVar;
        C4923b.k kVar = this.f16602a;
        c4930i.f16608L = kVar;
        if (c4930i.f14548H) {
            kVar.invoke(c4930i.f16609M);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C4927f) {
            return this.f16602a == ((C4927f) obj).f16602a;
        }
        return false;
    }

    public final int hashCode() {
        return this.f16602a.hashCode();
    }
}
