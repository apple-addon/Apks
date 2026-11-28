package p680hj;

import bi.C10085x;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;
import p040Bi.AbstractC0422m;
import p106Ei.InterfaceC1143g0;
import p106Ei.InterfaceC1144h;
import p903uj.AbstractC23607z;
import p903uj.EnumC23596p0;
import p903uj.InterfaceC23572d0;
import p918vj.C23849m;

/* JADX INFO: renamed from: hj.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18966c implements InterfaceC18965b {

    /* JADX INFO: renamed from: a */
    public final InterfaceC23572d0 f60819a;

    /* JADX INFO: renamed from: b */
    public C23849m f60820b;

    public C18966c(InterfaceC23572d0 projection) {
        C19981l.m26525g(projection, "projection");
        this.f60819a = projection;
        projection.mo29883c();
        EnumC23596p0 enumC23596p0 = EnumC23596p0.INVARIANT;
    }

    @Override // p903uj.InterfaceC23563Y
    /* JADX INFO: renamed from: b */
    public final Collection<AbstractC23607z> mo3337b() {
        InterfaceC23572d0 interfaceC23572d0 = this.f60819a;
        AbstractC23607z type = interfaceC23572d0.mo29883c() == EnumC23596p0.OUT_VARIANCE ? interfaceC23572d0.getType() : mo3338j().m784p();
        C19981l.m26522d(type);
        return C0354c.m568l(type);
    }

    @Override // p680hj.InterfaceC18965b
    /* JADX INFO: renamed from: c */
    public final InterfaceC23572d0 mo25159c() {
        return this.f60819a;
    }

    @Override // p903uj.InterfaceC23563Y
    /* JADX INFO: renamed from: d */
    public final /* bridge */ /* synthetic */ InterfaceC1144h mo1235d() {
        return null;
    }

    @Override // p903uj.InterfaceC23563Y
    /* JADX INFO: renamed from: e */
    public final boolean mo1236e() {
        return false;
    }

    @Override // p903uj.InterfaceC23563Y
    public final List<InterfaceC1143g0> getParameters() {
        return C10085x.f36819a;
    }

    @Override // p903uj.InterfaceC23563Y
    /* JADX INFO: renamed from: j */
    public final AbstractC0422m mo3338j() {
        AbstractC0422m abstractC0422mMo3338j = this.f60819a.getType().mo25157n0().mo3338j();
        C19981l.m26524f(abstractC0422mMo3338j, "getBuiltIns(...)");
        return abstractC0422mMo3338j;
    }

    public final String toString() {
        return "CapturedTypeConstructor(" + this.f60819a + ')';
    }
}
