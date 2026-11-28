package com.apple.android.music.search.fragments.viewpager;

import android.os.Bundle;
import android.view.View;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public abstract class v extends Da.a {
    public abstract void I1(String str, Da.a.EnumC0030a enumC0030a);

    public boolean Y0(MediaEntity mediaEntity) {
        try {
            if (getPlaylistSession() != null && getPlaylistSession().C() && (mediaEntity.getLibraryAttributes() instanceof ItemLibraryAttributes)) {
                return mediaEntity.isAvailable() && ((ItemLibraryAttributes) mediaEntity.getLibraryAttributes()).getEndPointType().intValue() != 2;
            }
            return mediaEntity.isAvailable();
        } catch (Exception unused) {
            return mediaEntity.isAvailable();
        }
    }

    @Override // Da.a, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        if (getActivity() != null) {
            Da.a.EnumC0030a enumC0030a = Da.a.EnumC0030a.STORE;
            if ((this instanceof Search2ResultsPageFragment) || (this instanceof C4063b)) {
                I1(this.f2844c0.getNewSearchTerm(), enumC0030a);
            }
        }
    }
}
