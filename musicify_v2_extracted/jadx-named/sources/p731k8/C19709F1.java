package p731k8;

import androidx.work.impl.utils.C9578v;
import com.google.android.exoplayer2.C16311C;
import kotlin.Unit;
import p151H0.C1853i;
import p294O0.InterfaceC4280i;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.C5559T0;
import p377S.C5589f1;
import p568bc.C9916a;
import p568bc.C9927l;
import p710j8.C19329C;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p920w0.C23871B;
import p920w0.C23878C;
import p920w0.C23941L;
import p920w0.C24158o0;
import p920w0.C24173q0;
import p984z0.C25519E1;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: k8.F1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C19709F1 implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC21233l<C19329C, Unit> f63573a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C19329C f63574b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC21233l<C19329C, Unit> f63575c;

    /* JADX WARN: Multi-variable type inference failed */
    public C19709F1(InterfaceC21233l<? super C19329C, Unit> interfaceC21233l, C19329C c19329c, InterfaceC21233l<? super C19329C, Unit> interfaceC21233l2) {
        this.f63573a = interfaceC21233l;
        this.f63574b = c19329c;
        this.f63575c = interfaceC21233l2;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            InterfaceC4280i interfaceC4280iM8152j = C5550O0.m8152j(C5589f1.m8194e(InterfaceC4280i.a.f14547a, 1.0f), 0.0f, ((C9927l) interfaceC25604n2.mo31835y(C5068n.f17224c)).f36376h, 0.0f, 0.0f, 13);
            C5559T0 c5559t0 = C23878C.f79777a;
            C23871B c23871bM30272c = C23878C.m30272c((C24158o0) interfaceC25604n2.mo31835y(C24173q0.f81449a));
            C25519E1 c25519e1 = C5068n.f17225d;
            C23871B c23871bM30261b = C23871B.m30261b(c23871bM30272c, ((C9916a) interfaceC25604n2.mo31835y(c25519e1)).f36170J, ((C9916a) interfaceC25604n2.mo31835y(c25519e1)).f36202l, 12);
            interfaceC25604n2.mo31810P(1755976060);
            InterfaceC21233l<C19329C, Unit> interfaceC21233l = this.f63573a;
            boolean zMo31809O = interfaceC25604n2.mo31809O(interfaceC21233l);
            C19329C c19329c = this.f63574b;
            boolean zMo31809O2 = zMo31809O | interfaceC25604n2.mo31809O(c19329c);
            InterfaceC21233l<C19329C, Unit> interfaceC21233l2 = this.f63575c;
            boolean zMo31809O3 = zMo31809O2 | interfaceC25604n2.mo31809O(interfaceC21233l2);
            Object objMo31795A = interfaceC25604n2.mo31795A();
            if (zMo31809O3 || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C9578v(interfaceC21233l, c19329c, interfaceC21233l2, 1);
                interfaceC25604n2.mo31830t(objMo31795A);
            }
            interfaceC25604n2.mo31804J();
            C23941L.m30292a((InterfaceC21222a) objMo31795A, interfaceC4280iM8152j, false, null, c23871bM30261b, null, null, null, null, C1853i.m3073c(-1988831778, true, new C19706E1(c19329c), interfaceC25604n2), interfaceC25604n2, C16311C.ENCODING_PCM_32BIT, 492);
        }
        return Unit.f64582a;
    }
}
