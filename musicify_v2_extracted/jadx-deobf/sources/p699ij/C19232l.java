package p699ij;

import kotlin.jvm.internal.C19981l;
import p040Bi.AbstractC0422m;
import p040Bi.EnumC0425p;
import p106Ei.InterfaceC1108D;
import p903uj.AbstractC23607z;

/* JADX INFO: renamed from: ij.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C19232l extends AbstractC19227g<Float> {
    public C19232l(float f10) {
        super(Float.valueOf(f10));
    }

    @Override // p699ij.AbstractC19227g
    /* JADX INFO: renamed from: a */
    public final AbstractC23607z mo25599a(InterfaceC1108D module) {
        C19981l.m26525g(module, "module");
        AbstractC0422m abstractC0422mMo1816j = module.mo1816j();
        abstractC0422mMo1816j.getClass();
        return abstractC0422mMo1816j.m787t(EnumC0425p.FLOAT);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p699ij.AbstractC19227g
    public final String toString() {
        return ((Number) this.f61473a).floatValue() + ".toFloat()";
    }
}
