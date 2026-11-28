package p436Uj;

import ai.C8540q;
import gi.AbstractC18775c;
import gi.InterfaceC18776d;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.AbstractC4044C;
import p292Nj.AbstractC4083W;
import p292Nj.AbstractC4098e0;
import p292Nj.C4060K;
import p292Nj.C4067N0;
import p292Nj.C4129u;
import p625ei.InterfaceC18310e;

/* JADX INFO: renamed from: Uj.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6880g<T> extends AbstractC4083W<T> implements InterfaceC18776d, Continuation<T> {

    /* JADX INFO: renamed from: h */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f23218h = AtomicReferenceFieldUpdater.newUpdater(C6880g.class, Object.class, "_reusableCancellableContinuation$volatile");
    private volatile /* synthetic */ Object _reusableCancellableContinuation$volatile;

    /* JADX INFO: renamed from: d */
    public final AbstractC4044C f23219d;

    /* JADX INFO: renamed from: e */
    public final AbstractC18775c f23220e;

    /* JADX INFO: renamed from: f */
    public Object f23221f;

    /* JADX INFO: renamed from: g */
    public final Object f23222g;

    public C6880g(AbstractC4044C abstractC4044C, AbstractC18775c abstractC18775c) {
        super(-1);
        this.f23219d = abstractC4044C;
        this.f23220e = abstractC18775c;
        this.f23221f = C6881h.f23223a;
        this.f23222g = C6868C.m9238b(abstractC18775c.getContext());
    }

    @Override // gi.InterfaceC18776d
    public final InterfaceC18776d getCallerFrame() {
        AbstractC18775c abstractC18775c = this.f23220e;
        if (abstractC18775c != null) {
            return abstractC18775c;
        }
        return null;
    }

    @Override // kotlin.coroutines.Continuation
    public final InterfaceC18310e getContext() {
        return this.f23220e.getContext();
    }

    @Override // p292Nj.AbstractC4083W
    /* JADX INFO: renamed from: j */
    public final Object mo6198j() {
        Object obj = this.f23221f;
        this.f23221f = C6881h.f23223a;
        return obj;
    }

    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(Object obj) {
        Throwable thM11032a = C8540q.m11032a(obj);
        Object c4129u = thM11032a == null ? obj : new C4129u(thM11032a, false);
        AbstractC18775c abstractC18775c = this.f23220e;
        InterfaceC18310e context = abstractC18775c.getContext();
        AbstractC4044C abstractC4044C = this.f23219d;
        if (C6881h.m9251c(abstractC4044C, context)) {
            this.f23221f = c4129u;
            this.f13766c = 0;
            C6881h.m9250b(abstractC4044C, abstractC18775c.getContext(), this);
            return;
        }
        AbstractC4098e0 abstractC4098e0M6172a = C4067N0.m6172a();
        if (abstractC4098e0M6172a.f13791b >= 4294967296L) {
            this.f23221f = c4129u;
            this.f13766c = 0;
            abstractC4098e0M6172a.m6208A0(this);
            return;
        }
        abstractC4098e0M6172a.m6209D0(true);
        try {
            InterfaceC18310e context2 = abstractC18775c.getContext();
            Object objM9239c = C6868C.m9239c(context2, this.f23222g);
            try {
                abstractC18775c.resumeWith(obj);
                Unit unit = Unit.f64582a;
                C6868C.m9237a(context2, objM9239c);
                while (abstractC4098e0M6172a.m6211M0()) {
                }
            } catch (Throwable th2) {
                C6868C.m9237a(context2, objM9239c);
                throw th2;
            }
        } catch (Throwable th3) {
            try {
                m6197i(th3);
            } finally {
                abstractC4098e0M6172a.m6212z0(true);
            }
        }
    }

    public final String toString() {
        return "DispatchedContinuation[" + this.f23219d + ", " + C4060K.m6160l(this.f23220e) + ']';
    }

    @Override // p292Nj.AbstractC4083W
    /* JADX INFO: renamed from: b */
    public final Continuation<T> mo6194b() {
        return this;
    }
}
