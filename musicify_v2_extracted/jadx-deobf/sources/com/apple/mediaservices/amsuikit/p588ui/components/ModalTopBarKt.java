package com.apple.mediaservices.amsuikit.p588ui.components;

import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.playback.model.GetTracksResponseConstants;
import com.apple.mediaservices.amsuikit.p588ui.theme.AMSUIKitTheme;
import com.apple.mediaservices.amsuikit.p588ui.theme.AMSUIKitThemeKt;
import com.apple.mediaservices.amsuikit.pageview.sheets.C16065K;
import com.google.android.exoplayer2.C16311C;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p151H0.C1853i;
import p228Kf.C3300f;
import p294O0.C4276e;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p377S.C5550O0;
import p377S.C5584e;
import p377S.C5589f1;
import p377S.C5641x;
import p377S.C5647z;
import p539a0.C8364g;
import p539a0.C8365h;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p920w0.C24147m5;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u001a'\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a;\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\f\u001a\u00020\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001a1\u0010\u0014\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0003¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u000f\u0010\u0015\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m26487d2 = {"LV0/y;", "tint", "Lkotlin/Function0;", "", "onDismissRequest", "ModalTopBar-3J-VO9M", "(JLoi/a;Lz0/n;II)V", "ModalTopBar", "LO0/i;", "modifier", TtmlNode.ATTR_TTS_COLOR, "LO1/f;", "padding", GetTracksResponseConstants.RESPONSE_KEY_CONTENT, "ModalTopBarButtonSurface-BazWgJc", "(LO0/i;JFLoi/p;Lz0/n;II)V", "ModalTopBarButtonSurface", "onClick", "CloseButton-3IgeMak", "(LO0/i;JLoi/a;Lz0/n;II)V", "CloseButton", "TopBarPreview", "(Lz0/n;I)V", "AMSUIKit_release"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ModalTopBarKt {
    /* JADX INFO: renamed from: CloseButton-3IgeMak, reason: not valid java name */
    private static final void m32730CloseButton3IgeMak(InterfaceC4280i interfaceC4280i, long j10, final InterfaceC21222a<Unit> interfaceC21222a, InterfaceC25604n interfaceC25604n, final int i10, final int i11) {
        int i12;
        final long jM32799getFillPrimary0d7_KjU;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(320372385);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (c25613qMo31819i.mo31809O(interfaceC4280i) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            if ((i11 & 2) == 0) {
                jM32799getFillPrimary0d7_KjU = j10;
                int i14 = c25613qMo31819i.mo31816f(jM32799getFillPrimary0d7_KjU) ? 32 : 16;
                i12 |= i14;
            } else {
                jM32799getFillPrimary0d7_KjU = j10;
            }
            i12 |= i14;
        } else {
            jM32799getFillPrimary0d7_KjU = j10;
        }
        if ((i11 & 4) != 0) {
            i12 |= C13449BR.showDescription;
        } else if ((i10 & C13449BR.showDescription) == 0) {
            i12 |= c25613qMo31819i.mo31797C(interfaceC21222a) ? 256 : 128;
        }
        if ((i12 & C13449BR.forceLyricsButtonEnabled) == 146 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            c25613qMo31819i.m31941z0();
            if ((i10 & 1) == 0 || c25613qMo31819i.m31925g0()) {
                if (i13 != 0) {
                    interfaceC4280i = InterfaceC4280i.a.f14547a;
                }
                if ((i11 & 2) != 0) {
                    jM32799getFillPrimary0d7_KjU = AMSUIKitTheme.INSTANCE.getColorScheme(c25613qMo31819i, 6).getAppleColorScheme().m32799getFillPrimary0d7_KjU();
                }
            } else {
                c25613qMo31819i.mo31803I();
            }
            c25613qMo31819i.m31918Z();
            m32732ModalTopBarButtonSurfaceBazWgJc(C5589f1.m8203n(interfaceC4280i, ModalTopButtonStyle.INSTANCE.m32735getPlatterSizeD9Ej5fM()), 0L, 0.0f, C1853i.m3073c(710791937, true, new ModalTopBarKt$CloseButton$1(interfaceC21222a, jM32799getFillPrimary0d7_KjU), c25613qMo31819i), c25613qMo31819i, 3072, 6);
        }
        final InterfaceC4280i interfaceC4280i2 = interfaceC4280i;
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.ui.components.F
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    int i15 = i10;
                    int i16 = i11;
                    return ModalTopBarKt.CloseButton_3IgeMak$lambda$3(interfaceC4280i2, jM32799getFillPrimary0d7_KjU, interfaceC21222a, i15, i16, (InterfaceC25604n) obj, iIntValue);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CloseButton_3IgeMak$lambda$3(InterfaceC4280i interfaceC4280i, long j10, InterfaceC21222a interfaceC21222a, int i10, int i11, InterfaceC25604n interfaceC25604n, int i12) {
        m32730CloseButton3IgeMak(interfaceC4280i, j10, interfaceC21222a, interfaceC25604n, C13017o.m16738m(i10 | 1), i11);
        return Unit.f64582a;
    }

    /* JADX INFO: renamed from: ModalTopBar-3J-VO9M, reason: not valid java name */
    public static final void m32731ModalTopBar3JVO9M(long j10, InterfaceC21222a<Unit> onDismissRequest, InterfaceC25604n interfaceC25604n, final int i10, final int i11) {
        int i12;
        final InterfaceC21222a<Unit> interfaceC21222a;
        final long j11;
        C19981l.m26525g(onDismissRequest, "onDismissRequest");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1990148225);
        if ((i10 & 6) == 0) {
            i12 = (((i11 & 1) == 0 && c25613qMo31819i.mo31816f(j10)) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= c25613qMo31819i.mo31797C(onDismissRequest) ? 32 : 16;
        }
        if ((i12 & 19) == 18 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            interfaceC21222a = onDismissRequest;
            j11 = j10;
        } else {
            c25613qMo31819i.m31941z0();
            if ((i10 & 1) != 0 && !c25613qMo31819i.m31925g0()) {
                c25613qMo31819i.mo31803I();
                if ((i11 & 1) != 0) {
                    i12 &= -15;
                }
            } else if ((i11 & 1) != 0) {
                j10 = AMSUIKitTheme.INSTANCE.getColorScheme(c25613qMo31819i, 6).m32763getTintColor0d7_KjU();
                i12 &= -15;
            }
            long j12 = j10;
            c25613qMo31819i.m31918Z();
            C4276e.a aVar = InterfaceC4274c.a.f14534o;
            InterfaceC4280i interfaceC4280iM8194e = C5589f1.m8194e(InterfaceC4280i.a.f14547a, 1.0f);
            C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, aVar, c25613qMo31819i, 48);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8194e, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5647zM8244a, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            m32730CloseButton3IgeMak(null, j12, onDismissRequest, c25613qMo31819i, (i12 << 3) & 1008, 1);
            interfaceC21222a = onDismissRequest;
            c25613qMo31819i.m31917Y(true);
            j11 = j12;
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.ui.components.E
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    InterfaceC21222a interfaceC21222a2 = interfaceC21222a;
                    int i13 = i10;
                    int i14 = i11;
                    return ModalTopBarKt.ModalTopBar_3J_VO9M$lambda$1(j11, interfaceC21222a2, i13, i14, (InterfaceC25604n) obj, iIntValue);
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
    public static final void m32732ModalTopBarButtonSurfaceBazWgJc(InterfaceC4280i interfaceC4280i, long j10, float f10, final InterfaceC21237p<? super InterfaceC25604n, ? super Integer, Unit> content, InterfaceC25604n interfaceC25604n, final int i10, final int i11) {
        InterfaceC4280i interfaceC4280i2;
        int i12;
        long jM32840getUltraThin0d7_KjU;
        float f11;
        int i13;
        int i14;
        InterfaceC4280i.a aVar;
        float fM32733getIconPaddingD9Ej5fM;
        C25613q c25613q;
        final float f12;
        final InterfaceC4280i interfaceC4280i3;
        final long j11;
        C25550S0 c25550s0M31919a0;
        C19981l.m26525g(content, "content");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1229503718);
        int i15 = i11 & 1;
        if (i15 != 0) {
            i12 = i10 | 6;
            interfaceC4280i2 = interfaceC4280i;
        } else if ((i10 & 6) == 0) {
            interfaceC4280i2 = interfaceC4280i;
            i12 = (c25613qMo31819i.mo31809O(interfaceC4280i2) ? 4 : 2) | i10;
        } else {
            interfaceC4280i2 = interfaceC4280i;
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            jM32840getUltraThin0d7_KjU = j10;
            i12 |= ((i11 & 2) == 0 && c25613qMo31819i.mo31816f(jM32840getUltraThin0d7_KjU)) ? 32 : 16;
        } else {
            jM32840getUltraThin0d7_KjU = j10;
        }
        int i16 = i11 & 4;
        if (i16 == 0) {
            if ((i10 & C13449BR.showDescription) == 0) {
                f11 = f10;
                i12 |= c25613qMo31819i.mo31814d(f11) ? 256 : 128;
            }
            if ((i11 & 8) != 0) {
                i12 |= 3072;
            } else if ((i10 & 3072) == 0) {
                if (c25613qMo31819i.mo31797C(content)) {
                    i13 = C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                } else {
                    i13 = 1024;
                }
                i12 |= i13;
            }
            if ((i12 & 1171) == 1170 || !c25613qMo31819i.mo31820j()) {
                c25613qMo31819i.m31941z0();
                i14 = i10 & 1;
                aVar = InterfaceC4280i.a.f14547a;
                if (i14 != 0 || c25613qMo31819i.m31925g0()) {
                    if (i15 != 0) {
                        interfaceC4280i2 = aVar;
                    }
                    if ((i11 & 2) != 0) {
                        jM32840getUltraThin0d7_KjU = AMSUIKitTheme.INSTANCE.getColorScheme(c25613qMo31819i, 6).getMaterialFallbackColorScheme().m32840getUltraThin0d7_KjU();
                        i12 &= -113;
                    }
                    if (i16 != 0) {
                        fM32733getIconPaddingD9Ej5fM = ModalTopButtonStyle.INSTANCE.m32733getIconPaddingD9Ej5fM();
                    }
                    long j12 = jM32840getUltraThin0d7_KjU;
                    c25613qMo31819i.m31918Z();
                    InterfaceC4280i interfaceC4280iM8148f = C5550O0.m8148f(aVar, fM32733getIconPaddingD9Ej5fM);
                    C8364g c8364g = C8365h.f29043a;
                    c25613q = c25613qMo31819i;
                    C24147m5.m30401a(C3300f.m5179f(interfaceC4280iM8148f, c8364g).mo6436d1(interfaceC4280i2), c8364g, j12, 0L, 0.0f, 0.0f, null, C1853i.m3073c(-1823378209, true, new InterfaceC21237p<InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.ModalTopBarKt$ModalTopBarButtonSurface$1
                        @Override // p803oi.InterfaceC21237p
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC25604n interfaceC25604n2, Integer num) {
                            invoke(interfaceC25604n2, num.intValue());
                            return Unit.f64582a;
                        }

                        public final void invoke(InterfaceC25604n interfaceC25604n2, int i17) {
                            if ((i17 & 3) == 2 && interfaceC25604n2.mo31820j()) {
                                interfaceC25604n2.mo31803I();
                            } else {
                                content.invoke(interfaceC25604n2, 0);
                            }
                        }
                    }, c25613qMo31819i), c25613q, ((i12 << 3) & 896) | 12582912, 120);
                    f12 = fM32733getIconPaddingD9Ej5fM;
                    interfaceC4280i3 = interfaceC4280i2;
                    j11 = j12;
                } else {
                    c25613qMo31819i.mo31803I();
                    if ((i11 & 2) != 0) {
                        i12 &= -113;
                    }
                }
                fM32733getIconPaddingD9Ej5fM = f11;
                long j13 = jM32840getUltraThin0d7_KjU;
                c25613qMo31819i.m31918Z();
                InterfaceC4280i interfaceC4280iM8148f2 = C5550O0.m8148f(aVar, fM32733getIconPaddingD9Ej5fM);
                C8364g c8364g2 = C8365h.f29043a;
                c25613q = c25613qMo31819i;
                C24147m5.m30401a(C3300f.m5179f(interfaceC4280iM8148f2, c8364g2).mo6436d1(interfaceC4280i2), c8364g2, j13, 0L, 0.0f, 0.0f, null, C1853i.m3073c(-1823378209, true, new InterfaceC21237p<InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.ModalTopBarKt$ModalTopBarButtonSurface$1
                    @Override // p803oi.InterfaceC21237p
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC25604n interfaceC25604n2, Integer num) {
                        invoke(interfaceC25604n2, num.intValue());
                        return Unit.f64582a;
                    }

                    public final void invoke(InterfaceC25604n interfaceC25604n2, int i17) {
                        if ((i17 & 3) == 2 && interfaceC25604n2.mo31820j()) {
                            interfaceC25604n2.mo31803I();
                        } else {
                            content.invoke(interfaceC25604n2, 0);
                        }
                    }
                }, c25613qMo31819i), c25613q, ((i12 << 3) & 896) | 12582912, 120);
                f12 = fM32733getIconPaddingD9Ej5fM;
                interfaceC4280i3 = interfaceC4280i2;
                j11 = j13;
            } else {
                c25613qMo31819i.mo31803I();
                c25613q = c25613qMo31819i;
                interfaceC4280i3 = interfaceC4280i2;
                j11 = jM32840getUltraThin0d7_KjU;
                f12 = f11;
            }
            c25550s0M31919a0 = c25613q.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.ui.components.D
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        int iIntValue = ((Integer) obj2).intValue();
                        InterfaceC21237p interfaceC21237p = content;
                        int i17 = i10;
                        int i18 = i11;
                        return ModalTopBarKt.ModalTopBarButtonSurface_BazWgJc$lambda$2(interfaceC4280i3, j11, f12, interfaceC21237p, i17, i18, (InterfaceC25604n) obj, iIntValue);
                    }
                };
            }
        }
        i12 |= C13449BR.showDescription;
        f11 = f10;
        if ((i11 & 8) != 0) {
            i12 |= 3072;
        } else if ((i10 & 3072) == 0) {
            if (c25613qMo31819i.mo31797C(content)) {
                i13 = C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
            } else {
                i13 = 1024;
            }
            i12 |= i13;
        }
        if ((i12 & 1171) == 1170) {
            c25613qMo31819i.m31941z0();
            i14 = i10 & 1;
            aVar = InterfaceC4280i.a.f14547a;
            if (i14 != 0) {
                if (i15 != 0) {
                    interfaceC4280i2 = aVar;
                }
                if ((i11 & 2) != 0) {
                    jM32840getUltraThin0d7_KjU = AMSUIKitTheme.INSTANCE.getColorScheme(c25613qMo31819i, 6).getMaterialFallbackColorScheme().m32840getUltraThin0d7_KjU();
                    i12 &= -113;
                }
                if (i16 != 0) {
                    fM32733getIconPaddingD9Ej5fM = ModalTopButtonStyle.INSTANCE.m32733getIconPaddingD9Ej5fM();
                } else {
                    fM32733getIconPaddingD9Ej5fM = f11;
                }
            } else {
                if (i15 != 0) {
                    interfaceC4280i2 = aVar;
                }
                if ((i11 & 2) != 0) {
                    jM32840getUltraThin0d7_KjU = AMSUIKitTheme.INSTANCE.getColorScheme(c25613qMo31819i, 6).getMaterialFallbackColorScheme().m32840getUltraThin0d7_KjU();
                    i12 &= -113;
                }
                if (i16 != 0) {
                    fM32733getIconPaddingD9Ej5fM = ModalTopButtonStyle.INSTANCE.m32733getIconPaddingD9Ej5fM();
                } else {
                    fM32733getIconPaddingD9Ej5fM = f11;
                }
            }
            long j14 = jM32840getUltraThin0d7_KjU;
            c25613qMo31819i.m31918Z();
            InterfaceC4280i interfaceC4280iM8148f3 = C5550O0.m8148f(aVar, fM32733getIconPaddingD9Ej5fM);
            C8364g c8364g3 = C8365h.f29043a;
            c25613q = c25613qMo31819i;
            C24147m5.m30401a(C3300f.m5179f(interfaceC4280iM8148f3, c8364g3).mo6436d1(interfaceC4280i2), c8364g3, j14, 0L, 0.0f, 0.0f, null, C1853i.m3073c(-1823378209, true, new InterfaceC21237p<InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.ModalTopBarKt$ModalTopBarButtonSurface$1
                @Override // p803oi.InterfaceC21237p
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC25604n interfaceC25604n2, Integer num) {
                    invoke(interfaceC25604n2, num.intValue());
                    return Unit.f64582a;
                }

                public final void invoke(InterfaceC25604n interfaceC25604n2, int i17) {
                    if ((i17 & 3) == 2 && interfaceC25604n2.mo31820j()) {
                        interfaceC25604n2.mo31803I();
                    } else {
                        content.invoke(interfaceC25604n2, 0);
                    }
                }
            }, c25613qMo31819i), c25613q, ((i12 << 3) & 896) | 12582912, 120);
            f12 = fM32733getIconPaddingD9Ej5fM;
            interfaceC4280i3 = interfaceC4280i2;
            j11 = j14;
        } else {
            c25613qMo31819i.m31941z0();
            i14 = i10 & 1;
            aVar = InterfaceC4280i.a.f14547a;
            if (i14 != 0) {
                if (i15 != 0) {
                    interfaceC4280i2 = aVar;
                }
                if ((i11 & 2) != 0) {
                    jM32840getUltraThin0d7_KjU = AMSUIKitTheme.INSTANCE.getColorScheme(c25613qMo31819i, 6).getMaterialFallbackColorScheme().m32840getUltraThin0d7_KjU();
                    i12 &= -113;
                }
                if (i16 != 0) {
                    fM32733getIconPaddingD9Ej5fM = ModalTopButtonStyle.INSTANCE.m32733getIconPaddingD9Ej5fM();
                } else {
                    fM32733getIconPaddingD9Ej5fM = f11;
                }
            } else {
                if (i15 != 0) {
                    interfaceC4280i2 = aVar;
                }
                if ((i11 & 2) != 0) {
                    jM32840getUltraThin0d7_KjU = AMSUIKitTheme.INSTANCE.getColorScheme(c25613qMo31819i, 6).getMaterialFallbackColorScheme().m32840getUltraThin0d7_KjU();
                    i12 &= -113;
                }
                if (i16 != 0) {
                    fM32733getIconPaddingD9Ej5fM = ModalTopButtonStyle.INSTANCE.m32733getIconPaddingD9Ej5fM();
                } else {
                    fM32733getIconPaddingD9Ej5fM = f11;
                }
            }
            long j15 = jM32840getUltraThin0d7_KjU;
            c25613qMo31819i.m31918Z();
            InterfaceC4280i interfaceC4280iM8148f4 = C5550O0.m8148f(aVar, fM32733getIconPaddingD9Ej5fM);
            C8364g c8364g4 = C8365h.f29043a;
            c25613q = c25613qMo31819i;
            C24147m5.m30401a(C3300f.m5179f(interfaceC4280iM8148f4, c8364g4).mo6436d1(interfaceC4280i2), c8364g4, j15, 0L, 0.0f, 0.0f, null, C1853i.m3073c(-1823378209, true, new InterfaceC21237p<InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.ModalTopBarKt$ModalTopBarButtonSurface$1
                @Override // p803oi.InterfaceC21237p
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC25604n interfaceC25604n2, Integer num) {
                    invoke(interfaceC25604n2, num.intValue());
                    return Unit.f64582a;
                }

                public final void invoke(InterfaceC25604n interfaceC25604n2, int i17) {
                    if ((i17 & 3) == 2 && interfaceC25604n2.mo31820j()) {
                        interfaceC25604n2.mo31803I();
                    } else {
                        content.invoke(interfaceC25604n2, 0);
                    }
                }
            }, c25613qMo31819i), c25613q, ((i12 << 3) & 896) | 12582912, 120);
            f12 = fM32733getIconPaddingD9Ej5fM;
            interfaceC4280i3 = interfaceC4280i2;
            j11 = j15;
        }
        c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.ui.components.D
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    InterfaceC21237p interfaceC21237p = content;
                    int i17 = i10;
                    int i18 = i11;
                    return ModalTopBarKt.ModalTopBarButtonSurface_BazWgJc$lambda$2(interfaceC4280i3, j11, f12, interfaceC21237p, i17, i18, (InterfaceC25604n) obj, iIntValue);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ModalTopBarButtonSurface_BazWgJc$lambda$2(InterfaceC4280i interfaceC4280i, long j10, float f10, InterfaceC21237p interfaceC21237p, int i10, int i11, InterfaceC25604n interfaceC25604n, int i12) {
        m32732ModalTopBarButtonSurfaceBazWgJc(interfaceC4280i, j10, f10, interfaceC21237p, interfaceC25604n, C13017o.m16738m(i10 | 1), i11);
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ModalTopBar_3J_VO9M$lambda$1(long j10, InterfaceC21222a interfaceC21222a, int i10, int i11, InterfaceC25604n interfaceC25604n, int i12) {
        m32731ModalTopBar3JVO9M(j10, interfaceC21222a, interfaceC25604n, C13017o.m16738m(i10 | 1), i11);
        return Unit.f64582a;
    }

    public static final void TopBarPreview(InterfaceC25604n interfaceC25604n, int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1726621017);
        if (i10 == 0 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            AMSUIKitThemeKt.AMSUIKitTheme(false, false, null, null, null, null, null, ComposableSingletons$ModalTopBarKt.INSTANCE.m32729getLambda$1700862869$AMSUIKit_release(), c25613qMo31819i, 12582912, 127);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C16065K(i10, 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TopBarPreview$lambda$4(int i10, InterfaceC25604n interfaceC25604n, int i11) {
        TopBarPreview(interfaceC25604n, C13017o.m16738m(i10 | 1));
        return Unit.f64582a;
    }
}
