package J3;

import C3.C1004w;
import J4.C1452q2;
import J4.G2;
import J4.i4;
import J4.k4;
import J4.n4;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.library2.LibraryMainContentEpoxyController;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class r implements C1004w.a, G2.e, i4.d, AbstractC3245w.b {
    public static String d(int i10, int i11, String str, String str2) {
        return str + i10 + str2 + i11;
    }

    public static String e(int i10, String str) {
        String string = AppleMusicApplication.a.a().getString(i10);
        kotlin.jvm.internal.l.f(string, str);
        return string;
    }

    @Override // J4.i4.d
    public void a(n4 n4Var, C1452q2.f fVar) {
        k4.f(n4Var, fVar);
    }

    @Override // com.airbnb.epoxy.AbstractC3245w.b
    public int b(int i10, int i11, int i12) {
        return LibraryMainContentEpoxyController.buildModels$lambda$14$lambda$13$lambda$12(i10, i11, i12);
    }

    @Override // J4.G2.e
    public void c(C1452q2.d dVar, int i10) {
        dVar.getClass();
    }

    @Override // C3.C1004w.a
    public void invoke(Object obj) {
        ((InterfaceC1328b) obj).getClass();
    }
}
