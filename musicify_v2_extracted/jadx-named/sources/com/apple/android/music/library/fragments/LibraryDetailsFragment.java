package com.apple.android.music.library.fragments;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.AbstractC8989G;
import androidx.fragment.app.C9008a;
import androidx.fragment.app.ComponentCallbacksC9028o;
import com.apple.android.music.R;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.library.model.LibrarySections;
import p658gc.C18715d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class LibraryDetailsFragment extends BaseActivityFragment {
    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    /* JADX INFO: renamed from: isMetricEnabled */
    public final boolean getF50278l0() {
        return true;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C18715d c18715dM24829d = C18715d.m24829d();
        Context context = getContext();
        c18715dM24829d.getClass();
        C18715d.m24831f(context);
        Bundle arguments = getArguments();
        if (arguments == null || !arguments.containsKey("intent_key_library_detail_pagetype_position")) {
            return;
        }
        pushPlayActivityFeatureName(LibrarySections.getItemAtPosition(arguments.getInt("intent_key_library_detail_pagetype_position", LibrarySections.ALBUMS.getPosition())).getPlayActivityFeatureName());
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        super.onCreateView(layoutInflater, viewGroup, bundle);
        View viewInflate = layoutInflater.inflate(R.layout.library_detail_page, viewGroup, false);
        AbstractC8989G childFragmentManager = getChildFragmentManager();
        LibraryDetailsPageFragment libraryDetailsPageFragment = (LibraryDetailsPageFragment) childFragmentManager.m12158E("StaticLibraryDetailsFragment");
        if (libraryDetailsPageFragment == null) {
            Bundle arguments = getArguments();
            libraryDetailsPageFragment = new LibraryDetailsPageFragment();
            libraryDetailsPageFragment.setArguments(arguments);
        }
        if (!libraryDetailsPageFragment.isAdded() && !childFragmentManager.m12166Q()) {
            C9008a c9008a = new C9008a(childFragmentManager);
            c9008a.mo12268d(R.id.detailsfragment_viewstub, libraryDetailsPageFragment, "StaticLibraryDetailsFragment", 1);
            c9008a.m12297h(false);
        }
        return viewInflate;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        LibraryDetailsPageFragment libraryDetailsPageFragment;
        AbstractC8989G childFragmentManager = getChildFragmentManager();
        if (childFragmentManager != null) {
            ComponentCallbacksC9028o componentCallbacksC9028oM12158E = childFragmentManager.m12158E("StaticLibraryDetailsFragment");
            if (componentCallbacksC9028oM12158E instanceof LibraryDetailsPageFragment) {
                libraryDetailsPageFragment = (LibraryDetailsPageFragment) componentCallbacksC9028oM12158E;
            } else {
                libraryDetailsPageFragment = null;
            }
        } else {
            libraryDetailsPageFragment = null;
        }
        return libraryDetailsPageFragment != null ? libraryDetailsPageFragment.onOptionsItemSelected(menuItem) : super.onOptionsItemSelected(menuItem);
    }

    @Override // com.apple.android.music.common.fragment.C11883a
    public final void refreshAdapter(int i10) {
        LibraryDetailsPageFragment libraryDetailsPageFragment = (LibraryDetailsPageFragment) getChildFragmentManager().m12158E("StaticLibraryDetailsFragment");
        if (libraryDetailsPageFragment != null) {
            libraryDetailsPageFragment.refreshAdapter(i10);
        }
        super.refreshAdapter(i10);
    }
}
