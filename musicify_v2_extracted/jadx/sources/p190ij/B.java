package p190ij;

import Bi.s;
import Ei.C1087u;
import Ei.D;
import Ei.InterfaceC1072e;
import kotlin.jvm.internal.l;
import p426uj.AbstractC6333z;
import p426uj.H;
import wj.k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class B extends r {
    public B(long j10) {
        super(Long.valueOf(j10));
    }

    @Override // p190ij.g
    public final AbstractC6333z a(D module) {
        H hM;
        l.g(module, "module");
        InterfaceC1072e interfaceC1072eA = C1087u.a(module, s.a.f1514V);
        return (interfaceC1072eA == null || (hM = interfaceC1072eA.m()) == null) ? wj.l.c(k.NOT_FOUND_UNSIGNED_TYPE, "ULong") : hM;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p190ij.g
    public final String toString() {
        return ((Number) this.f59905a).longValue() + ".toULong()";
    }
}
