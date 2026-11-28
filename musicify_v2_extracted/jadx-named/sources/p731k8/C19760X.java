package p731k8;

import com.apple.android.music.concerts.InterfaceC12265l;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.utils.ExtensionsKt;
import com.google.android.exoplayer2.C16311C;
import java.lang.reflect.Method;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p032Ba.C0322j0;
import p151H0.C1853i;
import p195J3.C2444A;
import p282N8.C3932d;
import p282N8.InterfaceC3945q;
import p294O0.InterfaceC4280i;
import p368Rb.C5068n;
import p389Sb.C5852E1;
import p389Sb.C6045f1;
import p418U.C6509L;
import p418U.C6512O;
import p437V.C6905F;
import p568bc.C9920e;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p803oi.InterfaceC21240s;
import p984z0.C25550S0;
import p984z0.C25555V;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: k8.X */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C19760X {
    /* JADX WARN: Code duplicated, block: B:84:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:88:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public static final void m26297a(final InterfaceC12265l uiState, final InterfaceC25623t0 showTicketSheetState, final InterfaceC21233l onLinkClicked, final InterfaceC21240s onAddToCalendarClicked, final InterfaceC21233l onVenueLocationClicked, final InterfaceC21233l onSetListCardClicked, final InterfaceC21233l onPlayableContentPlayed, final InterfaceC21237p onHeaderClicked, final InterfaceC21238q onLockupClicked, final InterfaceC21238q onLockupLongClicked, final List list, final InterfaceC21222a onClickOptionOverflow, InterfaceC25604n interfaceC25604n, final int i10) {
        C25613q c25613q;
        C25550S0 c25550s0M31919a0;
        C19981l.m26525g(uiState, "uiState");
        C19981l.m26525g(showTicketSheetState, "showTicketSheetState");
        C19981l.m26525g(onLinkClicked, "onLinkClicked");
        C19981l.m26525g(onAddToCalendarClicked, "onAddToCalendarClicked");
        C19981l.m26525g(onVenueLocationClicked, "onVenueLocationClicked");
        C19981l.m26525g(onSetListCardClicked, "onSetListCardClicked");
        C19981l.m26525g(onPlayableContentPlayed, "onPlayableContentPlayed");
        C19981l.m26525g(onHeaderClicked, "onHeaderClicked");
        C19981l.m26525g(onLockupClicked, "onLockupClicked");
        C19981l.m26525g(onLockupLongClicked, "onLockupLongClicked");
        C19981l.m26525g(onClickOptionOverflow, "onClickOptionOverflow");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1298846143);
        int i11 = i10 | (c25613qMo31819i.mo31809O(uiState) ? 4 : 2) | (c25613qMo31819i.mo31809O(showTicketSheetState) ? 32 : 16) | (c25613qMo31819i.mo31797C(onLinkClicked) ? 256 : 128) | (c25613qMo31819i.mo31797C(onAddToCalendarClicked) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c25613qMo31819i.mo31797C(onVenueLocationClicked) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ) | (c25613qMo31819i.mo31797C(onSetListCardClicked) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE) | (c25613qMo31819i.mo31797C(onPlayableContentPlayed) ? 1048576 : 524288) | (c25613qMo31819i.mo31797C(onHeaderClicked) ? 8388608 : 4194304) | (c25613qMo31819i.mo31797C(onLockupClicked) ? 67108864 : 33554432) | (c25613qMo31819i.mo31797C(onLockupLongClicked) ? 536870912 : 268435456);
        int i12 = (c25613qMo31819i.mo31797C(list) ? (char) 4 : (char) 2) | (c25613qMo31819i.mo31797C(onClickOptionOverflow) ? ' ' : (char) 16);
        if ((i11 & 306783379) == 306783378 && (i12 & 19) == 18 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            InterfaceC3945q interfaceC3945q = (InterfaceC3945q) c25613qMo31819i.mo31835y(C5068n.f17230i);
            C3932d f27290a = interfaceC3945q.getF27290a();
            T value = showTicketSheetState.getValue();
            c25613qMo31819i.mo31810P(1644804965);
            boolean zMo31797C = ((i11 & 112) == 32) | c25613qMo31819i.mo31797C(interfaceC3945q);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (zMo31797C || objMo31795A == c26305a) {
                objMo31795A = new C6905F(showTicketSheetState, 3, interfaceC3945q);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            C25555V.m31750c(value, (InterfaceC21233l) objMo31795A, c25613qMo31819i);
            c25613qMo31819i.mo31810P(1644817353);
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (objMo31795A2 == c26305a) {
                Method enclosingMethod = C19754V.class.getEnclosingMethod();
                objMo31795A2 = enclosingMethod != null ? enclosingMethod.getName() : null;
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            c25613qMo31819i.m31917Y(false);
            if (!(uiState instanceof InterfaceC12265l.b)) {
                if (uiState instanceof InterfaceC12265l.a) {
                    c25613qMo31819i.mo31810P(-549936233);
                    C6045f1.m8398d(((InterfaceC12265l.a) uiState).f44085a, null, c25613qMo31819i, 0, 2);
                    c25613qMo31819i.m31917Y(false);
                } else {
                    if (!(uiState instanceof InterfaceC12265l.c)) {
                        throw C2444A.m3845a(1644835343, c25613qMo31819i, false);
                    }
                    c25613qMo31819i.mo31810P(-549320015);
                    C6509L c6509lM8762a = C6512O.m8762a(0, c25613qMo31819i, 3);
                    C0322j0.f1125a.m550g(c6509lM8762a, c25613qMo31819i, C13449BR.textColorOverride);
                    c25613q = c25613qMo31819i;
                    C9920e.m14195b(true, C1853i.m3073c(965280145, true, new C19751U(uiState, c6509lM8762a, showTicketSheetState, interfaceC3945q, onLinkClicked, onPlayableContentPlayed, onAddToCalendarClicked, onVenueLocationClicked, onSetListCardClicked, f27290a, onHeaderClicked, onLockupClicked, onLockupLongClicked, list, onClickOptionOverflow), c25613q), c25613q, 54, 0);
                    c25613q.m31917Y(false);
                }
                c25550s0M31919a0 = c25613q.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new InterfaceC21237p(showTicketSheetState, onLinkClicked, onAddToCalendarClicked, onVenueLocationClicked, onSetListCardClicked, onPlayableContentPlayed, onHeaderClicked, onLockupClicked, onLockupLongClicked, list, onClickOptionOverflow, i10) { // from class: k8.D

                        /* JADX INFO: renamed from: b */
                        public final /* synthetic */ InterfaceC25623t0 f63531b;

                        /* JADX INFO: renamed from: c */
                        public final /* synthetic */ InterfaceC21233l f63532c;

                        /* JADX INFO: renamed from: d */
                        public final /* synthetic */ InterfaceC21240s f63533d;

                        /* JADX INFO: renamed from: e */
                        public final /* synthetic */ InterfaceC21233l f63534e;

                        /* JADX INFO: renamed from: f */
                        public final /* synthetic */ InterfaceC21233l f63535f;

                        /* JADX INFO: renamed from: g */
                        public final /* synthetic */ InterfaceC21233l f63536g;

                        /* JADX INFO: renamed from: h */
                        public final /* synthetic */ InterfaceC21237p f63537h;

                        /* JADX INFO: renamed from: j */
                        public final /* synthetic */ InterfaceC21238q f63538j;

                        /* JADX INFO: renamed from: k */
                        public final /* synthetic */ InterfaceC21238q f63539k;

                        /* JADX INFO: renamed from: l */
                        public final /* synthetic */ List f63540l;

                        /* JADX INFO: renamed from: x */
                        public final /* synthetic */ InterfaceC21222a f63541x;

                        @Override // p803oi.InterfaceC21237p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM16738m = C13017o.m16738m(1);
                            List list2 = this.f63540l;
                            InterfaceC21222a interfaceC21222a = this.f63541x;
                            C19760X.m26297a(this.f63530a, this.f63531b, this.f63532c, this.f63533d, this.f63534e, this.f63535f, this.f63536g, this.f63537h, this.f63538j, this.f63539k, list2, interfaceC21222a, (InterfaceC25604n) obj, iM16738m);
                            return Unit.f64582a;
                        }
                    };
                }
            }
            c25613qMo31819i.mo31810P(-550136679);
            C5852E1.m8325a(ExtensionsKt.m19296b(InterfaceC4280i.a.f14547a, "concert_details_loading_state", c25613qMo31819i), c25613qMo31819i, 0, 0);
            c25613qMo31819i.m31917Y(false);
        }
        c25613q = c25613qMo31819i;
        c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(showTicketSheetState, onLinkClicked, onAddToCalendarClicked, onVenueLocationClicked, onSetListCardClicked, onPlayableContentPlayed, onHeaderClicked, onLockupClicked, onLockupLongClicked, list, onClickOptionOverflow, i10) { // from class: k8.D

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ InterfaceC25623t0 f63531b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ InterfaceC21233l f63532c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ InterfaceC21240s f63533d;

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ InterfaceC21233l f63534e;

                /* JADX INFO: renamed from: f */
                public final /* synthetic */ InterfaceC21233l f63535f;

                /* JADX INFO: renamed from: g */
                public final /* synthetic */ InterfaceC21233l f63536g;

                /* JADX INFO: renamed from: h */
                public final /* synthetic */ InterfaceC21237p f63537h;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ InterfaceC21238q f63538j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ InterfaceC21238q f63539k;

                /* JADX INFO: renamed from: l */
                public final /* synthetic */ List f63540l;

                /* JADX INFO: renamed from: x */
                public final /* synthetic */ InterfaceC21222a f63541x;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    List list2 = this.f63540l;
                    InterfaceC21222a interfaceC21222a = this.f63541x;
                    C19760X.m26297a(this.f63530a, this.f63531b, this.f63532c, this.f63533d, this.f63534e, this.f63535f, this.f63536g, this.f63537h, this.f63538j, this.f63539k, list2, interfaceC21222a, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
