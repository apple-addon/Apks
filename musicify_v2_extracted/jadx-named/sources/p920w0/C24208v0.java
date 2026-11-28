package p920w0;

import com.apple.android.music.R;
import kotlin.Unit;
import p025B3.C0236h;
import p151H0.C1852h;
import p438V0.C6997i0;
import p438V0.C7017y;
import p559b1.C9743d;
import p559b1.C9744e;
import p559b1.C9751l;
import p803oi.InterfaceC21237p;
import p941x0.C24802b0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: w0.v0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24208v0 {

    /* JADX INFO: renamed from: a */
    public static final C1852h f81681a = new C1852h(984817901, a.f81682a, false);

    /* JADX INFO: renamed from: w0.v0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public static final a f81682a = new a();

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            int iIntValue = num.intValue();
            if (interfaceC25604n2.mo31829s(iIntValue & 1, (iIntValue & 3) != 2)) {
                C9743d c9743dM14050b = C24802b0.f84432a;
                if (c9743dM14050b == null) {
                    C9743d.a aVar = new C9743d.a("Filled.Close", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 224);
                    int i10 = C9751l.f35502a;
                    C6997i0 c6997i0 = new C6997i0(C7017y.f23605b);
                    C9744e c9744e = new C9744e();
                    c9744e.m14056f(19.0f, 6.41f);
                    c9744e.m14054d(17.59f, 5.0f);
                    c9744e.m14054d(12.0f, 10.59f);
                    c9744e.m14054d(6.41f, 5.0f);
                    c9744e.m14054d(5.0f, 6.41f);
                    c9744e.m14054d(10.59f, 12.0f);
                    c9744e.m14054d(5.0f, 17.59f);
                    c9744e.m14054d(6.41f, 19.0f);
                    c9744e.m14054d(12.0f, 13.41f);
                    c9744e.m14054d(17.59f, 19.0f);
                    c9744e.m14054d(19.0f, 17.59f);
                    c9744e.m14054d(13.41f, 12.0f);
                    c9744e.m14051a();
                    C9743d.a.m14049a(aVar, c9744e.f35392a, c6997i0);
                    c9743dM14050b = aVar.m14050b();
                    C24802b0.f84432a = c9743dM14050b;
                }
                C23984R1.m30322c(c9743dM14050b, C0236h.m491l(interfaceC25604n2, R.string.m3c_snackbar_dismiss), null, 0L, interfaceC25604n2, 0, 12);
            } else {
                interfaceC25604n2.mo31803I();
            }
            return Unit.f64582a;
        }
    }
}
