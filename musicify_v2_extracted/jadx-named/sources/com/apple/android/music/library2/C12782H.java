package com.apple.android.music.library2;

import android.os.Bundle;
import androidx.fragment.app.C9009a0;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.lifecycle.C9163d0;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.common.ActivityViewModel;
import com.apple.android.music.common.C11926o0;
import com.apple.android.music.common.actionsheet.lyrics.C11708i;
import com.apple.android.music.common.actionsheet.lyrics.C11709j;
import com.apple.android.music.library.fragments.C12735Y;
import com.apple.android.music.library.fragments.LibraryDetailsPageFragment;
import com.apple.android.music.library.fragments.LibraryPinsFragment;
import com.apple.android.music.library.fragments.LibraryRecentlyAddedFragment;
import com.apple.android.music.library.model.LibrarySections;
import com.apple.android.music.library.model.LibraryState;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19966H;
import kotlin.jvm.internal.C19981l;
import p005A5.AbstractC0066b;
import p201J9.InterfaceC2854a;

/* JADX INFO: renamed from: com.apple.android.music.library2.H */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12782H extends AbstractC0066b {

    /* JADX INFO: renamed from: l */
    public List<? extends LibrarySections> f45285l;

    /* JADX INFO: renamed from: m */
    public final C9163d0 f45286m;

    /* JADX INFO: renamed from: n */
    public final C9163d0 f45287n;

    public C12782H(LibraryTabbedContentFragment libraryTabbedContentFragment, List list) {
        super(libraryTabbedContentFragment);
        this.f45285l = list;
        C19966H c19966h = C19965G.f64588a;
        this.f45286m = C9009a0.m12306a(libraryTabbedContentFragment, c19966h.mo26494b(LibraryViewModel.class), new C11708i(libraryTabbedContentFragment, 1), new C11709j(libraryTabbedContentFragment, 1), new C12779E(libraryTabbedContentFragment));
        this.f45287n = C9009a0.m12306a(libraryTabbedContentFragment, c19966h.mo26494b(ActivityViewModel.class), new C12780F(libraryTabbedContentFragment), new C11926o0(libraryTabbedContentFragment, 1), new C12781G(libraryTabbedContentFragment));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9405f
    /* JADX INFO: renamed from: d */
    public final int mo8627d() {
        return this.f45285l.size();
    }

    @Override // p005A5.AbstractC0066b, androidx.recyclerview.widget.RecyclerView.AbstractC9405f
    /* JADX INFO: renamed from: e */
    public final long mo194e(int i10) {
        return this.f45285l.get(i10).name().hashCode();
    }

    @Override // p005A5.AbstractC0066b
    /* JADX INFO: renamed from: x */
    public final boolean mo202x(long j10) {
        List<? extends LibrarySections> list = this.f45285l;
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

    @Override // p005A5.AbstractC0066b
    /* JADX INFO: renamed from: y */
    public final ComponentCallbacksC9028o mo203y(int i10) {
        Bundle bundle = new Bundle();
        LibraryState currentLibraryState = ((LibraryViewModel) this.f45286m.getValue()).getCurrentLibraryState();
        if (currentLibraryState == LibraryState.ADD_MUSIC_TO_PLAYLIST || currentLibraryState == LibraryState.ADD_MUSIC_TO_PLAYLIST_DOWNLOADED_MUSIC) {
            bundle.putBoolean("intent_key_library_add_music", true);
        }
        if (currentLibraryState == LibraryState.DOWNLOADED_MUSIC || currentLibraryState == LibraryState.ADD_MUSIC_TO_PLAYLIST_DOWNLOADED_MUSIC) {
            bundle.putBoolean("intent_key_library_downloaded_music", true);
        } else {
            bundle.putBoolean("intent_key_library_downloaded_music", false);
        }
        InterfaceC2854a interfaceC2854a = (InterfaceC2854a) ((ActivityViewModel) this.f45287n.getValue()).getAttributeValue(32, InterfaceC2854a.class);
        if (interfaceC2854a != null) {
            bundle.putBoolean("intent_key_library_add_music", true);
            bundle.putInt("intent_key_playlist_track_count", interfaceC2854a.numOfItems());
        }
        bundle.putInt("num", i10);
        LibrarySections librarySections = this.f45285l.get(i10);
        List<? extends LibrarySections> list = this.f45285l;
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
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        String string = AppleMusicApplication.C10541a.m15193a().getString(librarySections.getTitleResourceId());
        C19981l.m26524f(string, "getString(...)");
        String upperCase = string.toUpperCase(Locale.ROOT);
        C19981l.m26524f(upperCase, "toUpperCase(...)");
        bundle.putString("intent_key_library_detail_title", upperCase);
        bundle.putInt("intent_key_library_detail_pagetype_position", position);
        if (position == LibrarySections.SHOWS.getPosition()) {
            C12735Y c12735y = new C12735Y();
            c12735y.setArguments(bundle);
            return c12735y;
        }
        LibraryDetailsPageFragment libraryDetailsPageFragment = new LibraryDetailsPageFragment();
        libraryDetailsPageFragment.setArguments(bundle);
        return libraryDetailsPageFragment;
    }
}
