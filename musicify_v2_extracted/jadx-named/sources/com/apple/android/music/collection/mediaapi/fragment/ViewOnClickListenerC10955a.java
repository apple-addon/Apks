package com.apple.android.music.collection.mediaapi.fragment;

import android.view.View;
import com.apple.android.music.common.activity.C11759E;
import com.apple.android.music.common.activity.ConsumptionOnlyActivity;
import com.apple.android.music.common.views.Loader;
import com.apple.android.music.pushnotifications.fragment.NotificationsUpsellFragment;
import com.apple.android.music.utils.StoreListener;
import p000A.C0001b;
import p087E.C0911a;
import p292Nj.C4101g;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC10955a implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f40252a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f40253b;

    public /* synthetic */ ViewOnClickListenerC10955a(Object obj, int i10) {
        this.f40252a = i10;
        this.f40253b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f40252a) {
            case 0:
                ((AddMusicPickerSheetFragment) this.f40253b).navigateToSearch();
                break;
            case 1:
                ConsumptionOnlyActivity consumptionOnlyActivity = (ConsumptionOnlyActivity) this.f40253b;
                if (!C0001b.m7g()) {
                    StoreListener.m19379c(new StoreListener.C15523c(null));
                } else {
                    Loader f50480t0 = consumptionOnlyActivity.getF50480T0();
                    if (f50480t0 != null) {
                        f50480t0.m16163e(true);
                    }
                    C4101g.m6221c(C0911a.m1575g(consumptionOnlyActivity), null, null, new C11759E(2, null), 3);
                }
                break;
            default:
                ((NotificationsUpsellFragment) this.f40253b).finish();
                break;
        }
    }
}
