package com.apple.mediaservices.amsuikit.pageview.sheets;

import ai.C8537n;
import android.content.Context;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.playback.C13449BR;
import com.apple.mediaservices.amskit.AMSKit;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import com.apple.mediaservices.amskit.marketing.MediaArtwork;
import com.apple.mediaservices.amskit.metrics.MetricsEventKeys;
import com.apple.mediaservices.amsuikit.p588ui.components.AutoSizeTextKt;
import com.apple.mediaservices.amsuikit.p588ui.components.ButtonLoadingState;
import com.apple.mediaservices.amsuikit.p588ui.components.ButtonStyle;
import com.apple.mediaservices.amsuikit.p588ui.components.LargeButtonKt;
import com.apple.mediaservices.amsuikit.p588ui.components.ModalTopBarKt;
import com.apple.mediaservices.amsuikit.p588ui.theme.AMSUIKitTheme;
import com.apple.mediaservices.amsuikit.p588ui.theme.AMSUIKitThemeKt;
import com.apple.mediaservices.amsuikit.pageview.PageEventMetricsHandlerKt;
import com.apple.mediaservices.amsuikit.pageview.PageViewContents;
import com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler;
import com.apple.mediaservices.amsuikit.pageview.PageViewResult;
import com.apple.mediaservices.amsuikit.pageview.PageViewState;
import com.apple.mediaservices.amsuikit.pageview.endpoints.BuyKt;
import com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkKt;
import com.google.android.exoplayer2.C16311C;
import com.google.firebase.messaging.Constants;
import fi.EnumC18475a;
import java.net.URL;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p048C4.C0558f;
import p067D1.C0767v;
import p089E1.C0953M;
import p106Ei.C1151k0;
import p118F9.C1365k;
import p151H0.C1852h;
import p151H0.C1853i;
import p170I.C2044B0;
import p170I.C2060J0;
import p195J3.C2448C;
import p212K.C2949E;
import p212K.C3018i1;
import p212K.C3039p1;
import p212K.C3058w;
import p214K1.C3076h;
import p292Nj.C4060K;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p294O0.C4276e;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4292f;
import p295O1.C4294h;
import p295O1.InterfaceC4289c;
import p377S.C5550O0;
import p377S.C5569Y0;
import p377S.C5574a1;
import p377S.C5584e;
import p377S.C5589f1;
import p377S.C5591g0;
import p377S.C5605l;
import p377S.C5632u;
import p377S.C5641x;
import p377S.C5647z;
import p377S.InterfaceC5555R0;
import p377S.InterfaceC5635v;
import p389Sb.C6185z;
import p438V0.C6981a0;
import p438V0.C7017y;
import p483X5.C7675n;
import p483X5.InterfaceC7668g;
import p503Y5.C7918a;
import p660gk.C18818m;
import p660gk.C18830y;
import p660gk.C18831z;
import p688i6.C19102g;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p808p1.C21436c1;
import p808p1.C21471o0;
import p808p1.InterfaceC21481r1;
import p902ui.C23530a;
import p902ui.InterfaceC23531b;
import p920w0.C23890D4;
import p920w0.C23941L;
import p920w0.C23973P3;
import p920w0.C23995S5;
import p984z0.C25528H1;
import p984z0.C25549S;
import p984z0.C25550S0;
import p984z0.C25555V;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0005\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u001ai\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00042\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\u000b2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\t0\u0004H\u0001¢\u0006\u0004\b\u000f\u0010\u0010\u001aD\u0010\u0012\u001a\u00020\t*\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00052\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\t0\u0004H\u0083@¢\u0006\u0004\b\u0012\u0010\u0013\u001a9\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\u000b2\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\t0\u0004H\u0003¢\u0006\u0004\b\u000f\u0010\u0016\u001a1\u0010 \u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00190\u001c0\u001b2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0001¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u001f\u0010#\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0003¢\u0006\u0004\b!\u0010\"\u001a\u000f\u0010$\u001a\u00020\tH\u0007¢\u0006\u0004\b$\u0010%\u001aA\u0010,\u001a\u00020\t2\u0006\u0010&\u001a\u00020\b2\u0006\u0010(\u001a\u00020'2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020'0)2\u0012\u0010+\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\t0\u0004H\u0003¢\u0006\u0004\b,\u0010-\"\u0014\u0010.\u001a\u00020'8\u0002X\u0082T¢\u0006\u0006\n\u0004\b.\u0010/\"\u0014\u00100\u001a\u00020'8\u0002X\u0082T¢\u0006\u0006\n\u0004\b0\u0010/\"\u0014\u00101\u001a\u00020'8\u0002X\u0082T¢\u0006\u0006\n\u0004\b1\u0010/\"\u0014\u00103\u001a\u0002028\u0002X\u0082T¢\u0006\u0006\n\u0004\b3\u00104\"\u0014\u00105\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b5\u00106¨\u0006=²\u0006\u000e\u00108\u001a\u0002078\n@\nX\u008a\u008e\u0002²\u0006\u000e\u00109\u001a\u0002078\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010:\u001a\u00020'8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010;\u001a\u0002078\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010<\u001a\u0002078\n@\nX\u008a\u008e\u0002"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct;", "serviceProduct", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;", "state", "Lkotlin/Function1;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Action$Transacting;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;", "makeHandlerFactory", "", "", "onNavigate", "Lkotlin/Function0;", "onDismissRequest", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;", "onComplete", ServiceProductViewKt.TAG, "(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct;Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Loi/l;Loi/l;Loi/a;Loi/l;Lz0/n;I)V", "action", "perform", "(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Action$Transacting;Loi/l;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Action;", "onAction", "(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct;Loi/a;Loi/l;Lz0/n;I)V", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Artwork;", "artwork", "LO1/h;", "artworkSize", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lkotlin/Pair;", "Ljava/net/URL;", "getArtworkToDisplay-NXuqAC8", "(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Artwork;JLz0/n;I)Lcom/apple/mediaservices/amskit/bindings/Expected;", "getArtworkToDisplay", "ArtworkView-UBP6k7g", "(JLcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Artwork;Lz0/n;I)V", "ArtworkView", "ImageSizeTester", "(Lz0/n;I)V", Constants.ScionAnalytics.PARAM_LABEL, "", "value", "Lui/b;", "valueRange", "onChange", "TestSlider", "(Ljava/lang/String;FLui/b;Loi/l;Lz0/n;I)V", "ARTWORK_HEIGHT_FRACTION", "F", "USE_PHONE_ARTWORK_ASPECT_RATIO_THRESHOLD", "MIN_TABLET_ARTWORK_ASPECT_RATIO", "", "ARTWORK_QUALITY_VALUE", "B", "TAG", "Ljava/lang/String;", "LO1/f;", "width", "height", "boxAspectRatio", "sliderWidth", "sliderHeight", "AMSUIKit_release"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ServiceProductViewKt {
    private static final float ARTWORK_HEIGHT_FRACTION = 0.44f;
    private static final byte ARTWORK_QUALITY_VALUE = 100;
    private static final float MIN_TABLET_ARTWORK_ASPECT_RATIO = 1.7777778f;
    private static final String TAG = "ServiceProductView";
    private static final float USE_PHONE_ARTWORK_ASPECT_RATIO_THRESHOLD = 1.3333334f;

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.sheets.ServiceProductViewKt$ImageSizeTester$2 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class C160732 implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {
        final /* synthetic */ PageViewContents.DisplayPage.ServiceProduct.Artwork $artwork;
        final /* synthetic */ InterfaceC25623t0<Float> $boxAspectRatio$delegate;
        final /* synthetic */ float $fullWidth;
        final /* synthetic */ InterfaceC25623t0<C4292f> $height$delegate;
        final /* synthetic */ float $scaledHeight;
        final /* synthetic */ InterfaceC25623t0<C4292f> $width$delegate;

        public C160732(InterfaceC25623t0<C4292f> interfaceC25623t0, InterfaceC25623t0<C4292f> interfaceC25623t1, PageViewContents.DisplayPage.ServiceProduct.Artwork artwork, InterfaceC25623t0<Float> interfaceC25623t2, float f10, float f11) {
            this.$width$delegate = interfaceC25623t0;
            this.$height$delegate = interfaceC25623t1;
            this.$artwork = artwork;
            this.$boxAspectRatio$delegate = interfaceC25623t2;
            this.$fullWidth = f10;
            this.$scaledHeight = f11;
        }

        private static final float invoke$lambda$14$lambda$1(InterfaceC25623t0<C4292f> interfaceC25623t0) {
            return interfaceC25623t0.getValue().f14580a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$14$lambda$13$lambda$11$lambda$10(InterfaceC25623t0 interfaceC25623t0, InterfaceC25623t0 interfaceC25623t1, InterfaceC25623t0 interfaceC25623t2, InterfaceC25623t0 interfaceC25623t3) {
            ServiceProductViewKt.ImageSizeTester$lambda$24(interfaceC25623t1, invoke$lambda$14$lambda$1(interfaceC25623t0));
            ServiceProductViewKt.ImageSizeTester$lambda$27(interfaceC25623t3, invoke$lambda$14$lambda$4(interfaceC25623t2));
            return Unit.f64582a;
        }

        private static final void invoke$lambda$14$lambda$2(InterfaceC25623t0<C4292f> interfaceC25623t0, float f10) {
            interfaceC25623t0.setValue(new C4292f(f10));
        }

        private static final float invoke$lambda$14$lambda$4(InterfaceC25623t0<C4292f> interfaceC25623t0) {
            return interfaceC25623t0.getValue().f14580a;
        }

        private static final void invoke$lambda$14$lambda$5(InterfaceC25623t0<C4292f> interfaceC25623t0, float f10) {
            interfaceC25623t0.setValue(new C4292f(f10));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$14$lambda$7$lambda$6(InterfaceC25623t0 interfaceC25623t0, float f10) {
            invoke$lambda$14$lambda$2(interfaceC25623t0, f10);
            return Unit.f64582a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$14$lambda$9$lambda$8(InterfaceC25623t0 interfaceC25623t0, float f10) {
            invoke$lambda$14$lambda$5(interfaceC25623t0, f10);
            return Unit.f64582a;
        }

        @Override // p803oi.InterfaceC21237p
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            invoke(interfaceC25604n, num.intValue());
            return Unit.f64582a;
        }

        public final void invoke(InterfaceC25604n interfaceC25604n, int i10) {
            final InterfaceC25623t0 interfaceC25623t0;
            final InterfaceC25623t0 interfaceC25623t1;
            if ((i10 & 3) == 2 && interfaceC25604n.mo31820j()) {
                interfaceC25604n.mo31803I();
                return;
            }
            final long jM1879b = C1151k0.m1879b(ServiceProductViewKt.ImageSizeTester$lambda$23(this.$width$delegate), ServiceProductViewKt.ImageSizeTester$lambda$26(this.$height$delegate));
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM4782a = C2949E.m4782a(1, C7017y.f23609f, C5589f1.m8204o(jM1879b, aVar), C6981a0.f23513a);
            final PageViewContents.DisplayPage.ServiceProduct.Artwork artwork = this.$artwork;
            final InterfaceC25623t0<Float> interfaceC25623t2 = this.$boxAspectRatio$delegate;
            C5632u.m8234a(interfaceC4280iM4782a, null, C1853i.m3073c(338175926, true, new InterfaceC21238q<InterfaceC5635v, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.pageview.sheets.ServiceProductViewKt.ImageSizeTester.2.1
                @Override // p803oi.InterfaceC21238q
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC5635v interfaceC5635v, InterfaceC25604n interfaceC25604n2, Integer num) {
                    invoke(interfaceC5635v, interfaceC25604n2, num.intValue());
                    return Unit.f64582a;
                }

                public final void invoke(InterfaceC5635v BoxWithConstraints, InterfaceC25604n interfaceC25604n2, int i11) {
                    C19981l.m26525g(BoxWithConstraints, "$this$BoxWithConstraints");
                    if ((i11 & 6) == 0) {
                        i11 |= interfaceC25604n2.mo31809O(BoxWithConstraints) ? 4 : 2;
                    }
                    if ((i11 & 19) == 18 && interfaceC25604n2.mo31820j()) {
                        interfaceC25604n2.mo31803I();
                    } else {
                        ServiceProductViewKt.m32687ArtworkViewUBP6k7g(jM1879b, artwork, interfaceC25604n2, 0);
                        ServiceProductViewKt.ImageSizeTester$lambda$30(interfaceC25623t2, BoxWithConstraints.mo8236d() / BoxWithConstraints.mo8237e());
                    }
                }
            }, interfaceC25604n), interfaceC25604n, 3072, 6);
            InterfaceC4280i interfaceC4280iM8193d = C5589f1.m8193d(aVar, 1.0f);
            C5584e.b bVar = C5584e.f18975d;
            float f10 = this.$fullWidth;
            float f11 = this.$scaledHeight;
            final InterfaceC25623t0<C4292f> interfaceC25623t3 = this.$width$delegate;
            final InterfaceC25623t0<C4292f> interfaceC25623t4 = this.$height$delegate;
            InterfaceC25623t0<Float> interfaceC25623t5 = this.$boxAspectRatio$delegate;
            C4276e.a aVar2 = InterfaceC4274c.a.f14532m;
            C5647z c5647zM8244a = C5641x.m8244a(bVar, aVar2, interfaceC25604n, 6);
            int iHashCode = Long.hashCode(interfaceC25604n.mo31823m());
            InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n.mo31827q();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8193d, interfaceC25604n);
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
            InterfaceC21000g.a.b bVar2 = InterfaceC21000g.a.f68446g;
            C25528H1.m31690a(interfaceC25604n, numValueOf, bVar2);
            InterfaceC21000g.a.C26255a c26255a = InterfaceC21000g.a.f68447h;
            C25528H1.m31691b(interfaceC25604n, c26255a);
            InterfaceC21000g.a.d dVar = InterfaceC21000g.a.f68443d;
            C25528H1.m31692c(interfaceC4280iM6435c, dVar, interfaceC25604n);
            interfaceC25604n.mo31810P(1849434622);
            Object objMo31795A = interfaceC25604n.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                objMo31795A = C0558f.m1093h(new C4292f(ServiceProductViewKt.ImageSizeTester$lambda$23(interfaceC25623t3)));
                interfaceC25604n.mo31830t(objMo31795A);
            }
            final InterfaceC25623t0 interfaceC25623t6 = (InterfaceC25623t0) objMo31795A;
            Object objM3c = C0001b.m3c(interfaceC25604n, 1849434622);
            if (objM3c == c26305a) {
                objM3c = C0558f.m1093h(new C4292f(ServiceProductViewKt.ImageSizeTester$lambda$26(interfaceC25623t4)));
                interfaceC25604n.mo31830t(objM3c);
            }
            InterfaceC25623t0 interfaceC25623t7 = (InterfaceC25623t0) objM3c;
            interfaceC25604n.mo31804J();
            float fInvoke$lambda$14$lambda$1 = invoke$lambda$14$lambda$1(interfaceC25623t6);
            C23530a c23530a = new C23530a(0.0f, f10);
            interfaceC25604n.mo31810P(5004770);
            Object objMo31795A2 = interfaceC25604n.mo31795A();
            if (objMo31795A2 == c26305a) {
                objMo31795A2 = new InterfaceC21233l() { // from class: com.apple.mediaservices.amsuikit.pageview.sheets.D
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj) {
                        return ServiceProductViewKt.C160732.invoke$lambda$14$lambda$7$lambda$6(interfaceC25623t6, ((Float) obj).floatValue());
                    }
                };
                interfaceC25604n.mo31830t(objMo31795A2);
            }
            interfaceC25604n.mo31804J();
            ServiceProductViewKt.TestSlider("width", fInvoke$lambda$14$lambda$1, c23530a, (InterfaceC21233l) objMo31795A2, interfaceC25604n, 3078);
            float fInvoke$lambda$14$lambda$4 = invoke$lambda$14$lambda$4(interfaceC25623t7);
            C23530a c23530a2 = new C23530a(0.0f, f11);
            interfaceC25604n.mo31810P(5004770);
            Object objMo31795A3 = interfaceC25604n.mo31795A();
            if (objMo31795A3 == c26305a) {
                interfaceC25623t0 = interfaceC25623t7;
                objMo31795A3 = new InterfaceC21233l() { // from class: com.apple.mediaservices.amsuikit.pageview.sheets.E
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj) {
                        return ServiceProductViewKt.C160732.invoke$lambda$14$lambda$9$lambda$8(interfaceC25623t0, ((Float) obj).floatValue());
                    }
                };
                interfaceC25604n.mo31830t(objMo31795A3);
            } else {
                interfaceC25623t0 = interfaceC25623t7;
            }
            interfaceC25604n.mo31804J();
            ServiceProductViewKt.TestSlider("height", fInvoke$lambda$14$lambda$4, c23530a2, (InterfaceC21233l) objMo31795A3, interfaceC25604n, 3078);
            C5574a1 c5574a1M8172a = C5569Y0.m8172a(C5584e.f18972a, InterfaceC4274c.a.f14529j, interfaceC25604n, 0);
            int iHashCode2 = Long.hashCode(interfaceC25604n.mo31823m());
            InterfaceC25533J0 interfaceC25533J0Mo31827q2 = interfaceC25604n.mo31827q();
            InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(aVar, interfaceC25604n);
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
            C25528H1.m31692c(c5574a1M8172a, cVar, interfaceC25604n);
            C25528H1.m31692c(interfaceC25533J0Mo31827q2, eVar, interfaceC25604n);
            C1365k.m2301e(iHashCode2, interfaceC25604n, bVar2, interfaceC25604n, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c2, dVar, interfaceC25604n);
            interfaceC25604n.mo31810P(-1224400529);
            Object objMo31795A4 = interfaceC25604n.mo31795A();
            if (objMo31795A4 == c26305a) {
                interfaceC25623t1 = interfaceC25623t6;
                objMo31795A4 = new InterfaceC21222a() { // from class: com.apple.mediaservices.amsuikit.pageview.sheets.F
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        return ServiceProductViewKt.C160732.invoke$lambda$14$lambda$13$lambda$11$lambda$10(interfaceC25623t1, interfaceC25623t3, interfaceC25623t0, interfaceC25623t4);
                    }
                };
                interfaceC25604n.mo31830t(objMo31795A4);
            } else {
                interfaceC25623t1 = interfaceC25623t6;
            }
            interfaceC25604n.mo31804J();
            InterfaceC25623t0 interfaceC25623t8 = interfaceC25623t1;
            InterfaceC25623t0 interfaceC25623t9 = interfaceC25623t0;
            C23941L.m30292a((InterfaceC21222a) objMo31795A4, null, false, null, null, null, null, null, null, ComposableSingletons$ServiceProductViewKt.INSTANCE.getLambda$2085340354$AMSUIKit_release(), interfaceC25604n, 805306374, 510);
            C5647z c5647zM8244a2 = C5641x.m8244a(C5584e.f18974c, aVar2, interfaceC25604n, 0);
            int iHashCode3 = Long.hashCode(interfaceC25604n.mo31823m());
            InterfaceC25533J0 interfaceC25533J0Mo31827q3 = interfaceC25604n.mo31827q();
            InterfaceC4280i interfaceC4280iM6435c3 = C4279h.m6435c(aVar, interfaceC25604n);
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
            C25528H1.m31692c(interfaceC25533J0Mo31827q3, eVar, interfaceC25604n);
            C1365k.m2301e(iHashCode3, interfaceC25604n, bVar2, interfaceC25604n, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c3, dVar, interfaceC25604n);
            C23995S5.m30325b("aspect ratio: " + (invoke$lambda$14$lambda$1(interfaceC25623t8) / invoke$lambda$14$lambda$4(interfaceC25623t9)), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC25604n, 0, 0, 262142);
            C23995S5.m30325b("box aspect ratio: " + ServiceProductViewKt.ImageSizeTester$lambda$29(interfaceC25623t5), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC25604n, 0, 0, 262142);
            interfaceC25604n.mo31831u();
            interfaceC25604n.mo31831u();
            interfaceC25604n.mo31831u();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ArtworkView-UBP6k7g, reason: not valid java name */
    public static final void m32687ArtworkViewUBP6k7g(final long j10, final PageViewContents.DisplayPage.ServiceProduct.Artwork artwork, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-45093031);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31816f(j10) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31797C(artwork) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            Expected<Pair<URL, C4294h>> expectedM32689getArtworkToDisplayNXuqAC8 = m32689getArtworkToDisplayNXuqAC8(artwork, j10, c25613qMo31819i, ((i11 << 3) & 112) | ((i11 >> 3) & 14));
            if (!(expectedM32689getArtworkToDisplayNXuqAC8 instanceof Expected.Success)) {
                if (!(expectedM32689getArtworkToDisplayNXuqAC8 instanceof Expected.Failure)) {
                    throw new C8537n();
                }
                ((Expected.Failure) expectedM32689getArtworkToDisplayNXuqAC8).getException();
                C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.pageview.sheets.y
                        @Override // p803oi.InterfaceC21237p
                        public final Object invoke(Object obj, Object obj2) {
                            int iIntValue = ((Integer) obj2).intValue();
                            PageViewContents.DisplayPage.ServiceProduct.Artwork artwork2 = artwork;
                            int i12 = i10;
                            return ServiceProductViewKt.ArtworkView_UBP6k7g$lambda$14$lambda$13(j10, artwork2, i12, (InterfaceC25604n) obj, iIntValue);
                        }
                    };
                    return;
                }
                return;
            }
            Pair pair = (Pair) ((Expected.Success) expectedM32689getArtworkToDisplayNXuqAC8).getValue();
            URL url = (URL) pair.component1();
            long j11 = ((C4294h) pair.component2()).f14582a;
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM8204o = C5589f1.m8204o(j11, aVar);
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8204o, c25613qMo31819i);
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
            Context context = (Context) c25613qMo31819i.mo31835y(AndroidCompositionLocals_androidKt.f30409b);
            InterfaceC7668g.a aVar3 = new InterfaceC7668g.a(context);
            aVar3.f26157f = new C0767v(8);
            C7675n c7675nM10206a = aVar3.m10206a();
            C19102g.a aVar4 = new C19102g.a(context);
            aVar4.f61181c = url.toString();
            aVar4.m25312b(true);
            C7918a.m10381b(aVar4.m25311a(), null, c7675nM10206a, C5589f1.m8193d(aVar, 1.0f), null, null, null, null, c25613qMo31819i, 3120, 0, 8176);
            c25613qMo31819i.m31917Y(true);
        }
        C25550S0 c25550s0M31919a1 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a1 != null) {
            c25550s0M31919a1.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.pageview.sheets.z
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    PageViewContents.DisplayPage.ServiceProduct.Artwork artwork2 = artwork;
                    int i12 = i10;
                    return ServiceProductViewKt.ArtworkView_UBP6k7g$lambda$16(j10, artwork2, i12, (InterfaceC25604n) obj, iIntValue);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ArtworkView_UBP6k7g$lambda$14$lambda$13(long j10, PageViewContents.DisplayPage.ServiceProduct.Artwork artwork, int i10, InterfaceC25604n interfaceC25604n, int i11) {
        m32687ArtworkViewUBP6k7g(j10, artwork, interfaceC25604n, C13017o.m16738m(i10 | 1));
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ArtworkView_UBP6k7g$lambda$16(long j10, PageViewContents.DisplayPage.ServiceProduct.Artwork artwork, int i10, InterfaceC25604n interfaceC25604n, int i11) {
        m32687ArtworkViewUBP6k7g(j10, artwork, interfaceC25604n, C13017o.m16738m(i10 | 1));
        return Unit.f64582a;
    }

    public static final void ImageSizeTester(InterfaceC25604n interfaceC25604n, final int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1582241296);
        if (i10 == 0 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            AMSKit.INSTANCE.init();
            C18831z c18831z = new C18831z();
            c18831z.m25080b(C18818m.m25060b(3240), "height");
            C0953M.m1676q(c18831z, "url", "https://isq11.mzstatic.com/image/thumb/9e-d0ML6exn89iw2qBKkfQ/{w}x{h}{c}.{f}");
            c18831z.m25080b(C18818m.m25060b(1296), "width");
            C18830y c18830yM25079a = c18831z.m25079a();
            AMSAnyMap.Companion companion = AMSAnyMap.INSTANCE;
            AMSAnyMap orThrow = companion.fromJson(c18830yM25079a.toString()).getOrThrow();
            C18831z c18831z2 = new C18831z();
            c18831z2.m25080b(C18818m.m25060b(3636), "height");
            C0953M.m1676q(c18831z2, "url", "https://isq11.mzstatic.com/image/thumb/-0NguZBjaMNv0SbkI-GocQ/{w}x{h}{c}.{f}");
            c18831z2.m25080b(C18818m.m25060b(Integer.valueOf(C13449BR.hideDescription)), "width");
            AMSAnyMap orThrow2 = companion.fromJson(c18831z2.m25079a().toString()).getOrThrow();
            MediaArtwork.Companion companion2 = MediaArtwork.INSTANCE;
            PageViewContents.DisplayPage.ServiceProduct.Artwork artwork = new PageViewContents.DisplayPage.ServiceProduct.Artwork(companion2.make(orThrow2).getOrThrow(), companion2.make(orThrow).getOrThrow());
            c25613qMo31819i.mo31810P(115499275);
            InterfaceC4289c interfaceC4289c = (InterfaceC4289c) c25613qMo31819i.mo31835y(C21471o0.f69651h);
            InterfaceC21481r1 interfaceC21481r1 = (InterfaceC21481r1) c25613qMo31819i.mo31835y(C21471o0.f69663t);
            Pair pair = new Pair(new C4292f(interfaceC4289c.mo6322q1((int) (interfaceC21481r1.mo28150a() & 4294967295L))), new C4292f(interfaceC4289c.mo6322q1((int) (interfaceC21481r1.mo28150a() >> 32))));
            c25613qMo31819i.m31917Y(false);
            float f10 = ((C4292f) pair.component1()).f14580a;
            float f11 = ((C4292f) pair.component2()).f14580a;
            float f12 = f10 * ARTWORK_HEIGHT_FRACTION;
            c25613qMo31819i.mo31810P(1849434622);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                objMo31795A = C0558f.m1093h(new C4292f(500));
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            InterfaceC25623t0 interfaceC25623t0 = (InterfaceC25623t0) objMo31795A;
            Object objM3855d = C2448C.m3855d(1849434622, c25613qMo31819i, false);
            if (objM3855d == c26305a) {
                objM3855d = C0558f.m1093h(new C4292f(f12));
                c25613qMo31819i.mo31830t(objM3855d);
            }
            InterfaceC25623t0 interfaceC25623t1 = (InterfaceC25623t0) objM3855d;
            Object objM3855d2 = C2448C.m3855d(1849434622, c25613qMo31819i, false);
            if (objM3855d2 == c26305a) {
                objM3855d2 = C0558f.m1093h(Float.valueOf(ImageSizeTester$lambda$23(interfaceC25623t0) / ImageSizeTester$lambda$26(interfaceC25623t1)));
                c25613qMo31819i.mo31830t(objM3855d2);
            }
            c25613qMo31819i.m31917Y(false);
            AMSUIKitThemeKt.AMSUIKitTheme(false, false, null, null, null, null, null, C1853i.m3073c(1610156492, true, new C160732(interfaceC25623t0, interfaceC25623t1, artwork, (InterfaceC25623t0) objM3855d2, f11, f12), c25613qMo31819i), c25613qMo31819i, 12582912, 127);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.pageview.sheets.w
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    return ServiceProductViewKt.ImageSizeTester$lambda$31(i10, (InterfaceC25604n) obj, iIntValue);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float ImageSizeTester$lambda$23(InterfaceC25623t0<C4292f> interfaceC25623t0) {
        return interfaceC25623t0.getValue().f14580a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ImageSizeTester$lambda$24(InterfaceC25623t0<C4292f> interfaceC25623t0, float f10) {
        interfaceC25623t0.setValue(new C4292f(f10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float ImageSizeTester$lambda$26(InterfaceC25623t0<C4292f> interfaceC25623t0) {
        return interfaceC25623t0.getValue().f14580a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ImageSizeTester$lambda$27(InterfaceC25623t0<C4292f> interfaceC25623t0, float f10) {
        interfaceC25623t0.setValue(new C4292f(f10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float ImageSizeTester$lambda$29(InterfaceC25623t0<Float> interfaceC25623t0) {
        return interfaceC25623t0.getValue().floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ImageSizeTester$lambda$30(InterfaceC25623t0<Float> interfaceC25623t0, float f10) {
        interfaceC25623t0.setValue(Float.valueOf(f10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ImageSizeTester$lambda$31(int i10, InterfaceC25604n interfaceC25604n, int i11) {
        ImageSizeTester(interfaceC25604n, C13017o.m16738m(i10 | 1));
        return Unit.f64582a;
    }

    public static final void ServiceProductView(final PageViewContents.DisplayPage.ServiceProduct serviceProduct, final PageViewState state, final InterfaceC21233l<? super PageViewContents.DisplayPage.ServiceProduct.Action.Transacting, PageViewFinanceHandler.Factory> makeHandlerFactory, final InterfaceC21233l<? super String, Unit> onNavigate, final InterfaceC21222a<Unit> onDismissRequest, final InterfaceC21233l<? super PageViewResult, Unit> onComplete, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        C25613q c25613q;
        C19981l.m26525g(serviceProduct, "serviceProduct");
        C19981l.m26525g(state, "state");
        C19981l.m26525g(makeHandlerFactory, "makeHandlerFactory");
        C19981l.m26525g(onNavigate, "onNavigate");
        C19981l.m26525g(onDismissRequest, "onDismissRequest");
        C19981l.m26525g(onComplete, "onComplete");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-50000910);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31797C(serviceProduct) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31797C(state) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31797C(makeHandlerFactory) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c25613qMo31819i.mo31797C(onNavigate) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c25613qMo31819i.mo31797C(onDismissRequest) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i10) == 0) {
            i11 |= c25613qMo31819i.mo31797C(onComplete) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((74899 & i11) == 74898 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c25613q = c25613qMo31819i;
        } else {
            int i12 = i11;
            InterfaceC25623t0<Boolean> didAppear = serviceProduct.getDidAppear();
            AMSAnyMap pageMetricsOverlay = serviceProduct.getPageMetricsOverlay();
            c25613qMo31819i.mo31810P(1849434622);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                objMo31795A = new C2060J0(8);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            PageEventMetricsHandlerKt.PageEventMetricsHandler(state, didAppear, pageMetricsOverlay, (InterfaceC21233l) objMo31795A, c25613qMo31819i, ((i12 >> 3) & 14) | 3072, 0);
            c25613q = c25613qMo31819i;
            Object objMo31795A2 = c25613q.mo31795A();
            if (objMo31795A2 == c26305a) {
                C25549S c25549s = C25555V.f87862a;
                objMo31795A2 = C2044B0.m3392f(c25613q.mo31826p(), c25613q);
            }
            final InterfaceC4052G interfaceC4052G = (InterfaceC4052G) objMo31795A2;
            c25613q.mo31810P(-1224400529);
            boolean zMo31797C = c25613q.mo31797C(serviceProduct) | c25613q.mo31797C(state) | ((i12 & 7168) == 2048) | c25613q.mo31797C(interfaceC4052G) | ((i12 & 896) == 256) | ((458752 & i12) == 131072);
            Object objMo31795A3 = c25613q.mo31795A();
            if (zMo31797C || objMo31795A3 == c26305a) {
                InterfaceC21233l interfaceC21233l = new InterfaceC21233l() { // from class: com.apple.mediaservices.amsuikit.pageview.sheets.A
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj) {
                        PageViewContents.DisplayPage.ServiceProduct serviceProduct2 = serviceProduct;
                        PageViewState pageViewState = state;
                        InterfaceC21233l interfaceC21233l2 = onNavigate;
                        InterfaceC21233l interfaceC21233l3 = makeHandlerFactory;
                        return ServiceProductViewKt.ServiceProductView$lambda$4$lambda$3(serviceProduct2, pageViewState, interfaceC21233l2, interfaceC4052G, interfaceC21233l3, onComplete, (PageViewContents.DisplayPage.ServiceProduct.Action) obj);
                    }
                };
                c25613q.mo31830t(interfaceC21233l);
                objMo31795A3 = interfaceC21233l;
            }
            c25613q.m31917Y(false);
            ServiceProductView(serviceProduct, onDismissRequest, (InterfaceC21233l) objMo31795A3, c25613q, (i12 & 14) | ((i12 >> 9) & 112));
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.pageview.sheets.B
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    return ServiceProductViewKt.ServiceProductView$lambda$5(serviceProduct, state, makeHandlerFactory, onNavigate, onDismissRequest, onComplete, i10, (InterfaceC25604n) obj, iIntValue);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ServiceProductView$lambda$1$lambda$0(C18831z PageEventMetricsHandler) {
        C19981l.m26525g(PageEventMetricsHandler, "$this$PageEventMetricsHandler");
        C0953M.m1676q(PageEventMetricsHandler, MetricsEventKeys.INSTANCE.getPageType(), "Upsell");
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit ServiceProductView$lambda$4$lambda$3(PageViewContents.DisplayPage.ServiceProduct serviceProduct, PageViewState pageViewState, InterfaceC21233l interfaceC21233l, InterfaceC4052G interfaceC4052G, InterfaceC21233l interfaceC21233l2, InterfaceC21233l interfaceC21233l3, PageViewContents.DisplayPage.ServiceProduct.Action action) {
        C19981l.m26525g(action, "action");
        if (serviceProduct.getLoadingAction().getValue() != null) {
            return Unit.f64582a;
        }
        action.getMetricsActionType();
        pageViewState.handleClickMetricsEvent$AMSUIKit_release(action.getClickMetricsOverlay(), new C5591g0(action, 5));
        if (action instanceof PageViewContents.DisplayPage.ServiceProduct.Action.Link) {
            interfaceC21233l.invoke(((PageViewContents.DisplayPage.ServiceProduct.Action.Link) action).getUrl());
        } else {
            if (!(action instanceof PageViewContents.DisplayPage.ServiceProduct.Action.Transacting)) {
                throw new C8537n();
            }
            serviceProduct.getLoadingAction().setValue(action);
            C4101g.m6221c(interfaceC4052G, null, null, new ServiceProductViewKt$ServiceProductView$2$1$2(pageViewState, action, interfaceC21233l2, interfaceC21233l3, serviceProduct, null), 3);
        }
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ServiceProductView$lambda$4$lambda$3$lambda$2(PageViewContents.DisplayPage.ServiceProduct.Action action, C18831z handleClickMetricsEvent) {
        C19981l.m26525g(handleClickMetricsEvent, "$this$handleClickMetricsEvent");
        MetricsEventKeys metricsEventKeys = MetricsEventKeys.INSTANCE;
        C0953M.m1676q(handleClickMetricsEvent, metricsEventKeys.getActionType(), action.getMetricsActionType());
        C0953M.m1676q(handleClickMetricsEvent, metricsEventKeys.getTargetType(), EnumC13331b.ACTION_CONTEXT_BUTTON);
        C0953M.m1676q(handleClickMetricsEvent, metricsEventKeys.getPageType(), "Upsell");
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ServiceProductView$lambda$5(PageViewContents.DisplayPage.ServiceProduct serviceProduct, PageViewState pageViewState, InterfaceC21233l interfaceC21233l, InterfaceC21233l interfaceC21233l2, InterfaceC21222a interfaceC21222a, InterfaceC21233l interfaceC21233l3, int i10, InterfaceC25604n interfaceC25604n, int i11) {
        ServiceProductView(serviceProduct, pageViewState, interfaceC21233l, interfaceC21233l2, interfaceC21222a, interfaceC21233l3, interfaceC25604n, C13017o.m16738m(i10 | 1));
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ServiceProductView$lambda$8$lambda$7$lambda$6(InterfaceC21222a interfaceC21222a) {
        interfaceC21222a.invoke();
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ServiceProductView$lambda$9(PageViewContents.DisplayPage.ServiceProduct serviceProduct, InterfaceC21222a interfaceC21222a, InterfaceC21233l interfaceC21233l, int i10, InterfaceC25604n interfaceC25604n, int i11) {
        ServiceProductView(serviceProduct, interfaceC21222a, interfaceC21233l, interfaceC25604n, C13017o.m16738m(i10 | 1));
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TestSlider(final String str, final float f10, final InterfaceC23531b<Float> interfaceC23531b, final InterfaceC21233l<? super Float, Unit> interfaceC21233l, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(841173563);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31809O(str) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31814d(f10) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31809O(interfaceC23531b) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c25613qMo31819i.mo31797C(interfaceC21233l) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i11 & 1171) == 1170 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM8194e = C5589f1.m8194e(aVar, 1.0f);
            C5574a1 c5574a1M8172a = C5569Y0.m8172a(C5584e.f18972a, InterfaceC4274c.a.f14529j, c25613qMo31819i, 0);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8194e, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5574a1M8172a, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            C23995S5.m30325b(str + ' ' + f10, null, C7017y.f23609f, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c25613qMo31819i, C13449BR.showDescription, 0, 262138);
            c25613qMo31819i = c25613qMo31819i;
            C23890D4.m30278b(f10, interfaceC21233l, C5589f1.m8194e(aVar, 1.0f), false, interfaceC23531b, null, null, c25613qMo31819i, ((i11 >> 3) & 14) | C13449BR.showDescription | ((i11 >> 6) & 112) | (57344 & (i11 << 6)));
            c25613qMo31819i.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.pageview.sheets.C
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    InterfaceC21233l interfaceC21233l2 = interfaceC21233l;
                    int i12 = i10;
                    return ServiceProductViewKt.TestSlider$lambda$33(str, f10, interfaceC23531b, interfaceC21233l2, i12, (InterfaceC25604n) obj, iIntValue);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TestSlider$lambda$33(String str, float f10, InterfaceC23531b interfaceC23531b, InterfaceC21233l interfaceC21233l, int i10, InterfaceC25604n interfaceC25604n, int i11) {
        TestSlider(str, f10, interfaceC23531b, interfaceC21233l, interfaceC25604n, C13017o.m16738m(i10 | 1));
        return Unit.f64582a;
    }

    /* JADX INFO: renamed from: getArtworkToDisplay-NXuqAC8, reason: not valid java name */
    public static final Expected<Pair<URL, C4294h>> m32689getArtworkToDisplayNXuqAC8(PageViewContents.DisplayPage.ServiceProduct.Artwork artwork, long j10, InterfaceC25604n interfaceC25604n, int i10) {
        ServiceProductViewKt$getArtworkToDisplay$ArtworkToDisplay serviceProductViewKt$getArtworkToDisplay$ArtworkToDisplay;
        Object objFailure;
        C19981l.m26525g(artwork, "artwork");
        interfaceC25604n.mo31810P(1023726701);
        InterfaceC4289c interfaceC4289c = (InterfaceC4289c) interfaceC25604n.mo31835y(C21471o0.f69651h);
        interfaceC25604n.mo31810P(-1746271574);
        boolean zMo31809O = ((((i10 & 112) ^ 48) > 32 && interfaceC25604n.mo31816f(j10)) || (i10 & 48) == 32) | interfaceC25604n.mo31809O(artwork) | interfaceC25604n.mo31809O(interfaceC4289c);
        Object objMo31795A = interfaceC25604n.mo31795A();
        if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
            float fM6477c = C4294h.m6477c(j10) / C4294h.m6476b(j10);
            if (artwork.getTabletArtwork() == null || fM6477c <= USE_PHONE_ARTWORK_ASPECT_RATIO_THRESHOLD) {
                serviceProductViewKt$getArtworkToDisplay$ArtworkToDisplay = new ServiceProductViewKt$getArtworkToDisplay$ArtworkToDisplay(artwork.getPhoneArtwork(), MediaArtwork.CropStyle.INSTANCE.m32550getTahomaPhoneProductPagePE_aFsU(), j10, null);
            } else {
                if (fM6477c < 1.7777778f) {
                    j10 = C4294h.m6475a(0.0f, C4294h.m6477c(j10) / 1.7777778f, 1, j10);
                }
                serviceProductViewKt$getArtworkToDisplay$ArtworkToDisplay = new ServiceProductViewKt$getArtworkToDisplay$ArtworkToDisplay(artwork.getTabletArtwork(), MediaArtwork.CropStyle.INSTANCE.m32548getSpecificRectanglePE_aFsU(), j10, null);
            }
            Expected<URL> expectedM32533getUrlCeUrY8 = serviceProductViewKt$getArtworkToDisplay$ArtworkToDisplay.getArtwork().m32533getUrlCeUrY8(new MediaArtwork.Size(interfaceC4289c.mo6312A1(C4294h.m6476b(serviceProductViewKt$getArtworkToDisplay$ArtworkToDisplay.getSize())), interfaceC4289c.mo6312A1(C4294h.m6477c(serviceProductViewKt$getArtworkToDisplay$ArtworkToDisplay.getSize()))), serviceProductViewKt$getArtworkToDisplay$ArtworkToDisplay.getCropCode(), MediaArtwork.Format.INSTANCE.m32560getPngIVk_4H0(), MediaArtwork.Quality.m32562constructorimpl((byte) 100));
            if (expectedM32533getUrlCeUrY8 instanceof Expected.Success) {
                objFailure = Expected.INSTANCE.success(new Pair((URL) ((Expected.Success) expectedM32533getUrlCeUrY8).getValue(), new C4294h(serviceProductViewKt$getArtworkToDisplay$ArtworkToDisplay.getSize())));
            } else {
                if (!(expectedM32533getUrlCeUrY8 instanceof Expected.Failure)) {
                    throw new C8537n();
                }
                objFailure = Expected.INSTANCE.failure(((Expected.Failure) expectedM32533getUrlCeUrY8).getException());
            }
            objMo31795A = objFailure;
            interfaceC25604n.mo31830t(objMo31795A);
        }
        Expected<Pair<URL, C4294h>> expected = (Expected) objMo31795A;
        interfaceC25604n.mo31804J();
        interfaceC25604n.mo31804J();
        return expected;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object perform(PageViewState pageViewState, PageViewContents.DisplayPage.ServiceProduct.Action.Transacting transacting, InterfaceC21233l<? super PageViewContents.DisplayPage.ServiceProduct.Action.Transacting, PageViewFinanceHandler.Factory> interfaceC21233l, InterfaceC21233l<? super PageViewResult, Unit> interfaceC21233l2, Continuation<? super Unit> continuation) {
        if (transacting instanceof PageViewContents.DisplayPage.ServiceProduct.Action.Buy) {
            PageViewFinanceHandler.Factory factoryInvoke = interfaceC21233l.invoke(transacting);
            PageViewContents.DisplayPage.ServiceProduct.Action.Buy buy = (PageViewContents.DisplayPage.ServiceProduct.Action.Buy) transacting;
            Object objBuy = BuyKt.buy(pageViewState, factoryInvoke, buy.getBuyParams(), buy.getExternalStoreDetail(), interfaceC21233l2, continuation);
            return objBuy == EnumC18475a.COROUTINE_SUSPENDED ? objBuy : Unit.f64582a;
        }
        if (!(transacting instanceof PageViewContents.DisplayPage.ServiceProduct.Action.ChannelLink)) {
            throw new C8537n();
        }
        PageViewFinanceHandler.Factory factoryInvoke2 = interfaceC21233l.invoke(transacting);
        PageViewContents.DisplayPage.ServiceProduct.Action.ChannelLink channelLink = (PageViewContents.DisplayPage.ServiceProduct.Action.ChannelLink) transacting;
        Object objChannelLink = ChannelLinkKt.channelLink(pageViewState, factoryInvoke2, channelLink.getLinkParams(), channelLink.getProductCode(), interfaceC21233l2, continuation);
        return objChannelLink == EnumC18475a.COROUTINE_SUSPENDED ? objChannelLink : Unit.f64582a;
    }

    private static final void ServiceProductView(final PageViewContents.DisplayPage.ServiceProduct serviceProduct, final InterfaceC21222a<Unit> interfaceC21222a, final InterfaceC21233l<? super PageViewContents.DisplayPage.ServiceProduct.Action, Unit> interfaceC21233l, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1549942019);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31797C(serviceProduct) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31797C(interfaceC21222a) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31797C(interfaceC21233l) ? 256 : 128;
        }
        if ((i11 & C13449BR.forceLyricsButtonEnabled) == 146 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            C5632u.m8234a(C5589f1.m8193d(C21436c1.m28181a(aVar, TAG), 1.0f), null, C1853i.m3073c(466836839, true, new InterfaceC21238q<InterfaceC5635v, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.pageview.sheets.ServiceProductViewKt.ServiceProductView.4

                /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.sheets.ServiceProductViewKt$ServiceProductView$4$1, reason: invalid class name */
                /* JADX INFO: compiled from: MusicApp */
                @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
                public static final class AnonymousClass1 implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {
                    final /* synthetic */ long $background;
                    final /* synthetic */ InterfaceC21233l<PageViewContents.DisplayPage.ServiceProduct.Action, Unit> $onAction;
                    final /* synthetic */ PageViewContents.DisplayPage.ServiceProduct $serviceProduct;

                    /* JADX WARN: Multi-variable type inference failed */
                    public AnonymousClass1(long j10, PageViewContents.DisplayPage.ServiceProduct serviceProduct, InterfaceC21233l<? super PageViewContents.DisplayPage.ServiceProduct.Action, Unit> interfaceC21233l) {
                        this.$background = j10;
                        this.$serviceProduct = serviceProduct;
                        this.$onAction = interfaceC21233l;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$5$lambda$1$lambda$0(InterfaceC21233l interfaceC21233l, PageViewContents.DisplayPage.ServiceProduct serviceProduct) {
                        interfaceC21233l.invoke(serviceProduct.getAction());
                        return Unit.f64582a;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$5$lambda$4$lambda$3$lambda$2(InterfaceC21233l interfaceC21233l, PageViewContents.DisplayPage.ServiceProduct.Action action) {
                        interfaceC21233l.invoke(action);
                        return Unit.f64582a;
                    }

                    @Override // p803oi.InterfaceC21237p
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
                        invoke(interfaceC25604n, num.intValue());
                        return Unit.f64582a;
                    }

                    public final void invoke(InterfaceC25604n interfaceC25604n, int i10) {
                        InterfaceC21233l<PageViewContents.DisplayPage.ServiceProduct.Action, Unit> interfaceC21233l;
                        InterfaceC4280i.a aVar;
                        PageViewContents.DisplayPage.ServiceProduct serviceProduct;
                        float f10;
                        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
                        if ((i10 & 3) == 2 && interfaceC25604n2.mo31820j()) {
                            interfaceC25604n2.mo31803I();
                            return;
                        }
                        C4276e.a aVar2 = InterfaceC4274c.a.f14533n;
                        InterfaceC4280i.a aVar3 = InterfaceC4280i.a.f14547a;
                        float f11 = 44;
                        float f12 = 8;
                        InterfaceC4280i interfaceC4280iM8151i = C5550O0.m8151i(C3058w.m4886b(C5589f1.m8194e(aVar3, 1.0f), C7017y.m9469b(this.$background, 0.9f), C6981a0.f23513a), f11, f12, f11, 25);
                        PageViewContents.DisplayPage.ServiceProduct serviceProduct2 = this.$serviceProduct;
                        InterfaceC21233l<PageViewContents.DisplayPage.ServiceProduct.Action, Unit> interfaceC21233l2 = this.$onAction;
                        C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, aVar2, interfaceC25604n2, 48);
                        int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
                        InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
                        InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8151i, interfaceC25604n2);
                        InterfaceC21000g.f68439I.getClass();
                        C20956E.a aVar4 = InterfaceC21000g.a.f68441b;
                        if (interfaceC25604n2.mo31821k() == null) {
                            C4060K.m6155g();
                            throw null;
                        }
                        interfaceC25604n2.mo31801G();
                        if (interfaceC25604n2.mo31817g()) {
                            interfaceC25604n2.mo31802H(aVar4);
                        } else {
                            interfaceC25604n2.mo31828r();
                        }
                        C25528H1.m31692c(c5647zM8244a, InterfaceC21000g.a.f68445f, interfaceC25604n2);
                        C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n2);
                        C25528H1.m31690a(interfaceC25604n2, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
                        C25528H1.m31691b(interfaceC25604n2, InterfaceC21000g.a.f68447h);
                        C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n2);
                        String disclaimer = serviceProduct2.getDisclaimer();
                        interfaceC25604n2.mo31810P(335502465);
                        if (disclaimer != null) {
                            AMSUIKitTheme aMSUIKitTheme = AMSUIKitTheme.INSTANCE;
                            serviceProduct = serviceProduct2;
                            aVar = aVar3;
                            f10 = f12;
                            interfaceC21233l = interfaceC21233l2;
                            C23995S5.m30325b(disclaimer, C5550O0.m8152j(C21436c1.m28181a(aVar3, "disclaimer"), 0.0f, 0.0f, 0.0f, 18, 7), aMSUIKitTheme.getColorScheme(interfaceC25604n2, 6).getAppleColorScheme().m32805getLabelSecondary0d7_KjU(), 0L, null, null, null, 0L, null, new C3076h(3), 0L, 0, false, 0, 0, null, aMSUIKitTheme.getTypography(interfaceC25604n2, 6).getCaption1(), interfaceC25604n, 48, 0, 130040);
                            interfaceC25604n2 = interfaceC25604n;
                        } else {
                            interfaceC21233l = interfaceC21233l2;
                            aVar = aVar3;
                            serviceProduct = serviceProduct2;
                            f10 = f12;
                        }
                        interfaceC25604n2.mo31804J();
                        PageViewContents.DisplayPage.ServiceProduct.Action.Transacting value = serviceProduct.getLoadingAction().getValue();
                        String label = serviceProduct.getAction().getLabel();
                        InterfaceC4280i.a aVar5 = aVar;
                        InterfaceC4280i interfaceC4280iM8194e = C5589f1.m8194e(C21436c1.m28181a(aVar5, "action-button"), 1.0f);
                        boolean z10 = value == null || value == serviceProduct.getAction();
                        ButtonLoadingState.Companion companion = ButtonLoadingState.INSTANCE;
                        ButtonLoadingState buttonLoadingStateFromBool$default = ButtonLoadingState.Companion.fromBool$default(companion, value == serviceProduct.getAction(), null, 2, null);
                        interfaceC25604n2.mo31810P(-1633490746);
                        final InterfaceC21233l<PageViewContents.DisplayPage.ServiceProduct.Action, Unit> interfaceC21233l3 = interfaceC21233l;
                        final PageViewContents.DisplayPage.ServiceProduct serviceProduct3 = serviceProduct;
                        boolean zMo31809O = interfaceC25604n2.mo31809O(interfaceC21233l3) | interfaceC25604n2.mo31797C(serviceProduct3);
                        Object objMo31795A = interfaceC25604n2.mo31795A();
                        InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
                        if (zMo31809O || objMo31795A == c26305a) {
                            objMo31795A = new InterfaceC21222a() { // from class: com.apple.mediaservices.amsuikit.pageview.sheets.G
                                @Override // p803oi.InterfaceC21222a
                                public final Object invoke() {
                                    return ServiceProductViewKt.C160744.AnonymousClass1.invoke$lambda$5$lambda$1$lambda$0(interfaceC21233l3, serviceProduct3);
                                }
                            };
                            interfaceC25604n2.mo31830t(objMo31795A);
                        }
                        interfaceC25604n2.mo31804J();
                        LargeButtonKt.LargeButton(label, interfaceC4280iM8194e, null, z10, null, buttonLoadingStateFromBool$default, (InterfaceC21222a) objMo31795A, interfaceC25604n2, 48, 20);
                        final PageViewContents.DisplayPage.ServiceProduct.Action secondaryAction = serviceProduct3.getSecondaryAction();
                        interfaceC25604n2.mo31810P(335537820);
                        if (secondaryAction != null) {
                            C0953M.m1662c(C5589f1.m8195f(aVar5, f10), interfaceC25604n2);
                            String label2 = secondaryAction.getLabel();
                            InterfaceC4280i interfaceC4280iM8194e2 = C5589f1.m8194e(C21436c1.m28181a(aVar5, "secondary-action-button"), 1.0f);
                            ButtonStyle.Plain plain = ButtonStyle.Plain.INSTANCE;
                            boolean z11 = value == null || value == secondaryAction;
                            ButtonLoadingState buttonLoadingStateFromBool$default2 = ButtonLoadingState.Companion.fromBool$default(companion, value == secondaryAction, null, 2, null);
                            interfaceC25604n2.mo31810P(-1633490746);
                            boolean zMo31809O2 = interfaceC25604n2.mo31809O(interfaceC21233l3) | interfaceC25604n2.mo31797C(secondaryAction);
                            Object objMo31795A2 = interfaceC25604n2.mo31795A();
                            if (zMo31809O2 || objMo31795A2 == c26305a) {
                                objMo31795A2 = new InterfaceC21222a() { // from class: com.apple.mediaservices.amsuikit.pageview.sheets.H
                                    @Override // p803oi.InterfaceC21222a
                                    public final Object invoke() {
                                        return ServiceProductViewKt.C160744.AnonymousClass1.invoke$lambda$5$lambda$4$lambda$3$lambda$2(interfaceC21233l3, secondaryAction);
                                    }
                                };
                                interfaceC25604n2.mo31830t(objMo31795A2);
                            }
                            interfaceC25604n2.mo31804J();
                            LargeButtonKt.LargeButton(label2, interfaceC4280iM8194e2, null, z11, plain, buttonLoadingStateFromBool$default2, (InterfaceC21222a) objMo31795A2, interfaceC25604n2, 24624, 4);
                        }
                        interfaceC25604n.mo31804J();
                        interfaceC25604n.mo31831u();
                    }
                }

                @Override // p803oi.InterfaceC21238q
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC5635v interfaceC5635v, InterfaceC25604n interfaceC25604n2, Integer num) {
                    invoke(interfaceC5635v, interfaceC25604n2, num.intValue());
                    return Unit.f64582a;
                }

                public final void invoke(InterfaceC5635v BoxWithConstraints, InterfaceC25604n interfaceC25604n2, int i12) {
                    int i13;
                    C19981l.m26525g(BoxWithConstraints, "$this$BoxWithConstraints");
                    if ((i12 & 6) == 0) {
                        i13 = i12 | (interfaceC25604n2.mo31809O(BoxWithConstraints) ? 4 : 2);
                    } else {
                        i13 = i12;
                    }
                    if ((i13 & 19) == 18 && interfaceC25604n2.mo31820j()) {
                        interfaceC25604n2.mo31803I();
                        return;
                    }
                    final long jM1879b = C1151k0.m1879b(BoxWithConstraints.mo8236d(), BoxWithConstraints.mo8237e() * ServiceProductViewKt.ARTWORK_HEIGHT_FRACTION);
                    final C3039p1 c3039p1M4849b = C3018i1.m4849b(interfaceC25604n2);
                    final long jM32809getSystemBackgroundSecondary0d7_KjU = AMSUIKitTheme.INSTANCE.getColorScheme(interfaceC25604n2, 6).getAppleColorScheme().m32809getSystemBackgroundSecondary0d7_KjU();
                    C1852h c1852hM3073c = C1853i.m3073c(83040834, true, new AnonymousClass1(jM32809getSystemBackgroundSecondary0d7_KjU, serviceProduct, interfaceC21233l), interfaceC25604n2);
                    final PageViewContents.DisplayPage.ServiceProduct serviceProduct2 = serviceProduct;
                    C23973P3.m30318a(null, null, c1852hM3073c, null, null, 0, 0L, 0L, null, C1853i.m3073c(-1594888008, true, new InterfaceC21238q<InterfaceC5555R0, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.pageview.sheets.ServiceProductViewKt.ServiceProductView.4.2
                        @Override // p803oi.InterfaceC21238q
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC5555R0 interfaceC5555R0, InterfaceC25604n interfaceC25604n3, Integer num) {
                            invoke(interfaceC5555R0, interfaceC25604n3, num.intValue());
                            return Unit.f64582a;
                        }

                        public final void invoke(InterfaceC5555R0 padding, InterfaceC25604n interfaceC25604n3, int i14) {
                            int i15;
                            C19981l.m26525g(padding, "padding");
                            if ((i14 & 6) == 0) {
                                i15 = i14 | (interfaceC25604n3.mo31809O(padding) ? 4 : 2);
                            } else {
                                i15 = i14;
                            }
                            if ((i15 & 19) == 18 && interfaceC25604n3.mo31820j()) {
                                interfaceC25604n3.mo31803I();
                                return;
                            }
                            InterfaceC4280i.a aVar2 = InterfaceC4280i.a.f14547a;
                            InterfaceC4280i interfaceC4280iM8147e = C5550O0.m8147e(C3018i1.m4850c(C3058w.m4886b(C5589f1.m8193d(aVar2, 1.0f), jM32809getSystemBackgroundSecondary0d7_KjU, C6981a0.f23513a), c3039p1M4849b, true, true), padding);
                            long j10 = jM1879b;
                            PageViewContents.DisplayPage.ServiceProduct serviceProduct3 = serviceProduct2;
                            C5584e.l lVar = C5584e.f18974c;
                            C4276e.a aVar3 = InterfaceC4274c.a.f14532m;
                            C5647z c5647zM8244a = C5641x.m8244a(lVar, aVar3, interfaceC25604n3, 0);
                            int iHashCode = Long.hashCode(interfaceC25604n3.mo31823m());
                            InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n3.mo31827q();
                            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8147e, interfaceC25604n3);
                            InterfaceC21000g.f68439I.getClass();
                            C20956E.a aVar4 = InterfaceC21000g.a.f68441b;
                            if (interfaceC25604n3.mo31821k() == null) {
                                C4060K.m6155g();
                                throw null;
                            }
                            interfaceC25604n3.mo31801G();
                            if (interfaceC25604n3.mo31817g()) {
                                interfaceC25604n3.mo31802H(aVar4);
                            } else {
                                interfaceC25604n3.mo31828r();
                            }
                            InterfaceC21000g.a.c cVar = InterfaceC21000g.a.f68445f;
                            C25528H1.m31692c(c5647zM8244a, cVar, interfaceC25604n3);
                            InterfaceC21000g.a.e eVar = InterfaceC21000g.a.f68444e;
                            C25528H1.m31692c(interfaceC25533J0Mo31827q, eVar, interfaceC25604n3);
                            Integer numValueOf = Integer.valueOf(iHashCode);
                            InterfaceC21000g.a.b bVar = InterfaceC21000g.a.f68446g;
                            C25528H1.m31690a(interfaceC25604n3, numValueOf, bVar);
                            InterfaceC21000g.a.C26255a c26255a = InterfaceC21000g.a.f68447h;
                            C25528H1.m31691b(interfaceC25604n3, c26255a);
                            InterfaceC21000g.a.d dVar = InterfaceC21000g.a.f68443d;
                            C25528H1.m31692c(interfaceC4280iM6435c, dVar, interfaceC25604n3);
                            ServiceProductViewKt.m32687ArtworkViewUBP6k7g(j10, serviceProduct3.getArtwork(), interfaceC25604n3, 0);
                            float f10 = 44;
                            float f11 = 15;
                            InterfaceC4280i interfaceC4280iM8151i = C5550O0.m8151i(aVar2, f10, f11, f10, 16);
                            C5647z c5647zM8244a2 = C5641x.m8244a(lVar, aVar3, interfaceC25604n3, 0);
                            int iHashCode2 = Long.hashCode(interfaceC25604n3.mo31823m());
                            InterfaceC25533J0 interfaceC25533J0Mo31827q2 = interfaceC25604n3.mo31827q();
                            InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(interfaceC4280iM8151i, interfaceC25604n3);
                            if (interfaceC25604n3.mo31821k() == null) {
                                C4060K.m6155g();
                                throw null;
                            }
                            interfaceC25604n3.mo31801G();
                            if (interfaceC25604n3.mo31817g()) {
                                interfaceC25604n3.mo31802H(aVar4);
                            } else {
                                interfaceC25604n3.mo31828r();
                            }
                            C25528H1.m31692c(c5647zM8244a2, cVar, interfaceC25604n3);
                            C25528H1.m31692c(interfaceC25533J0Mo31827q2, eVar, interfaceC25604n3);
                            C1365k.m2301e(iHashCode2, interfaceC25604n3, bVar, interfaceC25604n3, c26255a);
                            C25528H1.m31692c(interfaceC4280iM6435c2, dVar, interfaceC25604n3);
                            String title = serviceProduct3.getTitle();
                            AMSUIKitTheme aMSUIKitTheme = AMSUIKitTheme.INSTANCE;
                            AutoSizeTextKt.m32724AutoSizeTextXh_q3k0(title, aMSUIKitTheme.getTypography(interfaceC25604n3, 6).getLargeTitleEmph(), 0.77f, 2, C5589f1.m8194e(aVar2, 1.0f), new C3076h(3), aMSUIKitTheme.getColorScheme(interfaceC25604n3, 6).getAppleColorScheme().m32803getLabelPrimary0d7_KjU(), interfaceC25604n3, 28032, 0);
                            String subtitle = serviceProduct3.getSubtitle();
                            interfaceC25604n3.mo31810P(-869692775);
                            if (subtitle != null) {
                                C0953M.m1662c(C5589f1.m8195f(aVar2, f11), interfaceC25604n3);
                                C23995S5.m30325b(subtitle, C5589f1.m8194e(C21436c1.m28181a(aVar2, "subtitle"), 1.0f), aMSUIKitTheme.getColorScheme(interfaceC25604n3, 6).getAppleColorScheme().m32803getLabelPrimary0d7_KjU(), 0L, null, null, null, 0L, null, new C3076h(3), 0L, 0, false, 0, 0, null, aMSUIKitTheme.getTypography(interfaceC25604n3, 6).getBody(), interfaceC25604n3, 48, 0, 130040);
                            }
                            interfaceC25604n3.mo31804J();
                            interfaceC25604n3.mo31831u();
                            interfaceC25604n3.mo31831u();
                        }
                    }, interfaceC25604n2), interfaceC25604n2, 805306752, 507);
                }
            }, c25613qMo31819i), c25613qMo31819i, 3078, 6);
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
            long jM32764getWhite0d7_KjU = AMSUIKitTheme.INSTANCE.getColorScheme(c25613qMo31819i, 6).m32764getWhite0d7_KjU();
            c25613qMo31819i.mo31810P(5004770);
            boolean z10 = (i11 & 112) == 32;
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (z10 || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C6185z(1, interfaceC21222a);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            ModalTopBarKt.m32731ModalTopBar3JVO9M(jM32764getWhite0d7_KjU, (InterfaceC21222a) objMo31795A, c25613qMo31819i, 0, 0);
            c25613qMo31819i.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.pageview.sheets.x
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    InterfaceC21233l interfaceC21233l2 = interfaceC21233l;
                    int i12 = i10;
                    return ServiceProductViewKt.ServiceProductView$lambda$9(serviceProduct, interfaceC21222a, interfaceC21233l2, i12, (InterfaceC25604n) obj, iIntValue);
                }
            };
        }
    }
}
