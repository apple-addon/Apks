package com.apple.android.music.collection.mediaapi.fragment;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.ActivityC9033t;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import com.apple.android.music.R;
import com.apple.android.music.collection.fragment.DialogHostFragmentKt;
import com.apple.android.music.common.ActivityViewModel;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.C11930q0;
import com.apple.android.music.common.C11950t0;
import com.apple.android.music.library.model.LibrarySections;
import com.apple.android.music.library.model.LibraryState;
import com.apple.android.music.library.model.LibraryStateInterpretor;
import com.apple.android.music.library2.LibraryViewModel;
import com.apple.android.music.library3.C12877A;
import com.apple.android.music.library3.LibraryComposeContentFragment;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.model.CommonHeaderCollectionItem;
import com.apple.android.music.playback.player.drm.fpdi.FPDILicenseRequest;
import com.apple.android.music.player.C13641a;
import com.apple.android.music.search2.RecentlySearchedEpoxyController;
import com.apple.android.music.search2.RecentlySearchedFragment;
import com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment;
import com.apple.android.music.social.fragments.SocialProfileFollowRequestsFragment;
import com.google.android.material.card.MaterialCardView;
import kotlin.Unit;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p089E1.C0953M;
import p089E1.C0957Q;
import p262M9.C3671p;
import p389Sb.EnumC5929P1;
import p757m1.InterfaceC20458A;
import p803oi.InterfaceC21233l;
import p829q8.AbstractC22577p0;
import p865s3.AbstractC23015a;
import p890u3.C23411d;
import p984z0.InterfaceC25623t0;
import vi.InterfaceC23815d;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C10979g implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f40317a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f40318b;

    public /* synthetic */ C10979g(Object obj, int i10) {
        this.f40317a = i10;
        this.f40318b = obj;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        int i10;
        int i11 = 1;
        Object obj2 = this.f40318b;
        switch (this.f40317a) {
            case 0:
                InterfaceC20458A interfaceC20458A = (InterfaceC20458A) obj;
                AlbumFragment albumFragment = (AlbumFragment) obj2;
                View view = albumFragment.f39811y;
                if (view == null) {
                    C19981l.m26531m("classicalPrestoTooltipViewLayout");
                    throw null;
                }
                if (!view.isLaidOut() || view.isLayoutRequested()) {
                    view.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC11008o(albumFragment, interfaceC20458A));
                } else {
                    AbstractC22577p0 abstractC22577p0 = albumFragment.f39803e;
                    if (abstractC22577p0 == null) {
                        C19981l.m26531m("mBinding");
                        throw null;
                    }
                    MaterialCardView materialCardView = abstractC22577p0.f74875b0.f72852X;
                    View view2 = albumFragment.f39811y;
                    if (view2 == null) {
                        C19981l.m26531m("classicalPrestoTooltipViewLayout");
                        throw null;
                    }
                    BaseActivityFragment.configureTooltipPointer$default(albumFragment, materialCardView, view2, null, interfaceC20458A, 4, null);
                }
                return Unit.f64582a;
            case 1:
                LibrarySections librarySection = (LibrarySections) obj;
                int i12 = LibraryComposeContentFragment.f45610U;
                C19981l.m26525g(librarySection, "librarySection");
                LibraryComposeContentFragment libraryComposeContentFragment = (LibraryComposeContentFragment) obj2;
                LibraryState currentLibraryState = libraryComposeContentFragment.getLibraryViewModel().getCurrentLibraryState();
                libraryComposeContentFragment.setPlayActivityFeatureName("library");
                LibraryState libraryState = LibraryState.LIBRARY_EDIT_PINS;
                if (currentLibraryState == libraryState && libraryComposeContentFragment.getLibraryViewModel().getCurrentLibraryState() == libraryState) {
                    LibraryViewModel libraryViewModel = libraryComposeContentFragment.getLibraryViewModel();
                    LibraryStateInterpretor.State stateGenerateState = LibraryStateInterpretor.generateState(LibraryState.NORMAL);
                    C19981l.m26524f(stateGenerateState, "generateState(...)");
                    libraryViewModel.notifyModeChanged(stateGenerateState);
                }
                if (currentLibraryState != LibraryState.LIBRARY_EDIT_CATEGORIES) {
                    Bundle bundle = new Bundle();
                    int i13 = LibraryComposeContentFragment.C12921l.f45677b[librarySection.ordinal()];
                    if (i13 == 1) {
                        bundle.putBoolean("intent_key_library_downloaded_music", true);
                        if (!libraryComposeContentFragment.getLibraryViewModel().isDownloadedMusicMode()) {
                            ActivityC9033t activityC9033tRequireActivity = libraryComposeContentFragment.requireActivity();
                            C19981l.m26524f(activityC9033tRequireActivity, "requireActivity(...)");
                            new C12877A(activityC9033tRequireActivity);
                            InterfaceC23815d interfaceC23815dMo26494b = C19965G.f64588a.mo26494b(ActivityViewModel.class);
                            new C11930q0(activityC9033tRequireActivity, i11);
                            new C0957Q(activityC9033tRequireActivity, i11);
                            C9167f0 viewModelStore = activityC9033tRequireActivity.getViewModelStore();
                            C9165e0.c factory = activityC9033tRequireActivity.getDefaultViewModelProviderFactory();
                            AbstractC23015a defaultViewModelCreationExtras = activityC9033tRequireActivity.getDefaultViewModelCreationExtras();
                            C19981l.m26525g(factory, "factory");
                            C23411d c23411d = new C23411d(viewModelStore, factory, defaultViewModelCreationExtras);
                            String strMo26514h = interfaceC23815dMo26494b.mo26514h();
                            if (strMo26514h == null) {
                                throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
                            }
                            ((ActivityViewModel) c23411d.m29701a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strMo26514h), interfaceC23815dMo26494b)).notifyEvent(70, Boolean.TRUE);
                        }
                        i10 = R.id.action_library_download;
                    } else if (i13 == 2) {
                        bundle.putBoolean("intent_key_library_downloaded_music", currentLibraryState == LibraryState.DOWNLOADED_MUSIC || currentLibraryState == LibraryState.ADD_MUSIC_TO_PLAYLIST_DOWNLOADED_MUSIC);
                        i10 = R.id.library_show_details_fragment;
                    } else if (i13 != 3) {
                        bundle.putBoolean("intent_key_library_downloaded_music", currentLibraryState == LibraryState.DOWNLOADED_MUSIC || currentLibraryState == LibraryState.ADD_MUSIC_TO_PLAYLIST_DOWNLOADED_MUSIC);
                        i10 = R.id.library_details_fragment;
                    } else {
                        DialogHostFragmentKt.m15259b(bundle);
                        i10 = R.id.downloading_fragment;
                    }
                    int i14 = i10;
                    bundle.putString("intent_key_library_detail_title", libraryComposeContentFragment.getString(librarySection.getTitleResourceId()));
                    bundle.putInt("intent_key_library_detail_pagetype_position", librarySection.getPosition());
                    if (currentLibraryState == LibraryState.ADD_MUSIC_TO_PLAYLIST || currentLibraryState == LibraryState.ADD_MUSIC_TO_PLAYLIST_DOWNLOADED_MUSIC) {
                        bundle.putBoolean("intent_key_library_add_music", true);
                        C11950t0 c11950t0 = libraryComposeContentFragment.f45613M;
                        bundle.putInt("intent_key_playlist_track_count", c11950t0 != null ? c11950t0.f42889c : 0);
                    } else {
                        EnumC13331b.m16896C(libraryComposeContentFragment.requireContext(), new CommonHeaderCollectionItem(libraryComposeContentFragment.getString(librarySection.getTitleResourceId())));
                    }
                    C3671p.m5699p(C0953M.m1666g(libraryComposeContentFragment), i14, bundle, null, null, 12);
                }
                return Unit.f64582a;
            case 2:
                return FPDILicenseRequest.generateChallenge$lambda$5$lambda$4$lambda$2((FPDILicenseRequest) obj2, (byte[]) obj);
            case 3:
                C13641a c13641a = (C13641a) obj;
                RecentlySearchedEpoxyController recentlySearchedEpoxyController = ((RecentlySearchedFragment) obj2).f50422g0;
                if (recentlySearchedEpoxyController != null) {
                    C19981l.m26522d(c13641a);
                    recentlySearchedEpoxyController.setPlaybackState(c13641a);
                }
                return Unit.f64582a;
            case 4:
                Boolean bool = (Boolean) obj;
                bool.getClass();
                ((InternalDebugSettingsFragment) obj2).f50759c.setValue(bool);
                return Unit.f64582a;
            case 5:
                String id2 = (String) obj;
                C19981l.m26525g(id2, "id");
                int i15 = SocialProfileFollowRequestsFragment.f51430b;
                ((SocialProfileFollowRequestsFragment) obj2).m19140r1().approve(id2);
                return Unit.f64582a;
            default:
                EnumC5929P1 state = (EnumC5929P1) obj;
                C19981l.m26525g(state, "state");
                ((InterfaceC25623t0) obj2).setValue(Boolean.valueOf(state == EnumC5929P1.Start));
                return Unit.f64582a;
        }
    }
}
