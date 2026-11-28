package com.apple.android.music.listennow;

import android.view.View;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment;

/* JADX INFO: renamed from: com.apple.android.music.listennow.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC3763m implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f45245a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f45246b;

    public /* synthetic */ ViewOnClickListenerC3763m(Object obj, int i10) {
        this.f45245a = i10;
        this.f45246b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object obj = this.f45246b;
        switch (this.f45245a) {
            case 0:
                ListenNowEpoxyController listenNowEpoxyController = (ListenNowEpoxyController) obj;
                listenNowEpoxyController.handleTooltipDismiss();
                com.apple.android.music.metrics.b.v(listenNowEpoxyController.mCtx, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.CLOSE, "Close", null);
                break;
            default:
                int i10 = Search2ResultsPagerFragment.f48920u0;
                ((Search2ResultsPagerFragment) obj).popUntilAddMusicFragment();
                break;
        }
    }
}
