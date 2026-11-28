package p903uj;

import ai.C8535l;
import ai.EnumC8536m;
import kotlin.jvm.internal.C19981l;
import p106Ei.InterfaceC1143g0;
import p918vj.AbstractC23843g;

/* JADX INFO: renamed from: uj.O */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23554O extends AbstractC23574e0 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC1143g0 f78768a;

    /* JADX INFO: renamed from: b */
    public final Object f78769b;

    public C23554O(InterfaceC1143g0 typeParameter) {
        C19981l.m26525g(typeParameter, "typeParameter");
        this.f78768a = typeParameter;
        this.f78769b = C8535l.m11030a(EnumC8536m.PUBLICATION, new C23553N(this));
    }

    @Override // p903uj.InterfaceC23572d0
    /* JADX INFO: renamed from: a */
    public final InterfaceC23572d0 mo29881a(AbstractC23843g kotlinTypeRefiner) {
        C19981l.m26525g(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this;
    }

    @Override // p903uj.InterfaceC23572d0
    /* JADX INFO: renamed from: b */
    public final boolean mo29882b() {
        return true;
    }

    @Override // p903uj.InterfaceC23572d0
    /* JADX INFO: renamed from: c */
    public final EnumC23596p0 mo29883c() {
        return EnumC23596p0.OUT_VARIANCE;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
    @Override // p903uj.InterfaceC23572d0
    public final AbstractC23607z getType() {
        return (AbstractC23607z) this.f78769b.getValue();
    }
}
