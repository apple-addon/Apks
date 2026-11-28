package p245le;

import ke.a.b;
import p206je.C5157d;
import p283ne.C5538m;

/* JADX INFO: renamed from: le.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5408m<A extends ke.a.b, L> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final K f64436a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final L f64437b;

    /* JADX INFO: renamed from: le.m$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a<A extends ke.a.b, L> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public InterfaceC5409n f64438a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public InterfaceC5409n f64439b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public C5403h f64440c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public C5157d[] f64441d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f64442e;

        public final C5408m<A, L> a() {
            C5538m.a("Must set register function", this.f64438a != null);
            C5538m.a("Must set unregister function", this.f64439b != null);
            C5538m.a("Must set holder", this.f64440c != null);
            C5403h.a aVar = this.f64440c.f64425c;
            C5538m.i(aVar, "Key must not be null");
            return new C5408m<>(new K(this, this.f64440c, this.f64441d, this.f64442e), new L(this, aVar));
        }
    }

    public /* synthetic */ C5408m(K k10, L l) {
        this.f64436a = k10;
        this.f64437b = l;
    }
}
