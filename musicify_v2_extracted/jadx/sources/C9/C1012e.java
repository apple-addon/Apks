package C9;

import Nj.C1699g;
import Nj.O;
import Nj.Y;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.mediaapi.models.Artist;
import com.apple.android.music.mediaapi.models.Composer;
import com.apple.android.music.mediaapi.models.Genre;
import com.apple.android.music.mediaapi.models.LibraryAlbum;
import com.apple.android.music.mediaapi.models.LibraryPlaylist;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Movie;
import com.apple.android.music.mediaapi.models.MusicVideo;
import com.apple.android.music.mediaapi.models.RadioStation;
import com.apple.android.music.mediaapi.models.Reaction;
import com.apple.android.music.mediaapi.models.Recommendation;
import com.apple.android.music.mediaapi.models.SocialProfile;
import com.apple.android.music.mediaapi.models.Song;
import com.apple.android.music.mediaapi.models.TvEpisode;
import com.apple.android.music.mediaapi.models.TvSeason;
import com.apple.android.music.mediaapi.models.UploadedVideo;
import com.apple.android.music.mediaapi.repository.MediaApiPage;
import com.apple.android.music.model.AlbumCollectionItem;
import com.apple.android.music.model.ArtistCollectionItem;
import com.apple.android.music.model.Collaborator;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.PlaylistCollectionItem;
import java.io.InvalidObjectException;
import java.util.List;

/* JADX INFO: renamed from: C9.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C1012e {

    /* JADX INFO: renamed from: C9.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f1993a;

        static {
            int[] iArr = new int[MediaLibrary.e.values().length];
            try {
                iArr[MediaLibrary.e.EntityTypeAlbum.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MediaLibrary.e.EntityTypeContainer.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[MediaLibrary.e.EntityTypeArtist.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[MediaLibrary.e.EntityTypeAlbumArtist.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[MediaLibrary.e.EntityTypeComposer.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[MediaLibrary.e.EntityTypeGenre.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f1993a = iArr;
        }
    }

    public static final Recommendation a(com.apple.android.medialibrary.results.l lVar, p515z9.e eVar) {
        return new Recommendation(eVar, G.q(lVar, new MediaApiPage(0, 20)), "offline");
    }

    public static final N6.f b() {
        N6.f.a aVar = new N6.f.a();
        aVar.f13183h = true;
        aVar.f13178c = N6.g.a.Downloaded;
        aVar.f13181f = false;
        aVar.c(N6.g.c.MediaTypeSong);
        aVar.f13176a = new N6.l(N6.l.a.BY_PLAYBACK_INFO, N6.l.b.DESCENDING_ORDER);
        return new N6.f(aVar);
    }

    public static final N6.f c() {
        N6.f.a aVar = new N6.f.a();
        aVar.f13178c = N6.g.a.Downloaded;
        aVar.f13183h = true;
        aVar.f13181f = true;
        aVar.c(N6.g.c.MediaTypeSong);
        aVar.f13176a = new N6.l(N6.l.a.BY_PLAYBACK_INFO, N6.l.b.DESCENDING_ORDER);
        return new N6.f(aVar);
    }

    public static final O d(Nj.G scope, List itemInfo) {
        kotlin.jvm.internal.l.g(scope, "scope");
        kotlin.jvm.internal.l.g(itemInfo, "itemInfo");
        Xj.c cVar = Y.f13596a;
        return C1699g.a(scope, Xj.b.f26480b, null, new C1013f(itemInfo, null), 2);
    }

    public static final N6.a e(int i10) {
        N6.a.b bVar = new N6.a.b();
        bVar.f13138o = N6.g.a.Downloaded;
        bVar.f13183h = true;
        bVar.f13181f = true;
        bVar.f13184i = i10;
        bVar.d(N6.a.EnumC0127a.ALBUM);
        bVar.b(N6.a.EnumC0127a.COMPILATION);
        return (N6.a) bVar.a();
    }

    /* JADX WARN: Code duplicated, block: B:53:0x009f A[Catch: Exception -> 0x0033, DONT_GENERATE, TRY_ENTER, TryCatch #3 {Exception -> 0x0033, blocks: (B:14:0x002f, B:50:0x0094, B:53:0x009f, B:57:0x00a6, B:58:0x00a9, B:21:0x0040, B:62:0x00b9, B:65:0x00c4, B:69:0x00cb, B:70:0x00ce, B:24:0x0047, B:74:0x00de, B:77:0x00e9, B:81:0x00f0, B:82:0x00f3, B:27:0x004f, B:29:0x0055, B:32:0x005f, B:35:0x0067, B:43:0x007b, B:45:0x0081, B:47:0x0085, B:59:0x00aa, B:71:0x00cf, B:34:0x0065, B:51:0x0099, B:63:0x00be, B:75:0x00e3), top: B:94:0x0025, inners: #0, #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x00c4 A[Catch: Exception -> 0x0033, DONT_GENERATE, TRY_ENTER, TryCatch #3 {Exception -> 0x0033, blocks: (B:14:0x002f, B:50:0x0094, B:53:0x009f, B:57:0x00a6, B:58:0x00a9, B:21:0x0040, B:62:0x00b9, B:65:0x00c4, B:69:0x00cb, B:70:0x00ce, B:24:0x0047, B:74:0x00de, B:77:0x00e9, B:81:0x00f0, B:82:0x00f3, B:27:0x004f, B:29:0x0055, B:32:0x005f, B:35:0x0067, B:43:0x007b, B:45:0x0081, B:47:0x0085, B:59:0x00aa, B:71:0x00cf, B:34:0x0065, B:51:0x0099, B:63:0x00be, B:75:0x00e3), top: B:94:0x0025, inners: #0, #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x00db, code lost:
    
        if (r13 == r1) goto L73;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object f(M6.d r10, N6.g r11, boolean r12, p150gi.c r13) {
        /*
            Method dump skipped, instruction units count: 253
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: C9.C1012e.f(M6.d, N6.g, boolean, gi.c):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:45:0x0093 A[Catch: Exception -> 0x0031, DONT_GENERATE, TRY_ENTER, TryCatch #2 {Exception -> 0x0031, blocks: (B:13:0x002d, B:42:0x0088, B:45:0x0093, B:49:0x009a, B:50:0x009d, B:20:0x0040, B:54:0x00af, B:57:0x00ba, B:61:0x00c1, B:62:0x00c4, B:23:0x0047, B:25:0x004d, B:28:0x0057, B:31:0x005f, B:35:0x006d, B:37:0x0073, B:39:0x0077, B:51:0x009e, B:30:0x005d, B:43:0x008d, B:55:0x00b4), top: B:71:0x0023, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00ac, code lost:
    
        if (r12 == r1) goto L53;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object g(M6.d r8, N6.g r9, boolean r10, com.apple.android.music.mediaapi.repository.MediaApiPage r11, p150gi.c r12) {
        /*
            Method dump skipped, instruction units count: 203
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: C9.C1012e.g(M6.d, N6.g, boolean, com.apple.android.music.mediaapi.repository.MediaApiPage, gi.c):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object h(List list, p150gi.c cVar) {
        i iVar;
        if (cVar instanceof i) {
            iVar = (i) cVar;
            int i10 = iVar.f2004b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                iVar.f2004b = i10 - Integer.MIN_VALUE;
            } else {
                iVar = new i(cVar);
            }
        } else {
            iVar = new i(cVar);
        }
        Object objC = iVar.f2003a;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = iVar.f2004b;
        if (i11 == 0) {
            p020ai.r.b(objC);
            MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
            if (mediaLibraryD0 != null) {
                com.apple.android.medialibrary.library.a aVar2 = (com.apple.android.medialibrary.library.a) mediaLibraryD0;
                if (aVar2.r()) {
                    p522zh.m<com.apple.android.medialibrary.results.l> mVarD = aVar2.D(list, null);
                    C1011d c1011d = new C1011d(0);
                    iVar.f2004b = 1;
                    objC = p515z9.j.c(mVarD, c1011d, iVar);
                    if (objC == aVar) {
                        return aVar;
                    }
                }
            }
            return null;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        p020ai.r.b(objC);
        com.apple.android.medialibrary.results.l lVar = (com.apple.android.medialibrary.results.l) objC;
        if (lVar != null) {
            return G.p(lVar, false, null, 4);
        }
        return null;
    }

    public static final MediaEntity i(CollectionItemView collectionItemView) {
        Integer numValueOf = collectionItemView != null ? Integer.valueOf(collectionItemView.getContentType()) : null;
        if ((numValueOf != null && numValueOf.intValue() == 1) || (numValueOf != null && numValueOf.intValue() == 36)) {
            kotlin.jvm.internal.l.e(collectionItemView, "null cannot be cast to non-null type com.apple.android.music.model.Song");
            return new Song((com.apple.android.music.model.Song) collectionItemView);
        }
        if (numValueOf != null && numValueOf.intValue() == 2) {
            kotlin.jvm.internal.l.e(collectionItemView, "null cannot be cast to non-null type com.apple.android.music.model.MusicVideo");
            return new MusicVideo((com.apple.android.music.model.MusicVideo) collectionItemView);
        }
        if (numValueOf != null && numValueOf.intValue() == 27) {
            kotlin.jvm.internal.l.e(collectionItemView, "null cannot be cast to non-null type com.apple.android.music.model.TvEpisode");
            return new TvEpisode((com.apple.android.music.model.TvEpisode) collectionItemView);
        }
        if (numValueOf != null && numValueOf.intValue() == 30) {
            kotlin.jvm.internal.l.e(collectionItemView, "null cannot be cast to non-null type com.apple.android.music.model.Movie");
            return new Movie((com.apple.android.music.model.Movie) collectionItemView);
        }
        if ((numValueOf != null && numValueOf.intValue() == 3) || (numValueOf != null && numValueOf.intValue() == 5)) {
            kotlin.jvm.internal.l.e(collectionItemView, "null cannot be cast to non-null type com.apple.android.music.model.AlbumCollectionItem");
            return new LibraryAlbum((AlbumCollectionItem) collectionItemView);
        }
        if (numValueOf != null && numValueOf.intValue() == 26) {
            kotlin.jvm.internal.l.e(collectionItemView, "null cannot be cast to non-null type com.apple.android.music.model.TvSeason");
            return new TvSeason((com.apple.android.music.model.TvSeason) collectionItemView);
        }
        if (numValueOf != null && numValueOf.intValue() == 6) {
            kotlin.jvm.internal.l.e(collectionItemView, "null cannot be cast to non-null type com.apple.android.music.model.ArtistCollectionItem");
            return new Artist((ArtistCollectionItem) collectionItemView);
        }
        if (numValueOf != null && numValueOf.intValue() == 4) {
            kotlin.jvm.internal.l.e(collectionItemView, "null cannot be cast to non-null type com.apple.android.music.model.PlaylistCollectionItem");
            return new LibraryPlaylist((PlaylistCollectionItem) collectionItemView);
        }
        if (numValueOf != null && numValueOf.intValue() == 8) {
            kotlin.jvm.internal.l.e(collectionItemView, "null cannot be cast to non-null type com.apple.android.music.model.Genre");
            return new Genre((com.apple.android.music.model.Genre) collectionItemView);
        }
        if (numValueOf != null && numValueOf.intValue() == 7) {
            kotlin.jvm.internal.l.e(collectionItemView, "null cannot be cast to non-null type com.apple.android.music.model.Composer");
            return new Composer((com.apple.android.music.model.Composer) collectionItemView);
        }
        if (numValueOf != null && numValueOf.intValue() == 14) {
            kotlin.jvm.internal.l.e(collectionItemView, "null cannot be cast to non-null type com.apple.android.music.model.UploadedVideo");
            return new UploadedVideo((com.apple.android.music.model.UploadedVideo) collectionItemView);
        }
        if (numValueOf != null && numValueOf.intValue() == 52) {
            kotlin.jvm.internal.l.e(collectionItemView, "null cannot be cast to non-null type com.apple.android.music.model.Collaborator");
            return new SocialProfile((Collaborator) collectionItemView);
        }
        if (numValueOf != null && numValueOf.intValue() == 53) {
            kotlin.jvm.internal.l.e(collectionItemView, "null cannot be cast to non-null type com.apple.android.music.model.Reaction");
            return new Reaction((com.apple.android.music.model.Reaction) collectionItemView);
        }
        if (numValueOf != null && numValueOf.intValue() == 9) {
            kotlin.jvm.internal.l.e(collectionItemView, "null cannot be cast to non-null type com.apple.android.music.model.RadioStation");
            return new RadioStation((com.apple.android.music.model.RadioStation) collectionItemView);
        }
        throw new InvalidObjectException("Invalid contentType: " + (collectionItemView != null ? Integer.valueOf(collectionItemView.getContentType()) : null) + " item " + collectionItemView);
    }
}
