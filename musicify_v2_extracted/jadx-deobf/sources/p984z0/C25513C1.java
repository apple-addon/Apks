package p984z0;

import java.util.Iterator;
import p274N0.InterfaceC3789e;
import p819pi.InterfaceC21665a;

/* JADX INFO: renamed from: z0.C1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25513C1 implements InterfaceC3789e, Iterable<Object>, InterfaceC21665a {

    /* JADX INFO: renamed from: a */
    public final C25600l1 f87762a;

    /* JADX INFO: renamed from: b */
    public final int f87763b;

    /* JADX INFO: renamed from: c */
    public final C25566a0 f87764c;

    /* JADX INFO: renamed from: d */
    public final C25570b1 f87765d;

    public C25513C1(C25600l1 c25600l1, int i10, C25566a0 c25566a0, C25570b1 c25570b1) {
        this.f87762a = c25600l1;
        this.f87763b = i10;
        this.f87764c = c25566a0;
        this.f87765d = c25570b1;
        c25566a0.getClass();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C25513C1)) {
            return false;
        }
        C25513C1 c25513c1 = (C25513C1) obj;
        return c25513c1.f87763b == this.f87763b && c25513c1.f87762a.equals(this.f87762a) && c25513c1.f87765d.equals(this.f87765d);
    }

    public final int hashCode() {
        return this.f87765d.hashCode() + ((this.f87762a.hashCode() + (this.f87763b * 31)) * 31);
    }

    @Override // java.lang.Iterable
    public final Iterator<Object> iterator() {
        return new C25510B1(this.f87762a, this.f87763b, this.f87764c, this.f87765d);
    }
}
