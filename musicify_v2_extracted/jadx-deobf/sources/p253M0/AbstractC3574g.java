package p253M0;

import kotlin.Unit;
import p064Ck.C0662J;
import p111F2.C1236a;
import p151H0.C1860p;
import p558b0.C9609J0;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: M0.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3574g {

    /* JADX INFO: renamed from: a */
    public C3579l f12020a;

    /* JADX INFO: renamed from: b */
    public long f12021b;

    /* JADX INFO: renamed from: c */
    public boolean f12022c;

    /* JADX INFO: renamed from: d */
    public int f12023d;

    /* JADX INFO: renamed from: M0.g$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static AbstractC3574g m5511a() {
            return C3581n.f12047b.m3087a();
        }

        /* JADX INFO: renamed from: b */
        public static AbstractC3574g m5512b(AbstractC3574g abstractC3574g) {
            if (abstractC3574g instanceof C3566A) {
                C3566A c3566a = (C3566A) abstractC3574g;
                if (c3566a.f11995t == C1236a.m2153e()) {
                    c3566a.f11993r = null;
                    return abstractC3574g;
                }
            }
            if (abstractC3574g instanceof C3567B) {
                C3567B c3567b = (C3567B) abstractC3574g;
                if (c3567b.f12000i == C1236a.m2153e()) {
                    c3567b.f11999h = null;
                    return abstractC3574g;
                }
            }
            AbstractC3574g abstractC3574gM5534g = C3581n.m5534g(abstractC3574g, null, false);
            abstractC3574gM5534g.m5509j();
            return abstractC3574gM5534g;
        }

        /* JADX INFO: renamed from: c */
        public static Object m5513c(C9609J0 c9609j0, InterfaceC21222a interfaceC21222a) {
            AbstractC3574g c3566a;
            AbstractC3574g abstractC3574gM3087a = C3581n.f12047b.m3087a();
            if (abstractC3574gM3087a instanceof C3566A) {
                C3566A c3566a2 = (C3566A) abstractC3574gM3087a;
                if (c3566a2.f11995t == C1236a.m2153e()) {
                    InterfaceC21233l<Object, Unit> interfaceC21233l = c3566a2.f11993r;
                    InterfaceC21233l<Object, Unit> interfaceC21233l2 = c3566a2.f11994s;
                    try {
                        ((C3566A) abstractC3574gM3087a).f11993r = C3581n.m5538k(c9609j0, interfaceC21233l, true);
                        ((C3566A) abstractC3574gM3087a).f11994s = interfaceC21233l2;
                        return interfaceC21222a.invoke();
                    } finally {
                        c3566a2.f11993r = interfaceC21233l;
                        c3566a2.f11994s = interfaceC21233l2;
                    }
                }
            }
            if (abstractC3574gM3087a == null || (abstractC3574gM3087a instanceof C3569b)) {
                c3566a = new C3566A(abstractC3574gM3087a instanceof C3569b ? (C3569b) abstractC3574gM3087a : null, c9609j0, null, true, false);
            } else {
                c3566a = abstractC3574gM3087a.mo5497u(c9609j0);
            }
            try {
                AbstractC3574g abstractC3574gM5509j = c3566a.m5509j();
                try {
                    Object objInvoke = interfaceC21222a.invoke();
                    AbstractC3574g.m5507q(abstractC3574gM5509j);
                    c3566a.mo5483c();
                    return objInvoke;
                } catch (Throwable th2) {
                    AbstractC3574g.m5507q(abstractC3574gM5509j);
                    throw th2;
                }
            } catch (Throwable th3) {
                c3566a.mo5483c();
                throw th3;
            }
        }

        /* JADX INFO: renamed from: d */
        public static void m5514d(AbstractC3574g abstractC3574g, AbstractC3574g abstractC3574g2, InterfaceC21233l interfaceC21233l) {
            if (abstractC3574g != abstractC3574g2) {
                abstractC3574g2.getClass();
                AbstractC3574g.m5507q(abstractC3574g);
                abstractC3574g2.mo5483c();
            } else if (abstractC3574g instanceof C3566A) {
                ((C3566A) abstractC3574g).f11993r = interfaceC21233l;
            } else if (abstractC3574g instanceof C3567B) {
                ((C3567B) abstractC3574g).f11999h = interfaceC21233l;
            } else {
                throw new IllegalStateException(("Non-transparent snapshot was reused: " + abstractC3574g).toString());
            }
        }
    }

    public AbstractC3574g(long j10, C3579l c3579l) {
        int iM5516a;
        int iNumberOfTrailingZeros;
        this.f12020a = c3579l;
        this.f12021b = j10;
        C0662J c0662j = C3581n.f12046a;
        if (j10 != 0) {
            C3579l c3579lMo5484d = mo5484d();
            long[] jArr = c3579lMo5484d.f12036d;
            if (jArr != null) {
                j10 = jArr[0];
            } else {
                long j11 = c3579lMo5484d.f12034b;
                long j12 = c3579lMo5484d.f12035c;
                if (j11 != 0) {
                    iNumberOfTrailingZeros = Long.numberOfTrailingZeros(j11);
                } else {
                    long j13 = c3579lMo5484d.f12033a;
                    if (j13 != 0) {
                        j12 += (long) 64;
                        iNumberOfTrailingZeros = Long.numberOfTrailingZeros(j13);
                    }
                }
                j10 = ((long) iNumberOfTrailingZeros) + j12;
            }
            synchronized (C3581n.f12048c) {
                iM5516a = C3581n.f12051f.m5516a(j10);
            }
        } else {
            iM5516a = -1;
        }
        this.f12023d = iM5516a;
    }

    /* JADX INFO: renamed from: q */
    public static void m5507q(AbstractC3574g abstractC3574g) {
        C3581n.f12047b.m3088b(abstractC3574g);
    }

    /* JADX INFO: renamed from: a */
    public final void m5508a() {
        synchronized (C3581n.f12048c) {
            mo5503b();
            mo5504p();
            Unit unit = Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: b */
    public void mo5503b() {
        C3581n.f12049d = C3581n.f12049d.m5524e(mo5487g());
    }

    /* JADX INFO: renamed from: c */
    public void mo5483c() {
        this.f12022c = true;
        synchronized (C3581n.f12048c) {
            m5510o();
            Unit unit = Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: d */
    public C3579l mo5484d() {
        return this.f12020a;
    }

    /* JADX INFO: renamed from: e */
    public abstract InterfaceC21233l<Object, Unit> mo5485e();

    /* JADX INFO: renamed from: f */
    public abstract boolean mo5486f();

    /* JADX INFO: renamed from: g */
    public long mo5487g() {
        return this.f12021b;
    }

    /* JADX INFO: renamed from: h */
    public int mo5488h() {
        return 0;
    }

    /* JADX INFO: renamed from: i */
    public abstract InterfaceC21233l<Object, Unit> mo5489i();

    /* JADX INFO: renamed from: j */
    public final AbstractC3574g m5509j() {
        C1860p<AbstractC3574g> c1860p = C3581n.f12047b;
        AbstractC3574g abstractC3574gM3087a = c1860p.m3087a();
        c1860p.m3088b(this);
        return abstractC3574gM3087a;
    }

    /* JADX INFO: renamed from: k */
    public abstract void mo5490k();

    /* JADX INFO: renamed from: l */
    public abstract void mo5491l();

    /* JADX INFO: renamed from: m */
    public abstract void mo5492m();

    /* JADX INFO: renamed from: n */
    public abstract void mo5493n(InterfaceC3590w interfaceC3590w);

    /* JADX INFO: renamed from: o */
    public final void m5510o() {
        int i10 = this.f12023d;
        if (i10 >= 0) {
            C3581n.m5548u(i10);
            this.f12023d = -1;
        }
    }

    /* JADX INFO: renamed from: p */
    public void mo5504p() {
        m5510o();
    }

    /* JADX INFO: renamed from: r */
    public void mo5494r(C3579l c3579l) {
        this.f12020a = c3579l;
    }

    /* JADX INFO: renamed from: s */
    public void mo5495s(long j10) {
        this.f12021b = j10;
    }

    /* JADX INFO: renamed from: t */
    public void mo5496t(int i10) {
        throw new IllegalStateException("Updating write count is not supported for this snapshot");
    }

    /* JADX INFO: renamed from: u */
    public abstract AbstractC3574g mo5497u(InterfaceC21233l<Object, Unit> interfaceC21233l);
}
