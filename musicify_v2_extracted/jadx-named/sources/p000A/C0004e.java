package p000A;

import android.net.Uri;
import android.os.Bundle;
import com.airbnb.epoxy.AbstractC10469w;
import com.apple.android.music.library2.LibraryMainContentEpoxyController;
import com.apple.android.music.library2.LibraryUpsellEpoxyController;
import p047C3.C0549w;
import p047C3.InterfaceC0540o;
import p195J3.InterfaceC2489b;
import p196J4.C2751n4;
import p413Tf.InterfaceC6463e;
import p458W0.C7370e;
import p458W0.InterfaceC7374i;
import p521Z3.InterfaceC8200n;
import p521Z3.InterfaceC8204r;
import p891u4.C23414c;
import p984z0.InterfaceC25591i1;
import p987z3.C25700A;
import p987z3.C25744w;

/* JADX INFO: renamed from: A.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0004e implements C0549w.a, InterfaceC0540o, InterfaceC7374i, AbstractC10469w.b, InterfaceC25591i1, InterfaceC8204r, InterfaceC6463e {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f7a;

    public /* synthetic */ C0004e(int i10) {
        this.f7a = i10;
    }

    /* JADX INFO: renamed from: d */
    public static StringBuilder m31d(String str, int i10, String str2, int i11, String str3) {
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append(i10);
        sb2.append(str2);
        sb2.append(i11);
        sb2.append(str3);
        return sb2;
    }

    /* JADX INFO: renamed from: e */
    public static StringBuilder m32e(String str, String str2) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append(str2);
        return sb2;
    }

    @Override // p047C3.InterfaceC0540o
    public void accept(Object obj) {
        ((C2751n4) obj).mo4075F();
    }

    @Override // p413Tf.InterfaceC6463e
    public Object apply(Object obj) {
        Bundle bundle = (Bundle) obj;
        Uri uri = (Uri) bundle.getParcelable(C25744w.j.f89040h);
        uri.getClass();
        String string = bundle.getString(C25744w.j.f89041i);
        String string2 = bundle.getString(C25744w.j.f89042j);
        int i10 = bundle.getInt(C25744w.j.f89043k, 0);
        int i11 = bundle.getInt(C25744w.j.f89044l, 0);
        String string3 = bundle.getString(C25744w.j.f89045m);
        String string4 = bundle.getString(C25744w.j.f89046n);
        C25744w.j.a aVar = new C25744w.j.a();
        aVar.f89054a = uri;
        aVar.f89055b = C25700A.m32069n(string);
        aVar.f89056c = string2;
        aVar.f89057d = i10;
        aVar.f89058e = i11;
        aVar.f89059f = string3;
        aVar.f89060g = string4;
        return new C25744w.j(aVar);
    }

    @Override // com.airbnb.epoxy.AbstractC10469w.b
    /* JADX INFO: renamed from: b */
    public int mo13b(int i10, int i11, int i12) {
        switch (this.f7a) {
            case 5:
                return LibraryMainContentEpoxyController.buildBannerModel$lambda$36$lambda$35(i10, i11, i12);
            default:
                return LibraryUpsellEpoxyController.buildModels$lambda$6$lambda$2(i10, i11, i12);
        }
    }

    @Override // p984z0.InterfaceC25591i1
    /* JADX INFO: renamed from: c */
    public boolean mo33c() {
        return false;
    }

    @Override // p521Z3.InterfaceC8204r
    public InterfaceC8200n[] createExtractors() {
        return new InterfaceC8200n[]{new C23414c()};
    }

    @Override // p458W0.InterfaceC7374i
    /* JADX INFO: renamed from: h */
    public double mo8h(double d10) {
        float[] fArr = C7370e.f24984a;
        return C7370e.m9825a(C7370e.f24986c, d10);
    }

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        ((InterfaceC2489b) obj).getClass();
    }

    public /* synthetic */ C0004e(InterfaceC2489b.a aVar, int i10, int i11, boolean z10) {
        this.f7a = 2;
    }
}
