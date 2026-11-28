package p446w0;

import V0.C2558y;
import p486y0.C6902w;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class G1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f78194a = C6902w.f84754a;

    public static V3 a(long j10, long j11, long j12, long j13, long j14, long j15, InterfaceC6988n interfaceC6988n, int i10) {
        long j16 = C2558y.f23311i;
        long j17 = (i10 & 16) != 0 ? j16 : j12;
        C6464o0 c6464o0 = (C6464o0) interfaceC6988n.y(C6478q0.f79637a);
        V3 v9 = c6464o0.f79514b0;
        if (v9 == null) {
            long j18 = C2558y.f23310h;
            V3 v10 = new V3(j18, C6478q0.d(c6464o0, C6902w.f84771s), C6478q0.d(c6464o0, C6902w.w), C6478q0.d(c6464o0, C6902w.f84753A), j18, C2558y.b(C6478q0.d(c6464o0, C6902w.f84755b), C6902w.f84756c), C2558y.b(C6478q0.d(c6464o0, C6902w.f84772t), C6902w.f84773u), C2558y.b(C6478q0.d(c6464o0, C6902w.f84775x), C6902w.f84776y), C6478q0.d(c6464o0, C6902w.f84763j), C2558y.b(C6478q0.d(c6464o0, C6902w.f84759f), C6902w.f84760g), C6478q0.d(c6464o0, C6902w.f84770r), C6478q0.d(c6464o0, C6902w.f84774v), C6478q0.d(c6464o0, C6902w.f84777z));
            c6464o0.f79514b0 = v10;
            v9 = v10;
        }
        long j19 = j10 != 16 ? j10 : v9.f78689a;
        long j20 = j11 != 16 ? j11 : v9.f78690b;
        long j21 = j16 != 16 ? j16 : v9.f78691c;
        long j22 = j16 != 16 ? j16 : v9.f78692d;
        long j23 = j16 != 16 ? j16 : v9.f78693e;
        if (j17 == 16) {
            j17 = v9.f78694f;
        }
        return new V3(j19, j20, j21, j22, j23, j17, j16 != 16 ? j16 : v9.f78695g, j16 != 16 ? j16 : v9.f78696h, j13 != 16 ? j13 : v9.f78697i, j16 != 16 ? j16 : v9.f78698j, j14 != 16 ? j14 : v9.f78699k, j15 != 16 ? j15 : v9.l, j16 != 16 ? j16 : v9.f78700m);
    }
}
