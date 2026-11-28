package Vi;

import Ei.InterfaceC1072e;
import Ei.InterfaceC1075h;
import Ei.InterfaceC1079l;
import Ni.C1677c;
import Ni.EnumC1676b;
import p426uj.m0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a0 extends AbstractC2607d<Fi.b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC1079l f24291a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f24292b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Qi.i f24293c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final EnumC1676b f24294d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f24295e;

    public a0(InterfaceC1079l interfaceC1079l, boolean z10, Qi.i containerContext, EnumC1676b containerApplicabilityType, boolean z11) {
        kotlin.jvm.internal.l.g(containerContext, "containerContext");
        kotlin.jvm.internal.l.g(containerApplicabilityType, "containerApplicabilityType");
        this.f24291a = interfaceC1079l;
        this.f24292b = z10;
        this.f24293c = containerContext;
        this.f24294d = containerApplicabilityType;
        this.f24295e = z11;
    }

    public final C1677c e() {
        return this.f24293c.f15907a.f15889q;
    }

    public final p087dj.d f(p426uj.H h3) {
        wj.i iVar = m0.f77065a;
        InterfaceC1075h interfaceC1075hD = h3.n0().d();
        InterfaceC1072e interfaceC1072e = interfaceC1075hD instanceof InterfaceC1072e ? (InterfaceC1072e) interfaceC1075hD : null;
        if (interfaceC1072e != null) {
            return p151gj.h.g(interfaceC1072e);
        }
        return null;
    }
}
