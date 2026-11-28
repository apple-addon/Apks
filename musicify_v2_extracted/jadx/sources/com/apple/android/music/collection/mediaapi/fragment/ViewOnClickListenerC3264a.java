package com.apple.android.music.collection.mediaapi.fragment;

import Nj.C1699g;
import android.view.View;
import com.apple.android.music.common.activity.ConsumptionOnlyActivity;
import com.apple.android.music.common.views.Loader;
import com.apple.android.music.pushnotifications.fragment.NotificationsUpsellFragment;
import com.apple.android.music.utils.StoreListener;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC3264a implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39076a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f39077b;

    public /* synthetic */ ViewOnClickListenerC3264a(Object obj, int i10) {
        this.f39076a = i10;
        this.f39077b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f39076a) {
            case 0:
                ((AddMusicPickerSheetFragment) this.f39077b).navigateToSearch();
                break;
            case 1:
                ConsumptionOnlyActivity consumptionOnlyActivity = (ConsumptionOnlyActivity) this.f39077b;
                if (!A.b.g()) {
                    StoreListener.c(new StoreListener.c(null));
                } else {
                    Loader f49113t0 = consumptionOnlyActivity.getF49113T0();
                    if (f49113t0 != null) {
                        f49113t0.e(true);
                    }
                    C1699g.c(E.a.g(consumptionOnlyActivity), null, null, new com.apple.android.music.common.activity.E(2, null), 3);
                }
                break;
            default:
                ((NotificationsUpsellFragment) this.f39077b).finish();
                break;
        }
    }
}
