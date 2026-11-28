package com.apple.android.music.library2;

import android.os.Bundle;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.fragment.app.a0;
import androidx.lifecycle.d0;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.common.ActivityViewModel;
import com.apple.android.music.common.C3483o0;
import com.apple.android.music.library.fragments.LibraryDetailsPageFragment;
import com.apple.android.music.library.fragments.LibraryPinsFragment;
import com.apple.android.music.library.fragments.LibraryRecentlyAddedFragment;
import com.apple.android.music.library.fragments.Y;
import com.apple.android.music.library.model.LibrarySections;
import com.apple.android.music.library.model.LibraryState;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class H extends A5.b {
    public List<? extends LibrarySections> l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final d0 f44059m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final d0 f44060n;

    public H(LibraryTabbedContentFragment libraryTabbedContentFragment, List list) {
        super(libraryTabbedContentFragment);
        this.l = list;
        kotlin.jvm.internal.H h3 = kotlin.jvm.internal.G.f62970a;
        this.f44059m = a0.a(libraryTabbedContentFragment, h3.b(LibraryViewModel.class), new com.apple.android.music.common.actionsheet.lyrics.i(libraryTabbedContentFragment, 1), new com.apple.android.music.common.actionsheet.lyrics.j(libraryTabbedContentFragment, 1), new E(libraryTabbedContentFragment));
        this.f44060n = a0.a(libraryTabbedContentFragment, h3.b(ActivityViewModel.class), new F(libraryTabbedContentFragment), new C3483o0(libraryTabbedContentFragment, 1), new G(libraryTabbedContentFragment));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final int d() {
        return this.l.size();
    }

    @Override // A5.b, androidx.recyclerview.widget.RecyclerView.f
    public final long e(int i10) {
        return this.l.get(i10).name().hashCode();
    }

    @Override // A5.b
    public final boolean x(long j10) {
        List<? extends LibrarySections> list = this.l;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (((LibrarySections) it.next()).name().hashCode() == j10) {
                return true;
            }
        }
        return false;
    }

    @Override // A5.b
    public final ComponentCallbacksC2867o y(int i10) {
        Bundle bundle = new Bundle();
        LibraryState currentLibraryState = ((LibraryViewModel) this.f44059m.getValue()).getCurrentLibraryState();
        if (currentLibraryState == LibraryState.ADD_MUSIC_TO_PLAYLIST || currentLibraryState == LibraryState.ADD_MUSIC_TO_PLAYLIST_DOWNLOADED_MUSIC) {
            bundle.putBoolean("intent_key_library_add_music", true);
        }
        if (currentLibraryState == LibraryState.DOWNLOADED_MUSIC || currentLibraryState == LibraryState.ADD_MUSIC_TO_PLAYLIST_DOWNLOADED_MUSIC) {
            bundle.putBoolean("intent_key_library_downloaded_music", true);
        } else {
            bundle.putBoolean("intent_key_library_downloaded_music", false);
        }
        J9.a aVar = (J9.a) ((ActivityViewModel) this.f44060n.getValue()).getAttributeValue(32, J9.a.class);
        if (aVar != null) {
            bundle.putBoolean("intent_key_library_add_music", true);
            bundle.putInt("intent_key_playlist_track_count", aVar.numOfItems());
        }
        bundle.putInt("num", i10);
        LibrarySections librarySections = this.l.get(i10);
        List<? extends LibrarySections> list = this.l;
        Objects.toString(librarySections);
        Objects.toString(list);
        if (librarySections == LibrarySections.RECENTLY_ADDED) {
            LibraryRecentlyAddedFragment libraryRecentlyAddedFragment = new LibraryRecentlyAddedFragment();
            libraryRecentlyAddedFragment.setArguments(bundle);
            return libraryRecentlyAddedFragment;
        }
        if (librarySections == LibrarySections.PINS) {
            LibraryPinsFragment libraryPinsFragment = new LibraryPinsFragment();
            libraryPinsFragment.setArguments(bundle);
            return libraryPinsFragment;
        }
        int position = librarySections.getPosition();
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        String string = AppleMusicApplication.a.a().getString(librarySections.getTitleResourceId());
        kotlin.jvm.internal.l.f(string, "getString(...)");
        String upperCase = string.toUpperCase(Locale.ROOT);
        kotlin.jvm.internal.l.f(upperCase, "toUpperCase(...)");
        bundle.putString("intent_key_library_detail_title", upperCase);
        bundle.putInt("intent_key_library_detail_pagetype_position", position);
        if (position == LibrarySections.SHOWS.getPosition()) {
            Y y10 = new Y();
            y10.setArguments(bundle);
            return y10;
        }
        LibraryDetailsPageFragment libraryDetailsPageFragment = new LibraryDetailsPageFragment();
        libraryDetailsPageFragment.setArguments(bundle);
        return libraryDetailsPageFragment;
    }
}
