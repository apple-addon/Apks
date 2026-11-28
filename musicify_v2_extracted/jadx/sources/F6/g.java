package F6;

import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.javanative.medialibrary.query.ItemInfoVector;
import com.apple.android.medialibrary.javanative.medialibrary.query.params.SVMediaLibraryQueryParams;
import com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative;
import com.apple.android.music.model.CollectionItemView;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g extends n<com.apple.android.medialibrary.results.l> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public SVMediaLibrary.SVMediaLibraryPtr f3924f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public N6.g f3925g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public N6.h.b f3926h;

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f3927a;

        static {
            int[] iArr = new int[N6.h.b.values().length];
            f3927a = iArr;
            try {
                iArr[N6.h.b.ITEMS_FROM_LIBRARY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3927a[N6.h.b.ALBUMS_FROM_LIBRARY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f3927a[N6.h.b.ARTISTS_FROM_LIBRARY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f3927a[N6.h.b.PLAYLISTS_FROM_LIBRARY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f3927a[N6.h.b.GENRES_FROM_LIBRARY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f3927a[N6.h.b.COMPOSERS_FROM_LIBRARY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f3927a[N6.h.b.ITEMS_FROM_ALBUM.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f3927a[N6.h.b.ITEMS_FROM_ARTIST.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f3927a[N6.h.b.ITEMS_FROM_PLAYLIST.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f3927a[N6.h.b.COLLABORATORS_FROM_PLAYLIST.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f3927a[N6.h.b.REACTIONS_FROM_PLAYLIST.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f3927a[N6.h.b.REACTIONS_FROM_PLAYLIST_ITEM.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f3927a[N6.h.b.ALBUMS_FROM_ARTIST.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f3927a[N6.h.b.ALBUMS_FROM_GENRE.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f3927a[N6.h.b.ALBUMS_FROM_COMPOSER.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f3927a[N6.h.b.ITEMS_FROM_COMPOSER.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f3927a[N6.h.b.ITEMS_METADATA.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f3927a[N6.h.b.TVSHOWS_FROM_LIBRARY.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                f3927a[N6.h.b.TVSEASONS_FROM_LIBRARY.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f3927a[N6.h.b.TVSEASONS_FROM_SHOW.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f3927a[N6.h.b.TVEPISODES_FROM_SEASON.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f3927a[N6.h.b.NONE.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
        }
    }

    public static Mh.g u(SVMediaLibrary.SVMediaLibraryPtr sVMediaLibraryPtr, N6.g gVar, E6.a aVar, G6.g gVar2, E5.b bVar) {
        g gVar3 = new g(((AtomicInteger) bVar.f3194a).getAndIncrement(), "g", gVar2);
        gVar3.f3924f = sVMediaLibraryPtr;
        gVar3.f3925g = gVar;
        Oh.o oVar = Wh.a.f25060a;
        return new Mh.g(new Mh.d(new Mh.f(gVar3.l(new Oh.d(n.f3939e)), new G6.i(gVar3, aVar)), new G6.h(gVar3, aVar)), new G6.j(gVar3, aVar));
    }

    @Override // F6.n
    public final void t(p522zh.o<? super com.apple.android.medialibrary.results.l> oVar) {
        Object objO;
        com.apple.android.medialibrary.results.d dVar;
        long j10;
        N6.g gVar = this.f3925g;
        N6.h hVar = (N6.h) gVar;
        N6.h.b bVar = hVar.f13175o;
        this.f3926h = bVar;
        int i10 = a.f3927a[bVar.ordinal()];
        SVMediaLibrary.SVMediaLibraryPtr sVMediaLibraryPtr = this.f3924f;
        long j11 = 0;
        A6.b bVar2 = null;
        switch (i10) {
            case 1:
                SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr sVMediaLibraryQueryParamsPtrI = gVar.i();
                SVQueryResultsNative.SVMediaLibraryQueryResultsPtr sVMediaLibraryQueryResultsPtrQueryItemsFromLibrary = sVMediaLibraryPtr.get().queryItemsFromLibrary(sVMediaLibraryQueryParamsPtrI);
                sVMediaLibraryQueryParamsPtrI.deallocate();
                objO = com.apple.android.medialibrary.results.i.o(sVMediaLibraryQueryResultsPtrQueryItemsFromLibrary, gVar.a(), w());
                break;
            case 2:
                SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr sVMediaLibraryQueryParamsPtrI2 = gVar.i();
                SVQueryResultsNative.SVMediaLibraryQueryResultsPtr sVMediaLibraryQueryResultsPtrQueryAlbumsFromLibrary = sVMediaLibraryPtr.get().queryAlbumsFromLibrary(sVMediaLibraryQueryParamsPtrI2);
                sVMediaLibraryQueryParamsPtrI2.deallocate();
                objO = com.apple.android.medialibrary.results.a.o(sVMediaLibraryQueryResultsPtrQueryAlbumsFromLibrary, gVar.a(), w());
                break;
            case 3:
                SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr sVMediaLibraryQueryParamsPtrI3 = gVar.i();
                SVQueryResultsNative.SVMediaLibraryQueryResultsPtr sVMediaLibraryQueryResultsPtrQueryArtistsFromLibrary = sVMediaLibraryPtr.get().queryArtistsFromLibrary(sVMediaLibraryQueryParamsPtrI3);
                sVMediaLibraryQueryParamsPtrI3.deallocate();
                objO = com.apple.android.medialibrary.results.b.o(sVMediaLibraryQueryResultsPtrQueryArtistsFromLibrary, gVar.a(), w());
                break;
            case 4:
                SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr sVMediaLibraryQueryParamsPtrI4 = gVar.i();
                SVQueryResultsNative.SVMediaLibraryQueryResultsPtr sVMediaLibraryQueryResultsPtrQueryPlaylistsFromLibrary = sVMediaLibraryPtr.get().queryPlaylistsFromLibrary(sVMediaLibraryQueryParamsPtrI4);
                sVMediaLibraryQueryParamsPtrI4.deallocate();
                objO = com.apple.android.medialibrary.results.k.o(sVMediaLibraryQueryResultsPtrQueryPlaylistsFromLibrary, gVar.a(), w());
                break;
            case 5:
                SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr sVMediaLibraryQueryParamsPtrI5 = gVar.i();
                SVQueryResultsNative.SVMediaLibraryQueryResultsPtr sVMediaLibraryQueryResultsPtrQueryGenresFromLibrary = sVMediaLibraryPtr.get().queryGenresFromLibrary(sVMediaLibraryQueryParamsPtrI5);
                sVMediaLibraryQueryParamsPtrI5.deallocate();
                objO = com.apple.android.medialibrary.results.g.o(sVMediaLibraryQueryResultsPtrQueryGenresFromLibrary, gVar.a(), w());
                break;
            case 6:
                SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr sVMediaLibraryQueryParamsPtrI6 = gVar.i();
                SVQueryResultsNative.SVMediaLibraryQueryResultsPtr sVMediaLibraryQueryResultsPtrQueryComposersFromLibrary = sVMediaLibraryPtr.get().queryComposersFromLibrary(sVMediaLibraryQueryParamsPtrI6);
                sVMediaLibraryQueryParamsPtrI6.deallocate();
                objO = com.apple.android.medialibrary.results.e.o(sVMediaLibraryQueryResultsPtrQueryComposersFromLibrary, gVar.a(), w());
                break;
            case 7:
                M6.d dVar2 = hVar.k().get(0);
                SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr sVMediaLibraryQueryParamsPtrI7 = gVar.i();
                SVQueryResultsNative.SVMediaLibraryQueryResultsPtr sVMediaLibraryQueryResultsPtrQueryItemsFromAlbum = sVMediaLibraryPtr.get().queryItemsFromAlbum(dVar2.f12307a, sVMediaLibraryQueryParamsPtrI7);
                sVMediaLibraryQueryParamsPtrI7.deallocate();
                boolean zA = gVar.a();
                if (sVMediaLibraryQueryResultsPtrQueryItemsFromAlbum != null && sVMediaLibraryQueryResultsPtrQueryItemsFromAlbum.get() != null) {
                    j11 = sVMediaLibraryQueryResultsPtrQueryItemsFromAlbum.get().get64BitNumericProperty(0);
                }
                dVar = new com.apple.android.medialibrary.results.d(v(dVar2, zA), com.apple.android.medialibrary.results.i.o(sVMediaLibraryQueryResultsPtrQueryItemsFromAlbum, zA, w()), w(), j11, 0);
                objO = dVar;
                break;
            case 8:
                M6.d dVar3 = hVar.k().get(0);
                SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr sVMediaLibraryQueryParamsPtrI8 = gVar.i();
                SVQueryResultsNative.SVMediaLibraryQueryResultsPtr sVMediaLibraryQueryResultsPtrQueryItemsFromArtist = sVMediaLibraryPtr.get().queryItemsFromArtist(dVar3.f12307a, sVMediaLibraryQueryParamsPtrI8);
                sVMediaLibraryQueryParamsPtrI8.deallocate();
                boolean zA2 = gVar.a();
                objO = com.apple.android.medialibrary.results.d.o(v(dVar3, zA2), com.apple.android.medialibrary.results.i.o(sVMediaLibraryQueryResultsPtrQueryItemsFromArtist, zA2, w()), w());
                break;
            case 9:
                M6.d dVar4 = hVar.k().get(0);
                SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr sVMediaLibraryQueryParamsPtrI9 = gVar.i();
                SVQueryResultsNative.SVMediaLibraryQueryResultsPtr sVMediaLibraryQueryResultsPtrQueryItemsFromPlaylist = sVMediaLibraryPtr.get().queryItemsFromPlaylist(dVar4.f12307a, sVMediaLibraryQueryParamsPtrI9);
                sVMediaLibraryQueryParamsPtrI9.deallocate();
                boolean zA3 = gVar.a();
                if (sVMediaLibraryQueryResultsPtrQueryItemsFromPlaylist == null || sVMediaLibraryQueryResultsPtrQueryItemsFromPlaylist.get() == null) {
                    j10 = 0;
                } else {
                    j10 = sVMediaLibraryQueryResultsPtrQueryItemsFromPlaylist.get().get64BitNumericProperty(0);
                    j11 = sVMediaLibraryQueryResultsPtrQueryItemsFromPlaylist.get().get64BitNumericProperty(1);
                }
                dVar = new com.apple.android.medialibrary.results.d(v(dVar4, zA3), com.apple.android.medialibrary.results.i.o(sVMediaLibraryQueryResultsPtrQueryItemsFromPlaylist, zA3, w()), w(), j10, (int) j11);
                objO = dVar;
                break;
            case 10:
                objO = com.apple.android.medialibrary.results.f.o(sVMediaLibraryPtr.get().queryCollaboratorsFromPlaylist(hVar.k().get(0).f12307a, !gVar.j()), true, w());
                break;
            case 11:
                objO = com.apple.android.medialibrary.results.f.o(sVMediaLibraryPtr.get().queryReactionsFromPlaylist(hVar.k().get(0).f12307a), true, w());
                break;
            case 12:
                objO = com.apple.android.medialibrary.results.f.o(sVMediaLibraryPtr.get().queryPlaylistItemReactions(hVar.k().get(0).f12307a), true, w());
                break;
            case 13:
                M6.d dVar5 = hVar.k().get(0);
                SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr sVMediaLibraryQueryParamsPtrI10 = gVar.i();
                SVQueryResultsNative.SVMediaLibraryQueryResultsPtr sVMediaLibraryQueryResultsPtrQueryAlbumsFromArtist = sVMediaLibraryPtr.get().queryAlbumsFromArtist(dVar5.f12307a, sVMediaLibraryQueryParamsPtrI10);
                sVMediaLibraryQueryParamsPtrI10.deallocate();
                boolean zA4 = gVar.a();
                objO = com.apple.android.medialibrary.results.d.o(v(dVar5, zA4), com.apple.android.medialibrary.results.a.o(sVMediaLibraryQueryResultsPtrQueryAlbumsFromArtist, zA4, w()), w());
                break;
            case 14:
                M6.d dVar6 = hVar.k().get(0);
                SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr sVMediaLibraryQueryParamsPtrI11 = gVar.i();
                SVQueryResultsNative.SVMediaLibraryQueryResultsPtr sVMediaLibraryQueryResultsPtrQueryAlbumsForGenre = sVMediaLibraryPtr.get().queryAlbumsForGenre(dVar6.f12307a, sVMediaLibraryQueryParamsPtrI11);
                sVMediaLibraryQueryParamsPtrI11.deallocate();
                boolean zA5 = gVar.a();
                objO = com.apple.android.medialibrary.results.d.o(v(dVar6, zA5), com.apple.android.medialibrary.results.a.o(sVMediaLibraryQueryResultsPtrQueryAlbumsForGenre, zA5, w()), w());
                break;
            case 15:
                M6.d dVar7 = hVar.k().get(0);
                SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr sVMediaLibraryQueryParamsPtrI12 = gVar.i();
                SVQueryResultsNative.SVMediaLibraryQueryResultsPtr sVMediaLibraryQueryResultsPtrQueryAlbumsForComposer = sVMediaLibraryPtr.get().queryAlbumsForComposer(dVar7.f12307a, sVMediaLibraryQueryParamsPtrI12);
                sVMediaLibraryQueryParamsPtrI12.deallocate();
                boolean zA6 = gVar.a();
                objO = com.apple.android.medialibrary.results.d.o(v(dVar7, zA6), com.apple.android.medialibrary.results.a.o(sVMediaLibraryQueryResultsPtrQueryAlbumsForComposer, zA6, w()), w());
                break;
            case 16:
                M6.d dVar8 = hVar.k().get(0);
                SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr sVMediaLibraryQueryParamsPtrI13 = gVar.i();
                SVQueryResultsNative.SVMediaLibraryQueryResultsPtr sVMediaLibraryQueryResultsPtrQueryItemsFromComposer = sVMediaLibraryPtr.get().queryItemsFromComposer(dVar8.f12307a, sVMediaLibraryQueryParamsPtrI13);
                sVMediaLibraryQueryParamsPtrI13.deallocate();
                boolean zA7 = gVar.a();
                objO = com.apple.android.medialibrary.results.d.o(v(dVar8, zA7), com.apple.android.medialibrary.results.i.o(sVMediaLibraryQueryResultsPtrQueryItemsFromComposer, zA7, w()), w());
                break;
            case 17:
                ItemInfoVector.ItemInfoVectorNative itemInfoVectorNative = new ItemInfoVector.ItemInfoVectorNative();
                Iterator<M6.d> it = hVar.k().iterator();
                while (it.hasNext()) {
                    itemInfoVectorNative.pushBack(it.next().f12307a);
                }
                SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr sVMediaLibraryQueryParamsPtrI14 = gVar.i();
                SVQueryResultsNative.SVMediaLibraryQueryResultsPtr sVMediaLibraryQueryResultsPtrQueryItemsFromEntities = sVMediaLibraryPtr.get().queryItemsFromEntities(itemInfoVectorNative, sVMediaLibraryQueryParamsPtrI14);
                itemInfoVectorNative.deallocate();
                sVMediaLibraryQueryParamsPtrI14.deallocate();
                objO = com.apple.android.medialibrary.results.i.o(sVMediaLibraryQueryResultsPtrQueryItemsFromEntities, gVar.a(), w());
                break;
            case 18:
                SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr sVMediaLibraryQueryParamsPtrI15 = gVar.i();
                SVQueryResultsNative.SVMediaLibraryQueryResultsPtr sVMediaLibraryQueryResultsPtrQueryTVShowsFromLibrary = sVMediaLibraryPtr.get().queryTVShowsFromLibrary(sVMediaLibraryQueryParamsPtrI15);
                sVMediaLibraryQueryParamsPtrI15.deallocate();
                objO = com.apple.android.medialibrary.results.b.o(sVMediaLibraryQueryResultsPtrQueryTVShowsFromLibrary, gVar.a(), w());
                break;
            case 19:
                SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr sVMediaLibraryQueryParamsPtrI16 = gVar.i();
                SVQueryResultsNative.SVMediaLibraryQueryResultsPtr sVMediaLibraryQueryResultsPtrQueryTVSeasonsFromLibrary = sVMediaLibraryPtr.get().queryTVSeasonsFromLibrary(sVMediaLibraryQueryParamsPtrI16);
                sVMediaLibraryQueryParamsPtrI16.deallocate();
                objO = com.apple.android.medialibrary.results.a.o(sVMediaLibraryQueryResultsPtrQueryTVSeasonsFromLibrary, gVar.a(), w());
                break;
            case 20:
                M6.d dVar9 = hVar.k().get(0);
                SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr sVMediaLibraryQueryParamsPtrI17 = gVar.i();
                SVQueryResultsNative.SVMediaLibraryQueryResultsPtr sVMediaLibraryQueryResultsPtrQueryTVSeasonsFromShow = sVMediaLibraryPtr.get().queryTVSeasonsFromShow(dVar9.f12307a, sVMediaLibraryQueryParamsPtrI17);
                sVMediaLibraryQueryParamsPtrI17.deallocate();
                boolean zA8 = gVar.a();
                objO = com.apple.android.medialibrary.results.d.o(v(dVar9, zA8), com.apple.android.medialibrary.results.a.o(sVMediaLibraryQueryResultsPtrQueryTVSeasonsFromShow, zA8, w()), w());
                break;
            case 21:
                M6.d dVar10 = hVar.k().get(0);
                SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr sVMediaLibraryQueryParamsPtrI18 = gVar.i();
                SVQueryResultsNative.SVMediaLibraryQueryResultsPtr sVMediaLibraryQueryResultsPtrQueryTVEpisodesFromSeason = sVMediaLibraryPtr.get().queryTVEpisodesFromSeason(dVar10.f12307a, sVMediaLibraryQueryParamsPtrI18);
                sVMediaLibraryQueryParamsPtrI18.deallocate();
                boolean zA9 = gVar.a();
                objO = com.apple.android.medialibrary.results.d.o(v(dVar10, zA9), com.apple.android.medialibrary.results.i.o(sVMediaLibraryQueryResultsPtrQueryTVEpisodesFromSeason, zA9, w()), w());
                break;
            default:
                bVar2 = new A6.b("ERROR invalid queryType: " + this.f3926h);
                objO = null;
                break;
        }
        if (!this.f3941d.e() && bVar2 != null) {
            oVar.onError(bVar2);
        } else {
            Objects.requireNonNull(objO);
            r(oVar, objO, new f(objO, 0));
        }
    }

    public final CollectionItemView v(M6.d dVar, boolean z10) {
        com.apple.android.medialibrary.results.l lVarO;
        ItemInfoVector.ItemInfoVectorNative itemInfoVectorNative = new ItemInfoVector.ItemInfoVectorNative();
        itemInfoVectorNative.pushBack(dVar.f12307a);
        SVQueryResultsNative.SVMediaLibraryQueryResultsPtr sVMediaLibraryQueryResultsPtrQueryEntitiesMetadata = this.f3924f.get().queryEntitiesMetadata(itemInfoVectorNative);
        itemInfoVectorNative.deallocate();
        int iResultsType = sVMediaLibraryQueryResultsPtrQueryEntitiesMetadata.get().resultsType();
        String name = Thread.currentThread().getName();
        CollectionItemView itemAtIndex = null;
        if (com.apple.android.medialibrary.results.l.a.ITEMS.a() == iResultsType) {
            lVarO = com.apple.android.medialibrary.results.i.o(sVMediaLibraryQueryResultsPtrQueryEntitiesMetadata, z10, name);
        } else if (com.apple.android.medialibrary.results.l.a.ALBUMS.a() == iResultsType) {
            lVarO = com.apple.android.medialibrary.results.a.o(sVMediaLibraryQueryResultsPtrQueryEntitiesMetadata, z10, name);
        } else if (com.apple.android.medialibrary.results.l.a.ARTISTS.a() == iResultsType || com.apple.android.medialibrary.results.l.a.ITEM_ARTIST.a() == iResultsType) {
            lVarO = com.apple.android.medialibrary.results.b.o(sVMediaLibraryQueryResultsPtrQueryEntitiesMetadata, z10, name);
        } else if (com.apple.android.medialibrary.results.l.a.PLAYLISTS.a() == iResultsType) {
            lVarO = com.apple.android.medialibrary.results.k.o(sVMediaLibraryQueryResultsPtrQueryEntitiesMetadata, z10, name);
        } else if (com.apple.android.medialibrary.results.l.a.GENRES.a() == iResultsType) {
            lVarO = com.apple.android.medialibrary.results.g.o(sVMediaLibraryQueryResultsPtrQueryEntitiesMetadata, z10, name);
        } else {
            lVarO = com.apple.android.medialibrary.results.l.a.COMPOSERS.a() == iResultsType ? com.apple.android.medialibrary.results.e.o(sVMediaLibraryQueryResultsPtrQueryEntitiesMetadata, z10, name) : null;
        }
        if (lVarO != null && lVarO.getItemCount() > 0) {
            itemAtIndex = lVarO.getItemAtIndex(0);
        }
        if (lVarO != null) {
            lVarO.release();
        }
        return itemAtIndex;
    }

    public final String w() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(Thread.currentThread().getName());
        if (this.f3926h != null) {
            str = " type of query " + this.f3926h.name();
        } else {
            str = "";
        }
        sb2.append(str);
        return sb2.toString();
    }
}
