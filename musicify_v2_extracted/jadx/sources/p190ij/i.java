package p190ij;

import Bi.m;
import Bi.p;
import Ei.D;
import kotlin.jvm.internal.l;
import p426uj.AbstractC6333z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class i extends g<Double> {
    public i(double d10) {
        super(Double.valueOf(d10));
    }

    @Override // p190ij.g
    public final AbstractC6333z a(D module) {
        l.g(module, "module");
        m mVarJ = module.j();
        mVarJ.getClass();
        return mVarJ.t(p.DOUBLE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p190ij.g
    public final String toString() {
        return ((Number) this.f59905a).doubleValue() + ".toDouble()";
    }
}
