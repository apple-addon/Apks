package p292Nj;

import ai.C8537n;
import ai.C8540q;
import ai.C8541r;
import com.apple.android.music.library3.C12957W;
import fi.EnumC18475a;
import gi.AbstractC18773a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19968J;
import kotlin.jvm.internal.C19981l;
import p436Uj.C6868C;
import p436Uj.C6881h;
import p625ei.InterfaceC18310e;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: Nj.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC4089a<T> extends C4136x0 implements Continuation<T>, InterfaceC4052G {

    /* JADX INFO: renamed from: c */
    public final InterfaceC18310e f13773c;

    public AbstractC4089a(InterfaceC18310e interfaceC18310e, boolean z10) {
        super(z10);
        m6289j0((InterfaceC4124r0) interfaceC18310e.get(InterfaceC4124r0.a.f13827a));
        this.f13773c = interfaceC18310e.plus(this);
    }

    /* JADX INFO: renamed from: B0 */
    public final void m6201B0(EnumC4056I enumC4056I, AbstractC4089a abstractC4089a, InterfaceC21237p interfaceC21237p) {
        Object objInvoke;
        enumC4056I.getClass();
        int i10 = EnumC4056I.a.f13741a[enumC4056I.ordinal()];
        if (i10 == 1) {
            try {
                C6881h.m9249a(Unit.f64582a, C12957W.m16698c(C12957W.m16697b(abstractC4089a, this, interfaceC21237p)));
                return;
            } catch (Throwable th2) {
                th = th2;
                if (th instanceof C4079U) {
                    th = ((C4079U) th).f13762a;
                }
                resumeWith(C8541r.m11033a(th));
                throw th;
            }
        }
        if (i10 == 2) {
            C19981l.m26525g(interfaceC21237p, "<this>");
            C12957W.m16698c(C12957W.m16697b(abstractC4089a, this, interfaceC21237p)).resumeWith(Unit.f64582a);
            return;
        }
        if (i10 != 3) {
            if (i10 != 4) {
                throw new C8537n();
            }
            return;
        }
        try {
            InterfaceC18310e interfaceC18310e = this.f13773c;
            Object objM9239c = C6868C.m9239c(interfaceC18310e, null);
            try {
                if (interfaceC21237p instanceof AbstractC18773a) {
                    C19968J.m26506d(2, interfaceC21237p);
                    objInvoke = interfaceC21237p.invoke(abstractC4089a, this);
                } else {
                    objInvoke = C12957W.m16700e(interfaceC21237p, abstractC4089a, this);
                }
                C6868C.m9237a(interfaceC18310e, objM9239c);
                if (objInvoke != EnumC18475a.COROUTINE_SUSPENDED) {
                    resumeWith(objInvoke);
                }
            } catch (Throwable th3) {
                C6868C.m9237a(interfaceC18310e, objM9239c);
                throw th3;
            }
        } catch (Throwable th4) {
            th = th4;
            if (th instanceof C4079U) {
                th = ((C4079U) th).f13762a;
            }
            resumeWith(C8541r.m11033a(th));
        }
    }

    @Override // p292Nj.C4136x0
    /* JADX INFO: renamed from: T */
    public final String mo6202T() {
        return getClass().getSimpleName().concat(" was cancelled");
    }

    @Override // kotlin.coroutines.Continuation
    public final InterfaceC18310e getContext() {
        return this.f13773c;
    }

    @Override // p292Nj.InterfaceC4052G
    public final InterfaceC18310e getCoroutineContext() {
        return this.f13773c;
    }

    @Override // p292Nj.C4136x0
    /* JADX INFO: renamed from: i0 */
    public final void mo6203i0(C4131v c4131v) {
        C4048E.m6138a(this.f13773c, c4131v);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p292Nj.C4136x0
    /* JADX INFO: renamed from: r0 */
    public final void mo6204r0(Object obj) {
        if (!(obj instanceof C4129u)) {
            mo6200A0(obj);
        } else {
            C4129u c4129u = (C4129u) obj;
            mo6205z0(c4129u.f13836a, C4129u.f13835b.get(c4129u) == 1);
        }
    }

    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(Object obj) {
        Throwable thM11032a = C8540q.m11032a(obj);
        if (thM11032a != null) {
            obj = new C4129u(thM11032a, false);
        }
        Object objM6293n0 = m6293n0(obj);
        if (objM6293n0 == C4138y0.f13854b) {
            return;
        }
        mo6191M(objM6293n0);
    }

    /* JADX INFO: renamed from: A0 */
    public void mo6200A0(T t9) {
    }

    /* JADX INFO: renamed from: z0 */
    public void mo6205z0(Throwable th2, boolean z10) {
    }
}
