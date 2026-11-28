package p378S0;

import kotlin.jvm.internal.C19981l;
import p294O0.InterfaceC4280i;
import p438V0.InterfaceC6991f0;
import p540a1.C8372g;
import p540a1.C8375j;
import p786o1.C20962H;
import p786o1.C21008k;
import p786o1.C21024s;
import p786o1.InterfaceC21009k0;
import p786o1.InterfaceC21022r;

/* JADX INFO: renamed from: S0.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5650A extends InterfaceC4280i.c implements InterfaceC21022r, InterfaceC21009k0 {

    /* JADX INFO: renamed from: L */
    public InterfaceC6991f0 f19148L;

    /* JADX INFO: renamed from: M */
    public C8375j f19149M;

    /* JADX INFO: renamed from: Q */
    public C8372g f19150Q;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C5650A.class != obj.getClass()) {
            return false;
        }
        C5650A c5650a = (C5650A) obj;
        return C19981l.m26521c(this.f19148L, c5650a.f19148L) && C19981l.m26521c(this.f19149M, c5650a.f19149M);
    }

    public final int hashCode() {
        return this.f19149M.hashCode() + (this.f19148L.hashCode() * 31);
    }

    @Override // p786o1.InterfaceC21022r
    /* JADX INFO: renamed from: i */
    public final void mo4790i(C20962H c20962h) {
        C8372g c8372gMo10886a = this.f19150Q;
        if (c8372gMo10886a == null) {
            c8372gMo10886a = C21008k.m27771h(this).getGraphicsContext().mo8265b().mo10886a(this.f19148L, this.f19149M);
            this.f19150Q = c8372gMo10886a;
        }
        c8372gMo10886a.m10564g(c20962h, c20962h.f68192a.mo10050c(), 1.0f, null);
        c20962h.mo10035Z1();
    }

    @Override // p786o1.InterfaceC21009k0
    /* JADX INFO: renamed from: u0 */
    public final void mo4796u0() {
        this.f19150Q = null;
        C21024s.m27795a(this);
    }
}
