package p903uj;

import kotlin.jvm.internal.C19981l;
import p040Bi.AbstractC0422m;
import p918vj.AbstractC23843g;

/* JADX INFO: renamed from: uj.M */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23552M extends AbstractC23574e0 {

    /* JADX INFO: renamed from: a */
    public final AbstractC23547H f78766a;

    public C23552M(AbstractC0422m kotlinBuiltIns) {
        C19981l.m26525g(kotlinBuiltIns, "kotlinBuiltIns");
        AbstractC23547H abstractC23547HM784p = kotlinBuiltIns.m784p();
        C19981l.m26524f(abstractC23547HM784p, "getNullableAnyType(...)");
        this.f78766a = abstractC23547HM784p;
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

    @Override // p903uj.InterfaceC23572d0
    public final AbstractC23607z getType() {
        return this.f78766a;
    }
}
