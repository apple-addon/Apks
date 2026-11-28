package p195J3;

import com.airbnb.epoxy.AbstractC10469w;
import com.apple.android.music.library2.LibraryMainContentEpoxyController;
import p047C3.C0549w;
import p807p0.C21297B;
import p807p0.C21300D;
import p807p0.C21329d0;
import p807p0.EnumC21348n;
import p807p0.InterfaceC21301E;

/* JADX INFO: renamed from: J3.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2507k implements C0549w.a, AbstractC10469w.b, InterfaceC21301E {
    /* JADX INFO: renamed from: a */
    public static int m4006a(int i10, int i11, int i12, int i13, int i14) {
        return Math.max(((i10 * i11) / i12) + i13, i14);
    }

    @Override // com.airbnb.epoxy.AbstractC10469w.b
    /* JADX INFO: renamed from: b */
    public int mo13b(int i10, int i11, int i12) {
        return LibraryMainContentEpoxyController.buildPageTitleModel$lambda$31$lambda$25(i10, i11, i12);
    }

    @Override // p807p0.InterfaceC21301E
    /* JADX INFO: renamed from: c */
    public C21300D mo3580c(C21329d0 c21329d0) {
        C21297B c21297b = c21329d0.f69269c;
        return new C21300D(c21297b.m28056a(c21297b.f69171a), c21297b.m28056a(c21297b.f69172b), c21329d0.m28084a() == EnumC21348n.CROSSED);
    }

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        ((InterfaceC2489b) obj).getClass();
    }
}
