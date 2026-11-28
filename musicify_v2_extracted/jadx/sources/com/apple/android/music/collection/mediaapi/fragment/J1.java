package com.apple.android.music.collection.mediaapi.fragment;

import android.view.View;
import com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM;
import com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment;
import com.apple.android.svgroupactivities.impl.webview.WebViewHolder;
import com.apple.android.svgroupactivities.impl.webview.WebViewHolderImpl$createAndInitWebView$1$1;
import java.util.ArrayList;
import kotlin.Unit;
import p033b9.C3099m;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class J1 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38755a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f38756b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f38757c;

    public /* synthetic */ J1(Object obj, int i10, Object obj2) {
        this.f38755a = i10;
        this.f38756b = obj;
        this.f38757c = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0080  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.l
    public final Object invoke(Object obj) {
        Object obj2 = this.f38757c;
        Object obj3 = this.f38756b;
        switch (this.f38755a) {
            case 0:
                p506z0.S DisposableEffect = (p506z0.S) obj;
                PlaylistFragment.a aVar = PlaylistFragment.f38916g0;
                kotlin.jvm.internal.l.g(DisposableEffect, "$this$DisposableEffect");
                PlaylistFragment playlistFragment = (PlaylistFragment) obj3;
                boolean zO1 = playlistFragment.O1();
                if (zO1 && playlistFragment.O1()) {
                    View view = playlistFragment.f38932c;
                    if (view == null) {
                        kotlin.jvm.internal.l.m("collaborationToolbarTooltipViewLayout");
                        throw null;
                    }
                    if (view.getVisibility() != 0) {
                        View view2 = playlistFragment.f38932c;
                        if (view2 == null) {
                            kotlin.jvm.internal.l.m("collaborationToolbarTooltipViewLayout");
                            throw null;
                        }
                        view2.setVisibility(0);
                    }
                }
                return new U1();
            case 1:
                Integer num = (Integer) obj;
                AccountSettingsSubscriptionFragment accountSettingsSubscriptionFragment = (AccountSettingsSubscriptionFragment) obj3;
                if (((ManageSubscriptionsBaseVM) obj2) != accountSettingsSubscriptionFragment.f49280b) {
                    return Unit.f62964a;
                }
                kotlin.jvm.internal.l.d(num);
                int iIntValue = num.intValue();
                if (iIntValue != 1 && iIntValue != 6 && iIntValue != 114 && iIntValue != 115) {
                    switch (iIntValue) {
                        case 110:
                        case 111:
                        case 112:
                            accountSettingsSubscriptionFragment.s1().setLoading(false);
                            break;
                    }
                } else {
                    accountSettingsSubscriptionFragment.s1().setLoading(false);
                }
                return Unit.f62964a;
            case 2:
                return WebViewHolderImpl$createAndInitWebView$1$1.onSessionMessage$lambda$2((String) obj3, (String) obj2, (WebViewHolder.Listener) obj);
            case 3:
                C3099m c3099m = new C3099m((p308oi.a) obj, 9);
                O.X0 x10 = new O.X0((O1.c) obj3, 4, (InterfaceC7000t0) obj2);
                p447w1.K<p308oi.a<U0.c>> k10 = K.N0.f9509a;
                return new K.J0(c3099m, x10, K.e1.f9657a);
            default:
                int iIntValue2 = ((Integer) obj).intValue();
                return ((com.apple.android.music.replayinapp.b.d) ((com.apple.android.music.replayinapp.b) obj3)).f48502b.getId() + "-" + ((ArrayList) obj2).get(iIntValue2);
        }
    }
}
