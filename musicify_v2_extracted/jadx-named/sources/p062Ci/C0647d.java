package p062Ci;

import bi.C10085x;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;
import p106Ei.InterfaceC1168v;
import p168Hi.AbstractC2008d;
import p782nj.AbstractC20892g;

/* JADX INFO: renamed from: Ci.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0647d extends AbstractC20892g {
    @Override // p782nj.AbstractC20892g
    /* JADX INFO: renamed from: h */
    public final List<InterfaceC1168v> mo1240h() {
        AbstractC2008d abstractC2008d = this.f67786b;
        C19981l.m26523e(abstractC2008d, "null cannot be cast to non-null type org.jetbrains.kotlin.builtins.functions.FunctionClassDescriptor");
        C0645b c0645b = (C0645b) abstractC2008d;
        AbstractC0649f.a aVar = AbstractC0649f.a.f2184c;
        AbstractC0649f abstractC0649f = c0645b.f2176g;
        if (C19981l.m26521c(abstractC0649f, aVar)) {
            return C0354c.m568l(C0648e.a.m1244a(c0645b, false));
        }
        return C19981l.m26521c(abstractC0649f, AbstractC0649f.d.f2187c) ? C0354c.m568l(C0648e.a.m1244a(c0645b, true)) : C10085x.f36819a;
    }
}
