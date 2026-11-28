package com.apple.mediaservices.amsuikit.pageview.sheets;

import bi.C10076o;
import com.apple.android.music.figarometrics.events.Event;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.mediaapi.models.internals.OfferKt;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.playback.C13449BR;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import com.apple.mediaservices.amskit.metrics.MetricsEventKeys;
import com.apple.mediaservices.amsuikit.p588ui.components.AutoSizeTextKt;
import com.apple.mediaservices.amsuikit.p588ui.components.ButtonLoadingState;
import com.apple.mediaservices.amsuikit.p588ui.components.LargeButtonKt;
import com.apple.mediaservices.amsuikit.p588ui.components.ModalTopBarKt;
import com.apple.mediaservices.amsuikit.p588ui.theme.AMSUIKitTheme;
import com.apple.mediaservices.amsuikit.p588ui.theme.AppleColorScheme;
import com.apple.mediaservices.amsuikit.pageview.PageEventMetricsHandlerKt;
import com.apple.mediaservices.amsuikit.pageview.PageViewContents;
import com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler;
import com.apple.mediaservices.amsuikit.pageview.PageViewResult;
import com.apple.mediaservices.amsuikit.pageview.PageViewState;
import com.google.android.exoplayer2.C16311C;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p039Bh.C0404b;
import p089E1.C0953M;
import p118F9.C1365k;
import p128Fj.C1466o;
import p128Fj.C1468q;
import p151H0.C1853i;
import p170I.C2044B0;
import p212K.C2949E;
import p212K.C3018i1;
import p212K.C3039p1;
import p212K.C3058w;
import p212K.C3065y0;
import p214K1.C3076h;
import p228Kf.C3300f;
import p292Nj.C4060K;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p294O0.C4276e;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p377S.C5550O0;
import p377S.C5584e;
import p377S.C5589f1;
import p377S.C5605l;
import p377S.C5641x;
import p377S.C5647z;
import p377S.InterfaceC5555R0;
import p389Sb.C5845D1;
import p438V0.C6981a0;
import p438V0.C7017y;
import p517Z.C8029c;
import p539a0.C8364g;
import p539a0.C8365h;
import p546a7.C8437j;
import p660gk.C18831z;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p808p1.C21436c1;
import p920w0.C23973P3;
import p920w0.C23995S5;
import p921w1.C24271l;
import p984z0.C25528H1;
import p984z0.C25549S;
import p984z0.C25550S0;
import p984z0.C25555V;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;
import p985z1.C25665X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\u001aI\u0010\f\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00070\tH\u0001¢\u0006\u0004\b\f\u0010\r\u001aG\u0010\f\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00070\t2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0003¢\u0006\u0004\b\f\u0010\u0011\u001a\u0017\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u0012\u0010\u0013\u001a=\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00172\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0003¢\u0006\u0004\b\u001b\u0010\u001c\"\u0014\u0010\u001e\u001a\u00020\u001d8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f\"\u0014\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"\"\u0014\u0010#\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\"\"\u0014\u0010$\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010\"\"\u0014\u0010&\u001a\u00020%8\u0002X\u0082T¢\u0006\u0006\n\u0004\b&\u0010\"¨\u0006'"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceMultiPlatter;", Event.PAGE, "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;", "state", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;", "handlerFactory", "Lkotlin/Function0;", "", "onDismissRequest", "Lkotlin/Function1;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;", "onComplete", ServiceMultiPlatterViewKt.TAG, "(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceMultiPlatter;Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;Loi/a;Loi/l;Lz0/n;I)V", "", "onSelectPlan", "onContinue", "(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceMultiPlatter;Loi/a;Loi/l;Loi/a;Lz0/n;I)V", "HeaderView", "(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceMultiPlatter;Lz0/n;I)V", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceMultiPlatter$Plan;", "plan", "index", "", "isSelected", "enabled", "onClick", "PlatterView", "(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceMultiPlatter$Plan;IZZLoi/a;Lz0/n;I)V", "", "TAG", "Ljava/lang/String;", "LO1/f;", "SHEET_MARGIN", "F", "PLATTER_CORNER_RADIUS", "PLATTER_BORDER_WIDTH", "", "LONG_TITLE_FONT_SCALE", "AMSUIKit_release"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ServiceMultiPlatterViewKt {
    private static final float LONG_TITLE_FONT_SCALE = 0.77f;
    private static final String TAG = "ServiceMultiPlatterView";
    private static final float SHEET_MARGIN = 24;
    private static final float PLATTER_CORNER_RADIUS = 12;
    private static final float PLATTER_BORDER_WIDTH = 2;

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.sheets.ServiceMultiPlatterViewKt$ServiceMultiPlatterView$6 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class C160726 implements InterfaceC21238q<InterfaceC5555R0, InterfaceC25604n, Integer, Unit> {
        final /* synthetic */ long $background;
        final /* synthetic */ InterfaceC21233l<Integer, Unit> $onSelectPlan;
        final /* synthetic */ PageViewContents.DisplayPage.ServiceMultiPlatter $page;
        final /* synthetic */ C3039p1 $verticalScroll;

        /* JADX WARN: Multi-variable type inference failed */
        public C160726(long j10, C3039p1 c3039p1, PageViewContents.DisplayPage.ServiceMultiPlatter serviceMultiPlatter, InterfaceC21233l<? super Integer, Unit> interfaceC21233l) {
            this.$background = j10;
            this.$verticalScroll = c3039p1;
            this.$page = serviceMultiPlatter;
            this.$onSelectPlan = interfaceC21233l;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$4$lambda$3$lambda$2$lambda$1$lambda$0(InterfaceC21233l interfaceC21233l, int i10) {
            interfaceC21233l.invoke(Integer.valueOf(i10));
            return Unit.f64582a;
        }

        @Override // p803oi.InterfaceC21238q
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC5555R0 interfaceC5555R0, InterfaceC25604n interfaceC25604n, Integer num) {
            invoke(interfaceC5555R0, interfaceC25604n, num.intValue());
            return Unit.f64582a;
        }

        public final void invoke(InterfaceC5555R0 padding, InterfaceC25604n interfaceC25604n, int i10) {
            C19981l.m26525g(padding, "padding");
            if ((((i10 & 6) == 0 ? i10 | (interfaceC25604n.mo31809O(padding) ? 4 : 2) : i10) & 19) == 18 && interfaceC25604n.mo31820j()) {
                interfaceC25604n.mo31803I();
                return;
            }
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM8150h = C5550O0.m8150h(C5550O0.m8147e(C3018i1.m4850c(C3058w.m4886b(C5589f1.m8193d(aVar, 1.0f), this.$background, C6981a0.f23513a), this.$verticalScroll, true, true), padding), ServiceMultiPlatterViewKt.SHEET_MARGIN, 0.0f, 2);
            PageViewContents.DisplayPage.ServiceMultiPlatter serviceMultiPlatter = this.$page;
            final InterfaceC21233l<Integer, Unit> interfaceC21233l = this.$onSelectPlan;
            C5584e.l lVar = C5584e.f18974c;
            C4276e.a aVar2 = InterfaceC4274c.a.f14532m;
            C5647z c5647zM8244a = C5641x.m8244a(lVar, aVar2, interfaceC25604n, 0);
            int iHashCode = Long.hashCode(interfaceC25604n.mo31823m());
            InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n.mo31827q();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8150h, interfaceC25604n);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar3 = InterfaceC21000g.a.f68441b;
            if (interfaceC25604n.mo31821k() == null) {
                C4060K.m6155g();
                throw null;
            }
            interfaceC25604n.mo31801G();
            if (interfaceC25604n.mo31817g()) {
                interfaceC25604n.mo31802H(aVar3);
            } else {
                interfaceC25604n.mo31828r();
            }
            InterfaceC21000g.a.c cVar = InterfaceC21000g.a.f68445f;
            C25528H1.m31692c(c5647zM8244a, cVar, interfaceC25604n);
            InterfaceC21000g.a.e eVar = InterfaceC21000g.a.f68444e;
            C25528H1.m31692c(interfaceC25533J0Mo31827q, eVar, interfaceC25604n);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC21000g.a.b bVar = InterfaceC21000g.a.f68446g;
            C25528H1.m31690a(interfaceC25604n, numValueOf, bVar);
            InterfaceC21000g.a.C26255a c26255a = InterfaceC21000g.a.f68447h;
            C25528H1.m31691b(interfaceC25604n, c26255a);
            InterfaceC21000g.a.d dVar = InterfaceC21000g.a.f68443d;
            C25528H1.m31692c(interfaceC4280iM6435c, dVar, interfaceC25604n);
            ServiceMultiPlatterViewKt.HeaderView(serviceMultiPlatter, interfaceC25604n, 0);
            InterfaceC4280i interfaceC4280iM726g = C0404b.m726g(aVar);
            C5647z c5647zM8244a2 = C5641x.m8244a(lVar, aVar2, interfaceC25604n, 0);
            int iHashCode2 = Long.hashCode(interfaceC25604n.mo31823m());
            InterfaceC25533J0 interfaceC25533J0Mo31827q2 = interfaceC25604n.mo31827q();
            InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(interfaceC4280iM726g, interfaceC25604n);
            if (interfaceC25604n.mo31821k() == null) {
                C4060K.m6155g();
                throw null;
            }
            interfaceC25604n.mo31801G();
            if (interfaceC25604n.mo31817g()) {
                interfaceC25604n.mo31802H(aVar3);
            } else {
                interfaceC25604n.mo31828r();
            }
            C25528H1.m31692c(c5647zM8244a2, cVar, interfaceC25604n);
            C25528H1.m31692c(interfaceC25533J0Mo31827q2, eVar, interfaceC25604n);
            C1365k.m2301e(iHashCode2, interfaceC25604n, bVar, interfaceC25604n, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c2, dVar, interfaceC25604n);
            interfaceC25604n.mo31810P(-2093576306);
            final int i11 = 0;
            for (Object obj : serviceMultiPlatter.getPlans()) {
                int i12 = i11 + 1;
                if (i11 < 0) {
                    C10076o.m14396z();
                    throw null;
                }
                PageViewContents.DisplayPage.ServiceMultiPlatter.Plan plan = (PageViewContents.DisplayPage.ServiceMultiPlatter.Plan) obj;
                boolean z10 = i11 == serviceMultiPlatter.getSelectedPlanIndex().mo31950p();
                boolean z11 = !serviceMultiPlatter.isLoading().getValue().booleanValue();
                interfaceC25604n.mo31810P(-1633490746);
                boolean zMo31809O = interfaceC25604n.mo31809O(interfaceC21233l) | interfaceC25604n.mo31815e(i11);
                Object objMo31795A = interfaceC25604n.mo31795A();
                if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                    objMo31795A = new InterfaceC21222a() { // from class: com.apple.mediaservices.amsuikit.pageview.sheets.v
                        @Override // p803oi.InterfaceC21222a
                        public final Object invoke() {
                            return ServiceMultiPlatterViewKt.C160726.invoke$lambda$4$lambda$3$lambda$2$lambda$1$lambda$0(interfaceC21233l, i11);
                        }
                    };
                    interfaceC25604n.mo31830t(objMo31795A);
                }
                interfaceC25604n.mo31804J();
                ServiceMultiPlatterViewKt.PlatterView(plan, i11, z10, z11, (InterfaceC21222a) objMo31795A, interfaceC25604n, 0);
                C0953M.m1662c(C5589f1.m8195f(aVar, 10), interfaceC25604n);
                i11 = i12;
            }
            interfaceC25604n.mo31804J();
            interfaceC25604n.mo31831u();
            interfaceC25604n.mo31831u();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void HeaderView(PageViewContents.DisplayPage.ServiceMultiPlatter serviceMultiPlatter, InterfaceC25604n interfaceC25604n, int i10) {
        int i11;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-641437065);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31797C(serviceMultiPlatter) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i11 & 3) == 2 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            C4276e.a aVar = InterfaceC4274c.a.f14533n;
            InterfaceC4280i.a aVar2 = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM8194e = C5589f1.m8194e(aVar2, 1.0f);
            C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, aVar, c25613qMo31819i, 48);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8194e, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar3 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar3);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5647zM8244a, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            C0953M.m1662c(C5589f1.m8195f(aVar2, 48), c25613qMo31819i);
            String title = serviceMultiPlatter.getTitle();
            AMSUIKitTheme aMSUIKitTheme = AMSUIKitTheme.INSTANCE;
            AutoSizeTextKt.m32724AutoSizeTextXh_q3k0(title, aMSUIKitTheme.getTypography(c25613qMo31819i, 6).getTitle1Emph(), LONG_TITLE_FONT_SCALE, 2, C5589f1.m8194e(aVar2, 1.0f), new C3076h(3), aMSUIKitTheme.getColorScheme(c25613qMo31819i, 6).getAppleColorScheme().m32803getLabelPrimary0d7_KjU(), c25613qMo31819i, 28032, 0);
            String subtitle = serviceMultiPlatter.getSubtitle();
            c25613qMo31819i.mo31810P(92942499);
            if (subtitle != null) {
                C0953M.m1662c(C5589f1.m8195f(aVar2, 8), c25613qMo31819i);
                C23995S5.m30325b(subtitle, C5589f1.m8194e(C21436c1.m28181a(aVar2, "subtitle"), 1.0f), aMSUIKitTheme.getColorScheme(c25613qMo31819i, 6).getAppleColorScheme().m32805getLabelSecondary0d7_KjU(), 0L, null, null, null, 0L, null, new C3076h(3), 0L, 0, false, 0, 0, null, aMSUIKitTheme.getTypography(c25613qMo31819i, 6).getSubhead(), c25613qMo31819i, 48, 0, 130040);
                c25613qMo31819i = c25613qMo31819i;
            }
            c25613qMo31819i.m31917Y(false);
            C0953M.m1662c(C5589f1.m8195f(aVar2, 24), c25613qMo31819i);
            c25613qMo31819i.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C5845D1(i10, 2, serviceMultiPlatter);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HeaderView$lambda$13(PageViewContents.DisplayPage.ServiceMultiPlatter serviceMultiPlatter, int i10, InterfaceC25604n interfaceC25604n, int i11) {
        HeaderView(serviceMultiPlatter, interfaceC25604n, C13017o.m16738m(i10 | 1));
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void PlatterView(final PageViewContents.DisplayPage.ServiceMultiPlatter.Plan plan, final int i10, final boolean z10, final boolean z11, final InterfaceC21222a<Unit> interfaceC21222a, InterfaceC25604n interfaceC25604n, final int i11) {
        int i12;
        boolean z12;
        C25613q c25613q;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1121620000);
        if ((i11 & 6) == 0) {
            i12 = (c25613qMo31819i.mo31797C(plan) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= c25613qMo31819i.mo31815e(i10) ? 32 : 16;
        }
        if ((i11 & C13449BR.showDescription) == 0) {
            i12 |= c25613qMo31819i.mo31813c(z10) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            z12 = z11;
            i12 |= c25613qMo31819i.mo31813c(z12) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        } else {
            z12 = z11;
        }
        if ((i11 & 24576) == 0) {
            i12 |= c25613qMo31819i.mo31797C(interfaceC21222a) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((i12 & 9363) == 9362 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c25613q = c25613qMo31819i;
        } else {
            AMSUIKitTheme aMSUIKitTheme = AMSUIKitTheme.INSTANCE;
            long jM32763getTintColor0d7_KjU = aMSUIKitTheme.getColorScheme(c25613qMo31819i, 6).m32763getTintColor0d7_KjU();
            AppleColorScheme appleColorScheme = aMSUIKitTheme.getColorScheme(c25613qMo31819i, 6).getAppleColorScheme();
            C8364g c8364gM10884a = C8365h.m10884a(PLATTER_CORNER_RADIUS);
            InterfaceC4280i interfaceC4280iM8149g = C5550O0.m8149g(C8029c.m10559b(C2949E.m4782a(PLATTER_BORDER_WIDTH, z10 ? jM32763getTintColor0d7_KjU : C7017y.f23611h, C3058w.m4886b(C3300f.m5179f(C5589f1.m8194e(C21436c1.m28181a(InterfaceC4280i.a.f14547a, "platter-" + i10), 1.0f), c8364gM10884a), appleColorScheme.m32802getFillTertiary0d7_KjU(), C6981a0.f23513a), c8364gM10884a), z10, z12, new C24271l(3), interfaceC21222a, 8), 16, 14);
            C5647z c5647zM8244a = C5641x.m8244a(C5584e.m8186g(4), InterfaceC4274c.a.f14532m, c25613qMo31819i, 6);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8149g, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5647zM8244a, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            C23995S5.m30325b(plan.getTitle(), null, z10 ? jM32763getTintColor0d7_KjU : appleColorScheme.m32803getLabelPrimary0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, aMSUIKitTheme.getTypography(c25613qMo31819i, 6).getHeadlineEmph(), c25613qMo31819i, 0, 0, 131066);
            c25613q = c25613qMo31819i;
            String subtitle = plan.getSubtitle();
            c25613q.mo31810P(2083227107);
            if (subtitle != null) {
                C25665X footnote = aMSUIKitTheme.getTypography(c25613q, 6).getFootnote();
                if (!z10) {
                    jM32763getTintColor0d7_KjU = appleColorScheme.m32805getLabelSecondary0d7_KjU();
                }
                C23995S5.m30325b(subtitle, null, jM32763getTintColor0d7_KjU, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, footnote, c25613q, 0, 0, 131066);
                c25613q = c25613q;
            }
            c25613q.m31917Y(false);
            c25613q.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.pageview.sheets.t
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    InterfaceC21222a interfaceC21222a2 = interfaceC21222a;
                    int i13 = i11;
                    return ServiceMultiPlatterViewKt.PlatterView$lambda$16(plan, i10, z10, z11, interfaceC21222a2, i13, (InterfaceC25604n) obj, iIntValue);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PlatterView$lambda$16(PageViewContents.DisplayPage.ServiceMultiPlatter.Plan plan, int i10, boolean z10, boolean z11, InterfaceC21222a interfaceC21222a, int i11, InterfaceC25604n interfaceC25604n, int i12) {
        PlatterView(plan, i10, z10, z11, interfaceC21222a, interfaceC25604n, C13017o.m16738m(i11 | 1));
        return Unit.f64582a;
    }

    public static final void ServiceMultiPlatterView(final PageViewContents.DisplayPage.ServiceMultiPlatter page, final PageViewState state, final PageViewFinanceHandler.Factory handlerFactory, final InterfaceC21222a<Unit> onDismissRequest, final InterfaceC21233l<? super PageViewResult, Unit> onComplete, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        C25613q c25613q;
        int i12 = 1;
        C19981l.m26525g(page, "page");
        C19981l.m26525g(state, "state");
        C19981l.m26525g(handlerFactory, "handlerFactory");
        C19981l.m26525g(onDismissRequest, "onDismissRequest");
        C19981l.m26525g(onComplete, "onComplete");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-954851612);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31797C(page) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31797C(state) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31797C(handlerFactory) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c25613qMo31819i.mo31797C(onDismissRequest) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c25613qMo31819i.mo31797C(onComplete) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        int i13 = i11;
        if ((i13 & 9363) == 9362 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c25613q = c25613qMo31819i;
        } else {
            InterfaceC25623t0<Boolean> didAppear = page.getDidAppear();
            AMSAnyMap pageMetricsOverlay = page.getPageMetricsOverlay();
            c25613qMo31819i.mo31810P(1849434622);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                objMo31795A = new C1468q(5);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            c25613q = c25613qMo31819i;
            PageEventMetricsHandlerKt.PageEventMetricsHandler(state, didAppear, pageMetricsOverlay, (InterfaceC21233l) objMo31795A, c25613q, ((i13 >> 3) & 14) | 3072, 0);
            Object objMo31795A2 = c25613q.mo31795A();
            if (objMo31795A2 == c26305a) {
                C25549S c25549s = C25555V.f87862a;
                objMo31795A2 = C2044B0.m3392f(c25613q.mo31826p(), c25613q);
            }
            final InterfaceC4052G interfaceC4052G = (InterfaceC4052G) objMo31795A2;
            c25613q.mo31810P(-1633490746);
            boolean zMo31797C = c25613q.mo31797C(page) | c25613q.mo31797C(state);
            Object objMo31795A3 = c25613q.mo31795A();
            if (zMo31797C || objMo31795A3 == c26305a) {
                objMo31795A3 = new C8437j(page, i12, state);
                c25613q.mo31830t(objMo31795A3);
            }
            InterfaceC21233l interfaceC21233l = (InterfaceC21233l) objMo31795A3;
            c25613q.m31917Y(false);
            c25613q.mo31810P(-1224400529);
            int i14 = (c25613q.mo31797C(page) ? 1 : 0) | (c25613q.mo31797C(state) ? 1 : 0) | (c25613q.mo31797C(interfaceC4052G) ? 1 : 0) | (c25613q.mo31797C(handlerFactory) ? 1 : 0) | ((57344 & i13) != 16384 ? 0 : 1);
            Object objMo31795A4 = c25613q.mo31795A();
            if (i14 != 0 || objMo31795A4 == c26305a) {
                InterfaceC21222a interfaceC21222a = new InterfaceC21222a() { // from class: com.apple.mediaservices.amsuikit.pageview.sheets.r
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        return ServiceMultiPlatterViewKt.ServiceMultiPlatterView$lambda$7$lambda$6(page, state, interfaceC4052G, handlerFactory, onComplete);
                    }
                };
                c25613q.mo31830t(interfaceC21222a);
                objMo31795A4 = interfaceC21222a;
            }
            c25613q.m31917Y(false);
            ServiceMultiPlatterView(page, onDismissRequest, interfaceC21233l, (InterfaceC21222a) objMo31795A4, c25613q, (i13 & 14) | ((i13 >> 6) & 112));
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.pageview.sheets.s
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    return ServiceMultiPlatterViewKt.ServiceMultiPlatterView$lambda$8(page, state, handlerFactory, onDismissRequest, onComplete, i10, (InterfaceC25604n) obj, iIntValue);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ServiceMultiPlatterView$lambda$1$lambda$0(C18831z PageEventMetricsHandler) {
        C19981l.m26525g(PageEventMetricsHandler, "$this$PageEventMetricsHandler");
        C0953M.m1676q(PageEventMetricsHandler, MetricsEventKeys.INSTANCE.getPageType(), "Upsell");
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ServiceMultiPlatterView$lambda$10(PageViewContents.DisplayPage.ServiceMultiPlatter serviceMultiPlatter, InterfaceC21222a interfaceC21222a, InterfaceC21233l interfaceC21233l, InterfaceC21222a interfaceC21222a2, int i10, InterfaceC25604n interfaceC25604n, int i11) {
        ServiceMultiPlatterView(serviceMultiPlatter, interfaceC21222a, interfaceC21233l, interfaceC21222a2, interfaceC25604n, C13017o.m16738m(i10 | 1));
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ServiceMultiPlatterView$lambda$4$lambda$3(PageViewContents.DisplayPage.ServiceMultiPlatter serviceMultiPlatter, PageViewState pageViewState, int i10) {
        if (i10 != serviceMultiPlatter.getSelectedPlanIndex().mo31950p()) {
            serviceMultiPlatter.getSelectedPlanIndex().mo31949f(i10);
            pageViewState.handleClickMetricsEvent$AMSUIKit_release(serviceMultiPlatter.getPlans().get(i10).getClickMetricsOverlay(), new C1466o(10));
        }
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ServiceMultiPlatterView$lambda$4$lambda$3$lambda$2(C18831z handleClickMetricsEvent) {
        C19981l.m26525g(handleClickMetricsEvent, "$this$handleClickMetricsEvent");
        MetricsEventKeys metricsEventKeys = MetricsEventKeys.INSTANCE;
        C0953M.m1676q(handleClickMetricsEvent, metricsEventKeys.getActionType(), "select");
        C0953M.m1676q(handleClickMetricsEvent, metricsEventKeys.getTargetType(), "offer");
        C0953M.m1676q(handleClickMetricsEvent, metricsEventKeys.getPageType(), "Upsell");
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ServiceMultiPlatterView$lambda$7$lambda$6(PageViewContents.DisplayPage.ServiceMultiPlatter serviceMultiPlatter, PageViewState pageViewState, InterfaceC4052G interfaceC4052G, PageViewFinanceHandler.Factory factory, InterfaceC21233l interfaceC21233l) {
        if (serviceMultiPlatter.isLoading().getValue().booleanValue()) {
            return Unit.f64582a;
        }
        PageViewContents.DisplayPage.ServiceMultiPlatter.Plan selectedPlan = serviceMultiPlatter.getSelectedPlan();
        if (selectedPlan == null) {
            return Unit.f64582a;
        }
        pageViewState.handleClickMetricsEvent$AMSUIKit_release(selectedPlan.getClickMetricsOverlay(), new C3065y0(6));
        serviceMultiPlatter.isLoading().setValue(Boolean.TRUE);
        C4101g.m6221c(interfaceC4052G, null, null, new ServiceMultiPlatterViewKt$ServiceMultiPlatterView$3$1$2(pageViewState, factory, selectedPlan, interfaceC21233l, serviceMultiPlatter, null), 3);
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ServiceMultiPlatterView$lambda$7$lambda$6$lambda$5(C18831z handleClickMetricsEvent) {
        C19981l.m26525g(handleClickMetricsEvent, "$this$handleClickMetricsEvent");
        MetricsEventKeys metricsEventKeys = MetricsEventKeys.INSTANCE;
        C0953M.m1676q(handleClickMetricsEvent, metricsEventKeys.getActionType(), OfferKt.BUY_OFFER);
        C0953M.m1676q(handleClickMetricsEvent, metricsEventKeys.getTargetType(), EnumC13331b.ACTION_CONTEXT_BUTTON);
        C0953M.m1676q(handleClickMetricsEvent, metricsEventKeys.getPageType(), "Upsell");
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ServiceMultiPlatterView$lambda$8(PageViewContents.DisplayPage.ServiceMultiPlatter serviceMultiPlatter, PageViewState pageViewState, PageViewFinanceHandler.Factory factory, InterfaceC21222a interfaceC21222a, InterfaceC21233l interfaceC21233l, int i10, InterfaceC25604n interfaceC25604n, int i11) {
        ServiceMultiPlatterView(serviceMultiPlatter, pageViewState, factory, interfaceC21222a, interfaceC21233l, interfaceC25604n, C13017o.m16738m(i10 | 1));
        return Unit.f64582a;
    }

    private static final void ServiceMultiPlatterView(final PageViewContents.DisplayPage.ServiceMultiPlatter serviceMultiPlatter, final InterfaceC21222a<Unit> interfaceC21222a, final InterfaceC21233l<? super Integer, Unit> interfaceC21233l, final InterfaceC21222a<Unit> interfaceC21222a2, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1257157791);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31797C(serviceMultiPlatter) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31797C(interfaceC21222a) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31797C(interfaceC21233l) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c25613qMo31819i.mo31797C(interfaceC21222a2) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        int i12 = i11;
        if ((i12 & 1171) == 1170 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            AMSUIKitTheme aMSUIKitTheme = AMSUIKitTheme.INSTANCE;
            final long jM32809getSystemBackgroundSecondary0d7_KjU = aMSUIKitTheme.getColorScheme(c25613qMo31819i, 6).getAppleColorScheme().m32809getSystemBackgroundSecondary0d7_KjU();
            C3039p1 c3039p1M4849b = C3018i1.m4849b(c25613qMo31819i);
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            C23973P3.m30318a(C5589f1.m8193d(C21436c1.m28181a(aVar, TAG), 1.0f), null, C1853i.m3073c(1561932390, true, new InterfaceC21237p<InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.pageview.sheets.ServiceMultiPlatterViewKt.ServiceMultiPlatterView.5
                @Override // p803oi.InterfaceC21237p
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC25604n interfaceC25604n2, Integer num) {
                    invoke(interfaceC25604n2, num.intValue());
                    return Unit.f64582a;
                }

                public final void invoke(InterfaceC25604n interfaceC25604n2, int i13) {
                    PageViewContents.DisplayPage.ServiceMultiPlatter serviceMultiPlatter2;
                    InterfaceC21222a<Unit> interfaceC21222a3;
                    InterfaceC4280i.a aVar2;
                    if ((i13 & 3) == 2 && interfaceC25604n2.mo31820j()) {
                        interfaceC25604n2.mo31803I();
                        return;
                    }
                    PageViewContents.DisplayPage.ServiceMultiPlatter.Plan selectedPlan = serviceMultiPlatter.getSelectedPlan();
                    if (selectedPlan == null) {
                        return;
                    }
                    C4276e.a aVar3 = InterfaceC4274c.a.f14533n;
                    InterfaceC4280i.a aVar4 = InterfaceC4280i.a.f14547a;
                    InterfaceC4280i interfaceC4280iM8151i = C5550O0.m8151i(C3058w.m4886b(C5589f1.m8194e(aVar4, 1.0f), C7017y.m9469b(jM32809getSystemBackgroundSecondary0d7_KjU, 0.9f), C6981a0.f23513a), ServiceMultiPlatterViewKt.SHEET_MARGIN, 8, ServiceMultiPlatterViewKt.SHEET_MARGIN, 25);
                    PageViewContents.DisplayPage.ServiceMultiPlatter serviceMultiPlatter3 = serviceMultiPlatter;
                    InterfaceC21222a<Unit> interfaceC21222a4 = interfaceC21222a2;
                    C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, aVar3, interfaceC25604n2, 48);
                    int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
                    InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
                    InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8151i, interfaceC25604n2);
                    InterfaceC21000g.f68439I.getClass();
                    C20956E.a aVar5 = InterfaceC21000g.a.f68441b;
                    if (interfaceC25604n2.mo31821k() == null) {
                        C4060K.m6155g();
                        throw null;
                    }
                    interfaceC25604n2.mo31801G();
                    if (interfaceC25604n2.mo31817g()) {
                        interfaceC25604n2.mo31802H(aVar5);
                    } else {
                        interfaceC25604n2.mo31828r();
                    }
                    C25528H1.m31692c(c5647zM8244a, InterfaceC21000g.a.f68445f, interfaceC25604n2);
                    C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n2);
                    C25528H1.m31690a(interfaceC25604n2, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
                    C25528H1.m31691b(interfaceC25604n2, InterfaceC21000g.a.f68447h);
                    C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n2);
                    String disclaimer = selectedPlan.getDisclaimer();
                    interfaceC25604n2.mo31810P(-1965542773);
                    if (disclaimer == null) {
                        aVar2 = aVar4;
                        interfaceC21222a3 = interfaceC21222a4;
                        serviceMultiPlatter2 = serviceMultiPlatter3;
                    } else {
                        AMSUIKitTheme aMSUIKitTheme2 = AMSUIKitTheme.INSTANCE;
                        serviceMultiPlatter2 = serviceMultiPlatter3;
                        interfaceC21222a3 = interfaceC21222a4;
                        aVar2 = aVar4;
                        C23995S5.m30325b(disclaimer, C5550O0.m8152j(C21436c1.m28181a(aVar4, "disclaimer"), 0.0f, 0.0f, 0.0f, 18, 7), aMSUIKitTheme2.getColorScheme(interfaceC25604n2, 6).getAppleColorScheme().m32805getLabelSecondary0d7_KjU(), 0L, null, null, null, 0L, null, new C3076h(3), 0L, 0, false, 0, 0, null, aMSUIKitTheme2.getTypography(interfaceC25604n2, 6).getCaption1(), interfaceC25604n2, 48, 0, 130040);
                    }
                    interfaceC25604n2.mo31804J();
                    LargeButtonKt.LargeButton(selectedPlan.getCallToActionLabel(), C5589f1.m8194e(C21436c1.m28181a(aVar2, "action-button"), 1.0f), null, false, null, ButtonLoadingState.Companion.fromBool$default(ButtonLoadingState.INSTANCE, serviceMultiPlatter2.isLoading().getValue().booleanValue(), null, 2, null), interfaceC21222a3, interfaceC25604n2, 48, 28);
                    interfaceC25604n2.mo31831u();
                }
            }, c25613qMo31819i), null, null, 0, 0L, 0L, null, C1853i.m3073c(-1043178576, true, new C160726(jM32809getSystemBackgroundSecondary0d7_KjU, c3039p1M4849b, serviceMultiPlatter, interfaceC21233l), c25613qMo31819i), c25613qMo31819i, 805306758, 506);
            c25613qMo31819i = c25613qMo31819i;
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(aVar, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(interfaceC20508a0M8225d, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            ModalTopBarKt.m32731ModalTopBar3JVO9M(aMSUIKitTheme.getColorScheme(c25613qMo31819i, 6).m32764getWhite0d7_KjU(), interfaceC21222a, c25613qMo31819i, i12 & 112, 0);
            c25613qMo31819i.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.pageview.sheets.u
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    InterfaceC21222a interfaceC21222a3 = interfaceC21222a2;
                    int i13 = i10;
                    return ServiceMultiPlatterViewKt.ServiceMultiPlatterView$lambda$10(serviceMultiPlatter, interfaceC21222a, interfaceC21233l, interfaceC21222a3, i13, (InterfaceC25604n) obj, iIntValue);
                }
            };
        }
    }
}
