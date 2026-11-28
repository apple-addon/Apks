package com.apple.android.music.library.fragments;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.C2853a;
import androidx.fragment.app.ComponentCallbacksC2867o;
import com.apple.android.music.R;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.library.model.LibrarySections;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class LibraryDetailsFragment extends BaseActivityFragment {
    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    /* JADX INFO: renamed from: isMetricEnabled */
    public final boolean getF48913l0() {
        return true;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        p144gc.d dVarD = p144gc.d.d();
        Context context = getContext();
        dVarD.getClass();
        p144gc.d.f(context);
        Bundle arguments = getArguments();
        if (arguments == null || !arguments.containsKey("intent_key_library_detail_pagetype_position")) {
            return;
        }
        pushPlayActivityFeatureName(LibrarySections.getItemAtPosition(arguments.getInt("intent_key_library_detail_pagetype_position", LibrarySections.ALBUMS.getPosition())).getPlayActivityFeatureName());
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        super.onCreateView(layoutInflater, viewGroup, bundle);
        View viewInflate = layoutInflater.inflate(R.layout.library_detail_page, viewGroup, false);
        androidx.fragment.app.G childFragmentManager = getChildFragmentManager();
        LibraryDetailsPageFragment libraryDetailsPageFragment = (LibraryDetailsPageFragment) childFragmentManager.E("StaticLibraryDetailsFragment");
        if (libraryDetailsPageFragment == null) {
            Bundle arguments = getArguments();
            libraryDetailsPageFragment = new LibraryDetailsPageFragment();
            libraryDetailsPageFragment.setArguments(arguments);
        }
        if (!libraryDetailsPageFragment.isAdded() && !childFragmentManager.Q()) {
            C2853a c2853a = new C2853a(childFragmentManager);
            c2853a.d(R.id.detailsfragment_viewstub, libraryDetailsPageFragment, "StaticLibraryDetailsFragment", 1);
            c2853a.h(false);
        }
        return viewInflate;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        LibraryDetailsPageFragment libraryDetailsPageFragment;
        androidx.fragment.app.G childFragmentManager = getChildFragmentManager();
        if (childFragmentManager != null) {
            ComponentCallbacksC2867o componentCallbacksC2867oE = childFragmentManager.E("StaticLibraryDetailsFragment");
            if (componentCallbacksC2867oE instanceof LibraryDetailsPageFragment) {
                libraryDetailsPageFragment = (LibraryDetailsPageFragment) componentCallbacksC2867oE;
            } else {
                libraryDetailsPageFragment = null;
            }
        } else {
            libraryDetailsPageFragment = null;
        }
        return libraryDetailsPageFragment != null ? libraryDetailsPageFragment.onOptionsItemSelected(menuItem) : super.onOptionsItemSelected(menuItem);
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void refreshAdapter(int i10) {
        LibraryDetailsPageFragment libraryDetailsPageFragment = (LibraryDetailsPageFragment) getChildFragmentManager().E("StaticLibraryDetailsFragment");
        if (libraryDetailsPageFragment != null) {
            libraryDetailsPageFragment.refreshAdapter(i10);
        }
        super.refreshAdapter(i10);
    }
}
