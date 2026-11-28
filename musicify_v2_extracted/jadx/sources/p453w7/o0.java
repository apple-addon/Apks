package p453w7;

import F9.k;
import J3.C1334e;
import J3.C1366x;
import K.C1565w;
import K.U;
import Kf.f;
import N8.d;
import N8.q;
import O0.c;
import O0.e;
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
import S.r1;
import U5.C2430d;
import U5.C2435i;
import V0.C2558y;
import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.InterfaceC2919q;
import androidx.lifecycle.g0;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.playback.BR;
import com.apple.android.music.ui.modal.L;
import com.google.android.exoplayer2.C;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.l;
import p036bc.g;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.p;
import p337q7.j;
import p393t3.a;
import p393t3.b;
import p446w0.R1;
import p446w0.S5;
import p447w1.v;
import p493y7.O;
import p506z0.C6994q;
import p506z0.E1;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p506z0.S0;
import p506z0.V;
import p507z1.X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class o0 {
    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(final j playlistAudioPreviewState, final List dataList, int i10, final boolean z10, InterfaceC6988n interfaceC6988n, final int i11) {
        final int i12;
        Context context;
        i.a aVar;
        e.a aVar2;
        d dVar;
        PlaylistEditViewModel playlistEditViewModel;
        boolean z11;
        String title;
        boolean z12;
        MediaEntity mediaEntity;
        InterfaceC5563g.a.c cVar;
        InterfaceC5563g.a.d dVar2;
        i.a aVar3;
        boolean z13;
        char c10;
        C6994q c6994q;
        boolean z14;
        String subtitle;
        l.g(playlistAudioPreviewState, "playlistAudioPreviewState");
        l.g(dataList, "dataList");
        C6994q c6994qI = interfaceC6988n.i(-633747951);
        int iB = c6994qI.b();
        int i13 = (c6994qI.C(playlistAudioPreviewState) ? 4 : 2) | i11 | (c6994qI.C(dataList) ? 32 : 16) | BR.showDescription | (c6994qI.c(z10) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024);
        if ((i13 & 1171) == 1170 && c6994qI.j()) {
            c6994qI.I();
            i12 = i10;
        } else {
            d f26924a = ((q) c6994qI.y(n.f17014i)).getF26924a();
            g0 g0VarA = a.a(c6994qI);
            if (g0VarA == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            PlaylistEditViewModel playlistEditViewModel2 = (PlaylistEditViewModel) b.a(G.f62970a.b(PlaylistEditViewModel.class), g0VarA, g0VarA instanceof InterfaceC2919q ? ((InterfaceC2919q) g0VarA).getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b, c6994qI);
            Context context2 = (Context) c6994qI.y(AndroidCompositionLocals_androidKt.f29972b);
            i.a aVar4 = i.a.f14365a;
            int i14 = 6;
            i iVarW = C2062f1.w(C2062f1.e(aVar4, 1.0f), null, 3);
            float f10 = L.f50721j;
            i iVarJ = O0.j(iVarW, 0.0f, 0.0f, 0.0f, f10, 7);
            boolean z15 = true;
            C2057e.l lVar = C2057e.f18733c;
            int i15 = i13;
            e.a aVar5 = c.a.f14350m;
            Context context3 = context2;
            C2103z c2103zA = C2099x.a(lVar, aVar5, c6994qI, 0);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            i iVarC = h.c(iVarJ, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar6 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar6);
            } else {
                c6994qI.r();
            }
            InterfaceC5563g.a.c cVar2 = InterfaceC5563g.a.f66771f;
            H1.c(c2103zA, cVar2, c6994qI);
            InterfaceC5563g.a.e eVar = InterfaceC5563g.a.f66770e;
            H1.c(j0T, eVar, c6994qI);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
            H1.a(c6994qI, numValueOf, bVar);
            InterfaceC5563g.a.C0784a c0784a = InterfaceC5563g.a.f66773h;
            H1.b(c6994qI, c0784a);
            PlaylistEditViewModel playlistEditViewModel3 = playlistEditViewModel2;
            InterfaceC5563g.a.d dVar3 = InterfaceC5563g.a.f66769d;
            H1.c(iVarC, dVar3, c6994qI);
            c6994qI.P(769135164);
            if (dataList.isEmpty()) {
                c6994qI.n(iB);
                S0 s0A0 = c6994qI.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p(dataList, z10, i11) { // from class: w7.j0

                        /* JADX INFO: renamed from: b, reason: collision with root package name */
                        public final /* synthetic */ List f80495b;

                        /* JADX INFO: renamed from: c, reason: collision with root package name */
                        public final /* synthetic */ boolean f80496c;

                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM = o.m(1);
                            boolean z16 = this.f80496c;
                            o0.a(this.f80494a, this.f80495b, 5, z16, (InterfaceC6988n) obj, iM);
                            return Unit.f62964a;
                        }
                    };
                    return;
                }
                return;
            }
            b(z10, c6994qI, (i15 >> 9) & 14);
            i iVarB = C1565w.b(C2062f1.w(C2062f1.e(aVar4, 1.0f), null, 3), C2558y.b(((p036bc.a) c6994qI.y(n.f17009d)).l, 0.05f), p003a0.h.a(L.f50720i));
            float f11 = f10 - L.f50715d;
            i iVarJ2 = O0.j(iVarB, 0.0f, f11, 0.0f, f11, 5);
            C2103z c2103zA2 = C2099x.a(lVar, aVar5, c6994qI, 0);
            int iHashCode2 = Long.hashCode(c6994qI.f86140T);
            J0 j0T2 = c6994qI.T();
            i iVarC2 = h.c(iVarJ2, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar6);
            } else {
                c6994qI.r();
            }
            H1.c(c2103zA2, cVar2, c6994qI);
            H1.c(j0T2, eVar, c6994qI);
            C1366x.f(iHashCode2, c6994qI, bVar, c6994qI, c0784a);
            H1.c(iVarC2, dVar3, c6994qI);
            c6994qI.P(229683672);
            Iterator it = dataList.iterator();
            int i16 = 0;
            while (it.hasNext()) {
                Object next = it.next();
                int i17 = i16 + 1;
                if (i16 < 0) {
                    p042bi.o.z();
                    throw null;
                }
                p0 p0Var = (p0) next;
                c6994qI.P(229685456);
                if (i16 < 5) {
                    StringBuilder sb2 = new StringBuilder();
                    MediaEntity mediaEntity2 = p0Var.f80530a;
                    if (mediaEntity2 == null || (title = mediaEntity2.getTitle()) == null) {
                        title = "";
                    }
                    sb2.append(title);
                    MediaEntity mediaEntity3 = p0Var.f80530a;
                    if (mediaEntity3 != null && (subtitle = mediaEntity3.getSubtitle()) != null) {
                        sb2.append(", ");
                        sb2.append(subtitle);
                        Unit unit = Unit.f62964a;
                    }
                    String string = sb2.toString();
                    i iVarG = O0.g(C2062f1.v(C2062f1.e(aVar4, 1.0f), null, 3), L.f50721j, L.f50715d);
                    c6994qI.P(567533718);
                    boolean zO = c6994qI.O(string);
                    Object objA = c6994qI.A();
                    InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
                    if (zO || objA == c0912a) {
                        z12 = z15;
                        objA = new C2430d(string, z12 ? 1 : 0);
                        c6994qI.t(objA);
                    } else {
                        z12 = z15;
                    }
                    c6994qI.Y(false);
                    i iVarB2 = v.b(iVarG, z12, (p308oi.l) objA);
                    C2047a1 c2047a1A = Y0.a(C2057e.f18731a, c.a.f14348j, c6994qI, 0);
                    e.a aVar7 = aVar5;
                    int iHashCode3 = Long.hashCode(c6994qI.f86140T);
                    J0 j0T3 = c6994qI.T();
                    i iVarC3 = h.c(iVarB2, c6994qI);
                    InterfaceC5563g.f66765I.getClass();
                    E.a aVar8 = InterfaceC5563g.a.f66767b;
                    c6994qI.G();
                    if (c6994qI.f86139S) {
                        c6994qI.H(aVar8);
                    } else {
                        c6994qI.r();
                    }
                    InterfaceC5563g.a.c cVar3 = InterfaceC5563g.a.f66771f;
                    H1.c(c2047a1A, cVar3, c6994qI);
                    InterfaceC5563g.a.e eVar2 = InterfaceC5563g.a.f66770e;
                    H1.c(j0T3, eVar2, c6994qI);
                    Integer numValueOf2 = Integer.valueOf(iHashCode3);
                    InterfaceC5563g.a.b bVar2 = InterfaceC5563g.a.f66772g;
                    H1.a(c6994qI, numValueOf2, bVar2);
                    InterfaceC5563g.a.C0784a c0784a2 = InterfaceC5563g.a.f66773h;
                    H1.b(c6994qI, c0784a2);
                    InterfaceC5563g.a.d dVar4 = InterfaceC5563g.a.f66769d;
                    H1.c(iVarC3, dVar4, c6994qI);
                    c6994qI.P(584009197);
                    if (mediaEntity3 == null) {
                        cVar = cVar3;
                        dVar2 = dVar4;
                        aVar3 = aVar4;
                        z13 = false;
                        mediaEntity = mediaEntity3;
                    } else {
                        mediaEntity = mediaEntity3;
                        cVar = cVar3;
                        dVar2 = dVar4;
                        aVar3 = aVar4;
                        z13 = false;
                        O.a(new r1(), mediaEntity, playlistAudioPreviewState, null, null, c6994qI, ((i15 << 6) & 896) | 27648);
                        Unit unit2 = Unit.f62964a;
                    }
                    c6994qI.Y(z13);
                    i.a aVar9 = aVar3;
                    i iVarE = C2062f1.e(aVar9, 1.0f);
                    final int i18 = i16;
                    if (1.0f <= 0.0d) {
                        T.a.a("invalid weight; must be greater than zero");
                    }
                    i iVarD1 = iVarE.d1(new C2100x0(1.0f, true));
                    float f12 = 12;
                    i iVarD2 = O0.j(iVarD1, f12, 0.0f, f12, 0.0f, 10).d1(new r1());
                    aVar2 = aVar7;
                    C2103z c2103zA3 = C2099x.a(C2057e.f18733c, aVar2, c6994qI, 0);
                    int iHashCode4 = Long.hashCode(c6994qI.f86140T);
                    J0 j0T4 = c6994qI.T();
                    i iVarC4 = h.c(iVarD2, c6994qI);
                    c6994qI.G();
                    if (c6994qI.f86139S) {
                        c6994qI.H(aVar8);
                    } else {
                        c6994qI.r();
                    }
                    H1.c(c2103zA3, cVar, c6994qI);
                    H1.c(j0T4, eVar2, c6994qI);
                    C1366x.f(iHashCode4, c6994qI, bVar2, c6994qI, c0784a2);
                    H1.c(iVarC4, dVar2, c6994qI);
                    String title2 = mediaEntity != null ? mediaEntity.getTitle() : null;
                    c6994qI.P(-1137098180);
                    if (title2 == null) {
                        c6994q = c6994qI;
                        c10 = 2048;
                    } else {
                        C6994q c6994q2 = c6994qI;
                        c10 = 2048;
                        S5.b(title2, null, ((p036bc.a) c6994qI.y(n.f17009d)).l, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ((g) c6994qI.y(n.f17010e)).f35713q.d(c6994qI), c6994q2, 0, 24960, 110586);
                        c6994q = c6994q2;
                        Unit unit3 = Unit.f62964a;
                    }
                    c6994q.Y(false);
                    String subtitle2 = mediaEntity != null ? mediaEntity.getSubtitle() : null;
                    c6994q.P(-1137080944);
                    if (subtitle2 != null) {
                        S5.b(subtitle2, null, p036bc.h.f35795u0, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, ((g) c6994q.y(n.f17010e)).w.d(c6994q), c6994q, BR.showDescription, 24576, 114682);
                        Unit unit4 = Unit.f62964a;
                    }
                    c6994q.Y(false);
                    c6994q.Y(true);
                    Z0.c cVarA = p411u1.c.a(R.drawable.playlist_editing_anthem_suggested_plus, c6994q, i14);
                    i iVarF = f.f(C2062f1.w(aVar9, null, 3).d1(new r1()), p003a0.h.f28635a);
                    c6994q.P(584082646);
                    final PlaylistEditViewModel playlistEditViewModel4 = playlistEditViewModel3;
                    boolean zC = ((i15 & 7168) == c10) | c6994q.C(playlistEditViewModel4) | c6994q.e(i18);
                    Object objA2 = c6994q.A();
                    if (zC || objA2 == c0912a) {
                        objA2 = new p308oi.a() { // from class: w7.k0
                            @Override // p308oi.a
                            public final Object invoke() {
                                if (z10) {
                                    playlistEditViewModel4.onSuggestedSongClicked(i18);
                                }
                                return Unit.f62964a;
                            }
                        };
                        c6994q.t(objA2);
                    }
                    c6994q.Y(false);
                    d dVar5 = f26924a;
                    aVar = aVar9;
                    context = context3;
                    C6994q c6994q3 = c6994q;
                    playlistEditViewModel = playlistEditViewModel4;
                    i14 = 6;
                    R1.b(cVarA, C1334e.a(context.getString(R.string.add_to_playlist), " ", string), U.c(iVarF, false, null, null, (p308oi.a) objA2, 15), ((p036bc.a) c6994q.y(n.f17009d)).l, c6994q3, 8, 0);
                    c6994qI = c6994q3;
                    c6994qI.P(584098827);
                    if (mediaEntity == null) {
                        dVar = dVar5;
                        z14 = false;
                    } else {
                        String id2 = mediaEntity.getId();
                        c6994qI.P(-1137036632);
                        dVar = dVar5;
                        boolean zC2 = c6994qI.C(mediaEntity) | c6994qI.C(dVar);
                        Object objA3 = c6994qI.A();
                        if (zC2 || objA3 == c0912a) {
                            objA3 = new C2435i(mediaEntity, 2, dVar);
                            c6994qI.t(objA3);
                        }
                        z14 = false;
                        c6994qI.Y(false);
                        V.c(id2, (p308oi.l) objA3, c6994qI);
                        Unit unit5 = Unit.f62964a;
                    }
                    z11 = true;
                    k.g(c6994qI, z14, true, z14);
                } else {
                    context = context3;
                    aVar = aVar4;
                    it = it;
                    aVar2 = aVar5;
                    dVar = f26924a;
                    i15 = i15;
                    playlistEditViewModel = playlistEditViewModel3;
                    z11 = z15;
                    c6994qI.Y(false);
                }
                context3 = context;
                i15 = i15;
                f26924a = dVar;
                aVar5 = aVar2;
                z15 = z11;
                i16 = i17;
                aVar4 = aVar;
                it = it;
                playlistEditViewModel3 = playlistEditViewModel;
            }
            boolean z16 = z15;
            c6994qI.Y(false);
            c6994qI.Y(z16);
            c6994qI.Y(false);
            c6994qI.Y(z16);
            i12 = 5;
        }
        S0 s0A1 = c6994qI.a0();
        if (s0A1 != null) {
            s0A1.f85921d = new p(dataList, i12, z10, i11) { // from class: w7.l0

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ List f80505b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ int f80506c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ boolean f80507d;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(1);
                    int i19 = this.f80506c;
                    boolean z17 = this.f80507d;
                    o0.a(this.f80504a, this.f80505b, i19, z17, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void b(boolean z10, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        final boolean z11;
        C6994q c6994qI = interfaceC6988n.i(-1640651336);
        if ((i10 & 6) == 0) {
            i11 = i10 | (c6994qI.c(z10) ? 4 : 2);
        } else {
            i11 = i10;
        }
        if ((i11 & 3) == 2 && c6994qI.j()) {
            c6994qI.I();
            z11 = z10;
        } else {
            g0 g0VarA = a.a(c6994qI);
            if (g0VarA == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            final PlaylistEditViewModel playlistEditViewModel = (PlaylistEditViewModel) b.a(G.f62970a.b(PlaylistEditViewModel.class), g0VarA, g0VarA instanceof InterfaceC2919q ? ((InterfaceC2919q) g0VarA).getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b, c6994qI);
            Context context = (Context) c6994qI.y(AndroidCompositionLocals_androidKt.f29972b);
            i.a aVar = i.a.f14365a;
            i iVarJ = O0.j(C2062f1.e(aVar, 1.0f), 0.0f, 0.0f, 16, 10, 3);
            C2047a1 c2047a1A = Y0.a(C2057e.f18731a, c.a.f14349k, c6994qI, 48);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            i iVarC = h.c(iVarJ, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar2 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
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
            d f26924a = ((q) c6994qI.y(n.f17014i)).getF26924a();
            ArrayList arrayList = new ArrayList();
            int i12 = i11;
            ArrayList arrayList2 = new ArrayList(1);
            if (f26924a != null) {
                N8.c cVar2 = new N8.c();
                new ArrayList();
                cVar2.f13212a = "SuggestedSongs";
                cVar2.f13213b = 0;
                cVar2.f13214c = "Shelf";
                cVar2.f13215d = null;
                cVar2.f13216e = 0;
                cVar2.f13217f = arrayList;
                cVar2.f13218g = null;
                cVar2.f13220i = null;
                cVar2.f13221j = null;
                cVar2.f13224n = null;
                cVar2.f13225o = null;
                cVar2.f13222k = arrayList2;
                cVar2.f13226p = null;
                cVar2.f13227q = null;
                cVar2.f13228r = false;
                cVar2.f13229s = false;
                cVar2.l = null;
                cVar2.f13223m = null;
                cVar2.f13219h = null;
                cVar2.f13230t = null;
                f26924a.k(cVar2, null);
            }
            i iVarE = C2062f1.e(aVar, 1.0f);
            if (1.0f <= 0.0d) {
                T.a.a("invalid weight; must be greater than zero");
            }
            i iVarD1 = iVarE.d1(new C2100x0(1.0f, true)).d1(new r1());
            C2103z c2103zA = C2099x.a(C2057e.f18733c, c.a.f14350m, c6994qI, 0);
            int iHashCode2 = Long.hashCode(c6994qI.f86140T);
            J0 j0T2 = c6994qI.T();
            i iVarC2 = h.c(iVarD1, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            H1.c(c2103zA, cVar, c6994qI);
            H1.c(j0T2, eVar, c6994qI);
            C1366x.f(iHashCode2, c6994qI, bVar, c6994qI, c0784a);
            H1.c(iVarC2, dVar, c6994qI);
            float f10 = L.f50717f;
            i iVarJ2 = O0.j(aVar, 0.0f, f10, 0.0f, 0.0f, 13);
            c6994qI.P(665556868);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                objA = new Ec.a(4);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            i iVarB = v.b(iVarJ2, false, (p308oi.l) objA);
            String string = context.getString(R.string.suggested_songs_section_title);
            l.f(string, "getString(...)");
            E1 e10 = n.f17010e;
            X xD = ((g) c6994qI.y(e10)).f35717u.d(c6994qI);
            E1 e11 = n.f17009d;
            S5.b(string, iVarB, ((p036bc.a) c6994qI.y(e11)).f35617D, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, xD, c6994qI, 0, 0, 131064);
            i iVarJ3 = O0.j(aVar, 0.0f, 3, 0.0f, 0.0f, 13);
            String string2 = context.getString(R.string.suggested_songs_section_subtittle);
            l.f(string2, "getString(...)");
            S5.b(string2, iVarJ3, ((p036bc.a) c6994qI.y(e11)).f35619F, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((g) c6994qI.y(e10)).f35716t.d(c6994qI), c6994qI, 48, 0, 131064);
            c6994qI = c6994qI;
            c6994qI.Y(true);
            i iVarF = f.f(O0.j(aVar, 0.0f, f10, 0.0f, 0.0f, 13).d1(new r1()), p003a0.h.f28635a);
            c6994qI.P(-1160912256);
            boolean zC = ((i12 & 14) == 4) | c6994qI.C(playlistEditViewModel);
            Object objA2 = c6994qI.A();
            if (zC || objA2 == c0912a) {
                z11 = z10;
                objA2 = new p308oi.a() { // from class: w7.m0
                    @Override // p308oi.a
                    public final Object invoke() {
                        if (z11) {
                            playlistEditViewModel.getSuggestedSongs(true);
                        }
                        return Unit.f62964a;
                    }
                };
                c6994qI.t(objA2);
            } else {
                z11 = z10;
            }
            c6994qI.Y(false);
            R1.b(p411u1.c.a(R.drawable.playlist_editing_anthem_suggested_refresh, c6994qI, 6), context.getString(R.string.accessibility_refresh_suggestions), U.c(iVarF, false, null, null, (p308oi.a) objA2, 15), ((p036bc.a) c6994qI.y(e11)).l, c6994qI, 8, 0);
            c6994qI.Y(true);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: w7.n0
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    int iM = o.m(i10 | 1);
                    o0.b(z11, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
