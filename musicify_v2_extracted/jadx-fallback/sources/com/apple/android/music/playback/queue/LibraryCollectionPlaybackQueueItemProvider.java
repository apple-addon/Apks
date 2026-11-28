package com.apple.android.music.playback.queue;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class LibraryCollectionPlaybackQueueItemProvider extends com.apple.android.music.playback.queue.BaseLibraryPlaybackQueueItemProvider {
    public static final android.os.Parcelable.Creator<com.apple.android.music.playback.queue.LibraryCollectionPlaybackQueueItemProvider> CREATOR = null;
    private static final java.lang.String TAG = "LibColPlaybackQueue";
    private static final long serialVersionUID = 2;
    private final java.util.Map<java.lang.Long, java.lang.String> cloudAlbumIdsByAlbumPid;
    private volatile Ah.b cloudAlbumIdsDisposable;
    private Ah.b entityChangesDisposable;
    private java.util.List<M6.d> filterByEntities;
    private int filterContentType;
    private boolean filterFavoriteItems;
    private long filterId;
    private boolean filterOfflineContent;
    private int filterSubType;
    private volatile Ah.b prefetchCloudAlbumIdsDisposable;
    private volatile com.apple.android.medialibrary.results.l queryResults;


    /* JADX INFO: compiled from: MusicApp */
    public static final class Builder {
        private java.util.List<M6.d> filterByEntities;
        private final int filterContentType;
        private boolean filterFavoriteItems;
        private final long filterId;
        private boolean filterOfflineContent;
        private int filterSubType;
        java.lang.String playActivityFeatureName;
        int shuffleMode;
        int startItemIndex;

        public Builder(int r3, long r4) {
                r2 = this;
                r2.<init>()
                r0 = 0
                r2.filterSubType = r0
                r2.filterOfflineContent = r0
                r1 = -1
                r2.startItemIndex = r1
                r2.shuffleMode = r0
                r2.filterFavoriteItems = r0
                r2.filterContentType = r3
                r2.filterId = r4
                return
        }

        public static /* bridge */ /* synthetic */ java.util.List a(com.apple.android.music.playback.queue.LibraryCollectionPlaybackQueueItemProvider.Builder r0) {
                java.util.List<M6.d> r0 = r0.filterByEntities
                return r0
        }

        public static /* bridge */ /* synthetic */ int b(com.apple.android.music.playback.queue.LibraryCollectionPlaybackQueueItemProvider.Builder r0) {
                int r0 = r0.filterContentType
                return r0
        }

        public static /* bridge */ /* synthetic */ boolean c(com.apple.android.music.playback.queue.LibraryCollectionPlaybackQueueItemProvider.Builder r0) {
                boolean r0 = r0.filterFavoriteItems
                return r0
        }

        public static /* bridge */ /* synthetic */ long d(com.apple.android.music.playback.queue.LibraryCollectionPlaybackQueueItemProvider.Builder r2) {
                long r0 = r2.filterId
                return r0
        }

        public static /* bridge */ /* synthetic */ boolean e(com.apple.android.music.playback.queue.LibraryCollectionPlaybackQueueItemProvider.Builder r0) {
                boolean r0 = r0.filterOfflineContent
                return r0
        }

        public static /* bridge */ /* synthetic */ int f(com.apple.android.music.playback.queue.LibraryCollectionPlaybackQueueItemProvider.Builder r0) {
                int r0 = r0.filterSubType
                return r0
        }

        public com.apple.android.music.playback.queue.PlaybackQueueItemProvider build() {
                r2 = this;
                com.apple.android.music.playback.queue.LibraryCollectionPlaybackQueueItemProvider r0 = new com.apple.android.music.playback.queue.LibraryCollectionPlaybackQueueItemProvider
                r1 = 0
                r0.<init>(r2, r1)
                return r0
        }

        public com.apple.android.music.playback.queue.LibraryCollectionPlaybackQueueItemProvider.Builder filterByEntities(java.util.List<M6.d> r1) {
                r0 = this;
                r0.filterByEntities = r1
                return r0
        }

        public com.apple.android.music.playback.queue.LibraryCollectionPlaybackQueueItemProvider.Builder filterFavoriteItems(boolean r1) {
                r0 = this;
                r0.filterFavoriteItems = r1
                return r0
        }

        public com.apple.android.music.playback.queue.LibraryCollectionPlaybackQueueItemProvider.Builder filterOfflineContent(boolean r1) {
                r0 = this;
                r0.filterOfflineContent = r1
                return r0
        }

        public com.apple.android.music.playback.queue.LibraryCollectionPlaybackQueueItemProvider.Builder filterSubType(int r1) {
                r0 = this;
                r0.filterSubType = r1
                return r0
        }

        public com.apple.android.music.playback.queue.LibraryCollectionPlaybackQueueItemProvider.Builder playActivityFeatureName(java.lang.String r1) {
                r0 = this;
                r0.playActivityFeatureName = r1
                return r0
        }

        public com.apple.android.music.playback.queue.LibraryCollectionPlaybackQueueItemProvider.Builder shuffleMode(int r1) {
                r0 = this;
                r0.shuffleMode = r1
                return r0
        }

        public com.apple.android.music.playback.queue.LibraryCollectionPlaybackQueueItemProvider.Builder startItemIndex(int r1) {
                r0 = this;
                r0.startItemIndex = r1
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class UpdateItemMetadataTask implements java.lang.Runnable {
        final long itemPersistentId;
        final /* synthetic */ com.apple.android.music.playback.queue.LibraryCollectionPlaybackQueueItemProvider this$0;

        public UpdateItemMetadataTask(com.apple.android.music.playback.queue.LibraryCollectionPlaybackQueueItemProvider r1, long r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>()
                r0.itemPersistentId = r2
                return
        }

        @Override // java.lang.Runnable
        public void run() {
                r8 = this;
                com.apple.android.music.playback.queue.LibraryCollectionPlaybackQueueItemProvider r0 = r8.this$0
                com.apple.android.medialibrary.results.l r0 = com.apple.android.music.playback.queue.LibraryCollectionPlaybackQueueItemProvider.m(r0)
                if (r0 != 0) goto L9
                goto L33
            L9:
                com.apple.android.music.playback.queue.LibraryCollectionPlaybackQueueItemProvider r0 = r8.this$0
                com.apple.android.medialibrary.results.l r0 = com.apple.android.music.playback.queue.LibraryCollectionPlaybackQueueItemProvider.m(r0)
                long[] r0 = r0.i()
                if (r0 != 0) goto L16
                goto L33
            L16:
                int r1 = r0.length
                r2 = 0
                r3 = r2
            L19:
                if (r3 >= r1) goto L33
                r4 = r0[r3]
                long r6 = r8.itemPersistentId
                int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
                if (r4 != 0) goto L30
                com.apple.android.music.playback.queue.LibraryCollectionPlaybackQueueItemProvider r8 = r8.this$0
                android.os.Handler r8 = r8.eventHandler
                r0 = 4
                android.os.Message r8 = r8.obtainMessage(r0, r3, r2)
                r8.sendToTarget()
                return
            L30:
                int r3 = r3 + 1
                goto L19
            L33:
                return
        }
    }

    static {
            com.apple.android.music.playback.queue.LibraryCollectionPlaybackQueueItemProvider$1 r0 = new com.apple.android.music.playback.queue.LibraryCollectionPlaybackQueueItemProvider$1
            r0.<init>()
            com.apple.android.music.playback.queue.LibraryCollectionPlaybackQueueItemProvider.CREATOR = r0
            return
    }

    public LibraryCollectionPlaybackQueueItemProvider() {
            r1 = this;
            r1.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.filterByEntities = r0
            java.util.concurrent.ConcurrentHashMap r0 = new java.util.concurrent.ConcurrentHashMap
            r0.<init>()
            r1.cloudAlbumIdsByAlbumPid = r0
            return
    }

    private LibraryCollectionPlaybackQueueItemProvider(android.os.Parcel r5) {
            r4 = this;
            r4.<init>(r5)
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r4.filterByEntities = r0
            java.util.concurrent.ConcurrentHashMap r0 = new java.util.concurrent.ConcurrentHashMap
            r0.<init>()
            r4.cloudAlbumIdsByAlbumPid = r0
            int r0 = r5.readInt()
            r4.filterContentType = r0
            int r0 = r5.readInt()
            r4.filterSubType = r0
            long r0 = r5.readLong()
            r4.filterId = r0
            byte r0 = r5.readByte()
            r1 = 0
            r2 = 1
            if (r0 != r2) goto L2d
            r0 = r2
            goto L2e
        L2d:
            r0 = r1
        L2e:
            r4.filterOfflineContent = r0
            java.util.List<M6.d> r0 = r4.filterByEntities
            java.lang.Class<M6.d> r3 = M6.d.class
            java.lang.ClassLoader r3 = r3.getClassLoader()
            r5.readList(r0, r3)
            byte r5 = r5.readByte()
            if (r5 != r2) goto L42
            r1 = r2
        L42:
            r4.filterFavoriteItems = r1
            return
    }

    public /* synthetic */ LibraryCollectionPlaybackQueueItemProvider(android.os.Parcel r1, int r2) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    private LibraryCollectionPlaybackQueueItemProvider(com.apple.android.music.playback.queue.LibraryCollectionPlaybackQueueItemProvider.Builder r3) {
            r2 = this;
            r2.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r2.filterByEntities = r0
            java.util.concurrent.ConcurrentHashMap r0 = new java.util.concurrent.ConcurrentHashMap
            r0.<init>()
            r2.cloudAlbumIdsByAlbumPid = r0
            int r0 = com.apple.android.music.playback.queue.LibraryCollectionPlaybackQueueItemProvider.Builder.b(r3)
            r2.filterContentType = r0
            int r0 = com.apple.android.music.playback.queue.LibraryCollectionPlaybackQueueItemProvider.Builder.f(r3)
            r2.filterSubType = r0
            long r0 = com.apple.android.music.playback.queue.LibraryCollectionPlaybackQueueItemProvider.Builder.d(r3)
            r2.filterId = r0
            boolean r0 = com.apple.android.music.playback.queue.LibraryCollectionPlaybackQueueItemProvider.Builder.e(r3)
            r2.filterOfflineContent = r0
            int r0 = r3.shuffleMode
            r2.shuffleMode = r0
            int r0 = r3.startItemIndex
            r2.startItemIndex = r0
            java.lang.String r0 = r3.playActivityFeatureName
            r2.playActivityFeatureName = r0
            java.util.List r0 = com.apple.android.music.playback.queue.LibraryCollectionPlaybackQueueItemProvider.Builder.a(r3)
            r2.filterByEntities = r0
            boolean r3 = com.apple.android.music.playback.queue.LibraryCollectionPlaybackQueueItemProvider.Builder.c(r3)
            r2.filterFavoriteItems = r3
            return
    }

    public /* synthetic */ LibraryCollectionPlaybackQueueItemProvider(com.apple.android.music.playback.queue.LibraryCollectionPlaybackQueueItemProvider.Builder r1, int r2) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    public static /* synthetic */ void a(java.lang.Throwable r0) {
            lambda$listenForEntityChangeNotifications$6(r0)
            return
    }

    private static M6.d albumItemInfoAt(com.apple.android.medialibrary.results.l r3, int r4) {
            r0 = 0
            if (r4 < 0) goto L23
            int r1 = r3.getItemCount()
            if (r4 < r1) goto La
            goto L23
        La:
            com.apple.android.music.model.CollectionItemView r3 = r3.getItemAtIndex(r4)
            r1 = 0
            if (r3 != 0) goto L14
            r3 = r1
            goto L18
        L14:
            long r3 = r3.getCollectionPersistentId()
        L18:
            int r1 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r1 != 0) goto L1d
            return r0
        L1d:
            r0 = 3
            M6.d r3 = F9.o.h(r0, r3)
            return r3
        L23:
            return r0
    }

    public static /* synthetic */ boolean b(p434v6.c r0) {
            boolean r0 = lambda$listenForEntityChangeNotifications$5(r0)
            return r0
    }

    public static /* synthetic */ void c(java.lang.Throwable r0) {
            lambda$prefetchRemainingCloudAlbumIds$2(r0)
            return
    }

    private java.util.List<M6.d> collectUnresolvedAlbumItemInfos(com.apple.android.medialibrary.results.l r9) {
            r8 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.HashSet r1 = new java.util.HashSet
            r1.<init>()
            r2 = 0
        Lb:
            int r3 = r9.getItemCount()
            if (r2 >= r3) goto L4e
            boolean r3 = r9.h()
            if (r3 == 0) goto L18
            goto L4e
        L18:
            com.apple.android.music.model.CollectionItemView r3 = r9.getItemAtIndex(r2)
            r4 = 0
            if (r3 != 0) goto L22
            r6 = r4
            goto L26
        L22:
            long r6 = r3.getCollectionPersistentId()
        L26:
            int r3 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r3 == 0) goto L4b
            java.util.Map<java.lang.Long, java.lang.String> r3 = r8.cloudAlbumIdsByAlbumPid
            java.lang.Long r4 = java.lang.Long.valueOf(r6)
            boolean r3 = r3.containsKey(r4)
            if (r3 != 0) goto L4b
            java.lang.Long r3 = java.lang.Long.valueOf(r6)
            boolean r3 = r1.add(r3)
            if (r3 != 0) goto L41
            goto L4b
        L41:
            r3 = 3
            M6.d r3 = F9.o.h(r3, r6)
            if (r3 == 0) goto L4b
            r0.add(r3)
        L4b:
            int r2 = r2 + 1
            goto Lb
        L4e:
            return r0
    }

    private N6.g createQueryParams(N6.f.b r9) {
            r8 = this;
            N6.f$a r0 = new N6.f$a
            r0.<init>()
            N6.l r1 = r8.createSortDescriptor()
            lb.a r2 = Oc.c.h()
            boolean r2 = r2.m()
            r3 = 1
            if (r2 == 0) goto L16
            r0.f13156n = r3
        L16:
            if (r1 == 0) goto L1a
            r0.f13176a = r1
        L1a:
            N6.f$b r1 = N6.f.b.CollectionTypeNone
            if (r9 == r1) goto L25
            java.lang.String r1 = "collectionType"
            kotlin.jvm.internal.l.g(r9, r1)
            r0.f13157o = r9
        L25:
            int r9 = r8.filterContentType
            r1 = 8
            r2 = 5
            r4 = 3
            r5 = 6
            if (r9 == r3) goto Laf
            r6 = 36
            if (r9 != r6) goto L34
            goto Laf
        L34:
            r6 = 2
            if (r9 != r6) goto L3e
            N6.g$c r9 = N6.g.c.MediaTypeMusicVideo
            r0.c(r9)
            goto Lb4
        L3e:
            r7 = 27
            if (r9 == r7) goto La9
            r7 = 26
            if (r9 != r7) goto L47
            goto La9
        L47:
            r7 = 30
            if (r9 != r7) goto L51
            N6.g$c r9 = N6.g.c.MediaTypeMovie
            r0.c(r9)
            goto Lb4
        L51:
            if (r9 != r5) goto L67
            int r7 = r8.filterSubType
            if (r7 == 0) goto L67
            if (r7 != r3) goto L5f
            N6.g$c r9 = N6.g.c.MediaTypeSong
            r0.c(r9)
            goto Lb4
        L5f:
            if (r7 != r6) goto Lb4
            N6.g$c r9 = N6.g.c.MediaTypeMusicVideo
            r0.c(r9)
            goto Lb4
        L67:
            if (r9 == r4) goto L90
            if (r9 != r2) goto L6c
            goto L90
        L6c:
            if (r9 != r1) goto L7b
            N6.g$c r9 = N6.g.c.MediaTypeSong
            r0.c(r9)
            N6.g$c r9 = N6.g.c.MediaTypeMusicVideo
            r0.b(r9)
            r0.f13158p = r3
            goto Lb4
        L7b:
            N6.g$c r9 = N6.g.c.MediaTypeSong
            r0.c(r9)
            N6.g$c r9 = N6.g.c.MediaTypeMusicVideo
            r0.b(r9)
            N6.g$c r9 = N6.g.c.MediaTypeMovie
            r0.b(r9)
            N6.g$c r9 = N6.g.c.MediaTypeTVShow
            r0.b(r9)
            goto Lb4
        L90:
            N6.g$c r9 = N6.g.c.MediaTypeSong
            r0.c(r9)
            N6.g$c r9 = N6.g.c.MediaTypeMusicVideo
            r0.b(r9)
            int r9 = r8.filterContentType
            com.apple.android.medialibrary.library.MediaLibrary$e r9 = com.apple.android.music.data.storeplatform.ContentTypeToMediaLibraryEntityType.mapContentTypeToEntityType(r9)
            int r9 = r9.e()
            r0.f13161s = r9
            r0.f13158p = r3
            goto Lb4
        La9:
            N6.g$c r9 = N6.g.c.MediaTypeTVShow
            r0.c(r9)
            goto Lb4
        Laf:
            N6.g$c r9 = N6.g.c.MediaTypeSong
            r0.c(r9)
        Lb4:
            boolean r9 = r8.filterOfflineContent
            if (r9 == 0) goto Lbc
            N6.g$a r9 = N6.g.a.Downloaded
            r0.f13178c = r9
        Lbc:
            boolean r9 = r8.filterFavoriteItems
            r0.f13185j = r9
            r0.f13182g = r3
            java.util.List<M6.d> r9 = r8.filterByEntities
            if (r9 == 0) goto L155
            boolean r9 = r9.isEmpty()
            if (r9 != 0) goto L155
            java.util.List<M6.d> r9 = r8.filterByEntities
            r9.size()
            int r9 = r8.filterContentType
            if (r9 == r4) goto Le0
            if (r9 == r2) goto Le0
            if (r9 == r5) goto Le0
            r2 = 7
            if (r9 == r2) goto Le0
            if (r9 == r1) goto Le0
            goto L155
        Le0:
            java.util.List<M6.d> r9 = r8.filterByEntities
            r1 = 0
            java.lang.Object r9 = r9.get(r1)
            M6.d r9 = (M6.d) r9
            com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo$SVItemInfoNativePtr r9 = r9.f12307a
            if (r9 == 0) goto Lf3
            boolean r9 = r9.isNull()
            if (r9 == 0) goto L144
        Lf3:
            java.util.List<M6.d> r9 = r8.filterByEntities
            java.util.Iterator r9 = r9.iterator()
        Lf9:
            boolean r1 = r9.hasNext()
            if (r1 == 0) goto L144
            java.lang.Object r1 = r9.next()
            M6.d r1 = (M6.d) r1
            r1.getClass()
            int[] r2 = M6.d.a.f12312a
            M6.d$b r3 = r1.f12309c
            int r4 = r3.ordinal()
            r2 = r2[r4]
            com.apple.android.medialibrary.library.MediaLibrary$e r4 = r1.f12308b
            switch(r2) {
                case 1: goto L12e;
                case 2: goto L12e;
                case 3: goto L12e;
                case 4: goto L12e;
                case 5: goto L12e;
                case 6: goto L118;
                case 7: goto L118;
                default: goto L117;
            }
        L117:
            goto Lf9
        L118:
            com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo$SVItemInfoNative r2 = new com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo$SVItemInfoNative
            r2.<init>()
            int r2 = r4.e()
            int r3 = r3.e()
            java.lang.String r4 = r1.f12311e
            com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo$SVItemInfoNativePtr r2 = com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo.SVItemInfoNative.create(r2, r3, r4)
            r1.f12307a = r2
            goto Lf9
        L12e:
            com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo$SVItemInfoNative r2 = new com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo$SVItemInfoNative
            r2.<init>()
            int r2 = r4.e()
            int r3 = r3.e()
            long r4 = r1.f12310d
            com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo$SVItemInfoNativePtr r2 = com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo.SVItemInfoNative.create(r2, r3, r4)
            r1.f12307a = r2
            goto Lf9
        L144:
            N6.l$a r9 = N6.l.a.BY_ENTITY_FILTER
            N6.l r9 = N6.l.a(r9)
            r0.f13176a = r9
            M6.c r9 = new M6.c
            java.util.List<M6.d> r8 = r8.filterByEntities
            r9.<init>(r8)
            r0.f13159q = r9
        L155:
            N6.f r8 = new N6.f
            r8.<init>(r0)
            return r8
    }

    private N6.l createSortDescriptor() {
            r0 = this;
            int r0 = r0.filterContentType
            switch(r0) {
                case 1: goto L59;
                case 2: goto L4a;
                case 3: goto L3b;
                case 4: goto L5;
                case 5: goto L2c;
                case 6: goto L1d;
                case 7: goto L16;
                case 8: goto L7;
                default: goto L5;
            }
        L5:
            r0 = 0
            return r0
        L7:
            com.apple.android.music.library.model.LibrarySections r0 = com.apple.android.music.library.model.LibrarySections.GENRES
            N6.l r0 = getSortDescriptorForLibrarySection(r0)
            if (r0 != 0) goto L15
            N6.l$a r0 = N6.l.a.BY_ALBUM_NAME
            N6.l r0 = N6.l.a(r0)
        L15:
            return r0
        L16:
            N6.l$a r0 = N6.l.a.BY_ALBUM_NAME
            N6.l r0 = N6.l.a(r0)
            return r0
        L1d:
            com.apple.android.music.library.model.LibrarySections r0 = com.apple.android.music.library.model.LibrarySections.ARTISTS
            N6.l r0 = getSortDescriptorForLibrarySection(r0)
            if (r0 != 0) goto L2b
            N6.l$a r0 = N6.l.a.BY_ALBUM_NAME
            N6.l r0 = N6.l.a(r0)
        L2b:
            return r0
        L2c:
            com.apple.android.music.library.model.LibrarySections r0 = com.apple.android.music.library.model.LibrarySections.COMPILATIONS
            N6.l r0 = getSortDescriptorForLibrarySection(r0)
            if (r0 != 0) goto L3a
            N6.l$a r0 = N6.l.a.BY_ALBUM_NAME
            N6.l r0 = N6.l.a(r0)
        L3a:
            return r0
        L3b:
            com.apple.android.music.library.model.LibrarySections r0 = com.apple.android.music.library.model.LibrarySections.ALBUMS
            N6.l r0 = getSortDescriptorForLibrarySection(r0)
            if (r0 != 0) goto L49
            N6.l$a r0 = N6.l.a.BY_ALBUM_NAME
            N6.l r0 = N6.l.a(r0)
        L49:
            return r0
        L4a:
            com.apple.android.music.library.model.LibrarySections r0 = com.apple.android.music.library.model.LibrarySections.MUSICVIDEOS
            N6.l r0 = getSortDescriptorForLibrarySection(r0)
            if (r0 != 0) goto L58
            N6.l$a r0 = N6.l.a.BY_TITLE
            N6.l r0 = N6.l.a(r0)
        L58:
            return r0
        L59:
            com.apple.android.music.library.model.LibrarySections r0 = com.apple.android.music.library.model.LibrarySections.SONGS
            N6.l r0 = getSortDescriptorForLibrarySection(r0)
            if (r0 != 0) goto L78
            lb.a r0 = Oc.c.h()
            boolean r0 = r0.m()
            if (r0 == 0) goto L72
            N6.l$a r0 = N6.l.a.BY_PLAYBACK_INFO
            N6.l r0 = N6.l.a(r0)
            return r0
        L72:
            N6.l$a r0 = N6.l.a.BY_TITLE
            N6.l r0 = N6.l.a(r0)
        L78:
            return r0
    }

    public static /* synthetic */ void d(com.apple.android.music.playback.queue.LibraryCollectionPlaybackQueueItemProvider r0, p434v6.c r1) {
            r0.lambda$listenForEntityChangeNotifications$7(r1)
            return
    }

    private static void disposeQuietly(Ah.b r1) {
            if (r1 == 0) goto Lb
            boolean r0 = r1.e()
            if (r0 != 0) goto Lb
            r1.dispose()
        Lb:
            return
    }

    public static /* synthetic */ void f(java.lang.Throwable r0) {
            lambda$getErrorHandler$8(r0)
            return
    }

    private void fillCloudAlbumIds(com.apple.android.medialibrary.results.l r7) {
            r6 = this;
            if (r7 != 0) goto L3
            return
        L3:
            r0 = 0
        L4:
            int r1 = r7.getItemCount()     // Catch: java.lang.Throwable -> L2f
            if (r0 >= r1) goto L34
            com.apple.android.music.model.CollectionItemView r1 = r7.getItemAtIndex(r0)     // Catch: java.lang.Throwable -> L2f
            boolean r2 = r1 instanceof com.apple.android.music.model.AlbumCollectionItem     // Catch: java.lang.Throwable -> L2f
            if (r2 == 0) goto L31
            r2 = r1
            com.apple.android.music.model.AlbumCollectionItem r2 = (com.apple.android.music.model.AlbumCollectionItem) r2     // Catch: java.lang.Throwable -> L2f
            java.lang.String r2 = r2.getCloudId()     // Catch: java.lang.Throwable -> L2f
            if (r2 == 0) goto L31
            boolean r3 = r2.isEmpty()     // Catch: java.lang.Throwable -> L2f
            if (r3 != 0) goto L31
            java.util.Map<java.lang.Long, java.lang.String> r3 = r6.cloudAlbumIdsByAlbumPid     // Catch: java.lang.Throwable -> L2f
            long r4 = r1.getPersistentId()     // Catch: java.lang.Throwable -> L2f
            java.lang.Long r1 = java.lang.Long.valueOf(r4)     // Catch: java.lang.Throwable -> L2f
            r3.put(r1, r2)     // Catch: java.lang.Throwable -> L2f
            goto L31
        L2f:
            r6 = move-exception
            goto L38
        L31:
            int r0 = r0 + 1
            goto L4
        L34:
            r7.release()
            return
        L38:
            r7.release()
            throw r6
    }

    private Dh.e<? super java.lang.Throwable> getErrorHandler() {
            r1 = this;
            J3.I r1 = new J3.I
            r0 = 4
            r1.<init>(r0)
            return r1
    }

    private static N6.l getSortDescriptorForLibrarySection(com.apple.android.music.library.model.LibrarySections r3) {
            ja.Y r0 = p202ja.Y.f60604a
            java.lang.String r0 = "section"
            kotlin.jvm.internal.l.g(r3, r0)
            ja.Y r0 = p202ja.Y.f60604a
            r0.getClass()
            ja.E0 r0 = p202ja.Y.j()
            O2.e$a r1 = p202ja.Y.z(r3)
            r2 = -1
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Object r0 = r0.d(r1, r2)
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            Oa.d r1 = Oa.d.BY_ARTIST
            int r1 = r1.getPosition()
            if (r0 != r1) goto L32
            N6.l$a r3 = N6.l.a.BY_ARTIST_NAME
            N6.l r3 = N6.l.a(r3)
            return r3
        L32:
            Oa.d r1 = Oa.d.BY_TITLE
            int r1 = r1.getPosition()
            if (r0 != r1) goto L51
            com.apple.android.music.library.model.LibrarySections r0 = com.apple.android.music.library.model.LibrarySections.SONGS
            if (r3 == r0) goto L4a
            com.apple.android.music.library.model.LibrarySections r0 = com.apple.android.music.library.model.LibrarySections.MUSICVIDEOS
            if (r3 != r0) goto L43
            goto L4a
        L43:
            N6.l$a r3 = N6.l.a.BY_ALBUM_NAME
            N6.l r3 = N6.l.a(r3)
            return r3
        L4a:
            N6.l$a r3 = N6.l.a.BY_TITLE
            N6.l r3 = N6.l.a(r3)
            return r3
        L51:
            Oa.d r3 = Oa.d.BY_OLDEST_FIRST
            int r3 = r3.getPosition()
            if (r0 != r3) goto L63
            N6.l$a r3 = N6.l.a.BY_DATE_RELEASED
            N6.l$b r0 = N6.l.b.ASCENDING_ORDER
            N6.l r1 = new N6.l
            r1.<init>(r3, r0)
            return r1
        L63:
            Oa.d r3 = Oa.d.BY_NEWEST_FIRST
            int r3 = r3.getPosition()
            if (r0 != r3) goto L75
            N6.l$a r3 = N6.l.a.BY_DATE_RELEASED
            N6.l$b r0 = N6.l.b.DESCENDING_ORDER
            N6.l r1 = new N6.l
            r1.<init>(r3, r0)
            return r1
        L75:
            Oa.d r3 = Oa.d.BY_RECENTLY_ADDED
            int r3 = r3.getPosition()
            if (r0 != r3) goto L87
            N6.l$a r3 = N6.l.a.BY_RECENTLY_ADDED
            N6.l$b r0 = N6.l.b.DESCENDING_ORDER
            N6.l r1 = new N6.l
            r1.<init>(r3, r0)
            return r1
        L87:
            r3 = 0
            return r3
    }

    public static /* synthetic */ void h(com.apple.android.music.playback.queue.LibraryCollectionPlaybackQueueItemProvider r0, com.apple.android.medialibrary.results.l r1) {
            r0.lambda$waitForQueryResults$4(r1)
            return
    }

    public static /* synthetic */ void i(com.apple.android.music.playback.queue.LibraryCollectionPlaybackQueueItemProvider r0) {
            r0.lambda$prefetchRemainingCloudAlbumIds$3()
            return
    }

    public static /* synthetic */ void j(com.apple.android.music.playback.queue.LibraryCollectionPlaybackQueueItemProvider r0, com.apple.android.medialibrary.results.l r1) {
            r0.fillCloudAlbumIds(r1)
            return
    }

    public static /* synthetic */ void k(com.apple.android.music.playback.queue.LibraryCollectionPlaybackQueueItemProvider r0, com.apple.android.medialibrary.results.l r1) {
            r0.lambda$resolveCloudAlbumIds$0(r1)
            return
    }

    public static /* synthetic */ void l(com.apple.android.music.playback.queue.LibraryCollectionPlaybackQueueItemProvider r0, java.lang.Throwable r1) {
            r0.lambda$resolveCloudAlbumIds$1(r1)
            return
    }

    private static /* synthetic */ void lambda$getErrorHandler$8(java.lang.Throwable r0) throws java.lang.Throwable {
            r0.getMessage()
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            if (r0 == 0) goto L12
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            r0.isReady()
        L12:
            return
    }

    private static boolean lambda$listenForEntityChangeNotifications$5(p434v6.c r2) throws java.lang.Throwable {
            int r2 = r2.f77403b
            r0 = 1
            if (r2 == r0) goto Lb
            r1 = 2
            if (r2 != r1) goto L9
            goto Lb
        L9:
            r2 = 0
            return r2
        Lb:
            return r0
    }

    private static /* synthetic */ void lambda$listenForEntityChangeNotifications$6(java.lang.Throwable r0) throws java.lang.Throwable {
            java.util.Objects.toString(r0)
            return
    }

    private /* synthetic */ void lambda$listenForEntityChangeNotifications$7(p434v6.c r1) throws java.lang.Throwable {
            r0 = this;
            java.util.Objects.toString(r1)
            r0.onLibraryEntityChangedEvent(r1)
            return
    }

    private static /* synthetic */ void lambda$prefetchRemainingCloudAlbumIds$2(java.lang.Throwable r0) throws java.lang.Throwable {
            return
    }

    private void lambda$prefetchRemainingCloudAlbumIds$3() {
            r4 = this;
            com.apple.android.medialibrary.results.l r0 = r4.queryResults
            if (r0 == 0) goto L41
            boolean r1 = r0.h()
            if (r1 == 0) goto Lb
            goto L41
        Lb:
            com.apple.android.medialibrary.library.MediaLibrary r1 = com.apple.android.medialibrary.library.a.d0()
            if (r1 != 0) goto L12
            goto L1c
        L12:
            java.util.List r0 = r4.collectUnresolvedAlbumItemInfos(r0)
            boolean r2 = r0.isEmpty()
            if (r2 == 0) goto L1d
        L1c:
            return
        L1d:
            r0.size()
            Ah.b r2 = r4.prefetchCloudAlbumIdsDisposable
            disposeQuietly(r2)
            zh.m r0 = queryCloudAlbumIds(r1, r0)
            Oh.f r1 = Wh.a.f25062c
            Mh.o r0 = r0.l(r1)
            A6.k r1 = new A6.k
            r1.<init>(r4)
            J3.E r2 = new J3.E
            r3 = 5
            r2.<init>(r3)
            Hh.f r0 = r0.j(r1, r2)
            r4.prefetchCloudAlbumIdsDisposable = r0
            return
        L41:
            java.util.Objects.toString(r0)
            return
    }

    private /* synthetic */ void lambda$resolveCloudAlbumIds$0(com.apple.android.medialibrary.results.l r1) throws java.lang.Throwable {
            r0 = this;
            r0.fillCloudAlbumIds(r1)     // Catch: java.lang.Throwable -> L7
            r0.notifyPreparedThenPrefetch()
            return
        L7:
            r1 = move-exception
            r0.notifyPreparedThenPrefetch()
            throw r1
    }

    private /* synthetic */ void lambda$resolveCloudAlbumIds$1(java.lang.Throwable r1) throws java.lang.Throwable {
            r0 = this;
            r0.notifyPreparedThenPrefetch()
            return
    }

    private /* synthetic */ void lambda$waitForQueryResults$4(com.apple.android.medialibrary.results.l r1) throws java.lang.Throwable {
            r0 = this;
            r0.handleQueryResults(r1)
            r0.listenForEntityChangeNotifications()
            return
    }

    public static /* bridge */ /* synthetic */ com.apple.android.medialibrary.results.l m(com.apple.android.music.playback.queue.LibraryCollectionPlaybackQueueItemProvider r0) {
            com.apple.android.medialibrary.results.l r0 = r0.queryResults
            return r0
    }

    private void notifyPreparedThenPrefetch() {
            r2 = this;
            android.os.Handler r0 = r2.eventHandler
            r1 = 1
            r0.sendEmptyMessage(r1)
            r2.prefetchRemainingCloudAlbumIds()
            return
    }

    private void onLibraryEntityChangedEvent(p434v6.c r4) {
            r3 = this;
            com.apple.android.medialibrary.results.l r0 = r3.queryResults
            if (r0 == 0) goto L2f
            com.apple.android.medialibrary.results.l r0 = r3.queryResults
            boolean r0 = r0.h()
            if (r0 != 0) goto L2f
            int r0 = r4.f77403b
            r1 = 1
            if (r0 == r1) goto L14
            r1 = 2
            if (r0 != r1) goto L2e
        L14:
            long r0 = r4.f77402a
            com.apple.android.medialibrary.results.l r2 = r3.queryResults
            int r0 = r2.c(r0)
            v6.d r4 = r4.f77404c
            java.util.Objects.toString(r4)
            if (r0 < 0) goto L2e
            android.os.Handler r3 = r3.eventHandler
            r4 = 4
            r1 = 0
            android.os.Message r3 = r3.obtainMessage(r4, r0, r1)
            r3.sendToTarget()
        L2e:
            return
        L2f:
            com.apple.android.medialibrary.results.l r3 = r3.queryResults
            java.util.Objects.toString(r3)
            return
    }

    private void prefetchRemainingCloudAlbumIds() {
            r3 = this;
            java.util.concurrent.ExecutorService r0 = r3.backgroundExecutorService
            com.apple.android.music.playback.queue.c r1 = new com.apple.android.music.playback.queue.c
            r2 = 0
            r1.<init>(r3, r2)
            r0.submit(r1)
            return
    }

    private static p522zh.m<com.apple.android.medialibrary.results.l> queryCloudAlbumIds(com.apple.android.medialibrary.library.MediaLibrary r1, java.util.List<M6.d> r2) {
            N6.a$b r0 = new N6.a$b
            r0.<init>()
            N6.g r0 = r0.a()
            zh.m r1 = r1.D(r2, r0)
            return r1
    }

    private void resolveCloudAlbumIds(com.apple.android.medialibrary.results.l r4) {
            r3 = this;
            int r0 = r3.getContainerType()
            r1 = 1
            if (r0 == r1) goto Ld
            android.os.Handler r3 = r3.eventHandler
            r3.sendEmptyMessage(r1)
            return
        Ld:
            int r0 = r3.startItemIndex
            r2 = -1
            if (r0 != r2) goto L13
            r0 = 0
        L13:
            M6.d r4 = albumItemInfoAt(r4, r0)
            if (r4 != 0) goto L1d
            r3.notifyPreparedThenPrefetch()
            return
        L1d:
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            if (r0 != 0) goto L29
            android.os.Handler r3 = r3.eventHandler
            r3.sendEmptyMessage(r1)
            return
        L29:
            Ah.b r1 = r3.cloudAlbumIdsDisposable
            disposeQuietly(r1)
            java.util.List r4 = java.util.Collections.singletonList(r4)
            zh.m r4 = queryCloudAlbumIds(r0, r4)
            Oh.f r0 = Wh.a.f25062c
            Mh.o r4 = r4.l(r0)
            C2.b r0 = new C2.b
            r1 = 6
            r0.<init>(r3, r1)
            C2.c r1 = new C2.c
            r2 = 8
            r1.<init>(r3, r2)
            Hh.f r4 = r4.j(r0, r1)
            r3.cloudAlbumIdsDisposable = r4
            return
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public long getContainerPersistentId() {
            r2 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public java.lang.String getContainerStoreId() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public int getContainerType() {
            r1 = this;
            int r1 = r1.filterContentType
            r0 = 3
            if (r1 == r0) goto L16
            r0 = 4
            if (r1 == r0) goto L14
            r0 = 5
            if (r1 == r0) goto L16
            r0 = 6
            if (r1 == r0) goto L16
            r0 = 8
            if (r1 == r0) goto L16
            r1 = 0
            return r1
        L14:
            r1 = 2
            return r1
        L16:
            r1 = 1
            return r1
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public com.apple.android.music.playback.model.PlayerMediaItem getItemAtIndex(int r3) {
            r2 = this;
            com.apple.android.medialibrary.results.l r0 = r2.queryResults
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            com.apple.android.medialibrary.results.l r0 = r2.queryResults
            int r0 = r0.getItemCount()
            if (r3 < 0) goto L23
            if (r3 < r0) goto L11
            goto L23
        L11:
            com.apple.android.medialibrary.results.l r2 = r2.queryResults
            com.apple.android.music.model.CollectionItemView r2 = r2.getItemAtIndex(r3)
            boolean r3 = r2 instanceof com.apple.android.music.model.PlaybackItem
            if (r3 == 0) goto L23
            com.apple.android.music.playback.model.LibraryMediaItem r3 = new com.apple.android.music.playback.model.LibraryMediaItem
            com.apple.android.music.model.PlaybackItem r2 = (com.apple.android.music.model.PlaybackItem) r2
            r3.<init>(r2)
            return r3
        L23:
            return r1
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public int getItemCount() {
            r1 = this;
            com.apple.android.medialibrary.results.l r0 = r1.queryResults
            if (r0 != 0) goto L6
            r1 = 0
            return r1
        L6:
            com.apple.android.medialibrary.results.l r1 = r1.queryResults
            int r1 = r1.getItemCount()
            return r1
    }

    public void handleQueryResults(com.apple.android.medialibrary.results.l r3) {
            r2 = this;
            r3.getItemCount()
            int r0 = r3.getItemCount()
            if (r0 <= 0) goto Lf
            r2.queryResults = r3
            r2.resolveCloudAlbumIds(r3)
            return
        Lf:
            android.os.Handler r2 = r2.eventHandler
            java.io.IOException r3 = new java.io.IOException
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Media library Error invalid queryResults"
            r0.<init>(r1)
            r3.<init>(r0)
            r0 = 2
            android.os.Message r2 = r2.obtainMessage(r0, r3)
            r2.sendToTarget()
            return
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public boolean isCollaborative() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public boolean isEditable() {
            r0 = this;
            boolean r0 = r0.isDynamic()
            r0 = r0 ^ 1
            return r0
    }

    @Override // com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider
    public void listenForEntityChangeNotifications() {
            r4 = this;
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            Xh.b r0 = r0.f37789s
            java.util.concurrent.TimeUnit r1 = java.util.concurrent.TimeUnit.SECONDS
            r0.getClass()
            Oh.b r2 = Wh.a.f25061b
            java.lang.String r3 = "unit is null"
            java.util.Objects.requireNonNull(r1, r3)
            java.lang.String r1 = "scheduler is null"
            java.util.Objects.requireNonNull(r2, r1)
            Kh.x r1 = new Kh.x
            r1.<init>(r0, r2)
            G4.I r0 = new G4.I
            r2 = 4
            r0.<init>(r2)
            Kh.j r0 = r1.f(r0)
            J3.F r1 = new J3.F
            r2 = 4
            r1.<init>(r2)
            Kh.e r2 = new Kh.e
            r2.<init>(r0, r1)
            G4.M r0 = new G4.M
            r1 = 4
            r0.<init>(r4, r1)
            Fh.a$j r1 = Fh.a.f4432e
            Hh.i r0 = r2.j(r0, r1)
            r4.entityChangesDisposable = r0
            return
    }

    public void onEvent(com.apple.android.music.medialibrary.events.SetOfflineAvailableSuccessMLEvent r5) {
            r4 = this;
            com.apple.android.medialibrary.results.l r0 = r4.queryResults
            if (r0 != 0) goto L5
            return
        L5:
            java.util.concurrent.ExecutorService r0 = r4.backgroundExecutorService
            com.apple.android.music.playback.queue.LibraryCollectionPlaybackQueueItemProvider$UpdateItemMetadataTask r1 = new com.apple.android.music.playback.queue.LibraryCollectionPlaybackQueueItemProvider$UpdateItemMetadataTask
            long r2 = r5.f3288b
            r1.<init>(r4, r2)
            r0.submit(r1)
            return
    }

    public void performQuery(Dh.e<com.apple.android.medialibrary.results.l> r8) throws java.io.IOException {
            r7 = this;
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            N6.d r1 = new N6.d
            r1.<init>()
            N6.f$b r2 = N6.f.b.CollectionTypeNone
            N6.g r3 = r7.createQueryParams(r2)
            lb.a r4 = Oc.c.h()
            boolean r4 = r4.m()
            r5 = 1
            if (r4 == 0) goto L27
            boolean r4 = p202ja.L0.d()
            r4 = r4 ^ r5
            com.apple.android.medialibrary.javanative.medialibrary.query.params.ContentRestrictionsNative r6 = r1.f13147a
            r6.setRestrictExplicitLyrics(r4)
            r3.f(r1)
        L27:
            int r1 = r7.filterContentType
            if (r1 == r5) goto Lee
            r4 = 2
            if (r1 == r4) goto Lee
            r4 = 3
            if (r1 == r4) goto Lee
            r4 = 5
            if (r1 == r4) goto Lda
            r4 = 6
            if (r1 == r4) goto Lbd
            r4 = 7
            if (r1 == r4) goto L9c
            r4 = 8
            if (r1 == r4) goto L7b
            r4 = 26
            if (r1 == r4) goto L5d
            r4 = 27
            if (r1 == r4) goto Lee
            r4 = 30
            if (r1 == r4) goto Lee
            r4 = 36
            if (r1 != r4) goto L50
            goto Lee
        L50:
            java.io.IOException r7 = new java.io.IOException
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "Invalid filter content type"
            r8.<init>(r0)
            r7.<init>(r8)
            throw r7
        L5d:
            com.apple.android.medialibrary.library.MediaLibrary$e r1 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeAlbum
            M6.d$b r3 = M6.d.b.ID_TYPE_PID
            long r4 = r7.filterId
            M6.d r6 = new M6.d
            r6.<init>(r1, r3, r4)
            N6.g r1 = r7.createQueryParams(r2)
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            zh.m r0 = r0.Q(r6, r1)
            Dh.e r1 = r7.getErrorHandler()
            r0.j(r8, r1)
            goto L10a
        L7b:
            com.apple.android.medialibrary.library.MediaLibrary$e r1 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeGenre
            M6.d$b r3 = M6.d.b.ID_TYPE_PID
            long r4 = r7.filterId
            M6.d r6 = new M6.d
            r6.<init>(r1, r3, r4)
            java.util.List r1 = java.util.Collections.singletonList(r6)
            N6.g r2 = r7.createQueryParams(r2)
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            zh.m r0 = r0.j0(r1, r2)
            Dh.e r1 = r7.getErrorHandler()
            r0.j(r8, r1)
            goto L10a
        L9c:
            com.apple.android.medialibrary.library.MediaLibrary$e r1 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeComposer
            M6.d$b r3 = M6.d.b.ID_TYPE_PID
            long r4 = r7.filterId
            M6.d r6 = new M6.d
            r6.<init>(r1, r3, r4)
            java.util.List r1 = java.util.Collections.singletonList(r6)
            N6.g r2 = r7.createQueryParams(r2)
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            zh.m r0 = r0.j0(r1, r2)
            Dh.e r1 = r7.getErrorHandler()
            r0.j(r8, r1)
            goto L10a
        Lbd:
            com.apple.android.medialibrary.library.MediaLibrary$e r1 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeAlbumArtist
            M6.d$b r3 = M6.d.b.ID_TYPE_PID
            long r4 = r7.filterId
            M6.d r6 = new M6.d
            r6.<init>(r1, r3, r4)
            N6.g r1 = r7.createQueryParams(r2)
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            zh.m r0 = r0.k(r6, r1)
            Dh.e r1 = r7.getErrorHandler()
            r0.j(r8, r1)
            goto L10a
        Lda:
            N6.f$b r1 = N6.f.b.CollectionTypeCompilation
            N6.g r1 = r7.createQueryParams(r1)
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            zh.m r0 = r0.g(r1)
            Dh.e r1 = r7.getErrorHandler()
            r0.j(r8, r1)
            goto L10a
        Lee:
            lb.a r1 = Oc.c.h()
            boolean r1 = r1.m()
            if (r1 == 0) goto Lf9
            goto Lfd
        Lf9:
            N6.g r3 = r7.createQueryParams(r2)
        Lfd:
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            zh.m r0 = r0.g(r3)
            Dh.e r1 = r7.getErrorHandler()
            r0.j(r8, r1)
        L10a:
            lh.b r8 = p248lh.b.b()
            boolean r0 = r8.e(r7)
            if (r0 != 0) goto L118
            r0 = 0
            r8.j(r0, r7, r0)
        L118:
            return
    }

    @Override // com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider, com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public void populatePlayActivityEventForIndex(com.apple.android.music.playback.reporting.PlayActivityEventBuilder r11, int r12) {
            r10 = this;
            super.populatePlayActivityEventForIndex(r11, r12)
            com.apple.android.music.playback.model.PlayerMediaItem r0 = r10.getItemAtIndex(r12)
            if (r0 == 0) goto Lbc
            java.lang.String r1 = r0.getSubscriptionStoreId()
            if (r1 == 0) goto L17
            java.lang.String r1 = r0.getSubscriptionStoreId()
            boolean r1 = r1.isEmpty()
        L17:
            r1 = r0
            com.apple.android.music.playback.model.LibraryMediaItem r1 = (com.apple.android.music.playback.model.LibraryMediaItem) r1
            boolean r2 = r1.shouldReportPlayActivity()
            int r3 = r11.eventType
            if (r3 != 0) goto L39
            r0.getTitle()
            r0.getSubscriptionStoreId()
            r0.getPlaybackEndpointType()
            if (r2 != 0) goto L32
            r3 = 9
            r11.itemType(r3)
        L32:
            boolean r3 = r10.isCollaborative()
            r11.isCollaborative(r3)
        L39:
            java.lang.String r3 = r0.getSubscriptionStoreId()
            if (r3 == 0) goto L46
            long r4 = java.lang.Long.parseLong(r3)
            r11.itemSubscriptionId(r4)
        L46:
            long r4 = r0.getReportingAdamId()
            r6 = 0
            if (r2 == 0) goto L55
            int r8 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r8 == 0) goto L55
            r11.reportingAdamId(r4)
        L55:
            boolean r8 = r1.inLibrary()
            if (r8 != 0) goto L6e
            if (r3 == 0) goto L6e
            boolean r9 = r3.isEmpty()
            if (r9 != 0) goto L6e
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 != 0) goto L6e
            long r3 = java.lang.Long.parseLong(r3)
            r11.reportingAdamId(r3)
        L6e:
            long r3 = r1.getCloudId()
            r11.itemCloudId(r3)
            int r3 = r0.getType()
            r4 = 4
            r5 = 0
            if (r3 != r4) goto L89
            r1 = 5
            r11.containerType(r1)
            java.lang.String r0 = r0.getAlbumSubscriptionStoreId()
            com.apple.android.music.playback.queue.LibraryItemPlaybackQueueItemProvider.populateAlbumContainerIds(r11, r5, r0)
            goto Lb1
        L89:
            int r3 = r10.getContainerType()
            r4 = 1
            if (r3 != r4) goto Lab
            if (r8 == 0) goto La3
            java.util.Map<java.lang.Long, java.lang.String> r3 = r10.cloudAlbumIdsByAlbumPid
            long r4 = r1.getCollectionPersistentId()
            java.lang.Long r1 = java.lang.Long.valueOf(r4)
            java.lang.Object r1 = r3.get(r1)
            r5 = r1
            java.lang.String r5 = (java.lang.String) r5
        La3:
            java.lang.String r0 = r0.getAlbumSubscriptionStoreId()
            com.apple.android.music.playback.queue.LibraryItemPlaybackQueueItemProvider.populateAlbumContainerIds(r11, r5, r0)
            goto Lb1
        Lab:
            r10.getContainerType()
            r10.getContainerStoreId()
        Lb1:
            if (r2 == 0) goto Lbc
            com.apple.android.medialibrary.results.l r10 = r10.queryResults
            java.lang.String r10 = com.apple.android.music.playback.queue.UtilsKt.collectDebugInformation(r10, r12)
            r11.debugInformation(r10)
        Lbc:
            return
    }

    @Override // com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider
    public void prepareInternal() throws java.lang.Exception {
            r2 = this;
            boolean r0 = r2.isSubscribedAndLoggedIn()
            if (r0 == 0) goto La
            r2.waitForMediaLibraryToBeAvailable()
            return
        La:
            java.io.IOException r2 = new java.io.IOException
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "The user is not subscribed or logged in"
            r0.<init>(r1)
            r2.<init>(r0)
            throw r2
    }

    @Override // com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider, java.io.Externalizable
    public void readExternal(java.io.ObjectInput r3) throws java.io.IOException, java.lang.ClassNotFoundException {
            r2 = this;
            super.readExternal(r3)
            int r0 = r3.readInt()
            r2.filterContentType = r0
            int r0 = r3.readInt()
            r2.filterSubType = r0
            long r0 = r3.readLong()
            r2.filterId = r0
            boolean r0 = r3.readBoolean()
            r2.filterOfflineContent = r0
            boolean r3 = r3.readBoolean()
            r2.filterFavoriteItems = r3
            return
    }

    @Override // com.apple.android.music.playback.queue.BaseLibraryPlaybackQueueItemProvider, com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider, com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public void release(boolean r2) {
            r1 = this;
            super.release(r2)
            com.apple.android.medialibrary.results.l r2 = r1.queryResults
            r0 = 0
            if (r2 == 0) goto Lf
            com.apple.android.medialibrary.results.l r2 = r1.queryResults
            r2.release()
            r1.queryResults = r0
        Lf:
            Ah.b r2 = r1.cloudAlbumIdsDisposable
            disposeQuietly(r2)
            r1.cloudAlbumIdsDisposable = r0
            Ah.b r2 = r1.prefetchCloudAlbumIdsDisposable
            disposeQuietly(r2)
            r1.prefetchCloudAlbumIdsDisposable = r0
            java.util.Map<java.lang.Long, java.lang.String> r2 = r1.cloudAlbumIdsByAlbumPid
            r2.clear()
            Ah.b r2 = r1.entityChangesDisposable
            if (r2 == 0) goto L29
            r2.dispose()
        L29:
            lh.b r2 = p248lh.b.b()
            boolean r0 = r2.e(r1)
            if (r0 == 0) goto L36
            r2.l(r1)
        L36:
            return
    }

    public java.lang.String toString() {
            r4 = this;
            int r0 = r4.startItemIndex
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            long r1 = r4.filterId
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            int r2 = r4.filterContentType
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            boolean r3 = r4.filterOfflineContent
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            boolean r4 = r4.filterFavoriteItems
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            java.lang.Object[] r4 = new java.lang.Object[]{r0, r1, r2, r3, r4}
            java.lang.String r0 = "LibraryCollectionPlaybackQueueItemProvider{startIndex = %d, filterId = %d, filterContentType = %d, filterOffline = %b, filterFavoriteItems = %b}"
            java.lang.String r4 = java.lang.String.format(r0, r4)
            return r4
    }

    @Override // com.apple.android.music.playback.queue.BaseLibraryPlaybackQueueItemProvider
    public void waitForQueryResults() {
            r2 = this;
            I3.M r0 = new I3.M     // Catch: java.lang.Exception -> L9
            r0.<init>(r2)     // Catch: java.lang.Exception -> L9
            r2.performQuery(r0)     // Catch: java.lang.Exception -> L9
            return
        L9:
            r0 = move-exception
            android.os.Handler r2 = r2.eventHandler
            r1 = 2
            android.os.Message r2 = r2.obtainMessage(r1, r0)
            r2.sendToTarget()
            return
    }

    @Override // com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider, java.io.Externalizable
    public void writeExternal(java.io.ObjectOutput r3) throws java.io.IOException {
            r2 = this;
            super.writeExternal(r3)
            int r0 = r2.filterContentType
            r3.writeInt(r0)
            int r0 = r2.filterSubType
            r3.writeInt(r0)
            long r0 = r2.filterId
            r3.writeLong(r0)
            boolean r0 = r2.filterOfflineContent
            r3.writeBoolean(r0)
            boolean r2 = r2.filterFavoriteItems
            r3.writeBoolean(r2)
            return
    }

    @Override // com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider, android.os.Parcelable
    public void writeToParcel(android.os.Parcel r3, int r4) {
            r2 = this;
            super.writeToParcel(r3, r4)
            int r4 = r2.filterContentType
            r3.writeInt(r4)
            int r4 = r2.filterSubType
            r3.writeInt(r4)
            long r0 = r2.filterId
            r3.writeLong(r0)
            boolean r4 = r2.filterOfflineContent
            r3.writeByte(r4)
            java.util.List<M6.d> r4 = r2.filterByEntities
            r3.writeList(r4)
            boolean r2 = r2.filterFavoriteItems
            r3.writeByte(r2)
            return
    }
}
