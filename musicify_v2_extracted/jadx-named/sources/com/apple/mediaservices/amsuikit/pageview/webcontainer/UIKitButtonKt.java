package com.apple.mediaservices.amsuikit.pageview.webcontainer;

import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.apple.mediaservices.amsuikit.p588ui.components.ButtonLoadingState;
import com.apple.mediaservices.amsuikit.p588ui.components.ButtonStyle;
import com.apple.mediaservices.amsuikit.p588ui.components.LargeButtonKt;
import com.google.android.exoplayer2.C16311C;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p151H0.C1853i;
import p294O0.InterfaceC4280i;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001aY\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0001¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitButton;", "uiKitButton", "LO0/i;", "modifier", "", "subline", "", "enabled", "Lcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle;", "buttonStyle", "Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;", "isLoading", "Lkotlin/Function0;", "", "onClick", "UIKitButtonControl", "(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitButton;LO0/i;Ljava/lang/String;ZLcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle;Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;Loi/a;Lz0/n;II)V", "AMSUIKit_release"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class UIKitButtonKt {
    /* JADX WARN: Code duplicated, block: B:100:0x010c  */
    /* JADX WARN: Code duplicated, block: B:103:0x0111  */
    /* JADX WARN: Code duplicated, block: B:104:0x0115  */
    /* JADX WARN: Code duplicated, block: B:108:0x0142  */
    /* JADX WARN: Code duplicated, block: B:110:? A[RETURN, SYNTHETIC] */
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
    /* JADX WARN: Code duplicated, block: B:61:0x00ab A[PHI: r14
      0x00ab: PHI (r14v15 int) = (r14v0 int), (r14v5 int), (r14v6 int) binds: [B:60:0x00a9, B:70:0x00c1, B:69:0x00be] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:62:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:65:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:69:0x00be  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:73:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:75:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:77:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:79:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:80:0x00da  */
    /* JADX WARN: Code duplicated, block: B:84:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:89:0x00f9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:90:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:91:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:93:0x0101  */
    /* JADX WARN: Code duplicated, block: B:94:0x0103  */
    /* JADX WARN: Code duplicated, block: B:97:0x0107  */
    /* JADX WARN: Code duplicated, block: B:98:0x0109  */
    public static final void UIKitButtonControl(final UIKitButton uiKitButton, InterfaceC4280i interfaceC4280i, String str, boolean z10, ButtonStyle buttonStyle, ButtonLoadingState buttonLoadingState, final InterfaceC21222a<Unit> onClick, InterfaceC25604n interfaceC25604n, final int i10, final int i11) {
        int i12;
        InterfaceC4280i interfaceC4280i2;
        int i13;
        String str2;
        int i14;
        int i15;
        boolean z11;
        int i16;
        int i17;
        boolean zMo31797C;
        int i18;
        int i19;
        int i20;
        int iOrdinal;
        int i21;
        int i22;
        final InterfaceC4280i interfaceC4280i3;
        final String str3;
        final boolean z12;
        final ButtonLoadingState buttonLoadingState2;
        C25613q c25613q;
        final InterfaceC4280i interfaceC4280i4;
        final String str4;
        final ButtonStyle buttonStyle2;
        final ButtonLoadingState buttonLoadingState3;
        final boolean z13;
        C25550S0 c25550s0M31919a0;
        ButtonStyle buttonStyle3 = buttonStyle;
        C19981l.m26525g(uiKitButton, "uiKitButton");
        C19981l.m26525g(onClick, "onClick");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-768397124);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (c25613qMo31819i.mo31797C(uiKitButton) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i23 = i11 & 2;
        if (i23 == 0) {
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
                    i20 = 196608;
                    if (i19 == 0) {
                        i12 |= i20;
                    } else if ((196608 & i10) == 0) {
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
                    i22 = i12;
                    if ((599187 & i22) == 599186 || !c25613qMo31819i.mo31820j()) {
                        if (i23 != 0) {
                            interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                        } else {
                            interfaceC4280i3 = interfaceC4280i2;
                        }
                        if (i13 != 0) {
                            str3 = null;
                        } else {
                            str3 = str2;
                        }
                        if (i15 != 0) {
                            z12 = true;
                        } else {
                            z12 = z11;
                        }
                        if (i17 != 0) {
                            buttonStyle3 = ButtonStyle.BezeledFilled.INSTANCE;
                        }
                        final ButtonStyle buttonStyle4 = buttonStyle3;
                        if (i19 != 0) {
                            buttonLoadingState2 = ButtonLoadingState.NotLoading;
                        } else {
                            buttonLoadingState2 = buttonLoadingState;
                        }
                        z11 = z12;
                        uiKitButton.RenderFrame(null, C1853i.m3073c(-1544522201, true, new InterfaceC21237p<InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitButtonKt.UIKitButtonControl.1
                            @Override // p803oi.InterfaceC21237p
                            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC25604n interfaceC25604n2, Integer num) {
                                invoke(interfaceC25604n2, num.intValue());
                                return Unit.f64582a;
                            }

                            public final void invoke(InterfaceC25604n interfaceC25604n2, int i24) {
                                if ((i24 & 3) == 2 && interfaceC25604n2.mo31820j()) {
                                    interfaceC25604n2.mo31803I();
                                } else {
                                    LargeButtonKt.LargeButton(uiKitButton.getTitle(), interfaceC4280i3, str3, z12, buttonStyle4, buttonLoadingState2, onClick, interfaceC25604n2, 0, 0);
                                    uiKitButton.RenderSubViews(interfaceC25604n2, 0);
                                }
                            }
                        }, c25613qMo31819i), c25613qMo31819i, ((i22 << 6) & 896) | 48, 1);
                        c25613q = c25613qMo31819i;
                        interfaceC4280i4 = interfaceC4280i3;
                        str4 = str3;
                        buttonStyle2 = buttonStyle4;
                        buttonLoadingState3 = buttonLoadingState2;
                    } else {
                        c25613qMo31819i.mo31803I();
                        buttonStyle2 = buttonStyle3;
                        interfaceC4280i4 = interfaceC4280i2;
                        str4 = str2;
                        c25613q = c25613qMo31819i;
                        buttonLoadingState3 = buttonLoadingState;
                    }
                    z13 = z11;
                    c25550s0M31919a0 = c25613q.m31919a0();
                    if (c25550s0M31919a0 != null) {
                        c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.q
                            @Override // p803oi.InterfaceC21237p
                            public final Object invoke(Object obj, Object obj2) {
                                int iIntValue = ((Integer) obj2).intValue();
                                UIKitButton uIKitButton = uiKitButton;
                                InterfaceC21222a interfaceC21222a = onClick;
                                int i24 = i10;
                                int i25 = i11;
                                return UIKitButtonKt.UIKitButtonControl$lambda$0(uIKitButton, interfaceC4280i4, str4, z13, buttonStyle2, buttonLoadingState3, interfaceC21222a, i24, i25, (InterfaceC25604n) obj, iIntValue);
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
                i20 = 196608;
                if (i19 == 0) {
                    i12 |= i20;
                } else if ((196608 & i10) == 0) {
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
                i22 = i12;
                if ((599187 & i22) == 599186) {
                    if (i23 != 0) {
                        interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                    } else {
                        interfaceC4280i3 = interfaceC4280i2;
                    }
                    if (i13 != 0) {
                        str3 = null;
                    } else {
                        str3 = str2;
                    }
                    if (i15 != 0) {
                        z12 = true;
                    } else {
                        z12 = z11;
                    }
                    if (i17 != 0) {
                        buttonStyle3 = ButtonStyle.BezeledFilled.INSTANCE;
                    }
                    final ButtonStyle buttonStyle5 = buttonStyle3;
                    if (i19 != 0) {
                        buttonLoadingState2 = ButtonLoadingState.NotLoading;
                    } else {
                        buttonLoadingState2 = buttonLoadingState;
                    }
                    z11 = z12;
                    uiKitButton.RenderFrame(null, C1853i.m3073c(-1544522201, true, new InterfaceC21237p<InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitButtonKt.UIKitButtonControl.1
                        @Override // p803oi.InterfaceC21237p
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC25604n interfaceC25604n2, Integer num) {
                            invoke(interfaceC25604n2, num.intValue());
                            return Unit.f64582a;
                        }

                        public final void invoke(InterfaceC25604n interfaceC25604n2, int i24) {
                            if ((i24 & 3) == 2 && interfaceC25604n2.mo31820j()) {
                                interfaceC25604n2.mo31803I();
                            } else {
                                LargeButtonKt.LargeButton(uiKitButton.getTitle(), interfaceC4280i3, str3, z12, buttonStyle5, buttonLoadingState2, onClick, interfaceC25604n2, 0, 0);
                                uiKitButton.RenderSubViews(interfaceC25604n2, 0);
                            }
                        }
                    }, c25613qMo31819i), c25613qMo31819i, ((i22 << 6) & 896) | 48, 1);
                    c25613q = c25613qMo31819i;
                    interfaceC4280i4 = interfaceC4280i3;
                    str4 = str3;
                    buttonStyle2 = buttonStyle5;
                    buttonLoadingState3 = buttonLoadingState2;
                } else {
                    if (i23 != 0) {
                        interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                    } else {
                        interfaceC4280i3 = interfaceC4280i2;
                    }
                    if (i13 != 0) {
                        str3 = null;
                    } else {
                        str3 = str2;
                    }
                    if (i15 != 0) {
                        z12 = true;
                    } else {
                        z12 = z11;
                    }
                    if (i17 != 0) {
                        buttonStyle3 = ButtonStyle.BezeledFilled.INSTANCE;
                    }
                    final ButtonStyle buttonStyle6 = buttonStyle3;
                    if (i19 != 0) {
                        buttonLoadingState2 = ButtonLoadingState.NotLoading;
                    } else {
                        buttonLoadingState2 = buttonLoadingState;
                    }
                    z11 = z12;
                    uiKitButton.RenderFrame(null, C1853i.m3073c(-1544522201, true, new InterfaceC21237p<InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitButtonKt.UIKitButtonControl.1
                        @Override // p803oi.InterfaceC21237p
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC25604n interfaceC25604n2, Integer num) {
                            invoke(interfaceC25604n2, num.intValue());
                            return Unit.f64582a;
                        }

                        public final void invoke(InterfaceC25604n interfaceC25604n2, int i24) {
                            if ((i24 & 3) == 2 && interfaceC25604n2.mo31820j()) {
                                interfaceC25604n2.mo31803I();
                            } else {
                                LargeButtonKt.LargeButton(uiKitButton.getTitle(), interfaceC4280i3, str3, z12, buttonStyle6, buttonLoadingState2, onClick, interfaceC25604n2, 0, 0);
                                uiKitButton.RenderSubViews(interfaceC25604n2, 0);
                            }
                        }
                    }, c25613qMo31819i), c25613qMo31819i, ((i22 << 6) & 896) | 48, 1);
                    c25613q = c25613qMo31819i;
                    interfaceC4280i4 = interfaceC4280i3;
                    str4 = str3;
                    buttonStyle2 = buttonStyle6;
                    buttonLoadingState3 = buttonLoadingState2;
                }
                z13 = z11;
                c25550s0M31919a0 = c25613q.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.q
                        @Override // p803oi.InterfaceC21237p
                        public final Object invoke(Object obj, Object obj2) {
                            int iIntValue = ((Integer) obj2).intValue();
                            UIKitButton uIKitButton = uiKitButton;
                            InterfaceC21222a interfaceC21222a = onClick;
                            int i24 = i10;
                            int i25 = i11;
                            return UIKitButtonKt.UIKitButtonControl$lambda$0(uIKitButton, interfaceC4280i4, str4, z13, buttonStyle2, buttonLoadingState3, interfaceC21222a, i24, i25, (InterfaceC25604n) obj, iIntValue);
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
                i20 = 196608;
                if (i19 == 0) {
                    i12 |= i20;
                } else if ((196608 & i10) == 0) {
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
                i22 = i12;
                if ((599187 & i22) == 599186) {
                    if (i23 != 0) {
                        interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                    } else {
                        interfaceC4280i3 = interfaceC4280i2;
                    }
                    if (i13 != 0) {
                        str3 = null;
                    } else {
                        str3 = str2;
                    }
                    if (i15 != 0) {
                        z12 = true;
                    } else {
                        z12 = z11;
                    }
                    if (i17 != 0) {
                        buttonStyle3 = ButtonStyle.BezeledFilled.INSTANCE;
                    }
                    final ButtonStyle buttonStyle7 = buttonStyle3;
                    if (i19 != 0) {
                        buttonLoadingState2 = ButtonLoadingState.NotLoading;
                    } else {
                        buttonLoadingState2 = buttonLoadingState;
                    }
                    z11 = z12;
                    uiKitButton.RenderFrame(null, C1853i.m3073c(-1544522201, true, new InterfaceC21237p<InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitButtonKt.UIKitButtonControl.1
                        @Override // p803oi.InterfaceC21237p
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC25604n interfaceC25604n2, Integer num) {
                            invoke(interfaceC25604n2, num.intValue());
                            return Unit.f64582a;
                        }

                        public final void invoke(InterfaceC25604n interfaceC25604n2, int i24) {
                            if ((i24 & 3) == 2 && interfaceC25604n2.mo31820j()) {
                                interfaceC25604n2.mo31803I();
                            } else {
                                LargeButtonKt.LargeButton(uiKitButton.getTitle(), interfaceC4280i3, str3, z12, buttonStyle7, buttonLoadingState2, onClick, interfaceC25604n2, 0, 0);
                                uiKitButton.RenderSubViews(interfaceC25604n2, 0);
                            }
                        }
                    }, c25613qMo31819i), c25613qMo31819i, ((i22 << 6) & 896) | 48, 1);
                    c25613q = c25613qMo31819i;
                    interfaceC4280i4 = interfaceC4280i3;
                    str4 = str3;
                    buttonStyle2 = buttonStyle7;
                    buttonLoadingState3 = buttonLoadingState2;
                } else {
                    if (i23 != 0) {
                        interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                    } else {
                        interfaceC4280i3 = interfaceC4280i2;
                    }
                    if (i13 != 0) {
                        str3 = null;
                    } else {
                        str3 = str2;
                    }
                    if (i15 != 0) {
                        z12 = true;
                    } else {
                        z12 = z11;
                    }
                    if (i17 != 0) {
                        buttonStyle3 = ButtonStyle.BezeledFilled.INSTANCE;
                    }
                    final ButtonStyle buttonStyle8 = buttonStyle3;
                    if (i19 != 0) {
                        buttonLoadingState2 = ButtonLoadingState.NotLoading;
                    } else {
                        buttonLoadingState2 = buttonLoadingState;
                    }
                    z11 = z12;
                    uiKitButton.RenderFrame(null, C1853i.m3073c(-1544522201, true, new InterfaceC21237p<InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitButtonKt.UIKitButtonControl.1
                        @Override // p803oi.InterfaceC21237p
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC25604n interfaceC25604n2, Integer num) {
                            invoke(interfaceC25604n2, num.intValue());
                            return Unit.f64582a;
                        }

                        public final void invoke(InterfaceC25604n interfaceC25604n2, int i24) {
                            if ((i24 & 3) == 2 && interfaceC25604n2.mo31820j()) {
                                interfaceC25604n2.mo31803I();
                            } else {
                                LargeButtonKt.LargeButton(uiKitButton.getTitle(), interfaceC4280i3, str3, z12, buttonStyle8, buttonLoadingState2, onClick, interfaceC25604n2, 0, 0);
                                uiKitButton.RenderSubViews(interfaceC25604n2, 0);
                            }
                        }
                    }, c25613qMo31819i), c25613qMo31819i, ((i22 << 6) & 896) | 48, 1);
                    c25613q = c25613qMo31819i;
                    interfaceC4280i4 = interfaceC4280i3;
                    str4 = str3;
                    buttonStyle2 = buttonStyle8;
                    buttonLoadingState3 = buttonLoadingState2;
                }
                z13 = z11;
                c25550s0M31919a0 = c25613q.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.q
                        @Override // p803oi.InterfaceC21237p
                        public final Object invoke(Object obj, Object obj2) {
                            int iIntValue = ((Integer) obj2).intValue();
                            UIKitButton uIKitButton = uiKitButton;
                            InterfaceC21222a interfaceC21222a = onClick;
                            int i24 = i10;
                            int i25 = i11;
                            return UIKitButtonKt.UIKitButtonControl$lambda$0(uIKitButton, interfaceC4280i4, str4, z13, buttonStyle2, buttonLoadingState3, interfaceC21222a, i24, i25, (InterfaceC25604n) obj, iIntValue);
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
            i20 = 196608;
            if (i19 == 0) {
                i12 |= i20;
            } else if ((196608 & i10) == 0) {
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
            i22 = i12;
            if ((599187 & i22) == 599186) {
                if (i23 != 0) {
                    interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                } else {
                    interfaceC4280i3 = interfaceC4280i2;
                }
                if (i13 != 0) {
                    str3 = null;
                } else {
                    str3 = str2;
                }
                if (i15 != 0) {
                    z12 = true;
                } else {
                    z12 = z11;
                }
                if (i17 != 0) {
                    buttonStyle3 = ButtonStyle.BezeledFilled.INSTANCE;
                }
                final ButtonStyle buttonStyle9 = buttonStyle3;
                if (i19 != 0) {
                    buttonLoadingState2 = ButtonLoadingState.NotLoading;
                } else {
                    buttonLoadingState2 = buttonLoadingState;
                }
                z11 = z12;
                uiKitButton.RenderFrame(null, C1853i.m3073c(-1544522201, true, new InterfaceC21237p<InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitButtonKt.UIKitButtonControl.1
                    @Override // p803oi.InterfaceC21237p
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC25604n interfaceC25604n2, Integer num) {
                        invoke(interfaceC25604n2, num.intValue());
                        return Unit.f64582a;
                    }

                    public final void invoke(InterfaceC25604n interfaceC25604n2, int i24) {
                        if ((i24 & 3) == 2 && interfaceC25604n2.mo31820j()) {
                            interfaceC25604n2.mo31803I();
                        } else {
                            LargeButtonKt.LargeButton(uiKitButton.getTitle(), interfaceC4280i3, str3, z12, buttonStyle9, buttonLoadingState2, onClick, interfaceC25604n2, 0, 0);
                            uiKitButton.RenderSubViews(interfaceC25604n2, 0);
                        }
                    }
                }, c25613qMo31819i), c25613qMo31819i, ((i22 << 6) & 896) | 48, 1);
                c25613q = c25613qMo31819i;
                interfaceC4280i4 = interfaceC4280i3;
                str4 = str3;
                buttonStyle2 = buttonStyle9;
                buttonLoadingState3 = buttonLoadingState2;
            } else {
                if (i23 != 0) {
                    interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                } else {
                    interfaceC4280i3 = interfaceC4280i2;
                }
                if (i13 != 0) {
                    str3 = null;
                } else {
                    str3 = str2;
                }
                if (i15 != 0) {
                    z12 = true;
                } else {
                    z12 = z11;
                }
                if (i17 != 0) {
                    buttonStyle3 = ButtonStyle.BezeledFilled.INSTANCE;
                }
                final ButtonStyle buttonStyle10 = buttonStyle3;
                if (i19 != 0) {
                    buttonLoadingState2 = ButtonLoadingState.NotLoading;
                } else {
                    buttonLoadingState2 = buttonLoadingState;
                }
                z11 = z12;
                uiKitButton.RenderFrame(null, C1853i.m3073c(-1544522201, true, new InterfaceC21237p<InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitButtonKt.UIKitButtonControl.1
                    @Override // p803oi.InterfaceC21237p
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC25604n interfaceC25604n2, Integer num) {
                        invoke(interfaceC25604n2, num.intValue());
                        return Unit.f64582a;
                    }

                    public final void invoke(InterfaceC25604n interfaceC25604n2, int i24) {
                        if ((i24 & 3) == 2 && interfaceC25604n2.mo31820j()) {
                            interfaceC25604n2.mo31803I();
                        } else {
                            LargeButtonKt.LargeButton(uiKitButton.getTitle(), interfaceC4280i3, str3, z12, buttonStyle10, buttonLoadingState2, onClick, interfaceC25604n2, 0, 0);
                            uiKitButton.RenderSubViews(interfaceC25604n2, 0);
                        }
                    }
                }, c25613qMo31819i), c25613qMo31819i, ((i22 << 6) & 896) | 48, 1);
                c25613q = c25613qMo31819i;
                interfaceC4280i4 = interfaceC4280i3;
                str4 = str3;
                buttonStyle2 = buttonStyle10;
                buttonLoadingState3 = buttonLoadingState2;
            }
            z13 = z11;
            c25550s0M31919a0 = c25613q.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.q
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        int iIntValue = ((Integer) obj2).intValue();
                        UIKitButton uIKitButton = uiKitButton;
                        InterfaceC21222a interfaceC21222a = onClick;
                        int i24 = i10;
                        int i25 = i11;
                        return UIKitButtonKt.UIKitButtonControl$lambda$0(uIKitButton, interfaceC4280i4, str4, z13, buttonStyle2, buttonLoadingState3, interfaceC21222a, i24, i25, (InterfaceC25604n) obj, iIntValue);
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
                i20 = 196608;
                if (i19 == 0) {
                    i12 |= i20;
                } else if ((196608 & i10) == 0) {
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
                i22 = i12;
                if ((599187 & i22) == 599186) {
                    if (i23 != 0) {
                        interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                    } else {
                        interfaceC4280i3 = interfaceC4280i2;
                    }
                    if (i13 != 0) {
                        str3 = null;
                    } else {
                        str3 = str2;
                    }
                    if (i15 != 0) {
                        z12 = true;
                    } else {
                        z12 = z11;
                    }
                    if (i17 != 0) {
                        buttonStyle3 = ButtonStyle.BezeledFilled.INSTANCE;
                    }
                    final ButtonStyle buttonStyle11 = buttonStyle3;
                    if (i19 != 0) {
                        buttonLoadingState2 = ButtonLoadingState.NotLoading;
                    } else {
                        buttonLoadingState2 = buttonLoadingState;
                    }
                    z11 = z12;
                    uiKitButton.RenderFrame(null, C1853i.m3073c(-1544522201, true, new InterfaceC21237p<InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitButtonKt.UIKitButtonControl.1
                        @Override // p803oi.InterfaceC21237p
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC25604n interfaceC25604n2, Integer num) {
                            invoke(interfaceC25604n2, num.intValue());
                            return Unit.f64582a;
                        }

                        public final void invoke(InterfaceC25604n interfaceC25604n2, int i24) {
                            if ((i24 & 3) == 2 && interfaceC25604n2.mo31820j()) {
                                interfaceC25604n2.mo31803I();
                            } else {
                                LargeButtonKt.LargeButton(uiKitButton.getTitle(), interfaceC4280i3, str3, z12, buttonStyle11, buttonLoadingState2, onClick, interfaceC25604n2, 0, 0);
                                uiKitButton.RenderSubViews(interfaceC25604n2, 0);
                            }
                        }
                    }, c25613qMo31819i), c25613qMo31819i, ((i22 << 6) & 896) | 48, 1);
                    c25613q = c25613qMo31819i;
                    interfaceC4280i4 = interfaceC4280i3;
                    str4 = str3;
                    buttonStyle2 = buttonStyle11;
                    buttonLoadingState3 = buttonLoadingState2;
                } else {
                    if (i23 != 0) {
                        interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                    } else {
                        interfaceC4280i3 = interfaceC4280i2;
                    }
                    if (i13 != 0) {
                        str3 = null;
                    } else {
                        str3 = str2;
                    }
                    if (i15 != 0) {
                        z12 = true;
                    } else {
                        z12 = z11;
                    }
                    if (i17 != 0) {
                        buttonStyle3 = ButtonStyle.BezeledFilled.INSTANCE;
                    }
                    final ButtonStyle buttonStyle12 = buttonStyle3;
                    if (i19 != 0) {
                        buttonLoadingState2 = ButtonLoadingState.NotLoading;
                    } else {
                        buttonLoadingState2 = buttonLoadingState;
                    }
                    z11 = z12;
                    uiKitButton.RenderFrame(null, C1853i.m3073c(-1544522201, true, new InterfaceC21237p<InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitButtonKt.UIKitButtonControl.1
                        @Override // p803oi.InterfaceC21237p
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC25604n interfaceC25604n2, Integer num) {
                            invoke(interfaceC25604n2, num.intValue());
                            return Unit.f64582a;
                        }

                        public final void invoke(InterfaceC25604n interfaceC25604n2, int i24) {
                            if ((i24 & 3) == 2 && interfaceC25604n2.mo31820j()) {
                                interfaceC25604n2.mo31803I();
                            } else {
                                LargeButtonKt.LargeButton(uiKitButton.getTitle(), interfaceC4280i3, str3, z12, buttonStyle12, buttonLoadingState2, onClick, interfaceC25604n2, 0, 0);
                                uiKitButton.RenderSubViews(interfaceC25604n2, 0);
                            }
                        }
                    }, c25613qMo31819i), c25613qMo31819i, ((i22 << 6) & 896) | 48, 1);
                    c25613q = c25613qMo31819i;
                    interfaceC4280i4 = interfaceC4280i3;
                    str4 = str3;
                    buttonStyle2 = buttonStyle12;
                    buttonLoadingState3 = buttonLoadingState2;
                }
                z13 = z11;
                c25550s0M31919a0 = c25613q.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.q
                        @Override // p803oi.InterfaceC21237p
                        public final Object invoke(Object obj, Object obj2) {
                            int iIntValue = ((Integer) obj2).intValue();
                            UIKitButton uIKitButton = uiKitButton;
                            InterfaceC21222a interfaceC21222a = onClick;
                            int i24 = i10;
                            int i25 = i11;
                            return UIKitButtonKt.UIKitButtonControl$lambda$0(uIKitButton, interfaceC4280i4, str4, z13, buttonStyle2, buttonLoadingState3, interfaceC21222a, i24, i25, (InterfaceC25604n) obj, iIntValue);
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
            i20 = 196608;
            if (i19 == 0) {
                i12 |= i20;
            } else if ((196608 & i10) == 0) {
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
            i22 = i12;
            if ((599187 & i22) == 599186) {
                if (i23 != 0) {
                    interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                } else {
                    interfaceC4280i3 = interfaceC4280i2;
                }
                if (i13 != 0) {
                    str3 = null;
                } else {
                    str3 = str2;
                }
                if (i15 != 0) {
                    z12 = true;
                } else {
                    z12 = z11;
                }
                if (i17 != 0) {
                    buttonStyle3 = ButtonStyle.BezeledFilled.INSTANCE;
                }
                final ButtonStyle buttonStyle13 = buttonStyle3;
                if (i19 != 0) {
                    buttonLoadingState2 = ButtonLoadingState.NotLoading;
                } else {
                    buttonLoadingState2 = buttonLoadingState;
                }
                z11 = z12;
                uiKitButton.RenderFrame(null, C1853i.m3073c(-1544522201, true, new InterfaceC21237p<InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitButtonKt.UIKitButtonControl.1
                    @Override // p803oi.InterfaceC21237p
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC25604n interfaceC25604n2, Integer num) {
                        invoke(interfaceC25604n2, num.intValue());
                        return Unit.f64582a;
                    }

                    public final void invoke(InterfaceC25604n interfaceC25604n2, int i24) {
                        if ((i24 & 3) == 2 && interfaceC25604n2.mo31820j()) {
                            interfaceC25604n2.mo31803I();
                        } else {
                            LargeButtonKt.LargeButton(uiKitButton.getTitle(), interfaceC4280i3, str3, z12, buttonStyle13, buttonLoadingState2, onClick, interfaceC25604n2, 0, 0);
                            uiKitButton.RenderSubViews(interfaceC25604n2, 0);
                        }
                    }
                }, c25613qMo31819i), c25613qMo31819i, ((i22 << 6) & 896) | 48, 1);
                c25613q = c25613qMo31819i;
                interfaceC4280i4 = interfaceC4280i3;
                str4 = str3;
                buttonStyle2 = buttonStyle13;
                buttonLoadingState3 = buttonLoadingState2;
            } else {
                if (i23 != 0) {
                    interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                } else {
                    interfaceC4280i3 = interfaceC4280i2;
                }
                if (i13 != 0) {
                    str3 = null;
                } else {
                    str3 = str2;
                }
                if (i15 != 0) {
                    z12 = true;
                } else {
                    z12 = z11;
                }
                if (i17 != 0) {
                    buttonStyle3 = ButtonStyle.BezeledFilled.INSTANCE;
                }
                final ButtonStyle buttonStyle14 = buttonStyle3;
                if (i19 != 0) {
                    buttonLoadingState2 = ButtonLoadingState.NotLoading;
                } else {
                    buttonLoadingState2 = buttonLoadingState;
                }
                z11 = z12;
                uiKitButton.RenderFrame(null, C1853i.m3073c(-1544522201, true, new InterfaceC21237p<InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitButtonKt.UIKitButtonControl.1
                    @Override // p803oi.InterfaceC21237p
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC25604n interfaceC25604n2, Integer num) {
                        invoke(interfaceC25604n2, num.intValue());
                        return Unit.f64582a;
                    }

                    public final void invoke(InterfaceC25604n interfaceC25604n2, int i24) {
                        if ((i24 & 3) == 2 && interfaceC25604n2.mo31820j()) {
                            interfaceC25604n2.mo31803I();
                        } else {
                            LargeButtonKt.LargeButton(uiKitButton.getTitle(), interfaceC4280i3, str3, z12, buttonStyle14, buttonLoadingState2, onClick, interfaceC25604n2, 0, 0);
                            uiKitButton.RenderSubViews(interfaceC25604n2, 0);
                        }
                    }
                }, c25613qMo31819i), c25613qMo31819i, ((i22 << 6) & 896) | 48, 1);
                c25613q = c25613qMo31819i;
                interfaceC4280i4 = interfaceC4280i3;
                str4 = str3;
                buttonStyle2 = buttonStyle14;
                buttonLoadingState3 = buttonLoadingState2;
            }
            z13 = z11;
            c25550s0M31919a0 = c25613q.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.q
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        int iIntValue = ((Integer) obj2).intValue();
                        UIKitButton uIKitButton = uiKitButton;
                        InterfaceC21222a interfaceC21222a = onClick;
                        int i24 = i10;
                        int i25 = i11;
                        return UIKitButtonKt.UIKitButtonControl$lambda$0(uIKitButton, interfaceC4280i4, str4, z13, buttonStyle2, buttonLoadingState3, interfaceC21222a, i24, i25, (InterfaceC25604n) obj, iIntValue);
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
            i20 = 196608;
            if (i19 == 0) {
                i12 |= i20;
            } else if ((196608 & i10) == 0) {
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
            i22 = i12;
            if ((599187 & i22) == 599186) {
                if (i23 != 0) {
                    interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                } else {
                    interfaceC4280i3 = interfaceC4280i2;
                }
                if (i13 != 0) {
                    str3 = null;
                } else {
                    str3 = str2;
                }
                if (i15 != 0) {
                    z12 = true;
                } else {
                    z12 = z11;
                }
                if (i17 != 0) {
                    buttonStyle3 = ButtonStyle.BezeledFilled.INSTANCE;
                }
                final ButtonStyle buttonStyle15 = buttonStyle3;
                if (i19 != 0) {
                    buttonLoadingState2 = ButtonLoadingState.NotLoading;
                } else {
                    buttonLoadingState2 = buttonLoadingState;
                }
                z11 = z12;
                uiKitButton.RenderFrame(null, C1853i.m3073c(-1544522201, true, new InterfaceC21237p<InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitButtonKt.UIKitButtonControl.1
                    @Override // p803oi.InterfaceC21237p
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC25604n interfaceC25604n2, Integer num) {
                        invoke(interfaceC25604n2, num.intValue());
                        return Unit.f64582a;
                    }

                    public final void invoke(InterfaceC25604n interfaceC25604n2, int i24) {
                        if ((i24 & 3) == 2 && interfaceC25604n2.mo31820j()) {
                            interfaceC25604n2.mo31803I();
                        } else {
                            LargeButtonKt.LargeButton(uiKitButton.getTitle(), interfaceC4280i3, str3, z12, buttonStyle15, buttonLoadingState2, onClick, interfaceC25604n2, 0, 0);
                            uiKitButton.RenderSubViews(interfaceC25604n2, 0);
                        }
                    }
                }, c25613qMo31819i), c25613qMo31819i, ((i22 << 6) & 896) | 48, 1);
                c25613q = c25613qMo31819i;
                interfaceC4280i4 = interfaceC4280i3;
                str4 = str3;
                buttonStyle2 = buttonStyle15;
                buttonLoadingState3 = buttonLoadingState2;
            } else {
                if (i23 != 0) {
                    interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                } else {
                    interfaceC4280i3 = interfaceC4280i2;
                }
                if (i13 != 0) {
                    str3 = null;
                } else {
                    str3 = str2;
                }
                if (i15 != 0) {
                    z12 = true;
                } else {
                    z12 = z11;
                }
                if (i17 != 0) {
                    buttonStyle3 = ButtonStyle.BezeledFilled.INSTANCE;
                }
                final ButtonStyle buttonStyle16 = buttonStyle3;
                if (i19 != 0) {
                    buttonLoadingState2 = ButtonLoadingState.NotLoading;
                } else {
                    buttonLoadingState2 = buttonLoadingState;
                }
                z11 = z12;
                uiKitButton.RenderFrame(null, C1853i.m3073c(-1544522201, true, new InterfaceC21237p<InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitButtonKt.UIKitButtonControl.1
                    @Override // p803oi.InterfaceC21237p
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC25604n interfaceC25604n2, Integer num) {
                        invoke(interfaceC25604n2, num.intValue());
                        return Unit.f64582a;
                    }

                    public final void invoke(InterfaceC25604n interfaceC25604n2, int i24) {
                        if ((i24 & 3) == 2 && interfaceC25604n2.mo31820j()) {
                            interfaceC25604n2.mo31803I();
                        } else {
                            LargeButtonKt.LargeButton(uiKitButton.getTitle(), interfaceC4280i3, str3, z12, buttonStyle16, buttonLoadingState2, onClick, interfaceC25604n2, 0, 0);
                            uiKitButton.RenderSubViews(interfaceC25604n2, 0);
                        }
                    }
                }, c25613qMo31819i), c25613qMo31819i, ((i22 << 6) & 896) | 48, 1);
                c25613q = c25613qMo31819i;
                interfaceC4280i4 = interfaceC4280i3;
                str4 = str3;
                buttonStyle2 = buttonStyle16;
                buttonLoadingState3 = buttonLoadingState2;
            }
            z13 = z11;
            c25550s0M31919a0 = c25613q.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.q
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        int iIntValue = ((Integer) obj2).intValue();
                        UIKitButton uIKitButton = uiKitButton;
                        InterfaceC21222a interfaceC21222a = onClick;
                        int i24 = i10;
                        int i25 = i11;
                        return UIKitButtonKt.UIKitButtonControl$lambda$0(uIKitButton, interfaceC4280i4, str4, z13, buttonStyle2, buttonLoadingState3, interfaceC21222a, i24, i25, (InterfaceC25604n) obj, iIntValue);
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
        i20 = 196608;
        if (i19 == 0) {
            i12 |= i20;
        } else if ((196608 & i10) == 0) {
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
        i22 = i12;
        if ((599187 & i22) == 599186) {
            if (i23 != 0) {
                interfaceC4280i3 = InterfaceC4280i.a.f14547a;
            } else {
                interfaceC4280i3 = interfaceC4280i2;
            }
            if (i13 != 0) {
                str3 = null;
            } else {
                str3 = str2;
            }
            if (i15 != 0) {
                z12 = true;
            } else {
                z12 = z11;
            }
            if (i17 != 0) {
                buttonStyle3 = ButtonStyle.BezeledFilled.INSTANCE;
            }
            final ButtonStyle buttonStyle17 = buttonStyle3;
            if (i19 != 0) {
                buttonLoadingState2 = ButtonLoadingState.NotLoading;
            } else {
                buttonLoadingState2 = buttonLoadingState;
            }
            z11 = z12;
            uiKitButton.RenderFrame(null, C1853i.m3073c(-1544522201, true, new InterfaceC21237p<InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitButtonKt.UIKitButtonControl.1
                @Override // p803oi.InterfaceC21237p
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC25604n interfaceC25604n2, Integer num) {
                    invoke(interfaceC25604n2, num.intValue());
                    return Unit.f64582a;
                }

                public final void invoke(InterfaceC25604n interfaceC25604n2, int i24) {
                    if ((i24 & 3) == 2 && interfaceC25604n2.mo31820j()) {
                        interfaceC25604n2.mo31803I();
                    } else {
                        LargeButtonKt.LargeButton(uiKitButton.getTitle(), interfaceC4280i3, str3, z12, buttonStyle17, buttonLoadingState2, onClick, interfaceC25604n2, 0, 0);
                        uiKitButton.RenderSubViews(interfaceC25604n2, 0);
                    }
                }
            }, c25613qMo31819i), c25613qMo31819i, ((i22 << 6) & 896) | 48, 1);
            c25613q = c25613qMo31819i;
            interfaceC4280i4 = interfaceC4280i3;
            str4 = str3;
            buttonStyle2 = buttonStyle17;
            buttonLoadingState3 = buttonLoadingState2;
        } else {
            if (i23 != 0) {
                interfaceC4280i3 = InterfaceC4280i.a.f14547a;
            } else {
                interfaceC4280i3 = interfaceC4280i2;
            }
            if (i13 != 0) {
                str3 = null;
            } else {
                str3 = str2;
            }
            if (i15 != 0) {
                z12 = true;
            } else {
                z12 = z11;
            }
            if (i17 != 0) {
                buttonStyle3 = ButtonStyle.BezeledFilled.INSTANCE;
            }
            final ButtonStyle buttonStyle18 = buttonStyle3;
            if (i19 != 0) {
                buttonLoadingState2 = ButtonLoadingState.NotLoading;
            } else {
                buttonLoadingState2 = buttonLoadingState;
            }
            z11 = z12;
            uiKitButton.RenderFrame(null, C1853i.m3073c(-1544522201, true, new InterfaceC21237p<InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitButtonKt.UIKitButtonControl.1
                @Override // p803oi.InterfaceC21237p
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC25604n interfaceC25604n2, Integer num) {
                    invoke(interfaceC25604n2, num.intValue());
                    return Unit.f64582a;
                }

                public final void invoke(InterfaceC25604n interfaceC25604n2, int i24) {
                    if ((i24 & 3) == 2 && interfaceC25604n2.mo31820j()) {
                        interfaceC25604n2.mo31803I();
                    } else {
                        LargeButtonKt.LargeButton(uiKitButton.getTitle(), interfaceC4280i3, str3, z12, buttonStyle18, buttonLoadingState2, onClick, interfaceC25604n2, 0, 0);
                        uiKitButton.RenderSubViews(interfaceC25604n2, 0);
                    }
                }
            }, c25613qMo31819i), c25613qMo31819i, ((i22 << 6) & 896) | 48, 1);
            c25613q = c25613qMo31819i;
            interfaceC4280i4 = interfaceC4280i3;
            str4 = str3;
            buttonStyle2 = buttonStyle18;
            buttonLoadingState3 = buttonLoadingState2;
        }
        z13 = z11;
        c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.q
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    UIKitButton uIKitButton = uiKitButton;
                    InterfaceC21222a interfaceC21222a = onClick;
                    int i24 = i10;
                    int i25 = i11;
                    return UIKitButtonKt.UIKitButtonControl$lambda$0(uIKitButton, interfaceC4280i4, str4, z13, buttonStyle2, buttonLoadingState3, interfaceC21222a, i24, i25, (InterfaceC25604n) obj, iIntValue);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UIKitButtonControl$lambda$0(UIKitButton uIKitButton, InterfaceC4280i interfaceC4280i, String str, boolean z10, ButtonStyle buttonStyle, ButtonLoadingState buttonLoadingState, InterfaceC21222a interfaceC21222a, int i10, int i11, InterfaceC25604n interfaceC25604n, int i12) {
        UIKitButtonControl(uIKitButton, interfaceC4280i, str, z10, buttonStyle, buttonLoadingState, interfaceC21222a, interfaceC25604n, C13017o.m16738m(i10 | 1), i11);
        return Unit.f64582a;
    }
}
