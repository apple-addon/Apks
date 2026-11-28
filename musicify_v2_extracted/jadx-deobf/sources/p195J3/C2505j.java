package p195J3;

import android.os.Looper;
import com.airbnb.epoxy.AbstractC10469w;
import com.apple.android.music.common.SwipingAddDownloadStateButton;
import com.apple.android.music.library2.LibraryMainContentEpoxyController;
import com.google.android.exoplayer2.util.Log;
import com.google.protobuf.AbstractC17995k;
import kotlin.jvm.internal.C19981l;
import p047C3.C0549w;
import p083Dh.InterfaceC0873e;
import p112F3.C1255m;
import p196J4.BinderC2820z1;
import p196J4.C2544B;
import p196J4.C2694e1;
import p335Q.C4710l;
import p371Re.C5166K2;
import p371Re.C5198R0;
import p984z0.C25613q;

/* JADX INFO: renamed from: J3.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2505j implements C0549w.a, BinderC2820z1.a, InterfaceC0873e, AbstractC10469w.b {
    /* JADX INFO: renamed from: a */
    public static int m3996a(int i10, int i11, int i12, int i13) {
        return AbstractC17995k.m23576s(i10) + i11 + i12 + i13;
    }

    /* JADX INFO: renamed from: c */
    public static C4710l m3997c(C25613q c25613q) {
        C4710l c4710l = new C4710l();
        c25613q.mo31830t(c4710l);
        return c4710l;
    }

    /* JADX INFO: renamed from: d */
    public static C5166K2 m3998d(C5198R0 c5198r0) {
        C5166K2 c5166k2M7598s = c5198r0.m7598s();
        c5166k2M7598s.mo7517g();
        c5166k2M7598s.m7749n();
        return c5166k2M7598s;
    }

    /* JADX INFO: renamed from: e */
    public static String m3999e(String str, String str2, String str3, String str4, String str5) {
        return str + str2 + str3 + str4 + str5;
    }

    /* JADX INFO: renamed from: g */
    public static void m4000g(int i10, String str, String str2) {
        Log.m20256w(str2, str + i10);
    }

    @Override // p083Dh.InterfaceC0873e
    public void accept(Object obj) {
        Boolean it = (Boolean) obj;
        int i10 = SwipingAddDownloadStateButton.f41849L;
        C19981l.m26525g(it, "it");
    }

    @Override // com.airbnb.epoxy.AbstractC10469w.b
    /* JADX INFO: renamed from: b */
    public int mo13b(int i10, int i11, int i12) {
        return LibraryMainContentEpoxyController.buildBannerModel$lambda$45$lambda$44(i10, i11, i12);
    }

    @Override // p196J4.BinderC2820z1.a
    /* JADX INFO: renamed from: f */
    public void mo3987f(C2694e1 c2694e1) {
        if (c2694e1.mo4184k()) {
            C2544B c2544bMo4350t0 = c2694e1.mo4350t0();
            c2544bMo4350t0.getClass();
            C1255m.m2211y(Looper.myLooper() == c2544bMo4350t0.f8089e.getLooper());
            c2544bMo4350t0.f8088d.getClass();
        }
    }

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        ((InterfaceC2489b) obj).getClass();
    }
}
