package p984z0;

import java.util.Iterator;
import kotlin.jvm.internal.C19981l;
import p274N0.InterfaceC3789e;
import p819pi.InterfaceC21665a;

/* JADX INFO: renamed from: z0.m1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25603m1 implements InterfaceC3789e, Iterable<Object>, InterfaceC21665a {

    /* JADX INFO: renamed from: a */
    public final C25600l1 f87989a;

    /* JADX INFO: renamed from: b */
    public final int f87990b;

    /* JADX INFO: renamed from: c */
    public final int f87991c;

    public C25603m1(C25600l1 c25600l1, int i10, int i11) {
        this.f87989a = c25600l1;
        this.f87990b = i10;
        this.f87991c = i11;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C25603m1)) {
            return false;
        }
        C25603m1 c25603m1 = (C25603m1) obj;
        return c25603m1.f87990b == this.f87990b && c25603m1.f87991c == this.f87991c && C19981l.m26521c(c25603m1.f87989a, this.f87989a);
    }

    public final int hashCode() {
        return (this.f87989a.hashCode() * 31) + this.f87990b;
    }

    @Override // java.lang.Iterable
    public final Iterator<Object> iterator() {
        C25600l1 c25600l1 = this.f87989a;
        if (c25600l1.f87984h != this.f87991c) {
            C25606n1.m31842f();
        }
        int i10 = this.f87990b;
        C25566a0 c25566a0M31792s = c25600l1.m31792s(i10);
        return c25566a0M31792s != null ? new C25510B1(c25600l1, i10, c25566a0M31792s, new C25568b(i10)) : new C25563Z(c25600l1, i10 + 1, c25600l1.f87977a[(i10 * 5) + 3] + i10);
    }
}
