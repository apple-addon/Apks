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
public final class b0 extends h9.c {

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final /* synthetic */ String f43988d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final /* synthetic */ Y f43989e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(Y y10, Context context, p120f9.b bVar, String str) {
        super(context, bVar, null, null);
        this.f43989e0 = y10;
        this.f43988d0 = str;
    }

    @Override // com.apple.android.music.common.r
    public final M9.s.a F(int i10, View view, BaseActivity baseActivity, CollectionItemView collectionItemView) {
        M9.s.a aVarG = G(baseActivity, R.id.library_details_fragment, collectionItemView, null, view);
        Bundle bundle = aVarG.f12367a;
        bundle.putString("intent_key_library_detail_title", this.f43988d0);
        bundle.putBoolean("intent_key_show_albums", true);
        bundle.putString("intent_key_library_see_more_title", collectionItemView.getTitle());
        bundle.putBoolean("intent_key_library_downloaded_music", this.f43989e0.isDownloadedMusicMode());
        bundle.putInt("intent_key_library_detail_pagetype_position", LibrarySections.SHOWS.getPosition());
        return aVarG;
    }
}
