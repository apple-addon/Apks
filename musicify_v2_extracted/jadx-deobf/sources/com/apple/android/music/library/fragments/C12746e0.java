package com.apple.android.music.library.fragments;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.apple.android.music.R;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.library.model.LibrarySections;
import com.apple.android.music.model.CollectionItemView;
import p262M9.C3674s;
import p670h9.C18888c;

/* JADX INFO: renamed from: com.apple.android.music.library.fragments.e0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12746e0 extends C18888c {

    /* JADX INFO: renamed from: d0 */
    public final /* synthetic */ String f45225d0;

    /* JADX INFO: renamed from: e0 */
    public final /* synthetic */ int f45226e0;

    /* JADX INFO: renamed from: f0 */
    public final /* synthetic */ LibraryShowsDetailFragment f45227f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12746e0(LibraryShowsDetailFragment libraryShowsDetailFragment, Context context, String str, int i10) {
        super(context, null, null, null);
        this.f45227f0 = libraryShowsDetailFragment;
        this.f45225d0 = str;
        this.f45226e0 = i10;
    }

    @Override // com.apple.android.music.common.C11931r
    /* JADX INFO: renamed from: F */
    public final C3674s.a mo16063F(int i10, View view, BaseActivity baseActivity, CollectionItemView collectionItemView) {
        C3674s.a aVarMo16064G = mo16064G(baseActivity, R.id.library_details_fragment, collectionItemView, null, view);
        Bundle bundle = aVarMo16064G.f12519a;
        bundle.putString("intent_key_library_detail_title", this.f45225d0);
        bundle.putBoolean("intent_key_show_albums", true);
        int i11 = this.f45226e0;
        bundle.putInt("intent_key_show_albums_for_type", i11);
        bundle.putString("intent_key_library_see_more_title", collectionItemView.getTitle());
        bundle.putBoolean("intent_key_library_downloaded_music", this.f45227f0.isDownloadedMusicMode());
        if (i11 != 33 && i11 != 26) {
            return aVarMo16064G;
        }
        bundle.putInt("intent_key_library_detail_pagetype_position", LibrarySections.SHOWS.getPosition());
        return aVarMo16064G;
    }
}
