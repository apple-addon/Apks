package S;

import android.view.View;
import java.util.WeakHashMap;
import p291o1.C5573l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j1 extends C2077l0 {

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public p308oi.l<? super w1, ? extends t1> f18790T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public w1 f18791U;

    public j1() {
        throw null;
    }

    @Override // S.AbstractC2067h0, O0.i.c
    public final void j2() {
        View viewA = C5573l.a(this);
        WeakHashMap<View, w1> weakHashMap = w1.f18866x;
        w1 w1VarD = w1.a.d(viewA);
        w1VarD.a(viewA);
        t1 t1VarInvoke = this.f18790T.invoke(w1VarD);
        if (!kotlin.jvm.internal.l.c(t1VarInvoke, this.f18803Q)) {
            this.f18803Q = t1VarInvoke;
            s2();
        }
        this.f18791U = w1VarD;
        super.j2();
    }

    @Override // S.AbstractC2067h0, O0.i.c
    public final void k2() {
        View viewA = C5573l.a(this);
        w1 w1Var = this.f18791U;
        if (w1Var != null) {
            int i10 = w1Var.f18887v - 1;
            w1Var.f18887v = i10;
            if (i10 == 0) {
                WeakHashMap<View, p468x2.Q> weakHashMap = p468x2.E.f82782a;
                x2.E.d.m(viewA, null);
                viewA.setWindowInsetsAnimationCallback(null);
                viewA.removeOnAttachStateChangeListener(w1Var.w);
            }
        }
        super.k2();
    }
}
