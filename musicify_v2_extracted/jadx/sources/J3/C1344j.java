package J3;

import C3.C1004w;
import J4.BinderC1495z1;
import J4.C1391e1;
import Re.K2;
import android.os.Looper;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.common.SwipingAddDownloadStateButton;
import com.apple.android.music.library2.LibraryMainContentEpoxyController;
import com.google.android.exoplayer2.util.Log;
import com.google.protobuf.AbstractC4896k;
import p506z0.C6994q;

/* JADX INFO: renamed from: J3.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1344j implements C1004w.a, BinderC1495z1.a, Dh.e, AbstractC3245w.b {
    public static int a(int i10, int i11, int i12, int i13) {
        return AbstractC4896k.s(i10) + i11 + i12 + i13;
    }

    public static Q.l c(C6994q c6994q) {
        Q.l lVar = new Q.l();
        c6994q.t(lVar);
        return lVar;
    }

    public static K2 d(Re.R0 r10) {
        K2 k2S = r10.s();
        k2S.g();
        k2S.n();
        return k2S;
    }

    public static String e(String str, String str2, String str3, String str4, String str5) {
        return str + str2 + str3 + str4 + str5;
    }

    public static void g(int i10, String str, String str2) {
        Log.w(str2, str + i10);
    }

    @Override // Dh.e
    public void accept(Object obj) {
        Boolean it = (Boolean) obj;
        int i10 = SwipingAddDownloadStateButton.f40662L;
        kotlin.jvm.internal.l.g(it, "it");
    }

    @Override // com.airbnb.epoxy.AbstractC3245w.b
    public int b(int i10, int i11, int i12) {
        return LibraryMainContentEpoxyController.buildBannerModel$lambda$45$lambda$44(i10, i11, i12);
    }

    @Override // J4.BinderC1495z1.a
    public void f(C1391e1 c1391e1) {
        if (c1391e1.k()) {
            J4.B bT0 = c1391e1.t0();
            bT0.getClass();
            F3.m.y(Looper.myLooper() == bT0.f7998e.getLooper());
            bT0.f7997d.getClass();
        }
    }

    @Override // C3.C1004w.a
    public void invoke(Object obj) {
        ((InterfaceC1328b) obj).getClass();
    }
}
