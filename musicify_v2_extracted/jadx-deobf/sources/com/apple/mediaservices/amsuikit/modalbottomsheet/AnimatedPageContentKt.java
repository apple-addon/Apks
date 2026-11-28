package com.apple.mediaservices.amsuikit.modalbottomsheet;

import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p150H.C1791b0;
import p150H.C1793c;
import p150H.InterfaceC1817m;
import p150H.InterfaceC1825q;
import p151H0.C1853i;
import p170I.C2046C0;
import p170I.C2072P0;
import p294O0.InterfaceC4280i;
import p298O4.C4347D;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p803oi.InterfaceC21239r;
import p984z0.C25550S0;
import p984z0.C25555V;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000(\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u001am\u0010\u000b\u001a\u00020\b\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00050\u00042\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\b0\u0007H\u0001¢\u0006\u0004\b\u000b\u0010\f\u001a[\u0010\u000b\u001a\u00020\b\"\u0004\b\u0000\u0010\u00002\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\r2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00050\u00042\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\b0\u0007H\u0001¢\u0006\u0004\b\u000b\u0010\u000f¨\u0006\u0010"}, m26487d2 = {"PageState", "state", "LO0/i;", "modifier", "Lkotlin/Function2;", "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec;", "slideDirection", "Lkotlin/Function1;", "", "onCurrentStateChange", "block", "AnimatedPageContent", "(Ljava/lang/Object;LO0/i;Loi/p;Loi/l;Loi/q;Lz0/n;II)V", "LI/C0;", "transition", "(LI/C0;LO0/i;Loi/p;Loi/q;Lz0/n;II)V", "AMSUIKit_release"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class AnimatedPageContentKt {
    public static final <PageState> void AnimatedPageContent(final PageState pagestate, InterfaceC4280i interfaceC4280i, final InterfaceC21237p<? super PageState, ? super PageState, ? extends AnimationSpec> slideDirection, InterfaceC21233l<? super PageState, Unit> interfaceC21233l, final InterfaceC21238q<? super PageState, ? super InterfaceC25604n, ? super Integer, Unit> block, InterfaceC25604n interfaceC25604n, final int i10, final int i11) {
        int i12;
        final InterfaceC4280i interfaceC4280i2;
        final InterfaceC21233l<? super PageState, Unit> interfaceC21233l2;
        C19981l.m26525g(slideDirection, "slideDirection");
        C19981l.m26525g(block, "block");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1701344879);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = ((i10 & 8) == 0 ? c25613qMo31819i.mo31809O(pagestate) : c25613qMo31819i.mo31797C(pagestate) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i13 = i11 & 2;
        if (i13 != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= c25613qMo31819i.mo31809O(interfaceC4280i) ? 32 : 16;
        }
        if ((i11 & 4) != 0) {
            i12 |= C13449BR.showDescription;
        } else if ((i10 & C13449BR.showDescription) == 0) {
            i12 |= c25613qMo31819i.mo31797C(slideDirection) ? 256 : 128;
        }
        int i14 = i11 & 8;
        if (i14 != 0) {
            i12 |= 3072;
        } else if ((i10 & 3072) == 0) {
            i12 |= c25613qMo31819i.mo31797C(interfaceC21233l) ? 2048 : 1024;
        }
        if ((i11 & 16) != 0) {
            i12 |= 24576;
        } else if ((i10 & 24576) == 0) {
            i12 |= c25613qMo31819i.mo31797C(block) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((i12 & 9363) == 9362 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            interfaceC4280i2 = interfaceC4280i;
            interfaceC21233l2 = interfaceC21233l;
        } else {
            if (i13 != 0) {
                interfaceC4280i = InterfaceC4280i.a.f14547a;
            }
            InterfaceC21233l<? super PageState, Unit> interfaceC21233l3 = i14 != 0 ? null : interfaceC21233l;
            C2046C0 c2046c0M3422e = C2072P0.m3422e(pagestate, null, c25613qMo31819i, i12 & 14, 2);
            c25613qMo31819i.mo31810P(1390122300);
            if (interfaceC21233l3 != null) {
                T value = c2046c0M3422e.f6622a.f6777b.getValue();
                c25613qMo31819i.mo31810P(-1633490746);
                boolean zMo31809O = ((i12 & 7168) == 2048) | c25613qMo31819i.mo31809O(c2046c0M3422e);
                Object objMo31795A = c25613qMo31819i.mo31795A();
                if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                    objMo31795A = new AnimatedPageContentKt$AnimatedPageContent$1$1(interfaceC21233l3, c2046c0M3422e, null);
                    c25613qMo31819i.mo31830t(objMo31795A);
                }
                c25613qMo31819i.m31917Y(false);
                C25555V.m31754g(value, (InterfaceC21237p) objMo31795A, c25613qMo31819i);
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280i3 = interfaceC4280i;
            AnimatedPageContent(c2046c0M3422e, interfaceC4280i3, slideDirection, block, c25613qMo31819i, (i12 & 1008) | ((i12 >> 3) & 7168), 0);
            interfaceC4280i2 = interfaceC4280i3;
            interfaceC21233l2 = interfaceC21233l3;
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.modalbottomsheet.a
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    InterfaceC21237p interfaceC21237p = slideDirection;
                    InterfaceC21238q interfaceC21238q = block;
                    int i15 = i10;
                    int i16 = i11;
                    return AnimatedPageContentKt.AnimatedPageContent$lambda$1(pagestate, interfaceC4280i2, interfaceC21237p, interfaceC21233l2, interfaceC21238q, i15, i16, (InterfaceC25604n) obj, iIntValue);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AnimatedPageContent$lambda$1(Object obj, InterfaceC4280i interfaceC4280i, InterfaceC21237p interfaceC21237p, InterfaceC21233l interfaceC21233l, InterfaceC21238q interfaceC21238q, int i10, int i11, InterfaceC25604n interfaceC25604n, int i12) {
        AnimatedPageContent(obj, interfaceC4280i, interfaceC21237p, interfaceC21233l, interfaceC21238q, interfaceC25604n, C13017o.m16738m(i10 | 1), i11);
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C1791b0 AnimatedPageContent$lambda$4$lambda$3(InterfaceC21237p interfaceC21237p, InterfaceC1825q AnimatedContent) {
        C19981l.m26525g(AnimatedContent, "$this$AnimatedContent");
        return ((AnimationSpec) interfaceC21237p.invoke(AnimatedContent.mo3056e(), AnimatedContent.mo3055b())).transitionSpec(AnimatedContent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AnimatedPageContent$lambda$5(C2046C0 c2046c0, InterfaceC4280i interfaceC4280i, InterfaceC21237p interfaceC21237p, InterfaceC21238q interfaceC21238q, int i10, int i11, InterfaceC25604n interfaceC25604n, int i12) {
        AnimatedPageContent(c2046c0, interfaceC4280i, interfaceC21237p, interfaceC21238q, interfaceC25604n, C13017o.m16738m(i10 | 1), i11);
        return Unit.f64582a;
    }

    public static final <PageState> void AnimatedPageContent(final C2046C0<PageState> transition, InterfaceC4280i interfaceC4280i, final InterfaceC21237p<? super PageState, ? super PageState, ? extends AnimationSpec> slideDirection, final InterfaceC21238q<? super PageState, ? super InterfaceC25604n, ? super Integer, Unit> block, InterfaceC25604n interfaceC25604n, final int i10, final int i11) {
        int i12;
        final InterfaceC4280i interfaceC4280i2;
        C19981l.m26525g(transition, "transition");
        C19981l.m26525g(slideDirection, "slideDirection");
        C19981l.m26525g(block, "block");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1548307313);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (c25613qMo31819i.mo31809O(transition) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i13 = i11 & 2;
        if (i13 != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= c25613qMo31819i.mo31809O(interfaceC4280i) ? 32 : 16;
        }
        if ((i11 & 4) != 0) {
            i12 |= C13449BR.showDescription;
        } else if ((i10 & C13449BR.showDescription) == 0) {
            i12 |= c25613qMo31819i.mo31797C(slideDirection) ? 256 : 128;
        }
        if ((i11 & 8) != 0) {
            i12 |= 3072;
        } else if ((i10 & 3072) == 0) {
            i12 |= c25613qMo31819i.mo31797C(block) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i12 & 1171) == 1170 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            interfaceC4280i2 = interfaceC4280i;
        } else {
            InterfaceC4280i interfaceC4280i3 = i13 != 0 ? InterfaceC4280i.a.f14547a : interfaceC4280i;
            c25613qMo31819i.mo31810P(5004770);
            boolean z10 = (i12 & 896) == 256;
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (z10 || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C4347D(slideDirection, 8);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            int i14 = (i12 & 14) | 196608 | (i12 & 112);
            InterfaceC4280i interfaceC4280i4 = interfaceC4280i3;
            C1793c.m3027a(transition, interfaceC4280i4, (InterfaceC21233l) objMo31795A, null, null, C1853i.m3073c(-1320655920, true, new InterfaceC21239r<InterfaceC1817m, PageState, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.modalbottomsheet.AnimatedPageContentKt.AnimatedPageContent.4
                /* JADX WARN: Multi-variable type inference failed */
                @Override // p803oi.InterfaceC21239r
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1817m interfaceC1817m, Object obj, InterfaceC25604n interfaceC25604n2, Integer num) {
                    invoke(interfaceC1817m, obj, interfaceC25604n2, num.intValue());
                    return Unit.f64582a;
                }

                public final void invoke(InterfaceC1817m AnimatedContent, PageState pagestate, InterfaceC25604n interfaceC25604n2, int i15) {
                    C19981l.m26525g(AnimatedContent, "$this$AnimatedContent");
                    block.invoke(pagestate, interfaceC25604n2, Integer.valueOf((i15 >> 3) & 14));
                }
            }, c25613qMo31819i), c25613qMo31819i, i14, 12);
            interfaceC4280i2 = interfaceC4280i4;
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.modalbottomsheet.b
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    C2046C0 c2046c0 = transition;
                    InterfaceC21237p interfaceC21237p = slideDirection;
                    InterfaceC21238q interfaceC21238q = block;
                    int i15 = i10;
                    int i16 = i11;
                    return AnimatedPageContentKt.AnimatedPageContent$lambda$5(c2046c0, interfaceC4280i2, interfaceC21237p, interfaceC21238q, i15, i16, (InterfaceC25604n) obj, iIntValue);
                }
            };
        }
    }
}
