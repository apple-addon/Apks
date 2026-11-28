package com.apple.android.music.common.actionsheet;

import C3.C0993k;
import C9.C1012e;
import H.C1151a;
import Nj.C1699g;
import Uj.C2505d;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Pair;
import android.view.View;
import androidx.lifecycle.AbstractC2922u;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.collection.fragment.DialogHostFragmentKt;
import com.apple.android.music.commerce.fragments.C3368b;
import com.apple.android.music.common.ActivityViewModel;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.C3458f;
import com.apple.android.music.common.D0;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.common.activity.PlayerActivity;
import com.apple.android.music.common.activity.TopNavigationActivity;
import com.apple.android.music.connect.activity.ReportConcernViewModel;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.figarometrics.events.Event;
import com.apple.android.music.library.model.LibrarySections;
import com.apple.android.music.lyrics.StaticLyricsFragment;
import com.apple.android.music.lyrics.StaticLyricsViewModel;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.model.AlbumCollectionItem;
import com.apple.android.music.model.ArtistCollectionItem;
import com.apple.android.music.model.BaseCollectionItemView;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.model.BaseShow;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.CommonHeaderCollectionItem;
import com.apple.android.music.model.Concert;
import com.apple.android.music.model.PlaybackItem;
import com.apple.android.music.model.Playlist;
import com.apple.android.music.model.Ticket;
import com.apple.android.music.player.L0;
import com.apple.android.music.player.viewmodel.PlayerLyricsViewModel;
import com.apple.android.music.settings.services.MediaTransferService;
import com.apple.android.music.utils.EnumC4181w0;
import com.apple.android.music.utils.ExtensionsKt;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import p202ja.C5120i0;
import p202ja.E0;

/* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3413e extends com.apple.android.music.common.r {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public static final /* synthetic */ int f40940g0 = 0;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final ActionSheetDialogFragment f40941T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final ArrayList f40942U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final List<A> f40943V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final CollectionItemView f40944W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final CollectionItemView f40945X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final J f40946Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final Z6.f f40947Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final ActionSheetDialogViewModel f40948a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final PlayerLyricsViewModel f40949b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final ActivityViewModel f40950c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final N8.q f40951d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final p220k7.e f40952e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final Ah.a f40953f0;

    /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f40954a;

        static {
            int[] iArr = new int[A.values().length];
            f40954a = iArr;
            try {
                iArr[A.ADD_TO_LIBRARY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f40954a[A.ADD_TO_PLAYLIST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f40954a[A.CREATE_STATION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f40954a[A.DELETE_FROM_LIBRARY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f40954a[A.REMOVE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f40954a[A.REMOVE_DOWNLOAD.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f40954a[A.REMOVE_FROM_PLAYLIST.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f40954a[A.DOWNLOAD.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f40954a[A.ADD_TO_QUEUE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f40954a[A.PLAY_NEXT.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f40954a[A.REPORT_CONCERN_PLAYLIST.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f40954a[A.REPORT_CONCERN_PROFILE.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f40954a[A.REPORT_CONCERN_LYRICS.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f40954a[A.REPORT_CONCERN_CREDITS.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f40954a[A.REPORT_CONCERN_CREDIT_ARTISTS.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f40954a[A.SHARE_ACTIVITY.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f40954a[A.SHARE_ALBUM.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f40954a[A.SHARE_ARTIST.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                f40954a[A.SHARE_CURATOR.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f40954a[A.SHARE_EDITOR.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f40954a[A.SHARE_PLAYLIST.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f40954a[A.SHARE_SONG.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f40954a[A.SHARE_VIDEO.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f40954a[A.SHARE_MOVIE.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f40954a[A.SHARE_EPISODE.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f40954a[A.SHARE_SEASON.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f40954a[A.SHARE_SHOW.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                f40954a[A.SHARE_PROFILE.ordinal()] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                f40954a[A.SHARE_RECORDL_LABEL.ordinal()] = 29;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                f40954a[A.SHARE_STATION.ordinal()] = 30;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                f40954a[A.LIVE_STATION_VIEW_SCHEDULE.ordinal()] = 31;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                f40954a[A.OPEN_IN_CLASSICAL_ROOM.ordinal()] = 32;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                f40954a[A.LOAD_AND_SHARE_LYRICS.ordinal()] = 33;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                f40954a[A.SHARE_LYRICS.ordinal()] = 34;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                f40954a[A.SHOW_ORIGINAL.ordinal()] = 35;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                f40954a[A.SHOW_PRONUNCIATION.ordinal()] = 36;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                f40954a[A.HIDE_ORIGINAL.ordinal()] = 37;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                f40954a[A.HIDE_PRONUNCIATION.ordinal()] = 38;
            } catch (NoSuchFieldError unused38) {
            }
            try {
                f40954a[A.SHOW_TRANSLATION.ordinal()] = 39;
            } catch (NoSuchFieldError unused39) {
            }
            try {
                f40954a[A.HIDE_TRANSLATION.ordinal()] = 40;
            } catch (NoSuchFieldError unused40) {
            }
            try {
                f40954a[A.BLOCK.ordinal()] = 41;
            } catch (NoSuchFieldError unused41) {
            }
            try {
                f40954a[A.UNBLOCK.ordinal()] = 42;
            } catch (NoSuchFieldError unused42) {
            }
            try {
                f40954a[A.UNFOLLOW_PROFILE.ordinal()] = 43;
            } catch (NoSuchFieldError unused43) {
            }
            try {
                f40954a[A.FOLLOW_PROFILE.ordinal()] = 44;
            } catch (NoSuchFieldError unused44) {
            }
            try {
                f40954a[A.REMOVE_USER.ordinal()] = 45;
            } catch (NoSuchFieldError unused45) {
            }
            try {
                f40954a[A.CANCEL_FOLLOW_REQUEST.ordinal()] = 46;
            } catch (NoSuchFieldError unused46) {
            }
            try {
                f40954a[A.EDIT_PROFILE.ordinal()] = 47;
            } catch (NoSuchFieldError unused47) {
            }
            try {
                f40954a[A.HIDE_CONTENT.ordinal()] = 48;
            } catch (NoSuchFieldError unused48) {
            }
            try {
                f40954a[A.SHOW_CONTENT.ordinal()] = 49;
            } catch (NoSuchFieldError unused49) {
            }
            try {
                f40954a[A.EDIT_PLAYLIST.ordinal()] = 50;
            } catch (NoSuchFieldError unused50) {
            }
            try {
                f40954a[A.SORT_PLAYLIST.ordinal()] = 51;
            } catch (NoSuchFieldError unused51) {
            }
            try {
                f40954a[A.SLEEP_TIMER.ordinal()] = 52;
            } catch (NoSuchFieldError unused52) {
            }
            try {
                f40954a[A.FAVORITE_ITEM.ordinal()] = 53;
            } catch (NoSuchFieldError unused53) {
            }
            try {
                f40954a[A.SUGGEST_LESS.ordinal()] = 54;
            } catch (NoSuchFieldError unused54) {
            }
            try {
                f40954a[A.UNDO_SUGGEST_LESS.ordinal()] = 55;
            } catch (NoSuchFieldError unused55) {
            }
            try {
                f40954a[A.UNDO_FAVORITE_ITEM.ordinal()] = 56;
            } catch (NoSuchFieldError unused56) {
            }
            try {
                f40954a[A.VIEW_SONG_CREDITS.ordinal()] = 57;
            } catch (NoSuchFieldError unused57) {
            }
            try {
                f40954a[A.SHOW_ARTIST.ordinal()] = 58;
            } catch (NoSuchFieldError unused58) {
            }
            try {
                f40954a[A.MANAGE_COLLABORATION.ordinal()] = 59;
            } catch (NoSuchFieldError unused59) {
            }
            try {
                f40954a[A.START_COLLABORATION.ordinal()] = 60;
            } catch (NoSuchFieldError unused60) {
            }
            try {
                f40954a[A.QUERY_CONTEXT_REPORT_A_CONCERN.ordinal()] = 61;
            } catch (NoSuchFieldError unused61) {
            }
            try {
                f40954a[A.EDIT_CATEGORIES.ordinal()] = 62;
            } catch (NoSuchFieldError unused62) {
            }
            try {
                f40954a[A.EDIT_PINS.ordinal()] = 63;
            } catch (NoSuchFieldError unused63) {
            }
            try {
                f40954a[A.PIN_ALBUM.ordinal()] = 64;
            } catch (NoSuchFieldError unused64) {
            }
            try {
                f40954a[A.PIN_ARTIST.ordinal()] = 65;
            } catch (NoSuchFieldError unused65) {
            }
            try {
                f40954a[A.PIN_PLAYLIST.ordinal()] = 66;
            } catch (NoSuchFieldError unused66) {
            }
            try {
                f40954a[A.PIN_SONG.ordinal()] = 67;
            } catch (NoSuchFieldError unused67) {
            }
            try {
                f40954a[A.PIN_VIDEO.ordinal()] = 68;
            } catch (NoSuchFieldError unused68) {
            }
            try {
                f40954a[A.UNPIN_ALBUM.ordinal()] = 69;
            } catch (NoSuchFieldError unused69) {
            }
            try {
                f40954a[A.UNPIN_ARTIST.ordinal()] = 70;
            } catch (NoSuchFieldError unused70) {
            }
            try {
                f40954a[A.UNPIN_PLAYLIST.ordinal()] = 71;
            } catch (NoSuchFieldError unused71) {
            }
            try {
                f40954a[A.UNPIN_SONG.ordinal()] = 72;
            } catch (NoSuchFieldError unused72) {
            }
            try {
                f40954a[A.UNPIN_VIDEO.ordinal()] = 73;
            } catch (NoSuchFieldError unused73) {
            }
            try {
                f40954a[A.SHARE_CONCERT.ordinal()] = 74;
            } catch (NoSuchFieldError unused74) {
            }
            try {
                f40954a[A.GET_TICKETS_CONCERT.ordinal()] = 75;
            } catch (NoSuchFieldError unused75) {
            }
            try {
                f40954a[A.ADD_TO_CALENDAR_CONCERT.ordinal()] = 76;
            } catch (NoSuchFieldError unused76) {
            }
            try {
                f40954a[A.PLAY_ARTIST_STATION_CONCERT.ordinal()] = 77;
            } catch (NoSuchFieldError unused77) {
            }
            try {
                f40954a[A.GO_TO_ARTIST_CONCERT.ordinal()] = 78;
            } catch (NoSuchFieldError unused78) {
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.e$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ BaseContentItem f40955a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f40956b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ BaseActivity f40957c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ J f40958d;

        public b(J j10, BaseActivity baseActivity, BaseContentItem baseContentItem, boolean z10) {
            this.f40955a = baseContentItem;
            this.f40956b = z10;
            this.f40957c = baseActivity;
            this.f40958d = j10;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            BaseContentItem baseContentItem = this.f40955a;
            baseContentItem.setInLibrary(false);
            boolean z10 = this.f40956b;
            BaseActivity baseActivity = this.f40957c;
            if (z10) {
                com.apple.android.music.metrics.b.N(baseActivity, baseContentItem);
            } else {
                com.apple.android.music.metrics.b.H(baseActivity, baseContentItem);
            }
            C3427s.d(baseContentItem, this.f40958d);
        }
    }

    public C3413e(ActionSheetDialogFragment actionSheetDialogFragment, ArrayList arrayList, CollectionItemView collectionItemView, CollectionItemView collectionItemView2, Z6.f fVar, F9.a aVar, boolean z10, J j10) {
        BaseActivityFragment baseActivityFragmentY0;
        super(actionSheetDialogFragment.getContext(), null);
        this.f40943V = Arrays.asList(A.ADD_TO_LIBRARY, A.DELETE_FROM_LIBRARY, A.REMOVE, A.DOWNLOAD, A.UNDO_FAVORITE_ITEM, A.FAVORITE_ITEM, A.SUGGEST_LESS, A.UNDO_SUGGEST_LESS, A.ADD_TO_PLAYLIST, A.PIN_ARTIST, A.PIN_PLAYLIST, A.PIN_ALBUM, A.PIN_SONG, A.PIN_VIDEO, A.UNPIN_ARTIST, A.UNPIN_PLAYLIST, A.UNPIN_ALBUM, A.UNPIN_SONG, A.UNPIN_VIDEO);
        Ah.a aVar2 = new Ah.a();
        this.f40953f0 = aVar2;
        this.f40941T = actionSheetDialogFragment;
        this.f40942U = arrayList;
        this.f40944W = collectionItemView;
        this.f40945X = collectionItemView2;
        this.f40946Y = j10;
        this.f40947Z = fVar;
        this.f41704x = aVar;
        this.f41691H = z10;
        p212k.d owner = (p212k.d) actionSheetDialogFragment.getContext();
        kotlin.jvm.internal.l.g(owner, "owner");
        f0 viewModelStore = owner.getViewModelStore();
        e0.c defaultViewModelProviderFactory = owner.getDefaultViewModelProviderFactory();
        p413u3.d dVarC = C0993k.c(defaultViewModelProviderFactory, "factory", viewModelStore, defaultViewModelProviderFactory, owner.getDefaultViewModelCreationExtras());
        p445vi.d dVarK = p287ni.a.k(PlayerLyricsViewModel.class);
        String strH = dVarK.h();
        if (strH == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        this.f40949b0 = (PlayerLyricsViewModel) dVarC.a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strH), dVarK);
        p212k.d owner2 = (p212k.d) actionSheetDialogFragment.getContext();
        kotlin.jvm.internal.l.g(owner2, "owner");
        f0 viewModelStore2 = owner2.getViewModelStore();
        e0.c defaultViewModelProviderFactory2 = owner2.getDefaultViewModelProviderFactory();
        p413u3.d dVarC2 = C0993k.c(defaultViewModelProviderFactory2, "factory", viewModelStore2, defaultViewModelProviderFactory2, owner2.getDefaultViewModelCreationExtras());
        p445vi.d dVarK2 = p287ni.a.k(ActivityViewModel.class);
        String strH2 = dVarK2.h();
        if (strH2 == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        this.f40950c0 = (ActivityViewModel) dVarC2.a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strH2), dVarK2);
        p212k.d owner3 = (p212k.d) actionSheetDialogFragment.getContext();
        kotlin.jvm.internal.l.g(owner3, "owner");
        f0 viewModelStore3 = owner3.getViewModelStore();
        e0.c defaultViewModelProviderFactory3 = owner3.getDefaultViewModelProviderFactory();
        p413u3.d dVarC3 = C0993k.c(defaultViewModelProviderFactory3, "factory", viewModelStore3, defaultViewModelProviderFactory3, owner3.getDefaultViewModelCreationExtras());
        p445vi.d dVarK3 = p287ni.a.k(ActionSheetDialogViewModel.class);
        String strH3 = dVarK3.h();
        if (strH3 == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        this.f40948a0 = (ActionSheetDialogViewModel) dVarC3.a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strH3), dVarK3);
        if (actionSheetDialogFragment.getContext() instanceof TopNavigationActivity) {
            N8.q qVarY0 = ((TopNavigationActivity) actionSheetDialogFragment.getContext()).Y0();
            this.f40951d0 = qVarY0 == null ? new N8.b() : qVarY0;
        } else if (actionSheetDialogFragment.getContext() instanceof N8.q) {
            this.f40951d0 = (N8.q) actionSheetDialogFragment.getContext();
        } else {
            this.f40951d0 = new N8.b();
        }
        new N8.d();
        this.f40952e0 = new p220k7.e();
        if (!(actionSheetDialogFragment.getContext() instanceof TopNavigationActivity) || (baseActivityFragmentY0 = ((TopNavigationActivity) actionSheetDialogFragment.getContext()).Y0()) == null) {
            return;
        }
        baseActivityFragmentY0.getLifecycle().a(new C3458f(baseActivityFragmentY0, AbstractC2922u.b.DESTROYED, aVar2));
    }

    public static void C0(J j10, BaseActivity baseActivity, BaseContentItem baseContentItem, boolean z10) {
        ArrayList<C3368b.d> arrayList = new ArrayList<>(3);
        String string = baseActivity.getString(R.string.delete_confirmation_dialog_message_downloaded_uploaded_song);
        C3368b.e eVar = C3368b.e.VERTICAL;
        arrayList.add(new C3368b.d(baseActivity.getString(R.string.delete_uploaded_song), new b(j10, baseActivity, baseContentItem, z10)));
        C3368b.c cVarD = I6.P.d(arrayList, new C3368b.d(baseActivity.getString(R.string.cancel), null));
        cVarD.f40224b = string;
        cVarD.f40225c = arrayList;
        cVarD.f40226d = true;
        if (eVar != null) {
            cVarD.f40228f = eVar;
        }
        baseActivity.l0(cVarD);
    }

    public static void w0(C3413e c3413e, MediaLibrary.b bVar) {
        c3413e.getClass();
        p202ja.Y.q(bVar);
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        if (mediaLibraryD0 == null) {
            return;
        }
        com.apple.android.medialibrary.library.a aVar = (com.apple.android.medialibrary.library.a) mediaLibraryD0;
        if (aVar.f37779h == MediaLibrary.MediaLibraryState.INITIALIZED) {
            aVar.I(bVar).j(new C1151a(6), new D0().a());
        }
    }

    public static HashMap<String, Object> x0(int i10) {
        HashMap map = new HashMap();
        N8.c.Companion.getClass();
        map.put("kind", N8.c.C0128c.a(i10));
        HashMap<String, Object> map2 = new HashMap<>();
        map2.put("actionDetails", map);
        return map2;
    }

    public static ArrayList y0(CollectionItemView collectionItemView) {
        if (collectionItemView == null) {
            return null;
        }
        HashMap map = new HashMap();
        map.put("id", collectionItemView.getId());
        map.put("locationPosition", 0);
        map.put("locationType", "Shelf");
        map.put("name", collectionItemView.getTitle());
        int contentType = collectionItemView.getContentType();
        N8.c.Companion.getClass();
        map.put("kind", N8.c.C0128c.a(contentType));
        ArrayList arrayList = new ArrayList();
        arrayList.add(map);
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0120  */
    public final void A0(View view, CollectionItemView collectionItemView, Boolean bool) {
        String currentLyricsId;
        Bundle bundle = new Bundle();
        bundle.putInt("intent_destination_id", R.id.report_concern_fragment);
        DialogHostFragmentKt.b(bundle);
        int contentType = collectionItemView.getContentType();
        if (contentType != 1) {
            if (contentType == 4) {
                bundle.putString(ReportConcernViewModel.BUNDLE_KEY_CONCERN_TYPE, p240l8.a.CONCERN_TYPE_SHARED_PLAYLIST.toString());
                bundle.putString(ReportConcernViewModel.BUNDLE_KEY_ID, collectionItemView.getId());
            } else if (contentType != 6) {
                if (contentType == 37) {
                    bundle.putString(ReportConcernViewModel.BUNDLE_KEY_CONCERN_TYPE, p240l8.a.CONCERN_TYPE_PROFILE.toString());
                    bundle.putString(ReportConcernViewModel.BUNDLE_KEY_ID, collectionItemView.getId());
                } else {
                    if (contentType != 55) {
                        throw new IllegalArgumentException("Source item content type not recognized: " + collectionItemView.getContentType());
                    }
                    bundle.putString(ReportConcernViewModel.BUNDLE_KEY_CONCERN_TYPE, p240l8.a.CONCERN_TYPE_QUERY_CONTEXT.toString());
                    bundle.putSerializable("intent_key_report_a_concern_item", collectionItemView);
                }
            } else if (bool.booleanValue()) {
                bundle.putString(ReportConcernViewModel.BUNDLE_KEY_CONCERN_TYPE, p240l8.a.CONCERN_TYPE_CREDIT_ARTIST.toString());
                if (collectionItemView instanceof ArtistCollectionItem) {
                    bundle.putString(ReportConcernViewModel.REQUEST_PARAM_CREDITS_SONG_ID, ((ArtistCollectionItem) collectionItemView).getCreditSongId());
                }
                bundle.putString(ReportConcernViewModel.REQUEST_PARAM_CREDITS_ARTIST_ID, collectionItemView.getId());
            }
        } else if (bool.booleanValue()) {
            bundle.putString(ReportConcernViewModel.BUNDLE_KEY_CONCERN_TYPE, p240l8.a.CONCERN_TYPE_CREDITS.toString());
            bundle.putString(ReportConcernViewModel.REQUEST_PARAM_CREDITS_SONG_ID, collectionItemView.getId());
        } else {
            bundle.putString(ReportConcernViewModel.BUNDLE_KEY_CONCERN_TYPE, p240l8.a.CONCERN_TYPE_LYRICS.toString());
            bundle.putString(ReportConcernViewModel.BUNDLE_KEY_ID, collectionItemView.getId());
            BaseActivity owner = K();
            if (owner instanceof TopNavigationActivity) {
                BaseActivityFragment owner2 = ((TopNavigationActivity) owner).Z0();
                if (owner2 instanceof StaticLyricsFragment) {
                    kotlin.jvm.internal.l.g(owner2, "owner");
                    f0 store = owner2.getViewModelStore();
                    e0.c factory = owner2.getDefaultViewModelProviderFactory();
                    p374s3.a defaultViewModelCreationExtras = owner2.getDefaultViewModelCreationExtras();
                    kotlin.jvm.internal.l.g(store, "store");
                    kotlin.jvm.internal.l.g(factory, "factory");
                    p413u3.d dVarB = B3.b.b(defaultViewModelCreationExtras, "defaultCreationExtras", store, factory, defaultViewModelCreationExtras);
                    p445vi.d dVarK = p287ni.a.k(StaticLyricsViewModel.class);
                    String strH = dVarK.h();
                    if (strH == null) {
                        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
                    }
                    currentLyricsId = ((StaticLyricsViewModel) dVarB.a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strH), dVarK)).getLyricsId();
                } else {
                    currentLyricsId = null;
                }
            } else {
                currentLyricsId = null;
            }
            if (currentLyricsId == null) {
                kotlin.jvm.internal.l.g(owner, "owner");
                f0 viewModelStore = owner.getViewModelStore();
                e0.c defaultViewModelProviderFactory = owner.getDefaultViewModelProviderFactory();
                p413u3.d dVarC = C0993k.c(defaultViewModelProviderFactory, "factory", viewModelStore, defaultViewModelProviderFactory, owner.getDefaultViewModelCreationExtras());
                p445vi.d dVarK2 = p287ni.a.k(PlayerLyricsViewModel.class);
                String strH2 = dVarK2.h();
                if (strH2 == null) {
                    throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
                }
                currentLyricsId = ((PlayerLyricsViewModel) dVarC.a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strH2), dVarK2)).getCurrentLyricsId();
            }
            if (currentLyricsId != null) {
                bundle.putString(ReportConcernViewModel.REQUEST_PARAM_LYRICS_VER, currentLyricsId);
            } else {
                collectionItemView.getTitle();
                collectionItemView.getId();
                new Throwable().fillInStackTrace();
            }
        }
        M9.p.o(view, bundle.getInt("intent_destination_id", R.id.destination_none), bundle);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0037  */
    public final void B0(Bundle bundle) {
        CollectionItemView collectionItemViewMo18clone;
        p144gc.d dVarD = p144gc.d.d();
        BaseActivity baseActivityK = K();
        dVarD.getClass();
        if (!p144gc.d.f(baseActivityK)) {
            BaseActivity baseActivityK2 = K();
            C3368b.c cVar = new C3368b.c();
            cVar.f40223a = baseActivityK2.getString(R.string.no_internet_dialog_title);
            cVar.f40224b = baseActivityK2.getString(R.string.no_internet_dialog_generic);
            baseActivityK2.l0(cVar);
            return;
        }
        this.f40949b0.notifyShareLyricsLifetime(PlayerLyricsViewModel.d.LAUNCHING);
        CollectionItemView sourceItem = this.f40944W;
        if (sourceItem instanceof BaseCollectionItemView) {
            collectionItemViewMo18clone = ((BaseCollectionItemView) sourceItem).mo18clone();
            if (collectionItemViewMo18clone instanceof BaseContentItem) {
                ((BaseContentItem) collectionItemViewMo18clone).artwork = null;
                collectionItemViewMo18clone.setImageUrl(sourceItem.getImageUrl());
            } else {
                collectionItemViewMo18clone = sourceItem;
            }
        } else {
            collectionItemViewMo18clone = sourceItem;
        }
        BaseActivity baseActivityK3 = K();
        k0(baseActivityK3, collectionItemViewMo18clone, -1, bundle);
        if (!(baseActivityK3 instanceof PlayerActivity) || ((PlayerActivity) baseActivityK3).d1() == null) {
            return;
        }
        kotlin.jvm.internal.l.g(sourceItem, "sourceItem");
        com.apple.android.music.metrics.b.u(K(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.SHARE, "ShareLyrics", null, L(0, collectionItemViewMo18clone), null, null, com.apple.android.music.metrics.b.ACTION_CONTEXT_CONTEXTUAL_ACTION);
    }

    @Override // com.apple.android.music.common.r
    public final M9.s.a D(int i10, View view, BaseActivity baseActivity, CollectionItemView collectionItemView) {
        M9.s.a aVarG = G(baseActivity, i10, collectionItemView, null, view);
        if (collectionItemView.getContentType() == 37) {
            Bundle bundle = aVarG.f12367a;
            bundle.putString("key_profile_id", collectionItemView.getId());
            bundle.putString("titleOfPage", collectionItemView.getTitle());
        }
        return aVarG;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003b  */
    /* JADX WARN: Code duplicated, block: B:20:0x0042  */
    /* JADX WARN: Code duplicated, block: B:21:0x004c  */
    /* JADX WARN: Code duplicated, block: B:26:0x0061  */
    @Override // com.apple.android.music.common.r, com.apple.android.music.common.R0
    public final void b(View view, CollectionItemView collectionItemView) {
        CollectionItemView collectionItemView2;
        Z6.f fVar;
        int contentType = collectionItemView.getContentType();
        ActionSheetDialogFragment actionSheetDialogFragment = this.f40941T;
        if (contentType == 1 || contentType == 2) {
            collectionItemView2 = this.f40944W;
            fVar = this.f40947Z;
            if (fVar != null) {
                L0.w(fVar, collectionItemView2, K(), new Pair[0]);
            } else {
                L0.u(collectionItemView2, K(), new Pair[0]);
            }
            if (collectionItemView.getContentType() != 2 || collectionItemView.getContentType() == 14) {
                K();
                com.apple.android.music.common.r.h0(collectionItemView);
            }
        } else if (contentType == 3 || contentType == 4 || contentType == 5) {
            L0.q(this.f41704x, K(), collectionItemView);
            if (actionSheetDialogFragment.getActivity() != null) {
                ((BaseActivity) actionSheetDialogFragment.getActivity()).O0();
            }
        } else if (contentType == 14 || contentType == 42) {
            collectionItemView2 = this.f40944W;
            fVar = this.f40947Z;
            if (fVar != null) {
                L0.w(fVar, collectionItemView2, K(), new Pair[0]);
            } else {
                L0.u(collectionItemView2, K(), new Pair[0]);
            }
            if (collectionItemView.getContentType() != 2) {
                K();
                com.apple.android.music.common.r.h0(collectionItemView);
            } else {
                K();
                com.apple.android.music.common.r.h0(collectionItemView);
            }
        } else {
            c0(collectionItemView, view, null);
        }
        if (actionSheetDialogFragment != null) {
            ExtensionsKt.w(actionSheetDialogFragment);
        }
    }

    @Override // com.apple.android.music.common.r, com.apple.android.music.common.R0
    public final boolean s(int i10, View view, CollectionItemView collectionItemView) {
        return false;
    }

    @Override // com.apple.android.music.common.r, com.apple.android.music.common.R0
    public final void x(View view, CollectionItemView collectionItemView) {
        int i10;
        BaseContentItem baseContentItemI = B3.h.i(collectionItemView);
        if (baseContentItemI == null) {
            z(0, view, collectionItemView);
            return;
        }
        if (!com.apple.android.music.common.r.R(K(), baseContentItemI)) {
            com.apple.android.music.common.r.P(K());
            if (baseContentItemI.getContentType() == 6) {
                i10 = R.id.artist_fragment;
            } else if (baseContentItemI.getContentType() == 11 || baseContentItemI.getContentType() == 12) {
                i10 = R.id.curator_label_fragment;
            } else {
                i10 = baseContentItemI.getContentType() == 37 ? R.id.action_social_profile : R.id.destination_none;
            }
            if (i10 != R.id.destination_none) {
                com.apple.android.music.common.r.V(view, D(i10, view, K(), baseContentItemI));
            }
        }
        ActionSheetDialogFragment actionSheetDialogFragment = this.f40941T;
        if (actionSheetDialogFragment != null) {
            ExtensionsKt.w(actionSheetDialogFragment);
        }
    }

    @Override // com.apple.android.music.common.r, com.apple.android.music.common.R0
    public final void z(int i10, View view, CollectionItemView collectionItemView) {
        ActionSheetDialogFragment actionSheetDialogFragment;
        Ticket[] tickets;
        MediaEntity mediaEntityI;
        MediaEntity mediaEntityI2;
        String id2;
        Bundle bundle;
        int i11;
        Ticket[] tickets2;
        String str;
        String title;
        ActionSheetDialogFragment actionSheetDialogFragment2 = this.f40941T;
        CollectionItemView collectionItemView2 = this.f40944W;
        if (i10 != 0 || collectionItemView2.getContentType() == 55 || collectionItemView2.getContentType() == 56 || collectionItemView2.getContentType() == 57 || collectionItemView2.getContentType() == 58) {
            int contentType = collectionItemView2.getContentType();
            ArrayList arrayList = this.f40942U;
            C c10 = (contentType == 55 || collectionItemView2.getContentType() == 56 || collectionItemView2.getContentType() == 57 || collectionItemView2.getContentType() == 58) ? (C) arrayList.get(i10) : (C) arrayList.get(i10 - 1);
            if (this.f40943V.contains(c10)) {
                if (!(com.apple.android.medialibrary.library.a.d0() == null ? false : ((com.apple.android.medialibrary.library.a) com.apple.android.medialibrary.library.a.d0()).isReady())) {
                    com.apple.android.music.common.r.u0(actionSheetDialogFragment2 != null ? actionSheetDialogFragment2.getActivity() : K());
                    return;
                }
            }
            if ((collectionItemView instanceof CommonHeaderCollectionItem) && !((CommonHeaderCollectionItem) collectionItemView).isEnabled()) {
                return;
            }
            boolean z10 = c10 instanceof A;
            N8.q metricProvider = this.f40951d0;
            if (z10) {
                A a10 = (A) c10;
                int i12 = a.f40954a[a10.ordinal()];
                J j10 = this.f40946Y;
                actionSheetDialogFragment = actionSheetDialogFragment2;
                CollectionItemView collectionItemView3 = this.f40945X;
                switch (i12) {
                    case 1:
                        p144gc.d dVarD = p144gc.d.d();
                        BaseActivity baseActivityK = K();
                        dVarD.getClass();
                        if (!p144gc.d.f(baseActivityK)) {
                            if (actionSheetDialogFragment != null) {
                                ExtensionsKt.w(actionSheetDialogFragment);
                            }
                            p144gc.d dVarD2 = p144gc.d.d();
                            BaseActivity baseActivityK2 = K();
                            dVarD2.getClass();
                            p144gc.d.i(baseActivityK2);
                        } else if (collectionItemView2 instanceof BaseContentItem) {
                            BaseActivity baseActivityK3 = K();
                            com.apple.android.music.metrics.b bVar = com.apple.android.music.metrics.b.INSTANCE;
                            com.apple.android.music.metrics.b.t(baseActivityK3, ClickEvent.ClickTargetType.menuItem, ClickEvent.ClickActionType.ADD, ClickEvent.ClickActionDetail.ADD_TO_LIBRARY.getDetailName(), null, null, null);
                            F9.o.a((BaseContentItem) collectionItemView2, K());
                        }
                        break;
                    case 2:
                        p202ja.L0 l10 = p202ja.L0.f60507a;
                        E0 e0A = p202ja.L0.a();
                        Boolean bool = Boolean.FALSE;
                        O2.e.a<Boolean> aVar = p202ja.L0.l;
                        boolean zBooleanValue = ((Boolean) e0A.d(aVar, bool)).booleanValue();
                        boolean zG = p202ja.Y.g();
                        if (!zBooleanValue && zG) {
                            ArrayList<C3368b.d> arrayList2 = new ArrayList<>();
                            arrayList2.add(new C3368b.d(K().getString(R.string.atpwatl_dialog_button_positive), new ViewOnClickListenerC3414f(this, view)));
                            C3368b.c cVarD = I6.P.d(arrayList2, new C3368b.d(K().getString(R.string.atpwatl_dialog_button_negative), new ViewOnClickListenerC3415g(this, view)));
                            cVarD.f40223a = K().getString(R.string.atpwatl_dialog_title);
                            cVarD.f40224b = K().getString(R.string.atpwatl_dialog_message);
                            cVarD.f40225c = arrayList2;
                            cVarD.f40227e = new DialogInterfaceOnDismissListenerC3416h(this);
                            C3368b.e1(cVarD).show(K().M(), "b");
                            p202ja.L0.a().h(aVar, Boolean.TRUE);
                        } else if (zBooleanValue) {
                            z0(view);
                            com.apple.android.music.common.r.P(K());
                        }
                        break;
                    case 3:
                        L0.n(K(), collectionItemView2);
                        if (actionSheetDialogFragment.getActivity() instanceof BaseActivity) {
                            ((BaseActivity) actionSheetDialogFragment.getActivity()).O0();
                        }
                        break;
                    case 4:
                    case 5:
                    case 6:
                        if (K() != null && (collectionItemView2 instanceof BaseContentItem)) {
                            if (collectionItemView2.isDownloaded() && MediaTransferService.f49220f == MediaTransferService.b.ONGOING) {
                                BaseActivity baseActivityK4 = K();
                                C3368b.c cVar = new C3368b.c();
                                cVar.f40223a = K().getResources().getString(R.string.move_offline_assets_while_removing_alert_title);
                                cVar.f40224b = MediaTransferService.f49219e == com.apple.android.music.download.g.SDCARD ? K().getResources().getString(R.string.move_offline_assets_to_sdcard_while_removing_alert_message) : K().getResources().getString(R.string.move_offline_assets_to_device_while_removing_alert_message);
                                baseActivityK4.l0(cVar);
                            } else if (!collectionItemView2.isInLibrary()) {
                                F9.o.z((BaseContentItem) collectionItemView2, this.f41691H);
                            } else {
                                C3427s.e(K(), (BaseContentItem) collectionItemView2, this.f41691H, this.f40946Y, false, a10 == A.DELETE_FROM_LIBRARY);
                            }
                        }
                        break;
                    case 7:
                        if (K() != null && (collectionItemView2 instanceof BaseContentItem)) {
                            if (collectionItemView2.isDownloaded() && MediaTransferService.f49220f == MediaTransferService.b.ONGOING) {
                                BaseActivity baseActivityK5 = K();
                                C3368b.c cVar2 = new C3368b.c();
                                cVar2.f40223a = K().getResources().getString(R.string.move_offline_assets_while_removing_alert_title);
                                cVar2.f40224b = MediaTransferService.f49219e == com.apple.android.music.download.g.SDCARD ? K().getResources().getString(R.string.move_offline_assets_to_sdcard_while_removing_alert_message) : K().getResources().getString(R.string.move_offline_assets_to_device_while_removing_alert_message);
                                baseActivityK5.l0(cVar2);
                            } else if (j10 != null) {
                                long j11 = j10.f40797b;
                                if (j11 != -1) {
                                    BaseContentItem baseContentItem = (BaseContentItem) collectionItemView2;
                                    if (F9.o.s(baseContentItem)) {
                                        D9.i iVar = new D9.i(j10.f40796a, j11, baseContentItem);
                                        iVar.f2834f = j10.f40800e;
                                        iVar.d();
                                    }
                                }
                            }
                        }
                        break;
                    case 8:
                        if (collectionItemView2 instanceof BaseContentItem) {
                            com.apple.android.music.metrics.b.z(K(), collectionItemView2, com.apple.android.music.metrics.b.ACTION_CONTEXT_CONTEXTUAL_ACTION);
                            BaseActivity context = K();
                            com.apple.android.music.download.controller.a aVar2 = com.apple.android.music.download.controller.a.f43025a;
                            kotlin.jvm.internal.l.g(context, "context");
                            com.apple.android.music.download.controller.a.d(context, (BaseContentItem) collectionItemView2, false, 28);
                        }
                        break;
                    case 9:
                        BaseActivity baseActivityK6 = K();
                        com.apple.android.music.metrics.b bVar2 = com.apple.android.music.metrics.b.INSTANCE;
                        HashMap map = new HashMap();
                        int contentType2 = collectionItemView2.getContentType();
                        N8.c.Companion.getClass();
                        map.put("kind", N8.c.C0128c.a(contentType2));
                        com.apple.android.music.metrics.b.u(baseActivityK6, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.SELECT, collectionItemView2.getId(), null, null, map, null, com.apple.android.music.metrics.b.ACTION_CONTEXT_CONTEXTUAL_ACTION);
                        L0.b(this.f41704x, K(), collectionItemView2);
                        break;
                    case 10:
                        if (j10 == null || (id2 = j10.f40801f) == null) {
                            id2 = null;
                        }
                        BaseActivity baseActivityK7 = K();
                        com.apple.android.music.metrics.b bVar3 = com.apple.android.music.metrics.b.INSTANCE;
                        HashMap map2 = new HashMap();
                        int contentType3 = collectionItemView2.getContentType();
                        N8.c.Companion.getClass();
                        map2.put("kind", N8.c.C0128c.a(contentType3));
                        if (id2 == null) {
                            id2 = collectionItemView2.getId();
                        }
                        com.apple.android.music.metrics.b.u(baseActivityK7, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.ADD, id2, null, null, map2, null, com.apple.android.music.metrics.b.ACTION_CONTEXT_CONTEXTUAL_ACTION);
                        BaseActivity context2 = K();
                        F9.a aVar3 = this.f41704x;
                        L0 l11 = L0.f45981a;
                        kotlin.jvm.internal.l.g(context2, "context");
                        L0.C(collectionItemView2, context2, aVar3, 2, null);
                        break;
                    case 11:
                    case 12:
                    case 13:
                        A0(view, collectionItemView2, Boolean.FALSE);
                        com.apple.android.music.metrics.b.u(K(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.REPORTCONCERNS, collectionItemView2.getId(), null, null, null, metricProvider.getMetricPageContext(), com.apple.android.music.metrics.b.ACTION_CONTEXT_CONTEXTUAL_ACTION);
                        break;
                    case 14:
                    case 15:
                        A0(view, collectionItemView2, Boolean.TRUE);
                        com.apple.android.music.metrics.b.u(K(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.REPORTCONCERNS, collectionItemView2.getId(), null, null, null, metricProvider.getMetricPageContext(), com.apple.android.music.metrics.b.ACTION_CONTEXT_CONTEXTUAL_ACTION);
                        break;
                    case 16:
                    case 17:
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                    case 24:
                    case 25:
                    case 26:
                    case 27:
                    case 28:
                    case 29:
                        j0(K(), collectionItemView2, collectionItemView.getTitle(), null);
                        break;
                    case 30:
                        if (collectionItemView2.getContentType() == 9) {
                            j0(K(), collectionItemView2, collectionItemView.getTitle(), null);
                        } else if (collectionItemView3 != null && collectionItemView3.getContentType() == 9) {
                            j0(K(), collectionItemView3, collectionItemView.getTitle(), null);
                        }
                        break;
                    case 31:
                        Serializable serializable = j10.f40803h;
                        if (serializable != null) {
                            Bundle bundle2 = new Bundle();
                            bundle2.putInt("intent_destination_id", R.id.live_station_schedule_fragment);
                            bundle2.putSerializable("key_multiply_radio_upcoming_shows", serializable);
                            bundle2.putString("key_multiply_radio_station_id", collectionItemView2.getId());
                            bundle2.putString("titleOfPage", collectionItemView2.getTitle());
                            bundle2.putString("key_id", collectionItemView2.getId());
                            M9.p.o(view, bundle2.getInt("intent_destination_id", R.id.destination_none), bundle2);
                            HashMap map3 = new HashMap();
                            map3.put(Relationship.STATION_RELATIONSHIP_KEY, collectionItemView2.getId());
                            com.apple.android.music.metrics.b.t(K(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.NAVIGATE, "fullSchedule", collectionItemView2.getUrl(), L(i10, collectionItemView), map3);
                        }
                        break;
                    case 32:
                        String classicalUrl = collectionItemView2 instanceof AlbumCollectionItem ? ((AlbumCollectionItem) collectionItemView2).getClassicalUrl() : collectionItemView2 instanceof ArtistCollectionItem ? ((ArtistCollectionItem) collectionItemView2).getClassicalUrl() : null;
                        BaseActivity baseActivityK8 = K();
                        if (classicalUrl != null && baseActivityK8 != null) {
                            this.f40952e0.e(baseActivityK8, classicalUrl, p220k7.c.CONTEXTUAL_MENU_ITEM);
                        }
                        break;
                    case 33:
                        bundle = new Bundle();
                        bundle.putBoolean("BUNDLE_LYRICS_LOAD_REQUESTED", true);
                        B0(bundle);
                        break;
                    case 34:
                        bundle = null;
                        B0(bundle);
                        break;
                    case 35:
                    case 36:
                        C5120i0.m(true);
                        if (!C5120i0.f()) {
                            C5120i0.l();
                        }
                        break;
                    case 37:
                    case 38:
                        C5120i0.m(false);
                        if (!C5120i0.f()) {
                            C5120i0.l();
                        }
                        break;
                    case 39:
                        C5120i0.n(true);
                        if (!C5120i0.f()) {
                            C5120i0.l();
                        }
                        break;
                    case 40:
                        C5120i0.n(false);
                        if (!C5120i0.f()) {
                            C5120i0.l();
                        }
                        break;
                    case 41:
                        BaseActivity baseActivityK9 = K();
                        BaseContentItem baseContentItem2 = (BaseContentItem) collectionItemView2;
                        ArrayList<C3368b.d> arrayList3 = new ArrayList<>(3);
                        C3368b.e eVar = C3368b.e.HORIZONTAL;
                        String string = baseActivityK9.getString(R.string.block_user_dialog_title, baseContentItem2.getTitle());
                        String string2 = baseActivityK9.getString(R.string.block_user_dialog_text);
                        arrayList3.add(new C3368b.d(baseActivityK9.getString(R.string.cancel), null));
                        C3368b.d dVar = new C3368b.d(baseActivityK9.getString(R.string.block_user), new ViewOnClickListenerC3420l(this, baseContentItem2, i10));
                        dVar.f40231c = Integer.valueOf(baseActivityK9.getColor(R.color.destructive_action_text_color));
                        C3368b.c cVarD2 = I6.P.d(arrayList3, dVar);
                        cVarD2.f40223a = string;
                        cVarD2.f40224b = string2;
                        cVarD2.f40225c = arrayList3;
                        cVarD2.f40226d = true;
                        if (eVar != null) {
                            cVarD2.f40228f = eVar;
                        }
                        baseActivityK9.l0(cVarD2);
                        break;
                    case 42:
                        y(i10, view, collectionItemView2);
                        break;
                    case 43:
                        y(i10, view, collectionItemView2);
                        break;
                    case 44:
                        y(i10, view, collectionItemView2);
                        break;
                    case 45:
                        BaseActivity baseActivityK10 = K();
                        BaseContentItem baseContentItem3 = (BaseContentItem) collectionItemView2;
                        ArrayList<C3368b.d> arrayList4 = new ArrayList<>(3);
                        C3368b.e eVar2 = C3368b.e.VERTICAL;
                        String string3 = baseActivityK10.getString(R.string.remove_user_dialog_title, baseContentItem3.getTitle());
                        String string4 = baseActivityK10.getString(R.string.remove_user_dialog_text);
                        arrayList4.add(new C3368b.d(baseActivityK10.getString(R.string.action_remove_follower), new ViewOnClickListenerC3422m(this, baseContentItem3)));
                        arrayList4.add(new C3368b.d(baseActivityK10.getString(R.string.action_block_follower), new ViewOnClickListenerC3423n(this, baseContentItem3)));
                        C3368b.c cVarD3 = I6.P.d(arrayList4, new C3368b.d(baseActivityK10.getString(R.string.cancel), null));
                        cVarD3.f40223a = string3;
                        cVarD3.f40224b = string4;
                        cVarD3.f40225c = arrayList4;
                        cVarD3.f40226d = true;
                        if (eVar2 != null) {
                            cVarD3.f40228f = eVar2;
                        }
                        baseActivityK10.l0(cVarD3);
                        break;
                    case 46:
                        y(i10, view, collectionItemView2);
                        break;
                    case 47:
                        y(i10, view, collectionItemView2);
                        break;
                    case 48:
                        Xa.c.b bVar4 = Xa.c.b.hide;
                        K();
                        t0(collectionItemView2, bVar4, i10);
                        break;
                    case 49:
                        Xa.c.b bVar5 = Xa.c.b.unhide;
                        K();
                        t0(collectionItemView2, bVar5, i10);
                        break;
                    case 50:
                        Bundle bundle3 = new Bundle();
                        if (K().getResources().getBoolean(R.bool.isNewUIForNewPlaylistsOnly) || !(!collectionItemView2.isEditable() || collectionItemView2.isSmartGenius() || collectionItemView2.isSmart())) {
                            i11 = 1;
                            ExtensionsKt.k(bundle3, EnumC4181w0.EXISTING_PLAYLIST);
                        } else {
                            ExtensionsKt.k(bundle3, EnumC4181w0.COVER_ONLY);
                            i11 = 1;
                            bundle3.putBoolean("intent_key_edit_title", true);
                        }
                        DialogHostFragmentKt.b(bundle3);
                        bundle3.putSerializable("intent_key_edit_playlist_item", collectionItemView2);
                        bundle3.putInt("launchMode", i11);
                        bundle3.putLong("intent_key_edit_playlist_item_id", collectionItemView2.getPersistentId());
                        bundle3.putSerializable("intent_key_edit_playlist_item", collectionItemView2);
                        if (collectionItemView2 instanceof Playlist) {
                            bundle3.putBoolean("intent_key_is_editing_collaboration_playlist", ((Playlist) collectionItemView2).isCollaborative());
                        }
                        bundle3.putStringArray("artworks_url", collectionItemView2.getImageUrls());
                        bundle3.putString("artwork_url", collectionItemView2.getImageUrl());
                        bundle3.putBoolean("intent_key_add_item_to_playlist_in_mode", this.f41691H);
                        M9.p.o(view, bundle3.getInt("intent_destination_id", R.id.destination_none), bundle3);
                        break;
                    case 51:
                        MediaEntity mediaEntityI3 = C1012e.i(collectionItemView2);
                        M m10 = new M();
                        Bundle bundle4 = new Bundle();
                        bundle4.putSerializable("mediaentity_container", mediaEntityI3);
                        m10.setArguments(bundle4);
                        m10.show(I().M(), M.class.getSimpleName());
                        break;
                    case 52:
                        try {
                            collectionItemView2.getTitle();
                            collectionItemView2.getContentType();
                            collectionItemView3.getTitle();
                            collectionItemView3.getContentType();
                            mediaEntityI = C1012e.i(collectionItemView2);
                            try {
                                mediaEntityI2 = C1012e.i(collectionItemView3);
                            } catch (Exception unused) {
                                mediaEntityI2 = null;
                            }
                        } catch (Exception unused2) {
                            mediaEntityI = null;
                        }
                        d0 d0Var = new d0();
                        Bundle bundle5 = new Bundle();
                        bundle5.putSerializable("mediaentity_item", mediaEntityI);
                        bundle5.putSerializable("mediaentity_container", mediaEntityI2);
                        d0Var.setArguments(bundle5);
                        d0Var.show(I().M(), "SleepTimerSheet");
                        com.apple.android.music.metrics.b.u(K(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.SLEEPTIMER, collectionItemView2.getId(), null, null, null, metricProvider.getMetricPageContext(), com.apple.android.music.metrics.b.ACTION_CONTEXT_CONTEXTUAL_ACTION);
                        break;
                    case 53:
                        com.apple.android.music.metrics.b.A(K(), C1012e.i(collectionItemView2), com.apple.android.music.metrics.b.ACTION_CONTEXT_CONTEXTUAL_ACTION);
                        F9.o.v((BaseContentItem) collectionItemView2, MediaLibrary.f.a(2), 2, true);
                        break;
                    case 54:
                        F9.o.v((BaseContentItem) collectionItemView2, MediaLibrary.f.a(3), 3, true);
                        break;
                    case 55:
                        F9.o.v((BaseContentItem) collectionItemView2, MediaLibrary.f.a(1), 1, false);
                        break;
                    case 56:
                        com.apple.android.music.metrics.b.S(K(), C1012e.i(collectionItemView2), com.apple.android.music.metrics.b.ACTION_CONTEXT_CONTEXTUAL_ACTION);
                        F9.o.v((BaseContentItem) collectionItemView2, MediaLibrary.f.a(1), 1, true);
                        break;
                    case 57:
                        Bundle bundleB = F9.f.b(R.id.song_credits_fragment, "intent_destination_id");
                        bundleB.putString("adamId", collectionItemView2 instanceof PlaybackItem ? ((PlaybackItem) collectionItemView2).getSubscriptionStoreId() : collectionItemView2.getId());
                        M9.p.o(view, bundleB.getInt("intent_destination_id", R.id.destination_none), bundleB);
                        com.apple.android.music.metrics.b.u(K(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.CREDITS, collectionItemView2.getId(), null, null, null, metricProvider.getMetricPageContext(), com.apple.android.music.metrics.b.ACTION_CONTEXT_CONTEXTUAL_ACTION);
                        com.apple.android.music.common.r.P(K());
                        break;
                    case 58:
                        a0(collectionItemView2, view, i10, null);
                        break;
                    case 59:
                    case 60:
                        Bundle bundle6 = new Bundle();
                        bundle6.putLong("medialibrary_pid", collectionItemView.getPersistentId());
                        ActivityViewModel activityViewModel = this.f40950c0;
                        if (activityViewModel != null) {
                            activityViewModel.notifyEvent(80, bundle6);
                        }
                        break;
                    case 61:
                        A0(view, collectionItemView2, Boolean.FALSE);
                        break;
                    case 62:
                        P9.f.a(new P9.e(com.apple.android.music.viewmodel.g.LIBRARY_EDIT_CATEGORIES));
                        break;
                    case 63:
                        P9.f.a(new P9.e(com.apple.android.music.viewmodel.g.LIBRARY_EDIT_PINS));
                        com.apple.android.music.metrics.b.u(K(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.EDIT_PINS, "EditLibraryPins", null, null, null, metricProvider.getMetricPageContext(), com.apple.android.music.metrics.b.ACTION_CONTEXT_CONTEXTUAL_ACTION);
                        break;
                    case 64:
                    case 65:
                    case 66:
                    case 67:
                    case 68:
                        this.f40948a0.setPinLibraryItemStatus(K(), (BaseContentItem) collectionItemView2, 3, 1, new C3417i(this));
                        com.apple.android.music.metrics.b.u(K(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.PIN, collectionItemView2.getId(), null, y0(collectionItemView2), x0(collectionItemView2.getContentType()), metricProvider.getMetricPageContext(), com.apple.android.music.metrics.b.ACTION_CONTEXT_CONTEXTUAL_ACTION);
                        break;
                    case 69:
                    case 70:
                    case 71:
                    case 72:
                    case 73:
                        this.f40948a0.setPinLibraryItemStatus(K(), (BaseContentItem) collectionItemView2, 0, 3, null);
                        com.apple.android.music.metrics.b.u(K(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.UNPIN, collectionItemView2.getId(), null, y0(collectionItemView2), x0(collectionItemView2.getContentType()), metricProvider.getMetricPageContext(), com.apple.android.music.metrics.b.ACTION_CONTEXT_CONTEXTUAL_ACTION);
                        break;
                    case 74:
                        if (collectionItemView2 instanceof Concert) {
                            Concert concert = (Concert) collectionItemView2;
                            if (concert.getShareUrl() != null) {
                                com.apple.android.music.common.E0 e10 = com.apple.android.music.common.E0.f40437a;
                                BaseActivity baseActivityK11 = K();
                                String shareUrl = concert.getShareUrl();
                                String id3 = concert.getId();
                                e10.getClass();
                                com.apple.android.music.common.E0.b(baseActivityK11, shareUrl, id3);
                                com.apple.android.music.metrics.b.u(K(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.SHARE, concert.getArtistId(), null, null, null, metricProvider.getMetricPageContext(), com.apple.android.music.metrics.b.ACTION_CONTEXT_CONTEXTUAL_ACTION);
                            }
                        }
                        break;
                    case 75:
                        if ((collectionItemView2 instanceof Concert) && (tickets2 = ((Concert) collectionItemView2).getTickets()) != null && tickets2.length != 0) {
                            if (tickets2.length <= 1) {
                                String url = tickets2[0].getUrl();
                                if (url != null) {
                                    p200j8.w wVar = p200j8.w.f60352a;
                                    BaseActivity context3 = K();
                                    wVar.getClass();
                                    kotlin.jvm.internal.l.g(context3, "context");
                                    context3.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(url)));
                                    com.apple.android.music.metrics.b.u(K(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.NAVIGATE, tickets2[0].getVendor(), url, null, null, metricProvider.getMetricPageContext(), com.apple.android.music.metrics.b.ACTION_CONTEXT_CONTEXTUAL_ACTION);
                                }
                            } else {
                                s0(K(), new C3418j(K().getString(R.string.concert_get_tickets)), this.f40944W, i10, null);
                                BaseActivity provider = K();
                                ClickEvent.ClickTargetType targetType = ClickEvent.ClickTargetType.button;
                                ClickEvent.ClickActionType actionType = ClickEvent.ClickActionType.ACTION_SHEET;
                                kotlin.jvm.internal.l.g(provider, "provider");
                                kotlin.jvm.internal.l.g(targetType, "targetType");
                                kotlin.jvm.internal.l.g(actionType, "actionType");
                                com.apple.android.music.metrics.c.h(provider, targetType, actionType, "GetTickets", null, null, null, null, null, null, 1008);
                            }
                        }
                        break;
                    case 76:
                        if (collectionItemView2 instanceof Concert) {
                            Concert concert2 = (Concert) collectionItemView2;
                            if (concert2.getStartDateTime() == null || concert2.getEndDateTime() == null || concert2.getZoneId() == null) {
                                String str2 = concert2.getStartDateTime() == null ? "Add to Calendar fails due to missing data! start time is null;" : "Add to Calendar fails due to missing data! ";
                                if (concert2.getEndDateTime() == null) {
                                    str2.concat("end time is null;");
                                }
                                concert2.getZoneId();
                            } else {
                                if (concert2.getTitle() == null) {
                                    if (concert2.getArtist() != null) {
                                        title = concert2.getArtist().getTitle();
                                    } else {
                                        str = null;
                                    }
                                    p200j8.w wVar2 = p200j8.w.f60352a;
                                    BaseActivity baseActivityK12 = K();
                                    LocalDateTime startDateTime = concert2.getStartDateTime();
                                    LocalDateTime endDateTime = concert2.getEndDateTime();
                                    ZoneId zoneId = concert2.getZoneId();
                                    String venueName = concert2.getVenueName();
                                    wVar2.getClass();
                                    p200j8.w.a(baseActivityK12, str, startDateTime, endDateTime, zoneId, venueName);
                                    com.apple.android.music.metrics.b.u(K(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.NAVIGATE, "AddToCalendar", null, null, null, metricProvider.getMetricPageContext(), com.apple.android.music.metrics.b.ACTION_CONTEXT_CONTEXTUAL_ACTION);
                                } else {
                                    title = concert2.getTitle();
                                }
                                str = title;
                                p200j8.w wVar3 = p200j8.w.f60352a;
                                BaseActivity baseActivityK13 = K();
                                LocalDateTime startDateTime2 = concert2.getStartDateTime();
                                LocalDateTime endDateTime2 = concert2.getEndDateTime();
                                ZoneId zoneId2 = concert2.getZoneId();
                                String venueName2 = concert2.getVenueName();
                                wVar3.getClass();
                                p200j8.w.a(baseActivityK13, str, startDateTime2, endDateTime2, zoneId2, venueName2);
                                com.apple.android.music.metrics.b.u(K(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.NAVIGATE, "AddToCalendar", null, null, null, metricProvider.getMetricPageContext(), com.apple.android.music.metrics.b.ACTION_CONTEXT_CONTEXTUAL_ACTION);
                            }
                        }
                        break;
                    case 77:
                        if (collectionItemView2 instanceof Concert) {
                            Concert concert3 = (Concert) collectionItemView2;
                            CollectionItemView artistStation = concert3.getArtistStation();
                            if (artistStation == null) {
                                String artistId = concert3.getArtistId();
                                if (artistId != null) {
                                    p200j8.w.f60352a.getClass();
                                    kotlin.jvm.internal.l.g(metricProvider, "metricProvider");
                                    AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                                    Context contextA = AppleMusicApplication.a.a();
                                    C2505d c2505d = p200j8.w.f60353b;
                                    Xj.c cVar3 = Nj.Y.f13596a;
                                    C1699g.c(c2505d, Xj.b.f26480b, null, new p200j8.v(artistId, contextA, metricProvider, null), 2);
                                }
                            } else {
                                BaseActivity context4 = K();
                                L0 l12 = L0.f45981a;
                                kotlin.jvm.internal.l.g(context4, "context");
                                L0.G(context4, artistStation, false);
                                ClickEvent.ClickTargetType clickTargetType = ClickEvent.ClickTargetType.button;
                                ClickEvent.ClickActionType clickActionType = ClickEvent.ClickActionType.PLAY;
                                String id4 = artistStation.getId();
                                int contentType4 = artistStation.getContentType();
                                HashMap map4 = new HashMap();
                                N8.c.Companion.getClass();
                                map4.put("kind", N8.c.C0128c.a(contentType4));
                                HashMap map5 = new HashMap();
                                map5.put("actionDetails", map4);
                                com.apple.android.music.metrics.c.g(this.f40951d0, clickTargetType, clickActionType, id4, null, null, map5, null, com.apple.android.music.metrics.b.ACTION_CONTEXT_CONTEXTUAL_ACTION, J3.B.b(Event.PAGE_DATA_SET_ID, artistStation.getRecommendationId()));
                            }
                        }
                        break;
                    case 78:
                        if (collectionItemView2 instanceof Concert) {
                            CollectionItemView artist = ((Concert) collectionItemView2).getArtist();
                            view.setTag(R.id.metrics_target_type, ClickEvent.ClickTargetType.button);
                            view.setTag(R.id.metrics_action_context, com.apple.android.music.metrics.b.ACTION_CONTEXT_CONTEXTUAL_ACTION);
                            a0(artist, view, i10, null);
                        }
                        break;
                }
            } else {
                actionSheetDialogFragment = actionSheetDialogFragment2;
                if (c10 instanceof D) {
                    D d10 = (D) c10;
                    CollectionItemView collectionItemView4 = d10.f40772a;
                    Ticket ticket = (!(collectionItemView4 instanceof Concert) || (tickets = ((Concert) collectionItemView4).getTickets()) == null) ? null : (Ticket) p042bi.n.W(d10.f40773b, tickets);
                    if (ticket != null && ticket.getUrl() != null) {
                        p200j8.w wVar4 = p200j8.w.f60352a;
                        BaseActivity context5 = K();
                        String url2 = ticket.getUrl();
                        wVar4.getClass();
                        kotlin.jvm.internal.l.g(context5, "context");
                        kotlin.jvm.internal.l.g(url2, "url");
                        context5.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(url2)));
                        com.apple.android.music.metrics.b.u(K(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.NAVIGATE, ticket.getVendor(), ticket.getUrl(), null, null, metricProvider.getMetricPageContext(), com.apple.android.music.metrics.b.ACTION_CONTEXT_CONTEXTUAL_ACTION);
                    }
                }
            }
        } else {
            if (collectionItemView.getContentType() == 1 || collectionItemView.getContentType() == 36) {
                PlaybackItem playbackItem = (PlaybackItem) collectionItemView;
                AlbumCollectionItem albumCollectionItem = new AlbumCollectionItem();
                albumCollectionItem.setId(playbackItem.getCollectionId());
                albumCollectionItem.setUrl(playbackItem.getUrl());
                albumCollectionItem.setInLibrary(playbackItem.isInLibrary());
                if (playbackItem.isInLibrary()) {
                    albumCollectionItem.setPersistentId(playbackItem.getCollectionPersistentId());
                }
                a0(albumCollectionItem, view, i10, null);
            } else if (collectionItemView.getContentType() == 33 && collectionItemView.getUrl() == null) {
                g0(collectionItemView, K(), false, view);
            } else if (collectionItemView.getContentType() == 26 && collectionItemView.getUrl() == null) {
                f0((BaseShow) collectionItemView, K(), view);
            } else if (collectionItemView.getContentType() != 2 && collectionItemView.getContentType() != 14) {
                a0(collectionItemView, view, i10, null);
            } else if (collectionItemView.getCollectionId() != null && !collectionItemView.getCollectionId().equals("0")) {
                Bundle bundle7 = new Bundle();
                bundle7.putInt("intent_destination_id", (this.f41695b == null || !DialogHostFragmentKt.d(view)) ? R.id.action_album_compose : R.id.action_album_legacy);
                bundle7.putString("adamId", collectionItemView.getCollectionId());
                M9.p.o(view, bundle7.getInt("intent_destination_id", R.id.destination_none), bundle7);
            }
            actionSheetDialogFragment = actionSheetDialogFragment2;
        }
        if (actionSheetDialogFragment != null) {
            ExtensionsKt.w(actionSheetDialogFragment);
        }
    }

    public final void z0(View view) {
        if (!F9.o.t()) {
            ActionSheetDialogFragment actionSheetDialogFragment = this.f40941T;
            com.apple.android.music.common.r.u0(actionSheetDialogFragment != null ? actionSheetDialogFragment.getActivity() : K());
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putInt("intent_destination_id", R.id.action_select_playlist);
        DialogHostFragmentKt.b(bundle);
        bundle.putInt("intent_key_library_detail_pagetype_position", LibrarySections.PLAYLISTS.getPosition());
        CollectionItemView collectionItemView = this.f40944W;
        bundle.putSerializable("intent_key_add_item_to_playlist", collectionItemView);
        bundle.putInt("startEnterTransition", R.anim.activity_slide_up);
        bundle.putInt("startExitTransition", R.anim.activity_hold);
        bundle.putInt("finishEnterTransition", R.anim.activity_hold);
        bundle.putInt("finishExitTransition", R.anim.activity_slide_down);
        bundle.putBoolean("intent_key_add_item_to_playlist_in_mode", this.f41691H);
        bundle.putParcelable("intent_key_filter_by_entity", this.f41704x);
        bundle.putInt("intent_key_fragments_to_pop", 1);
        BaseActivity baseActivityK = K();
        String id2 = collectionItemView.getId();
        HashMap<String, Object> actionDetail = ClickEvent.ClickActionDetail.ADD_TO_PLAYLIST.getActionDetail();
        com.apple.android.music.metrics.b bVar = com.apple.android.music.metrics.b.INSTANCE;
        com.apple.android.music.metrics.b.t(baseActivityK, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.SELECT, id2, null, null, actionDetail);
        M9.p.o(view, R.id.action_select_playlist, bundle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C3413e(Context context, CollectionItemView collectionItemView) {
        super(context, null);
        this.f40943V = Arrays.asList(A.ADD_TO_LIBRARY, A.DELETE_FROM_LIBRARY, A.REMOVE, A.DOWNLOAD, A.UNDO_FAVORITE_ITEM, A.FAVORITE_ITEM, A.SUGGEST_LESS, A.UNDO_SUGGEST_LESS, A.ADD_TO_PLAYLIST, A.PIN_ARTIST, A.PIN_PLAYLIST, A.PIN_ALBUM, A.PIN_SONG, A.PIN_VIDEO, A.UNPIN_ARTIST, A.UNPIN_PLAYLIST, A.UNPIN_ALBUM, A.UNPIN_SONG, A.UNPIN_VIDEO);
        this.f40953f0 = new Ah.a();
        this.f40941T = null;
        this.f40942U = new ArrayList(0);
        this.f40944W = collectionItemView;
        this.f40945X = null;
        this.f40946Y = null;
        this.f40947Z = null;
        p212k.d owner = (p212k.d) context;
        kotlin.jvm.internal.l.g(owner, "owner");
        f0 viewModelStore = owner.getViewModelStore();
        e0.c factory = owner.getDefaultViewModelProviderFactory();
        p374s3.a defaultCreationExtras = owner.getDefaultViewModelCreationExtras();
        kotlin.jvm.internal.l.g(factory, "factory");
        kotlin.jvm.internal.l.g(defaultCreationExtras, "defaultCreationExtras");
        p413u3.d dVar = new p413u3.d(viewModelStore, factory, defaultCreationExtras);
        p445vi.d dVarK = p287ni.a.k(PlayerLyricsViewModel.class);
        String strH = dVarK.h();
        if (strH != null) {
            this.f40949b0 = (PlayerLyricsViewModel) dVar.a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strH), dVarK);
            if (context instanceof TopNavigationActivity) {
                N8.q qVarY0 = ((TopNavigationActivity) context).Y0();
                this.f40951d0 = qVarY0 == null ? new N8.b() : qVarY0;
            } else if (context instanceof N8.q) {
                this.f40951d0 = (N8.q) context;
            } else {
                this.f40951d0 = new N8.b();
            }
            new N8.d();
            this.f40952e0 = new p220k7.e();
            return;
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }
}
