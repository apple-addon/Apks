package p378S0;

import kotlin.jvm.internal.C19981l;
import p294O0.InterfaceC4280i;
import p438V0.InterfaceC6991f0;
import p540a1.C8369d;
import p540a1.C8375j;
import p786o1.C20962H;
import p786o1.C21008k;
import p786o1.C21024s;
import p786o1.InterfaceC21009k0;
import p786o1.InterfaceC21022r;

/* JADX INFO: renamed from: S0.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5675y extends InterfaceC4280i.c implements InterfaceC21022r, InterfaceC21009k0 {

    /* JADX INFO: renamed from: L */
    public InterfaceC6991f0 f19206L;

    /* JADX INFO: renamed from: M */
    public C8375j f19207M;

    /* JADX INFO: renamed from: Q */
    public C8369d f19208Q;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C5675y)) {
            return false;
        }
        C5675y c5675y = (C5675y) obj;
        return C19981l.m26521c(this.f19206L, c5675y.f19206L) && C19981l.m26521c(this.f19207M, c5675y.f19207M);
    }

    public final int hashCode() {
        return this.f19207M.hashCode() + (this.f19206L.hashCode() * 31);
    }

    @Override // p786o1.InterfaceC21022r
    /* JADX INFO: renamed from: i */
    public final void mo4790i(C20962H c20962h) {
        C8369d c8369dMo10888c = this.f19208Q;
        if (c8369dMo10888c == null) {
            c8369dMo10888c = C21008k.m27771h(this).getGraphicsContext().mo8265b().mo10888c(this.f19206L, this.f19207M);
            this.f19208Q = c8369dMo10888c;
        }
        c8369dMo10888c.m10564g(c20962h, c20962h.f68192a.mo10050c(), 1.0f, null);
        c20962h.mo10035Z1();
    }

    @Override // p786o1.InterfaceC21009k0
    /* JADX INFO: renamed from: u0 */
    public final void mo4796u0() {
        this.f19208Q = null;
        C21024s.m27795a(this);
    }
}
