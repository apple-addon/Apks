package p170hj;

import Ei.InterfaceC1075h;
import Fi.g;
import Ij.b;
import kotlin.jvm.internal.l;
import p426uj.AbstractC6333z;
import p426uj.d0;
import p426uj.g0;
import p426uj.p0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends g0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g0 f59260b;

    public d(g0 g0Var) {
        this.f59260b = g0Var;
    }

    @Override // p426uj.g0
    public final boolean a() {
        return this.f59260b.a();
    }

    @Override // p426uj.g0
    public final boolean b() {
        return true;
    }

    @Override // p426uj.g0
    public final g c(g annotations) {
        l.g(annotations, "annotations");
        return this.f59260b.c(annotations);
    }

    @Override // p426uj.g0
    public final d0 d(AbstractC6333z abstractC6333z) {
        d0 d0VarD = this.f59260b.d(abstractC6333z);
        if (d0VarD == null) {
            return null;
        }
        InterfaceC1075h interfaceC1075hD = abstractC6333z.n0().d();
        return b.e(d0VarD, interfaceC1075hD instanceof Ei.g0 ? (Ei.g0) interfaceC1075hD : null);
    }

    @Override // p426uj.g0
    public final boolean e() {
        return this.f59260b.e();
    }

    @Override // p426uj.g0
    public final AbstractC6333z f(AbstractC6333z topLevelType, p0 position) {
        l.g(topLevelType, "topLevelType");
        l.g(position, "position");
        return this.f59260b.f(topLevelType, position);
    }
}
