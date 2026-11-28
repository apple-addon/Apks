package p252m1;

import M0.g;
import W.C0;
import kotlin.Unit;
import p291o1.E;
import p308oi.l;
import p506z0.F0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class V implements M0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ P f64928a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f64929b;

    public V(P p8, Object obj) {
        this.f64928a = p8;
        this.f64929b = obj;
    }

    @Override // m1.M0.a
    public final boolean a() {
        F0 f10;
        P.b bVarC = c();
        if (bVarC == null || (f10 = bVarC.f64885f) == null) {
            return true;
        }
        return f10.a();
    }

    @Override // m1.M0.a
    public final M0.b apply() {
        P.b bVarC = c();
        P p8 = this.f64928a;
        if (bVarC != null) {
            p8.c(bVarC, false);
        }
        return p8.f(this.f64929b);
    }

    @Override // m1.M0.a
    public final boolean b(C0 c10) {
        P.b bVarC = c();
        F0 f10 = bVarC != null ? bVarC.f64885f : null;
        if (f10 == null || f10.a()) {
            return true;
        }
        P p8 = this.f64928a;
        g gVarA = g.a.a();
        l<Object, Unit> lVarE = gVarA != null ? gVarA.e() : null;
        g gVarB = g.a.b(gVarA);
        try {
            E e10 = p8.f64866a;
            e10.f66471T = true;
            try {
                boolean zB = f10.b(c10);
                e10.f66471T = false;
                g.a.d(gVarA, gVarB, lVarE);
                return zB;
            } catch (Throwable th2) {
                bVarC.getClass();
                throw th2;
            }
        } catch (Throwable th3) {
            g.a.d(gVarA, gVarB, lVarE);
            throw th3;
        }
    }

    public final P.b c() {
        P p8 = this.f64928a;
        E eD = p8.f64875k.d(this.f64929b);
        if (eD != null) {
            return p8.f64871f.d(eD);
        }
        return null;
    }

    @Override // m1.M0.a
    public final void cancel() {
        P.b bVarC = c();
        if ((bVarC != null ? bVarC.f64885f : null) != null) {
            P.b(this.f64928a, this.f64929b);
        }
    }
}
