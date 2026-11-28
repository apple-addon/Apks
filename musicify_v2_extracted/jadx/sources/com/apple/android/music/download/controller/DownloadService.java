package com.apple.android.music.download.controller;

import F.C1093a;
import G4.C1135c;
import G8.A;
import G8.i;
import G8.k;
import G8.x;
import Ih.t;
import Nj.C1699g;
import Nj.Y;
import Oh.o;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.Cursor;
import android.graphics.BitmapFactory;
import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.SystemClock;
import android.util.ArrayMap;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.R;
import com.apple.android.music.commerce.events.LogoutEvent;
import com.apple.android.music.common.MainActivity;
import com.apple.android.music.download.events.DownloadServiceProgressAvailableEvent;
import com.apple.android.music.download.events.OutOfStorageEvent;
import com.apple.android.music.model.AlbumCollectionItem;
import com.apple.android.music.model.ArtistCollectionItem;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.model.BasePlaybackItem;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.PlaylistCollectionItem;
import com.apple.android.music.playback.model.StoreMediaItemMapper;
import com.apple.android.music.pushnotifications.NotificationBroadcastReceiver;
import com.apple.android.music.utils.C4153i;
import com.google.android.exoplayer2.C;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p202ja.I;
import p202ja.J;
import p202ja.U;
import p215k2.j;
import p215k2.m;
import p379s8.g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class DownloadService extends Service implements p398t8.c {

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public static final /* synthetic */ int f43003M = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public g f43006a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p379s8.a f43007b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public E8.e f43008c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public NotificationManager f43009d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public m f43010e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f43011f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f43012g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public PendingIntent f43013h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f43014j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public j f43015k;
    public Thread.UncaughtExceptionHandler l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final a f43016x = new a();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final AtomicBoolean f43017y = new AtomicBoolean(false);

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final e f43004H = new e();

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final b f43005L = new b();

    /* JADX INFO: compiled from: MusicApp */
    public class a implements Thread.UncaughtExceptionHandler {
        public a() {
        }

        @Override // java.lang.Thread.UncaughtExceptionHandler
        public final void uncaughtException(Thread thread, Throwable th2) {
            DownloadService downloadService = DownloadService.this;
            NotificationManager notificationManager = downloadService.f43009d;
            if (notificationManager != null) {
                notificationManager.cancel(12);
            }
            downloadService.f43012g = true;
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler = downloadService.l;
            if (uncaughtExceptionHandler != null) {
                uncaughtExceptionHandler.uncaughtException(thread, th2);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements Dh.b<p398t8.c, Boolean> {
        public b() {
        }

        @Override // Dh.b
        public final void a(Serializable serializable, Object obj) throws Throwable {
            p398t8.c cVar = (p398t8.c) obj;
            g gVar = DownloadService.this.f43006a;
            if (gVar != null) {
                gVar.g(cVar);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f43020a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f43021b;

        static {
            int[] iArr = new int[f.values().length];
            f43021b = iArr;
            try {
                iArr[f.START_DOWNLOAD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f43021b[f.PAUSE_DOWNLOAD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f43021b[f.PROGRESS_DOWNLOAD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f43021b[f.OUT_OF_STORAGE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[p398t8.d.values().length];
            f43020a = iArr2;
            try {
                iArr2[p398t8.d.SERVICE_CANCEL_ALL.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f43020a[p398t8.d.SERVICE_COMPLETE_ALL.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f43020a[p398t8.d.SERVICE_DOWNLOAD_NUMBER_UPDATE.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class d extends Binder {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final WeakReference<DownloadService> f43022f;

        public d(WeakReference<DownloadService> weakReference) {
            this.f43022f = weakReference;
        }

        public final void a(final BaseContentItem item, final boolean z10) {
            int i10 = 0;
            DownloadService downloadService = this.f43022f.get();
            if (downloadService == null) {
                int i11 = DownloadService.f43003M;
                return;
            }
            E8.e eVar = downloadService.f43008c;
            eVar.getClass();
            l.g(item, "item");
            final x xVar = eVar.f3273f;
            A aC = xVar.c(item);
            A a10 = A.NONE;
            if (aC == a10) {
                p398t8.b bVar = new p398t8.b(item.getId(), item.getPersistentId());
                C8.d dVar = eVar.f3269b.f75473a;
                dVar.getClass();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                synchronized (dVar) {
                    dVar.f1927b.put(bVar, Long.valueOf(jElapsedRealtime));
                    Unit unit = Unit.f62964a;
                }
            }
            A aC2 = xVar.c(item);
            boolean z11 = item instanceof PlaylistCollectionItem;
            boolean z12 = (z11 && ((PlaylistCollectionItem) item).isOwner()) || item.isFromCollaborativeContainer();
            Object objValueOf = z11 ? Boolean.valueOf(((PlaylistCollectionItem) item).isOwner()) : -1;
            item.isFromCollaborativeContainer();
            Objects.toString(aC2);
            objValueOf.toString();
            if (aC2 == a10 || z12) {
                int contentType = item.getContentType();
                item.getTitle();
                item.getPersistentId();
                ExecutorService executorService = xVar.f5129b;
                if (contentType != 27 && contentType != 30 && contentType != 36) {
                    switch (contentType) {
                        case 1:
                        case 2:
                            break;
                        case 3:
                        case 5:
                            Dh.e eVar2 = new Dh.e() { // from class: G8.j
                                @Override // Dh.e
                                public final void accept(Object obj) {
                                    BaseContentItem baseContentItem;
                                    int i12;
                                    com.apple.android.medialibrary.results.l it = (com.apple.android.medialibrary.results.l) obj;
                                    kotlin.jvm.internal.l.g(it, "it");
                                    x xVar2 = xVar;
                                    if (!xVar2.getWritableDatabase().isOpen()) {
                                        xVar2.k("addDownloadableAlbum ERROR writeDatabase is not open");
                                        return;
                                    }
                                    it.getItemCount();
                                    if (!(it instanceof com.apple.android.medialibrary.results.d)) {
                                        xVar2.k("addDownloadableAlbum ERROR invalid collection results type");
                                        return;
                                    }
                                    com.apple.android.medialibrary.results.d dVar2 = (com.apple.android.medialibrary.results.d) it;
                                    CollectionItemView collectionItemView = dVar2.f37818f;
                                    if (!(collectionItemView instanceof AlbumCollectionItem)) {
                                        xVar2.k("addDownloadableAlbum ERROR invalid collection EntityType " + collectionItemView);
                                        return;
                                    }
                                    com.apple.android.medialibrary.results.l lVar = dVar2.f37819g;
                                    int itemCount = lVar.getItemCount();
                                    boolean zC = U.c();
                                    ArrayList arrayList = new ArrayList();
                                    int i13 = 0;
                                    int i14 = 0;
                                    boolean z13 = false;
                                    while (true) {
                                        baseContentItem = item;
                                        if (i13 >= itemCount) {
                                            break;
                                        }
                                        CollectionItemView itemAtIndex = lVar.getItemAtIndex(i13);
                                        if (itemAtIndex != null) {
                                            BasePlaybackItem basePlaybackItem = (BasePlaybackItem) itemAtIndex;
                                            arrayList.add(basePlaybackItem.getSubscriptionStoreId());
                                            if (basePlaybackItem.isDownloaded() || !basePlaybackItem.isAvailable()) {
                                                i12 = i13;
                                                basePlaybackItem.isDownloaded();
                                                basePlaybackItem.isAvailable();
                                            } else {
                                                if (!zC && basePlaybackItem.isExplicit()) {
                                                    basePlaybackItem.getTitle();
                                                    z13 = true;
                                                }
                                                i12 = i13;
                                                if (xVar2.j(basePlaybackItem, 0L, z10)) {
                                                    xVar2.n(basePlaybackItem, baseContentItem);
                                                    i14++;
                                                }
                                            }
                                        } else {
                                            i12 = i13;
                                        }
                                        i13 = i12 + 1;
                                    }
                                    if (p279n9.d.f65794d == null) {
                                        p279n9.d.f65794d = new p279n9.d();
                                    }
                                    p279n9.d dVar3 = p279n9.d.f65794d;
                                    kotlin.jvm.internal.l.d(dVar3);
                                    dVar3.d(arrayList, p299o9.g.DOWNLOAD);
                                    AlbumCollectionItem albumCollectionItem = (AlbumCollectionItem) collectionItemView;
                                    albumCollectionItem.getPersistentId();
                                    albumCollectionItem.getTitle();
                                    albumCollectionItem.getItemCount();
                                    if (i14 > 0) {
                                        ContentValues contentValues = new ContentValues();
                                        contentValues.put(StoreMediaItemMapper.COLUMN_PERSISTENT_ID, Long.valueOf(albumCollectionItem.getPersistentId()));
                                        contentValues.put(StoreMediaItemMapper.COLUMN_STORE_ID, albumCollectionItem.getId());
                                        contentValues.put("title", albumCollectionItem.getTitle());
                                        contentValues.put("artist_name", albumCollectionItem.getArtistName());
                                        contentValues.put("track_count", Integer.valueOf(lVar.getItemCount()));
                                        contentValues.put("disc_count", (Integer) 1);
                                        contentValues.put("download_state", Integer.valueOf(A.DOWNLOADING.a()));
                                        contentValues.put("artwork_token", "");
                                        xVar2.getWritableDatabase().insert("downloadable_album", null, contentValues);
                                        xVar2.v(xVar2.getReadableDatabase(), false);
                                        xVar2.p(i14);
                                        xVar2.l(baseContentItem);
                                    } else if (xVar2.h() == 0) {
                                        xVar2.p(0);
                                    }
                                    dVar2.release();
                                    if (z13) {
                                        xVar2.m();
                                    }
                                }
                            };
                            k kVar = new k(xVar);
                            N6.f.a aVar = new N6.f.a();
                            aVar.f13156n = true;
                            aVar.f13181f = true;
                            aVar.f13178c = N6.g.a.None;
                            MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                            if (mediaLibraryD0 != null) {
                                p522zh.m<com.apple.android.medialibrary.results.l> mVarD = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).d(new M6.d(MediaLibrary.e.EntityTypeAlbum, M6.d.b.ID_TYPE_PID, item.getPersistentId()), new N6.f(aVar));
                                o oVar = Wh.a.f25060a;
                                mVarD.l(new Oh.d(executorService)).j(eVar2, kVar);
                                return;
                            }
                            return;
                        case 4:
                            Dh.e eVar3 = new Dh.e() { // from class: G8.f
                                /* JADX WARN: Type inference fix 'apply assigned field type' failed
                                java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
                                	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                                	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                                	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                                 */
                                @Override // Dh.e
                                public final void accept(Object obj) {
                                    BaseContentItem baseContentItem;
                                    com.apple.android.medialibrary.results.l it = (com.apple.android.medialibrary.results.l) obj;
                                    kotlin.jvm.internal.l.g(it, "it");
                                    x xVar2 = xVar;
                                    if (!xVar2.getWritableDatabase().isOpen()) {
                                        xVar2.k("addDownloadablePlaylist ERROR DB is not open");
                                        return;
                                    }
                                    it.getItemCount();
                                    it.toString();
                                    if (!(it instanceof com.apple.android.medialibrary.results.d)) {
                                        xVar2.k("addDownloadablePlaylist ERROR invalid collection results type " + it);
                                        return;
                                    }
                                    com.apple.android.medialibrary.results.d dVar2 = (com.apple.android.medialibrary.results.d) it;
                                    CollectionItemView collectionItemView = dVar2.f37818f;
                                    if (!(collectionItemView instanceof PlaylistCollectionItem)) {
                                        xVar2.k("addDownloadablePlaylist ERROR invalid collection EntityType " + collectionItemView);
                                        return;
                                    }
                                    com.apple.android.medialibrary.results.l lVar = dVar2.f37819g;
                                    int itemCount = lVar.getItemCount();
                                    PlaylistCollectionItem playlistCollectionItem = (PlaylistCollectionItem) collectionItemView;
                                    playlistCollectionItem.getPersistentId();
                                    playlistCollectionItem.getTitle();
                                    boolean zC = U.c();
                                    if (p279n9.d.f65794d == null) {
                                        p279n9.d.f65794d = new p279n9.d();
                                    }
                                    p279n9.d dVar3 = p279n9.d.f65794d;
                                    kotlin.jvm.internal.l.d(dVar3);
                                    long[] jArrJ = it.j();
                                    kotlin.jvm.internal.l.f(jArrJ, "itemsSubscriptionStoreIDs(...)");
                                    p299o9.g source = p299o9.g.DOWNLOAD;
                                    kotlin.jvm.internal.l.g(source, "source");
                                    ArrayList arrayList = new ArrayList(jArrJ.length);
                                    for (long j10 : jArrJ) {
                                        arrayList.add(String.valueOf(j10));
                                    }
                                    dVar3.d(arrayList, source);
                                    int i12 = 0;
                                    int i13 = 0;
                                    boolean z13 = false;
                                    while (true) {
                                        baseContentItem = item;
                                        if (i12 >= itemCount) {
                                            break;
                                        }
                                        CollectionItemView itemAtIndex = lVar.getItemAtIndex(i12);
                                        if (itemAtIndex != null) {
                                            BasePlaybackItem basePlaybackItem = (BasePlaybackItem) itemAtIndex;
                                            A aC3 = xVar2.c(basePlaybackItem);
                                            basePlaybackItem.getTitle();
                                            basePlaybackItem.isDownloaded();
                                            basePlaybackItem.isAvailable();
                                            aC3.toString();
                                            if (!basePlaybackItem.isDownloaded() && basePlaybackItem.isAvailable() && (aC3 == A.NONE || aC3 == A.IDLE)) {
                                                if (!zC && basePlaybackItem.isExplicit()) {
                                                    basePlaybackItem.getTitle();
                                                    z13 = true;
                                                }
                                                if (xVar2.j(basePlaybackItem, playlistCollectionItem.getPersistentId(), z10)) {
                                                    xVar2.n(basePlaybackItem, baseContentItem);
                                                    i13++;
                                                    if (i13 % 50 == 0) {
                                                        xVar2.v(xVar2.getReadableDatabase(), false);
                                                        xVar2.p(50);
                                                    }
                                                }
                                            }
                                        }
                                        i12++;
                                    }
                                    if (i13 > 0) {
                                        ContentValues contentValues = new ContentValues();
                                        contentValues.put(StoreMediaItemMapper.COLUMN_PERSISTENT_ID, Long.valueOf(playlistCollectionItem.getPersistentId()));
                                        contentValues.put("subscription_global_id", playlistCollectionItem.getId());
                                        contentValues.put("title", playlistCollectionItem.getTitle());
                                        contentValues.put("track_count", Integer.valueOf(lVar.getItemCount()));
                                        contentValues.put("download_state", Integer.valueOf(A.DOWNLOADING.a()));
                                        contentValues.put("artwork_token", "");
                                        xVar2.getWritableDatabase().insert("downloadable_playlist", null, contentValues);
                                        xVar2.v(xVar2.getReadableDatabase(), false);
                                        int i14 = i13 % 50;
                                        if (i14 > 0) {
                                            xVar2.p(i14);
                                        }
                                        xVar2.l(baseContentItem);
                                    } else {
                                        xVar2.v(xVar2.getReadableDatabase(), false);
                                        if (i13 > 0) {
                                            int i15 = i13 % 50;
                                            if (i15 > 0) {
                                                xVar2.p(i15);
                                            }
                                        } else {
                                            Cursor cursorRawQuery = xVar2.getReadableDatabase() != null ? xVar2.getReadableDatabase().rawQuery("SELECT * FROM  downloadable_item ", null) : null;
                                            if ((cursorRawQuery != null ? cursorRawQuery.getCount() : 0) == 0) {
                                                xVar2.p(0);
                                            }
                                        }
                                    }
                                    dVar2.release();
                                    if (z13) {
                                        xVar2.m();
                                    }
                                }
                            };
                            G8.g gVar = new G8.g(xVar, i10);
                            N6.f.a aVar2 = new N6.f.a();
                            aVar2.f13156n = true;
                            aVar2.f13181f = false;
                            aVar2.f13178c = N6.g.a.None;
                            MediaLibrary mediaLibraryD1 = com.apple.android.medialibrary.library.a.d0();
                            if (mediaLibraryD1 != null) {
                                p522zh.m<com.apple.android.medialibrary.results.l> mVarE = ((com.apple.android.medialibrary.library.a) mediaLibraryD1).e(new M6.d(MediaLibrary.e.EntityTypeContainer, M6.d.b.ID_TYPE_PID, item.getPersistentId()), new N6.f(aVar2));
                                o oVar2 = Wh.a.f25060a;
                                mVarE.l(new Oh.d(executorService)).j(eVar3, gVar);
                                return;
                            }
                            return;
                        case 6:
                            Dh.e eVar4 = new Dh.e() { // from class: G8.d
                                @Override // Dh.e
                                public final void accept(Object obj) {
                                    BaseContentItem baseContentItem;
                                    int i12;
                                    com.apple.android.medialibrary.results.l it = (com.apple.android.medialibrary.results.l) obj;
                                    kotlin.jvm.internal.l.g(it, "it");
                                    x xVar2 = xVar;
                                    if (!xVar2.getWritableDatabase().isOpen()) {
                                        xVar2.k("addDownloadableArtist ERROR writeDatabase is not open");
                                        return;
                                    }
                                    it.getItemCount();
                                    if (!(it instanceof com.apple.android.medialibrary.results.d)) {
                                        xVar2.k("addDownloadableArtist ERROR invalid collection results type");
                                        return;
                                    }
                                    com.apple.android.medialibrary.results.d dVar2 = (com.apple.android.medialibrary.results.d) it;
                                    CollectionItemView collectionItemView = dVar2.f37818f;
                                    if (!(collectionItemView instanceof ArtistCollectionItem)) {
                                        xVar2.k("addDownloadableArtist ERROR invalid collection EntityType " + collectionItemView);
                                        return;
                                    }
                                    com.apple.android.medialibrary.results.l lVar = dVar2.f37819g;
                                    int itemCount = lVar.getItemCount();
                                    boolean zC = U.c();
                                    ArrayList arrayList = new ArrayList();
                                    int i13 = 0;
                                    int i14 = 0;
                                    boolean z13 = false;
                                    while (true) {
                                        baseContentItem = item;
                                        if (i13 >= itemCount) {
                                            break;
                                        }
                                        CollectionItemView itemAtIndex = lVar.getItemAtIndex(i13);
                                        if (itemAtIndex != null) {
                                            BasePlaybackItem basePlaybackItem = (BasePlaybackItem) itemAtIndex;
                                            arrayList.add(basePlaybackItem.getSubscriptionStoreId());
                                            if (basePlaybackItem.isDownloaded() || !basePlaybackItem.isAvailable()) {
                                                i12 = i13;
                                                basePlaybackItem.isDownloaded();
                                                basePlaybackItem.isAvailable();
                                            } else {
                                                if (!zC && basePlaybackItem.isExplicit()) {
                                                    basePlaybackItem.getTitle();
                                                    z13 = true;
                                                }
                                                i12 = i13;
                                                if (xVar2.j(basePlaybackItem, 0L, z10)) {
                                                    xVar2.n(basePlaybackItem, baseContentItem);
                                                    i14++;
                                                }
                                            }
                                        } else {
                                            i12 = i13;
                                        }
                                        i13 = i12 + 1;
                                    }
                                    if (p279n9.d.f65794d == null) {
                                        p279n9.d.f65794d = new p279n9.d();
                                    }
                                    p279n9.d dVar3 = p279n9.d.f65794d;
                                    kotlin.jvm.internal.l.d(dVar3);
                                    dVar3.d(arrayList, p299o9.g.DOWNLOAD);
                                    ArtistCollectionItem artistCollectionItem = (ArtistCollectionItem) collectionItemView;
                                    artistCollectionItem.getPersistentId();
                                    artistCollectionItem.getTitle();
                                    artistCollectionItem.getItemCount();
                                    if (i14 > 0) {
                                        ContentValues contentValues = new ContentValues();
                                        contentValues.put(StoreMediaItemMapper.COLUMN_PERSISTENT_ID, Long.valueOf(artistCollectionItem.getPersistentId()));
                                        contentValues.put(StoreMediaItemMapper.COLUMN_STORE_ID, artistCollectionItem.getId());
                                        contentValues.put("title", artistCollectionItem.getTitle());
                                        contentValues.put("artist_name", artistCollectionItem.getTitle());
                                        contentValues.put("track_count", Integer.valueOf(lVar.getItemCount()));
                                        contentValues.put("disc_count", (Integer) 1);
                                        contentValues.put("download_state", Integer.valueOf(A.DOWNLOADING.a()));
                                        contentValues.put("artwork_token", "");
                                        xVar2.getWritableDatabase().insert("downloadable_album", null, contentValues);
                                        xVar2.v(xVar2.getReadableDatabase(), false);
                                        xVar2.p(i14);
                                        xVar2.l(baseContentItem);
                                    } else if (xVar2.h() == 0) {
                                        xVar2.p(0);
                                    }
                                    dVar2.release();
                                    if (z13) {
                                        xVar2.m();
                                    }
                                }
                            };
                            G8.e eVar5 = new G8.e(xVar, i10);
                            N6.f.a aVar3 = new N6.f.a();
                            aVar3.f13156n = true;
                            aVar3.f13181f = true;
                            aVar3.f13178c = N6.g.a.None;
                            MediaLibrary mediaLibraryD2 = com.apple.android.medialibrary.library.a.d0();
                            if (mediaLibraryD2 != null) {
                                p522zh.m<com.apple.android.medialibrary.results.l> mVarK = ((com.apple.android.medialibrary.library.a) mediaLibraryD2).k(new M6.d(MediaLibrary.e.EntityTypeAlbumArtist, M6.d.b.ID_TYPE_PID, item.getPersistentId()), new N6.f(aVar3));
                                o oVar3 = Wh.a.f25060a;
                                mVarK.l(new Oh.d(executorService)).j(eVar4, eVar5);
                                return;
                            }
                            return;
                        default:
                            return;
                    }
                }
                final BasePlaybackItem basePlaybackItem = (BasePlaybackItem) item;
                basePlaybackItem.getPersistentId();
                basePlaybackItem.getTitle();
                basePlaybackItem.isInLibrary();
                Dh.e eVar6 = new Dh.e() { // from class: G8.h
                    @Override // Dh.e
                    public final void accept(Object obj) {
                        com.apple.android.medialibrary.results.l it = (com.apple.android.medialibrary.results.l) obj;
                        kotlin.jvm.internal.l.g(it, "it");
                        x xVar2 = xVar;
                        boolean zIsOpen = xVar2.getWritableDatabase().isOpen();
                        BasePlaybackItem basePlaybackItem2 = basePlaybackItem;
                        if (!zIsOpen || it.getItemCount() <= 0) {
                            basePlaybackItem2.getPersistentId();
                            basePlaybackItem2.getTitle();
                            it.getItemCount();
                            return;
                        }
                        CollectionItemView itemAtIndex = it.getItemAtIndex(0);
                        if (!itemAtIndex.isInLibrary() && !basePlaybackItem2.isInLibrary() && !basePlaybackItem2.getNeedsRepair()) {
                            basePlaybackItem2.getTitle();
                            return;
                        }
                        basePlaybackItem2.getPersistentId();
                        basePlaybackItem2.getTitle();
                        BasePlaybackItem basePlaybackItem3 = (BasePlaybackItem) itemAtIndex;
                        boolean z13 = z10;
                        boolean zJ = xVar2.j(basePlaybackItem3, 0L, z13);
                        if (p279n9.d.f65794d == null) {
                            p279n9.d.f65794d = new p279n9.d();
                        }
                        p279n9.d dVar2 = p279n9.d.f65794d;
                        kotlin.jvm.internal.l.d(dVar2);
                        dVar2.d(Bd.c.l(basePlaybackItem3.getSubscriptionStoreId()), p299o9.g.DOWNLOAD);
                        if (zJ) {
                            xVar2.v(xVar2.getReadableDatabase(), false);
                            xVar2.n(basePlaybackItem2, null);
                            xVar2.p(1);
                            if (z13) {
                                xVar2.f5128a.c(new C8.h(C8.h.a.ON_ITEM_PAUSED, null, 0, basePlaybackItem2, 6));
                            }
                        }
                    }
                };
                i iVar = new i(xVar, i10);
                N6.f.a aVar4 = new N6.f.a();
                aVar4.f13156n = true;
                aVar4.f13181f = false;
                aVar4.f13178c = N6.g.a.None;
                aVar4.b(N6.g.c.MediaTypeTVShow);
                aVar4.b(N6.g.c.MediaTypeMovie);
                MediaLibrary mediaLibraryD3 = com.apple.android.medialibrary.library.a.d0();
                if (mediaLibraryD3 != null) {
                    p522zh.m<com.apple.android.medialibrary.results.l> mVarC = ((com.apple.android.medialibrary.library.a) mediaLibraryD3).C(new M6.d(MediaLibrary.e.EntityTypeTrack, M6.d.b.ID_TYPE_PID, basePlaybackItem.getPersistentId()), new N6.f(aVar4));
                    o oVar4 = Wh.a.f25060a;
                    mVarC.i(new Oh.d(executorService)).j(eVar6, iVar);
                }
            }
        }

        public final void b(boolean z10) {
            boolean z11 = true;
            if (z10) {
                try {
                    J.f60481a.getClass();
                    if (!((Boolean) J.g().d(J.f60488h, Boolean.FALSE)).booleanValue()) {
                        z11 = false;
                    }
                } catch (Exception unused) {
                    int i10 = DownloadService.f43003M;
                }
            }
            int i11 = DownloadService.f43003M;
            DownloadService downloadService = this.f43022f.get();
            if (downloadService != null) {
                downloadService.f43008c.g(z11);
            }
        }

        public final void c(B8.b listener) {
            p379s8.a aVar;
            t tVar;
            DownloadService downloadService = this.f43022f.get();
            if (downloadService == null || (aVar = downloadService.f43007b) == null) {
                return;
            }
            l.g(listener, "listener");
            ArrayMap<B8.b, Ah.b> arrayMap = aVar.f75455a;
            if (arrayMap.containsKey(listener) || (tVar = aVar.f75456b) == null) {
                return;
            }
            listener.toString();
            p379s8.a.C0823a c0823a = new p379s8.a.C0823a(listener);
            tVar.g(c0823a);
            arrayMap.put(listener, c0823a);
        }

        public final void d(p398t8.c cVar) {
            DownloadService downloadService = this.f43022f.get();
            if (downloadService != null) {
                downloadService.f43006a.g(cVar);
            }
        }

        public final void e() {
            DownloadService downloadService = this.f43022f.get();
            if (downloadService != null) {
                e eVar = downloadService.f43004H;
                if (!eVar.f43023a) {
                    downloadService.getApplicationContext().registerReceiver(eVar, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                }
                g gVar = downloadService.f43006a;
                if (!gVar.f75475c.f7689b.e()) {
                    p398t8.d dVar = p398t8.d.SERVICE_CONNECTED;
                    gVar.f75483k = dVar;
                    gVar.f75475c.c(new p448w2.b(null, dVar));
                }
                p248lh.b bVarB = p248lh.b.b();
                b bVar = downloadService.f43005L;
                DownloadServiceProgressAvailableEvent downloadServiceProgressAvailableEvent = new DownloadServiceProgressAvailableEvent();
                downloadServiceProgressAvailableEvent.f43047a = new WeakReference<>(bVar);
                synchronized (bVarB.f64486c) {
                    bVarB.f64486c.put(DownloadServiceProgressAvailableEvent.class, downloadServiceProgressAvailableEvent);
                }
                bVarB.f(downloadServiceProgressAvailableEvent);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class e extends BroadcastReceiver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f43023a = false;

        public e() {
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            DownloadService downloadService;
            E8.e eVar;
            if (!this.f43023a) {
                this.f43023a = true;
            } else {
                if (!com.apple.android.music.download.controller.a.k() || (eVar = (downloadService = DownloadService.this).f43008c) == null || eVar.f3269b.b() <= 0) {
                    return;
                }
                downloadService.f43008c.g(false);
            }
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: MusicApp */
    public static final class f {
        private static final /* synthetic */ f[] $VALUES;
        public static final f OUT_OF_STORAGE;
        public static final f PAUSE_DOWNLOAD;
        public static final f PROGRESS_DOWNLOAD;
        public static final f START_DOWNLOAD;

        static {
            f fVar = new f("START_DOWNLOAD", 0);
            START_DOWNLOAD = fVar;
            f fVar2 = new f("PAUSE_DOWNLOAD", 1);
            PAUSE_DOWNLOAD = fVar2;
            f fVar3 = new f("PROGRESS_DOWNLOAD", 2);
            PROGRESS_DOWNLOAD = fVar3;
            f fVar4 = new f("OUT_OF_STORAGE", 3);
            OUT_OF_STORAGE = fVar4;
            $VALUES = new f[]{fVar, fVar2, fVar3, fVar4};
        }

        public f() {
            throw null;
        }

        public static f valueOf(String str) {
            return (f) Enum.valueOf(f.class, str);
        }

        public static f[] values() {
            return (f[]) $VALUES.clone();
        }
    }

    public final void a() {
        if (this.f43013h == null) {
            Intent intent = new Intent(this, (Class<?>) MainActivity.class);
            intent.putExtra("intent_key_show_downloads", true);
            intent.setFlags(C.ENCODING_PCM_32BIT);
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            C4153i c4153i = C4153i.f51285a;
            Bundle bundle = new Bundle();
            if (arrayList.isEmpty()) {
                throw new IllegalStateException("No intents added to TaskStackBuilder; cannot getPendingIntent");
            }
            Intent[] intentArr = (Intent[]) arrayList.toArray(new Intent[0]);
            intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
            PendingIntent activities = PendingIntent.getActivities(this, 0, intentArr, 201326592, bundle);
            this.f43013h = activities;
            this.f43010e.f61791g = activities;
        }
    }

    public final void b() {
        if (this.f43008c != null) {
            stopForeground(2);
            this.f43017y.set(false);
            this.f43009d.cancel(12);
            this.f43008c.f3273f.a();
        }
    }

    public final void c() {
        if (this.f43010e != null) {
            return;
        }
        m mVar = new m(this, "downloads");
        mVar.w.icon = R.drawable.notifications_download;
        mVar.e(BitmapFactory.decodeResource(getResources(), R.mipmap.ic_launcher));
        mVar.d(2, false);
        mVar.f61799p = true;
        mVar.f61802s = 1;
        mVar.f61801r = getBaseContext().getColor(R.color.color_primary);
        this.f43010e = mVar;
    }

    public final void d(f fVar) {
        String strA;
        Objects.toString(fVar);
        if (this.f43012g) {
            return;
        }
        if (this.f43010e == null) {
            c();
        }
        int i10 = c.f43021b[fVar.ordinal()];
        if (i10 == 1) {
            m mVar = this.f43010e;
            String string = getResources().getString(R.string.download_notification_title);
            mVar.getClass();
            mVar.f61789e = m.b(string);
            this.f43010e.c(getResources().getString(R.string.download_notification_desc_start));
            this.f43010e.f61791g = null;
        } else if (i10 == 2) {
            m mVar2 = this.f43010e;
            String string2 = getResources().getString(R.string.download_notification_title);
            mVar2.getClass();
            mVar2.f61789e = m.b(string2);
            this.f43010e.c(getResources().getString(R.string.download_notification_desc_paused));
            a();
        } else if (i10 == 3) {
            int iB = this.f43006a.b();
            m mVar3 = this.f43010e;
            String string3 = getResources().getString(R.string.download_notification_title);
            mVar3.getClass();
            mVar3.f61789e = m.b(string3);
            this.f43010e.c(getResources().getQuantityString(R.plurals.download_notification_desc_progress, iB, Integer.valueOf(iB)));
            if (this.f43015k == null) {
                Intent intent = new Intent("CancelAllDownloads", null, this, NotificationBroadcastReceiver.class);
                intent.putExtra("NOTIFICATION_ID", 100);
                C4153i c4153i = C4153i.f51285a;
                j jVar = new j(R.mipmap.ic_launcher, PendingIntent.getBroadcast(this, 100, intent, 201326592), getString(R.string.download_notification_cancel_all_downloads));
                this.f43015k = jVar;
                this.f43010e.f61786b.add(jVar);
            }
            a();
        } else if (i10 == 4) {
            m mVar4 = this.f43010e;
            String string4 = getResources().getString(R.string.download_out_of_storage_title);
            mVar4.getClass();
            mVar4.f61789e = m.b(string4);
            try {
                strA = J.a();
            } catch (Exception unused) {
                strA = "";
            }
            this.f43010e.c(strA.equals(getResources().getStringArray(R.array.download_locations_values)[1]) ? getString(R.string.download_out_of_storage_message_sd_card) : getString(R.string.download_out_of_storage_message_device));
            a();
        }
        this.f43009d.notify(12, this.f43010e.a());
    }

    public final void e() {
        Notification notificationA;
        AtomicBoolean atomicBoolean = this.f43017y;
        atomicBoolean.get();
        Objects.toString(this.f43010e);
        try {
            if (this.f43010e == null) {
                c();
            }
            notificationA = this.f43010e.a();
        } catch (Exception unused) {
            m mVar = new m(this, "downloads");
            mVar.w.icon = R.drawable.notifications_download;
            notificationA = mVar.a();
        }
        try {
            if (Build.VERSION.SDK_INT >= 34) {
                startForeground(12, notificationA, 1);
            } else {
                startForeground(12, notificationA, 1);
            }
            atomicBoolean.set(true);
            NotificationManager notificationManager = this.f43009d;
            if (notificationManager != null) {
                notificationManager.notify(12, notificationA);
            }
        } catch (IllegalStateException unused2) {
            atomicBoolean.set(false);
            f();
        }
    }

    public final void f() {
        e eVar = this.f43004H;
        if (this.f43012g) {
            return;
        }
        this.f43012g = true;
        try {
            com.apple.android.music.download.controller.a.t();
        } catch (Exception unused) {
        } finally {
            if (eVar.f43023a) {
                g();
            }
            p398t8.e.a().e();
            stopSelf();
        }
    }

    public final void g() {
        e eVar = this.f43004H;
        try {
            if (eVar.f43023a) {
                getApplicationContext().unregisterReceiver(eVar);
            }
        } catch (Exception unused) {
        }
    }

    @Override // p398t8.c
    public final String getIdForDownloadProgress() {
        return null;
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return new d(new WeakReference(this));
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        this.f43009d = (NotificationManager) getSystemService("notification");
        NotificationChannel notificationChannel = new NotificationChannel("downloads", getString(R.string.download_notification_channel_name), 2);
        notificationChannel.enableVibration(false);
        notificationChannel.enableLights(false);
        this.f43009d.createNotificationChannel(notificationChannel);
        e();
        if (!this.f43011f) {
            this.f43011f = true;
            d(f.START_DOWNLOAD);
        }
        p522zh.m.g(0).i(Wh.a.f25062c).j(new C1135c(), Fh.a.f4432e);
        this.l = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler(this.f43016x);
        this.f43007b = new p379s8.a();
        p418u8.c cVar = new p418u8.c();
        p418u8.d dVar = new p418u8.d(new p494y8.b(this, this.f43007b));
        synchronized (cVar) {
            cVar.f76501a.put(dVar.f76500a, dVar);
            Unit unit = Unit.f62964a;
        }
        p248lh.b.b().j(0, this, false);
        g gVar = new g();
        this.f43006a = gVar;
        E8.e eVar = new E8.e(this, gVar, new G8.b(), new com.apple.android.music.library3.librarypin.j(9), new F8.b(), this.f43007b, cVar);
        this.f43008c = eVar;
        g gVar2 = this.f43006a;
        gVar2.l = eVar;
        gVar2.g(this);
        if (com.apple.android.medialibrary.library.a.d0() == null || !((com.apple.android.medialibrary.library.a) com.apple.android.medialibrary.library.a.d0()).isReady()) {
            f();
        }
    }

    @Override // android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        if (this.f43009d != null) {
            stopForeground(1);
            this.f43017y.set(false);
            this.f43009d.cancel(12);
        }
        Thread.setDefaultUncaughtExceptionHandler(this.l);
        if (p248lh.b.b().e(this)) {
            p248lh.b bVarB = p248lh.b.b();
            synchronized (bVarB.f64486c) {
                DownloadServiceProgressAvailableEvent.class.cast(bVarB.f64486c.remove(DownloadServiceProgressAvailableEvent.class));
            }
            p248lh.b.b().l(this);
        }
        g gVar = this.f43006a;
        if (gVar != null) {
            C1093a c1093a = gVar.f75480h;
            if (c1093a != null) {
                c1093a.clear();
                gVar.f75480h = null;
            }
            C1093a c1093a2 = gVar.f75482j;
            if (c1093a2 != null) {
                c1093a2.clear();
                gVar.f75482j = null;
            }
            gVar.f75479g.dispose();
            gVar.f75479g = null;
        }
    }

    @Override // p398t8.c
    public final void onDownloadStateChanged(p398t8.b bVar, p398t8.d dVar) throws Throwable {
        if (bVar != null) {
            if (dVar != p398t8.d.SERVICE_OUT_OF_STORAGE || this.f43014j) {
                return;
            }
            this.f43014j = true;
            p248lh.b.b().f(new OutOfStorageEvent());
            com.apple.android.music.download.controller.a.a();
            return;
        }
        int i10 = c.f43020a[dVar.ordinal()];
        if (i10 != 1 && i10 != 2) {
            if (i10 != 3) {
                return;
            }
            d(f.PROGRESS_DOWNLOAD);
        } else {
            J j10 = J.f60481a;
            Xj.c cVar = Y.f13596a;
            C1699g.d(Xj.b.f26480b, new I(2, null));
            f();
        }
    }

    public void onEvent(LogoutEvent logoutEvent) {
        b();
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i10, int i11) {
        if (intent != null) {
            intent.getAction();
        }
        e();
        return 1;
    }

    @Override // android.app.Service
    public final void onTaskRemoved(Intent intent) {
        super.onTaskRemoved(intent);
        E8.e eVar = this.f43008c;
        if (eVar != null) {
            eVar.h();
        }
        f();
    }

    public final void onTimeout(int i10, int i11) {
        if (Build.VERSION.SDK_INT >= 35) {
            try {
                stopForeground(1);
                NotificationManager notificationManager = this.f43009d;
                if (notificationManager != null) {
                    notificationManager.cancel(12);
                }
                E8.e eVar = this.f43008c;
                if (eVar != null) {
                    eVar.h();
                }
            } finally {
                f();
            }
        }
    }

    @Override // p398t8.c
    public final boolean shouldReceiveDownloadProgress() {
        return false;
    }

    @Override // p398t8.c
    public final void onDownloadProgressChanged(float f10) {
    }
}
