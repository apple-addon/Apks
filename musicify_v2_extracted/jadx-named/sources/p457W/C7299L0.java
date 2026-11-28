package p457W;

import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p294O0.InterfaceC4280i;
import p786o1.AbstractC20986Y;

/* JADX INFO: renamed from: W.L0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0083\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m26487d2 = {"LW/L0;", "Lo1/Y;", "LW/M0;", "foundation"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
final /* data */ class C7299L0 extends AbstractC20986Y<C7301M0> {

    /* JADX INFO: renamed from: a */
    public final C7325f0 f24744a;

    public C7299L0(C7325f0 c7325f0) {
        this.f24744a = c7325f0;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: a */
    public final InterfaceC4280i.c mo3013a() {
        return new C7301M0(this.f24744a);
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: c */
    public final void mo3014c(InterfaceC4280i.c cVar) {
        ((C7301M0) cVar).f24747L = this.f24744a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C7299L0) && C19981l.m26521c(this.f24744a, ((C7299L0) obj).f24744a);
    }

    public final int hashCode() {
        return this.f24744a.hashCode();
    }

    public final String toString() {
        return "TraversablePrefetchStateModifierElement(prefetchState=" + this.f24744a + ')';
    }
}
