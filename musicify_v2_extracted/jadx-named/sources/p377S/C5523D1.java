package p377S;

import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p294O0.InterfaceC4280i;
import p757m1.C20535o;
import p786o1.AbstractC20986Y;

/* JADX INFO: renamed from: S.D1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m26487d2 = {"LS/D1;", "Lo1/Y;", "LS/d1$a;", "foundation-layout"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
public final class C5523D1 extends AbstractC20986Y<AbstractC5583d1.a> {

    /* JADX INFO: renamed from: a */
    public final C20535o f18803a;

    public C5523D1(C20535o c20535o) {
        this.f18803a = c20535o;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: a */
    public final InterfaceC4280i.c mo3013a() {
        AbstractC5583d1.a aVar = new AbstractC5583d1.a();
        aVar.f18971L = this.f18803a;
        return aVar;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: c */
    public final void mo3014c(InterfaceC4280i.c cVar) {
        ((AbstractC5583d1.a) cVar).f18971L = this.f18803a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        C5523D1 c5523d1 = obj instanceof C5523D1 ? (C5523D1) obj : null;
        if (c5523d1 == null) {
            return false;
        }
        return C19981l.m26521c(this.f18803a, c5523d1.f18803a);
    }

    public final int hashCode() {
        return this.f18803a.hashCode();
    }
}
