package p221k8;

import E1.M;
import K.i1;
import O0.c;
import O0.h;
import O0.i;
import O1.q;
import Rb.n;
import S.C2047a1;
import S.C2057e;
import S.C2062f1;
import S.O0;
import S.Y0;
import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.utils.ExtensionsKt;
import java.util.Set;
import kotlin.Unit;
import p042bi.v;
import p200j8.A;
import p200j8.B;
import p200j8.C;
import p200j8.x;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.a;
import p308oi.l;
import p308oi.p;
import p506z0.C6994q;
import p506z0.E1;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.J0;
import p506z0.S0;

/* JADX INFO: renamed from: k8.z0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5245z0 {
    /* JADX WARN: Code duplicated, block: B:64:0x016d  */
    public static final void a(final l onDatesUpdated, final l onGenresUpdated, final C c10, final x xVar, final Set genreFilterState, final MediaEntity[] mediaEntityArr, final InterfaceC7000t0 showDateBottomSheetState, final a showGenresBottomSheet, final a dismissGenresBottomSheet, final a onShowLocationPicker, final l onPositioned, InterfaceC6988n interfaceC6988n, final int i10) {
        boolean z10;
        B b10;
        kotlin.jvm.internal.l.g(onDatesUpdated, "onDatesUpdated");
        kotlin.jvm.internal.l.g(onGenresUpdated, "onGenresUpdated");
        kotlin.jvm.internal.l.g(genreFilterState, "genreFilterState");
        kotlin.jvm.internal.l.g(showDateBottomSheetState, "showDateBottomSheetState");
        kotlin.jvm.internal.l.g(showGenresBottomSheet, "showGenresBottomSheet");
        kotlin.jvm.internal.l.g(dismissGenresBottomSheet, "dismissGenresBottomSheet");
        kotlin.jvm.internal.l.g(onShowLocationPicker, "onShowLocationPicker");
        kotlin.jvm.internal.l.g(onPositioned, "onPositioned");
        C6994q c6994qI = interfaceC6988n.i(153539680);
        int i11 = i10 | (c6994qI.C(onDatesUpdated) ? 4 : 2) | (c6994qI.C(onGenresUpdated) ? 32 : 16) | (c6994qI.O(c10) ? 256 : 128) | (c6994qI.O(xVar) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c6994qI.C(genreFilterState) ? com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK : com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ) | (c6994qI.C(mediaEntityArr) ? 131072 : com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE) | (c6994qI.O(showDateBottomSheetState) ? 1048576 : 524288) | (c6994qI.C(showGenresBottomSheet) ? 8388608 : 4194304) | (c6994qI.C(dismissGenresBottomSheet) ? 67108864 : 33554432) | (c6994qI.C(onShowLocationPicker) ? 536870912 : 268435456);
        if ((i11 & 306783379) == 306783378 && c6994qI.j()) {
            c6994qI.I();
        } else {
            boolean z11 = c10 != null;
            i.a aVar = i.a.f14365a;
            i iVarB = ExtensionsKt.b(aVar, "concert_hub_filter_row", c6994qI);
            E1 e10 = n.f17008c;
            i iVarA = i1.a(O0.j(iVarB, ((p036bc.l) c6994qI.y(e10)).f35817b, 0.0f, 0.0f, A0.f61901a, 6), i1.b(c6994qI), 14);
            C2057e.k kVar = C2057e.f18731a;
            C2047a1 c2047a1A = Y0.a(C2057e.g(A0.f61902b), c.a.f14349k, c6994qI, 54);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            i iVarC = h.c(iVarA, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar2 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            H1.c(c2047a1A, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            if (z11) {
                if ((c10 == null || (b10 = c10.f60244a) == null) ? false : b10.f60242c) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            } else {
                z10 = false;
            }
            String strS = c10 != null ? c10.f60246c : null;
            c6994qI.P(-505047721);
            if (strS == null) {
                strS = q.s(c6994qI, R.string.location);
            }
            c6994qI.Y(false);
            C5181d1.a(strS, z11, onShowLocationPicker, z10, onPositioned, c6994qI, ((i11 >> 21) & 896) | 24576);
            Integer num = xVar != null ? xVar.f60355b : null;
            c6994qI.P(-505035150);
            String strS2 = num == null ? null : q.s(c6994qI, num.intValue());
            c6994qI.Y(false);
            if (strS2 == null) {
                strS2 = xVar != null ? xVar.f60356c : null;
            }
            c6994qI.P(-505035827);
            if (strS2 == null) {
                strS2 = q.s(c6994qI, R.string.dates);
            }
            c6994qI.Y(false);
            String str = strS2;
            boolean z12 = z11;
            C5216p0.d(showDateBottomSheetState, str, z12, onDatesUpdated, xVar, c6994qI, ((i11 >> 18) & 14) | ((i11 << 9) & 7168) | ((i11 << 3) & 57344));
            A a10 = (A) v.c0(genreFilterState);
            String strS3 = a10 != null ? a10.f60239b : null;
            Set set = genreFilterState;
            if (set.size() > 1) {
                strS3 = strS3 + " +" + (set.size() - 1);
            }
            c6994qI.P(-505025350);
            if (strS3 == null) {
                strS3 = q.s(c6994qI, R.string.genres);
            }
            c6994qI.Y(false);
            int i12 = i11 >> 6;
            M0.a(strS3, z12, genreFilterState, onGenresUpdated, mediaEntityArr, showGenresBottomSheet, dismissGenresBottomSheet, c6994qI, (i12 & 3670016) | (i12 & 896) | ((i11 << 6) & 7168) | ((i11 >> 3) & 57344) | (458752 & i12));
            c6994qI = c6994qI;
            M.c(C2062f1.s(aVar, ((p036bc.l) c6994qI.y(e10)).f35817b), c6994qI);
            c6994qI.Y(true);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(onGenresUpdated, c10, xVar, genreFilterState, mediaEntityArr, showDateBottomSheetState, showGenresBottomSheet, dismissGenresBottomSheet, onShowLocationPicker, onPositioned, i10) { // from class: k8.y0

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ l f62562b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ C f62563c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ x f62564d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ Set f62565e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ MediaEntity[] f62566f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ InterfaceC7000t0 f62567g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                public final /* synthetic */ a f62568h;

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                public final /* synthetic */ a f62569j;

                /* JADX INFO: renamed from: k, reason: collision with root package name */
                public final /* synthetic */ a f62570k;
                public final /* synthetic */ l l;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(1);
                    a aVar3 = this.f62570k;
                    l lVar = this.l;
                    C5245z0.a(this.f62561a, this.f62562b, this.f62563c, this.f62564d, this.f62565e, this.f62566f, this.f62567g, this.f62568h, this.f62569j, aVar3, lVar, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
