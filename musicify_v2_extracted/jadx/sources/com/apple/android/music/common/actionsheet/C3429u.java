package com.apple.android.music.common.actionsheet;

import H.C1151a;
import J4.C1483x;
import Nj.C1699g;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.apple.android.music.common.MainActivity;
import com.apple.android.music.common.R0;
import com.apple.android.music.model.AlbumCollectionItem;
import com.apple.android.music.model.ArtistCollectionItem;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.Concert;
import com.apple.android.music.model.PageModule;
import com.apple.android.music.model.PlaybackItem;
import com.apple.android.music.model.Playlist;
import com.apple.android.music.model.PlaylistCollectionItem;
import com.apple.android.music.model.RadioStation;
import com.apple.android.music.model.SocialProfile;
import com.apple.android.music.model.SocialProfileStatus;
import com.apple.android.music.model.Song;
import com.apple.android.music.model.Ticket;
import com.apple.android.music.model.TvEpisode;
import com.apple.android.music.playback.MediaSessionConstants;
import com.apple.android.music.player.fragment.PlayerMainFragment;
import com.apple.android.music.storeapi.model.BagConfig;
import com.apple.android.music.storeapi.model.UserProfile;
import com.apple.android.music.utils.C4153i;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import p202ja.C5120i0;
import p202ja.C5122j0;
import p202ja.a1;

/* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3429u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final List<C> f41119a = Arrays.asList(A.LOVE, A.DISLIKE);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final List<C> f41120b = Arrays.asList(A.PLAY_MORE_LIKE_THIS, A.PLAY_LESS_LIKE_THIS);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final A[] f41121c = {A.SHARE_SONG, A.SHARE_ALBUM};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final p220k7.e f41122d = new p220k7.e();

    /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.u$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f41123a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f41124b;

        static {
            int[] iArr = new int[TvEpisode.VideoSubType.values().length];
            f41124b = iArr;
            try {
                iArr[TvEpisode.VideoSubType.TRAILER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f41124b[TvEpisode.VideoSubType.EPISODE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f41124b[TvEpisode.VideoSubType.EPISODEBONUS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f41124b[TvEpisode.VideoSubType.SEASONBONUS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f41124b[TvEpisode.VideoSubType.NONE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            int[] iArr2 = new int[SocialProfileStatus.values().length];
            f41123a = iArr2;
            try {
                iArr2[SocialProfileStatus.PROFILE_FOLLOWING.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f41123a[SocialProfileStatus.PROFILE_FOLLOW_REQUESTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f41123a[SocialProfileStatus.PROFILE_NOT_FOLLOWING.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f41123a[SocialProfileStatus.PROFILE_BLOCKED.ordinal()] = 4;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    public static void a(CollectionItemView collectionItemView, ArrayList arrayList) {
        Qb.a.f15781a.getClass();
        if (Qb.a.h()) {
            int likeState = collectionItemView.getLikeState();
            if (likeState == 0 || likeState == 1) {
                arrayList.add(A.FAVORITE_ITEM);
                arrayList.add(A.SUGGEST_LESS);
            } else if (likeState == 2) {
                arrayList.add(A.UNDO_FAVORITE_ITEM);
            } else if (likeState != 3) {
                collectionItemView.getLikeState();
            } else {
                arrayList.add(A.UNDO_SUGGEST_LESS);
            }
        }
    }

    public static void b(Context context, CollectionItemView collectionItemView, ArrayList arrayList, J j10) {
        if (j(context)) {
            if (j(context) && j10 != null && j10.f40799d) {
                arrayList.add(A.REMOVE_FROM_PLAYLIST);
            }
            if (!collectionItemView.isInLibrary()) {
                if (collectionItemView.isDownloaded()) {
                    arrayList.add(A.REMOVE_DOWNLOAD);
                }
                arrayList.add(A.ADD_TO_LIBRARY);
            } else if (i(collectionItemView)) {
                if (collectionItemView.isDownloaded()) {
                    arrayList.add(A.REMOVE_DOWNLOAD);
                } else {
                    arrayList.add(A.DOWNLOAD);
                }
            } else if (collectionItemView.isDownloaded()) {
                arrayList.add(A.REMOVE);
            } else {
                arrayList.add(A.DOWNLOAD);
                arrayList.add(A.DELETE_FROM_LIBRARY);
            }
            if (collectionItemView.getContentType() == 27 || collectionItemView.getContentType() == 30) {
                return;
            }
            arrayList.add(A.ADD_TO_PLAYLIST);
        }
    }

    public static void c(CollectionItemView collectionItemView, ArrayList arrayList) {
        int contentType = collectionItemView.getContentType();
        if (contentType != 36) {
            switch (contentType) {
                case 1:
                    break;
                case 2:
                    if (!collectionItemView.isPinned()) {
                        arrayList.add(A.PIN_VIDEO);
                    } else {
                        arrayList.add(A.UNPIN_VIDEO);
                    }
                    break;
                case 3:
                case 5:
                    if (!collectionItemView.isPinned()) {
                        arrayList.add(A.PIN_ALBUM);
                    } else {
                        arrayList.add(A.UNPIN_ALBUM);
                    }
                    break;
                case 4:
                    if (!collectionItemView.isPinned()) {
                        arrayList.add(A.PIN_PLAYLIST);
                    } else {
                        arrayList.add(A.UNPIN_PLAYLIST);
                    }
                    break;
                case 6:
                    if (!collectionItemView.isPinned()) {
                        arrayList.add(A.PIN_ARTIST);
                    } else {
                        arrayList.add(A.UNPIN_ARTIST);
                    }
                    break;
                default:
                    collectionItemView.getContentType();
                    break;
            }
            return;
        }
        if (collectionItemView.isPinned()) {
            arrayList.add(A.UNPIN_SONG);
        } else {
            arrayList.add(A.PIN_SONG);
        }
    }

    public static void d(ArrayList arrayList) {
        C1483x c1483x = p182ia.a.f59746f;
        if (c1483x != null) {
            Bundle bundleG = c1483x.g();
            if (bundleG.getBoolean(MediaSessionConstants.PLAYBACK_STATE_EXTRA_CAN_PREPEND_TO_QUEUE)) {
                arrayList.add(A.PLAY_NEXT);
            }
            if (bundleG.getBoolean(MediaSessionConstants.PLAYBACK_STATE_EXTRA_CAN_ADD_TO_QUEUE_SECTION)) {
                arrayList.add(A.ADD_TO_QUEUE);
            }
        }
    }

    public static void e(CollectionItemView collectionItemView, ArrayList arrayList, Boolean bool) {
        List<CollectionItemView> contentItems;
        int contentType = collectionItemView.getContentType();
        if (contentType == 1) {
            if (bool.booleanValue()) {
                arrayList.add(A.REPORT_CONCERN_CREDITS);
                return;
            } else {
                if ((collectionItemView instanceof PlaybackItem) && ((PlaybackItem) collectionItemView).hasLyrics()) {
                    arrayList.add(A.REPORT_CONCERN_LYRICS);
                    return;
                }
                return;
            }
        }
        if (contentType != 4) {
            if (contentType == 6) {
                if (bool.booleanValue()) {
                    arrayList.add(A.REPORT_CONCERN_CREDIT_ARTISTS);
                    return;
                }
                return;
            } else if (contentType != 37) {
                arrayList.add(A.REPORT_A_CONCERN);
                return;
            } else {
                arrayList.add(A.REPORT_CONCERN_PROFILE);
                return;
            }
        }
        if ((collectionItemView instanceof PageModule) && (contentItems = ((PageModule) collectionItemView).getContentItems()) != null && contentItems.size() > 0) {
            CollectionItemView collectionItemView2 = contentItems.get(0);
            if (collectionItemView2 instanceof PlaylistCollectionItem) {
                collectionItemView = collectionItemView2;
            }
        }
        if (collectionItemView instanceof PlaylistCollectionItem) {
            PlaylistCollectionItem playlistCollectionItem = (PlaylistCollectionItem) collectionItemView;
            if (playlistCollectionItem.getPlaylistCuratorType() == null || !playlistCollectionItem.getPlaylistCuratorType().equals("user-shared")) {
                return;
            }
            arrayList.add(A.REPORT_CONCERN_PLAYLIST);
        }
    }

    public static void f(Context context, CollectionItemView collectionItemView, ArrayList arrayList, PlayerMainFragment.l lVar) {
        int contentType = collectionItemView.getContentType();
        if (contentType != 14) {
            if (contentType == 30) {
                arrayList.add(A.SHARE_MOVIE);
                return;
            }
            if (contentType == 33) {
                arrayList.add(A.SHARE_SHOW);
                return;
            }
            if (contentType == 37) {
                arrayList.add(A.SHARE_PROFILE);
                return;
            }
            if (contentType == 42) {
                arrayList.add(A.SHARE_SONG);
                Qb.a.f15781a.getClass();
                if (Qb.a.h() && (collectionItemView instanceof PlaybackItem) && ((PlaybackItem) collectionItemView).hasLyrics()) {
                    p144gc.d.d().getClass();
                    if (p144gc.d.f(context)) {
                        BagConfig bagConfigB = C1151a.b();
                        if ((bagConfigB != null ? bagConfigB.getLyricsShareSignaturePrefix() : null) != null) {
                            if (lVar != PlayerMainFragment.l.LYRICS) {
                                arrayList.add(A.LOAD_AND_SHARE_LYRICS);
                                return;
                            } else {
                                arrayList.add(A.SHARE_LYRICS);
                                return;
                            }
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            if (contentType == 45) {
                arrayList.add(A.SHARE_RECORDL_LABEL);
                return;
            }
            if (contentType == 26) {
                arrayList.add(A.SHARE_SEASON);
                return;
            }
            if (contentType == 27) {
                arrayList.add(A.SHARE_EPISODE);
                return;
            }
            p220k7.e eVar = f41122d;
            switch (contentType) {
                case 1:
                    arrayList.add(A.SHARE_SONG);
                    Qb.a.f15781a.getClass();
                    if (Qb.a.h() && (collectionItemView instanceof PlaybackItem) && ((PlaybackItem) collectionItemView).hasLyrics()) {
                        BagConfig bagConfigB2 = C1151a.b();
                        if ((bagConfigB2 != null ? bagConfigB2.getLyricsShareSignaturePrefix() : null) != null) {
                            if (lVar == PlayerMainFragment.l.LYRICS) {
                                arrayList.add(A.SHARE_LYRICS);
                            } else {
                                arrayList.add(A.LOAD_AND_SHARE_LYRICS);
                            }
                        }
                        break;
                    }
                    break;
                case 2:
                    break;
                case 3:
                    arrayList.add(A.SHARE_ALBUM);
                    if (eVar.a() && (collectionItemView instanceof AlbumCollectionItem) && ((AlbumCollectionItem) collectionItemView).getClassicalUrl() != null) {
                        arrayList.add(A.OPEN_IN_CLASSICAL_ROOM);
                        break;
                    }
                    break;
                case 4:
                    if (!(collectionItemView instanceof PlaylistCollectionItem)) {
                        arrayList.add(A.SHARE_PLAYLIST);
                    } else if (((PlaylistCollectionItem) collectionItemView).isShareable() || i(collectionItemView)) {
                        arrayList.add(A.SHARE_PLAYLIST);
                    }
                    break;
                case 5:
                    arrayList.add(A.SHARE_ALBUM);
                    break;
                case 6:
                    arrayList.add(A.SHARE_ARTIST);
                    if (eVar.a() && (collectionItemView instanceof ArtistCollectionItem) && ((ArtistCollectionItem) collectionItemView).getClassicalUrl() != null) {
                        arrayList.add(A.OPEN_IN_CLASSICAL_ROOM);
                        break;
                    }
                    break;
                default:
                    switch (contentType) {
                        case 9:
                            arrayList.add(A.SHARE_STATION);
                            break;
                        case 10:
                            arrayList.add(A.SHARE_ACTIVITY);
                            break;
                        case 11:
                            arrayList.add(A.SHARE_CURATOR);
                            break;
                        case 12:
                            arrayList.add(A.SHARE_EDITOR);
                            break;
                        default:
                            collectionItemView.getContentType();
                            break;
                    }
                    break;
            }
            return;
        }
        arrayList.add(A.SHARE_VIDEO);
    }

    public static void g(Context context, CollectionItemView collectionItemView, ArrayList arrayList) {
        if ((context instanceof MainActivity) && A.b.g() && collectionItemView.isAvailable()) {
            arrayList.add(A.CREATE_STATION);
        }
    }

    /* JADX WARN: Code duplicated, block: B:195:0x03b5  */
    /* JADX WARN: Code duplicated, block: B:197:0x03c6  */
    /* JADX WARN: Code duplicated, block: B:200:0x03cf  */
    /* JADX WARN: Code duplicated, block: B:202:0x03d4  */
    /* JADX WARN: Code duplicated, block: B:203:0x03d8  */
    /* JADX WARN: Code duplicated, block: B:221:0x040d  */
    /* JADX WARN: Code duplicated, block: B:223:0x0411  */
    /* JADX WARN: Code duplicated, block: B:233:0x0435  */
    /* JADX WARN: Code duplicated, block: B:235:0x043b  */
    /* JADX WARN: Code duplicated, block: B:238:0x0443  */
    /* JADX WARN: Code duplicated, block: B:242:0x044e  */
    /* JADX WARN: Code duplicated, block: B:254:0x0475  */
    /* JADX WARN: Code duplicated, block: B:256:0x047b  */
    /* JADX WARN: Code duplicated, block: B:258:0x047f  */
    /* JADX WARN: Code duplicated, block: B:259:0x0484  */
    /* JADX WARN: Code duplicated, block: B:261:0x049c  */
    /* JADX WARN: Code duplicated, block: B:263:0x04a4  */
    /* JADX WARN: Code duplicated, block: B:264:0x04aa  */
    /* JADX WARN: Code duplicated, block: B:265:0x04b0  */
    /* JADX WARN: Code duplicated, block: B:267:0x04b8  */
    /* JADX WARN: Code duplicated, block: B:268:0x04be  */
    /* JADX WARN: Code duplicated, block: B:271:0x04c9  */
    /* JADX WARN: Code duplicated, block: B:273:0x04cf  */
    /* JADX WARN: Code duplicated, block: B:274:0x04d5  */
    /* JADX WARN: Code duplicated, block: B:277:0x04de  */
    /* JADX WARN: Code duplicated, block: B:290:0x0503  */
    /* JADX WARN: Code duplicated, block: B:303:0x0558  */
    /* JADX WARN: Code duplicated, block: B:306:0x0591  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v16, types: [bi.x] */
    /* JADX WARN: Type inference failed for: r4v17, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r4v20, types: [java.util.ArrayList] */
    public static C3428t h(Context context, CollectionItemView collectionItemView, CollectionItemView parentItem, boolean z10, boolean z11, R0.a aVar, J j10, boolean z12) {
        C3428t c3428t;
        C3428t c3428t2;
        int i10;
        PlayerMainFragment.l lVarC;
        ArrayList arrayList;
        PlayerMainFragment.l lVar;
        Boolean bool;
        boolean zBooleanValue;
        Boolean boolValueOf;
        int playbackEndpointType;
        boolean z13;
        ArrayList arrayList2;
        Ticket[] tickets;
        Ticket[] tickets2;
        if (collectionItemView == null) {
            return null;
        }
        collectionItemView.getContentType();
        int contentType = collectionItemView.getContentType();
        if (contentType == 14) {
            ArrayList arrayList3 = new ArrayList(3);
            d(arrayList3);
            f(context, collectionItemView, arrayList3, null);
            c3428t = new C3428t(context, collectionItemView, arrayList3, Collections.EMPTY_LIST);
            c3428t2 = c3428t;
        } else {
            if (contentType != 30) {
                boolean z14 = true;
                if (contentType == 33) {
                    ArrayList arrayList4 = new ArrayList(1);
                    f(context, collectionItemView, arrayList4, null);
                    c3428t = new C3428t(context, collectionItemView, arrayList4, Collections.EMPTY_LIST);
                } else if (contentType == 42) {
                    ArrayList arrayList5 = new ArrayList(3);
                    d(arrayList5);
                    f(context, collectionItemView, arrayList5, null);
                    c3428t = new C3428t(context, collectionItemView, arrayList5, Collections.EMPTY_LIST);
                } else if (contentType == 45) {
                    ArrayList arrayList6 = new ArrayList(3);
                    f(context, collectionItemView, arrayList6, null);
                    c3428t = new C3428t(context, collectionItemView, arrayList6, Collections.EMPTY_LIST);
                } else if (contentType == 26) {
                    ArrayList arrayList7 = new ArrayList(1);
                    f(context, collectionItemView, arrayList7, null);
                    c3428t = new C3428t(context, collectionItemView, arrayList7, Collections.EMPTY_LIST);
                } else if (contentType == 27) {
                    ArrayList arrayList8 = new ArrayList(2);
                    if ((collectionItemView instanceof TvEpisode) && ((i10 = a.f41124b[((TvEpisode) collectionItemView).getVideoSubType().ordinal()]) == 2 || i10 == 3 || i10 == 4 || i10 == 5)) {
                        b(context, collectionItemView, arrayList8, null);
                        d(arrayList8);
                    }
                    f(context, collectionItemView, arrayList8, null);
                    c3428t = new C3428t(context, collectionItemView, arrayList8, Collections.EMPTY_LIST);
                } else if (contentType == 36) {
                    lVarC = aVar.c();
                    arrayList = new ArrayList(8);
                    if (collectionItemView.isInLibrary()) {
                        c(collectionItemView, arrayList);
                    }
                    if (collectionItemView.isPlayableContent()) {
                        b(context, collectionItemView, arrayList, j10);
                        if (lVarC == null) {
                            d(arrayList);
                        }
                    } else {
                        if (j(context) && j10 != null && j10.f40799d) {
                            arrayList.add(A.REMOVE_FROM_PLAYLIST);
                        }
                        if (collectionItemView.isInLibrary() && !collectionItemView.isAvailable()) {
                            arrayList.add(A.DELETE_FROM_LIBRARY);
                        }
                    }
                    f(context, collectionItemView, arrayList, lVarC);
                    if (parentItem != null && parentItem.getContentType() == 9) {
                        f(context, parentItem, arrayList, lVarC);
                    }
                    if (!z12) {
                        if (collectionItemView instanceof PlaybackItem) {
                            PlaybackItem playbackItem = (PlaybackItem) collectionItemView;
                            playbackEndpointType = playbackItem.getPlaybackEndpointType();
                            if (playbackEndpointType != 3 || ((playbackEndpointType == 1 && !TextUtils.isEmpty(playbackItem.getSubscriptionStoreId())) || (playbackEndpointType == 2 && !TextUtils.isEmpty(playbackItem.getSubscriptionStoreId())))) {
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                            boolValueOf = Boolean.valueOf(z13);
                        } else {
                            boolValueOf = Boolean.FALSE;
                        }
                        if (boolValueOf.booleanValue()) {
                            arrayList.add(A.VIEW_SONG_CREDITS);
                        }
                    }
                    lVar = PlayerMainFragment.l.LYRICS;
                    if (lVarC != lVar || z12) {
                        e(collectionItemView, arrayList, Boolean.valueOf(z12));
                    }
                    if (((parentItem instanceof RadioStation) || !((RadioStation) parentItem).isLiveRadio()) && (collectionItemView instanceof Song) && ((Song) collectionItemView).getPlaybackEndpointType() != 2) {
                        g(context, collectionItemView, arrayList);
                    }
                    if (lVarC == lVar) {
                        if (aVar.r()) {
                            bool = C5120i0.f60851s;
                            if (bool != null) {
                                zBooleanValue = bool.booleanValue();
                            } else {
                                Xj.c cVar = Nj.Y.f13596a;
                                Boolean bool2 = (Boolean) C1699g.d(Xj.b.f26480b, new C5122j0(2, null));
                                boolean zBooleanValue2 = bool2.booleanValue();
                                C5120i0.f60851s = bool2;
                                zBooleanValue = zBooleanValue2;
                            }
                            if (zBooleanValue) {
                                if (C5120i0.c() == com.apple.android.music.player.O.LYRICS) {
                                    arrayList.add(A.HIDE_PRONUNCIATION);
                                } else {
                                    arrayList.add(A.HIDE_ORIGINAL);
                                }
                            } else if (C5120i0.c() == com.apple.android.music.player.O.LYRICS) {
                                arrayList.add(A.SHOW_PRONUNCIATION);
                            } else {
                                arrayList.add(A.SHOW_ORIGINAL);
                            }
                        }
                        if (aVar.v()) {
                            if (C5120i0.g()) {
                                arrayList.add(A.HIDE_TRANSLATION);
                            } else {
                                arrayList.add(A.SHOW_TRANSLATION);
                            }
                        }
                    }
                    if (collectionItemView instanceof PlaybackItem) {
                        if (collectionItemView.getContentType() != 1 && (parentItem == null || (parentItem.getContentType() != 3 && parentItem.getContentType() != 4))) {
                            z14 = false;
                        }
                        if (z14 && lVarC != null) {
                            Qb.a.f15781a.getClass();
                            if (Qb.a.h()) {
                                arrayList.add(A.SLEEP_TIMER);
                            }
                        }
                    }
                    a(collectionItemView, arrayList);
                    c3428t2 = new C3428t(context, collectionItemView, arrayList, Collections.EMPTY_LIST);
                } else if (contentType != 37) {
                    switch (contentType) {
                        case 1:
                            lVarC = aVar.c();
                            arrayList = new ArrayList(8);
                            if (collectionItemView.isInLibrary()) {
                                c(collectionItemView, arrayList);
                            }
                            if (collectionItemView.isPlayableContent()) {
                                b(context, collectionItemView, arrayList, j10);
                                if (lVarC == null) {
                                    d(arrayList);
                                }
                            } else {
                                if (j(context)) {
                                    arrayList.add(A.REMOVE_FROM_PLAYLIST);
                                }
                                if (collectionItemView.isInLibrary()) {
                                    arrayList.add(A.DELETE_FROM_LIBRARY);
                                }
                            }
                            f(context, collectionItemView, arrayList, lVarC);
                            if (parentItem != null) {
                                f(context, parentItem, arrayList, lVarC);
                            }
                            if (!z12) {
                                if (collectionItemView instanceof PlaybackItem) {
                                    PlaybackItem playbackItem2 = (PlaybackItem) collectionItemView;
                                    playbackEndpointType = playbackItem2.getPlaybackEndpointType();
                                    if (playbackEndpointType != 3) {
                                        z13 = true;
                                    } else {
                                        z13 = true;
                                    }
                                    boolValueOf = Boolean.valueOf(z13);
                                } else {
                                    boolValueOf = Boolean.FALSE;
                                }
                                if (boolValueOf.booleanValue()) {
                                    arrayList.add(A.VIEW_SONG_CREDITS);
                                }
                            }
                            lVar = PlayerMainFragment.l.LYRICS;
                            if (lVarC != lVar) {
                                e(collectionItemView, arrayList, Boolean.valueOf(z12));
                            } else {
                                e(collectionItemView, arrayList, Boolean.valueOf(z12));
                            }
                            if (parentItem instanceof RadioStation) {
                                g(context, collectionItemView, arrayList);
                            } else {
                                g(context, collectionItemView, arrayList);
                            }
                            if (lVarC == lVar) {
                                if (aVar.r()) {
                                    bool = C5120i0.f60851s;
                                    if (bool != null) {
                                        zBooleanValue = bool.booleanValue();
                                    } else {
                                        Xj.c cVar2 = Nj.Y.f13596a;
                                        Boolean bool3 = (Boolean) C1699g.d(Xj.b.f26480b, new C5122j0(2, null));
                                        boolean zBooleanValue3 = bool3.booleanValue();
                                        C5120i0.f60851s = bool3;
                                        zBooleanValue = zBooleanValue3;
                                    }
                                    if (zBooleanValue) {
                                        if (C5120i0.c() == com.apple.android.music.player.O.LYRICS) {
                                            arrayList.add(A.HIDE_PRONUNCIATION);
                                        } else {
                                            arrayList.add(A.HIDE_ORIGINAL);
                                        }
                                    } else if (C5120i0.c() == com.apple.android.music.player.O.LYRICS) {
                                        arrayList.add(A.SHOW_PRONUNCIATION);
                                    } else {
                                        arrayList.add(A.SHOW_ORIGINAL);
                                    }
                                }
                                if (aVar.v()) {
                                    if (C5120i0.g()) {
                                        arrayList.add(A.HIDE_TRANSLATION);
                                    } else {
                                        arrayList.add(A.SHOW_TRANSLATION);
                                    }
                                }
                            }
                            if (collectionItemView instanceof PlaybackItem) {
                                if (collectionItemView.getContentType() != 1) {
                                    z14 = false;
                                }
                                if (z14) {
                                    Qb.a.f15781a.getClass();
                                    if (Qb.a.h()) {
                                        arrayList.add(A.SLEEP_TIMER);
                                    }
                                }
                            }
                            a(collectionItemView, arrayList);
                            c3428t2 = new C3428t(context, collectionItemView, arrayList, Collections.EMPTY_LIST);
                            break;
                        case 2:
                            if (collectionItemView.isArtistUploadedContent()) {
                                ArrayList arrayList9 = new ArrayList(3);
                                d(arrayList9);
                                f(context, collectionItemView, arrayList9, null);
                                c3428t = new C3428t(context, collectionItemView, arrayList9, Collections.EMPTY_LIST);
                            } else {
                                ArrayList arrayList10 = new ArrayList(6);
                                if (collectionItemView.isInLibrary()) {
                                    c(collectionItemView, arrayList10);
                                }
                                b(context, collectionItemView, arrayList10, j10);
                                d(arrayList10);
                                f(context, collectionItemView, arrayList10, null);
                                a(collectionItemView, arrayList10);
                                c3428t = new C3428t(context, collectionItemView, arrayList10, Collections.EMPTY_LIST);
                            }
                            break;
                        case 3:
                        case 5:
                            ArrayList arrayList11 = new ArrayList(7);
                            if (collectionItemView.isInLibrary()) {
                                c(collectionItemView, arrayList11);
                            }
                            b(context, collectionItemView, arrayList11, null);
                            d(arrayList11);
                            g(context, collectionItemView, arrayList11);
                            f(context, collectionItemView, arrayList11, null);
                            a(collectionItemView, arrayList11);
                            c3428t = new C3428t(context, collectionItemView, arrayList11, Collections.EMPTY_LIST);
                            break;
                        case 4:
                            ArrayList arrayList12 = new ArrayList(6);
                            if (z11 && j(context)) {
                                Playlist playlist = (Playlist) collectionItemView;
                                if (!playlist.isSmart() && !playlist.isSmartGenius()) {
                                    z14 = false;
                                }
                                if (playlist.isInLibrary() || i(playlist)) {
                                    arrayList12.add(A.SORT_PLAYLIST);
                                }
                                if (C4153i.t() && !a1.f()) {
                                    if (playlist.isOwner() && !playlist.isCollaborative() && !z14 && !i(playlist)) {
                                        arrayList12.add(A.START_COLLABORATION);
                                    } else if (playlist.isCollaborative() && playlist.containerCollaboratorStatus() > B6.a.NotACollaborator.a()) {
                                        arrayList12.add(A.MANAGE_COLLABORATION);
                                    }
                                }
                                if ((playlist.isEditable() || playlist.isOwner()) && !i(playlist)) {
                                    arrayList12.add(A.EDIT_PLAYLIST);
                                }
                            }
                            if (collectionItemView.isInLibrary()) {
                                c(collectionItemView, arrayList12);
                            }
                            b(context, collectionItemView, arrayList12, null);
                            d(arrayList12);
                            f(context, collectionItemView, arrayList12, null);
                            e(collectionItemView, arrayList12, Boolean.FALSE);
                            a(collectionItemView, arrayList12);
                            c3428t = new C3428t(context, collectionItemView, arrayList12, Collections.EMPTY_LIST);
                            break;
                        case 6:
                            ArrayList arrayList13 = new ArrayList(3);
                            if (collectionItemView.isInLibrary() && (collectionItemView instanceof ArtistCollectionItem) && !TextUtils.isEmpty(((ArtistCollectionItem) collectionItemView).getCloudId())) {
                                c(collectionItemView, arrayList13);
                            }
                            if (z12) {
                                if (TextUtils.isDigitsOnly(collectionItemView.getId())) {
                                    arrayList13.add(A.SHOW_ARTIST);
                                    g(context, collectionItemView, arrayList13);
                                }
                                e(collectionItemView, arrayList13, Boolean.TRUE);
                            } else {
                                g(context, collectionItemView, arrayList13);
                                f(context, collectionItemView, arrayList13, null);
                            }
                            a(collectionItemView, arrayList13);
                            c3428t = new C3428t(context, collectionItemView, arrayList13, Collections.EMPTY_LIST);
                            break;
                        default:
                            switch (contentType) {
                                case 9:
                                    PlayerMainFragment.l lVarC2 = aVar.c();
                                    ArrayList arrayList14 = new ArrayList(2);
                                    arrayList14.add(A.SHARE_STATION);
                                    if ((collectionItemView instanceof RadioStation) && ((RadioStation) collectionItemView).isLiveRadio() && j10 != null && j10.f40803h != null) {
                                        arrayList14.add(A.LIVE_STATION_VIEW_SCHEDULE);
                                    }
                                    if (lVarC2 != null && A.b.g()) {
                                        arrayList14.add(A.SLEEP_TIMER);
                                    }
                                    c3428t2 = new C3428t(context, collectionItemView, arrayList14, new ArrayList(2));
                                    break;
                                case 10:
                                    ArrayList arrayList15 = new ArrayList(2);
                                    f(context, collectionItemView, arrayList15, null);
                                    c3428t = new C3428t(context, collectionItemView, arrayList15, Collections.EMPTY_LIST);
                                    break;
                                case 11:
                                case 12:
                                    ArrayList arrayList16 = new ArrayList(3);
                                    f(context, collectionItemView, arrayList16, null);
                                    c3428t = new C3428t(context, collectionItemView, arrayList16, Collections.EMPTY_LIST);
                                    break;
                                default:
                                    switch (contentType) {
                                        case 55:
                                            ArrayList arrayList17 = new ArrayList(1);
                                            arrayList17.add(A.QUERY_CONTEXT_REPORT_A_CONCERN);
                                            c3428t = new C3428t(context, collectionItemView, arrayList17, Collections.EMPTY_LIST);
                                            break;
                                        case 56:
                                            ArrayList arrayList18 = new ArrayList(2);
                                            arrayList18.add(A.EDIT_PINS);
                                            arrayList18.add(A.EDIT_CATEGORIES);
                                            c3428t = new C3428t(context, collectionItemView, arrayList18, Collections.EMPTY_LIST);
                                            break;
                                        case 57:
                                            ArrayList arrayList19 = new ArrayList(5);
                                            arrayList19.add(A.SHARE_CONCERT);
                                            boolean z15 = collectionItemView instanceof Concert;
                                            if (z15) {
                                                Concert concert = (Concert) collectionItemView;
                                                if (concert.getTickets() != null && concert.getTickets().length > 0) {
                                                    arrayList19.add(A.GET_TICKETS_CONCERT);
                                                }
                                            }
                                            arrayList19.add(A.ADD_TO_CALENDAR_CONCERT);
                                            if (z15) {
                                                Concert concert2 = (Concert) collectionItemView;
                                                CollectionItemView artist = concert2.getArtist();
                                                if (concert2.getArtistId() != null) {
                                                    arrayList19.add(A.PLAY_ARTIST_STATION_CONCERT);
                                                }
                                                if (artist != null && artist.getUrl() != null) {
                                                    arrayList19.add(A.GO_TO_ARTIST_CONCERT);
                                                }
                                            }
                                            c3428t = new C3428t(context, collectionItemView, arrayList19, Collections.EMPTY_LIST);
                                            break;
                                        case 58:
                                            ArrayList arrayList20 = new ArrayList(1);
                                            arrayList20.add(A.GET_TICKETS_CONCERT_TITLE);
                                            kotlin.jvm.internal.l.g(parentItem, "parentItem");
                                            boolean z16 = parentItem instanceof Concert;
                                            ?? arrayList21 = p042bi.x.f36258a;
                                            if (z16 && (tickets = ((Concert) parentItem).getTickets()) != null) {
                                                p425ui.f fVar = new p425ui.f(0, tickets.length - 1, 1);
                                                ArrayList arrayList22 = new ArrayList(p042bi.p.A(fVar, 10));
                                                Iterator<Integer> it = fVar.iterator();
                                                while (((p425ui.e) it).f76981c) {
                                                    arrayList22.add(new D(((p042bi.D) it).a(), parentItem));
                                                }
                                                arrayList21 = new ArrayList();
                                                for (Object obj : arrayList22) {
                                                    D d10 = (D) obj;
                                                    CollectionItemView collectionItemView2 = d10.f40772a;
                                                    Ticket ticket = (!(collectionItemView2 instanceof Concert) || (tickets2 = ((Concert) collectionItemView2).getTickets()) == null) ? null : (Ticket) p042bi.n.W(d10.f40773b, tickets2);
                                                    String vendor = ticket != null ? ticket.getVendor() : null;
                                                    if (vendor != null && !Gj.A.Q(vendor)) {
                                                        arrayList21.add(obj);
                                                    }
                                                }
                                            }
                                            arrayList20.addAll(arrayList21);
                                            c3428t2 = new C3428t(context, collectionItemView, arrayList20, Collections.EMPTY_LIST);
                                            break;
                                        default:
                                            c3428t2 = new C3428t(context, collectionItemView, new ArrayList(0), Collections.EMPTY_LIST);
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                } else {
                    if (collectionItemView.getSocialProfileFollowStatus() == SocialProfileStatus.PROFILE_SELF) {
                        arrayList2 = new ArrayList(2);
                        arrayList2.add(A.EDIT_PROFILE);
                        f(context, collectionItemView, arrayList2, null);
                    } else {
                        boolean z17 = collectionItemView instanceof SocialProfile;
                        boolean z18 = z17 && !((SocialProfile) collectionItemView).isLightProfile;
                        ArrayList arrayList23 = new ArrayList(4);
                        int i11 = a.f41123a[collectionItemView.getSocialProfileFollowStatus().ordinal()];
                        if (i11 != 1) {
                            if (i11 != 2) {
                                if (i11 != 3) {
                                    if (i11 == 4) {
                                        arrayList23.add(A.UNBLOCK);
                                    } else if (z18) {
                                        arrayList23.add(A.FOLLOW_PROFILE);
                                    }
                                } else if (z18) {
                                    arrayList23.add(A.FOLLOW_PROFILE);
                                }
                            } else if (z18) {
                                arrayList23.add(A.CANCEL_FOLLOW_REQUEST);
                            }
                        } else if (z18) {
                            arrayList23.add(A.UNFOLLOW_PROFILE);
                        }
                        f(context, collectionItemView, arrayList23, null);
                        if (collectionItemView.getSocialProfileFollowStatus() != SocialProfileStatus.PROFILE_BLOCKED) {
                            if (z17 && ((SocialProfile) collectionItemView).getReverseFollowState() == SocialProfileStatus.PROFILE_FOLLOWING) {
                                arrayList23.add(A.REMOVE_USER);
                            } else {
                                UserProfile userProfileC = Xa.c.c();
                                String socialProfileId = userProfileC != null ? userProfileC.getSocialProfileId() : null;
                                String str = ((SocialProfile) collectionItemView).socialProfileId;
                                if (str != null && !str.equals(socialProfileId)) {
                                    arrayList23.add(A.BLOCK);
                                }
                            }
                        }
                        e(collectionItemView, arrayList23, Boolean.FALSE);
                        arrayList2 = arrayList23;
                    }
                    c3428t = new C3428t(context, collectionItemView, arrayList2, Collections.EMPTY_LIST);
                }
            } else {
                ArrayList arrayList24 = new ArrayList(2);
                b(context, collectionItemView, arrayList24, null);
                d(arrayList24);
                f(context, collectionItemView, arrayList24, null);
                c3428t = new C3428t(context, collectionItemView, arrayList24, Collections.EMPTY_LIST);
            }
            c3428t2 = c3428t;
        }
        if (z10) {
            if (collectionItemView.isHiddenOnSocialProfile()) {
                c3428t2.f41116c.add(0, A.SHOW_CONTENT);
            } else {
                c3428t2.f41116c.add(0, A.HIDE_CONTENT);
            }
        }
        c3428t2.f41118e = f41121c;
        return c3428t2;
    }

    public static boolean i(CollectionItemView collectionItemView) {
        if (collectionItemView instanceof Playlist) {
            return ((Playlist) collectionItemView).isFavoritesPlaylist();
        }
        return false;
    }

    public static boolean j(Context context) {
        boolean z10 = com.apple.android.medialibrary.library.a.d0() != null && ((com.apple.android.medialibrary.library.a) com.apple.android.medialibrary.library.a.d0()).isReady();
        Objects.toString(context);
        D1.v.e().a().isLoggedIn();
        Qb.a.f15781a.getClass();
        Qb.a.h();
        return (context instanceof MainActivity) && A.b.g() && Qb.a.h() && z10;
    }
}
