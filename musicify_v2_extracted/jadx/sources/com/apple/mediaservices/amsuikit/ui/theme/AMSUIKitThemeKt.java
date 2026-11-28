package com.apple.mediaservices.amsuikit.ui.theme;

import G5.h;
import L0.m;
import L0.p;
import M.b;
import android.content.res.Configuration;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.library.fragments.C3624g;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import com.apple.android.music.playback.model.GetTracksResponseConstants;
import com.google.android.exoplayer2.C;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C5263g;
import kotlin.jvm.internal.l;
import p506z0.C6994q;
import p506z0.E1;
import p506z0.F;
import p506z0.InterfaceC6988n;
import p506z0.O0;
import p506z0.P0;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\u001ac\u0010\u0010\u001a\u00020\u000e2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0001\u0010\u0012\"\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015\"\u001d\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00030\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u001d\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00168\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u001c\u0010\u001a\"\u001d\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00070\u00168\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0018\u001a\u0004\b\u001e\u0010\u001a\"\u001d\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\t0\u00168\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0018\u001a\u0004\b \u0010\u001a\"\u001d\u0010!\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00168\u0006¢\u0006\f\n\u0004\b!\u0010\u0018\u001a\u0004\b\"\u0010\u001a¨\u0006#"}, d2 = {"", "isTablet", "darkTheme", "Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitModalBottomSheetTheme;", "modalBottomSheetTheme", "Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitConstants;", "constants", "Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;", "colorScheme", "Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTypography;", "typography", "Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitWebContainerTheme;", "webContainerTheme", "Lkotlin/Function0;", "", GetTracksResponseConstants.RESPONSE_KEY_CONTENT, "AMSUIKitTheme", "(ZZLcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitModalBottomSheetTheme;Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitConstants;Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTypography;Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitWebContainerTheme;Loi/p;Lz0/n;II)V", "(Lz0/n;I)Z", "", "TABLET_WIDTH_THRESHOLD", "I", "Lz0/O0;", "LocalAMSUIKitModalBottomSheetTheme", "Lz0/O0;", "getLocalAMSUIKitModalBottomSheetTheme", "()Lz0/O0;", "LocalAMSUIKitConstants", "getLocalAMSUIKitConstants", "LocalAMSUIKitColorScheme", "getLocalAMSUIKitColorScheme", "LocalAMSUIKitTypograpy", "getLocalAMSUIKitTypograpy", "LocalAMSUIWebContainerTheme", "getLocalAMSUIWebContainerTheme", "AMSUIKit_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class AMSUIKitThemeKt {
    private static final int TABLET_WIDTH_THRESHOLD = 728;
    private static final O0<AMSUIKitModalBottomSheetTheme> LocalAMSUIKitModalBottomSheetTheme = new E1(new h(5));
    private static final O0<AMSUIKitConstants> LocalAMSUIKitConstants = new E1(new b(3));
    private static final O0<AMSUiKitColorScheme> LocalAMSUIKitColorScheme = new E1(new C3624g(1));
    private static final O0<AMSUIKitTypography> LocalAMSUIKitTypograpy = new E1(new m(2));
    private static final O0<AMSUIKitWebContainerTheme> LocalAMSUIWebContainerTheme = new E1(new p(4));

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
    public static final void AMSUIKitTheme(boolean z10, boolean z11, AMSUIKitModalBottomSheetTheme aMSUIKitModalBottomSheetTheme, AMSUIKitConstants aMSUIKitConstants, AMSUiKitColorScheme aMSUiKitColorScheme, AMSUIKitTypography aMSUIKitTypography, AMSUIKitWebContainerTheme aMSUIKitWebContainerTheme, final p308oi.p<? super InterfaceC6988n, ? super Integer, Unit> content, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        boolean zIsTablet;
        int i12;
        final boolean zM;
        final AMSUIKitModalBottomSheetTheme aMSUIKitModalBottomSheetThemeM439default;
        AMSUIKitConstants aMSUIKitConstants2;
        AMSUiKitColorScheme aMSUiKitColorScheme2;
        AMSUIKitTypography aMSUIKitTypographyDefault$default;
        AMSUIKitWebContainerTheme aMSUIKitWebContainerTheme2;
        int i13;
        int i14;
        AMSUIKitModalBottomSheetTheme aMSUIKitModalBottomSheetTheme2;
        AMSUIKitConstants aMSUIKitConstantsM438default;
        int i15;
        C5263g c5263g;
        final boolean z12;
        final AMSUIKitConstants aMSUIKitConstants3;
        final AMSUiKitColorScheme aMSUiKitColorScheme3;
        final AMSUIKitTypography aMSUIKitTypography2;
        final AMSUIKitWebContainerTheme aMSUIKitWebContainerTheme3;
        S0 s0A0;
        int i16;
        int i17;
        l.g(content, "content");
        C6994q c6994qI = interfaceC6988n.i(1788061075);
        if ((i10 & 6) == 0) {
            if ((i11 & 1) == 0) {
                zIsTablet = z10;
                int i18 = c6994qI.c(zIsTablet) ? 4 : 2;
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
                zM = z11;
                int i19 = c6994qI.c(zM) ? 32 : 16;
                i12 |= i19;
            } else {
                zM = z11;
            }
            i12 |= i19;
        } else {
            zM = z11;
        }
        if ((i10 & BR.showDescription) == 0) {
            if ((i11 & 4) == 0) {
                aMSUIKitModalBottomSheetThemeM439default = aMSUIKitModalBottomSheetTheme;
                int i20 = c6994qI.O(aMSUIKitModalBottomSheetThemeM439default) ? 256 : 128;
                i12 |= i20;
            } else {
                aMSUIKitModalBottomSheetThemeM439default = aMSUIKitModalBottomSheetTheme;
            }
            i12 |= i20;
        } else {
            aMSUIKitModalBottomSheetThemeM439default = aMSUIKitModalBottomSheetTheme;
        }
        if ((i10 & 3072) == 0) {
            if ((i11 & 8) == 0) {
                aMSUIKitConstants2 = aMSUIKitConstants;
                int i21 = c6994qI.O(aMSUIKitConstants2) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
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
                if (c6994qI.O(aMSUiKitColorScheme2)) {
                    i17 = C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                }
                i12 |= i17;
            } else {
                aMSUiKitColorScheme2 = aMSUiKitColorScheme;
            }
            i17 = C.ROLE_FLAG_EASY_TO_READ;
            i12 |= i17;
        } else {
            aMSUiKitColorScheme2 = aMSUiKitColorScheme;
        }
        if ((196608 & i10) == 0) {
            if ((i11 & 32) == 0) {
                aMSUIKitTypographyDefault$default = aMSUIKitTypography;
                if (c6994qI.O(aMSUIKitTypographyDefault$default)) {
                    i16 = 131072;
                }
                i12 |= i16;
            } else {
                aMSUIKitTypographyDefault$default = aMSUIKitTypography;
            }
            i16 = C.DEFAULT_BUFFER_SEGMENT_SIZE;
            i12 |= i16;
        } else {
            aMSUIKitTypographyDefault$default = aMSUIKitTypography;
        }
        int i22 = i11 & 64;
        if (i22 == 0) {
            if ((1572864 & i10) == 0) {
                aMSUIKitWebContainerTheme2 = aMSUIKitWebContainerTheme;
                i12 |= c6994qI.O(aMSUIKitWebContainerTheme2) ? 1048576 : 524288;
            }
            if ((i11 & 128) != 0) {
                i12 |= 12582912;
            } else if ((i10 & 12582912) == 0) {
                if (c6994qI.C(content)) {
                    i13 = 8388608;
                } else {
                    i13 = 4194304;
                }
                i12 |= i13;
            }
            if ((4793491 & i12) == 4793490 || !c6994qI.j()) {
                c6994qI.z0();
                if ((i10 & 1) != 0 || c6994qI.g0()) {
                    i14 = 0;
                    if ((i11 & 1) != 0) {
                        zIsTablet = isTablet(c6994qI, 0);
                        i12 &= -15;
                    }
                    if ((i11 & 2) != 0) {
                        zM = B3.h.m(c6994qI);
                        i12 &= -113;
                    }
                    if ((i11 & 4) != 0) {
                        aMSUIKitModalBottomSheetThemeM439default = AMSUIKitModalBottomSheetTheme.INSTANCE.m439default(zIsTablet, c6994qI, (i12 & 14) | 48);
                        i12 &= -897;
                    }
                    aMSUIKitModalBottomSheetTheme2 = aMSUIKitModalBottomSheetThemeM439default;
                    if ((i11 & 8) != 0) {
                        i12 &= -7169;
                        aMSUIKitConstantsM438default = AMSUIKitConstants.INSTANCE.m438default(c6994qI, 6);
                    } else {
                        aMSUIKitConstantsM438default = aMSUIKitConstants2;
                    }
                    i15 = i12;
                    if ((i11 & 16) != 0) {
                        AMSUiKitColorScheme aMSUiKitColorSchemeM460default = AMSUiKitColorScheme.INSTANCE.m460default(zM, null, c6994qI, ((i15 >> 3) & 14) | BR.showDescription, 2);
                        i15 &= -57345;
                        aMSUiKitColorScheme2 = aMSUiKitColorSchemeM460default;
                    }
                    c5263g = null;
                    if ((i11 & 32) != 0) {
                        aMSUIKitTypographyDefault$default = AMSUIKitTypography.Companion.default$default(AMSUIKitTypography.INSTANCE, null, 1, null);
                        i12 = i15 & (-458753);
                    } else {
                        i12 = i15;
                    }
                    if (i22 != 0) {
                        aMSUIKitWebContainerTheme2 = new AMSUIKitWebContainerTheme(i14, i14, 3, c5263g);
                    }
                    aMSUIKitConstants2 = aMSUIKitConstantsM438default;
                } else {
                    c6994qI.I();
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
                    aMSUIKitModalBottomSheetTheme2 = aMSUIKitModalBottomSheetThemeM439default;
                }
                c6994qI.Z();
                F.b(new P0[]{LocalAMSUIKitModalBottomSheetTheme.b(aMSUIKitModalBottomSheetTheme2), LocalAMSUIKitConstants.b(aMSUIKitConstants2), LocalAMSUIKitColorScheme.b(aMSUiKitColorScheme2), LocalAMSUIKitTypograpy.b(aMSUIKitTypographyDefault$default), LocalAMSUIWebContainerTheme.b(aMSUIKitWebContainerTheme2)}, content, c6994qI, ((i12 >> 18) & 112) | 8);
                z12 = zIsTablet;
                aMSUIKitModalBottomSheetThemeM439default = aMSUIKitModalBottomSheetTheme2;
            } else {
                c6994qI.I();
                z12 = zIsTablet;
            }
            aMSUIKitConstants3 = aMSUIKitConstants2;
            aMSUiKitColorScheme3 = aMSUiKitColorScheme2;
            aMSUIKitTypography2 = aMSUIKitTypographyDefault$default;
            aMSUIKitWebContainerTheme3 = aMSUIKitWebContainerTheme2;
            s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p308oi.p() { // from class: com.apple.mediaservices.amsuikit.ui.theme.a
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        int iIntValue = ((Integer) obj2).intValue();
                        p308oi.p pVar = content;
                        int i23 = i10;
                        int i24 = i11;
                        return AMSUIKitThemeKt.AMSUIKitTheme$lambda$5(z12, zM, aMSUIKitModalBottomSheetThemeM439default, aMSUIKitConstants3, aMSUiKitColorScheme3, aMSUIKitTypography2, aMSUIKitWebContainerTheme3, pVar, i23, i24, (InterfaceC6988n) obj, iIntValue);
                    }
                };
            }
        }
        i12 |= 1572864;
        aMSUIKitWebContainerTheme2 = aMSUIKitWebContainerTheme;
        if ((i11 & 128) != 0) {
            i12 |= 12582912;
        } else if ((i10 & 12582912) == 0) {
            if (c6994qI.C(content)) {
                i13 = 8388608;
            } else {
                i13 = 4194304;
            }
            i12 |= i13;
        }
        if ((4793491 & i12) == 4793490) {
            c6994qI.z0();
            if ((i10 & 1) != 0) {
                i14 = 0;
                if ((i11 & 1) != 0) {
                    zIsTablet = isTablet(c6994qI, 0);
                    i12 &= -15;
                }
                if ((i11 & 2) != 0) {
                    zM = B3.h.m(c6994qI);
                    i12 &= -113;
                }
                if ((i11 & 4) != 0) {
                    aMSUIKitModalBottomSheetThemeM439default = AMSUIKitModalBottomSheetTheme.INSTANCE.m439default(zIsTablet, c6994qI, (i12 & 14) | 48);
                    i12 &= -897;
                }
                aMSUIKitModalBottomSheetTheme2 = aMSUIKitModalBottomSheetThemeM439default;
                if ((i11 & 8) != 0) {
                    i12 &= -7169;
                    aMSUIKitConstantsM438default = AMSUIKitConstants.INSTANCE.m438default(c6994qI, 6);
                } else {
                    aMSUIKitConstantsM438default = aMSUIKitConstants2;
                }
                i15 = i12;
                if ((i11 & 16) != 0) {
                    AMSUiKitColorScheme aMSUiKitColorSchemeM460default2 = AMSUiKitColorScheme.INSTANCE.m460default(zM, null, c6994qI, ((i15 >> 3) & 14) | BR.showDescription, 2);
                    i15 &= -57345;
                    aMSUiKitColorScheme2 = aMSUiKitColorSchemeM460default2;
                }
                c5263g = null;
                if ((i11 & 32) != 0) {
                    aMSUIKitTypographyDefault$default = AMSUIKitTypography.Companion.default$default(AMSUIKitTypography.INSTANCE, null, 1, null);
                    i12 = i15 & (-458753);
                } else {
                    i12 = i15;
                }
                if (i22 != 0) {
                    aMSUIKitWebContainerTheme2 = new AMSUIKitWebContainerTheme(i14, i14, 3, c5263g);
                }
                aMSUIKitConstants2 = aMSUIKitConstantsM438default;
            } else {
                i14 = 0;
                if ((i11 & 1) != 0) {
                    zIsTablet = isTablet(c6994qI, 0);
                    i12 &= -15;
                }
                if ((i11 & 2) != 0) {
                    zM = B3.h.m(c6994qI);
                    i12 &= -113;
                }
                if ((i11 & 4) != 0) {
                    aMSUIKitModalBottomSheetThemeM439default = AMSUIKitModalBottomSheetTheme.INSTANCE.m439default(zIsTablet, c6994qI, (i12 & 14) | 48);
                    i12 &= -897;
                }
                aMSUIKitModalBottomSheetTheme2 = aMSUIKitModalBottomSheetThemeM439default;
                if ((i11 & 8) != 0) {
                    i12 &= -7169;
                    aMSUIKitConstantsM438default = AMSUIKitConstants.INSTANCE.m438default(c6994qI, 6);
                } else {
                    aMSUIKitConstantsM438default = aMSUIKitConstants2;
                }
                i15 = i12;
                if ((i11 & 16) != 0) {
                    AMSUiKitColorScheme aMSUiKitColorSchemeM460default3 = AMSUiKitColorScheme.INSTANCE.m460default(zM, null, c6994qI, ((i15 >> 3) & 14) | BR.showDescription, 2);
                    i15 &= -57345;
                    aMSUiKitColorScheme2 = aMSUiKitColorSchemeM460default3;
                }
                c5263g = null;
                if ((i11 & 32) != 0) {
                    aMSUIKitTypographyDefault$default = AMSUIKitTypography.Companion.default$default(AMSUIKitTypography.INSTANCE, null, 1, null);
                    i12 = i15 & (-458753);
                } else {
                    i12 = i15;
                }
                if (i22 != 0) {
                    aMSUIKitWebContainerTheme2 = new AMSUIKitWebContainerTheme(i14, i14, 3, c5263g);
                }
                aMSUIKitConstants2 = aMSUIKitConstantsM438default;
            }
            c6994qI.Z();
            F.b(new P0[]{LocalAMSUIKitModalBottomSheetTheme.b(aMSUIKitModalBottomSheetTheme2), LocalAMSUIKitConstants.b(aMSUIKitConstants2), LocalAMSUIKitColorScheme.b(aMSUiKitColorScheme2), LocalAMSUIKitTypograpy.b(aMSUIKitTypographyDefault$default), LocalAMSUIWebContainerTheme.b(aMSUIKitWebContainerTheme2)}, content, c6994qI, ((i12 >> 18) & 112) | 8);
            z12 = zIsTablet;
            aMSUIKitModalBottomSheetThemeM439default = aMSUIKitModalBottomSheetTheme2;
        } else {
            c6994qI.z0();
            if ((i10 & 1) != 0) {
                i14 = 0;
                if ((i11 & 1) != 0) {
                    zIsTablet = isTablet(c6994qI, 0);
                    i12 &= -15;
                }
                if ((i11 & 2) != 0) {
                    zM = B3.h.m(c6994qI);
                    i12 &= -113;
                }
                if ((i11 & 4) != 0) {
                    aMSUIKitModalBottomSheetThemeM439default = AMSUIKitModalBottomSheetTheme.INSTANCE.m439default(zIsTablet, c6994qI, (i12 & 14) | 48);
                    i12 &= -897;
                }
                aMSUIKitModalBottomSheetTheme2 = aMSUIKitModalBottomSheetThemeM439default;
                if ((i11 & 8) != 0) {
                    i12 &= -7169;
                    aMSUIKitConstantsM438default = AMSUIKitConstants.INSTANCE.m438default(c6994qI, 6);
                } else {
                    aMSUIKitConstantsM438default = aMSUIKitConstants2;
                }
                i15 = i12;
                if ((i11 & 16) != 0) {
                    AMSUiKitColorScheme aMSUiKitColorSchemeM460default4 = AMSUiKitColorScheme.INSTANCE.m460default(zM, null, c6994qI, ((i15 >> 3) & 14) | BR.showDescription, 2);
                    i15 &= -57345;
                    aMSUiKitColorScheme2 = aMSUiKitColorSchemeM460default4;
                }
                c5263g = null;
                if ((i11 & 32) != 0) {
                    aMSUIKitTypographyDefault$default = AMSUIKitTypography.Companion.default$default(AMSUIKitTypography.INSTANCE, null, 1, null);
                    i12 = i15 & (-458753);
                } else {
                    i12 = i15;
                }
                if (i22 != 0) {
                    aMSUIKitWebContainerTheme2 = new AMSUIKitWebContainerTheme(i14, i14, 3, c5263g);
                }
                aMSUIKitConstants2 = aMSUIKitConstantsM438default;
            } else {
                i14 = 0;
                if ((i11 & 1) != 0) {
                    zIsTablet = isTablet(c6994qI, 0);
                    i12 &= -15;
                }
                if ((i11 & 2) != 0) {
                    zM = B3.h.m(c6994qI);
                    i12 &= -113;
                }
                if ((i11 & 4) != 0) {
                    aMSUIKitModalBottomSheetThemeM439default = AMSUIKitModalBottomSheetTheme.INSTANCE.m439default(zIsTablet, c6994qI, (i12 & 14) | 48);
                    i12 &= -897;
                }
                aMSUIKitModalBottomSheetTheme2 = aMSUIKitModalBottomSheetThemeM439default;
                if ((i11 & 8) != 0) {
                    i12 &= -7169;
                    aMSUIKitConstantsM438default = AMSUIKitConstants.INSTANCE.m438default(c6994qI, 6);
                } else {
                    aMSUIKitConstantsM438default = aMSUIKitConstants2;
                }
                i15 = i12;
                if ((i11 & 16) != 0) {
                    AMSUiKitColorScheme aMSUiKitColorSchemeM460default5 = AMSUiKitColorScheme.INSTANCE.m460default(zM, null, c6994qI, ((i15 >> 3) & 14) | BR.showDescription, 2);
                    i15 &= -57345;
                    aMSUiKitColorScheme2 = aMSUiKitColorSchemeM460default5;
                }
                c5263g = null;
                if ((i11 & 32) != 0) {
                    aMSUIKitTypographyDefault$default = AMSUIKitTypography.Companion.default$default(AMSUIKitTypography.INSTANCE, null, 1, null);
                    i12 = i15 & (-458753);
                } else {
                    i12 = i15;
                }
                if (i22 != 0) {
                    aMSUIKitWebContainerTheme2 = new AMSUIKitWebContainerTheme(i14, i14, 3, c5263g);
                }
                aMSUIKitConstants2 = aMSUIKitConstantsM438default;
            }
            c6994qI.Z();
            F.b(new P0[]{LocalAMSUIKitModalBottomSheetTheme.b(aMSUIKitModalBottomSheetTheme2), LocalAMSUIKitConstants.b(aMSUIKitConstants2), LocalAMSUIKitColorScheme.b(aMSUiKitColorScheme2), LocalAMSUIKitTypograpy.b(aMSUIKitTypographyDefault$default), LocalAMSUIWebContainerTheme.b(aMSUIKitWebContainerTheme2)}, content, c6994qI, ((i12 >> 18) & 112) | 8);
            z12 = zIsTablet;
            aMSUIKitModalBottomSheetThemeM439default = aMSUIKitModalBottomSheetTheme2;
        }
        aMSUIKitConstants3 = aMSUIKitConstants2;
        aMSUiKitColorScheme3 = aMSUiKitColorScheme2;
        aMSUIKitTypography2 = aMSUIKitTypographyDefault$default;
        aMSUIKitWebContainerTheme3 = aMSUIKitWebContainerTheme2;
        s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: com.apple.mediaservices.amsuikit.ui.theme.a
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    p308oi.p pVar = content;
                    int i23 = i10;
                    int i24 = i11;
                    return AMSUIKitThemeKt.AMSUIKitTheme$lambda$5(z12, zM, aMSUIKitModalBottomSheetThemeM439default, aMSUIKitConstants3, aMSUiKitColorScheme3, aMSUIKitTypography2, aMSUIKitWebContainerTheme3, pVar, i23, i24, (InterfaceC6988n) obj, iIntValue);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AMSUIKitTheme$lambda$5(boolean z10, boolean z11, AMSUIKitModalBottomSheetTheme aMSUIKitModalBottomSheetTheme, AMSUIKitConstants aMSUIKitConstants, AMSUiKitColorScheme aMSUiKitColorScheme, AMSUIKitTypography aMSUIKitTypography, AMSUIKitWebContainerTheme aMSUIKitWebContainerTheme, p308oi.p pVar, int i10, int i11, InterfaceC6988n interfaceC6988n, int i12) {
        AMSUIKitTheme(z10, z11, aMSUIKitModalBottomSheetTheme, aMSUIKitConstants, aMSUiKitColorScheme, aMSUIKitTypography, aMSUIKitWebContainerTheme, pVar, interfaceC6988n, o.m(i10 | 1), i11);
        return Unit.f62964a;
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

    public static final O0<AMSUiKitColorScheme> getLocalAMSUIKitColorScheme() {
        return LocalAMSUIKitColorScheme;
    }

    public static final O0<AMSUIKitConstants> getLocalAMSUIKitConstants() {
        return LocalAMSUIKitConstants;
    }

    public static final O0<AMSUIKitModalBottomSheetTheme> getLocalAMSUIKitModalBottomSheetTheme() {
        return LocalAMSUIKitModalBottomSheetTheme;
    }

    public static final O0<AMSUIKitTypography> getLocalAMSUIKitTypograpy() {
        return LocalAMSUIKitTypograpy;
    }

    public static final O0<AMSUIKitWebContainerTheme> getLocalAMSUIWebContainerTheme() {
        return LocalAMSUIWebContainerTheme;
    }

    public static final boolean isTablet(InterfaceC6988n interfaceC6988n, int i10) {
        interfaceC6988n.P(-1011813671);
        boolean z10 = ((Configuration) interfaceC6988n.y(AndroidCompositionLocals_androidKt.f29971a)).smallestScreenWidthDp >= TABLET_WIDTH_THRESHOLD;
        interfaceC6988n.J();
        return z10;
    }
}
