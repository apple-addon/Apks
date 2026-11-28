package G8;

import G8.x.d;
import I6.C1314j;
import I6.V;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.download.controller.DownloadService;
import com.apple.android.music.model.Album;
import com.apple.android.music.model.AudioCapability;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.model.BasePlaybackItem;
import com.apple.android.music.model.Playlist;
import com.apple.android.music.playback.model.AudioQuality;
import com.apple.android.music.playback.model.StoreMediaItemMapper;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class x extends SQLiteOpenHelper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Xh.b f5128a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ExecutorService f5129b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Cursor f5130c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p379s8.a f5131d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinkedHashSet f5132e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final LinkedHashSet f5133f;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f5134a;

        static {
            int[] iArr = new int[C8.c.a.values().length];
            try {
                iArr[C8.c.a.DOWNLOAD_PREPARED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[C8.c.a.DOWNLOADING_STARTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[C8.c.a.DOWNLOAD_PROGRESS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[C8.c.a.DOWNLOAD_COMPLETE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[C8.c.a.ERROR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[C8.c.a.DOWNLOAD_PAUSED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[C8.c.a.DOWNLOAD_RESUMED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            f5134a = iArr;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T> implements Dh.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b<T> f5135a = new b<>();

        @Override // Dh.e
        public final /* bridge */ /* synthetic */ void accept(Object obj) {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c<T> implements Dh.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c<T> f5136a = new c<>();

        @Override // Dh.e
        public final void accept(Object obj) {
            Throwable it = (Throwable) obj;
            kotlin.jvm.internal.l.g(it, "it");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d<T1, T2> implements Dh.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ C8.c f5138b;

        public d(C8.c cVar) {
            this.f5138b = cVar;
        }

        @Override // Dh.b
        public final void a(Serializable serializable, Object obj) {
            p522zh.m mVarE;
            SVMediaError sVMediaError = (SVMediaError) obj;
            Throwable th2 = (Throwable) serializable;
            final x xVar = x.this;
            xVar.getClass();
            C8.c cVar = this.f5138b;
            H8.b bVar = cVar.f1925b;
            if (bVar != null) {
                bVar.getFileSize();
            }
            int iH = xVar.h();
            Xh.b bVar2 = xVar.f5128a;
            if (iH == 0) {
                bVar2.c(new C8.h(C8.h.a.ON_START_SANITIZER, null, 0, null, 14));
            }
            H8.b bVar3 = cVar.f1925b;
            if (bVar3 != null) {
                bVar2.c(new C8.h(C8.h.a.ON_DOWNLOAD_AUDIO_ANALYSIS, null, 0, bVar3, 6));
                if (bVar.hasLyrics()) {
                    bVar2.c(new C8.h(C8.h.a.ON_DOWNLOAD_LYRICS, null, 0, cVar.f1925b, 6));
                }
            }
            xVar.v(xVar.getReadableDatabase(), false);
            if (xVar.h() > 0) {
                xVar.r();
            } else {
                bVar2.c(new C8.h(C8.h.a.ON_QUEUE_CONSUMED, null, 0, null, 14));
            }
            final long j10 = bVar != null ? bVar.f6185g : 0L;
            if (j10 != 0) {
                Cursor cursorRawQuery = xVar.getWritableDatabase().rawQuery("SELECT COUNT(*) FROM  downloadable_item WHERE playlist_persistent_id = " + j10, null);
                kotlin.jvm.internal.l.f(cursorRawQuery, "rawQuery(...)");
                cursorRawQuery.moveToFirst();
                int i10 = cursorRawQuery.getInt(0);
                LinkedHashSet linkedHashSet = xVar.f5132e;
                ExecutorService executorService = xVar.f5129b;
                if (i10 == 0) {
                    Dh.e eVar = new Dh.e() { // from class: G8.o
                        @Override // Dh.e
                        public final void accept(Object obj2) {
                            SVMediaError it = (SVMediaError) obj2;
                            kotlin.jvm.internal.l.g(it, "it");
                            Objects.toString(it.code());
                            SVMediaError.a aVarCode = it.code();
                            SVMediaError.a aVar = SVMediaError.a.NoError;
                            x xVar2 = xVar;
                            if (aVarCode != aVar) {
                                Objects.toString(it.code());
                                xVar2.k("Error when setting the item to downloaded after download complete errorCode: " + it.code());
                            }
                            Playlist playlist = new Playlist();
                            playlist.setPersistentId(j10);
                            xVar2.getClass();
                            xVar2.f5128a.c(new C8.h(C8.h.a.ON_COLLECTION_DOWNLOADED, null, 0, playlist, 6));
                        }
                    };
                    p pVar = new p(xVar, 0);
                    linkedHashSet.remove(Long.valueOf(j10));
                    M6.d dVar = new M6.d(MediaLibrary.e.EntityTypeContainer, M6.d.b.ID_TYPE_PID, j10);
                    MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                    if (mediaLibraryD0 != null) {
                        p522zh.m<SVMediaError> mVarS0 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).s0(new M6.a(dVar, null, 0L, 0L, null, null, 0L, 126));
                        Oh.o oVar = Wh.a.f25060a;
                        mVarS0.l(new Oh.d(executorService)).j(eVar, pVar);
                    }
                } else if (!linkedHashSet.contains(Long.valueOf(j10))) {
                    linkedHashSet.add(Long.valueOf(j10));
                    l lVar = new l(j10, xVar);
                    m mVar = new m();
                    M6.d dVar2 = new M6.d(MediaLibrary.e.EntityTypeContainer, M6.d.b.ID_TYPE_PID, j10);
                    MediaLibrary mediaLibraryD1 = com.apple.android.medialibrary.library.a.d0();
                    if (mediaLibraryD1 != null) {
                        com.apple.android.medialibrary.library.a aVar = (com.apple.android.medialibrary.library.a) mediaLibraryD1;
                        if (aVar.isReady()) {
                            C1314j c1314j = new C1314j(aVar.f37778g, dVar2, 2, MediaLibrary.d.SourceLibraryPage, aVar, ((AtomicInteger) aVar.f37776e.f3194a).getAndIncrement());
                            ExecutorService executorService2 = V.f7270e;
                            Oh.o oVar2 = Wh.a.f25060a;
                            Mh.o oVarL = c1314j.l(new Oh.d(executorService2));
                            E6.a aVar2 = aVar.f37775d;
                            mVarE = new Mh.g(new Mh.d(new Mh.f(oVarL, new G6.i(c1314j, aVar2)), new G6.h(c1314j, aVar2)), new G6.j(c1314j, aVar2));
                        } else {
                            mVarE = p522zh.m.e(new A6.b("setCollectionPartiallyDownloaded error, state = " + aVar.f37779h));
                        }
                        Oh.o oVar3 = Wh.a.f25060a;
                        mVarE.l(new Oh.d(executorService)).j(lVar, mVar);
                    }
                }
                cursorRawQuery.close();
            } else {
                long j11 = bVar != null ? bVar.f6184f : 0L;
                if (j11 != 0) {
                    Cursor cursorRawQuery2 = xVar.getWritableDatabase().rawQuery("SELECT COUNT(*) FROM  downloadable_album WHERE persistent_id = " + j11, null);
                    kotlin.jvm.internal.l.f(cursorRawQuery2, "rawQuery(...)");
                    cursorRawQuery2.moveToFirst();
                    int i11 = cursorRawQuery2.getInt(0);
                    LinkedHashSet linkedHashSet2 = xVar.f5133f;
                    if (i11 == 0) {
                        linkedHashSet2.remove(Long.valueOf(j11));
                        Album album = new Album();
                        album.setPersistentId(j11);
                        bVar2.c(new C8.h(C8.h.a.ON_COLLECTION_DOWNLOADED, null, 0, album, 6));
                    } else if (!linkedHashSet2.contains(Long.valueOf(j11))) {
                        linkedHashSet2.add(Long.valueOf(j11));
                        bVar2.c(new C8.h(C8.h.a.ON_COLLECTIONS_DOWNLOADING_REFRESH, null, 0, null, 14));
                    }
                    cursorRawQuery2.close();
                }
            }
            if (th2 == null) {
                if ((sVMediaError != null ? sVMediaError.code() : null) == SVMediaError.a.NoError) {
                    return;
                }
            }
            Objects.toString(sVMediaError != null ? sVMediaError.code() : null);
            xVar.k("Error when setting the item to downloaded after download complete errorCode: " + (sVMediaError != null ? sVMediaError.code() : null));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e<T> implements Dh.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final e<T> f5139a = new e<>();

        @Override // Dh.e
        public final /* bridge */ /* synthetic */ void accept(Object obj) {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f<T> implements Dh.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final f<T> f5140a = new f<>();

        @Override // Dh.e
        public final void accept(Object obj) {
            Throwable it = (Throwable) obj;
            kotlin.jvm.internal.l.g(it, "it");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g<T> implements Dh.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final g<T> f5141a = new g<>();

        @Override // Dh.e
        public final /* bridge */ /* synthetic */ void accept(Object obj) {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h<T> implements Dh.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final h<T> f5142a = new h<>();

        @Override // Dh.e
        public final void accept(Object obj) {
            Throwable it = (Throwable) obj;
            kotlin.jvm.internal.l.g(it, "it");
        }
    }

    public x(DownloadService downloadService, String str) {
        super(downloadService, str, (SQLiteDatabase.CursorFactory) null, 8);
        this.f5132e = new LinkedHashSet();
        this.f5133f = new LinkedHashSet();
        getWritableDatabase().isOpen();
        getWritableDatabase().getVersion();
        this.f5128a = new Xh.b();
        this.f5129b = Executors.newSingleThreadExecutor();
        this.f5130c = null;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0046 A[Catch: Exception -> 0x0042, TRY_LEAVE, TryCatch #2 {Exception -> 0x0042, blocks: (B:20:0x003c, B:24:0x0046), top: B:55:0x003c }] */
    public static void u(SQLiteDatabase sQLiteDatabase) {
        if (sQLiteDatabase != null) {
            sQLiteDatabase.execSQL("DELETE FROM downloadable_item;");
        }
        if (sQLiteDatabase != null) {
            sQLiteDatabase.execSQL("DELETE FROM downloadable_album;");
        }
        if (sQLiteDatabase != null) {
            sQLiteDatabase.execSQL("DELETE FROM downloadable_playlist;");
        }
        if (sQLiteDatabase != null) {
            sQLiteDatabase.execSQL("DROP INDEX IF EXISTS downloadable_item_playback_id;");
        }
        if (sQLiteDatabase != null) {
            sQLiteDatabase.execSQL("DROP INDEX IF EXISTS downloadable_item_album_id;");
        }
        if (sQLiteDatabase != null) {
            sQLiteDatabase.execSQL("DROP INDEX IF EXISTS downloadable_item_playlist_id;");
        }
        if (sQLiteDatabase != null) {
            sQLiteDatabase.execSQL("DROP INDEX IF EXISTS downloadable_album_id;");
        }
        if (sQLiteDatabase != null) {
            sQLiteDatabase.execSQL("DROP INDEX IF EXISTS downloadable_playlist_global_id;");
        }
        if (sQLiteDatabase != null) {
            try {
                sQLiteDatabase.execSQL("DROP INDEX IF EXISTS downloadable_item_artist_id;");
                if (sQLiteDatabase != null) {
                    sQLiteDatabase.execSQL("DROP INDEX IF EXISTS downloadable_artist_id;");
                }
            } catch (Exception e10) {
                p080dc.c.e("Exception in dropSchema " + e10.getMessage());
            }
        } else if (sQLiteDatabase != null) {
            sQLiteDatabase.execSQL("DROP INDEX IF EXISTS downloadable_artist_id;");
        }
        if (sQLiteDatabase != null) {
            sQLiteDatabase.execSQL("DROP TRIGGER IF EXISTS max_retry_count;");
        }
        if (sQLiteDatabase != null) {
            sQLiteDatabase.execSQL("DROP TRIGGER IF EXISTS deorphan_downloadable_album;");
        }
        if (sQLiteDatabase != null) {
            sQLiteDatabase.execSQL("DROP TRIGGER IF EXISTS deorphan_downloadable_playlist;");
        }
        if (sQLiteDatabase != null) {
            try {
                sQLiteDatabase.execSQL("DROP TRIGGER IF EXISTS deorphan_downloadable_artist;");
            } catch (Exception e11) {
                p080dc.c.e("Exception in dropSchema " + e11.getMessage());
            }
        }
        if (sQLiteDatabase != null) {
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS downloadable_item;");
        }
        if (sQLiteDatabase != null) {
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS downloadable_album;");
        }
        if (sQLiteDatabase != null) {
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS downloadable_playlist;");
        }
        if (sQLiteDatabase != null) {
            try {
                sQLiteDatabase.execSQL("DROP TABLE IF EXISTS downloadable_artist;");
            } catch (Exception e12) {
                p080dc.c.e("Exception in dropSchema " + e12.getMessage());
            }
        }
        E.a.d(sQLiteDatabase);
    }

    public final void a() {
        Mh.j jVar = new Mh.j(new Callable() { // from class: G8.c
            @Override // java.util.concurrent.Callable
            public final Object call() {
                x xVar = this.f5087a;
                if (xVar.getWritableDatabase().isOpen()) {
                    xVar.f5128a.c(new C8.h(C8.h.a.ON_QUEUE_CLEARED, null, 0, null, 14));
                    xVar.getWritableDatabase().delete("downloadable_item", null, null);
                    xVar.getWritableDatabase().delete("downloadable_album", null, null);
                    xVar.getWritableDatabase().delete("downloadable_playlist", null, null);
                } else {
                    xVar.k("clear() ERROR writableDatabase is not opened");
                }
                return Unit.f62964a;
            }
        });
        Oh.o oVar = Wh.a.f25060a;
        jVar.l(new Oh.d(this.f5129b)).j(b.f5135a, c.f5136a);
    }

    public final synchronized ArrayList b() {
        ArrayList arrayList;
        Cursor cursorRawQuery = getReadableDatabase() != null ? getReadableDatabase().rawQuery("SELECT * FROM  downloadable_item ", null) : null;
        arrayList = new ArrayList();
        if (cursorRawQuery != null) {
            while (cursorRawQuery.moveToNext()) {
                H8.b bVarG = G.b.g(cursorRawQuery);
                kotlin.jvm.internal.l.d(bVarG);
                arrayList.add(bVarG);
            }
        }
        if (cursorRawQuery != null) {
            cursorRawQuery.close();
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0030  */
    public final A c(BaseContentItem contentItem) {
        kotlin.jvm.internal.l.g(contentItem, "contentItem");
        int contentType = contentItem.getContentType();
        A aT = A.NONE;
        if (contentType != 27 && contentType != 30 && contentType != 36) {
            switch (contentType) {
                case 1:
                case 2:
                    aT = t(contentItem, "downloadable_item");
                    break;
                case 3:
                case 5:
                    aT = t(contentItem, "downloadable_album");
                    break;
                case 4:
                    aT = t(contentItem, "downloadable_playlist");
                    break;
                case 6:
                    aT = t(contentItem, "downloadable_artist");
                    break;
            }
        } else {
            aT = t(contentItem, "downloadable_item");
        }
        contentItem.getTitle();
        contentItem.getPersistentId();
        aT.a();
        return aT;
    }

    public final int h() {
        Cursor cursorRawQuery = getWritableDatabase().rawQuery("SELECT COUNT(*) FROM  downloadable_item", null);
        kotlin.jvm.internal.l.f(cursorRawQuery, "rawQuery(...)");
        cursorRawQuery.moveToFirst();
        int i10 = cursorRawQuery.getInt(0);
        cursorRawQuery.close();
        return i10;
    }

    public final void i(final C8.c downloadEvent) {
        kotlin.jvm.internal.l.g(downloadEvent, "downloadEvent");
        Objects.toString(downloadEvent.f1924a);
        Mh.j jVar = new Mh.j(new Callable() { // from class: G8.n
            @Override // java.util.concurrent.Callable
            public final Object call() {
                AudioCapability audioCapability;
                String str;
                x xVar = this.f5109a;
                if (xVar.getWritableDatabase().isOpen()) {
                    C8.c cVar = downloadEvent;
                    int i10 = x.a.f5134a[cVar.f1924a.ordinal()];
                    String str2 = "";
                    C8.c.a aVar = cVar.f1924a;
                    H8.b bVar = cVar.f1925b;
                    switch (i10) {
                        case 1:
                            xVar.getWritableDatabase().execSQL("UPDATE downloadable_item SET download_state = " + A.PREPARED.a() + " WHERE persistent_id = " + (bVar != null ? Long.valueOf(bVar.f6179a) : null));
                            xVar.v(xVar.getReadableDatabase(), false);
                            xVar.r();
                            break;
                        case 2:
                            SQLiteDatabase writableDatabase = xVar.getWritableDatabase();
                            int iA = A.DOWNLOADING.a();
                            if (cVar instanceof C8.i) {
                                str2 = ", file_size = 0 ";
                            }
                            writableDatabase.execSQL("UPDATE downloadable_item SET download_state = " + iA + " " + str2 + "WHERE persistent_id = " + (bVar != null ? Long.valueOf(bVar.f6179a) : null));
                            xVar.v(xVar.getReadableDatabase(), false);
                            xVar.r();
                            break;
                        case 3:
                            C8.g gVar = (C8.g) cVar;
                            Objects.toString(aVar);
                            xVar.getWritableDatabase().execSQL("UPDATE downloadable_item SET download_progress = " + gVar.f1942c + ", file_size = " + gVar.f1943d + " WHERE persistent_id = " + (bVar != null ? Long.valueOf(bVar.f6179a) : null));
                            break;
                        case 4:
                            boolean z10 = cVar instanceof C8.a;
                            C8.a aVar2 = z10 ? (C8.a) cVar : null;
                            AudioQuality audioQuality = aVar2 != null ? aVar2.f1923c : null;
                            Objects.toString(aVar);
                            Objects.toString(audioQuality);
                            xVar.getWritableDatabase().execSQL("DELETE FROM  downloadable_item WHERE persistent_id = " + (bVar != null ? Long.valueOf(bVar.f6179a) : null));
                            long j10 = bVar != null ? bVar.f6179a : 0L;
                            if (j10 != 0) {
                                M6.d dVar = new M6.d(MediaLibrary.e.EntityTypeTrack, M6.d.b.ID_TYPE_PID, j10);
                                long fileSize = bVar != null ? bVar.getFileSize() : 0L;
                                String str3 = (bVar == null || (str = bVar.f6190y) == null) ? "" : str;
                                long j11 = bVar != null ? bVar.f6185g : 0L;
                                C8.a aVar3 = z10 ? (C8.a) cVar : null;
                                AudioQuality audioQuality2 = aVar3 != null ? aVar3.f1923c : null;
                                switch (audioQuality2 == null ? -1 : J8.a.f9294a[audioQuality2.ordinal()]) {
                                    case 1:
                                    case 2:
                                        audioCapability = AudioCapability.StereoLossy;
                                        break;
                                    case 3:
                                        audioCapability = AudioCapability.Lossless;
                                        break;
                                    case 4:
                                        audioCapability = AudioCapability.HiResLossless;
                                        break;
                                    case 5:
                                        audioCapability = AudioCapability.DolbyAtmos;
                                        break;
                                    case 6:
                                        audioCapability = AudioCapability.Surround;
                                        break;
                                    case 7:
                                        audioCapability = AudioCapability.Undefined;
                                        break;
                                    default:
                                        audioCapability = AudioCapability.Undefined;
                                        break;
                                }
                                AudioCapability audioCapability2 = audioCapability;
                                MediaLibrary.e eVarC = dVar.c();
                                Integer.toHexString(audioCapability2.getValue());
                                Objects.toString(eVarC);
                                MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                if (mediaLibraryD0 != null) {
                                    ((com.apple.android.medialibrary.library.a) mediaLibraryD0).s0(new M6.a(dVar, str3, fileSize, j11, audioCapability2, null, 0L, 96)).b(new Hh.d(xVar.new d(cVar)));
                                }
                            }
                            break;
                        case 5:
                            Integer numValueOf = bVar != null ? Integer.valueOf(bVar.f6189x) : null;
                            kotlin.jvm.internal.l.d(numValueOf);
                            int iIntValue = numValueOf.intValue() + 1;
                            SQLiteDatabase writableDatabase2 = xVar.getWritableDatabase();
                            int iA2 = A.IDLE.a();
                            long j12 = bVar.f6179a;
                            StringBuilder sbD = A.e.d("UPDATE downloadable_item SET retry_count =", iIntValue, ",download_progress = 0, download_state = ", iA2, ", file_size = 0 WHERE persistent_id = ");
                            sbD.append(j12);
                            writableDatabase2.execSQL(sbD.toString());
                            if (xVar.v(xVar.getReadableDatabase(), false)) {
                                xVar.r();
                                if (iIntValue >= 3) {
                                    xVar.o(bVar);
                                }
                            }
                            break;
                        case 6:
                            Long lValueOf = bVar != null ? Long.valueOf(bVar.f6179a) : null;
                            if (lValueOf != null) {
                                xVar.getWritableDatabase().execSQL("UPDATE downloadable_item SET download_state = " + A.PAUSED.a() + " WHERE persistent_id = " + lValueOf);
                                xVar.v(xVar.getReadableDatabase(), false);
                                xVar.f5128a.c(new C8.h(C8.h.a.ON_ITEM_PAUSED, null, 0, bVar, 6));
                            }
                            break;
                        case 7:
                            Long lValueOf2 = bVar != null ? Long.valueOf(bVar.f6179a) : null;
                            if (lValueOf2 != null) {
                                xVar.getWritableDatabase().execSQL("UPDATE downloadable_item SET download_state = " + A.IDLE.a() + " WHERE persistent_id = " + lValueOf2);
                                xVar.v(xVar.getReadableDatabase(), false);
                                xVar.r();
                            }
                            break;
                        default:
                            Objects.toString(aVar);
                            break;
                    }
                } else {
                    xVar.k("handleDownloadableStatusEvent() ERROR writableDatabase is not opened");
                }
                return Unit.f62964a;
            }
        });
        Oh.o oVar = Wh.a.f25060a;
        jVar.l(new Oh.d(this.f5129b)).j(e.f5139a, f.f5140a);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0043  */
    public final boolean j(BasePlaybackItem basePlaybackItem, long j10, boolean z10) {
        Long lValueOf;
        int playbackEndpointType = basePlaybackItem.getPlaybackEndpointType();
        if (playbackEndpointType == 1) {
            String id2 = basePlaybackItem.getId();
            if (id2 != null) {
                lValueOf = Long.valueOf(Long.parseLong(id2));
            } else {
                lValueOf = null;
            }
        } else if (playbackEndpointType == 2) {
            lValueOf = Long.valueOf(basePlaybackItem.getCloudId());
        } else if (playbackEndpointType != 3) {
            lValueOf = -1L;
        } else {
            String subscriptionStoreId = basePlaybackItem.getSubscriptionStoreId();
            if (subscriptionStoreId == null || subscriptionStoreId.length() == 0) {
                String id3 = basePlaybackItem.getId();
                if (id3 != null) {
                    lValueOf = Long.valueOf(Long.parseLong(id3));
                } else {
                    lValueOf = null;
                }
            } else {
                String subscriptionStoreId2 = basePlaybackItem.getSubscriptionStoreId();
                kotlin.jvm.internal.l.f(subscriptionStoreId2, "getSubscriptionStoreId(...)");
                lValueOf = Long.valueOf(Long.parseLong(subscriptionStoreId2));
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put(StoreMediaItemMapper.COLUMN_PERSISTENT_ID, Long.valueOf(basePlaybackItem.getPersistentId()));
        contentValues.put("playback_id", lValueOf);
        contentValues.put("playback_endpoint_type", Integer.valueOf(basePlaybackItem.getPlaybackEndpointType()));
        contentValues.put("media_type", Integer.valueOf(basePlaybackItem.getContentType()));
        contentValues.put("title", basePlaybackItem.getTitle());
        contentValues.put("album_persistent_id", Long.valueOf(basePlaybackItem.getCollectionPersistentId()));
        contentValues.put("playlist_persistent_id", Long.valueOf(j10));
        contentValues.put("artist_id", basePlaybackItem.getArtistId());
        contentValues.put("artist_name", basePlaybackItem.getArtistName());
        contentValues.put("track_number", Integer.valueOf(basePlaybackItem.trackNumber));
        contentValues.put("disc_number", Integer.valueOf(basePlaybackItem.discNumber));
        contentValues.put("download_state", Integer.valueOf((z10 ? A.PAUSED : A.IDLE).a()));
        contentValues.put("download_progress", (Integer) 0);
        contentValues.put("file_size", (Integer) 0);
        contentValues.put("retry_count", (Integer) 0);
        contentValues.put("artwork_token", basePlaybackItem.getArtworkToken());
        contentValues.put("explicit_content", Integer.valueOf(basePlaybackItem.isExplicit() ? 1 : 0));
        contentValues.put("download_params", basePlaybackItem.getDownloadParams());
        contentValues.put("has_lyrics", Integer.valueOf(basePlaybackItem.hasLyrics() ? 1 : 0));
        basePlaybackItem.getPersistentId();
        basePlaybackItem.getTitle();
        return getWritableDatabase().insert("downloadable_item", null, contentValues) > -1;
    }

    public final void k(String str) {
        if (this.f5131d != null) {
            String errorMessage = "DownloadQueueImpl " + str;
            kotlin.jvm.internal.l.g(errorMessage, "errorMessage");
            C1147a c1147a = new C1147a(errorMessage);
            c1147a.getMessage();
            p080dc.c.c(c1147a);
        }
    }

    public final void l(BaseContentItem baseContentItem) {
        this.f5128a.c(new C8.h(C8.h.a.ON_COLLECTION_DOWNLOADING, null, 0, baseContentItem, 6));
    }

    public final void m() {
        p379s8.a aVar = this.f5131d;
        if (aVar != null) {
            aVar.b(new B8.a(B8.a.EnumC0014a.ERROR_EXPLICIT_ITEM_DETECTED, 0));
        }
    }

    public final void n(BasePlaybackItem basePlaybackItem, BaseContentItem baseContentItem) {
        this.f5128a.c(new C8.h(C8.h.a.ON_ITEM_ADDED, Bd.c.l(G.b.h(basePlaybackItem)), 1, baseContentItem));
    }

    public final void o(H8.b bVar) {
        String str = bVar.f6183e;
        C8.h hVar = new C8.h(C8.h.a.ON_ITEM_REMOVED, Bd.c.l(bVar), 0, null, 12);
        Xh.b bVar2 = this.f5128a;
        bVar2.c(hVar);
        Cursor cursorRawQuery = getWritableDatabase().rawQuery("SELECT COUNT(*) FROM  downloadable_item", null);
        kotlin.jvm.internal.l.f(cursorRawQuery, "rawQuery(...)");
        cursorRawQuery.moveToFirst();
        if (cursorRawQuery.getInt(0) < 1) {
            bVar2.c(new C8.h(C8.h.a.ON_QUEUE_CONSUMED, null, 0, null, 14));
        }
        cursorRawQuery.close();
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        E.a.d(sQLiteDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onOpen(SQLiteDatabase sQLiteDatabase) {
        super.onOpen(sQLiteDatabase);
        v(sQLiteDatabase, false);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
        try {
            u(sQLiteDatabase);
        } catch (Exception e10) {
            e10.getMessage();
            k("onUpgrade ERROR msg: " + e10.getMessage());
        }
    }

    public final void p(int i10) {
        this.f5128a.c(new C8.h(C8.h.a.ON_ITEMS_ADDED, null, i10, null, 10));
    }

    public final void r() {
        this.f5128a.c(new C8.h(C8.h.a.ON_QUEUE_CHANGED, null, 0, null, 14));
    }

    public final A t(BaseContentItem baseContentItem, String str) {
        A a10 = A.NONE;
        try {
            if (getReadableDatabase().isOpen()) {
                baseContentItem.getTitle();
                baseContentItem.getContentType();
                baseContentItem.getPersistentId();
                Cursor cursorRawQuery = getReadableDatabase().rawQuery("SELECT " + str + ".download_state FROM " + str + " WHERE " + str + ".persistent_id = ?", new String[]{String.valueOf(baseContentItem.getPersistentId())});
                kotlin.jvm.internal.l.f(cursorRawQuery, "rawQuery(...)");
                if (cursorRawQuery.moveToFirst()) {
                    int i10 = cursorRawQuery.getInt(0);
                    A a11 = A.IDLE;
                    if (i10 == a11.a()) {
                        a10 = a11;
                    } else {
                        a11 = A.DOWNLOADING;
                        if (i10 != a11.a()) {
                            a11 = A.DOWNLOADED;
                            if (i10 != a11.a()) {
                                a11 = A.PREPARED;
                                if (i10 != a11.a()) {
                                    a11 = A.PAUSED;
                                    if (i10 == a11.a()) {
                                    }
                                }
                            }
                        }
                        a10 = a11;
                    }
                }
                a10.getClass();
                cursorRawQuery.close();
            }
            return a10;
        } catch (Exception unused) {
            baseContentItem.getContentType();
            return a10;
        }
    }

    public final boolean v(SQLiteDatabase sQLiteDatabase, boolean z10) {
        boolean z11;
        synchronized (this) {
            z11 = false;
            if (sQLiteDatabase != null) {
                try {
                    Cursor cursor = this.f5130c;
                    int position = cursor != null ? cursor.getPosition() : 0;
                    Cursor cursor2 = this.f5130c;
                    int count = cursor2 != null ? cursor2.getCount() : 0;
                    if (position == -1 || position + 1 >= count || z10) {
                        this.f5130c = sQLiteDatabase.rawQuery("SELECT * FROM  downloadable_item WHERE download_state = " + A.IDLE.a(), null);
                    }
                    Cursor cursor3 = this.f5130c;
                    if (cursor3 != null) {
                        cursor3.getPosition();
                    }
                    Cursor cursor4 = this.f5130c;
                    if (cursor4 != null) {
                        cursor4.getCount();
                    }
                    z11 = true;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            Unit unit = Unit.f62964a;
        }
        return z11;
    }

    public final void w(final BaseContentItem contentItem) {
        kotlin.jvm.internal.l.g(contentItem, "contentItem");
        contentItem.getTitle();
        contentItem.getPersistentId();
        contentItem.toString();
        Mh.j jVar = new Mh.j(new Callable() { // from class: G8.q
            /* JADX WARN: Code duplicated, block: B:22:0x00f5  */
            /* JADX WARN: Code duplicated, block: B:24:0x00ff  */
            /* JADX WARN: Code duplicated, block: B:26:0x011f  */
            /* JADX WARN: Code duplicated, block: B:27:0x0125  */
            /* JADX WARN: Code duplicated, block: B:29:0x0129  */
            /* JADX WARN: Code duplicated, block: B:30:0x0133  */
            /* JADX WARN: Code duplicated, block: B:31:0x0139  */
            @Override // java.util.concurrent.Callable
            public final Object call() {
                int i10 = 1;
                int i11 = 0;
                x xVar = this.f5115a;
                if (xVar.getWritableDatabase().isOpen()) {
                    BaseContentItem baseContentItem = contentItem;
                    int contentType = baseContentItem.getContentType();
                    if (contentType != 27 && contentType != 30 && contentType != 36) {
                        ExecutorService executorService = xVar.f5129b;
                        switch (contentType) {
                            case 1:
                            case 2:
                                if (xVar.t(baseContentItem, "downloadable_item") == A.NONE) {
                                    xVar.k("removeFromQueue() ERROR item is not in the queue anymore");
                                } else {
                                    xVar.getWritableDatabase().execSQL("DELETE FROM downloadable_item WHERE downloadable_item.persistent_id = ?", new Long[]{Long.valueOf(baseContentItem.getPersistentId())});
                                    xVar.v(xVar.getReadableDatabase(), true);
                                    if (baseContentItem instanceof H8.b) {
                                        xVar.o((H8.b) baseContentItem);
                                    } else if (!(baseContentItem instanceof BasePlaybackItem)) {
                                        xVar.k("removeFromQueue() ERROR contentItem is not a DownloadQueueItem");
                                    } else {
                                        xVar.o(G.b.h((BasePlaybackItem) baseContentItem));
                                    }
                                }
                                break;
                            case 3:
                            case 5:
                                v vVar = new v(xVar);
                                w wVar = new w(xVar, i11);
                                N6.f.a aVar = new N6.f.a();
                                aVar.f13156n = true;
                                aVar.f13181f = false;
                                aVar.f13178c = N6.g.a.None;
                                MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                if (mediaLibraryD0 != null) {
                                    p522zh.m<com.apple.android.medialibrary.results.l> mVarD = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).d(new M6.d(MediaLibrary.e.EntityTypeAlbum, M6.d.b.ID_TYPE_PID, baseContentItem.getPersistentId()), new N6.f(aVar));
                                    Oh.o oVar = Wh.a.f25060a;
                                    mVarD.l(new Oh.d(executorService)).j(vVar, wVar);
                                }
                                break;
                            case 4:
                                s sVar = new s(xVar, i11);
                                t tVar = new t(xVar, 0);
                                N6.f.a aVar2 = new N6.f.a();
                                aVar2.f13156n = true;
                                aVar2.f13181f = false;
                                aVar2.f13178c = N6.g.a.None;
                                MediaLibrary mediaLibraryD1 = com.apple.android.medialibrary.library.a.d0();
                                if (mediaLibraryD1 != null) {
                                    p522zh.m<com.apple.android.medialibrary.results.l> mVarE = ((com.apple.android.medialibrary.library.a) mediaLibraryD1).e(new M6.d(MediaLibrary.e.EntityTypeContainer, M6.d.b.ID_TYPE_PID, baseContentItem.getPersistentId()), new N6.f(aVar2));
                                    Oh.o oVar2 = Wh.a.f25060a;
                                    mVarE.l(new Oh.d(executorService)).j(sVar, tVar);
                                }
                                break;
                            case 6:
                                r rVar = new r(xVar, 0);
                                Ea.m mVar = new Ea.m(xVar, i10);
                                N6.f.a aVar3 = new N6.f.a();
                                aVar3.f13156n = true;
                                aVar3.f13181f = false;
                                aVar3.f13178c = N6.g.a.None;
                                MediaLibrary mediaLibraryD2 = com.apple.android.medialibrary.library.a.d0();
                                if (mediaLibraryD2 != null) {
                                    p522zh.m<com.apple.android.medialibrary.results.l> mVarK = ((com.apple.android.medialibrary.library.a) mediaLibraryD2).k(new M6.d(MediaLibrary.e.EntityTypeAlbumArtist, M6.d.b.ID_TYPE_PID, baseContentItem.getPersistentId()), new N6.f(aVar3));
                                    Oh.o oVar3 = Wh.a.f25060a;
                                    mVarK.l(new Oh.d(executorService)).j(rVar, mVar);
                                }
                                break;
                        }
                    } else if (xVar.t(baseContentItem, "downloadable_item") == A.NONE) {
                        xVar.getWritableDatabase().execSQL("DELETE FROM downloadable_item WHERE downloadable_item.persistent_id = ?", new Long[]{Long.valueOf(baseContentItem.getPersistentId())});
                        xVar.v(xVar.getReadableDatabase(), true);
                        if (baseContentItem instanceof H8.b) {
                            xVar.o((H8.b) baseContentItem);
                        } else if (!(baseContentItem instanceof BasePlaybackItem)) {
                            xVar.o(G.b.h((BasePlaybackItem) baseContentItem));
                        } else {
                            xVar.k("removeFromQueue() ERROR contentItem is not a DownloadQueueItem");
                        }
                    } else {
                        xVar.k("removeFromQueue() ERROR item is not in the queue anymore");
                    }
                } else {
                    xVar.k("removeFromQueue() ERROR writableDatabase is not OPEN");
                }
                return Unit.f62964a;
            }
        });
        Oh.o oVar = Wh.a.f25060a;
        jVar.l(new Oh.d(this.f5129b)).j(g.f5141a, h.f5142a);
    }
}
