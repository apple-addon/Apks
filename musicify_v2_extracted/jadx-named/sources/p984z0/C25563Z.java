package p984z0;

import java.util.Iterator;
import p819pi.InterfaceC21665a;

/* JADX INFO: renamed from: z0.Z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25563Z implements Iterator<Object>, InterfaceC21665a {

    /* JADX INFO: renamed from: a */
    public final C25600l1 f87897a;

    /* JADX INFO: renamed from: b */
    public final int f87898b;

    /* JADX INFO: renamed from: c */
    public int f87899c;

    /* JADX INFO: renamed from: d */
    public final int f87900d;

    public C25563Z(C25600l1 c25600l1, int i10, int i11) {
        this.f87897a = c25600l1;
        this.f87898b = i11;
        this.f87899c = i10;
        this.f87900d = c25600l1.f87984h;
        if (c25600l1.f87983g) {
            C25606n1.m31842f();
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f87899c < this.f87898b;
    }

    @Override // java.util.Iterator
    public final Object next() {
        C25600l1 c25600l1 = this.f87897a;
        int i10 = c25600l1.f87984h;
        int i11 = this.f87900d;
        if (i10 != i11) {
            C25606n1.m31842f();
        }
        int i12 = this.f87899c;
        this.f87899c = C25606n1.m31837a(i12, c25600l1.f87977a) + i12;
        return new C25603m1(c25600l1, i12, i11);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
