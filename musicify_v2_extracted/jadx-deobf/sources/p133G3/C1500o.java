package p133G3;

import java.util.TreeSet;

/* JADX INFO: renamed from: G3.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1500o implements InterfaceC1486a.b {

    /* JADX INFO: renamed from: a */
    public final TreeSet<C1493h> f4636a = new TreeSet<>(new C1499n());

    /* JADX INFO: renamed from: b */
    public long f4637b;

    @Override // p133G3.InterfaceC1486a.b
    /* JADX INFO: renamed from: a */
    public final void mo2548a(C1493h c1493h) {
        this.f4636a.remove(c1493h);
        this.f4637b -= c1493h.f4604c;
    }

    @Override // p133G3.InterfaceC1486a.b
    /* JADX INFO: renamed from: b */
    public final void mo2549b(C1503r c1503r, C1504s c1504s, C1504s c1504s2) {
        mo2548a(c1504s);
        mo2550c(c1503r, c1504s2);
    }

    @Override // p133G3.InterfaceC1486a.b
    /* JADX INFO: renamed from: c */
    public final void mo2550c(C1503r c1503r, C1504s c1504s) {
        this.f4636a.add(c1504s);
        this.f4637b += c1504s.f4604c;
        while (this.f4637b > 104857600) {
            TreeSet<C1493h> treeSet = this.f4636a;
            if (treeSet.isEmpty()) {
                return;
            }
            C1493h c1493hFirst = treeSet.first();
            synchronized (c1503r) {
                c1503r.m2590l(c1493hFirst);
            }
        }
    }
}
