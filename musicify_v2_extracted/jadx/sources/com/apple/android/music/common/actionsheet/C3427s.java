package com.apple.android.music.common.actionsheet;

import android.view.View;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.commerce.fragments.C3368b;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.medialibrary.actions.RemoveFromLibraryMLAction;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.model.BasePlaybackItem;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.PlaylistCollectionItem;
import com.apple.android.music.settings.services.MediaTransferService;
import java.util.ArrayList;
import java.util.Objects;
import p202ja.E0;

/* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3427s {
    public static final int a(int i10, int i11, int i12, int i13) {
        p202ja.Y y10 = p202ja.Y.f60604a;
        y10.getClass();
        E0 e0J = p202ja.Y.j();
        MediaLibrary.b bVar = p202ja.Y.f60591C;
        int iIntValue = ((Number) e0J.d(p202ja.Y.f60590B, Integer.valueOf(bVar.ordinal()))).intValue();
        MediaLibrary.b[] bVarArrValues = MediaLibrary.b.values();
        if (iIntValue >= 0 && iIntValue < bVarArrValues.length) {
            bVar = bVarArrValues[iIntValue];
        }
        boolean z10 = bVar == MediaLibrary.b.AddToPlaylistBehaviorAddToLibrary;
        y10.getClass();
        E0 e0J2 = p202ja.Y.j();
        MediaLibrary.a aVar = p202ja.Y.f60593E;
        int iIntValue2 = ((Number) e0J2.d(p202ja.Y.f60592D, Integer.valueOf(aVar.ordinal()))).intValue();
        MediaLibrary.a[] aVarArrValues = MediaLibrary.a.values();
        if (iIntValue2 >= 0 && iIntValue2 < aVarArrValues.length) {
            aVar = aVarArrValues[iIntValue2];
        }
        boolean z11 = aVar == MediaLibrary.a.AddToFavoritesBehaviorAddToLibrary;
        if (z10 && z11) {
            return i13;
        }
        if (z11) {
            return i12;
        }
        return z10 ? i11 : i10;
    }

    public static int b(BaseContentItem baseContentItem, int i10, int i11, int i12) {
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
    public static String c(BaseActivity baseActivity, BaseContentItem baseContentItem, boolean z10) {
        int iA;
        if (z10) {
            int contentType = baseContentItem.getContentType();
            iA = R.string.delete_confirmation_dialog_message_downloaded_song;
            if (contentType == 1) {
                iA = a(R.string.delete_confirmation_dialog_message_downloaded_song, R.string.delete_confirmation_dialog_message_downloaded_song_playlists, R.string.delete_confirmation_dialog_message_downloaded_song_favorites, R.string.delete_confirmation_dialog_message_downloaded_song_favorites_playlists);
            } else if (contentType == 2) {
                iA = R.string.delete_confirmation_dialog_message_downloaded_video;
            } else if (contentType == 3) {
                iA = a(R.string.delete_confirmation_dialog_message_downloaded_album, R.string.delete_confirmation_dialog_message_downloaded_album_playlists, R.string.delete_confirmation_dialog_message_downloaded_album_favorites, R.string.delete_confirmation_dialog_message_downloaded_album_favorites_playlists);
            } else if (contentType == 4) {
                iA = b(baseContentItem, R.string.delete_confirmation_dialog_message_downloaded_collaborative_playlist_host, R.string.delete_confirmation_dialog_message_downloaded_collaborative_playlist_collaborator, R.string.delete_confirmation_dialog_message_downloaded_playlist);
            } else if (contentType == 5) {
                iA = a(R.string.delete_confirmation_dialog_message_downloaded_album, R.string.delete_confirmation_dialog_message_downloaded_album_playlists, R.string.delete_confirmation_dialog_message_downloaded_album_favorites, R.string.delete_confirmation_dialog_message_downloaded_album_favorites_playlists);
            } else if (contentType == 14) {
                iA = R.string.delete_confirmation_dialog_message_downloaded_video;
            } else if (contentType == 27) {
                iA = R.string.delete_confirmation_dialog_message_downloaded_tv_episode;
            } else if (contentType == 30) {
                iA = R.string.delete_confirmation_dialog_message_downloaded_tv_movie;
            } else if (contentType == 33) {
                iA = R.string.delete_confirmation_dialog_message_downloaded_tv_show;
            } else if (contentType == 42) {
                iA = a(R.string.delete_confirmation_dialog_message_downloaded_song, R.string.delete_confirmation_dialog_message_downloaded_song_playlists, R.string.delete_confirmation_dialog_message_downloaded_song_favorites, R.string.delete_confirmation_dialog_message_downloaded_song_favorites_playlists);
            }
        } else {
            int contentType2 = baseContentItem.getContentType();
            iA = R.string.delete_confirmation_dialog_message_song;
            if (contentType2 == 1) {
                iA = a(R.string.delete_confirmation_dialog_message_song, R.string.delete_confirmation_dialog_message_song_playlists, R.string.delete_confirmation_dialog_message_song_favorites, R.string.delete_confirmation_dialog_message_song_favorites_playlists);
            } else if (contentType2 == 2) {
                iA = R.string.delete_confirmation_dialog_message_video;
            } else if (contentType2 == 3) {
                iA = a(R.string.delete_from_library_confirmation_message_album, R.string.delete_from_library_confirmation_message_album_playlists, R.string.delete_from_library_confirmation_message_album_favorites, R.string.delete_from_library_confirmation_message_album_favorites_playlists);
            } else if (contentType2 == 4) {
                iA = b(baseContentItem, R.string.delete_collab_pl_host_msg, R.string.delete_collab_pl_collaborator_msg, R.string.delete_from_library_confirmation_message_playlist);
            } else if (contentType2 == 5) {
                iA = a(R.string.delete_from_library_confirmation_message_album, R.string.delete_from_library_confirmation_message_album_playlists, R.string.delete_from_library_confirmation_message_album_favorites, R.string.delete_from_library_confirmation_message_album_favorites_playlists);
            } else if (contentType2 == 14) {
                iA = R.string.delete_confirmation_dialog_message_video;
            } else if (contentType2 == 27) {
                iA = R.string.delete_confirmation_dialog_message_tv_episode;
            } else if (contentType2 == 30) {
                iA = R.string.delete_confirmation_dialog_message_tv_movie;
            } else if (contentType2 == 33) {
                iA = R.string.delete_confirmation_dialog_message_tv_show;
            } else if (contentType2 == 42) {
                iA = a(R.string.delete_confirmation_dialog_message_song, R.string.delete_confirmation_dialog_message_song_playlists, R.string.delete_confirmation_dialog_message_song_favorites, R.string.delete_confirmation_dialog_message_song_favorites_playlists);
            }
        }
        String string = baseActivity.getString(iA);
        kotlin.jvm.internal.l.f(string, "getString(...)");
        return string;
    }

    public static final void d(BaseContentItem item, J j10) {
        kotlin.jvm.internal.l.g(item, "item");
        if (j10 == null) {
            if (F9.o.s(item)) {
                RemoveFromLibraryMLAction removeFromLibraryMLAction = new RemoveFromLibraryMLAction(item);
                removeFromLibraryMLAction.f2831c = false;
                removeFromLibraryMLAction.f2834f = -1;
                removeFromLibraryMLAction.d();
                return;
            }
            return;
        }
        if (j10.f40797b != -1) {
            if (F9.o.s(item)) {
                RemoveFromLibraryMLAction removeFromLibraryMLAction2 = new RemoveFromLibraryMLAction(item);
                removeFromLibraryMLAction2.f2831c = false;
                removeFromLibraryMLAction2.f2834f = j10.f40800e;
                removeFromLibraryMLAction2.d();
                return;
            }
            return;
        }
        if (F9.o.s(item)) {
            RemoveFromLibraryMLAction removeFromLibraryMLAction3 = new RemoveFromLibraryMLAction(item);
            removeFromLibraryMLAction3.f2831c = false;
            removeFromLibraryMLAction3.f2834f = -1;
            removeFromLibraryMLAction3.d();
        }
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00f7  */
    public static final void e(final BaseActivity activity, final BaseContentItem item, final boolean z10, final J j10, final boolean z11, boolean z12) {
        String string;
        String strC;
        String str;
        kotlin.jvm.internal.l.g(activity, "activity");
        kotlin.jvm.internal.l.g(item, "item");
        boolean z13 = item instanceof PlaylistCollectionItem;
        boolean z14 = z13 && ((PlaylistCollectionItem) item).isFavoritesPlaylist();
        boolean z15 = item.isDownloaded() && !z12;
        if ((item.isDownloaded() || z14) && MediaTransferService.f49220f == MediaTransferService.b.ONGOING) {
            int i10 = MediaTransferService.f49219e == com.apple.android.music.download.g.SDCARD ? R.string.move_offline_assets_to_sdcard_while_removing_alert_message : R.string.move_offline_assets_to_device_while_removing_alert_message;
            C3368b.c cVar = new C3368b.c();
            cVar.f40223a = activity.getString(R.string.move_offline_assets_while_removing_alert_title);
            cVar.f40224b = activity.getString(i10);
            activity.l0(cVar);
            return;
        }
        if (z14) {
            ArrayList<C3368b.d> arrayList = new ArrayList<>(2);
            arrayList.add(new C3368b.d(activity.getString(R.string.remove_from_device), new View.OnClickListener() { // from class: com.apple.android.music.common.actionsheet.r
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    BaseContentItem baseContentItem = item;
                    baseContentItem.setDownloaded(false);
                    com.apple.android.music.metrics.b.H(activity, baseContentItem);
                    F9.o.z(baseContentItem, z10);
                }
            }));
            C3368b.c cVarD = I6.P.d(arrayList, new C3368b.d(activity.getString(R.string.cancel), null));
            cVarD.f40224b = activity.getString(R.string.remove_downloads_confirmation_message_favorite_playlist);
            cVarD.f40225c = arrayList;
            cVarD.f40226d = true;
            C3368b.e eVar = C3368b.e.HORIZONTAL;
            if (eVar != null) {
                cVarD.f40228f = eVar;
            }
            activity.l0(cVarD);
            return;
        }
        ArrayList<C3368b.d> arrayList2 = new ArrayList<>(3);
        C3368b.e eVar2 = C3368b.e.HORIZONTAL;
        if (z15) {
            strC = c(activity, item, z15);
            eVar2 = C3368b.e.VERTICAL;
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
            kotlin.jvm.internal.l.f(string2, "getString(...)");
            C3368b.d dVar = new C3368b.d(string2, new View.OnClickListener() { // from class: com.apple.android.music.common.actionsheet.o
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    BaseContentItem baseContentItem = item;
                    baseContentItem.setDownloaded(false);
                    com.apple.android.music.metrics.b.H(activity, baseContentItem);
                    F9.o.z(baseContentItem, z10);
                }
            });
            dVar.f40231c = Integer.valueOf(activity.getColor(R.color.system_red));
            arrayList2.add(dVar);
            C3368b.d dVar2 = new C3368b.d(activity.getString(R.string.delete_from_library), new View.OnClickListener() { // from class: com.apple.android.music.common.actionsheet.p
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    BaseContentItem baseContentItem = item;
                    BasePlaybackItem basePlaybackItem = baseContentItem instanceof BasePlaybackItem ? (BasePlaybackItem) baseContentItem : null;
                    BaseActivity baseActivity = activity;
                    J j11 = j10;
                    boolean z17 = z11;
                    if (basePlaybackItem != null && basePlaybackItem.getPlaybackEndpointType() == 2) {
                        C3413e.C0(j11, baseActivity, baseContentItem, z17);
                        return;
                    }
                    baseContentItem.setInLibrary(false);
                    if (z17) {
                        com.apple.android.music.metrics.b.N(baseActivity, baseContentItem);
                    } else {
                        com.apple.android.music.metrics.b.H(baseActivity, baseContentItem);
                    }
                    C3427s.d(baseContentItem, j11);
                }
            });
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
            dVar2.f40231c = Integer.valueOf(AppleMusicApplication.a.a().getColor(R.color.system_red));
            arrayList2.add(dVar2);
            arrayList2.add(new C3368b.d(activity.getString(R.string.cancel), null));
            str = null;
        } else {
            boolean z17 = item.getContentType() == 1 || item.getContentType() == 42;
            if (z13 && ((PlaylistCollectionItem) item).isCollaborative()) {
                string = activity.getString(b(item, R.string.delete_collab_pl_host_title, R.string.delete_collab_pl_collaborator_title, R.string.delete_confirmation_dialog_title));
                kotlin.jvm.internal.l.f(string, "getString(...)");
            } else {
                string = (z17 || item.getContentType() == 3 || item.getContentType() == 5) ? null : activity.getString(R.string.delete_confirmation_dialog_title);
            }
            strC = c(activity, item, z15);
            C3368b.d dVar3 = new C3368b.d(activity.getString(R.string.cancel), null);
            C3368b.d dVar4 = new C3368b.d(activity.getString(R.string.delete_from_library), new View.OnClickListener() { // from class: com.apple.android.music.common.actionsheet.q
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    BaseContentItem baseContentItem = item;
                    BasePlaybackItem basePlaybackItem = baseContentItem instanceof BasePlaybackItem ? (BasePlaybackItem) baseContentItem : null;
                    BaseActivity baseActivity = activity;
                    J j11 = j10;
                    boolean z18 = z11;
                    if (basePlaybackItem != null && basePlaybackItem.getPlaybackEndpointType() == 2) {
                        C3413e.C0(j11, baseActivity, baseContentItem, z18);
                        return;
                    }
                    baseContentItem.setInLibrary(false);
                    if (z18) {
                        com.apple.android.music.metrics.b.N(baseActivity, baseContentItem);
                    } else {
                        com.apple.android.music.metrics.b.H(baseActivity, baseContentItem);
                    }
                    C3427s.d(baseContentItem, j11);
                }
            });
            AppleMusicApplication appleMusicApplication2 = AppleMusicApplication.f37873Q;
            dVar4.f40231c = Integer.valueOf(AppleMusicApplication.a.a().getColor(R.color.system_red));
            arrayList2.add(dVar4);
            arrayList2.add(dVar3);
            str = string;
        }
        C3368b.c cVar2 = new C3368b.c();
        cVar2.f40223a = str;
        cVar2.f40224b = strC;
        cVar2.f40225c = arrayList2;
        cVar2.f40226d = true;
        if (eVar2 != null) {
            cVar2.f40228f = eVar2;
        }
        activity.l0(cVar2);
    }

    public static /* synthetic */ void f(BaseActivity baseActivity, BaseContentItem baseContentItem, boolean z10, boolean z11, int i10) {
        if ((i10 & 16) != 0) {
            z11 = false;
        }
        e(baseActivity, baseContentItem, z10, null, z11, false);
    }

    public static final boolean g(BaseActivity baseActivity, MediaEntity mediaEntity, boolean z10, boolean z11) {
        CollectionItemView collectionItemView = mediaEntity != null ? mediaEntity.toCollectionItemView(null, false) : null;
        BaseContentItem baseContentItem = collectionItemView instanceof BaseContentItem ? (BaseContentItem) collectionItemView : null;
        if (baseActivity != null && baseContentItem != null) {
            f(baseActivity, baseContentItem, z10, z11, 32);
            return true;
        }
        Objects.toString(baseActivity);
        Objects.toString(baseContentItem);
        return false;
    }
}
