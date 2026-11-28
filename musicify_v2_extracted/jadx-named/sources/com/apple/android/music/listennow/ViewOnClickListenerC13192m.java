package com.apple.android.music.listennow;

import android.view.View;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment;

/* JADX INFO: renamed from: com.apple.android.music.listennow.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC13192m implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f46479a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f46480b;

    public /* synthetic */ ViewOnClickListenerC13192m(Object obj, int i10) {
        this.f46479a = i10;
        this.f46480b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object obj = this.f46480b;
        switch (this.f46479a) {
            case 0:
                ListenNowEpoxyController listenNowEpoxyController = (ListenNowEpoxyController) obj;
                listenNowEpoxyController.handleTooltipDismiss();
                EnumC13331b.m16923v(listenNowEpoxyController.mCtx, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.CLOSE, "Close", null);
                break;
            default:
                int i10 = Search2ResultsPagerFragment.f50285u0;
                ((Search2ResultsPagerFragment) obj).popUntilAddMusicFragment();
                break;
        }
    }
}
