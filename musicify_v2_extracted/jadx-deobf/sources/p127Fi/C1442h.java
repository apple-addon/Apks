package p127Fi;

import dj.C18164c;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: Fi.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1442h implements InterfaceC1441g {

    /* JADX INFO: renamed from: a */
    public final List<InterfaceC1436b> f4469a;

    /* JADX WARN: Multi-variable type inference failed */
    public C1442h(List<? extends InterfaceC1436b> list) {
        this.f4469a = list;
    }

    @Override // p127Fi.InterfaceC1441g
    /* JADX INFO: renamed from: c0 */
    public final boolean mo2478c0(C18164c c18164c) {
        return InterfaceC1441g.b.m2481b(this, c18164c);
    }

    @Override // p127Fi.InterfaceC1441g
    public final boolean isEmpty() {
        return this.f4469a.isEmpty();
    }

    @Override // java.lang.Iterable
    public final Iterator<InterfaceC1436b> iterator() {
        return this.f4469a.iterator();
    }

    public final String toString() {
        return this.f4469a.toString();
    }

    @Override // p127Fi.InterfaceC1441g
    /* JADX INFO: renamed from: x */
    public final InterfaceC1436b mo2479x(C18164c c18164c) {
        return InterfaceC1441g.b.m2480a(this, c18164c);
    }
}
