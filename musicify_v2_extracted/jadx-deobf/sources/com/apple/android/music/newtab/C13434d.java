package com.apple.android.music.newtab;

import com.apple.android.music.commerce.events.ShowStorePageEvent;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.viewmodel.payloads.CommerceUIPageEventPayload;
import kotlin.Unit;
import kotlin.jvm.internal.C19980k;
import p712ja.C19418a1;
import p712ja.C19422c;
import p753lh.C20390b;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: com.apple.android.music.newtab.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C13434d extends C19980k implements InterfaceC21222a<Unit> {
    @Override // p803oi.InterfaceC21222a
    public final Unit invoke() {
        NewTabFragment newTabFragment = (NewTabFragment) this.receiver;
        int i10 = NewTabFragment.f46892c;
        newTabFragment.getClass();
        boolean zM25779e = C19422c.m25779e();
        boolean z10 = C19418a1.m25761b() > 0;
        if (zM25779e || z10) {
            C20390b.m26863b().m26867f(new ShowStorePageEvent());
        } else {
            C20390b.m26863b().m26867f(new CommerceUIPageEventPayload("subscribe", "", "banner"));
        }
        EnumC13331b.m16921t(newTabFragment.requireContext(), ClickEvent.ClickTargetType.headerItem, ClickEvent.ClickActionType.NAVIGATE, "FUSE.UpsellBanner.Subscribe", null, null, null);
        return Unit.f64582a;
    }
}
