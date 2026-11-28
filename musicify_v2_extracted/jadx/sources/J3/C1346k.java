package J3;

import C3.C1004w;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.library2.LibraryMainContentEpoxyController;
import p311p0.EnumC5631n;

/* JADX INFO: renamed from: J3.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1346k implements C1004w.a, AbstractC3245w.b, p311p0.E {
    public static int a(int i10, int i11, int i12, int i13, int i14) {
        return Math.max(((i10 * i11) / i12) + i13, i14);
    }

    @Override // com.airbnb.epoxy.AbstractC3245w.b
    public int b(int i10, int i11, int i12) {
        return LibraryMainContentEpoxyController.buildPageTitleModel$lambda$31$lambda$25(i10, i11, i12);
    }

    @Override // p311p0.E
    public p311p0.D c(p311p0.d0 d0Var) {
        p311p0.B b10 = d0Var.f67589c;
        return new p311p0.D(b10.a(b10.f67491a), b10.a(b10.f67492b), d0Var.a() == EnumC5631n.CROSSED);
    }

    @Override // C3.C1004w.a
    public void invoke(Object obj) {
        ((InterfaceC1328b) obj).getClass();
    }
}
