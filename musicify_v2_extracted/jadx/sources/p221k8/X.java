package p221k8;

import Ba.j0;
import H0.i;
import J3.A;
import N8.d;
import Rb.n;
import Sb.C2189f1;
import Sb.E1;
import U.L;
import U.O;
import V.F;
import com.apple.android.music.concerts.l;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import com.apple.android.music.utils.ExtensionsKt;
import com.google.android.exoplayer2.C;
import java.lang.reflect.Method;
import java.util.List;
import kotlin.Unit;
import p036bc.e;
import p308oi.a;
import p308oi.p;
import p308oi.q;
import p308oi.s;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.S0;
import p506z0.V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class X {
    /* JADX WARN: Code duplicated, block: B:84:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:88:? A[RETURN, SYNTHETIC] */
    public static final void a(final l uiState, final InterfaceC7000t0 showTicketSheetState, final p308oi.l onLinkClicked, final s onAddToCalendarClicked, final p308oi.l onVenueLocationClicked, final p308oi.l onSetListCardClicked, final p308oi.l onPlayableContentPlayed, final p onHeaderClicked, final q onLockupClicked, final q onLockupLongClicked, final List list, final a onClickOptionOverflow, InterfaceC6988n interfaceC6988n, final int i10) {
        C6994q c6994q;
        S0 s0A0;
        kotlin.jvm.internal.l.g(uiState, "uiState");
        kotlin.jvm.internal.l.g(showTicketSheetState, "showTicketSheetState");
        kotlin.jvm.internal.l.g(onLinkClicked, "onLinkClicked");
        kotlin.jvm.internal.l.g(onAddToCalendarClicked, "onAddToCalendarClicked");
        kotlin.jvm.internal.l.g(onVenueLocationClicked, "onVenueLocationClicked");
        kotlin.jvm.internal.l.g(onSetListCardClicked, "onSetListCardClicked");
        kotlin.jvm.internal.l.g(onPlayableContentPlayed, "onPlayableContentPlayed");
        kotlin.jvm.internal.l.g(onHeaderClicked, "onHeaderClicked");
        kotlin.jvm.internal.l.g(onLockupClicked, "onLockupClicked");
        kotlin.jvm.internal.l.g(onLockupLongClicked, "onLockupLongClicked");
        kotlin.jvm.internal.l.g(onClickOptionOverflow, "onClickOptionOverflow");
        C6994q c6994qI = interfaceC6988n.i(1298846143);
        int i11 = i10 | (c6994qI.O(uiState) ? 4 : 2) | (c6994qI.O(showTicketSheetState) ? 32 : 16) | (c6994qI.C(onLinkClicked) ? 256 : 128) | (c6994qI.C(onAddToCalendarClicked) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c6994qI.C(onVenueLocationClicked) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ) | (c6994qI.C(onSetListCardClicked) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE) | (c6994qI.C(onPlayableContentPlayed) ? 1048576 : 524288) | (c6994qI.C(onHeaderClicked) ? 8388608 : 4194304) | (c6994qI.C(onLockupClicked) ? 67108864 : 33554432) | (c6994qI.C(onLockupLongClicked) ? 536870912 : 268435456);
        int i12 = (c6994qI.C(list) ? (char) 4 : (char) 2) | (c6994qI.C(onClickOptionOverflow) ? ' ' : (char) 16);
        if ((i11 & 306783379) == 306783378 && (i12 & 19) == 18 && c6994qI.j()) {
            c6994qI.I();
        } else {
            N8.q qVar = (N8.q) c6994qI.y(n.f17014i);
            d f26924a = qVar.getF26924a();
            T value = showTicketSheetState.getValue();
            c6994qI.P(1644804965);
            boolean zC = ((i11 & 112) == 32) | c6994qI.C(qVar);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (zC || objA == c0912a) {
                objA = new F(showTicketSheetState, 3, qVar);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            V.c(value, (p308oi.l) objA, c6994qI);
            c6994qI.P(1644817353);
            Object objA2 = c6994qI.A();
            if (objA2 == c0912a) {
                Method enclosingMethod = V.class.getEnclosingMethod();
                objA2 = enclosingMethod != null ? enclosingMethod.getName() : null;
                c6994qI.t(objA2);
            }
            c6994qI.Y(false);
            if (!(uiState instanceof l.b)) {
                if (uiState instanceof l.a) {
                    c6994qI.P(-549936233);
                    C2189f1.d(((l.a) uiState).f42878a, null, c6994qI, 0, 2);
                    c6994qI.Y(false);
                } else {
                    if (!(uiState instanceof l.c)) {
                        throw A.a(1644835343, c6994qI, false);
                    }
                    c6994qI.P(-549320015);
                    L lA = O.a(0, c6994qI, 3);
                    j0.f1143a.g(lA, c6994qI, BR.textColorOverride);
                    c6994q = c6994qI;
                    e.b(true, i.c(965280145, true, new U(uiState, lA, showTicketSheetState, qVar, onLinkClicked, onPlayableContentPlayed, onAddToCalendarClicked, onVenueLocationClicked, onSetListCardClicked, f26924a, onHeaderClicked, onLockupClicked, onLockupLongClicked, list, onClickOptionOverflow), c6994q), c6994q, 54, 0);
                    c6994q.Y(false);
                }
                s0A0 = c6994q.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p(showTicketSheetState, onLinkClicked, onAddToCalendarClicked, onVenueLocationClicked, onSetListCardClicked, onPlayableContentPlayed, onHeaderClicked, onLockupClicked, onLockupLongClicked, list, onClickOptionOverflow, i10) { // from class: k8.D

                        /* JADX INFO: renamed from: b, reason: collision with root package name */
                        public final /* synthetic */ InterfaceC7000t0 f61927b;

                        /* JADX INFO: renamed from: c, reason: collision with root package name */
                        public final /* synthetic */ p308oi.l f61928c;

                        /* JADX INFO: renamed from: d, reason: collision with root package name */
                        public final /* synthetic */ s f61929d;

                        /* JADX INFO: renamed from: e, reason: collision with root package name */
                        public final /* synthetic */ p308oi.l f61930e;

                        /* JADX INFO: renamed from: f, reason: collision with root package name */
                        public final /* synthetic */ p308oi.l f61931f;

                        /* JADX INFO: renamed from: g, reason: collision with root package name */
                        public final /* synthetic */ p308oi.l f61932g;

                        /* JADX INFO: renamed from: h, reason: collision with root package name */
                        public final /* synthetic */ p f61933h;

                        /* JADX INFO: renamed from: j, reason: collision with root package name */
                        public final /* synthetic */ q f61934j;

                        /* JADX INFO: renamed from: k, reason: collision with root package name */
                        public final /* synthetic */ q f61935k;
                        public final /* synthetic */ List l;

                        /* JADX INFO: renamed from: x, reason: collision with root package name */
                        public final /* synthetic */ a f61936x;

                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM = o.m(1);
                            List list2 = this.l;
                            a aVar = this.f61936x;
                            X.a(this.f61926a, this.f61927b, this.f61928c, this.f61929d, this.f61930e, this.f61931f, this.f61932g, this.f61933h, this.f61934j, this.f61935k, list2, aVar, (InterfaceC6988n) obj, iM);
                            return Unit.f62964a;
                        }
                    };
                }
            }
            c6994qI.P(-550136679);
            E1.a(ExtensionsKt.b(O0.i.a.f14365a, "concert_details_loading_state", c6994qI), c6994qI, 0, 0);
            c6994qI.Y(false);
        }
        c6994q = c6994qI;
        s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(showTicketSheetState, onLinkClicked, onAddToCalendarClicked, onVenueLocationClicked, onSetListCardClicked, onPlayableContentPlayed, onHeaderClicked, onLockupClicked, onLockupLongClicked, list, onClickOptionOverflow, i10) { // from class: k8.D

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ InterfaceC7000t0 f61927b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ p308oi.l f61928c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ s f61929d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ p308oi.l f61930e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ p308oi.l f61931f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ p308oi.l f61932g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                public final /* synthetic */ p f61933h;

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                public final /* synthetic */ q f61934j;

                /* JADX INFO: renamed from: k, reason: collision with root package name */
                public final /* synthetic */ q f61935k;
                public final /* synthetic */ List l;

                /* JADX INFO: renamed from: x, reason: collision with root package name */
                public final /* synthetic */ a f61936x;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(1);
                    List list2 = this.l;
                    a aVar = this.f61936x;
                    X.a(this.f61926a, this.f61927b, this.f61928c, this.f61929d, this.f61930e, this.f61931f, this.f61932g, this.f61933h, this.f61934j, this.f61935k, list2, aVar, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
