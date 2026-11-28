package com.apple.mediaservices.amsuikit.ui.components;

import E1.M;
import K.C1565w;
import K.i1;
import Nj.K;
import S.C2047a1;
import S.C2057e;
import S.C2062f1;
import S.C2076l;
import S.C2099x;
import S.C2103z;
import S.InterfaceC2050b1;
import S.T0;
import S.Y0;
import V0.a0;
import com.apple.android.music.playback.BR;
import com.apple.android.music.playback.model.GetTracksResponseConstants;
import com.apple.android.music.player.H;
import com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitTheme;
import com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitThemeKt;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import p252m1.C5460n0;
import p252m1.InterfaceC5434a0;
import p291o1.InterfaceC5563g;
import p312p1.C5651c1;
import p312p1.C5675o0;
import p446w0.C6503t5;
import p446w0.C6522w3;
import p446w0.L;
import p446w0.S5;
import p506z0.A0;
import p506z0.C6994q;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC6996r0;
import p506z0.InterfaceC7000t0;
import p506z0.J0;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\u001aY\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001aO\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0003¢\u0006\u0004\b\u000e\u0010\u0012\u001a3\u0010\u0016\u001a\u00020\f2\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\f0\u0014H\u0003¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u000f\u0010\u0018\u001a\u00020\fH\u0003¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u000f\u0010\u001a\u001a\u00020\fH\u0003¢\u0006\u0004\b\u001a\u0010\u0019\u001a\u000f\u0010\u001b\u001a\u00020\fH\u0003¢\u0006\u0004\b\u001b\u0010\u0019¨\u0006\u001d²\u0006\u000e\u0010\u001c\u001a\u00020\u00058\n@\nX\u008a\u008e\u0002"}, d2 = {"", MimeTypes.BASE_TYPE_TEXT, "LO0/i;", "modifier", "subline", "", "enabled", "Lcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle;", "buttonStyle", "Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;", "isLoading", "Lkotlin/Function0;", "", "onClick", "LargeButton", "(Ljava/lang/String;LO0/i;Ljava/lang/String;ZLcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle;Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;Loi/a;Lz0/n;II)V", "hasSubline", GetTracksResponseConstants.RESPONSE_KEY_CONTENT, "(ZLO0/i;ZLcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle;Loi/a;Loi/p;Lz0/n;II)V", "header", "Lkotlin/Function1;", "block", "ForAllButtonStyles", "(Loi/p;Loi/q;Lz0/n;II)V", "LargeButtonPreview", "(Lz0/n;I)V", "LargeButtonDisabledPreview", "LargeButtonLoadingPreview", "withSubText", "AMSUIKit_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class LargeButtonKt {

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt$LargeButton$2, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class AnonymousClass2 implements p308oi.p<InterfaceC6988n, Integer, Unit> {
        final /* synthetic */ p308oi.q<O0.i, InterfaceC6988n, Integer, Unit> $buttonContent;
        final /* synthetic */ ButtonStyle $buttonStyle;
        final /* synthetic */ ButtonLoadingState $isLoading;

        /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt$LargeButton$2$WhenMappings */
        /* JADX INFO: compiled from: MusicApp */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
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
        public AnonymousClass2(ButtonLoadingState buttonLoadingState, p308oi.q<? super O0.i, ? super InterfaceC6988n, ? super Integer, Unit> qVar, ButtonStyle buttonStyle) {
            this.$isLoading = buttonLoadingState;
            this.$buttonContent = qVar;
            this.$buttonStyle = buttonStyle;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$4$lambda$3$lambda$2(InterfaceC6996r0 interfaceC6996r0, p252m1.A it) {
            kotlin.jvm.internal.l.g(it, "it");
            interfaceC6996r0.f((int) (it.a() & 4294967295L));
            return Unit.f62964a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$7$lambda$6$lambda$5(InterfaceC6996r0 interfaceC6996r0, p252m1.A it) {
            kotlin.jvm.internal.l.g(it, "it");
            interfaceC6996r0.f((int) (it.a() & 4294967295L));
            return Unit.f62964a;
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            invoke(interfaceC6988n, num.intValue());
            return Unit.f62964a;
        }

        public final void invoke(InterfaceC6988n interfaceC6988n, int i10) {
            if ((i10 & 3) == 2 && interfaceC6988n.j()) {
                interfaceC6988n.I();
                return;
            }
            interfaceC6988n.P(1849434622);
            Object objA = interfaceC6988n.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                objA = new A0(0);
                interfaceC6988n.t(objA);
            }
            final InterfaceC6996r0 interfaceC6996r0 = (InterfaceC6996r0) objA;
            interfaceC6988n.J();
            float fQ1 = ((O1.c) interfaceC6988n.y(C5675o0.f67966h)).q1(interfaceC6996r0.p());
            int i11 = WhenMappings.$EnumSwitchMapping$0[this.$isLoading.ordinal()];
            O0.i.a aVar = O0.i.a.f14365a;
            if (i11 == 1) {
                interfaceC6988n.P(599253897);
                this.$buttonContent.invoke(aVar, interfaceC6988n, 54);
                interfaceC6988n.J();
                return;
            }
            if (i11 == 2) {
                interfaceC6988n.P(1397084798);
                O0.e eVar = O0.c.a.f14343e;
                ButtonStyle buttonStyle = this.$buttonStyle;
                p308oi.q<O0.i, InterfaceC6988n, Integer, Unit> qVar = this.$buttonContent;
                InterfaceC5434a0 interfaceC5434a0D = C2076l.d(eVar, false);
                int iHashCode = Long.hashCode(interfaceC6988n.m());
                J0 j0Q = interfaceC6988n.q();
                O0.i iVarC = O0.h.c(aVar, interfaceC6988n);
                InterfaceC5563g.f66765I.getClass();
                o1.E.a aVar2 = InterfaceC5563g.a.f66767b;
                if (interfaceC6988n.k() == null) {
                    K.g();
                    throw null;
                }
                interfaceC6988n.G();
                if (interfaceC6988n.g()) {
                    interfaceC6988n.H(aVar2);
                } else {
                    interfaceC6988n.r();
                }
                H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, interfaceC6988n);
                H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n);
                H1.a(interfaceC6988n, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
                H1.b(interfaceC6988n, InterfaceC5563g.a.f66773h);
                H1.c(iVarC, InterfaceC5563g.a.f66769d, interfaceC6988n);
                C6522w3.a(C5651c1.a(C2062f1.n(aVar, fQ1), "loading-spinner"), buttonStyle.getTextColor(interfaceC6988n, 0), 0.0f, 0L, 0, 0.0f, interfaceC6988n, 0, 60);
                interfaceC6988n.P(5004770);
                Object objA2 = interfaceC6988n.A();
                if (objA2 == c0912a) {
                    objA2 = new p308oi.l() { // from class: com.apple.mediaservices.amsuikit.ui.components.z
                        @Override // p308oi.l
                        public final Object invoke(Object obj) {
                            return LargeButtonKt.AnonymousClass2.invoke$lambda$4$lambda$3$lambda$2(interfaceC6996r0, (p252m1.A) obj);
                        }
                    };
                    interfaceC6988n.t(objA2);
                }
                interfaceC6988n.J();
                qVar.invoke(R6.b.d(C5460n0.a(aVar, (p308oi.l) objA2), 0.0f), interfaceC6988n, 54);
                interfaceC6988n.u();
                interfaceC6988n.J();
                return;
            }
            if (i11 != 3) {
                interfaceC6988n.P(599253052);
                interfaceC6988n.J();
                throw new p020ai.n();
            }
            interfaceC6988n.P(1397717973);
            O0.e.b bVar = O0.c.a.f14349k;
            ButtonStyle buttonStyle2 = this.$buttonStyle;
            p308oi.q<O0.i, InterfaceC6988n, Integer, Unit> qVar2 = this.$buttonContent;
            C2047a1 c2047a1A = Y0.a(C2057e.f18731a, bVar, interfaceC6988n, 48);
            int iHashCode2 = Long.hashCode(interfaceC6988n.m());
            J0 j0Q2 = interfaceC6988n.q();
            O0.i iVarC2 = O0.h.c(aVar, interfaceC6988n);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar3 = InterfaceC5563g.a.f66767b;
            if (interfaceC6988n.k() == null) {
                K.g();
                throw null;
            }
            interfaceC6988n.G();
            if (interfaceC6988n.g()) {
                interfaceC6988n.H(aVar3);
            } else {
                interfaceC6988n.r();
            }
            H1.c(c2047a1A, InterfaceC5563g.a.f66771f, interfaceC6988n);
            H1.c(j0Q2, InterfaceC5563g.a.f66770e, interfaceC6988n);
            H1.a(interfaceC6988n, Integer.valueOf(iHashCode2), InterfaceC5563g.a.f66772g);
            H1.b(interfaceC6988n, InterfaceC5563g.a.f66773h);
            H1.c(iVarC2, InterfaceC5563g.a.f66769d, interfaceC6988n);
            C6522w3.a(C2062f1.n(aVar, fQ1), buttonStyle2.getTextColor(interfaceC6988n, 0), 0.0f, 0L, 0, 0.0f, interfaceC6988n, 0, 60);
            M.c(C2062f1.s(aVar, 10), interfaceC6988n);
            interfaceC6988n.P(5004770);
            Object objA3 = interfaceC6988n.A();
            if (objA3 == c0912a) {
                objA3 = new p308oi.l() { // from class: com.apple.mediaservices.amsuikit.ui.components.A
                    @Override // p308oi.l
                    public final Object invoke(Object obj) {
                        return LargeButtonKt.AnonymousClass2.invoke$lambda$7$lambda$6$lambda$5(interfaceC6996r0, (p252m1.A) obj);
                    }
                };
                interfaceC6988n.t(objA3);
            }
            interfaceC6988n.J();
            qVar2.invoke(C5460n0.a(aVar, (p308oi.l) objA3), interfaceC6988n, 54);
            interfaceC6988n.u();
            interfaceC6988n.J();
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt$LargeButtonLoadingPreview$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class C43421 implements p308oi.p<InterfaceC6988n, Integer, Unit> {
        final /* synthetic */ InterfaceC7000t0<Boolean> $withSubText$delegate;

        public C43421(InterfaceC7000t0<Boolean> interfaceC7000t0) {
            this.$withSubText$delegate = interfaceC7000t0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$2$lambda$1$lambda$0(InterfaceC7000t0 interfaceC7000t0, boolean z10) {
            LargeButtonKt.LargeButtonLoadingPreview$lambda$11(interfaceC7000t0, z10);
            return Unit.f62964a;
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            invoke(interfaceC6988n, num.intValue());
            return Unit.f62964a;
        }

        public final void invoke(InterfaceC6988n interfaceC6988n, int i10) {
            if ((i10 & 3) == 2 && interfaceC6988n.j()) {
                interfaceC6988n.I();
                return;
            }
            O0.e.b bVar = O0.c.a.f14349k;
            final InterfaceC7000t0<Boolean> interfaceC7000t0 = this.$withSubText$delegate;
            O0.i.a aVar = O0.i.a.f14365a;
            C2047a1 c2047a1A = Y0.a(C2057e.f18731a, bVar, interfaceC6988n, 48);
            int iHashCode = Long.hashCode(interfaceC6988n.m());
            J0 j0Q = interfaceC6988n.q();
            O0.i iVarC = O0.h.c(aVar, interfaceC6988n);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar2 = InterfaceC5563g.a.f66767b;
            if (interfaceC6988n.k() == null) {
                K.g();
                throw null;
            }
            interfaceC6988n.G();
            if (interfaceC6988n.g()) {
                interfaceC6988n.H(aVar2);
            } else {
                interfaceC6988n.r();
            }
            H1.c(c2047a1A, InterfaceC5563g.a.f66771f, interfaceC6988n);
            H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n);
            H1.a(interfaceC6988n, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(interfaceC6988n, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, interfaceC6988n);
            boolean zLargeButtonLoadingPreview$lambda$10 = LargeButtonKt.LargeButtonLoadingPreview$lambda$10(interfaceC7000t0);
            interfaceC6988n.P(5004770);
            Object objA = interfaceC6988n.A();
            if (objA == InterfaceC6988n.a.f86081a) {
                objA = new p308oi.l() { // from class: com.apple.mediaservices.amsuikit.ui.components.B
                    @Override // p308oi.l
                    public final Object invoke(Object obj) {
                        return LargeButtonKt.C43421.invoke$lambda$2$lambda$1$lambda$0(interfaceC7000t0, ((Boolean) obj).booleanValue());
                    }
                };
                interfaceC6988n.t(objA);
            }
            interfaceC6988n.J();
            C6503t5.a(zLargeButtonLoadingPreview$lambda$10, (p308oi.l) objA, null, false, null, interfaceC6988n, 48, 124);
            S5.b("With subtext", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC6988n, 6, 0, 262142);
            interfaceC6988n.u();
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt$LargeButtonLoadingPreview$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class C43432 implements p308oi.q<ButtonStyle, InterfaceC6988n, Integer, Unit> {
        final /* synthetic */ ButtonLoadingState $loading;
        final /* synthetic */ InterfaceC6996r0 $loadingInt;
        final /* synthetic */ InterfaceC7000t0<Boolean> $withSubText$delegate;

        public C43432(ButtonLoadingState buttonLoadingState, InterfaceC6996r0 interfaceC6996r0, InterfaceC7000t0<Boolean> interfaceC7000t0) {
            this.$loading = buttonLoadingState;
            this.$loadingInt = interfaceC6996r0;
            this.$withSubText$delegate = interfaceC7000t0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(InterfaceC6996r0 interfaceC6996r0) {
            interfaceC6996r0.f(interfaceC6996r0.p() + 1);
            return Unit.f62964a;
        }

        @Override // p308oi.q
        public /* bridge */ /* synthetic */ Unit invoke(ButtonStyle buttonStyle, InterfaceC6988n interfaceC6988n, Integer num) {
            invoke(buttonStyle, interfaceC6988n, num.intValue());
            return Unit.f62964a;
        }

        public final void invoke(ButtonStyle style, InterfaceC6988n interfaceC6988n, int i10) {
            kotlin.jvm.internal.l.g(style, "style");
            if ((i10 & 6) == 0) {
                i10 |= (i10 & 8) == 0 ? interfaceC6988n.O(style) : interfaceC6988n.C(style) ? 4 : 2;
            }
            if ((i10 & 19) == 18 && interfaceC6988n.j()) {
                interfaceC6988n.I();
                return;
            }
            String str = LargeButtonKt.LargeButtonLoadingPreview$lambda$10(this.$withSubText$delegate) ? "Caption1" : null;
            ButtonLoadingState buttonLoadingState = this.$loading;
            interfaceC6988n.P(5004770);
            boolean zO = interfaceC6988n.O(this.$loadingInt);
            final InterfaceC6996r0 interfaceC6996r0 = this.$loadingInt;
            Object objA = interfaceC6988n.A();
            if (zO || objA == InterfaceC6988n.a.f86081a) {
                objA = new p308oi.a() { // from class: com.apple.mediaservices.amsuikit.ui.components.C
                    @Override // p308oi.a
                    public final Object invoke() {
                        return LargeButtonKt.C43432.invoke$lambda$1$lambda$0(interfaceC6996r0);
                    }
                };
                interfaceC6988n.t(objA);
            }
            interfaceC6988n.J();
            LargeButtonKt.LargeButton("Headline", null, str, false, style, buttonLoadingState, (p308oi.a) objA, interfaceC6988n, ((i10 << 12) & 57344) | 6, 10);
        }
    }

    private static final void ForAllButtonStyles(final p308oi.p<? super InterfaceC6988n, ? super Integer, Unit> pVar, final p308oi.q<? super ButtonStyle, ? super InterfaceC6988n, ? super Integer, Unit> qVar, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        int i12;
        C6994q c6994qI = interfaceC6988n.i(-1092486122);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (c6994qI.C(pVar) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= c6994qI.C(qVar) ? 32 : 16;
        }
        if ((i12 & 19) == 18 && c6994qI.j()) {
            c6994qI.I();
        } else {
            if (i13 != 0) {
                pVar = ComposableSingletons$LargeButtonKt.INSTANCE.getLambda$1880649243$AMSUIKit_release();
            }
            AMSUIKitThemeKt.AMSUIKitTheme(false, false, null, null, null, null, null, H0.i.c(1624666074, true, new p308oi.p<InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt.ForAllButtonStyles.1
                @Override // p308oi.p
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC6988n interfaceC6988n2, Integer num) {
                    invoke(interfaceC6988n2, num.intValue());
                    return Unit.f62964a;
                }

                public final void invoke(InterfaceC6988n interfaceC6988n2, int i14) {
                    InterfaceC6988n interfaceC6988n3 = interfaceC6988n2;
                    int i15 = 0;
                    if ((i14 & 3) == 2 && interfaceC6988n3.j()) {
                        interfaceC6988n3.I();
                        return;
                    }
                    O0.i iVarC = i1.c(C1565w.b(C2062f1.e(O0.i.a.f14365a, 1.0f), AMSUIKitTheme.INSTANCE.getColorScheme(interfaceC6988n3, 6).m459getWhite0d7_KjU(), a0.f23213a), i1.b(interfaceC6988n3), true, true);
                    p308oi.p<InterfaceC6988n, Integer, Unit> pVar2 = pVar;
                    p308oi.q<ButtonStyle, InterfaceC6988n, Integer, Unit> qVar2 = qVar;
                    C2103z c2103zA = C2099x.a(C2057e.f18733c, O0.c.a.f14350m, interfaceC6988n3, 0);
                    int iHashCode = Long.hashCode(interfaceC6988n3.m());
                    J0 j0Q = interfaceC6988n3.q();
                    O0.i iVarC2 = O0.h.c(iVarC, interfaceC6988n3);
                    InterfaceC5563g.f66765I.getClass();
                    o1.E.a aVar = InterfaceC5563g.a.f66767b;
                    if (interfaceC6988n3.k() == null) {
                        K.g();
                        throw null;
                    }
                    interfaceC6988n3.G();
                    if (interfaceC6988n3.g()) {
                        interfaceC6988n3.H(aVar);
                    } else {
                        interfaceC6988n3.r();
                    }
                    H1.c(c2103zA, InterfaceC5563g.a.f66771f, interfaceC6988n3);
                    H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n3);
                    H1.a(interfaceC6988n3, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
                    H1.b(interfaceC6988n3, InterfaceC5563g.a.f66773h);
                    H1.c(iVarC2, InterfaceC5563g.a.f66769d, interfaceC6988n3);
                    pVar2.invoke(interfaceC6988n3, 0);
                    List<ButtonStyle> listT = p042bi.o.t(ButtonStyle.Plain.INSTANCE, ButtonStyle.BezeledGray.INSTANCE, ButtonStyle.BezeledTinted.INSTANCE, ButtonStyle.BezeledFilled.INSTANCE);
                    interfaceC6988n3.P(-1168965249);
                    for (ButtonStyle buttonStyle : listT) {
                        p308oi.q<ButtonStyle, InterfaceC6988n, Integer, Unit> qVar3 = qVar2;
                        int i16 = i15;
                        S5.b(buttonStyle.toString(), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC6988n2, 0, 0, 262142);
                        interfaceC6988n3 = interfaceC6988n2;
                        qVar3.invoke(buttonStyle, interfaceC6988n3, Integer.valueOf(i16));
                        qVar2 = qVar3;
                        i15 = i16;
                    }
                    interfaceC6988n3.J();
                    interfaceC6988n3.u();
                }
            }, c6994qI), c6994qI, 12582912, 127);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: com.apple.mediaservices.amsuikit.ui.components.y
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    int i14 = i10;
                    int i15 = i11;
                    return LargeButtonKt.ForAllButtonStyles$lambda$4(pVar, qVar, i14, i15, (InterfaceC6988n) obj, iIntValue);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ForAllButtonStyles$lambda$4(p308oi.p pVar, p308oi.q qVar, int i10, int i11, InterfaceC6988n interfaceC6988n, int i12) {
        ForAllButtonStyles(pVar, qVar, interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(i10 | 1), i11);
        return Unit.f62964a;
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
    public static final void LargeButton(final String text, O0.i iVar, String str, boolean z10, ButtonStyle buttonStyle, ButtonLoadingState buttonLoadingState, final p308oi.a<Unit> onClick, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        int i12;
        O0.i iVar2;
        int i13;
        final String str2;
        int i14;
        int i15;
        boolean z11;
        int i16;
        int i17;
        boolean zC;
        int i18;
        int i19;
        int iOrdinal;
        int i20;
        int i21;
        O0.i iVar3;
        ButtonLoadingState buttonLoadingState2;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        Object objA;
        final String str3;
        final O0.i iVar4;
        final boolean z16;
        final ButtonLoadingState buttonLoadingState3;
        final ButtonStyle buttonStyle2;
        S0 s0A0;
        final ButtonStyle buttonStyle3 = buttonStyle;
        kotlin.jvm.internal.l.g(text, "text");
        kotlin.jvm.internal.l.g(onClick, "onClick");
        C6994q c6994qI = interfaceC6988n.i(-1482865451);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (c6994qI.O(text) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i22 = i11 & 2;
        if (i22 == 0) {
            if ((i10 & 48) == 0) {
                iVar2 = iVar;
                i12 |= c6994qI.O(iVar2) ? 32 : 16;
            }
            i13 = i11 & 4;
            if (i13 != 0) {
                if ((i10 & BR.showDescription) == 0) {
                    str2 = str;
                    if (c6994qI.O(str2)) {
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
                        if (c6994qI.c(z11)) {
                            i16 = com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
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
                            zC = c6994qI.O(buttonStyle3);
                        } else {
                            zC = c6994qI.C(buttonStyle3);
                        }
                        if (zC) {
                            i18 = com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                        } else {
                            i18 = com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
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
                            if (c6994qI.e(iOrdinal)) {
                                i20 = 131072;
                            } else {
                                i20 = com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
                            }
                            i12 |= i20;
                        }
                        if ((i11 & 64) != 0) {
                            i12 |= 1572864;
                        } else if ((i10 & 1572864) == 0) {
                            if (c6994qI.C(onClick)) {
                                i21 = 1048576;
                            } else {
                                i21 = 524288;
                            }
                            i12 |= i21;
                        }
                        if ((599187 & i12) == 599186 || !c6994qI.j()) {
                            if (i22 != 0) {
                                iVar3 = O0.i.a.f14365a;
                            } else {
                                iVar3 = iVar2;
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
                            H0.h hVarC = H0.i.c(2045744365, true, new p308oi.q<O0.i, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt$LargeButton$buttonContent$1
                                @Override // p308oi.q
                                public /* bridge */ /* synthetic */ Unit invoke(O0.i iVar5, InterfaceC6988n interfaceC6988n2, Integer num) {
                                    invoke(iVar5, interfaceC6988n2, num.intValue());
                                    return Unit.f62964a;
                                }

                                public final void invoke(O0.i modifier, InterfaceC6988n interfaceC6988n2, int i23) {
                                    int i24;
                                    kotlin.jvm.internal.l.g(modifier, "modifier");
                                    if ((i23 & 6) == 0) {
                                        i24 = i23 | (interfaceC6988n2.O(modifier) ? 4 : 2);
                                    } else {
                                        i24 = i23;
                                    }
                                    if ((i24 & 19) == 18 && interfaceC6988n2.j()) {
                                        interfaceC6988n2.I();
                                        return;
                                    }
                                    O0.e.a aVar = O0.c.a.f14351n;
                                    ButtonStyle buttonStyle4 = buttonStyle3;
                                    String str4 = text;
                                    String str5 = str2;
                                    C2103z c2103zA = C2099x.a(C2057e.f18733c, aVar, interfaceC6988n2, 48);
                                    int iHashCode = Long.hashCode(interfaceC6988n2.m());
                                    J0 j0Q = interfaceC6988n2.q();
                                    O0.i iVarC = O0.h.c(modifier, interfaceC6988n2);
                                    InterfaceC5563g.f66765I.getClass();
                                    o1.E.a aVar2 = InterfaceC5563g.a.f66767b;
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
                                    S5.b(str4, null, buttonStyle4.getTextColor(interfaceC6988n2, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AMSUIKitTheme.INSTANCE.getTypography(interfaceC6988n2, 6).getHeadline(), interfaceC6988n2, 0, 0, 131066);
                                    interfaceC6988n2.P(50950760);
                                    if (str5 != null) {
                                        S5.b(str5, null, buttonStyle4.getTextColor(interfaceC6988n2, 0), O1.q.k(6), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC6988n2, 24576, 0, 262122);
                                    }
                                    interfaceC6988n2.J();
                                    interfaceC6988n2.u();
                                }
                            }, c6994qI);
                            if (str2 == null) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            c6994qI.P(-1633490746);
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
                            objA = c6994qI.A();
                            if (z15 || objA == InterfaceC6988n.a.f86081a) {
                                objA = new Sb.K(buttonLoadingState2, 3, onClick);
                                c6994qI.t(objA);
                            }
                            c6994qI.Y(false);
                            int i23 = (i12 & 112) | 196608;
                            int i24 = i12 >> 3;
                            boolean z17 = z11;
                            boolean z18 = z12;
                            ButtonStyle buttonStyle4 = buttonStyle3;
                            O0.i iVar5 = iVar3;
                            LargeButton(z18, iVar5, z17, buttonStyle4, (p308oi.a) objA, H0.i.c(-1746860526, true, new AnonymousClass2(buttonLoadingState2, hVarC, buttonStyle3), c6994qI), c6994qI, i23 | (i24 & 896) | (i24 & 7168), 0);
                            str3 = str2;
                            iVar4 = iVar5;
                            z16 = z17;
                            buttonLoadingState3 = buttonLoadingState2;
                            buttonStyle2 = buttonStyle4;
                        } else {
                            c6994qI.I();
                            buttonStyle2 = buttonStyle3;
                            iVar4 = iVar2;
                            str3 = str2;
                            z16 = z11;
                            buttonLoadingState3 = buttonLoadingState;
                        }
                        s0A0 = c6994qI.a0();
                        if (s0A0 != null) {
                            s0A0.f85921d = new p308oi.p() { // from class: com.apple.mediaservices.amsuikit.ui.components.v
                                @Override // p308oi.p
                                public final Object invoke(Object obj, Object obj2) {
                                    int iIntValue = ((Integer) obj2).intValue();
                                    String str4 = text;
                                    p308oi.a aVar = onClick;
                                    int i25 = i10;
                                    int i26 = i11;
                                    return LargeButtonKt.LargeButton$lambda$2(str4, iVar4, str3, z16, buttonStyle2, buttonLoadingState3, aVar, i25, i26, (InterfaceC6988n) obj, iIntValue);
                                }
                            };
                        }
                    }
                    i12 |= 196608;
                    if ((i11 & 64) != 0) {
                        i12 |= 1572864;
                    } else if ((i10 & 1572864) == 0) {
                        if (c6994qI.C(onClick)) {
                            i21 = 1048576;
                        } else {
                            i21 = 524288;
                        }
                        i12 |= i21;
                    }
                    if ((599187 & i12) == 599186) {
                        if (i22 != 0) {
                            iVar3 = O0.i.a.f14365a;
                        } else {
                            iVar3 = iVar2;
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
                        H0.h hVarC2 = H0.i.c(2045744365, true, new p308oi.q<O0.i, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt$LargeButton$buttonContent$1
                            @Override // p308oi.q
                            public /* bridge */ /* synthetic */ Unit invoke(O0.i iVar6, InterfaceC6988n interfaceC6988n2, Integer num) {
                                invoke(iVar6, interfaceC6988n2, num.intValue());
                                return Unit.f62964a;
                            }

                            public final void invoke(O0.i modifier, InterfaceC6988n interfaceC6988n2, int i25) {
                                int i26;
                                kotlin.jvm.internal.l.g(modifier, "modifier");
                                if ((i25 & 6) == 0) {
                                    i26 = i25 | (interfaceC6988n2.O(modifier) ? 4 : 2);
                                } else {
                                    i26 = i25;
                                }
                                if ((i26 & 19) == 18 && interfaceC6988n2.j()) {
                                    interfaceC6988n2.I();
                                    return;
                                }
                                O0.e.a aVar = O0.c.a.f14351n;
                                ButtonStyle buttonStyle5 = buttonStyle3;
                                String str4 = text;
                                String str5 = str2;
                                C2103z c2103zA = C2099x.a(C2057e.f18733c, aVar, interfaceC6988n2, 48);
                                int iHashCode = Long.hashCode(interfaceC6988n2.m());
                                J0 j0Q = interfaceC6988n2.q();
                                O0.i iVarC = O0.h.c(modifier, interfaceC6988n2);
                                InterfaceC5563g.f66765I.getClass();
                                o1.E.a aVar2 = InterfaceC5563g.a.f66767b;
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
                                S5.b(str4, null, buttonStyle5.getTextColor(interfaceC6988n2, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AMSUIKitTheme.INSTANCE.getTypography(interfaceC6988n2, 6).getHeadline(), interfaceC6988n2, 0, 0, 131066);
                                interfaceC6988n2.P(50950760);
                                if (str5 != null) {
                                    S5.b(str5, null, buttonStyle5.getTextColor(interfaceC6988n2, 0), O1.q.k(6), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC6988n2, 24576, 0, 262122);
                                }
                                interfaceC6988n2.J();
                                interfaceC6988n2.u();
                            }
                        }, c6994qI);
                        if (str2 == null) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        c6994qI.P(-1633490746);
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
                        objA = c6994qI.A();
                        if (z15) {
                            objA = new Sb.K(buttonLoadingState2, 3, onClick);
                            c6994qI.t(objA);
                        } else {
                            objA = new Sb.K(buttonLoadingState2, 3, onClick);
                            c6994qI.t(objA);
                        }
                        c6994qI.Y(false);
                        int i25 = (i12 & 112) | 196608;
                        int i26 = i12 >> 3;
                        boolean z19 = z11;
                        boolean z110 = z12;
                        ButtonStyle buttonStyle5 = buttonStyle3;
                        O0.i iVar6 = iVar3;
                        LargeButton(z110, iVar6, z19, buttonStyle5, (p308oi.a) objA, H0.i.c(-1746860526, true, new AnonymousClass2(buttonLoadingState2, hVarC2, buttonStyle3), c6994qI), c6994qI, i25 | (i26 & 896) | (i26 & 7168), 0);
                        str3 = str2;
                        iVar4 = iVar6;
                        z16 = z19;
                        buttonLoadingState3 = buttonLoadingState2;
                        buttonStyle2 = buttonStyle5;
                    } else {
                        if (i22 != 0) {
                            iVar3 = O0.i.a.f14365a;
                        } else {
                            iVar3 = iVar2;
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
                        H0.h hVarC3 = H0.i.c(2045744365, true, new p308oi.q<O0.i, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt$LargeButton$buttonContent$1
                            @Override // p308oi.q
                            public /* bridge */ /* synthetic */ Unit invoke(O0.i iVar7, InterfaceC6988n interfaceC6988n2, Integer num) {
                                invoke(iVar7, interfaceC6988n2, num.intValue());
                                return Unit.f62964a;
                            }

                            public final void invoke(O0.i modifier, InterfaceC6988n interfaceC6988n2, int i27) {
                                int i28;
                                kotlin.jvm.internal.l.g(modifier, "modifier");
                                if ((i27 & 6) == 0) {
                                    i28 = i27 | (interfaceC6988n2.O(modifier) ? 4 : 2);
                                } else {
                                    i28 = i27;
                                }
                                if ((i28 & 19) == 18 && interfaceC6988n2.j()) {
                                    interfaceC6988n2.I();
                                    return;
                                }
                                O0.e.a aVar = O0.c.a.f14351n;
                                ButtonStyle buttonStyle6 = buttonStyle3;
                                String str4 = text;
                                String str5 = str2;
                                C2103z c2103zA = C2099x.a(C2057e.f18733c, aVar, interfaceC6988n2, 48);
                                int iHashCode = Long.hashCode(interfaceC6988n2.m());
                                J0 j0Q = interfaceC6988n2.q();
                                O0.i iVarC = O0.h.c(modifier, interfaceC6988n2);
                                InterfaceC5563g.f66765I.getClass();
                                o1.E.a aVar2 = InterfaceC5563g.a.f66767b;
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
                                S5.b(str4, null, buttonStyle6.getTextColor(interfaceC6988n2, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AMSUIKitTheme.INSTANCE.getTypography(interfaceC6988n2, 6).getHeadline(), interfaceC6988n2, 0, 0, 131066);
                                interfaceC6988n2.P(50950760);
                                if (str5 != null) {
                                    S5.b(str5, null, buttonStyle6.getTextColor(interfaceC6988n2, 0), O1.q.k(6), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC6988n2, 24576, 0, 262122);
                                }
                                interfaceC6988n2.J();
                                interfaceC6988n2.u();
                            }
                        }, c6994qI);
                        if (str2 == null) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        c6994qI.P(-1633490746);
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
                        objA = c6994qI.A();
                        if (z15) {
                            objA = new Sb.K(buttonLoadingState2, 3, onClick);
                            c6994qI.t(objA);
                        } else {
                            objA = new Sb.K(buttonLoadingState2, 3, onClick);
                            c6994qI.t(objA);
                        }
                        c6994qI.Y(false);
                        int i27 = (i12 & 112) | 196608;
                        int i28 = i12 >> 3;
                        boolean z111 = z11;
                        boolean z112 = z12;
                        ButtonStyle buttonStyle6 = buttonStyle3;
                        O0.i iVar7 = iVar3;
                        LargeButton(z112, iVar7, z111, buttonStyle6, (p308oi.a) objA, H0.i.c(-1746860526, true, new AnonymousClass2(buttonLoadingState2, hVarC3, buttonStyle3), c6994qI), c6994qI, i27 | (i28 & 896) | (i28 & 7168), 0);
                        str3 = str2;
                        iVar4 = iVar7;
                        z16 = z111;
                        buttonLoadingState3 = buttonLoadingState2;
                        buttonStyle2 = buttonStyle6;
                    }
                    s0A0 = c6994qI.a0();
                    if (s0A0 != null) {
                        s0A0.f85921d = new p308oi.p() { // from class: com.apple.mediaservices.amsuikit.ui.components.v
                            @Override // p308oi.p
                            public final Object invoke(Object obj, Object obj2) {
                                int iIntValue = ((Integer) obj2).intValue();
                                String str4 = text;
                                p308oi.a aVar = onClick;
                                int i29 = i10;
                                int i210 = i11;
                                return LargeButtonKt.LargeButton$lambda$2(str4, iVar4, str3, z16, buttonStyle2, buttonLoadingState3, aVar, i29, i210, (InterfaceC6988n) obj, iIntValue);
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
                        zC = c6994qI.O(buttonStyle3);
                    } else {
                        zC = c6994qI.C(buttonStyle3);
                    }
                    if (zC) {
                        i18 = com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                    } else {
                        i18 = com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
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
                        if (c6994qI.e(iOrdinal)) {
                            i20 = 131072;
                        } else {
                            i20 = com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
                        }
                        i12 |= i20;
                    }
                    if ((i11 & 64) != 0) {
                        i12 |= 1572864;
                    } else if ((i10 & 1572864) == 0) {
                        if (c6994qI.C(onClick)) {
                            i21 = 1048576;
                        } else {
                            i21 = 524288;
                        }
                        i12 |= i21;
                    }
                    if ((599187 & i12) == 599186) {
                        if (i22 != 0) {
                            iVar3 = O0.i.a.f14365a;
                        } else {
                            iVar3 = iVar2;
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
                        H0.h hVarC4 = H0.i.c(2045744365, true, new p308oi.q<O0.i, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt$LargeButton$buttonContent$1
                            @Override // p308oi.q
                            public /* bridge */ /* synthetic */ Unit invoke(O0.i iVar8, InterfaceC6988n interfaceC6988n2, Integer num) {
                                invoke(iVar8, interfaceC6988n2, num.intValue());
                                return Unit.f62964a;
                            }

                            public final void invoke(O0.i modifier, InterfaceC6988n interfaceC6988n2, int i29) {
                                int i210;
                                kotlin.jvm.internal.l.g(modifier, "modifier");
                                if ((i29 & 6) == 0) {
                                    i210 = i29 | (interfaceC6988n2.O(modifier) ? 4 : 2);
                                } else {
                                    i210 = i29;
                                }
                                if ((i210 & 19) == 18 && interfaceC6988n2.j()) {
                                    interfaceC6988n2.I();
                                    return;
                                }
                                O0.e.a aVar = O0.c.a.f14351n;
                                ButtonStyle buttonStyle7 = buttonStyle3;
                                String str4 = text;
                                String str5 = str2;
                                C2103z c2103zA = C2099x.a(C2057e.f18733c, aVar, interfaceC6988n2, 48);
                                int iHashCode = Long.hashCode(interfaceC6988n2.m());
                                J0 j0Q = interfaceC6988n2.q();
                                O0.i iVarC = O0.h.c(modifier, interfaceC6988n2);
                                InterfaceC5563g.f66765I.getClass();
                                o1.E.a aVar2 = InterfaceC5563g.a.f66767b;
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
                                S5.b(str4, null, buttonStyle7.getTextColor(interfaceC6988n2, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AMSUIKitTheme.INSTANCE.getTypography(interfaceC6988n2, 6).getHeadline(), interfaceC6988n2, 0, 0, 131066);
                                interfaceC6988n2.P(50950760);
                                if (str5 != null) {
                                    S5.b(str5, null, buttonStyle7.getTextColor(interfaceC6988n2, 0), O1.q.k(6), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC6988n2, 24576, 0, 262122);
                                }
                                interfaceC6988n2.J();
                                interfaceC6988n2.u();
                            }
                        }, c6994qI);
                        if (str2 == null) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        c6994qI.P(-1633490746);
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
                        objA = c6994qI.A();
                        if (z15) {
                            objA = new Sb.K(buttonLoadingState2, 3, onClick);
                            c6994qI.t(objA);
                        } else {
                            objA = new Sb.K(buttonLoadingState2, 3, onClick);
                            c6994qI.t(objA);
                        }
                        c6994qI.Y(false);
                        int i29 = (i12 & 112) | 196608;
                        int i210 = i12 >> 3;
                        boolean z113 = z11;
                        boolean z114 = z12;
                        ButtonStyle buttonStyle7 = buttonStyle3;
                        O0.i iVar8 = iVar3;
                        LargeButton(z114, iVar8, z113, buttonStyle7, (p308oi.a) objA, H0.i.c(-1746860526, true, new AnonymousClass2(buttonLoadingState2, hVarC4, buttonStyle3), c6994qI), c6994qI, i29 | (i210 & 896) | (i210 & 7168), 0);
                        str3 = str2;
                        iVar4 = iVar8;
                        z16 = z113;
                        buttonLoadingState3 = buttonLoadingState2;
                        buttonStyle2 = buttonStyle7;
                    } else {
                        if (i22 != 0) {
                            iVar3 = O0.i.a.f14365a;
                        } else {
                            iVar3 = iVar2;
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
                        H0.h hVarC5 = H0.i.c(2045744365, true, new p308oi.q<O0.i, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt$LargeButton$buttonContent$1
                            @Override // p308oi.q
                            public /* bridge */ /* synthetic */ Unit invoke(O0.i iVar9, InterfaceC6988n interfaceC6988n2, Integer num) {
                                invoke(iVar9, interfaceC6988n2, num.intValue());
                                return Unit.f62964a;
                            }

                            public final void invoke(O0.i modifier, InterfaceC6988n interfaceC6988n2, int i211) {
                                int i212;
                                kotlin.jvm.internal.l.g(modifier, "modifier");
                                if ((i211 & 6) == 0) {
                                    i212 = i211 | (interfaceC6988n2.O(modifier) ? 4 : 2);
                                } else {
                                    i212 = i211;
                                }
                                if ((i212 & 19) == 18 && interfaceC6988n2.j()) {
                                    interfaceC6988n2.I();
                                    return;
                                }
                                O0.e.a aVar = O0.c.a.f14351n;
                                ButtonStyle buttonStyle8 = buttonStyle3;
                                String str4 = text;
                                String str5 = str2;
                                C2103z c2103zA = C2099x.a(C2057e.f18733c, aVar, interfaceC6988n2, 48);
                                int iHashCode = Long.hashCode(interfaceC6988n2.m());
                                J0 j0Q = interfaceC6988n2.q();
                                O0.i iVarC = O0.h.c(modifier, interfaceC6988n2);
                                InterfaceC5563g.f66765I.getClass();
                                o1.E.a aVar2 = InterfaceC5563g.a.f66767b;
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
                                S5.b(str4, null, buttonStyle8.getTextColor(interfaceC6988n2, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AMSUIKitTheme.INSTANCE.getTypography(interfaceC6988n2, 6).getHeadline(), interfaceC6988n2, 0, 0, 131066);
                                interfaceC6988n2.P(50950760);
                                if (str5 != null) {
                                    S5.b(str5, null, buttonStyle8.getTextColor(interfaceC6988n2, 0), O1.q.k(6), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC6988n2, 24576, 0, 262122);
                                }
                                interfaceC6988n2.J();
                                interfaceC6988n2.u();
                            }
                        }, c6994qI);
                        if (str2 == null) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        c6994qI.P(-1633490746);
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
                        objA = c6994qI.A();
                        if (z15) {
                            objA = new Sb.K(buttonLoadingState2, 3, onClick);
                            c6994qI.t(objA);
                        } else {
                            objA = new Sb.K(buttonLoadingState2, 3, onClick);
                            c6994qI.t(objA);
                        }
                        c6994qI.Y(false);
                        int i211 = (i12 & 112) | 196608;
                        int i212 = i12 >> 3;
                        boolean z115 = z11;
                        boolean z116 = z12;
                        ButtonStyle buttonStyle8 = buttonStyle3;
                        O0.i iVar9 = iVar3;
                        LargeButton(z116, iVar9, z115, buttonStyle8, (p308oi.a) objA, H0.i.c(-1746860526, true, new AnonymousClass2(buttonLoadingState2, hVarC5, buttonStyle3), c6994qI), c6994qI, i211 | (i212 & 896) | (i212 & 7168), 0);
                        str3 = str2;
                        iVar4 = iVar9;
                        z16 = z115;
                        buttonLoadingState3 = buttonLoadingState2;
                        buttonStyle2 = buttonStyle8;
                    }
                    s0A0 = c6994qI.a0();
                    if (s0A0 != null) {
                        s0A0.f85921d = new p308oi.p() { // from class: com.apple.mediaservices.amsuikit.ui.components.v
                            @Override // p308oi.p
                            public final Object invoke(Object obj, Object obj2) {
                                int iIntValue = ((Integer) obj2).intValue();
                                String str4 = text;
                                p308oi.a aVar = onClick;
                                int i213 = i10;
                                int i214 = i11;
                                return LargeButtonKt.LargeButton$lambda$2(str4, iVar4, str3, z16, buttonStyle2, buttonLoadingState3, aVar, i213, i214, (InterfaceC6988n) obj, iIntValue);
                            }
                        };
                    }
                }
                i12 |= 196608;
                if ((i11 & 64) != 0) {
                    i12 |= 1572864;
                } else if ((i10 & 1572864) == 0) {
                    if (c6994qI.C(onClick)) {
                        i21 = 1048576;
                    } else {
                        i21 = 524288;
                    }
                    i12 |= i21;
                }
                if ((599187 & i12) == 599186) {
                    if (i22 != 0) {
                        iVar3 = O0.i.a.f14365a;
                    } else {
                        iVar3 = iVar2;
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
                    H0.h hVarC6 = H0.i.c(2045744365, true, new p308oi.q<O0.i, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt$LargeButton$buttonContent$1
                        @Override // p308oi.q
                        public /* bridge */ /* synthetic */ Unit invoke(O0.i iVar10, InterfaceC6988n interfaceC6988n2, Integer num) {
                            invoke(iVar10, interfaceC6988n2, num.intValue());
                            return Unit.f62964a;
                        }

                        public final void invoke(O0.i modifier, InterfaceC6988n interfaceC6988n2, int i213) {
                            int i214;
                            kotlin.jvm.internal.l.g(modifier, "modifier");
                            if ((i213 & 6) == 0) {
                                i214 = i213 | (interfaceC6988n2.O(modifier) ? 4 : 2);
                            } else {
                                i214 = i213;
                            }
                            if ((i214 & 19) == 18 && interfaceC6988n2.j()) {
                                interfaceC6988n2.I();
                                return;
                            }
                            O0.e.a aVar = O0.c.a.f14351n;
                            ButtonStyle buttonStyle9 = buttonStyle3;
                            String str4 = text;
                            String str5 = str2;
                            C2103z c2103zA = C2099x.a(C2057e.f18733c, aVar, interfaceC6988n2, 48);
                            int iHashCode = Long.hashCode(interfaceC6988n2.m());
                            J0 j0Q = interfaceC6988n2.q();
                            O0.i iVarC = O0.h.c(modifier, interfaceC6988n2);
                            InterfaceC5563g.f66765I.getClass();
                            o1.E.a aVar2 = InterfaceC5563g.a.f66767b;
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
                            S5.b(str4, null, buttonStyle9.getTextColor(interfaceC6988n2, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AMSUIKitTheme.INSTANCE.getTypography(interfaceC6988n2, 6).getHeadline(), interfaceC6988n2, 0, 0, 131066);
                            interfaceC6988n2.P(50950760);
                            if (str5 != null) {
                                S5.b(str5, null, buttonStyle9.getTextColor(interfaceC6988n2, 0), O1.q.k(6), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC6988n2, 24576, 0, 262122);
                            }
                            interfaceC6988n2.J();
                            interfaceC6988n2.u();
                        }
                    }, c6994qI);
                    if (str2 == null) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    c6994qI.P(-1633490746);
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
                    objA = c6994qI.A();
                    if (z15) {
                        objA = new Sb.K(buttonLoadingState2, 3, onClick);
                        c6994qI.t(objA);
                    } else {
                        objA = new Sb.K(buttonLoadingState2, 3, onClick);
                        c6994qI.t(objA);
                    }
                    c6994qI.Y(false);
                    int i213 = (i12 & 112) | 196608;
                    int i214 = i12 >> 3;
                    boolean z117 = z11;
                    boolean z118 = z12;
                    ButtonStyle buttonStyle9 = buttonStyle3;
                    O0.i iVar10 = iVar3;
                    LargeButton(z118, iVar10, z117, buttonStyle9, (p308oi.a) objA, H0.i.c(-1746860526, true, new AnonymousClass2(buttonLoadingState2, hVarC6, buttonStyle3), c6994qI), c6994qI, i213 | (i214 & 896) | (i214 & 7168), 0);
                    str3 = str2;
                    iVar4 = iVar10;
                    z16 = z117;
                    buttonLoadingState3 = buttonLoadingState2;
                    buttonStyle2 = buttonStyle9;
                } else {
                    if (i22 != 0) {
                        iVar3 = O0.i.a.f14365a;
                    } else {
                        iVar3 = iVar2;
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
                    H0.h hVarC7 = H0.i.c(2045744365, true, new p308oi.q<O0.i, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt$LargeButton$buttonContent$1
                        @Override // p308oi.q
                        public /* bridge */ /* synthetic */ Unit invoke(O0.i iVar11, InterfaceC6988n interfaceC6988n2, Integer num) {
                            invoke(iVar11, interfaceC6988n2, num.intValue());
                            return Unit.f62964a;
                        }

                        public final void invoke(O0.i modifier, InterfaceC6988n interfaceC6988n2, int i215) {
                            int i216;
                            kotlin.jvm.internal.l.g(modifier, "modifier");
                            if ((i215 & 6) == 0) {
                                i216 = i215 | (interfaceC6988n2.O(modifier) ? 4 : 2);
                            } else {
                                i216 = i215;
                            }
                            if ((i216 & 19) == 18 && interfaceC6988n2.j()) {
                                interfaceC6988n2.I();
                                return;
                            }
                            O0.e.a aVar = O0.c.a.f14351n;
                            ButtonStyle buttonStyle10 = buttonStyle3;
                            String str4 = text;
                            String str5 = str2;
                            C2103z c2103zA = C2099x.a(C2057e.f18733c, aVar, interfaceC6988n2, 48);
                            int iHashCode = Long.hashCode(interfaceC6988n2.m());
                            J0 j0Q = interfaceC6988n2.q();
                            O0.i iVarC = O0.h.c(modifier, interfaceC6988n2);
                            InterfaceC5563g.f66765I.getClass();
                            o1.E.a aVar2 = InterfaceC5563g.a.f66767b;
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
                            S5.b(str4, null, buttonStyle10.getTextColor(interfaceC6988n2, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AMSUIKitTheme.INSTANCE.getTypography(interfaceC6988n2, 6).getHeadline(), interfaceC6988n2, 0, 0, 131066);
                            interfaceC6988n2.P(50950760);
                            if (str5 != null) {
                                S5.b(str5, null, buttonStyle10.getTextColor(interfaceC6988n2, 0), O1.q.k(6), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC6988n2, 24576, 0, 262122);
                            }
                            interfaceC6988n2.J();
                            interfaceC6988n2.u();
                        }
                    }, c6994qI);
                    if (str2 == null) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    c6994qI.P(-1633490746);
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
                    objA = c6994qI.A();
                    if (z15) {
                        objA = new Sb.K(buttonLoadingState2, 3, onClick);
                        c6994qI.t(objA);
                    } else {
                        objA = new Sb.K(buttonLoadingState2, 3, onClick);
                        c6994qI.t(objA);
                    }
                    c6994qI.Y(false);
                    int i215 = (i12 & 112) | 196608;
                    int i216 = i12 >> 3;
                    boolean z119 = z11;
                    boolean z1110 = z12;
                    ButtonStyle buttonStyle10 = buttonStyle3;
                    O0.i iVar11 = iVar3;
                    LargeButton(z1110, iVar11, z119, buttonStyle10, (p308oi.a) objA, H0.i.c(-1746860526, true, new AnonymousClass2(buttonLoadingState2, hVarC7, buttonStyle3), c6994qI), c6994qI, i215 | (i216 & 896) | (i216 & 7168), 0);
                    str3 = str2;
                    iVar4 = iVar11;
                    z16 = z119;
                    buttonLoadingState3 = buttonLoadingState2;
                    buttonStyle2 = buttonStyle10;
                }
                s0A0 = c6994qI.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p308oi.p() { // from class: com.apple.mediaservices.amsuikit.ui.components.v
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            int iIntValue = ((Integer) obj2).intValue();
                            String str4 = text;
                            p308oi.a aVar = onClick;
                            int i217 = i10;
                            int i218 = i11;
                            return LargeButtonKt.LargeButton$lambda$2(str4, iVar4, str3, z16, buttonStyle2, buttonLoadingState3, aVar, i217, i218, (InterfaceC6988n) obj, iIntValue);
                        }
                    };
                }
            }
            i12 |= BR.showDescription;
            str2 = str;
            i15 = i11 & 8;
            if (i15 != 0) {
                if ((i10 & 3072) == 0) {
                    z11 = z10;
                    if (c6994qI.c(z11)) {
                        i16 = com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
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
                        zC = c6994qI.O(buttonStyle3);
                    } else {
                        zC = c6994qI.C(buttonStyle3);
                    }
                    if (zC) {
                        i18 = com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                    } else {
                        i18 = com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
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
                        if (c6994qI.e(iOrdinal)) {
                            i20 = 131072;
                        } else {
                            i20 = com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
                        }
                        i12 |= i20;
                    }
                    if ((i11 & 64) != 0) {
                        i12 |= 1572864;
                    } else if ((i10 & 1572864) == 0) {
                        if (c6994qI.C(onClick)) {
                            i21 = 1048576;
                        } else {
                            i21 = 524288;
                        }
                        i12 |= i21;
                    }
                    if ((599187 & i12) == 599186) {
                        if (i22 != 0) {
                            iVar3 = O0.i.a.f14365a;
                        } else {
                            iVar3 = iVar2;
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
                        H0.h hVarC8 = H0.i.c(2045744365, true, new p308oi.q<O0.i, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt$LargeButton$buttonContent$1
                            @Override // p308oi.q
                            public /* bridge */ /* synthetic */ Unit invoke(O0.i iVar12, InterfaceC6988n interfaceC6988n2, Integer num) {
                                invoke(iVar12, interfaceC6988n2, num.intValue());
                                return Unit.f62964a;
                            }

                            public final void invoke(O0.i modifier, InterfaceC6988n interfaceC6988n2, int i217) {
                                int i218;
                                kotlin.jvm.internal.l.g(modifier, "modifier");
                                if ((i217 & 6) == 0) {
                                    i218 = i217 | (interfaceC6988n2.O(modifier) ? 4 : 2);
                                } else {
                                    i218 = i217;
                                }
                                if ((i218 & 19) == 18 && interfaceC6988n2.j()) {
                                    interfaceC6988n2.I();
                                    return;
                                }
                                O0.e.a aVar = O0.c.a.f14351n;
                                ButtonStyle buttonStyle11 = buttonStyle3;
                                String str4 = text;
                                String str5 = str2;
                                C2103z c2103zA = C2099x.a(C2057e.f18733c, aVar, interfaceC6988n2, 48);
                                int iHashCode = Long.hashCode(interfaceC6988n2.m());
                                J0 j0Q = interfaceC6988n2.q();
                                O0.i iVarC = O0.h.c(modifier, interfaceC6988n2);
                                InterfaceC5563g.f66765I.getClass();
                                o1.E.a aVar2 = InterfaceC5563g.a.f66767b;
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
                                S5.b(str4, null, buttonStyle11.getTextColor(interfaceC6988n2, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AMSUIKitTheme.INSTANCE.getTypography(interfaceC6988n2, 6).getHeadline(), interfaceC6988n2, 0, 0, 131066);
                                interfaceC6988n2.P(50950760);
                                if (str5 != null) {
                                    S5.b(str5, null, buttonStyle11.getTextColor(interfaceC6988n2, 0), O1.q.k(6), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC6988n2, 24576, 0, 262122);
                                }
                                interfaceC6988n2.J();
                                interfaceC6988n2.u();
                            }
                        }, c6994qI);
                        if (str2 == null) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        c6994qI.P(-1633490746);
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
                        objA = c6994qI.A();
                        if (z15) {
                            objA = new Sb.K(buttonLoadingState2, 3, onClick);
                            c6994qI.t(objA);
                        } else {
                            objA = new Sb.K(buttonLoadingState2, 3, onClick);
                            c6994qI.t(objA);
                        }
                        c6994qI.Y(false);
                        int i217 = (i12 & 112) | 196608;
                        int i218 = i12 >> 3;
                        boolean z1111 = z11;
                        boolean z1112 = z12;
                        ButtonStyle buttonStyle11 = buttonStyle3;
                        O0.i iVar12 = iVar3;
                        LargeButton(z1112, iVar12, z1111, buttonStyle11, (p308oi.a) objA, H0.i.c(-1746860526, true, new AnonymousClass2(buttonLoadingState2, hVarC8, buttonStyle3), c6994qI), c6994qI, i217 | (i218 & 896) | (i218 & 7168), 0);
                        str3 = str2;
                        iVar4 = iVar12;
                        z16 = z1111;
                        buttonLoadingState3 = buttonLoadingState2;
                        buttonStyle2 = buttonStyle11;
                    } else {
                        if (i22 != 0) {
                            iVar3 = O0.i.a.f14365a;
                        } else {
                            iVar3 = iVar2;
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
                        H0.h hVarC9 = H0.i.c(2045744365, true, new p308oi.q<O0.i, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt$LargeButton$buttonContent$1
                            @Override // p308oi.q
                            public /* bridge */ /* synthetic */ Unit invoke(O0.i iVar13, InterfaceC6988n interfaceC6988n2, Integer num) {
                                invoke(iVar13, interfaceC6988n2, num.intValue());
                                return Unit.f62964a;
                            }

                            public final void invoke(O0.i modifier, InterfaceC6988n interfaceC6988n2, int i219) {
                                int i2110;
                                kotlin.jvm.internal.l.g(modifier, "modifier");
                                if ((i219 & 6) == 0) {
                                    i2110 = i219 | (interfaceC6988n2.O(modifier) ? 4 : 2);
                                } else {
                                    i2110 = i219;
                                }
                                if ((i2110 & 19) == 18 && interfaceC6988n2.j()) {
                                    interfaceC6988n2.I();
                                    return;
                                }
                                O0.e.a aVar = O0.c.a.f14351n;
                                ButtonStyle buttonStyle12 = buttonStyle3;
                                String str4 = text;
                                String str5 = str2;
                                C2103z c2103zA = C2099x.a(C2057e.f18733c, aVar, interfaceC6988n2, 48);
                                int iHashCode = Long.hashCode(interfaceC6988n2.m());
                                J0 j0Q = interfaceC6988n2.q();
                                O0.i iVarC = O0.h.c(modifier, interfaceC6988n2);
                                InterfaceC5563g.f66765I.getClass();
                                o1.E.a aVar2 = InterfaceC5563g.a.f66767b;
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
                                S5.b(str4, null, buttonStyle12.getTextColor(interfaceC6988n2, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AMSUIKitTheme.INSTANCE.getTypography(interfaceC6988n2, 6).getHeadline(), interfaceC6988n2, 0, 0, 131066);
                                interfaceC6988n2.P(50950760);
                                if (str5 != null) {
                                    S5.b(str5, null, buttonStyle12.getTextColor(interfaceC6988n2, 0), O1.q.k(6), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC6988n2, 24576, 0, 262122);
                                }
                                interfaceC6988n2.J();
                                interfaceC6988n2.u();
                            }
                        }, c6994qI);
                        if (str2 == null) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        c6994qI.P(-1633490746);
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
                        objA = c6994qI.A();
                        if (z15) {
                            objA = new Sb.K(buttonLoadingState2, 3, onClick);
                            c6994qI.t(objA);
                        } else {
                            objA = new Sb.K(buttonLoadingState2, 3, onClick);
                            c6994qI.t(objA);
                        }
                        c6994qI.Y(false);
                        int i219 = (i12 & 112) | 196608;
                        int i2110 = i12 >> 3;
                        boolean z1113 = z11;
                        boolean z1114 = z12;
                        ButtonStyle buttonStyle12 = buttonStyle3;
                        O0.i iVar13 = iVar3;
                        LargeButton(z1114, iVar13, z1113, buttonStyle12, (p308oi.a) objA, H0.i.c(-1746860526, true, new AnonymousClass2(buttonLoadingState2, hVarC9, buttonStyle3), c6994qI), c6994qI, i219 | (i2110 & 896) | (i2110 & 7168), 0);
                        str3 = str2;
                        iVar4 = iVar13;
                        z16 = z1113;
                        buttonLoadingState3 = buttonLoadingState2;
                        buttonStyle2 = buttonStyle12;
                    }
                    s0A0 = c6994qI.a0();
                    if (s0A0 != null) {
                        s0A0.f85921d = new p308oi.p() { // from class: com.apple.mediaservices.amsuikit.ui.components.v
                            @Override // p308oi.p
                            public final Object invoke(Object obj, Object obj2) {
                                int iIntValue = ((Integer) obj2).intValue();
                                String str4 = text;
                                p308oi.a aVar = onClick;
                                int i2111 = i10;
                                int i2112 = i11;
                                return LargeButtonKt.LargeButton$lambda$2(str4, iVar4, str3, z16, buttonStyle2, buttonLoadingState3, aVar, i2111, i2112, (InterfaceC6988n) obj, iIntValue);
                            }
                        };
                    }
                }
                i12 |= 196608;
                if ((i11 & 64) != 0) {
                    i12 |= 1572864;
                } else if ((i10 & 1572864) == 0) {
                    if (c6994qI.C(onClick)) {
                        i21 = 1048576;
                    } else {
                        i21 = 524288;
                    }
                    i12 |= i21;
                }
                if ((599187 & i12) == 599186) {
                    if (i22 != 0) {
                        iVar3 = O0.i.a.f14365a;
                    } else {
                        iVar3 = iVar2;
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
                    H0.h hVarC10 = H0.i.c(2045744365, true, new p308oi.q<O0.i, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt$LargeButton$buttonContent$1
                        @Override // p308oi.q
                        public /* bridge */ /* synthetic */ Unit invoke(O0.i iVar14, InterfaceC6988n interfaceC6988n2, Integer num) {
                            invoke(iVar14, interfaceC6988n2, num.intValue());
                            return Unit.f62964a;
                        }

                        public final void invoke(O0.i modifier, InterfaceC6988n interfaceC6988n2, int i2111) {
                            int i2112;
                            kotlin.jvm.internal.l.g(modifier, "modifier");
                            if ((i2111 & 6) == 0) {
                                i2112 = i2111 | (interfaceC6988n2.O(modifier) ? 4 : 2);
                            } else {
                                i2112 = i2111;
                            }
                            if ((i2112 & 19) == 18 && interfaceC6988n2.j()) {
                                interfaceC6988n2.I();
                                return;
                            }
                            O0.e.a aVar = O0.c.a.f14351n;
                            ButtonStyle buttonStyle13 = buttonStyle3;
                            String str4 = text;
                            String str5 = str2;
                            C2103z c2103zA = C2099x.a(C2057e.f18733c, aVar, interfaceC6988n2, 48);
                            int iHashCode = Long.hashCode(interfaceC6988n2.m());
                            J0 j0Q = interfaceC6988n2.q();
                            O0.i iVarC = O0.h.c(modifier, interfaceC6988n2);
                            InterfaceC5563g.f66765I.getClass();
                            o1.E.a aVar2 = InterfaceC5563g.a.f66767b;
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
                            S5.b(str4, null, buttonStyle13.getTextColor(interfaceC6988n2, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AMSUIKitTheme.INSTANCE.getTypography(interfaceC6988n2, 6).getHeadline(), interfaceC6988n2, 0, 0, 131066);
                            interfaceC6988n2.P(50950760);
                            if (str5 != null) {
                                S5.b(str5, null, buttonStyle13.getTextColor(interfaceC6988n2, 0), O1.q.k(6), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC6988n2, 24576, 0, 262122);
                            }
                            interfaceC6988n2.J();
                            interfaceC6988n2.u();
                        }
                    }, c6994qI);
                    if (str2 == null) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    c6994qI.P(-1633490746);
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
                    objA = c6994qI.A();
                    if (z15) {
                        objA = new Sb.K(buttonLoadingState2, 3, onClick);
                        c6994qI.t(objA);
                    } else {
                        objA = new Sb.K(buttonLoadingState2, 3, onClick);
                        c6994qI.t(objA);
                    }
                    c6994qI.Y(false);
                    int i2111 = (i12 & 112) | 196608;
                    int i2112 = i12 >> 3;
                    boolean z1115 = z11;
                    boolean z1116 = z12;
                    ButtonStyle buttonStyle13 = buttonStyle3;
                    O0.i iVar14 = iVar3;
                    LargeButton(z1116, iVar14, z1115, buttonStyle13, (p308oi.a) objA, H0.i.c(-1746860526, true, new AnonymousClass2(buttonLoadingState2, hVarC10, buttonStyle3), c6994qI), c6994qI, i2111 | (i2112 & 896) | (i2112 & 7168), 0);
                    str3 = str2;
                    iVar4 = iVar14;
                    z16 = z1115;
                    buttonLoadingState3 = buttonLoadingState2;
                    buttonStyle2 = buttonStyle13;
                } else {
                    if (i22 != 0) {
                        iVar3 = O0.i.a.f14365a;
                    } else {
                        iVar3 = iVar2;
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
                    H0.h hVarC11 = H0.i.c(2045744365, true, new p308oi.q<O0.i, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt$LargeButton$buttonContent$1
                        @Override // p308oi.q
                        public /* bridge */ /* synthetic */ Unit invoke(O0.i iVar15, InterfaceC6988n interfaceC6988n2, Integer num) {
                            invoke(iVar15, interfaceC6988n2, num.intValue());
                            return Unit.f62964a;
                        }

                        public final void invoke(O0.i modifier, InterfaceC6988n interfaceC6988n2, int i2113) {
                            int i2114;
                            kotlin.jvm.internal.l.g(modifier, "modifier");
                            if ((i2113 & 6) == 0) {
                                i2114 = i2113 | (interfaceC6988n2.O(modifier) ? 4 : 2);
                            } else {
                                i2114 = i2113;
                            }
                            if ((i2114 & 19) == 18 && interfaceC6988n2.j()) {
                                interfaceC6988n2.I();
                                return;
                            }
                            O0.e.a aVar = O0.c.a.f14351n;
                            ButtonStyle buttonStyle14 = buttonStyle3;
                            String str4 = text;
                            String str5 = str2;
                            C2103z c2103zA = C2099x.a(C2057e.f18733c, aVar, interfaceC6988n2, 48);
                            int iHashCode = Long.hashCode(interfaceC6988n2.m());
                            J0 j0Q = interfaceC6988n2.q();
                            O0.i iVarC = O0.h.c(modifier, interfaceC6988n2);
                            InterfaceC5563g.f66765I.getClass();
                            o1.E.a aVar2 = InterfaceC5563g.a.f66767b;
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
                            S5.b(str4, null, buttonStyle14.getTextColor(interfaceC6988n2, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AMSUIKitTheme.INSTANCE.getTypography(interfaceC6988n2, 6).getHeadline(), interfaceC6988n2, 0, 0, 131066);
                            interfaceC6988n2.P(50950760);
                            if (str5 != null) {
                                S5.b(str5, null, buttonStyle14.getTextColor(interfaceC6988n2, 0), O1.q.k(6), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC6988n2, 24576, 0, 262122);
                            }
                            interfaceC6988n2.J();
                            interfaceC6988n2.u();
                        }
                    }, c6994qI);
                    if (str2 == null) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    c6994qI.P(-1633490746);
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
                    objA = c6994qI.A();
                    if (z15) {
                        objA = new Sb.K(buttonLoadingState2, 3, onClick);
                        c6994qI.t(objA);
                    } else {
                        objA = new Sb.K(buttonLoadingState2, 3, onClick);
                        c6994qI.t(objA);
                    }
                    c6994qI.Y(false);
                    int i2113 = (i12 & 112) | 196608;
                    int i2114 = i12 >> 3;
                    boolean z1117 = z11;
                    boolean z1118 = z12;
                    ButtonStyle buttonStyle14 = buttonStyle3;
                    O0.i iVar15 = iVar3;
                    LargeButton(z1118, iVar15, z1117, buttonStyle14, (p308oi.a) objA, H0.i.c(-1746860526, true, new AnonymousClass2(buttonLoadingState2, hVarC11, buttonStyle3), c6994qI), c6994qI, i2113 | (i2114 & 896) | (i2114 & 7168), 0);
                    str3 = str2;
                    iVar4 = iVar15;
                    z16 = z1117;
                    buttonLoadingState3 = buttonLoadingState2;
                    buttonStyle2 = buttonStyle14;
                }
                s0A0 = c6994qI.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p308oi.p() { // from class: com.apple.mediaservices.amsuikit.ui.components.v
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            int iIntValue = ((Integer) obj2).intValue();
                            String str4 = text;
                            p308oi.a aVar = onClick;
                            int i2115 = i10;
                            int i2116 = i11;
                            return LargeButtonKt.LargeButton$lambda$2(str4, iVar4, str3, z16, buttonStyle2, buttonLoadingState3, aVar, i2115, i2116, (InterfaceC6988n) obj, iIntValue);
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
                    zC = c6994qI.O(buttonStyle3);
                } else {
                    zC = c6994qI.C(buttonStyle3);
                }
                if (zC) {
                    i18 = com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                } else {
                    i18 = com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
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
                    if (c6994qI.e(iOrdinal)) {
                        i20 = 131072;
                    } else {
                        i20 = com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    }
                    i12 |= i20;
                }
                if ((i11 & 64) != 0) {
                    i12 |= 1572864;
                } else if ((i10 & 1572864) == 0) {
                    if (c6994qI.C(onClick)) {
                        i21 = 1048576;
                    } else {
                        i21 = 524288;
                    }
                    i12 |= i21;
                }
                if ((599187 & i12) == 599186) {
                    if (i22 != 0) {
                        iVar3 = O0.i.a.f14365a;
                    } else {
                        iVar3 = iVar2;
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
                    H0.h hVarC12 = H0.i.c(2045744365, true, new p308oi.q<O0.i, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt$LargeButton$buttonContent$1
                        @Override // p308oi.q
                        public /* bridge */ /* synthetic */ Unit invoke(O0.i iVar16, InterfaceC6988n interfaceC6988n2, Integer num) {
                            invoke(iVar16, interfaceC6988n2, num.intValue());
                            return Unit.f62964a;
                        }

                        public final void invoke(O0.i modifier, InterfaceC6988n interfaceC6988n2, int i2115) {
                            int i2116;
                            kotlin.jvm.internal.l.g(modifier, "modifier");
                            if ((i2115 & 6) == 0) {
                                i2116 = i2115 | (interfaceC6988n2.O(modifier) ? 4 : 2);
                            } else {
                                i2116 = i2115;
                            }
                            if ((i2116 & 19) == 18 && interfaceC6988n2.j()) {
                                interfaceC6988n2.I();
                                return;
                            }
                            O0.e.a aVar = O0.c.a.f14351n;
                            ButtonStyle buttonStyle15 = buttonStyle3;
                            String str4 = text;
                            String str5 = str2;
                            C2103z c2103zA = C2099x.a(C2057e.f18733c, aVar, interfaceC6988n2, 48);
                            int iHashCode = Long.hashCode(interfaceC6988n2.m());
                            J0 j0Q = interfaceC6988n2.q();
                            O0.i iVarC = O0.h.c(modifier, interfaceC6988n2);
                            InterfaceC5563g.f66765I.getClass();
                            o1.E.a aVar2 = InterfaceC5563g.a.f66767b;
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
                            S5.b(str4, null, buttonStyle15.getTextColor(interfaceC6988n2, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AMSUIKitTheme.INSTANCE.getTypography(interfaceC6988n2, 6).getHeadline(), interfaceC6988n2, 0, 0, 131066);
                            interfaceC6988n2.P(50950760);
                            if (str5 != null) {
                                S5.b(str5, null, buttonStyle15.getTextColor(interfaceC6988n2, 0), O1.q.k(6), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC6988n2, 24576, 0, 262122);
                            }
                            interfaceC6988n2.J();
                            interfaceC6988n2.u();
                        }
                    }, c6994qI);
                    if (str2 == null) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    c6994qI.P(-1633490746);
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
                    objA = c6994qI.A();
                    if (z15) {
                        objA = new Sb.K(buttonLoadingState2, 3, onClick);
                        c6994qI.t(objA);
                    } else {
                        objA = new Sb.K(buttonLoadingState2, 3, onClick);
                        c6994qI.t(objA);
                    }
                    c6994qI.Y(false);
                    int i2115 = (i12 & 112) | 196608;
                    int i2116 = i12 >> 3;
                    boolean z1119 = z11;
                    boolean z11110 = z12;
                    ButtonStyle buttonStyle15 = buttonStyle3;
                    O0.i iVar16 = iVar3;
                    LargeButton(z11110, iVar16, z1119, buttonStyle15, (p308oi.a) objA, H0.i.c(-1746860526, true, new AnonymousClass2(buttonLoadingState2, hVarC12, buttonStyle3), c6994qI), c6994qI, i2115 | (i2116 & 896) | (i2116 & 7168), 0);
                    str3 = str2;
                    iVar4 = iVar16;
                    z16 = z1119;
                    buttonLoadingState3 = buttonLoadingState2;
                    buttonStyle2 = buttonStyle15;
                } else {
                    if (i22 != 0) {
                        iVar3 = O0.i.a.f14365a;
                    } else {
                        iVar3 = iVar2;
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
                    H0.h hVarC13 = H0.i.c(2045744365, true, new p308oi.q<O0.i, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt$LargeButton$buttonContent$1
                        @Override // p308oi.q
                        public /* bridge */ /* synthetic */ Unit invoke(O0.i iVar17, InterfaceC6988n interfaceC6988n2, Integer num) {
                            invoke(iVar17, interfaceC6988n2, num.intValue());
                            return Unit.f62964a;
                        }

                        public final void invoke(O0.i modifier, InterfaceC6988n interfaceC6988n2, int i2117) {
                            int i2118;
                            kotlin.jvm.internal.l.g(modifier, "modifier");
                            if ((i2117 & 6) == 0) {
                                i2118 = i2117 | (interfaceC6988n2.O(modifier) ? 4 : 2);
                            } else {
                                i2118 = i2117;
                            }
                            if ((i2118 & 19) == 18 && interfaceC6988n2.j()) {
                                interfaceC6988n2.I();
                                return;
                            }
                            O0.e.a aVar = O0.c.a.f14351n;
                            ButtonStyle buttonStyle16 = buttonStyle3;
                            String str4 = text;
                            String str5 = str2;
                            C2103z c2103zA = C2099x.a(C2057e.f18733c, aVar, interfaceC6988n2, 48);
                            int iHashCode = Long.hashCode(interfaceC6988n2.m());
                            J0 j0Q = interfaceC6988n2.q();
                            O0.i iVarC = O0.h.c(modifier, interfaceC6988n2);
                            InterfaceC5563g.f66765I.getClass();
                            o1.E.a aVar2 = InterfaceC5563g.a.f66767b;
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
                            S5.b(str4, null, buttonStyle16.getTextColor(interfaceC6988n2, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AMSUIKitTheme.INSTANCE.getTypography(interfaceC6988n2, 6).getHeadline(), interfaceC6988n2, 0, 0, 131066);
                            interfaceC6988n2.P(50950760);
                            if (str5 != null) {
                                S5.b(str5, null, buttonStyle16.getTextColor(interfaceC6988n2, 0), O1.q.k(6), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC6988n2, 24576, 0, 262122);
                            }
                            interfaceC6988n2.J();
                            interfaceC6988n2.u();
                        }
                    }, c6994qI);
                    if (str2 == null) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    c6994qI.P(-1633490746);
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
                    objA = c6994qI.A();
                    if (z15) {
                        objA = new Sb.K(buttonLoadingState2, 3, onClick);
                        c6994qI.t(objA);
                    } else {
                        objA = new Sb.K(buttonLoadingState2, 3, onClick);
                        c6994qI.t(objA);
                    }
                    c6994qI.Y(false);
                    int i2117 = (i12 & 112) | 196608;
                    int i2118 = i12 >> 3;
                    boolean z11111 = z11;
                    boolean z11112 = z12;
                    ButtonStyle buttonStyle16 = buttonStyle3;
                    O0.i iVar17 = iVar3;
                    LargeButton(z11112, iVar17, z11111, buttonStyle16, (p308oi.a) objA, H0.i.c(-1746860526, true, new AnonymousClass2(buttonLoadingState2, hVarC13, buttonStyle3), c6994qI), c6994qI, i2117 | (i2118 & 896) | (i2118 & 7168), 0);
                    str3 = str2;
                    iVar4 = iVar17;
                    z16 = z11111;
                    buttonLoadingState3 = buttonLoadingState2;
                    buttonStyle2 = buttonStyle16;
                }
                s0A0 = c6994qI.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p308oi.p() { // from class: com.apple.mediaservices.amsuikit.ui.components.v
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            int iIntValue = ((Integer) obj2).intValue();
                            String str4 = text;
                            p308oi.a aVar = onClick;
                            int i2119 = i10;
                            int i21110 = i11;
                            return LargeButtonKt.LargeButton$lambda$2(str4, iVar4, str3, z16, buttonStyle2, buttonLoadingState3, aVar, i2119, i21110, (InterfaceC6988n) obj, iIntValue);
                        }
                    };
                }
            }
            i12 |= 196608;
            if ((i11 & 64) != 0) {
                i12 |= 1572864;
            } else if ((i10 & 1572864) == 0) {
                if (c6994qI.C(onClick)) {
                    i21 = 1048576;
                } else {
                    i21 = 524288;
                }
                i12 |= i21;
            }
            if ((599187 & i12) == 599186) {
                if (i22 != 0) {
                    iVar3 = O0.i.a.f14365a;
                } else {
                    iVar3 = iVar2;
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
                H0.h hVarC14 = H0.i.c(2045744365, true, new p308oi.q<O0.i, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt$LargeButton$buttonContent$1
                    @Override // p308oi.q
                    public /* bridge */ /* synthetic */ Unit invoke(O0.i iVar18, InterfaceC6988n interfaceC6988n2, Integer num) {
                        invoke(iVar18, interfaceC6988n2, num.intValue());
                        return Unit.f62964a;
                    }

                    public final void invoke(O0.i modifier, InterfaceC6988n interfaceC6988n2, int i2119) {
                        int i21110;
                        kotlin.jvm.internal.l.g(modifier, "modifier");
                        if ((i2119 & 6) == 0) {
                            i21110 = i2119 | (interfaceC6988n2.O(modifier) ? 4 : 2);
                        } else {
                            i21110 = i2119;
                        }
                        if ((i21110 & 19) == 18 && interfaceC6988n2.j()) {
                            interfaceC6988n2.I();
                            return;
                        }
                        O0.e.a aVar = O0.c.a.f14351n;
                        ButtonStyle buttonStyle17 = buttonStyle3;
                        String str4 = text;
                        String str5 = str2;
                        C2103z c2103zA = C2099x.a(C2057e.f18733c, aVar, interfaceC6988n2, 48);
                        int iHashCode = Long.hashCode(interfaceC6988n2.m());
                        J0 j0Q = interfaceC6988n2.q();
                        O0.i iVarC = O0.h.c(modifier, interfaceC6988n2);
                        InterfaceC5563g.f66765I.getClass();
                        o1.E.a aVar2 = InterfaceC5563g.a.f66767b;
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
                        S5.b(str4, null, buttonStyle17.getTextColor(interfaceC6988n2, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AMSUIKitTheme.INSTANCE.getTypography(interfaceC6988n2, 6).getHeadline(), interfaceC6988n2, 0, 0, 131066);
                        interfaceC6988n2.P(50950760);
                        if (str5 != null) {
                            S5.b(str5, null, buttonStyle17.getTextColor(interfaceC6988n2, 0), O1.q.k(6), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC6988n2, 24576, 0, 262122);
                        }
                        interfaceC6988n2.J();
                        interfaceC6988n2.u();
                    }
                }, c6994qI);
                if (str2 == null) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                c6994qI.P(-1633490746);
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
                objA = c6994qI.A();
                if (z15) {
                    objA = new Sb.K(buttonLoadingState2, 3, onClick);
                    c6994qI.t(objA);
                } else {
                    objA = new Sb.K(buttonLoadingState2, 3, onClick);
                    c6994qI.t(objA);
                }
                c6994qI.Y(false);
                int i2119 = (i12 & 112) | 196608;
                int i21110 = i12 >> 3;
                boolean z11113 = z11;
                boolean z11114 = z12;
                ButtonStyle buttonStyle17 = buttonStyle3;
                O0.i iVar18 = iVar3;
                LargeButton(z11114, iVar18, z11113, buttonStyle17, (p308oi.a) objA, H0.i.c(-1746860526, true, new AnonymousClass2(buttonLoadingState2, hVarC14, buttonStyle3), c6994qI), c6994qI, i2119 | (i21110 & 896) | (i21110 & 7168), 0);
                str3 = str2;
                iVar4 = iVar18;
                z16 = z11113;
                buttonLoadingState3 = buttonLoadingState2;
                buttonStyle2 = buttonStyle17;
            } else {
                if (i22 != 0) {
                    iVar3 = O0.i.a.f14365a;
                } else {
                    iVar3 = iVar2;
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
                H0.h hVarC15 = H0.i.c(2045744365, true, new p308oi.q<O0.i, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt$LargeButton$buttonContent$1
                    @Override // p308oi.q
                    public /* bridge */ /* synthetic */ Unit invoke(O0.i iVar19, InterfaceC6988n interfaceC6988n2, Integer num) {
                        invoke(iVar19, interfaceC6988n2, num.intValue());
                        return Unit.f62964a;
                    }

                    public final void invoke(O0.i modifier, InterfaceC6988n interfaceC6988n2, int i21111) {
                        int i21112;
                        kotlin.jvm.internal.l.g(modifier, "modifier");
                        if ((i21111 & 6) == 0) {
                            i21112 = i21111 | (interfaceC6988n2.O(modifier) ? 4 : 2);
                        } else {
                            i21112 = i21111;
                        }
                        if ((i21112 & 19) == 18 && interfaceC6988n2.j()) {
                            interfaceC6988n2.I();
                            return;
                        }
                        O0.e.a aVar = O0.c.a.f14351n;
                        ButtonStyle buttonStyle18 = buttonStyle3;
                        String str4 = text;
                        String str5 = str2;
                        C2103z c2103zA = C2099x.a(C2057e.f18733c, aVar, interfaceC6988n2, 48);
                        int iHashCode = Long.hashCode(interfaceC6988n2.m());
                        J0 j0Q = interfaceC6988n2.q();
                        O0.i iVarC = O0.h.c(modifier, interfaceC6988n2);
                        InterfaceC5563g.f66765I.getClass();
                        o1.E.a aVar2 = InterfaceC5563g.a.f66767b;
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
                        S5.b(str4, null, buttonStyle18.getTextColor(interfaceC6988n2, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AMSUIKitTheme.INSTANCE.getTypography(interfaceC6988n2, 6).getHeadline(), interfaceC6988n2, 0, 0, 131066);
                        interfaceC6988n2.P(50950760);
                        if (str5 != null) {
                            S5.b(str5, null, buttonStyle18.getTextColor(interfaceC6988n2, 0), O1.q.k(6), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC6988n2, 24576, 0, 262122);
                        }
                        interfaceC6988n2.J();
                        interfaceC6988n2.u();
                    }
                }, c6994qI);
                if (str2 == null) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                c6994qI.P(-1633490746);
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
                objA = c6994qI.A();
                if (z15) {
                    objA = new Sb.K(buttonLoadingState2, 3, onClick);
                    c6994qI.t(objA);
                } else {
                    objA = new Sb.K(buttonLoadingState2, 3, onClick);
                    c6994qI.t(objA);
                }
                c6994qI.Y(false);
                int i21111 = (i12 & 112) | 196608;
                int i21112 = i12 >> 3;
                boolean z11115 = z11;
                boolean z11116 = z12;
                ButtonStyle buttonStyle18 = buttonStyle3;
                O0.i iVar19 = iVar3;
                LargeButton(z11116, iVar19, z11115, buttonStyle18, (p308oi.a) objA, H0.i.c(-1746860526, true, new AnonymousClass2(buttonLoadingState2, hVarC15, buttonStyle3), c6994qI), c6994qI, i21111 | (i21112 & 896) | (i21112 & 7168), 0);
                str3 = str2;
                iVar4 = iVar19;
                z16 = z11115;
                buttonLoadingState3 = buttonLoadingState2;
                buttonStyle2 = buttonStyle18;
            }
            s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p308oi.p() { // from class: com.apple.mediaservices.amsuikit.ui.components.v
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        int iIntValue = ((Integer) obj2).intValue();
                        String str4 = text;
                        p308oi.a aVar = onClick;
                        int i21113 = i10;
                        int i21114 = i11;
                        return LargeButtonKt.LargeButton$lambda$2(str4, iVar4, str3, z16, buttonStyle2, buttonLoadingState3, aVar, i21113, i21114, (InterfaceC6988n) obj, iIntValue);
                    }
                };
            }
        }
        i12 |= 48;
        iVar2 = iVar;
        i13 = i11 & 4;
        if (i13 != 0) {
            if ((i10 & BR.showDescription) == 0) {
                str2 = str;
                if (c6994qI.O(str2)) {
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
                    if (c6994qI.c(z11)) {
                        i16 = com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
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
                        zC = c6994qI.O(buttonStyle3);
                    } else {
                        zC = c6994qI.C(buttonStyle3);
                    }
                    if (zC) {
                        i18 = com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                    } else {
                        i18 = com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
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
                        if (c6994qI.e(iOrdinal)) {
                            i20 = 131072;
                        } else {
                            i20 = com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
                        }
                        i12 |= i20;
                    }
                    if ((i11 & 64) != 0) {
                        i12 |= 1572864;
                    } else if ((i10 & 1572864) == 0) {
                        if (c6994qI.C(onClick)) {
                            i21 = 1048576;
                        } else {
                            i21 = 524288;
                        }
                        i12 |= i21;
                    }
                    if ((599187 & i12) == 599186) {
                        if (i22 != 0) {
                            iVar3 = O0.i.a.f14365a;
                        } else {
                            iVar3 = iVar2;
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
                        H0.h hVarC16 = H0.i.c(2045744365, true, new p308oi.q<O0.i, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt$LargeButton$buttonContent$1
                            @Override // p308oi.q
                            public /* bridge */ /* synthetic */ Unit invoke(O0.i iVar110, InterfaceC6988n interfaceC6988n2, Integer num) {
                                invoke(iVar110, interfaceC6988n2, num.intValue());
                                return Unit.f62964a;
                            }

                            public final void invoke(O0.i modifier, InterfaceC6988n interfaceC6988n2, int i21113) {
                                int i21114;
                                kotlin.jvm.internal.l.g(modifier, "modifier");
                                if ((i21113 & 6) == 0) {
                                    i21114 = i21113 | (interfaceC6988n2.O(modifier) ? 4 : 2);
                                } else {
                                    i21114 = i21113;
                                }
                                if ((i21114 & 19) == 18 && interfaceC6988n2.j()) {
                                    interfaceC6988n2.I();
                                    return;
                                }
                                O0.e.a aVar = O0.c.a.f14351n;
                                ButtonStyle buttonStyle19 = buttonStyle3;
                                String str4 = text;
                                String str5 = str2;
                                C2103z c2103zA = C2099x.a(C2057e.f18733c, aVar, interfaceC6988n2, 48);
                                int iHashCode = Long.hashCode(interfaceC6988n2.m());
                                J0 j0Q = interfaceC6988n2.q();
                                O0.i iVarC = O0.h.c(modifier, interfaceC6988n2);
                                InterfaceC5563g.f66765I.getClass();
                                o1.E.a aVar2 = InterfaceC5563g.a.f66767b;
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
                                S5.b(str4, null, buttonStyle19.getTextColor(interfaceC6988n2, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AMSUIKitTheme.INSTANCE.getTypography(interfaceC6988n2, 6).getHeadline(), interfaceC6988n2, 0, 0, 131066);
                                interfaceC6988n2.P(50950760);
                                if (str5 != null) {
                                    S5.b(str5, null, buttonStyle19.getTextColor(interfaceC6988n2, 0), O1.q.k(6), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC6988n2, 24576, 0, 262122);
                                }
                                interfaceC6988n2.J();
                                interfaceC6988n2.u();
                            }
                        }, c6994qI);
                        if (str2 == null) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        c6994qI.P(-1633490746);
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
                        objA = c6994qI.A();
                        if (z15) {
                            objA = new Sb.K(buttonLoadingState2, 3, onClick);
                            c6994qI.t(objA);
                        } else {
                            objA = new Sb.K(buttonLoadingState2, 3, onClick);
                            c6994qI.t(objA);
                        }
                        c6994qI.Y(false);
                        int i21113 = (i12 & 112) | 196608;
                        int i21114 = i12 >> 3;
                        boolean z11117 = z11;
                        boolean z11118 = z12;
                        ButtonStyle buttonStyle19 = buttonStyle3;
                        O0.i iVar110 = iVar3;
                        LargeButton(z11118, iVar110, z11117, buttonStyle19, (p308oi.a) objA, H0.i.c(-1746860526, true, new AnonymousClass2(buttonLoadingState2, hVarC16, buttonStyle3), c6994qI), c6994qI, i21113 | (i21114 & 896) | (i21114 & 7168), 0);
                        str3 = str2;
                        iVar4 = iVar110;
                        z16 = z11117;
                        buttonLoadingState3 = buttonLoadingState2;
                        buttonStyle2 = buttonStyle19;
                    } else {
                        if (i22 != 0) {
                            iVar3 = O0.i.a.f14365a;
                        } else {
                            iVar3 = iVar2;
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
                        H0.h hVarC17 = H0.i.c(2045744365, true, new p308oi.q<O0.i, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt$LargeButton$buttonContent$1
                            @Override // p308oi.q
                            public /* bridge */ /* synthetic */ Unit invoke(O0.i iVar111, InterfaceC6988n interfaceC6988n2, Integer num) {
                                invoke(iVar111, interfaceC6988n2, num.intValue());
                                return Unit.f62964a;
                            }

                            public final void invoke(O0.i modifier, InterfaceC6988n interfaceC6988n2, int i21115) {
                                int i21116;
                                kotlin.jvm.internal.l.g(modifier, "modifier");
                                if ((i21115 & 6) == 0) {
                                    i21116 = i21115 | (interfaceC6988n2.O(modifier) ? 4 : 2);
                                } else {
                                    i21116 = i21115;
                                }
                                if ((i21116 & 19) == 18 && interfaceC6988n2.j()) {
                                    interfaceC6988n2.I();
                                    return;
                                }
                                O0.e.a aVar = O0.c.a.f14351n;
                                ButtonStyle buttonStyle110 = buttonStyle3;
                                String str4 = text;
                                String str5 = str2;
                                C2103z c2103zA = C2099x.a(C2057e.f18733c, aVar, interfaceC6988n2, 48);
                                int iHashCode = Long.hashCode(interfaceC6988n2.m());
                                J0 j0Q = interfaceC6988n2.q();
                                O0.i iVarC = O0.h.c(modifier, interfaceC6988n2);
                                InterfaceC5563g.f66765I.getClass();
                                o1.E.a aVar2 = InterfaceC5563g.a.f66767b;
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
                                S5.b(str4, null, buttonStyle110.getTextColor(interfaceC6988n2, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AMSUIKitTheme.INSTANCE.getTypography(interfaceC6988n2, 6).getHeadline(), interfaceC6988n2, 0, 0, 131066);
                                interfaceC6988n2.P(50950760);
                                if (str5 != null) {
                                    S5.b(str5, null, buttonStyle110.getTextColor(interfaceC6988n2, 0), O1.q.k(6), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC6988n2, 24576, 0, 262122);
                                }
                                interfaceC6988n2.J();
                                interfaceC6988n2.u();
                            }
                        }, c6994qI);
                        if (str2 == null) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        c6994qI.P(-1633490746);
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
                        objA = c6994qI.A();
                        if (z15) {
                            objA = new Sb.K(buttonLoadingState2, 3, onClick);
                            c6994qI.t(objA);
                        } else {
                            objA = new Sb.K(buttonLoadingState2, 3, onClick);
                            c6994qI.t(objA);
                        }
                        c6994qI.Y(false);
                        int i21115 = (i12 & 112) | 196608;
                        int i21116 = i12 >> 3;
                        boolean z11119 = z11;
                        boolean z111110 = z12;
                        ButtonStyle buttonStyle110 = buttonStyle3;
                        O0.i iVar111 = iVar3;
                        LargeButton(z111110, iVar111, z11119, buttonStyle110, (p308oi.a) objA, H0.i.c(-1746860526, true, new AnonymousClass2(buttonLoadingState2, hVarC17, buttonStyle3), c6994qI), c6994qI, i21115 | (i21116 & 896) | (i21116 & 7168), 0);
                        str3 = str2;
                        iVar4 = iVar111;
                        z16 = z11119;
                        buttonLoadingState3 = buttonLoadingState2;
                        buttonStyle2 = buttonStyle110;
                    }
                    s0A0 = c6994qI.a0();
                    if (s0A0 != null) {
                        s0A0.f85921d = new p308oi.p() { // from class: com.apple.mediaservices.amsuikit.ui.components.v
                            @Override // p308oi.p
                            public final Object invoke(Object obj, Object obj2) {
                                int iIntValue = ((Integer) obj2).intValue();
                                String str4 = text;
                                p308oi.a aVar = onClick;
                                int i21117 = i10;
                                int i21118 = i11;
                                return LargeButtonKt.LargeButton$lambda$2(str4, iVar4, str3, z16, buttonStyle2, buttonLoadingState3, aVar, i21117, i21118, (InterfaceC6988n) obj, iIntValue);
                            }
                        };
                    }
                }
                i12 |= 196608;
                if ((i11 & 64) != 0) {
                    i12 |= 1572864;
                } else if ((i10 & 1572864) == 0) {
                    if (c6994qI.C(onClick)) {
                        i21 = 1048576;
                    } else {
                        i21 = 524288;
                    }
                    i12 |= i21;
                }
                if ((599187 & i12) == 599186) {
                    if (i22 != 0) {
                        iVar3 = O0.i.a.f14365a;
                    } else {
                        iVar3 = iVar2;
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
                    H0.h hVarC18 = H0.i.c(2045744365, true, new p308oi.q<O0.i, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt$LargeButton$buttonContent$1
                        @Override // p308oi.q
                        public /* bridge */ /* synthetic */ Unit invoke(O0.i iVar112, InterfaceC6988n interfaceC6988n2, Integer num) {
                            invoke(iVar112, interfaceC6988n2, num.intValue());
                            return Unit.f62964a;
                        }

                        public final void invoke(O0.i modifier, InterfaceC6988n interfaceC6988n2, int i21117) {
                            int i21118;
                            kotlin.jvm.internal.l.g(modifier, "modifier");
                            if ((i21117 & 6) == 0) {
                                i21118 = i21117 | (interfaceC6988n2.O(modifier) ? 4 : 2);
                            } else {
                                i21118 = i21117;
                            }
                            if ((i21118 & 19) == 18 && interfaceC6988n2.j()) {
                                interfaceC6988n2.I();
                                return;
                            }
                            O0.e.a aVar = O0.c.a.f14351n;
                            ButtonStyle buttonStyle111 = buttonStyle3;
                            String str4 = text;
                            String str5 = str2;
                            C2103z c2103zA = C2099x.a(C2057e.f18733c, aVar, interfaceC6988n2, 48);
                            int iHashCode = Long.hashCode(interfaceC6988n2.m());
                            J0 j0Q = interfaceC6988n2.q();
                            O0.i iVarC = O0.h.c(modifier, interfaceC6988n2);
                            InterfaceC5563g.f66765I.getClass();
                            o1.E.a aVar2 = InterfaceC5563g.a.f66767b;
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
                            S5.b(str4, null, buttonStyle111.getTextColor(interfaceC6988n2, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AMSUIKitTheme.INSTANCE.getTypography(interfaceC6988n2, 6).getHeadline(), interfaceC6988n2, 0, 0, 131066);
                            interfaceC6988n2.P(50950760);
                            if (str5 != null) {
                                S5.b(str5, null, buttonStyle111.getTextColor(interfaceC6988n2, 0), O1.q.k(6), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC6988n2, 24576, 0, 262122);
                            }
                            interfaceC6988n2.J();
                            interfaceC6988n2.u();
                        }
                    }, c6994qI);
                    if (str2 == null) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    c6994qI.P(-1633490746);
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
                    objA = c6994qI.A();
                    if (z15) {
                        objA = new Sb.K(buttonLoadingState2, 3, onClick);
                        c6994qI.t(objA);
                    } else {
                        objA = new Sb.K(buttonLoadingState2, 3, onClick);
                        c6994qI.t(objA);
                    }
                    c6994qI.Y(false);
                    int i21117 = (i12 & 112) | 196608;
                    int i21118 = i12 >> 3;
                    boolean z111111 = z11;
                    boolean z111112 = z12;
                    ButtonStyle buttonStyle111 = buttonStyle3;
                    O0.i iVar112 = iVar3;
                    LargeButton(z111112, iVar112, z111111, buttonStyle111, (p308oi.a) objA, H0.i.c(-1746860526, true, new AnonymousClass2(buttonLoadingState2, hVarC18, buttonStyle3), c6994qI), c6994qI, i21117 | (i21118 & 896) | (i21118 & 7168), 0);
                    str3 = str2;
                    iVar4 = iVar112;
                    z16 = z111111;
                    buttonLoadingState3 = buttonLoadingState2;
                    buttonStyle2 = buttonStyle111;
                } else {
                    if (i22 != 0) {
                        iVar3 = O0.i.a.f14365a;
                    } else {
                        iVar3 = iVar2;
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
                    H0.h hVarC19 = H0.i.c(2045744365, true, new p308oi.q<O0.i, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt$LargeButton$buttonContent$1
                        @Override // p308oi.q
                        public /* bridge */ /* synthetic */ Unit invoke(O0.i iVar113, InterfaceC6988n interfaceC6988n2, Integer num) {
                            invoke(iVar113, interfaceC6988n2, num.intValue());
                            return Unit.f62964a;
                        }

                        public final void invoke(O0.i modifier, InterfaceC6988n interfaceC6988n2, int i21119) {
                            int i211110;
                            kotlin.jvm.internal.l.g(modifier, "modifier");
                            if ((i21119 & 6) == 0) {
                                i211110 = i21119 | (interfaceC6988n2.O(modifier) ? 4 : 2);
                            } else {
                                i211110 = i21119;
                            }
                            if ((i211110 & 19) == 18 && interfaceC6988n2.j()) {
                                interfaceC6988n2.I();
                                return;
                            }
                            O0.e.a aVar = O0.c.a.f14351n;
                            ButtonStyle buttonStyle112 = buttonStyle3;
                            String str4 = text;
                            String str5 = str2;
                            C2103z c2103zA = C2099x.a(C2057e.f18733c, aVar, interfaceC6988n2, 48);
                            int iHashCode = Long.hashCode(interfaceC6988n2.m());
                            J0 j0Q = interfaceC6988n2.q();
                            O0.i iVarC = O0.h.c(modifier, interfaceC6988n2);
                            InterfaceC5563g.f66765I.getClass();
                            o1.E.a aVar2 = InterfaceC5563g.a.f66767b;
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
                            S5.b(str4, null, buttonStyle112.getTextColor(interfaceC6988n2, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AMSUIKitTheme.INSTANCE.getTypography(interfaceC6988n2, 6).getHeadline(), interfaceC6988n2, 0, 0, 131066);
                            interfaceC6988n2.P(50950760);
                            if (str5 != null) {
                                S5.b(str5, null, buttonStyle112.getTextColor(interfaceC6988n2, 0), O1.q.k(6), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC6988n2, 24576, 0, 262122);
                            }
                            interfaceC6988n2.J();
                            interfaceC6988n2.u();
                        }
                    }, c6994qI);
                    if (str2 == null) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    c6994qI.P(-1633490746);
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
                    objA = c6994qI.A();
                    if (z15) {
                        objA = new Sb.K(buttonLoadingState2, 3, onClick);
                        c6994qI.t(objA);
                    } else {
                        objA = new Sb.K(buttonLoadingState2, 3, onClick);
                        c6994qI.t(objA);
                    }
                    c6994qI.Y(false);
                    int i21119 = (i12 & 112) | 196608;
                    int i211110 = i12 >> 3;
                    boolean z111113 = z11;
                    boolean z111114 = z12;
                    ButtonStyle buttonStyle112 = buttonStyle3;
                    O0.i iVar113 = iVar3;
                    LargeButton(z111114, iVar113, z111113, buttonStyle112, (p308oi.a) objA, H0.i.c(-1746860526, true, new AnonymousClass2(buttonLoadingState2, hVarC19, buttonStyle3), c6994qI), c6994qI, i21119 | (i211110 & 896) | (i211110 & 7168), 0);
                    str3 = str2;
                    iVar4 = iVar113;
                    z16 = z111113;
                    buttonLoadingState3 = buttonLoadingState2;
                    buttonStyle2 = buttonStyle112;
                }
                s0A0 = c6994qI.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p308oi.p() { // from class: com.apple.mediaservices.amsuikit.ui.components.v
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            int iIntValue = ((Integer) obj2).intValue();
                            String str4 = text;
                            p308oi.a aVar = onClick;
                            int i211111 = i10;
                            int i211112 = i11;
                            return LargeButtonKt.LargeButton$lambda$2(str4, iVar4, str3, z16, buttonStyle2, buttonLoadingState3, aVar, i211111, i211112, (InterfaceC6988n) obj, iIntValue);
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
                    zC = c6994qI.O(buttonStyle3);
                } else {
                    zC = c6994qI.C(buttonStyle3);
                }
                if (zC) {
                    i18 = com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                } else {
                    i18 = com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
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
                    if (c6994qI.e(iOrdinal)) {
                        i20 = 131072;
                    } else {
                        i20 = com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    }
                    i12 |= i20;
                }
                if ((i11 & 64) != 0) {
                    i12 |= 1572864;
                } else if ((i10 & 1572864) == 0) {
                    if (c6994qI.C(onClick)) {
                        i21 = 1048576;
                    } else {
                        i21 = 524288;
                    }
                    i12 |= i21;
                }
                if ((599187 & i12) == 599186) {
                    if (i22 != 0) {
                        iVar3 = O0.i.a.f14365a;
                    } else {
                        iVar3 = iVar2;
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
                    H0.h hVarC110 = H0.i.c(2045744365, true, new p308oi.q<O0.i, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt$LargeButton$buttonContent$1
                        @Override // p308oi.q
                        public /* bridge */ /* synthetic */ Unit invoke(O0.i iVar114, InterfaceC6988n interfaceC6988n2, Integer num) {
                            invoke(iVar114, interfaceC6988n2, num.intValue());
                            return Unit.f62964a;
                        }

                        public final void invoke(O0.i modifier, InterfaceC6988n interfaceC6988n2, int i211111) {
                            int i211112;
                            kotlin.jvm.internal.l.g(modifier, "modifier");
                            if ((i211111 & 6) == 0) {
                                i211112 = i211111 | (interfaceC6988n2.O(modifier) ? 4 : 2);
                            } else {
                                i211112 = i211111;
                            }
                            if ((i211112 & 19) == 18 && interfaceC6988n2.j()) {
                                interfaceC6988n2.I();
                                return;
                            }
                            O0.e.a aVar = O0.c.a.f14351n;
                            ButtonStyle buttonStyle113 = buttonStyle3;
                            String str4 = text;
                            String str5 = str2;
                            C2103z c2103zA = C2099x.a(C2057e.f18733c, aVar, interfaceC6988n2, 48);
                            int iHashCode = Long.hashCode(interfaceC6988n2.m());
                            J0 j0Q = interfaceC6988n2.q();
                            O0.i iVarC = O0.h.c(modifier, interfaceC6988n2);
                            InterfaceC5563g.f66765I.getClass();
                            o1.E.a aVar2 = InterfaceC5563g.a.f66767b;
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
                            S5.b(str4, null, buttonStyle113.getTextColor(interfaceC6988n2, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AMSUIKitTheme.INSTANCE.getTypography(interfaceC6988n2, 6).getHeadline(), interfaceC6988n2, 0, 0, 131066);
                            interfaceC6988n2.P(50950760);
                            if (str5 != null) {
                                S5.b(str5, null, buttonStyle113.getTextColor(interfaceC6988n2, 0), O1.q.k(6), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC6988n2, 24576, 0, 262122);
                            }
                            interfaceC6988n2.J();
                            interfaceC6988n2.u();
                        }
                    }, c6994qI);
                    if (str2 == null) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    c6994qI.P(-1633490746);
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
                    objA = c6994qI.A();
                    if (z15) {
                        objA = new Sb.K(buttonLoadingState2, 3, onClick);
                        c6994qI.t(objA);
                    } else {
                        objA = new Sb.K(buttonLoadingState2, 3, onClick);
                        c6994qI.t(objA);
                    }
                    c6994qI.Y(false);
                    int i211111 = (i12 & 112) | 196608;
                    int i211112 = i12 >> 3;
                    boolean z111115 = z11;
                    boolean z111116 = z12;
                    ButtonStyle buttonStyle113 = buttonStyle3;
                    O0.i iVar114 = iVar3;
                    LargeButton(z111116, iVar114, z111115, buttonStyle113, (p308oi.a) objA, H0.i.c(-1746860526, true, new AnonymousClass2(buttonLoadingState2, hVarC110, buttonStyle3), c6994qI), c6994qI, i211111 | (i211112 & 896) | (i211112 & 7168), 0);
                    str3 = str2;
                    iVar4 = iVar114;
                    z16 = z111115;
                    buttonLoadingState3 = buttonLoadingState2;
                    buttonStyle2 = buttonStyle113;
                } else {
                    if (i22 != 0) {
                        iVar3 = O0.i.a.f14365a;
                    } else {
                        iVar3 = iVar2;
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
                    H0.h hVarC111 = H0.i.c(2045744365, true, new p308oi.q<O0.i, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt$LargeButton$buttonContent$1
                        @Override // p308oi.q
                        public /* bridge */ /* synthetic */ Unit invoke(O0.i iVar115, InterfaceC6988n interfaceC6988n2, Integer num) {
                            invoke(iVar115, interfaceC6988n2, num.intValue());
                            return Unit.f62964a;
                        }

                        public final void invoke(O0.i modifier, InterfaceC6988n interfaceC6988n2, int i211113) {
                            int i211114;
                            kotlin.jvm.internal.l.g(modifier, "modifier");
                            if ((i211113 & 6) == 0) {
                                i211114 = i211113 | (interfaceC6988n2.O(modifier) ? 4 : 2);
                            } else {
                                i211114 = i211113;
                            }
                            if ((i211114 & 19) == 18 && interfaceC6988n2.j()) {
                                interfaceC6988n2.I();
                                return;
                            }
                            O0.e.a aVar = O0.c.a.f14351n;
                            ButtonStyle buttonStyle114 = buttonStyle3;
                            String str4 = text;
                            String str5 = str2;
                            C2103z c2103zA = C2099x.a(C2057e.f18733c, aVar, interfaceC6988n2, 48);
                            int iHashCode = Long.hashCode(interfaceC6988n2.m());
                            J0 j0Q = interfaceC6988n2.q();
                            O0.i iVarC = O0.h.c(modifier, interfaceC6988n2);
                            InterfaceC5563g.f66765I.getClass();
                            o1.E.a aVar2 = InterfaceC5563g.a.f66767b;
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
                            S5.b(str4, null, buttonStyle114.getTextColor(interfaceC6988n2, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AMSUIKitTheme.INSTANCE.getTypography(interfaceC6988n2, 6).getHeadline(), interfaceC6988n2, 0, 0, 131066);
                            interfaceC6988n2.P(50950760);
                            if (str5 != null) {
                                S5.b(str5, null, buttonStyle114.getTextColor(interfaceC6988n2, 0), O1.q.k(6), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC6988n2, 24576, 0, 262122);
                            }
                            interfaceC6988n2.J();
                            interfaceC6988n2.u();
                        }
                    }, c6994qI);
                    if (str2 == null) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    c6994qI.P(-1633490746);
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
                    objA = c6994qI.A();
                    if (z15) {
                        objA = new Sb.K(buttonLoadingState2, 3, onClick);
                        c6994qI.t(objA);
                    } else {
                        objA = new Sb.K(buttonLoadingState2, 3, onClick);
                        c6994qI.t(objA);
                    }
                    c6994qI.Y(false);
                    int i211113 = (i12 & 112) | 196608;
                    int i211114 = i12 >> 3;
                    boolean z111117 = z11;
                    boolean z111118 = z12;
                    ButtonStyle buttonStyle114 = buttonStyle3;
                    O0.i iVar115 = iVar3;
                    LargeButton(z111118, iVar115, z111117, buttonStyle114, (p308oi.a) objA, H0.i.c(-1746860526, true, new AnonymousClass2(buttonLoadingState2, hVarC111, buttonStyle3), c6994qI), c6994qI, i211113 | (i211114 & 896) | (i211114 & 7168), 0);
                    str3 = str2;
                    iVar4 = iVar115;
                    z16 = z111117;
                    buttonLoadingState3 = buttonLoadingState2;
                    buttonStyle2 = buttonStyle114;
                }
                s0A0 = c6994qI.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p308oi.p() { // from class: com.apple.mediaservices.amsuikit.ui.components.v
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            int iIntValue = ((Integer) obj2).intValue();
                            String str4 = text;
                            p308oi.a aVar = onClick;
                            int i211115 = i10;
                            int i211116 = i11;
                            return LargeButtonKt.LargeButton$lambda$2(str4, iVar4, str3, z16, buttonStyle2, buttonLoadingState3, aVar, i211115, i211116, (InterfaceC6988n) obj, iIntValue);
                        }
                    };
                }
            }
            i12 |= 196608;
            if ((i11 & 64) != 0) {
                i12 |= 1572864;
            } else if ((i10 & 1572864) == 0) {
                if (c6994qI.C(onClick)) {
                    i21 = 1048576;
                } else {
                    i21 = 524288;
                }
                i12 |= i21;
            }
            if ((599187 & i12) == 599186) {
                if (i22 != 0) {
                    iVar3 = O0.i.a.f14365a;
                } else {
                    iVar3 = iVar2;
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
                H0.h hVarC112 = H0.i.c(2045744365, true, new p308oi.q<O0.i, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt$LargeButton$buttonContent$1
                    @Override // p308oi.q
                    public /* bridge */ /* synthetic */ Unit invoke(O0.i iVar116, InterfaceC6988n interfaceC6988n2, Integer num) {
                        invoke(iVar116, interfaceC6988n2, num.intValue());
                        return Unit.f62964a;
                    }

                    public final void invoke(O0.i modifier, InterfaceC6988n interfaceC6988n2, int i211115) {
                        int i211116;
                        kotlin.jvm.internal.l.g(modifier, "modifier");
                        if ((i211115 & 6) == 0) {
                            i211116 = i211115 | (interfaceC6988n2.O(modifier) ? 4 : 2);
                        } else {
                            i211116 = i211115;
                        }
                        if ((i211116 & 19) == 18 && interfaceC6988n2.j()) {
                            interfaceC6988n2.I();
                            return;
                        }
                        O0.e.a aVar = O0.c.a.f14351n;
                        ButtonStyle buttonStyle115 = buttonStyle3;
                        String str4 = text;
                        String str5 = str2;
                        C2103z c2103zA = C2099x.a(C2057e.f18733c, aVar, interfaceC6988n2, 48);
                        int iHashCode = Long.hashCode(interfaceC6988n2.m());
                        J0 j0Q = interfaceC6988n2.q();
                        O0.i iVarC = O0.h.c(modifier, interfaceC6988n2);
                        InterfaceC5563g.f66765I.getClass();
                        o1.E.a aVar2 = InterfaceC5563g.a.f66767b;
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
                        S5.b(str4, null, buttonStyle115.getTextColor(interfaceC6988n2, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AMSUIKitTheme.INSTANCE.getTypography(interfaceC6988n2, 6).getHeadline(), interfaceC6988n2, 0, 0, 131066);
                        interfaceC6988n2.P(50950760);
                        if (str5 != null) {
                            S5.b(str5, null, buttonStyle115.getTextColor(interfaceC6988n2, 0), O1.q.k(6), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC6988n2, 24576, 0, 262122);
                        }
                        interfaceC6988n2.J();
                        interfaceC6988n2.u();
                    }
                }, c6994qI);
                if (str2 == null) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                c6994qI.P(-1633490746);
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
                objA = c6994qI.A();
                if (z15) {
                    objA = new Sb.K(buttonLoadingState2, 3, onClick);
                    c6994qI.t(objA);
                } else {
                    objA = new Sb.K(buttonLoadingState2, 3, onClick);
                    c6994qI.t(objA);
                }
                c6994qI.Y(false);
                int i211115 = (i12 & 112) | 196608;
                int i211116 = i12 >> 3;
                boolean z111119 = z11;
                boolean z1111110 = z12;
                ButtonStyle buttonStyle115 = buttonStyle3;
                O0.i iVar116 = iVar3;
                LargeButton(z1111110, iVar116, z111119, buttonStyle115, (p308oi.a) objA, H0.i.c(-1746860526, true, new AnonymousClass2(buttonLoadingState2, hVarC112, buttonStyle3), c6994qI), c6994qI, i211115 | (i211116 & 896) | (i211116 & 7168), 0);
                str3 = str2;
                iVar4 = iVar116;
                z16 = z111119;
                buttonLoadingState3 = buttonLoadingState2;
                buttonStyle2 = buttonStyle115;
            } else {
                if (i22 != 0) {
                    iVar3 = O0.i.a.f14365a;
                } else {
                    iVar3 = iVar2;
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
                H0.h hVarC113 = H0.i.c(2045744365, true, new p308oi.q<O0.i, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt$LargeButton$buttonContent$1
                    @Override // p308oi.q
                    public /* bridge */ /* synthetic */ Unit invoke(O0.i iVar117, InterfaceC6988n interfaceC6988n2, Integer num) {
                        invoke(iVar117, interfaceC6988n2, num.intValue());
                        return Unit.f62964a;
                    }

                    public final void invoke(O0.i modifier, InterfaceC6988n interfaceC6988n2, int i211117) {
                        int i211118;
                        kotlin.jvm.internal.l.g(modifier, "modifier");
                        if ((i211117 & 6) == 0) {
                            i211118 = i211117 | (interfaceC6988n2.O(modifier) ? 4 : 2);
                        } else {
                            i211118 = i211117;
                        }
                        if ((i211118 & 19) == 18 && interfaceC6988n2.j()) {
                            interfaceC6988n2.I();
                            return;
                        }
                        O0.e.a aVar = O0.c.a.f14351n;
                        ButtonStyle buttonStyle116 = buttonStyle3;
                        String str4 = text;
                        String str5 = str2;
                        C2103z c2103zA = C2099x.a(C2057e.f18733c, aVar, interfaceC6988n2, 48);
                        int iHashCode = Long.hashCode(interfaceC6988n2.m());
                        J0 j0Q = interfaceC6988n2.q();
                        O0.i iVarC = O0.h.c(modifier, interfaceC6988n2);
                        InterfaceC5563g.f66765I.getClass();
                        o1.E.a aVar2 = InterfaceC5563g.a.f66767b;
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
                        S5.b(str4, null, buttonStyle116.getTextColor(interfaceC6988n2, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AMSUIKitTheme.INSTANCE.getTypography(interfaceC6988n2, 6).getHeadline(), interfaceC6988n2, 0, 0, 131066);
                        interfaceC6988n2.P(50950760);
                        if (str5 != null) {
                            S5.b(str5, null, buttonStyle116.getTextColor(interfaceC6988n2, 0), O1.q.k(6), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC6988n2, 24576, 0, 262122);
                        }
                        interfaceC6988n2.J();
                        interfaceC6988n2.u();
                    }
                }, c6994qI);
                if (str2 == null) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                c6994qI.P(-1633490746);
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
                objA = c6994qI.A();
                if (z15) {
                    objA = new Sb.K(buttonLoadingState2, 3, onClick);
                    c6994qI.t(objA);
                } else {
                    objA = new Sb.K(buttonLoadingState2, 3, onClick);
                    c6994qI.t(objA);
                }
                c6994qI.Y(false);
                int i211117 = (i12 & 112) | 196608;
                int i211118 = i12 >> 3;
                boolean z1111111 = z11;
                boolean z1111112 = z12;
                ButtonStyle buttonStyle116 = buttonStyle3;
                O0.i iVar117 = iVar3;
                LargeButton(z1111112, iVar117, z1111111, buttonStyle116, (p308oi.a) objA, H0.i.c(-1746860526, true, new AnonymousClass2(buttonLoadingState2, hVarC113, buttonStyle3), c6994qI), c6994qI, i211117 | (i211118 & 896) | (i211118 & 7168), 0);
                str3 = str2;
                iVar4 = iVar117;
                z16 = z1111111;
                buttonLoadingState3 = buttonLoadingState2;
                buttonStyle2 = buttonStyle116;
            }
            s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p308oi.p() { // from class: com.apple.mediaservices.amsuikit.ui.components.v
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        int iIntValue = ((Integer) obj2).intValue();
                        String str4 = text;
                        p308oi.a aVar = onClick;
                        int i211119 = i10;
                        int i2111110 = i11;
                        return LargeButtonKt.LargeButton$lambda$2(str4, iVar4, str3, z16, buttonStyle2, buttonLoadingState3, aVar, i211119, i2111110, (InterfaceC6988n) obj, iIntValue);
                    }
                };
            }
        }
        i12 |= BR.showDescription;
        str2 = str;
        i15 = i11 & 8;
        if (i15 != 0) {
            if ((i10 & 3072) == 0) {
                z11 = z10;
                if (c6994qI.c(z11)) {
                    i16 = com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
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
                    zC = c6994qI.O(buttonStyle3);
                } else {
                    zC = c6994qI.C(buttonStyle3);
                }
                if (zC) {
                    i18 = com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                } else {
                    i18 = com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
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
                    if (c6994qI.e(iOrdinal)) {
                        i20 = 131072;
                    } else {
                        i20 = com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    }
                    i12 |= i20;
                }
                if ((i11 & 64) != 0) {
                    i12 |= 1572864;
                } else if ((i10 & 1572864) == 0) {
                    if (c6994qI.C(onClick)) {
                        i21 = 1048576;
                    } else {
                        i21 = 524288;
                    }
                    i12 |= i21;
                }
                if ((599187 & i12) == 599186) {
                    if (i22 != 0) {
                        iVar3 = O0.i.a.f14365a;
                    } else {
                        iVar3 = iVar2;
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
                    H0.h hVarC114 = H0.i.c(2045744365, true, new p308oi.q<O0.i, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt$LargeButton$buttonContent$1
                        @Override // p308oi.q
                        public /* bridge */ /* synthetic */ Unit invoke(O0.i iVar118, InterfaceC6988n interfaceC6988n2, Integer num) {
                            invoke(iVar118, interfaceC6988n2, num.intValue());
                            return Unit.f62964a;
                        }

                        public final void invoke(O0.i modifier, InterfaceC6988n interfaceC6988n2, int i211119) {
                            int i2111110;
                            kotlin.jvm.internal.l.g(modifier, "modifier");
                            if ((i211119 & 6) == 0) {
                                i2111110 = i211119 | (interfaceC6988n2.O(modifier) ? 4 : 2);
                            } else {
                                i2111110 = i211119;
                            }
                            if ((i2111110 & 19) == 18 && interfaceC6988n2.j()) {
                                interfaceC6988n2.I();
                                return;
                            }
                            O0.e.a aVar = O0.c.a.f14351n;
                            ButtonStyle buttonStyle117 = buttonStyle3;
                            String str4 = text;
                            String str5 = str2;
                            C2103z c2103zA = C2099x.a(C2057e.f18733c, aVar, interfaceC6988n2, 48);
                            int iHashCode = Long.hashCode(interfaceC6988n2.m());
                            J0 j0Q = interfaceC6988n2.q();
                            O0.i iVarC = O0.h.c(modifier, interfaceC6988n2);
                            InterfaceC5563g.f66765I.getClass();
                            o1.E.a aVar2 = InterfaceC5563g.a.f66767b;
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
                            S5.b(str4, null, buttonStyle117.getTextColor(interfaceC6988n2, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AMSUIKitTheme.INSTANCE.getTypography(interfaceC6988n2, 6).getHeadline(), interfaceC6988n2, 0, 0, 131066);
                            interfaceC6988n2.P(50950760);
                            if (str5 != null) {
                                S5.b(str5, null, buttonStyle117.getTextColor(interfaceC6988n2, 0), O1.q.k(6), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC6988n2, 24576, 0, 262122);
                            }
                            interfaceC6988n2.J();
                            interfaceC6988n2.u();
                        }
                    }, c6994qI);
                    if (str2 == null) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    c6994qI.P(-1633490746);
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
                    objA = c6994qI.A();
                    if (z15) {
                        objA = new Sb.K(buttonLoadingState2, 3, onClick);
                        c6994qI.t(objA);
                    } else {
                        objA = new Sb.K(buttonLoadingState2, 3, onClick);
                        c6994qI.t(objA);
                    }
                    c6994qI.Y(false);
                    int i211119 = (i12 & 112) | 196608;
                    int i2111110 = i12 >> 3;
                    boolean z1111113 = z11;
                    boolean z1111114 = z12;
                    ButtonStyle buttonStyle117 = buttonStyle3;
                    O0.i iVar118 = iVar3;
                    LargeButton(z1111114, iVar118, z1111113, buttonStyle117, (p308oi.a) objA, H0.i.c(-1746860526, true, new AnonymousClass2(buttonLoadingState2, hVarC114, buttonStyle3), c6994qI), c6994qI, i211119 | (i2111110 & 896) | (i2111110 & 7168), 0);
                    str3 = str2;
                    iVar4 = iVar118;
                    z16 = z1111113;
                    buttonLoadingState3 = buttonLoadingState2;
                    buttonStyle2 = buttonStyle117;
                } else {
                    if (i22 != 0) {
                        iVar3 = O0.i.a.f14365a;
                    } else {
                        iVar3 = iVar2;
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
                    H0.h hVarC115 = H0.i.c(2045744365, true, new p308oi.q<O0.i, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt$LargeButton$buttonContent$1
                        @Override // p308oi.q
                        public /* bridge */ /* synthetic */ Unit invoke(O0.i iVar119, InterfaceC6988n interfaceC6988n2, Integer num) {
                            invoke(iVar119, interfaceC6988n2, num.intValue());
                            return Unit.f62964a;
                        }

                        public final void invoke(O0.i modifier, InterfaceC6988n interfaceC6988n2, int i2111111) {
                            int i2111112;
                            kotlin.jvm.internal.l.g(modifier, "modifier");
                            if ((i2111111 & 6) == 0) {
                                i2111112 = i2111111 | (interfaceC6988n2.O(modifier) ? 4 : 2);
                            } else {
                                i2111112 = i2111111;
                            }
                            if ((i2111112 & 19) == 18 && interfaceC6988n2.j()) {
                                interfaceC6988n2.I();
                                return;
                            }
                            O0.e.a aVar = O0.c.a.f14351n;
                            ButtonStyle buttonStyle118 = buttonStyle3;
                            String str4 = text;
                            String str5 = str2;
                            C2103z c2103zA = C2099x.a(C2057e.f18733c, aVar, interfaceC6988n2, 48);
                            int iHashCode = Long.hashCode(interfaceC6988n2.m());
                            J0 j0Q = interfaceC6988n2.q();
                            O0.i iVarC = O0.h.c(modifier, interfaceC6988n2);
                            InterfaceC5563g.f66765I.getClass();
                            o1.E.a aVar2 = InterfaceC5563g.a.f66767b;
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
                            S5.b(str4, null, buttonStyle118.getTextColor(interfaceC6988n2, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AMSUIKitTheme.INSTANCE.getTypography(interfaceC6988n2, 6).getHeadline(), interfaceC6988n2, 0, 0, 131066);
                            interfaceC6988n2.P(50950760);
                            if (str5 != null) {
                                S5.b(str5, null, buttonStyle118.getTextColor(interfaceC6988n2, 0), O1.q.k(6), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC6988n2, 24576, 0, 262122);
                            }
                            interfaceC6988n2.J();
                            interfaceC6988n2.u();
                        }
                    }, c6994qI);
                    if (str2 == null) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    c6994qI.P(-1633490746);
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
                    objA = c6994qI.A();
                    if (z15) {
                        objA = new Sb.K(buttonLoadingState2, 3, onClick);
                        c6994qI.t(objA);
                    } else {
                        objA = new Sb.K(buttonLoadingState2, 3, onClick);
                        c6994qI.t(objA);
                    }
                    c6994qI.Y(false);
                    int i2111111 = (i12 & 112) | 196608;
                    int i2111112 = i12 >> 3;
                    boolean z1111115 = z11;
                    boolean z1111116 = z12;
                    ButtonStyle buttonStyle118 = buttonStyle3;
                    O0.i iVar119 = iVar3;
                    LargeButton(z1111116, iVar119, z1111115, buttonStyle118, (p308oi.a) objA, H0.i.c(-1746860526, true, new AnonymousClass2(buttonLoadingState2, hVarC115, buttonStyle3), c6994qI), c6994qI, i2111111 | (i2111112 & 896) | (i2111112 & 7168), 0);
                    str3 = str2;
                    iVar4 = iVar119;
                    z16 = z1111115;
                    buttonLoadingState3 = buttonLoadingState2;
                    buttonStyle2 = buttonStyle118;
                }
                s0A0 = c6994qI.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p308oi.p() { // from class: com.apple.mediaservices.amsuikit.ui.components.v
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            int iIntValue = ((Integer) obj2).intValue();
                            String str4 = text;
                            p308oi.a aVar = onClick;
                            int i2111113 = i10;
                            int i2111114 = i11;
                            return LargeButtonKt.LargeButton$lambda$2(str4, iVar4, str3, z16, buttonStyle2, buttonLoadingState3, aVar, i2111113, i2111114, (InterfaceC6988n) obj, iIntValue);
                        }
                    };
                }
            }
            i12 |= 196608;
            if ((i11 & 64) != 0) {
                i12 |= 1572864;
            } else if ((i10 & 1572864) == 0) {
                if (c6994qI.C(onClick)) {
                    i21 = 1048576;
                } else {
                    i21 = 524288;
                }
                i12 |= i21;
            }
            if ((599187 & i12) == 599186) {
                if (i22 != 0) {
                    iVar3 = O0.i.a.f14365a;
                } else {
                    iVar3 = iVar2;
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
                H0.h hVarC116 = H0.i.c(2045744365, true, new p308oi.q<O0.i, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt$LargeButton$buttonContent$1
                    @Override // p308oi.q
                    public /* bridge */ /* synthetic */ Unit invoke(O0.i iVar1110, InterfaceC6988n interfaceC6988n2, Integer num) {
                        invoke(iVar1110, interfaceC6988n2, num.intValue());
                        return Unit.f62964a;
                    }

                    public final void invoke(O0.i modifier, InterfaceC6988n interfaceC6988n2, int i2111113) {
                        int i2111114;
                        kotlin.jvm.internal.l.g(modifier, "modifier");
                        if ((i2111113 & 6) == 0) {
                            i2111114 = i2111113 | (interfaceC6988n2.O(modifier) ? 4 : 2);
                        } else {
                            i2111114 = i2111113;
                        }
                        if ((i2111114 & 19) == 18 && interfaceC6988n2.j()) {
                            interfaceC6988n2.I();
                            return;
                        }
                        O0.e.a aVar = O0.c.a.f14351n;
                        ButtonStyle buttonStyle119 = buttonStyle3;
                        String str4 = text;
                        String str5 = str2;
                        C2103z c2103zA = C2099x.a(C2057e.f18733c, aVar, interfaceC6988n2, 48);
                        int iHashCode = Long.hashCode(interfaceC6988n2.m());
                        J0 j0Q = interfaceC6988n2.q();
                        O0.i iVarC = O0.h.c(modifier, interfaceC6988n2);
                        InterfaceC5563g.f66765I.getClass();
                        o1.E.a aVar2 = InterfaceC5563g.a.f66767b;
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
                        S5.b(str4, null, buttonStyle119.getTextColor(interfaceC6988n2, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AMSUIKitTheme.INSTANCE.getTypography(interfaceC6988n2, 6).getHeadline(), interfaceC6988n2, 0, 0, 131066);
                        interfaceC6988n2.P(50950760);
                        if (str5 != null) {
                            S5.b(str5, null, buttonStyle119.getTextColor(interfaceC6988n2, 0), O1.q.k(6), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC6988n2, 24576, 0, 262122);
                        }
                        interfaceC6988n2.J();
                        interfaceC6988n2.u();
                    }
                }, c6994qI);
                if (str2 == null) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                c6994qI.P(-1633490746);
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
                objA = c6994qI.A();
                if (z15) {
                    objA = new Sb.K(buttonLoadingState2, 3, onClick);
                    c6994qI.t(objA);
                } else {
                    objA = new Sb.K(buttonLoadingState2, 3, onClick);
                    c6994qI.t(objA);
                }
                c6994qI.Y(false);
                int i2111113 = (i12 & 112) | 196608;
                int i2111114 = i12 >> 3;
                boolean z1111117 = z11;
                boolean z1111118 = z12;
                ButtonStyle buttonStyle119 = buttonStyle3;
                O0.i iVar1110 = iVar3;
                LargeButton(z1111118, iVar1110, z1111117, buttonStyle119, (p308oi.a) objA, H0.i.c(-1746860526, true, new AnonymousClass2(buttonLoadingState2, hVarC116, buttonStyle3), c6994qI), c6994qI, i2111113 | (i2111114 & 896) | (i2111114 & 7168), 0);
                str3 = str2;
                iVar4 = iVar1110;
                z16 = z1111117;
                buttonLoadingState3 = buttonLoadingState2;
                buttonStyle2 = buttonStyle119;
            } else {
                if (i22 != 0) {
                    iVar3 = O0.i.a.f14365a;
                } else {
                    iVar3 = iVar2;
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
                H0.h hVarC117 = H0.i.c(2045744365, true, new p308oi.q<O0.i, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt$LargeButton$buttonContent$1
                    @Override // p308oi.q
                    public /* bridge */ /* synthetic */ Unit invoke(O0.i iVar1111, InterfaceC6988n interfaceC6988n2, Integer num) {
                        invoke(iVar1111, interfaceC6988n2, num.intValue());
                        return Unit.f62964a;
                    }

                    public final void invoke(O0.i modifier, InterfaceC6988n interfaceC6988n2, int i2111115) {
                        int i2111116;
                        kotlin.jvm.internal.l.g(modifier, "modifier");
                        if ((i2111115 & 6) == 0) {
                            i2111116 = i2111115 | (interfaceC6988n2.O(modifier) ? 4 : 2);
                        } else {
                            i2111116 = i2111115;
                        }
                        if ((i2111116 & 19) == 18 && interfaceC6988n2.j()) {
                            interfaceC6988n2.I();
                            return;
                        }
                        O0.e.a aVar = O0.c.a.f14351n;
                        ButtonStyle buttonStyle1110 = buttonStyle3;
                        String str4 = text;
                        String str5 = str2;
                        C2103z c2103zA = C2099x.a(C2057e.f18733c, aVar, interfaceC6988n2, 48);
                        int iHashCode = Long.hashCode(interfaceC6988n2.m());
                        J0 j0Q = interfaceC6988n2.q();
                        O0.i iVarC = O0.h.c(modifier, interfaceC6988n2);
                        InterfaceC5563g.f66765I.getClass();
                        o1.E.a aVar2 = InterfaceC5563g.a.f66767b;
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
                        S5.b(str4, null, buttonStyle1110.getTextColor(interfaceC6988n2, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AMSUIKitTheme.INSTANCE.getTypography(interfaceC6988n2, 6).getHeadline(), interfaceC6988n2, 0, 0, 131066);
                        interfaceC6988n2.P(50950760);
                        if (str5 != null) {
                            S5.b(str5, null, buttonStyle1110.getTextColor(interfaceC6988n2, 0), O1.q.k(6), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC6988n2, 24576, 0, 262122);
                        }
                        interfaceC6988n2.J();
                        interfaceC6988n2.u();
                    }
                }, c6994qI);
                if (str2 == null) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                c6994qI.P(-1633490746);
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
                objA = c6994qI.A();
                if (z15) {
                    objA = new Sb.K(buttonLoadingState2, 3, onClick);
                    c6994qI.t(objA);
                } else {
                    objA = new Sb.K(buttonLoadingState2, 3, onClick);
                    c6994qI.t(objA);
                }
                c6994qI.Y(false);
                int i2111115 = (i12 & 112) | 196608;
                int i2111116 = i12 >> 3;
                boolean z1111119 = z11;
                boolean z11111110 = z12;
                ButtonStyle buttonStyle1110 = buttonStyle3;
                O0.i iVar1111 = iVar3;
                LargeButton(z11111110, iVar1111, z1111119, buttonStyle1110, (p308oi.a) objA, H0.i.c(-1746860526, true, new AnonymousClass2(buttonLoadingState2, hVarC117, buttonStyle3), c6994qI), c6994qI, i2111115 | (i2111116 & 896) | (i2111116 & 7168), 0);
                str3 = str2;
                iVar4 = iVar1111;
                z16 = z1111119;
                buttonLoadingState3 = buttonLoadingState2;
                buttonStyle2 = buttonStyle1110;
            }
            s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p308oi.p() { // from class: com.apple.mediaservices.amsuikit.ui.components.v
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        int iIntValue = ((Integer) obj2).intValue();
                        String str4 = text;
                        p308oi.a aVar = onClick;
                        int i2111117 = i10;
                        int i2111118 = i11;
                        return LargeButtonKt.LargeButton$lambda$2(str4, iVar4, str3, z16, buttonStyle2, buttonLoadingState3, aVar, i2111117, i2111118, (InterfaceC6988n) obj, iIntValue);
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
                zC = c6994qI.O(buttonStyle3);
            } else {
                zC = c6994qI.C(buttonStyle3);
            }
            if (zC) {
                i18 = com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK;
            } else {
                i18 = com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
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
                if (c6994qI.e(iOrdinal)) {
                    i20 = 131072;
                } else {
                    i20 = com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
                }
                i12 |= i20;
            }
            if ((i11 & 64) != 0) {
                i12 |= 1572864;
            } else if ((i10 & 1572864) == 0) {
                if (c6994qI.C(onClick)) {
                    i21 = 1048576;
                } else {
                    i21 = 524288;
                }
                i12 |= i21;
            }
            if ((599187 & i12) == 599186) {
                if (i22 != 0) {
                    iVar3 = O0.i.a.f14365a;
                } else {
                    iVar3 = iVar2;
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
                H0.h hVarC118 = H0.i.c(2045744365, true, new p308oi.q<O0.i, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt$LargeButton$buttonContent$1
                    @Override // p308oi.q
                    public /* bridge */ /* synthetic */ Unit invoke(O0.i iVar1112, InterfaceC6988n interfaceC6988n2, Integer num) {
                        invoke(iVar1112, interfaceC6988n2, num.intValue());
                        return Unit.f62964a;
                    }

                    public final void invoke(O0.i modifier, InterfaceC6988n interfaceC6988n2, int i2111117) {
                        int i2111118;
                        kotlin.jvm.internal.l.g(modifier, "modifier");
                        if ((i2111117 & 6) == 0) {
                            i2111118 = i2111117 | (interfaceC6988n2.O(modifier) ? 4 : 2);
                        } else {
                            i2111118 = i2111117;
                        }
                        if ((i2111118 & 19) == 18 && interfaceC6988n2.j()) {
                            interfaceC6988n2.I();
                            return;
                        }
                        O0.e.a aVar = O0.c.a.f14351n;
                        ButtonStyle buttonStyle1111 = buttonStyle3;
                        String str4 = text;
                        String str5 = str2;
                        C2103z c2103zA = C2099x.a(C2057e.f18733c, aVar, interfaceC6988n2, 48);
                        int iHashCode = Long.hashCode(interfaceC6988n2.m());
                        J0 j0Q = interfaceC6988n2.q();
                        O0.i iVarC = O0.h.c(modifier, interfaceC6988n2);
                        InterfaceC5563g.f66765I.getClass();
                        o1.E.a aVar2 = InterfaceC5563g.a.f66767b;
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
                        S5.b(str4, null, buttonStyle1111.getTextColor(interfaceC6988n2, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AMSUIKitTheme.INSTANCE.getTypography(interfaceC6988n2, 6).getHeadline(), interfaceC6988n2, 0, 0, 131066);
                        interfaceC6988n2.P(50950760);
                        if (str5 != null) {
                            S5.b(str5, null, buttonStyle1111.getTextColor(interfaceC6988n2, 0), O1.q.k(6), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC6988n2, 24576, 0, 262122);
                        }
                        interfaceC6988n2.J();
                        interfaceC6988n2.u();
                    }
                }, c6994qI);
                if (str2 == null) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                c6994qI.P(-1633490746);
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
                objA = c6994qI.A();
                if (z15) {
                    objA = new Sb.K(buttonLoadingState2, 3, onClick);
                    c6994qI.t(objA);
                } else {
                    objA = new Sb.K(buttonLoadingState2, 3, onClick);
                    c6994qI.t(objA);
                }
                c6994qI.Y(false);
                int i2111117 = (i12 & 112) | 196608;
                int i2111118 = i12 >> 3;
                boolean z11111111 = z11;
                boolean z11111112 = z12;
                ButtonStyle buttonStyle1111 = buttonStyle3;
                O0.i iVar1112 = iVar3;
                LargeButton(z11111112, iVar1112, z11111111, buttonStyle1111, (p308oi.a) objA, H0.i.c(-1746860526, true, new AnonymousClass2(buttonLoadingState2, hVarC118, buttonStyle3), c6994qI), c6994qI, i2111117 | (i2111118 & 896) | (i2111118 & 7168), 0);
                str3 = str2;
                iVar4 = iVar1112;
                z16 = z11111111;
                buttonLoadingState3 = buttonLoadingState2;
                buttonStyle2 = buttonStyle1111;
            } else {
                if (i22 != 0) {
                    iVar3 = O0.i.a.f14365a;
                } else {
                    iVar3 = iVar2;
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
                H0.h hVarC119 = H0.i.c(2045744365, true, new p308oi.q<O0.i, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt$LargeButton$buttonContent$1
                    @Override // p308oi.q
                    public /* bridge */ /* synthetic */ Unit invoke(O0.i iVar1113, InterfaceC6988n interfaceC6988n2, Integer num) {
                        invoke(iVar1113, interfaceC6988n2, num.intValue());
                        return Unit.f62964a;
                    }

                    public final void invoke(O0.i modifier, InterfaceC6988n interfaceC6988n2, int i2111119) {
                        int i21111110;
                        kotlin.jvm.internal.l.g(modifier, "modifier");
                        if ((i2111119 & 6) == 0) {
                            i21111110 = i2111119 | (interfaceC6988n2.O(modifier) ? 4 : 2);
                        } else {
                            i21111110 = i2111119;
                        }
                        if ((i21111110 & 19) == 18 && interfaceC6988n2.j()) {
                            interfaceC6988n2.I();
                            return;
                        }
                        O0.e.a aVar = O0.c.a.f14351n;
                        ButtonStyle buttonStyle1112 = buttonStyle3;
                        String str4 = text;
                        String str5 = str2;
                        C2103z c2103zA = C2099x.a(C2057e.f18733c, aVar, interfaceC6988n2, 48);
                        int iHashCode = Long.hashCode(interfaceC6988n2.m());
                        J0 j0Q = interfaceC6988n2.q();
                        O0.i iVarC = O0.h.c(modifier, interfaceC6988n2);
                        InterfaceC5563g.f66765I.getClass();
                        o1.E.a aVar2 = InterfaceC5563g.a.f66767b;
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
                        S5.b(str4, null, buttonStyle1112.getTextColor(interfaceC6988n2, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AMSUIKitTheme.INSTANCE.getTypography(interfaceC6988n2, 6).getHeadline(), interfaceC6988n2, 0, 0, 131066);
                        interfaceC6988n2.P(50950760);
                        if (str5 != null) {
                            S5.b(str5, null, buttonStyle1112.getTextColor(interfaceC6988n2, 0), O1.q.k(6), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC6988n2, 24576, 0, 262122);
                        }
                        interfaceC6988n2.J();
                        interfaceC6988n2.u();
                    }
                }, c6994qI);
                if (str2 == null) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                c6994qI.P(-1633490746);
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
                objA = c6994qI.A();
                if (z15) {
                    objA = new Sb.K(buttonLoadingState2, 3, onClick);
                    c6994qI.t(objA);
                } else {
                    objA = new Sb.K(buttonLoadingState2, 3, onClick);
                    c6994qI.t(objA);
                }
                c6994qI.Y(false);
                int i2111119 = (i12 & 112) | 196608;
                int i21111110 = i12 >> 3;
                boolean z11111113 = z11;
                boolean z11111114 = z12;
                ButtonStyle buttonStyle1112 = buttonStyle3;
                O0.i iVar1113 = iVar3;
                LargeButton(z11111114, iVar1113, z11111113, buttonStyle1112, (p308oi.a) objA, H0.i.c(-1746860526, true, new AnonymousClass2(buttonLoadingState2, hVarC119, buttonStyle3), c6994qI), c6994qI, i2111119 | (i21111110 & 896) | (i21111110 & 7168), 0);
                str3 = str2;
                iVar4 = iVar1113;
                z16 = z11111113;
                buttonLoadingState3 = buttonLoadingState2;
                buttonStyle2 = buttonStyle1112;
            }
            s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p308oi.p() { // from class: com.apple.mediaservices.amsuikit.ui.components.v
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        int iIntValue = ((Integer) obj2).intValue();
                        String str4 = text;
                        p308oi.a aVar = onClick;
                        int i21111111 = i10;
                        int i21111112 = i11;
                        return LargeButtonKt.LargeButton$lambda$2(str4, iVar4, str3, z16, buttonStyle2, buttonLoadingState3, aVar, i21111111, i21111112, (InterfaceC6988n) obj, iIntValue);
                    }
                };
            }
        }
        i12 |= 196608;
        if ((i11 & 64) != 0) {
            i12 |= 1572864;
        } else if ((i10 & 1572864) == 0) {
            if (c6994qI.C(onClick)) {
                i21 = 1048576;
            } else {
                i21 = 524288;
            }
            i12 |= i21;
        }
        if ((599187 & i12) == 599186) {
            if (i22 != 0) {
                iVar3 = O0.i.a.f14365a;
            } else {
                iVar3 = iVar2;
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
            H0.h hVarC1110 = H0.i.c(2045744365, true, new p308oi.q<O0.i, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt$LargeButton$buttonContent$1
                @Override // p308oi.q
                public /* bridge */ /* synthetic */ Unit invoke(O0.i iVar1114, InterfaceC6988n interfaceC6988n2, Integer num) {
                    invoke(iVar1114, interfaceC6988n2, num.intValue());
                    return Unit.f62964a;
                }

                public final void invoke(O0.i modifier, InterfaceC6988n interfaceC6988n2, int i21111111) {
                    int i21111112;
                    kotlin.jvm.internal.l.g(modifier, "modifier");
                    if ((i21111111 & 6) == 0) {
                        i21111112 = i21111111 | (interfaceC6988n2.O(modifier) ? 4 : 2);
                    } else {
                        i21111112 = i21111111;
                    }
                    if ((i21111112 & 19) == 18 && interfaceC6988n2.j()) {
                        interfaceC6988n2.I();
                        return;
                    }
                    O0.e.a aVar = O0.c.a.f14351n;
                    ButtonStyle buttonStyle1113 = buttonStyle3;
                    String str4 = text;
                    String str5 = str2;
                    C2103z c2103zA = C2099x.a(C2057e.f18733c, aVar, interfaceC6988n2, 48);
                    int iHashCode = Long.hashCode(interfaceC6988n2.m());
                    J0 j0Q = interfaceC6988n2.q();
                    O0.i iVarC = O0.h.c(modifier, interfaceC6988n2);
                    InterfaceC5563g.f66765I.getClass();
                    o1.E.a aVar2 = InterfaceC5563g.a.f66767b;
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
                    S5.b(str4, null, buttonStyle1113.getTextColor(interfaceC6988n2, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AMSUIKitTheme.INSTANCE.getTypography(interfaceC6988n2, 6).getHeadline(), interfaceC6988n2, 0, 0, 131066);
                    interfaceC6988n2.P(50950760);
                    if (str5 != null) {
                        S5.b(str5, null, buttonStyle1113.getTextColor(interfaceC6988n2, 0), O1.q.k(6), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC6988n2, 24576, 0, 262122);
                    }
                    interfaceC6988n2.J();
                    interfaceC6988n2.u();
                }
            }, c6994qI);
            if (str2 == null) {
                z12 = true;
            } else {
                z12 = false;
            }
            c6994qI.P(-1633490746);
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
            objA = c6994qI.A();
            if (z15) {
                objA = new Sb.K(buttonLoadingState2, 3, onClick);
                c6994qI.t(objA);
            } else {
                objA = new Sb.K(buttonLoadingState2, 3, onClick);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            int i21111111 = (i12 & 112) | 196608;
            int i21111112 = i12 >> 3;
            boolean z11111115 = z11;
            boolean z11111116 = z12;
            ButtonStyle buttonStyle1113 = buttonStyle3;
            O0.i iVar1114 = iVar3;
            LargeButton(z11111116, iVar1114, z11111115, buttonStyle1113, (p308oi.a) objA, H0.i.c(-1746860526, true, new AnonymousClass2(buttonLoadingState2, hVarC1110, buttonStyle3), c6994qI), c6994qI, i21111111 | (i21111112 & 896) | (i21111112 & 7168), 0);
            str3 = str2;
            iVar4 = iVar1114;
            z16 = z11111115;
            buttonLoadingState3 = buttonLoadingState2;
            buttonStyle2 = buttonStyle1113;
        } else {
            if (i22 != 0) {
                iVar3 = O0.i.a.f14365a;
            } else {
                iVar3 = iVar2;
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
            H0.h hVarC1111 = H0.i.c(2045744365, true, new p308oi.q<O0.i, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt$LargeButton$buttonContent$1
                @Override // p308oi.q
                public /* bridge */ /* synthetic */ Unit invoke(O0.i iVar1115, InterfaceC6988n interfaceC6988n2, Integer num) {
                    invoke(iVar1115, interfaceC6988n2, num.intValue());
                    return Unit.f62964a;
                }

                public final void invoke(O0.i modifier, InterfaceC6988n interfaceC6988n2, int i21111113) {
                    int i21111114;
                    kotlin.jvm.internal.l.g(modifier, "modifier");
                    if ((i21111113 & 6) == 0) {
                        i21111114 = i21111113 | (interfaceC6988n2.O(modifier) ? 4 : 2);
                    } else {
                        i21111114 = i21111113;
                    }
                    if ((i21111114 & 19) == 18 && interfaceC6988n2.j()) {
                        interfaceC6988n2.I();
                        return;
                    }
                    O0.e.a aVar = O0.c.a.f14351n;
                    ButtonStyle buttonStyle1114 = buttonStyle3;
                    String str4 = text;
                    String str5 = str2;
                    C2103z c2103zA = C2099x.a(C2057e.f18733c, aVar, interfaceC6988n2, 48);
                    int iHashCode = Long.hashCode(interfaceC6988n2.m());
                    J0 j0Q = interfaceC6988n2.q();
                    O0.i iVarC = O0.h.c(modifier, interfaceC6988n2);
                    InterfaceC5563g.f66765I.getClass();
                    o1.E.a aVar2 = InterfaceC5563g.a.f66767b;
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
                    S5.b(str4, null, buttonStyle1114.getTextColor(interfaceC6988n2, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AMSUIKitTheme.INSTANCE.getTypography(interfaceC6988n2, 6).getHeadline(), interfaceC6988n2, 0, 0, 131066);
                    interfaceC6988n2.P(50950760);
                    if (str5 != null) {
                        S5.b(str5, null, buttonStyle1114.getTextColor(interfaceC6988n2, 0), O1.q.k(6), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC6988n2, 24576, 0, 262122);
                    }
                    interfaceC6988n2.J();
                    interfaceC6988n2.u();
                }
            }, c6994qI);
            if (str2 == null) {
                z12 = true;
            } else {
                z12 = false;
            }
            c6994qI.P(-1633490746);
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
            objA = c6994qI.A();
            if (z15) {
                objA = new Sb.K(buttonLoadingState2, 3, onClick);
                c6994qI.t(objA);
            } else {
                objA = new Sb.K(buttonLoadingState2, 3, onClick);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            int i21111113 = (i12 & 112) | 196608;
            int i21111114 = i12 >> 3;
            boolean z11111117 = z11;
            boolean z11111118 = z12;
            ButtonStyle buttonStyle1114 = buttonStyle3;
            O0.i iVar1115 = iVar3;
            LargeButton(z11111118, iVar1115, z11111117, buttonStyle1114, (p308oi.a) objA, H0.i.c(-1746860526, true, new AnonymousClass2(buttonLoadingState2, hVarC1111, buttonStyle3), c6994qI), c6994qI, i21111113 | (i21111114 & 896) | (i21111114 & 7168), 0);
            str3 = str2;
            iVar4 = iVar1115;
            z16 = z11111117;
            buttonLoadingState3 = buttonLoadingState2;
            buttonStyle2 = buttonStyle1114;
        }
        s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: com.apple.mediaservices.amsuikit.ui.components.v
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    String str4 = text;
                    p308oi.a aVar = onClick;
                    int i21111115 = i10;
                    int i21111116 = i11;
                    return LargeButtonKt.LargeButton$lambda$2(str4, iVar4, str3, z16, buttonStyle2, buttonLoadingState3, aVar, i21111115, i21111116, (InterfaceC6988n) obj, iIntValue);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LargeButton$lambda$1$lambda$0(ButtonLoadingState buttonLoadingState, p308oi.a aVar) {
        if (buttonLoadingState == ButtonLoadingState.NotLoading) {
            aVar.invoke();
        }
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LargeButton$lambda$2(String str, O0.i iVar, String str2, boolean z10, ButtonStyle buttonStyle, ButtonLoadingState buttonLoadingState, p308oi.a aVar, int i10, int i11, InterfaceC6988n interfaceC6988n, int i12) {
        LargeButton(str, iVar, str2, z10, buttonStyle, buttonLoadingState, aVar, interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(i10 | 1), i11);
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LargeButton$lambda$3(boolean z10, O0.i iVar, boolean z11, ButtonStyle buttonStyle, p308oi.a aVar, p308oi.p pVar, int i10, int i11, InterfaceC6988n interfaceC6988n, int i12) {
        LargeButton(z10, iVar, z11, buttonStyle, aVar, pVar, interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(i10 | 1), i11);
        return Unit.f62964a;
    }

    private static final void LargeButtonDisabledPreview(InterfaceC6988n interfaceC6988n, int i10) {
        C6994q c6994qI = interfaceC6988n.i(-142169356);
        if (i10 == 0 && c6994qI.j()) {
            c6994qI.I();
        } else {
            ForAllButtonStyles(null, ComposableSingletons$LargeButtonKt.INSTANCE.getLambda$1060591589$AMSUIKit_release(), c6994qI, 48, 1);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new com.apple.applemediaservices.onboardingkit.e(i10, 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LargeButtonDisabledPreview$lambda$6(int i10, InterfaceC6988n interfaceC6988n, int i11) {
        LargeButtonDisabledPreview(interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(i10 | 1));
        return Unit.f62964a;
    }

    private static final void LargeButtonLoadingPreview(InterfaceC6988n interfaceC6988n, int i10) {
        C6994q c6994qI = interfaceC6988n.i(1843488982);
        if (i10 == 0 && c6994qI.j()) {
            c6994qI.I();
        } else {
            Object[] objArr = new Object[0];
            c6994qI.P(1849434622);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                objA = new J0.b(3);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            InterfaceC6996r0 interfaceC6996r0 = (InterfaceC6996r0) L0.d.d(objArr, (p308oi.a) objA, c6994qI, 48);
            ButtonLoadingState buttonLoadingState = ButtonLoadingState.getEntries().get(interfaceC6996r0.p() % ButtonLoadingState.getEntries().size());
            c6994qI.P(1849434622);
            Object objA2 = c6994qI.A();
            if (objA2 == c0912a) {
                objA2 = C4.f.h(Boolean.FALSE);
                c6994qI.t(objA2);
            }
            InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) objA2;
            c6994qI.Y(false);
            ForAllButtonStyles(H0.i.c(-49957955, true, new C43421(interfaceC7000t0), c6994qI), H0.i.c(635361733, true, new C43432(buttonLoadingState, interfaceC6996r0, interfaceC7000t0), c6994qI), c6994qI, 54, 0);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new H(i10, 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean LargeButtonLoadingPreview$lambda$10(InterfaceC7000t0<Boolean> interfaceC7000t0) {
        return interfaceC7000t0.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void LargeButtonLoadingPreview$lambda$11(InterfaceC7000t0<Boolean> interfaceC7000t0, boolean z10) {
        interfaceC7000t0.setValue(Boolean.valueOf(z10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LargeButtonLoadingPreview$lambda$12(int i10, InterfaceC6988n interfaceC6988n, int i11) {
        LargeButtonLoadingPreview(interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(i10 | 1));
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC6996r0 LargeButtonLoadingPreview$lambda$8$lambda$7() {
        return new A0(ButtonLoadingState.getEntries().indexOf(ButtonLoadingState.LoadingInLine));
    }

    private static final void LargeButtonPreview(InterfaceC6988n interfaceC6988n, final int i10) {
        C6994q c6994qI = interfaceC6988n.i(2082611544);
        if (i10 == 0 && c6994qI.j()) {
            c6994qI.I();
        } else {
            ForAllButtonStyles(null, ComposableSingletons$LargeButtonKt.INSTANCE.getLambda$2028162889$AMSUIKit_release(), c6994qI, 48, 1);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: com.apple.mediaservices.amsuikit.ui.components.w
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    return LargeButtonKt.LargeButtonPreview$lambda$5(i10, (InterfaceC6988n) obj, iIntValue);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LargeButtonPreview$lambda$5(int i10, InterfaceC6988n interfaceC6988n, int i11) {
        LargeButtonPreview(interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(i10 | 1));
        return Unit.f62964a;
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
    private static final void LargeButton(final boolean z10, final O0.i iVar, boolean z11, ButtonStyle buttonStyle, final p308oi.a<Unit> aVar, final p308oi.p<? super InterfaceC6988n, ? super Integer, Unit> pVar, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        int i12;
        boolean z12;
        int i13;
        boolean zC;
        int i14;
        int i15;
        int i16;
        float f10;
        T0 t9;
        C6994q c6994q;
        final boolean z13;
        final ButtonStyle buttonStyle2;
        S0 s0A0;
        ButtonStyle buttonStyle3 = buttonStyle;
        C6994q c6994qI = interfaceC6988n.i(1665970487);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (c6994qI.c(z10) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= c6994qI.O(iVar) ? 32 : 16;
        }
        int i17 = i11 & 4;
        if (i17 == 0) {
            if ((i10 & BR.showDescription) == 0) {
                z12 = z11;
                i12 |= c6994qI.c(z12) ? 256 : 128;
            }
            i13 = i11 & 8;
            if (i13 != 0) {
                i12 |= 3072;
            } else if ((i10 & 3072) == 0) {
                if ((i10 & 4096) == 0) {
                    zC = c6994qI.O(buttonStyle3);
                } else {
                    zC = c6994qI.C(buttonStyle3);
                }
                if (zC) {
                    i14 = com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                } else {
                    i14 = 1024;
                }
                i12 |= i14;
            }
            if ((i11 & 16) != 0) {
                if ((i10 & 24576) == 0) {
                    if (c6994qI.C(aVar)) {
                        i15 = com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                    } else {
                        i15 = com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
                    }
                    i12 |= i15;
                }
                if ((i11 & 32) != 0) {
                    i12 |= 196608;
                } else if ((i10 & 196608) == 0) {
                    if (c6994qI.C(pVar)) {
                        i16 = 131072;
                    } else {
                        i16 = com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    }
                    i12 |= i16;
                }
                if ((74899 & i12) != 74898 && c6994qI.j()) {
                    c6994qI.I();
                    c6994q = c6994qI;
                    z13 = z12;
                } else {
                    if (i17 != 0) {
                        z12 = true;
                    }
                    if (i13 != 0) {
                        buttonStyle3 = ButtonStyle.BezeledFilled.INSTANCE;
                    }
                    p446w0.B buttonColors = buttonStyle3.getButtonColors(c6994qI, (i12 >> 9) & 14);
                    f10 = 14;
                    p003a0.g gVarA = p003a0.h.a(f10);
                    if (z10) {
                        float f11 = 16;
                        t9 = new T0(f11, f10, f11, f10);
                    } else {
                        float f12 = 6;
                        float f13 = 16;
                        t9 = new T0(f13, f12, f13, f12);
                    }
                    float f14 = 1;
                    c6994q = c6994qI;
                    boolean z14 = z12;
                    L.a(aVar, C2062f1.a(C2062f1.e(C2062f1.t(O0.i.a.f14365a, 0.0f, BR.repeatActionAllowed, 1), 1.0f), f14, f14).d1(iVar), z14, gVarA, buttonColors, null, null, t9, null, H0.i.c(1187979079, true, new p308oi.q<InterfaceC2050b1, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt.LargeButton.4
                        @Override // p308oi.q
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2050b1 interfaceC2050b1, InterfaceC6988n interfaceC6988n2, Integer num) {
                            invoke(interfaceC2050b1, interfaceC6988n2, num.intValue());
                            return Unit.f62964a;
                        }

                        public final void invoke(InterfaceC2050b1 Button, InterfaceC6988n interfaceC6988n2, int i18) {
                            kotlin.jvm.internal.l.g(Button, "$this$Button");
                            if ((i18 & 17) == 16 && interfaceC6988n2.j()) {
                                interfaceC6988n2.I();
                                return;
                            }
                            O0.e.a aVar2 = O0.c.a.f14351n;
                            p308oi.p<InterfaceC6988n, Integer, Unit> pVar2 = pVar;
                            O0.i.a aVar3 = O0.i.a.f14365a;
                            C2103z c2103zA = C2099x.a(C2057e.f18733c, aVar2, interfaceC6988n2, 48);
                            int iHashCode = Long.hashCode(interfaceC6988n2.m());
                            J0 j0Q = interfaceC6988n2.q();
                            O0.i iVarC = O0.h.c(aVar3, interfaceC6988n2);
                            InterfaceC5563g.f66765I.getClass();
                            o1.E.a aVar4 = InterfaceC5563g.a.f66767b;
                            if (interfaceC6988n2.k() == null) {
                                K.g();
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
                            pVar2.invoke(interfaceC6988n2, 0);
                            interfaceC6988n2.u();
                        }
                    }, c6994qI), c6994q, (14 & (i12 >> 12)) | 807075840 | (i12 & 896), 256);
                    z13 = z14;
                }
                buttonStyle2 = buttonStyle3;
                s0A0 = c6994q.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p308oi.p() { // from class: com.apple.mediaservices.amsuikit.ui.components.x
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            int iIntValue = ((Integer) obj2).intValue();
                            int i18 = i10;
                            int i19 = i11;
                            return LargeButtonKt.LargeButton$lambda$3(z10, iVar, z13, buttonStyle2, aVar, pVar, i18, i19, (InterfaceC6988n) obj, iIntValue);
                        }
                    };
                }
            }
            i12 |= 24576;
            if ((i11 & 32) != 0) {
                i12 |= 196608;
            } else if ((i10 & 196608) == 0) {
                if (c6994qI.C(pVar)) {
                    i16 = 131072;
                } else {
                    i16 = com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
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
                p446w0.B buttonColors2 = buttonStyle3.getButtonColors(c6994qI, (i12 >> 9) & 14);
                f10 = 14;
                p003a0.g gVarA2 = p003a0.h.a(f10);
                if (z10) {
                    float f15 = 16;
                    t9 = new T0(f15, f10, f15, f10);
                } else {
                    float f16 = 6;
                    float f17 = 16;
                    t9 = new T0(f17, f16, f17, f16);
                }
                float f18 = 1;
                c6994q = c6994qI;
                boolean z15 = z12;
                L.a(aVar, C2062f1.a(C2062f1.e(C2062f1.t(O0.i.a.f14365a, 0.0f, BR.repeatActionAllowed, 1), 1.0f), f18, f18).d1(iVar), z15, gVarA2, buttonColors2, null, null, t9, null, H0.i.c(1187979079, true, new p308oi.q<InterfaceC2050b1, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt.LargeButton.4
                    @Override // p308oi.q
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2050b1 interfaceC2050b1, InterfaceC6988n interfaceC6988n2, Integer num) {
                        invoke(interfaceC2050b1, interfaceC6988n2, num.intValue());
                        return Unit.f62964a;
                    }

                    public final void invoke(InterfaceC2050b1 Button, InterfaceC6988n interfaceC6988n2, int i18) {
                        kotlin.jvm.internal.l.g(Button, "$this$Button");
                        if ((i18 & 17) == 16 && interfaceC6988n2.j()) {
                            interfaceC6988n2.I();
                            return;
                        }
                        O0.e.a aVar2 = O0.c.a.f14351n;
                        p308oi.p<InterfaceC6988n, Integer, Unit> pVar2 = pVar;
                        O0.i.a aVar3 = O0.i.a.f14365a;
                        C2103z c2103zA = C2099x.a(C2057e.f18733c, aVar2, interfaceC6988n2, 48);
                        int iHashCode = Long.hashCode(interfaceC6988n2.m());
                        J0 j0Q = interfaceC6988n2.q();
                        O0.i iVarC = O0.h.c(aVar3, interfaceC6988n2);
                        InterfaceC5563g.f66765I.getClass();
                        o1.E.a aVar4 = InterfaceC5563g.a.f66767b;
                        if (interfaceC6988n2.k() == null) {
                            K.g();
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
                        pVar2.invoke(interfaceC6988n2, 0);
                        interfaceC6988n2.u();
                    }
                }, c6994qI), c6994q, (14 & (i12 >> 12)) | 807075840 | (i12 & 896), 256);
                z13 = z15;
            } else {
                if (i17 != 0) {
                    z12 = true;
                }
                if (i13 != 0) {
                    buttonStyle3 = ButtonStyle.BezeledFilled.INSTANCE;
                }
                p446w0.B buttonColors3 = buttonStyle3.getButtonColors(c6994qI, (i12 >> 9) & 14);
                f10 = 14;
                p003a0.g gVarA3 = p003a0.h.a(f10);
                if (z10) {
                    float f19 = 16;
                    t9 = new T0(f19, f10, f19, f10);
                } else {
                    float f110 = 6;
                    float f111 = 16;
                    t9 = new T0(f111, f110, f111, f110);
                }
                float f112 = 1;
                c6994q = c6994qI;
                boolean z16 = z12;
                L.a(aVar, C2062f1.a(C2062f1.e(C2062f1.t(O0.i.a.f14365a, 0.0f, BR.repeatActionAllowed, 1), 1.0f), f112, f112).d1(iVar), z16, gVarA3, buttonColors3, null, null, t9, null, H0.i.c(1187979079, true, new p308oi.q<InterfaceC2050b1, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt.LargeButton.4
                    @Override // p308oi.q
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2050b1 interfaceC2050b1, InterfaceC6988n interfaceC6988n2, Integer num) {
                        invoke(interfaceC2050b1, interfaceC6988n2, num.intValue());
                        return Unit.f62964a;
                    }

                    public final void invoke(InterfaceC2050b1 Button, InterfaceC6988n interfaceC6988n2, int i18) {
                        kotlin.jvm.internal.l.g(Button, "$this$Button");
                        if ((i18 & 17) == 16 && interfaceC6988n2.j()) {
                            interfaceC6988n2.I();
                            return;
                        }
                        O0.e.a aVar2 = O0.c.a.f14351n;
                        p308oi.p<InterfaceC6988n, Integer, Unit> pVar2 = pVar;
                        O0.i.a aVar3 = O0.i.a.f14365a;
                        C2103z c2103zA = C2099x.a(C2057e.f18733c, aVar2, interfaceC6988n2, 48);
                        int iHashCode = Long.hashCode(interfaceC6988n2.m());
                        J0 j0Q = interfaceC6988n2.q();
                        O0.i iVarC = O0.h.c(aVar3, interfaceC6988n2);
                        InterfaceC5563g.f66765I.getClass();
                        o1.E.a aVar4 = InterfaceC5563g.a.f66767b;
                        if (interfaceC6988n2.k() == null) {
                            K.g();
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
                        pVar2.invoke(interfaceC6988n2, 0);
                        interfaceC6988n2.u();
                    }
                }, c6994qI), c6994q, (14 & (i12 >> 12)) | 807075840 | (i12 & 896), 256);
                z13 = z16;
            }
            buttonStyle2 = buttonStyle3;
            s0A0 = c6994q.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p308oi.p() { // from class: com.apple.mediaservices.amsuikit.ui.components.x
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        int iIntValue = ((Integer) obj2).intValue();
                        int i18 = i10;
                        int i19 = i11;
                        return LargeButtonKt.LargeButton$lambda$3(z10, iVar, z13, buttonStyle2, aVar, pVar, i18, i19, (InterfaceC6988n) obj, iIntValue);
                    }
                };
            }
        }
        i12 |= BR.showDescription;
        z12 = z11;
        i13 = i11 & 8;
        if (i13 != 0) {
            i12 |= 3072;
        } else if ((i10 & 3072) == 0) {
            if ((i10 & 4096) == 0) {
                zC = c6994qI.O(buttonStyle3);
            } else {
                zC = c6994qI.C(buttonStyle3);
            }
            if (zC) {
                i14 = com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
            } else {
                i14 = 1024;
            }
            i12 |= i14;
        }
        if ((i11 & 16) != 0) {
            if ((i10 & 24576) == 0) {
                if (c6994qI.C(aVar)) {
                    i15 = com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                } else {
                    i15 = com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
                }
                i12 |= i15;
            }
            if ((i11 & 32) != 0) {
                i12 |= 196608;
            } else if ((i10 & 196608) == 0) {
                if (c6994qI.C(pVar)) {
                    i16 = 131072;
                } else {
                    i16 = com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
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
                p446w0.B buttonColors4 = buttonStyle3.getButtonColors(c6994qI, (i12 >> 9) & 14);
                f10 = 14;
                p003a0.g gVarA4 = p003a0.h.a(f10);
                if (z10) {
                    float f113 = 16;
                    t9 = new T0(f113, f10, f113, f10);
                } else {
                    float f114 = 6;
                    float f115 = 16;
                    t9 = new T0(f115, f114, f115, f114);
                }
                float f116 = 1;
                c6994q = c6994qI;
                boolean z17 = z12;
                L.a(aVar, C2062f1.a(C2062f1.e(C2062f1.t(O0.i.a.f14365a, 0.0f, BR.repeatActionAllowed, 1), 1.0f), f116, f116).d1(iVar), z17, gVarA4, buttonColors4, null, null, t9, null, H0.i.c(1187979079, true, new p308oi.q<InterfaceC2050b1, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt.LargeButton.4
                    @Override // p308oi.q
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2050b1 interfaceC2050b1, InterfaceC6988n interfaceC6988n2, Integer num) {
                        invoke(interfaceC2050b1, interfaceC6988n2, num.intValue());
                        return Unit.f62964a;
                    }

                    public final void invoke(InterfaceC2050b1 Button, InterfaceC6988n interfaceC6988n2, int i18) {
                        kotlin.jvm.internal.l.g(Button, "$this$Button");
                        if ((i18 & 17) == 16 && interfaceC6988n2.j()) {
                            interfaceC6988n2.I();
                            return;
                        }
                        O0.e.a aVar2 = O0.c.a.f14351n;
                        p308oi.p<InterfaceC6988n, Integer, Unit> pVar2 = pVar;
                        O0.i.a aVar3 = O0.i.a.f14365a;
                        C2103z c2103zA = C2099x.a(C2057e.f18733c, aVar2, interfaceC6988n2, 48);
                        int iHashCode = Long.hashCode(interfaceC6988n2.m());
                        J0 j0Q = interfaceC6988n2.q();
                        O0.i iVarC = O0.h.c(aVar3, interfaceC6988n2);
                        InterfaceC5563g.f66765I.getClass();
                        o1.E.a aVar4 = InterfaceC5563g.a.f66767b;
                        if (interfaceC6988n2.k() == null) {
                            K.g();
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
                        pVar2.invoke(interfaceC6988n2, 0);
                        interfaceC6988n2.u();
                    }
                }, c6994qI), c6994q, (14 & (i12 >> 12)) | 807075840 | (i12 & 896), 256);
                z13 = z17;
            } else {
                if (i17 != 0) {
                    z12 = true;
                }
                if (i13 != 0) {
                    buttonStyle3 = ButtonStyle.BezeledFilled.INSTANCE;
                }
                p446w0.B buttonColors5 = buttonStyle3.getButtonColors(c6994qI, (i12 >> 9) & 14);
                f10 = 14;
                p003a0.g gVarA5 = p003a0.h.a(f10);
                if (z10) {
                    float f117 = 16;
                    t9 = new T0(f117, f10, f117, f10);
                } else {
                    float f118 = 6;
                    float f119 = 16;
                    t9 = new T0(f119, f118, f119, f118);
                }
                float f1110 = 1;
                c6994q = c6994qI;
                boolean z18 = z12;
                L.a(aVar, C2062f1.a(C2062f1.e(C2062f1.t(O0.i.a.f14365a, 0.0f, BR.repeatActionAllowed, 1), 1.0f), f1110, f1110).d1(iVar), z18, gVarA5, buttonColors5, null, null, t9, null, H0.i.c(1187979079, true, new p308oi.q<InterfaceC2050b1, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt.LargeButton.4
                    @Override // p308oi.q
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2050b1 interfaceC2050b1, InterfaceC6988n interfaceC6988n2, Integer num) {
                        invoke(interfaceC2050b1, interfaceC6988n2, num.intValue());
                        return Unit.f62964a;
                    }

                    public final void invoke(InterfaceC2050b1 Button, InterfaceC6988n interfaceC6988n2, int i18) {
                        kotlin.jvm.internal.l.g(Button, "$this$Button");
                        if ((i18 & 17) == 16 && interfaceC6988n2.j()) {
                            interfaceC6988n2.I();
                            return;
                        }
                        O0.e.a aVar2 = O0.c.a.f14351n;
                        p308oi.p<InterfaceC6988n, Integer, Unit> pVar2 = pVar;
                        O0.i.a aVar3 = O0.i.a.f14365a;
                        C2103z c2103zA = C2099x.a(C2057e.f18733c, aVar2, interfaceC6988n2, 48);
                        int iHashCode = Long.hashCode(interfaceC6988n2.m());
                        J0 j0Q = interfaceC6988n2.q();
                        O0.i iVarC = O0.h.c(aVar3, interfaceC6988n2);
                        InterfaceC5563g.f66765I.getClass();
                        o1.E.a aVar4 = InterfaceC5563g.a.f66767b;
                        if (interfaceC6988n2.k() == null) {
                            K.g();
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
                        pVar2.invoke(interfaceC6988n2, 0);
                        interfaceC6988n2.u();
                    }
                }, c6994qI), c6994q, (14 & (i12 >> 12)) | 807075840 | (i12 & 896), 256);
                z13 = z18;
            }
            buttonStyle2 = buttonStyle3;
            s0A0 = c6994q.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p308oi.p() { // from class: com.apple.mediaservices.amsuikit.ui.components.x
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        int iIntValue = ((Integer) obj2).intValue();
                        int i18 = i10;
                        int i19 = i11;
                        return LargeButtonKt.LargeButton$lambda$3(z10, iVar, z13, buttonStyle2, aVar, pVar, i18, i19, (InterfaceC6988n) obj, iIntValue);
                    }
                };
            }
        }
        i12 |= 24576;
        if ((i11 & 32) != 0) {
            i12 |= 196608;
        } else if ((i10 & 196608) == 0) {
            if (c6994qI.C(pVar)) {
                i16 = 131072;
            } else {
                i16 = com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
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
            p446w0.B buttonColors6 = buttonStyle3.getButtonColors(c6994qI, (i12 >> 9) & 14);
            f10 = 14;
            p003a0.g gVarA6 = p003a0.h.a(f10);
            if (z10) {
                float f1111 = 16;
                t9 = new T0(f1111, f10, f1111, f10);
            } else {
                float f1112 = 6;
                float f1113 = 16;
                t9 = new T0(f1113, f1112, f1113, f1112);
            }
            float f1114 = 1;
            c6994q = c6994qI;
            boolean z19 = z12;
            L.a(aVar, C2062f1.a(C2062f1.e(C2062f1.t(O0.i.a.f14365a, 0.0f, BR.repeatActionAllowed, 1), 1.0f), f1114, f1114).d1(iVar), z19, gVarA6, buttonColors6, null, null, t9, null, H0.i.c(1187979079, true, new p308oi.q<InterfaceC2050b1, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt.LargeButton.4
                @Override // p308oi.q
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2050b1 interfaceC2050b1, InterfaceC6988n interfaceC6988n2, Integer num) {
                    invoke(interfaceC2050b1, interfaceC6988n2, num.intValue());
                    return Unit.f62964a;
                }

                public final void invoke(InterfaceC2050b1 Button, InterfaceC6988n interfaceC6988n2, int i18) {
                    kotlin.jvm.internal.l.g(Button, "$this$Button");
                    if ((i18 & 17) == 16 && interfaceC6988n2.j()) {
                        interfaceC6988n2.I();
                        return;
                    }
                    O0.e.a aVar2 = O0.c.a.f14351n;
                    p308oi.p<InterfaceC6988n, Integer, Unit> pVar2 = pVar;
                    O0.i.a aVar3 = O0.i.a.f14365a;
                    C2103z c2103zA = C2099x.a(C2057e.f18733c, aVar2, interfaceC6988n2, 48);
                    int iHashCode = Long.hashCode(interfaceC6988n2.m());
                    J0 j0Q = interfaceC6988n2.q();
                    O0.i iVarC = O0.h.c(aVar3, interfaceC6988n2);
                    InterfaceC5563g.f66765I.getClass();
                    o1.E.a aVar4 = InterfaceC5563g.a.f66767b;
                    if (interfaceC6988n2.k() == null) {
                        K.g();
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
                    pVar2.invoke(interfaceC6988n2, 0);
                    interfaceC6988n2.u();
                }
            }, c6994qI), c6994q, (14 & (i12 >> 12)) | 807075840 | (i12 & 896), 256);
            z13 = z19;
        } else {
            if (i17 != 0) {
                z12 = true;
            }
            if (i13 != 0) {
                buttonStyle3 = ButtonStyle.BezeledFilled.INSTANCE;
            }
            p446w0.B buttonColors7 = buttonStyle3.getButtonColors(c6994qI, (i12 >> 9) & 14);
            f10 = 14;
            p003a0.g gVarA7 = p003a0.h.a(f10);
            if (z10) {
                float f1115 = 16;
                t9 = new T0(f1115, f10, f1115, f10);
            } else {
                float f1116 = 6;
                float f1117 = 16;
                t9 = new T0(f1117, f1116, f1117, f1116);
            }
            float f1118 = 1;
            c6994q = c6994qI;
            boolean z110 = z12;
            L.a(aVar, C2062f1.a(C2062f1.e(C2062f1.t(O0.i.a.f14365a, 0.0f, BR.repeatActionAllowed, 1), 1.0f), f1118, f1118).d1(iVar), z110, gVarA7, buttonColors7, null, null, t9, null, H0.i.c(1187979079, true, new p308oi.q<InterfaceC2050b1, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt.LargeButton.4
                @Override // p308oi.q
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2050b1 interfaceC2050b1, InterfaceC6988n interfaceC6988n2, Integer num) {
                    invoke(interfaceC2050b1, interfaceC6988n2, num.intValue());
                    return Unit.f62964a;
                }

                public final void invoke(InterfaceC2050b1 Button, InterfaceC6988n interfaceC6988n2, int i18) {
                    kotlin.jvm.internal.l.g(Button, "$this$Button");
                    if ((i18 & 17) == 16 && interfaceC6988n2.j()) {
                        interfaceC6988n2.I();
                        return;
                    }
                    O0.e.a aVar2 = O0.c.a.f14351n;
                    p308oi.p<InterfaceC6988n, Integer, Unit> pVar2 = pVar;
                    O0.i.a aVar3 = O0.i.a.f14365a;
                    C2103z c2103zA = C2099x.a(C2057e.f18733c, aVar2, interfaceC6988n2, 48);
                    int iHashCode = Long.hashCode(interfaceC6988n2.m());
                    J0 j0Q = interfaceC6988n2.q();
                    O0.i iVarC = O0.h.c(aVar3, interfaceC6988n2);
                    InterfaceC5563g.f66765I.getClass();
                    o1.E.a aVar4 = InterfaceC5563g.a.f66767b;
                    if (interfaceC6988n2.k() == null) {
                        K.g();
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
                    pVar2.invoke(interfaceC6988n2, 0);
                    interfaceC6988n2.u();
                }
            }, c6994qI), c6994q, (14 & (i12 >> 12)) | 807075840 | (i12 & 896), 256);
            z13 = z110;
        }
        buttonStyle2 = buttonStyle3;
        s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: com.apple.mediaservices.amsuikit.ui.components.x
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    int i18 = i10;
                    int i19 = i11;
                    return LargeButtonKt.LargeButton$lambda$3(z10, iVar, z13, buttonStyle2, aVar, pVar, i18, i19, (InterfaceC6988n) obj, iIntValue);
                }
            };
        }
    }
}
