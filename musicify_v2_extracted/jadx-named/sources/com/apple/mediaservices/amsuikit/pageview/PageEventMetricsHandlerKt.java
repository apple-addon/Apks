package com.apple.mediaservices.amsuikit.pageview;

import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p389Sb.C5957T2;
import p660gk.C18831z;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p984z0.C25550S0;
import p984z0.C25555V;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001aE\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007H\u0001¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;", "state", "Lz0/t0;", "", "didAppearState", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "metricsOverlay", "Lkotlin/Function1;", "Lgk/z;", "", "builderAction", "PageEventMetricsHandler", "(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Lz0/t0;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Loi/l;Lz0/n;II)V", "AMSUIKit_release"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class PageEventMetricsHandlerKt {
    public static final void PageEventMetricsHandler(PageViewState state, InterfaceC25623t0<Boolean> didAppearState, AMSAnyMap aMSAnyMap, InterfaceC21233l<? super C18831z, Unit> builderAction, InterfaceC25604n interfaceC25604n, int i10, int i11) {
        int i12;
        AMSAnyMap aMSAnyMap2;
        C19981l.m26525g(state, "state");
        C19981l.m26525g(didAppearState, "didAppearState");
        C19981l.m26525g(builderAction, "builderAction");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1913859320);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (c25613qMo31819i.mo31797C(state) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= c25613qMo31819i.mo31809O(didAppearState) ? 32 : 16;
        }
        int i13 = i11 & 4;
        if (i13 != 0) {
            i12 |= C13449BR.showDescription;
        } else if ((i10 & C13449BR.showDescription) == 0) {
            i12 |= c25613qMo31819i.mo31797C(aMSAnyMap) ? 256 : 128;
        }
        if ((i11 & 8) != 0) {
            i12 |= 3072;
        } else if ((i10 & 3072) == 0) {
            i12 |= c25613qMo31819i.mo31797C(builderAction) ? 2048 : 1024;
        }
        if ((i12 & 1171) == 1170 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            aMSAnyMap2 = aMSAnyMap;
        } else {
            if (i13 != 0) {
                aMSAnyMap = null;
            }
            aMSAnyMap2 = aMSAnyMap;
            Unit unit = Unit.f64582a;
            c25613qMo31819i.mo31810P(-1224400529);
            boolean zMo31797C = ((i12 & 112) == 32) | c25613qMo31819i.mo31797C(state) | c25613qMo31819i.mo31797C(aMSAnyMap2) | ((i12 & 7168) == 2048);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (zMo31797C || objMo31795A == InterfaceC25604n.a.f87992a) {
                PageEventMetricsHandlerKt$PageEventMetricsHandler$1$1 pageEventMetricsHandlerKt$PageEventMetricsHandler$1$1 = new PageEventMetricsHandlerKt$PageEventMetricsHandler$1$1(didAppearState, state, aMSAnyMap2, builderAction, null);
                c25613qMo31819i.mo31830t(pageEventMetricsHandlerKt$PageEventMetricsHandler$1$1);
                objMo31795A = pageEventMetricsHandlerKt$PageEventMetricsHandler$1$1;
            }
            c25613qMo31819i.m31917Y(false);
            C25555V.m31754g(unit, (InterfaceC21237p) objMo31795A, c25613qMo31819i);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C5957T2(state, didAppearState, aMSAnyMap2, builderAction, i10, i11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PageEventMetricsHandler$lambda$1(PageViewState pageViewState, InterfaceC25623t0 interfaceC25623t0, AMSAnyMap aMSAnyMap, InterfaceC21233l interfaceC21233l, int i10, int i11, InterfaceC25604n interfaceC25604n, int i12) {
        PageEventMetricsHandler(pageViewState, interfaceC25623t0, aMSAnyMap, interfaceC21233l, interfaceC25604n, C13017o.m16738m(i10 | 1), i11);
        return Unit.f64582a;
    }
}
