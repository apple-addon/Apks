package p138G8;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.AbstractC10525l;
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
import kotlin.jvm.internal.C19981l;
import p000A.C0004e;
import p006A6.C0076b;
import p030B8.C0265a;
import p035Bd.C0354c;
import p052C8.C0566a;
import p052C8.C0568c;
import p052C8.C0572g;
import p052C8.C0573h;
import p052C8.C0574i;
import p083Dh.InterfaceC0870b;
import p083Dh.InterfaceC0873e;
import p087E.C0911a;
import p094E6.C1002a;
import p098Ea.C1054m;
import p1000zh.AbstractC25927m;
import p129G.C1477b;
import p136G6.C1569h;
import p136G6.C1570i;
import p136G6.C1571j;
import p138G8.C1603x.d;
import p159H8.C1909b;
import p167Hh.C1971d;
import p177I6.AbstractC2287V;
import p177I6.C2297j;
import p200J8.C2853a;
import p259M6.C3648a;
import p259M6.C3651d;
import p270Mh.C3750d;
import p270Mh.C3752f;
import p270Mh.C3753g;
import p270Mh.C3756j;
import p270Mh.C3761o;
import p280N6.C3918f;
import p280N6.InterfaceC3919g;
import p311Oh.C4507d;
import p311Oh.C4518o;
import p475Wh.C7482a;
import p494Xh.C7846b;
import p603dc.C18088c;
import p870s8.C23119a;

/* JADX INFO: renamed from: G8.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C1603x extends SQLiteOpenHelper {

    /* JADX INFO: renamed from: a */
    public final C7846b f5166a;

    /* JADX INFO: renamed from: b */
    public final ExecutorService f5167b;

    /* JADX INFO: renamed from: c */
    public Cursor f5168c;

    /* JADX INFO: renamed from: d */
    public C23119a f5169d;

    /* JADX INFO: renamed from: e */
    public final LinkedHashSet f5170e;

    /* JADX INFO: renamed from: f */
    public final LinkedHashSet f5171f;

    /* JADX INFO: renamed from: G8.x$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f5172a;

        static {
            int[] iArr = new int[C0568c.a.values().length];
            try {
                iArr[C0568c.a.DOWNLOAD_PREPARED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[C0568c.a.DOWNLOADING_STARTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[C0568c.a.DOWNLOAD_PROGRESS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[C0568c.a.DOWNLOAD_COMPLETE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[C0568c.a.ERROR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[C0568c.a.DOWNLOAD_PAUSED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[C0568c.a.DOWNLOAD_RESUMED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            f5172a = iArr;
        }
    }

    /* JADX INFO: renamed from: G8.x$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T> implements InterfaceC0873e {

        /* JADX INFO: renamed from: a */
        public static final b<T> f5173a = new b<>();

        @Override // p083Dh.InterfaceC0873e
        public final /* bridge */ /* synthetic */ void accept(Object obj) {
        }
    }

    /* JADX INFO: renamed from: G8.x$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c<T> implements InterfaceC0873e {

        /* JADX INFO: renamed from: a */
        public static final c<T> f5174a = new c<>();

        @Override // p083Dh.InterfaceC0873e
        public final void accept(Object obj) {
            Throwable it = (Throwable) obj;
            C19981l.m26525g(it, "it");
        }
    }

    /* JADX INFO: renamed from: G8.x$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d<T1, T2> implements InterfaceC0870b {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C0568c f5176b;

        public d(C0568c c0568c) {
            this.f5176b = c0568c;
        }

        @Override // p083Dh.InterfaceC0870b
        /* JADX INFO: renamed from: a */
        public final void mo1534a(Serializable serializable, Object obj) {
            AbstractC25927m abstractC25927mM32286e;
            SVMediaError sVMediaError = (SVMediaError) obj;
            Throwable th2 = (Throwable) serializable;
            final C1603x c1603x = C1603x.this;
            c1603x.getClass();
            C0568c c0568c = this.f5176b;
            C1909b c1909b = c0568c.f1921b;
            if (c1909b != null) {
                c1909b.getFileSize();
            }
            int iM2685h = c1603x.m2685h();
            C7846b c7846b = c1603x.f5166a;
            if (iM2685h == 0) {
                c7846b.mo1744c(new C0573h(C0573h.a.ON_START_SANITIZER, null, 0, null, 14));
            }
            C1909b c1909b2 = c0568c.f1921b;
            if (c1909b2 != null) {
                c7846b.mo1744c(new C0573h(C0573h.a.ON_DOWNLOAD_AUDIO_ANALYSIS, null, 0, c1909b2, 6));
                if (c1909b.hasLyrics()) {
                    c7846b.mo1744c(new C0573h(C0573h.a.ON_DOWNLOAD_LYRICS, null, 0, c0568c.f1921b, 6));
                }
            }
            c1603x.m2696v(c1603x.getReadableDatabase(), false);
            if (c1603x.m2685h() > 0) {
                c1603x.m2694r();
            } else {
                c7846b.mo1744c(new C0573h(C0573h.a.ON_QUEUE_CONSUMED, null, 0, null, 14));
            }
            final long j10 = c1909b != null ? c1909b.f6238g : 0L;
            if (j10 != 0) {
                Cursor cursorRawQuery = c1603x.getWritableDatabase().rawQuery("SELECT COUNT(*) FROM  downloadable_item WHERE playlist_persistent_id = " + j10, null);
                C19981l.m26524f(cursorRawQuery, "rawQuery(...)");
                cursorRawQuery.moveToFirst();
                int i10 = cursorRawQuery.getInt(0);
                LinkedHashSet linkedHashSet = c1603x.f5170e;
                ExecutorService executorService = c1603x.f5167b;
                if (i10 == 0) {
                    InterfaceC0873e interfaceC0873e = new InterfaceC0873e() { // from class: G8.o
                        @Override // p083Dh.InterfaceC0873e
                        public final void accept(Object obj2) {
                            SVMediaError it = (SVMediaError) obj2;
                            C19981l.m26525g(it, "it");
                            Objects.toString(it.code());
                            SVMediaError.EnumC10513a enumC10513aCode = it.code();
                            SVMediaError.EnumC10513a enumC10513a = SVMediaError.EnumC10513a.NoError;
                            C1603x c1603x2 = c1603x;
                            if (enumC10513aCode != enumC10513a) {
                                Objects.toString(it.code());
                                c1603x2.m2688k("Error when setting the item to downloaded after download complete errorCode: " + it.code());
                            }
                            Playlist playlist = new Playlist();
                            playlist.setPersistentId(j10);
                            c1603x2.getClass();
                            c1603x2.f5166a.mo1744c(new C0573h(C0573h.a.ON_COLLECTION_DOWNLOADED, null, 0, playlist, 6));
                        }
                    };
                    C1595p c1595p = new C1595p(c1603x, 0);
                    linkedHashSet.remove(Long.valueOf(j10));
                    C3651d c3651d = new C3651d(MediaLibrary.EnumC10500e.EntityTypeContainer, C3651d.b.ID_TYPE_PID, j10);
                    MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
                    if (mediaLibraryM15114d0 != null) {
                        AbstractC25927m<SVMediaError> abstractC25927mM15137s0 = ((C10503a) mediaLibraryM15114d0).m15137s0(new C3648a(c3651d, null, 0L, 0L, null, null, 0L, 126));
                        C4518o c4518o = C7482a.f25397a;
                        abstractC25927mM15137s0.m32296l(new C4507d(executorService)).m32295j(interfaceC0873e, c1595p);
                    }
                } else if (!linkedHashSet.contains(Long.valueOf(j10))) {
                    linkedHashSet.add(Long.valueOf(j10));
                    C1591l c1591l = new C1591l(j10, c1603x);
                    C1592m c1592m = new C1592m();
                    C3651d c3651d2 = new C3651d(MediaLibrary.EnumC10500e.EntityTypeContainer, C3651d.b.ID_TYPE_PID, j10);
                    MediaLibrary mediaLibraryM15114d1 = C10503a.m15114d0();
                    if (mediaLibraryM15114d1 != null) {
                        C10503a c10503a = (C10503a) mediaLibraryM15114d1;
                        if (c10503a.isReady()) {
                            C2297j c2297j = new C2297j(c10503a.f38371g, c3651d2, 2, MediaLibrary.EnumC10499d.SourceLibraryPage, c10503a, ((AtomicInteger) c10503a.f38369e.f3199a).getAndIncrement());
                            ExecutorService executorService2 = AbstractC2287V.f7345e;
                            C4518o c4518o2 = C7482a.f25397a;
                            C3761o c3761oM32296l = c2297j.m32296l(new C4507d(executorService2));
                            C1002a c1002a = c10503a.f38368d;
                            abstractC25927mM32286e = new C3753g(new C3750d(new C3752f(c3761oM32296l, new C1570i(c2297j, c1002a)), new C1569h(c2297j, c1002a)), new C1571j(c2297j, c1002a));
                        } else {
                            abstractC25927mM32286e = AbstractC25927m.m32286e(new C0076b("setCollectionPartiallyDownloaded error, state = " + c10503a.f38372h));
                        }
                        C4518o c4518o3 = C7482a.f25397a;
                        abstractC25927mM32286e.m32296l(new C4507d(executorService)).m32295j(c1591l, c1592m);
                    }
                }
                cursorRawQuery.close();
            } else {
                long j11 = c1909b != null ? c1909b.f6237f : 0L;
                if (j11 != 0) {
                    Cursor cursorRawQuery2 = c1603x.getWritableDatabase().rawQuery("SELECT COUNT(*) FROM  downloadable_album WHERE persistent_id = " + j11, null);
                    C19981l.m26524f(cursorRawQuery2, "rawQuery(...)");
                    cursorRawQuery2.moveToFirst();
                    int i11 = cursorRawQuery2.getInt(0);
                    LinkedHashSet linkedHashSet2 = c1603x.f5171f;
                    if (i11 == 0) {
                        linkedHashSet2.remove(Long.valueOf(j11));
                        Album album = new Album();
                        album.setPersistentId(j11);
                        c7846b.mo1744c(new C0573h(C0573h.a.ON_COLLECTION_DOWNLOADED, null, 0, album, 6));
                    } else if (!linkedHashSet2.contains(Long.valueOf(j11))) {
                        linkedHashSet2.add(Long.valueOf(j11));
                        c7846b.mo1744c(new C0573h(C0573h.a.ON_COLLECTIONS_DOWNLOADING_REFRESH, null, 0, null, 14));
                    }
                    cursorRawQuery2.close();
                }
            }
            if (th2 == null) {
                if ((sVMediaError != null ? sVMediaError.code() : null) == SVMediaError.EnumC10513a.NoError) {
                    return;
                }
            }
            Objects.toString(sVMediaError != null ? sVMediaError.code() : null);
            c1603x.m2688k("Error when setting the item to downloaded after download complete errorCode: " + (sVMediaError != null ? sVMediaError.code() : null));
        }
    }

    /* JADX INFO: renamed from: G8.x$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e<T> implements InterfaceC0873e {

        /* JADX INFO: renamed from: a */
        public static final e<T> f5177a = new e<>();

        @Override // p083Dh.InterfaceC0873e
        public final /* bridge */ /* synthetic */ void accept(Object obj) {
        }
    }

    /* JADX INFO: renamed from: G8.x$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class f<T> implements InterfaceC0873e {

        /* JADX INFO: renamed from: a */
        public static final f<T> f5178a = new f<>();

        @Override // p083Dh.InterfaceC0873e
        public final void accept(Object obj) {
            Throwable it = (Throwable) obj;
            C19981l.m26525g(it, "it");
        }
    }

    /* JADX INFO: renamed from: G8.x$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class g<T> implements InterfaceC0873e {

        /* JADX INFO: renamed from: a */
        public static final g<T> f5179a = new g<>();

        @Override // p083Dh.InterfaceC0873e
        public final /* bridge */ /* synthetic */ void accept(Object obj) {
        }
    }

    /* JADX INFO: renamed from: G8.x$h */
    /* JADX INFO: compiled from: MusicApp */
    public static final class h<T> implements InterfaceC0873e {

        /* JADX INFO: renamed from: a */
        public static final h<T> f5180a = new h<>();

        @Override // p083Dh.InterfaceC0873e
        public final void accept(Object obj) {
            Throwable it = (Throwable) obj;
            C19981l.m26525g(it, "it");
        }
    }

    public C1603x(DownloadService downloadService, String str) {
        super(downloadService, str, (SQLiteDatabase.CursorFactory) null, 8);
        this.f5170e = new LinkedHashSet();
        this.f5171f = new LinkedHashSet();
        getWritableDatabase().isOpen();
        getWritableDatabase().getVersion();
        this.f5166a = new C7846b();
        this.f5167b = Executors.newSingleThreadExecutor();
        this.f5168c = null;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0046 A[Catch: Exception -> 0x0042, TRY_LEAVE, TryCatch #2 {Exception -> 0x0042, blocks: (B:20:0x003c, B:24:0x0046), top: B:55:0x003c }] */
    /* JADX INFO: renamed from: u */
    public static void m2681u(SQLiteDatabase sQLiteDatabase) {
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
                C18088c.m24078e("Exception in dropSchema " + e10.getMessage());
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
                C18088c.m24078e("Exception in dropSchema " + e11.getMessage());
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
                C18088c.m24078e("Exception in dropSchema " + e12.getMessage());
            }
        }
        C0911a.m1572d(sQLiteDatabase);
    }

    /* JADX INFO: renamed from: a */
    public final void m2682a() {
        C3756j c3756j = new C3756j(new Callable() { // from class: G8.c
            @Override // java.util.concurrent.Callable
            public final Object call() {
                C1603x c1603x = this.f5125a;
                if (c1603x.getWritableDatabase().isOpen()) {
                    c1603x.f5166a.mo1744c(new C0573h(C0573h.a.ON_QUEUE_CLEARED, null, 0, null, 14));
                    c1603x.getWritableDatabase().delete("downloadable_item", null, null);
                    c1603x.getWritableDatabase().delete("downloadable_album", null, null);
                    c1603x.getWritableDatabase().delete("downloadable_playlist", null, null);
                } else {
                    c1603x.m2688k("clear() ERROR writableDatabase is not opened");
                }
                return Unit.f64582a;
            }
        });
        C4518o c4518o = C7482a.f25397a;
        c3756j.m32296l(new C4507d(this.f5167b)).m32295j(b.f5173a, c.f5174a);
    }

    /* JADX INFO: renamed from: b */
    public final synchronized ArrayList m2683b() {
        ArrayList arrayList;
        Cursor cursorRawQuery = getReadableDatabase() != null ? getReadableDatabase().rawQuery("SELECT * FROM  downloadable_item ", null) : null;
        arrayList = new ArrayList();
        if (cursorRawQuery != null) {
            while (cursorRawQuery.moveToNext()) {
                C1909b c1909bM2533g = C1477b.m2533g(cursorRawQuery);
                C19981l.m26522d(c1909bM2533g);
                arrayList.add(c1909bM2533g);
            }
        }
        if (cursorRawQuery != null) {
            cursorRawQuery.close();
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0030  */
    /* JADX INFO: renamed from: c */
    public final EnumC1579A m2684c(BaseContentItem contentItem) {
        C19981l.m26525g(contentItem, "contentItem");
        int contentType = contentItem.getContentType();
        EnumC1579A enumC1579AM2695t = EnumC1579A.NONE;
        if (contentType != 27 && contentType != 30 && contentType != 36) {
            switch (contentType) {
                case 1:
                case 2:
                    enumC1579AM2695t = m2695t(contentItem, "downloadable_item");
                    break;
                case 3:
                case 5:
                    enumC1579AM2695t = m2695t(contentItem, "downloadable_album");
                    break;
                case 4:
                    enumC1579AM2695t = m2695t(contentItem, "downloadable_playlist");
                    break;
                case 6:
                    enumC1579AM2695t = m2695t(contentItem, "downloadable_artist");
                    break;
            }
        } else {
            enumC1579AM2695t = m2695t(contentItem, "downloadable_item");
        }
        contentItem.getTitle();
        contentItem.getPersistentId();
        enumC1579AM2695t.m2674a();
        return enumC1579AM2695t;
    }

    /* JADX INFO: renamed from: h */
    public final int m2685h() {
        Cursor cursorRawQuery = getWritableDatabase().rawQuery("SELECT COUNT(*) FROM  downloadable_item", null);
        C19981l.m26524f(cursorRawQuery, "rawQuery(...)");
        cursorRawQuery.moveToFirst();
        int i10 = cursorRawQuery.getInt(0);
        cursorRawQuery.close();
        return i10;
    }

    /* JADX INFO: renamed from: i */
    public final void m2686i(final C0568c downloadEvent) {
        C19981l.m26525g(downloadEvent, "downloadEvent");
        Objects.toString(downloadEvent.f1920a);
        C3756j c3756j = new C3756j(new Callable() { // from class: G8.n
            @Override // java.util.concurrent.Callable
            public final Object call() {
                AudioCapability audioCapability;
                String str;
                C1603x c1603x = this.f5147a;
                if (c1603x.getWritableDatabase().isOpen()) {
                    C0568c c0568c = downloadEvent;
                    int i10 = C1603x.a.f5172a[c0568c.f1920a.ordinal()];
                    String str2 = "";
                    C0568c.a aVar = c0568c.f1920a;
                    C1909b c1909b = c0568c.f1921b;
                    switch (i10) {
                        case 1:
                            c1603x.getWritableDatabase().execSQL("UPDATE downloadable_item SET download_state = " + EnumC1579A.PREPARED.m2674a() + " WHERE persistent_id = " + (c1909b != null ? Long.valueOf(c1909b.f6232a) : null));
                            c1603x.m2696v(c1603x.getReadableDatabase(), false);
                            c1603x.m2694r();
                            break;
                        case 2:
                            SQLiteDatabase writableDatabase = c1603x.getWritableDatabase();
                            int iM2674a = EnumC1579A.DOWNLOADING.m2674a();
                            if (c0568c instanceof C0574i) {
                                str2 = ", file_size = 0 ";
                            }
                            writableDatabase.execSQL("UPDATE downloadable_item SET download_state = " + iM2674a + " " + str2 + "WHERE persistent_id = " + (c1909b != null ? Long.valueOf(c1909b.f6232a) : null));
                            c1603x.m2696v(c1603x.getReadableDatabase(), false);
                            c1603x.m2694r();
                            break;
                        case 3:
                            C0572g c0572g = (C0572g) c0568c;
                            Objects.toString(aVar);
                            c1603x.getWritableDatabase().execSQL("UPDATE downloadable_item SET download_progress = " + c0572g.f1938c + ", file_size = " + c0572g.f1939d + " WHERE persistent_id = " + (c1909b != null ? Long.valueOf(c1909b.f6232a) : null));
                            break;
                        case 4:
                            boolean z10 = c0568c instanceof C0566a;
                            C0566a c0566a = z10 ? (C0566a) c0568c : null;
                            AudioQuality audioQuality = c0566a != null ? c0566a.f1919c : null;
                            Objects.toString(aVar);
                            Objects.toString(audioQuality);
                            c1603x.getWritableDatabase().execSQL("DELETE FROM  downloadable_item WHERE persistent_id = " + (c1909b != null ? Long.valueOf(c1909b.f6232a) : null));
                            long j10 = c1909b != null ? c1909b.f6232a : 0L;
                            if (j10 != 0) {
                                C3651d c3651d = new C3651d(MediaLibrary.EnumC10500e.EntityTypeTrack, C3651d.b.ID_TYPE_PID, j10);
                                long fileSize = c1909b != null ? c1909b.getFileSize() : 0L;
                                String str3 = (c1909b == null || (str = c1909b.f6244y) == null) ? "" : str;
                                long j11 = c1909b != null ? c1909b.f6238g : 0L;
                                C0566a c0566a2 = z10 ? (C0566a) c0568c : null;
                                AudioQuality audioQuality2 = c0566a2 != null ? c0566a2.f1919c : null;
                                switch (audioQuality2 == null ? -1 : C2853a.f9406a[audioQuality2.ordinal()]) {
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
                                MediaLibrary.EnumC10500e enumC10500eM5648c = c3651d.m5648c();
                                Integer.toHexString(audioCapability2.getValue());
                                Objects.toString(enumC10500eM5648c);
                                MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
                                if (mediaLibraryM15114d0 != null) {
                                    ((C10503a) mediaLibraryM15114d0).m15137s0(new C3648a(c3651d, str3, fileSize, j11, audioCapability2, null, 0L, 96)).mo32290b(new C1971d(c1603x.new d(c0568c)));
                                }
                            }
                            break;
                        case 5:
                            Integer numValueOf = c1909b != null ? Integer.valueOf(c1909b.f6243x) : null;
                            C19981l.m26522d(numValueOf);
                            int iIntValue = numValueOf.intValue() + 1;
                            SQLiteDatabase writableDatabase2 = c1603x.getWritableDatabase();
                            int iM2674a2 = EnumC1579A.IDLE.m2674a();
                            long j12 = c1909b.f6232a;
                            StringBuilder sbM31d = C0004e.m31d("UPDATE downloadable_item SET retry_count =", iIntValue, ",download_progress = 0, download_state = ", iM2674a2, ", file_size = 0 WHERE persistent_id = ");
                            sbM31d.append(j12);
                            writableDatabase2.execSQL(sbM31d.toString());
                            if (c1603x.m2696v(c1603x.getReadableDatabase(), false)) {
                                c1603x.m2694r();
                                if (iIntValue >= 3) {
                                    c1603x.m2692o(c1909b);
                                }
                            }
                            break;
                        case 6:
                            Long lValueOf = c1909b != null ? Long.valueOf(c1909b.f6232a) : null;
                            if (lValueOf != null) {
                                c1603x.getWritableDatabase().execSQL("UPDATE downloadable_item SET download_state = " + EnumC1579A.PAUSED.m2674a() + " WHERE persistent_id = " + lValueOf);
                                c1603x.m2696v(c1603x.getReadableDatabase(), false);
                                c1603x.f5166a.mo1744c(new C0573h(C0573h.a.ON_ITEM_PAUSED, null, 0, c1909b, 6));
                            }
                            break;
                        case 7:
                            Long lValueOf2 = c1909b != null ? Long.valueOf(c1909b.f6232a) : null;
                            if (lValueOf2 != null) {
                                c1603x.getWritableDatabase().execSQL("UPDATE downloadable_item SET download_state = " + EnumC1579A.IDLE.m2674a() + " WHERE persistent_id = " + lValueOf2);
                                c1603x.m2696v(c1603x.getReadableDatabase(), false);
                                c1603x.m2694r();
                            }
                            break;
                        default:
                            Objects.toString(aVar);
                            break;
                    }
                } else {
                    c1603x.m2688k("handleDownloadableStatusEvent() ERROR writableDatabase is not opened");
                }
                return Unit.f64582a;
            }
        });
        C4518o c4518o = C7482a.f25397a;
        c3756j.m32296l(new C4507d(this.f5167b)).m32295j(e.f5177a, f.f5178a);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0043  */
    /* JADX INFO: renamed from: j */
    public final boolean m2687j(BasePlaybackItem basePlaybackItem, long j10, boolean z10) {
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
                C19981l.m26524f(subscriptionStoreId2, "getSubscriptionStoreId(...)");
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
        contentValues.put("download_state", Integer.valueOf((z10 ? EnumC1579A.PAUSED : EnumC1579A.IDLE).m2674a()));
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

    /* JADX INFO: renamed from: k */
    public final void m2688k(String str) {
        if (this.f5169d != null) {
            String errorMessage = "DownloadQueueImpl " + str;
            C19981l.m26525g(errorMessage, "errorMessage");
            C1580a c1580a = new C1580a(errorMessage);
            c1580a.getMessage();
            C18088c.m24076c(c1580a);
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m2689l(BaseContentItem baseContentItem) {
        this.f5166a.mo1744c(new C0573h(C0573h.a.ON_COLLECTION_DOWNLOADING, null, 0, baseContentItem, 6));
    }

    /* JADX INFO: renamed from: m */
    public final void m2690m() {
        C23119a c23119a = this.f5169d;
        if (c23119a != null) {
            c23119a.m29411b(new C0265a(C0265a.a.ERROR_EXPLICIT_ITEM_DETECTED, 0));
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m2691n(BasePlaybackItem basePlaybackItem, BaseContentItem baseContentItem) {
        this.f5166a.mo1744c(new C0573h(C0573h.a.ON_ITEM_ADDED, C0354c.m568l(C1477b.m2534h(basePlaybackItem)), 1, baseContentItem));
    }

    /* JADX INFO: renamed from: o */
    public final void m2692o(C1909b c1909b) {
        String str = c1909b.f6236e;
        C0573h c0573h = new C0573h(C0573h.a.ON_ITEM_REMOVED, C0354c.m568l(c1909b), 0, null, 12);
        C7846b c7846b = this.f5166a;
        c7846b.mo1744c(c0573h);
        Cursor cursorRawQuery = getWritableDatabase().rawQuery("SELECT COUNT(*) FROM  downloadable_item", null);
        C19981l.m26524f(cursorRawQuery, "rawQuery(...)");
        cursorRawQuery.moveToFirst();
        if (cursorRawQuery.getInt(0) < 1) {
            c7846b.mo1744c(new C0573h(C0573h.a.ON_QUEUE_CONSUMED, null, 0, null, 14));
        }
        cursorRawQuery.close();
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        C0911a.m1572d(sQLiteDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onOpen(SQLiteDatabase sQLiteDatabase) {
        super.onOpen(sQLiteDatabase);
        m2696v(sQLiteDatabase, false);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
        try {
            m2681u(sQLiteDatabase);
        } catch (Exception e10) {
            e10.getMessage();
            m2688k("onUpgrade ERROR msg: " + e10.getMessage());
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m2693p(int i10) {
        this.f5166a.mo1744c(new C0573h(C0573h.a.ON_ITEMS_ADDED, null, i10, null, 10));
    }

    /* JADX INFO: renamed from: r */
    public final void m2694r() {
        this.f5166a.mo1744c(new C0573h(C0573h.a.ON_QUEUE_CHANGED, null, 0, null, 14));
    }

    /* JADX INFO: renamed from: t */
    public final EnumC1579A m2695t(BaseContentItem baseContentItem, String str) {
        EnumC1579A enumC1579A = EnumC1579A.NONE;
        try {
            if (getReadableDatabase().isOpen()) {
                baseContentItem.getTitle();
                baseContentItem.getContentType();
                baseContentItem.getPersistentId();
                Cursor cursorRawQuery = getReadableDatabase().rawQuery("SELECT " + str + ".download_state FROM " + str + " WHERE " + str + ".persistent_id = ?", new String[]{String.valueOf(baseContentItem.getPersistentId())});
                C19981l.m26524f(cursorRawQuery, "rawQuery(...)");
                if (cursorRawQuery.moveToFirst()) {
                    int i10 = cursorRawQuery.getInt(0);
                    EnumC1579A enumC1579A2 = EnumC1579A.IDLE;
                    if (i10 == enumC1579A2.m2674a()) {
                        enumC1579A = enumC1579A2;
                    } else {
                        enumC1579A2 = EnumC1579A.DOWNLOADING;
                        if (i10 != enumC1579A2.m2674a()) {
                            enumC1579A2 = EnumC1579A.DOWNLOADED;
                            if (i10 != enumC1579A2.m2674a()) {
                                enumC1579A2 = EnumC1579A.PREPARED;
                                if (i10 != enumC1579A2.m2674a()) {
                                    enumC1579A2 = EnumC1579A.PAUSED;
                                    if (i10 == enumC1579A2.m2674a()) {
                                    }
                                }
                            }
                        }
                        enumC1579A = enumC1579A2;
                    }
                }
                enumC1579A.getClass();
                cursorRawQuery.close();
            }
            return enumC1579A;
        } catch (Exception unused) {
            baseContentItem.getContentType();
            return enumC1579A;
        }
    }

    /* JADX INFO: renamed from: v */
    public final boolean m2696v(SQLiteDatabase sQLiteDatabase, boolean z10) {
        boolean z11;
        synchronized (this) {
            z11 = false;
            if (sQLiteDatabase != null) {
                try {
                    Cursor cursor = this.f5168c;
                    int position = cursor != null ? cursor.getPosition() : 0;
                    Cursor cursor2 = this.f5168c;
                    int count = cursor2 != null ? cursor2.getCount() : 0;
                    if (position == -1 || position + 1 >= count || z10) {
                        this.f5168c = sQLiteDatabase.rawQuery("SELECT * FROM  downloadable_item WHERE download_state = " + EnumC1579A.IDLE.m2674a(), null);
                    }
                    Cursor cursor3 = this.f5168c;
                    if (cursor3 != null) {
                        cursor3.getPosition();
                    }
                    Cursor cursor4 = this.f5168c;
                    if (cursor4 != null) {
                        cursor4.getCount();
                    }
                    z11 = true;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            Unit unit = Unit.f64582a;
        }
        return z11;
    }

    /* JADX INFO: renamed from: w */
    public final void m2697w(final BaseContentItem contentItem) {
        C19981l.m26525g(contentItem, "contentItem");
        contentItem.getTitle();
        contentItem.getPersistentId();
        contentItem.toString();
        C3756j c3756j = new C3756j(new Callable() { // from class: G8.q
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
                C1603x c1603x = this.f5153a;
                if (c1603x.getWritableDatabase().isOpen()) {
                    BaseContentItem baseContentItem = contentItem;
                    int contentType = baseContentItem.getContentType();
                    if (contentType != 27 && contentType != 30 && contentType != 36) {
                        ExecutorService executorService = c1603x.f5167b;
                        switch (contentType) {
                            case 1:
                            case 2:
                                if (c1603x.m2695t(baseContentItem, "downloadable_item") == EnumC1579A.NONE) {
                                    c1603x.m2688k("removeFromQueue() ERROR item is not in the queue anymore");
                                } else {
                                    c1603x.getWritableDatabase().execSQL("DELETE FROM downloadable_item WHERE downloadable_item.persistent_id = ?", new Long[]{Long.valueOf(baseContentItem.getPersistentId())});
                                    c1603x.m2696v(c1603x.getReadableDatabase(), true);
                                    if (baseContentItem instanceof C1909b) {
                                        c1603x.m2692o((C1909b) baseContentItem);
                                    } else if (!(baseContentItem instanceof BasePlaybackItem)) {
                                        c1603x.m2688k("removeFromQueue() ERROR contentItem is not a DownloadQueueItem");
                                    } else {
                                        c1603x.m2692o(C1477b.m2534h((BasePlaybackItem) baseContentItem));
                                    }
                                }
                                break;
                            case 3:
                            case 5:
                                C1601v c1601v = new C1601v(c1603x);
                                C1602w c1602w = new C1602w(c1603x, i11);
                                C3918f.a aVar = new C3918f.a();
                                aVar.f13321n = true;
                                aVar.f13347f = false;
                                aVar.f13344c = InterfaceC3919g.a.None;
                                MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
                                if (mediaLibraryM15114d0 != null) {
                                    AbstractC25927m<AbstractC10525l> abstractC25927mMo15081d = ((C10503a) mediaLibraryM15114d0).mo15081d(new C3651d(MediaLibrary.EnumC10500e.EntityTypeAlbum, C3651d.b.ID_TYPE_PID, baseContentItem.getPersistentId()), new C3918f(aVar));
                                    C4518o c4518o = C7482a.f25397a;
                                    abstractC25927mMo15081d.m32296l(new C4507d(executorService)).m32295j(c1601v, c1602w);
                                }
                                break;
                            case 4:
                                C1598s c1598s = new C1598s(c1603x, i11);
                                C1599t c1599t = new C1599t(c1603x, 0);
                                C3918f.a aVar2 = new C3918f.a();
                                aVar2.f13321n = true;
                                aVar2.f13347f = false;
                                aVar2.f13344c = InterfaceC3919g.a.None;
                                MediaLibrary mediaLibraryM15114d1 = C10503a.m15114d0();
                                if (mediaLibraryM15114d1 != null) {
                                    AbstractC25927m<AbstractC10525l> abstractC25927mMo15082e = ((C10503a) mediaLibraryM15114d1).mo15082e(new C3651d(MediaLibrary.EnumC10500e.EntityTypeContainer, C3651d.b.ID_TYPE_PID, baseContentItem.getPersistentId()), new C3918f(aVar2));
                                    C4518o c4518o2 = C7482a.f25397a;
                                    abstractC25927mMo15082e.m32296l(new C4507d(executorService)).m32295j(c1598s, c1599t);
                                }
                                break;
                            case 6:
                                C1597r c1597r = new C1597r(c1603x, 0);
                                C1054m c1054m = new C1054m(c1603x, i10);
                                C3918f.a aVar3 = new C3918f.a();
                                aVar3.f13321n = true;
                                aVar3.f13347f = false;
                                aVar3.f13344c = InterfaceC3919g.a.None;
                                MediaLibrary mediaLibraryM15114d2 = C10503a.m15114d0();
                                if (mediaLibraryM15114d2 != null) {
                                    AbstractC25927m<AbstractC10525l> abstractC25927mMo15088k = ((C10503a) mediaLibraryM15114d2).mo15088k(new C3651d(MediaLibrary.EnumC10500e.EntityTypeAlbumArtist, C3651d.b.ID_TYPE_PID, baseContentItem.getPersistentId()), new C3918f(aVar3));
                                    C4518o c4518o3 = C7482a.f25397a;
                                    abstractC25927mMo15088k.m32296l(new C4507d(executorService)).m32295j(c1597r, c1054m);
                                }
                                break;
                        }
                    } else if (c1603x.m2695t(baseContentItem, "downloadable_item") == EnumC1579A.NONE) {
                        c1603x.getWritableDatabase().execSQL("DELETE FROM downloadable_item WHERE downloadable_item.persistent_id = ?", new Long[]{Long.valueOf(baseContentItem.getPersistentId())});
                        c1603x.m2696v(c1603x.getReadableDatabase(), true);
                        if (baseContentItem instanceof C1909b) {
                            c1603x.m2692o((C1909b) baseContentItem);
                        } else if (!(baseContentItem instanceof BasePlaybackItem)) {
                            c1603x.m2692o(C1477b.m2534h((BasePlaybackItem) baseContentItem));
                        } else {
                            c1603x.m2688k("removeFromQueue() ERROR contentItem is not a DownloadQueueItem");
                        }
                    } else {
                        c1603x.m2688k("removeFromQueue() ERROR item is not in the queue anymore");
                    }
                } else {
                    c1603x.m2688k("removeFromQueue() ERROR writableDatabase is not OPEN");
                }
                return Unit.f64582a;
            }
        });
        C4518o c4518o = C7482a.f25397a;
        c3756j.m32296l(new C4507d(this.f5167b)).m32295j(g.f5179a, h.f5180a);
    }
}
