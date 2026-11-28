package p731k8;

import ac.C8476c;
import android.content.res.Configuration;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.metrics.C13332c;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.utils.ExtensionsKt;
import com.google.android.exoplayer2.C16311C;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.util.Locale;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p048C4.C0558f;
import p089E1.C0953M;
import p106Ei.C1151k0;
import p128Fj.C1464m;
import p151H0.C1852h;
import p151H0.C1853i;
import p170I.C2054G0;
import p212K.C3058w;
import p234L0.C3408a;
import p234L0.C3411d;
import p234L0.C3428u;
import p279N5.C3863S;
import p282N8.InterfaceC3945q;
import p292Nj.C4060K;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4292f;
import p368Rb.C5054I;
import p368Rb.C5068n;
import p377S.C5515B;
import p377S.C5559T0;
import p377S.C5584e;
import p377S.C5589f1;
import p377S.C5641x;
import p377S.C5647z;
import p377S.InterfaceC5512A;
import p388Sa.C5790a0;
import p389Sb.C6173x1;
import p418U.C6509L;
import p418U.C6512O;
import p436Uj.C6866A;
import p508Yb.C7967a;
import p539a0.C8364g;
import p568bc.C9916a;
import p568bc.C9921f;
import p568bc.C9922g;
import p710j8.C19361x;
import p710j8.C19363z;
import p710j8.EnumC19362y;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21240s;
import p902ui.C23535f;
import p920w0.C23907G0;
import p920w0.C23908G1;
import p920w0.C23995S5;
import p920w0.C24014V3;
import p920w0.C24103h1;
import p920w0.C24133l;
import p920w0.C24134l0;
import p920w0.C24167p1;
import p920w0.InterfaceC24042Z3;
import p984z0.C25519E1;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: k8.p0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C19828p0 {

    /* JADX INFO: renamed from: k8.p0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC21240s<InterfaceC5512A, C4292f, InterfaceC21222a<? extends Unit>, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C19361x f64089a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC3945q f64090b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC21233l<C19361x, Unit> f64091c;

        /* JADX WARN: Multi-variable type inference failed */
        public a(C19361x c19361x, InterfaceC3945q interfaceC3945q, InterfaceC21233l<? super C19361x, Unit> interfaceC21233l) {
            this.f64089a = c19361x;
            this.f64090b = interfaceC3945q;
            this.f64091c = interfaceC21233l;
        }

        @Override // p803oi.InterfaceC21240s
        /* JADX INFO: renamed from: k */
        public final Unit mo3070k(InterfaceC5512A interfaceC5512A, C4292f c4292f, InterfaceC21222a<? extends Unit> interfaceC21222a, InterfaceC25604n interfaceC25604n, Integer num) {
            int i10;
            InterfaceC5512A ModalBottomSheetDialog = interfaceC5512A;
            float f10 = c4292f.f14580a;
            InterfaceC21222a<? extends Unit> requestDismiss = interfaceC21222a;
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            int iIntValue = num.intValue();
            C19981l.m26525g(ModalBottomSheetDialog, "$this$ModalBottomSheetDialog");
            C19981l.m26525g(requestDismiss, "requestDismiss");
            if ((iIntValue & 6) == 0) {
                i10 = (interfaceC25604n2.mo31809O(ModalBottomSheetDialog) ? 4 : 2) | iIntValue;
            } else {
                i10 = iIntValue;
            }
            if ((iIntValue & 48) == 0) {
                i10 |= interfaceC25604n2.mo31814d(f10) ? 32 : 16;
            }
            if ((iIntValue & C13449BR.showDescription) == 0) {
                i10 |= interfaceC25604n2.mo31797C(requestDismiss) ? 256 : 128;
            }
            if ((i10 & 1171) == 1170 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C19828p0.m26320b(ModalBottomSheetDialog, this.f64089a, this.f64090b, this.f64091c, requestDismiss, new C4292f(f10), interfaceC25604n2, (i10 & 14) | (57344 & (i10 << 6)) | ((i10 << 12) & 458752), 0);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: k8.p0$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC5512A f64092a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC25623t0<C19361x> f64093b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C24167p1 f64094c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C6509L f64095d;

        public b(InterfaceC5512A interfaceC5512A, InterfaceC25623t0 interfaceC25623t0, C24167p1 c24167p1, C6509L c6509l) {
            this.f64092a = interfaceC5512A;
            this.f64093b = interfaceC25623t0;
            this.f64094c = c24167p1;
            this.f64095d = c6509l;
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C19782d0.m26302a(this.f64092a, this.f64093b, this.f64094c, this.f64095d, interfaceC25604n2, 48);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: k8.p0$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements InterfaceC24042Z3 {
        @Override // p920w0.InterfaceC24042Z3
        /* JADX INFO: renamed from: a */
        public final boolean mo26323a(long j10) {
            long epochMilli = LocalDate.now(ZoneId.systemDefault()).atStartOfDay(ZoneId.systemDefault()).withZoneSameLocal((ZoneId) ZoneOffset.UTC).toInstant().toEpochMilli();
            return j10 >= new C19361x(new Pair(Long.valueOf(epochMilli), Long.valueOf(epochMilli)), Integer.valueOf(EnumC19362y.Today.m25665e())).f61925a.getFirst().longValue();
        }
    }

    /* JADX INFO: renamed from: k8.p0$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C19361x f64096a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC3945q f64097b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC21233l<C19361x, Unit> f64098c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ InterfaceC25623t0<Boolean> f64099d;

        /* JADX WARN: Multi-variable type inference failed */
        public d(C19361x c19361x, InterfaceC3945q interfaceC3945q, InterfaceC21233l<? super C19361x, Unit> interfaceC21233l, InterfaceC25623t0<Boolean> interfaceC25623t0) {
            this.f64096a = c19361x;
            this.f64097b = interfaceC3945q;
            this.f64098c = interfaceC21233l;
            this.f64099d = interfaceC25623t0;
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
                InterfaceC4280i interfaceC4280iM4886b = C3058w.m4886b(C5589f1.m8190a(aVar, C19798h0.f63980a, C19798h0.f63981b), ((C9916a) interfaceC25604n2.mo31835y(C5068n.f17225d)).f36207q, ((C9921f) interfaceC25604n2.mo31835y(C5068n.f17227f)).f36225a);
                C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14532m, interfaceC25604n2, 0);
                int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
                InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
                InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM4886b, interfaceC25604n2);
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
                C25528H1.m31692c(c5647zM8244a, InterfaceC21000g.a.f68445f, interfaceC25604n2);
                C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n2);
                C25528H1.m31690a(interfaceC25604n2, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
                C25528H1.m31691b(interfaceC25604n2, InterfaceC21000g.a.f68447h);
                C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n2);
                C5515B c5515b = C5515B.f18790a;
                C0953M.m1662c(C5589f1.m8195f(aVar, C8476c.f29385a), interfaceC25604n2);
                interfaceC25604n2.mo31810P(-702778594);
                InterfaceC25623t0<Boolean> interfaceC25623t0 = this.f64099d;
                boolean zMo31809O = interfaceC25604n2.mo31809O(interfaceC25623t0);
                Object objMo31795A = interfaceC25604n2.mo31795A();
                if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                    objMo31795A = new C6173x1(interfaceC25623t0, 2);
                    interfaceC25604n2.mo31830t(objMo31795A);
                }
                interfaceC25604n2.mo31804J();
                InterfaceC21233l<C19361x, Unit> interfaceC21233l = this.f64098c;
                C19828p0.m26320b(c5515b, this.f64096a, this.f64097b, interfaceC21233l, (InterfaceC21222a) objMo31795A, null, interfaceC25604n2, 6, 16);
                interfaceC25604n2.mo31831u();
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: k8.p0$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ String f64100a;

        public e(String str) {
            this.f64100a = str;
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C23995S5.m30325b(this.f64100a, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((C9922g) interfaceC25604n2.mo31835y(C5068n.f17226e)).f36261o.m24823d(interfaceC25604n2), interfaceC25604n2, 0, 0, 131070);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m26319a(final InterfaceC25623t0<Boolean> interfaceC25623t0, final InterfaceC3945q interfaceC3945q, final C19361x c19361x, final InterfaceC21233l<? super C19361x, Unit> interfaceC21233l, InterfaceC21222a<Unit> interfaceC21222a, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        final InterfaceC21222a<Unit> interfaceC21222a2;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(567825854);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31809O(interfaceC25623t0) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31797C(interfaceC3945q) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31809O(c19361x) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c25613qMo31819i.mo31797C(interfaceC21233l) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c25613qMo31819i.mo31797C(interfaceC21222a) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((i11 & 9363) == 9362 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            interfaceC21222a2 = interfaceC21222a;
        } else {
            c25613qMo31819i.mo31810P(-374577230);
            boolean z10 = (i11 & 14) == 4;
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (z10 || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C3863S(interfaceC25623t0, 12);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            C1151k0.m1880c((InterfaceC21222a) objMo31795A, interfaceC21222a, 0L, C1853i.m3073c(-2042515243, true, new a(c19361x, interfaceC3945q, interfaceC21233l), c25613qMo31819i), c25613qMo31819i, ((i11 >> 9) & 112) | 3072);
            interfaceC21222a2 = interfaceC21222a;
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: k8.l0
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    C19828p0.m26319a(interfaceC25623t0, interfaceC3945q, c19361x, interfaceC21233l, interfaceC21222a2, (InterfaceC25604n) obj, C13017o.m16738m(i10 | 1));
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0205  */
    /* JADX WARN: Code duplicated, block: B:104:0x0213  */
    /* JADX WARN: Code duplicated, block: B:105:0x0215  */
    /* JADX WARN: Code duplicated, block: B:108:0x0237 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:109:0x0239  */
    /* JADX WARN: Code duplicated, block: B:112:0x0254  */
    /* JADX WARN: Code duplicated, block: B:113:0x0256  */
    /* JADX WARN: Code duplicated, block: B:117:0x0260  */
    /* JADX WARN: Code duplicated, block: B:120:0x026d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:121:0x026f  */
    /* JADX WARN: Code duplicated, block: B:125:0x0298  */
    /* JADX WARN: Code duplicated, block: B:127:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x00a0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:59:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:66:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:67:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:70:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:71:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:74:0x0145 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:77:0x014a  */
    /* JADX WARN: Code duplicated, block: B:80:0x0176  */
    /* JADX WARN: Code duplicated, block: B:82:0x0186  */
    /* JADX WARN: Code duplicated, block: B:86:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:88:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:89:0x01db  */
    /* JADX WARN: Code duplicated, block: B:91:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:92:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:94:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:95:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:97:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:98:0x01f9  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public static final void m26320b(final InterfaceC5512A interfaceC5512A, final C19361x c19361x, final InterfaceC3945q interfaceC3945q, final InterfaceC21233l<? super C19361x, Unit> interfaceC21233l, final InterfaceC21222a<Unit> interfaceC21222a, C4292f c4292f, InterfaceC25604n interfaceC25604n, final int i10, final int i11) {
        int i12;
        C4292f c4292f2;
        int i13;
        C4292f c4292f3;
        Object objMo31795A;
        InterfaceC25604n.a.C26305a c26305a;
        final InterfaceC25623t0 interfaceC25623t0;
        final c cVar;
        C19361x c19361x2;
        Long first;
        C19361x c19361x3;
        Long second;
        final C23535f c23535f;
        final Locale locale;
        boolean zMo31809O;
        Object objMo31795A2;
        c cVar2;
        final C24167p1 c24167p1;
        Long lM30417d;
        boolean z10;
        boolean zMo31809O2;
        Object objMo31795A3;
        boolean z11;
        boolean zMo31797C;
        Object objMo31795A4;
        final C4292f c4292f4;
        long jLongValue;
        Long lM30416c;
        Pair pair;
        C19361x c19361xM25670e;
        C19361x c19361xM25671f;
        C19361x c19361xM25669d;
        C19361x c19361xM25667b;
        C19361x c19361xM25668c;
        Pair pair2;
        C25550S0 c25550s0M31919a0;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1869600764);
        if ((i10 & 6) == 0) {
            i12 = (c25613qMo31819i.mo31809O(interfaceC5512A) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= c25613qMo31819i.mo31809O(c19361x) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i12 |= c25613qMo31819i.mo31797C(interfaceC3945q) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i12 |= c25613qMo31819i.mo31797C(interfaceC21233l) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i12 |= c25613qMo31819i.mo31797C(interfaceC21222a) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        int i14 = i11 & 16;
        if (i14 == 0) {
            if ((196608 & i10) == 0) {
                c4292f2 = c4292f;
                i12 |= c25613qMo31819i.mo31809O(c4292f2) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
            }
            i13 = i12;
            if ((74899 & i13) == 74898 || !c25613qMo31819i.mo31820j()) {
                if (i14 != 0) {
                    c4292f3 = null;
                } else {
                    c4292f3 = c4292f2;
                }
                c25613qMo31819i.mo31810P(174127176);
                objMo31795A = c25613qMo31819i.mo31795A();
                c26305a = InterfaceC25604n.a.f87992a;
                if (objMo31795A == c26305a) {
                    objMo31795A = C0558f.m1093h(c19361x);
                    c25613qMo31819i.mo31830t(objMo31795A);
                }
                interfaceC25623t0 = (InterfaceC25623t0) objMo31795A;
                c25613qMo31819i.m31917Y(false);
                cVar = new c();
                c19361x2 = (C19361x) interfaceC25623t0.getValue();
                if (c19361x2 != null) {
                    first = c19361x2.f61925a.getFirst();
                } else {
                    first = null;
                }
                c19361x3 = (C19361x) interfaceC25623t0.getValue();
                if (c19361x3 != null) {
                    second = c19361x3.f61925a.getSecond();
                } else {
                    second = null;
                }
                C5559T0 c5559t0 = C24103h1.f80975a;
                c23535f = C23907G0.f79967a;
                c25613qMo31819i.mo31810P(2088426481);
                locale = ((Configuration) c25613qMo31819i.mo31835y(AndroidCompositionLocals_androidKt.f30408a)).getLocales().get(0);
                c25613qMo31819i.mo31804J();
                Object[] objArr = new Object[0];
                C3428u c3428uM5312q = C3408a.m5312q(new C2054G0(cVar, 3, locale), new C6866A(3, (byte) 0));
                zMo31809O = c25613qMo31819i.mo31809O(first) | c25613qMo31819i.mo31809O(second) | c25613qMo31819i.mo31809O(first) | c25613qMo31819i.mo31797C(c23535f) | c25613qMo31819i.mo31815e(0) | c25613qMo31819i.mo31809O(cVar) | c25613qMo31819i.mo31797C(locale);
                objMo31795A2 = c25613qMo31819i.mo31795A();
                if (!zMo31809O || objMo31795A2 == c26305a) {
                    final Long l = first;
                    final Long l10 = second;
                    final Long l11 = first;
                    objMo31795A2 = new InterfaceC21222a() { // from class: w0.e1
                        @Override // p803oi.InterfaceC21222a
                        public final Object invoke() {
                            return new C24167p1(l11, l10, l, c23535f, 0, cVar, locale);
                        }
                    };
                    cVar2 = cVar;
                    c25613qMo31819i.mo31830t(objMo31795A2);
                } else {
                    cVar2 = cVar;
                }
                c24167p1 = (C24167p1) C3411d.m5321b(objArr, c3428uM5312q, (InterfaceC21222a) objMo31795A2, c25613qMo31819i, 0);
                c24167p1.f81395d.setValue(cVar2);
                lM30417d = c24167p1.m30417d();
                if (lM30417d != null) {
                    jLongValue = lM30417d.longValue();
                    lM30416c = c24167p1.m30416c();
                    Long lValueOf = Long.valueOf(jLongValue);
                    if (lM30416c != null) {
                        jLongValue = lM30416c.longValue();
                    }
                    pair = new Pair(lValueOf, Long.valueOf(jLongValue));
                    c19361xM25670e = C19363z.m25670e();
                    c19361xM25671f = C19363z.m25671f();
                    c19361xM25669d = C19363z.m25669d();
                    c19361xM25667b = C19363z.m25667b();
                    c19361xM25668c = C19363z.m25668c();
                    pair2 = new Pair(C19363z.m25666a(((Number) pair.getFirst()).longValue()), C19363z.m25666a(((Number) pair.getSecond()).longValue()));
                    if (!pair2.equals(c19361xM25670e.f61928d)) {
                        if (pair2.equals(c19361xM25671f.f61928d)) {
                            c19361xM25670e = c19361xM25671f;
                        } else if (pair2.equals(c19361xM25669d.f61928d)) {
                            c19361xM25670e = c19361xM25669d;
                        } else if (pair2.equals(c19361xM25667b.f61928d)) {
                            c19361xM25670e = c19361xM25667b;
                        } else if (pair2.equals(c19361xM25668c.f61928d)) {
                            c19361xM25670e = c19361xM25668c;
                        } else {
                            c19361xM25670e = new C19361x(pair, null);
                        }
                    }
                    interfaceC25623t0.setValue(c19361xM25670e);
                }
                C6509L c6509lM8762a = C6512O.m8762a(0, c25613qMo31819i, 3);
                if (interfaceC25623t0.getValue() != 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                C1852h c1852hM3073c = C1853i.m3073c(765833237, true, new b(interfaceC5512A, interfaceC25623t0, c24167p1, c6509lM8762a), c25613qMo31819i);
                c25613qMo31819i.mo31810P(174160912);
                zMo31809O2 = c25613qMo31819i.mo31809O(c24167p1) | c25613qMo31819i.mo31797C(interfaceC3945q);
                objMo31795A3 = c25613qMo31819i.mo31795A();
                if (zMo31809O2 || objMo31795A3 == c26305a) {
                    objMo31795A3 = new InterfaceC21222a() { // from class: k8.n0
                        @Override // p803oi.InterfaceC21222a
                        public final Object invoke() {
                            interfaceC25623t0.setValue(null);
                            c24167p1.m30419f(null, null);
                            C13332c.m16937h(interfaceC3945q, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.DELETE, "Clear", null, null, null, null, null, null, 992);
                            return Unit.f64582a;
                        }
                    };
                    c25613qMo31819i.mo31830t(objMo31795A3);
                }
                InterfaceC21222a interfaceC21222a2 = (InterfaceC21222a) objMo31795A3;
                c25613qMo31819i.m31917Y(false);
                c25613qMo31819i.mo31810P(174175817);
                if ((i13 & 7168) == 2048) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                zMo31797C = z11 | ((57344 & i13) == 16384) | c25613qMo31819i.mo31797C(interfaceC3945q);
                objMo31795A4 = c25613qMo31819i.mo31795A();
                if (zMo31797C || objMo31795A4 == c26305a) {
                    C19825o0 c19825o0 = new C19825o0(interfaceC21233l, interfaceC25623t0, interfaceC21222a, interfaceC3945q, 0);
                    c25613qMo31819i.mo31830t(c19825o0);
                    objMo31795A4 = c19825o0;
                }
                c25613qMo31819i.m31917Y(false);
                C4292f c4292f5 = c4292f3;
                C19794g0.m26307a(c1852hM3073c, z10, interfaceC21222a2, c6509lM8762a, (InterfaceC21222a) objMo31795A4, c4292f5, c25613qMo31819i, (458752 & i13) | 6);
                c4292f4 = c4292f5;
            } else {
                c25613qMo31819i.mo31803I();
                c4292f4 = c4292f2;
            }
            c25550s0M31919a0 = c25613qMo31819i.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: k8.i0
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM16738m = C13017o.m16738m(i10 | 1);
                        C4292f c4292f6 = c4292f4;
                        C19828p0.m26320b(interfaceC5512A, c19361x, interfaceC3945q, interfaceC21233l, interfaceC21222a, c4292f6, (InterfaceC25604n) obj, iM16738m, i11);
                        return Unit.f64582a;
                    }
                };
            }
        }
        i12 |= 196608;
        c4292f2 = c4292f;
        i13 = i12;
        if ((74899 & i13) == 74898) {
            if (i14 != 0) {
                c4292f3 = null;
            } else {
                c4292f3 = c4292f2;
            }
            c25613qMo31819i.mo31810P(174127176);
            objMo31795A = c25613qMo31819i.mo31795A();
            c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                objMo31795A = C0558f.m1093h(c19361x);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            interfaceC25623t0 = (InterfaceC25623t0) objMo31795A;
            c25613qMo31819i.m31917Y(false);
            cVar = new c();
            c19361x2 = (C19361x) interfaceC25623t0.getValue();
            if (c19361x2 != null) {
                first = c19361x2.f61925a.getFirst();
            } else {
                first = null;
            }
            c19361x3 = (C19361x) interfaceC25623t0.getValue();
            if (c19361x3 != null) {
                second = c19361x3.f61925a.getSecond();
            } else {
                second = null;
            }
            C5559T0 c5559t1 = C24103h1.f80975a;
            c23535f = C23907G0.f79967a;
            c25613qMo31819i.mo31810P(2088426481);
            locale = ((Configuration) c25613qMo31819i.mo31835y(AndroidCompositionLocals_androidKt.f30408a)).getLocales().get(0);
            c25613qMo31819i.mo31804J();
            Object[] objArr2 = new Object[0];
            C3428u c3428uM5312q2 = C3408a.m5312q(new C2054G0(cVar, 3, locale), new C6866A(3, (byte) 0));
            zMo31809O = c25613qMo31819i.mo31809O(first) | c25613qMo31819i.mo31809O(second) | c25613qMo31819i.mo31809O(first) | c25613qMo31819i.mo31797C(c23535f) | c25613qMo31819i.mo31815e(0) | c25613qMo31819i.mo31809O(cVar) | c25613qMo31819i.mo31797C(locale);
            objMo31795A2 = c25613qMo31819i.mo31795A();
            if (zMo31809O) {
                final Long l12 = first;
                final Long l13 = second;
                final Long l14 = first;
                objMo31795A2 = new InterfaceC21222a() { // from class: w0.e1
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        return new C24167p1(l14, l13, l12, c23535f, 0, cVar, locale);
                    }
                };
                cVar2 = cVar;
                c25613qMo31819i.mo31830t(objMo31795A2);
            } else {
                final Long l15 = first;
                final Long l16 = second;
                final Long l17 = first;
                objMo31795A2 = new InterfaceC21222a() { // from class: w0.e1
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        return new C24167p1(l17, l16, l15, c23535f, 0, cVar, locale);
                    }
                };
                cVar2 = cVar;
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            c24167p1 = (C24167p1) C3411d.m5321b(objArr2, c3428uM5312q2, (InterfaceC21222a) objMo31795A2, c25613qMo31819i, 0);
            c24167p1.f81395d.setValue(cVar2);
            lM30417d = c24167p1.m30417d();
            if (lM30417d != null) {
                jLongValue = lM30417d.longValue();
                lM30416c = c24167p1.m30416c();
                Long lValueOf2 = Long.valueOf(jLongValue);
                if (lM30416c != null) {
                    jLongValue = lM30416c.longValue();
                }
                pair = new Pair(lValueOf2, Long.valueOf(jLongValue));
                c19361xM25670e = C19363z.m25670e();
                c19361xM25671f = C19363z.m25671f();
                c19361xM25669d = C19363z.m25669d();
                c19361xM25667b = C19363z.m25667b();
                c19361xM25668c = C19363z.m25668c();
                pair2 = new Pair(C19363z.m25666a(((Number) pair.getFirst()).longValue()), C19363z.m25666a(((Number) pair.getSecond()).longValue()));
                if (!pair2.equals(c19361xM25670e.f61928d)) {
                    if (pair2.equals(c19361xM25671f.f61928d)) {
                        c19361xM25670e = c19361xM25671f;
                    } else if (pair2.equals(c19361xM25669d.f61928d)) {
                        c19361xM25670e = c19361xM25669d;
                    } else if (pair2.equals(c19361xM25667b.f61928d)) {
                        c19361xM25670e = c19361xM25667b;
                    } else if (pair2.equals(c19361xM25668c.f61928d)) {
                        c19361xM25670e = c19361xM25668c;
                    } else {
                        c19361xM25670e = new C19361x(pair, null);
                    }
                }
                interfaceC25623t0.setValue(c19361xM25670e);
            }
            C6509L c6509lM8762a2 = C6512O.m8762a(0, c25613qMo31819i, 3);
            if (interfaceC25623t0.getValue() != 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            C1852h c1852hM3073c2 = C1853i.m3073c(765833237, true, new b(interfaceC5512A, interfaceC25623t0, c24167p1, c6509lM8762a2), c25613qMo31819i);
            c25613qMo31819i.mo31810P(174160912);
            zMo31809O2 = c25613qMo31819i.mo31809O(c24167p1) | c25613qMo31819i.mo31797C(interfaceC3945q);
            objMo31795A3 = c25613qMo31819i.mo31795A();
            if (zMo31809O2) {
                objMo31795A3 = new InterfaceC21222a() { // from class: k8.n0
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        interfaceC25623t0.setValue(null);
                        c24167p1.m30419f(null, null);
                        C13332c.m16937h(interfaceC3945q, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.DELETE, "Clear", null, null, null, null, null, null, 992);
                        return Unit.f64582a;
                    }
                };
                c25613qMo31819i.mo31830t(objMo31795A3);
            } else {
                objMo31795A3 = new InterfaceC21222a() { // from class: k8.n0
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        interfaceC25623t0.setValue(null);
                        c24167p1.m30419f(null, null);
                        C13332c.m16937h(interfaceC3945q, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.DELETE, "Clear", null, null, null, null, null, null, 992);
                        return Unit.f64582a;
                    }
                };
                c25613qMo31819i.mo31830t(objMo31795A3);
            }
            InterfaceC21222a interfaceC21222a3 = (InterfaceC21222a) objMo31795A3;
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.mo31810P(174175817);
            if ((i13 & 7168) == 2048) {
                z11 = true;
            } else {
                z11 = false;
            }
            zMo31797C = z11 | ((57344 & i13) == 16384) | c25613qMo31819i.mo31797C(interfaceC3945q);
            objMo31795A4 = c25613qMo31819i.mo31795A();
            if (zMo31797C) {
                C19825o0 c19825o1 = new C19825o0(interfaceC21233l, interfaceC25623t0, interfaceC21222a, interfaceC3945q, 0);
                c25613qMo31819i.mo31830t(c19825o1);
                objMo31795A4 = c19825o1;
            } else {
                C19825o0 c19825o2 = new C19825o0(interfaceC21233l, interfaceC25623t0, interfaceC21222a, interfaceC3945q, 0);
                c25613qMo31819i.mo31830t(c19825o2);
                objMo31795A4 = c19825o2;
            }
            c25613qMo31819i.m31917Y(false);
            C4292f c4292f6 = c4292f3;
            C19794g0.m26307a(c1852hM3073c2, z10, interfaceC21222a3, c6509lM8762a2, (InterfaceC21222a) objMo31795A4, c4292f6, c25613qMo31819i, (458752 & i13) | 6);
            c4292f4 = c4292f6;
        } else {
            if (i14 != 0) {
                c4292f3 = null;
            } else {
                c4292f3 = c4292f2;
            }
            c25613qMo31819i.mo31810P(174127176);
            objMo31795A = c25613qMo31819i.mo31795A();
            c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                objMo31795A = C0558f.m1093h(c19361x);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            interfaceC25623t0 = (InterfaceC25623t0) objMo31795A;
            c25613qMo31819i.m31917Y(false);
            cVar = new c();
            c19361x2 = (C19361x) interfaceC25623t0.getValue();
            if (c19361x2 != null) {
                first = c19361x2.f61925a.getFirst();
            } else {
                first = null;
            }
            c19361x3 = (C19361x) interfaceC25623t0.getValue();
            if (c19361x3 != null) {
                second = c19361x3.f61925a.getSecond();
            } else {
                second = null;
            }
            C5559T0 c5559t2 = C24103h1.f80975a;
            c23535f = C23907G0.f79967a;
            c25613qMo31819i.mo31810P(2088426481);
            locale = ((Configuration) c25613qMo31819i.mo31835y(AndroidCompositionLocals_androidKt.f30408a)).getLocales().get(0);
            c25613qMo31819i.mo31804J();
            Object[] objArr3 = new Object[0];
            C3428u c3428uM5312q3 = C3408a.m5312q(new C2054G0(cVar, 3, locale), new C6866A(3, (byte) 0));
            zMo31809O = c25613qMo31819i.mo31809O(first) | c25613qMo31819i.mo31809O(second) | c25613qMo31819i.mo31809O(first) | c25613qMo31819i.mo31797C(c23535f) | c25613qMo31819i.mo31815e(0) | c25613qMo31819i.mo31809O(cVar) | c25613qMo31819i.mo31797C(locale);
            objMo31795A2 = c25613qMo31819i.mo31795A();
            if (zMo31809O) {
                final Long l18 = first;
                final Long l19 = second;
                final Long l110 = first;
                objMo31795A2 = new InterfaceC21222a() { // from class: w0.e1
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        return new C24167p1(l110, l19, l18, c23535f, 0, cVar, locale);
                    }
                };
                cVar2 = cVar;
                c25613qMo31819i.mo31830t(objMo31795A2);
            } else {
                final Long l111 = first;
                final Long l112 = second;
                final Long l113 = first;
                objMo31795A2 = new InterfaceC21222a() { // from class: w0.e1
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        return new C24167p1(l113, l112, l111, c23535f, 0, cVar, locale);
                    }
                };
                cVar2 = cVar;
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            c24167p1 = (C24167p1) C3411d.m5321b(objArr3, c3428uM5312q3, (InterfaceC21222a) objMo31795A2, c25613qMo31819i, 0);
            c24167p1.f81395d.setValue(cVar2);
            lM30417d = c24167p1.m30417d();
            if (lM30417d != null) {
                jLongValue = lM30417d.longValue();
                lM30416c = c24167p1.m30416c();
                Long lValueOf3 = Long.valueOf(jLongValue);
                if (lM30416c != null) {
                    jLongValue = lM30416c.longValue();
                }
                pair = new Pair(lValueOf3, Long.valueOf(jLongValue));
                c19361xM25670e = C19363z.m25670e();
                c19361xM25671f = C19363z.m25671f();
                c19361xM25669d = C19363z.m25669d();
                c19361xM25667b = C19363z.m25667b();
                c19361xM25668c = C19363z.m25668c();
                pair2 = new Pair(C19363z.m25666a(((Number) pair.getFirst()).longValue()), C19363z.m25666a(((Number) pair.getSecond()).longValue()));
                if (!pair2.equals(c19361xM25670e.f61928d)) {
                    if (pair2.equals(c19361xM25671f.f61928d)) {
                        c19361xM25670e = c19361xM25671f;
                    } else if (pair2.equals(c19361xM25669d.f61928d)) {
                        c19361xM25670e = c19361xM25669d;
                    } else if (pair2.equals(c19361xM25667b.f61928d)) {
                        c19361xM25670e = c19361xM25667b;
                    } else if (pair2.equals(c19361xM25668c.f61928d)) {
                        c19361xM25670e = c19361xM25668c;
                    } else {
                        c19361xM25670e = new C19361x(pair, null);
                    }
                }
                interfaceC25623t0.setValue(c19361xM25670e);
            }
            C6509L c6509lM8762a3 = C6512O.m8762a(0, c25613qMo31819i, 3);
            if (interfaceC25623t0.getValue() != 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            C1852h c1852hM3073c3 = C1853i.m3073c(765833237, true, new b(interfaceC5512A, interfaceC25623t0, c24167p1, c6509lM8762a3), c25613qMo31819i);
            c25613qMo31819i.mo31810P(174160912);
            zMo31809O2 = c25613qMo31819i.mo31809O(c24167p1) | c25613qMo31819i.mo31797C(interfaceC3945q);
            objMo31795A3 = c25613qMo31819i.mo31795A();
            if (zMo31809O2) {
                objMo31795A3 = new InterfaceC21222a() { // from class: k8.n0
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        interfaceC25623t0.setValue(null);
                        c24167p1.m30419f(null, null);
                        C13332c.m16937h(interfaceC3945q, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.DELETE, "Clear", null, null, null, null, null, null, 992);
                        return Unit.f64582a;
                    }
                };
                c25613qMo31819i.mo31830t(objMo31795A3);
            } else {
                objMo31795A3 = new InterfaceC21222a() { // from class: k8.n0
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        interfaceC25623t0.setValue(null);
                        c24167p1.m30419f(null, null);
                        C13332c.m16937h(interfaceC3945q, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.DELETE, "Clear", null, null, null, null, null, null, 992);
                        return Unit.f64582a;
                    }
                };
                c25613qMo31819i.mo31830t(objMo31795A3);
            }
            InterfaceC21222a interfaceC21222a4 = (InterfaceC21222a) objMo31795A3;
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.mo31810P(174175817);
            if ((i13 & 7168) == 2048) {
                z11 = true;
            } else {
                z11 = false;
            }
            zMo31797C = z11 | ((57344 & i13) == 16384) | c25613qMo31819i.mo31797C(interfaceC3945q);
            objMo31795A4 = c25613qMo31819i.mo31795A();
            if (zMo31797C) {
                C19825o0 c19825o3 = new C19825o0(interfaceC21233l, interfaceC25623t0, interfaceC21222a, interfaceC3945q, 0);
                c25613qMo31819i.mo31830t(c19825o3);
                objMo31795A4 = c19825o3;
            } else {
                C19825o0 c19825o4 = new C19825o0(interfaceC21233l, interfaceC25623t0, interfaceC21222a, interfaceC3945q, 0);
                c25613qMo31819i.mo31830t(c19825o4);
                objMo31795A4 = c19825o4;
            }
            c25613qMo31819i.m31917Y(false);
            C4292f c4292f7 = c4292f3;
            C19794g0.m26307a(c1852hM3073c3, z10, interfaceC21222a4, c6509lM8762a3, (InterfaceC21222a) objMo31795A4, c4292f7, c25613qMo31819i, (458752 & i13) | 6);
            c4292f4 = c4292f7;
        }
        c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: k8.i0
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    C4292f c4292f8 = c4292f4;
                    C19828p0.m26320b(interfaceC5512A, c19361x, interfaceC3945q, interfaceC21233l, interfaceC21222a, c4292f8, (InterfaceC25604n) obj, iM16738m, i11);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m26321c(final InterfaceC25623t0<Boolean> interfaceC25623t0, final InterfaceC3945q interfaceC3945q, final C19361x c19361x, final InterfaceC21233l<? super C19361x, Unit> interfaceC21233l, final InterfaceC21222a<Unit> interfaceC21222a, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(605590344);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31809O(interfaceC25623t0) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31797C(interfaceC3945q) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31809O(c19361x) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c25613qMo31819i.mo31797C(interfaceC21233l) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c25613qMo31819i.mo31797C(interfaceC21222a) ? 16384 : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((i11 & 9363) == 9362 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            c25613qMo31819i.mo31810P(754879732);
            boolean z10 = (i11 & 57344) == 16384;
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (z10 || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C1464m(interfaceC21222a, 13);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            C24133l.m30392d((InterfaceC21222a) objMo31795A, null, null, C1853i.m3073c(-648831614, true, new d(c19361x, interfaceC3945q, interfaceC21233l, interfaceC25623t0), c25613qMo31819i), c25613qMo31819i, 3072, 6);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: k8.m0
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    C19828p0.m26321c(interfaceC25623t0, interfaceC3945q, c19361x, interfaceC21233l, interfaceC21222a, (InterfaceC25604n) obj, C13017o.m16738m(i10 | 1));
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m26322d(final InterfaceC25623t0<Boolean> showSheet, final String filterLabel, final boolean z10, final InterfaceC21233l<? super C19361x, Unit> onUpdateSelection, final C19361x c19361x, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        boolean z11;
        C19981l.m26525g(showSheet, "showSheet");
        C19981l.m26525g(filterLabel, "filterLabel");
        C19981l.m26525g(onUpdateSelection, "onUpdateSelection");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(15756022);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31809O(showSheet) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31809O(filterLabel) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31813c(z10) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c25613qMo31819i.mo31797C(onUpdateSelection) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c25613qMo31819i.mo31809O(c19361x) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((i11 & 9363) == 9362 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            InterfaceC3945q interfaceC3945q = (InterfaceC3945q) c25613qMo31819i.mo31835y(C5068n.f17230i);
            InterfaceC4280i interfaceC4280iM19296b = ExtensionsKt.m19296b(InterfaceC4280i.a.f14547a, "concert_hub_date_filter_chip", c25613qMo31819i);
            boolean z12 = c19361x != null;
            float f10 = C23908G1.f79968a;
            C25519E1 c25519e1 = C5068n.f17225d;
            C24014V3 c24014v3M30283a = C23908G1.m30283a(((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36206p, ((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36216z, 0L, ((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36170J, ((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36202l, ((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36202l, c25613qMo31819i, 2428);
            C8364g c8364g = ((C9921f) c25613qMo31819i.mo31835y(C5068n.f17227f)).f36235k;
            c25613qMo31819i.mo31810P(-1698770895);
            int i12 = i11 & 14;
            boolean zMo31797C = c25613qMo31819i.mo31797C(interfaceC3945q) | (i12 == 4);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (zMo31797C || objMo31795A == c26305a) {
                objMo31795A = new C5790a0(showSheet, 2, interfaceC3945q);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            C24134l0.m30394b(z12, (InterfaceC21222a) objMo31795A, C1853i.m3073c(-1588273565, true, new e(filterLabel), c25613qMo31819i), interfaceC4280iM19296b, z10, null, c8364g, c24014v3M30283a, null, null, c25613qMo31819i, ((i11 << 6) & 57344) | C13449BR.showDescription, 3680);
            if (showSheet.getValue().booleanValue()) {
                c25613qMo31819i.mo31810P(-1698737379);
                boolean zMo31797C2 = c25613qMo31819i.mo31797C(interfaceC3945q);
                Object objMo31795A2 = c25613qMo31819i.mo31795A();
                if (zMo31797C2 || objMo31795A2 == c26305a) {
                    objMo31795A2 = new C7967a(interfaceC3945q, 4);
                    c25613qMo31819i.mo31830t(objMo31795A2);
                }
                InterfaceC21222a interfaceC21222a = (InterfaceC21222a) objMo31795A2;
                c25613qMo31819i.m31917Y(false);
                if (C5054I.m7345a(c25613qMo31819i)) {
                    c25613qMo31819i.mo31810P(-1120935708);
                    c25613qMo31819i.mo31810P(-1698719228);
                    boolean zMo31809O = c25613qMo31819i.mo31809O(interfaceC21222a) | (i12 == 4);
                    Object objMo31795A3 = c25613qMo31819i.mo31795A();
                    if (zMo31809O || objMo31795A3 == c26305a) {
                        z11 = false;
                        objMo31795A3 = new C19806j0(showSheet, 0, interfaceC21222a);
                        c25613qMo31819i.mo31830t(objMo31795A3);
                    } else {
                        z11 = false;
                    }
                    c25613qMo31819i.m31917Y(z11);
                    c25613qMo31819i = c25613qMo31819i;
                    m26321c(showSheet, interfaceC3945q, c19361x, onUpdateSelection, (InterfaceC21222a) objMo31795A3, c25613qMo31819i, ((i11 >> 6) & 896) | i12 | (i11 & 7168));
                    c25613qMo31819i.m31917Y(z11);
                } else {
                    c25613qMo31819i = c25613qMo31819i;
                    c25613qMo31819i.mo31810P(-1120554160);
                    m26319a(showSheet, interfaceC3945q, c19361x, onUpdateSelection, interfaceC21222a, c25613qMo31819i, ((i11 >> 6) & 896) | i12 | (i11 & 7168));
                    c25613qMo31819i.m31917Y(false);
                }
            } else {
                c25613qMo31819i = c25613qMo31819i;
            }
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: k8.k0
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    C19828p0.m26322d(showSheet, filterLabel, z10, onUpdateSelection, c19361x, (InterfaceC25604n) obj, C13017o.m16738m(i10 | 1));
                    return Unit.f64582a;
                }
            };
        }
    }
}
