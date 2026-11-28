package p115F6;

import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.javanative.medialibrary.query.ItemInfoVector;
import com.apple.android.medialibrary.javanative.medialibrary.query.params.SVMediaLibraryQueryParams;
import com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative;
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.medialibrary.results.C10514a;
import com.apple.android.medialibrary.results.C10515b;
import com.apple.android.medialibrary.results.C10517d;
import com.apple.android.medialibrary.results.C10518e;
import com.apple.android.medialibrary.results.C10519f;
import com.apple.android.medialibrary.results.C10520g;
import com.apple.android.medialibrary.results.C10522i;
import com.apple.android.medialibrary.results.C10524k;
import com.apple.android.music.model.CollectionItemView;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import p006A6.C0076b;
import p093E5.C1000b;
import p094E6.C1002a;
import p1000zh.InterfaceC25929o;
import p136G6.C1569h;
import p136G6.C1570i;
import p136G6.C1571j;
import p136G6.InterfaceC1568g;
import p259M6.C3651d;
import p270Mh.C3750d;
import p270Mh.C3752f;
import p270Mh.C3753g;
import p280N6.AbstractC3920h;
import p280N6.InterfaceC3919g;
import p311Oh.C4507d;
import p311Oh.C4518o;
import p475Wh.C7482a;

/* JADX INFO: renamed from: F6.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1297g extends AbstractC1304n<AbstractC10525l> {

    /* JADX INFO: renamed from: f */
    public SVMediaLibrary.SVMediaLibraryPtr f3937f;

    /* JADX INFO: renamed from: g */
    public InterfaceC3919g f3938g;

    /* JADX INFO: renamed from: h */
    public AbstractC3920h.b f3939h;

    /* JADX INFO: renamed from: F6.g$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f3940a;

        static {
            int[] iArr = new int[AbstractC3920h.b.values().length];
            f3940a = iArr;
            try {
                iArr[AbstractC3920h.b.ITEMS_FROM_LIBRARY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3940a[AbstractC3920h.b.ALBUMS_FROM_LIBRARY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f3940a[AbstractC3920h.b.ARTISTS_FROM_LIBRARY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f3940a[AbstractC3920h.b.PLAYLISTS_FROM_LIBRARY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f3940a[AbstractC3920h.b.GENRES_FROM_LIBRARY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f3940a[AbstractC3920h.b.COMPOSERS_FROM_LIBRARY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f3940a[AbstractC3920h.b.ITEMS_FROM_ALBUM.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f3940a[AbstractC3920h.b.ITEMS_FROM_ARTIST.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f3940a[AbstractC3920h.b.ITEMS_FROM_PLAYLIST.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f3940a[AbstractC3920h.b.COLLABORATORS_FROM_PLAYLIST.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f3940a[AbstractC3920h.b.REACTIONS_FROM_PLAYLIST.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f3940a[AbstractC3920h.b.REACTIONS_FROM_PLAYLIST_ITEM.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f3940a[AbstractC3920h.b.ALBUMS_FROM_ARTIST.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f3940a[AbstractC3920h.b.ALBUMS_FROM_GENRE.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f3940a[AbstractC3920h.b.ALBUMS_FROM_COMPOSER.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f3940a[AbstractC3920h.b.ITEMS_FROM_COMPOSER.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f3940a[AbstractC3920h.b.ITEMS_METADATA.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f3940a[AbstractC3920h.b.TVSHOWS_FROM_LIBRARY.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                f3940a[AbstractC3920h.b.TVSEASONS_FROM_LIBRARY.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f3940a[AbstractC3920h.b.TVSEASONS_FROM_SHOW.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f3940a[AbstractC3920h.b.TVEPISODES_FROM_SEASON.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f3940a[AbstractC3920h.b.NONE.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
        }
    }

    /* JADX INFO: renamed from: u */
    public static C3753g m2249u(SVMediaLibrary.SVMediaLibraryPtr sVMediaLibraryPtr, InterfaceC3919g interfaceC3919g, C1002a c1002a, InterfaceC1568g interfaceC1568g, C1000b c1000b) {
        C1297g c1297g = new C1297g(((AtomicInteger) c1000b.f3199a).getAndIncrement(), "g", interfaceC1568g);
        c1297g.f3937f = sVMediaLibraryPtr;
        c1297g.f3938g = interfaceC3919g;
        C4518o c4518o = C7482a.f25397a;
        return new C3753g(new C3750d(new C3752f(c1297g.m32296l(new C4507d(AbstractC1304n.f3952e)), new C1570i(c1297g, c1002a)), new C1569h(c1297g, c1002a)), new C1571j(c1297g, c1002a));
    }

    @Override // p115F6.AbstractC1304n
    /* JADX INFO: renamed from: t */
    public final void mo2247t(InterfaceC25929o<? super AbstractC10525l> interfaceC25929o) {
        Object objM15158o;
        C10517d c10517d;
        long j10;
        InterfaceC3919g interfaceC3919g = this.f3938g;
        AbstractC3920h abstractC3920h = (AbstractC3920h) interfaceC3919g;
        AbstractC3920h.b bVar = abstractC3920h.f13341o;
        this.f3939h = bVar;
        int i10 = a.f3940a[bVar.ordinal()];
        SVMediaLibrary.SVMediaLibraryPtr sVMediaLibraryPtr = this.f3937f;
        long j11 = 0;
        C0076b c0076b = null;
        switch (i10) {
            case 1:
                SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr sVMediaLibraryQueryParamsPtrMo5988i = interfaceC3919g.mo5988i();
                SVQueryResultsNative.SVMediaLibraryQueryResultsPtr sVMediaLibraryQueryResultsPtrQueryItemsFromLibrary = sVMediaLibraryPtr.get().queryItemsFromLibrary(sVMediaLibraryQueryParamsPtrMo5988i);
                sVMediaLibraryQueryParamsPtrMo5988i.deallocate();
                objM15158o = C10522i.m15158o(sVMediaLibraryQueryResultsPtrQueryItemsFromLibrary, interfaceC3919g.mo5998a(), m2251w());
                break;
            case 2:
                SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr sVMediaLibraryQueryParamsPtrMo5988i2 = interfaceC3919g.mo5988i();
                SVQueryResultsNative.SVMediaLibraryQueryResultsPtr sVMediaLibraryQueryResultsPtrQueryAlbumsFromLibrary = sVMediaLibraryPtr.get().queryAlbumsFromLibrary(sVMediaLibraryQueryParamsPtrMo5988i2);
                sVMediaLibraryQueryParamsPtrMo5988i2.deallocate();
                objM15158o = C10514a.m15148o(sVMediaLibraryQueryResultsPtrQueryAlbumsFromLibrary, interfaceC3919g.mo5998a(), m2251w());
                break;
            case 3:
                SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr sVMediaLibraryQueryParamsPtrMo5988i3 = interfaceC3919g.mo5988i();
                SVQueryResultsNative.SVMediaLibraryQueryResultsPtr sVMediaLibraryQueryResultsPtrQueryArtistsFromLibrary = sVMediaLibraryPtr.get().queryArtistsFromLibrary(sVMediaLibraryQueryParamsPtrMo5988i3);
                sVMediaLibraryQueryParamsPtrMo5988i3.deallocate();
                objM15158o = C10515b.m15150o(sVMediaLibraryQueryResultsPtrQueryArtistsFromLibrary, interfaceC3919g.mo5998a(), m2251w());
                break;
            case 4:
                SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr sVMediaLibraryQueryParamsPtrMo5988i4 = interfaceC3919g.mo5988i();
                SVQueryResultsNative.SVMediaLibraryQueryResultsPtr sVMediaLibraryQueryResultsPtrQueryPlaylistsFromLibrary = sVMediaLibraryPtr.get().queryPlaylistsFromLibrary(sVMediaLibraryQueryParamsPtrMo5988i4);
                sVMediaLibraryQueryParamsPtrMo5988i4.deallocate();
                objM15158o = C10524k.m15159o(sVMediaLibraryQueryResultsPtrQueryPlaylistsFromLibrary, interfaceC3919g.mo5998a(), m2251w());
                break;
            case 5:
                SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr sVMediaLibraryQueryParamsPtrMo5988i5 = interfaceC3919g.mo5988i();
                SVQueryResultsNative.SVMediaLibraryQueryResultsPtr sVMediaLibraryQueryResultsPtrQueryGenresFromLibrary = sVMediaLibraryPtr.get().queryGenresFromLibrary(sVMediaLibraryQueryParamsPtrMo5988i5);
                sVMediaLibraryQueryParamsPtrMo5988i5.deallocate();
                objM15158o = C10520g.m15156o(sVMediaLibraryQueryResultsPtrQueryGenresFromLibrary, interfaceC3919g.mo5998a(), m2251w());
                break;
            case 6:
                SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr sVMediaLibraryQueryParamsPtrMo5988i6 = interfaceC3919g.mo5988i();
                SVQueryResultsNative.SVMediaLibraryQueryResultsPtr sVMediaLibraryQueryResultsPtrQueryComposersFromLibrary = sVMediaLibraryPtr.get().queryComposersFromLibrary(sVMediaLibraryQueryParamsPtrMo5988i6);
                sVMediaLibraryQueryParamsPtrMo5988i6.deallocate();
                objM15158o = C10518e.m15154o(sVMediaLibraryQueryResultsPtrQueryComposersFromLibrary, interfaceC3919g.mo5998a(), m2251w());
                break;
            case 7:
                C3651d c3651d = abstractC3920h.m6011k().get(0);
                SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr sVMediaLibraryQueryParamsPtrMo5988i7 = interfaceC3919g.mo5988i();
                SVQueryResultsNative.SVMediaLibraryQueryResultsPtr sVMediaLibraryQueryResultsPtrQueryItemsFromAlbum = sVMediaLibraryPtr.get().queryItemsFromAlbum(c3651d.f12459a, sVMediaLibraryQueryParamsPtrMo5988i7);
                sVMediaLibraryQueryParamsPtrMo5988i7.deallocate();
                boolean zMo5998a = interfaceC3919g.mo5998a();
                if (sVMediaLibraryQueryResultsPtrQueryItemsFromAlbum != null && sVMediaLibraryQueryResultsPtrQueryItemsFromAlbum.get() != null) {
                    j11 = sVMediaLibraryQueryResultsPtrQueryItemsFromAlbum.get().get64BitNumericProperty(0);
                }
                c10517d = new C10517d(m2250v(c3651d, zMo5998a), C10522i.m15158o(sVMediaLibraryQueryResultsPtrQueryItemsFromAlbum, zMo5998a, m2251w()), m2251w(), j11, 0);
                objM15158o = c10517d;
                break;
            case 8:
                C3651d c3651d2 = abstractC3920h.m6011k().get(0);
                SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr sVMediaLibraryQueryParamsPtrMo5988i8 = interfaceC3919g.mo5988i();
                SVQueryResultsNative.SVMediaLibraryQueryResultsPtr sVMediaLibraryQueryResultsPtrQueryItemsFromArtist = sVMediaLibraryPtr.get().queryItemsFromArtist(c3651d2.f12459a, sVMediaLibraryQueryParamsPtrMo5988i8);
                sVMediaLibraryQueryParamsPtrMo5988i8.deallocate();
                boolean zMo5998a2 = interfaceC3919g.mo5998a();
                objM15158o = C10517d.m15151o(m2250v(c3651d2, zMo5998a2), C10522i.m15158o(sVMediaLibraryQueryResultsPtrQueryItemsFromArtist, zMo5998a2, m2251w()), m2251w());
                break;
            case 9:
                C3651d c3651d3 = abstractC3920h.m6011k().get(0);
                SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr sVMediaLibraryQueryParamsPtrMo5988i9 = interfaceC3919g.mo5988i();
                SVQueryResultsNative.SVMediaLibraryQueryResultsPtr sVMediaLibraryQueryResultsPtrQueryItemsFromPlaylist = sVMediaLibraryPtr.get().queryItemsFromPlaylist(c3651d3.f12459a, sVMediaLibraryQueryParamsPtrMo5988i9);
                sVMediaLibraryQueryParamsPtrMo5988i9.deallocate();
                boolean zMo5998a3 = interfaceC3919g.mo5998a();
                if (sVMediaLibraryQueryResultsPtrQueryItemsFromPlaylist == null || sVMediaLibraryQueryResultsPtrQueryItemsFromPlaylist.get() == null) {
                    j10 = 0;
                } else {
                    j10 = sVMediaLibraryQueryResultsPtrQueryItemsFromPlaylist.get().get64BitNumericProperty(0);
                    j11 = sVMediaLibraryQueryResultsPtrQueryItemsFromPlaylist.get().get64BitNumericProperty(1);
                }
                c10517d = new C10517d(m2250v(c3651d3, zMo5998a3), C10522i.m15158o(sVMediaLibraryQueryResultsPtrQueryItemsFromPlaylist, zMo5998a3, m2251w()), m2251w(), j10, (int) j11);
                objM15158o = c10517d;
                break;
            case 10:
                objM15158o = C10519f.m15155o(sVMediaLibraryPtr.get().queryCollaboratorsFromPlaylist(abstractC3920h.m6011k().get(0).f12459a, !interfaceC3919g.mo6006j()), true, m2251w());
                break;
            case 11:
                objM15158o = C10519f.m15155o(sVMediaLibraryPtr.get().queryReactionsFromPlaylist(abstractC3920h.m6011k().get(0).f12459a), true, m2251w());
                break;
            case 12:
                objM15158o = C10519f.m15155o(sVMediaLibraryPtr.get().queryPlaylistItemReactions(abstractC3920h.m6011k().get(0).f12459a), true, m2251w());
                break;
            case 13:
                C3651d c3651d4 = abstractC3920h.m6011k().get(0);
                SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr sVMediaLibraryQueryParamsPtrMo5988i10 = interfaceC3919g.mo5988i();
                SVQueryResultsNative.SVMediaLibraryQueryResultsPtr sVMediaLibraryQueryResultsPtrQueryAlbumsFromArtist = sVMediaLibraryPtr.get().queryAlbumsFromArtist(c3651d4.f12459a, sVMediaLibraryQueryParamsPtrMo5988i10);
                sVMediaLibraryQueryParamsPtrMo5988i10.deallocate();
                boolean zMo5998a4 = interfaceC3919g.mo5998a();
                objM15158o = C10517d.m15151o(m2250v(c3651d4, zMo5998a4), C10514a.m15148o(sVMediaLibraryQueryResultsPtrQueryAlbumsFromArtist, zMo5998a4, m2251w()), m2251w());
                break;
            case 14:
                C3651d c3651d5 = abstractC3920h.m6011k().get(0);
                SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr sVMediaLibraryQueryParamsPtrMo5988i11 = interfaceC3919g.mo5988i();
                SVQueryResultsNative.SVMediaLibraryQueryResultsPtr sVMediaLibraryQueryResultsPtrQueryAlbumsForGenre = sVMediaLibraryPtr.get().queryAlbumsForGenre(c3651d5.f12459a, sVMediaLibraryQueryParamsPtrMo5988i11);
                sVMediaLibraryQueryParamsPtrMo5988i11.deallocate();
                boolean zMo5998a5 = interfaceC3919g.mo5998a();
                objM15158o = C10517d.m15151o(m2250v(c3651d5, zMo5998a5), C10514a.m15148o(sVMediaLibraryQueryResultsPtrQueryAlbumsForGenre, zMo5998a5, m2251w()), m2251w());
                break;
            case 15:
                C3651d c3651d6 = abstractC3920h.m6011k().get(0);
                SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr sVMediaLibraryQueryParamsPtrMo5988i12 = interfaceC3919g.mo5988i();
                SVQueryResultsNative.SVMediaLibraryQueryResultsPtr sVMediaLibraryQueryResultsPtrQueryAlbumsForComposer = sVMediaLibraryPtr.get().queryAlbumsForComposer(c3651d6.f12459a, sVMediaLibraryQueryParamsPtrMo5988i12);
                sVMediaLibraryQueryParamsPtrMo5988i12.deallocate();
                boolean zMo5998a6 = interfaceC3919g.mo5998a();
                objM15158o = C10517d.m15151o(m2250v(c3651d6, zMo5998a6), C10514a.m15148o(sVMediaLibraryQueryResultsPtrQueryAlbumsForComposer, zMo5998a6, m2251w()), m2251w());
                break;
            case 16:
                C3651d c3651d7 = abstractC3920h.m6011k().get(0);
                SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr sVMediaLibraryQueryParamsPtrMo5988i13 = interfaceC3919g.mo5988i();
                SVQueryResultsNative.SVMediaLibraryQueryResultsPtr sVMediaLibraryQueryResultsPtrQueryItemsFromComposer = sVMediaLibraryPtr.get().queryItemsFromComposer(c3651d7.f12459a, sVMediaLibraryQueryParamsPtrMo5988i13);
                sVMediaLibraryQueryParamsPtrMo5988i13.deallocate();
                boolean zMo5998a7 = interfaceC3919g.mo5998a();
                objM15158o = C10517d.m15151o(m2250v(c3651d7, zMo5998a7), C10522i.m15158o(sVMediaLibraryQueryResultsPtrQueryItemsFromComposer, zMo5998a7, m2251w()), m2251w());
                break;
            case 17:
                ItemInfoVector.ItemInfoVectorNative itemInfoVectorNative = new ItemInfoVector.ItemInfoVectorNative();
                Iterator<C3651d> it = abstractC3920h.m6011k().iterator();
                while (it.hasNext()) {
                    itemInfoVectorNative.pushBack(it.next().f12459a);
                }
                SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr sVMediaLibraryQueryParamsPtrMo5988i14 = interfaceC3919g.mo5988i();
                SVQueryResultsNative.SVMediaLibraryQueryResultsPtr sVMediaLibraryQueryResultsPtrQueryItemsFromEntities = sVMediaLibraryPtr.get().queryItemsFromEntities(itemInfoVectorNative, sVMediaLibraryQueryParamsPtrMo5988i14);
                itemInfoVectorNative.deallocate();
                sVMediaLibraryQueryParamsPtrMo5988i14.deallocate();
                objM15158o = C10522i.m15158o(sVMediaLibraryQueryResultsPtrQueryItemsFromEntities, interfaceC3919g.mo5998a(), m2251w());
                break;
            case 18:
                SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr sVMediaLibraryQueryParamsPtrMo5988i15 = interfaceC3919g.mo5988i();
                SVQueryResultsNative.SVMediaLibraryQueryResultsPtr sVMediaLibraryQueryResultsPtrQueryTVShowsFromLibrary = sVMediaLibraryPtr.get().queryTVShowsFromLibrary(sVMediaLibraryQueryParamsPtrMo5988i15);
                sVMediaLibraryQueryParamsPtrMo5988i15.deallocate();
                objM15158o = C10515b.m15150o(sVMediaLibraryQueryResultsPtrQueryTVShowsFromLibrary, interfaceC3919g.mo5998a(), m2251w());
                break;
            case 19:
                SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr sVMediaLibraryQueryParamsPtrMo5988i16 = interfaceC3919g.mo5988i();
                SVQueryResultsNative.SVMediaLibraryQueryResultsPtr sVMediaLibraryQueryResultsPtrQueryTVSeasonsFromLibrary = sVMediaLibraryPtr.get().queryTVSeasonsFromLibrary(sVMediaLibraryQueryParamsPtrMo5988i16);
                sVMediaLibraryQueryParamsPtrMo5988i16.deallocate();
                objM15158o = C10514a.m15148o(sVMediaLibraryQueryResultsPtrQueryTVSeasonsFromLibrary, interfaceC3919g.mo5998a(), m2251w());
                break;
            case 20:
                C3651d c3651d8 = abstractC3920h.m6011k().get(0);
                SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr sVMediaLibraryQueryParamsPtrMo5988i17 = interfaceC3919g.mo5988i();
                SVQueryResultsNative.SVMediaLibraryQueryResultsPtr sVMediaLibraryQueryResultsPtrQueryTVSeasonsFromShow = sVMediaLibraryPtr.get().queryTVSeasonsFromShow(c3651d8.f12459a, sVMediaLibraryQueryParamsPtrMo5988i17);
                sVMediaLibraryQueryParamsPtrMo5988i17.deallocate();
                boolean zMo5998a8 = interfaceC3919g.mo5998a();
                objM15158o = C10517d.m15151o(m2250v(c3651d8, zMo5998a8), C10514a.m15148o(sVMediaLibraryQueryResultsPtrQueryTVSeasonsFromShow, zMo5998a8, m2251w()), m2251w());
                break;
            case 21:
                C3651d c3651d9 = abstractC3920h.m6011k().get(0);
                SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr sVMediaLibraryQueryParamsPtrMo5988i18 = interfaceC3919g.mo5988i();
                SVQueryResultsNative.SVMediaLibraryQueryResultsPtr sVMediaLibraryQueryResultsPtrQueryTVEpisodesFromSeason = sVMediaLibraryPtr.get().queryTVEpisodesFromSeason(c3651d9.f12459a, sVMediaLibraryQueryParamsPtrMo5988i18);
                sVMediaLibraryQueryParamsPtrMo5988i18.deallocate();
                boolean zMo5998a9 = interfaceC3919g.mo5998a();
                objM15158o = C10517d.m15151o(m2250v(c3651d9, zMo5998a9), C10522i.m15158o(sVMediaLibraryQueryResultsPtrQueryTVEpisodesFromSeason, zMo5998a9, m2251w()), m2251w());
                break;
            default:
                c0076b = new C0076b("ERROR invalid queryType: " + this.f3939h);
                objM15158o = null;
                break;
        }
        if (!this.f3954d.mo318e() && c0076b != null) {
            interfaceC25929o.onError(c0076b);
        } else {
            Objects.requireNonNull(objM15158o);
            m1455r(interfaceC25929o, objM15158o, new RunnableC1296f(objM15158o, 0));
        }
    }

    /* JADX INFO: renamed from: v */
    public final CollectionItemView m2250v(C3651d c3651d, boolean z10) {
        AbstractC10525l abstractC10525lM15150o;
        ItemInfoVector.ItemInfoVectorNative itemInfoVectorNative = new ItemInfoVector.ItemInfoVectorNative();
        itemInfoVectorNative.pushBack(c3651d.f12459a);
        SVQueryResultsNative.SVMediaLibraryQueryResultsPtr sVMediaLibraryQueryResultsPtrQueryEntitiesMetadata = this.f3937f.get().queryEntitiesMetadata(itemInfoVectorNative);
        itemInfoVectorNative.deallocate();
        int iResultsType = sVMediaLibraryQueryResultsPtrQueryEntitiesMetadata.get().resultsType();
        String name = Thread.currentThread().getName();
        CollectionItemView itemAtIndex = null;
        if (AbstractC10525l.a.ITEMS.m15168a() == iResultsType) {
            abstractC10525lM15150o = C10522i.m15158o(sVMediaLibraryQueryResultsPtrQueryEntitiesMetadata, z10, name);
        } else if (AbstractC10525l.a.ALBUMS.m15168a() == iResultsType) {
            abstractC10525lM15150o = C10514a.m15148o(sVMediaLibraryQueryResultsPtrQueryEntitiesMetadata, z10, name);
        } else if (AbstractC10525l.a.ARTISTS.m15168a() == iResultsType || AbstractC10525l.a.ITEM_ARTIST.m15168a() == iResultsType) {
            abstractC10525lM15150o = C10515b.m15150o(sVMediaLibraryQueryResultsPtrQueryEntitiesMetadata, z10, name);
        } else if (AbstractC10525l.a.PLAYLISTS.m15168a() == iResultsType) {
            abstractC10525lM15150o = C10524k.m15159o(sVMediaLibraryQueryResultsPtrQueryEntitiesMetadata, z10, name);
        } else if (AbstractC10525l.a.GENRES.m15168a() == iResultsType) {
            abstractC10525lM15150o = C10520g.m15156o(sVMediaLibraryQueryResultsPtrQueryEntitiesMetadata, z10, name);
        } else {
            abstractC10525lM15150o = AbstractC10525l.a.COMPOSERS.m15168a() == iResultsType ? C10518e.m15154o(sVMediaLibraryQueryResultsPtrQueryEntitiesMetadata, z10, name) : null;
        }
        if (abstractC10525lM15150o != null && abstractC10525lM15150o.getItemCount() > 0) {
            itemAtIndex = abstractC10525lM15150o.getItemAtIndex(0);
        }
        if (abstractC10525lM15150o != null) {
            abstractC10525lM15150o.release();
        }
        return itemAtIndex;
    }

    /* JADX INFO: renamed from: w */
    public final String m2251w() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(Thread.currentThread().getName());
        if (this.f3939h != null) {
            str = " type of query " + this.f3939h.name();
        } else {
            str = "";
        }
        sb2.append(str);
        return sb2.toString();
    }
}
