package p253M0;

import kotlin.Unit;
import p032Ba.C0314f0;
import p152H1.C1865a;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: M0.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3568a extends C3569b {

    /* JADX INFO: renamed from: M0.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC21233l<C3579l, C3569b> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC21233l<Object, Unit> f12001a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC21233l<Object, Unit> f12002b;

        public a(InterfaceC21233l<Object, Unit> interfaceC21233l, InterfaceC21233l<Object, Unit> interfaceC21233l2) {
            this.f12001a = interfaceC21233l;
            this.f12002b = interfaceC21233l2;
        }

        @Override // p803oi.InterfaceC21233l
        public final C3569b invoke(C3579l c3579l) {
            long j10;
            C3579l c3579l2 = c3579l;
            synchronized (C3581n.f12048c) {
                j10 = C3581n.f12050e;
                C3581n.f12050e = ((long) 1) + j10;
            }
            return new C3569b(j10, c3579l2, this.f12001a, this.f12002b);
        }
    }

    /* JADX INFO: renamed from: M0.a$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC21233l<C3579l, C3573f> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC21233l<Object, Unit> f12003a;

        public b(InterfaceC21233l<Object, Unit> interfaceC21233l) {
            this.f12003a = interfaceC21233l;
        }

        @Override // p803oi.InterfaceC21233l
        public final C3573f invoke(C3579l c3579l) {
            long j10;
            C3579l c3579l2 = c3579l;
            synchronized (C3581n.f12048c) {
                j10 = C3581n.f12050e;
                C3581n.f12050e = ((long) 1) + j10;
            }
            return new C3573f(j10, c3579l2, this.f12003a);
        }
    }

    @Override // p253M0.C3569b
    /* JADX INFO: renamed from: C */
    public final C3569b mo5481C(InterfaceC21233l<Object, Unit> interfaceC21233l, InterfaceC21233l<Object, Unit> interfaceC21233l2) {
        return (C3569b) ((AbstractC3574g) C3581n.m5532e(new C0314f0(new a(interfaceC21233l, interfaceC21233l2), 2)));
    }

    @Override // p253M0.C3569b, p253M0.AbstractC3574g
    /* JADX INFO: renamed from: c */
    public final void mo5483c() {
        synchronized (C3581n.f12048c) {
            m5510o();
            Unit unit = Unit.f64582a;
        }
    }

    @Override // p253M0.C3569b, p253M0.AbstractC3574g
    /* JADX INFO: renamed from: k */
    public final void mo5490k() {
        C1865a.m3100p();
        throw null;
    }

    @Override // p253M0.C3569b, p253M0.AbstractC3574g
    /* JADX INFO: renamed from: l */
    public final void mo5491l() {
        C1865a.m3100p();
        throw null;
    }

    @Override // p253M0.C3569b, p253M0.AbstractC3574g
    /* JADX INFO: renamed from: m */
    public final void mo5492m() {
        C3581n.m5528a();
    }

    @Override // p253M0.C3569b, p253M0.AbstractC3574g
    /* JADX INFO: renamed from: u */
    public final AbstractC3574g mo5497u(InterfaceC21233l<Object, Unit> interfaceC21233l) {
        return (C3573f) ((AbstractC3574g) C3581n.m5532e(new C0314f0(new b(interfaceC21233l), 2)));
    }

    @Override // p253M0.C3569b
    /* JADX INFO: renamed from: w */
    public final AbstractC3576i mo5498w() {
        throw new IllegalStateException("Cannot apply the global snapshot directly. Call Snapshot.advanceGlobalSnapshot");
    }
}
