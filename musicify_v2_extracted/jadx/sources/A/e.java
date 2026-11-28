package A;

import C3.C1004w;
import C3.InterfaceC0997o;
import J3.InterfaceC1328b;
import J4.n4;
import W0.i;
import Z3.InterfaceC2806n;
import Z3.r;
import android.net.Uri;
import android.os.Bundle;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.library2.LibraryMainContentEpoxyController;
import com.apple.android.music.library2.LibraryUpsellEpoxyController;
import p506z0.InterfaceC6979i1;
import p509z3.A;
import p509z3.C7059w;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements C1004w.a, InterfaceC0997o, i, AbstractC3245w.b, InterfaceC6979i1, r, Tf.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f48a;

    public /* synthetic */ e(int i10) {
        this.f48a = i10;
    }

    public static StringBuilder d(String str, int i10, String str2, int i11, String str3) {
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append(i10);
        sb2.append(str2);
        sb2.append(i11);
        sb2.append(str3);
        return sb2;
    }

    public static StringBuilder e(String str, String str2) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append(str2);
        return sb2;
    }

    @Override // C3.InterfaceC0997o
    public void accept(Object obj) {
        ((n4) obj).F();
    }

    @Override // Tf.e
    public Object apply(Object obj) {
        Bundle bundle = (Bundle) obj;
        Uri uri = (Uri) bundle.getParcelable(C7059w.j.f87100h);
        uri.getClass();
        String string = bundle.getString(C7059w.j.f87101i);
        String string2 = bundle.getString(C7059w.j.f87102j);
        int i10 = bundle.getInt(C7059w.j.f87103k, 0);
        int i11 = bundle.getInt(C7059w.j.l, 0);
        String string3 = bundle.getString(C7059w.j.f87104m);
        String string4 = bundle.getString(C7059w.j.f87105n);
        C7059w.j.a aVar = new C7059w.j.a();
        aVar.f87113a = uri;
        aVar.f87114b = A.n(string);
        aVar.f87115c = string2;
        aVar.f87116d = i10;
        aVar.f87117e = i11;
        aVar.f87118f = string3;
        aVar.f87119g = string4;
        return new C7059w.j(aVar);
    }

    @Override // com.airbnb.epoxy.AbstractC3245w.b
    public int b(int i10, int i11, int i12) {
        switch (this.f48a) {
            case 5:
                return LibraryMainContentEpoxyController.buildBannerModel$lambda$36$lambda$35(i10, i11, i12);
            default:
                return LibraryUpsellEpoxyController.buildModels$lambda$6$lambda$2(i10, i11, i12);
        }
    }

    @Override // p506z0.InterfaceC6979i1
    public boolean c() {
        return false;
    }

    @Override // Z3.r
    public InterfaceC2806n[] createExtractors() {
        return new InterfaceC2806n[]{new p414u4.c()};
    }

    @Override // W0.i
    public double h(double d10) {
        float[] fArr = W0.e.f24662a;
        return W0.e.a(W0.e.f24664c, d10);
    }

    @Override // C3.C1004w.a
    public void invoke(Object obj) {
        ((InterfaceC1328b) obj).getClass();
    }

    public /* synthetic */ e(InterfaceC1328b.a aVar, int i10, int i11, boolean z10) {
        this.f48a = 2;
    }
}
