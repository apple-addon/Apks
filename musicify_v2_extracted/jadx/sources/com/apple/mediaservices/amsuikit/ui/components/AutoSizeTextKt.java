package com.apple.mediaservices.amsuikit.ui.components;

import S.C2093u;
import S.InterfaceC2095v;
import V0.C2558y;
import com.apple.android.music.playback.BR;
import com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitThemeKt;
import com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitTypographyKt;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.exoplayer2.util.MimeTypes;
import kotlin.Metadata;
import kotlin.Unit;
import p446w0.S5;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.S0;
import p507z1.T;
import p507z1.U;
import p507z1.X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\u001aO\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\r\u001a\u00020\fH\u0001¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u000f\u0010\u0012\u001a\u00020\u000eH\u0003¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"", MimeTypes.BASE_TYPE_TEXT, "Lz1/X;", "baseStyle", "", "fontScale", "", "linesBeforeScaling", "LO0/i;", "modifier", "LK1/h;", TtmlNode.ATTR_TTS_TEXT_ALIGN, "LV0/y;", TtmlNode.ATTR_TTS_COLOR, "", "AutoSizeText-Xh_q3k0", "(Ljava/lang/String;Lz1/X;FILO0/i;LK1/h;JLz0/n;II)V", "AutoSizeText", "AutoSizeTextPreview", "(Lz0/n;I)V", "AMSUIKit_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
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
    public static final void m419AutoSizeTextXh_q3k0(final String text, final X baseStyle, final float f10, final int i10, O0.i iVar, K1.h hVar, long j10, InterfaceC6988n interfaceC6988n, final int i11, final int i12) {
        int i13;
        final float f11;
        final int i14;
        int i15;
        int i16;
        O0.i iVar2;
        int i17;
        int i18;
        final K1.h hVar2;
        int i19;
        int i20;
        long j11;
        int i21;
        int i22;
        final O0.i iVar3;
        final long j12;
        C6994q c6994q;
        final O0.i iVar4;
        final K1.h hVar3;
        final long j13;
        S0 s0A0;
        kotlin.jvm.internal.l.g(text, "text");
        kotlin.jvm.internal.l.g(baseStyle, "baseStyle");
        C6994q c6994qI = interfaceC6988n.i(-1727057986);
        if ((i12 & 1) != 0) {
            i13 = i11 | 6;
        } else if ((i11 & 6) == 0) {
            i13 = (c6994qI.O(text) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        if ((i12 & 2) != 0) {
            i13 |= 48;
        } else if ((i11 & 48) == 0) {
            i13 |= c6994qI.O(baseStyle) ? 32 : 16;
        }
        if ((i12 & 4) == 0) {
            if ((i11 & BR.showDescription) == 0) {
                f11 = f10;
                i13 |= c6994qI.d(f11) ? 256 : 128;
            }
            if ((i12 & 8) != 0) {
                if ((i11 & 3072) == 0) {
                    i14 = i10;
                    if (c6994qI.e(i14)) {
                        i15 = com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                    } else {
                        i15 = 1024;
                    }
                    i13 |= i15;
                }
                i16 = i12 & 16;
                if (i16 != 0) {
                    if ((i11 & 24576) == 0) {
                        iVar2 = iVar;
                        if (c6994qI.O(iVar2)) {
                            i17 = com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                        } else {
                            i17 = com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
                        }
                        i13 |= i17;
                    }
                    i18 = i12 & 32;
                    if (i18 != 0) {
                        if ((196608 & i11) == 0) {
                            hVar2 = hVar;
                            if (c6994qI.O(hVar2)) {
                                i19 = 131072;
                            } else {
                                i19 = com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
                            }
                            i13 |= i19;
                        }
                        i20 = i12 & 64;
                        if (i20 != 0) {
                            if ((1572864 & i11) == 0) {
                                j11 = j10;
                                if (c6994qI.f(j11)) {
                                    i21 = 1048576;
                                } else {
                                    i21 = 524288;
                                }
                                i13 |= i21;
                            }
                            i22 = i13;
                            if ((599187 & i22) == 599186 || !c6994qI.j()) {
                                if (i16 != 0) {
                                    iVar3 = O0.i.a.f14365a;
                                } else {
                                    iVar3 = iVar2;
                                }
                                if (i18 != 0) {
                                    hVar2 = null;
                                }
                                if (i20 != 0) {
                                    j12 = C2558y.f23311i;
                                } else {
                                    j12 = j11;
                                }
                                j11 = j12;
                                O0.i iVar5 = iVar3;
                                c6994q = c6994qI;
                                C2093u.a(iVar5, null, H0.i.c(2129364244, true, new p308oi.q<InterfaceC2095v, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                                    @Override // p308oi.q
                                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2095v interfaceC2095v, InterfaceC6988n interfaceC6988n2, Integer num) {
                                        invoke(interfaceC2095v, interfaceC6988n2, num.intValue());
                                        return Unit.f62964a;
                                    }

                                    public final void invoke(InterfaceC2095v BoxWithConstraints, InterfaceC6988n interfaceC6988n2, int i23) {
                                        int i24;
                                        kotlin.jvm.internal.l.g(BoxWithConstraints, "$this$BoxWithConstraints");
                                        if ((i23 & 6) == 0) {
                                            i24 = i23 | (interfaceC6988n2.O(BoxWithConstraints) ? 4 : 2);
                                        } else {
                                            i24 = i23;
                                        }
                                        if ((i24 & 19) == 18 && interfaceC6988n2.j()) {
                                            interfaceC6988n2.I();
                                            return;
                                        }
                                        T tA = U.a(interfaceC6988n2);
                                        interfaceC6988n2.P(-1224400529);
                                        boolean zO = interfaceC6988n2.O(text) | interfaceC6988n2.O(baseStyle) | interfaceC6988n2.d(f11) | interfaceC6988n2.e(i14) | interfaceC6988n2.O(iVar3);
                                        String str = text;
                                        X xScale = baseStyle;
                                        int i25 = i14;
                                        float f12 = f11;
                                        Object objA = interfaceC6988n2.A();
                                        if (zO || objA == InterfaceC6988n.a.f86081a) {
                                            if (T.a(tA, str, xScale, 0, BoxWithConstraints.c(), 988).f86314b.f86402f > i25) {
                                                xScale = AMSUIKitTypographyKt.scale(xScale, f12);
                                            }
                                            interfaceC6988n2.t(xScale);
                                            objA = xScale;
                                        }
                                        interfaceC6988n2.J();
                                        S5.b(text, iVar3, j12, 0L, null, null, null, 0L, null, hVar2, 0L, 0, false, 0, 0, null, (X) objA, interfaceC6988n2, 0, 0, 130040);
                                    }
                                }, c6994qI), c6994q, ((i22 >> 12) & 14) | 3072, 6);
                                iVar4 = iVar5;
                            } else {
                                c6994qI.I();
                                iVar4 = iVar2;
                                c6994q = c6994qI;
                            }
                            hVar3 = hVar2;
                            j13 = j11;
                            s0A0 = c6994q.a0();
                            if (s0A0 != null) {
                                s0A0.f85921d = new p308oi.p() { // from class: com.apple.mediaservices.amsuikit.ui.components.o
                                    @Override // p308oi.p
                                    public final Object invoke(Object obj, Object obj2) {
                                        int iIntValue = ((Integer) obj2).intValue();
                                        String str = text;
                                        X x10 = baseStyle;
                                        int i23 = i11;
                                        int i24 = i12;
                                        return AutoSizeTextKt.AutoSizeText_Xh_q3k0$lambda$0(str, x10, f10, i10, iVar4, hVar3, j13, i23, i24, (InterfaceC6988n) obj, iIntValue);
                                    }
                                };
                            }
                        }
                        i13 |= 1572864;
                        j11 = j10;
                        i22 = i13;
                        if ((599187 & i22) == 599186) {
                            if (i16 != 0) {
                                iVar3 = O0.i.a.f14365a;
                            } else {
                                iVar3 = iVar2;
                            }
                            if (i18 != 0) {
                                hVar2 = null;
                            }
                            if (i20 != 0) {
                                j12 = C2558y.f23311i;
                            } else {
                                j12 = j11;
                            }
                            j11 = j12;
                            O0.i iVar6 = iVar3;
                            c6994q = c6994qI;
                            C2093u.a(iVar6, null, H0.i.c(2129364244, true, new p308oi.q<InterfaceC2095v, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                                @Override // p308oi.q
                                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2095v interfaceC2095v, InterfaceC6988n interfaceC6988n2, Integer num) {
                                    invoke(interfaceC2095v, interfaceC6988n2, num.intValue());
                                    return Unit.f62964a;
                                }

                                public final void invoke(InterfaceC2095v BoxWithConstraints, InterfaceC6988n interfaceC6988n2, int i23) {
                                    int i24;
                                    kotlin.jvm.internal.l.g(BoxWithConstraints, "$this$BoxWithConstraints");
                                    if ((i23 & 6) == 0) {
                                        i24 = i23 | (interfaceC6988n2.O(BoxWithConstraints) ? 4 : 2);
                                    } else {
                                        i24 = i23;
                                    }
                                    if ((i24 & 19) == 18 && interfaceC6988n2.j()) {
                                        interfaceC6988n2.I();
                                        return;
                                    }
                                    T tA = U.a(interfaceC6988n2);
                                    interfaceC6988n2.P(-1224400529);
                                    boolean zO = interfaceC6988n2.O(text) | interfaceC6988n2.O(baseStyle) | interfaceC6988n2.d(f11) | interfaceC6988n2.e(i14) | interfaceC6988n2.O(iVar3);
                                    String str = text;
                                    X xScale = baseStyle;
                                    int i25 = i14;
                                    float f12 = f11;
                                    Object objA = interfaceC6988n2.A();
                                    if (zO || objA == InterfaceC6988n.a.f86081a) {
                                        if (T.a(tA, str, xScale, 0, BoxWithConstraints.c(), 988).f86314b.f86402f > i25) {
                                            xScale = AMSUIKitTypographyKt.scale(xScale, f12);
                                        }
                                        interfaceC6988n2.t(xScale);
                                        objA = xScale;
                                    }
                                    interfaceC6988n2.J();
                                    S5.b(text, iVar3, j12, 0L, null, null, null, 0L, null, hVar2, 0L, 0, false, 0, 0, null, (X) objA, interfaceC6988n2, 0, 0, 130040);
                                }
                            }, c6994qI), c6994q, ((i22 >> 12) & 14) | 3072, 6);
                            iVar4 = iVar6;
                        } else {
                            if (i16 != 0) {
                                iVar3 = O0.i.a.f14365a;
                            } else {
                                iVar3 = iVar2;
                            }
                            if (i18 != 0) {
                                hVar2 = null;
                            }
                            if (i20 != 0) {
                                j12 = C2558y.f23311i;
                            } else {
                                j12 = j11;
                            }
                            j11 = j12;
                            O0.i iVar7 = iVar3;
                            c6994q = c6994qI;
                            C2093u.a(iVar7, null, H0.i.c(2129364244, true, new p308oi.q<InterfaceC2095v, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                                @Override // p308oi.q
                                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2095v interfaceC2095v, InterfaceC6988n interfaceC6988n2, Integer num) {
                                    invoke(interfaceC2095v, interfaceC6988n2, num.intValue());
                                    return Unit.f62964a;
                                }

                                public final void invoke(InterfaceC2095v BoxWithConstraints, InterfaceC6988n interfaceC6988n2, int i23) {
                                    int i24;
                                    kotlin.jvm.internal.l.g(BoxWithConstraints, "$this$BoxWithConstraints");
                                    if ((i23 & 6) == 0) {
                                        i24 = i23 | (interfaceC6988n2.O(BoxWithConstraints) ? 4 : 2);
                                    } else {
                                        i24 = i23;
                                    }
                                    if ((i24 & 19) == 18 && interfaceC6988n2.j()) {
                                        interfaceC6988n2.I();
                                        return;
                                    }
                                    T tA = U.a(interfaceC6988n2);
                                    interfaceC6988n2.P(-1224400529);
                                    boolean zO = interfaceC6988n2.O(text) | interfaceC6988n2.O(baseStyle) | interfaceC6988n2.d(f11) | interfaceC6988n2.e(i14) | interfaceC6988n2.O(iVar3);
                                    String str = text;
                                    X xScale = baseStyle;
                                    int i25 = i14;
                                    float f12 = f11;
                                    Object objA = interfaceC6988n2.A();
                                    if (zO || objA == InterfaceC6988n.a.f86081a) {
                                        if (T.a(tA, str, xScale, 0, BoxWithConstraints.c(), 988).f86314b.f86402f > i25) {
                                            xScale = AMSUIKitTypographyKt.scale(xScale, f12);
                                        }
                                        interfaceC6988n2.t(xScale);
                                        objA = xScale;
                                    }
                                    interfaceC6988n2.J();
                                    S5.b(text, iVar3, j12, 0L, null, null, null, 0L, null, hVar2, 0L, 0, false, 0, 0, null, (X) objA, interfaceC6988n2, 0, 0, 130040);
                                }
                            }, c6994qI), c6994q, ((i22 >> 12) & 14) | 3072, 6);
                            iVar4 = iVar7;
                        }
                        hVar3 = hVar2;
                        j13 = j11;
                        s0A0 = c6994q.a0();
                        if (s0A0 != null) {
                            s0A0.f85921d = new p308oi.p() { // from class: com.apple.mediaservices.amsuikit.ui.components.o
                                @Override // p308oi.p
                                public final Object invoke(Object obj, Object obj2) {
                                    int iIntValue = ((Integer) obj2).intValue();
                                    String str = text;
                                    X x10 = baseStyle;
                                    int i23 = i11;
                                    int i24 = i12;
                                    return AutoSizeTextKt.AutoSizeText_Xh_q3k0$lambda$0(str, x10, f10, i10, iVar4, hVar3, j13, i23, i24, (InterfaceC6988n) obj, iIntValue);
                                }
                            };
                        }
                    }
                    i13 |= 196608;
                    hVar2 = hVar;
                    i20 = i12 & 64;
                    if (i20 != 0) {
                        if ((1572864 & i11) == 0) {
                            j11 = j10;
                            if (c6994qI.f(j11)) {
                                i21 = 1048576;
                            } else {
                                i21 = 524288;
                            }
                            i13 |= i21;
                        }
                        i22 = i13;
                        if ((599187 & i22) == 599186) {
                            if (i16 != 0) {
                                iVar3 = O0.i.a.f14365a;
                            } else {
                                iVar3 = iVar2;
                            }
                            if (i18 != 0) {
                                hVar2 = null;
                            }
                            if (i20 != 0) {
                                j12 = C2558y.f23311i;
                            } else {
                                j12 = j11;
                            }
                            j11 = j12;
                            O0.i iVar8 = iVar3;
                            c6994q = c6994qI;
                            C2093u.a(iVar8, null, H0.i.c(2129364244, true, new p308oi.q<InterfaceC2095v, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                                @Override // p308oi.q
                                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2095v interfaceC2095v, InterfaceC6988n interfaceC6988n2, Integer num) {
                                    invoke(interfaceC2095v, interfaceC6988n2, num.intValue());
                                    return Unit.f62964a;
                                }

                                public final void invoke(InterfaceC2095v BoxWithConstraints, InterfaceC6988n interfaceC6988n2, int i23) {
                                    int i24;
                                    kotlin.jvm.internal.l.g(BoxWithConstraints, "$this$BoxWithConstraints");
                                    if ((i23 & 6) == 0) {
                                        i24 = i23 | (interfaceC6988n2.O(BoxWithConstraints) ? 4 : 2);
                                    } else {
                                        i24 = i23;
                                    }
                                    if ((i24 & 19) == 18 && interfaceC6988n2.j()) {
                                        interfaceC6988n2.I();
                                        return;
                                    }
                                    T tA = U.a(interfaceC6988n2);
                                    interfaceC6988n2.P(-1224400529);
                                    boolean zO = interfaceC6988n2.O(text) | interfaceC6988n2.O(baseStyle) | interfaceC6988n2.d(f11) | interfaceC6988n2.e(i14) | interfaceC6988n2.O(iVar3);
                                    String str = text;
                                    X xScale = baseStyle;
                                    int i25 = i14;
                                    float f12 = f11;
                                    Object objA = interfaceC6988n2.A();
                                    if (zO || objA == InterfaceC6988n.a.f86081a) {
                                        if (T.a(tA, str, xScale, 0, BoxWithConstraints.c(), 988).f86314b.f86402f > i25) {
                                            xScale = AMSUIKitTypographyKt.scale(xScale, f12);
                                        }
                                        interfaceC6988n2.t(xScale);
                                        objA = xScale;
                                    }
                                    interfaceC6988n2.J();
                                    S5.b(text, iVar3, j12, 0L, null, null, null, 0L, null, hVar2, 0L, 0, false, 0, 0, null, (X) objA, interfaceC6988n2, 0, 0, 130040);
                                }
                            }, c6994qI), c6994q, ((i22 >> 12) & 14) | 3072, 6);
                            iVar4 = iVar8;
                        } else {
                            if (i16 != 0) {
                                iVar3 = O0.i.a.f14365a;
                            } else {
                                iVar3 = iVar2;
                            }
                            if (i18 != 0) {
                                hVar2 = null;
                            }
                            if (i20 != 0) {
                                j12 = C2558y.f23311i;
                            } else {
                                j12 = j11;
                            }
                            j11 = j12;
                            O0.i iVar9 = iVar3;
                            c6994q = c6994qI;
                            C2093u.a(iVar9, null, H0.i.c(2129364244, true, new p308oi.q<InterfaceC2095v, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                                @Override // p308oi.q
                                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2095v interfaceC2095v, InterfaceC6988n interfaceC6988n2, Integer num) {
                                    invoke(interfaceC2095v, interfaceC6988n2, num.intValue());
                                    return Unit.f62964a;
                                }

                                public final void invoke(InterfaceC2095v BoxWithConstraints, InterfaceC6988n interfaceC6988n2, int i23) {
                                    int i24;
                                    kotlin.jvm.internal.l.g(BoxWithConstraints, "$this$BoxWithConstraints");
                                    if ((i23 & 6) == 0) {
                                        i24 = i23 | (interfaceC6988n2.O(BoxWithConstraints) ? 4 : 2);
                                    } else {
                                        i24 = i23;
                                    }
                                    if ((i24 & 19) == 18 && interfaceC6988n2.j()) {
                                        interfaceC6988n2.I();
                                        return;
                                    }
                                    T tA = U.a(interfaceC6988n2);
                                    interfaceC6988n2.P(-1224400529);
                                    boolean zO = interfaceC6988n2.O(text) | interfaceC6988n2.O(baseStyle) | interfaceC6988n2.d(f11) | interfaceC6988n2.e(i14) | interfaceC6988n2.O(iVar3);
                                    String str = text;
                                    X xScale = baseStyle;
                                    int i25 = i14;
                                    float f12 = f11;
                                    Object objA = interfaceC6988n2.A();
                                    if (zO || objA == InterfaceC6988n.a.f86081a) {
                                        if (T.a(tA, str, xScale, 0, BoxWithConstraints.c(), 988).f86314b.f86402f > i25) {
                                            xScale = AMSUIKitTypographyKt.scale(xScale, f12);
                                        }
                                        interfaceC6988n2.t(xScale);
                                        objA = xScale;
                                    }
                                    interfaceC6988n2.J();
                                    S5.b(text, iVar3, j12, 0L, null, null, null, 0L, null, hVar2, 0L, 0, false, 0, 0, null, (X) objA, interfaceC6988n2, 0, 0, 130040);
                                }
                            }, c6994qI), c6994q, ((i22 >> 12) & 14) | 3072, 6);
                            iVar4 = iVar9;
                        }
                        hVar3 = hVar2;
                        j13 = j11;
                        s0A0 = c6994q.a0();
                        if (s0A0 != null) {
                            s0A0.f85921d = new p308oi.p() { // from class: com.apple.mediaservices.amsuikit.ui.components.o
                                @Override // p308oi.p
                                public final Object invoke(Object obj, Object obj2) {
                                    int iIntValue = ((Integer) obj2).intValue();
                                    String str = text;
                                    X x10 = baseStyle;
                                    int i23 = i11;
                                    int i24 = i12;
                                    return AutoSizeTextKt.AutoSizeText_Xh_q3k0$lambda$0(str, x10, f10, i10, iVar4, hVar3, j13, i23, i24, (InterfaceC6988n) obj, iIntValue);
                                }
                            };
                        }
                    }
                    i13 |= 1572864;
                    j11 = j10;
                    i22 = i13;
                    if ((599187 & i22) == 599186) {
                        if (i16 != 0) {
                            iVar3 = O0.i.a.f14365a;
                        } else {
                            iVar3 = iVar2;
                        }
                        if (i18 != 0) {
                            hVar2 = null;
                        }
                        if (i20 != 0) {
                            j12 = C2558y.f23311i;
                        } else {
                            j12 = j11;
                        }
                        j11 = j12;
                        O0.i iVar10 = iVar3;
                        c6994q = c6994qI;
                        C2093u.a(iVar10, null, H0.i.c(2129364244, true, new p308oi.q<InterfaceC2095v, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                            @Override // p308oi.q
                            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2095v interfaceC2095v, InterfaceC6988n interfaceC6988n2, Integer num) {
                                invoke(interfaceC2095v, interfaceC6988n2, num.intValue());
                                return Unit.f62964a;
                            }

                            public final void invoke(InterfaceC2095v BoxWithConstraints, InterfaceC6988n interfaceC6988n2, int i23) {
                                int i24;
                                kotlin.jvm.internal.l.g(BoxWithConstraints, "$this$BoxWithConstraints");
                                if ((i23 & 6) == 0) {
                                    i24 = i23 | (interfaceC6988n2.O(BoxWithConstraints) ? 4 : 2);
                                } else {
                                    i24 = i23;
                                }
                                if ((i24 & 19) == 18 && interfaceC6988n2.j()) {
                                    interfaceC6988n2.I();
                                    return;
                                }
                                T tA = U.a(interfaceC6988n2);
                                interfaceC6988n2.P(-1224400529);
                                boolean zO = interfaceC6988n2.O(text) | interfaceC6988n2.O(baseStyle) | interfaceC6988n2.d(f11) | interfaceC6988n2.e(i14) | interfaceC6988n2.O(iVar3);
                                String str = text;
                                X xScale = baseStyle;
                                int i25 = i14;
                                float f12 = f11;
                                Object objA = interfaceC6988n2.A();
                                if (zO || objA == InterfaceC6988n.a.f86081a) {
                                    if (T.a(tA, str, xScale, 0, BoxWithConstraints.c(), 988).f86314b.f86402f > i25) {
                                        xScale = AMSUIKitTypographyKt.scale(xScale, f12);
                                    }
                                    interfaceC6988n2.t(xScale);
                                    objA = xScale;
                                }
                                interfaceC6988n2.J();
                                S5.b(text, iVar3, j12, 0L, null, null, null, 0L, null, hVar2, 0L, 0, false, 0, 0, null, (X) objA, interfaceC6988n2, 0, 0, 130040);
                            }
                        }, c6994qI), c6994q, ((i22 >> 12) & 14) | 3072, 6);
                        iVar4 = iVar10;
                    } else {
                        if (i16 != 0) {
                            iVar3 = O0.i.a.f14365a;
                        } else {
                            iVar3 = iVar2;
                        }
                        if (i18 != 0) {
                            hVar2 = null;
                        }
                        if (i20 != 0) {
                            j12 = C2558y.f23311i;
                        } else {
                            j12 = j11;
                        }
                        j11 = j12;
                        O0.i iVar11 = iVar3;
                        c6994q = c6994qI;
                        C2093u.a(iVar11, null, H0.i.c(2129364244, true, new p308oi.q<InterfaceC2095v, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                            @Override // p308oi.q
                            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2095v interfaceC2095v, InterfaceC6988n interfaceC6988n2, Integer num) {
                                invoke(interfaceC2095v, interfaceC6988n2, num.intValue());
                                return Unit.f62964a;
                            }

                            public final void invoke(InterfaceC2095v BoxWithConstraints, InterfaceC6988n interfaceC6988n2, int i23) {
                                int i24;
                                kotlin.jvm.internal.l.g(BoxWithConstraints, "$this$BoxWithConstraints");
                                if ((i23 & 6) == 0) {
                                    i24 = i23 | (interfaceC6988n2.O(BoxWithConstraints) ? 4 : 2);
                                } else {
                                    i24 = i23;
                                }
                                if ((i24 & 19) == 18 && interfaceC6988n2.j()) {
                                    interfaceC6988n2.I();
                                    return;
                                }
                                T tA = U.a(interfaceC6988n2);
                                interfaceC6988n2.P(-1224400529);
                                boolean zO = interfaceC6988n2.O(text) | interfaceC6988n2.O(baseStyle) | interfaceC6988n2.d(f11) | interfaceC6988n2.e(i14) | interfaceC6988n2.O(iVar3);
                                String str = text;
                                X xScale = baseStyle;
                                int i25 = i14;
                                float f12 = f11;
                                Object objA = interfaceC6988n2.A();
                                if (zO || objA == InterfaceC6988n.a.f86081a) {
                                    if (T.a(tA, str, xScale, 0, BoxWithConstraints.c(), 988).f86314b.f86402f > i25) {
                                        xScale = AMSUIKitTypographyKt.scale(xScale, f12);
                                    }
                                    interfaceC6988n2.t(xScale);
                                    objA = xScale;
                                }
                                interfaceC6988n2.J();
                                S5.b(text, iVar3, j12, 0L, null, null, null, 0L, null, hVar2, 0L, 0, false, 0, 0, null, (X) objA, interfaceC6988n2, 0, 0, 130040);
                            }
                        }, c6994qI), c6994q, ((i22 >> 12) & 14) | 3072, 6);
                        iVar4 = iVar11;
                    }
                    hVar3 = hVar2;
                    j13 = j11;
                    s0A0 = c6994q.a0();
                    if (s0A0 != null) {
                        s0A0.f85921d = new p308oi.p() { // from class: com.apple.mediaservices.amsuikit.ui.components.o
                            @Override // p308oi.p
                            public final Object invoke(Object obj, Object obj2) {
                                int iIntValue = ((Integer) obj2).intValue();
                                String str = text;
                                X x10 = baseStyle;
                                int i23 = i11;
                                int i24 = i12;
                                return AutoSizeTextKt.AutoSizeText_Xh_q3k0$lambda$0(str, x10, f10, i10, iVar4, hVar3, j13, i23, i24, (InterfaceC6988n) obj, iIntValue);
                            }
                        };
                    }
                }
                i13 |= 24576;
                iVar2 = iVar;
                i18 = i12 & 32;
                if (i18 != 0) {
                    if ((196608 & i11) == 0) {
                        hVar2 = hVar;
                        if (c6994qI.O(hVar2)) {
                            i19 = 131072;
                        } else {
                            i19 = com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
                        }
                        i13 |= i19;
                    }
                    i20 = i12 & 64;
                    if (i20 != 0) {
                        if ((1572864 & i11) == 0) {
                            j11 = j10;
                            if (c6994qI.f(j11)) {
                                i21 = 1048576;
                            } else {
                                i21 = 524288;
                            }
                            i13 |= i21;
                        }
                        i22 = i13;
                        if ((599187 & i22) == 599186) {
                            if (i16 != 0) {
                                iVar3 = O0.i.a.f14365a;
                            } else {
                                iVar3 = iVar2;
                            }
                            if (i18 != 0) {
                                hVar2 = null;
                            }
                            if (i20 != 0) {
                                j12 = C2558y.f23311i;
                            } else {
                                j12 = j11;
                            }
                            j11 = j12;
                            O0.i iVar12 = iVar3;
                            c6994q = c6994qI;
                            C2093u.a(iVar12, null, H0.i.c(2129364244, true, new p308oi.q<InterfaceC2095v, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                                @Override // p308oi.q
                                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2095v interfaceC2095v, InterfaceC6988n interfaceC6988n2, Integer num) {
                                    invoke(interfaceC2095v, interfaceC6988n2, num.intValue());
                                    return Unit.f62964a;
                                }

                                public final void invoke(InterfaceC2095v BoxWithConstraints, InterfaceC6988n interfaceC6988n2, int i23) {
                                    int i24;
                                    kotlin.jvm.internal.l.g(BoxWithConstraints, "$this$BoxWithConstraints");
                                    if ((i23 & 6) == 0) {
                                        i24 = i23 | (interfaceC6988n2.O(BoxWithConstraints) ? 4 : 2);
                                    } else {
                                        i24 = i23;
                                    }
                                    if ((i24 & 19) == 18 && interfaceC6988n2.j()) {
                                        interfaceC6988n2.I();
                                        return;
                                    }
                                    T tA = U.a(interfaceC6988n2);
                                    interfaceC6988n2.P(-1224400529);
                                    boolean zO = interfaceC6988n2.O(text) | interfaceC6988n2.O(baseStyle) | interfaceC6988n2.d(f11) | interfaceC6988n2.e(i14) | interfaceC6988n2.O(iVar3);
                                    String str = text;
                                    X xScale = baseStyle;
                                    int i25 = i14;
                                    float f12 = f11;
                                    Object objA = interfaceC6988n2.A();
                                    if (zO || objA == InterfaceC6988n.a.f86081a) {
                                        if (T.a(tA, str, xScale, 0, BoxWithConstraints.c(), 988).f86314b.f86402f > i25) {
                                            xScale = AMSUIKitTypographyKt.scale(xScale, f12);
                                        }
                                        interfaceC6988n2.t(xScale);
                                        objA = xScale;
                                    }
                                    interfaceC6988n2.J();
                                    S5.b(text, iVar3, j12, 0L, null, null, null, 0L, null, hVar2, 0L, 0, false, 0, 0, null, (X) objA, interfaceC6988n2, 0, 0, 130040);
                                }
                            }, c6994qI), c6994q, ((i22 >> 12) & 14) | 3072, 6);
                            iVar4 = iVar12;
                        } else {
                            if (i16 != 0) {
                                iVar3 = O0.i.a.f14365a;
                            } else {
                                iVar3 = iVar2;
                            }
                            if (i18 != 0) {
                                hVar2 = null;
                            }
                            if (i20 != 0) {
                                j12 = C2558y.f23311i;
                            } else {
                                j12 = j11;
                            }
                            j11 = j12;
                            O0.i iVar13 = iVar3;
                            c6994q = c6994qI;
                            C2093u.a(iVar13, null, H0.i.c(2129364244, true, new p308oi.q<InterfaceC2095v, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                                @Override // p308oi.q
                                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2095v interfaceC2095v, InterfaceC6988n interfaceC6988n2, Integer num) {
                                    invoke(interfaceC2095v, interfaceC6988n2, num.intValue());
                                    return Unit.f62964a;
                                }

                                public final void invoke(InterfaceC2095v BoxWithConstraints, InterfaceC6988n interfaceC6988n2, int i23) {
                                    int i24;
                                    kotlin.jvm.internal.l.g(BoxWithConstraints, "$this$BoxWithConstraints");
                                    if ((i23 & 6) == 0) {
                                        i24 = i23 | (interfaceC6988n2.O(BoxWithConstraints) ? 4 : 2);
                                    } else {
                                        i24 = i23;
                                    }
                                    if ((i24 & 19) == 18 && interfaceC6988n2.j()) {
                                        interfaceC6988n2.I();
                                        return;
                                    }
                                    T tA = U.a(interfaceC6988n2);
                                    interfaceC6988n2.P(-1224400529);
                                    boolean zO = interfaceC6988n2.O(text) | interfaceC6988n2.O(baseStyle) | interfaceC6988n2.d(f11) | interfaceC6988n2.e(i14) | interfaceC6988n2.O(iVar3);
                                    String str = text;
                                    X xScale = baseStyle;
                                    int i25 = i14;
                                    float f12 = f11;
                                    Object objA = interfaceC6988n2.A();
                                    if (zO || objA == InterfaceC6988n.a.f86081a) {
                                        if (T.a(tA, str, xScale, 0, BoxWithConstraints.c(), 988).f86314b.f86402f > i25) {
                                            xScale = AMSUIKitTypographyKt.scale(xScale, f12);
                                        }
                                        interfaceC6988n2.t(xScale);
                                        objA = xScale;
                                    }
                                    interfaceC6988n2.J();
                                    S5.b(text, iVar3, j12, 0L, null, null, null, 0L, null, hVar2, 0L, 0, false, 0, 0, null, (X) objA, interfaceC6988n2, 0, 0, 130040);
                                }
                            }, c6994qI), c6994q, ((i22 >> 12) & 14) | 3072, 6);
                            iVar4 = iVar13;
                        }
                        hVar3 = hVar2;
                        j13 = j11;
                        s0A0 = c6994q.a0();
                        if (s0A0 != null) {
                            s0A0.f85921d = new p308oi.p() { // from class: com.apple.mediaservices.amsuikit.ui.components.o
                                @Override // p308oi.p
                                public final Object invoke(Object obj, Object obj2) {
                                    int iIntValue = ((Integer) obj2).intValue();
                                    String str = text;
                                    X x10 = baseStyle;
                                    int i23 = i11;
                                    int i24 = i12;
                                    return AutoSizeTextKt.AutoSizeText_Xh_q3k0$lambda$0(str, x10, f10, i10, iVar4, hVar3, j13, i23, i24, (InterfaceC6988n) obj, iIntValue);
                                }
                            };
                        }
                    }
                    i13 |= 1572864;
                    j11 = j10;
                    i22 = i13;
                    if ((599187 & i22) == 599186) {
                        if (i16 != 0) {
                            iVar3 = O0.i.a.f14365a;
                        } else {
                            iVar3 = iVar2;
                        }
                        if (i18 != 0) {
                            hVar2 = null;
                        }
                        if (i20 != 0) {
                            j12 = C2558y.f23311i;
                        } else {
                            j12 = j11;
                        }
                        j11 = j12;
                        O0.i iVar14 = iVar3;
                        c6994q = c6994qI;
                        C2093u.a(iVar14, null, H0.i.c(2129364244, true, new p308oi.q<InterfaceC2095v, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                            @Override // p308oi.q
                            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2095v interfaceC2095v, InterfaceC6988n interfaceC6988n2, Integer num) {
                                invoke(interfaceC2095v, interfaceC6988n2, num.intValue());
                                return Unit.f62964a;
                            }

                            public final void invoke(InterfaceC2095v BoxWithConstraints, InterfaceC6988n interfaceC6988n2, int i23) {
                                int i24;
                                kotlin.jvm.internal.l.g(BoxWithConstraints, "$this$BoxWithConstraints");
                                if ((i23 & 6) == 0) {
                                    i24 = i23 | (interfaceC6988n2.O(BoxWithConstraints) ? 4 : 2);
                                } else {
                                    i24 = i23;
                                }
                                if ((i24 & 19) == 18 && interfaceC6988n2.j()) {
                                    interfaceC6988n2.I();
                                    return;
                                }
                                T tA = U.a(interfaceC6988n2);
                                interfaceC6988n2.P(-1224400529);
                                boolean zO = interfaceC6988n2.O(text) | interfaceC6988n2.O(baseStyle) | interfaceC6988n2.d(f11) | interfaceC6988n2.e(i14) | interfaceC6988n2.O(iVar3);
                                String str = text;
                                X xScale = baseStyle;
                                int i25 = i14;
                                float f12 = f11;
                                Object objA = interfaceC6988n2.A();
                                if (zO || objA == InterfaceC6988n.a.f86081a) {
                                    if (T.a(tA, str, xScale, 0, BoxWithConstraints.c(), 988).f86314b.f86402f > i25) {
                                        xScale = AMSUIKitTypographyKt.scale(xScale, f12);
                                    }
                                    interfaceC6988n2.t(xScale);
                                    objA = xScale;
                                }
                                interfaceC6988n2.J();
                                S5.b(text, iVar3, j12, 0L, null, null, null, 0L, null, hVar2, 0L, 0, false, 0, 0, null, (X) objA, interfaceC6988n2, 0, 0, 130040);
                            }
                        }, c6994qI), c6994q, ((i22 >> 12) & 14) | 3072, 6);
                        iVar4 = iVar14;
                    } else {
                        if (i16 != 0) {
                            iVar3 = O0.i.a.f14365a;
                        } else {
                            iVar3 = iVar2;
                        }
                        if (i18 != 0) {
                            hVar2 = null;
                        }
                        if (i20 != 0) {
                            j12 = C2558y.f23311i;
                        } else {
                            j12 = j11;
                        }
                        j11 = j12;
                        O0.i iVar15 = iVar3;
                        c6994q = c6994qI;
                        C2093u.a(iVar15, null, H0.i.c(2129364244, true, new p308oi.q<InterfaceC2095v, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                            @Override // p308oi.q
                            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2095v interfaceC2095v, InterfaceC6988n interfaceC6988n2, Integer num) {
                                invoke(interfaceC2095v, interfaceC6988n2, num.intValue());
                                return Unit.f62964a;
                            }

                            public final void invoke(InterfaceC2095v BoxWithConstraints, InterfaceC6988n interfaceC6988n2, int i23) {
                                int i24;
                                kotlin.jvm.internal.l.g(BoxWithConstraints, "$this$BoxWithConstraints");
                                if ((i23 & 6) == 0) {
                                    i24 = i23 | (interfaceC6988n2.O(BoxWithConstraints) ? 4 : 2);
                                } else {
                                    i24 = i23;
                                }
                                if ((i24 & 19) == 18 && interfaceC6988n2.j()) {
                                    interfaceC6988n2.I();
                                    return;
                                }
                                T tA = U.a(interfaceC6988n2);
                                interfaceC6988n2.P(-1224400529);
                                boolean zO = interfaceC6988n2.O(text) | interfaceC6988n2.O(baseStyle) | interfaceC6988n2.d(f11) | interfaceC6988n2.e(i14) | interfaceC6988n2.O(iVar3);
                                String str = text;
                                X xScale = baseStyle;
                                int i25 = i14;
                                float f12 = f11;
                                Object objA = interfaceC6988n2.A();
                                if (zO || objA == InterfaceC6988n.a.f86081a) {
                                    if (T.a(tA, str, xScale, 0, BoxWithConstraints.c(), 988).f86314b.f86402f > i25) {
                                        xScale = AMSUIKitTypographyKt.scale(xScale, f12);
                                    }
                                    interfaceC6988n2.t(xScale);
                                    objA = xScale;
                                }
                                interfaceC6988n2.J();
                                S5.b(text, iVar3, j12, 0L, null, null, null, 0L, null, hVar2, 0L, 0, false, 0, 0, null, (X) objA, interfaceC6988n2, 0, 0, 130040);
                            }
                        }, c6994qI), c6994q, ((i22 >> 12) & 14) | 3072, 6);
                        iVar4 = iVar15;
                    }
                    hVar3 = hVar2;
                    j13 = j11;
                    s0A0 = c6994q.a0();
                    if (s0A0 != null) {
                        s0A0.f85921d = new p308oi.p() { // from class: com.apple.mediaservices.amsuikit.ui.components.o
                            @Override // p308oi.p
                            public final Object invoke(Object obj, Object obj2) {
                                int iIntValue = ((Integer) obj2).intValue();
                                String str = text;
                                X x10 = baseStyle;
                                int i23 = i11;
                                int i24 = i12;
                                return AutoSizeTextKt.AutoSizeText_Xh_q3k0$lambda$0(str, x10, f10, i10, iVar4, hVar3, j13, i23, i24, (InterfaceC6988n) obj, iIntValue);
                            }
                        };
                    }
                }
                i13 |= 196608;
                hVar2 = hVar;
                i20 = i12 & 64;
                if (i20 != 0) {
                    if ((1572864 & i11) == 0) {
                        j11 = j10;
                        if (c6994qI.f(j11)) {
                            i21 = 1048576;
                        } else {
                            i21 = 524288;
                        }
                        i13 |= i21;
                    }
                    i22 = i13;
                    if ((599187 & i22) == 599186) {
                        if (i16 != 0) {
                            iVar3 = O0.i.a.f14365a;
                        } else {
                            iVar3 = iVar2;
                        }
                        if (i18 != 0) {
                            hVar2 = null;
                        }
                        if (i20 != 0) {
                            j12 = C2558y.f23311i;
                        } else {
                            j12 = j11;
                        }
                        j11 = j12;
                        O0.i iVar16 = iVar3;
                        c6994q = c6994qI;
                        C2093u.a(iVar16, null, H0.i.c(2129364244, true, new p308oi.q<InterfaceC2095v, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                            @Override // p308oi.q
                            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2095v interfaceC2095v, InterfaceC6988n interfaceC6988n2, Integer num) {
                                invoke(interfaceC2095v, interfaceC6988n2, num.intValue());
                                return Unit.f62964a;
                            }

                            public final void invoke(InterfaceC2095v BoxWithConstraints, InterfaceC6988n interfaceC6988n2, int i23) {
                                int i24;
                                kotlin.jvm.internal.l.g(BoxWithConstraints, "$this$BoxWithConstraints");
                                if ((i23 & 6) == 0) {
                                    i24 = i23 | (interfaceC6988n2.O(BoxWithConstraints) ? 4 : 2);
                                } else {
                                    i24 = i23;
                                }
                                if ((i24 & 19) == 18 && interfaceC6988n2.j()) {
                                    interfaceC6988n2.I();
                                    return;
                                }
                                T tA = U.a(interfaceC6988n2);
                                interfaceC6988n2.P(-1224400529);
                                boolean zO = interfaceC6988n2.O(text) | interfaceC6988n2.O(baseStyle) | interfaceC6988n2.d(f11) | interfaceC6988n2.e(i14) | interfaceC6988n2.O(iVar3);
                                String str = text;
                                X xScale = baseStyle;
                                int i25 = i14;
                                float f12 = f11;
                                Object objA = interfaceC6988n2.A();
                                if (zO || objA == InterfaceC6988n.a.f86081a) {
                                    if (T.a(tA, str, xScale, 0, BoxWithConstraints.c(), 988).f86314b.f86402f > i25) {
                                        xScale = AMSUIKitTypographyKt.scale(xScale, f12);
                                    }
                                    interfaceC6988n2.t(xScale);
                                    objA = xScale;
                                }
                                interfaceC6988n2.J();
                                S5.b(text, iVar3, j12, 0L, null, null, null, 0L, null, hVar2, 0L, 0, false, 0, 0, null, (X) objA, interfaceC6988n2, 0, 0, 130040);
                            }
                        }, c6994qI), c6994q, ((i22 >> 12) & 14) | 3072, 6);
                        iVar4 = iVar16;
                    } else {
                        if (i16 != 0) {
                            iVar3 = O0.i.a.f14365a;
                        } else {
                            iVar3 = iVar2;
                        }
                        if (i18 != 0) {
                            hVar2 = null;
                        }
                        if (i20 != 0) {
                            j12 = C2558y.f23311i;
                        } else {
                            j12 = j11;
                        }
                        j11 = j12;
                        O0.i iVar17 = iVar3;
                        c6994q = c6994qI;
                        C2093u.a(iVar17, null, H0.i.c(2129364244, true, new p308oi.q<InterfaceC2095v, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                            @Override // p308oi.q
                            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2095v interfaceC2095v, InterfaceC6988n interfaceC6988n2, Integer num) {
                                invoke(interfaceC2095v, interfaceC6988n2, num.intValue());
                                return Unit.f62964a;
                            }

                            public final void invoke(InterfaceC2095v BoxWithConstraints, InterfaceC6988n interfaceC6988n2, int i23) {
                                int i24;
                                kotlin.jvm.internal.l.g(BoxWithConstraints, "$this$BoxWithConstraints");
                                if ((i23 & 6) == 0) {
                                    i24 = i23 | (interfaceC6988n2.O(BoxWithConstraints) ? 4 : 2);
                                } else {
                                    i24 = i23;
                                }
                                if ((i24 & 19) == 18 && interfaceC6988n2.j()) {
                                    interfaceC6988n2.I();
                                    return;
                                }
                                T tA = U.a(interfaceC6988n2);
                                interfaceC6988n2.P(-1224400529);
                                boolean zO = interfaceC6988n2.O(text) | interfaceC6988n2.O(baseStyle) | interfaceC6988n2.d(f11) | interfaceC6988n2.e(i14) | interfaceC6988n2.O(iVar3);
                                String str = text;
                                X xScale = baseStyle;
                                int i25 = i14;
                                float f12 = f11;
                                Object objA = interfaceC6988n2.A();
                                if (zO || objA == InterfaceC6988n.a.f86081a) {
                                    if (T.a(tA, str, xScale, 0, BoxWithConstraints.c(), 988).f86314b.f86402f > i25) {
                                        xScale = AMSUIKitTypographyKt.scale(xScale, f12);
                                    }
                                    interfaceC6988n2.t(xScale);
                                    objA = xScale;
                                }
                                interfaceC6988n2.J();
                                S5.b(text, iVar3, j12, 0L, null, null, null, 0L, null, hVar2, 0L, 0, false, 0, 0, null, (X) objA, interfaceC6988n2, 0, 0, 130040);
                            }
                        }, c6994qI), c6994q, ((i22 >> 12) & 14) | 3072, 6);
                        iVar4 = iVar17;
                    }
                    hVar3 = hVar2;
                    j13 = j11;
                    s0A0 = c6994q.a0();
                    if (s0A0 != null) {
                        s0A0.f85921d = new p308oi.p() { // from class: com.apple.mediaservices.amsuikit.ui.components.o
                            @Override // p308oi.p
                            public final Object invoke(Object obj, Object obj2) {
                                int iIntValue = ((Integer) obj2).intValue();
                                String str = text;
                                X x10 = baseStyle;
                                int i23 = i11;
                                int i24 = i12;
                                return AutoSizeTextKt.AutoSizeText_Xh_q3k0$lambda$0(str, x10, f10, i10, iVar4, hVar3, j13, i23, i24, (InterfaceC6988n) obj, iIntValue);
                            }
                        };
                    }
                }
                i13 |= 1572864;
                j11 = j10;
                i22 = i13;
                if ((599187 & i22) == 599186) {
                    if (i16 != 0) {
                        iVar3 = O0.i.a.f14365a;
                    } else {
                        iVar3 = iVar2;
                    }
                    if (i18 != 0) {
                        hVar2 = null;
                    }
                    if (i20 != 0) {
                        j12 = C2558y.f23311i;
                    } else {
                        j12 = j11;
                    }
                    j11 = j12;
                    O0.i iVar18 = iVar3;
                    c6994q = c6994qI;
                    C2093u.a(iVar18, null, H0.i.c(2129364244, true, new p308oi.q<InterfaceC2095v, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                        @Override // p308oi.q
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2095v interfaceC2095v, InterfaceC6988n interfaceC6988n2, Integer num) {
                            invoke(interfaceC2095v, interfaceC6988n2, num.intValue());
                            return Unit.f62964a;
                        }

                        public final void invoke(InterfaceC2095v BoxWithConstraints, InterfaceC6988n interfaceC6988n2, int i23) {
                            int i24;
                            kotlin.jvm.internal.l.g(BoxWithConstraints, "$this$BoxWithConstraints");
                            if ((i23 & 6) == 0) {
                                i24 = i23 | (interfaceC6988n2.O(BoxWithConstraints) ? 4 : 2);
                            } else {
                                i24 = i23;
                            }
                            if ((i24 & 19) == 18 && interfaceC6988n2.j()) {
                                interfaceC6988n2.I();
                                return;
                            }
                            T tA = U.a(interfaceC6988n2);
                            interfaceC6988n2.P(-1224400529);
                            boolean zO = interfaceC6988n2.O(text) | interfaceC6988n2.O(baseStyle) | interfaceC6988n2.d(f11) | interfaceC6988n2.e(i14) | interfaceC6988n2.O(iVar3);
                            String str = text;
                            X xScale = baseStyle;
                            int i25 = i14;
                            float f12 = f11;
                            Object objA = interfaceC6988n2.A();
                            if (zO || objA == InterfaceC6988n.a.f86081a) {
                                if (T.a(tA, str, xScale, 0, BoxWithConstraints.c(), 988).f86314b.f86402f > i25) {
                                    xScale = AMSUIKitTypographyKt.scale(xScale, f12);
                                }
                                interfaceC6988n2.t(xScale);
                                objA = xScale;
                            }
                            interfaceC6988n2.J();
                            S5.b(text, iVar3, j12, 0L, null, null, null, 0L, null, hVar2, 0L, 0, false, 0, 0, null, (X) objA, interfaceC6988n2, 0, 0, 130040);
                        }
                    }, c6994qI), c6994q, ((i22 >> 12) & 14) | 3072, 6);
                    iVar4 = iVar18;
                } else {
                    if (i16 != 0) {
                        iVar3 = O0.i.a.f14365a;
                    } else {
                        iVar3 = iVar2;
                    }
                    if (i18 != 0) {
                        hVar2 = null;
                    }
                    if (i20 != 0) {
                        j12 = C2558y.f23311i;
                    } else {
                        j12 = j11;
                    }
                    j11 = j12;
                    O0.i iVar19 = iVar3;
                    c6994q = c6994qI;
                    C2093u.a(iVar19, null, H0.i.c(2129364244, true, new p308oi.q<InterfaceC2095v, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                        @Override // p308oi.q
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2095v interfaceC2095v, InterfaceC6988n interfaceC6988n2, Integer num) {
                            invoke(interfaceC2095v, interfaceC6988n2, num.intValue());
                            return Unit.f62964a;
                        }

                        public final void invoke(InterfaceC2095v BoxWithConstraints, InterfaceC6988n interfaceC6988n2, int i23) {
                            int i24;
                            kotlin.jvm.internal.l.g(BoxWithConstraints, "$this$BoxWithConstraints");
                            if ((i23 & 6) == 0) {
                                i24 = i23 | (interfaceC6988n2.O(BoxWithConstraints) ? 4 : 2);
                            } else {
                                i24 = i23;
                            }
                            if ((i24 & 19) == 18 && interfaceC6988n2.j()) {
                                interfaceC6988n2.I();
                                return;
                            }
                            T tA = U.a(interfaceC6988n2);
                            interfaceC6988n2.P(-1224400529);
                            boolean zO = interfaceC6988n2.O(text) | interfaceC6988n2.O(baseStyle) | interfaceC6988n2.d(f11) | interfaceC6988n2.e(i14) | interfaceC6988n2.O(iVar3);
                            String str = text;
                            X xScale = baseStyle;
                            int i25 = i14;
                            float f12 = f11;
                            Object objA = interfaceC6988n2.A();
                            if (zO || objA == InterfaceC6988n.a.f86081a) {
                                if (T.a(tA, str, xScale, 0, BoxWithConstraints.c(), 988).f86314b.f86402f > i25) {
                                    xScale = AMSUIKitTypographyKt.scale(xScale, f12);
                                }
                                interfaceC6988n2.t(xScale);
                                objA = xScale;
                            }
                            interfaceC6988n2.J();
                            S5.b(text, iVar3, j12, 0L, null, null, null, 0L, null, hVar2, 0L, 0, false, 0, 0, null, (X) objA, interfaceC6988n2, 0, 0, 130040);
                        }
                    }, c6994qI), c6994q, ((i22 >> 12) & 14) | 3072, 6);
                    iVar4 = iVar19;
                }
                hVar3 = hVar2;
                j13 = j11;
                s0A0 = c6994q.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p308oi.p() { // from class: com.apple.mediaservices.amsuikit.ui.components.o
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            int iIntValue = ((Integer) obj2).intValue();
                            String str = text;
                            X x10 = baseStyle;
                            int i23 = i11;
                            int i24 = i12;
                            return AutoSizeTextKt.AutoSizeText_Xh_q3k0$lambda$0(str, x10, f10, i10, iVar4, hVar3, j13, i23, i24, (InterfaceC6988n) obj, iIntValue);
                        }
                    };
                }
            }
            i13 |= 3072;
            i14 = i10;
            i16 = i12 & 16;
            if (i16 != 0) {
                if ((i11 & 24576) == 0) {
                    iVar2 = iVar;
                    if (c6994qI.O(iVar2)) {
                        i17 = com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                    } else {
                        i17 = com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
                    }
                    i13 |= i17;
                }
                i18 = i12 & 32;
                if (i18 != 0) {
                    if ((196608 & i11) == 0) {
                        hVar2 = hVar;
                        if (c6994qI.O(hVar2)) {
                            i19 = 131072;
                        } else {
                            i19 = com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
                        }
                        i13 |= i19;
                    }
                    i20 = i12 & 64;
                    if (i20 != 0) {
                        if ((1572864 & i11) == 0) {
                            j11 = j10;
                            if (c6994qI.f(j11)) {
                                i21 = 1048576;
                            } else {
                                i21 = 524288;
                            }
                            i13 |= i21;
                        }
                        i22 = i13;
                        if ((599187 & i22) == 599186) {
                            if (i16 != 0) {
                                iVar3 = O0.i.a.f14365a;
                            } else {
                                iVar3 = iVar2;
                            }
                            if (i18 != 0) {
                                hVar2 = null;
                            }
                            if (i20 != 0) {
                                j12 = C2558y.f23311i;
                            } else {
                                j12 = j11;
                            }
                            j11 = j12;
                            O0.i iVar110 = iVar3;
                            c6994q = c6994qI;
                            C2093u.a(iVar110, null, H0.i.c(2129364244, true, new p308oi.q<InterfaceC2095v, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                                @Override // p308oi.q
                                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2095v interfaceC2095v, InterfaceC6988n interfaceC6988n2, Integer num) {
                                    invoke(interfaceC2095v, interfaceC6988n2, num.intValue());
                                    return Unit.f62964a;
                                }

                                public final void invoke(InterfaceC2095v BoxWithConstraints, InterfaceC6988n interfaceC6988n2, int i23) {
                                    int i24;
                                    kotlin.jvm.internal.l.g(BoxWithConstraints, "$this$BoxWithConstraints");
                                    if ((i23 & 6) == 0) {
                                        i24 = i23 | (interfaceC6988n2.O(BoxWithConstraints) ? 4 : 2);
                                    } else {
                                        i24 = i23;
                                    }
                                    if ((i24 & 19) == 18 && interfaceC6988n2.j()) {
                                        interfaceC6988n2.I();
                                        return;
                                    }
                                    T tA = U.a(interfaceC6988n2);
                                    interfaceC6988n2.P(-1224400529);
                                    boolean zO = interfaceC6988n2.O(text) | interfaceC6988n2.O(baseStyle) | interfaceC6988n2.d(f11) | interfaceC6988n2.e(i14) | interfaceC6988n2.O(iVar3);
                                    String str = text;
                                    X xScale = baseStyle;
                                    int i25 = i14;
                                    float f12 = f11;
                                    Object objA = interfaceC6988n2.A();
                                    if (zO || objA == InterfaceC6988n.a.f86081a) {
                                        if (T.a(tA, str, xScale, 0, BoxWithConstraints.c(), 988).f86314b.f86402f > i25) {
                                            xScale = AMSUIKitTypographyKt.scale(xScale, f12);
                                        }
                                        interfaceC6988n2.t(xScale);
                                        objA = xScale;
                                    }
                                    interfaceC6988n2.J();
                                    S5.b(text, iVar3, j12, 0L, null, null, null, 0L, null, hVar2, 0L, 0, false, 0, 0, null, (X) objA, interfaceC6988n2, 0, 0, 130040);
                                }
                            }, c6994qI), c6994q, ((i22 >> 12) & 14) | 3072, 6);
                            iVar4 = iVar110;
                        } else {
                            if (i16 != 0) {
                                iVar3 = O0.i.a.f14365a;
                            } else {
                                iVar3 = iVar2;
                            }
                            if (i18 != 0) {
                                hVar2 = null;
                            }
                            if (i20 != 0) {
                                j12 = C2558y.f23311i;
                            } else {
                                j12 = j11;
                            }
                            j11 = j12;
                            O0.i iVar111 = iVar3;
                            c6994q = c6994qI;
                            C2093u.a(iVar111, null, H0.i.c(2129364244, true, new p308oi.q<InterfaceC2095v, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                                @Override // p308oi.q
                                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2095v interfaceC2095v, InterfaceC6988n interfaceC6988n2, Integer num) {
                                    invoke(interfaceC2095v, interfaceC6988n2, num.intValue());
                                    return Unit.f62964a;
                                }

                                public final void invoke(InterfaceC2095v BoxWithConstraints, InterfaceC6988n interfaceC6988n2, int i23) {
                                    int i24;
                                    kotlin.jvm.internal.l.g(BoxWithConstraints, "$this$BoxWithConstraints");
                                    if ((i23 & 6) == 0) {
                                        i24 = i23 | (interfaceC6988n2.O(BoxWithConstraints) ? 4 : 2);
                                    } else {
                                        i24 = i23;
                                    }
                                    if ((i24 & 19) == 18 && interfaceC6988n2.j()) {
                                        interfaceC6988n2.I();
                                        return;
                                    }
                                    T tA = U.a(interfaceC6988n2);
                                    interfaceC6988n2.P(-1224400529);
                                    boolean zO = interfaceC6988n2.O(text) | interfaceC6988n2.O(baseStyle) | interfaceC6988n2.d(f11) | interfaceC6988n2.e(i14) | interfaceC6988n2.O(iVar3);
                                    String str = text;
                                    X xScale = baseStyle;
                                    int i25 = i14;
                                    float f12 = f11;
                                    Object objA = interfaceC6988n2.A();
                                    if (zO || objA == InterfaceC6988n.a.f86081a) {
                                        if (T.a(tA, str, xScale, 0, BoxWithConstraints.c(), 988).f86314b.f86402f > i25) {
                                            xScale = AMSUIKitTypographyKt.scale(xScale, f12);
                                        }
                                        interfaceC6988n2.t(xScale);
                                        objA = xScale;
                                    }
                                    interfaceC6988n2.J();
                                    S5.b(text, iVar3, j12, 0L, null, null, null, 0L, null, hVar2, 0L, 0, false, 0, 0, null, (X) objA, interfaceC6988n2, 0, 0, 130040);
                                }
                            }, c6994qI), c6994q, ((i22 >> 12) & 14) | 3072, 6);
                            iVar4 = iVar111;
                        }
                        hVar3 = hVar2;
                        j13 = j11;
                        s0A0 = c6994q.a0();
                        if (s0A0 != null) {
                            s0A0.f85921d = new p308oi.p() { // from class: com.apple.mediaservices.amsuikit.ui.components.o
                                @Override // p308oi.p
                                public final Object invoke(Object obj, Object obj2) {
                                    int iIntValue = ((Integer) obj2).intValue();
                                    String str = text;
                                    X x10 = baseStyle;
                                    int i23 = i11;
                                    int i24 = i12;
                                    return AutoSizeTextKt.AutoSizeText_Xh_q3k0$lambda$0(str, x10, f10, i10, iVar4, hVar3, j13, i23, i24, (InterfaceC6988n) obj, iIntValue);
                                }
                            };
                        }
                    }
                    i13 |= 1572864;
                    j11 = j10;
                    i22 = i13;
                    if ((599187 & i22) == 599186) {
                        if (i16 != 0) {
                            iVar3 = O0.i.a.f14365a;
                        } else {
                            iVar3 = iVar2;
                        }
                        if (i18 != 0) {
                            hVar2 = null;
                        }
                        if (i20 != 0) {
                            j12 = C2558y.f23311i;
                        } else {
                            j12 = j11;
                        }
                        j11 = j12;
                        O0.i iVar112 = iVar3;
                        c6994q = c6994qI;
                        C2093u.a(iVar112, null, H0.i.c(2129364244, true, new p308oi.q<InterfaceC2095v, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                            @Override // p308oi.q
                            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2095v interfaceC2095v, InterfaceC6988n interfaceC6988n2, Integer num) {
                                invoke(interfaceC2095v, interfaceC6988n2, num.intValue());
                                return Unit.f62964a;
                            }

                            public final void invoke(InterfaceC2095v BoxWithConstraints, InterfaceC6988n interfaceC6988n2, int i23) {
                                int i24;
                                kotlin.jvm.internal.l.g(BoxWithConstraints, "$this$BoxWithConstraints");
                                if ((i23 & 6) == 0) {
                                    i24 = i23 | (interfaceC6988n2.O(BoxWithConstraints) ? 4 : 2);
                                } else {
                                    i24 = i23;
                                }
                                if ((i24 & 19) == 18 && interfaceC6988n2.j()) {
                                    interfaceC6988n2.I();
                                    return;
                                }
                                T tA = U.a(interfaceC6988n2);
                                interfaceC6988n2.P(-1224400529);
                                boolean zO = interfaceC6988n2.O(text) | interfaceC6988n2.O(baseStyle) | interfaceC6988n2.d(f11) | interfaceC6988n2.e(i14) | interfaceC6988n2.O(iVar3);
                                String str = text;
                                X xScale = baseStyle;
                                int i25 = i14;
                                float f12 = f11;
                                Object objA = interfaceC6988n2.A();
                                if (zO || objA == InterfaceC6988n.a.f86081a) {
                                    if (T.a(tA, str, xScale, 0, BoxWithConstraints.c(), 988).f86314b.f86402f > i25) {
                                        xScale = AMSUIKitTypographyKt.scale(xScale, f12);
                                    }
                                    interfaceC6988n2.t(xScale);
                                    objA = xScale;
                                }
                                interfaceC6988n2.J();
                                S5.b(text, iVar3, j12, 0L, null, null, null, 0L, null, hVar2, 0L, 0, false, 0, 0, null, (X) objA, interfaceC6988n2, 0, 0, 130040);
                            }
                        }, c6994qI), c6994q, ((i22 >> 12) & 14) | 3072, 6);
                        iVar4 = iVar112;
                    } else {
                        if (i16 != 0) {
                            iVar3 = O0.i.a.f14365a;
                        } else {
                            iVar3 = iVar2;
                        }
                        if (i18 != 0) {
                            hVar2 = null;
                        }
                        if (i20 != 0) {
                            j12 = C2558y.f23311i;
                        } else {
                            j12 = j11;
                        }
                        j11 = j12;
                        O0.i iVar113 = iVar3;
                        c6994q = c6994qI;
                        C2093u.a(iVar113, null, H0.i.c(2129364244, true, new p308oi.q<InterfaceC2095v, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                            @Override // p308oi.q
                            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2095v interfaceC2095v, InterfaceC6988n interfaceC6988n2, Integer num) {
                                invoke(interfaceC2095v, interfaceC6988n2, num.intValue());
                                return Unit.f62964a;
                            }

                            public final void invoke(InterfaceC2095v BoxWithConstraints, InterfaceC6988n interfaceC6988n2, int i23) {
                                int i24;
                                kotlin.jvm.internal.l.g(BoxWithConstraints, "$this$BoxWithConstraints");
                                if ((i23 & 6) == 0) {
                                    i24 = i23 | (interfaceC6988n2.O(BoxWithConstraints) ? 4 : 2);
                                } else {
                                    i24 = i23;
                                }
                                if ((i24 & 19) == 18 && interfaceC6988n2.j()) {
                                    interfaceC6988n2.I();
                                    return;
                                }
                                T tA = U.a(interfaceC6988n2);
                                interfaceC6988n2.P(-1224400529);
                                boolean zO = interfaceC6988n2.O(text) | interfaceC6988n2.O(baseStyle) | interfaceC6988n2.d(f11) | interfaceC6988n2.e(i14) | interfaceC6988n2.O(iVar3);
                                String str = text;
                                X xScale = baseStyle;
                                int i25 = i14;
                                float f12 = f11;
                                Object objA = interfaceC6988n2.A();
                                if (zO || objA == InterfaceC6988n.a.f86081a) {
                                    if (T.a(tA, str, xScale, 0, BoxWithConstraints.c(), 988).f86314b.f86402f > i25) {
                                        xScale = AMSUIKitTypographyKt.scale(xScale, f12);
                                    }
                                    interfaceC6988n2.t(xScale);
                                    objA = xScale;
                                }
                                interfaceC6988n2.J();
                                S5.b(text, iVar3, j12, 0L, null, null, null, 0L, null, hVar2, 0L, 0, false, 0, 0, null, (X) objA, interfaceC6988n2, 0, 0, 130040);
                            }
                        }, c6994qI), c6994q, ((i22 >> 12) & 14) | 3072, 6);
                        iVar4 = iVar113;
                    }
                    hVar3 = hVar2;
                    j13 = j11;
                    s0A0 = c6994q.a0();
                    if (s0A0 != null) {
                        s0A0.f85921d = new p308oi.p() { // from class: com.apple.mediaservices.amsuikit.ui.components.o
                            @Override // p308oi.p
                            public final Object invoke(Object obj, Object obj2) {
                                int iIntValue = ((Integer) obj2).intValue();
                                String str = text;
                                X x10 = baseStyle;
                                int i23 = i11;
                                int i24 = i12;
                                return AutoSizeTextKt.AutoSizeText_Xh_q3k0$lambda$0(str, x10, f10, i10, iVar4, hVar3, j13, i23, i24, (InterfaceC6988n) obj, iIntValue);
                            }
                        };
                    }
                }
                i13 |= 196608;
                hVar2 = hVar;
                i20 = i12 & 64;
                if (i20 != 0) {
                    if ((1572864 & i11) == 0) {
                        j11 = j10;
                        if (c6994qI.f(j11)) {
                            i21 = 1048576;
                        } else {
                            i21 = 524288;
                        }
                        i13 |= i21;
                    }
                    i22 = i13;
                    if ((599187 & i22) == 599186) {
                        if (i16 != 0) {
                            iVar3 = O0.i.a.f14365a;
                        } else {
                            iVar3 = iVar2;
                        }
                        if (i18 != 0) {
                            hVar2 = null;
                        }
                        if (i20 != 0) {
                            j12 = C2558y.f23311i;
                        } else {
                            j12 = j11;
                        }
                        j11 = j12;
                        O0.i iVar114 = iVar3;
                        c6994q = c6994qI;
                        C2093u.a(iVar114, null, H0.i.c(2129364244, true, new p308oi.q<InterfaceC2095v, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                            @Override // p308oi.q
                            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2095v interfaceC2095v, InterfaceC6988n interfaceC6988n2, Integer num) {
                                invoke(interfaceC2095v, interfaceC6988n2, num.intValue());
                                return Unit.f62964a;
                            }

                            public final void invoke(InterfaceC2095v BoxWithConstraints, InterfaceC6988n interfaceC6988n2, int i23) {
                                int i24;
                                kotlin.jvm.internal.l.g(BoxWithConstraints, "$this$BoxWithConstraints");
                                if ((i23 & 6) == 0) {
                                    i24 = i23 | (interfaceC6988n2.O(BoxWithConstraints) ? 4 : 2);
                                } else {
                                    i24 = i23;
                                }
                                if ((i24 & 19) == 18 && interfaceC6988n2.j()) {
                                    interfaceC6988n2.I();
                                    return;
                                }
                                T tA = U.a(interfaceC6988n2);
                                interfaceC6988n2.P(-1224400529);
                                boolean zO = interfaceC6988n2.O(text) | interfaceC6988n2.O(baseStyle) | interfaceC6988n2.d(f11) | interfaceC6988n2.e(i14) | interfaceC6988n2.O(iVar3);
                                String str = text;
                                X xScale = baseStyle;
                                int i25 = i14;
                                float f12 = f11;
                                Object objA = interfaceC6988n2.A();
                                if (zO || objA == InterfaceC6988n.a.f86081a) {
                                    if (T.a(tA, str, xScale, 0, BoxWithConstraints.c(), 988).f86314b.f86402f > i25) {
                                        xScale = AMSUIKitTypographyKt.scale(xScale, f12);
                                    }
                                    interfaceC6988n2.t(xScale);
                                    objA = xScale;
                                }
                                interfaceC6988n2.J();
                                S5.b(text, iVar3, j12, 0L, null, null, null, 0L, null, hVar2, 0L, 0, false, 0, 0, null, (X) objA, interfaceC6988n2, 0, 0, 130040);
                            }
                        }, c6994qI), c6994q, ((i22 >> 12) & 14) | 3072, 6);
                        iVar4 = iVar114;
                    } else {
                        if (i16 != 0) {
                            iVar3 = O0.i.a.f14365a;
                        } else {
                            iVar3 = iVar2;
                        }
                        if (i18 != 0) {
                            hVar2 = null;
                        }
                        if (i20 != 0) {
                            j12 = C2558y.f23311i;
                        } else {
                            j12 = j11;
                        }
                        j11 = j12;
                        O0.i iVar115 = iVar3;
                        c6994q = c6994qI;
                        C2093u.a(iVar115, null, H0.i.c(2129364244, true, new p308oi.q<InterfaceC2095v, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                            @Override // p308oi.q
                            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2095v interfaceC2095v, InterfaceC6988n interfaceC6988n2, Integer num) {
                                invoke(interfaceC2095v, interfaceC6988n2, num.intValue());
                                return Unit.f62964a;
                            }

                            public final void invoke(InterfaceC2095v BoxWithConstraints, InterfaceC6988n interfaceC6988n2, int i23) {
                                int i24;
                                kotlin.jvm.internal.l.g(BoxWithConstraints, "$this$BoxWithConstraints");
                                if ((i23 & 6) == 0) {
                                    i24 = i23 | (interfaceC6988n2.O(BoxWithConstraints) ? 4 : 2);
                                } else {
                                    i24 = i23;
                                }
                                if ((i24 & 19) == 18 && interfaceC6988n2.j()) {
                                    interfaceC6988n2.I();
                                    return;
                                }
                                T tA = U.a(interfaceC6988n2);
                                interfaceC6988n2.P(-1224400529);
                                boolean zO = interfaceC6988n2.O(text) | interfaceC6988n2.O(baseStyle) | interfaceC6988n2.d(f11) | interfaceC6988n2.e(i14) | interfaceC6988n2.O(iVar3);
                                String str = text;
                                X xScale = baseStyle;
                                int i25 = i14;
                                float f12 = f11;
                                Object objA = interfaceC6988n2.A();
                                if (zO || objA == InterfaceC6988n.a.f86081a) {
                                    if (T.a(tA, str, xScale, 0, BoxWithConstraints.c(), 988).f86314b.f86402f > i25) {
                                        xScale = AMSUIKitTypographyKt.scale(xScale, f12);
                                    }
                                    interfaceC6988n2.t(xScale);
                                    objA = xScale;
                                }
                                interfaceC6988n2.J();
                                S5.b(text, iVar3, j12, 0L, null, null, null, 0L, null, hVar2, 0L, 0, false, 0, 0, null, (X) objA, interfaceC6988n2, 0, 0, 130040);
                            }
                        }, c6994qI), c6994q, ((i22 >> 12) & 14) | 3072, 6);
                        iVar4 = iVar115;
                    }
                    hVar3 = hVar2;
                    j13 = j11;
                    s0A0 = c6994q.a0();
                    if (s0A0 != null) {
                        s0A0.f85921d = new p308oi.p() { // from class: com.apple.mediaservices.amsuikit.ui.components.o
                            @Override // p308oi.p
                            public final Object invoke(Object obj, Object obj2) {
                                int iIntValue = ((Integer) obj2).intValue();
                                String str = text;
                                X x10 = baseStyle;
                                int i23 = i11;
                                int i24 = i12;
                                return AutoSizeTextKt.AutoSizeText_Xh_q3k0$lambda$0(str, x10, f10, i10, iVar4, hVar3, j13, i23, i24, (InterfaceC6988n) obj, iIntValue);
                            }
                        };
                    }
                }
                i13 |= 1572864;
                j11 = j10;
                i22 = i13;
                if ((599187 & i22) == 599186) {
                    if (i16 != 0) {
                        iVar3 = O0.i.a.f14365a;
                    } else {
                        iVar3 = iVar2;
                    }
                    if (i18 != 0) {
                        hVar2 = null;
                    }
                    if (i20 != 0) {
                        j12 = C2558y.f23311i;
                    } else {
                        j12 = j11;
                    }
                    j11 = j12;
                    O0.i iVar116 = iVar3;
                    c6994q = c6994qI;
                    C2093u.a(iVar116, null, H0.i.c(2129364244, true, new p308oi.q<InterfaceC2095v, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                        @Override // p308oi.q
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2095v interfaceC2095v, InterfaceC6988n interfaceC6988n2, Integer num) {
                            invoke(interfaceC2095v, interfaceC6988n2, num.intValue());
                            return Unit.f62964a;
                        }

                        public final void invoke(InterfaceC2095v BoxWithConstraints, InterfaceC6988n interfaceC6988n2, int i23) {
                            int i24;
                            kotlin.jvm.internal.l.g(BoxWithConstraints, "$this$BoxWithConstraints");
                            if ((i23 & 6) == 0) {
                                i24 = i23 | (interfaceC6988n2.O(BoxWithConstraints) ? 4 : 2);
                            } else {
                                i24 = i23;
                            }
                            if ((i24 & 19) == 18 && interfaceC6988n2.j()) {
                                interfaceC6988n2.I();
                                return;
                            }
                            T tA = U.a(interfaceC6988n2);
                            interfaceC6988n2.P(-1224400529);
                            boolean zO = interfaceC6988n2.O(text) | interfaceC6988n2.O(baseStyle) | interfaceC6988n2.d(f11) | interfaceC6988n2.e(i14) | interfaceC6988n2.O(iVar3);
                            String str = text;
                            X xScale = baseStyle;
                            int i25 = i14;
                            float f12 = f11;
                            Object objA = interfaceC6988n2.A();
                            if (zO || objA == InterfaceC6988n.a.f86081a) {
                                if (T.a(tA, str, xScale, 0, BoxWithConstraints.c(), 988).f86314b.f86402f > i25) {
                                    xScale = AMSUIKitTypographyKt.scale(xScale, f12);
                                }
                                interfaceC6988n2.t(xScale);
                                objA = xScale;
                            }
                            interfaceC6988n2.J();
                            S5.b(text, iVar3, j12, 0L, null, null, null, 0L, null, hVar2, 0L, 0, false, 0, 0, null, (X) objA, interfaceC6988n2, 0, 0, 130040);
                        }
                    }, c6994qI), c6994q, ((i22 >> 12) & 14) | 3072, 6);
                    iVar4 = iVar116;
                } else {
                    if (i16 != 0) {
                        iVar3 = O0.i.a.f14365a;
                    } else {
                        iVar3 = iVar2;
                    }
                    if (i18 != 0) {
                        hVar2 = null;
                    }
                    if (i20 != 0) {
                        j12 = C2558y.f23311i;
                    } else {
                        j12 = j11;
                    }
                    j11 = j12;
                    O0.i iVar117 = iVar3;
                    c6994q = c6994qI;
                    C2093u.a(iVar117, null, H0.i.c(2129364244, true, new p308oi.q<InterfaceC2095v, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                        @Override // p308oi.q
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2095v interfaceC2095v, InterfaceC6988n interfaceC6988n2, Integer num) {
                            invoke(interfaceC2095v, interfaceC6988n2, num.intValue());
                            return Unit.f62964a;
                        }

                        public final void invoke(InterfaceC2095v BoxWithConstraints, InterfaceC6988n interfaceC6988n2, int i23) {
                            int i24;
                            kotlin.jvm.internal.l.g(BoxWithConstraints, "$this$BoxWithConstraints");
                            if ((i23 & 6) == 0) {
                                i24 = i23 | (interfaceC6988n2.O(BoxWithConstraints) ? 4 : 2);
                            } else {
                                i24 = i23;
                            }
                            if ((i24 & 19) == 18 && interfaceC6988n2.j()) {
                                interfaceC6988n2.I();
                                return;
                            }
                            T tA = U.a(interfaceC6988n2);
                            interfaceC6988n2.P(-1224400529);
                            boolean zO = interfaceC6988n2.O(text) | interfaceC6988n2.O(baseStyle) | interfaceC6988n2.d(f11) | interfaceC6988n2.e(i14) | interfaceC6988n2.O(iVar3);
                            String str = text;
                            X xScale = baseStyle;
                            int i25 = i14;
                            float f12 = f11;
                            Object objA = interfaceC6988n2.A();
                            if (zO || objA == InterfaceC6988n.a.f86081a) {
                                if (T.a(tA, str, xScale, 0, BoxWithConstraints.c(), 988).f86314b.f86402f > i25) {
                                    xScale = AMSUIKitTypographyKt.scale(xScale, f12);
                                }
                                interfaceC6988n2.t(xScale);
                                objA = xScale;
                            }
                            interfaceC6988n2.J();
                            S5.b(text, iVar3, j12, 0L, null, null, null, 0L, null, hVar2, 0L, 0, false, 0, 0, null, (X) objA, interfaceC6988n2, 0, 0, 130040);
                        }
                    }, c6994qI), c6994q, ((i22 >> 12) & 14) | 3072, 6);
                    iVar4 = iVar117;
                }
                hVar3 = hVar2;
                j13 = j11;
                s0A0 = c6994q.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p308oi.p() { // from class: com.apple.mediaservices.amsuikit.ui.components.o
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            int iIntValue = ((Integer) obj2).intValue();
                            String str = text;
                            X x10 = baseStyle;
                            int i23 = i11;
                            int i24 = i12;
                            return AutoSizeTextKt.AutoSizeText_Xh_q3k0$lambda$0(str, x10, f10, i10, iVar4, hVar3, j13, i23, i24, (InterfaceC6988n) obj, iIntValue);
                        }
                    };
                }
            }
            i13 |= 24576;
            iVar2 = iVar;
            i18 = i12 & 32;
            if (i18 != 0) {
                if ((196608 & i11) == 0) {
                    hVar2 = hVar;
                    if (c6994qI.O(hVar2)) {
                        i19 = 131072;
                    } else {
                        i19 = com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    }
                    i13 |= i19;
                }
                i20 = i12 & 64;
                if (i20 != 0) {
                    if ((1572864 & i11) == 0) {
                        j11 = j10;
                        if (c6994qI.f(j11)) {
                            i21 = 1048576;
                        } else {
                            i21 = 524288;
                        }
                        i13 |= i21;
                    }
                    i22 = i13;
                    if ((599187 & i22) == 599186) {
                        if (i16 != 0) {
                            iVar3 = O0.i.a.f14365a;
                        } else {
                            iVar3 = iVar2;
                        }
                        if (i18 != 0) {
                            hVar2 = null;
                        }
                        if (i20 != 0) {
                            j12 = C2558y.f23311i;
                        } else {
                            j12 = j11;
                        }
                        j11 = j12;
                        O0.i iVar118 = iVar3;
                        c6994q = c6994qI;
                        C2093u.a(iVar118, null, H0.i.c(2129364244, true, new p308oi.q<InterfaceC2095v, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                            @Override // p308oi.q
                            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2095v interfaceC2095v, InterfaceC6988n interfaceC6988n2, Integer num) {
                                invoke(interfaceC2095v, interfaceC6988n2, num.intValue());
                                return Unit.f62964a;
                            }

                            public final void invoke(InterfaceC2095v BoxWithConstraints, InterfaceC6988n interfaceC6988n2, int i23) {
                                int i24;
                                kotlin.jvm.internal.l.g(BoxWithConstraints, "$this$BoxWithConstraints");
                                if ((i23 & 6) == 0) {
                                    i24 = i23 | (interfaceC6988n2.O(BoxWithConstraints) ? 4 : 2);
                                } else {
                                    i24 = i23;
                                }
                                if ((i24 & 19) == 18 && interfaceC6988n2.j()) {
                                    interfaceC6988n2.I();
                                    return;
                                }
                                T tA = U.a(interfaceC6988n2);
                                interfaceC6988n2.P(-1224400529);
                                boolean zO = interfaceC6988n2.O(text) | interfaceC6988n2.O(baseStyle) | interfaceC6988n2.d(f11) | interfaceC6988n2.e(i14) | interfaceC6988n2.O(iVar3);
                                String str = text;
                                X xScale = baseStyle;
                                int i25 = i14;
                                float f12 = f11;
                                Object objA = interfaceC6988n2.A();
                                if (zO || objA == InterfaceC6988n.a.f86081a) {
                                    if (T.a(tA, str, xScale, 0, BoxWithConstraints.c(), 988).f86314b.f86402f > i25) {
                                        xScale = AMSUIKitTypographyKt.scale(xScale, f12);
                                    }
                                    interfaceC6988n2.t(xScale);
                                    objA = xScale;
                                }
                                interfaceC6988n2.J();
                                S5.b(text, iVar3, j12, 0L, null, null, null, 0L, null, hVar2, 0L, 0, false, 0, 0, null, (X) objA, interfaceC6988n2, 0, 0, 130040);
                            }
                        }, c6994qI), c6994q, ((i22 >> 12) & 14) | 3072, 6);
                        iVar4 = iVar118;
                    } else {
                        if (i16 != 0) {
                            iVar3 = O0.i.a.f14365a;
                        } else {
                            iVar3 = iVar2;
                        }
                        if (i18 != 0) {
                            hVar2 = null;
                        }
                        if (i20 != 0) {
                            j12 = C2558y.f23311i;
                        } else {
                            j12 = j11;
                        }
                        j11 = j12;
                        O0.i iVar119 = iVar3;
                        c6994q = c6994qI;
                        C2093u.a(iVar119, null, H0.i.c(2129364244, true, new p308oi.q<InterfaceC2095v, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                            @Override // p308oi.q
                            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2095v interfaceC2095v, InterfaceC6988n interfaceC6988n2, Integer num) {
                                invoke(interfaceC2095v, interfaceC6988n2, num.intValue());
                                return Unit.f62964a;
                            }

                            public final void invoke(InterfaceC2095v BoxWithConstraints, InterfaceC6988n interfaceC6988n2, int i23) {
                                int i24;
                                kotlin.jvm.internal.l.g(BoxWithConstraints, "$this$BoxWithConstraints");
                                if ((i23 & 6) == 0) {
                                    i24 = i23 | (interfaceC6988n2.O(BoxWithConstraints) ? 4 : 2);
                                } else {
                                    i24 = i23;
                                }
                                if ((i24 & 19) == 18 && interfaceC6988n2.j()) {
                                    interfaceC6988n2.I();
                                    return;
                                }
                                T tA = U.a(interfaceC6988n2);
                                interfaceC6988n2.P(-1224400529);
                                boolean zO = interfaceC6988n2.O(text) | interfaceC6988n2.O(baseStyle) | interfaceC6988n2.d(f11) | interfaceC6988n2.e(i14) | interfaceC6988n2.O(iVar3);
                                String str = text;
                                X xScale = baseStyle;
                                int i25 = i14;
                                float f12 = f11;
                                Object objA = interfaceC6988n2.A();
                                if (zO || objA == InterfaceC6988n.a.f86081a) {
                                    if (T.a(tA, str, xScale, 0, BoxWithConstraints.c(), 988).f86314b.f86402f > i25) {
                                        xScale = AMSUIKitTypographyKt.scale(xScale, f12);
                                    }
                                    interfaceC6988n2.t(xScale);
                                    objA = xScale;
                                }
                                interfaceC6988n2.J();
                                S5.b(text, iVar3, j12, 0L, null, null, null, 0L, null, hVar2, 0L, 0, false, 0, 0, null, (X) objA, interfaceC6988n2, 0, 0, 130040);
                            }
                        }, c6994qI), c6994q, ((i22 >> 12) & 14) | 3072, 6);
                        iVar4 = iVar119;
                    }
                    hVar3 = hVar2;
                    j13 = j11;
                    s0A0 = c6994q.a0();
                    if (s0A0 != null) {
                        s0A0.f85921d = new p308oi.p() { // from class: com.apple.mediaservices.amsuikit.ui.components.o
                            @Override // p308oi.p
                            public final Object invoke(Object obj, Object obj2) {
                                int iIntValue = ((Integer) obj2).intValue();
                                String str = text;
                                X x10 = baseStyle;
                                int i23 = i11;
                                int i24 = i12;
                                return AutoSizeTextKt.AutoSizeText_Xh_q3k0$lambda$0(str, x10, f10, i10, iVar4, hVar3, j13, i23, i24, (InterfaceC6988n) obj, iIntValue);
                            }
                        };
                    }
                }
                i13 |= 1572864;
                j11 = j10;
                i22 = i13;
                if ((599187 & i22) == 599186) {
                    if (i16 != 0) {
                        iVar3 = O0.i.a.f14365a;
                    } else {
                        iVar3 = iVar2;
                    }
                    if (i18 != 0) {
                        hVar2 = null;
                    }
                    if (i20 != 0) {
                        j12 = C2558y.f23311i;
                    } else {
                        j12 = j11;
                    }
                    j11 = j12;
                    O0.i iVar1110 = iVar3;
                    c6994q = c6994qI;
                    C2093u.a(iVar1110, null, H0.i.c(2129364244, true, new p308oi.q<InterfaceC2095v, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                        @Override // p308oi.q
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2095v interfaceC2095v, InterfaceC6988n interfaceC6988n2, Integer num) {
                            invoke(interfaceC2095v, interfaceC6988n2, num.intValue());
                            return Unit.f62964a;
                        }

                        public final void invoke(InterfaceC2095v BoxWithConstraints, InterfaceC6988n interfaceC6988n2, int i23) {
                            int i24;
                            kotlin.jvm.internal.l.g(BoxWithConstraints, "$this$BoxWithConstraints");
                            if ((i23 & 6) == 0) {
                                i24 = i23 | (interfaceC6988n2.O(BoxWithConstraints) ? 4 : 2);
                            } else {
                                i24 = i23;
                            }
                            if ((i24 & 19) == 18 && interfaceC6988n2.j()) {
                                interfaceC6988n2.I();
                                return;
                            }
                            T tA = U.a(interfaceC6988n2);
                            interfaceC6988n2.P(-1224400529);
                            boolean zO = interfaceC6988n2.O(text) | interfaceC6988n2.O(baseStyle) | interfaceC6988n2.d(f11) | interfaceC6988n2.e(i14) | interfaceC6988n2.O(iVar3);
                            String str = text;
                            X xScale = baseStyle;
                            int i25 = i14;
                            float f12 = f11;
                            Object objA = interfaceC6988n2.A();
                            if (zO || objA == InterfaceC6988n.a.f86081a) {
                                if (T.a(tA, str, xScale, 0, BoxWithConstraints.c(), 988).f86314b.f86402f > i25) {
                                    xScale = AMSUIKitTypographyKt.scale(xScale, f12);
                                }
                                interfaceC6988n2.t(xScale);
                                objA = xScale;
                            }
                            interfaceC6988n2.J();
                            S5.b(text, iVar3, j12, 0L, null, null, null, 0L, null, hVar2, 0L, 0, false, 0, 0, null, (X) objA, interfaceC6988n2, 0, 0, 130040);
                        }
                    }, c6994qI), c6994q, ((i22 >> 12) & 14) | 3072, 6);
                    iVar4 = iVar1110;
                } else {
                    if (i16 != 0) {
                        iVar3 = O0.i.a.f14365a;
                    } else {
                        iVar3 = iVar2;
                    }
                    if (i18 != 0) {
                        hVar2 = null;
                    }
                    if (i20 != 0) {
                        j12 = C2558y.f23311i;
                    } else {
                        j12 = j11;
                    }
                    j11 = j12;
                    O0.i iVar1111 = iVar3;
                    c6994q = c6994qI;
                    C2093u.a(iVar1111, null, H0.i.c(2129364244, true, new p308oi.q<InterfaceC2095v, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                        @Override // p308oi.q
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2095v interfaceC2095v, InterfaceC6988n interfaceC6988n2, Integer num) {
                            invoke(interfaceC2095v, interfaceC6988n2, num.intValue());
                            return Unit.f62964a;
                        }

                        public final void invoke(InterfaceC2095v BoxWithConstraints, InterfaceC6988n interfaceC6988n2, int i23) {
                            int i24;
                            kotlin.jvm.internal.l.g(BoxWithConstraints, "$this$BoxWithConstraints");
                            if ((i23 & 6) == 0) {
                                i24 = i23 | (interfaceC6988n2.O(BoxWithConstraints) ? 4 : 2);
                            } else {
                                i24 = i23;
                            }
                            if ((i24 & 19) == 18 && interfaceC6988n2.j()) {
                                interfaceC6988n2.I();
                                return;
                            }
                            T tA = U.a(interfaceC6988n2);
                            interfaceC6988n2.P(-1224400529);
                            boolean zO = interfaceC6988n2.O(text) | interfaceC6988n2.O(baseStyle) | interfaceC6988n2.d(f11) | interfaceC6988n2.e(i14) | interfaceC6988n2.O(iVar3);
                            String str = text;
                            X xScale = baseStyle;
                            int i25 = i14;
                            float f12 = f11;
                            Object objA = interfaceC6988n2.A();
                            if (zO || objA == InterfaceC6988n.a.f86081a) {
                                if (T.a(tA, str, xScale, 0, BoxWithConstraints.c(), 988).f86314b.f86402f > i25) {
                                    xScale = AMSUIKitTypographyKt.scale(xScale, f12);
                                }
                                interfaceC6988n2.t(xScale);
                                objA = xScale;
                            }
                            interfaceC6988n2.J();
                            S5.b(text, iVar3, j12, 0L, null, null, null, 0L, null, hVar2, 0L, 0, false, 0, 0, null, (X) objA, interfaceC6988n2, 0, 0, 130040);
                        }
                    }, c6994qI), c6994q, ((i22 >> 12) & 14) | 3072, 6);
                    iVar4 = iVar1111;
                }
                hVar3 = hVar2;
                j13 = j11;
                s0A0 = c6994q.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p308oi.p() { // from class: com.apple.mediaservices.amsuikit.ui.components.o
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            int iIntValue = ((Integer) obj2).intValue();
                            String str = text;
                            X x10 = baseStyle;
                            int i23 = i11;
                            int i24 = i12;
                            return AutoSizeTextKt.AutoSizeText_Xh_q3k0$lambda$0(str, x10, f10, i10, iVar4, hVar3, j13, i23, i24, (InterfaceC6988n) obj, iIntValue);
                        }
                    };
                }
            }
            i13 |= 196608;
            hVar2 = hVar;
            i20 = i12 & 64;
            if (i20 != 0) {
                if ((1572864 & i11) == 0) {
                    j11 = j10;
                    if (c6994qI.f(j11)) {
                        i21 = 1048576;
                    } else {
                        i21 = 524288;
                    }
                    i13 |= i21;
                }
                i22 = i13;
                if ((599187 & i22) == 599186) {
                    if (i16 != 0) {
                        iVar3 = O0.i.a.f14365a;
                    } else {
                        iVar3 = iVar2;
                    }
                    if (i18 != 0) {
                        hVar2 = null;
                    }
                    if (i20 != 0) {
                        j12 = C2558y.f23311i;
                    } else {
                        j12 = j11;
                    }
                    j11 = j12;
                    O0.i iVar1112 = iVar3;
                    c6994q = c6994qI;
                    C2093u.a(iVar1112, null, H0.i.c(2129364244, true, new p308oi.q<InterfaceC2095v, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                        @Override // p308oi.q
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2095v interfaceC2095v, InterfaceC6988n interfaceC6988n2, Integer num) {
                            invoke(interfaceC2095v, interfaceC6988n2, num.intValue());
                            return Unit.f62964a;
                        }

                        public final void invoke(InterfaceC2095v BoxWithConstraints, InterfaceC6988n interfaceC6988n2, int i23) {
                            int i24;
                            kotlin.jvm.internal.l.g(BoxWithConstraints, "$this$BoxWithConstraints");
                            if ((i23 & 6) == 0) {
                                i24 = i23 | (interfaceC6988n2.O(BoxWithConstraints) ? 4 : 2);
                            } else {
                                i24 = i23;
                            }
                            if ((i24 & 19) == 18 && interfaceC6988n2.j()) {
                                interfaceC6988n2.I();
                                return;
                            }
                            T tA = U.a(interfaceC6988n2);
                            interfaceC6988n2.P(-1224400529);
                            boolean zO = interfaceC6988n2.O(text) | interfaceC6988n2.O(baseStyle) | interfaceC6988n2.d(f11) | interfaceC6988n2.e(i14) | interfaceC6988n2.O(iVar3);
                            String str = text;
                            X xScale = baseStyle;
                            int i25 = i14;
                            float f12 = f11;
                            Object objA = interfaceC6988n2.A();
                            if (zO || objA == InterfaceC6988n.a.f86081a) {
                                if (T.a(tA, str, xScale, 0, BoxWithConstraints.c(), 988).f86314b.f86402f > i25) {
                                    xScale = AMSUIKitTypographyKt.scale(xScale, f12);
                                }
                                interfaceC6988n2.t(xScale);
                                objA = xScale;
                            }
                            interfaceC6988n2.J();
                            S5.b(text, iVar3, j12, 0L, null, null, null, 0L, null, hVar2, 0L, 0, false, 0, 0, null, (X) objA, interfaceC6988n2, 0, 0, 130040);
                        }
                    }, c6994qI), c6994q, ((i22 >> 12) & 14) | 3072, 6);
                    iVar4 = iVar1112;
                } else {
                    if (i16 != 0) {
                        iVar3 = O0.i.a.f14365a;
                    } else {
                        iVar3 = iVar2;
                    }
                    if (i18 != 0) {
                        hVar2 = null;
                    }
                    if (i20 != 0) {
                        j12 = C2558y.f23311i;
                    } else {
                        j12 = j11;
                    }
                    j11 = j12;
                    O0.i iVar1113 = iVar3;
                    c6994q = c6994qI;
                    C2093u.a(iVar1113, null, H0.i.c(2129364244, true, new p308oi.q<InterfaceC2095v, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                        @Override // p308oi.q
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2095v interfaceC2095v, InterfaceC6988n interfaceC6988n2, Integer num) {
                            invoke(interfaceC2095v, interfaceC6988n2, num.intValue());
                            return Unit.f62964a;
                        }

                        public final void invoke(InterfaceC2095v BoxWithConstraints, InterfaceC6988n interfaceC6988n2, int i23) {
                            int i24;
                            kotlin.jvm.internal.l.g(BoxWithConstraints, "$this$BoxWithConstraints");
                            if ((i23 & 6) == 0) {
                                i24 = i23 | (interfaceC6988n2.O(BoxWithConstraints) ? 4 : 2);
                            } else {
                                i24 = i23;
                            }
                            if ((i24 & 19) == 18 && interfaceC6988n2.j()) {
                                interfaceC6988n2.I();
                                return;
                            }
                            T tA = U.a(interfaceC6988n2);
                            interfaceC6988n2.P(-1224400529);
                            boolean zO = interfaceC6988n2.O(text) | interfaceC6988n2.O(baseStyle) | interfaceC6988n2.d(f11) | interfaceC6988n2.e(i14) | interfaceC6988n2.O(iVar3);
                            String str = text;
                            X xScale = baseStyle;
                            int i25 = i14;
                            float f12 = f11;
                            Object objA = interfaceC6988n2.A();
                            if (zO || objA == InterfaceC6988n.a.f86081a) {
                                if (T.a(tA, str, xScale, 0, BoxWithConstraints.c(), 988).f86314b.f86402f > i25) {
                                    xScale = AMSUIKitTypographyKt.scale(xScale, f12);
                                }
                                interfaceC6988n2.t(xScale);
                                objA = xScale;
                            }
                            interfaceC6988n2.J();
                            S5.b(text, iVar3, j12, 0L, null, null, null, 0L, null, hVar2, 0L, 0, false, 0, 0, null, (X) objA, interfaceC6988n2, 0, 0, 130040);
                        }
                    }, c6994qI), c6994q, ((i22 >> 12) & 14) | 3072, 6);
                    iVar4 = iVar1113;
                }
                hVar3 = hVar2;
                j13 = j11;
                s0A0 = c6994q.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p308oi.p() { // from class: com.apple.mediaservices.amsuikit.ui.components.o
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            int iIntValue = ((Integer) obj2).intValue();
                            String str = text;
                            X x10 = baseStyle;
                            int i23 = i11;
                            int i24 = i12;
                            return AutoSizeTextKt.AutoSizeText_Xh_q3k0$lambda$0(str, x10, f10, i10, iVar4, hVar3, j13, i23, i24, (InterfaceC6988n) obj, iIntValue);
                        }
                    };
                }
            }
            i13 |= 1572864;
            j11 = j10;
            i22 = i13;
            if ((599187 & i22) == 599186) {
                if (i16 != 0) {
                    iVar3 = O0.i.a.f14365a;
                } else {
                    iVar3 = iVar2;
                }
                if (i18 != 0) {
                    hVar2 = null;
                }
                if (i20 != 0) {
                    j12 = C2558y.f23311i;
                } else {
                    j12 = j11;
                }
                j11 = j12;
                O0.i iVar1114 = iVar3;
                c6994q = c6994qI;
                C2093u.a(iVar1114, null, H0.i.c(2129364244, true, new p308oi.q<InterfaceC2095v, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                    @Override // p308oi.q
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2095v interfaceC2095v, InterfaceC6988n interfaceC6988n2, Integer num) {
                        invoke(interfaceC2095v, interfaceC6988n2, num.intValue());
                        return Unit.f62964a;
                    }

                    public final void invoke(InterfaceC2095v BoxWithConstraints, InterfaceC6988n interfaceC6988n2, int i23) {
                        int i24;
                        kotlin.jvm.internal.l.g(BoxWithConstraints, "$this$BoxWithConstraints");
                        if ((i23 & 6) == 0) {
                            i24 = i23 | (interfaceC6988n2.O(BoxWithConstraints) ? 4 : 2);
                        } else {
                            i24 = i23;
                        }
                        if ((i24 & 19) == 18 && interfaceC6988n2.j()) {
                            interfaceC6988n2.I();
                            return;
                        }
                        T tA = U.a(interfaceC6988n2);
                        interfaceC6988n2.P(-1224400529);
                        boolean zO = interfaceC6988n2.O(text) | interfaceC6988n2.O(baseStyle) | interfaceC6988n2.d(f11) | interfaceC6988n2.e(i14) | interfaceC6988n2.O(iVar3);
                        String str = text;
                        X xScale = baseStyle;
                        int i25 = i14;
                        float f12 = f11;
                        Object objA = interfaceC6988n2.A();
                        if (zO || objA == InterfaceC6988n.a.f86081a) {
                            if (T.a(tA, str, xScale, 0, BoxWithConstraints.c(), 988).f86314b.f86402f > i25) {
                                xScale = AMSUIKitTypographyKt.scale(xScale, f12);
                            }
                            interfaceC6988n2.t(xScale);
                            objA = xScale;
                        }
                        interfaceC6988n2.J();
                        S5.b(text, iVar3, j12, 0L, null, null, null, 0L, null, hVar2, 0L, 0, false, 0, 0, null, (X) objA, interfaceC6988n2, 0, 0, 130040);
                    }
                }, c6994qI), c6994q, ((i22 >> 12) & 14) | 3072, 6);
                iVar4 = iVar1114;
            } else {
                if (i16 != 0) {
                    iVar3 = O0.i.a.f14365a;
                } else {
                    iVar3 = iVar2;
                }
                if (i18 != 0) {
                    hVar2 = null;
                }
                if (i20 != 0) {
                    j12 = C2558y.f23311i;
                } else {
                    j12 = j11;
                }
                j11 = j12;
                O0.i iVar1115 = iVar3;
                c6994q = c6994qI;
                C2093u.a(iVar1115, null, H0.i.c(2129364244, true, new p308oi.q<InterfaceC2095v, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                    @Override // p308oi.q
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2095v interfaceC2095v, InterfaceC6988n interfaceC6988n2, Integer num) {
                        invoke(interfaceC2095v, interfaceC6988n2, num.intValue());
                        return Unit.f62964a;
                    }

                    public final void invoke(InterfaceC2095v BoxWithConstraints, InterfaceC6988n interfaceC6988n2, int i23) {
                        int i24;
                        kotlin.jvm.internal.l.g(BoxWithConstraints, "$this$BoxWithConstraints");
                        if ((i23 & 6) == 0) {
                            i24 = i23 | (interfaceC6988n2.O(BoxWithConstraints) ? 4 : 2);
                        } else {
                            i24 = i23;
                        }
                        if ((i24 & 19) == 18 && interfaceC6988n2.j()) {
                            interfaceC6988n2.I();
                            return;
                        }
                        T tA = U.a(interfaceC6988n2);
                        interfaceC6988n2.P(-1224400529);
                        boolean zO = interfaceC6988n2.O(text) | interfaceC6988n2.O(baseStyle) | interfaceC6988n2.d(f11) | interfaceC6988n2.e(i14) | interfaceC6988n2.O(iVar3);
                        String str = text;
                        X xScale = baseStyle;
                        int i25 = i14;
                        float f12 = f11;
                        Object objA = interfaceC6988n2.A();
                        if (zO || objA == InterfaceC6988n.a.f86081a) {
                            if (T.a(tA, str, xScale, 0, BoxWithConstraints.c(), 988).f86314b.f86402f > i25) {
                                xScale = AMSUIKitTypographyKt.scale(xScale, f12);
                            }
                            interfaceC6988n2.t(xScale);
                            objA = xScale;
                        }
                        interfaceC6988n2.J();
                        S5.b(text, iVar3, j12, 0L, null, null, null, 0L, null, hVar2, 0L, 0, false, 0, 0, null, (X) objA, interfaceC6988n2, 0, 0, 130040);
                    }
                }, c6994qI), c6994q, ((i22 >> 12) & 14) | 3072, 6);
                iVar4 = iVar1115;
            }
            hVar3 = hVar2;
            j13 = j11;
            s0A0 = c6994q.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p308oi.p() { // from class: com.apple.mediaservices.amsuikit.ui.components.o
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        int iIntValue = ((Integer) obj2).intValue();
                        String str = text;
                        X x10 = baseStyle;
                        int i23 = i11;
                        int i24 = i12;
                        return AutoSizeTextKt.AutoSizeText_Xh_q3k0$lambda$0(str, x10, f10, i10, iVar4, hVar3, j13, i23, i24, (InterfaceC6988n) obj, iIntValue);
                    }
                };
            }
        }
        i13 |= BR.showDescription;
        f11 = f10;
        if ((i12 & 8) != 0) {
            if ((i11 & 3072) == 0) {
                i14 = i10;
                if (c6994qI.e(i14)) {
                    i15 = com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                } else {
                    i15 = 1024;
                }
                i13 |= i15;
            }
            i16 = i12 & 16;
            if (i16 != 0) {
                if ((i11 & 24576) == 0) {
                    iVar2 = iVar;
                    if (c6994qI.O(iVar2)) {
                        i17 = com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                    } else {
                        i17 = com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
                    }
                    i13 |= i17;
                }
                i18 = i12 & 32;
                if (i18 != 0) {
                    if ((196608 & i11) == 0) {
                        hVar2 = hVar;
                        if (c6994qI.O(hVar2)) {
                            i19 = 131072;
                        } else {
                            i19 = com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
                        }
                        i13 |= i19;
                    }
                    i20 = i12 & 64;
                    if (i20 != 0) {
                        if ((1572864 & i11) == 0) {
                            j11 = j10;
                            if (c6994qI.f(j11)) {
                                i21 = 1048576;
                            } else {
                                i21 = 524288;
                            }
                            i13 |= i21;
                        }
                        i22 = i13;
                        if ((599187 & i22) == 599186) {
                            if (i16 != 0) {
                                iVar3 = O0.i.a.f14365a;
                            } else {
                                iVar3 = iVar2;
                            }
                            if (i18 != 0) {
                                hVar2 = null;
                            }
                            if (i20 != 0) {
                                j12 = C2558y.f23311i;
                            } else {
                                j12 = j11;
                            }
                            j11 = j12;
                            O0.i iVar1116 = iVar3;
                            c6994q = c6994qI;
                            C2093u.a(iVar1116, null, H0.i.c(2129364244, true, new p308oi.q<InterfaceC2095v, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                                @Override // p308oi.q
                                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2095v interfaceC2095v, InterfaceC6988n interfaceC6988n2, Integer num) {
                                    invoke(interfaceC2095v, interfaceC6988n2, num.intValue());
                                    return Unit.f62964a;
                                }

                                public final void invoke(InterfaceC2095v BoxWithConstraints, InterfaceC6988n interfaceC6988n2, int i23) {
                                    int i24;
                                    kotlin.jvm.internal.l.g(BoxWithConstraints, "$this$BoxWithConstraints");
                                    if ((i23 & 6) == 0) {
                                        i24 = i23 | (interfaceC6988n2.O(BoxWithConstraints) ? 4 : 2);
                                    } else {
                                        i24 = i23;
                                    }
                                    if ((i24 & 19) == 18 && interfaceC6988n2.j()) {
                                        interfaceC6988n2.I();
                                        return;
                                    }
                                    T tA = U.a(interfaceC6988n2);
                                    interfaceC6988n2.P(-1224400529);
                                    boolean zO = interfaceC6988n2.O(text) | interfaceC6988n2.O(baseStyle) | interfaceC6988n2.d(f11) | interfaceC6988n2.e(i14) | interfaceC6988n2.O(iVar3);
                                    String str = text;
                                    X xScale = baseStyle;
                                    int i25 = i14;
                                    float f12 = f11;
                                    Object objA = interfaceC6988n2.A();
                                    if (zO || objA == InterfaceC6988n.a.f86081a) {
                                        if (T.a(tA, str, xScale, 0, BoxWithConstraints.c(), 988).f86314b.f86402f > i25) {
                                            xScale = AMSUIKitTypographyKt.scale(xScale, f12);
                                        }
                                        interfaceC6988n2.t(xScale);
                                        objA = xScale;
                                    }
                                    interfaceC6988n2.J();
                                    S5.b(text, iVar3, j12, 0L, null, null, null, 0L, null, hVar2, 0L, 0, false, 0, 0, null, (X) objA, interfaceC6988n2, 0, 0, 130040);
                                }
                            }, c6994qI), c6994q, ((i22 >> 12) & 14) | 3072, 6);
                            iVar4 = iVar1116;
                        } else {
                            if (i16 != 0) {
                                iVar3 = O0.i.a.f14365a;
                            } else {
                                iVar3 = iVar2;
                            }
                            if (i18 != 0) {
                                hVar2 = null;
                            }
                            if (i20 != 0) {
                                j12 = C2558y.f23311i;
                            } else {
                                j12 = j11;
                            }
                            j11 = j12;
                            O0.i iVar1117 = iVar3;
                            c6994q = c6994qI;
                            C2093u.a(iVar1117, null, H0.i.c(2129364244, true, new p308oi.q<InterfaceC2095v, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                                @Override // p308oi.q
                                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2095v interfaceC2095v, InterfaceC6988n interfaceC6988n2, Integer num) {
                                    invoke(interfaceC2095v, interfaceC6988n2, num.intValue());
                                    return Unit.f62964a;
                                }

                                public final void invoke(InterfaceC2095v BoxWithConstraints, InterfaceC6988n interfaceC6988n2, int i23) {
                                    int i24;
                                    kotlin.jvm.internal.l.g(BoxWithConstraints, "$this$BoxWithConstraints");
                                    if ((i23 & 6) == 0) {
                                        i24 = i23 | (interfaceC6988n2.O(BoxWithConstraints) ? 4 : 2);
                                    } else {
                                        i24 = i23;
                                    }
                                    if ((i24 & 19) == 18 && interfaceC6988n2.j()) {
                                        interfaceC6988n2.I();
                                        return;
                                    }
                                    T tA = U.a(interfaceC6988n2);
                                    interfaceC6988n2.P(-1224400529);
                                    boolean zO = interfaceC6988n2.O(text) | interfaceC6988n2.O(baseStyle) | interfaceC6988n2.d(f11) | interfaceC6988n2.e(i14) | interfaceC6988n2.O(iVar3);
                                    String str = text;
                                    X xScale = baseStyle;
                                    int i25 = i14;
                                    float f12 = f11;
                                    Object objA = interfaceC6988n2.A();
                                    if (zO || objA == InterfaceC6988n.a.f86081a) {
                                        if (T.a(tA, str, xScale, 0, BoxWithConstraints.c(), 988).f86314b.f86402f > i25) {
                                            xScale = AMSUIKitTypographyKt.scale(xScale, f12);
                                        }
                                        interfaceC6988n2.t(xScale);
                                        objA = xScale;
                                    }
                                    interfaceC6988n2.J();
                                    S5.b(text, iVar3, j12, 0L, null, null, null, 0L, null, hVar2, 0L, 0, false, 0, 0, null, (X) objA, interfaceC6988n2, 0, 0, 130040);
                                }
                            }, c6994qI), c6994q, ((i22 >> 12) & 14) | 3072, 6);
                            iVar4 = iVar1117;
                        }
                        hVar3 = hVar2;
                        j13 = j11;
                        s0A0 = c6994q.a0();
                        if (s0A0 != null) {
                            s0A0.f85921d = new p308oi.p() { // from class: com.apple.mediaservices.amsuikit.ui.components.o
                                @Override // p308oi.p
                                public final Object invoke(Object obj, Object obj2) {
                                    int iIntValue = ((Integer) obj2).intValue();
                                    String str = text;
                                    X x10 = baseStyle;
                                    int i23 = i11;
                                    int i24 = i12;
                                    return AutoSizeTextKt.AutoSizeText_Xh_q3k0$lambda$0(str, x10, f10, i10, iVar4, hVar3, j13, i23, i24, (InterfaceC6988n) obj, iIntValue);
                                }
                            };
                        }
                    }
                    i13 |= 1572864;
                    j11 = j10;
                    i22 = i13;
                    if ((599187 & i22) == 599186) {
                        if (i16 != 0) {
                            iVar3 = O0.i.a.f14365a;
                        } else {
                            iVar3 = iVar2;
                        }
                        if (i18 != 0) {
                            hVar2 = null;
                        }
                        if (i20 != 0) {
                            j12 = C2558y.f23311i;
                        } else {
                            j12 = j11;
                        }
                        j11 = j12;
                        O0.i iVar1118 = iVar3;
                        c6994q = c6994qI;
                        C2093u.a(iVar1118, null, H0.i.c(2129364244, true, new p308oi.q<InterfaceC2095v, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                            @Override // p308oi.q
                            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2095v interfaceC2095v, InterfaceC6988n interfaceC6988n2, Integer num) {
                                invoke(interfaceC2095v, interfaceC6988n2, num.intValue());
                                return Unit.f62964a;
                            }

                            public final void invoke(InterfaceC2095v BoxWithConstraints, InterfaceC6988n interfaceC6988n2, int i23) {
                                int i24;
                                kotlin.jvm.internal.l.g(BoxWithConstraints, "$this$BoxWithConstraints");
                                if ((i23 & 6) == 0) {
                                    i24 = i23 | (interfaceC6988n2.O(BoxWithConstraints) ? 4 : 2);
                                } else {
                                    i24 = i23;
                                }
                                if ((i24 & 19) == 18 && interfaceC6988n2.j()) {
                                    interfaceC6988n2.I();
                                    return;
                                }
                                T tA = U.a(interfaceC6988n2);
                                interfaceC6988n2.P(-1224400529);
                                boolean zO = interfaceC6988n2.O(text) | interfaceC6988n2.O(baseStyle) | interfaceC6988n2.d(f11) | interfaceC6988n2.e(i14) | interfaceC6988n2.O(iVar3);
                                String str = text;
                                X xScale = baseStyle;
                                int i25 = i14;
                                float f12 = f11;
                                Object objA = interfaceC6988n2.A();
                                if (zO || objA == InterfaceC6988n.a.f86081a) {
                                    if (T.a(tA, str, xScale, 0, BoxWithConstraints.c(), 988).f86314b.f86402f > i25) {
                                        xScale = AMSUIKitTypographyKt.scale(xScale, f12);
                                    }
                                    interfaceC6988n2.t(xScale);
                                    objA = xScale;
                                }
                                interfaceC6988n2.J();
                                S5.b(text, iVar3, j12, 0L, null, null, null, 0L, null, hVar2, 0L, 0, false, 0, 0, null, (X) objA, interfaceC6988n2, 0, 0, 130040);
                            }
                        }, c6994qI), c6994q, ((i22 >> 12) & 14) | 3072, 6);
                        iVar4 = iVar1118;
                    } else {
                        if (i16 != 0) {
                            iVar3 = O0.i.a.f14365a;
                        } else {
                            iVar3 = iVar2;
                        }
                        if (i18 != 0) {
                            hVar2 = null;
                        }
                        if (i20 != 0) {
                            j12 = C2558y.f23311i;
                        } else {
                            j12 = j11;
                        }
                        j11 = j12;
                        O0.i iVar1119 = iVar3;
                        c6994q = c6994qI;
                        C2093u.a(iVar1119, null, H0.i.c(2129364244, true, new p308oi.q<InterfaceC2095v, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                            @Override // p308oi.q
                            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2095v interfaceC2095v, InterfaceC6988n interfaceC6988n2, Integer num) {
                                invoke(interfaceC2095v, interfaceC6988n2, num.intValue());
                                return Unit.f62964a;
                            }

                            public final void invoke(InterfaceC2095v BoxWithConstraints, InterfaceC6988n interfaceC6988n2, int i23) {
                                int i24;
                                kotlin.jvm.internal.l.g(BoxWithConstraints, "$this$BoxWithConstraints");
                                if ((i23 & 6) == 0) {
                                    i24 = i23 | (interfaceC6988n2.O(BoxWithConstraints) ? 4 : 2);
                                } else {
                                    i24 = i23;
                                }
                                if ((i24 & 19) == 18 && interfaceC6988n2.j()) {
                                    interfaceC6988n2.I();
                                    return;
                                }
                                T tA = U.a(interfaceC6988n2);
                                interfaceC6988n2.P(-1224400529);
                                boolean zO = interfaceC6988n2.O(text) | interfaceC6988n2.O(baseStyle) | interfaceC6988n2.d(f11) | interfaceC6988n2.e(i14) | interfaceC6988n2.O(iVar3);
                                String str = text;
                                X xScale = baseStyle;
                                int i25 = i14;
                                float f12 = f11;
                                Object objA = interfaceC6988n2.A();
                                if (zO || objA == InterfaceC6988n.a.f86081a) {
                                    if (T.a(tA, str, xScale, 0, BoxWithConstraints.c(), 988).f86314b.f86402f > i25) {
                                        xScale = AMSUIKitTypographyKt.scale(xScale, f12);
                                    }
                                    interfaceC6988n2.t(xScale);
                                    objA = xScale;
                                }
                                interfaceC6988n2.J();
                                S5.b(text, iVar3, j12, 0L, null, null, null, 0L, null, hVar2, 0L, 0, false, 0, 0, null, (X) objA, interfaceC6988n2, 0, 0, 130040);
                            }
                        }, c6994qI), c6994q, ((i22 >> 12) & 14) | 3072, 6);
                        iVar4 = iVar1119;
                    }
                    hVar3 = hVar2;
                    j13 = j11;
                    s0A0 = c6994q.a0();
                    if (s0A0 != null) {
                        s0A0.f85921d = new p308oi.p() { // from class: com.apple.mediaservices.amsuikit.ui.components.o
                            @Override // p308oi.p
                            public final Object invoke(Object obj, Object obj2) {
                                int iIntValue = ((Integer) obj2).intValue();
                                String str = text;
                                X x10 = baseStyle;
                                int i23 = i11;
                                int i24 = i12;
                                return AutoSizeTextKt.AutoSizeText_Xh_q3k0$lambda$0(str, x10, f10, i10, iVar4, hVar3, j13, i23, i24, (InterfaceC6988n) obj, iIntValue);
                            }
                        };
                    }
                }
                i13 |= 196608;
                hVar2 = hVar;
                i20 = i12 & 64;
                if (i20 != 0) {
                    if ((1572864 & i11) == 0) {
                        j11 = j10;
                        if (c6994qI.f(j11)) {
                            i21 = 1048576;
                        } else {
                            i21 = 524288;
                        }
                        i13 |= i21;
                    }
                    i22 = i13;
                    if ((599187 & i22) == 599186) {
                        if (i16 != 0) {
                            iVar3 = O0.i.a.f14365a;
                        } else {
                            iVar3 = iVar2;
                        }
                        if (i18 != 0) {
                            hVar2 = null;
                        }
                        if (i20 != 0) {
                            j12 = C2558y.f23311i;
                        } else {
                            j12 = j11;
                        }
                        j11 = j12;
                        O0.i iVar11110 = iVar3;
                        c6994q = c6994qI;
                        C2093u.a(iVar11110, null, H0.i.c(2129364244, true, new p308oi.q<InterfaceC2095v, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                            @Override // p308oi.q
                            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2095v interfaceC2095v, InterfaceC6988n interfaceC6988n2, Integer num) {
                                invoke(interfaceC2095v, interfaceC6988n2, num.intValue());
                                return Unit.f62964a;
                            }

                            public final void invoke(InterfaceC2095v BoxWithConstraints, InterfaceC6988n interfaceC6988n2, int i23) {
                                int i24;
                                kotlin.jvm.internal.l.g(BoxWithConstraints, "$this$BoxWithConstraints");
                                if ((i23 & 6) == 0) {
                                    i24 = i23 | (interfaceC6988n2.O(BoxWithConstraints) ? 4 : 2);
                                } else {
                                    i24 = i23;
                                }
                                if ((i24 & 19) == 18 && interfaceC6988n2.j()) {
                                    interfaceC6988n2.I();
                                    return;
                                }
                                T tA = U.a(interfaceC6988n2);
                                interfaceC6988n2.P(-1224400529);
                                boolean zO = interfaceC6988n2.O(text) | interfaceC6988n2.O(baseStyle) | interfaceC6988n2.d(f11) | interfaceC6988n2.e(i14) | interfaceC6988n2.O(iVar3);
                                String str = text;
                                X xScale = baseStyle;
                                int i25 = i14;
                                float f12 = f11;
                                Object objA = interfaceC6988n2.A();
                                if (zO || objA == InterfaceC6988n.a.f86081a) {
                                    if (T.a(tA, str, xScale, 0, BoxWithConstraints.c(), 988).f86314b.f86402f > i25) {
                                        xScale = AMSUIKitTypographyKt.scale(xScale, f12);
                                    }
                                    interfaceC6988n2.t(xScale);
                                    objA = xScale;
                                }
                                interfaceC6988n2.J();
                                S5.b(text, iVar3, j12, 0L, null, null, null, 0L, null, hVar2, 0L, 0, false, 0, 0, null, (X) objA, interfaceC6988n2, 0, 0, 130040);
                            }
                        }, c6994qI), c6994q, ((i22 >> 12) & 14) | 3072, 6);
                        iVar4 = iVar11110;
                    } else {
                        if (i16 != 0) {
                            iVar3 = O0.i.a.f14365a;
                        } else {
                            iVar3 = iVar2;
                        }
                        if (i18 != 0) {
                            hVar2 = null;
                        }
                        if (i20 != 0) {
                            j12 = C2558y.f23311i;
                        } else {
                            j12 = j11;
                        }
                        j11 = j12;
                        O0.i iVar11111 = iVar3;
                        c6994q = c6994qI;
                        C2093u.a(iVar11111, null, H0.i.c(2129364244, true, new p308oi.q<InterfaceC2095v, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                            @Override // p308oi.q
                            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2095v interfaceC2095v, InterfaceC6988n interfaceC6988n2, Integer num) {
                                invoke(interfaceC2095v, interfaceC6988n2, num.intValue());
                                return Unit.f62964a;
                            }

                            public final void invoke(InterfaceC2095v BoxWithConstraints, InterfaceC6988n interfaceC6988n2, int i23) {
                                int i24;
                                kotlin.jvm.internal.l.g(BoxWithConstraints, "$this$BoxWithConstraints");
                                if ((i23 & 6) == 0) {
                                    i24 = i23 | (interfaceC6988n2.O(BoxWithConstraints) ? 4 : 2);
                                } else {
                                    i24 = i23;
                                }
                                if ((i24 & 19) == 18 && interfaceC6988n2.j()) {
                                    interfaceC6988n2.I();
                                    return;
                                }
                                T tA = U.a(interfaceC6988n2);
                                interfaceC6988n2.P(-1224400529);
                                boolean zO = interfaceC6988n2.O(text) | interfaceC6988n2.O(baseStyle) | interfaceC6988n2.d(f11) | interfaceC6988n2.e(i14) | interfaceC6988n2.O(iVar3);
                                String str = text;
                                X xScale = baseStyle;
                                int i25 = i14;
                                float f12 = f11;
                                Object objA = interfaceC6988n2.A();
                                if (zO || objA == InterfaceC6988n.a.f86081a) {
                                    if (T.a(tA, str, xScale, 0, BoxWithConstraints.c(), 988).f86314b.f86402f > i25) {
                                        xScale = AMSUIKitTypographyKt.scale(xScale, f12);
                                    }
                                    interfaceC6988n2.t(xScale);
                                    objA = xScale;
                                }
                                interfaceC6988n2.J();
                                S5.b(text, iVar3, j12, 0L, null, null, null, 0L, null, hVar2, 0L, 0, false, 0, 0, null, (X) objA, interfaceC6988n2, 0, 0, 130040);
                            }
                        }, c6994qI), c6994q, ((i22 >> 12) & 14) | 3072, 6);
                        iVar4 = iVar11111;
                    }
                    hVar3 = hVar2;
                    j13 = j11;
                    s0A0 = c6994q.a0();
                    if (s0A0 != null) {
                        s0A0.f85921d = new p308oi.p() { // from class: com.apple.mediaservices.amsuikit.ui.components.o
                            @Override // p308oi.p
                            public final Object invoke(Object obj, Object obj2) {
                                int iIntValue = ((Integer) obj2).intValue();
                                String str = text;
                                X x10 = baseStyle;
                                int i23 = i11;
                                int i24 = i12;
                                return AutoSizeTextKt.AutoSizeText_Xh_q3k0$lambda$0(str, x10, f10, i10, iVar4, hVar3, j13, i23, i24, (InterfaceC6988n) obj, iIntValue);
                            }
                        };
                    }
                }
                i13 |= 1572864;
                j11 = j10;
                i22 = i13;
                if ((599187 & i22) == 599186) {
                    if (i16 != 0) {
                        iVar3 = O0.i.a.f14365a;
                    } else {
                        iVar3 = iVar2;
                    }
                    if (i18 != 0) {
                        hVar2 = null;
                    }
                    if (i20 != 0) {
                        j12 = C2558y.f23311i;
                    } else {
                        j12 = j11;
                    }
                    j11 = j12;
                    O0.i iVar11112 = iVar3;
                    c6994q = c6994qI;
                    C2093u.a(iVar11112, null, H0.i.c(2129364244, true, new p308oi.q<InterfaceC2095v, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                        @Override // p308oi.q
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2095v interfaceC2095v, InterfaceC6988n interfaceC6988n2, Integer num) {
                            invoke(interfaceC2095v, interfaceC6988n2, num.intValue());
                            return Unit.f62964a;
                        }

                        public final void invoke(InterfaceC2095v BoxWithConstraints, InterfaceC6988n interfaceC6988n2, int i23) {
                            int i24;
                            kotlin.jvm.internal.l.g(BoxWithConstraints, "$this$BoxWithConstraints");
                            if ((i23 & 6) == 0) {
                                i24 = i23 | (interfaceC6988n2.O(BoxWithConstraints) ? 4 : 2);
                            } else {
                                i24 = i23;
                            }
                            if ((i24 & 19) == 18 && interfaceC6988n2.j()) {
                                interfaceC6988n2.I();
                                return;
                            }
                            T tA = U.a(interfaceC6988n2);
                            interfaceC6988n2.P(-1224400529);
                            boolean zO = interfaceC6988n2.O(text) | interfaceC6988n2.O(baseStyle) | interfaceC6988n2.d(f11) | interfaceC6988n2.e(i14) | interfaceC6988n2.O(iVar3);
                            String str = text;
                            X xScale = baseStyle;
                            int i25 = i14;
                            float f12 = f11;
                            Object objA = interfaceC6988n2.A();
                            if (zO || objA == InterfaceC6988n.a.f86081a) {
                                if (T.a(tA, str, xScale, 0, BoxWithConstraints.c(), 988).f86314b.f86402f > i25) {
                                    xScale = AMSUIKitTypographyKt.scale(xScale, f12);
                                }
                                interfaceC6988n2.t(xScale);
                                objA = xScale;
                            }
                            interfaceC6988n2.J();
                            S5.b(text, iVar3, j12, 0L, null, null, null, 0L, null, hVar2, 0L, 0, false, 0, 0, null, (X) objA, interfaceC6988n2, 0, 0, 130040);
                        }
                    }, c6994qI), c6994q, ((i22 >> 12) & 14) | 3072, 6);
                    iVar4 = iVar11112;
                } else {
                    if (i16 != 0) {
                        iVar3 = O0.i.a.f14365a;
                    } else {
                        iVar3 = iVar2;
                    }
                    if (i18 != 0) {
                        hVar2 = null;
                    }
                    if (i20 != 0) {
                        j12 = C2558y.f23311i;
                    } else {
                        j12 = j11;
                    }
                    j11 = j12;
                    O0.i iVar11113 = iVar3;
                    c6994q = c6994qI;
                    C2093u.a(iVar11113, null, H0.i.c(2129364244, true, new p308oi.q<InterfaceC2095v, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                        @Override // p308oi.q
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2095v interfaceC2095v, InterfaceC6988n interfaceC6988n2, Integer num) {
                            invoke(interfaceC2095v, interfaceC6988n2, num.intValue());
                            return Unit.f62964a;
                        }

                        public final void invoke(InterfaceC2095v BoxWithConstraints, InterfaceC6988n interfaceC6988n2, int i23) {
                            int i24;
                            kotlin.jvm.internal.l.g(BoxWithConstraints, "$this$BoxWithConstraints");
                            if ((i23 & 6) == 0) {
                                i24 = i23 | (interfaceC6988n2.O(BoxWithConstraints) ? 4 : 2);
                            } else {
                                i24 = i23;
                            }
                            if ((i24 & 19) == 18 && interfaceC6988n2.j()) {
                                interfaceC6988n2.I();
                                return;
                            }
                            T tA = U.a(interfaceC6988n2);
                            interfaceC6988n2.P(-1224400529);
                            boolean zO = interfaceC6988n2.O(text) | interfaceC6988n2.O(baseStyle) | interfaceC6988n2.d(f11) | interfaceC6988n2.e(i14) | interfaceC6988n2.O(iVar3);
                            String str = text;
                            X xScale = baseStyle;
                            int i25 = i14;
                            float f12 = f11;
                            Object objA = interfaceC6988n2.A();
                            if (zO || objA == InterfaceC6988n.a.f86081a) {
                                if (T.a(tA, str, xScale, 0, BoxWithConstraints.c(), 988).f86314b.f86402f > i25) {
                                    xScale = AMSUIKitTypographyKt.scale(xScale, f12);
                                }
                                interfaceC6988n2.t(xScale);
                                objA = xScale;
                            }
                            interfaceC6988n2.J();
                            S5.b(text, iVar3, j12, 0L, null, null, null, 0L, null, hVar2, 0L, 0, false, 0, 0, null, (X) objA, interfaceC6988n2, 0, 0, 130040);
                        }
                    }, c6994qI), c6994q, ((i22 >> 12) & 14) | 3072, 6);
                    iVar4 = iVar11113;
                }
                hVar3 = hVar2;
                j13 = j11;
                s0A0 = c6994q.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p308oi.p() { // from class: com.apple.mediaservices.amsuikit.ui.components.o
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            int iIntValue = ((Integer) obj2).intValue();
                            String str = text;
                            X x10 = baseStyle;
                            int i23 = i11;
                            int i24 = i12;
                            return AutoSizeTextKt.AutoSizeText_Xh_q3k0$lambda$0(str, x10, f10, i10, iVar4, hVar3, j13, i23, i24, (InterfaceC6988n) obj, iIntValue);
                        }
                    };
                }
            }
            i13 |= 24576;
            iVar2 = iVar;
            i18 = i12 & 32;
            if (i18 != 0) {
                if ((196608 & i11) == 0) {
                    hVar2 = hVar;
                    if (c6994qI.O(hVar2)) {
                        i19 = 131072;
                    } else {
                        i19 = com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    }
                    i13 |= i19;
                }
                i20 = i12 & 64;
                if (i20 != 0) {
                    if ((1572864 & i11) == 0) {
                        j11 = j10;
                        if (c6994qI.f(j11)) {
                            i21 = 1048576;
                        } else {
                            i21 = 524288;
                        }
                        i13 |= i21;
                    }
                    i22 = i13;
                    if ((599187 & i22) == 599186) {
                        if (i16 != 0) {
                            iVar3 = O0.i.a.f14365a;
                        } else {
                            iVar3 = iVar2;
                        }
                        if (i18 != 0) {
                            hVar2 = null;
                        }
                        if (i20 != 0) {
                            j12 = C2558y.f23311i;
                        } else {
                            j12 = j11;
                        }
                        j11 = j12;
                        O0.i iVar11114 = iVar3;
                        c6994q = c6994qI;
                        C2093u.a(iVar11114, null, H0.i.c(2129364244, true, new p308oi.q<InterfaceC2095v, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                            @Override // p308oi.q
                            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2095v interfaceC2095v, InterfaceC6988n interfaceC6988n2, Integer num) {
                                invoke(interfaceC2095v, interfaceC6988n2, num.intValue());
                                return Unit.f62964a;
                            }

                            public final void invoke(InterfaceC2095v BoxWithConstraints, InterfaceC6988n interfaceC6988n2, int i23) {
                                int i24;
                                kotlin.jvm.internal.l.g(BoxWithConstraints, "$this$BoxWithConstraints");
                                if ((i23 & 6) == 0) {
                                    i24 = i23 | (interfaceC6988n2.O(BoxWithConstraints) ? 4 : 2);
                                } else {
                                    i24 = i23;
                                }
                                if ((i24 & 19) == 18 && interfaceC6988n2.j()) {
                                    interfaceC6988n2.I();
                                    return;
                                }
                                T tA = U.a(interfaceC6988n2);
                                interfaceC6988n2.P(-1224400529);
                                boolean zO = interfaceC6988n2.O(text) | interfaceC6988n2.O(baseStyle) | interfaceC6988n2.d(f11) | interfaceC6988n2.e(i14) | interfaceC6988n2.O(iVar3);
                                String str = text;
                                X xScale = baseStyle;
                                int i25 = i14;
                                float f12 = f11;
                                Object objA = interfaceC6988n2.A();
                                if (zO || objA == InterfaceC6988n.a.f86081a) {
                                    if (T.a(tA, str, xScale, 0, BoxWithConstraints.c(), 988).f86314b.f86402f > i25) {
                                        xScale = AMSUIKitTypographyKt.scale(xScale, f12);
                                    }
                                    interfaceC6988n2.t(xScale);
                                    objA = xScale;
                                }
                                interfaceC6988n2.J();
                                S5.b(text, iVar3, j12, 0L, null, null, null, 0L, null, hVar2, 0L, 0, false, 0, 0, null, (X) objA, interfaceC6988n2, 0, 0, 130040);
                            }
                        }, c6994qI), c6994q, ((i22 >> 12) & 14) | 3072, 6);
                        iVar4 = iVar11114;
                    } else {
                        if (i16 != 0) {
                            iVar3 = O0.i.a.f14365a;
                        } else {
                            iVar3 = iVar2;
                        }
                        if (i18 != 0) {
                            hVar2 = null;
                        }
                        if (i20 != 0) {
                            j12 = C2558y.f23311i;
                        } else {
                            j12 = j11;
                        }
                        j11 = j12;
                        O0.i iVar11115 = iVar3;
                        c6994q = c6994qI;
                        C2093u.a(iVar11115, null, H0.i.c(2129364244, true, new p308oi.q<InterfaceC2095v, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                            @Override // p308oi.q
                            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2095v interfaceC2095v, InterfaceC6988n interfaceC6988n2, Integer num) {
                                invoke(interfaceC2095v, interfaceC6988n2, num.intValue());
                                return Unit.f62964a;
                            }

                            public final void invoke(InterfaceC2095v BoxWithConstraints, InterfaceC6988n interfaceC6988n2, int i23) {
                                int i24;
                                kotlin.jvm.internal.l.g(BoxWithConstraints, "$this$BoxWithConstraints");
                                if ((i23 & 6) == 0) {
                                    i24 = i23 | (interfaceC6988n2.O(BoxWithConstraints) ? 4 : 2);
                                } else {
                                    i24 = i23;
                                }
                                if ((i24 & 19) == 18 && interfaceC6988n2.j()) {
                                    interfaceC6988n2.I();
                                    return;
                                }
                                T tA = U.a(interfaceC6988n2);
                                interfaceC6988n2.P(-1224400529);
                                boolean zO = interfaceC6988n2.O(text) | interfaceC6988n2.O(baseStyle) | interfaceC6988n2.d(f11) | interfaceC6988n2.e(i14) | interfaceC6988n2.O(iVar3);
                                String str = text;
                                X xScale = baseStyle;
                                int i25 = i14;
                                float f12 = f11;
                                Object objA = interfaceC6988n2.A();
                                if (zO || objA == InterfaceC6988n.a.f86081a) {
                                    if (T.a(tA, str, xScale, 0, BoxWithConstraints.c(), 988).f86314b.f86402f > i25) {
                                        xScale = AMSUIKitTypographyKt.scale(xScale, f12);
                                    }
                                    interfaceC6988n2.t(xScale);
                                    objA = xScale;
                                }
                                interfaceC6988n2.J();
                                S5.b(text, iVar3, j12, 0L, null, null, null, 0L, null, hVar2, 0L, 0, false, 0, 0, null, (X) objA, interfaceC6988n2, 0, 0, 130040);
                            }
                        }, c6994qI), c6994q, ((i22 >> 12) & 14) | 3072, 6);
                        iVar4 = iVar11115;
                    }
                    hVar3 = hVar2;
                    j13 = j11;
                    s0A0 = c6994q.a0();
                    if (s0A0 != null) {
                        s0A0.f85921d = new p308oi.p() { // from class: com.apple.mediaservices.amsuikit.ui.components.o
                            @Override // p308oi.p
                            public final Object invoke(Object obj, Object obj2) {
                                int iIntValue = ((Integer) obj2).intValue();
                                String str = text;
                                X x10 = baseStyle;
                                int i23 = i11;
                                int i24 = i12;
                                return AutoSizeTextKt.AutoSizeText_Xh_q3k0$lambda$0(str, x10, f10, i10, iVar4, hVar3, j13, i23, i24, (InterfaceC6988n) obj, iIntValue);
                            }
                        };
                    }
                }
                i13 |= 1572864;
                j11 = j10;
                i22 = i13;
                if ((599187 & i22) == 599186) {
                    if (i16 != 0) {
                        iVar3 = O0.i.a.f14365a;
                    } else {
                        iVar3 = iVar2;
                    }
                    if (i18 != 0) {
                        hVar2 = null;
                    }
                    if (i20 != 0) {
                        j12 = C2558y.f23311i;
                    } else {
                        j12 = j11;
                    }
                    j11 = j12;
                    O0.i iVar11116 = iVar3;
                    c6994q = c6994qI;
                    C2093u.a(iVar11116, null, H0.i.c(2129364244, true, new p308oi.q<InterfaceC2095v, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                        @Override // p308oi.q
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2095v interfaceC2095v, InterfaceC6988n interfaceC6988n2, Integer num) {
                            invoke(interfaceC2095v, interfaceC6988n2, num.intValue());
                            return Unit.f62964a;
                        }

                        public final void invoke(InterfaceC2095v BoxWithConstraints, InterfaceC6988n interfaceC6988n2, int i23) {
                            int i24;
                            kotlin.jvm.internal.l.g(BoxWithConstraints, "$this$BoxWithConstraints");
                            if ((i23 & 6) == 0) {
                                i24 = i23 | (interfaceC6988n2.O(BoxWithConstraints) ? 4 : 2);
                            } else {
                                i24 = i23;
                            }
                            if ((i24 & 19) == 18 && interfaceC6988n2.j()) {
                                interfaceC6988n2.I();
                                return;
                            }
                            T tA = U.a(interfaceC6988n2);
                            interfaceC6988n2.P(-1224400529);
                            boolean zO = interfaceC6988n2.O(text) | interfaceC6988n2.O(baseStyle) | interfaceC6988n2.d(f11) | interfaceC6988n2.e(i14) | interfaceC6988n2.O(iVar3);
                            String str = text;
                            X xScale = baseStyle;
                            int i25 = i14;
                            float f12 = f11;
                            Object objA = interfaceC6988n2.A();
                            if (zO || objA == InterfaceC6988n.a.f86081a) {
                                if (T.a(tA, str, xScale, 0, BoxWithConstraints.c(), 988).f86314b.f86402f > i25) {
                                    xScale = AMSUIKitTypographyKt.scale(xScale, f12);
                                }
                                interfaceC6988n2.t(xScale);
                                objA = xScale;
                            }
                            interfaceC6988n2.J();
                            S5.b(text, iVar3, j12, 0L, null, null, null, 0L, null, hVar2, 0L, 0, false, 0, 0, null, (X) objA, interfaceC6988n2, 0, 0, 130040);
                        }
                    }, c6994qI), c6994q, ((i22 >> 12) & 14) | 3072, 6);
                    iVar4 = iVar11116;
                } else {
                    if (i16 != 0) {
                        iVar3 = O0.i.a.f14365a;
                    } else {
                        iVar3 = iVar2;
                    }
                    if (i18 != 0) {
                        hVar2 = null;
                    }
                    if (i20 != 0) {
                        j12 = C2558y.f23311i;
                    } else {
                        j12 = j11;
                    }
                    j11 = j12;
                    O0.i iVar11117 = iVar3;
                    c6994q = c6994qI;
                    C2093u.a(iVar11117, null, H0.i.c(2129364244, true, new p308oi.q<InterfaceC2095v, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                        @Override // p308oi.q
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2095v interfaceC2095v, InterfaceC6988n interfaceC6988n2, Integer num) {
                            invoke(interfaceC2095v, interfaceC6988n2, num.intValue());
                            return Unit.f62964a;
                        }

                        public final void invoke(InterfaceC2095v BoxWithConstraints, InterfaceC6988n interfaceC6988n2, int i23) {
                            int i24;
                            kotlin.jvm.internal.l.g(BoxWithConstraints, "$this$BoxWithConstraints");
                            if ((i23 & 6) == 0) {
                                i24 = i23 | (interfaceC6988n2.O(BoxWithConstraints) ? 4 : 2);
                            } else {
                                i24 = i23;
                            }
                            if ((i24 & 19) == 18 && interfaceC6988n2.j()) {
                                interfaceC6988n2.I();
                                return;
                            }
                            T tA = U.a(interfaceC6988n2);
                            interfaceC6988n2.P(-1224400529);
                            boolean zO = interfaceC6988n2.O(text) | interfaceC6988n2.O(baseStyle) | interfaceC6988n2.d(f11) | interfaceC6988n2.e(i14) | interfaceC6988n2.O(iVar3);
                            String str = text;
                            X xScale = baseStyle;
                            int i25 = i14;
                            float f12 = f11;
                            Object objA = interfaceC6988n2.A();
                            if (zO || objA == InterfaceC6988n.a.f86081a) {
                                if (T.a(tA, str, xScale, 0, BoxWithConstraints.c(), 988).f86314b.f86402f > i25) {
                                    xScale = AMSUIKitTypographyKt.scale(xScale, f12);
                                }
                                interfaceC6988n2.t(xScale);
                                objA = xScale;
                            }
                            interfaceC6988n2.J();
                            S5.b(text, iVar3, j12, 0L, null, null, null, 0L, null, hVar2, 0L, 0, false, 0, 0, null, (X) objA, interfaceC6988n2, 0, 0, 130040);
                        }
                    }, c6994qI), c6994q, ((i22 >> 12) & 14) | 3072, 6);
                    iVar4 = iVar11117;
                }
                hVar3 = hVar2;
                j13 = j11;
                s0A0 = c6994q.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p308oi.p() { // from class: com.apple.mediaservices.amsuikit.ui.components.o
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            int iIntValue = ((Integer) obj2).intValue();
                            String str = text;
                            X x10 = baseStyle;
                            int i23 = i11;
                            int i24 = i12;
                            return AutoSizeTextKt.AutoSizeText_Xh_q3k0$lambda$0(str, x10, f10, i10, iVar4, hVar3, j13, i23, i24, (InterfaceC6988n) obj, iIntValue);
                        }
                    };
                }
            }
            i13 |= 196608;
            hVar2 = hVar;
            i20 = i12 & 64;
            if (i20 != 0) {
                if ((1572864 & i11) == 0) {
                    j11 = j10;
                    if (c6994qI.f(j11)) {
                        i21 = 1048576;
                    } else {
                        i21 = 524288;
                    }
                    i13 |= i21;
                }
                i22 = i13;
                if ((599187 & i22) == 599186) {
                    if (i16 != 0) {
                        iVar3 = O0.i.a.f14365a;
                    } else {
                        iVar3 = iVar2;
                    }
                    if (i18 != 0) {
                        hVar2 = null;
                    }
                    if (i20 != 0) {
                        j12 = C2558y.f23311i;
                    } else {
                        j12 = j11;
                    }
                    j11 = j12;
                    O0.i iVar11118 = iVar3;
                    c6994q = c6994qI;
                    C2093u.a(iVar11118, null, H0.i.c(2129364244, true, new p308oi.q<InterfaceC2095v, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                        @Override // p308oi.q
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2095v interfaceC2095v, InterfaceC6988n interfaceC6988n2, Integer num) {
                            invoke(interfaceC2095v, interfaceC6988n2, num.intValue());
                            return Unit.f62964a;
                        }

                        public final void invoke(InterfaceC2095v BoxWithConstraints, InterfaceC6988n interfaceC6988n2, int i23) {
                            int i24;
                            kotlin.jvm.internal.l.g(BoxWithConstraints, "$this$BoxWithConstraints");
                            if ((i23 & 6) == 0) {
                                i24 = i23 | (interfaceC6988n2.O(BoxWithConstraints) ? 4 : 2);
                            } else {
                                i24 = i23;
                            }
                            if ((i24 & 19) == 18 && interfaceC6988n2.j()) {
                                interfaceC6988n2.I();
                                return;
                            }
                            T tA = U.a(interfaceC6988n2);
                            interfaceC6988n2.P(-1224400529);
                            boolean zO = interfaceC6988n2.O(text) | interfaceC6988n2.O(baseStyle) | interfaceC6988n2.d(f11) | interfaceC6988n2.e(i14) | interfaceC6988n2.O(iVar3);
                            String str = text;
                            X xScale = baseStyle;
                            int i25 = i14;
                            float f12 = f11;
                            Object objA = interfaceC6988n2.A();
                            if (zO || objA == InterfaceC6988n.a.f86081a) {
                                if (T.a(tA, str, xScale, 0, BoxWithConstraints.c(), 988).f86314b.f86402f > i25) {
                                    xScale = AMSUIKitTypographyKt.scale(xScale, f12);
                                }
                                interfaceC6988n2.t(xScale);
                                objA = xScale;
                            }
                            interfaceC6988n2.J();
                            S5.b(text, iVar3, j12, 0L, null, null, null, 0L, null, hVar2, 0L, 0, false, 0, 0, null, (X) objA, interfaceC6988n2, 0, 0, 130040);
                        }
                    }, c6994qI), c6994q, ((i22 >> 12) & 14) | 3072, 6);
                    iVar4 = iVar11118;
                } else {
                    if (i16 != 0) {
                        iVar3 = O0.i.a.f14365a;
                    } else {
                        iVar3 = iVar2;
                    }
                    if (i18 != 0) {
                        hVar2 = null;
                    }
                    if (i20 != 0) {
                        j12 = C2558y.f23311i;
                    } else {
                        j12 = j11;
                    }
                    j11 = j12;
                    O0.i iVar11119 = iVar3;
                    c6994q = c6994qI;
                    C2093u.a(iVar11119, null, H0.i.c(2129364244, true, new p308oi.q<InterfaceC2095v, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                        @Override // p308oi.q
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2095v interfaceC2095v, InterfaceC6988n interfaceC6988n2, Integer num) {
                            invoke(interfaceC2095v, interfaceC6988n2, num.intValue());
                            return Unit.f62964a;
                        }

                        public final void invoke(InterfaceC2095v BoxWithConstraints, InterfaceC6988n interfaceC6988n2, int i23) {
                            int i24;
                            kotlin.jvm.internal.l.g(BoxWithConstraints, "$this$BoxWithConstraints");
                            if ((i23 & 6) == 0) {
                                i24 = i23 | (interfaceC6988n2.O(BoxWithConstraints) ? 4 : 2);
                            } else {
                                i24 = i23;
                            }
                            if ((i24 & 19) == 18 && interfaceC6988n2.j()) {
                                interfaceC6988n2.I();
                                return;
                            }
                            T tA = U.a(interfaceC6988n2);
                            interfaceC6988n2.P(-1224400529);
                            boolean zO = interfaceC6988n2.O(text) | interfaceC6988n2.O(baseStyle) | interfaceC6988n2.d(f11) | interfaceC6988n2.e(i14) | interfaceC6988n2.O(iVar3);
                            String str = text;
                            X xScale = baseStyle;
                            int i25 = i14;
                            float f12 = f11;
                            Object objA = interfaceC6988n2.A();
                            if (zO || objA == InterfaceC6988n.a.f86081a) {
                                if (T.a(tA, str, xScale, 0, BoxWithConstraints.c(), 988).f86314b.f86402f > i25) {
                                    xScale = AMSUIKitTypographyKt.scale(xScale, f12);
                                }
                                interfaceC6988n2.t(xScale);
                                objA = xScale;
                            }
                            interfaceC6988n2.J();
                            S5.b(text, iVar3, j12, 0L, null, null, null, 0L, null, hVar2, 0L, 0, false, 0, 0, null, (X) objA, interfaceC6988n2, 0, 0, 130040);
                        }
                    }, c6994qI), c6994q, ((i22 >> 12) & 14) | 3072, 6);
                    iVar4 = iVar11119;
                }
                hVar3 = hVar2;
                j13 = j11;
                s0A0 = c6994q.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p308oi.p() { // from class: com.apple.mediaservices.amsuikit.ui.components.o
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            int iIntValue = ((Integer) obj2).intValue();
                            String str = text;
                            X x10 = baseStyle;
                            int i23 = i11;
                            int i24 = i12;
                            return AutoSizeTextKt.AutoSizeText_Xh_q3k0$lambda$0(str, x10, f10, i10, iVar4, hVar3, j13, i23, i24, (InterfaceC6988n) obj, iIntValue);
                        }
                    };
                }
            }
            i13 |= 1572864;
            j11 = j10;
            i22 = i13;
            if ((599187 & i22) == 599186) {
                if (i16 != 0) {
                    iVar3 = O0.i.a.f14365a;
                } else {
                    iVar3 = iVar2;
                }
                if (i18 != 0) {
                    hVar2 = null;
                }
                if (i20 != 0) {
                    j12 = C2558y.f23311i;
                } else {
                    j12 = j11;
                }
                j11 = j12;
                O0.i iVar111110 = iVar3;
                c6994q = c6994qI;
                C2093u.a(iVar111110, null, H0.i.c(2129364244, true, new p308oi.q<InterfaceC2095v, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                    @Override // p308oi.q
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2095v interfaceC2095v, InterfaceC6988n interfaceC6988n2, Integer num) {
                        invoke(interfaceC2095v, interfaceC6988n2, num.intValue());
                        return Unit.f62964a;
                    }

                    public final void invoke(InterfaceC2095v BoxWithConstraints, InterfaceC6988n interfaceC6988n2, int i23) {
                        int i24;
                        kotlin.jvm.internal.l.g(BoxWithConstraints, "$this$BoxWithConstraints");
                        if ((i23 & 6) == 0) {
                            i24 = i23 | (interfaceC6988n2.O(BoxWithConstraints) ? 4 : 2);
                        } else {
                            i24 = i23;
                        }
                        if ((i24 & 19) == 18 && interfaceC6988n2.j()) {
                            interfaceC6988n2.I();
                            return;
                        }
                        T tA = U.a(interfaceC6988n2);
                        interfaceC6988n2.P(-1224400529);
                        boolean zO = interfaceC6988n2.O(text) | interfaceC6988n2.O(baseStyle) | interfaceC6988n2.d(f11) | interfaceC6988n2.e(i14) | interfaceC6988n2.O(iVar3);
                        String str = text;
                        X xScale = baseStyle;
                        int i25 = i14;
                        float f12 = f11;
                        Object objA = interfaceC6988n2.A();
                        if (zO || objA == InterfaceC6988n.a.f86081a) {
                            if (T.a(tA, str, xScale, 0, BoxWithConstraints.c(), 988).f86314b.f86402f > i25) {
                                xScale = AMSUIKitTypographyKt.scale(xScale, f12);
                            }
                            interfaceC6988n2.t(xScale);
                            objA = xScale;
                        }
                        interfaceC6988n2.J();
                        S5.b(text, iVar3, j12, 0L, null, null, null, 0L, null, hVar2, 0L, 0, false, 0, 0, null, (X) objA, interfaceC6988n2, 0, 0, 130040);
                    }
                }, c6994qI), c6994q, ((i22 >> 12) & 14) | 3072, 6);
                iVar4 = iVar111110;
            } else {
                if (i16 != 0) {
                    iVar3 = O0.i.a.f14365a;
                } else {
                    iVar3 = iVar2;
                }
                if (i18 != 0) {
                    hVar2 = null;
                }
                if (i20 != 0) {
                    j12 = C2558y.f23311i;
                } else {
                    j12 = j11;
                }
                j11 = j12;
                O0.i iVar111111 = iVar3;
                c6994q = c6994qI;
                C2093u.a(iVar111111, null, H0.i.c(2129364244, true, new p308oi.q<InterfaceC2095v, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                    @Override // p308oi.q
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2095v interfaceC2095v, InterfaceC6988n interfaceC6988n2, Integer num) {
                        invoke(interfaceC2095v, interfaceC6988n2, num.intValue());
                        return Unit.f62964a;
                    }

                    public final void invoke(InterfaceC2095v BoxWithConstraints, InterfaceC6988n interfaceC6988n2, int i23) {
                        int i24;
                        kotlin.jvm.internal.l.g(BoxWithConstraints, "$this$BoxWithConstraints");
                        if ((i23 & 6) == 0) {
                            i24 = i23 | (interfaceC6988n2.O(BoxWithConstraints) ? 4 : 2);
                        } else {
                            i24 = i23;
                        }
                        if ((i24 & 19) == 18 && interfaceC6988n2.j()) {
                            interfaceC6988n2.I();
                            return;
                        }
                        T tA = U.a(interfaceC6988n2);
                        interfaceC6988n2.P(-1224400529);
                        boolean zO = interfaceC6988n2.O(text) | interfaceC6988n2.O(baseStyle) | interfaceC6988n2.d(f11) | interfaceC6988n2.e(i14) | interfaceC6988n2.O(iVar3);
                        String str = text;
                        X xScale = baseStyle;
                        int i25 = i14;
                        float f12 = f11;
                        Object objA = interfaceC6988n2.A();
                        if (zO || objA == InterfaceC6988n.a.f86081a) {
                            if (T.a(tA, str, xScale, 0, BoxWithConstraints.c(), 988).f86314b.f86402f > i25) {
                                xScale = AMSUIKitTypographyKt.scale(xScale, f12);
                            }
                            interfaceC6988n2.t(xScale);
                            objA = xScale;
                        }
                        interfaceC6988n2.J();
                        S5.b(text, iVar3, j12, 0L, null, null, null, 0L, null, hVar2, 0L, 0, false, 0, 0, null, (X) objA, interfaceC6988n2, 0, 0, 130040);
                    }
                }, c6994qI), c6994q, ((i22 >> 12) & 14) | 3072, 6);
                iVar4 = iVar111111;
            }
            hVar3 = hVar2;
            j13 = j11;
            s0A0 = c6994q.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p308oi.p() { // from class: com.apple.mediaservices.amsuikit.ui.components.o
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        int iIntValue = ((Integer) obj2).intValue();
                        String str = text;
                        X x10 = baseStyle;
                        int i23 = i11;
                        int i24 = i12;
                        return AutoSizeTextKt.AutoSizeText_Xh_q3k0$lambda$0(str, x10, f10, i10, iVar4, hVar3, j13, i23, i24, (InterfaceC6988n) obj, iIntValue);
                    }
                };
            }
        }
        i13 |= 3072;
        i14 = i10;
        i16 = i12 & 16;
        if (i16 != 0) {
            if ((i11 & 24576) == 0) {
                iVar2 = iVar;
                if (c6994qI.O(iVar2)) {
                    i17 = com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                } else {
                    i17 = com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
                }
                i13 |= i17;
            }
            i18 = i12 & 32;
            if (i18 != 0) {
                if ((196608 & i11) == 0) {
                    hVar2 = hVar;
                    if (c6994qI.O(hVar2)) {
                        i19 = 131072;
                    } else {
                        i19 = com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    }
                    i13 |= i19;
                }
                i20 = i12 & 64;
                if (i20 != 0) {
                    if ((1572864 & i11) == 0) {
                        j11 = j10;
                        if (c6994qI.f(j11)) {
                            i21 = 1048576;
                        } else {
                            i21 = 524288;
                        }
                        i13 |= i21;
                    }
                    i22 = i13;
                    if ((599187 & i22) == 599186) {
                        if (i16 != 0) {
                            iVar3 = O0.i.a.f14365a;
                        } else {
                            iVar3 = iVar2;
                        }
                        if (i18 != 0) {
                            hVar2 = null;
                        }
                        if (i20 != 0) {
                            j12 = C2558y.f23311i;
                        } else {
                            j12 = j11;
                        }
                        j11 = j12;
                        O0.i iVar111112 = iVar3;
                        c6994q = c6994qI;
                        C2093u.a(iVar111112, null, H0.i.c(2129364244, true, new p308oi.q<InterfaceC2095v, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                            @Override // p308oi.q
                            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2095v interfaceC2095v, InterfaceC6988n interfaceC6988n2, Integer num) {
                                invoke(interfaceC2095v, interfaceC6988n2, num.intValue());
                                return Unit.f62964a;
                            }

                            public final void invoke(InterfaceC2095v BoxWithConstraints, InterfaceC6988n interfaceC6988n2, int i23) {
                                int i24;
                                kotlin.jvm.internal.l.g(BoxWithConstraints, "$this$BoxWithConstraints");
                                if ((i23 & 6) == 0) {
                                    i24 = i23 | (interfaceC6988n2.O(BoxWithConstraints) ? 4 : 2);
                                } else {
                                    i24 = i23;
                                }
                                if ((i24 & 19) == 18 && interfaceC6988n2.j()) {
                                    interfaceC6988n2.I();
                                    return;
                                }
                                T tA = U.a(interfaceC6988n2);
                                interfaceC6988n2.P(-1224400529);
                                boolean zO = interfaceC6988n2.O(text) | interfaceC6988n2.O(baseStyle) | interfaceC6988n2.d(f11) | interfaceC6988n2.e(i14) | interfaceC6988n2.O(iVar3);
                                String str = text;
                                X xScale = baseStyle;
                                int i25 = i14;
                                float f12 = f11;
                                Object objA = interfaceC6988n2.A();
                                if (zO || objA == InterfaceC6988n.a.f86081a) {
                                    if (T.a(tA, str, xScale, 0, BoxWithConstraints.c(), 988).f86314b.f86402f > i25) {
                                        xScale = AMSUIKitTypographyKt.scale(xScale, f12);
                                    }
                                    interfaceC6988n2.t(xScale);
                                    objA = xScale;
                                }
                                interfaceC6988n2.J();
                                S5.b(text, iVar3, j12, 0L, null, null, null, 0L, null, hVar2, 0L, 0, false, 0, 0, null, (X) objA, interfaceC6988n2, 0, 0, 130040);
                            }
                        }, c6994qI), c6994q, ((i22 >> 12) & 14) | 3072, 6);
                        iVar4 = iVar111112;
                    } else {
                        if (i16 != 0) {
                            iVar3 = O0.i.a.f14365a;
                        } else {
                            iVar3 = iVar2;
                        }
                        if (i18 != 0) {
                            hVar2 = null;
                        }
                        if (i20 != 0) {
                            j12 = C2558y.f23311i;
                        } else {
                            j12 = j11;
                        }
                        j11 = j12;
                        O0.i iVar111113 = iVar3;
                        c6994q = c6994qI;
                        C2093u.a(iVar111113, null, H0.i.c(2129364244, true, new p308oi.q<InterfaceC2095v, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                            @Override // p308oi.q
                            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2095v interfaceC2095v, InterfaceC6988n interfaceC6988n2, Integer num) {
                                invoke(interfaceC2095v, interfaceC6988n2, num.intValue());
                                return Unit.f62964a;
                            }

                            public final void invoke(InterfaceC2095v BoxWithConstraints, InterfaceC6988n interfaceC6988n2, int i23) {
                                int i24;
                                kotlin.jvm.internal.l.g(BoxWithConstraints, "$this$BoxWithConstraints");
                                if ((i23 & 6) == 0) {
                                    i24 = i23 | (interfaceC6988n2.O(BoxWithConstraints) ? 4 : 2);
                                } else {
                                    i24 = i23;
                                }
                                if ((i24 & 19) == 18 && interfaceC6988n2.j()) {
                                    interfaceC6988n2.I();
                                    return;
                                }
                                T tA = U.a(interfaceC6988n2);
                                interfaceC6988n2.P(-1224400529);
                                boolean zO = interfaceC6988n2.O(text) | interfaceC6988n2.O(baseStyle) | interfaceC6988n2.d(f11) | interfaceC6988n2.e(i14) | interfaceC6988n2.O(iVar3);
                                String str = text;
                                X xScale = baseStyle;
                                int i25 = i14;
                                float f12 = f11;
                                Object objA = interfaceC6988n2.A();
                                if (zO || objA == InterfaceC6988n.a.f86081a) {
                                    if (T.a(tA, str, xScale, 0, BoxWithConstraints.c(), 988).f86314b.f86402f > i25) {
                                        xScale = AMSUIKitTypographyKt.scale(xScale, f12);
                                    }
                                    interfaceC6988n2.t(xScale);
                                    objA = xScale;
                                }
                                interfaceC6988n2.J();
                                S5.b(text, iVar3, j12, 0L, null, null, null, 0L, null, hVar2, 0L, 0, false, 0, 0, null, (X) objA, interfaceC6988n2, 0, 0, 130040);
                            }
                        }, c6994qI), c6994q, ((i22 >> 12) & 14) | 3072, 6);
                        iVar4 = iVar111113;
                    }
                    hVar3 = hVar2;
                    j13 = j11;
                    s0A0 = c6994q.a0();
                    if (s0A0 != null) {
                        s0A0.f85921d = new p308oi.p() { // from class: com.apple.mediaservices.amsuikit.ui.components.o
                            @Override // p308oi.p
                            public final Object invoke(Object obj, Object obj2) {
                                int iIntValue = ((Integer) obj2).intValue();
                                String str = text;
                                X x10 = baseStyle;
                                int i23 = i11;
                                int i24 = i12;
                                return AutoSizeTextKt.AutoSizeText_Xh_q3k0$lambda$0(str, x10, f10, i10, iVar4, hVar3, j13, i23, i24, (InterfaceC6988n) obj, iIntValue);
                            }
                        };
                    }
                }
                i13 |= 1572864;
                j11 = j10;
                i22 = i13;
                if ((599187 & i22) == 599186) {
                    if (i16 != 0) {
                        iVar3 = O0.i.a.f14365a;
                    } else {
                        iVar3 = iVar2;
                    }
                    if (i18 != 0) {
                        hVar2 = null;
                    }
                    if (i20 != 0) {
                        j12 = C2558y.f23311i;
                    } else {
                        j12 = j11;
                    }
                    j11 = j12;
                    O0.i iVar111114 = iVar3;
                    c6994q = c6994qI;
                    C2093u.a(iVar111114, null, H0.i.c(2129364244, true, new p308oi.q<InterfaceC2095v, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                        @Override // p308oi.q
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2095v interfaceC2095v, InterfaceC6988n interfaceC6988n2, Integer num) {
                            invoke(interfaceC2095v, interfaceC6988n2, num.intValue());
                            return Unit.f62964a;
                        }

                        public final void invoke(InterfaceC2095v BoxWithConstraints, InterfaceC6988n interfaceC6988n2, int i23) {
                            int i24;
                            kotlin.jvm.internal.l.g(BoxWithConstraints, "$this$BoxWithConstraints");
                            if ((i23 & 6) == 0) {
                                i24 = i23 | (interfaceC6988n2.O(BoxWithConstraints) ? 4 : 2);
                            } else {
                                i24 = i23;
                            }
                            if ((i24 & 19) == 18 && interfaceC6988n2.j()) {
                                interfaceC6988n2.I();
                                return;
                            }
                            T tA = U.a(interfaceC6988n2);
                            interfaceC6988n2.P(-1224400529);
                            boolean zO = interfaceC6988n2.O(text) | interfaceC6988n2.O(baseStyle) | interfaceC6988n2.d(f11) | interfaceC6988n2.e(i14) | interfaceC6988n2.O(iVar3);
                            String str = text;
                            X xScale = baseStyle;
                            int i25 = i14;
                            float f12 = f11;
                            Object objA = interfaceC6988n2.A();
                            if (zO || objA == InterfaceC6988n.a.f86081a) {
                                if (T.a(tA, str, xScale, 0, BoxWithConstraints.c(), 988).f86314b.f86402f > i25) {
                                    xScale = AMSUIKitTypographyKt.scale(xScale, f12);
                                }
                                interfaceC6988n2.t(xScale);
                                objA = xScale;
                            }
                            interfaceC6988n2.J();
                            S5.b(text, iVar3, j12, 0L, null, null, null, 0L, null, hVar2, 0L, 0, false, 0, 0, null, (X) objA, interfaceC6988n2, 0, 0, 130040);
                        }
                    }, c6994qI), c6994q, ((i22 >> 12) & 14) | 3072, 6);
                    iVar4 = iVar111114;
                } else {
                    if (i16 != 0) {
                        iVar3 = O0.i.a.f14365a;
                    } else {
                        iVar3 = iVar2;
                    }
                    if (i18 != 0) {
                        hVar2 = null;
                    }
                    if (i20 != 0) {
                        j12 = C2558y.f23311i;
                    } else {
                        j12 = j11;
                    }
                    j11 = j12;
                    O0.i iVar111115 = iVar3;
                    c6994q = c6994qI;
                    C2093u.a(iVar111115, null, H0.i.c(2129364244, true, new p308oi.q<InterfaceC2095v, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                        @Override // p308oi.q
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2095v interfaceC2095v, InterfaceC6988n interfaceC6988n2, Integer num) {
                            invoke(interfaceC2095v, interfaceC6988n2, num.intValue());
                            return Unit.f62964a;
                        }

                        public final void invoke(InterfaceC2095v BoxWithConstraints, InterfaceC6988n interfaceC6988n2, int i23) {
                            int i24;
                            kotlin.jvm.internal.l.g(BoxWithConstraints, "$this$BoxWithConstraints");
                            if ((i23 & 6) == 0) {
                                i24 = i23 | (interfaceC6988n2.O(BoxWithConstraints) ? 4 : 2);
                            } else {
                                i24 = i23;
                            }
                            if ((i24 & 19) == 18 && interfaceC6988n2.j()) {
                                interfaceC6988n2.I();
                                return;
                            }
                            T tA = U.a(interfaceC6988n2);
                            interfaceC6988n2.P(-1224400529);
                            boolean zO = interfaceC6988n2.O(text) | interfaceC6988n2.O(baseStyle) | interfaceC6988n2.d(f11) | interfaceC6988n2.e(i14) | interfaceC6988n2.O(iVar3);
                            String str = text;
                            X xScale = baseStyle;
                            int i25 = i14;
                            float f12 = f11;
                            Object objA = interfaceC6988n2.A();
                            if (zO || objA == InterfaceC6988n.a.f86081a) {
                                if (T.a(tA, str, xScale, 0, BoxWithConstraints.c(), 988).f86314b.f86402f > i25) {
                                    xScale = AMSUIKitTypographyKt.scale(xScale, f12);
                                }
                                interfaceC6988n2.t(xScale);
                                objA = xScale;
                            }
                            interfaceC6988n2.J();
                            S5.b(text, iVar3, j12, 0L, null, null, null, 0L, null, hVar2, 0L, 0, false, 0, 0, null, (X) objA, interfaceC6988n2, 0, 0, 130040);
                        }
                    }, c6994qI), c6994q, ((i22 >> 12) & 14) | 3072, 6);
                    iVar4 = iVar111115;
                }
                hVar3 = hVar2;
                j13 = j11;
                s0A0 = c6994q.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p308oi.p() { // from class: com.apple.mediaservices.amsuikit.ui.components.o
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            int iIntValue = ((Integer) obj2).intValue();
                            String str = text;
                            X x10 = baseStyle;
                            int i23 = i11;
                            int i24 = i12;
                            return AutoSizeTextKt.AutoSizeText_Xh_q3k0$lambda$0(str, x10, f10, i10, iVar4, hVar3, j13, i23, i24, (InterfaceC6988n) obj, iIntValue);
                        }
                    };
                }
            }
            i13 |= 196608;
            hVar2 = hVar;
            i20 = i12 & 64;
            if (i20 != 0) {
                if ((1572864 & i11) == 0) {
                    j11 = j10;
                    if (c6994qI.f(j11)) {
                        i21 = 1048576;
                    } else {
                        i21 = 524288;
                    }
                    i13 |= i21;
                }
                i22 = i13;
                if ((599187 & i22) == 599186) {
                    if (i16 != 0) {
                        iVar3 = O0.i.a.f14365a;
                    } else {
                        iVar3 = iVar2;
                    }
                    if (i18 != 0) {
                        hVar2 = null;
                    }
                    if (i20 != 0) {
                        j12 = C2558y.f23311i;
                    } else {
                        j12 = j11;
                    }
                    j11 = j12;
                    O0.i iVar111116 = iVar3;
                    c6994q = c6994qI;
                    C2093u.a(iVar111116, null, H0.i.c(2129364244, true, new p308oi.q<InterfaceC2095v, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                        @Override // p308oi.q
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2095v interfaceC2095v, InterfaceC6988n interfaceC6988n2, Integer num) {
                            invoke(interfaceC2095v, interfaceC6988n2, num.intValue());
                            return Unit.f62964a;
                        }

                        public final void invoke(InterfaceC2095v BoxWithConstraints, InterfaceC6988n interfaceC6988n2, int i23) {
                            int i24;
                            kotlin.jvm.internal.l.g(BoxWithConstraints, "$this$BoxWithConstraints");
                            if ((i23 & 6) == 0) {
                                i24 = i23 | (interfaceC6988n2.O(BoxWithConstraints) ? 4 : 2);
                            } else {
                                i24 = i23;
                            }
                            if ((i24 & 19) == 18 && interfaceC6988n2.j()) {
                                interfaceC6988n2.I();
                                return;
                            }
                            T tA = U.a(interfaceC6988n2);
                            interfaceC6988n2.P(-1224400529);
                            boolean zO = interfaceC6988n2.O(text) | interfaceC6988n2.O(baseStyle) | interfaceC6988n2.d(f11) | interfaceC6988n2.e(i14) | interfaceC6988n2.O(iVar3);
                            String str = text;
                            X xScale = baseStyle;
                            int i25 = i14;
                            float f12 = f11;
                            Object objA = interfaceC6988n2.A();
                            if (zO || objA == InterfaceC6988n.a.f86081a) {
                                if (T.a(tA, str, xScale, 0, BoxWithConstraints.c(), 988).f86314b.f86402f > i25) {
                                    xScale = AMSUIKitTypographyKt.scale(xScale, f12);
                                }
                                interfaceC6988n2.t(xScale);
                                objA = xScale;
                            }
                            interfaceC6988n2.J();
                            S5.b(text, iVar3, j12, 0L, null, null, null, 0L, null, hVar2, 0L, 0, false, 0, 0, null, (X) objA, interfaceC6988n2, 0, 0, 130040);
                        }
                    }, c6994qI), c6994q, ((i22 >> 12) & 14) | 3072, 6);
                    iVar4 = iVar111116;
                } else {
                    if (i16 != 0) {
                        iVar3 = O0.i.a.f14365a;
                    } else {
                        iVar3 = iVar2;
                    }
                    if (i18 != 0) {
                        hVar2 = null;
                    }
                    if (i20 != 0) {
                        j12 = C2558y.f23311i;
                    } else {
                        j12 = j11;
                    }
                    j11 = j12;
                    O0.i iVar111117 = iVar3;
                    c6994q = c6994qI;
                    C2093u.a(iVar111117, null, H0.i.c(2129364244, true, new p308oi.q<InterfaceC2095v, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                        @Override // p308oi.q
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2095v interfaceC2095v, InterfaceC6988n interfaceC6988n2, Integer num) {
                            invoke(interfaceC2095v, interfaceC6988n2, num.intValue());
                            return Unit.f62964a;
                        }

                        public final void invoke(InterfaceC2095v BoxWithConstraints, InterfaceC6988n interfaceC6988n2, int i23) {
                            int i24;
                            kotlin.jvm.internal.l.g(BoxWithConstraints, "$this$BoxWithConstraints");
                            if ((i23 & 6) == 0) {
                                i24 = i23 | (interfaceC6988n2.O(BoxWithConstraints) ? 4 : 2);
                            } else {
                                i24 = i23;
                            }
                            if ((i24 & 19) == 18 && interfaceC6988n2.j()) {
                                interfaceC6988n2.I();
                                return;
                            }
                            T tA = U.a(interfaceC6988n2);
                            interfaceC6988n2.P(-1224400529);
                            boolean zO = interfaceC6988n2.O(text) | interfaceC6988n2.O(baseStyle) | interfaceC6988n2.d(f11) | interfaceC6988n2.e(i14) | interfaceC6988n2.O(iVar3);
                            String str = text;
                            X xScale = baseStyle;
                            int i25 = i14;
                            float f12 = f11;
                            Object objA = interfaceC6988n2.A();
                            if (zO || objA == InterfaceC6988n.a.f86081a) {
                                if (T.a(tA, str, xScale, 0, BoxWithConstraints.c(), 988).f86314b.f86402f > i25) {
                                    xScale = AMSUIKitTypographyKt.scale(xScale, f12);
                                }
                                interfaceC6988n2.t(xScale);
                                objA = xScale;
                            }
                            interfaceC6988n2.J();
                            S5.b(text, iVar3, j12, 0L, null, null, null, 0L, null, hVar2, 0L, 0, false, 0, 0, null, (X) objA, interfaceC6988n2, 0, 0, 130040);
                        }
                    }, c6994qI), c6994q, ((i22 >> 12) & 14) | 3072, 6);
                    iVar4 = iVar111117;
                }
                hVar3 = hVar2;
                j13 = j11;
                s0A0 = c6994q.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p308oi.p() { // from class: com.apple.mediaservices.amsuikit.ui.components.o
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            int iIntValue = ((Integer) obj2).intValue();
                            String str = text;
                            X x10 = baseStyle;
                            int i23 = i11;
                            int i24 = i12;
                            return AutoSizeTextKt.AutoSizeText_Xh_q3k0$lambda$0(str, x10, f10, i10, iVar4, hVar3, j13, i23, i24, (InterfaceC6988n) obj, iIntValue);
                        }
                    };
                }
            }
            i13 |= 1572864;
            j11 = j10;
            i22 = i13;
            if ((599187 & i22) == 599186) {
                if (i16 != 0) {
                    iVar3 = O0.i.a.f14365a;
                } else {
                    iVar3 = iVar2;
                }
                if (i18 != 0) {
                    hVar2 = null;
                }
                if (i20 != 0) {
                    j12 = C2558y.f23311i;
                } else {
                    j12 = j11;
                }
                j11 = j12;
                O0.i iVar111118 = iVar3;
                c6994q = c6994qI;
                C2093u.a(iVar111118, null, H0.i.c(2129364244, true, new p308oi.q<InterfaceC2095v, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                    @Override // p308oi.q
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2095v interfaceC2095v, InterfaceC6988n interfaceC6988n2, Integer num) {
                        invoke(interfaceC2095v, interfaceC6988n2, num.intValue());
                        return Unit.f62964a;
                    }

                    public final void invoke(InterfaceC2095v BoxWithConstraints, InterfaceC6988n interfaceC6988n2, int i23) {
                        int i24;
                        kotlin.jvm.internal.l.g(BoxWithConstraints, "$this$BoxWithConstraints");
                        if ((i23 & 6) == 0) {
                            i24 = i23 | (interfaceC6988n2.O(BoxWithConstraints) ? 4 : 2);
                        } else {
                            i24 = i23;
                        }
                        if ((i24 & 19) == 18 && interfaceC6988n2.j()) {
                            interfaceC6988n2.I();
                            return;
                        }
                        T tA = U.a(interfaceC6988n2);
                        interfaceC6988n2.P(-1224400529);
                        boolean zO = interfaceC6988n2.O(text) | interfaceC6988n2.O(baseStyle) | interfaceC6988n2.d(f11) | interfaceC6988n2.e(i14) | interfaceC6988n2.O(iVar3);
                        String str = text;
                        X xScale = baseStyle;
                        int i25 = i14;
                        float f12 = f11;
                        Object objA = interfaceC6988n2.A();
                        if (zO || objA == InterfaceC6988n.a.f86081a) {
                            if (T.a(tA, str, xScale, 0, BoxWithConstraints.c(), 988).f86314b.f86402f > i25) {
                                xScale = AMSUIKitTypographyKt.scale(xScale, f12);
                            }
                            interfaceC6988n2.t(xScale);
                            objA = xScale;
                        }
                        interfaceC6988n2.J();
                        S5.b(text, iVar3, j12, 0L, null, null, null, 0L, null, hVar2, 0L, 0, false, 0, 0, null, (X) objA, interfaceC6988n2, 0, 0, 130040);
                    }
                }, c6994qI), c6994q, ((i22 >> 12) & 14) | 3072, 6);
                iVar4 = iVar111118;
            } else {
                if (i16 != 0) {
                    iVar3 = O0.i.a.f14365a;
                } else {
                    iVar3 = iVar2;
                }
                if (i18 != 0) {
                    hVar2 = null;
                }
                if (i20 != 0) {
                    j12 = C2558y.f23311i;
                } else {
                    j12 = j11;
                }
                j11 = j12;
                O0.i iVar111119 = iVar3;
                c6994q = c6994qI;
                C2093u.a(iVar111119, null, H0.i.c(2129364244, true, new p308oi.q<InterfaceC2095v, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                    @Override // p308oi.q
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2095v interfaceC2095v, InterfaceC6988n interfaceC6988n2, Integer num) {
                        invoke(interfaceC2095v, interfaceC6988n2, num.intValue());
                        return Unit.f62964a;
                    }

                    public final void invoke(InterfaceC2095v BoxWithConstraints, InterfaceC6988n interfaceC6988n2, int i23) {
                        int i24;
                        kotlin.jvm.internal.l.g(BoxWithConstraints, "$this$BoxWithConstraints");
                        if ((i23 & 6) == 0) {
                            i24 = i23 | (interfaceC6988n2.O(BoxWithConstraints) ? 4 : 2);
                        } else {
                            i24 = i23;
                        }
                        if ((i24 & 19) == 18 && interfaceC6988n2.j()) {
                            interfaceC6988n2.I();
                            return;
                        }
                        T tA = U.a(interfaceC6988n2);
                        interfaceC6988n2.P(-1224400529);
                        boolean zO = interfaceC6988n2.O(text) | interfaceC6988n2.O(baseStyle) | interfaceC6988n2.d(f11) | interfaceC6988n2.e(i14) | interfaceC6988n2.O(iVar3);
                        String str = text;
                        X xScale = baseStyle;
                        int i25 = i14;
                        float f12 = f11;
                        Object objA = interfaceC6988n2.A();
                        if (zO || objA == InterfaceC6988n.a.f86081a) {
                            if (T.a(tA, str, xScale, 0, BoxWithConstraints.c(), 988).f86314b.f86402f > i25) {
                                xScale = AMSUIKitTypographyKt.scale(xScale, f12);
                            }
                            interfaceC6988n2.t(xScale);
                            objA = xScale;
                        }
                        interfaceC6988n2.J();
                        S5.b(text, iVar3, j12, 0L, null, null, null, 0L, null, hVar2, 0L, 0, false, 0, 0, null, (X) objA, interfaceC6988n2, 0, 0, 130040);
                    }
                }, c6994qI), c6994q, ((i22 >> 12) & 14) | 3072, 6);
                iVar4 = iVar111119;
            }
            hVar3 = hVar2;
            j13 = j11;
            s0A0 = c6994q.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p308oi.p() { // from class: com.apple.mediaservices.amsuikit.ui.components.o
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        int iIntValue = ((Integer) obj2).intValue();
                        String str = text;
                        X x10 = baseStyle;
                        int i23 = i11;
                        int i24 = i12;
                        return AutoSizeTextKt.AutoSizeText_Xh_q3k0$lambda$0(str, x10, f10, i10, iVar4, hVar3, j13, i23, i24, (InterfaceC6988n) obj, iIntValue);
                    }
                };
            }
        }
        i13 |= 24576;
        iVar2 = iVar;
        i18 = i12 & 32;
        if (i18 != 0) {
            if ((196608 & i11) == 0) {
                hVar2 = hVar;
                if (c6994qI.O(hVar2)) {
                    i19 = 131072;
                } else {
                    i19 = com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
                }
                i13 |= i19;
            }
            i20 = i12 & 64;
            if (i20 != 0) {
                if ((1572864 & i11) == 0) {
                    j11 = j10;
                    if (c6994qI.f(j11)) {
                        i21 = 1048576;
                    } else {
                        i21 = 524288;
                    }
                    i13 |= i21;
                }
                i22 = i13;
                if ((599187 & i22) == 599186) {
                    if (i16 != 0) {
                        iVar3 = O0.i.a.f14365a;
                    } else {
                        iVar3 = iVar2;
                    }
                    if (i18 != 0) {
                        hVar2 = null;
                    }
                    if (i20 != 0) {
                        j12 = C2558y.f23311i;
                    } else {
                        j12 = j11;
                    }
                    j11 = j12;
                    O0.i iVar1111110 = iVar3;
                    c6994q = c6994qI;
                    C2093u.a(iVar1111110, null, H0.i.c(2129364244, true, new p308oi.q<InterfaceC2095v, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                        @Override // p308oi.q
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2095v interfaceC2095v, InterfaceC6988n interfaceC6988n2, Integer num) {
                            invoke(interfaceC2095v, interfaceC6988n2, num.intValue());
                            return Unit.f62964a;
                        }

                        public final void invoke(InterfaceC2095v BoxWithConstraints, InterfaceC6988n interfaceC6988n2, int i23) {
                            int i24;
                            kotlin.jvm.internal.l.g(BoxWithConstraints, "$this$BoxWithConstraints");
                            if ((i23 & 6) == 0) {
                                i24 = i23 | (interfaceC6988n2.O(BoxWithConstraints) ? 4 : 2);
                            } else {
                                i24 = i23;
                            }
                            if ((i24 & 19) == 18 && interfaceC6988n2.j()) {
                                interfaceC6988n2.I();
                                return;
                            }
                            T tA = U.a(interfaceC6988n2);
                            interfaceC6988n2.P(-1224400529);
                            boolean zO = interfaceC6988n2.O(text) | interfaceC6988n2.O(baseStyle) | interfaceC6988n2.d(f11) | interfaceC6988n2.e(i14) | interfaceC6988n2.O(iVar3);
                            String str = text;
                            X xScale = baseStyle;
                            int i25 = i14;
                            float f12 = f11;
                            Object objA = interfaceC6988n2.A();
                            if (zO || objA == InterfaceC6988n.a.f86081a) {
                                if (T.a(tA, str, xScale, 0, BoxWithConstraints.c(), 988).f86314b.f86402f > i25) {
                                    xScale = AMSUIKitTypographyKt.scale(xScale, f12);
                                }
                                interfaceC6988n2.t(xScale);
                                objA = xScale;
                            }
                            interfaceC6988n2.J();
                            S5.b(text, iVar3, j12, 0L, null, null, null, 0L, null, hVar2, 0L, 0, false, 0, 0, null, (X) objA, interfaceC6988n2, 0, 0, 130040);
                        }
                    }, c6994qI), c6994q, ((i22 >> 12) & 14) | 3072, 6);
                    iVar4 = iVar1111110;
                } else {
                    if (i16 != 0) {
                        iVar3 = O0.i.a.f14365a;
                    } else {
                        iVar3 = iVar2;
                    }
                    if (i18 != 0) {
                        hVar2 = null;
                    }
                    if (i20 != 0) {
                        j12 = C2558y.f23311i;
                    } else {
                        j12 = j11;
                    }
                    j11 = j12;
                    O0.i iVar1111111 = iVar3;
                    c6994q = c6994qI;
                    C2093u.a(iVar1111111, null, H0.i.c(2129364244, true, new p308oi.q<InterfaceC2095v, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                        @Override // p308oi.q
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2095v interfaceC2095v, InterfaceC6988n interfaceC6988n2, Integer num) {
                            invoke(interfaceC2095v, interfaceC6988n2, num.intValue());
                            return Unit.f62964a;
                        }

                        public final void invoke(InterfaceC2095v BoxWithConstraints, InterfaceC6988n interfaceC6988n2, int i23) {
                            int i24;
                            kotlin.jvm.internal.l.g(BoxWithConstraints, "$this$BoxWithConstraints");
                            if ((i23 & 6) == 0) {
                                i24 = i23 | (interfaceC6988n2.O(BoxWithConstraints) ? 4 : 2);
                            } else {
                                i24 = i23;
                            }
                            if ((i24 & 19) == 18 && interfaceC6988n2.j()) {
                                interfaceC6988n2.I();
                                return;
                            }
                            T tA = U.a(interfaceC6988n2);
                            interfaceC6988n2.P(-1224400529);
                            boolean zO = interfaceC6988n2.O(text) | interfaceC6988n2.O(baseStyle) | interfaceC6988n2.d(f11) | interfaceC6988n2.e(i14) | interfaceC6988n2.O(iVar3);
                            String str = text;
                            X xScale = baseStyle;
                            int i25 = i14;
                            float f12 = f11;
                            Object objA = interfaceC6988n2.A();
                            if (zO || objA == InterfaceC6988n.a.f86081a) {
                                if (T.a(tA, str, xScale, 0, BoxWithConstraints.c(), 988).f86314b.f86402f > i25) {
                                    xScale = AMSUIKitTypographyKt.scale(xScale, f12);
                                }
                                interfaceC6988n2.t(xScale);
                                objA = xScale;
                            }
                            interfaceC6988n2.J();
                            S5.b(text, iVar3, j12, 0L, null, null, null, 0L, null, hVar2, 0L, 0, false, 0, 0, null, (X) objA, interfaceC6988n2, 0, 0, 130040);
                        }
                    }, c6994qI), c6994q, ((i22 >> 12) & 14) | 3072, 6);
                    iVar4 = iVar1111111;
                }
                hVar3 = hVar2;
                j13 = j11;
                s0A0 = c6994q.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p308oi.p() { // from class: com.apple.mediaservices.amsuikit.ui.components.o
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            int iIntValue = ((Integer) obj2).intValue();
                            String str = text;
                            X x10 = baseStyle;
                            int i23 = i11;
                            int i24 = i12;
                            return AutoSizeTextKt.AutoSizeText_Xh_q3k0$lambda$0(str, x10, f10, i10, iVar4, hVar3, j13, i23, i24, (InterfaceC6988n) obj, iIntValue);
                        }
                    };
                }
            }
            i13 |= 1572864;
            j11 = j10;
            i22 = i13;
            if ((599187 & i22) == 599186) {
                if (i16 != 0) {
                    iVar3 = O0.i.a.f14365a;
                } else {
                    iVar3 = iVar2;
                }
                if (i18 != 0) {
                    hVar2 = null;
                }
                if (i20 != 0) {
                    j12 = C2558y.f23311i;
                } else {
                    j12 = j11;
                }
                j11 = j12;
                O0.i iVar1111112 = iVar3;
                c6994q = c6994qI;
                C2093u.a(iVar1111112, null, H0.i.c(2129364244, true, new p308oi.q<InterfaceC2095v, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                    @Override // p308oi.q
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2095v interfaceC2095v, InterfaceC6988n interfaceC6988n2, Integer num) {
                        invoke(interfaceC2095v, interfaceC6988n2, num.intValue());
                        return Unit.f62964a;
                    }

                    public final void invoke(InterfaceC2095v BoxWithConstraints, InterfaceC6988n interfaceC6988n2, int i23) {
                        int i24;
                        kotlin.jvm.internal.l.g(BoxWithConstraints, "$this$BoxWithConstraints");
                        if ((i23 & 6) == 0) {
                            i24 = i23 | (interfaceC6988n2.O(BoxWithConstraints) ? 4 : 2);
                        } else {
                            i24 = i23;
                        }
                        if ((i24 & 19) == 18 && interfaceC6988n2.j()) {
                            interfaceC6988n2.I();
                            return;
                        }
                        T tA = U.a(interfaceC6988n2);
                        interfaceC6988n2.P(-1224400529);
                        boolean zO = interfaceC6988n2.O(text) | interfaceC6988n2.O(baseStyle) | interfaceC6988n2.d(f11) | interfaceC6988n2.e(i14) | interfaceC6988n2.O(iVar3);
                        String str = text;
                        X xScale = baseStyle;
                        int i25 = i14;
                        float f12 = f11;
                        Object objA = interfaceC6988n2.A();
                        if (zO || objA == InterfaceC6988n.a.f86081a) {
                            if (T.a(tA, str, xScale, 0, BoxWithConstraints.c(), 988).f86314b.f86402f > i25) {
                                xScale = AMSUIKitTypographyKt.scale(xScale, f12);
                            }
                            interfaceC6988n2.t(xScale);
                            objA = xScale;
                        }
                        interfaceC6988n2.J();
                        S5.b(text, iVar3, j12, 0L, null, null, null, 0L, null, hVar2, 0L, 0, false, 0, 0, null, (X) objA, interfaceC6988n2, 0, 0, 130040);
                    }
                }, c6994qI), c6994q, ((i22 >> 12) & 14) | 3072, 6);
                iVar4 = iVar1111112;
            } else {
                if (i16 != 0) {
                    iVar3 = O0.i.a.f14365a;
                } else {
                    iVar3 = iVar2;
                }
                if (i18 != 0) {
                    hVar2 = null;
                }
                if (i20 != 0) {
                    j12 = C2558y.f23311i;
                } else {
                    j12 = j11;
                }
                j11 = j12;
                O0.i iVar1111113 = iVar3;
                c6994q = c6994qI;
                C2093u.a(iVar1111113, null, H0.i.c(2129364244, true, new p308oi.q<InterfaceC2095v, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                    @Override // p308oi.q
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2095v interfaceC2095v, InterfaceC6988n interfaceC6988n2, Integer num) {
                        invoke(interfaceC2095v, interfaceC6988n2, num.intValue());
                        return Unit.f62964a;
                    }

                    public final void invoke(InterfaceC2095v BoxWithConstraints, InterfaceC6988n interfaceC6988n2, int i23) {
                        int i24;
                        kotlin.jvm.internal.l.g(BoxWithConstraints, "$this$BoxWithConstraints");
                        if ((i23 & 6) == 0) {
                            i24 = i23 | (interfaceC6988n2.O(BoxWithConstraints) ? 4 : 2);
                        } else {
                            i24 = i23;
                        }
                        if ((i24 & 19) == 18 && interfaceC6988n2.j()) {
                            interfaceC6988n2.I();
                            return;
                        }
                        T tA = U.a(interfaceC6988n2);
                        interfaceC6988n2.P(-1224400529);
                        boolean zO = interfaceC6988n2.O(text) | interfaceC6988n2.O(baseStyle) | interfaceC6988n2.d(f11) | interfaceC6988n2.e(i14) | interfaceC6988n2.O(iVar3);
                        String str = text;
                        X xScale = baseStyle;
                        int i25 = i14;
                        float f12 = f11;
                        Object objA = interfaceC6988n2.A();
                        if (zO || objA == InterfaceC6988n.a.f86081a) {
                            if (T.a(tA, str, xScale, 0, BoxWithConstraints.c(), 988).f86314b.f86402f > i25) {
                                xScale = AMSUIKitTypographyKt.scale(xScale, f12);
                            }
                            interfaceC6988n2.t(xScale);
                            objA = xScale;
                        }
                        interfaceC6988n2.J();
                        S5.b(text, iVar3, j12, 0L, null, null, null, 0L, null, hVar2, 0L, 0, false, 0, 0, null, (X) objA, interfaceC6988n2, 0, 0, 130040);
                    }
                }, c6994qI), c6994q, ((i22 >> 12) & 14) | 3072, 6);
                iVar4 = iVar1111113;
            }
            hVar3 = hVar2;
            j13 = j11;
            s0A0 = c6994q.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p308oi.p() { // from class: com.apple.mediaservices.amsuikit.ui.components.o
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        int iIntValue = ((Integer) obj2).intValue();
                        String str = text;
                        X x10 = baseStyle;
                        int i23 = i11;
                        int i24 = i12;
                        return AutoSizeTextKt.AutoSizeText_Xh_q3k0$lambda$0(str, x10, f10, i10, iVar4, hVar3, j13, i23, i24, (InterfaceC6988n) obj, iIntValue);
                    }
                };
            }
        }
        i13 |= 196608;
        hVar2 = hVar;
        i20 = i12 & 64;
        if (i20 != 0) {
            if ((1572864 & i11) == 0) {
                j11 = j10;
                if (c6994qI.f(j11)) {
                    i21 = 1048576;
                } else {
                    i21 = 524288;
                }
                i13 |= i21;
            }
            i22 = i13;
            if ((599187 & i22) == 599186) {
                if (i16 != 0) {
                    iVar3 = O0.i.a.f14365a;
                } else {
                    iVar3 = iVar2;
                }
                if (i18 != 0) {
                    hVar2 = null;
                }
                if (i20 != 0) {
                    j12 = C2558y.f23311i;
                } else {
                    j12 = j11;
                }
                j11 = j12;
                O0.i iVar1111114 = iVar3;
                c6994q = c6994qI;
                C2093u.a(iVar1111114, null, H0.i.c(2129364244, true, new p308oi.q<InterfaceC2095v, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                    @Override // p308oi.q
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2095v interfaceC2095v, InterfaceC6988n interfaceC6988n2, Integer num) {
                        invoke(interfaceC2095v, interfaceC6988n2, num.intValue());
                        return Unit.f62964a;
                    }

                    public final void invoke(InterfaceC2095v BoxWithConstraints, InterfaceC6988n interfaceC6988n2, int i23) {
                        int i24;
                        kotlin.jvm.internal.l.g(BoxWithConstraints, "$this$BoxWithConstraints");
                        if ((i23 & 6) == 0) {
                            i24 = i23 | (interfaceC6988n2.O(BoxWithConstraints) ? 4 : 2);
                        } else {
                            i24 = i23;
                        }
                        if ((i24 & 19) == 18 && interfaceC6988n2.j()) {
                            interfaceC6988n2.I();
                            return;
                        }
                        T tA = U.a(interfaceC6988n2);
                        interfaceC6988n2.P(-1224400529);
                        boolean zO = interfaceC6988n2.O(text) | interfaceC6988n2.O(baseStyle) | interfaceC6988n2.d(f11) | interfaceC6988n2.e(i14) | interfaceC6988n2.O(iVar3);
                        String str = text;
                        X xScale = baseStyle;
                        int i25 = i14;
                        float f12 = f11;
                        Object objA = interfaceC6988n2.A();
                        if (zO || objA == InterfaceC6988n.a.f86081a) {
                            if (T.a(tA, str, xScale, 0, BoxWithConstraints.c(), 988).f86314b.f86402f > i25) {
                                xScale = AMSUIKitTypographyKt.scale(xScale, f12);
                            }
                            interfaceC6988n2.t(xScale);
                            objA = xScale;
                        }
                        interfaceC6988n2.J();
                        S5.b(text, iVar3, j12, 0L, null, null, null, 0L, null, hVar2, 0L, 0, false, 0, 0, null, (X) objA, interfaceC6988n2, 0, 0, 130040);
                    }
                }, c6994qI), c6994q, ((i22 >> 12) & 14) | 3072, 6);
                iVar4 = iVar1111114;
            } else {
                if (i16 != 0) {
                    iVar3 = O0.i.a.f14365a;
                } else {
                    iVar3 = iVar2;
                }
                if (i18 != 0) {
                    hVar2 = null;
                }
                if (i20 != 0) {
                    j12 = C2558y.f23311i;
                } else {
                    j12 = j11;
                }
                j11 = j12;
                O0.i iVar1111115 = iVar3;
                c6994q = c6994qI;
                C2093u.a(iVar1111115, null, H0.i.c(2129364244, true, new p308oi.q<InterfaceC2095v, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                    @Override // p308oi.q
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2095v interfaceC2095v, InterfaceC6988n interfaceC6988n2, Integer num) {
                        invoke(interfaceC2095v, interfaceC6988n2, num.intValue());
                        return Unit.f62964a;
                    }

                    public final void invoke(InterfaceC2095v BoxWithConstraints, InterfaceC6988n interfaceC6988n2, int i23) {
                        int i24;
                        kotlin.jvm.internal.l.g(BoxWithConstraints, "$this$BoxWithConstraints");
                        if ((i23 & 6) == 0) {
                            i24 = i23 | (interfaceC6988n2.O(BoxWithConstraints) ? 4 : 2);
                        } else {
                            i24 = i23;
                        }
                        if ((i24 & 19) == 18 && interfaceC6988n2.j()) {
                            interfaceC6988n2.I();
                            return;
                        }
                        T tA = U.a(interfaceC6988n2);
                        interfaceC6988n2.P(-1224400529);
                        boolean zO = interfaceC6988n2.O(text) | interfaceC6988n2.O(baseStyle) | interfaceC6988n2.d(f11) | interfaceC6988n2.e(i14) | interfaceC6988n2.O(iVar3);
                        String str = text;
                        X xScale = baseStyle;
                        int i25 = i14;
                        float f12 = f11;
                        Object objA = interfaceC6988n2.A();
                        if (zO || objA == InterfaceC6988n.a.f86081a) {
                            if (T.a(tA, str, xScale, 0, BoxWithConstraints.c(), 988).f86314b.f86402f > i25) {
                                xScale = AMSUIKitTypographyKt.scale(xScale, f12);
                            }
                            interfaceC6988n2.t(xScale);
                            objA = xScale;
                        }
                        interfaceC6988n2.J();
                        S5.b(text, iVar3, j12, 0L, null, null, null, 0L, null, hVar2, 0L, 0, false, 0, 0, null, (X) objA, interfaceC6988n2, 0, 0, 130040);
                    }
                }, c6994qI), c6994q, ((i22 >> 12) & 14) | 3072, 6);
                iVar4 = iVar1111115;
            }
            hVar3 = hVar2;
            j13 = j11;
            s0A0 = c6994q.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p308oi.p() { // from class: com.apple.mediaservices.amsuikit.ui.components.o
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        int iIntValue = ((Integer) obj2).intValue();
                        String str = text;
                        X x10 = baseStyle;
                        int i23 = i11;
                        int i24 = i12;
                        return AutoSizeTextKt.AutoSizeText_Xh_q3k0$lambda$0(str, x10, f10, i10, iVar4, hVar3, j13, i23, i24, (InterfaceC6988n) obj, iIntValue);
                    }
                };
            }
        }
        i13 |= 1572864;
        j11 = j10;
        i22 = i13;
        if ((599187 & i22) == 599186) {
            if (i16 != 0) {
                iVar3 = O0.i.a.f14365a;
            } else {
                iVar3 = iVar2;
            }
            if (i18 != 0) {
                hVar2 = null;
            }
            if (i20 != 0) {
                j12 = C2558y.f23311i;
            } else {
                j12 = j11;
            }
            j11 = j12;
            O0.i iVar1111116 = iVar3;
            c6994q = c6994qI;
            C2093u.a(iVar1111116, null, H0.i.c(2129364244, true, new p308oi.q<InterfaceC2095v, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                @Override // p308oi.q
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2095v interfaceC2095v, InterfaceC6988n interfaceC6988n2, Integer num) {
                    invoke(interfaceC2095v, interfaceC6988n2, num.intValue());
                    return Unit.f62964a;
                }

                public final void invoke(InterfaceC2095v BoxWithConstraints, InterfaceC6988n interfaceC6988n2, int i23) {
                    int i24;
                    kotlin.jvm.internal.l.g(BoxWithConstraints, "$this$BoxWithConstraints");
                    if ((i23 & 6) == 0) {
                        i24 = i23 | (interfaceC6988n2.O(BoxWithConstraints) ? 4 : 2);
                    } else {
                        i24 = i23;
                    }
                    if ((i24 & 19) == 18 && interfaceC6988n2.j()) {
                        interfaceC6988n2.I();
                        return;
                    }
                    T tA = U.a(interfaceC6988n2);
                    interfaceC6988n2.P(-1224400529);
                    boolean zO = interfaceC6988n2.O(text) | interfaceC6988n2.O(baseStyle) | interfaceC6988n2.d(f11) | interfaceC6988n2.e(i14) | interfaceC6988n2.O(iVar3);
                    String str = text;
                    X xScale = baseStyle;
                    int i25 = i14;
                    float f12 = f11;
                    Object objA = interfaceC6988n2.A();
                    if (zO || objA == InterfaceC6988n.a.f86081a) {
                        if (T.a(tA, str, xScale, 0, BoxWithConstraints.c(), 988).f86314b.f86402f > i25) {
                            xScale = AMSUIKitTypographyKt.scale(xScale, f12);
                        }
                        interfaceC6988n2.t(xScale);
                        objA = xScale;
                    }
                    interfaceC6988n2.J();
                    S5.b(text, iVar3, j12, 0L, null, null, null, 0L, null, hVar2, 0L, 0, false, 0, 0, null, (X) objA, interfaceC6988n2, 0, 0, 130040);
                }
            }, c6994qI), c6994q, ((i22 >> 12) & 14) | 3072, 6);
            iVar4 = iVar1111116;
        } else {
            if (i16 != 0) {
                iVar3 = O0.i.a.f14365a;
            } else {
                iVar3 = iVar2;
            }
            if (i18 != 0) {
                hVar2 = null;
            }
            if (i20 != 0) {
                j12 = C2558y.f23311i;
            } else {
                j12 = j11;
            }
            j11 = j12;
            O0.i iVar1111117 = iVar3;
            c6994q = c6994qI;
            C2093u.a(iVar1111117, null, H0.i.c(2129364244, true, new p308oi.q<InterfaceC2095v, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt$AutoSizeText$1
                @Override // p308oi.q
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2095v interfaceC2095v, InterfaceC6988n interfaceC6988n2, Integer num) {
                    invoke(interfaceC2095v, interfaceC6988n2, num.intValue());
                    return Unit.f62964a;
                }

                public final void invoke(InterfaceC2095v BoxWithConstraints, InterfaceC6988n interfaceC6988n2, int i23) {
                    int i24;
                    kotlin.jvm.internal.l.g(BoxWithConstraints, "$this$BoxWithConstraints");
                    if ((i23 & 6) == 0) {
                        i24 = i23 | (interfaceC6988n2.O(BoxWithConstraints) ? 4 : 2);
                    } else {
                        i24 = i23;
                    }
                    if ((i24 & 19) == 18 && interfaceC6988n2.j()) {
                        interfaceC6988n2.I();
                        return;
                    }
                    T tA = U.a(interfaceC6988n2);
                    interfaceC6988n2.P(-1224400529);
                    boolean zO = interfaceC6988n2.O(text) | interfaceC6988n2.O(baseStyle) | interfaceC6988n2.d(f11) | interfaceC6988n2.e(i14) | interfaceC6988n2.O(iVar3);
                    String str = text;
                    X xScale = baseStyle;
                    int i25 = i14;
                    float f12 = f11;
                    Object objA = interfaceC6988n2.A();
                    if (zO || objA == InterfaceC6988n.a.f86081a) {
                        if (T.a(tA, str, xScale, 0, BoxWithConstraints.c(), 988).f86314b.f86402f > i25) {
                            xScale = AMSUIKitTypographyKt.scale(xScale, f12);
                        }
                        interfaceC6988n2.t(xScale);
                        objA = xScale;
                    }
                    interfaceC6988n2.J();
                    S5.b(text, iVar3, j12, 0L, null, null, null, 0L, null, hVar2, 0L, 0, false, 0, 0, null, (X) objA, interfaceC6988n2, 0, 0, 130040);
                }
            }, c6994qI), c6994q, ((i22 >> 12) & 14) | 3072, 6);
            iVar4 = iVar1111117;
        }
        hVar3 = hVar2;
        j13 = j11;
        s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: com.apple.mediaservices.amsuikit.ui.components.o
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    String str = text;
                    X x10 = baseStyle;
                    int i23 = i11;
                    int i24 = i12;
                    return AutoSizeTextKt.AutoSizeText_Xh_q3k0$lambda$0(str, x10, f10, i10, iVar4, hVar3, j13, i23, i24, (InterfaceC6988n) obj, iIntValue);
                }
            };
        }
    }

    private static final void AutoSizeTextPreview(InterfaceC6988n interfaceC6988n, final int i10) {
        C6994q c6994qI = interfaceC6988n.i(1880345472);
        if (i10 == 0 && c6994qI.j()) {
            c6994qI.I();
        } else {
            AMSUIKitThemeKt.AMSUIKitTheme(false, false, null, null, null, null, null, ComposableSingletons$AutoSizeTextKt.INSTANCE.m423getLambda$983237316$AMSUIKit_release(), c6994qI, 12582912, 127);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: com.apple.mediaservices.amsuikit.ui.components.p
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    return AutoSizeTextKt.AutoSizeTextPreview$lambda$1(i10, (InterfaceC6988n) obj, iIntValue);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AutoSizeTextPreview$lambda$1(int i10, InterfaceC6988n interfaceC6988n, int i11) {
        AutoSizeTextPreview(interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(i10 | 1));
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AutoSizeText_Xh_q3k0$lambda$0(String str, X x10, float f10, int i10, O0.i iVar, K1.h hVar, long j10, int i11, int i12, InterfaceC6988n interfaceC6988n, int i13) {
        m419AutoSizeTextXh_q3k0(str, x10, f10, i10, iVar, hVar, j10, interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(i11 | 1), i12);
        return Unit.f62964a;
    }
}
