package com.apple.android.music.collection.fragment;

import android.view.View;
import androidx.fragment.app.ComponentCallbacksC9028o;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.controller.PlaylistPageController;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.views.MenuItemC12124b0;
import com.apple.android.music.library.fragments.LibraryDetailsPageFragment;

/* JADX INFO: renamed from: com.apple.android.music.collection.fragment.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC10672c implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f39601a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f39602b;

    public /* synthetic */ ViewOnClickListenerC10672c(Object obj, int i10) {
        this.f39601a = i10;
        this.f39602b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object obj = this.f39602b;
        switch (this.f39601a) {
            case 0:
                String str = DialogHostFragment.f39579d;
                DialogHostFragment dialogHostFragment = (DialogHostFragment) obj;
                ComponentCallbacksC9028o componentCallbacksC9028oM12158E = dialogHostFragment.getChildFragmentManager().m12158E(dialogHostFragment.f39584a);
                BaseActivityFragment baseActivityFragment = componentCallbacksC9028oM12158E instanceof BaseActivityFragment ? (BaseActivityFragment) componentCallbacksC9028oM12158E : null;
                if (baseActivityFragment != null) {
                    baseActivityFragment.toString();
                    baseActivityFragment.onOptionsItemSelected(new MenuItemC12124b0(R.id.menu_item_positive_option));
                }
                break;
            case 1:
                LibraryDetailsPageFragment libraryDetailsPageFragment = (LibraryDetailsPageFragment) obj;
                libraryDetailsPageFragment.f45027V.mo2737z(-1, view, libraryDetailsPageFragment.f45036e0.getSeeMoreCollectionItemView());
                break;
            default:
                ((PlaylistPageController) obj).handlePlaylistActionButtonClick();
                break;
        }
    }
}
