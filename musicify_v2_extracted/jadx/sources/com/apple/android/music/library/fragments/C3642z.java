package com.apple.android.music.library.fragments;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.apple.android.music.R;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.library.model.LibrarySections;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.Composer;
import com.apple.android.music.model.TvSeason;

/* JADX INFO: renamed from: com.apple.android.music.library.fragments.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3642z extends h9.c {

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final /* synthetic */ int f44044d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3642z(Context context, p120f9.b bVar, J9.a aVar, LibraryDetailsPageFragment libraryDetailsPageFragment, int i10) {
        super(context, bVar, aVar, libraryDetailsPageFragment);
        this.f44044d0 = i10;
    }

    public final void C0(CollectionItemView collectionItemView, Bundle bundle) {
        bundle.putInt("intent_destination_id", R.id.library_details_fragment);
        bundle.putString("intent_key_library_detail_title", collectionItemView.getTitle());
        bundle.putBoolean("intent_key_show_albums", true);
        bundle.putInt("intent_key_show_albums_for_type", this.f44044d0);
        if (collectionItemView instanceof TvSeason) {
            bundle.putString("intent_key_library_see_more_title", ((TvSeason) collectionItemView).getArtistName());
        }
        if (collectionItemView instanceof Composer) {
            bundle.putLong("intent_key_filter_by_composer", collectionItemView.getPersistentId());
        }
        if (this.f41695b != null) {
            C(bundle);
        }
        if (collectionItemView.getContentType() == 33 || collectionItemView.getContentType() == 26) {
            bundle.putInt("intent_key_library_detail_pagetype_position", LibrarySections.SHOWS.getPosition());
        } else {
            bundle.putInt("intent_key_library_detail_pagetype_position", LibrarySections.ALBUMS.getPosition());
        }
    }

    @Override // com.apple.android.music.common.r
    public final M9.s.a D(int i10, View view, BaseActivity baseActivity, CollectionItemView collectionItemView) {
        Bundle bundle = G(baseActivity, i10, collectionItemView, null, view).f12367a;
        C0(collectionItemView, bundle);
        return new M9.s.a(bundle);
    }

    @Override // com.apple.android.music.common.r
    public final M9.s.a F(int i10, View view, BaseActivity baseActivity, CollectionItemView collectionItemView) {
        Bundle bundle = G(baseActivity, i10, collectionItemView, null, view).f12367a;
        C0(collectionItemView, bundle);
        return new M9.s.a(bundle);
    }
}
