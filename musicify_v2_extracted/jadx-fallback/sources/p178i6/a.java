package p178i6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements p178i6.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.lifecycle.AbstractC2922u f59562a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Nj.InterfaceC1721r0 f59563b;

    public a(androidx.lifecycle.AbstractC2922u r1, Nj.InterfaceC1721r0 r2) {
            r0 = this;
            r0.<init>()
            r0.f59562a = r1
            r0.f59563b = r2
            return
    }

    @Override // androidx.lifecycle.InterfaceC2910h
    public final void onDestroy(androidx.lifecycle.C r1) {
            r0 = this;
            Nj.r0 r0 = r0.f59563b
            r1 = 0
            r0.a(r1)
            return
    }

    @Override // p178i6.m
    public final void start() {
            r1 = this;
            androidx.lifecycle.u r0 = r1.f59562a
            r0.a(r1)
            return
    }

    @Override // p178i6.m
    public final void u() {
            r1 = this;
            androidx.lifecycle.u r0 = r1.f59562a
            r0.d(r1)
            return
    }
}
