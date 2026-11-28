package com.apple.android.music.library2;

import android.content.Context;
import android.os.Bundle;
import com.apple.android.music.R;
import com.apple.android.music.library.model.LibrarySections;
import java.util.List;
import kotlin.Unit;
import p089E1.C0953M;
import p262M9.C3671p;
import p343Q7.C4746e;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: com.apple.android.music.library2.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C12865o implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ LibraryRecyclerContentFragment f45512a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C12783I f45513b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ List f45514c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ List f45515d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C12851a f45516e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C4746e f45517f;

    public /* synthetic */ C12865o(LibraryRecyclerContentFragment libraryRecyclerContentFragment, C12783I c12783i, List list, List list2, C12851a c12851a, C4746e c4746e) {
        this.f45512a = libraryRecyclerContentFragment;
        this.f45513b = c12783i;
        this.f45514c = list;
        this.f45515d = list2;
        this.f45516e = c12851a;
        this.f45517f = c4746e;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        int i10 = LibraryRecyclerContentFragment.f45328d0;
        LibraryRecyclerContentFragment libraryRecyclerContentFragment = this.f45512a;
        libraryRecyclerContentFragment.removeErrorPage();
        libraryRecyclerContentFragment.m16631z1();
        C12783I c12783i = this.f45513b;
        if (c12783i != null) {
            c12783i.f45288a = libraryRecyclerContentFragment.m16560T(false, false);
        }
        LibraryMainContentEpoxyController libraryMainContentEpoxyController = libraryRecyclerContentFragment.f45350y;
        if (libraryMainContentEpoxyController != null) {
            libraryMainContentEpoxyController.setData(c12783i, this.f45514c, this.f45515d, this.f45516e, this.f45517f);
        }
        Bundle arguments = libraryRecyclerContentFragment.getArguments();
        if (arguments != null) {
            InterfaceC12784J.f45292t.getClass();
            String str = InterfaceC12784J.a.f45294b;
            if (arguments.getBoolean(str)) {
                Bundle arguments2 = libraryRecyclerContentFragment.getArguments();
                if (arguments2 != null) {
                    arguments2.remove(str);
                }
                if (libraryRecyclerContentFragment.isDownloadedMusicMode() && !(libraryRecyclerContentFragment instanceof C12852b)) {
                    libraryRecyclerContentFragment.isDownloadedMusicMode();
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("intent_key_library_downloaded_music", true);
                    Context contextRequireContext = libraryRecyclerContentFragment.requireContext();
                    LibrarySections librarySections = LibrarySections.DOWNLOADED;
                    bundle.putString("intent_key_library_detail_title", contextRequireContext.getString(librarySections.getTitleResourceId()));
                    bundle.putInt("intent_key_library_detail_pagetype_position", librarySections.getPosition());
                    C3671p.m5699p(C0953M.m1666g(libraryRecyclerContentFragment), R.id.action_library_download, bundle, null, null, 12);
                }
            }
        }
        return Unit.f64582a;
    }
}
