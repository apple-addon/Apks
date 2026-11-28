package com.apple.android.music.common.actionsheet;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Pair;
import android.view.View;
import androidx.lifecycle.AbstractC9187u;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import bi.C10075n;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.collection.fragment.DialogHostFragmentKt;
import com.apple.android.music.commerce.fragments.C11378b;
import com.apple.android.music.common.ActivityViewModel;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.C11497D0;
import com.apple.android.music.common.C11499E0;
import com.apple.android.music.common.C11843f;
import com.apple.android.music.common.C11931r;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.common.activity.PlayerActivity;
import com.apple.android.music.common.activity.TopNavigationActivity;
import com.apple.android.music.connect.activity.ReportConcernViewModel;
import com.apple.android.music.download.EnumC12368g;
import com.apple.android.music.download.controller.C12357a;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.figarometrics.events.Event;
import com.apple.android.music.library.model.LibrarySections;
import com.apple.android.music.lyrics.StaticLyricsFragment;
import com.apple.android.music.lyrics.StaticLyricsViewModel;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.metrics.C13332c;
import com.apple.android.music.metrics.EnumC13331b;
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
import com.apple.android.music.player.C13606L0;
import com.apple.android.music.player.viewmodel.PlayerLyricsViewModel;
import com.apple.android.music.settings.services.MediaTransferService;
import com.apple.android.music.utils.EnumC15594w0;
import com.apple.android.music.utils.ExtensionsKt;
import com.apple.android.music.viewmodel.EnumC15620g;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import ni.C20883a;
import p017Ah.C0135a;
import p025B3.C0230b;
import p025B3.C0236h;
import p047C3.C0532k;
import p053C9.C0589e;
import p075D9.C0832i;
import p118F9.C1355a;
import p118F9.C1360f;
import p118F9.C1369o;
import p150H.C1787a;
import p177I6.C2282P;
import p195J3.C2446B;
import p262M9.C3671p;
import p262M9.C3674s;
import p282N8.C3930b;
import p282N8.C3931c;
import p282N8.C3932d;
import p282N8.InterfaceC3945q;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p296O2.AbstractC4310e;
import p324P9.C4593e;
import p324P9.C4594f;
import p436Uj.C6877d;
import p487Xa.C7754c;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p524Z6.InterfaceC8239f;
import p658gc.C18715d;
import p710j8.C19359v;
import p710j8.C19360w;
import p712ja.C19374E0;
import p712ja.C19388L0;
import p712ja.C19412Y;
import p712ja.C19441i0;
import p722k.ActivityC19609d;
import p730k7.C19687e;
import p730k7.EnumC19685c;
import p748l8.EnumC20133a;
import p865s3.AbstractC23015a;
import p890u3.C23411d;
import vi.InterfaceC23815d;

/* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C11663e extends C11931r {

    /* JADX INFO: renamed from: g0 */
    public static final /* synthetic */ int f42131g0 = 0;

    /* JADX INFO: renamed from: T */
    public final ActionSheetDialogFragment f42132T;

    /* JADX INFO: renamed from: U */
    public final ArrayList f42133U;

    /* JADX INFO: renamed from: V */
    public final List<EnumC11600A> f42134V;

    /* JADX INFO: renamed from: W */
    public final CollectionItemView f42135W;

    /* JADX INFO: renamed from: X */
    public final CollectionItemView f42136X;

    /* JADX INFO: renamed from: Y */
    public final C11625J f42137Y;

    /* JADX INFO: renamed from: Z */
    public final InterfaceC8239f f42138Z;

    /* JADX INFO: renamed from: a0 */
    public final ActionSheetDialogViewModel f42139a0;

    /* JADX INFO: renamed from: b0 */
    public final PlayerLyricsViewModel f42140b0;

    /* JADX INFO: renamed from: c0 */
    public final ActivityViewModel f42141c0;

    /* JADX INFO: renamed from: d0 */
    public final InterfaceC3945q f42142d0;

    /* JADX INFO: renamed from: e0 */
    public final C19687e f42143e0;

    /* JADX INFO: renamed from: f0 */
    public final C0135a f42144f0;

    /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f42145a;

        static {
            int[] iArr = new int[EnumC11600A.values().length];
            f42145a = iArr;
            try {
                iArr[EnumC11600A.ADD_TO_LIBRARY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f42145a[EnumC11600A.ADD_TO_PLAYLIST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f42145a[EnumC11600A.CREATE_STATION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f42145a[EnumC11600A.DELETE_FROM_LIBRARY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f42145a[EnumC11600A.REMOVE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f42145a[EnumC11600A.REMOVE_DOWNLOAD.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f42145a[EnumC11600A.REMOVE_FROM_PLAYLIST.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f42145a[EnumC11600A.DOWNLOAD.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f42145a[EnumC11600A.ADD_TO_QUEUE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f42145a[EnumC11600A.PLAY_NEXT.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f42145a[EnumC11600A.REPORT_CONCERN_PLAYLIST.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f42145a[EnumC11600A.REPORT_CONCERN_PROFILE.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f42145a[EnumC11600A.REPORT_CONCERN_LYRICS.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f42145a[EnumC11600A.REPORT_CONCERN_CREDITS.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f42145a[EnumC11600A.REPORT_CONCERN_CREDIT_ARTISTS.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f42145a[EnumC11600A.SHARE_ACTIVITY.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f42145a[EnumC11600A.SHARE_ALBUM.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f42145a[EnumC11600A.SHARE_ARTIST.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                f42145a[EnumC11600A.SHARE_CURATOR.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f42145a[EnumC11600A.SHARE_EDITOR.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f42145a[EnumC11600A.SHARE_PLAYLIST.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f42145a[EnumC11600A.SHARE_SONG.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f42145a[EnumC11600A.SHARE_VIDEO.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f42145a[EnumC11600A.SHARE_MOVIE.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f42145a[EnumC11600A.SHARE_EPISODE.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f42145a[EnumC11600A.SHARE_SEASON.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f42145a[EnumC11600A.SHARE_SHOW.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                f42145a[EnumC11600A.SHARE_PROFILE.ordinal()] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                f42145a[EnumC11600A.SHARE_RECORDL_LABEL.ordinal()] = 29;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                f42145a[EnumC11600A.SHARE_STATION.ordinal()] = 30;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                f42145a[EnumC11600A.LIVE_STATION_VIEW_SCHEDULE.ordinal()] = 31;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                f42145a[EnumC11600A.OPEN_IN_CLASSICAL_ROOM.ordinal()] = 32;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                f42145a[EnumC11600A.LOAD_AND_SHARE_LYRICS.ordinal()] = 33;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                f42145a[EnumC11600A.SHARE_LYRICS.ordinal()] = 34;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                f42145a[EnumC11600A.SHOW_ORIGINAL.ordinal()] = 35;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                f42145a[EnumC11600A.SHOW_PRONUNCIATION.ordinal()] = 36;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                f42145a[EnumC11600A.HIDE_ORIGINAL.ordinal()] = 37;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                f42145a[EnumC11600A.HIDE_PRONUNCIATION.ordinal()] = 38;
            } catch (NoSuchFieldError unused38) {
            }
            try {
                f42145a[EnumC11600A.SHOW_TRANSLATION.ordinal()] = 39;
            } catch (NoSuchFieldError unused39) {
            }
            try {
                f42145a[EnumC11600A.HIDE_TRANSLATION.ordinal()] = 40;
            } catch (NoSuchFieldError unused40) {
            }
            try {
                f42145a[EnumC11600A.BLOCK.ordinal()] = 41;
            } catch (NoSuchFieldError unused41) {
            }
            try {
                f42145a[EnumC11600A.UNBLOCK.ordinal()] = 42;
            } catch (NoSuchFieldError unused42) {
            }
            try {
                f42145a[EnumC11600A.UNFOLLOW_PROFILE.ordinal()] = 43;
            } catch (NoSuchFieldError unused43) {
            }
            try {
                f42145a[EnumC11600A.FOLLOW_PROFILE.ordinal()] = 44;
            } catch (NoSuchFieldError unused44) {
            }
            try {
                f42145a[EnumC11600A.REMOVE_USER.ordinal()] = 45;
            } catch (NoSuchFieldError unused45) {
            }
            try {
                f42145a[EnumC11600A.CANCEL_FOLLOW_REQUEST.ordinal()] = 46;
            } catch (NoSuchFieldError unused46) {
            }
            try {
                f42145a[EnumC11600A.EDIT_PROFILE.ordinal()] = 47;
            } catch (NoSuchFieldError unused47) {
            }
            try {
                f42145a[EnumC11600A.HIDE_CONTENT.ordinal()] = 48;
            } catch (NoSuchFieldError unused48) {
            }
            try {
                f42145a[EnumC11600A.SHOW_CONTENT.ordinal()] = 49;
            } catch (NoSuchFieldError unused49) {
            }
            try {
                f42145a[EnumC11600A.EDIT_PLAYLIST.ordinal()] = 50;
            } catch (NoSuchFieldError unused50) {
            }
            try {
                f42145a[EnumC11600A.SORT_PLAYLIST.ordinal()] = 51;
            } catch (NoSuchFieldError unused51) {
            }
            try {
                f42145a[EnumC11600A.SLEEP_TIMER.ordinal()] = 52;
            } catch (NoSuchFieldError unused52) {
            }
            try {
                f42145a[EnumC11600A.FAVORITE_ITEM.ordinal()] = 53;
            } catch (NoSuchFieldError unused53) {
            }
            try {
                f42145a[EnumC11600A.SUGGEST_LESS.ordinal()] = 54;
            } catch (NoSuchFieldError unused54) {
            }
            try {
                f42145a[EnumC11600A.UNDO_SUGGEST_LESS.ordinal()] = 55;
            } catch (NoSuchFieldError unused55) {
            }
            try {
                f42145a[EnumC11600A.UNDO_FAVORITE_ITEM.ordinal()] = 56;
            } catch (NoSuchFieldError unused56) {
            }
            try {
                f42145a[EnumC11600A.VIEW_SONG_CREDITS.ordinal()] = 57;
            } catch (NoSuchFieldError unused57) {
            }
            try {
                f42145a[EnumC11600A.SHOW_ARTIST.ordinal()] = 58;
            } catch (NoSuchFieldError unused58) {
            }
            try {
                f42145a[EnumC11600A.MANAGE_COLLABORATION.ordinal()] = 59;
            } catch (NoSuchFieldError unused59) {
            }
            try {
                f42145a[EnumC11600A.START_COLLABORATION.ordinal()] = 60;
            } catch (NoSuchFieldError unused60) {
            }
            try {
                f42145a[EnumC11600A.QUERY_CONTEXT_REPORT_A_CONCERN.ordinal()] = 61;
            } catch (NoSuchFieldError unused61) {
            }
            try {
                f42145a[EnumC11600A.EDIT_CATEGORIES.ordinal()] = 62;
            } catch (NoSuchFieldError unused62) {
            }
            try {
                f42145a[EnumC11600A.EDIT_PINS.ordinal()] = 63;
            } catch (NoSuchFieldError unused63) {
            }
            try {
                f42145a[EnumC11600A.PIN_ALBUM.ordinal()] = 64;
            } catch (NoSuchFieldError unused64) {
            }
            try {
                f42145a[EnumC11600A.PIN_ARTIST.ordinal()] = 65;
            } catch (NoSuchFieldError unused65) {
            }
            try {
                f42145a[EnumC11600A.PIN_PLAYLIST.ordinal()] = 66;
            } catch (NoSuchFieldError unused66) {
            }
            try {
                f42145a[EnumC11600A.PIN_SONG.ordinal()] = 67;
            } catch (NoSuchFieldError unused67) {
            }
            try {
                f42145a[EnumC11600A.PIN_VIDEO.ordinal()] = 68;
            } catch (NoSuchFieldError unused68) {
            }
            try {
                f42145a[EnumC11600A.UNPIN_ALBUM.ordinal()] = 69;
            } catch (NoSuchFieldError unused69) {
            }
            try {
                f42145a[EnumC11600A.UNPIN_ARTIST.ordinal()] = 70;
            } catch (NoSuchFieldError unused70) {
            }
            try {
                f42145a[EnumC11600A.UNPIN_PLAYLIST.ordinal()] = 71;
            } catch (NoSuchFieldError unused71) {
            }
            try {
                f42145a[EnumC11600A.UNPIN_SONG.ordinal()] = 72;
            } catch (NoSuchFieldError unused72) {
            }
            try {
                f42145a[EnumC11600A.UNPIN_VIDEO.ordinal()] = 73;
            } catch (NoSuchFieldError unused73) {
            }
            try {
                f42145a[EnumC11600A.SHARE_CONCERT.ordinal()] = 74;
            } catch (NoSuchFieldError unused74) {
            }
            try {
                f42145a[EnumC11600A.GET_TICKETS_CONCERT.ordinal()] = 75;
            } catch (NoSuchFieldError unused75) {
            }
            try {
                f42145a[EnumC11600A.ADD_TO_CALENDAR_CONCERT.ordinal()] = 76;
            } catch (NoSuchFieldError unused76) {
            }
            try {
                f42145a[EnumC11600A.PLAY_ARTIST_STATION_CONCERT.ordinal()] = 77;
            } catch (NoSuchFieldError unused77) {
            }
            try {
                f42145a[EnumC11600A.GO_TO_ARTIST_CONCERT.ordinal()] = 78;
            } catch (NoSuchFieldError unused78) {
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.e$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ BaseContentItem f42146a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ boolean f42147b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ BaseActivity f42148c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C11625J f42149d;

        public b(C11625J c11625j, BaseActivity baseActivity, BaseContentItem baseContentItem, boolean z10) {
            this.f42146a = baseContentItem;
            this.f42147b = z10;
            this.f42148c = baseActivity;
            this.f42149d = c11625j;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            BaseContentItem baseContentItem = this.f42146a;
            baseContentItem.setInLibrary(false);
            boolean z10 = this.f42147b;
            BaseActivity baseActivity = this.f42148c;
            if (z10) {
                EnumC13331b.m16907N(baseActivity, baseContentItem);
            } else {
                EnumC13331b.m16901H(baseActivity, baseContentItem);
            }
            C11721s.m15942d(baseContentItem, this.f42149d);
        }
    }

    public C11663e(ActionSheetDialogFragment actionSheetDialogFragment, ArrayList arrayList, CollectionItemView collectionItemView, CollectionItemView collectionItemView2, InterfaceC8239f interfaceC8239f, C1355a c1355a, boolean z10, C11625J c11625j) {
        BaseActivityFragment baseActivityFragmentMo15792Y0;
        super(actionSheetDialogFragment.getContext(), null);
        this.f42134V = Arrays.asList(EnumC11600A.ADD_TO_LIBRARY, EnumC11600A.DELETE_FROM_LIBRARY, EnumC11600A.REMOVE, EnumC11600A.DOWNLOAD, EnumC11600A.UNDO_FAVORITE_ITEM, EnumC11600A.FAVORITE_ITEM, EnumC11600A.SUGGEST_LESS, EnumC11600A.UNDO_SUGGEST_LESS, EnumC11600A.ADD_TO_PLAYLIST, EnumC11600A.PIN_ARTIST, EnumC11600A.PIN_PLAYLIST, EnumC11600A.PIN_ALBUM, EnumC11600A.PIN_SONG, EnumC11600A.PIN_VIDEO, EnumC11600A.UNPIN_ARTIST, EnumC11600A.UNPIN_PLAYLIST, EnumC11600A.UNPIN_ALBUM, EnumC11600A.UNPIN_SONG, EnumC11600A.UNPIN_VIDEO);
        C0135a c0135a = new C0135a();
        this.f42144f0 = c0135a;
        this.f42132T = actionSheetDialogFragment;
        this.f42133U = arrayList;
        this.f42135W = collectionItemView;
        this.f42136X = collectionItemView2;
        this.f42137Y = c11625j;
        this.f42138Z = interfaceC8239f;
        this.f42898x = c1355a;
        this.f42884H = z10;
        ActivityC19609d owner = (ActivityC19609d) actionSheetDialogFragment.getContext();
        C19981l.m26525g(owner, "owner");
        C9167f0 viewModelStore = owner.getViewModelStore();
        C9165e0.c defaultViewModelProviderFactory = owner.getDefaultViewModelProviderFactory();
        C23411d c23411dM1027c = C0532k.m1027c(defaultViewModelProviderFactory, "factory", viewModelStore, defaultViewModelProviderFactory, owner.getDefaultViewModelCreationExtras());
        InterfaceC23815d interfaceC23815dM27454k = C20883a.m27454k(PlayerLyricsViewModel.class);
        String strMo26514h = interfaceC23815dM27454k.mo26514h();
        if (strMo26514h == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        this.f42140b0 = (PlayerLyricsViewModel) c23411dM1027c.m29701a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strMo26514h), interfaceC23815dM27454k);
        ActivityC19609d owner2 = (ActivityC19609d) actionSheetDialogFragment.getContext();
        C19981l.m26525g(owner2, "owner");
        C9167f0 viewModelStore2 = owner2.getViewModelStore();
        C9165e0.c defaultViewModelProviderFactory2 = owner2.getDefaultViewModelProviderFactory();
        C23411d c23411dM1027c2 = C0532k.m1027c(defaultViewModelProviderFactory2, "factory", viewModelStore2, defaultViewModelProviderFactory2, owner2.getDefaultViewModelCreationExtras());
        InterfaceC23815d interfaceC23815dM27454k2 = C20883a.m27454k(ActivityViewModel.class);
        String strMo26514h2 = interfaceC23815dM27454k2.mo26514h();
        if (strMo26514h2 == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        this.f42141c0 = (ActivityViewModel) c23411dM1027c2.m29701a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strMo26514h2), interfaceC23815dM27454k2);
        ActivityC19609d owner3 = (ActivityC19609d) actionSheetDialogFragment.getContext();
        C19981l.m26525g(owner3, "owner");
        C9167f0 viewModelStore3 = owner3.getViewModelStore();
        C9165e0.c defaultViewModelProviderFactory3 = owner3.getDefaultViewModelProviderFactory();
        C23411d c23411dM1027c3 = C0532k.m1027c(defaultViewModelProviderFactory3, "factory", viewModelStore3, defaultViewModelProviderFactory3, owner3.getDefaultViewModelCreationExtras());
        InterfaceC23815d interfaceC23815dM27454k3 = C20883a.m27454k(ActionSheetDialogViewModel.class);
        String strMo26514h3 = interfaceC23815dM27454k3.mo26514h();
        if (strMo26514h3 == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        this.f42139a0 = (ActionSheetDialogViewModel) c23411dM1027c3.m29701a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strMo26514h3), interfaceC23815dM27454k3);
        if (actionSheetDialogFragment.getContext() instanceof TopNavigationActivity) {
            InterfaceC3945q interfaceC3945qMo15792Y0 = ((TopNavigationActivity) actionSheetDialogFragment.getContext()).mo15792Y0();
            this.f42142d0 = interfaceC3945qMo15792Y0 == null ? new C3930b() : interfaceC3945qMo15792Y0;
        } else if (actionSheetDialogFragment.getContext() instanceof InterfaceC3945q) {
            this.f42142d0 = (InterfaceC3945q) actionSheetDialogFragment.getContext();
        } else {
            this.f42142d0 = new C3930b();
        }
        new C3932d();
        this.f42143e0 = new C19687e();
        if (!(actionSheetDialogFragment.getContext() instanceof TopNavigationActivity) || (baseActivityFragmentMo15792Y0 = ((TopNavigationActivity) actionSheetDialogFragment.getContext()).mo15792Y0()) == null) {
            return;
        }
        baseActivityFragmentMo15792Y0.getLifecycle().mo12769a(new C11843f(baseActivityFragmentMo15792Y0, AbstractC9187u.b.DESTROYED, c0135a));
    }

    /* JADX INFO: renamed from: C0 */
    public static void m15921C0(C11625J c11625j, BaseActivity baseActivity, BaseContentItem baseContentItem, boolean z10) {
        ArrayList<C11378b.d> arrayList = new ArrayList<>(3);
        String string = baseActivity.getString(R.string.delete_confirmation_dialog_message_downloaded_uploaded_song);
        C11378b.e eVar = C11378b.e.VERTICAL;
        arrayList.add(new C11378b.d(baseActivity.getString(R.string.delete_uploaded_song), new b(c11625j, baseActivity, baseContentItem, z10)));
        C11378b.c cVarM3638d = C2282P.m3638d(arrayList, new C11378b.d(baseActivity.getString(R.string.cancel), null));
        cVarM3638d.f41407b = string;
        cVarM3638d.f41408c = arrayList;
        cVarM3638d.f41409d = true;
        if (eVar != null) {
            cVarM3638d.f41411f = eVar;
        }
        baseActivity.mo15647l0(cVarM3638d);
    }

    /* JADX INFO: renamed from: w0 */
    public static void m15922w0(C11663e c11663e, MediaLibrary.EnumC10497b enumC10497b) {
        c11663e.getClass();
        C19412Y.m25747q(enumC10497b);
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        if (mediaLibraryM15114d0 == null) {
            return;
        }
        C10503a c10503a = (C10503a) mediaLibraryM15114d0;
        if (c10503a.f38372h == MediaLibrary.MediaLibraryState.INITIALIZED) {
            c10503a.mo15068I(enumC10497b).m32295j(new C1787a(6), new C11497D0().m15767a());
        }
    }

    /* JADX INFO: renamed from: x0 */
    public static HashMap<String, Object> m15923x0(int i10) {
        HashMap map = new HashMap();
        C3931c.Companion.getClass();
        map.put("kind", C3931c.c.m6024a(i10));
        HashMap<String, Object> map2 = new HashMap<>();
        map2.put("actionDetails", map);
        return map2;
    }

    /* JADX INFO: renamed from: y0 */
    public static ArrayList m15924y0(CollectionItemView collectionItemView) {
        if (collectionItemView == null) {
            return null;
        }
        HashMap map = new HashMap();
        map.put("id", collectionItemView.getId());
        map.put("locationPosition", 0);
        map.put("locationType", "Shelf");
        map.put("name", collectionItemView.getTitle());
        int contentType = collectionItemView.getContentType();
        C3931c.Companion.getClass();
        map.put("kind", C3931c.c.m6024a(contentType));
        ArrayList arrayList = new ArrayList();
        arrayList.add(map);
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0120  */
    /* JADX INFO: renamed from: A0 */
    public final void m15925A0(View view, CollectionItemView collectionItemView, Boolean bool) {
        String currentLyricsId;
        Bundle bundle = new Bundle();
        bundle.putInt("intent_destination_id", R.id.report_concern_fragment);
        DialogHostFragmentKt.m15259b(bundle);
        int contentType = collectionItemView.getContentType();
        if (contentType != 1) {
            if (contentType == 4) {
                bundle.putString(ReportConcernViewModel.BUNDLE_KEY_CONCERN_TYPE, EnumC20133a.CONCERN_TYPE_SHARED_PLAYLIST.toString());
                bundle.putString(ReportConcernViewModel.BUNDLE_KEY_ID, collectionItemView.getId());
            } else if (contentType != 6) {
                if (contentType == 37) {
                    bundle.putString(ReportConcernViewModel.BUNDLE_KEY_CONCERN_TYPE, EnumC20133a.CONCERN_TYPE_PROFILE.toString());
                    bundle.putString(ReportConcernViewModel.BUNDLE_KEY_ID, collectionItemView.getId());
                } else {
                    if (contentType != 55) {
                        throw new IllegalArgumentException("Source item content type not recognized: " + collectionItemView.getContentType());
                    }
                    bundle.putString(ReportConcernViewModel.BUNDLE_KEY_CONCERN_TYPE, EnumC20133a.CONCERN_TYPE_QUERY_CONTEXT.toString());
                    bundle.putSerializable("intent_key_report_a_concern_item", collectionItemView);
                }
            } else if (bool.booleanValue()) {
                bundle.putString(ReportConcernViewModel.BUNDLE_KEY_CONCERN_TYPE, EnumC20133a.CONCERN_TYPE_CREDIT_ARTIST.toString());
                if (collectionItemView instanceof ArtistCollectionItem) {
                    bundle.putString(ReportConcernViewModel.REQUEST_PARAM_CREDITS_SONG_ID, ((ArtistCollectionItem) collectionItemView).getCreditSongId());
                }
                bundle.putString(ReportConcernViewModel.REQUEST_PARAM_CREDITS_ARTIST_ID, collectionItemView.getId());
            }
        } else if (bool.booleanValue()) {
            bundle.putString(ReportConcernViewModel.BUNDLE_KEY_CONCERN_TYPE, EnumC20133a.CONCERN_TYPE_CREDITS.toString());
            bundle.putString(ReportConcernViewModel.REQUEST_PARAM_CREDITS_SONG_ID, collectionItemView.getId());
        } else {
            bundle.putString(ReportConcernViewModel.BUNDLE_KEY_CONCERN_TYPE, EnumC20133a.CONCERN_TYPE_LYRICS.toString());
            bundle.putString(ReportConcernViewModel.BUNDLE_KEY_ID, collectionItemView.getId());
            BaseActivity owner = m16067K();
            if (owner instanceof TopNavigationActivity) {
                BaseActivityFragment owner2 = ((TopNavigationActivity) owner).mo15793Z0();
                if (owner2 instanceof StaticLyricsFragment) {
                    C19981l.m26525g(owner2, "owner");
                    C9167f0 store = owner2.getViewModelStore();
                    C9165e0.c factory = owner2.getDefaultViewModelProviderFactory();
                    AbstractC23015a defaultViewModelCreationExtras = owner2.getDefaultViewModelCreationExtras();
                    C19981l.m26525g(store, "store");
                    C19981l.m26525g(factory, "factory");
                    C23411d c23411dM480b = C0230b.m480b(defaultViewModelCreationExtras, "defaultCreationExtras", store, factory, defaultViewModelCreationExtras);
                    InterfaceC23815d interfaceC23815dM27454k = C20883a.m27454k(StaticLyricsViewModel.class);
                    String strMo26514h = interfaceC23815dM27454k.mo26514h();
                    if (strMo26514h == null) {
                        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
                    }
                    currentLyricsId = ((StaticLyricsViewModel) c23411dM480b.m29701a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strMo26514h), interfaceC23815dM27454k)).getLyricsId();
                } else {
                    currentLyricsId = null;
                }
            } else {
                currentLyricsId = null;
            }
            if (currentLyricsId == null) {
                C19981l.m26525g(owner, "owner");
                C9167f0 viewModelStore = owner.getViewModelStore();
                C9165e0.c defaultViewModelProviderFactory = owner.getDefaultViewModelProviderFactory();
                C23411d c23411dM1027c = C0532k.m1027c(defaultViewModelProviderFactory, "factory", viewModelStore, defaultViewModelProviderFactory, owner.getDefaultViewModelCreationExtras());
                InterfaceC23815d interfaceC23815dM27454k2 = C20883a.m27454k(PlayerLyricsViewModel.class);
                String strMo26514h2 = interfaceC23815dM27454k2.mo26514h();
                if (strMo26514h2 == null) {
                    throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
                }
                currentLyricsId = ((PlayerLyricsViewModel) c23411dM1027c.m29701a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strMo26514h2), interfaceC23815dM27454k2)).getCurrentLyricsId();
            }
            if (currentLyricsId != null) {
                bundle.putString(ReportConcernViewModel.REQUEST_PARAM_LYRICS_VER, currentLyricsId);
            } else {
                collectionItemView.getTitle();
                collectionItemView.getId();
                new Throwable().fillInStackTrace();
            }
        }
        C3671p.m5698o(view, bundle.getInt("intent_destination_id", R.id.destination_none), bundle);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0037  */
    /* JADX INFO: renamed from: B0 */
    public final void m15926B0(Bundle bundle) {
        CollectionItemView collectionItemViewMo32323clone;
        C18715d c18715dM24829d = C18715d.m24829d();
        BaseActivity baseActivityM16067K = m16067K();
        c18715dM24829d.getClass();
        if (!C18715d.m24831f(baseActivityM16067K)) {
            BaseActivity baseActivityM16067K2 = m16067K();
            C11378b.c cVar = new C11378b.c();
            cVar.f41406a = baseActivityM16067K2.getString(R.string.no_internet_dialog_title);
            cVar.f41407b = baseActivityM16067K2.getString(R.string.no_internet_dialog_generic);
            baseActivityM16067K2.mo15647l0(cVar);
            return;
        }
        this.f42140b0.notifyShareLyricsLifetime(PlayerLyricsViewModel.EnumC13895d.LAUNCHING);
        CollectionItemView sourceItem = this.f42135W;
        if (sourceItem instanceof BaseCollectionItemView) {
            collectionItemViewMo32323clone = ((BaseCollectionItemView) sourceItem).mo32323clone();
            if (collectionItemViewMo32323clone instanceof BaseContentItem) {
                ((BaseContentItem) collectionItemViewMo32323clone).artwork = null;
                collectionItemViewMo32323clone.setImageUrl(sourceItem.getImageUrl());
            } else {
                collectionItemViewMo32323clone = sourceItem;
            }
        } else {
            collectionItemViewMo32323clone = sourceItem;
        }
        BaseActivity baseActivityM16067K3 = m16067K();
        m16086k0(baseActivityM16067K3, collectionItemViewMo32323clone, -1, bundle);
        if (!(baseActivityM16067K3 instanceof PlayerActivity) || ((PlayerActivity) baseActivityM16067K3).m15991d1() == null) {
            return;
        }
        C19981l.m26525g(sourceItem, "sourceItem");
        EnumC13331b.m16922u(m16067K(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.SHARE, "ShareLyrics", null, mo2725L(0, collectionItemViewMo32323clone), null, null, EnumC13331b.ACTION_CONTEXT_CONTEXTUAL_ACTION);
    }

    @Override // com.apple.android.music.common.C11931r
    /* JADX INFO: renamed from: D */
    public final C3674s.a mo15927D(int i10, View view, BaseActivity baseActivity, CollectionItemView collectionItemView) {
        C3674s.a aVarMo16064G = mo16064G(baseActivity, i10, collectionItemView, null, view);
        if (collectionItemView.getContentType() == 37) {
            Bundle bundle = aVarMo16064G.f12519a;
            bundle.putString("key_profile_id", collectionItemView.getId());
            bundle.putString("titleOfPage", collectionItemView.getTitle());
        }
        return aVarMo16064G;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003b  */
    /* JADX WARN: Code duplicated, block: B:20:0x0042  */
    /* JADX WARN: Code duplicated, block: B:21:0x004c  */
    /* JADX WARN: Code duplicated, block: B:26:0x0061  */
    @Override // com.apple.android.music.common.C11931r, com.apple.android.music.common.InterfaceC11571R0
    /* JADX INFO: renamed from: b */
    public final void mo15840b(View view, CollectionItemView collectionItemView) {
        CollectionItemView collectionItemView2;
        InterfaceC8239f interfaceC8239f;
        int contentType = collectionItemView.getContentType();
        ActionSheetDialogFragment actionSheetDialogFragment = this.f42132T;
        if (contentType == 1 || contentType == 2) {
            collectionItemView2 = this.f42135W;
            interfaceC8239f = this.f42138Z;
            if (interfaceC8239f != null) {
                C13606L0.m17248w(interfaceC8239f, collectionItemView2, m16067K(), new Pair[0]);
            } else {
                C13606L0.m17246u(collectionItemView2, m16067K(), new Pair[0]);
            }
            if (collectionItemView.getContentType() != 2 || collectionItemView.getContentType() == 14) {
                m16067K();
                C11931r.m16058h0(collectionItemView);
            }
        } else if (contentType == 3 || contentType == 4 || contentType == 5) {
            C13606L0.m17242q(this.f42898x, m16067K(), collectionItemView);
            if (actionSheetDialogFragment.getActivity() != null) {
                ((BaseActivity) actionSheetDialogFragment.getActivity()).m15969O0();
            }
        } else if (contentType == 14 || contentType == 42) {
            collectionItemView2 = this.f42135W;
            interfaceC8239f = this.f42138Z;
            if (interfaceC8239f != null) {
                C13606L0.m17248w(interfaceC8239f, collectionItemView2, m16067K(), new Pair[0]);
            } else {
                C13606L0.m17246u(collectionItemView2, m16067K(), new Pair[0]);
            }
            if (collectionItemView.getContentType() != 2) {
                m16067K();
                C11931r.m16058h0(collectionItemView);
            } else {
                m16067K();
                C11931r.m16058h0(collectionItemView);
            }
        } else {
            m16079c0(collectionItemView, view, null);
        }
        if (actionSheetDialogFragment != null) {
            ExtensionsKt.m19317w(actionSheetDialogFragment);
        }
    }

    @Override // com.apple.android.music.common.C11931r, com.apple.android.music.common.InterfaceC11571R0
    /* JADX INFO: renamed from: s */
    public final boolean mo15846s(int i10, View view, CollectionItemView collectionItemView) {
        return false;
    }

    @Override // com.apple.android.music.common.C11931r, com.apple.android.music.common.InterfaceC11571R0
    /* JADX INFO: renamed from: x */
    public final void mo2734x(View view, CollectionItemView collectionItemView) {
        int i10;
        BaseContentItem baseContentItemM488i = C0236h.m488i(collectionItemView);
        if (baseContentItemM488i == null) {
            mo2737z(0, view, collectionItemView);
            return;
        }
        if (!C11931r.m16055R(m16067K(), baseContentItemM488i)) {
            C11931r.m16054P(m16067K());
            if (baseContentItemM488i.getContentType() == 6) {
                i10 = R.id.artist_fragment;
            } else if (baseContentItemM488i.getContentType() == 11 || baseContentItemM488i.getContentType() == 12) {
                i10 = R.id.curator_label_fragment;
            } else {
                i10 = baseContentItemM488i.getContentType() == 37 ? R.id.action_social_profile : R.id.destination_none;
            }
            if (i10 != R.id.destination_none) {
                C11931r.m16057V(view, mo15927D(i10, view, m16067K(), baseContentItemM488i));
            }
        }
        ActionSheetDialogFragment actionSheetDialogFragment = this.f42132T;
        if (actionSheetDialogFragment != null) {
            ExtensionsKt.m19317w(actionSheetDialogFragment);
        }
    }

    @Override // com.apple.android.music.common.C11931r, com.apple.android.music.common.InterfaceC11571R0
    /* JADX INFO: renamed from: z */
    public final void mo2737z(int i10, View view, CollectionItemView collectionItemView) {
        ActionSheetDialogFragment actionSheetDialogFragment;
        Ticket[] tickets;
        MediaEntity mediaEntityM1173i;
        MediaEntity mediaEntityM1173i2;
        String id2;
        Bundle bundle;
        int i11;
        Ticket[] tickets2;
        String str;
        String title;
        ActionSheetDialogFragment actionSheetDialogFragment2 = this.f42132T;
        CollectionItemView collectionItemView2 = this.f42135W;
        if (i10 != 0 || collectionItemView2.getContentType() == 55 || collectionItemView2.getContentType() == 56 || collectionItemView2.getContentType() == 57 || collectionItemView2.getContentType() == 58) {
            int contentType = collectionItemView2.getContentType();
            ArrayList arrayList = this.f42133U;
            InterfaceC11611C interfaceC11611C = (contentType == 55 || collectionItemView2.getContentType() == 56 || collectionItemView2.getContentType() == 57 || collectionItemView2.getContentType() == 58) ? (InterfaceC11611C) arrayList.get(i10) : (InterfaceC11611C) arrayList.get(i10 - 1);
            if (this.f42134V.contains(interfaceC11611C)) {
                if (!(C10503a.m15114d0() == null ? false : ((C10503a) C10503a.m15114d0()).isReady())) {
                    C11931r.m16059u0(actionSheetDialogFragment2 != null ? actionSheetDialogFragment2.getActivity() : m16067K());
                    return;
                }
            }
            if ((collectionItemView instanceof CommonHeaderCollectionItem) && !((CommonHeaderCollectionItem) collectionItemView).isEnabled()) {
                return;
            }
            boolean z10 = interfaceC11611C instanceof EnumC11600A;
            InterfaceC3945q metricProvider = this.f42142d0;
            if (z10) {
                EnumC11600A enumC11600A = (EnumC11600A) interfaceC11611C;
                int i12 = a.f42145a[enumC11600A.ordinal()];
                C11625J c11625j = this.f42137Y;
                actionSheetDialogFragment = actionSheetDialogFragment2;
                CollectionItemView collectionItemView3 = this.f42136X;
                switch (i12) {
                    case 1:
                        C18715d c18715dM24829d = C18715d.m24829d();
                        BaseActivity baseActivityM16067K = m16067K();
                        c18715dM24829d.getClass();
                        if (!C18715d.m24831f(baseActivityM16067K)) {
                            if (actionSheetDialogFragment != null) {
                                ExtensionsKt.m19317w(actionSheetDialogFragment);
                            }
                            C18715d c18715dM24829d2 = C18715d.m24829d();
                            BaseActivity baseActivityM16067K2 = m16067K();
                            c18715dM24829d2.getClass();
                            C18715d.m24834i(baseActivityM16067K2);
                        } else if (collectionItemView2 instanceof BaseContentItem) {
                            BaseActivity baseActivityM16067K3 = m16067K();
                            EnumC13331b enumC13331b = EnumC13331b.INSTANCE;
                            EnumC13331b.m16921t(baseActivityM16067K3, ClickEvent.ClickTargetType.menuItem, ClickEvent.ClickActionType.ADD, ClickEvent.ClickActionDetail.ADD_TO_LIBRARY.getDetailName(), null, null, null);
                            C1369o.m2304a((BaseContentItem) collectionItemView2, m16067K());
                        }
                        break;
                    case 2:
                        C19388L0 c19388l0 = C19388L0.f62081a;
                        C19374E0 c19374e0M25696a = C19388L0.m25696a();
                        Boolean bool = Boolean.FALSE;
                        AbstractC4310e.a<Boolean> aVar = C19388L0.f62092l;
                        boolean zBooleanValue = ((Boolean) c19374e0M25696a.m25679d(aVar, bool)).booleanValue();
                        boolean zM25739g = C19412Y.m25739g();
                        if (!zBooleanValue && zM25739g) {
                            ArrayList<C11378b.d> arrayList2 = new ArrayList<>();
                            arrayList2.add(new C11378b.d(m16067K().getString(R.string.atpwatl_dialog_button_positive), new ViewOnClickListenerC11664f(this, view)));
                            C11378b.c cVarM3638d = C2282P.m3638d(arrayList2, new C11378b.d(m16067K().getString(R.string.atpwatl_dialog_button_negative), new ViewOnClickListenerC11665g(this, view)));
                            cVarM3638d.f41406a = m16067K().getString(R.string.atpwatl_dialog_title);
                            cVarM3638d.f41407b = m16067K().getString(R.string.atpwatl_dialog_message);
                            cVarM3638d.f41408c = arrayList2;
                            cVarM3638d.f41410e = new DialogInterfaceOnDismissListenerC11666h(this);
                            C11378b.m15723e1(cVarM3638d).show(m16067K().m12337M(), "b");
                            C19388L0.m25696a().m25683h(aVar, Boolean.TRUE);
                        } else if (zBooleanValue) {
                            m15928z0(view);
                            C11931r.m16054P(m16067K());
                        }
                        break;
                    case 3:
                        C13606L0.m17239n(m16067K(), collectionItemView2);
                        if (actionSheetDialogFragment.getActivity() instanceof BaseActivity) {
                            ((BaseActivity) actionSheetDialogFragment.getActivity()).m15969O0();
                        }
                        break;
                    case 4:
                    case 5:
                    case 6:
                        if (m16067K() != null && (collectionItemView2 instanceof BaseContentItem)) {
                            if (collectionItemView2.isDownloaded() && MediaTransferService.f50588f == MediaTransferService.EnumC14813b.ONGOING) {
                                BaseActivity baseActivityM16067K4 = m16067K();
                                C11378b.c cVar = new C11378b.c();
                                cVar.f41406a = m16067K().getResources().getString(R.string.move_offline_assets_while_removing_alert_title);
                                cVar.f41407b = MediaTransferService.f50587e == EnumC12368g.SDCARD ? m16067K().getResources().getString(R.string.move_offline_assets_to_sdcard_while_removing_alert_message) : m16067K().getResources().getString(R.string.move_offline_assets_to_device_while_removing_alert_message);
                                baseActivityM16067K4.mo15647l0(cVar);
                            } else if (!collectionItemView2.isInLibrary()) {
                                C1369o.m2329z((BaseContentItem) collectionItemView2, this.f42884H);
                            } else {
                                C11721s.m15943e(m16067K(), (BaseContentItem) collectionItemView2, this.f42884H, this.f42137Y, false, enumC11600A == EnumC11600A.DELETE_FROM_LIBRARY);
                            }
                        }
                        break;
                    case 7:
                        if (m16067K() != null && (collectionItemView2 instanceof BaseContentItem)) {
                            if (collectionItemView2.isDownloaded() && MediaTransferService.f50588f == MediaTransferService.EnumC14813b.ONGOING) {
                                BaseActivity baseActivityM16067K5 = m16067K();
                                C11378b.c cVar2 = new C11378b.c();
                                cVar2.f41406a = m16067K().getResources().getString(R.string.move_offline_assets_while_removing_alert_title);
                                cVar2.f41407b = MediaTransferService.f50587e == EnumC12368g.SDCARD ? m16067K().getResources().getString(R.string.move_offline_assets_to_sdcard_while_removing_alert_message) : m16067K().getResources().getString(R.string.move_offline_assets_to_device_while_removing_alert_message);
                                baseActivityM16067K5.mo15647l0(cVar2);
                            } else if (c11625j != null) {
                                long j10 = c11625j.f41987b;
                                if (j10 != -1) {
                                    BaseContentItem baseContentItem = (BaseContentItem) collectionItemView2;
                                    if (C1369o.m2322s(baseContentItem)) {
                                        C0832i c0832i = new C0832i(c11625j.f41986a, j10, baseContentItem);
                                        c0832i.f2836f = c11625j.f41990e;
                                        c0832i.mo1470d();
                                    }
                                }
                            }
                        }
                        break;
                    case 8:
                        if (collectionItemView2 instanceof BaseContentItem) {
                            EnumC13331b.m16927z(m16067K(), collectionItemView2, EnumC13331b.ACTION_CONTEXT_CONTEXTUAL_ACTION);
                            BaseActivity context = m16067K();
                            C12357a c12357a = C12357a.f44236a;
                            C19981l.m26525g(context, "context");
                            C12357a.m16308d(context, (BaseContentItem) collectionItemView2, false, 28);
                        }
                        break;
                    case 9:
                        BaseActivity baseActivityM16067K6 = m16067K();
                        EnumC13331b enumC13331b2 = EnumC13331b.INSTANCE;
                        HashMap map = new HashMap();
                        int contentType2 = collectionItemView2.getContentType();
                        C3931c.Companion.getClass();
                        map.put("kind", C3931c.c.m6024a(contentType2));
                        EnumC13331b.m16922u(baseActivityM16067K6, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.SELECT, collectionItemView2.getId(), null, null, map, null, EnumC13331b.ACTION_CONTEXT_CONTEXTUAL_ACTION);
                        C13606L0.m17227b(this.f42898x, m16067K(), collectionItemView2);
                        break;
                    case 10:
                        if (c11625j == null || (id2 = c11625j.f41991f) == null) {
                            id2 = null;
                        }
                        BaseActivity baseActivityM16067K7 = m16067K();
                        EnumC13331b enumC13331b3 = EnumC13331b.INSTANCE;
                        HashMap map2 = new HashMap();
                        int contentType3 = collectionItemView2.getContentType();
                        C3931c.Companion.getClass();
                        map2.put("kind", C3931c.c.m6024a(contentType3));
                        if (id2 == null) {
                            id2 = collectionItemView2.getId();
                        }
                        EnumC13331b.m16922u(baseActivityM16067K7, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.ADD, id2, null, null, map2, null, EnumC13331b.ACTION_CONTEXT_CONTEXTUAL_ACTION);
                        BaseActivity context2 = m16067K();
                        C1355a c1355a = this.f42898x;
                        C13606L0 c13606l0 = C13606L0.f47246a;
                        C19981l.m26525g(context2, "context");
                        C13606L0.m17208C(collectionItemView2, context2, c1355a, 2, null);
                        break;
                    case 11:
                    case 12:
                    case 13:
                        m15925A0(view, collectionItemView2, Boolean.FALSE);
                        EnumC13331b.m16922u(m16067K(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.REPORTCONCERNS, collectionItemView2.getId(), null, null, null, metricProvider.getMetricPageContext(), EnumC13331b.ACTION_CONTEXT_CONTEXTUAL_ACTION);
                        break;
                    case 14:
                    case 15:
                        m15925A0(view, collectionItemView2, Boolean.TRUE);
                        EnumC13331b.m16922u(m16067K(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.REPORTCONCERNS, collectionItemView2.getId(), null, null, null, metricProvider.getMetricPageContext(), EnumC13331b.ACTION_CONTEXT_CONTEXTUAL_ACTION);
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
                        m16085j0(m16067K(), collectionItemView2, collectionItemView.getTitle(), null);
                        break;
                    case 30:
                        if (collectionItemView2.getContentType() == 9) {
                            m16085j0(m16067K(), collectionItemView2, collectionItemView.getTitle(), null);
                        } else if (collectionItemView3 != null && collectionItemView3.getContentType() == 9) {
                            m16085j0(m16067K(), collectionItemView3, collectionItemView.getTitle(), null);
                        }
                        break;
                    case 31:
                        Serializable serializable = c11625j.f41993h;
                        if (serializable != null) {
                            Bundle bundle2 = new Bundle();
                            bundle2.putInt("intent_destination_id", R.id.live_station_schedule_fragment);
                            bundle2.putSerializable("key_multiply_radio_upcoming_shows", serializable);
                            bundle2.putString("key_multiply_radio_station_id", collectionItemView2.getId());
                            bundle2.putString("titleOfPage", collectionItemView2.getTitle());
                            bundle2.putString("key_id", collectionItemView2.getId());
                            C3671p.m5698o(view, bundle2.getInt("intent_destination_id", R.id.destination_none), bundle2);
                            HashMap map3 = new HashMap();
                            map3.put(Relationship.STATION_RELATIONSHIP_KEY, collectionItemView2.getId());
                            EnumC13331b.m16921t(m16067K(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.NAVIGATE, "fullSchedule", collectionItemView2.getUrl(), mo2725L(i10, collectionItemView), map3);
                        }
                        break;
                    case 32:
                        String classicalUrl = collectionItemView2 instanceof AlbumCollectionItem ? ((AlbumCollectionItem) collectionItemView2).getClassicalUrl() : collectionItemView2 instanceof ArtistCollectionItem ? ((ArtistCollectionItem) collectionItemView2).getClassicalUrl() : null;
                        BaseActivity baseActivityM16067K8 = m16067K();
                        if (classicalUrl != null && baseActivityM16067K8 != null) {
                            this.f42143e0.mo26272e(baseActivityM16067K8, classicalUrl, EnumC19685c.CONTEXTUAL_MENU_ITEM);
                        }
                        break;
                    case 33:
                        bundle = new Bundle();
                        bundle.putBoolean("BUNDLE_LYRICS_LOAD_REQUESTED", true);
                        m15926B0(bundle);
                        break;
                    case 34:
                        bundle = null;
                        m15926B0(bundle);
                        break;
                    case 35:
                    case 36:
                        C19441i0.m25801m(true);
                        if (!C19441i0.m25794f()) {
                            C19441i0.m25800l();
                        }
                        break;
                    case 37:
                    case 38:
                        C19441i0.m25801m(false);
                        if (!C19441i0.m25794f()) {
                            C19441i0.m25800l();
                        }
                        break;
                    case 39:
                        C19441i0.m25802n(true);
                        if (!C19441i0.m25794f()) {
                            C19441i0.m25800l();
                        }
                        break;
                    case 40:
                        C19441i0.m25802n(false);
                        if (!C19441i0.m25794f()) {
                            C19441i0.m25800l();
                        }
                        break;
                    case 41:
                        BaseActivity baseActivityM16067K9 = m16067K();
                        BaseContentItem baseContentItem2 = (BaseContentItem) collectionItemView2;
                        ArrayList<C11378b.d> arrayList3 = new ArrayList<>(3);
                        C11378b.e eVar = C11378b.e.HORIZONTAL;
                        String string = baseActivityM16067K9.getString(R.string.block_user_dialog_title, baseContentItem2.getTitle());
                        String string2 = baseActivityM16067K9.getString(R.string.block_user_dialog_text);
                        arrayList3.add(new C11378b.d(baseActivityM16067K9.getString(R.string.cancel), null));
                        C11378b.d dVar = new C11378b.d(baseActivityM16067K9.getString(R.string.block_user), new ViewOnClickListenerC11670l(this, baseContentItem2, i10));
                        dVar.f41414c = Integer.valueOf(baseActivityM16067K9.getColor(R.color.destructive_action_text_color));
                        C11378b.c cVarM3638d2 = C2282P.m3638d(arrayList3, dVar);
                        cVarM3638d2.f41406a = string;
                        cVarM3638d2.f41407b = string2;
                        cVarM3638d2.f41408c = arrayList3;
                        cVarM3638d2.f41409d = true;
                        if (eVar != null) {
                            cVarM3638d2.f41411f = eVar;
                        }
                        baseActivityM16067K9.mo15647l0(cVarM3638d2);
                        break;
                    case 42:
                        mo15848y(i10, view, collectionItemView2);
                        break;
                    case 43:
                        mo15848y(i10, view, collectionItemView2);
                        break;
                    case 44:
                        mo15848y(i10, view, collectionItemView2);
                        break;
                    case 45:
                        BaseActivity baseActivityM16067K10 = m16067K();
                        BaseContentItem baseContentItem3 = (BaseContentItem) collectionItemView2;
                        ArrayList<C11378b.d> arrayList4 = new ArrayList<>(3);
                        C11378b.e eVar2 = C11378b.e.VERTICAL;
                        String string3 = baseActivityM16067K10.getString(R.string.remove_user_dialog_title, baseContentItem3.getTitle());
                        String string4 = baseActivityM16067K10.getString(R.string.remove_user_dialog_text);
                        arrayList4.add(new C11378b.d(baseActivityM16067K10.getString(R.string.action_remove_follower), new ViewOnClickListenerC11715m(this, baseContentItem3)));
                        arrayList4.add(new C11378b.d(baseActivityM16067K10.getString(R.string.action_block_follower), new ViewOnClickListenerC11716n(this, baseContentItem3)));
                        C11378b.c cVarM3638d3 = C2282P.m3638d(arrayList4, new C11378b.d(baseActivityM16067K10.getString(R.string.cancel), null));
                        cVarM3638d3.f41406a = string3;
                        cVarM3638d3.f41407b = string4;
                        cVarM3638d3.f41408c = arrayList4;
                        cVarM3638d3.f41409d = true;
                        if (eVar2 != null) {
                            cVarM3638d3.f41411f = eVar2;
                        }
                        baseActivityM16067K10.mo15647l0(cVarM3638d3);
                        break;
                    case 46:
                        mo15848y(i10, view, collectionItemView2);
                        break;
                    case 47:
                        mo15848y(i10, view, collectionItemView2);
                        break;
                    case 48:
                        C7754c.b bVar = C7754c.b.hide;
                        m16067K();
                        m16091t0(collectionItemView2, bVar, i10);
                        break;
                    case 49:
                        C7754c.b bVar2 = C7754c.b.unhide;
                        m16067K();
                        m16091t0(collectionItemView2, bVar2, i10);
                        break;
                    case 50:
                        Bundle bundle3 = new Bundle();
                        if (m16067K().getResources().getBoolean(R.bool.isNewUIForNewPlaylistsOnly) || !(!collectionItemView2.isEditable() || collectionItemView2.isSmartGenius() || collectionItemView2.isSmart())) {
                            i11 = 1;
                            ExtensionsKt.m19305k(bundle3, EnumC15594w0.EXISTING_PLAYLIST);
                        } else {
                            ExtensionsKt.m19305k(bundle3, EnumC15594w0.COVER_ONLY);
                            i11 = 1;
                            bundle3.putBoolean("intent_key_edit_title", true);
                        }
                        DialogHostFragmentKt.m15259b(bundle3);
                        bundle3.putSerializable("intent_key_edit_playlist_item", collectionItemView2);
                        bundle3.putInt("launchMode", i11);
                        bundle3.putLong("intent_key_edit_playlist_item_id", collectionItemView2.getPersistentId());
                        bundle3.putSerializable("intent_key_edit_playlist_item", collectionItemView2);
                        if (collectionItemView2 instanceof Playlist) {
                            bundle3.putBoolean("intent_key_is_editing_collaboration_playlist", ((Playlist) collectionItemView2).isCollaborative());
                        }
                        bundle3.putStringArray("artworks_url", collectionItemView2.getImageUrls());
                        bundle3.putString("artwork_url", collectionItemView2.getImageUrl());
                        bundle3.putBoolean("intent_key_add_item_to_playlist_in_mode", this.f42884H);
                        C3671p.m5698o(view, bundle3.getInt("intent_destination_id", R.id.destination_none), bundle3);
                        break;
                    case 51:
                        MediaEntity mediaEntityM1173i3 = C0589e.m1173i(collectionItemView2);
                        C11628M c11628m = new C11628M();
                        Bundle bundle4 = new Bundle();
                        bundle4.putSerializable("mediaentity_container", mediaEntityM1173i3);
                        c11628m.setArguments(bundle4);
                        c11628m.show(m16066I().m12337M(), C11628M.class.getSimpleName());
                        break;
                    case 52:
                        try {
                            collectionItemView2.getTitle();
                            collectionItemView2.getContentType();
                            collectionItemView3.getTitle();
                            collectionItemView3.getContentType();
                            mediaEntityM1173i = C0589e.m1173i(collectionItemView2);
                            try {
                                mediaEntityM1173i2 = C0589e.m1173i(collectionItemView3);
                            } catch (Exception unused) {
                                mediaEntityM1173i2 = null;
                            }
                        } catch (Exception unused2) {
                            mediaEntityM1173i = null;
                        }
                        C11662d0 c11662d0 = new C11662d0();
                        Bundle bundle5 = new Bundle();
                        bundle5.putSerializable("mediaentity_item", mediaEntityM1173i);
                        bundle5.putSerializable("mediaentity_container", mediaEntityM1173i2);
                        c11662d0.setArguments(bundle5);
                        c11662d0.show(m16066I().m12337M(), "SleepTimerSheet");
                        EnumC13331b.m16922u(m16067K(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.SLEEPTIMER, collectionItemView2.getId(), null, null, null, metricProvider.getMetricPageContext(), EnumC13331b.ACTION_CONTEXT_CONTEXTUAL_ACTION);
                        break;
                    case 53:
                        EnumC13331b.m16894A(m16067K(), C0589e.m1173i(collectionItemView2), EnumC13331b.ACTION_CONTEXT_CONTEXTUAL_ACTION);
                        C1369o.m2325v((BaseContentItem) collectionItemView2, MediaLibrary.EnumC10501f.m15109a(2), 2, true);
                        break;
                    case 54:
                        C1369o.m2325v((BaseContentItem) collectionItemView2, MediaLibrary.EnumC10501f.m15109a(3), 3, true);
                        break;
                    case 55:
                        C1369o.m2325v((BaseContentItem) collectionItemView2, MediaLibrary.EnumC10501f.m15109a(1), 1, false);
                        break;
                    case 56:
                        EnumC13331b.m16912S(m16067K(), C0589e.m1173i(collectionItemView2), EnumC13331b.ACTION_CONTEXT_CONTEXTUAL_ACTION);
                        C1369o.m2325v((BaseContentItem) collectionItemView2, MediaLibrary.EnumC10501f.m15109a(1), 1, true);
                        break;
                    case 57:
                        Bundle bundleM2287b = C1360f.m2287b(R.id.song_credits_fragment, "intent_destination_id");
                        bundleM2287b.putString("adamId", collectionItemView2 instanceof PlaybackItem ? ((PlaybackItem) collectionItemView2).getSubscriptionStoreId() : collectionItemView2.getId());
                        C3671p.m5698o(view, bundleM2287b.getInt("intent_destination_id", R.id.destination_none), bundleM2287b);
                        EnumC13331b.m16922u(m16067K(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.CREDITS, collectionItemView2.getId(), null, null, null, metricProvider.getMetricPageContext(), EnumC13331b.ACTION_CONTEXT_CONTEXTUAL_ACTION);
                        C11931r.m16054P(m16067K());
                        break;
                    case 58:
                        m16077a0(collectionItemView2, view, i10, null);
                        break;
                    case 59:
                    case 60:
                        Bundle bundle6 = new Bundle();
                        bundle6.putLong("medialibrary_pid", collectionItemView.getPersistentId());
                        ActivityViewModel activityViewModel = this.f42141c0;
                        if (activityViewModel != null) {
                            activityViewModel.notifyEvent(80, bundle6);
                        }
                        break;
                    case 61:
                        m15925A0(view, collectionItemView2, Boolean.FALSE);
                        break;
                    case 62:
                        C4594f.m6896a(new C4593e(EnumC15620g.LIBRARY_EDIT_CATEGORIES));
                        break;
                    case 63:
                        C4594f.m6896a(new C4593e(EnumC15620g.LIBRARY_EDIT_PINS));
                        EnumC13331b.m16922u(m16067K(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.EDIT_PINS, "EditLibraryPins", null, null, null, metricProvider.getMetricPageContext(), EnumC13331b.ACTION_CONTEXT_CONTEXTUAL_ACTION);
                        break;
                    case 64:
                    case 65:
                    case 66:
                    case 67:
                    case 68:
                        this.f42139a0.setPinLibraryItemStatus(m16067K(), (BaseContentItem) collectionItemView2, 3, 1, new C11667i(this));
                        EnumC13331b.m16922u(m16067K(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.PIN, collectionItemView2.getId(), null, m15924y0(collectionItemView2), m15923x0(collectionItemView2.getContentType()), metricProvider.getMetricPageContext(), EnumC13331b.ACTION_CONTEXT_CONTEXTUAL_ACTION);
                        break;
                    case 69:
                    case 70:
                    case 71:
                    case 72:
                    case 73:
                        this.f42139a0.setPinLibraryItemStatus(m16067K(), (BaseContentItem) collectionItemView2, 0, 3, null);
                        EnumC13331b.m16922u(m16067K(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.UNPIN, collectionItemView2.getId(), null, m15924y0(collectionItemView2), m15923x0(collectionItemView2.getContentType()), metricProvider.getMetricPageContext(), EnumC13331b.ACTION_CONTEXT_CONTEXTUAL_ACTION);
                        break;
                    case 74:
                        if (collectionItemView2 instanceof Concert) {
                            Concert concert = (Concert) collectionItemView2;
                            if (concert.getShareUrl() != null) {
                                C11499E0 c11499e0 = C11499E0.f41622a;
                                BaseActivity baseActivityM16067K11 = m16067K();
                                String shareUrl = concert.getShareUrl();
                                String id3 = concert.getId();
                                c11499e0.getClass();
                                C11499E0.m15771b(baseActivityM16067K11, shareUrl, id3);
                                EnumC13331b.m16922u(m16067K(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.SHARE, concert.getArtistId(), null, null, null, metricProvider.getMetricPageContext(), EnumC13331b.ACTION_CONTEXT_CONTEXTUAL_ACTION);
                            }
                        }
                        break;
                    case 75:
                        if ((collectionItemView2 instanceof Concert) && (tickets2 = ((Concert) collectionItemView2).getTickets()) != null && tickets2.length != 0) {
                            if (tickets2.length <= 1) {
                                String url = tickets2[0].getUrl();
                                if (url != null) {
                                    C19360w c19360w = C19360w.f61923a;
                                    BaseActivity context3 = m16067K();
                                    c19360w.getClass();
                                    C19981l.m26525g(context3, "context");
                                    context3.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(url)));
                                    EnumC13331b.m16922u(m16067K(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.NAVIGATE, tickets2[0].getVendor(), url, null, null, metricProvider.getMetricPageContext(), EnumC13331b.ACTION_CONTEXT_CONTEXTUAL_ACTION);
                                }
                            } else {
                                m16090s0(m16067K(), new C11668j(m16067K().getString(R.string.concert_get_tickets)), this.f42135W, i10, null);
                                BaseActivity provider = m16067K();
                                ClickEvent.ClickTargetType targetType = ClickEvent.ClickTargetType.button;
                                ClickEvent.ClickActionType actionType = ClickEvent.ClickActionType.ACTION_SHEET;
                                C19981l.m26525g(provider, "provider");
                                C19981l.m26525g(targetType, "targetType");
                                C19981l.m26525g(actionType, "actionType");
                                C13332c.m16937h(provider, targetType, actionType, "GetTickets", null, null, null, null, null, null, 1008);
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
                                    C19360w c19360w2 = C19360w.f61923a;
                                    BaseActivity baseActivityM16067K12 = m16067K();
                                    LocalDateTime startDateTime = concert2.getStartDateTime();
                                    LocalDateTime endDateTime = concert2.getEndDateTime();
                                    ZoneId zoneId = concert2.getZoneId();
                                    String venueName = concert2.getVenueName();
                                    c19360w2.getClass();
                                    C19360w.m25661a(baseActivityM16067K12, str, startDateTime, endDateTime, zoneId, venueName);
                                    EnumC13331b.m16922u(m16067K(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.NAVIGATE, "AddToCalendar", null, null, null, metricProvider.getMetricPageContext(), EnumC13331b.ACTION_CONTEXT_CONTEXTUAL_ACTION);
                                } else {
                                    title = concert2.getTitle();
                                }
                                str = title;
                                C19360w c19360w3 = C19360w.f61923a;
                                BaseActivity baseActivityM16067K13 = m16067K();
                                LocalDateTime startDateTime2 = concert2.getStartDateTime();
                                LocalDateTime endDateTime2 = concert2.getEndDateTime();
                                ZoneId zoneId2 = concert2.getZoneId();
                                String venueName2 = concert2.getVenueName();
                                c19360w3.getClass();
                                C19360w.m25661a(baseActivityM16067K13, str, startDateTime2, endDateTime2, zoneId2, venueName2);
                                EnumC13331b.m16922u(m16067K(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.NAVIGATE, "AddToCalendar", null, null, null, metricProvider.getMetricPageContext(), EnumC13331b.ACTION_CONTEXT_CONTEXTUAL_ACTION);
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
                                    C19360w.f61923a.getClass();
                                    C19981l.m26525g(metricProvider, "metricProvider");
                                    AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                                    Context contextM15193a = AppleMusicApplication.C10541a.m15193a();
                                    C6877d c6877d = C19360w.f61924b;
                                    C7858c c7858c = C4087Y.f13770a;
                                    C4101g.m6221c(c6877d, ExecutorC7857b.f26834b, null, new C19359v(artistId, contextM15193a, metricProvider, null), 2);
                                }
                            } else {
                                BaseActivity context4 = m16067K();
                                C13606L0 c13606l1 = C13606L0.f47246a;
                                C19981l.m26525g(context4, "context");
                                C13606L0.m17212G(context4, artistStation, false);
                                ClickEvent.ClickTargetType clickTargetType = ClickEvent.ClickTargetType.button;
                                ClickEvent.ClickActionType clickActionType = ClickEvent.ClickActionType.PLAY;
                                String id4 = artistStation.getId();
                                int contentType4 = artistStation.getContentType();
                                HashMap map4 = new HashMap();
                                C3931c.Companion.getClass();
                                map4.put("kind", C3931c.c.m6024a(contentType4));
                                HashMap map5 = new HashMap();
                                map5.put("actionDetails", map4);
                                C13332c.m16936g(this.f42142d0, clickTargetType, clickActionType, id4, null, null, map5, null, EnumC13331b.ACTION_CONTEXT_CONTEXTUAL_ACTION, C2446B.m3848b(Event.PAGE_DATA_SET_ID, artistStation.getRecommendationId()));
                            }
                        }
                        break;
                    case 78:
                        if (collectionItemView2 instanceof Concert) {
                            CollectionItemView artist = ((Concert) collectionItemView2).getArtist();
                            view.setTag(R.id.metrics_target_type, ClickEvent.ClickTargetType.button);
                            view.setTag(R.id.metrics_action_context, EnumC13331b.ACTION_CONTEXT_CONTEXTUAL_ACTION);
                            m16077a0(artist, view, i10, null);
                        }
                        break;
                }
            } else {
                actionSheetDialogFragment = actionSheetDialogFragment2;
                if (interfaceC11611C instanceof C11612D) {
                    C11612D c11612d = (C11612D) interfaceC11611C;
                    CollectionItemView collectionItemView4 = c11612d.f41962a;
                    Ticket ticket = (!(collectionItemView4 instanceof Concert) || (tickets = ((Concert) collectionItemView4).getTickets()) == null) ? null : (Ticket) C10075n.m14363W(c11612d.f41963b, tickets);
                    if (ticket != null && ticket.getUrl() != null) {
                        C19360w c19360w4 = C19360w.f61923a;
                        BaseActivity context5 = m16067K();
                        String url2 = ticket.getUrl();
                        c19360w4.getClass();
                        C19981l.m26525g(context5, "context");
                        C19981l.m26525g(url2, "url");
                        context5.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(url2)));
                        EnumC13331b.m16922u(m16067K(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.NAVIGATE, ticket.getVendor(), ticket.getUrl(), null, null, metricProvider.getMetricPageContext(), EnumC13331b.ACTION_CONTEXT_CONTEXTUAL_ACTION);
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
                m16077a0(albumCollectionItem, view, i10, null);
            } else if (collectionItemView.getContentType() == 33 && collectionItemView.getUrl() == null) {
                m16084g0(collectionItemView, m16067K(), false, view);
            } else if (collectionItemView.getContentType() == 26 && collectionItemView.getUrl() == null) {
                m16083f0((BaseShow) collectionItemView, m16067K(), view);
            } else if (collectionItemView.getContentType() != 2 && collectionItemView.getContentType() != 14) {
                m16077a0(collectionItemView, view, i10, null);
            } else if (collectionItemView.getCollectionId() != null && !collectionItemView.getCollectionId().equals("0")) {
                Bundle bundle7 = new Bundle();
                bundle7.putInt("intent_destination_id", (this.f42888b == null || !DialogHostFragmentKt.m15261d(view)) ? R.id.action_album_compose : R.id.action_album_legacy);
                bundle7.putString("adamId", collectionItemView.getCollectionId());
                C3671p.m5698o(view, bundle7.getInt("intent_destination_id", R.id.destination_none), bundle7);
            }
            actionSheetDialogFragment = actionSheetDialogFragment2;
        }
        if (actionSheetDialogFragment != null) {
            ExtensionsKt.m19317w(actionSheetDialogFragment);
        }
    }

    /* JADX INFO: renamed from: z0 */
    public final void m15928z0(View view) {
        if (!C1369o.m2323t()) {
            ActionSheetDialogFragment actionSheetDialogFragment = this.f42132T;
            C11931r.m16059u0(actionSheetDialogFragment != null ? actionSheetDialogFragment.getActivity() : m16067K());
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putInt("intent_destination_id", R.id.action_select_playlist);
        DialogHostFragmentKt.m15259b(bundle);
        bundle.putInt("intent_key_library_detail_pagetype_position", LibrarySections.PLAYLISTS.getPosition());
        CollectionItemView collectionItemView = this.f42135W;
        bundle.putSerializable("intent_key_add_item_to_playlist", collectionItemView);
        bundle.putInt("startEnterTransition", R.anim.activity_slide_up);
        bundle.putInt("startExitTransition", R.anim.activity_hold);
        bundle.putInt("finishEnterTransition", R.anim.activity_hold);
        bundle.putInt("finishExitTransition", R.anim.activity_slide_down);
        bundle.putBoolean("intent_key_add_item_to_playlist_in_mode", this.f42884H);
        bundle.putParcelable("intent_key_filter_by_entity", this.f42898x);
        bundle.putInt("intent_key_fragments_to_pop", 1);
        BaseActivity baseActivityM16067K = m16067K();
        String id2 = collectionItemView.getId();
        HashMap<String, Object> actionDetail = ClickEvent.ClickActionDetail.ADD_TO_PLAYLIST.getActionDetail();
        EnumC13331b enumC13331b = EnumC13331b.INSTANCE;
        EnumC13331b.m16921t(baseActivityM16067K, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.SELECT, id2, null, null, actionDetail);
        C3671p.m5698o(view, R.id.action_select_playlist, bundle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C11663e(Context context, CollectionItemView collectionItemView) {
        super(context, null);
        this.f42134V = Arrays.asList(EnumC11600A.ADD_TO_LIBRARY, EnumC11600A.DELETE_FROM_LIBRARY, EnumC11600A.REMOVE, EnumC11600A.DOWNLOAD, EnumC11600A.UNDO_FAVORITE_ITEM, EnumC11600A.FAVORITE_ITEM, EnumC11600A.SUGGEST_LESS, EnumC11600A.UNDO_SUGGEST_LESS, EnumC11600A.ADD_TO_PLAYLIST, EnumC11600A.PIN_ARTIST, EnumC11600A.PIN_PLAYLIST, EnumC11600A.PIN_ALBUM, EnumC11600A.PIN_SONG, EnumC11600A.PIN_VIDEO, EnumC11600A.UNPIN_ARTIST, EnumC11600A.UNPIN_PLAYLIST, EnumC11600A.UNPIN_ALBUM, EnumC11600A.UNPIN_SONG, EnumC11600A.UNPIN_VIDEO);
        this.f42144f0 = new C0135a();
        this.f42132T = null;
        this.f42133U = new ArrayList(0);
        this.f42135W = collectionItemView;
        this.f42136X = null;
        this.f42137Y = null;
        this.f42138Z = null;
        ActivityC19609d owner = (ActivityC19609d) context;
        C19981l.m26525g(owner, "owner");
        C9167f0 viewModelStore = owner.getViewModelStore();
        C9165e0.c factory = owner.getDefaultViewModelProviderFactory();
        AbstractC23015a defaultCreationExtras = owner.getDefaultViewModelCreationExtras();
        C19981l.m26525g(factory, "factory");
        C19981l.m26525g(defaultCreationExtras, "defaultCreationExtras");
        C23411d c23411d = new C23411d(viewModelStore, factory, defaultCreationExtras);
        InterfaceC23815d interfaceC23815dM27454k = C20883a.m27454k(PlayerLyricsViewModel.class);
        String strMo26514h = interfaceC23815dM27454k.mo26514h();
        if (strMo26514h != null) {
            this.f42140b0 = (PlayerLyricsViewModel) c23411d.m29701a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strMo26514h), interfaceC23815dM27454k);
            if (context instanceof TopNavigationActivity) {
                InterfaceC3945q interfaceC3945qMo15792Y0 = ((TopNavigationActivity) context).mo15792Y0();
                this.f42142d0 = interfaceC3945qMo15792Y0 == null ? new C3930b() : interfaceC3945qMo15792Y0;
            } else if (context instanceof InterfaceC3945q) {
                this.f42142d0 = (InterfaceC3945q) context;
            } else {
                this.f42142d0 = new C3930b();
            }
            new C3932d();
            this.f42143e0 = new C19687e();
            return;
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }
}
