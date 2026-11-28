package p378S0;

import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p294O0.InterfaceC4280i;
import p438V0.InterfaceC6991f0;
import p540a1.C8375j;
import p786o1.AbstractC20986Y;

/* JADX INFO: renamed from: S0.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m26487d2 = {"LS0/z;", "Lo1/Y;", "LS0/A;", "ui"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
public final /* data */ class C5676z extends AbstractC20986Y<C5650A> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC6991f0 f19209a;

    /* JADX INFO: renamed from: b */
    public final C8375j f19210b;

    public C5676z(InterfaceC6991f0 interfaceC6991f0, C8375j c8375j) {
        this.f19209a = interfaceC6991f0;
        this.f19210b = c8375j;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: a */
    public final InterfaceC4280i.c mo3013a() {
        C5650A c5650a = new C5650A();
        c5650a.f19148L = this.f19209a;
        c5650a.f19149M = this.f19210b;
        return c5650a;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: c */
    public final void mo3014c(InterfaceC4280i.c cVar) {
        C5650A c5650a = (C5650A) cVar;
        InterfaceC6991f0 interfaceC6991f0 = c5650a.f19148L;
        InterfaceC6991f0 interfaceC6991f1 = this.f19209a;
        boolean zM26521c = C19981l.m26521c(interfaceC6991f0, interfaceC6991f1);
        C8375j c8375j = this.f19210b;
        if (!zM26521c || !C19981l.m26521c(c5650a.f19149M, c8375j)) {
            c5650a.f19150Q = null;
        }
        c5650a.f19148L = interfaceC6991f1;
        c5650a.f19149M = c8375j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5676z)) {
            return false;
        }
        C5676z c5676z = (C5676z) obj;
        return C19981l.m26521c(this.f19209a, c5676z.f19209a) && C19981l.m26521c(this.f19210b, c5676z.f19210b);
    }

    public final int hashCode() {
        return this.f19210b.hashCode() + (this.f19209a.hashCode() * 31);
    }

    public final String toString() {
        return "SimpleInnerShadowElement(shape=" + this.f19209a + ", shadow=" + this.f19210b + ')';
    }
}
