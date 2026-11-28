package com.apple.mediaservices.amsuikit.pageview;

import Sb.T2;
import com.apple.android.music.playback.BR;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import gk.z;
import kotlin.Metadata;
import kotlin.Unit;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.S0;
import p506z0.V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001aE\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007H\u0001¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;", "state", "Lz0/t0;", "", "didAppearState", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "metricsOverlay", "Lkotlin/Function1;", "Lgk/z;", "", "builderAction", "PageEventMetricsHandler", "(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Lz0/t0;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Loi/l;Lz0/n;II)V", "AMSUIKit_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class PageEventMetricsHandlerKt {
    public static final void PageEventMetricsHandler(PageViewState state, InterfaceC7000t0<Boolean> didAppearState, AMSAnyMap aMSAnyMap, p308oi.l<? super z, Unit> builderAction, InterfaceC6988n interfaceC6988n, int i10, int i11) {
        int i12;
        AMSAnyMap aMSAnyMap2;
        kotlin.jvm.internal.l.g(state, "state");
        kotlin.jvm.internal.l.g(didAppearState, "didAppearState");
        kotlin.jvm.internal.l.g(builderAction, "builderAction");
        C6994q c6994qI = interfaceC6988n.i(-1913859320);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (c6994qI.C(state) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= c6994qI.O(didAppearState) ? 32 : 16;
        }
        int i13 = i11 & 4;
        if (i13 != 0) {
            i12 |= BR.showDescription;
        } else if ((i10 & BR.showDescription) == 0) {
            i12 |= c6994qI.C(aMSAnyMap) ? 256 : 128;
        }
        if ((i11 & 8) != 0) {
            i12 |= 3072;
        } else if ((i10 & 3072) == 0) {
            i12 |= c6994qI.C(builderAction) ? 2048 : 1024;
        }
        if ((i12 & 1171) == 1170 && c6994qI.j()) {
            c6994qI.I();
            aMSAnyMap2 = aMSAnyMap;
        } else {
            if (i13 != 0) {
                aMSAnyMap = null;
            }
            aMSAnyMap2 = aMSAnyMap;
            Unit unit = Unit.f62964a;
            c6994qI.P(-1224400529);
            boolean zC = ((i12 & 112) == 32) | c6994qI.C(state) | c6994qI.C(aMSAnyMap2) | ((i12 & 7168) == 2048);
            Object objA = c6994qI.A();
            if (zC || objA == InterfaceC6988n.a.f86081a) {
                PageEventMetricsHandlerKt$PageEventMetricsHandler$1$1 pageEventMetricsHandlerKt$PageEventMetricsHandler$1$1 = new PageEventMetricsHandlerKt$PageEventMetricsHandler$1$1(didAppearState, state, aMSAnyMap2, builderAction, null);
                c6994qI.t(pageEventMetricsHandlerKt$PageEventMetricsHandler$1$1);
                objA = pageEventMetricsHandlerKt$PageEventMetricsHandler$1$1;
            }
            c6994qI.Y(false);
            V.g(unit, (p308oi.p) objA, c6994qI);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new T2(state, didAppearState, aMSAnyMap2, builderAction, i10, i11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PageEventMetricsHandler$lambda$1(PageViewState pageViewState, InterfaceC7000t0 interfaceC7000t0, AMSAnyMap aMSAnyMap, p308oi.l lVar, int i10, int i11, InterfaceC6988n interfaceC6988n, int i12) {
        PageEventMetricsHandler(pageViewState, interfaceC7000t0, aMSAnyMap, lVar, interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(i10 | 1), i11);
        return Unit.f62964a;
    }
}
