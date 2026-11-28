package p456Vi;

import dj.C18165d;
import kotlin.jvm.internal.C19981l;
import p106Ei.InterfaceC1138e;
import p106Ei.InterfaceC1144h;
import p106Ei.InterfaceC1152l;
import p127Fi.InterfaceC1436b;
import p291Ni.C4016c;
import p291Ni.EnumC4015b;
import p354Qi.C4819i;
import p659gj.C18789h;
import p903uj.AbstractC23547H;
import p903uj.C23590m0;
import p938wj.C24721i;

/* JADX INFO: renamed from: Vi.a0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7247a0 extends AbstractC7252d<InterfaceC1436b> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC1152l f24610a;

    /* JADX INFO: renamed from: b */
    public final boolean f24611b;

    /* JADX INFO: renamed from: c */
    public final C4819i f24612c;

    /* JADX INFO: renamed from: d */
    public final EnumC4015b f24613d;

    /* JADX INFO: renamed from: e */
    public final boolean f24614e;

    public C7247a0(InterfaceC1152l interfaceC1152l, boolean z10, C4819i containerContext, EnumC4015b containerApplicabilityType, boolean z11) {
        C19981l.m26525g(containerContext, "containerContext");
        C19981l.m26525g(containerApplicabilityType, "containerApplicabilityType");
        this.f24610a = interfaceC1152l;
        this.f24611b = z10;
        this.f24612c = containerContext;
        this.f24613d = containerApplicabilityType;
        this.f24614e = z11;
    }

    /* JADX INFO: renamed from: e */
    public final C4016c m9710e() {
        return this.f24612c.f16106a.f16087q;
    }

    /* JADX INFO: renamed from: f */
    public final C18165d m9711f(AbstractC23547H abstractC23547H) {
        C24721i c24721i = C23590m0.f78821a;
        InterfaceC1144h interfaceC1144hMo1235d = abstractC23547H.mo25157n0().mo1235d();
        InterfaceC1138e interfaceC1138e = interfaceC1144hMo1235d instanceof InterfaceC1138e ? (InterfaceC1138e) interfaceC1144hMo1235d : null;
        if (interfaceC1138e != null) {
            return C18789h.m24931g(interfaceC1138e);
        }
        return null;
    }
}
