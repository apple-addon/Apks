package p506z0;

import N0.h;
import Nj.C1725t0;
import Nj.C1727u0;
import Nj.D;
import Nj.G;
import Nj.InterfaceC1721r0;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p108ei.e;
import p108ei.f;

/* JADX INFO: renamed from: z0.e1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6967e1 implements G, InterfaceC6961c1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C6971g f86018d = new C6971g();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f86019a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C6967e1 f86020b = this;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile e f86021c;

    /* JADX INFO: renamed from: z0.e1$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends p108ei.a implements D {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ h f86022a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ C6967e1 f86023b;

        /* JADX WARN: Illegal instructions before constructor call */
        public a(h hVar, C6967e1 c6967e1) {
            D.a aVar = D.a.f13561a;
            this.f86022a = hVar;
            this.f86023b = c6967e1;
            super(aVar);
        }

        @Override // Nj.D
        public final void handleException(e eVar, Throwable th2) throws Throwable {
            h hVar = this.f86022a;
            C6967e1 c6967e1 = this.f86023b;
            hVar.e(c6967e1, th2);
            c6967e1.getClass();
            D d10 = (D) c6967e1.f86019a.get(D.a.f13561a);
            if (d10 == null) {
                throw th2;
            }
            d10.handleException(eVar, th2);
        }
    }

    public C6967e1(e eVar) {
        this.f86019a = eVar;
    }

    public final void a() {
        synchronized (this.f86020b) {
            try {
                e eVar = this.f86021c;
                if (eVar == null) {
                    this.f86021c = f86018d;
                } else {
                    C1727u0.e(eVar, new X());
                }
                Unit unit = Unit.f62964a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p506z0.InterfaceC6961c1
    public final void e() {
        a();
    }

    @Override // p506z0.InterfaceC6961c1
    public final void f() {
        a();
    }

    @Override // Nj.G
    public final e getCoroutineContext() {
        e eVarPlus;
        e eVar = this.f86021c;
        if (eVar == null || eVar == f86018d) {
            h hVar = (h) this.f86019a.get(h.f12650b);
            e aVar = hVar != null ? new a(hVar, this) : f.f57341a;
            synchronized (this.f86020b) {
                try {
                    e eVar2 = this.f86021c;
                    if (eVar2 == null) {
                        e eVar3 = this.f86019a;
                        eVarPlus = eVar3.plus(new C1725t0((InterfaceC1721r0) eVar3.get(InterfaceC1721r0.a.f13653a))).plus(f.f57341a).plus(aVar);
                    } else if (eVar2 == f86018d) {
                        e eVar4 = this.f86019a;
                        C1725t0 c1725t0 = new C1725t0((InterfaceC1721r0) eVar4.get(InterfaceC1721r0.a.f13653a));
                        c1725t0.Q(new X());
                        eVarPlus = eVar4.plus(c1725t0).plus(f.f57341a).plus(aVar);
                    } else {
                        eVarPlus = eVar2;
                    }
                    this.f86021c = eVarPlus;
                    Unit unit = Unit.f62964a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            eVar = eVarPlus;
        }
        l.d(eVar);
        return eVar;
    }

    @Override // p506z0.InterfaceC6961c1
    public final void d() {
    }
}
