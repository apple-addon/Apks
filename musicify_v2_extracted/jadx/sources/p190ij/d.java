package p190ij;

import Bi.m;
import Bi.p;
import Ei.D;
import kotlin.jvm.internal.l;
import p426uj.AbstractC6333z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends r {
    public d(byte b10) {
        super(Byte.valueOf(b10));
    }

    @Override // p190ij.g
    public final AbstractC6333z a(D module) {
        l.g(module, "module");
        m mVarJ = module.j();
        mVarJ.getClass();
        return mVarJ.t(p.BYTE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p190ij.g
    public final String toString() {
        return ((Number) this.f59905a).intValue() + ".toByte()";
    }
}
