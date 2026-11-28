package Nj;

import Uj.C2509h;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: Nj.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC1687a<T> extends C1733x0 implements Continuation<T>, G {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p108ei.e f13599c;

    public AbstractC1687a(p108ei.e eVar, boolean z10) {
        super(z10);
        j0((InterfaceC1721r0) eVar.get(InterfaceC1721r0.a.f13653a));
        this.f13599c = eVar.plus(this);
    }

    public final void B0(I i10, AbstractC1687a abstractC1687a, p308oi.p pVar) {
        Object objInvoke;
        i10.getClass();
        int i11 = I.a.f13567a[i10.ordinal()];
        if (i11 == 1) {
            try {
                C2509h.a(Unit.f62964a, com.apple.android.music.library3.W.c(com.apple.android.music.library3.W.b(abstractC1687a, this, pVar)));
                return;
            } catch (Throwable th2) {
                th = th2;
                if (th instanceof U) {
                    th = ((U) th).f13588a;
                }
                resumeWith(p020ai.r.a(th));
                throw th;
            }
        }
        if (i11 == 2) {
            kotlin.jvm.internal.l.g(pVar, "<this>");
            com.apple.android.music.library3.W.c(com.apple.android.music.library3.W.b(abstractC1687a, this, pVar)).resumeWith(Unit.f62964a);
            return;
        }
        if (i11 != 3) {
            if (i11 != 4) {
                throw new p020ai.n();
            }
            return;
        }
        try {
            p108ei.e eVar = this.f13599c;
            Object objC = Uj.C.c(eVar, null);
            try {
                if (pVar instanceof p150gi.a) {
                    kotlin.jvm.internal.J.d(2, pVar);
                    objInvoke = pVar.invoke(abstractC1687a, this);
                } else {
                    objInvoke = com.apple.android.music.library3.W.e(pVar, abstractC1687a, this);
                }
                Uj.C.a(eVar, objC);
                if (objInvoke != p129fi.a.COROUTINE_SUSPENDED) {
                    resumeWith(objInvoke);
                }
            } catch (Throwable th3) {
                Uj.C.a(eVar, objC);
                throw th3;
            }
        } catch (Throwable th4) {
            th = th4;
            if (th instanceof U) {
                th = ((U) th).f13588a;
            }
            resumeWith(p020ai.r.a(th));
        }
    }

    @Override // Nj.C1733x0
    public final String T() {
        return getClass().getSimpleName().concat(" was cancelled");
    }

    @Override // kotlin.coroutines.Continuation
    public final p108ei.e getContext() {
        return this.f13599c;
    }

    @Override // Nj.G
    public final p108ei.e getCoroutineContext() {
        return this.f13599c;
    }

    @Override // Nj.C1733x0
    public final void i0(C1728v c1728v) {
        E.a(this.f13599c, c1728v);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // Nj.C1733x0
    public final void r0(Object obj) {
        if (!(obj instanceof C1726u)) {
            A0(obj);
        } else {
            C1726u c1726u = (C1726u) obj;
            z0(c1726u.f13662a, C1726u.f13661b.get(c1726u) == 1);
        }
    }

    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(Object obj) {
        Throwable thA = p020ai.q.a(obj);
        if (thA != null) {
            obj = new C1726u(thA, false);
        }
        Object objN0 = n0(obj);
        if (objN0 == y0.f13680b) {
            return;
        }
        M(objN0);
    }

    public void A0(T t9) {
    }

    public void z0(Throwable th2, boolean z10) {
    }
}
