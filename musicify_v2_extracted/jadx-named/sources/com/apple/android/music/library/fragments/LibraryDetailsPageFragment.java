package com.apple.android.music.library.fragments;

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
import androidx.compose.p555ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.C8878g;
import androidx.fragment.app.ActivityC9033t;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.InterfaceC9141K;
import androidx.recyclerview.widget.C9447p;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.collection.fragment.DialogHostFragmentKt;
import com.apple.android.music.collection.fragment.ViewOnClickListenerC10671b;
import com.apple.android.music.collection.fragment.ViewOnClickListenerC10672c;
import com.apple.android.music.collection.mediaapi.controller.C10746b;
import com.apple.android.music.collection.mediaapi.fragment.C10959b;
import com.apple.android.music.collection.mediaapi.fragment.C10963c;
import com.apple.android.music.collection.mediaapi.fragment.C10967d;
import com.apple.android.music.collection.mediaapi.fragment.C10971e;
import com.apple.android.music.common.C11501F0;
import com.apple.android.music.common.C11590T0;
import com.apple.android.music.common.C11931r;
import com.apple.android.music.common.C11954v0;
import com.apple.android.music.common.C12175x;
import com.apple.android.music.common.activity.C11795c;
import com.apple.android.music.common.activity.ViewOnClickListenerC11803k;
import com.apple.android.music.common.banner.ActionBannerViewModel;
import com.apple.android.music.common.event.MediaControllerReadyEvent;
import com.apple.android.music.common.layoutmanager.SpaceItemDecorationGridLayoutManager;
import com.apple.android.music.common.recyclerview.SafeRecyclerView;
import com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.C11934a;
import com.apple.android.music.common.views.CustomSearchView;
import com.apple.android.music.common.views.CustomTextButton;
import com.apple.android.music.common.views.Loader;
import com.apple.android.music.common.views.MenuItemC12124b0;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.figarometrics.events.Event;
import com.apple.android.music.library.FastScroller;
import com.apple.android.music.library.LibraryDetailsViewModel;
import com.apple.android.music.library.model.LibrarySections;
import com.apple.android.music.medialibrary.events.AddToLibrarySuccessMLEvent;
import com.apple.android.music.medialibrary.events.RemoveFromLibrarySuccessMLEvent;
import com.apple.android.music.medialibrary.events.RemoveOfflineAvailableSuccessMLEvent;
import com.apple.android.music.medialibrary.events.SetOfflineAvailableSuccessMLEvent;
import com.apple.android.music.metrics.C13332c;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.model.AlbumCollectionItem;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.MusicVideo;
import com.apple.android.music.playback.MediaSessionConstants;
import com.apple.android.music.playback.model.GetTracksResponseConstants;
import com.apple.android.music.player.C13658f1;
import com.apple.android.music.search.C14662f;
import com.apple.android.music.search.Search2PageResultsViewModel;
import com.apple.android.music.utils.C15557f1;
import com.apple.android.music.utils.EnumC15594w0;
import com.apple.android.music.utils.ExtensionsKt;
import com.google.android.material.appbar.AppBarLayout;
import eightbitlab.com.blurview.BlurTarget;
import java.text.DateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import ni.C20883a;
import p047C3.C0532k;
import p1000zh.AbstractC25923i;
import p105Eh.EnumC1101b;
import p126Fh.C1434a;
import p138G8.C1595p;
import p150H.C1787a;
import p151H0.C1852h;
import p167Hh.C1976i;
import p169Hj.C2038d;
import p181Ia.C2348e;
import p181Ia.C2349f;
import p196J4.C2615P0;
import p196J4.C2628S;
import p196J4.C2806x;
import p201J9.InterfaceC2854a;
import p230Kh.C3336q;
import p262M9.C3671p;
import p282N8.C3932d;
import p358R1.RunnableC4922a;
import p457W.C7296K;
import p494Xh.C7846b;
import p524Z6.C8237d;
import p619e9.C18259a;
import p619e9.C18260b;
import p637f8.C18415a;
import p638f9.C18423b;
import p658gc.C18715d;
import p670h9.C18888c;
import p691i9.C19129a;
import p691i9.C19130b;
import p692ia.C19132a;
import p694ic.C19137a;
import p712ja.C19412Y;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p808p1.InterfaceC21454i1;
import p829q8.AbstractC21872A2;
import p829q8.AbstractC22517l8;
import p829q8.AbstractC22636s8;
import p829q8.AbstractC22670u8;
import p829q8.C21972G0;
import p829q8.InterfaceC22696w0;
import p865s3.AbstractC23015a;
import p890u3.C23411d;
import p943x2.C24870N;
import p979yh.C25431a;
import p987z3.C25746y;
import p987z3.InterfaceC25705F;
import vi.InterfaceC23815d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class LibraryDetailsPageFragment extends AbstractC12750g0<LibraryDetailsViewModel> implements AppBarLayout.InterfaceC17537g, C19132a.c {

    /* JADX INFO: renamed from: w0 */
    public static final /* synthetic */ int f45021w0 = 0;

    /* JADX INFO: renamed from: L */
    public SafeRecyclerView f45022L;

    /* JADX INFO: renamed from: M */
    public FastScroller f45023M;

    /* JADX INFO: renamed from: Q */
    public C2349f f45024Q;

    /* JADX INFO: renamed from: U */
    public C8237d f45026U;

    /* JADX INFO: renamed from: V */
    public C18888c f45027V;

    /* JADX INFO: renamed from: W */
    public C12175x f45028W;

    /* JADX INFO: renamed from: X */
    public SwipeRefreshLayout f45029X;

    /* JADX INFO: renamed from: Y */
    public C18415a f45030Y;

    /* JADX INFO: renamed from: Z */
    public C18259a f45031Z;

    /* JADX INFO: renamed from: a0 */
    public Parcelable f45032a0;

    /* JADX INFO: renamed from: b0 */
    public Parcelable f45033b0;

    /* JADX INFO: renamed from: c0 */
    public C12670m f45034c0;

    /* JADX INFO: renamed from: d0 */
    public Loader f45035d0;

    /* JADX INFO: renamed from: e0 */
    public LibraryDetailsViewModel f45036e0;

    /* JADX INFO: renamed from: f0 */
    public ActionBannerViewModel f45037f0;

    /* JADX INFO: renamed from: g0 */
    public C3932d f45038g0;

    /* JADX INFO: renamed from: h0 */
    public AppBarLayout f45039h0;

    /* JADX INFO: renamed from: i0 */
    public CustomSearchView f45040i0;

    /* JADX INFO: renamed from: j0 */
    public View f45041j0;

    /* JADX INFO: renamed from: k0 */
    public ConstraintLayout f45042k0;

    /* JADX INFO: renamed from: l0 */
    public LinearLayout f45043l0;

    /* JADX INFO: renamed from: T */
    public boolean f45025T = false;

    /* JADX INFO: renamed from: m0 */
    public C1976i f45044m0 = null;

    /* JADX INFO: renamed from: n0 */
    public String f45045n0 = null;

    /* JADX INFO: renamed from: o0 */
    public AbstractC22636s8 f45046o0 = null;

    /* JADX INFO: renamed from: p0 */
    public final C12658a f45047p0 = new C12658a();

    /* JADX INFO: renamed from: q0 */
    public boolean f45048q0 = false;

    /* JADX INFO: renamed from: r0 */
    public boolean f45049r0 = true;

    /* JADX INFO: renamed from: s0 */
    public final C12663f f45050s0 = new C12663f();

    /* JADX INFO: renamed from: t0 */
    public final C12667j f45051t0 = new C12667j();

    /* JADX INFO: renamed from: u0 */
    public final C12668k f45052u0 = new C12668k();

    /* JADX INFO: renamed from: v0 */
    public final InterfaceC9141K<Boolean> f45053v0 = new InterfaceC9141K<Boolean>() { // from class: com.apple.android.music.library.fragments.LibraryDetailsPageFragment.5
        @Override // androidx.lifecycle.InterfaceC9141K
        public void onChanged(Boolean bool) {
            if (bool.booleanValue() && LibraryDetailsPageFragment.this.m16484N1()) {
                LibraryDetailsPageFragment libraryDetailsPageFragment = LibraryDetailsPageFragment.this;
                if (libraryDetailsPageFragment.m16484N1() && libraryDetailsPageFragment.f45041j0.getVisibility() != 0) {
                    libraryDetailsPageFragment.f45041j0.setVisibility(0);
                    return;
                }
                return;
            }
            LibraryDetailsPageFragment libraryDetailsPageFragment2 = LibraryDetailsPageFragment.this;
            int i10 = LibraryDetailsPageFragment.f45021w0;
            View view = libraryDetailsPageFragment2.f45041j0;
            if (view != null) {
                view.setVisibility(8);
            }
        }
    };

    /* JADX INFO: renamed from: com.apple.android.music.library.fragments.LibraryDetailsPageFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    public class C12658a implements SwipeRefreshLayout.InterfaceC9513f {
        public C12658a() {
        }

        @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.InterfaceC9513f
        /* JADX INFO: renamed from: a */
        public final void mo2680a() {
            LibraryDetailsPageFragment libraryDetailsPageFragment = LibraryDetailsPageFragment.this;
            if (!libraryDetailsPageFragment.canLoadContent()) {
                libraryDetailsPageFragment.f45029X.setRefreshing(false);
            } else {
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                AppleMusicApplication.C10541a.m15195c().m15192l(MediaLibrary.EnumC10502g.UserInitiatedPoll, new C1595p(this, 7), new C2615P0(this, 3));
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library.fragments.LibraryDetailsPageFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    public class C12659b extends LinearLayoutManager {
        public C12659b() {
            super(1);
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC9413n
        /* JADX INFO: renamed from: I0 */
        public final int mo13338I0(int i10, RecyclerView.C9420u c9420u, RecyclerView.C9425z c9425z) {
            int iMo13338I0 = super.mo13338I0(i10, c9420u, c9425z);
            C12667j c12667j = LibraryDetailsPageFragment.this.f45051t0;
            if (c12667j != null) {
                c12667j.invoke(Integer.valueOf(iMo13338I0), Integer.valueOf(i10));
            }
            return iMo13338I0;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library.fragments.LibraryDetailsPageFragment$c */
    /* JADX INFO: compiled from: MusicApp */
    public class C12660c extends SpaceItemDecorationGridLayoutManager {
        public C12660c(int i10) {
            super(i10);
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC9413n
        /* JADX INFO: renamed from: I0 */
        public final int mo13338I0(int i10, RecyclerView.C9420u c9420u, RecyclerView.C9425z c9425z) {
            int iMo13338I0 = super.mo13338I0(i10, c9420u, c9425z);
            C12667j c12667j = LibraryDetailsPageFragment.this.f45051t0;
            if (c12667j != null) {
                c12667j.invoke(Integer.valueOf(iMo13338I0), Integer.valueOf(i10));
            }
            return iMo13338I0;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library.fragments.LibraryDetailsPageFragment$d */
    /* JADX INFO: compiled from: MusicApp */
    public class C12661d extends SpaceItemDecorationGridLayoutManager {
        public C12661d(int i10) {
            super(i10);
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC9413n
        /* JADX INFO: renamed from: I0 */
        public final int mo13338I0(int i10, RecyclerView.C9420u c9420u, RecyclerView.C9425z c9425z) {
            int iMo13338I0 = super.mo13338I0(i10, c9420u, c9425z);
            C12667j c12667j = LibraryDetailsPageFragment.this.f45051t0;
            if (c12667j != null) {
                c12667j.invoke(Integer.valueOf(iMo13338I0), Integer.valueOf(i10));
            }
            return iMo13338I0;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library.fragments.LibraryDetailsPageFragment$e */
    /* JADX INFO: compiled from: MusicApp */
    public class C12662e extends C18259a {
        public C12662e() {
        }

        @Override // p829q8.C22245W2, p829q8.InterfaceC22696w0
        /* JADX INFO: renamed from: e */
        public final void mo16495e(InterfaceC22696w0 interfaceC22696w0, TextView textView, CollectionItemView collectionItemView) {
            String strMo16496q = interfaceC22696w0.mo16496q(textView, collectionItemView, false);
            textView.setMaxLines((strMo16496q == null || strMo16496q.isEmpty()) ? 2 : 1);
        }

        @Override // p829q8.C22245W2, p829q8.InterfaceC22696w0
        /* JADX INFO: renamed from: q */
        public final String mo16496q(TextView textView, CollectionItemView collectionItemView, boolean z10) {
            boolean z11;
            if (LibraryDetailsPageFragment.this.f45036e0.getLibrarySectionToShowAlbumSubSection() != LibrarySections.ARTISTS || (!((z11 = collectionItemView instanceof AlbumCollectionItem)) && !(collectionItemView instanceof MusicVideo))) {
                return super.mo16496q(textView, collectionItemView, z10);
            }
            String releasedYear = z11 ? ((AlbumCollectionItem) collectionItemView).getReleasedYear() : ((MusicVideo) collectionItemView).getReleaseYear();
            if (releasedYear == null || releasedYear.isEmpty()) {
                return null;
            }
            return releasedYear;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library.fragments.LibraryDetailsPageFragment$f */
    /* JADX INFO: compiled from: MusicApp */
    public class C12663f extends RecyclerView.AbstractC9418s {
        public C12663f() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9418s
        /* JADX INFO: renamed from: a */
        public final void mo13322a(RecyclerView recyclerView, int i10) {
            int i11 = LibraryDetailsPageFragment.f45021w0;
            LibraryDetailsPageFragment.this.f45048q0 = i10 == 1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9418s
        /* JADX INFO: renamed from: c */
        public final void mo13323c(RecyclerView recyclerView, int i10, int i11) {
            int i12 = LibraryDetailsPageFragment.f45021w0;
            LibraryDetailsPageFragment libraryDetailsPageFragment = LibraryDetailsPageFragment.this;
            if (i11 != 0) {
                libraryDetailsPageFragment.dismissKeyboard();
            }
            libraryDetailsPageFragment.f45049r0 = false;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library.fragments.LibraryDetailsPageFragment$g */
    /* JADX INFO: compiled from: MusicApp */
    public class C12664g implements InterfaceC21233l<View, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ View f45060a;

        public C12664g(View view) {
            this.f45060a = view;
        }

        @Override // p803oi.InterfaceC21233l
        public final Unit invoke(View view) {
            C24870N.m30969a(LibraryDetailsPageFragment.this.f45041j0, new C12617B(this));
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library.fragments.LibraryDetailsPageFragment$h */
    /* JADX INFO: compiled from: MusicApp */
    public class ViewOnClickListenerC12665h implements View.OnClickListener {
        public ViewOnClickListenerC12665h() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MenuItemC12124b0 menuItemC12124b0 = new MenuItemC12124b0(R.id.action_overflow);
            menuItemC12124b0.f43768j = view;
            LibraryDetailsPageFragment.this.onOptionsItemSelected(menuItemC12124b0);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library.fragments.LibraryDetailsPageFragment$i */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class C12666i {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f45063a;

        static {
            int[] iArr = new int[LibrarySections.values().length];
            f45063a = iArr;
            try {
                iArr[LibrarySections.PLAYLISTS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f45063a[LibrarySections.GENRES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f45063a[LibrarySections.COMPOSERS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f45063a[LibrarySections.SONGS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library.fragments.LibraryDetailsPageFragment$j */
    /* JADX INFO: compiled from: MusicApp */
    public class C12667j implements InterfaceC21237p<Integer, Integer, Void> {
        public C12667j() {
        }

        @Override // p803oi.InterfaceC21237p
        public final Void invoke(Integer num, Integer num2) {
            int iIntValue = num2.intValue() - num.intValue();
            if (iIntValue > 0 || iIntValue >= 0) {
                return null;
            }
            LibraryDetailsPageFragment libraryDetailsPageFragment = LibraryDetailsPageFragment.this;
            if (!libraryDetailsPageFragment.f45048q0 || libraryDetailsPageFragment.f45049r0) {
                return null;
            }
            int i10 = LibraryDetailsPageFragment.f45021w0;
            if ((!libraryDetailsPageFragment.f45036e0.isArtistDetailPage() && !libraryDetailsPageFragment.f45036e0.isComposerDetailPage()) || libraryDetailsPageFragment.f46621j.getVisibility() == 0) {
                return null;
            }
            libraryDetailsPageFragment.f46621j.setVisibility(0);
            return null;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library.fragments.LibraryDetailsPageFragment$l */
    /* JADX INFO: compiled from: MusicApp */
    public class ViewOnClickListenerC12669l implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ CustomTextButton f45066a;

        public ViewOnClickListenerC12669l(CustomTextButton customTextButton) {
            this.f45066a = customTextButton;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            CharSequence text = this.f45066a.getText();
            LibraryDetailsPageFragment libraryDetailsPageFragment = LibraryDetailsPageFragment.this;
            if (text != null && text.equals(libraryDetailsPageFragment.getString(R.string.library_favorite_turn_off_filter))) {
                libraryDetailsPageFragment.mo16494z1(100);
                return;
            }
            if (text != null && text.equals(libraryDetailsPageFragment.getString(R.string.library_not_loaded_button))) {
                libraryDetailsPageFragment.f45036e0.reinitializeLibrary();
                return;
            }
            if (C10503a.m15114d0() == null || !((C10503a) C10503a.m15114d0()).isReady()) {
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putBoolean("intent_key_library_downloaded_music", libraryDetailsPageFragment.isDownloadedMusicMode());
            if (libraryDetailsPageFragment.f45036e0.getIsAddItemToPlaylistMode()) {
                ExtensionsKt.m19305k(bundle, EnumC15594w0.NEW_PLAYLIST_WITH_TRACKS);
                bundle.putSerializable("intent_key_add_item_to_playlist", libraryDetailsPageFragment.getArguments().getSerializable("intent_key_add_item_to_playlist"));
                bundle.putBoolean("intent_key_add_item_to_playlist_in_mode", libraryDetailsPageFragment.getArguments().getBoolean("intent_key_add_item_to_playlist_in_mode"));
            } else {
                ExtensionsKt.m19305k(bundle, EnumC15594w0.NEW_PLAYLIST);
            }
            C3671p.m5699p(C2038d.m3383b(view), bundle.getInt("intent_destination_id", R.id.destination_none), bundle, null, null, 12);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library.fragments.LibraryDetailsPageFragment$m */
    /* JADX INFO: compiled from: MusicApp */
    public class C12670m implements InterfaceC25705F.c {

        /* JADX INFO: renamed from: a */
        public long f45068a = 0;

        /* JADX INFO: renamed from: b */
        public String f45069b = "";

        /* JADX INFO: renamed from: c */
        public int f45070c = 2;

        public C12670m() {
        }

        @Override // p987z3.InterfaceC25705F.c
        public final void onEvents(InterfaceC25705F interfaceC25705F, InterfaceC25705F.b bVar) {
            int iM17309b;
            if (!bVar.f88380a.m32148a(4, 5) || this.f45070c == (iM17309b = C13658f1.m17309b(interfaceC25705F.getPlaybackState(), interfaceC25705F.getPlayWhenReady()))) {
                return;
            }
            this.f45070c = iM17309b;
            int i10 = LibraryDetailsPageFragment.f45021w0;
            boolean z10 = true;
            if (iM17309b != 1 && iM17309b != 0) {
                z10 = false;
            }
            LibraryDetailsViewModel libraryDetailsViewModel = LibraryDetailsPageFragment.this.f45036e0;
            if (libraryDetailsViewModel != null) {
                libraryDetailsViewModel.updateCurrentPlayingItemState(z10);
            }
        }

        @Override // p987z3.InterfaceC25705F.c
        public final void onMediaMetadataChanged(C25746y c25746y) {
            Bundle bundle = c25746y.f89108J;
            if (bundle != null) {
                String string = bundle.getString(MediaSessionConstants.METADATA_KEY_MEDIA_ID);
                long j10 = bundle.getLong(MediaSessionConstants.METADATA_KEY_PERSISTENT_ID);
                int i10 = LibraryDetailsPageFragment.f45021w0;
                if ((j10 == 0 || j10 == this.f45068a) && (string == null || string.equals(this.f45069b))) {
                    return;
                }
                this.f45068a = j10;
                this.f45069b = string;
                LibraryDetailsViewModel libraryDetailsViewModel = LibraryDetailsPageFragment.this.f45036e0;
                if (libraryDetailsViewModel != null) {
                    libraryDetailsViewModel.updateCurrentPlayingItem(j10, string);
                }
            }
        }
    }

    /* JADX INFO: renamed from: B1 */
    public final void m16472B1(int i10) {
        Context contextM15193a;
        GridLayoutManager gridLayoutManager = (GridLayoutManager) this.f45022L.getLayoutManager();
        if (gridLayoutManager == null) {
            if (getContext() != null) {
                contextM15193a = getContext();
            } else {
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                contextM15193a = AppleMusicApplication.C10541a.m15193a();
            }
            getContext();
            C12660c c12660c = new C12660c(m16477G1(i10, contextM15193a, isTablet()));
            this.f45022L.m13472g(new C12767x(this));
            this.f45022L.m13472g(m16478H1(m16477G1(i10, contextM15193a, isTablet())));
            gridLayoutManager = c12660c;
        }
        Parcelable parcelable = this.f45032a0;
        if (parcelable != null) {
            gridLayoutManager.mo13419v0(parcelable);
        }
        this.f45022L.setLayoutManager(gridLayoutManager);
        this.f45028W = new C19129a();
        m16474D1(gridLayoutManager, i10);
        this.f45031Z = new C18260b(this.f45036e0.getIsDisableNonOfflineContent());
    }

    /* JADX INFO: renamed from: C1 */
    public final void m16473C1(int i10) {
        if (this.f45022L.getLayoutManager() == null) {
            SafeRecyclerView safeRecyclerView = this.f45022L;
            getContext();
            safeRecyclerView.setLayoutManager(new C12659b());
            if (this.f45032a0 != null) {
                this.f45022L.getLayoutManager().mo13419v0(this.f45032a0);
            }
        }
        C19130b c19130b = new C19130b();
        c19130b.f61306e = this.f45036e0.getDetailTypeSection() == LibrarySections.MADEFORYOU;
        this.f45028W = c19130b;
        this.f45031Z = new C18260b(this.f45036e0.getIsDisableNonOfflineContent());
        boolean zIsTablet = isTablet();
        int i11 = R.layout.header_section_e2;
        int i12 = zIsTablet ? R.layout.header_section_e2 : R.layout.header_section_e;
        if (i10 != 3 && i10 != 5) {
            i11 = i10 != 7 ? i12 : R.layout.header_section_e3;
        }
        c19130b.f61304c = i11;
    }

    /* JADX INFO: renamed from: D1 */
    public final void m16474D1(GridLayoutManager gridLayoutManager, int i10) {
        if (i10 == 5 || i10 == 3 || i10 == 2 || i10 == 4 || i10 == 6) {
            C12766w c12766w = new C12766w(this, i10);
            c12766w.f33570c = true;
            c12766w.f33571d = true;
            gridLayoutManager.f33564n0 = c12766w;
        }
    }

    /* JADX INFO: renamed from: E1 */
    public final C18888c m16475E1(int i10, C18423b c18423b) {
        this.f45027V = this.f45027V;
        InterfaceC2854a playlistSession = getPlaylistSession();
        if (this.f45027V == null) {
            if (i10 == 6 || i10 == 7) {
                this.f45027V = m16476F1(i10, c18423b);
            } else {
                this.f45027V = new C18888c(getContext(), c18423b, playlistSession, this);
                if (playlistSession != null) {
                    ((C18260b) this.f45031Z).f58703e = playlistSession.mo3665C();
                }
            }
        }
        if (this.f45036e0.getIsAddItemToPlaylistMode()) {
            this.f45027V.f42890d = (CollectionItemView) getArguments().getSerializable("intent_key_add_item_to_playlist");
            this.f45027V.f42894h = getArguments().getBoolean("intent_key_add_item_to_playlist_in_mode");
            this.f45027V.f42899y = getArguments().getInt("intent_key_fragments_to_pop");
            this.f45027V.f42885L = getArguments().getBoolean("intent_key_is_editing_collaboration_playlist", false);
            if (c18423b != null) {
                this.f45027V.f60654a0 = c18423b.f59573k != null;
            }
        }
        if (isAddMusicToPlaylistMode()) {
            C18888c c18888c = this.f45027V;
            if (playlistSession != null) {
                c18888c.f42888b = playlistSession;
            } else {
                c18888c.getClass();
            }
            this.f45027V.f42889c = this.f45036e0.getPlaylistTrackCount();
            this.f45027V.f42899y = getArguments().getInt("intent_key_fragments_to_pop");
            this.f45027V.f42885L = getArguments().getBoolean("intent_key_is_editing_collaboration_playlist", false);
        }
        C18888c c18888c2 = this.f45027V;
        c18888c2.f60649V = i10;
        c18888c2.f42894h = getArguments().getBoolean("intent_key_add_item_to_playlist_in_mode");
        this.f45027V.f60650W = isDownloadedMusicMode();
        this.f45027V.f60653Z = isDownloadedMusicMode();
        this.f45027V.f60655b0 = this.f45036e0.getDetailTypeSection();
        this.f45027V.f42898x = this.f45036e0.getFilterByEntity();
        this.f45027V.f60656c0 = this.f45036e0.isTopLibrarySection();
        return this.f45027V;
    }

    /* JADX INFO: renamed from: F1 */
    public final C12769z m16476F1(int i10, C18423b c18423b) {
        C12769z c12769z = new C12769z(getContext(), c18423b, getPlaylistSession(), this, i10);
        c12769z.f60649V = i10;
        c12769z.f60650W = isDownloadedMusicMode();
        c12769z.f60653Z = isDownloadedMusicMode();
        c12769z.f60655b0 = this.f45036e0.getDetailTypeSection();
        return c12769z;
    }

    /* JADX INFO: renamed from: G1 */
    public final int m16477G1(int i10, Context context, boolean z10) {
        return (getArguments() == null || !DialogHostFragmentKt.m15260c(getArguments())) ? C7296K.m9762e(i10, context, z10) : context.getResources().getInteger(R.integer.playlist_flow_column_count);
    }

    /* JADX INFO: renamed from: H1 */
    public final C11501F0 m16478H1(int i10) {
        C11501F0 c11501f0 = (getArguments() == null || !DialogHostFragmentKt.m15260c(getArguments())) ? new C11501F0(getContext(), i10) : new C11501F0(i10, getResources().getDimensionPixelSize(R.dimen.default_padding), getResources().getDimensionPixelSize(R.dimen.playlist_item_margin_horizontal));
        c11501f0.f41636j = false;
        return c11501f0;
    }

    /* JADX INFO: renamed from: I1 */
    public final void m16479I1(int i10) {
        boolean zIsAddMusicToPlaylistMode = isAddMusicToPlaylistMode();
        C19129a c19129a = new C19129a();
        c19129a.f61303e = zIsAddMusicToPlaylistMode;
        c19129a.f61301c = R.layout.header_section_a_library;
        c19129a.f61302d = R.layout.large_list_a_item;
        this.f45028W = c19129a;
        C18888c c18888c = new C18888c(getContext(), null, getPlaylistSession(), this);
        this.f45027V = c18888c;
        c18888c.f60649V = this.f45036e0.getPlaybackFilterContentType();
        this.f45027V.f60648U = this.f45036e0.getPlaybackFilterId();
        this.f45027V.f60650W = isDownloadedMusicMode();
        this.f45027V.f60653Z = isDownloadedMusicMode();
        this.f45027V.f60655b0 = this.f45036e0.getDetailTypeSection();
        String librarySearchAdamId = this.f45036e0.getLibrarySearchAdamId();
        if (librarySearchAdamId != null && !librarySearchAdamId.isEmpty() && !"0".equals(librarySearchAdamId)) {
            this.f45027V.f60647T = !isAddMusicToPlaylistMode();
        }
        getContext();
        C12661d c12661d = new C12661d(m16477G1(i10, getContext(), isTablet()));
        C12765v c12765v = new C12765v(this, i10);
        c12765v.f33570c = true;
        c12765v.f33571d = true;
        c12661d.f33564n0 = c12765v;
        this.f45022L.setLayoutManager(c12661d);
        this.f45031Z = new C12662e();
        if (isAddMusicToPlaylistMode()) {
            C18888c c18888c2 = this.f45027V;
            InterfaceC2854a playlistSession = getPlaylistSession();
            if (playlistSession != null) {
                c18888c2.f42888b = playlistSession;
            } else {
                c18888c2.getClass();
            }
        } else {
            this.f45027V.getClass();
        }
        C18888c c18888c3 = this.f45027V;
        InterfaceC2854a playlistSession2 = getPlaylistSession();
        if (playlistSession2 != null) {
            c18888c3.f42888b = playlistSession2;
        } else {
            c18888c3.getClass();
        }
        this.f45022L.m13472g(new C12767x(this));
        this.f45022L.m13472g(m16478H1(m16477G1(i10, getContext(), isTablet())));
    }

    /* JADX INFO: renamed from: J1 */
    public final void m16480J1(int i10) {
        SafeRecyclerView safeRecyclerView = this.f45022L;
        getContext();
        safeRecyclerView.setLayoutManager(new C12616A(this));
        C19130b c19130b = new C19130b();
        c19130b.f61305d = R.layout.large_list_a_item;
        this.f45028W = c19130b;
        this.f45031Z = new C18260b(this.f45036e0.getIsDisableNonOfflineContent());
        C12769z c12769zM16476F1 = m16476F1(i10, null);
        if (i10 == 26 || i10 == 27) {
            c12769zM16476F1.f60652Y = true;
        }
        this.f45027V = c12769zM16476F1;
    }

    /* JADX INFO: renamed from: K1 */
    public final void m16481K1(Context context) {
        if (C10503a.m15114d0() == null || !((C10503a) C10503a.m15114d0()).isReady()) {
            C11931r.m16059u0(getActivity());
        } else if (this.f45036e0.isFavoritedArtist()) {
            EnumC13331b.m16912S(context, this.f45036e0.getDetailPageArtist(), EnumC13331b.ACTION_CONTEXT_CONTEXTUAL_ACTION);
            this.f45036e0.unfavoriteArtist();
        } else {
            EnumC13331b.m16894A(context, this.f45036e0.getDetailPageArtist(), EnumC13331b.ACTION_CONTEXT_CONTEXTUAL_ACTION);
            this.f45036e0.favoriteArtist();
        }
    }

    /* JADX INFO: renamed from: L1 */
    public final void m16482L1() {
        this.f45036e0.onNetworkChange();
        C18259a c18259a = this.f45031Z;
        if (c18259a != null && (c18259a instanceof C18260b)) {
            ((C18260b) c18259a).f58700b = this.f45036e0.getIsDisableNonOfflineContent();
            this.f45026U.m13533g();
        }
        this.f45046o0.mo29040t0(!canLoadContent());
    }

    /* JADX INFO: renamed from: M1 */
    public final void m16483M1() {
        LibraryDetailsViewModel libraryDetailsViewModel;
        InterfaceC25705F mediaBrowser;
        if (isFragmentFinishing() || (libraryDetailsViewModel = this.f45036e0) == null || libraryDetailsViewModel.getPageContentType() != 1 || (mediaBrowser = getMediaBrowser()) == null || this.f45034c0 != null) {
            return;
        }
        C12670m c12670m = new C12670m();
        this.f45034c0 = c12670m;
        mediaBrowser.mo4094Y(c12670m);
        this.f45034c0.onMediaMetadataChanged(mediaBrowser.mo4113i0());
        this.f45034c0.onEvents(mediaBrowser, C13658f1.m17310c(4));
    }

    /* JADX INFO: renamed from: N1 */
    public final boolean m16484N1() {
        boolean zBooleanValue;
        Boolean bool = C19412Y.f62179O;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            synchronized (C19412Y.f62180a) {
                Boolean bool2 = C19412Y.f62179O;
                if (bool2 != null) {
                    zBooleanValue = bool2.booleanValue();
                } else {
                    Boolean bool3 = (Boolean) C19412Y.m25741j().m25679d(C19412Y.f62202w, Boolean.FALSE);
                    boolean zBooleanValue2 = bool3.booleanValue();
                    C19412Y.f62179O = bool3;
                    zBooleanValue = zBooleanValue2;
                }
            }
        }
        return (zBooleanValue || this.f45036e0.getPageContentType() != 1 || isTablet()) ? false : true;
    }

    /* JADX INFO: renamed from: O1 */
    public final void m16485O1() {
        C2806x mediaBrowser = getMediaBrowser();
        C12670m c12670m = this.f45034c0;
        if (c12670m == null || mediaBrowser == null) {
            m16483M1();
        } else {
            c12670m.onMediaMetadataChanged(mediaBrowser.mo4113i0());
            this.f45034c0.onEvents(mediaBrowser, C13658f1.m17310c(4));
        }
    }

    /* JADX INFO: renamed from: P1 */
    public final void m16486P1(int i10, C18423b c18423b) {
        this.f45027V.m25112A0(c18423b);
        String librarySearchAdamId = this.f45036e0.getLibrarySearchAdamId();
        if (librarySearchAdamId != null && !librarySearchAdamId.isEmpty() && !"0".equals(librarySearchAdamId)) {
            this.f45027V.f60647T = !isAddMusicToPlaylistMode();
        }
        if (isAddMusicToPlaylistMode()) {
            this.f45026U.f28607h = true;
            C18888c c18888c = this.f45027V;
            InterfaceC2854a playlistSession = getPlaylistSession();
            if (playlistSession != null) {
                c18888c.f42888b = playlistSession;
            } else {
                c18888c.getClass();
            }
        }
        this.f45026U.m10771z(this.f45027V);
        m16488R1(i10, c18423b);
    }

    /* JADX INFO: renamed from: Q1 */
    public final void m16487Q1(C18423b c18423b, long j10, String str, int i10) {
        C18888c c18888c = this.f45027V;
        c18888c.f60648U = j10;
        if (str != null && !str.isEmpty() && !"0".equals(str)) {
            c18888c.f60647T = !isAddMusicToPlaylistMode();
        }
        this.f45027V = c18888c;
        m16488R1(i10, c18423b);
    }

    /* JADX INFO: renamed from: R1 */
    public final void m16488R1(int i10, C18423b c18423b) {
        m16475E1(i10, c18423b);
        boolean zIsAddMusicToPlaylistMode = isAddMusicToPlaylistMode();
        C18259a c18259a = this.f45031Z;
        int i11 = 1;
        if ((zIsAddMusicToPlaylistMode & (c18259a != null)) && (c18259a instanceof C18260b)) {
            ((C18260b) c18259a).f58701c = c18423b.f59573k != null;
        }
        if (c18423b != null) {
            C8237d c8237d = this.f45026U;
            Objects.toString(this.f45036e0.getDetailTypeSection());
            int i12 = C12666i.f45063a[this.f45036e0.getDetailTypeSection().ordinal()];
            if (i12 == 1 || i12 == 2 || i12 == 3) {
                i11 = -1;
            } else if (i12 != 4) {
                i11 = 0;
            }
            c8237d.f28609j = i11;
        }
        this.f45026U.mo10766A(c18423b);
        this.f45022L.m13457S();
        this.f45026U.f28611l = this.f45031Z;
        m16485O1();
        this.f45030Y.mo24572g(c18423b, false);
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
        return this.f45036e0.getPlaylistTrackCount();
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    /* JADX INFO: renamed from: getMetricImpressionLogger */
    public final C3932d getF27290a() {
        return this.f45038g0;
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPage() {
        return getMetricPageType() + "_" + getMetricPageId();
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPageContext() {
        return Event.PageContext.Library.name();
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final HashMap<String, Object> getMetricPageDetails() {
        HashMap<String, Object> map = new HashMap<>();
        map.put(GetTracksResponseConstants.RESPONSE_KEY_CONTENT, this.f45036e0.getPageTitle());
        return map;
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPageId() {
        if (this.f45036e0.isArtistDetailPage()) {
            return this.f45036e0.getLibrarySearchAdamId();
        }
        if (this.f45036e0.getMetricPageId() != null) {
            return this.f45036e0.getMetricPageId();
        }
        String librarySearchAdamId = this.f45036e0.getLibrarySearchAdamId();
        return (librarySearchAdamId == null || librarySearchAdamId.isEmpty() || "0".equals(librarySearchAdamId)) ? this.f45036e0.getPageTitle() : librarySearchAdamId;
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPageType() {
        if (this.f45036e0.isArtistDetailPage()) {
            return Event.PageType.Artist.name();
        }
        return this.f45036e0.getDetailTypeSection() == LibrarySections.PLAYLISTS ? Event.PageType.SeeAll.name() : Event.PageType.Library.name();
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getRefUrl() {
        return null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final boolean isAddMusicMode() {
        Bundle arguments = getArguments();
        return super.isAddMusicMode() && (arguments != null && DialogHostFragmentKt.m15260c(arguments));
    }

    @Override // com.apple.android.music.common.fragment.C11883a
    public final void loadData() {
        LibraryDetailsViewModel libraryDetailsViewModel = this.f45036e0;
        if (libraryDetailsViewModel != null) {
            libraryDetailsViewModel.loadData();
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        if (bundle != null) {
            this.f45032a0 = bundle.getParcelable("recycler_state");
        }
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onAddToLibrarySuccessMLEvent(AddToLibrarySuccessMLEvent addToLibrarySuccessMLEvent) {
        loadData();
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        Context contextM15193a;
        super.onConfigurationChanged(configuration);
        if (getContext() != null) {
            contextM15193a = getContext();
        } else {
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
            contextM15193a = AppleMusicApplication.C10541a.m15193a();
        }
        C15557f1.m19408l(getContext(), this.f45022L, m16477G1(this.f45036e0.getPageContentType(), contextM15193a, isTablet()));
        if (this.f45022L.getLayoutManager() instanceof GridLayoutManager) {
            if (!this.f45036e0.isShowAlbumsListForContentType()) {
                m16474D1((GridLayoutManager) this.f45022L.getLayoutManager(), this.f45036e0.getPageContentType());
                return;
            }
            GridLayoutManager gridLayoutManager = (GridLayoutManager) this.f45022L.getLayoutManager();
            C12765v c12765v = new C12765v(this, this.f45036e0.getPageContentType());
            c12765v.f33570c = true;
            c12765v.f33571d = true;
            gridLayoutManager.f33564n0 = c12765v;
        }
    }

    @Override // com.apple.android.music.library.fragments.AbstractC12750g0, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f45038g0 = new C3932d();
        ActivityC9033t owner = requireActivity();
        C19981l.m26525g(owner, "owner");
        C9167f0 viewModelStore = owner.getViewModelStore();
        C9165e0.c defaultViewModelProviderFactory = owner.getDefaultViewModelProviderFactory();
        C23411d c23411dM1027c = C0532k.m1027c(defaultViewModelProviderFactory, "factory", viewModelStore, defaultViewModelProviderFactory, owner.getDefaultViewModelCreationExtras());
        InterfaceC23815d interfaceC23815dM27454k = C20883a.m27454k(ActionBannerViewModel.class);
        String strMo26514h = interfaceC23815dM27454k.mo26514h();
        if (strMo26514h == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        this.f45037f0 = (ActionBannerViewModel) c23411dM1027c.m29701a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strMo26514h), interfaceC23815dM27454k);
        C19137a c19137a = new C19137a(getActivity());
        C9167f0 store = getViewModelStore();
        AbstractC23015a defaultCreationExtras = getDefaultViewModelCreationExtras();
        C19981l.m26525g(store, "store");
        C19981l.m26525g(defaultCreationExtras, "defaultCreationExtras");
        C23411d c23411d = new C23411d(store, c19137a, defaultCreationExtras);
        InterfaceC23815d interfaceC23815dM27454k2 = C20883a.m27454k(LibraryDetailsViewModel.class);
        String strMo26514h2 = interfaceC23815dM27454k2.mo26514h();
        if (strMo26514h2 == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        this.f45036e0 = (LibraryDetailsViewModel) c23411d.m29701a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strMo26514h2), interfaceC23815dM27454k2);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f45036e0.init(arguments);
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        MenuItem menuItemFindItem;
        View actionView;
        super.onCreateOptionsMenu(menu, menuInflater);
        if (this.f45036e0.getLibrarySectionToShowAlbumSubSection() == LibrarySections.ARTISTS && (menuItemFindItem = menu.findItem(R.id.favorite_artist_item)) != null && (actionView = menuItemFindItem.getActionView()) != null) {
            actionView.setOnClickListener(new ViewOnClickListenerC11803k(this, 2));
        }
        MenuItem menuItemFindItem2 = menu.findItem(R.id.action_overflow);
        if (menuItemFindItem2 == null) {
            View view = this.f45041j0;
            if (view != null) {
                view.setVisibility(8);
                return;
            }
            return;
        }
        View actionView2 = menuItemFindItem2.getActionView();
        if (!m16484N1()) {
            View view2 = this.f45041j0;
            if (view2 != null) {
                view2.setVisibility(8);
            }
        } else if (actionView2 != null) {
            C24870N.m30969a(actionView2, new C12664g(actionView2));
        }
        if (actionView2 != null) {
            actionView2.setOnClickListener(new ViewOnClickListenerC12665h());
        }
    }

    @Override // p508Yb.AbstractC7972f, com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i10 = 0;
        int i11 = 1;
        int i12 = 2;
        super.onCreateView(layoutInflater, viewGroup, bundle);
        if (bundle != null) {
            this.f45032a0 = bundle.getParcelable("recycler_state");
        }
        AbstractC22636s8 abstractC22636s8 = (AbstractC22636s8) C8878g.m11715d(layoutInflater, R.layout.library_details_page_fragment, viewGroup, false, C8878g.f31039b);
        this.f45046o0 = abstractC22636s8;
        View view = abstractC22636s8.f31017d;
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.numOfFragmentsToPop = arguments.getInt("intent_key_fragments_to_pop", 0);
        }
        this.f45036e0.getSectionToDetail();
        AbstractC22636s8 abstractC22636s9 = this.f45046o0;
        this.f45022L = abstractC22636s9.f75151d0.f71240b0;
        this.f45039h0 = abstractC22636s9.f75145X;
        if (this.f45036e0.getSectionToDetail() != 33 && this.f45036e0.getSectionToDetail() != 26 && this.f45036e0.getDetailTypeSection() != LibrarySections.MADEFORYOU) {
            this.f45022L.m13478j(this.f45050s0);
        }
        this.f45022L.m13476i(this.f45052u0);
        SwipeRefreshLayout swipeRefreshLayout = this.f45046o0.f75151d0.f71241c0;
        this.f45029X = swipeRefreshLayout;
        swipeRefreshLayout.setOnRefreshListener(this.f45047p0);
        AbstractC22636s8 abstractC22636s10 = this.f45046o0;
        AbstractC21872A2 abstractC21872A2 = abstractC22636s10.f75151d0;
        this.f45023M = abstractC21872A2.f71239a0;
        this.f46620h = abstractC21872A2.f71237Y;
        this.f45041j0 = abstractC22636s10.f75154g0.f31017d;
        if (m16484N1()) {
            this.f45046o0.f75154g0.addOnPropertyChangedCallback(new C12618C(this));
            this.f45046o0.f75154g0.f72853Y.setOnClickListener(new ViewOnClickListenerC12619D(this));
        } else {
            this.f45046o0.f75148a0.setVisibility(8);
        }
        if (this.f45036e0.isArtistDetailPage()) {
            if (getArguments() != null && DialogHostFragmentKt.m15260c(getArguments())) {
                this.f45046o0.f75147Z.mo29063o0(Float.valueOf(getResources().getDimension(R.dimen.playlist_item_margin_horizontal)));
            }
            AbstractC22636s8 abstractC22636s11 = this.f45046o0;
            AbstractC22670u8 abstractC22670u8 = abstractC22636s11.f75147Z;
            this.f46621j = abstractC22670u8.f75338Z;
            this.f45040i0 = abstractC22670u8.f75337Y;
            abstractC22636s11.f75153f0.f75338Z.setVisibility(8);
            LinearLayoutCompat.C8627a c8627a = (LinearLayoutCompat.C8627a) this.f45046o0.f75156i0.getLayoutParams();
            int i13 = C15557f1.f52645a;
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
            ((LinearLayout.LayoutParams) c8627a).topMargin = (int) AppleMusicApplication.C10541a.m15193a().getResources().getDimension(R.dimen.library_artist_detail_title_top_padding);
            this.f45046o0.f75156i0.setLayoutParams(c8627a);
            LinearLayoutCompat.C8627a c8627a2 = (LinearLayoutCompat.C8627a) this.f45046o0.f75153f0.f31017d.getLayoutParams();
            ((LinearLayout.LayoutParams) c8627a2).bottomMargin = (int) AppleMusicApplication.C10541a.m15193a().getResources().getDimension(R.dimen.library_artist_detail_title_bottom_padding);
            this.f45046o0.f75153f0.f31017d.setLayoutParams(c8627a2);
        } else {
            if (getArguments() != null && DialogHostFragmentKt.m15260c(getArguments())) {
                this.f45046o0.f75153f0.mo29063o0(Float.valueOf(getResources().getDimension(R.dimen.playlist_item_margin_horizontal)));
            }
            AbstractC22670u8 abstractC22670u9 = this.f45046o0.f75153f0;
            this.f46621j = abstractC22670u9.f75338Z;
            this.f45040i0 = abstractC22670u9.f75337Y;
        }
        if (this.f45036e0.isArtistDetailPage()) {
            if (this.f45036e0.getArtworkUrl() != null) {
                this.f45046o0.mo29036p0(this.f45036e0.getArtworkUrl());
                this.f45046o0.mo29037q0(this.f45036e0.getArtworkBgColor());
                this.f45046o0.mo29035o0(R.drawable.placeholder_artist);
            }
        } else if (this.f45046o0.f75146Y.getVisibility() != 8) {
            this.f45046o0.f75146Y.setVisibility(8);
        }
        if (isTablet()) {
            if (this.f45036e0.isTopLibrarySection() && !isDownloadedMusicMode() && this.f45036e0.getPageTitle() != null) {
                ExtensionsKt.m19318x(getMainViewModel().getLibraryTabName(), this.f45036e0.getPageTitle());
            }
            if (this.f45036e0.isTopLibrarySection()) {
                this.f45046o0.f75156i0.setVisibility(8);
            }
        }
        this.f45046o0.f75156i0.setText(this.f45036e0.getPageTitle());
        if (this.f45036e0.isArtistDetailPage()) {
            this.f45046o0.f75156i0.setGravity(1);
            C24870N.m30969a(this.f45046o0.f75156i0, new C12764u(this));
            this.f45046o0.f75156i0.setOnClickListener(new ViewOnClickListenerC10671b(this, i11));
            this.f45046o0.f75146Y.setOnClickListener(new ViewOnClickListenerC10672c(this, i11));
        }
        AbstractC22636s8 abstractC22636s12 = this.f45046o0;
        this.f45042k0 = abstractC22636s12.f75147Z.f75336X;
        AbstractC22517l8 abstractC22517l8 = abstractC22636s12.f75151d0.f71236X;
        this.f45043l0 = abstractC22517l8.f74580Y;
        LinearLayout linearLayout = abstractC22517l8.f74581Z.f74755X;
        abstractC22517l8.f74579X.setText(getString(R.string.library_details_no_content_desc, this.f45036e0.getPageTitle()));
        linearLayout.setOnClickListener(new View.OnClickListener() { // from class: com.apple.android.music.library.fragments.q
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i14 = LibraryDetailsPageFragment.f45021w0;
                LibraryDetailsPageFragment libraryDetailsPageFragment = this.f45258a;
                ActivityC9033t activity = libraryDetailsPageFragment.getActivity();
                if (activity != null) {
                    libraryDetailsPageFragment.f45036e0.startStation(activity);
                }
            }
        });
        if (this.f45036e0.isArtistDetailPage() || this.f45036e0.isComposerDetailPage() || this.f45036e0.getSectionToDetail() == 26) {
            this.f46621j.setVisibility(8);
            this.f45046o0.mo29039s0(0.0f);
        } else {
            AbstractC22636s8 abstractC22636s13 = this.f45046o0;
            int i14 = C15557f1.f52645a;
            AppleMusicApplication appleMusicApplication2 = AppleMusicApplication.f38470Q;
            abstractC22636s13.mo29039s0(AppleMusicApplication.C10541a.m15193a().getResources().getDimension(R.dimen.margin_64));
        }
        this.f45046o0.mo29040t0(!canLoadContent());
        final CustomTextButton customTextButton = (CustomTextButton) this.f46620h.findViewById(R.id.error_page_btn);
        final TextView textView = (TextView) this.f46620h.findViewById(R.id.error_page_title);
        final TextView textView2 = (TextView) this.f46620h.findViewById(R.id.error_page_description);
        Objects.toString(this.f45036e0.getDetailTypeSection());
        if (this.f45036e0.getDetailTypeSection() == LibrarySections.PLAYLISTS) {
            Loader loader = this.f45046o0.f75151d0.f71242d0;
            this.f45035d0 = loader;
            loader.setIsIndeterminate(true);
            this.f45036e0.getPlaylistLoaderTextLiveData().observe(getViewLifecycleOwner(), new InterfaceC9141K<String>() { // from class: com.apple.android.music.library.fragments.LibraryDetailsPageFragment.6
                @Override // androidx.lifecycle.InterfaceC9141K
                public void onChanged(String str) {
                    LibraryDetailsPageFragment.this.f45035d0.setLoaderText(str);
                }
            });
            this.f45036e0.getPlaylistsLoaderVisibleLiveData().observe(getViewLifecycleOwner(), new C12762s(this, i10));
            this.f45036e0.getPlaylistLoaderTextLiveData().observe(getViewLifecycleOwner(), new InterfaceC9141K<String>() { // from class: com.apple.android.music.library.fragments.LibraryDetailsPageFragment.7
                @Override // androidx.lifecycle.InterfaceC9141K
                public void onChanged(String str) {
                    LibraryDetailsPageFragment.this.f45035d0.setLoaderText(str);
                }
            });
            this.f45036e0.getPlaylistLoaderLiveData().observe(getViewLifecycleOwner(), new InterfaceC9141K<Boolean>() { // from class: com.apple.android.music.library.fragments.LibraryDetailsPageFragment.8
                @Override // androidx.lifecycle.InterfaceC9141K
                public void onChanged(Boolean bool) {
                    LibraryDetailsPageFragment.this.f45035d0.setVisibility(bool.booleanValue() ? 0 : 8);
                }
            });
            this.f45036e0.getDismissFragmentLiveData().observe(getViewLifecycleOwner(), new InterfaceC9141K() { // from class: com.apple.android.music.library.fragments.t
                @Override // androidx.lifecycle.InterfaceC9141K
                public final void onChanged(Object obj) {
                    int i15 = LibraryDetailsPageFragment.f45021w0;
                    this.f45262a.finish();
                }
            });
        }
        if (isTablet()) {
            StringBuffer stringBuffer = new StringBuffer("library / ");
            if (isDownloadedMusicMode()) {
                stringBuffer.append("downloaded_music / ");
            }
            stringBuffer.append(this.f45036e0.getDetailTypeSection().getPlayActivityFeatureName());
            setPlayActivityFeatureName(stringBuffer.toString());
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) customTextButton.getLayoutParams();
        ActivityC9033t activity = getActivity();
        DateFormat dateFormat = C21972G0.f71679a;
        layoutParams.setMarginStart(C15557f1.m19406j(activity) ? activity.getResources().getDisplayMetrics().widthPixels / 4 : activity.getResources().getDimensionPixelSize(R.dimen.endMargin));
        layoutParams.setMarginEnd(layoutParams.getMarginStart());
        customTextButton.setLayoutParams(layoutParams);
        customTextButton.setText(getString(R.string.new_playlist_button));
        customTextButton.setOnClickListener(new ViewOnClickListenerC12669l(customTextButton));
        int pageContentType = this.f45036e0.getPageContentType();
        if (this.f45036e0.isShowAlbumsListForContentType()) {
            this.f45023M.setVisibility(8);
            int sectionToDetail = this.f45036e0.getSectionToDetail();
            if (sectionToDetail == 6) {
                m16479I1(this.f45036e0.getSectionToDetail());
            } else if (sectionToDetail == 26) {
                this.f45036e0.getPageTitle();
                m16480J1(27);
            } else if (sectionToDetail != 33) {
                m16479I1(sectionToDetail);
            } else {
                this.f45036e0.getPageTitle();
                m16480J1(26);
            }
        } else if (pageContentType == 26) {
            this.f45036e0.setMetricPageId("TV Seasons");
            m16473C1(pageContentType);
        } else if (pageContentType != 27) {
            switch (pageContentType) {
                case 1:
                    this.f45036e0.setMetricPageId("Songs");
                    m16473C1(pageContentType);
                    break;
                case 2:
                    this.f45036e0.setMetricPageId("Videos");
                    if (!isAddMusicToPlaylistMode()) {
                        m16472B1(pageContentType);
                    } else {
                        m16473C1(pageContentType);
                    }
                    break;
                case 3:
                    this.f45036e0.setMetricPageId("Albums");
                    m16472B1(pageContentType);
                    break;
                case 4:
                    if (this.f45036e0.getDetailTypeSection() == LibrarySections.MADEFORYOU) {
                        this.f45036e0.setMetricPageId(LibrarySections.MADE_FOR_YOU_TARGET_ID);
                    } else {
                        this.f45036e0.setMetricPageId("LibraryPlaylistsMain");
                    }
                    if (!isTablet()) {
                        m16473C1(pageContentType);
                    } else {
                        m16472B1(pageContentType);
                    }
                    break;
                case 5:
                    this.f45036e0.setMetricPageId("Compilations");
                    m16472B1(pageContentType);
                    break;
                case 6:
                    this.f45036e0.setMetricPageId("Artists");
                    if (!isTablet()) {
                        m16473C1(pageContentType);
                    } else {
                        m16472B1(pageContentType);
                    }
                    break;
                case 7:
                    this.f45036e0.setMetricPageId("Composers");
                    m16473C1(pageContentType);
                    break;
                case 8:
                    this.f45036e0.setMetricPageId("Genres");
                    m16473C1(pageContentType);
                    break;
            }
        } else {
            this.f45036e0.setMetricPageId("TV Episodes");
            m16473C1(pageContentType);
        }
        int pageContentType2 = this.f45036e0.getPageContentType();
        C12175x c12175x = this.f45028W;
        C18888c c18888cM16475E1 = m16475E1(pageContentType2, null);
        C8237d c8237d = new C8237d(getContext(), null, c12175x, null);
        this.f45026U = c8237d;
        c8237d.f28612m = this.f45038g0;
        C18259a c18259a = this.f45031Z;
        if (c18259a != null) {
            c8237d.f28611l = c18259a;
        } else {
            C18259a c18259a2 = new C18259a();
            this.f45031Z = c18259a2;
            this.f45026U.f28611l = c18259a2;
        }
        this.f45026U.m10771z(c18888cM16475E1);
        this.f45026U.f28607h = isAddMusicToPlaylistMode();
        this.f45026U.f28608i = this.f45036e0.getDetailTypeSection() == LibrarySections.MADEFORYOU;
        this.f45022L.setAdapter(this.f45026U);
        FastScroller fastScroller = this.f45023M;
        FastScroller.C12572d c12572d = new FastScroller.C12572d(this.f45022L, fastScroller);
        if (fastScroller.getHeight() != 0) {
            c12572d.f44884c = fastScroller.getHeight();
        }
        fastScroller.setScrollListener(c12572d);
        this.f45023M.setEnabled(false);
        this.f45023M.setVisibility(8);
        this.f45024Q = new C2349f();
        this.f45030Y = new C18415a(this.f45026U, this.f45022L.getLayoutManager(), c18888cM16475E1);
        if (isAddMusicToPlaylistMode()) {
            this.f45030Y.f59542c.f28607h = true;
        }
        m16485O1();
        if (!isAddMusicToPlaylistMode() && !(this.f45022L.getLayoutManager() instanceof GridLayoutManager)) {
            C2349f c2349f = this.f45024Q;
            SafeRecyclerView safeRecyclerView = this.f45022L;
            c2349f.getClass();
            new C9447p(new C2348e(c2349f, this)).m13752i(safeRecyclerView);
        }
        this.f45036e0.getPlaylistErrorButtonLabelLiveData().observe(getViewLifecycleOwner(), new C10959b(customTextButton, i12));
        this.f45036e0.getArtistWithNoContentLiveData().observe(getViewLifecycleOwner(), new C10963c(this, i12));
        this.f45036e0.getLibraryResponse().observe(getViewLifecycleOwner(), new InterfaceC9141K<C11590T0<C18423b>>() { // from class: com.apple.android.music.library.fragments.LibraryDetailsPageFragment.10
            @Override // androidx.lifecycle.InterfaceC9141K
            public void onChanged(C11590T0<C18423b> c11590t0) {
                C18423b c18423b = c11590t0.f41892c;
                if (LibraryDetailsPageFragment.this.f45043l0.getVisibility() != 8) {
                    LibraryDetailsPageFragment.this.f45043l0.setVisibility(8);
                }
                if (LibraryDetailsPageFragment.this.f45022L.getVisibility() != 0) {
                    LibraryDetailsPageFragment.this.f45022L.setVisibility(0);
                }
                if (!LibraryDetailsPageFragment.this.f45036e0.getIsFastScrollerEnabled() || LibraryDetailsPageFragment.this.f45023M.getScrollListener() == null) {
                    LibraryDetailsPageFragment.this.f45023M.f44877x = true;
                } else {
                    LibraryDetailsPageFragment libraryDetailsPageFragment = LibraryDetailsPageFragment.this;
                    libraryDetailsPageFragment.f45023M.setRecyclerView(libraryDetailsPageFragment.f45022L);
                    FastScroller fastScroller2 = libraryDetailsPageFragment.f45023M;
                    FastScroller.C12572d c12572d2 = new FastScroller.C12572d(libraryDetailsPageFragment.f45022L, fastScroller2);
                    if (fastScroller2.getHeight() != 0) {
                        c12572d2.f44884c = fastScroller2.getHeight();
                    }
                    fastScroller2.setScrollListener(c12572d2);
                    FastScroller fastScroller3 = libraryDetailsPageFragment.f45023M;
                    fastScroller3.f44877x = false;
                    fastScroller3.setActivated(true);
                    LibraryDetailsPageFragment.this.f45023M.setDataSource(c18423b);
                    LibraryDetailsPageFragment libraryDetailsPageFragment2 = LibraryDetailsPageFragment.this;
                    FastScroller fastScroller4 = libraryDetailsPageFragment2.f45023M;
                    fastScroller4.f44877x = false;
                    libraryDetailsPageFragment2.f45022L.m13478j(fastScroller4.getScrollListener());
                }
                LibraryDetailsPageFragment libraryDetailsPageFragment3 = LibraryDetailsPageFragment.this;
                libraryDetailsPageFragment3.f45024Q.f7645a = c18423b;
                libraryDetailsPageFragment3.f45027V.m25112A0(c18423b);
                if (LibraryDetailsPageFragment.this.f45036e0.getIsAddItemToPlaylistMode()) {
                    LibraryDetailsPageFragment.this.f45027V.f60654a0 = c18423b.f59573k != null;
                }
                if (LibraryDetailsPageFragment.this.f45036e0.isShowAlbumsListForContentType()) {
                    LibraryDetailsPageFragment libraryDetailsPageFragment4 = LibraryDetailsPageFragment.this;
                    int sectionToDetail2 = libraryDetailsPageFragment4.f45036e0.getSectionToDetail();
                    if (sectionToDetail2 == 6) {
                        libraryDetailsPageFragment4.m16486P1(sectionToDetail2, c18423b);
                    } else if (sectionToDetail2 == 26) {
                        libraryDetailsPageFragment4.f45036e0.getPageTitle();
                        libraryDetailsPageFragment4.m16487Q1(c18423b, libraryDetailsPageFragment4.f45036e0.getPidToDetail(), libraryDetailsPageFragment4.f45036e0.getLibrarySearchAdamId(), 27);
                    } else if (sectionToDetail2 != 33) {
                        libraryDetailsPageFragment4.m16486P1(sectionToDetail2, c18423b);
                    } else {
                        libraryDetailsPageFragment4.f45036e0.getPageTitle();
                        libraryDetailsPageFragment4.m16487Q1(c18423b, libraryDetailsPageFragment4.f45036e0.getPidToDetail(), libraryDetailsPageFragment4.f45036e0.getLibrarySearchAdamId(), 26);
                    }
                } else {
                    LibraryDetailsPageFragment libraryDetailsPageFragment5 = LibraryDetailsPageFragment.this;
                    int pageContentType3 = libraryDetailsPageFragment5.f45036e0.getPageContentType();
                    C12175x c12175x2 = LibraryDetailsPageFragment.this.f45028W;
                    libraryDetailsPageFragment5.m16488R1(pageContentType3, c18423b);
                }
                C18423b previousDataSource = LibraryDetailsPageFragment.this.f45036e0.getPreviousDataSource();
                if (previousDataSource != null) {
                    previousDataSource.release();
                }
            }
        });
        this.f45036e0.getFastScrollerVisibleLiveData().observe(getViewLifecycleOwner(), new InterfaceC9141K<Boolean>() { // from class: com.apple.android.music.library.fragments.LibraryDetailsPageFragment.11
            @Override // androidx.lifecycle.InterfaceC9141K
            public void onChanged(Boolean bool) {
                LibraryDetailsPageFragment.this.f45023M.setVisibility(bool.booleanValue() ? 0 : 8);
            }
        });
        this.f45036e0.isRefreshingLiveData().observe(getViewLifecycleOwner(), new InterfaceC9141K<Boolean>() { // from class: com.apple.android.music.library.fragments.LibraryDetailsPageFragment.12
            @Override // androidx.lifecycle.InterfaceC9141K
            public void onChanged(Boolean bool) {
                LibraryDetailsPageFragment.this.f45029X.setRefreshing(bool.booleanValue());
            }
        });
        this.f45036e0.getRefreshLayoutEnabledLiveData().observe(getViewLifecycleOwner(), new InterfaceC9141K<Boolean>() { // from class: com.apple.android.music.library.fragments.LibraryDetailsPageFragment.13
            @Override // androidx.lifecycle.InterfaceC9141K
            public void onChanged(Boolean bool) {
                LibraryDetailsPageFragment.this.f45029X.setEnabled(bool.booleanValue());
            }
        });
        this.f45036e0.getErrorPageButtonVisible().observe(getViewLifecycleOwner(), new InterfaceC9141K<Boolean>() { // from class: com.apple.android.music.library.fragments.LibraryDetailsPageFragment.14
            @Override // androidx.lifecycle.InterfaceC9141K
            public void onChanged(Boolean bool) {
                customTextButton.setVisibility(bool.booleanValue() ? 0 : 8);
            }
        });
        this.f45036e0.getErrorTitleLiveData().observe(getViewLifecycleOwner(), new InterfaceC9141K<String>() { // from class: com.apple.android.music.library.fragments.LibraryDetailsPageFragment.15
            @Override // androidx.lifecycle.InterfaceC9141K
            public void onChanged(String str) {
                textView.setText(str);
            }
        });
        this.f45036e0.getErrorDescriptionLiveData().observe(getViewLifecycleOwner(), new InterfaceC9141K<String>() { // from class: com.apple.android.music.library.fragments.LibraryDetailsPageFragment.16
            @Override // androidx.lifecycle.InterfaceC9141K
            public void onChanged(String str) {
                textView2.setText(str);
            }
        });
        this.f45036e0.isErrorLayoutVisibleLiveData().observe(getViewLifecycleOwner(), new InterfaceC9141K<Boolean>() { // from class: com.apple.android.music.library.fragments.LibraryDetailsPageFragment.17
            @Override // androidx.lifecycle.InterfaceC9141K
            public void onChanged(Boolean bool) {
                LibraryDetailsPageFragment libraryDetailsPageFragment = LibraryDetailsPageFragment.this;
                int i15 = LibraryDetailsPageFragment.f45021w0;
                libraryDetailsPageFragment.f46620h.setVisibility(bool.booleanValue() ? 0 : 8);
                LibraryDetailsPageFragment.this.m16889v1();
            }
        });
        this.f45036e0.getInvalidateOptionMenuLiveData().observe(getViewLifecycleOwner(), new C10967d(this, i12));
        this.f45036e0.getDisableArtistDetailPageHeaderLiveData().observe(getViewLifecycleOwner(), new C10971e(this, i12));
        if (getF50353g0()) {
            EnumC13331b enumC13331b = EnumC13331b.INSTANCE;
            C13332c.m16938i(this, null);
        }
        return view;
    }

    @Override // com.apple.android.music.library.fragments.AbstractC12750g0, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onDestroy() {
        C1976i c1976i = this.f45044m0;
        if (c1976i != null && !c1976i.mo318e()) {
            C1976i c1976i2 = this.f45044m0;
            c1976i2.getClass();
            EnumC1101b.m1809a(c1976i2);
        }
        this.f45038g0 = null;
        this.f45037f0 = null;
        this.f45036e0 = null;
        super.onDestroy();
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onDestroyView() {
        FastScroller.C12572d scrollListener;
        SafeRecyclerView safeRecyclerView = this.f45022L;
        if (safeRecyclerView != null && safeRecyclerView.getLayoutManager() != null) {
            this.f45033b0 = this.f45022L.getLayoutManager().mo13422w0();
            this.f45025T = true;
        }
        SwipeRefreshLayout swipeRefreshLayout = this.f45029X;
        if (swipeRefreshLayout != null) {
            swipeRefreshLayout.setOnRefreshListener(null);
        }
        FastScroller fastScroller = this.f45023M;
        if (fastScroller != null && this.f45022L != null && (scrollListener = fastScroller.getScrollListener()) != null) {
            this.f45022L.m13482l0(scrollListener);
        }
        SafeRecyclerView safeRecyclerView2 = this.f45022L;
        if (safeRecyclerView2 != null) {
            safeRecyclerView2.m13482l0(this.f45050s0);
            this.f45022L.m13481k0(this.f45052u0);
        }
        AbstractC22636s8 abstractC22636s8 = this.f45046o0;
        if (abstractC22636s8 != null) {
            abstractC22636s8.m11690k0();
        }
        C8237d c8237d = this.f45026U;
        if (c8237d != null) {
            c8237d.f28613n = null;
            c8237d.f28603d = null;
            c8237d.f28610k = null;
            c8237d.f28604e = null;
            c8237d.f28605f = null;
        }
        C18888c c18888c = this.f45027V;
        if (c18888c != null) {
            c18888c.f42887a = null;
            c18888c.f60655b0 = null;
        }
        C18415a c18415a = this.f45030Y;
        if (c18415a != null) {
            c18415a.f59540a = null;
            c18415a.f59541b = null;
            c18415a.f59542c = null;
        }
        C2349f c2349f = this.f45024Q;
        if (c2349f != null) {
            c2349f.f7645a = null;
        }
        this.f45046o0 = null;
        this.f45022L = null;
        this.f45029X = null;
        this.f45023M = null;
        this.f46620h = null;
        this.f45041j0 = null;
        this.f45035d0 = null;
        this.f45024Q = null;
        this.f45026U = null;
        this.f45027V = null;
        this.f45028W = null;
        this.f45030Y = null;
        this.f45031Z = null;
        this.f45040i0 = null;
        this.f45042k0 = null;
        this.f45043l0 = null;
        this.f45039h0 = null;
        this.f46621j = null;
        super.onDestroyView();
    }

    public void onEventMainThread(MediaControllerReadyEvent mediaControllerReadyEvent) {
        m16483M1();
    }

    @Override // com.apple.android.music.library.fragments.AbstractC12750g0, androidx.fragment.app.ComponentCallbacksC9028o
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == R.id.new_playlist) {
            getLibraryViewModel().createNewPlaylist(getContext(), this.f45036e0.getParentPidForNewPlaylists());
            EnumC13331b.m16923v(requireContext(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.SELECT, "NewPlaylist", null);
            return true;
        }
        if (menuItem.getItemId() != R.id.favorite_artist_item) {
            return super.onOptionsItemSelected(menuItem);
        }
        m16481K1(requireContext());
        return true;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final void onPause() {
        super.onPause();
        dismissKeyboard();
        if (isTablet()) {
            setHasOptionsMenu(false);
        }
    }

    @Override // com.apple.android.music.library.fragments.AbstractC12750g0, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onPrepareOptionsMenu(Menu menu) {
        InterfaceC9141K<Boolean> interfaceC9141K;
        MenuItem menuItemFindItem;
        ImageView imageView;
        MenuItem menuItemFindItem2;
        if (this.f45036e0.getDetailTypeSection() == LibrarySections.PLAYLISTS && (menuItemFindItem2 = menu.findItem(R.id.new_playlist)) != null) {
            menuItemFindItem2.setVisible(true);
        }
        if (this.f45036e0.getLibrarySectionToShowAlbumSubSection() == LibrarySections.ARTISTS && (menuItemFindItem = menu.findItem(R.id.favorite_artist_item)) != null) {
            this.f45036e0.isFavoritedArtist();
            View actionView = menuItemFindItem.getActionView();
            if (actionView != null && (imageView = (ImageView) actionView.findViewById(R.id.favorite_artist_image)) != null) {
                imageView.setContentDescription(this.f45036e0.isFavoritedArtist() ? getString(R.string.ax_toolbar_unfavorite_artist_item_content_description) : getString(R.string.ax_toolbar_favorite_artist_item_content_description));
                imageView.setImageDrawable(this.f45036e0.isFavoritedArtist() ? requireContext().getDrawable(R.drawable.ic_navbar_favorite_selected) : requireContext().getDrawable(R.drawable.ic_navbar_favorite));
            }
            menuItemFindItem.setVisible(true);
        }
        super.onPrepareOptionsMenu(menu);
        MenuItem menuItemFindItem3 = menu.findItem(R.id.action_overflow);
        if (menuItemFindItem3 == null || !menuItemFindItem3.isVisible() || (interfaceC9141K = this.f45053v0) == null) {
            return;
        }
        this.f45037f0.getSortBubbleTipVisibilityLiveResult().observe(getViewLifecycleOwner(), interfaceC9141K);
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onRemoveFromLibrarySuccessMLEvent(RemoveFromLibrarySuccessMLEvent removeFromLibrarySuccessMLEvent) {
        loadData();
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onRemoveOfflineAvailableSuccessMLEvent(RemoveOfflineAvailableSuccessMLEvent removeOfflineAvailableSuccessMLEvent) {
        if (removeOfflineAvailableSuccessMLEvent.f3295c == this.f45036e0.getPageContentType() || this.f45036e0.getIsHasMixedContentTypes()) {
            loadData();
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onResume() {
        C12670m c12670m;
        super.onResume();
        boolean isHasConnectivity = this.f45036e0.getIsHasConnectivity();
        C18715d c18715dM24829d = C18715d.m24829d();
        Context context = getContext();
        c18715dM24829d.getClass();
        if (isHasConnectivity != C18715d.m24831f(context)) {
            m16482L1();
        }
        C2806x mediaBrowser = getMediaBrowser();
        if (mediaBrowser == null || (c12670m = this.f45034c0) == null) {
            m16483M1();
        } else {
            c12670m.onMediaMetadataChanged(mediaBrowser.mo4113i0());
            this.f45034c0.onEvents(mediaBrowser, C13658f1.m17310c(4));
        }
        if (isTablet() && getOptionsMenuLayout() != 0) {
            setHasOptionsMenu(true);
        }
        ActivityC9033t activity = getActivity();
        if (activity != null) {
            new C11795c(getViewLifecycleOwner(), activity, new C12768y(this));
        }
        loadData();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("intent_key_library_downloaded_music", isDownloadedMusicMode());
        if (this.f45025T) {
            bundle.putParcelable("recycler_state", this.f45033b0);
            return;
        }
        SafeRecyclerView safeRecyclerView = this.f45022L;
        if (safeRecyclerView == null || safeRecyclerView.getLayoutManager() == null) {
            return;
        }
        bundle.putParcelable("recycler_state", this.f45022L.getLayoutManager().mo13422w0());
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onSetOfflineAvailableSuccessMLEvent(SetOfflineAvailableSuccessMLEvent setOfflineAvailableSuccessMLEvent) {
        if (isDownloadedMusicMode()) {
            if (setOfflineAvailableSuccessMLEvent == null || setOfflineAvailableSuccessMLEvent.f46657d == this.f45036e0.getPageContentType()) {
                loadData();
            }
        }
    }

    @Override // com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onStart() throws Throwable {
        int i10 = 7;
        super.onStart();
        this.f45036e0.onStart();
        C8237d c8237d = this.f45026U;
        if (c8237d != null && c8237d.f28612m == null) {
            c8237d.f28612m = this.f45038g0;
        }
        if (!isTablet() || !this.f45036e0.isTopLibrarySection()) {
            this.f45039h0.m22187a(this);
        }
        if (this.f45036e0.getPageContentType() == 0 || this.f45036e0.getSectionToDetail() == 26) {
            return;
        }
        if (this.f45040i0.getVisibility() != 0) {
            this.f45040i0.setVisibility(0);
        }
        if (isTablet()) {
            ConstraintLayout.C8835b c8835b = (ConstraintLayout.C8835b) this.f46621j.getLayoutParams();
            int dimension = (int) getResources().getDimension(R.dimen.endMargin);
            int i11 = C15557f1.f52645a;
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
            if (AppleMusicApplication.C10541a.m15193a().getResources().getConfiguration().orientation == 2) {
                dimension = Math.abs(C15557f1.m19403g().widthPixels - C15557f1.m19403g().heightPixels) / 2;
            }
            ((ViewGroup.MarginLayoutParams) c8835b).leftMargin = dimension;
            ((ViewGroup.MarginLayoutParams) c8835b).rightMargin = dimension;
            this.f46621j.setLayoutParams(c8835b);
        }
        this.f45040i0.setIconifiedByDefault(false);
        this.f45040i0.setContentDescription(this.f45036e0.getSearchViewContentDescription());
        this.f45040i0.setQueryHint(this.f45036e0.getSearchViewQueryHint());
        EditText editText = (EditText) this.f45040i0.findViewById(R.id.search_src_text);
        if (editText != null) {
            editText.setTextDirection(2);
            editText.setTextAlignment(2);
        }
        this.f45040i0.setOnQueryTextFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.apple.android.music.library.fragments.r
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z10) {
                LibraryDetailsPageFragment libraryDetailsPageFragment = this.f45259a;
                Objects.toString(libraryDetailsPageFragment.f45040i0.getQuery());
                if (!libraryDetailsPageFragment.f45036e0.isArtistDetailPage()) {
                    if (z10) {
                        View view2 = libraryDetailsPageFragment.getView();
                        if (libraryDetailsPageFragment.isFragmentFinishing() || view2 == null) {
                            return;
                        }
                        view2.post(new RunnableC12759p(libraryDetailsPageFragment, 0));
                        return;
                    }
                    View view3 = libraryDetailsPageFragment.getView();
                    if (libraryDetailsPageFragment.isFragmentFinishing() || view3 == null) {
                        return;
                    }
                    view3.post(new RunnableC4922a(libraryDetailsPageFragment, 1));
                    return;
                }
                if (z10) {
                    AbstractC22636s8 abstractC22636s8 = libraryDetailsPageFragment.f45046o0;
                    if (abstractC22636s8.f75160m0 != 3) {
                        abstractC22636s8.mo29038r0(3);
                    }
                    libraryDetailsPageFragment.f45046o0.f75152e0.setVisibility(8);
                    View view4 = libraryDetailsPageFragment.getView();
                    if (libraryDetailsPageFragment.isFragmentFinishing() || view4 == null) {
                        return;
                    }
                    view4.post(new RunnableC12759p(libraryDetailsPageFragment, 0));
                    return;
                }
                AbstractC22636s8 abstractC22636s9 = libraryDetailsPageFragment.f45046o0;
                if (abstractC22636s9.f75160m0 != 16) {
                    abstractC22636s9.mo29038r0(16);
                }
                libraryDetailsPageFragment.f45046o0.f75152e0.setVisibility(0);
                View view5 = libraryDetailsPageFragment.getView();
                if (libraryDetailsPageFragment.isFragmentFinishing() || view5 == null) {
                    return;
                }
                view5.post(new RunnableC4922a(libraryDetailsPageFragment, 1));
            }
        });
        C1976i c1976i = this.f45044m0;
        if (c1976i != null && !c1976i.mo318e()) {
            C1976i c1976i2 = this.f45044m0;
            c1976i2.getClass();
            EnumC1101b.m1809a(c1976i2);
        }
        C7846b c7846bM18874a = C14662f.m18874a(this.f45040i0);
        AbstractC25923i<R> abstractC25923iM32281m = c7846bM18874a.m32282n().m32278i(C25431a.m31570a()).m32275e(250L, TimeUnit.MILLISECONDS).m32281m(new C2628S(this, i10));
        C1787a c1787a = new C1787a(7);
        abstractC25923iM32281m.getClass();
        this.f45044m0 = new C3336q(abstractC25923iM32281m, c1787a).m32279j(C1434a.f4451d, C1434a.f4452e);
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onStop() {
        C12670m c12670m;
        super.onStop();
        C2806x mediaBrowser = getMediaBrowser();
        if (mediaBrowser != null && (c12670m = this.f45034c0) != null) {
            mediaBrowser.mo4120m(c12670m);
            this.f45034c0 = null;
        }
        C1976i c1976i = this.f45044m0;
        if (c1976i != null && !c1976i.mo318e()) {
            C1976i c1976i2 = this.f45044m0;
            c1976i2.getClass();
            EnumC1101b.m1809a(c1976i2);
        }
        ArrayList arrayList = this.f45039h0.f55685h;
        if (arrayList != null) {
            arrayList.remove(this);
        }
        this.f45036e0.setForceReloadData(true);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onViewCreated(View view, Bundle bundle) {
        ComposeView composeView;
        super.onViewCreated(view, bundle);
        if (this.f45022L.getLayoutManager() instanceof GridLayoutManager) {
            if (this.f45036e0.isShowAlbumsListForContentType()) {
                GridLayoutManager gridLayoutManager = (GridLayoutManager) this.f45022L.getLayoutManager();
                C12765v c12765v = new C12765v(this, this.f45036e0.getPageContentType());
                c12765v.f33570c = true;
                c12765v.f33571d = true;
                gridLayoutManager.f33564n0 = c12765v;
            } else {
                m16474D1((GridLayoutManager) this.f45022L.getLayoutManager(), this.f45036e0.getPageContentType());
            }
        }
        if (!isAddMusicMode()) {
            C11934a.m16094a(this.f45022L, getViewLifecycleOwner(), getFloatingElementsViewModel().getContainerBottomGradientOverlayColor());
            C12751h c12751h = C12751h.f45237a;
            View view2 = getView();
            BlurTarget blurTarget = view2 != null ? (BlurTarget) view2.findViewById(R.id.blur_target) : null;
            View view3 = getView();
            if (view3 != null && (composeView = (ComposeView) view3.findViewById(R.id.floating_app_bar_container)) != null) {
                composeView.setViewCompositionStrategy(InterfaceC21454i1.c.f69620a);
                composeView.setContent(new C1852h(-1433322844, new C12755l(blurTarget, this), true));
            }
        }
        this.f45036e0.getSearchResultsPageLiveData().observe(getViewLifecycleOwner(), new InterfaceC9141K<C11590T0<Search2PageResultsViewModel.C14648d>>() { // from class: com.apple.android.music.library.fragments.LibraryDetailsPageFragment.19
            @Override // androidx.lifecycle.InterfaceC9141K
            public void onChanged(C11590T0<Search2PageResultsViewModel.C14648d> c11590t0) {
                int i10 = LibraryDetailsPageFragment.f45021w0;
                Objects.toString(c11590t0);
            }
        });
    }

    @Override // com.google.android.material.appbar.AppBarLayout.InterfaceC17532b
    /* JADX INFO: renamed from: p */
    public final void mo15477p(AppBarLayout appBarLayout, int i10) {
        if (this.f45036e0.isArtistDetailPage()) {
            if (this.f46621j.getVisibility() != 0) {
                getResources().getDimension(R.dimen.library_sections_collapsing_height_with_artist_image_with_no_searchview);
            } else if (this.f45040i0.hasFocus()) {
                i10 = (int) getResources().getDimension(R.dimen.margin_64);
            } else {
                getResources().getDimension(R.dimen.library_sections_collapsing_height_with_artist_image);
            }
        } else if (isTablet()) {
            return;
        } else {
            this.f45046o0.f75156i0.getHeight();
        }
        if (C3671p.m5693j(getContext()) == null) {
            return;
        }
        Math.abs(i10);
    }

    @Override // com.apple.android.music.common.fragment.C11883a
    public final void refreshAdapter(int i10) {
        if (i10 < 0) {
            this.f45022L.getAdapter().m13533g();
        } else {
            this.f45022L.getAdapter().m13534h(i10);
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void reloadFromFavoriteUpdateEvent(C11954v0 c11954v0) {
        LibraryDetailsViewModel libraryDetailsViewModel;
        String str = c11954v0.f42984a;
        if (isFragmentFinishing() || (libraryDetailsViewModel = this.f45036e0) == null || !C10746b.c.m15430a(Integer.valueOf(libraryDetailsViewModel.getPageContentType()))) {
            return;
        }
        this.f45036e0.setForceReloadData(true);
        this.f45036e0.loadData();
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment
    /* JADX INFO: renamed from: s1 */
    public final void mo16489s1() {
        m16482L1();
    }

    @Override // p508Yb.AbstractC7972f, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a
    public final void scrollToTop() {
        SafeRecyclerView safeRecyclerView = this.f45022L;
        if (safeRecyclerView != null) {
            safeRecyclerView.m13491q0(0);
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final void setUserVisibleHint(boolean z10) {
        super.setUserVisibleHint(z10);
        LibraryDetailsViewModel libraryDetailsViewModel = this.f45036e0;
        if (libraryDetailsViewModel != null) {
            libraryDetailsViewModel.setUserVisibleHint(z10, getArguments());
        }
    }

    @Override // com.apple.android.music.common.fragment.C11883a
    public final boolean shouldListenToDownloadState() {
        return true;
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment
    /* JADX INFO: renamed from: t1 */
    public final void mo16490t1() {
        this.f45036e0.updateDownloadMusicMode(getArguments());
        this.f45036e0.onDownloadedLibraryStateChanged();
        if (isTablet()) {
            mo16493x1();
        }
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment
    /* JADX INFO: renamed from: u1 */
    public final void mo16491u1() {
        m16482L1();
    }

    @Override // com.apple.android.music.library.fragments.AbstractC12750g0
    /* JADX INFO: renamed from: w1 */
    public final Class<LibraryDetailsViewModel> mo16492w1() {
        return LibraryDetailsViewModel.class;
    }

    @Override // com.apple.android.music.library.fragments.AbstractC12750g0
    /* JADX INFO: renamed from: x1 */
    public final void mo16493x1() {
        LibraryDetailsViewModel libraryDetailsViewModel = this.f45036e0;
        if (libraryDetailsViewModel != null) {
            libraryDetailsViewModel.setForceReloadData(true);
        }
        loadData();
    }

    @Override // com.apple.android.music.library.fragments.AbstractC12750g0
    /* JADX INFO: renamed from: z1 */
    public final void mo16494z1(int i10) {
        super.mo16494z1(i10);
        this.f45036e0.invalidateOptionsMenu();
    }

    /* JADX INFO: renamed from: com.apple.android.music.library.fragments.LibraryDetailsPageFragment$k */
    /* JADX INFO: compiled from: MusicApp */
    public class C12668k implements RecyclerView.InterfaceC9417r {
        public C12668k() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.InterfaceC9417r
        /* JADX INFO: renamed from: c */
        public final boolean mo13606c(RecyclerView recyclerView, MotionEvent motionEvent) {
            LibraryDetailsPageFragment.this.dismissKeyboard();
            return false;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.InterfaceC9417r
        /* JADX INFO: renamed from: e */
        public final void mo13607e(boolean z10) {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.InterfaceC9417r
        /* JADX INFO: renamed from: a */
        public final void mo13605a(RecyclerView recyclerView, MotionEvent motionEvent) {
        }
    }
}
