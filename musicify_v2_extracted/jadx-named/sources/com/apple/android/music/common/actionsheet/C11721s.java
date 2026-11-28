package com.apple.android.music.common.actionsheet;

import android.view.View;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.commerce.fragments.C11378b;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.download.EnumC12368g;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.medialibrary.actions.RemoveFromLibraryMLAction;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.model.BasePlaybackItem;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.PlaylistCollectionItem;
import com.apple.android.music.settings.services.MediaTransferService;
import java.util.ArrayList;
import java.util.Objects;
import kotlin.jvm.internal.C19981l;
import p118F9.C1369o;
import p177I6.C2282P;
import p712ja.C19374E0;
import p712ja.C19412Y;

/* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C11721s {
    /* JADX INFO: renamed from: a */
    public static final int m15939a(int i10, int i11, int i12, int i13) {
        C19412Y c19412y = C19412Y.f62180a;
        c19412y.getClass();
        C19374E0 c19374e0M25741j = C19412Y.m25741j();
        MediaLibrary.EnumC10497b enumC10497b = C19412Y.f62167C;
        int iIntValue = ((Number) c19374e0M25741j.m25679d(C19412Y.f62166B, Integer.valueOf(enumC10497b.ordinal()))).intValue();
        MediaLibrary.EnumC10497b[] enumC10497bArrValues = MediaLibrary.EnumC10497b.values();
        if (iIntValue >= 0 && iIntValue < enumC10497bArrValues.length) {
            enumC10497b = enumC10497bArrValues[iIntValue];
        }
        boolean z10 = enumC10497b == MediaLibrary.EnumC10497b.AddToPlaylistBehaviorAddToLibrary;
        c19412y.getClass();
        C19374E0 c19374e0M25741j2 = C19412Y.m25741j();
        MediaLibrary.EnumC10496a enumC10496a = C19412Y.f62169E;
        int iIntValue2 = ((Number) c19374e0M25741j2.m25679d(C19412Y.f62168D, Integer.valueOf(enumC10496a.ordinal()))).intValue();
        MediaLibrary.EnumC10496a[] enumC10496aArrValues = MediaLibrary.EnumC10496a.values();
        if (iIntValue2 >= 0 && iIntValue2 < enumC10496aArrValues.length) {
            enumC10496a = enumC10496aArrValues[iIntValue2];
        }
        boolean z11 = enumC10496a == MediaLibrary.EnumC10496a.AddToFavoritesBehaviorAddToLibrary;
        if (z10 && z11) {
            return i13;
        }
        if (z11) {
            return i12;
        }
        return z10 ? i11 : i10;
    }

    /* JADX INFO: renamed from: b */
    public static int m15940b(BaseContentItem baseContentItem, int i10, int i11, int i12) {
        if (baseContentItem instanceof PlaylistCollectionItem) {
            PlaylistCollectionItem playlistCollectionItem = (PlaylistCollectionItem) baseContentItem;
            if (playlistCollectionItem.isCollaborative()) {
                return playlistCollectionItem.isOwner() ? i10 : i11;
            }
        }
        return i12;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x004c  */
    /* JADX WARN: Code duplicated, block: B:21:0x005e  */
    /* JADX WARN: Code duplicated, block: B:22:0x0063  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:40:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:41:0x00bc  */
    /* JADX INFO: renamed from: c */
    public static String m15941c(BaseActivity baseActivity, BaseContentItem baseContentItem, boolean z10) {
        int iM15939a;
        if (z10) {
            int contentType = baseContentItem.getContentType();
            iM15939a = R.string.delete_confirmation_dialog_message_downloaded_song;
            if (contentType == 1) {
                iM15939a = m15939a(R.string.delete_confirmation_dialog_message_downloaded_song, R.string.delete_confirmation_dialog_message_downloaded_song_playlists, R.string.delete_confirmation_dialog_message_downloaded_song_favorites, R.string.delete_confirmation_dialog_message_downloaded_song_favorites_playlists);
            } else if (contentType == 2) {
                iM15939a = R.string.delete_confirmation_dialog_message_downloaded_video;
            } else if (contentType == 3) {
                iM15939a = m15939a(R.string.delete_confirmation_dialog_message_downloaded_album, R.string.delete_confirmation_dialog_message_downloaded_album_playlists, R.string.delete_confirmation_dialog_message_downloaded_album_favorites, R.string.delete_confirmation_dialog_message_downloaded_album_favorites_playlists);
            } else if (contentType == 4) {
                iM15939a = m15940b(baseContentItem, R.string.delete_confirmation_dialog_message_downloaded_collaborative_playlist_host, R.string.delete_confirmation_dialog_message_downloaded_collaborative_playlist_collaborator, R.string.delete_confirmation_dialog_message_downloaded_playlist);
            } else if (contentType == 5) {
                iM15939a = m15939a(R.string.delete_confirmation_dialog_message_downloaded_album, R.string.delete_confirmation_dialog_message_downloaded_album_playlists, R.string.delete_confirmation_dialog_message_downloaded_album_favorites, R.string.delete_confirmation_dialog_message_downloaded_album_favorites_playlists);
            } else if (contentType == 14) {
                iM15939a = R.string.delete_confirmation_dialog_message_downloaded_video;
            } else if (contentType == 27) {
                iM15939a = R.string.delete_confirmation_dialog_message_downloaded_tv_episode;
            } else if (contentType == 30) {
                iM15939a = R.string.delete_confirmation_dialog_message_downloaded_tv_movie;
            } else if (contentType == 33) {
                iM15939a = R.string.delete_confirmation_dialog_message_downloaded_tv_show;
            } else if (contentType == 42) {
                iM15939a = m15939a(R.string.delete_confirmation_dialog_message_downloaded_song, R.string.delete_confirmation_dialog_message_downloaded_song_playlists, R.string.delete_confirmation_dialog_message_downloaded_song_favorites, R.string.delete_confirmation_dialog_message_downloaded_song_favorites_playlists);
            }
        } else {
            int contentType2 = baseContentItem.getContentType();
            iM15939a = R.string.delete_confirmation_dialog_message_song;
            if (contentType2 == 1) {
                iM15939a = m15939a(R.string.delete_confirmation_dialog_message_song, R.string.delete_confirmation_dialog_message_song_playlists, R.string.delete_confirmation_dialog_message_song_favorites, R.string.delete_confirmation_dialog_message_song_favorites_playlists);
            } else if (contentType2 == 2) {
                iM15939a = R.string.delete_confirmation_dialog_message_video;
            } else if (contentType2 == 3) {
                iM15939a = m15939a(R.string.delete_from_library_confirmation_message_album, R.string.delete_from_library_confirmation_message_album_playlists, R.string.delete_from_library_confirmation_message_album_favorites, R.string.delete_from_library_confirmation_message_album_favorites_playlists);
            } else if (contentType2 == 4) {
                iM15939a = m15940b(baseContentItem, R.string.delete_collab_pl_host_msg, R.string.delete_collab_pl_collaborator_msg, R.string.delete_from_library_confirmation_message_playlist);
            } else if (contentType2 == 5) {
                iM15939a = m15939a(R.string.delete_from_library_confirmation_message_album, R.string.delete_from_library_confirmation_message_album_playlists, R.string.delete_from_library_confirmation_message_album_favorites, R.string.delete_from_library_confirmation_message_album_favorites_playlists);
            } else if (contentType2 == 14) {
                iM15939a = R.string.delete_confirmation_dialog_message_video;
            } else if (contentType2 == 27) {
                iM15939a = R.string.delete_confirmation_dialog_message_tv_episode;
            } else if (contentType2 == 30) {
                iM15939a = R.string.delete_confirmation_dialog_message_tv_movie;
            } else if (contentType2 == 33) {
                iM15939a = R.string.delete_confirmation_dialog_message_tv_show;
            } else if (contentType2 == 42) {
                iM15939a = m15939a(R.string.delete_confirmation_dialog_message_song, R.string.delete_confirmation_dialog_message_song_playlists, R.string.delete_confirmation_dialog_message_song_favorites, R.string.delete_confirmation_dialog_message_song_favorites_playlists);
            }
        }
        String string = baseActivity.getString(iM15939a);
        C19981l.m26524f(string, "getString(...)");
        return string;
    }

    /* JADX INFO: renamed from: d */
    public static final void m15942d(BaseContentItem item, C11625J c11625j) {
        C19981l.m26525g(item, "item");
        if (c11625j == null) {
            if (C1369o.m2322s(item)) {
                RemoveFromLibraryMLAction removeFromLibraryMLAction = new RemoveFromLibraryMLAction(item);
                removeFromLibraryMLAction.f2833c = false;
                removeFromLibraryMLAction.f2836f = -1;
                removeFromLibraryMLAction.mo1470d();
                return;
            }
            return;
        }
        if (c11625j.f41987b != -1) {
            if (C1369o.m2322s(item)) {
                RemoveFromLibraryMLAction removeFromLibraryMLAction2 = new RemoveFromLibraryMLAction(item);
                removeFromLibraryMLAction2.f2833c = false;
                removeFromLibraryMLAction2.f2836f = c11625j.f41990e;
                removeFromLibraryMLAction2.mo1470d();
                return;
            }
            return;
        }
        if (C1369o.m2322s(item)) {
            RemoveFromLibraryMLAction removeFromLibraryMLAction3 = new RemoveFromLibraryMLAction(item);
            removeFromLibraryMLAction3.f2833c = false;
            removeFromLibraryMLAction3.f2836f = -1;
            removeFromLibraryMLAction3.mo1470d();
        }
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00f7  */
    /* JADX INFO: renamed from: e */
    public static final void m15943e(final BaseActivity activity, final BaseContentItem item, final boolean z10, final C11625J c11625j, final boolean z11, boolean z12) {
        String string;
        String strM15941c;
        String str;
        C19981l.m26525g(activity, "activity");
        C19981l.m26525g(item, "item");
        boolean z13 = item instanceof PlaylistCollectionItem;
        boolean z14 = z13 && ((PlaylistCollectionItem) item).isFavoritesPlaylist();
        boolean z15 = item.isDownloaded() && !z12;
        if ((item.isDownloaded() || z14) && MediaTransferService.f50588f == MediaTransferService.EnumC14813b.ONGOING) {
            int i10 = MediaTransferService.f50587e == EnumC12368g.SDCARD ? R.string.move_offline_assets_to_sdcard_while_removing_alert_message : R.string.move_offline_assets_to_device_while_removing_alert_message;
            C11378b.c cVar = new C11378b.c();
            cVar.f41406a = activity.getString(R.string.move_offline_assets_while_removing_alert_title);
            cVar.f41407b = activity.getString(i10);
            activity.mo15647l0(cVar);
            return;
        }
        if (z14) {
            ArrayList<C11378b.d> arrayList = new ArrayList<>(2);
            arrayList.add(new C11378b.d(activity.getString(R.string.remove_from_device), new View.OnClickListener() { // from class: com.apple.android.music.common.actionsheet.r
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    BaseContentItem baseContentItem = item;
                    baseContentItem.setDownloaded(false);
                    EnumC13331b.m16901H(activity, baseContentItem);
                    C1369o.m2329z(baseContentItem, z10);
                }
            }));
            C11378b.c cVarM3638d = C2282P.m3638d(arrayList, new C11378b.d(activity.getString(R.string.cancel), null));
            cVarM3638d.f41407b = activity.getString(R.string.remove_downloads_confirmation_message_favorite_playlist);
            cVarM3638d.f41408c = arrayList;
            cVarM3638d.f41409d = true;
            C11378b.e eVar = C11378b.e.HORIZONTAL;
            if (eVar != null) {
                cVarM3638d.f41411f = eVar;
            }
            activity.mo15647l0(cVarM3638d);
            return;
        }
        ArrayList<C11378b.d> arrayList2 = new ArrayList<>(3);
        C11378b.e eVar2 = C11378b.e.HORIZONTAL;
        if (z15) {
            strM15941c = m15941c(activity, item, z15);
            eVar2 = C11378b.e.VERTICAL;
            boolean z16 = item.getContentType() == 3 || item.getContentType() == 5;
            int i11 = R.string.remove_downloads_collaborativepl;
            if (!z16 && item.getContentType() != 1 && item.getContentType() != 42) {
                if (item.getContentType() == 4) {
                    if (!z13 || !((PlaylistCollectionItem) item).isCollaborative()) {
                        i11 = R.string.remove_downloads;
                    }
                } else if (item.getContentType() == 33) {
                    i11 = R.string.remove_downloads;
                } else {
                    i11 = R.string.remove_from_device;
                }
            }
            String string2 = activity.getString(i11);
            C19981l.m26524f(string2, "getString(...)");
            C11378b.d dVar = new C11378b.d(string2, new View.OnClickListener() { // from class: com.apple.android.music.common.actionsheet.o
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    BaseContentItem baseContentItem = item;
                    baseContentItem.setDownloaded(false);
                    EnumC13331b.m16901H(activity, baseContentItem);
                    C1369o.m2329z(baseContentItem, z10);
                }
            });
            dVar.f41414c = Integer.valueOf(activity.getColor(R.color.system_red));
            arrayList2.add(dVar);
            C11378b.d dVar2 = new C11378b.d(activity.getString(R.string.delete_from_library), new View.OnClickListener() { // from class: com.apple.android.music.common.actionsheet.p
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    BaseContentItem baseContentItem = item;
                    BasePlaybackItem basePlaybackItem = baseContentItem instanceof BasePlaybackItem ? (BasePlaybackItem) baseContentItem : null;
                    BaseActivity baseActivity = activity;
                    C11625J c11625j2 = c11625j;
                    boolean z17 = z11;
                    if (basePlaybackItem != null && basePlaybackItem.getPlaybackEndpointType() == 2) {
                        C11663e.m15921C0(c11625j2, baseActivity, baseContentItem, z17);
                        return;
                    }
                    baseContentItem.setInLibrary(false);
                    if (z17) {
                        EnumC13331b.m16907N(baseActivity, baseContentItem);
                    } else {
                        EnumC13331b.m16901H(baseActivity, baseContentItem);
                    }
                    C11721s.m15942d(baseContentItem, c11625j2);
                }
            });
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
            dVar2.f41414c = Integer.valueOf(AppleMusicApplication.C10541a.m15193a().getColor(R.color.system_red));
            arrayList2.add(dVar2);
            arrayList2.add(new C11378b.d(activity.getString(R.string.cancel), null));
            str = null;
        } else {
            boolean z17 = item.getContentType() == 1 || item.getContentType() == 42;
            if (z13 && ((PlaylistCollectionItem) item).isCollaborative()) {
                string = activity.getString(m15940b(item, R.string.delete_collab_pl_host_title, R.string.delete_collab_pl_collaborator_title, R.string.delete_confirmation_dialog_title));
                C19981l.m26524f(string, "getString(...)");
            } else {
                string = (z17 || item.getContentType() == 3 || item.getContentType() == 5) ? null : activity.getString(R.string.delete_confirmation_dialog_title);
            }
            strM15941c = m15941c(activity, item, z15);
            C11378b.d dVar3 = new C11378b.d(activity.getString(R.string.cancel), null);
            C11378b.d dVar4 = new C11378b.d(activity.getString(R.string.delete_from_library), new View.OnClickListener() { // from class: com.apple.android.music.common.actionsheet.q
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    BaseContentItem baseContentItem = item;
                    BasePlaybackItem basePlaybackItem = baseContentItem instanceof BasePlaybackItem ? (BasePlaybackItem) baseContentItem : null;
                    BaseActivity baseActivity = activity;
                    C11625J c11625j2 = c11625j;
                    boolean z18 = z11;
                    if (basePlaybackItem != null && basePlaybackItem.getPlaybackEndpointType() == 2) {
                        C11663e.m15921C0(c11625j2, baseActivity, baseContentItem, z18);
                        return;
                    }
                    baseContentItem.setInLibrary(false);
                    if (z18) {
                        EnumC13331b.m16907N(baseActivity, baseContentItem);
                    } else {
                        EnumC13331b.m16901H(baseActivity, baseContentItem);
                    }
                    C11721s.m15942d(baseContentItem, c11625j2);
                }
            });
            AppleMusicApplication appleMusicApplication2 = AppleMusicApplication.f38470Q;
            dVar4.f41414c = Integer.valueOf(AppleMusicApplication.C10541a.m15193a().getColor(R.color.system_red));
            arrayList2.add(dVar4);
            arrayList2.add(dVar3);
            str = string;
        }
        C11378b.c cVar2 = new C11378b.c();
        cVar2.f41406a = str;
        cVar2.f41407b = strM15941c;
        cVar2.f41408c = arrayList2;
        cVar2.f41409d = true;
        if (eVar2 != null) {
            cVar2.f41411f = eVar2;
        }
        activity.mo15647l0(cVar2);
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ void m15944f(BaseActivity baseActivity, BaseContentItem baseContentItem, boolean z10, boolean z11, int i10) {
        if ((i10 & 16) != 0) {
            z11 = false;
        }
        m15943e(baseActivity, baseContentItem, z10, null, z11, false);
    }

    /* JADX INFO: renamed from: g */
    public static final boolean m15945g(BaseActivity baseActivity, MediaEntity mediaEntity, boolean z10, boolean z11) {
        CollectionItemView collectionItemView = mediaEntity != null ? mediaEntity.toCollectionItemView(null, false) : null;
        BaseContentItem baseContentItem = collectionItemView instanceof BaseContentItem ? (BaseContentItem) collectionItemView : null;
        if (baseActivity != null && baseContentItem != null) {
            m15944f(baseActivity, baseContentItem, z10, z11, 32);
            return true;
        }
        Objects.toString(baseActivity);
        Objects.toString(baseContentItem);
        return false;
    }
}
