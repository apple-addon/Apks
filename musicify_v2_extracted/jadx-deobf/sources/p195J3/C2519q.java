package p195J3;

import com.apple.android.music.storeapi.model.BagConfig;
import p047C3.C0549w;
import p047C3.InterfaceC0540o;
import p196J4.C2572G2;
import p196J4.C2751n4;
import p196J4.C2767q2;
import p295O1.C4292f;

/* JADX INFO: renamed from: J3.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2519q implements C0549w.a, C2572G2.e, InterfaceC0540o {
    /* JADX INFO: renamed from: a */
    public static Object m4019a(BagConfig bagConfig, String str, String str2) {
        return new BagConfig.BagValueReader(bagConfig, str, str2).value();
    }

    /* JADX INFO: renamed from: b */
    public static String m4020b(int i10, int i11, String str) {
        StringBuilder sb2 = new StringBuilder(i10);
        sb2.append(str);
        sb2.append(i11);
        return sb2.toString();
    }

    /* JADX INFO: renamed from: d */
    public static String m4021d(int i10, String str, String str2) {
        return str + i10 + str2;
    }

    /* JADX INFO: renamed from: e */
    public static void m4022e(float f10, String str, StringBuilder sb2) {
        sb2.append((Object) C4292f.m6473g(f10));
        sb2.append(str);
    }

    @Override // p047C3.InterfaceC0540o
    public void accept(Object obj) {
        ((C2751n4) obj).mo4137y();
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
