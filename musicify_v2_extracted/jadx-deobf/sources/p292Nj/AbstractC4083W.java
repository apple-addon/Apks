package p292Nj;

import ai.C8541r;
import gi.AbstractC18775c;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p436Uj.C6868C;
import p436Uj.C6880g;
import p496Xj.AbstractRunnableC7862g;
import p625ei.InterfaceC18310e;

/* JADX INFO: renamed from: Nj.W */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC4083W<T> extends AbstractRunnableC7862g {

    /* JADX INFO: renamed from: c */
    public int f13766c;

    public AbstractC4083W(int i10) {
        this.f13766c = i10;
    }

    /* JADX INFO: renamed from: b */
    public abstract Continuation<T> mo6194b();

    /* JADX INFO: renamed from: e */
    public Throwable mo6195e(Object obj) {
        C4129u c4129u = obj instanceof C4129u ? (C4129u) obj : null;
        if (c4129u != null) {
            return c4129u.f13836a;
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    public final void m6197i(Throwable th2) {
        C4048E.m6138a(mo6194b().getContext(), new C4058J("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th2));
    }

    /* JADX INFO: renamed from: j */
    public abstract Object mo6198j();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            Continuation<T> continuationMo6194b = mo6194b();
            C19981l.m26523e(continuationMo6194b, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTask>");
            C6880g c6880g = (C6880g) continuationMo6194b;
            AbstractC18775c abstractC18775c = c6880g.f23220e;
            Object obj = c6880g.f23222g;
            InterfaceC18310e context = abstractC18775c.getContext();
            Object objM9239c = C6868C.m9239c(context, obj);
            InterfaceC4124r0 interfaceC4124r0 = null;
            C4080U0<?> c4080u0M6120c = objM9239c != C6868C.f23197a ? C4040A.m6120c(abstractC18775c, context, objM9239c) : null;
            try {
                InterfaceC18310e context2 = abstractC18775c.getContext();
                Object objMo6198j = mo6198j();
                Throwable thMo6195e = mo6195e(objMo6198j);
                if (thMo6195e == null) {
                    int i10 = this.f13766c;
                    boolean z10 = true;
                    if (i10 != 1 && i10 != 2) {
                        z10 = false;
                    }
                    if (z10) {
                        interfaceC4124r0 = (InterfaceC4124r0) context2.get(InterfaceC4124r0.a.f13827a);
                    }
                }
                if (interfaceC4124r0 != null && !interfaceC4124r0.isActive()) {
                    CancellationException cancellationExceptionMo6134i = interfaceC4124r0.mo6134i();
                    mo6193a(cancellationExceptionMo6134i);
                    abstractC18775c.resumeWith(C8541r.m11033a(cancellationExceptionMo6134i));
                } else if (thMo6195e != null) {
                    abstractC18775c.resumeWith(C8541r.m11033a(thMo6195e));
                } else {
                    abstractC18775c.resumeWith(mo6196h(objMo6198j));
                }
                Unit unit = Unit.f64582a;
            } finally {
                if (c4080u0M6120c == null || c4080u0M6120c.m6188D0()) {
                    C6868C.m9237a(context, objM9239c);
                }
            }
        } catch (C4079U e10) {
            C4048E.m6138a(mo6194b().getContext(), e10.f13762a);
        } catch (Throwable th2) {
            m6197i(th2);
        }
    }

    /* JADX INFO: renamed from: a */
    public void mo6193a(CancellationException cancellationException) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: h */
    public <T> T mo6196h(Object obj) {
        return obj;
    }
}
