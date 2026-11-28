package com.apple.android.music.collection.mediaapi.fragment;

import android.view.View;
import com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM;
import com.apple.android.music.replayinapp.InterfaceC14508b;
import com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment;
import com.apple.android.svgroupactivities.impl.webview.WebViewHolder;
import com.apple.android.svgroupactivities.impl.webview.WebViewHolderImpl$createAndInitWebView$1$1;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p212K.C2960J0;
import p212K.C2968N0;
import p212K.C3006e1;
import p293O.C4189X0;
import p295O1.InterfaceC4289c;
import p419U0.C6543c;
import p567b9.C9892m;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p921w1.C24252K;
import p984z0.C25549S;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.J1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C10828J1 implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f39926a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f39927b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f39928c;

    public /* synthetic */ C10828J1(Object obj, int i10, Object obj2) {
        this.f39926a = i10;
        this.f39927b = obj;
        this.f39928c = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0080  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        Object obj2 = this.f39928c;
        Object obj3 = this.f39927b;
        switch (this.f39926a) {
            case 0:
                C25549S DisposableEffect = (C25549S) obj;
                PlaylistFragment.C10894a c10894a = PlaylistFragment.f40088g0;
                C19981l.m26525g(DisposableEffect, "$this$DisposableEffect");
                PlaylistFragment playlistFragment = (PlaylistFragment) obj3;
                boolean zM15543O1 = playlistFragment.m15543O1();
                if (zM15543O1 && playlistFragment.m15543O1()) {
                    View view = playlistFragment.f40104c;
                    if (view == null) {
                        C19981l.m26531m("collaborationToolbarTooltipViewLayout");
                        throw null;
                    }
                    if (view.getVisibility() != 0) {
                        View view2 = playlistFragment.f40104c;
                        if (view2 == null) {
                            C19981l.m26531m("collaborationToolbarTooltipViewLayout");
                            throw null;
                        }
                        view2.setVisibility(0);
                    }
                }
                return new C10939U1();
            case 1:
                Integer num = (Integer) obj;
                AccountSettingsSubscriptionFragment accountSettingsSubscriptionFragment = (AccountSettingsSubscriptionFragment) obj3;
                if (((ManageSubscriptionsBaseVM) obj2) != accountSettingsSubscriptionFragment.f50649b) {
                    return Unit.f64582a;
                }
                C19981l.m26522d(num);
                int iIntValue = num.intValue();
                if (iIntValue != 1 && iIntValue != 6 && iIntValue != 114 && iIntValue != 115) {
                    switch (iIntValue) {
                        case 110:
                        case 111:
                        case 112:
                            accountSettingsSubscriptionFragment.m18985s1().setLoading(false);
                            break;
                    }
                } else {
                    accountSettingsSubscriptionFragment.m18985s1().setLoading(false);
                }
                return Unit.f64582a;
            case 2:
                return WebViewHolderImpl$createAndInitWebView$1$1.onSessionMessage$lambda$2((String) obj3, (String) obj2, (WebViewHolder.Listener) obj);
            case 3:
                C9892m c9892m = new C9892m((InterfaceC21222a) obj, 9);
                C4189X0 c4189x0 = new C4189X0((InterfaceC4289c) obj3, 4, (InterfaceC25623t0) obj2);
                C24252K<InterfaceC21222a<C6543c>> c24252k = C2968N0.f9621a;
                return new C2960J0(c9892m, c4189x0, C3006e1.f9769a);
            default:
                int iIntValue2 = ((Integer) obj).intValue();
                return ((InterfaceC14508b.d) ((InterfaceC14508b) obj3)).f49860b.getId() + "-" + ((ArrayList) obj2).get(iIntValue2);
        }
    }
}
