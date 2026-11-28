package p357R0;

import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19964F;
import kotlin.jvm.internal.C19981l;
import p152H1.C1865a;
import p294O0.InterfaceC4280i;
import p363R6.C5033b;
import p786o1.C21008k;
import p786o1.EnumC20969K0;
import p786o1.InterfaceC20948A;
import p786o1.InterfaceC20971L0;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: R0.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4916h extends InterfaceC4280i.c implements InterfaceC20971L0, InterfaceC4919k, InterfaceC20948A, InterfaceC4920l {

    /* JADX INFO: renamed from: L */
    public final InterfaceC21233l<C4912d, InterfaceC4919k> f16496L;

    /* JADX INFO: renamed from: M */
    public final C4914f f16497M;

    /* JADX INFO: renamed from: Q */
    public C4916h f16498Q;

    /* JADX INFO: renamed from: T */
    public InterfaceC4919k f16499T;

    /* JADX INFO: renamed from: U */
    public long f16500U;

    /* JADX INFO: renamed from: R0.h$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC19983n implements InterfaceC21233l<C4916h, EnumC20969K0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C4912d f16501a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C4912d c4912d) {
            super(1);
            this.f16501a = c4912d;
        }

        @Override // p803oi.InterfaceC21233l
        public final EnumC20969K0 invoke(C4916h c4916h) {
            C4916h c4916h2 = c4916h;
            if (!c4916h2.f14549a.f14548H) {
                return EnumC20969K0.SkipSubtreeAndContinueTraversal;
            }
            InterfaceC4919k interfaceC4919k = c4916h2.f16499T;
            if (interfaceC4919k != null) {
                interfaceC4919k.mo7147B0(this.f16501a);
            }
            c4916h2.f16499T = null;
            c4916h2.f16498Q = null;
            return EnumC20969K0.ContinueTraversal;
        }
    }

    /* JADX INFO: renamed from: R0.h$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC19983n implements InterfaceC21233l<C4916h, EnumC20969K0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C19964F f16502a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C4916h f16503b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C4912d f16504c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C19964F c19964f, C4916h c4916h, C4912d c4912d) {
            super(1);
            this.f16502a = c19964f;
            this.f16503b = c4916h;
            this.f16504c = c4912d;
        }

        /* JADX WARN: Type inference failed for: r4v1, types: [T, o1.L0] */
        @Override // p803oi.InterfaceC21233l
        public final EnumC20969K0 invoke(C4916h c4916h) {
            C4916h c4916h2 = c4916h;
            C4916h c4916h3 = c4916h2;
            if (!C21008k.m27771h(this.f16503b).getDragAndDropManager().mo7145b(c4916h3) || !C4918j.m7152a(c4916h3, C1865a.m3095k(this.f16504c))) {
                return EnumC20969K0.ContinueTraversal;
            }
            this.f16502a.f64587a = c4916h2;
            return EnumC20969K0.CancelTraversal;
        }
    }

    public C4916h() {
        this(null, 3);
    }

    @Override // p357R0.InterfaceC4919k
    /* JADX INFO: renamed from: A0 */
    public final void mo7146A0(C4912d c4912d) {
        InterfaceC20971L0 interfaceC20971L0;
        C4916h c4916h;
        C4916h c4916h2 = this.f16498Q;
        if (c4916h2 == null || !C4918j.m7152a(c4916h2, C1865a.m3095k(c4912d))) {
            if (this.f14549a.f14548H) {
                C19964F c19964f = new C19964F();
                C5033b.m7336l(this, new b(c19964f, this, c4912d));
                interfaceC20971L0 = (InterfaceC20971L0) c19964f.f64587a;
            } else {
                interfaceC20971L0 = null;
            }
            c4916h = (C4916h) interfaceC20971L0;
        } else {
            c4916h = c4916h2;
        }
        if (c4916h != null && c4916h2 == null) {
            c4916h.mo7151z1(c4912d);
            c4916h.mo7146A0(c4912d);
            InterfaceC4919k interfaceC4919k = this.f16499T;
            if (interfaceC4919k != null) {
                interfaceC4919k.mo7150t1(c4912d);
            }
        } else if (c4916h == null && c4916h2 != null) {
            InterfaceC4919k interfaceC4919k2 = this.f16499T;
            if (interfaceC4919k2 != null) {
                interfaceC4919k2.mo7151z1(c4912d);
                interfaceC4919k2.mo7146A0(c4912d);
            }
            c4916h2.mo7150t1(c4912d);
        } else if (!C19981l.m26521c(c4916h, c4916h2)) {
            if (c4916h != null) {
                c4916h.mo7151z1(c4912d);
                c4916h.mo7146A0(c4912d);
            }
            if (c4916h2 != null) {
                c4916h2.mo7150t1(c4912d);
            }
        } else if (c4916h != null) {
            c4916h.mo7146A0(c4912d);
        } else {
            InterfaceC4919k interfaceC4919k3 = this.f16499T;
            if (interfaceC4919k3 != null) {
                interfaceC4919k3.mo7146A0(c4912d);
            }
        }
        this.f16498Q = c4916h;
    }

    @Override // p357R0.InterfaceC4919k
    /* JADX INFO: renamed from: B0 */
    public final void mo7147B0(C4912d c4912d) {
        a aVar = new a(c4912d);
        if (aVar.invoke(this) != EnumC20969K0.ContinueTraversal) {
            return;
        }
        C5033b.m7336l(this, aVar);
    }

    @Override // p357R0.InterfaceC4919k
    /* JADX INFO: renamed from: Q */
    public final boolean mo7148Q(C4912d c4912d) {
        C4916h c4916h = this.f16498Q;
        if (c4916h != null) {
            return c4916h.mo7148Q(c4912d);
        }
        InterfaceC4919k interfaceC4919k = this.f16499T;
        if (interfaceC4919k != null) {
            return interfaceC4919k.mo7148Q(c4912d);
        }
        return false;
    }

    @Override // p786o1.InterfaceC20948A
    /* JADX INFO: renamed from: f */
    public final void mo6423f(long j10) {
        this.f16500U = j10;
    }

    @Override // p357R0.InterfaceC4919k
    /* JADX INFO: renamed from: i1 */
    public final void mo7149i1(C4912d c4912d) {
        InterfaceC4919k interfaceC4919k = this.f16499T;
        if (interfaceC4919k != null) {
            interfaceC4919k.mo7149i1(c4912d);
            return;
        }
        C4916h c4916h = this.f16498Q;
        if (c4916h != null) {
            c4916h.mo7149i1(c4912d);
        }
    }

    @Override // p294O0.InterfaceC4280i.c
    /* JADX INFO: renamed from: k2 */
    public final void mo4791k2() {
        this.f16499T = null;
        this.f16498Q = null;
    }

    @Override // p357R0.InterfaceC4919k
    /* JADX INFO: renamed from: t1 */
    public final void mo7150t1(C4912d c4912d) {
        InterfaceC4919k interfaceC4919k = this.f16499T;
        if (interfaceC4919k != null) {
            interfaceC4919k.mo7150t1(c4912d);
        }
        C4916h c4916h = this.f16498Q;
        if (c4916h != null) {
            c4916h.mo7150t1(c4912d);
        }
        this.f16498Q = null;
    }

    @Override // p786o1.InterfaceC20971L0
    /* JADX INFO: renamed from: x */
    public final Object mo4831x() {
        return this.f16497M;
    }

    @Override // p357R0.InterfaceC4919k
    /* JADX INFO: renamed from: z1 */
    public final void mo7151z1(C4912d c4912d) {
        InterfaceC4919k interfaceC4919k = this.f16499T;
        if (interfaceC4919k != null) {
            interfaceC4919k.mo7151z1(c4912d);
            return;
        }
        C4916h c4916h = this.f16498Q;
        if (c4916h != null) {
            c4916h.mo7151z1(c4912d);
        }
    }

    public C4916h(C4917i c4917i, int i10) {
        this.f16496L = (i10 & 2) != 0 ? null : c4917i;
        this.f16497M = C4914f.f16492a;
        this.f16500U = 0L;
    }
}
