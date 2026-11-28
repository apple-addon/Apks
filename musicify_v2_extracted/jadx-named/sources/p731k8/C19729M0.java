package p731k8;

import ac.C8476c;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.library.fragments.C12725N;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.metrics.C13332c;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.utils.ExtensionsKt;
import com.google.android.exoplayer2.C16311C;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p048C4.C0558f;
import p089E1.C0953M;
import p106Ei.C1151k0;
import p116F7.C1331n;
import p151H0.C1852h;
import p151H0.C1853i;
import p195J3.C2448C;
import p212K.C3058w;
import p282N8.InterfaceC3945q;
import p292Nj.C4060K;
import p293O.C4211f1;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4292f;
import p298O4.C4388u;
import p368Rb.C5051F;
import p368Rb.C5054I;
import p368Rb.C5068n;
import p377S.C5515B;
import p377S.C5584e;
import p377S.C5589f1;
import p377S.C5641x;
import p377S.C5647z;
import p377S.InterfaceC5512A;
import p437V.C6948t;
import p539a0.C8364g;
import p558b0.C9696l0;
import p568bc.C9916a;
import p568bc.C9921f;
import p568bc.C9922g;
import p710j8.C19327A;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21240s;
import p920w0.C23908G1;
import p920w0.C23995S5;
import p920w0.C24014V3;
import p920w0.C24133l;
import p920w0.C24134l0;
import p984z0.C25519E1;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: k8.M0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C19729M0 {

    /* JADX INFO: renamed from: k8.M0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ String f63682a;

        public a(String str) {
            this.f63682a = str;
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C23995S5.m30325b(this.f63682a, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((C9922g) interfaceC25604n2.mo31835y(C5068n.f17226e)).f36261o.m24823d(interfaceC25604n2), interfaceC25604n2, 0, 0, 131070);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: k8.M0$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC21240s<InterfaceC5512A, C4292f, InterfaceC21222a<? extends Unit>, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Set<C19327A> f63683a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ MediaEntity[] f63684b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC3945q f63685c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ InterfaceC21233l<Set<C19327A>, Unit> f63686d;

        public b(InterfaceC3945q interfaceC3945q, Set set, InterfaceC21233l interfaceC21233l, MediaEntity[] mediaEntityArr) {
            this.f63683a = set;
            this.f63684b = mediaEntityArr;
            this.f63685c = interfaceC3945q;
            this.f63686d = interfaceC21233l;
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
                C19729M0.m26284c(ModalBottomSheetDialog, this.f63683a, this.f63684b, this.f63685c, this.f63686d, requestDismiss, new C4292f(f10), interfaceC25604n2, (i10 & 14) | ((i10 << 9) & 458752) | ((i10 << 15) & 3670016), 0);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: k8.M0$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC21233l<C19327A, Unit> f63687a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ MediaEntity[] f63688b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC25623t0<Set<C19327A>> f63689c;

        /* JADX WARN: Multi-variable type inference failed */
        public c(InterfaceC21233l<? super C19327A, Unit> interfaceC21233l, MediaEntity[] mediaEntityArr, InterfaceC25623t0<Set<C19327A>> interfaceC25623t0) {
            this.f63687a = interfaceC21233l;
            this.f63688b = mediaEntityArr;
            this.f63689c = interfaceC25623t0;
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C19702D0.m26278a(this.f63689c.getValue(), this.f63687a, this.f63688b, interfaceC25604n2, 48);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: k8.M0$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Set<C19327A> f63690a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ MediaEntity[] f63691b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC3945q f63692c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ InterfaceC21233l<Set<C19327A>, Unit> f63693d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC21222a<Unit> f63694e;

        /* JADX WARN: Multi-variable type inference failed */
        public d(Set<C19327A> set, MediaEntity[] mediaEntityArr, InterfaceC3945q interfaceC3945q, InterfaceC21233l<? super Set<C19327A>, Unit> interfaceC21233l, InterfaceC21222a<Unit> interfaceC21222a) {
            this.f63690a = set;
            this.f63691b = mediaEntityArr;
            this.f63692c = interfaceC3945q;
            this.f63693d = interfaceC21233l;
            this.f63694e = interfaceC21222a;
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
                InterfaceC4280i interfaceC4280iM4886b = C3058w.m4886b(C5589f1.m8190a(aVar, C19714H0.f63587a, C19714H0.f63588b), ((C9916a) interfaceC25604n2.mo31835y(C5068n.f17225d)).f36207q, ((C9921f) interfaceC25604n2.mo31835y(C5068n.f17227f)).f36225a);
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
                C19729M0.m26284c(c5515b, this.f63690a, this.f63691b, this.f63692c, this.f63693d, this.f63694e, null, interfaceC25604n2, 6, 32);
                interfaceC25604n2.mo31831u();
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m26282a(String filterLabel, boolean z10, Set<C19327A> genreFilterState, InterfaceC21233l<? super Set<C19327A>, Unit> onUpdateSelection, MediaEntity[] mediaEntityArr, InterfaceC21222a<Unit> showGenresBottomSheet, InterfaceC21222a<Unit> dismissGenresBottomSheet, InterfaceC25604n interfaceC25604n, int i10) {
        int i11;
        C19981l.m26525g(filterLabel, "filterLabel");
        C19981l.m26525g(genreFilterState, "genreFilterState");
        C19981l.m26525g(onUpdateSelection, "onUpdateSelection");
        C19981l.m26525g(showGenresBottomSheet, "showGenresBottomSheet");
        C19981l.m26525g(dismissGenresBottomSheet, "dismissGenresBottomSheet");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(661233397);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31809O(filterLabel) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31813c(z10) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31797C(genreFilterState) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c25613qMo31819i.mo31797C(onUpdateSelection) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c25613qMo31819i.mo31797C(mediaEntityArr) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i10) == 0) {
            i11 |= c25613qMo31819i.mo31797C(showGenresBottomSheet) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i10) == 0) {
            i11 |= c25613qMo31819i.mo31797C(dismissGenresBottomSheet) ? 1048576 : 524288;
        }
        if ((599187 & i11) == 599186 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            InterfaceC3945q interfaceC3945q = (InterfaceC3945q) c25613qMo31819i.mo31835y(C5068n.f17230i);
            InterfaceC4280i interfaceC4280iM19296b = ExtensionsKt.m19296b(InterfaceC4280i.a.f14547a, "concert_hub_genre_filter_chip", c25613qMo31819i);
            boolean z11 = !genreFilterState.isEmpty();
            float f10 = C23908G1.f79968a;
            C25519E1 c25519e1 = C5068n.f17225d;
            C24014V3 c24014v3M30283a = C23908G1.m30283a(((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36206p, ((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36216z, ((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36163C, ((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36170J, ((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36202l, ((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36202l, c25613qMo31819i, 2412);
            C8364g c8364g = ((C9921f) c25613qMo31819i.mo31835y(C5068n.f17227f)).f36235k;
            c25613qMo31819i.mo31810P(663290395);
            boolean zMo31797C = c25613qMo31819i.mo31797C(interfaceC3945q) | ((458752 & i11) == 131072);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (zMo31797C || objMo31795A == c26305a) {
                objMo31795A = new C5051F(showGenresBottomSheet, 3, interfaceC3945q);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            C24134l0.m30394b(z11, (InterfaceC21222a) objMo31795A, C1853i.m3073c(47076706, true, new a(filterLabel), c25613qMo31819i), interfaceC4280iM19296b, z10, null, c8364g, c24014v3M30283a, null, null, c25613qMo31819i, ((i11 << 9) & 57344) | C13449BR.showDescription, 3680);
            if (mediaEntityArr != null) {
                c25613qMo31819i.mo31810P(663325775);
                boolean zMo31797C2 = c25613qMo31819i.mo31797C(interfaceC3945q);
                Object objMo31795A2 = c25613qMo31819i.mo31795A();
                if (zMo31797C2 || objMo31795A2 == c26305a) {
                    objMo31795A2 = new C4388u(interfaceC3945q, 8);
                    c25613qMo31819i.mo31830t(objMo31795A2);
                }
                InterfaceC21222a interfaceC21222a = (InterfaceC21222a) objMo31795A2;
                c25613qMo31819i.m31917Y(false);
                if (C5054I.m7345a(c25613qMo31819i)) {
                    c25613qMo31819i.mo31810P(-911439760);
                    c25613qMo31819i.mo31810P(663345646);
                    boolean zMo31809O = c25613qMo31819i.mo31809O(interfaceC21222a) | ((3670016 & i11) == 1048576);
                    Object objMo31795A3 = c25613qMo31819i.mo31795A();
                    if (zMo31809O || objMo31795A3 == c26305a) {
                        objMo31795A3 = new C12725N(dismissGenresBottomSheet, 2, interfaceC21222a);
                        c25613qMo31819i.mo31830t(objMo31795A3);
                    }
                    InterfaceC21222a interfaceC21222a2 = (InterfaceC21222a) objMo31795A3;
                    c25613qMo31819i.m31917Y(false);
                    int i12 = i11 >> 6;
                    c25613qMo31819i = c25613qMo31819i;
                    m26285d(interfaceC3945q, genreFilterState, mediaEntityArr, onUpdateSelection, dismissGenresBottomSheet, interfaceC21222a2, c25613qMo31819i, (i12 & 57344) | ((i11 >> 3) & 112) | (i12 & 896) | (i11 & 7168));
                    c25613qMo31819i.m31917Y(false);
                } else {
                    c25613qMo31819i = c25613qMo31819i;
                    c25613qMo31819i.mo31810P(-910981921);
                    int i13 = i11 >> 6;
                    m26283b(interfaceC3945q, genreFilterState, mediaEntityArr, onUpdateSelection, dismissGenresBottomSheet, interfaceC21222a, c25613qMo31819i, ((i11 >> 3) & 112) | (i13 & 896) | (i11 & 7168) | (i13 & 57344));
                    c25613qMo31819i.m31917Y(false);
                }
            } else {
                c25613qMo31819i = c25613qMo31819i;
            }
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C9696l0(filterLabel, z10, genreFilterState, onUpdateSelection, mediaEntityArr, showGenresBottomSheet, dismissGenresBottomSheet, i10);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m26283b(InterfaceC3945q interfaceC3945q, Set<C19327A> set, MediaEntity[] mediaEntityArr, InterfaceC21233l<? super Set<C19327A>, Unit> interfaceC21233l, InterfaceC21222a<Unit> interfaceC21222a, InterfaceC21222a<Unit> interfaceC21222a2, InterfaceC25604n interfaceC25604n, int i10) {
        int i11;
        InterfaceC21222a<Unit> interfaceC21222a3;
        InterfaceC21222a<Unit> interfaceC21222a4;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-2125521739);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31797C(interfaceC3945q) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31797C(set) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31797C(mediaEntityArr) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c25613qMo31819i.mo31797C(interfaceC21233l) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c25613qMo31819i.mo31797C(interfaceC21222a) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i10) == 0) {
            i11 |= c25613qMo31819i.mo31797C(interfaceC21222a2) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((74899 & i11) == 74898 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            interfaceC21222a4 = interfaceC21222a2;
            interfaceC21222a3 = interfaceC21222a;
        } else {
            int i12 = i11 >> 12;
            C1151k0.m1880c(interfaceC21222a, interfaceC21222a2, 0L, C1853i.m3073c(1907511692, true, new b(interfaceC3945q, set, interfaceC21233l, mediaEntityArr), c25613qMo31819i), c25613qMo31819i, (i12 & 14) | 3072 | (i12 & 112));
            interfaceC21222a3 = interfaceC21222a;
            interfaceC21222a4 = interfaceC21222a2;
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C19723K0(interfaceC3945q, set, mediaEntityArr, interfaceC21233l, interfaceC21222a3, interfaceC21222a4, i10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:55:0x009a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x009c  */
    /* JADX WARN: Code duplicated, block: B:57:0x009f  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:63:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:66:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:67:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:70:0x0102  */
    /* JADX WARN: Code duplicated, block: B:71:0x0105  */
    /* JADX WARN: Code duplicated, block: B:74:0x0114 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:75:0x0116  */
    /* JADX WARN: Code duplicated, block: B:78:0x0134 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:79:0x0136  */
    /* JADX WARN: Code duplicated, block: B:83:0x0158  */
    /* JADX WARN: Code duplicated, block: B:85:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: c */
    public static final void m26284c(final InterfaceC5512A interfaceC5512A, final Set<C19327A> set, final MediaEntity[] mediaEntityArr, final InterfaceC3945q interfaceC3945q, final InterfaceC21233l<? super Set<C19327A>, Unit> interfaceC21233l, final InterfaceC21222a<Unit> interfaceC21222a, C4292f c4292f, InterfaceC25604n interfaceC25604n, final int i10, final int i11) {
        int i12;
        C4292f c4292f2;
        C4292f c4292f3;
        Object objMo31795A;
        InterfaceC25604n.a.C26305a c26305a;
        final InterfaceC25623t0 interfaceC25623t0;
        Object objM3855d;
        boolean z10;
        boolean z11;
        boolean zMo31797C;
        Object objMo31795A2;
        boolean zMo31797C2;
        Object objMo31795A3;
        final C4292f c4292f4;
        C25550S0 c25550s0M31919a0;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1991079054);
        if ((i10 & 48) == 0) {
            i12 = (c25613qMo31819i.mo31797C(set) ? 32 : 16) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i12 |= c25613qMo31819i.mo31797C(mediaEntityArr) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i12 |= c25613qMo31819i.mo31797C(interfaceC3945q) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i12 |= c25613qMo31819i.mo31797C(interfaceC21233l) ? 16384 : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i10) == 0) {
            i12 |= c25613qMo31819i.mo31797C(interfaceC21222a) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        int i13 = i11 & 32;
        if (i13 == 0) {
            if ((1572864 & i10) == 0) {
                c4292f2 = c4292f;
                i12 |= c25613qMo31819i.mo31809O(c4292f2) ? 1048576 : 524288;
            }
            if ((599185 & i12) == 599184 || !c25613qMo31819i.mo31820j()) {
                if (i13 != 0) {
                    c4292f3 = null;
                } else {
                    c4292f3 = c4292f2;
                }
                c25613qMo31819i.mo31810P(1007483090);
                objMo31795A = c25613qMo31819i.mo31795A();
                c26305a = InterfaceC25604n.a.f87992a;
                if (objMo31795A == c26305a) {
                    objMo31795A = C0558f.m1093h(set);
                    c25613qMo31819i.mo31830t(objMo31795A);
                }
                interfaceC25623t0 = (InterfaceC25623t0) objMo31795A;
                objM3855d = C2448C.m3855d(1007485322, c25613qMo31819i, false);
                if (objM3855d == c26305a) {
                    objM3855d = new C4211f1(interfaceC25623t0, 2);
                    c25613qMo31819i.mo31830t(objM3855d);
                }
                c25613qMo31819i.m31917Y(false);
                boolean z12 = !((Set) interfaceC25623t0.getValue()).isEmpty();
                C1852h c1852hM3073c = C1853i.m3073c(1073698720, true, new c((InterfaceC21233l) objM3855d, mediaEntityArr, interfaceC25623t0), c25613qMo31819i);
                c25613qMo31819i.mo31810P(1007500473);
                if ((i12 & 57344) == 16384) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if ((458752 & i12) == 131072) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                zMo31797C = z10 | z11 | c25613qMo31819i.mo31797C(interfaceC3945q);
                objMo31795A2 = c25613qMo31819i.mo31795A();
                if (zMo31797C || objMo31795A2 == c26305a) {
                    objMo31795A2 = new InterfaceC21222a() { // from class: k8.L0
                        @Override // p803oi.InterfaceC21222a
                        public final Object invoke() {
                            interfaceC21233l.invoke((Set) interfaceC25623t0.getValue());
                            interfaceC21222a.invoke();
                            C13332c.m16937h(interfaceC3945q, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.SUBMIT, "ShowConcerts", null, null, null, null, null, null, 1008);
                            return Unit.f64582a;
                        }
                    };
                    c25613qMo31819i.mo31830t(objMo31795A2);
                }
                InterfaceC21222a interfaceC21222a2 = (InterfaceC21222a) objMo31795A2;
                c25613qMo31819i.m31917Y(false);
                c25613qMo31819i.mo31810P(1007513898);
                zMo31797C2 = c25613qMo31819i.mo31797C(interfaceC3945q);
                objMo31795A3 = c25613qMo31819i.mo31795A();
                if (zMo31797C2 || objMo31795A3 == c26305a) {
                    objMo31795A3 = new C6948t(interfaceC3945q, 1, interfaceC25623t0);
                    c25613qMo31819i.mo31830t(objMo31795A3);
                }
                c25613qMo31819i.m31917Y(false);
                C19711G0.m26279a(c1852hM3073c, interfaceC21222a2, z12, (InterfaceC21222a) objMo31795A3, c4292f3, c25613qMo31819i, ((i12 >> 6) & 57344) | 6);
                c4292f4 = c4292f3;
            } else {
                c25613qMo31819i.mo31803I();
                c4292f4 = c4292f2;
            }
            c25550s0M31919a0 = c25613qMo31819i.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: k8.I0
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM16738m = C13017o.m16738m(i10 | 1);
                        C4292f c4292f5 = c4292f4;
                        C19729M0.m26284c(interfaceC5512A, set, mediaEntityArr, interfaceC3945q, interfaceC21233l, interfaceC21222a, c4292f5, (InterfaceC25604n) obj, iM16738m, i11);
                        return Unit.f64582a;
                    }
                };
            }
        }
        i12 |= 1572864;
        c4292f2 = c4292f;
        if ((599185 & i12) == 599184) {
            if (i13 != 0) {
                c4292f3 = null;
            } else {
                c4292f3 = c4292f2;
            }
            c25613qMo31819i.mo31810P(1007483090);
            objMo31795A = c25613qMo31819i.mo31795A();
            c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                objMo31795A = C0558f.m1093h(set);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            interfaceC25623t0 = (InterfaceC25623t0) objMo31795A;
            objM3855d = C2448C.m3855d(1007485322, c25613qMo31819i, false);
            if (objM3855d == c26305a) {
                objM3855d = new C4211f1(interfaceC25623t0, 2);
                c25613qMo31819i.mo31830t(objM3855d);
            }
            c25613qMo31819i.m31917Y(false);
            boolean z13 = !((Set) interfaceC25623t0.getValue()).isEmpty();
            C1852h c1852hM3073c2 = C1853i.m3073c(1073698720, true, new c((InterfaceC21233l) objM3855d, mediaEntityArr, interfaceC25623t0), c25613qMo31819i);
            c25613qMo31819i.mo31810P(1007500473);
            if ((i12 & 57344) == 16384) {
                z10 = true;
            } else {
                z10 = false;
            }
            if ((458752 & i12) == 131072) {
                z11 = true;
            } else {
                z11 = false;
            }
            zMo31797C = z10 | z11 | c25613qMo31819i.mo31797C(interfaceC3945q);
            objMo31795A2 = c25613qMo31819i.mo31795A();
            if (zMo31797C) {
                objMo31795A2 = new InterfaceC21222a() { // from class: k8.L0
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        interfaceC21233l.invoke((Set) interfaceC25623t0.getValue());
                        interfaceC21222a.invoke();
                        C13332c.m16937h(interfaceC3945q, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.SUBMIT, "ShowConcerts", null, null, null, null, null, null, 1008);
                        return Unit.f64582a;
                    }
                };
                c25613qMo31819i.mo31830t(objMo31795A2);
            } else {
                objMo31795A2 = new InterfaceC21222a() { // from class: k8.L0
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        interfaceC21233l.invoke((Set) interfaceC25623t0.getValue());
                        interfaceC21222a.invoke();
                        C13332c.m16937h(interfaceC3945q, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.SUBMIT, "ShowConcerts", null, null, null, null, null, null, 1008);
                        return Unit.f64582a;
                    }
                };
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            InterfaceC21222a interfaceC21222a3 = (InterfaceC21222a) objMo31795A2;
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.mo31810P(1007513898);
            zMo31797C2 = c25613qMo31819i.mo31797C(interfaceC3945q);
            objMo31795A3 = c25613qMo31819i.mo31795A();
            if (zMo31797C2) {
                objMo31795A3 = new C6948t(interfaceC3945q, 1, interfaceC25623t0);
                c25613qMo31819i.mo31830t(objMo31795A3);
            } else {
                objMo31795A3 = new C6948t(interfaceC3945q, 1, interfaceC25623t0);
                c25613qMo31819i.mo31830t(objMo31795A3);
            }
            c25613qMo31819i.m31917Y(false);
            C19711G0.m26279a(c1852hM3073c2, interfaceC21222a3, z13, (InterfaceC21222a) objMo31795A3, c4292f3, c25613qMo31819i, ((i12 >> 6) & 57344) | 6);
            c4292f4 = c4292f3;
        } else {
            if (i13 != 0) {
                c4292f3 = null;
            } else {
                c4292f3 = c4292f2;
            }
            c25613qMo31819i.mo31810P(1007483090);
            objMo31795A = c25613qMo31819i.mo31795A();
            c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                objMo31795A = C0558f.m1093h(set);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            interfaceC25623t0 = (InterfaceC25623t0) objMo31795A;
            objM3855d = C2448C.m3855d(1007485322, c25613qMo31819i, false);
            if (objM3855d == c26305a) {
                objM3855d = new C4211f1(interfaceC25623t0, 2);
                c25613qMo31819i.mo31830t(objM3855d);
            }
            c25613qMo31819i.m31917Y(false);
            boolean z14 = !((Set) interfaceC25623t0.getValue()).isEmpty();
            C1852h c1852hM3073c3 = C1853i.m3073c(1073698720, true, new c((InterfaceC21233l) objM3855d, mediaEntityArr, interfaceC25623t0), c25613qMo31819i);
            c25613qMo31819i.mo31810P(1007500473);
            if ((i12 & 57344) == 16384) {
                z10 = true;
            } else {
                z10 = false;
            }
            if ((458752 & i12) == 131072) {
                z11 = true;
            } else {
                z11 = false;
            }
            zMo31797C = z10 | z11 | c25613qMo31819i.mo31797C(interfaceC3945q);
            objMo31795A2 = c25613qMo31819i.mo31795A();
            if (zMo31797C) {
                objMo31795A2 = new InterfaceC21222a() { // from class: k8.L0
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        interfaceC21233l.invoke((Set) interfaceC25623t0.getValue());
                        interfaceC21222a.invoke();
                        C13332c.m16937h(interfaceC3945q, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.SUBMIT, "ShowConcerts", null, null, null, null, null, null, 1008);
                        return Unit.f64582a;
                    }
                };
                c25613qMo31819i.mo31830t(objMo31795A2);
            } else {
                objMo31795A2 = new InterfaceC21222a() { // from class: k8.L0
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        interfaceC21233l.invoke((Set) interfaceC25623t0.getValue());
                        interfaceC21222a.invoke();
                        C13332c.m16937h(interfaceC3945q, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.SUBMIT, "ShowConcerts", null, null, null, null, null, null, 1008);
                        return Unit.f64582a;
                    }
                };
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            InterfaceC21222a interfaceC21222a4 = (InterfaceC21222a) objMo31795A2;
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.mo31810P(1007513898);
            zMo31797C2 = c25613qMo31819i.mo31797C(interfaceC3945q);
            objMo31795A3 = c25613qMo31819i.mo31795A();
            if (zMo31797C2) {
                objMo31795A3 = new C6948t(interfaceC3945q, 1, interfaceC25623t0);
                c25613qMo31819i.mo31830t(objMo31795A3);
            } else {
                objMo31795A3 = new C6948t(interfaceC3945q, 1, interfaceC25623t0);
                c25613qMo31819i.mo31830t(objMo31795A3);
            }
            c25613qMo31819i.m31917Y(false);
            C19711G0.m26279a(c1852hM3073c3, interfaceC21222a4, z14, (InterfaceC21222a) objMo31795A3, c4292f3, c25613qMo31819i, ((i12 >> 6) & 57344) | 6);
            c4292f4 = c4292f3;
        }
        c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: k8.I0
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    C4292f c4292f5 = c4292f4;
                    C19729M0.m26284c(interfaceC5512A, set, mediaEntityArr, interfaceC3945q, interfaceC21233l, interfaceC21222a, c4292f5, (InterfaceC25604n) obj, iM16738m, i11);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m26285d(final InterfaceC3945q interfaceC3945q, final Set<C19327A> set, final MediaEntity[] mediaEntityArr, final InterfaceC21233l<? super Set<C19327A>, Unit> interfaceC21233l, final InterfaceC21222a<Unit> interfaceC21222a, final InterfaceC21222a<Unit> interfaceC21222a2, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1782032917);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31797C(interfaceC3945q) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31797C(set) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31797C(mediaEntityArr) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c25613qMo31819i.mo31797C(interfaceC21233l) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c25613qMo31819i.mo31797C(interfaceC21222a) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i10) == 0) {
            i11 |= c25613qMo31819i.mo31797C(interfaceC21222a2) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((74899 & i11) == 74898 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            c25613qMo31819i.mo31810P(-188062037);
            boolean z10 = (i11 & 458752) == 131072;
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (z10 || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C1331n(interfaceC21222a2, 8);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            C24133l.m30392d((InterfaceC21222a) objMo31795A, null, null, C1853i.m3073c(-1320944945, true, new d(set, mediaEntityArr, interfaceC3945q, interfaceC21233l, interfaceC21222a), c25613qMo31819i), c25613qMo31819i, 3072, 6);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: k8.J0
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    C19729M0.m26285d(interfaceC3945q, set, mediaEntityArr, interfaceC21233l, interfaceC21222a, interfaceC21222a2, (InterfaceC25604n) obj, C13017o.m16738m(i10 | 1));
                    return Unit.f64582a;
                }
            };
        }
    }
}
