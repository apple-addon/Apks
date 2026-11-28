package com.apple.mediaservices.amsuikit.pageview.sheets;

import Ei.k0;
import I.B0;
import K.C1565w;
import K.i1;
import K.p1;
import Nj.C1699g;
import S.C2047a1;
import S.C2057e;
import S.C2062f1;
import S.C2064g0;
import S.C2076l;
import S.C2093u;
import S.C2099x;
import S.C2103z;
import S.InterfaceC2095v;
import S.O0;
import S.R0;
import S.Y0;
import Sb.C2326z;
import V0.C2558y;
import V0.a0;
import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.playback.BR;
import com.apple.mediaservices.amskit.AMSKit;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import com.apple.mediaservices.amskit.marketing.MediaArtwork;
import com.apple.mediaservices.amskit.metrics.MetricsEventKeys;
import com.apple.mediaservices.amsuikit.pageview.PageEventMetricsHandlerKt;
import com.apple.mediaservices.amsuikit.pageview.PageViewContents;
import com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler;
import com.apple.mediaservices.amsuikit.pageview.PageViewResult;
import com.apple.mediaservices.amsuikit.pageview.PageViewState;
import com.apple.mediaservices.amsuikit.pageview.endpoints.BuyKt;
import com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkKt;
import com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt;
import com.apple.mediaservices.amsuikit.ui.components.ButtonLoadingState;
import com.apple.mediaservices.amsuikit.ui.components.ButtonStyle;
import com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt;
import com.apple.mediaservices.amsuikit.ui.components.ModalTopBarKt;
import com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitTheme;
import com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitThemeKt;
import com.google.firebase.messaging.Constants;
import java.net.URL;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p252m1.InterfaceC5434a0;
import p291o1.InterfaceC5563g;
import p312p1.C5651c1;
import p312p1.C5675o0;
import p312p1.r1;
import p446w0.D4;
import p446w0.P3;
import p446w0.S5;
import p506z0.C6994q;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.J0;
import p506z0.S;
import p506z0.S0;
import p506z0.V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0005\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u001ai\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00042\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\u000b2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\t0\u0004H\u0001¢\u0006\u0004\b\u000f\u0010\u0010\u001aD\u0010\u0012\u001a\u00020\t*\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00052\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\t0\u0004H\u0083@¢\u0006\u0004\b\u0012\u0010\u0013\u001a9\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\u000b2\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\t0\u0004H\u0003¢\u0006\u0004\b\u000f\u0010\u0016\u001a1\u0010 \u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00190\u001c0\u001b2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0001¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u001f\u0010#\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0003¢\u0006\u0004\b!\u0010\"\u001a\u000f\u0010$\u001a\u00020\tH\u0007¢\u0006\u0004\b$\u0010%\u001aA\u0010,\u001a\u00020\t2\u0006\u0010&\u001a\u00020\b2\u0006\u0010(\u001a\u00020'2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020'0)2\u0012\u0010+\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\t0\u0004H\u0003¢\u0006\u0004\b,\u0010-\"\u0014\u0010.\u001a\u00020'8\u0002X\u0082T¢\u0006\u0006\n\u0004\b.\u0010/\"\u0014\u00100\u001a\u00020'8\u0002X\u0082T¢\u0006\u0006\n\u0004\b0\u0010/\"\u0014\u00101\u001a\u00020'8\u0002X\u0082T¢\u0006\u0006\n\u0004\b1\u0010/\"\u0014\u00103\u001a\u0002028\u0002X\u0082T¢\u0006\u0006\n\u0004\b3\u00104\"\u0014\u00105\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b5\u00106¨\u0006=²\u0006\u000e\u00108\u001a\u0002078\n@\nX\u008a\u008e\u0002²\u0006\u000e\u00109\u001a\u0002078\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010:\u001a\u00020'8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010;\u001a\u0002078\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010<\u001a\u0002078\n@\nX\u008a\u008e\u0002"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct;", "serviceProduct", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;", "state", "Lkotlin/Function1;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Action$Transacting;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;", "makeHandlerFactory", "", "", "onNavigate", "Lkotlin/Function0;", "onDismissRequest", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;", "onComplete", ServiceProductViewKt.TAG, "(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct;Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Loi/l;Loi/l;Loi/a;Loi/l;Lz0/n;I)V", "action", "perform", "(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Action$Transacting;Loi/l;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Action;", "onAction", "(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct;Loi/a;Loi/l;Lz0/n;I)V", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Artwork;", "artwork", "LO1/h;", "artworkSize", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lkotlin/Pair;", "Ljava/net/URL;", "getArtworkToDisplay-NXuqAC8", "(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Artwork;JLz0/n;I)Lcom/apple/mediaservices/amskit/bindings/Expected;", "getArtworkToDisplay", "ArtworkView-UBP6k7g", "(JLcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Artwork;Lz0/n;I)V", "ArtworkView", "ImageSizeTester", "(Lz0/n;I)V", Constants.ScionAnalytics.PARAM_LABEL, "", "value", "Lui/b;", "valueRange", "onChange", "TestSlider", "(Ljava/lang/String;FLui/b;Loi/l;Lz0/n;I)V", "ARTWORK_HEIGHT_FRACTION", "F", "USE_PHONE_ARTWORK_ASPECT_RATIO_THRESHOLD", "MIN_TABLET_ARTWORK_ASPECT_RATIO", "", "ARTWORK_QUALITY_VALUE", "B", "TAG", "Ljava/lang/String;", "LO1/f;", "width", "height", "boxAspectRatio", "sliderWidth", "sliderHeight", "AMSUIKit_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ServiceProductViewKt {
    private static final float ARTWORK_HEIGHT_FRACTION = 0.44f;
    private static final byte ARTWORK_QUALITY_VALUE = 100;
    private static final float MIN_TABLET_ARTWORK_ASPECT_RATIO = 1.7777778f;
    private static final String TAG = "ServiceProductView";
    private static final float USE_PHONE_ARTWORK_ASPECT_RATIO_THRESHOLD = 1.3333334f;

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.sheets.ServiceProductViewKt$ImageSizeTester$2, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class AnonymousClass2 implements p308oi.p<InterfaceC6988n, Integer, Unit> {
        final /* synthetic */ PageViewContents.DisplayPage.ServiceProduct.Artwork $artwork;
        final /* synthetic */ InterfaceC7000t0<Float> $boxAspectRatio$delegate;
        final /* synthetic */ float $fullWidth;
        final /* synthetic */ InterfaceC7000t0<O1.f> $height$delegate;
        final /* synthetic */ float $scaledHeight;
        final /* synthetic */ InterfaceC7000t0<O1.f> $width$delegate;

        public AnonymousClass2(InterfaceC7000t0<O1.f> interfaceC7000t0, InterfaceC7000t0<O1.f> interfaceC7000t1, PageViewContents.DisplayPage.ServiceProduct.Artwork artwork, InterfaceC7000t0<Float> interfaceC7000t2, float f10, float f11) {
            this.$width$delegate = interfaceC7000t0;
            this.$height$delegate = interfaceC7000t1;
            this.$artwork = artwork;
            this.$boxAspectRatio$delegate = interfaceC7000t2;
            this.$fullWidth = f10;
            this.$scaledHeight = f11;
        }

        private static final float invoke$lambda$14$lambda$1(InterfaceC7000t0<O1.f> interfaceC7000t0) {
            return interfaceC7000t0.getValue().f14397a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$14$lambda$13$lambda$11$lambda$10(InterfaceC7000t0 interfaceC7000t0, InterfaceC7000t0 interfaceC7000t1, InterfaceC7000t0 interfaceC7000t2, InterfaceC7000t0 interfaceC7000t3) {
            ServiceProductViewKt.ImageSizeTester$lambda$24(interfaceC7000t1, invoke$lambda$14$lambda$1(interfaceC7000t0));
            ServiceProductViewKt.ImageSizeTester$lambda$27(interfaceC7000t3, invoke$lambda$14$lambda$4(interfaceC7000t2));
            return Unit.f62964a;
        }

        private static final void invoke$lambda$14$lambda$2(InterfaceC7000t0<O1.f> interfaceC7000t0, float f10) {
            interfaceC7000t0.setValue(new O1.f(f10));
        }

        private static final float invoke$lambda$14$lambda$4(InterfaceC7000t0<O1.f> interfaceC7000t0) {
            return interfaceC7000t0.getValue().f14397a;
        }

        private static final void invoke$lambda$14$lambda$5(InterfaceC7000t0<O1.f> interfaceC7000t0, float f10) {
            interfaceC7000t0.setValue(new O1.f(f10));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$14$lambda$7$lambda$6(InterfaceC7000t0 interfaceC7000t0, float f10) {
            invoke$lambda$14$lambda$2(interfaceC7000t0, f10);
            return Unit.f62964a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$14$lambda$9$lambda$8(InterfaceC7000t0 interfaceC7000t0, float f10) {
            invoke$lambda$14$lambda$5(interfaceC7000t0, f10);
            return Unit.f62964a;
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            invoke(interfaceC6988n, num.intValue());
            return Unit.f62964a;
        }

        public final void invoke(InterfaceC6988n interfaceC6988n, int i10) {
            final InterfaceC7000t0 interfaceC7000t0;
            final InterfaceC7000t0 interfaceC7000t1;
            if ((i10 & 3) == 2 && interfaceC6988n.j()) {
                interfaceC6988n.I();
                return;
            }
            final long jB = k0.b(ServiceProductViewKt.ImageSizeTester$lambda$23(this.$width$delegate), ServiceProductViewKt.ImageSizeTester$lambda$26(this.$height$delegate));
            O0.i.a aVar = O0.i.a.f14365a;
            O0.i iVarA = K.E.a(1, C2558y.f23308f, C2062f1.o(jB, aVar), a0.f23213a);
            final PageViewContents.DisplayPage.ServiceProduct.Artwork artwork = this.$artwork;
            final InterfaceC7000t0<Float> interfaceC7000t2 = this.$boxAspectRatio$delegate;
            C2093u.a(iVarA, null, H0.i.c(338175926, true, new p308oi.q<InterfaceC2095v, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.pageview.sheets.ServiceProductViewKt.ImageSizeTester.2.1
                @Override // p308oi.q
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2095v interfaceC2095v, InterfaceC6988n interfaceC6988n2, Integer num) {
                    invoke(interfaceC2095v, interfaceC6988n2, num.intValue());
                    return Unit.f62964a;
                }

                public final void invoke(InterfaceC2095v BoxWithConstraints, InterfaceC6988n interfaceC6988n2, int i11) {
                    kotlin.jvm.internal.l.g(BoxWithConstraints, "$this$BoxWithConstraints");
                    if ((i11 & 6) == 0) {
                        i11 |= interfaceC6988n2.O(BoxWithConstraints) ? 4 : 2;
                    }
                    if ((i11 & 19) == 18 && interfaceC6988n2.j()) {
                        interfaceC6988n2.I();
                    } else {
                        ServiceProductViewKt.m382ArtworkViewUBP6k7g(jB, artwork, interfaceC6988n2, 0);
                        ServiceProductViewKt.ImageSizeTester$lambda$30(interfaceC7000t2, BoxWithConstraints.d() / BoxWithConstraints.e());
                    }
                }
            }, interfaceC6988n), interfaceC6988n, 3072, 6);
            O0.i iVarD = C2062f1.d(aVar, 1.0f);
            C2057e.b bVar = C2057e.f18734d;
            float f10 = this.$fullWidth;
            float f11 = this.$scaledHeight;
            final InterfaceC7000t0<O1.f> interfaceC7000t3 = this.$width$delegate;
            final InterfaceC7000t0<O1.f> interfaceC7000t4 = this.$height$delegate;
            InterfaceC7000t0<Float> interfaceC7000t5 = this.$boxAspectRatio$delegate;
            O0.e.a aVar2 = O0.c.a.f14350m;
            C2103z c2103zA = C2099x.a(bVar, aVar2, interfaceC6988n, 6);
            int iHashCode = Long.hashCode(interfaceC6988n.m());
            J0 j0Q = interfaceC6988n.q();
            O0.i iVarC = O0.h.c(iVarD, interfaceC6988n);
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
            InterfaceC5563g.a.b bVar2 = InterfaceC5563g.a.f66772g;
            H1.a(interfaceC6988n, numValueOf, bVar2);
            InterfaceC5563g.a.C0784a c0784a = InterfaceC5563g.a.f66773h;
            H1.b(interfaceC6988n, c0784a);
            InterfaceC5563g.a.d dVar = InterfaceC5563g.a.f66769d;
            H1.c(iVarC, dVar, interfaceC6988n);
            interfaceC6988n.P(1849434622);
            Object objA = interfaceC6988n.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                objA = C4.f.h(new O1.f(ServiceProductViewKt.ImageSizeTester$lambda$23(interfaceC7000t3)));
                interfaceC6988n.t(objA);
            }
            final InterfaceC7000t0 interfaceC7000t6 = (InterfaceC7000t0) objA;
            Object objC = A.b.c(interfaceC6988n, 1849434622);
            if (objC == c0912a) {
                objC = C4.f.h(new O1.f(ServiceProductViewKt.ImageSizeTester$lambda$26(interfaceC7000t4)));
                interfaceC6988n.t(objC);
            }
            InterfaceC7000t0 interfaceC7000t7 = (InterfaceC7000t0) objC;
            interfaceC6988n.J();
            float fInvoke$lambda$14$lambda$1 = invoke$lambda$14$lambda$1(interfaceC7000t6);
            p425ui.a aVar4 = new p425ui.a(0.0f, f10);
            interfaceC6988n.P(5004770);
            Object objA2 = interfaceC6988n.A();
            if (objA2 == c0912a) {
                objA2 = new p308oi.l() { // from class: com.apple.mediaservices.amsuikit.pageview.sheets.D
                    @Override // p308oi.l
                    public final Object invoke(Object obj) {
                        return ServiceProductViewKt.AnonymousClass2.invoke$lambda$14$lambda$7$lambda$6(interfaceC7000t6, ((Float) obj).floatValue());
                    }
                };
                interfaceC6988n.t(objA2);
            }
            interfaceC6988n.J();
            ServiceProductViewKt.TestSlider("width", fInvoke$lambda$14$lambda$1, aVar4, (p308oi.l) objA2, interfaceC6988n, 3078);
            float fInvoke$lambda$14$lambda$4 = invoke$lambda$14$lambda$4(interfaceC7000t7);
            p425ui.a aVar5 = new p425ui.a(0.0f, f11);
            interfaceC6988n.P(5004770);
            Object objA3 = interfaceC6988n.A();
            if (objA3 == c0912a) {
                interfaceC7000t0 = interfaceC7000t7;
                objA3 = new p308oi.l() { // from class: com.apple.mediaservices.amsuikit.pageview.sheets.E
                    @Override // p308oi.l
                    public final Object invoke(Object obj) {
                        return ServiceProductViewKt.AnonymousClass2.invoke$lambda$14$lambda$9$lambda$8(interfaceC7000t0, ((Float) obj).floatValue());
                    }
                };
                interfaceC6988n.t(objA3);
            } else {
                interfaceC7000t0 = interfaceC7000t7;
            }
            interfaceC6988n.J();
            ServiceProductViewKt.TestSlider("height", fInvoke$lambda$14$lambda$4, aVar5, (p308oi.l) objA3, interfaceC6988n, 3078);
            C2047a1 c2047a1A = Y0.a(C2057e.f18731a, O0.c.a.f14348j, interfaceC6988n, 0);
            int iHashCode2 = Long.hashCode(interfaceC6988n.m());
            J0 j0Q2 = interfaceC6988n.q();
            O0.i iVarC2 = O0.h.c(aVar, interfaceC6988n);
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
            H1.c(c2047a1A, cVar, interfaceC6988n);
            H1.c(j0Q2, eVar, interfaceC6988n);
            F9.k.e(iHashCode2, interfaceC6988n, bVar2, interfaceC6988n, c0784a);
            H1.c(iVarC2, dVar, interfaceC6988n);
            interfaceC6988n.P(-1224400529);
            Object objA4 = interfaceC6988n.A();
            if (objA4 == c0912a) {
                interfaceC7000t1 = interfaceC7000t6;
                objA4 = new p308oi.a() { // from class: com.apple.mediaservices.amsuikit.pageview.sheets.F
                    @Override // p308oi.a
                    public final Object invoke() {
                        return ServiceProductViewKt.AnonymousClass2.invoke$lambda$14$lambda$13$lambda$11$lambda$10(interfaceC7000t1, interfaceC7000t3, interfaceC7000t0, interfaceC7000t4);
                    }
                };
                interfaceC6988n.t(objA4);
            } else {
                interfaceC7000t1 = interfaceC7000t6;
            }
            interfaceC6988n.J();
            InterfaceC7000t0 interfaceC7000t8 = interfaceC7000t1;
            InterfaceC7000t0 interfaceC7000t9 = interfaceC7000t0;
            p446w0.L.a((p308oi.a) objA4, null, false, null, null, null, null, null, null, ComposableSingletons$ServiceProductViewKt.INSTANCE.getLambda$2085340354$AMSUIKit_release(), interfaceC6988n, 805306374, 510);
            C2103z c2103zA2 = C2099x.a(C2057e.f18733c, aVar2, interfaceC6988n, 0);
            int iHashCode3 = Long.hashCode(interfaceC6988n.m());
            J0 j0Q3 = interfaceC6988n.q();
            O0.i iVarC3 = O0.h.c(aVar, interfaceC6988n);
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
            H1.c(j0Q3, eVar, interfaceC6988n);
            F9.k.e(iHashCode3, interfaceC6988n, bVar2, interfaceC6988n, c0784a);
            H1.c(iVarC3, dVar, interfaceC6988n);
            S5.b("aspect ratio: " + (invoke$lambda$14$lambda$1(interfaceC7000t8) / invoke$lambda$14$lambda$4(interfaceC7000t9)), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC6988n, 0, 0, 262142);
            S5.b("box aspect ratio: " + ServiceProductViewKt.ImageSizeTester$lambda$29(interfaceC7000t5), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC6988n, 0, 0, 262142);
            interfaceC6988n.u();
            interfaceC6988n.u();
            interfaceC6988n.u();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ArtworkView-UBP6k7g, reason: not valid java name */
    public static final void m382ArtworkViewUBP6k7g(final long j10, final PageViewContents.DisplayPage.ServiceProduct.Artwork artwork, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        C6994q c6994qI = interfaceC6988n.i(-45093031);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.f(j10) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.C(artwork) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && c6994qI.j()) {
            c6994qI.I();
        } else {
            Expected<Pair<URL, O1.h>> expectedM384getArtworkToDisplayNXuqAC8 = m384getArtworkToDisplayNXuqAC8(artwork, j10, c6994qI, ((i11 << 3) & 112) | ((i11 >> 3) & 14));
            if (!(expectedM384getArtworkToDisplayNXuqAC8 instanceof Expected.Success)) {
                if (!(expectedM384getArtworkToDisplayNXuqAC8 instanceof Expected.Failure)) {
                    throw new p020ai.n();
                }
                ((Expected.Failure) expectedM384getArtworkToDisplayNXuqAC8).getException();
                S0 s0A0 = c6994qI.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p308oi.p() { // from class: com.apple.mediaservices.amsuikit.pageview.sheets.y
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            int iIntValue = ((Integer) obj2).intValue();
                            PageViewContents.DisplayPage.ServiceProduct.Artwork artwork2 = artwork;
                            int i12 = i10;
                            return ServiceProductViewKt.ArtworkView_UBP6k7g$lambda$14$lambda$13(j10, artwork2, i12, (InterfaceC6988n) obj, iIntValue);
                        }
                    };
                    return;
                }
                return;
            }
            Pair pair = (Pair) ((Expected.Success) expectedM384getArtworkToDisplayNXuqAC8).getValue();
            URL url = (URL) pair.component1();
            long j11 = ((O1.h) pair.component2()).f14399a;
            O0.i.a aVar = O0.i.a.f14365a;
            O0.i iVarO = C2062f1.o(j11, aVar);
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14339a, false);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            O0.i iVarC = O0.h.c(iVarO, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar2 = InterfaceC5563g.a.f66767b;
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
            Context context = (Context) c6994qI.y(AndroidCompositionLocals_androidKt.f29972b);
            X5.g.a aVar3 = new X5.g.a(context);
            aVar3.f25808f = new D1.v(8);
            X5.n nVarA = aVar3.a();
            i6.g.a aVar4 = new i6.g.a(context);
            aVar4.f59616c = url.toString();
            aVar4.b(true);
            Y5.a.b(aVar4.a(), null, nVarA, C2062f1.d(aVar, 1.0f), null, null, null, null, c6994qI, 3120, 0, 8176);
            c6994qI.Y(true);
        }
        S0 s0A1 = c6994qI.a0();
        if (s0A1 != null) {
            s0A1.f85921d = new p308oi.p() { // from class: com.apple.mediaservices.amsuikit.pageview.sheets.z
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    PageViewContents.DisplayPage.ServiceProduct.Artwork artwork2 = artwork;
                    int i12 = i10;
                    return ServiceProductViewKt.ArtworkView_UBP6k7g$lambda$16(j10, artwork2, i12, (InterfaceC6988n) obj, iIntValue);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ArtworkView_UBP6k7g$lambda$14$lambda$13(long j10, PageViewContents.DisplayPage.ServiceProduct.Artwork artwork, int i10, InterfaceC6988n interfaceC6988n, int i11) {
        m382ArtworkViewUBP6k7g(j10, artwork, interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(i10 | 1));
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ArtworkView_UBP6k7g$lambda$16(long j10, PageViewContents.DisplayPage.ServiceProduct.Artwork artwork, int i10, InterfaceC6988n interfaceC6988n, int i11) {
        m382ArtworkViewUBP6k7g(j10, artwork, interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(i10 | 1));
        return Unit.f62964a;
    }

    public static final void ImageSizeTester(InterfaceC6988n interfaceC6988n, final int i10) {
        C6994q c6994qI = interfaceC6988n.i(1582241296);
        if (i10 == 0 && c6994qI.j()) {
            c6994qI.I();
        } else {
            AMSKit.INSTANCE.init();
            gk.z zVar = new gk.z();
            zVar.b(gk.m.b(3240), "height");
            E1.M.q(zVar, "url", "https://isq11.mzstatic.com/image/thumb/9e-d0ML6exn89iw2qBKkfQ/{w}x{h}{c}.{f}");
            zVar.b(gk.m.b(1296), "width");
            gk.y yVarA = zVar.a();
            AMSAnyMap.Companion companion = AMSAnyMap.INSTANCE;
            AMSAnyMap orThrow = companion.fromJson(yVarA.toString()).getOrThrow();
            gk.z zVar2 = new gk.z();
            zVar2.b(gk.m.b(3636), "height");
            E1.M.q(zVar2, "url", "https://isq11.mzstatic.com/image/thumb/-0NguZBjaMNv0SbkI-GocQ/{w}x{h}{c}.{f}");
            zVar2.b(gk.m.b(Integer.valueOf(BR.hideDescription)), "width");
            AMSAnyMap orThrow2 = companion.fromJson(zVar2.a().toString()).getOrThrow();
            MediaArtwork.Companion companion2 = MediaArtwork.INSTANCE;
            PageViewContents.DisplayPage.ServiceProduct.Artwork artwork = new PageViewContents.DisplayPage.ServiceProduct.Artwork(companion2.make(orThrow2).getOrThrow(), companion2.make(orThrow).getOrThrow());
            c6994qI.P(115499275);
            O1.c cVar = (O1.c) c6994qI.y(C5675o0.f67966h);
            r1 r1Var = (r1) c6994qI.y(C5675o0.f67977t);
            Pair pair = new Pair(new O1.f(cVar.q1((int) (r1Var.a() & 4294967295L))), new O1.f(cVar.q1((int) (r1Var.a() >> 32))));
            c6994qI.Y(false);
            float f10 = ((O1.f) pair.component1()).f14397a;
            float f11 = ((O1.f) pair.component2()).f14397a;
            float f12 = f10 * ARTWORK_HEIGHT_FRACTION;
            c6994qI.P(1849434622);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                objA = C4.f.h(new O1.f(500));
                c6994qI.t(objA);
            }
            InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) objA;
            Object objD = J3.C.d(1849434622, c6994qI, false);
            if (objD == c0912a) {
                objD = C4.f.h(new O1.f(f12));
                c6994qI.t(objD);
            }
            InterfaceC7000t0 interfaceC7000t1 = (InterfaceC7000t0) objD;
            Object objD2 = J3.C.d(1849434622, c6994qI, false);
            if (objD2 == c0912a) {
                objD2 = C4.f.h(Float.valueOf(ImageSizeTester$lambda$23(interfaceC7000t0) / ImageSizeTester$lambda$26(interfaceC7000t1)));
                c6994qI.t(objD2);
            }
            c6994qI.Y(false);
            AMSUIKitThemeKt.AMSUIKitTheme(false, false, null, null, null, null, null, H0.i.c(1610156492, true, new AnonymousClass2(interfaceC7000t0, interfaceC7000t1, artwork, (InterfaceC7000t0) objD2, f11, f12), c6994qI), c6994qI, 12582912, 127);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: com.apple.mediaservices.amsuikit.pageview.sheets.w
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    return ServiceProductViewKt.ImageSizeTester$lambda$31(i10, (InterfaceC6988n) obj, iIntValue);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float ImageSizeTester$lambda$23(InterfaceC7000t0<O1.f> interfaceC7000t0) {
        return interfaceC7000t0.getValue().f14397a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ImageSizeTester$lambda$24(InterfaceC7000t0<O1.f> interfaceC7000t0, float f10) {
        interfaceC7000t0.setValue(new O1.f(f10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float ImageSizeTester$lambda$26(InterfaceC7000t0<O1.f> interfaceC7000t0) {
        return interfaceC7000t0.getValue().f14397a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ImageSizeTester$lambda$27(InterfaceC7000t0<O1.f> interfaceC7000t0, float f10) {
        interfaceC7000t0.setValue(new O1.f(f10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float ImageSizeTester$lambda$29(InterfaceC7000t0<Float> interfaceC7000t0) {
        return interfaceC7000t0.getValue().floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ImageSizeTester$lambda$30(InterfaceC7000t0<Float> interfaceC7000t0, float f10) {
        interfaceC7000t0.setValue(Float.valueOf(f10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ImageSizeTester$lambda$31(int i10, InterfaceC6988n interfaceC6988n, int i11) {
        ImageSizeTester(interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(i10 | 1));
        return Unit.f62964a;
    }

    public static final void ServiceProductView(final PageViewContents.DisplayPage.ServiceProduct serviceProduct, final PageViewState state, final p308oi.l<? super PageViewContents.DisplayPage.ServiceProduct.Action.Transacting, PageViewFinanceHandler.Factory> makeHandlerFactory, final p308oi.l<? super String, Unit> onNavigate, final p308oi.a<Unit> onDismissRequest, final p308oi.l<? super PageViewResult, Unit> onComplete, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        C6994q c6994q;
        kotlin.jvm.internal.l.g(serviceProduct, "serviceProduct");
        kotlin.jvm.internal.l.g(state, "state");
        kotlin.jvm.internal.l.g(makeHandlerFactory, "makeHandlerFactory");
        kotlin.jvm.internal.l.g(onNavigate, "onNavigate");
        kotlin.jvm.internal.l.g(onDismissRequest, "onDismissRequest");
        kotlin.jvm.internal.l.g(onComplete, "onComplete");
        C6994q c6994qI = interfaceC6988n.i(-50000910);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.C(serviceProduct) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.C(state) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.C(makeHandlerFactory) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c6994qI.C(onNavigate) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c6994qI.C(onDismissRequest) ? com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK : com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i10) == 0) {
            i11 |= c6994qI.C(onComplete) ? 131072 : com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((74899 & i11) == 74898 && c6994qI.j()) {
            c6994qI.I();
            c6994q = c6994qI;
        } else {
            int i12 = i11;
            InterfaceC7000t0<Boolean> didAppear = serviceProduct.getDidAppear();
            AMSAnyMap pageMetricsOverlay = serviceProduct.getPageMetricsOverlay();
            c6994qI.P(1849434622);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                objA = new I.J0(8);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            PageEventMetricsHandlerKt.PageEventMetricsHandler(state, didAppear, pageMetricsOverlay, (p308oi.l) objA, c6994qI, ((i12 >> 3) & 14) | 3072, 0);
            c6994q = c6994qI;
            Object objA2 = c6994q.A();
            if (objA2 == c0912a) {
                S s10 = V.f85954a;
                objA2 = B0.f(c6994q.p(), c6994q);
            }
            final Nj.G g10 = (Nj.G) objA2;
            c6994q.P(-1224400529);
            boolean zC = c6994q.C(serviceProduct) | c6994q.C(state) | ((i12 & 7168) == 2048) | c6994q.C(g10) | ((i12 & 896) == 256) | ((458752 & i12) == 131072);
            Object objA3 = c6994q.A();
            if (zC || objA3 == c0912a) {
                p308oi.l lVar = new p308oi.l() { // from class: com.apple.mediaservices.amsuikit.pageview.sheets.A
                    @Override // p308oi.l
                    public final Object invoke(Object obj) {
                        PageViewContents.DisplayPage.ServiceProduct serviceProduct2 = serviceProduct;
                        PageViewState pageViewState = state;
                        p308oi.l lVar2 = onNavigate;
                        p308oi.l lVar3 = makeHandlerFactory;
                        return ServiceProductViewKt.ServiceProductView$lambda$4$lambda$3(serviceProduct2, pageViewState, lVar2, g10, lVar3, onComplete, (PageViewContents.DisplayPage.ServiceProduct.Action) obj);
                    }
                };
                c6994q.t(lVar);
                objA3 = lVar;
            }
            c6994q.Y(false);
            ServiceProductView(serviceProduct, onDismissRequest, (p308oi.l) objA3, c6994q, (i12 & 14) | ((i12 >> 9) & 112));
        }
        S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: com.apple.mediaservices.amsuikit.pageview.sheets.B
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    return ServiceProductViewKt.ServiceProductView$lambda$5(serviceProduct, state, makeHandlerFactory, onNavigate, onDismissRequest, onComplete, i10, (InterfaceC6988n) obj, iIntValue);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ServiceProductView$lambda$1$lambda$0(gk.z PageEventMetricsHandler) {
        kotlin.jvm.internal.l.g(PageEventMetricsHandler, "$this$PageEventMetricsHandler");
        E1.M.q(PageEventMetricsHandler, MetricsEventKeys.INSTANCE.getPageType(), "Upsell");
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit ServiceProductView$lambda$4$lambda$3(PageViewContents.DisplayPage.ServiceProduct serviceProduct, PageViewState pageViewState, p308oi.l lVar, Nj.G g10, p308oi.l lVar2, p308oi.l lVar3, PageViewContents.DisplayPage.ServiceProduct.Action action) {
        kotlin.jvm.internal.l.g(action, "action");
        if (serviceProduct.getLoadingAction().getValue() != null) {
            return Unit.f62964a;
        }
        action.getMetricsActionType();
        pageViewState.handleClickMetricsEvent$AMSUIKit_release(action.getClickMetricsOverlay(), new C2064g0(action, 5));
        if (action instanceof PageViewContents.DisplayPage.ServiceProduct.Action.Link) {
            lVar.invoke(((PageViewContents.DisplayPage.ServiceProduct.Action.Link) action).getUrl());
        } else {
            if (!(action instanceof PageViewContents.DisplayPage.ServiceProduct.Action.Transacting)) {
                throw new p020ai.n();
            }
            serviceProduct.getLoadingAction().setValue(action);
            C1699g.c(g10, null, null, new ServiceProductViewKt$ServiceProductView$2$1$2(pageViewState, action, lVar2, lVar3, serviceProduct, null), 3);
        }
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ServiceProductView$lambda$4$lambda$3$lambda$2(PageViewContents.DisplayPage.ServiceProduct.Action action, gk.z handleClickMetricsEvent) {
        kotlin.jvm.internal.l.g(handleClickMetricsEvent, "$this$handleClickMetricsEvent");
        MetricsEventKeys metricsEventKeys = MetricsEventKeys.INSTANCE;
        E1.M.q(handleClickMetricsEvent, metricsEventKeys.getActionType(), action.getMetricsActionType());
        E1.M.q(handleClickMetricsEvent, metricsEventKeys.getTargetType(), com.apple.android.music.metrics.b.ACTION_CONTEXT_BUTTON);
        E1.M.q(handleClickMetricsEvent, metricsEventKeys.getPageType(), "Upsell");
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ServiceProductView$lambda$5(PageViewContents.DisplayPage.ServiceProduct serviceProduct, PageViewState pageViewState, p308oi.l lVar, p308oi.l lVar2, p308oi.a aVar, p308oi.l lVar3, int i10, InterfaceC6988n interfaceC6988n, int i11) {
        ServiceProductView(serviceProduct, pageViewState, lVar, lVar2, aVar, lVar3, interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(i10 | 1));
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ServiceProductView$lambda$8$lambda$7$lambda$6(p308oi.a aVar) {
        aVar.invoke();
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ServiceProductView$lambda$9(PageViewContents.DisplayPage.ServiceProduct serviceProduct, p308oi.a aVar, p308oi.l lVar, int i10, InterfaceC6988n interfaceC6988n, int i11) {
        ServiceProductView(serviceProduct, aVar, lVar, interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(i10 | 1));
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TestSlider(final String str, final float f10, final p425ui.b<Float> bVar, final p308oi.l<? super Float, Unit> lVar, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        C6994q c6994qI = interfaceC6988n.i(841173563);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.O(str) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.d(f10) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.O(bVar) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c6994qI.C(lVar) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i11 & 1171) == 1170 && c6994qI.j()) {
            c6994qI.I();
        } else {
            O0.i.a aVar = O0.i.a.f14365a;
            O0.i iVarE = C2062f1.e(aVar, 1.0f);
            C2047a1 c2047a1A = Y0.a(C2057e.f18731a, O0.c.a.f14348j, c6994qI, 0);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            O0.i iVarC = O0.h.c(iVarE, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar2 = InterfaceC5563g.a.f66767b;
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
            S5.b(str + ' ' + f10, null, C2558y.f23308f, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c6994qI, BR.showDescription, 0, 262138);
            c6994qI = c6994qI;
            D4.b(f10, lVar, C2062f1.e(aVar, 1.0f), false, bVar, null, null, c6994qI, ((i11 >> 3) & 14) | BR.showDescription | ((i11 >> 6) & 112) | (57344 & (i11 << 6)));
            c6994qI.Y(true);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: com.apple.mediaservices.amsuikit.pageview.sheets.C
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    p308oi.l lVar2 = lVar;
                    int i12 = i10;
                    return ServiceProductViewKt.TestSlider$lambda$33(str, f10, bVar, lVar2, i12, (InterfaceC6988n) obj, iIntValue);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TestSlider$lambda$33(String str, float f10, p425ui.b bVar, p308oi.l lVar, int i10, InterfaceC6988n interfaceC6988n, int i11) {
        TestSlider(str, f10, bVar, lVar, interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(i10 | 1));
        return Unit.f62964a;
    }

    /* JADX INFO: renamed from: getArtworkToDisplay-NXuqAC8, reason: not valid java name */
    public static final Expected<Pair<URL, O1.h>> m384getArtworkToDisplayNXuqAC8(PageViewContents.DisplayPage.ServiceProduct.Artwork artwork, long j10, InterfaceC6988n interfaceC6988n, int i10) {
        ServiceProductViewKt$getArtworkToDisplay$ArtworkToDisplay serviceProductViewKt$getArtworkToDisplay$ArtworkToDisplay;
        Object objFailure;
        kotlin.jvm.internal.l.g(artwork, "artwork");
        interfaceC6988n.P(1023726701);
        O1.c cVar = (O1.c) interfaceC6988n.y(C5675o0.f67966h);
        interfaceC6988n.P(-1746271574);
        boolean zO = ((((i10 & 112) ^ 48) > 32 && interfaceC6988n.f(j10)) || (i10 & 48) == 32) | interfaceC6988n.O(artwork) | interfaceC6988n.O(cVar);
        Object objA = interfaceC6988n.A();
        if (zO || objA == InterfaceC6988n.a.f86081a) {
            float fC = O1.h.c(j10) / O1.h.b(j10);
            if (artwork.getTabletArtwork() == null || fC <= USE_PHONE_ARTWORK_ASPECT_RATIO_THRESHOLD) {
                serviceProductViewKt$getArtworkToDisplay$ArtworkToDisplay = new ServiceProductViewKt$getArtworkToDisplay$ArtworkToDisplay(artwork.getPhoneArtwork(), MediaArtwork.CropStyle.INSTANCE.m245getTahomaPhoneProductPagePE_aFsU(), j10, null);
            } else {
                if (fC < 1.7777778f) {
                    j10 = O1.h.a(0.0f, O1.h.c(j10) / 1.7777778f, 1, j10);
                }
                serviceProductViewKt$getArtworkToDisplay$ArtworkToDisplay = new ServiceProductViewKt$getArtworkToDisplay$ArtworkToDisplay(artwork.getTabletArtwork(), MediaArtwork.CropStyle.INSTANCE.m243getSpecificRectanglePE_aFsU(), j10, null);
            }
            Expected<URL> expectedM228getUrlCeUrY8 = serviceProductViewKt$getArtworkToDisplay$ArtworkToDisplay.getArtwork().m228getUrlCeUrY8(new MediaArtwork.Size(cVar.A1(O1.h.b(serviceProductViewKt$getArtworkToDisplay$ArtworkToDisplay.getSize())), cVar.A1(O1.h.c(serviceProductViewKt$getArtworkToDisplay$ArtworkToDisplay.getSize()))), serviceProductViewKt$getArtworkToDisplay$ArtworkToDisplay.getCropCode(), MediaArtwork.Format.INSTANCE.m255getPngIVk_4H0(), MediaArtwork.Quality.m257constructorimpl((byte) 100));
            if (expectedM228getUrlCeUrY8 instanceof Expected.Success) {
                objFailure = Expected.INSTANCE.success(new Pair((URL) ((Expected.Success) expectedM228getUrlCeUrY8).getValue(), new O1.h(serviceProductViewKt$getArtworkToDisplay$ArtworkToDisplay.getSize())));
            } else {
                if (!(expectedM228getUrlCeUrY8 instanceof Expected.Failure)) {
                    throw new p020ai.n();
                }
                objFailure = Expected.INSTANCE.failure(((Expected.Failure) expectedM228getUrlCeUrY8).getException());
            }
            objA = objFailure;
            interfaceC6988n.t(objA);
        }
        Expected<Pair<URL, O1.h>> expected = (Expected) objA;
        interfaceC6988n.J();
        interfaceC6988n.J();
        return expected;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object perform(PageViewState pageViewState, PageViewContents.DisplayPage.ServiceProduct.Action.Transacting transacting, p308oi.l<? super PageViewContents.DisplayPage.ServiceProduct.Action.Transacting, PageViewFinanceHandler.Factory> lVar, p308oi.l<? super PageViewResult, Unit> lVar2, Continuation<? super Unit> continuation) {
        if (transacting instanceof PageViewContents.DisplayPage.ServiceProduct.Action.Buy) {
            PageViewFinanceHandler.Factory factoryInvoke = lVar.invoke(transacting);
            PageViewContents.DisplayPage.ServiceProduct.Action.Buy buy = (PageViewContents.DisplayPage.ServiceProduct.Action.Buy) transacting;
            Object objBuy = BuyKt.buy(pageViewState, factoryInvoke, buy.getBuyParams(), buy.getExternalStoreDetail(), lVar2, continuation);
            return objBuy == p129fi.a.COROUTINE_SUSPENDED ? objBuy : Unit.f62964a;
        }
        if (!(transacting instanceof PageViewContents.DisplayPage.ServiceProduct.Action.ChannelLink)) {
            throw new p020ai.n();
        }
        PageViewFinanceHandler.Factory factoryInvoke2 = lVar.invoke(transacting);
        PageViewContents.DisplayPage.ServiceProduct.Action.ChannelLink channelLink = (PageViewContents.DisplayPage.ServiceProduct.Action.ChannelLink) transacting;
        Object objChannelLink = ChannelLinkKt.channelLink(pageViewState, factoryInvoke2, channelLink.getLinkParams(), channelLink.getProductCode(), lVar2, continuation);
        return objChannelLink == p129fi.a.COROUTINE_SUSPENDED ? objChannelLink : Unit.f62964a;
    }

    private static final void ServiceProductView(final PageViewContents.DisplayPage.ServiceProduct serviceProduct, final p308oi.a<Unit> aVar, final p308oi.l<? super PageViewContents.DisplayPage.ServiceProduct.Action, Unit> lVar, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        C6994q c6994qI = interfaceC6988n.i(-1549942019);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.C(serviceProduct) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.C(aVar) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.C(lVar) ? 256 : 128;
        }
        if ((i11 & BR.forceLyricsButtonEnabled) == 146 && c6994qI.j()) {
            c6994qI.I();
        } else {
            O0.i.a aVar2 = O0.i.a.f14365a;
            C2093u.a(C2062f1.d(C5651c1.a(aVar2, TAG), 1.0f), null, H0.i.c(466836839, true, new p308oi.q<InterfaceC2095v, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.pageview.sheets.ServiceProductViewKt.ServiceProductView.4

                /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.sheets.ServiceProductViewKt$ServiceProductView$4$1, reason: invalid class name */
                /* JADX INFO: compiled from: MusicApp */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass1 implements p308oi.p<InterfaceC6988n, Integer, Unit> {
                    final /* synthetic */ long $background;
                    final /* synthetic */ p308oi.l<PageViewContents.DisplayPage.ServiceProduct.Action, Unit> $onAction;
                    final /* synthetic */ PageViewContents.DisplayPage.ServiceProduct $serviceProduct;

                    /* JADX WARN: Multi-variable type inference failed */
                    public AnonymousClass1(long j10, PageViewContents.DisplayPage.ServiceProduct serviceProduct, p308oi.l<? super PageViewContents.DisplayPage.ServiceProduct.Action, Unit> lVar) {
                        this.$background = j10;
                        this.$serviceProduct = serviceProduct;
                        this.$onAction = lVar;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$5$lambda$1$lambda$0(p308oi.l lVar, PageViewContents.DisplayPage.ServiceProduct serviceProduct) {
                        lVar.invoke(serviceProduct.getAction());
                        return Unit.f62964a;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$5$lambda$4$lambda$3$lambda$2(p308oi.l lVar, PageViewContents.DisplayPage.ServiceProduct.Action action) {
                        lVar.invoke(action);
                        return Unit.f62964a;
                    }

                    @Override // p308oi.p
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
                        invoke(interfaceC6988n, num.intValue());
                        return Unit.f62964a;
                    }

                    public final void invoke(InterfaceC6988n interfaceC6988n, int i10) {
                        p308oi.l<PageViewContents.DisplayPage.ServiceProduct.Action, Unit> lVar;
                        O0.i.a aVar;
                        PageViewContents.DisplayPage.ServiceProduct serviceProduct;
                        float f10;
                        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
                        if ((i10 & 3) == 2 && interfaceC6988n2.j()) {
                            interfaceC6988n2.I();
                            return;
                        }
                        O0.e.a aVar2 = O0.c.a.f14351n;
                        O0.i.a aVar3 = O0.i.a.f14365a;
                        float f11 = 44;
                        float f12 = 8;
                        O0.i iVarI = O0.i(C1565w.b(C2062f1.e(aVar3, 1.0f), C2558y.b(this.$background, 0.9f), a0.f23213a), f11, f12, f11, 25);
                        PageViewContents.DisplayPage.ServiceProduct serviceProduct2 = this.$serviceProduct;
                        p308oi.l<PageViewContents.DisplayPage.ServiceProduct.Action, Unit> lVar2 = this.$onAction;
                        C2103z c2103zA = C2099x.a(C2057e.f18733c, aVar2, interfaceC6988n2, 48);
                        int iHashCode = Long.hashCode(interfaceC6988n2.m());
                        J0 j0Q = interfaceC6988n2.q();
                        O0.i iVarC = O0.h.c(iVarI, interfaceC6988n2);
                        InterfaceC5563g.f66765I.getClass();
                        o1.E.a aVar4 = InterfaceC5563g.a.f66767b;
                        if (interfaceC6988n2.k() == null) {
                            Nj.K.g();
                            throw null;
                        }
                        interfaceC6988n2.G();
                        if (interfaceC6988n2.g()) {
                            interfaceC6988n2.H(aVar4);
                        } else {
                            interfaceC6988n2.r();
                        }
                        H1.c(c2103zA, InterfaceC5563g.a.f66771f, interfaceC6988n2);
                        H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n2);
                        H1.a(interfaceC6988n2, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
                        H1.b(interfaceC6988n2, InterfaceC5563g.a.f66773h);
                        H1.c(iVarC, InterfaceC5563g.a.f66769d, interfaceC6988n2);
                        String disclaimer = serviceProduct2.getDisclaimer();
                        interfaceC6988n2.P(335502465);
                        if (disclaimer != null) {
                            AMSUIKitTheme aMSUIKitTheme = AMSUIKitTheme.INSTANCE;
                            serviceProduct = serviceProduct2;
                            aVar = aVar3;
                            f10 = f12;
                            lVar = lVar2;
                            S5.b(disclaimer, O0.j(C5651c1.a(aVar3, "disclaimer"), 0.0f, 0.0f, 0.0f, 18, 7), aMSUIKitTheme.getColorScheme(interfaceC6988n2, 6).getAppleColorScheme().m500getLabelSecondary0d7_KjU(), 0L, null, null, null, 0L, null, new K1.h(3), 0L, 0, false, 0, 0, null, aMSUIKitTheme.getTypography(interfaceC6988n2, 6).getCaption1(), interfaceC6988n, 48, 0, 130040);
                            interfaceC6988n2 = interfaceC6988n;
                        } else {
                            lVar = lVar2;
                            aVar = aVar3;
                            serviceProduct = serviceProduct2;
                            f10 = f12;
                        }
                        interfaceC6988n2.J();
                        PageViewContents.DisplayPage.ServiceProduct.Action.Transacting value = serviceProduct.getLoadingAction().getValue();
                        String label = serviceProduct.getAction().getLabel();
                        O0.i.a aVar5 = aVar;
                        O0.i iVarE = C2062f1.e(C5651c1.a(aVar5, "action-button"), 1.0f);
                        boolean z10 = value == null || value == serviceProduct.getAction();
                        ButtonLoadingState.Companion companion = ButtonLoadingState.INSTANCE;
                        ButtonLoadingState buttonLoadingStateFromBool$default = ButtonLoadingState.Companion.fromBool$default(companion, value == serviceProduct.getAction(), null, 2, null);
                        interfaceC6988n2.P(-1633490746);
                        final p308oi.l<PageViewContents.DisplayPage.ServiceProduct.Action, Unit> lVar3 = lVar;
                        final PageViewContents.DisplayPage.ServiceProduct serviceProduct3 = serviceProduct;
                        boolean zO = interfaceC6988n2.O(lVar3) | interfaceC6988n2.C(serviceProduct3);
                        Object objA = interfaceC6988n2.A();
                        InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
                        if (zO || objA == c0912a) {
                            objA = new p308oi.a() { // from class: com.apple.mediaservices.amsuikit.pageview.sheets.G
                                @Override // p308oi.a
                                public final Object invoke() {
                                    return ServiceProductViewKt.AnonymousClass4.AnonymousClass1.invoke$lambda$5$lambda$1$lambda$0(lVar3, serviceProduct3);
                                }
                            };
                            interfaceC6988n2.t(objA);
                        }
                        interfaceC6988n2.J();
                        LargeButtonKt.LargeButton(label, iVarE, null, z10, null, buttonLoadingStateFromBool$default, (p308oi.a) objA, interfaceC6988n2, 48, 20);
                        final PageViewContents.DisplayPage.ServiceProduct.Action secondaryAction = serviceProduct3.getSecondaryAction();
                        interfaceC6988n2.P(335537820);
                        if (secondaryAction != null) {
                            E1.M.c(C2062f1.f(aVar5, f10), interfaceC6988n2);
                            String label2 = secondaryAction.getLabel();
                            O0.i iVarE2 = C2062f1.e(C5651c1.a(aVar5, "secondary-action-button"), 1.0f);
                            ButtonStyle.Plain plain = ButtonStyle.Plain.INSTANCE;
                            boolean z11 = value == null || value == secondaryAction;
                            ButtonLoadingState buttonLoadingStateFromBool$default2 = ButtonLoadingState.Companion.fromBool$default(companion, value == secondaryAction, null, 2, null);
                            interfaceC6988n2.P(-1633490746);
                            boolean zO2 = interfaceC6988n2.O(lVar3) | interfaceC6988n2.C(secondaryAction);
                            Object objA2 = interfaceC6988n2.A();
                            if (zO2 || objA2 == c0912a) {
                                objA2 = new p308oi.a() { // from class: com.apple.mediaservices.amsuikit.pageview.sheets.H
                                    @Override // p308oi.a
                                    public final Object invoke() {
                                        return ServiceProductViewKt.AnonymousClass4.AnonymousClass1.invoke$lambda$5$lambda$4$lambda$3$lambda$2(lVar3, secondaryAction);
                                    }
                                };
                                interfaceC6988n2.t(objA2);
                            }
                            interfaceC6988n2.J();
                            LargeButtonKt.LargeButton(label2, iVarE2, null, z11, plain, buttonLoadingStateFromBool$default2, (p308oi.a) objA2, interfaceC6988n2, 24624, 4);
                        }
                        interfaceC6988n.J();
                        interfaceC6988n.u();
                    }
                }

                @Override // p308oi.q
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2095v interfaceC2095v, InterfaceC6988n interfaceC6988n2, Integer num) {
                    invoke(interfaceC2095v, interfaceC6988n2, num.intValue());
                    return Unit.f62964a;
                }

                public final void invoke(InterfaceC2095v BoxWithConstraints, InterfaceC6988n interfaceC6988n2, int i12) {
                    int i13;
                    kotlin.jvm.internal.l.g(BoxWithConstraints, "$this$BoxWithConstraints");
                    if ((i12 & 6) == 0) {
                        i13 = i12 | (interfaceC6988n2.O(BoxWithConstraints) ? 4 : 2);
                    } else {
                        i13 = i12;
                    }
                    if ((i13 & 19) == 18 && interfaceC6988n2.j()) {
                        interfaceC6988n2.I();
                        return;
                    }
                    final long jB = k0.b(BoxWithConstraints.d(), BoxWithConstraints.e() * ServiceProductViewKt.ARTWORK_HEIGHT_FRACTION);
                    final p1 p1VarB = i1.b(interfaceC6988n2);
                    final long jM504getSystemBackgroundSecondary0d7_KjU = AMSUIKitTheme.INSTANCE.getColorScheme(interfaceC6988n2, 6).getAppleColorScheme().m504getSystemBackgroundSecondary0d7_KjU();
                    H0.h hVarC = H0.i.c(83040834, true, new AnonymousClass1(jM504getSystemBackgroundSecondary0d7_KjU, serviceProduct, lVar), interfaceC6988n2);
                    final PageViewContents.DisplayPage.ServiceProduct serviceProduct2 = serviceProduct;
                    P3.a(null, null, hVarC, null, null, 0, 0L, 0L, null, H0.i.c(-1594888008, true, new p308oi.q<R0, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.pageview.sheets.ServiceProductViewKt.ServiceProductView.4.2
                        @Override // p308oi.q
                        public /* bridge */ /* synthetic */ Unit invoke(R0 r10, InterfaceC6988n interfaceC6988n3, Integer num) {
                            invoke(r10, interfaceC6988n3, num.intValue());
                            return Unit.f62964a;
                        }

                        public final void invoke(R0 padding, InterfaceC6988n interfaceC6988n3, int i14) {
                            int i15;
                            kotlin.jvm.internal.l.g(padding, "padding");
                            if ((i14 & 6) == 0) {
                                i15 = i14 | (interfaceC6988n3.O(padding) ? 4 : 2);
                            } else {
                                i15 = i14;
                            }
                            if ((i15 & 19) == 18 && interfaceC6988n3.j()) {
                                interfaceC6988n3.I();
                                return;
                            }
                            O0.i.a aVar3 = O0.i.a.f14365a;
                            O0.i iVarE = O0.e(i1.c(C1565w.b(C2062f1.d(aVar3, 1.0f), jM504getSystemBackgroundSecondary0d7_KjU, a0.f23213a), p1VarB, true, true), padding);
                            long j10 = jB;
                            PageViewContents.DisplayPage.ServiceProduct serviceProduct3 = serviceProduct2;
                            C2057e.l lVar2 = C2057e.f18733c;
                            O0.e.a aVar4 = O0.c.a.f14350m;
                            C2103z c2103zA = C2099x.a(lVar2, aVar4, interfaceC6988n3, 0);
                            int iHashCode = Long.hashCode(interfaceC6988n3.m());
                            J0 j0Q = interfaceC6988n3.q();
                            O0.i iVarC = O0.h.c(iVarE, interfaceC6988n3);
                            InterfaceC5563g.f66765I.getClass();
                            o1.E.a aVar5 = InterfaceC5563g.a.f66767b;
                            if (interfaceC6988n3.k() == null) {
                                Nj.K.g();
                                throw null;
                            }
                            interfaceC6988n3.G();
                            if (interfaceC6988n3.g()) {
                                interfaceC6988n3.H(aVar5);
                            } else {
                                interfaceC6988n3.r();
                            }
                            InterfaceC5563g.a.c cVar = InterfaceC5563g.a.f66771f;
                            H1.c(c2103zA, cVar, interfaceC6988n3);
                            InterfaceC5563g.a.e eVar = InterfaceC5563g.a.f66770e;
                            H1.c(j0Q, eVar, interfaceC6988n3);
                            Integer numValueOf = Integer.valueOf(iHashCode);
                            InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
                            H1.a(interfaceC6988n3, numValueOf, bVar);
                            InterfaceC5563g.a.C0784a c0784a = InterfaceC5563g.a.f66773h;
                            H1.b(interfaceC6988n3, c0784a);
                            InterfaceC5563g.a.d dVar = InterfaceC5563g.a.f66769d;
                            H1.c(iVarC, dVar, interfaceC6988n3);
                            ServiceProductViewKt.m382ArtworkViewUBP6k7g(j10, serviceProduct3.getArtwork(), interfaceC6988n3, 0);
                            float f10 = 44;
                            float f11 = 15;
                            O0.i iVarI = O0.i(aVar3, f10, f11, f10, 16);
                            C2103z c2103zA2 = C2099x.a(lVar2, aVar4, interfaceC6988n3, 0);
                            int iHashCode2 = Long.hashCode(interfaceC6988n3.m());
                            J0 j0Q2 = interfaceC6988n3.q();
                            O0.i iVarC2 = O0.h.c(iVarI, interfaceC6988n3);
                            if (interfaceC6988n3.k() == null) {
                                Nj.K.g();
                                throw null;
                            }
                            interfaceC6988n3.G();
                            if (interfaceC6988n3.g()) {
                                interfaceC6988n3.H(aVar5);
                            } else {
                                interfaceC6988n3.r();
                            }
                            H1.c(c2103zA2, cVar, interfaceC6988n3);
                            H1.c(j0Q2, eVar, interfaceC6988n3);
                            F9.k.e(iHashCode2, interfaceC6988n3, bVar, interfaceC6988n3, c0784a);
                            H1.c(iVarC2, dVar, interfaceC6988n3);
                            String title = serviceProduct3.getTitle();
                            AMSUIKitTheme aMSUIKitTheme = AMSUIKitTheme.INSTANCE;
                            AutoSizeTextKt.m419AutoSizeTextXh_q3k0(title, aMSUIKitTheme.getTypography(interfaceC6988n3, 6).getLargeTitleEmph(), 0.77f, 2, C2062f1.e(aVar3, 1.0f), new K1.h(3), aMSUIKitTheme.getColorScheme(interfaceC6988n3, 6).getAppleColorScheme().m498getLabelPrimary0d7_KjU(), interfaceC6988n3, 28032, 0);
                            String subtitle = serviceProduct3.getSubtitle();
                            interfaceC6988n3.P(-869692775);
                            if (subtitle != null) {
                                E1.M.c(C2062f1.f(aVar3, f11), interfaceC6988n3);
                                S5.b(subtitle, C2062f1.e(C5651c1.a(aVar3, "subtitle"), 1.0f), aMSUIKitTheme.getColorScheme(interfaceC6988n3, 6).getAppleColorScheme().m498getLabelPrimary0d7_KjU(), 0L, null, null, null, 0L, null, new K1.h(3), 0L, 0, false, 0, 0, null, aMSUIKitTheme.getTypography(interfaceC6988n3, 6).getBody(), interfaceC6988n3, 48, 0, 130040);
                            }
                            interfaceC6988n3.J();
                            interfaceC6988n3.u();
                            interfaceC6988n3.u();
                        }
                    }, interfaceC6988n2), interfaceC6988n2, 805306752, 507);
                }
            }, c6994qI), c6994qI, 3078, 6);
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14339a, false);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            O0.i iVarC = O0.h.c(aVar2, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar3 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar3);
            } else {
                c6994qI.r();
            }
            H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            long jM459getWhite0d7_KjU = AMSUIKitTheme.INSTANCE.getColorScheme(c6994qI, 6).m459getWhite0d7_KjU();
            c6994qI.P(5004770);
            boolean z10 = (i11 & 112) == 32;
            Object objA = c6994qI.A();
            if (z10 || objA == InterfaceC6988n.a.f86081a) {
                objA = new C2326z(1, aVar);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            ModalTopBarKt.m426ModalTopBar3JVO9M(jM459getWhite0d7_KjU, (p308oi.a) objA, c6994qI, 0, 0);
            c6994qI.Y(true);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: com.apple.mediaservices.amsuikit.pageview.sheets.x
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    p308oi.l lVar2 = lVar;
                    int i12 = i10;
                    return ServiceProductViewKt.ServiceProductView$lambda$9(serviceProduct, aVar, lVar2, i12, (InterfaceC6988n) obj, iIntValue);
                }
            };
        }
    }
}
