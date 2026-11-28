package com.apple.android.music.search.fragments.viewpager;

import android.os.Bundle;
import android.view.View;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes;
import p076Da.AbstractC0841a;

/* JADX INFO: renamed from: com.apple.android.music.search.fragments.viewpager.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC14739v extends AbstractC0841a {
    /* JADX INFO: renamed from: I1 */
    public abstract void mo18896I1(String str, AbstractC0841a.a aVar);

    /* JADX INFO: renamed from: Y0 */
    public boolean m18941Y0(MediaEntity mediaEntity) {
        try {
            if (getPlaylistSession() != null && getPlaylistSession().mo3665C() && (mediaEntity.getLibraryAttributes() instanceof ItemLibraryAttributes)) {
                return mediaEntity.isAvailable() && ((ItemLibraryAttributes) mediaEntity.getLibraryAttributes()).getEndPointType().intValue() != 2;
            }
            return mediaEntity.isAvailable();
        } catch (Exception unused) {
            return mediaEntity.isAvailable();
        }
    }

    @Override // p076Da.AbstractC0841a, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        if (getActivity() != null) {
            AbstractC0841a.a aVar = AbstractC0841a.a.STORE;
            if ((this instanceof Search2ResultsPageFragment) || (this instanceof C14719b)) {
                mo18896I1(this.f2846c0.getNewSearchTerm(), aVar);
            }
        }
    }
}
