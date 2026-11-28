package T0;

import F.Y;

/* JADX INFO: renamed from: T0.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2345m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C2350s f20720a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.compose.ui.platform.a f20721b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final F.L<J> f20722c = Y.a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final F.L<InterfaceC2342j> f20723d = Y.a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f20724e;

    public C2345m(C2350s c2350s, androidx.compose.ui.platform.a aVar) {
        this.f20720a = c2350s;
        this.f20721b = aVar;
    }

    public final void a() {
        if (this.f20724e) {
            return;
        }
        this.f20721b.I(new C2344l(0, this, C2345m.class, "invalidateNodes", "invalidateNodes()V", 0));
        this.f20724e = true;
    }
}
