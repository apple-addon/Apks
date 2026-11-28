package R0;

import kotlin.jvm.internal.F;
import kotlin.jvm.internal.n;
import p291o1.A;
import p291o1.C5571k;
import p291o1.K0;
import p291o1.L0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h extends O0.i.c implements L0, k, A, l {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final p308oi.l<d, k> f16296L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final f f16297M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public h f16298Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public k f16299T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public long f16300U;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends n implements p308oi.l<h, K0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ d f16301a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(d dVar) {
            super(1);
            this.f16301a = dVar;
        }

        @Override // p308oi.l
        public final K0 invoke(h hVar) {
            h hVar2 = hVar;
            if (!hVar2.f14367a.f14366H) {
                return K0.SkipSubtreeAndContinueTraversal;
            }
            k kVar = hVar2.f16299T;
            if (kVar != null) {
                kVar.B0(this.f16301a);
            }
            hVar2.f16299T = null;
            hVar2.f16298Q = null;
            return K0.ContinueTraversal;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends n implements p308oi.l<h, K0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ F f16302a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ h f16303b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ d f16304c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(F f10, h hVar, d dVar) {
            super(1);
            this.f16302a = f10;
            this.f16303b = hVar;
            this.f16304c = dVar;
        }

        /* JADX WARN: Type inference failed for: r4v1, types: [T, o1.L0] */
        @Override // p308oi.l
        public final K0 invoke(h hVar) {
            h hVar2 = hVar;
            h hVar3 = hVar2;
            if (!C5571k.h(this.f16303b).getDragAndDropManager().b(hVar3) || !j.a(hVar3, H1.a.k(this.f16304c))) {
                return K0.ContinueTraversal;
            }
            this.f16302a.f62969a = hVar2;
            return K0.CancelTraversal;
        }
    }

    public h() {
        this(null, 3);
    }

    @Override // R0.k
    public final void A0(d dVar) {
        L0 l10;
        h hVar;
        h hVar2 = this.f16298Q;
        if (hVar2 == null || !j.a(hVar2, H1.a.k(dVar))) {
            if (this.f14367a.f14366H) {
                F f10 = new F();
                R6.b.l(this, new b(f10, this, dVar));
                l10 = (L0) f10.f62969a;
            } else {
                l10 = null;
            }
            hVar = (h) l10;
        } else {
            hVar = hVar2;
        }
        if (hVar != null && hVar2 == null) {
            hVar.z1(dVar);
            hVar.A0(dVar);
            k kVar = this.f16299T;
            if (kVar != null) {
                kVar.t1(dVar);
            }
        } else if (hVar == null && hVar2 != null) {
            k kVar2 = this.f16299T;
            if (kVar2 != null) {
                kVar2.z1(dVar);
                kVar2.A0(dVar);
            }
            hVar2.t1(dVar);
        } else if (!kotlin.jvm.internal.l.c(hVar, hVar2)) {
            if (hVar != null) {
                hVar.z1(dVar);
                hVar.A0(dVar);
            }
            if (hVar2 != null) {
                hVar2.t1(dVar);
            }
        } else if (hVar != null) {
            hVar.A0(dVar);
        } else {
            k kVar3 = this.f16299T;
            if (kVar3 != null) {
                kVar3.A0(dVar);
            }
        }
        this.f16298Q = hVar;
    }

    @Override // R0.k
    public final void B0(d dVar) {
        a aVar = new a(dVar);
        if (aVar.invoke(this) != K0.ContinueTraversal) {
            return;
        }
        R6.b.l(this, aVar);
    }

    @Override // R0.k
    public final boolean Q(d dVar) {
        h hVar = this.f16298Q;
        if (hVar != null) {
            return hVar.Q(dVar);
        }
        k kVar = this.f16299T;
        if (kVar != null) {
            return kVar.Q(dVar);
        }
        return false;
    }

    @Override // p291o1.A
    public final void f(long j10) {
        this.f16300U = j10;
    }

    @Override // R0.k
    public final void i1(d dVar) {
        k kVar = this.f16299T;
        if (kVar != null) {
            kVar.i1(dVar);
            return;
        }
        h hVar = this.f16298Q;
        if (hVar != null) {
            hVar.i1(dVar);
        }
    }

    @Override // O0.i.c
    public final void k2() {
        this.f16299T = null;
        this.f16298Q = null;
    }

    @Override // R0.k
    public final void t1(d dVar) {
        k kVar = this.f16299T;
        if (kVar != null) {
            kVar.t1(dVar);
        }
        h hVar = this.f16298Q;
        if (hVar != null) {
            hVar.t1(dVar);
        }
        this.f16298Q = null;
    }

    @Override // p291o1.L0
    public final Object x() {
        return this.f16297M;
    }

    @Override // R0.k
    public final void z1(d dVar) {
        k kVar = this.f16299T;
        if (kVar != null) {
            kVar.z1(dVar);
            return;
        }
        h hVar = this.f16298Q;
        if (hVar != null) {
            hVar.z1(dVar);
        }
    }

    public h(i iVar, int i10) {
        this.f16296L = (i10 & 2) != 0 ? null : iVar;
        this.f16297M = f.f16292a;
        this.f16300U = 0L;
    }
}
