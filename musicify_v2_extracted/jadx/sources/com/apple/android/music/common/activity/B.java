package com.apple.android.music.common.activity;

import android.view.View;
import com.apple.android.music.pushnotifications.fragment.NotificationsUpsellFragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class B implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41143a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f41144b;

    public /* synthetic */ B(Object obj, int i10) {
        this.f41143a = i10;
        this.f41144b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f41143a) {
            case 0:
                ConsumptionOnlyActivity consumptionOnlyActivity = (ConsumptionOnlyActivity) this.f41144b;
                String str = consumptionOnlyActivity.f41203Y0;
                consumptionOnlyActivity.finish();
                break;
            default:
                NotificationsUpsellFragment.setupButtonViews$lambda$4((NotificationsUpsellFragment) this.f41144b, view);
                break;
        }
    }
}
