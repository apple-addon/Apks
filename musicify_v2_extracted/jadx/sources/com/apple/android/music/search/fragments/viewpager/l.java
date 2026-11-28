package com.apple.android.music.search.fragments.viewpager;

import android.view.View;
import androidx.fragment.app.ComponentCallbacksC2867o;
import com.apple.android.music.settings.fragment.GiftCardRedeemDialog;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class l implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f49014a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ComponentCallbacksC2867o f49015b;

    public /* synthetic */ l(ComponentCallbacksC2867o componentCallbacksC2867o, int i10) {
        this.f49014a = i10;
        this.f49015b = componentCallbacksC2867o;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ComponentCallbacksC2867o componentCallbacksC2867o = this.f49015b;
        switch (this.f49014a) {
            case 0:
                int i10 = SearchActivityBaseFragment.f48948x;
                ((SearchActivityBaseFragment) componentCallbacksC2867o).popUntilAddMusicFragment();
                break;
            default:
                ((GiftCardRedeemDialog) componentCallbacksC2867o).e1(false);
                break;
        }
    }
}
