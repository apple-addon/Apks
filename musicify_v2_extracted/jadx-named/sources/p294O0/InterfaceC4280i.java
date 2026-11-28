package p294O0;

import p212K.C3064y;
import p292Nj.C4054H;
import p292Nj.C4128t0;
import p292Nj.InterfaceC4052G;
import p292Nj.InterfaceC4124r0;
import p436Uj.C6877d;
import p683i1.C19063f;
import p741l1.C20115a;
import p786o1.AbstractC20995d0;
import p786o1.C21008k;
import p786o1.C21013m0;
import p786o1.InterfaceC21006j;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: O0.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC4280i {

    /* JADX INFO: renamed from: O0.i$b */
    /* JADX INFO: compiled from: MusicApp */
    public interface b extends InterfaceC4280i {
        @Override // p294O0.InterfaceC4280i
        /* JADX INFO: renamed from: b */
        default <R> R mo6431b(R r10, InterfaceC21237p<? super R, ? super b, ? extends R> interfaceC21237p) {
            return interfaceC21237p.invoke(r10, this);
        }

        @Override // p294O0.InterfaceC4280i
        /* JADX INFO: renamed from: l */
        default boolean mo6432l(InterfaceC21233l<? super b, Boolean> interfaceC21233l) {
            return interfaceC21233l.invoke(this).booleanValue();
        }
    }

    /* JADX INFO: renamed from: b */
    <R> R mo6431b(R r10, InterfaceC21237p<? super R, ? super b, ? extends R> interfaceC21237p);

    /* JADX INFO: renamed from: d1 */
    default InterfaceC4280i mo6436d1(InterfaceC4280i interfaceC4280i) {
        return interfaceC4280i == a.f14547a ? this : new C4277f(this, interfaceC4280i);
    }

    /* JADX INFO: renamed from: l */
    boolean mo6432l(InterfaceC21233l<? super b, Boolean> interfaceC21233l);

    /* JADX INFO: renamed from: O0.i$c */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class c implements InterfaceC21006j {

        /* JADX INFO: renamed from: H */
        public boolean f14548H;

        /* JADX INFO: renamed from: b */
        public C6877d f14550b;

        /* JADX INFO: renamed from: c */
        public int f14551c;

        /* JADX INFO: renamed from: e */
        public c f14553e;

        /* JADX INFO: renamed from: f */
        public c f14554f;

        /* JADX INFO: renamed from: g */
        public C21013m0 f14555g;

        /* JADX INFO: renamed from: h */
        public AbstractC20995d0 f14556h;

        /* JADX INFO: renamed from: j */
        public boolean f14557j;

        /* JADX INFO: renamed from: k */
        public boolean f14558k;

        /* JADX INFO: renamed from: l */
        public boolean f14559l;

        /* JADX INFO: renamed from: x */
        public boolean f14560x;

        /* JADX INFO: renamed from: y */
        public C19063f.a f14561y;

        /* JADX INFO: renamed from: a */
        public c f14549a = this;

        /* JADX INFO: renamed from: d */
        public int f14552d = -1;

        /* JADX INFO: renamed from: f2 */
        public final InterfaceC4052G m6437f2() {
            C6877d c6877d = this.f14550b;
            if (c6877d != null) {
                return c6877d;
            }
            C6877d c6877dM6142a = C4054H.m6142a(C21008k.m27771h(this).getCoroutineContext().plus(new C4128t0((InterfaceC4124r0) C21008k.m27771h(this).getCoroutineContext().get(InterfaceC4124r0.a.f13827a))));
            this.f14550b = c6877dM6142a;
            return c6877dM6142a;
        }

        @Override // p786o1.InterfaceC21006j
        /* JADX INFO: renamed from: g */
        public final c mo6438g() {
            return this.f14549a;
        }

        /* JADX INFO: renamed from: g2 */
        public boolean mo4788g2() {
            return !(this instanceof C3064y);
        }

        /* JADX INFO: renamed from: h2 */
        public void mo6439h2() {
            if (this.f14548H) {
                C20115a.m26657b("node attached multiple times");
            }
            if (this.f14556h == null) {
                C20115a.m26657b("attach invoked on a node without a coordinator");
            }
            this.f14548H = true;
            this.f14559l = true;
        }

        /* JADX INFO: renamed from: i2 */
        public void mo6440i2() {
            if (!this.f14548H) {
                C20115a.m26657b("Cannot detach a node that is not attached");
            }
            if (this.f14559l) {
                C20115a.m26657b("Must run runAttachLifecycle() before markAsDetached()");
            }
            if (this.f14560x) {
                C20115a.m26657b("Must run runDetachLifecycle() before markAsDetached()");
            }
            this.f14548H = false;
            C6877d c6877d = this.f14550b;
            if (c6877d != null) {
                C4054H.m6145d(c6877d, new C4281j("The Modifier.Node was detached", 2));
                this.f14550b = null;
            }
        }

        /* JADX INFO: renamed from: m2 */
        public void mo6441m2() {
            if (!this.f14548H) {
                C20115a.m26657b("reset() called on an unattached node");
            }
            mo3015l2();
        }

        /* JADX INFO: renamed from: n2 */
        public void mo6442n2() {
            if (!this.f14548H) {
                C20115a.m26657b("Must run markAsAttached() prior to runAttachLifecycle");
            }
            if (!this.f14559l) {
                C20115a.m26657b("Must run runAttachLifecycle() only once after markAsAttached()");
            }
            this.f14559l = false;
            mo2987j2();
            this.f14560x = true;
        }

        /* JADX INFO: renamed from: o2 */
        public void mo6443o2() {
            if (!this.f14548H) {
                C20115a.m26657b("node detached multiple times");
            }
            if (this.f14556h == null) {
                C20115a.m26657b("detach invoked on a node without a coordinator");
            }
            if (!this.f14560x) {
                C20115a.m26657b("Must run runDetachLifecycle() once after runAttachLifecycle() and before markAsDetached()");
            }
            this.f14560x = false;
            C19063f.a aVar = this.f14561y;
            if (aVar != null) {
                aVar.invoke();
            }
            mo4791k2();
        }

        /* JADX INFO: renamed from: p2 */
        public void mo6444p2(c cVar) {
            this.f14549a = cVar;
        }

        /* JADX INFO: renamed from: q2 */
        public void mo6445q2(AbstractC20995d0 abstractC20995d0) {
            this.f14556h = abstractC20995d0;
        }

        /* JADX INFO: renamed from: j2 */
        public void mo2987j2() {
        }

        /* JADX INFO: renamed from: k2 */
        public void mo4791k2() {
        }

        /* JADX INFO: renamed from: l2 */
        public void mo3015l2() {
        }
    }

    /* JADX INFO: renamed from: O0.i$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC4280i {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ a f14547a = new a();

        @Override // p294O0.InterfaceC4280i
        /* JADX INFO: renamed from: l */
        public final boolean mo6432l(InterfaceC21233l<? super b, Boolean> interfaceC21233l) {
            return true;
        }

        public final String toString() {
            return "Modifier";
        }

        @Override // p294O0.InterfaceC4280i
        /* JADX INFO: renamed from: d1 */
        public final InterfaceC4280i mo6436d1(InterfaceC4280i interfaceC4280i) {
            return interfaceC4280i;
        }

        @Override // p294O0.InterfaceC4280i
        /* JADX INFO: renamed from: b */
        public final <R> R mo6431b(R r10, InterfaceC21237p<? super R, ? super b, ? extends R> interfaceC21237p) {
            return r10;
        }
    }
}
