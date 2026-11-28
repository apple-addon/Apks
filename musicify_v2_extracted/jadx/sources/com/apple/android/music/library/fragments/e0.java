package com.apple.android.music.library.fragments;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.apple.android.music.R;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.library.model.LibrarySections;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class e0 extends h9.c {

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final /* synthetic */ String f43999d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final /* synthetic */ int f44000e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final /* synthetic */ LibraryShowsDetailFragment f44001f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(LibraryShowsDetailFragment libraryShowsDetailFragment, Context context, String str, int i10) {
        super(context, null, null, null);
        this.f44001f0 = libraryShowsDetailFragment;
        this.f43999d0 = str;
        this.f44000e0 = i10;
    }

    @Override // com.apple.android.music.common.r
    public final M9.s.a F(int i10, View view, BaseActivity baseActivity, CollectionItemView collectionItemView) {
        M9.s.a aVarG = G(baseActivity, R.id.library_details_fragment, collectionItemView, null, view);
        Bundle bundle = aVarG.f12367a;
        bundle.putString("intent_key_library_detail_title", this.f43999d0);
        bundle.putBoolean("intent_key_show_albums", true);
        int i11 = this.f44000e0;
        bundle.putInt("intent_key_show_albums_for_type", i11);
        bundle.putString("intent_key_library_see_more_title", collectionItemView.getTitle());
        bundle.putBoolean("intent_key_library_downloaded_music", this.f44001f0.isDownloadedMusicMode());
        if (i11 != 33 && i11 != 26) {
            return aVarG;
        }
        bundle.putInt("intent_key_library_detail_pagetype_position", LibrarySections.SHOWS.getPosition());
        return aVarG;
    }
}
