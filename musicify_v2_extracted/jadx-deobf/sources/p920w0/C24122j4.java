package p920w0;

import com.google.android.exoplayer2.C16311C;
import kotlin.Unit;
import p151H0.C1853i;
import p803oi.InterfaceC21238q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: w0.j4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24122j4 implements InterfaceC21238q<InterfaceC24084e6, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f81088a;

    public C24122j4(String str) {
        this.f81088a = str;
    }

    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC24084e6 interfaceC24084e6, InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC24084e6 interfaceC24084e7 = interfaceC24084e6;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        if ((iIntValue & 6) == 0) {
            iIntValue |= (iIntValue & 8) == 0 ? interfaceC25604n2.mo31809O(interfaceC24084e7) : interfaceC25604n2.mo31797C(interfaceC24084e7) ? 4 : 2;
        }
        if (interfaceC25604n2.mo31829s(iIntValue & 1, (iIntValue & 19) != 18)) {
            C24068c6.m30364a(interfaceC24084e7, null, 0.0f, null, 0L, 0L, 0.0f, 0.0f, C1853i.m3073c(-999924215, true, new C24114i4(this.f81088a), interfaceC25604n2), interfaceC25604n2, (iIntValue & 14) | C16311C.ENCODING_PCM_32BIT);
        } else {
            interfaceC25604n2.mo31803I();
        }
        return Unit.f64582a;
    }
}
