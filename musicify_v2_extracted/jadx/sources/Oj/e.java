package Oj;

import Nj.C;
import Nj.InterfaceC1688a0;
import Nj.K;
import Nj.M;
import Nj.P;
import Nj.Y;
import Uj.q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class e extends C implements P {
    public InterfaceC1688a0 h(long j10, Runnable runnable, p108ei.e eVar) {
        return M.f13573a.h(j10, runnable, eVar);
    }

    @Override // Nj.C
    public String toString() {
        e eVarZ0;
        String str;
        Xj.c cVar = Y.f13596a;
        e eVar = q.f22955a;
        if (this == eVar) {
            str = "Dispatchers.Main";
        } else {
            try {
                eVarZ0 = eVar.z0();
            } catch (UnsupportedOperationException unused) {
                eVarZ0 = null;
            }
            str = this == eVarZ0 ? "Dispatchers.Main.immediate" : null;
        }
        if (str != null) {
            return str;
        }
        return getClass().getSimpleName() + '@' + K.e(this);
    }

    @Override // Nj.C
    public C v0(int i10, String str) {
        G.b.f(i10);
        return this;
    }

    public abstract e z0();
}
