package p024b0;

import p506z0.Q;

/* JADX INFO: renamed from: b0.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3042t implements Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC2996d0 f34680a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C3045u f34681b;

    public C3042t(InterfaceC2996d0 interfaceC2996d0, C3045u c3045u) {
        this.f34680a = interfaceC2996d0;
        this.f34681b = c3045u;
    }

    @Override // p506z0.Q
    public final void dispose() {
        this.f34680a.b(this.f34681b);
    }
}
