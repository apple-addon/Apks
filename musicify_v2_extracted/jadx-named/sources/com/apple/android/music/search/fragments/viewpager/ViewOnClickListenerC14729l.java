package com.apple.android.music.search.fragments.viewpager;

import android.view.View;
import androidx.fragment.app.ComponentCallbacksC9028o;
import com.apple.android.music.settings.fragment.GiftCardRedeemDialog;

/* JADX INFO: renamed from: com.apple.android.music.search.fragments.viewpager.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ViewOnClickListenerC14729l implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f50381a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ComponentCallbacksC9028o f50382b;

    public /* synthetic */ ViewOnClickListenerC14729l(ComponentCallbacksC9028o componentCallbacksC9028o, int i10) {
        this.f50381a = i10;
        this.f50382b = componentCallbacksC9028o;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ComponentCallbacksC9028o componentCallbacksC9028o = this.f50382b;
        switch (this.f50381a) {
            case 0:
                int i10 = SearchActivityBaseFragment.f50314x;
                ((SearchActivityBaseFragment) componentCallbacksC9028o).popUntilAddMusicFragment();
                break;
            default:
                ((GiftCardRedeemDialog) componentCallbacksC9028o).m18964e1(false);
                break;
        }
    }
}
