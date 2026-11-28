package Sb;

import K.C1525b0;
import Nj.C1699g;
import Qj.InterfaceC1832g;
import Qj.InterfaceC1833h;
import Uj.C2505d;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.apple.android.music.common.event.AddDownloadStateButtonDownloadEvent;
import com.apple.android.music.common.event.AddDownloadStateButtonDownloadedEvent;
import com.apple.android.music.common.event.AddDownloadStateButtonDownloadingEvent;
import com.apple.android.music.common.event.AddDownloadStateButtonLoadingEvent;
import com.apple.android.music.download.events.DownloadServiceProgressAvailableEvent;
import com.apple.android.music.mediaapi.models.Album;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Movie;
import com.apple.android.music.mediaapi.models.MusicVideo;
import com.apple.android.music.mediaapi.models.Playlist;
import com.apple.android.music.mediaapi.models.Song;
import com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd;
import com.apple.android.music.model.AlbumCollectionItem;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.model.BasePlaybackItem;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.PlaylistCollectionItem;
import com.apple.android.music.playback.BR;
import java.io.Serializable;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p506z0.C7012z0;

/* JADX INFO: renamed from: Sb.i5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2214i5 {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final Set<p398t8.d> f20215o = p042bi.n.q0(new p398t8.d[]{p398t8.d.SERVICE_CANCEL_ALL, p398t8.d.SERVICE_COMPLETE_ALL, p398t8.d.SERVICE_OUT_OF_STORAGE, p398t8.d.SERVICE_PAUSED});

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p506z0.A0 f20216a = new p506z0.A0(100);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C7012z0 f20217b = new C7012z0(-1.0f);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p506z0.C0 f20218c = C4.f.h(Boolean.FALSE);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p506z0.C0 f20219d = C4.f.h(0L);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p506z0.C0 f20220e = C4.f.h(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public C2235l5 f20221f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile boolean f20222g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile long f20223h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public C2505d f20224i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Nj.J0 f20225j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Nj.J0 f20226k;
    public Nj.J0 l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Handler f20227m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f20228n;

    /* JADX INFO: renamed from: Sb.i5$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f20229a;

        static {
            int[] iArr = new int[p398t8.d.values().length];
            try {
                iArr[p398t8.d.CANCEL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[p398t8.d.COMPLETE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[p398t8.d.START.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[p398t8.d.IDLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[p398t8.d.REQUEST_RECEIVED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[p398t8.d.ERROR.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[p398t8.d.SERVICE_PAUSED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[p398t8.d.SERVICE_COMPLETE_ALL.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[p398t8.d.SERVICE_CANCEL_ALL.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[p398t8.d.SERVICE_OUT_OF_STORAGE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            f20229a = iArr;
        }
    }

    /* JADX INFO: renamed from: Sb.i5$b */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.ui.component.TrackActionButtonStateHolder$refreshEntityAndUpdateState$1", f = "TrackActionButtonStateHolder.kt", l = {BR.skipTopPadding, BR.sortOrdering}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f20230a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ MediaApiQueryCmd f20231b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f20232c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ MediaEntity f20233d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ C2214i5 f20234e;

        /* JADX INFO: renamed from: Sb.i5$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a implements InterfaceC1832g<MediaApiResponse> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ InterfaceC1832g f20235a;

            /* JADX INFO: renamed from: Sb.i5$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            public static final class C0202a<T> implements InterfaceC1833h {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ InterfaceC1833h f20236a;

                /* JADX INFO: renamed from: Sb.i5$b$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: MusicApp */
                @p150gi.e(c = "com.apple.android.music.ui.component.TrackActionButtonStateHolder$refreshEntityAndUpdateState$1$invokeSuspend$$inlined$filter$1$2", f = "TrackActionButtonStateHolder.kt", l = {50}, m = "emit")
                public static final class C0203a extends p150gi.c {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public /* synthetic */ Object f20237a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public int f20238b;

                    public C0203a(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // p150gi.a
                    public final Object invokeSuspend(Object obj) {
                        this.f20237a = obj;
                        this.f20238b |= Integer.MIN_VALUE;
                        return C0202a.this.emit(null, this);
                    }
                }

                public C0202a(InterfaceC1833h interfaceC1833h) {
                    this.f20236a = interfaceC1833h;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // Qj.InterfaceC1833h
                public final Object emit(Object obj, Continuation continuation) {
                    C0203a c0203a;
                    MediaEntity[] data;
                    if (continuation instanceof C0203a) {
                        c0203a = (C0203a) continuation;
                        int i10 = c0203a.f20238b;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            c0203a.f20238b = i10 - Integer.MIN_VALUE;
                        } else {
                            c0203a = new C0203a(continuation);
                        }
                    } else {
                        c0203a = new C0203a(continuation);
                    }
                    Object obj2 = c0203a.f20237a;
                    p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                    int i11 = c0203a.f20238b;
                    if (i11 == 0) {
                        p020ai.r.b(obj2);
                        MediaApiResponse mediaApiResponse = (MediaApiResponse) obj;
                        if (mediaApiResponse != null && (data = mediaApiResponse.getData()) != null) {
                            if (!(data.length == 0)) {
                                c0203a.f20238b = 1;
                                if (this.f20236a.emit(obj, c0203a) == aVar) {
                                    return aVar;
                                }
                            }
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p020ai.r.b(obj2);
                    }
                    return Unit.f62964a;
                }
            }

            public a(InterfaceC1832g interfaceC1832g) {
                this.f20235a = interfaceC1832g;
            }

            @Override // Qj.InterfaceC1832g
            public final Object collect(InterfaceC1833h<? super MediaApiResponse> interfaceC1833h, Continuation continuation) {
                Object objCollect = this.f20235a.collect(new C0202a(interfaceC1833h), continuation);
                return objCollect == p129fi.a.COROUTINE_SUSPENDED ? objCollect : Unit.f62964a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(MediaApiQueryCmd mediaApiQueryCmd, String str, MediaEntity mediaEntity, C2214i5 c2214i5, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f20231b = mediaApiQueryCmd;
            this.f20232c = str;
            this.f20233d = mediaEntity;
            this.f20234e = c2214i5;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f20231b, this.f20232c, this.f20233d, this.f20234e, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x0041, code lost:
        
            if (r7 == r0) goto L16;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                Method dump skipped, instruction units count: 283
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: Sb.C2214i5.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: Sb.i5$c */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.ui.component.TrackActionButtonStateHolder$syncLibraryStateFromMediaLibrary$1", f = "TrackActionButtonStateHolder.kt", l = {498, 503}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f20240a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f20241b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f20242c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f20243d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public C2214i5 f20244e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public String f20245f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public MediaEntity f20246g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f20247h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ boolean f20248j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final /* synthetic */ String f20249k;
        public final /* synthetic */ C2214i5 l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(boolean z10, String str, C2214i5 c2214i5, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f20248j = z10;
            this.f20249k = str;
            this.l = c2214i5;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f20248j, this.f20249k, this.l, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((c) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code duplicated, block: B:21:0x0050 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:22:0x0052 A[Catch: Exception -> 0x00cb, CancellationException -> 0x00ce, TryCatch #2 {CancellationException -> 0x00ce, Exception -> 0x00cb, blocks: (B:7:0x0018, B:40:0x00a4, B:42:0x00a8, B:44:0x00b2, B:46:0x00c3, B:47:0x00c6, B:22:0x0052, B:29:0x0075, B:31:0x007d, B:33:0x0080, B:35:0x008a, B:37:0x008d, B:12:0x0035, B:15:0x003c, B:19:0x0043), top: B:55:0x0006 }] */
        /* JADX WARN: Code duplicated, block: B:24:0x006c  */
        /* JADX WARN: Code duplicated, block: B:25:0x006d  */
        /* JADX WARN: Code duplicated, block: B:28:0x0073  */
        /* JADX WARN: Code duplicated, block: B:31:0x007d A[Catch: Exception -> 0x00cb, CancellationException -> 0x00ce, TryCatch #2 {CancellationException -> 0x00ce, Exception -> 0x00cb, blocks: (B:7:0x0018, B:40:0x00a4, B:42:0x00a8, B:44:0x00b2, B:46:0x00c3, B:47:0x00c6, B:22:0x0052, B:29:0x0075, B:31:0x007d, B:33:0x0080, B:35:0x008a, B:37:0x008d, B:12:0x0035, B:15:0x003c, B:19:0x0043), top: B:55:0x0006 }] */
        /* JADX WARN: Code duplicated, block: B:33:0x0080 A[Catch: Exception -> 0x00cb, CancellationException -> 0x00ce, TryCatch #2 {CancellationException -> 0x00ce, Exception -> 0x00cb, blocks: (B:7:0x0018, B:40:0x00a4, B:42:0x00a8, B:44:0x00b2, B:46:0x00c3, B:47:0x00c6, B:22:0x0052, B:29:0x0075, B:31:0x007d, B:33:0x0080, B:35:0x008a, B:37:0x008d, B:12:0x0035, B:15:0x003c, B:19:0x0043), top: B:55:0x0006 }] */
        /* JADX WARN: Code duplicated, block: B:35:0x008a A[Catch: Exception -> 0x00cb, CancellationException -> 0x00ce, TryCatch #2 {CancellationException -> 0x00ce, Exception -> 0x00cb, blocks: (B:7:0x0018, B:40:0x00a4, B:42:0x00a8, B:44:0x00b2, B:46:0x00c3, B:47:0x00c6, B:22:0x0052, B:29:0x0075, B:31:0x007d, B:33:0x0080, B:35:0x008a, B:37:0x008d, B:12:0x0035, B:15:0x003c, B:19:0x0043), top: B:55:0x0006 }] */
        /* JADX WARN: Code duplicated, block: B:37:0x008d A[Catch: Exception -> 0x00cb, CancellationException -> 0x00ce, TryCatch #2 {CancellationException -> 0x00ce, Exception -> 0x00cb, blocks: (B:7:0x0018, B:40:0x00a4, B:42:0x00a8, B:44:0x00b2, B:46:0x00c3, B:47:0x00c6, B:22:0x0052, B:29:0x0075, B:31:0x007d, B:33:0x0080, B:35:0x008a, B:37:0x008d, B:12:0x0035, B:15:0x003c, B:19:0x0043), top: B:55:0x0006 }] */
        /* JADX WARN: Code restructure failed: missing block: B:38:0x00a1, code lost:
        
            if (r15 == r0) goto L39;
         */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x00a1 -> B:8:0x001b). Please report as a decompilation issue!!! */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r15) {
            /*
                Method dump skipped, instruction units count: 208
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: Sb.C2214i5.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0028 A[PHI: r3
      0x0028: PHI (r3v16 com.apple.android.music.mediaapi.models.internals.LibraryAttributes) = 
      (r3v8 com.apple.android.music.mediaapi.models.internals.LibraryAttributes)
      (r3v20 com.apple.android.music.mediaapi.models.internals.LibraryAttributes)
     binds: [B:22:0x0037, B:8:0x0015] A[DONT_GENERATE, DONT_INLINE]] */
    public static final void a(C2214i5 c2214i5, MediaEntity mediaEntity, CollectionItemView collectionItemView) {
        LibraryAttributes libraryAttributes;
        c2214i5.getClass();
        LibraryAttributes libraryAttributes2 = mediaEntity.getLibraryAttributes();
        boolean z10 = mediaEntity instanceof Album;
        LibraryAttributes itemLibraryAttributes = null;
        if (z10) {
            libraryAttributes = libraryAttributes2 instanceof AlbumLibraryAttributes ? (AlbumLibraryAttributes) libraryAttributes2 : null;
            if (libraryAttributes == null) {
                AlbumCollectionItem albumCollectionItem = collectionItemView instanceof AlbumCollectionItem ? (AlbumCollectionItem) collectionItemView : null;
                if (albumCollectionItem != null) {
                    itemLibraryAttributes = new AlbumLibraryAttributes(albumCollectionItem);
                }
            } else {
                itemLibraryAttributes = libraryAttributes;
            }
        } else if (mediaEntity instanceof Playlist) {
            libraryAttributes = libraryAttributes2 instanceof PlaylistLibraryAttributes ? (PlaylistLibraryAttributes) libraryAttributes2 : null;
            if (libraryAttributes == null) {
                PlaylistCollectionItem playlistCollectionItem = collectionItemView instanceof PlaylistCollectionItem ? (PlaylistCollectionItem) collectionItemView : null;
                if (playlistCollectionItem != null) {
                    itemLibraryAttributes = new PlaylistLibraryAttributes(playlistCollectionItem);
                }
            } else {
                itemLibraryAttributes = libraryAttributes;
            }
        } else if (libraryAttributes2 == null) {
            BasePlaybackItem basePlaybackItem = collectionItemView instanceof BasePlaybackItem ? (BasePlaybackItem) collectionItemView : null;
            if (basePlaybackItem != null) {
                itemLibraryAttributes = new ItemLibraryAttributes(basePlaybackItem);
            }
        } else {
            itemLibraryAttributes = libraryAttributes2;
        }
        if (itemLibraryAttributes != null) {
            libraryAttributes2 = itemLibraryAttributes;
        } else if (libraryAttributes2 == null) {
            libraryAttributes2 = new LibraryAttributes(collectionItemView.getPersistentId());
        }
        if (z10 && !(libraryAttributes2 instanceof AlbumLibraryAttributes)) {
            mediaEntity.getId();
            return;
        }
        libraryAttributes2.setPersistentId(collectionItemView.getPersistentId());
        libraryAttributes2.setInMyLibrary(true);
        libraryAttributes2.setDownloaded(collectionItemView.isDownloaded());
        if ((libraryAttributes2 instanceof AlbumLibraryAttributes) && (collectionItemView instanceof AlbumCollectionItem)) {
            AlbumLibraryAttributes albumLibraryAttributes = (AlbumLibraryAttributes) libraryAttributes2;
            AlbumCollectionItem albumCollectionItem2 = (AlbumCollectionItem) collectionItemView;
            albumLibraryAttributes.setLibraryItemCount(albumCollectionItem2.getItemCount());
            albumLibraryAttributes.setDownloadedItemCount(albumCollectionItem2.getDownloadedItemCount());
        }
        mediaEntity.setLibraryAttributes(libraryAttributes2);
        c2214i5.f20219d.setValue(Long.valueOf(collectionItemView.getPersistentId()));
        c2214i5.f20223h = collectionItemView.getPersistentId();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object b(C2214i5 c2214i5, MediaEntity mediaEntity, p150gi.c cVar) {
        C2249n5 c2249n5;
        BaseContentItem baseContentItem;
        Object objI;
        if (cVar instanceof C2249n5) {
            c2249n5 = (C2249n5) cVar;
            int i10 = c2249n5.f20346f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c2249n5.f20346f = i10 - Integer.MIN_VALUE;
            } else {
                c2249n5 = new C2249n5(c2214i5, cVar);
            }
        } else {
            c2249n5 = new C2249n5(c2214i5, cVar);
        }
        Object obj = c2249n5.f20344d;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = c2249n5.f20346f;
        if (i11 == 0) {
            p020ai.r.b(obj);
            CollectionItemView collectionItemView = mediaEntity.toCollectionItemView(new Bundle(), false);
            baseContentItem = collectionItemView instanceof BaseContentItem ? (BaseContentItem) collectionItemView : null;
            if (baseContentItem == null) {
                mediaEntity.getId();
                return null;
            }
            c2249n5.f20341a = c2214i5;
            c2249n5.f20342b = mediaEntity;
            c2249n5.f20343c = baseContentItem;
            c2249n5.f20346f = 1;
            objI = c2214i5.i(baseContentItem, 0L, c2249n5);
            if (objI != aVar) {
            }
        }
        if (i11 != 1) {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
            return obj;
        }
        BaseContentItem baseContentItem2 = c2249n5.f20343c;
        mediaEntity = c2249n5.f20342b;
        C2214i5 c2214i6 = c2249n5.f20341a;
        p020ai.r.b(obj);
        baseContentItem = baseContentItem2;
        c2214i5 = c2214i6;
        objI = obj;
        CollectionItemView collectionItemView2 = (CollectionItemView) objI;
        if (collectionItemView2 != null) {
            return collectionItemView2;
        }
        Long persistentId = mediaEntity.getPersistentId();
        long jLongValue = persistentId != null ? persistentId.longValue() : 0L;
        if (jLongValue == 0) {
            return null;
        }
        c2249n5.f20341a = null;
        c2249n5.f20342b = null;
        c2249n5.f20343c = null;
        c2249n5.f20346f = 2;
        Serializable serializableI = c2214i5.i(baseContentItem, jLongValue, c2249n5);
        return serializableI == aVar ? aVar : serializableI;
    }

    public static final void c(C2214i5 c2214i5, p308oi.a aVar) {
        c2214i5.getClass();
        if (kotlin.jvm.internal.l.c(Looper.myLooper(), Looper.getMainLooper())) {
            aVar.invoke();
            return;
        }
        Handler handler = c2214i5.f20227m;
        if (handler != null) {
            handler.post(new RunnableC2207h5(aVar, 0));
        }
    }

    public static String e(MediaEntity mediaEntity) {
        String id2 = mediaEntity.getId();
        if (id2 != null) {
            if (id2.length() <= 0) {
                id2 = null;
            }
            if (id2 != null) {
                return id2;
            }
        }
        return mediaEntity.getId();
    }

    public final void d(MediaEntity mediaEntity) {
        Integer trackCount;
        int i10 = 3;
        if (!(mediaEntity instanceof Album)) {
            if (!(mediaEntity instanceof Playlist)) {
                if ((mediaEntity instanceof MusicVideo) && this.f20228n) {
                    o(mediaEntity);
                    return;
                } else if ((mediaEntity instanceof Movie) && this.f20228n) {
                    o(mediaEntity);
                    return;
                } else {
                    com.apple.android.music.download.controller.a.f43025a.getClass();
                    l(com.apple.android.music.download.controller.a.i(mediaEntity), false);
                    return;
                }
            }
            Playlist playlist = (Playlist) mediaEntity;
            com.apple.android.music.download.controller.a.f43025a.getClass();
            boolean zO = com.apple.android.music.download.controller.a.o(playlist);
            LibraryAttributes libraryAttributes = playlist.getLibraryAttributes();
            boolean z10 = libraryAttributes != null && libraryAttributes.getActionButtonState() == 2;
            LibraryAttributes libraryAttributes2 = playlist.getLibraryAttributes();
            boolean z11 = libraryAttributes2 != null && libraryAttributes2.getInMyLibrary();
            LibraryAttributes libraryAttributes3 = playlist.getLibraryAttributes();
            boolean z12 = libraryAttributes3 != null && libraryAttributes3.getActionButtonState() == 4;
            if (!zO) {
                if (z10) {
                    i10 = 2;
                } else if (z11) {
                    i10 = 1;
                } else {
                    i10 = z12 ? 4 : 0;
                }
            }
            l(i10, false);
            return;
        }
        Album album = (Album) mediaEntity;
        LibraryAttributes libraryAttributes4 = album.getLibraryAttributes();
        AlbumLibraryAttributes albumLibraryAttributes = libraryAttributes4 instanceof AlbumLibraryAttributes ? (AlbumLibraryAttributes) libraryAttributes4 : null;
        int libraryItemCount = albumLibraryAttributes != null ? albumLibraryAttributes.getLibraryItemCount() : 0;
        int downloadedItemCount = albumLibraryAttributes != null ? albumLibraryAttributes.getDownloadedItemCount() : 0;
        Attributes attributes = album.getAttributes();
        int iIntValue = (attributes == null || (trackCount = attributes.getTrackCount()) == null) ? 0 : trackCount.intValue();
        LibraryAttributes libraryAttributes5 = album.getLibraryAttributes();
        boolean isDownloaded = libraryAttributes5 != null ? libraryAttributes5.getIsDownloaded() : false;
        LibraryAttributes libraryAttributes6 = album.getLibraryAttributes();
        boolean z13 = libraryAttributes6 != null && libraryAttributes6.getActionButtonState() == 2;
        LibraryAttributes libraryAttributes7 = album.getLibraryAttributes();
        boolean z14 = libraryAttributes7 != null && libraryAttributes7.getActionButtonState() == 4;
        boolean z15 = isDownloaded || (libraryItemCount > 0 && downloadedItemCount > 0 && libraryItemCount == downloadedItemCount && libraryItemCount < iIntValue);
        boolean z16 = isDownloaded || (downloadedItemCount > 0 && downloadedItemCount == iIntValue && libraryItemCount == iIntValue);
        com.apple.android.music.download.controller.a.f43025a.getClass();
        boolean zJ = com.apple.android.music.download.controller.a.j(album, 0);
        boolean z17 = libraryItemCount > 0 && iIntValue > 0 && libraryItemCount < iIntValue;
        boolean z18 = libraryItemCount > 0 && iIntValue > 0 && libraryItemCount == iIntValue;
        LibraryAttributes libraryAttributes8 = album.getLibraryAttributes();
        boolean z19 = libraryAttributes8 != null && libraryAttributes8.getInMyLibrary();
        if (!z16 && !z15 && !zJ) {
            if (z13) {
                i10 = 2;
            } else if (z17 || z18 || z19) {
                i10 = 1;
            } else {
                i10 = z14 ? 4 : 0;
            }
        }
        l(i10, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final MediaEntity f() {
        return (MediaEntity) this.f20220e.getValue();
    }

    public final boolean g(E9.b bVar) {
        MediaEntity mediaEntityF = f();
        if (mediaEntityF == null) {
            return false;
        }
        Long collectionPersistentId = mediaEntityF.getCollectionPersistentId();
        if (collectionPersistentId == null || collectionPersistentId.longValue() != 0) {
            long j10 = bVar.f3288b;
            if (collectionPersistentId != null && j10 == collectionPersistentId.longValue()) {
                return true;
            }
        }
        return false;
    }

    public final boolean h(E9.b bVar) {
        Long persistentId;
        MediaEntity mediaEntityF = f();
        if (mediaEntityF == null) {
            return false;
        }
        long j10 = bVar.f3288b;
        if (j10 != 0 && (persistentId = mediaEntityF.getPersistentId()) != null && j10 == persistentId.longValue()) {
            return true;
        }
        String str = bVar.f3287a;
        if (str == null) {
            return false;
        }
        if (!str.equals(mediaEntityF.getId()) && !str.equals(mediaEntityF.getId())) {
            LibraryAttributes libraryAttributes = mediaEntityF.getLibraryAttributes();
            if (!str.equals(libraryAttributes != null ? libraryAttributes.getCloudId() : null)) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Serializable i(BaseContentItem baseContentItem, long j10, p150gi.c cVar) {
        C2242m5 c2242m5;
        if (cVar instanceof C2242m5) {
            c2242m5 = (C2242m5) cVar;
            int i10 = c2242m5.f20322c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c2242m5.f20322c = i10 - Integer.MIN_VALUE;
            } else {
                c2242m5 = new C2242m5(this, cVar);
            }
        } else {
            c2242m5 = new C2242m5(this, cVar);
        }
        Object objC = c2242m5.f20320a;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = c2242m5.f20322c;
        if (i11 == 0) {
            p020ai.r.b(objC);
            baseContentItem.setPersistentId(j10);
            p522zh.m<com.apple.android.mediaservices.utils.b<CollectionItemView>> mVarX = F9.o.x(baseContentItem);
            C1525b0 c1525b0 = new C1525b0(baseContentItem, j10);
            c2242m5.f20322c = 1;
            objC = p515z9.j.c(mVarX, c1525b0, c2242m5);
            if (objC == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(objC);
        }
        com.apple.android.mediaservices.utils.b bVar = (com.apple.android.mediaservices.utils.b) objC;
        if (bVar != null) {
            if (bVar.b()) {
                bVar = null;
            }
            if (bVar != null) {
                return (CollectionItemView) bVar.a();
            }
        }
        return null;
    }

    public final void j() {
        C2505d c2505d;
        String strE;
        MediaEntity movie;
        MediaEntity mediaEntityF = f();
        if (mediaEntityF == null || (c2505d = this.f20224i) == null || (strE = e(mediaEntityF)) == null) {
            return;
        }
        if (mediaEntityF instanceof Album) {
            movie = new Album(strE);
        } else if (mediaEntityF instanceof Playlist) {
            movie = new Playlist(strE);
        } else if (mediaEntityF instanceof MusicVideo) {
            movie = new MusicVideo(strE);
        } else {
            movie = mediaEntityF instanceof Movie ? new Movie(strE) : new Song(strE);
        }
        MediaApiQueryCmd mediaApiQueryCmdBuild = new MediaApiQueryCmd.Builder().forEntity(movie).withSources(p042bi.n.q0(new Integer[]{1, 2})).withMergeStrategy(p042bi.n.q0(new Integer[]{1, 2})).build();
        Nj.J0 j10 = this.f20226k;
        if (j10 != null) {
            j10.a(null);
        }
        this.f20226k = C1699g.c(c2505d, null, null, new b(mediaApiQueryCmdBuild, strE, mediaEntityF, this, null), 3);
    }

    public final void k() {
        MediaEntity mediaEntityF = f();
        if (mediaEntityF == null) {
            return;
        }
        m(-1.0f);
        Attributes attributes = mediaEntityF.getAttributes();
        if (attributes != null) {
            attributes.setDownloadProgress(Float.valueOf(-1.0f));
        }
        d(mediaEntityF);
    }

    public final void l(int i10, boolean z10) {
        this.f20218c.setValue(Boolean.valueOf(z10 || i10 == 6));
        this.f20216a.f(i10);
    }

    public final void m(float f10) {
        this.f20217b.o(f10);
    }

    public final void n(boolean z10) {
        C2505d c2505d;
        MediaEntity mediaEntityF = f();
        if (mediaEntityF == null || (c2505d = this.f20224i) == null) {
            return;
        }
        String strE = e(mediaEntityF);
        Nj.J0 j10 = this.l;
        if (j10 != null) {
            j10.a(null);
        }
        this.l = C1699g.c(c2505d, null, null, new c(z10, strE, this, null), 3);
    }

    public final void o(MediaEntity mediaEntity) {
        LibraryAttributes libraryAttributes = mediaEntity.getLibraryAttributes();
        int i10 = 2;
        boolean z10 = libraryAttributes != null && libraryAttributes.getActionButtonState() == 2;
        boolean z11 = libraryAttributes != null && libraryAttributes.getActionButtonState() == 4;
        if (libraryAttributes != null && libraryAttributes.getIsDownloaded()) {
            i10 = 3;
        } else if (!z10) {
            if (libraryAttributes == null || !libraryAttributes.getInMyLibrary()) {
                i10 = z11 ? 4 : 0;
            } else {
                i10 = 1;
            }
        }
        l(i10, false);
    }

    public final void onEventMainThread(AddDownloadStateButtonLoadingEvent e10) {
        kotlin.jvm.internal.l.g(e10, "e");
        if (h(e10)) {
            l(4, false);
        }
    }

    public final void onEventMainThread(AddDownloadStateButtonDownloadedEvent e10) {
        Attributes attributes;
        kotlin.jvm.internal.l.g(e10, "e");
        if (h(e10)) {
            MediaEntity mediaEntityF = f();
            if (mediaEntityF != null && (attributes = mediaEntityF.getAttributes()) != null) {
                attributes.setDownloadProgress(Float.valueOf(-1.0f));
            }
            m(-1.0f);
            l(3, false);
        }
    }

    public final void onEventMainThread(AddDownloadStateButtonDownloadEvent e10) {
        kotlin.jvm.internal.l.g(e10, "e");
        if (h(e10)) {
            l(1, false);
        }
    }

    public final void onEventMainThread(AddDownloadStateButtonDownloadingEvent e10) {
        kotlin.jvm.internal.l.g(e10, "e");
        if (h(e10)) {
            l(2, false);
        }
    }

    public final void onEventMainThread(DownloadServiceProgressAvailableEvent e10) throws Throwable {
        MediaEntity mediaEntityF;
        kotlin.jvm.internal.l.g(e10, "e");
        Dh.b<p398t8.c, Boolean> bVarA = e10.a();
        if (bVarA == null || (mediaEntityF = f()) == null) {
            return;
        }
        try {
            C2235l5 c2235l5 = this.f20221f;
            if (c2235l5 == null) {
                c2235l5 = new C2235l5(this);
                this.f20221f = c2235l5;
            }
            com.apple.android.music.download.controller.a.f43025a.getClass();
            Long persistentId = mediaEntityF.getPersistentId();
            bVarA.a(Boolean.valueOf(persistentId == null || persistentId.longValue() != 0), c2235l5);
        } catch (Exception e11) {
            e11.getMessage();
        }
    }
}
