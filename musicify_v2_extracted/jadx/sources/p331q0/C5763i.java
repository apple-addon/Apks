package p331q0;

import K.O0;
import O.C1743c0;
import O.InterfaceC1747e0;
import O.T;
import O.X;
import kotlin.Unit;
import p425ui.j;
import p506z0.C7012z0;

/* JADX INFO: renamed from: q0.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5763i implements InterfaceC1747e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f69193a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C5765j<Object> f69194b;

    /* JADX INFO: renamed from: q0.i$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements X {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ C5765j<Object> f69195a;

        public a(C5765j<Object> c5765j) {
            this.f69195a = c5765j;
        }

        @Override // O.X
        public final void a(float f10) {
            C5765j<Object> c5765j = this.f69195a;
            C5759g c5759g = c5765j.f69211k;
            C7012z0 c7012z0 = c5765j.f69207g;
            float fG = j.g((Float.isNaN(c7012z0.a()) ? 0.0f : c7012z0.a()) + f10, c5765j.b().d(), c5765j.b().e());
            C5765j<Object> c5765j2 = c5759g.f69174a;
            c5765j2.f69207g.o(fG);
            c5765j2.f69208h.o(0.0f);
        }
    }

    public C5763i(C5765j<Object> c5765j) {
        this.f69194b = c5765j;
        this.f69193a = new a(c5765j);
    }

    @Override // O.InterfaceC1747e0
    public final Object a(O0 o10, C1743c0 c1743c0, T.b bVar) {
        Object objA = this.f69194b.a(o10, new C5761h(this, c1743c0, null), bVar);
        return objA == p129fi.a.COROUTINE_SUSPENDED ? objA : Unit.f62964a;
    }
}
