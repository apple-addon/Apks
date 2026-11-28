package p456wa;

import Ba.C0977u;
import Eg.b;
import F3.m;
import I.a1;
import K.U;
import O.v1;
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
import Sb.C2155a2;
import Sb.G1;
import Sb.Z3;
import Ua.V;
import V.C2528t;
import V0.C2558y;
import W8.d;
import W8.e;
import X.A;
import X.C2677d;
import X.X;
import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.MusicSummaries;
import com.apple.android.music.mediaapi.models.Type;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.playback.BR;
import com.apple.android.music.replayinapp.q;
import com.apple.android.music.utils.F;
import com.google.android.exoplayer2.C;
import java.util.List;
import kotlin.Unit;
import p033b9.C3107v;
import p036bc.a;
import p036bc.f;
import p036bc.g;
import p057cb.k1;
import p242la.A1;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.l;
import p308oi.p;
import p312p1.C5675o0;
import p446w0.O;
import p446w0.S5;
import p446w0.T;
import p447w1.v;
import p506z0.C6994q;
import p506z0.E1;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p506z0.S0;
import p507z1.C7015c;
import p507z1.C7026n;

/* JADX INFO: renamed from: wa.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C6703v {
    public static final void a(int i10, i.a aVar, String str, InterfaceC6988n interfaceC6988n) {
        C6994q c6994q;
        i.a aVar2;
        C6994q c6994qI = interfaceC6988n.i(1952036543);
        if (((i10 | 6 | (c6994qI.O(str) ? 32 : 16)) & 19) == 18 && c6994qI.j()) {
            c6994qI.I();
            aVar2 = aVar;
            c6994q = c6994qI;
        } else {
            i.a aVar3 = i.a.f14365a;
            float f10 = C6704w.f82189c;
            i iVarJ = O0.j(aVar3, f10, f10, f10, 0.0f, 8);
            int i11 = C7015c.f86345e;
            c6994q = c6994qI;
            S5.c(C7026n.a(q.c(str, c6994qI), null, 6), iVarJ, C2558y.b(((a) c6994qI.y(n.f17009d)).f35667z, 0.7f), 0L, 0L, null, 0L, 0, false, 0, 0, null, null, ((g) c6994qI.y(n.f17010e)).f35706i.d(c6994qI), c6994q, 0, 0, 262136);
            aVar2 = aVar3;
        }
        S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new C2155a2(i10, 4, aVar2, str);
        }
    }

    public static final void b(i iVar, MusicSummaries musicSummaries, l<? super MediaEntity, Unit> lVar, InterfaceC6988n interfaceC6988n, int i10) {
        C6994q c6994qI = interfaceC6988n.i(331684098);
        int i11 = i10 | (c6994qI.O(iVar) ? 4 : 2) | (c6994qI.C(musicSummaries) ? 32 : 16) | (c6994qI.C(lVar) ? 256 : 128);
        if ((i11 & BR.forceLyricsButtonEnabled) == 146 && c6994qI.j()) {
            c6994qI.I();
        } else {
            Attributes attributes = musicSummaries.getAttributes();
            String strQ = null;
            Integer year = attributes != null ? attributes.getYear() : null;
            if (kotlin.jvm.internal.l.c(musicSummaries.getType(), Type.SONG_PERIOD_SUMMARIES.getType())) {
                c6994qI.P(-1558676449);
                Attributes attributes2 = musicSummaries.getAttributes();
                Integer playCount = attributes2 != null ? attributes2.getPlayCount() : null;
                if (playCount != null) {
                    int iIntValue = playCount.intValue();
                    strQ = O1.q.q(R.plurals.play_count, iIntValue, new Object[]{Integer.valueOf(iIntValue)}, c6994qI);
                }
                c6994qI.Y(false);
            } else {
                c6994qI.P(-1558499470);
                Attributes attributes3 = musicSummaries.getAttributes();
                Integer listenTimeInMinutes = attributes3 != null ? attributes3.getListenTimeInMinutes() : null;
                if (listenTimeInMinutes != null) {
                    int iIntValue2 = listenTimeInMinutes.intValue();
                    strQ = O1.q.q(R.plurals.duration_in_minutes, iIntValue2, new Object[]{Integer.valueOf(iIntValue2)}, c6994qI);
                }
                c6994qI.Y(false);
            }
            String str = strQ;
            String title = musicSummaries.unwrapEntity().getTitle();
            i iVarJ = O0.j(iVar, 0.0f, C6704w.f82190d, 0.0f, 0.0f, 13);
            boolean z10 = musicSummaries.unwrapEntity().getId() != null;
            c6994qI.P(503929213);
            boolean zC = ((i11 & 896) == 256) | c6994qI.C(musicSummaries);
            Object objA = c6994qI.A();
            if (zC || objA == InterfaceC6988n.a.f86081a) {
                objA = new C0977u(lVar, 4, musicSummaries);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            i iVarC = U.c(iVarJ, z10, null, null, (p308oi.a) objA, 14);
            C2047a1 c2047a1A = Y0.a(C2057e.f18731a, c.a.f14349k, c6994qI, 48);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            i iVarC2 = h.c(iVarC, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar);
            } else {
                c6994qI.r();
            }
            H1.c(c2047a1A, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC2, InterfaceC5563g.a.f66769d, c6994qI);
            c6994qI.P(-154937750);
            p003a0.g gVar = kotlin.jvm.internal.l.c(musicSummaries.unwrapEntity().getType(), Type.ARTISTS.getType()) ? p003a0.h.f28635a : ((f) c6994qI.y(n.f17011f)).f35681f;
            c6994qI.Y(false);
            long jC = m.c(F.o(musicSummaries.unwrapEntity().getArtworkBGColor()));
            i.a aVar2 = i.a.f14365a;
            float f10 = C6704w.f82189c;
            G1.a(C2062f1.k(O0.j(aVar2, f10, 0.0f, 0.0f, 0.0f, 14), C6704w.f82191e), musicSummaries.unwrapEntity().getImageUrl(), null, 1.0f, gVar, false, p199j7.a.SPECIFIC_RECTANGLE.a(), new C2558y(jC), null, null, 0, null, c6994qI, 199686, 0, 3844);
            c6994qI = c6994qI;
            c6994qI.P(-154913553);
            if (year != null && title != null && str != null) {
                i iVarH = O0.h(aVar2, f10, 0.0f, 2);
                if (1.0f <= 0.0d) {
                    T.a.a("invalid weight; must be greater than zero");
                }
                e(iVarH.d1(new C2100x0(1.0f, true)), year.toString(), title, str, c6994qI, 0);
            }
            c6994qI.Y(false);
            c6994qI.Y(true);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new V(iVar, musicSummaries, lVar, i10, 2);
        }
    }

    public static final void c(final String str, final String str2, final MusicSummaries musicSummaries, final MusicSummaries musicSummaries2, final int i10, final List list, final List list2, final l lVar, final p308oi.a aVar, InterfaceC6988n interfaceC6988n, final int i11) {
        C6994q c6994qI = interfaceC6988n.i(1209036186);
        if (((i11 | (c6994qI.O(str) ? 4 : 2) | (c6994qI.O(str2) ? 32 : 16) | (c6994qI.C(musicSummaries) ? 256 : 128) | (c6994qI.C(musicSummaries2) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c6994qI.e(i10) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ) | (c6994qI.C(list) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE) | (c6994qI.C(list2) ? 1048576 : 524288) | (c6994qI.C(lVar) ? 8388608 : 4194304) | (c6994qI.C(aVar) ? 67108864 : 33554432)) & 38347923) == 38347922 && c6994qI.j()) {
            c6994qI.I();
        } else {
            i iVarA = S.J0.a(i.a.f14365a, ((p036bc.l) c6994qI.y(n.f17008c)).f35826k, false);
            c6994qI.P(1514245411);
            Object objA = c6994qI.A();
            if (objA == InterfaceC6988n.a.f86081a) {
                objA = new a1(8);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            T.a(v.b(iVarA, false, (l) objA), ((f) c6994qI.y(n.f17011f)).f35684i, O.a(((a) c6994qI.y(n.f17009d)).f35666y, 0L, c6994qI, 0, 14), null, null, H0.i.c(574886632, true, new C6701t(i10, list, str, musicSummaries, lVar, list2, musicSummaries2, str2, aVar), c6994qI), c6994qI, 196608, 24);
            c6994qI = c6994qI;
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(str, str2, musicSummaries, musicSummaries2, i10, list, list2, lVar, aVar, i11) { // from class: wa.q

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ String f82136a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ String f82137b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ MusicSummaries f82138c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ MusicSummaries f82139d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ int f82140e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ List f82141f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ List f82142g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                public final /* synthetic */ l f82143h;

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                public final /* synthetic */ p308oi.a f82144j;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(1);
                    List list3 = this.f82141f;
                    List list4 = this.f82142g;
                    l lVar2 = this.f82143h;
                    p308oi.a aVar2 = this.f82144j;
                    C6703v.c(this.f82136a, this.f82137b, this.f82138c, this.f82139d, this.f82140e, list3, list4, lVar2, aVar2, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void d(String str, List comparisonOrder, List entities, int i10, List list, List list2, l onEntityClicked, l onShareButtonClicked, InterfaceC6988n interfaceC6988n, int i11) {
        C6702u c6702u;
        kotlin.jvm.internal.l.g(comparisonOrder, "comparisonOrder");
        kotlin.jvm.internal.l.g(entities, "entities");
        kotlin.jvm.internal.l.g(onEntityClicked, "onEntityClicked");
        kotlin.jvm.internal.l.g(onShareButtonClicked, "onShareButtonClicked");
        C6994q c6994qI = interfaceC6988n.i(1331330112);
        int i12 = i11 | (c6994qI.O(str) ? 4 : 2) | (c6994qI.C(comparisonOrder) ? 32 : 16) | (c6994qI.C(entities) ? 256 : 128) | (c6994qI.e(i10) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c6994qI.C(list) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ) | (c6994qI.C(list2) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE) | (c6994qI.C(onEntityClicked) ? 1048576 : 524288) | (c6994qI.C(onShareButtonClicked) ? 8388608 : 4194304);
        if ((4793491 & i12) == 4793490 && c6994qI.j()) {
            c6994qI.I();
        } else {
            c6994qI.P(936670240);
            boolean zC = c6994qI.C(comparisonOrder);
            Object objA = c6994qI.A();
            if (zC || objA == InterfaceC6988n.a.f86081a) {
                objA = new Aa.f(comparisonOrder, 17);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            C2677d c2677dB = X.b((p308oi.a) objA, 0, c6994qI, 6);
            e eVar = e.f24820a;
            W8.c cVar = W8.c.f24810d;
            d dVar = d.Swiping;
            eVar.getClass();
            C6702u c6702u2 = new C6702u(e.b(cVar, dVar, false, c6994qI, 3126, 4));
            int iC = e.c(cVar, c6994qI, 54);
            if (iC < 0) {
                R.d.a("pages should be greater than or equal to 0. You have used " + iC + '.');
            }
            v1 v1VarC = b.c(c2677dB, new X.O(iC), c6994qI, 0, 28);
            i.a aVar = i.a.f14365a;
            C2103z c2103zA = C2099x.a(C2057e.f18733c, c.a.f14350m, c6994qI, 0);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            i iVarC = h.c(aVar, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar2 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            H1.c(c2103zA, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            c6994qI.P(-30504694);
            if (str != null) {
                c6702u = c6702u2;
                Z3.a(O0.h(aVar, ((p036bc.l) c6994qI.y(n.f17008c)).f35817b, 0.0f, 2), str, null, false, null, c6994qI, ((i12 << 3) & 112) | 24576, 44);
            } else {
                c6702u = c6702u2;
            }
            c6994qI.Y(false);
            E1 e10 = n.f17008c;
            A.a(c2677dB, null, O0.a(((p036bc.l) c6994qI.y(e10)).f35817b, 2), c6702u, 0, ((p036bc.l) c6994qI.y(e10)).f35820e, null, v1VarC, false, null, null, null, null, H0.i.c(-1389997079, true, new com.apple.android.music.replayinapp.c(comparisonOrder, entities, i10, list, list2, onEntityClicked, onShareButtonClicked), c6994qI), c6994qI, 0, 16210);
            c6994qI = c6994qI;
            c6994qI.Y(true);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new A1(str, comparisonOrder, entities, i10, list, list2, onEntityClicked, onShareButtonClicked, i11);
        }
    }

    public static final void e(i iVar, String str, String str2, String str3, InterfaceC6988n interfaceC6988n, int i10) {
        C6994q c6994q;
        C6994q c6994qI = interfaceC6988n.i(-1163462564);
        int i11 = i10 | (c6994qI.O(iVar) ? 4 : 2) | (c6994qI.O(str) ? 32 : 16) | (c6994qI.O(str2) ? 256 : 128) | (c6994qI.O(str3) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024);
        if ((i11 & 1171) == 1170 && c6994qI.j()) {
            c6994qI.I();
            c6994q = c6994qI;
        } else {
            float fY1 = ((O1.c) c6994qI.y(C5675o0.f67966h)).y1();
            C2103z c2103zA = C2099x.a(C2057e.f18733c, c.a.f14350m, c6994qI, 0);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            i iVarC = h.c(iVar, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar);
            } else {
                c6994qI.r();
            }
            H1.c(c2103zA, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            E1 e10 = n.f17010e;
            p507z1.X xD = ((g) c6994qI.y(e10)).f35690C.d(c6994qI);
            E1 e11 = n.f17009d;
            S5.b(str, null, ((a) c6994qI.y(e11)).f35614A, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, xD, c6994qI, (i11 >> 3) & 14, 24960, 110586);
            float f10 = C6704w.f82187a;
            S5.b(str2, null, ((a) c6994qI.y(e11)).f35667z, 0L, null, null, null, 0L, null, null, 0L, 2, false, fY1 > 1.5f ? 1 : 2, 0, null, ((g) c6994qI.y(e10)).f35716t.d(c6994qI), c6994qI, (i11 >> 6) & 14, BR.showDescription, 110586);
            S5.b(str3, null, ((a) c6994qI.y(e11)).f35614A, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ((g) c6994qI.y(e10)).w.d(c6994qI), c6994qI, (i11 >> 9) & 14, 24960, 110586);
            c6994q = c6994qI;
            c6994q.Y(true);
        }
        S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new C3107v(iVar, str, str2, str3, i10);
        }
    }

    public static final void f(MusicSummaries musicSummaries, l lVar, InterfaceC6988n interfaceC6988n, int i10) {
        i.a aVar = i.a.f14365a;
        C6994q c6994qI = interfaceC6988n.i(2089959178);
        int i11 = (c6994qI.C(musicSummaries) ? 32 : 16) | i10 | (c6994qI.C(lVar) ? 256 : 128);
        if ((i11 & BR.forceLyricsButtonEnabled) == 146 && c6994qI.j()) {
            c6994qI.I();
        } else {
            Attributes attributes = musicSummaries.getAttributes();
            String strQ = null;
            Integer year = attributes != null ? attributes.getYear() : null;
            if (kotlin.jvm.internal.l.c(musicSummaries.getType(), Type.SONG_PERIOD_SUMMARIES.getType())) {
                c6994qI.P(1175752247);
                Attributes attributes2 = musicSummaries.getAttributes();
                Integer playCount = attributes2 != null ? attributes2.getPlayCount() : null;
                if (playCount != null) {
                    int iIntValue = playCount.intValue();
                    strQ = O1.q.q(R.plurals.play_count, iIntValue, new Object[]{Integer.valueOf(iIntValue)}, c6994qI);
                }
                c6994qI.Y(false);
            } else {
                c6994qI.P(1175929226);
                Attributes attributes3 = musicSummaries.getAttributes();
                Integer listenTimeInMinutes = attributes3 != null ? attributes3.getListenTimeInMinutes() : null;
                if (listenTimeInMinutes != null) {
                    int iIntValue2 = listenTimeInMinutes.intValue();
                    strQ = O1.q.q(R.plurals.duration_in_minutes, iIntValue2, new Object[]{Integer.valueOf(iIntValue2)}, c6994qI);
                }
                c6994qI.Y(false);
            }
            String str = strQ;
            String title = musicSummaries.unwrapEntity().getTitle();
            boolean z10 = musicSummaries.unwrapEntity().getId() != null;
            c6994qI.P(-793339003);
            boolean zC = ((i11 & 896) == 256) | c6994qI.C(musicSummaries);
            Object objA = c6994qI.A();
            if (zC || objA == InterfaceC6988n.a.f86081a) {
                objA = new C2528t(lVar, 5, musicSummaries);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            i iVarC = U.c(aVar, z10, null, null, (p308oi.a) objA, 14);
            C2047a1 c2047a1A = Y0.a(C2057e.f18731a, c.a.f14349k, c6994qI, 48);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            i iVarC2 = h.c(iVarC, c6994qI);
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
            H1.c(iVarC2, InterfaceC5563g.a.f66769d, c6994qI);
            c6994qI.P(-2137109961);
            if (year != null && title != null && str != null) {
                i iVarH = O0.h(aVar, C6704w.f82189c, 0.0f, 2);
                if (1.0f <= 0.0d) {
                    T.a.a("invalid weight; must be greater than zero");
                }
                e(iVarH.d1(new C2100x0(1.0f, true)), year.toString(), title, str, c6994qI, 0);
            }
            c6994qI.Y(false);
            c6994qI.P(-2137097006);
            p003a0.g gVar = kotlin.jvm.internal.l.c(musicSummaries.unwrapEntity().getType(), Type.ARTISTS.getType()) ? p003a0.h.f28635a : ((f) c6994qI.y(n.f17011f)).f35681f;
            c6994qI.Y(false);
            G1.a(C2062f1.n(O0.j(aVar, 0.0f, 0.0f, C6704w.f82189c, 0.0f, 11), C6704w.f82191e), musicSummaries.unwrapEntity().getImageUrl(), null, 1.0f, gVar, false, p199j7.a.SPECIFIC_RECTANGLE.a(), new C2558y(m.c(F.o(musicSummaries.unwrapEntity().getArtworkBGColor()))), null, null, 0, null, c6994qI, 199686, 0, 3844);
            c6994qI = c6994qI;
            c6994qI.Y(true);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new k1(i10, 3, musicSummaries, lVar);
        }
    }
}
