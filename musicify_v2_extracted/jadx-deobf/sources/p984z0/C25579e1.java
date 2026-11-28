package p984z0;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p274N0.C3792h;
import p292Nj.C4128t0;
import p292Nj.C4130u0;
import p292Nj.InterfaceC4046D;
import p292Nj.InterfaceC4052G;
import p292Nj.InterfaceC4124r0;
import p625ei.AbstractC18306a;
import p625ei.C18311f;
import p625ei.InterfaceC18310e;

/* JADX INFO: renamed from: z0.e1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25579e1 implements InterfaceC4052G, InterfaceC25573c1 {

    /* JADX INFO: renamed from: d */
    public static final C25583g f87927d = new C25583g();

    /* JADX INFO: renamed from: a */
    public final InterfaceC18310e f87928a;

    /* JADX INFO: renamed from: b */
    public final C25579e1 f87929b = this;

    /* JADX INFO: renamed from: c */
    public volatile InterfaceC18310e f87930c;

    /* JADX INFO: renamed from: z0.e1$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC18306a implements InterfaceC4046D {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C3792h f87931a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C25579e1 f87932b;

        /* JADX WARN: Illegal instructions before constructor call */
        public a(C3792h c3792h, C25579e1 c25579e1) {
            InterfaceC4046D.a aVar = InterfaceC4046D.a.f13735a;
            this.f87931a = c3792h;
            this.f87932b = c25579e1;
            super(aVar);
        }

        @Override // p292Nj.InterfaceC4046D
        public final void handleException(InterfaceC18310e interfaceC18310e, Throwable th2) throws Throwable {
            C3792h c3792h = this.f87931a;
            C25579e1 c25579e1 = this.f87932b;
            c3792h.mo5776e(c25579e1, th2);
            c25579e1.getClass();
            InterfaceC4046D interfaceC4046D = (InterfaceC4046D) c25579e1.f87928a.get(InterfaceC4046D.a.f13735a);
            if (interfaceC4046D == null) {
                throw th2;
            }
            interfaceC4046D.handleException(interfaceC18310e, th2);
        }
    }

    public C25579e1(InterfaceC18310e interfaceC18310e) {
        this.f87928a = interfaceC18310e;
    }

    /* JADX INFO: renamed from: a */
    public final void m31765a() {
        synchronized (this.f87929b) {
            try {
                InterfaceC18310e interfaceC18310e = this.f87930c;
                if (interfaceC18310e == null) {
                    this.f87930c = f87927d;
                } else {
                    C4130u0.m6261e(interfaceC18310e, new C25559X());
                }
                Unit unit = Unit.f64582a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p984z0.InterfaceC25573c1
    /* JADX INFO: renamed from: e */
    public final void mo1183e() {
        m31765a();
    }

    @Override // p984z0.InterfaceC25573c1
    /* JADX INFO: renamed from: f */
    public final void mo1184f() {
        m31765a();
    }

    @Override // p292Nj.InterfaceC4052G
    public final InterfaceC18310e getCoroutineContext() {
        InterfaceC18310e interfaceC18310ePlus;
        InterfaceC18310e interfaceC18310e = this.f87930c;
        if (interfaceC18310e == null || interfaceC18310e == f87927d) {
            C3792h c3792h = (C3792h) this.f87928a.get(C3792h.f12804b);
            InterfaceC18310e aVar = c3792h != null ? new a(c3792h, this) : C18311f.f58862a;
            synchronized (this.f87929b) {
                try {
                    InterfaceC18310e interfaceC18310e2 = this.f87930c;
                    if (interfaceC18310e2 == null) {
                        InterfaceC18310e interfaceC18310e3 = this.f87928a;
                        interfaceC18310ePlus = interfaceC18310e3.plus(new C4128t0((InterfaceC4124r0) interfaceC18310e3.get(InterfaceC4124r0.a.f13827a))).plus(C18311f.f58862a).plus(aVar);
                    } else if (interfaceC18310e2 == f87927d) {
                        InterfaceC18310e interfaceC18310e4 = this.f87928a;
                        C4128t0 c4128t0 = new C4128t0((InterfaceC4124r0) interfaceC18310e4.get(InterfaceC4124r0.a.f13827a));
                        c4128t0.mo6280Q(new C25559X());
                        interfaceC18310ePlus = interfaceC18310e4.plus(c4128t0).plus(C18311f.f58862a).plus(aVar);
                    } else {
                        interfaceC18310ePlus = interfaceC18310e2;
                    }
                    this.f87930c = interfaceC18310ePlus;
                    Unit unit = Unit.f64582a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            interfaceC18310e = interfaceC18310ePlus;
        }
        C19981l.m26522d(interfaceC18310e);
        return interfaceC18310e;
    }

    @Override // p984z0.InterfaceC25573c1
    /* JADX INFO: renamed from: d */
    public final void mo1182d() {
    }
}
