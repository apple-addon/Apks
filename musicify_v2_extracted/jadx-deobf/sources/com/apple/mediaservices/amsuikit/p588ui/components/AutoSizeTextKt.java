package com.apple.mediaservices.amsuikit.p588ui.components;

import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.apple.mediaservices.amsuikit.p588ui.theme.AMSUIKitThemeKt;
import com.apple.mediaservices.amsuikit.p588ui.theme.AMSUIKitTypographyKt;
import com.google.android.exoplayer2.C16311C;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.exoplayer2.util.MimeTypes;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p151H0.C1853i;
import p214K1.C3076h;
import p294O0.InterfaceC4280i;
import p377S.C5632u;
import p377S.InterfaceC5635v;
import p438V0.C7017y;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p920w0.C23995S5;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;
import p985z1.C25661T;
import p985z1.C25662U;
import p985z1.C25665X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u00002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\u001aO\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\r\u001a\u00020\fH\u0001¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u000f\u0010\u0012\u001a\u00020\u000eH\u0003¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m26487d2 = {"", MimeTypes.BASE_TYPE_TEXT, "Lz1/X;", "baseStyle", "", "fontScale", "", "linesBeforeScaling", "LO0/i;", "modifier", "LK1/h;", TtmlNode.ATTR_TTS_TEXT_ALIGN, "LV0/y;", TtmlNode.ATTR_TTS_COLOR, "", "AutoSizeText-Xh_q3k0", "(Ljava/lang/String;Lz1/X;FILO0/i;LK1/h;JLz0/n;II)V", "AutoSizeText", "AutoSizeTextPreview", "(Lz0/n;I)V", "AMSUIKit_release"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class AutoSizeTextKt {
    /* JADX WARN: Code duplicated, block: B:36:0x0066  */
    /* JADX WARN: Code duplicated, block: B:38:0x006b  */
    /* JADX WARN: Code duplicated, block: B:40:0x006f  */
    /* JADX WARN: Code duplicated, block: B:42:0x0077  */
    /* JADX WARN: Code duplicated, block: B:43:0x007a  */
    /* JADX WARN: Code duplicated, block: B:47:0x0081  */
    /* JADX WARN: Code duplicated, block: B:49:0x0086  */
    /* JADX WARN: Code duplicated, block: B:51:0x008a  */
    /* JADX WARN: Code duplicated, block: B:53:0x0092  */
    /* JADX WARN: Code duplicated, block: B:54:0x0095  */
    /* JADX WARN: Code duplicated, block: B:58:0x009e  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:69:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:72:0x00be  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:76:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:77:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:81:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:86:0x00e8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:87:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:88:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:90:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:92:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:93:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:97:0x011d  */
    /* JADX WARN: Code duplicated, block: B:99:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: AutoSizeText-Xh_q3k0, reason: not valid java name */
    public static final void m32724AutoSizeTextXh_q3k0(final String text, final C25665X baseStyle, final float f10, final int i10, InterfaceC4280i interfaceC4280i, C3076h c3076h, long j10, InterfaceC25604n interfaceC25604n, final int i11, final int i12) {
        int i13;
        final float f11;
        final int i14;
        int i15;
        int i16;
        InterfaceC4280i interfaceC4280i2;
        int i17;
        int i18;
        final C3076h c3076h2;
        int i19;
        int i20;
        long j11;
        int i21;
        int i22;
        final InterfaceC4280i interfaceC4280i3;
        final long j12;
        C25613q c25613q;
        final InterfaceC4280i interfaceC4280i4;
        final C3076h c3076h3;
        final long j13;
        C25550S0 c25550s0M31919a0;
        C19981l.m26525g(text, "text");
        C19981l.m26525g(baseStyle, "baseStyle");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1727057986);
        if ((i12 & 1) != 0) {
            i13 = i11 | 6;
        } else if ((i11 & 6) == 0) {
            i13 = (c25613qMo31819i.mo31809O(text) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        if ((i12 & 2) != 0) {
            i13 |= 48;
        } else if ((i11 & 48) == 0) {
            i13 |= c25613qMo31819i.mo31809O(baseStyle) ? 32 : 16;
        }
        if ((i12 & 4) == 0) {
            if ((i11 & C13449BR.showDescription) == 0) {
                f11 = f10;
                i13 |= c25613qMo31819i.mo31814d(f11) ? 256 : 128;
            }
            if ((i12 & 8) != 0) {
                if ((i11 & 3072) == 0) {
                    i14 = i10;
                    if (c25613qMo31819i.mo31815e(i14)) {
                        i15 = C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                    } else {
                        i15 = 1024;
                    }
                    i13 |= i15;
                }
                i16 = i12 & 16;
                if (i16 != 0) {
                    if ((i11 & 24576) == 0) {
                        interfaceC4280i2 = interfaceC4280i;
                        if (c25613qMo31819i.mo31809O(interfaceC4280i2)) {
                            i17 = C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                        } else {
                            i17 = C16311C.ROLE_FLAG_EASY_TO_READ;
                        }
                        i13 |= i17;
                    }
                    i18 = i12 & 32;
                    if (i18 != 0) {
                        if ((196608 & i11) == 0) {
                            c3076h2 = c3076h;
                            if (c25613qMo31819i.mo31809O(c3076h2)) {
                                i19 = 131072;
                            } else {
                                i19 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
                            }
                            i13 |= i19;
                        }
                        i20 = i12 & 64;
                        if (i20 != 0) {
                            if ((1572864 & i11) == 0) {
                                j11 = j10;
                                if (c25613qMo31819i.mo31816f(j11)) {
                                    i21 = 1048576;
                                } else {
                                    i21 = 524288;
                                }
                                i13 |= i21;
                            }
                            i22 = i13;
                            if ((599187 & i22) == 599186 || !c25613qMo31819i.mo31820j()) {
                                if (i16 != 0) {
                                    interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                                } else {
                                    interfaceC4280i3 = interfaceC4280i2;
                                }
                                if (i18 != 0) {
                                    c3076h2 = null;
                                }
                                if (i20 != 0) {
                                    j12 = C7017y.f23612i;
                                } else {
                                    j12 = j11;
                                }
                                j11 = j12;
                                InterfaceC4280i interfaceC4280i5 = interfaceC4280i3;
                                c25613q = c25613qMo31819i;
                                C5632u.m8234a(interfaceC4280i5, null, C1853i.m3073c(2129364244, true, new InterfaceC21238q<InterfaceC5635v, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                                    @Override // p803oi.InterfaceC21238q
                                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC5635v interfaceC5635v, InterfaceC25604n interfaceC25604n2, Integer num) {
                                        invoke(interfaceC5635v, interfaceC25604n2, num.intValue());
                                        return Unit.f64582a;
                                    }

                                    public final void invoke(InterfaceC5635v BoxWithConstraints, InterfaceC25604n interfaceC25604n2, int i23) {
                                        int i24;
                                        C19981l.m26525g(BoxWithConstraints, "$this$BoxWithConstraints");
                                        if ((i23 & 6) == 0) {
                                            i24 = i23 | (interfaceC25604n2.mo31809O(BoxWithConstraints) ? 4 : 2);
                                        } else {
                                            i24 = i23;
                                        }
                                        if ((i24 & 19) == 18 && interfaceC25604n2.mo31820j()) {
                                            interfaceC25604n2.mo31803I();
                                            return;
                                        }
                                        C25661T c25661tM31983a = C25662U.m31983a(interfaceC25604n2);
                                        interfaceC25604n2.mo31810P(-1224400529);
                                        boolean zMo31809O = interfaceC25604n2.mo31809O(text) | interfaceC25604n2.mo31809O(baseStyle) | interfaceC25604n2.mo31814d(f11) | interfaceC25604n2.mo31815e(i14) | interfaceC25604n2.mo31809O(interfaceC4280i3);
                                        String str = text;
                                        C25665X c25665xScale = baseStyle;
                                        int i25 = i14;
                                        float f12 = f11;
                                        Object objMo31795A = interfaceC25604n2.mo31795A();
                                        if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                                            if (C25661T.m31981a(c25661tM31983a, str, c25665xScale, 0, BoxWithConstraints.mo8235c(), 988).f88232b.f88320f > i25) {
                                                c25665xScale = AMSUIKitTypographyKt.scale(c25665xScale, f12);
                                            }
                                            interfaceC25604n2.mo31830t(c25665xScale);
                                            objMo31795A = c25665xScale;
                                        }
                                        interfaceC25604n2.mo31804J();
                                        C23995S5.m30325b(text, interfaceC4280i3, j12, 0L, null, null, null, 0L, null, c3076h2, 0L, 0, false, 0, 0, null, (C25665X) objMo31795A, interfaceC25604n2, 0, 0, 130040);
                                    }
                                }, c25613qMo31819i), c25613q, ((i22 >> 12) & 14) | 3072, 6);
                                interfaceC4280i4 = interfaceC4280i5;
                            } else {
                                c25613qMo31819i.mo31803I();
                                interfaceC4280i4 = interfaceC4280i2;
                                c25613q = c25613qMo31819i;
                            }
                            c3076h3 = c3076h2;
                            j13 = j11;
                            c25550s0M31919a0 = c25613q.m31919a0();
                            if (c25550s0M31919a0 != null) {
                                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.ui.components.o
                                    @Override // p803oi.InterfaceC21237p
                                    public final Object invoke(Object obj, Object obj2) {
                                        int iIntValue = ((Integer) obj2).intValue();
                                        String str = text;
                                        C25665X c25665x = baseStyle;
                                        int i23 = i11;
                                        int i24 = i12;
                                        return AutoSizeTextKt.AutoSizeText_Xh_q3k0$lambda$0(str, c25665x, f10, i10, interfaceC4280i4, c3076h3, j13, i23, i24, (InterfaceC25604n) obj, iIntValue);
                                    }
                                };
                            }
                        }
                        i13 |= 1572864;
                        j11 = j10;
                        i22 = i13;
                        if ((599187 & i22) == 599186) {
                            if (i16 != 0) {
                                interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                            } else {
                                interfaceC4280i3 = interfaceC4280i2;
                            }
                            if (i18 != 0) {
                                c3076h2 = null;
                            }
                            if (i20 != 0) {
                                j12 = C7017y.f23612i;
                            } else {
                                j12 = j11;
                            }
                            j11 = j12;
                            InterfaceC4280i interfaceC4280i6 = interfaceC4280i3;
                            c25613q = c25613qMo31819i;
                            C5632u.m8234a(interfaceC4280i6, null, C1853i.m3073c(2129364244, true, new InterfaceC21238q<InterfaceC5635v, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                                @Override // p803oi.InterfaceC21238q
                                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC5635v interfaceC5635v, InterfaceC25604n interfaceC25604n2, Integer num) {
                                    invoke(interfaceC5635v, interfaceC25604n2, num.intValue());
                                    return Unit.f64582a;
                                }

                                public final void invoke(InterfaceC5635v BoxWithConstraints, InterfaceC25604n interfaceC25604n2, int i23) {
                                    int i24;
                                    C19981l.m26525g(BoxWithConstraints, "$this$BoxWithConstraints");
                                    if ((i23 & 6) == 0) {
                                        i24 = i23 | (interfaceC25604n2.mo31809O(BoxWithConstraints) ? 4 : 2);
                                    } else {
                                        i24 = i23;
                                    }
                                    if ((i24 & 19) == 18 && interfaceC25604n2.mo31820j()) {
                                        interfaceC25604n2.mo31803I();
                                        return;
                                    }
                                    C25661T c25661tM31983a = C25662U.m31983a(interfaceC25604n2);
                                    interfaceC25604n2.mo31810P(-1224400529);
                                    boolean zMo31809O = interfaceC25604n2.mo31809O(text) | interfaceC25604n2.mo31809O(baseStyle) | interfaceC25604n2.mo31814d(f11) | interfaceC25604n2.mo31815e(i14) | interfaceC25604n2.mo31809O(interfaceC4280i3);
                                    String str = text;
                                    C25665X c25665xScale = baseStyle;
                                    int i25 = i14;
                                    float f12 = f11;
                                    Object objMo31795A = interfaceC25604n2.mo31795A();
                                    if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                                        if (C25661T.m31981a(c25661tM31983a, str, c25665xScale, 0, BoxWithConstraints.mo8235c(), 988).f88232b.f88320f > i25) {
                                            c25665xScale = AMSUIKitTypographyKt.scale(c25665xScale, f12);
                                        }
                                        interfaceC25604n2.mo31830t(c25665xScale);
                                        objMo31795A = c25665xScale;
                                    }
                                    interfaceC25604n2.mo31804J();
                                    C23995S5.m30325b(text, interfaceC4280i3, j12, 0L, null, null, null, 0L, null, c3076h2, 0L, 0, false, 0, 0, null, (C25665X) objMo31795A, interfaceC25604n2, 0, 0, 130040);
                                }
                            }, c25613qMo31819i), c25613q, ((i22 >> 12) & 14) | 3072, 6);
                            interfaceC4280i4 = interfaceC4280i6;
                        } else {
                            if (i16 != 0) {
                                interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                            } else {
                                interfaceC4280i3 = interfaceC4280i2;
                            }
                            if (i18 != 0) {
                                c3076h2 = null;
                            }
                            if (i20 != 0) {
                                j12 = C7017y.f23612i;
                            } else {
                                j12 = j11;
                            }
                            j11 = j12;
                            InterfaceC4280i interfaceC4280i7 = interfaceC4280i3;
                            c25613q = c25613qMo31819i;
                            C5632u.m8234a(interfaceC4280i7, null, C1853i.m3073c(2129364244, true, new InterfaceC21238q<InterfaceC5635v, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                                @Override // p803oi.InterfaceC21238q
                                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC5635v interfaceC5635v, InterfaceC25604n interfaceC25604n2, Integer num) {
                                    invoke(interfaceC5635v, interfaceC25604n2, num.intValue());
                                    return Unit.f64582a;
                                }

                                public final void invoke(InterfaceC5635v BoxWithConstraints, InterfaceC25604n interfaceC25604n2, int i23) {
                                    int i24;
                                    C19981l.m26525g(BoxWithConstraints, "$this$BoxWithConstraints");
                                    if ((i23 & 6) == 0) {
                                        i24 = i23 | (interfaceC25604n2.mo31809O(BoxWithConstraints) ? 4 : 2);
                                    } else {
                                        i24 = i23;
                                    }
                                    if ((i24 & 19) == 18 && interfaceC25604n2.mo31820j()) {
                                        interfaceC25604n2.mo31803I();
                                        return;
                                    }
                                    C25661T c25661tM31983a = C25662U.m31983a(interfaceC25604n2);
                                    interfaceC25604n2.mo31810P(-1224400529);
                                    boolean zMo31809O = interfaceC25604n2.mo31809O(text) | interfaceC25604n2.mo31809O(baseStyle) | interfaceC25604n2.mo31814d(f11) | interfaceC25604n2.mo31815e(i14) | interfaceC25604n2.mo31809O(interfaceC4280i3);
                                    String str = text;
                                    C25665X c25665xScale = baseStyle;
                                    int i25 = i14;
                                    float f12 = f11;
                                    Object objMo31795A = interfaceC25604n2.mo31795A();
                                    if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                                        if (C25661T.m31981a(c25661tM31983a, str, c25665xScale, 0, BoxWithConstraints.mo8235c(), 988).f88232b.f88320f > i25) {
                                            c25665xScale = AMSUIKitTypographyKt.scale(c25665xScale, f12);
                                        }
                                        interfaceC25604n2.mo31830t(c25665xScale);
                                        objMo31795A = c25665xScale;
                                    }
                                    interfaceC25604n2.mo31804J();
                                    C23995S5.m30325b(text, interfaceC4280i3, j12, 0L, null, null, null, 0L, null, c3076h2, 0L, 0, false, 0, 0, null, (C25665X) objMo31795A, interfaceC25604n2, 0, 0, 130040);
                                }
                            }, c25613qMo31819i), c25613q, ((i22 >> 12) & 14) | 3072, 6);
                            interfaceC4280i4 = interfaceC4280i7;
                        }
                        c3076h3 = c3076h2;
                        j13 = j11;
                        c25550s0M31919a0 = c25613q.m31919a0();
                        if (c25550s0M31919a0 != null) {
                            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.ui.components.o
                                @Override // p803oi.InterfaceC21237p
                                public final Object invoke(Object obj, Object obj2) {
                                    int iIntValue = ((Integer) obj2).intValue();
                                    String str = text;
                                    C25665X c25665x = baseStyle;
                                    int i23 = i11;
                                    int i24 = i12;
                                    return AutoSizeTextKt.AutoSizeText_Xh_q3k0$lambda$0(str, c25665x, f10, i10, interfaceC4280i4, c3076h3, j13, i23, i24, (InterfaceC25604n) obj, iIntValue);
                                }
                            };
                        }
                    }
                    i13 |= 196608;
                    c3076h2 = c3076h;
                    i20 = i12 & 64;
                    if (i20 != 0) {
                        if ((1572864 & i11) == 0) {
                            j11 = j10;
                            if (c25613qMo31819i.mo31816f(j11)) {
                                i21 = 1048576;
                            } else {
                                i21 = 524288;
                            }
                            i13 |= i21;
                        }
                        i22 = i13;
                        if ((599187 & i22) == 599186) {
                            if (i16 != 0) {
                                interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                            } else {
                                interfaceC4280i3 = interfaceC4280i2;
                            }
                            if (i18 != 0) {
                                c3076h2 = null;
                            }
                            if (i20 != 0) {
                                j12 = C7017y.f23612i;
                            } else {
                                j12 = j11;
                            }
                            j11 = j12;
                            InterfaceC4280i interfaceC4280i8 = interfaceC4280i3;
                            c25613q = c25613qMo31819i;
                            C5632u.m8234a(interfaceC4280i8, null, C1853i.m3073c(2129364244, true, new InterfaceC21238q<InterfaceC5635v, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                                @Override // p803oi.InterfaceC21238q
                                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC5635v interfaceC5635v, InterfaceC25604n interfaceC25604n2, Integer num) {
                                    invoke(interfaceC5635v, interfaceC25604n2, num.intValue());
                                    return Unit.f64582a;
                                }

                                public final void invoke(InterfaceC5635v BoxWithConstraints, InterfaceC25604n interfaceC25604n2, int i23) {
                                    int i24;
                                    C19981l.m26525g(BoxWithConstraints, "$this$BoxWithConstraints");
                                    if ((i23 & 6) == 0) {
                                        i24 = i23 | (interfaceC25604n2.mo31809O(BoxWithConstraints) ? 4 : 2);
                                    } else {
                                        i24 = i23;
                                    }
                                    if ((i24 & 19) == 18 && interfaceC25604n2.mo31820j()) {
                                        interfaceC25604n2.mo31803I();
                                        return;
                                    }
                                    C25661T c25661tM31983a = C25662U.m31983a(interfaceC25604n2);
                                    interfaceC25604n2.mo31810P(-1224400529);
                                    boolean zMo31809O = interfaceC25604n2.mo31809O(text) | interfaceC25604n2.mo31809O(baseStyle) | interfaceC25604n2.mo31814d(f11) | interfaceC25604n2.mo31815e(i14) | interfaceC25604n2.mo31809O(interfaceC4280i3);
                                    String str = text;
                                    C25665X c25665xScale = baseStyle;
                                    int i25 = i14;
                                    float f12 = f11;
                                    Object objMo31795A = interfaceC25604n2.mo31795A();
                                    if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                                        if (C25661T.m31981a(c25661tM31983a, str, c25665xScale, 0, BoxWithConstraints.mo8235c(), 988).f88232b.f88320f > i25) {
                                            c25665xScale = AMSUIKitTypographyKt.scale(c25665xScale, f12);
                                        }
                                        interfaceC25604n2.mo31830t(c25665xScale);
                                        objMo31795A = c25665xScale;
                                    }
                                    interfaceC25604n2.mo31804J();
                                    C23995S5.m30325b(text, interfaceC4280i3, j12, 0L, null, null, null, 0L, null, c3076h2, 0L, 0, false, 0, 0, null, (C25665X) objMo31795A, interfaceC25604n2, 0, 0, 130040);
                                }
                            }, c25613qMo31819i), c25613q, ((i22 >> 12) & 14) | 3072, 6);
                            interfaceC4280i4 = interfaceC4280i8;
                        } else {
                            if (i16 != 0) {
                                interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                            } else {
                                interfaceC4280i3 = interfaceC4280i2;
                            }
                            if (i18 != 0) {
                                c3076h2 = null;
                            }
                            if (i20 != 0) {
                                j12 = C7017y.f23612i;
                            } else {
                                j12 = j11;
                            }
                            j11 = j12;
                            InterfaceC4280i interfaceC4280i9 = interfaceC4280i3;
                            c25613q = c25613qMo31819i;
                            C5632u.m8234a(interfaceC4280i9, null, C1853i.m3073c(2129364244, true, new InterfaceC21238q<InterfaceC5635v, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                                @Override // p803oi.InterfaceC21238q
                                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC5635v interfaceC5635v, InterfaceC25604n interfaceC25604n2, Integer num) {
                                    invoke(interfaceC5635v, interfaceC25604n2, num.intValue());
                                    return Unit.f64582a;
                                }

                                public final void invoke(InterfaceC5635v BoxWithConstraints, InterfaceC25604n interfaceC25604n2, int i23) {
                                    int i24;
                                    C19981l.m26525g(BoxWithConstraints, "$this$BoxWithConstraints");
                                    if ((i23 & 6) == 0) {
                                        i24 = i23 | (interfaceC25604n2.mo31809O(BoxWithConstraints) ? 4 : 2);
                                    } else {
                                        i24 = i23;
                                    }
                                    if ((i24 & 19) == 18 && interfaceC25604n2.mo31820j()) {
                                        interfaceC25604n2.mo31803I();
                                        return;
                                    }
                                    C25661T c25661tM31983a = C25662U.m31983a(interfaceC25604n2);
                                    interfaceC25604n2.mo31810P(-1224400529);
                                    boolean zMo31809O = interfaceC25604n2.mo31809O(text) | interfaceC25604n2.mo31809O(baseStyle) | interfaceC25604n2.mo31814d(f11) | interfaceC25604n2.mo31815e(i14) | interfaceC25604n2.mo31809O(interfaceC4280i3);
                                    String str = text;
                                    C25665X c25665xScale = baseStyle;
                                    int i25 = i14;
                                    float f12 = f11;
                                    Object objMo31795A = interfaceC25604n2.mo31795A();
                                    if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                                        if (C25661T.m31981a(c25661tM31983a, str, c25665xScale, 0, BoxWithConstraints.mo8235c(), 988).f88232b.f88320f > i25) {
                                            c25665xScale = AMSUIKitTypographyKt.scale(c25665xScale, f12);
                                        }
                                        interfaceC25604n2.mo31830t(c25665xScale);
                                        objMo31795A = c25665xScale;
                                    }
                                    interfaceC25604n2.mo31804J();
                                    C23995S5.m30325b(text, interfaceC4280i3, j12, 0L, null, null, null, 0L, null, c3076h2, 0L, 0, false, 0, 0, null, (C25665X) objMo31795A, interfaceC25604n2, 0, 0, 130040);
                                }
                            }, c25613qMo31819i), c25613q, ((i22 >> 12) & 14) | 3072, 6);
                            interfaceC4280i4 = interfaceC4280i9;
                        }
                        c3076h3 = c3076h2;
                        j13 = j11;
                        c25550s0M31919a0 = c25613q.m31919a0();
                        if (c25550s0M31919a0 != null) {
                            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.ui.components.o
                                @Override // p803oi.InterfaceC21237p
                                public final Object invoke(Object obj, Object obj2) {
                                    int iIntValue = ((Integer) obj2).intValue();
                                    String str = text;
                                    C25665X c25665x = baseStyle;
                                    int i23 = i11;
                                    int i24 = i12;
                                    return AutoSizeTextKt.AutoSizeText_Xh_q3k0$lambda$0(str, c25665x, f10, i10, interfaceC4280i4, c3076h3, j13, i23, i24, (InterfaceC25604n) obj, iIntValue);
                                }
                            };
                        }
                    }
                    i13 |= 1572864;
                    j11 = j10;
                    i22 = i13;
                    if ((599187 & i22) == 599186) {
                        if (i16 != 0) {
                            interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                        } else {
                            interfaceC4280i3 = interfaceC4280i2;
                        }
                        if (i18 != 0) {
                            c3076h2 = null;
                        }
                        if (i20 != 0) {
                            j12 = C7017y.f23612i;
                        } else {
                            j12 = j11;
                        }
                        j11 = j12;
                        InterfaceC4280i interfaceC4280i10 = interfaceC4280i3;
                        c25613q = c25613qMo31819i;
                        C5632u.m8234a(interfaceC4280i10, null, C1853i.m3073c(2129364244, true, new InterfaceC21238q<InterfaceC5635v, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                            @Override // p803oi.InterfaceC21238q
                            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC5635v interfaceC5635v, InterfaceC25604n interfaceC25604n2, Integer num) {
                                invoke(interfaceC5635v, interfaceC25604n2, num.intValue());
                                return Unit.f64582a;
                            }

                            public final void invoke(InterfaceC5635v BoxWithConstraints, InterfaceC25604n interfaceC25604n2, int i23) {
                                int i24;
                                C19981l.m26525g(BoxWithConstraints, "$this$BoxWithConstraints");
                                if ((i23 & 6) == 0) {
                                    i24 = i23 | (interfaceC25604n2.mo31809O(BoxWithConstraints) ? 4 : 2);
                                } else {
                                    i24 = i23;
                                }
                                if ((i24 & 19) == 18 && interfaceC25604n2.mo31820j()) {
                                    interfaceC25604n2.mo31803I();
                                    return;
                                }
                                C25661T c25661tM31983a = C25662U.m31983a(interfaceC25604n2);
                                interfaceC25604n2.mo31810P(-1224400529);
                                boolean zMo31809O = interfaceC25604n2.mo31809O(text) | interfaceC25604n2.mo31809O(baseStyle) | interfaceC25604n2.mo31814d(f11) | interfaceC25604n2.mo31815e(i14) | interfaceC25604n2.mo31809O(interfaceC4280i3);
                                String str = text;
                                C25665X c25665xScale = baseStyle;
                                int i25 = i14;
                                float f12 = f11;
                                Object objMo31795A = interfaceC25604n2.mo31795A();
                                if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                                    if (C25661T.m31981a(c25661tM31983a, str, c25665xScale, 0, BoxWithConstraints.mo8235c(), 988).f88232b.f88320f > i25) {
                                        c25665xScale = AMSUIKitTypographyKt.scale(c25665xScale, f12);
                                    }
                                    interfaceC25604n2.mo31830t(c25665xScale);
                                    objMo31795A = c25665xScale;
                                }
                                interfaceC25604n2.mo31804J();
                                C23995S5.m30325b(text, interfaceC4280i3, j12, 0L, null, null, null, 0L, null, c3076h2, 0L, 0, false, 0, 0, null, (C25665X) objMo31795A, interfaceC25604n2, 0, 0, 130040);
                            }
                        }, c25613qMo31819i), c25613q, ((i22 >> 12) & 14) | 3072, 6);
                        interfaceC4280i4 = interfaceC4280i10;
                    } else {
                        if (i16 != 0) {
                            interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                        } else {
                            interfaceC4280i3 = interfaceC4280i2;
                        }
                        if (i18 != 0) {
                            c3076h2 = null;
                        }
                        if (i20 != 0) {
                            j12 = C7017y.f23612i;
                        } else {
                            j12 = j11;
                        }
                        j11 = j12;
                        InterfaceC4280i interfaceC4280i11 = interfaceC4280i3;
                        c25613q = c25613qMo31819i;
                        C5632u.m8234a(interfaceC4280i11, null, C1853i.m3073c(2129364244, true, new InterfaceC21238q<InterfaceC5635v, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                            @Override // p803oi.InterfaceC21238q
                            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC5635v interfaceC5635v, InterfaceC25604n interfaceC25604n2, Integer num) {
                                invoke(interfaceC5635v, interfaceC25604n2, num.intValue());
                                return Unit.f64582a;
                            }

                            public final void invoke(InterfaceC5635v BoxWithConstraints, InterfaceC25604n interfaceC25604n2, int i23) {
                                int i24;
                                C19981l.m26525g(BoxWithConstraints, "$this$BoxWithConstraints");
                                if ((i23 & 6) == 0) {
                                    i24 = i23 | (interfaceC25604n2.mo31809O(BoxWithConstraints) ? 4 : 2);
                                } else {
                                    i24 = i23;
                                }
                                if ((i24 & 19) == 18 && interfaceC25604n2.mo31820j()) {
                                    interfaceC25604n2.mo31803I();
                                    return;
                                }
                                C25661T c25661tM31983a = C25662U.m31983a(interfaceC25604n2);
                                interfaceC25604n2.mo31810P(-1224400529);
                                boolean zMo31809O = interfaceC25604n2.mo31809O(text) | interfaceC25604n2.mo31809O(baseStyle) | interfaceC25604n2.mo31814d(f11) | interfaceC25604n2.mo31815e(i14) | interfaceC25604n2.mo31809O(interfaceC4280i3);
                                String str = text;
                                C25665X c25665xScale = baseStyle;
                                int i25 = i14;
                                float f12 = f11;
                                Object objMo31795A = interfaceC25604n2.mo31795A();
                                if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                                    if (C25661T.m31981a(c25661tM31983a, str, c25665xScale, 0, BoxWithConstraints.mo8235c(), 988).f88232b.f88320f > i25) {
                                        c25665xScale = AMSUIKitTypographyKt.scale(c25665xScale, f12);
                                    }
                                    interfaceC25604n2.mo31830t(c25665xScale);
                                    objMo31795A = c25665xScale;
                                }
                                interfaceC25604n2.mo31804J();
                                C23995S5.m30325b(text, interfaceC4280i3, j12, 0L, null, null, null, 0L, null, c3076h2, 0L, 0, false, 0, 0, null, (C25665X) objMo31795A, interfaceC25604n2, 0, 0, 130040);
                            }
                        }, c25613qMo31819i), c25613q, ((i22 >> 12) & 14) | 3072, 6);
                        interfaceC4280i4 = interfaceC4280i11;
                    }
                    c3076h3 = c3076h2;
                    j13 = j11;
                    c25550s0M31919a0 = c25613q.m31919a0();
                    if (c25550s0M31919a0 != null) {
                        c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.ui.components.o
                            @Override // p803oi.InterfaceC21237p
                            public final Object invoke(Object obj, Object obj2) {
                                int iIntValue = ((Integer) obj2).intValue();
                                String str = text;
                                C25665X c25665x = baseStyle;
                                int i23 = i11;
                                int i24 = i12;
                                return AutoSizeTextKt.AutoSizeText_Xh_q3k0$lambda$0(str, c25665x, f10, i10, interfaceC4280i4, c3076h3, j13, i23, i24, (InterfaceC25604n) obj, iIntValue);
                            }
                        };
                    }
                }
                i13 |= 24576;
                interfaceC4280i2 = interfaceC4280i;
                i18 = i12 & 32;
                if (i18 != 0) {
                    if ((196608 & i11) == 0) {
                        c3076h2 = c3076h;
                        if (c25613qMo31819i.mo31809O(c3076h2)) {
                            i19 = 131072;
                        } else {
                            i19 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
                        }
                        i13 |= i19;
                    }
                    i20 = i12 & 64;
                    if (i20 != 0) {
                        if ((1572864 & i11) == 0) {
                            j11 = j10;
                            if (c25613qMo31819i.mo31816f(j11)) {
                                i21 = 1048576;
                            } else {
                                i21 = 524288;
                            }
                            i13 |= i21;
                        }
                        i22 = i13;
                        if ((599187 & i22) == 599186) {
                            if (i16 != 0) {
                                interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                            } else {
                                interfaceC4280i3 = interfaceC4280i2;
                            }
                            if (i18 != 0) {
                                c3076h2 = null;
                            }
                            if (i20 != 0) {
                                j12 = C7017y.f23612i;
                            } else {
                                j12 = j11;
                            }
                            j11 = j12;
                            InterfaceC4280i interfaceC4280i12 = interfaceC4280i3;
                            c25613q = c25613qMo31819i;
                            C5632u.m8234a(interfaceC4280i12, null, C1853i.m3073c(2129364244, true, new InterfaceC21238q<InterfaceC5635v, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                                @Override // p803oi.InterfaceC21238q
                                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC5635v interfaceC5635v, InterfaceC25604n interfaceC25604n2, Integer num) {
                                    invoke(interfaceC5635v, interfaceC25604n2, num.intValue());
                                    return Unit.f64582a;
                                }

                                public final void invoke(InterfaceC5635v BoxWithConstraints, InterfaceC25604n interfaceC25604n2, int i23) {
                                    int i24;
                                    C19981l.m26525g(BoxWithConstraints, "$this$BoxWithConstraints");
                                    if ((i23 & 6) == 0) {
                                        i24 = i23 | (interfaceC25604n2.mo31809O(BoxWithConstraints) ? 4 : 2);
                                    } else {
                                        i24 = i23;
                                    }
                                    if ((i24 & 19) == 18 && interfaceC25604n2.mo31820j()) {
                                        interfaceC25604n2.mo31803I();
                                        return;
                                    }
                                    C25661T c25661tM31983a = C25662U.m31983a(interfaceC25604n2);
                                    interfaceC25604n2.mo31810P(-1224400529);
                                    boolean zMo31809O = interfaceC25604n2.mo31809O(text) | interfaceC25604n2.mo31809O(baseStyle) | interfaceC25604n2.mo31814d(f11) | interfaceC25604n2.mo31815e(i14) | interfaceC25604n2.mo31809O(interfaceC4280i3);
                                    String str = text;
                                    C25665X c25665xScale = baseStyle;
                                    int i25 = i14;
                                    float f12 = f11;
                                    Object objMo31795A = interfaceC25604n2.mo31795A();
                                    if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                                        if (C25661T.m31981a(c25661tM31983a, str, c25665xScale, 0, BoxWithConstraints.mo8235c(), 988).f88232b.f88320f > i25) {
                                            c25665xScale = AMSUIKitTypographyKt.scale(c25665xScale, f12);
                                        }
                                        interfaceC25604n2.mo31830t(c25665xScale);
                                        objMo31795A = c25665xScale;
                                    }
                                    interfaceC25604n2.mo31804J();
                                    C23995S5.m30325b(text, interfaceC4280i3, j12, 0L, null, null, null, 0L, null, c3076h2, 0L, 0, false, 0, 0, null, (C25665X) objMo31795A, interfaceC25604n2, 0, 0, 130040);
                                }
                            }, c25613qMo31819i), c25613q, ((i22 >> 12) & 14) | 3072, 6);
                            interfaceC4280i4 = interfaceC4280i12;
                        } else {
                            if (i16 != 0) {
                                interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                            } else {
                                interfaceC4280i3 = interfaceC4280i2;
                            }
                            if (i18 != 0) {
                                c3076h2 = null;
                            }
                            if (i20 != 0) {
                                j12 = C7017y.f23612i;
                            } else {
                                j12 = j11;
                            }
                            j11 = j12;
                            InterfaceC4280i interfaceC4280i13 = interfaceC4280i3;
                            c25613q = c25613qMo31819i;
                            C5632u.m8234a(interfaceC4280i13, null, C1853i.m3073c(2129364244, true, new InterfaceC21238q<InterfaceC5635v, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                                @Override // p803oi.InterfaceC21238q
                                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC5635v interfaceC5635v, InterfaceC25604n interfaceC25604n2, Integer num) {
                                    invoke(interfaceC5635v, interfaceC25604n2, num.intValue());
                                    return Unit.f64582a;
                                }

                                public final void invoke(InterfaceC5635v BoxWithConstraints, InterfaceC25604n interfaceC25604n2, int i23) {
                                    int i24;
                                    C19981l.m26525g(BoxWithConstraints, "$this$BoxWithConstraints");
                                    if ((i23 & 6) == 0) {
                                        i24 = i23 | (interfaceC25604n2.mo31809O(BoxWithConstraints) ? 4 : 2);
                                    } else {
                                        i24 = i23;
                                    }
                                    if ((i24 & 19) == 18 && interfaceC25604n2.mo31820j()) {
                                        interfaceC25604n2.mo31803I();
                                        return;
                                    }
                                    C25661T c25661tM31983a = C25662U.m31983a(interfaceC25604n2);
                                    interfaceC25604n2.mo31810P(-1224400529);
                                    boolean zMo31809O = interfaceC25604n2.mo31809O(text) | interfaceC25604n2.mo31809O(baseStyle) | interfaceC25604n2.mo31814d(f11) | interfaceC25604n2.mo31815e(i14) | interfaceC25604n2.mo31809O(interfaceC4280i3);
                                    String str = text;
                                    C25665X c25665xScale = baseStyle;
                                    int i25 = i14;
                                    float f12 = f11;
                                    Object objMo31795A = interfaceC25604n2.mo31795A();
                                    if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                                        if (C25661T.m31981a(c25661tM31983a, str, c25665xScale, 0, BoxWithConstraints.mo8235c(), 988).f88232b.f88320f > i25) {
                                            c25665xScale = AMSUIKitTypographyKt.scale(c25665xScale, f12);
                                        }
                                        interfaceC25604n2.mo31830t(c25665xScale);
                                        objMo31795A = c25665xScale;
                                    }
                                    interfaceC25604n2.mo31804J();
                                    C23995S5.m30325b(text, interfaceC4280i3, j12, 0L, null, null, null, 0L, null, c3076h2, 0L, 0, false, 0, 0, null, (C25665X) objMo31795A, interfaceC25604n2, 0, 0, 130040);
                                }
                            }, c25613qMo31819i), c25613q, ((i22 >> 12) & 14) | 3072, 6);
                            interfaceC4280i4 = interfaceC4280i13;
                        }
                        c3076h3 = c3076h2;
                        j13 = j11;
                        c25550s0M31919a0 = c25613q.m31919a0();
                        if (c25550s0M31919a0 != null) {
                            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.ui.components.o
                                @Override // p803oi.InterfaceC21237p
                                public final Object invoke(Object obj, Object obj2) {
                                    int iIntValue = ((Integer) obj2).intValue();
                                    String str = text;
                                    C25665X c25665x = baseStyle;
                                    int i23 = i11;
                                    int i24 = i12;
                                    return AutoSizeTextKt.AutoSizeText_Xh_q3k0$lambda$0(str, c25665x, f10, i10, interfaceC4280i4, c3076h3, j13, i23, i24, (InterfaceC25604n) obj, iIntValue);
                                }
                            };
                        }
                    }
                    i13 |= 1572864;
                    j11 = j10;
                    i22 = i13;
                    if ((599187 & i22) == 599186) {
                        if (i16 != 0) {
                            interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                        } else {
                            interfaceC4280i3 = interfaceC4280i2;
                        }
                        if (i18 != 0) {
                            c3076h2 = null;
                        }
                        if (i20 != 0) {
                            j12 = C7017y.f23612i;
                        } else {
                            j12 = j11;
                        }
                        j11 = j12;
                        InterfaceC4280i interfaceC4280i14 = interfaceC4280i3;
                        c25613q = c25613qMo31819i;
                        C5632u.m8234a(interfaceC4280i14, null, C1853i.m3073c(2129364244, true, new InterfaceC21238q<InterfaceC5635v, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                            @Override // p803oi.InterfaceC21238q
                            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC5635v interfaceC5635v, InterfaceC25604n interfaceC25604n2, Integer num) {
                                invoke(interfaceC5635v, interfaceC25604n2, num.intValue());
                                return Unit.f64582a;
                            }

                            public final void invoke(InterfaceC5635v BoxWithConstraints, InterfaceC25604n interfaceC25604n2, int i23) {
                                int i24;
                                C19981l.m26525g(BoxWithConstraints, "$this$BoxWithConstraints");
                                if ((i23 & 6) == 0) {
                                    i24 = i23 | (interfaceC25604n2.mo31809O(BoxWithConstraints) ? 4 : 2);
                                } else {
                                    i24 = i23;
                                }
                                if ((i24 & 19) == 18 && interfaceC25604n2.mo31820j()) {
                                    interfaceC25604n2.mo31803I();
                                    return;
                                }
                                C25661T c25661tM31983a = C25662U.m31983a(interfaceC25604n2);
                                interfaceC25604n2.mo31810P(-1224400529);
                                boolean zMo31809O = interfaceC25604n2.mo31809O(text) | interfaceC25604n2.mo31809O(baseStyle) | interfaceC25604n2.mo31814d(f11) | interfaceC25604n2.mo31815e(i14) | interfaceC25604n2.mo31809O(interfaceC4280i3);
                                String str = text;
                                C25665X c25665xScale = baseStyle;
                                int i25 = i14;
                                float f12 = f11;
                                Object objMo31795A = interfaceC25604n2.mo31795A();
                                if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                                    if (C25661T.m31981a(c25661tM31983a, str, c25665xScale, 0, BoxWithConstraints.mo8235c(), 988).f88232b.f88320f > i25) {
                                        c25665xScale = AMSUIKitTypographyKt.scale(c25665xScale, f12);
                                    }
                                    interfaceC25604n2.mo31830t(c25665xScale);
                                    objMo31795A = c25665xScale;
                                }
                                interfaceC25604n2.mo31804J();
                                C23995S5.m30325b(text, interfaceC4280i3, j12, 0L, null, null, null, 0L, null, c3076h2, 0L, 0, false, 0, 0, null, (C25665X) objMo31795A, interfaceC25604n2, 0, 0, 130040);
                            }
                        }, c25613qMo31819i), c25613q, ((i22 >> 12) & 14) | 3072, 6);
                        interfaceC4280i4 = interfaceC4280i14;
                    } else {
                        if (i16 != 0) {
                            interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                        } else {
                            interfaceC4280i3 = interfaceC4280i2;
                        }
                        if (i18 != 0) {
                            c3076h2 = null;
                        }
                        if (i20 != 0) {
                            j12 = C7017y.f23612i;
                        } else {
                            j12 = j11;
                        }
                        j11 = j12;
                        InterfaceC4280i interfaceC4280i15 = interfaceC4280i3;
                        c25613q = c25613qMo31819i;
                        C5632u.m8234a(interfaceC4280i15, null, C1853i.m3073c(2129364244, true, new InterfaceC21238q<InterfaceC5635v, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                            @Override // p803oi.InterfaceC21238q
                            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC5635v interfaceC5635v, InterfaceC25604n interfaceC25604n2, Integer num) {
                                invoke(interfaceC5635v, interfaceC25604n2, num.intValue());
                                return Unit.f64582a;
                            }

                            public final void invoke(InterfaceC5635v BoxWithConstraints, InterfaceC25604n interfaceC25604n2, int i23) {
                                int i24;
                                C19981l.m26525g(BoxWithConstraints, "$this$BoxWithConstraints");
                                if ((i23 & 6) == 0) {
                                    i24 = i23 | (interfaceC25604n2.mo31809O(BoxWithConstraints) ? 4 : 2);
                                } else {
                                    i24 = i23;
                                }
                                if ((i24 & 19) == 18 && interfaceC25604n2.mo31820j()) {
                                    interfaceC25604n2.mo31803I();
                                    return;
                                }
                                C25661T c25661tM31983a = C25662U.m31983a(interfaceC25604n2);
                                interfaceC25604n2.mo31810P(-1224400529);
                                boolean zMo31809O = interfaceC25604n2.mo31809O(text) | interfaceC25604n2.mo31809O(baseStyle) | interfaceC25604n2.mo31814d(f11) | interfaceC25604n2.mo31815e(i14) | interfaceC25604n2.mo31809O(interfaceC4280i3);
                                String str = text;
                                C25665X c25665xScale = baseStyle;
                                int i25 = i14;
                                float f12 = f11;
                                Object objMo31795A = interfaceC25604n2.mo31795A();
                                if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                                    if (C25661T.m31981a(c25661tM31983a, str, c25665xScale, 0, BoxWithConstraints.mo8235c(), 988).f88232b.f88320f > i25) {
                                        c25665xScale = AMSUIKitTypographyKt.scale(c25665xScale, f12);
                                    }
                                    interfaceC25604n2.mo31830t(c25665xScale);
                                    objMo31795A = c25665xScale;
                                }
                                interfaceC25604n2.mo31804J();
                                C23995S5.m30325b(text, interfaceC4280i3, j12, 0L, null, null, null, 0L, null, c3076h2, 0L, 0, false, 0, 0, null, (C25665X) objMo31795A, interfaceC25604n2, 0, 0, 130040);
                            }
                        }, c25613qMo31819i), c25613q, ((i22 >> 12) & 14) | 3072, 6);
                        interfaceC4280i4 = interfaceC4280i15;
                    }
                    c3076h3 = c3076h2;
                    j13 = j11;
                    c25550s0M31919a0 = c25613q.m31919a0();
                    if (c25550s0M31919a0 != null) {
                        c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.ui.components.o
                            @Override // p803oi.InterfaceC21237p
                            public final Object invoke(Object obj, Object obj2) {
                                int iIntValue = ((Integer) obj2).intValue();
                                String str = text;
                                C25665X c25665x = baseStyle;
                                int i23 = i11;
                                int i24 = i12;
                                return AutoSizeTextKt.AutoSizeText_Xh_q3k0$lambda$0(str, c25665x, f10, i10, interfaceC4280i4, c3076h3, j13, i23, i24, (InterfaceC25604n) obj, iIntValue);
                            }
                        };
                    }
                }
                i13 |= 196608;
                c3076h2 = c3076h;
                i20 = i12 & 64;
                if (i20 != 0) {
                    if ((1572864 & i11) == 0) {
                        j11 = j10;
                        if (c25613qMo31819i.mo31816f(j11)) {
                            i21 = 1048576;
                        } else {
                            i21 = 524288;
                        }
                        i13 |= i21;
                    }
                    i22 = i13;
                    if ((599187 & i22) == 599186) {
                        if (i16 != 0) {
                            interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                        } else {
                            interfaceC4280i3 = interfaceC4280i2;
                        }
                        if (i18 != 0) {
                            c3076h2 = null;
                        }
                        if (i20 != 0) {
                            j12 = C7017y.f23612i;
                        } else {
                            j12 = j11;
                        }
                        j11 = j12;
                        InterfaceC4280i interfaceC4280i16 = interfaceC4280i3;
                        c25613q = c25613qMo31819i;
                        C5632u.m8234a(interfaceC4280i16, null, C1853i.m3073c(2129364244, true, new InterfaceC21238q<InterfaceC5635v, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                            @Override // p803oi.InterfaceC21238q
                            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC5635v interfaceC5635v, InterfaceC25604n interfaceC25604n2, Integer num) {
                                invoke(interfaceC5635v, interfaceC25604n2, num.intValue());
                                return Unit.f64582a;
                            }

                            public final void invoke(InterfaceC5635v BoxWithConstraints, InterfaceC25604n interfaceC25604n2, int i23) {
                                int i24;
                                C19981l.m26525g(BoxWithConstraints, "$this$BoxWithConstraints");
                                if ((i23 & 6) == 0) {
                                    i24 = i23 | (interfaceC25604n2.mo31809O(BoxWithConstraints) ? 4 : 2);
                                } else {
                                    i24 = i23;
                                }
                                if ((i24 & 19) == 18 && interfaceC25604n2.mo31820j()) {
                                    interfaceC25604n2.mo31803I();
                                    return;
                                }
                                C25661T c25661tM31983a = C25662U.m31983a(interfaceC25604n2);
                                interfaceC25604n2.mo31810P(-1224400529);
                                boolean zMo31809O = interfaceC25604n2.mo31809O(text) | interfaceC25604n2.mo31809O(baseStyle) | interfaceC25604n2.mo31814d(f11) | interfaceC25604n2.mo31815e(i14) | interfaceC25604n2.mo31809O(interfaceC4280i3);
                                String str = text;
                                C25665X c25665xScale = baseStyle;
                                int i25 = i14;
                                float f12 = f11;
                                Object objMo31795A = interfaceC25604n2.mo31795A();
                                if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                                    if (C25661T.m31981a(c25661tM31983a, str, c25665xScale, 0, BoxWithConstraints.mo8235c(), 988).f88232b.f88320f > i25) {
                                        c25665xScale = AMSUIKitTypographyKt.scale(c25665xScale, f12);
                                    }
                                    interfaceC25604n2.mo31830t(c25665xScale);
                                    objMo31795A = c25665xScale;
                                }
                                interfaceC25604n2.mo31804J();
                                C23995S5.m30325b(text, interfaceC4280i3, j12, 0L, null, null, null, 0L, null, c3076h2, 0L, 0, false, 0, 0, null, (C25665X) objMo31795A, interfaceC25604n2, 0, 0, 130040);
                            }
                        }, c25613qMo31819i), c25613q, ((i22 >> 12) & 14) | 3072, 6);
                        interfaceC4280i4 = interfaceC4280i16;
                    } else {
                        if (i16 != 0) {
                            interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                        } else {
                            interfaceC4280i3 = interfaceC4280i2;
                        }
                        if (i18 != 0) {
                            c3076h2 = null;
                        }
                        if (i20 != 0) {
                            j12 = C7017y.f23612i;
                        } else {
                            j12 = j11;
                        }
                        j11 = j12;
                        InterfaceC4280i interfaceC4280i17 = interfaceC4280i3;
                        c25613q = c25613qMo31819i;
                        C5632u.m8234a(interfaceC4280i17, null, C1853i.m3073c(2129364244, true, new InterfaceC21238q<InterfaceC5635v, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                            @Override // p803oi.InterfaceC21238q
                            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC5635v interfaceC5635v, InterfaceC25604n interfaceC25604n2, Integer num) {
                                invoke(interfaceC5635v, interfaceC25604n2, num.intValue());
                                return Unit.f64582a;
                            }

                            public final void invoke(InterfaceC5635v BoxWithConstraints, InterfaceC25604n interfaceC25604n2, int i23) {
                                int i24;
                                C19981l.m26525g(BoxWithConstraints, "$this$BoxWithConstraints");
                                if ((i23 & 6) == 0) {
                                    i24 = i23 | (interfaceC25604n2.mo31809O(BoxWithConstraints) ? 4 : 2);
                                } else {
                                    i24 = i23;
                                }
                                if ((i24 & 19) == 18 && interfaceC25604n2.mo31820j()) {
                                    interfaceC25604n2.mo31803I();
                                    return;
                                }
                                C25661T c25661tM31983a = C25662U.m31983a(interfaceC25604n2);
                                interfaceC25604n2.mo31810P(-1224400529);
                                boolean zMo31809O = interfaceC25604n2.mo31809O(text) | interfaceC25604n2.mo31809O(baseStyle) | interfaceC25604n2.mo31814d(f11) | interfaceC25604n2.mo31815e(i14) | interfaceC25604n2.mo31809O(interfaceC4280i3);
                                String str = text;
                                C25665X c25665xScale = baseStyle;
                                int i25 = i14;
                                float f12 = f11;
                                Object objMo31795A = interfaceC25604n2.mo31795A();
                                if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                                    if (C25661T.m31981a(c25661tM31983a, str, c25665xScale, 0, BoxWithConstraints.mo8235c(), 988).f88232b.f88320f > i25) {
                                        c25665xScale = AMSUIKitTypographyKt.scale(c25665xScale, f12);
                                    }
                                    interfaceC25604n2.mo31830t(c25665xScale);
                                    objMo31795A = c25665xScale;
                                }
                                interfaceC25604n2.mo31804J();
                                C23995S5.m30325b(text, interfaceC4280i3, j12, 0L, null, null, null, 0L, null, c3076h2, 0L, 0, false, 0, 0, null, (C25665X) objMo31795A, interfaceC25604n2, 0, 0, 130040);
                            }
                        }, c25613qMo31819i), c25613q, ((i22 >> 12) & 14) | 3072, 6);
                        interfaceC4280i4 = interfaceC4280i17;
                    }
                    c3076h3 = c3076h2;
                    j13 = j11;
                    c25550s0M31919a0 = c25613q.m31919a0();
                    if (c25550s0M31919a0 != null) {
                        c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.ui.components.o
                            @Override // p803oi.InterfaceC21237p
                            public final Object invoke(Object obj, Object obj2) {
                                int iIntValue = ((Integer) obj2).intValue();
                                String str = text;
                                C25665X c25665x = baseStyle;
                                int i23 = i11;
                                int i24 = i12;
                                return AutoSizeTextKt.AutoSizeText_Xh_q3k0$lambda$0(str, c25665x, f10, i10, interfaceC4280i4, c3076h3, j13, i23, i24, (InterfaceC25604n) obj, iIntValue);
                            }
                        };
                    }
                }
                i13 |= 1572864;
                j11 = j10;
                i22 = i13;
                if ((599187 & i22) == 599186) {
                    if (i16 != 0) {
                        interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                    } else {
                        interfaceC4280i3 = interfaceC4280i2;
                    }
                    if (i18 != 0) {
                        c3076h2 = null;
                    }
                    if (i20 != 0) {
                        j12 = C7017y.f23612i;
                    } else {
                        j12 = j11;
                    }
                    j11 = j12;
                    InterfaceC4280i interfaceC4280i18 = interfaceC4280i3;
                    c25613q = c25613qMo31819i;
                    C5632u.m8234a(interfaceC4280i18, null, C1853i.m3073c(2129364244, true, new InterfaceC21238q<InterfaceC5635v, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                        @Override // p803oi.InterfaceC21238q
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC5635v interfaceC5635v, InterfaceC25604n interfaceC25604n2, Integer num) {
                            invoke(interfaceC5635v, interfaceC25604n2, num.intValue());
                            return Unit.f64582a;
                        }

                        public final void invoke(InterfaceC5635v BoxWithConstraints, InterfaceC25604n interfaceC25604n2, int i23) {
                            int i24;
                            C19981l.m26525g(BoxWithConstraints, "$this$BoxWithConstraints");
                            if ((i23 & 6) == 0) {
                                i24 = i23 | (interfaceC25604n2.mo31809O(BoxWithConstraints) ? 4 : 2);
                            } else {
                                i24 = i23;
                            }
                            if ((i24 & 19) == 18 && interfaceC25604n2.mo31820j()) {
                                interfaceC25604n2.mo31803I();
                                return;
                            }
                            C25661T c25661tM31983a = C25662U.m31983a(interfaceC25604n2);
                            interfaceC25604n2.mo31810P(-1224400529);
                            boolean zMo31809O = interfaceC25604n2.mo31809O(text) | interfaceC25604n2.mo31809O(baseStyle) | interfaceC25604n2.mo31814d(f11) | interfaceC25604n2.mo31815e(i14) | interfaceC25604n2.mo31809O(interfaceC4280i3);
                            String str = text;
                            C25665X c25665xScale = baseStyle;
                            int i25 = i14;
                            float f12 = f11;
                            Object objMo31795A = interfaceC25604n2.mo31795A();
                            if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                                if (C25661T.m31981a(c25661tM31983a, str, c25665xScale, 0, BoxWithConstraints.mo8235c(), 988).f88232b.f88320f > i25) {
                                    c25665xScale = AMSUIKitTypographyKt.scale(c25665xScale, f12);
                                }
                                interfaceC25604n2.mo31830t(c25665xScale);
                                objMo31795A = c25665xScale;
                            }
                            interfaceC25604n2.mo31804J();
                            C23995S5.m30325b(text, interfaceC4280i3, j12, 0L, null, null, null, 0L, null, c3076h2, 0L, 0, false, 0, 0, null, (C25665X) objMo31795A, interfaceC25604n2, 0, 0, 130040);
                        }
                    }, c25613qMo31819i), c25613q, ((i22 >> 12) & 14) | 3072, 6);
                    interfaceC4280i4 = interfaceC4280i18;
                } else {
                    if (i16 != 0) {
                        interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                    } else {
                        interfaceC4280i3 = interfaceC4280i2;
                    }
                    if (i18 != 0) {
                        c3076h2 = null;
                    }
                    if (i20 != 0) {
                        j12 = C7017y.f23612i;
                    } else {
                        j12 = j11;
                    }
                    j11 = j12;
                    InterfaceC4280i interfaceC4280i19 = interfaceC4280i3;
                    c25613q = c25613qMo31819i;
                    C5632u.m8234a(interfaceC4280i19, null, C1853i.m3073c(2129364244, true, new InterfaceC21238q<InterfaceC5635v, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                        @Override // p803oi.InterfaceC21238q
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC5635v interfaceC5635v, InterfaceC25604n interfaceC25604n2, Integer num) {
                            invoke(interfaceC5635v, interfaceC25604n2, num.intValue());
                            return Unit.f64582a;
                        }

                        public final void invoke(InterfaceC5635v BoxWithConstraints, InterfaceC25604n interfaceC25604n2, int i23) {
                            int i24;
                            C19981l.m26525g(BoxWithConstraints, "$this$BoxWithConstraints");
                            if ((i23 & 6) == 0) {
                                i24 = i23 | (interfaceC25604n2.mo31809O(BoxWithConstraints) ? 4 : 2);
                            } else {
                                i24 = i23;
                            }
                            if ((i24 & 19) == 18 && interfaceC25604n2.mo31820j()) {
                                interfaceC25604n2.mo31803I();
                                return;
                            }
                            C25661T c25661tM31983a = C25662U.m31983a(interfaceC25604n2);
                            interfaceC25604n2.mo31810P(-1224400529);
                            boolean zMo31809O = interfaceC25604n2.mo31809O(text) | interfaceC25604n2.mo31809O(baseStyle) | interfaceC25604n2.mo31814d(f11) | interfaceC25604n2.mo31815e(i14) | interfaceC25604n2.mo31809O(interfaceC4280i3);
                            String str = text;
                            C25665X c25665xScale = baseStyle;
                            int i25 = i14;
                            float f12 = f11;
                            Object objMo31795A = interfaceC25604n2.mo31795A();
                            if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                                if (C25661T.m31981a(c25661tM31983a, str, c25665xScale, 0, BoxWithConstraints.mo8235c(), 988).f88232b.f88320f > i25) {
                                    c25665xScale = AMSUIKitTypographyKt.scale(c25665xScale, f12);
                                }
                                interfaceC25604n2.mo31830t(c25665xScale);
                                objMo31795A = c25665xScale;
                            }
                            interfaceC25604n2.mo31804J();
                            C23995S5.m30325b(text, interfaceC4280i3, j12, 0L, null, null, null, 0L, null, c3076h2, 0L, 0, false, 0, 0, null, (C25665X) objMo31795A, interfaceC25604n2, 0, 0, 130040);
                        }
                    }, c25613qMo31819i), c25613q, ((i22 >> 12) & 14) | 3072, 6);
                    interfaceC4280i4 = interfaceC4280i19;
                }
                c3076h3 = c3076h2;
                j13 = j11;
                c25550s0M31919a0 = c25613q.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.ui.components.o
                        @Override // p803oi.InterfaceC21237p
                        public final Object invoke(Object obj, Object obj2) {
                            int iIntValue = ((Integer) obj2).intValue();
                            String str = text;
                            C25665X c25665x = baseStyle;
                            int i23 = i11;
                            int i24 = i12;
                            return AutoSizeTextKt.AutoSizeText_Xh_q3k0$lambda$0(str, c25665x, f10, i10, interfaceC4280i4, c3076h3, j13, i23, i24, (InterfaceC25604n) obj, iIntValue);
                        }
                    };
                }
            }
            i13 |= 3072;
            i14 = i10;
            i16 = i12 & 16;
            if (i16 != 0) {
                if ((i11 & 24576) == 0) {
                    interfaceC4280i2 = interfaceC4280i;
                    if (c25613qMo31819i.mo31809O(interfaceC4280i2)) {
                        i17 = C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                    } else {
                        i17 = C16311C.ROLE_FLAG_EASY_TO_READ;
                    }
                    i13 |= i17;
                }
                i18 = i12 & 32;
                if (i18 != 0) {
                    if ((196608 & i11) == 0) {
                        c3076h2 = c3076h;
                        if (c25613qMo31819i.mo31809O(c3076h2)) {
                            i19 = 131072;
                        } else {
                            i19 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
                        }
                        i13 |= i19;
                    }
                    i20 = i12 & 64;
                    if (i20 != 0) {
                        if ((1572864 & i11) == 0) {
                            j11 = j10;
                            if (c25613qMo31819i.mo31816f(j11)) {
                                i21 = 1048576;
                            } else {
                                i21 = 524288;
                            }
                            i13 |= i21;
                        }
                        i22 = i13;
                        if ((599187 & i22) == 599186) {
                            if (i16 != 0) {
                                interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                            } else {
                                interfaceC4280i3 = interfaceC4280i2;
                            }
                            if (i18 != 0) {
                                c3076h2 = null;
                            }
                            if (i20 != 0) {
                                j12 = C7017y.f23612i;
                            } else {
                                j12 = j11;
                            }
                            j11 = j12;
                            InterfaceC4280i interfaceC4280i110 = interfaceC4280i3;
                            c25613q = c25613qMo31819i;
                            C5632u.m8234a(interfaceC4280i110, null, C1853i.m3073c(2129364244, true, new InterfaceC21238q<InterfaceC5635v, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                                @Override // p803oi.InterfaceC21238q
                                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC5635v interfaceC5635v, InterfaceC25604n interfaceC25604n2, Integer num) {
                                    invoke(interfaceC5635v, interfaceC25604n2, num.intValue());
                                    return Unit.f64582a;
                                }

                                public final void invoke(InterfaceC5635v BoxWithConstraints, InterfaceC25604n interfaceC25604n2, int i23) {
                                    int i24;
                                    C19981l.m26525g(BoxWithConstraints, "$this$BoxWithConstraints");
                                    if ((i23 & 6) == 0) {
                                        i24 = i23 | (interfaceC25604n2.mo31809O(BoxWithConstraints) ? 4 : 2);
                                    } else {
                                        i24 = i23;
                                    }
                                    if ((i24 & 19) == 18 && interfaceC25604n2.mo31820j()) {
                                        interfaceC25604n2.mo31803I();
                                        return;
                                    }
                                    C25661T c25661tM31983a = C25662U.m31983a(interfaceC25604n2);
                                    interfaceC25604n2.mo31810P(-1224400529);
                                    boolean zMo31809O = interfaceC25604n2.mo31809O(text) | interfaceC25604n2.mo31809O(baseStyle) | interfaceC25604n2.mo31814d(f11) | interfaceC25604n2.mo31815e(i14) | interfaceC25604n2.mo31809O(interfaceC4280i3);
                                    String str = text;
                                    C25665X c25665xScale = baseStyle;
                                    int i25 = i14;
                                    float f12 = f11;
                                    Object objMo31795A = interfaceC25604n2.mo31795A();
                                    if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                                        if (C25661T.m31981a(c25661tM31983a, str, c25665xScale, 0, BoxWithConstraints.mo8235c(), 988).f88232b.f88320f > i25) {
                                            c25665xScale = AMSUIKitTypographyKt.scale(c25665xScale, f12);
                                        }
                                        interfaceC25604n2.mo31830t(c25665xScale);
                                        objMo31795A = c25665xScale;
                                    }
                                    interfaceC25604n2.mo31804J();
                                    C23995S5.m30325b(text, interfaceC4280i3, j12, 0L, null, null, null, 0L, null, c3076h2, 0L, 0, false, 0, 0, null, (C25665X) objMo31795A, interfaceC25604n2, 0, 0, 130040);
                                }
                            }, c25613qMo31819i), c25613q, ((i22 >> 12) & 14) | 3072, 6);
                            interfaceC4280i4 = interfaceC4280i110;
                        } else {
                            if (i16 != 0) {
                                interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                            } else {
                                interfaceC4280i3 = interfaceC4280i2;
                            }
                            if (i18 != 0) {
                                c3076h2 = null;
                            }
                            if (i20 != 0) {
                                j12 = C7017y.f23612i;
                            } else {
                                j12 = j11;
                            }
                            j11 = j12;
                            InterfaceC4280i interfaceC4280i111 = interfaceC4280i3;
                            c25613q = c25613qMo31819i;
                            C5632u.m8234a(interfaceC4280i111, null, C1853i.m3073c(2129364244, true, new InterfaceC21238q<InterfaceC5635v, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                                @Override // p803oi.InterfaceC21238q
                                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC5635v interfaceC5635v, InterfaceC25604n interfaceC25604n2, Integer num) {
                                    invoke(interfaceC5635v, interfaceC25604n2, num.intValue());
                                    return Unit.f64582a;
                                }

                                public final void invoke(InterfaceC5635v BoxWithConstraints, InterfaceC25604n interfaceC25604n2, int i23) {
                                    int i24;
                                    C19981l.m26525g(BoxWithConstraints, "$this$BoxWithConstraints");
                                    if ((i23 & 6) == 0) {
                                        i24 = i23 | (interfaceC25604n2.mo31809O(BoxWithConstraints) ? 4 : 2);
                                    } else {
                                        i24 = i23;
                                    }
                                    if ((i24 & 19) == 18 && interfaceC25604n2.mo31820j()) {
                                        interfaceC25604n2.mo31803I();
                                        return;
                                    }
                                    C25661T c25661tM31983a = C25662U.m31983a(interfaceC25604n2);
                                    interfaceC25604n2.mo31810P(-1224400529);
                                    boolean zMo31809O = interfaceC25604n2.mo31809O(text) | interfaceC25604n2.mo31809O(baseStyle) | interfaceC25604n2.mo31814d(f11) | interfaceC25604n2.mo31815e(i14) | interfaceC25604n2.mo31809O(interfaceC4280i3);
                                    String str = text;
                                    C25665X c25665xScale = baseStyle;
                                    int i25 = i14;
                                    float f12 = f11;
                                    Object objMo31795A = interfaceC25604n2.mo31795A();
                                    if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                                        if (C25661T.m31981a(c25661tM31983a, str, c25665xScale, 0, BoxWithConstraints.mo8235c(), 988).f88232b.f88320f > i25) {
                                            c25665xScale = AMSUIKitTypographyKt.scale(c25665xScale, f12);
                                        }
                                        interfaceC25604n2.mo31830t(c25665xScale);
                                        objMo31795A = c25665xScale;
                                    }
                                    interfaceC25604n2.mo31804J();
                                    C23995S5.m30325b(text, interfaceC4280i3, j12, 0L, null, null, null, 0L, null, c3076h2, 0L, 0, false, 0, 0, null, (C25665X) objMo31795A, interfaceC25604n2, 0, 0, 130040);
                                }
                            }, c25613qMo31819i), c25613q, ((i22 >> 12) & 14) | 3072, 6);
                            interfaceC4280i4 = interfaceC4280i111;
                        }
                        c3076h3 = c3076h2;
                        j13 = j11;
                        c25550s0M31919a0 = c25613q.m31919a0();
                        if (c25550s0M31919a0 != null) {
                            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.ui.components.o
                                @Override // p803oi.InterfaceC21237p
                                public final Object invoke(Object obj, Object obj2) {
                                    int iIntValue = ((Integer) obj2).intValue();
                                    String str = text;
                                    C25665X c25665x = baseStyle;
                                    int i23 = i11;
                                    int i24 = i12;
                                    return AutoSizeTextKt.AutoSizeText_Xh_q3k0$lambda$0(str, c25665x, f10, i10, interfaceC4280i4, c3076h3, j13, i23, i24, (InterfaceC25604n) obj, iIntValue);
                                }
                            };
                        }
                    }
                    i13 |= 1572864;
                    j11 = j10;
                    i22 = i13;
                    if ((599187 & i22) == 599186) {
                        if (i16 != 0) {
                            interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                        } else {
                            interfaceC4280i3 = interfaceC4280i2;
                        }
                        if (i18 != 0) {
                            c3076h2 = null;
                        }
                        if (i20 != 0) {
                            j12 = C7017y.f23612i;
                        } else {
                            j12 = j11;
                        }
                        j11 = j12;
                        InterfaceC4280i interfaceC4280i112 = interfaceC4280i3;
                        c25613q = c25613qMo31819i;
                        C5632u.m8234a(interfaceC4280i112, null, C1853i.m3073c(2129364244, true, new InterfaceC21238q<InterfaceC5635v, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                            @Override // p803oi.InterfaceC21238q
                            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC5635v interfaceC5635v, InterfaceC25604n interfaceC25604n2, Integer num) {
                                invoke(interfaceC5635v, interfaceC25604n2, num.intValue());
                                return Unit.f64582a;
                            }

                            public final void invoke(InterfaceC5635v BoxWithConstraints, InterfaceC25604n interfaceC25604n2, int i23) {
                                int i24;
                                C19981l.m26525g(BoxWithConstraints, "$this$BoxWithConstraints");
                                if ((i23 & 6) == 0) {
                                    i24 = i23 | (interfaceC25604n2.mo31809O(BoxWithConstraints) ? 4 : 2);
                                } else {
                                    i24 = i23;
                                }
                                if ((i24 & 19) == 18 && interfaceC25604n2.mo31820j()) {
                                    interfaceC25604n2.mo31803I();
                                    return;
                                }
                                C25661T c25661tM31983a = C25662U.m31983a(interfaceC25604n2);
                                interfaceC25604n2.mo31810P(-1224400529);
                                boolean zMo31809O = interfaceC25604n2.mo31809O(text) | interfaceC25604n2.mo31809O(baseStyle) | interfaceC25604n2.mo31814d(f11) | interfaceC25604n2.mo31815e(i14) | interfaceC25604n2.mo31809O(interfaceC4280i3);
                                String str = text;
                                C25665X c25665xScale = baseStyle;
                                int i25 = i14;
                                float f12 = f11;
                                Object objMo31795A = interfaceC25604n2.mo31795A();
                                if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                                    if (C25661T.m31981a(c25661tM31983a, str, c25665xScale, 0, BoxWithConstraints.mo8235c(), 988).f88232b.f88320f > i25) {
                                        c25665xScale = AMSUIKitTypographyKt.scale(c25665xScale, f12);
                                    }
                                    interfaceC25604n2.mo31830t(c25665xScale);
                                    objMo31795A = c25665xScale;
                                }
                                interfaceC25604n2.mo31804J();
                                C23995S5.m30325b(text, interfaceC4280i3, j12, 0L, null, null, null, 0L, null, c3076h2, 0L, 0, false, 0, 0, null, (C25665X) objMo31795A, interfaceC25604n2, 0, 0, 130040);
                            }
                        }, c25613qMo31819i), c25613q, ((i22 >> 12) & 14) | 3072, 6);
                        interfaceC4280i4 = interfaceC4280i112;
                    } else {
                        if (i16 != 0) {
                            interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                        } else {
                            interfaceC4280i3 = interfaceC4280i2;
                        }
                        if (i18 != 0) {
                            c3076h2 = null;
                        }
                        if (i20 != 0) {
                            j12 = C7017y.f23612i;
                        } else {
                            j12 = j11;
                        }
                        j11 = j12;
                        InterfaceC4280i interfaceC4280i113 = interfaceC4280i3;
                        c25613q = c25613qMo31819i;
                        C5632u.m8234a(interfaceC4280i113, null, C1853i.m3073c(2129364244, true, new InterfaceC21238q<InterfaceC5635v, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                            @Override // p803oi.InterfaceC21238q
                            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC5635v interfaceC5635v, InterfaceC25604n interfaceC25604n2, Integer num) {
                                invoke(interfaceC5635v, interfaceC25604n2, num.intValue());
                                return Unit.f64582a;
                            }

                            public final void invoke(InterfaceC5635v BoxWithConstraints, InterfaceC25604n interfaceC25604n2, int i23) {
                                int i24;
                                C19981l.m26525g(BoxWithConstraints, "$this$BoxWithConstraints");
                                if ((i23 & 6) == 0) {
                                    i24 = i23 | (interfaceC25604n2.mo31809O(BoxWithConstraints) ? 4 : 2);
                                } else {
                                    i24 = i23;
                                }
                                if ((i24 & 19) == 18 && interfaceC25604n2.mo31820j()) {
                                    interfaceC25604n2.mo31803I();
                                    return;
                                }
                                C25661T c25661tM31983a = C25662U.m31983a(interfaceC25604n2);
                                interfaceC25604n2.mo31810P(-1224400529);
                                boolean zMo31809O = interfaceC25604n2.mo31809O(text) | interfaceC25604n2.mo31809O(baseStyle) | interfaceC25604n2.mo31814d(f11) | interfaceC25604n2.mo31815e(i14) | interfaceC25604n2.mo31809O(interfaceC4280i3);
                                String str = text;
                                C25665X c25665xScale = baseStyle;
                                int i25 = i14;
                                float f12 = f11;
                                Object objMo31795A = interfaceC25604n2.mo31795A();
                                if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                                    if (C25661T.m31981a(c25661tM31983a, str, c25665xScale, 0, BoxWithConstraints.mo8235c(), 988).f88232b.f88320f > i25) {
                                        c25665xScale = AMSUIKitTypographyKt.scale(c25665xScale, f12);
                                    }
                                    interfaceC25604n2.mo31830t(c25665xScale);
                                    objMo31795A = c25665xScale;
                                }
                                interfaceC25604n2.mo31804J();
                                C23995S5.m30325b(text, interfaceC4280i3, j12, 0L, null, null, null, 0L, null, c3076h2, 0L, 0, false, 0, 0, null, (C25665X) objMo31795A, interfaceC25604n2, 0, 0, 130040);
                            }
                        }, c25613qMo31819i), c25613q, ((i22 >> 12) & 14) | 3072, 6);
                        interfaceC4280i4 = interfaceC4280i113;
                    }
                    c3076h3 = c3076h2;
                    j13 = j11;
                    c25550s0M31919a0 = c25613q.m31919a0();
                    if (c25550s0M31919a0 != null) {
                        c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.ui.components.o
                            @Override // p803oi.InterfaceC21237p
                            public final Object invoke(Object obj, Object obj2) {
                                int iIntValue = ((Integer) obj2).intValue();
                                String str = text;
                                C25665X c25665x = baseStyle;
                                int i23 = i11;
                                int i24 = i12;
                                return AutoSizeTextKt.AutoSizeText_Xh_q3k0$lambda$0(str, c25665x, f10, i10, interfaceC4280i4, c3076h3, j13, i23, i24, (InterfaceC25604n) obj, iIntValue);
                            }
                        };
                    }
                }
                i13 |= 196608;
                c3076h2 = c3076h;
                i20 = i12 & 64;
                if (i20 != 0) {
                    if ((1572864 & i11) == 0) {
                        j11 = j10;
                        if (c25613qMo31819i.mo31816f(j11)) {
                            i21 = 1048576;
                        } else {
                            i21 = 524288;
                        }
                        i13 |= i21;
                    }
                    i22 = i13;
                    if ((599187 & i22) == 599186) {
                        if (i16 != 0) {
                            interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                        } else {
                            interfaceC4280i3 = interfaceC4280i2;
                        }
                        if (i18 != 0) {
                            c3076h2 = null;
                        }
                        if (i20 != 0) {
                            j12 = C7017y.f23612i;
                        } else {
                            j12 = j11;
                        }
                        j11 = j12;
                        InterfaceC4280i interfaceC4280i114 = interfaceC4280i3;
                        c25613q = c25613qMo31819i;
                        C5632u.m8234a(interfaceC4280i114, null, C1853i.m3073c(2129364244, true, new InterfaceC21238q<InterfaceC5635v, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                            @Override // p803oi.InterfaceC21238q
                            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC5635v interfaceC5635v, InterfaceC25604n interfaceC25604n2, Integer num) {
                                invoke(interfaceC5635v, interfaceC25604n2, num.intValue());
                                return Unit.f64582a;
                            }

                            public final void invoke(InterfaceC5635v BoxWithConstraints, InterfaceC25604n interfaceC25604n2, int i23) {
                                int i24;
                                C19981l.m26525g(BoxWithConstraints, "$this$BoxWithConstraints");
                                if ((i23 & 6) == 0) {
                                    i24 = i23 | (interfaceC25604n2.mo31809O(BoxWithConstraints) ? 4 : 2);
                                } else {
                                    i24 = i23;
                                }
                                if ((i24 & 19) == 18 && interfaceC25604n2.mo31820j()) {
                                    interfaceC25604n2.mo31803I();
                                    return;
                                }
                                C25661T c25661tM31983a = C25662U.m31983a(interfaceC25604n2);
                                interfaceC25604n2.mo31810P(-1224400529);
                                boolean zMo31809O = interfaceC25604n2.mo31809O(text) | interfaceC25604n2.mo31809O(baseStyle) | interfaceC25604n2.mo31814d(f11) | interfaceC25604n2.mo31815e(i14) | interfaceC25604n2.mo31809O(interfaceC4280i3);
                                String str = text;
                                C25665X c25665xScale = baseStyle;
                                int i25 = i14;
                                float f12 = f11;
                                Object objMo31795A = interfaceC25604n2.mo31795A();
                                if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                                    if (C25661T.m31981a(c25661tM31983a, str, c25665xScale, 0, BoxWithConstraints.mo8235c(), 988).f88232b.f88320f > i25) {
                                        c25665xScale = AMSUIKitTypographyKt.scale(c25665xScale, f12);
                                    }
                                    interfaceC25604n2.mo31830t(c25665xScale);
                                    objMo31795A = c25665xScale;
                                }
                                interfaceC25604n2.mo31804J();
                                C23995S5.m30325b(text, interfaceC4280i3, j12, 0L, null, null, null, 0L, null, c3076h2, 0L, 0, false, 0, 0, null, (C25665X) objMo31795A, interfaceC25604n2, 0, 0, 130040);
                            }
                        }, c25613qMo31819i), c25613q, ((i22 >> 12) & 14) | 3072, 6);
                        interfaceC4280i4 = interfaceC4280i114;
                    } else {
                        if (i16 != 0) {
                            interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                        } else {
                            interfaceC4280i3 = interfaceC4280i2;
                        }
                        if (i18 != 0) {
                            c3076h2 = null;
                        }
                        if (i20 != 0) {
                            j12 = C7017y.f23612i;
                        } else {
                            j12 = j11;
                        }
                        j11 = j12;
                        InterfaceC4280i interfaceC4280i115 = interfaceC4280i3;
                        c25613q = c25613qMo31819i;
                        C5632u.m8234a(interfaceC4280i115, null, C1853i.m3073c(2129364244, true, new InterfaceC21238q<InterfaceC5635v, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                            @Override // p803oi.InterfaceC21238q
                            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC5635v interfaceC5635v, InterfaceC25604n interfaceC25604n2, Integer num) {
                                invoke(interfaceC5635v, interfaceC25604n2, num.intValue());
                                return Unit.f64582a;
                            }

                            public final void invoke(InterfaceC5635v BoxWithConstraints, InterfaceC25604n interfaceC25604n2, int i23) {
                                int i24;
                                C19981l.m26525g(BoxWithConstraints, "$this$BoxWithConstraints");
                                if ((i23 & 6) == 0) {
                                    i24 = i23 | (interfaceC25604n2.mo31809O(BoxWithConstraints) ? 4 : 2);
                                } else {
                                    i24 = i23;
                                }
                                if ((i24 & 19) == 18 && interfaceC25604n2.mo31820j()) {
                                    interfaceC25604n2.mo31803I();
                                    return;
                                }
                                C25661T c25661tM31983a = C25662U.m31983a(interfaceC25604n2);
                                interfaceC25604n2.mo31810P(-1224400529);
                                boolean zMo31809O = interfaceC25604n2.mo31809O(text) | interfaceC25604n2.mo31809O(baseStyle) | interfaceC25604n2.mo31814d(f11) | interfaceC25604n2.mo31815e(i14) | interfaceC25604n2.mo31809O(interfaceC4280i3);
                                String str = text;
                                C25665X c25665xScale = baseStyle;
                                int i25 = i14;
                                float f12 = f11;
                                Object objMo31795A = interfaceC25604n2.mo31795A();
                                if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                                    if (C25661T.m31981a(c25661tM31983a, str, c25665xScale, 0, BoxWithConstraints.mo8235c(), 988).f88232b.f88320f > i25) {
                                        c25665xScale = AMSUIKitTypographyKt.scale(c25665xScale, f12);
                                    }
                                    interfaceC25604n2.mo31830t(c25665xScale);
                                    objMo31795A = c25665xScale;
                                }
                                interfaceC25604n2.mo31804J();
                                C23995S5.m30325b(text, interfaceC4280i3, j12, 0L, null, null, null, 0L, null, c3076h2, 0L, 0, false, 0, 0, null, (C25665X) objMo31795A, interfaceC25604n2, 0, 0, 130040);
                            }
                        }, c25613qMo31819i), c25613q, ((i22 >> 12) & 14) | 3072, 6);
                        interfaceC4280i4 = interfaceC4280i115;
                    }
                    c3076h3 = c3076h2;
                    j13 = j11;
                    c25550s0M31919a0 = c25613q.m31919a0();
                    if (c25550s0M31919a0 != null) {
                        c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.ui.components.o
                            @Override // p803oi.InterfaceC21237p
                            public final Object invoke(Object obj, Object obj2) {
                                int iIntValue = ((Integer) obj2).intValue();
                                String str = text;
                                C25665X c25665x = baseStyle;
                                int i23 = i11;
                                int i24 = i12;
                                return AutoSizeTextKt.AutoSizeText_Xh_q3k0$lambda$0(str, c25665x, f10, i10, interfaceC4280i4, c3076h3, j13, i23, i24, (InterfaceC25604n) obj, iIntValue);
                            }
                        };
                    }
                }
                i13 |= 1572864;
                j11 = j10;
                i22 = i13;
                if ((599187 & i22) == 599186) {
                    if (i16 != 0) {
                        interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                    } else {
                        interfaceC4280i3 = interfaceC4280i2;
                    }
                    if (i18 != 0) {
                        c3076h2 = null;
                    }
                    if (i20 != 0) {
                        j12 = C7017y.f23612i;
                    } else {
                        j12 = j11;
                    }
                    j11 = j12;
                    InterfaceC4280i interfaceC4280i116 = interfaceC4280i3;
                    c25613q = c25613qMo31819i;
                    C5632u.m8234a(interfaceC4280i116, null, C1853i.m3073c(2129364244, true, new InterfaceC21238q<InterfaceC5635v, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                        @Override // p803oi.InterfaceC21238q
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC5635v interfaceC5635v, InterfaceC25604n interfaceC25604n2, Integer num) {
                            invoke(interfaceC5635v, interfaceC25604n2, num.intValue());
                            return Unit.f64582a;
                        }

                        public final void invoke(InterfaceC5635v BoxWithConstraints, InterfaceC25604n interfaceC25604n2, int i23) {
                            int i24;
                            C19981l.m26525g(BoxWithConstraints, "$this$BoxWithConstraints");
                            if ((i23 & 6) == 0) {
                                i24 = i23 | (interfaceC25604n2.mo31809O(BoxWithConstraints) ? 4 : 2);
                            } else {
                                i24 = i23;
                            }
                            if ((i24 & 19) == 18 && interfaceC25604n2.mo31820j()) {
                                interfaceC25604n2.mo31803I();
                                return;
                            }
                            C25661T c25661tM31983a = C25662U.m31983a(interfaceC25604n2);
                            interfaceC25604n2.mo31810P(-1224400529);
                            boolean zMo31809O = interfaceC25604n2.mo31809O(text) | interfaceC25604n2.mo31809O(baseStyle) | interfaceC25604n2.mo31814d(f11) | interfaceC25604n2.mo31815e(i14) | interfaceC25604n2.mo31809O(interfaceC4280i3);
                            String str = text;
                            C25665X c25665xScale = baseStyle;
                            int i25 = i14;
                            float f12 = f11;
                            Object objMo31795A = interfaceC25604n2.mo31795A();
                            if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                                if (C25661T.m31981a(c25661tM31983a, str, c25665xScale, 0, BoxWithConstraints.mo8235c(), 988).f88232b.f88320f > i25) {
                                    c25665xScale = AMSUIKitTypographyKt.scale(c25665xScale, f12);
                                }
                                interfaceC25604n2.mo31830t(c25665xScale);
                                objMo31795A = c25665xScale;
                            }
                            interfaceC25604n2.mo31804J();
                            C23995S5.m30325b(text, interfaceC4280i3, j12, 0L, null, null, null, 0L, null, c3076h2, 0L, 0, false, 0, 0, null, (C25665X) objMo31795A, interfaceC25604n2, 0, 0, 130040);
                        }
                    }, c25613qMo31819i), c25613q, ((i22 >> 12) & 14) | 3072, 6);
                    interfaceC4280i4 = interfaceC4280i116;
                } else {
                    if (i16 != 0) {
                        interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                    } else {
                        interfaceC4280i3 = interfaceC4280i2;
                    }
                    if (i18 != 0) {
                        c3076h2 = null;
                    }
                    if (i20 != 0) {
                        j12 = C7017y.f23612i;
                    } else {
                        j12 = j11;
                    }
                    j11 = j12;
                    InterfaceC4280i interfaceC4280i117 = interfaceC4280i3;
                    c25613q = c25613qMo31819i;
                    C5632u.m8234a(interfaceC4280i117, null, C1853i.m3073c(2129364244, true, new InterfaceC21238q<InterfaceC5635v, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                        @Override // p803oi.InterfaceC21238q
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC5635v interfaceC5635v, InterfaceC25604n interfaceC25604n2, Integer num) {
                            invoke(interfaceC5635v, interfaceC25604n2, num.intValue());
                            return Unit.f64582a;
                        }

                        public final void invoke(InterfaceC5635v BoxWithConstraints, InterfaceC25604n interfaceC25604n2, int i23) {
                            int i24;
                            C19981l.m26525g(BoxWithConstraints, "$this$BoxWithConstraints");
                            if ((i23 & 6) == 0) {
                                i24 = i23 | (interfaceC25604n2.mo31809O(BoxWithConstraints) ? 4 : 2);
                            } else {
                                i24 = i23;
                            }
                            if ((i24 & 19) == 18 && interfaceC25604n2.mo31820j()) {
                                interfaceC25604n2.mo31803I();
                                return;
                            }
                            C25661T c25661tM31983a = C25662U.m31983a(interfaceC25604n2);
                            interfaceC25604n2.mo31810P(-1224400529);
                            boolean zMo31809O = interfaceC25604n2.mo31809O(text) | interfaceC25604n2.mo31809O(baseStyle) | interfaceC25604n2.mo31814d(f11) | interfaceC25604n2.mo31815e(i14) | interfaceC25604n2.mo31809O(interfaceC4280i3);
                            String str = text;
                            C25665X c25665xScale = baseStyle;
                            int i25 = i14;
                            float f12 = f11;
                            Object objMo31795A = interfaceC25604n2.mo31795A();
                            if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                                if (C25661T.m31981a(c25661tM31983a, str, c25665xScale, 0, BoxWithConstraints.mo8235c(), 988).f88232b.f88320f > i25) {
                                    c25665xScale = AMSUIKitTypographyKt.scale(c25665xScale, f12);
                                }
                                interfaceC25604n2.mo31830t(c25665xScale);
                                objMo31795A = c25665xScale;
                            }
                            interfaceC25604n2.mo31804J();
                            C23995S5.m30325b(text, interfaceC4280i3, j12, 0L, null, null, null, 0L, null, c3076h2, 0L, 0, false, 0, 0, null, (C25665X) objMo31795A, interfaceC25604n2, 0, 0, 130040);
                        }
                    }, c25613qMo31819i), c25613q, ((i22 >> 12) & 14) | 3072, 6);
                    interfaceC4280i4 = interfaceC4280i117;
                }
                c3076h3 = c3076h2;
                j13 = j11;
                c25550s0M31919a0 = c25613q.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.ui.components.o
                        @Override // p803oi.InterfaceC21237p
                        public final Object invoke(Object obj, Object obj2) {
                            int iIntValue = ((Integer) obj2).intValue();
                            String str = text;
                            C25665X c25665x = baseStyle;
                            int i23 = i11;
                            int i24 = i12;
                            return AutoSizeTextKt.AutoSizeText_Xh_q3k0$lambda$0(str, c25665x, f10, i10, interfaceC4280i4, c3076h3, j13, i23, i24, (InterfaceC25604n) obj, iIntValue);
                        }
                    };
                }
            }
            i13 |= 24576;
            interfaceC4280i2 = interfaceC4280i;
            i18 = i12 & 32;
            if (i18 != 0) {
                if ((196608 & i11) == 0) {
                    c3076h2 = c3076h;
                    if (c25613qMo31819i.mo31809O(c3076h2)) {
                        i19 = 131072;
                    } else {
                        i19 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    }
                    i13 |= i19;
                }
                i20 = i12 & 64;
                if (i20 != 0) {
                    if ((1572864 & i11) == 0) {
                        j11 = j10;
                        if (c25613qMo31819i.mo31816f(j11)) {
                            i21 = 1048576;
                        } else {
                            i21 = 524288;
                        }
                        i13 |= i21;
                    }
                    i22 = i13;
                    if ((599187 & i22) == 599186) {
                        if (i16 != 0) {
                            interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                        } else {
                            interfaceC4280i3 = interfaceC4280i2;
                        }
                        if (i18 != 0) {
                            c3076h2 = null;
                        }
                        if (i20 != 0) {
                            j12 = C7017y.f23612i;
                        } else {
                            j12 = j11;
                        }
                        j11 = j12;
                        InterfaceC4280i interfaceC4280i118 = interfaceC4280i3;
                        c25613q = c25613qMo31819i;
                        C5632u.m8234a(interfaceC4280i118, null, C1853i.m3073c(2129364244, true, new InterfaceC21238q<InterfaceC5635v, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                            @Override // p803oi.InterfaceC21238q
                            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC5635v interfaceC5635v, InterfaceC25604n interfaceC25604n2, Integer num) {
                                invoke(interfaceC5635v, interfaceC25604n2, num.intValue());
                                return Unit.f64582a;
                            }

                            public final void invoke(InterfaceC5635v BoxWithConstraints, InterfaceC25604n interfaceC25604n2, int i23) {
                                int i24;
                                C19981l.m26525g(BoxWithConstraints, "$this$BoxWithConstraints");
                                if ((i23 & 6) == 0) {
                                    i24 = i23 | (interfaceC25604n2.mo31809O(BoxWithConstraints) ? 4 : 2);
                                } else {
                                    i24 = i23;
                                }
                                if ((i24 & 19) == 18 && interfaceC25604n2.mo31820j()) {
                                    interfaceC25604n2.mo31803I();
                                    return;
                                }
                                C25661T c25661tM31983a = C25662U.m31983a(interfaceC25604n2);
                                interfaceC25604n2.mo31810P(-1224400529);
                                boolean zMo31809O = interfaceC25604n2.mo31809O(text) | interfaceC25604n2.mo31809O(baseStyle) | interfaceC25604n2.mo31814d(f11) | interfaceC25604n2.mo31815e(i14) | interfaceC25604n2.mo31809O(interfaceC4280i3);
                                String str = text;
                                C25665X c25665xScale = baseStyle;
                                int i25 = i14;
                                float f12 = f11;
                                Object objMo31795A = interfaceC25604n2.mo31795A();
                                if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                                    if (C25661T.m31981a(c25661tM31983a, str, c25665xScale, 0, BoxWithConstraints.mo8235c(), 988).f88232b.f88320f > i25) {
                                        c25665xScale = AMSUIKitTypographyKt.scale(c25665xScale, f12);
                                    }
                                    interfaceC25604n2.mo31830t(c25665xScale);
                                    objMo31795A = c25665xScale;
                                }
                                interfaceC25604n2.mo31804J();
                                C23995S5.m30325b(text, interfaceC4280i3, j12, 0L, null, null, null, 0L, null, c3076h2, 0L, 0, false, 0, 0, null, (C25665X) objMo31795A, interfaceC25604n2, 0, 0, 130040);
                            }
                        }, c25613qMo31819i), c25613q, ((i22 >> 12) & 14) | 3072, 6);
                        interfaceC4280i4 = interfaceC4280i118;
                    } else {
                        if (i16 != 0) {
                            interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                        } else {
                            interfaceC4280i3 = interfaceC4280i2;
                        }
                        if (i18 != 0) {
                            c3076h2 = null;
                        }
                        if (i20 != 0) {
                            j12 = C7017y.f23612i;
                        } else {
                            j12 = j11;
                        }
                        j11 = j12;
                        InterfaceC4280i interfaceC4280i119 = interfaceC4280i3;
                        c25613q = c25613qMo31819i;
                        C5632u.m8234a(interfaceC4280i119, null, C1853i.m3073c(2129364244, true, new InterfaceC21238q<InterfaceC5635v, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                            @Override // p803oi.InterfaceC21238q
                            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC5635v interfaceC5635v, InterfaceC25604n interfaceC25604n2, Integer num) {
                                invoke(interfaceC5635v, interfaceC25604n2, num.intValue());
                                return Unit.f64582a;
                            }

                            public final void invoke(InterfaceC5635v BoxWithConstraints, InterfaceC25604n interfaceC25604n2, int i23) {
                                int i24;
                                C19981l.m26525g(BoxWithConstraints, "$this$BoxWithConstraints");
                                if ((i23 & 6) == 0) {
                                    i24 = i23 | (interfaceC25604n2.mo31809O(BoxWithConstraints) ? 4 : 2);
                                } else {
                                    i24 = i23;
                                }
                                if ((i24 & 19) == 18 && interfaceC25604n2.mo31820j()) {
                                    interfaceC25604n2.mo31803I();
                                    return;
                                }
                                C25661T c25661tM31983a = C25662U.m31983a(interfaceC25604n2);
                                interfaceC25604n2.mo31810P(-1224400529);
                                boolean zMo31809O = interfaceC25604n2.mo31809O(text) | interfaceC25604n2.mo31809O(baseStyle) | interfaceC25604n2.mo31814d(f11) | interfaceC25604n2.mo31815e(i14) | interfaceC25604n2.mo31809O(interfaceC4280i3);
                                String str = text;
                                C25665X c25665xScale = baseStyle;
                                int i25 = i14;
                                float f12 = f11;
                                Object objMo31795A = interfaceC25604n2.mo31795A();
                                if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                                    if (C25661T.m31981a(c25661tM31983a, str, c25665xScale, 0, BoxWithConstraints.mo8235c(), 988).f88232b.f88320f > i25) {
                                        c25665xScale = AMSUIKitTypographyKt.scale(c25665xScale, f12);
                                    }
                                    interfaceC25604n2.mo31830t(c25665xScale);
                                    objMo31795A = c25665xScale;
                                }
                                interfaceC25604n2.mo31804J();
                                C23995S5.m30325b(text, interfaceC4280i3, j12, 0L, null, null, null, 0L, null, c3076h2, 0L, 0, false, 0, 0, null, (C25665X) objMo31795A, interfaceC25604n2, 0, 0, 130040);
                            }
                        }, c25613qMo31819i), c25613q, ((i22 >> 12) & 14) | 3072, 6);
                        interfaceC4280i4 = interfaceC4280i119;
                    }
                    c3076h3 = c3076h2;
                    j13 = j11;
                    c25550s0M31919a0 = c25613q.m31919a0();
                    if (c25550s0M31919a0 != null) {
                        c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.ui.components.o
                            @Override // p803oi.InterfaceC21237p
                            public final Object invoke(Object obj, Object obj2) {
                                int iIntValue = ((Integer) obj2).intValue();
                                String str = text;
                                C25665X c25665x = baseStyle;
                                int i23 = i11;
                                int i24 = i12;
                                return AutoSizeTextKt.AutoSizeText_Xh_q3k0$lambda$0(str, c25665x, f10, i10, interfaceC4280i4, c3076h3, j13, i23, i24, (InterfaceC25604n) obj, iIntValue);
                            }
                        };
                    }
                }
                i13 |= 1572864;
                j11 = j10;
                i22 = i13;
                if ((599187 & i22) == 599186) {
                    if (i16 != 0) {
                        interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                    } else {
                        interfaceC4280i3 = interfaceC4280i2;
                    }
                    if (i18 != 0) {
                        c3076h2 = null;
                    }
                    if (i20 != 0) {
                        j12 = C7017y.f23612i;
                    } else {
                        j12 = j11;
                    }
                    j11 = j12;
                    InterfaceC4280i interfaceC4280i1110 = interfaceC4280i3;
                    c25613q = c25613qMo31819i;
                    C5632u.m8234a(interfaceC4280i1110, null, C1853i.m3073c(2129364244, true, new InterfaceC21238q<InterfaceC5635v, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                        @Override // p803oi.InterfaceC21238q
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC5635v interfaceC5635v, InterfaceC25604n interfaceC25604n2, Integer num) {
                            invoke(interfaceC5635v, interfaceC25604n2, num.intValue());
                            return Unit.f64582a;
                        }

                        public final void invoke(InterfaceC5635v BoxWithConstraints, InterfaceC25604n interfaceC25604n2, int i23) {
                            int i24;
                            C19981l.m26525g(BoxWithConstraints, "$this$BoxWithConstraints");
                            if ((i23 & 6) == 0) {
                                i24 = i23 | (interfaceC25604n2.mo31809O(BoxWithConstraints) ? 4 : 2);
                            } else {
                                i24 = i23;
                            }
                            if ((i24 & 19) == 18 && interfaceC25604n2.mo31820j()) {
                                interfaceC25604n2.mo31803I();
                                return;
                            }
                            C25661T c25661tM31983a = C25662U.m31983a(interfaceC25604n2);
                            interfaceC25604n2.mo31810P(-1224400529);
                            boolean zMo31809O = interfaceC25604n2.mo31809O(text) | interfaceC25604n2.mo31809O(baseStyle) | interfaceC25604n2.mo31814d(f11) | interfaceC25604n2.mo31815e(i14) | interfaceC25604n2.mo31809O(interfaceC4280i3);
                            String str = text;
                            C25665X c25665xScale = baseStyle;
                            int i25 = i14;
                            float f12 = f11;
                            Object objMo31795A = interfaceC25604n2.mo31795A();
                            if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                                if (C25661T.m31981a(c25661tM31983a, str, c25665xScale, 0, BoxWithConstraints.mo8235c(), 988).f88232b.f88320f > i25) {
                                    c25665xScale = AMSUIKitTypographyKt.scale(c25665xScale, f12);
                                }
                                interfaceC25604n2.mo31830t(c25665xScale);
                                objMo31795A = c25665xScale;
                            }
                            interfaceC25604n2.mo31804J();
                            C23995S5.m30325b(text, interfaceC4280i3, j12, 0L, null, null, null, 0L, null, c3076h2, 0L, 0, false, 0, 0, null, (C25665X) objMo31795A, interfaceC25604n2, 0, 0, 130040);
                        }
                    }, c25613qMo31819i), c25613q, ((i22 >> 12) & 14) | 3072, 6);
                    interfaceC4280i4 = interfaceC4280i1110;
                } else {
                    if (i16 != 0) {
                        interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                    } else {
                        interfaceC4280i3 = interfaceC4280i2;
                    }
                    if (i18 != 0) {
                        c3076h2 = null;
                    }
                    if (i20 != 0) {
                        j12 = C7017y.f23612i;
                    } else {
                        j12 = j11;
                    }
                    j11 = j12;
                    InterfaceC4280i interfaceC4280i1111 = interfaceC4280i3;
                    c25613q = c25613qMo31819i;
                    C5632u.m8234a(interfaceC4280i1111, null, C1853i.m3073c(2129364244, true, new InterfaceC21238q<InterfaceC5635v, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                        @Override // p803oi.InterfaceC21238q
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC5635v interfaceC5635v, InterfaceC25604n interfaceC25604n2, Integer num) {
                            invoke(interfaceC5635v, interfaceC25604n2, num.intValue());
                            return Unit.f64582a;
                        }

                        public final void invoke(InterfaceC5635v BoxWithConstraints, InterfaceC25604n interfaceC25604n2, int i23) {
                            int i24;
                            C19981l.m26525g(BoxWithConstraints, "$this$BoxWithConstraints");
                            if ((i23 & 6) == 0) {
                                i24 = i23 | (interfaceC25604n2.mo31809O(BoxWithConstraints) ? 4 : 2);
                            } else {
                                i24 = i23;
                            }
                            if ((i24 & 19) == 18 && interfaceC25604n2.mo31820j()) {
                                interfaceC25604n2.mo31803I();
                                return;
                            }
                            C25661T c25661tM31983a = C25662U.m31983a(interfaceC25604n2);
                            interfaceC25604n2.mo31810P(-1224400529);
                            boolean zMo31809O = interfaceC25604n2.mo31809O(text) | interfaceC25604n2.mo31809O(baseStyle) | interfaceC25604n2.mo31814d(f11) | interfaceC25604n2.mo31815e(i14) | interfaceC25604n2.mo31809O(interfaceC4280i3);
                            String str = text;
                            C25665X c25665xScale = baseStyle;
                            int i25 = i14;
                            float f12 = f11;
                            Object objMo31795A = interfaceC25604n2.mo31795A();
                            if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                                if (C25661T.m31981a(c25661tM31983a, str, c25665xScale, 0, BoxWithConstraints.mo8235c(), 988).f88232b.f88320f > i25) {
                                    c25665xScale = AMSUIKitTypographyKt.scale(c25665xScale, f12);
                                }
                                interfaceC25604n2.mo31830t(c25665xScale);
                                objMo31795A = c25665xScale;
                            }
                            interfaceC25604n2.mo31804J();
                            C23995S5.m30325b(text, interfaceC4280i3, j12, 0L, null, null, null, 0L, null, c3076h2, 0L, 0, false, 0, 0, null, (C25665X) objMo31795A, interfaceC25604n2, 0, 0, 130040);
                        }
                    }, c25613qMo31819i), c25613q, ((i22 >> 12) & 14) | 3072, 6);
                    interfaceC4280i4 = interfaceC4280i1111;
                }
                c3076h3 = c3076h2;
                j13 = j11;
                c25550s0M31919a0 = c25613q.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.ui.components.o
                        @Override // p803oi.InterfaceC21237p
                        public final Object invoke(Object obj, Object obj2) {
                            int iIntValue = ((Integer) obj2).intValue();
                            String str = text;
                            C25665X c25665x = baseStyle;
                            int i23 = i11;
                            int i24 = i12;
                            return AutoSizeTextKt.AutoSizeText_Xh_q3k0$lambda$0(str, c25665x, f10, i10, interfaceC4280i4, c3076h3, j13, i23, i24, (InterfaceC25604n) obj, iIntValue);
                        }
                    };
                }
            }
            i13 |= 196608;
            c3076h2 = c3076h;
            i20 = i12 & 64;
            if (i20 != 0) {
                if ((1572864 & i11) == 0) {
                    j11 = j10;
                    if (c25613qMo31819i.mo31816f(j11)) {
                        i21 = 1048576;
                    } else {
                        i21 = 524288;
                    }
                    i13 |= i21;
                }
                i22 = i13;
                if ((599187 & i22) == 599186) {
                    if (i16 != 0) {
                        interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                    } else {
                        interfaceC4280i3 = interfaceC4280i2;
                    }
                    if (i18 != 0) {
                        c3076h2 = null;
                    }
                    if (i20 != 0) {
                        j12 = C7017y.f23612i;
                    } else {
                        j12 = j11;
                    }
                    j11 = j12;
                    InterfaceC4280i interfaceC4280i1112 = interfaceC4280i3;
                    c25613q = c25613qMo31819i;
                    C5632u.m8234a(interfaceC4280i1112, null, C1853i.m3073c(2129364244, true, new InterfaceC21238q<InterfaceC5635v, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                        @Override // p803oi.InterfaceC21238q
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC5635v interfaceC5635v, InterfaceC25604n interfaceC25604n2, Integer num) {
                            invoke(interfaceC5635v, interfaceC25604n2, num.intValue());
                            return Unit.f64582a;
                        }

                        public final void invoke(InterfaceC5635v BoxWithConstraints, InterfaceC25604n interfaceC25604n2, int i23) {
                            int i24;
                            C19981l.m26525g(BoxWithConstraints, "$this$BoxWithConstraints");
                            if ((i23 & 6) == 0) {
                                i24 = i23 | (interfaceC25604n2.mo31809O(BoxWithConstraints) ? 4 : 2);
                            } else {
                                i24 = i23;
                            }
                            if ((i24 & 19) == 18 && interfaceC25604n2.mo31820j()) {
                                interfaceC25604n2.mo31803I();
                                return;
                            }
                            C25661T c25661tM31983a = C25662U.m31983a(interfaceC25604n2);
                            interfaceC25604n2.mo31810P(-1224400529);
                            boolean zMo31809O = interfaceC25604n2.mo31809O(text) | interfaceC25604n2.mo31809O(baseStyle) | interfaceC25604n2.mo31814d(f11) | interfaceC25604n2.mo31815e(i14) | interfaceC25604n2.mo31809O(interfaceC4280i3);
                            String str = text;
                            C25665X c25665xScale = baseStyle;
                            int i25 = i14;
                            float f12 = f11;
                            Object objMo31795A = interfaceC25604n2.mo31795A();
                            if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                                if (C25661T.m31981a(c25661tM31983a, str, c25665xScale, 0, BoxWithConstraints.mo8235c(), 988).f88232b.f88320f > i25) {
                                    c25665xScale = AMSUIKitTypographyKt.scale(c25665xScale, f12);
                                }
                                interfaceC25604n2.mo31830t(c25665xScale);
                                objMo31795A = c25665xScale;
                            }
                            interfaceC25604n2.mo31804J();
                            C23995S5.m30325b(text, interfaceC4280i3, j12, 0L, null, null, null, 0L, null, c3076h2, 0L, 0, false, 0, 0, null, (C25665X) objMo31795A, interfaceC25604n2, 0, 0, 130040);
                        }
                    }, c25613qMo31819i), c25613q, ((i22 >> 12) & 14) | 3072, 6);
                    interfaceC4280i4 = interfaceC4280i1112;
                } else {
                    if (i16 != 0) {
                        interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                    } else {
                        interfaceC4280i3 = interfaceC4280i2;
                    }
                    if (i18 != 0) {
                        c3076h2 = null;
                    }
                    if (i20 != 0) {
                        j12 = C7017y.f23612i;
                    } else {
                        j12 = j11;
                    }
                    j11 = j12;
                    InterfaceC4280i interfaceC4280i1113 = interfaceC4280i3;
                    c25613q = c25613qMo31819i;
                    C5632u.m8234a(interfaceC4280i1113, null, C1853i.m3073c(2129364244, true, new InterfaceC21238q<InterfaceC5635v, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                        @Override // p803oi.InterfaceC21238q
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC5635v interfaceC5635v, InterfaceC25604n interfaceC25604n2, Integer num) {
                            invoke(interfaceC5635v, interfaceC25604n2, num.intValue());
                            return Unit.f64582a;
                        }

                        public final void invoke(InterfaceC5635v BoxWithConstraints, InterfaceC25604n interfaceC25604n2, int i23) {
                            int i24;
                            C19981l.m26525g(BoxWithConstraints, "$this$BoxWithConstraints");
                            if ((i23 & 6) == 0) {
                                i24 = i23 | (interfaceC25604n2.mo31809O(BoxWithConstraints) ? 4 : 2);
                            } else {
                                i24 = i23;
                            }
                            if ((i24 & 19) == 18 && interfaceC25604n2.mo31820j()) {
                                interfaceC25604n2.mo31803I();
                                return;
                            }
                            C25661T c25661tM31983a = C25662U.m31983a(interfaceC25604n2);
                            interfaceC25604n2.mo31810P(-1224400529);
                            boolean zMo31809O = interfaceC25604n2.mo31809O(text) | interfaceC25604n2.mo31809O(baseStyle) | interfaceC25604n2.mo31814d(f11) | interfaceC25604n2.mo31815e(i14) | interfaceC25604n2.mo31809O(interfaceC4280i3);
                            String str = text;
                            C25665X c25665xScale = baseStyle;
                            int i25 = i14;
                            float f12 = f11;
                            Object objMo31795A = interfaceC25604n2.mo31795A();
                            if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                                if (C25661T.m31981a(c25661tM31983a, str, c25665xScale, 0, BoxWithConstraints.mo8235c(), 988).f88232b.f88320f > i25) {
                                    c25665xScale = AMSUIKitTypographyKt.scale(c25665xScale, f12);
                                }
                                interfaceC25604n2.mo31830t(c25665xScale);
                                objMo31795A = c25665xScale;
                            }
                            interfaceC25604n2.mo31804J();
                            C23995S5.m30325b(text, interfaceC4280i3, j12, 0L, null, null, null, 0L, null, c3076h2, 0L, 0, false, 0, 0, null, (C25665X) objMo31795A, interfaceC25604n2, 0, 0, 130040);
                        }
                    }, c25613qMo31819i), c25613q, ((i22 >> 12) & 14) | 3072, 6);
                    interfaceC4280i4 = interfaceC4280i1113;
                }
                c3076h3 = c3076h2;
                j13 = j11;
                c25550s0M31919a0 = c25613q.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.ui.components.o
                        @Override // p803oi.InterfaceC21237p
                        public final Object invoke(Object obj, Object obj2) {
                            int iIntValue = ((Integer) obj2).intValue();
                            String str = text;
                            C25665X c25665x = baseStyle;
                            int i23 = i11;
                            int i24 = i12;
                            return AutoSizeTextKt.AutoSizeText_Xh_q3k0$lambda$0(str, c25665x, f10, i10, interfaceC4280i4, c3076h3, j13, i23, i24, (InterfaceC25604n) obj, iIntValue);
                        }
                    };
                }
            }
            i13 |= 1572864;
            j11 = j10;
            i22 = i13;
            if ((599187 & i22) == 599186) {
                if (i16 != 0) {
                    interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                } else {
                    interfaceC4280i3 = interfaceC4280i2;
                }
                if (i18 != 0) {
                    c3076h2 = null;
                }
                if (i20 != 0) {
                    j12 = C7017y.f23612i;
                } else {
                    j12 = j11;
                }
                j11 = j12;
                InterfaceC4280i interfaceC4280i1114 = interfaceC4280i3;
                c25613q = c25613qMo31819i;
                C5632u.m8234a(interfaceC4280i1114, null, C1853i.m3073c(2129364244, true, new InterfaceC21238q<InterfaceC5635v, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                    @Override // p803oi.InterfaceC21238q
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC5635v interfaceC5635v, InterfaceC25604n interfaceC25604n2, Integer num) {
                        invoke(interfaceC5635v, interfaceC25604n2, num.intValue());
                        return Unit.f64582a;
                    }

                    public final void invoke(InterfaceC5635v BoxWithConstraints, InterfaceC25604n interfaceC25604n2, int i23) {
                        int i24;
                        C19981l.m26525g(BoxWithConstraints, "$this$BoxWithConstraints");
                        if ((i23 & 6) == 0) {
                            i24 = i23 | (interfaceC25604n2.mo31809O(BoxWithConstraints) ? 4 : 2);
                        } else {
                            i24 = i23;
                        }
                        if ((i24 & 19) == 18 && interfaceC25604n2.mo31820j()) {
                            interfaceC25604n2.mo31803I();
                            return;
                        }
                        C25661T c25661tM31983a = C25662U.m31983a(interfaceC25604n2);
                        interfaceC25604n2.mo31810P(-1224400529);
                        boolean zMo31809O = interfaceC25604n2.mo31809O(text) | interfaceC25604n2.mo31809O(baseStyle) | interfaceC25604n2.mo31814d(f11) | interfaceC25604n2.mo31815e(i14) | interfaceC25604n2.mo31809O(interfaceC4280i3);
                        String str = text;
                        C25665X c25665xScale = baseStyle;
                        int i25 = i14;
                        float f12 = f11;
                        Object objMo31795A = interfaceC25604n2.mo31795A();
                        if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                            if (C25661T.m31981a(c25661tM31983a, str, c25665xScale, 0, BoxWithConstraints.mo8235c(), 988).f88232b.f88320f > i25) {
                                c25665xScale = AMSUIKitTypographyKt.scale(c25665xScale, f12);
                            }
                            interfaceC25604n2.mo31830t(c25665xScale);
                            objMo31795A = c25665xScale;
                        }
                        interfaceC25604n2.mo31804J();
                        C23995S5.m30325b(text, interfaceC4280i3, j12, 0L, null, null, null, 0L, null, c3076h2, 0L, 0, false, 0, 0, null, (C25665X) objMo31795A, interfaceC25604n2, 0, 0, 130040);
                    }
                }, c25613qMo31819i), c25613q, ((i22 >> 12) & 14) | 3072, 6);
                interfaceC4280i4 = interfaceC4280i1114;
            } else {
                if (i16 != 0) {
                    interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                } else {
                    interfaceC4280i3 = interfaceC4280i2;
                }
                if (i18 != 0) {
                    c3076h2 = null;
                }
                if (i20 != 0) {
                    j12 = C7017y.f23612i;
                } else {
                    j12 = j11;
                }
                j11 = j12;
                InterfaceC4280i interfaceC4280i1115 = interfaceC4280i3;
                c25613q = c25613qMo31819i;
                C5632u.m8234a(interfaceC4280i1115, null, C1853i.m3073c(2129364244, true, new InterfaceC21238q<InterfaceC5635v, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                    @Override // p803oi.InterfaceC21238q
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC5635v interfaceC5635v, InterfaceC25604n interfaceC25604n2, Integer num) {
                        invoke(interfaceC5635v, interfaceC25604n2, num.intValue());
                        return Unit.f64582a;
                    }

                    public final void invoke(InterfaceC5635v BoxWithConstraints, InterfaceC25604n interfaceC25604n2, int i23) {
                        int i24;
                        C19981l.m26525g(BoxWithConstraints, "$this$BoxWithConstraints");
                        if ((i23 & 6) == 0) {
                            i24 = i23 | (interfaceC25604n2.mo31809O(BoxWithConstraints) ? 4 : 2);
                        } else {
                            i24 = i23;
                        }
                        if ((i24 & 19) == 18 && interfaceC25604n2.mo31820j()) {
                            interfaceC25604n2.mo31803I();
                            return;
                        }
                        C25661T c25661tM31983a = C25662U.m31983a(interfaceC25604n2);
                        interfaceC25604n2.mo31810P(-1224400529);
                        boolean zMo31809O = interfaceC25604n2.mo31809O(text) | interfaceC25604n2.mo31809O(baseStyle) | interfaceC25604n2.mo31814d(f11) | interfaceC25604n2.mo31815e(i14) | interfaceC25604n2.mo31809O(interfaceC4280i3);
                        String str = text;
                        C25665X c25665xScale = baseStyle;
                        int i25 = i14;
                        float f12 = f11;
                        Object objMo31795A = interfaceC25604n2.mo31795A();
                        if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                            if (C25661T.m31981a(c25661tM31983a, str, c25665xScale, 0, BoxWithConstraints.mo8235c(), 988).f88232b.f88320f > i25) {
                                c25665xScale = AMSUIKitTypographyKt.scale(c25665xScale, f12);
                            }
                            interfaceC25604n2.mo31830t(c25665xScale);
                            objMo31795A = c25665xScale;
                        }
                        interfaceC25604n2.mo31804J();
                        C23995S5.m30325b(text, interfaceC4280i3, j12, 0L, null, null, null, 0L, null, c3076h2, 0L, 0, false, 0, 0, null, (C25665X) objMo31795A, interfaceC25604n2, 0, 0, 130040);
                    }
                }, c25613qMo31819i), c25613q, ((i22 >> 12) & 14) | 3072, 6);
                interfaceC4280i4 = interfaceC4280i1115;
            }
            c3076h3 = c3076h2;
            j13 = j11;
            c25550s0M31919a0 = c25613q.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.ui.components.o
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        int iIntValue = ((Integer) obj2).intValue();
                        String str = text;
                        C25665X c25665x = baseStyle;
                        int i23 = i11;
                        int i24 = i12;
                        return AutoSizeTextKt.AutoSizeText_Xh_q3k0$lambda$0(str, c25665x, f10, i10, interfaceC4280i4, c3076h3, j13, i23, i24, (InterfaceC25604n) obj, iIntValue);
                    }
                };
            }
        }
        i13 |= C13449BR.showDescription;
        f11 = f10;
        if ((i12 & 8) != 0) {
            if ((i11 & 3072) == 0) {
                i14 = i10;
                if (c25613qMo31819i.mo31815e(i14)) {
                    i15 = C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                } else {
                    i15 = 1024;
                }
                i13 |= i15;
            }
            i16 = i12 & 16;
            if (i16 != 0) {
                if ((i11 & 24576) == 0) {
                    interfaceC4280i2 = interfaceC4280i;
                    if (c25613qMo31819i.mo31809O(interfaceC4280i2)) {
                        i17 = C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                    } else {
                        i17 = C16311C.ROLE_FLAG_EASY_TO_READ;
                    }
                    i13 |= i17;
                }
                i18 = i12 & 32;
                if (i18 != 0) {
                    if ((196608 & i11) == 0) {
                        c3076h2 = c3076h;
                        if (c25613qMo31819i.mo31809O(c3076h2)) {
                            i19 = 131072;
                        } else {
                            i19 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
                        }
                        i13 |= i19;
                    }
                    i20 = i12 & 64;
                    if (i20 != 0) {
                        if ((1572864 & i11) == 0) {
                            j11 = j10;
                            if (c25613qMo31819i.mo31816f(j11)) {
                                i21 = 1048576;
                            } else {
                                i21 = 524288;
                            }
                            i13 |= i21;
                        }
                        i22 = i13;
                        if ((599187 & i22) == 599186) {
                            if (i16 != 0) {
                                interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                            } else {
                                interfaceC4280i3 = interfaceC4280i2;
                            }
                            if (i18 != 0) {
                                c3076h2 = null;
                            }
                            if (i20 != 0) {
                                j12 = C7017y.f23612i;
                            } else {
                                j12 = j11;
                            }
                            j11 = j12;
                            InterfaceC4280i interfaceC4280i1116 = interfaceC4280i3;
                            c25613q = c25613qMo31819i;
                            C5632u.m8234a(interfaceC4280i1116, null, C1853i.m3073c(2129364244, true, new InterfaceC21238q<InterfaceC5635v, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                                @Override // p803oi.InterfaceC21238q
                                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC5635v interfaceC5635v, InterfaceC25604n interfaceC25604n2, Integer num) {
                                    invoke(interfaceC5635v, interfaceC25604n2, num.intValue());
                                    return Unit.f64582a;
                                }

                                public final void invoke(InterfaceC5635v BoxWithConstraints, InterfaceC25604n interfaceC25604n2, int i23) {
                                    int i24;
                                    C19981l.m26525g(BoxWithConstraints, "$this$BoxWithConstraints");
                                    if ((i23 & 6) == 0) {
                                        i24 = i23 | (interfaceC25604n2.mo31809O(BoxWithConstraints) ? 4 : 2);
                                    } else {
                                        i24 = i23;
                                    }
                                    if ((i24 & 19) == 18 && interfaceC25604n2.mo31820j()) {
                                        interfaceC25604n2.mo31803I();
                                        return;
                                    }
                                    C25661T c25661tM31983a = C25662U.m31983a(interfaceC25604n2);
                                    interfaceC25604n2.mo31810P(-1224400529);
                                    boolean zMo31809O = interfaceC25604n2.mo31809O(text) | interfaceC25604n2.mo31809O(baseStyle) | interfaceC25604n2.mo31814d(f11) | interfaceC25604n2.mo31815e(i14) | interfaceC25604n2.mo31809O(interfaceC4280i3);
                                    String str = text;
                                    C25665X c25665xScale = baseStyle;
                                    int i25 = i14;
                                    float f12 = f11;
                                    Object objMo31795A = interfaceC25604n2.mo31795A();
                                    if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                                        if (C25661T.m31981a(c25661tM31983a, str, c25665xScale, 0, BoxWithConstraints.mo8235c(), 988).f88232b.f88320f > i25) {
                                            c25665xScale = AMSUIKitTypographyKt.scale(c25665xScale, f12);
                                        }
                                        interfaceC25604n2.mo31830t(c25665xScale);
                                        objMo31795A = c25665xScale;
                                    }
                                    interfaceC25604n2.mo31804J();
                                    C23995S5.m30325b(text, interfaceC4280i3, j12, 0L, null, null, null, 0L, null, c3076h2, 0L, 0, false, 0, 0, null, (C25665X) objMo31795A, interfaceC25604n2, 0, 0, 130040);
                                }
                            }, c25613qMo31819i), c25613q, ((i22 >> 12) & 14) | 3072, 6);
                            interfaceC4280i4 = interfaceC4280i1116;
                        } else {
                            if (i16 != 0) {
                                interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                            } else {
                                interfaceC4280i3 = interfaceC4280i2;
                            }
                            if (i18 != 0) {
                                c3076h2 = null;
                            }
                            if (i20 != 0) {
                                j12 = C7017y.f23612i;
                            } else {
                                j12 = j11;
                            }
                            j11 = j12;
                            InterfaceC4280i interfaceC4280i1117 = interfaceC4280i3;
                            c25613q = c25613qMo31819i;
                            C5632u.m8234a(interfaceC4280i1117, null, C1853i.m3073c(2129364244, true, new InterfaceC21238q<InterfaceC5635v, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                                @Override // p803oi.InterfaceC21238q
                                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC5635v interfaceC5635v, InterfaceC25604n interfaceC25604n2, Integer num) {
                                    invoke(interfaceC5635v, interfaceC25604n2, num.intValue());
                                    return Unit.f64582a;
                                }

                                public final void invoke(InterfaceC5635v BoxWithConstraints, InterfaceC25604n interfaceC25604n2, int i23) {
                                    int i24;
                                    C19981l.m26525g(BoxWithConstraints, "$this$BoxWithConstraints");
                                    if ((i23 & 6) == 0) {
                                        i24 = i23 | (interfaceC25604n2.mo31809O(BoxWithConstraints) ? 4 : 2);
                                    } else {
                                        i24 = i23;
                                    }
                                    if ((i24 & 19) == 18 && interfaceC25604n2.mo31820j()) {
                                        interfaceC25604n2.mo31803I();
                                        return;
                                    }
                                    C25661T c25661tM31983a = C25662U.m31983a(interfaceC25604n2);
                                    interfaceC25604n2.mo31810P(-1224400529);
                                    boolean zMo31809O = interfaceC25604n2.mo31809O(text) | interfaceC25604n2.mo31809O(baseStyle) | interfaceC25604n2.mo31814d(f11) | interfaceC25604n2.mo31815e(i14) | interfaceC25604n2.mo31809O(interfaceC4280i3);
                                    String str = text;
                                    C25665X c25665xScale = baseStyle;
                                    int i25 = i14;
                                    float f12 = f11;
                                    Object objMo31795A = interfaceC25604n2.mo31795A();
                                    if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                                        if (C25661T.m31981a(c25661tM31983a, str, c25665xScale, 0, BoxWithConstraints.mo8235c(), 988).f88232b.f88320f > i25) {
                                            c25665xScale = AMSUIKitTypographyKt.scale(c25665xScale, f12);
                                        }
                                        interfaceC25604n2.mo31830t(c25665xScale);
                                        objMo31795A = c25665xScale;
                                    }
                                    interfaceC25604n2.mo31804J();
                                    C23995S5.m30325b(text, interfaceC4280i3, j12, 0L, null, null, null, 0L, null, c3076h2, 0L, 0, false, 0, 0, null, (C25665X) objMo31795A, interfaceC25604n2, 0, 0, 130040);
                                }
                            }, c25613qMo31819i), c25613q, ((i22 >> 12) & 14) | 3072, 6);
                            interfaceC4280i4 = interfaceC4280i1117;
                        }
                        c3076h3 = c3076h2;
                        j13 = j11;
                        c25550s0M31919a0 = c25613q.m31919a0();
                        if (c25550s0M31919a0 != null) {
                            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.ui.components.o
                                @Override // p803oi.InterfaceC21237p
                                public final Object invoke(Object obj, Object obj2) {
                                    int iIntValue = ((Integer) obj2).intValue();
                                    String str = text;
                                    C25665X c25665x = baseStyle;
                                    int i23 = i11;
                                    int i24 = i12;
                                    return AutoSizeTextKt.AutoSizeText_Xh_q3k0$lambda$0(str, c25665x, f10, i10, interfaceC4280i4, c3076h3, j13, i23, i24, (InterfaceC25604n) obj, iIntValue);
                                }
                            };
                        }
                    }
                    i13 |= 1572864;
                    j11 = j10;
                    i22 = i13;
                    if ((599187 & i22) == 599186) {
                        if (i16 != 0) {
                            interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                        } else {
                            interfaceC4280i3 = interfaceC4280i2;
                        }
                        if (i18 != 0) {
                            c3076h2 = null;
                        }
                        if (i20 != 0) {
                            j12 = C7017y.f23612i;
                        } else {
                            j12 = j11;
                        }
                        j11 = j12;
                        InterfaceC4280i interfaceC4280i1118 = interfaceC4280i3;
                        c25613q = c25613qMo31819i;
                        C5632u.m8234a(interfaceC4280i1118, null, C1853i.m3073c(2129364244, true, new InterfaceC21238q<InterfaceC5635v, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                            @Override // p803oi.InterfaceC21238q
                            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC5635v interfaceC5635v, InterfaceC25604n interfaceC25604n2, Integer num) {
                                invoke(interfaceC5635v, interfaceC25604n2, num.intValue());
                                return Unit.f64582a;
                            }

                            public final void invoke(InterfaceC5635v BoxWithConstraints, InterfaceC25604n interfaceC25604n2, int i23) {
                                int i24;
                                C19981l.m26525g(BoxWithConstraints, "$this$BoxWithConstraints");
                                if ((i23 & 6) == 0) {
                                    i24 = i23 | (interfaceC25604n2.mo31809O(BoxWithConstraints) ? 4 : 2);
                                } else {
                                    i24 = i23;
                                }
                                if ((i24 & 19) == 18 && interfaceC25604n2.mo31820j()) {
                                    interfaceC25604n2.mo31803I();
                                    return;
                                }
                                C25661T c25661tM31983a = C25662U.m31983a(interfaceC25604n2);
                                interfaceC25604n2.mo31810P(-1224400529);
                                boolean zMo31809O = interfaceC25604n2.mo31809O(text) | interfaceC25604n2.mo31809O(baseStyle) | interfaceC25604n2.mo31814d(f11) | interfaceC25604n2.mo31815e(i14) | interfaceC25604n2.mo31809O(interfaceC4280i3);
                                String str = text;
                                C25665X c25665xScale = baseStyle;
                                int i25 = i14;
                                float f12 = f11;
                                Object objMo31795A = interfaceC25604n2.mo31795A();
                                if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                                    if (C25661T.m31981a(c25661tM31983a, str, c25665xScale, 0, BoxWithConstraints.mo8235c(), 988).f88232b.f88320f > i25) {
                                        c25665xScale = AMSUIKitTypographyKt.scale(c25665xScale, f12);
                                    }
                                    interfaceC25604n2.mo31830t(c25665xScale);
                                    objMo31795A = c25665xScale;
                                }
                                interfaceC25604n2.mo31804J();
                                C23995S5.m30325b(text, interfaceC4280i3, j12, 0L, null, null, null, 0L, null, c3076h2, 0L, 0, false, 0, 0, null, (C25665X) objMo31795A, interfaceC25604n2, 0, 0, 130040);
                            }
                        }, c25613qMo31819i), c25613q, ((i22 >> 12) & 14) | 3072, 6);
                        interfaceC4280i4 = interfaceC4280i1118;
                    } else {
                        if (i16 != 0) {
                            interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                        } else {
                            interfaceC4280i3 = interfaceC4280i2;
                        }
                        if (i18 != 0) {
                            c3076h2 = null;
                        }
                        if (i20 != 0) {
                            j12 = C7017y.f23612i;
                        } else {
                            j12 = j11;
                        }
                        j11 = j12;
                        InterfaceC4280i interfaceC4280i1119 = interfaceC4280i3;
                        c25613q = c25613qMo31819i;
                        C5632u.m8234a(interfaceC4280i1119, null, C1853i.m3073c(2129364244, true, new InterfaceC21238q<InterfaceC5635v, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                            @Override // p803oi.InterfaceC21238q
                            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC5635v interfaceC5635v, InterfaceC25604n interfaceC25604n2, Integer num) {
                                invoke(interfaceC5635v, interfaceC25604n2, num.intValue());
                                return Unit.f64582a;
                            }

                            public final void invoke(InterfaceC5635v BoxWithConstraints, InterfaceC25604n interfaceC25604n2, int i23) {
                                int i24;
                                C19981l.m26525g(BoxWithConstraints, "$this$BoxWithConstraints");
                                if ((i23 & 6) == 0) {
                                    i24 = i23 | (interfaceC25604n2.mo31809O(BoxWithConstraints) ? 4 : 2);
                                } else {
                                    i24 = i23;
                                }
                                if ((i24 & 19) == 18 && interfaceC25604n2.mo31820j()) {
                                    interfaceC25604n2.mo31803I();
                                    return;
                                }
                                C25661T c25661tM31983a = C25662U.m31983a(interfaceC25604n2);
                                interfaceC25604n2.mo31810P(-1224400529);
                                boolean zMo31809O = interfaceC25604n2.mo31809O(text) | interfaceC25604n2.mo31809O(baseStyle) | interfaceC25604n2.mo31814d(f11) | interfaceC25604n2.mo31815e(i14) | interfaceC25604n2.mo31809O(interfaceC4280i3);
                                String str = text;
                                C25665X c25665xScale = baseStyle;
                                int i25 = i14;
                                float f12 = f11;
                                Object objMo31795A = interfaceC25604n2.mo31795A();
                                if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                                    if (C25661T.m31981a(c25661tM31983a, str, c25665xScale, 0, BoxWithConstraints.mo8235c(), 988).f88232b.f88320f > i25) {
                                        c25665xScale = AMSUIKitTypographyKt.scale(c25665xScale, f12);
                                    }
                                    interfaceC25604n2.mo31830t(c25665xScale);
                                    objMo31795A = c25665xScale;
                                }
                                interfaceC25604n2.mo31804J();
                                C23995S5.m30325b(text, interfaceC4280i3, j12, 0L, null, null, null, 0L, null, c3076h2, 0L, 0, false, 0, 0, null, (C25665X) objMo31795A, interfaceC25604n2, 0, 0, 130040);
                            }
                        }, c25613qMo31819i), c25613q, ((i22 >> 12) & 14) | 3072, 6);
                        interfaceC4280i4 = interfaceC4280i1119;
                    }
                    c3076h3 = c3076h2;
                    j13 = j11;
                    c25550s0M31919a0 = c25613q.m31919a0();
                    if (c25550s0M31919a0 != null) {
                        c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.ui.components.o
                            @Override // p803oi.InterfaceC21237p
                            public final Object invoke(Object obj, Object obj2) {
                                int iIntValue = ((Integer) obj2).intValue();
                                String str = text;
                                C25665X c25665x = baseStyle;
                                int i23 = i11;
                                int i24 = i12;
                                return AutoSizeTextKt.AutoSizeText_Xh_q3k0$lambda$0(str, c25665x, f10, i10, interfaceC4280i4, c3076h3, j13, i23, i24, (InterfaceC25604n) obj, iIntValue);
                            }
                        };
                    }
                }
                i13 |= 196608;
                c3076h2 = c3076h;
                i20 = i12 & 64;
                if (i20 != 0) {
                    if ((1572864 & i11) == 0) {
                        j11 = j10;
                        if (c25613qMo31819i.mo31816f(j11)) {
                            i21 = 1048576;
                        } else {
                            i21 = 524288;
                        }
                        i13 |= i21;
                    }
                    i22 = i13;
                    if ((599187 & i22) == 599186) {
                        if (i16 != 0) {
                            interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                        } else {
                            interfaceC4280i3 = interfaceC4280i2;
                        }
                        if (i18 != 0) {
                            c3076h2 = null;
                        }
                        if (i20 != 0) {
                            j12 = C7017y.f23612i;
                        } else {
                            j12 = j11;
                        }
                        j11 = j12;
                        InterfaceC4280i interfaceC4280i11110 = interfaceC4280i3;
                        c25613q = c25613qMo31819i;
                        C5632u.m8234a(interfaceC4280i11110, null, C1853i.m3073c(2129364244, true, new InterfaceC21238q<InterfaceC5635v, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                            @Override // p803oi.InterfaceC21238q
                            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC5635v interfaceC5635v, InterfaceC25604n interfaceC25604n2, Integer num) {
                                invoke(interfaceC5635v, interfaceC25604n2, num.intValue());
                                return Unit.f64582a;
                            }

                            public final void invoke(InterfaceC5635v BoxWithConstraints, InterfaceC25604n interfaceC25604n2, int i23) {
                                int i24;
                                C19981l.m26525g(BoxWithConstraints, "$this$BoxWithConstraints");
                                if ((i23 & 6) == 0) {
                                    i24 = i23 | (interfaceC25604n2.mo31809O(BoxWithConstraints) ? 4 : 2);
                                } else {
                                    i24 = i23;
                                }
                                if ((i24 & 19) == 18 && interfaceC25604n2.mo31820j()) {
                                    interfaceC25604n2.mo31803I();
                                    return;
                                }
                                C25661T c25661tM31983a = C25662U.m31983a(interfaceC25604n2);
                                interfaceC25604n2.mo31810P(-1224400529);
                                boolean zMo31809O = interfaceC25604n2.mo31809O(text) | interfaceC25604n2.mo31809O(baseStyle) | interfaceC25604n2.mo31814d(f11) | interfaceC25604n2.mo31815e(i14) | interfaceC25604n2.mo31809O(interfaceC4280i3);
                                String str = text;
                                C25665X c25665xScale = baseStyle;
                                int i25 = i14;
                                float f12 = f11;
                                Object objMo31795A = interfaceC25604n2.mo31795A();
                                if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                                    if (C25661T.m31981a(c25661tM31983a, str, c25665xScale, 0, BoxWithConstraints.mo8235c(), 988).f88232b.f88320f > i25) {
                                        c25665xScale = AMSUIKitTypographyKt.scale(c25665xScale, f12);
                                    }
                                    interfaceC25604n2.mo31830t(c25665xScale);
                                    objMo31795A = c25665xScale;
                                }
                                interfaceC25604n2.mo31804J();
                                C23995S5.m30325b(text, interfaceC4280i3, j12, 0L, null, null, null, 0L, null, c3076h2, 0L, 0, false, 0, 0, null, (C25665X) objMo31795A, interfaceC25604n2, 0, 0, 130040);
                            }
                        }, c25613qMo31819i), c25613q, ((i22 >> 12) & 14) | 3072, 6);
                        interfaceC4280i4 = interfaceC4280i11110;
                    } else {
                        if (i16 != 0) {
                            interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                        } else {
                            interfaceC4280i3 = interfaceC4280i2;
                        }
                        if (i18 != 0) {
                            c3076h2 = null;
                        }
                        if (i20 != 0) {
                            j12 = C7017y.f23612i;
                        } else {
                            j12 = j11;
                        }
                        j11 = j12;
                        InterfaceC4280i interfaceC4280i11111 = interfaceC4280i3;
                        c25613q = c25613qMo31819i;
                        C5632u.m8234a(interfaceC4280i11111, null, C1853i.m3073c(2129364244, true, new InterfaceC21238q<InterfaceC5635v, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                            @Override // p803oi.InterfaceC21238q
                            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC5635v interfaceC5635v, InterfaceC25604n interfaceC25604n2, Integer num) {
                                invoke(interfaceC5635v, interfaceC25604n2, num.intValue());
                                return Unit.f64582a;
                            }

                            public final void invoke(InterfaceC5635v BoxWithConstraints, InterfaceC25604n interfaceC25604n2, int i23) {
                                int i24;
                                C19981l.m26525g(BoxWithConstraints, "$this$BoxWithConstraints");
                                if ((i23 & 6) == 0) {
                                    i24 = i23 | (interfaceC25604n2.mo31809O(BoxWithConstraints) ? 4 : 2);
                                } else {
                                    i24 = i23;
                                }
                                if ((i24 & 19) == 18 && interfaceC25604n2.mo31820j()) {
                                    interfaceC25604n2.mo31803I();
                                    return;
                                }
                                C25661T c25661tM31983a = C25662U.m31983a(interfaceC25604n2);
                                interfaceC25604n2.mo31810P(-1224400529);
                                boolean zMo31809O = interfaceC25604n2.mo31809O(text) | interfaceC25604n2.mo31809O(baseStyle) | interfaceC25604n2.mo31814d(f11) | interfaceC25604n2.mo31815e(i14) | interfaceC25604n2.mo31809O(interfaceC4280i3);
                                String str = text;
                                C25665X c25665xScale = baseStyle;
                                int i25 = i14;
                                float f12 = f11;
                                Object objMo31795A = interfaceC25604n2.mo31795A();
                                if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                                    if (C25661T.m31981a(c25661tM31983a, str, c25665xScale, 0, BoxWithConstraints.mo8235c(), 988).f88232b.f88320f > i25) {
                                        c25665xScale = AMSUIKitTypographyKt.scale(c25665xScale, f12);
                                    }
                                    interfaceC25604n2.mo31830t(c25665xScale);
                                    objMo31795A = c25665xScale;
                                }
                                interfaceC25604n2.mo31804J();
                                C23995S5.m30325b(text, interfaceC4280i3, j12, 0L, null, null, null, 0L, null, c3076h2, 0L, 0, false, 0, 0, null, (C25665X) objMo31795A, interfaceC25604n2, 0, 0, 130040);
                            }
                        }, c25613qMo31819i), c25613q, ((i22 >> 12) & 14) | 3072, 6);
                        interfaceC4280i4 = interfaceC4280i11111;
                    }
                    c3076h3 = c3076h2;
                    j13 = j11;
                    c25550s0M31919a0 = c25613q.m31919a0();
                    if (c25550s0M31919a0 != null) {
                        c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.ui.components.o
                            @Override // p803oi.InterfaceC21237p
                            public final Object invoke(Object obj, Object obj2) {
                                int iIntValue = ((Integer) obj2).intValue();
                                String str = text;
                                C25665X c25665x = baseStyle;
                                int i23 = i11;
                                int i24 = i12;
                                return AutoSizeTextKt.AutoSizeText_Xh_q3k0$lambda$0(str, c25665x, f10, i10, interfaceC4280i4, c3076h3, j13, i23, i24, (InterfaceC25604n) obj, iIntValue);
                            }
                        };
                    }
                }
                i13 |= 1572864;
                j11 = j10;
                i22 = i13;
                if ((599187 & i22) == 599186) {
                    if (i16 != 0) {
                        interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                    } else {
                        interfaceC4280i3 = interfaceC4280i2;
                    }
                    if (i18 != 0) {
                        c3076h2 = null;
                    }
                    if (i20 != 0) {
                        j12 = C7017y.f23612i;
                    } else {
                        j12 = j11;
                    }
                    j11 = j12;
                    InterfaceC4280i interfaceC4280i11112 = interfaceC4280i3;
                    c25613q = c25613qMo31819i;
                    C5632u.m8234a(interfaceC4280i11112, null, C1853i.m3073c(2129364244, true, new InterfaceC21238q<InterfaceC5635v, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                        @Override // p803oi.InterfaceC21238q
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC5635v interfaceC5635v, InterfaceC25604n interfaceC25604n2, Integer num) {
                            invoke(interfaceC5635v, interfaceC25604n2, num.intValue());
                            return Unit.f64582a;
                        }

                        public final void invoke(InterfaceC5635v BoxWithConstraints, InterfaceC25604n interfaceC25604n2, int i23) {
                            int i24;
                            C19981l.m26525g(BoxWithConstraints, "$this$BoxWithConstraints");
                            if ((i23 & 6) == 0) {
                                i24 = i23 | (interfaceC25604n2.mo31809O(BoxWithConstraints) ? 4 : 2);
                            } else {
                                i24 = i23;
                            }
                            if ((i24 & 19) == 18 && interfaceC25604n2.mo31820j()) {
                                interfaceC25604n2.mo31803I();
                                return;
                            }
                            C25661T c25661tM31983a = C25662U.m31983a(interfaceC25604n2);
                            interfaceC25604n2.mo31810P(-1224400529);
                            boolean zMo31809O = interfaceC25604n2.mo31809O(text) | interfaceC25604n2.mo31809O(baseStyle) | interfaceC25604n2.mo31814d(f11) | interfaceC25604n2.mo31815e(i14) | interfaceC25604n2.mo31809O(interfaceC4280i3);
                            String str = text;
                            C25665X c25665xScale = baseStyle;
                            int i25 = i14;
                            float f12 = f11;
                            Object objMo31795A = interfaceC25604n2.mo31795A();
                            if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                                if (C25661T.m31981a(c25661tM31983a, str, c25665xScale, 0, BoxWithConstraints.mo8235c(), 988).f88232b.f88320f > i25) {
                                    c25665xScale = AMSUIKitTypographyKt.scale(c25665xScale, f12);
                                }
                                interfaceC25604n2.mo31830t(c25665xScale);
                                objMo31795A = c25665xScale;
                            }
                            interfaceC25604n2.mo31804J();
                            C23995S5.m30325b(text, interfaceC4280i3, j12, 0L, null, null, null, 0L, null, c3076h2, 0L, 0, false, 0, 0, null, (C25665X) objMo31795A, interfaceC25604n2, 0, 0, 130040);
                        }
                    }, c25613qMo31819i), c25613q, ((i22 >> 12) & 14) | 3072, 6);
                    interfaceC4280i4 = interfaceC4280i11112;
                } else {
                    if (i16 != 0) {
                        interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                    } else {
                        interfaceC4280i3 = interfaceC4280i2;
                    }
                    if (i18 != 0) {
                        c3076h2 = null;
                    }
                    if (i20 != 0) {
                        j12 = C7017y.f23612i;
                    } else {
                        j12 = j11;
                    }
                    j11 = j12;
                    InterfaceC4280i interfaceC4280i11113 = interfaceC4280i3;
                    c25613q = c25613qMo31819i;
                    C5632u.m8234a(interfaceC4280i11113, null, C1853i.m3073c(2129364244, true, new InterfaceC21238q<InterfaceC5635v, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                        @Override // p803oi.InterfaceC21238q
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC5635v interfaceC5635v, InterfaceC25604n interfaceC25604n2, Integer num) {
                            invoke(interfaceC5635v, interfaceC25604n2, num.intValue());
                            return Unit.f64582a;
                        }

                        public final void invoke(InterfaceC5635v BoxWithConstraints, InterfaceC25604n interfaceC25604n2, int i23) {
                            int i24;
                            C19981l.m26525g(BoxWithConstraints, "$this$BoxWithConstraints");
                            if ((i23 & 6) == 0) {
                                i24 = i23 | (interfaceC25604n2.mo31809O(BoxWithConstraints) ? 4 : 2);
                            } else {
                                i24 = i23;
                            }
                            if ((i24 & 19) == 18 && interfaceC25604n2.mo31820j()) {
                                interfaceC25604n2.mo31803I();
                                return;
                            }
                            C25661T c25661tM31983a = C25662U.m31983a(interfaceC25604n2);
                            interfaceC25604n2.mo31810P(-1224400529);
                            boolean zMo31809O = interfaceC25604n2.mo31809O(text) | interfaceC25604n2.mo31809O(baseStyle) | interfaceC25604n2.mo31814d(f11) | interfaceC25604n2.mo31815e(i14) | interfaceC25604n2.mo31809O(interfaceC4280i3);
                            String str = text;
                            C25665X c25665xScale = baseStyle;
                            int i25 = i14;
                            float f12 = f11;
                            Object objMo31795A = interfaceC25604n2.mo31795A();
                            if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                                if (C25661T.m31981a(c25661tM31983a, str, c25665xScale, 0, BoxWithConstraints.mo8235c(), 988).f88232b.f88320f > i25) {
                                    c25665xScale = AMSUIKitTypographyKt.scale(c25665xScale, f12);
                                }
                                interfaceC25604n2.mo31830t(c25665xScale);
                                objMo31795A = c25665xScale;
                            }
                            interfaceC25604n2.mo31804J();
                            C23995S5.m30325b(text, interfaceC4280i3, j12, 0L, null, null, null, 0L, null, c3076h2, 0L, 0, false, 0, 0, null, (C25665X) objMo31795A, interfaceC25604n2, 0, 0, 130040);
                        }
                    }, c25613qMo31819i), c25613q, ((i22 >> 12) & 14) | 3072, 6);
                    interfaceC4280i4 = interfaceC4280i11113;
                }
                c3076h3 = c3076h2;
                j13 = j11;
                c25550s0M31919a0 = c25613q.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.ui.components.o
                        @Override // p803oi.InterfaceC21237p
                        public final Object invoke(Object obj, Object obj2) {
                            int iIntValue = ((Integer) obj2).intValue();
                            String str = text;
                            C25665X c25665x = baseStyle;
                            int i23 = i11;
                            int i24 = i12;
                            return AutoSizeTextKt.AutoSizeText_Xh_q3k0$lambda$0(str, c25665x, f10, i10, interfaceC4280i4, c3076h3, j13, i23, i24, (InterfaceC25604n) obj, iIntValue);
                        }
                    };
                }
            }
            i13 |= 24576;
            interfaceC4280i2 = interfaceC4280i;
            i18 = i12 & 32;
            if (i18 != 0) {
                if ((196608 & i11) == 0) {
                    c3076h2 = c3076h;
                    if (c25613qMo31819i.mo31809O(c3076h2)) {
                        i19 = 131072;
                    } else {
                        i19 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    }
                    i13 |= i19;
                }
                i20 = i12 & 64;
                if (i20 != 0) {
                    if ((1572864 & i11) == 0) {
                        j11 = j10;
                        if (c25613qMo31819i.mo31816f(j11)) {
                            i21 = 1048576;
                        } else {
                            i21 = 524288;
                        }
                        i13 |= i21;
                    }
                    i22 = i13;
                    if ((599187 & i22) == 599186) {
                        if (i16 != 0) {
                            interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                        } else {
                            interfaceC4280i3 = interfaceC4280i2;
                        }
                        if (i18 != 0) {
                            c3076h2 = null;
                        }
                        if (i20 != 0) {
                            j12 = C7017y.f23612i;
                        } else {
                            j12 = j11;
                        }
                        j11 = j12;
                        InterfaceC4280i interfaceC4280i11114 = interfaceC4280i3;
                        c25613q = c25613qMo31819i;
                        C5632u.m8234a(interfaceC4280i11114, null, C1853i.m3073c(2129364244, true, new InterfaceC21238q<InterfaceC5635v, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                            @Override // p803oi.InterfaceC21238q
                            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC5635v interfaceC5635v, InterfaceC25604n interfaceC25604n2, Integer num) {
                                invoke(interfaceC5635v, interfaceC25604n2, num.intValue());
                                return Unit.f64582a;
                            }

                            public final void invoke(InterfaceC5635v BoxWithConstraints, InterfaceC25604n interfaceC25604n2, int i23) {
                                int i24;
                                C19981l.m26525g(BoxWithConstraints, "$this$BoxWithConstraints");
                                if ((i23 & 6) == 0) {
                                    i24 = i23 | (interfaceC25604n2.mo31809O(BoxWithConstraints) ? 4 : 2);
                                } else {
                                    i24 = i23;
                                }
                                if ((i24 & 19) == 18 && interfaceC25604n2.mo31820j()) {
                                    interfaceC25604n2.mo31803I();
                                    return;
                                }
                                C25661T c25661tM31983a = C25662U.m31983a(interfaceC25604n2);
                                interfaceC25604n2.mo31810P(-1224400529);
                                boolean zMo31809O = interfaceC25604n2.mo31809O(text) | interfaceC25604n2.mo31809O(baseStyle) | interfaceC25604n2.mo31814d(f11) | interfaceC25604n2.mo31815e(i14) | interfaceC25604n2.mo31809O(interfaceC4280i3);
                                String str = text;
                                C25665X c25665xScale = baseStyle;
                                int i25 = i14;
                                float f12 = f11;
                                Object objMo31795A = interfaceC25604n2.mo31795A();
                                if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                                    if (C25661T.m31981a(c25661tM31983a, str, c25665xScale, 0, BoxWithConstraints.mo8235c(), 988).f88232b.f88320f > i25) {
                                        c25665xScale = AMSUIKitTypographyKt.scale(c25665xScale, f12);
                                    }
                                    interfaceC25604n2.mo31830t(c25665xScale);
                                    objMo31795A = c25665xScale;
                                }
                                interfaceC25604n2.mo31804J();
                                C23995S5.m30325b(text, interfaceC4280i3, j12, 0L, null, null, null, 0L, null, c3076h2, 0L, 0, false, 0, 0, null, (C25665X) objMo31795A, interfaceC25604n2, 0, 0, 130040);
                            }
                        }, c25613qMo31819i), c25613q, ((i22 >> 12) & 14) | 3072, 6);
                        interfaceC4280i4 = interfaceC4280i11114;
                    } else {
                        if (i16 != 0) {
                            interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                        } else {
                            interfaceC4280i3 = interfaceC4280i2;
                        }
                        if (i18 != 0) {
                            c3076h2 = null;
                        }
                        if (i20 != 0) {
                            j12 = C7017y.f23612i;
                        } else {
                            j12 = j11;
                        }
                        j11 = j12;
                        InterfaceC4280i interfaceC4280i11115 = interfaceC4280i3;
                        c25613q = c25613qMo31819i;
                        C5632u.m8234a(interfaceC4280i11115, null, C1853i.m3073c(2129364244, true, new InterfaceC21238q<InterfaceC5635v, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                            @Override // p803oi.InterfaceC21238q
                            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC5635v interfaceC5635v, InterfaceC25604n interfaceC25604n2, Integer num) {
                                invoke(interfaceC5635v, interfaceC25604n2, num.intValue());
                                return Unit.f64582a;
                            }

                            public final void invoke(InterfaceC5635v BoxWithConstraints, InterfaceC25604n interfaceC25604n2, int i23) {
                                int i24;
                                C19981l.m26525g(BoxWithConstraints, "$this$BoxWithConstraints");
                                if ((i23 & 6) == 0) {
                                    i24 = i23 | (interfaceC25604n2.mo31809O(BoxWithConstraints) ? 4 : 2);
                                } else {
                                    i24 = i23;
                                }
                                if ((i24 & 19) == 18 && interfaceC25604n2.mo31820j()) {
                                    interfaceC25604n2.mo31803I();
                                    return;
                                }
                                C25661T c25661tM31983a = C25662U.m31983a(interfaceC25604n2);
                                interfaceC25604n2.mo31810P(-1224400529);
                                boolean zMo31809O = interfaceC25604n2.mo31809O(text) | interfaceC25604n2.mo31809O(baseStyle) | interfaceC25604n2.mo31814d(f11) | interfaceC25604n2.mo31815e(i14) | interfaceC25604n2.mo31809O(interfaceC4280i3);
                                String str = text;
                                C25665X c25665xScale = baseStyle;
                                int i25 = i14;
                                float f12 = f11;
                                Object objMo31795A = interfaceC25604n2.mo31795A();
                                if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                                    if (C25661T.m31981a(c25661tM31983a, str, c25665xScale, 0, BoxWithConstraints.mo8235c(), 988).f88232b.f88320f > i25) {
                                        c25665xScale = AMSUIKitTypographyKt.scale(c25665xScale, f12);
                                    }
                                    interfaceC25604n2.mo31830t(c25665xScale);
                                    objMo31795A = c25665xScale;
                                }
                                interfaceC25604n2.mo31804J();
                                C23995S5.m30325b(text, interfaceC4280i3, j12, 0L, null, null, null, 0L, null, c3076h2, 0L, 0, false, 0, 0, null, (C25665X) objMo31795A, interfaceC25604n2, 0, 0, 130040);
                            }
                        }, c25613qMo31819i), c25613q, ((i22 >> 12) & 14) | 3072, 6);
                        interfaceC4280i4 = interfaceC4280i11115;
                    }
                    c3076h3 = c3076h2;
                    j13 = j11;
                    c25550s0M31919a0 = c25613q.m31919a0();
                    if (c25550s0M31919a0 != null) {
                        c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.ui.components.o
                            @Override // p803oi.InterfaceC21237p
                            public final Object invoke(Object obj, Object obj2) {
                                int iIntValue = ((Integer) obj2).intValue();
                                String str = text;
                                C25665X c25665x = baseStyle;
                                int i23 = i11;
                                int i24 = i12;
                                return AutoSizeTextKt.AutoSizeText_Xh_q3k0$lambda$0(str, c25665x, f10, i10, interfaceC4280i4, c3076h3, j13, i23, i24, (InterfaceC25604n) obj, iIntValue);
                            }
                        };
                    }
                }
                i13 |= 1572864;
                j11 = j10;
                i22 = i13;
                if ((599187 & i22) == 599186) {
                    if (i16 != 0) {
                        interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                    } else {
                        interfaceC4280i3 = interfaceC4280i2;
                    }
                    if (i18 != 0) {
                        c3076h2 = null;
                    }
                    if (i20 != 0) {
                        j12 = C7017y.f23612i;
                    } else {
                        j12 = j11;
                    }
                    j11 = j12;
                    InterfaceC4280i interfaceC4280i11116 = interfaceC4280i3;
                    c25613q = c25613qMo31819i;
                    C5632u.m8234a(interfaceC4280i11116, null, C1853i.m3073c(2129364244, true, new InterfaceC21238q<InterfaceC5635v, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                        @Override // p803oi.InterfaceC21238q
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC5635v interfaceC5635v, InterfaceC25604n interfaceC25604n2, Integer num) {
                            invoke(interfaceC5635v, interfaceC25604n2, num.intValue());
                            return Unit.f64582a;
                        }

                        public final void invoke(InterfaceC5635v BoxWithConstraints, InterfaceC25604n interfaceC25604n2, int i23) {
                            int i24;
                            C19981l.m26525g(BoxWithConstraints, "$this$BoxWithConstraints");
                            if ((i23 & 6) == 0) {
                                i24 = i23 | (interfaceC25604n2.mo31809O(BoxWithConstraints) ? 4 : 2);
                            } else {
                                i24 = i23;
                            }
                            if ((i24 & 19) == 18 && interfaceC25604n2.mo31820j()) {
                                interfaceC25604n2.mo31803I();
                                return;
                            }
                            C25661T c25661tM31983a = C25662U.m31983a(interfaceC25604n2);
                            interfaceC25604n2.mo31810P(-1224400529);
                            boolean zMo31809O = interfaceC25604n2.mo31809O(text) | interfaceC25604n2.mo31809O(baseStyle) | interfaceC25604n2.mo31814d(f11) | interfaceC25604n2.mo31815e(i14) | interfaceC25604n2.mo31809O(interfaceC4280i3);
                            String str = text;
                            C25665X c25665xScale = baseStyle;
                            int i25 = i14;
                            float f12 = f11;
                            Object objMo31795A = interfaceC25604n2.mo31795A();
                            if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                                if (C25661T.m31981a(c25661tM31983a, str, c25665xScale, 0, BoxWithConstraints.mo8235c(), 988).f88232b.f88320f > i25) {
                                    c25665xScale = AMSUIKitTypographyKt.scale(c25665xScale, f12);
                                }
                                interfaceC25604n2.mo31830t(c25665xScale);
                                objMo31795A = c25665xScale;
                            }
                            interfaceC25604n2.mo31804J();
                            C23995S5.m30325b(text, interfaceC4280i3, j12, 0L, null, null, null, 0L, null, c3076h2, 0L, 0, false, 0, 0, null, (C25665X) objMo31795A, interfaceC25604n2, 0, 0, 130040);
                        }
                    }, c25613qMo31819i), c25613q, ((i22 >> 12) & 14) | 3072, 6);
                    interfaceC4280i4 = interfaceC4280i11116;
                } else {
                    if (i16 != 0) {
                        interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                    } else {
                        interfaceC4280i3 = interfaceC4280i2;
                    }
                    if (i18 != 0) {
                        c3076h2 = null;
                    }
                    if (i20 != 0) {
                        j12 = C7017y.f23612i;
                    } else {
                        j12 = j11;
                    }
                    j11 = j12;
                    InterfaceC4280i interfaceC4280i11117 = interfaceC4280i3;
                    c25613q = c25613qMo31819i;
                    C5632u.m8234a(interfaceC4280i11117, null, C1853i.m3073c(2129364244, true, new InterfaceC21238q<InterfaceC5635v, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                        @Override // p803oi.InterfaceC21238q
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC5635v interfaceC5635v, InterfaceC25604n interfaceC25604n2, Integer num) {
                            invoke(interfaceC5635v, interfaceC25604n2, num.intValue());
                            return Unit.f64582a;
                        }

                        public final void invoke(InterfaceC5635v BoxWithConstraints, InterfaceC25604n interfaceC25604n2, int i23) {
                            int i24;
                            C19981l.m26525g(BoxWithConstraints, "$this$BoxWithConstraints");
                            if ((i23 & 6) == 0) {
                                i24 = i23 | (interfaceC25604n2.mo31809O(BoxWithConstraints) ? 4 : 2);
                            } else {
                                i24 = i23;
                            }
                            if ((i24 & 19) == 18 && interfaceC25604n2.mo31820j()) {
                                interfaceC25604n2.mo31803I();
                                return;
                            }
                            C25661T c25661tM31983a = C25662U.m31983a(interfaceC25604n2);
                            interfaceC25604n2.mo31810P(-1224400529);
                            boolean zMo31809O = interfaceC25604n2.mo31809O(text) | interfaceC25604n2.mo31809O(baseStyle) | interfaceC25604n2.mo31814d(f11) | interfaceC25604n2.mo31815e(i14) | interfaceC25604n2.mo31809O(interfaceC4280i3);
                            String str = text;
                            C25665X c25665xScale = baseStyle;
                            int i25 = i14;
                            float f12 = f11;
                            Object objMo31795A = interfaceC25604n2.mo31795A();
                            if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                                if (C25661T.m31981a(c25661tM31983a, str, c25665xScale, 0, BoxWithConstraints.mo8235c(), 988).f88232b.f88320f > i25) {
                                    c25665xScale = AMSUIKitTypographyKt.scale(c25665xScale, f12);
                                }
                                interfaceC25604n2.mo31830t(c25665xScale);
                                objMo31795A = c25665xScale;
                            }
                            interfaceC25604n2.mo31804J();
                            C23995S5.m30325b(text, interfaceC4280i3, j12, 0L, null, null, null, 0L, null, c3076h2, 0L, 0, false, 0, 0, null, (C25665X) objMo31795A, interfaceC25604n2, 0, 0, 130040);
                        }
                    }, c25613qMo31819i), c25613q, ((i22 >> 12) & 14) | 3072, 6);
                    interfaceC4280i4 = interfaceC4280i11117;
                }
                c3076h3 = c3076h2;
                j13 = j11;
                c25550s0M31919a0 = c25613q.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.ui.components.o
                        @Override // p803oi.InterfaceC21237p
                        public final Object invoke(Object obj, Object obj2) {
                            int iIntValue = ((Integer) obj2).intValue();
                            String str = text;
                            C25665X c25665x = baseStyle;
                            int i23 = i11;
                            int i24 = i12;
                            return AutoSizeTextKt.AutoSizeText_Xh_q3k0$lambda$0(str, c25665x, f10, i10, interfaceC4280i4, c3076h3, j13, i23, i24, (InterfaceC25604n) obj, iIntValue);
                        }
                    };
                }
            }
            i13 |= 196608;
            c3076h2 = c3076h;
            i20 = i12 & 64;
            if (i20 != 0) {
                if ((1572864 & i11) == 0) {
                    j11 = j10;
                    if (c25613qMo31819i.mo31816f(j11)) {
                        i21 = 1048576;
                    } else {
                        i21 = 524288;
                    }
                    i13 |= i21;
                }
                i22 = i13;
                if ((599187 & i22) == 599186) {
                    if (i16 != 0) {
                        interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                    } else {
                        interfaceC4280i3 = interfaceC4280i2;
                    }
                    if (i18 != 0) {
                        c3076h2 = null;
                    }
                    if (i20 != 0) {
                        j12 = C7017y.f23612i;
                    } else {
                        j12 = j11;
                    }
                    j11 = j12;
                    InterfaceC4280i interfaceC4280i11118 = interfaceC4280i3;
                    c25613q = c25613qMo31819i;
                    C5632u.m8234a(interfaceC4280i11118, null, C1853i.m3073c(2129364244, true, new InterfaceC21238q<InterfaceC5635v, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                        @Override // p803oi.InterfaceC21238q
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC5635v interfaceC5635v, InterfaceC25604n interfaceC25604n2, Integer num) {
                            invoke(interfaceC5635v, interfaceC25604n2, num.intValue());
                            return Unit.f64582a;
                        }

                        public final void invoke(InterfaceC5635v BoxWithConstraints, InterfaceC25604n interfaceC25604n2, int i23) {
                            int i24;
                            C19981l.m26525g(BoxWithConstraints, "$this$BoxWithConstraints");
                            if ((i23 & 6) == 0) {
                                i24 = i23 | (interfaceC25604n2.mo31809O(BoxWithConstraints) ? 4 : 2);
                            } else {
                                i24 = i23;
                            }
                            if ((i24 & 19) == 18 && interfaceC25604n2.mo31820j()) {
                                interfaceC25604n2.mo31803I();
                                return;
                            }
                            C25661T c25661tM31983a = C25662U.m31983a(interfaceC25604n2);
                            interfaceC25604n2.mo31810P(-1224400529);
                            boolean zMo31809O = interfaceC25604n2.mo31809O(text) | interfaceC25604n2.mo31809O(baseStyle) | interfaceC25604n2.mo31814d(f11) | interfaceC25604n2.mo31815e(i14) | interfaceC25604n2.mo31809O(interfaceC4280i3);
                            String str = text;
                            C25665X c25665xScale = baseStyle;
                            int i25 = i14;
                            float f12 = f11;
                            Object objMo31795A = interfaceC25604n2.mo31795A();
                            if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                                if (C25661T.m31981a(c25661tM31983a, str, c25665xScale, 0, BoxWithConstraints.mo8235c(), 988).f88232b.f88320f > i25) {
                                    c25665xScale = AMSUIKitTypographyKt.scale(c25665xScale, f12);
                                }
                                interfaceC25604n2.mo31830t(c25665xScale);
                                objMo31795A = c25665xScale;
                            }
                            interfaceC25604n2.mo31804J();
                            C23995S5.m30325b(text, interfaceC4280i3, j12, 0L, null, null, null, 0L, null, c3076h2, 0L, 0, false, 0, 0, null, (C25665X) objMo31795A, interfaceC25604n2, 0, 0, 130040);
                        }
                    }, c25613qMo31819i), c25613q, ((i22 >> 12) & 14) | 3072, 6);
                    interfaceC4280i4 = interfaceC4280i11118;
                } else {
                    if (i16 != 0) {
                        interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                    } else {
                        interfaceC4280i3 = interfaceC4280i2;
                    }
                    if (i18 != 0) {
                        c3076h2 = null;
                    }
                    if (i20 != 0) {
                        j12 = C7017y.f23612i;
                    } else {
                        j12 = j11;
                    }
                    j11 = j12;
                    InterfaceC4280i interfaceC4280i11119 = interfaceC4280i3;
                    c25613q = c25613qMo31819i;
                    C5632u.m8234a(interfaceC4280i11119, null, C1853i.m3073c(2129364244, true, new InterfaceC21238q<InterfaceC5635v, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                        @Override // p803oi.InterfaceC21238q
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC5635v interfaceC5635v, InterfaceC25604n interfaceC25604n2, Integer num) {
                            invoke(interfaceC5635v, interfaceC25604n2, num.intValue());
                            return Unit.f64582a;
                        }

                        public final void invoke(InterfaceC5635v BoxWithConstraints, InterfaceC25604n interfaceC25604n2, int i23) {
                            int i24;
                            C19981l.m26525g(BoxWithConstraints, "$this$BoxWithConstraints");
                            if ((i23 & 6) == 0) {
                                i24 = i23 | (interfaceC25604n2.mo31809O(BoxWithConstraints) ? 4 : 2);
                            } else {
                                i24 = i23;
                            }
                            if ((i24 & 19) == 18 && interfaceC25604n2.mo31820j()) {
                                interfaceC25604n2.mo31803I();
                                return;
                            }
                            C25661T c25661tM31983a = C25662U.m31983a(interfaceC25604n2);
                            interfaceC25604n2.mo31810P(-1224400529);
                            boolean zMo31809O = interfaceC25604n2.mo31809O(text) | interfaceC25604n2.mo31809O(baseStyle) | interfaceC25604n2.mo31814d(f11) | interfaceC25604n2.mo31815e(i14) | interfaceC25604n2.mo31809O(interfaceC4280i3);
                            String str = text;
                            C25665X c25665xScale = baseStyle;
                            int i25 = i14;
                            float f12 = f11;
                            Object objMo31795A = interfaceC25604n2.mo31795A();
                            if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                                if (C25661T.m31981a(c25661tM31983a, str, c25665xScale, 0, BoxWithConstraints.mo8235c(), 988).f88232b.f88320f > i25) {
                                    c25665xScale = AMSUIKitTypographyKt.scale(c25665xScale, f12);
                                }
                                interfaceC25604n2.mo31830t(c25665xScale);
                                objMo31795A = c25665xScale;
                            }
                            interfaceC25604n2.mo31804J();
                            C23995S5.m30325b(text, interfaceC4280i3, j12, 0L, null, null, null, 0L, null, c3076h2, 0L, 0, false, 0, 0, null, (C25665X) objMo31795A, interfaceC25604n2, 0, 0, 130040);
                        }
                    }, c25613qMo31819i), c25613q, ((i22 >> 12) & 14) | 3072, 6);
                    interfaceC4280i4 = interfaceC4280i11119;
                }
                c3076h3 = c3076h2;
                j13 = j11;
                c25550s0M31919a0 = c25613q.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.ui.components.o
                        @Override // p803oi.InterfaceC21237p
                        public final Object invoke(Object obj, Object obj2) {
                            int iIntValue = ((Integer) obj2).intValue();
                            String str = text;
                            C25665X c25665x = baseStyle;
                            int i23 = i11;
                            int i24 = i12;
                            return AutoSizeTextKt.AutoSizeText_Xh_q3k0$lambda$0(str, c25665x, f10, i10, interfaceC4280i4, c3076h3, j13, i23, i24, (InterfaceC25604n) obj, iIntValue);
                        }
                    };
                }
            }
            i13 |= 1572864;
            j11 = j10;
            i22 = i13;
            if ((599187 & i22) == 599186) {
                if (i16 != 0) {
                    interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                } else {
                    interfaceC4280i3 = interfaceC4280i2;
                }
                if (i18 != 0) {
                    c3076h2 = null;
                }
                if (i20 != 0) {
                    j12 = C7017y.f23612i;
                } else {
                    j12 = j11;
                }
                j11 = j12;
                InterfaceC4280i interfaceC4280i111110 = interfaceC4280i3;
                c25613q = c25613qMo31819i;
                C5632u.m8234a(interfaceC4280i111110, null, C1853i.m3073c(2129364244, true, new InterfaceC21238q<InterfaceC5635v, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                    @Override // p803oi.InterfaceC21238q
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC5635v interfaceC5635v, InterfaceC25604n interfaceC25604n2, Integer num) {
                        invoke(interfaceC5635v, interfaceC25604n2, num.intValue());
                        return Unit.f64582a;
                    }

                    public final void invoke(InterfaceC5635v BoxWithConstraints, InterfaceC25604n interfaceC25604n2, int i23) {
                        int i24;
                        C19981l.m26525g(BoxWithConstraints, "$this$BoxWithConstraints");
                        if ((i23 & 6) == 0) {
                            i24 = i23 | (interfaceC25604n2.mo31809O(BoxWithConstraints) ? 4 : 2);
                        } else {
                            i24 = i23;
                        }
                        if ((i24 & 19) == 18 && interfaceC25604n2.mo31820j()) {
                            interfaceC25604n2.mo31803I();
                            return;
                        }
                        C25661T c25661tM31983a = C25662U.m31983a(interfaceC25604n2);
                        interfaceC25604n2.mo31810P(-1224400529);
                        boolean zMo31809O = interfaceC25604n2.mo31809O(text) | interfaceC25604n2.mo31809O(baseStyle) | interfaceC25604n2.mo31814d(f11) | interfaceC25604n2.mo31815e(i14) | interfaceC25604n2.mo31809O(interfaceC4280i3);
                        String str = text;
                        C25665X c25665xScale = baseStyle;
                        int i25 = i14;
                        float f12 = f11;
                        Object objMo31795A = interfaceC25604n2.mo31795A();
                        if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                            if (C25661T.m31981a(c25661tM31983a, str, c25665xScale, 0, BoxWithConstraints.mo8235c(), 988).f88232b.f88320f > i25) {
                                c25665xScale = AMSUIKitTypographyKt.scale(c25665xScale, f12);
                            }
                            interfaceC25604n2.mo31830t(c25665xScale);
                            objMo31795A = c25665xScale;
                        }
                        interfaceC25604n2.mo31804J();
                        C23995S5.m30325b(text, interfaceC4280i3, j12, 0L, null, null, null, 0L, null, c3076h2, 0L, 0, false, 0, 0, null, (C25665X) objMo31795A, interfaceC25604n2, 0, 0, 130040);
                    }
                }, c25613qMo31819i), c25613q, ((i22 >> 12) & 14) | 3072, 6);
                interfaceC4280i4 = interfaceC4280i111110;
            } else {
                if (i16 != 0) {
                    interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                } else {
                    interfaceC4280i3 = interfaceC4280i2;
                }
                if (i18 != 0) {
                    c3076h2 = null;
                }
                if (i20 != 0) {
                    j12 = C7017y.f23612i;
                } else {
                    j12 = j11;
                }
                j11 = j12;
                InterfaceC4280i interfaceC4280i111111 = interfaceC4280i3;
                c25613q = c25613qMo31819i;
                C5632u.m8234a(interfaceC4280i111111, null, C1853i.m3073c(2129364244, true, new InterfaceC21238q<InterfaceC5635v, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                    @Override // p803oi.InterfaceC21238q
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC5635v interfaceC5635v, InterfaceC25604n interfaceC25604n2, Integer num) {
                        invoke(interfaceC5635v, interfaceC25604n2, num.intValue());
                        return Unit.f64582a;
                    }

                    public final void invoke(InterfaceC5635v BoxWithConstraints, InterfaceC25604n interfaceC25604n2, int i23) {
                        int i24;
                        C19981l.m26525g(BoxWithConstraints, "$this$BoxWithConstraints");
                        if ((i23 & 6) == 0) {
                            i24 = i23 | (interfaceC25604n2.mo31809O(BoxWithConstraints) ? 4 : 2);
                        } else {
                            i24 = i23;
                        }
                        if ((i24 & 19) == 18 && interfaceC25604n2.mo31820j()) {
                            interfaceC25604n2.mo31803I();
                            return;
                        }
                        C25661T c25661tM31983a = C25662U.m31983a(interfaceC25604n2);
                        interfaceC25604n2.mo31810P(-1224400529);
                        boolean zMo31809O = interfaceC25604n2.mo31809O(text) | interfaceC25604n2.mo31809O(baseStyle) | interfaceC25604n2.mo31814d(f11) | interfaceC25604n2.mo31815e(i14) | interfaceC25604n2.mo31809O(interfaceC4280i3);
                        String str = text;
                        C25665X c25665xScale = baseStyle;
                        int i25 = i14;
                        float f12 = f11;
                        Object objMo31795A = interfaceC25604n2.mo31795A();
                        if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                            if (C25661T.m31981a(c25661tM31983a, str, c25665xScale, 0, BoxWithConstraints.mo8235c(), 988).f88232b.f88320f > i25) {
                                c25665xScale = AMSUIKitTypographyKt.scale(c25665xScale, f12);
                            }
                            interfaceC25604n2.mo31830t(c25665xScale);
                            objMo31795A = c25665xScale;
                        }
                        interfaceC25604n2.mo31804J();
                        C23995S5.m30325b(text, interfaceC4280i3, j12, 0L, null, null, null, 0L, null, c3076h2, 0L, 0, false, 0, 0, null, (C25665X) objMo31795A, interfaceC25604n2, 0, 0, 130040);
                    }
                }, c25613qMo31819i), c25613q, ((i22 >> 12) & 14) | 3072, 6);
                interfaceC4280i4 = interfaceC4280i111111;
            }
            c3076h3 = c3076h2;
            j13 = j11;
            c25550s0M31919a0 = c25613q.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.ui.components.o
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        int iIntValue = ((Integer) obj2).intValue();
                        String str = text;
                        C25665X c25665x = baseStyle;
                        int i23 = i11;
                        int i24 = i12;
                        return AutoSizeTextKt.AutoSizeText_Xh_q3k0$lambda$0(str, c25665x, f10, i10, interfaceC4280i4, c3076h3, j13, i23, i24, (InterfaceC25604n) obj, iIntValue);
                    }
                };
            }
        }
        i13 |= 3072;
        i14 = i10;
        i16 = i12 & 16;
        if (i16 != 0) {
            if ((i11 & 24576) == 0) {
                interfaceC4280i2 = interfaceC4280i;
                if (c25613qMo31819i.mo31809O(interfaceC4280i2)) {
                    i17 = C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                } else {
                    i17 = C16311C.ROLE_FLAG_EASY_TO_READ;
                }
                i13 |= i17;
            }
            i18 = i12 & 32;
            if (i18 != 0) {
                if ((196608 & i11) == 0) {
                    c3076h2 = c3076h;
                    if (c25613qMo31819i.mo31809O(c3076h2)) {
                        i19 = 131072;
                    } else {
                        i19 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    }
                    i13 |= i19;
                }
                i20 = i12 & 64;
                if (i20 != 0) {
                    if ((1572864 & i11) == 0) {
                        j11 = j10;
                        if (c25613qMo31819i.mo31816f(j11)) {
                            i21 = 1048576;
                        } else {
                            i21 = 524288;
                        }
                        i13 |= i21;
                    }
                    i22 = i13;
                    if ((599187 & i22) == 599186) {
                        if (i16 != 0) {
                            interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                        } else {
                            interfaceC4280i3 = interfaceC4280i2;
                        }
                        if (i18 != 0) {
                            c3076h2 = null;
                        }
                        if (i20 != 0) {
                            j12 = C7017y.f23612i;
                        } else {
                            j12 = j11;
                        }
                        j11 = j12;
                        InterfaceC4280i interfaceC4280i111112 = interfaceC4280i3;
                        c25613q = c25613qMo31819i;
                        C5632u.m8234a(interfaceC4280i111112, null, C1853i.m3073c(2129364244, true, new InterfaceC21238q<InterfaceC5635v, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                            @Override // p803oi.InterfaceC21238q
                            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC5635v interfaceC5635v, InterfaceC25604n interfaceC25604n2, Integer num) {
                                invoke(interfaceC5635v, interfaceC25604n2, num.intValue());
                                return Unit.f64582a;
                            }

                            public final void invoke(InterfaceC5635v BoxWithConstraints, InterfaceC25604n interfaceC25604n2, int i23) {
                                int i24;
                                C19981l.m26525g(BoxWithConstraints, "$this$BoxWithConstraints");
                                if ((i23 & 6) == 0) {
                                    i24 = i23 | (interfaceC25604n2.mo31809O(BoxWithConstraints) ? 4 : 2);
                                } else {
                                    i24 = i23;
                                }
                                if ((i24 & 19) == 18 && interfaceC25604n2.mo31820j()) {
                                    interfaceC25604n2.mo31803I();
                                    return;
                                }
                                C25661T c25661tM31983a = C25662U.m31983a(interfaceC25604n2);
                                interfaceC25604n2.mo31810P(-1224400529);
                                boolean zMo31809O = interfaceC25604n2.mo31809O(text) | interfaceC25604n2.mo31809O(baseStyle) | interfaceC25604n2.mo31814d(f11) | interfaceC25604n2.mo31815e(i14) | interfaceC25604n2.mo31809O(interfaceC4280i3);
                                String str = text;
                                C25665X c25665xScale = baseStyle;
                                int i25 = i14;
                                float f12 = f11;
                                Object objMo31795A = interfaceC25604n2.mo31795A();
                                if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                                    if (C25661T.m31981a(c25661tM31983a, str, c25665xScale, 0, BoxWithConstraints.mo8235c(), 988).f88232b.f88320f > i25) {
                                        c25665xScale = AMSUIKitTypographyKt.scale(c25665xScale, f12);
                                    }
                                    interfaceC25604n2.mo31830t(c25665xScale);
                                    objMo31795A = c25665xScale;
                                }
                                interfaceC25604n2.mo31804J();
                                C23995S5.m30325b(text, interfaceC4280i3, j12, 0L, null, null, null, 0L, null, c3076h2, 0L, 0, false, 0, 0, null, (C25665X) objMo31795A, interfaceC25604n2, 0, 0, 130040);
                            }
                        }, c25613qMo31819i), c25613q, ((i22 >> 12) & 14) | 3072, 6);
                        interfaceC4280i4 = interfaceC4280i111112;
                    } else {
                        if (i16 != 0) {
                            interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                        } else {
                            interfaceC4280i3 = interfaceC4280i2;
                        }
                        if (i18 != 0) {
                            c3076h2 = null;
                        }
                        if (i20 != 0) {
                            j12 = C7017y.f23612i;
                        } else {
                            j12 = j11;
                        }
                        j11 = j12;
                        InterfaceC4280i interfaceC4280i111113 = interfaceC4280i3;
                        c25613q = c25613qMo31819i;
                        C5632u.m8234a(interfaceC4280i111113, null, C1853i.m3073c(2129364244, true, new InterfaceC21238q<InterfaceC5635v, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                            @Override // p803oi.InterfaceC21238q
                            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC5635v interfaceC5635v, InterfaceC25604n interfaceC25604n2, Integer num) {
                                invoke(interfaceC5635v, interfaceC25604n2, num.intValue());
                                return Unit.f64582a;
                            }

                            public final void invoke(InterfaceC5635v BoxWithConstraints, InterfaceC25604n interfaceC25604n2, int i23) {
                                int i24;
                                C19981l.m26525g(BoxWithConstraints, "$this$BoxWithConstraints");
                                if ((i23 & 6) == 0) {
                                    i24 = i23 | (interfaceC25604n2.mo31809O(BoxWithConstraints) ? 4 : 2);
                                } else {
                                    i24 = i23;
                                }
                                if ((i24 & 19) == 18 && interfaceC25604n2.mo31820j()) {
                                    interfaceC25604n2.mo31803I();
                                    return;
                                }
                                C25661T c25661tM31983a = C25662U.m31983a(interfaceC25604n2);
                                interfaceC25604n2.mo31810P(-1224400529);
                                boolean zMo31809O = interfaceC25604n2.mo31809O(text) | interfaceC25604n2.mo31809O(baseStyle) | interfaceC25604n2.mo31814d(f11) | interfaceC25604n2.mo31815e(i14) | interfaceC25604n2.mo31809O(interfaceC4280i3);
                                String str = text;
                                C25665X c25665xScale = baseStyle;
                                int i25 = i14;
                                float f12 = f11;
                                Object objMo31795A = interfaceC25604n2.mo31795A();
                                if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                                    if (C25661T.m31981a(c25661tM31983a, str, c25665xScale, 0, BoxWithConstraints.mo8235c(), 988).f88232b.f88320f > i25) {
                                        c25665xScale = AMSUIKitTypographyKt.scale(c25665xScale, f12);
                                    }
                                    interfaceC25604n2.mo31830t(c25665xScale);
                                    objMo31795A = c25665xScale;
                                }
                                interfaceC25604n2.mo31804J();
                                C23995S5.m30325b(text, interfaceC4280i3, j12, 0L, null, null, null, 0L, null, c3076h2, 0L, 0, false, 0, 0, null, (C25665X) objMo31795A, interfaceC25604n2, 0, 0, 130040);
                            }
                        }, c25613qMo31819i), c25613q, ((i22 >> 12) & 14) | 3072, 6);
                        interfaceC4280i4 = interfaceC4280i111113;
                    }
                    c3076h3 = c3076h2;
                    j13 = j11;
                    c25550s0M31919a0 = c25613q.m31919a0();
                    if (c25550s0M31919a0 != null) {
                        c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.ui.components.o
                            @Override // p803oi.InterfaceC21237p
                            public final Object invoke(Object obj, Object obj2) {
                                int iIntValue = ((Integer) obj2).intValue();
                                String str = text;
                                C25665X c25665x = baseStyle;
                                int i23 = i11;
                                int i24 = i12;
                                return AutoSizeTextKt.AutoSizeText_Xh_q3k0$lambda$0(str, c25665x, f10, i10, interfaceC4280i4, c3076h3, j13, i23, i24, (InterfaceC25604n) obj, iIntValue);
                            }
                        };
                    }
                }
                i13 |= 1572864;
                j11 = j10;
                i22 = i13;
                if ((599187 & i22) == 599186) {
                    if (i16 != 0) {
                        interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                    } else {
                        interfaceC4280i3 = interfaceC4280i2;
                    }
                    if (i18 != 0) {
                        c3076h2 = null;
                    }
                    if (i20 != 0) {
                        j12 = C7017y.f23612i;
                    } else {
                        j12 = j11;
                    }
                    j11 = j12;
                    InterfaceC4280i interfaceC4280i111114 = interfaceC4280i3;
                    c25613q = c25613qMo31819i;
                    C5632u.m8234a(interfaceC4280i111114, null, C1853i.m3073c(2129364244, true, new InterfaceC21238q<InterfaceC5635v, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                        @Override // p803oi.InterfaceC21238q
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC5635v interfaceC5635v, InterfaceC25604n interfaceC25604n2, Integer num) {
                            invoke(interfaceC5635v, interfaceC25604n2, num.intValue());
                            return Unit.f64582a;
                        }

                        public final void invoke(InterfaceC5635v BoxWithConstraints, InterfaceC25604n interfaceC25604n2, int i23) {
                            int i24;
                            C19981l.m26525g(BoxWithConstraints, "$this$BoxWithConstraints");
                            if ((i23 & 6) == 0) {
                                i24 = i23 | (interfaceC25604n2.mo31809O(BoxWithConstraints) ? 4 : 2);
                            } else {
                                i24 = i23;
                            }
                            if ((i24 & 19) == 18 && interfaceC25604n2.mo31820j()) {
                                interfaceC25604n2.mo31803I();
                                return;
                            }
                            C25661T c25661tM31983a = C25662U.m31983a(interfaceC25604n2);
                            interfaceC25604n2.mo31810P(-1224400529);
                            boolean zMo31809O = interfaceC25604n2.mo31809O(text) | interfaceC25604n2.mo31809O(baseStyle) | interfaceC25604n2.mo31814d(f11) | interfaceC25604n2.mo31815e(i14) | interfaceC25604n2.mo31809O(interfaceC4280i3);
                            String str = text;
                            C25665X c25665xScale = baseStyle;
                            int i25 = i14;
                            float f12 = f11;
                            Object objMo31795A = interfaceC25604n2.mo31795A();
                            if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                                if (C25661T.m31981a(c25661tM31983a, str, c25665xScale, 0, BoxWithConstraints.mo8235c(), 988).f88232b.f88320f > i25) {
                                    c25665xScale = AMSUIKitTypographyKt.scale(c25665xScale, f12);
                                }
                                interfaceC25604n2.mo31830t(c25665xScale);
                                objMo31795A = c25665xScale;
                            }
                            interfaceC25604n2.mo31804J();
                            C23995S5.m30325b(text, interfaceC4280i3, j12, 0L, null, null, null, 0L, null, c3076h2, 0L, 0, false, 0, 0, null, (C25665X) objMo31795A, interfaceC25604n2, 0, 0, 130040);
                        }
                    }, c25613qMo31819i), c25613q, ((i22 >> 12) & 14) | 3072, 6);
                    interfaceC4280i4 = interfaceC4280i111114;
                } else {
                    if (i16 != 0) {
                        interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                    } else {
                        interfaceC4280i3 = interfaceC4280i2;
                    }
                    if (i18 != 0) {
                        c3076h2 = null;
                    }
                    if (i20 != 0) {
                        j12 = C7017y.f23612i;
                    } else {
                        j12 = j11;
                    }
                    j11 = j12;
                    InterfaceC4280i interfaceC4280i111115 = interfaceC4280i3;
                    c25613q = c25613qMo31819i;
                    C5632u.m8234a(interfaceC4280i111115, null, C1853i.m3073c(2129364244, true, new InterfaceC21238q<InterfaceC5635v, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                        @Override // p803oi.InterfaceC21238q
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC5635v interfaceC5635v, InterfaceC25604n interfaceC25604n2, Integer num) {
                            invoke(interfaceC5635v, interfaceC25604n2, num.intValue());
                            return Unit.f64582a;
                        }

                        public final void invoke(InterfaceC5635v BoxWithConstraints, InterfaceC25604n interfaceC25604n2, int i23) {
                            int i24;
                            C19981l.m26525g(BoxWithConstraints, "$this$BoxWithConstraints");
                            if ((i23 & 6) == 0) {
                                i24 = i23 | (interfaceC25604n2.mo31809O(BoxWithConstraints) ? 4 : 2);
                            } else {
                                i24 = i23;
                            }
                            if ((i24 & 19) == 18 && interfaceC25604n2.mo31820j()) {
                                interfaceC25604n2.mo31803I();
                                return;
                            }
                            C25661T c25661tM31983a = C25662U.m31983a(interfaceC25604n2);
                            interfaceC25604n2.mo31810P(-1224400529);
                            boolean zMo31809O = interfaceC25604n2.mo31809O(text) | interfaceC25604n2.mo31809O(baseStyle) | interfaceC25604n2.mo31814d(f11) | interfaceC25604n2.mo31815e(i14) | interfaceC25604n2.mo31809O(interfaceC4280i3);
                            String str = text;
                            C25665X c25665xScale = baseStyle;
                            int i25 = i14;
                            float f12 = f11;
                            Object objMo31795A = interfaceC25604n2.mo31795A();
                            if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                                if (C25661T.m31981a(c25661tM31983a, str, c25665xScale, 0, BoxWithConstraints.mo8235c(), 988).f88232b.f88320f > i25) {
                                    c25665xScale = AMSUIKitTypographyKt.scale(c25665xScale, f12);
                                }
                                interfaceC25604n2.mo31830t(c25665xScale);
                                objMo31795A = c25665xScale;
                            }
                            interfaceC25604n2.mo31804J();
                            C23995S5.m30325b(text, interfaceC4280i3, j12, 0L, null, null, null, 0L, null, c3076h2, 0L, 0, false, 0, 0, null, (C25665X) objMo31795A, interfaceC25604n2, 0, 0, 130040);
                        }
                    }, c25613qMo31819i), c25613q, ((i22 >> 12) & 14) | 3072, 6);
                    interfaceC4280i4 = interfaceC4280i111115;
                }
                c3076h3 = c3076h2;
                j13 = j11;
                c25550s0M31919a0 = c25613q.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.ui.components.o
                        @Override // p803oi.InterfaceC21237p
                        public final Object invoke(Object obj, Object obj2) {
                            int iIntValue = ((Integer) obj2).intValue();
                            String str = text;
                            C25665X c25665x = baseStyle;
                            int i23 = i11;
                            int i24 = i12;
                            return AutoSizeTextKt.AutoSizeText_Xh_q3k0$lambda$0(str, c25665x, f10, i10, interfaceC4280i4, c3076h3, j13, i23, i24, (InterfaceC25604n) obj, iIntValue);
                        }
                    };
                }
            }
            i13 |= 196608;
            c3076h2 = c3076h;
            i20 = i12 & 64;
            if (i20 != 0) {
                if ((1572864 & i11) == 0) {
                    j11 = j10;
                    if (c25613qMo31819i.mo31816f(j11)) {
                        i21 = 1048576;
                    } else {
                        i21 = 524288;
                    }
                    i13 |= i21;
                }
                i22 = i13;
                if ((599187 & i22) == 599186) {
                    if (i16 != 0) {
                        interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                    } else {
                        interfaceC4280i3 = interfaceC4280i2;
                    }
                    if (i18 != 0) {
                        c3076h2 = null;
                    }
                    if (i20 != 0) {
                        j12 = C7017y.f23612i;
                    } else {
                        j12 = j11;
                    }
                    j11 = j12;
                    InterfaceC4280i interfaceC4280i111116 = interfaceC4280i3;
                    c25613q = c25613qMo31819i;
                    C5632u.m8234a(interfaceC4280i111116, null, C1853i.m3073c(2129364244, true, new InterfaceC21238q<InterfaceC5635v, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                        @Override // p803oi.InterfaceC21238q
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC5635v interfaceC5635v, InterfaceC25604n interfaceC25604n2, Integer num) {
                            invoke(interfaceC5635v, interfaceC25604n2, num.intValue());
                            return Unit.f64582a;
                        }

                        public final void invoke(InterfaceC5635v BoxWithConstraints, InterfaceC25604n interfaceC25604n2, int i23) {
                            int i24;
                            C19981l.m26525g(BoxWithConstraints, "$this$BoxWithConstraints");
                            if ((i23 & 6) == 0) {
                                i24 = i23 | (interfaceC25604n2.mo31809O(BoxWithConstraints) ? 4 : 2);
                            } else {
                                i24 = i23;
                            }
                            if ((i24 & 19) == 18 && interfaceC25604n2.mo31820j()) {
                                interfaceC25604n2.mo31803I();
                                return;
                            }
                            C25661T c25661tM31983a = C25662U.m31983a(interfaceC25604n2);
                            interfaceC25604n2.mo31810P(-1224400529);
                            boolean zMo31809O = interfaceC25604n2.mo31809O(text) | interfaceC25604n2.mo31809O(baseStyle) | interfaceC25604n2.mo31814d(f11) | interfaceC25604n2.mo31815e(i14) | interfaceC25604n2.mo31809O(interfaceC4280i3);
                            String str = text;
                            C25665X c25665xScale = baseStyle;
                            int i25 = i14;
                            float f12 = f11;
                            Object objMo31795A = interfaceC25604n2.mo31795A();
                            if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                                if (C25661T.m31981a(c25661tM31983a, str, c25665xScale, 0, BoxWithConstraints.mo8235c(), 988).f88232b.f88320f > i25) {
                                    c25665xScale = AMSUIKitTypographyKt.scale(c25665xScale, f12);
                                }
                                interfaceC25604n2.mo31830t(c25665xScale);
                                objMo31795A = c25665xScale;
                            }
                            interfaceC25604n2.mo31804J();
                            C23995S5.m30325b(text, interfaceC4280i3, j12, 0L, null, null, null, 0L, null, c3076h2, 0L, 0, false, 0, 0, null, (C25665X) objMo31795A, interfaceC25604n2, 0, 0, 130040);
                        }
                    }, c25613qMo31819i), c25613q, ((i22 >> 12) & 14) | 3072, 6);
                    interfaceC4280i4 = interfaceC4280i111116;
                } else {
                    if (i16 != 0) {
                        interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                    } else {
                        interfaceC4280i3 = interfaceC4280i2;
                    }
                    if (i18 != 0) {
                        c3076h2 = null;
                    }
                    if (i20 != 0) {
                        j12 = C7017y.f23612i;
                    } else {
                        j12 = j11;
                    }
                    j11 = j12;
                    InterfaceC4280i interfaceC4280i111117 = interfaceC4280i3;
                    c25613q = c25613qMo31819i;
                    C5632u.m8234a(interfaceC4280i111117, null, C1853i.m3073c(2129364244, true, new InterfaceC21238q<InterfaceC5635v, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                        @Override // p803oi.InterfaceC21238q
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC5635v interfaceC5635v, InterfaceC25604n interfaceC25604n2, Integer num) {
                            invoke(interfaceC5635v, interfaceC25604n2, num.intValue());
                            return Unit.f64582a;
                        }

                        public final void invoke(InterfaceC5635v BoxWithConstraints, InterfaceC25604n interfaceC25604n2, int i23) {
                            int i24;
                            C19981l.m26525g(BoxWithConstraints, "$this$BoxWithConstraints");
                            if ((i23 & 6) == 0) {
                                i24 = i23 | (interfaceC25604n2.mo31809O(BoxWithConstraints) ? 4 : 2);
                            } else {
                                i24 = i23;
                            }
                            if ((i24 & 19) == 18 && interfaceC25604n2.mo31820j()) {
                                interfaceC25604n2.mo31803I();
                                return;
                            }
                            C25661T c25661tM31983a = C25662U.m31983a(interfaceC25604n2);
                            interfaceC25604n2.mo31810P(-1224400529);
                            boolean zMo31809O = interfaceC25604n2.mo31809O(text) | interfaceC25604n2.mo31809O(baseStyle) | interfaceC25604n2.mo31814d(f11) | interfaceC25604n2.mo31815e(i14) | interfaceC25604n2.mo31809O(interfaceC4280i3);
                            String str = text;
                            C25665X c25665xScale = baseStyle;
                            int i25 = i14;
                            float f12 = f11;
                            Object objMo31795A = interfaceC25604n2.mo31795A();
                            if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                                if (C25661T.m31981a(c25661tM31983a, str, c25665xScale, 0, BoxWithConstraints.mo8235c(), 988).f88232b.f88320f > i25) {
                                    c25665xScale = AMSUIKitTypographyKt.scale(c25665xScale, f12);
                                }
                                interfaceC25604n2.mo31830t(c25665xScale);
                                objMo31795A = c25665xScale;
                            }
                            interfaceC25604n2.mo31804J();
                            C23995S5.m30325b(text, interfaceC4280i3, j12, 0L, null, null, null, 0L, null, c3076h2, 0L, 0, false, 0, 0, null, (C25665X) objMo31795A, interfaceC25604n2, 0, 0, 130040);
                        }
                    }, c25613qMo31819i), c25613q, ((i22 >> 12) & 14) | 3072, 6);
                    interfaceC4280i4 = interfaceC4280i111117;
                }
                c3076h3 = c3076h2;
                j13 = j11;
                c25550s0M31919a0 = c25613q.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.ui.components.o
                        @Override // p803oi.InterfaceC21237p
                        public final Object invoke(Object obj, Object obj2) {
                            int iIntValue = ((Integer) obj2).intValue();
                            String str = text;
                            C25665X c25665x = baseStyle;
                            int i23 = i11;
                            int i24 = i12;
                            return AutoSizeTextKt.AutoSizeText_Xh_q3k0$lambda$0(str, c25665x, f10, i10, interfaceC4280i4, c3076h3, j13, i23, i24, (InterfaceC25604n) obj, iIntValue);
                        }
                    };
                }
            }
            i13 |= 1572864;
            j11 = j10;
            i22 = i13;
            if ((599187 & i22) == 599186) {
                if (i16 != 0) {
                    interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                } else {
                    interfaceC4280i3 = interfaceC4280i2;
                }
                if (i18 != 0) {
                    c3076h2 = null;
                }
                if (i20 != 0) {
                    j12 = C7017y.f23612i;
                } else {
                    j12 = j11;
                }
                j11 = j12;
                InterfaceC4280i interfaceC4280i111118 = interfaceC4280i3;
                c25613q = c25613qMo31819i;
                C5632u.m8234a(interfaceC4280i111118, null, C1853i.m3073c(2129364244, true, new InterfaceC21238q<InterfaceC5635v, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                    @Override // p803oi.InterfaceC21238q
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC5635v interfaceC5635v, InterfaceC25604n interfaceC25604n2, Integer num) {
                        invoke(interfaceC5635v, interfaceC25604n2, num.intValue());
                        return Unit.f64582a;
                    }

                    public final void invoke(InterfaceC5635v BoxWithConstraints, InterfaceC25604n interfaceC25604n2, int i23) {
                        int i24;
                        C19981l.m26525g(BoxWithConstraints, "$this$BoxWithConstraints");
                        if ((i23 & 6) == 0) {
                            i24 = i23 | (interfaceC25604n2.mo31809O(BoxWithConstraints) ? 4 : 2);
                        } else {
                            i24 = i23;
                        }
                        if ((i24 & 19) == 18 && interfaceC25604n2.mo31820j()) {
                            interfaceC25604n2.mo31803I();
                            return;
                        }
                        C25661T c25661tM31983a = C25662U.m31983a(interfaceC25604n2);
                        interfaceC25604n2.mo31810P(-1224400529);
                        boolean zMo31809O = interfaceC25604n2.mo31809O(text) | interfaceC25604n2.mo31809O(baseStyle) | interfaceC25604n2.mo31814d(f11) | interfaceC25604n2.mo31815e(i14) | interfaceC25604n2.mo31809O(interfaceC4280i3);
                        String str = text;
                        C25665X c25665xScale = baseStyle;
                        int i25 = i14;
                        float f12 = f11;
                        Object objMo31795A = interfaceC25604n2.mo31795A();
                        if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                            if (C25661T.m31981a(c25661tM31983a, str, c25665xScale, 0, BoxWithConstraints.mo8235c(), 988).f88232b.f88320f > i25) {
                                c25665xScale = AMSUIKitTypographyKt.scale(c25665xScale, f12);
                            }
                            interfaceC25604n2.mo31830t(c25665xScale);
                            objMo31795A = c25665xScale;
                        }
                        interfaceC25604n2.mo31804J();
                        C23995S5.m30325b(text, interfaceC4280i3, j12, 0L, null, null, null, 0L, null, c3076h2, 0L, 0, false, 0, 0, null, (C25665X) objMo31795A, interfaceC25604n2, 0, 0, 130040);
                    }
                }, c25613qMo31819i), c25613q, ((i22 >> 12) & 14) | 3072, 6);
                interfaceC4280i4 = interfaceC4280i111118;
            } else {
                if (i16 != 0) {
                    interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                } else {
                    interfaceC4280i3 = interfaceC4280i2;
                }
                if (i18 != 0) {
                    c3076h2 = null;
                }
                if (i20 != 0) {
                    j12 = C7017y.f23612i;
                } else {
                    j12 = j11;
                }
                j11 = j12;
                InterfaceC4280i interfaceC4280i111119 = interfaceC4280i3;
                c25613q = c25613qMo31819i;
                C5632u.m8234a(interfaceC4280i111119, null, C1853i.m3073c(2129364244, true, new InterfaceC21238q<InterfaceC5635v, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                    @Override // p803oi.InterfaceC21238q
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC5635v interfaceC5635v, InterfaceC25604n interfaceC25604n2, Integer num) {
                        invoke(interfaceC5635v, interfaceC25604n2, num.intValue());
                        return Unit.f64582a;
                    }

                    public final void invoke(InterfaceC5635v BoxWithConstraints, InterfaceC25604n interfaceC25604n2, int i23) {
                        int i24;
                        C19981l.m26525g(BoxWithConstraints, "$this$BoxWithConstraints");
                        if ((i23 & 6) == 0) {
                            i24 = i23 | (interfaceC25604n2.mo31809O(BoxWithConstraints) ? 4 : 2);
                        } else {
                            i24 = i23;
                        }
                        if ((i24 & 19) == 18 && interfaceC25604n2.mo31820j()) {
                            interfaceC25604n2.mo31803I();
                            return;
                        }
                        C25661T c25661tM31983a = C25662U.m31983a(interfaceC25604n2);
                        interfaceC25604n2.mo31810P(-1224400529);
                        boolean zMo31809O = interfaceC25604n2.mo31809O(text) | interfaceC25604n2.mo31809O(baseStyle) | interfaceC25604n2.mo31814d(f11) | interfaceC25604n2.mo31815e(i14) | interfaceC25604n2.mo31809O(interfaceC4280i3);
                        String str = text;
                        C25665X c25665xScale = baseStyle;
                        int i25 = i14;
                        float f12 = f11;
                        Object objMo31795A = interfaceC25604n2.mo31795A();
                        if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                            if (C25661T.m31981a(c25661tM31983a, str, c25665xScale, 0, BoxWithConstraints.mo8235c(), 988).f88232b.f88320f > i25) {
                                c25665xScale = AMSUIKitTypographyKt.scale(c25665xScale, f12);
                            }
                            interfaceC25604n2.mo31830t(c25665xScale);
                            objMo31795A = c25665xScale;
                        }
                        interfaceC25604n2.mo31804J();
                        C23995S5.m30325b(text, interfaceC4280i3, j12, 0L, null, null, null, 0L, null, c3076h2, 0L, 0, false, 0, 0, null, (C25665X) objMo31795A, interfaceC25604n2, 0, 0, 130040);
                    }
                }, c25613qMo31819i), c25613q, ((i22 >> 12) & 14) | 3072, 6);
                interfaceC4280i4 = interfaceC4280i111119;
            }
            c3076h3 = c3076h2;
            j13 = j11;
            c25550s0M31919a0 = c25613q.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.ui.components.o
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        int iIntValue = ((Integer) obj2).intValue();
                        String str = text;
                        C25665X c25665x = baseStyle;
                        int i23 = i11;
                        int i24 = i12;
                        return AutoSizeTextKt.AutoSizeText_Xh_q3k0$lambda$0(str, c25665x, f10, i10, interfaceC4280i4, c3076h3, j13, i23, i24, (InterfaceC25604n) obj, iIntValue);
                    }
                };
            }
        }
        i13 |= 24576;
        interfaceC4280i2 = interfaceC4280i;
        i18 = i12 & 32;
        if (i18 != 0) {
            if ((196608 & i11) == 0) {
                c3076h2 = c3076h;
                if (c25613qMo31819i.mo31809O(c3076h2)) {
                    i19 = 131072;
                } else {
                    i19 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
                }
                i13 |= i19;
            }
            i20 = i12 & 64;
            if (i20 != 0) {
                if ((1572864 & i11) == 0) {
                    j11 = j10;
                    if (c25613qMo31819i.mo31816f(j11)) {
                        i21 = 1048576;
                    } else {
                        i21 = 524288;
                    }
                    i13 |= i21;
                }
                i22 = i13;
                if ((599187 & i22) == 599186) {
                    if (i16 != 0) {
                        interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                    } else {
                        interfaceC4280i3 = interfaceC4280i2;
                    }
                    if (i18 != 0) {
                        c3076h2 = null;
                    }
                    if (i20 != 0) {
                        j12 = C7017y.f23612i;
                    } else {
                        j12 = j11;
                    }
                    j11 = j12;
                    InterfaceC4280i interfaceC4280i1111110 = interfaceC4280i3;
                    c25613q = c25613qMo31819i;
                    C5632u.m8234a(interfaceC4280i1111110, null, C1853i.m3073c(2129364244, true, new InterfaceC21238q<InterfaceC5635v, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                        @Override // p803oi.InterfaceC21238q
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC5635v interfaceC5635v, InterfaceC25604n interfaceC25604n2, Integer num) {
                            invoke(interfaceC5635v, interfaceC25604n2, num.intValue());
                            return Unit.f64582a;
                        }

                        public final void invoke(InterfaceC5635v BoxWithConstraints, InterfaceC25604n interfaceC25604n2, int i23) {
                            int i24;
                            C19981l.m26525g(BoxWithConstraints, "$this$BoxWithConstraints");
                            if ((i23 & 6) == 0) {
                                i24 = i23 | (interfaceC25604n2.mo31809O(BoxWithConstraints) ? 4 : 2);
                            } else {
                                i24 = i23;
                            }
                            if ((i24 & 19) == 18 && interfaceC25604n2.mo31820j()) {
                                interfaceC25604n2.mo31803I();
                                return;
                            }
                            C25661T c25661tM31983a = C25662U.m31983a(interfaceC25604n2);
                            interfaceC25604n2.mo31810P(-1224400529);
                            boolean zMo31809O = interfaceC25604n2.mo31809O(text) | interfaceC25604n2.mo31809O(baseStyle) | interfaceC25604n2.mo31814d(f11) | interfaceC25604n2.mo31815e(i14) | interfaceC25604n2.mo31809O(interfaceC4280i3);
                            String str = text;
                            C25665X c25665xScale = baseStyle;
                            int i25 = i14;
                            float f12 = f11;
                            Object objMo31795A = interfaceC25604n2.mo31795A();
                            if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                                if (C25661T.m31981a(c25661tM31983a, str, c25665xScale, 0, BoxWithConstraints.mo8235c(), 988).f88232b.f88320f > i25) {
                                    c25665xScale = AMSUIKitTypographyKt.scale(c25665xScale, f12);
                                }
                                interfaceC25604n2.mo31830t(c25665xScale);
                                objMo31795A = c25665xScale;
                            }
                            interfaceC25604n2.mo31804J();
                            C23995S5.m30325b(text, interfaceC4280i3, j12, 0L, null, null, null, 0L, null, c3076h2, 0L, 0, false, 0, 0, null, (C25665X) objMo31795A, interfaceC25604n2, 0, 0, 130040);
                        }
                    }, c25613qMo31819i), c25613q, ((i22 >> 12) & 14) | 3072, 6);
                    interfaceC4280i4 = interfaceC4280i1111110;
                } else {
                    if (i16 != 0) {
                        interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                    } else {
                        interfaceC4280i3 = interfaceC4280i2;
                    }
                    if (i18 != 0) {
                        c3076h2 = null;
                    }
                    if (i20 != 0) {
                        j12 = C7017y.f23612i;
                    } else {
                        j12 = j11;
                    }
                    j11 = j12;
                    InterfaceC4280i interfaceC4280i1111111 = interfaceC4280i3;
                    c25613q = c25613qMo31819i;
                    C5632u.m8234a(interfaceC4280i1111111, null, C1853i.m3073c(2129364244, true, new InterfaceC21238q<InterfaceC5635v, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                        @Override // p803oi.InterfaceC21238q
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC5635v interfaceC5635v, InterfaceC25604n interfaceC25604n2, Integer num) {
                            invoke(interfaceC5635v, interfaceC25604n2, num.intValue());
                            return Unit.f64582a;
                        }

                        public final void invoke(InterfaceC5635v BoxWithConstraints, InterfaceC25604n interfaceC25604n2, int i23) {
                            int i24;
                            C19981l.m26525g(BoxWithConstraints, "$this$BoxWithConstraints");
                            if ((i23 & 6) == 0) {
                                i24 = i23 | (interfaceC25604n2.mo31809O(BoxWithConstraints) ? 4 : 2);
                            } else {
                                i24 = i23;
                            }
                            if ((i24 & 19) == 18 && interfaceC25604n2.mo31820j()) {
                                interfaceC25604n2.mo31803I();
                                return;
                            }
                            C25661T c25661tM31983a = C25662U.m31983a(interfaceC25604n2);
                            interfaceC25604n2.mo31810P(-1224400529);
                            boolean zMo31809O = interfaceC25604n2.mo31809O(text) | interfaceC25604n2.mo31809O(baseStyle) | interfaceC25604n2.mo31814d(f11) | interfaceC25604n2.mo31815e(i14) | interfaceC25604n2.mo31809O(interfaceC4280i3);
                            String str = text;
                            C25665X c25665xScale = baseStyle;
                            int i25 = i14;
                            float f12 = f11;
                            Object objMo31795A = interfaceC25604n2.mo31795A();
                            if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                                if (C25661T.m31981a(c25661tM31983a, str, c25665xScale, 0, BoxWithConstraints.mo8235c(), 988).f88232b.f88320f > i25) {
                                    c25665xScale = AMSUIKitTypographyKt.scale(c25665xScale, f12);
                                }
                                interfaceC25604n2.mo31830t(c25665xScale);
                                objMo31795A = c25665xScale;
                            }
                            interfaceC25604n2.mo31804J();
                            C23995S5.m30325b(text, interfaceC4280i3, j12, 0L, null, null, null, 0L, null, c3076h2, 0L, 0, false, 0, 0, null, (C25665X) objMo31795A, interfaceC25604n2, 0, 0, 130040);
                        }
                    }, c25613qMo31819i), c25613q, ((i22 >> 12) & 14) | 3072, 6);
                    interfaceC4280i4 = interfaceC4280i1111111;
                }
                c3076h3 = c3076h2;
                j13 = j11;
                c25550s0M31919a0 = c25613q.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.ui.components.o
                        @Override // p803oi.InterfaceC21237p
                        public final Object invoke(Object obj, Object obj2) {
                            int iIntValue = ((Integer) obj2).intValue();
                            String str = text;
                            C25665X c25665x = baseStyle;
                            int i23 = i11;
                            int i24 = i12;
                            return AutoSizeTextKt.AutoSizeText_Xh_q3k0$lambda$0(str, c25665x, f10, i10, interfaceC4280i4, c3076h3, j13, i23, i24, (InterfaceC25604n) obj, iIntValue);
                        }
                    };
                }
            }
            i13 |= 1572864;
            j11 = j10;
            i22 = i13;
            if ((599187 & i22) == 599186) {
                if (i16 != 0) {
                    interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                } else {
                    interfaceC4280i3 = interfaceC4280i2;
                }
                if (i18 != 0) {
                    c3076h2 = null;
                }
                if (i20 != 0) {
                    j12 = C7017y.f23612i;
                } else {
                    j12 = j11;
                }
                j11 = j12;
                InterfaceC4280i interfaceC4280i1111112 = interfaceC4280i3;
                c25613q = c25613qMo31819i;
                C5632u.m8234a(interfaceC4280i1111112, null, C1853i.m3073c(2129364244, true, new InterfaceC21238q<InterfaceC5635v, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                    @Override // p803oi.InterfaceC21238q
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC5635v interfaceC5635v, InterfaceC25604n interfaceC25604n2, Integer num) {
                        invoke(interfaceC5635v, interfaceC25604n2, num.intValue());
                        return Unit.f64582a;
                    }

                    public final void invoke(InterfaceC5635v BoxWithConstraints, InterfaceC25604n interfaceC25604n2, int i23) {
                        int i24;
                        C19981l.m26525g(BoxWithConstraints, "$this$BoxWithConstraints");
                        if ((i23 & 6) == 0) {
                            i24 = i23 | (interfaceC25604n2.mo31809O(BoxWithConstraints) ? 4 : 2);
                        } else {
                            i24 = i23;
                        }
                        if ((i24 & 19) == 18 && interfaceC25604n2.mo31820j()) {
                            interfaceC25604n2.mo31803I();
                            return;
                        }
                        C25661T c25661tM31983a = C25662U.m31983a(interfaceC25604n2);
                        interfaceC25604n2.mo31810P(-1224400529);
                        boolean zMo31809O = interfaceC25604n2.mo31809O(text) | interfaceC25604n2.mo31809O(baseStyle) | interfaceC25604n2.mo31814d(f11) | interfaceC25604n2.mo31815e(i14) | interfaceC25604n2.mo31809O(interfaceC4280i3);
                        String str = text;
                        C25665X c25665xScale = baseStyle;
                        int i25 = i14;
                        float f12 = f11;
                        Object objMo31795A = interfaceC25604n2.mo31795A();
                        if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                            if (C25661T.m31981a(c25661tM31983a, str, c25665xScale, 0, BoxWithConstraints.mo8235c(), 988).f88232b.f88320f > i25) {
                                c25665xScale = AMSUIKitTypographyKt.scale(c25665xScale, f12);
                            }
                            interfaceC25604n2.mo31830t(c25665xScale);
                            objMo31795A = c25665xScale;
                        }
                        interfaceC25604n2.mo31804J();
                        C23995S5.m30325b(text, interfaceC4280i3, j12, 0L, null, null, null, 0L, null, c3076h2, 0L, 0, false, 0, 0, null, (C25665X) objMo31795A, interfaceC25604n2, 0, 0, 130040);
                    }
                }, c25613qMo31819i), c25613q, ((i22 >> 12) & 14) | 3072, 6);
                interfaceC4280i4 = interfaceC4280i1111112;
            } else {
                if (i16 != 0) {
                    interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                } else {
                    interfaceC4280i3 = interfaceC4280i2;
                }
                if (i18 != 0) {
                    c3076h2 = null;
                }
                if (i20 != 0) {
                    j12 = C7017y.f23612i;
                } else {
                    j12 = j11;
                }
                j11 = j12;
                InterfaceC4280i interfaceC4280i1111113 = interfaceC4280i3;
                c25613q = c25613qMo31819i;
                C5632u.m8234a(interfaceC4280i1111113, null, C1853i.m3073c(2129364244, true, new InterfaceC21238q<InterfaceC5635v, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                    @Override // p803oi.InterfaceC21238q
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC5635v interfaceC5635v, InterfaceC25604n interfaceC25604n2, Integer num) {
                        invoke(interfaceC5635v, interfaceC25604n2, num.intValue());
                        return Unit.f64582a;
                    }

                    public final void invoke(InterfaceC5635v BoxWithConstraints, InterfaceC25604n interfaceC25604n2, int i23) {
                        int i24;
                        C19981l.m26525g(BoxWithConstraints, "$this$BoxWithConstraints");
                        if ((i23 & 6) == 0) {
                            i24 = i23 | (interfaceC25604n2.mo31809O(BoxWithConstraints) ? 4 : 2);
                        } else {
                            i24 = i23;
                        }
                        if ((i24 & 19) == 18 && interfaceC25604n2.mo31820j()) {
                            interfaceC25604n2.mo31803I();
                            return;
                        }
                        C25661T c25661tM31983a = C25662U.m31983a(interfaceC25604n2);
                        interfaceC25604n2.mo31810P(-1224400529);
                        boolean zMo31809O = interfaceC25604n2.mo31809O(text) | interfaceC25604n2.mo31809O(baseStyle) | interfaceC25604n2.mo31814d(f11) | interfaceC25604n2.mo31815e(i14) | interfaceC25604n2.mo31809O(interfaceC4280i3);
                        String str = text;
                        C25665X c25665xScale = baseStyle;
                        int i25 = i14;
                        float f12 = f11;
                        Object objMo31795A = interfaceC25604n2.mo31795A();
                        if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                            if (C25661T.m31981a(c25661tM31983a, str, c25665xScale, 0, BoxWithConstraints.mo8235c(), 988).f88232b.f88320f > i25) {
                                c25665xScale = AMSUIKitTypographyKt.scale(c25665xScale, f12);
                            }
                            interfaceC25604n2.mo31830t(c25665xScale);
                            objMo31795A = c25665xScale;
                        }
                        interfaceC25604n2.mo31804J();
                        C23995S5.m30325b(text, interfaceC4280i3, j12, 0L, null, null, null, 0L, null, c3076h2, 0L, 0, false, 0, 0, null, (C25665X) objMo31795A, interfaceC25604n2, 0, 0, 130040);
                    }
                }, c25613qMo31819i), c25613q, ((i22 >> 12) & 14) | 3072, 6);
                interfaceC4280i4 = interfaceC4280i1111113;
            }
            c3076h3 = c3076h2;
            j13 = j11;
            c25550s0M31919a0 = c25613q.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.ui.components.o
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        int iIntValue = ((Integer) obj2).intValue();
                        String str = text;
                        C25665X c25665x = baseStyle;
                        int i23 = i11;
                        int i24 = i12;
                        return AutoSizeTextKt.AutoSizeText_Xh_q3k0$lambda$0(str, c25665x, f10, i10, interfaceC4280i4, c3076h3, j13, i23, i24, (InterfaceC25604n) obj, iIntValue);
                    }
                };
            }
        }
        i13 |= 196608;
        c3076h2 = c3076h;
        i20 = i12 & 64;
        if (i20 != 0) {
            if ((1572864 & i11) == 0) {
                j11 = j10;
                if (c25613qMo31819i.mo31816f(j11)) {
                    i21 = 1048576;
                } else {
                    i21 = 524288;
                }
                i13 |= i21;
            }
            i22 = i13;
            if ((599187 & i22) == 599186) {
                if (i16 != 0) {
                    interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                } else {
                    interfaceC4280i3 = interfaceC4280i2;
                }
                if (i18 != 0) {
                    c3076h2 = null;
                }
                if (i20 != 0) {
                    j12 = C7017y.f23612i;
                } else {
                    j12 = j11;
                }
                j11 = j12;
                InterfaceC4280i interfaceC4280i1111114 = interfaceC4280i3;
                c25613q = c25613qMo31819i;
                C5632u.m8234a(interfaceC4280i1111114, null, C1853i.m3073c(2129364244, true, new InterfaceC21238q<InterfaceC5635v, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                    @Override // p803oi.InterfaceC21238q
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC5635v interfaceC5635v, InterfaceC25604n interfaceC25604n2, Integer num) {
                        invoke(interfaceC5635v, interfaceC25604n2, num.intValue());
                        return Unit.f64582a;
                    }

                    public final void invoke(InterfaceC5635v BoxWithConstraints, InterfaceC25604n interfaceC25604n2, int i23) {
                        int i24;
                        C19981l.m26525g(BoxWithConstraints, "$this$BoxWithConstraints");
                        if ((i23 & 6) == 0) {
                            i24 = i23 | (interfaceC25604n2.mo31809O(BoxWithConstraints) ? 4 : 2);
                        } else {
                            i24 = i23;
                        }
                        if ((i24 & 19) == 18 && interfaceC25604n2.mo31820j()) {
                            interfaceC25604n2.mo31803I();
                            return;
                        }
                        C25661T c25661tM31983a = C25662U.m31983a(interfaceC25604n2);
                        interfaceC25604n2.mo31810P(-1224400529);
                        boolean zMo31809O = interfaceC25604n2.mo31809O(text) | interfaceC25604n2.mo31809O(baseStyle) | interfaceC25604n2.mo31814d(f11) | interfaceC25604n2.mo31815e(i14) | interfaceC25604n2.mo31809O(interfaceC4280i3);
                        String str = text;
                        C25665X c25665xScale = baseStyle;
                        int i25 = i14;
                        float f12 = f11;
                        Object objMo31795A = interfaceC25604n2.mo31795A();
                        if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                            if (C25661T.m31981a(c25661tM31983a, str, c25665xScale, 0, BoxWithConstraints.mo8235c(), 988).f88232b.f88320f > i25) {
                                c25665xScale = AMSUIKitTypographyKt.scale(c25665xScale, f12);
                            }
                            interfaceC25604n2.mo31830t(c25665xScale);
                            objMo31795A = c25665xScale;
                        }
                        interfaceC25604n2.mo31804J();
                        C23995S5.m30325b(text, interfaceC4280i3, j12, 0L, null, null, null, 0L, null, c3076h2, 0L, 0, false, 0, 0, null, (C25665X) objMo31795A, interfaceC25604n2, 0, 0, 130040);
                    }
                }, c25613qMo31819i), c25613q, ((i22 >> 12) & 14) | 3072, 6);
                interfaceC4280i4 = interfaceC4280i1111114;
            } else {
                if (i16 != 0) {
                    interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                } else {
                    interfaceC4280i3 = interfaceC4280i2;
                }
                if (i18 != 0) {
                    c3076h2 = null;
                }
                if (i20 != 0) {
                    j12 = C7017y.f23612i;
                } else {
                    j12 = j11;
                }
                j11 = j12;
                InterfaceC4280i interfaceC4280i1111115 = interfaceC4280i3;
                c25613q = c25613qMo31819i;
                C5632u.m8234a(interfaceC4280i1111115, null, C1853i.m3073c(2129364244, true, new InterfaceC21238q<InterfaceC5635v, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                    @Override // p803oi.InterfaceC21238q
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC5635v interfaceC5635v, InterfaceC25604n interfaceC25604n2, Integer num) {
                        invoke(interfaceC5635v, interfaceC25604n2, num.intValue());
                        return Unit.f64582a;
                    }

                    public final void invoke(InterfaceC5635v BoxWithConstraints, InterfaceC25604n interfaceC25604n2, int i23) {
                        int i24;
                        C19981l.m26525g(BoxWithConstraints, "$this$BoxWithConstraints");
                        if ((i23 & 6) == 0) {
                            i24 = i23 | (interfaceC25604n2.mo31809O(BoxWithConstraints) ? 4 : 2);
                        } else {
                            i24 = i23;
                        }
                        if ((i24 & 19) == 18 && interfaceC25604n2.mo31820j()) {
                            interfaceC25604n2.mo31803I();
                            return;
                        }
                        C25661T c25661tM31983a = C25662U.m31983a(interfaceC25604n2);
                        interfaceC25604n2.mo31810P(-1224400529);
                        boolean zMo31809O = interfaceC25604n2.mo31809O(text) | interfaceC25604n2.mo31809O(baseStyle) | interfaceC25604n2.mo31814d(f11) | interfaceC25604n2.mo31815e(i14) | interfaceC25604n2.mo31809O(interfaceC4280i3);
                        String str = text;
                        C25665X c25665xScale = baseStyle;
                        int i25 = i14;
                        float f12 = f11;
                        Object objMo31795A = interfaceC25604n2.mo31795A();
                        if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                            if (C25661T.m31981a(c25661tM31983a, str, c25665xScale, 0, BoxWithConstraints.mo8235c(), 988).f88232b.f88320f > i25) {
                                c25665xScale = AMSUIKitTypographyKt.scale(c25665xScale, f12);
                            }
                            interfaceC25604n2.mo31830t(c25665xScale);
                            objMo31795A = c25665xScale;
                        }
                        interfaceC25604n2.mo31804J();
                        C23995S5.m30325b(text, interfaceC4280i3, j12, 0L, null, null, null, 0L, null, c3076h2, 0L, 0, false, 0, 0, null, (C25665X) objMo31795A, interfaceC25604n2, 0, 0, 130040);
                    }
                }, c25613qMo31819i), c25613q, ((i22 >> 12) & 14) | 3072, 6);
                interfaceC4280i4 = interfaceC4280i1111115;
            }
            c3076h3 = c3076h2;
            j13 = j11;
            c25550s0M31919a0 = c25613q.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.ui.components.o
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        int iIntValue = ((Integer) obj2).intValue();
                        String str = text;
                        C25665X c25665x = baseStyle;
                        int i23 = i11;
                        int i24 = i12;
                        return AutoSizeTextKt.AutoSizeText_Xh_q3k0$lambda$0(str, c25665x, f10, i10, interfaceC4280i4, c3076h3, j13, i23, i24, (InterfaceC25604n) obj, iIntValue);
                    }
                };
            }
        }
        i13 |= 1572864;
        j11 = j10;
        i22 = i13;
        if ((599187 & i22) == 599186) {
            if (i16 != 0) {
                interfaceC4280i3 = InterfaceC4280i.a.f14547a;
            } else {
                interfaceC4280i3 = interfaceC4280i2;
            }
            if (i18 != 0) {
                c3076h2 = null;
            }
            if (i20 != 0) {
                j12 = C7017y.f23612i;
            } else {
                j12 = j11;
            }
            j11 = j12;
            InterfaceC4280i interfaceC4280i1111116 = interfaceC4280i3;
            c25613q = c25613qMo31819i;
            C5632u.m8234a(interfaceC4280i1111116, null, C1853i.m3073c(2129364244, true, new InterfaceC21238q<InterfaceC5635v, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                @Override // p803oi.InterfaceC21238q
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC5635v interfaceC5635v, InterfaceC25604n interfaceC25604n2, Integer num) {
                    invoke(interfaceC5635v, interfaceC25604n2, num.intValue());
                    return Unit.f64582a;
                }

                public final void invoke(InterfaceC5635v BoxWithConstraints, InterfaceC25604n interfaceC25604n2, int i23) {
                    int i24;
                    C19981l.m26525g(BoxWithConstraints, "$this$BoxWithConstraints");
                    if ((i23 & 6) == 0) {
                        i24 = i23 | (interfaceC25604n2.mo31809O(BoxWithConstraints) ? 4 : 2);
                    } else {
                        i24 = i23;
                    }
                    if ((i24 & 19) == 18 && interfaceC25604n2.mo31820j()) {
                        interfaceC25604n2.mo31803I();
                        return;
                    }
                    C25661T c25661tM31983a = C25662U.m31983a(interfaceC25604n2);
                    interfaceC25604n2.mo31810P(-1224400529);
                    boolean zMo31809O = interfaceC25604n2.mo31809O(text) | interfaceC25604n2.mo31809O(baseStyle) | interfaceC25604n2.mo31814d(f11) | interfaceC25604n2.mo31815e(i14) | interfaceC25604n2.mo31809O(interfaceC4280i3);
                    String str = text;
                    C25665X c25665xScale = baseStyle;
                    int i25 = i14;
                    float f12 = f11;
                    Object objMo31795A = interfaceC25604n2.mo31795A();
                    if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                        if (C25661T.m31981a(c25661tM31983a, str, c25665xScale, 0, BoxWithConstraints.mo8235c(), 988).f88232b.f88320f > i25) {
                            c25665xScale = AMSUIKitTypographyKt.scale(c25665xScale, f12);
                        }
                        interfaceC25604n2.mo31830t(c25665xScale);
                        objMo31795A = c25665xScale;
                    }
                    interfaceC25604n2.mo31804J();
                    C23995S5.m30325b(text, interfaceC4280i3, j12, 0L, null, null, null, 0L, null, c3076h2, 0L, 0, false, 0, 0, null, (C25665X) objMo31795A, interfaceC25604n2, 0, 0, 130040);
                }
            }, c25613qMo31819i), c25613q, ((i22 >> 12) & 14) | 3072, 6);
            interfaceC4280i4 = interfaceC4280i1111116;
        } else {
            if (i16 != 0) {
                interfaceC4280i3 = InterfaceC4280i.a.f14547a;
            } else {
                interfaceC4280i3 = interfaceC4280i2;
            }
            if (i18 != 0) {
                c3076h2 = null;
            }
            if (i20 != 0) {
                j12 = C7017y.f23612i;
            } else {
                j12 = j11;
            }
            j11 = j12;
            InterfaceC4280i interfaceC4280i1111117 = interfaceC4280i3;
            c25613q = c25613qMo31819i;
            C5632u.m8234a(interfaceC4280i1111117, null, C1853i.m3073c(2129364244, true, new InterfaceC21238q<InterfaceC5635v, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                @Override // p803oi.InterfaceC21238q
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC5635v interfaceC5635v, InterfaceC25604n interfaceC25604n2, Integer num) {
                    invoke(interfaceC5635v, interfaceC25604n2, num.intValue());
                    return Unit.f64582a;
                }

                public final void invoke(InterfaceC5635v BoxWithConstraints, InterfaceC25604n interfaceC25604n2, int i23) {
                    int i24;
                    C19981l.m26525g(BoxWithConstraints, "$this$BoxWithConstraints");
                    if ((i23 & 6) == 0) {
                        i24 = i23 | (interfaceC25604n2.mo31809O(BoxWithConstraints) ? 4 : 2);
                    } else {
                        i24 = i23;
                    }
                    if ((i24 & 19) == 18 && interfaceC25604n2.mo31820j()) {
                        interfaceC25604n2.mo31803I();
                        return;
                    }
                    C25661T c25661tM31983a = C25662U.m31983a(interfaceC25604n2);
                    interfaceC25604n2.mo31810P(-1224400529);
                    boolean zMo31809O = interfaceC25604n2.mo31809O(text) | interfaceC25604n2.mo31809O(baseStyle) | interfaceC25604n2.mo31814d(f11) | interfaceC25604n2.mo31815e(i14) | interfaceC25604n2.mo31809O(interfaceC4280i3);
                    String str = text;
                    C25665X c25665xScale = baseStyle;
                    int i25 = i14;
                    float f12 = f11;
                    Object objMo31795A = interfaceC25604n2.mo31795A();
                    if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                        if (C25661T.m31981a(c25661tM31983a, str, c25665xScale, 0, BoxWithConstraints.mo8235c(), 988).f88232b.f88320f > i25) {
                            c25665xScale = AMSUIKitTypographyKt.scale(c25665xScale, f12);
                        }
                        interfaceC25604n2.mo31830t(c25665xScale);
                        objMo31795A = c25665xScale;
                    }
                    interfaceC25604n2.mo31804J();
                    C23995S5.m30325b(text, interfaceC4280i3, j12, 0L, null, null, null, 0L, null, c3076h2, 0L, 0, false, 0, 0, null, (C25665X) objMo31795A, interfaceC25604n2, 0, 0, 130040);
                }
            }, c25613qMo31819i), c25613q, ((i22 >> 12) & 14) | 3072, 6);
            interfaceC4280i4 = interfaceC4280i1111117;
        }
        c3076h3 = c3076h2;
        j13 = j11;
        c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.ui.components.o
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    String str = text;
                    C25665X c25665x = baseStyle;
                    int i23 = i11;
                    int i24 = i12;
                    return AutoSizeTextKt.AutoSizeText_Xh_q3k0$lambda$0(str, c25665x, f10, i10, interfaceC4280i4, c3076h3, j13, i23, i24, (InterfaceC25604n) obj, iIntValue);
                }
            };
        }
    }

    private static final void AutoSizeTextPreview(InterfaceC25604n interfaceC25604n, final int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1880345472);
        if (i10 == 0 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            AMSUIKitThemeKt.AMSUIKitTheme(false, false, null, null, null, null, null, ComposableSingletons$AutoSizeTextKt.INSTANCE.m32728getLambda$983237316$AMSUIKit_release(), c25613qMo31819i, 12582912, 127);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.ui.components.p
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    return AutoSizeTextKt.AutoSizeTextPreview$lambda$1(i10, (InterfaceC25604n) obj, iIntValue);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AutoSizeTextPreview$lambda$1(int i10, InterfaceC25604n interfaceC25604n, int i11) {
        AutoSizeTextPreview(interfaceC25604n, C13017o.m16738m(i10 | 1));
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AutoSizeText_Xh_q3k0$lambda$0(String str, C25665X c25665x, float f10, int i10, InterfaceC4280i interfaceC4280i, C3076h c3076h, long j10, int i11, int i12, InterfaceC25604n interfaceC25604n, int i13) {
        m32724AutoSizeTextXh_q3k0(str, c25665x, f10, i10, interfaceC4280i, c3076h, j10, interfaceC25604n, C13017o.m16738m(i11 | 1), i12);
        return Unit.f64582a;
    }
}
