package com.apple.mediaservices.amsuikit.p588ui.components;

import ai.C8537n;
import bi.C10076o;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.playback.model.GetTracksResponseConstants;
import com.apple.android.music.player.C13597H;
import com.apple.applemediaservices.onboardingkit.C15696e;
import com.apple.mediaservices.amsuikit.p588ui.theme.AMSUIKitTheme;
import com.apple.mediaservices.amsuikit.p588ui.theme.AMSUIKitThemeKt;
import com.google.android.exoplayer2.C16311C;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p048C4.C0558f;
import p089E1.C0953M;
import p151H0.C1852h;
import p151H0.C1853i;
import p192J0.C2434b;
import p212K.C3018i1;
import p212K.C3058w;
import p234L0.C3411d;
import p292Nj.C4060K;
import p294O0.C4276e;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p295O1.InterfaceC4289c;
import p363R6.C5033b;
import p377S.C5559T0;
import p377S.C5569Y0;
import p377S.C5574a1;
import p377S.C5584e;
import p377S.C5589f1;
import p377S.C5605l;
import p377S.C5641x;
import p377S.C5647z;
import p377S.InterfaceC5577b1;
import p389Sb.C5892K;
import p438V0.C6981a0;
import p539a0.C8364g;
import p539a0.C8365h;
import p757m1.C20534n0;
import p757m1.InterfaceC20458A;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p808p1.C21436c1;
import p808p1.C21471o0;
import p920w0.C23871B;
import p920w0.C23941L;
import p920w0.C23995S5;
import p920w0.C24199t5;
import p920w0.C24218w3;
import p984z0.C25506A0;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25617r0;
import p984z0.InterfaceC25623t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u00004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\u001aY\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001aO\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0003¢\u0006\u0004\b\u000e\u0010\u0012\u001a3\u0010\u0016\u001a\u00020\f2\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\f0\u0014H\u0003¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u000f\u0010\u0018\u001a\u00020\fH\u0003¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u000f\u0010\u001a\u001a\u00020\fH\u0003¢\u0006\u0004\b\u001a\u0010\u0019\u001a\u000f\u0010\u001b\u001a\u00020\fH\u0003¢\u0006\u0004\b\u001b\u0010\u0019¨\u0006\u001d²\u0006\u000e\u0010\u001c\u001a\u00020\u00058\n@\nX\u008a\u008e\u0002"}, m26487d2 = {"", MimeTypes.BASE_TYPE_TEXT, "LO0/i;", "modifier", "subline", "", "enabled", "Lcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle;", "buttonStyle", "Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;", "isLoading", "Lkotlin/Function0;", "", "onClick", "LargeButton", "(Ljava/lang/String;LO0/i;Ljava/lang/String;ZLcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle;Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;Loi/a;Lz0/n;II)V", "hasSubline", GetTracksResponseConstants.RESPONSE_KEY_CONTENT, "(ZLO0/i;ZLcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle;Loi/a;Loi/p;Lz0/n;II)V", "header", "Lkotlin/Function1;", "block", "ForAllButtonStyles", "(Loi/p;Loi/q;Lz0/n;II)V", "LargeButtonPreview", "(Lz0/n;I)V", "LargeButtonDisabledPreview", "LargeButtonLoadingPreview", "withSubText", "AMSUIKit_release"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class LargeButtonKt {

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt$LargeButton$2 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class C162322 implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {
        final /* synthetic */ InterfaceC21238q<InterfaceC4280i, InterfaceC25604n, Integer, Unit> $buttonContent;
        final /* synthetic */ ButtonStyle $buttonStyle;
        final /* synthetic */ ButtonLoadingState $isLoading;

        /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt$LargeButton$2$WhenMappings */
        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[ButtonLoadingState.values().length];
                try {
                    iArr[ButtonLoadingState.NotLoading.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[ButtonLoadingState.Loading.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[ButtonLoadingState.LoadingInLine.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public C162322(ButtonLoadingState buttonLoadingState, InterfaceC21238q<? super InterfaceC4280i, ? super InterfaceC25604n, ? super Integer, Unit> interfaceC21238q, ButtonStyle buttonStyle) {
            this.$isLoading = buttonLoadingState;
            this.$buttonContent = interfaceC21238q;
            this.$buttonStyle = buttonStyle;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$4$lambda$3$lambda$2(InterfaceC25617r0 interfaceC25617r0, InterfaceC20458A it) {
            C19981l.m26525g(it, "it");
            interfaceC25617r0.mo31949f((int) (it.mo26997a() & 4294967295L));
            return Unit.f64582a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$7$lambda$6$lambda$5(InterfaceC25617r0 interfaceC25617r0, InterfaceC20458A it) {
            C19981l.m26525g(it, "it");
            interfaceC25617r0.mo31949f((int) (it.mo26997a() & 4294967295L));
            return Unit.f64582a;
        }

        @Override // p803oi.InterfaceC21237p
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            invoke(interfaceC25604n, num.intValue());
            return Unit.f64582a;
        }

        public final void invoke(InterfaceC25604n interfaceC25604n, int i10) {
            if ((i10 & 3) == 2 && interfaceC25604n.mo31820j()) {
                interfaceC25604n.mo31803I();
                return;
            }
            interfaceC25604n.mo31810P(1849434622);
            Object objMo31795A = interfaceC25604n.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                objMo31795A = new C25506A0(0);
                interfaceC25604n.mo31830t(objMo31795A);
            }
            final InterfaceC25617r0 interfaceC25617r0 = (InterfaceC25617r0) objMo31795A;
            interfaceC25604n.mo31804J();
            float fMo6322q1 = ((InterfaceC4289c) interfaceC25604n.mo31835y(C21471o0.f69651h)).mo6322q1(interfaceC25617r0.mo31950p());
            int i11 = WhenMappings.$EnumSwitchMapping$0[this.$isLoading.ordinal()];
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            if (i11 == 1) {
                interfaceC25604n.mo31810P(599253897);
                this.$buttonContent.invoke(aVar, interfaceC25604n, 54);
                interfaceC25604n.mo31804J();
                return;
            }
            if (i11 == 2) {
                interfaceC25604n.mo31810P(1397084798);
                C4276e c4276e = InterfaceC4274c.a.f14524e;
                ButtonStyle buttonStyle = this.$buttonStyle;
                InterfaceC21238q<InterfaceC4280i, InterfaceC25604n, Integer, Unit> interfaceC21238q = this.$buttonContent;
                InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(c4276e, false);
                int iHashCode = Long.hashCode(interfaceC25604n.mo31823m());
                InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n.mo31827q();
                InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(aVar, interfaceC25604n);
                InterfaceC21000g.f68439I.getClass();
                C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
                if (interfaceC25604n.mo31821k() == null) {
                    C4060K.m6155g();
                    throw null;
                }
                interfaceC25604n.mo31801G();
                if (interfaceC25604n.mo31817g()) {
                    interfaceC25604n.mo31802H(aVar2);
                } else {
                    interfaceC25604n.mo31828r();
                }
                C25528H1.m31692c(interfaceC20508a0M8225d, InterfaceC21000g.a.f68445f, interfaceC25604n);
                C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n);
                C25528H1.m31690a(interfaceC25604n, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
                C25528H1.m31691b(interfaceC25604n, InterfaceC21000g.a.f68447h);
                C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n);
                C24218w3.m30442a(C21436c1.m28181a(C5589f1.m8203n(aVar, fMo6322q1), "loading-spinner"), buttonStyle.getTextColor(interfaceC25604n, 0), 0.0f, 0L, 0, 0.0f, interfaceC25604n, 0, 60);
                interfaceC25604n.mo31810P(5004770);
                Object objMo31795A2 = interfaceC25604n.mo31795A();
                if (objMo31795A2 == c26305a) {
                    objMo31795A2 = new InterfaceC21233l() { // from class: com.apple.mediaservices.amsuikit.ui.components.z
                        @Override // p803oi.InterfaceC21233l
                        public final Object invoke(Object obj) {
                            return LargeButtonKt.C162322.invoke$lambda$4$lambda$3$lambda$2(interfaceC25617r0, (InterfaceC20458A) obj);
                        }
                    };
                    interfaceC25604n.mo31830t(objMo31795A2);
                }
                interfaceC25604n.mo31804J();
                interfaceC21238q.invoke(C5033b.m7328d(C20534n0.m27074a(aVar, (InterfaceC21233l) objMo31795A2), 0.0f), interfaceC25604n, 54);
                interfaceC25604n.mo31831u();
                interfaceC25604n.mo31804J();
                return;
            }
            if (i11 != 3) {
                interfaceC25604n.mo31810P(599253052);
                interfaceC25604n.mo31804J();
                throw new C8537n();
            }
            interfaceC25604n.mo31810P(1397717973);
            C4276e.b bVar = InterfaceC4274c.a.f14530k;
            ButtonStyle buttonStyle2 = this.$buttonStyle;
            InterfaceC21238q<InterfaceC4280i, InterfaceC25604n, Integer, Unit> interfaceC21238q2 = this.$buttonContent;
            C5574a1 c5574a1M8172a = C5569Y0.m8172a(C5584e.f18972a, bVar, interfaceC25604n, 48);
            int iHashCode2 = Long.hashCode(interfaceC25604n.mo31823m());
            InterfaceC25533J0 interfaceC25533J0Mo31827q2 = interfaceC25604n.mo31827q();
            InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(aVar, interfaceC25604n);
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
            C25528H1.m31692c(c5574a1M8172a, InterfaceC21000g.a.f68445f, interfaceC25604n);
            C25528H1.m31692c(interfaceC25533J0Mo31827q2, InterfaceC21000g.a.f68444e, interfaceC25604n);
            C25528H1.m31690a(interfaceC25604n, Integer.valueOf(iHashCode2), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(interfaceC25604n, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c2, InterfaceC21000g.a.f68443d, interfaceC25604n);
            C24218w3.m30442a(C5589f1.m8203n(aVar, fMo6322q1), buttonStyle2.getTextColor(interfaceC25604n, 0), 0.0f, 0L, 0, 0.0f, interfaceC25604n, 0, 60);
            C0953M.m1662c(C5589f1.m8208s(aVar, 10), interfaceC25604n);
            interfaceC25604n.mo31810P(5004770);
            Object objMo31795A3 = interfaceC25604n.mo31795A();
            if (objMo31795A3 == c26305a) {
                objMo31795A3 = new InterfaceC21233l() { // from class: com.apple.mediaservices.amsuikit.ui.components.A
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj) {
                        return LargeButtonKt.C162322.invoke$lambda$7$lambda$6$lambda$5(interfaceC25617r0, (InterfaceC20458A) obj);
                    }
                };
                interfaceC25604n.mo31830t(objMo31795A3);
            }
            interfaceC25604n.mo31804J();
            interfaceC21238q2.invoke(C20534n0.m27074a(aVar, (InterfaceC21233l) objMo31795A3), interfaceC25604n, 54);
            interfaceC25604n.mo31831u();
            interfaceC25604n.mo31804J();
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt$LargeButtonLoadingPreview$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class C162341 implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {
        final /* synthetic */ InterfaceC25623t0<Boolean> $withSubText$delegate;

        public C162341(InterfaceC25623t0<Boolean> interfaceC25623t0) {
            this.$withSubText$delegate = interfaceC25623t0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$2$lambda$1$lambda$0(InterfaceC25623t0 interfaceC25623t0, boolean z10) {
            LargeButtonKt.LargeButtonLoadingPreview$lambda$11(interfaceC25623t0, z10);
            return Unit.f64582a;
        }

        @Override // p803oi.InterfaceC21237p
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            invoke(interfaceC25604n, num.intValue());
            return Unit.f64582a;
        }

        public final void invoke(InterfaceC25604n interfaceC25604n, int i10) {
            if ((i10 & 3) == 2 && interfaceC25604n.mo31820j()) {
                interfaceC25604n.mo31803I();
                return;
            }
            C4276e.b bVar = InterfaceC4274c.a.f14530k;
            final InterfaceC25623t0<Boolean> interfaceC25623t0 = this.$withSubText$delegate;
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            C5574a1 c5574a1M8172a = C5569Y0.m8172a(C5584e.f18972a, bVar, interfaceC25604n, 48);
            int iHashCode = Long.hashCode(interfaceC25604n.mo31823m());
            InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n.mo31827q();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(aVar, interfaceC25604n);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
            if (interfaceC25604n.mo31821k() == null) {
                C4060K.m6155g();
                throw null;
            }
            interfaceC25604n.mo31801G();
            if (interfaceC25604n.mo31817g()) {
                interfaceC25604n.mo31802H(aVar2);
            } else {
                interfaceC25604n.mo31828r();
            }
            C25528H1.m31692c(c5574a1M8172a, InterfaceC21000g.a.f68445f, interfaceC25604n);
            C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n);
            C25528H1.m31690a(interfaceC25604n, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(interfaceC25604n, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n);
            boolean zLargeButtonLoadingPreview$lambda$10 = LargeButtonKt.LargeButtonLoadingPreview$lambda$10(interfaceC25623t0);
            interfaceC25604n.mo31810P(5004770);
            Object objMo31795A = interfaceC25604n.mo31795A();
            if (objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new InterfaceC21233l() { // from class: com.apple.mediaservices.amsuikit.ui.components.B
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj) {
                        return LargeButtonKt.C162341.invoke$lambda$2$lambda$1$lambda$0(interfaceC25623t0, ((Boolean) obj).booleanValue());
                    }
                };
                interfaceC25604n.mo31830t(objMo31795A);
            }
            interfaceC25604n.mo31804J();
            C24199t5.m30433a(zLargeButtonLoadingPreview$lambda$10, (InterfaceC21233l) objMo31795A, null, false, null, interfaceC25604n, 48, 124);
            C23995S5.m30325b("With subtext", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC25604n, 6, 0, 262142);
            interfaceC25604n.mo31831u();
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt$LargeButtonLoadingPreview$2 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class C162352 implements InterfaceC21238q<ButtonStyle, InterfaceC25604n, Integer, Unit> {
        final /* synthetic */ ButtonLoadingState $loading;
        final /* synthetic */ InterfaceC25617r0 $loadingInt;
        final /* synthetic */ InterfaceC25623t0<Boolean> $withSubText$delegate;

        public C162352(ButtonLoadingState buttonLoadingState, InterfaceC25617r0 interfaceC25617r0, InterfaceC25623t0<Boolean> interfaceC25623t0) {
            this.$loading = buttonLoadingState;
            this.$loadingInt = interfaceC25617r0;
            this.$withSubText$delegate = interfaceC25623t0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(InterfaceC25617r0 interfaceC25617r0) {
            interfaceC25617r0.mo31949f(interfaceC25617r0.mo31950p() + 1);
            return Unit.f64582a;
        }

        @Override // p803oi.InterfaceC21238q
        public /* bridge */ /* synthetic */ Unit invoke(ButtonStyle buttonStyle, InterfaceC25604n interfaceC25604n, Integer num) {
            invoke(buttonStyle, interfaceC25604n, num.intValue());
            return Unit.f64582a;
        }

        public final void invoke(ButtonStyle style, InterfaceC25604n interfaceC25604n, int i10) {
            C19981l.m26525g(style, "style");
            if ((i10 & 6) == 0) {
                i10 |= (i10 & 8) == 0 ? interfaceC25604n.mo31809O(style) : interfaceC25604n.mo31797C(style) ? 4 : 2;
            }
            if ((i10 & 19) == 18 && interfaceC25604n.mo31820j()) {
                interfaceC25604n.mo31803I();
                return;
            }
            String str = LargeButtonKt.LargeButtonLoadingPreview$lambda$10(this.$withSubText$delegate) ? "Caption1" : null;
            ButtonLoadingState buttonLoadingState = this.$loading;
            interfaceC25604n.mo31810P(5004770);
            boolean zMo31809O = interfaceC25604n.mo31809O(this.$loadingInt);
            final InterfaceC25617r0 interfaceC25617r0 = this.$loadingInt;
            Object objMo31795A = interfaceC25604n.mo31795A();
            if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new InterfaceC21222a() { // from class: com.apple.mediaservices.amsuikit.ui.components.C
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        return LargeButtonKt.C162352.invoke$lambda$1$lambda$0(interfaceC25617r0);
                    }
                };
                interfaceC25604n.mo31830t(objMo31795A);
            }
            interfaceC25604n.mo31804J();
            LargeButtonKt.LargeButton("Headline", null, str, false, style, buttonLoadingState, (InterfaceC21222a) objMo31795A, interfaceC25604n, ((i10 << 12) & 57344) | 6, 10);
        }
    }

    private static final void ForAllButtonStyles(final InterfaceC21237p<? super InterfaceC25604n, ? super Integer, Unit> interfaceC21237p, final InterfaceC21238q<? super ButtonStyle, ? super InterfaceC25604n, ? super Integer, Unit> interfaceC21238q, InterfaceC25604n interfaceC25604n, final int i10, final int i11) {
        int i12;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1092486122);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (c25613qMo31819i.mo31797C(interfaceC21237p) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= c25613qMo31819i.mo31797C(interfaceC21238q) ? 32 : 16;
        }
        if ((i12 & 19) == 18 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            if (i13 != 0) {
                interfaceC21237p = ComposableSingletons$LargeButtonKt.INSTANCE.getLambda$1880649243$AMSUIKit_release();
            }
            AMSUIKitThemeKt.AMSUIKitTheme(false, false, null, null, null, null, null, C1853i.m3073c(1624666074, true, new InterfaceC21237p<InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt.ForAllButtonStyles.1
                @Override // p803oi.InterfaceC21237p
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC25604n interfaceC25604n2, Integer num) {
                    invoke(interfaceC25604n2, num.intValue());
                    return Unit.f64582a;
                }

                public final void invoke(InterfaceC25604n interfaceC25604n2, int i14) {
                    InterfaceC25604n interfaceC25604n3 = interfaceC25604n2;
                    int i15 = 0;
                    if ((i14 & 3) == 2 && interfaceC25604n3.mo31820j()) {
                        interfaceC25604n3.mo31803I();
                        return;
                    }
                    InterfaceC4280i interfaceC4280iM4850c = C3018i1.m4850c(C3058w.m4886b(C5589f1.m8194e(InterfaceC4280i.a.f14547a, 1.0f), AMSUIKitTheme.INSTANCE.getColorScheme(interfaceC25604n3, 6).m32764getWhite0d7_KjU(), C6981a0.f23513a), C3018i1.m4849b(interfaceC25604n3), true, true);
                    InterfaceC21237p<InterfaceC25604n, Integer, Unit> interfaceC21237p2 = interfaceC21237p;
                    InterfaceC21238q<ButtonStyle, InterfaceC25604n, Integer, Unit> interfaceC21238q2 = interfaceC21238q;
                    C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14532m, interfaceC25604n3, 0);
                    int iHashCode = Long.hashCode(interfaceC25604n3.mo31823m());
                    InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n3.mo31827q();
                    InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM4850c, interfaceC25604n3);
                    InterfaceC21000g.f68439I.getClass();
                    C20956E.a aVar = InterfaceC21000g.a.f68441b;
                    if (interfaceC25604n3.mo31821k() == null) {
                        C4060K.m6155g();
                        throw null;
                    }
                    interfaceC25604n3.mo31801G();
                    if (interfaceC25604n3.mo31817g()) {
                        interfaceC25604n3.mo31802H(aVar);
                    } else {
                        interfaceC25604n3.mo31828r();
                    }
                    C25528H1.m31692c(c5647zM8244a, InterfaceC21000g.a.f68445f, interfaceC25604n3);
                    C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n3);
                    C25528H1.m31690a(interfaceC25604n3, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
                    C25528H1.m31691b(interfaceC25604n3, InterfaceC21000g.a.f68447h);
                    C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n3);
                    interfaceC21237p2.invoke(interfaceC25604n3, 0);
                    List<ButtonStyle> listM14390t = C10076o.m14390t(ButtonStyle.Plain.INSTANCE, ButtonStyle.BezeledGray.INSTANCE, ButtonStyle.BezeledTinted.INSTANCE, ButtonStyle.BezeledFilled.INSTANCE);
                    interfaceC25604n3.mo31810P(-1168965249);
                    for (ButtonStyle buttonStyle : listM14390t) {
                        InterfaceC21238q<ButtonStyle, InterfaceC25604n, Integer, Unit> interfaceC21238q3 = interfaceC21238q2;
                        int i16 = i15;
                        C23995S5.m30325b(buttonStyle.toString(), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC25604n2, 0, 0, 262142);
                        interfaceC25604n3 = interfaceC25604n2;
                        interfaceC21238q3.invoke(buttonStyle, interfaceC25604n3, Integer.valueOf(i16));
                        interfaceC21238q2 = interfaceC21238q3;
                        i15 = i16;
                    }
                    interfaceC25604n3.mo31804J();
                    interfaceC25604n3.mo31831u();
                }
            }, c25613qMo31819i), c25613qMo31819i, 12582912, 127);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.ui.components.y
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    int i14 = i10;
                    int i15 = i11;
                    return LargeButtonKt.ForAllButtonStyles$lambda$4(interfaceC21237p, interfaceC21238q, i14, i15, (InterfaceC25604n) obj, iIntValue);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ForAllButtonStyles$lambda$4(InterfaceC21237p interfaceC21237p, InterfaceC21238q interfaceC21238q, int i10, int i11, InterfaceC25604n interfaceC25604n, int i12) {
        ForAllButtonStyles(interfaceC21237p, interfaceC21238q, interfaceC25604n, C13017o.m16738m(i10 | 1), i11);
        return Unit.f64582a;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0115  */
    /* JADX WARN: Code duplicated, block: B:102:0x0118  */
    /* JADX WARN: Code duplicated, block: B:105:0x0129  */
    /* JADX WARN: Code duplicated, block: B:106:0x012b  */
    /* JADX WARN: Code duplicated, block: B:109:0x0139  */
    /* JADX WARN: Code duplicated, block: B:110:0x013b  */
    /* JADX WARN: Code duplicated, block: B:113:0x0143  */
    /* JADX WARN: Code duplicated, block: B:114:0x0145  */
    /* JADX WARN: Code duplicated, block: B:117:0x014d  */
    /* JADX WARN: Code duplicated, block: B:119:0x0151  */
    /* JADX WARN: Code duplicated, block: B:123:0x018d  */
    /* JADX WARN: Code duplicated, block: B:125:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0051  */
    /* JADX WARN: Code duplicated, block: B:28:0x0056  */
    /* JADX WARN: Code duplicated, block: B:30:0x005a  */
    /* JADX WARN: Code duplicated, block: B:32:0x0062  */
    /* JADX WARN: Code duplicated, block: B:33:0x0065  */
    /* JADX WARN: Code duplicated, block: B:37:0x006c  */
    /* JADX WARN: Code duplicated, block: B:39:0x0071  */
    /* JADX WARN: Code duplicated, block: B:41:0x0075  */
    /* JADX WARN: Code duplicated, block: B:43:0x007d  */
    /* JADX WARN: Code duplicated, block: B:44:0x0080  */
    /* JADX WARN: Code duplicated, block: B:48:0x0087  */
    /* JADX WARN: Code duplicated, block: B:49:0x008a  */
    /* JADX WARN: Code duplicated, block: B:51:0x008e  */
    /* JADX WARN: Code duplicated, block: B:53:0x0094  */
    /* JADX WARN: Code duplicated, block: B:54:0x0099  */
    /* JADX WARN: Code duplicated, block: B:56:0x009f  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:63:0x00af  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:68:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:72:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:76:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:77:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:79:0x00da  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:82:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:86:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:90:0x0101 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:91:0x0103  */
    /* JADX WARN: Code duplicated, block: B:92:0x0106  */
    /* JADX WARN: Code duplicated, block: B:94:0x0109  */
    /* JADX WARN: Code duplicated, block: B:97:0x010e  */
    /* JADX WARN: Code duplicated, block: B:99:0x0111  */
    public static final void LargeButton(final String text, InterfaceC4280i interfaceC4280i, String str, boolean z10, ButtonStyle buttonStyle, ButtonLoadingState buttonLoadingState, final InterfaceC21222a<Unit> onClick, InterfaceC25604n interfaceC25604n, final int i10, final int i11) {
        int i12;
        InterfaceC4280i interfaceC4280i2;
        int i13;
        final String str2;
        int i14;
        int i15;
        boolean z11;
        int i16;
        int i17;
        boolean zMo31797C;
        int i18;
        int i19;
        int iOrdinal;
        int i20;
        int i21;
        InterfaceC4280i interfaceC4280i3;
        ButtonLoadingState buttonLoadingState2;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        Object objMo31795A;
        final String str3;
        final InterfaceC4280i interfaceC4280i4;
        final boolean z16;
        final ButtonLoadingState buttonLoadingState3;
        final ButtonStyle buttonStyle2;
        C25550S0 c25550s0M31919a0;
        final ButtonStyle buttonStyle3 = buttonStyle;
        C19981l.m26525g(text, "text");
        C19981l.m26525g(onClick, "onClick");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1482865451);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (c25613qMo31819i.mo31809O(text) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i22 = i11 & 2;
        if (i22 == 0) {
            if ((i10 & 48) == 0) {
                interfaceC4280i2 = interfaceC4280i;
                i12 |= c25613qMo31819i.mo31809O(interfaceC4280i2) ? 32 : 16;
            }
            i13 = i11 & 4;
            if (i13 != 0) {
                if ((i10 & C13449BR.showDescription) == 0) {
                    str2 = str;
                    if (c25613qMo31819i.mo31809O(str2)) {
                        i14 = 256;
                    } else {
                        i14 = 128;
                    }
                    i12 |= i14;
                }
                i15 = i11 & 8;
                if (i15 != 0) {
                    if ((i10 & 3072) == 0) {
                        z11 = z10;
                        if (c25613qMo31819i.mo31813c(z11)) {
                            i16 = C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                        } else {
                            i16 = 1024;
                        }
                        i12 |= i16;
                    }
                    i17 = i11 & 16;
                    if (i17 != 0) {
                        i12 |= 24576;
                    } else if ((i10 & 24576) == 0) {
                        if ((32768 & i10) == 0) {
                            zMo31797C = c25613qMo31819i.mo31809O(buttonStyle3);
                        } else {
                            zMo31797C = c25613qMo31819i.mo31797C(buttonStyle3);
                        }
                        if (zMo31797C) {
                            i18 = C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                        } else {
                            i18 = C16311C.ROLE_FLAG_EASY_TO_READ;
                        }
                        i12 |= i18;
                    }
                    i19 = i11 & 32;
                    if (i19 != 0) {
                        if ((i10 & 196608) == 0) {
                            if (buttonLoadingState == null) {
                                iOrdinal = -1;
                            } else {
                                iOrdinal = buttonLoadingState.ordinal();
                            }
                            if (c25613qMo31819i.mo31815e(iOrdinal)) {
                                i20 = 131072;
                            } else {
                                i20 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
                            }
                            i12 |= i20;
                        }
                        if ((i11 & 64) != 0) {
                            i12 |= 1572864;
                        } else if ((i10 & 1572864) == 0) {
                            if (c25613qMo31819i.mo31797C(onClick)) {
                                i21 = 1048576;
                            } else {
                                i21 = 524288;
                            }
                            i12 |= i21;
                        }
                        if ((599187 & i12) == 599186 || !c25613qMo31819i.mo31820j()) {
                            if (i22 != 0) {
                                interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                            } else {
                                interfaceC4280i3 = interfaceC4280i2;
                            }
                            if (i13 != 0) {
                                str2 = null;
                            }
                            if (i15 != 0) {
                                z11 = true;
                            }
                            if (i17 != 0) {
                                buttonStyle3 = ButtonStyle.BezeledFilled.INSTANCE;
                            }
                            if (i19 != 0) {
                                buttonLoadingState2 = ButtonLoadingState.NotLoading;
                            } else {
                                buttonLoadingState2 = buttonLoadingState;
                            }
                            C1852h c1852hM3073c = C1853i.m3073c(2045744365, true, new InterfaceC21238q<InterfaceC4280i, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt$LargeButton$buttonContent$1
                                @Override // p803oi.InterfaceC21238q
                                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC4280i interfaceC4280i5, InterfaceC25604n interfaceC25604n2, Integer num) {
                                    invoke(interfaceC4280i5, interfaceC25604n2, num.intValue());
                                    return Unit.f64582a;
                                }

                                public final void invoke(InterfaceC4280i modifier, InterfaceC25604n interfaceC25604n2, int i23) {
                                    int i24;
                                    C19981l.m26525g(modifier, "modifier");
                                    if ((i23 & 6) == 0) {
                                        i24 = i23 | (interfaceC25604n2.mo31809O(modifier) ? 4 : 2);
                                    } else {
                                        i24 = i23;
                                    }
                                    if ((i24 & 19) == 18 && interfaceC25604n2.mo31820j()) {
                                        interfaceC25604n2.mo31803I();
                                        return;
                                    }
                                    C4276e.a aVar = InterfaceC4274c.a.f14533n;
                                    ButtonStyle buttonStyle4 = buttonStyle3;
                                    String str4 = text;
                                    String str5 = str2;
                                    C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, aVar, interfaceC25604n2, 48);
                                    int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
                                    InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
                                    InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(modifier, interfaceC25604n2);
                                    InterfaceC21000g.f68439I.getClass();
                                    C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
                                    if (interfaceC25604n2.mo31821k() == null) {
                                        C4060K.m6155g();
                                        throw null;
                                    }
                                    interfaceC25604n2.mo31801G();
                                    if (interfaceC25604n2.mo31817g()) {
                                        interfaceC25604n2.mo31802H(aVar2);
                                    } else {
                                        interfaceC25604n2.mo31828r();
                                    }
                                    C25528H1.m31692c(c5647zM8244a, InterfaceC21000g.a.f68445f, interfaceC25604n2);
                                    C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n2);
                                    C25528H1.m31690a(interfaceC25604n2, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
                                    C25528H1.m31691b(interfaceC25604n2, InterfaceC21000g.a.f68447h);
                                    C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n2);
                                    C23995S5.m30325b(str4, null, buttonStyle4.getTextColor(interfaceC25604n2, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AMSUIKitTheme.INSTANCE.getTypography(interfaceC25604n2, 6).getHeadline(), interfaceC25604n2, 0, 0, 131066);
                                    interfaceC25604n2.mo31810P(50950760);
                                    if (str5 != null) {
                                        C23995S5.m30325b(str5, null, buttonStyle4.getTextColor(interfaceC25604n2, 0), C4303q.m6512k(6), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC25604n2, 24576, 0, 262122);
                                    }
                                    interfaceC25604n2.mo31804J();
                                    interfaceC25604n2.mo31831u();
                                }
                            }, c25613qMo31819i);
                            if (str2 == null) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            c25613qMo31819i.mo31810P(-1633490746);
                            if ((458752 & i12) == 131072) {
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                            if ((3670016 & i12) == 1048576) {
                                z14 = true;
                            } else {
                                z14 = false;
                            }
                            z15 = z14 | z13;
                            objMo31795A = c25613qMo31819i.mo31795A();
                            if (z15 || objMo31795A == InterfaceC25604n.a.f87992a) {
                                objMo31795A = new C5892K(buttonLoadingState2, 3, onClick);
                                c25613qMo31819i.mo31830t(objMo31795A);
                            }
                            c25613qMo31819i.m31917Y(false);
                            int i23 = (i12 & 112) | 196608;
                            int i24 = i12 >> 3;
                            boolean z17 = z11;
                            boolean z18 = z12;
                            ButtonStyle buttonStyle4 = buttonStyle3;
                            InterfaceC4280i interfaceC4280i5 = interfaceC4280i3;
                            LargeButton(z18, interfaceC4280i5, z17, buttonStyle4, (InterfaceC21222a) objMo31795A, C1853i.m3073c(-1746860526, true, new C162322(buttonLoadingState2, c1852hM3073c, buttonStyle3), c25613qMo31819i), c25613qMo31819i, i23 | (i24 & 896) | (i24 & 7168), 0);
                            str3 = str2;
                            interfaceC4280i4 = interfaceC4280i5;
                            z16 = z17;
                            buttonLoadingState3 = buttonLoadingState2;
                            buttonStyle2 = buttonStyle4;
                        } else {
                            c25613qMo31819i.mo31803I();
                            buttonStyle2 = buttonStyle3;
                            interfaceC4280i4 = interfaceC4280i2;
                            str3 = str2;
                            z16 = z11;
                            buttonLoadingState3 = buttonLoadingState;
                        }
                        c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                        if (c25550s0M31919a0 != null) {
                            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.ui.components.v
                                @Override // p803oi.InterfaceC21237p
                                public final Object invoke(Object obj, Object obj2) {
                                    int iIntValue = ((Integer) obj2).intValue();
                                    String str4 = text;
                                    InterfaceC21222a interfaceC21222a = onClick;
                                    int i25 = i10;
                                    int i26 = i11;
                                    return LargeButtonKt.LargeButton$lambda$2(str4, interfaceC4280i4, str3, z16, buttonStyle2, buttonLoadingState3, interfaceC21222a, i25, i26, (InterfaceC25604n) obj, iIntValue);
                                }
                            };
                        }
                    }
                    i12 |= 196608;
                    if ((i11 & 64) != 0) {
                        i12 |= 1572864;
                    } else if ((i10 & 1572864) == 0) {
                        if (c25613qMo31819i.mo31797C(onClick)) {
                            i21 = 1048576;
                        } else {
                            i21 = 524288;
                        }
                        i12 |= i21;
                    }
                    if ((599187 & i12) == 599186) {
                        if (i22 != 0) {
                            interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                        } else {
                            interfaceC4280i3 = interfaceC4280i2;
                        }
                        if (i13 != 0) {
                            str2 = null;
                        }
                        if (i15 != 0) {
                            z11 = true;
                        }
                        if (i17 != 0) {
                            buttonStyle3 = ButtonStyle.BezeledFilled.INSTANCE;
                        }
                        if (i19 != 0) {
                            buttonLoadingState2 = ButtonLoadingState.NotLoading;
                        } else {
                            buttonLoadingState2 = buttonLoadingState;
                        }
                        C1852h c1852hM3073c2 = C1853i.m3073c(2045744365, true, new InterfaceC21238q<InterfaceC4280i, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt$LargeButton$buttonContent$1
                            @Override // p803oi.InterfaceC21238q
                            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC4280i interfaceC4280i6, InterfaceC25604n interfaceC25604n2, Integer num) {
                                invoke(interfaceC4280i6, interfaceC25604n2, num.intValue());
                                return Unit.f64582a;
                            }

                            public final void invoke(InterfaceC4280i modifier, InterfaceC25604n interfaceC25604n2, int i25) {
                                int i26;
                                C19981l.m26525g(modifier, "modifier");
                                if ((i25 & 6) == 0) {
                                    i26 = i25 | (interfaceC25604n2.mo31809O(modifier) ? 4 : 2);
                                } else {
                                    i26 = i25;
                                }
                                if ((i26 & 19) == 18 && interfaceC25604n2.mo31820j()) {
                                    interfaceC25604n2.mo31803I();
                                    return;
                                }
                                C4276e.a aVar = InterfaceC4274c.a.f14533n;
                                ButtonStyle buttonStyle5 = buttonStyle3;
                                String str4 = text;
                                String str5 = str2;
                                C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, aVar, interfaceC25604n2, 48);
                                int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
                                InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
                                InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(modifier, interfaceC25604n2);
                                InterfaceC21000g.f68439I.getClass();
                                C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
                                if (interfaceC25604n2.mo31821k() == null) {
                                    C4060K.m6155g();
                                    throw null;
                                }
                                interfaceC25604n2.mo31801G();
                                if (interfaceC25604n2.mo31817g()) {
                                    interfaceC25604n2.mo31802H(aVar2);
                                } else {
                                    interfaceC25604n2.mo31828r();
                                }
                                C25528H1.m31692c(c5647zM8244a, InterfaceC21000g.a.f68445f, interfaceC25604n2);
                                C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n2);
                                C25528H1.m31690a(interfaceC25604n2, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
                                C25528H1.m31691b(interfaceC25604n2, InterfaceC21000g.a.f68447h);
                                C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n2);
                                C23995S5.m30325b(str4, null, buttonStyle5.getTextColor(interfaceC25604n2, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AMSUIKitTheme.INSTANCE.getTypography(interfaceC25604n2, 6).getHeadline(), interfaceC25604n2, 0, 0, 131066);
                                interfaceC25604n2.mo31810P(50950760);
                                if (str5 != null) {
                                    C23995S5.m30325b(str5, null, buttonStyle5.getTextColor(interfaceC25604n2, 0), C4303q.m6512k(6), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC25604n2, 24576, 0, 262122);
                                }
                                interfaceC25604n2.mo31804J();
                                interfaceC25604n2.mo31831u();
                            }
                        }, c25613qMo31819i);
                        if (str2 == null) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        c25613qMo31819i.mo31810P(-1633490746);
                        if ((458752 & i12) == 131072) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        if ((3670016 & i12) == 1048576) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        z15 = z14 | z13;
                        objMo31795A = c25613qMo31819i.mo31795A();
                        if (z15) {
                            objMo31795A = new C5892K(buttonLoadingState2, 3, onClick);
                            c25613qMo31819i.mo31830t(objMo31795A);
                        } else {
                            objMo31795A = new C5892K(buttonLoadingState2, 3, onClick);
                            c25613qMo31819i.mo31830t(objMo31795A);
                        }
                        c25613qMo31819i.m31917Y(false);
                        int i25 = (i12 & 112) | 196608;
                        int i26 = i12 >> 3;
                        boolean z19 = z11;
                        boolean z110 = z12;
                        ButtonStyle buttonStyle5 = buttonStyle3;
                        InterfaceC4280i interfaceC4280i6 = interfaceC4280i3;
                        LargeButton(z110, interfaceC4280i6, z19, buttonStyle5, (InterfaceC21222a) objMo31795A, C1853i.m3073c(-1746860526, true, new C162322(buttonLoadingState2, c1852hM3073c2, buttonStyle3), c25613qMo31819i), c25613qMo31819i, i25 | (i26 & 896) | (i26 & 7168), 0);
                        str3 = str2;
                        interfaceC4280i4 = interfaceC4280i6;
                        z16 = z19;
                        buttonLoadingState3 = buttonLoadingState2;
                        buttonStyle2 = buttonStyle5;
                    } else {
                        if (i22 != 0) {
                            interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                        } else {
                            interfaceC4280i3 = interfaceC4280i2;
                        }
                        if (i13 != 0) {
                            str2 = null;
                        }
                        if (i15 != 0) {
                            z11 = true;
                        }
                        if (i17 != 0) {
                            buttonStyle3 = ButtonStyle.BezeledFilled.INSTANCE;
                        }
                        if (i19 != 0) {
                            buttonLoadingState2 = ButtonLoadingState.NotLoading;
                        } else {
                            buttonLoadingState2 = buttonLoadingState;
                        }
                        C1852h c1852hM3073c3 = C1853i.m3073c(2045744365, true, new InterfaceC21238q<InterfaceC4280i, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt$LargeButton$buttonContent$1
                            @Override // p803oi.InterfaceC21238q
                            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC4280i interfaceC4280i7, InterfaceC25604n interfaceC25604n2, Integer num) {
                                invoke(interfaceC4280i7, interfaceC25604n2, num.intValue());
                                return Unit.f64582a;
                            }

                            public final void invoke(InterfaceC4280i modifier, InterfaceC25604n interfaceC25604n2, int i27) {
                                int i28;
                                C19981l.m26525g(modifier, "modifier");
                                if ((i27 & 6) == 0) {
                                    i28 = i27 | (interfaceC25604n2.mo31809O(modifier) ? 4 : 2);
                                } else {
                                    i28 = i27;
                                }
                                if ((i28 & 19) == 18 && interfaceC25604n2.mo31820j()) {
                                    interfaceC25604n2.mo31803I();
                                    return;
                                }
                                C4276e.a aVar = InterfaceC4274c.a.f14533n;
                                ButtonStyle buttonStyle6 = buttonStyle3;
                                String str4 = text;
                                String str5 = str2;
                                C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, aVar, interfaceC25604n2, 48);
                                int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
                                InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
                                InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(modifier, interfaceC25604n2);
                                InterfaceC21000g.f68439I.getClass();
                                C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
                                if (interfaceC25604n2.mo31821k() == null) {
                                    C4060K.m6155g();
                                    throw null;
                                }
                                interfaceC25604n2.mo31801G();
                                if (interfaceC25604n2.mo31817g()) {
                                    interfaceC25604n2.mo31802H(aVar2);
                                } else {
                                    interfaceC25604n2.mo31828r();
                                }
                                C25528H1.m31692c(c5647zM8244a, InterfaceC21000g.a.f68445f, interfaceC25604n2);
                                C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n2);
                                C25528H1.m31690a(interfaceC25604n2, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
                                C25528H1.m31691b(interfaceC25604n2, InterfaceC21000g.a.f68447h);
                                C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n2);
                                C23995S5.m30325b(str4, null, buttonStyle6.getTextColor(interfaceC25604n2, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AMSUIKitTheme.INSTANCE.getTypography(interfaceC25604n2, 6).getHeadline(), interfaceC25604n2, 0, 0, 131066);
                                interfaceC25604n2.mo31810P(50950760);
                                if (str5 != null) {
                                    C23995S5.m30325b(str5, null, buttonStyle6.getTextColor(interfaceC25604n2, 0), C4303q.m6512k(6), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC25604n2, 24576, 0, 262122);
                                }
                                interfaceC25604n2.mo31804J();
                                interfaceC25604n2.mo31831u();
                            }
                        }, c25613qMo31819i);
                        if (str2 == null) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        c25613qMo31819i.mo31810P(-1633490746);
                        if ((458752 & i12) == 131072) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        if ((3670016 & i12) == 1048576) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        z15 = z14 | z13;
                        objMo31795A = c25613qMo31819i.mo31795A();
                        if (z15) {
                            objMo31795A = new C5892K(buttonLoadingState2, 3, onClick);
                            c25613qMo31819i.mo31830t(objMo31795A);
                        } else {
                            objMo31795A = new C5892K(buttonLoadingState2, 3, onClick);
                            c25613qMo31819i.mo31830t(objMo31795A);
                        }
                        c25613qMo31819i.m31917Y(false);
                        int i27 = (i12 & 112) | 196608;
                        int i28 = i12 >> 3;
                        boolean z111 = z11;
                        boolean z112 = z12;
                        ButtonStyle buttonStyle6 = buttonStyle3;
                        InterfaceC4280i interfaceC4280i7 = interfaceC4280i3;
                        LargeButton(z112, interfaceC4280i7, z111, buttonStyle6, (InterfaceC21222a) objMo31795A, C1853i.m3073c(-1746860526, true, new C162322(buttonLoadingState2, c1852hM3073c3, buttonStyle3), c25613qMo31819i), c25613qMo31819i, i27 | (i28 & 896) | (i28 & 7168), 0);
                        str3 = str2;
                        interfaceC4280i4 = interfaceC4280i7;
                        z16 = z111;
                        buttonLoadingState3 = buttonLoadingState2;
                        buttonStyle2 = buttonStyle6;
                    }
                    c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                    if (c25550s0M31919a0 != null) {
                        c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.ui.components.v
                            @Override // p803oi.InterfaceC21237p
                            public final Object invoke(Object obj, Object obj2) {
                                int iIntValue = ((Integer) obj2).intValue();
                                String str4 = text;
                                InterfaceC21222a interfaceC21222a = onClick;
                                int i29 = i10;
                                int i210 = i11;
                                return LargeButtonKt.LargeButton$lambda$2(str4, interfaceC4280i4, str3, z16, buttonStyle2, buttonLoadingState3, interfaceC21222a, i29, i210, (InterfaceC25604n) obj, iIntValue);
                            }
                        };
                    }
                }
                i12 |= 3072;
                z11 = z10;
                i17 = i11 & 16;
                if (i17 != 0) {
                    i12 |= 24576;
                } else if ((i10 & 24576) == 0) {
                    if ((32768 & i10) == 0) {
                        zMo31797C = c25613qMo31819i.mo31809O(buttonStyle3);
                    } else {
                        zMo31797C = c25613qMo31819i.mo31797C(buttonStyle3);
                    }
                    if (zMo31797C) {
                        i18 = C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                    } else {
                        i18 = C16311C.ROLE_FLAG_EASY_TO_READ;
                    }
                    i12 |= i18;
                }
                i19 = i11 & 32;
                if (i19 != 0) {
                    if ((i10 & 196608) == 0) {
                        if (buttonLoadingState == null) {
                            iOrdinal = -1;
                        } else {
                            iOrdinal = buttonLoadingState.ordinal();
                        }
                        if (c25613qMo31819i.mo31815e(iOrdinal)) {
                            i20 = 131072;
                        } else {
                            i20 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
                        }
                        i12 |= i20;
                    }
                    if ((i11 & 64) != 0) {
                        i12 |= 1572864;
                    } else if ((i10 & 1572864) == 0) {
                        if (c25613qMo31819i.mo31797C(onClick)) {
                            i21 = 1048576;
                        } else {
                            i21 = 524288;
                        }
                        i12 |= i21;
                    }
                    if ((599187 & i12) == 599186) {
                        if (i22 != 0) {
                            interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                        } else {
                            interfaceC4280i3 = interfaceC4280i2;
                        }
                        if (i13 != 0) {
                            str2 = null;
                        }
                        if (i15 != 0) {
                            z11 = true;
                        }
                        if (i17 != 0) {
                            buttonStyle3 = ButtonStyle.BezeledFilled.INSTANCE;
                        }
                        if (i19 != 0) {
                            buttonLoadingState2 = ButtonLoadingState.NotLoading;
                        } else {
                            buttonLoadingState2 = buttonLoadingState;
                        }
                        C1852h c1852hM3073c4 = C1853i.m3073c(2045744365, true, new InterfaceC21238q<InterfaceC4280i, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt$LargeButton$buttonContent$1
                            @Override // p803oi.InterfaceC21238q
                            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC4280i interfaceC4280i8, InterfaceC25604n interfaceC25604n2, Integer num) {
                                invoke(interfaceC4280i8, interfaceC25604n2, num.intValue());
                                return Unit.f64582a;
                            }

                            public final void invoke(InterfaceC4280i modifier, InterfaceC25604n interfaceC25604n2, int i29) {
                                int i210;
                                C19981l.m26525g(modifier, "modifier");
                                if ((i29 & 6) == 0) {
                                    i210 = i29 | (interfaceC25604n2.mo31809O(modifier) ? 4 : 2);
                                } else {
                                    i210 = i29;
                                }
                                if ((i210 & 19) == 18 && interfaceC25604n2.mo31820j()) {
                                    interfaceC25604n2.mo31803I();
                                    return;
                                }
                                C4276e.a aVar = InterfaceC4274c.a.f14533n;
                                ButtonStyle buttonStyle7 = buttonStyle3;
                                String str4 = text;
                                String str5 = str2;
                                C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, aVar, interfaceC25604n2, 48);
                                int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
                                InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
                                InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(modifier, interfaceC25604n2);
                                InterfaceC21000g.f68439I.getClass();
                                C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
                                if (interfaceC25604n2.mo31821k() == null) {
                                    C4060K.m6155g();
                                    throw null;
                                }
                                interfaceC25604n2.mo31801G();
                                if (interfaceC25604n2.mo31817g()) {
                                    interfaceC25604n2.mo31802H(aVar2);
                                } else {
                                    interfaceC25604n2.mo31828r();
                                }
                                C25528H1.m31692c(c5647zM8244a, InterfaceC21000g.a.f68445f, interfaceC25604n2);
                                C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n2);
                                C25528H1.m31690a(interfaceC25604n2, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
                                C25528H1.m31691b(interfaceC25604n2, InterfaceC21000g.a.f68447h);
                                C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n2);
                                C23995S5.m30325b(str4, null, buttonStyle7.getTextColor(interfaceC25604n2, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AMSUIKitTheme.INSTANCE.getTypography(interfaceC25604n2, 6).getHeadline(), interfaceC25604n2, 0, 0, 131066);
                                interfaceC25604n2.mo31810P(50950760);
                                if (str5 != null) {
                                    C23995S5.m30325b(str5, null, buttonStyle7.getTextColor(interfaceC25604n2, 0), C4303q.m6512k(6), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC25604n2, 24576, 0, 262122);
                                }
                                interfaceC25604n2.mo31804J();
                                interfaceC25604n2.mo31831u();
                            }
                        }, c25613qMo31819i);
                        if (str2 == null) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        c25613qMo31819i.mo31810P(-1633490746);
                        if ((458752 & i12) == 131072) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        if ((3670016 & i12) == 1048576) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        z15 = z14 | z13;
                        objMo31795A = c25613qMo31819i.mo31795A();
                        if (z15) {
                            objMo31795A = new C5892K(buttonLoadingState2, 3, onClick);
                            c25613qMo31819i.mo31830t(objMo31795A);
                        } else {
                            objMo31795A = new C5892K(buttonLoadingState2, 3, onClick);
                            c25613qMo31819i.mo31830t(objMo31795A);
                        }
                        c25613qMo31819i.m31917Y(false);
                        int i29 = (i12 & 112) | 196608;
                        int i210 = i12 >> 3;
                        boolean z113 = z11;
                        boolean z114 = z12;
                        ButtonStyle buttonStyle7 = buttonStyle3;
                        InterfaceC4280i interfaceC4280i8 = interfaceC4280i3;
                        LargeButton(z114, interfaceC4280i8, z113, buttonStyle7, (InterfaceC21222a) objMo31795A, C1853i.m3073c(-1746860526, true, new C162322(buttonLoadingState2, c1852hM3073c4, buttonStyle3), c25613qMo31819i), c25613qMo31819i, i29 | (i210 & 896) | (i210 & 7168), 0);
                        str3 = str2;
                        interfaceC4280i4 = interfaceC4280i8;
                        z16 = z113;
                        buttonLoadingState3 = buttonLoadingState2;
                        buttonStyle2 = buttonStyle7;
                    } else {
                        if (i22 != 0) {
                            interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                        } else {
                            interfaceC4280i3 = interfaceC4280i2;
                        }
                        if (i13 != 0) {
                            str2 = null;
                        }
                        if (i15 != 0) {
                            z11 = true;
                        }
                        if (i17 != 0) {
                            buttonStyle3 = ButtonStyle.BezeledFilled.INSTANCE;
                        }
                        if (i19 != 0) {
                            buttonLoadingState2 = ButtonLoadingState.NotLoading;
                        } else {
                            buttonLoadingState2 = buttonLoadingState;
                        }
                        C1852h c1852hM3073c5 = C1853i.m3073c(2045744365, true, new InterfaceC21238q<InterfaceC4280i, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt$LargeButton$buttonContent$1
                            @Override // p803oi.InterfaceC21238q
                            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC4280i interfaceC4280i9, InterfaceC25604n interfaceC25604n2, Integer num) {
                                invoke(interfaceC4280i9, interfaceC25604n2, num.intValue());
                                return Unit.f64582a;
                            }

                            public final void invoke(InterfaceC4280i modifier, InterfaceC25604n interfaceC25604n2, int i211) {
                                int i212;
                                C19981l.m26525g(modifier, "modifier");
                                if ((i211 & 6) == 0) {
                                    i212 = i211 | (interfaceC25604n2.mo31809O(modifier) ? 4 : 2);
                                } else {
                                    i212 = i211;
                                }
                                if ((i212 & 19) == 18 && interfaceC25604n2.mo31820j()) {
                                    interfaceC25604n2.mo31803I();
                                    return;
                                }
                                C4276e.a aVar = InterfaceC4274c.a.f14533n;
                                ButtonStyle buttonStyle8 = buttonStyle3;
                                String str4 = text;
                                String str5 = str2;
                                C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, aVar, interfaceC25604n2, 48);
                                int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
                                InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
                                InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(modifier, interfaceC25604n2);
                                InterfaceC21000g.f68439I.getClass();
                                C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
                                if (interfaceC25604n2.mo31821k() == null) {
                                    C4060K.m6155g();
                                    throw null;
                                }
                                interfaceC25604n2.mo31801G();
                                if (interfaceC25604n2.mo31817g()) {
                                    interfaceC25604n2.mo31802H(aVar2);
                                } else {
                                    interfaceC25604n2.mo31828r();
                                }
                                C25528H1.m31692c(c5647zM8244a, InterfaceC21000g.a.f68445f, interfaceC25604n2);
                                C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n2);
                                C25528H1.m31690a(interfaceC25604n2, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
                                C25528H1.m31691b(interfaceC25604n2, InterfaceC21000g.a.f68447h);
                                C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n2);
                                C23995S5.m30325b(str4, null, buttonStyle8.getTextColor(interfaceC25604n2, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AMSUIKitTheme.INSTANCE.getTypography(interfaceC25604n2, 6).getHeadline(), interfaceC25604n2, 0, 0, 131066);
                                interfaceC25604n2.mo31810P(50950760);
                                if (str5 != null) {
                                    C23995S5.m30325b(str5, null, buttonStyle8.getTextColor(interfaceC25604n2, 0), C4303q.m6512k(6), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC25604n2, 24576, 0, 262122);
                                }
                                interfaceC25604n2.mo31804J();
                                interfaceC25604n2.mo31831u();
                            }
                        }, c25613qMo31819i);
                        if (str2 == null) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        c25613qMo31819i.mo31810P(-1633490746);
                        if ((458752 & i12) == 131072) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        if ((3670016 & i12) == 1048576) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        z15 = z14 | z13;
                        objMo31795A = c25613qMo31819i.mo31795A();
                        if (z15) {
                            objMo31795A = new C5892K(buttonLoadingState2, 3, onClick);
                            c25613qMo31819i.mo31830t(objMo31795A);
                        } else {
                            objMo31795A = new C5892K(buttonLoadingState2, 3, onClick);
                            c25613qMo31819i.mo31830t(objMo31795A);
                        }
                        c25613qMo31819i.m31917Y(false);
                        int i211 = (i12 & 112) | 196608;
                        int i212 = i12 >> 3;
                        boolean z115 = z11;
                        boolean z116 = z12;
                        ButtonStyle buttonStyle8 = buttonStyle3;
                        InterfaceC4280i interfaceC4280i9 = interfaceC4280i3;
                        LargeButton(z116, interfaceC4280i9, z115, buttonStyle8, (InterfaceC21222a) objMo31795A, C1853i.m3073c(-1746860526, true, new C162322(buttonLoadingState2, c1852hM3073c5, buttonStyle3), c25613qMo31819i), c25613qMo31819i, i211 | (i212 & 896) | (i212 & 7168), 0);
                        str3 = str2;
                        interfaceC4280i4 = interfaceC4280i9;
                        z16 = z115;
                        buttonLoadingState3 = buttonLoadingState2;
                        buttonStyle2 = buttonStyle8;
                    }
                    c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                    if (c25550s0M31919a0 != null) {
                        c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.ui.components.v
                            @Override // p803oi.InterfaceC21237p
                            public final Object invoke(Object obj, Object obj2) {
                                int iIntValue = ((Integer) obj2).intValue();
                                String str4 = text;
                                InterfaceC21222a interfaceC21222a = onClick;
                                int i213 = i10;
                                int i214 = i11;
                                return LargeButtonKt.LargeButton$lambda$2(str4, interfaceC4280i4, str3, z16, buttonStyle2, buttonLoadingState3, interfaceC21222a, i213, i214, (InterfaceC25604n) obj, iIntValue);
                            }
                        };
                    }
                }
                i12 |= 196608;
                if ((i11 & 64) != 0) {
                    i12 |= 1572864;
                } else if ((i10 & 1572864) == 0) {
                    if (c25613qMo31819i.mo31797C(onClick)) {
                        i21 = 1048576;
                    } else {
                        i21 = 524288;
                    }
                    i12 |= i21;
                }
                if ((599187 & i12) == 599186) {
                    if (i22 != 0) {
                        interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                    } else {
                        interfaceC4280i3 = interfaceC4280i2;
                    }
                    if (i13 != 0) {
                        str2 = null;
                    }
                    if (i15 != 0) {
                        z11 = true;
                    }
                    if (i17 != 0) {
                        buttonStyle3 = ButtonStyle.BezeledFilled.INSTANCE;
                    }
                    if (i19 != 0) {
                        buttonLoadingState2 = ButtonLoadingState.NotLoading;
                    } else {
                        buttonLoadingState2 = buttonLoadingState;
                    }
                    C1852h c1852hM3073c6 = C1853i.m3073c(2045744365, true, new InterfaceC21238q<InterfaceC4280i, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt$LargeButton$buttonContent$1
                        @Override // p803oi.InterfaceC21238q
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC4280i interfaceC4280i10, InterfaceC25604n interfaceC25604n2, Integer num) {
                            invoke(interfaceC4280i10, interfaceC25604n2, num.intValue());
                            return Unit.f64582a;
                        }

                        public final void invoke(InterfaceC4280i modifier, InterfaceC25604n interfaceC25604n2, int i213) {
                            int i214;
                            C19981l.m26525g(modifier, "modifier");
                            if ((i213 & 6) == 0) {
                                i214 = i213 | (interfaceC25604n2.mo31809O(modifier) ? 4 : 2);
                            } else {
                                i214 = i213;
                            }
                            if ((i214 & 19) == 18 && interfaceC25604n2.mo31820j()) {
                                interfaceC25604n2.mo31803I();
                                return;
                            }
                            C4276e.a aVar = InterfaceC4274c.a.f14533n;
                            ButtonStyle buttonStyle9 = buttonStyle3;
                            String str4 = text;
                            String str5 = str2;
                            C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, aVar, interfaceC25604n2, 48);
                            int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
                            InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
                            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(modifier, interfaceC25604n2);
                            InterfaceC21000g.f68439I.getClass();
                            C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
                            if (interfaceC25604n2.mo31821k() == null) {
                                C4060K.m6155g();
                                throw null;
                            }
                            interfaceC25604n2.mo31801G();
                            if (interfaceC25604n2.mo31817g()) {
                                interfaceC25604n2.mo31802H(aVar2);
                            } else {
                                interfaceC25604n2.mo31828r();
                            }
                            C25528H1.m31692c(c5647zM8244a, InterfaceC21000g.a.f68445f, interfaceC25604n2);
                            C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n2);
                            C25528H1.m31690a(interfaceC25604n2, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
                            C25528H1.m31691b(interfaceC25604n2, InterfaceC21000g.a.f68447h);
                            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n2);
                            C23995S5.m30325b(str4, null, buttonStyle9.getTextColor(interfaceC25604n2, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AMSUIKitTheme.INSTANCE.getTypography(interfaceC25604n2, 6).getHeadline(), interfaceC25604n2, 0, 0, 131066);
                            interfaceC25604n2.mo31810P(50950760);
                            if (str5 != null) {
                                C23995S5.m30325b(str5, null, buttonStyle9.getTextColor(interfaceC25604n2, 0), C4303q.m6512k(6), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC25604n2, 24576, 0, 262122);
                            }
                            interfaceC25604n2.mo31804J();
                            interfaceC25604n2.mo31831u();
                        }
                    }, c25613qMo31819i);
                    if (str2 == null) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    c25613qMo31819i.mo31810P(-1633490746);
                    if ((458752 & i12) == 131072) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    if ((3670016 & i12) == 1048576) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    z15 = z14 | z13;
                    objMo31795A = c25613qMo31819i.mo31795A();
                    if (z15) {
                        objMo31795A = new C5892K(buttonLoadingState2, 3, onClick);
                        c25613qMo31819i.mo31830t(objMo31795A);
                    } else {
                        objMo31795A = new C5892K(buttonLoadingState2, 3, onClick);
                        c25613qMo31819i.mo31830t(objMo31795A);
                    }
                    c25613qMo31819i.m31917Y(false);
                    int i213 = (i12 & 112) | 196608;
                    int i214 = i12 >> 3;
                    boolean z117 = z11;
                    boolean z118 = z12;
                    ButtonStyle buttonStyle9 = buttonStyle3;
                    InterfaceC4280i interfaceC4280i10 = interfaceC4280i3;
                    LargeButton(z118, interfaceC4280i10, z117, buttonStyle9, (InterfaceC21222a) objMo31795A, C1853i.m3073c(-1746860526, true, new C162322(buttonLoadingState2, c1852hM3073c6, buttonStyle3), c25613qMo31819i), c25613qMo31819i, i213 | (i214 & 896) | (i214 & 7168), 0);
                    str3 = str2;
                    interfaceC4280i4 = interfaceC4280i10;
                    z16 = z117;
                    buttonLoadingState3 = buttonLoadingState2;
                    buttonStyle2 = buttonStyle9;
                } else {
                    if (i22 != 0) {
                        interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                    } else {
                        interfaceC4280i3 = interfaceC4280i2;
                    }
                    if (i13 != 0) {
                        str2 = null;
                    }
                    if (i15 != 0) {
                        z11 = true;
                    }
                    if (i17 != 0) {
                        buttonStyle3 = ButtonStyle.BezeledFilled.INSTANCE;
                    }
                    if (i19 != 0) {
                        buttonLoadingState2 = ButtonLoadingState.NotLoading;
                    } else {
                        buttonLoadingState2 = buttonLoadingState;
                    }
                    C1852h c1852hM3073c7 = C1853i.m3073c(2045744365, true, new InterfaceC21238q<InterfaceC4280i, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt$LargeButton$buttonContent$1
                        @Override // p803oi.InterfaceC21238q
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC4280i interfaceC4280i11, InterfaceC25604n interfaceC25604n2, Integer num) {
                            invoke(interfaceC4280i11, interfaceC25604n2, num.intValue());
                            return Unit.f64582a;
                        }

                        public final void invoke(InterfaceC4280i modifier, InterfaceC25604n interfaceC25604n2, int i215) {
                            int i216;
                            C19981l.m26525g(modifier, "modifier");
                            if ((i215 & 6) == 0) {
                                i216 = i215 | (interfaceC25604n2.mo31809O(modifier) ? 4 : 2);
                            } else {
                                i216 = i215;
                            }
                            if ((i216 & 19) == 18 && interfaceC25604n2.mo31820j()) {
                                interfaceC25604n2.mo31803I();
                                return;
                            }
                            C4276e.a aVar = InterfaceC4274c.a.f14533n;
                            ButtonStyle buttonStyle10 = buttonStyle3;
                            String str4 = text;
                            String str5 = str2;
                            C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, aVar, interfaceC25604n2, 48);
                            int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
                            InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
                            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(modifier, interfaceC25604n2);
                            InterfaceC21000g.f68439I.getClass();
                            C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
                            if (interfaceC25604n2.mo31821k() == null) {
                                C4060K.m6155g();
                                throw null;
                            }
                            interfaceC25604n2.mo31801G();
                            if (interfaceC25604n2.mo31817g()) {
                                interfaceC25604n2.mo31802H(aVar2);
                            } else {
                                interfaceC25604n2.mo31828r();
                            }
                            C25528H1.m31692c(c5647zM8244a, InterfaceC21000g.a.f68445f, interfaceC25604n2);
                            C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n2);
                            C25528H1.m31690a(interfaceC25604n2, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
                            C25528H1.m31691b(interfaceC25604n2, InterfaceC21000g.a.f68447h);
                            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n2);
                            C23995S5.m30325b(str4, null, buttonStyle10.getTextColor(interfaceC25604n2, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AMSUIKitTheme.INSTANCE.getTypography(interfaceC25604n2, 6).getHeadline(), interfaceC25604n2, 0, 0, 131066);
                            interfaceC25604n2.mo31810P(50950760);
                            if (str5 != null) {
                                C23995S5.m30325b(str5, null, buttonStyle10.getTextColor(interfaceC25604n2, 0), C4303q.m6512k(6), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC25604n2, 24576, 0, 262122);
                            }
                            interfaceC25604n2.mo31804J();
                            interfaceC25604n2.mo31831u();
                        }
                    }, c25613qMo31819i);
                    if (str2 == null) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    c25613qMo31819i.mo31810P(-1633490746);
                    if ((458752 & i12) == 131072) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    if ((3670016 & i12) == 1048576) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    z15 = z14 | z13;
                    objMo31795A = c25613qMo31819i.mo31795A();
                    if (z15) {
                        objMo31795A = new C5892K(buttonLoadingState2, 3, onClick);
                        c25613qMo31819i.mo31830t(objMo31795A);
                    } else {
                        objMo31795A = new C5892K(buttonLoadingState2, 3, onClick);
                        c25613qMo31819i.mo31830t(objMo31795A);
                    }
                    c25613qMo31819i.m31917Y(false);
                    int i215 = (i12 & 112) | 196608;
                    int i216 = i12 >> 3;
                    boolean z119 = z11;
                    boolean z1110 = z12;
                    ButtonStyle buttonStyle10 = buttonStyle3;
                    InterfaceC4280i interfaceC4280i11 = interfaceC4280i3;
                    LargeButton(z1110, interfaceC4280i11, z119, buttonStyle10, (InterfaceC21222a) objMo31795A, C1853i.m3073c(-1746860526, true, new C162322(buttonLoadingState2, c1852hM3073c7, buttonStyle3), c25613qMo31819i), c25613qMo31819i, i215 | (i216 & 896) | (i216 & 7168), 0);
                    str3 = str2;
                    interfaceC4280i4 = interfaceC4280i11;
                    z16 = z119;
                    buttonLoadingState3 = buttonLoadingState2;
                    buttonStyle2 = buttonStyle10;
                }
                c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.ui.components.v
                        @Override // p803oi.InterfaceC21237p
                        public final Object invoke(Object obj, Object obj2) {
                            int iIntValue = ((Integer) obj2).intValue();
                            String str4 = text;
                            InterfaceC21222a interfaceC21222a = onClick;
                            int i217 = i10;
                            int i218 = i11;
                            return LargeButtonKt.LargeButton$lambda$2(str4, interfaceC4280i4, str3, z16, buttonStyle2, buttonLoadingState3, interfaceC21222a, i217, i218, (InterfaceC25604n) obj, iIntValue);
                        }
                    };
                }
            }
            i12 |= C13449BR.showDescription;
            str2 = str;
            i15 = i11 & 8;
            if (i15 != 0) {
                if ((i10 & 3072) == 0) {
                    z11 = z10;
                    if (c25613qMo31819i.mo31813c(z11)) {
                        i16 = C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                    } else {
                        i16 = 1024;
                    }
                    i12 |= i16;
                }
                i17 = i11 & 16;
                if (i17 != 0) {
                    i12 |= 24576;
                } else if ((i10 & 24576) == 0) {
                    if ((32768 & i10) == 0) {
                        zMo31797C = c25613qMo31819i.mo31809O(buttonStyle3);
                    } else {
                        zMo31797C = c25613qMo31819i.mo31797C(buttonStyle3);
                    }
                    if (zMo31797C) {
                        i18 = C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                    } else {
                        i18 = C16311C.ROLE_FLAG_EASY_TO_READ;
                    }
                    i12 |= i18;
                }
                i19 = i11 & 32;
                if (i19 != 0) {
                    if ((i10 & 196608) == 0) {
                        if (buttonLoadingState == null) {
                            iOrdinal = -1;
                        } else {
                            iOrdinal = buttonLoadingState.ordinal();
                        }
                        if (c25613qMo31819i.mo31815e(iOrdinal)) {
                            i20 = 131072;
                        } else {
                            i20 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
                        }
                        i12 |= i20;
                    }
                    if ((i11 & 64) != 0) {
                        i12 |= 1572864;
                    } else if ((i10 & 1572864) == 0) {
                        if (c25613qMo31819i.mo31797C(onClick)) {
                            i21 = 1048576;
                        } else {
                            i21 = 524288;
                        }
                        i12 |= i21;
                    }
                    if ((599187 & i12) == 599186) {
                        if (i22 != 0) {
                            interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                        } else {
                            interfaceC4280i3 = interfaceC4280i2;
                        }
                        if (i13 != 0) {
                            str2 = null;
                        }
                        if (i15 != 0) {
                            z11 = true;
                        }
                        if (i17 != 0) {
                            buttonStyle3 = ButtonStyle.BezeledFilled.INSTANCE;
                        }
                        if (i19 != 0) {
                            buttonLoadingState2 = ButtonLoadingState.NotLoading;
                        } else {
                            buttonLoadingState2 = buttonLoadingState;
                        }
                        C1852h c1852hM3073c8 = C1853i.m3073c(2045744365, true, new InterfaceC21238q<InterfaceC4280i, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt$LargeButton$buttonContent$1
                            @Override // p803oi.InterfaceC21238q
                            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC4280i interfaceC4280i12, InterfaceC25604n interfaceC25604n2, Integer num) {
                                invoke(interfaceC4280i12, interfaceC25604n2, num.intValue());
                                return Unit.f64582a;
                            }

                            public final void invoke(InterfaceC4280i modifier, InterfaceC25604n interfaceC25604n2, int i217) {
                                int i218;
                                C19981l.m26525g(modifier, "modifier");
                                if ((i217 & 6) == 0) {
                                    i218 = i217 | (interfaceC25604n2.mo31809O(modifier) ? 4 : 2);
                                } else {
                                    i218 = i217;
                                }
                                if ((i218 & 19) == 18 && interfaceC25604n2.mo31820j()) {
                                    interfaceC25604n2.mo31803I();
                                    return;
                                }
                                C4276e.a aVar = InterfaceC4274c.a.f14533n;
                                ButtonStyle buttonStyle11 = buttonStyle3;
                                String str4 = text;
                                String str5 = str2;
                                C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, aVar, interfaceC25604n2, 48);
                                int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
                                InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
                                InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(modifier, interfaceC25604n2);
                                InterfaceC21000g.f68439I.getClass();
                                C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
                                if (interfaceC25604n2.mo31821k() == null) {
                                    C4060K.m6155g();
                                    throw null;
                                }
                                interfaceC25604n2.mo31801G();
                                if (interfaceC25604n2.mo31817g()) {
                                    interfaceC25604n2.mo31802H(aVar2);
                                } else {
                                    interfaceC25604n2.mo31828r();
                                }
                                C25528H1.m31692c(c5647zM8244a, InterfaceC21000g.a.f68445f, interfaceC25604n2);
                                C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n2);
                                C25528H1.m31690a(interfaceC25604n2, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
                                C25528H1.m31691b(interfaceC25604n2, InterfaceC21000g.a.f68447h);
                                C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n2);
                                C23995S5.m30325b(str4, null, buttonStyle11.getTextColor(interfaceC25604n2, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AMSUIKitTheme.INSTANCE.getTypography(interfaceC25604n2, 6).getHeadline(), interfaceC25604n2, 0, 0, 131066);
                                interfaceC25604n2.mo31810P(50950760);
                                if (str5 != null) {
                                    C23995S5.m30325b(str5, null, buttonStyle11.getTextColor(interfaceC25604n2, 0), C4303q.m6512k(6), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC25604n2, 24576, 0, 262122);
                                }
                                interfaceC25604n2.mo31804J();
                                interfaceC25604n2.mo31831u();
                            }
                        }, c25613qMo31819i);
                        if (str2 == null) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        c25613qMo31819i.mo31810P(-1633490746);
                        if ((458752 & i12) == 131072) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        if ((3670016 & i12) == 1048576) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        z15 = z14 | z13;
                        objMo31795A = c25613qMo31819i.mo31795A();
                        if (z15) {
                            objMo31795A = new C5892K(buttonLoadingState2, 3, onClick);
                            c25613qMo31819i.mo31830t(objMo31795A);
                        } else {
                            objMo31795A = new C5892K(buttonLoadingState2, 3, onClick);
                            c25613qMo31819i.mo31830t(objMo31795A);
                        }
                        c25613qMo31819i.m31917Y(false);
                        int i217 = (i12 & 112) | 196608;
                        int i218 = i12 >> 3;
                        boolean z1111 = z11;
                        boolean z1112 = z12;
                        ButtonStyle buttonStyle11 = buttonStyle3;
                        InterfaceC4280i interfaceC4280i12 = interfaceC4280i3;
                        LargeButton(z1112, interfaceC4280i12, z1111, buttonStyle11, (InterfaceC21222a) objMo31795A, C1853i.m3073c(-1746860526, true, new C162322(buttonLoadingState2, c1852hM3073c8, buttonStyle3), c25613qMo31819i), c25613qMo31819i, i217 | (i218 & 896) | (i218 & 7168), 0);
                        str3 = str2;
                        interfaceC4280i4 = interfaceC4280i12;
                        z16 = z1111;
                        buttonLoadingState3 = buttonLoadingState2;
                        buttonStyle2 = buttonStyle11;
                    } else {
                        if (i22 != 0) {
                            interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                        } else {
                            interfaceC4280i3 = interfaceC4280i2;
                        }
                        if (i13 != 0) {
                            str2 = null;
                        }
                        if (i15 != 0) {
                            z11 = true;
                        }
                        if (i17 != 0) {
                            buttonStyle3 = ButtonStyle.BezeledFilled.INSTANCE;
                        }
                        if (i19 != 0) {
                            buttonLoadingState2 = ButtonLoadingState.NotLoading;
                        } else {
                            buttonLoadingState2 = buttonLoadingState;
                        }
                        C1852h c1852hM3073c9 = C1853i.m3073c(2045744365, true, new InterfaceC21238q<InterfaceC4280i, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt$LargeButton$buttonContent$1
                            @Override // p803oi.InterfaceC21238q
                            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC4280i interfaceC4280i13, InterfaceC25604n interfaceC25604n2, Integer num) {
                                invoke(interfaceC4280i13, interfaceC25604n2, num.intValue());
                                return Unit.f64582a;
                            }

                            public final void invoke(InterfaceC4280i modifier, InterfaceC25604n interfaceC25604n2, int i219) {
                                int i2110;
                                C19981l.m26525g(modifier, "modifier");
                                if ((i219 & 6) == 0) {
                                    i2110 = i219 | (interfaceC25604n2.mo31809O(modifier) ? 4 : 2);
                                } else {
                                    i2110 = i219;
                                }
                                if ((i2110 & 19) == 18 && interfaceC25604n2.mo31820j()) {
                                    interfaceC25604n2.mo31803I();
                                    return;
                                }
                                C4276e.a aVar = InterfaceC4274c.a.f14533n;
                                ButtonStyle buttonStyle12 = buttonStyle3;
                                String str4 = text;
                                String str5 = str2;
                                C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, aVar, interfaceC25604n2, 48);
                                int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
                                InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
                                InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(modifier, interfaceC25604n2);
                                InterfaceC21000g.f68439I.getClass();
                                C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
                                if (interfaceC25604n2.mo31821k() == null) {
                                    C4060K.m6155g();
                                    throw null;
                                }
                                interfaceC25604n2.mo31801G();
                                if (interfaceC25604n2.mo31817g()) {
                                    interfaceC25604n2.mo31802H(aVar2);
                                } else {
                                    interfaceC25604n2.mo31828r();
                                }
                                C25528H1.m31692c(c5647zM8244a, InterfaceC21000g.a.f68445f, interfaceC25604n2);
                                C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n2);
                                C25528H1.m31690a(interfaceC25604n2, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
                                C25528H1.m31691b(interfaceC25604n2, InterfaceC21000g.a.f68447h);
                                C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n2);
                                C23995S5.m30325b(str4, null, buttonStyle12.getTextColor(interfaceC25604n2, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AMSUIKitTheme.INSTANCE.getTypography(interfaceC25604n2, 6).getHeadline(), interfaceC25604n2, 0, 0, 131066);
                                interfaceC25604n2.mo31810P(50950760);
                                if (str5 != null) {
                                    C23995S5.m30325b(str5, null, buttonStyle12.getTextColor(interfaceC25604n2, 0), C4303q.m6512k(6), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC25604n2, 24576, 0, 262122);
                                }
                                interfaceC25604n2.mo31804J();
                                interfaceC25604n2.mo31831u();
                            }
                        }, c25613qMo31819i);
                        if (str2 == null) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        c25613qMo31819i.mo31810P(-1633490746);
                        if ((458752 & i12) == 131072) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        if ((3670016 & i12) == 1048576) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        z15 = z14 | z13;
                        objMo31795A = c25613qMo31819i.mo31795A();
                        if (z15) {
                            objMo31795A = new C5892K(buttonLoadingState2, 3, onClick);
                            c25613qMo31819i.mo31830t(objMo31795A);
                        } else {
                            objMo31795A = new C5892K(buttonLoadingState2, 3, onClick);
                            c25613qMo31819i.mo31830t(objMo31795A);
                        }
                        c25613qMo31819i.m31917Y(false);
                        int i219 = (i12 & 112) | 196608;
                        int i2110 = i12 >> 3;
                        boolean z1113 = z11;
                        boolean z1114 = z12;
                        ButtonStyle buttonStyle12 = buttonStyle3;
                        InterfaceC4280i interfaceC4280i13 = interfaceC4280i3;
                        LargeButton(z1114, interfaceC4280i13, z1113, buttonStyle12, (InterfaceC21222a) objMo31795A, C1853i.m3073c(-1746860526, true, new C162322(buttonLoadingState2, c1852hM3073c9, buttonStyle3), c25613qMo31819i), c25613qMo31819i, i219 | (i2110 & 896) | (i2110 & 7168), 0);
                        str3 = str2;
                        interfaceC4280i4 = interfaceC4280i13;
                        z16 = z1113;
                        buttonLoadingState3 = buttonLoadingState2;
                        buttonStyle2 = buttonStyle12;
                    }
                    c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                    if (c25550s0M31919a0 != null) {
                        c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.ui.components.v
                            @Override // p803oi.InterfaceC21237p
                            public final Object invoke(Object obj, Object obj2) {
                                int iIntValue = ((Integer) obj2).intValue();
                                String str4 = text;
                                InterfaceC21222a interfaceC21222a = onClick;
                                int i2111 = i10;
                                int i2112 = i11;
                                return LargeButtonKt.LargeButton$lambda$2(str4, interfaceC4280i4, str3, z16, buttonStyle2, buttonLoadingState3, interfaceC21222a, i2111, i2112, (InterfaceC25604n) obj, iIntValue);
                            }
                        };
                    }
                }
                i12 |= 196608;
                if ((i11 & 64) != 0) {
                    i12 |= 1572864;
                } else if ((i10 & 1572864) == 0) {
                    if (c25613qMo31819i.mo31797C(onClick)) {
                        i21 = 1048576;
                    } else {
                        i21 = 524288;
                    }
                    i12 |= i21;
                }
                if ((599187 & i12) == 599186) {
                    if (i22 != 0) {
                        interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                    } else {
                        interfaceC4280i3 = interfaceC4280i2;
                    }
                    if (i13 != 0) {
                        str2 = null;
                    }
                    if (i15 != 0) {
                        z11 = true;
                    }
                    if (i17 != 0) {
                        buttonStyle3 = ButtonStyle.BezeledFilled.INSTANCE;
                    }
                    if (i19 != 0) {
                        buttonLoadingState2 = ButtonLoadingState.NotLoading;
                    } else {
                        buttonLoadingState2 = buttonLoadingState;
                    }
                    C1852h c1852hM3073c10 = C1853i.m3073c(2045744365, true, new InterfaceC21238q<InterfaceC4280i, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt$LargeButton$buttonContent$1
                        @Override // p803oi.InterfaceC21238q
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC4280i interfaceC4280i14, InterfaceC25604n interfaceC25604n2, Integer num) {
                            invoke(interfaceC4280i14, interfaceC25604n2, num.intValue());
                            return Unit.f64582a;
                        }

                        public final void invoke(InterfaceC4280i modifier, InterfaceC25604n interfaceC25604n2, int i2111) {
                            int i2112;
                            C19981l.m26525g(modifier, "modifier");
                            if ((i2111 & 6) == 0) {
                                i2112 = i2111 | (interfaceC25604n2.mo31809O(modifier) ? 4 : 2);
                            } else {
                                i2112 = i2111;
                            }
                            if ((i2112 & 19) == 18 && interfaceC25604n2.mo31820j()) {
                                interfaceC25604n2.mo31803I();
                                return;
                            }
                            C4276e.a aVar = InterfaceC4274c.a.f14533n;
                            ButtonStyle buttonStyle13 = buttonStyle3;
                            String str4 = text;
                            String str5 = str2;
                            C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, aVar, interfaceC25604n2, 48);
                            int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
                            InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
                            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(modifier, interfaceC25604n2);
                            InterfaceC21000g.f68439I.getClass();
                            C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
                            if (interfaceC25604n2.mo31821k() == null) {
                                C4060K.m6155g();
                                throw null;
                            }
                            interfaceC25604n2.mo31801G();
                            if (interfaceC25604n2.mo31817g()) {
                                interfaceC25604n2.mo31802H(aVar2);
                            } else {
                                interfaceC25604n2.mo31828r();
                            }
                            C25528H1.m31692c(c5647zM8244a, InterfaceC21000g.a.f68445f, interfaceC25604n2);
                            C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n2);
                            C25528H1.m31690a(interfaceC25604n2, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
                            C25528H1.m31691b(interfaceC25604n2, InterfaceC21000g.a.f68447h);
                            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n2);
                            C23995S5.m30325b(str4, null, buttonStyle13.getTextColor(interfaceC25604n2, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AMSUIKitTheme.INSTANCE.getTypography(interfaceC25604n2, 6).getHeadline(), interfaceC25604n2, 0, 0, 131066);
                            interfaceC25604n2.mo31810P(50950760);
                            if (str5 != null) {
                                C23995S5.m30325b(str5, null, buttonStyle13.getTextColor(interfaceC25604n2, 0), C4303q.m6512k(6), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC25604n2, 24576, 0, 262122);
                            }
                            interfaceC25604n2.mo31804J();
                            interfaceC25604n2.mo31831u();
                        }
                    }, c25613qMo31819i);
                    if (str2 == null) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    c25613qMo31819i.mo31810P(-1633490746);
                    if ((458752 & i12) == 131072) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    if ((3670016 & i12) == 1048576) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    z15 = z14 | z13;
                    objMo31795A = c25613qMo31819i.mo31795A();
                    if (z15) {
                        objMo31795A = new C5892K(buttonLoadingState2, 3, onClick);
                        c25613qMo31819i.mo31830t(objMo31795A);
                    } else {
                        objMo31795A = new C5892K(buttonLoadingState2, 3, onClick);
                        c25613qMo31819i.mo31830t(objMo31795A);
                    }
                    c25613qMo31819i.m31917Y(false);
                    int i2111 = (i12 & 112) | 196608;
                    int i2112 = i12 >> 3;
                    boolean z1115 = z11;
                    boolean z1116 = z12;
                    ButtonStyle buttonStyle13 = buttonStyle3;
                    InterfaceC4280i interfaceC4280i14 = interfaceC4280i3;
                    LargeButton(z1116, interfaceC4280i14, z1115, buttonStyle13, (InterfaceC21222a) objMo31795A, C1853i.m3073c(-1746860526, true, new C162322(buttonLoadingState2, c1852hM3073c10, buttonStyle3), c25613qMo31819i), c25613qMo31819i, i2111 | (i2112 & 896) | (i2112 & 7168), 0);
                    str3 = str2;
                    interfaceC4280i4 = interfaceC4280i14;
                    z16 = z1115;
                    buttonLoadingState3 = buttonLoadingState2;
                    buttonStyle2 = buttonStyle13;
                } else {
                    if (i22 != 0) {
                        interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                    } else {
                        interfaceC4280i3 = interfaceC4280i2;
                    }
                    if (i13 != 0) {
                        str2 = null;
                    }
                    if (i15 != 0) {
                        z11 = true;
                    }
                    if (i17 != 0) {
                        buttonStyle3 = ButtonStyle.BezeledFilled.INSTANCE;
                    }
                    if (i19 != 0) {
                        buttonLoadingState2 = ButtonLoadingState.NotLoading;
                    } else {
                        buttonLoadingState2 = buttonLoadingState;
                    }
                    C1852h c1852hM3073c11 = C1853i.m3073c(2045744365, true, new InterfaceC21238q<InterfaceC4280i, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt$LargeButton$buttonContent$1
                        @Override // p803oi.InterfaceC21238q
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC4280i interfaceC4280i15, InterfaceC25604n interfaceC25604n2, Integer num) {
                            invoke(interfaceC4280i15, interfaceC25604n2, num.intValue());
                            return Unit.f64582a;
                        }

                        public final void invoke(InterfaceC4280i modifier, InterfaceC25604n interfaceC25604n2, int i2113) {
                            int i2114;
                            C19981l.m26525g(modifier, "modifier");
                            if ((i2113 & 6) == 0) {
                                i2114 = i2113 | (interfaceC25604n2.mo31809O(modifier) ? 4 : 2);
                            } else {
                                i2114 = i2113;
                            }
                            if ((i2114 & 19) == 18 && interfaceC25604n2.mo31820j()) {
                                interfaceC25604n2.mo31803I();
                                return;
                            }
                            C4276e.a aVar = InterfaceC4274c.a.f14533n;
                            ButtonStyle buttonStyle14 = buttonStyle3;
                            String str4 = text;
                            String str5 = str2;
                            C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, aVar, interfaceC25604n2, 48);
                            int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
                            InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
                            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(modifier, interfaceC25604n2);
                            InterfaceC21000g.f68439I.getClass();
                            C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
                            if (interfaceC25604n2.mo31821k() == null) {
                                C4060K.m6155g();
                                throw null;
                            }
                            interfaceC25604n2.mo31801G();
                            if (interfaceC25604n2.mo31817g()) {
                                interfaceC25604n2.mo31802H(aVar2);
                            } else {
                                interfaceC25604n2.mo31828r();
                            }
                            C25528H1.m31692c(c5647zM8244a, InterfaceC21000g.a.f68445f, interfaceC25604n2);
                            C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n2);
                            C25528H1.m31690a(interfaceC25604n2, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
                            C25528H1.m31691b(interfaceC25604n2, InterfaceC21000g.a.f68447h);
                            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n2);
                            C23995S5.m30325b(str4, null, buttonStyle14.getTextColor(interfaceC25604n2, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AMSUIKitTheme.INSTANCE.getTypography(interfaceC25604n2, 6).getHeadline(), interfaceC25604n2, 0, 0, 131066);
                            interfaceC25604n2.mo31810P(50950760);
                            if (str5 != null) {
                                C23995S5.m30325b(str5, null, buttonStyle14.getTextColor(interfaceC25604n2, 0), C4303q.m6512k(6), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC25604n2, 24576, 0, 262122);
                            }
                            interfaceC25604n2.mo31804J();
                            interfaceC25604n2.mo31831u();
                        }
                    }, c25613qMo31819i);
                    if (str2 == null) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    c25613qMo31819i.mo31810P(-1633490746);
                    if ((458752 & i12) == 131072) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    if ((3670016 & i12) == 1048576) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    z15 = z14 | z13;
                    objMo31795A = c25613qMo31819i.mo31795A();
                    if (z15) {
                        objMo31795A = new C5892K(buttonLoadingState2, 3, onClick);
                        c25613qMo31819i.mo31830t(objMo31795A);
                    } else {
                        objMo31795A = new C5892K(buttonLoadingState2, 3, onClick);
                        c25613qMo31819i.mo31830t(objMo31795A);
                    }
                    c25613qMo31819i.m31917Y(false);
                    int i2113 = (i12 & 112) | 196608;
                    int i2114 = i12 >> 3;
                    boolean z1117 = z11;
                    boolean z1118 = z12;
                    ButtonStyle buttonStyle14 = buttonStyle3;
                    InterfaceC4280i interfaceC4280i15 = interfaceC4280i3;
                    LargeButton(z1118, interfaceC4280i15, z1117, buttonStyle14, (InterfaceC21222a) objMo31795A, C1853i.m3073c(-1746860526, true, new C162322(buttonLoadingState2, c1852hM3073c11, buttonStyle3), c25613qMo31819i), c25613qMo31819i, i2113 | (i2114 & 896) | (i2114 & 7168), 0);
                    str3 = str2;
                    interfaceC4280i4 = interfaceC4280i15;
                    z16 = z1117;
                    buttonLoadingState3 = buttonLoadingState2;
                    buttonStyle2 = buttonStyle14;
                }
                c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.ui.components.v
                        @Override // p803oi.InterfaceC21237p
                        public final Object invoke(Object obj, Object obj2) {
                            int iIntValue = ((Integer) obj2).intValue();
                            String str4 = text;
                            InterfaceC21222a interfaceC21222a = onClick;
                            int i2115 = i10;
                            int i2116 = i11;
                            return LargeButtonKt.LargeButton$lambda$2(str4, interfaceC4280i4, str3, z16, buttonStyle2, buttonLoadingState3, interfaceC21222a, i2115, i2116, (InterfaceC25604n) obj, iIntValue);
                        }
                    };
                }
            }
            i12 |= 3072;
            z11 = z10;
            i17 = i11 & 16;
            if (i17 != 0) {
                i12 |= 24576;
            } else if ((i10 & 24576) == 0) {
                if ((32768 & i10) == 0) {
                    zMo31797C = c25613qMo31819i.mo31809O(buttonStyle3);
                } else {
                    zMo31797C = c25613qMo31819i.mo31797C(buttonStyle3);
                }
                if (zMo31797C) {
                    i18 = C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                } else {
                    i18 = C16311C.ROLE_FLAG_EASY_TO_READ;
                }
                i12 |= i18;
            }
            i19 = i11 & 32;
            if (i19 != 0) {
                if ((i10 & 196608) == 0) {
                    if (buttonLoadingState == null) {
                        iOrdinal = -1;
                    } else {
                        iOrdinal = buttonLoadingState.ordinal();
                    }
                    if (c25613qMo31819i.mo31815e(iOrdinal)) {
                        i20 = 131072;
                    } else {
                        i20 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    }
                    i12 |= i20;
                }
                if ((i11 & 64) != 0) {
                    i12 |= 1572864;
                } else if ((i10 & 1572864) == 0) {
                    if (c25613qMo31819i.mo31797C(onClick)) {
                        i21 = 1048576;
                    } else {
                        i21 = 524288;
                    }
                    i12 |= i21;
                }
                if ((599187 & i12) == 599186) {
                    if (i22 != 0) {
                        interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                    } else {
                        interfaceC4280i3 = interfaceC4280i2;
                    }
                    if (i13 != 0) {
                        str2 = null;
                    }
                    if (i15 != 0) {
                        z11 = true;
                    }
                    if (i17 != 0) {
                        buttonStyle3 = ButtonStyle.BezeledFilled.INSTANCE;
                    }
                    if (i19 != 0) {
                        buttonLoadingState2 = ButtonLoadingState.NotLoading;
                    } else {
                        buttonLoadingState2 = buttonLoadingState;
                    }
                    C1852h c1852hM3073c12 = C1853i.m3073c(2045744365, true, new InterfaceC21238q<InterfaceC4280i, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt$LargeButton$buttonContent$1
                        @Override // p803oi.InterfaceC21238q
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC4280i interfaceC4280i16, InterfaceC25604n interfaceC25604n2, Integer num) {
                            invoke(interfaceC4280i16, interfaceC25604n2, num.intValue());
                            return Unit.f64582a;
                        }

                        public final void invoke(InterfaceC4280i modifier, InterfaceC25604n interfaceC25604n2, int i2115) {
                            int i2116;
                            C19981l.m26525g(modifier, "modifier");
                            if ((i2115 & 6) == 0) {
                                i2116 = i2115 | (interfaceC25604n2.mo31809O(modifier) ? 4 : 2);
                            } else {
                                i2116 = i2115;
                            }
                            if ((i2116 & 19) == 18 && interfaceC25604n2.mo31820j()) {
                                interfaceC25604n2.mo31803I();
                                return;
                            }
                            C4276e.a aVar = InterfaceC4274c.a.f14533n;
                            ButtonStyle buttonStyle15 = buttonStyle3;
                            String str4 = text;
                            String str5 = str2;
                            C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, aVar, interfaceC25604n2, 48);
                            int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
                            InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
                            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(modifier, interfaceC25604n2);
                            InterfaceC21000g.f68439I.getClass();
                            C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
                            if (interfaceC25604n2.mo31821k() == null) {
                                C4060K.m6155g();
                                throw null;
                            }
                            interfaceC25604n2.mo31801G();
                            if (interfaceC25604n2.mo31817g()) {
                                interfaceC25604n2.mo31802H(aVar2);
                            } else {
                                interfaceC25604n2.mo31828r();
                            }
                            C25528H1.m31692c(c5647zM8244a, InterfaceC21000g.a.f68445f, interfaceC25604n2);
                            C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n2);
                            C25528H1.m31690a(interfaceC25604n2, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
                            C25528H1.m31691b(interfaceC25604n2, InterfaceC21000g.a.f68447h);
                            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n2);
                            C23995S5.m30325b(str4, null, buttonStyle15.getTextColor(interfaceC25604n2, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AMSUIKitTheme.INSTANCE.getTypography(interfaceC25604n2, 6).getHeadline(), interfaceC25604n2, 0, 0, 131066);
                            interfaceC25604n2.mo31810P(50950760);
                            if (str5 != null) {
                                C23995S5.m30325b(str5, null, buttonStyle15.getTextColor(interfaceC25604n2, 0), C4303q.m6512k(6), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC25604n2, 24576, 0, 262122);
                            }
                            interfaceC25604n2.mo31804J();
                            interfaceC25604n2.mo31831u();
                        }
                    }, c25613qMo31819i);
                    if (str2 == null) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    c25613qMo31819i.mo31810P(-1633490746);
                    if ((458752 & i12) == 131072) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    if ((3670016 & i12) == 1048576) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    z15 = z14 | z13;
                    objMo31795A = c25613qMo31819i.mo31795A();
                    if (z15) {
                        objMo31795A = new C5892K(buttonLoadingState2, 3, onClick);
                        c25613qMo31819i.mo31830t(objMo31795A);
                    } else {
                        objMo31795A = new C5892K(buttonLoadingState2, 3, onClick);
                        c25613qMo31819i.mo31830t(objMo31795A);
                    }
                    c25613qMo31819i.m31917Y(false);
                    int i2115 = (i12 & 112) | 196608;
                    int i2116 = i12 >> 3;
                    boolean z1119 = z11;
                    boolean z11110 = z12;
                    ButtonStyle buttonStyle15 = buttonStyle3;
                    InterfaceC4280i interfaceC4280i16 = interfaceC4280i3;
                    LargeButton(z11110, interfaceC4280i16, z1119, buttonStyle15, (InterfaceC21222a) objMo31795A, C1853i.m3073c(-1746860526, true, new C162322(buttonLoadingState2, c1852hM3073c12, buttonStyle3), c25613qMo31819i), c25613qMo31819i, i2115 | (i2116 & 896) | (i2116 & 7168), 0);
                    str3 = str2;
                    interfaceC4280i4 = interfaceC4280i16;
                    z16 = z1119;
                    buttonLoadingState3 = buttonLoadingState2;
                    buttonStyle2 = buttonStyle15;
                } else {
                    if (i22 != 0) {
                        interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                    } else {
                        interfaceC4280i3 = interfaceC4280i2;
                    }
                    if (i13 != 0) {
                        str2 = null;
                    }
                    if (i15 != 0) {
                        z11 = true;
                    }
                    if (i17 != 0) {
                        buttonStyle3 = ButtonStyle.BezeledFilled.INSTANCE;
                    }
                    if (i19 != 0) {
                        buttonLoadingState2 = ButtonLoadingState.NotLoading;
                    } else {
                        buttonLoadingState2 = buttonLoadingState;
                    }
                    C1852h c1852hM3073c13 = C1853i.m3073c(2045744365, true, new InterfaceC21238q<InterfaceC4280i, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt$LargeButton$buttonContent$1
                        @Override // p803oi.InterfaceC21238q
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC4280i interfaceC4280i17, InterfaceC25604n interfaceC25604n2, Integer num) {
                            invoke(interfaceC4280i17, interfaceC25604n2, num.intValue());
                            return Unit.f64582a;
                        }

                        public final void invoke(InterfaceC4280i modifier, InterfaceC25604n interfaceC25604n2, int i2117) {
                            int i2118;
                            C19981l.m26525g(modifier, "modifier");
                            if ((i2117 & 6) == 0) {
                                i2118 = i2117 | (interfaceC25604n2.mo31809O(modifier) ? 4 : 2);
                            } else {
                                i2118 = i2117;
                            }
                            if ((i2118 & 19) == 18 && interfaceC25604n2.mo31820j()) {
                                interfaceC25604n2.mo31803I();
                                return;
                            }
                            C4276e.a aVar = InterfaceC4274c.a.f14533n;
                            ButtonStyle buttonStyle16 = buttonStyle3;
                            String str4 = text;
                            String str5 = str2;
                            C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, aVar, interfaceC25604n2, 48);
                            int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
                            InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
                            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(modifier, interfaceC25604n2);
                            InterfaceC21000g.f68439I.getClass();
                            C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
                            if (interfaceC25604n2.mo31821k() == null) {
                                C4060K.m6155g();
                                throw null;
                            }
                            interfaceC25604n2.mo31801G();
                            if (interfaceC25604n2.mo31817g()) {
                                interfaceC25604n2.mo31802H(aVar2);
                            } else {
                                interfaceC25604n2.mo31828r();
                            }
                            C25528H1.m31692c(c5647zM8244a, InterfaceC21000g.a.f68445f, interfaceC25604n2);
                            C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n2);
                            C25528H1.m31690a(interfaceC25604n2, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
                            C25528H1.m31691b(interfaceC25604n2, InterfaceC21000g.a.f68447h);
                            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n2);
                            C23995S5.m30325b(str4, null, buttonStyle16.getTextColor(interfaceC25604n2, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AMSUIKitTheme.INSTANCE.getTypography(interfaceC25604n2, 6).getHeadline(), interfaceC25604n2, 0, 0, 131066);
                            interfaceC25604n2.mo31810P(50950760);
                            if (str5 != null) {
                                C23995S5.m30325b(str5, null, buttonStyle16.getTextColor(interfaceC25604n2, 0), C4303q.m6512k(6), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC25604n2, 24576, 0, 262122);
                            }
                            interfaceC25604n2.mo31804J();
                            interfaceC25604n2.mo31831u();
                        }
                    }, c25613qMo31819i);
                    if (str2 == null) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    c25613qMo31819i.mo31810P(-1633490746);
                    if ((458752 & i12) == 131072) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    if ((3670016 & i12) == 1048576) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    z15 = z14 | z13;
                    objMo31795A = c25613qMo31819i.mo31795A();
                    if (z15) {
                        objMo31795A = new C5892K(buttonLoadingState2, 3, onClick);
                        c25613qMo31819i.mo31830t(objMo31795A);
                    } else {
                        objMo31795A = new C5892K(buttonLoadingState2, 3, onClick);
                        c25613qMo31819i.mo31830t(objMo31795A);
                    }
                    c25613qMo31819i.m31917Y(false);
                    int i2117 = (i12 & 112) | 196608;
                    int i2118 = i12 >> 3;
                    boolean z11111 = z11;
                    boolean z11112 = z12;
                    ButtonStyle buttonStyle16 = buttonStyle3;
                    InterfaceC4280i interfaceC4280i17 = interfaceC4280i3;
                    LargeButton(z11112, interfaceC4280i17, z11111, buttonStyle16, (InterfaceC21222a) objMo31795A, C1853i.m3073c(-1746860526, true, new C162322(buttonLoadingState2, c1852hM3073c13, buttonStyle3), c25613qMo31819i), c25613qMo31819i, i2117 | (i2118 & 896) | (i2118 & 7168), 0);
                    str3 = str2;
                    interfaceC4280i4 = interfaceC4280i17;
                    z16 = z11111;
                    buttonLoadingState3 = buttonLoadingState2;
                    buttonStyle2 = buttonStyle16;
                }
                c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.ui.components.v
                        @Override // p803oi.InterfaceC21237p
                        public final Object invoke(Object obj, Object obj2) {
                            int iIntValue = ((Integer) obj2).intValue();
                            String str4 = text;
                            InterfaceC21222a interfaceC21222a = onClick;
                            int i2119 = i10;
                            int i21110 = i11;
                            return LargeButtonKt.LargeButton$lambda$2(str4, interfaceC4280i4, str3, z16, buttonStyle2, buttonLoadingState3, interfaceC21222a, i2119, i21110, (InterfaceC25604n) obj, iIntValue);
                        }
                    };
                }
            }
            i12 |= 196608;
            if ((i11 & 64) != 0) {
                i12 |= 1572864;
            } else if ((i10 & 1572864) == 0) {
                if (c25613qMo31819i.mo31797C(onClick)) {
                    i21 = 1048576;
                } else {
                    i21 = 524288;
                }
                i12 |= i21;
            }
            if ((599187 & i12) == 599186) {
                if (i22 != 0) {
                    interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                } else {
                    interfaceC4280i3 = interfaceC4280i2;
                }
                if (i13 != 0) {
                    str2 = null;
                }
                if (i15 != 0) {
                    z11 = true;
                }
                if (i17 != 0) {
                    buttonStyle3 = ButtonStyle.BezeledFilled.INSTANCE;
                }
                if (i19 != 0) {
                    buttonLoadingState2 = ButtonLoadingState.NotLoading;
                } else {
                    buttonLoadingState2 = buttonLoadingState;
                }
                C1852h c1852hM3073c14 = C1853i.m3073c(2045744365, true, new InterfaceC21238q<InterfaceC4280i, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt$LargeButton$buttonContent$1
                    @Override // p803oi.InterfaceC21238q
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC4280i interfaceC4280i18, InterfaceC25604n interfaceC25604n2, Integer num) {
                        invoke(interfaceC4280i18, interfaceC25604n2, num.intValue());
                        return Unit.f64582a;
                    }

                    public final void invoke(InterfaceC4280i modifier, InterfaceC25604n interfaceC25604n2, int i2119) {
                        int i21110;
                        C19981l.m26525g(modifier, "modifier");
                        if ((i2119 & 6) == 0) {
                            i21110 = i2119 | (interfaceC25604n2.mo31809O(modifier) ? 4 : 2);
                        } else {
                            i21110 = i2119;
                        }
                        if ((i21110 & 19) == 18 && interfaceC25604n2.mo31820j()) {
                            interfaceC25604n2.mo31803I();
                            return;
                        }
                        C4276e.a aVar = InterfaceC4274c.a.f14533n;
                        ButtonStyle buttonStyle17 = buttonStyle3;
                        String str4 = text;
                        String str5 = str2;
                        C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, aVar, interfaceC25604n2, 48);
                        int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
                        InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
                        InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(modifier, interfaceC25604n2);
                        InterfaceC21000g.f68439I.getClass();
                        C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
                        if (interfaceC25604n2.mo31821k() == null) {
                            C4060K.m6155g();
                            throw null;
                        }
                        interfaceC25604n2.mo31801G();
                        if (interfaceC25604n2.mo31817g()) {
                            interfaceC25604n2.mo31802H(aVar2);
                        } else {
                            interfaceC25604n2.mo31828r();
                        }
                        C25528H1.m31692c(c5647zM8244a, InterfaceC21000g.a.f68445f, interfaceC25604n2);
                        C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n2);
                        C25528H1.m31690a(interfaceC25604n2, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
                        C25528H1.m31691b(interfaceC25604n2, InterfaceC21000g.a.f68447h);
                        C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n2);
                        C23995S5.m30325b(str4, null, buttonStyle17.getTextColor(interfaceC25604n2, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AMSUIKitTheme.INSTANCE.getTypography(interfaceC25604n2, 6).getHeadline(), interfaceC25604n2, 0, 0, 131066);
                        interfaceC25604n2.mo31810P(50950760);
                        if (str5 != null) {
                            C23995S5.m30325b(str5, null, buttonStyle17.getTextColor(interfaceC25604n2, 0), C4303q.m6512k(6), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC25604n2, 24576, 0, 262122);
                        }
                        interfaceC25604n2.mo31804J();
                        interfaceC25604n2.mo31831u();
                    }
                }, c25613qMo31819i);
                if (str2 == null) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                c25613qMo31819i.mo31810P(-1633490746);
                if ((458752 & i12) == 131072) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                if ((3670016 & i12) == 1048576) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                z15 = z14 | z13;
                objMo31795A = c25613qMo31819i.mo31795A();
                if (z15) {
                    objMo31795A = new C5892K(buttonLoadingState2, 3, onClick);
                    c25613qMo31819i.mo31830t(objMo31795A);
                } else {
                    objMo31795A = new C5892K(buttonLoadingState2, 3, onClick);
                    c25613qMo31819i.mo31830t(objMo31795A);
                }
                c25613qMo31819i.m31917Y(false);
                int i2119 = (i12 & 112) | 196608;
                int i21110 = i12 >> 3;
                boolean z11113 = z11;
                boolean z11114 = z12;
                ButtonStyle buttonStyle17 = buttonStyle3;
                InterfaceC4280i interfaceC4280i18 = interfaceC4280i3;
                LargeButton(z11114, interfaceC4280i18, z11113, buttonStyle17, (InterfaceC21222a) objMo31795A, C1853i.m3073c(-1746860526, true, new C162322(buttonLoadingState2, c1852hM3073c14, buttonStyle3), c25613qMo31819i), c25613qMo31819i, i2119 | (i21110 & 896) | (i21110 & 7168), 0);
                str3 = str2;
                interfaceC4280i4 = interfaceC4280i18;
                z16 = z11113;
                buttonLoadingState3 = buttonLoadingState2;
                buttonStyle2 = buttonStyle17;
            } else {
                if (i22 != 0) {
                    interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                } else {
                    interfaceC4280i3 = interfaceC4280i2;
                }
                if (i13 != 0) {
                    str2 = null;
                }
                if (i15 != 0) {
                    z11 = true;
                }
                if (i17 != 0) {
                    buttonStyle3 = ButtonStyle.BezeledFilled.INSTANCE;
                }
                if (i19 != 0) {
                    buttonLoadingState2 = ButtonLoadingState.NotLoading;
                } else {
                    buttonLoadingState2 = buttonLoadingState;
                }
                C1852h c1852hM3073c15 = C1853i.m3073c(2045744365, true, new InterfaceC21238q<InterfaceC4280i, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt$LargeButton$buttonContent$1
                    @Override // p803oi.InterfaceC21238q
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC4280i interfaceC4280i19, InterfaceC25604n interfaceC25604n2, Integer num) {
                        invoke(interfaceC4280i19, interfaceC25604n2, num.intValue());
                        return Unit.f64582a;
                    }

                    public final void invoke(InterfaceC4280i modifier, InterfaceC25604n interfaceC25604n2, int i21111) {
                        int i21112;
                        C19981l.m26525g(modifier, "modifier");
                        if ((i21111 & 6) == 0) {
                            i21112 = i21111 | (interfaceC25604n2.mo31809O(modifier) ? 4 : 2);
                        } else {
                            i21112 = i21111;
                        }
                        if ((i21112 & 19) == 18 && interfaceC25604n2.mo31820j()) {
                            interfaceC25604n2.mo31803I();
                            return;
                        }
                        C4276e.a aVar = InterfaceC4274c.a.f14533n;
                        ButtonStyle buttonStyle18 = buttonStyle3;
                        String str4 = text;
                        String str5 = str2;
                        C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, aVar, interfaceC25604n2, 48);
                        int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
                        InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
                        InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(modifier, interfaceC25604n2);
                        InterfaceC21000g.f68439I.getClass();
                        C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
                        if (interfaceC25604n2.mo31821k() == null) {
                            C4060K.m6155g();
                            throw null;
                        }
                        interfaceC25604n2.mo31801G();
                        if (interfaceC25604n2.mo31817g()) {
                            interfaceC25604n2.mo31802H(aVar2);
                        } else {
                            interfaceC25604n2.mo31828r();
                        }
                        C25528H1.m31692c(c5647zM8244a, InterfaceC21000g.a.f68445f, interfaceC25604n2);
                        C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n2);
                        C25528H1.m31690a(interfaceC25604n2, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
                        C25528H1.m31691b(interfaceC25604n2, InterfaceC21000g.a.f68447h);
                        C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n2);
                        C23995S5.m30325b(str4, null, buttonStyle18.getTextColor(interfaceC25604n2, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AMSUIKitTheme.INSTANCE.getTypography(interfaceC25604n2, 6).getHeadline(), interfaceC25604n2, 0, 0, 131066);
                        interfaceC25604n2.mo31810P(50950760);
                        if (str5 != null) {
                            C23995S5.m30325b(str5, null, buttonStyle18.getTextColor(interfaceC25604n2, 0), C4303q.m6512k(6), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC25604n2, 24576, 0, 262122);
                        }
                        interfaceC25604n2.mo31804J();
                        interfaceC25604n2.mo31831u();
                    }
                }, c25613qMo31819i);
                if (str2 == null) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                c25613qMo31819i.mo31810P(-1633490746);
                if ((458752 & i12) == 131072) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                if ((3670016 & i12) == 1048576) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                z15 = z14 | z13;
                objMo31795A = c25613qMo31819i.mo31795A();
                if (z15) {
                    objMo31795A = new C5892K(buttonLoadingState2, 3, onClick);
                    c25613qMo31819i.mo31830t(objMo31795A);
                } else {
                    objMo31795A = new C5892K(buttonLoadingState2, 3, onClick);
                    c25613qMo31819i.mo31830t(objMo31795A);
                }
                c25613qMo31819i.m31917Y(false);
                int i21111 = (i12 & 112) | 196608;
                int i21112 = i12 >> 3;
                boolean z11115 = z11;
                boolean z11116 = z12;
                ButtonStyle buttonStyle18 = buttonStyle3;
                InterfaceC4280i interfaceC4280i19 = interfaceC4280i3;
                LargeButton(z11116, interfaceC4280i19, z11115, buttonStyle18, (InterfaceC21222a) objMo31795A, C1853i.m3073c(-1746860526, true, new C162322(buttonLoadingState2, c1852hM3073c15, buttonStyle3), c25613qMo31819i), c25613qMo31819i, i21111 | (i21112 & 896) | (i21112 & 7168), 0);
                str3 = str2;
                interfaceC4280i4 = interfaceC4280i19;
                z16 = z11115;
                buttonLoadingState3 = buttonLoadingState2;
                buttonStyle2 = buttonStyle18;
            }
            c25550s0M31919a0 = c25613qMo31819i.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.ui.components.v
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        int iIntValue = ((Integer) obj2).intValue();
                        String str4 = text;
                        InterfaceC21222a interfaceC21222a = onClick;
                        int i21113 = i10;
                        int i21114 = i11;
                        return LargeButtonKt.LargeButton$lambda$2(str4, interfaceC4280i4, str3, z16, buttonStyle2, buttonLoadingState3, interfaceC21222a, i21113, i21114, (InterfaceC25604n) obj, iIntValue);
                    }
                };
            }
        }
        i12 |= 48;
        interfaceC4280i2 = interfaceC4280i;
        i13 = i11 & 4;
        if (i13 != 0) {
            if ((i10 & C13449BR.showDescription) == 0) {
                str2 = str;
                if (c25613qMo31819i.mo31809O(str2)) {
                    i14 = 256;
                } else {
                    i14 = 128;
                }
                i12 |= i14;
            }
            i15 = i11 & 8;
            if (i15 != 0) {
                if ((i10 & 3072) == 0) {
                    z11 = z10;
                    if (c25613qMo31819i.mo31813c(z11)) {
                        i16 = C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                    } else {
                        i16 = 1024;
                    }
                    i12 |= i16;
                }
                i17 = i11 & 16;
                if (i17 != 0) {
                    i12 |= 24576;
                } else if ((i10 & 24576) == 0) {
                    if ((32768 & i10) == 0) {
                        zMo31797C = c25613qMo31819i.mo31809O(buttonStyle3);
                    } else {
                        zMo31797C = c25613qMo31819i.mo31797C(buttonStyle3);
                    }
                    if (zMo31797C) {
                        i18 = C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                    } else {
                        i18 = C16311C.ROLE_FLAG_EASY_TO_READ;
                    }
                    i12 |= i18;
                }
                i19 = i11 & 32;
                if (i19 != 0) {
                    if ((i10 & 196608) == 0) {
                        if (buttonLoadingState == null) {
                            iOrdinal = -1;
                        } else {
                            iOrdinal = buttonLoadingState.ordinal();
                        }
                        if (c25613qMo31819i.mo31815e(iOrdinal)) {
                            i20 = 131072;
                        } else {
                            i20 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
                        }
                        i12 |= i20;
                    }
                    if ((i11 & 64) != 0) {
                        i12 |= 1572864;
                    } else if ((i10 & 1572864) == 0) {
                        if (c25613qMo31819i.mo31797C(onClick)) {
                            i21 = 1048576;
                        } else {
                            i21 = 524288;
                        }
                        i12 |= i21;
                    }
                    if ((599187 & i12) == 599186) {
                        if (i22 != 0) {
                            interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                        } else {
                            interfaceC4280i3 = interfaceC4280i2;
                        }
                        if (i13 != 0) {
                            str2 = null;
                        }
                        if (i15 != 0) {
                            z11 = true;
                        }
                        if (i17 != 0) {
                            buttonStyle3 = ButtonStyle.BezeledFilled.INSTANCE;
                        }
                        if (i19 != 0) {
                            buttonLoadingState2 = ButtonLoadingState.NotLoading;
                        } else {
                            buttonLoadingState2 = buttonLoadingState;
                        }
                        C1852h c1852hM3073c16 = C1853i.m3073c(2045744365, true, new InterfaceC21238q<InterfaceC4280i, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt$LargeButton$buttonContent$1
                            @Override // p803oi.InterfaceC21238q
                            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC4280i interfaceC4280i110, InterfaceC25604n interfaceC25604n2, Integer num) {
                                invoke(interfaceC4280i110, interfaceC25604n2, num.intValue());
                                return Unit.f64582a;
                            }

                            public final void invoke(InterfaceC4280i modifier, InterfaceC25604n interfaceC25604n2, int i21113) {
                                int i21114;
                                C19981l.m26525g(modifier, "modifier");
                                if ((i21113 & 6) == 0) {
                                    i21114 = i21113 | (interfaceC25604n2.mo31809O(modifier) ? 4 : 2);
                                } else {
                                    i21114 = i21113;
                                }
                                if ((i21114 & 19) == 18 && interfaceC25604n2.mo31820j()) {
                                    interfaceC25604n2.mo31803I();
                                    return;
                                }
                                C4276e.a aVar = InterfaceC4274c.a.f14533n;
                                ButtonStyle buttonStyle19 = buttonStyle3;
                                String str4 = text;
                                String str5 = str2;
                                C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, aVar, interfaceC25604n2, 48);
                                int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
                                InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
                                InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(modifier, interfaceC25604n2);
                                InterfaceC21000g.f68439I.getClass();
                                C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
                                if (interfaceC25604n2.mo31821k() == null) {
                                    C4060K.m6155g();
                                    throw null;
                                }
                                interfaceC25604n2.mo31801G();
                                if (interfaceC25604n2.mo31817g()) {
                                    interfaceC25604n2.mo31802H(aVar2);
                                } else {
                                    interfaceC25604n2.mo31828r();
                                }
                                C25528H1.m31692c(c5647zM8244a, InterfaceC21000g.a.f68445f, interfaceC25604n2);
                                C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n2);
                                C25528H1.m31690a(interfaceC25604n2, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
                                C25528H1.m31691b(interfaceC25604n2, InterfaceC21000g.a.f68447h);
                                C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n2);
                                C23995S5.m30325b(str4, null, buttonStyle19.getTextColor(interfaceC25604n2, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AMSUIKitTheme.INSTANCE.getTypography(interfaceC25604n2, 6).getHeadline(), interfaceC25604n2, 0, 0, 131066);
                                interfaceC25604n2.mo31810P(50950760);
                                if (str5 != null) {
                                    C23995S5.m30325b(str5, null, buttonStyle19.getTextColor(interfaceC25604n2, 0), C4303q.m6512k(6), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC25604n2, 24576, 0, 262122);
                                }
                                interfaceC25604n2.mo31804J();
                                interfaceC25604n2.mo31831u();
                            }
                        }, c25613qMo31819i);
                        if (str2 == null) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        c25613qMo31819i.mo31810P(-1633490746);
                        if ((458752 & i12) == 131072) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        if ((3670016 & i12) == 1048576) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        z15 = z14 | z13;
                        objMo31795A = c25613qMo31819i.mo31795A();
                        if (z15) {
                            objMo31795A = new C5892K(buttonLoadingState2, 3, onClick);
                            c25613qMo31819i.mo31830t(objMo31795A);
                        } else {
                            objMo31795A = new C5892K(buttonLoadingState2, 3, onClick);
                            c25613qMo31819i.mo31830t(objMo31795A);
                        }
                        c25613qMo31819i.m31917Y(false);
                        int i21113 = (i12 & 112) | 196608;
                        int i21114 = i12 >> 3;
                        boolean z11117 = z11;
                        boolean z11118 = z12;
                        ButtonStyle buttonStyle19 = buttonStyle3;
                        InterfaceC4280i interfaceC4280i110 = interfaceC4280i3;
                        LargeButton(z11118, interfaceC4280i110, z11117, buttonStyle19, (InterfaceC21222a) objMo31795A, C1853i.m3073c(-1746860526, true, new C162322(buttonLoadingState2, c1852hM3073c16, buttonStyle3), c25613qMo31819i), c25613qMo31819i, i21113 | (i21114 & 896) | (i21114 & 7168), 0);
                        str3 = str2;
                        interfaceC4280i4 = interfaceC4280i110;
                        z16 = z11117;
                        buttonLoadingState3 = buttonLoadingState2;
                        buttonStyle2 = buttonStyle19;
                    } else {
                        if (i22 != 0) {
                            interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                        } else {
                            interfaceC4280i3 = interfaceC4280i2;
                        }
                        if (i13 != 0) {
                            str2 = null;
                        }
                        if (i15 != 0) {
                            z11 = true;
                        }
                        if (i17 != 0) {
                            buttonStyle3 = ButtonStyle.BezeledFilled.INSTANCE;
                        }
                        if (i19 != 0) {
                            buttonLoadingState2 = ButtonLoadingState.NotLoading;
                        } else {
                            buttonLoadingState2 = buttonLoadingState;
                        }
                        C1852h c1852hM3073c17 = C1853i.m3073c(2045744365, true, new InterfaceC21238q<InterfaceC4280i, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt$LargeButton$buttonContent$1
                            @Override // p803oi.InterfaceC21238q
                            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC4280i interfaceC4280i111, InterfaceC25604n interfaceC25604n2, Integer num) {
                                invoke(interfaceC4280i111, interfaceC25604n2, num.intValue());
                                return Unit.f64582a;
                            }

                            public final void invoke(InterfaceC4280i modifier, InterfaceC25604n interfaceC25604n2, int i21115) {
                                int i21116;
                                C19981l.m26525g(modifier, "modifier");
                                if ((i21115 & 6) == 0) {
                                    i21116 = i21115 | (interfaceC25604n2.mo31809O(modifier) ? 4 : 2);
                                } else {
                                    i21116 = i21115;
                                }
                                if ((i21116 & 19) == 18 && interfaceC25604n2.mo31820j()) {
                                    interfaceC25604n2.mo31803I();
                                    return;
                                }
                                C4276e.a aVar = InterfaceC4274c.a.f14533n;
                                ButtonStyle buttonStyle110 = buttonStyle3;
                                String str4 = text;
                                String str5 = str2;
                                C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, aVar, interfaceC25604n2, 48);
                                int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
                                InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
                                InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(modifier, interfaceC25604n2);
                                InterfaceC21000g.f68439I.getClass();
                                C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
                                if (interfaceC25604n2.mo31821k() == null) {
                                    C4060K.m6155g();
                                    throw null;
                                }
                                interfaceC25604n2.mo31801G();
                                if (interfaceC25604n2.mo31817g()) {
                                    interfaceC25604n2.mo31802H(aVar2);
                                } else {
                                    interfaceC25604n2.mo31828r();
                                }
                                C25528H1.m31692c(c5647zM8244a, InterfaceC21000g.a.f68445f, interfaceC25604n2);
                                C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n2);
                                C25528H1.m31690a(interfaceC25604n2, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
                                C25528H1.m31691b(interfaceC25604n2, InterfaceC21000g.a.f68447h);
                                C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n2);
                                C23995S5.m30325b(str4, null, buttonStyle110.getTextColor(interfaceC25604n2, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AMSUIKitTheme.INSTANCE.getTypography(interfaceC25604n2, 6).getHeadline(), interfaceC25604n2, 0, 0, 131066);
                                interfaceC25604n2.mo31810P(50950760);
                                if (str5 != null) {
                                    C23995S5.m30325b(str5, null, buttonStyle110.getTextColor(interfaceC25604n2, 0), C4303q.m6512k(6), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC25604n2, 24576, 0, 262122);
                                }
                                interfaceC25604n2.mo31804J();
                                interfaceC25604n2.mo31831u();
                            }
                        }, c25613qMo31819i);
                        if (str2 == null) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        c25613qMo31819i.mo31810P(-1633490746);
                        if ((458752 & i12) == 131072) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        if ((3670016 & i12) == 1048576) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        z15 = z14 | z13;
                        objMo31795A = c25613qMo31819i.mo31795A();
                        if (z15) {
                            objMo31795A = new C5892K(buttonLoadingState2, 3, onClick);
                            c25613qMo31819i.mo31830t(objMo31795A);
                        } else {
                            objMo31795A = new C5892K(buttonLoadingState2, 3, onClick);
                            c25613qMo31819i.mo31830t(objMo31795A);
                        }
                        c25613qMo31819i.m31917Y(false);
                        int i21115 = (i12 & 112) | 196608;
                        int i21116 = i12 >> 3;
                        boolean z11119 = z11;
                        boolean z111110 = z12;
                        ButtonStyle buttonStyle110 = buttonStyle3;
                        InterfaceC4280i interfaceC4280i111 = interfaceC4280i3;
                        LargeButton(z111110, interfaceC4280i111, z11119, buttonStyle110, (InterfaceC21222a) objMo31795A, C1853i.m3073c(-1746860526, true, new C162322(buttonLoadingState2, c1852hM3073c17, buttonStyle3), c25613qMo31819i), c25613qMo31819i, i21115 | (i21116 & 896) | (i21116 & 7168), 0);
                        str3 = str2;
                        interfaceC4280i4 = interfaceC4280i111;
                        z16 = z11119;
                        buttonLoadingState3 = buttonLoadingState2;
                        buttonStyle2 = buttonStyle110;
                    }
                    c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                    if (c25550s0M31919a0 != null) {
                        c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.ui.components.v
                            @Override // p803oi.InterfaceC21237p
                            public final Object invoke(Object obj, Object obj2) {
                                int iIntValue = ((Integer) obj2).intValue();
                                String str4 = text;
                                InterfaceC21222a interfaceC21222a = onClick;
                                int i21117 = i10;
                                int i21118 = i11;
                                return LargeButtonKt.LargeButton$lambda$2(str4, interfaceC4280i4, str3, z16, buttonStyle2, buttonLoadingState3, interfaceC21222a, i21117, i21118, (InterfaceC25604n) obj, iIntValue);
                            }
                        };
                    }
                }
                i12 |= 196608;
                if ((i11 & 64) != 0) {
                    i12 |= 1572864;
                } else if ((i10 & 1572864) == 0) {
                    if (c25613qMo31819i.mo31797C(onClick)) {
                        i21 = 1048576;
                    } else {
                        i21 = 524288;
                    }
                    i12 |= i21;
                }
                if ((599187 & i12) == 599186) {
                    if (i22 != 0) {
                        interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                    } else {
                        interfaceC4280i3 = interfaceC4280i2;
                    }
                    if (i13 != 0) {
                        str2 = null;
                    }
                    if (i15 != 0) {
                        z11 = true;
                    }
                    if (i17 != 0) {
                        buttonStyle3 = ButtonStyle.BezeledFilled.INSTANCE;
                    }
                    if (i19 != 0) {
                        buttonLoadingState2 = ButtonLoadingState.NotLoading;
                    } else {
                        buttonLoadingState2 = buttonLoadingState;
                    }
                    C1852h c1852hM3073c18 = C1853i.m3073c(2045744365, true, new InterfaceC21238q<InterfaceC4280i, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt$LargeButton$buttonContent$1
                        @Override // p803oi.InterfaceC21238q
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC4280i interfaceC4280i112, InterfaceC25604n interfaceC25604n2, Integer num) {
                            invoke(interfaceC4280i112, interfaceC25604n2, num.intValue());
                            return Unit.f64582a;
                        }

                        public final void invoke(InterfaceC4280i modifier, InterfaceC25604n interfaceC25604n2, int i21117) {
                            int i21118;
                            C19981l.m26525g(modifier, "modifier");
                            if ((i21117 & 6) == 0) {
                                i21118 = i21117 | (interfaceC25604n2.mo31809O(modifier) ? 4 : 2);
                            } else {
                                i21118 = i21117;
                            }
                            if ((i21118 & 19) == 18 && interfaceC25604n2.mo31820j()) {
                                interfaceC25604n2.mo31803I();
                                return;
                            }
                            C4276e.a aVar = InterfaceC4274c.a.f14533n;
                            ButtonStyle buttonStyle111 = buttonStyle3;
                            String str4 = text;
                            String str5 = str2;
                            C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, aVar, interfaceC25604n2, 48);
                            int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
                            InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
                            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(modifier, interfaceC25604n2);
                            InterfaceC21000g.f68439I.getClass();
                            C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
                            if (interfaceC25604n2.mo31821k() == null) {
                                C4060K.m6155g();
                                throw null;
                            }
                            interfaceC25604n2.mo31801G();
                            if (interfaceC25604n2.mo31817g()) {
                                interfaceC25604n2.mo31802H(aVar2);
                            } else {
                                interfaceC25604n2.mo31828r();
                            }
                            C25528H1.m31692c(c5647zM8244a, InterfaceC21000g.a.f68445f, interfaceC25604n2);
                            C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n2);
                            C25528H1.m31690a(interfaceC25604n2, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
                            C25528H1.m31691b(interfaceC25604n2, InterfaceC21000g.a.f68447h);
                            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n2);
                            C23995S5.m30325b(str4, null, buttonStyle111.getTextColor(interfaceC25604n2, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AMSUIKitTheme.INSTANCE.getTypography(interfaceC25604n2, 6).getHeadline(), interfaceC25604n2, 0, 0, 131066);
                            interfaceC25604n2.mo31810P(50950760);
                            if (str5 != null) {
                                C23995S5.m30325b(str5, null, buttonStyle111.getTextColor(interfaceC25604n2, 0), C4303q.m6512k(6), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC25604n2, 24576, 0, 262122);
                            }
                            interfaceC25604n2.mo31804J();
                            interfaceC25604n2.mo31831u();
                        }
                    }, c25613qMo31819i);
                    if (str2 == null) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    c25613qMo31819i.mo31810P(-1633490746);
                    if ((458752 & i12) == 131072) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    if ((3670016 & i12) == 1048576) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    z15 = z14 | z13;
                    objMo31795A = c25613qMo31819i.mo31795A();
                    if (z15) {
                        objMo31795A = new C5892K(buttonLoadingState2, 3, onClick);
                        c25613qMo31819i.mo31830t(objMo31795A);
                    } else {
                        objMo31795A = new C5892K(buttonLoadingState2, 3, onClick);
                        c25613qMo31819i.mo31830t(objMo31795A);
                    }
                    c25613qMo31819i.m31917Y(false);
                    int i21117 = (i12 & 112) | 196608;
                    int i21118 = i12 >> 3;
                    boolean z111111 = z11;
                    boolean z111112 = z12;
                    ButtonStyle buttonStyle111 = buttonStyle3;
                    InterfaceC4280i interfaceC4280i112 = interfaceC4280i3;
                    LargeButton(z111112, interfaceC4280i112, z111111, buttonStyle111, (InterfaceC21222a) objMo31795A, C1853i.m3073c(-1746860526, true, new C162322(buttonLoadingState2, c1852hM3073c18, buttonStyle3), c25613qMo31819i), c25613qMo31819i, i21117 | (i21118 & 896) | (i21118 & 7168), 0);
                    str3 = str2;
                    interfaceC4280i4 = interfaceC4280i112;
                    z16 = z111111;
                    buttonLoadingState3 = buttonLoadingState2;
                    buttonStyle2 = buttonStyle111;
                } else {
                    if (i22 != 0) {
                        interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                    } else {
                        interfaceC4280i3 = interfaceC4280i2;
                    }
                    if (i13 != 0) {
                        str2 = null;
                    }
                    if (i15 != 0) {
                        z11 = true;
                    }
                    if (i17 != 0) {
                        buttonStyle3 = ButtonStyle.BezeledFilled.INSTANCE;
                    }
                    if (i19 != 0) {
                        buttonLoadingState2 = ButtonLoadingState.NotLoading;
                    } else {
                        buttonLoadingState2 = buttonLoadingState;
                    }
                    C1852h c1852hM3073c19 = C1853i.m3073c(2045744365, true, new InterfaceC21238q<InterfaceC4280i, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt$LargeButton$buttonContent$1
                        @Override // p803oi.InterfaceC21238q
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC4280i interfaceC4280i113, InterfaceC25604n interfaceC25604n2, Integer num) {
                            invoke(interfaceC4280i113, interfaceC25604n2, num.intValue());
                            return Unit.f64582a;
                        }

                        public final void invoke(InterfaceC4280i modifier, InterfaceC25604n interfaceC25604n2, int i21119) {
                            int i211110;
                            C19981l.m26525g(modifier, "modifier");
                            if ((i21119 & 6) == 0) {
                                i211110 = i21119 | (interfaceC25604n2.mo31809O(modifier) ? 4 : 2);
                            } else {
                                i211110 = i21119;
                            }
                            if ((i211110 & 19) == 18 && interfaceC25604n2.mo31820j()) {
                                interfaceC25604n2.mo31803I();
                                return;
                            }
                            C4276e.a aVar = InterfaceC4274c.a.f14533n;
                            ButtonStyle buttonStyle112 = buttonStyle3;
                            String str4 = text;
                            String str5 = str2;
                            C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, aVar, interfaceC25604n2, 48);
                            int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
                            InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
                            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(modifier, interfaceC25604n2);
                            InterfaceC21000g.f68439I.getClass();
                            C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
                            if (interfaceC25604n2.mo31821k() == null) {
                                C4060K.m6155g();
                                throw null;
                            }
                            interfaceC25604n2.mo31801G();
                            if (interfaceC25604n2.mo31817g()) {
                                interfaceC25604n2.mo31802H(aVar2);
                            } else {
                                interfaceC25604n2.mo31828r();
                            }
                            C25528H1.m31692c(c5647zM8244a, InterfaceC21000g.a.f68445f, interfaceC25604n2);
                            C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n2);
                            C25528H1.m31690a(interfaceC25604n2, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
                            C25528H1.m31691b(interfaceC25604n2, InterfaceC21000g.a.f68447h);
                            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n2);
                            C23995S5.m30325b(str4, null, buttonStyle112.getTextColor(interfaceC25604n2, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AMSUIKitTheme.INSTANCE.getTypography(interfaceC25604n2, 6).getHeadline(), interfaceC25604n2, 0, 0, 131066);
                            interfaceC25604n2.mo31810P(50950760);
                            if (str5 != null) {
                                C23995S5.m30325b(str5, null, buttonStyle112.getTextColor(interfaceC25604n2, 0), C4303q.m6512k(6), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC25604n2, 24576, 0, 262122);
                            }
                            interfaceC25604n2.mo31804J();
                            interfaceC25604n2.mo31831u();
                        }
                    }, c25613qMo31819i);
                    if (str2 == null) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    c25613qMo31819i.mo31810P(-1633490746);
                    if ((458752 & i12) == 131072) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    if ((3670016 & i12) == 1048576) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    z15 = z14 | z13;
                    objMo31795A = c25613qMo31819i.mo31795A();
                    if (z15) {
                        objMo31795A = new C5892K(buttonLoadingState2, 3, onClick);
                        c25613qMo31819i.mo31830t(objMo31795A);
                    } else {
                        objMo31795A = new C5892K(buttonLoadingState2, 3, onClick);
                        c25613qMo31819i.mo31830t(objMo31795A);
                    }
                    c25613qMo31819i.m31917Y(false);
                    int i21119 = (i12 & 112) | 196608;
                    int i211110 = i12 >> 3;
                    boolean z111113 = z11;
                    boolean z111114 = z12;
                    ButtonStyle buttonStyle112 = buttonStyle3;
                    InterfaceC4280i interfaceC4280i113 = interfaceC4280i3;
                    LargeButton(z111114, interfaceC4280i113, z111113, buttonStyle112, (InterfaceC21222a) objMo31795A, C1853i.m3073c(-1746860526, true, new C162322(buttonLoadingState2, c1852hM3073c19, buttonStyle3), c25613qMo31819i), c25613qMo31819i, i21119 | (i211110 & 896) | (i211110 & 7168), 0);
                    str3 = str2;
                    interfaceC4280i4 = interfaceC4280i113;
                    z16 = z111113;
                    buttonLoadingState3 = buttonLoadingState2;
                    buttonStyle2 = buttonStyle112;
                }
                c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.ui.components.v
                        @Override // p803oi.InterfaceC21237p
                        public final Object invoke(Object obj, Object obj2) {
                            int iIntValue = ((Integer) obj2).intValue();
                            String str4 = text;
                            InterfaceC21222a interfaceC21222a = onClick;
                            int i211111 = i10;
                            int i211112 = i11;
                            return LargeButtonKt.LargeButton$lambda$2(str4, interfaceC4280i4, str3, z16, buttonStyle2, buttonLoadingState3, interfaceC21222a, i211111, i211112, (InterfaceC25604n) obj, iIntValue);
                        }
                    };
                }
            }
            i12 |= 3072;
            z11 = z10;
            i17 = i11 & 16;
            if (i17 != 0) {
                i12 |= 24576;
            } else if ((i10 & 24576) == 0) {
                if ((32768 & i10) == 0) {
                    zMo31797C = c25613qMo31819i.mo31809O(buttonStyle3);
                } else {
                    zMo31797C = c25613qMo31819i.mo31797C(buttonStyle3);
                }
                if (zMo31797C) {
                    i18 = C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                } else {
                    i18 = C16311C.ROLE_FLAG_EASY_TO_READ;
                }
                i12 |= i18;
            }
            i19 = i11 & 32;
            if (i19 != 0) {
                if ((i10 & 196608) == 0) {
                    if (buttonLoadingState == null) {
                        iOrdinal = -1;
                    } else {
                        iOrdinal = buttonLoadingState.ordinal();
                    }
                    if (c25613qMo31819i.mo31815e(iOrdinal)) {
                        i20 = 131072;
                    } else {
                        i20 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    }
                    i12 |= i20;
                }
                if ((i11 & 64) != 0) {
                    i12 |= 1572864;
                } else if ((i10 & 1572864) == 0) {
                    if (c25613qMo31819i.mo31797C(onClick)) {
                        i21 = 1048576;
                    } else {
                        i21 = 524288;
                    }
                    i12 |= i21;
                }
                if ((599187 & i12) == 599186) {
                    if (i22 != 0) {
                        interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                    } else {
                        interfaceC4280i3 = interfaceC4280i2;
                    }
                    if (i13 != 0) {
                        str2 = null;
                    }
                    if (i15 != 0) {
                        z11 = true;
                    }
                    if (i17 != 0) {
                        buttonStyle3 = ButtonStyle.BezeledFilled.INSTANCE;
                    }
                    if (i19 != 0) {
                        buttonLoadingState2 = ButtonLoadingState.NotLoading;
                    } else {
                        buttonLoadingState2 = buttonLoadingState;
                    }
                    C1852h c1852hM3073c110 = C1853i.m3073c(2045744365, true, new InterfaceC21238q<InterfaceC4280i, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt$LargeButton$buttonContent$1
                        @Override // p803oi.InterfaceC21238q
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC4280i interfaceC4280i114, InterfaceC25604n interfaceC25604n2, Integer num) {
                            invoke(interfaceC4280i114, interfaceC25604n2, num.intValue());
                            return Unit.f64582a;
                        }

                        public final void invoke(InterfaceC4280i modifier, InterfaceC25604n interfaceC25604n2, int i211111) {
                            int i211112;
                            C19981l.m26525g(modifier, "modifier");
                            if ((i211111 & 6) == 0) {
                                i211112 = i211111 | (interfaceC25604n2.mo31809O(modifier) ? 4 : 2);
                            } else {
                                i211112 = i211111;
                            }
                            if ((i211112 & 19) == 18 && interfaceC25604n2.mo31820j()) {
                                interfaceC25604n2.mo31803I();
                                return;
                            }
                            C4276e.a aVar = InterfaceC4274c.a.f14533n;
                            ButtonStyle buttonStyle113 = buttonStyle3;
                            String str4 = text;
                            String str5 = str2;
                            C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, aVar, interfaceC25604n2, 48);
                            int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
                            InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
                            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(modifier, interfaceC25604n2);
                            InterfaceC21000g.f68439I.getClass();
                            C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
                            if (interfaceC25604n2.mo31821k() == null) {
                                C4060K.m6155g();
                                throw null;
                            }
                            interfaceC25604n2.mo31801G();
                            if (interfaceC25604n2.mo31817g()) {
                                interfaceC25604n2.mo31802H(aVar2);
                            } else {
                                interfaceC25604n2.mo31828r();
                            }
                            C25528H1.m31692c(c5647zM8244a, InterfaceC21000g.a.f68445f, interfaceC25604n2);
                            C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n2);
                            C25528H1.m31690a(interfaceC25604n2, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
                            C25528H1.m31691b(interfaceC25604n2, InterfaceC21000g.a.f68447h);
                            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n2);
                            C23995S5.m30325b(str4, null, buttonStyle113.getTextColor(interfaceC25604n2, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AMSUIKitTheme.INSTANCE.getTypography(interfaceC25604n2, 6).getHeadline(), interfaceC25604n2, 0, 0, 131066);
                            interfaceC25604n2.mo31810P(50950760);
                            if (str5 != null) {
                                C23995S5.m30325b(str5, null, buttonStyle113.getTextColor(interfaceC25604n2, 0), C4303q.m6512k(6), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC25604n2, 24576, 0, 262122);
                            }
                            interfaceC25604n2.mo31804J();
                            interfaceC25604n2.mo31831u();
                        }
                    }, c25613qMo31819i);
                    if (str2 == null) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    c25613qMo31819i.mo31810P(-1633490746);
                    if ((458752 & i12) == 131072) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    if ((3670016 & i12) == 1048576) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    z15 = z14 | z13;
                    objMo31795A = c25613qMo31819i.mo31795A();
                    if (z15) {
                        objMo31795A = new C5892K(buttonLoadingState2, 3, onClick);
                        c25613qMo31819i.mo31830t(objMo31795A);
                    } else {
                        objMo31795A = new C5892K(buttonLoadingState2, 3, onClick);
                        c25613qMo31819i.mo31830t(objMo31795A);
                    }
                    c25613qMo31819i.m31917Y(false);
                    int i211111 = (i12 & 112) | 196608;
                    int i211112 = i12 >> 3;
                    boolean z111115 = z11;
                    boolean z111116 = z12;
                    ButtonStyle buttonStyle113 = buttonStyle3;
                    InterfaceC4280i interfaceC4280i114 = interfaceC4280i3;
                    LargeButton(z111116, interfaceC4280i114, z111115, buttonStyle113, (InterfaceC21222a) objMo31795A, C1853i.m3073c(-1746860526, true, new C162322(buttonLoadingState2, c1852hM3073c110, buttonStyle3), c25613qMo31819i), c25613qMo31819i, i211111 | (i211112 & 896) | (i211112 & 7168), 0);
                    str3 = str2;
                    interfaceC4280i4 = interfaceC4280i114;
                    z16 = z111115;
                    buttonLoadingState3 = buttonLoadingState2;
                    buttonStyle2 = buttonStyle113;
                } else {
                    if (i22 != 0) {
                        interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                    } else {
                        interfaceC4280i3 = interfaceC4280i2;
                    }
                    if (i13 != 0) {
                        str2 = null;
                    }
                    if (i15 != 0) {
                        z11 = true;
                    }
                    if (i17 != 0) {
                        buttonStyle3 = ButtonStyle.BezeledFilled.INSTANCE;
                    }
                    if (i19 != 0) {
                        buttonLoadingState2 = ButtonLoadingState.NotLoading;
                    } else {
                        buttonLoadingState2 = buttonLoadingState;
                    }
                    C1852h c1852hM3073c111 = C1853i.m3073c(2045744365, true, new InterfaceC21238q<InterfaceC4280i, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt$LargeButton$buttonContent$1
                        @Override // p803oi.InterfaceC21238q
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC4280i interfaceC4280i115, InterfaceC25604n interfaceC25604n2, Integer num) {
                            invoke(interfaceC4280i115, interfaceC25604n2, num.intValue());
                            return Unit.f64582a;
                        }

                        public final void invoke(InterfaceC4280i modifier, InterfaceC25604n interfaceC25604n2, int i211113) {
                            int i211114;
                            C19981l.m26525g(modifier, "modifier");
                            if ((i211113 & 6) == 0) {
                                i211114 = i211113 | (interfaceC25604n2.mo31809O(modifier) ? 4 : 2);
                            } else {
                                i211114 = i211113;
                            }
                            if ((i211114 & 19) == 18 && interfaceC25604n2.mo31820j()) {
                                interfaceC25604n2.mo31803I();
                                return;
                            }
                            C4276e.a aVar = InterfaceC4274c.a.f14533n;
                            ButtonStyle buttonStyle114 = buttonStyle3;
                            String str4 = text;
                            String str5 = str2;
                            C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, aVar, interfaceC25604n2, 48);
                            int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
                            InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
                            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(modifier, interfaceC25604n2);
                            InterfaceC21000g.f68439I.getClass();
                            C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
                            if (interfaceC25604n2.mo31821k() == null) {
                                C4060K.m6155g();
                                throw null;
                            }
                            interfaceC25604n2.mo31801G();
                            if (interfaceC25604n2.mo31817g()) {
                                interfaceC25604n2.mo31802H(aVar2);
                            } else {
                                interfaceC25604n2.mo31828r();
                            }
                            C25528H1.m31692c(c5647zM8244a, InterfaceC21000g.a.f68445f, interfaceC25604n2);
                            C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n2);
                            C25528H1.m31690a(interfaceC25604n2, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
                            C25528H1.m31691b(interfaceC25604n2, InterfaceC21000g.a.f68447h);
                            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n2);
                            C23995S5.m30325b(str4, null, buttonStyle114.getTextColor(interfaceC25604n2, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AMSUIKitTheme.INSTANCE.getTypography(interfaceC25604n2, 6).getHeadline(), interfaceC25604n2, 0, 0, 131066);
                            interfaceC25604n2.mo31810P(50950760);
                            if (str5 != null) {
                                C23995S5.m30325b(str5, null, buttonStyle114.getTextColor(interfaceC25604n2, 0), C4303q.m6512k(6), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC25604n2, 24576, 0, 262122);
                            }
                            interfaceC25604n2.mo31804J();
                            interfaceC25604n2.mo31831u();
                        }
                    }, c25613qMo31819i);
                    if (str2 == null) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    c25613qMo31819i.mo31810P(-1633490746);
                    if ((458752 & i12) == 131072) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    if ((3670016 & i12) == 1048576) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    z15 = z14 | z13;
                    objMo31795A = c25613qMo31819i.mo31795A();
                    if (z15) {
                        objMo31795A = new C5892K(buttonLoadingState2, 3, onClick);
                        c25613qMo31819i.mo31830t(objMo31795A);
                    } else {
                        objMo31795A = new C5892K(buttonLoadingState2, 3, onClick);
                        c25613qMo31819i.mo31830t(objMo31795A);
                    }
                    c25613qMo31819i.m31917Y(false);
                    int i211113 = (i12 & 112) | 196608;
                    int i211114 = i12 >> 3;
                    boolean z111117 = z11;
                    boolean z111118 = z12;
                    ButtonStyle buttonStyle114 = buttonStyle3;
                    InterfaceC4280i interfaceC4280i115 = interfaceC4280i3;
                    LargeButton(z111118, interfaceC4280i115, z111117, buttonStyle114, (InterfaceC21222a) objMo31795A, C1853i.m3073c(-1746860526, true, new C162322(buttonLoadingState2, c1852hM3073c111, buttonStyle3), c25613qMo31819i), c25613qMo31819i, i211113 | (i211114 & 896) | (i211114 & 7168), 0);
                    str3 = str2;
                    interfaceC4280i4 = interfaceC4280i115;
                    z16 = z111117;
                    buttonLoadingState3 = buttonLoadingState2;
                    buttonStyle2 = buttonStyle114;
                }
                c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.ui.components.v
                        @Override // p803oi.InterfaceC21237p
                        public final Object invoke(Object obj, Object obj2) {
                            int iIntValue = ((Integer) obj2).intValue();
                            String str4 = text;
                            InterfaceC21222a interfaceC21222a = onClick;
                            int i211115 = i10;
                            int i211116 = i11;
                            return LargeButtonKt.LargeButton$lambda$2(str4, interfaceC4280i4, str3, z16, buttonStyle2, buttonLoadingState3, interfaceC21222a, i211115, i211116, (InterfaceC25604n) obj, iIntValue);
                        }
                    };
                }
            }
            i12 |= 196608;
            if ((i11 & 64) != 0) {
                i12 |= 1572864;
            } else if ((i10 & 1572864) == 0) {
                if (c25613qMo31819i.mo31797C(onClick)) {
                    i21 = 1048576;
                } else {
                    i21 = 524288;
                }
                i12 |= i21;
            }
            if ((599187 & i12) == 599186) {
                if (i22 != 0) {
                    interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                } else {
                    interfaceC4280i3 = interfaceC4280i2;
                }
                if (i13 != 0) {
                    str2 = null;
                }
                if (i15 != 0) {
                    z11 = true;
                }
                if (i17 != 0) {
                    buttonStyle3 = ButtonStyle.BezeledFilled.INSTANCE;
                }
                if (i19 != 0) {
                    buttonLoadingState2 = ButtonLoadingState.NotLoading;
                } else {
                    buttonLoadingState2 = buttonLoadingState;
                }
                C1852h c1852hM3073c112 = C1853i.m3073c(2045744365, true, new InterfaceC21238q<InterfaceC4280i, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt$LargeButton$buttonContent$1
                    @Override // p803oi.InterfaceC21238q
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC4280i interfaceC4280i116, InterfaceC25604n interfaceC25604n2, Integer num) {
                        invoke(interfaceC4280i116, interfaceC25604n2, num.intValue());
                        return Unit.f64582a;
                    }

                    public final void invoke(InterfaceC4280i modifier, InterfaceC25604n interfaceC25604n2, int i211115) {
                        int i211116;
                        C19981l.m26525g(modifier, "modifier");
                        if ((i211115 & 6) == 0) {
                            i211116 = i211115 | (interfaceC25604n2.mo31809O(modifier) ? 4 : 2);
                        } else {
                            i211116 = i211115;
                        }
                        if ((i211116 & 19) == 18 && interfaceC25604n2.mo31820j()) {
                            interfaceC25604n2.mo31803I();
                            return;
                        }
                        C4276e.a aVar = InterfaceC4274c.a.f14533n;
                        ButtonStyle buttonStyle115 = buttonStyle3;
                        String str4 = text;
                        String str5 = str2;
                        C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, aVar, interfaceC25604n2, 48);
                        int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
                        InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
                        InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(modifier, interfaceC25604n2);
                        InterfaceC21000g.f68439I.getClass();
                        C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
                        if (interfaceC25604n2.mo31821k() == null) {
                            C4060K.m6155g();
                            throw null;
                        }
                        interfaceC25604n2.mo31801G();
                        if (interfaceC25604n2.mo31817g()) {
                            interfaceC25604n2.mo31802H(aVar2);
                        } else {
                            interfaceC25604n2.mo31828r();
                        }
                        C25528H1.m31692c(c5647zM8244a, InterfaceC21000g.a.f68445f, interfaceC25604n2);
                        C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n2);
                        C25528H1.m31690a(interfaceC25604n2, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
                        C25528H1.m31691b(interfaceC25604n2, InterfaceC21000g.a.f68447h);
                        C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n2);
                        C23995S5.m30325b(str4, null, buttonStyle115.getTextColor(interfaceC25604n2, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AMSUIKitTheme.INSTANCE.getTypography(interfaceC25604n2, 6).getHeadline(), interfaceC25604n2, 0, 0, 131066);
                        interfaceC25604n2.mo31810P(50950760);
                        if (str5 != null) {
                            C23995S5.m30325b(str5, null, buttonStyle115.getTextColor(interfaceC25604n2, 0), C4303q.m6512k(6), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC25604n2, 24576, 0, 262122);
                        }
                        interfaceC25604n2.mo31804J();
                        interfaceC25604n2.mo31831u();
                    }
                }, c25613qMo31819i);
                if (str2 == null) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                c25613qMo31819i.mo31810P(-1633490746);
                if ((458752 & i12) == 131072) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                if ((3670016 & i12) == 1048576) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                z15 = z14 | z13;
                objMo31795A = c25613qMo31819i.mo31795A();
                if (z15) {
                    objMo31795A = new C5892K(buttonLoadingState2, 3, onClick);
                    c25613qMo31819i.mo31830t(objMo31795A);
                } else {
                    objMo31795A = new C5892K(buttonLoadingState2, 3, onClick);
                    c25613qMo31819i.mo31830t(objMo31795A);
                }
                c25613qMo31819i.m31917Y(false);
                int i211115 = (i12 & 112) | 196608;
                int i211116 = i12 >> 3;
                boolean z111119 = z11;
                boolean z1111110 = z12;
                ButtonStyle buttonStyle115 = buttonStyle3;
                InterfaceC4280i interfaceC4280i116 = interfaceC4280i3;
                LargeButton(z1111110, interfaceC4280i116, z111119, buttonStyle115, (InterfaceC21222a) objMo31795A, C1853i.m3073c(-1746860526, true, new C162322(buttonLoadingState2, c1852hM3073c112, buttonStyle3), c25613qMo31819i), c25613qMo31819i, i211115 | (i211116 & 896) | (i211116 & 7168), 0);
                str3 = str2;
                interfaceC4280i4 = interfaceC4280i116;
                z16 = z111119;
                buttonLoadingState3 = buttonLoadingState2;
                buttonStyle2 = buttonStyle115;
            } else {
                if (i22 != 0) {
                    interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                } else {
                    interfaceC4280i3 = interfaceC4280i2;
                }
                if (i13 != 0) {
                    str2 = null;
                }
                if (i15 != 0) {
                    z11 = true;
                }
                if (i17 != 0) {
                    buttonStyle3 = ButtonStyle.BezeledFilled.INSTANCE;
                }
                if (i19 != 0) {
                    buttonLoadingState2 = ButtonLoadingState.NotLoading;
                } else {
                    buttonLoadingState2 = buttonLoadingState;
                }
                C1852h c1852hM3073c113 = C1853i.m3073c(2045744365, true, new InterfaceC21238q<InterfaceC4280i, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt$LargeButton$buttonContent$1
                    @Override // p803oi.InterfaceC21238q
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC4280i interfaceC4280i117, InterfaceC25604n interfaceC25604n2, Integer num) {
                        invoke(interfaceC4280i117, interfaceC25604n2, num.intValue());
                        return Unit.f64582a;
                    }

                    public final void invoke(InterfaceC4280i modifier, InterfaceC25604n interfaceC25604n2, int i211117) {
                        int i211118;
                        C19981l.m26525g(modifier, "modifier");
                        if ((i211117 & 6) == 0) {
                            i211118 = i211117 | (interfaceC25604n2.mo31809O(modifier) ? 4 : 2);
                        } else {
                            i211118 = i211117;
                        }
                        if ((i211118 & 19) == 18 && interfaceC25604n2.mo31820j()) {
                            interfaceC25604n2.mo31803I();
                            return;
                        }
                        C4276e.a aVar = InterfaceC4274c.a.f14533n;
                        ButtonStyle buttonStyle116 = buttonStyle3;
                        String str4 = text;
                        String str5 = str2;
                        C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, aVar, interfaceC25604n2, 48);
                        int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
                        InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
                        InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(modifier, interfaceC25604n2);
                        InterfaceC21000g.f68439I.getClass();
                        C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
                        if (interfaceC25604n2.mo31821k() == null) {
                            C4060K.m6155g();
                            throw null;
                        }
                        interfaceC25604n2.mo31801G();
                        if (interfaceC25604n2.mo31817g()) {
                            interfaceC25604n2.mo31802H(aVar2);
                        } else {
                            interfaceC25604n2.mo31828r();
                        }
                        C25528H1.m31692c(c5647zM8244a, InterfaceC21000g.a.f68445f, interfaceC25604n2);
                        C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n2);
                        C25528H1.m31690a(interfaceC25604n2, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
                        C25528H1.m31691b(interfaceC25604n2, InterfaceC21000g.a.f68447h);
                        C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n2);
                        C23995S5.m30325b(str4, null, buttonStyle116.getTextColor(interfaceC25604n2, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AMSUIKitTheme.INSTANCE.getTypography(interfaceC25604n2, 6).getHeadline(), interfaceC25604n2, 0, 0, 131066);
                        interfaceC25604n2.mo31810P(50950760);
                        if (str5 != null) {
                            C23995S5.m30325b(str5, null, buttonStyle116.getTextColor(interfaceC25604n2, 0), C4303q.m6512k(6), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC25604n2, 24576, 0, 262122);
                        }
                        interfaceC25604n2.mo31804J();
                        interfaceC25604n2.mo31831u();
                    }
                }, c25613qMo31819i);
                if (str2 == null) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                c25613qMo31819i.mo31810P(-1633490746);
                if ((458752 & i12) == 131072) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                if ((3670016 & i12) == 1048576) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                z15 = z14 | z13;
                objMo31795A = c25613qMo31819i.mo31795A();
                if (z15) {
                    objMo31795A = new C5892K(buttonLoadingState2, 3, onClick);
                    c25613qMo31819i.mo31830t(objMo31795A);
                } else {
                    objMo31795A = new C5892K(buttonLoadingState2, 3, onClick);
                    c25613qMo31819i.mo31830t(objMo31795A);
                }
                c25613qMo31819i.m31917Y(false);
                int i211117 = (i12 & 112) | 196608;
                int i211118 = i12 >> 3;
                boolean z1111111 = z11;
                boolean z1111112 = z12;
                ButtonStyle buttonStyle116 = buttonStyle3;
                InterfaceC4280i interfaceC4280i117 = interfaceC4280i3;
                LargeButton(z1111112, interfaceC4280i117, z1111111, buttonStyle116, (InterfaceC21222a) objMo31795A, C1853i.m3073c(-1746860526, true, new C162322(buttonLoadingState2, c1852hM3073c113, buttonStyle3), c25613qMo31819i), c25613qMo31819i, i211117 | (i211118 & 896) | (i211118 & 7168), 0);
                str3 = str2;
                interfaceC4280i4 = interfaceC4280i117;
                z16 = z1111111;
                buttonLoadingState3 = buttonLoadingState2;
                buttonStyle2 = buttonStyle116;
            }
            c25550s0M31919a0 = c25613qMo31819i.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.ui.components.v
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        int iIntValue = ((Integer) obj2).intValue();
                        String str4 = text;
                        InterfaceC21222a interfaceC21222a = onClick;
                        int i211119 = i10;
                        int i2111110 = i11;
                        return LargeButtonKt.LargeButton$lambda$2(str4, interfaceC4280i4, str3, z16, buttonStyle2, buttonLoadingState3, interfaceC21222a, i211119, i2111110, (InterfaceC25604n) obj, iIntValue);
                    }
                };
            }
        }
        i12 |= C13449BR.showDescription;
        str2 = str;
        i15 = i11 & 8;
        if (i15 != 0) {
            if ((i10 & 3072) == 0) {
                z11 = z10;
                if (c25613qMo31819i.mo31813c(z11)) {
                    i16 = C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                } else {
                    i16 = 1024;
                }
                i12 |= i16;
            }
            i17 = i11 & 16;
            if (i17 != 0) {
                i12 |= 24576;
            } else if ((i10 & 24576) == 0) {
                if ((32768 & i10) == 0) {
                    zMo31797C = c25613qMo31819i.mo31809O(buttonStyle3);
                } else {
                    zMo31797C = c25613qMo31819i.mo31797C(buttonStyle3);
                }
                if (zMo31797C) {
                    i18 = C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                } else {
                    i18 = C16311C.ROLE_FLAG_EASY_TO_READ;
                }
                i12 |= i18;
            }
            i19 = i11 & 32;
            if (i19 != 0) {
                if ((i10 & 196608) == 0) {
                    if (buttonLoadingState == null) {
                        iOrdinal = -1;
                    } else {
                        iOrdinal = buttonLoadingState.ordinal();
                    }
                    if (c25613qMo31819i.mo31815e(iOrdinal)) {
                        i20 = 131072;
                    } else {
                        i20 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    }
                    i12 |= i20;
                }
                if ((i11 & 64) != 0) {
                    i12 |= 1572864;
                } else if ((i10 & 1572864) == 0) {
                    if (c25613qMo31819i.mo31797C(onClick)) {
                        i21 = 1048576;
                    } else {
                        i21 = 524288;
                    }
                    i12 |= i21;
                }
                if ((599187 & i12) == 599186) {
                    if (i22 != 0) {
                        interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                    } else {
                        interfaceC4280i3 = interfaceC4280i2;
                    }
                    if (i13 != 0) {
                        str2 = null;
                    }
                    if (i15 != 0) {
                        z11 = true;
                    }
                    if (i17 != 0) {
                        buttonStyle3 = ButtonStyle.BezeledFilled.INSTANCE;
                    }
                    if (i19 != 0) {
                        buttonLoadingState2 = ButtonLoadingState.NotLoading;
                    } else {
                        buttonLoadingState2 = buttonLoadingState;
                    }
                    C1852h c1852hM3073c114 = C1853i.m3073c(2045744365, true, new InterfaceC21238q<InterfaceC4280i, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt$LargeButton$buttonContent$1
                        @Override // p803oi.InterfaceC21238q
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC4280i interfaceC4280i118, InterfaceC25604n interfaceC25604n2, Integer num) {
                            invoke(interfaceC4280i118, interfaceC25604n2, num.intValue());
                            return Unit.f64582a;
                        }

                        public final void invoke(InterfaceC4280i modifier, InterfaceC25604n interfaceC25604n2, int i211119) {
                            int i2111110;
                            C19981l.m26525g(modifier, "modifier");
                            if ((i211119 & 6) == 0) {
                                i2111110 = i211119 | (interfaceC25604n2.mo31809O(modifier) ? 4 : 2);
                            } else {
                                i2111110 = i211119;
                            }
                            if ((i2111110 & 19) == 18 && interfaceC25604n2.mo31820j()) {
                                interfaceC25604n2.mo31803I();
                                return;
                            }
                            C4276e.a aVar = InterfaceC4274c.a.f14533n;
                            ButtonStyle buttonStyle117 = buttonStyle3;
                            String str4 = text;
                            String str5 = str2;
                            C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, aVar, interfaceC25604n2, 48);
                            int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
                            InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
                            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(modifier, interfaceC25604n2);
                            InterfaceC21000g.f68439I.getClass();
                            C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
                            if (interfaceC25604n2.mo31821k() == null) {
                                C4060K.m6155g();
                                throw null;
                            }
                            interfaceC25604n2.mo31801G();
                            if (interfaceC25604n2.mo31817g()) {
                                interfaceC25604n2.mo31802H(aVar2);
                            } else {
                                interfaceC25604n2.mo31828r();
                            }
                            C25528H1.m31692c(c5647zM8244a, InterfaceC21000g.a.f68445f, interfaceC25604n2);
                            C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n2);
                            C25528H1.m31690a(interfaceC25604n2, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
                            C25528H1.m31691b(interfaceC25604n2, InterfaceC21000g.a.f68447h);
                            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n2);
                            C23995S5.m30325b(str4, null, buttonStyle117.getTextColor(interfaceC25604n2, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AMSUIKitTheme.INSTANCE.getTypography(interfaceC25604n2, 6).getHeadline(), interfaceC25604n2, 0, 0, 131066);
                            interfaceC25604n2.mo31810P(50950760);
                            if (str5 != null) {
                                C23995S5.m30325b(str5, null, buttonStyle117.getTextColor(interfaceC25604n2, 0), C4303q.m6512k(6), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC25604n2, 24576, 0, 262122);
                            }
                            interfaceC25604n2.mo31804J();
                            interfaceC25604n2.mo31831u();
                        }
                    }, c25613qMo31819i);
                    if (str2 == null) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    c25613qMo31819i.mo31810P(-1633490746);
                    if ((458752 & i12) == 131072) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    if ((3670016 & i12) == 1048576) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    z15 = z14 | z13;
                    objMo31795A = c25613qMo31819i.mo31795A();
                    if (z15) {
                        objMo31795A = new C5892K(buttonLoadingState2, 3, onClick);
                        c25613qMo31819i.mo31830t(objMo31795A);
                    } else {
                        objMo31795A = new C5892K(buttonLoadingState2, 3, onClick);
                        c25613qMo31819i.mo31830t(objMo31795A);
                    }
                    c25613qMo31819i.m31917Y(false);
                    int i211119 = (i12 & 112) | 196608;
                    int i2111110 = i12 >> 3;
                    boolean z1111113 = z11;
                    boolean z1111114 = z12;
                    ButtonStyle buttonStyle117 = buttonStyle3;
                    InterfaceC4280i interfaceC4280i118 = interfaceC4280i3;
                    LargeButton(z1111114, interfaceC4280i118, z1111113, buttonStyle117, (InterfaceC21222a) objMo31795A, C1853i.m3073c(-1746860526, true, new C162322(buttonLoadingState2, c1852hM3073c114, buttonStyle3), c25613qMo31819i), c25613qMo31819i, i211119 | (i2111110 & 896) | (i2111110 & 7168), 0);
                    str3 = str2;
                    interfaceC4280i4 = interfaceC4280i118;
                    z16 = z1111113;
                    buttonLoadingState3 = buttonLoadingState2;
                    buttonStyle2 = buttonStyle117;
                } else {
                    if (i22 != 0) {
                        interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                    } else {
                        interfaceC4280i3 = interfaceC4280i2;
                    }
                    if (i13 != 0) {
                        str2 = null;
                    }
                    if (i15 != 0) {
                        z11 = true;
                    }
                    if (i17 != 0) {
                        buttonStyle3 = ButtonStyle.BezeledFilled.INSTANCE;
                    }
                    if (i19 != 0) {
                        buttonLoadingState2 = ButtonLoadingState.NotLoading;
                    } else {
                        buttonLoadingState2 = buttonLoadingState;
                    }
                    C1852h c1852hM3073c115 = C1853i.m3073c(2045744365, true, new InterfaceC21238q<InterfaceC4280i, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt$LargeButton$buttonContent$1
                        @Override // p803oi.InterfaceC21238q
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC4280i interfaceC4280i119, InterfaceC25604n interfaceC25604n2, Integer num) {
                            invoke(interfaceC4280i119, interfaceC25604n2, num.intValue());
                            return Unit.f64582a;
                        }

                        public final void invoke(InterfaceC4280i modifier, InterfaceC25604n interfaceC25604n2, int i2111111) {
                            int i2111112;
                            C19981l.m26525g(modifier, "modifier");
                            if ((i2111111 & 6) == 0) {
                                i2111112 = i2111111 | (interfaceC25604n2.mo31809O(modifier) ? 4 : 2);
                            } else {
                                i2111112 = i2111111;
                            }
                            if ((i2111112 & 19) == 18 && interfaceC25604n2.mo31820j()) {
                                interfaceC25604n2.mo31803I();
                                return;
                            }
                            C4276e.a aVar = InterfaceC4274c.a.f14533n;
                            ButtonStyle buttonStyle118 = buttonStyle3;
                            String str4 = text;
                            String str5 = str2;
                            C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, aVar, interfaceC25604n2, 48);
                            int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
                            InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
                            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(modifier, interfaceC25604n2);
                            InterfaceC21000g.f68439I.getClass();
                            C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
                            if (interfaceC25604n2.mo31821k() == null) {
                                C4060K.m6155g();
                                throw null;
                            }
                            interfaceC25604n2.mo31801G();
                            if (interfaceC25604n2.mo31817g()) {
                                interfaceC25604n2.mo31802H(aVar2);
                            } else {
                                interfaceC25604n2.mo31828r();
                            }
                            C25528H1.m31692c(c5647zM8244a, InterfaceC21000g.a.f68445f, interfaceC25604n2);
                            C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n2);
                            C25528H1.m31690a(interfaceC25604n2, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
                            C25528H1.m31691b(interfaceC25604n2, InterfaceC21000g.a.f68447h);
                            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n2);
                            C23995S5.m30325b(str4, null, buttonStyle118.getTextColor(interfaceC25604n2, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AMSUIKitTheme.INSTANCE.getTypography(interfaceC25604n2, 6).getHeadline(), interfaceC25604n2, 0, 0, 131066);
                            interfaceC25604n2.mo31810P(50950760);
                            if (str5 != null) {
                                C23995S5.m30325b(str5, null, buttonStyle118.getTextColor(interfaceC25604n2, 0), C4303q.m6512k(6), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC25604n2, 24576, 0, 262122);
                            }
                            interfaceC25604n2.mo31804J();
                            interfaceC25604n2.mo31831u();
                        }
                    }, c25613qMo31819i);
                    if (str2 == null) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    c25613qMo31819i.mo31810P(-1633490746);
                    if ((458752 & i12) == 131072) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    if ((3670016 & i12) == 1048576) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    z15 = z14 | z13;
                    objMo31795A = c25613qMo31819i.mo31795A();
                    if (z15) {
                        objMo31795A = new C5892K(buttonLoadingState2, 3, onClick);
                        c25613qMo31819i.mo31830t(objMo31795A);
                    } else {
                        objMo31795A = new C5892K(buttonLoadingState2, 3, onClick);
                        c25613qMo31819i.mo31830t(objMo31795A);
                    }
                    c25613qMo31819i.m31917Y(false);
                    int i2111111 = (i12 & 112) | 196608;
                    int i2111112 = i12 >> 3;
                    boolean z1111115 = z11;
                    boolean z1111116 = z12;
                    ButtonStyle buttonStyle118 = buttonStyle3;
                    InterfaceC4280i interfaceC4280i119 = interfaceC4280i3;
                    LargeButton(z1111116, interfaceC4280i119, z1111115, buttonStyle118, (InterfaceC21222a) objMo31795A, C1853i.m3073c(-1746860526, true, new C162322(buttonLoadingState2, c1852hM3073c115, buttonStyle3), c25613qMo31819i), c25613qMo31819i, i2111111 | (i2111112 & 896) | (i2111112 & 7168), 0);
                    str3 = str2;
                    interfaceC4280i4 = interfaceC4280i119;
                    z16 = z1111115;
                    buttonLoadingState3 = buttonLoadingState2;
                    buttonStyle2 = buttonStyle118;
                }
                c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.ui.components.v
                        @Override // p803oi.InterfaceC21237p
                        public final Object invoke(Object obj, Object obj2) {
                            int iIntValue = ((Integer) obj2).intValue();
                            String str4 = text;
                            InterfaceC21222a interfaceC21222a = onClick;
                            int i2111113 = i10;
                            int i2111114 = i11;
                            return LargeButtonKt.LargeButton$lambda$2(str4, interfaceC4280i4, str3, z16, buttonStyle2, buttonLoadingState3, interfaceC21222a, i2111113, i2111114, (InterfaceC25604n) obj, iIntValue);
                        }
                    };
                }
            }
            i12 |= 196608;
            if ((i11 & 64) != 0) {
                i12 |= 1572864;
            } else if ((i10 & 1572864) == 0) {
                if (c25613qMo31819i.mo31797C(onClick)) {
                    i21 = 1048576;
                } else {
                    i21 = 524288;
                }
                i12 |= i21;
            }
            if ((599187 & i12) == 599186) {
                if (i22 != 0) {
                    interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                } else {
                    interfaceC4280i3 = interfaceC4280i2;
                }
                if (i13 != 0) {
                    str2 = null;
                }
                if (i15 != 0) {
                    z11 = true;
                }
                if (i17 != 0) {
                    buttonStyle3 = ButtonStyle.BezeledFilled.INSTANCE;
                }
                if (i19 != 0) {
                    buttonLoadingState2 = ButtonLoadingState.NotLoading;
                } else {
                    buttonLoadingState2 = buttonLoadingState;
                }
                C1852h c1852hM3073c116 = C1853i.m3073c(2045744365, true, new InterfaceC21238q<InterfaceC4280i, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt$LargeButton$buttonContent$1
                    @Override // p803oi.InterfaceC21238q
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC4280i interfaceC4280i1110, InterfaceC25604n interfaceC25604n2, Integer num) {
                        invoke(interfaceC4280i1110, interfaceC25604n2, num.intValue());
                        return Unit.f64582a;
                    }

                    public final void invoke(InterfaceC4280i modifier, InterfaceC25604n interfaceC25604n2, int i2111113) {
                        int i2111114;
                        C19981l.m26525g(modifier, "modifier");
                        if ((i2111113 & 6) == 0) {
                            i2111114 = i2111113 | (interfaceC25604n2.mo31809O(modifier) ? 4 : 2);
                        } else {
                            i2111114 = i2111113;
                        }
                        if ((i2111114 & 19) == 18 && interfaceC25604n2.mo31820j()) {
                            interfaceC25604n2.mo31803I();
                            return;
                        }
                        C4276e.a aVar = InterfaceC4274c.a.f14533n;
                        ButtonStyle buttonStyle119 = buttonStyle3;
                        String str4 = text;
                        String str5 = str2;
                        C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, aVar, interfaceC25604n2, 48);
                        int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
                        InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
                        InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(modifier, interfaceC25604n2);
                        InterfaceC21000g.f68439I.getClass();
                        C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
                        if (interfaceC25604n2.mo31821k() == null) {
                            C4060K.m6155g();
                            throw null;
                        }
                        interfaceC25604n2.mo31801G();
                        if (interfaceC25604n2.mo31817g()) {
                            interfaceC25604n2.mo31802H(aVar2);
                        } else {
                            interfaceC25604n2.mo31828r();
                        }
                        C25528H1.m31692c(c5647zM8244a, InterfaceC21000g.a.f68445f, interfaceC25604n2);
                        C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n2);
                        C25528H1.m31690a(interfaceC25604n2, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
                        C25528H1.m31691b(interfaceC25604n2, InterfaceC21000g.a.f68447h);
                        C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n2);
                        C23995S5.m30325b(str4, null, buttonStyle119.getTextColor(interfaceC25604n2, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AMSUIKitTheme.INSTANCE.getTypography(interfaceC25604n2, 6).getHeadline(), interfaceC25604n2, 0, 0, 131066);
                        interfaceC25604n2.mo31810P(50950760);
                        if (str5 != null) {
                            C23995S5.m30325b(str5, null, buttonStyle119.getTextColor(interfaceC25604n2, 0), C4303q.m6512k(6), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC25604n2, 24576, 0, 262122);
                        }
                        interfaceC25604n2.mo31804J();
                        interfaceC25604n2.mo31831u();
                    }
                }, c25613qMo31819i);
                if (str2 == null) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                c25613qMo31819i.mo31810P(-1633490746);
                if ((458752 & i12) == 131072) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                if ((3670016 & i12) == 1048576) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                z15 = z14 | z13;
                objMo31795A = c25613qMo31819i.mo31795A();
                if (z15) {
                    objMo31795A = new C5892K(buttonLoadingState2, 3, onClick);
                    c25613qMo31819i.mo31830t(objMo31795A);
                } else {
                    objMo31795A = new C5892K(buttonLoadingState2, 3, onClick);
                    c25613qMo31819i.mo31830t(objMo31795A);
                }
                c25613qMo31819i.m31917Y(false);
                int i2111113 = (i12 & 112) | 196608;
                int i2111114 = i12 >> 3;
                boolean z1111117 = z11;
                boolean z1111118 = z12;
                ButtonStyle buttonStyle119 = buttonStyle3;
                InterfaceC4280i interfaceC4280i1110 = interfaceC4280i3;
                LargeButton(z1111118, interfaceC4280i1110, z1111117, buttonStyle119, (InterfaceC21222a) objMo31795A, C1853i.m3073c(-1746860526, true, new C162322(buttonLoadingState2, c1852hM3073c116, buttonStyle3), c25613qMo31819i), c25613qMo31819i, i2111113 | (i2111114 & 896) | (i2111114 & 7168), 0);
                str3 = str2;
                interfaceC4280i4 = interfaceC4280i1110;
                z16 = z1111117;
                buttonLoadingState3 = buttonLoadingState2;
                buttonStyle2 = buttonStyle119;
            } else {
                if (i22 != 0) {
                    interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                } else {
                    interfaceC4280i3 = interfaceC4280i2;
                }
                if (i13 != 0) {
                    str2 = null;
                }
                if (i15 != 0) {
                    z11 = true;
                }
                if (i17 != 0) {
                    buttonStyle3 = ButtonStyle.BezeledFilled.INSTANCE;
                }
                if (i19 != 0) {
                    buttonLoadingState2 = ButtonLoadingState.NotLoading;
                } else {
                    buttonLoadingState2 = buttonLoadingState;
                }
                C1852h c1852hM3073c117 = C1853i.m3073c(2045744365, true, new InterfaceC21238q<InterfaceC4280i, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt$LargeButton$buttonContent$1
                    @Override // p803oi.InterfaceC21238q
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC4280i interfaceC4280i1111, InterfaceC25604n interfaceC25604n2, Integer num) {
                        invoke(interfaceC4280i1111, interfaceC25604n2, num.intValue());
                        return Unit.f64582a;
                    }

                    public final void invoke(InterfaceC4280i modifier, InterfaceC25604n interfaceC25604n2, int i2111115) {
                        int i2111116;
                        C19981l.m26525g(modifier, "modifier");
                        if ((i2111115 & 6) == 0) {
                            i2111116 = i2111115 | (interfaceC25604n2.mo31809O(modifier) ? 4 : 2);
                        } else {
                            i2111116 = i2111115;
                        }
                        if ((i2111116 & 19) == 18 && interfaceC25604n2.mo31820j()) {
                            interfaceC25604n2.mo31803I();
                            return;
                        }
                        C4276e.a aVar = InterfaceC4274c.a.f14533n;
                        ButtonStyle buttonStyle1110 = buttonStyle3;
                        String str4 = text;
                        String str5 = str2;
                        C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, aVar, interfaceC25604n2, 48);
                        int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
                        InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
                        InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(modifier, interfaceC25604n2);
                        InterfaceC21000g.f68439I.getClass();
                        C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
                        if (interfaceC25604n2.mo31821k() == null) {
                            C4060K.m6155g();
                            throw null;
                        }
                        interfaceC25604n2.mo31801G();
                        if (interfaceC25604n2.mo31817g()) {
                            interfaceC25604n2.mo31802H(aVar2);
                        } else {
                            interfaceC25604n2.mo31828r();
                        }
                        C25528H1.m31692c(c5647zM8244a, InterfaceC21000g.a.f68445f, interfaceC25604n2);
                        C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n2);
                        C25528H1.m31690a(interfaceC25604n2, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
                        C25528H1.m31691b(interfaceC25604n2, InterfaceC21000g.a.f68447h);
                        C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n2);
                        C23995S5.m30325b(str4, null, buttonStyle1110.getTextColor(interfaceC25604n2, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AMSUIKitTheme.INSTANCE.getTypography(interfaceC25604n2, 6).getHeadline(), interfaceC25604n2, 0, 0, 131066);
                        interfaceC25604n2.mo31810P(50950760);
                        if (str5 != null) {
                            C23995S5.m30325b(str5, null, buttonStyle1110.getTextColor(interfaceC25604n2, 0), C4303q.m6512k(6), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC25604n2, 24576, 0, 262122);
                        }
                        interfaceC25604n2.mo31804J();
                        interfaceC25604n2.mo31831u();
                    }
                }, c25613qMo31819i);
                if (str2 == null) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                c25613qMo31819i.mo31810P(-1633490746);
                if ((458752 & i12) == 131072) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                if ((3670016 & i12) == 1048576) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                z15 = z14 | z13;
                objMo31795A = c25613qMo31819i.mo31795A();
                if (z15) {
                    objMo31795A = new C5892K(buttonLoadingState2, 3, onClick);
                    c25613qMo31819i.mo31830t(objMo31795A);
                } else {
                    objMo31795A = new C5892K(buttonLoadingState2, 3, onClick);
                    c25613qMo31819i.mo31830t(objMo31795A);
                }
                c25613qMo31819i.m31917Y(false);
                int i2111115 = (i12 & 112) | 196608;
                int i2111116 = i12 >> 3;
                boolean z1111119 = z11;
                boolean z11111110 = z12;
                ButtonStyle buttonStyle1110 = buttonStyle3;
                InterfaceC4280i interfaceC4280i1111 = interfaceC4280i3;
                LargeButton(z11111110, interfaceC4280i1111, z1111119, buttonStyle1110, (InterfaceC21222a) objMo31795A, C1853i.m3073c(-1746860526, true, new C162322(buttonLoadingState2, c1852hM3073c117, buttonStyle3), c25613qMo31819i), c25613qMo31819i, i2111115 | (i2111116 & 896) | (i2111116 & 7168), 0);
                str3 = str2;
                interfaceC4280i4 = interfaceC4280i1111;
                z16 = z1111119;
                buttonLoadingState3 = buttonLoadingState2;
                buttonStyle2 = buttonStyle1110;
            }
            c25550s0M31919a0 = c25613qMo31819i.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.ui.components.v
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        int iIntValue = ((Integer) obj2).intValue();
                        String str4 = text;
                        InterfaceC21222a interfaceC21222a = onClick;
                        int i2111117 = i10;
                        int i2111118 = i11;
                        return LargeButtonKt.LargeButton$lambda$2(str4, interfaceC4280i4, str3, z16, buttonStyle2, buttonLoadingState3, interfaceC21222a, i2111117, i2111118, (InterfaceC25604n) obj, iIntValue);
                    }
                };
            }
        }
        i12 |= 3072;
        z11 = z10;
        i17 = i11 & 16;
        if (i17 != 0) {
            i12 |= 24576;
        } else if ((i10 & 24576) == 0) {
            if ((32768 & i10) == 0) {
                zMo31797C = c25613qMo31819i.mo31809O(buttonStyle3);
            } else {
                zMo31797C = c25613qMo31819i.mo31797C(buttonStyle3);
            }
            if (zMo31797C) {
                i18 = C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
            } else {
                i18 = C16311C.ROLE_FLAG_EASY_TO_READ;
            }
            i12 |= i18;
        }
        i19 = i11 & 32;
        if (i19 != 0) {
            if ((i10 & 196608) == 0) {
                if (buttonLoadingState == null) {
                    iOrdinal = -1;
                } else {
                    iOrdinal = buttonLoadingState.ordinal();
                }
                if (c25613qMo31819i.mo31815e(iOrdinal)) {
                    i20 = 131072;
                } else {
                    i20 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
                }
                i12 |= i20;
            }
            if ((i11 & 64) != 0) {
                i12 |= 1572864;
            } else if ((i10 & 1572864) == 0) {
                if (c25613qMo31819i.mo31797C(onClick)) {
                    i21 = 1048576;
                } else {
                    i21 = 524288;
                }
                i12 |= i21;
            }
            if ((599187 & i12) == 599186) {
                if (i22 != 0) {
                    interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                } else {
                    interfaceC4280i3 = interfaceC4280i2;
                }
                if (i13 != 0) {
                    str2 = null;
                }
                if (i15 != 0) {
                    z11 = true;
                }
                if (i17 != 0) {
                    buttonStyle3 = ButtonStyle.BezeledFilled.INSTANCE;
                }
                if (i19 != 0) {
                    buttonLoadingState2 = ButtonLoadingState.NotLoading;
                } else {
                    buttonLoadingState2 = buttonLoadingState;
                }
                C1852h c1852hM3073c118 = C1853i.m3073c(2045744365, true, new InterfaceC21238q<InterfaceC4280i, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt$LargeButton$buttonContent$1
                    @Override // p803oi.InterfaceC21238q
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC4280i interfaceC4280i1112, InterfaceC25604n interfaceC25604n2, Integer num) {
                        invoke(interfaceC4280i1112, interfaceC25604n2, num.intValue());
                        return Unit.f64582a;
                    }

                    public final void invoke(InterfaceC4280i modifier, InterfaceC25604n interfaceC25604n2, int i2111117) {
                        int i2111118;
                        C19981l.m26525g(modifier, "modifier");
                        if ((i2111117 & 6) == 0) {
                            i2111118 = i2111117 | (interfaceC25604n2.mo31809O(modifier) ? 4 : 2);
                        } else {
                            i2111118 = i2111117;
                        }
                        if ((i2111118 & 19) == 18 && interfaceC25604n2.mo31820j()) {
                            interfaceC25604n2.mo31803I();
                            return;
                        }
                        C4276e.a aVar = InterfaceC4274c.a.f14533n;
                        ButtonStyle buttonStyle1111 = buttonStyle3;
                        String str4 = text;
                        String str5 = str2;
                        C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, aVar, interfaceC25604n2, 48);
                        int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
                        InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
                        InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(modifier, interfaceC25604n2);
                        InterfaceC21000g.f68439I.getClass();
                        C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
                        if (interfaceC25604n2.mo31821k() == null) {
                            C4060K.m6155g();
                            throw null;
                        }
                        interfaceC25604n2.mo31801G();
                        if (interfaceC25604n2.mo31817g()) {
                            interfaceC25604n2.mo31802H(aVar2);
                        } else {
                            interfaceC25604n2.mo31828r();
                        }
                        C25528H1.m31692c(c5647zM8244a, InterfaceC21000g.a.f68445f, interfaceC25604n2);
                        C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n2);
                        C25528H1.m31690a(interfaceC25604n2, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
                        C25528H1.m31691b(interfaceC25604n2, InterfaceC21000g.a.f68447h);
                        C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n2);
                        C23995S5.m30325b(str4, null, buttonStyle1111.getTextColor(interfaceC25604n2, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AMSUIKitTheme.INSTANCE.getTypography(interfaceC25604n2, 6).getHeadline(), interfaceC25604n2, 0, 0, 131066);
                        interfaceC25604n2.mo31810P(50950760);
                        if (str5 != null) {
                            C23995S5.m30325b(str5, null, buttonStyle1111.getTextColor(interfaceC25604n2, 0), C4303q.m6512k(6), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC25604n2, 24576, 0, 262122);
                        }
                        interfaceC25604n2.mo31804J();
                        interfaceC25604n2.mo31831u();
                    }
                }, c25613qMo31819i);
                if (str2 == null) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                c25613qMo31819i.mo31810P(-1633490746);
                if ((458752 & i12) == 131072) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                if ((3670016 & i12) == 1048576) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                z15 = z14 | z13;
                objMo31795A = c25613qMo31819i.mo31795A();
                if (z15) {
                    objMo31795A = new C5892K(buttonLoadingState2, 3, onClick);
                    c25613qMo31819i.mo31830t(objMo31795A);
                } else {
                    objMo31795A = new C5892K(buttonLoadingState2, 3, onClick);
                    c25613qMo31819i.mo31830t(objMo31795A);
                }
                c25613qMo31819i.m31917Y(false);
                int i2111117 = (i12 & 112) | 196608;
                int i2111118 = i12 >> 3;
                boolean z11111111 = z11;
                boolean z11111112 = z12;
                ButtonStyle buttonStyle1111 = buttonStyle3;
                InterfaceC4280i interfaceC4280i1112 = interfaceC4280i3;
                LargeButton(z11111112, interfaceC4280i1112, z11111111, buttonStyle1111, (InterfaceC21222a) objMo31795A, C1853i.m3073c(-1746860526, true, new C162322(buttonLoadingState2, c1852hM3073c118, buttonStyle3), c25613qMo31819i), c25613qMo31819i, i2111117 | (i2111118 & 896) | (i2111118 & 7168), 0);
                str3 = str2;
                interfaceC4280i4 = interfaceC4280i1112;
                z16 = z11111111;
                buttonLoadingState3 = buttonLoadingState2;
                buttonStyle2 = buttonStyle1111;
            } else {
                if (i22 != 0) {
                    interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                } else {
                    interfaceC4280i3 = interfaceC4280i2;
                }
                if (i13 != 0) {
                    str2 = null;
                }
                if (i15 != 0) {
                    z11 = true;
                }
                if (i17 != 0) {
                    buttonStyle3 = ButtonStyle.BezeledFilled.INSTANCE;
                }
                if (i19 != 0) {
                    buttonLoadingState2 = ButtonLoadingState.NotLoading;
                } else {
                    buttonLoadingState2 = buttonLoadingState;
                }
                C1852h c1852hM3073c119 = C1853i.m3073c(2045744365, true, new InterfaceC21238q<InterfaceC4280i, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt$LargeButton$buttonContent$1
                    @Override // p803oi.InterfaceC21238q
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC4280i interfaceC4280i1113, InterfaceC25604n interfaceC25604n2, Integer num) {
                        invoke(interfaceC4280i1113, interfaceC25604n2, num.intValue());
                        return Unit.f64582a;
                    }

                    public final void invoke(InterfaceC4280i modifier, InterfaceC25604n interfaceC25604n2, int i2111119) {
                        int i21111110;
                        C19981l.m26525g(modifier, "modifier");
                        if ((i2111119 & 6) == 0) {
                            i21111110 = i2111119 | (interfaceC25604n2.mo31809O(modifier) ? 4 : 2);
                        } else {
                            i21111110 = i2111119;
                        }
                        if ((i21111110 & 19) == 18 && interfaceC25604n2.mo31820j()) {
                            interfaceC25604n2.mo31803I();
                            return;
                        }
                        C4276e.a aVar = InterfaceC4274c.a.f14533n;
                        ButtonStyle buttonStyle1112 = buttonStyle3;
                        String str4 = text;
                        String str5 = str2;
                        C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, aVar, interfaceC25604n2, 48);
                        int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
                        InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
                        InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(modifier, interfaceC25604n2);
                        InterfaceC21000g.f68439I.getClass();
                        C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
                        if (interfaceC25604n2.mo31821k() == null) {
                            C4060K.m6155g();
                            throw null;
                        }
                        interfaceC25604n2.mo31801G();
                        if (interfaceC25604n2.mo31817g()) {
                            interfaceC25604n2.mo31802H(aVar2);
                        } else {
                            interfaceC25604n2.mo31828r();
                        }
                        C25528H1.m31692c(c5647zM8244a, InterfaceC21000g.a.f68445f, interfaceC25604n2);
                        C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n2);
                        C25528H1.m31690a(interfaceC25604n2, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
                        C25528H1.m31691b(interfaceC25604n2, InterfaceC21000g.a.f68447h);
                        C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n2);
                        C23995S5.m30325b(str4, null, buttonStyle1112.getTextColor(interfaceC25604n2, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AMSUIKitTheme.INSTANCE.getTypography(interfaceC25604n2, 6).getHeadline(), interfaceC25604n2, 0, 0, 131066);
                        interfaceC25604n2.mo31810P(50950760);
                        if (str5 != null) {
                            C23995S5.m30325b(str5, null, buttonStyle1112.getTextColor(interfaceC25604n2, 0), C4303q.m6512k(6), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC25604n2, 24576, 0, 262122);
                        }
                        interfaceC25604n2.mo31804J();
                        interfaceC25604n2.mo31831u();
                    }
                }, c25613qMo31819i);
                if (str2 == null) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                c25613qMo31819i.mo31810P(-1633490746);
                if ((458752 & i12) == 131072) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                if ((3670016 & i12) == 1048576) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                z15 = z14 | z13;
                objMo31795A = c25613qMo31819i.mo31795A();
                if (z15) {
                    objMo31795A = new C5892K(buttonLoadingState2, 3, onClick);
                    c25613qMo31819i.mo31830t(objMo31795A);
                } else {
                    objMo31795A = new C5892K(buttonLoadingState2, 3, onClick);
                    c25613qMo31819i.mo31830t(objMo31795A);
                }
                c25613qMo31819i.m31917Y(false);
                int i2111119 = (i12 & 112) | 196608;
                int i21111110 = i12 >> 3;
                boolean z11111113 = z11;
                boolean z11111114 = z12;
                ButtonStyle buttonStyle1112 = buttonStyle3;
                InterfaceC4280i interfaceC4280i1113 = interfaceC4280i3;
                LargeButton(z11111114, interfaceC4280i1113, z11111113, buttonStyle1112, (InterfaceC21222a) objMo31795A, C1853i.m3073c(-1746860526, true, new C162322(buttonLoadingState2, c1852hM3073c119, buttonStyle3), c25613qMo31819i), c25613qMo31819i, i2111119 | (i21111110 & 896) | (i21111110 & 7168), 0);
                str3 = str2;
                interfaceC4280i4 = interfaceC4280i1113;
                z16 = z11111113;
                buttonLoadingState3 = buttonLoadingState2;
                buttonStyle2 = buttonStyle1112;
            }
            c25550s0M31919a0 = c25613qMo31819i.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.ui.components.v
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        int iIntValue = ((Integer) obj2).intValue();
                        String str4 = text;
                        InterfaceC21222a interfaceC21222a = onClick;
                        int i21111111 = i10;
                        int i21111112 = i11;
                        return LargeButtonKt.LargeButton$lambda$2(str4, interfaceC4280i4, str3, z16, buttonStyle2, buttonLoadingState3, interfaceC21222a, i21111111, i21111112, (InterfaceC25604n) obj, iIntValue);
                    }
                };
            }
        }
        i12 |= 196608;
        if ((i11 & 64) != 0) {
            i12 |= 1572864;
        } else if ((i10 & 1572864) == 0) {
            if (c25613qMo31819i.mo31797C(onClick)) {
                i21 = 1048576;
            } else {
                i21 = 524288;
            }
            i12 |= i21;
        }
        if ((599187 & i12) == 599186) {
            if (i22 != 0) {
                interfaceC4280i3 = InterfaceC4280i.a.f14547a;
            } else {
                interfaceC4280i3 = interfaceC4280i2;
            }
            if (i13 != 0) {
                str2 = null;
            }
            if (i15 != 0) {
                z11 = true;
            }
            if (i17 != 0) {
                buttonStyle3 = ButtonStyle.BezeledFilled.INSTANCE;
            }
            if (i19 != 0) {
                buttonLoadingState2 = ButtonLoadingState.NotLoading;
            } else {
                buttonLoadingState2 = buttonLoadingState;
            }
            C1852h c1852hM3073c1110 = C1853i.m3073c(2045744365, true, new InterfaceC21238q<InterfaceC4280i, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt$LargeButton$buttonContent$1
                @Override // p803oi.InterfaceC21238q
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC4280i interfaceC4280i1114, InterfaceC25604n interfaceC25604n2, Integer num) {
                    invoke(interfaceC4280i1114, interfaceC25604n2, num.intValue());
                    return Unit.f64582a;
                }

                public final void invoke(InterfaceC4280i modifier, InterfaceC25604n interfaceC25604n2, int i21111111) {
                    int i21111112;
                    C19981l.m26525g(modifier, "modifier");
                    if ((i21111111 & 6) == 0) {
                        i21111112 = i21111111 | (interfaceC25604n2.mo31809O(modifier) ? 4 : 2);
                    } else {
                        i21111112 = i21111111;
                    }
                    if ((i21111112 & 19) == 18 && interfaceC25604n2.mo31820j()) {
                        interfaceC25604n2.mo31803I();
                        return;
                    }
                    C4276e.a aVar = InterfaceC4274c.a.f14533n;
                    ButtonStyle buttonStyle1113 = buttonStyle3;
                    String str4 = text;
                    String str5 = str2;
                    C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, aVar, interfaceC25604n2, 48);
                    int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
                    InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
                    InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(modifier, interfaceC25604n2);
                    InterfaceC21000g.f68439I.getClass();
                    C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
                    if (interfaceC25604n2.mo31821k() == null) {
                        C4060K.m6155g();
                        throw null;
                    }
                    interfaceC25604n2.mo31801G();
                    if (interfaceC25604n2.mo31817g()) {
                        interfaceC25604n2.mo31802H(aVar2);
                    } else {
                        interfaceC25604n2.mo31828r();
                    }
                    C25528H1.m31692c(c5647zM8244a, InterfaceC21000g.a.f68445f, interfaceC25604n2);
                    C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n2);
                    C25528H1.m31690a(interfaceC25604n2, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
                    C25528H1.m31691b(interfaceC25604n2, InterfaceC21000g.a.f68447h);
                    C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n2);
                    C23995S5.m30325b(str4, null, buttonStyle1113.getTextColor(interfaceC25604n2, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AMSUIKitTheme.INSTANCE.getTypography(interfaceC25604n2, 6).getHeadline(), interfaceC25604n2, 0, 0, 131066);
                    interfaceC25604n2.mo31810P(50950760);
                    if (str5 != null) {
                        C23995S5.m30325b(str5, null, buttonStyle1113.getTextColor(interfaceC25604n2, 0), C4303q.m6512k(6), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC25604n2, 24576, 0, 262122);
                    }
                    interfaceC25604n2.mo31804J();
                    interfaceC25604n2.mo31831u();
                }
            }, c25613qMo31819i);
            if (str2 == null) {
                z12 = true;
            } else {
                z12 = false;
            }
            c25613qMo31819i.mo31810P(-1633490746);
            if ((458752 & i12) == 131072) {
                z13 = true;
            } else {
                z13 = false;
            }
            if ((3670016 & i12) == 1048576) {
                z14 = true;
            } else {
                z14 = false;
            }
            z15 = z14 | z13;
            objMo31795A = c25613qMo31819i.mo31795A();
            if (z15) {
                objMo31795A = new C5892K(buttonLoadingState2, 3, onClick);
                c25613qMo31819i.mo31830t(objMo31795A);
            } else {
                objMo31795A = new C5892K(buttonLoadingState2, 3, onClick);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            int i21111111 = (i12 & 112) | 196608;
            int i21111112 = i12 >> 3;
            boolean z11111115 = z11;
            boolean z11111116 = z12;
            ButtonStyle buttonStyle1113 = buttonStyle3;
            InterfaceC4280i interfaceC4280i1114 = interfaceC4280i3;
            LargeButton(z11111116, interfaceC4280i1114, z11111115, buttonStyle1113, (InterfaceC21222a) objMo31795A, C1853i.m3073c(-1746860526, true, new C162322(buttonLoadingState2, c1852hM3073c1110, buttonStyle3), c25613qMo31819i), c25613qMo31819i, i21111111 | (i21111112 & 896) | (i21111112 & 7168), 0);
            str3 = str2;
            interfaceC4280i4 = interfaceC4280i1114;
            z16 = z11111115;
            buttonLoadingState3 = buttonLoadingState2;
            buttonStyle2 = buttonStyle1113;
        } else {
            if (i22 != 0) {
                interfaceC4280i3 = InterfaceC4280i.a.f14547a;
            } else {
                interfaceC4280i3 = interfaceC4280i2;
            }
            if (i13 != 0) {
                str2 = null;
            }
            if (i15 != 0) {
                z11 = true;
            }
            if (i17 != 0) {
                buttonStyle3 = ButtonStyle.BezeledFilled.INSTANCE;
            }
            if (i19 != 0) {
                buttonLoadingState2 = ButtonLoadingState.NotLoading;
            } else {
                buttonLoadingState2 = buttonLoadingState;
            }
            C1852h c1852hM3073c1111 = C1853i.m3073c(2045744365, true, new InterfaceC21238q<InterfaceC4280i, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt$LargeButton$buttonContent$1
                @Override // p803oi.InterfaceC21238q
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC4280i interfaceC4280i1115, InterfaceC25604n interfaceC25604n2, Integer num) {
                    invoke(interfaceC4280i1115, interfaceC25604n2, num.intValue());
                    return Unit.f64582a;
                }

                public final void invoke(InterfaceC4280i modifier, InterfaceC25604n interfaceC25604n2, int i21111113) {
                    int i21111114;
                    C19981l.m26525g(modifier, "modifier");
                    if ((i21111113 & 6) == 0) {
                        i21111114 = i21111113 | (interfaceC25604n2.mo31809O(modifier) ? 4 : 2);
                    } else {
                        i21111114 = i21111113;
                    }
                    if ((i21111114 & 19) == 18 && interfaceC25604n2.mo31820j()) {
                        interfaceC25604n2.mo31803I();
                        return;
                    }
                    C4276e.a aVar = InterfaceC4274c.a.f14533n;
                    ButtonStyle buttonStyle1114 = buttonStyle3;
                    String str4 = text;
                    String str5 = str2;
                    C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, aVar, interfaceC25604n2, 48);
                    int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
                    InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
                    InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(modifier, interfaceC25604n2);
                    InterfaceC21000g.f68439I.getClass();
                    C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
                    if (interfaceC25604n2.mo31821k() == null) {
                        C4060K.m6155g();
                        throw null;
                    }
                    interfaceC25604n2.mo31801G();
                    if (interfaceC25604n2.mo31817g()) {
                        interfaceC25604n2.mo31802H(aVar2);
                    } else {
                        interfaceC25604n2.mo31828r();
                    }
                    C25528H1.m31692c(c5647zM8244a, InterfaceC21000g.a.f68445f, interfaceC25604n2);
                    C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n2);
                    C25528H1.m31690a(interfaceC25604n2, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
                    C25528H1.m31691b(interfaceC25604n2, InterfaceC21000g.a.f68447h);
                    C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n2);
                    C23995S5.m30325b(str4, null, buttonStyle1114.getTextColor(interfaceC25604n2, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AMSUIKitTheme.INSTANCE.getTypography(interfaceC25604n2, 6).getHeadline(), interfaceC25604n2, 0, 0, 131066);
                    interfaceC25604n2.mo31810P(50950760);
                    if (str5 != null) {
                        C23995S5.m30325b(str5, null, buttonStyle1114.getTextColor(interfaceC25604n2, 0), C4303q.m6512k(6), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC25604n2, 24576, 0, 262122);
                    }
                    interfaceC25604n2.mo31804J();
                    interfaceC25604n2.mo31831u();
                }
            }, c25613qMo31819i);
            if (str2 == null) {
                z12 = true;
            } else {
                z12 = false;
            }
            c25613qMo31819i.mo31810P(-1633490746);
            if ((458752 & i12) == 131072) {
                z13 = true;
            } else {
                z13 = false;
            }
            if ((3670016 & i12) == 1048576) {
                z14 = true;
            } else {
                z14 = false;
            }
            z15 = z14 | z13;
            objMo31795A = c25613qMo31819i.mo31795A();
            if (z15) {
                objMo31795A = new C5892K(buttonLoadingState2, 3, onClick);
                c25613qMo31819i.mo31830t(objMo31795A);
            } else {
                objMo31795A = new C5892K(buttonLoadingState2, 3, onClick);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            int i21111113 = (i12 & 112) | 196608;
            int i21111114 = i12 >> 3;
            boolean z11111117 = z11;
            boolean z11111118 = z12;
            ButtonStyle buttonStyle1114 = buttonStyle3;
            InterfaceC4280i interfaceC4280i1115 = interfaceC4280i3;
            LargeButton(z11111118, interfaceC4280i1115, z11111117, buttonStyle1114, (InterfaceC21222a) objMo31795A, C1853i.m3073c(-1746860526, true, new C162322(buttonLoadingState2, c1852hM3073c1111, buttonStyle3), c25613qMo31819i), c25613qMo31819i, i21111113 | (i21111114 & 896) | (i21111114 & 7168), 0);
            str3 = str2;
            interfaceC4280i4 = interfaceC4280i1115;
            z16 = z11111117;
            buttonLoadingState3 = buttonLoadingState2;
            buttonStyle2 = buttonStyle1114;
        }
        c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.ui.components.v
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    String str4 = text;
                    InterfaceC21222a interfaceC21222a = onClick;
                    int i21111115 = i10;
                    int i21111116 = i11;
                    return LargeButtonKt.LargeButton$lambda$2(str4, interfaceC4280i4, str3, z16, buttonStyle2, buttonLoadingState3, interfaceC21222a, i21111115, i21111116, (InterfaceC25604n) obj, iIntValue);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LargeButton$lambda$1$lambda$0(ButtonLoadingState buttonLoadingState, InterfaceC21222a interfaceC21222a) {
        if (buttonLoadingState == ButtonLoadingState.NotLoading) {
            interfaceC21222a.invoke();
        }
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LargeButton$lambda$2(String str, InterfaceC4280i interfaceC4280i, String str2, boolean z10, ButtonStyle buttonStyle, ButtonLoadingState buttonLoadingState, InterfaceC21222a interfaceC21222a, int i10, int i11, InterfaceC25604n interfaceC25604n, int i12) {
        LargeButton(str, interfaceC4280i, str2, z10, buttonStyle, buttonLoadingState, interfaceC21222a, interfaceC25604n, C13017o.m16738m(i10 | 1), i11);
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LargeButton$lambda$3(boolean z10, InterfaceC4280i interfaceC4280i, boolean z11, ButtonStyle buttonStyle, InterfaceC21222a interfaceC21222a, InterfaceC21237p interfaceC21237p, int i10, int i11, InterfaceC25604n interfaceC25604n, int i12) {
        LargeButton(z10, interfaceC4280i, z11, buttonStyle, interfaceC21222a, interfaceC21237p, interfaceC25604n, C13017o.m16738m(i10 | 1), i11);
        return Unit.f64582a;
    }

    private static final void LargeButtonDisabledPreview(InterfaceC25604n interfaceC25604n, int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-142169356);
        if (i10 == 0 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            ForAllButtonStyles(null, ComposableSingletons$LargeButtonKt.INSTANCE.getLambda$1060591589$AMSUIKit_release(), c25613qMo31819i, 48, 1);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C15696e(i10, 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LargeButtonDisabledPreview$lambda$6(int i10, InterfaceC25604n interfaceC25604n, int i11) {
        LargeButtonDisabledPreview(interfaceC25604n, C13017o.m16738m(i10 | 1));
        return Unit.f64582a;
    }

    private static final void LargeButtonLoadingPreview(InterfaceC25604n interfaceC25604n, int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1843488982);
        if (i10 == 0 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            Object[] objArr = new Object[0];
            c25613qMo31819i.mo31810P(1849434622);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                objMo31795A = new C2434b(3);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC25617r0 interfaceC25617r0 = (InterfaceC25617r0) C3411d.m5323d(objArr, (InterfaceC21222a) objMo31795A, c25613qMo31819i, 48);
            ButtonLoadingState buttonLoadingState = ButtonLoadingState.getEntries().get(interfaceC25617r0.mo31950p() % ButtonLoadingState.getEntries().size());
            c25613qMo31819i.mo31810P(1849434622);
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (objMo31795A2 == c26305a) {
                objMo31795A2 = C0558f.m1093h(Boolean.FALSE);
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            InterfaceC25623t0 interfaceC25623t0 = (InterfaceC25623t0) objMo31795A2;
            c25613qMo31819i.m31917Y(false);
            ForAllButtonStyles(C1853i.m3073c(-49957955, true, new C162341(interfaceC25623t0), c25613qMo31819i), C1853i.m3073c(635361733, true, new C162352(buttonLoadingState, interfaceC25617r0, interfaceC25623t0), c25613qMo31819i), c25613qMo31819i, 54, 0);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C13597H(i10, 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean LargeButtonLoadingPreview$lambda$10(InterfaceC25623t0<Boolean> interfaceC25623t0) {
        return interfaceC25623t0.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void LargeButtonLoadingPreview$lambda$11(InterfaceC25623t0<Boolean> interfaceC25623t0, boolean z10) {
        interfaceC25623t0.setValue(Boolean.valueOf(z10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LargeButtonLoadingPreview$lambda$12(int i10, InterfaceC25604n interfaceC25604n, int i11) {
        LargeButtonLoadingPreview(interfaceC25604n, C13017o.m16738m(i10 | 1));
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC25617r0 LargeButtonLoadingPreview$lambda$8$lambda$7() {
        return new C25506A0(ButtonLoadingState.getEntries().indexOf(ButtonLoadingState.LoadingInLine));
    }

    private static final void LargeButtonPreview(InterfaceC25604n interfaceC25604n, final int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(2082611544);
        if (i10 == 0 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            ForAllButtonStyles(null, ComposableSingletons$LargeButtonKt.INSTANCE.getLambda$2028162889$AMSUIKit_release(), c25613qMo31819i, 48, 1);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.ui.components.w
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    return LargeButtonKt.LargeButtonPreview$lambda$5(i10, (InterfaceC25604n) obj, iIntValue);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LargeButtonPreview$lambda$5(int i10, InterfaceC25604n interfaceC25604n, int i11) {
        LargeButtonPreview(interfaceC25604n, C13017o.m16738m(i10 | 1));
        return Unit.f64582a;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0061  */
    /* JADX WARN: Code duplicated, block: B:37:0x0064  */
    /* JADX WARN: Code duplicated, block: B:39:0x0068  */
    /* JADX WARN: Code duplicated, block: B:41:0x006c  */
    /* JADX WARN: Code duplicated, block: B:42:0x0071  */
    /* JADX WARN: Code duplicated, block: B:44:0x0077  */
    /* JADX WARN: Code duplicated, block: B:45:0x007a  */
    /* JADX WARN: Code duplicated, block: B:49:0x0081  */
    /* JADX WARN: Code duplicated, block: B:51:0x0086  */
    /* JADX WARN: Code duplicated, block: B:53:0x008a  */
    /* JADX WARN: Code duplicated, block: B:55:0x0092  */
    /* JADX WARN: Code duplicated, block: B:56:0x0095  */
    /* JADX WARN: Code duplicated, block: B:60:0x009e  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:65:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:66:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:77:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:79:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:82:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:84:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:88:0x0139  */
    /* JADX WARN: Code duplicated, block: B:90:? A[RETURN, SYNTHETIC] */
    private static final void LargeButton(final boolean z10, final InterfaceC4280i interfaceC4280i, boolean z11, ButtonStyle buttonStyle, final InterfaceC21222a<Unit> interfaceC21222a, final InterfaceC21237p<? super InterfaceC25604n, ? super Integer, Unit> interfaceC21237p, InterfaceC25604n interfaceC25604n, final int i10, final int i11) {
        int i12;
        boolean z12;
        int i13;
        boolean zMo31797C;
        int i14;
        int i15;
        int i16;
        float f10;
        C5559T0 c5559t0;
        C25613q c25613q;
        final boolean z13;
        final ButtonStyle buttonStyle2;
        C25550S0 c25550s0M31919a0;
        ButtonStyle buttonStyle3 = buttonStyle;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1665970487);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (c25613qMo31819i.mo31813c(z10) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= c25613qMo31819i.mo31809O(interfaceC4280i) ? 32 : 16;
        }
        int i17 = i11 & 4;
        if (i17 == 0) {
            if ((i10 & C13449BR.showDescription) == 0) {
                z12 = z11;
                i12 |= c25613qMo31819i.mo31813c(z12) ? 256 : 128;
            }
            i13 = i11 & 8;
            if (i13 != 0) {
                i12 |= 3072;
            } else if ((i10 & 3072) == 0) {
                if ((i10 & 4096) == 0) {
                    zMo31797C = c25613qMo31819i.mo31809O(buttonStyle3);
                } else {
                    zMo31797C = c25613qMo31819i.mo31797C(buttonStyle3);
                }
                if (zMo31797C) {
                    i14 = C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                } else {
                    i14 = 1024;
                }
                i12 |= i14;
            }
            if ((i11 & 16) != 0) {
                if ((i10 & 24576) == 0) {
                    if (c25613qMo31819i.mo31797C(interfaceC21222a)) {
                        i15 = C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                    } else {
                        i15 = C16311C.ROLE_FLAG_EASY_TO_READ;
                    }
                    i12 |= i15;
                }
                if ((i11 & 32) != 0) {
                    i12 |= 196608;
                } else if ((i10 & 196608) == 0) {
                    if (c25613qMo31819i.mo31797C(interfaceC21237p)) {
                        i16 = 131072;
                    } else {
                        i16 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    }
                    i12 |= i16;
                }
                if ((74899 & i12) != 74898 && c25613qMo31819i.mo31820j()) {
                    c25613qMo31819i.mo31803I();
                    c25613q = c25613qMo31819i;
                    z13 = z12;
                } else {
                    if (i17 != 0) {
                        z12 = true;
                    }
                    if (i13 != 0) {
                        buttonStyle3 = ButtonStyle.BezeledFilled.INSTANCE;
                    }
                    C23871B buttonColors = buttonStyle3.getButtonColors(c25613qMo31819i, (i12 >> 9) & 14);
                    f10 = 14;
                    C8364g c8364gM10884a = C8365h.m10884a(f10);
                    if (z10) {
                        float f11 = 16;
                        c5559t0 = new C5559T0(f11, f10, f11, f10);
                    } else {
                        float f12 = 6;
                        float f13 = 16;
                        c5559t0 = new C5559T0(f13, f12, f13, f12);
                    }
                    float f14 = 1;
                    c25613q = c25613qMo31819i;
                    boolean z14 = z12;
                    C23941L.m30292a(interfaceC21222a, C5589f1.m8190a(C5589f1.m8194e(C5589f1.m8209t(InterfaceC4280i.a.f14547a, 0.0f, C13449BR.repeatActionAllowed, 1), 1.0f), f14, f14).mo6436d1(interfaceC4280i), z14, c8364gM10884a, buttonColors, null, null, c5559t0, null, C1853i.m3073c(1187979079, true, new InterfaceC21238q<InterfaceC5577b1, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt.LargeButton.4
                        @Override // p803oi.InterfaceC21238q
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC5577b1 interfaceC5577b1, InterfaceC25604n interfaceC25604n2, Integer num) {
                            invoke(interfaceC5577b1, interfaceC25604n2, num.intValue());
                            return Unit.f64582a;
                        }

                        public final void invoke(InterfaceC5577b1 Button, InterfaceC25604n interfaceC25604n2, int i18) {
                            C19981l.m26525g(Button, "$this$Button");
                            if ((i18 & 17) == 16 && interfaceC25604n2.mo31820j()) {
                                interfaceC25604n2.mo31803I();
                                return;
                            }
                            C4276e.a aVar = InterfaceC4274c.a.f14533n;
                            InterfaceC21237p<InterfaceC25604n, Integer, Unit> interfaceC21237p2 = interfaceC21237p;
                            InterfaceC4280i.a aVar2 = InterfaceC4280i.a.f14547a;
                            C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, aVar, interfaceC25604n2, 48);
                            int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
                            InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
                            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(aVar2, interfaceC25604n2);
                            InterfaceC21000g.f68439I.getClass();
                            C20956E.a aVar3 = InterfaceC21000g.a.f68441b;
                            if (interfaceC25604n2.mo31821k() == null) {
                                C4060K.m6155g();
                                throw null;
                            }
                            interfaceC25604n2.mo31801G();
                            if (interfaceC25604n2.mo31817g()) {
                                interfaceC25604n2.mo31802H(aVar3);
                            } else {
                                interfaceC25604n2.mo31828r();
                            }
                            C25528H1.m31692c(c5647zM8244a, InterfaceC21000g.a.f68445f, interfaceC25604n2);
                            C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n2);
                            C25528H1.m31690a(interfaceC25604n2, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
                            C25528H1.m31691b(interfaceC25604n2, InterfaceC21000g.a.f68447h);
                            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n2);
                            interfaceC21237p2.invoke(interfaceC25604n2, 0);
                            interfaceC25604n2.mo31831u();
                        }
                    }, c25613qMo31819i), c25613q, (14 & (i12 >> 12)) | 807075840 | (i12 & 896), 256);
                    z13 = z14;
                }
                buttonStyle2 = buttonStyle3;
                c25550s0M31919a0 = c25613q.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.ui.components.x
                        @Override // p803oi.InterfaceC21237p
                        public final Object invoke(Object obj, Object obj2) {
                            int iIntValue = ((Integer) obj2).intValue();
                            int i18 = i10;
                            int i19 = i11;
                            return LargeButtonKt.LargeButton$lambda$3(z10, interfaceC4280i, z13, buttonStyle2, interfaceC21222a, interfaceC21237p, i18, i19, (InterfaceC25604n) obj, iIntValue);
                        }
                    };
                }
            }
            i12 |= 24576;
            if ((i11 & 32) != 0) {
                i12 |= 196608;
            } else if ((i10 & 196608) == 0) {
                if (c25613qMo31819i.mo31797C(interfaceC21237p)) {
                    i16 = 131072;
                } else {
                    i16 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
                }
                i12 |= i16;
            }
            if ((74899 & i12) != 74898) {
                if (i17 != 0) {
                    z12 = true;
                }
                if (i13 != 0) {
                    buttonStyle3 = ButtonStyle.BezeledFilled.INSTANCE;
                }
                C23871B buttonColors2 = buttonStyle3.getButtonColors(c25613qMo31819i, (i12 >> 9) & 14);
                f10 = 14;
                C8364g c8364gM10884a2 = C8365h.m10884a(f10);
                if (z10) {
                    float f15 = 16;
                    c5559t0 = new C5559T0(f15, f10, f15, f10);
                } else {
                    float f16 = 6;
                    float f17 = 16;
                    c5559t0 = new C5559T0(f17, f16, f17, f16);
                }
                float f18 = 1;
                c25613q = c25613qMo31819i;
                boolean z15 = z12;
                C23941L.m30292a(interfaceC21222a, C5589f1.m8190a(C5589f1.m8194e(C5589f1.m8209t(InterfaceC4280i.a.f14547a, 0.0f, C13449BR.repeatActionAllowed, 1), 1.0f), f18, f18).mo6436d1(interfaceC4280i), z15, c8364gM10884a2, buttonColors2, null, null, c5559t0, null, C1853i.m3073c(1187979079, true, new InterfaceC21238q<InterfaceC5577b1, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt.LargeButton.4
                    @Override // p803oi.InterfaceC21238q
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC5577b1 interfaceC5577b1, InterfaceC25604n interfaceC25604n2, Integer num) {
                        invoke(interfaceC5577b1, interfaceC25604n2, num.intValue());
                        return Unit.f64582a;
                    }

                    public final void invoke(InterfaceC5577b1 Button, InterfaceC25604n interfaceC25604n2, int i18) {
                        C19981l.m26525g(Button, "$this$Button");
                        if ((i18 & 17) == 16 && interfaceC25604n2.mo31820j()) {
                            interfaceC25604n2.mo31803I();
                            return;
                        }
                        C4276e.a aVar = InterfaceC4274c.a.f14533n;
                        InterfaceC21237p<InterfaceC25604n, Integer, Unit> interfaceC21237p2 = interfaceC21237p;
                        InterfaceC4280i.a aVar2 = InterfaceC4280i.a.f14547a;
                        C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, aVar, interfaceC25604n2, 48);
                        int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
                        InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
                        InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(aVar2, interfaceC25604n2);
                        InterfaceC21000g.f68439I.getClass();
                        C20956E.a aVar3 = InterfaceC21000g.a.f68441b;
                        if (interfaceC25604n2.mo31821k() == null) {
                            C4060K.m6155g();
                            throw null;
                        }
                        interfaceC25604n2.mo31801G();
                        if (interfaceC25604n2.mo31817g()) {
                            interfaceC25604n2.mo31802H(aVar3);
                        } else {
                            interfaceC25604n2.mo31828r();
                        }
                        C25528H1.m31692c(c5647zM8244a, InterfaceC21000g.a.f68445f, interfaceC25604n2);
                        C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n2);
                        C25528H1.m31690a(interfaceC25604n2, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
                        C25528H1.m31691b(interfaceC25604n2, InterfaceC21000g.a.f68447h);
                        C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n2);
                        interfaceC21237p2.invoke(interfaceC25604n2, 0);
                        interfaceC25604n2.mo31831u();
                    }
                }, c25613qMo31819i), c25613q, (14 & (i12 >> 12)) | 807075840 | (i12 & 896), 256);
                z13 = z15;
            } else {
                if (i17 != 0) {
                    z12 = true;
                }
                if (i13 != 0) {
                    buttonStyle3 = ButtonStyle.BezeledFilled.INSTANCE;
                }
                C23871B buttonColors3 = buttonStyle3.getButtonColors(c25613qMo31819i, (i12 >> 9) & 14);
                f10 = 14;
                C8364g c8364gM10884a3 = C8365h.m10884a(f10);
                if (z10) {
                    float f19 = 16;
                    c5559t0 = new C5559T0(f19, f10, f19, f10);
                } else {
                    float f110 = 6;
                    float f111 = 16;
                    c5559t0 = new C5559T0(f111, f110, f111, f110);
                }
                float f112 = 1;
                c25613q = c25613qMo31819i;
                boolean z16 = z12;
                C23941L.m30292a(interfaceC21222a, C5589f1.m8190a(C5589f1.m8194e(C5589f1.m8209t(InterfaceC4280i.a.f14547a, 0.0f, C13449BR.repeatActionAllowed, 1), 1.0f), f112, f112).mo6436d1(interfaceC4280i), z16, c8364gM10884a3, buttonColors3, null, null, c5559t0, null, C1853i.m3073c(1187979079, true, new InterfaceC21238q<InterfaceC5577b1, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt.LargeButton.4
                    @Override // p803oi.InterfaceC21238q
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC5577b1 interfaceC5577b1, InterfaceC25604n interfaceC25604n2, Integer num) {
                        invoke(interfaceC5577b1, interfaceC25604n2, num.intValue());
                        return Unit.f64582a;
                    }

                    public final void invoke(InterfaceC5577b1 Button, InterfaceC25604n interfaceC25604n2, int i18) {
                        C19981l.m26525g(Button, "$this$Button");
                        if ((i18 & 17) == 16 && interfaceC25604n2.mo31820j()) {
                            interfaceC25604n2.mo31803I();
                            return;
                        }
                        C4276e.a aVar = InterfaceC4274c.a.f14533n;
                        InterfaceC21237p<InterfaceC25604n, Integer, Unit> interfaceC21237p2 = interfaceC21237p;
                        InterfaceC4280i.a aVar2 = InterfaceC4280i.a.f14547a;
                        C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, aVar, interfaceC25604n2, 48);
                        int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
                        InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
                        InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(aVar2, interfaceC25604n2);
                        InterfaceC21000g.f68439I.getClass();
                        C20956E.a aVar3 = InterfaceC21000g.a.f68441b;
                        if (interfaceC25604n2.mo31821k() == null) {
                            C4060K.m6155g();
                            throw null;
                        }
                        interfaceC25604n2.mo31801G();
                        if (interfaceC25604n2.mo31817g()) {
                            interfaceC25604n2.mo31802H(aVar3);
                        } else {
                            interfaceC25604n2.mo31828r();
                        }
                        C25528H1.m31692c(c5647zM8244a, InterfaceC21000g.a.f68445f, interfaceC25604n2);
                        C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n2);
                        C25528H1.m31690a(interfaceC25604n2, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
                        C25528H1.m31691b(interfaceC25604n2, InterfaceC21000g.a.f68447h);
                        C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n2);
                        interfaceC21237p2.invoke(interfaceC25604n2, 0);
                        interfaceC25604n2.mo31831u();
                    }
                }, c25613qMo31819i), c25613q, (14 & (i12 >> 12)) | 807075840 | (i12 & 896), 256);
                z13 = z16;
            }
            buttonStyle2 = buttonStyle3;
            c25550s0M31919a0 = c25613q.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.ui.components.x
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        int iIntValue = ((Integer) obj2).intValue();
                        int i18 = i10;
                        int i19 = i11;
                        return LargeButtonKt.LargeButton$lambda$3(z10, interfaceC4280i, z13, buttonStyle2, interfaceC21222a, interfaceC21237p, i18, i19, (InterfaceC25604n) obj, iIntValue);
                    }
                };
            }
        }
        i12 |= C13449BR.showDescription;
        z12 = z11;
        i13 = i11 & 8;
        if (i13 != 0) {
            i12 |= 3072;
        } else if ((i10 & 3072) == 0) {
            if ((i10 & 4096) == 0) {
                zMo31797C = c25613qMo31819i.mo31809O(buttonStyle3);
            } else {
                zMo31797C = c25613qMo31819i.mo31797C(buttonStyle3);
            }
            if (zMo31797C) {
                i14 = C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
            } else {
                i14 = 1024;
            }
            i12 |= i14;
        }
        if ((i11 & 16) != 0) {
            if ((i10 & 24576) == 0) {
                if (c25613qMo31819i.mo31797C(interfaceC21222a)) {
                    i15 = C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                } else {
                    i15 = C16311C.ROLE_FLAG_EASY_TO_READ;
                }
                i12 |= i15;
            }
            if ((i11 & 32) != 0) {
                i12 |= 196608;
            } else if ((i10 & 196608) == 0) {
                if (c25613qMo31819i.mo31797C(interfaceC21237p)) {
                    i16 = 131072;
                } else {
                    i16 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
                }
                i12 |= i16;
            }
            if ((74899 & i12) != 74898) {
                if (i17 != 0) {
                    z12 = true;
                }
                if (i13 != 0) {
                    buttonStyle3 = ButtonStyle.BezeledFilled.INSTANCE;
                }
                C23871B buttonColors4 = buttonStyle3.getButtonColors(c25613qMo31819i, (i12 >> 9) & 14);
                f10 = 14;
                C8364g c8364gM10884a4 = C8365h.m10884a(f10);
                if (z10) {
                    float f113 = 16;
                    c5559t0 = new C5559T0(f113, f10, f113, f10);
                } else {
                    float f114 = 6;
                    float f115 = 16;
                    c5559t0 = new C5559T0(f115, f114, f115, f114);
                }
                float f116 = 1;
                c25613q = c25613qMo31819i;
                boolean z17 = z12;
                C23941L.m30292a(interfaceC21222a, C5589f1.m8190a(C5589f1.m8194e(C5589f1.m8209t(InterfaceC4280i.a.f14547a, 0.0f, C13449BR.repeatActionAllowed, 1), 1.0f), f116, f116).mo6436d1(interfaceC4280i), z17, c8364gM10884a4, buttonColors4, null, null, c5559t0, null, C1853i.m3073c(1187979079, true, new InterfaceC21238q<InterfaceC5577b1, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt.LargeButton.4
                    @Override // p803oi.InterfaceC21238q
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC5577b1 interfaceC5577b1, InterfaceC25604n interfaceC25604n2, Integer num) {
                        invoke(interfaceC5577b1, interfaceC25604n2, num.intValue());
                        return Unit.f64582a;
                    }

                    public final void invoke(InterfaceC5577b1 Button, InterfaceC25604n interfaceC25604n2, int i18) {
                        C19981l.m26525g(Button, "$this$Button");
                        if ((i18 & 17) == 16 && interfaceC25604n2.mo31820j()) {
                            interfaceC25604n2.mo31803I();
                            return;
                        }
                        C4276e.a aVar = InterfaceC4274c.a.f14533n;
                        InterfaceC21237p<InterfaceC25604n, Integer, Unit> interfaceC21237p2 = interfaceC21237p;
                        InterfaceC4280i.a aVar2 = InterfaceC4280i.a.f14547a;
                        C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, aVar, interfaceC25604n2, 48);
                        int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
                        InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
                        InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(aVar2, interfaceC25604n2);
                        InterfaceC21000g.f68439I.getClass();
                        C20956E.a aVar3 = InterfaceC21000g.a.f68441b;
                        if (interfaceC25604n2.mo31821k() == null) {
                            C4060K.m6155g();
                            throw null;
                        }
                        interfaceC25604n2.mo31801G();
                        if (interfaceC25604n2.mo31817g()) {
                            interfaceC25604n2.mo31802H(aVar3);
                        } else {
                            interfaceC25604n2.mo31828r();
                        }
                        C25528H1.m31692c(c5647zM8244a, InterfaceC21000g.a.f68445f, interfaceC25604n2);
                        C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n2);
                        C25528H1.m31690a(interfaceC25604n2, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
                        C25528H1.m31691b(interfaceC25604n2, InterfaceC21000g.a.f68447h);
                        C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n2);
                        interfaceC21237p2.invoke(interfaceC25604n2, 0);
                        interfaceC25604n2.mo31831u();
                    }
                }, c25613qMo31819i), c25613q, (14 & (i12 >> 12)) | 807075840 | (i12 & 896), 256);
                z13 = z17;
            } else {
                if (i17 != 0) {
                    z12 = true;
                }
                if (i13 != 0) {
                    buttonStyle3 = ButtonStyle.BezeledFilled.INSTANCE;
                }
                C23871B buttonColors5 = buttonStyle3.getButtonColors(c25613qMo31819i, (i12 >> 9) & 14);
                f10 = 14;
                C8364g c8364gM10884a5 = C8365h.m10884a(f10);
                if (z10) {
                    float f117 = 16;
                    c5559t0 = new C5559T0(f117, f10, f117, f10);
                } else {
                    float f118 = 6;
                    float f119 = 16;
                    c5559t0 = new C5559T0(f119, f118, f119, f118);
                }
                float f1110 = 1;
                c25613q = c25613qMo31819i;
                boolean z18 = z12;
                C23941L.m30292a(interfaceC21222a, C5589f1.m8190a(C5589f1.m8194e(C5589f1.m8209t(InterfaceC4280i.a.f14547a, 0.0f, C13449BR.repeatActionAllowed, 1), 1.0f), f1110, f1110).mo6436d1(interfaceC4280i), z18, c8364gM10884a5, buttonColors5, null, null, c5559t0, null, C1853i.m3073c(1187979079, true, new InterfaceC21238q<InterfaceC5577b1, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt.LargeButton.4
                    @Override // p803oi.InterfaceC21238q
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC5577b1 interfaceC5577b1, InterfaceC25604n interfaceC25604n2, Integer num) {
                        invoke(interfaceC5577b1, interfaceC25604n2, num.intValue());
                        return Unit.f64582a;
                    }

                    public final void invoke(InterfaceC5577b1 Button, InterfaceC25604n interfaceC25604n2, int i18) {
                        C19981l.m26525g(Button, "$this$Button");
                        if ((i18 & 17) == 16 && interfaceC25604n2.mo31820j()) {
                            interfaceC25604n2.mo31803I();
                            return;
                        }
                        C4276e.a aVar = InterfaceC4274c.a.f14533n;
                        InterfaceC21237p<InterfaceC25604n, Integer, Unit> interfaceC21237p2 = interfaceC21237p;
                        InterfaceC4280i.a aVar2 = InterfaceC4280i.a.f14547a;
                        C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, aVar, interfaceC25604n2, 48);
                        int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
                        InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
                        InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(aVar2, interfaceC25604n2);
                        InterfaceC21000g.f68439I.getClass();
                        C20956E.a aVar3 = InterfaceC21000g.a.f68441b;
                        if (interfaceC25604n2.mo31821k() == null) {
                            C4060K.m6155g();
                            throw null;
                        }
                        interfaceC25604n2.mo31801G();
                        if (interfaceC25604n2.mo31817g()) {
                            interfaceC25604n2.mo31802H(aVar3);
                        } else {
                            interfaceC25604n2.mo31828r();
                        }
                        C25528H1.m31692c(c5647zM8244a, InterfaceC21000g.a.f68445f, interfaceC25604n2);
                        C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n2);
                        C25528H1.m31690a(interfaceC25604n2, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
                        C25528H1.m31691b(interfaceC25604n2, InterfaceC21000g.a.f68447h);
                        C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n2);
                        interfaceC21237p2.invoke(interfaceC25604n2, 0);
                        interfaceC25604n2.mo31831u();
                    }
                }, c25613qMo31819i), c25613q, (14 & (i12 >> 12)) | 807075840 | (i12 & 896), 256);
                z13 = z18;
            }
            buttonStyle2 = buttonStyle3;
            c25550s0M31919a0 = c25613q.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.ui.components.x
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        int iIntValue = ((Integer) obj2).intValue();
                        int i18 = i10;
                        int i19 = i11;
                        return LargeButtonKt.LargeButton$lambda$3(z10, interfaceC4280i, z13, buttonStyle2, interfaceC21222a, interfaceC21237p, i18, i19, (InterfaceC25604n) obj, iIntValue);
                    }
                };
            }
        }
        i12 |= 24576;
        if ((i11 & 32) != 0) {
            i12 |= 196608;
        } else if ((i10 & 196608) == 0) {
            if (c25613qMo31819i.mo31797C(interfaceC21237p)) {
                i16 = 131072;
            } else {
                i16 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
            }
            i12 |= i16;
        }
        if ((74899 & i12) != 74898) {
            if (i17 != 0) {
                z12 = true;
            }
            if (i13 != 0) {
                buttonStyle3 = ButtonStyle.BezeledFilled.INSTANCE;
            }
            C23871B buttonColors6 = buttonStyle3.getButtonColors(c25613qMo31819i, (i12 >> 9) & 14);
            f10 = 14;
            C8364g c8364gM10884a6 = C8365h.m10884a(f10);
            if (z10) {
                float f1111 = 16;
                c5559t0 = new C5559T0(f1111, f10, f1111, f10);
            } else {
                float f1112 = 6;
                float f1113 = 16;
                c5559t0 = new C5559T0(f1113, f1112, f1113, f1112);
            }
            float f1114 = 1;
            c25613q = c25613qMo31819i;
            boolean z19 = z12;
            C23941L.m30292a(interfaceC21222a, C5589f1.m8190a(C5589f1.m8194e(C5589f1.m8209t(InterfaceC4280i.a.f14547a, 0.0f, C13449BR.repeatActionAllowed, 1), 1.0f), f1114, f1114).mo6436d1(interfaceC4280i), z19, c8364gM10884a6, buttonColors6, null, null, c5559t0, null, C1853i.m3073c(1187979079, true, new InterfaceC21238q<InterfaceC5577b1, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt.LargeButton.4
                @Override // p803oi.InterfaceC21238q
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC5577b1 interfaceC5577b1, InterfaceC25604n interfaceC25604n2, Integer num) {
                    invoke(interfaceC5577b1, interfaceC25604n2, num.intValue());
                    return Unit.f64582a;
                }

                public final void invoke(InterfaceC5577b1 Button, InterfaceC25604n interfaceC25604n2, int i18) {
                    C19981l.m26525g(Button, "$this$Button");
                    if ((i18 & 17) == 16 && interfaceC25604n2.mo31820j()) {
                        interfaceC25604n2.mo31803I();
                        return;
                    }
                    C4276e.a aVar = InterfaceC4274c.a.f14533n;
                    InterfaceC21237p<InterfaceC25604n, Integer, Unit> interfaceC21237p2 = interfaceC21237p;
                    InterfaceC4280i.a aVar2 = InterfaceC4280i.a.f14547a;
                    C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, aVar, interfaceC25604n2, 48);
                    int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
                    InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
                    InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(aVar2, interfaceC25604n2);
                    InterfaceC21000g.f68439I.getClass();
                    C20956E.a aVar3 = InterfaceC21000g.a.f68441b;
                    if (interfaceC25604n2.mo31821k() == null) {
                        C4060K.m6155g();
                        throw null;
                    }
                    interfaceC25604n2.mo31801G();
                    if (interfaceC25604n2.mo31817g()) {
                        interfaceC25604n2.mo31802H(aVar3);
                    } else {
                        interfaceC25604n2.mo31828r();
                    }
                    C25528H1.m31692c(c5647zM8244a, InterfaceC21000g.a.f68445f, interfaceC25604n2);
                    C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n2);
                    C25528H1.m31690a(interfaceC25604n2, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
                    C25528H1.m31691b(interfaceC25604n2, InterfaceC21000g.a.f68447h);
                    C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n2);
                    interfaceC21237p2.invoke(interfaceC25604n2, 0);
                    interfaceC25604n2.mo31831u();
                }
            }, c25613qMo31819i), c25613q, (14 & (i12 >> 12)) | 807075840 | (i12 & 896), 256);
            z13 = z19;
        } else {
            if (i17 != 0) {
                z12 = true;
            }
            if (i13 != 0) {
                buttonStyle3 = ButtonStyle.BezeledFilled.INSTANCE;
            }
            C23871B buttonColors7 = buttonStyle3.getButtonColors(c25613qMo31819i, (i12 >> 9) & 14);
            f10 = 14;
            C8364g c8364gM10884a7 = C8365h.m10884a(f10);
            if (z10) {
                float f1115 = 16;
                c5559t0 = new C5559T0(f1115, f10, f1115, f10);
            } else {
                float f1116 = 6;
                float f1117 = 16;
                c5559t0 = new C5559T0(f1117, f1116, f1117, f1116);
            }
            float f1118 = 1;
            c25613q = c25613qMo31819i;
            boolean z110 = z12;
            C23941L.m30292a(interfaceC21222a, C5589f1.m8190a(C5589f1.m8194e(C5589f1.m8209t(InterfaceC4280i.a.f14547a, 0.0f, C13449BR.repeatActionAllowed, 1), 1.0f), f1118, f1118).mo6436d1(interfaceC4280i), z110, c8364gM10884a7, buttonColors7, null, null, c5559t0, null, C1853i.m3073c(1187979079, true, new InterfaceC21238q<InterfaceC5577b1, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt.LargeButton.4
                @Override // p803oi.InterfaceC21238q
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC5577b1 interfaceC5577b1, InterfaceC25604n interfaceC25604n2, Integer num) {
                    invoke(interfaceC5577b1, interfaceC25604n2, num.intValue());
                    return Unit.f64582a;
                }

                public final void invoke(InterfaceC5577b1 Button, InterfaceC25604n interfaceC25604n2, int i18) {
                    C19981l.m26525g(Button, "$this$Button");
                    if ((i18 & 17) == 16 && interfaceC25604n2.mo31820j()) {
                        interfaceC25604n2.mo31803I();
                        return;
                    }
                    C4276e.a aVar = InterfaceC4274c.a.f14533n;
                    InterfaceC21237p<InterfaceC25604n, Integer, Unit> interfaceC21237p2 = interfaceC21237p;
                    InterfaceC4280i.a aVar2 = InterfaceC4280i.a.f14547a;
                    C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, aVar, interfaceC25604n2, 48);
                    int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
                    InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
                    InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(aVar2, interfaceC25604n2);
                    InterfaceC21000g.f68439I.getClass();
                    C20956E.a aVar3 = InterfaceC21000g.a.f68441b;
                    if (interfaceC25604n2.mo31821k() == null) {
                        C4060K.m6155g();
                        throw null;
                    }
                    interfaceC25604n2.mo31801G();
                    if (interfaceC25604n2.mo31817g()) {
                        interfaceC25604n2.mo31802H(aVar3);
                    } else {
                        interfaceC25604n2.mo31828r();
                    }
                    C25528H1.m31692c(c5647zM8244a, InterfaceC21000g.a.f68445f, interfaceC25604n2);
                    C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n2);
                    C25528H1.m31690a(interfaceC25604n2, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
                    C25528H1.m31691b(interfaceC25604n2, InterfaceC21000g.a.f68447h);
                    C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n2);
                    interfaceC21237p2.invoke(interfaceC25604n2, 0);
                    interfaceC25604n2.mo31831u();
                }
            }, c25613qMo31819i), c25613q, (14 & (i12 >> 12)) | 807075840 | (i12 & 896), 256);
            z13 = z110;
        }
        buttonStyle2 = buttonStyle3;
        c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.ui.components.x
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    int i18 = i10;
                    int i19 = i11;
                    return LargeButtonKt.LargeButton$lambda$3(z10, interfaceC4280i, z13, buttonStyle2, interfaceC21222a, interfaceC21237p, i18, i19, (InterfaceC25604n) obj, iIntValue);
                }
            };
        }
    }
}
