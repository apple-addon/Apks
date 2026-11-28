package p436Uj;

import p292Nj.AbstractC4044C;
import p292Nj.C4064M;
import p292Nj.C4111l;
import p292Nj.InterfaceC4070P;
import p292Nj.InterfaceC4090a0;
import p625ei.InterfaceC18310e;

/* JADX INFO: renamed from: Uj.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6891r extends AbstractC4044C implements InterfaceC4070P {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC4070P f23248b;

    /* JADX INFO: renamed from: c */
    public final AbstractC4044C f23249c;

    /* JADX INFO: renamed from: d */
    public final String f23250d;

    /* JADX WARN: Multi-variable type inference failed */
    public C6891r(AbstractC4044C abstractC4044C, String str) {
        InterfaceC4070P interfaceC4070P = abstractC4044C instanceof InterfaceC4070P ? (InterfaceC4070P) abstractC4044C : null;
        this.f23248b = interfaceC4070P == null ? C4064M.f13747a : interfaceC4070P;
        this.f23249c = abstractC4044C;
        this.f23250d = str;
    }

    @Override // p292Nj.AbstractC4044C
    /* JADX INFO: renamed from: c0 */
    public final void mo6124c0(InterfaceC18310e interfaceC18310e, Runnable runnable) {
        this.f23249c.mo6124c0(interfaceC18310e, runnable);
    }

    @Override // p292Nj.InterfaceC4070P
    /* JADX INFO: renamed from: h */
    public final InterfaceC4090a0 mo6167h(long j10, Runnable runnable, InterfaceC18310e interfaceC18310e) {
        return this.f23248b.mo6167h(j10, runnable, interfaceC18310e);
    }

    @Override // p292Nj.AbstractC4044C
    /* JADX INFO: renamed from: l0 */
    public final void mo6125l0(InterfaceC18310e interfaceC18310e, Runnable runnable) {
        this.f23249c.mo6125l0(interfaceC18310e, runnable);
    }

    @Override // p292Nj.InterfaceC4070P
    /* JADX INFO: renamed from: n */
    public final void mo6173n(long j10, C4111l c4111l) {
        this.f23248b.mo6173n(j10, c4111l);
    }

    @Override // p292Nj.AbstractC4044C
    /* JADX INFO: renamed from: o0 */
    public final boolean mo6126o0(InterfaceC18310e interfaceC18310e) {
        return this.f23249c.mo6126o0(interfaceC18310e);
    }

    @Override // p292Nj.AbstractC4044C
    public final String toString() {
        return this.f23250d;
    }
}
