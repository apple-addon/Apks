package com.apple.android.music.collection.fragment;

import android.view.View;
import androidx.fragment.app.ComponentCallbacksC2867o;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.controller.PlaylistPageController;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.views.MenuItemC3531b0;
import com.apple.android.music.library.fragments.LibraryDetailsPageFragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38432a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f38433b;

    public /* synthetic */ c(Object obj, int i10) {
        this.f38432a = i10;
        this.f38433b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object obj = this.f38433b;
        switch (this.f38432a) {
            case 0:
                String str = DialogHostFragment.f38410d;
                DialogHostFragment dialogHostFragment = (DialogHostFragment) obj;
                ComponentCallbacksC2867o componentCallbacksC2867oE = dialogHostFragment.getChildFragmentManager().E(dialogHostFragment.f38415a);
                BaseActivityFragment baseActivityFragment = componentCallbacksC2867oE instanceof BaseActivityFragment ? (BaseActivityFragment) componentCallbacksC2867oE : null;
                if (baseActivityFragment != null) {
                    baseActivityFragment.toString();
                    baseActivityFragment.onOptionsItemSelected(new MenuItemC3531b0(R.id.menu_item_positive_option));
                }
                break;
            case 1:
                LibraryDetailsPageFragment libraryDetailsPageFragment = (LibraryDetailsPageFragment) obj;
                libraryDetailsPageFragment.f43801V.z(-1, view, libraryDetailsPageFragment.f43810e0.getSeeMoreCollectionItemView());
                break;
            default:
                ((PlaylistPageController) obj).handlePlaylistActionButtonClick();
                break;
        }
    }
}
