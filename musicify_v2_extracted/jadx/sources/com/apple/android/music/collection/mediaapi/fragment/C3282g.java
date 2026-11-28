package com.apple.android.music.collection.mediaapi.fragment;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.ActivityC2871t;
import com.apple.android.music.R;
import com.apple.android.music.collection.fragment.DialogHostFragmentKt;
import com.apple.android.music.common.ActivityViewModel;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.C3487q0;
import com.apple.android.music.common.C3492t0;
import com.apple.android.music.library.model.LibrarySections;
import com.apple.android.music.library.model.LibraryState;
import com.apple.android.music.library.model.LibraryStateInterpretor;
import com.apple.android.music.library2.LibraryViewModel;
import com.apple.android.music.library3.LibraryComposeContentFragment;
import com.apple.android.music.model.CommonHeaderCollectionItem;
import com.apple.android.music.playback.player.drm.fpdi.FPDILicenseRequest;
import com.apple.android.music.player.C3882a;
import com.apple.android.music.search2.RecentlySearchedEpoxyController;
import com.apple.android.music.search2.RecentlySearchedFragment;
import com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment;
import com.apple.android.music.social.fragments.SocialProfileFollowRequestsFragment;
import com.google.android.material.card.MaterialCardView;
import kotlin.Unit;
import p338q8.AbstractC6053p0;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3282g implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39140a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f39141b;

    public /* synthetic */ C3282g(Object obj, int i10) {
        this.f39140a = i10;
        this.f39141b = obj;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        int i10;
        int i11 = 1;
        Object obj2 = this.f39141b;
        switch (this.f39140a) {
            case 0:
                p252m1.A a10 = (p252m1.A) obj;
                AlbumFragment albumFragment = (AlbumFragment) obj2;
                View view = albumFragment.f38641y;
                if (view == null) {
                    kotlin.jvm.internal.l.m("classicalPrestoTooltipViewLayout");
                    throw null;
                }
                if (!view.isLaidOut() || view.isLayoutRequested()) {
                    view.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC3306o(albumFragment, a10));
                } else {
                    AbstractC6053p0 abstractC6053p0 = albumFragment.f38634e;
                    if (abstractC6053p0 == null) {
                        kotlin.jvm.internal.l.m("mBinding");
                        throw null;
                    }
                    MaterialCardView materialCardView = abstractC6053p0.f73167b0.f71144X;
                    View view2 = albumFragment.f38641y;
                    if (view2 == null) {
                        kotlin.jvm.internal.l.m("classicalPrestoTooltipViewLayout");
                        throw null;
                    }
                    BaseActivityFragment.configureTooltipPointer$default(albumFragment, materialCardView, view2, null, a10, 4, null);
                }
                return Unit.f62964a;
            case 1:
                LibrarySections librarySection = (LibrarySections) obj;
                int i12 = LibraryComposeContentFragment.f44381U;
                kotlin.jvm.internal.l.g(librarySection, "librarySection");
                LibraryComposeContentFragment libraryComposeContentFragment = (LibraryComposeContentFragment) obj2;
                LibraryState currentLibraryState = libraryComposeContentFragment.getLibraryViewModel().getCurrentLibraryState();
                libraryComposeContentFragment.setPlayActivityFeatureName("library");
                LibraryState libraryState = LibraryState.LIBRARY_EDIT_PINS;
                if (currentLibraryState == libraryState && libraryComposeContentFragment.getLibraryViewModel().getCurrentLibraryState() == libraryState) {
                    LibraryViewModel libraryViewModel = libraryComposeContentFragment.getLibraryViewModel();
                    LibraryStateInterpretor.State stateGenerateState = LibraryStateInterpretor.generateState(LibraryState.NORMAL);
                    kotlin.jvm.internal.l.f(stateGenerateState, "generateState(...)");
                    libraryViewModel.notifyModeChanged(stateGenerateState);
                }
                if (currentLibraryState != LibraryState.LIBRARY_EDIT_CATEGORIES) {
                    Bundle bundle = new Bundle();
                    int i13 = LibraryComposeContentFragment.l.f44447b[librarySection.ordinal()];
                    if (i13 == 1) {
                        bundle.putBoolean("intent_key_library_downloaded_music", true);
                        if (!libraryComposeContentFragment.getLibraryViewModel().isDownloadedMusicMode()) {
                            ActivityC2871t activityC2871tRequireActivity = libraryComposeContentFragment.requireActivity();
                            kotlin.jvm.internal.l.f(activityC2871tRequireActivity, "requireActivity(...)");
                            new com.apple.android.music.library3.A(activityC2871tRequireActivity);
                            p445vi.d dVarB = kotlin.jvm.internal.G.f62970a.b(ActivityViewModel.class);
                            new C3487q0(activityC2871tRequireActivity, i11);
                            new E1.Q(activityC2871tRequireActivity, i11);
                            androidx.lifecycle.f0 viewModelStore = activityC2871tRequireActivity.getViewModelStore();
                            androidx.lifecycle.e0.c factory = activityC2871tRequireActivity.getDefaultViewModelProviderFactory();
                            p374s3.a defaultViewModelCreationExtras = activityC2871tRequireActivity.getDefaultViewModelCreationExtras();
                            kotlin.jvm.internal.l.g(factory, "factory");
                            p413u3.d dVar = new p413u3.d(viewModelStore, factory, defaultViewModelCreationExtras);
                            String strH = dVarB.h();
                            if (strH == null) {
                                throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
                            }
                            ((ActivityViewModel) dVar.a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strH), dVarB)).notifyEvent(70, Boolean.TRUE);
                        }
                        i10 = R.id.action_library_download;
                    } else if (i13 == 2) {
                        bundle.putBoolean("intent_key_library_downloaded_music", currentLibraryState == LibraryState.DOWNLOADED_MUSIC || currentLibraryState == LibraryState.ADD_MUSIC_TO_PLAYLIST_DOWNLOADED_MUSIC);
                        i10 = R.id.library_show_details_fragment;
                    } else if (i13 != 3) {
                        bundle.putBoolean("intent_key_library_downloaded_music", currentLibraryState == LibraryState.DOWNLOADED_MUSIC || currentLibraryState == LibraryState.ADD_MUSIC_TO_PLAYLIST_DOWNLOADED_MUSIC);
                        i10 = R.id.library_details_fragment;
                    } else {
                        DialogHostFragmentKt.b(bundle);
                        i10 = R.id.downloading_fragment;
                    }
                    int i14 = i10;
                    bundle.putString("intent_key_library_detail_title", libraryComposeContentFragment.getString(librarySection.getTitleResourceId()));
                    bundle.putInt("intent_key_library_detail_pagetype_position", librarySection.getPosition());
                    if (currentLibraryState == LibraryState.ADD_MUSIC_TO_PLAYLIST || currentLibraryState == LibraryState.ADD_MUSIC_TO_PLAYLIST_DOWNLOADED_MUSIC) {
                        bundle.putBoolean("intent_key_library_add_music", true);
                        C3492t0 c3492t0 = libraryComposeContentFragment.f44384M;
                        bundle.putInt("intent_key_playlist_track_count", c3492t0 != null ? c3492t0.f41696c : 0);
                    } else {
                        com.apple.android.music.metrics.b.C(libraryComposeContentFragment.requireContext(), new CommonHeaderCollectionItem(libraryComposeContentFragment.getString(librarySection.getTitleResourceId())));
                    }
                    M9.p.p(E1.M.g(libraryComposeContentFragment), i14, bundle, null, null, 12);
                }
                return Unit.f62964a;
            case 2:
                return FPDILicenseRequest.generateChallenge$lambda$5$lambda$4$lambda$2((FPDILicenseRequest) obj2, (byte[]) obj);
            case 3:
                C3882a c3882a = (C3882a) obj;
                RecentlySearchedEpoxyController recentlySearchedEpoxyController = ((RecentlySearchedFragment) obj2).f49055g0;
                if (recentlySearchedEpoxyController != null) {
                    kotlin.jvm.internal.l.d(c3882a);
                    recentlySearchedEpoxyController.setPlaybackState(c3882a);
                }
                return Unit.f62964a;
            case 4:
                Boolean bool = (Boolean) obj;
                bool.getClass();
                ((InternalDebugSettingsFragment) obj2).f49390c.setValue(bool);
                return Unit.f62964a;
            case 5:
                String id2 = (String) obj;
                kotlin.jvm.internal.l.g(id2, "id");
                int i15 = SocialProfileFollowRequestsFragment.f50059b;
                ((SocialProfileFollowRequestsFragment) obj2).r1().approve(id2);
                return Unit.f62964a;
            default:
                Sb.P1 state = (Sb.P1) obj;
                kotlin.jvm.internal.l.g(state, "state");
                ((InterfaceC7000t0) obj2).setValue(Boolean.valueOf(state == Sb.P1.Start));
                return Unit.f62964a;
        }
    }
}
