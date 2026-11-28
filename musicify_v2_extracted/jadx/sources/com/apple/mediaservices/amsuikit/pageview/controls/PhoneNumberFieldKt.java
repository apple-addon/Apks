package com.apple.mediaservices.amsuikit.pageview.controls;

import K.n1;
import S.C2062f1;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitTheme;
import com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitThemeKt;
import com.google.android.exoplayer2.C;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.Unit;
import p024b0.S0;
import p024b0.T0;
import p308oi.l;
import p308oi.p;
import p446w0.C6510u5;
import p446w0.I5;
import p446w0.S5;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p507z1.X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\u001a_\u0010\r\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u000b0\nH\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a\u000f\u0010\u000f\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\u000f\u0010\u0010\"\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"", "phoneNumber", "LO0/i;", "modifier", "", "enabled", "placeholder", "isError", "Lb0/S0;", "keyboardActions", "Lkotlin/Function1;", "", "onValueChange", "PhoneNumberField", "(Ljava/lang/String;LO0/i;ZLjava/lang/String;ZLb0/S0;Loi/l;Lz0/n;II)V", "PhoneNumberFieldPreview", "(Lz0/n;I)V", "", "MAX_PHONE_NUMBER_LENGTH", "I", "AMSUIKit_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class PhoneNumberFieldKt {
    private static final int MAX_PHONE_NUMBER_LENGTH = 15;

    /* JADX WARN: Code duplicated, block: B:103:0x0110  */
    /* JADX WARN: Code duplicated, block: B:106:0x014c  */
    /* JADX WARN: Code duplicated, block: B:107:0x014e  */
    /* JADX WARN: Code duplicated, block: B:110:0x0155  */
    /* JADX WARN: Code duplicated, block: B:112:0x0159  */
    /* JADX WARN: Code duplicated, block: B:116:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:118:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x004f  */
    /* JADX WARN: Code duplicated, block: B:28:0x0054  */
    /* JADX WARN: Code duplicated, block: B:30:0x0058  */
    /* JADX WARN: Code duplicated, block: B:32:0x0060  */
    /* JADX WARN: Code duplicated, block: B:33:0x0063  */
    /* JADX WARN: Code duplicated, block: B:37:0x006a  */
    /* JADX WARN: Code duplicated, block: B:39:0x006f  */
    /* JADX WARN: Code duplicated, block: B:41:0x0073  */
    /* JADX WARN: Code duplicated, block: B:43:0x007b  */
    /* JADX WARN: Code duplicated, block: B:44:0x007e  */
    /* JADX WARN: Code duplicated, block: B:48:0x0085  */
    /* JADX WARN: Code duplicated, block: B:50:0x008a  */
    /* JADX WARN: Code duplicated, block: B:52:0x008e  */
    /* JADX WARN: Code duplicated, block: B:54:0x0096  */
    /* JADX WARN: Code duplicated, block: B:55:0x0099  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:70:0x00be  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:75:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:76:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:80:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:84:0x00ed A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:85:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:86:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:89:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:92:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:93:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:96:0x0100  */
    /* JADX WARN: Code duplicated, block: B:98:0x0103  */
    /* JADX WARN: Code duplicated, block: B:99:0x0106  */
    public static final void PhoneNumberField(final String phoneNumber, O0.i iVar, boolean z10, String str, boolean z11, S0 s10, final l<? super String, Unit> onValueChange, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        int i12;
        O0.i iVar2;
        int i13;
        boolean z12;
        int i14;
        int i15;
        String str2;
        int i16;
        int i17;
        boolean z13;
        int i18;
        int i19;
        S0 s11;
        int i20;
        int i21;
        O0.i iVar3;
        final String str3;
        S0 s12;
        int i22;
        final boolean z14;
        boolean z15;
        Object objA;
        final boolean z16;
        final S0 s13;
        final O0.i iVar4;
        final String str4;
        p506z0.S0 s0A0;
        kotlin.jvm.internal.l.g(phoneNumber, "phoneNumber");
        kotlin.jvm.internal.l.g(onValueChange, "onValueChange");
        C6994q c6994qI = interfaceC6988n.i(873505324);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (c6994qI.O(phoneNumber) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i23 = i11 & 2;
        if (i23 == 0) {
            if ((i10 & 48) == 0) {
                iVar2 = iVar;
                i12 |= c6994qI.O(iVar2) ? 32 : 16;
            }
            i13 = i11 & 4;
            if (i13 != 0) {
                if ((i10 & BR.showDescription) == 0) {
                    z12 = z10;
                    if (c6994qI.c(z12)) {
                        i14 = 256;
                    } else {
                        i14 = 128;
                    }
                    i12 |= i14;
                }
                i15 = i11 & 8;
                if (i15 != 0) {
                    if ((i10 & 3072) == 0) {
                        str2 = str;
                        if (c6994qI.O(str2)) {
                            i16 = C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                        } else {
                            i16 = 1024;
                        }
                        i12 |= i16;
                    }
                    i17 = i11 & 16;
                    if (i17 != 0) {
                        if ((i10 & 24576) == 0) {
                            z13 = z11;
                            if (c6994qI.c(z13)) {
                                i18 = C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                            } else {
                                i18 = C.ROLE_FLAG_EASY_TO_READ;
                            }
                            i12 |= i18;
                        }
                        i19 = i11 & 32;
                        if (i19 != 0) {
                            if ((196608 & i10) == 0) {
                                s11 = s10;
                                if (c6994qI.O(s11)) {
                                    i20 = 131072;
                                } else {
                                    i20 = C.DEFAULT_BUFFER_SEGMENT_SIZE;
                                }
                                i12 |= i20;
                            }
                            if ((i11 & 64) != 0) {
                                i12 |= 1572864;
                            } else if ((i10 & 1572864) == 0) {
                                if (c6994qI.C(onValueChange)) {
                                    i21 = 1048576;
                                } else {
                                    i21 = 524288;
                                }
                                i12 |= i21;
                            }
                            if ((i12 & 599187) == 599186 || !c6994qI.j()) {
                                if (i23 != 0) {
                                    iVar3 = O0.i.a.f14365a;
                                } else {
                                    iVar3 = iVar2;
                                }
                                if (i13 != 0) {
                                    z12 = true;
                                }
                                if (i15 != 0) {
                                    str3 = null;
                                } else {
                                    str3 = str2;
                                }
                                int i24 = 0;
                                if (i17 != 0) {
                                    z13 = false;
                                }
                                if (i19 != 0) {
                                    s12 = S0.f34355f;
                                } else {
                                    s12 = s11;
                                }
                                c6994qI.P(1920005575);
                                H0.h hVarC = str3 != null ? H0.i.c(-1063155473, true, new p<InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.pageview.controls.PhoneNumberFieldKt$PhoneNumberField$placeholderComposable$1$1
                                    @Override // p308oi.p
                                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC6988n interfaceC6988n2, Integer num) {
                                        invoke(interfaceC6988n2, num.intValue());
                                        return Unit.f62964a;
                                    }

                                    public final void invoke(InterfaceC6988n interfaceC6988n2, int i25) {
                                        if ((i25 & 3) == 2 && interfaceC6988n2.j()) {
                                            interfaceC6988n2.I();
                                        } else {
                                            S5.b(str3, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AMSUIKitTheme.INSTANCE.getTypography(interfaceC6988n2, 6).getBody(), interfaceC6988n2, 0, 0, 131070);
                                        }
                                    }
                                }, c6994qI) : null;
                                c6994qI.Y(false);
                                O0.i iVarE = C2062f1.e(iVar3, 1.0f);
                                i22 = i12;
                                z14 = z12;
                                T0 t9 = new T0(i24, 4, i24, BR.elapsedTimeFormatted);
                                C6510u5 c6510u5AppleTextFieldColors = AppleTextFieldColorsKt.appleTextFieldColors(c6994qI, 0);
                                X body = AMSUIKitTheme.INSTANCE.getTypography(c6994qI, 6).getBody();
                                c6994qI.P(5004770);
                                if ((i22 & 3670016) == 1048576) {
                                    z15 = true;
                                } else {
                                    z15 = false;
                                }
                                objA = c6994qI.A();
                                if (z15 || objA == InterfaceC6988n.a.f86081a) {
                                    objA = new n1(onValueChange, 6);
                                    c6994qI.t(objA);
                                }
                                c6994qI.Y(false);
                                O0.i iVar5 = iVar3;
                                int i25 = i22 << 3;
                                int i26 = (i25 & 7168) | (i22 & 14);
                                int i27 = ((i22 >> 3) & 7168) | 12779520 | (i25 & 3670016);
                                String str5 = str3;
                                boolean z17 = z13;
                                I5.a(phoneNumber, (l) objA, iVarE, z14, body, hVarC, z17, null, t9, s12, true, 0, 0, null, c6510u5AppleTextFieldColors, c6994qI, i26, i27, 3956560);
                                z16 = z17;
                                s13 = s12;
                                iVar4 = iVar5;
                                str4 = str5;
                            } else {
                                c6994qI.I();
                                iVar4 = iVar2;
                                z14 = z12;
                                str4 = str2;
                                z16 = z13;
                                s13 = s11;
                            }
                            s0A0 = c6994qI.a0();
                            if (s0A0 != null) {
                                s0A0.f85921d = new p() { // from class: com.apple.mediaservices.amsuikit.pageview.controls.d
                                    @Override // p308oi.p
                                    public final Object invoke(Object obj, Object obj2) {
                                        int iIntValue = ((Integer) obj2).intValue();
                                        String str6 = phoneNumber;
                                        l lVar = onValueChange;
                                        int i28 = i10;
                                        int i29 = i11;
                                        return PhoneNumberFieldKt.PhoneNumberField$lambda$4(str6, iVar4, z14, str4, z16, s13, lVar, i28, i29, (InterfaceC6988n) obj, iIntValue);
                                    }
                                };
                            }
                        }
                        i12 |= 196608;
                        s11 = s10;
                        if ((i11 & 64) != 0) {
                            i12 |= 1572864;
                        } else if ((i10 & 1572864) == 0) {
                            if (c6994qI.C(onValueChange)) {
                                i21 = 1048576;
                            } else {
                                i21 = 524288;
                            }
                            i12 |= i21;
                        }
                        if ((i12 & 599187) == 599186) {
                            if (i23 != 0) {
                                iVar3 = O0.i.a.f14365a;
                            } else {
                                iVar3 = iVar2;
                            }
                            if (i13 != 0) {
                                z12 = true;
                            }
                            if (i15 != 0) {
                                str3 = null;
                            } else {
                                str3 = str2;
                            }
                            int i28 = 0;
                            if (i17 != 0) {
                                z13 = false;
                            }
                            if (i19 != 0) {
                                s12 = S0.f34355f;
                            } else {
                                s12 = s11;
                            }
                            c6994qI.P(1920005575);
                            if (str3 != null) {
                            }
                            c6994qI.Y(false);
                            O0.i iVarE2 = C2062f1.e(iVar3, 1.0f);
                            i22 = i12;
                            z14 = z12;
                            T0 t10 = new T0(i28, 4, i28, BR.elapsedTimeFormatted);
                            C6510u5 c6510u5AppleTextFieldColors2 = AppleTextFieldColorsKt.appleTextFieldColors(c6994qI, 0);
                            X body2 = AMSUIKitTheme.INSTANCE.getTypography(c6994qI, 6).getBody();
                            c6994qI.P(5004770);
                            if ((i22 & 3670016) == 1048576) {
                                z15 = true;
                            } else {
                                z15 = false;
                            }
                            objA = c6994qI.A();
                            if (z15) {
                                objA = new n1(onValueChange, 6);
                                c6994qI.t(objA);
                            } else {
                                objA = new n1(onValueChange, 6);
                                c6994qI.t(objA);
                            }
                            c6994qI.Y(false);
                            O0.i iVar6 = iVar3;
                            int i29 = i22 << 3;
                            int i210 = (i29 & 7168) | (i22 & 14);
                            int i211 = ((i22 >> 3) & 7168) | 12779520 | (i29 & 3670016);
                            String str6 = str3;
                            boolean z18 = z13;
                            I5.a(phoneNumber, (l) objA, iVarE2, z14, body2, hVarC, z18, null, t10, s12, true, 0, 0, null, c6510u5AppleTextFieldColors2, c6994qI, i210, i211, 3956560);
                            z16 = z18;
                            s13 = s12;
                            iVar4 = iVar6;
                            str4 = str6;
                        } else {
                            if (i23 != 0) {
                                iVar3 = O0.i.a.f14365a;
                            } else {
                                iVar3 = iVar2;
                            }
                            if (i13 != 0) {
                                z12 = true;
                            }
                            if (i15 != 0) {
                                str3 = null;
                            } else {
                                str3 = str2;
                            }
                            int i212 = 0;
                            if (i17 != 0) {
                                z13 = false;
                            }
                            if (i19 != 0) {
                                s12 = S0.f34355f;
                            } else {
                                s12 = s11;
                            }
                            c6994qI.P(1920005575);
                            if (str3 != null) {
                            }
                            c6994qI.Y(false);
                            O0.i iVarE3 = C2062f1.e(iVar3, 1.0f);
                            i22 = i12;
                            z14 = z12;
                            T0 t11 = new T0(i212, 4, i212, BR.elapsedTimeFormatted);
                            C6510u5 c6510u5AppleTextFieldColors3 = AppleTextFieldColorsKt.appleTextFieldColors(c6994qI, 0);
                            X body3 = AMSUIKitTheme.INSTANCE.getTypography(c6994qI, 6).getBody();
                            c6994qI.P(5004770);
                            if ((i22 & 3670016) == 1048576) {
                                z15 = true;
                            } else {
                                z15 = false;
                            }
                            objA = c6994qI.A();
                            if (z15) {
                                objA = new n1(onValueChange, 6);
                                c6994qI.t(objA);
                            } else {
                                objA = new n1(onValueChange, 6);
                                c6994qI.t(objA);
                            }
                            c6994qI.Y(false);
                            O0.i iVar7 = iVar3;
                            int i213 = i22 << 3;
                            int i214 = (i213 & 7168) | (i22 & 14);
                            int i215 = ((i22 >> 3) & 7168) | 12779520 | (i213 & 3670016);
                            String str7 = str3;
                            boolean z19 = z13;
                            I5.a(phoneNumber, (l) objA, iVarE3, z14, body3, hVarC, z19, null, t11, s12, true, 0, 0, null, c6510u5AppleTextFieldColors3, c6994qI, i214, i215, 3956560);
                            z16 = z19;
                            s13 = s12;
                            iVar4 = iVar7;
                            str4 = str7;
                        }
                        s0A0 = c6994qI.a0();
                        if (s0A0 != null) {
                            s0A0.f85921d = new p() { // from class: com.apple.mediaservices.amsuikit.pageview.controls.d
                                @Override // p308oi.p
                                public final Object invoke(Object obj, Object obj2) {
                                    int iIntValue = ((Integer) obj2).intValue();
                                    String str8 = phoneNumber;
                                    l lVar = onValueChange;
                                    int i216 = i10;
                                    int i217 = i11;
                                    return PhoneNumberFieldKt.PhoneNumberField$lambda$4(str8, iVar4, z14, str4, z16, s13, lVar, i216, i217, (InterfaceC6988n) obj, iIntValue);
                                }
                            };
                        }
                    }
                    i12 |= 24576;
                    z13 = z11;
                    i19 = i11 & 32;
                    if (i19 != 0) {
                        if ((196608 & i10) == 0) {
                            s11 = s10;
                            if (c6994qI.O(s11)) {
                                i20 = 131072;
                            } else {
                                i20 = C.DEFAULT_BUFFER_SEGMENT_SIZE;
                            }
                            i12 |= i20;
                        }
                        if ((i11 & 64) != 0) {
                            i12 |= 1572864;
                        } else if ((i10 & 1572864) == 0) {
                            if (c6994qI.C(onValueChange)) {
                                i21 = 1048576;
                            } else {
                                i21 = 524288;
                            }
                            i12 |= i21;
                        }
                        if ((i12 & 599187) == 599186) {
                            if (i23 != 0) {
                                iVar3 = O0.i.a.f14365a;
                            } else {
                                iVar3 = iVar2;
                            }
                            if (i13 != 0) {
                                z12 = true;
                            }
                            if (i15 != 0) {
                                str3 = null;
                            } else {
                                str3 = str2;
                            }
                            int i216 = 0;
                            if (i17 != 0) {
                                z13 = false;
                            }
                            if (i19 != 0) {
                                s12 = S0.f34355f;
                            } else {
                                s12 = s11;
                            }
                            c6994qI.P(1920005575);
                            if (str3 != null) {
                            }
                            c6994qI.Y(false);
                            O0.i iVarE4 = C2062f1.e(iVar3, 1.0f);
                            i22 = i12;
                            z14 = z12;
                            T0 t12 = new T0(i216, 4, i216, BR.elapsedTimeFormatted);
                            C6510u5 c6510u5AppleTextFieldColors4 = AppleTextFieldColorsKt.appleTextFieldColors(c6994qI, 0);
                            X body4 = AMSUIKitTheme.INSTANCE.getTypography(c6994qI, 6).getBody();
                            c6994qI.P(5004770);
                            if ((i22 & 3670016) == 1048576) {
                                z15 = true;
                            } else {
                                z15 = false;
                            }
                            objA = c6994qI.A();
                            if (z15) {
                                objA = new n1(onValueChange, 6);
                                c6994qI.t(objA);
                            } else {
                                objA = new n1(onValueChange, 6);
                                c6994qI.t(objA);
                            }
                            c6994qI.Y(false);
                            O0.i iVar8 = iVar3;
                            int i217 = i22 << 3;
                            int i218 = (i217 & 7168) | (i22 & 14);
                            int i219 = ((i22 >> 3) & 7168) | 12779520 | (i217 & 3670016);
                            String str8 = str3;
                            boolean z110 = z13;
                            I5.a(phoneNumber, (l) objA, iVarE4, z14, body4, hVarC, z110, null, t12, s12, true, 0, 0, null, c6510u5AppleTextFieldColors4, c6994qI, i218, i219, 3956560);
                            z16 = z110;
                            s13 = s12;
                            iVar4 = iVar8;
                            str4 = str8;
                        } else {
                            if (i23 != 0) {
                                iVar3 = O0.i.a.f14365a;
                            } else {
                                iVar3 = iVar2;
                            }
                            if (i13 != 0) {
                                z12 = true;
                            }
                            if (i15 != 0) {
                                str3 = null;
                            } else {
                                str3 = str2;
                            }
                            int i2110 = 0;
                            if (i17 != 0) {
                                z13 = false;
                            }
                            if (i19 != 0) {
                                s12 = S0.f34355f;
                            } else {
                                s12 = s11;
                            }
                            c6994qI.P(1920005575);
                            if (str3 != null) {
                            }
                            c6994qI.Y(false);
                            O0.i iVarE5 = C2062f1.e(iVar3, 1.0f);
                            i22 = i12;
                            z14 = z12;
                            T0 t13 = new T0(i2110, 4, i2110, BR.elapsedTimeFormatted);
                            C6510u5 c6510u5AppleTextFieldColors5 = AppleTextFieldColorsKt.appleTextFieldColors(c6994qI, 0);
                            X body5 = AMSUIKitTheme.INSTANCE.getTypography(c6994qI, 6).getBody();
                            c6994qI.P(5004770);
                            if ((i22 & 3670016) == 1048576) {
                                z15 = true;
                            } else {
                                z15 = false;
                            }
                            objA = c6994qI.A();
                            if (z15) {
                                objA = new n1(onValueChange, 6);
                                c6994qI.t(objA);
                            } else {
                                objA = new n1(onValueChange, 6);
                                c6994qI.t(objA);
                            }
                            c6994qI.Y(false);
                            O0.i iVar9 = iVar3;
                            int i2111 = i22 << 3;
                            int i2112 = (i2111 & 7168) | (i22 & 14);
                            int i2113 = ((i22 >> 3) & 7168) | 12779520 | (i2111 & 3670016);
                            String str9 = str3;
                            boolean z111 = z13;
                            I5.a(phoneNumber, (l) objA, iVarE5, z14, body5, hVarC, z111, null, t13, s12, true, 0, 0, null, c6510u5AppleTextFieldColors5, c6994qI, i2112, i2113, 3956560);
                            z16 = z111;
                            s13 = s12;
                            iVar4 = iVar9;
                            str4 = str9;
                        }
                        s0A0 = c6994qI.a0();
                        if (s0A0 != null) {
                            s0A0.f85921d = new p() { // from class: com.apple.mediaservices.amsuikit.pageview.controls.d
                                @Override // p308oi.p
                                public final Object invoke(Object obj, Object obj2) {
                                    int iIntValue = ((Integer) obj2).intValue();
                                    String str10 = phoneNumber;
                                    l lVar = onValueChange;
                                    int i2114 = i10;
                                    int i2115 = i11;
                                    return PhoneNumberFieldKt.PhoneNumberField$lambda$4(str10, iVar4, z14, str4, z16, s13, lVar, i2114, i2115, (InterfaceC6988n) obj, iIntValue);
                                }
                            };
                        }
                    }
                    i12 |= 196608;
                    s11 = s10;
                    if ((i11 & 64) != 0) {
                        i12 |= 1572864;
                    } else if ((i10 & 1572864) == 0) {
                        if (c6994qI.C(onValueChange)) {
                            i21 = 1048576;
                        } else {
                            i21 = 524288;
                        }
                        i12 |= i21;
                    }
                    if ((i12 & 599187) == 599186) {
                        if (i23 != 0) {
                            iVar3 = O0.i.a.f14365a;
                        } else {
                            iVar3 = iVar2;
                        }
                        if (i13 != 0) {
                            z12 = true;
                        }
                        if (i15 != 0) {
                            str3 = null;
                        } else {
                            str3 = str2;
                        }
                        int i2114 = 0;
                        if (i17 != 0) {
                            z13 = false;
                        }
                        if (i19 != 0) {
                            s12 = S0.f34355f;
                        } else {
                            s12 = s11;
                        }
                        c6994qI.P(1920005575);
                        if (str3 != null) {
                        }
                        c6994qI.Y(false);
                        O0.i iVarE6 = C2062f1.e(iVar3, 1.0f);
                        i22 = i12;
                        z14 = z12;
                        T0 t14 = new T0(i2114, 4, i2114, BR.elapsedTimeFormatted);
                        C6510u5 c6510u5AppleTextFieldColors6 = AppleTextFieldColorsKt.appleTextFieldColors(c6994qI, 0);
                        X body6 = AMSUIKitTheme.INSTANCE.getTypography(c6994qI, 6).getBody();
                        c6994qI.P(5004770);
                        if ((i22 & 3670016) == 1048576) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        objA = c6994qI.A();
                        if (z15) {
                            objA = new n1(onValueChange, 6);
                            c6994qI.t(objA);
                        } else {
                            objA = new n1(onValueChange, 6);
                            c6994qI.t(objA);
                        }
                        c6994qI.Y(false);
                        O0.i iVar10 = iVar3;
                        int i2115 = i22 << 3;
                        int i2116 = (i2115 & 7168) | (i22 & 14);
                        int i2117 = ((i22 >> 3) & 7168) | 12779520 | (i2115 & 3670016);
                        String str10 = str3;
                        boolean z112 = z13;
                        I5.a(phoneNumber, (l) objA, iVarE6, z14, body6, hVarC, z112, null, t14, s12, true, 0, 0, null, c6510u5AppleTextFieldColors6, c6994qI, i2116, i2117, 3956560);
                        z16 = z112;
                        s13 = s12;
                        iVar4 = iVar10;
                        str4 = str10;
                    } else {
                        if (i23 != 0) {
                            iVar3 = O0.i.a.f14365a;
                        } else {
                            iVar3 = iVar2;
                        }
                        if (i13 != 0) {
                            z12 = true;
                        }
                        if (i15 != 0) {
                            str3 = null;
                        } else {
                            str3 = str2;
                        }
                        int i2118 = 0;
                        if (i17 != 0) {
                            z13 = false;
                        }
                        if (i19 != 0) {
                            s12 = S0.f34355f;
                        } else {
                            s12 = s11;
                        }
                        c6994qI.P(1920005575);
                        if (str3 != null) {
                        }
                        c6994qI.Y(false);
                        O0.i iVarE7 = C2062f1.e(iVar3, 1.0f);
                        i22 = i12;
                        z14 = z12;
                        T0 t15 = new T0(i2118, 4, i2118, BR.elapsedTimeFormatted);
                        C6510u5 c6510u5AppleTextFieldColors7 = AppleTextFieldColorsKt.appleTextFieldColors(c6994qI, 0);
                        X body7 = AMSUIKitTheme.INSTANCE.getTypography(c6994qI, 6).getBody();
                        c6994qI.P(5004770);
                        if ((i22 & 3670016) == 1048576) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        objA = c6994qI.A();
                        if (z15) {
                            objA = new n1(onValueChange, 6);
                            c6994qI.t(objA);
                        } else {
                            objA = new n1(onValueChange, 6);
                            c6994qI.t(objA);
                        }
                        c6994qI.Y(false);
                        O0.i iVar11 = iVar3;
                        int i2119 = i22 << 3;
                        int i21110 = (i2119 & 7168) | (i22 & 14);
                        int i21111 = ((i22 >> 3) & 7168) | 12779520 | (i2119 & 3670016);
                        String str11 = str3;
                        boolean z113 = z13;
                        I5.a(phoneNumber, (l) objA, iVarE7, z14, body7, hVarC, z113, null, t15, s12, true, 0, 0, null, c6510u5AppleTextFieldColors7, c6994qI, i21110, i21111, 3956560);
                        z16 = z113;
                        s13 = s12;
                        iVar4 = iVar11;
                        str4 = str11;
                    }
                    s0A0 = c6994qI.a0();
                    if (s0A0 != null) {
                        s0A0.f85921d = new p() { // from class: com.apple.mediaservices.amsuikit.pageview.controls.d
                            @Override // p308oi.p
                            public final Object invoke(Object obj, Object obj2) {
                                int iIntValue = ((Integer) obj2).intValue();
                                String str12 = phoneNumber;
                                l lVar = onValueChange;
                                int i21112 = i10;
                                int i21113 = i11;
                                return PhoneNumberFieldKt.PhoneNumberField$lambda$4(str12, iVar4, z14, str4, z16, s13, lVar, i21112, i21113, (InterfaceC6988n) obj, iIntValue);
                            }
                        };
                    }
                }
                i12 |= 3072;
                str2 = str;
                i17 = i11 & 16;
                if (i17 != 0) {
                    if ((i10 & 24576) == 0) {
                        z13 = z11;
                        if (c6994qI.c(z13)) {
                            i18 = C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                        } else {
                            i18 = C.ROLE_FLAG_EASY_TO_READ;
                        }
                        i12 |= i18;
                    }
                    i19 = i11 & 32;
                    if (i19 != 0) {
                        if ((196608 & i10) == 0) {
                            s11 = s10;
                            if (c6994qI.O(s11)) {
                                i20 = 131072;
                            } else {
                                i20 = C.DEFAULT_BUFFER_SEGMENT_SIZE;
                            }
                            i12 |= i20;
                        }
                        if ((i11 & 64) != 0) {
                            i12 |= 1572864;
                        } else if ((i10 & 1572864) == 0) {
                            if (c6994qI.C(onValueChange)) {
                                i21 = 1048576;
                            } else {
                                i21 = 524288;
                            }
                            i12 |= i21;
                        }
                        if ((i12 & 599187) == 599186) {
                            if (i23 != 0) {
                                iVar3 = O0.i.a.f14365a;
                            } else {
                                iVar3 = iVar2;
                            }
                            if (i13 != 0) {
                                z12 = true;
                            }
                            if (i15 != 0) {
                                str3 = null;
                            } else {
                                str3 = str2;
                            }
                            int i21112 = 0;
                            if (i17 != 0) {
                                z13 = false;
                            }
                            if (i19 != 0) {
                                s12 = S0.f34355f;
                            } else {
                                s12 = s11;
                            }
                            c6994qI.P(1920005575);
                            if (str3 != null) {
                            }
                            c6994qI.Y(false);
                            O0.i iVarE8 = C2062f1.e(iVar3, 1.0f);
                            i22 = i12;
                            z14 = z12;
                            T0 t16 = new T0(i21112, 4, i21112, BR.elapsedTimeFormatted);
                            C6510u5 c6510u5AppleTextFieldColors8 = AppleTextFieldColorsKt.appleTextFieldColors(c6994qI, 0);
                            X body8 = AMSUIKitTheme.INSTANCE.getTypography(c6994qI, 6).getBody();
                            c6994qI.P(5004770);
                            if ((i22 & 3670016) == 1048576) {
                                z15 = true;
                            } else {
                                z15 = false;
                            }
                            objA = c6994qI.A();
                            if (z15) {
                                objA = new n1(onValueChange, 6);
                                c6994qI.t(objA);
                            } else {
                                objA = new n1(onValueChange, 6);
                                c6994qI.t(objA);
                            }
                            c6994qI.Y(false);
                            O0.i iVar12 = iVar3;
                            int i21113 = i22 << 3;
                            int i21114 = (i21113 & 7168) | (i22 & 14);
                            int i21115 = ((i22 >> 3) & 7168) | 12779520 | (i21113 & 3670016);
                            String str12 = str3;
                            boolean z114 = z13;
                            I5.a(phoneNumber, (l) objA, iVarE8, z14, body8, hVarC, z114, null, t16, s12, true, 0, 0, null, c6510u5AppleTextFieldColors8, c6994qI, i21114, i21115, 3956560);
                            z16 = z114;
                            s13 = s12;
                            iVar4 = iVar12;
                            str4 = str12;
                        } else {
                            if (i23 != 0) {
                                iVar3 = O0.i.a.f14365a;
                            } else {
                                iVar3 = iVar2;
                            }
                            if (i13 != 0) {
                                z12 = true;
                            }
                            if (i15 != 0) {
                                str3 = null;
                            } else {
                                str3 = str2;
                            }
                            int i21116 = 0;
                            if (i17 != 0) {
                                z13 = false;
                            }
                            if (i19 != 0) {
                                s12 = S0.f34355f;
                            } else {
                                s12 = s11;
                            }
                            c6994qI.P(1920005575);
                            if (str3 != null) {
                            }
                            c6994qI.Y(false);
                            O0.i iVarE9 = C2062f1.e(iVar3, 1.0f);
                            i22 = i12;
                            z14 = z12;
                            T0 t17 = new T0(i21116, 4, i21116, BR.elapsedTimeFormatted);
                            C6510u5 c6510u5AppleTextFieldColors9 = AppleTextFieldColorsKt.appleTextFieldColors(c6994qI, 0);
                            X body9 = AMSUIKitTheme.INSTANCE.getTypography(c6994qI, 6).getBody();
                            c6994qI.P(5004770);
                            if ((i22 & 3670016) == 1048576) {
                                z15 = true;
                            } else {
                                z15 = false;
                            }
                            objA = c6994qI.A();
                            if (z15) {
                                objA = new n1(onValueChange, 6);
                                c6994qI.t(objA);
                            } else {
                                objA = new n1(onValueChange, 6);
                                c6994qI.t(objA);
                            }
                            c6994qI.Y(false);
                            O0.i iVar13 = iVar3;
                            int i21117 = i22 << 3;
                            int i21118 = (i21117 & 7168) | (i22 & 14);
                            int i21119 = ((i22 >> 3) & 7168) | 12779520 | (i21117 & 3670016);
                            String str13 = str3;
                            boolean z115 = z13;
                            I5.a(phoneNumber, (l) objA, iVarE9, z14, body9, hVarC, z115, null, t17, s12, true, 0, 0, null, c6510u5AppleTextFieldColors9, c6994qI, i21118, i21119, 3956560);
                            z16 = z115;
                            s13 = s12;
                            iVar4 = iVar13;
                            str4 = str13;
                        }
                        s0A0 = c6994qI.a0();
                        if (s0A0 != null) {
                            s0A0.f85921d = new p() { // from class: com.apple.mediaservices.amsuikit.pageview.controls.d
                                @Override // p308oi.p
                                public final Object invoke(Object obj, Object obj2) {
                                    int iIntValue = ((Integer) obj2).intValue();
                                    String str14 = phoneNumber;
                                    l lVar = onValueChange;
                                    int i211110 = i10;
                                    int i211111 = i11;
                                    return PhoneNumberFieldKt.PhoneNumberField$lambda$4(str14, iVar4, z14, str4, z16, s13, lVar, i211110, i211111, (InterfaceC6988n) obj, iIntValue);
                                }
                            };
                        }
                    }
                    i12 |= 196608;
                    s11 = s10;
                    if ((i11 & 64) != 0) {
                        i12 |= 1572864;
                    } else if ((i10 & 1572864) == 0) {
                        if (c6994qI.C(onValueChange)) {
                            i21 = 1048576;
                        } else {
                            i21 = 524288;
                        }
                        i12 |= i21;
                    }
                    if ((i12 & 599187) == 599186) {
                        if (i23 != 0) {
                            iVar3 = O0.i.a.f14365a;
                        } else {
                            iVar3 = iVar2;
                        }
                        if (i13 != 0) {
                            z12 = true;
                        }
                        if (i15 != 0) {
                            str3 = null;
                        } else {
                            str3 = str2;
                        }
                        int i211110 = 0;
                        if (i17 != 0) {
                            z13 = false;
                        }
                        if (i19 != 0) {
                            s12 = S0.f34355f;
                        } else {
                            s12 = s11;
                        }
                        c6994qI.P(1920005575);
                        if (str3 != null) {
                        }
                        c6994qI.Y(false);
                        O0.i iVarE10 = C2062f1.e(iVar3, 1.0f);
                        i22 = i12;
                        z14 = z12;
                        T0 t18 = new T0(i211110, 4, i211110, BR.elapsedTimeFormatted);
                        C6510u5 c6510u5AppleTextFieldColors10 = AppleTextFieldColorsKt.appleTextFieldColors(c6994qI, 0);
                        X body10 = AMSUIKitTheme.INSTANCE.getTypography(c6994qI, 6).getBody();
                        c6994qI.P(5004770);
                        if ((i22 & 3670016) == 1048576) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        objA = c6994qI.A();
                        if (z15) {
                            objA = new n1(onValueChange, 6);
                            c6994qI.t(objA);
                        } else {
                            objA = new n1(onValueChange, 6);
                            c6994qI.t(objA);
                        }
                        c6994qI.Y(false);
                        O0.i iVar14 = iVar3;
                        int i211111 = i22 << 3;
                        int i211112 = (i211111 & 7168) | (i22 & 14);
                        int i211113 = ((i22 >> 3) & 7168) | 12779520 | (i211111 & 3670016);
                        String str14 = str3;
                        boolean z116 = z13;
                        I5.a(phoneNumber, (l) objA, iVarE10, z14, body10, hVarC, z116, null, t18, s12, true, 0, 0, null, c6510u5AppleTextFieldColors10, c6994qI, i211112, i211113, 3956560);
                        z16 = z116;
                        s13 = s12;
                        iVar4 = iVar14;
                        str4 = str14;
                    } else {
                        if (i23 != 0) {
                            iVar3 = O0.i.a.f14365a;
                        } else {
                            iVar3 = iVar2;
                        }
                        if (i13 != 0) {
                            z12 = true;
                        }
                        if (i15 != 0) {
                            str3 = null;
                        } else {
                            str3 = str2;
                        }
                        int i211114 = 0;
                        if (i17 != 0) {
                            z13 = false;
                        }
                        if (i19 != 0) {
                            s12 = S0.f34355f;
                        } else {
                            s12 = s11;
                        }
                        c6994qI.P(1920005575);
                        if (str3 != null) {
                        }
                        c6994qI.Y(false);
                        O0.i iVarE11 = C2062f1.e(iVar3, 1.0f);
                        i22 = i12;
                        z14 = z12;
                        T0 t19 = new T0(i211114, 4, i211114, BR.elapsedTimeFormatted);
                        C6510u5 c6510u5AppleTextFieldColors11 = AppleTextFieldColorsKt.appleTextFieldColors(c6994qI, 0);
                        X body11 = AMSUIKitTheme.INSTANCE.getTypography(c6994qI, 6).getBody();
                        c6994qI.P(5004770);
                        if ((i22 & 3670016) == 1048576) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        objA = c6994qI.A();
                        if (z15) {
                            objA = new n1(onValueChange, 6);
                            c6994qI.t(objA);
                        } else {
                            objA = new n1(onValueChange, 6);
                            c6994qI.t(objA);
                        }
                        c6994qI.Y(false);
                        O0.i iVar15 = iVar3;
                        int i211115 = i22 << 3;
                        int i211116 = (i211115 & 7168) | (i22 & 14);
                        int i211117 = ((i22 >> 3) & 7168) | 12779520 | (i211115 & 3670016);
                        String str15 = str3;
                        boolean z117 = z13;
                        I5.a(phoneNumber, (l) objA, iVarE11, z14, body11, hVarC, z117, null, t19, s12, true, 0, 0, null, c6510u5AppleTextFieldColors11, c6994qI, i211116, i211117, 3956560);
                        z16 = z117;
                        s13 = s12;
                        iVar4 = iVar15;
                        str4 = str15;
                    }
                    s0A0 = c6994qI.a0();
                    if (s0A0 != null) {
                        s0A0.f85921d = new p() { // from class: com.apple.mediaservices.amsuikit.pageview.controls.d
                            @Override // p308oi.p
                            public final Object invoke(Object obj, Object obj2) {
                                int iIntValue = ((Integer) obj2).intValue();
                                String str16 = phoneNumber;
                                l lVar = onValueChange;
                                int i211118 = i10;
                                int i211119 = i11;
                                return PhoneNumberFieldKt.PhoneNumberField$lambda$4(str16, iVar4, z14, str4, z16, s13, lVar, i211118, i211119, (InterfaceC6988n) obj, iIntValue);
                            }
                        };
                    }
                }
                i12 |= 24576;
                z13 = z11;
                i19 = i11 & 32;
                if (i19 != 0) {
                    if ((196608 & i10) == 0) {
                        s11 = s10;
                        if (c6994qI.O(s11)) {
                            i20 = 131072;
                        } else {
                            i20 = C.DEFAULT_BUFFER_SEGMENT_SIZE;
                        }
                        i12 |= i20;
                    }
                    if ((i11 & 64) != 0) {
                        i12 |= 1572864;
                    } else if ((i10 & 1572864) == 0) {
                        if (c6994qI.C(onValueChange)) {
                            i21 = 1048576;
                        } else {
                            i21 = 524288;
                        }
                        i12 |= i21;
                    }
                    if ((i12 & 599187) == 599186) {
                        if (i23 != 0) {
                            iVar3 = O0.i.a.f14365a;
                        } else {
                            iVar3 = iVar2;
                        }
                        if (i13 != 0) {
                            z12 = true;
                        }
                        if (i15 != 0) {
                            str3 = null;
                        } else {
                            str3 = str2;
                        }
                        int i211118 = 0;
                        if (i17 != 0) {
                            z13 = false;
                        }
                        if (i19 != 0) {
                            s12 = S0.f34355f;
                        } else {
                            s12 = s11;
                        }
                        c6994qI.P(1920005575);
                        if (str3 != null) {
                        }
                        c6994qI.Y(false);
                        O0.i iVarE12 = C2062f1.e(iVar3, 1.0f);
                        i22 = i12;
                        z14 = z12;
                        T0 t110 = new T0(i211118, 4, i211118, BR.elapsedTimeFormatted);
                        C6510u5 c6510u5AppleTextFieldColors12 = AppleTextFieldColorsKt.appleTextFieldColors(c6994qI, 0);
                        X body12 = AMSUIKitTheme.INSTANCE.getTypography(c6994qI, 6).getBody();
                        c6994qI.P(5004770);
                        if ((i22 & 3670016) == 1048576) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        objA = c6994qI.A();
                        if (z15) {
                            objA = new n1(onValueChange, 6);
                            c6994qI.t(objA);
                        } else {
                            objA = new n1(onValueChange, 6);
                            c6994qI.t(objA);
                        }
                        c6994qI.Y(false);
                        O0.i iVar16 = iVar3;
                        int i211119 = i22 << 3;
                        int i2111110 = (i211119 & 7168) | (i22 & 14);
                        int i2111111 = ((i22 >> 3) & 7168) | 12779520 | (i211119 & 3670016);
                        String str16 = str3;
                        boolean z118 = z13;
                        I5.a(phoneNumber, (l) objA, iVarE12, z14, body12, hVarC, z118, null, t110, s12, true, 0, 0, null, c6510u5AppleTextFieldColors12, c6994qI, i2111110, i2111111, 3956560);
                        z16 = z118;
                        s13 = s12;
                        iVar4 = iVar16;
                        str4 = str16;
                    } else {
                        if (i23 != 0) {
                            iVar3 = O0.i.a.f14365a;
                        } else {
                            iVar3 = iVar2;
                        }
                        if (i13 != 0) {
                            z12 = true;
                        }
                        if (i15 != 0) {
                            str3 = null;
                        } else {
                            str3 = str2;
                        }
                        int i2111112 = 0;
                        if (i17 != 0) {
                            z13 = false;
                        }
                        if (i19 != 0) {
                            s12 = S0.f34355f;
                        } else {
                            s12 = s11;
                        }
                        c6994qI.P(1920005575);
                        if (str3 != null) {
                        }
                        c6994qI.Y(false);
                        O0.i iVarE13 = C2062f1.e(iVar3, 1.0f);
                        i22 = i12;
                        z14 = z12;
                        T0 t111 = new T0(i2111112, 4, i2111112, BR.elapsedTimeFormatted);
                        C6510u5 c6510u5AppleTextFieldColors13 = AppleTextFieldColorsKt.appleTextFieldColors(c6994qI, 0);
                        X body13 = AMSUIKitTheme.INSTANCE.getTypography(c6994qI, 6).getBody();
                        c6994qI.P(5004770);
                        if ((i22 & 3670016) == 1048576) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        objA = c6994qI.A();
                        if (z15) {
                            objA = new n1(onValueChange, 6);
                            c6994qI.t(objA);
                        } else {
                            objA = new n1(onValueChange, 6);
                            c6994qI.t(objA);
                        }
                        c6994qI.Y(false);
                        O0.i iVar17 = iVar3;
                        int i2111113 = i22 << 3;
                        int i2111114 = (i2111113 & 7168) | (i22 & 14);
                        int i2111115 = ((i22 >> 3) & 7168) | 12779520 | (i2111113 & 3670016);
                        String str17 = str3;
                        boolean z119 = z13;
                        I5.a(phoneNumber, (l) objA, iVarE13, z14, body13, hVarC, z119, null, t111, s12, true, 0, 0, null, c6510u5AppleTextFieldColors13, c6994qI, i2111114, i2111115, 3956560);
                        z16 = z119;
                        s13 = s12;
                        iVar4 = iVar17;
                        str4 = str17;
                    }
                    s0A0 = c6994qI.a0();
                    if (s0A0 != null) {
                        s0A0.f85921d = new p() { // from class: com.apple.mediaservices.amsuikit.pageview.controls.d
                            @Override // p308oi.p
                            public final Object invoke(Object obj, Object obj2) {
                                int iIntValue = ((Integer) obj2).intValue();
                                String str18 = phoneNumber;
                                l lVar = onValueChange;
                                int i2111116 = i10;
                                int i2111117 = i11;
                                return PhoneNumberFieldKt.PhoneNumberField$lambda$4(str18, iVar4, z14, str4, z16, s13, lVar, i2111116, i2111117, (InterfaceC6988n) obj, iIntValue);
                            }
                        };
                    }
                }
                i12 |= 196608;
                s11 = s10;
                if ((i11 & 64) != 0) {
                    i12 |= 1572864;
                } else if ((i10 & 1572864) == 0) {
                    if (c6994qI.C(onValueChange)) {
                        i21 = 1048576;
                    } else {
                        i21 = 524288;
                    }
                    i12 |= i21;
                }
                if ((i12 & 599187) == 599186) {
                    if (i23 != 0) {
                        iVar3 = O0.i.a.f14365a;
                    } else {
                        iVar3 = iVar2;
                    }
                    if (i13 != 0) {
                        z12 = true;
                    }
                    if (i15 != 0) {
                        str3 = null;
                    } else {
                        str3 = str2;
                    }
                    int i2111116 = 0;
                    if (i17 != 0) {
                        z13 = false;
                    }
                    if (i19 != 0) {
                        s12 = S0.f34355f;
                    } else {
                        s12 = s11;
                    }
                    c6994qI.P(1920005575);
                    if (str3 != null) {
                    }
                    c6994qI.Y(false);
                    O0.i iVarE14 = C2062f1.e(iVar3, 1.0f);
                    i22 = i12;
                    z14 = z12;
                    T0 t112 = new T0(i2111116, 4, i2111116, BR.elapsedTimeFormatted);
                    C6510u5 c6510u5AppleTextFieldColors14 = AppleTextFieldColorsKt.appleTextFieldColors(c6994qI, 0);
                    X body14 = AMSUIKitTheme.INSTANCE.getTypography(c6994qI, 6).getBody();
                    c6994qI.P(5004770);
                    if ((i22 & 3670016) == 1048576) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    objA = c6994qI.A();
                    if (z15) {
                        objA = new n1(onValueChange, 6);
                        c6994qI.t(objA);
                    } else {
                        objA = new n1(onValueChange, 6);
                        c6994qI.t(objA);
                    }
                    c6994qI.Y(false);
                    O0.i iVar18 = iVar3;
                    int i2111117 = i22 << 3;
                    int i2111118 = (i2111117 & 7168) | (i22 & 14);
                    int i2111119 = ((i22 >> 3) & 7168) | 12779520 | (i2111117 & 3670016);
                    String str18 = str3;
                    boolean z1110 = z13;
                    I5.a(phoneNumber, (l) objA, iVarE14, z14, body14, hVarC, z1110, null, t112, s12, true, 0, 0, null, c6510u5AppleTextFieldColors14, c6994qI, i2111118, i2111119, 3956560);
                    z16 = z1110;
                    s13 = s12;
                    iVar4 = iVar18;
                    str4 = str18;
                } else {
                    if (i23 != 0) {
                        iVar3 = O0.i.a.f14365a;
                    } else {
                        iVar3 = iVar2;
                    }
                    if (i13 != 0) {
                        z12 = true;
                    }
                    if (i15 != 0) {
                        str3 = null;
                    } else {
                        str3 = str2;
                    }
                    int i21111110 = 0;
                    if (i17 != 0) {
                        z13 = false;
                    }
                    if (i19 != 0) {
                        s12 = S0.f34355f;
                    } else {
                        s12 = s11;
                    }
                    c6994qI.P(1920005575);
                    if (str3 != null) {
                    }
                    c6994qI.Y(false);
                    O0.i iVarE15 = C2062f1.e(iVar3, 1.0f);
                    i22 = i12;
                    z14 = z12;
                    T0 t113 = new T0(i21111110, 4, i21111110, BR.elapsedTimeFormatted);
                    C6510u5 c6510u5AppleTextFieldColors15 = AppleTextFieldColorsKt.appleTextFieldColors(c6994qI, 0);
                    X body15 = AMSUIKitTheme.INSTANCE.getTypography(c6994qI, 6).getBody();
                    c6994qI.P(5004770);
                    if ((i22 & 3670016) == 1048576) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    objA = c6994qI.A();
                    if (z15) {
                        objA = new n1(onValueChange, 6);
                        c6994qI.t(objA);
                    } else {
                        objA = new n1(onValueChange, 6);
                        c6994qI.t(objA);
                    }
                    c6994qI.Y(false);
                    O0.i iVar19 = iVar3;
                    int i21111111 = i22 << 3;
                    int i21111112 = (i21111111 & 7168) | (i22 & 14);
                    int i21111113 = ((i22 >> 3) & 7168) | 12779520 | (i21111111 & 3670016);
                    String str19 = str3;
                    boolean z1111 = z13;
                    I5.a(phoneNumber, (l) objA, iVarE15, z14, body15, hVarC, z1111, null, t113, s12, true, 0, 0, null, c6510u5AppleTextFieldColors15, c6994qI, i21111112, i21111113, 3956560);
                    z16 = z1111;
                    s13 = s12;
                    iVar4 = iVar19;
                    str4 = str19;
                }
                s0A0 = c6994qI.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p() { // from class: com.apple.mediaservices.amsuikit.pageview.controls.d
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            int iIntValue = ((Integer) obj2).intValue();
                            String str110 = phoneNumber;
                            l lVar = onValueChange;
                            int i21111114 = i10;
                            int i21111115 = i11;
                            return PhoneNumberFieldKt.PhoneNumberField$lambda$4(str110, iVar4, z14, str4, z16, s13, lVar, i21111114, i21111115, (InterfaceC6988n) obj, iIntValue);
                        }
                    };
                }
            }
            i12 |= BR.showDescription;
            z12 = z10;
            i15 = i11 & 8;
            if (i15 != 0) {
                if ((i10 & 3072) == 0) {
                    str2 = str;
                    if (c6994qI.O(str2)) {
                        i16 = C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                    } else {
                        i16 = 1024;
                    }
                    i12 |= i16;
                }
                i17 = i11 & 16;
                if (i17 != 0) {
                    if ((i10 & 24576) == 0) {
                        z13 = z11;
                        if (c6994qI.c(z13)) {
                            i18 = C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                        } else {
                            i18 = C.ROLE_FLAG_EASY_TO_READ;
                        }
                        i12 |= i18;
                    }
                    i19 = i11 & 32;
                    if (i19 != 0) {
                        if ((196608 & i10) == 0) {
                            s11 = s10;
                            if (c6994qI.O(s11)) {
                                i20 = 131072;
                            } else {
                                i20 = C.DEFAULT_BUFFER_SEGMENT_SIZE;
                            }
                            i12 |= i20;
                        }
                        if ((i11 & 64) != 0) {
                            i12 |= 1572864;
                        } else if ((i10 & 1572864) == 0) {
                            if (c6994qI.C(onValueChange)) {
                                i21 = 1048576;
                            } else {
                                i21 = 524288;
                            }
                            i12 |= i21;
                        }
                        if ((i12 & 599187) == 599186) {
                            if (i23 != 0) {
                                iVar3 = O0.i.a.f14365a;
                            } else {
                                iVar3 = iVar2;
                            }
                            if (i13 != 0) {
                                z12 = true;
                            }
                            if (i15 != 0) {
                                str3 = null;
                            } else {
                                str3 = str2;
                            }
                            int i21111114 = 0;
                            if (i17 != 0) {
                                z13 = false;
                            }
                            if (i19 != 0) {
                                s12 = S0.f34355f;
                            } else {
                                s12 = s11;
                            }
                            c6994qI.P(1920005575);
                            if (str3 != null) {
                            }
                            c6994qI.Y(false);
                            O0.i iVarE16 = C2062f1.e(iVar3, 1.0f);
                            i22 = i12;
                            z14 = z12;
                            T0 t114 = new T0(i21111114, 4, i21111114, BR.elapsedTimeFormatted);
                            C6510u5 c6510u5AppleTextFieldColors16 = AppleTextFieldColorsKt.appleTextFieldColors(c6994qI, 0);
                            X body16 = AMSUIKitTheme.INSTANCE.getTypography(c6994qI, 6).getBody();
                            c6994qI.P(5004770);
                            if ((i22 & 3670016) == 1048576) {
                                z15 = true;
                            } else {
                                z15 = false;
                            }
                            objA = c6994qI.A();
                            if (z15) {
                                objA = new n1(onValueChange, 6);
                                c6994qI.t(objA);
                            } else {
                                objA = new n1(onValueChange, 6);
                                c6994qI.t(objA);
                            }
                            c6994qI.Y(false);
                            O0.i iVar110 = iVar3;
                            int i21111115 = i22 << 3;
                            int i21111116 = (i21111115 & 7168) | (i22 & 14);
                            int i21111117 = ((i22 >> 3) & 7168) | 12779520 | (i21111115 & 3670016);
                            String str110 = str3;
                            boolean z1112 = z13;
                            I5.a(phoneNumber, (l) objA, iVarE16, z14, body16, hVarC, z1112, null, t114, s12, true, 0, 0, null, c6510u5AppleTextFieldColors16, c6994qI, i21111116, i21111117, 3956560);
                            z16 = z1112;
                            s13 = s12;
                            iVar4 = iVar110;
                            str4 = str110;
                        } else {
                            if (i23 != 0) {
                                iVar3 = O0.i.a.f14365a;
                            } else {
                                iVar3 = iVar2;
                            }
                            if (i13 != 0) {
                                z12 = true;
                            }
                            if (i15 != 0) {
                                str3 = null;
                            } else {
                                str3 = str2;
                            }
                            int i21111118 = 0;
                            if (i17 != 0) {
                                z13 = false;
                            }
                            if (i19 != 0) {
                                s12 = S0.f34355f;
                            } else {
                                s12 = s11;
                            }
                            c6994qI.P(1920005575);
                            if (str3 != null) {
                            }
                            c6994qI.Y(false);
                            O0.i iVarE17 = C2062f1.e(iVar3, 1.0f);
                            i22 = i12;
                            z14 = z12;
                            T0 t115 = new T0(i21111118, 4, i21111118, BR.elapsedTimeFormatted);
                            C6510u5 c6510u5AppleTextFieldColors17 = AppleTextFieldColorsKt.appleTextFieldColors(c6994qI, 0);
                            X body17 = AMSUIKitTheme.INSTANCE.getTypography(c6994qI, 6).getBody();
                            c6994qI.P(5004770);
                            if ((i22 & 3670016) == 1048576) {
                                z15 = true;
                            } else {
                                z15 = false;
                            }
                            objA = c6994qI.A();
                            if (z15) {
                                objA = new n1(onValueChange, 6);
                                c6994qI.t(objA);
                            } else {
                                objA = new n1(onValueChange, 6);
                                c6994qI.t(objA);
                            }
                            c6994qI.Y(false);
                            O0.i iVar111 = iVar3;
                            int i21111119 = i22 << 3;
                            int i211111110 = (i21111119 & 7168) | (i22 & 14);
                            int i211111111 = ((i22 >> 3) & 7168) | 12779520 | (i21111119 & 3670016);
                            String str111 = str3;
                            boolean z1113 = z13;
                            I5.a(phoneNumber, (l) objA, iVarE17, z14, body17, hVarC, z1113, null, t115, s12, true, 0, 0, null, c6510u5AppleTextFieldColors17, c6994qI, i211111110, i211111111, 3956560);
                            z16 = z1113;
                            s13 = s12;
                            iVar4 = iVar111;
                            str4 = str111;
                        }
                        s0A0 = c6994qI.a0();
                        if (s0A0 != null) {
                            s0A0.f85921d = new p() { // from class: com.apple.mediaservices.amsuikit.pageview.controls.d
                                @Override // p308oi.p
                                public final Object invoke(Object obj, Object obj2) {
                                    int iIntValue = ((Integer) obj2).intValue();
                                    String str112 = phoneNumber;
                                    l lVar = onValueChange;
                                    int i211111112 = i10;
                                    int i211111113 = i11;
                                    return PhoneNumberFieldKt.PhoneNumberField$lambda$4(str112, iVar4, z14, str4, z16, s13, lVar, i211111112, i211111113, (InterfaceC6988n) obj, iIntValue);
                                }
                            };
                        }
                    }
                    i12 |= 196608;
                    s11 = s10;
                    if ((i11 & 64) != 0) {
                        i12 |= 1572864;
                    } else if ((i10 & 1572864) == 0) {
                        if (c6994qI.C(onValueChange)) {
                            i21 = 1048576;
                        } else {
                            i21 = 524288;
                        }
                        i12 |= i21;
                    }
                    if ((i12 & 599187) == 599186) {
                        if (i23 != 0) {
                            iVar3 = O0.i.a.f14365a;
                        } else {
                            iVar3 = iVar2;
                        }
                        if (i13 != 0) {
                            z12 = true;
                        }
                        if (i15 != 0) {
                            str3 = null;
                        } else {
                            str3 = str2;
                        }
                        int i211111112 = 0;
                        if (i17 != 0) {
                            z13 = false;
                        }
                        if (i19 != 0) {
                            s12 = S0.f34355f;
                        } else {
                            s12 = s11;
                        }
                        c6994qI.P(1920005575);
                        if (str3 != null) {
                        }
                        c6994qI.Y(false);
                        O0.i iVarE18 = C2062f1.e(iVar3, 1.0f);
                        i22 = i12;
                        z14 = z12;
                        T0 t116 = new T0(i211111112, 4, i211111112, BR.elapsedTimeFormatted);
                        C6510u5 c6510u5AppleTextFieldColors18 = AppleTextFieldColorsKt.appleTextFieldColors(c6994qI, 0);
                        X body18 = AMSUIKitTheme.INSTANCE.getTypography(c6994qI, 6).getBody();
                        c6994qI.P(5004770);
                        if ((i22 & 3670016) == 1048576) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        objA = c6994qI.A();
                        if (z15) {
                            objA = new n1(onValueChange, 6);
                            c6994qI.t(objA);
                        } else {
                            objA = new n1(onValueChange, 6);
                            c6994qI.t(objA);
                        }
                        c6994qI.Y(false);
                        O0.i iVar112 = iVar3;
                        int i211111113 = i22 << 3;
                        int i211111114 = (i211111113 & 7168) | (i22 & 14);
                        int i211111115 = ((i22 >> 3) & 7168) | 12779520 | (i211111113 & 3670016);
                        String str112 = str3;
                        boolean z1114 = z13;
                        I5.a(phoneNumber, (l) objA, iVarE18, z14, body18, hVarC, z1114, null, t116, s12, true, 0, 0, null, c6510u5AppleTextFieldColors18, c6994qI, i211111114, i211111115, 3956560);
                        z16 = z1114;
                        s13 = s12;
                        iVar4 = iVar112;
                        str4 = str112;
                    } else {
                        if (i23 != 0) {
                            iVar3 = O0.i.a.f14365a;
                        } else {
                            iVar3 = iVar2;
                        }
                        if (i13 != 0) {
                            z12 = true;
                        }
                        if (i15 != 0) {
                            str3 = null;
                        } else {
                            str3 = str2;
                        }
                        int i211111116 = 0;
                        if (i17 != 0) {
                            z13 = false;
                        }
                        if (i19 != 0) {
                            s12 = S0.f34355f;
                        } else {
                            s12 = s11;
                        }
                        c6994qI.P(1920005575);
                        if (str3 != null) {
                        }
                        c6994qI.Y(false);
                        O0.i iVarE19 = C2062f1.e(iVar3, 1.0f);
                        i22 = i12;
                        z14 = z12;
                        T0 t117 = new T0(i211111116, 4, i211111116, BR.elapsedTimeFormatted);
                        C6510u5 c6510u5AppleTextFieldColors19 = AppleTextFieldColorsKt.appleTextFieldColors(c6994qI, 0);
                        X body19 = AMSUIKitTheme.INSTANCE.getTypography(c6994qI, 6).getBody();
                        c6994qI.P(5004770);
                        if ((i22 & 3670016) == 1048576) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        objA = c6994qI.A();
                        if (z15) {
                            objA = new n1(onValueChange, 6);
                            c6994qI.t(objA);
                        } else {
                            objA = new n1(onValueChange, 6);
                            c6994qI.t(objA);
                        }
                        c6994qI.Y(false);
                        O0.i iVar113 = iVar3;
                        int i211111117 = i22 << 3;
                        int i211111118 = (i211111117 & 7168) | (i22 & 14);
                        int i211111119 = ((i22 >> 3) & 7168) | 12779520 | (i211111117 & 3670016);
                        String str113 = str3;
                        boolean z1115 = z13;
                        I5.a(phoneNumber, (l) objA, iVarE19, z14, body19, hVarC, z1115, null, t117, s12, true, 0, 0, null, c6510u5AppleTextFieldColors19, c6994qI, i211111118, i211111119, 3956560);
                        z16 = z1115;
                        s13 = s12;
                        iVar4 = iVar113;
                        str4 = str113;
                    }
                    s0A0 = c6994qI.a0();
                    if (s0A0 != null) {
                        s0A0.f85921d = new p() { // from class: com.apple.mediaservices.amsuikit.pageview.controls.d
                            @Override // p308oi.p
                            public final Object invoke(Object obj, Object obj2) {
                                int iIntValue = ((Integer) obj2).intValue();
                                String str114 = phoneNumber;
                                l lVar = onValueChange;
                                int i2111111110 = i10;
                                int i2111111111 = i11;
                                return PhoneNumberFieldKt.PhoneNumberField$lambda$4(str114, iVar4, z14, str4, z16, s13, lVar, i2111111110, i2111111111, (InterfaceC6988n) obj, iIntValue);
                            }
                        };
                    }
                }
                i12 |= 24576;
                z13 = z11;
                i19 = i11 & 32;
                if (i19 != 0) {
                    if ((196608 & i10) == 0) {
                        s11 = s10;
                        if (c6994qI.O(s11)) {
                            i20 = 131072;
                        } else {
                            i20 = C.DEFAULT_BUFFER_SEGMENT_SIZE;
                        }
                        i12 |= i20;
                    }
                    if ((i11 & 64) != 0) {
                        i12 |= 1572864;
                    } else if ((i10 & 1572864) == 0) {
                        if (c6994qI.C(onValueChange)) {
                            i21 = 1048576;
                        } else {
                            i21 = 524288;
                        }
                        i12 |= i21;
                    }
                    if ((i12 & 599187) == 599186) {
                        if (i23 != 0) {
                            iVar3 = O0.i.a.f14365a;
                        } else {
                            iVar3 = iVar2;
                        }
                        if (i13 != 0) {
                            z12 = true;
                        }
                        if (i15 != 0) {
                            str3 = null;
                        } else {
                            str3 = str2;
                        }
                        int i2111111110 = 0;
                        if (i17 != 0) {
                            z13 = false;
                        }
                        if (i19 != 0) {
                            s12 = S0.f34355f;
                        } else {
                            s12 = s11;
                        }
                        c6994qI.P(1920005575);
                        if (str3 != null) {
                        }
                        c6994qI.Y(false);
                        O0.i iVarE110 = C2062f1.e(iVar3, 1.0f);
                        i22 = i12;
                        z14 = z12;
                        T0 t118 = new T0(i2111111110, 4, i2111111110, BR.elapsedTimeFormatted);
                        C6510u5 c6510u5AppleTextFieldColors110 = AppleTextFieldColorsKt.appleTextFieldColors(c6994qI, 0);
                        X body110 = AMSUIKitTheme.INSTANCE.getTypography(c6994qI, 6).getBody();
                        c6994qI.P(5004770);
                        if ((i22 & 3670016) == 1048576) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        objA = c6994qI.A();
                        if (z15) {
                            objA = new n1(onValueChange, 6);
                            c6994qI.t(objA);
                        } else {
                            objA = new n1(onValueChange, 6);
                            c6994qI.t(objA);
                        }
                        c6994qI.Y(false);
                        O0.i iVar114 = iVar3;
                        int i2111111111 = i22 << 3;
                        int i2111111112 = (i2111111111 & 7168) | (i22 & 14);
                        int i2111111113 = ((i22 >> 3) & 7168) | 12779520 | (i2111111111 & 3670016);
                        String str114 = str3;
                        boolean z1116 = z13;
                        I5.a(phoneNumber, (l) objA, iVarE110, z14, body110, hVarC, z1116, null, t118, s12, true, 0, 0, null, c6510u5AppleTextFieldColors110, c6994qI, i2111111112, i2111111113, 3956560);
                        z16 = z1116;
                        s13 = s12;
                        iVar4 = iVar114;
                        str4 = str114;
                    } else {
                        if (i23 != 0) {
                            iVar3 = O0.i.a.f14365a;
                        } else {
                            iVar3 = iVar2;
                        }
                        if (i13 != 0) {
                            z12 = true;
                        }
                        if (i15 != 0) {
                            str3 = null;
                        } else {
                            str3 = str2;
                        }
                        int i2111111114 = 0;
                        if (i17 != 0) {
                            z13 = false;
                        }
                        if (i19 != 0) {
                            s12 = S0.f34355f;
                        } else {
                            s12 = s11;
                        }
                        c6994qI.P(1920005575);
                        if (str3 != null) {
                        }
                        c6994qI.Y(false);
                        O0.i iVarE111 = C2062f1.e(iVar3, 1.0f);
                        i22 = i12;
                        z14 = z12;
                        T0 t119 = new T0(i2111111114, 4, i2111111114, BR.elapsedTimeFormatted);
                        C6510u5 c6510u5AppleTextFieldColors111 = AppleTextFieldColorsKt.appleTextFieldColors(c6994qI, 0);
                        X body111 = AMSUIKitTheme.INSTANCE.getTypography(c6994qI, 6).getBody();
                        c6994qI.P(5004770);
                        if ((i22 & 3670016) == 1048576) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        objA = c6994qI.A();
                        if (z15) {
                            objA = new n1(onValueChange, 6);
                            c6994qI.t(objA);
                        } else {
                            objA = new n1(onValueChange, 6);
                            c6994qI.t(objA);
                        }
                        c6994qI.Y(false);
                        O0.i iVar115 = iVar3;
                        int i2111111115 = i22 << 3;
                        int i2111111116 = (i2111111115 & 7168) | (i22 & 14);
                        int i2111111117 = ((i22 >> 3) & 7168) | 12779520 | (i2111111115 & 3670016);
                        String str115 = str3;
                        boolean z1117 = z13;
                        I5.a(phoneNumber, (l) objA, iVarE111, z14, body111, hVarC, z1117, null, t119, s12, true, 0, 0, null, c6510u5AppleTextFieldColors111, c6994qI, i2111111116, i2111111117, 3956560);
                        z16 = z1117;
                        s13 = s12;
                        iVar4 = iVar115;
                        str4 = str115;
                    }
                    s0A0 = c6994qI.a0();
                    if (s0A0 != null) {
                        s0A0.f85921d = new p() { // from class: com.apple.mediaservices.amsuikit.pageview.controls.d
                            @Override // p308oi.p
                            public final Object invoke(Object obj, Object obj2) {
                                int iIntValue = ((Integer) obj2).intValue();
                                String str116 = phoneNumber;
                                l lVar = onValueChange;
                                int i2111111118 = i10;
                                int i2111111119 = i11;
                                return PhoneNumberFieldKt.PhoneNumberField$lambda$4(str116, iVar4, z14, str4, z16, s13, lVar, i2111111118, i2111111119, (InterfaceC6988n) obj, iIntValue);
                            }
                        };
                    }
                }
                i12 |= 196608;
                s11 = s10;
                if ((i11 & 64) != 0) {
                    i12 |= 1572864;
                } else if ((i10 & 1572864) == 0) {
                    if (c6994qI.C(onValueChange)) {
                        i21 = 1048576;
                    } else {
                        i21 = 524288;
                    }
                    i12 |= i21;
                }
                if ((i12 & 599187) == 599186) {
                    if (i23 != 0) {
                        iVar3 = O0.i.a.f14365a;
                    } else {
                        iVar3 = iVar2;
                    }
                    if (i13 != 0) {
                        z12 = true;
                    }
                    if (i15 != 0) {
                        str3 = null;
                    } else {
                        str3 = str2;
                    }
                    int i2111111118 = 0;
                    if (i17 != 0) {
                        z13 = false;
                    }
                    if (i19 != 0) {
                        s12 = S0.f34355f;
                    } else {
                        s12 = s11;
                    }
                    c6994qI.P(1920005575);
                    if (str3 != null) {
                    }
                    c6994qI.Y(false);
                    O0.i iVarE112 = C2062f1.e(iVar3, 1.0f);
                    i22 = i12;
                    z14 = z12;
                    T0 t1110 = new T0(i2111111118, 4, i2111111118, BR.elapsedTimeFormatted);
                    C6510u5 c6510u5AppleTextFieldColors112 = AppleTextFieldColorsKt.appleTextFieldColors(c6994qI, 0);
                    X body112 = AMSUIKitTheme.INSTANCE.getTypography(c6994qI, 6).getBody();
                    c6994qI.P(5004770);
                    if ((i22 & 3670016) == 1048576) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    objA = c6994qI.A();
                    if (z15) {
                        objA = new n1(onValueChange, 6);
                        c6994qI.t(objA);
                    } else {
                        objA = new n1(onValueChange, 6);
                        c6994qI.t(objA);
                    }
                    c6994qI.Y(false);
                    O0.i iVar116 = iVar3;
                    int i2111111119 = i22 << 3;
                    int i21111111110 = (i2111111119 & 7168) | (i22 & 14);
                    int i21111111111 = ((i22 >> 3) & 7168) | 12779520 | (i2111111119 & 3670016);
                    String str116 = str3;
                    boolean z1118 = z13;
                    I5.a(phoneNumber, (l) objA, iVarE112, z14, body112, hVarC, z1118, null, t1110, s12, true, 0, 0, null, c6510u5AppleTextFieldColors112, c6994qI, i21111111110, i21111111111, 3956560);
                    z16 = z1118;
                    s13 = s12;
                    iVar4 = iVar116;
                    str4 = str116;
                } else {
                    if (i23 != 0) {
                        iVar3 = O0.i.a.f14365a;
                    } else {
                        iVar3 = iVar2;
                    }
                    if (i13 != 0) {
                        z12 = true;
                    }
                    if (i15 != 0) {
                        str3 = null;
                    } else {
                        str3 = str2;
                    }
                    int i21111111112 = 0;
                    if (i17 != 0) {
                        z13 = false;
                    }
                    if (i19 != 0) {
                        s12 = S0.f34355f;
                    } else {
                        s12 = s11;
                    }
                    c6994qI.P(1920005575);
                    if (str3 != null) {
                    }
                    c6994qI.Y(false);
                    O0.i iVarE113 = C2062f1.e(iVar3, 1.0f);
                    i22 = i12;
                    z14 = z12;
                    T0 t1111 = new T0(i21111111112, 4, i21111111112, BR.elapsedTimeFormatted);
                    C6510u5 c6510u5AppleTextFieldColors113 = AppleTextFieldColorsKt.appleTextFieldColors(c6994qI, 0);
                    X body113 = AMSUIKitTheme.INSTANCE.getTypography(c6994qI, 6).getBody();
                    c6994qI.P(5004770);
                    if ((i22 & 3670016) == 1048576) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    objA = c6994qI.A();
                    if (z15) {
                        objA = new n1(onValueChange, 6);
                        c6994qI.t(objA);
                    } else {
                        objA = new n1(onValueChange, 6);
                        c6994qI.t(objA);
                    }
                    c6994qI.Y(false);
                    O0.i iVar117 = iVar3;
                    int i21111111113 = i22 << 3;
                    int i21111111114 = (i21111111113 & 7168) | (i22 & 14);
                    int i21111111115 = ((i22 >> 3) & 7168) | 12779520 | (i21111111113 & 3670016);
                    String str117 = str3;
                    boolean z1119 = z13;
                    I5.a(phoneNumber, (l) objA, iVarE113, z14, body113, hVarC, z1119, null, t1111, s12, true, 0, 0, null, c6510u5AppleTextFieldColors113, c6994qI, i21111111114, i21111111115, 3956560);
                    z16 = z1119;
                    s13 = s12;
                    iVar4 = iVar117;
                    str4 = str117;
                }
                s0A0 = c6994qI.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p() { // from class: com.apple.mediaservices.amsuikit.pageview.controls.d
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            int iIntValue = ((Integer) obj2).intValue();
                            String str118 = phoneNumber;
                            l lVar = onValueChange;
                            int i21111111116 = i10;
                            int i21111111117 = i11;
                            return PhoneNumberFieldKt.PhoneNumberField$lambda$4(str118, iVar4, z14, str4, z16, s13, lVar, i21111111116, i21111111117, (InterfaceC6988n) obj, iIntValue);
                        }
                    };
                }
            }
            i12 |= 3072;
            str2 = str;
            i17 = i11 & 16;
            if (i17 != 0) {
                if ((i10 & 24576) == 0) {
                    z13 = z11;
                    if (c6994qI.c(z13)) {
                        i18 = C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                    } else {
                        i18 = C.ROLE_FLAG_EASY_TO_READ;
                    }
                    i12 |= i18;
                }
                i19 = i11 & 32;
                if (i19 != 0) {
                    if ((196608 & i10) == 0) {
                        s11 = s10;
                        if (c6994qI.O(s11)) {
                            i20 = 131072;
                        } else {
                            i20 = C.DEFAULT_BUFFER_SEGMENT_SIZE;
                        }
                        i12 |= i20;
                    }
                    if ((i11 & 64) != 0) {
                        i12 |= 1572864;
                    } else if ((i10 & 1572864) == 0) {
                        if (c6994qI.C(onValueChange)) {
                            i21 = 1048576;
                        } else {
                            i21 = 524288;
                        }
                        i12 |= i21;
                    }
                    if ((i12 & 599187) == 599186) {
                        if (i23 != 0) {
                            iVar3 = O0.i.a.f14365a;
                        } else {
                            iVar3 = iVar2;
                        }
                        if (i13 != 0) {
                            z12 = true;
                        }
                        if (i15 != 0) {
                            str3 = null;
                        } else {
                            str3 = str2;
                        }
                        int i21111111116 = 0;
                        if (i17 != 0) {
                            z13 = false;
                        }
                        if (i19 != 0) {
                            s12 = S0.f34355f;
                        } else {
                            s12 = s11;
                        }
                        c6994qI.P(1920005575);
                        if (str3 != null) {
                        }
                        c6994qI.Y(false);
                        O0.i iVarE114 = C2062f1.e(iVar3, 1.0f);
                        i22 = i12;
                        z14 = z12;
                        T0 t1112 = new T0(i21111111116, 4, i21111111116, BR.elapsedTimeFormatted);
                        C6510u5 c6510u5AppleTextFieldColors114 = AppleTextFieldColorsKt.appleTextFieldColors(c6994qI, 0);
                        X body114 = AMSUIKitTheme.INSTANCE.getTypography(c6994qI, 6).getBody();
                        c6994qI.P(5004770);
                        if ((i22 & 3670016) == 1048576) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        objA = c6994qI.A();
                        if (z15) {
                            objA = new n1(onValueChange, 6);
                            c6994qI.t(objA);
                        } else {
                            objA = new n1(onValueChange, 6);
                            c6994qI.t(objA);
                        }
                        c6994qI.Y(false);
                        O0.i iVar118 = iVar3;
                        int i21111111117 = i22 << 3;
                        int i21111111118 = (i21111111117 & 7168) | (i22 & 14);
                        int i21111111119 = ((i22 >> 3) & 7168) | 12779520 | (i21111111117 & 3670016);
                        String str118 = str3;
                        boolean z11110 = z13;
                        I5.a(phoneNumber, (l) objA, iVarE114, z14, body114, hVarC, z11110, null, t1112, s12, true, 0, 0, null, c6510u5AppleTextFieldColors114, c6994qI, i21111111118, i21111111119, 3956560);
                        z16 = z11110;
                        s13 = s12;
                        iVar4 = iVar118;
                        str4 = str118;
                    } else {
                        if (i23 != 0) {
                            iVar3 = O0.i.a.f14365a;
                        } else {
                            iVar3 = iVar2;
                        }
                        if (i13 != 0) {
                            z12 = true;
                        }
                        if (i15 != 0) {
                            str3 = null;
                        } else {
                            str3 = str2;
                        }
                        int i211111111110 = 0;
                        if (i17 != 0) {
                            z13 = false;
                        }
                        if (i19 != 0) {
                            s12 = S0.f34355f;
                        } else {
                            s12 = s11;
                        }
                        c6994qI.P(1920005575);
                        if (str3 != null) {
                        }
                        c6994qI.Y(false);
                        O0.i iVarE115 = C2062f1.e(iVar3, 1.0f);
                        i22 = i12;
                        z14 = z12;
                        T0 t1113 = new T0(i211111111110, 4, i211111111110, BR.elapsedTimeFormatted);
                        C6510u5 c6510u5AppleTextFieldColors115 = AppleTextFieldColorsKt.appleTextFieldColors(c6994qI, 0);
                        X body115 = AMSUIKitTheme.INSTANCE.getTypography(c6994qI, 6).getBody();
                        c6994qI.P(5004770);
                        if ((i22 & 3670016) == 1048576) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        objA = c6994qI.A();
                        if (z15) {
                            objA = new n1(onValueChange, 6);
                            c6994qI.t(objA);
                        } else {
                            objA = new n1(onValueChange, 6);
                            c6994qI.t(objA);
                        }
                        c6994qI.Y(false);
                        O0.i iVar119 = iVar3;
                        int i211111111111 = i22 << 3;
                        int i211111111112 = (i211111111111 & 7168) | (i22 & 14);
                        int i211111111113 = ((i22 >> 3) & 7168) | 12779520 | (i211111111111 & 3670016);
                        String str119 = str3;
                        boolean z11111 = z13;
                        I5.a(phoneNumber, (l) objA, iVarE115, z14, body115, hVarC, z11111, null, t1113, s12, true, 0, 0, null, c6510u5AppleTextFieldColors115, c6994qI, i211111111112, i211111111113, 3956560);
                        z16 = z11111;
                        s13 = s12;
                        iVar4 = iVar119;
                        str4 = str119;
                    }
                    s0A0 = c6994qI.a0();
                    if (s0A0 != null) {
                        s0A0.f85921d = new p() { // from class: com.apple.mediaservices.amsuikit.pageview.controls.d
                            @Override // p308oi.p
                            public final Object invoke(Object obj, Object obj2) {
                                int iIntValue = ((Integer) obj2).intValue();
                                String str1110 = phoneNumber;
                                l lVar = onValueChange;
                                int i211111111114 = i10;
                                int i211111111115 = i11;
                                return PhoneNumberFieldKt.PhoneNumberField$lambda$4(str1110, iVar4, z14, str4, z16, s13, lVar, i211111111114, i211111111115, (InterfaceC6988n) obj, iIntValue);
                            }
                        };
                    }
                }
                i12 |= 196608;
                s11 = s10;
                if ((i11 & 64) != 0) {
                    i12 |= 1572864;
                } else if ((i10 & 1572864) == 0) {
                    if (c6994qI.C(onValueChange)) {
                        i21 = 1048576;
                    } else {
                        i21 = 524288;
                    }
                    i12 |= i21;
                }
                if ((i12 & 599187) == 599186) {
                    if (i23 != 0) {
                        iVar3 = O0.i.a.f14365a;
                    } else {
                        iVar3 = iVar2;
                    }
                    if (i13 != 0) {
                        z12 = true;
                    }
                    if (i15 != 0) {
                        str3 = null;
                    } else {
                        str3 = str2;
                    }
                    int i211111111114 = 0;
                    if (i17 != 0) {
                        z13 = false;
                    }
                    if (i19 != 0) {
                        s12 = S0.f34355f;
                    } else {
                        s12 = s11;
                    }
                    c6994qI.P(1920005575);
                    if (str3 != null) {
                    }
                    c6994qI.Y(false);
                    O0.i iVarE116 = C2062f1.e(iVar3, 1.0f);
                    i22 = i12;
                    z14 = z12;
                    T0 t1114 = new T0(i211111111114, 4, i211111111114, BR.elapsedTimeFormatted);
                    C6510u5 c6510u5AppleTextFieldColors116 = AppleTextFieldColorsKt.appleTextFieldColors(c6994qI, 0);
                    X body116 = AMSUIKitTheme.INSTANCE.getTypography(c6994qI, 6).getBody();
                    c6994qI.P(5004770);
                    if ((i22 & 3670016) == 1048576) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    objA = c6994qI.A();
                    if (z15) {
                        objA = new n1(onValueChange, 6);
                        c6994qI.t(objA);
                    } else {
                        objA = new n1(onValueChange, 6);
                        c6994qI.t(objA);
                    }
                    c6994qI.Y(false);
                    O0.i iVar1110 = iVar3;
                    int i211111111115 = i22 << 3;
                    int i211111111116 = (i211111111115 & 7168) | (i22 & 14);
                    int i211111111117 = ((i22 >> 3) & 7168) | 12779520 | (i211111111115 & 3670016);
                    String str1110 = str3;
                    boolean z11112 = z13;
                    I5.a(phoneNumber, (l) objA, iVarE116, z14, body116, hVarC, z11112, null, t1114, s12, true, 0, 0, null, c6510u5AppleTextFieldColors116, c6994qI, i211111111116, i211111111117, 3956560);
                    z16 = z11112;
                    s13 = s12;
                    iVar4 = iVar1110;
                    str4 = str1110;
                } else {
                    if (i23 != 0) {
                        iVar3 = O0.i.a.f14365a;
                    } else {
                        iVar3 = iVar2;
                    }
                    if (i13 != 0) {
                        z12 = true;
                    }
                    if (i15 != 0) {
                        str3 = null;
                    } else {
                        str3 = str2;
                    }
                    int i211111111118 = 0;
                    if (i17 != 0) {
                        z13 = false;
                    }
                    if (i19 != 0) {
                        s12 = S0.f34355f;
                    } else {
                        s12 = s11;
                    }
                    c6994qI.P(1920005575);
                    if (str3 != null) {
                    }
                    c6994qI.Y(false);
                    O0.i iVarE117 = C2062f1.e(iVar3, 1.0f);
                    i22 = i12;
                    z14 = z12;
                    T0 t1115 = new T0(i211111111118, 4, i211111111118, BR.elapsedTimeFormatted);
                    C6510u5 c6510u5AppleTextFieldColors117 = AppleTextFieldColorsKt.appleTextFieldColors(c6994qI, 0);
                    X body117 = AMSUIKitTheme.INSTANCE.getTypography(c6994qI, 6).getBody();
                    c6994qI.P(5004770);
                    if ((i22 & 3670016) == 1048576) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    objA = c6994qI.A();
                    if (z15) {
                        objA = new n1(onValueChange, 6);
                        c6994qI.t(objA);
                    } else {
                        objA = new n1(onValueChange, 6);
                        c6994qI.t(objA);
                    }
                    c6994qI.Y(false);
                    O0.i iVar1111 = iVar3;
                    int i211111111119 = i22 << 3;
                    int i2111111111110 = (i211111111119 & 7168) | (i22 & 14);
                    int i2111111111111 = ((i22 >> 3) & 7168) | 12779520 | (i211111111119 & 3670016);
                    String str1111 = str3;
                    boolean z11113 = z13;
                    I5.a(phoneNumber, (l) objA, iVarE117, z14, body117, hVarC, z11113, null, t1115, s12, true, 0, 0, null, c6510u5AppleTextFieldColors117, c6994qI, i2111111111110, i2111111111111, 3956560);
                    z16 = z11113;
                    s13 = s12;
                    iVar4 = iVar1111;
                    str4 = str1111;
                }
                s0A0 = c6994qI.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p() { // from class: com.apple.mediaservices.amsuikit.pageview.controls.d
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            int iIntValue = ((Integer) obj2).intValue();
                            String str1112 = phoneNumber;
                            l lVar = onValueChange;
                            int i2111111111112 = i10;
                            int i2111111111113 = i11;
                            return PhoneNumberFieldKt.PhoneNumberField$lambda$4(str1112, iVar4, z14, str4, z16, s13, lVar, i2111111111112, i2111111111113, (InterfaceC6988n) obj, iIntValue);
                        }
                    };
                }
            }
            i12 |= 24576;
            z13 = z11;
            i19 = i11 & 32;
            if (i19 != 0) {
                if ((196608 & i10) == 0) {
                    s11 = s10;
                    if (c6994qI.O(s11)) {
                        i20 = 131072;
                    } else {
                        i20 = C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    }
                    i12 |= i20;
                }
                if ((i11 & 64) != 0) {
                    i12 |= 1572864;
                } else if ((i10 & 1572864) == 0) {
                    if (c6994qI.C(onValueChange)) {
                        i21 = 1048576;
                    } else {
                        i21 = 524288;
                    }
                    i12 |= i21;
                }
                if ((i12 & 599187) == 599186) {
                    if (i23 != 0) {
                        iVar3 = O0.i.a.f14365a;
                    } else {
                        iVar3 = iVar2;
                    }
                    if (i13 != 0) {
                        z12 = true;
                    }
                    if (i15 != 0) {
                        str3 = null;
                    } else {
                        str3 = str2;
                    }
                    int i2111111111112 = 0;
                    if (i17 != 0) {
                        z13 = false;
                    }
                    if (i19 != 0) {
                        s12 = S0.f34355f;
                    } else {
                        s12 = s11;
                    }
                    c6994qI.P(1920005575);
                    if (str3 != null) {
                    }
                    c6994qI.Y(false);
                    O0.i iVarE118 = C2062f1.e(iVar3, 1.0f);
                    i22 = i12;
                    z14 = z12;
                    T0 t1116 = new T0(i2111111111112, 4, i2111111111112, BR.elapsedTimeFormatted);
                    C6510u5 c6510u5AppleTextFieldColors118 = AppleTextFieldColorsKt.appleTextFieldColors(c6994qI, 0);
                    X body118 = AMSUIKitTheme.INSTANCE.getTypography(c6994qI, 6).getBody();
                    c6994qI.P(5004770);
                    if ((i22 & 3670016) == 1048576) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    objA = c6994qI.A();
                    if (z15) {
                        objA = new n1(onValueChange, 6);
                        c6994qI.t(objA);
                    } else {
                        objA = new n1(onValueChange, 6);
                        c6994qI.t(objA);
                    }
                    c6994qI.Y(false);
                    O0.i iVar1112 = iVar3;
                    int i2111111111113 = i22 << 3;
                    int i2111111111114 = (i2111111111113 & 7168) | (i22 & 14);
                    int i2111111111115 = ((i22 >> 3) & 7168) | 12779520 | (i2111111111113 & 3670016);
                    String str1112 = str3;
                    boolean z11114 = z13;
                    I5.a(phoneNumber, (l) objA, iVarE118, z14, body118, hVarC, z11114, null, t1116, s12, true, 0, 0, null, c6510u5AppleTextFieldColors118, c6994qI, i2111111111114, i2111111111115, 3956560);
                    z16 = z11114;
                    s13 = s12;
                    iVar4 = iVar1112;
                    str4 = str1112;
                } else {
                    if (i23 != 0) {
                        iVar3 = O0.i.a.f14365a;
                    } else {
                        iVar3 = iVar2;
                    }
                    if (i13 != 0) {
                        z12 = true;
                    }
                    if (i15 != 0) {
                        str3 = null;
                    } else {
                        str3 = str2;
                    }
                    int i2111111111116 = 0;
                    if (i17 != 0) {
                        z13 = false;
                    }
                    if (i19 != 0) {
                        s12 = S0.f34355f;
                    } else {
                        s12 = s11;
                    }
                    c6994qI.P(1920005575);
                    if (str3 != null) {
                    }
                    c6994qI.Y(false);
                    O0.i iVarE119 = C2062f1.e(iVar3, 1.0f);
                    i22 = i12;
                    z14 = z12;
                    T0 t1117 = new T0(i2111111111116, 4, i2111111111116, BR.elapsedTimeFormatted);
                    C6510u5 c6510u5AppleTextFieldColors119 = AppleTextFieldColorsKt.appleTextFieldColors(c6994qI, 0);
                    X body119 = AMSUIKitTheme.INSTANCE.getTypography(c6994qI, 6).getBody();
                    c6994qI.P(5004770);
                    if ((i22 & 3670016) == 1048576) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    objA = c6994qI.A();
                    if (z15) {
                        objA = new n1(onValueChange, 6);
                        c6994qI.t(objA);
                    } else {
                        objA = new n1(onValueChange, 6);
                        c6994qI.t(objA);
                    }
                    c6994qI.Y(false);
                    O0.i iVar1113 = iVar3;
                    int i2111111111117 = i22 << 3;
                    int i2111111111118 = (i2111111111117 & 7168) | (i22 & 14);
                    int i2111111111119 = ((i22 >> 3) & 7168) | 12779520 | (i2111111111117 & 3670016);
                    String str1113 = str3;
                    boolean z11115 = z13;
                    I5.a(phoneNumber, (l) objA, iVarE119, z14, body119, hVarC, z11115, null, t1117, s12, true, 0, 0, null, c6510u5AppleTextFieldColors119, c6994qI, i2111111111118, i2111111111119, 3956560);
                    z16 = z11115;
                    s13 = s12;
                    iVar4 = iVar1113;
                    str4 = str1113;
                }
                s0A0 = c6994qI.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p() { // from class: com.apple.mediaservices.amsuikit.pageview.controls.d
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            int iIntValue = ((Integer) obj2).intValue();
                            String str1114 = phoneNumber;
                            l lVar = onValueChange;
                            int i21111111111110 = i10;
                            int i21111111111111 = i11;
                            return PhoneNumberFieldKt.PhoneNumberField$lambda$4(str1114, iVar4, z14, str4, z16, s13, lVar, i21111111111110, i21111111111111, (InterfaceC6988n) obj, iIntValue);
                        }
                    };
                }
            }
            i12 |= 196608;
            s11 = s10;
            if ((i11 & 64) != 0) {
                i12 |= 1572864;
            } else if ((i10 & 1572864) == 0) {
                if (c6994qI.C(onValueChange)) {
                    i21 = 1048576;
                } else {
                    i21 = 524288;
                }
                i12 |= i21;
            }
            if ((i12 & 599187) == 599186) {
                if (i23 != 0) {
                    iVar3 = O0.i.a.f14365a;
                } else {
                    iVar3 = iVar2;
                }
                if (i13 != 0) {
                    z12 = true;
                }
                if (i15 != 0) {
                    str3 = null;
                } else {
                    str3 = str2;
                }
                int i21111111111110 = 0;
                if (i17 != 0) {
                    z13 = false;
                }
                if (i19 != 0) {
                    s12 = S0.f34355f;
                } else {
                    s12 = s11;
                }
                c6994qI.P(1920005575);
                if (str3 != null) {
                }
                c6994qI.Y(false);
                O0.i iVarE1110 = C2062f1.e(iVar3, 1.0f);
                i22 = i12;
                z14 = z12;
                T0 t1118 = new T0(i21111111111110, 4, i21111111111110, BR.elapsedTimeFormatted);
                C6510u5 c6510u5AppleTextFieldColors1110 = AppleTextFieldColorsKt.appleTextFieldColors(c6994qI, 0);
                X body1110 = AMSUIKitTheme.INSTANCE.getTypography(c6994qI, 6).getBody();
                c6994qI.P(5004770);
                if ((i22 & 3670016) == 1048576) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                objA = c6994qI.A();
                if (z15) {
                    objA = new n1(onValueChange, 6);
                    c6994qI.t(objA);
                } else {
                    objA = new n1(onValueChange, 6);
                    c6994qI.t(objA);
                }
                c6994qI.Y(false);
                O0.i iVar1114 = iVar3;
                int i21111111111111 = i22 << 3;
                int i21111111111112 = (i21111111111111 & 7168) | (i22 & 14);
                int i21111111111113 = ((i22 >> 3) & 7168) | 12779520 | (i21111111111111 & 3670016);
                String str1114 = str3;
                boolean z11116 = z13;
                I5.a(phoneNumber, (l) objA, iVarE1110, z14, body1110, hVarC, z11116, null, t1118, s12, true, 0, 0, null, c6510u5AppleTextFieldColors1110, c6994qI, i21111111111112, i21111111111113, 3956560);
                z16 = z11116;
                s13 = s12;
                iVar4 = iVar1114;
                str4 = str1114;
            } else {
                if (i23 != 0) {
                    iVar3 = O0.i.a.f14365a;
                } else {
                    iVar3 = iVar2;
                }
                if (i13 != 0) {
                    z12 = true;
                }
                if (i15 != 0) {
                    str3 = null;
                } else {
                    str3 = str2;
                }
                int i21111111111114 = 0;
                if (i17 != 0) {
                    z13 = false;
                }
                if (i19 != 0) {
                    s12 = S0.f34355f;
                } else {
                    s12 = s11;
                }
                c6994qI.P(1920005575);
                if (str3 != null) {
                }
                c6994qI.Y(false);
                O0.i iVarE1111 = C2062f1.e(iVar3, 1.0f);
                i22 = i12;
                z14 = z12;
                T0 t1119 = new T0(i21111111111114, 4, i21111111111114, BR.elapsedTimeFormatted);
                C6510u5 c6510u5AppleTextFieldColors1111 = AppleTextFieldColorsKt.appleTextFieldColors(c6994qI, 0);
                X body1111 = AMSUIKitTheme.INSTANCE.getTypography(c6994qI, 6).getBody();
                c6994qI.P(5004770);
                if ((i22 & 3670016) == 1048576) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                objA = c6994qI.A();
                if (z15) {
                    objA = new n1(onValueChange, 6);
                    c6994qI.t(objA);
                } else {
                    objA = new n1(onValueChange, 6);
                    c6994qI.t(objA);
                }
                c6994qI.Y(false);
                O0.i iVar1115 = iVar3;
                int i21111111111115 = i22 << 3;
                int i21111111111116 = (i21111111111115 & 7168) | (i22 & 14);
                int i21111111111117 = ((i22 >> 3) & 7168) | 12779520 | (i21111111111115 & 3670016);
                String str1115 = str3;
                boolean z11117 = z13;
                I5.a(phoneNumber, (l) objA, iVarE1111, z14, body1111, hVarC, z11117, null, t1119, s12, true, 0, 0, null, c6510u5AppleTextFieldColors1111, c6994qI, i21111111111116, i21111111111117, 3956560);
                z16 = z11117;
                s13 = s12;
                iVar4 = iVar1115;
                str4 = str1115;
            }
            s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p() { // from class: com.apple.mediaservices.amsuikit.pageview.controls.d
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        int iIntValue = ((Integer) obj2).intValue();
                        String str1116 = phoneNumber;
                        l lVar = onValueChange;
                        int i21111111111118 = i10;
                        int i21111111111119 = i11;
                        return PhoneNumberFieldKt.PhoneNumberField$lambda$4(str1116, iVar4, z14, str4, z16, s13, lVar, i21111111111118, i21111111111119, (InterfaceC6988n) obj, iIntValue);
                    }
                };
            }
        }
        i12 |= 48;
        iVar2 = iVar;
        i13 = i11 & 4;
        if (i13 != 0) {
            if ((i10 & BR.showDescription) == 0) {
                z12 = z10;
                if (c6994qI.c(z12)) {
                    i14 = 256;
                } else {
                    i14 = 128;
                }
                i12 |= i14;
            }
            i15 = i11 & 8;
            if (i15 != 0) {
                if ((i10 & 3072) == 0) {
                    str2 = str;
                    if (c6994qI.O(str2)) {
                        i16 = C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                    } else {
                        i16 = 1024;
                    }
                    i12 |= i16;
                }
                i17 = i11 & 16;
                if (i17 != 0) {
                    if ((i10 & 24576) == 0) {
                        z13 = z11;
                        if (c6994qI.c(z13)) {
                            i18 = C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                        } else {
                            i18 = C.ROLE_FLAG_EASY_TO_READ;
                        }
                        i12 |= i18;
                    }
                    i19 = i11 & 32;
                    if (i19 != 0) {
                        if ((196608 & i10) == 0) {
                            s11 = s10;
                            if (c6994qI.O(s11)) {
                                i20 = 131072;
                            } else {
                                i20 = C.DEFAULT_BUFFER_SEGMENT_SIZE;
                            }
                            i12 |= i20;
                        }
                        if ((i11 & 64) != 0) {
                            i12 |= 1572864;
                        } else if ((i10 & 1572864) == 0) {
                            if (c6994qI.C(onValueChange)) {
                                i21 = 1048576;
                            } else {
                                i21 = 524288;
                            }
                            i12 |= i21;
                        }
                        if ((i12 & 599187) == 599186) {
                            if (i23 != 0) {
                                iVar3 = O0.i.a.f14365a;
                            } else {
                                iVar3 = iVar2;
                            }
                            if (i13 != 0) {
                                z12 = true;
                            }
                            if (i15 != 0) {
                                str3 = null;
                            } else {
                                str3 = str2;
                            }
                            int i21111111111118 = 0;
                            if (i17 != 0) {
                                z13 = false;
                            }
                            if (i19 != 0) {
                                s12 = S0.f34355f;
                            } else {
                                s12 = s11;
                            }
                            c6994qI.P(1920005575);
                            if (str3 != null) {
                            }
                            c6994qI.Y(false);
                            O0.i iVarE1112 = C2062f1.e(iVar3, 1.0f);
                            i22 = i12;
                            z14 = z12;
                            T0 t11110 = new T0(i21111111111118, 4, i21111111111118, BR.elapsedTimeFormatted);
                            C6510u5 c6510u5AppleTextFieldColors1112 = AppleTextFieldColorsKt.appleTextFieldColors(c6994qI, 0);
                            X body1112 = AMSUIKitTheme.INSTANCE.getTypography(c6994qI, 6).getBody();
                            c6994qI.P(5004770);
                            if ((i22 & 3670016) == 1048576) {
                                z15 = true;
                            } else {
                                z15 = false;
                            }
                            objA = c6994qI.A();
                            if (z15) {
                                objA = new n1(onValueChange, 6);
                                c6994qI.t(objA);
                            } else {
                                objA = new n1(onValueChange, 6);
                                c6994qI.t(objA);
                            }
                            c6994qI.Y(false);
                            O0.i iVar1116 = iVar3;
                            int i21111111111119 = i22 << 3;
                            int i211111111111110 = (i21111111111119 & 7168) | (i22 & 14);
                            int i211111111111111 = ((i22 >> 3) & 7168) | 12779520 | (i21111111111119 & 3670016);
                            String str1116 = str3;
                            boolean z11118 = z13;
                            I5.a(phoneNumber, (l) objA, iVarE1112, z14, body1112, hVarC, z11118, null, t11110, s12, true, 0, 0, null, c6510u5AppleTextFieldColors1112, c6994qI, i211111111111110, i211111111111111, 3956560);
                            z16 = z11118;
                            s13 = s12;
                            iVar4 = iVar1116;
                            str4 = str1116;
                        } else {
                            if (i23 != 0) {
                                iVar3 = O0.i.a.f14365a;
                            } else {
                                iVar3 = iVar2;
                            }
                            if (i13 != 0) {
                                z12 = true;
                            }
                            if (i15 != 0) {
                                str3 = null;
                            } else {
                                str3 = str2;
                            }
                            int i211111111111112 = 0;
                            if (i17 != 0) {
                                z13 = false;
                            }
                            if (i19 != 0) {
                                s12 = S0.f34355f;
                            } else {
                                s12 = s11;
                            }
                            c6994qI.P(1920005575);
                            if (str3 != null) {
                            }
                            c6994qI.Y(false);
                            O0.i iVarE1113 = C2062f1.e(iVar3, 1.0f);
                            i22 = i12;
                            z14 = z12;
                            T0 t11111 = new T0(i211111111111112, 4, i211111111111112, BR.elapsedTimeFormatted);
                            C6510u5 c6510u5AppleTextFieldColors1113 = AppleTextFieldColorsKt.appleTextFieldColors(c6994qI, 0);
                            X body1113 = AMSUIKitTheme.INSTANCE.getTypography(c6994qI, 6).getBody();
                            c6994qI.P(5004770);
                            if ((i22 & 3670016) == 1048576) {
                                z15 = true;
                            } else {
                                z15 = false;
                            }
                            objA = c6994qI.A();
                            if (z15) {
                                objA = new n1(onValueChange, 6);
                                c6994qI.t(objA);
                            } else {
                                objA = new n1(onValueChange, 6);
                                c6994qI.t(objA);
                            }
                            c6994qI.Y(false);
                            O0.i iVar1117 = iVar3;
                            int i211111111111113 = i22 << 3;
                            int i211111111111114 = (i211111111111113 & 7168) | (i22 & 14);
                            int i211111111111115 = ((i22 >> 3) & 7168) | 12779520 | (i211111111111113 & 3670016);
                            String str1117 = str3;
                            boolean z11119 = z13;
                            I5.a(phoneNumber, (l) objA, iVarE1113, z14, body1113, hVarC, z11119, null, t11111, s12, true, 0, 0, null, c6510u5AppleTextFieldColors1113, c6994qI, i211111111111114, i211111111111115, 3956560);
                            z16 = z11119;
                            s13 = s12;
                            iVar4 = iVar1117;
                            str4 = str1117;
                        }
                        s0A0 = c6994qI.a0();
                        if (s0A0 != null) {
                            s0A0.f85921d = new p() { // from class: com.apple.mediaservices.amsuikit.pageview.controls.d
                                @Override // p308oi.p
                                public final Object invoke(Object obj, Object obj2) {
                                    int iIntValue = ((Integer) obj2).intValue();
                                    String str1118 = phoneNumber;
                                    l lVar = onValueChange;
                                    int i211111111111116 = i10;
                                    int i211111111111117 = i11;
                                    return PhoneNumberFieldKt.PhoneNumberField$lambda$4(str1118, iVar4, z14, str4, z16, s13, lVar, i211111111111116, i211111111111117, (InterfaceC6988n) obj, iIntValue);
                                }
                            };
                        }
                    }
                    i12 |= 196608;
                    s11 = s10;
                    if ((i11 & 64) != 0) {
                        i12 |= 1572864;
                    } else if ((i10 & 1572864) == 0) {
                        if (c6994qI.C(onValueChange)) {
                            i21 = 1048576;
                        } else {
                            i21 = 524288;
                        }
                        i12 |= i21;
                    }
                    if ((i12 & 599187) == 599186) {
                        if (i23 != 0) {
                            iVar3 = O0.i.a.f14365a;
                        } else {
                            iVar3 = iVar2;
                        }
                        if (i13 != 0) {
                            z12 = true;
                        }
                        if (i15 != 0) {
                            str3 = null;
                        } else {
                            str3 = str2;
                        }
                        int i211111111111116 = 0;
                        if (i17 != 0) {
                            z13 = false;
                        }
                        if (i19 != 0) {
                            s12 = S0.f34355f;
                        } else {
                            s12 = s11;
                        }
                        c6994qI.P(1920005575);
                        if (str3 != null) {
                        }
                        c6994qI.Y(false);
                        O0.i iVarE1114 = C2062f1.e(iVar3, 1.0f);
                        i22 = i12;
                        z14 = z12;
                        T0 t11112 = new T0(i211111111111116, 4, i211111111111116, BR.elapsedTimeFormatted);
                        C6510u5 c6510u5AppleTextFieldColors1114 = AppleTextFieldColorsKt.appleTextFieldColors(c6994qI, 0);
                        X body1114 = AMSUIKitTheme.INSTANCE.getTypography(c6994qI, 6).getBody();
                        c6994qI.P(5004770);
                        if ((i22 & 3670016) == 1048576) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        objA = c6994qI.A();
                        if (z15) {
                            objA = new n1(onValueChange, 6);
                            c6994qI.t(objA);
                        } else {
                            objA = new n1(onValueChange, 6);
                            c6994qI.t(objA);
                        }
                        c6994qI.Y(false);
                        O0.i iVar1118 = iVar3;
                        int i211111111111117 = i22 << 3;
                        int i211111111111118 = (i211111111111117 & 7168) | (i22 & 14);
                        int i211111111111119 = ((i22 >> 3) & 7168) | 12779520 | (i211111111111117 & 3670016);
                        String str1118 = str3;
                        boolean z111110 = z13;
                        I5.a(phoneNumber, (l) objA, iVarE1114, z14, body1114, hVarC, z111110, null, t11112, s12, true, 0, 0, null, c6510u5AppleTextFieldColors1114, c6994qI, i211111111111118, i211111111111119, 3956560);
                        z16 = z111110;
                        s13 = s12;
                        iVar4 = iVar1118;
                        str4 = str1118;
                    } else {
                        if (i23 != 0) {
                            iVar3 = O0.i.a.f14365a;
                        } else {
                            iVar3 = iVar2;
                        }
                        if (i13 != 0) {
                            z12 = true;
                        }
                        if (i15 != 0) {
                            str3 = null;
                        } else {
                            str3 = str2;
                        }
                        int i2111111111111110 = 0;
                        if (i17 != 0) {
                            z13 = false;
                        }
                        if (i19 != 0) {
                            s12 = S0.f34355f;
                        } else {
                            s12 = s11;
                        }
                        c6994qI.P(1920005575);
                        if (str3 != null) {
                        }
                        c6994qI.Y(false);
                        O0.i iVarE1115 = C2062f1.e(iVar3, 1.0f);
                        i22 = i12;
                        z14 = z12;
                        T0 t11113 = new T0(i2111111111111110, 4, i2111111111111110, BR.elapsedTimeFormatted);
                        C6510u5 c6510u5AppleTextFieldColors1115 = AppleTextFieldColorsKt.appleTextFieldColors(c6994qI, 0);
                        X body1115 = AMSUIKitTheme.INSTANCE.getTypography(c6994qI, 6).getBody();
                        c6994qI.P(5004770);
                        if ((i22 & 3670016) == 1048576) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        objA = c6994qI.A();
                        if (z15) {
                            objA = new n1(onValueChange, 6);
                            c6994qI.t(objA);
                        } else {
                            objA = new n1(onValueChange, 6);
                            c6994qI.t(objA);
                        }
                        c6994qI.Y(false);
                        O0.i iVar1119 = iVar3;
                        int i2111111111111111 = i22 << 3;
                        int i2111111111111112 = (i2111111111111111 & 7168) | (i22 & 14);
                        int i2111111111111113 = ((i22 >> 3) & 7168) | 12779520 | (i2111111111111111 & 3670016);
                        String str1119 = str3;
                        boolean z111111 = z13;
                        I5.a(phoneNumber, (l) objA, iVarE1115, z14, body1115, hVarC, z111111, null, t11113, s12, true, 0, 0, null, c6510u5AppleTextFieldColors1115, c6994qI, i2111111111111112, i2111111111111113, 3956560);
                        z16 = z111111;
                        s13 = s12;
                        iVar4 = iVar1119;
                        str4 = str1119;
                    }
                    s0A0 = c6994qI.a0();
                    if (s0A0 != null) {
                        s0A0.f85921d = new p() { // from class: com.apple.mediaservices.amsuikit.pageview.controls.d
                            @Override // p308oi.p
                            public final Object invoke(Object obj, Object obj2) {
                                int iIntValue = ((Integer) obj2).intValue();
                                String str11110 = phoneNumber;
                                l lVar = onValueChange;
                                int i2111111111111114 = i10;
                                int i2111111111111115 = i11;
                                return PhoneNumberFieldKt.PhoneNumberField$lambda$4(str11110, iVar4, z14, str4, z16, s13, lVar, i2111111111111114, i2111111111111115, (InterfaceC6988n) obj, iIntValue);
                            }
                        };
                    }
                }
                i12 |= 24576;
                z13 = z11;
                i19 = i11 & 32;
                if (i19 != 0) {
                    if ((196608 & i10) == 0) {
                        s11 = s10;
                        if (c6994qI.O(s11)) {
                            i20 = 131072;
                        } else {
                            i20 = C.DEFAULT_BUFFER_SEGMENT_SIZE;
                        }
                        i12 |= i20;
                    }
                    if ((i11 & 64) != 0) {
                        i12 |= 1572864;
                    } else if ((i10 & 1572864) == 0) {
                        if (c6994qI.C(onValueChange)) {
                            i21 = 1048576;
                        } else {
                            i21 = 524288;
                        }
                        i12 |= i21;
                    }
                    if ((i12 & 599187) == 599186) {
                        if (i23 != 0) {
                            iVar3 = O0.i.a.f14365a;
                        } else {
                            iVar3 = iVar2;
                        }
                        if (i13 != 0) {
                            z12 = true;
                        }
                        if (i15 != 0) {
                            str3 = null;
                        } else {
                            str3 = str2;
                        }
                        int i2111111111111114 = 0;
                        if (i17 != 0) {
                            z13 = false;
                        }
                        if (i19 != 0) {
                            s12 = S0.f34355f;
                        } else {
                            s12 = s11;
                        }
                        c6994qI.P(1920005575);
                        if (str3 != null) {
                        }
                        c6994qI.Y(false);
                        O0.i iVarE1116 = C2062f1.e(iVar3, 1.0f);
                        i22 = i12;
                        z14 = z12;
                        T0 t11114 = new T0(i2111111111111114, 4, i2111111111111114, BR.elapsedTimeFormatted);
                        C6510u5 c6510u5AppleTextFieldColors1116 = AppleTextFieldColorsKt.appleTextFieldColors(c6994qI, 0);
                        X body1116 = AMSUIKitTheme.INSTANCE.getTypography(c6994qI, 6).getBody();
                        c6994qI.P(5004770);
                        if ((i22 & 3670016) == 1048576) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        objA = c6994qI.A();
                        if (z15) {
                            objA = new n1(onValueChange, 6);
                            c6994qI.t(objA);
                        } else {
                            objA = new n1(onValueChange, 6);
                            c6994qI.t(objA);
                        }
                        c6994qI.Y(false);
                        O0.i iVar11110 = iVar3;
                        int i2111111111111115 = i22 << 3;
                        int i2111111111111116 = (i2111111111111115 & 7168) | (i22 & 14);
                        int i2111111111111117 = ((i22 >> 3) & 7168) | 12779520 | (i2111111111111115 & 3670016);
                        String str11110 = str3;
                        boolean z111112 = z13;
                        I5.a(phoneNumber, (l) objA, iVarE1116, z14, body1116, hVarC, z111112, null, t11114, s12, true, 0, 0, null, c6510u5AppleTextFieldColors1116, c6994qI, i2111111111111116, i2111111111111117, 3956560);
                        z16 = z111112;
                        s13 = s12;
                        iVar4 = iVar11110;
                        str4 = str11110;
                    } else {
                        if (i23 != 0) {
                            iVar3 = O0.i.a.f14365a;
                        } else {
                            iVar3 = iVar2;
                        }
                        if (i13 != 0) {
                            z12 = true;
                        }
                        if (i15 != 0) {
                            str3 = null;
                        } else {
                            str3 = str2;
                        }
                        int i2111111111111118 = 0;
                        if (i17 != 0) {
                            z13 = false;
                        }
                        if (i19 != 0) {
                            s12 = S0.f34355f;
                        } else {
                            s12 = s11;
                        }
                        c6994qI.P(1920005575);
                        if (str3 != null) {
                        }
                        c6994qI.Y(false);
                        O0.i iVarE1117 = C2062f1.e(iVar3, 1.0f);
                        i22 = i12;
                        z14 = z12;
                        T0 t11115 = new T0(i2111111111111118, 4, i2111111111111118, BR.elapsedTimeFormatted);
                        C6510u5 c6510u5AppleTextFieldColors1117 = AppleTextFieldColorsKt.appleTextFieldColors(c6994qI, 0);
                        X body1117 = AMSUIKitTheme.INSTANCE.getTypography(c6994qI, 6).getBody();
                        c6994qI.P(5004770);
                        if ((i22 & 3670016) == 1048576) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        objA = c6994qI.A();
                        if (z15) {
                            objA = new n1(onValueChange, 6);
                            c6994qI.t(objA);
                        } else {
                            objA = new n1(onValueChange, 6);
                            c6994qI.t(objA);
                        }
                        c6994qI.Y(false);
                        O0.i iVar11111 = iVar3;
                        int i2111111111111119 = i22 << 3;
                        int i21111111111111110 = (i2111111111111119 & 7168) | (i22 & 14);
                        int i21111111111111111 = ((i22 >> 3) & 7168) | 12779520 | (i2111111111111119 & 3670016);
                        String str11111 = str3;
                        boolean z111113 = z13;
                        I5.a(phoneNumber, (l) objA, iVarE1117, z14, body1117, hVarC, z111113, null, t11115, s12, true, 0, 0, null, c6510u5AppleTextFieldColors1117, c6994qI, i21111111111111110, i21111111111111111, 3956560);
                        z16 = z111113;
                        s13 = s12;
                        iVar4 = iVar11111;
                        str4 = str11111;
                    }
                    s0A0 = c6994qI.a0();
                    if (s0A0 != null) {
                        s0A0.f85921d = new p() { // from class: com.apple.mediaservices.amsuikit.pageview.controls.d
                            @Override // p308oi.p
                            public final Object invoke(Object obj, Object obj2) {
                                int iIntValue = ((Integer) obj2).intValue();
                                String str11112 = phoneNumber;
                                l lVar = onValueChange;
                                int i21111111111111112 = i10;
                                int i21111111111111113 = i11;
                                return PhoneNumberFieldKt.PhoneNumberField$lambda$4(str11112, iVar4, z14, str4, z16, s13, lVar, i21111111111111112, i21111111111111113, (InterfaceC6988n) obj, iIntValue);
                            }
                        };
                    }
                }
                i12 |= 196608;
                s11 = s10;
                if ((i11 & 64) != 0) {
                    i12 |= 1572864;
                } else if ((i10 & 1572864) == 0) {
                    if (c6994qI.C(onValueChange)) {
                        i21 = 1048576;
                    } else {
                        i21 = 524288;
                    }
                    i12 |= i21;
                }
                if ((i12 & 599187) == 599186) {
                    if (i23 != 0) {
                        iVar3 = O0.i.a.f14365a;
                    } else {
                        iVar3 = iVar2;
                    }
                    if (i13 != 0) {
                        z12 = true;
                    }
                    if (i15 != 0) {
                        str3 = null;
                    } else {
                        str3 = str2;
                    }
                    int i21111111111111112 = 0;
                    if (i17 != 0) {
                        z13 = false;
                    }
                    if (i19 != 0) {
                        s12 = S0.f34355f;
                    } else {
                        s12 = s11;
                    }
                    c6994qI.P(1920005575);
                    if (str3 != null) {
                    }
                    c6994qI.Y(false);
                    O0.i iVarE1118 = C2062f1.e(iVar3, 1.0f);
                    i22 = i12;
                    z14 = z12;
                    T0 t11116 = new T0(i21111111111111112, 4, i21111111111111112, BR.elapsedTimeFormatted);
                    C6510u5 c6510u5AppleTextFieldColors1118 = AppleTextFieldColorsKt.appleTextFieldColors(c6994qI, 0);
                    X body1118 = AMSUIKitTheme.INSTANCE.getTypography(c6994qI, 6).getBody();
                    c6994qI.P(5004770);
                    if ((i22 & 3670016) == 1048576) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    objA = c6994qI.A();
                    if (z15) {
                        objA = new n1(onValueChange, 6);
                        c6994qI.t(objA);
                    } else {
                        objA = new n1(onValueChange, 6);
                        c6994qI.t(objA);
                    }
                    c6994qI.Y(false);
                    O0.i iVar11112 = iVar3;
                    int i21111111111111113 = i22 << 3;
                    int i21111111111111114 = (i21111111111111113 & 7168) | (i22 & 14);
                    int i21111111111111115 = ((i22 >> 3) & 7168) | 12779520 | (i21111111111111113 & 3670016);
                    String str11112 = str3;
                    boolean z111114 = z13;
                    I5.a(phoneNumber, (l) objA, iVarE1118, z14, body1118, hVarC, z111114, null, t11116, s12, true, 0, 0, null, c6510u5AppleTextFieldColors1118, c6994qI, i21111111111111114, i21111111111111115, 3956560);
                    z16 = z111114;
                    s13 = s12;
                    iVar4 = iVar11112;
                    str4 = str11112;
                } else {
                    if (i23 != 0) {
                        iVar3 = O0.i.a.f14365a;
                    } else {
                        iVar3 = iVar2;
                    }
                    if (i13 != 0) {
                        z12 = true;
                    }
                    if (i15 != 0) {
                        str3 = null;
                    } else {
                        str3 = str2;
                    }
                    int i21111111111111116 = 0;
                    if (i17 != 0) {
                        z13 = false;
                    }
                    if (i19 != 0) {
                        s12 = S0.f34355f;
                    } else {
                        s12 = s11;
                    }
                    c6994qI.P(1920005575);
                    if (str3 != null) {
                    }
                    c6994qI.Y(false);
                    O0.i iVarE1119 = C2062f1.e(iVar3, 1.0f);
                    i22 = i12;
                    z14 = z12;
                    T0 t11117 = new T0(i21111111111111116, 4, i21111111111111116, BR.elapsedTimeFormatted);
                    C6510u5 c6510u5AppleTextFieldColors1119 = AppleTextFieldColorsKt.appleTextFieldColors(c6994qI, 0);
                    X body1119 = AMSUIKitTheme.INSTANCE.getTypography(c6994qI, 6).getBody();
                    c6994qI.P(5004770);
                    if ((i22 & 3670016) == 1048576) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    objA = c6994qI.A();
                    if (z15) {
                        objA = new n1(onValueChange, 6);
                        c6994qI.t(objA);
                    } else {
                        objA = new n1(onValueChange, 6);
                        c6994qI.t(objA);
                    }
                    c6994qI.Y(false);
                    O0.i iVar11113 = iVar3;
                    int i21111111111111117 = i22 << 3;
                    int i21111111111111118 = (i21111111111111117 & 7168) | (i22 & 14);
                    int i21111111111111119 = ((i22 >> 3) & 7168) | 12779520 | (i21111111111111117 & 3670016);
                    String str11113 = str3;
                    boolean z111115 = z13;
                    I5.a(phoneNumber, (l) objA, iVarE1119, z14, body1119, hVarC, z111115, null, t11117, s12, true, 0, 0, null, c6510u5AppleTextFieldColors1119, c6994qI, i21111111111111118, i21111111111111119, 3956560);
                    z16 = z111115;
                    s13 = s12;
                    iVar4 = iVar11113;
                    str4 = str11113;
                }
                s0A0 = c6994qI.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p() { // from class: com.apple.mediaservices.amsuikit.pageview.controls.d
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            int iIntValue = ((Integer) obj2).intValue();
                            String str11114 = phoneNumber;
                            l lVar = onValueChange;
                            int i211111111111111110 = i10;
                            int i211111111111111111 = i11;
                            return PhoneNumberFieldKt.PhoneNumberField$lambda$4(str11114, iVar4, z14, str4, z16, s13, lVar, i211111111111111110, i211111111111111111, (InterfaceC6988n) obj, iIntValue);
                        }
                    };
                }
            }
            i12 |= 3072;
            str2 = str;
            i17 = i11 & 16;
            if (i17 != 0) {
                if ((i10 & 24576) == 0) {
                    z13 = z11;
                    if (c6994qI.c(z13)) {
                        i18 = C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                    } else {
                        i18 = C.ROLE_FLAG_EASY_TO_READ;
                    }
                    i12 |= i18;
                }
                i19 = i11 & 32;
                if (i19 != 0) {
                    if ((196608 & i10) == 0) {
                        s11 = s10;
                        if (c6994qI.O(s11)) {
                            i20 = 131072;
                        } else {
                            i20 = C.DEFAULT_BUFFER_SEGMENT_SIZE;
                        }
                        i12 |= i20;
                    }
                    if ((i11 & 64) != 0) {
                        i12 |= 1572864;
                    } else if ((i10 & 1572864) == 0) {
                        if (c6994qI.C(onValueChange)) {
                            i21 = 1048576;
                        } else {
                            i21 = 524288;
                        }
                        i12 |= i21;
                    }
                    if ((i12 & 599187) == 599186) {
                        if (i23 != 0) {
                            iVar3 = O0.i.a.f14365a;
                        } else {
                            iVar3 = iVar2;
                        }
                        if (i13 != 0) {
                            z12 = true;
                        }
                        if (i15 != 0) {
                            str3 = null;
                        } else {
                            str3 = str2;
                        }
                        int i211111111111111110 = 0;
                        if (i17 != 0) {
                            z13 = false;
                        }
                        if (i19 != 0) {
                            s12 = S0.f34355f;
                        } else {
                            s12 = s11;
                        }
                        c6994qI.P(1920005575);
                        if (str3 != null) {
                        }
                        c6994qI.Y(false);
                        O0.i iVarE11110 = C2062f1.e(iVar3, 1.0f);
                        i22 = i12;
                        z14 = z12;
                        T0 t11118 = new T0(i211111111111111110, 4, i211111111111111110, BR.elapsedTimeFormatted);
                        C6510u5 c6510u5AppleTextFieldColors11110 = AppleTextFieldColorsKt.appleTextFieldColors(c6994qI, 0);
                        X body11110 = AMSUIKitTheme.INSTANCE.getTypography(c6994qI, 6).getBody();
                        c6994qI.P(5004770);
                        if ((i22 & 3670016) == 1048576) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        objA = c6994qI.A();
                        if (z15) {
                            objA = new n1(onValueChange, 6);
                            c6994qI.t(objA);
                        } else {
                            objA = new n1(onValueChange, 6);
                            c6994qI.t(objA);
                        }
                        c6994qI.Y(false);
                        O0.i iVar11114 = iVar3;
                        int i211111111111111111 = i22 << 3;
                        int i211111111111111112 = (i211111111111111111 & 7168) | (i22 & 14);
                        int i211111111111111113 = ((i22 >> 3) & 7168) | 12779520 | (i211111111111111111 & 3670016);
                        String str11114 = str3;
                        boolean z111116 = z13;
                        I5.a(phoneNumber, (l) objA, iVarE11110, z14, body11110, hVarC, z111116, null, t11118, s12, true, 0, 0, null, c6510u5AppleTextFieldColors11110, c6994qI, i211111111111111112, i211111111111111113, 3956560);
                        z16 = z111116;
                        s13 = s12;
                        iVar4 = iVar11114;
                        str4 = str11114;
                    } else {
                        if (i23 != 0) {
                            iVar3 = O0.i.a.f14365a;
                        } else {
                            iVar3 = iVar2;
                        }
                        if (i13 != 0) {
                            z12 = true;
                        }
                        if (i15 != 0) {
                            str3 = null;
                        } else {
                            str3 = str2;
                        }
                        int i211111111111111114 = 0;
                        if (i17 != 0) {
                            z13 = false;
                        }
                        if (i19 != 0) {
                            s12 = S0.f34355f;
                        } else {
                            s12 = s11;
                        }
                        c6994qI.P(1920005575);
                        if (str3 != null) {
                        }
                        c6994qI.Y(false);
                        O0.i iVarE11111 = C2062f1.e(iVar3, 1.0f);
                        i22 = i12;
                        z14 = z12;
                        T0 t11119 = new T0(i211111111111111114, 4, i211111111111111114, BR.elapsedTimeFormatted);
                        C6510u5 c6510u5AppleTextFieldColors11111 = AppleTextFieldColorsKt.appleTextFieldColors(c6994qI, 0);
                        X body11111 = AMSUIKitTheme.INSTANCE.getTypography(c6994qI, 6).getBody();
                        c6994qI.P(5004770);
                        if ((i22 & 3670016) == 1048576) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        objA = c6994qI.A();
                        if (z15) {
                            objA = new n1(onValueChange, 6);
                            c6994qI.t(objA);
                        } else {
                            objA = new n1(onValueChange, 6);
                            c6994qI.t(objA);
                        }
                        c6994qI.Y(false);
                        O0.i iVar11115 = iVar3;
                        int i211111111111111115 = i22 << 3;
                        int i211111111111111116 = (i211111111111111115 & 7168) | (i22 & 14);
                        int i211111111111111117 = ((i22 >> 3) & 7168) | 12779520 | (i211111111111111115 & 3670016);
                        String str11115 = str3;
                        boolean z111117 = z13;
                        I5.a(phoneNumber, (l) objA, iVarE11111, z14, body11111, hVarC, z111117, null, t11119, s12, true, 0, 0, null, c6510u5AppleTextFieldColors11111, c6994qI, i211111111111111116, i211111111111111117, 3956560);
                        z16 = z111117;
                        s13 = s12;
                        iVar4 = iVar11115;
                        str4 = str11115;
                    }
                    s0A0 = c6994qI.a0();
                    if (s0A0 != null) {
                        s0A0.f85921d = new p() { // from class: com.apple.mediaservices.amsuikit.pageview.controls.d
                            @Override // p308oi.p
                            public final Object invoke(Object obj, Object obj2) {
                                int iIntValue = ((Integer) obj2).intValue();
                                String str11116 = phoneNumber;
                                l lVar = onValueChange;
                                int i211111111111111118 = i10;
                                int i211111111111111119 = i11;
                                return PhoneNumberFieldKt.PhoneNumberField$lambda$4(str11116, iVar4, z14, str4, z16, s13, lVar, i211111111111111118, i211111111111111119, (InterfaceC6988n) obj, iIntValue);
                            }
                        };
                    }
                }
                i12 |= 196608;
                s11 = s10;
                if ((i11 & 64) != 0) {
                    i12 |= 1572864;
                } else if ((i10 & 1572864) == 0) {
                    if (c6994qI.C(onValueChange)) {
                        i21 = 1048576;
                    } else {
                        i21 = 524288;
                    }
                    i12 |= i21;
                }
                if ((i12 & 599187) == 599186) {
                    if (i23 != 0) {
                        iVar3 = O0.i.a.f14365a;
                    } else {
                        iVar3 = iVar2;
                    }
                    if (i13 != 0) {
                        z12 = true;
                    }
                    if (i15 != 0) {
                        str3 = null;
                    } else {
                        str3 = str2;
                    }
                    int i211111111111111118 = 0;
                    if (i17 != 0) {
                        z13 = false;
                    }
                    if (i19 != 0) {
                        s12 = S0.f34355f;
                    } else {
                        s12 = s11;
                    }
                    c6994qI.P(1920005575);
                    if (str3 != null) {
                    }
                    c6994qI.Y(false);
                    O0.i iVarE11112 = C2062f1.e(iVar3, 1.0f);
                    i22 = i12;
                    z14 = z12;
                    T0 t111110 = new T0(i211111111111111118, 4, i211111111111111118, BR.elapsedTimeFormatted);
                    C6510u5 c6510u5AppleTextFieldColors11112 = AppleTextFieldColorsKt.appleTextFieldColors(c6994qI, 0);
                    X body11112 = AMSUIKitTheme.INSTANCE.getTypography(c6994qI, 6).getBody();
                    c6994qI.P(5004770);
                    if ((i22 & 3670016) == 1048576) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    objA = c6994qI.A();
                    if (z15) {
                        objA = new n1(onValueChange, 6);
                        c6994qI.t(objA);
                    } else {
                        objA = new n1(onValueChange, 6);
                        c6994qI.t(objA);
                    }
                    c6994qI.Y(false);
                    O0.i iVar11116 = iVar3;
                    int i211111111111111119 = i22 << 3;
                    int i2111111111111111110 = (i211111111111111119 & 7168) | (i22 & 14);
                    int i2111111111111111111 = ((i22 >> 3) & 7168) | 12779520 | (i211111111111111119 & 3670016);
                    String str11116 = str3;
                    boolean z111118 = z13;
                    I5.a(phoneNumber, (l) objA, iVarE11112, z14, body11112, hVarC, z111118, null, t111110, s12, true, 0, 0, null, c6510u5AppleTextFieldColors11112, c6994qI, i2111111111111111110, i2111111111111111111, 3956560);
                    z16 = z111118;
                    s13 = s12;
                    iVar4 = iVar11116;
                    str4 = str11116;
                } else {
                    if (i23 != 0) {
                        iVar3 = O0.i.a.f14365a;
                    } else {
                        iVar3 = iVar2;
                    }
                    if (i13 != 0) {
                        z12 = true;
                    }
                    if (i15 != 0) {
                        str3 = null;
                    } else {
                        str3 = str2;
                    }
                    int i2111111111111111112 = 0;
                    if (i17 != 0) {
                        z13 = false;
                    }
                    if (i19 != 0) {
                        s12 = S0.f34355f;
                    } else {
                        s12 = s11;
                    }
                    c6994qI.P(1920005575);
                    if (str3 != null) {
                    }
                    c6994qI.Y(false);
                    O0.i iVarE11113 = C2062f1.e(iVar3, 1.0f);
                    i22 = i12;
                    z14 = z12;
                    T0 t111111 = new T0(i2111111111111111112, 4, i2111111111111111112, BR.elapsedTimeFormatted);
                    C6510u5 c6510u5AppleTextFieldColors11113 = AppleTextFieldColorsKt.appleTextFieldColors(c6994qI, 0);
                    X body11113 = AMSUIKitTheme.INSTANCE.getTypography(c6994qI, 6).getBody();
                    c6994qI.P(5004770);
                    if ((i22 & 3670016) == 1048576) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    objA = c6994qI.A();
                    if (z15) {
                        objA = new n1(onValueChange, 6);
                        c6994qI.t(objA);
                    } else {
                        objA = new n1(onValueChange, 6);
                        c6994qI.t(objA);
                    }
                    c6994qI.Y(false);
                    O0.i iVar11117 = iVar3;
                    int i2111111111111111113 = i22 << 3;
                    int i2111111111111111114 = (i2111111111111111113 & 7168) | (i22 & 14);
                    int i2111111111111111115 = ((i22 >> 3) & 7168) | 12779520 | (i2111111111111111113 & 3670016);
                    String str11117 = str3;
                    boolean z111119 = z13;
                    I5.a(phoneNumber, (l) objA, iVarE11113, z14, body11113, hVarC, z111119, null, t111111, s12, true, 0, 0, null, c6510u5AppleTextFieldColors11113, c6994qI, i2111111111111111114, i2111111111111111115, 3956560);
                    z16 = z111119;
                    s13 = s12;
                    iVar4 = iVar11117;
                    str4 = str11117;
                }
                s0A0 = c6994qI.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p() { // from class: com.apple.mediaservices.amsuikit.pageview.controls.d
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            int iIntValue = ((Integer) obj2).intValue();
                            String str11118 = phoneNumber;
                            l lVar = onValueChange;
                            int i2111111111111111116 = i10;
                            int i2111111111111111117 = i11;
                            return PhoneNumberFieldKt.PhoneNumberField$lambda$4(str11118, iVar4, z14, str4, z16, s13, lVar, i2111111111111111116, i2111111111111111117, (InterfaceC6988n) obj, iIntValue);
                        }
                    };
                }
            }
            i12 |= 24576;
            z13 = z11;
            i19 = i11 & 32;
            if (i19 != 0) {
                if ((196608 & i10) == 0) {
                    s11 = s10;
                    if (c6994qI.O(s11)) {
                        i20 = 131072;
                    } else {
                        i20 = C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    }
                    i12 |= i20;
                }
                if ((i11 & 64) != 0) {
                    i12 |= 1572864;
                } else if ((i10 & 1572864) == 0) {
                    if (c6994qI.C(onValueChange)) {
                        i21 = 1048576;
                    } else {
                        i21 = 524288;
                    }
                    i12 |= i21;
                }
                if ((i12 & 599187) == 599186) {
                    if (i23 != 0) {
                        iVar3 = O0.i.a.f14365a;
                    } else {
                        iVar3 = iVar2;
                    }
                    if (i13 != 0) {
                        z12 = true;
                    }
                    if (i15 != 0) {
                        str3 = null;
                    } else {
                        str3 = str2;
                    }
                    int i2111111111111111116 = 0;
                    if (i17 != 0) {
                        z13 = false;
                    }
                    if (i19 != 0) {
                        s12 = S0.f34355f;
                    } else {
                        s12 = s11;
                    }
                    c6994qI.P(1920005575);
                    if (str3 != null) {
                    }
                    c6994qI.Y(false);
                    O0.i iVarE11114 = C2062f1.e(iVar3, 1.0f);
                    i22 = i12;
                    z14 = z12;
                    T0 t111112 = new T0(i2111111111111111116, 4, i2111111111111111116, BR.elapsedTimeFormatted);
                    C6510u5 c6510u5AppleTextFieldColors11114 = AppleTextFieldColorsKt.appleTextFieldColors(c6994qI, 0);
                    X body11114 = AMSUIKitTheme.INSTANCE.getTypography(c6994qI, 6).getBody();
                    c6994qI.P(5004770);
                    if ((i22 & 3670016) == 1048576) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    objA = c6994qI.A();
                    if (z15) {
                        objA = new n1(onValueChange, 6);
                        c6994qI.t(objA);
                    } else {
                        objA = new n1(onValueChange, 6);
                        c6994qI.t(objA);
                    }
                    c6994qI.Y(false);
                    O0.i iVar11118 = iVar3;
                    int i2111111111111111117 = i22 << 3;
                    int i2111111111111111118 = (i2111111111111111117 & 7168) | (i22 & 14);
                    int i2111111111111111119 = ((i22 >> 3) & 7168) | 12779520 | (i2111111111111111117 & 3670016);
                    String str11118 = str3;
                    boolean z1111110 = z13;
                    I5.a(phoneNumber, (l) objA, iVarE11114, z14, body11114, hVarC, z1111110, null, t111112, s12, true, 0, 0, null, c6510u5AppleTextFieldColors11114, c6994qI, i2111111111111111118, i2111111111111111119, 3956560);
                    z16 = z1111110;
                    s13 = s12;
                    iVar4 = iVar11118;
                    str4 = str11118;
                } else {
                    if (i23 != 0) {
                        iVar3 = O0.i.a.f14365a;
                    } else {
                        iVar3 = iVar2;
                    }
                    if (i13 != 0) {
                        z12 = true;
                    }
                    if (i15 != 0) {
                        str3 = null;
                    } else {
                        str3 = str2;
                    }
                    int i21111111111111111110 = 0;
                    if (i17 != 0) {
                        z13 = false;
                    }
                    if (i19 != 0) {
                        s12 = S0.f34355f;
                    } else {
                        s12 = s11;
                    }
                    c6994qI.P(1920005575);
                    if (str3 != null) {
                    }
                    c6994qI.Y(false);
                    O0.i iVarE11115 = C2062f1.e(iVar3, 1.0f);
                    i22 = i12;
                    z14 = z12;
                    T0 t111113 = new T0(i21111111111111111110, 4, i21111111111111111110, BR.elapsedTimeFormatted);
                    C6510u5 c6510u5AppleTextFieldColors11115 = AppleTextFieldColorsKt.appleTextFieldColors(c6994qI, 0);
                    X body11115 = AMSUIKitTheme.INSTANCE.getTypography(c6994qI, 6).getBody();
                    c6994qI.P(5004770);
                    if ((i22 & 3670016) == 1048576) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    objA = c6994qI.A();
                    if (z15) {
                        objA = new n1(onValueChange, 6);
                        c6994qI.t(objA);
                    } else {
                        objA = new n1(onValueChange, 6);
                        c6994qI.t(objA);
                    }
                    c6994qI.Y(false);
                    O0.i iVar11119 = iVar3;
                    int i21111111111111111111 = i22 << 3;
                    int i21111111111111111112 = (i21111111111111111111 & 7168) | (i22 & 14);
                    int i21111111111111111113 = ((i22 >> 3) & 7168) | 12779520 | (i21111111111111111111 & 3670016);
                    String str11119 = str3;
                    boolean z1111111 = z13;
                    I5.a(phoneNumber, (l) objA, iVarE11115, z14, body11115, hVarC, z1111111, null, t111113, s12, true, 0, 0, null, c6510u5AppleTextFieldColors11115, c6994qI, i21111111111111111112, i21111111111111111113, 3956560);
                    z16 = z1111111;
                    s13 = s12;
                    iVar4 = iVar11119;
                    str4 = str11119;
                }
                s0A0 = c6994qI.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p() { // from class: com.apple.mediaservices.amsuikit.pageview.controls.d
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            int iIntValue = ((Integer) obj2).intValue();
                            String str111110 = phoneNumber;
                            l lVar = onValueChange;
                            int i21111111111111111114 = i10;
                            int i21111111111111111115 = i11;
                            return PhoneNumberFieldKt.PhoneNumberField$lambda$4(str111110, iVar4, z14, str4, z16, s13, lVar, i21111111111111111114, i21111111111111111115, (InterfaceC6988n) obj, iIntValue);
                        }
                    };
                }
            }
            i12 |= 196608;
            s11 = s10;
            if ((i11 & 64) != 0) {
                i12 |= 1572864;
            } else if ((i10 & 1572864) == 0) {
                if (c6994qI.C(onValueChange)) {
                    i21 = 1048576;
                } else {
                    i21 = 524288;
                }
                i12 |= i21;
            }
            if ((i12 & 599187) == 599186) {
                if (i23 != 0) {
                    iVar3 = O0.i.a.f14365a;
                } else {
                    iVar3 = iVar2;
                }
                if (i13 != 0) {
                    z12 = true;
                }
                if (i15 != 0) {
                    str3 = null;
                } else {
                    str3 = str2;
                }
                int i21111111111111111114 = 0;
                if (i17 != 0) {
                    z13 = false;
                }
                if (i19 != 0) {
                    s12 = S0.f34355f;
                } else {
                    s12 = s11;
                }
                c6994qI.P(1920005575);
                if (str3 != null) {
                }
                c6994qI.Y(false);
                O0.i iVarE11116 = C2062f1.e(iVar3, 1.0f);
                i22 = i12;
                z14 = z12;
                T0 t111114 = new T0(i21111111111111111114, 4, i21111111111111111114, BR.elapsedTimeFormatted);
                C6510u5 c6510u5AppleTextFieldColors11116 = AppleTextFieldColorsKt.appleTextFieldColors(c6994qI, 0);
                X body11116 = AMSUIKitTheme.INSTANCE.getTypography(c6994qI, 6).getBody();
                c6994qI.P(5004770);
                if ((i22 & 3670016) == 1048576) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                objA = c6994qI.A();
                if (z15) {
                    objA = new n1(onValueChange, 6);
                    c6994qI.t(objA);
                } else {
                    objA = new n1(onValueChange, 6);
                    c6994qI.t(objA);
                }
                c6994qI.Y(false);
                O0.i iVar111110 = iVar3;
                int i21111111111111111115 = i22 << 3;
                int i21111111111111111116 = (i21111111111111111115 & 7168) | (i22 & 14);
                int i21111111111111111117 = ((i22 >> 3) & 7168) | 12779520 | (i21111111111111111115 & 3670016);
                String str111110 = str3;
                boolean z1111112 = z13;
                I5.a(phoneNumber, (l) objA, iVarE11116, z14, body11116, hVarC, z1111112, null, t111114, s12, true, 0, 0, null, c6510u5AppleTextFieldColors11116, c6994qI, i21111111111111111116, i21111111111111111117, 3956560);
                z16 = z1111112;
                s13 = s12;
                iVar4 = iVar111110;
                str4 = str111110;
            } else {
                if (i23 != 0) {
                    iVar3 = O0.i.a.f14365a;
                } else {
                    iVar3 = iVar2;
                }
                if (i13 != 0) {
                    z12 = true;
                }
                if (i15 != 0) {
                    str3 = null;
                } else {
                    str3 = str2;
                }
                int i21111111111111111118 = 0;
                if (i17 != 0) {
                    z13 = false;
                }
                if (i19 != 0) {
                    s12 = S0.f34355f;
                } else {
                    s12 = s11;
                }
                c6994qI.P(1920005575);
                if (str3 != null) {
                }
                c6994qI.Y(false);
                O0.i iVarE11117 = C2062f1.e(iVar3, 1.0f);
                i22 = i12;
                z14 = z12;
                T0 t111115 = new T0(i21111111111111111118, 4, i21111111111111111118, BR.elapsedTimeFormatted);
                C6510u5 c6510u5AppleTextFieldColors11117 = AppleTextFieldColorsKt.appleTextFieldColors(c6994qI, 0);
                X body11117 = AMSUIKitTheme.INSTANCE.getTypography(c6994qI, 6).getBody();
                c6994qI.P(5004770);
                if ((i22 & 3670016) == 1048576) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                objA = c6994qI.A();
                if (z15) {
                    objA = new n1(onValueChange, 6);
                    c6994qI.t(objA);
                } else {
                    objA = new n1(onValueChange, 6);
                    c6994qI.t(objA);
                }
                c6994qI.Y(false);
                O0.i iVar111111 = iVar3;
                int i21111111111111111119 = i22 << 3;
                int i211111111111111111110 = (i21111111111111111119 & 7168) | (i22 & 14);
                int i211111111111111111111 = ((i22 >> 3) & 7168) | 12779520 | (i21111111111111111119 & 3670016);
                String str111111 = str3;
                boolean z1111113 = z13;
                I5.a(phoneNumber, (l) objA, iVarE11117, z14, body11117, hVarC, z1111113, null, t111115, s12, true, 0, 0, null, c6510u5AppleTextFieldColors11117, c6994qI, i211111111111111111110, i211111111111111111111, 3956560);
                z16 = z1111113;
                s13 = s12;
                iVar4 = iVar111111;
                str4 = str111111;
            }
            s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p() { // from class: com.apple.mediaservices.amsuikit.pageview.controls.d
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        int iIntValue = ((Integer) obj2).intValue();
                        String str111112 = phoneNumber;
                        l lVar = onValueChange;
                        int i211111111111111111112 = i10;
                        int i211111111111111111113 = i11;
                        return PhoneNumberFieldKt.PhoneNumberField$lambda$4(str111112, iVar4, z14, str4, z16, s13, lVar, i211111111111111111112, i211111111111111111113, (InterfaceC6988n) obj, iIntValue);
                    }
                };
            }
        }
        i12 |= BR.showDescription;
        z12 = z10;
        i15 = i11 & 8;
        if (i15 != 0) {
            if ((i10 & 3072) == 0) {
                str2 = str;
                if (c6994qI.O(str2)) {
                    i16 = C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                } else {
                    i16 = 1024;
                }
                i12 |= i16;
            }
            i17 = i11 & 16;
            if (i17 != 0) {
                if ((i10 & 24576) == 0) {
                    z13 = z11;
                    if (c6994qI.c(z13)) {
                        i18 = C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                    } else {
                        i18 = C.ROLE_FLAG_EASY_TO_READ;
                    }
                    i12 |= i18;
                }
                i19 = i11 & 32;
                if (i19 != 0) {
                    if ((196608 & i10) == 0) {
                        s11 = s10;
                        if (c6994qI.O(s11)) {
                            i20 = 131072;
                        } else {
                            i20 = C.DEFAULT_BUFFER_SEGMENT_SIZE;
                        }
                        i12 |= i20;
                    }
                    if ((i11 & 64) != 0) {
                        i12 |= 1572864;
                    } else if ((i10 & 1572864) == 0) {
                        if (c6994qI.C(onValueChange)) {
                            i21 = 1048576;
                        } else {
                            i21 = 524288;
                        }
                        i12 |= i21;
                    }
                    if ((i12 & 599187) == 599186) {
                        if (i23 != 0) {
                            iVar3 = O0.i.a.f14365a;
                        } else {
                            iVar3 = iVar2;
                        }
                        if (i13 != 0) {
                            z12 = true;
                        }
                        if (i15 != 0) {
                            str3 = null;
                        } else {
                            str3 = str2;
                        }
                        int i211111111111111111112 = 0;
                        if (i17 != 0) {
                            z13 = false;
                        }
                        if (i19 != 0) {
                            s12 = S0.f34355f;
                        } else {
                            s12 = s11;
                        }
                        c6994qI.P(1920005575);
                        if (str3 != null) {
                        }
                        c6994qI.Y(false);
                        O0.i iVarE11118 = C2062f1.e(iVar3, 1.0f);
                        i22 = i12;
                        z14 = z12;
                        T0 t111116 = new T0(i211111111111111111112, 4, i211111111111111111112, BR.elapsedTimeFormatted);
                        C6510u5 c6510u5AppleTextFieldColors11118 = AppleTextFieldColorsKt.appleTextFieldColors(c6994qI, 0);
                        X body11118 = AMSUIKitTheme.INSTANCE.getTypography(c6994qI, 6).getBody();
                        c6994qI.P(5004770);
                        if ((i22 & 3670016) == 1048576) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        objA = c6994qI.A();
                        if (z15) {
                            objA = new n1(onValueChange, 6);
                            c6994qI.t(objA);
                        } else {
                            objA = new n1(onValueChange, 6);
                            c6994qI.t(objA);
                        }
                        c6994qI.Y(false);
                        O0.i iVar111112 = iVar3;
                        int i211111111111111111113 = i22 << 3;
                        int i211111111111111111114 = (i211111111111111111113 & 7168) | (i22 & 14);
                        int i211111111111111111115 = ((i22 >> 3) & 7168) | 12779520 | (i211111111111111111113 & 3670016);
                        String str111112 = str3;
                        boolean z1111114 = z13;
                        I5.a(phoneNumber, (l) objA, iVarE11118, z14, body11118, hVarC, z1111114, null, t111116, s12, true, 0, 0, null, c6510u5AppleTextFieldColors11118, c6994qI, i211111111111111111114, i211111111111111111115, 3956560);
                        z16 = z1111114;
                        s13 = s12;
                        iVar4 = iVar111112;
                        str4 = str111112;
                    } else {
                        if (i23 != 0) {
                            iVar3 = O0.i.a.f14365a;
                        } else {
                            iVar3 = iVar2;
                        }
                        if (i13 != 0) {
                            z12 = true;
                        }
                        if (i15 != 0) {
                            str3 = null;
                        } else {
                            str3 = str2;
                        }
                        int i211111111111111111116 = 0;
                        if (i17 != 0) {
                            z13 = false;
                        }
                        if (i19 != 0) {
                            s12 = S0.f34355f;
                        } else {
                            s12 = s11;
                        }
                        c6994qI.P(1920005575);
                        if (str3 != null) {
                        }
                        c6994qI.Y(false);
                        O0.i iVarE11119 = C2062f1.e(iVar3, 1.0f);
                        i22 = i12;
                        z14 = z12;
                        T0 t111117 = new T0(i211111111111111111116, 4, i211111111111111111116, BR.elapsedTimeFormatted);
                        C6510u5 c6510u5AppleTextFieldColors11119 = AppleTextFieldColorsKt.appleTextFieldColors(c6994qI, 0);
                        X body11119 = AMSUIKitTheme.INSTANCE.getTypography(c6994qI, 6).getBody();
                        c6994qI.P(5004770);
                        if ((i22 & 3670016) == 1048576) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        objA = c6994qI.A();
                        if (z15) {
                            objA = new n1(onValueChange, 6);
                            c6994qI.t(objA);
                        } else {
                            objA = new n1(onValueChange, 6);
                            c6994qI.t(objA);
                        }
                        c6994qI.Y(false);
                        O0.i iVar111113 = iVar3;
                        int i211111111111111111117 = i22 << 3;
                        int i211111111111111111118 = (i211111111111111111117 & 7168) | (i22 & 14);
                        int i211111111111111111119 = ((i22 >> 3) & 7168) | 12779520 | (i211111111111111111117 & 3670016);
                        String str111113 = str3;
                        boolean z1111115 = z13;
                        I5.a(phoneNumber, (l) objA, iVarE11119, z14, body11119, hVarC, z1111115, null, t111117, s12, true, 0, 0, null, c6510u5AppleTextFieldColors11119, c6994qI, i211111111111111111118, i211111111111111111119, 3956560);
                        z16 = z1111115;
                        s13 = s12;
                        iVar4 = iVar111113;
                        str4 = str111113;
                    }
                    s0A0 = c6994qI.a0();
                    if (s0A0 != null) {
                        s0A0.f85921d = new p() { // from class: com.apple.mediaservices.amsuikit.pageview.controls.d
                            @Override // p308oi.p
                            public final Object invoke(Object obj, Object obj2) {
                                int iIntValue = ((Integer) obj2).intValue();
                                String str111114 = phoneNumber;
                                l lVar = onValueChange;
                                int i2111111111111111111110 = i10;
                                int i2111111111111111111111 = i11;
                                return PhoneNumberFieldKt.PhoneNumberField$lambda$4(str111114, iVar4, z14, str4, z16, s13, lVar, i2111111111111111111110, i2111111111111111111111, (InterfaceC6988n) obj, iIntValue);
                            }
                        };
                    }
                }
                i12 |= 196608;
                s11 = s10;
                if ((i11 & 64) != 0) {
                    i12 |= 1572864;
                } else if ((i10 & 1572864) == 0) {
                    if (c6994qI.C(onValueChange)) {
                        i21 = 1048576;
                    } else {
                        i21 = 524288;
                    }
                    i12 |= i21;
                }
                if ((i12 & 599187) == 599186) {
                    if (i23 != 0) {
                        iVar3 = O0.i.a.f14365a;
                    } else {
                        iVar3 = iVar2;
                    }
                    if (i13 != 0) {
                        z12 = true;
                    }
                    if (i15 != 0) {
                        str3 = null;
                    } else {
                        str3 = str2;
                    }
                    int i2111111111111111111110 = 0;
                    if (i17 != 0) {
                        z13 = false;
                    }
                    if (i19 != 0) {
                        s12 = S0.f34355f;
                    } else {
                        s12 = s11;
                    }
                    c6994qI.P(1920005575);
                    if (str3 != null) {
                    }
                    c6994qI.Y(false);
                    O0.i iVarE111110 = C2062f1.e(iVar3, 1.0f);
                    i22 = i12;
                    z14 = z12;
                    T0 t111118 = new T0(i2111111111111111111110, 4, i2111111111111111111110, BR.elapsedTimeFormatted);
                    C6510u5 c6510u5AppleTextFieldColors111110 = AppleTextFieldColorsKt.appleTextFieldColors(c6994qI, 0);
                    X body111110 = AMSUIKitTheme.INSTANCE.getTypography(c6994qI, 6).getBody();
                    c6994qI.P(5004770);
                    if ((i22 & 3670016) == 1048576) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    objA = c6994qI.A();
                    if (z15) {
                        objA = new n1(onValueChange, 6);
                        c6994qI.t(objA);
                    } else {
                        objA = new n1(onValueChange, 6);
                        c6994qI.t(objA);
                    }
                    c6994qI.Y(false);
                    O0.i iVar111114 = iVar3;
                    int i2111111111111111111111 = i22 << 3;
                    int i2111111111111111111112 = (i2111111111111111111111 & 7168) | (i22 & 14);
                    int i2111111111111111111113 = ((i22 >> 3) & 7168) | 12779520 | (i2111111111111111111111 & 3670016);
                    String str111114 = str3;
                    boolean z1111116 = z13;
                    I5.a(phoneNumber, (l) objA, iVarE111110, z14, body111110, hVarC, z1111116, null, t111118, s12, true, 0, 0, null, c6510u5AppleTextFieldColors111110, c6994qI, i2111111111111111111112, i2111111111111111111113, 3956560);
                    z16 = z1111116;
                    s13 = s12;
                    iVar4 = iVar111114;
                    str4 = str111114;
                } else {
                    if (i23 != 0) {
                        iVar3 = O0.i.a.f14365a;
                    } else {
                        iVar3 = iVar2;
                    }
                    if (i13 != 0) {
                        z12 = true;
                    }
                    if (i15 != 0) {
                        str3 = null;
                    } else {
                        str3 = str2;
                    }
                    int i2111111111111111111114 = 0;
                    if (i17 != 0) {
                        z13 = false;
                    }
                    if (i19 != 0) {
                        s12 = S0.f34355f;
                    } else {
                        s12 = s11;
                    }
                    c6994qI.P(1920005575);
                    if (str3 != null) {
                    }
                    c6994qI.Y(false);
                    O0.i iVarE111111 = C2062f1.e(iVar3, 1.0f);
                    i22 = i12;
                    z14 = z12;
                    T0 t111119 = new T0(i2111111111111111111114, 4, i2111111111111111111114, BR.elapsedTimeFormatted);
                    C6510u5 c6510u5AppleTextFieldColors111111 = AppleTextFieldColorsKt.appleTextFieldColors(c6994qI, 0);
                    X body111111 = AMSUIKitTheme.INSTANCE.getTypography(c6994qI, 6).getBody();
                    c6994qI.P(5004770);
                    if ((i22 & 3670016) == 1048576) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    objA = c6994qI.A();
                    if (z15) {
                        objA = new n1(onValueChange, 6);
                        c6994qI.t(objA);
                    } else {
                        objA = new n1(onValueChange, 6);
                        c6994qI.t(objA);
                    }
                    c6994qI.Y(false);
                    O0.i iVar111115 = iVar3;
                    int i2111111111111111111115 = i22 << 3;
                    int i2111111111111111111116 = (i2111111111111111111115 & 7168) | (i22 & 14);
                    int i2111111111111111111117 = ((i22 >> 3) & 7168) | 12779520 | (i2111111111111111111115 & 3670016);
                    String str111115 = str3;
                    boolean z1111117 = z13;
                    I5.a(phoneNumber, (l) objA, iVarE111111, z14, body111111, hVarC, z1111117, null, t111119, s12, true, 0, 0, null, c6510u5AppleTextFieldColors111111, c6994qI, i2111111111111111111116, i2111111111111111111117, 3956560);
                    z16 = z1111117;
                    s13 = s12;
                    iVar4 = iVar111115;
                    str4 = str111115;
                }
                s0A0 = c6994qI.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p() { // from class: com.apple.mediaservices.amsuikit.pageview.controls.d
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            int iIntValue = ((Integer) obj2).intValue();
                            String str111116 = phoneNumber;
                            l lVar = onValueChange;
                            int i2111111111111111111118 = i10;
                            int i2111111111111111111119 = i11;
                            return PhoneNumberFieldKt.PhoneNumberField$lambda$4(str111116, iVar4, z14, str4, z16, s13, lVar, i2111111111111111111118, i2111111111111111111119, (InterfaceC6988n) obj, iIntValue);
                        }
                    };
                }
            }
            i12 |= 24576;
            z13 = z11;
            i19 = i11 & 32;
            if (i19 != 0) {
                if ((196608 & i10) == 0) {
                    s11 = s10;
                    if (c6994qI.O(s11)) {
                        i20 = 131072;
                    } else {
                        i20 = C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    }
                    i12 |= i20;
                }
                if ((i11 & 64) != 0) {
                    i12 |= 1572864;
                } else if ((i10 & 1572864) == 0) {
                    if (c6994qI.C(onValueChange)) {
                        i21 = 1048576;
                    } else {
                        i21 = 524288;
                    }
                    i12 |= i21;
                }
                if ((i12 & 599187) == 599186) {
                    if (i23 != 0) {
                        iVar3 = O0.i.a.f14365a;
                    } else {
                        iVar3 = iVar2;
                    }
                    if (i13 != 0) {
                        z12 = true;
                    }
                    if (i15 != 0) {
                        str3 = null;
                    } else {
                        str3 = str2;
                    }
                    int i2111111111111111111118 = 0;
                    if (i17 != 0) {
                        z13 = false;
                    }
                    if (i19 != 0) {
                        s12 = S0.f34355f;
                    } else {
                        s12 = s11;
                    }
                    c6994qI.P(1920005575);
                    if (str3 != null) {
                    }
                    c6994qI.Y(false);
                    O0.i iVarE111112 = C2062f1.e(iVar3, 1.0f);
                    i22 = i12;
                    z14 = z12;
                    T0 t1111110 = new T0(i2111111111111111111118, 4, i2111111111111111111118, BR.elapsedTimeFormatted);
                    C6510u5 c6510u5AppleTextFieldColors111112 = AppleTextFieldColorsKt.appleTextFieldColors(c6994qI, 0);
                    X body111112 = AMSUIKitTheme.INSTANCE.getTypography(c6994qI, 6).getBody();
                    c6994qI.P(5004770);
                    if ((i22 & 3670016) == 1048576) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    objA = c6994qI.A();
                    if (z15) {
                        objA = new n1(onValueChange, 6);
                        c6994qI.t(objA);
                    } else {
                        objA = new n1(onValueChange, 6);
                        c6994qI.t(objA);
                    }
                    c6994qI.Y(false);
                    O0.i iVar111116 = iVar3;
                    int i2111111111111111111119 = i22 << 3;
                    int i21111111111111111111110 = (i2111111111111111111119 & 7168) | (i22 & 14);
                    int i21111111111111111111111 = ((i22 >> 3) & 7168) | 12779520 | (i2111111111111111111119 & 3670016);
                    String str111116 = str3;
                    boolean z1111118 = z13;
                    I5.a(phoneNumber, (l) objA, iVarE111112, z14, body111112, hVarC, z1111118, null, t1111110, s12, true, 0, 0, null, c6510u5AppleTextFieldColors111112, c6994qI, i21111111111111111111110, i21111111111111111111111, 3956560);
                    z16 = z1111118;
                    s13 = s12;
                    iVar4 = iVar111116;
                    str4 = str111116;
                } else {
                    if (i23 != 0) {
                        iVar3 = O0.i.a.f14365a;
                    } else {
                        iVar3 = iVar2;
                    }
                    if (i13 != 0) {
                        z12 = true;
                    }
                    if (i15 != 0) {
                        str3 = null;
                    } else {
                        str3 = str2;
                    }
                    int i21111111111111111111112 = 0;
                    if (i17 != 0) {
                        z13 = false;
                    }
                    if (i19 != 0) {
                        s12 = S0.f34355f;
                    } else {
                        s12 = s11;
                    }
                    c6994qI.P(1920005575);
                    if (str3 != null) {
                    }
                    c6994qI.Y(false);
                    O0.i iVarE111113 = C2062f1.e(iVar3, 1.0f);
                    i22 = i12;
                    z14 = z12;
                    T0 t1111111 = new T0(i21111111111111111111112, 4, i21111111111111111111112, BR.elapsedTimeFormatted);
                    C6510u5 c6510u5AppleTextFieldColors111113 = AppleTextFieldColorsKt.appleTextFieldColors(c6994qI, 0);
                    X body111113 = AMSUIKitTheme.INSTANCE.getTypography(c6994qI, 6).getBody();
                    c6994qI.P(5004770);
                    if ((i22 & 3670016) == 1048576) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    objA = c6994qI.A();
                    if (z15) {
                        objA = new n1(onValueChange, 6);
                        c6994qI.t(objA);
                    } else {
                        objA = new n1(onValueChange, 6);
                        c6994qI.t(objA);
                    }
                    c6994qI.Y(false);
                    O0.i iVar111117 = iVar3;
                    int i21111111111111111111113 = i22 << 3;
                    int i21111111111111111111114 = (i21111111111111111111113 & 7168) | (i22 & 14);
                    int i21111111111111111111115 = ((i22 >> 3) & 7168) | 12779520 | (i21111111111111111111113 & 3670016);
                    String str111117 = str3;
                    boolean z1111119 = z13;
                    I5.a(phoneNumber, (l) objA, iVarE111113, z14, body111113, hVarC, z1111119, null, t1111111, s12, true, 0, 0, null, c6510u5AppleTextFieldColors111113, c6994qI, i21111111111111111111114, i21111111111111111111115, 3956560);
                    z16 = z1111119;
                    s13 = s12;
                    iVar4 = iVar111117;
                    str4 = str111117;
                }
                s0A0 = c6994qI.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p() { // from class: com.apple.mediaservices.amsuikit.pageview.controls.d
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            int iIntValue = ((Integer) obj2).intValue();
                            String str111118 = phoneNumber;
                            l lVar = onValueChange;
                            int i21111111111111111111116 = i10;
                            int i21111111111111111111117 = i11;
                            return PhoneNumberFieldKt.PhoneNumberField$lambda$4(str111118, iVar4, z14, str4, z16, s13, lVar, i21111111111111111111116, i21111111111111111111117, (InterfaceC6988n) obj, iIntValue);
                        }
                    };
                }
            }
            i12 |= 196608;
            s11 = s10;
            if ((i11 & 64) != 0) {
                i12 |= 1572864;
            } else if ((i10 & 1572864) == 0) {
                if (c6994qI.C(onValueChange)) {
                    i21 = 1048576;
                } else {
                    i21 = 524288;
                }
                i12 |= i21;
            }
            if ((i12 & 599187) == 599186) {
                if (i23 != 0) {
                    iVar3 = O0.i.a.f14365a;
                } else {
                    iVar3 = iVar2;
                }
                if (i13 != 0) {
                    z12 = true;
                }
                if (i15 != 0) {
                    str3 = null;
                } else {
                    str3 = str2;
                }
                int i21111111111111111111116 = 0;
                if (i17 != 0) {
                    z13 = false;
                }
                if (i19 != 0) {
                    s12 = S0.f34355f;
                } else {
                    s12 = s11;
                }
                c6994qI.P(1920005575);
                if (str3 != null) {
                }
                c6994qI.Y(false);
                O0.i iVarE111114 = C2062f1.e(iVar3, 1.0f);
                i22 = i12;
                z14 = z12;
                T0 t1111112 = new T0(i21111111111111111111116, 4, i21111111111111111111116, BR.elapsedTimeFormatted);
                C6510u5 c6510u5AppleTextFieldColors111114 = AppleTextFieldColorsKt.appleTextFieldColors(c6994qI, 0);
                X body111114 = AMSUIKitTheme.INSTANCE.getTypography(c6994qI, 6).getBody();
                c6994qI.P(5004770);
                if ((i22 & 3670016) == 1048576) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                objA = c6994qI.A();
                if (z15) {
                    objA = new n1(onValueChange, 6);
                    c6994qI.t(objA);
                } else {
                    objA = new n1(onValueChange, 6);
                    c6994qI.t(objA);
                }
                c6994qI.Y(false);
                O0.i iVar111118 = iVar3;
                int i21111111111111111111117 = i22 << 3;
                int i21111111111111111111118 = (i21111111111111111111117 & 7168) | (i22 & 14);
                int i21111111111111111111119 = ((i22 >> 3) & 7168) | 12779520 | (i21111111111111111111117 & 3670016);
                String str111118 = str3;
                boolean z11111110 = z13;
                I5.a(phoneNumber, (l) objA, iVarE111114, z14, body111114, hVarC, z11111110, null, t1111112, s12, true, 0, 0, null, c6510u5AppleTextFieldColors111114, c6994qI, i21111111111111111111118, i21111111111111111111119, 3956560);
                z16 = z11111110;
                s13 = s12;
                iVar4 = iVar111118;
                str4 = str111118;
            } else {
                if (i23 != 0) {
                    iVar3 = O0.i.a.f14365a;
                } else {
                    iVar3 = iVar2;
                }
                if (i13 != 0) {
                    z12 = true;
                }
                if (i15 != 0) {
                    str3 = null;
                } else {
                    str3 = str2;
                }
                int i211111111111111111111110 = 0;
                if (i17 != 0) {
                    z13 = false;
                }
                if (i19 != 0) {
                    s12 = S0.f34355f;
                } else {
                    s12 = s11;
                }
                c6994qI.P(1920005575);
                if (str3 != null) {
                }
                c6994qI.Y(false);
                O0.i iVarE111115 = C2062f1.e(iVar3, 1.0f);
                i22 = i12;
                z14 = z12;
                T0 t1111113 = new T0(i211111111111111111111110, 4, i211111111111111111111110, BR.elapsedTimeFormatted);
                C6510u5 c6510u5AppleTextFieldColors111115 = AppleTextFieldColorsKt.appleTextFieldColors(c6994qI, 0);
                X body111115 = AMSUIKitTheme.INSTANCE.getTypography(c6994qI, 6).getBody();
                c6994qI.P(5004770);
                if ((i22 & 3670016) == 1048576) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                objA = c6994qI.A();
                if (z15) {
                    objA = new n1(onValueChange, 6);
                    c6994qI.t(objA);
                } else {
                    objA = new n1(onValueChange, 6);
                    c6994qI.t(objA);
                }
                c6994qI.Y(false);
                O0.i iVar111119 = iVar3;
                int i211111111111111111111111 = i22 << 3;
                int i211111111111111111111112 = (i211111111111111111111111 & 7168) | (i22 & 14);
                int i211111111111111111111113 = ((i22 >> 3) & 7168) | 12779520 | (i211111111111111111111111 & 3670016);
                String str111119 = str3;
                boolean z11111111 = z13;
                I5.a(phoneNumber, (l) objA, iVarE111115, z14, body111115, hVarC, z11111111, null, t1111113, s12, true, 0, 0, null, c6510u5AppleTextFieldColors111115, c6994qI, i211111111111111111111112, i211111111111111111111113, 3956560);
                z16 = z11111111;
                s13 = s12;
                iVar4 = iVar111119;
                str4 = str111119;
            }
            s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p() { // from class: com.apple.mediaservices.amsuikit.pageview.controls.d
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        int iIntValue = ((Integer) obj2).intValue();
                        String str1111110 = phoneNumber;
                        l lVar = onValueChange;
                        int i211111111111111111111114 = i10;
                        int i211111111111111111111115 = i11;
                        return PhoneNumberFieldKt.PhoneNumberField$lambda$4(str1111110, iVar4, z14, str4, z16, s13, lVar, i211111111111111111111114, i211111111111111111111115, (InterfaceC6988n) obj, iIntValue);
                    }
                };
            }
        }
        i12 |= 3072;
        str2 = str;
        i17 = i11 & 16;
        if (i17 != 0) {
            if ((i10 & 24576) == 0) {
                z13 = z11;
                if (c6994qI.c(z13)) {
                    i18 = C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                } else {
                    i18 = C.ROLE_FLAG_EASY_TO_READ;
                }
                i12 |= i18;
            }
            i19 = i11 & 32;
            if (i19 != 0) {
                if ((196608 & i10) == 0) {
                    s11 = s10;
                    if (c6994qI.O(s11)) {
                        i20 = 131072;
                    } else {
                        i20 = C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    }
                    i12 |= i20;
                }
                if ((i11 & 64) != 0) {
                    i12 |= 1572864;
                } else if ((i10 & 1572864) == 0) {
                    if (c6994qI.C(onValueChange)) {
                        i21 = 1048576;
                    } else {
                        i21 = 524288;
                    }
                    i12 |= i21;
                }
                if ((i12 & 599187) == 599186) {
                    if (i23 != 0) {
                        iVar3 = O0.i.a.f14365a;
                    } else {
                        iVar3 = iVar2;
                    }
                    if (i13 != 0) {
                        z12 = true;
                    }
                    if (i15 != 0) {
                        str3 = null;
                    } else {
                        str3 = str2;
                    }
                    int i211111111111111111111114 = 0;
                    if (i17 != 0) {
                        z13 = false;
                    }
                    if (i19 != 0) {
                        s12 = S0.f34355f;
                    } else {
                        s12 = s11;
                    }
                    c6994qI.P(1920005575);
                    if (str3 != null) {
                    }
                    c6994qI.Y(false);
                    O0.i iVarE111116 = C2062f1.e(iVar3, 1.0f);
                    i22 = i12;
                    z14 = z12;
                    T0 t1111114 = new T0(i211111111111111111111114, 4, i211111111111111111111114, BR.elapsedTimeFormatted);
                    C6510u5 c6510u5AppleTextFieldColors111116 = AppleTextFieldColorsKt.appleTextFieldColors(c6994qI, 0);
                    X body111116 = AMSUIKitTheme.INSTANCE.getTypography(c6994qI, 6).getBody();
                    c6994qI.P(5004770);
                    if ((i22 & 3670016) == 1048576) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    objA = c6994qI.A();
                    if (z15) {
                        objA = new n1(onValueChange, 6);
                        c6994qI.t(objA);
                    } else {
                        objA = new n1(onValueChange, 6);
                        c6994qI.t(objA);
                    }
                    c6994qI.Y(false);
                    O0.i iVar1111110 = iVar3;
                    int i211111111111111111111115 = i22 << 3;
                    int i211111111111111111111116 = (i211111111111111111111115 & 7168) | (i22 & 14);
                    int i211111111111111111111117 = ((i22 >> 3) & 7168) | 12779520 | (i211111111111111111111115 & 3670016);
                    String str1111110 = str3;
                    boolean z11111112 = z13;
                    I5.a(phoneNumber, (l) objA, iVarE111116, z14, body111116, hVarC, z11111112, null, t1111114, s12, true, 0, 0, null, c6510u5AppleTextFieldColors111116, c6994qI, i211111111111111111111116, i211111111111111111111117, 3956560);
                    z16 = z11111112;
                    s13 = s12;
                    iVar4 = iVar1111110;
                    str4 = str1111110;
                } else {
                    if (i23 != 0) {
                        iVar3 = O0.i.a.f14365a;
                    } else {
                        iVar3 = iVar2;
                    }
                    if (i13 != 0) {
                        z12 = true;
                    }
                    if (i15 != 0) {
                        str3 = null;
                    } else {
                        str3 = str2;
                    }
                    int i211111111111111111111118 = 0;
                    if (i17 != 0) {
                        z13 = false;
                    }
                    if (i19 != 0) {
                        s12 = S0.f34355f;
                    } else {
                        s12 = s11;
                    }
                    c6994qI.P(1920005575);
                    if (str3 != null) {
                    }
                    c6994qI.Y(false);
                    O0.i iVarE111117 = C2062f1.e(iVar3, 1.0f);
                    i22 = i12;
                    z14 = z12;
                    T0 t1111115 = new T0(i211111111111111111111118, 4, i211111111111111111111118, BR.elapsedTimeFormatted);
                    C6510u5 c6510u5AppleTextFieldColors111117 = AppleTextFieldColorsKt.appleTextFieldColors(c6994qI, 0);
                    X body111117 = AMSUIKitTheme.INSTANCE.getTypography(c6994qI, 6).getBody();
                    c6994qI.P(5004770);
                    if ((i22 & 3670016) == 1048576) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    objA = c6994qI.A();
                    if (z15) {
                        objA = new n1(onValueChange, 6);
                        c6994qI.t(objA);
                    } else {
                        objA = new n1(onValueChange, 6);
                        c6994qI.t(objA);
                    }
                    c6994qI.Y(false);
                    O0.i iVar1111111 = iVar3;
                    int i211111111111111111111119 = i22 << 3;
                    int i2111111111111111111111110 = (i211111111111111111111119 & 7168) | (i22 & 14);
                    int i2111111111111111111111111 = ((i22 >> 3) & 7168) | 12779520 | (i211111111111111111111119 & 3670016);
                    String str1111111 = str3;
                    boolean z11111113 = z13;
                    I5.a(phoneNumber, (l) objA, iVarE111117, z14, body111117, hVarC, z11111113, null, t1111115, s12, true, 0, 0, null, c6510u5AppleTextFieldColors111117, c6994qI, i2111111111111111111111110, i2111111111111111111111111, 3956560);
                    z16 = z11111113;
                    s13 = s12;
                    iVar4 = iVar1111111;
                    str4 = str1111111;
                }
                s0A0 = c6994qI.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p() { // from class: com.apple.mediaservices.amsuikit.pageview.controls.d
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            int iIntValue = ((Integer) obj2).intValue();
                            String str1111112 = phoneNumber;
                            l lVar = onValueChange;
                            int i2111111111111111111111112 = i10;
                            int i2111111111111111111111113 = i11;
                            return PhoneNumberFieldKt.PhoneNumberField$lambda$4(str1111112, iVar4, z14, str4, z16, s13, lVar, i2111111111111111111111112, i2111111111111111111111113, (InterfaceC6988n) obj, iIntValue);
                        }
                    };
                }
            }
            i12 |= 196608;
            s11 = s10;
            if ((i11 & 64) != 0) {
                i12 |= 1572864;
            } else if ((i10 & 1572864) == 0) {
                if (c6994qI.C(onValueChange)) {
                    i21 = 1048576;
                } else {
                    i21 = 524288;
                }
                i12 |= i21;
            }
            if ((i12 & 599187) == 599186) {
                if (i23 != 0) {
                    iVar3 = O0.i.a.f14365a;
                } else {
                    iVar3 = iVar2;
                }
                if (i13 != 0) {
                    z12 = true;
                }
                if (i15 != 0) {
                    str3 = null;
                } else {
                    str3 = str2;
                }
                int i2111111111111111111111112 = 0;
                if (i17 != 0) {
                    z13 = false;
                }
                if (i19 != 0) {
                    s12 = S0.f34355f;
                } else {
                    s12 = s11;
                }
                c6994qI.P(1920005575);
                if (str3 != null) {
                }
                c6994qI.Y(false);
                O0.i iVarE111118 = C2062f1.e(iVar3, 1.0f);
                i22 = i12;
                z14 = z12;
                T0 t1111116 = new T0(i2111111111111111111111112, 4, i2111111111111111111111112, BR.elapsedTimeFormatted);
                C6510u5 c6510u5AppleTextFieldColors111118 = AppleTextFieldColorsKt.appleTextFieldColors(c6994qI, 0);
                X body111118 = AMSUIKitTheme.INSTANCE.getTypography(c6994qI, 6).getBody();
                c6994qI.P(5004770);
                if ((i22 & 3670016) == 1048576) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                objA = c6994qI.A();
                if (z15) {
                    objA = new n1(onValueChange, 6);
                    c6994qI.t(objA);
                } else {
                    objA = new n1(onValueChange, 6);
                    c6994qI.t(objA);
                }
                c6994qI.Y(false);
                O0.i iVar1111112 = iVar3;
                int i2111111111111111111111113 = i22 << 3;
                int i2111111111111111111111114 = (i2111111111111111111111113 & 7168) | (i22 & 14);
                int i2111111111111111111111115 = ((i22 >> 3) & 7168) | 12779520 | (i2111111111111111111111113 & 3670016);
                String str1111112 = str3;
                boolean z11111114 = z13;
                I5.a(phoneNumber, (l) objA, iVarE111118, z14, body111118, hVarC, z11111114, null, t1111116, s12, true, 0, 0, null, c6510u5AppleTextFieldColors111118, c6994qI, i2111111111111111111111114, i2111111111111111111111115, 3956560);
                z16 = z11111114;
                s13 = s12;
                iVar4 = iVar1111112;
                str4 = str1111112;
            } else {
                if (i23 != 0) {
                    iVar3 = O0.i.a.f14365a;
                } else {
                    iVar3 = iVar2;
                }
                if (i13 != 0) {
                    z12 = true;
                }
                if (i15 != 0) {
                    str3 = null;
                } else {
                    str3 = str2;
                }
                int i2111111111111111111111116 = 0;
                if (i17 != 0) {
                    z13 = false;
                }
                if (i19 != 0) {
                    s12 = S0.f34355f;
                } else {
                    s12 = s11;
                }
                c6994qI.P(1920005575);
                if (str3 != null) {
                }
                c6994qI.Y(false);
                O0.i iVarE111119 = C2062f1.e(iVar3, 1.0f);
                i22 = i12;
                z14 = z12;
                T0 t1111117 = new T0(i2111111111111111111111116, 4, i2111111111111111111111116, BR.elapsedTimeFormatted);
                C6510u5 c6510u5AppleTextFieldColors111119 = AppleTextFieldColorsKt.appleTextFieldColors(c6994qI, 0);
                X body111119 = AMSUIKitTheme.INSTANCE.getTypography(c6994qI, 6).getBody();
                c6994qI.P(5004770);
                if ((i22 & 3670016) == 1048576) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                objA = c6994qI.A();
                if (z15) {
                    objA = new n1(onValueChange, 6);
                    c6994qI.t(objA);
                } else {
                    objA = new n1(onValueChange, 6);
                    c6994qI.t(objA);
                }
                c6994qI.Y(false);
                O0.i iVar1111113 = iVar3;
                int i2111111111111111111111117 = i22 << 3;
                int i2111111111111111111111118 = (i2111111111111111111111117 & 7168) | (i22 & 14);
                int i2111111111111111111111119 = ((i22 >> 3) & 7168) | 12779520 | (i2111111111111111111111117 & 3670016);
                String str1111113 = str3;
                boolean z11111115 = z13;
                I5.a(phoneNumber, (l) objA, iVarE111119, z14, body111119, hVarC, z11111115, null, t1111117, s12, true, 0, 0, null, c6510u5AppleTextFieldColors111119, c6994qI, i2111111111111111111111118, i2111111111111111111111119, 3956560);
                z16 = z11111115;
                s13 = s12;
                iVar4 = iVar1111113;
                str4 = str1111113;
            }
            s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p() { // from class: com.apple.mediaservices.amsuikit.pageview.controls.d
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        int iIntValue = ((Integer) obj2).intValue();
                        String str1111114 = phoneNumber;
                        l lVar = onValueChange;
                        int i21111111111111111111111110 = i10;
                        int i21111111111111111111111111 = i11;
                        return PhoneNumberFieldKt.PhoneNumberField$lambda$4(str1111114, iVar4, z14, str4, z16, s13, lVar, i21111111111111111111111110, i21111111111111111111111111, (InterfaceC6988n) obj, iIntValue);
                    }
                };
            }
        }
        i12 |= 24576;
        z13 = z11;
        i19 = i11 & 32;
        if (i19 != 0) {
            if ((196608 & i10) == 0) {
                s11 = s10;
                if (c6994qI.O(s11)) {
                    i20 = 131072;
                } else {
                    i20 = C.DEFAULT_BUFFER_SEGMENT_SIZE;
                }
                i12 |= i20;
            }
            if ((i11 & 64) != 0) {
                i12 |= 1572864;
            } else if ((i10 & 1572864) == 0) {
                if (c6994qI.C(onValueChange)) {
                    i21 = 1048576;
                } else {
                    i21 = 524288;
                }
                i12 |= i21;
            }
            if ((i12 & 599187) == 599186) {
                if (i23 != 0) {
                    iVar3 = O0.i.a.f14365a;
                } else {
                    iVar3 = iVar2;
                }
                if (i13 != 0) {
                    z12 = true;
                }
                if (i15 != 0) {
                    str3 = null;
                } else {
                    str3 = str2;
                }
                int i21111111111111111111111110 = 0;
                if (i17 != 0) {
                    z13 = false;
                }
                if (i19 != 0) {
                    s12 = S0.f34355f;
                } else {
                    s12 = s11;
                }
                c6994qI.P(1920005575);
                if (str3 != null) {
                }
                c6994qI.Y(false);
                O0.i iVarE1111110 = C2062f1.e(iVar3, 1.0f);
                i22 = i12;
                z14 = z12;
                T0 t1111118 = new T0(i21111111111111111111111110, 4, i21111111111111111111111110, BR.elapsedTimeFormatted);
                C6510u5 c6510u5AppleTextFieldColors1111110 = AppleTextFieldColorsKt.appleTextFieldColors(c6994qI, 0);
                X body1111110 = AMSUIKitTheme.INSTANCE.getTypography(c6994qI, 6).getBody();
                c6994qI.P(5004770);
                if ((i22 & 3670016) == 1048576) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                objA = c6994qI.A();
                if (z15) {
                    objA = new n1(onValueChange, 6);
                    c6994qI.t(objA);
                } else {
                    objA = new n1(onValueChange, 6);
                    c6994qI.t(objA);
                }
                c6994qI.Y(false);
                O0.i iVar1111114 = iVar3;
                int i21111111111111111111111111 = i22 << 3;
                int i21111111111111111111111112 = (i21111111111111111111111111 & 7168) | (i22 & 14);
                int i21111111111111111111111113 = ((i22 >> 3) & 7168) | 12779520 | (i21111111111111111111111111 & 3670016);
                String str1111114 = str3;
                boolean z11111116 = z13;
                I5.a(phoneNumber, (l) objA, iVarE1111110, z14, body1111110, hVarC, z11111116, null, t1111118, s12, true, 0, 0, null, c6510u5AppleTextFieldColors1111110, c6994qI, i21111111111111111111111112, i21111111111111111111111113, 3956560);
                z16 = z11111116;
                s13 = s12;
                iVar4 = iVar1111114;
                str4 = str1111114;
            } else {
                if (i23 != 0) {
                    iVar3 = O0.i.a.f14365a;
                } else {
                    iVar3 = iVar2;
                }
                if (i13 != 0) {
                    z12 = true;
                }
                if (i15 != 0) {
                    str3 = null;
                } else {
                    str3 = str2;
                }
                int i21111111111111111111111114 = 0;
                if (i17 != 0) {
                    z13 = false;
                }
                if (i19 != 0) {
                    s12 = S0.f34355f;
                } else {
                    s12 = s11;
                }
                c6994qI.P(1920005575);
                if (str3 != null) {
                }
                c6994qI.Y(false);
                O0.i iVarE1111111 = C2062f1.e(iVar3, 1.0f);
                i22 = i12;
                z14 = z12;
                T0 t1111119 = new T0(i21111111111111111111111114, 4, i21111111111111111111111114, BR.elapsedTimeFormatted);
                C6510u5 c6510u5AppleTextFieldColors1111111 = AppleTextFieldColorsKt.appleTextFieldColors(c6994qI, 0);
                X body1111111 = AMSUIKitTheme.INSTANCE.getTypography(c6994qI, 6).getBody();
                c6994qI.P(5004770);
                if ((i22 & 3670016) == 1048576) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                objA = c6994qI.A();
                if (z15) {
                    objA = new n1(onValueChange, 6);
                    c6994qI.t(objA);
                } else {
                    objA = new n1(onValueChange, 6);
                    c6994qI.t(objA);
                }
                c6994qI.Y(false);
                O0.i iVar1111115 = iVar3;
                int i21111111111111111111111115 = i22 << 3;
                int i21111111111111111111111116 = (i21111111111111111111111115 & 7168) | (i22 & 14);
                int i21111111111111111111111117 = ((i22 >> 3) & 7168) | 12779520 | (i21111111111111111111111115 & 3670016);
                String str1111115 = str3;
                boolean z11111117 = z13;
                I5.a(phoneNumber, (l) objA, iVarE1111111, z14, body1111111, hVarC, z11111117, null, t1111119, s12, true, 0, 0, null, c6510u5AppleTextFieldColors1111111, c6994qI, i21111111111111111111111116, i21111111111111111111111117, 3956560);
                z16 = z11111117;
                s13 = s12;
                iVar4 = iVar1111115;
                str4 = str1111115;
            }
            s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p() { // from class: com.apple.mediaservices.amsuikit.pageview.controls.d
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        int iIntValue = ((Integer) obj2).intValue();
                        String str1111116 = phoneNumber;
                        l lVar = onValueChange;
                        int i21111111111111111111111118 = i10;
                        int i21111111111111111111111119 = i11;
                        return PhoneNumberFieldKt.PhoneNumberField$lambda$4(str1111116, iVar4, z14, str4, z16, s13, lVar, i21111111111111111111111118, i21111111111111111111111119, (InterfaceC6988n) obj, iIntValue);
                    }
                };
            }
        }
        i12 |= 196608;
        s11 = s10;
        if ((i11 & 64) != 0) {
            i12 |= 1572864;
        } else if ((i10 & 1572864) == 0) {
            if (c6994qI.C(onValueChange)) {
                i21 = 1048576;
            } else {
                i21 = 524288;
            }
            i12 |= i21;
        }
        if ((i12 & 599187) == 599186) {
            if (i23 != 0) {
                iVar3 = O0.i.a.f14365a;
            } else {
                iVar3 = iVar2;
            }
            if (i13 != 0) {
                z12 = true;
            }
            if (i15 != 0) {
                str3 = null;
            } else {
                str3 = str2;
            }
            int i21111111111111111111111118 = 0;
            if (i17 != 0) {
                z13 = false;
            }
            if (i19 != 0) {
                s12 = S0.f34355f;
            } else {
                s12 = s11;
            }
            c6994qI.P(1920005575);
            if (str3 != null) {
            }
            c6994qI.Y(false);
            O0.i iVarE1111112 = C2062f1.e(iVar3, 1.0f);
            i22 = i12;
            z14 = z12;
            T0 t11111110 = new T0(i21111111111111111111111118, 4, i21111111111111111111111118, BR.elapsedTimeFormatted);
            C6510u5 c6510u5AppleTextFieldColors1111112 = AppleTextFieldColorsKt.appleTextFieldColors(c6994qI, 0);
            X body1111112 = AMSUIKitTheme.INSTANCE.getTypography(c6994qI, 6).getBody();
            c6994qI.P(5004770);
            if ((i22 & 3670016) == 1048576) {
                z15 = true;
            } else {
                z15 = false;
            }
            objA = c6994qI.A();
            if (z15) {
                objA = new n1(onValueChange, 6);
                c6994qI.t(objA);
            } else {
                objA = new n1(onValueChange, 6);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            O0.i iVar1111116 = iVar3;
            int i21111111111111111111111119 = i22 << 3;
            int i211111111111111111111111110 = (i21111111111111111111111119 & 7168) | (i22 & 14);
            int i211111111111111111111111111 = ((i22 >> 3) & 7168) | 12779520 | (i21111111111111111111111119 & 3670016);
            String str1111116 = str3;
            boolean z11111118 = z13;
            I5.a(phoneNumber, (l) objA, iVarE1111112, z14, body1111112, hVarC, z11111118, null, t11111110, s12, true, 0, 0, null, c6510u5AppleTextFieldColors1111112, c6994qI, i211111111111111111111111110, i211111111111111111111111111, 3956560);
            z16 = z11111118;
            s13 = s12;
            iVar4 = iVar1111116;
            str4 = str1111116;
        } else {
            if (i23 != 0) {
                iVar3 = O0.i.a.f14365a;
            } else {
                iVar3 = iVar2;
            }
            if (i13 != 0) {
                z12 = true;
            }
            if (i15 != 0) {
                str3 = null;
            } else {
                str3 = str2;
            }
            int i211111111111111111111111112 = 0;
            if (i17 != 0) {
                z13 = false;
            }
            if (i19 != 0) {
                s12 = S0.f34355f;
            } else {
                s12 = s11;
            }
            c6994qI.P(1920005575);
            if (str3 != null) {
            }
            c6994qI.Y(false);
            O0.i iVarE1111113 = C2062f1.e(iVar3, 1.0f);
            i22 = i12;
            z14 = z12;
            T0 t11111111 = new T0(i211111111111111111111111112, 4, i211111111111111111111111112, BR.elapsedTimeFormatted);
            C6510u5 c6510u5AppleTextFieldColors1111113 = AppleTextFieldColorsKt.appleTextFieldColors(c6994qI, 0);
            X body1111113 = AMSUIKitTheme.INSTANCE.getTypography(c6994qI, 6).getBody();
            c6994qI.P(5004770);
            if ((i22 & 3670016) == 1048576) {
                z15 = true;
            } else {
                z15 = false;
            }
            objA = c6994qI.A();
            if (z15) {
                objA = new n1(onValueChange, 6);
                c6994qI.t(objA);
            } else {
                objA = new n1(onValueChange, 6);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            O0.i iVar1111117 = iVar3;
            int i211111111111111111111111113 = i22 << 3;
            int i211111111111111111111111114 = (i211111111111111111111111113 & 7168) | (i22 & 14);
            int i211111111111111111111111115 = ((i22 >> 3) & 7168) | 12779520 | (i211111111111111111111111113 & 3670016);
            String str1111117 = str3;
            boolean z11111119 = z13;
            I5.a(phoneNumber, (l) objA, iVarE1111113, z14, body1111113, hVarC, z11111119, null, t11111111, s12, true, 0, 0, null, c6510u5AppleTextFieldColors1111113, c6994qI, i211111111111111111111111114, i211111111111111111111111115, 3956560);
            z16 = z11111119;
            s13 = s12;
            iVar4 = iVar1111117;
            str4 = str1111117;
        }
        s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: com.apple.mediaservices.amsuikit.pageview.controls.d
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    String str1111118 = phoneNumber;
                    l lVar = onValueChange;
                    int i211111111111111111111111116 = i10;
                    int i211111111111111111111111117 = i11;
                    return PhoneNumberFieldKt.PhoneNumberField$lambda$4(str1111118, iVar4, z14, str4, z16, s13, lVar, i211111111111111111111111116, i211111111111111111111111117, (InterfaceC6988n) obj, iIntValue);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PhoneNumberField$lambda$3$lambda$2(l lVar, String newValue) throws IOException {
        kotlin.jvm.internal.l.g(newValue, "newValue");
        StringBuilder sb2 = new StringBuilder();
        int length = newValue.length();
        for (int i10 = 0; i10 < length; i10++) {
            char cCharAt = newValue.charAt(i10);
            if (Character.isDigit(cCharAt)) {
                sb2.append(cCharAt);
            }
        }
        String string = sb2.toString();
        if (string.length() <= 15) {
            lVar.invoke(string);
        }
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PhoneNumberField$lambda$4(String str, O0.i iVar, boolean z10, String str2, boolean z11, S0 s10, l lVar, int i10, int i11, InterfaceC6988n interfaceC6988n, int i12) {
        PhoneNumberField(str, iVar, z10, str2, z11, s10, lVar, interfaceC6988n, o.m(i10 | 1), i11);
        return Unit.f62964a;
    }

    private static final void PhoneNumberFieldPreview(InterfaceC6988n interfaceC6988n, final int i10) {
        C6994q c6994qI = interfaceC6988n.i(-1558578700);
        if (i10 == 0 && c6994qI.j()) {
            c6994qI.I();
        } else {
            AMSUIKitThemeKt.AMSUIKitTheme(false, false, null, null, null, null, null, ComposableSingletons$PhoneNumberFieldKt.INSTANCE.m372getLambda$1016958544$AMSUIKit_release(), c6994qI, 12582912, 127);
        }
        p506z0.S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: com.apple.mediaservices.amsuikit.pageview.controls.c
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    return PhoneNumberFieldKt.PhoneNumberFieldPreview$lambda$5(i10, (InterfaceC6988n) obj, iIntValue);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PhoneNumberFieldPreview$lambda$5(int i10, InterfaceC6988n interfaceC6988n, int i11) {
        PhoneNumberFieldPreview(interfaceC6988n, o.m(i10 | 1));
        return Unit.f62964a;
    }
}
