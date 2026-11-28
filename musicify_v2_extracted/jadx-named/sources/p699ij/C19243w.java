package p699ij;

import kotlin.jvm.internal.C19981l;
import p040Bi.AbstractC0422m;
import p040Bi.EnumC0425p;
import p106Ei.InterfaceC1108D;
import p903uj.AbstractC23607z;

/* JADX INFO: renamed from: ij.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C19243w extends AbstractC19238r {
    public C19243w(short s10) {
        super(Short.valueOf(s10));
    }

    @Override // p699ij.AbstractC19227g
    /* JADX INFO: renamed from: a */
    public final AbstractC23607z mo25599a(InterfaceC1108D module) {
        C19981l.m26525g(module, "module");
        AbstractC0422m abstractC0422mMo1816j = module.mo1816j();
        abstractC0422mMo1816j.getClass();
        return abstractC0422mMo1816j.m787t(EnumC0425p.SHORT);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p699ij.AbstractC19227g
    public final String toString() {
        return ((Number) this.f61473a).intValue() + ".toShort()";
    }
}
