package com.apple.android.music.newtab;

import com.apple.android.music.commerce.events.ShowStorePageEvent;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.viewmodel.payloads.CommerceUIPageEventPayload;
import kotlin.Unit;
import kotlin.jvm.internal.C5267k;
import p202ja.C5107c;
import p202ja.a1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class d extends C5267k implements p308oi.a<Unit> {
    @Override // p308oi.a
    public final Unit invoke() {
        NewTabFragment newTabFragment = (NewTabFragment) this.receiver;
        int i10 = NewTabFragment.f45643c;
        newTabFragment.getClass();
        boolean zE = C5107c.e();
        boolean z10 = a1.b() > 0;
        if (zE || z10) {
            p248lh.b.b().f(new ShowStorePageEvent());
        } else {
            p248lh.b.b().f(new CommerceUIPageEventPayload("subscribe", "", "banner"));
        }
        com.apple.android.music.metrics.b.t(newTabFragment.requireContext(), ClickEvent.ClickTargetType.headerItem, ClickEvent.ClickActionType.NAVIGATE, "FUSE.UpsellBanner.Subscribe", null, null, null);
        return Unit.f62964a;
    }
}
