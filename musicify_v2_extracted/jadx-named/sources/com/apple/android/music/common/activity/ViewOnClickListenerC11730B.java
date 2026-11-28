package com.apple.android.music.common.activity;

import android.view.View;
import com.apple.android.music.pushnotifications.fragment.NotificationsUpsellFragment;

/* JADX INFO: renamed from: com.apple.android.music.common.activity.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC11730B implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f42335a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f42336b;

    public /* synthetic */ ViewOnClickListenerC11730B(Object obj, int i10) {
        this.f42335a = i10;
        this.f42336b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f42335a) {
            case 0:
                ConsumptionOnlyActivity consumptionOnlyActivity = (ConsumptionOnlyActivity) this.f42336b;
                String str = consumptionOnlyActivity.f42395Y0;
                consumptionOnlyActivity.finish();
                break;
            default:
                NotificationsUpsellFragment.setupButtonViews$lambda$4((NotificationsUpsellFragment) this.f42336b, view);
                break;
        }
    }
}
