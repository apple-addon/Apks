package h9;

import C3.C0993k;
import Dh.g;
import M9.p;
import M9.s;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.CompoundButton;
import androidx.fragment.app.ActivityC2871t;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.l;
import com.apple.android.music.R;
import com.apple.android.music.common.ActivityViewModel;
import com.apple.android.music.common.C3466g;
import com.apple.android.music.common.D0;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.common.r;
import com.apple.android.music.library.fragments.LibraryFragment;
import com.apple.android.music.library.model.LibrarySections;
import com.apple.android.music.library.model.LibraryState;
import com.apple.android.music.library.model.LibraryStateInterpretor;
import com.apple.android.music.library2.LibraryViewModel;
import com.apple.android.music.model.AlbumCollectionItem;
import com.apple.android.music.model.BaseCollectionItemView;
import com.apple.android.music.model.BaseShow;
import com.apple.android.music.model.CollectionItemView;
import p202ja.Y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class d extends r {

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public int f59097T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public LibraryState f59098U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final LibraryViewModel f59099V;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements p448w2.a<Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ CollectionItemView f59100a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ View f59101b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f59102c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ d f59103d;

        public a(int i10, View view, CollectionItemView collectionItemView, d dVar) {
            this.f59103d = dVar;
            this.f59100a = collectionItemView;
            this.f59101b = view;
            this.f59102c = i10;
        }

        @Override // p448w2.a
        public final void accept(Boolean bool) {
            if (bool.booleanValue()) {
                return;
            }
            this.f59103d.a0(this.f59100a, this.f59101b, this.f59102c, null);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements g<l, com.apple.android.mediaservices.utils.b<CollectionItemView>> {
        @Override // Dh.g
        /* JADX INFO: renamed from: apply */
        public final com.apple.android.mediaservices.utils.b<CollectionItemView> mo3apply(l lVar) throws Throwable {
            l lVar2 = lVar;
            if (lVar2 == null || lVar2.getItemCount() != 1) {
                return new com.apple.android.mediaservices.utils.b<>(null);
            }
            CollectionItemView itemAtIndex = lVar2.getItemAtIndex(0);
            lVar2.release();
            return new com.apple.android.mediaservices.utils.b<>(itemAtIndex);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c implements Dh.e<com.apple.android.mediaservices.utils.b<CollectionItemView>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ View f59104a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f59105b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ CollectionItemView f59106c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ d f59107d;

        public c(int i10, View view, CollectionItemView collectionItemView, d dVar) {
            this.f59107d = dVar;
            this.f59104a = view;
            this.f59105b = i10;
            this.f59106c = collectionItemView;
        }

        @Override // Dh.e
        public final void accept(com.apple.android.mediaservices.utils.b<CollectionItemView> bVar) throws Throwable {
            com.apple.android.mediaservices.utils.b<CollectionItemView> bVar2 = bVar;
            boolean zB = bVar2.b();
            int i10 = this.f59105b;
            View view = this.f59104a;
            d dVar = this.f59107d;
            if (zB) {
                d.super.s(i10, view, this.f59106c);
            } else {
                d.super.s(i10, view, bVar2.a());
            }
        }
    }

    public d(Context context, C3466g c3466g, LibraryState libraryState, LibraryViewModel libraryViewModel) {
        super(context, null);
        this.f59097T = -1;
        this.f41694a = c3466g;
        this.f59098U = libraryState;
        if (libraryViewModel == null) {
            BaseActivity owner = K();
            kotlin.jvm.internal.l.g(owner, "owner");
            f0 viewModelStore = owner.getViewModelStore();
            e0.c defaultViewModelProviderFactory = owner.getDefaultViewModelProviderFactory();
            p413u3.d dVarC = C0993k.c(defaultViewModelProviderFactory, "factory", viewModelStore, defaultViewModelProviderFactory, owner.getDefaultViewModelCreationExtras());
            p445vi.d dVarK = p287ni.a.k(LibraryViewModel.class);
            String strH = dVarK.h();
            if (strH == null) {
                throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
            }
            libraryViewModel = (LibraryViewModel) dVarC.a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strH), dVarK);
        }
        this.f59099V = libraryViewModel;
    }

    public static void y0(AlbumCollectionItem albumCollectionItem, Dh.e eVar) {
        M6.d dVar = new M6.d(MediaLibrary.e.EntityTypeTrack, M6.d.b.ID_TYPE_PID, albumCollectionItem.getRepresentativeItemPersistentID());
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        if (mediaLibraryD0 != null) {
            ((com.apple.android.medialibrary.library.a) mediaLibraryD0).C(dVar, null).h(new b()).i(p502yh.a.a()).j(eVar, new D0().a());
        } else {
            try {
                eVar.accept(new com.apple.android.mediaservices.utils.b());
            } catch (Throwable unused) {
            }
        }
    }

    @Override // com.apple.android.music.common.r
    public final s.a E(BaseActivity baseActivity, int i10, CollectionItemView collectionItemView, String str, View view) {
        s.a aVarG = G(baseActivity, i10, collectionItemView, str, view);
        aVarG.f12367a.putString("playActivityFeatureNameSuffix", "recently_added");
        return aVarG;
    }

    @Override // com.apple.android.music.common.r
    public final boolean S() {
        LibraryState libraryState = this.f59098U;
        return libraryState == LibraryState.DOWNLOADED_MUSIC || libraryState == LibraryState.ADD_MUSIC_TO_PLAYLIST_DOWNLOADED_MUSIC;
    }

    @Override // com.apple.android.music.common.r, com.apple.android.music.common.R0
    public final void e(CompoundButton compoundButton, boolean z10, CollectionItemView collectionItemView, int i10) {
        if (collectionItemView == null || this.f59098U != LibraryState.LIBRARY_EDIT_CATEGORIES) {
            return;
        }
        if (collectionItemView.getPosition() == LibrarySections.DOWNLOADED.getPosition()) {
            Y.s();
        }
        collectionItemView.setInLibrary(z10);
    }

    @Override // com.apple.android.music.common.r
    public final boolean m0(BaseActivity baseActivity, CollectionItemView collectionItemView) {
        return true;
    }

    @Override // com.apple.android.music.common.r, com.apple.android.music.common.R0
    public final void n(int i10, View view, CollectionItemView collectionItemView) {
        super.n(i10, view, collectionItemView);
        LibraryViewModel libraryViewModel = this.f59099V;
        if (libraryViewModel != null) {
            libraryViewModel.setIgnoreAllLibraryImportUpdates(true);
        }
    }

    @Override // com.apple.android.music.common.r
    public final void q0(ActivityC2871t activityC2871t, CollectionItemView collectionItemView, CollectionItemView collectionItemView2, int i10, boolean z10) {
        F9.a.b bVar = new F9.a.b();
        bVar.f4110a = S();
        this.f41704x = new F9.a(bVar);
        if (!(collectionItemView instanceof AlbumCollectionItem) || ((AlbumCollectionItem) collectionItemView).getAlbumMediaType() != 1) {
            r0(activityC2871t, collectionItemView, collectionItemView2, i10, false, z10, false, null);
            return;
        }
        CollectionItemView collectionItemViewMo18clone = ((BaseCollectionItemView) collectionItemView).m17clone();
        collectionItemViewMo18clone.setImageUrl(null);
        r0(activityC2871t, collectionItemViewMo18clone, collectionItemView2, i10, false, z10, true, null);
    }

    @Override // com.apple.android.music.common.r, com.apple.android.music.common.R0
    public final boolean s(int i10, View view, CollectionItemView collectionItemView) {
        if (collectionItemView.getContentType() != 3) {
            return super.s(i10, view, collectionItemView);
        }
        AlbumCollectionItem albumCollectionItem = (AlbumCollectionItem) collectionItemView;
        int albumMediaType = albumCollectionItem.getAlbumMediaType();
        if (albumCollectionItem.getItemCount() != 1 || (albumMediaType != 4 && !collectionItemView.getId().equals("0"))) {
            return super.s(i10, view, collectionItemView);
        }
        y0(albumCollectionItem, new c(i10, view, collectionItemView, this));
        return true;
    }

    @Override // com.apple.android.music.common.r, com.apple.android.music.common.R0
    public final void t(View view, CollectionItemView collectionItemView) {
        collectionItemView.getContentType();
        if (collectionItemView.getContentType() == 40) {
            p248lh.b.b().f(new LibraryFragment.ReinitializeLibraryUpdateEvent());
        } else {
            super.t(view, collectionItemView);
        }
    }

    @Override // com.apple.android.music.common.r, com.apple.android.music.common.R0
    public final void z(int i10, View view, CollectionItemView collectionItemView) {
        if (collectionItemView != null) {
            if (this.f59098U == LibraryState.LIBRARY_EDIT_CATEGORIES) {
                collectionItemView.setInLibrary(!collectionItemView.isInLibrary());
                return;
            }
            if (collectionItemView.getContentType() != 17) {
                if (collectionItemView.getContentType() == 26) {
                    f0((BaseShow) collectionItemView, K(), view);
                    return;
                }
                if (collectionItemView.getContentType() == 33) {
                    g0(collectionItemView, K(), false, view);
                    return;
                }
                if (collectionItemView.getContentType() != 3) {
                    a0(collectionItemView, view, i10, null);
                    return;
                }
                AlbumCollectionItem albumCollectionItem = (AlbumCollectionItem) collectionItemView;
                int albumMediaType = albumCollectionItem.getAlbumMediaType();
                if (this.f59098U == LibraryState.ADD_MUSIC_TO_PLAYLIST) {
                    a0(collectionItemView, view, i10, null);
                    return;
                } else if (albumCollectionItem.getItemCount() == 1 && (albumMediaType == 4 || albumMediaType == 1)) {
                    y0(albumCollectionItem, new e(new a(i10, view, collectionItemView, this), K()));
                    return;
                } else {
                    a0(collectionItemView, view, i10, null);
                    return;
                }
            }
            if (i10 != 35) {
                int position = collectionItemView.getPosition();
                Bundle bundle = new Bundle();
                if (position == LibrarySections.DOWNLOADED.getPosition()) {
                    bundle.putInt("intent_destination_id", R.id.action_library_download);
                    bundle.putBoolean("intent_key_library_downloaded_music", true);
                    BaseActivity owner = K();
                    kotlin.jvm.internal.l.g(owner, "owner");
                    f0 viewModelStore = owner.getViewModelStore();
                    e0.c defaultViewModelProviderFactory = owner.getDefaultViewModelProviderFactory();
                    p413u3.d dVarC = C0993k.c(defaultViewModelProviderFactory, "factory", viewModelStore, defaultViewModelProviderFactory, owner.getDefaultViewModelCreationExtras());
                    p445vi.d dVarK = p287ni.a.k(ActivityViewModel.class);
                    String strH = dVarK.h();
                    if (strH == null) {
                        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
                    }
                    ActivityViewModel activityViewModel = (ActivityViewModel) dVarC.a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strH), dVarK);
                    BaseActivity owner2 = K();
                    kotlin.jvm.internal.l.g(owner2, "owner");
                    f0 viewModelStore2 = owner2.getViewModelStore();
                    e0.c defaultViewModelProviderFactory2 = owner2.getDefaultViewModelProviderFactory();
                    p413u3.d dVarC2 = C0993k.c(defaultViewModelProviderFactory2, "factory", viewModelStore2, defaultViewModelProviderFactory2, owner2.getDefaultViewModelCreationExtras());
                    p445vi.d dVarK2 = p287ni.a.k(LibraryViewModel.class);
                    String strH2 = dVarK2.h();
                    if (strH2 == null) {
                        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
                    }
                    if (!LibraryStateInterpretor.generateState(((LibraryViewModel) dVarC2.a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strH2), dVarK2)).getCurrentLibraryState()).isDownloadMode()) {
                        activityViewModel.notifyEvent(70, Boolean.TRUE);
                    }
                } else if (position == LibrarySections.SHOWS.getPosition()) {
                    bundle.putInt("intent_destination_id", R.id.library_show_details_fragment);
                    LibraryState libraryState = this.f59098U;
                    bundle.putBoolean("intent_key_library_downloaded_music", libraryState == LibraryState.DOWNLOADED_MUSIC || libraryState == LibraryState.ADD_MUSIC_TO_PLAYLIST_DOWNLOADED_MUSIC);
                } else {
                    bundle.putInt("intent_destination_id", R.id.library_details_fragment);
                    LibraryState libraryState2 = this.f59098U;
                    bundle.putBoolean("intent_key_library_downloaded_music", libraryState2 == LibraryState.DOWNLOADED_MUSIC || libraryState2 == LibraryState.ADD_MUSIC_TO_PLAYLIST_DOWNLOADED_MUSIC);
                }
                bundle.putString("intent_key_library_detail_title", collectionItemView.getTitle());
                bundle.putInt("intent_key_library_detail_pagetype_position", position);
                LibraryState libraryState3 = this.f59098U;
                if (libraryState3 != LibraryState.ADD_MUSIC_TO_PLAYLIST && libraryState3 != LibraryState.ADD_MUSIC_TO_PLAYLIST_DOWNLOADED_MUSIC) {
                    com.apple.android.music.metrics.b.C(K(), collectionItemView);
                    p.o(view, bundle.getInt("intent_destination_id", R.id.destination_none), bundle);
                } else {
                    bundle.putBoolean("intent_key_library_add_music", true);
                    bundle.putInt("intent_key_playlist_track_count", this.f41696c);
                    bundle.putInt("intent_key_playlist_edit_ongoing", this.f59097T);
                    p.o(view, bundle.getInt("intent_destination_id", R.id.destination_none), bundle);
                }
            }
        }
    }
}
