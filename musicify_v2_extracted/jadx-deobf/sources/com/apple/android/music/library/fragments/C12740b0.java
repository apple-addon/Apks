package com.apple.android.music.library.fragments;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.apple.android.music.R;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.library.model.LibrarySections;
import com.apple.android.music.model.CollectionItemView;
import p262M9.C3674s;
import p638f9.C18423b;
import p670h9.C18888c;

/* JADX INFO: renamed from: com.apple.android.music.library.fragments.b0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12740b0 extends C18888c {

    /* JADX INFO: renamed from: d0 */
    public final /* synthetic */ String f45214d0;

    /* JADX INFO: renamed from: e0 */
    public final /* synthetic */ C12735Y f45215e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12740b0(C12735Y c12735y, Context context, C18423b c18423b, String str) {
        super(context, c18423b, null, null);
        this.f45215e0 = c12735y;
        this.f45214d0 = str;
    }

    @Override // com.apple.android.music.common.C11931r
    /* JADX INFO: renamed from: F */
    public final C3674s.a mo16063F(int i10, View view, BaseActivity baseActivity, CollectionItemView collectionItemView) {
        C3674s.a aVarMo16064G = mo16064G(baseActivity, R.id.library_details_fragment, collectionItemView, null, view);
        Bundle bundle = aVarMo16064G.f12519a;
        bundle.putString("intent_key_library_detail_title", this.f45214d0);
        bundle.putBoolean("intent_key_show_albums", true);
        bundle.putString("intent_key_library_see_more_title", collectionItemView.getTitle());
        bundle.putBoolean("intent_key_library_downloaded_music", this.f45215e0.isDownloadedMusicMode());
        bundle.putInt("intent_key_library_detail_pagetype_position", LibrarySections.SHOWS.getPosition());
        return aVarMo16064G;
    }
}
