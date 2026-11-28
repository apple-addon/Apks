package p757m1;

import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import p295O1.C4287a;
import p361R4.C5017n;
import p457W.C7281C0;
import p786o1.C20956E;
import p803oi.InterfaceC21237p;
import p984z0.AbstractC25634x;

/* JADX INFO: renamed from: m1.M0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20483M0 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC20487O0 f66503a;

    /* JADX INFO: renamed from: b */
    public C20488P f66504b;

    /* JADX INFO: renamed from: c */
    public final e f66505c;

    /* JADX INFO: renamed from: d */
    public final c f66506d;

    /* JADX INFO: renamed from: e */
    public final d f66507e;

    /* JADX INFO: renamed from: m1.M0$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        /* JADX INFO: renamed from: a */
        boolean mo27030a();

        b apply();

        /* JADX INFO: renamed from: b */
        boolean mo27031b(C7281C0 c7281c0);

        void cancel();
    }

    /* JADX INFO: renamed from: m1.M0$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends AbstractC19983n implements InterfaceC21237p<C20956E, AbstractC25634x, Unit> {
        public c() {
            super(2);
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(C20956E c20956e, AbstractC25634x abstractC25634x) {
            C20483M0.this.m27029a().f66517b = abstractC25634x;
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: m1.M0$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends AbstractC19983n implements InterfaceC21237p<C20956E, InterfaceC21237p<? super InterfaceC20485N0, ? super C4287a, ? extends InterfaceC20510b0>, Unit> {
        public d() {
            super(2);
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(C20956E c20956e, InterfaceC21237p<? super InterfaceC20485N0, ? super C4287a, ? extends InterfaceC20510b0> interfaceC21237p) {
            C20488P c20488pM27029a = C20483M0.this.m27029a();
            c20956e.mo27584d(new C20493S(c20488pM27029a, interfaceC21237p, c20488pM27029a.f66515M));
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: m1.M0$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends AbstractC19983n implements InterfaceC21237p<C20956E, C20483M0, Unit> {
        public e() {
            super(2);
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(C20956E c20956e, C20483M0 c20483m0) {
            C20956E c20956e2 = c20956e;
            C20488P c20488p = c20956e2.f68167k0;
            C20483M0 c20483m1 = C20483M0.this;
            if (c20488p == null) {
                c20488p = new C20488P(c20956e2, c20483m1.f66503a);
                c20956e2.f68167k0 = c20488p;
            }
            c20483m1.f66504b = c20488p;
            c20483m1.m27029a().m27043i();
            C20488P c20488pM27029a = c20483m1.m27029a();
            InterfaceC20487O0 interfaceC20487O0 = c20488pM27029a.f66518c;
            InterfaceC20487O0 interfaceC20487O1 = c20483m1.f66503a;
            if (interfaceC20487O0 != interfaceC20487O1) {
                c20488pM27029a.f66518c = interfaceC20487O1;
                c20488pM27029a.m27044j(false);
                C20956E.m27553g0(c20488pM27029a.f66516a, false, 7);
            }
            return Unit.f64582a;
        }
    }

    public C20483M0(InterfaceC20487O0 interfaceC20487O0) {
        this.f66503a = interfaceC20487O0;
        this.f66505c = new e();
        this.f66506d = new c();
        this.f66507e = new d();
    }

    /* JADX INFO: renamed from: a */
    public final C20488P m27029a() {
        C20488P c20488p = this.f66504b;
        if (c20488p != null) {
            return c20488p;
        }
        throw new IllegalArgumentException("SubcomposeLayoutState is not attached to SubcomposeLayout");
    }

    public C20483M0() {
        this(C20528k0.f66637a);
    }

    /* JADX INFO: renamed from: m1.M0$b */
    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        /* JADX INFO: renamed from: a */
        default long mo27032a(int i10) {
            return 0L;
        }

        /* JADX INFO: renamed from: b */
        default int mo27033b() {
            return 0;
        }

        void dispose();

        /* JADX INFO: renamed from: c */
        default void mo27034c(C5017n c5017n) {
        }

        /* JADX INFO: renamed from: d */
        default void mo27035d(int i10, long j10) {
        }
    }
}
