package J3;

import C3.C1004w;
import C3.InterfaceC0997o;
import J4.C1452q2;
import J4.G2;
import J4.n4;
import com.apple.android.music.storeapi.model.BagConfig;

/* JADX INFO: renamed from: J3.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1358q implements C1004w.a, G2.e, InterfaceC0997o {
    public static Object a(BagConfig bagConfig, String str, String str2) {
        return new BagConfig.BagValueReader(bagConfig, str, str2).value();
    }

    public static String b(int i10, int i11, String str) {
        StringBuilder sb2 = new StringBuilder(i10);
        sb2.append(str);
        sb2.append(i11);
        return sb2.toString();
    }

    public static String d(int i10, String str, String str2) {
        return str + i10 + str2;
    }

    public static void e(float f10, String str, StringBuilder sb2) {
        sb2.append((Object) O1.f.g(f10));
        sb2.append(str);
    }

    @Override // C3.InterfaceC0997o
    public void accept(Object obj) {
        ((n4) obj).y();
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
