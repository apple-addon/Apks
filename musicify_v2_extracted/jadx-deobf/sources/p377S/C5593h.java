package p377S;

import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p294O0.C4276e;
import p294O0.InterfaceC4280i;
import p786o1.AbstractC20986Y;
import p808p1.C21390G0;

/* JADX INFO: renamed from: S.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m26487d2 = {"LS/h;", "Lo1/Y;", "LS/i;", "foundation-layout"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
final class C5593h extends AbstractC20986Y<C5596i> {

    /* JADX INFO: renamed from: a */
    public final C4276e f19016a;

    /* JADX INFO: renamed from: b */
    public final boolean f19017b;

    public C5593h(C4276e c4276e, boolean z10, C21390G0.a aVar) {
        this.f19016a = c4276e;
        this.f19017b = z10;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: a */
    public final InterfaceC4280i.c mo3013a() {
        C5596i c5596i = new C5596i();
        c5596i.f19021L = this.f19016a;
        c5596i.f19022M = this.f19017b;
        return c5596i;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: c */
    public final void mo3014c(InterfaceC4280i.c cVar) {
        C5596i c5596i = (C5596i) cVar;
        c5596i.f19021L = this.f19016a;
        c5596i.f19022M = this.f19017b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        C5593h c5593h = obj instanceof C5593h ? (C5593h) obj : null;
        return c5593h != null && C19981l.m26521c(this.f19016a, c5593h.f19016a) && this.f19017b == c5593h.f19017b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f19017b) + (this.f19016a.hashCode() * 31);
    }
}
