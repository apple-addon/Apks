package O0;

import K.C1569y;
import Nj.C1725t0;
import Nj.G;
import Nj.H;
import Nj.InterfaceC1721r0;
import Uj.C2505d;
import p173i1.C5049f;
import p291o1.AbstractC5558d0;
import p291o1.C5571k;
import p291o1.C5576m0;
import p291o1.InterfaceC5569j;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface i {

    /* JADX INFO: compiled from: MusicApp */
    public interface b extends i {
        @Override // O0.i
        default <R> R b(R r10, p<? super R, ? super b, ? extends R> pVar) {
            return pVar.invoke(r10, this);
        }

        @Override // O0.i
        default boolean l(p308oi.l<? super b, Boolean> lVar) {
            return lVar.invoke(this).booleanValue();
        }
    }

    <R> R b(R r10, p<? super R, ? super b, ? extends R> pVar);

    default i d1(i iVar) {
        return iVar == a.f14365a ? this : new f(this, iVar);
    }

    boolean l(p308oi.l<? super b, Boolean> lVar);

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class c implements InterfaceC5569j {

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        public boolean f14366H;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public C2505d f14368b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f14369c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public c f14371e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public c f14372f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public C5576m0 f14373g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public AbstractC5558d0 f14374h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public boolean f14375j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public boolean f14376k;
        public boolean l;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public boolean f14377x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public C5049f.a f14378y;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public c f14367a = this;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f14370d = -1;

        public final G f2() {
            C2505d c2505d = this.f14368b;
            if (c2505d != null) {
                return c2505d;
            }
            C2505d c2505dA = H.a(C5571k.h(this).getCoroutineContext().plus(new C1725t0((InterfaceC1721r0) C5571k.h(this).getCoroutineContext().get(InterfaceC1721r0.a.f13653a))));
            this.f14368b = c2505dA;
            return c2505dA;
        }

        @Override // p291o1.InterfaceC5569j
        public final c g() {
            return this.f14367a;
        }

        public boolean g2() {
            return !(this instanceof C1569y);
        }

        public void h2() {
            if (this.f14366H) {
                p234l1.a.b("node attached multiple times");
            }
            if (this.f14374h == null) {
                p234l1.a.b("attach invoked on a node without a coordinator");
            }
            this.f14366H = true;
            this.l = true;
        }

        public void i2() {
            if (!this.f14366H) {
                p234l1.a.b("Cannot detach a node that is not attached");
            }
            if (this.l) {
                p234l1.a.b("Must run runAttachLifecycle() before markAsDetached()");
            }
            if (this.f14377x) {
                p234l1.a.b("Must run runDetachLifecycle() before markAsDetached()");
            }
            this.f14366H = false;
            C2505d c2505d = this.f14368b;
            if (c2505d != null) {
                H.d(c2505d, new j("The Modifier.Node was detached", 2));
                this.f14368b = null;
            }
        }

        public void m2() {
            if (!this.f14366H) {
                p234l1.a.b("reset() called on an unattached node");
            }
            l2();
        }

        public void n2() {
            if (!this.f14366H) {
                p234l1.a.b("Must run markAsAttached() prior to runAttachLifecycle");
            }
            if (!this.l) {
                p234l1.a.b("Must run runAttachLifecycle() only once after markAsAttached()");
            }
            this.l = false;
            j2();
            this.f14377x = true;
        }

        public void o2() {
            if (!this.f14366H) {
                p234l1.a.b("node detached multiple times");
            }
            if (this.f14374h == null) {
                p234l1.a.b("detach invoked on a node without a coordinator");
            }
            if (!this.f14377x) {
                p234l1.a.b("Must run runDetachLifecycle() once after runAttachLifecycle() and before markAsDetached()");
            }
            this.f14377x = false;
            C5049f.a aVar = this.f14378y;
            if (aVar != null) {
                aVar.invoke();
            }
            k2();
        }

        public void p2(c cVar) {
            this.f14367a = cVar;
        }

        public void q2(AbstractC5558d0 abstractC5558d0) {
            this.f14374h = abstractC5558d0;
        }

        public void j2() {
        }

        public void k2() {
        }

        public void l2() {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ a f14365a = new a();

        @Override // O0.i
        public final boolean l(p308oi.l<? super b, Boolean> lVar) {
            return true;
        }

        public final String toString() {
            return "Modifier";
        }

        @Override // O0.i
        public final i d1(i iVar) {
            return iVar;
        }

        @Override // O0.i
        public final <R> R b(R r10, p<? super R, ? super b, ? extends R> pVar) {
            return r10;
        }
    }
}
