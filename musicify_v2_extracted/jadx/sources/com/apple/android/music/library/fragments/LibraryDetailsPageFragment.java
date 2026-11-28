package com.apple.android.music.library.fragments;

import C3.C0993k;
import H.C1151a;
import J4.C1483x;
import J4.P0;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.appcompat.widget.SearchView;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.ActivityC2871t;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.collection.fragment.DialogHostFragmentKt;
import com.apple.android.music.collection.mediaapi.fragment.C3267b;
import com.apple.android.music.collection.mediaapi.fragment.C3270c;
import com.apple.android.music.collection.mediaapi.fragment.C3273d;
import com.apple.android.music.collection.mediaapi.fragment.C3276e;
import com.apple.android.music.common.C3568x;
import com.apple.android.music.common.F0;
import com.apple.android.music.common.T0;
import com.apple.android.music.common.activity.C3437c;
import com.apple.android.music.common.activity.ViewOnClickListenerC3445k;
import com.apple.android.music.common.banner.ActionBannerViewModel;
import com.apple.android.music.common.event.MediaControllerReadyEvent;
import com.apple.android.music.common.layoutmanager.SpaceItemDecorationGridLayoutManager;
import com.apple.android.music.common.recyclerview.SafeRecyclerView;
import com.apple.android.music.common.v0;
import com.apple.android.music.common.views.CustomSearchView;
import com.apple.android.music.common.views.CustomTextButton;
import com.apple.android.music.common.views.Loader;
import com.apple.android.music.common.views.MenuItemC3531b0;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.figarometrics.events.Event;
import com.apple.android.music.library.FastScroller;
import com.apple.android.music.library.LibraryDetailsViewModel;
import com.apple.android.music.library.model.LibrarySections;
import com.apple.android.music.medialibrary.events.AddToLibrarySuccessMLEvent;
import com.apple.android.music.medialibrary.events.RemoveFromLibrarySuccessMLEvent;
import com.apple.android.music.medialibrary.events.RemoveOfflineAvailableSuccessMLEvent;
import com.apple.android.music.medialibrary.events.SetOfflineAvailableSuccessMLEvent;
import com.apple.android.music.model.AlbumCollectionItem;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.MusicVideo;
import com.apple.android.music.playback.MediaSessionConstants;
import com.apple.android.music.playback.model.GetTracksResponseConstants;
import com.apple.android.music.player.f1;
import com.apple.android.music.search.Search2PageResultsViewModel;
import com.apple.android.music.utils.EnumC4181w0;
import com.apple.android.music.utils.ExtensionsKt;
import com.google.android.material.appbar.AppBarLayout;
import eightbitlab.com.blurview.BlurTarget;
import java.text.DateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import p312p1.i1;
import p338q8.A2;
import p338q8.AbstractC5993l8;
import p338q8.AbstractC6111s8;
import p338q8.AbstractC6145u8;
import p338q8.G0;
import p338q8.InterfaceC6171w0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class LibraryDetailsPageFragment extends g0<LibraryDetailsViewModel> implements AppBarLayout.g, ia.a.c {

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public static final /* synthetic */ int f43795w0 = 0;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public SafeRecyclerView f43796L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public FastScroller f43797M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public Ia.f f43798Q;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public Z6.d f43800U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public h9.c f43801V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public C3568x f43802W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public SwipeRefreshLayout f43803X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public p119f8.a f43804Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public p099e9.a f43805Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public Parcelable f43806a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public Parcelable f43807b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public m f43808c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public Loader f43809d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public LibraryDetailsViewModel f43810e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public ActionBannerViewModel f43811f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public N8.d f43812g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public AppBarLayout f43813h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public CustomSearchView f43814i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public View f43815j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public ConstraintLayout f43816k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public LinearLayout f43817l0;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public boolean f43799T = false;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public Hh.i f43818m0 = null;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public String f43819n0 = null;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public AbstractC6111s8 f43820o0 = null;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public final a f43821p0 = new a();

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public boolean f43822q0 = false;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public boolean f43823r0 = true;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public final f f43824s0 = new f();

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public final j f43825t0 = new j();

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public final k f43826u0 = new k();

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public final androidx.lifecycle.K<Boolean> f43827v0 = new androidx.lifecycle.K<Boolean>() { // from class: com.apple.android.music.library.fragments.LibraryDetailsPageFragment.5
        @Override // androidx.lifecycle.K
        public void onChanged(Boolean bool) {
            if (bool.booleanValue() && LibraryDetailsPageFragment.this.N1()) {
                LibraryDetailsPageFragment libraryDetailsPageFragment = LibraryDetailsPageFragment.this;
                if (libraryDetailsPageFragment.N1() && libraryDetailsPageFragment.f43815j0.getVisibility() != 0) {
                    libraryDetailsPageFragment.f43815j0.setVisibility(0);
                    return;
                }
                return;
            }
            LibraryDetailsPageFragment libraryDetailsPageFragment2 = LibraryDetailsPageFragment.this;
            int i10 = LibraryDetailsPageFragment.f43795w0;
            View view = libraryDetailsPageFragment2.f43815j0;
            if (view != null) {
                view.setVisibility(8);
            }
        }
    };

    /* JADX INFO: compiled from: MusicApp */
    public class a implements SwipeRefreshLayout.f {
        public a() {
        }

        @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.f
        public final void a() {
            LibraryDetailsPageFragment libraryDetailsPageFragment = LibraryDetailsPageFragment.this;
            if (!libraryDetailsPageFragment.canLoadContent()) {
                libraryDetailsPageFragment.f43803X.setRefreshing(false);
            } else {
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                AppleMusicApplication.a.c().l(MediaLibrary.g.UserInitiatedPoll, new G8.p(this, 7), new P0(this, 3));
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b extends LinearLayoutManager {
        public b() {
            super(1);
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.n
        public final int I0(int i10, RecyclerView.u uVar, RecyclerView.z zVar) {
            int iI0 = super.I0(i10, uVar, zVar);
            j jVar = LibraryDetailsPageFragment.this.f43825t0;
            if (jVar != null) {
                jVar.invoke(Integer.valueOf(iI0), Integer.valueOf(i10));
            }
            return iI0;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c extends SpaceItemDecorationGridLayoutManager {
        public c(int i10) {
            super(i10);
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.n
        public final int I0(int i10, RecyclerView.u uVar, RecyclerView.z zVar) {
            int iI0 = super.I0(i10, uVar, zVar);
            j jVar = LibraryDetailsPageFragment.this.f43825t0;
            if (jVar != null) {
                jVar.invoke(Integer.valueOf(iI0), Integer.valueOf(i10));
            }
            return iI0;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class d extends SpaceItemDecorationGridLayoutManager {
        public d(int i10) {
            super(i10);
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.n
        public final int I0(int i10, RecyclerView.u uVar, RecyclerView.z zVar) {
            int iI0 = super.I0(i10, uVar, zVar);
            j jVar = LibraryDetailsPageFragment.this.f43825t0;
            if (jVar != null) {
                jVar.invoke(Integer.valueOf(iI0), Integer.valueOf(i10));
            }
            return iI0;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class e extends p099e9.a {
        public e() {
        }

        @Override // p338q8.W2, p338q8.InterfaceC6171w0
        public final void e(InterfaceC6171w0 interfaceC6171w0, TextView textView, CollectionItemView collectionItemView) {
            String strQ = interfaceC6171w0.q(textView, collectionItemView, false);
            textView.setMaxLines((strQ == null || strQ.isEmpty()) ? 2 : 1);
        }

        @Override // p338q8.W2, p338q8.InterfaceC6171w0
        public final String q(TextView textView, CollectionItemView collectionItemView, boolean z10) {
            boolean z11;
            if (LibraryDetailsPageFragment.this.f43810e0.getLibrarySectionToShowAlbumSubSection() != LibrarySections.ARTISTS || (!((z11 = collectionItemView instanceof AlbumCollectionItem)) && !(collectionItemView instanceof MusicVideo))) {
                return super.q(textView, collectionItemView, z10);
            }
            String releasedYear = z11 ? ((AlbumCollectionItem) collectionItemView).getReleasedYear() : ((MusicVideo) collectionItemView).getReleaseYear();
            if (releasedYear == null || releasedYear.isEmpty()) {
                return null;
            }
            return releasedYear;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class f extends RecyclerView.s {
        public f() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.s
        public final void a(RecyclerView recyclerView, int i10) {
            int i11 = LibraryDetailsPageFragment.f43795w0;
            LibraryDetailsPageFragment.this.f43822q0 = i10 == 1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.s
        public final void c(RecyclerView recyclerView, int i10, int i11) {
            int i12 = LibraryDetailsPageFragment.f43795w0;
            LibraryDetailsPageFragment libraryDetailsPageFragment = LibraryDetailsPageFragment.this;
            if (i11 != 0) {
                libraryDetailsPageFragment.dismissKeyboard();
            }
            libraryDetailsPageFragment.f43823r0 = false;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class g implements p308oi.l<View, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ View f43834a;

        public g(View view) {
            this.f43834a = view;
        }

        @Override // p308oi.l
        public final Unit invoke(View view) {
            p468x2.N.a(LibraryDetailsPageFragment.this.f43815j0, new B(this));
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class h implements View.OnClickListener {
        public h() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MenuItemC3531b0 menuItemC3531b0 = new MenuItemC3531b0(R.id.action_overflow);
            menuItemC3531b0.f42562j = view;
            LibraryDetailsPageFragment.this.onOptionsItemSelected(menuItemC3531b0);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f43837a;

        static {
            int[] iArr = new int[LibrarySections.values().length];
            f43837a = iArr;
            try {
                iArr[LibrarySections.PLAYLISTS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f43837a[LibrarySections.GENRES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f43837a[LibrarySections.COMPOSERS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f43837a[LibrarySections.SONGS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class j implements p308oi.p<Integer, Integer, Void> {
        public j() {
        }

        @Override // p308oi.p
        public final Void invoke(Integer num, Integer num2) {
            int iIntValue = num2.intValue() - num.intValue();
            if (iIntValue > 0 || iIntValue >= 0) {
                return null;
            }
            LibraryDetailsPageFragment libraryDetailsPageFragment = LibraryDetailsPageFragment.this;
            if (!libraryDetailsPageFragment.f43822q0 || libraryDetailsPageFragment.f43823r0) {
                return null;
            }
            int i10 = LibraryDetailsPageFragment.f43795w0;
            if ((!libraryDetailsPageFragment.f43810e0.isArtistDetailPage() && !libraryDetailsPageFragment.f43810e0.isComposerDetailPage()) || libraryDetailsPageFragment.f45380j.getVisibility() == 0) {
                return null;
            }
            libraryDetailsPageFragment.f45380j.setVisibility(0);
            return null;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class l implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ CustomTextButton f43840a;

        public l(CustomTextButton customTextButton) {
            this.f43840a = customTextButton;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            CharSequence text = this.f43840a.getText();
            LibraryDetailsPageFragment libraryDetailsPageFragment = LibraryDetailsPageFragment.this;
            if (text != null && text.equals(libraryDetailsPageFragment.getString(R.string.library_favorite_turn_off_filter))) {
                libraryDetailsPageFragment.z1(100);
                return;
            }
            if (text != null && text.equals(libraryDetailsPageFragment.getString(R.string.library_not_loaded_button))) {
                libraryDetailsPageFragment.f43810e0.reinitializeLibrary();
                return;
            }
            if (com.apple.android.medialibrary.library.a.d0() == null || !((com.apple.android.medialibrary.library.a) com.apple.android.medialibrary.library.a.d0()).isReady()) {
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putBoolean("intent_key_library_downloaded_music", libraryDetailsPageFragment.isDownloadedMusicMode());
            if (libraryDetailsPageFragment.f43810e0.getIsAddItemToPlaylistMode()) {
                ExtensionsKt.k(bundle, EnumC4181w0.NEW_PLAYLIST_WITH_TRACKS);
                bundle.putSerializable("intent_key_add_item_to_playlist", libraryDetailsPageFragment.getArguments().getSerializable("intent_key_add_item_to_playlist"));
                bundle.putBoolean("intent_key_add_item_to_playlist_in_mode", libraryDetailsPageFragment.getArguments().getBoolean("intent_key_add_item_to_playlist_in_mode"));
            } else {
                ExtensionsKt.k(bundle, EnumC4181w0.NEW_PLAYLIST);
            }
            M9.p.p(Hj.d.b(view), bundle.getInt("intent_destination_id", R.id.destination_none), bundle, null, null, 12);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class m implements z3.F.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f43842a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f43843b = "";

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f43844c = 2;

        public m() {
        }

        @Override // z3.F.c
        public final void onEvents(p509z3.F f10, z3.F.b bVar) {
            int iB;
            if (!bVar.f86462a.a(4, 5) || this.f43844c == (iB = f1.b(f10.getPlaybackState(), f10.getPlayWhenReady()))) {
                return;
            }
            this.f43844c = iB;
            int i10 = LibraryDetailsPageFragment.f43795w0;
            boolean z10 = true;
            if (iB != 1 && iB != 0) {
                z10 = false;
            }
            LibraryDetailsViewModel libraryDetailsViewModel = LibraryDetailsPageFragment.this.f43810e0;
            if (libraryDetailsViewModel != null) {
                libraryDetailsViewModel.updateCurrentPlayingItemState(z10);
            }
        }

        @Override // z3.F.c
        public final void onMediaMetadataChanged(p509z3.y yVar) {
            Bundle bundle = yVar.f87167J;
            if (bundle != null) {
                String string = bundle.getString(MediaSessionConstants.METADATA_KEY_MEDIA_ID);
                long j10 = bundle.getLong(MediaSessionConstants.METADATA_KEY_PERSISTENT_ID);
                int i10 = LibraryDetailsPageFragment.f43795w0;
                if ((j10 == 0 || j10 == this.f43842a) && (string == null || string.equals(this.f43843b))) {
                    return;
                }
                this.f43842a = j10;
                this.f43843b = string;
                LibraryDetailsViewModel libraryDetailsViewModel = LibraryDetailsPageFragment.this.f43810e0;
                if (libraryDetailsViewModel != null) {
                    libraryDetailsViewModel.updateCurrentPlayingItem(j10, string);
                }
            }
        }
    }

    public final void B1(int i10) {
        Context contextA;
        GridLayoutManager gridLayoutManager = (GridLayoutManager) this.f43796L.getLayoutManager();
        if (gridLayoutManager == null) {
            if (getContext() != null) {
                contextA = getContext();
            } else {
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                contextA = AppleMusicApplication.a.a();
            }
            getContext();
            c cVar = new c(G1(i10, contextA, isTablet()));
            this.f43796L.g(new C3640x(this));
            this.f43796L.g(H1(G1(i10, contextA, isTablet())));
            gridLayoutManager = cVar;
        }
        Parcelable parcelable = this.f43806a0;
        if (parcelable != null) {
            gridLayoutManager.v0(parcelable);
        }
        this.f43796L.setLayoutManager(gridLayoutManager);
        this.f43802W = new p181i9.a();
        D1(gridLayoutManager, i10);
        this.f43805Z = new p099e9.b(this.f43810e0.getIsDisableNonOfflineContent());
    }

    public final void C1(int i10) {
        if (this.f43796L.getLayoutManager() == null) {
            SafeRecyclerView safeRecyclerView = this.f43796L;
            getContext();
            safeRecyclerView.setLayoutManager(new b());
            if (this.f43806a0 != null) {
                this.f43796L.getLayoutManager().v0(this.f43806a0);
            }
        }
        p181i9.b bVar = new p181i9.b();
        bVar.f59738e = this.f43810e0.getDetailTypeSection() == LibrarySections.MADEFORYOU;
        this.f43802W = bVar;
        this.f43805Z = new p099e9.b(this.f43810e0.getIsDisableNonOfflineContent());
        boolean zIsTablet = isTablet();
        int i11 = R.layout.header_section_e2;
        int i12 = zIsTablet ? R.layout.header_section_e2 : R.layout.header_section_e;
        if (i10 != 3 && i10 != 5) {
            i11 = i10 != 7 ? i12 : R.layout.header_section_e3;
        }
        bVar.f59736c = i11;
    }

    public final void D1(GridLayoutManager gridLayoutManager, int i10) {
        if (i10 == 5 || i10 == 3 || i10 == 2 || i10 == 4 || i10 == 6) {
            C3639w c3639w = new C3639w(this, i10);
            c3639w.f33069c = true;
            c3639w.f33070d = true;
            gridLayoutManager.f33063n0 = c3639w;
        }
    }

    public final h9.c E1(int i10, p120f9.b bVar) {
        this.f43801V = this.f43801V;
        J9.a playlistSession = getPlaylistSession();
        if (this.f43801V == null) {
            if (i10 == 6 || i10 == 7) {
                this.f43801V = F1(i10, bVar);
            } else {
                this.f43801V = new h9.c(getContext(), bVar, playlistSession, this);
                if (playlistSession != null) {
                    ((p099e9.b) this.f43805Z).f57188e = playlistSession.C();
                }
            }
        }
        if (this.f43810e0.getIsAddItemToPlaylistMode()) {
            this.f43801V.f41697d = (CollectionItemView) getArguments().getSerializable("intent_key_add_item_to_playlist");
            this.f43801V.f41701h = getArguments().getBoolean("intent_key_add_item_to_playlist_in_mode");
            this.f43801V.f41705y = getArguments().getInt("intent_key_fragments_to_pop");
            this.f43801V.f41692L = getArguments().getBoolean("intent_key_is_editing_collaboration_playlist", false);
            if (bVar != null) {
                this.f43801V.f59094a0 = bVar.f58030k != null;
            }
        }
        if (isAddMusicToPlaylistMode()) {
            h9.c cVar = this.f43801V;
            if (playlistSession != null) {
                cVar.f41695b = playlistSession;
            } else {
                cVar.getClass();
            }
            this.f43801V.f41696c = this.f43810e0.getPlaylistTrackCount();
            this.f43801V.f41705y = getArguments().getInt("intent_key_fragments_to_pop");
            this.f43801V.f41692L = getArguments().getBoolean("intent_key_is_editing_collaboration_playlist", false);
        }
        h9.c cVar2 = this.f43801V;
        cVar2.f59089V = i10;
        cVar2.f41701h = getArguments().getBoolean("intent_key_add_item_to_playlist_in_mode");
        this.f43801V.f59090W = isDownloadedMusicMode();
        this.f43801V.f59093Z = isDownloadedMusicMode();
        this.f43801V.f59095b0 = this.f43810e0.getDetailTypeSection();
        this.f43801V.f41704x = this.f43810e0.getFilterByEntity();
        this.f43801V.f59096c0 = this.f43810e0.isTopLibrarySection();
        return this.f43801V;
    }

    public final C3642z F1(int i10, p120f9.b bVar) {
        C3642z c3642z = new C3642z(getContext(), bVar, getPlaylistSession(), this, i10);
        c3642z.f59089V = i10;
        c3642z.f59090W = isDownloadedMusicMode();
        c3642z.f59093Z = isDownloadedMusicMode();
        c3642z.f59095b0 = this.f43810e0.getDetailTypeSection();
        return c3642z;
    }

    public final int G1(int i10, Context context, boolean z10) {
        return (getArguments() == null || !DialogHostFragmentKt.c(getArguments())) ? W.K.e(i10, context, z10) : context.getResources().getInteger(R.integer.playlist_flow_column_count);
    }

    public final F0 H1(int i10) {
        F0 f10 = (getArguments() == null || !DialogHostFragmentKt.c(getArguments())) ? new F0(getContext(), i10) : new F0(i10, getResources().getDimensionPixelSize(R.dimen.default_padding), getResources().getDimensionPixelSize(R.dimen.playlist_item_margin_horizontal));
        f10.f40451j = false;
        return f10;
    }

    public final void I1(int i10) {
        boolean zIsAddMusicToPlaylistMode = isAddMusicToPlaylistMode();
        p181i9.a aVar = new p181i9.a();
        aVar.f59735e = zIsAddMusicToPlaylistMode;
        aVar.f59733c = R.layout.header_section_a_library;
        aVar.f59734d = R.layout.large_list_a_item;
        this.f43802W = aVar;
        h9.c cVar = new h9.c(getContext(), null, getPlaylistSession(), this);
        this.f43801V = cVar;
        cVar.f59089V = this.f43810e0.getPlaybackFilterContentType();
        this.f43801V.f59088U = this.f43810e0.getPlaybackFilterId();
        this.f43801V.f59090W = isDownloadedMusicMode();
        this.f43801V.f59093Z = isDownloadedMusicMode();
        this.f43801V.f59095b0 = this.f43810e0.getDetailTypeSection();
        String librarySearchAdamId = this.f43810e0.getLibrarySearchAdamId();
        if (librarySearchAdamId != null && !librarySearchAdamId.isEmpty() && !"0".equals(librarySearchAdamId)) {
            this.f43801V.f59087T = !isAddMusicToPlaylistMode();
        }
        getContext();
        d dVar = new d(G1(i10, getContext(), isTablet()));
        C3638v c3638v = new C3638v(this, i10);
        c3638v.f33069c = true;
        c3638v.f33070d = true;
        dVar.f33063n0 = c3638v;
        this.f43796L.setLayoutManager(dVar);
        this.f43805Z = new e();
        if (isAddMusicToPlaylistMode()) {
            h9.c cVar2 = this.f43801V;
            J9.a playlistSession = getPlaylistSession();
            if (playlistSession != null) {
                cVar2.f41695b = playlistSession;
            } else {
                cVar2.getClass();
            }
        } else {
            this.f43801V.getClass();
        }
        h9.c cVar3 = this.f43801V;
        J9.a playlistSession2 = getPlaylistSession();
        if (playlistSession2 != null) {
            cVar3.f41695b = playlistSession2;
        } else {
            cVar3.getClass();
        }
        this.f43796L.g(new C3640x(this));
        this.f43796L.g(H1(G1(i10, getContext(), isTablet())));
    }

    public final void J1(int i10) {
        SafeRecyclerView safeRecyclerView = this.f43796L;
        getContext();
        safeRecyclerView.setLayoutManager(new A(this));
        p181i9.b bVar = new p181i9.b();
        bVar.f59737d = R.layout.large_list_a_item;
        this.f43802W = bVar;
        this.f43805Z = new p099e9.b(this.f43810e0.getIsDisableNonOfflineContent());
        C3642z c3642zF1 = F1(i10, null);
        if (i10 == 26 || i10 == 27) {
            c3642zF1.f59092Y = true;
        }
        this.f43801V = c3642zF1;
    }

    public final void K1(Context context) {
        if (com.apple.android.medialibrary.library.a.d0() == null || !((com.apple.android.medialibrary.library.a) com.apple.android.medialibrary.library.a.d0()).isReady()) {
            com.apple.android.music.common.r.u0(getActivity());
        } else if (this.f43810e0.isFavoritedArtist()) {
            com.apple.android.music.metrics.b.S(context, this.f43810e0.getDetailPageArtist(), com.apple.android.music.metrics.b.ACTION_CONTEXT_CONTEXTUAL_ACTION);
            this.f43810e0.unfavoriteArtist();
        } else {
            com.apple.android.music.metrics.b.A(context, this.f43810e0.getDetailPageArtist(), com.apple.android.music.metrics.b.ACTION_CONTEXT_CONTEXTUAL_ACTION);
            this.f43810e0.favoriteArtist();
        }
    }

    public final void L1() {
        this.f43810e0.onNetworkChange();
        p099e9.a aVar = this.f43805Z;
        if (aVar != null && (aVar instanceof p099e9.b)) {
            ((p099e9.b) aVar).f57185b = this.f43810e0.getIsDisableNonOfflineContent();
            this.f43800U.g();
        }
        this.f43820o0.t0(!canLoadContent());
    }

    public final void M1() {
        LibraryDetailsViewModel libraryDetailsViewModel;
        p509z3.F mediaBrowser;
        if (isFragmentFinishing() || (libraryDetailsViewModel = this.f43810e0) == null || libraryDetailsViewModel.getPageContentType() != 1 || (mediaBrowser = getMediaBrowser()) == null || this.f43808c0 != null) {
            return;
        }
        m mVar = new m();
        this.f43808c0 = mVar;
        mediaBrowser.Y(mVar);
        this.f43808c0.onMediaMetadataChanged(mediaBrowser.i0());
        this.f43808c0.onEvents(mediaBrowser, f1.c(4));
    }

    public final boolean N1() {
        boolean zBooleanValue;
        Boolean bool = p202ja.Y.f60603O;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            synchronized (p202ja.Y.f60604a) {
                Boolean bool2 = p202ja.Y.f60603O;
                if (bool2 != null) {
                    zBooleanValue = bool2.booleanValue();
                } else {
                    Boolean bool3 = (Boolean) p202ja.Y.j().d(p202ja.Y.w, Boolean.FALSE);
                    boolean zBooleanValue2 = bool3.booleanValue();
                    p202ja.Y.f60603O = bool3;
                    zBooleanValue = zBooleanValue2;
                }
            }
        }
        return (zBooleanValue || this.f43810e0.getPageContentType() != 1 || isTablet()) ? false : true;
    }

    public final void O1() {
        C1483x mediaBrowser = getMediaBrowser();
        m mVar = this.f43808c0;
        if (mVar == null || mediaBrowser == null) {
            M1();
        } else {
            mVar.onMediaMetadataChanged(mediaBrowser.i0());
            this.f43808c0.onEvents(mediaBrowser, f1.c(4));
        }
    }

    public final void P1(int i10, p120f9.b bVar) {
        this.f43801V.A0(bVar);
        String librarySearchAdamId = this.f43810e0.getLibrarySearchAdamId();
        if (librarySearchAdamId != null && !librarySearchAdamId.isEmpty() && !"0".equals(librarySearchAdamId)) {
            this.f43801V.f59087T = !isAddMusicToPlaylistMode();
        }
        if (isAddMusicToPlaylistMode()) {
            this.f43800U.f28207h = true;
            h9.c cVar = this.f43801V;
            J9.a playlistSession = getPlaylistSession();
            if (playlistSession != null) {
                cVar.f41695b = playlistSession;
            } else {
                cVar.getClass();
            }
        }
        this.f43800U.z(this.f43801V);
        R1(i10, bVar);
    }

    public final void Q1(p120f9.b bVar, long j10, String str, int i10) {
        h9.c cVar = this.f43801V;
        cVar.f59088U = j10;
        if (str != null && !str.isEmpty() && !"0".equals(str)) {
            cVar.f59087T = !isAddMusicToPlaylistMode();
        }
        this.f43801V = cVar;
        R1(i10, bVar);
    }

    public final void R1(int i10, p120f9.b bVar) {
        E1(i10, bVar);
        boolean zIsAddMusicToPlaylistMode = isAddMusicToPlaylistMode();
        p099e9.a aVar = this.f43805Z;
        int i11 = 1;
        if ((zIsAddMusicToPlaylistMode & (aVar != null)) && (aVar instanceof p099e9.b)) {
            ((p099e9.b) aVar).f57186c = bVar.f58030k != null;
        }
        if (bVar != null) {
            Z6.d dVar = this.f43800U;
            Objects.toString(this.f43810e0.getDetailTypeSection());
            int i12 = i.f43837a[this.f43810e0.getDetailTypeSection().ordinal()];
            if (i12 == 1 || i12 == 2 || i12 == 3) {
                i11 = -1;
            } else if (i12 != 4) {
                i11 = 0;
            }
            dVar.f28209j = i11;
        }
        this.f43800U.A(bVar);
        this.f43796L.S();
        this.f43800U.l = this.f43805Z;
        O1();
        this.f43804Y.g(bVar, false);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void dismissKeyboard() {
        isAdded();
        Objects.toString(getActivity() != null ? getActivity().getCurrentFocus() : null);
        super.dismissKeyboard();
        if (isAdded()) {
            View currentFocus = getActivity() != null ? getActivity().getCurrentFocus() : null;
            if (currentFocus instanceof SearchView.SearchAutoComplete) {
                currentFocus.clearFocus();
            }
        }
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final int getEditPlaylistSessionTrackCount() {
        return this.f43810e0.getPlaylistTrackCount();
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, N8.q
    /* JADX INFO: renamed from: getMetricImpressionLogger */
    public final N8.d getF26924a() {
        return this.f43812g0;
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPage() {
        return getMetricPageType() + "_" + getMetricPageId();
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPageContext() {
        return Event.PageContext.Library.name();
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, N8.q
    public final HashMap<String, Object> getMetricPageDetails() {
        HashMap<String, Object> map = new HashMap<>();
        map.put(GetTracksResponseConstants.RESPONSE_KEY_CONTENT, this.f43810e0.getPageTitle());
        return map;
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPageId() {
        if (this.f43810e0.isArtistDetailPage()) {
            return this.f43810e0.getLibrarySearchAdamId();
        }
        if (this.f43810e0.getMetricPageId() != null) {
            return this.f43810e0.getMetricPageId();
        }
        String librarySearchAdamId = this.f43810e0.getLibrarySearchAdamId();
        return (librarySearchAdamId == null || librarySearchAdamId.isEmpty() || "0".equals(librarySearchAdamId)) ? this.f43810e0.getPageTitle() : librarySearchAdamId;
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPageType() {
        if (this.f43810e0.isArtistDetailPage()) {
            return Event.PageType.Artist.name();
        }
        return this.f43810e0.getDetailTypeSection() == LibrarySections.PLAYLISTS ? Event.PageType.SeeAll.name() : Event.PageType.Library.name();
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getRefUrl() {
        return null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final boolean isAddMusicMode() {
        Bundle arguments = getArguments();
        return super.isAddMusicMode() && (arguments != null && DialogHostFragmentKt.c(arguments));
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void loadData() {
        LibraryDetailsViewModel libraryDetailsViewModel = this.f43810e0;
        if (libraryDetailsViewModel != null) {
            libraryDetailsViewModel.loadData();
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        if (bundle != null) {
            this.f43806a0 = bundle.getParcelable("recycler_state");
        }
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onAddToLibrarySuccessMLEvent(AddToLibrarySuccessMLEvent addToLibrarySuccessMLEvent) {
        loadData();
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        Context contextA;
        super.onConfigurationChanged(configuration);
        if (getContext() != null) {
            contextA = getContext();
        } else {
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
            contextA = AppleMusicApplication.a.a();
        }
        com.apple.android.music.utils.f1.l(getContext(), this.f43796L, G1(this.f43810e0.getPageContentType(), contextA, isTablet()));
        if (this.f43796L.getLayoutManager() instanceof GridLayoutManager) {
            if (!this.f43810e0.isShowAlbumsListForContentType()) {
                D1((GridLayoutManager) this.f43796L.getLayoutManager(), this.f43810e0.getPageContentType());
                return;
            }
            GridLayoutManager gridLayoutManager = (GridLayoutManager) this.f43796L.getLayoutManager();
            C3638v c3638v = new C3638v(this, this.f43810e0.getPageContentType());
            c3638v.f33069c = true;
            c3638v.f33070d = true;
            gridLayoutManager.f33063n0 = c3638v;
        }
    }

    @Override // com.apple.android.music.library.fragments.g0, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f43812g0 = new N8.d();
        ActivityC2871t owner = requireActivity();
        kotlin.jvm.internal.l.g(owner, "owner");
        androidx.lifecycle.f0 viewModelStore = owner.getViewModelStore();
        androidx.lifecycle.e0.c defaultViewModelProviderFactory = owner.getDefaultViewModelProviderFactory();
        p413u3.d dVarC = C0993k.c(defaultViewModelProviderFactory, "factory", viewModelStore, defaultViewModelProviderFactory, owner.getDefaultViewModelCreationExtras());
        p445vi.d dVarK = p287ni.a.k(ActionBannerViewModel.class);
        String strH = dVarK.h();
        if (strH == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        this.f43811f0 = (ActionBannerViewModel) dVarC.a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strH), dVarK);
        p184ic.a aVar = new p184ic.a(getActivity());
        androidx.lifecycle.f0 store = getViewModelStore();
        p374s3.a defaultCreationExtras = getDefaultViewModelCreationExtras();
        kotlin.jvm.internal.l.g(store, "store");
        kotlin.jvm.internal.l.g(defaultCreationExtras, "defaultCreationExtras");
        p413u3.d dVar = new p413u3.d(store, aVar, defaultCreationExtras);
        p445vi.d dVarK2 = p287ni.a.k(LibraryDetailsViewModel.class);
        String strH2 = dVarK2.h();
        if (strH2 == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        this.f43810e0 = (LibraryDetailsViewModel) dVar.a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strH2), dVarK2);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f43810e0.init(arguments);
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        MenuItem menuItemFindItem;
        View actionView;
        super.onCreateOptionsMenu(menu, menuInflater);
        if (this.f43810e0.getLibrarySectionToShowAlbumSubSection() == LibrarySections.ARTISTS && (menuItemFindItem = menu.findItem(R.id.favorite_artist_item)) != null && (actionView = menuItemFindItem.getActionView()) != null) {
            actionView.setOnClickListener(new ViewOnClickListenerC3445k(this, 2));
        }
        MenuItem menuItemFindItem2 = menu.findItem(R.id.action_overflow);
        if (menuItemFindItem2 == null) {
            View view = this.f43815j0;
            if (view != null) {
                view.setVisibility(8);
                return;
            }
            return;
        }
        View actionView2 = menuItemFindItem2.getActionView();
        if (!N1()) {
            View view2 = this.f43815j0;
            if (view2 != null) {
                view2.setVisibility(8);
            }
        } else if (actionView2 != null) {
            p468x2.N.a(actionView2, new g(actionView2));
        }
        if (actionView2 != null) {
            actionView2.setOnClickListener(new h());
        }
    }

    @Override // Yb.f, com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i10 = 0;
        int i11 = 1;
        int i12 = 2;
        super.onCreateView(layoutInflater, viewGroup, bundle);
        if (bundle != null) {
            this.f43806a0 = bundle.getParcelable("recycler_state");
        }
        AbstractC6111s8 abstractC6111s8 = (AbstractC6111s8) androidx.databinding.g.d(layoutInflater, R.layout.library_details_page_fragment, viewGroup, false, androidx.databinding.g.f30585b);
        this.f43820o0 = abstractC6111s8;
        View view = abstractC6111s8.f30564d;
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.numOfFragmentsToPop = arguments.getInt("intent_key_fragments_to_pop", 0);
        }
        this.f43810e0.getSectionToDetail();
        AbstractC6111s8 abstractC6111s9 = this.f43820o0;
        this.f43796L = abstractC6111s9.f73443d0.f69532b0;
        this.f43813h0 = abstractC6111s9.f73437X;
        if (this.f43810e0.getSectionToDetail() != 33 && this.f43810e0.getSectionToDetail() != 26 && this.f43810e0.getDetailTypeSection() != LibrarySections.MADEFORYOU) {
            this.f43796L.j(this.f43824s0);
        }
        this.f43796L.i(this.f43826u0);
        SwipeRefreshLayout swipeRefreshLayout = this.f43820o0.f73443d0.f69533c0;
        this.f43803X = swipeRefreshLayout;
        swipeRefreshLayout.setOnRefreshListener(this.f43821p0);
        AbstractC6111s8 abstractC6111s10 = this.f43820o0;
        A2 a10 = abstractC6111s10.f73443d0;
        this.f43797M = a10.f69531a0;
        this.f45379h = a10.f69529Y;
        this.f43815j0 = abstractC6111s10.f73446g0.f30564d;
        if (N1()) {
            this.f43820o0.f73446g0.addOnPropertyChangedCallback(new C(this));
            this.f43820o0.f73446g0.f71145Y.setOnClickListener(new D(this));
        } else {
            this.f43820o0.f73440a0.setVisibility(8);
        }
        if (this.f43810e0.isArtistDetailPage()) {
            if (getArguments() != null && DialogHostFragmentKt.c(getArguments())) {
                this.f43820o0.f73439Z.o0(Float.valueOf(getResources().getDimension(R.dimen.playlist_item_margin_horizontal)));
            }
            AbstractC6111s8 abstractC6111s11 = this.f43820o0;
            AbstractC6145u8 abstractC6145u8 = abstractC6111s11.f73439Z;
            this.f45380j = abstractC6145u8.f73630Z;
            this.f43814i0 = abstractC6145u8.f73629Y;
            abstractC6111s11.f73445f0.f73630Z.setVisibility(8);
            LinearLayoutCompat.a aVar = (LinearLayoutCompat.a) this.f43820o0.f73448i0.getLayoutParams();
            int i13 = com.apple.android.music.utils.f1.f51264a;
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
            ((LinearLayout.LayoutParams) aVar).topMargin = (int) AppleMusicApplication.a.a().getResources().getDimension(R.dimen.library_artist_detail_title_top_padding);
            this.f43820o0.f73448i0.setLayoutParams(aVar);
            LinearLayoutCompat.a aVar2 = (LinearLayoutCompat.a) this.f43820o0.f73445f0.f30564d.getLayoutParams();
            ((LinearLayout.LayoutParams) aVar2).bottomMargin = (int) AppleMusicApplication.a.a().getResources().getDimension(R.dimen.library_artist_detail_title_bottom_padding);
            this.f43820o0.f73445f0.f30564d.setLayoutParams(aVar2);
        } else {
            if (getArguments() != null && DialogHostFragmentKt.c(getArguments())) {
                this.f43820o0.f73445f0.o0(Float.valueOf(getResources().getDimension(R.dimen.playlist_item_margin_horizontal)));
            }
            AbstractC6145u8 abstractC6145u9 = this.f43820o0.f73445f0;
            this.f45380j = abstractC6145u9.f73630Z;
            this.f43814i0 = abstractC6145u9.f73629Y;
        }
        if (this.f43810e0.isArtistDetailPage()) {
            if (this.f43810e0.getArtworkUrl() != null) {
                this.f43820o0.p0(this.f43810e0.getArtworkUrl());
                this.f43820o0.q0(this.f43810e0.getArtworkBgColor());
                this.f43820o0.o0(R.drawable.placeholder_artist);
            }
        } else if (this.f43820o0.f73438Y.getVisibility() != 8) {
            this.f43820o0.f73438Y.setVisibility(8);
        }
        if (isTablet()) {
            if (this.f43810e0.isTopLibrarySection() && !isDownloadedMusicMode() && this.f43810e0.getPageTitle() != null) {
                ExtensionsKt.x(getMainViewModel().getLibraryTabName(), this.f43810e0.getPageTitle());
            }
            if (this.f43810e0.isTopLibrarySection()) {
                this.f43820o0.f73448i0.setVisibility(8);
            }
        }
        this.f43820o0.f73448i0.setText(this.f43810e0.getPageTitle());
        if (this.f43810e0.isArtistDetailPage()) {
            this.f43820o0.f73448i0.setGravity(1);
            p468x2.N.a(this.f43820o0.f73448i0, new C3637u(this));
            this.f43820o0.f73448i0.setOnClickListener(new com.apple.android.music.collection.fragment.b(this, i11));
            this.f43820o0.f73438Y.setOnClickListener(new com.apple.android.music.collection.fragment.c(this, i11));
        }
        AbstractC6111s8 abstractC6111s12 = this.f43820o0;
        this.f43816k0 = abstractC6111s12.f73439Z.f73628X;
        AbstractC5993l8 abstractC5993l8 = abstractC6111s12.f73443d0.f69528X;
        this.f43817l0 = abstractC5993l8.f72872Y;
        LinearLayout linearLayout = abstractC5993l8.f72873Z.f73047X;
        abstractC5993l8.f72871X.setText(getString(R.string.library_details_no_content_desc, this.f43810e0.getPageTitle()));
        linearLayout.setOnClickListener(new View.OnClickListener() { // from class: com.apple.android.music.library.fragments.q
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i14 = LibraryDetailsPageFragment.f43795w0;
                LibraryDetailsPageFragment libraryDetailsPageFragment = this.f44032a;
                ActivityC2871t activity = libraryDetailsPageFragment.getActivity();
                if (activity != null) {
                    libraryDetailsPageFragment.f43810e0.startStation(activity);
                }
            }
        });
        if (this.f43810e0.isArtistDetailPage() || this.f43810e0.isComposerDetailPage() || this.f43810e0.getSectionToDetail() == 26) {
            this.f45380j.setVisibility(8);
            this.f43820o0.s0(0.0f);
        } else {
            AbstractC6111s8 abstractC6111s13 = this.f43820o0;
            int i14 = com.apple.android.music.utils.f1.f51264a;
            AppleMusicApplication appleMusicApplication2 = AppleMusicApplication.f37873Q;
            abstractC6111s13.s0(AppleMusicApplication.a.a().getResources().getDimension(R.dimen.margin_64));
        }
        this.f43820o0.t0(!canLoadContent());
        final CustomTextButton customTextButton = (CustomTextButton) this.f45379h.findViewById(R.id.error_page_btn);
        final TextView textView = (TextView) this.f45379h.findViewById(R.id.error_page_title);
        final TextView textView2 = (TextView) this.f45379h.findViewById(R.id.error_page_description);
        Objects.toString(this.f43810e0.getDetailTypeSection());
        if (this.f43810e0.getDetailTypeSection() == LibrarySections.PLAYLISTS) {
            Loader loader = this.f43820o0.f73443d0.f69534d0;
            this.f43809d0 = loader;
            loader.setIsIndeterminate(true);
            this.f43810e0.getPlaylistLoaderTextLiveData().observe(getViewLifecycleOwner(), new androidx.lifecycle.K<String>() { // from class: com.apple.android.music.library.fragments.LibraryDetailsPageFragment.6
                @Override // androidx.lifecycle.K
                public void onChanged(String str) {
                    LibraryDetailsPageFragment.this.f43809d0.setLoaderText(str);
                }
            });
            this.f43810e0.getPlaylistsLoaderVisibleLiveData().observe(getViewLifecycleOwner(), new C3635s(this, i10));
            this.f43810e0.getPlaylistLoaderTextLiveData().observe(getViewLifecycleOwner(), new androidx.lifecycle.K<String>() { // from class: com.apple.android.music.library.fragments.LibraryDetailsPageFragment.7
                @Override // androidx.lifecycle.K
                public void onChanged(String str) {
                    LibraryDetailsPageFragment.this.f43809d0.setLoaderText(str);
                }
            });
            this.f43810e0.getPlaylistLoaderLiveData().observe(getViewLifecycleOwner(), new androidx.lifecycle.K<Boolean>() { // from class: com.apple.android.music.library.fragments.LibraryDetailsPageFragment.8
                @Override // androidx.lifecycle.K
                public void onChanged(Boolean bool) {
                    LibraryDetailsPageFragment.this.f43809d0.setVisibility(bool.booleanValue() ? 0 : 8);
                }
            });
            this.f43810e0.getDismissFragmentLiveData().observe(getViewLifecycleOwner(), new androidx.lifecycle.K() { // from class: com.apple.android.music.library.fragments.t
                @Override // androidx.lifecycle.K
                public final void onChanged(Object obj) {
                    int i15 = LibraryDetailsPageFragment.f43795w0;
                    this.f44036a.finish();
                }
            });
        }
        if (isTablet()) {
            StringBuffer stringBuffer = new StringBuffer("library / ");
            if (isDownloadedMusicMode()) {
                stringBuffer.append("downloaded_music / ");
            }
            stringBuffer.append(this.f43810e0.getDetailTypeSection().getPlayActivityFeatureName());
            setPlayActivityFeatureName(stringBuffer.toString());
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) customTextButton.getLayoutParams();
        ActivityC2871t activity = getActivity();
        DateFormat dateFormat = G0.f69971a;
        layoutParams.setMarginStart(com.apple.android.music.utils.f1.j(activity) ? activity.getResources().getDisplayMetrics().widthPixels / 4 : activity.getResources().getDimensionPixelSize(R.dimen.endMargin));
        layoutParams.setMarginEnd(layoutParams.getMarginStart());
        customTextButton.setLayoutParams(layoutParams);
        customTextButton.setText(getString(R.string.new_playlist_button));
        customTextButton.setOnClickListener(new l(customTextButton));
        int pageContentType = this.f43810e0.getPageContentType();
        if (this.f43810e0.isShowAlbumsListForContentType()) {
            this.f43797M.setVisibility(8);
            int sectionToDetail = this.f43810e0.getSectionToDetail();
            if (sectionToDetail == 6) {
                I1(this.f43810e0.getSectionToDetail());
            } else if (sectionToDetail == 26) {
                this.f43810e0.getPageTitle();
                J1(27);
            } else if (sectionToDetail != 33) {
                I1(sectionToDetail);
            } else {
                this.f43810e0.getPageTitle();
                J1(26);
            }
        } else if (pageContentType == 26) {
            this.f43810e0.setMetricPageId("TV Seasons");
            C1(pageContentType);
        } else if (pageContentType != 27) {
            switch (pageContentType) {
                case 1:
                    this.f43810e0.setMetricPageId("Songs");
                    C1(pageContentType);
                    break;
                case 2:
                    this.f43810e0.setMetricPageId("Videos");
                    if (!isAddMusicToPlaylistMode()) {
                        B1(pageContentType);
                    } else {
                        C1(pageContentType);
                    }
                    break;
                case 3:
                    this.f43810e0.setMetricPageId("Albums");
                    B1(pageContentType);
                    break;
                case 4:
                    if (this.f43810e0.getDetailTypeSection() == LibrarySections.MADEFORYOU) {
                        this.f43810e0.setMetricPageId(LibrarySections.MADE_FOR_YOU_TARGET_ID);
                    } else {
                        this.f43810e0.setMetricPageId("LibraryPlaylistsMain");
                    }
                    if (!isTablet()) {
                        C1(pageContentType);
                    } else {
                        B1(pageContentType);
                    }
                    break;
                case 5:
                    this.f43810e0.setMetricPageId("Compilations");
                    B1(pageContentType);
                    break;
                case 6:
                    this.f43810e0.setMetricPageId("Artists");
                    if (!isTablet()) {
                        C1(pageContentType);
                    } else {
                        B1(pageContentType);
                    }
                    break;
                case 7:
                    this.f43810e0.setMetricPageId("Composers");
                    C1(pageContentType);
                    break;
                case 8:
                    this.f43810e0.setMetricPageId("Genres");
                    C1(pageContentType);
                    break;
            }
        } else {
            this.f43810e0.setMetricPageId("TV Episodes");
            C1(pageContentType);
        }
        int pageContentType2 = this.f43810e0.getPageContentType();
        C3568x c3568x = this.f43802W;
        h9.c cVarE1 = E1(pageContentType2, null);
        Z6.d dVar = new Z6.d(getContext(), null, c3568x, null);
        this.f43800U = dVar;
        dVar.f28211m = this.f43812g0;
        p099e9.a aVar3 = this.f43805Z;
        if (aVar3 != null) {
            dVar.l = aVar3;
        } else {
            p099e9.a aVar4 = new p099e9.a();
            this.f43805Z = aVar4;
            this.f43800U.l = aVar4;
        }
        this.f43800U.z(cVarE1);
        this.f43800U.f28207h = isAddMusicToPlaylistMode();
        this.f43800U.f28208i = this.f43810e0.getDetailTypeSection() == LibrarySections.MADEFORYOU;
        this.f43796L.setAdapter(this.f43800U);
        FastScroller fastScroller = this.f43797M;
        FastScroller.d dVar2 = new FastScroller.d(this.f43796L, fastScroller);
        if (fastScroller.getHeight() != 0) {
            dVar2.f43658c = fastScroller.getHeight();
        }
        fastScroller.setScrollListener(dVar2);
        this.f43797M.setEnabled(false);
        this.f43797M.setVisibility(8);
        this.f43798Q = new Ia.f();
        this.f43804Y = new p119f8.a(this.f43800U, this.f43796L.getLayoutManager(), cVarE1);
        if (isAddMusicToPlaylistMode()) {
            this.f43804Y.f57999c.f28207h = true;
        }
        O1();
        if (!isAddMusicToPlaylistMode() && !(this.f43796L.getLayoutManager() instanceof GridLayoutManager)) {
            Ia.f fVar = this.f43798Q;
            SafeRecyclerView safeRecyclerView = this.f43796L;
            fVar.getClass();
            new androidx.recyclerview.widget.p(new Ia.e(fVar, this)).i(safeRecyclerView);
        }
        this.f43810e0.getPlaylistErrorButtonLabelLiveData().observe(getViewLifecycleOwner(), new C3267b(customTextButton, i12));
        this.f43810e0.getArtistWithNoContentLiveData().observe(getViewLifecycleOwner(), new C3270c(this, i12));
        this.f43810e0.getLibraryResponse().observe(getViewLifecycleOwner(), new androidx.lifecycle.K<T0<p120f9.b>>() { // from class: com.apple.android.music.library.fragments.LibraryDetailsPageFragment.10
            @Override // androidx.lifecycle.K
            public void onChanged(T0<p120f9.b> t9) {
                p120f9.b bVar = t9.f40704c;
                if (LibraryDetailsPageFragment.this.f43817l0.getVisibility() != 8) {
                    LibraryDetailsPageFragment.this.f43817l0.setVisibility(8);
                }
                if (LibraryDetailsPageFragment.this.f43796L.getVisibility() != 0) {
                    LibraryDetailsPageFragment.this.f43796L.setVisibility(0);
                }
                if (!LibraryDetailsPageFragment.this.f43810e0.getIsFastScrollerEnabled() || LibraryDetailsPageFragment.this.f43797M.getScrollListener() == null) {
                    LibraryDetailsPageFragment.this.f43797M.f43651x = true;
                } else {
                    LibraryDetailsPageFragment libraryDetailsPageFragment = LibraryDetailsPageFragment.this;
                    libraryDetailsPageFragment.f43797M.setRecyclerView(libraryDetailsPageFragment.f43796L);
                    FastScroller fastScroller2 = libraryDetailsPageFragment.f43797M;
                    FastScroller.d dVar3 = new FastScroller.d(libraryDetailsPageFragment.f43796L, fastScroller2);
                    if (fastScroller2.getHeight() != 0) {
                        dVar3.f43658c = fastScroller2.getHeight();
                    }
                    fastScroller2.setScrollListener(dVar3);
                    FastScroller fastScroller3 = libraryDetailsPageFragment.f43797M;
                    fastScroller3.f43651x = false;
                    fastScroller3.setActivated(true);
                    LibraryDetailsPageFragment.this.f43797M.setDataSource(bVar);
                    LibraryDetailsPageFragment libraryDetailsPageFragment2 = LibraryDetailsPageFragment.this;
                    FastScroller fastScroller4 = libraryDetailsPageFragment2.f43797M;
                    fastScroller4.f43651x = false;
                    libraryDetailsPageFragment2.f43796L.j(fastScroller4.getScrollListener());
                }
                LibraryDetailsPageFragment libraryDetailsPageFragment3 = LibraryDetailsPageFragment.this;
                libraryDetailsPageFragment3.f43798Q.f7565a = bVar;
                libraryDetailsPageFragment3.f43801V.A0(bVar);
                if (LibraryDetailsPageFragment.this.f43810e0.getIsAddItemToPlaylistMode()) {
                    LibraryDetailsPageFragment.this.f43801V.f59094a0 = bVar.f58030k != null;
                }
                if (LibraryDetailsPageFragment.this.f43810e0.isShowAlbumsListForContentType()) {
                    LibraryDetailsPageFragment libraryDetailsPageFragment4 = LibraryDetailsPageFragment.this;
                    int sectionToDetail2 = libraryDetailsPageFragment4.f43810e0.getSectionToDetail();
                    if (sectionToDetail2 == 6) {
                        libraryDetailsPageFragment4.P1(sectionToDetail2, bVar);
                    } else if (sectionToDetail2 == 26) {
                        libraryDetailsPageFragment4.f43810e0.getPageTitle();
                        libraryDetailsPageFragment4.Q1(bVar, libraryDetailsPageFragment4.f43810e0.getPidToDetail(), libraryDetailsPageFragment4.f43810e0.getLibrarySearchAdamId(), 27);
                    } else if (sectionToDetail2 != 33) {
                        libraryDetailsPageFragment4.P1(sectionToDetail2, bVar);
                    } else {
                        libraryDetailsPageFragment4.f43810e0.getPageTitle();
                        libraryDetailsPageFragment4.Q1(bVar, libraryDetailsPageFragment4.f43810e0.getPidToDetail(), libraryDetailsPageFragment4.f43810e0.getLibrarySearchAdamId(), 26);
                    }
                } else {
                    LibraryDetailsPageFragment libraryDetailsPageFragment5 = LibraryDetailsPageFragment.this;
                    int pageContentType3 = libraryDetailsPageFragment5.f43810e0.getPageContentType();
                    C3568x c3568x2 = LibraryDetailsPageFragment.this.f43802W;
                    libraryDetailsPageFragment5.R1(pageContentType3, bVar);
                }
                p120f9.b previousDataSource = LibraryDetailsPageFragment.this.f43810e0.getPreviousDataSource();
                if (previousDataSource != null) {
                    previousDataSource.release();
                }
            }
        });
        this.f43810e0.getFastScrollerVisibleLiveData().observe(getViewLifecycleOwner(), new androidx.lifecycle.K<Boolean>() { // from class: com.apple.android.music.library.fragments.LibraryDetailsPageFragment.11
            @Override // androidx.lifecycle.K
            public void onChanged(Boolean bool) {
                LibraryDetailsPageFragment.this.f43797M.setVisibility(bool.booleanValue() ? 0 : 8);
            }
        });
        this.f43810e0.isRefreshingLiveData().observe(getViewLifecycleOwner(), new androidx.lifecycle.K<Boolean>() { // from class: com.apple.android.music.library.fragments.LibraryDetailsPageFragment.12
            @Override // androidx.lifecycle.K
            public void onChanged(Boolean bool) {
                LibraryDetailsPageFragment.this.f43803X.setRefreshing(bool.booleanValue());
            }
        });
        this.f43810e0.getRefreshLayoutEnabledLiveData().observe(getViewLifecycleOwner(), new androidx.lifecycle.K<Boolean>() { // from class: com.apple.android.music.library.fragments.LibraryDetailsPageFragment.13
            @Override // androidx.lifecycle.K
            public void onChanged(Boolean bool) {
                LibraryDetailsPageFragment.this.f43803X.setEnabled(bool.booleanValue());
            }
        });
        this.f43810e0.getErrorPageButtonVisible().observe(getViewLifecycleOwner(), new androidx.lifecycle.K<Boolean>() { // from class: com.apple.android.music.library.fragments.LibraryDetailsPageFragment.14
            @Override // androidx.lifecycle.K
            public void onChanged(Boolean bool) {
                customTextButton.setVisibility(bool.booleanValue() ? 0 : 8);
            }
        });
        this.f43810e0.getErrorTitleLiveData().observe(getViewLifecycleOwner(), new androidx.lifecycle.K<String>() { // from class: com.apple.android.music.library.fragments.LibraryDetailsPageFragment.15
            @Override // androidx.lifecycle.K
            public void onChanged(String str) {
                textView.setText(str);
            }
        });
        this.f43810e0.getErrorDescriptionLiveData().observe(getViewLifecycleOwner(), new androidx.lifecycle.K<String>() { // from class: com.apple.android.music.library.fragments.LibraryDetailsPageFragment.16
            @Override // androidx.lifecycle.K
            public void onChanged(String str) {
                textView2.setText(str);
            }
        });
        this.f43810e0.isErrorLayoutVisibleLiveData().observe(getViewLifecycleOwner(), new androidx.lifecycle.K<Boolean>() { // from class: com.apple.android.music.library.fragments.LibraryDetailsPageFragment.17
            @Override // androidx.lifecycle.K
            public void onChanged(Boolean bool) {
                LibraryDetailsPageFragment libraryDetailsPageFragment = LibraryDetailsPageFragment.this;
                int i15 = LibraryDetailsPageFragment.f43795w0;
                libraryDetailsPageFragment.f45379h.setVisibility(bool.booleanValue() ? 0 : 8);
                LibraryDetailsPageFragment.this.v1();
            }
        });
        this.f43810e0.getInvalidateOptionMenuLiveData().observe(getViewLifecycleOwner(), new C3273d(this, i12));
        this.f43810e0.getDisableArtistDetailPageHeaderLiveData().observe(getViewLifecycleOwner(), new C3276e(this, i12));
        if (getF48986g0()) {
            com.apple.android.music.metrics.b bVar = com.apple.android.music.metrics.b.INSTANCE;
            com.apple.android.music.metrics.c.i(this, null);
        }
        return view;
    }

    @Override // com.apple.android.music.library.fragments.g0, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroy() {
        Hh.i iVar = this.f43818m0;
        if (iVar != null && !iVar.e()) {
            Hh.i iVar2 = this.f43818m0;
            iVar2.getClass();
            Eh.b.a(iVar2);
        }
        this.f43812g0 = null;
        this.f43811f0 = null;
        this.f43810e0 = null;
        super.onDestroy();
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroyView() {
        FastScroller.d scrollListener;
        SafeRecyclerView safeRecyclerView = this.f43796L;
        if (safeRecyclerView != null && safeRecyclerView.getLayoutManager() != null) {
            this.f43807b0 = this.f43796L.getLayoutManager().w0();
            this.f43799T = true;
        }
        SwipeRefreshLayout swipeRefreshLayout = this.f43803X;
        if (swipeRefreshLayout != null) {
            swipeRefreshLayout.setOnRefreshListener(null);
        }
        FastScroller fastScroller = this.f43797M;
        if (fastScroller != null && this.f43796L != null && (scrollListener = fastScroller.getScrollListener()) != null) {
            this.f43796L.l0(scrollListener);
        }
        SafeRecyclerView safeRecyclerView2 = this.f43796L;
        if (safeRecyclerView2 != null) {
            safeRecyclerView2.l0(this.f43824s0);
            this.f43796L.k0(this.f43826u0);
        }
        AbstractC6111s8 abstractC6111s8 = this.f43820o0;
        if (abstractC6111s8 != null) {
            abstractC6111s8.k0();
        }
        Z6.d dVar = this.f43800U;
        if (dVar != null) {
            dVar.f28212n = null;
            dVar.f28203d = null;
            dVar.f28210k = null;
            dVar.f28204e = null;
            dVar.f28205f = null;
        }
        h9.c cVar = this.f43801V;
        if (cVar != null) {
            cVar.f41694a = null;
            cVar.f59095b0 = null;
        }
        p119f8.a aVar = this.f43804Y;
        if (aVar != null) {
            aVar.f57997a = null;
            aVar.f57998b = null;
            aVar.f57999c = null;
        }
        Ia.f fVar = this.f43798Q;
        if (fVar != null) {
            fVar.f7565a = null;
        }
        this.f43820o0 = null;
        this.f43796L = null;
        this.f43803X = null;
        this.f43797M = null;
        this.f45379h = null;
        this.f43815j0 = null;
        this.f43809d0 = null;
        this.f43798Q = null;
        this.f43800U = null;
        this.f43801V = null;
        this.f43802W = null;
        this.f43804Y = null;
        this.f43805Z = null;
        this.f43814i0 = null;
        this.f43816k0 = null;
        this.f43817l0 = null;
        this.f43813h0 = null;
        this.f45380j = null;
        super.onDestroyView();
    }

    public void onEventMainThread(MediaControllerReadyEvent mediaControllerReadyEvent) {
        M1();
    }

    @Override // com.apple.android.music.library.fragments.g0, androidx.fragment.app.ComponentCallbacksC2867o
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == R.id.new_playlist) {
            getLibraryViewModel().createNewPlaylist(getContext(), this.f43810e0.getParentPidForNewPlaylists());
            com.apple.android.music.metrics.b.v(requireContext(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.SELECT, "NewPlaylist", null);
            return true;
        }
        if (menuItem.getItemId() != R.id.favorite_artist_item) {
            return super.onOptionsItemSelected(menuItem);
        }
        K1(requireContext());
        return true;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onPause() {
        super.onPause();
        dismissKeyboard();
        if (isTablet()) {
            setHasOptionsMenu(false);
        }
    }

    @Override // com.apple.android.music.library.fragments.g0, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onPrepareOptionsMenu(Menu menu) {
        androidx.lifecycle.K<Boolean> k10;
        MenuItem menuItemFindItem;
        ImageView imageView;
        MenuItem menuItemFindItem2;
        if (this.f43810e0.getDetailTypeSection() == LibrarySections.PLAYLISTS && (menuItemFindItem2 = menu.findItem(R.id.new_playlist)) != null) {
            menuItemFindItem2.setVisible(true);
        }
        if (this.f43810e0.getLibrarySectionToShowAlbumSubSection() == LibrarySections.ARTISTS && (menuItemFindItem = menu.findItem(R.id.favorite_artist_item)) != null) {
            this.f43810e0.isFavoritedArtist();
            View actionView = menuItemFindItem.getActionView();
            if (actionView != null && (imageView = (ImageView) actionView.findViewById(R.id.favorite_artist_image)) != null) {
                imageView.setContentDescription(this.f43810e0.isFavoritedArtist() ? getString(R.string.ax_toolbar_unfavorite_artist_item_content_description) : getString(R.string.ax_toolbar_favorite_artist_item_content_description));
                imageView.setImageDrawable(this.f43810e0.isFavoritedArtist() ? requireContext().getDrawable(R.drawable.ic_navbar_favorite_selected) : requireContext().getDrawable(R.drawable.ic_navbar_favorite));
            }
            menuItemFindItem.setVisible(true);
        }
        super.onPrepareOptionsMenu(menu);
        MenuItem menuItemFindItem3 = menu.findItem(R.id.action_overflow);
        if (menuItemFindItem3 == null || !menuItemFindItem3.isVisible() || (k10 = this.f43827v0) == null) {
            return;
        }
        this.f43811f0.getSortBubbleTipVisibilityLiveResult().observe(getViewLifecycleOwner(), k10);
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onRemoveFromLibrarySuccessMLEvent(RemoveFromLibrarySuccessMLEvent removeFromLibrarySuccessMLEvent) {
        loadData();
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onRemoveOfflineAvailableSuccessMLEvent(RemoveOfflineAvailableSuccessMLEvent removeOfflineAvailableSuccessMLEvent) {
        if (removeOfflineAvailableSuccessMLEvent.f3289c == this.f43810e0.getPageContentType() || this.f43810e0.getIsHasMixedContentTypes()) {
            loadData();
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onResume() {
        m mVar;
        super.onResume();
        boolean isHasConnectivity = this.f43810e0.getIsHasConnectivity();
        p144gc.d dVarD = p144gc.d.d();
        Context context = getContext();
        dVarD.getClass();
        if (isHasConnectivity != p144gc.d.f(context)) {
            L1();
        }
        C1483x mediaBrowser = getMediaBrowser();
        if (mediaBrowser == null || (mVar = this.f43808c0) == null) {
            M1();
        } else {
            mVar.onMediaMetadataChanged(mediaBrowser.i0());
            this.f43808c0.onEvents(mediaBrowser, f1.c(4));
        }
        if (isTablet() && getOptionsMenuLayout() != 0) {
            setHasOptionsMenu(true);
        }
        ActivityC2871t activity = getActivity();
        if (activity != null) {
            new C3437c(getViewLifecycleOwner(), activity, new C3641y(this));
        }
        loadData();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("intent_key_library_downloaded_music", isDownloadedMusicMode());
        if (this.f43799T) {
            bundle.putParcelable("recycler_state", this.f43807b0);
            return;
        }
        SafeRecyclerView safeRecyclerView = this.f43796L;
        if (safeRecyclerView == null || safeRecyclerView.getLayoutManager() == null) {
            return;
        }
        bundle.putParcelable("recycler_state", this.f43796L.getLayoutManager().w0());
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onSetOfflineAvailableSuccessMLEvent(SetOfflineAvailableSuccessMLEvent setOfflineAvailableSuccessMLEvent) {
        if (isDownloadedMusicMode()) {
            if (setOfflineAvailableSuccessMLEvent == null || setOfflineAvailableSuccessMLEvent.f45415d == this.f43810e0.getPageContentType()) {
                loadData();
            }
        }
    }

    @Override // com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStart() throws Throwable {
        int i10 = 7;
        super.onStart();
        this.f43810e0.onStart();
        Z6.d dVar = this.f43800U;
        if (dVar != null && dVar.f28211m == null) {
            dVar.f28211m = this.f43812g0;
        }
        if (!isTablet() || !this.f43810e0.isTopLibrarySection()) {
            this.f43813h0.a(this);
        }
        if (this.f43810e0.getPageContentType() == 0 || this.f43810e0.getSectionToDetail() == 26) {
            return;
        }
        if (this.f43814i0.getVisibility() != 0) {
            this.f43814i0.setVisibility(0);
        }
        if (isTablet()) {
            ConstraintLayout.b bVar = (ConstraintLayout.b) this.f45380j.getLayoutParams();
            int dimension = (int) getResources().getDimension(R.dimen.endMargin);
            int i11 = com.apple.android.music.utils.f1.f51264a;
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
            if (AppleMusicApplication.a.a().getResources().getConfiguration().orientation == 2) {
                dimension = Math.abs(com.apple.android.music.utils.f1.g().widthPixels - com.apple.android.music.utils.f1.g().heightPixels) / 2;
            }
            ((ViewGroup.MarginLayoutParams) bVar).leftMargin = dimension;
            ((ViewGroup.MarginLayoutParams) bVar).rightMargin = dimension;
            this.f45380j.setLayoutParams(bVar);
        }
        this.f43814i0.setIconifiedByDefault(false);
        this.f43814i0.setContentDescription(this.f43810e0.getSearchViewContentDescription());
        this.f43814i0.setQueryHint(this.f43810e0.getSearchViewQueryHint());
        EditText editText = (EditText) this.f43814i0.findViewById(R.id.search_src_text);
        if (editText != null) {
            editText.setTextDirection(2);
            editText.setTextAlignment(2);
        }
        this.f43814i0.setOnQueryTextFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.apple.android.music.library.fragments.r
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z10) {
                LibraryDetailsPageFragment libraryDetailsPageFragment = this.f44033a;
                Objects.toString(libraryDetailsPageFragment.f43814i0.getQuery());
                if (!libraryDetailsPageFragment.f43810e0.isArtistDetailPage()) {
                    if (z10) {
                        View view2 = libraryDetailsPageFragment.getView();
                        if (libraryDetailsPageFragment.isFragmentFinishing() || view2 == null) {
                            return;
                        }
                        view2.post(new RunnableC3633p(libraryDetailsPageFragment, 0));
                        return;
                    }
                    View view3 = libraryDetailsPageFragment.getView();
                    if (libraryDetailsPageFragment.isFragmentFinishing() || view3 == null) {
                        return;
                    }
                    view3.post(new R1.a(libraryDetailsPageFragment, 1));
                    return;
                }
                if (z10) {
                    AbstractC6111s8 abstractC6111s8 = libraryDetailsPageFragment.f43820o0;
                    if (abstractC6111s8.f73452m0 != 3) {
                        abstractC6111s8.r0(3);
                    }
                    libraryDetailsPageFragment.f43820o0.f73444e0.setVisibility(8);
                    View view4 = libraryDetailsPageFragment.getView();
                    if (libraryDetailsPageFragment.isFragmentFinishing() || view4 == null) {
                        return;
                    }
                    view4.post(new RunnableC3633p(libraryDetailsPageFragment, 0));
                    return;
                }
                AbstractC6111s8 abstractC6111s9 = libraryDetailsPageFragment.f43820o0;
                if (abstractC6111s9.f73452m0 != 16) {
                    abstractC6111s9.r0(16);
                }
                libraryDetailsPageFragment.f43820o0.f73444e0.setVisibility(0);
                View view5 = libraryDetailsPageFragment.getView();
                if (libraryDetailsPageFragment.isFragmentFinishing() || view5 == null) {
                    return;
                }
                view5.post(new R1.a(libraryDetailsPageFragment, 1));
            }
        });
        Hh.i iVar = this.f43818m0;
        if (iVar != null && !iVar.e()) {
            Hh.i iVar2 = this.f43818m0;
            iVar2.getClass();
            Eh.b.a(iVar2);
        }
        Xh.b bVarA = com.apple.android.music.search.f.a(this.f43814i0);
        p522zh.i<R> iVarM = bVarA.n().i(p502yh.a.a()).e(250L, TimeUnit.MILLISECONDS).m(new J4.S(this, i10));
        C1151a c1151a = new C1151a(7);
        iVarM.getClass();
        this.f43818m0 = new Kh.q(iVarM, c1151a).j(Fh.a.f4431d, Fh.a.f4432e);
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStop() {
        m mVar;
        super.onStop();
        C1483x mediaBrowser = getMediaBrowser();
        if (mediaBrowser != null && (mVar = this.f43808c0) != null) {
            mediaBrowser.m(mVar);
            this.f43808c0 = null;
        }
        Hh.i iVar = this.f43818m0;
        if (iVar != null && !iVar.e()) {
            Hh.i iVar2 = this.f43818m0;
            iVar2.getClass();
            Eh.b.a(iVar2);
        }
        ArrayList arrayList = this.f43813h0.f54240h;
        if (arrayList != null) {
            arrayList.remove(this);
        }
        this.f43810e0.setForceReloadData(true);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(View view, Bundle bundle) {
        ComposeView composeView;
        super.onViewCreated(view, bundle);
        if (this.f43796L.getLayoutManager() instanceof GridLayoutManager) {
            if (this.f43810e0.isShowAlbumsListForContentType()) {
                GridLayoutManager gridLayoutManager = (GridLayoutManager) this.f43796L.getLayoutManager();
                C3638v c3638v = new C3638v(this, this.f43810e0.getPageContentType());
                c3638v.f33069c = true;
                c3638v.f33070d = true;
                gridLayoutManager.f33063n0 = c3638v;
            } else {
                D1((GridLayoutManager) this.f43796L.getLayoutManager(), this.f43810e0.getPageContentType());
            }
        }
        if (!isAddMusicMode()) {
            com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.a.a(this.f43796L, getViewLifecycleOwner(), getFloatingElementsViewModel().getContainerBottomGradientOverlayColor());
            C3625h c3625h = C3625h.f44011a;
            View view2 = getView();
            BlurTarget blurTarget = view2 != null ? (BlurTarget) view2.findViewById(R.id.blur_target) : null;
            View view3 = getView();
            if (view3 != null && (composeView = (ComposeView) view3.findViewById(R.id.floating_app_bar_container)) != null) {
                composeView.setViewCompositionStrategy(i1.c.f67935a);
                composeView.setContent(new H0.h(-1433322844, new C3629l(blurTarget, this), true));
            }
        }
        this.f43810e0.getSearchResultsPageLiveData().observe(getViewLifecycleOwner(), new androidx.lifecycle.K<T0<Search2PageResultsViewModel.d>>() { // from class: com.apple.android.music.library.fragments.LibraryDetailsPageFragment.19
            @Override // androidx.lifecycle.K
            public void onChanged(T0<Search2PageResultsViewModel.d> t9) {
                int i10 = LibraryDetailsPageFragment.f43795w0;
                Objects.toString(t9);
            }
        });
    }

    @Override // com.google.android.material.appbar.AppBarLayout.b
    public final void p(AppBarLayout appBarLayout, int i10) {
        if (this.f43810e0.isArtistDetailPage()) {
            if (this.f45380j.getVisibility() != 0) {
                getResources().getDimension(R.dimen.library_sections_collapsing_height_with_artist_image_with_no_searchview);
            } else if (this.f43814i0.hasFocus()) {
                i10 = (int) getResources().getDimension(R.dimen.margin_64);
            } else {
                getResources().getDimension(R.dimen.library_sections_collapsing_height_with_artist_image);
            }
        } else if (isTablet()) {
            return;
        } else {
            this.f43820o0.f73448i0.getHeight();
        }
        if (M9.p.j(getContext()) == null) {
            return;
        }
        Math.abs(i10);
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void refreshAdapter(int i10) {
        if (i10 < 0) {
            this.f43796L.getAdapter().g();
        } else {
            this.f43796L.getAdapter().h(i10);
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void reloadFromFavoriteUpdateEvent(v0 v0Var) {
        LibraryDetailsViewModel libraryDetailsViewModel;
        String str = v0Var.f41790a;
        if (isFragmentFinishing() || (libraryDetailsViewModel = this.f43810e0) == null || !com.apple.android.music.collection.mediaapi.controller.b.c.a(Integer.valueOf(libraryDetailsViewModel.getPageContentType()))) {
            return;
        }
        this.f43810e0.setForceReloadData(true);
        this.f43810e0.loadData();
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment
    public final void s1() {
        L1();
    }

    @Override // Yb.f, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a
    public final void scrollToTop() {
        SafeRecyclerView safeRecyclerView = this.f43796L;
        if (safeRecyclerView != null) {
            safeRecyclerView.q0(0);
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void setUserVisibleHint(boolean z10) {
        super.setUserVisibleHint(z10);
        LibraryDetailsViewModel libraryDetailsViewModel = this.f43810e0;
        if (libraryDetailsViewModel != null) {
            libraryDetailsViewModel.setUserVisibleHint(z10, getArguments());
        }
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final boolean shouldListenToDownloadState() {
        return true;
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment
    public final void t1() {
        this.f43810e0.updateDownloadMusicMode(getArguments());
        this.f43810e0.onDownloadedLibraryStateChanged();
        if (isTablet()) {
            x1();
        }
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment
    public final void u1() {
        L1();
    }

    @Override // com.apple.android.music.library.fragments.g0
    public final Class<LibraryDetailsViewModel> w1() {
        return LibraryDetailsViewModel.class;
    }

    @Override // com.apple.android.music.library.fragments.g0
    public final void x1() {
        LibraryDetailsViewModel libraryDetailsViewModel = this.f43810e0;
        if (libraryDetailsViewModel != null) {
            libraryDetailsViewModel.setForceReloadData(true);
        }
        loadData();
    }

    @Override // com.apple.android.music.library.fragments.g0
    public final void z1(int i10) {
        super.z1(i10);
        this.f43810e0.invalidateOptionsMenu();
    }

    /* JADX INFO: compiled from: MusicApp */
    public class k implements RecyclerView.r {
        public k() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.r
        public final boolean c(RecyclerView recyclerView, MotionEvent motionEvent) {
            LibraryDetailsPageFragment.this.dismissKeyboard();
            return false;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.r
        public final void e(boolean z10) {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.r
        public final void a(RecyclerView recyclerView, MotionEvent motionEvent) {
        }
    }
}
