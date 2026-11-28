package p221k8;

import J3.C1366x;
import K.U;
import O0.c;
import O0.h;
import O0.i;
import Rb.n;
import S.C2047a1;
import S.C2057e;
import S.C2062f1;
import S.C2099x;
import S.C2100x0;
import S.C2103z;
import S.O0;
import S.Y0;
import Sb.K2;
import Vb.z0;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.mediaapi.models.DataProvider;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.utils.ExtensionsKt;
import com.google.android.exoplayer2.C;
import java.time.LocalDateTime;
import kotlin.Unit;
import p036bc.g;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.a;
import p308oi.l;
import p308oi.p;
import p411u1.f;
import p446w0.R1;
import p446w0.S5;
import p506z0.C6994q;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class B {
    public static final void a(i iVar, final LocalDateTime localDateTime, final MediaEntity mediaEntity, final DataProvider dataProvider, final a onAddToCalendarClicked, final l onVenueLocationClicked, final l onVendorFootnoteClicked, InterfaceC6988n interfaceC6988n, final int i10) {
        i.a aVar;
        final i iVar2;
        kotlin.jvm.internal.l.g(onAddToCalendarClicked, "onAddToCalendarClicked");
        kotlin.jvm.internal.l.g(onVenueLocationClicked, "onVenueLocationClicked");
        kotlin.jvm.internal.l.g(onVendorFootnoteClicked, "onVendorFootnoteClicked");
        C6994q c6994qI = interfaceC6988n.i(871242921);
        int i11 = i10 | 6 | (c6994qI.C(localDateTime) ? 32 : 16) | (c6994qI.C(mediaEntity) ? 256 : 128) | (c6994qI.C(dataProvider) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c6994qI.C(onAddToCalendarClicked) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ) | (c6994qI.C(onVenueLocationClicked) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE) | (c6994qI.C(onVendorFootnoteClicked) ? 1048576 : 524288);
        if ((599187 & i11) == 599186 && c6994qI.j()) {
            c6994qI.I();
            iVar2 = iVar;
        } else {
            i.a aVar2 = i.a.f14365a;
            C2103z c2103zA = C2099x.a(C2057e.f18733c, c.a.f14351n, c6994qI, 48);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            i iVarC = h.c(aVar2, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar3 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar3);
            } else {
                c6994qI.r();
            }
            H1.c(c2103zA, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            K2.a(ExtensionsKt.b(aVar2, "concert_details_info_card", c6994qI), null, null, H0.i.c(1207039314, true, new A(localDateTime, onAddToCalendarClicked, mediaEntity, onVenueLocationClicked), c6994qI), ((p036bc.a) c6994qI.y(n.f17009d)).f35641a0, true, c6994qI, 199680, 6);
            c6994qI = c6994qI;
            String name = dataProvider != null ? dataProvider.getName() : null;
            String url = dataProvider != null ? dataProvider.getUrl() : null;
            c6994qI.P(-739926884);
            if (name == null || url == null) {
                aVar = aVar2;
            } else {
                aVar = aVar2;
                m2.a(O0.j(aVar2, 0.0f, C.f61914c, 0.0f, 0.0f, 13), name, url, onVendorFootnoteClicked, c6994qI, ((i11 >> 9) & 7168) | 6, 0);
            }
            c6994qI.Y(false);
            c6994qI.Y(true);
            iVar2 = aVar;
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(localDateTime, mediaEntity, dataProvider, onAddToCalendarClicked, onVenueLocationClicked, onVendorFootnoteClicked, i10) { // from class: k8.y

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ LocalDateTime f62555b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ MediaEntity f62556c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ DataProvider f62557d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ a f62558e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ l f62559f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ l f62560g;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(1);
                    LocalDateTime localDateTime2 = this.f62555b;
                    MediaEntity mediaEntity2 = this.f62556c;
                    l lVar = this.f62559f;
                    l lVar2 = this.f62560g;
                    B.a(this.f62554a, localDateTime2, mediaEntity2, this.f62557d, this.f62558e, lVar, lVar2, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void b(final String str, final String str2, int i10, final a aVar, final String str3, final String str4, InterfaceC6988n interfaceC6988n, final int i11) {
        int i12;
        i.a aVar2;
        int i13;
        final int i14;
        C6994q c6994qI = interfaceC6988n.i(-416521937);
        int i15 = i11 | (c6994qI.O(str) ? 4 : 2) | (c6994qI.O(str2) ? 32 : 16) | (c6994qI.C(aVar) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c6994qI.O(str3) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ);
        if ((74899 & i15) == 74898 && c6994qI.j()) {
            c6994qI.I();
            i14 = i10;
        } else {
            i.a aVar3 = i.a.f14365a;
            i iVarH = C2062f1.h(O0.h(ExtensionsKt.b(aVar3, str4 == null ? "concert_info_cell" : str4, c6994qI), C.f61912a, 0.0f, 2), C.f61913b, 0.0f, 2);
            C2047a1 c2047a1A = Y0.a(C2057e.f18731a, c.a.f14349k, c6994qI, 48);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            i iVarC = h.c(iVarH, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar4 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar4);
            } else {
                c6994qI.r();
            }
            InterfaceC5563g.a.c cVar = InterfaceC5563g.a.f66771f;
            H1.c(c2047a1A, cVar, c6994qI);
            InterfaceC5563g.a.e eVar = InterfaceC5563g.a.f66770e;
            H1.c(j0T, eVar, c6994qI);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
            H1.a(c6994qI, numValueOf, bVar);
            InterfaceC5563g.a.C0784a c0784a = InterfaceC5563g.a.f66773h;
            H1.b(c6994qI, c0784a);
            InterfaceC5563g.a.d dVar = InterfaceC5563g.a.f66769d;
            H1.c(iVarC, dVar, c6994qI);
            if (1.0f <= 0.0d) {
                T.a.a("invalid weight; must be greater than zero");
            }
            C2100x0 c2100x0 = new C2100x0(1.0f, true);
            C2103z c2103zA = C2099x.a(C2057e.f18733c, c.a.f14350m, c6994qI, 0);
            int iHashCode2 = Long.hashCode(c6994qI.f86140T);
            J0 j0T2 = c6994qI.T();
            i iVarC2 = h.c(c2100x0, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar4);
            } else {
                c6994qI.r();
            }
            H1.c(c2103zA, cVar, c6994qI);
            H1.c(j0T2, eVar, c6994qI);
            C1366x.f(iHashCode2, c6994qI, bVar, c6994qI, c0784a);
            H1.c(iVarC2, dVar, c6994qI);
            c6994qI.P(460708598);
            if (str != null) {
                aVar2 = aVar3;
                i12 = i15;
                S5.b(str, null, ((p036bc.a) c6994qI.y(n.f17009d)).f35667z, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((g) c6994qI.y(n.f17010e)).f35715s.d(c6994qI), c6994qI, i15 & 14, 0, 131066);
                c6994qI = c6994qI;
            } else {
                i12 = i15;
                aVar2 = aVar3;
            }
            boolean z10 = false;
            c6994qI.Y(false);
            c6994qI.P(460717320);
            if (str2 != null) {
                int i16 = i12;
                C6994q c6994q = c6994qI;
                i13 = i16;
                S5.b(str2, null, ((p036bc.a) c6994qI.y(n.f17009d)).f35615B, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((g) c6994qI.y(n.f17010e)).f35716t.d(c6994qI), c6994q, (i16 >> 3) & 14, 0, 131066);
                c6994qI = c6994q;
                z10 = false;
            } else {
                i13 = i12;
            }
            c6994qI.Y(z10);
            c6994qI.Y(true);
            c6994qI.P(558557174);
            i14 = i10;
            if (i14 != -1) {
                c6994qI.P(558560310);
                int i17 = i13;
                boolean z11 = (i17 & 7168) == 2048 ? true : z10;
                Object objA = c6994qI.A();
                if (z11 || objA == InterfaceC6988n.a.f86081a) {
                    objA = new z0(1, aVar);
                    c6994qI.t(objA);
                }
                c6994qI.Y(z10);
                R1.c(f.b(i14, c6994qI, 54), str3, U.c(aVar2, false, null, null, (a) objA, 15), ((p036bc.a) c6994qI.y(n.f17009d)).f35667z, c6994qI, (i17 >> 9) & 112, 0);
            }
            c6994qI.Y(z10);
            c6994qI.Y(true);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(str, str2, i14, aVar, str3, str4, i11) { // from class: k8.z

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ String f62571a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ String f62572b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ int f62573c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ a f62574d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ String f62575e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ String f62576f;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(196993);
                    String str5 = this.f62575e;
                    String str6 = this.f62576f;
                    B.b(this.f62571a, this.f62572b, this.f62573c, this.f62574d, str5, str6, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
