package p292Nj;

import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p104Eg.C1097b;
import p436Uj.C6868C;
import p436Uj.C6894u;
import p625ei.InterfaceC18309d;
import p625ei.InterfaceC18310e;

/* JADX INFO: renamed from: Nj.U0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4080U0<T> extends C6894u<T> {

    /* JADX INFO: renamed from: e */
    public final ThreadLocal<Pair<InterfaceC18310e, Object>> f13763e;
    private volatile boolean threadLocalIsSet;

    /* JADX WARN: Illegal instructions before constructor call */
    public C4080U0(Continuation continuation, InterfaceC18310e interfaceC18310e) {
        C4082V0 c4082v0 = C4082V0.f13765a;
        super(continuation, interfaceC18310e.get(c4082v0) == null ? interfaceC18310e.plus(c4082v0) : interfaceC18310e);
        this.f13763e = new ThreadLocal<>();
        if (continuation.getContext().get(InterfaceC18309d.a.f58861a) instanceof AbstractC4044C) {
            return;
        }
        Object objM9239c = C6868C.m9239c(interfaceC18310e, null);
        C6868C.m9237a(interfaceC18310e, objM9239c);
        m6190F0(interfaceC18310e, objM9239c);
    }

    @Override // p436Uj.C6894u
    /* JADX INFO: renamed from: C0 */
    public final void mo6187C0() {
        m6189E0();
    }

    /* JADX INFO: renamed from: D0 */
    public final boolean m6188D0() {
        boolean z10 = this.threadLocalIsSet && this.f13763e.get() == null;
        this.f13763e.remove();
        return !z10;
    }

    /* JADX INFO: renamed from: E0 */
    public final void m6189E0() {
        if (this.threadLocalIsSet) {
            Pair<InterfaceC18310e, Object> pair = this.f13763e.get();
            if (pair != null) {
                C6868C.m9237a(pair.component1(), pair.component2());
            }
            this.f13763e.remove();
        }
    }

    /* JADX INFO: renamed from: F0 */
    public final void m6190F0(InterfaceC18310e interfaceC18310e, Object obj) {
        this.threadLocalIsSet = true;
        this.f13763e.set(new Pair<>(interfaceC18310e, obj));
    }

    @Override // p436Uj.C6894u, p292Nj.C4136x0
    /* JADX INFO: renamed from: M */
    public final void mo6191M(Object obj) {
        m6189E0();
        Object objM1806f = C1097b.m1806f(obj);
        Continuation<T> continuation = this.f23252d;
        InterfaceC18310e context = continuation.getContext();
        Object objM9239c = C6868C.m9239c(context, null);
        C4080U0<?> c4080u0M6120c = objM9239c != C6868C.f23197a ? C4040A.m6120c(continuation, context, objM9239c) : null;
        try {
            continuation.resumeWith(objM1806f);
            Unit unit = Unit.f64582a;
        } finally {
            if (c4080u0M6120c == null || c4080u0M6120c.m6188D0()) {
                C6868C.m9237a(context, objM9239c);
            }
        }
    }
}
