package com.apple.android.music.library2;

import android.content.Context;
import android.os.Bundle;
import com.apple.android.music.R;
import com.apple.android.music.library.model.LibrarySections;
import java.util.List;
import kotlin.Unit;

/* JADX INFO: renamed from: com.apple.android.music.library2.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3657o implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LibraryRecyclerContentFragment f44283a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ I f44284b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ List f44285c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f44286d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C3643a f44287e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Q7.e f44288f;

    public /* synthetic */ C3657o(LibraryRecyclerContentFragment libraryRecyclerContentFragment, I i10, List list, List list2, C3643a c3643a, Q7.e eVar) {
        this.f44283a = libraryRecyclerContentFragment;
        this.f44284b = i10;
        this.f44285c = list;
        this.f44286d = list2;
        this.f44287e = c3643a;
        this.f44288f = eVar;
    }

    @Override // p308oi.a
    public final Object invoke() {
        int i10 = LibraryRecyclerContentFragment.f44101d0;
        LibraryRecyclerContentFragment libraryRecyclerContentFragment = this.f44283a;
        libraryRecyclerContentFragment.removeErrorPage();
        libraryRecyclerContentFragment.z1();
        I i11 = this.f44284b;
        if (i11 != null) {
            i11.f44061a = libraryRecyclerContentFragment.T(false, false);
        }
        LibraryMainContentEpoxyController libraryMainContentEpoxyController = libraryRecyclerContentFragment.f44122y;
        if (libraryMainContentEpoxyController != null) {
            libraryMainContentEpoxyController.setData(i11, this.f44285c, this.f44286d, this.f44287e, this.f44288f);
        }
        Bundle arguments = libraryRecyclerContentFragment.getArguments();
        if (arguments != null) {
            J.f44065t.getClass();
            String str = J.a.f44067b;
            if (arguments.getBoolean(str)) {
                Bundle arguments2 = libraryRecyclerContentFragment.getArguments();
                if (arguments2 != null) {
                    arguments2.remove(str);
                }
                if (libraryRecyclerContentFragment.isDownloadedMusicMode() && !(libraryRecyclerContentFragment instanceof C3644b)) {
                    libraryRecyclerContentFragment.isDownloadedMusicMode();
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("intent_key_library_downloaded_music", true);
                    Context contextRequireContext = libraryRecyclerContentFragment.requireContext();
                    LibrarySections librarySections = LibrarySections.DOWNLOADED;
                    bundle.putString("intent_key_library_detail_title", contextRequireContext.getString(librarySections.getTitleResourceId()));
                    bundle.putInt("intent_key_library_detail_pagetype_position", librarySections.getPosition());
                    M9.p.p(E1.M.g(libraryRecyclerContentFragment), R.id.action_library_download, bundle, null, null, 12);
                }
            }
        }
        return Unit.f62964a;
    }
}
