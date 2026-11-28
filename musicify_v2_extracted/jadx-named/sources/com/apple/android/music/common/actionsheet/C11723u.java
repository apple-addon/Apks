package com.apple.android.music.common.actionsheet;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import bi.AbstractC10052D;
import bi.C10075n;
import bi.C10077p;
import bi.C10085x;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.MainActivity;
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
import com.apple.android.music.player.EnumC13614O;
import com.apple.android.music.player.fragment.PlayerMainFragment;
import com.apple.android.music.storeapi.model.BagConfig;
import com.apple.android.music.storeapi.model.UserProfile;
import com.apple.android.music.utils.C15564i;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p028B6.EnumC0244a;
import p067D1.C0767v;
import p149Gj.C1708A;
import p150H.C1787a;
import p196J4.C2806x;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p347Qb.C4777a;
import p487Xa.C7754c;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p658gc.C18715d;
import p692ia.C19132a;
import p712ja.C19418a1;
import p712ja.C19441i0;
import p712ja.C19443j0;
import p730k7.C19687e;
import p902ui.C23534e;
import p902ui.C23535f;

/* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C11723u {

    /* JADX INFO: renamed from: a */
    public static final List<InterfaceC11611C> f42311a = Arrays.asList(EnumC11600A.LOVE, EnumC11600A.DISLIKE);

    /* JADX INFO: renamed from: b */
    public static final List<InterfaceC11611C> f42312b = Arrays.asList(EnumC11600A.PLAY_MORE_LIKE_THIS, EnumC11600A.PLAY_LESS_LIKE_THIS);

    /* JADX INFO: renamed from: c */
    public static final EnumC11600A[] f42313c = {EnumC11600A.SHARE_SONG, EnumC11600A.SHARE_ALBUM};

    /* JADX INFO: renamed from: d */
    public static final C19687e f42314d = new C19687e();

    /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.u$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f42315a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f42316b;

        static {
            int[] iArr = new int[TvEpisode.VideoSubType.values().length];
            f42316b = iArr;
            try {
                iArr[TvEpisode.VideoSubType.TRAILER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f42316b[TvEpisode.VideoSubType.EPISODE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f42316b[TvEpisode.VideoSubType.EPISODEBONUS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f42316b[TvEpisode.VideoSubType.SEASONBONUS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f42316b[TvEpisode.VideoSubType.NONE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            int[] iArr2 = new int[SocialProfileStatus.values().length];
            f42315a = iArr2;
            try {
                iArr2[SocialProfileStatus.PROFILE_FOLLOWING.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f42315a[SocialProfileStatus.PROFILE_FOLLOW_REQUESTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f42315a[SocialProfileStatus.PROFILE_NOT_FOLLOWING.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f42315a[SocialProfileStatus.PROFILE_BLOCKED.ordinal()] = 4;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m15947a(CollectionItemView collectionItemView, ArrayList arrayList) {
        C4777a.f15977a.getClass();
        if (C4777a.m7054h()) {
            int likeState = collectionItemView.getLikeState();
            if (likeState == 0 || likeState == 1) {
                arrayList.add(EnumC11600A.FAVORITE_ITEM);
                arrayList.add(EnumC11600A.SUGGEST_LESS);
            } else if (likeState == 2) {
                arrayList.add(EnumC11600A.UNDO_FAVORITE_ITEM);
            } else if (likeState != 3) {
                collectionItemView.getLikeState();
            } else {
                arrayList.add(EnumC11600A.UNDO_SUGGEST_LESS);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m15948b(Context context, CollectionItemView collectionItemView, ArrayList arrayList, C11625J c11625j) {
        if (m15956j(context)) {
            if (m15956j(context) && c11625j != null && c11625j.f41989d) {
                arrayList.add(EnumC11600A.REMOVE_FROM_PLAYLIST);
            }
            if (!collectionItemView.isInLibrary()) {
                if (collectionItemView.isDownloaded()) {
                    arrayList.add(EnumC11600A.REMOVE_DOWNLOAD);
                }
                arrayList.add(EnumC11600A.ADD_TO_LIBRARY);
            } else if (m15955i(collectionItemView)) {
                if (collectionItemView.isDownloaded()) {
                    arrayList.add(EnumC11600A.REMOVE_DOWNLOAD);
                } else {
                    arrayList.add(EnumC11600A.DOWNLOAD);
                }
            } else if (collectionItemView.isDownloaded()) {
                arrayList.add(EnumC11600A.REMOVE);
            } else {
                arrayList.add(EnumC11600A.DOWNLOAD);
                arrayList.add(EnumC11600A.DELETE_FROM_LIBRARY);
            }
            if (collectionItemView.getContentType() == 27 || collectionItemView.getContentType() == 30) {
                return;
            }
            arrayList.add(EnumC11600A.ADD_TO_PLAYLIST);
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m15949c(CollectionItemView collectionItemView, ArrayList arrayList) {
        int contentType = collectionItemView.getContentType();
        if (contentType != 36) {
            switch (contentType) {
                case 1:
                    break;
                case 2:
                    if (!collectionItemView.isPinned()) {
                        arrayList.add(EnumC11600A.PIN_VIDEO);
                    } else {
                        arrayList.add(EnumC11600A.UNPIN_VIDEO);
                    }
                    break;
                case 3:
                case 5:
                    if (!collectionItemView.isPinned()) {
                        arrayList.add(EnumC11600A.PIN_ALBUM);
                    } else {
                        arrayList.add(EnumC11600A.UNPIN_ALBUM);
                    }
                    break;
                case 4:
                    if (!collectionItemView.isPinned()) {
                        arrayList.add(EnumC11600A.PIN_PLAYLIST);
                    } else {
                        arrayList.add(EnumC11600A.UNPIN_PLAYLIST);
                    }
                    break;
                case 6:
                    if (!collectionItemView.isPinned()) {
                        arrayList.add(EnumC11600A.PIN_ARTIST);
                    } else {
                        arrayList.add(EnumC11600A.UNPIN_ARTIST);
                    }
                    break;
                default:
                    collectionItemView.getContentType();
                    break;
            }
            return;
        }
        if (collectionItemView.isPinned()) {
            arrayList.add(EnumC11600A.UNPIN_SONG);
        } else {
            arrayList.add(EnumC11600A.PIN_SONG);
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m15950d(ArrayList arrayList) {
        C2806x c2806x = C19132a.f61314f;
        if (c2806x != null) {
            Bundle bundleM4108g = c2806x.m4108g();
            if (bundleM4108g.getBoolean(MediaSessionConstants.PLAYBACK_STATE_EXTRA_CAN_PREPEND_TO_QUEUE)) {
                arrayList.add(EnumC11600A.PLAY_NEXT);
            }
            if (bundleM4108g.getBoolean(MediaSessionConstants.PLAYBACK_STATE_EXTRA_CAN_ADD_TO_QUEUE_SECTION)) {
                arrayList.add(EnumC11600A.ADD_TO_QUEUE);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m15951e(CollectionItemView collectionItemView, ArrayList arrayList, Boolean bool) {
        List<CollectionItemView> contentItems;
        int contentType = collectionItemView.getContentType();
        if (contentType == 1) {
            if (bool.booleanValue()) {
                arrayList.add(EnumC11600A.REPORT_CONCERN_CREDITS);
                return;
            } else {
                if ((collectionItemView instanceof PlaybackItem) && ((PlaybackItem) collectionItemView).hasLyrics()) {
                    arrayList.add(EnumC11600A.REPORT_CONCERN_LYRICS);
                    return;
                }
                return;
            }
        }
        if (contentType != 4) {
            if (contentType == 6) {
                if (bool.booleanValue()) {
                    arrayList.add(EnumC11600A.REPORT_CONCERN_CREDIT_ARTISTS);
                    return;
                }
                return;
            } else if (contentType != 37) {
                arrayList.add(EnumC11600A.REPORT_A_CONCERN);
                return;
            } else {
                arrayList.add(EnumC11600A.REPORT_CONCERN_PROFILE);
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
            arrayList.add(EnumC11600A.REPORT_CONCERN_PLAYLIST);
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m15952f(Context context, CollectionItemView collectionItemView, ArrayList arrayList, PlayerMainFragment.EnumC13745l enumC13745l) {
        int contentType = collectionItemView.getContentType();
        if (contentType != 14) {
            if (contentType == 30) {
                arrayList.add(EnumC11600A.SHARE_MOVIE);
                return;
            }
            if (contentType == 33) {
                arrayList.add(EnumC11600A.SHARE_SHOW);
                return;
            }
            if (contentType == 37) {
                arrayList.add(EnumC11600A.SHARE_PROFILE);
                return;
            }
            if (contentType == 42) {
                arrayList.add(EnumC11600A.SHARE_SONG);
                C4777a.f15977a.getClass();
                if (C4777a.m7054h() && (collectionItemView instanceof PlaybackItem) && ((PlaybackItem) collectionItemView).hasLyrics()) {
                    C18715d.m24829d().getClass();
                    if (C18715d.m24831f(context)) {
                        BagConfig bagConfigM3016b = C1787a.m3016b();
                        if ((bagConfigM3016b != null ? bagConfigM3016b.getLyricsShareSignaturePrefix() : null) != null) {
                            if (enumC13745l != PlayerMainFragment.EnumC13745l.LYRICS) {
                                arrayList.add(EnumC11600A.LOAD_AND_SHARE_LYRICS);
                                return;
                            } else {
                                arrayList.add(EnumC11600A.SHARE_LYRICS);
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
                arrayList.add(EnumC11600A.SHARE_RECORDL_LABEL);
                return;
            }
            if (contentType == 26) {
                arrayList.add(EnumC11600A.SHARE_SEASON);
                return;
            }
            if (contentType == 27) {
                arrayList.add(EnumC11600A.SHARE_EPISODE);
                return;
            }
            C19687e c19687e = f42314d;
            switch (contentType) {
                case 1:
                    arrayList.add(EnumC11600A.SHARE_SONG);
                    C4777a.f15977a.getClass();
                    if (C4777a.m7054h() && (collectionItemView instanceof PlaybackItem) && ((PlaybackItem) collectionItemView).hasLyrics()) {
                        BagConfig bagConfigM3016b2 = C1787a.m3016b();
                        if ((bagConfigM3016b2 != null ? bagConfigM3016b2.getLyricsShareSignaturePrefix() : null) != null) {
                            if (enumC13745l == PlayerMainFragment.EnumC13745l.LYRICS) {
                                arrayList.add(EnumC11600A.SHARE_LYRICS);
                            } else {
                                arrayList.add(EnumC11600A.LOAD_AND_SHARE_LYRICS);
                            }
                        }
                        break;
                    }
                    break;
                case 2:
                    break;
                case 3:
                    arrayList.add(EnumC11600A.SHARE_ALBUM);
                    if (c19687e.mo26268a() && (collectionItemView instanceof AlbumCollectionItem) && ((AlbumCollectionItem) collectionItemView).getClassicalUrl() != null) {
                        arrayList.add(EnumC11600A.OPEN_IN_CLASSICAL_ROOM);
                        break;
                    }
                    break;
                case 4:
                    if (!(collectionItemView instanceof PlaylistCollectionItem)) {
                        arrayList.add(EnumC11600A.SHARE_PLAYLIST);
                    } else if (((PlaylistCollectionItem) collectionItemView).isShareable() || m15955i(collectionItemView)) {
                        arrayList.add(EnumC11600A.SHARE_PLAYLIST);
                    }
                    break;
                case 5:
                    arrayList.add(EnumC11600A.SHARE_ALBUM);
                    break;
                case 6:
                    arrayList.add(EnumC11600A.SHARE_ARTIST);
                    if (c19687e.mo26268a() && (collectionItemView instanceof ArtistCollectionItem) && ((ArtistCollectionItem) collectionItemView).getClassicalUrl() != null) {
                        arrayList.add(EnumC11600A.OPEN_IN_CLASSICAL_ROOM);
                        break;
                    }
                    break;
                default:
                    switch (contentType) {
                        case 9:
                            arrayList.add(EnumC11600A.SHARE_STATION);
                            break;
                        case 10:
                            arrayList.add(EnumC11600A.SHARE_ACTIVITY);
                            break;
                        case 11:
                            arrayList.add(EnumC11600A.SHARE_CURATOR);
                            break;
                        case 12:
                            arrayList.add(EnumC11600A.SHARE_EDITOR);
                            break;
                        default:
                            collectionItemView.getContentType();
                            break;
                    }
                    break;
            }
            return;
        }
        arrayList.add(EnumC11600A.SHARE_VIDEO);
    }

    /* JADX INFO: renamed from: g */
    public static void m15953g(Context context, CollectionItemView collectionItemView, ArrayList arrayList) {
        if ((context instanceof MainActivity) && C0001b.m7g() && collectionItemView.isAvailable()) {
            arrayList.add(EnumC11600A.CREATE_STATION);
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
    /* JADX INFO: renamed from: h */
    public static C11722t m15954h(Context context, CollectionItemView collectionItemView, CollectionItemView parentItem, boolean z10, boolean z11, InterfaceC11571R0.a aVar, C11625J c11625j, boolean z12) {
        C11722t c11722t;
        C11722t c11722t2;
        int i10;
        PlayerMainFragment.EnumC13745l enumC13745lMo15849c;
        ArrayList arrayList;
        PlayerMainFragment.EnumC13745l enumC13745l;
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
            m15950d(arrayList3);
            m15952f(context, collectionItemView, arrayList3, null);
            c11722t = new C11722t(context, collectionItemView, arrayList3, Collections.EMPTY_LIST);
            c11722t2 = c11722t;
        } else {
            if (contentType != 30) {
                boolean z14 = true;
                if (contentType == 33) {
                    ArrayList arrayList4 = new ArrayList(1);
                    m15952f(context, collectionItemView, arrayList4, null);
                    c11722t = new C11722t(context, collectionItemView, arrayList4, Collections.EMPTY_LIST);
                } else if (contentType == 42) {
                    ArrayList arrayList5 = new ArrayList(3);
                    m15950d(arrayList5);
                    m15952f(context, collectionItemView, arrayList5, null);
                    c11722t = new C11722t(context, collectionItemView, arrayList5, Collections.EMPTY_LIST);
                } else if (contentType == 45) {
                    ArrayList arrayList6 = new ArrayList(3);
                    m15952f(context, collectionItemView, arrayList6, null);
                    c11722t = new C11722t(context, collectionItemView, arrayList6, Collections.EMPTY_LIST);
                } else if (contentType == 26) {
                    ArrayList arrayList7 = new ArrayList(1);
                    m15952f(context, collectionItemView, arrayList7, null);
                    c11722t = new C11722t(context, collectionItemView, arrayList7, Collections.EMPTY_LIST);
                } else if (contentType == 27) {
                    ArrayList arrayList8 = new ArrayList(2);
                    if ((collectionItemView instanceof TvEpisode) && ((i10 = a.f42316b[((TvEpisode) collectionItemView).getVideoSubType().ordinal()]) == 2 || i10 == 3 || i10 == 4 || i10 == 5)) {
                        m15948b(context, collectionItemView, arrayList8, null);
                        m15950d(arrayList8);
                    }
                    m15952f(context, collectionItemView, arrayList8, null);
                    c11722t = new C11722t(context, collectionItemView, arrayList8, Collections.EMPTY_LIST);
                } else if (contentType == 36) {
                    enumC13745lMo15849c = aVar.mo15849c();
                    arrayList = new ArrayList(8);
                    if (collectionItemView.isInLibrary()) {
                        m15949c(collectionItemView, arrayList);
                    }
                    if (collectionItemView.isPlayableContent()) {
                        m15948b(context, collectionItemView, arrayList, c11625j);
                        if (enumC13745lMo15849c == null) {
                            m15950d(arrayList);
                        }
                    } else {
                        if (m15956j(context) && c11625j != null && c11625j.f41989d) {
                            arrayList.add(EnumC11600A.REMOVE_FROM_PLAYLIST);
                        }
                        if (collectionItemView.isInLibrary() && !collectionItemView.isAvailable()) {
                            arrayList.add(EnumC11600A.DELETE_FROM_LIBRARY);
                        }
                    }
                    m15952f(context, collectionItemView, arrayList, enumC13745lMo15849c);
                    if (parentItem != null && parentItem.getContentType() == 9) {
                        m15952f(context, parentItem, arrayList, enumC13745lMo15849c);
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
                            arrayList.add(EnumC11600A.VIEW_SONG_CREDITS);
                        }
                    }
                    enumC13745l = PlayerMainFragment.EnumC13745l.LYRICS;
                    if (enumC13745lMo15849c != enumC13745l || z12) {
                        m15951e(collectionItemView, arrayList, Boolean.valueOf(z12));
                    }
                    if (((parentItem instanceof RadioStation) || !((RadioStation) parentItem).isLiveRadio()) && (collectionItemView instanceof Song) && ((Song) collectionItemView).getPlaybackEndpointType() != 2) {
                        m15953g(context, collectionItemView, arrayList);
                    }
                    if (enumC13745lMo15849c == enumC13745l) {
                        if (aVar.mo15851r()) {
                            bool = C19441i0.f62435s;
                            if (bool != null) {
                                zBooleanValue = bool.booleanValue();
                            } else {
                                C7858c c7858c = C4087Y.f13770a;
                                Boolean bool2 = (Boolean) C4101g.m6222d(ExecutorC7857b.f26834b, new C19443j0(2, null));
                                boolean zBooleanValue2 = bool2.booleanValue();
                                C19441i0.f62435s = bool2;
                                zBooleanValue = zBooleanValue2;
                            }
                            if (zBooleanValue) {
                                if (C19441i0.m25791c() == EnumC13614O.LYRICS) {
                                    arrayList.add(EnumC11600A.HIDE_PRONUNCIATION);
                                } else {
                                    arrayList.add(EnumC11600A.HIDE_ORIGINAL);
                                }
                            } else if (C19441i0.m25791c() == EnumC13614O.LYRICS) {
                                arrayList.add(EnumC11600A.SHOW_PRONUNCIATION);
                            } else {
                                arrayList.add(EnumC11600A.SHOW_ORIGINAL);
                            }
                        }
                        if (aVar.mo15852v()) {
                            if (C19441i0.m25795g()) {
                                arrayList.add(EnumC11600A.HIDE_TRANSLATION);
                            } else {
                                arrayList.add(EnumC11600A.SHOW_TRANSLATION);
                            }
                        }
                    }
                    if (collectionItemView instanceof PlaybackItem) {
                        if (collectionItemView.getContentType() != 1 && (parentItem == null || (parentItem.getContentType() != 3 && parentItem.getContentType() != 4))) {
                            z14 = false;
                        }
                        if (z14 && enumC13745lMo15849c != null) {
                            C4777a.f15977a.getClass();
                            if (C4777a.m7054h()) {
                                arrayList.add(EnumC11600A.SLEEP_TIMER);
                            }
                        }
                    }
                    m15947a(collectionItemView, arrayList);
                    c11722t2 = new C11722t(context, collectionItemView, arrayList, Collections.EMPTY_LIST);
                } else if (contentType != 37) {
                    switch (contentType) {
                        case 1:
                            enumC13745lMo15849c = aVar.mo15849c();
                            arrayList = new ArrayList(8);
                            if (collectionItemView.isInLibrary()) {
                                m15949c(collectionItemView, arrayList);
                            }
                            if (collectionItemView.isPlayableContent()) {
                                m15948b(context, collectionItemView, arrayList, c11625j);
                                if (enumC13745lMo15849c == null) {
                                    m15950d(arrayList);
                                }
                            } else {
                                if (m15956j(context)) {
                                    arrayList.add(EnumC11600A.REMOVE_FROM_PLAYLIST);
                                }
                                if (collectionItemView.isInLibrary()) {
                                    arrayList.add(EnumC11600A.DELETE_FROM_LIBRARY);
                                }
                            }
                            m15952f(context, collectionItemView, arrayList, enumC13745lMo15849c);
                            if (parentItem != null) {
                                m15952f(context, parentItem, arrayList, enumC13745lMo15849c);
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
                                    arrayList.add(EnumC11600A.VIEW_SONG_CREDITS);
                                }
                            }
                            enumC13745l = PlayerMainFragment.EnumC13745l.LYRICS;
                            if (enumC13745lMo15849c != enumC13745l) {
                                m15951e(collectionItemView, arrayList, Boolean.valueOf(z12));
                            } else {
                                m15951e(collectionItemView, arrayList, Boolean.valueOf(z12));
                            }
                            if (parentItem instanceof RadioStation) {
                                m15953g(context, collectionItemView, arrayList);
                            } else {
                                m15953g(context, collectionItemView, arrayList);
                            }
                            if (enumC13745lMo15849c == enumC13745l) {
                                if (aVar.mo15851r()) {
                                    bool = C19441i0.f62435s;
                                    if (bool != null) {
                                        zBooleanValue = bool.booleanValue();
                                    } else {
                                        C7858c c7858c2 = C4087Y.f13770a;
                                        Boolean bool3 = (Boolean) C4101g.m6222d(ExecutorC7857b.f26834b, new C19443j0(2, null));
                                        boolean zBooleanValue3 = bool3.booleanValue();
                                        C19441i0.f62435s = bool3;
                                        zBooleanValue = zBooleanValue3;
                                    }
                                    if (zBooleanValue) {
                                        if (C19441i0.m25791c() == EnumC13614O.LYRICS) {
                                            arrayList.add(EnumC11600A.HIDE_PRONUNCIATION);
                                        } else {
                                            arrayList.add(EnumC11600A.HIDE_ORIGINAL);
                                        }
                                    } else if (C19441i0.m25791c() == EnumC13614O.LYRICS) {
                                        arrayList.add(EnumC11600A.SHOW_PRONUNCIATION);
                                    } else {
                                        arrayList.add(EnumC11600A.SHOW_ORIGINAL);
                                    }
                                }
                                if (aVar.mo15852v()) {
                                    if (C19441i0.m25795g()) {
                                        arrayList.add(EnumC11600A.HIDE_TRANSLATION);
                                    } else {
                                        arrayList.add(EnumC11600A.SHOW_TRANSLATION);
                                    }
                                }
                            }
                            if (collectionItemView instanceof PlaybackItem) {
                                if (collectionItemView.getContentType() != 1) {
                                    z14 = false;
                                }
                                if (z14) {
                                    C4777a.f15977a.getClass();
                                    if (C4777a.m7054h()) {
                                        arrayList.add(EnumC11600A.SLEEP_TIMER);
                                    }
                                }
                            }
                            m15947a(collectionItemView, arrayList);
                            c11722t2 = new C11722t(context, collectionItemView, arrayList, Collections.EMPTY_LIST);
                            break;
                        case 2:
                            if (collectionItemView.isArtistUploadedContent()) {
                                ArrayList arrayList9 = new ArrayList(3);
                                m15950d(arrayList9);
                                m15952f(context, collectionItemView, arrayList9, null);
                                c11722t = new C11722t(context, collectionItemView, arrayList9, Collections.EMPTY_LIST);
                            } else {
                                ArrayList arrayList10 = new ArrayList(6);
                                if (collectionItemView.isInLibrary()) {
                                    m15949c(collectionItemView, arrayList10);
                                }
                                m15948b(context, collectionItemView, arrayList10, c11625j);
                                m15950d(arrayList10);
                                m15952f(context, collectionItemView, arrayList10, null);
                                m15947a(collectionItemView, arrayList10);
                                c11722t = new C11722t(context, collectionItemView, arrayList10, Collections.EMPTY_LIST);
                            }
                            break;
                        case 3:
                        case 5:
                            ArrayList arrayList11 = new ArrayList(7);
                            if (collectionItemView.isInLibrary()) {
                                m15949c(collectionItemView, arrayList11);
                            }
                            m15948b(context, collectionItemView, arrayList11, null);
                            m15950d(arrayList11);
                            m15953g(context, collectionItemView, arrayList11);
                            m15952f(context, collectionItemView, arrayList11, null);
                            m15947a(collectionItemView, arrayList11);
                            c11722t = new C11722t(context, collectionItemView, arrayList11, Collections.EMPTY_LIST);
                            break;
                        case 4:
                            ArrayList arrayList12 = new ArrayList(6);
                            if (z11 && m15956j(context)) {
                                Playlist playlist = (Playlist) collectionItemView;
                                if (!playlist.isSmart() && !playlist.isSmartGenius()) {
                                    z14 = false;
                                }
                                if (playlist.isInLibrary() || m15955i(playlist)) {
                                    arrayList12.add(EnumC11600A.SORT_PLAYLIST);
                                }
                                if (C15564i.m19437t() && !C19418a1.m25765f()) {
                                    if (playlist.isOwner() && !playlist.isCollaborative() && !z14 && !m15955i(playlist)) {
                                        arrayList12.add(EnumC11600A.START_COLLABORATION);
                                    } else if (playlist.isCollaborative() && playlist.containerCollaboratorStatus() > EnumC0244a.NotACollaborator.m508a()) {
                                        arrayList12.add(EnumC11600A.MANAGE_COLLABORATION);
                                    }
                                }
                                if ((playlist.isEditable() || playlist.isOwner()) && !m15955i(playlist)) {
                                    arrayList12.add(EnumC11600A.EDIT_PLAYLIST);
                                }
                            }
                            if (collectionItemView.isInLibrary()) {
                                m15949c(collectionItemView, arrayList12);
                            }
                            m15948b(context, collectionItemView, arrayList12, null);
                            m15950d(arrayList12);
                            m15952f(context, collectionItemView, arrayList12, null);
                            m15951e(collectionItemView, arrayList12, Boolean.FALSE);
                            m15947a(collectionItemView, arrayList12);
                            c11722t = new C11722t(context, collectionItemView, arrayList12, Collections.EMPTY_LIST);
                            break;
                        case 6:
                            ArrayList arrayList13 = new ArrayList(3);
                            if (collectionItemView.isInLibrary() && (collectionItemView instanceof ArtistCollectionItem) && !TextUtils.isEmpty(((ArtistCollectionItem) collectionItemView).getCloudId())) {
                                m15949c(collectionItemView, arrayList13);
                            }
                            if (z12) {
                                if (TextUtils.isDigitsOnly(collectionItemView.getId())) {
                                    arrayList13.add(EnumC11600A.SHOW_ARTIST);
                                    m15953g(context, collectionItemView, arrayList13);
                                }
                                m15951e(collectionItemView, arrayList13, Boolean.TRUE);
                            } else {
                                m15953g(context, collectionItemView, arrayList13);
                                m15952f(context, collectionItemView, arrayList13, null);
                            }
                            m15947a(collectionItemView, arrayList13);
                            c11722t = new C11722t(context, collectionItemView, arrayList13, Collections.EMPTY_LIST);
                            break;
                        default:
                            switch (contentType) {
                                case 9:
                                    PlayerMainFragment.EnumC13745l enumC13745lMo15849c2 = aVar.mo15849c();
                                    ArrayList arrayList14 = new ArrayList(2);
                                    arrayList14.add(EnumC11600A.SHARE_STATION);
                                    if ((collectionItemView instanceof RadioStation) && ((RadioStation) collectionItemView).isLiveRadio() && c11625j != null && c11625j.f41993h != null) {
                                        arrayList14.add(EnumC11600A.LIVE_STATION_VIEW_SCHEDULE);
                                    }
                                    if (enumC13745lMo15849c2 != null && C0001b.m7g()) {
                                        arrayList14.add(EnumC11600A.SLEEP_TIMER);
                                    }
                                    c11722t2 = new C11722t(context, collectionItemView, arrayList14, new ArrayList(2));
                                    break;
                                case 10:
                                    ArrayList arrayList15 = new ArrayList(2);
                                    m15952f(context, collectionItemView, arrayList15, null);
                                    c11722t = new C11722t(context, collectionItemView, arrayList15, Collections.EMPTY_LIST);
                                    break;
                                case 11:
                                case 12:
                                    ArrayList arrayList16 = new ArrayList(3);
                                    m15952f(context, collectionItemView, arrayList16, null);
                                    c11722t = new C11722t(context, collectionItemView, arrayList16, Collections.EMPTY_LIST);
                                    break;
                                default:
                                    switch (contentType) {
                                        case 55:
                                            ArrayList arrayList17 = new ArrayList(1);
                                            arrayList17.add(EnumC11600A.QUERY_CONTEXT_REPORT_A_CONCERN);
                                            c11722t = new C11722t(context, collectionItemView, arrayList17, Collections.EMPTY_LIST);
                                            break;
                                        case 56:
                                            ArrayList arrayList18 = new ArrayList(2);
                                            arrayList18.add(EnumC11600A.EDIT_PINS);
                                            arrayList18.add(EnumC11600A.EDIT_CATEGORIES);
                                            c11722t = new C11722t(context, collectionItemView, arrayList18, Collections.EMPTY_LIST);
                                            break;
                                        case 57:
                                            ArrayList arrayList19 = new ArrayList(5);
                                            arrayList19.add(EnumC11600A.SHARE_CONCERT);
                                            boolean z15 = collectionItemView instanceof Concert;
                                            if (z15) {
                                                Concert concert = (Concert) collectionItemView;
                                                if (concert.getTickets() != null && concert.getTickets().length > 0) {
                                                    arrayList19.add(EnumC11600A.GET_TICKETS_CONCERT);
                                                }
                                            }
                                            arrayList19.add(EnumC11600A.ADD_TO_CALENDAR_CONCERT);
                                            if (z15) {
                                                Concert concert2 = (Concert) collectionItemView;
                                                CollectionItemView artist = concert2.getArtist();
                                                if (concert2.getArtistId() != null) {
                                                    arrayList19.add(EnumC11600A.PLAY_ARTIST_STATION_CONCERT);
                                                }
                                                if (artist != null && artist.getUrl() != null) {
                                                    arrayList19.add(EnumC11600A.GO_TO_ARTIST_CONCERT);
                                                }
                                            }
                                            c11722t = new C11722t(context, collectionItemView, arrayList19, Collections.EMPTY_LIST);
                                            break;
                                        case 58:
                                            ArrayList arrayList20 = new ArrayList(1);
                                            arrayList20.add(EnumC11600A.GET_TICKETS_CONCERT_TITLE);
                                            C19981l.m26525g(parentItem, "parentItem");
                                            boolean z16 = parentItem instanceof Concert;
                                            ?? arrayList21 = C10085x.f36819a;
                                            if (z16 && (tickets = ((Concert) parentItem).getTickets()) != null) {
                                                C23535f c23535f = new C23535f(0, tickets.length - 1, 1);
                                                ArrayList arrayList22 = new ArrayList(C10077p.m14397A(c23535f, 10));
                                                Iterator<Integer> it = c23535f.iterator();
                                                while (((C23534e) it).f78737c) {
                                                    arrayList22.add(new C11612D(((AbstractC10052D) it).mo2110a(), parentItem));
                                                }
                                                arrayList21 = new ArrayList();
                                                for (Object obj : arrayList22) {
                                                    C11612D c11612d = (C11612D) obj;
                                                    CollectionItemView collectionItemView2 = c11612d.f41962a;
                                                    Ticket ticket = (!(collectionItemView2 instanceof Concert) || (tickets2 = ((Concert) collectionItemView2).getTickets()) == null) ? null : (Ticket) C10075n.m14363W(c11612d.f41963b, tickets2);
                                                    String vendor = ticket != null ? ticket.getVendor() : null;
                                                    if (vendor != null && !C1708A.m2860Q(vendor)) {
                                                        arrayList21.add(obj);
                                                    }
                                                }
                                            }
                                            arrayList20.addAll(arrayList21);
                                            c11722t2 = new C11722t(context, collectionItemView, arrayList20, Collections.EMPTY_LIST);
                                            break;
                                        default:
                                            c11722t2 = new C11722t(context, collectionItemView, new ArrayList(0), Collections.EMPTY_LIST);
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                } else {
                    if (collectionItemView.getSocialProfileFollowStatus() == SocialProfileStatus.PROFILE_SELF) {
                        arrayList2 = new ArrayList(2);
                        arrayList2.add(EnumC11600A.EDIT_PROFILE);
                        m15952f(context, collectionItemView, arrayList2, null);
                    } else {
                        boolean z17 = collectionItemView instanceof SocialProfile;
                        boolean z18 = z17 && !((SocialProfile) collectionItemView).isLightProfile;
                        ArrayList arrayList23 = new ArrayList(4);
                        int i11 = a.f42315a[collectionItemView.getSocialProfileFollowStatus().ordinal()];
                        if (i11 != 1) {
                            if (i11 != 2) {
                                if (i11 != 3) {
                                    if (i11 == 4) {
                                        arrayList23.add(EnumC11600A.UNBLOCK);
                                    } else if (z18) {
                                        arrayList23.add(EnumC11600A.FOLLOW_PROFILE);
                                    }
                                } else if (z18) {
                                    arrayList23.add(EnumC11600A.FOLLOW_PROFILE);
                                }
                            } else if (z18) {
                                arrayList23.add(EnumC11600A.CANCEL_FOLLOW_REQUEST);
                            }
                        } else if (z18) {
                            arrayList23.add(EnumC11600A.UNFOLLOW_PROFILE);
                        }
                        m15952f(context, collectionItemView, arrayList23, null);
                        if (collectionItemView.getSocialProfileFollowStatus() != SocialProfileStatus.PROFILE_BLOCKED) {
                            if (z17 && ((SocialProfile) collectionItemView).getReverseFollowState() == SocialProfileStatus.PROFILE_FOLLOWING) {
                                arrayList23.add(EnumC11600A.REMOVE_USER);
                            } else {
                                UserProfile userProfileM10235c = C7754c.m10235c();
                                String socialProfileId = userProfileM10235c != null ? userProfileM10235c.getSocialProfileId() : null;
                                String str = ((SocialProfile) collectionItemView).socialProfileId;
                                if (str != null && !str.equals(socialProfileId)) {
                                    arrayList23.add(EnumC11600A.BLOCK);
                                }
                            }
                        }
                        m15951e(collectionItemView, arrayList23, Boolean.FALSE);
                        arrayList2 = arrayList23;
                    }
                    c11722t = new C11722t(context, collectionItemView, arrayList2, Collections.EMPTY_LIST);
                }
            } else {
                ArrayList arrayList24 = new ArrayList(2);
                m15948b(context, collectionItemView, arrayList24, null);
                m15950d(arrayList24);
                m15952f(context, collectionItemView, arrayList24, null);
                c11722t = new C11722t(context, collectionItemView, arrayList24, Collections.EMPTY_LIST);
            }
            c11722t2 = c11722t;
        }
        if (z10) {
            if (collectionItemView.isHiddenOnSocialProfile()) {
                c11722t2.f42308c.add(0, EnumC11600A.SHOW_CONTENT);
            } else {
                c11722t2.f42308c.add(0, EnumC11600A.HIDE_CONTENT);
            }
        }
        c11722t2.f42310e = f42313c;
        return c11722t2;
    }

    /* JADX INFO: renamed from: i */
    public static boolean m15955i(CollectionItemView collectionItemView) {
        if (collectionItemView instanceof Playlist) {
            return ((Playlist) collectionItemView).isFavoritesPlaylist();
        }
        return false;
    }

    /* JADX INFO: renamed from: j */
    public static boolean m15956j(Context context) {
        boolean z10 = C10503a.m15114d0() != null && ((C10503a) C10503a.m15114d0()).isReady();
        Objects.toString(context);
        C0767v.m1394e().m26791a().isLoggedIn();
        C4777a.f15977a.getClass();
        C4777a.m7054h();
        return (context instanceof MainActivity) && C0001b.m7g() && C4777a.m7054h() && z10;
    }
}
