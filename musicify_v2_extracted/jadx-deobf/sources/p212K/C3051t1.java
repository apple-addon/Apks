package p212K;

import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p118F9.C1364j;
import p294O0.InterfaceC4280i;
import p786o1.AbstractC20986Y;

/* JADX INFO: renamed from: K.t1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m26487d2 = {"LK/t1;", "Lo1/Y;", "LK/m1;", "foundation"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
public final class C3051t1 extends AbstractC20986Y<C3030m1> {

    /* JADX INFO: renamed from: a */
    public final C3039p1 f9916a;

    /* JADX INFO: renamed from: b */
    public final boolean f9917b;

    public C3051t1(C3039p1 c3039p1, boolean z10) {
        this.f9916a = c3039p1;
        this.f9917b = z10;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: a */
    public final InterfaceC4280i.c mo3013a() {
        C3030m1 c3030m1 = new C3030m1();
        c3030m1.f9857L = this.f9916a;
        c3030m1.f9858M = this.f9917b;
        return c3030m1;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: c */
    public final void mo3014c(InterfaceC4280i.c cVar) {
        C3030m1 c3030m1 = (C3030m1) cVar;
        c3030m1.f9857L = this.f9916a;
        c3030m1.f9858M = this.f9917b;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C3051t1)) {
            return false;
        }
        C3051t1 c3051t1 = (C3051t1) obj;
        return C19981l.m26521c(this.f9916a, c3051t1.f9916a) && this.f9917b == c3051t1.f9917b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f9917b) + C1364j.m2296b(this.f9916a.hashCode() * 31, 31, false);
    }
}
