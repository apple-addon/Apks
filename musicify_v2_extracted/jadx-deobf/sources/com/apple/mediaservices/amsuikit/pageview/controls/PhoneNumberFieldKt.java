package com.apple.mediaservices.amsuikit.pageview.controls;

import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.apple.mediaservices.amsuikit.p588ui.theme.AMSUIKitTheme;
import com.apple.mediaservices.amsuikit.p588ui.theme.AMSUIKitThemeKt;
import com.google.android.exoplayer2.C16311C;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p151H0.C1852h;
import p151H0.C1853i;
import p212K.C3033n1;
import p294O0.InterfaceC4280i;
import p377S.C5589f1;
import p558b0.C9635S0;
import p558b0.C9638T0;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p920w0.C23926I5;
import p920w0.C23995S5;
import p920w0.C24206u5;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;
import p985z1.C25665X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000.\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\u001a_\u0010\r\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u000b0\nH\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a\u000f\u0010\u000f\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\u000f\u0010\u0010\"\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m26487d2 = {"", "phoneNumber", "LO0/i;", "modifier", "", "enabled", "placeholder", "isError", "Lb0/S0;", "keyboardActions", "Lkotlin/Function1;", "", "onValueChange", "PhoneNumberField", "(Ljava/lang/String;LO0/i;ZLjava/lang/String;ZLb0/S0;Loi/l;Lz0/n;II)V", "PhoneNumberFieldPreview", "(Lz0/n;I)V", "", "MAX_PHONE_NUMBER_LENGTH", "I", "AMSUIKit_release"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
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
    public static final void PhoneNumberField(final String phoneNumber, InterfaceC4280i interfaceC4280i, boolean z10, String str, boolean z11, C9635S0 c9635s0, final InterfaceC21233l<? super String, Unit> onValueChange, InterfaceC25604n interfaceC25604n, final int i10, final int i11) {
        int i12;
        InterfaceC4280i interfaceC4280i2;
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
        C9635S0 c9635s1;
        int i20;
        int i21;
        InterfaceC4280i interfaceC4280i3;
        final String str3;
        C9635S0 c9635s2;
        int i22;
        final boolean z14;
        boolean z15;
        Object objMo31795A;
        final boolean z16;
        final C9635S0 c9635s3;
        final InterfaceC4280i interfaceC4280i4;
        final String str4;
        C25550S0 c25550s0M31919a0;
        C19981l.m26525g(phoneNumber, "phoneNumber");
        C19981l.m26525g(onValueChange, "onValueChange");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(873505324);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (c25613qMo31819i.mo31809O(phoneNumber) ? 4 : 2) | i10;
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
                    z12 = z10;
                    if (c25613qMo31819i.mo31813c(z12)) {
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
                        if (c25613qMo31819i.mo31809O(str2)) {
                            i16 = C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                        } else {
                            i16 = 1024;
                        }
                        i12 |= i16;
                    }
                    i17 = i11 & 16;
                    if (i17 != 0) {
                        if ((i10 & 24576) == 0) {
                            z13 = z11;
                            if (c25613qMo31819i.mo31813c(z13)) {
                                i18 = C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                            } else {
                                i18 = C16311C.ROLE_FLAG_EASY_TO_READ;
                            }
                            i12 |= i18;
                        }
                        i19 = i11 & 32;
                        if (i19 != 0) {
                            if ((196608 & i10) == 0) {
                                c9635s1 = c9635s0;
                                if (c25613qMo31819i.mo31809O(c9635s1)) {
                                    i20 = 131072;
                                } else {
                                    i20 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
                                }
                                i12 |= i20;
                            }
                            if ((i11 & 64) != 0) {
                                i12 |= 1572864;
                            } else if ((i10 & 1572864) == 0) {
                                if (c25613qMo31819i.mo31797C(onValueChange)) {
                                    i21 = 1048576;
                                } else {
                                    i21 = 524288;
                                }
                                i12 |= i21;
                            }
                            if ((i12 & 599187) == 599186 || !c25613qMo31819i.mo31820j()) {
                                if (i23 != 0) {
                                    interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                                } else {
                                    interfaceC4280i3 = interfaceC4280i2;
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
                                    c9635s2 = C9635S0.f34882f;
                                } else {
                                    c9635s2 = c9635s1;
                                }
                                c25613qMo31819i.mo31810P(1920005575);
                                C1852h c1852hM3073c = str3 != null ? C1853i.m3073c(-1063155473, true, new InterfaceC21237p<InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.pageview.controls.PhoneNumberFieldKt$PhoneNumberField$placeholderComposable$1$1
                                    @Override // p803oi.InterfaceC21237p
                                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC25604n interfaceC25604n2, Integer num) {
                                        invoke(interfaceC25604n2, num.intValue());
                                        return Unit.f64582a;
                                    }

                                    public final void invoke(InterfaceC25604n interfaceC25604n2, int i25) {
                                        if ((i25 & 3) == 2 && interfaceC25604n2.mo31820j()) {
                                            interfaceC25604n2.mo31803I();
                                        } else {
                                            C23995S5.m30325b(str3, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AMSUIKitTheme.INSTANCE.getTypography(interfaceC25604n2, 6).getBody(), interfaceC25604n2, 0, 0, 131070);
                                        }
                                    }
                                }, c25613qMo31819i) : null;
                                c25613qMo31819i.m31917Y(false);
                                InterfaceC4280i interfaceC4280iM8194e = C5589f1.m8194e(interfaceC4280i3, 1.0f);
                                i22 = i12;
                                z14 = z12;
                                C9638T0 c9638t0 = new C9638T0(i24, 4, i24, C13449BR.elapsedTimeFormatted);
                                C24206u5 c24206u5AppleTextFieldColors = AppleTextFieldColorsKt.appleTextFieldColors(c25613qMo31819i, 0);
                                C25665X body = AMSUIKitTheme.INSTANCE.getTypography(c25613qMo31819i, 6).getBody();
                                c25613qMo31819i.mo31810P(5004770);
                                if ((i22 & 3670016) == 1048576) {
                                    z15 = true;
                                } else {
                                    z15 = false;
                                }
                                objMo31795A = c25613qMo31819i.mo31795A();
                                if (z15 || objMo31795A == InterfaceC25604n.a.f87992a) {
                                    objMo31795A = new C3033n1(onValueChange, 6);
                                    c25613qMo31819i.mo31830t(objMo31795A);
                                }
                                c25613qMo31819i.m31917Y(false);
                                InterfaceC4280i interfaceC4280i5 = interfaceC4280i3;
                                int i25 = i22 << 3;
                                int i26 = (i25 & 7168) | (i22 & 14);
                                int i27 = ((i22 >> 3) & 7168) | 12779520 | (i25 & 3670016);
                                String str5 = str3;
                                boolean z17 = z13;
                                C23926I5.m30289a(phoneNumber, (InterfaceC21233l) objMo31795A, interfaceC4280iM8194e, z14, body, c1852hM3073c, z17, null, c9638t0, c9635s2, true, 0, 0, null, c24206u5AppleTextFieldColors, c25613qMo31819i, i26, i27, 3956560);
                                z16 = z17;
                                c9635s3 = c9635s2;
                                interfaceC4280i4 = interfaceC4280i5;
                                str4 = str5;
                            } else {
                                c25613qMo31819i.mo31803I();
                                interfaceC4280i4 = interfaceC4280i2;
                                z14 = z12;
                                str4 = str2;
                                z16 = z13;
                                c9635s3 = c9635s1;
                            }
                            c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                            if (c25550s0M31919a0 != null) {
                                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.pageview.controls.d
                                    @Override // p803oi.InterfaceC21237p
                                    public final Object invoke(Object obj, Object obj2) {
                                        int iIntValue = ((Integer) obj2).intValue();
                                        String str6 = phoneNumber;
                                        InterfaceC21233l interfaceC21233l = onValueChange;
                                        int i28 = i10;
                                        int i29 = i11;
                                        return PhoneNumberFieldKt.PhoneNumberField$lambda$4(str6, interfaceC4280i4, z14, str4, z16, c9635s3, interfaceC21233l, i28, i29, (InterfaceC25604n) obj, iIntValue);
                                    }
                                };
                            }
                        }
                        i12 |= 196608;
                        c9635s1 = c9635s0;
                        if ((i11 & 64) != 0) {
                            i12 |= 1572864;
                        } else if ((i10 & 1572864) == 0) {
                            if (c25613qMo31819i.mo31797C(onValueChange)) {
                                i21 = 1048576;
                            } else {
                                i21 = 524288;
                            }
                            i12 |= i21;
                        }
                        if ((i12 & 599187) == 599186) {
                            if (i23 != 0) {
                                interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                            } else {
                                interfaceC4280i3 = interfaceC4280i2;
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
                                c9635s2 = C9635S0.f34882f;
                            } else {
                                c9635s2 = c9635s1;
                            }
                            c25613qMo31819i.mo31810P(1920005575);
                            if (str3 != null) {
                            }
                            c25613qMo31819i.m31917Y(false);
                            InterfaceC4280i interfaceC4280iM8194e2 = C5589f1.m8194e(interfaceC4280i3, 1.0f);
                            i22 = i12;
                            z14 = z12;
                            C9638T0 c9638t1 = new C9638T0(i28, 4, i28, C13449BR.elapsedTimeFormatted);
                            C24206u5 c24206u5AppleTextFieldColors2 = AppleTextFieldColorsKt.appleTextFieldColors(c25613qMo31819i, 0);
                            C25665X body2 = AMSUIKitTheme.INSTANCE.getTypography(c25613qMo31819i, 6).getBody();
                            c25613qMo31819i.mo31810P(5004770);
                            if ((i22 & 3670016) == 1048576) {
                                z15 = true;
                            } else {
                                z15 = false;
                            }
                            objMo31795A = c25613qMo31819i.mo31795A();
                            if (z15) {
                                objMo31795A = new C3033n1(onValueChange, 6);
                                c25613qMo31819i.mo31830t(objMo31795A);
                            } else {
                                objMo31795A = new C3033n1(onValueChange, 6);
                                c25613qMo31819i.mo31830t(objMo31795A);
                            }
                            c25613qMo31819i.m31917Y(false);
                            InterfaceC4280i interfaceC4280i6 = interfaceC4280i3;
                            int i29 = i22 << 3;
                            int i210 = (i29 & 7168) | (i22 & 14);
                            int i211 = ((i22 >> 3) & 7168) | 12779520 | (i29 & 3670016);
                            String str6 = str3;
                            boolean z18 = z13;
                            C23926I5.m30289a(phoneNumber, (InterfaceC21233l) objMo31795A, interfaceC4280iM8194e2, z14, body2, c1852hM3073c, z18, null, c9638t1, c9635s2, true, 0, 0, null, c24206u5AppleTextFieldColors2, c25613qMo31819i, i210, i211, 3956560);
                            z16 = z18;
                            c9635s3 = c9635s2;
                            interfaceC4280i4 = interfaceC4280i6;
                            str4 = str6;
                        } else {
                            if (i23 != 0) {
                                interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                            } else {
                                interfaceC4280i3 = interfaceC4280i2;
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
                                c9635s2 = C9635S0.f34882f;
                            } else {
                                c9635s2 = c9635s1;
                            }
                            c25613qMo31819i.mo31810P(1920005575);
                            if (str3 != null) {
                            }
                            c25613qMo31819i.m31917Y(false);
                            InterfaceC4280i interfaceC4280iM8194e3 = C5589f1.m8194e(interfaceC4280i3, 1.0f);
                            i22 = i12;
                            z14 = z12;
                            C9638T0 c9638t2 = new C9638T0(i212, 4, i212, C13449BR.elapsedTimeFormatted);
                            C24206u5 c24206u5AppleTextFieldColors3 = AppleTextFieldColorsKt.appleTextFieldColors(c25613qMo31819i, 0);
                            C25665X body3 = AMSUIKitTheme.INSTANCE.getTypography(c25613qMo31819i, 6).getBody();
                            c25613qMo31819i.mo31810P(5004770);
                            if ((i22 & 3670016) == 1048576) {
                                z15 = true;
                            } else {
                                z15 = false;
                            }
                            objMo31795A = c25613qMo31819i.mo31795A();
                            if (z15) {
                                objMo31795A = new C3033n1(onValueChange, 6);
                                c25613qMo31819i.mo31830t(objMo31795A);
                            } else {
                                objMo31795A = new C3033n1(onValueChange, 6);
                                c25613qMo31819i.mo31830t(objMo31795A);
                            }
                            c25613qMo31819i.m31917Y(false);
                            InterfaceC4280i interfaceC4280i7 = interfaceC4280i3;
                            int i213 = i22 << 3;
                            int i214 = (i213 & 7168) | (i22 & 14);
                            int i215 = ((i22 >> 3) & 7168) | 12779520 | (i213 & 3670016);
                            String str7 = str3;
                            boolean z19 = z13;
                            C23926I5.m30289a(phoneNumber, (InterfaceC21233l) objMo31795A, interfaceC4280iM8194e3, z14, body3, c1852hM3073c, z19, null, c9638t2, c9635s2, true, 0, 0, null, c24206u5AppleTextFieldColors3, c25613qMo31819i, i214, i215, 3956560);
                            z16 = z19;
                            c9635s3 = c9635s2;
                            interfaceC4280i4 = interfaceC4280i7;
                            str4 = str7;
                        }
                        c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                        if (c25550s0M31919a0 != null) {
                            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.pageview.controls.d
                                @Override // p803oi.InterfaceC21237p
                                public final Object invoke(Object obj, Object obj2) {
                                    int iIntValue = ((Integer) obj2).intValue();
                                    String str8 = phoneNumber;
                                    InterfaceC21233l interfaceC21233l = onValueChange;
                                    int i216 = i10;
                                    int i217 = i11;
                                    return PhoneNumberFieldKt.PhoneNumberField$lambda$4(str8, interfaceC4280i4, z14, str4, z16, c9635s3, interfaceC21233l, i216, i217, (InterfaceC25604n) obj, iIntValue);
                                }
                            };
                        }
                    }
                    i12 |= 24576;
                    z13 = z11;
                    i19 = i11 & 32;
                    if (i19 != 0) {
                        if ((196608 & i10) == 0) {
                            c9635s1 = c9635s0;
                            if (c25613qMo31819i.mo31809O(c9635s1)) {
                                i20 = 131072;
                            } else {
                                i20 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
                            }
                            i12 |= i20;
                        }
                        if ((i11 & 64) != 0) {
                            i12 |= 1572864;
                        } else if ((i10 & 1572864) == 0) {
                            if (c25613qMo31819i.mo31797C(onValueChange)) {
                                i21 = 1048576;
                            } else {
                                i21 = 524288;
                            }
                            i12 |= i21;
                        }
                        if ((i12 & 599187) == 599186) {
                            if (i23 != 0) {
                                interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                            } else {
                                interfaceC4280i3 = interfaceC4280i2;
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
                                c9635s2 = C9635S0.f34882f;
                            } else {
                                c9635s2 = c9635s1;
                            }
                            c25613qMo31819i.mo31810P(1920005575);
                            if (str3 != null) {
                            }
                            c25613qMo31819i.m31917Y(false);
                            InterfaceC4280i interfaceC4280iM8194e4 = C5589f1.m8194e(interfaceC4280i3, 1.0f);
                            i22 = i12;
                            z14 = z12;
                            C9638T0 c9638t3 = new C9638T0(i216, 4, i216, C13449BR.elapsedTimeFormatted);
                            C24206u5 c24206u5AppleTextFieldColors4 = AppleTextFieldColorsKt.appleTextFieldColors(c25613qMo31819i, 0);
                            C25665X body4 = AMSUIKitTheme.INSTANCE.getTypography(c25613qMo31819i, 6).getBody();
                            c25613qMo31819i.mo31810P(5004770);
                            if ((i22 & 3670016) == 1048576) {
                                z15 = true;
                            } else {
                                z15 = false;
                            }
                            objMo31795A = c25613qMo31819i.mo31795A();
                            if (z15) {
                                objMo31795A = new C3033n1(onValueChange, 6);
                                c25613qMo31819i.mo31830t(objMo31795A);
                            } else {
                                objMo31795A = new C3033n1(onValueChange, 6);
                                c25613qMo31819i.mo31830t(objMo31795A);
                            }
                            c25613qMo31819i.m31917Y(false);
                            InterfaceC4280i interfaceC4280i8 = interfaceC4280i3;
                            int i217 = i22 << 3;
                            int i218 = (i217 & 7168) | (i22 & 14);
                            int i219 = ((i22 >> 3) & 7168) | 12779520 | (i217 & 3670016);
                            String str8 = str3;
                            boolean z110 = z13;
                            C23926I5.m30289a(phoneNumber, (InterfaceC21233l) objMo31795A, interfaceC4280iM8194e4, z14, body4, c1852hM3073c, z110, null, c9638t3, c9635s2, true, 0, 0, null, c24206u5AppleTextFieldColors4, c25613qMo31819i, i218, i219, 3956560);
                            z16 = z110;
                            c9635s3 = c9635s2;
                            interfaceC4280i4 = interfaceC4280i8;
                            str4 = str8;
                        } else {
                            if (i23 != 0) {
                                interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                            } else {
                                interfaceC4280i3 = interfaceC4280i2;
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
                                c9635s2 = C9635S0.f34882f;
                            } else {
                                c9635s2 = c9635s1;
                            }
                            c25613qMo31819i.mo31810P(1920005575);
                            if (str3 != null) {
                            }
                            c25613qMo31819i.m31917Y(false);
                            InterfaceC4280i interfaceC4280iM8194e5 = C5589f1.m8194e(interfaceC4280i3, 1.0f);
                            i22 = i12;
                            z14 = z12;
                            C9638T0 c9638t4 = new C9638T0(i2110, 4, i2110, C13449BR.elapsedTimeFormatted);
                            C24206u5 c24206u5AppleTextFieldColors5 = AppleTextFieldColorsKt.appleTextFieldColors(c25613qMo31819i, 0);
                            C25665X body5 = AMSUIKitTheme.INSTANCE.getTypography(c25613qMo31819i, 6).getBody();
                            c25613qMo31819i.mo31810P(5004770);
                            if ((i22 & 3670016) == 1048576) {
                                z15 = true;
                            } else {
                                z15 = false;
                            }
                            objMo31795A = c25613qMo31819i.mo31795A();
                            if (z15) {
                                objMo31795A = new C3033n1(onValueChange, 6);
                                c25613qMo31819i.mo31830t(objMo31795A);
                            } else {
                                objMo31795A = new C3033n1(onValueChange, 6);
                                c25613qMo31819i.mo31830t(objMo31795A);
                            }
                            c25613qMo31819i.m31917Y(false);
                            InterfaceC4280i interfaceC4280i9 = interfaceC4280i3;
                            int i2111 = i22 << 3;
                            int i2112 = (i2111 & 7168) | (i22 & 14);
                            int i2113 = ((i22 >> 3) & 7168) | 12779520 | (i2111 & 3670016);
                            String str9 = str3;
                            boolean z111 = z13;
                            C23926I5.m30289a(phoneNumber, (InterfaceC21233l) objMo31795A, interfaceC4280iM8194e5, z14, body5, c1852hM3073c, z111, null, c9638t4, c9635s2, true, 0, 0, null, c24206u5AppleTextFieldColors5, c25613qMo31819i, i2112, i2113, 3956560);
                            z16 = z111;
                            c9635s3 = c9635s2;
                            interfaceC4280i4 = interfaceC4280i9;
                            str4 = str9;
                        }
                        c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                        if (c25550s0M31919a0 != null) {
                            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.pageview.controls.d
                                @Override // p803oi.InterfaceC21237p
                                public final Object invoke(Object obj, Object obj2) {
                                    int iIntValue = ((Integer) obj2).intValue();
                                    String str10 = phoneNumber;
                                    InterfaceC21233l interfaceC21233l = onValueChange;
                                    int i2114 = i10;
                                    int i2115 = i11;
                                    return PhoneNumberFieldKt.PhoneNumberField$lambda$4(str10, interfaceC4280i4, z14, str4, z16, c9635s3, interfaceC21233l, i2114, i2115, (InterfaceC25604n) obj, iIntValue);
                                }
                            };
                        }
                    }
                    i12 |= 196608;
                    c9635s1 = c9635s0;
                    if ((i11 & 64) != 0) {
                        i12 |= 1572864;
                    } else if ((i10 & 1572864) == 0) {
                        if (c25613qMo31819i.mo31797C(onValueChange)) {
                            i21 = 1048576;
                        } else {
                            i21 = 524288;
                        }
                        i12 |= i21;
                    }
                    if ((i12 & 599187) == 599186) {
                        if (i23 != 0) {
                            interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                        } else {
                            interfaceC4280i3 = interfaceC4280i2;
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
                            c9635s2 = C9635S0.f34882f;
                        } else {
                            c9635s2 = c9635s1;
                        }
                        c25613qMo31819i.mo31810P(1920005575);
                        if (str3 != null) {
                        }
                        c25613qMo31819i.m31917Y(false);
                        InterfaceC4280i interfaceC4280iM8194e6 = C5589f1.m8194e(interfaceC4280i3, 1.0f);
                        i22 = i12;
                        z14 = z12;
                        C9638T0 c9638t5 = new C9638T0(i2114, 4, i2114, C13449BR.elapsedTimeFormatted);
                        C24206u5 c24206u5AppleTextFieldColors6 = AppleTextFieldColorsKt.appleTextFieldColors(c25613qMo31819i, 0);
                        C25665X body6 = AMSUIKitTheme.INSTANCE.getTypography(c25613qMo31819i, 6).getBody();
                        c25613qMo31819i.mo31810P(5004770);
                        if ((i22 & 3670016) == 1048576) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        objMo31795A = c25613qMo31819i.mo31795A();
                        if (z15) {
                            objMo31795A = new C3033n1(onValueChange, 6);
                            c25613qMo31819i.mo31830t(objMo31795A);
                        } else {
                            objMo31795A = new C3033n1(onValueChange, 6);
                            c25613qMo31819i.mo31830t(objMo31795A);
                        }
                        c25613qMo31819i.m31917Y(false);
                        InterfaceC4280i interfaceC4280i10 = interfaceC4280i3;
                        int i2115 = i22 << 3;
                        int i2116 = (i2115 & 7168) | (i22 & 14);
                        int i2117 = ((i22 >> 3) & 7168) | 12779520 | (i2115 & 3670016);
                        String str10 = str3;
                        boolean z112 = z13;
                        C23926I5.m30289a(phoneNumber, (InterfaceC21233l) objMo31795A, interfaceC4280iM8194e6, z14, body6, c1852hM3073c, z112, null, c9638t5, c9635s2, true, 0, 0, null, c24206u5AppleTextFieldColors6, c25613qMo31819i, i2116, i2117, 3956560);
                        z16 = z112;
                        c9635s3 = c9635s2;
                        interfaceC4280i4 = interfaceC4280i10;
                        str4 = str10;
                    } else {
                        if (i23 != 0) {
                            interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                        } else {
                            interfaceC4280i3 = interfaceC4280i2;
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
                            c9635s2 = C9635S0.f34882f;
                        } else {
                            c9635s2 = c9635s1;
                        }
                        c25613qMo31819i.mo31810P(1920005575);
                        if (str3 != null) {
                        }
                        c25613qMo31819i.m31917Y(false);
                        InterfaceC4280i interfaceC4280iM8194e7 = C5589f1.m8194e(interfaceC4280i3, 1.0f);
                        i22 = i12;
                        z14 = z12;
                        C9638T0 c9638t6 = new C9638T0(i2118, 4, i2118, C13449BR.elapsedTimeFormatted);
                        C24206u5 c24206u5AppleTextFieldColors7 = AppleTextFieldColorsKt.appleTextFieldColors(c25613qMo31819i, 0);
                        C25665X body7 = AMSUIKitTheme.INSTANCE.getTypography(c25613qMo31819i, 6).getBody();
                        c25613qMo31819i.mo31810P(5004770);
                        if ((i22 & 3670016) == 1048576) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        objMo31795A = c25613qMo31819i.mo31795A();
                        if (z15) {
                            objMo31795A = new C3033n1(onValueChange, 6);
                            c25613qMo31819i.mo31830t(objMo31795A);
                        } else {
                            objMo31795A = new C3033n1(onValueChange, 6);
                            c25613qMo31819i.mo31830t(objMo31795A);
                        }
                        c25613qMo31819i.m31917Y(false);
                        InterfaceC4280i interfaceC4280i11 = interfaceC4280i3;
                        int i2119 = i22 << 3;
                        int i21110 = (i2119 & 7168) | (i22 & 14);
                        int i21111 = ((i22 >> 3) & 7168) | 12779520 | (i2119 & 3670016);
                        String str11 = str3;
                        boolean z113 = z13;
                        C23926I5.m30289a(phoneNumber, (InterfaceC21233l) objMo31795A, interfaceC4280iM8194e7, z14, body7, c1852hM3073c, z113, null, c9638t6, c9635s2, true, 0, 0, null, c24206u5AppleTextFieldColors7, c25613qMo31819i, i21110, i21111, 3956560);
                        z16 = z113;
                        c9635s3 = c9635s2;
                        interfaceC4280i4 = interfaceC4280i11;
                        str4 = str11;
                    }
                    c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                    if (c25550s0M31919a0 != null) {
                        c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.pageview.controls.d
                            @Override // p803oi.InterfaceC21237p
                            public final Object invoke(Object obj, Object obj2) {
                                int iIntValue = ((Integer) obj2).intValue();
                                String str12 = phoneNumber;
                                InterfaceC21233l interfaceC21233l = onValueChange;
                                int i21112 = i10;
                                int i21113 = i11;
                                return PhoneNumberFieldKt.PhoneNumberField$lambda$4(str12, interfaceC4280i4, z14, str4, z16, c9635s3, interfaceC21233l, i21112, i21113, (InterfaceC25604n) obj, iIntValue);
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
                        if (c25613qMo31819i.mo31813c(z13)) {
                            i18 = C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                        } else {
                            i18 = C16311C.ROLE_FLAG_EASY_TO_READ;
                        }
                        i12 |= i18;
                    }
                    i19 = i11 & 32;
                    if (i19 != 0) {
                        if ((196608 & i10) == 0) {
                            c9635s1 = c9635s0;
                            if (c25613qMo31819i.mo31809O(c9635s1)) {
                                i20 = 131072;
                            } else {
                                i20 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
                            }
                            i12 |= i20;
                        }
                        if ((i11 & 64) != 0) {
                            i12 |= 1572864;
                        } else if ((i10 & 1572864) == 0) {
                            if (c25613qMo31819i.mo31797C(onValueChange)) {
                                i21 = 1048576;
                            } else {
                                i21 = 524288;
                            }
                            i12 |= i21;
                        }
                        if ((i12 & 599187) == 599186) {
                            if (i23 != 0) {
                                interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                            } else {
                                interfaceC4280i3 = interfaceC4280i2;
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
                                c9635s2 = C9635S0.f34882f;
                            } else {
                                c9635s2 = c9635s1;
                            }
                            c25613qMo31819i.mo31810P(1920005575);
                            if (str3 != null) {
                            }
                            c25613qMo31819i.m31917Y(false);
                            InterfaceC4280i interfaceC4280iM8194e8 = C5589f1.m8194e(interfaceC4280i3, 1.0f);
                            i22 = i12;
                            z14 = z12;
                            C9638T0 c9638t7 = new C9638T0(i21112, 4, i21112, C13449BR.elapsedTimeFormatted);
                            C24206u5 c24206u5AppleTextFieldColors8 = AppleTextFieldColorsKt.appleTextFieldColors(c25613qMo31819i, 0);
                            C25665X body8 = AMSUIKitTheme.INSTANCE.getTypography(c25613qMo31819i, 6).getBody();
                            c25613qMo31819i.mo31810P(5004770);
                            if ((i22 & 3670016) == 1048576) {
                                z15 = true;
                            } else {
                                z15 = false;
                            }
                            objMo31795A = c25613qMo31819i.mo31795A();
                            if (z15) {
                                objMo31795A = new C3033n1(onValueChange, 6);
                                c25613qMo31819i.mo31830t(objMo31795A);
                            } else {
                                objMo31795A = new C3033n1(onValueChange, 6);
                                c25613qMo31819i.mo31830t(objMo31795A);
                            }
                            c25613qMo31819i.m31917Y(false);
                            InterfaceC4280i interfaceC4280i12 = interfaceC4280i3;
                            int i21113 = i22 << 3;
                            int i21114 = (i21113 & 7168) | (i22 & 14);
                            int i21115 = ((i22 >> 3) & 7168) | 12779520 | (i21113 & 3670016);
                            String str12 = str3;
                            boolean z114 = z13;
                            C23926I5.m30289a(phoneNumber, (InterfaceC21233l) objMo31795A, interfaceC4280iM8194e8, z14, body8, c1852hM3073c, z114, null, c9638t7, c9635s2, true, 0, 0, null, c24206u5AppleTextFieldColors8, c25613qMo31819i, i21114, i21115, 3956560);
                            z16 = z114;
                            c9635s3 = c9635s2;
                            interfaceC4280i4 = interfaceC4280i12;
                            str4 = str12;
                        } else {
                            if (i23 != 0) {
                                interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                            } else {
                                interfaceC4280i3 = interfaceC4280i2;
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
                                c9635s2 = C9635S0.f34882f;
                            } else {
                                c9635s2 = c9635s1;
                            }
                            c25613qMo31819i.mo31810P(1920005575);
                            if (str3 != null) {
                            }
                            c25613qMo31819i.m31917Y(false);
                            InterfaceC4280i interfaceC4280iM8194e9 = C5589f1.m8194e(interfaceC4280i3, 1.0f);
                            i22 = i12;
                            z14 = z12;
                            C9638T0 c9638t8 = new C9638T0(i21116, 4, i21116, C13449BR.elapsedTimeFormatted);
                            C24206u5 c24206u5AppleTextFieldColors9 = AppleTextFieldColorsKt.appleTextFieldColors(c25613qMo31819i, 0);
                            C25665X body9 = AMSUIKitTheme.INSTANCE.getTypography(c25613qMo31819i, 6).getBody();
                            c25613qMo31819i.mo31810P(5004770);
                            if ((i22 & 3670016) == 1048576) {
                                z15 = true;
                            } else {
                                z15 = false;
                            }
                            objMo31795A = c25613qMo31819i.mo31795A();
                            if (z15) {
                                objMo31795A = new C3033n1(onValueChange, 6);
                                c25613qMo31819i.mo31830t(objMo31795A);
                            } else {
                                objMo31795A = new C3033n1(onValueChange, 6);
                                c25613qMo31819i.mo31830t(objMo31795A);
                            }
                            c25613qMo31819i.m31917Y(false);
                            InterfaceC4280i interfaceC4280i13 = interfaceC4280i3;
                            int i21117 = i22 << 3;
                            int i21118 = (i21117 & 7168) | (i22 & 14);
                            int i21119 = ((i22 >> 3) & 7168) | 12779520 | (i21117 & 3670016);
                            String str13 = str3;
                            boolean z115 = z13;
                            C23926I5.m30289a(phoneNumber, (InterfaceC21233l) objMo31795A, interfaceC4280iM8194e9, z14, body9, c1852hM3073c, z115, null, c9638t8, c9635s2, true, 0, 0, null, c24206u5AppleTextFieldColors9, c25613qMo31819i, i21118, i21119, 3956560);
                            z16 = z115;
                            c9635s3 = c9635s2;
                            interfaceC4280i4 = interfaceC4280i13;
                            str4 = str13;
                        }
                        c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                        if (c25550s0M31919a0 != null) {
                            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.pageview.controls.d
                                @Override // p803oi.InterfaceC21237p
                                public final Object invoke(Object obj, Object obj2) {
                                    int iIntValue = ((Integer) obj2).intValue();
                                    String str14 = phoneNumber;
                                    InterfaceC21233l interfaceC21233l = onValueChange;
                                    int i211110 = i10;
                                    int i211111 = i11;
                                    return PhoneNumberFieldKt.PhoneNumberField$lambda$4(str14, interfaceC4280i4, z14, str4, z16, c9635s3, interfaceC21233l, i211110, i211111, (InterfaceC25604n) obj, iIntValue);
                                }
                            };
                        }
                    }
                    i12 |= 196608;
                    c9635s1 = c9635s0;
                    if ((i11 & 64) != 0) {
                        i12 |= 1572864;
                    } else if ((i10 & 1572864) == 0) {
                        if (c25613qMo31819i.mo31797C(onValueChange)) {
                            i21 = 1048576;
                        } else {
                            i21 = 524288;
                        }
                        i12 |= i21;
                    }
                    if ((i12 & 599187) == 599186) {
                        if (i23 != 0) {
                            interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                        } else {
                            interfaceC4280i3 = interfaceC4280i2;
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
                            c9635s2 = C9635S0.f34882f;
                        } else {
                            c9635s2 = c9635s1;
                        }
                        c25613qMo31819i.mo31810P(1920005575);
                        if (str3 != null) {
                        }
                        c25613qMo31819i.m31917Y(false);
                        InterfaceC4280i interfaceC4280iM8194e10 = C5589f1.m8194e(interfaceC4280i3, 1.0f);
                        i22 = i12;
                        z14 = z12;
                        C9638T0 c9638t9 = new C9638T0(i211110, 4, i211110, C13449BR.elapsedTimeFormatted);
                        C24206u5 c24206u5AppleTextFieldColors10 = AppleTextFieldColorsKt.appleTextFieldColors(c25613qMo31819i, 0);
                        C25665X body10 = AMSUIKitTheme.INSTANCE.getTypography(c25613qMo31819i, 6).getBody();
                        c25613qMo31819i.mo31810P(5004770);
                        if ((i22 & 3670016) == 1048576) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        objMo31795A = c25613qMo31819i.mo31795A();
                        if (z15) {
                            objMo31795A = new C3033n1(onValueChange, 6);
                            c25613qMo31819i.mo31830t(objMo31795A);
                        } else {
                            objMo31795A = new C3033n1(onValueChange, 6);
                            c25613qMo31819i.mo31830t(objMo31795A);
                        }
                        c25613qMo31819i.m31917Y(false);
                        InterfaceC4280i interfaceC4280i14 = interfaceC4280i3;
                        int i211111 = i22 << 3;
                        int i211112 = (i211111 & 7168) | (i22 & 14);
                        int i211113 = ((i22 >> 3) & 7168) | 12779520 | (i211111 & 3670016);
                        String str14 = str3;
                        boolean z116 = z13;
                        C23926I5.m30289a(phoneNumber, (InterfaceC21233l) objMo31795A, interfaceC4280iM8194e10, z14, body10, c1852hM3073c, z116, null, c9638t9, c9635s2, true, 0, 0, null, c24206u5AppleTextFieldColors10, c25613qMo31819i, i211112, i211113, 3956560);
                        z16 = z116;
                        c9635s3 = c9635s2;
                        interfaceC4280i4 = interfaceC4280i14;
                        str4 = str14;
                    } else {
                        if (i23 != 0) {
                            interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                        } else {
                            interfaceC4280i3 = interfaceC4280i2;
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
                            c9635s2 = C9635S0.f34882f;
                        } else {
                            c9635s2 = c9635s1;
                        }
                        c25613qMo31819i.mo31810P(1920005575);
                        if (str3 != null) {
                        }
                        c25613qMo31819i.m31917Y(false);
                        InterfaceC4280i interfaceC4280iM8194e11 = C5589f1.m8194e(interfaceC4280i3, 1.0f);
                        i22 = i12;
                        z14 = z12;
                        C9638T0 c9638t10 = new C9638T0(i211114, 4, i211114, C13449BR.elapsedTimeFormatted);
                        C24206u5 c24206u5AppleTextFieldColors11 = AppleTextFieldColorsKt.appleTextFieldColors(c25613qMo31819i, 0);
                        C25665X body11 = AMSUIKitTheme.INSTANCE.getTypography(c25613qMo31819i, 6).getBody();
                        c25613qMo31819i.mo31810P(5004770);
                        if ((i22 & 3670016) == 1048576) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        objMo31795A = c25613qMo31819i.mo31795A();
                        if (z15) {
                            objMo31795A = new C3033n1(onValueChange, 6);
                            c25613qMo31819i.mo31830t(objMo31795A);
                        } else {
                            objMo31795A = new C3033n1(onValueChange, 6);
                            c25613qMo31819i.mo31830t(objMo31795A);
                        }
                        c25613qMo31819i.m31917Y(false);
                        InterfaceC4280i interfaceC4280i15 = interfaceC4280i3;
                        int i211115 = i22 << 3;
                        int i211116 = (i211115 & 7168) | (i22 & 14);
                        int i211117 = ((i22 >> 3) & 7168) | 12779520 | (i211115 & 3670016);
                        String str15 = str3;
                        boolean z117 = z13;
                        C23926I5.m30289a(phoneNumber, (InterfaceC21233l) objMo31795A, interfaceC4280iM8194e11, z14, body11, c1852hM3073c, z117, null, c9638t10, c9635s2, true, 0, 0, null, c24206u5AppleTextFieldColors11, c25613qMo31819i, i211116, i211117, 3956560);
                        z16 = z117;
                        c9635s3 = c9635s2;
                        interfaceC4280i4 = interfaceC4280i15;
                        str4 = str15;
                    }
                    c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                    if (c25550s0M31919a0 != null) {
                        c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.pageview.controls.d
                            @Override // p803oi.InterfaceC21237p
                            public final Object invoke(Object obj, Object obj2) {
                                int iIntValue = ((Integer) obj2).intValue();
                                String str16 = phoneNumber;
                                InterfaceC21233l interfaceC21233l = onValueChange;
                                int i211118 = i10;
                                int i211119 = i11;
                                return PhoneNumberFieldKt.PhoneNumberField$lambda$4(str16, interfaceC4280i4, z14, str4, z16, c9635s3, interfaceC21233l, i211118, i211119, (InterfaceC25604n) obj, iIntValue);
                            }
                        };
                    }
                }
                i12 |= 24576;
                z13 = z11;
                i19 = i11 & 32;
                if (i19 != 0) {
                    if ((196608 & i10) == 0) {
                        c9635s1 = c9635s0;
                        if (c25613qMo31819i.mo31809O(c9635s1)) {
                            i20 = 131072;
                        } else {
                            i20 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
                        }
                        i12 |= i20;
                    }
                    if ((i11 & 64) != 0) {
                        i12 |= 1572864;
                    } else if ((i10 & 1572864) == 0) {
                        if (c25613qMo31819i.mo31797C(onValueChange)) {
                            i21 = 1048576;
                        } else {
                            i21 = 524288;
                        }
                        i12 |= i21;
                    }
                    if ((i12 & 599187) == 599186) {
                        if (i23 != 0) {
                            interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                        } else {
                            interfaceC4280i3 = interfaceC4280i2;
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
                            c9635s2 = C9635S0.f34882f;
                        } else {
                            c9635s2 = c9635s1;
                        }
                        c25613qMo31819i.mo31810P(1920005575);
                        if (str3 != null) {
                        }
                        c25613qMo31819i.m31917Y(false);
                        InterfaceC4280i interfaceC4280iM8194e12 = C5589f1.m8194e(interfaceC4280i3, 1.0f);
                        i22 = i12;
                        z14 = z12;
                        C9638T0 c9638t11 = new C9638T0(i211118, 4, i211118, C13449BR.elapsedTimeFormatted);
                        C24206u5 c24206u5AppleTextFieldColors12 = AppleTextFieldColorsKt.appleTextFieldColors(c25613qMo31819i, 0);
                        C25665X body12 = AMSUIKitTheme.INSTANCE.getTypography(c25613qMo31819i, 6).getBody();
                        c25613qMo31819i.mo31810P(5004770);
                        if ((i22 & 3670016) == 1048576) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        objMo31795A = c25613qMo31819i.mo31795A();
                        if (z15) {
                            objMo31795A = new C3033n1(onValueChange, 6);
                            c25613qMo31819i.mo31830t(objMo31795A);
                        } else {
                            objMo31795A = new C3033n1(onValueChange, 6);
                            c25613qMo31819i.mo31830t(objMo31795A);
                        }
                        c25613qMo31819i.m31917Y(false);
                        InterfaceC4280i interfaceC4280i16 = interfaceC4280i3;
                        int i211119 = i22 << 3;
                        int i2111110 = (i211119 & 7168) | (i22 & 14);
                        int i2111111 = ((i22 >> 3) & 7168) | 12779520 | (i211119 & 3670016);
                        String str16 = str3;
                        boolean z118 = z13;
                        C23926I5.m30289a(phoneNumber, (InterfaceC21233l) objMo31795A, interfaceC4280iM8194e12, z14, body12, c1852hM3073c, z118, null, c9638t11, c9635s2, true, 0, 0, null, c24206u5AppleTextFieldColors12, c25613qMo31819i, i2111110, i2111111, 3956560);
                        z16 = z118;
                        c9635s3 = c9635s2;
                        interfaceC4280i4 = interfaceC4280i16;
                        str4 = str16;
                    } else {
                        if (i23 != 0) {
                            interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                        } else {
                            interfaceC4280i3 = interfaceC4280i2;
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
                            c9635s2 = C9635S0.f34882f;
                        } else {
                            c9635s2 = c9635s1;
                        }
                        c25613qMo31819i.mo31810P(1920005575);
                        if (str3 != null) {
                        }
                        c25613qMo31819i.m31917Y(false);
                        InterfaceC4280i interfaceC4280iM8194e13 = C5589f1.m8194e(interfaceC4280i3, 1.0f);
                        i22 = i12;
                        z14 = z12;
                        C9638T0 c9638t12 = new C9638T0(i2111112, 4, i2111112, C13449BR.elapsedTimeFormatted);
                        C24206u5 c24206u5AppleTextFieldColors13 = AppleTextFieldColorsKt.appleTextFieldColors(c25613qMo31819i, 0);
                        C25665X body13 = AMSUIKitTheme.INSTANCE.getTypography(c25613qMo31819i, 6).getBody();
                        c25613qMo31819i.mo31810P(5004770);
                        if ((i22 & 3670016) == 1048576) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        objMo31795A = c25613qMo31819i.mo31795A();
                        if (z15) {
                            objMo31795A = new C3033n1(onValueChange, 6);
                            c25613qMo31819i.mo31830t(objMo31795A);
                        } else {
                            objMo31795A = new C3033n1(onValueChange, 6);
                            c25613qMo31819i.mo31830t(objMo31795A);
                        }
                        c25613qMo31819i.m31917Y(false);
                        InterfaceC4280i interfaceC4280i17 = interfaceC4280i3;
                        int i2111113 = i22 << 3;
                        int i2111114 = (i2111113 & 7168) | (i22 & 14);
                        int i2111115 = ((i22 >> 3) & 7168) | 12779520 | (i2111113 & 3670016);
                        String str17 = str3;
                        boolean z119 = z13;
                        C23926I5.m30289a(phoneNumber, (InterfaceC21233l) objMo31795A, interfaceC4280iM8194e13, z14, body13, c1852hM3073c, z119, null, c9638t12, c9635s2, true, 0, 0, null, c24206u5AppleTextFieldColors13, c25613qMo31819i, i2111114, i2111115, 3956560);
                        z16 = z119;
                        c9635s3 = c9635s2;
                        interfaceC4280i4 = interfaceC4280i17;
                        str4 = str17;
                    }
                    c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                    if (c25550s0M31919a0 != null) {
                        c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.pageview.controls.d
                            @Override // p803oi.InterfaceC21237p
                            public final Object invoke(Object obj, Object obj2) {
                                int iIntValue = ((Integer) obj2).intValue();
                                String str18 = phoneNumber;
                                InterfaceC21233l interfaceC21233l = onValueChange;
                                int i2111116 = i10;
                                int i2111117 = i11;
                                return PhoneNumberFieldKt.PhoneNumberField$lambda$4(str18, interfaceC4280i4, z14, str4, z16, c9635s3, interfaceC21233l, i2111116, i2111117, (InterfaceC25604n) obj, iIntValue);
                            }
                        };
                    }
                }
                i12 |= 196608;
                c9635s1 = c9635s0;
                if ((i11 & 64) != 0) {
                    i12 |= 1572864;
                } else if ((i10 & 1572864) == 0) {
                    if (c25613qMo31819i.mo31797C(onValueChange)) {
                        i21 = 1048576;
                    } else {
                        i21 = 524288;
                    }
                    i12 |= i21;
                }
                if ((i12 & 599187) == 599186) {
                    if (i23 != 0) {
                        interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                    } else {
                        interfaceC4280i3 = interfaceC4280i2;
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
                        c9635s2 = C9635S0.f34882f;
                    } else {
                        c9635s2 = c9635s1;
                    }
                    c25613qMo31819i.mo31810P(1920005575);
                    if (str3 != null) {
                    }
                    c25613qMo31819i.m31917Y(false);
                    InterfaceC4280i interfaceC4280iM8194e14 = C5589f1.m8194e(interfaceC4280i3, 1.0f);
                    i22 = i12;
                    z14 = z12;
                    C9638T0 c9638t13 = new C9638T0(i2111116, 4, i2111116, C13449BR.elapsedTimeFormatted);
                    C24206u5 c24206u5AppleTextFieldColors14 = AppleTextFieldColorsKt.appleTextFieldColors(c25613qMo31819i, 0);
                    C25665X body14 = AMSUIKitTheme.INSTANCE.getTypography(c25613qMo31819i, 6).getBody();
                    c25613qMo31819i.mo31810P(5004770);
                    if ((i22 & 3670016) == 1048576) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    objMo31795A = c25613qMo31819i.mo31795A();
                    if (z15) {
                        objMo31795A = new C3033n1(onValueChange, 6);
                        c25613qMo31819i.mo31830t(objMo31795A);
                    } else {
                        objMo31795A = new C3033n1(onValueChange, 6);
                        c25613qMo31819i.mo31830t(objMo31795A);
                    }
                    c25613qMo31819i.m31917Y(false);
                    InterfaceC4280i interfaceC4280i18 = interfaceC4280i3;
                    int i2111117 = i22 << 3;
                    int i2111118 = (i2111117 & 7168) | (i22 & 14);
                    int i2111119 = ((i22 >> 3) & 7168) | 12779520 | (i2111117 & 3670016);
                    String str18 = str3;
                    boolean z1110 = z13;
                    C23926I5.m30289a(phoneNumber, (InterfaceC21233l) objMo31795A, interfaceC4280iM8194e14, z14, body14, c1852hM3073c, z1110, null, c9638t13, c9635s2, true, 0, 0, null, c24206u5AppleTextFieldColors14, c25613qMo31819i, i2111118, i2111119, 3956560);
                    z16 = z1110;
                    c9635s3 = c9635s2;
                    interfaceC4280i4 = interfaceC4280i18;
                    str4 = str18;
                } else {
                    if (i23 != 0) {
                        interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                    } else {
                        interfaceC4280i3 = interfaceC4280i2;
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
                        c9635s2 = C9635S0.f34882f;
                    } else {
                        c9635s2 = c9635s1;
                    }
                    c25613qMo31819i.mo31810P(1920005575);
                    if (str3 != null) {
                    }
                    c25613qMo31819i.m31917Y(false);
                    InterfaceC4280i interfaceC4280iM8194e15 = C5589f1.m8194e(interfaceC4280i3, 1.0f);
                    i22 = i12;
                    z14 = z12;
                    C9638T0 c9638t14 = new C9638T0(i21111110, 4, i21111110, C13449BR.elapsedTimeFormatted);
                    C24206u5 c24206u5AppleTextFieldColors15 = AppleTextFieldColorsKt.appleTextFieldColors(c25613qMo31819i, 0);
                    C25665X body15 = AMSUIKitTheme.INSTANCE.getTypography(c25613qMo31819i, 6).getBody();
                    c25613qMo31819i.mo31810P(5004770);
                    if ((i22 & 3670016) == 1048576) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    objMo31795A = c25613qMo31819i.mo31795A();
                    if (z15) {
                        objMo31795A = new C3033n1(onValueChange, 6);
                        c25613qMo31819i.mo31830t(objMo31795A);
                    } else {
                        objMo31795A = new C3033n1(onValueChange, 6);
                        c25613qMo31819i.mo31830t(objMo31795A);
                    }
                    c25613qMo31819i.m31917Y(false);
                    InterfaceC4280i interfaceC4280i19 = interfaceC4280i3;
                    int i21111111 = i22 << 3;
                    int i21111112 = (i21111111 & 7168) | (i22 & 14);
                    int i21111113 = ((i22 >> 3) & 7168) | 12779520 | (i21111111 & 3670016);
                    String str19 = str3;
                    boolean z1111 = z13;
                    C23926I5.m30289a(phoneNumber, (InterfaceC21233l) objMo31795A, interfaceC4280iM8194e15, z14, body15, c1852hM3073c, z1111, null, c9638t14, c9635s2, true, 0, 0, null, c24206u5AppleTextFieldColors15, c25613qMo31819i, i21111112, i21111113, 3956560);
                    z16 = z1111;
                    c9635s3 = c9635s2;
                    interfaceC4280i4 = interfaceC4280i19;
                    str4 = str19;
                }
                c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.pageview.controls.d
                        @Override // p803oi.InterfaceC21237p
                        public final Object invoke(Object obj, Object obj2) {
                            int iIntValue = ((Integer) obj2).intValue();
                            String str110 = phoneNumber;
                            InterfaceC21233l interfaceC21233l = onValueChange;
                            int i21111114 = i10;
                            int i21111115 = i11;
                            return PhoneNumberFieldKt.PhoneNumberField$lambda$4(str110, interfaceC4280i4, z14, str4, z16, c9635s3, interfaceC21233l, i21111114, i21111115, (InterfaceC25604n) obj, iIntValue);
                        }
                    };
                }
            }
            i12 |= C13449BR.showDescription;
            z12 = z10;
            i15 = i11 & 8;
            if (i15 != 0) {
                if ((i10 & 3072) == 0) {
                    str2 = str;
                    if (c25613qMo31819i.mo31809O(str2)) {
                        i16 = C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                    } else {
                        i16 = 1024;
                    }
                    i12 |= i16;
                }
                i17 = i11 & 16;
                if (i17 != 0) {
                    if ((i10 & 24576) == 0) {
                        z13 = z11;
                        if (c25613qMo31819i.mo31813c(z13)) {
                            i18 = C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                        } else {
                            i18 = C16311C.ROLE_FLAG_EASY_TO_READ;
                        }
                        i12 |= i18;
                    }
                    i19 = i11 & 32;
                    if (i19 != 0) {
                        if ((196608 & i10) == 0) {
                            c9635s1 = c9635s0;
                            if (c25613qMo31819i.mo31809O(c9635s1)) {
                                i20 = 131072;
                            } else {
                                i20 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
                            }
                            i12 |= i20;
                        }
                        if ((i11 & 64) != 0) {
                            i12 |= 1572864;
                        } else if ((i10 & 1572864) == 0) {
                            if (c25613qMo31819i.mo31797C(onValueChange)) {
                                i21 = 1048576;
                            } else {
                                i21 = 524288;
                            }
                            i12 |= i21;
                        }
                        if ((i12 & 599187) == 599186) {
                            if (i23 != 0) {
                                interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                            } else {
                                interfaceC4280i3 = interfaceC4280i2;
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
                                c9635s2 = C9635S0.f34882f;
                            } else {
                                c9635s2 = c9635s1;
                            }
                            c25613qMo31819i.mo31810P(1920005575);
                            if (str3 != null) {
                            }
                            c25613qMo31819i.m31917Y(false);
                            InterfaceC4280i interfaceC4280iM8194e16 = C5589f1.m8194e(interfaceC4280i3, 1.0f);
                            i22 = i12;
                            z14 = z12;
                            C9638T0 c9638t15 = new C9638T0(i21111114, 4, i21111114, C13449BR.elapsedTimeFormatted);
                            C24206u5 c24206u5AppleTextFieldColors16 = AppleTextFieldColorsKt.appleTextFieldColors(c25613qMo31819i, 0);
                            C25665X body16 = AMSUIKitTheme.INSTANCE.getTypography(c25613qMo31819i, 6).getBody();
                            c25613qMo31819i.mo31810P(5004770);
                            if ((i22 & 3670016) == 1048576) {
                                z15 = true;
                            } else {
                                z15 = false;
                            }
                            objMo31795A = c25613qMo31819i.mo31795A();
                            if (z15) {
                                objMo31795A = new C3033n1(onValueChange, 6);
                                c25613qMo31819i.mo31830t(objMo31795A);
                            } else {
                                objMo31795A = new C3033n1(onValueChange, 6);
                                c25613qMo31819i.mo31830t(objMo31795A);
                            }
                            c25613qMo31819i.m31917Y(false);
                            InterfaceC4280i interfaceC4280i110 = interfaceC4280i3;
                            int i21111115 = i22 << 3;
                            int i21111116 = (i21111115 & 7168) | (i22 & 14);
                            int i21111117 = ((i22 >> 3) & 7168) | 12779520 | (i21111115 & 3670016);
                            String str110 = str3;
                            boolean z1112 = z13;
                            C23926I5.m30289a(phoneNumber, (InterfaceC21233l) objMo31795A, interfaceC4280iM8194e16, z14, body16, c1852hM3073c, z1112, null, c9638t15, c9635s2, true, 0, 0, null, c24206u5AppleTextFieldColors16, c25613qMo31819i, i21111116, i21111117, 3956560);
                            z16 = z1112;
                            c9635s3 = c9635s2;
                            interfaceC4280i4 = interfaceC4280i110;
                            str4 = str110;
                        } else {
                            if (i23 != 0) {
                                interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                            } else {
                                interfaceC4280i3 = interfaceC4280i2;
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
                                c9635s2 = C9635S0.f34882f;
                            } else {
                                c9635s2 = c9635s1;
                            }
                            c25613qMo31819i.mo31810P(1920005575);
                            if (str3 != null) {
                            }
                            c25613qMo31819i.m31917Y(false);
                            InterfaceC4280i interfaceC4280iM8194e17 = C5589f1.m8194e(interfaceC4280i3, 1.0f);
                            i22 = i12;
                            z14 = z12;
                            C9638T0 c9638t16 = new C9638T0(i21111118, 4, i21111118, C13449BR.elapsedTimeFormatted);
                            C24206u5 c24206u5AppleTextFieldColors17 = AppleTextFieldColorsKt.appleTextFieldColors(c25613qMo31819i, 0);
                            C25665X body17 = AMSUIKitTheme.INSTANCE.getTypography(c25613qMo31819i, 6).getBody();
                            c25613qMo31819i.mo31810P(5004770);
                            if ((i22 & 3670016) == 1048576) {
                                z15 = true;
                            } else {
                                z15 = false;
                            }
                            objMo31795A = c25613qMo31819i.mo31795A();
                            if (z15) {
                                objMo31795A = new C3033n1(onValueChange, 6);
                                c25613qMo31819i.mo31830t(objMo31795A);
                            } else {
                                objMo31795A = new C3033n1(onValueChange, 6);
                                c25613qMo31819i.mo31830t(objMo31795A);
                            }
                            c25613qMo31819i.m31917Y(false);
                            InterfaceC4280i interfaceC4280i111 = interfaceC4280i3;
                            int i21111119 = i22 << 3;
                            int i211111110 = (i21111119 & 7168) | (i22 & 14);
                            int i211111111 = ((i22 >> 3) & 7168) | 12779520 | (i21111119 & 3670016);
                            String str111 = str3;
                            boolean z1113 = z13;
                            C23926I5.m30289a(phoneNumber, (InterfaceC21233l) objMo31795A, interfaceC4280iM8194e17, z14, body17, c1852hM3073c, z1113, null, c9638t16, c9635s2, true, 0, 0, null, c24206u5AppleTextFieldColors17, c25613qMo31819i, i211111110, i211111111, 3956560);
                            z16 = z1113;
                            c9635s3 = c9635s2;
                            interfaceC4280i4 = interfaceC4280i111;
                            str4 = str111;
                        }
                        c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                        if (c25550s0M31919a0 != null) {
                            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.pageview.controls.d
                                @Override // p803oi.InterfaceC21237p
                                public final Object invoke(Object obj, Object obj2) {
                                    int iIntValue = ((Integer) obj2).intValue();
                                    String str112 = phoneNumber;
                                    InterfaceC21233l interfaceC21233l = onValueChange;
                                    int i211111112 = i10;
                                    int i211111113 = i11;
                                    return PhoneNumberFieldKt.PhoneNumberField$lambda$4(str112, interfaceC4280i4, z14, str4, z16, c9635s3, interfaceC21233l, i211111112, i211111113, (InterfaceC25604n) obj, iIntValue);
                                }
                            };
                        }
                    }
                    i12 |= 196608;
                    c9635s1 = c9635s0;
                    if ((i11 & 64) != 0) {
                        i12 |= 1572864;
                    } else if ((i10 & 1572864) == 0) {
                        if (c25613qMo31819i.mo31797C(onValueChange)) {
                            i21 = 1048576;
                        } else {
                            i21 = 524288;
                        }
                        i12 |= i21;
                    }
                    if ((i12 & 599187) == 599186) {
                        if (i23 != 0) {
                            interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                        } else {
                            interfaceC4280i3 = interfaceC4280i2;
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
                            c9635s2 = C9635S0.f34882f;
                        } else {
                            c9635s2 = c9635s1;
                        }
                        c25613qMo31819i.mo31810P(1920005575);
                        if (str3 != null) {
                        }
                        c25613qMo31819i.m31917Y(false);
                        InterfaceC4280i interfaceC4280iM8194e18 = C5589f1.m8194e(interfaceC4280i3, 1.0f);
                        i22 = i12;
                        z14 = z12;
                        C9638T0 c9638t17 = new C9638T0(i211111112, 4, i211111112, C13449BR.elapsedTimeFormatted);
                        C24206u5 c24206u5AppleTextFieldColors18 = AppleTextFieldColorsKt.appleTextFieldColors(c25613qMo31819i, 0);
                        C25665X body18 = AMSUIKitTheme.INSTANCE.getTypography(c25613qMo31819i, 6).getBody();
                        c25613qMo31819i.mo31810P(5004770);
                        if ((i22 & 3670016) == 1048576) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        objMo31795A = c25613qMo31819i.mo31795A();
                        if (z15) {
                            objMo31795A = new C3033n1(onValueChange, 6);
                            c25613qMo31819i.mo31830t(objMo31795A);
                        } else {
                            objMo31795A = new C3033n1(onValueChange, 6);
                            c25613qMo31819i.mo31830t(objMo31795A);
                        }
                        c25613qMo31819i.m31917Y(false);
                        InterfaceC4280i interfaceC4280i112 = interfaceC4280i3;
                        int i211111113 = i22 << 3;
                        int i211111114 = (i211111113 & 7168) | (i22 & 14);
                        int i211111115 = ((i22 >> 3) & 7168) | 12779520 | (i211111113 & 3670016);
                        String str112 = str3;
                        boolean z1114 = z13;
                        C23926I5.m30289a(phoneNumber, (InterfaceC21233l) objMo31795A, interfaceC4280iM8194e18, z14, body18, c1852hM3073c, z1114, null, c9638t17, c9635s2, true, 0, 0, null, c24206u5AppleTextFieldColors18, c25613qMo31819i, i211111114, i211111115, 3956560);
                        z16 = z1114;
                        c9635s3 = c9635s2;
                        interfaceC4280i4 = interfaceC4280i112;
                        str4 = str112;
                    } else {
                        if (i23 != 0) {
                            interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                        } else {
                            interfaceC4280i3 = interfaceC4280i2;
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
                            c9635s2 = C9635S0.f34882f;
                        } else {
                            c9635s2 = c9635s1;
                        }
                        c25613qMo31819i.mo31810P(1920005575);
                        if (str3 != null) {
                        }
                        c25613qMo31819i.m31917Y(false);
                        InterfaceC4280i interfaceC4280iM8194e19 = C5589f1.m8194e(interfaceC4280i3, 1.0f);
                        i22 = i12;
                        z14 = z12;
                        C9638T0 c9638t18 = new C9638T0(i211111116, 4, i211111116, C13449BR.elapsedTimeFormatted);
                        C24206u5 c24206u5AppleTextFieldColors19 = AppleTextFieldColorsKt.appleTextFieldColors(c25613qMo31819i, 0);
                        C25665X body19 = AMSUIKitTheme.INSTANCE.getTypography(c25613qMo31819i, 6).getBody();
                        c25613qMo31819i.mo31810P(5004770);
                        if ((i22 & 3670016) == 1048576) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        objMo31795A = c25613qMo31819i.mo31795A();
                        if (z15) {
                            objMo31795A = new C3033n1(onValueChange, 6);
                            c25613qMo31819i.mo31830t(objMo31795A);
                        } else {
                            objMo31795A = new C3033n1(onValueChange, 6);
                            c25613qMo31819i.mo31830t(objMo31795A);
                        }
                        c25613qMo31819i.m31917Y(false);
                        InterfaceC4280i interfaceC4280i113 = interfaceC4280i3;
                        int i211111117 = i22 << 3;
                        int i211111118 = (i211111117 & 7168) | (i22 & 14);
                        int i211111119 = ((i22 >> 3) & 7168) | 12779520 | (i211111117 & 3670016);
                        String str113 = str3;
                        boolean z1115 = z13;
                        C23926I5.m30289a(phoneNumber, (InterfaceC21233l) objMo31795A, interfaceC4280iM8194e19, z14, body19, c1852hM3073c, z1115, null, c9638t18, c9635s2, true, 0, 0, null, c24206u5AppleTextFieldColors19, c25613qMo31819i, i211111118, i211111119, 3956560);
                        z16 = z1115;
                        c9635s3 = c9635s2;
                        interfaceC4280i4 = interfaceC4280i113;
                        str4 = str113;
                    }
                    c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                    if (c25550s0M31919a0 != null) {
                        c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.pageview.controls.d
                            @Override // p803oi.InterfaceC21237p
                            public final Object invoke(Object obj, Object obj2) {
                                int iIntValue = ((Integer) obj2).intValue();
                                String str114 = phoneNumber;
                                InterfaceC21233l interfaceC21233l = onValueChange;
                                int i2111111110 = i10;
                                int i2111111111 = i11;
                                return PhoneNumberFieldKt.PhoneNumberField$lambda$4(str114, interfaceC4280i4, z14, str4, z16, c9635s3, interfaceC21233l, i2111111110, i2111111111, (InterfaceC25604n) obj, iIntValue);
                            }
                        };
                    }
                }
                i12 |= 24576;
                z13 = z11;
                i19 = i11 & 32;
                if (i19 != 0) {
                    if ((196608 & i10) == 0) {
                        c9635s1 = c9635s0;
                        if (c25613qMo31819i.mo31809O(c9635s1)) {
                            i20 = 131072;
                        } else {
                            i20 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
                        }
                        i12 |= i20;
                    }
                    if ((i11 & 64) != 0) {
                        i12 |= 1572864;
                    } else if ((i10 & 1572864) == 0) {
                        if (c25613qMo31819i.mo31797C(onValueChange)) {
                            i21 = 1048576;
                        } else {
                            i21 = 524288;
                        }
                        i12 |= i21;
                    }
                    if ((i12 & 599187) == 599186) {
                        if (i23 != 0) {
                            interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                        } else {
                            interfaceC4280i3 = interfaceC4280i2;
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
                            c9635s2 = C9635S0.f34882f;
                        } else {
                            c9635s2 = c9635s1;
                        }
                        c25613qMo31819i.mo31810P(1920005575);
                        if (str3 != null) {
                        }
                        c25613qMo31819i.m31917Y(false);
                        InterfaceC4280i interfaceC4280iM8194e110 = C5589f1.m8194e(interfaceC4280i3, 1.0f);
                        i22 = i12;
                        z14 = z12;
                        C9638T0 c9638t19 = new C9638T0(i2111111110, 4, i2111111110, C13449BR.elapsedTimeFormatted);
                        C24206u5 c24206u5AppleTextFieldColors110 = AppleTextFieldColorsKt.appleTextFieldColors(c25613qMo31819i, 0);
                        C25665X body110 = AMSUIKitTheme.INSTANCE.getTypography(c25613qMo31819i, 6).getBody();
                        c25613qMo31819i.mo31810P(5004770);
                        if ((i22 & 3670016) == 1048576) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        objMo31795A = c25613qMo31819i.mo31795A();
                        if (z15) {
                            objMo31795A = new C3033n1(onValueChange, 6);
                            c25613qMo31819i.mo31830t(objMo31795A);
                        } else {
                            objMo31795A = new C3033n1(onValueChange, 6);
                            c25613qMo31819i.mo31830t(objMo31795A);
                        }
                        c25613qMo31819i.m31917Y(false);
                        InterfaceC4280i interfaceC4280i114 = interfaceC4280i3;
                        int i2111111111 = i22 << 3;
                        int i2111111112 = (i2111111111 & 7168) | (i22 & 14);
                        int i2111111113 = ((i22 >> 3) & 7168) | 12779520 | (i2111111111 & 3670016);
                        String str114 = str3;
                        boolean z1116 = z13;
                        C23926I5.m30289a(phoneNumber, (InterfaceC21233l) objMo31795A, interfaceC4280iM8194e110, z14, body110, c1852hM3073c, z1116, null, c9638t19, c9635s2, true, 0, 0, null, c24206u5AppleTextFieldColors110, c25613qMo31819i, i2111111112, i2111111113, 3956560);
                        z16 = z1116;
                        c9635s3 = c9635s2;
                        interfaceC4280i4 = interfaceC4280i114;
                        str4 = str114;
                    } else {
                        if (i23 != 0) {
                            interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                        } else {
                            interfaceC4280i3 = interfaceC4280i2;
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
                            c9635s2 = C9635S0.f34882f;
                        } else {
                            c9635s2 = c9635s1;
                        }
                        c25613qMo31819i.mo31810P(1920005575);
                        if (str3 != null) {
                        }
                        c25613qMo31819i.m31917Y(false);
                        InterfaceC4280i interfaceC4280iM8194e111 = C5589f1.m8194e(interfaceC4280i3, 1.0f);
                        i22 = i12;
                        z14 = z12;
                        C9638T0 c9638t110 = new C9638T0(i2111111114, 4, i2111111114, C13449BR.elapsedTimeFormatted);
                        C24206u5 c24206u5AppleTextFieldColors111 = AppleTextFieldColorsKt.appleTextFieldColors(c25613qMo31819i, 0);
                        C25665X body111 = AMSUIKitTheme.INSTANCE.getTypography(c25613qMo31819i, 6).getBody();
                        c25613qMo31819i.mo31810P(5004770);
                        if ((i22 & 3670016) == 1048576) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        objMo31795A = c25613qMo31819i.mo31795A();
                        if (z15) {
                            objMo31795A = new C3033n1(onValueChange, 6);
                            c25613qMo31819i.mo31830t(objMo31795A);
                        } else {
                            objMo31795A = new C3033n1(onValueChange, 6);
                            c25613qMo31819i.mo31830t(objMo31795A);
                        }
                        c25613qMo31819i.m31917Y(false);
                        InterfaceC4280i interfaceC4280i115 = interfaceC4280i3;
                        int i2111111115 = i22 << 3;
                        int i2111111116 = (i2111111115 & 7168) | (i22 & 14);
                        int i2111111117 = ((i22 >> 3) & 7168) | 12779520 | (i2111111115 & 3670016);
                        String str115 = str3;
                        boolean z1117 = z13;
                        C23926I5.m30289a(phoneNumber, (InterfaceC21233l) objMo31795A, interfaceC4280iM8194e111, z14, body111, c1852hM3073c, z1117, null, c9638t110, c9635s2, true, 0, 0, null, c24206u5AppleTextFieldColors111, c25613qMo31819i, i2111111116, i2111111117, 3956560);
                        z16 = z1117;
                        c9635s3 = c9635s2;
                        interfaceC4280i4 = interfaceC4280i115;
                        str4 = str115;
                    }
                    c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                    if (c25550s0M31919a0 != null) {
                        c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.pageview.controls.d
                            @Override // p803oi.InterfaceC21237p
                            public final Object invoke(Object obj, Object obj2) {
                                int iIntValue = ((Integer) obj2).intValue();
                                String str116 = phoneNumber;
                                InterfaceC21233l interfaceC21233l = onValueChange;
                                int i2111111118 = i10;
                                int i2111111119 = i11;
                                return PhoneNumberFieldKt.PhoneNumberField$lambda$4(str116, interfaceC4280i4, z14, str4, z16, c9635s3, interfaceC21233l, i2111111118, i2111111119, (InterfaceC25604n) obj, iIntValue);
                            }
                        };
                    }
                }
                i12 |= 196608;
                c9635s1 = c9635s0;
                if ((i11 & 64) != 0) {
                    i12 |= 1572864;
                } else if ((i10 & 1572864) == 0) {
                    if (c25613qMo31819i.mo31797C(onValueChange)) {
                        i21 = 1048576;
                    } else {
                        i21 = 524288;
                    }
                    i12 |= i21;
                }
                if ((i12 & 599187) == 599186) {
                    if (i23 != 0) {
                        interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                    } else {
                        interfaceC4280i3 = interfaceC4280i2;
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
                        c9635s2 = C9635S0.f34882f;
                    } else {
                        c9635s2 = c9635s1;
                    }
                    c25613qMo31819i.mo31810P(1920005575);
                    if (str3 != null) {
                    }
                    c25613qMo31819i.m31917Y(false);
                    InterfaceC4280i interfaceC4280iM8194e112 = C5589f1.m8194e(interfaceC4280i3, 1.0f);
                    i22 = i12;
                    z14 = z12;
                    C9638T0 c9638t111 = new C9638T0(i2111111118, 4, i2111111118, C13449BR.elapsedTimeFormatted);
                    C24206u5 c24206u5AppleTextFieldColors112 = AppleTextFieldColorsKt.appleTextFieldColors(c25613qMo31819i, 0);
                    C25665X body112 = AMSUIKitTheme.INSTANCE.getTypography(c25613qMo31819i, 6).getBody();
                    c25613qMo31819i.mo31810P(5004770);
                    if ((i22 & 3670016) == 1048576) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    objMo31795A = c25613qMo31819i.mo31795A();
                    if (z15) {
                        objMo31795A = new C3033n1(onValueChange, 6);
                        c25613qMo31819i.mo31830t(objMo31795A);
                    } else {
                        objMo31795A = new C3033n1(onValueChange, 6);
                        c25613qMo31819i.mo31830t(objMo31795A);
                    }
                    c25613qMo31819i.m31917Y(false);
                    InterfaceC4280i interfaceC4280i116 = interfaceC4280i3;
                    int i2111111119 = i22 << 3;
                    int i21111111110 = (i2111111119 & 7168) | (i22 & 14);
                    int i21111111111 = ((i22 >> 3) & 7168) | 12779520 | (i2111111119 & 3670016);
                    String str116 = str3;
                    boolean z1118 = z13;
                    C23926I5.m30289a(phoneNumber, (InterfaceC21233l) objMo31795A, interfaceC4280iM8194e112, z14, body112, c1852hM3073c, z1118, null, c9638t111, c9635s2, true, 0, 0, null, c24206u5AppleTextFieldColors112, c25613qMo31819i, i21111111110, i21111111111, 3956560);
                    z16 = z1118;
                    c9635s3 = c9635s2;
                    interfaceC4280i4 = interfaceC4280i116;
                    str4 = str116;
                } else {
                    if (i23 != 0) {
                        interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                    } else {
                        interfaceC4280i3 = interfaceC4280i2;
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
                        c9635s2 = C9635S0.f34882f;
                    } else {
                        c9635s2 = c9635s1;
                    }
                    c25613qMo31819i.mo31810P(1920005575);
                    if (str3 != null) {
                    }
                    c25613qMo31819i.m31917Y(false);
                    InterfaceC4280i interfaceC4280iM8194e113 = C5589f1.m8194e(interfaceC4280i3, 1.0f);
                    i22 = i12;
                    z14 = z12;
                    C9638T0 c9638t112 = new C9638T0(i21111111112, 4, i21111111112, C13449BR.elapsedTimeFormatted);
                    C24206u5 c24206u5AppleTextFieldColors113 = AppleTextFieldColorsKt.appleTextFieldColors(c25613qMo31819i, 0);
                    C25665X body113 = AMSUIKitTheme.INSTANCE.getTypography(c25613qMo31819i, 6).getBody();
                    c25613qMo31819i.mo31810P(5004770);
                    if ((i22 & 3670016) == 1048576) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    objMo31795A = c25613qMo31819i.mo31795A();
                    if (z15) {
                        objMo31795A = new C3033n1(onValueChange, 6);
                        c25613qMo31819i.mo31830t(objMo31795A);
                    } else {
                        objMo31795A = new C3033n1(onValueChange, 6);
                        c25613qMo31819i.mo31830t(objMo31795A);
                    }
                    c25613qMo31819i.m31917Y(false);
                    InterfaceC4280i interfaceC4280i117 = interfaceC4280i3;
                    int i21111111113 = i22 << 3;
                    int i21111111114 = (i21111111113 & 7168) | (i22 & 14);
                    int i21111111115 = ((i22 >> 3) & 7168) | 12779520 | (i21111111113 & 3670016);
                    String str117 = str3;
                    boolean z1119 = z13;
                    C23926I5.m30289a(phoneNumber, (InterfaceC21233l) objMo31795A, interfaceC4280iM8194e113, z14, body113, c1852hM3073c, z1119, null, c9638t112, c9635s2, true, 0, 0, null, c24206u5AppleTextFieldColors113, c25613qMo31819i, i21111111114, i21111111115, 3956560);
                    z16 = z1119;
                    c9635s3 = c9635s2;
                    interfaceC4280i4 = interfaceC4280i117;
                    str4 = str117;
                }
                c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.pageview.controls.d
                        @Override // p803oi.InterfaceC21237p
                        public final Object invoke(Object obj, Object obj2) {
                            int iIntValue = ((Integer) obj2).intValue();
                            String str118 = phoneNumber;
                            InterfaceC21233l interfaceC21233l = onValueChange;
                            int i21111111116 = i10;
                            int i21111111117 = i11;
                            return PhoneNumberFieldKt.PhoneNumberField$lambda$4(str118, interfaceC4280i4, z14, str4, z16, c9635s3, interfaceC21233l, i21111111116, i21111111117, (InterfaceC25604n) obj, iIntValue);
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
                    if (c25613qMo31819i.mo31813c(z13)) {
                        i18 = C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                    } else {
                        i18 = C16311C.ROLE_FLAG_EASY_TO_READ;
                    }
                    i12 |= i18;
                }
                i19 = i11 & 32;
                if (i19 != 0) {
                    if ((196608 & i10) == 0) {
                        c9635s1 = c9635s0;
                        if (c25613qMo31819i.mo31809O(c9635s1)) {
                            i20 = 131072;
                        } else {
                            i20 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
                        }
                        i12 |= i20;
                    }
                    if ((i11 & 64) != 0) {
                        i12 |= 1572864;
                    } else if ((i10 & 1572864) == 0) {
                        if (c25613qMo31819i.mo31797C(onValueChange)) {
                            i21 = 1048576;
                        } else {
                            i21 = 524288;
                        }
                        i12 |= i21;
                    }
                    if ((i12 & 599187) == 599186) {
                        if (i23 != 0) {
                            interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                        } else {
                            interfaceC4280i3 = interfaceC4280i2;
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
                            c9635s2 = C9635S0.f34882f;
                        } else {
                            c9635s2 = c9635s1;
                        }
                        c25613qMo31819i.mo31810P(1920005575);
                        if (str3 != null) {
                        }
                        c25613qMo31819i.m31917Y(false);
                        InterfaceC4280i interfaceC4280iM8194e114 = C5589f1.m8194e(interfaceC4280i3, 1.0f);
                        i22 = i12;
                        z14 = z12;
                        C9638T0 c9638t113 = new C9638T0(i21111111116, 4, i21111111116, C13449BR.elapsedTimeFormatted);
                        C24206u5 c24206u5AppleTextFieldColors114 = AppleTextFieldColorsKt.appleTextFieldColors(c25613qMo31819i, 0);
                        C25665X body114 = AMSUIKitTheme.INSTANCE.getTypography(c25613qMo31819i, 6).getBody();
                        c25613qMo31819i.mo31810P(5004770);
                        if ((i22 & 3670016) == 1048576) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        objMo31795A = c25613qMo31819i.mo31795A();
                        if (z15) {
                            objMo31795A = new C3033n1(onValueChange, 6);
                            c25613qMo31819i.mo31830t(objMo31795A);
                        } else {
                            objMo31795A = new C3033n1(onValueChange, 6);
                            c25613qMo31819i.mo31830t(objMo31795A);
                        }
                        c25613qMo31819i.m31917Y(false);
                        InterfaceC4280i interfaceC4280i118 = interfaceC4280i3;
                        int i21111111117 = i22 << 3;
                        int i21111111118 = (i21111111117 & 7168) | (i22 & 14);
                        int i21111111119 = ((i22 >> 3) & 7168) | 12779520 | (i21111111117 & 3670016);
                        String str118 = str3;
                        boolean z11110 = z13;
                        C23926I5.m30289a(phoneNumber, (InterfaceC21233l) objMo31795A, interfaceC4280iM8194e114, z14, body114, c1852hM3073c, z11110, null, c9638t113, c9635s2, true, 0, 0, null, c24206u5AppleTextFieldColors114, c25613qMo31819i, i21111111118, i21111111119, 3956560);
                        z16 = z11110;
                        c9635s3 = c9635s2;
                        interfaceC4280i4 = interfaceC4280i118;
                        str4 = str118;
                    } else {
                        if (i23 != 0) {
                            interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                        } else {
                            interfaceC4280i3 = interfaceC4280i2;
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
                            c9635s2 = C9635S0.f34882f;
                        } else {
                            c9635s2 = c9635s1;
                        }
                        c25613qMo31819i.mo31810P(1920005575);
                        if (str3 != null) {
                        }
                        c25613qMo31819i.m31917Y(false);
                        InterfaceC4280i interfaceC4280iM8194e115 = C5589f1.m8194e(interfaceC4280i3, 1.0f);
                        i22 = i12;
                        z14 = z12;
                        C9638T0 c9638t114 = new C9638T0(i211111111110, 4, i211111111110, C13449BR.elapsedTimeFormatted);
                        C24206u5 c24206u5AppleTextFieldColors115 = AppleTextFieldColorsKt.appleTextFieldColors(c25613qMo31819i, 0);
                        C25665X body115 = AMSUIKitTheme.INSTANCE.getTypography(c25613qMo31819i, 6).getBody();
                        c25613qMo31819i.mo31810P(5004770);
                        if ((i22 & 3670016) == 1048576) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        objMo31795A = c25613qMo31819i.mo31795A();
                        if (z15) {
                            objMo31795A = new C3033n1(onValueChange, 6);
                            c25613qMo31819i.mo31830t(objMo31795A);
                        } else {
                            objMo31795A = new C3033n1(onValueChange, 6);
                            c25613qMo31819i.mo31830t(objMo31795A);
                        }
                        c25613qMo31819i.m31917Y(false);
                        InterfaceC4280i interfaceC4280i119 = interfaceC4280i3;
                        int i211111111111 = i22 << 3;
                        int i211111111112 = (i211111111111 & 7168) | (i22 & 14);
                        int i211111111113 = ((i22 >> 3) & 7168) | 12779520 | (i211111111111 & 3670016);
                        String str119 = str3;
                        boolean z11111 = z13;
                        C23926I5.m30289a(phoneNumber, (InterfaceC21233l) objMo31795A, interfaceC4280iM8194e115, z14, body115, c1852hM3073c, z11111, null, c9638t114, c9635s2, true, 0, 0, null, c24206u5AppleTextFieldColors115, c25613qMo31819i, i211111111112, i211111111113, 3956560);
                        z16 = z11111;
                        c9635s3 = c9635s2;
                        interfaceC4280i4 = interfaceC4280i119;
                        str4 = str119;
                    }
                    c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                    if (c25550s0M31919a0 != null) {
                        c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.pageview.controls.d
                            @Override // p803oi.InterfaceC21237p
                            public final Object invoke(Object obj, Object obj2) {
                                int iIntValue = ((Integer) obj2).intValue();
                                String str1110 = phoneNumber;
                                InterfaceC21233l interfaceC21233l = onValueChange;
                                int i211111111114 = i10;
                                int i211111111115 = i11;
                                return PhoneNumberFieldKt.PhoneNumberField$lambda$4(str1110, interfaceC4280i4, z14, str4, z16, c9635s3, interfaceC21233l, i211111111114, i211111111115, (InterfaceC25604n) obj, iIntValue);
                            }
                        };
                    }
                }
                i12 |= 196608;
                c9635s1 = c9635s0;
                if ((i11 & 64) != 0) {
                    i12 |= 1572864;
                } else if ((i10 & 1572864) == 0) {
                    if (c25613qMo31819i.mo31797C(onValueChange)) {
                        i21 = 1048576;
                    } else {
                        i21 = 524288;
                    }
                    i12 |= i21;
                }
                if ((i12 & 599187) == 599186) {
                    if (i23 != 0) {
                        interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                    } else {
                        interfaceC4280i3 = interfaceC4280i2;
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
                        c9635s2 = C9635S0.f34882f;
                    } else {
                        c9635s2 = c9635s1;
                    }
                    c25613qMo31819i.mo31810P(1920005575);
                    if (str3 != null) {
                    }
                    c25613qMo31819i.m31917Y(false);
                    InterfaceC4280i interfaceC4280iM8194e116 = C5589f1.m8194e(interfaceC4280i3, 1.0f);
                    i22 = i12;
                    z14 = z12;
                    C9638T0 c9638t115 = new C9638T0(i211111111114, 4, i211111111114, C13449BR.elapsedTimeFormatted);
                    C24206u5 c24206u5AppleTextFieldColors116 = AppleTextFieldColorsKt.appleTextFieldColors(c25613qMo31819i, 0);
                    C25665X body116 = AMSUIKitTheme.INSTANCE.getTypography(c25613qMo31819i, 6).getBody();
                    c25613qMo31819i.mo31810P(5004770);
                    if ((i22 & 3670016) == 1048576) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    objMo31795A = c25613qMo31819i.mo31795A();
                    if (z15) {
                        objMo31795A = new C3033n1(onValueChange, 6);
                        c25613qMo31819i.mo31830t(objMo31795A);
                    } else {
                        objMo31795A = new C3033n1(onValueChange, 6);
                        c25613qMo31819i.mo31830t(objMo31795A);
                    }
                    c25613qMo31819i.m31917Y(false);
                    InterfaceC4280i interfaceC4280i1110 = interfaceC4280i3;
                    int i211111111115 = i22 << 3;
                    int i211111111116 = (i211111111115 & 7168) | (i22 & 14);
                    int i211111111117 = ((i22 >> 3) & 7168) | 12779520 | (i211111111115 & 3670016);
                    String str1110 = str3;
                    boolean z11112 = z13;
                    C23926I5.m30289a(phoneNumber, (InterfaceC21233l) objMo31795A, interfaceC4280iM8194e116, z14, body116, c1852hM3073c, z11112, null, c9638t115, c9635s2, true, 0, 0, null, c24206u5AppleTextFieldColors116, c25613qMo31819i, i211111111116, i211111111117, 3956560);
                    z16 = z11112;
                    c9635s3 = c9635s2;
                    interfaceC4280i4 = interfaceC4280i1110;
                    str4 = str1110;
                } else {
                    if (i23 != 0) {
                        interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                    } else {
                        interfaceC4280i3 = interfaceC4280i2;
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
                        c9635s2 = C9635S0.f34882f;
                    } else {
                        c9635s2 = c9635s1;
                    }
                    c25613qMo31819i.mo31810P(1920005575);
                    if (str3 != null) {
                    }
                    c25613qMo31819i.m31917Y(false);
                    InterfaceC4280i interfaceC4280iM8194e117 = C5589f1.m8194e(interfaceC4280i3, 1.0f);
                    i22 = i12;
                    z14 = z12;
                    C9638T0 c9638t116 = new C9638T0(i211111111118, 4, i211111111118, C13449BR.elapsedTimeFormatted);
                    C24206u5 c24206u5AppleTextFieldColors117 = AppleTextFieldColorsKt.appleTextFieldColors(c25613qMo31819i, 0);
                    C25665X body117 = AMSUIKitTheme.INSTANCE.getTypography(c25613qMo31819i, 6).getBody();
                    c25613qMo31819i.mo31810P(5004770);
                    if ((i22 & 3670016) == 1048576) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    objMo31795A = c25613qMo31819i.mo31795A();
                    if (z15) {
                        objMo31795A = new C3033n1(onValueChange, 6);
                        c25613qMo31819i.mo31830t(objMo31795A);
                    } else {
                        objMo31795A = new C3033n1(onValueChange, 6);
                        c25613qMo31819i.mo31830t(objMo31795A);
                    }
                    c25613qMo31819i.m31917Y(false);
                    InterfaceC4280i interfaceC4280i1111 = interfaceC4280i3;
                    int i211111111119 = i22 << 3;
                    int i2111111111110 = (i211111111119 & 7168) | (i22 & 14);
                    int i2111111111111 = ((i22 >> 3) & 7168) | 12779520 | (i211111111119 & 3670016);
                    String str1111 = str3;
                    boolean z11113 = z13;
                    C23926I5.m30289a(phoneNumber, (InterfaceC21233l) objMo31795A, interfaceC4280iM8194e117, z14, body117, c1852hM3073c, z11113, null, c9638t116, c9635s2, true, 0, 0, null, c24206u5AppleTextFieldColors117, c25613qMo31819i, i2111111111110, i2111111111111, 3956560);
                    z16 = z11113;
                    c9635s3 = c9635s2;
                    interfaceC4280i4 = interfaceC4280i1111;
                    str4 = str1111;
                }
                c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.pageview.controls.d
                        @Override // p803oi.InterfaceC21237p
                        public final Object invoke(Object obj, Object obj2) {
                            int iIntValue = ((Integer) obj2).intValue();
                            String str1112 = phoneNumber;
                            InterfaceC21233l interfaceC21233l = onValueChange;
                            int i2111111111112 = i10;
                            int i2111111111113 = i11;
                            return PhoneNumberFieldKt.PhoneNumberField$lambda$4(str1112, interfaceC4280i4, z14, str4, z16, c9635s3, interfaceC21233l, i2111111111112, i2111111111113, (InterfaceC25604n) obj, iIntValue);
                        }
                    };
                }
            }
            i12 |= 24576;
            z13 = z11;
            i19 = i11 & 32;
            if (i19 != 0) {
                if ((196608 & i10) == 0) {
                    c9635s1 = c9635s0;
                    if (c25613qMo31819i.mo31809O(c9635s1)) {
                        i20 = 131072;
                    } else {
                        i20 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    }
                    i12 |= i20;
                }
                if ((i11 & 64) != 0) {
                    i12 |= 1572864;
                } else if ((i10 & 1572864) == 0) {
                    if (c25613qMo31819i.mo31797C(onValueChange)) {
                        i21 = 1048576;
                    } else {
                        i21 = 524288;
                    }
                    i12 |= i21;
                }
                if ((i12 & 599187) == 599186) {
                    if (i23 != 0) {
                        interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                    } else {
                        interfaceC4280i3 = interfaceC4280i2;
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
                        c9635s2 = C9635S0.f34882f;
                    } else {
                        c9635s2 = c9635s1;
                    }
                    c25613qMo31819i.mo31810P(1920005575);
                    if (str3 != null) {
                    }
                    c25613qMo31819i.m31917Y(false);
                    InterfaceC4280i interfaceC4280iM8194e118 = C5589f1.m8194e(interfaceC4280i3, 1.0f);
                    i22 = i12;
                    z14 = z12;
                    C9638T0 c9638t117 = new C9638T0(i2111111111112, 4, i2111111111112, C13449BR.elapsedTimeFormatted);
                    C24206u5 c24206u5AppleTextFieldColors118 = AppleTextFieldColorsKt.appleTextFieldColors(c25613qMo31819i, 0);
                    C25665X body118 = AMSUIKitTheme.INSTANCE.getTypography(c25613qMo31819i, 6).getBody();
                    c25613qMo31819i.mo31810P(5004770);
                    if ((i22 & 3670016) == 1048576) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    objMo31795A = c25613qMo31819i.mo31795A();
                    if (z15) {
                        objMo31795A = new C3033n1(onValueChange, 6);
                        c25613qMo31819i.mo31830t(objMo31795A);
                    } else {
                        objMo31795A = new C3033n1(onValueChange, 6);
                        c25613qMo31819i.mo31830t(objMo31795A);
                    }
                    c25613qMo31819i.m31917Y(false);
                    InterfaceC4280i interfaceC4280i1112 = interfaceC4280i3;
                    int i2111111111113 = i22 << 3;
                    int i2111111111114 = (i2111111111113 & 7168) | (i22 & 14);
                    int i2111111111115 = ((i22 >> 3) & 7168) | 12779520 | (i2111111111113 & 3670016);
                    String str1112 = str3;
                    boolean z11114 = z13;
                    C23926I5.m30289a(phoneNumber, (InterfaceC21233l) objMo31795A, interfaceC4280iM8194e118, z14, body118, c1852hM3073c, z11114, null, c9638t117, c9635s2, true, 0, 0, null, c24206u5AppleTextFieldColors118, c25613qMo31819i, i2111111111114, i2111111111115, 3956560);
                    z16 = z11114;
                    c9635s3 = c9635s2;
                    interfaceC4280i4 = interfaceC4280i1112;
                    str4 = str1112;
                } else {
                    if (i23 != 0) {
                        interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                    } else {
                        interfaceC4280i3 = interfaceC4280i2;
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
                        c9635s2 = C9635S0.f34882f;
                    } else {
                        c9635s2 = c9635s1;
                    }
                    c25613qMo31819i.mo31810P(1920005575);
                    if (str3 != null) {
                    }
                    c25613qMo31819i.m31917Y(false);
                    InterfaceC4280i interfaceC4280iM8194e119 = C5589f1.m8194e(interfaceC4280i3, 1.0f);
                    i22 = i12;
                    z14 = z12;
                    C9638T0 c9638t118 = new C9638T0(i2111111111116, 4, i2111111111116, C13449BR.elapsedTimeFormatted);
                    C24206u5 c24206u5AppleTextFieldColors119 = AppleTextFieldColorsKt.appleTextFieldColors(c25613qMo31819i, 0);
                    C25665X body119 = AMSUIKitTheme.INSTANCE.getTypography(c25613qMo31819i, 6).getBody();
                    c25613qMo31819i.mo31810P(5004770);
                    if ((i22 & 3670016) == 1048576) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    objMo31795A = c25613qMo31819i.mo31795A();
                    if (z15) {
                        objMo31795A = new C3033n1(onValueChange, 6);
                        c25613qMo31819i.mo31830t(objMo31795A);
                    } else {
                        objMo31795A = new C3033n1(onValueChange, 6);
                        c25613qMo31819i.mo31830t(objMo31795A);
                    }
                    c25613qMo31819i.m31917Y(false);
                    InterfaceC4280i interfaceC4280i1113 = interfaceC4280i3;
                    int i2111111111117 = i22 << 3;
                    int i2111111111118 = (i2111111111117 & 7168) | (i22 & 14);
                    int i2111111111119 = ((i22 >> 3) & 7168) | 12779520 | (i2111111111117 & 3670016);
                    String str1113 = str3;
                    boolean z11115 = z13;
                    C23926I5.m30289a(phoneNumber, (InterfaceC21233l) objMo31795A, interfaceC4280iM8194e119, z14, body119, c1852hM3073c, z11115, null, c9638t118, c9635s2, true, 0, 0, null, c24206u5AppleTextFieldColors119, c25613qMo31819i, i2111111111118, i2111111111119, 3956560);
                    z16 = z11115;
                    c9635s3 = c9635s2;
                    interfaceC4280i4 = interfaceC4280i1113;
                    str4 = str1113;
                }
                c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.pageview.controls.d
                        @Override // p803oi.InterfaceC21237p
                        public final Object invoke(Object obj, Object obj2) {
                            int iIntValue = ((Integer) obj2).intValue();
                            String str1114 = phoneNumber;
                            InterfaceC21233l interfaceC21233l = onValueChange;
                            int i21111111111110 = i10;
                            int i21111111111111 = i11;
                            return PhoneNumberFieldKt.PhoneNumberField$lambda$4(str1114, interfaceC4280i4, z14, str4, z16, c9635s3, interfaceC21233l, i21111111111110, i21111111111111, (InterfaceC25604n) obj, iIntValue);
                        }
                    };
                }
            }
            i12 |= 196608;
            c9635s1 = c9635s0;
            if ((i11 & 64) != 0) {
                i12 |= 1572864;
            } else if ((i10 & 1572864) == 0) {
                if (c25613qMo31819i.mo31797C(onValueChange)) {
                    i21 = 1048576;
                } else {
                    i21 = 524288;
                }
                i12 |= i21;
            }
            if ((i12 & 599187) == 599186) {
                if (i23 != 0) {
                    interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                } else {
                    interfaceC4280i3 = interfaceC4280i2;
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
                    c9635s2 = C9635S0.f34882f;
                } else {
                    c9635s2 = c9635s1;
                }
                c25613qMo31819i.mo31810P(1920005575);
                if (str3 != null) {
                }
                c25613qMo31819i.m31917Y(false);
                InterfaceC4280i interfaceC4280iM8194e1110 = C5589f1.m8194e(interfaceC4280i3, 1.0f);
                i22 = i12;
                z14 = z12;
                C9638T0 c9638t119 = new C9638T0(i21111111111110, 4, i21111111111110, C13449BR.elapsedTimeFormatted);
                C24206u5 c24206u5AppleTextFieldColors1110 = AppleTextFieldColorsKt.appleTextFieldColors(c25613qMo31819i, 0);
                C25665X body1110 = AMSUIKitTheme.INSTANCE.getTypography(c25613qMo31819i, 6).getBody();
                c25613qMo31819i.mo31810P(5004770);
                if ((i22 & 3670016) == 1048576) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                objMo31795A = c25613qMo31819i.mo31795A();
                if (z15) {
                    objMo31795A = new C3033n1(onValueChange, 6);
                    c25613qMo31819i.mo31830t(objMo31795A);
                } else {
                    objMo31795A = new C3033n1(onValueChange, 6);
                    c25613qMo31819i.mo31830t(objMo31795A);
                }
                c25613qMo31819i.m31917Y(false);
                InterfaceC4280i interfaceC4280i1114 = interfaceC4280i3;
                int i21111111111111 = i22 << 3;
                int i21111111111112 = (i21111111111111 & 7168) | (i22 & 14);
                int i21111111111113 = ((i22 >> 3) & 7168) | 12779520 | (i21111111111111 & 3670016);
                String str1114 = str3;
                boolean z11116 = z13;
                C23926I5.m30289a(phoneNumber, (InterfaceC21233l) objMo31795A, interfaceC4280iM8194e1110, z14, body1110, c1852hM3073c, z11116, null, c9638t119, c9635s2, true, 0, 0, null, c24206u5AppleTextFieldColors1110, c25613qMo31819i, i21111111111112, i21111111111113, 3956560);
                z16 = z11116;
                c9635s3 = c9635s2;
                interfaceC4280i4 = interfaceC4280i1114;
                str4 = str1114;
            } else {
                if (i23 != 0) {
                    interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                } else {
                    interfaceC4280i3 = interfaceC4280i2;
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
                    c9635s2 = C9635S0.f34882f;
                } else {
                    c9635s2 = c9635s1;
                }
                c25613qMo31819i.mo31810P(1920005575);
                if (str3 != null) {
                }
                c25613qMo31819i.m31917Y(false);
                InterfaceC4280i interfaceC4280iM8194e1111 = C5589f1.m8194e(interfaceC4280i3, 1.0f);
                i22 = i12;
                z14 = z12;
                C9638T0 c9638t1110 = new C9638T0(i21111111111114, 4, i21111111111114, C13449BR.elapsedTimeFormatted);
                C24206u5 c24206u5AppleTextFieldColors1111 = AppleTextFieldColorsKt.appleTextFieldColors(c25613qMo31819i, 0);
                C25665X body1111 = AMSUIKitTheme.INSTANCE.getTypography(c25613qMo31819i, 6).getBody();
                c25613qMo31819i.mo31810P(5004770);
                if ((i22 & 3670016) == 1048576) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                objMo31795A = c25613qMo31819i.mo31795A();
                if (z15) {
                    objMo31795A = new C3033n1(onValueChange, 6);
                    c25613qMo31819i.mo31830t(objMo31795A);
                } else {
                    objMo31795A = new C3033n1(onValueChange, 6);
                    c25613qMo31819i.mo31830t(objMo31795A);
                }
                c25613qMo31819i.m31917Y(false);
                InterfaceC4280i interfaceC4280i1115 = interfaceC4280i3;
                int i21111111111115 = i22 << 3;
                int i21111111111116 = (i21111111111115 & 7168) | (i22 & 14);
                int i21111111111117 = ((i22 >> 3) & 7168) | 12779520 | (i21111111111115 & 3670016);
                String str1115 = str3;
                boolean z11117 = z13;
                C23926I5.m30289a(phoneNumber, (InterfaceC21233l) objMo31795A, interfaceC4280iM8194e1111, z14, body1111, c1852hM3073c, z11117, null, c9638t1110, c9635s2, true, 0, 0, null, c24206u5AppleTextFieldColors1111, c25613qMo31819i, i21111111111116, i21111111111117, 3956560);
                z16 = z11117;
                c9635s3 = c9635s2;
                interfaceC4280i4 = interfaceC4280i1115;
                str4 = str1115;
            }
            c25550s0M31919a0 = c25613qMo31819i.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.pageview.controls.d
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        int iIntValue = ((Integer) obj2).intValue();
                        String str1116 = phoneNumber;
                        InterfaceC21233l interfaceC21233l = onValueChange;
                        int i21111111111118 = i10;
                        int i21111111111119 = i11;
                        return PhoneNumberFieldKt.PhoneNumberField$lambda$4(str1116, interfaceC4280i4, z14, str4, z16, c9635s3, interfaceC21233l, i21111111111118, i21111111111119, (InterfaceC25604n) obj, iIntValue);
                    }
                };
            }
        }
        i12 |= 48;
        interfaceC4280i2 = interfaceC4280i;
        i13 = i11 & 4;
        if (i13 != 0) {
            if ((i10 & C13449BR.showDescription) == 0) {
                z12 = z10;
                if (c25613qMo31819i.mo31813c(z12)) {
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
                    if (c25613qMo31819i.mo31809O(str2)) {
                        i16 = C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                    } else {
                        i16 = 1024;
                    }
                    i12 |= i16;
                }
                i17 = i11 & 16;
                if (i17 != 0) {
                    if ((i10 & 24576) == 0) {
                        z13 = z11;
                        if (c25613qMo31819i.mo31813c(z13)) {
                            i18 = C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                        } else {
                            i18 = C16311C.ROLE_FLAG_EASY_TO_READ;
                        }
                        i12 |= i18;
                    }
                    i19 = i11 & 32;
                    if (i19 != 0) {
                        if ((196608 & i10) == 0) {
                            c9635s1 = c9635s0;
                            if (c25613qMo31819i.mo31809O(c9635s1)) {
                                i20 = 131072;
                            } else {
                                i20 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
                            }
                            i12 |= i20;
                        }
                        if ((i11 & 64) != 0) {
                            i12 |= 1572864;
                        } else if ((i10 & 1572864) == 0) {
                            if (c25613qMo31819i.mo31797C(onValueChange)) {
                                i21 = 1048576;
                            } else {
                                i21 = 524288;
                            }
                            i12 |= i21;
                        }
                        if ((i12 & 599187) == 599186) {
                            if (i23 != 0) {
                                interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                            } else {
                                interfaceC4280i3 = interfaceC4280i2;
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
                                c9635s2 = C9635S0.f34882f;
                            } else {
                                c9635s2 = c9635s1;
                            }
                            c25613qMo31819i.mo31810P(1920005575);
                            if (str3 != null) {
                            }
                            c25613qMo31819i.m31917Y(false);
                            InterfaceC4280i interfaceC4280iM8194e1112 = C5589f1.m8194e(interfaceC4280i3, 1.0f);
                            i22 = i12;
                            z14 = z12;
                            C9638T0 c9638t1111 = new C9638T0(i21111111111118, 4, i21111111111118, C13449BR.elapsedTimeFormatted);
                            C24206u5 c24206u5AppleTextFieldColors1112 = AppleTextFieldColorsKt.appleTextFieldColors(c25613qMo31819i, 0);
                            C25665X body1112 = AMSUIKitTheme.INSTANCE.getTypography(c25613qMo31819i, 6).getBody();
                            c25613qMo31819i.mo31810P(5004770);
                            if ((i22 & 3670016) == 1048576) {
                                z15 = true;
                            } else {
                                z15 = false;
                            }
                            objMo31795A = c25613qMo31819i.mo31795A();
                            if (z15) {
                                objMo31795A = new C3033n1(onValueChange, 6);
                                c25613qMo31819i.mo31830t(objMo31795A);
                            } else {
                                objMo31795A = new C3033n1(onValueChange, 6);
                                c25613qMo31819i.mo31830t(objMo31795A);
                            }
                            c25613qMo31819i.m31917Y(false);
                            InterfaceC4280i interfaceC4280i1116 = interfaceC4280i3;
                            int i21111111111119 = i22 << 3;
                            int i211111111111110 = (i21111111111119 & 7168) | (i22 & 14);
                            int i211111111111111 = ((i22 >> 3) & 7168) | 12779520 | (i21111111111119 & 3670016);
                            String str1116 = str3;
                            boolean z11118 = z13;
                            C23926I5.m30289a(phoneNumber, (InterfaceC21233l) objMo31795A, interfaceC4280iM8194e1112, z14, body1112, c1852hM3073c, z11118, null, c9638t1111, c9635s2, true, 0, 0, null, c24206u5AppleTextFieldColors1112, c25613qMo31819i, i211111111111110, i211111111111111, 3956560);
                            z16 = z11118;
                            c9635s3 = c9635s2;
                            interfaceC4280i4 = interfaceC4280i1116;
                            str4 = str1116;
                        } else {
                            if (i23 != 0) {
                                interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                            } else {
                                interfaceC4280i3 = interfaceC4280i2;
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
                                c9635s2 = C9635S0.f34882f;
                            } else {
                                c9635s2 = c9635s1;
                            }
                            c25613qMo31819i.mo31810P(1920005575);
                            if (str3 != null) {
                            }
                            c25613qMo31819i.m31917Y(false);
                            InterfaceC4280i interfaceC4280iM8194e1113 = C5589f1.m8194e(interfaceC4280i3, 1.0f);
                            i22 = i12;
                            z14 = z12;
                            C9638T0 c9638t1112 = new C9638T0(i211111111111112, 4, i211111111111112, C13449BR.elapsedTimeFormatted);
                            C24206u5 c24206u5AppleTextFieldColors1113 = AppleTextFieldColorsKt.appleTextFieldColors(c25613qMo31819i, 0);
                            C25665X body1113 = AMSUIKitTheme.INSTANCE.getTypography(c25613qMo31819i, 6).getBody();
                            c25613qMo31819i.mo31810P(5004770);
                            if ((i22 & 3670016) == 1048576) {
                                z15 = true;
                            } else {
                                z15 = false;
                            }
                            objMo31795A = c25613qMo31819i.mo31795A();
                            if (z15) {
                                objMo31795A = new C3033n1(onValueChange, 6);
                                c25613qMo31819i.mo31830t(objMo31795A);
                            } else {
                                objMo31795A = new C3033n1(onValueChange, 6);
                                c25613qMo31819i.mo31830t(objMo31795A);
                            }
                            c25613qMo31819i.m31917Y(false);
                            InterfaceC4280i interfaceC4280i1117 = interfaceC4280i3;
                            int i211111111111113 = i22 << 3;
                            int i211111111111114 = (i211111111111113 & 7168) | (i22 & 14);
                            int i211111111111115 = ((i22 >> 3) & 7168) | 12779520 | (i211111111111113 & 3670016);
                            String str1117 = str3;
                            boolean z11119 = z13;
                            C23926I5.m30289a(phoneNumber, (InterfaceC21233l) objMo31795A, interfaceC4280iM8194e1113, z14, body1113, c1852hM3073c, z11119, null, c9638t1112, c9635s2, true, 0, 0, null, c24206u5AppleTextFieldColors1113, c25613qMo31819i, i211111111111114, i211111111111115, 3956560);
                            z16 = z11119;
                            c9635s3 = c9635s2;
                            interfaceC4280i4 = interfaceC4280i1117;
                            str4 = str1117;
                        }
                        c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                        if (c25550s0M31919a0 != null) {
                            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.pageview.controls.d
                                @Override // p803oi.InterfaceC21237p
                                public final Object invoke(Object obj, Object obj2) {
                                    int iIntValue = ((Integer) obj2).intValue();
                                    String str1118 = phoneNumber;
                                    InterfaceC21233l interfaceC21233l = onValueChange;
                                    int i211111111111116 = i10;
                                    int i211111111111117 = i11;
                                    return PhoneNumberFieldKt.PhoneNumberField$lambda$4(str1118, interfaceC4280i4, z14, str4, z16, c9635s3, interfaceC21233l, i211111111111116, i211111111111117, (InterfaceC25604n) obj, iIntValue);
                                }
                            };
                        }
                    }
                    i12 |= 196608;
                    c9635s1 = c9635s0;
                    if ((i11 & 64) != 0) {
                        i12 |= 1572864;
                    } else if ((i10 & 1572864) == 0) {
                        if (c25613qMo31819i.mo31797C(onValueChange)) {
                            i21 = 1048576;
                        } else {
                            i21 = 524288;
                        }
                        i12 |= i21;
                    }
                    if ((i12 & 599187) == 599186) {
                        if (i23 != 0) {
                            interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                        } else {
                            interfaceC4280i3 = interfaceC4280i2;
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
                            c9635s2 = C9635S0.f34882f;
                        } else {
                            c9635s2 = c9635s1;
                        }
                        c25613qMo31819i.mo31810P(1920005575);
                        if (str3 != null) {
                        }
                        c25613qMo31819i.m31917Y(false);
                        InterfaceC4280i interfaceC4280iM8194e1114 = C5589f1.m8194e(interfaceC4280i3, 1.0f);
                        i22 = i12;
                        z14 = z12;
                        C9638T0 c9638t1113 = new C9638T0(i211111111111116, 4, i211111111111116, C13449BR.elapsedTimeFormatted);
                        C24206u5 c24206u5AppleTextFieldColors1114 = AppleTextFieldColorsKt.appleTextFieldColors(c25613qMo31819i, 0);
                        C25665X body1114 = AMSUIKitTheme.INSTANCE.getTypography(c25613qMo31819i, 6).getBody();
                        c25613qMo31819i.mo31810P(5004770);
                        if ((i22 & 3670016) == 1048576) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        objMo31795A = c25613qMo31819i.mo31795A();
                        if (z15) {
                            objMo31795A = new C3033n1(onValueChange, 6);
                            c25613qMo31819i.mo31830t(objMo31795A);
                        } else {
                            objMo31795A = new C3033n1(onValueChange, 6);
                            c25613qMo31819i.mo31830t(objMo31795A);
                        }
                        c25613qMo31819i.m31917Y(false);
                        InterfaceC4280i interfaceC4280i1118 = interfaceC4280i3;
                        int i211111111111117 = i22 << 3;
                        int i211111111111118 = (i211111111111117 & 7168) | (i22 & 14);
                        int i211111111111119 = ((i22 >> 3) & 7168) | 12779520 | (i211111111111117 & 3670016);
                        String str1118 = str3;
                        boolean z111110 = z13;
                        C23926I5.m30289a(phoneNumber, (InterfaceC21233l) objMo31795A, interfaceC4280iM8194e1114, z14, body1114, c1852hM3073c, z111110, null, c9638t1113, c9635s2, true, 0, 0, null, c24206u5AppleTextFieldColors1114, c25613qMo31819i, i211111111111118, i211111111111119, 3956560);
                        z16 = z111110;
                        c9635s3 = c9635s2;
                        interfaceC4280i4 = interfaceC4280i1118;
                        str4 = str1118;
                    } else {
                        if (i23 != 0) {
                            interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                        } else {
                            interfaceC4280i3 = interfaceC4280i2;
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
                            c9635s2 = C9635S0.f34882f;
                        } else {
                            c9635s2 = c9635s1;
                        }
                        c25613qMo31819i.mo31810P(1920005575);
                        if (str3 != null) {
                        }
                        c25613qMo31819i.m31917Y(false);
                        InterfaceC4280i interfaceC4280iM8194e1115 = C5589f1.m8194e(interfaceC4280i3, 1.0f);
                        i22 = i12;
                        z14 = z12;
                        C9638T0 c9638t1114 = new C9638T0(i2111111111111110, 4, i2111111111111110, C13449BR.elapsedTimeFormatted);
                        C24206u5 c24206u5AppleTextFieldColors1115 = AppleTextFieldColorsKt.appleTextFieldColors(c25613qMo31819i, 0);
                        C25665X body1115 = AMSUIKitTheme.INSTANCE.getTypography(c25613qMo31819i, 6).getBody();
                        c25613qMo31819i.mo31810P(5004770);
                        if ((i22 & 3670016) == 1048576) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        objMo31795A = c25613qMo31819i.mo31795A();
                        if (z15) {
                            objMo31795A = new C3033n1(onValueChange, 6);
                            c25613qMo31819i.mo31830t(objMo31795A);
                        } else {
                            objMo31795A = new C3033n1(onValueChange, 6);
                            c25613qMo31819i.mo31830t(objMo31795A);
                        }
                        c25613qMo31819i.m31917Y(false);
                        InterfaceC4280i interfaceC4280i1119 = interfaceC4280i3;
                        int i2111111111111111 = i22 << 3;
                        int i2111111111111112 = (i2111111111111111 & 7168) | (i22 & 14);
                        int i2111111111111113 = ((i22 >> 3) & 7168) | 12779520 | (i2111111111111111 & 3670016);
                        String str1119 = str3;
                        boolean z111111 = z13;
                        C23926I5.m30289a(phoneNumber, (InterfaceC21233l) objMo31795A, interfaceC4280iM8194e1115, z14, body1115, c1852hM3073c, z111111, null, c9638t1114, c9635s2, true, 0, 0, null, c24206u5AppleTextFieldColors1115, c25613qMo31819i, i2111111111111112, i2111111111111113, 3956560);
                        z16 = z111111;
                        c9635s3 = c9635s2;
                        interfaceC4280i4 = interfaceC4280i1119;
                        str4 = str1119;
                    }
                    c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                    if (c25550s0M31919a0 != null) {
                        c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.pageview.controls.d
                            @Override // p803oi.InterfaceC21237p
                            public final Object invoke(Object obj, Object obj2) {
                                int iIntValue = ((Integer) obj2).intValue();
                                String str11110 = phoneNumber;
                                InterfaceC21233l interfaceC21233l = onValueChange;
                                int i2111111111111114 = i10;
                                int i2111111111111115 = i11;
                                return PhoneNumberFieldKt.PhoneNumberField$lambda$4(str11110, interfaceC4280i4, z14, str4, z16, c9635s3, interfaceC21233l, i2111111111111114, i2111111111111115, (InterfaceC25604n) obj, iIntValue);
                            }
                        };
                    }
                }
                i12 |= 24576;
                z13 = z11;
                i19 = i11 & 32;
                if (i19 != 0) {
                    if ((196608 & i10) == 0) {
                        c9635s1 = c9635s0;
                        if (c25613qMo31819i.mo31809O(c9635s1)) {
                            i20 = 131072;
                        } else {
                            i20 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
                        }
                        i12 |= i20;
                    }
                    if ((i11 & 64) != 0) {
                        i12 |= 1572864;
                    } else if ((i10 & 1572864) == 0) {
                        if (c25613qMo31819i.mo31797C(onValueChange)) {
                            i21 = 1048576;
                        } else {
                            i21 = 524288;
                        }
                        i12 |= i21;
                    }
                    if ((i12 & 599187) == 599186) {
                        if (i23 != 0) {
                            interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                        } else {
                            interfaceC4280i3 = interfaceC4280i2;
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
                            c9635s2 = C9635S0.f34882f;
                        } else {
                            c9635s2 = c9635s1;
                        }
                        c25613qMo31819i.mo31810P(1920005575);
                        if (str3 != null) {
                        }
                        c25613qMo31819i.m31917Y(false);
                        InterfaceC4280i interfaceC4280iM8194e1116 = C5589f1.m8194e(interfaceC4280i3, 1.0f);
                        i22 = i12;
                        z14 = z12;
                        C9638T0 c9638t1115 = new C9638T0(i2111111111111114, 4, i2111111111111114, C13449BR.elapsedTimeFormatted);
                        C24206u5 c24206u5AppleTextFieldColors1116 = AppleTextFieldColorsKt.appleTextFieldColors(c25613qMo31819i, 0);
                        C25665X body1116 = AMSUIKitTheme.INSTANCE.getTypography(c25613qMo31819i, 6).getBody();
                        c25613qMo31819i.mo31810P(5004770);
                        if ((i22 & 3670016) == 1048576) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        objMo31795A = c25613qMo31819i.mo31795A();
                        if (z15) {
                            objMo31795A = new C3033n1(onValueChange, 6);
                            c25613qMo31819i.mo31830t(objMo31795A);
                        } else {
                            objMo31795A = new C3033n1(onValueChange, 6);
                            c25613qMo31819i.mo31830t(objMo31795A);
                        }
                        c25613qMo31819i.m31917Y(false);
                        InterfaceC4280i interfaceC4280i11110 = interfaceC4280i3;
                        int i2111111111111115 = i22 << 3;
                        int i2111111111111116 = (i2111111111111115 & 7168) | (i22 & 14);
                        int i2111111111111117 = ((i22 >> 3) & 7168) | 12779520 | (i2111111111111115 & 3670016);
                        String str11110 = str3;
                        boolean z111112 = z13;
                        C23926I5.m30289a(phoneNumber, (InterfaceC21233l) objMo31795A, interfaceC4280iM8194e1116, z14, body1116, c1852hM3073c, z111112, null, c9638t1115, c9635s2, true, 0, 0, null, c24206u5AppleTextFieldColors1116, c25613qMo31819i, i2111111111111116, i2111111111111117, 3956560);
                        z16 = z111112;
                        c9635s3 = c9635s2;
                        interfaceC4280i4 = interfaceC4280i11110;
                        str4 = str11110;
                    } else {
                        if (i23 != 0) {
                            interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                        } else {
                            interfaceC4280i3 = interfaceC4280i2;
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
                            c9635s2 = C9635S0.f34882f;
                        } else {
                            c9635s2 = c9635s1;
                        }
                        c25613qMo31819i.mo31810P(1920005575);
                        if (str3 != null) {
                        }
                        c25613qMo31819i.m31917Y(false);
                        InterfaceC4280i interfaceC4280iM8194e1117 = C5589f1.m8194e(interfaceC4280i3, 1.0f);
                        i22 = i12;
                        z14 = z12;
                        C9638T0 c9638t1116 = new C9638T0(i2111111111111118, 4, i2111111111111118, C13449BR.elapsedTimeFormatted);
                        C24206u5 c24206u5AppleTextFieldColors1117 = AppleTextFieldColorsKt.appleTextFieldColors(c25613qMo31819i, 0);
                        C25665X body1117 = AMSUIKitTheme.INSTANCE.getTypography(c25613qMo31819i, 6).getBody();
                        c25613qMo31819i.mo31810P(5004770);
                        if ((i22 & 3670016) == 1048576) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        objMo31795A = c25613qMo31819i.mo31795A();
                        if (z15) {
                            objMo31795A = new C3033n1(onValueChange, 6);
                            c25613qMo31819i.mo31830t(objMo31795A);
                        } else {
                            objMo31795A = new C3033n1(onValueChange, 6);
                            c25613qMo31819i.mo31830t(objMo31795A);
                        }
                        c25613qMo31819i.m31917Y(false);
                        InterfaceC4280i interfaceC4280i11111 = interfaceC4280i3;
                        int i2111111111111119 = i22 << 3;
                        int i21111111111111110 = (i2111111111111119 & 7168) | (i22 & 14);
                        int i21111111111111111 = ((i22 >> 3) & 7168) | 12779520 | (i2111111111111119 & 3670016);
                        String str11111 = str3;
                        boolean z111113 = z13;
                        C23926I5.m30289a(phoneNumber, (InterfaceC21233l) objMo31795A, interfaceC4280iM8194e1117, z14, body1117, c1852hM3073c, z111113, null, c9638t1116, c9635s2, true, 0, 0, null, c24206u5AppleTextFieldColors1117, c25613qMo31819i, i21111111111111110, i21111111111111111, 3956560);
                        z16 = z111113;
                        c9635s3 = c9635s2;
                        interfaceC4280i4 = interfaceC4280i11111;
                        str4 = str11111;
                    }
                    c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                    if (c25550s0M31919a0 != null) {
                        c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.pageview.controls.d
                            @Override // p803oi.InterfaceC21237p
                            public final Object invoke(Object obj, Object obj2) {
                                int iIntValue = ((Integer) obj2).intValue();
                                String str11112 = phoneNumber;
                                InterfaceC21233l interfaceC21233l = onValueChange;
                                int i21111111111111112 = i10;
                                int i21111111111111113 = i11;
                                return PhoneNumberFieldKt.PhoneNumberField$lambda$4(str11112, interfaceC4280i4, z14, str4, z16, c9635s3, interfaceC21233l, i21111111111111112, i21111111111111113, (InterfaceC25604n) obj, iIntValue);
                            }
                        };
                    }
                }
                i12 |= 196608;
                c9635s1 = c9635s0;
                if ((i11 & 64) != 0) {
                    i12 |= 1572864;
                } else if ((i10 & 1572864) == 0) {
                    if (c25613qMo31819i.mo31797C(onValueChange)) {
                        i21 = 1048576;
                    } else {
                        i21 = 524288;
                    }
                    i12 |= i21;
                }
                if ((i12 & 599187) == 599186) {
                    if (i23 != 0) {
                        interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                    } else {
                        interfaceC4280i3 = interfaceC4280i2;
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
                        c9635s2 = C9635S0.f34882f;
                    } else {
                        c9635s2 = c9635s1;
                    }
                    c25613qMo31819i.mo31810P(1920005575);
                    if (str3 != null) {
                    }
                    c25613qMo31819i.m31917Y(false);
                    InterfaceC4280i interfaceC4280iM8194e1118 = C5589f1.m8194e(interfaceC4280i3, 1.0f);
                    i22 = i12;
                    z14 = z12;
                    C9638T0 c9638t1117 = new C9638T0(i21111111111111112, 4, i21111111111111112, C13449BR.elapsedTimeFormatted);
                    C24206u5 c24206u5AppleTextFieldColors1118 = AppleTextFieldColorsKt.appleTextFieldColors(c25613qMo31819i, 0);
                    C25665X body1118 = AMSUIKitTheme.INSTANCE.getTypography(c25613qMo31819i, 6).getBody();
                    c25613qMo31819i.mo31810P(5004770);
                    if ((i22 & 3670016) == 1048576) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    objMo31795A = c25613qMo31819i.mo31795A();
                    if (z15) {
                        objMo31795A = new C3033n1(onValueChange, 6);
                        c25613qMo31819i.mo31830t(objMo31795A);
                    } else {
                        objMo31795A = new C3033n1(onValueChange, 6);
                        c25613qMo31819i.mo31830t(objMo31795A);
                    }
                    c25613qMo31819i.m31917Y(false);
                    InterfaceC4280i interfaceC4280i11112 = interfaceC4280i3;
                    int i21111111111111113 = i22 << 3;
                    int i21111111111111114 = (i21111111111111113 & 7168) | (i22 & 14);
                    int i21111111111111115 = ((i22 >> 3) & 7168) | 12779520 | (i21111111111111113 & 3670016);
                    String str11112 = str3;
                    boolean z111114 = z13;
                    C23926I5.m30289a(phoneNumber, (InterfaceC21233l) objMo31795A, interfaceC4280iM8194e1118, z14, body1118, c1852hM3073c, z111114, null, c9638t1117, c9635s2, true, 0, 0, null, c24206u5AppleTextFieldColors1118, c25613qMo31819i, i21111111111111114, i21111111111111115, 3956560);
                    z16 = z111114;
                    c9635s3 = c9635s2;
                    interfaceC4280i4 = interfaceC4280i11112;
                    str4 = str11112;
                } else {
                    if (i23 != 0) {
                        interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                    } else {
                        interfaceC4280i3 = interfaceC4280i2;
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
                        c9635s2 = C9635S0.f34882f;
                    } else {
                        c9635s2 = c9635s1;
                    }
                    c25613qMo31819i.mo31810P(1920005575);
                    if (str3 != null) {
                    }
                    c25613qMo31819i.m31917Y(false);
                    InterfaceC4280i interfaceC4280iM8194e1119 = C5589f1.m8194e(interfaceC4280i3, 1.0f);
                    i22 = i12;
                    z14 = z12;
                    C9638T0 c9638t1118 = new C9638T0(i21111111111111116, 4, i21111111111111116, C13449BR.elapsedTimeFormatted);
                    C24206u5 c24206u5AppleTextFieldColors1119 = AppleTextFieldColorsKt.appleTextFieldColors(c25613qMo31819i, 0);
                    C25665X body1119 = AMSUIKitTheme.INSTANCE.getTypography(c25613qMo31819i, 6).getBody();
                    c25613qMo31819i.mo31810P(5004770);
                    if ((i22 & 3670016) == 1048576) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    objMo31795A = c25613qMo31819i.mo31795A();
                    if (z15) {
                        objMo31795A = new C3033n1(onValueChange, 6);
                        c25613qMo31819i.mo31830t(objMo31795A);
                    } else {
                        objMo31795A = new C3033n1(onValueChange, 6);
                        c25613qMo31819i.mo31830t(objMo31795A);
                    }
                    c25613qMo31819i.m31917Y(false);
                    InterfaceC4280i interfaceC4280i11113 = interfaceC4280i3;
                    int i21111111111111117 = i22 << 3;
                    int i21111111111111118 = (i21111111111111117 & 7168) | (i22 & 14);
                    int i21111111111111119 = ((i22 >> 3) & 7168) | 12779520 | (i21111111111111117 & 3670016);
                    String str11113 = str3;
                    boolean z111115 = z13;
                    C23926I5.m30289a(phoneNumber, (InterfaceC21233l) objMo31795A, interfaceC4280iM8194e1119, z14, body1119, c1852hM3073c, z111115, null, c9638t1118, c9635s2, true, 0, 0, null, c24206u5AppleTextFieldColors1119, c25613qMo31819i, i21111111111111118, i21111111111111119, 3956560);
                    z16 = z111115;
                    c9635s3 = c9635s2;
                    interfaceC4280i4 = interfaceC4280i11113;
                    str4 = str11113;
                }
                c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.pageview.controls.d
                        @Override // p803oi.InterfaceC21237p
                        public final Object invoke(Object obj, Object obj2) {
                            int iIntValue = ((Integer) obj2).intValue();
                            String str11114 = phoneNumber;
                            InterfaceC21233l interfaceC21233l = onValueChange;
                            int i211111111111111110 = i10;
                            int i211111111111111111 = i11;
                            return PhoneNumberFieldKt.PhoneNumberField$lambda$4(str11114, interfaceC4280i4, z14, str4, z16, c9635s3, interfaceC21233l, i211111111111111110, i211111111111111111, (InterfaceC25604n) obj, iIntValue);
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
                    if (c25613qMo31819i.mo31813c(z13)) {
                        i18 = C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                    } else {
                        i18 = C16311C.ROLE_FLAG_EASY_TO_READ;
                    }
                    i12 |= i18;
                }
                i19 = i11 & 32;
                if (i19 != 0) {
                    if ((196608 & i10) == 0) {
                        c9635s1 = c9635s0;
                        if (c25613qMo31819i.mo31809O(c9635s1)) {
                            i20 = 131072;
                        } else {
                            i20 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
                        }
                        i12 |= i20;
                    }
                    if ((i11 & 64) != 0) {
                        i12 |= 1572864;
                    } else if ((i10 & 1572864) == 0) {
                        if (c25613qMo31819i.mo31797C(onValueChange)) {
                            i21 = 1048576;
                        } else {
                            i21 = 524288;
                        }
                        i12 |= i21;
                    }
                    if ((i12 & 599187) == 599186) {
                        if (i23 != 0) {
                            interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                        } else {
                            interfaceC4280i3 = interfaceC4280i2;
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
                            c9635s2 = C9635S0.f34882f;
                        } else {
                            c9635s2 = c9635s1;
                        }
                        c25613qMo31819i.mo31810P(1920005575);
                        if (str3 != null) {
                        }
                        c25613qMo31819i.m31917Y(false);
                        InterfaceC4280i interfaceC4280iM8194e11110 = C5589f1.m8194e(interfaceC4280i3, 1.0f);
                        i22 = i12;
                        z14 = z12;
                        C9638T0 c9638t1119 = new C9638T0(i211111111111111110, 4, i211111111111111110, C13449BR.elapsedTimeFormatted);
                        C24206u5 c24206u5AppleTextFieldColors11110 = AppleTextFieldColorsKt.appleTextFieldColors(c25613qMo31819i, 0);
                        C25665X body11110 = AMSUIKitTheme.INSTANCE.getTypography(c25613qMo31819i, 6).getBody();
                        c25613qMo31819i.mo31810P(5004770);
                        if ((i22 & 3670016) == 1048576) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        objMo31795A = c25613qMo31819i.mo31795A();
                        if (z15) {
                            objMo31795A = new C3033n1(onValueChange, 6);
                            c25613qMo31819i.mo31830t(objMo31795A);
                        } else {
                            objMo31795A = new C3033n1(onValueChange, 6);
                            c25613qMo31819i.mo31830t(objMo31795A);
                        }
                        c25613qMo31819i.m31917Y(false);
                        InterfaceC4280i interfaceC4280i11114 = interfaceC4280i3;
                        int i211111111111111111 = i22 << 3;
                        int i211111111111111112 = (i211111111111111111 & 7168) | (i22 & 14);
                        int i211111111111111113 = ((i22 >> 3) & 7168) | 12779520 | (i211111111111111111 & 3670016);
                        String str11114 = str3;
                        boolean z111116 = z13;
                        C23926I5.m30289a(phoneNumber, (InterfaceC21233l) objMo31795A, interfaceC4280iM8194e11110, z14, body11110, c1852hM3073c, z111116, null, c9638t1119, c9635s2, true, 0, 0, null, c24206u5AppleTextFieldColors11110, c25613qMo31819i, i211111111111111112, i211111111111111113, 3956560);
                        z16 = z111116;
                        c9635s3 = c9635s2;
                        interfaceC4280i4 = interfaceC4280i11114;
                        str4 = str11114;
                    } else {
                        if (i23 != 0) {
                            interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                        } else {
                            interfaceC4280i3 = interfaceC4280i2;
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
                            c9635s2 = C9635S0.f34882f;
                        } else {
                            c9635s2 = c9635s1;
                        }
                        c25613qMo31819i.mo31810P(1920005575);
                        if (str3 != null) {
                        }
                        c25613qMo31819i.m31917Y(false);
                        InterfaceC4280i interfaceC4280iM8194e11111 = C5589f1.m8194e(interfaceC4280i3, 1.0f);
                        i22 = i12;
                        z14 = z12;
                        C9638T0 c9638t11110 = new C9638T0(i211111111111111114, 4, i211111111111111114, C13449BR.elapsedTimeFormatted);
                        C24206u5 c24206u5AppleTextFieldColors11111 = AppleTextFieldColorsKt.appleTextFieldColors(c25613qMo31819i, 0);
                        C25665X body11111 = AMSUIKitTheme.INSTANCE.getTypography(c25613qMo31819i, 6).getBody();
                        c25613qMo31819i.mo31810P(5004770);
                        if ((i22 & 3670016) == 1048576) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        objMo31795A = c25613qMo31819i.mo31795A();
                        if (z15) {
                            objMo31795A = new C3033n1(onValueChange, 6);
                            c25613qMo31819i.mo31830t(objMo31795A);
                        } else {
                            objMo31795A = new C3033n1(onValueChange, 6);
                            c25613qMo31819i.mo31830t(objMo31795A);
                        }
                        c25613qMo31819i.m31917Y(false);
                        InterfaceC4280i interfaceC4280i11115 = interfaceC4280i3;
                        int i211111111111111115 = i22 << 3;
                        int i211111111111111116 = (i211111111111111115 & 7168) | (i22 & 14);
                        int i211111111111111117 = ((i22 >> 3) & 7168) | 12779520 | (i211111111111111115 & 3670016);
                        String str11115 = str3;
                        boolean z111117 = z13;
                        C23926I5.m30289a(phoneNumber, (InterfaceC21233l) objMo31795A, interfaceC4280iM8194e11111, z14, body11111, c1852hM3073c, z111117, null, c9638t11110, c9635s2, true, 0, 0, null, c24206u5AppleTextFieldColors11111, c25613qMo31819i, i211111111111111116, i211111111111111117, 3956560);
                        z16 = z111117;
                        c9635s3 = c9635s2;
                        interfaceC4280i4 = interfaceC4280i11115;
                        str4 = str11115;
                    }
                    c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                    if (c25550s0M31919a0 != null) {
                        c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.pageview.controls.d
                            @Override // p803oi.InterfaceC21237p
                            public final Object invoke(Object obj, Object obj2) {
                                int iIntValue = ((Integer) obj2).intValue();
                                String str11116 = phoneNumber;
                                InterfaceC21233l interfaceC21233l = onValueChange;
                                int i211111111111111118 = i10;
                                int i211111111111111119 = i11;
                                return PhoneNumberFieldKt.PhoneNumberField$lambda$4(str11116, interfaceC4280i4, z14, str4, z16, c9635s3, interfaceC21233l, i211111111111111118, i211111111111111119, (InterfaceC25604n) obj, iIntValue);
                            }
                        };
                    }
                }
                i12 |= 196608;
                c9635s1 = c9635s0;
                if ((i11 & 64) != 0) {
                    i12 |= 1572864;
                } else if ((i10 & 1572864) == 0) {
                    if (c25613qMo31819i.mo31797C(onValueChange)) {
                        i21 = 1048576;
                    } else {
                        i21 = 524288;
                    }
                    i12 |= i21;
                }
                if ((i12 & 599187) == 599186) {
                    if (i23 != 0) {
                        interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                    } else {
                        interfaceC4280i3 = interfaceC4280i2;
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
                        c9635s2 = C9635S0.f34882f;
                    } else {
                        c9635s2 = c9635s1;
                    }
                    c25613qMo31819i.mo31810P(1920005575);
                    if (str3 != null) {
                    }
                    c25613qMo31819i.m31917Y(false);
                    InterfaceC4280i interfaceC4280iM8194e11112 = C5589f1.m8194e(interfaceC4280i3, 1.0f);
                    i22 = i12;
                    z14 = z12;
                    C9638T0 c9638t11111 = new C9638T0(i211111111111111118, 4, i211111111111111118, C13449BR.elapsedTimeFormatted);
                    C24206u5 c24206u5AppleTextFieldColors11112 = AppleTextFieldColorsKt.appleTextFieldColors(c25613qMo31819i, 0);
                    C25665X body11112 = AMSUIKitTheme.INSTANCE.getTypography(c25613qMo31819i, 6).getBody();
                    c25613qMo31819i.mo31810P(5004770);
                    if ((i22 & 3670016) == 1048576) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    objMo31795A = c25613qMo31819i.mo31795A();
                    if (z15) {
                        objMo31795A = new C3033n1(onValueChange, 6);
                        c25613qMo31819i.mo31830t(objMo31795A);
                    } else {
                        objMo31795A = new C3033n1(onValueChange, 6);
                        c25613qMo31819i.mo31830t(objMo31795A);
                    }
                    c25613qMo31819i.m31917Y(false);
                    InterfaceC4280i interfaceC4280i11116 = interfaceC4280i3;
                    int i211111111111111119 = i22 << 3;
                    int i2111111111111111110 = (i211111111111111119 & 7168) | (i22 & 14);
                    int i2111111111111111111 = ((i22 >> 3) & 7168) | 12779520 | (i211111111111111119 & 3670016);
                    String str11116 = str3;
                    boolean z111118 = z13;
                    C23926I5.m30289a(phoneNumber, (InterfaceC21233l) objMo31795A, interfaceC4280iM8194e11112, z14, body11112, c1852hM3073c, z111118, null, c9638t11111, c9635s2, true, 0, 0, null, c24206u5AppleTextFieldColors11112, c25613qMo31819i, i2111111111111111110, i2111111111111111111, 3956560);
                    z16 = z111118;
                    c9635s3 = c9635s2;
                    interfaceC4280i4 = interfaceC4280i11116;
                    str4 = str11116;
                } else {
                    if (i23 != 0) {
                        interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                    } else {
                        interfaceC4280i3 = interfaceC4280i2;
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
                        c9635s2 = C9635S0.f34882f;
                    } else {
                        c9635s2 = c9635s1;
                    }
                    c25613qMo31819i.mo31810P(1920005575);
                    if (str3 != null) {
                    }
                    c25613qMo31819i.m31917Y(false);
                    InterfaceC4280i interfaceC4280iM8194e11113 = C5589f1.m8194e(interfaceC4280i3, 1.0f);
                    i22 = i12;
                    z14 = z12;
                    C9638T0 c9638t11112 = new C9638T0(i2111111111111111112, 4, i2111111111111111112, C13449BR.elapsedTimeFormatted);
                    C24206u5 c24206u5AppleTextFieldColors11113 = AppleTextFieldColorsKt.appleTextFieldColors(c25613qMo31819i, 0);
                    C25665X body11113 = AMSUIKitTheme.INSTANCE.getTypography(c25613qMo31819i, 6).getBody();
                    c25613qMo31819i.mo31810P(5004770);
                    if ((i22 & 3670016) == 1048576) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    objMo31795A = c25613qMo31819i.mo31795A();
                    if (z15) {
                        objMo31795A = new C3033n1(onValueChange, 6);
                        c25613qMo31819i.mo31830t(objMo31795A);
                    } else {
                        objMo31795A = new C3033n1(onValueChange, 6);
                        c25613qMo31819i.mo31830t(objMo31795A);
                    }
                    c25613qMo31819i.m31917Y(false);
                    InterfaceC4280i interfaceC4280i11117 = interfaceC4280i3;
                    int i2111111111111111113 = i22 << 3;
                    int i2111111111111111114 = (i2111111111111111113 & 7168) | (i22 & 14);
                    int i2111111111111111115 = ((i22 >> 3) & 7168) | 12779520 | (i2111111111111111113 & 3670016);
                    String str11117 = str3;
                    boolean z111119 = z13;
                    C23926I5.m30289a(phoneNumber, (InterfaceC21233l) objMo31795A, interfaceC4280iM8194e11113, z14, body11113, c1852hM3073c, z111119, null, c9638t11112, c9635s2, true, 0, 0, null, c24206u5AppleTextFieldColors11113, c25613qMo31819i, i2111111111111111114, i2111111111111111115, 3956560);
                    z16 = z111119;
                    c9635s3 = c9635s2;
                    interfaceC4280i4 = interfaceC4280i11117;
                    str4 = str11117;
                }
                c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.pageview.controls.d
                        @Override // p803oi.InterfaceC21237p
                        public final Object invoke(Object obj, Object obj2) {
                            int iIntValue = ((Integer) obj2).intValue();
                            String str11118 = phoneNumber;
                            InterfaceC21233l interfaceC21233l = onValueChange;
                            int i2111111111111111116 = i10;
                            int i2111111111111111117 = i11;
                            return PhoneNumberFieldKt.PhoneNumberField$lambda$4(str11118, interfaceC4280i4, z14, str4, z16, c9635s3, interfaceC21233l, i2111111111111111116, i2111111111111111117, (InterfaceC25604n) obj, iIntValue);
                        }
                    };
                }
            }
            i12 |= 24576;
            z13 = z11;
            i19 = i11 & 32;
            if (i19 != 0) {
                if ((196608 & i10) == 0) {
                    c9635s1 = c9635s0;
                    if (c25613qMo31819i.mo31809O(c9635s1)) {
                        i20 = 131072;
                    } else {
                        i20 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    }
                    i12 |= i20;
                }
                if ((i11 & 64) != 0) {
                    i12 |= 1572864;
                } else if ((i10 & 1572864) == 0) {
                    if (c25613qMo31819i.mo31797C(onValueChange)) {
                        i21 = 1048576;
                    } else {
                        i21 = 524288;
                    }
                    i12 |= i21;
                }
                if ((i12 & 599187) == 599186) {
                    if (i23 != 0) {
                        interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                    } else {
                        interfaceC4280i3 = interfaceC4280i2;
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
                        c9635s2 = C9635S0.f34882f;
                    } else {
                        c9635s2 = c9635s1;
                    }
                    c25613qMo31819i.mo31810P(1920005575);
                    if (str3 != null) {
                    }
                    c25613qMo31819i.m31917Y(false);
                    InterfaceC4280i interfaceC4280iM8194e11114 = C5589f1.m8194e(interfaceC4280i3, 1.0f);
                    i22 = i12;
                    z14 = z12;
                    C9638T0 c9638t11113 = new C9638T0(i2111111111111111116, 4, i2111111111111111116, C13449BR.elapsedTimeFormatted);
                    C24206u5 c24206u5AppleTextFieldColors11114 = AppleTextFieldColorsKt.appleTextFieldColors(c25613qMo31819i, 0);
                    C25665X body11114 = AMSUIKitTheme.INSTANCE.getTypography(c25613qMo31819i, 6).getBody();
                    c25613qMo31819i.mo31810P(5004770);
                    if ((i22 & 3670016) == 1048576) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    objMo31795A = c25613qMo31819i.mo31795A();
                    if (z15) {
                        objMo31795A = new C3033n1(onValueChange, 6);
                        c25613qMo31819i.mo31830t(objMo31795A);
                    } else {
                        objMo31795A = new C3033n1(onValueChange, 6);
                        c25613qMo31819i.mo31830t(objMo31795A);
                    }
                    c25613qMo31819i.m31917Y(false);
                    InterfaceC4280i interfaceC4280i11118 = interfaceC4280i3;
                    int i2111111111111111117 = i22 << 3;
                    int i2111111111111111118 = (i2111111111111111117 & 7168) | (i22 & 14);
                    int i2111111111111111119 = ((i22 >> 3) & 7168) | 12779520 | (i2111111111111111117 & 3670016);
                    String str11118 = str3;
                    boolean z1111110 = z13;
                    C23926I5.m30289a(phoneNumber, (InterfaceC21233l) objMo31795A, interfaceC4280iM8194e11114, z14, body11114, c1852hM3073c, z1111110, null, c9638t11113, c9635s2, true, 0, 0, null, c24206u5AppleTextFieldColors11114, c25613qMo31819i, i2111111111111111118, i2111111111111111119, 3956560);
                    z16 = z1111110;
                    c9635s3 = c9635s2;
                    interfaceC4280i4 = interfaceC4280i11118;
                    str4 = str11118;
                } else {
                    if (i23 != 0) {
                        interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                    } else {
                        interfaceC4280i3 = interfaceC4280i2;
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
                        c9635s2 = C9635S0.f34882f;
                    } else {
                        c9635s2 = c9635s1;
                    }
                    c25613qMo31819i.mo31810P(1920005575);
                    if (str3 != null) {
                    }
                    c25613qMo31819i.m31917Y(false);
                    InterfaceC4280i interfaceC4280iM8194e11115 = C5589f1.m8194e(interfaceC4280i3, 1.0f);
                    i22 = i12;
                    z14 = z12;
                    C9638T0 c9638t11114 = new C9638T0(i21111111111111111110, 4, i21111111111111111110, C13449BR.elapsedTimeFormatted);
                    C24206u5 c24206u5AppleTextFieldColors11115 = AppleTextFieldColorsKt.appleTextFieldColors(c25613qMo31819i, 0);
                    C25665X body11115 = AMSUIKitTheme.INSTANCE.getTypography(c25613qMo31819i, 6).getBody();
                    c25613qMo31819i.mo31810P(5004770);
                    if ((i22 & 3670016) == 1048576) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    objMo31795A = c25613qMo31819i.mo31795A();
                    if (z15) {
                        objMo31795A = new C3033n1(onValueChange, 6);
                        c25613qMo31819i.mo31830t(objMo31795A);
                    } else {
                        objMo31795A = new C3033n1(onValueChange, 6);
                        c25613qMo31819i.mo31830t(objMo31795A);
                    }
                    c25613qMo31819i.m31917Y(false);
                    InterfaceC4280i interfaceC4280i11119 = interfaceC4280i3;
                    int i21111111111111111111 = i22 << 3;
                    int i21111111111111111112 = (i21111111111111111111 & 7168) | (i22 & 14);
                    int i21111111111111111113 = ((i22 >> 3) & 7168) | 12779520 | (i21111111111111111111 & 3670016);
                    String str11119 = str3;
                    boolean z1111111 = z13;
                    C23926I5.m30289a(phoneNumber, (InterfaceC21233l) objMo31795A, interfaceC4280iM8194e11115, z14, body11115, c1852hM3073c, z1111111, null, c9638t11114, c9635s2, true, 0, 0, null, c24206u5AppleTextFieldColors11115, c25613qMo31819i, i21111111111111111112, i21111111111111111113, 3956560);
                    z16 = z1111111;
                    c9635s3 = c9635s2;
                    interfaceC4280i4 = interfaceC4280i11119;
                    str4 = str11119;
                }
                c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.pageview.controls.d
                        @Override // p803oi.InterfaceC21237p
                        public final Object invoke(Object obj, Object obj2) {
                            int iIntValue = ((Integer) obj2).intValue();
                            String str111110 = phoneNumber;
                            InterfaceC21233l interfaceC21233l = onValueChange;
                            int i21111111111111111114 = i10;
                            int i21111111111111111115 = i11;
                            return PhoneNumberFieldKt.PhoneNumberField$lambda$4(str111110, interfaceC4280i4, z14, str4, z16, c9635s3, interfaceC21233l, i21111111111111111114, i21111111111111111115, (InterfaceC25604n) obj, iIntValue);
                        }
                    };
                }
            }
            i12 |= 196608;
            c9635s1 = c9635s0;
            if ((i11 & 64) != 0) {
                i12 |= 1572864;
            } else if ((i10 & 1572864) == 0) {
                if (c25613qMo31819i.mo31797C(onValueChange)) {
                    i21 = 1048576;
                } else {
                    i21 = 524288;
                }
                i12 |= i21;
            }
            if ((i12 & 599187) == 599186) {
                if (i23 != 0) {
                    interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                } else {
                    interfaceC4280i3 = interfaceC4280i2;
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
                    c9635s2 = C9635S0.f34882f;
                } else {
                    c9635s2 = c9635s1;
                }
                c25613qMo31819i.mo31810P(1920005575);
                if (str3 != null) {
                }
                c25613qMo31819i.m31917Y(false);
                InterfaceC4280i interfaceC4280iM8194e11116 = C5589f1.m8194e(interfaceC4280i3, 1.0f);
                i22 = i12;
                z14 = z12;
                C9638T0 c9638t11115 = new C9638T0(i21111111111111111114, 4, i21111111111111111114, C13449BR.elapsedTimeFormatted);
                C24206u5 c24206u5AppleTextFieldColors11116 = AppleTextFieldColorsKt.appleTextFieldColors(c25613qMo31819i, 0);
                C25665X body11116 = AMSUIKitTheme.INSTANCE.getTypography(c25613qMo31819i, 6).getBody();
                c25613qMo31819i.mo31810P(5004770);
                if ((i22 & 3670016) == 1048576) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                objMo31795A = c25613qMo31819i.mo31795A();
                if (z15) {
                    objMo31795A = new C3033n1(onValueChange, 6);
                    c25613qMo31819i.mo31830t(objMo31795A);
                } else {
                    objMo31795A = new C3033n1(onValueChange, 6);
                    c25613qMo31819i.mo31830t(objMo31795A);
                }
                c25613qMo31819i.m31917Y(false);
                InterfaceC4280i interfaceC4280i111110 = interfaceC4280i3;
                int i21111111111111111115 = i22 << 3;
                int i21111111111111111116 = (i21111111111111111115 & 7168) | (i22 & 14);
                int i21111111111111111117 = ((i22 >> 3) & 7168) | 12779520 | (i21111111111111111115 & 3670016);
                String str111110 = str3;
                boolean z1111112 = z13;
                C23926I5.m30289a(phoneNumber, (InterfaceC21233l) objMo31795A, interfaceC4280iM8194e11116, z14, body11116, c1852hM3073c, z1111112, null, c9638t11115, c9635s2, true, 0, 0, null, c24206u5AppleTextFieldColors11116, c25613qMo31819i, i21111111111111111116, i21111111111111111117, 3956560);
                z16 = z1111112;
                c9635s3 = c9635s2;
                interfaceC4280i4 = interfaceC4280i111110;
                str4 = str111110;
            } else {
                if (i23 != 0) {
                    interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                } else {
                    interfaceC4280i3 = interfaceC4280i2;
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
                    c9635s2 = C9635S0.f34882f;
                } else {
                    c9635s2 = c9635s1;
                }
                c25613qMo31819i.mo31810P(1920005575);
                if (str3 != null) {
                }
                c25613qMo31819i.m31917Y(false);
                InterfaceC4280i interfaceC4280iM8194e11117 = C5589f1.m8194e(interfaceC4280i3, 1.0f);
                i22 = i12;
                z14 = z12;
                C9638T0 c9638t11116 = new C9638T0(i21111111111111111118, 4, i21111111111111111118, C13449BR.elapsedTimeFormatted);
                C24206u5 c24206u5AppleTextFieldColors11117 = AppleTextFieldColorsKt.appleTextFieldColors(c25613qMo31819i, 0);
                C25665X body11117 = AMSUIKitTheme.INSTANCE.getTypography(c25613qMo31819i, 6).getBody();
                c25613qMo31819i.mo31810P(5004770);
                if ((i22 & 3670016) == 1048576) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                objMo31795A = c25613qMo31819i.mo31795A();
                if (z15) {
                    objMo31795A = new C3033n1(onValueChange, 6);
                    c25613qMo31819i.mo31830t(objMo31795A);
                } else {
                    objMo31795A = new C3033n1(onValueChange, 6);
                    c25613qMo31819i.mo31830t(objMo31795A);
                }
                c25613qMo31819i.m31917Y(false);
                InterfaceC4280i interfaceC4280i111111 = interfaceC4280i3;
                int i21111111111111111119 = i22 << 3;
                int i211111111111111111110 = (i21111111111111111119 & 7168) | (i22 & 14);
                int i211111111111111111111 = ((i22 >> 3) & 7168) | 12779520 | (i21111111111111111119 & 3670016);
                String str111111 = str3;
                boolean z1111113 = z13;
                C23926I5.m30289a(phoneNumber, (InterfaceC21233l) objMo31795A, interfaceC4280iM8194e11117, z14, body11117, c1852hM3073c, z1111113, null, c9638t11116, c9635s2, true, 0, 0, null, c24206u5AppleTextFieldColors11117, c25613qMo31819i, i211111111111111111110, i211111111111111111111, 3956560);
                z16 = z1111113;
                c9635s3 = c9635s2;
                interfaceC4280i4 = interfaceC4280i111111;
                str4 = str111111;
            }
            c25550s0M31919a0 = c25613qMo31819i.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.pageview.controls.d
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        int iIntValue = ((Integer) obj2).intValue();
                        String str111112 = phoneNumber;
                        InterfaceC21233l interfaceC21233l = onValueChange;
                        int i211111111111111111112 = i10;
                        int i211111111111111111113 = i11;
                        return PhoneNumberFieldKt.PhoneNumberField$lambda$4(str111112, interfaceC4280i4, z14, str4, z16, c9635s3, interfaceC21233l, i211111111111111111112, i211111111111111111113, (InterfaceC25604n) obj, iIntValue);
                    }
                };
            }
        }
        i12 |= C13449BR.showDescription;
        z12 = z10;
        i15 = i11 & 8;
        if (i15 != 0) {
            if ((i10 & 3072) == 0) {
                str2 = str;
                if (c25613qMo31819i.mo31809O(str2)) {
                    i16 = C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                } else {
                    i16 = 1024;
                }
                i12 |= i16;
            }
            i17 = i11 & 16;
            if (i17 != 0) {
                if ((i10 & 24576) == 0) {
                    z13 = z11;
                    if (c25613qMo31819i.mo31813c(z13)) {
                        i18 = C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                    } else {
                        i18 = C16311C.ROLE_FLAG_EASY_TO_READ;
                    }
                    i12 |= i18;
                }
                i19 = i11 & 32;
                if (i19 != 0) {
                    if ((196608 & i10) == 0) {
                        c9635s1 = c9635s0;
                        if (c25613qMo31819i.mo31809O(c9635s1)) {
                            i20 = 131072;
                        } else {
                            i20 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
                        }
                        i12 |= i20;
                    }
                    if ((i11 & 64) != 0) {
                        i12 |= 1572864;
                    } else if ((i10 & 1572864) == 0) {
                        if (c25613qMo31819i.mo31797C(onValueChange)) {
                            i21 = 1048576;
                        } else {
                            i21 = 524288;
                        }
                        i12 |= i21;
                    }
                    if ((i12 & 599187) == 599186) {
                        if (i23 != 0) {
                            interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                        } else {
                            interfaceC4280i3 = interfaceC4280i2;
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
                            c9635s2 = C9635S0.f34882f;
                        } else {
                            c9635s2 = c9635s1;
                        }
                        c25613qMo31819i.mo31810P(1920005575);
                        if (str3 != null) {
                        }
                        c25613qMo31819i.m31917Y(false);
                        InterfaceC4280i interfaceC4280iM8194e11118 = C5589f1.m8194e(interfaceC4280i3, 1.0f);
                        i22 = i12;
                        z14 = z12;
                        C9638T0 c9638t11117 = new C9638T0(i211111111111111111112, 4, i211111111111111111112, C13449BR.elapsedTimeFormatted);
                        C24206u5 c24206u5AppleTextFieldColors11118 = AppleTextFieldColorsKt.appleTextFieldColors(c25613qMo31819i, 0);
                        C25665X body11118 = AMSUIKitTheme.INSTANCE.getTypography(c25613qMo31819i, 6).getBody();
                        c25613qMo31819i.mo31810P(5004770);
                        if ((i22 & 3670016) == 1048576) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        objMo31795A = c25613qMo31819i.mo31795A();
                        if (z15) {
                            objMo31795A = new C3033n1(onValueChange, 6);
                            c25613qMo31819i.mo31830t(objMo31795A);
                        } else {
                            objMo31795A = new C3033n1(onValueChange, 6);
                            c25613qMo31819i.mo31830t(objMo31795A);
                        }
                        c25613qMo31819i.m31917Y(false);
                        InterfaceC4280i interfaceC4280i111112 = interfaceC4280i3;
                        int i211111111111111111113 = i22 << 3;
                        int i211111111111111111114 = (i211111111111111111113 & 7168) | (i22 & 14);
                        int i211111111111111111115 = ((i22 >> 3) & 7168) | 12779520 | (i211111111111111111113 & 3670016);
                        String str111112 = str3;
                        boolean z1111114 = z13;
                        C23926I5.m30289a(phoneNumber, (InterfaceC21233l) objMo31795A, interfaceC4280iM8194e11118, z14, body11118, c1852hM3073c, z1111114, null, c9638t11117, c9635s2, true, 0, 0, null, c24206u5AppleTextFieldColors11118, c25613qMo31819i, i211111111111111111114, i211111111111111111115, 3956560);
                        z16 = z1111114;
                        c9635s3 = c9635s2;
                        interfaceC4280i4 = interfaceC4280i111112;
                        str4 = str111112;
                    } else {
                        if (i23 != 0) {
                            interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                        } else {
                            interfaceC4280i3 = interfaceC4280i2;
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
                            c9635s2 = C9635S0.f34882f;
                        } else {
                            c9635s2 = c9635s1;
                        }
                        c25613qMo31819i.mo31810P(1920005575);
                        if (str3 != null) {
                        }
                        c25613qMo31819i.m31917Y(false);
                        InterfaceC4280i interfaceC4280iM8194e11119 = C5589f1.m8194e(interfaceC4280i3, 1.0f);
                        i22 = i12;
                        z14 = z12;
                        C9638T0 c9638t11118 = new C9638T0(i211111111111111111116, 4, i211111111111111111116, C13449BR.elapsedTimeFormatted);
                        C24206u5 c24206u5AppleTextFieldColors11119 = AppleTextFieldColorsKt.appleTextFieldColors(c25613qMo31819i, 0);
                        C25665X body11119 = AMSUIKitTheme.INSTANCE.getTypography(c25613qMo31819i, 6).getBody();
                        c25613qMo31819i.mo31810P(5004770);
                        if ((i22 & 3670016) == 1048576) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        objMo31795A = c25613qMo31819i.mo31795A();
                        if (z15) {
                            objMo31795A = new C3033n1(onValueChange, 6);
                            c25613qMo31819i.mo31830t(objMo31795A);
                        } else {
                            objMo31795A = new C3033n1(onValueChange, 6);
                            c25613qMo31819i.mo31830t(objMo31795A);
                        }
                        c25613qMo31819i.m31917Y(false);
                        InterfaceC4280i interfaceC4280i111113 = interfaceC4280i3;
                        int i211111111111111111117 = i22 << 3;
                        int i211111111111111111118 = (i211111111111111111117 & 7168) | (i22 & 14);
                        int i211111111111111111119 = ((i22 >> 3) & 7168) | 12779520 | (i211111111111111111117 & 3670016);
                        String str111113 = str3;
                        boolean z1111115 = z13;
                        C23926I5.m30289a(phoneNumber, (InterfaceC21233l) objMo31795A, interfaceC4280iM8194e11119, z14, body11119, c1852hM3073c, z1111115, null, c9638t11118, c9635s2, true, 0, 0, null, c24206u5AppleTextFieldColors11119, c25613qMo31819i, i211111111111111111118, i211111111111111111119, 3956560);
                        z16 = z1111115;
                        c9635s3 = c9635s2;
                        interfaceC4280i4 = interfaceC4280i111113;
                        str4 = str111113;
                    }
                    c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                    if (c25550s0M31919a0 != null) {
                        c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.pageview.controls.d
                            @Override // p803oi.InterfaceC21237p
                            public final Object invoke(Object obj, Object obj2) {
                                int iIntValue = ((Integer) obj2).intValue();
                                String str111114 = phoneNumber;
                                InterfaceC21233l interfaceC21233l = onValueChange;
                                int i2111111111111111111110 = i10;
                                int i2111111111111111111111 = i11;
                                return PhoneNumberFieldKt.PhoneNumberField$lambda$4(str111114, interfaceC4280i4, z14, str4, z16, c9635s3, interfaceC21233l, i2111111111111111111110, i2111111111111111111111, (InterfaceC25604n) obj, iIntValue);
                            }
                        };
                    }
                }
                i12 |= 196608;
                c9635s1 = c9635s0;
                if ((i11 & 64) != 0) {
                    i12 |= 1572864;
                } else if ((i10 & 1572864) == 0) {
                    if (c25613qMo31819i.mo31797C(onValueChange)) {
                        i21 = 1048576;
                    } else {
                        i21 = 524288;
                    }
                    i12 |= i21;
                }
                if ((i12 & 599187) == 599186) {
                    if (i23 != 0) {
                        interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                    } else {
                        interfaceC4280i3 = interfaceC4280i2;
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
                        c9635s2 = C9635S0.f34882f;
                    } else {
                        c9635s2 = c9635s1;
                    }
                    c25613qMo31819i.mo31810P(1920005575);
                    if (str3 != null) {
                    }
                    c25613qMo31819i.m31917Y(false);
                    InterfaceC4280i interfaceC4280iM8194e111110 = C5589f1.m8194e(interfaceC4280i3, 1.0f);
                    i22 = i12;
                    z14 = z12;
                    C9638T0 c9638t11119 = new C9638T0(i2111111111111111111110, 4, i2111111111111111111110, C13449BR.elapsedTimeFormatted);
                    C24206u5 c24206u5AppleTextFieldColors111110 = AppleTextFieldColorsKt.appleTextFieldColors(c25613qMo31819i, 0);
                    C25665X body111110 = AMSUIKitTheme.INSTANCE.getTypography(c25613qMo31819i, 6).getBody();
                    c25613qMo31819i.mo31810P(5004770);
                    if ((i22 & 3670016) == 1048576) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    objMo31795A = c25613qMo31819i.mo31795A();
                    if (z15) {
                        objMo31795A = new C3033n1(onValueChange, 6);
                        c25613qMo31819i.mo31830t(objMo31795A);
                    } else {
                        objMo31795A = new C3033n1(onValueChange, 6);
                        c25613qMo31819i.mo31830t(objMo31795A);
                    }
                    c25613qMo31819i.m31917Y(false);
                    InterfaceC4280i interfaceC4280i111114 = interfaceC4280i3;
                    int i2111111111111111111111 = i22 << 3;
                    int i2111111111111111111112 = (i2111111111111111111111 & 7168) | (i22 & 14);
                    int i2111111111111111111113 = ((i22 >> 3) & 7168) | 12779520 | (i2111111111111111111111 & 3670016);
                    String str111114 = str3;
                    boolean z1111116 = z13;
                    C23926I5.m30289a(phoneNumber, (InterfaceC21233l) objMo31795A, interfaceC4280iM8194e111110, z14, body111110, c1852hM3073c, z1111116, null, c9638t11119, c9635s2, true, 0, 0, null, c24206u5AppleTextFieldColors111110, c25613qMo31819i, i2111111111111111111112, i2111111111111111111113, 3956560);
                    z16 = z1111116;
                    c9635s3 = c9635s2;
                    interfaceC4280i4 = interfaceC4280i111114;
                    str4 = str111114;
                } else {
                    if (i23 != 0) {
                        interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                    } else {
                        interfaceC4280i3 = interfaceC4280i2;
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
                        c9635s2 = C9635S0.f34882f;
                    } else {
                        c9635s2 = c9635s1;
                    }
                    c25613qMo31819i.mo31810P(1920005575);
                    if (str3 != null) {
                    }
                    c25613qMo31819i.m31917Y(false);
                    InterfaceC4280i interfaceC4280iM8194e111111 = C5589f1.m8194e(interfaceC4280i3, 1.0f);
                    i22 = i12;
                    z14 = z12;
                    C9638T0 c9638t111110 = new C9638T0(i2111111111111111111114, 4, i2111111111111111111114, C13449BR.elapsedTimeFormatted);
                    C24206u5 c24206u5AppleTextFieldColors111111 = AppleTextFieldColorsKt.appleTextFieldColors(c25613qMo31819i, 0);
                    C25665X body111111 = AMSUIKitTheme.INSTANCE.getTypography(c25613qMo31819i, 6).getBody();
                    c25613qMo31819i.mo31810P(5004770);
                    if ((i22 & 3670016) == 1048576) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    objMo31795A = c25613qMo31819i.mo31795A();
                    if (z15) {
                        objMo31795A = new C3033n1(onValueChange, 6);
                        c25613qMo31819i.mo31830t(objMo31795A);
                    } else {
                        objMo31795A = new C3033n1(onValueChange, 6);
                        c25613qMo31819i.mo31830t(objMo31795A);
                    }
                    c25613qMo31819i.m31917Y(false);
                    InterfaceC4280i interfaceC4280i111115 = interfaceC4280i3;
                    int i2111111111111111111115 = i22 << 3;
                    int i2111111111111111111116 = (i2111111111111111111115 & 7168) | (i22 & 14);
                    int i2111111111111111111117 = ((i22 >> 3) & 7168) | 12779520 | (i2111111111111111111115 & 3670016);
                    String str111115 = str3;
                    boolean z1111117 = z13;
                    C23926I5.m30289a(phoneNumber, (InterfaceC21233l) objMo31795A, interfaceC4280iM8194e111111, z14, body111111, c1852hM3073c, z1111117, null, c9638t111110, c9635s2, true, 0, 0, null, c24206u5AppleTextFieldColors111111, c25613qMo31819i, i2111111111111111111116, i2111111111111111111117, 3956560);
                    z16 = z1111117;
                    c9635s3 = c9635s2;
                    interfaceC4280i4 = interfaceC4280i111115;
                    str4 = str111115;
                }
                c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.pageview.controls.d
                        @Override // p803oi.InterfaceC21237p
                        public final Object invoke(Object obj, Object obj2) {
                            int iIntValue = ((Integer) obj2).intValue();
                            String str111116 = phoneNumber;
                            InterfaceC21233l interfaceC21233l = onValueChange;
                            int i2111111111111111111118 = i10;
                            int i2111111111111111111119 = i11;
                            return PhoneNumberFieldKt.PhoneNumberField$lambda$4(str111116, interfaceC4280i4, z14, str4, z16, c9635s3, interfaceC21233l, i2111111111111111111118, i2111111111111111111119, (InterfaceC25604n) obj, iIntValue);
                        }
                    };
                }
            }
            i12 |= 24576;
            z13 = z11;
            i19 = i11 & 32;
            if (i19 != 0) {
                if ((196608 & i10) == 0) {
                    c9635s1 = c9635s0;
                    if (c25613qMo31819i.mo31809O(c9635s1)) {
                        i20 = 131072;
                    } else {
                        i20 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    }
                    i12 |= i20;
                }
                if ((i11 & 64) != 0) {
                    i12 |= 1572864;
                } else if ((i10 & 1572864) == 0) {
                    if (c25613qMo31819i.mo31797C(onValueChange)) {
                        i21 = 1048576;
                    } else {
                        i21 = 524288;
                    }
                    i12 |= i21;
                }
                if ((i12 & 599187) == 599186) {
                    if (i23 != 0) {
                        interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                    } else {
                        interfaceC4280i3 = interfaceC4280i2;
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
                        c9635s2 = C9635S0.f34882f;
                    } else {
                        c9635s2 = c9635s1;
                    }
                    c25613qMo31819i.mo31810P(1920005575);
                    if (str3 != null) {
                    }
                    c25613qMo31819i.m31917Y(false);
                    InterfaceC4280i interfaceC4280iM8194e111112 = C5589f1.m8194e(interfaceC4280i3, 1.0f);
                    i22 = i12;
                    z14 = z12;
                    C9638T0 c9638t111111 = new C9638T0(i2111111111111111111118, 4, i2111111111111111111118, C13449BR.elapsedTimeFormatted);
                    C24206u5 c24206u5AppleTextFieldColors111112 = AppleTextFieldColorsKt.appleTextFieldColors(c25613qMo31819i, 0);
                    C25665X body111112 = AMSUIKitTheme.INSTANCE.getTypography(c25613qMo31819i, 6).getBody();
                    c25613qMo31819i.mo31810P(5004770);
                    if ((i22 & 3670016) == 1048576) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    objMo31795A = c25613qMo31819i.mo31795A();
                    if (z15) {
                        objMo31795A = new C3033n1(onValueChange, 6);
                        c25613qMo31819i.mo31830t(objMo31795A);
                    } else {
                        objMo31795A = new C3033n1(onValueChange, 6);
                        c25613qMo31819i.mo31830t(objMo31795A);
                    }
                    c25613qMo31819i.m31917Y(false);
                    InterfaceC4280i interfaceC4280i111116 = interfaceC4280i3;
                    int i2111111111111111111119 = i22 << 3;
                    int i21111111111111111111110 = (i2111111111111111111119 & 7168) | (i22 & 14);
                    int i21111111111111111111111 = ((i22 >> 3) & 7168) | 12779520 | (i2111111111111111111119 & 3670016);
                    String str111116 = str3;
                    boolean z1111118 = z13;
                    C23926I5.m30289a(phoneNumber, (InterfaceC21233l) objMo31795A, interfaceC4280iM8194e111112, z14, body111112, c1852hM3073c, z1111118, null, c9638t111111, c9635s2, true, 0, 0, null, c24206u5AppleTextFieldColors111112, c25613qMo31819i, i21111111111111111111110, i21111111111111111111111, 3956560);
                    z16 = z1111118;
                    c9635s3 = c9635s2;
                    interfaceC4280i4 = interfaceC4280i111116;
                    str4 = str111116;
                } else {
                    if (i23 != 0) {
                        interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                    } else {
                        interfaceC4280i3 = interfaceC4280i2;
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
                        c9635s2 = C9635S0.f34882f;
                    } else {
                        c9635s2 = c9635s1;
                    }
                    c25613qMo31819i.mo31810P(1920005575);
                    if (str3 != null) {
                    }
                    c25613qMo31819i.m31917Y(false);
                    InterfaceC4280i interfaceC4280iM8194e111113 = C5589f1.m8194e(interfaceC4280i3, 1.0f);
                    i22 = i12;
                    z14 = z12;
                    C9638T0 c9638t111112 = new C9638T0(i21111111111111111111112, 4, i21111111111111111111112, C13449BR.elapsedTimeFormatted);
                    C24206u5 c24206u5AppleTextFieldColors111113 = AppleTextFieldColorsKt.appleTextFieldColors(c25613qMo31819i, 0);
                    C25665X body111113 = AMSUIKitTheme.INSTANCE.getTypography(c25613qMo31819i, 6).getBody();
                    c25613qMo31819i.mo31810P(5004770);
                    if ((i22 & 3670016) == 1048576) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    objMo31795A = c25613qMo31819i.mo31795A();
                    if (z15) {
                        objMo31795A = new C3033n1(onValueChange, 6);
                        c25613qMo31819i.mo31830t(objMo31795A);
                    } else {
                        objMo31795A = new C3033n1(onValueChange, 6);
                        c25613qMo31819i.mo31830t(objMo31795A);
                    }
                    c25613qMo31819i.m31917Y(false);
                    InterfaceC4280i interfaceC4280i111117 = interfaceC4280i3;
                    int i21111111111111111111113 = i22 << 3;
                    int i21111111111111111111114 = (i21111111111111111111113 & 7168) | (i22 & 14);
                    int i21111111111111111111115 = ((i22 >> 3) & 7168) | 12779520 | (i21111111111111111111113 & 3670016);
                    String str111117 = str3;
                    boolean z1111119 = z13;
                    C23926I5.m30289a(phoneNumber, (InterfaceC21233l) objMo31795A, interfaceC4280iM8194e111113, z14, body111113, c1852hM3073c, z1111119, null, c9638t111112, c9635s2, true, 0, 0, null, c24206u5AppleTextFieldColors111113, c25613qMo31819i, i21111111111111111111114, i21111111111111111111115, 3956560);
                    z16 = z1111119;
                    c9635s3 = c9635s2;
                    interfaceC4280i4 = interfaceC4280i111117;
                    str4 = str111117;
                }
                c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.pageview.controls.d
                        @Override // p803oi.InterfaceC21237p
                        public final Object invoke(Object obj, Object obj2) {
                            int iIntValue = ((Integer) obj2).intValue();
                            String str111118 = phoneNumber;
                            InterfaceC21233l interfaceC21233l = onValueChange;
                            int i21111111111111111111116 = i10;
                            int i21111111111111111111117 = i11;
                            return PhoneNumberFieldKt.PhoneNumberField$lambda$4(str111118, interfaceC4280i4, z14, str4, z16, c9635s3, interfaceC21233l, i21111111111111111111116, i21111111111111111111117, (InterfaceC25604n) obj, iIntValue);
                        }
                    };
                }
            }
            i12 |= 196608;
            c9635s1 = c9635s0;
            if ((i11 & 64) != 0) {
                i12 |= 1572864;
            } else if ((i10 & 1572864) == 0) {
                if (c25613qMo31819i.mo31797C(onValueChange)) {
                    i21 = 1048576;
                } else {
                    i21 = 524288;
                }
                i12 |= i21;
            }
            if ((i12 & 599187) == 599186) {
                if (i23 != 0) {
                    interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                } else {
                    interfaceC4280i3 = interfaceC4280i2;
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
                    c9635s2 = C9635S0.f34882f;
                } else {
                    c9635s2 = c9635s1;
                }
                c25613qMo31819i.mo31810P(1920005575);
                if (str3 != null) {
                }
                c25613qMo31819i.m31917Y(false);
                InterfaceC4280i interfaceC4280iM8194e111114 = C5589f1.m8194e(interfaceC4280i3, 1.0f);
                i22 = i12;
                z14 = z12;
                C9638T0 c9638t111113 = new C9638T0(i21111111111111111111116, 4, i21111111111111111111116, C13449BR.elapsedTimeFormatted);
                C24206u5 c24206u5AppleTextFieldColors111114 = AppleTextFieldColorsKt.appleTextFieldColors(c25613qMo31819i, 0);
                C25665X body111114 = AMSUIKitTheme.INSTANCE.getTypography(c25613qMo31819i, 6).getBody();
                c25613qMo31819i.mo31810P(5004770);
                if ((i22 & 3670016) == 1048576) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                objMo31795A = c25613qMo31819i.mo31795A();
                if (z15) {
                    objMo31795A = new C3033n1(onValueChange, 6);
                    c25613qMo31819i.mo31830t(objMo31795A);
                } else {
                    objMo31795A = new C3033n1(onValueChange, 6);
                    c25613qMo31819i.mo31830t(objMo31795A);
                }
                c25613qMo31819i.m31917Y(false);
                InterfaceC4280i interfaceC4280i111118 = interfaceC4280i3;
                int i21111111111111111111117 = i22 << 3;
                int i21111111111111111111118 = (i21111111111111111111117 & 7168) | (i22 & 14);
                int i21111111111111111111119 = ((i22 >> 3) & 7168) | 12779520 | (i21111111111111111111117 & 3670016);
                String str111118 = str3;
                boolean z11111110 = z13;
                C23926I5.m30289a(phoneNumber, (InterfaceC21233l) objMo31795A, interfaceC4280iM8194e111114, z14, body111114, c1852hM3073c, z11111110, null, c9638t111113, c9635s2, true, 0, 0, null, c24206u5AppleTextFieldColors111114, c25613qMo31819i, i21111111111111111111118, i21111111111111111111119, 3956560);
                z16 = z11111110;
                c9635s3 = c9635s2;
                interfaceC4280i4 = interfaceC4280i111118;
                str4 = str111118;
            } else {
                if (i23 != 0) {
                    interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                } else {
                    interfaceC4280i3 = interfaceC4280i2;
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
                    c9635s2 = C9635S0.f34882f;
                } else {
                    c9635s2 = c9635s1;
                }
                c25613qMo31819i.mo31810P(1920005575);
                if (str3 != null) {
                }
                c25613qMo31819i.m31917Y(false);
                InterfaceC4280i interfaceC4280iM8194e111115 = C5589f1.m8194e(interfaceC4280i3, 1.0f);
                i22 = i12;
                z14 = z12;
                C9638T0 c9638t111114 = new C9638T0(i211111111111111111111110, 4, i211111111111111111111110, C13449BR.elapsedTimeFormatted);
                C24206u5 c24206u5AppleTextFieldColors111115 = AppleTextFieldColorsKt.appleTextFieldColors(c25613qMo31819i, 0);
                C25665X body111115 = AMSUIKitTheme.INSTANCE.getTypography(c25613qMo31819i, 6).getBody();
                c25613qMo31819i.mo31810P(5004770);
                if ((i22 & 3670016) == 1048576) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                objMo31795A = c25613qMo31819i.mo31795A();
                if (z15) {
                    objMo31795A = new C3033n1(onValueChange, 6);
                    c25613qMo31819i.mo31830t(objMo31795A);
                } else {
                    objMo31795A = new C3033n1(onValueChange, 6);
                    c25613qMo31819i.mo31830t(objMo31795A);
                }
                c25613qMo31819i.m31917Y(false);
                InterfaceC4280i interfaceC4280i111119 = interfaceC4280i3;
                int i211111111111111111111111 = i22 << 3;
                int i211111111111111111111112 = (i211111111111111111111111 & 7168) | (i22 & 14);
                int i211111111111111111111113 = ((i22 >> 3) & 7168) | 12779520 | (i211111111111111111111111 & 3670016);
                String str111119 = str3;
                boolean z11111111 = z13;
                C23926I5.m30289a(phoneNumber, (InterfaceC21233l) objMo31795A, interfaceC4280iM8194e111115, z14, body111115, c1852hM3073c, z11111111, null, c9638t111114, c9635s2, true, 0, 0, null, c24206u5AppleTextFieldColors111115, c25613qMo31819i, i211111111111111111111112, i211111111111111111111113, 3956560);
                z16 = z11111111;
                c9635s3 = c9635s2;
                interfaceC4280i4 = interfaceC4280i111119;
                str4 = str111119;
            }
            c25550s0M31919a0 = c25613qMo31819i.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.pageview.controls.d
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        int iIntValue = ((Integer) obj2).intValue();
                        String str1111110 = phoneNumber;
                        InterfaceC21233l interfaceC21233l = onValueChange;
                        int i211111111111111111111114 = i10;
                        int i211111111111111111111115 = i11;
                        return PhoneNumberFieldKt.PhoneNumberField$lambda$4(str1111110, interfaceC4280i4, z14, str4, z16, c9635s3, interfaceC21233l, i211111111111111111111114, i211111111111111111111115, (InterfaceC25604n) obj, iIntValue);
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
                if (c25613qMo31819i.mo31813c(z13)) {
                    i18 = C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                } else {
                    i18 = C16311C.ROLE_FLAG_EASY_TO_READ;
                }
                i12 |= i18;
            }
            i19 = i11 & 32;
            if (i19 != 0) {
                if ((196608 & i10) == 0) {
                    c9635s1 = c9635s0;
                    if (c25613qMo31819i.mo31809O(c9635s1)) {
                        i20 = 131072;
                    } else {
                        i20 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    }
                    i12 |= i20;
                }
                if ((i11 & 64) != 0) {
                    i12 |= 1572864;
                } else if ((i10 & 1572864) == 0) {
                    if (c25613qMo31819i.mo31797C(onValueChange)) {
                        i21 = 1048576;
                    } else {
                        i21 = 524288;
                    }
                    i12 |= i21;
                }
                if ((i12 & 599187) == 599186) {
                    if (i23 != 0) {
                        interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                    } else {
                        interfaceC4280i3 = interfaceC4280i2;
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
                        c9635s2 = C9635S0.f34882f;
                    } else {
                        c9635s2 = c9635s1;
                    }
                    c25613qMo31819i.mo31810P(1920005575);
                    if (str3 != null) {
                    }
                    c25613qMo31819i.m31917Y(false);
                    InterfaceC4280i interfaceC4280iM8194e111116 = C5589f1.m8194e(interfaceC4280i3, 1.0f);
                    i22 = i12;
                    z14 = z12;
                    C9638T0 c9638t111115 = new C9638T0(i211111111111111111111114, 4, i211111111111111111111114, C13449BR.elapsedTimeFormatted);
                    C24206u5 c24206u5AppleTextFieldColors111116 = AppleTextFieldColorsKt.appleTextFieldColors(c25613qMo31819i, 0);
                    C25665X body111116 = AMSUIKitTheme.INSTANCE.getTypography(c25613qMo31819i, 6).getBody();
                    c25613qMo31819i.mo31810P(5004770);
                    if ((i22 & 3670016) == 1048576) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    objMo31795A = c25613qMo31819i.mo31795A();
                    if (z15) {
                        objMo31795A = new C3033n1(onValueChange, 6);
                        c25613qMo31819i.mo31830t(objMo31795A);
                    } else {
                        objMo31795A = new C3033n1(onValueChange, 6);
                        c25613qMo31819i.mo31830t(objMo31795A);
                    }
                    c25613qMo31819i.m31917Y(false);
                    InterfaceC4280i interfaceC4280i1111110 = interfaceC4280i3;
                    int i211111111111111111111115 = i22 << 3;
                    int i211111111111111111111116 = (i211111111111111111111115 & 7168) | (i22 & 14);
                    int i211111111111111111111117 = ((i22 >> 3) & 7168) | 12779520 | (i211111111111111111111115 & 3670016);
                    String str1111110 = str3;
                    boolean z11111112 = z13;
                    C23926I5.m30289a(phoneNumber, (InterfaceC21233l) objMo31795A, interfaceC4280iM8194e111116, z14, body111116, c1852hM3073c, z11111112, null, c9638t111115, c9635s2, true, 0, 0, null, c24206u5AppleTextFieldColors111116, c25613qMo31819i, i211111111111111111111116, i211111111111111111111117, 3956560);
                    z16 = z11111112;
                    c9635s3 = c9635s2;
                    interfaceC4280i4 = interfaceC4280i1111110;
                    str4 = str1111110;
                } else {
                    if (i23 != 0) {
                        interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                    } else {
                        interfaceC4280i3 = interfaceC4280i2;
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
                        c9635s2 = C9635S0.f34882f;
                    } else {
                        c9635s2 = c9635s1;
                    }
                    c25613qMo31819i.mo31810P(1920005575);
                    if (str3 != null) {
                    }
                    c25613qMo31819i.m31917Y(false);
                    InterfaceC4280i interfaceC4280iM8194e111117 = C5589f1.m8194e(interfaceC4280i3, 1.0f);
                    i22 = i12;
                    z14 = z12;
                    C9638T0 c9638t111116 = new C9638T0(i211111111111111111111118, 4, i211111111111111111111118, C13449BR.elapsedTimeFormatted);
                    C24206u5 c24206u5AppleTextFieldColors111117 = AppleTextFieldColorsKt.appleTextFieldColors(c25613qMo31819i, 0);
                    C25665X body111117 = AMSUIKitTheme.INSTANCE.getTypography(c25613qMo31819i, 6).getBody();
                    c25613qMo31819i.mo31810P(5004770);
                    if ((i22 & 3670016) == 1048576) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    objMo31795A = c25613qMo31819i.mo31795A();
                    if (z15) {
                        objMo31795A = new C3033n1(onValueChange, 6);
                        c25613qMo31819i.mo31830t(objMo31795A);
                    } else {
                        objMo31795A = new C3033n1(onValueChange, 6);
                        c25613qMo31819i.mo31830t(objMo31795A);
                    }
                    c25613qMo31819i.m31917Y(false);
                    InterfaceC4280i interfaceC4280i1111111 = interfaceC4280i3;
                    int i211111111111111111111119 = i22 << 3;
                    int i2111111111111111111111110 = (i211111111111111111111119 & 7168) | (i22 & 14);
                    int i2111111111111111111111111 = ((i22 >> 3) & 7168) | 12779520 | (i211111111111111111111119 & 3670016);
                    String str1111111 = str3;
                    boolean z11111113 = z13;
                    C23926I5.m30289a(phoneNumber, (InterfaceC21233l) objMo31795A, interfaceC4280iM8194e111117, z14, body111117, c1852hM3073c, z11111113, null, c9638t111116, c9635s2, true, 0, 0, null, c24206u5AppleTextFieldColors111117, c25613qMo31819i, i2111111111111111111111110, i2111111111111111111111111, 3956560);
                    z16 = z11111113;
                    c9635s3 = c9635s2;
                    interfaceC4280i4 = interfaceC4280i1111111;
                    str4 = str1111111;
                }
                c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.pageview.controls.d
                        @Override // p803oi.InterfaceC21237p
                        public final Object invoke(Object obj, Object obj2) {
                            int iIntValue = ((Integer) obj2).intValue();
                            String str1111112 = phoneNumber;
                            InterfaceC21233l interfaceC21233l = onValueChange;
                            int i2111111111111111111111112 = i10;
                            int i2111111111111111111111113 = i11;
                            return PhoneNumberFieldKt.PhoneNumberField$lambda$4(str1111112, interfaceC4280i4, z14, str4, z16, c9635s3, interfaceC21233l, i2111111111111111111111112, i2111111111111111111111113, (InterfaceC25604n) obj, iIntValue);
                        }
                    };
                }
            }
            i12 |= 196608;
            c9635s1 = c9635s0;
            if ((i11 & 64) != 0) {
                i12 |= 1572864;
            } else if ((i10 & 1572864) == 0) {
                if (c25613qMo31819i.mo31797C(onValueChange)) {
                    i21 = 1048576;
                } else {
                    i21 = 524288;
                }
                i12 |= i21;
            }
            if ((i12 & 599187) == 599186) {
                if (i23 != 0) {
                    interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                } else {
                    interfaceC4280i3 = interfaceC4280i2;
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
                    c9635s2 = C9635S0.f34882f;
                } else {
                    c9635s2 = c9635s1;
                }
                c25613qMo31819i.mo31810P(1920005575);
                if (str3 != null) {
                }
                c25613qMo31819i.m31917Y(false);
                InterfaceC4280i interfaceC4280iM8194e111118 = C5589f1.m8194e(interfaceC4280i3, 1.0f);
                i22 = i12;
                z14 = z12;
                C9638T0 c9638t111117 = new C9638T0(i2111111111111111111111112, 4, i2111111111111111111111112, C13449BR.elapsedTimeFormatted);
                C24206u5 c24206u5AppleTextFieldColors111118 = AppleTextFieldColorsKt.appleTextFieldColors(c25613qMo31819i, 0);
                C25665X body111118 = AMSUIKitTheme.INSTANCE.getTypography(c25613qMo31819i, 6).getBody();
                c25613qMo31819i.mo31810P(5004770);
                if ((i22 & 3670016) == 1048576) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                objMo31795A = c25613qMo31819i.mo31795A();
                if (z15) {
                    objMo31795A = new C3033n1(onValueChange, 6);
                    c25613qMo31819i.mo31830t(objMo31795A);
                } else {
                    objMo31795A = new C3033n1(onValueChange, 6);
                    c25613qMo31819i.mo31830t(objMo31795A);
                }
                c25613qMo31819i.m31917Y(false);
                InterfaceC4280i interfaceC4280i1111112 = interfaceC4280i3;
                int i2111111111111111111111113 = i22 << 3;
                int i2111111111111111111111114 = (i2111111111111111111111113 & 7168) | (i22 & 14);
                int i2111111111111111111111115 = ((i22 >> 3) & 7168) | 12779520 | (i2111111111111111111111113 & 3670016);
                String str1111112 = str3;
                boolean z11111114 = z13;
                C23926I5.m30289a(phoneNumber, (InterfaceC21233l) objMo31795A, interfaceC4280iM8194e111118, z14, body111118, c1852hM3073c, z11111114, null, c9638t111117, c9635s2, true, 0, 0, null, c24206u5AppleTextFieldColors111118, c25613qMo31819i, i2111111111111111111111114, i2111111111111111111111115, 3956560);
                z16 = z11111114;
                c9635s3 = c9635s2;
                interfaceC4280i4 = interfaceC4280i1111112;
                str4 = str1111112;
            } else {
                if (i23 != 0) {
                    interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                } else {
                    interfaceC4280i3 = interfaceC4280i2;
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
                    c9635s2 = C9635S0.f34882f;
                } else {
                    c9635s2 = c9635s1;
                }
                c25613qMo31819i.mo31810P(1920005575);
                if (str3 != null) {
                }
                c25613qMo31819i.m31917Y(false);
                InterfaceC4280i interfaceC4280iM8194e111119 = C5589f1.m8194e(interfaceC4280i3, 1.0f);
                i22 = i12;
                z14 = z12;
                C9638T0 c9638t111118 = new C9638T0(i2111111111111111111111116, 4, i2111111111111111111111116, C13449BR.elapsedTimeFormatted);
                C24206u5 c24206u5AppleTextFieldColors111119 = AppleTextFieldColorsKt.appleTextFieldColors(c25613qMo31819i, 0);
                C25665X body111119 = AMSUIKitTheme.INSTANCE.getTypography(c25613qMo31819i, 6).getBody();
                c25613qMo31819i.mo31810P(5004770);
                if ((i22 & 3670016) == 1048576) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                objMo31795A = c25613qMo31819i.mo31795A();
                if (z15) {
                    objMo31795A = new C3033n1(onValueChange, 6);
                    c25613qMo31819i.mo31830t(objMo31795A);
                } else {
                    objMo31795A = new C3033n1(onValueChange, 6);
                    c25613qMo31819i.mo31830t(objMo31795A);
                }
                c25613qMo31819i.m31917Y(false);
                InterfaceC4280i interfaceC4280i1111113 = interfaceC4280i3;
                int i2111111111111111111111117 = i22 << 3;
                int i2111111111111111111111118 = (i2111111111111111111111117 & 7168) | (i22 & 14);
                int i2111111111111111111111119 = ((i22 >> 3) & 7168) | 12779520 | (i2111111111111111111111117 & 3670016);
                String str1111113 = str3;
                boolean z11111115 = z13;
                C23926I5.m30289a(phoneNumber, (InterfaceC21233l) objMo31795A, interfaceC4280iM8194e111119, z14, body111119, c1852hM3073c, z11111115, null, c9638t111118, c9635s2, true, 0, 0, null, c24206u5AppleTextFieldColors111119, c25613qMo31819i, i2111111111111111111111118, i2111111111111111111111119, 3956560);
                z16 = z11111115;
                c9635s3 = c9635s2;
                interfaceC4280i4 = interfaceC4280i1111113;
                str4 = str1111113;
            }
            c25550s0M31919a0 = c25613qMo31819i.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.pageview.controls.d
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        int iIntValue = ((Integer) obj2).intValue();
                        String str1111114 = phoneNumber;
                        InterfaceC21233l interfaceC21233l = onValueChange;
                        int i21111111111111111111111110 = i10;
                        int i21111111111111111111111111 = i11;
                        return PhoneNumberFieldKt.PhoneNumberField$lambda$4(str1111114, interfaceC4280i4, z14, str4, z16, c9635s3, interfaceC21233l, i21111111111111111111111110, i21111111111111111111111111, (InterfaceC25604n) obj, iIntValue);
                    }
                };
            }
        }
        i12 |= 24576;
        z13 = z11;
        i19 = i11 & 32;
        if (i19 != 0) {
            if ((196608 & i10) == 0) {
                c9635s1 = c9635s0;
                if (c25613qMo31819i.mo31809O(c9635s1)) {
                    i20 = 131072;
                } else {
                    i20 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
                }
                i12 |= i20;
            }
            if ((i11 & 64) != 0) {
                i12 |= 1572864;
            } else if ((i10 & 1572864) == 0) {
                if (c25613qMo31819i.mo31797C(onValueChange)) {
                    i21 = 1048576;
                } else {
                    i21 = 524288;
                }
                i12 |= i21;
            }
            if ((i12 & 599187) == 599186) {
                if (i23 != 0) {
                    interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                } else {
                    interfaceC4280i3 = interfaceC4280i2;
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
                    c9635s2 = C9635S0.f34882f;
                } else {
                    c9635s2 = c9635s1;
                }
                c25613qMo31819i.mo31810P(1920005575);
                if (str3 != null) {
                }
                c25613qMo31819i.m31917Y(false);
                InterfaceC4280i interfaceC4280iM8194e1111110 = C5589f1.m8194e(interfaceC4280i3, 1.0f);
                i22 = i12;
                z14 = z12;
                C9638T0 c9638t111119 = new C9638T0(i21111111111111111111111110, 4, i21111111111111111111111110, C13449BR.elapsedTimeFormatted);
                C24206u5 c24206u5AppleTextFieldColors1111110 = AppleTextFieldColorsKt.appleTextFieldColors(c25613qMo31819i, 0);
                C25665X body1111110 = AMSUIKitTheme.INSTANCE.getTypography(c25613qMo31819i, 6).getBody();
                c25613qMo31819i.mo31810P(5004770);
                if ((i22 & 3670016) == 1048576) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                objMo31795A = c25613qMo31819i.mo31795A();
                if (z15) {
                    objMo31795A = new C3033n1(onValueChange, 6);
                    c25613qMo31819i.mo31830t(objMo31795A);
                } else {
                    objMo31795A = new C3033n1(onValueChange, 6);
                    c25613qMo31819i.mo31830t(objMo31795A);
                }
                c25613qMo31819i.m31917Y(false);
                InterfaceC4280i interfaceC4280i1111114 = interfaceC4280i3;
                int i21111111111111111111111111 = i22 << 3;
                int i21111111111111111111111112 = (i21111111111111111111111111 & 7168) | (i22 & 14);
                int i21111111111111111111111113 = ((i22 >> 3) & 7168) | 12779520 | (i21111111111111111111111111 & 3670016);
                String str1111114 = str3;
                boolean z11111116 = z13;
                C23926I5.m30289a(phoneNumber, (InterfaceC21233l) objMo31795A, interfaceC4280iM8194e1111110, z14, body1111110, c1852hM3073c, z11111116, null, c9638t111119, c9635s2, true, 0, 0, null, c24206u5AppleTextFieldColors1111110, c25613qMo31819i, i21111111111111111111111112, i21111111111111111111111113, 3956560);
                z16 = z11111116;
                c9635s3 = c9635s2;
                interfaceC4280i4 = interfaceC4280i1111114;
                str4 = str1111114;
            } else {
                if (i23 != 0) {
                    interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                } else {
                    interfaceC4280i3 = interfaceC4280i2;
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
                    c9635s2 = C9635S0.f34882f;
                } else {
                    c9635s2 = c9635s1;
                }
                c25613qMo31819i.mo31810P(1920005575);
                if (str3 != null) {
                }
                c25613qMo31819i.m31917Y(false);
                InterfaceC4280i interfaceC4280iM8194e1111111 = C5589f1.m8194e(interfaceC4280i3, 1.0f);
                i22 = i12;
                z14 = z12;
                C9638T0 c9638t1111110 = new C9638T0(i21111111111111111111111114, 4, i21111111111111111111111114, C13449BR.elapsedTimeFormatted);
                C24206u5 c24206u5AppleTextFieldColors1111111 = AppleTextFieldColorsKt.appleTextFieldColors(c25613qMo31819i, 0);
                C25665X body1111111 = AMSUIKitTheme.INSTANCE.getTypography(c25613qMo31819i, 6).getBody();
                c25613qMo31819i.mo31810P(5004770);
                if ((i22 & 3670016) == 1048576) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                objMo31795A = c25613qMo31819i.mo31795A();
                if (z15) {
                    objMo31795A = new C3033n1(onValueChange, 6);
                    c25613qMo31819i.mo31830t(objMo31795A);
                } else {
                    objMo31795A = new C3033n1(onValueChange, 6);
                    c25613qMo31819i.mo31830t(objMo31795A);
                }
                c25613qMo31819i.m31917Y(false);
                InterfaceC4280i interfaceC4280i1111115 = interfaceC4280i3;
                int i21111111111111111111111115 = i22 << 3;
                int i21111111111111111111111116 = (i21111111111111111111111115 & 7168) | (i22 & 14);
                int i21111111111111111111111117 = ((i22 >> 3) & 7168) | 12779520 | (i21111111111111111111111115 & 3670016);
                String str1111115 = str3;
                boolean z11111117 = z13;
                C23926I5.m30289a(phoneNumber, (InterfaceC21233l) objMo31795A, interfaceC4280iM8194e1111111, z14, body1111111, c1852hM3073c, z11111117, null, c9638t1111110, c9635s2, true, 0, 0, null, c24206u5AppleTextFieldColors1111111, c25613qMo31819i, i21111111111111111111111116, i21111111111111111111111117, 3956560);
                z16 = z11111117;
                c9635s3 = c9635s2;
                interfaceC4280i4 = interfaceC4280i1111115;
                str4 = str1111115;
            }
            c25550s0M31919a0 = c25613qMo31819i.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.pageview.controls.d
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        int iIntValue = ((Integer) obj2).intValue();
                        String str1111116 = phoneNumber;
                        InterfaceC21233l interfaceC21233l = onValueChange;
                        int i21111111111111111111111118 = i10;
                        int i21111111111111111111111119 = i11;
                        return PhoneNumberFieldKt.PhoneNumberField$lambda$4(str1111116, interfaceC4280i4, z14, str4, z16, c9635s3, interfaceC21233l, i21111111111111111111111118, i21111111111111111111111119, (InterfaceC25604n) obj, iIntValue);
                    }
                };
            }
        }
        i12 |= 196608;
        c9635s1 = c9635s0;
        if ((i11 & 64) != 0) {
            i12 |= 1572864;
        } else if ((i10 & 1572864) == 0) {
            if (c25613qMo31819i.mo31797C(onValueChange)) {
                i21 = 1048576;
            } else {
                i21 = 524288;
            }
            i12 |= i21;
        }
        if ((i12 & 599187) == 599186) {
            if (i23 != 0) {
                interfaceC4280i3 = InterfaceC4280i.a.f14547a;
            } else {
                interfaceC4280i3 = interfaceC4280i2;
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
                c9635s2 = C9635S0.f34882f;
            } else {
                c9635s2 = c9635s1;
            }
            c25613qMo31819i.mo31810P(1920005575);
            if (str3 != null) {
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iM8194e1111112 = C5589f1.m8194e(interfaceC4280i3, 1.0f);
            i22 = i12;
            z14 = z12;
            C9638T0 c9638t1111111 = new C9638T0(i21111111111111111111111118, 4, i21111111111111111111111118, C13449BR.elapsedTimeFormatted);
            C24206u5 c24206u5AppleTextFieldColors1111112 = AppleTextFieldColorsKt.appleTextFieldColors(c25613qMo31819i, 0);
            C25665X body1111112 = AMSUIKitTheme.INSTANCE.getTypography(c25613qMo31819i, 6).getBody();
            c25613qMo31819i.mo31810P(5004770);
            if ((i22 & 3670016) == 1048576) {
                z15 = true;
            } else {
                z15 = false;
            }
            objMo31795A = c25613qMo31819i.mo31795A();
            if (z15) {
                objMo31795A = new C3033n1(onValueChange, 6);
                c25613qMo31819i.mo31830t(objMo31795A);
            } else {
                objMo31795A = new C3033n1(onValueChange, 6);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280i1111116 = interfaceC4280i3;
            int i21111111111111111111111119 = i22 << 3;
            int i211111111111111111111111110 = (i21111111111111111111111119 & 7168) | (i22 & 14);
            int i211111111111111111111111111 = ((i22 >> 3) & 7168) | 12779520 | (i21111111111111111111111119 & 3670016);
            String str1111116 = str3;
            boolean z11111118 = z13;
            C23926I5.m30289a(phoneNumber, (InterfaceC21233l) objMo31795A, interfaceC4280iM8194e1111112, z14, body1111112, c1852hM3073c, z11111118, null, c9638t1111111, c9635s2, true, 0, 0, null, c24206u5AppleTextFieldColors1111112, c25613qMo31819i, i211111111111111111111111110, i211111111111111111111111111, 3956560);
            z16 = z11111118;
            c9635s3 = c9635s2;
            interfaceC4280i4 = interfaceC4280i1111116;
            str4 = str1111116;
        } else {
            if (i23 != 0) {
                interfaceC4280i3 = InterfaceC4280i.a.f14547a;
            } else {
                interfaceC4280i3 = interfaceC4280i2;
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
                c9635s2 = C9635S0.f34882f;
            } else {
                c9635s2 = c9635s1;
            }
            c25613qMo31819i.mo31810P(1920005575);
            if (str3 != null) {
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iM8194e1111113 = C5589f1.m8194e(interfaceC4280i3, 1.0f);
            i22 = i12;
            z14 = z12;
            C9638T0 c9638t1111112 = new C9638T0(i211111111111111111111111112, 4, i211111111111111111111111112, C13449BR.elapsedTimeFormatted);
            C24206u5 c24206u5AppleTextFieldColors1111113 = AppleTextFieldColorsKt.appleTextFieldColors(c25613qMo31819i, 0);
            C25665X body1111113 = AMSUIKitTheme.INSTANCE.getTypography(c25613qMo31819i, 6).getBody();
            c25613qMo31819i.mo31810P(5004770);
            if ((i22 & 3670016) == 1048576) {
                z15 = true;
            } else {
                z15 = false;
            }
            objMo31795A = c25613qMo31819i.mo31795A();
            if (z15) {
                objMo31795A = new C3033n1(onValueChange, 6);
                c25613qMo31819i.mo31830t(objMo31795A);
            } else {
                objMo31795A = new C3033n1(onValueChange, 6);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280i1111117 = interfaceC4280i3;
            int i211111111111111111111111113 = i22 << 3;
            int i211111111111111111111111114 = (i211111111111111111111111113 & 7168) | (i22 & 14);
            int i211111111111111111111111115 = ((i22 >> 3) & 7168) | 12779520 | (i211111111111111111111111113 & 3670016);
            String str1111117 = str3;
            boolean z11111119 = z13;
            C23926I5.m30289a(phoneNumber, (InterfaceC21233l) objMo31795A, interfaceC4280iM8194e1111113, z14, body1111113, c1852hM3073c, z11111119, null, c9638t1111112, c9635s2, true, 0, 0, null, c24206u5AppleTextFieldColors1111113, c25613qMo31819i, i211111111111111111111111114, i211111111111111111111111115, 3956560);
            z16 = z11111119;
            c9635s3 = c9635s2;
            interfaceC4280i4 = interfaceC4280i1111117;
            str4 = str1111117;
        }
        c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.pageview.controls.d
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    String str1111118 = phoneNumber;
                    InterfaceC21233l interfaceC21233l = onValueChange;
                    int i211111111111111111111111116 = i10;
                    int i211111111111111111111111117 = i11;
                    return PhoneNumberFieldKt.PhoneNumberField$lambda$4(str1111118, interfaceC4280i4, z14, str4, z16, c9635s3, interfaceC21233l, i211111111111111111111111116, i211111111111111111111111117, (InterfaceC25604n) obj, iIntValue);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PhoneNumberField$lambda$3$lambda$2(InterfaceC21233l interfaceC21233l, String newValue) throws IOException {
        C19981l.m26525g(newValue, "newValue");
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
            interfaceC21233l.invoke(string);
        }
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PhoneNumberField$lambda$4(String str, InterfaceC4280i interfaceC4280i, boolean z10, String str2, boolean z11, C9635S0 c9635s0, InterfaceC21233l interfaceC21233l, int i10, int i11, InterfaceC25604n interfaceC25604n, int i12) {
        PhoneNumberField(str, interfaceC4280i, z10, str2, z11, c9635s0, interfaceC21233l, interfaceC25604n, C13017o.m16738m(i10 | 1), i11);
        return Unit.f64582a;
    }

    private static final void PhoneNumberFieldPreview(InterfaceC25604n interfaceC25604n, final int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1558578700);
        if (i10 == 0 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            AMSUIKitThemeKt.AMSUIKitTheme(false, false, null, null, null, null, null, ComposableSingletons$PhoneNumberFieldKt.INSTANCE.m32677getLambda$1016958544$AMSUIKit_release(), c25613qMo31819i, 12582912, 127);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.pageview.controls.c
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    return PhoneNumberFieldKt.PhoneNumberFieldPreview$lambda$5(i10, (InterfaceC25604n) obj, iIntValue);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PhoneNumberFieldPreview$lambda$5(int i10, InterfaceC25604n interfaceC25604n, int i11) {
        PhoneNumberFieldPreview(interfaceC25604n, C13017o.m16738m(i10 | 1));
        return Unit.f64582a;
    }
}
