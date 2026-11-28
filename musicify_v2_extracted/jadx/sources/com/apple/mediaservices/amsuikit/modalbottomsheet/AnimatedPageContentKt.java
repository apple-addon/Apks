package com.apple.mediaservices.amsuikit.modalbottomsheet;

import H.C1154b0;
import H.C1155c;
import H.InterfaceC1175m;
import H.InterfaceC1183q;
import I.C0;
import I.P0;
import O4.D;
import com.apple.android.music.playback.BR;
import com.google.android.exoplayer2.C;
import kotlin.Metadata;
import kotlin.Unit;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.S0;
import p506z0.V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u001am\u0010\u000b\u001a\u00020\b\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00050\u00042\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\b0\u0007H\u0001¢\u0006\u0004\b\u000b\u0010\f\u001a[\u0010\u000b\u001a\u00020\b\"\u0004\b\u0000\u0010\u00002\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\r2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00050\u00042\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\b0\u0007H\u0001¢\u0006\u0004\b\u000b\u0010\u000f¨\u0006\u0010"}, d2 = {"PageState", "state", "LO0/i;", "modifier", "Lkotlin/Function2;", "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec;", "slideDirection", "Lkotlin/Function1;", "", "onCurrentStateChange", "block", "AnimatedPageContent", "(Ljava/lang/Object;LO0/i;Loi/p;Loi/l;Loi/q;Lz0/n;II)V", "LI/C0;", "transition", "(LI/C0;LO0/i;Loi/p;Loi/q;Lz0/n;II)V", "AMSUIKit_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class AnimatedPageContentKt {
    public static final <PageState> void AnimatedPageContent(final PageState pagestate, O0.i iVar, final p308oi.p<? super PageState, ? super PageState, ? extends AnimationSpec> slideDirection, p308oi.l<? super PageState, Unit> lVar, final p308oi.q<? super PageState, ? super InterfaceC6988n, ? super Integer, Unit> block, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        int i12;
        final O0.i iVar2;
        final p308oi.l<? super PageState, Unit> lVar2;
        kotlin.jvm.internal.l.g(slideDirection, "slideDirection");
        kotlin.jvm.internal.l.g(block, "block");
        C6994q c6994qI = interfaceC6988n.i(-1701344879);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = ((i10 & 8) == 0 ? c6994qI.O(pagestate) : c6994qI.C(pagestate) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i13 = i11 & 2;
        if (i13 != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= c6994qI.O(iVar) ? 32 : 16;
        }
        if ((i11 & 4) != 0) {
            i12 |= BR.showDescription;
        } else if ((i10 & BR.showDescription) == 0) {
            i12 |= c6994qI.C(slideDirection) ? 256 : 128;
        }
        int i14 = i11 & 8;
        if (i14 != 0) {
            i12 |= 3072;
        } else if ((i10 & 3072) == 0) {
            i12 |= c6994qI.C(lVar) ? 2048 : 1024;
        }
        if ((i11 & 16) != 0) {
            i12 |= 24576;
        } else if ((i10 & 24576) == 0) {
            i12 |= c6994qI.C(block) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((i12 & 9363) == 9362 && c6994qI.j()) {
            c6994qI.I();
            iVar2 = iVar;
            lVar2 = lVar;
        } else {
            if (i13 != 0) {
                iVar = O0.i.a.f14365a;
            }
            p308oi.l<? super PageState, Unit> lVar3 = i14 != 0 ? null : lVar;
            C0 c0E = P0.e(pagestate, null, c6994qI, i12 & 14, 2);
            c6994qI.P(1390122300);
            if (lVar3 != null) {
                T value = c0E.f6558a.f6712b.getValue();
                c6994qI.P(-1633490746);
                boolean zO = ((i12 & 7168) == 2048) | c6994qI.O(c0E);
                Object objA = c6994qI.A();
                if (zO || objA == InterfaceC6988n.a.f86081a) {
                    objA = new AnimatedPageContentKt$AnimatedPageContent$1$1(lVar3, c0E, null);
                    c6994qI.t(objA);
                }
                c6994qI.Y(false);
                V.g(value, (p308oi.p) objA, c6994qI);
            }
            c6994qI.Y(false);
            O0.i iVar3 = iVar;
            AnimatedPageContent(c0E, iVar3, slideDirection, block, c6994qI, (i12 & 1008) | ((i12 >> 3) & 7168), 0);
            iVar2 = iVar3;
            lVar2 = lVar3;
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: com.apple.mediaservices.amsuikit.modalbottomsheet.a
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    p308oi.p pVar = slideDirection;
                    p308oi.q qVar = block;
                    int i15 = i10;
                    int i16 = i11;
                    return AnimatedPageContentKt.AnimatedPageContent$lambda$1(pagestate, iVar2, pVar, lVar2, qVar, i15, i16, (InterfaceC6988n) obj, iIntValue);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AnimatedPageContent$lambda$1(Object obj, O0.i iVar, p308oi.p pVar, p308oi.l lVar, p308oi.q qVar, int i10, int i11, InterfaceC6988n interfaceC6988n, int i12) {
        AnimatedPageContent(obj, iVar, pVar, lVar, qVar, interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(i10 | 1), i11);
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C1154b0 AnimatedPageContent$lambda$4$lambda$3(p308oi.p pVar, InterfaceC1183q AnimatedContent) {
        kotlin.jvm.internal.l.g(AnimatedContent, "$this$AnimatedContent");
        return ((AnimationSpec) pVar.invoke(AnimatedContent.e(), AnimatedContent.b())).transitionSpec(AnimatedContent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AnimatedPageContent$lambda$5(C0 c10, O0.i iVar, p308oi.p pVar, p308oi.q qVar, int i10, int i11, InterfaceC6988n interfaceC6988n, int i12) {
        AnimatedPageContent(c10, iVar, pVar, qVar, interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(i10 | 1), i11);
        return Unit.f62964a;
    }

    public static final <PageState> void AnimatedPageContent(final C0<PageState> transition, O0.i iVar, final p308oi.p<? super PageState, ? super PageState, ? extends AnimationSpec> slideDirection, final p308oi.q<? super PageState, ? super InterfaceC6988n, ? super Integer, Unit> block, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        int i12;
        final O0.i iVar2;
        kotlin.jvm.internal.l.g(transition, "transition");
        kotlin.jvm.internal.l.g(slideDirection, "slideDirection");
        kotlin.jvm.internal.l.g(block, "block");
        C6994q c6994qI = interfaceC6988n.i(-1548307313);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (c6994qI.O(transition) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i13 = i11 & 2;
        if (i13 != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= c6994qI.O(iVar) ? 32 : 16;
        }
        if ((i11 & 4) != 0) {
            i12 |= BR.showDescription;
        } else if ((i10 & BR.showDescription) == 0) {
            i12 |= c6994qI.C(slideDirection) ? 256 : 128;
        }
        if ((i11 & 8) != 0) {
            i12 |= 3072;
        } else if ((i10 & 3072) == 0) {
            i12 |= c6994qI.C(block) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i12 & 1171) == 1170 && c6994qI.j()) {
            c6994qI.I();
            iVar2 = iVar;
        } else {
            O0.i iVar3 = i13 != 0 ? O0.i.a.f14365a : iVar;
            c6994qI.P(5004770);
            boolean z10 = (i12 & 896) == 256;
            Object objA = c6994qI.A();
            if (z10 || objA == InterfaceC6988n.a.f86081a) {
                objA = new D(slideDirection, 8);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            int i14 = (i12 & 14) | 196608 | (i12 & 112);
            O0.i iVar4 = iVar3;
            C1155c.a(transition, iVar4, (p308oi.l) objA, null, null, H0.i.c(-1320655920, true, new p308oi.r<InterfaceC1175m, PageState, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.modalbottomsheet.AnimatedPageContentKt.AnimatedPageContent.4
                /* JADX WARN: Multi-variable type inference failed */
                @Override // p308oi.r
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1175m interfaceC1175m, Object obj, InterfaceC6988n interfaceC6988n2, Integer num) {
                    invoke(interfaceC1175m, obj, interfaceC6988n2, num.intValue());
                    return Unit.f62964a;
                }

                public final void invoke(InterfaceC1175m AnimatedContent, PageState pagestate, InterfaceC6988n interfaceC6988n2, int i15) {
                    kotlin.jvm.internal.l.g(AnimatedContent, "$this$AnimatedContent");
                    block.invoke(pagestate, interfaceC6988n2, Integer.valueOf((i15 >> 3) & 14));
                }
            }, c6994qI), c6994qI, i14, 12);
            iVar2 = iVar4;
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: com.apple.mediaservices.amsuikit.modalbottomsheet.b
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    C0 c10 = transition;
                    p308oi.p pVar = slideDirection;
                    p308oi.q qVar = block;
                    int i15 = i10;
                    int i16 = i11;
                    return AnimatedPageContentKt.AnimatedPageContent$lambda$5(c10, iVar2, pVar, qVar, i15, i16, (InterfaceC6988n) obj, iIntValue);
                }
            };
        }
    }
}
