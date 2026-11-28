package p253M0;

import p151H0.C1845a;

/* JADX INFO: renamed from: M0.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3591x implements InterfaceC3590w {

    /* JADX INFO: renamed from: a */
    public final C1845a f12095a = new C1845a(0);

    /* JADX INFO: renamed from: h */
    public final boolean m5575h(int i10) {
        return (this.f12095a.get() & i10) != 0;
    }

    /* JADX INFO: renamed from: j */
    public final void m5576j(int i10) {
        C1845a c1845a;
        int i11;
        do {
            c1845a = this.f12095a;
            i11 = c1845a.get();
            if ((i11 & i10) != 0) {
                return;
            }
        } while (!c1845a.compareAndSet(i11, i11 | i10));
    }
}
