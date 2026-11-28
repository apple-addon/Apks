package p195J3;

import com.airbnb.epoxy.AbstractC10469w;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.library2.LibraryMainContentEpoxyController;
import kotlin.jvm.internal.C19981l;
import p047C3.C0549w;
import p196J4.BinderC2721i4;
import p196J4.C2572G2;
import p196J4.C2733k4;
import p196J4.C2751n4;
import p196J4.C2767q2;

/* JADX INFO: renamed from: J3.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2521r implements C0549w.a, C2572G2.e, BinderC2721i4.d, AbstractC10469w.b {
    /* JADX INFO: renamed from: d */
    public static String m4025d(int i10, int i11, String str, String str2) {
        return str + i10 + str2 + i11;
    }

    /* JADX INFO: renamed from: e */
    public static String m4026e(int i10, String str) {
        String string = AppleMusicApplication.C10541a.m15193a().getString(i10);
        C19981l.m26524f(string, str);
        return string;
    }

    @Override // p196J4.BinderC2721i4.d
    /* JADX INFO: renamed from: a */
    public void mo4027a(C2751n4 c2751n4, C2767q2.f fVar) {
        C2733k4.m4490f(c2751n4, fVar);
    }

    @Override // com.airbnb.epoxy.AbstractC10469w.b
    /* JADX INFO: renamed from: b */
    public int mo13b(int i10, int i11, int i12) {
        return LibraryMainContentEpoxyController.buildModels$lambda$14$lambda$13$lambda$12(i10, i11, i12);
    }

    @Override // p196J4.C2572G2.e
    /* JADX INFO: renamed from: c */
    public void mo2433c(C2767q2.d dVar, int i10) {
        dVar.getClass();
    }

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        ((InterfaceC2489b) obj).getClass();
    }
}
