package p920w0;

import com.google.android.exoplayer2.C16311C;
import kotlin.Unit;
import p093E5.C0999a;
import p151H0.C1853i;
import p377S.C5559T0;
import p438V0.C7017y;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: w0.h5 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24107h5 implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ long f81012a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC23960N4 f81013b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f81014c;

    public C24107h5(long j10, InterfaceC23960N4 interfaceC23960N4, String str) {
        this.f81012a = j10;
        this.f81013b = interfaceC23960N4;
        this.f81014c = str;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        if (interfaceC25604n2.mo31829s(iIntValue & 1, (iIntValue & 3) != 2)) {
            C5559T0 c5559t0 = C23878C.f79777a;
            long j10 = C7017y.f23612i;
            C23871B c23871bM30262a = C23878C.m30273d((C24158o0) interfaceC25604n2.mo31835y(C24173q0.f81449a)).m30262a(j10, this.f81012a, j10, j10);
            InterfaceC23960N4 interfaceC23960N4 = this.f81013b;
            boolean zMo31809O = interfaceC25604n2.mo31809O(interfaceC23960N4);
            Object objMo31795A = interfaceC25604n2.mo31795A();
            if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C0999a(interfaceC23960N4, 9);
                interfaceC25604n2.mo31830t(objMo31795A);
            }
            C23941L.m30294c((InterfaceC21222a) objMo31795A, null, false, null, c23871bM30262a, null, C1853i.m3073c(521110564, true, new C24099g5(this.f81014c), interfaceC25604n2), interfaceC25604n2, C16311C.ENCODING_PCM_32BIT, 494);
        } else {
            interfaceC25604n2.mo31803I();
        }
        return Unit.f64582a;
    }
}
