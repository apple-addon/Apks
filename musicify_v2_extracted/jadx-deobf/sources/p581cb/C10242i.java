package p581cb;

import ac.C8475b;
import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.p586ui.modal.C15457p;
import com.apple.android.music.playback.C13449BR;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p048C4.C0558f;
import p089E1.C0953M;
import p135G5.C1555k;
import p151H0.C1853i;
import p195J3.C2448C;
import p195J3.C2505j;
import p292Nj.C4060K;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p335Q.InterfaceC4709k;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.C5569Y0;
import p377S.C5574a1;
import p377S.C5584e;
import p377S.C5589f1;
import p377S.C5616o1;
import p377S.InterfaceC5512A;
import p379S1.C5684H;
import p438V0.C6997i0;
import p558b0.C9608J;
import p568bc.C9916a;
import p568bc.C9922g;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p984z0.C25519E1;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;
import p985z1.C25665X;

/* JADX INFO: renamed from: cb.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C10242i {

    /* JADX INFO: renamed from: cb.i$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC21238q<InterfaceC5512A, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC4709k f37587a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC25623t0<String> f37588b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC21222a<Unit> f37589c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ InterfaceC21233l<String, Unit> f37590d;

        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC4709k interfaceC4709k, InterfaceC25623t0<String> interfaceC25623t0, InterfaceC21222a<Unit> interfaceC21222a, InterfaceC21233l<? super String, Unit> interfaceC21233l) {
            this.f37587a = interfaceC4709k;
            this.f37588b = interfaceC25623t0;
            this.f37589c = interfaceC21222a;
            this.f37590d = interfaceC21233l;
        }

        @Override // p803oi.InterfaceC21238q
        public final Unit invoke(InterfaceC5512A interfaceC5512A, InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC5512A AppleAlertDialog = interfaceC5512A;
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            int iIntValue = num.intValue();
            C19981l.m26525g(AppleAlertDialog, "$this$AppleAlertDialog");
            if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                InterfaceC25623t0<String> interfaceC25623t0 = this.f37588b;
                String value = interfaceC25623t0.getValue();
                C25665X c25665xM24823d = ((C9922g) interfaceC25604n2.mo31835y(C5068n.f17226e)).f36258l.m24823d(interfaceC25604n2);
                C25519E1 c25519e1 = C5068n.f17225d;
                C25665X c25665xM31994a = C25665X.m31994a(c25665xM24823d, ((C9916a) interfaceC25604n2.mo31835y(c25519e1)).f36216z, 0L, null, null, 0L, null, 0, 0L, null, null, 0, 16777214);
                C6997i0 c6997i0 = new C6997i0(((C9916a) interfaceC25604n2.mo31835y(c25519e1)).f36170J);
                InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
                InterfaceC4280i interfaceC4280iM8194e = C5589f1.m8194e(aVar, 1.0f);
                interfaceC25604n2.mo31810P(2049079166);
                Object objMo31795A = interfaceC25604n2.mo31795A();
                InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
                if (objMo31795A == c26305a) {
                    objMo31795A = new C5616o1(interfaceC25623t0, 4);
                    interfaceC25604n2.mo31830t(objMo31795A);
                }
                interfaceC25604n2.mo31804J();
                InterfaceC4709k interfaceC4709k = this.f37587a;
                C9608J.m13972b(value, (InterfaceC21233l) objMo31795A, interfaceC4280iM8194e, false, c25665xM31994a, null, null, true, 0, 0, null, null, interfaceC4709k, c6997i0, C1853i.m3073c(-1861510122, true, new C10239h(interfaceC4709k, interfaceC25623t0), interfaceC25604n2), interfaceC25604n2, 100663728, 199680, 7896);
                C0953M.m1662c(C5550O0.m8152j(C5589f1.m8194e(aVar, 1.0f), 0.0f, C10245j.f37598a, 0.0f, 0.0f, 13), interfaceC25604n2);
                InterfaceC4280i interfaceC4280iM8194e2 = C5589f1.m8194e(aVar, 1.0f);
                C5574a1 c5574a1M8172a = C5569Y0.m8172a(C5584e.f18973b, InterfaceC4274c.a.f14529j, interfaceC25604n2, 6);
                int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
                InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
                InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8194e2, interfaceC25604n2);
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
                C25528H1.m31692c(c5574a1M8172a, InterfaceC21000g.a.f68445f, interfaceC25604n2);
                C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n2);
                C25528H1.m31690a(interfaceC25604n2, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
                C25528H1.m31691b(interfaceC25604n2, InterfaceC21000g.a.f68447h);
                C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n2);
                C8475b.m10973a(C4303q.m6520s(interfaceC25604n2, R.string.cancel), this.f37589c, null, 0L, null, interfaceC25604n2, 0, 28);
                C0953M.m1662c(C5550O0.m8150h(aVar, C10245j.f37599b, 0.0f, 2), interfaceC25604n2);
                String strM6520s = C4303q.m6520s(interfaceC25604n2, R.string.done);
                interfaceC25604n2.mo31810P(-882570575);
                InterfaceC21233l<String, Unit> interfaceC21233l = this.f37590d;
                boolean zMo31809O = interfaceC25604n2.mo31809O(interfaceC21233l);
                Object objMo31795A2 = interfaceC25604n2.mo31795A();
                if (zMo31809O || objMo31795A2 == c26305a) {
                    objMo31795A2 = new C1555k(interfaceC21233l, 3, interfaceC25623t0);
                    interfaceC25604n2.mo31830t(objMo31795A2);
                }
                interfaceC25604n2.mo31804J();
                C8475b.m10973a(strM6520s, (InterfaceC21222a) objMo31795A2, null, 0L, null, interfaceC25604n2, 0, 28);
                interfaceC25604n2.mo31831u();
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m14736a(final String str, InterfaceC21222a<Unit> onCancel, final InterfaceC21233l<? super String, Unit> onDone, InterfaceC25604n interfaceC25604n, final int i10) {
        final InterfaceC21222a<Unit> interfaceC21222a;
        C19981l.m26525g(onCancel, "onCancel");
        C19981l.m26525g(onDone, "onDone");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1566893345);
        int i11 = (c25613qMo31819i.mo31809O(str) ? 4 : 2) | i10 | (c25613qMo31819i.mo31797C(onCancel) ? 32 : 16) | (c25613qMo31819i.mo31797C(onDone) ? 256 : 128);
        if ((i11 & C13449BR.forceLyricsButtonEnabled) == 146 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            interfaceC21222a = onCancel;
        } else {
            c25613qMo31819i.mo31810P(-2096525660);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                objMo31795A = C0558f.m1093h(str);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            InterfaceC25623t0 interfaceC25623t0 = (InterfaceC25623t0) objMo31795A;
            Object objM3855d = C2448C.m3855d(-2096523453, c25613qMo31819i, false);
            if (objM3855d == c26305a) {
                objM3855d = C2505j.m3997c(c25613qMo31819i);
            }
            c25613qMo31819i.m31917Y(false);
            interfaceC21222a = onCancel;
            C15457p.m19260b(interfaceC21222a, null, new C5684H(7, false, false), C10218a.f37465a, null, C1853i.m3073c(-291836173, true, new a((InterfaceC4709k) objM3855d, interfaceC25623t0, onCancel, onDone), c25613qMo31819i), c25613qMo31819i, ((i11 >> 3) & 14) | 200064, 18);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(str, interfaceC21222a, onDone, i10) { // from class: cb.g

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ String f37570a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ InterfaceC21222a f37571b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ InterfaceC21233l f37572c;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    C10242i.m14736a(this.f37570a, this.f37571b, this.f37572c, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
