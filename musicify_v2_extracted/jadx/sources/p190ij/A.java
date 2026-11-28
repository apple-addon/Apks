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
public final class A extends r {
    public A(int i10) {
        super(Integer.valueOf(i10));
    }

    @Override // p190ij.g
    public final AbstractC6333z a(D module) {
        H hM;
        l.g(module, "module");
        InterfaceC1072e interfaceC1072eA = C1087u.a(module, s.a.f1513U);
        return (interfaceC1072eA == null || (hM = interfaceC1072eA.m()) == null) ? wj.l.c(k.NOT_FOUND_UNSIGNED_TYPE, "UInt") : hM;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p190ij.g
    public final String toString() {
        return ((Number) this.f59905a).intValue() + ".toUInt()";
    }
}
