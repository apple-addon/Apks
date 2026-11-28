package com.apple.mediaservices.amsuikit.p588ui.theme;

import android.content.res.Configuration;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.library.fragments.C12749g;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.playback.model.GetTracksResponseConstants;
import com.google.android.exoplayer2.C16311C;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p025B3.C0236h;
import p135G5.C1552h;
import p234L0.C3420m;
import p234L0.C3423p;
import p252M.C3564b;
import p803oi.InterfaceC21237p;
import p984z0.AbstractC25543O0;
import p984z0.C25519E1;
import p984z0.C25520F;
import p984z0.C25545P0;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000B\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\u001ac\u0010\u0010\u001a\u00020\u000e2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0001\u0010\u0012\"\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015\"\u001d\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00030\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u001d\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00168\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u001c\u0010\u001a\"\u001d\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00070\u00168\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0018\u001a\u0004\b\u001e\u0010\u001a\"\u001d\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\t0\u00168\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0018\u001a\u0004\b \u0010\u001a\"\u001d\u0010!\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00168\u0006¢\u0006\f\n\u0004\b!\u0010\u0018\u001a\u0004\b\"\u0010\u001a¨\u0006#"}, m26487d2 = {"", "isTablet", "darkTheme", "Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitModalBottomSheetTheme;", "modalBottomSheetTheme", "Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitConstants;", "constants", "Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;", "colorScheme", "Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTypography;", "typography", "Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitWebContainerTheme;", "webContainerTheme", "Lkotlin/Function0;", "", GetTracksResponseConstants.RESPONSE_KEY_CONTENT, "AMSUIKitTheme", "(ZZLcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitModalBottomSheetTheme;Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitConstants;Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTypography;Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitWebContainerTheme;Loi/p;Lz0/n;II)V", "(Lz0/n;I)Z", "", "TABLET_WIDTH_THRESHOLD", "I", "Lz0/O0;", "LocalAMSUIKitModalBottomSheetTheme", "Lz0/O0;", "getLocalAMSUIKitModalBottomSheetTheme", "()Lz0/O0;", "LocalAMSUIKitConstants", "getLocalAMSUIKitConstants", "LocalAMSUIKitColorScheme", "getLocalAMSUIKitColorScheme", "LocalAMSUIKitTypograpy", "getLocalAMSUIKitTypograpy", "LocalAMSUIWebContainerTheme", "getLocalAMSUIWebContainerTheme", "AMSUIKit_release"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class AMSUIKitThemeKt {
    private static final int TABLET_WIDTH_THRESHOLD = 728;
    private static final AbstractC25543O0<AMSUIKitModalBottomSheetTheme> LocalAMSUIKitModalBottomSheetTheme = new C25519E1(new C1552h(5));
    private static final AbstractC25543O0<AMSUIKitConstants> LocalAMSUIKitConstants = new C25519E1(new C3564b(3));
    private static final AbstractC25543O0<AMSUiKitColorScheme> LocalAMSUIKitColorScheme = new C25519E1(new C12749g(1));
    private static final AbstractC25543O0<AMSUIKitTypography> LocalAMSUIKitTypograpy = new C25519E1(new C3420m(2));
    private static final AbstractC25543O0<AMSUIKitWebContainerTheme> LocalAMSUIWebContainerTheme = new C25519E1(new C3423p(4));

    /* JADX WARN: Code duplicated, block: B:120:0x0140  */
    /* JADX WARN: Code duplicated, block: B:122:0x0147  */
    /* JADX WARN: Code duplicated, block: B:125:0x0151  */
    /* JADX WARN: Code duplicated, block: B:128:0x015b  */
    /* JADX WARN: Code duplicated, block: B:131:0x016c  */
    /* JADX WARN: Code duplicated, block: B:133:0x017a  */
    /* JADX WARN: Code duplicated, block: B:136:0x0181  */
    /* JADX WARN: Code duplicated, block: B:139:0x0197  */
    /* JADX WARN: Code duplicated, block: B:140:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:142:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:147:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:149:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:81:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:82:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:84:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:86:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:87:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:96:0x0104  */
    /* JADX WARN: Code duplicated, block: B:98:0x0111  */
    public static final void AMSUIKitTheme(boolean z10, boolean z11, AMSUIKitModalBottomSheetTheme aMSUIKitModalBottomSheetTheme, AMSUIKitConstants aMSUIKitConstants, AMSUiKitColorScheme aMSUiKitColorScheme, AMSUIKitTypography aMSUIKitTypography, AMSUIKitWebContainerTheme aMSUIKitWebContainerTheme, final InterfaceC21237p<? super InterfaceC25604n, ? super Integer, Unit> content, InterfaceC25604n interfaceC25604n, final int i10, final int i11) {
        boolean zIsTablet;
        int i12;
        final boolean zM492m;
        final AMSUIKitModalBottomSheetTheme aMSUIKitModalBottomSheetThemeM32744default;
        AMSUIKitConstants aMSUIKitConstants2;
        AMSUiKitColorScheme aMSUiKitColorScheme2;
        AMSUIKitTypography aMSUIKitTypographyDefault$default;
        AMSUIKitWebContainerTheme aMSUIKitWebContainerTheme2;
        int i13;
        int i14;
        AMSUIKitModalBottomSheetTheme aMSUIKitModalBottomSheetTheme2;
        AMSUIKitConstants aMSUIKitConstantsM32743default;
        int i15;
        C19976g c19976g;
        final boolean z12;
        final AMSUIKitConstants aMSUIKitConstants3;
        final AMSUiKitColorScheme aMSUiKitColorScheme3;
        final AMSUIKitTypography aMSUIKitTypography2;
        final AMSUIKitWebContainerTheme aMSUIKitWebContainerTheme3;
        C25550S0 c25550s0M31919a0;
        int i16;
        int i17;
        C19981l.m26525g(content, "content");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1788061075);
        if ((i10 & 6) == 0) {
            if ((i11 & 1) == 0) {
                zIsTablet = z10;
                int i18 = c25613qMo31819i.mo31813c(zIsTablet) ? 4 : 2;
                i12 = i18 | i10;
            } else {
                zIsTablet = z10;
            }
            i12 = i18 | i10;
        } else {
            zIsTablet = z10;
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            if ((i11 & 2) == 0) {
                zM492m = z11;
                int i19 = c25613qMo31819i.mo31813c(zM492m) ? 32 : 16;
                i12 |= i19;
            } else {
                zM492m = z11;
            }
            i12 |= i19;
        } else {
            zM492m = z11;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            if ((i11 & 4) == 0) {
                aMSUIKitModalBottomSheetThemeM32744default = aMSUIKitModalBottomSheetTheme;
                int i20 = c25613qMo31819i.mo31809O(aMSUIKitModalBottomSheetThemeM32744default) ? 256 : 128;
                i12 |= i20;
            } else {
                aMSUIKitModalBottomSheetThemeM32744default = aMSUIKitModalBottomSheetTheme;
            }
            i12 |= i20;
        } else {
            aMSUIKitModalBottomSheetThemeM32744default = aMSUIKitModalBottomSheetTheme;
        }
        if ((i10 & 3072) == 0) {
            if ((i11 & 8) == 0) {
                aMSUIKitConstants2 = aMSUIKitConstants;
                int i21 = c25613qMo31819i.mo31809O(aMSUIKitConstants2) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
                i12 |= i21;
            } else {
                aMSUIKitConstants2 = aMSUIKitConstants;
            }
            i12 |= i21;
        } else {
            aMSUIKitConstants2 = aMSUIKitConstants;
        }
        if ((i10 & 24576) == 0) {
            if ((i11 & 16) == 0) {
                aMSUiKitColorScheme2 = aMSUiKitColorScheme;
                if (c25613qMo31819i.mo31809O(aMSUiKitColorScheme2)) {
                    i17 = C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                }
                i12 |= i17;
            } else {
                aMSUiKitColorScheme2 = aMSUiKitColorScheme;
            }
            i17 = C16311C.ROLE_FLAG_EASY_TO_READ;
            i12 |= i17;
        } else {
            aMSUiKitColorScheme2 = aMSUiKitColorScheme;
        }
        if ((196608 & i10) == 0) {
            if ((i11 & 32) == 0) {
                aMSUIKitTypographyDefault$default = aMSUIKitTypography;
                if (c25613qMo31819i.mo31809O(aMSUIKitTypographyDefault$default)) {
                    i16 = 131072;
                }
                i12 |= i16;
            } else {
                aMSUIKitTypographyDefault$default = aMSUIKitTypography;
            }
            i16 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
            i12 |= i16;
        } else {
            aMSUIKitTypographyDefault$default = aMSUIKitTypography;
        }
        int i22 = i11 & 64;
        if (i22 == 0) {
            if ((1572864 & i10) == 0) {
                aMSUIKitWebContainerTheme2 = aMSUIKitWebContainerTheme;
                i12 |= c25613qMo31819i.mo31809O(aMSUIKitWebContainerTheme2) ? 1048576 : 524288;
            }
            if ((i11 & 128) != 0) {
                i12 |= 12582912;
            } else if ((i10 & 12582912) == 0) {
                if (c25613qMo31819i.mo31797C(content)) {
                    i13 = 8388608;
                } else {
                    i13 = 4194304;
                }
                i12 |= i13;
            }
            if ((4793491 & i12) == 4793490 || !c25613qMo31819i.mo31820j()) {
                c25613qMo31819i.m31941z0();
                if ((i10 & 1) != 0 || c25613qMo31819i.m31925g0()) {
                    i14 = 0;
                    if ((i11 & 1) != 0) {
                        zIsTablet = isTablet(c25613qMo31819i, 0);
                        i12 &= -15;
                    }
                    if ((i11 & 2) != 0) {
                        zM492m = C0236h.m492m(c25613qMo31819i);
                        i12 &= -113;
                    }
                    if ((i11 & 4) != 0) {
                        aMSUIKitModalBottomSheetThemeM32744default = AMSUIKitModalBottomSheetTheme.INSTANCE.m32744default(zIsTablet, c25613qMo31819i, (i12 & 14) | 48);
                        i12 &= -897;
                    }
                    aMSUIKitModalBottomSheetTheme2 = aMSUIKitModalBottomSheetThemeM32744default;
                    if ((i11 & 8) != 0) {
                        i12 &= -7169;
                        aMSUIKitConstantsM32743default = AMSUIKitConstants.INSTANCE.m32743default(c25613qMo31819i, 6);
                    } else {
                        aMSUIKitConstantsM32743default = aMSUIKitConstants2;
                    }
                    i15 = i12;
                    if ((i11 & 16) != 0) {
                        AMSUiKitColorScheme aMSUiKitColorSchemeM32765default = AMSUiKitColorScheme.INSTANCE.m32765default(zM492m, null, c25613qMo31819i, ((i15 >> 3) & 14) | C13449BR.showDescription, 2);
                        i15 &= -57345;
                        aMSUiKitColorScheme2 = aMSUiKitColorSchemeM32765default;
                    }
                    c19976g = null;
                    if ((i11 & 32) != 0) {
                        aMSUIKitTypographyDefault$default = AMSUIKitTypography.Companion.default$default(AMSUIKitTypography.INSTANCE, null, 1, null);
                        i12 = i15 & (-458753);
                    } else {
                        i12 = i15;
                    }
                    if (i22 != 0) {
                        aMSUIKitWebContainerTheme2 = new AMSUIKitWebContainerTheme(i14, i14, 3, c19976g);
                    }
                    aMSUIKitConstants2 = aMSUIKitConstantsM32743default;
                } else {
                    c25613qMo31819i.mo31803I();
                    if ((i11 & 1) != 0) {
                        i12 &= -15;
                    }
                    if ((i11 & 2) != 0) {
                        i12 &= -113;
                    }
                    if ((i11 & 4) != 0) {
                        i12 &= -897;
                    }
                    if ((i11 & 8) != 0) {
                        i12 &= -7169;
                    }
                    if ((i11 & 16) != 0) {
                        i12 &= -57345;
                    }
                    if ((i11 & 32) != 0) {
                        i12 &= -458753;
                    }
                    aMSUIKitModalBottomSheetTheme2 = aMSUIKitModalBottomSheetThemeM32744default;
                }
                c25613qMo31819i.m31918Z();
                C25520F.m31682b(new C25545P0[]{LocalAMSUIKitModalBottomSheetTheme.mo31680b(aMSUIKitModalBottomSheetTheme2), LocalAMSUIKitConstants.mo31680b(aMSUIKitConstants2), LocalAMSUIKitColorScheme.mo31680b(aMSUiKitColorScheme2), LocalAMSUIKitTypograpy.mo31680b(aMSUIKitTypographyDefault$default), LocalAMSUIWebContainerTheme.mo31680b(aMSUIKitWebContainerTheme2)}, content, c25613qMo31819i, ((i12 >> 18) & 112) | 8);
                z12 = zIsTablet;
                aMSUIKitModalBottomSheetThemeM32744default = aMSUIKitModalBottomSheetTheme2;
            } else {
                c25613qMo31819i.mo31803I();
                z12 = zIsTablet;
            }
            aMSUIKitConstants3 = aMSUIKitConstants2;
            aMSUiKitColorScheme3 = aMSUiKitColorScheme2;
            aMSUIKitTypography2 = aMSUIKitTypographyDefault$default;
            aMSUIKitWebContainerTheme3 = aMSUIKitWebContainerTheme2;
            c25550s0M31919a0 = c25613qMo31819i.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.ui.theme.a
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        int iIntValue = ((Integer) obj2).intValue();
                        InterfaceC21237p interfaceC21237p = content;
                        int i23 = i10;
                        int i24 = i11;
                        return AMSUIKitThemeKt.AMSUIKitTheme$lambda$5(z12, zM492m, aMSUIKitModalBottomSheetThemeM32744default, aMSUIKitConstants3, aMSUiKitColorScheme3, aMSUIKitTypography2, aMSUIKitWebContainerTheme3, interfaceC21237p, i23, i24, (InterfaceC25604n) obj, iIntValue);
                    }
                };
            }
        }
        i12 |= 1572864;
        aMSUIKitWebContainerTheme2 = aMSUIKitWebContainerTheme;
        if ((i11 & 128) != 0) {
            i12 |= 12582912;
        } else if ((i10 & 12582912) == 0) {
            if (c25613qMo31819i.mo31797C(content)) {
                i13 = 8388608;
            } else {
                i13 = 4194304;
            }
            i12 |= i13;
        }
        if ((4793491 & i12) == 4793490) {
            c25613qMo31819i.m31941z0();
            if ((i10 & 1) != 0) {
                i14 = 0;
                if ((i11 & 1) != 0) {
                    zIsTablet = isTablet(c25613qMo31819i, 0);
                    i12 &= -15;
                }
                if ((i11 & 2) != 0) {
                    zM492m = C0236h.m492m(c25613qMo31819i);
                    i12 &= -113;
                }
                if ((i11 & 4) != 0) {
                    aMSUIKitModalBottomSheetThemeM32744default = AMSUIKitModalBottomSheetTheme.INSTANCE.m32744default(zIsTablet, c25613qMo31819i, (i12 & 14) | 48);
                    i12 &= -897;
                }
                aMSUIKitModalBottomSheetTheme2 = aMSUIKitModalBottomSheetThemeM32744default;
                if ((i11 & 8) != 0) {
                    i12 &= -7169;
                    aMSUIKitConstantsM32743default = AMSUIKitConstants.INSTANCE.m32743default(c25613qMo31819i, 6);
                } else {
                    aMSUIKitConstantsM32743default = aMSUIKitConstants2;
                }
                i15 = i12;
                if ((i11 & 16) != 0) {
                    AMSUiKitColorScheme aMSUiKitColorSchemeM32765default2 = AMSUiKitColorScheme.INSTANCE.m32765default(zM492m, null, c25613qMo31819i, ((i15 >> 3) & 14) | C13449BR.showDescription, 2);
                    i15 &= -57345;
                    aMSUiKitColorScheme2 = aMSUiKitColorSchemeM32765default2;
                }
                c19976g = null;
                if ((i11 & 32) != 0) {
                    aMSUIKitTypographyDefault$default = AMSUIKitTypography.Companion.default$default(AMSUIKitTypography.INSTANCE, null, 1, null);
                    i12 = i15 & (-458753);
                } else {
                    i12 = i15;
                }
                if (i22 != 0) {
                    aMSUIKitWebContainerTheme2 = new AMSUIKitWebContainerTheme(i14, i14, 3, c19976g);
                }
                aMSUIKitConstants2 = aMSUIKitConstantsM32743default;
            } else {
                i14 = 0;
                if ((i11 & 1) != 0) {
                    zIsTablet = isTablet(c25613qMo31819i, 0);
                    i12 &= -15;
                }
                if ((i11 & 2) != 0) {
                    zM492m = C0236h.m492m(c25613qMo31819i);
                    i12 &= -113;
                }
                if ((i11 & 4) != 0) {
                    aMSUIKitModalBottomSheetThemeM32744default = AMSUIKitModalBottomSheetTheme.INSTANCE.m32744default(zIsTablet, c25613qMo31819i, (i12 & 14) | 48);
                    i12 &= -897;
                }
                aMSUIKitModalBottomSheetTheme2 = aMSUIKitModalBottomSheetThemeM32744default;
                if ((i11 & 8) != 0) {
                    i12 &= -7169;
                    aMSUIKitConstantsM32743default = AMSUIKitConstants.INSTANCE.m32743default(c25613qMo31819i, 6);
                } else {
                    aMSUIKitConstantsM32743default = aMSUIKitConstants2;
                }
                i15 = i12;
                if ((i11 & 16) != 0) {
                    AMSUiKitColorScheme aMSUiKitColorSchemeM32765default3 = AMSUiKitColorScheme.INSTANCE.m32765default(zM492m, null, c25613qMo31819i, ((i15 >> 3) & 14) | C13449BR.showDescription, 2);
                    i15 &= -57345;
                    aMSUiKitColorScheme2 = aMSUiKitColorSchemeM32765default3;
                }
                c19976g = null;
                if ((i11 & 32) != 0) {
                    aMSUIKitTypographyDefault$default = AMSUIKitTypography.Companion.default$default(AMSUIKitTypography.INSTANCE, null, 1, null);
                    i12 = i15 & (-458753);
                } else {
                    i12 = i15;
                }
                if (i22 != 0) {
                    aMSUIKitWebContainerTheme2 = new AMSUIKitWebContainerTheme(i14, i14, 3, c19976g);
                }
                aMSUIKitConstants2 = aMSUIKitConstantsM32743default;
            }
            c25613qMo31819i.m31918Z();
            C25520F.m31682b(new C25545P0[]{LocalAMSUIKitModalBottomSheetTheme.mo31680b(aMSUIKitModalBottomSheetTheme2), LocalAMSUIKitConstants.mo31680b(aMSUIKitConstants2), LocalAMSUIKitColorScheme.mo31680b(aMSUiKitColorScheme2), LocalAMSUIKitTypograpy.mo31680b(aMSUIKitTypographyDefault$default), LocalAMSUIWebContainerTheme.mo31680b(aMSUIKitWebContainerTheme2)}, content, c25613qMo31819i, ((i12 >> 18) & 112) | 8);
            z12 = zIsTablet;
            aMSUIKitModalBottomSheetThemeM32744default = aMSUIKitModalBottomSheetTheme2;
        } else {
            c25613qMo31819i.m31941z0();
            if ((i10 & 1) != 0) {
                i14 = 0;
                if ((i11 & 1) != 0) {
                    zIsTablet = isTablet(c25613qMo31819i, 0);
                    i12 &= -15;
                }
                if ((i11 & 2) != 0) {
                    zM492m = C0236h.m492m(c25613qMo31819i);
                    i12 &= -113;
                }
                if ((i11 & 4) != 0) {
                    aMSUIKitModalBottomSheetThemeM32744default = AMSUIKitModalBottomSheetTheme.INSTANCE.m32744default(zIsTablet, c25613qMo31819i, (i12 & 14) | 48);
                    i12 &= -897;
                }
                aMSUIKitModalBottomSheetTheme2 = aMSUIKitModalBottomSheetThemeM32744default;
                if ((i11 & 8) != 0) {
                    i12 &= -7169;
                    aMSUIKitConstantsM32743default = AMSUIKitConstants.INSTANCE.m32743default(c25613qMo31819i, 6);
                } else {
                    aMSUIKitConstantsM32743default = aMSUIKitConstants2;
                }
                i15 = i12;
                if ((i11 & 16) != 0) {
                    AMSUiKitColorScheme aMSUiKitColorSchemeM32765default4 = AMSUiKitColorScheme.INSTANCE.m32765default(zM492m, null, c25613qMo31819i, ((i15 >> 3) & 14) | C13449BR.showDescription, 2);
                    i15 &= -57345;
                    aMSUiKitColorScheme2 = aMSUiKitColorSchemeM32765default4;
                }
                c19976g = null;
                if ((i11 & 32) != 0) {
                    aMSUIKitTypographyDefault$default = AMSUIKitTypography.Companion.default$default(AMSUIKitTypography.INSTANCE, null, 1, null);
                    i12 = i15 & (-458753);
                } else {
                    i12 = i15;
                }
                if (i22 != 0) {
                    aMSUIKitWebContainerTheme2 = new AMSUIKitWebContainerTheme(i14, i14, 3, c19976g);
                }
                aMSUIKitConstants2 = aMSUIKitConstantsM32743default;
            } else {
                i14 = 0;
                if ((i11 & 1) != 0) {
                    zIsTablet = isTablet(c25613qMo31819i, 0);
                    i12 &= -15;
                }
                if ((i11 & 2) != 0) {
                    zM492m = C0236h.m492m(c25613qMo31819i);
                    i12 &= -113;
                }
                if ((i11 & 4) != 0) {
                    aMSUIKitModalBottomSheetThemeM32744default = AMSUIKitModalBottomSheetTheme.INSTANCE.m32744default(zIsTablet, c25613qMo31819i, (i12 & 14) | 48);
                    i12 &= -897;
                }
                aMSUIKitModalBottomSheetTheme2 = aMSUIKitModalBottomSheetThemeM32744default;
                if ((i11 & 8) != 0) {
                    i12 &= -7169;
                    aMSUIKitConstantsM32743default = AMSUIKitConstants.INSTANCE.m32743default(c25613qMo31819i, 6);
                } else {
                    aMSUIKitConstantsM32743default = aMSUIKitConstants2;
                }
                i15 = i12;
                if ((i11 & 16) != 0) {
                    AMSUiKitColorScheme aMSUiKitColorSchemeM32765default5 = AMSUiKitColorScheme.INSTANCE.m32765default(zM492m, null, c25613qMo31819i, ((i15 >> 3) & 14) | C13449BR.showDescription, 2);
                    i15 &= -57345;
                    aMSUiKitColorScheme2 = aMSUiKitColorSchemeM32765default5;
                }
                c19976g = null;
                if ((i11 & 32) != 0) {
                    aMSUIKitTypographyDefault$default = AMSUIKitTypography.Companion.default$default(AMSUIKitTypography.INSTANCE, null, 1, null);
                    i12 = i15 & (-458753);
                } else {
                    i12 = i15;
                }
                if (i22 != 0) {
                    aMSUIKitWebContainerTheme2 = new AMSUIKitWebContainerTheme(i14, i14, 3, c19976g);
                }
                aMSUIKitConstants2 = aMSUIKitConstantsM32743default;
            }
            c25613qMo31819i.m31918Z();
            C25520F.m31682b(new C25545P0[]{LocalAMSUIKitModalBottomSheetTheme.mo31680b(aMSUIKitModalBottomSheetTheme2), LocalAMSUIKitConstants.mo31680b(aMSUIKitConstants2), LocalAMSUIKitColorScheme.mo31680b(aMSUiKitColorScheme2), LocalAMSUIKitTypograpy.mo31680b(aMSUIKitTypographyDefault$default), LocalAMSUIWebContainerTheme.mo31680b(aMSUIKitWebContainerTheme2)}, content, c25613qMo31819i, ((i12 >> 18) & 112) | 8);
            z12 = zIsTablet;
            aMSUIKitModalBottomSheetThemeM32744default = aMSUIKitModalBottomSheetTheme2;
        }
        aMSUIKitConstants3 = aMSUIKitConstants2;
        aMSUiKitColorScheme3 = aMSUiKitColorScheme2;
        aMSUIKitTypography2 = aMSUIKitTypographyDefault$default;
        aMSUIKitWebContainerTheme3 = aMSUIKitWebContainerTheme2;
        c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.ui.theme.a
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    InterfaceC21237p interfaceC21237p = content;
                    int i23 = i10;
                    int i24 = i11;
                    return AMSUIKitThemeKt.AMSUIKitTheme$lambda$5(z12, zM492m, aMSUIKitModalBottomSheetThemeM32744default, aMSUIKitConstants3, aMSUiKitColorScheme3, aMSUIKitTypography2, aMSUIKitWebContainerTheme3, interfaceC21237p, i23, i24, (InterfaceC25604n) obj, iIntValue);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AMSUIKitTheme$lambda$5(boolean z10, boolean z11, AMSUIKitModalBottomSheetTheme aMSUIKitModalBottomSheetTheme, AMSUIKitConstants aMSUIKitConstants, AMSUiKitColorScheme aMSUiKitColorScheme, AMSUIKitTypography aMSUIKitTypography, AMSUIKitWebContainerTheme aMSUIKitWebContainerTheme, InterfaceC21237p interfaceC21237p, int i10, int i11, InterfaceC25604n interfaceC25604n, int i12) {
        AMSUIKitTheme(z10, z11, aMSUIKitModalBottomSheetTheme, aMSUIKitConstants, aMSUiKitColorScheme, aMSUIKitTypography, aMSUIKitWebContainerTheme, interfaceC21237p, interfaceC25604n, C13017o.m16738m(i10 | 1), i11);
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AMSUiKitColorScheme LocalAMSUIKitColorScheme$lambda$2() {
        throw new IllegalStateException("AMSUiKitColors not provided");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AMSUIKitConstants LocalAMSUIKitConstants$lambda$1() {
        throw new IllegalStateException("LocalAMSUIKitModalBottomSheetTheme not provided");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AMSUIKitModalBottomSheetTheme LocalAMSUIKitModalBottomSheetTheme$lambda$0() {
        throw new IllegalStateException("LocalAMSUIKitModalBottomSheetTheme not provided");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AMSUIKitTypography LocalAMSUIKitTypograpy$lambda$3() {
        throw new IllegalStateException("AMSUIKitTypography not provided");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AMSUIKitWebContainerTheme LocalAMSUIWebContainerTheme$lambda$4() {
        throw new IllegalStateException("AMSUIKitWebContainerTheme not provided");
    }

    public static final AbstractC25543O0<AMSUiKitColorScheme> getLocalAMSUIKitColorScheme() {
        return LocalAMSUIKitColorScheme;
    }

    public static final AbstractC25543O0<AMSUIKitConstants> getLocalAMSUIKitConstants() {
        return LocalAMSUIKitConstants;
    }

    public static final AbstractC25543O0<AMSUIKitModalBottomSheetTheme> getLocalAMSUIKitModalBottomSheetTheme() {
        return LocalAMSUIKitModalBottomSheetTheme;
    }

    public static final AbstractC25543O0<AMSUIKitTypography> getLocalAMSUIKitTypograpy() {
        return LocalAMSUIKitTypograpy;
    }

    public static final AbstractC25543O0<AMSUIKitWebContainerTheme> getLocalAMSUIWebContainerTheme() {
        return LocalAMSUIWebContainerTheme;
    }

    public static final boolean isTablet(InterfaceC25604n interfaceC25604n, int i10) {
        interfaceC25604n.mo31810P(-1011813671);
        boolean z10 = ((Configuration) interfaceC25604n.mo31835y(AndroidCompositionLocals_androidKt.f30408a)).smallestScreenWidthDp >= TABLET_WIDTH_THRESHOLD;
        interfaceC25604n.mo31804J();
        return z10;
    }
}
