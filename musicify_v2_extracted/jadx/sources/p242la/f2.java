package p242la;

import E1.M;
import F3.m;
import H0.h;
import Hj.d;
import J3.C1344j;
import J3.C1366x;
import Kf.f;
import O.v1;
import O0.e;
import O0.i;
import O1.a;
import O1.b;
import O1.j;
import Q.k;
import Rb.A;
import Rb.C1872a;
import Rb.I;
import S.C2047a1;
import S.C2057e;
import S.C2062f1;
import S.C2076l;
import S.C2086q;
import S.C2099x;
import S.C2100x0;
import S.C2103z;
import S.D0;
import S.O0;
import S.T0;
import S.Y0;
import Sb.C2214i5;
import Sb.G1;
import Sb.T2;
import Sb.U;
import Sb.V;
import Sb.Z3;
import V0.C2558y;
import Vb.C2587o;
import W.W;
import W8.c;
import X.C2677d;
import X.InterfaceC2687n;
import Z2.C2746c;
import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.mediaapi.models.Concert;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.Display;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.models.internals.Title;
import com.apple.android.music.playback.BR;
import com.apple.android.music.player.K0;
import com.apple.android.music.player2.C4006x;
import com.apple.android.music.utils.C4170q0;
import com.apple.android.music.utils.F;
import com.apple.android.music.utils.J;
import com.google.android.exoplayer2.C;
import com.google.android.gms.internal.measurement.C4609h0;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p033b9.C3087a;
import p036bc.g;
import p042bi.n;
import p042bi.v;
import p042bi.y;
import p252m1.InterfaceC5434a0;
import p252m1.InterfaceC5440d0;
import p252m1.O;
import p252m1.Z;
import p252m1.y0;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.p;
import p308oi.q;
import p312p1.C5675o0;
import p446w0.S5;
import p506z0.C6994q;
import p506z0.E1;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p506z0.S0;
import p507z1.X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class f2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f63944a = c.f24804a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ l2 f63945a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ float f63946b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ C2677d f63947c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ b f63948d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ float f63949e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ v1 f63950f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ Relationship f63951g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ int f63952h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ int f63953j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final /* synthetic */ List<MediaEntity> f63954k;
        public final /* synthetic */ A l;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public final /* synthetic */ k2 f63955x;

        public a(l2 l2Var, float f10, C2677d c2677d, b bVar, float f11, v1 v1Var, Relationship relationship, int i10, int i11, List list, A a10, k2 k2Var) {
            this.f63945a = l2Var;
            this.f63946b = f10;
            this.f63947c = c2677d;
            this.f63948d = bVar;
            this.f63949e = f11;
            this.f63950f = v1Var;
            this.f63951g = relationship;
            this.f63952h = i10;
            this.f63953j = i11;
            this.f63954k = list;
            this.l = a10;
            this.f63955x = k2Var;
        }

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                i.a aVar = i.a.f14365a;
                interfaceC6988n2.P(1558508311);
                final l2 l2Var = this.f63945a;
                boolean zC = interfaceC6988n2.C(l2Var);
                Object objA = interfaceC6988n2.A();
                InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
                if (zC || objA == c0912a) {
                    objA = new q() { // from class: la.c2
                        @Override // p308oi.q
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            InterfaceC5440d0 layout = (InterfaceC5440d0) obj;
                            Z measurable = (Z) obj2;
                            a aVar2 = (a) obj3;
                            l.g(layout, "$this$layout");
                            l.g(measurable, "measurable");
                            y0 y0VarZ = measurable.z(aVar2.f14391a);
                            int i10 = y0VarZ.f65020b;
                            l2 l2Var2 = l2Var;
                            if (i10 > l2Var2.f64061a) {
                                l2Var2.f64061a = i10;
                            }
                            return layout.G0(y0VarZ.f65019a, b.f(l2Var2.f64061a, aVar2.f14391a), y.f36259a, new C3087a(y0VarZ, 6));
                        }
                    };
                    interfaceC6988n2.t(objA);
                }
                interfaceC6988n2.J();
                i iVarA = O.a(aVar, (q) objA);
                e.b bVar = O0.c.a.f14348j;
                T0 t0B = O0.b(0.0f, 0.0f, this.f63946b, 0.0f, 11);
                interfaceC6988n2.P(1558535252);
                final Relationship relationship = this.f63951g;
                boolean zC2 = interfaceC6988n2.C(relationship);
                final int i10 = this.f63952h;
                boolean zE = zC2 | interfaceC6988n2.e(i10);
                final int i11 = this.f63953j;
                boolean zE2 = zE | interfaceC6988n2.e(i11);
                final List<MediaEntity> list = this.f63954k;
                boolean zC3 = zE2 | interfaceC6988n2.C(list);
                Object objA2 = interfaceC6988n2.A();
                if (zC3 || objA2 == c0912a) {
                    objA2 = new p308oi.l() { // from class: la.d2
                        @Override // p308oi.l
                        public final Object invoke(Object obj) {
                            MediaEntity mediaEntity;
                            int iIntValue = ((Integer) obj).intValue();
                            Relationship relationship2 = relationship;
                            String id2 = null;
                            if (relationship2 != null && iIntValue == 0) {
                                MediaEntity[] entities = relationship2.getEntities();
                                if (entities != null && (mediaEntity = (MediaEntity) n.S(entities)) != null) {
                                    id2 = mediaEntity.getId();
                                }
                                return A.b.e("featured-", id2);
                            }
                            int i12 = (iIntValue - i10) * i11;
                            MediaEntity mediaEntity2 = (MediaEntity) v.e0(i12, list);
                            return "top-songs-" + i12 + "-" + (mediaEntity2 != null ? mediaEntity2.getId() : null);
                        }
                    };
                    interfaceC6988n2.t(objA2);
                }
                interfaceC6988n2.J();
                h hVarC = H0.i.c(-263836380, true, new e2(this.f63951g, this.l, this.f63955x, list, this.f63952h, this.f63953j), interfaceC6988n2);
                X.A.a(this.f63947c, iVarA, t0B, this.f63948d, 0, this.f63949e, bVar, this.f63950f, false, (p308oi.l) objA2, null, null, null, hVarC, interfaceC6988n2, 1572864, 15120);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC2687n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ float f63956a;

        public b(float f10) {
            this.f63956a = f10;
        }

        @Override // X.InterfaceC2687n
        public final int a(W w, int i10) {
            return (int) w.A1(this.f63956a);
        }
    }

    public static final void a(final Concert concert, final i iVar, InterfaceC6988n interfaceC6988n, final int i10) {
        i iVar2;
        String artworkBGColor;
        C6994q c6994qI = interfaceC6988n.i(1595022219);
        int i11 = (c6994qI.C(concert) ? 4 : 2) | i10 | (c6994qI.O(iVar) ? 32 : 16);
        if ((i11 & 19) == 18 && c6994qI.j()) {
            c6994qI.I();
            iVar2 = iVar;
        } else {
            Context context = (Context) c6994qI.y(AndroidCompositionLocals_androidKt.f29972b);
            LocalDateTime startLocalDateTime = concert.getStartLocalDateTime();
            if (startLocalDateTime == null) {
                S0 s0A0 = c6994qI.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p172i0.b(i10, 1, concert, iVar);
                    return;
                }
                return;
            }
            ZoneId zoneId = concert.getZoneId();
            if (zoneId == null) {
                S0 s0A1 = c6994qI.a0();
                if (s0A1 != null) {
                    s0A1.f85921d = new p(iVar, i10) { // from class: la.Y1

                        /* JADX INFO: renamed from: b, reason: collision with root package name */
                        public final /* synthetic */ i f63833b;

                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM = o.m(1);
                            f2.a(this.f63832a, this.f63833b, (InterfaceC6988n) obj, iM);
                            return Unit.f62964a;
                        }
                    };
                    return;
                }
                return;
            }
            MediaEntity venue = concert.getVenue();
            MediaEntity artist = concert.getArtist();
            C2558y c2558y = (artist == null || (artworkBGColor = artist.getArtworkBGColor()) == null) ? null : new C2558y(m.c(F.o(artworkBGColor)));
            Date dateFrom = Date.from(startLocalDateTime.atZone(zoneId).toInstant());
            String strF = C4609h0.f(concert);
            String title = venue != null ? venue.getTitle() : null;
            l.d(dateFrom);
            String strT = J.t(context, dateFrom, zoneId);
            iVar2 = iVar;
            b(iVar2, strF, title, strT, startLocalDateTime, artist != null ? artist.getImageUrl() : null, c2558y, C4170q0.c(concert), c6994qI, (i11 >> 3) & 14);
        }
        S0 s0A2 = c6994qI.a0();
        if (s0A2 != null) {
            s0A2.f85921d = new O9.l(i10, 1, concert, iVar2);
        }
    }

    public static final void b(final i iVar, final String str, final String str2, final String str3, final LocalDateTime localDateTime, final String str4, final C2558y c2558y, final int i10, InterfaceC6988n interfaceC6988n, final int i11) {
        int i12;
        String str5;
        i.a aVar;
        boolean z10;
        X x10;
        long j10;
        C6994q c6994qI = interfaceC6988n.i(-54808104);
        if ((i11 & 6) == 0) {
            i12 = (c6994qI.O(iVar) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= c6994qI.O(str) ? 32 : 16;
        }
        if ((i11 & BR.showDescription) == 0) {
            i12 |= c6994qI.O(str2) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i12 |= c6994qI.O(str3) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i11 & 24576) == 0) {
            i12 |= c6994qI.C(localDateTime) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i11) == 0) {
            str5 = str4;
            i12 |= c6994qI.O(str5) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE;
        } else {
            str5 = str4;
        }
        if ((1572864 & i11) == 0) {
            i12 |= c6994qI.O(c2558y) ? 1048576 : 524288;
        }
        if ((12582912 & i11) == 0) {
            i12 |= c6994qI.e(i10) ? 8388608 : 4194304;
        }
        int i13 = i12;
        if ((i13 & 4793491) == 4793490 && c6994qI.j()) {
            c6994qI.I();
        } else {
            E1 e10 = Rb.n.f17010e;
            X xD = ((g) c6994qI.y(e10)).f35717u.d(c6994qI);
            X xD2 = ((g) c6994qI.y(e10)).w.d(c6994qI);
            long jF = C1872a.f(c6994qI);
            long jG = C1872a.g(0L, c6994qI, 1);
            V.a aVarA = V.a(c6994qI);
            i iVarE = C2062f1.e(iVar, 1.0f);
            C2047a1 c2047a1A = Y0.a(C2057e.f18731a, O0.c.a.f14349k, c6994qI, 48);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            i iVarC = O0.h.c(iVarE, c6994qI);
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
            i.a aVar3 = i.a.f14365a;
            M.c(C2062f1.s(aVar3, ((p036bc.l) c6994qI.y(Rb.n.f17008c)).f35817b), c6994qI);
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14339a, false);
            int iHashCode2 = Long.hashCode(c6994qI.f86140T);
            J0 j0T2 = c6994qI.T();
            i iVarC2 = O0.h.c(aVar3, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            H1.c(interfaceC5434a0D, cVar, c6994qI);
            H1.c(j0T2, eVar, c6994qI);
            C1366x.f(iHashCode2, c6994qI, bVar, c6994qI, c0784a);
            H1.c(iVarC2, dVar, c6994qI);
            C2086q c2086q = C2086q.f18836a;
            G1.a(C2062f1.n(aVar3, I1.f63585a), str5, null, 1.0f, p003a0.h.f28635a, false, null, c2558y, null, null, i10, null, c6994qI, ((i13 >> 12) & 112) | 3078 | ((i13 << 3) & 29360128), (i13 >> 21) & 14, 2916);
            i iVarA = c2086q.a(aVar3, O0.c.a.f14347i);
            float f10 = I1.f63586b;
            i iVarB = D0.b(iVarA, f10, f10);
            int i14 = i13 >> 9;
            c6994qI = c6994qI;
            U.a(iVarB, localDateTime, aVarA, true, c6994qI, (i14 & 112) | 3072, 0);
            c6994qI.Y(true);
            M.c(C2062f1.s(aVar3, I1.f63587c), c6994qI);
            if (1.0f <= 0.0d) {
                T.a.a("invalid weight; must be greater than zero");
            }
            C2100x0 c2100x0 = new C2100x0(1.0f, true);
            C2103z c2103zA = C2099x.a(C2057e.f18735e, O0.c.a.f14350m, c6994qI, 6);
            int iHashCode3 = Long.hashCode(c6994qI.f86140T);
            J0 j0T3 = c6994qI.T();
            i iVarC3 = O0.h.c(c2100x0, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            H1.c(c2103zA, cVar, c6994qI);
            H1.c(j0T3, eVar, c6994qI);
            C1366x.f(iHashCode3, c6994qI, bVar, c6994qI, c0784a);
            H1.c(iVarC3, dVar, c6994qI);
            c6994qI.P(-695801797);
            if (str != null) {
                aVar = aVar3;
                z10 = false;
                S5.b(str, null, jF, 0L, null, null, null, 0L, null, null, 0L, 2, false, 2, 0, null, xD, c6994qI, (i13 >> 3) & 14, 24960, 110586);
                c6994qI = c6994qI;
            } else {
                aVar = aVar3;
                z10 = false;
            }
            c6994qI.Y(z10);
            c6994qI.P(-695792501);
            if (str2 != null) {
                C6994q c6994q = c6994qI;
                x10 = xD2;
                j10 = jG;
                S5.b(str2, null, j10, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, x10, c6994q, (i13 >> 6) & 14, 24960, 110586);
                c6994qI = c6994q;
            } else {
                x10 = xD2;
                j10 = jG;
            }
            c6994qI.Y(z10);
            c6994qI.P(-695782709);
            if (str3 != null) {
                C6994q c6994q2 = c6994qI;
                S5.b(str3, null, j10, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, x10, c6994q2, i14 & 14, 24960, 110586);
                c6994qI = c6994q2;
            }
            c6994qI.Y(z10);
            c6994qI.Y(true);
            M.c(C2062f1.s(aVar, I1.f63588d), c6994qI);
            c6994qI.Y(true);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: la.b2
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i11 | 1);
                    LocalDateTime localDateTime2 = localDateTime;
                    C2558y c2558y2 = c2558y;
                    int i15 = i10;
                    f2.b(iVar, str, str2, str3, localDateTime2, str4, c2558y2, i15, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void c(final MediaEntity mediaEntity, final i iVar, final A a10, final p308oi.l lVar, final p308oi.a aVar, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        final i iVar2;
        final p308oi.a aVar2;
        C6994q c6994qI = interfaceC6988n.i(-1588635261);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.C(mediaEntity) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            iVar2 = iVar;
            i11 |= c6994qI.O(iVar2) ? 32 : 16;
        } else {
            iVar2 = iVar;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.O(null) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c6994qI.O(a10) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c6994qI.C(lVar) ? 16384 : C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i10) == 0) {
            aVar2 = aVar;
            i11 |= c6994qI.C(aVar2) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE;
        } else {
            aVar2 = aVar;
        }
        if ((74899 & i11) == 74898 && c6994qI.j()) {
            c6994qI.I();
        } else {
            Context context = (Context) c6994qI.y(AndroidCompositionLocals_androidKt.f29972b);
            String title = mediaEntity.getTitle();
            if (title == null) {
                S0 s0A0 = c6994qI.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p() { // from class: la.P1
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM = o.m(i10 | 1);
                            MediaEntity mediaEntity2 = mediaEntity;
                            p308oi.l lVar2 = lVar;
                            p308oi.a aVar3 = aVar2;
                            f2.c(mediaEntity2, iVar2, a10, lVar2, aVar3, (InterfaceC6988n) obj, iM);
                            return Unit.f62964a;
                        }
                    };
                    return;
                }
                return;
            }
            String strD = B1.d(context, mediaEntity, null, a10, I.a(c6994qI));
            String strE = B1.e(context, mediaEntity, a10);
            String artworkBGColor = mediaEntity.getArtworkBGColor();
            C2558y c2558y = artworkBGColor != null ? new C2558y(m.c(F.o(artworkBGColor))) : null;
            C2214i5 c2214i5G = B1.g(mediaEntity, c6994qI, i11 & 14);
            String imageUrl = mediaEntity.getImageUrl();
            float imageAspectRatio = mediaEntity.getImageAspectRatio();
            boolean zIsFavorite = mediaEntity.isFavorite();
            boolean zIsExplicit = mediaEntity.isExplicit();
            C2558y c2558y2 = c2558y;
            int iC = C4170q0.c(mediaEntity);
            c6994qI.P(1836085206);
            int i12 = i11;
            boolean zO = ((57344 & i11) == 16384) | c6994qI.O(c2214i5G) | c6994qI.C(mediaEntity);
            Object objA = c6994qI.A();
            if (zO || objA == InterfaceC6988n.a.f86081a) {
                objA = new C4006x(lVar, c2214i5G, mediaEntity, 1);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            C2587o.a(title, iVar, imageUrl, imageAspectRatio, zIsFavorite, zIsExplicit, iC, c2558y2, strD, strE, c2214i5G, (p308oi.a) objA, aVar, c6994qI, i12 & 112, (i12 >> 9) & 896);
        }
        S0 s0A1 = c6994qI.a0();
        if (s0A1 != null) {
            s0A1.f85921d = new p() { // from class: la.X1
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i10 | 1);
                    MediaEntity mediaEntity2 = mediaEntity;
                    p308oi.l lVar2 = lVar;
                    p308oi.a aVar3 = aVar;
                    f2.c(mediaEntity2, iVar, a10, lVar2, aVar3, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void d(final Relationship relationship, final A a10, final p pVar, final p pVar2, final p308oi.l lVar, final p308oi.a aVar, InterfaceC6988n interfaceC6988n, final int i10) {
        p pVar3;
        p pVar4;
        C6994q c6994qI = interfaceC6988n.i(2019061128);
        int i11 = i10 | (c6994qI.C(relationship) ? 4 : 2) | (c6994qI.O(a10) ? 32 : 16) | (c6994qI.C(pVar) ? 256 : 128) | (c6994qI.C(pVar2) ? 2048 : 1024) | (c6994qI.C(lVar) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ) | (c6994qI.C(aVar) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE);
        if ((74899 & i11) == 74898 && c6994qI.j()) {
            c6994qI.I();
            pVar3 = pVar;
            pVar4 = pVar2;
        } else {
            MediaEntity[] entities = relationship.getEntities();
            if (entities == null) {
                S0 s0A0 = c6994qI.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p(a10, pVar, pVar2, lVar, aVar, i10) { // from class: la.U1

                        /* JADX INFO: renamed from: b, reason: collision with root package name */
                        public final /* synthetic */ A f63765b;

                        /* JADX INFO: renamed from: c, reason: collision with root package name */
                        public final /* synthetic */ p f63766c;

                        /* JADX INFO: renamed from: d, reason: collision with root package name */
                        public final /* synthetic */ p f63767d;

                        /* JADX INFO: renamed from: e, reason: collision with root package name */
                        public final /* synthetic */ p308oi.l f63768e;

                        /* JADX INFO: renamed from: f, reason: collision with root package name */
                        public final /* synthetic */ p308oi.a f63769f;

                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM = o.m(1);
                            p308oi.l lVar2 = this.f63768e;
                            p308oi.a aVar2 = this.f63769f;
                            f2.d(this.f63764a, this.f63765b, this.f63766c, this.f63767d, lVar2, aVar2, (InterfaceC6988n) obj, iM);
                            return Unit.f62964a;
                        }
                    };
                    return;
                }
                return;
            }
            MediaEntity mediaEntity = (MediaEntity) n.S(entities);
            if (mediaEntity == null) {
                S0 s0A1 = c6994qI.a0();
                if (s0A1 != null) {
                    s0A1.f85921d = new p(a10, pVar, pVar2, lVar, aVar, i10) { // from class: la.V1

                        /* JADX INFO: renamed from: b, reason: collision with root package name */
                        public final /* synthetic */ A f63782b;

                        /* JADX INFO: renamed from: c, reason: collision with root package name */
                        public final /* synthetic */ p f63783c;

                        /* JADX INFO: renamed from: d, reason: collision with root package name */
                        public final /* synthetic */ p f63784d;

                        /* JADX INFO: renamed from: e, reason: collision with root package name */
                        public final /* synthetic */ p308oi.l f63785e;

                        /* JADX INFO: renamed from: f, reason: collision with root package name */
                        public final /* synthetic */ p308oi.a f63786f;

                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM = o.m(1);
                            p308oi.l lVar2 = this.f63785e;
                            p308oi.a aVar2 = this.f63786f;
                            f2.d(this.f63781a, this.f63782b, this.f63783c, this.f63784d, lVar2, aVar2, (InterfaceC6988n) obj, iM);
                            return Unit.f62964a;
                        }
                    };
                    return;
                }
                return;
            }
            pVar3 = pVar;
            pVar4 = pVar2;
            c6994qI.P(-1966587689);
            boolean zO = c6994qI.O(entities);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (zO || objA == c0912a) {
                objA = n.m0(entities);
                c6994qI.t(objA);
            }
            List list = (List) objA;
            c6994qI.Y(false);
            p069d1.a aVar2 = (p069d1.a) c6994qI.y(C5675o0.l);
            i.a aVar3 = i.a.f14365a;
            c6994qI.P(-1966574858);
            Object objA2 = c6994qI.A();
            if (objA2 == c0912a) {
                objA2 = C1344j.c(c6994qI);
            }
            k kVar = (k) objA2;
            c6994qI.Y(false);
            c6994qI.P(-1966580201);
            boolean zC = c6994qI.C(aVar2) | ((i11 & 7168) == 2048) | c6994qI.C(list);
            Object objA3 = c6994qI.A();
            if (zC || objA3 == c0912a) {
                objA3 = new K0(aVar2, pVar4, list, 1);
                c6994qI.t(objA3);
            }
            p308oi.a aVar4 = (p308oi.a) objA3;
            c6994qI.Y(false);
            c6994qI.P(-1966582101);
            boolean zC2 = c6994qI.C(list) | ((i11 & 896) == 256);
            Object objA4 = c6994qI.A();
            if (zC2 || objA4 == c0912a) {
                objA4 = new L1.i(pVar3, 6, list);
                c6994qI.t(objA4);
            }
            c6994qI.Y(false);
            i iVarD = K.U.d(aVar3, kVar, null, false, aVar4, (p308oi.a) objA4, BR.topBody);
            if (mediaEntity instanceof Concert) {
                c6994qI.P(-834168774);
                a((Concert) mediaEntity, iVarD, c6994qI, 0);
                c6994qI.Y(false);
            } else {
                c6994qI.P(-834099334);
                c(mediaEntity, iVarD, a10, lVar, aVar, c6994qI, ((i11 << 6) & 7168) | BR.showDescription | (57344 & i11) | (i11 & 458752));
                c6994qI.Y(false);
            }
        }
        S0 s0A2 = c6994qI.a0();
        if (s0A2 != null) {
            final p pVar5 = pVar3;
            final p pVar6 = pVar4;
            s0A2.f85921d = new p(a10, pVar5, pVar6, lVar, aVar, i10) { // from class: la.W1

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ A f63794b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ p f63795c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ p f63796d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ p308oi.l f63797e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ p308oi.a f63798f;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(1);
                    p308oi.l lVar2 = this.f63797e;
                    p308oi.a aVar5 = this.f63798f;
                    f2.d(this.f63793a, this.f63794b, this.f63795c, this.f63796d, lVar2, aVar5, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x006c  */
    public static final void e(k2 k2Var, InterfaceC6988n interfaceC6988n, int i10) {
        Relationship relationship;
        Map<String, Relationship> relationships;
        String stringForDisplay;
        Attributes attributes;
        Display display;
        Attributes attributes2;
        boolean z10;
        i.a aVar;
        C6994q c6994q;
        Attributes attributes3;
        Title title;
        Attributes attributes4;
        Title title2;
        Map<String, Relationship> relationships2;
        Relationship relationship2;
        k2 callbacks = k2Var;
        l.g(callbacks, "callbacks");
        C6994q c6994qI = interfaceC6988n.i(-1399593107);
        if ((((c6994qI.C(callbacks) ? 4 : 2) | i10) & 3) == 2 && c6994qI.j()) {
            c6994qI.I();
            c6994q = c6994qI;
        } else {
            MediaEntity mediaEntity = callbacks.f64038a;
            if (mediaEntity == null || (relationships2 = mediaEntity.getRelationships()) == null || (relationship2 = relationships2.get("contents")) == null) {
                relationship = null;
            } else {
                MediaEntity[] entities = relationship2.getEntities();
                if ((entities != null ? (MediaEntity) n.S(entities) : null) == null) {
                    relationship2 = null;
                }
                if (relationship2 == null) {
                    relationship = null;
                } else {
                    MediaEntity[] entities2 = relationship2.getEntities();
                    if (d.c(entities2 != null ? (MediaEntity) n.S(entities2) : null)) {
                        relationship = relationship2;
                    } else {
                        relationship = null;
                    }
                }
            }
            c6994qI.P(-1857510722);
            MediaEntity mediaEntity2 = callbacks.f64039b;
            boolean zO = c6994qI.O(mediaEntity2);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (zO || objA == c0912a) {
                objA = I.k((mediaEntity2 == null || (relationships = mediaEntity2.getRelationships()) == null) ? null : relationships.get("contents"));
                c6994qI.t(objA);
            }
            List list = (List) objA;
            c6994qI.Y(false);
            E1 e10 = Rb.n.f17008c;
            float f10 = ((p036bc.l) c6994qI.y(e10)).f35817b;
            if (mediaEntity == null || (attributes4 = mediaEntity.getAttributes()) == null || (title2 = attributes4.getTitle()) == null || (stringForDisplay = title2.getStringForDisplay()) == null) {
                stringForDisplay = "";
            }
            String str = stringForDisplay;
            c6994qI.P(-1857493490);
            boolean zO2 = c6994qI.O(mediaEntity);
            Object objA2 = c6994qI.A();
            if (zO2 || objA2 == c0912a) {
                String kind = (mediaEntity == null || (attributes2 = mediaEntity.getAttributes()) == null) ? null : attributes2.getKind();
                Map<String, List<String>> variants = (mediaEntity == null || (attributes = mediaEntity.getAttributes()) == null || (display = attributes.getDisplay()) == null) ? null : display.getVariants();
                if (variants == null) {
                    variants = y.f36259a;
                }
                objA2 = new A(kind, variants);
                c6994qI.t(objA2);
            }
            A a10 = (A) objA2;
            c6994qI.Y(false);
            W8.e eVar = W8.e.f24820a;
            W8.d dVar = W8.d.Swiping;
            eVar.getClass();
            c cVar = f63944a;
            float fB = W8.e.b(cVar, dVar, false, c6994qI, 3126, 4);
            C6994q c6994q2 = c6994qI;
            c6994q2.P(-1857478208);
            boolean zIsEmpty = list.isEmpty();
            e.a aVar2 = O0.c.a.f14350m;
            i.a aVar3 = i.a.f14365a;
            if (zIsEmpty) {
                if (relationship != null) {
                    i iVarS = C2062f1.s(aVar3, fB);
                    C2103z c2103zA = C2099x.a(C2057e.f18733c, aVar2, c6994q2, 0);
                    int iHashCode = Long.hashCode(c6994q2.f86140T);
                    J0 j0T = c6994q2.T();
                    i iVarC = O0.h.c(iVarS, c6994q2);
                    InterfaceC5563g.f66765I.getClass();
                    E.a aVar4 = InterfaceC5563g.a.f66767b;
                    c6994q2.G();
                    if (c6994q2.f86139S) {
                        c6994q2.H(aVar4);
                    } else {
                        c6994q2.r();
                    }
                    H1.c(c2103zA, InterfaceC5563g.a.f66771f, c6994q2);
                    H1.c(j0T, InterfaceC5563g.a.f66770e, c6994q2);
                    H1.a(c6994q2, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
                    H1.b(c6994q2, InterfaceC5563g.a.f66773h);
                    H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994q2);
                    Z3.a(O0.j(aVar3, f10, 0.0f, 0.0f, 0.0f, 14), str, null, false, null, c6994q2, 221184, 12);
                    d(relationship, a10, callbacks.f64040c, callbacks.f64041d, callbacks.f64042e, callbacks.f64043f, c6994q2, 0);
                    c6994q2 = c6994q2;
                    c6994q2.Y(true);
                }
                c6994q2.Y(false);
                S0 s0A0 = c6994q2.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new com.apple.android.music.collection2.fragment.i(i10, 1, callbacks);
                    return;
                }
                return;
            }
            c6994q2.Y(false);
            float f11 = ((p036bc.l) c6994q2.y(e10)).f35820e;
            int i11 = ((p036bc.l) c6994q2.y(e10)).f35812D.f35868a;
            final int i12 = relationship != null ? 1 : 0;
            float size = list.size() / i11;
            Relationship relationship3 = relationship;
            final int iCeil = (int) Math.ceil(size);
            c6994q2.P(-1857438615);
            boolean zE = c6994q2.e(i12) | c6994q2.e(iCeil);
            Object objA3 = c6994q2.A();
            if (zE || objA3 == c0912a) {
                objA3 = new p308oi.a() { // from class: la.Q1
                    @Override // p308oi.a
                    public final Object invoke() {
                        return Integer.valueOf(i12 + iCeil);
                    }
                };
                c6994q2.t(objA3);
            }
            c6994q2.Y(false);
            final C2677d c2677dB = X.X.b((p308oi.a) objA3, 0, c6994q2, 6);
            O1.c cVar2 = (O1.c) c6994q2.y(C5675o0.f67966h);
            final int iX0 = cVar2.x0(f10);
            final float fX0 = cVar2.x0(f11) + ((int) cVar2.A1(fB));
            c6994q2.P(-1857420207);
            boolean zO3 = c6994q2.O(c2677dB) | c6994q2.d(fX0);
            float f12 = f10;
            Object objA4 = c6994q2.A();
            if (zO3 || objA4 == c0912a) {
                objA4 = new p308oi.l() { // from class: la.R1
                    @Override // p308oi.l
                    public final Object invoke(Object obj) {
                        int iIntValue = ((Integer) obj).intValue();
                        C2677d c2677d = c2677dB;
                        if (iIntValue < 0 || iIntValue > c2677d.o()) {
                            c2677d.getClass();
                            R.d.a("page " + iIntValue + " is not within the range 0 to " + c2677d.o());
                        }
                        return Float.valueOf(((iIntValue - c2677d.l()) - c2677d.m()) * fX0);
                    }
                };
                c6994q2.t(objA4);
            }
            final p308oi.l lVar = (p308oi.l) objA4;
            c6994q2.Y(false);
            c6994q2.P(-1857417061);
            boolean zD = c6994q2.d(fB);
            Object objA5 = c6994q2.A();
            if (zD || objA5 == c0912a) {
                objA5 = new b(fB);
                c6994q2.t(objA5);
            }
            b bVar = (b) objA5;
            c6994q2.Y(false);
            int iC = W8.e.c(cVar, c6994q2, 54);
            if (iC < 0) {
                R.d.a("pages should be greater than or equal to 0. You have used " + iC + '.');
            }
            v1 v1VarC = Eg.b.c(c2677dB, new X.O(iC), c6994q2, 0, 28);
            c6994q2.P(-1857385177);
            boolean zD2 = c6994q2.d(fB) | c6994q2.e(i11) | c6994q2.e(i12);
            Object objA6 = c6994q2.A();
            if (zD2 || objA6 == c0912a) {
                objA6 = new l2();
                c6994q2.t(objA6);
            }
            l2 l2Var = (l2) objA6;
            Object objD = J3.C.d(-1857377308, c6994q2, false);
            if (objD == c0912a) {
                objD = new A((String) null, 3);
                c6994q2.t(objD);
            }
            A a11 = (A) objD;
            c6994q2.Y(false);
            C2103z c2103zA2 = C2099x.a(C2057e.f18733c, aVar2, c6994q2, 0);
            int iHashCode2 = Long.hashCode(c6994q2.f86140T);
            J0 j0T2 = c6994q2.T();
            i iVarC2 = O0.h.c(aVar3, c6994q2);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar5 = InterfaceC5563g.a.f66767b;
            c6994q2.G();
            if (c6994q2.f86139S) {
                c6994q2.H(aVar5);
            } else {
                c6994q2.r();
            }
            InterfaceC5563g.a.c cVar3 = InterfaceC5563g.a.f66771f;
            H1.c(c2103zA2, cVar3, c6994q2);
            InterfaceC5563g.a.e eVar2 = InterfaceC5563g.a.f66770e;
            H1.c(j0T2, eVar2, c6994q2);
            Integer numValueOf = Integer.valueOf(iHashCode2);
            InterfaceC5563g.a.b bVar2 = InterfaceC5563g.a.f66772g;
            H1.a(c6994q2, numValueOf, bVar2);
            InterfaceC5563g.a.C0784a c0784a = InterfaceC5563g.a.f66773h;
            H1.b(c6994q2, c0784a);
            InterfaceC5563g.a.d dVar2 = InterfaceC5563g.a.f66769d;
            H1.c(iVarC2, dVar2, c6994q2);
            i iVarG = f.g(C2062f1.e(aVar3, 1.0f));
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14339a, false);
            int iHashCode3 = Long.hashCode(c6994q2.f86140T);
            J0 j0T3 = c6994q2.T();
            i iVarC3 = O0.h.c(iVarG, c6994q2);
            c6994q2.G();
            if (c6994q2.f86139S) {
                c6994q2.H(aVar5);
            } else {
                c6994q2.r();
            }
            H1.c(interfaceC5434a0D, cVar3, c6994q2);
            H1.c(j0T3, eVar2, c6994q2);
            C1366x.f(iHashCode3, c6994q2, bVar2, c6994q2, c0784a);
            H1.c(iVarC3, dVar2, c6994q2);
            c6994q2.P(1558451864);
            if (relationship3 != null) {
                i iVarT = C2062f1.t(aVar3, 0.0f, fB - f12, 1);
                c6994q2.P(1558463454);
                boolean zE2 = c6994q2.e(iX0) | c6994q2.O(lVar);
                Object objA7 = c6994q2.A();
                if (zE2 || objA7 == c0912a) {
                    objA7 = new p308oi.l() { // from class: la.S1
                        @Override // p308oi.l
                        public final Object invoke(Object obj) {
                            O1.c offset = (O1.c) obj;
                            l.g(offset, "$this$offset");
                            return new j((((long) 0) & 4294967295L) | (((long) (p347qi.a.b(((Number) lVar.invoke(0)).floatValue()) + iX0)) << 32));
                        }
                    };
                    c6994q2.t(objA7);
                }
                z10 = false;
                c6994q2.Y(false);
                aVar = aVar3;
                Z3.a(D0.a(iVarT, (p308oi.l) objA7), str, null, false, null, c6994q2, 221184, 12);
            } else {
                z10 = false;
                aVar = aVar3;
            }
            c6994q2.Y(z10);
            String stringForDisplay2 = (r16 == 0 || (attributes3 = mediaEntity2.getAttributes()) == null || (title = attributes3.getTitle()) == null) ? null : title.getStringForDisplay();
            c6994q2.P(1558474603);
            if (stringForDisplay2 != null) {
                boolean z11 = list.size() >= 6;
                i iVarJ = O0.j(aVar, 0.0f, 0.0f, f12, 0.0f, 11);
                f12 = f12;
                c6994q2.P(1558488539);
                boolean zO4 = c6994q2.O(lVar) | c6994q2.e(i12) | c6994q2.e(iX0);
                Object objA8 = c6994q2.A();
                if (zO4 || objA8 == c0912a) {
                    objA8 = new p308oi.l() { // from class: la.T1
                        @Override // p308oi.l
                        public final Object invoke(Object obj) {
                            O1.c offset = (O1.c) obj;
                            l.g(offset, "$this$offset");
                            float fFloatValue = ((Number) lVar.invoke(Integer.valueOf(i12))).floatValue();
                            if (fFloatValue < 0.0f) {
                                fFloatValue = 0.0f;
                            }
                            return new j((((long) (p347qi.a.b(fFloatValue) + iX0)) << 32) | (((long) 0) & 4294967295L));
                        }
                    };
                    c6994q2.t(objA8);
                }
                c6994q2.Y(false);
                i iVarA = D0.a(iVarJ, (p308oi.l) objA8);
                callbacks = k2Var;
                J j10 = callbacks.f64046i;
                Z3.a(iVarA, stringForDisplay2, null, z11 && j10 != null, z11 ? j10 : null, c6994q2, 0, 12);
            } else {
                callbacks = k2Var;
            }
            c6994q = c6994q2;
            c6994q.Y(false);
            c6994q.Y(true);
            p506z0.F.a(Rb.n.f17019o.b(a11), H0.i.c(-1791611613, true, new a(l2Var, f12, c2677dB, bVar, f11, v1VarC, relationship3, i12, i11, list, a10, callbacks), c6994q), c6994q, 56);
            c6994q.Y(true);
        }
        S0 s0A1 = c6994q.a0();
        if (s0A1 != null) {
            s0A1.f85921d = new com.apple.android.music.library3.O(i10, 1, callbacks);
        }
    }

    public static final void f(final List list, final int i10, final int i11, final String str, final C2746c c2746c, final K k10, InterfaceC6988n interfaceC6988n, final int i12) {
        boolean z10;
        C6994q c6994qI = interfaceC6988n.i(1099918492);
        int i13 = i12 | (c6994qI.C(list) ? 4 : 2) | (c6994qI.e(i10) ? 32 : 16) | (c6994qI.e(i11) ? 256 : 128) | (c6994qI.O(str) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024);
        boolean zC = c6994qI.C(c2746c);
        int i14 = C.ROLE_FLAG_HAS_CHAPTER_TRACK;
        int i15 = i13 | (zC ? 16384 : C.ROLE_FLAG_EASY_TO_READ) | (c6994qI.C(k10) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE);
        if ((74899 & i15) == 74898 && c6994qI.j()) {
            c6994qI.I();
        } else {
            int i16 = (i10 + i11) - 1;
            int iS = p042bi.o.s(list);
            int i17 = i16 > iS ? iS : i16;
            if (i10 > i17) {
                S0 s0A0 = c6994qI.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new T2(list, i10, i11, str, c2746c, k10, i12);
                    return;
                }
                return;
            }
            int i18 = i10;
            final C2746c c2746c2 = c2746c;
            i.a aVar = i.a.f14365a;
            boolean z11 = false;
            C2103z c2103zA = C2099x.a(C2057e.f18733c, O0.c.a.f14350m, c6994qI, 0);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            i iVarC = O0.h.c(aVar, c6994qI);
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
            c6994qI.P(-58844672);
            if (i18 <= i17) {
                i.a aVar3 = aVar;
                int i19 = i18;
                while (true) {
                    Zb.g gVar = (Zb.g) c6994qI.y(Rb.n.f17013h);
                    W8.d dVar = W8.d.Swiping;
                    boolean z12 = i19 > i18 ? true : z11;
                    c6994qI.P(-58833384);
                    boolean z13 = (57344 & i15) == i14 ? true : z11;
                    Object objA = c6994qI.A();
                    if (z13 || objA == InterfaceC6988n.a.f86081a) {
                        objA = new q() { // from class: la.Z1
                            @Override // p308oi.q
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                Integer num = (Integer) obj;
                                num.getClass();
                                List list2 = (List) obj2;
                                l.g(list2, "list");
                                l.g((ClickEvent.ClickTargetType) obj3, "<unused var>");
                                c2746c2.invoke(num, list2);
                                return Unit.f62964a;
                            }
                        };
                        c6994qI.t(objA);
                    }
                    c6994qI.Y(z11);
                    int i20 = i15 << 6;
                    i.a aVar4 = aVar3;
                    z10 = z11;
                    gVar.a(aVar4, i19, list, dVar, z12, str, (q) objA, k10, false, c6994qI, (i20 & 896) | 100666374 | (i20 & 458752) | (i20 & 29360128));
                    if (i19 == i17) {
                        break;
                    }
                    i19++;
                    i18 = i10;
                    aVar3 = aVar4;
                    z11 = z10;
                    i14 = C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                    c2746c2 = c2746c;
                }
            } else {
                z10 = false;
            }
            c6994qI.Y(z10);
            c6994qI.Y(true);
        }
        S0 s0A1 = c6994qI.a0();
        if (s0A1 != null) {
            s0A1.f85921d = new p(list, i10, i11, str, c2746c, k10, i12) { // from class: la.a2

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ List f63852a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ int f63853b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ int f63854c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ String f63855d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ C2746c f63856e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ K f63857f;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(1);
                    List list2 = this.f63852a;
                    C2746c c2746c3 = this.f63856e;
                    K k11 = this.f63857f;
                    f2.f(list2, this.f63853b, this.f63854c, this.f63855d, c2746c3, k11, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
