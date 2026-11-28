package p377S;

import kotlin.jvm.internal.C19981l;
import p294O0.C4276e;
import p294O0.InterfaceC4280i;
import p295O1.C4287a;
import p757m1.InterfaceC20485N0;
import p808p1.C21390G0;

/* JADX INFO: renamed from: S.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5638w implements InterfaceC5635v, InterfaceC5617p {

    /* JADX INFO: renamed from: a */
    public final InterfaceC20485N0 f19105a;

    /* JADX INFO: renamed from: b */
    public final long f19106b;

    public C5638w(InterfaceC20485N0 interfaceC20485N0, long j10) {
        this.f19105a = interfaceC20485N0;
        this.f19106b = j10;
    }

    @Override // p377S.InterfaceC5617p
    /* JADX INFO: renamed from: a */
    public final InterfaceC4280i mo8226a(InterfaceC4280i interfaceC4280i, C4276e c4276e) {
        return interfaceC4280i.mo6436d1(new C5593h(c4276e, false, C21390G0.f69483a));
    }

    @Override // p377S.InterfaceC5635v
    /* JADX INFO: renamed from: c */
    public final long mo8235c() {
        return this.f19106b;
    }

    @Override // p377S.InterfaceC5635v
    /* JADX INFO: renamed from: d */
    public final float mo8236d() {
        long j10 = this.f19106b;
        if (!C4287a.m6449d(j10)) {
            return Float.POSITIVE_INFINITY;
        }
        return this.f19105a.mo6322q1(C4287a.m6453h(j10));
    }

    @Override // p377S.InterfaceC5635v
    /* JADX INFO: renamed from: e */
    public final float mo8237e() {
        long j10 = this.f19106b;
        if (!C4287a.m6448c(j10)) {
            return Float.POSITIVE_INFINITY;
        }
        return this.f19105a.mo6322q1(C4287a.m6452g(j10));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5638w)) {
            return false;
        }
        C5638w c5638w = (C5638w) obj;
        return C19981l.m26521c(this.f19105a, c5638w.f19105a) && C4287a.m6447b(this.f19106b, c5638w.f19106b);
    }

    public final int hashCode() {
        return Long.hashCode(this.f19106b) + (this.f19105a.hashCode() * 31);
    }

    public final String toString() {
        return "BoxWithConstraintsScopeImpl(density=" + this.f19105a + ", constraints=" + ((Object) C4287a.m6456k(this.f19106b)) + ')';
    }
}
