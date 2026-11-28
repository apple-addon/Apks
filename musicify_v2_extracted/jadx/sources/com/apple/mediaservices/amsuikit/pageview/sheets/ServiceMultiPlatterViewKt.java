package com.apple.mediaservices.amsuikit.pageview.sheets;

import I.B0;
import K.C1565w;
import K.C1570y0;
import K.i1;
import K.p1;
import Nj.C1699g;
import S.C2057e;
import S.C2062f1;
import S.C2076l;
import S.C2099x;
import S.C2103z;
import S.O0;
import S.R0;
import Sb.D1;
import V0.C2558y;
import V0.a0;
import com.apple.android.music.figarometrics.events.Event;
import com.apple.android.music.mediaapi.models.internals.OfferKt;
import com.apple.android.music.playback.BR;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import com.apple.mediaservices.amskit.metrics.MetricsEventKeys;
import com.apple.mediaservices.amsuikit.pageview.PageEventMetricsHandlerKt;
import com.apple.mediaservices.amsuikit.pageview.PageViewContents;
import com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler;
import com.apple.mediaservices.amsuikit.pageview.PageViewResult;
import com.apple.mediaservices.amsuikit.pageview.PageViewState;
import com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt;
import com.apple.mediaservices.amsuikit.ui.components.ButtonLoadingState;
import com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt;
import com.apple.mediaservices.amsuikit.ui.components.ModalTopBarKt;
import com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitTheme;
import com.apple.mediaservices.amsuikit.ui.theme.AppleColorScheme;
import kotlin.Metadata;
import kotlin.Unit;
import p252m1.InterfaceC5434a0;
import p291o1.InterfaceC5563g;
import p312p1.C5651c1;
import p446w0.P3;
import p446w0.S5;
import p447w1.C6557l;
import p506z0.C6994q;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.J0;
import p506z0.S;
import p506z0.S0;
import p506z0.V;
import p507z1.X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\u001aI\u0010\f\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00070\tH\u0001¢\u0006\u0004\b\f\u0010\r\u001aG\u0010\f\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00070\t2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0003¢\u0006\u0004\b\f\u0010\u0011\u001a\u0017\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u0012\u0010\u0013\u001a=\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00172\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0003¢\u0006\u0004\b\u001b\u0010\u001c\"\u0014\u0010\u001e\u001a\u00020\u001d8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f\"\u0014\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"\"\u0014\u0010#\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\"\"\u0014\u0010$\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010\"\"\u0014\u0010&\u001a\u00020%8\u0002X\u0082T¢\u0006\u0006\n\u0004\b&\u0010\"¨\u0006'"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceMultiPlatter;", Event.PAGE, "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;", "state", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;", "handlerFactory", "Lkotlin/Function0;", "", "onDismissRequest", "Lkotlin/Function1;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;", "onComplete", ServiceMultiPlatterViewKt.TAG, "(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceMultiPlatter;Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;Loi/a;Loi/l;Lz0/n;I)V", "", "onSelectPlan", "onContinue", "(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceMultiPlatter;Loi/a;Loi/l;Loi/a;Lz0/n;I)V", "HeaderView", "(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceMultiPlatter;Lz0/n;I)V", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceMultiPlatter$Plan;", "plan", "index", "", "isSelected", "enabled", "onClick", "PlatterView", "(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceMultiPlatter$Plan;IZZLoi/a;Lz0/n;I)V", "", "TAG", "Ljava/lang/String;", "LO1/f;", "SHEET_MARGIN", "F", "PLATTER_CORNER_RADIUS", "PLATTER_BORDER_WIDTH", "", "LONG_TITLE_FONT_SCALE", "AMSUIKit_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ServiceMultiPlatterViewKt {
    private static final float LONG_TITLE_FONT_SCALE = 0.77f;
    private static final String TAG = "ServiceMultiPlatterView";
    private static final float SHEET_MARGIN = 24;
    private static final float PLATTER_CORNER_RADIUS = 12;
    private static final float PLATTER_BORDER_WIDTH = 2;

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.sheets.ServiceMultiPlatterViewKt$ServiceMultiPlatterView$6, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class AnonymousClass6 implements p308oi.q<R0, InterfaceC6988n, Integer, Unit> {
        final /* synthetic */ long $background;
        final /* synthetic */ p308oi.l<Integer, Unit> $onSelectPlan;
        final /* synthetic */ PageViewContents.DisplayPage.ServiceMultiPlatter $page;
        final /* synthetic */ p1 $verticalScroll;

        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass6(long j10, p1 p1Var, PageViewContents.DisplayPage.ServiceMultiPlatter serviceMultiPlatter, p308oi.l<? super Integer, Unit> lVar) {
            this.$background = j10;
            this.$verticalScroll = p1Var;
            this.$page = serviceMultiPlatter;
            this.$onSelectPlan = lVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$4$lambda$3$lambda$2$lambda$1$lambda$0(p308oi.l lVar, int i10) {
            lVar.invoke(Integer.valueOf(i10));
            return Unit.f62964a;
        }

        @Override // p308oi.q
        public /* bridge */ /* synthetic */ Unit invoke(R0 r10, InterfaceC6988n interfaceC6988n, Integer num) {
            invoke(r10, interfaceC6988n, num.intValue());
            return Unit.f62964a;
        }

        public final void invoke(R0 padding, InterfaceC6988n interfaceC6988n, int i10) {
            kotlin.jvm.internal.l.g(padding, "padding");
            if ((((i10 & 6) == 0 ? i10 | (interfaceC6988n.O(padding) ? 4 : 2) : i10) & 19) == 18 && interfaceC6988n.j()) {
                interfaceC6988n.I();
                return;
            }
            O0.i.a aVar = O0.i.a.f14365a;
            O0.i iVarH = O0.h(O0.e(i1.c(C1565w.b(C2062f1.d(aVar, 1.0f), this.$background, a0.f23213a), this.$verticalScroll, true, true), padding), ServiceMultiPlatterViewKt.SHEET_MARGIN, 0.0f, 2);
            PageViewContents.DisplayPage.ServiceMultiPlatter serviceMultiPlatter = this.$page;
            final p308oi.l<Integer, Unit> lVar = this.$onSelectPlan;
            C2057e.l lVar2 = C2057e.f18733c;
            O0.e.a aVar2 = O0.c.a.f14350m;
            C2103z c2103zA = C2099x.a(lVar2, aVar2, interfaceC6988n, 0);
            int iHashCode = Long.hashCode(interfaceC6988n.m());
            J0 j0Q = interfaceC6988n.q();
            O0.i iVarC = O0.h.c(iVarH, interfaceC6988n);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar3 = InterfaceC5563g.a.f66767b;
            if (interfaceC6988n.k() == null) {
                Nj.K.g();
                throw null;
            }
            interfaceC6988n.G();
            if (interfaceC6988n.g()) {
                interfaceC6988n.H(aVar3);
            } else {
                interfaceC6988n.r();
            }
            InterfaceC5563g.a.c cVar = InterfaceC5563g.a.f66771f;
            H1.c(c2103zA, cVar, interfaceC6988n);
            InterfaceC5563g.a.e eVar = InterfaceC5563g.a.f66770e;
            H1.c(j0Q, eVar, interfaceC6988n);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
            H1.a(interfaceC6988n, numValueOf, bVar);
            InterfaceC5563g.a.C0784a c0784a = InterfaceC5563g.a.f66773h;
            H1.b(interfaceC6988n, c0784a);
            InterfaceC5563g.a.d dVar = InterfaceC5563g.a.f66769d;
            H1.c(iVarC, dVar, interfaceC6988n);
            ServiceMultiPlatterViewKt.HeaderView(serviceMultiPlatter, interfaceC6988n, 0);
            O0.i iVarG = Bh.b.g(aVar);
            C2103z c2103zA2 = C2099x.a(lVar2, aVar2, interfaceC6988n, 0);
            int iHashCode2 = Long.hashCode(interfaceC6988n.m());
            J0 j0Q2 = interfaceC6988n.q();
            O0.i iVarC2 = O0.h.c(iVarG, interfaceC6988n);
            if (interfaceC6988n.k() == null) {
                Nj.K.g();
                throw null;
            }
            interfaceC6988n.G();
            if (interfaceC6988n.g()) {
                interfaceC6988n.H(aVar3);
            } else {
                interfaceC6988n.r();
            }
            H1.c(c2103zA2, cVar, interfaceC6988n);
            H1.c(j0Q2, eVar, interfaceC6988n);
            F9.k.e(iHashCode2, interfaceC6988n, bVar, interfaceC6988n, c0784a);
            H1.c(iVarC2, dVar, interfaceC6988n);
            interfaceC6988n.P(-2093576306);
            final int i11 = 0;
            for (Object obj : serviceMultiPlatter.getPlans()) {
                int i12 = i11 + 1;
                if (i11 < 0) {
                    p042bi.o.z();
                    throw null;
                }
                PageViewContents.DisplayPage.ServiceMultiPlatter.Plan plan = (PageViewContents.DisplayPage.ServiceMultiPlatter.Plan) obj;
                boolean z10 = i11 == serviceMultiPlatter.getSelectedPlanIndex().p();
                boolean z11 = !serviceMultiPlatter.isLoading().getValue().booleanValue();
                interfaceC6988n.P(-1633490746);
                boolean zO = interfaceC6988n.O(lVar) | interfaceC6988n.e(i11);
                Object objA = interfaceC6988n.A();
                if (zO || objA == InterfaceC6988n.a.f86081a) {
                    objA = new p308oi.a() { // from class: com.apple.mediaservices.amsuikit.pageview.sheets.v
                        @Override // p308oi.a
                        public final Object invoke() {
                            return ServiceMultiPlatterViewKt.AnonymousClass6.invoke$lambda$4$lambda$3$lambda$2$lambda$1$lambda$0(lVar, i11);
                        }
                    };
                    interfaceC6988n.t(objA);
                }
                interfaceC6988n.J();
                ServiceMultiPlatterViewKt.PlatterView(plan, i11, z10, z11, (p308oi.a) objA, interfaceC6988n, 0);
                E1.M.c(C2062f1.f(aVar, 10), interfaceC6988n);
                i11 = i12;
            }
            interfaceC6988n.J();
            interfaceC6988n.u();
            interfaceC6988n.u();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void HeaderView(PageViewContents.DisplayPage.ServiceMultiPlatter serviceMultiPlatter, InterfaceC6988n interfaceC6988n, int i10) {
        int i11;
        C6994q c6994qI = interfaceC6988n.i(-641437065);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.C(serviceMultiPlatter) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i11 & 3) == 2 && c6994qI.j()) {
            c6994qI.I();
        } else {
            O0.e.a aVar = O0.c.a.f14351n;
            O0.i.a aVar2 = O0.i.a.f14365a;
            O0.i iVarE = C2062f1.e(aVar2, 1.0f);
            C2103z c2103zA = C2099x.a(C2057e.f18733c, aVar, c6994qI, 48);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            O0.i iVarC = O0.h.c(iVarE, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar3 = InterfaceC5563g.a.f66767b;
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
            E1.M.c(C2062f1.f(aVar2, 48), c6994qI);
            String title = serviceMultiPlatter.getTitle();
            AMSUIKitTheme aMSUIKitTheme = AMSUIKitTheme.INSTANCE;
            AutoSizeTextKt.m419AutoSizeTextXh_q3k0(title, aMSUIKitTheme.getTypography(c6994qI, 6).getTitle1Emph(), LONG_TITLE_FONT_SCALE, 2, C2062f1.e(aVar2, 1.0f), new K1.h(3), aMSUIKitTheme.getColorScheme(c6994qI, 6).getAppleColorScheme().m498getLabelPrimary0d7_KjU(), c6994qI, 28032, 0);
            String subtitle = serviceMultiPlatter.getSubtitle();
            c6994qI.P(92942499);
            if (subtitle != null) {
                E1.M.c(C2062f1.f(aVar2, 8), c6994qI);
                S5.b(subtitle, C2062f1.e(C5651c1.a(aVar2, "subtitle"), 1.0f), aMSUIKitTheme.getColorScheme(c6994qI, 6).getAppleColorScheme().m500getLabelSecondary0d7_KjU(), 0L, null, null, null, 0L, null, new K1.h(3), 0L, 0, false, 0, 0, null, aMSUIKitTheme.getTypography(c6994qI, 6).getSubhead(), c6994qI, 48, 0, 130040);
                c6994qI = c6994qI;
            }
            c6994qI.Y(false);
            E1.M.c(C2062f1.f(aVar2, 24), c6994qI);
            c6994qI.Y(true);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new D1(i10, 2, serviceMultiPlatter);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HeaderView$lambda$13(PageViewContents.DisplayPage.ServiceMultiPlatter serviceMultiPlatter, int i10, InterfaceC6988n interfaceC6988n, int i11) {
        HeaderView(serviceMultiPlatter, interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(i10 | 1));
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void PlatterView(final PageViewContents.DisplayPage.ServiceMultiPlatter.Plan plan, final int i10, final boolean z10, final boolean z11, final p308oi.a<Unit> aVar, InterfaceC6988n interfaceC6988n, final int i11) {
        int i12;
        boolean z12;
        C6994q c6994q;
        C6994q c6994qI = interfaceC6988n.i(-1121620000);
        if ((i11 & 6) == 0) {
            i12 = (c6994qI.C(plan) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= c6994qI.e(i10) ? 32 : 16;
        }
        if ((i11 & BR.showDescription) == 0) {
            i12 |= c6994qI.c(z10) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            z12 = z11;
            i12 |= c6994qI.c(z12) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        } else {
            z12 = z11;
        }
        if ((i11 & 24576) == 0) {
            i12 |= c6994qI.C(aVar) ? com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK : com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((i12 & 9363) == 9362 && c6994qI.j()) {
            c6994qI.I();
            c6994q = c6994qI;
        } else {
            AMSUIKitTheme aMSUIKitTheme = AMSUIKitTheme.INSTANCE;
            long jM458getTintColor0d7_KjU = aMSUIKitTheme.getColorScheme(c6994qI, 6).m458getTintColor0d7_KjU();
            AppleColorScheme appleColorScheme = aMSUIKitTheme.getColorScheme(c6994qI, 6).getAppleColorScheme();
            p003a0.g gVarA = p003a0.h.a(PLATTER_CORNER_RADIUS);
            O0.i iVarG = O0.g(Z.c.b(K.E.a(PLATTER_BORDER_WIDTH, z10 ? jM458getTintColor0d7_KjU : C2558y.f23310h, C1565w.b(Kf.f.f(C2062f1.e(C5651c1.a(O0.i.a.f14365a, "platter-" + i10), 1.0f), gVarA), appleColorScheme.m497getFillTertiary0d7_KjU(), a0.f23213a), gVarA), z10, z12, new C6557l(3), aVar, 8), 16, 14);
            C2103z c2103zA = C2099x.a(C2057e.g(4), O0.c.a.f14350m, c6994qI, 6);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            O0.i iVarC = O0.h.c(iVarG, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar2 = InterfaceC5563g.a.f66767b;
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
            S5.b(plan.getTitle(), null, z10 ? jM458getTintColor0d7_KjU : appleColorScheme.m498getLabelPrimary0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, aMSUIKitTheme.getTypography(c6994qI, 6).getHeadlineEmph(), c6994qI, 0, 0, 131066);
            c6994q = c6994qI;
            String subtitle = plan.getSubtitle();
            c6994q.P(2083227107);
            if (subtitle != null) {
                X footnote = aMSUIKitTheme.getTypography(c6994q, 6).getFootnote();
                if (!z10) {
                    jM458getTintColor0d7_KjU = appleColorScheme.m500getLabelSecondary0d7_KjU();
                }
                S5.b(subtitle, null, jM458getTintColor0d7_KjU, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, footnote, c6994q, 0, 0, 131066);
                c6994q = c6994q;
            }
            c6994q.Y(false);
            c6994q.Y(true);
        }
        S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: com.apple.mediaservices.amsuikit.pageview.sheets.t
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    p308oi.a aVar3 = aVar;
                    int i13 = i11;
                    return ServiceMultiPlatterViewKt.PlatterView$lambda$16(plan, i10, z10, z11, aVar3, i13, (InterfaceC6988n) obj, iIntValue);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PlatterView$lambda$16(PageViewContents.DisplayPage.ServiceMultiPlatter.Plan plan, int i10, boolean z10, boolean z11, p308oi.a aVar, int i11, InterfaceC6988n interfaceC6988n, int i12) {
        PlatterView(plan, i10, z10, z11, aVar, interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(i11 | 1));
        return Unit.f62964a;
    }

    public static final void ServiceMultiPlatterView(final PageViewContents.DisplayPage.ServiceMultiPlatter page, final PageViewState state, final PageViewFinanceHandler.Factory handlerFactory, final p308oi.a<Unit> onDismissRequest, final p308oi.l<? super PageViewResult, Unit> onComplete, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        C6994q c6994q;
        int i12 = 1;
        kotlin.jvm.internal.l.g(page, "page");
        kotlin.jvm.internal.l.g(state, "state");
        kotlin.jvm.internal.l.g(handlerFactory, "handlerFactory");
        kotlin.jvm.internal.l.g(onDismissRequest, "onDismissRequest");
        kotlin.jvm.internal.l.g(onComplete, "onComplete");
        C6994q c6994qI = interfaceC6988n.i(-954851612);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.C(page) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.C(state) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.C(handlerFactory) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c6994qI.C(onDismissRequest) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c6994qI.C(onComplete) ? com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK : com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
        }
        int i13 = i11;
        if ((i13 & 9363) == 9362 && c6994qI.j()) {
            c6994qI.I();
            c6994q = c6994qI;
        } else {
            InterfaceC7000t0<Boolean> didAppear = page.getDidAppear();
            AMSAnyMap pageMetricsOverlay = page.getPageMetricsOverlay();
            c6994qI.P(1849434622);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                objA = new Fj.q(5);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            c6994q = c6994qI;
            PageEventMetricsHandlerKt.PageEventMetricsHandler(state, didAppear, pageMetricsOverlay, (p308oi.l) objA, c6994q, ((i13 >> 3) & 14) | 3072, 0);
            Object objA2 = c6994q.A();
            if (objA2 == c0912a) {
                S s10 = V.f85954a;
                objA2 = B0.f(c6994q.p(), c6994q);
            }
            final Nj.G g10 = (Nj.G) objA2;
            c6994q.P(-1633490746);
            boolean zC = c6994q.C(page) | c6994q.C(state);
            Object objA3 = c6994q.A();
            if (zC || objA3 == c0912a) {
                objA3 = new p009a7.j(page, i12, state);
                c6994q.t(objA3);
            }
            p308oi.l lVar = (p308oi.l) objA3;
            c6994q.Y(false);
            c6994q.P(-1224400529);
            int i14 = (c6994q.C(page) ? 1 : 0) | (c6994q.C(state) ? 1 : 0) | (c6994q.C(g10) ? 1 : 0) | (c6994q.C(handlerFactory) ? 1 : 0) | ((57344 & i13) != 16384 ? 0 : 1);
            Object objA4 = c6994q.A();
            if (i14 != 0 || objA4 == c0912a) {
                p308oi.a aVar = new p308oi.a() { // from class: com.apple.mediaservices.amsuikit.pageview.sheets.r
                    @Override // p308oi.a
                    public final Object invoke() {
                        return ServiceMultiPlatterViewKt.ServiceMultiPlatterView$lambda$7$lambda$6(page, state, g10, handlerFactory, onComplete);
                    }
                };
                c6994q.t(aVar);
                objA4 = aVar;
            }
            c6994q.Y(false);
            ServiceMultiPlatterView(page, onDismissRequest, lVar, (p308oi.a) objA4, c6994q, (i13 & 14) | ((i13 >> 6) & 112));
        }
        S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: com.apple.mediaservices.amsuikit.pageview.sheets.s
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    return ServiceMultiPlatterViewKt.ServiceMultiPlatterView$lambda$8(page, state, handlerFactory, onDismissRequest, onComplete, i10, (InterfaceC6988n) obj, iIntValue);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ServiceMultiPlatterView$lambda$1$lambda$0(gk.z PageEventMetricsHandler) {
        kotlin.jvm.internal.l.g(PageEventMetricsHandler, "$this$PageEventMetricsHandler");
        E1.M.q(PageEventMetricsHandler, MetricsEventKeys.INSTANCE.getPageType(), "Upsell");
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ServiceMultiPlatterView$lambda$10(PageViewContents.DisplayPage.ServiceMultiPlatter serviceMultiPlatter, p308oi.a aVar, p308oi.l lVar, p308oi.a aVar2, int i10, InterfaceC6988n interfaceC6988n, int i11) {
        ServiceMultiPlatterView(serviceMultiPlatter, aVar, lVar, aVar2, interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(i10 | 1));
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ServiceMultiPlatterView$lambda$4$lambda$3(PageViewContents.DisplayPage.ServiceMultiPlatter serviceMultiPlatter, PageViewState pageViewState, int i10) {
        if (i10 != serviceMultiPlatter.getSelectedPlanIndex().p()) {
            serviceMultiPlatter.getSelectedPlanIndex().f(i10);
            pageViewState.handleClickMetricsEvent$AMSUIKit_release(serviceMultiPlatter.getPlans().get(i10).getClickMetricsOverlay(), new Fj.o(10));
        }
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ServiceMultiPlatterView$lambda$4$lambda$3$lambda$2(gk.z handleClickMetricsEvent) {
        kotlin.jvm.internal.l.g(handleClickMetricsEvent, "$this$handleClickMetricsEvent");
        MetricsEventKeys metricsEventKeys = MetricsEventKeys.INSTANCE;
        E1.M.q(handleClickMetricsEvent, metricsEventKeys.getActionType(), "select");
        E1.M.q(handleClickMetricsEvent, metricsEventKeys.getTargetType(), "offer");
        E1.M.q(handleClickMetricsEvent, metricsEventKeys.getPageType(), "Upsell");
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ServiceMultiPlatterView$lambda$7$lambda$6(PageViewContents.DisplayPage.ServiceMultiPlatter serviceMultiPlatter, PageViewState pageViewState, Nj.G g10, PageViewFinanceHandler.Factory factory, p308oi.l lVar) {
        if (serviceMultiPlatter.isLoading().getValue().booleanValue()) {
            return Unit.f62964a;
        }
        PageViewContents.DisplayPage.ServiceMultiPlatter.Plan selectedPlan = serviceMultiPlatter.getSelectedPlan();
        if (selectedPlan == null) {
            return Unit.f62964a;
        }
        pageViewState.handleClickMetricsEvent$AMSUIKit_release(selectedPlan.getClickMetricsOverlay(), new C1570y0(6));
        serviceMultiPlatter.isLoading().setValue(Boolean.TRUE);
        C1699g.c(g10, null, null, new ServiceMultiPlatterViewKt$ServiceMultiPlatterView$3$1$2(pageViewState, factory, selectedPlan, lVar, serviceMultiPlatter, null), 3);
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ServiceMultiPlatterView$lambda$7$lambda$6$lambda$5(gk.z handleClickMetricsEvent) {
        kotlin.jvm.internal.l.g(handleClickMetricsEvent, "$this$handleClickMetricsEvent");
        MetricsEventKeys metricsEventKeys = MetricsEventKeys.INSTANCE;
        E1.M.q(handleClickMetricsEvent, metricsEventKeys.getActionType(), OfferKt.BUY_OFFER);
        E1.M.q(handleClickMetricsEvent, metricsEventKeys.getTargetType(), com.apple.android.music.metrics.b.ACTION_CONTEXT_BUTTON);
        E1.M.q(handleClickMetricsEvent, metricsEventKeys.getPageType(), "Upsell");
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ServiceMultiPlatterView$lambda$8(PageViewContents.DisplayPage.ServiceMultiPlatter serviceMultiPlatter, PageViewState pageViewState, PageViewFinanceHandler.Factory factory, p308oi.a aVar, p308oi.l lVar, int i10, InterfaceC6988n interfaceC6988n, int i11) {
        ServiceMultiPlatterView(serviceMultiPlatter, pageViewState, factory, aVar, lVar, interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(i10 | 1));
        return Unit.f62964a;
    }

    private static final void ServiceMultiPlatterView(final PageViewContents.DisplayPage.ServiceMultiPlatter serviceMultiPlatter, final p308oi.a<Unit> aVar, final p308oi.l<? super Integer, Unit> lVar, final p308oi.a<Unit> aVar2, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        C6994q c6994qI = interfaceC6988n.i(-1257157791);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.C(serviceMultiPlatter) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.C(aVar) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.C(lVar) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c6994qI.C(aVar2) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        int i12 = i11;
        if ((i12 & 1171) == 1170 && c6994qI.j()) {
            c6994qI.I();
        } else {
            AMSUIKitTheme aMSUIKitTheme = AMSUIKitTheme.INSTANCE;
            final long jM504getSystemBackgroundSecondary0d7_KjU = aMSUIKitTheme.getColorScheme(c6994qI, 6).getAppleColorScheme().m504getSystemBackgroundSecondary0d7_KjU();
            p1 p1VarB = i1.b(c6994qI);
            O0.i.a aVar3 = O0.i.a.f14365a;
            P3.a(C2062f1.d(C5651c1.a(aVar3, TAG), 1.0f), null, H0.i.c(1561932390, true, new p308oi.p<InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.pageview.sheets.ServiceMultiPlatterViewKt.ServiceMultiPlatterView.5
                @Override // p308oi.p
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC6988n interfaceC6988n2, Integer num) {
                    invoke(interfaceC6988n2, num.intValue());
                    return Unit.f62964a;
                }

                public final void invoke(InterfaceC6988n interfaceC6988n2, int i13) {
                    PageViewContents.DisplayPage.ServiceMultiPlatter serviceMultiPlatter2;
                    p308oi.a<Unit> aVar4;
                    O0.i.a aVar5;
                    if ((i13 & 3) == 2 && interfaceC6988n2.j()) {
                        interfaceC6988n2.I();
                        return;
                    }
                    PageViewContents.DisplayPage.ServiceMultiPlatter.Plan selectedPlan = serviceMultiPlatter.getSelectedPlan();
                    if (selectedPlan == null) {
                        return;
                    }
                    O0.e.a aVar6 = O0.c.a.f14351n;
                    O0.i.a aVar7 = O0.i.a.f14365a;
                    O0.i iVarI = O0.i(C1565w.b(C2062f1.e(aVar7, 1.0f), C2558y.b(jM504getSystemBackgroundSecondary0d7_KjU, 0.9f), a0.f23213a), ServiceMultiPlatterViewKt.SHEET_MARGIN, 8, ServiceMultiPlatterViewKt.SHEET_MARGIN, 25);
                    PageViewContents.DisplayPage.ServiceMultiPlatter serviceMultiPlatter3 = serviceMultiPlatter;
                    p308oi.a<Unit> aVar8 = aVar2;
                    C2103z c2103zA = C2099x.a(C2057e.f18733c, aVar6, interfaceC6988n2, 48);
                    int iHashCode = Long.hashCode(interfaceC6988n2.m());
                    J0 j0Q = interfaceC6988n2.q();
                    O0.i iVarC = O0.h.c(iVarI, interfaceC6988n2);
                    InterfaceC5563g.f66765I.getClass();
                    o1.E.a aVar9 = InterfaceC5563g.a.f66767b;
                    if (interfaceC6988n2.k() == null) {
                        Nj.K.g();
                        throw null;
                    }
                    interfaceC6988n2.G();
                    if (interfaceC6988n2.g()) {
                        interfaceC6988n2.H(aVar9);
                    } else {
                        interfaceC6988n2.r();
                    }
                    H1.c(c2103zA, InterfaceC5563g.a.f66771f, interfaceC6988n2);
                    H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n2);
                    H1.a(interfaceC6988n2, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
                    H1.b(interfaceC6988n2, InterfaceC5563g.a.f66773h);
                    H1.c(iVarC, InterfaceC5563g.a.f66769d, interfaceC6988n2);
                    String disclaimer = selectedPlan.getDisclaimer();
                    interfaceC6988n2.P(-1965542773);
                    if (disclaimer == null) {
                        aVar5 = aVar7;
                        aVar4 = aVar8;
                        serviceMultiPlatter2 = serviceMultiPlatter3;
                    } else {
                        AMSUIKitTheme aMSUIKitTheme2 = AMSUIKitTheme.INSTANCE;
                        serviceMultiPlatter2 = serviceMultiPlatter3;
                        aVar4 = aVar8;
                        aVar5 = aVar7;
                        S5.b(disclaimer, O0.j(C5651c1.a(aVar7, "disclaimer"), 0.0f, 0.0f, 0.0f, 18, 7), aMSUIKitTheme2.getColorScheme(interfaceC6988n2, 6).getAppleColorScheme().m500getLabelSecondary0d7_KjU(), 0L, null, null, null, 0L, null, new K1.h(3), 0L, 0, false, 0, 0, null, aMSUIKitTheme2.getTypography(interfaceC6988n2, 6).getCaption1(), interfaceC6988n2, 48, 0, 130040);
                    }
                    interfaceC6988n2.J();
                    LargeButtonKt.LargeButton(selectedPlan.getCallToActionLabel(), C2062f1.e(C5651c1.a(aVar5, "action-button"), 1.0f), null, false, null, ButtonLoadingState.Companion.fromBool$default(ButtonLoadingState.INSTANCE, serviceMultiPlatter2.isLoading().getValue().booleanValue(), null, 2, null), aVar4, interfaceC6988n2, 48, 28);
                    interfaceC6988n2.u();
                }
            }, c6994qI), null, null, 0, 0L, 0L, null, H0.i.c(-1043178576, true, new AnonymousClass6(jM504getSystemBackgroundSecondary0d7_KjU, p1VarB, serviceMultiPlatter, lVar), c6994qI), c6994qI, 805306758, 506);
            c6994qI = c6994qI;
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14339a, false);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            O0.i iVarC = O0.h.c(aVar3, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar4 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar4);
            } else {
                c6994qI.r();
            }
            H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            ModalTopBarKt.m426ModalTopBar3JVO9M(aMSUIKitTheme.getColorScheme(c6994qI, 6).m459getWhite0d7_KjU(), aVar, c6994qI, i12 & 112, 0);
            c6994qI.Y(true);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: com.apple.mediaservices.amsuikit.pageview.sheets.u
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    p308oi.a aVar5 = aVar2;
                    int i13 = i10;
                    return ServiceMultiPlatterViewKt.ServiceMultiPlatterView$lambda$10(serviceMultiPlatter, aVar, lVar, aVar5, i13, (InterfaceC6988n) obj, iIntValue);
                }
            };
        }
    }
}
