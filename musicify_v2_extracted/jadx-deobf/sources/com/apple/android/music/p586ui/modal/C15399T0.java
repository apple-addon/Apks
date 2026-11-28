package com.apple.android.music.p586ui.modal;

import ac.C8475b;
import com.apple.android.music.R;
import com.apple.android.music.utils.ExtensionsKt;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p032Ba.C0299W;
import p032Ba.C0300X;
import p064Ck.C0657E;
import p170I.C2098c;
import p170I.C2134o;
import p212K.C2980U;
import p292Nj.C4060K;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p341Q5.C4730c;
import p363R6.C5033b;
import p377S.C5522D0;
import p377S.C5550O0;
import p377S.C5589f1;
import p377S.C5605l;
import p377S.InterfaceC5512A;
import p398T0.C6219A;
import p398T0.C6222D;
import p558b0.C9608J;
import p558b0.C9638T0;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21238q;
import p808p1.InterfaceC21430a1;
import p921w1.C24281v;
import p984z0.C25528H1;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.T0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C15399T0 implements InterfaceC21238q<InterfaceC5512A, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC21222a<Unit> f52156a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC25623t0<String> f52157b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC21233l<String, Unit> f52158c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C6219A f52159d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ String f52160e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C2098c<Float, C2134o> f52161f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ InterfaceC21430a1 f52162g;

    /* JADX WARN: Multi-variable type inference failed */
    public C15399T0(InterfaceC21222a<Unit> interfaceC21222a, InterfaceC25623t0<String> interfaceC25623t0, InterfaceC21233l<? super String, Unit> interfaceC21233l, C6219A c6219a, String str, C2098c<Float, C2134o> c2098c, InterfaceC21430a1 interfaceC21430a1) {
        this.f52156a = interfaceC21222a;
        this.f52157b = interfaceC25623t0;
        this.f52158c = interfaceC21233l;
        this.f52159d = c6219a;
        this.f52160e = str;
        this.f52161f = c2098c;
        this.f52162g = interfaceC21430a1;
    }

    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC5512A interfaceC5512A, InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC5512A AppleAlertDialog = interfaceC5512A;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        C19981l.m26525g(AppleAlertDialog, "$this$AppleAlertDialog");
        if ((iIntValue & 6) == 0) {
            iIntValue |= interfaceC25604n2.mo31809O(AppleAlertDialog) ? 4 : 2;
        }
        if ((iIntValue & 19) == 18 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM8152j = C5550O0.m8152j(AppleAlertDialog.mo8122b(aVar, InterfaceC4274c.a.f14533n), 0.0f, C15407X0.f52203f, 0.0f, C15407X0.f52202e, 5);
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
            int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
            InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8152j, interfaceC25604n2);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
            if (interfaceC25604n2.mo31821k() == null) {
                C4060K.m6155g();
                throw null;
            }
            interfaceC25604n2.mo31801G();
            if (interfaceC25604n2.mo31817g()) {
                interfaceC25604n2.mo31802H(aVar2);
            } else {
                interfaceC25604n2.mo31828r();
            }
            C25528H1.m31692c(interfaceC20508a0M8225d, InterfaceC21000g.a.f68445f, interfaceC25604n2);
            C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n2);
            C25528H1.m31690a(interfaceC25604n2, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(interfaceC25604n2, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n2);
            InterfaceC25623t0<String> interfaceC25623t0 = this.f52157b;
            String value = interfaceC25623t0.getValue();
            interfaceC25604n2.mo31810P(1185083395);
            boolean zMo31809O = interfaceC25604n2.mo31809O(interfaceC25623t0);
            InterfaceC21233l<String, Unit> interfaceC21233l = this.f52158c;
            boolean zMo31809O2 = zMo31809O | interfaceC25604n2.mo31809O(interfaceC21233l);
            Object objMo31795A = interfaceC25604n2.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (zMo31809O2 || objMo31795A == c26305a) {
                objMo31795A = new C4730c(interfaceC21233l, 4, interfaceC25623t0);
                interfaceC25604n2.mo31830t(objMo31795A);
            }
            InterfaceC21233l interfaceC21233l2 = (InterfaceC21233l) objMo31795A;
            interfaceC25604n2.mo31804J();
            InterfaceC4280i interfaceC4280iM7328d = C5033b.m7328d(C5589f1.m8203n(aVar, 1), 0.0f);
            C6219A c6219a = this.f52159d;
            InterfaceC4280i interfaceC4280iM19296b = ExtensionsKt.m19296b(C6222D.m8504a(interfaceC4280iM7328d, c6219a), "pin_input", interfaceC25604n2);
            interfaceC25604n2.mo31810P(1185102279);
            String str = this.f52160e;
            boolean zMo31809O3 = interfaceC25604n2.mo31809O(str);
            Object objMo31795A2 = interfaceC25604n2.mo31795A();
            if (zMo31809O3 || objMo31795A2 == c26305a) {
                objMo31795A2 = new C0299W(str, 8);
                interfaceC25604n2.mo31830t(objMo31795A2);
            }
            interfaceC25604n2.mo31804J();
            C9608J.m13972b(value, interfaceC21233l2, C24281v.m30493b(interfaceC4280iM19296b, false, (InterfaceC21233l) objMo31795A2), false, null, new C9638T0(0, 3, 0, 121), null, false, 0, 0, null, null, null, null, null, interfaceC25604n2, 0, 0, 65464);
            int length = interfaceC25623t0.getValue().length();
            interfaceC25604n2.mo31810P(1185134489);
            C2098c<Float, C2134o> c2098c = this.f52161f;
            boolean zMo31797C = interfaceC25604n2.mo31797C(c2098c);
            Object objMo31795A3 = interfaceC25604n2.mo31795A();
            if (zMo31797C || objMo31795A3 == c26305a) {
                objMo31795A3 = new C0300X(c2098c, 8);
                interfaceC25604n2.mo31830t(objMo31795A3);
            }
            interfaceC25604n2.mo31804J();
            InterfaceC4280i interfaceC4280iM8127a = C5522D0.m8127a(aVar, (InterfaceC21233l) objMo31795A3);
            interfaceC25604n2.mo31810P(1185140041);
            InterfaceC21430a1 interfaceC21430a1 = this.f52162g;
            boolean zMo31809O4 = interfaceC25604n2.mo31809O(interfaceC21430a1);
            Object objMo31795A4 = interfaceC25604n2.mo31795A();
            if (zMo31809O4 || objMo31795A4 == c26305a) {
                objMo31795A4 = new C0657E(c6219a, 4, interfaceC21430a1);
                interfaceC25604n2.mo31830t(objMo31795A4);
            }
            interfaceC25604n2.mo31804J();
            C15407X0.m19254b(C2980U.m4801c(interfaceC4280iM8127a, false, null, null, (InterfaceC21222a) objMo31795A4, 15), interfaceC25604n2, length, 0);
            interfaceC25604n2.mo31831u();
            C8475b.m10973a(C4303q.m6520s(interfaceC25604n2, R.string.cancel), this.f52156a, AppleAlertDialog.mo8122b(aVar, InterfaceC4274c.a.f14534o), 0L, null, interfaceC25604n2, 0, 24);
        }
        return Unit.f64582a;
    }
}
