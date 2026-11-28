package com.apple.android.music.download.controller;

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
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.medialibrary.results.C10517d;
import com.apple.android.music.R;
import com.apple.android.music.commerce.events.LogoutEvent;
import com.apple.android.music.common.MainActivity;
import com.apple.android.music.download.events.DownloadServiceProgressAvailableEvent;
import com.apple.android.music.download.events.OutOfStorageEvent;
import com.apple.android.music.library3.librarypin.C13012j;
import com.apple.android.music.model.AlbumCollectionItem;
import com.apple.android.music.model.ArtistCollectionItem;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.model.BasePlaybackItem;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.PlaylistCollectionItem;
import com.apple.android.music.playback.model.StoreMediaItemMapper;
import com.apple.android.music.pushnotifications.NotificationBroadcastReceiver;
import com.apple.android.music.utils.C15564i;
import com.google.android.exoplayer2.C16311C;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p017Ah.InterfaceC0136b;
import p030B8.InterfaceC0266b;
import p035Bd.C0354c;
import p052C8.C0569d;
import p052C8.C0573h;
import p083Dh.InterfaceC0870b;
import p083Dh.InterfaceC0873e;
import p096E8.C1034e;
import p1000zh.AbstractC25927m;
import p108F.C1199a;
import p117F8.C1345b;
import p126Fh.C1434a;
import p134G4.C1521c;
import p138G8.C1581b;
import p138G8.C1584e;
import p138G8.C1586g;
import p138G8.C1588i;
import p138G8.C1590k;
import p138G8.C1603x;
import p138G8.EnumC1579A;
import p188Ih.C2422t;
import p259M6.C3651d;
import p280N6.C3918f;
import p280N6.InterfaceC3919g;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p311Oh.C4507d;
import p311Oh.C4518o;
import p475Wh.C7482a;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p712ja.C19381I;
import p712ja.C19383J;
import p712ja.C19404U;
import p725k2.C19650j;
import p725k2.C19653m;
import p753lh.C20390b;
import p778n9.C20770d;
import p794o9.EnumC21144g;
import p870s8.C23119a;
import p870s8.C23125g;
import p881t8.C23301b;
import p881t8.C23304e;
import p881t8.EnumC23303d;
import p881t8.InterfaceC23302c;
import p895u8.C23432c;
import p895u8.C23433d;
import p922w2.C24287b;
import p971y8.C25334b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class DownloadService extends Service implements InterfaceC23302c {

    /* JADX INFO: renamed from: M */
    public static final /* synthetic */ int f44213M = 0;

    /* JADX INFO: renamed from: a */
    public C23125g f44216a;

    /* JADX INFO: renamed from: b */
    public C23119a f44217b;

    /* JADX INFO: renamed from: c */
    public C1034e f44218c;

    /* JADX INFO: renamed from: d */
    public NotificationManager f44219d;

    /* JADX INFO: renamed from: e */
    public C19653m f44220e;

    /* JADX INFO: renamed from: f */
    public boolean f44221f;

    /* JADX INFO: renamed from: g */
    public boolean f44222g;

    /* JADX INFO: renamed from: h */
    public PendingIntent f44223h;

    /* JADX INFO: renamed from: j */
    public boolean f44224j;

    /* JADX INFO: renamed from: k */
    public C19650j f44225k;

    /* JADX INFO: renamed from: l */
    public Thread.UncaughtExceptionHandler f44226l;

    /* JADX INFO: renamed from: x */
    public final C12351a f44227x = new C12351a();

    /* JADX INFO: renamed from: y */
    public final AtomicBoolean f44228y = new AtomicBoolean(false);

    /* JADX INFO: renamed from: H */
    public final C12355e f44214H = new C12355e();

    /* JADX INFO: renamed from: L */
    public final C12352b f44215L = new C12352b();

    /* JADX INFO: renamed from: com.apple.android.music.download.controller.DownloadService$a */
    /* JADX INFO: compiled from: MusicApp */
    public class C12351a implements Thread.UncaughtExceptionHandler {
        public C12351a() {
        }

        @Override // java.lang.Thread.UncaughtExceptionHandler
        public final void uncaughtException(Thread thread, Throwable th2) {
            DownloadService downloadService = DownloadService.this;
            NotificationManager notificationManager = downloadService.f44219d;
            if (notificationManager != null) {
                notificationManager.cancel(12);
            }
            downloadService.f44222g = true;
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler = downloadService.f44226l;
            if (uncaughtExceptionHandler != null) {
                uncaughtExceptionHandler.uncaughtException(thread, th2);
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.download.controller.DownloadService$b */
    /* JADX INFO: compiled from: MusicApp */
    public class C12352b implements InterfaceC0870b<InterfaceC23302c, Boolean> {
        public C12352b() {
        }

        @Override // p083Dh.InterfaceC0870b
        /* JADX INFO: renamed from: a */
        public final void mo1534a(Serializable serializable, Object obj) throws Throwable {
            InterfaceC23302c interfaceC23302c = (InterfaceC23302c) obj;
            C23125g c23125g = DownloadService.this.f44216a;
            if (c23125g != null) {
                c23125g.m29418g(interfaceC23302c);
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.download.controller.DownloadService$c */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class C12353c {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f44231a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f44232b;

        static {
            int[] iArr = new int[EnumC12356f.values().length];
            f44232b = iArr;
            try {
                iArr[EnumC12356f.START_DOWNLOAD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f44232b[EnumC12356f.PAUSE_DOWNLOAD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f44232b[EnumC12356f.PROGRESS_DOWNLOAD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f44232b[EnumC12356f.OUT_OF_STORAGE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[EnumC23303d.values().length];
            f44231a = iArr2;
            try {
                iArr2[EnumC23303d.SERVICE_CANCEL_ALL.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f44231a[EnumC23303d.SERVICE_COMPLETE_ALL.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f44231a[EnumC23303d.SERVICE_DOWNLOAD_NUMBER_UPDATE.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.download.controller.DownloadService$d */
    /* JADX INFO: compiled from: MusicApp */
    public static class BinderC12354d extends Binder {

        /* JADX INFO: renamed from: f */
        public final WeakReference<DownloadService> f44233f;

        public BinderC12354d(WeakReference<DownloadService> weakReference) {
            this.f44233f = weakReference;
        }

        /* JADX INFO: renamed from: a */
        public final void m16300a(final BaseContentItem item, final boolean z10) {
            int i10 = 0;
            DownloadService downloadService = this.f44233f.get();
            if (downloadService == null) {
                int i11 = DownloadService.f44213M;
                return;
            }
            C1034e c1034e = downloadService.f44218c;
            c1034e.getClass();
            C19981l.m26525g(item, "item");
            final C1603x c1603x = c1034e.f3278f;
            EnumC1579A enumC1579AM2684c = c1603x.m2684c(item);
            EnumC1579A enumC1579A = EnumC1579A.NONE;
            if (enumC1579AM2684c == enumC1579A) {
                C23301b c23301b = new C23301b(item.getId(), item.getPersistentId());
                C0569d c0569d = c1034e.f3274b.f77204a;
                c0569d.getClass();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                synchronized (c0569d) {
                    c0569d.f1923b.put(c23301b, Long.valueOf(jElapsedRealtime));
                    Unit unit = Unit.f64582a;
                }
            }
            EnumC1579A enumC1579AM2684c2 = c1603x.m2684c(item);
            boolean z11 = item instanceof PlaylistCollectionItem;
            boolean z12 = (z11 && ((PlaylistCollectionItem) item).isOwner()) || item.isFromCollaborativeContainer();
            Object objValueOf = z11 ? Boolean.valueOf(((PlaylistCollectionItem) item).isOwner()) : -1;
            item.isFromCollaborativeContainer();
            Objects.toString(enumC1579AM2684c2);
            objValueOf.toString();
            if (enumC1579AM2684c2 == enumC1579A || z12) {
                int contentType = item.getContentType();
                item.getTitle();
                item.getPersistentId();
                ExecutorService executorService = c1603x.f5167b;
                if (contentType != 27 && contentType != 30 && contentType != 36) {
                    switch (contentType) {
                        case 1:
                        case 2:
                            break;
                        case 3:
                        case 5:
                            InterfaceC0873e interfaceC0873e = new InterfaceC0873e() { // from class: G8.j
                                @Override // p083Dh.InterfaceC0873e
                                public final void accept(Object obj) {
                                    BaseContentItem baseContentItem;
                                    int i12;
                                    AbstractC10525l it = (AbstractC10525l) obj;
                                    C19981l.m26525g(it, "it");
                                    C1603x c1603x2 = c1603x;
                                    if (!c1603x2.getWritableDatabase().isOpen()) {
                                        c1603x2.m2688k("addDownloadableAlbum ERROR writeDatabase is not open");
                                        return;
                                    }
                                    it.getItemCount();
                                    if (!(it instanceof C10517d)) {
                                        c1603x2.m2688k("addDownloadableAlbum ERROR invalid collection results type");
                                        return;
                                    }
                                    C10517d c10517d = (C10517d) it;
                                    CollectionItemView collectionItemView = c10517d.f38413f;
                                    if (!(collectionItemView instanceof AlbumCollectionItem)) {
                                        c1603x2.m2688k("addDownloadableAlbum ERROR invalid collection EntityType " + collectionItemView);
                                        return;
                                    }
                                    AbstractC10525l abstractC10525l = c10517d.f38414g;
                                    int itemCount = abstractC10525l.getItemCount();
                                    boolean zM25731c = C19404U.m25731c();
                                    ArrayList arrayList = new ArrayList();
                                    int i13 = 0;
                                    int i14 = 0;
                                    boolean z13 = false;
                                    while (true) {
                                        baseContentItem = item;
                                        if (i13 >= itemCount) {
                                            break;
                                        }
                                        CollectionItemView itemAtIndex = abstractC10525l.getItemAtIndex(i13);
                                        if (itemAtIndex != null) {
                                            BasePlaybackItem basePlaybackItem = (BasePlaybackItem) itemAtIndex;
                                            arrayList.add(basePlaybackItem.getSubscriptionStoreId());
                                            if (basePlaybackItem.isDownloaded() || !basePlaybackItem.isAvailable()) {
                                                i12 = i13;
                                                basePlaybackItem.isDownloaded();
                                                basePlaybackItem.isAvailable();
                                            } else {
                                                if (!zM25731c && basePlaybackItem.isExplicit()) {
                                                    basePlaybackItem.getTitle();
                                                    z13 = true;
                                                }
                                                i12 = i13;
                                                if (c1603x2.m2687j(basePlaybackItem, 0L, z10)) {
                                                    c1603x2.m2691n(basePlaybackItem, baseContentItem);
                                                    i14++;
                                                }
                                            }
                                        } else {
                                            i12 = i13;
                                        }
                                        i13 = i12 + 1;
                                    }
                                    if (C20770d.f67450d == null) {
                                        C20770d.f67450d = new C20770d();
                                    }
                                    C20770d c20770d = C20770d.f67450d;
                                    C19981l.m26522d(c20770d);
                                    c20770d.m27366d(arrayList, EnumC21144g.DOWNLOAD);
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
                                        contentValues.put("track_count", Integer.valueOf(abstractC10525l.getItemCount()));
                                        contentValues.put("disc_count", (Integer) 1);
                                        contentValues.put("download_state", Integer.valueOf(EnumC1579A.DOWNLOADING.m2674a()));
                                        contentValues.put("artwork_token", "");
                                        c1603x2.getWritableDatabase().insert("downloadable_album", null, contentValues);
                                        c1603x2.m2696v(c1603x2.getReadableDatabase(), false);
                                        c1603x2.m2693p(i14);
                                        c1603x2.m2689l(baseContentItem);
                                    } else if (c1603x2.m2685h() == 0) {
                                        c1603x2.m2693p(0);
                                    }
                                    c10517d.release();
                                    if (z13) {
                                        c1603x2.m2690m();
                                    }
                                }
                            };
                            C1590k c1590k = new C1590k(c1603x);
                            C3918f.a aVar = new C3918f.a();
                            aVar.f13321n = true;
                            aVar.f13347f = true;
                            aVar.f13344c = InterfaceC3919g.a.None;
                            MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
                            if (mediaLibraryM15114d0 != null) {
                                AbstractC25927m<AbstractC10525l> abstractC25927mMo15081d = ((C10503a) mediaLibraryM15114d0).mo15081d(new C3651d(MediaLibrary.EnumC10500e.EntityTypeAlbum, C3651d.b.ID_TYPE_PID, item.getPersistentId()), new C3918f(aVar));
                                C4518o c4518o = C7482a.f25397a;
                                abstractC25927mMo15081d.m32296l(new C4507d(executorService)).m32295j(interfaceC0873e, c1590k);
                                return;
                            }
                            return;
                        case 4:
                            InterfaceC0873e interfaceC0873e2 = new InterfaceC0873e() { // from class: G8.f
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
                                @Override // p083Dh.InterfaceC0873e
                                public final void accept(Object obj) {
                                    BaseContentItem baseContentItem;
                                    AbstractC10525l it = (AbstractC10525l) obj;
                                    C19981l.m26525g(it, "it");
                                    C1603x c1603x2 = c1603x;
                                    if (!c1603x2.getWritableDatabase().isOpen()) {
                                        c1603x2.m2688k("addDownloadablePlaylist ERROR DB is not open");
                                        return;
                                    }
                                    it.getItemCount();
                                    it.toString();
                                    if (!(it instanceof C10517d)) {
                                        c1603x2.m2688k("addDownloadablePlaylist ERROR invalid collection results type " + it);
                                        return;
                                    }
                                    C10517d c10517d = (C10517d) it;
                                    CollectionItemView collectionItemView = c10517d.f38413f;
                                    if (!(collectionItemView instanceof PlaylistCollectionItem)) {
                                        c1603x2.m2688k("addDownloadablePlaylist ERROR invalid collection EntityType " + collectionItemView);
                                        return;
                                    }
                                    AbstractC10525l abstractC10525l = c10517d.f38414g;
                                    int itemCount = abstractC10525l.getItemCount();
                                    PlaylistCollectionItem playlistCollectionItem = (PlaylistCollectionItem) collectionItemView;
                                    playlistCollectionItem.getPersistentId();
                                    playlistCollectionItem.getTitle();
                                    boolean zM25731c = C19404U.m25731c();
                                    if (C20770d.f67450d == null) {
                                        C20770d.f67450d = new C20770d();
                                    }
                                    C20770d c20770d = C20770d.f67450d;
                                    C19981l.m26522d(c20770d);
                                    long[] jArrM15164j = it.m15164j();
                                    C19981l.m26524f(jArrM15164j, "itemsSubscriptionStoreIDs(...)");
                                    EnumC21144g source = EnumC21144g.DOWNLOAD;
                                    C19981l.m26525g(source, "source");
                                    ArrayList arrayList = new ArrayList(jArrM15164j.length);
                                    for (long j10 : jArrM15164j) {
                                        arrayList.add(String.valueOf(j10));
                                    }
                                    c20770d.m27366d(arrayList, source);
                                    int i12 = 0;
                                    int i13 = 0;
                                    boolean z13 = false;
                                    while (true) {
                                        baseContentItem = item;
                                        if (i12 >= itemCount) {
                                            break;
                                        }
                                        CollectionItemView itemAtIndex = abstractC10525l.getItemAtIndex(i12);
                                        if (itemAtIndex != null) {
                                            BasePlaybackItem basePlaybackItem = (BasePlaybackItem) itemAtIndex;
                                            EnumC1579A enumC1579AM2684c3 = c1603x2.m2684c(basePlaybackItem);
                                            basePlaybackItem.getTitle();
                                            basePlaybackItem.isDownloaded();
                                            basePlaybackItem.isAvailable();
                                            enumC1579AM2684c3.toString();
                                            if (!basePlaybackItem.isDownloaded() && basePlaybackItem.isAvailable() && (enumC1579AM2684c3 == EnumC1579A.NONE || enumC1579AM2684c3 == EnumC1579A.IDLE)) {
                                                if (!zM25731c && basePlaybackItem.isExplicit()) {
                                                    basePlaybackItem.getTitle();
                                                    z13 = true;
                                                }
                                                if (c1603x2.m2687j(basePlaybackItem, playlistCollectionItem.getPersistentId(), z10)) {
                                                    c1603x2.m2691n(basePlaybackItem, baseContentItem);
                                                    i13++;
                                                    if (i13 % 50 == 0) {
                                                        c1603x2.m2696v(c1603x2.getReadableDatabase(), false);
                                                        c1603x2.m2693p(50);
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
                                        contentValues.put("track_count", Integer.valueOf(abstractC10525l.getItemCount()));
                                        contentValues.put("download_state", Integer.valueOf(EnumC1579A.DOWNLOADING.m2674a()));
                                        contentValues.put("artwork_token", "");
                                        c1603x2.getWritableDatabase().insert("downloadable_playlist", null, contentValues);
                                        c1603x2.m2696v(c1603x2.getReadableDatabase(), false);
                                        int i14 = i13 % 50;
                                        if (i14 > 0) {
                                            c1603x2.m2693p(i14);
                                        }
                                        c1603x2.m2689l(baseContentItem);
                                    } else {
                                        c1603x2.m2696v(c1603x2.getReadableDatabase(), false);
                                        if (i13 > 0) {
                                            int i15 = i13 % 50;
                                            if (i15 > 0) {
                                                c1603x2.m2693p(i15);
                                            }
                                        } else {
                                            Cursor cursorRawQuery = c1603x2.getReadableDatabase() != null ? c1603x2.getReadableDatabase().rawQuery("SELECT * FROM  downloadable_item ", null) : null;
                                            if ((cursorRawQuery != null ? cursorRawQuery.getCount() : 0) == 0) {
                                                c1603x2.m2693p(0);
                                            }
                                        }
                                    }
                                    c10517d.release();
                                    if (z13) {
                                        c1603x2.m2690m();
                                    }
                                }
                            };
                            C1586g c1586g = new C1586g(c1603x, i10);
                            C3918f.a aVar2 = new C3918f.a();
                            aVar2.f13321n = true;
                            aVar2.f13347f = false;
                            aVar2.f13344c = InterfaceC3919g.a.None;
                            MediaLibrary mediaLibraryM15114d1 = C10503a.m15114d0();
                            if (mediaLibraryM15114d1 != null) {
                                AbstractC25927m<AbstractC10525l> abstractC25927mMo15082e = ((C10503a) mediaLibraryM15114d1).mo15082e(new C3651d(MediaLibrary.EnumC10500e.EntityTypeContainer, C3651d.b.ID_TYPE_PID, item.getPersistentId()), new C3918f(aVar2));
                                C4518o c4518o2 = C7482a.f25397a;
                                abstractC25927mMo15082e.m32296l(new C4507d(executorService)).m32295j(interfaceC0873e2, c1586g);
                                return;
                            }
                            return;
                        case 6:
                            InterfaceC0873e interfaceC0873e3 = new InterfaceC0873e() { // from class: G8.d
                                @Override // p083Dh.InterfaceC0873e
                                public final void accept(Object obj) {
                                    BaseContentItem baseContentItem;
                                    int i12;
                                    AbstractC10525l it = (AbstractC10525l) obj;
                                    C19981l.m26525g(it, "it");
                                    C1603x c1603x2 = c1603x;
                                    if (!c1603x2.getWritableDatabase().isOpen()) {
                                        c1603x2.m2688k("addDownloadableArtist ERROR writeDatabase is not open");
                                        return;
                                    }
                                    it.getItemCount();
                                    if (!(it instanceof C10517d)) {
                                        c1603x2.m2688k("addDownloadableArtist ERROR invalid collection results type");
                                        return;
                                    }
                                    C10517d c10517d = (C10517d) it;
                                    CollectionItemView collectionItemView = c10517d.f38413f;
                                    if (!(collectionItemView instanceof ArtistCollectionItem)) {
                                        c1603x2.m2688k("addDownloadableArtist ERROR invalid collection EntityType " + collectionItemView);
                                        return;
                                    }
                                    AbstractC10525l abstractC10525l = c10517d.f38414g;
                                    int itemCount = abstractC10525l.getItemCount();
                                    boolean zM25731c = C19404U.m25731c();
                                    ArrayList arrayList = new ArrayList();
                                    int i13 = 0;
                                    int i14 = 0;
                                    boolean z13 = false;
                                    while (true) {
                                        baseContentItem = item;
                                        if (i13 >= itemCount) {
                                            break;
                                        }
                                        CollectionItemView itemAtIndex = abstractC10525l.getItemAtIndex(i13);
                                        if (itemAtIndex != null) {
                                            BasePlaybackItem basePlaybackItem = (BasePlaybackItem) itemAtIndex;
                                            arrayList.add(basePlaybackItem.getSubscriptionStoreId());
                                            if (basePlaybackItem.isDownloaded() || !basePlaybackItem.isAvailable()) {
                                                i12 = i13;
                                                basePlaybackItem.isDownloaded();
                                                basePlaybackItem.isAvailable();
                                            } else {
                                                if (!zM25731c && basePlaybackItem.isExplicit()) {
                                                    basePlaybackItem.getTitle();
                                                    z13 = true;
                                                }
                                                i12 = i13;
                                                if (c1603x2.m2687j(basePlaybackItem, 0L, z10)) {
                                                    c1603x2.m2691n(basePlaybackItem, baseContentItem);
                                                    i14++;
                                                }
                                            }
                                        } else {
                                            i12 = i13;
                                        }
                                        i13 = i12 + 1;
                                    }
                                    if (C20770d.f67450d == null) {
                                        C20770d.f67450d = new C20770d();
                                    }
                                    C20770d c20770d = C20770d.f67450d;
                                    C19981l.m26522d(c20770d);
                                    c20770d.m27366d(arrayList, EnumC21144g.DOWNLOAD);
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
                                        contentValues.put("track_count", Integer.valueOf(abstractC10525l.getItemCount()));
                                        contentValues.put("disc_count", (Integer) 1);
                                        contentValues.put("download_state", Integer.valueOf(EnumC1579A.DOWNLOADING.m2674a()));
                                        contentValues.put("artwork_token", "");
                                        c1603x2.getWritableDatabase().insert("downloadable_album", null, contentValues);
                                        c1603x2.m2696v(c1603x2.getReadableDatabase(), false);
                                        c1603x2.m2693p(i14);
                                        c1603x2.m2689l(baseContentItem);
                                    } else if (c1603x2.m2685h() == 0) {
                                        c1603x2.m2693p(0);
                                    }
                                    c10517d.release();
                                    if (z13) {
                                        c1603x2.m2690m();
                                    }
                                }
                            };
                            C1584e c1584e = new C1584e(c1603x, i10);
                            C3918f.a aVar3 = new C3918f.a();
                            aVar3.f13321n = true;
                            aVar3.f13347f = true;
                            aVar3.f13344c = InterfaceC3919g.a.None;
                            MediaLibrary mediaLibraryM15114d2 = C10503a.m15114d0();
                            if (mediaLibraryM15114d2 != null) {
                                AbstractC25927m<AbstractC10525l> abstractC25927mMo15088k = ((C10503a) mediaLibraryM15114d2).mo15088k(new C3651d(MediaLibrary.EnumC10500e.EntityTypeAlbumArtist, C3651d.b.ID_TYPE_PID, item.getPersistentId()), new C3918f(aVar3));
                                C4518o c4518o3 = C7482a.f25397a;
                                abstractC25927mMo15088k.m32296l(new C4507d(executorService)).m32295j(interfaceC0873e3, c1584e);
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
                InterfaceC0873e interfaceC0873e4 = new InterfaceC0873e() { // from class: G8.h
                    @Override // p083Dh.InterfaceC0873e
                    public final void accept(Object obj) {
                        AbstractC10525l it = (AbstractC10525l) obj;
                        C19981l.m26525g(it, "it");
                        C1603x c1603x2 = c1603x;
                        boolean zIsOpen = c1603x2.getWritableDatabase().isOpen();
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
                        boolean zM2687j = c1603x2.m2687j(basePlaybackItem3, 0L, z13);
                        if (C20770d.f67450d == null) {
                            C20770d.f67450d = new C20770d();
                        }
                        C20770d c20770d = C20770d.f67450d;
                        C19981l.m26522d(c20770d);
                        c20770d.m27366d(C0354c.m568l(basePlaybackItem3.getSubscriptionStoreId()), EnumC21144g.DOWNLOAD);
                        if (zM2687j) {
                            c1603x2.m2696v(c1603x2.getReadableDatabase(), false);
                            c1603x2.m2691n(basePlaybackItem2, null);
                            c1603x2.m2693p(1);
                            if (z13) {
                                c1603x2.f5166a.mo1744c(new C0573h(C0573h.a.ON_ITEM_PAUSED, null, 0, basePlaybackItem2, 6));
                            }
                        }
                    }
                };
                C1588i c1588i = new C1588i(c1603x, i10);
                C3918f.a aVar4 = new C3918f.a();
                aVar4.f13321n = true;
                aVar4.f13347f = false;
                aVar4.f13344c = InterfaceC3919g.a.None;
                aVar4.m5995b(InterfaceC3919g.c.MediaTypeTVShow);
                aVar4.m5995b(InterfaceC3919g.c.MediaTypeMovie);
                MediaLibrary mediaLibraryM15114d3 = C10503a.m15114d0();
                if (mediaLibraryM15114d3 != null) {
                    AbstractC25927m<AbstractC10525l> abstractC25927mMo15063C = ((C10503a) mediaLibraryM15114d3).mo15063C(new C3651d(MediaLibrary.EnumC10500e.EntityTypeTrack, C3651d.b.ID_TYPE_PID, basePlaybackItem.getPersistentId()), new C3918f(aVar4));
                    C4518o c4518o4 = C7482a.f25397a;
                    abstractC25927mMo15063C.m32294i(new C4507d(executorService)).m32295j(interfaceC0873e4, c1588i);
                }
            }
        }

        /* JADX INFO: renamed from: b */
        public final void m16301b(boolean z10) {
            boolean z11 = true;
            if (z10) {
                try {
                    C19383J.f62054a.getClass();
                    if (!((Boolean) C19383J.m25691g().m25679d(C19383J.f62061h, Boolean.FALSE)).booleanValue()) {
                        z11 = false;
                    }
                } catch (Exception unused) {
                    int i10 = DownloadService.f44213M;
                }
            }
            int i11 = DownloadService.f44213M;
            DownloadService downloadService = this.f44233f.get();
            if (downloadService != null) {
                downloadService.f44218c.m1748g(z11);
            }
        }

        /* JADX INFO: renamed from: c */
        public final void m16302c(InterfaceC0266b listener) {
            C23119a c23119a;
            C2422t c2422t;
            DownloadService downloadService = this.f44233f.get();
            if (downloadService == null || (c23119a = downloadService.f44217b) == null) {
                return;
            }
            C19981l.m26525g(listener, "listener");
            ArrayMap<InterfaceC0266b, InterfaceC0136b> arrayMap = c23119a.f77186a;
            if (arrayMap.containsKey(listener) || (c2422t = c23119a.f77187b) == null) {
                return;
            }
            listener.toString();
            C23119a.a aVar = new C23119a.a(listener);
            c2422t.m32270g(aVar);
            arrayMap.put(listener, aVar);
        }

        /* JADX INFO: renamed from: d */
        public final void m16303d(InterfaceC23302c interfaceC23302c) {
            DownloadService downloadService = this.f44233f.get();
            if (downloadService != null) {
                downloadService.f44216a.m29418g(interfaceC23302c);
            }
        }

        /* JADX INFO: renamed from: e */
        public final void m16304e() {
            DownloadService downloadService = this.f44233f.get();
            if (downloadService != null) {
                C12355e c12355e = downloadService.f44214H;
                if (!c12355e.f44234a) {
                    downloadService.getApplicationContext().registerReceiver(c12355e, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                }
                C23125g c23125g = downloadService.f44216a;
                if (!c23125g.f77206c.f7774b.mo318e()) {
                    EnumC23303d enumC23303d = EnumC23303d.SERVICE_CONNECTED;
                    c23125g.f77214k = enumC23303d;
                    c23125g.f77206c.mo3796c(new C24287b(null, enumC23303d));
                }
                C20390b c20390bM26863b = C20390b.m26863b();
                C12352b c12352b = downloadService.f44215L;
                DownloadServiceProgressAvailableEvent downloadServiceProgressAvailableEvent = new DownloadServiceProgressAvailableEvent();
                downloadServiceProgressAvailableEvent.f44258a = new WeakReference<>(c12352b);
                synchronized (c20390bM26863b.f66131c) {
                    c20390bM26863b.f66131c.put(DownloadServiceProgressAvailableEvent.class, downloadServiceProgressAvailableEvent);
                }
                c20390bM26863b.m26867f(downloadServiceProgressAvailableEvent);
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.download.controller.DownloadService$e */
    /* JADX INFO: compiled from: MusicApp */
    public class C12355e extends BroadcastReceiver {

        /* JADX INFO: renamed from: a */
        public boolean f44234a = false;

        public C12355e() {
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            DownloadService downloadService;
            C1034e c1034e;
            if (!this.f44234a) {
                this.f44234a = true;
            } else {
                if (!C12357a.m16315k() || (c1034e = (downloadService = DownloadService.this).f44218c) == null || c1034e.f3274b.m29413b() <= 0) {
                    return;
                }
                downloadService.f44218c.m1748g(false);
            }
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: com.apple.android.music.download.controller.DownloadService$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class EnumC12356f {
        private static final /* synthetic */ EnumC12356f[] $VALUES;
        public static final EnumC12356f OUT_OF_STORAGE;
        public static final EnumC12356f PAUSE_DOWNLOAD;
        public static final EnumC12356f PROGRESS_DOWNLOAD;
        public static final EnumC12356f START_DOWNLOAD;

        static {
            EnumC12356f enumC12356f = new EnumC12356f("START_DOWNLOAD", 0);
            START_DOWNLOAD = enumC12356f;
            EnumC12356f enumC12356f2 = new EnumC12356f("PAUSE_DOWNLOAD", 1);
            PAUSE_DOWNLOAD = enumC12356f2;
            EnumC12356f enumC12356f3 = new EnumC12356f("PROGRESS_DOWNLOAD", 2);
            PROGRESS_DOWNLOAD = enumC12356f3;
            EnumC12356f enumC12356f4 = new EnumC12356f("OUT_OF_STORAGE", 3);
            OUT_OF_STORAGE = enumC12356f4;
            $VALUES = new EnumC12356f[]{enumC12356f, enumC12356f2, enumC12356f3, enumC12356f4};
        }

        public EnumC12356f() {
            throw null;
        }

        public static EnumC12356f valueOf(String str) {
            return (EnumC12356f) Enum.valueOf(EnumC12356f.class, str);
        }

        public static EnumC12356f[] values() {
            return (EnumC12356f[]) $VALUES.clone();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m16293a() {
        if (this.f44223h == null) {
            Intent intent = new Intent(this, (Class<?>) MainActivity.class);
            intent.putExtra("intent_key_show_downloads", true);
            intent.setFlags(C16311C.ENCODING_PCM_32BIT);
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            C15564i c15564i = C15564i.f52666a;
            Bundle bundle = new Bundle();
            if (arrayList.isEmpty()) {
                throw new IllegalStateException("No intents added to TaskStackBuilder; cannot getPendingIntent");
            }
            Intent[] intentArr = (Intent[]) arrayList.toArray(new Intent[0]);
            intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
            PendingIntent activities = PendingIntent.getActivities(this, 0, intentArr, 201326592, bundle);
            this.f44223h = activities;
            this.f44220e.f63393g = activities;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m16294b() {
        if (this.f44218c != null) {
            stopForeground(2);
            this.f44228y.set(false);
            this.f44219d.cancel(12);
            this.f44218c.f3278f.m2682a();
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m16295c() {
        if (this.f44220e != null) {
            return;
        }
        C19653m c19653m = new C19653m(this, "downloads");
        c19653m.f63409w.icon = R.drawable.notifications_download;
        c19653m.m26229e(BitmapFactory.decodeResource(getResources(), R.mipmap.ic_launcher));
        c19653m.m26228d(2, false);
        c19653m.f63402p = true;
        c19653m.f63405s = 1;
        c19653m.f63404r = getBaseContext().getColor(R.color.color_primary);
        this.f44220e = c19653m;
    }

    /* JADX INFO: renamed from: d */
    public final void m16296d(EnumC12356f enumC12356f) {
        String strM25686a;
        Objects.toString(enumC12356f);
        if (this.f44222g) {
            return;
        }
        if (this.f44220e == null) {
            m16295c();
        }
        int i10 = C12353c.f44232b[enumC12356f.ordinal()];
        if (i10 == 1) {
            C19653m c19653m = this.f44220e;
            String string = getResources().getString(R.string.download_notification_title);
            c19653m.getClass();
            c19653m.f63391e = C19653m.m26225b(string);
            this.f44220e.m26227c(getResources().getString(R.string.download_notification_desc_start));
            this.f44220e.f63393g = null;
        } else if (i10 == 2) {
            C19653m c19653m2 = this.f44220e;
            String string2 = getResources().getString(R.string.download_notification_title);
            c19653m2.getClass();
            c19653m2.f63391e = C19653m.m26225b(string2);
            this.f44220e.m26227c(getResources().getString(R.string.download_notification_desc_paused));
            m16293a();
        } else if (i10 == 3) {
            int iM29413b = this.f44216a.m29413b();
            C19653m c19653m3 = this.f44220e;
            String string3 = getResources().getString(R.string.download_notification_title);
            c19653m3.getClass();
            c19653m3.f63391e = C19653m.m26225b(string3);
            this.f44220e.m26227c(getResources().getQuantityString(R.plurals.download_notification_desc_progress, iM29413b, Integer.valueOf(iM29413b)));
            if (this.f44225k == null) {
                Intent intent = new Intent("CancelAllDownloads", null, this, NotificationBroadcastReceiver.class);
                intent.putExtra("NOTIFICATION_ID", 100);
                C15564i c15564i = C15564i.f52666a;
                C19650j c19650j = new C19650j(R.mipmap.ic_launcher, PendingIntent.getBroadcast(this, 100, intent, 201326592), getString(R.string.download_notification_cancel_all_downloads));
                this.f44225k = c19650j;
                this.f44220e.f63388b.add(c19650j);
            }
            m16293a();
        } else if (i10 == 4) {
            C19653m c19653m4 = this.f44220e;
            String string4 = getResources().getString(R.string.download_out_of_storage_title);
            c19653m4.getClass();
            c19653m4.f63391e = C19653m.m26225b(string4);
            try {
                strM25686a = C19383J.m25686a();
            } catch (Exception unused) {
                strM25686a = "";
            }
            this.f44220e.m26227c(strM25686a.equals(getResources().getStringArray(R.array.download_locations_values)[1]) ? getString(R.string.download_out_of_storage_message_sd_card) : getString(R.string.download_out_of_storage_message_device));
            m16293a();
        }
        this.f44219d.notify(12, this.f44220e.m26226a());
    }

    /* JADX INFO: renamed from: e */
    public final void m16297e() {
        Notification notificationM26226a;
        AtomicBoolean atomicBoolean = this.f44228y;
        atomicBoolean.get();
        Objects.toString(this.f44220e);
        try {
            if (this.f44220e == null) {
                m16295c();
            }
            notificationM26226a = this.f44220e.m26226a();
        } catch (Exception unused) {
            C19653m c19653m = new C19653m(this, "downloads");
            c19653m.f63409w.icon = R.drawable.notifications_download;
            notificationM26226a = c19653m.m26226a();
        }
        try {
            if (Build.VERSION.SDK_INT >= 34) {
                startForeground(12, notificationM26226a, 1);
            } else {
                startForeground(12, notificationM26226a, 1);
            }
            atomicBoolean.set(true);
            NotificationManager notificationManager = this.f44219d;
            if (notificationManager != null) {
                notificationManager.notify(12, notificationM26226a);
            }
        } catch (IllegalStateException unused2) {
            atomicBoolean.set(false);
            m16298f();
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m16298f() {
        C12355e c12355e = this.f44214H;
        if (this.f44222g) {
            return;
        }
        this.f44222g = true;
        try {
            C12357a.m16324t();
        } catch (Exception unused) {
        } finally {
            if (c12355e.f44234a) {
                m16299g();
            }
            C23304e.m29607a().m29611e();
            stopSelf();
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m16299g() {
        C12355e c12355e = this.f44214H;
        try {
            if (c12355e.f44234a) {
                getApplicationContext().unregisterReceiver(c12355e);
            }
        } catch (Exception unused) {
        }
    }

    @Override // p881t8.InterfaceC23302c
    public final String getIdForDownloadProgress() {
        return null;
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return new BinderC12354d(new WeakReference(this));
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        this.f44219d = (NotificationManager) getSystemService("notification");
        NotificationChannel notificationChannel = new NotificationChannel("downloads", getString(R.string.download_notification_channel_name), 2);
        notificationChannel.enableVibration(false);
        notificationChannel.enableLights(false);
        this.f44219d.createNotificationChannel(notificationChannel);
        m16297e();
        if (!this.f44221f) {
            this.f44221f = true;
            m16296d(EnumC12356f.START_DOWNLOAD);
        }
        AbstractC25927m.m32287g(0).m32294i(C7482a.f25399c).m32295j(new C1521c(), C1434a.f4452e);
        this.f44226l = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler(this.f44227x);
        this.f44217b = new C23119a();
        C23432c c23432c = new C23432c();
        C23433d c23433d = new C23433d(new C25334b(this, this.f44217b));
        synchronized (c23432c) {
            c23432c.f78249a.put(c23433d.f78248a, c23433d);
            Unit unit = Unit.f64582a;
        }
        C20390b.m26863b().m26871j(0, this, false);
        C23125g c23125g = new C23125g();
        this.f44216a = c23125g;
        C1034e c1034e = new C1034e(this, c23125g, new C1581b(), new C13012j(9), new C1345b(), this.f44217b, c23432c);
        this.f44218c = c1034e;
        C23125g c23125g2 = this.f44216a;
        c23125g2.f77215l = c1034e;
        c23125g2.m29418g(this);
        if (C10503a.m15114d0() == null || !((C10503a) C10503a.m15114d0()).isReady()) {
            m16298f();
        }
    }

    @Override // android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        if (this.f44219d != null) {
            stopForeground(1);
            this.f44228y.set(false);
            this.f44219d.cancel(12);
        }
        Thread.setDefaultUncaughtExceptionHandler(this.f44226l);
        if (C20390b.m26863b().m26866e(this)) {
            C20390b c20390bM26863b = C20390b.m26863b();
            synchronized (c20390bM26863b.f66131c) {
                DownloadServiceProgressAvailableEvent.class.cast(c20390bM26863b.f66131c.remove(DownloadServiceProgressAvailableEvent.class));
            }
            C20390b.m26863b().m26873l(this);
        }
        C23125g c23125g = this.f44216a;
        if (c23125g != null) {
            C1199a c1199a = c23125g.f77211h;
            if (c1199a != null) {
                c1199a.clear();
                c23125g.f77211h = null;
            }
            C1199a c1199a2 = c23125g.f77213j;
            if (c1199a2 != null) {
                c1199a2.clear();
                c23125g.f77213j = null;
            }
            c23125g.f77210g.dispose();
            c23125g.f77210g = null;
        }
    }

    @Override // p881t8.InterfaceC23302c
    public final void onDownloadStateChanged(C23301b c23301b, EnumC23303d enumC23303d) throws Throwable {
        if (c23301b != null) {
            if (enumC23303d != EnumC23303d.SERVICE_OUT_OF_STORAGE || this.f44224j) {
                return;
            }
            this.f44224j = true;
            C20390b.m26863b().m26867f(new OutOfStorageEvent());
            C12357a.m16305a();
            return;
        }
        int i10 = C12353c.f44231a[enumC23303d.ordinal()];
        if (i10 != 1 && i10 != 2) {
            if (i10 != 3) {
                return;
            }
            m16296d(EnumC12356f.PROGRESS_DOWNLOAD);
        } else {
            C19383J c19383j = C19383J.f62054a;
            C7858c c7858c = C4087Y.f13770a;
            C4101g.m6222d(ExecutorC7857b.f26834b, new C19381I(2, null));
            m16298f();
        }
    }

    public void onEvent(LogoutEvent logoutEvent) {
        m16294b();
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i10, int i11) {
        if (intent != null) {
            intent.getAction();
        }
        m16297e();
        return 1;
    }

    @Override // android.app.Service
    public final void onTaskRemoved(Intent intent) {
        super.onTaskRemoved(intent);
        C1034e c1034e = this.f44218c;
        if (c1034e != null) {
            c1034e.m1749h();
        }
        m16298f();
    }

    public final void onTimeout(int i10, int i11) {
        if (Build.VERSION.SDK_INT >= 35) {
            try {
                stopForeground(1);
                NotificationManager notificationManager = this.f44219d;
                if (notificationManager != null) {
                    notificationManager.cancel(12);
                }
                C1034e c1034e = this.f44218c;
                if (c1034e != null) {
                    c1034e.m1749h();
                }
            } finally {
                m16298f();
            }
        }
    }

    @Override // p881t8.InterfaceC23302c
    public final boolean shouldReceiveDownloadProgress() {
        return false;
    }

    @Override // p881t8.InterfaceC23302c
    public final void onDownloadProgressChanged(float f10) {
    }
}
