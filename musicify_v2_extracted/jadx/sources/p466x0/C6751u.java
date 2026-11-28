package p466x0;

import K.O0;
import O.C1743c0;
import O.InterfaceC1747e0;
import O.T;
import O.X;
import kotlin.Unit;

/* JADX INFO: renamed from: x0.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6751u implements InterfaceC1747e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f82706a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C6752v<Object> f82707b;

    /* JADX INFO: renamed from: x0.u$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements X {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ C6752v<Object> f82708a;

        public a(C6752v<Object> c6752v) {
            this.f82708a = c6752v;
        }

        @Override // O.X
        public final void a(float f10) {
            C6752v<Object> c6752v = this.f82708a;
            c6752v.f82721n.a(c6752v.f(f10), 0.0f);
        }
    }

    public C6751u(C6752v<Object> c6752v) {
        this.f82707b = c6752v;
        this.f82706a = new a(c6752v);
    }

    @Override // O.InterfaceC1747e0
    public final Object a(O0 o10, C1743c0 c1743c0, T.b bVar) {
        Object objA = this.f82707b.a(o10, new C6750t(this, c1743c0, null), bVar);
        return objA == p129fi.a.COROUTINE_SUSPENDED ? objA : Unit.f62964a;
    }
}
