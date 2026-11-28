package p662h0;

import p292Nj.C4059J0;
import p292Nj.C4101g;
import p292Nj.EnumC4056I;
import p356R.C4907d;
import p682i0.C19038j;
import p682i0.InterfaceC19037i;
import p786o1.C21004i;

/* JADX INFO: renamed from: h0.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18860q {

    /* JADX INFO: renamed from: a */
    public C18858o f60565a;

    /* JADX INFO: renamed from: b */
    public EnumC18859p f60566b = EnumC18859p.Uninitialized;

    /* JADX INFO: renamed from: a */
    public final void m25096a() {
        C4059J0 c4059j0;
        C18858o c18858o = this.f60565a;
        if (c18858o == null || (c4059j0 = c18858o.f60562W) == null) {
            return;
        }
        c4059j0.mo6132a(null);
        c18858o.f60562W = null;
    }

    /* JADX INFO: renamed from: b */
    public final void m25097b() {
        InterfaceC19037i interfaceC19037i;
        if (this.f60566b == EnumC18859p.Uninitialized) {
            C4907d.m7141c("ToolbarRequester is not initialized.");
        }
        C18858o c18858o = this.f60565a;
        if (c18858o == null || !c18858o.f14548H) {
            return;
        }
        C4059J0 c4059j0 = c18858o.f60562W;
        if ((c4059j0 == null || !c4059j0.isActive()) && (interfaceC19037i = (InterfaceC19037i) C21004i.m27763a(c18858o, C19038j.f60969b)) != null) {
            c18858o.f60562W = C4101g.m6221c(c18858o.m6437f2(), null, EnumC4056I.UNDISPATCHED, new C18857n(c18858o, interfaceC19037i, null), 1);
        }
    }
}
