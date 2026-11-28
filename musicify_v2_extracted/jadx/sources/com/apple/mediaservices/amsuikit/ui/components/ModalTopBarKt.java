package com.apple.mediaservices.amsuikit.ui.components;

import S.C2057e;
import S.C2062f1;
import S.C2099x;
import S.C2103z;
import S.O0;
import com.apple.android.music.playback.BR;
import com.apple.android.music.playback.model.GetTracksResponseConstants;
import com.apple.mediaservices.amsuikit.pageview.sheets.K;
import com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitTheme;
import com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitThemeKt;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.Unit;
import p291o1.InterfaceC5563g;
import p446w0.C6455m5;
import p506z0.C6994q;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u001a'\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a;\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\f\u001a\u00020\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001a1\u0010\u0014\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0003¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u000f\u0010\u0015\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"LV0/y;", "tint", "Lkotlin/Function0;", "", "onDismissRequest", "ModalTopBar-3J-VO9M", "(JLoi/a;Lz0/n;II)V", "ModalTopBar", "LO0/i;", "modifier", TtmlNode.ATTR_TTS_COLOR, "LO1/f;", "padding", GetTracksResponseConstants.RESPONSE_KEY_CONTENT, "ModalTopBarButtonSurface-BazWgJc", "(LO0/i;JFLoi/p;Lz0/n;II)V", "ModalTopBarButtonSurface", "onClick", "CloseButton-3IgeMak", "(LO0/i;JLoi/a;Lz0/n;II)V", "CloseButton", "TopBarPreview", "(Lz0/n;I)V", "AMSUIKit_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ModalTopBarKt {
    /* JADX INFO: renamed from: CloseButton-3IgeMak, reason: not valid java name */
    private static final void m425CloseButton3IgeMak(O0.i iVar, long j10, final p308oi.a<Unit> aVar, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        int i12;
        final long jM494getFillPrimary0d7_KjU;
        C6994q c6994qI = interfaceC6988n.i(320372385);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (c6994qI.O(iVar) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            if ((i11 & 2) == 0) {
                jM494getFillPrimary0d7_KjU = j10;
                int i14 = c6994qI.f(jM494getFillPrimary0d7_KjU) ? 32 : 16;
                i12 |= i14;
            } else {
                jM494getFillPrimary0d7_KjU = j10;
            }
            i12 |= i14;
        } else {
            jM494getFillPrimary0d7_KjU = j10;
        }
        if ((i11 & 4) != 0) {
            i12 |= BR.showDescription;
        } else if ((i10 & BR.showDescription) == 0) {
            i12 |= c6994qI.C(aVar) ? 256 : 128;
        }
        if ((i12 & BR.forceLyricsButtonEnabled) == 146 && c6994qI.j()) {
            c6994qI.I();
        } else {
            c6994qI.z0();
            if ((i10 & 1) == 0 || c6994qI.g0()) {
                if (i13 != 0) {
                    iVar = O0.i.a.f14365a;
                }
                if ((i11 & 2) != 0) {
                    jM494getFillPrimary0d7_KjU = AMSUIKitTheme.INSTANCE.getColorScheme(c6994qI, 6).getAppleColorScheme().m494getFillPrimary0d7_KjU();
                }
            } else {
                c6994qI.I();
            }
            c6994qI.Z();
            m427ModalTopBarButtonSurfaceBazWgJc(C2062f1.n(iVar, ModalTopButtonStyle.INSTANCE.m430getPlatterSizeD9Ej5fM()), 0L, 0.0f, H0.i.c(710791937, true, new ModalTopBarKt$CloseButton$1(aVar, jM494getFillPrimary0d7_KjU), c6994qI), c6994qI, 3072, 6);
        }
        final O0.i iVar2 = iVar;
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: com.apple.mediaservices.amsuikit.ui.components.F
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    int i15 = i10;
                    int i16 = i11;
                    return ModalTopBarKt.CloseButton_3IgeMak$lambda$3(iVar2, jM494getFillPrimary0d7_KjU, aVar, i15, i16, (InterfaceC6988n) obj, iIntValue);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CloseButton_3IgeMak$lambda$3(O0.i iVar, long j10, p308oi.a aVar, int i10, int i11, InterfaceC6988n interfaceC6988n, int i12) {
        m425CloseButton3IgeMak(iVar, j10, aVar, interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(i10 | 1), i11);
        return Unit.f62964a;
    }

    /* JADX INFO: renamed from: ModalTopBar-3J-VO9M, reason: not valid java name */
    public static final void m426ModalTopBar3JVO9M(long j10, p308oi.a<Unit> onDismissRequest, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        int i12;
        final p308oi.a<Unit> aVar;
        final long j11;
        kotlin.jvm.internal.l.g(onDismissRequest, "onDismissRequest");
        C6994q c6994qI = interfaceC6988n.i(-1990148225);
        if ((i10 & 6) == 0) {
            i12 = (((i11 & 1) == 0 && c6994qI.f(j10)) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= c6994qI.C(onDismissRequest) ? 32 : 16;
        }
        if ((i12 & 19) == 18 && c6994qI.j()) {
            c6994qI.I();
            aVar = onDismissRequest;
            j11 = j10;
        } else {
            c6994qI.z0();
            if ((i10 & 1) != 0 && !c6994qI.g0()) {
                c6994qI.I();
                if ((i11 & 1) != 0) {
                    i12 &= -15;
                }
            } else if ((i11 & 1) != 0) {
                j10 = AMSUIKitTheme.INSTANCE.getColorScheme(c6994qI, 6).m458getTintColor0d7_KjU();
                i12 &= -15;
            }
            long j12 = j10;
            c6994qI.Z();
            O0.e.a aVar2 = O0.c.a.f14352o;
            O0.i iVarE = C2062f1.e(O0.i.a.f14365a, 1.0f);
            C2103z c2103zA = C2099x.a(C2057e.f18733c, aVar2, c6994qI, 48);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            O0.i iVarC = O0.h.c(iVarE, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar3 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar3);
            } else {
                c6994qI.r();
            }
            H1.c(c2103zA, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            m425CloseButton3IgeMak(null, j12, onDismissRequest, c6994qI, (i12 << 3) & 1008, 1);
            aVar = onDismissRequest;
            c6994qI.Y(true);
            j11 = j12;
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: com.apple.mediaservices.amsuikit.ui.components.E
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    p308oi.a aVar4 = aVar;
                    int i13 = i10;
                    int i14 = i11;
                    return ModalTopBarKt.ModalTopBar_3J_VO9M$lambda$1(j11, aVar4, i13, i14, (InterfaceC6988n) obj, iIntValue);
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0068  */
    /* JADX WARN: Code duplicated, block: B:37:0x006b  */
    /* JADX WARN: Code duplicated, block: B:39:0x006f  */
    /* JADX WARN: Code duplicated, block: B:41:0x0075  */
    /* JADX WARN: Code duplicated, block: B:42:0x0078  */
    /* JADX WARN: Code duplicated, block: B:50:0x0092  */
    /* JADX WARN: Code duplicated, block: B:52:0x009b  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ab A[PHI: r2 r3 r7
      0x00ab: PHI (r2v8 O0.i) = (r2v4 O0.i), (r2v3 O0.i), (r2v3 O0.i) binds: [B:65:0x00c6, B:56:0x00a7, B:57:0x00a9] A[DONT_GENERATE, DONT_INLINE]
      0x00ab: PHI (r3v17 int) = (r3v12 int), (r3v11 int), (r3v18 int) binds: [B:65:0x00c6, B:56:0x00a7, B:57:0x00a9] A[DONT_GENERATE, DONT_INLINE]
      0x00ab: PHI (r7v7 long) = (r7v2 long), (r7v1 long), (r7v1 long) binds: [B:65:0x00c6, B:56:0x00a7, B:57:0x00a9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:60:0x00ae A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:66:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:70:0x010a  */
    /* JADX WARN: Code duplicated, block: B:72:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: ModalTopBarButtonSurface-BazWgJc, reason: not valid java name */
    public static final void m427ModalTopBarButtonSurfaceBazWgJc(O0.i iVar, long j10, float f10, final p308oi.p<? super InterfaceC6988n, ? super Integer, Unit> content, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        O0.i iVar2;
        int i12;
        long jM535getUltraThin0d7_KjU;
        float f11;
        int i13;
        int i14;
        O0.i.a aVar;
        float fM428getIconPaddingD9Ej5fM;
        C6994q c6994q;
        final float f12;
        final O0.i iVar3;
        final long j11;
        S0 s0A0;
        kotlin.jvm.internal.l.g(content, "content");
        C6994q c6994qI = interfaceC6988n.i(-1229503718);
        int i15 = i11 & 1;
        if (i15 != 0) {
            i12 = i10 | 6;
            iVar2 = iVar;
        } else if ((i10 & 6) == 0) {
            iVar2 = iVar;
            i12 = (c6994qI.O(iVar2) ? 4 : 2) | i10;
        } else {
            iVar2 = iVar;
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            jM535getUltraThin0d7_KjU = j10;
            i12 |= ((i11 & 2) == 0 && c6994qI.f(jM535getUltraThin0d7_KjU)) ? 32 : 16;
        } else {
            jM535getUltraThin0d7_KjU = j10;
        }
        int i16 = i11 & 4;
        if (i16 == 0) {
            if ((i10 & BR.showDescription) == 0) {
                f11 = f10;
                i12 |= c6994qI.d(f11) ? 256 : 128;
            }
            if ((i11 & 8) != 0) {
                i12 |= 3072;
            } else if ((i10 & 3072) == 0) {
                if (c6994qI.C(content)) {
                    i13 = com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                } else {
                    i13 = 1024;
                }
                i12 |= i13;
            }
            if ((i12 & 1171) == 1170 || !c6994qI.j()) {
                c6994qI.z0();
                i14 = i10 & 1;
                aVar = O0.i.a.f14365a;
                if (i14 != 0 || c6994qI.g0()) {
                    if (i15 != 0) {
                        iVar2 = aVar;
                    }
                    if ((i11 & 2) != 0) {
                        jM535getUltraThin0d7_KjU = AMSUIKitTheme.INSTANCE.getColorScheme(c6994qI, 6).getMaterialFallbackColorScheme().m535getUltraThin0d7_KjU();
                        i12 &= -113;
                    }
                    if (i16 != 0) {
                        fM428getIconPaddingD9Ej5fM = ModalTopButtonStyle.INSTANCE.m428getIconPaddingD9Ej5fM();
                    }
                    long j12 = jM535getUltraThin0d7_KjU;
                    c6994qI.Z();
                    O0.i iVarF = O0.f(aVar, fM428getIconPaddingD9Ej5fM);
                    p003a0.g gVar = p003a0.h.f28635a;
                    c6994q = c6994qI;
                    C6455m5.a(Kf.f.f(iVarF, gVar).d1(iVar2), gVar, j12, 0L, 0.0f, 0.0f, null, H0.i.c(-1823378209, true, new p308oi.p<InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.ModalTopBarKt$ModalTopBarButtonSurface$1
                        @Override // p308oi.p
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC6988n interfaceC6988n2, Integer num) {
                            invoke(interfaceC6988n2, num.intValue());
                            return Unit.f62964a;
                        }

                        public final void invoke(InterfaceC6988n interfaceC6988n2, int i17) {
                            if ((i17 & 3) == 2 && interfaceC6988n2.j()) {
                                interfaceC6988n2.I();
                            } else {
                                content.invoke(interfaceC6988n2, 0);
                            }
                        }
                    }, c6994qI), c6994q, ((i12 << 3) & 896) | 12582912, 120);
                    f12 = fM428getIconPaddingD9Ej5fM;
                    iVar3 = iVar2;
                    j11 = j12;
                } else {
                    c6994qI.I();
                    if ((i11 & 2) != 0) {
                        i12 &= -113;
                    }
                }
                fM428getIconPaddingD9Ej5fM = f11;
                long j13 = jM535getUltraThin0d7_KjU;
                c6994qI.Z();
                O0.i iVarF2 = O0.f(aVar, fM428getIconPaddingD9Ej5fM);
                p003a0.g gVar2 = p003a0.h.f28635a;
                c6994q = c6994qI;
                C6455m5.a(Kf.f.f(iVarF2, gVar2).d1(iVar2), gVar2, j13, 0L, 0.0f, 0.0f, null, H0.i.c(-1823378209, true, new p308oi.p<InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.ModalTopBarKt$ModalTopBarButtonSurface$1
                    @Override // p308oi.p
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC6988n interfaceC6988n2, Integer num) {
                        invoke(interfaceC6988n2, num.intValue());
                        return Unit.f62964a;
                    }

                    public final void invoke(InterfaceC6988n interfaceC6988n2, int i17) {
                        if ((i17 & 3) == 2 && interfaceC6988n2.j()) {
                            interfaceC6988n2.I();
                        } else {
                            content.invoke(interfaceC6988n2, 0);
                        }
                    }
                }, c6994qI), c6994q, ((i12 << 3) & 896) | 12582912, 120);
                f12 = fM428getIconPaddingD9Ej5fM;
                iVar3 = iVar2;
                j11 = j13;
            } else {
                c6994qI.I();
                c6994q = c6994qI;
                iVar3 = iVar2;
                j11 = jM535getUltraThin0d7_KjU;
                f12 = f11;
            }
            s0A0 = c6994q.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p308oi.p() { // from class: com.apple.mediaservices.amsuikit.ui.components.D
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        int iIntValue = ((Integer) obj2).intValue();
                        p308oi.p pVar = content;
                        int i17 = i10;
                        int i18 = i11;
                        return ModalTopBarKt.ModalTopBarButtonSurface_BazWgJc$lambda$2(iVar3, j11, f12, pVar, i17, i18, (InterfaceC6988n) obj, iIntValue);
                    }
                };
            }
        }
        i12 |= BR.showDescription;
        f11 = f10;
        if ((i11 & 8) != 0) {
            i12 |= 3072;
        } else if ((i10 & 3072) == 0) {
            if (c6994qI.C(content)) {
                i13 = com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
            } else {
                i13 = 1024;
            }
            i12 |= i13;
        }
        if ((i12 & 1171) == 1170) {
            c6994qI.z0();
            i14 = i10 & 1;
            aVar = O0.i.a.f14365a;
            if (i14 != 0) {
                if (i15 != 0) {
                    iVar2 = aVar;
                }
                if ((i11 & 2) != 0) {
                    jM535getUltraThin0d7_KjU = AMSUIKitTheme.INSTANCE.getColorScheme(c6994qI, 6).getMaterialFallbackColorScheme().m535getUltraThin0d7_KjU();
                    i12 &= -113;
                }
                if (i16 != 0) {
                    fM428getIconPaddingD9Ej5fM = ModalTopButtonStyle.INSTANCE.m428getIconPaddingD9Ej5fM();
                } else {
                    fM428getIconPaddingD9Ej5fM = f11;
                }
            } else {
                if (i15 != 0) {
                    iVar2 = aVar;
                }
                if ((i11 & 2) != 0) {
                    jM535getUltraThin0d7_KjU = AMSUIKitTheme.INSTANCE.getColorScheme(c6994qI, 6).getMaterialFallbackColorScheme().m535getUltraThin0d7_KjU();
                    i12 &= -113;
                }
                if (i16 != 0) {
                    fM428getIconPaddingD9Ej5fM = ModalTopButtonStyle.INSTANCE.m428getIconPaddingD9Ej5fM();
                } else {
                    fM428getIconPaddingD9Ej5fM = f11;
                }
            }
            long j14 = jM535getUltraThin0d7_KjU;
            c6994qI.Z();
            O0.i iVarF3 = O0.f(aVar, fM428getIconPaddingD9Ej5fM);
            p003a0.g gVar3 = p003a0.h.f28635a;
            c6994q = c6994qI;
            C6455m5.a(Kf.f.f(iVarF3, gVar3).d1(iVar2), gVar3, j14, 0L, 0.0f, 0.0f, null, H0.i.c(-1823378209, true, new p308oi.p<InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.ModalTopBarKt$ModalTopBarButtonSurface$1
                @Override // p308oi.p
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC6988n interfaceC6988n2, Integer num) {
                    invoke(interfaceC6988n2, num.intValue());
                    return Unit.f62964a;
                }

                public final void invoke(InterfaceC6988n interfaceC6988n2, int i17) {
                    if ((i17 & 3) == 2 && interfaceC6988n2.j()) {
                        interfaceC6988n2.I();
                    } else {
                        content.invoke(interfaceC6988n2, 0);
                    }
                }
            }, c6994qI), c6994q, ((i12 << 3) & 896) | 12582912, 120);
            f12 = fM428getIconPaddingD9Ej5fM;
            iVar3 = iVar2;
            j11 = j14;
        } else {
            c6994qI.z0();
            i14 = i10 & 1;
            aVar = O0.i.a.f14365a;
            if (i14 != 0) {
                if (i15 != 0) {
                    iVar2 = aVar;
                }
                if ((i11 & 2) != 0) {
                    jM535getUltraThin0d7_KjU = AMSUIKitTheme.INSTANCE.getColorScheme(c6994qI, 6).getMaterialFallbackColorScheme().m535getUltraThin0d7_KjU();
                    i12 &= -113;
                }
                if (i16 != 0) {
                    fM428getIconPaddingD9Ej5fM = ModalTopButtonStyle.INSTANCE.m428getIconPaddingD9Ej5fM();
                } else {
                    fM428getIconPaddingD9Ej5fM = f11;
                }
            } else {
                if (i15 != 0) {
                    iVar2 = aVar;
                }
                if ((i11 & 2) != 0) {
                    jM535getUltraThin0d7_KjU = AMSUIKitTheme.INSTANCE.getColorScheme(c6994qI, 6).getMaterialFallbackColorScheme().m535getUltraThin0d7_KjU();
                    i12 &= -113;
                }
                if (i16 != 0) {
                    fM428getIconPaddingD9Ej5fM = ModalTopButtonStyle.INSTANCE.m428getIconPaddingD9Ej5fM();
                } else {
                    fM428getIconPaddingD9Ej5fM = f11;
                }
            }
            long j15 = jM535getUltraThin0d7_KjU;
            c6994qI.Z();
            O0.i iVarF4 = O0.f(aVar, fM428getIconPaddingD9Ej5fM);
            p003a0.g gVar4 = p003a0.h.f28635a;
            c6994q = c6994qI;
            C6455m5.a(Kf.f.f(iVarF4, gVar4).d1(iVar2), gVar4, j15, 0L, 0.0f, 0.0f, null, H0.i.c(-1823378209, true, new p308oi.p<InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.ModalTopBarKt$ModalTopBarButtonSurface$1
                @Override // p308oi.p
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC6988n interfaceC6988n2, Integer num) {
                    invoke(interfaceC6988n2, num.intValue());
                    return Unit.f62964a;
                }

                public final void invoke(InterfaceC6988n interfaceC6988n2, int i17) {
                    if ((i17 & 3) == 2 && interfaceC6988n2.j()) {
                        interfaceC6988n2.I();
                    } else {
                        content.invoke(interfaceC6988n2, 0);
                    }
                }
            }, c6994qI), c6994q, ((i12 << 3) & 896) | 12582912, 120);
            f12 = fM428getIconPaddingD9Ej5fM;
            iVar3 = iVar2;
            j11 = j15;
        }
        s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: com.apple.mediaservices.amsuikit.ui.components.D
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    p308oi.p pVar = content;
                    int i17 = i10;
                    int i18 = i11;
                    return ModalTopBarKt.ModalTopBarButtonSurface_BazWgJc$lambda$2(iVar3, j11, f12, pVar, i17, i18, (InterfaceC6988n) obj, iIntValue);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ModalTopBarButtonSurface_BazWgJc$lambda$2(O0.i iVar, long j10, float f10, p308oi.p pVar, int i10, int i11, InterfaceC6988n interfaceC6988n, int i12) {
        m427ModalTopBarButtonSurfaceBazWgJc(iVar, j10, f10, pVar, interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(i10 | 1), i11);
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ModalTopBar_3J_VO9M$lambda$1(long j10, p308oi.a aVar, int i10, int i11, InterfaceC6988n interfaceC6988n, int i12) {
        m426ModalTopBar3JVO9M(j10, aVar, interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(i10 | 1), i11);
        return Unit.f62964a;
    }

    public static final void TopBarPreview(InterfaceC6988n interfaceC6988n, int i10) {
        C6994q c6994qI = interfaceC6988n.i(-1726621017);
        if (i10 == 0 && c6994qI.j()) {
            c6994qI.I();
        } else {
            AMSUIKitThemeKt.AMSUIKitTheme(false, false, null, null, null, null, null, ComposableSingletons$ModalTopBarKt.INSTANCE.m424getLambda$1700862869$AMSUIKit_release(), c6994qI, 12582912, 127);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new K(i10, 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TopBarPreview$lambda$4(int i10, InterfaceC6988n interfaceC6988n, int i11) {
        TopBarPreview(interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(i10 | 1));
        return Unit.f62964a;
    }
}
