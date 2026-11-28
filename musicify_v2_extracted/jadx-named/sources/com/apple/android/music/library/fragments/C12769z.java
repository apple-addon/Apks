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
import p201J9.InterfaceC2854a;
import p262M9.C3674s;
import p638f9.C18423b;
import p670h9.C18888c;

/* JADX INFO: renamed from: com.apple.android.music.library.fragments.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12769z extends C18888c {

    /* JADX INFO: renamed from: d0 */
    public final /* synthetic */ int f45270d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12769z(Context context, C18423b c18423b, InterfaceC2854a interfaceC2854a, LibraryDetailsPageFragment libraryDetailsPageFragment, int i10) {
        super(context, c18423b, interfaceC2854a, libraryDetailsPageFragment);
        this.f45270d0 = i10;
    }

    /* JADX INFO: renamed from: C0 */
    public final void m16529C0(CollectionItemView collectionItemView, Bundle bundle) {
        bundle.putInt("intent_destination_id", R.id.library_details_fragment);
        bundle.putString("intent_key_library_detail_title", collectionItemView.getTitle());
        bundle.putBoolean("intent_key_show_albums", true);
        bundle.putInt("intent_key_show_albums_for_type", this.f45270d0);
        if (collectionItemView instanceof TvSeason) {
            bundle.putString("intent_key_library_see_more_title", ((TvSeason) collectionItemView).getArtistName());
        }
        if (collectionItemView instanceof Composer) {
            bundle.putLong("intent_key_filter_by_composer", collectionItemView.getPersistentId());
        }
        if (this.f42888b != null) {
            m16061C(bundle);
        }
        if (collectionItemView.getContentType() == 33 || collectionItemView.getContentType() == 26) {
            bundle.putInt("intent_key_library_detail_pagetype_position", LibrarySections.SHOWS.getPosition());
        } else {
            bundle.putInt("intent_key_library_detail_pagetype_position", LibrarySections.ALBUMS.getPosition());
        }
    }

    @Override // com.apple.android.music.common.C11931r
    /* JADX INFO: renamed from: D */
    public final C3674s.a mo15927D(int i10, View view, BaseActivity baseActivity, CollectionItemView collectionItemView) {
        Bundle bundle = mo16064G(baseActivity, i10, collectionItemView, null, view).f12519a;
        m16529C0(collectionItemView, bundle);
        return new C3674s.a(bundle);
    }

    @Override // com.apple.android.music.common.C11931r
    /* JADX INFO: renamed from: F */
    public final C3674s.a mo16063F(int i10, View view, BaseActivity baseActivity, CollectionItemView collectionItemView) {
        Bundle bundle = mo16064G(baseActivity, i10, collectionItemView, null, view).f12519a;
        m16529C0(collectionItemView, bundle);
        return new C3674s.a(bundle);
    }
}
