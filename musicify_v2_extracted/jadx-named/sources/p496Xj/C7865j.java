package p496Xj;

import p129G.C1477b;
import p292Nj.AbstractC4044C;
import p436Uj.C6891r;
import p625ei.InterfaceC18310e;

/* JADX INFO: renamed from: Xj.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7865j extends AbstractC4044C {

    /* JADX INFO: renamed from: b */
    public static final C7865j f26848b = new C7865j();

    @Override // p292Nj.AbstractC4044C
    /* JADX INFO: renamed from: c0 */
    public final void mo6124c0(InterfaceC18310e interfaceC18310e, Runnable runnable) {
        C7858c.f26836c.f26838b.m10299b(runnable, true, false);
    }

    @Override // p292Nj.AbstractC4044C
    /* JADX INFO: renamed from: l0 */
    public final void mo6125l0(InterfaceC18310e interfaceC18310e, Runnable runnable) {
        C7858c.f26836c.f26838b.m10299b(runnable, true, true);
    }

    @Override // p292Nj.AbstractC4044C
    public final String toString() {
        return "Dispatchers.IO";
    }

    @Override // p292Nj.AbstractC4044C
    /* JADX INFO: renamed from: v0 */
    public final AbstractC4044C mo6127v0(int i10, String str) {
        C1477b.m2532f(i10);
        if (i10 >= C7864i.f26845d) {
            return str != null ? new C6891r(this, str) : this;
        }
        return super.mo6127v0(i10, str);
    }
}
