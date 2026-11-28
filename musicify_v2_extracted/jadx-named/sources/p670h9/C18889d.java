package p670h9;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.CompoundButton;
import androidx.fragment.app.ActivityC9033t;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.mediaservices.utils.C10530b;
import com.apple.android.music.R;
import com.apple.android.music.common.ActivityViewModel;
import com.apple.android.music.common.C11497D0;
import com.apple.android.music.common.C11909g;
import com.apple.android.music.common.C11931r;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.library.fragments.LibraryFragment;
import com.apple.android.music.library.model.LibrarySections;
import com.apple.android.music.library.model.LibraryState;
import com.apple.android.music.library.model.LibraryStateInterpretor;
import com.apple.android.music.library2.LibraryViewModel;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.model.AlbumCollectionItem;
import com.apple.android.music.model.BaseCollectionItemView;
import com.apple.android.music.model.BaseShow;
import com.apple.android.music.model.CollectionItemView;
import kotlin.jvm.internal.C19981l;
import ni.C20883a;
import p047C3.C0532k;
import p083Dh.InterfaceC0873e;
import p083Dh.InterfaceC0875g;
import p118F9.C1355a;
import p259M6.C3651d;
import p262M9.C3671p;
import p262M9.C3674s;
import p712ja.C19412Y;
import p753lh.C20390b;
import p890u3.C23411d;
import p922w2.InterfaceC24286a;
import p979yh.C25431a;
import vi.InterfaceC23815d;

/* JADX INFO: renamed from: h9.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C18889d extends C11931r {

    /* JADX INFO: renamed from: T */
    public int f60657T;

    /* JADX INFO: renamed from: U */
    public LibraryState f60658U;

    /* JADX INFO: renamed from: V */
    public final LibraryViewModel f60659V;

    /* JADX INFO: renamed from: h9.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements InterfaceC24286a<Boolean> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ CollectionItemView f60660a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ View f60661b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ int f60662c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C18889d f60663d;

        public a(int i10, View view, CollectionItemView collectionItemView, C18889d c18889d) {
            this.f60663d = c18889d;
            this.f60660a = collectionItemView;
            this.f60661b = view;
            this.f60662c = i10;
        }

        @Override // p922w2.InterfaceC24286a
        public final void accept(Boolean bool) {
            if (bool.booleanValue()) {
                return;
            }
            this.f60663d.m16077a0(this.f60660a, this.f60661b, this.f60662c, null);
        }
    }

    /* JADX INFO: renamed from: h9.d$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b implements InterfaceC0875g<AbstractC10525l, C10530b<CollectionItemView>> {
        @Override // p083Dh.InterfaceC0875g
        /* JADX INFO: renamed from: apply */
        public final C10530b<CollectionItemView> mo32311apply(AbstractC10525l abstractC10525l) throws Throwable {
            AbstractC10525l abstractC10525l2 = abstractC10525l;
            if (abstractC10525l2 == null || abstractC10525l2.getItemCount() != 1) {
                return new C10530b<>(null);
            }
            CollectionItemView itemAtIndex = abstractC10525l2.getItemAtIndex(0);
            abstractC10525l2.release();
            return new C10530b<>(itemAtIndex);
        }
    }

    /* JADX INFO: renamed from: h9.d$c */
    /* JADX INFO: compiled from: MusicApp */
    public class c implements InterfaceC0873e<C10530b<CollectionItemView>> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ View f60664a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ int f60665b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ CollectionItemView f60666c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C18889d f60667d;

        public c(int i10, View view, CollectionItemView collectionItemView, C18889d c18889d) {
            this.f60667d = c18889d;
            this.f60664a = view;
            this.f60665b = i10;
            this.f60666c = collectionItemView;
        }

        @Override // p083Dh.InterfaceC0873e
        public final void accept(C10530b<CollectionItemView> c10530b) throws Throwable {
            C10530b<CollectionItemView> c10530b2 = c10530b;
            boolean zM15175b = c10530b2.m15175b();
            int i10 = this.f60665b;
            View view = this.f60664a;
            C18889d c18889d = this.f60667d;
            if (zM15175b) {
                C18889d.super.mo15846s(i10, view, this.f60666c);
            } else {
                C18889d.super.mo15846s(i10, view, c10530b2.m15174a());
            }
        }
    }

    public C18889d(Context context, C11909g c11909g, LibraryState libraryState, LibraryViewModel libraryViewModel) {
        super(context, null);
        this.f60657T = -1;
        this.f42887a = c11909g;
        this.f60658U = libraryState;
        if (libraryViewModel == null) {
            BaseActivity owner = m16067K();
            C19981l.m26525g(owner, "owner");
            C9167f0 viewModelStore = owner.getViewModelStore();
            C9165e0.c defaultViewModelProviderFactory = owner.getDefaultViewModelProviderFactory();
            C23411d c23411dM1027c = C0532k.m1027c(defaultViewModelProviderFactory, "factory", viewModelStore, defaultViewModelProviderFactory, owner.getDefaultViewModelCreationExtras());
            InterfaceC23815d interfaceC23815dM27454k = C20883a.m27454k(LibraryViewModel.class);
            String strMo26514h = interfaceC23815dM27454k.mo26514h();
            if (strMo26514h == null) {
                throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
            }
            libraryViewModel = (LibraryViewModel) c23411dM1027c.m29701a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strMo26514h), interfaceC23815dM27454k);
        }
        this.f60659V = libraryViewModel;
    }

    /* JADX INFO: renamed from: y0 */
    public static void m25120y0(AlbumCollectionItem albumCollectionItem, InterfaceC0873e interfaceC0873e) {
        C3651d c3651d = new C3651d(MediaLibrary.EnumC10500e.EntityTypeTrack, C3651d.b.ID_TYPE_PID, albumCollectionItem.getRepresentativeItemPersistentID());
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        if (mediaLibraryM15114d0 != null) {
            ((C10503a) mediaLibraryM15114d0).mo15063C(c3651d, null).m32293h(new b()).m32294i(C25431a.m31570a()).m32295j(interfaceC0873e, new C11497D0().m15767a());
        } else {
            try {
                interfaceC0873e.accept(new C10530b());
            } catch (Throwable unused) {
            }
        }
    }

    @Override // com.apple.android.music.common.C11931r
    /* JADX INFO: renamed from: E */
    public final C3674s.a mo16062E(BaseActivity baseActivity, int i10, CollectionItemView collectionItemView, String str, View view) {
        C3674s.a aVarMo16064G = mo16064G(baseActivity, i10, collectionItemView, str, view);
        aVarMo16064G.f12519a.putString("playActivityFeatureNameSuffix", "recently_added");
        return aVarMo16064G;
    }

    @Override // com.apple.android.music.common.C11931r
    /* JADX INFO: renamed from: S */
    public final boolean mo16071S() {
        LibraryState libraryState = this.f60658U;
        return libraryState == LibraryState.DOWNLOADED_MUSIC || libraryState == LibraryState.ADD_MUSIC_TO_PLAYLIST_DOWNLOADED_MUSIC;
    }

    @Override // com.apple.android.music.common.C11931r, com.apple.android.music.common.InterfaceC11571R0
    /* JADX INFO: renamed from: e */
    public final void mo2727e(CompoundButton compoundButton, boolean z10, CollectionItemView collectionItemView, int i10) {
        if (collectionItemView == null || this.f60658U != LibraryState.LIBRARY_EDIT_CATEGORIES) {
            return;
        }
        if (collectionItemView.getPosition() == LibrarySections.DOWNLOADED.getPosition()) {
            C19412Y.m25749s();
        }
        collectionItemView.setInLibrary(z10);
    }

    @Override // com.apple.android.music.common.C11931r
    /* JADX INFO: renamed from: m0 */
    public final boolean mo2731m0(BaseActivity baseActivity, CollectionItemView collectionItemView) {
        return true;
    }

    @Override // com.apple.android.music.common.C11931r, com.apple.android.music.common.InterfaceC11571R0
    /* JADX INFO: renamed from: n */
    public final void mo15844n(int i10, View view, CollectionItemView collectionItemView) {
        super.mo15844n(i10, view, collectionItemView);
        LibraryViewModel libraryViewModel = this.f60659V;
        if (libraryViewModel != null) {
            libraryViewModel.setIgnoreAllLibraryImportUpdates(true);
        }
    }

    @Override // com.apple.android.music.common.C11931r
    /* JADX INFO: renamed from: q0 */
    public final void mo16088q0(ActivityC9033t activityC9033t, CollectionItemView collectionItemView, CollectionItemView collectionItemView2, int i10, boolean z10) {
        C1355a.b bVar = new C1355a.b();
        bVar.f4125a = mo16071S();
        this.f42898x = new C1355a(bVar);
        if (!(collectionItemView instanceof AlbumCollectionItem) || ((AlbumCollectionItem) collectionItemView).getAlbumMediaType() != 1) {
            m16089r0(activityC9033t, collectionItemView, collectionItemView2, i10, false, z10, false, null);
            return;
        }
        CollectionItemView collectionItemViewMo32323clone = ((BaseCollectionItemView) collectionItemView).m32322clone();
        collectionItemViewMo32323clone.setImageUrl(null);
        m16089r0(activityC9033t, collectionItemViewMo32323clone, collectionItemView2, i10, false, z10, true, null);
    }

    @Override // com.apple.android.music.common.C11931r, com.apple.android.music.common.InterfaceC11571R0
    /* JADX INFO: renamed from: s */
    public final boolean mo15846s(int i10, View view, CollectionItemView collectionItemView) {
        if (collectionItemView.getContentType() != 3) {
            return super.mo15846s(i10, view, collectionItemView);
        }
        AlbumCollectionItem albumCollectionItem = (AlbumCollectionItem) collectionItemView;
        int albumMediaType = albumCollectionItem.getAlbumMediaType();
        if (albumCollectionItem.getItemCount() != 1 || (albumMediaType != 4 && !collectionItemView.getId().equals("0"))) {
            return super.mo15846s(i10, view, collectionItemView);
        }
        m25120y0(albumCollectionItem, new c(i10, view, collectionItemView, this));
        return true;
    }

    @Override // com.apple.android.music.common.C11931r, com.apple.android.music.common.InterfaceC11571R0
    /* JADX INFO: renamed from: t */
    public final void mo15847t(View view, CollectionItemView collectionItemView) {
        collectionItemView.getContentType();
        if (collectionItemView.getContentType() == 40) {
            C20390b.m26863b().m26867f(new LibraryFragment.ReinitializeLibraryUpdateEvent());
        } else {
            super.mo15847t(view, collectionItemView);
        }
    }

    @Override // com.apple.android.music.common.C11931r, com.apple.android.music.common.InterfaceC11571R0
    /* JADX INFO: renamed from: z */
    public final void mo2737z(int i10, View view, CollectionItemView collectionItemView) {
        if (collectionItemView != null) {
            if (this.f60658U == LibraryState.LIBRARY_EDIT_CATEGORIES) {
                collectionItemView.setInLibrary(!collectionItemView.isInLibrary());
                return;
            }
            if (collectionItemView.getContentType() != 17) {
                if (collectionItemView.getContentType() == 26) {
                    m16083f0((BaseShow) collectionItemView, m16067K(), view);
                    return;
                }
                if (collectionItemView.getContentType() == 33) {
                    m16084g0(collectionItemView, m16067K(), false, view);
                    return;
                }
                if (collectionItemView.getContentType() != 3) {
                    m16077a0(collectionItemView, view, i10, null);
                    return;
                }
                AlbumCollectionItem albumCollectionItem = (AlbumCollectionItem) collectionItemView;
                int albumMediaType = albumCollectionItem.getAlbumMediaType();
                if (this.f60658U == LibraryState.ADD_MUSIC_TO_PLAYLIST) {
                    m16077a0(collectionItemView, view, i10, null);
                    return;
                } else if (albumCollectionItem.getItemCount() == 1 && (albumMediaType == 4 || albumMediaType == 1)) {
                    m25120y0(albumCollectionItem, new C18890e(new a(i10, view, collectionItemView, this), m16067K()));
                    return;
                } else {
                    m16077a0(collectionItemView, view, i10, null);
                    return;
                }
            }
            if (i10 != 35) {
                int position = collectionItemView.getPosition();
                Bundle bundle = new Bundle();
                if (position == LibrarySections.DOWNLOADED.getPosition()) {
                    bundle.putInt("intent_destination_id", R.id.action_library_download);
                    bundle.putBoolean("intent_key_library_downloaded_music", true);
                    BaseActivity owner = m16067K();
                    C19981l.m26525g(owner, "owner");
                    C9167f0 viewModelStore = owner.getViewModelStore();
                    C9165e0.c defaultViewModelProviderFactory = owner.getDefaultViewModelProviderFactory();
                    C23411d c23411dM1027c = C0532k.m1027c(defaultViewModelProviderFactory, "factory", viewModelStore, defaultViewModelProviderFactory, owner.getDefaultViewModelCreationExtras());
                    InterfaceC23815d interfaceC23815dM27454k = C20883a.m27454k(ActivityViewModel.class);
                    String strMo26514h = interfaceC23815dM27454k.mo26514h();
                    if (strMo26514h == null) {
                        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
                    }
                    ActivityViewModel activityViewModel = (ActivityViewModel) c23411dM1027c.m29701a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strMo26514h), interfaceC23815dM27454k);
                    BaseActivity owner2 = m16067K();
                    C19981l.m26525g(owner2, "owner");
                    C9167f0 viewModelStore2 = owner2.getViewModelStore();
                    C9165e0.c defaultViewModelProviderFactory2 = owner2.getDefaultViewModelProviderFactory();
                    C23411d c23411dM1027c2 = C0532k.m1027c(defaultViewModelProviderFactory2, "factory", viewModelStore2, defaultViewModelProviderFactory2, owner2.getDefaultViewModelCreationExtras());
                    InterfaceC23815d interfaceC23815dM27454k2 = C20883a.m27454k(LibraryViewModel.class);
                    String strMo26514h2 = interfaceC23815dM27454k2.mo26514h();
                    if (strMo26514h2 == null) {
                        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
                    }
                    if (!LibraryStateInterpretor.generateState(((LibraryViewModel) c23411dM1027c2.m29701a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strMo26514h2), interfaceC23815dM27454k2)).getCurrentLibraryState()).isDownloadMode()) {
                        activityViewModel.notifyEvent(70, Boolean.TRUE);
                    }
                } else if (position == LibrarySections.SHOWS.getPosition()) {
                    bundle.putInt("intent_destination_id", R.id.library_show_details_fragment);
                    LibraryState libraryState = this.f60658U;
                    bundle.putBoolean("intent_key_library_downloaded_music", libraryState == LibraryState.DOWNLOADED_MUSIC || libraryState == LibraryState.ADD_MUSIC_TO_PLAYLIST_DOWNLOADED_MUSIC);
                } else {
                    bundle.putInt("intent_destination_id", R.id.library_details_fragment);
                    LibraryState libraryState2 = this.f60658U;
                    bundle.putBoolean("intent_key_library_downloaded_music", libraryState2 == LibraryState.DOWNLOADED_MUSIC || libraryState2 == LibraryState.ADD_MUSIC_TO_PLAYLIST_DOWNLOADED_MUSIC);
                }
                bundle.putString("intent_key_library_detail_title", collectionItemView.getTitle());
                bundle.putInt("intent_key_library_detail_pagetype_position", position);
                LibraryState libraryState3 = this.f60658U;
                if (libraryState3 != LibraryState.ADD_MUSIC_TO_PLAYLIST && libraryState3 != LibraryState.ADD_MUSIC_TO_PLAYLIST_DOWNLOADED_MUSIC) {
                    EnumC13331b.m16896C(m16067K(), collectionItemView);
                    C3671p.m5698o(view, bundle.getInt("intent_destination_id", R.id.destination_none), bundle);
                } else {
                    bundle.putBoolean("intent_key_library_add_music", true);
                    bundle.putInt("intent_key_playlist_track_count", this.f42889c);
                    bundle.putInt("intent_key_playlist_edit_ongoing", this.f60657T);
                    C3671p.m5698o(view, bundle.getInt("intent_destination_id", R.id.destination_none), bundle);
                }
            }
        }
    }
}
