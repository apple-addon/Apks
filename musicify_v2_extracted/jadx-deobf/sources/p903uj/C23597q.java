package p903uj;

import kotlin.jvm.internal.C19981l;
import p127Fi.InterfaceC1441g;

/* JADX INFO: renamed from: uj.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23597q extends AbstractC23578g0 {

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ int f78829d = 0;

    /* JADX INFO: renamed from: b */
    public final AbstractC23578g0 f78830b;

    /* JADX INFO: renamed from: c */
    public final AbstractC23578g0 f78831c;

    public C23597q(AbstractC23578g0 abstractC23578g0, AbstractC23578g0 abstractC23578g1) {
        this.f78830b = abstractC23578g0;
        this.f78831c = abstractC23578g1;
    }

    @Override // p903uj.AbstractC23578g0
    /* JADX INFO: renamed from: a */
    public final boolean mo25160a() {
        return this.f78830b.mo25160a() || this.f78831c.mo25160a();
    }

    @Override // p903uj.AbstractC23578g0
    /* JADX INFO: renamed from: b */
    public final boolean mo25161b() {
        return this.f78830b.mo25161b() || this.f78831c.mo25161b();
    }

    @Override // p903uj.AbstractC23578g0
    /* JADX INFO: renamed from: c */
    public final InterfaceC1441g mo25162c(InterfaceC1441g annotations) {
        C19981l.m26525g(annotations, "annotations");
        return this.f78831c.mo25162c(this.f78830b.mo25162c(annotations));
    }

    @Override // p903uj.AbstractC23578g0
    /* JADX INFO: renamed from: d */
    public final InterfaceC23572d0 mo8487d(AbstractC23607z abstractC23607z) {
        InterfaceC23572d0 interfaceC23572d0Mo8487d = this.f78830b.mo8487d(abstractC23607z);
        return interfaceC23572d0Mo8487d == null ? this.f78831c.mo8487d(abstractC23607z) : interfaceC23572d0Mo8487d;
    }

    @Override // p903uj.AbstractC23578g0
    /* JADX INFO: renamed from: f */
    public final AbstractC23607z mo25164f(AbstractC23607z topLevelType, EnumC23596p0 position) {
        C19981l.m26525g(topLevelType, "topLevelType");
        C19981l.m26525g(position, "position");
        return this.f78831c.mo25164f(this.f78830b.mo25164f(topLevelType, position), position);
    }
}
