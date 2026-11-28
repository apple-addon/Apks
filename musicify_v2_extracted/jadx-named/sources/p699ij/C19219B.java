package p699ij;

import kotlin.jvm.internal.C19981l;
import p040Bi.C0428s;
import p106Ei.C1167u;
import p106Ei.InterfaceC1108D;
import p106Ei.InterfaceC1138e;
import p903uj.AbstractC23547H;
import p903uj.AbstractC23607z;
import p938wj.C24724l;
import p938wj.EnumC24723k;

/* JADX INFO: renamed from: ij.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C19219B extends AbstractC19238r {
    public C19219B(long j10) {
        super(Long.valueOf(j10));
    }

    @Override // p699ij.AbstractC19227g
    /* JADX INFO: renamed from: a */
    public final AbstractC23607z mo25599a(InterfaceC1108D module) {
        AbstractC23547H abstractC23547HMo1865m;
        C19981l.m26525g(module, "module");
        InterfaceC1138e interfaceC1138eM1964a = C1167u.m1964a(module, C0428s.a.f1503V);
        return (interfaceC1138eM1964a == null || (abstractC23547HMo1865m = interfaceC1138eM1964a.mo1865m()) == null) ? C24724l.m30716c(EnumC24723k.NOT_FOUND_UNSIGNED_TYPE, "ULong") : abstractC23547HMo1865m;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p699ij.AbstractC19227g
    public final String toString() {
        return ((Number) this.f61473a).longValue() + ".toULong()";
    }
}
