package p057cb;

import E1.M;
import Gj.B;
import J3.C1366x;
import K.A0;
import K.C1565w;
import K.U;
import Kf.f;
import Nj.K;
import O0.c;
import O0.h;
import O0.i;
import O2.e;
import Rb.n;
import S.A;
import S.A1;
import S.C2047a1;
import S.C2057e;
import S.C2062f1;
import S.C2076l;
import S.C2099x;
import S.C2100x0;
import S.C2103z;
import S.O0;
import S.Y0;
import S.w1;
import S.x1;
import S.z1;
import Sb.C2293u1;
import V0.AbstractC2555v;
import V0.C2558y;
import Y5.r;
import android.content.Context;
import android.view.View;
import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import com.google.android.exoplayer2.C;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p003a0.g;
import p042bi.x;
import p202ja.a1;
import p252m1.InterfaceC5434a0;
import p252m1.InterfaceC5453k;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.a;
import p308oi.p;
import p308oi.q;
import p312p1.G0;
import p446w0.N2;
import p446w0.S5;
import p506z0.C6994q;
import p506z0.E1;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p506z0.S0;
import p507z1.X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class l1 {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements q<A, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f37064a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f37065b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f37066c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p308oi.a<Unit> f37067d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ p308oi.a<Unit> f37068e;

        public a(String str, String str2, String str3, p308oi.a<Unit> aVar, p308oi.a<Unit> aVar2) {
            this.f37064a = str;
            this.f37065b = str2;
            this.f37066c = str3;
            this.f37067d = aVar;
            this.f37068e = aVar2;
        }

        @Override // p308oi.q
        public final Unit invoke(A a10, InterfaceC6988n interfaceC6988n, Integer num) {
            A ModalBottomSheet = a10;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            l.g(ModalBottomSheet, "$this$ModalBottomSheet");
            if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                i.a aVar = i.a.f14365a;
                i iVarG = O0.g(A1.a(C2062f1.e(aVar, 1.0f), G0.f67799a, new z1(0)), M.f(interfaceC6988n2, R.dimen.larger_margin), M.f(interfaceC6988n2, R.dimen.default_padding));
                C2103z c2103zA = C2099x.a(C2057e.f18733c, c.a.f14351n, interfaceC6988n2, 48);
                int iHashCode = Long.hashCode(interfaceC6988n2.m());
                J0 j0Q = interfaceC6988n2.q();
                i iVarC = h.c(iVarG, interfaceC6988n2);
                InterfaceC5563g.f66765I.getClass();
                E.a aVar2 = InterfaceC5563g.a.f66767b;
                if (interfaceC6988n2.k() == null) {
                    K.g();
                    throw null;
                }
                interfaceC6988n2.G();
                if (interfaceC6988n2.g()) {
                    interfaceC6988n2.H(aVar2);
                } else {
                    interfaceC6988n2.r();
                }
                H1.c(c2103zA, InterfaceC5563g.a.f66771f, interfaceC6988n2);
                H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n2);
                H1.a(interfaceC6988n2, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
                H1.b(interfaceC6988n2, InterfaceC5563g.a.f66773h);
                H1.c(iVarC, InterfaceC5563g.a.f66769d, interfaceC6988n2);
                l1.f(this.f37064a, this.f37065b, interfaceC6988n2, 0);
                M.c(C2062f1.f(aVar, m1.f37077e), interfaceC6988n2);
                i iVarE = C2062f1.e(aVar, 1.0f);
                l1.e(this.f37066c, this.f37067d, this.f37068e, iVarE, interfaceC6988n2, 3072);
                interfaceC6988n2.u();
            }
            return Unit.f62964a;
        }
    }

    public static final void a(final String str, final String str2, final String ctaText, final p308oi.a<Unit> onTryClick, final p308oi.a<Unit> onDismiss, InterfaceC6988n interfaceC6988n, final int i10) {
        C6994q c6994q;
        l.g(ctaText, "ctaText");
        l.g(onTryClick, "onTryClick");
        l.g(onDismiss, "onDismiss");
        C6994q c6994qI = interfaceC6988n.i(-1681817992);
        int i11 = (c6994qI.C(onDismiss) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ) | i10 | (c6994qI.O(str) ? 4 : 2) | (c6994qI.O(str2) ? 32 : 16) | (c6994qI.O(ctaText) ? 256 : 128) | (c6994qI.C(onTryClick) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024);
        if ((i11 & 9363) == 9362 && c6994qI.j()) {
            c6994qI.I();
            c6994q = c6994qI;
        } else {
            c6994q = c6994qI;
            N2.a(onDismiss, null, N2.f(true, c6994qI, 6, 2), 0.0f, false, null, p411u1.a.a(c6994qI, R.color.background_color_layer1), 0L, 0.0f, 0L, null, null, null, H0.i.c(-1510447530, true, new a(str, str2, ctaText, onTryClick, onDismiss), c6994qI), c6994q, (i11 >> 12) & 14, 3072, 8122);
        }
        S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(str, str2, ctaText, onTryClick, onDismiss, i10) { // from class: cb.e1

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ String f36974a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ String f36975b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ String f36976c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ a f36977d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ a f36978e;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(1);
                    a aVar = this.f36977d;
                    a aVar2 = this.f36978e;
                    l1.a(this.f36974a, this.f36975b, this.f36976c, aVar, aVar2, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void b(final String str, final String str2, final String ctaText, final p308oi.a<Unit> onTryClick, final p308oi.a<Unit> onNotNowClick, InterfaceC6988n interfaceC6988n, final int i10) {
        l.g(ctaText, "ctaText");
        l.g(onTryClick, "onTryClick");
        l.g(onNotNowClick, "onNotNowClick");
        C6994q c6994qI = interfaceC6988n.i(44686336);
        int i11 = i10 | (c6994qI.O(str) ? 4 : 2) | (c6994qI.O(str2) ? 32 : 16) | (c6994qI.O(ctaText) ? 256 : 128) | (c6994qI.C(onTryClick) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c6994qI.C(onNotNowClick) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ);
        if ((i11 & 9363) == 9362 && c6994qI.j()) {
            c6994qI.I();
        } else {
            i.a aVar = i.a.f14365a;
            i iVarD = C2062f1.d(aVar, 1.0f);
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(c.a.f14339a, false);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            i iVarC = h.c(iVarD, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar2 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            InterfaceC5563g.a.c cVar = InterfaceC5563g.a.f66771f;
            H1.c(interfaceC5434a0D, cVar, c6994qI);
            InterfaceC5563g.a.e eVar = InterfaceC5563g.a.f66770e;
            H1.c(j0T, eVar, c6994qI);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
            H1.a(c6994qI, numValueOf, bVar);
            InterfaceC5563g.a.C0784a c0784a = InterfaceC5563g.a.f66773h;
            H1.b(c6994qI, c0784a);
            InterfaceC5563g.a.d dVar = InterfaceC5563g.a.f66769d;
            H1.c(iVarC, dVar, c6994qI);
            i iVarD2 = C2062f1.d(aVar, 1.0f);
            WeakHashMap<View, w1> weakHashMap = w1.f18866x;
            i iVarJ = O0.j(iVarD2, 0.0f, 0.0f, 0.0f, x1.b(w1.a.c(c6994qI).f18873g, c6994qI).a(), 7);
            C2103z c2103zA = C2099x.a(C2057e.f18733c, c.a.f14350m, c6994qI, 0);
            int iHashCode2 = Long.hashCode(c6994qI.f86140T);
            J0 j0T2 = c6994qI.T();
            i iVarC2 = h.c(iVarJ, c6994qI);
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
            d(onNotNowClick, c6994qI, (i11 >> 12) & 14);
            if (1.0f <= 0.0d) {
                T.a.a("invalid weight; must be greater than zero");
            }
            i iVarH = O0.h(C2062f1.e(new C2100x0(1.0f, true), 1.0f), M.f(c6994qI, R.dimen.larger_margin), 0.0f, 2);
            InterfaceC5434a0 interfaceC5434a0D2 = C2076l.d(c.a.f14343e, false);
            int iHashCode3 = Long.hashCode(c6994qI.f86140T);
            J0 j0T3 = c6994qI.T();
            i iVarC3 = h.c(iVarH, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            H1.c(interfaceC5434a0D2, cVar, c6994qI);
            H1.c(j0T3, eVar, c6994qI);
            C1366x.f(iHashCode3, c6994qI, bVar, c6994qI, c0784a);
            H1.c(iVarC3, dVar, c6994qI);
            f(str, str2, c6994qI, i11 & 126);
            c6994qI.Y(true);
            e(ctaText, onTryClick, onNotNowClick, O0.g(A1.a(C2062f1.e(aVar, 1.0f), G0.f67799a, new z1(0)), M.f(c6994qI, R.dimen.larger_margin), M.f(c6994qI, R.dimen.default_padding)), c6994qI, (i11 >> 6) & 1022);
            c6994qI.Y(true);
            c6994qI.Y(true);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(str, str2, ctaText, onTryClick, onNotNowClick, i10) { // from class: cb.f1

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ String f36989a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ String f36990b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ String f36991c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ a f36992d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ a f36993e;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(1);
                    a aVar3 = this.f36992d;
                    a aVar4 = this.f36993e;
                    l1.b(this.f36989a, this.f36990b, this.f36991c, aVar3, aVar4, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v12, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v9, types: [bi.x] */
    public static final void c(String str, String str2, InterfaceC6988n interfaceC6988n, int i10) {
        ?? arrayList;
        String strValueOf;
        boolean z10;
        String string;
        C6994q c6994qI = interfaceC6988n.i(-1437596923);
        int i11 = (c6994qI.O(str) ? 4 : 2) | i10 | (c6994qI.O(str2) ? 32 : 16);
        if ((i11 & 19) == 18 && c6994qI.j()) {
            c6994qI.I();
        } else {
            i.a aVar = i.a.f14365a;
            i iVarN = C2062f1.n(aVar, m1.f37074b);
            g gVar = p003a0.h.f28635a;
            i iVarA = C1565w.a(f.f(iVarN, gVar), AbstractC2555v.a.g(p042bi.o.t(new C2558y(p411u1.a.a(c6994qI, R.color.monogram_gradient_end)), new C2558y(p411u1.a.a(c6994qI, R.color.monogram_gradient_start))), 0.0f, 0.0f, 14), null, 6);
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(c.a.f14343e, false);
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
            H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            if (str == null || str.length() == 0) {
                c6994qI.P(1832294604);
                if (str2 == null || (string = Gj.A.k0(str2).toString()) == null) {
                    arrayList = 0;
                } else {
                    List listA0 = Gj.A.a0(string, new String[]{" "}, 6);
                    arrayList = new ArrayList();
                    for (Object obj : listA0) {
                        if (((String) obj).length() > 0) {
                            arrayList.add(obj);
                        }
                    }
                }
                if (arrayList == 0) {
                    arrayList = x.f36258a;
                }
                if (arrayList.size() >= 2) {
                    char upperCase = Character.toUpperCase(B.n0((CharSequence) arrayList.get(0)));
                    char upperCase2 = Character.toUpperCase(B.n0((CharSequence) arrayList.get(1)));
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(upperCase);
                    sb2.append(upperCase2);
                    strValueOf = sb2.toString();
                } else {
                    strValueOf = arrayList.size() == 1 ? String.valueOf(Character.toUpperCase(B.n0((CharSequence) arrayList.get(0)))) : "";
                }
                String str3 = strValueOf;
                z10 = true;
                S5.b(str3, null, C2558y.f23307e, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((p036bc.g) c6994qI.y(n.f17010e)).f35699b.d(c6994qI), c6994qI, BR.showDescription, 0, 131066);
                c6994qI.Y(false);
            } else {
                c6994qI.P(1832007296);
                r.b(str, null, f.f(C2062f1.d(aVar, 1.0f), gVar), InterfaceC5453k.a.f64979a, null, c6994qI, (i11 & 14) | 1572912, 4024);
                c6994qI.Y(false);
                z10 = true;
            }
            c6994qI.Y(z10);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new k1(i10, 0, str, str2);
        }
    }

    public static final void d(final p308oi.a<Unit> aVar, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        C6994q c6994qI = interfaceC6988n.i(17900646);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.C(aVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i11 & 3) == 2 && c6994qI.j()) {
            c6994qI.I();
        } else {
            i.a aVar2 = i.a.f14365a;
            i iVarH = O0.h(C1565w.a(C2062f1.f(C2062f1.e(aVar2, 1.0f), m1.f37073a), AbstractC2555v.a.a(p042bi.o.t(new C2558y(p411u1.a.a(c6994qI, R.color.upsell_button_background_start_color)), new C2558y(p411u1.a.a(c6994qI, R.color.upsell_button_background_end_color))), 0.0f, 0.0f, 14), null, 6), M.f(c6994qI, R.dimen.default_padding), 0.0f, 2);
            C2047a1 c2047a1A = Y0.a(C2057e.f18731a, c.a.f14349k, c6994qI, 48);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            i iVarC = h.c(iVarH, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar3 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar3);
            } else {
                c6994qI.r();
            }
            H1.c(c2047a1A, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            i iVarF = C2062f1.f(aVar2, M.f(c6994qI, R.dimen.wordmark_default_height));
            Z0.c cVarA = p411u1.c.a(R.drawable.apple_music_wordmark, c6994qI, 6);
            long j10 = C2558y.f23307e;
            A0.a(cVarA, null, iVarF, null, null, 0.0f, new V0.r(j10, 5), c6994qI, 1572920, 56);
            String strS = O1.q.s(c6994qI, R.string.welcome_button_notnow);
            X xD = ((p036bc.g) c6994qI.y(n.f17010e)).l.d(c6994qI);
            if (1.0f <= 0.0d) {
                T.a.a("invalid weight; must be greater than zero");
            }
            C2100x0 c2100x0 = new C2100x0(1.0f, true);
            c6994qI.P(-890619254);
            boolean z10 = (i11 & 14) == 4;
            Object objA = c6994qI.A();
            if (z10 || objA == InterfaceC6988n.a.f86081a) {
                objA = new i1(0, aVar);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            S5.b(strS, O0.j(U.c(c2100x0, false, null, null, (p308oi.a) objA, 15), M.f(c6994qI, R.dimen.default_padding), 0.0f, 0.0f, 0.0f, 14), j10, 0L, null, null, null, 0L, null, new K1.h(6), 0L, 2, false, 2, 0, null, xD, c6994qI, BR.showDescription, 24960, 109560);
            c6994qI = c6994qI;
            c6994qI.Y(true);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: cb.j1
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    int iM = o.m(i10 | 1);
                    l1.d(aVar, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void e(final String str, final p308oi.a aVar, final p308oi.a aVar2, final i iVar, InterfaceC6988n interfaceC6988n, final int i10) {
        String str2;
        int i11;
        p308oi.a aVar3;
        C6994q c6994q;
        C6994q c6994qI = interfaceC6988n.i(-435006203);
        if ((i10 & 6) == 0) {
            str2 = str;
            i11 = (c6994qI.O(str2) ? 4 : 2) | i10;
        } else {
            str2 = str;
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.C(aVar) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            aVar3 = aVar2;
            i11 |= c6994qI.C(aVar3) ? 256 : 128;
        } else {
            aVar3 = aVar2;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c6994qI.O(iVar) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i11 & 1171) == 1170 && c6994qI.j()) {
            c6994qI.I();
            c6994q = c6994qI;
        } else {
            C2103z c2103zA = C2099x.a(C2057e.f18733c, c.a.f14351n, c6994qI, 48);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            i iVarC = h.c(iVar, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar4 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar4);
            } else {
                c6994qI.r();
            }
            H1.c(c2103zA, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            i.a aVar5 = i.a.f14365a;
            C2293u1.a(str2, aVar, C2062f1.e(aVar5, 1.0f), null, 0L, 0L, null, false, c6994qI, (i11 & 14) | BR.showDescription | (i11 & 112), BR.isProfileEditMode);
            M.c(C2062f1.f(aVar5, m1.f37076d), c6994qI);
            C2293u1.a(O1.q.s(c6994qI, R.string.welcome_button_notnow), aVar3, C2062f1.e(aVar5, 1.0f), null, 0L, C2558y.f23310h, null, false, c6994qI, ((i11 >> 3) & 112) | 196992, BR.isDigitalMaster);
            c6994q = c6994qI;
            c6994q.Y(true);
        }
        S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: cb.h1
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i10 | 1);
                    a aVar6 = aVar2;
                    i iVar2 = iVar;
                    l1.e(str, aVar, aVar6, iVar2, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void f(final String str, final String str2, InterfaceC6988n interfaceC6988n, final int i10) {
        C6994q c6994q;
        C6994q c6994qI = interfaceC6988n.i(1991338900);
        int i11 = i10 | (c6994qI.O(str) ? 4 : 2) | (c6994qI.O(str2) ? 32 : 16);
        if ((i11 & 19) == 18 && c6994qI.j()) {
            c6994qI.I();
            c6994q = c6994qI;
        } else {
            i.a aVar = i.a.f14365a;
            i iVarE = C2062f1.e(aVar, 1.0f);
            C2103z c2103zA = C2099x.a(C2057e.f18735e, c.a.f14351n, c6994qI, 54);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            i iVarC = h.c(iVarE, c6994qI);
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
            c(str, str2, c6994qI, i11 & 126);
            M.c(C2062f1.f(aVar, m1.f37075c), c6994qI);
            String strS = O1.q.s(c6994qI, R.string.upsell_social_title);
            E1 e10 = n.f17010e;
            X xD = ((p036bc.g) c6994qI.y(e10)).f35706i.d(c6994qI);
            E1 e11 = n.f17009d;
            S5.b(strS, O0.j(C2062f1.e(aVar, 1.0f), 0.0f, 0.0f, 0.0f, M.f(c6994qI, R.dimen.default_padding), 7), ((p036bc.a) c6994qI.y(e11)).f35667z, 0L, null, null, null, 0L, null, new K1.h(3), 0L, 0, false, 0, 0, null, xD, c6994qI, 0, 0, 130040);
            S5.b(O1.q.s(c6994qI, R.string.upsell_social_subtitle), C2062f1.e(aVar, 1.0f), ((p036bc.a) c6994qI.y(e11)).f35614A, 0L, null, null, null, 0L, null, new K1.h(3), 0L, 0, false, 0, 0, null, ((p036bc.g) c6994qI.y(e10)).f35716t.d(c6994qI), c6994qI, 48, 0, 130040);
            c6994q = c6994qI;
            c6994q.Y(true);
        }
        S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(str, str2, i10) { // from class: cb.g1

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ String f36999a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ String f37000b;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(1);
                    l1.f(this.f36999a, this.f37000b, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final String g(Context context) {
        String str;
        Qb.a.f15781a.getClass();
        String strF = Qb.a.f("FUSE.UpsellBanner.Subscribe.Short");
        if (strF.length() > 0) {
            return strF;
        }
        if (a1.d()) {
            String string = context.getString(R.string.default_welcome_button);
            l.d(string);
            return string;
        }
        e eVar = (e) a1.f60657H.getValue();
        if (eVar == null || (str = (String) eVar.c(a1.f60675r)) == null) {
            str = "";
        }
        if (str.length() != 0) {
            return str;
        }
        String string2 = context.getString(R.string.default_welcome_button_notrial);
        l.f(string2, "getString(...)");
        return string2;
    }
}
