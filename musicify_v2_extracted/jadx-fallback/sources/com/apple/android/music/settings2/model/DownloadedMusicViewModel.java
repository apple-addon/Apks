package com.apple.android.music.settings2.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000º\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u0000 j2\u00020\u0001:\u0005klmnoB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000b¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\b¢\u0006\u0004\b\u0014\u0010\nJC\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\u0006\u0010\u0016\u001a\u00020\u00152\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00180\u00172\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\b0\u001a¢\u0006\u0004\b\u001e\u0010\u001fJ\u001d\u0010\"\u001a\u00020\b2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001cH\u0002¢\u0006\u0004\b\"\u0010#J\u0010\u0010%\u001a\u00020$H\u0082@¢\u0006\u0004\b%\u0010&J6\u0010-\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020,0+0\u001c2\u0012\u0010*\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020)0(0'H\u0082@¢\u0006\u0004\b-\u0010.J\u0012\u0010/\u001a\u0004\u0018\u00010 H\u0082@¢\u0006\u0004\b/\u0010&J\u0017\u00100\u001a\u00020\u00182\u0006\u0010\u0010\u001a\u00020,H\u0002¢\u0006\u0004\b0\u00101J\u001f\u00103\u001a\u00020\u000f2\u0006\u00102\u001a\u00020\u00182\u0006\u0010\u0010\u001a\u00020,H\u0002¢\u0006\u0004\b3\u00104J\u0019\u00105\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0010\u001a\u00020,H\u0002¢\u0006\u0004\b5\u00101J\u0019\u00106\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0010\u001a\u00020,H\u0002¢\u0006\u0004\b6\u00101J\u0017\u00109\u001a\u00020\u000b2\u0006\u00108\u001a\u000207H\u0002¢\u0006\u0004\b9\u0010:J\u0017\u0010;\u001a\u0002072\u0006\u0010\u0010\u001a\u00020,H\u0002¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020\bH\u0002¢\u0006\u0004\b=\u0010\nJ\u0017\u0010?\u001a\u00020>2\u0006\u0010\u0010\u001a\u00020,H\u0002¢\u0006\u0004\b?\u0010@J\u000f\u0010A\u001a\u00020\bH\u0002¢\u0006\u0004\bA\u0010\nJ\u000f\u0010B\u001a\u00020\bH\u0002¢\u0006\u0004\bB\u0010\nJ\u0017\u0010D\u001a\u00020\b2\u0006\u0010C\u001a\u000207H\u0002¢\u0006\u0004\bD\u0010ER\u0017\u0010G\u001a\u00020F8\u0006¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\bI\u0010JR\u0014\u0010L\u001a\u00020K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u0014\u0010N\u001a\u0002078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u0019\u0010P\u001a\u0004\u0018\u00010\u00188\u0006¢\u0006\f\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010SR\u001a\u0010U\u001a\b\u0012\u0004\u0012\u00020\u00150T8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010VR\u001d\u0010X\u001a\b\u0012\u0004\u0012\u00020\u00150W8\u0006¢\u0006\f\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[R&\u0010\\\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00180\u00170T8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010VR)\u0010\u0019\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00180\u00170W8\u0006¢\u0006\f\n\u0004\b\u0019\u0010Y\u001a\u0004\b]\u0010[R\u0018\u0010_\u001a\u0004\u0018\u00010^8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010`R\"\u0010a\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020,0\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010bR\u0014\u0010d\u001a\u00020c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010eR\u0016\u0010f\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010gR\u0014\u0010h\u001a\u00020\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bh\u0010i¨\u0006p"}, d2 = {"Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", "application", "Landroidx/lifecycle/SavedStateHandle;", "savedStateHandle", "<init>", "(Landroid/app/Application;Landroidx/lifecycle/SavedStateHandle;)V", "", "refresh", "()V", "", "isEditMode", "setEditMode", "(Z)V", "Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$b;", "item", "isSelected", "setSelection", "(Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$b;Z)V", "deleteSelected", "Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;", "currentState", "", "", "artworkUrls", "Lkotlin/Function1;", "onContainerClick", "", "Lcom/apple/android/music/settings2/model/b;", "getPreferenceItems", "(Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;Ljava/util/Map;Loi/l;)Ljava/util/List;", "Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$e;", "sections", "onSectionsLoaded", "(Ljava/util/List;)V", "Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$d;", "querySections", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function0;", "Lzh/m;", "Lcom/apple/android/medialibrary/results/l;", "query", "Lkotlin/Pair;", "Lcom/apple/android/music/model/CollectionItemView;", "rowsOf", "(Loi/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "allDownloadsSection", "keyOf", "(Lcom/apple/android/music/model/CollectionItemView;)Ljava/lang/String;", "key", "toRow", "(Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;)Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$b;", "subtitleOf", "sizeTextOf", "", "contentType", "isContainerType", "(I)Z", "downloadCountOf", "(Lcom/apple/android/music/model/CollectionItemView;)I", "resolveArtwork", "Lcom/apple/android/music/model/ArtworkVariantType;", "artworkVariantOf", "(Lcom/apple/android/music/model/CollectionItemView;)Lcom/apple/android/music/model/ArtworkVariantType;", "selectAll", "clearSelection", "removedCount", "postRemovedSnackBar", "(I)V", "Lja/E0;", "settingsManager", "Lja/E0;", "getSettingsManager", "()Lja/E0;", "", "pageContentId", "J", "pageContentType", "I", "pageTitle", "Ljava/lang/String;", "getPageTitle", "()Ljava/lang/String;", "LQj/j0;", "_state", "LQj/j0;", "LQj/x0;", "state", "LQj/x0;", "getState", "()LQj/x0;", "_artworkUrls", "getArtworkUrls", "LNj/r0;", "artworkJob", "LNj/r0;", "itemsByKey", "Ljava/util/Map;", "Lcom/apple/android/music/library/model/LibraryQueryHelper;", "libraryQueryHelper", "Lcom/apple/android/music/library/model/LibraryQueryHelper;", "isLoading", "Z", "isMainPage", "()Z", "Companion", "a", "b", "e", "c", "d", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DownloadedMusicViewModel extends androidx.lifecycle.AndroidViewModel {
    public static final int $stable = 8;
    private static final java.lang.String ALL_DOWNLOADS_KEY = "all_downloads";
    public static final com.apple.android.music.settings2.model.DownloadedMusicViewModel.a Companion = null;
    private static final java.lang.String DELETE_REASON = "deleteLocalFilesForSelectedItems";
    private static final java.lang.String TAG = "DownloadedMusicViewModel";
    private final Qj.j0<java.util.Map<java.lang.String, java.lang.String>> _artworkUrls;
    private final Qj.j0<com.apple.android.music.settings2.model.DownloadedMusicViewModel.c> _state;
    private Nj.InterfaceC1721r0 artworkJob;
    private final Qj.x0<java.util.Map<java.lang.String, java.lang.String>> artworkUrls;
    private boolean isLoading;
    private java.util.Map<java.lang.String, ? extends com.apple.android.music.model.CollectionItemView> itemsByKey;
    private final com.apple.android.music.library.model.LibraryQueryHelper libraryQueryHelper;
    private final long pageContentId;
    private final int pageContentType;
    private final java.lang.String pageTitle;
    private final p202ja.E0 settingsManager;
    private final Qj.x0<com.apple.android.music.settings2.model.DownloadedMusicViewModel.c> state;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f49715a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.lang.String f49716b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.lang.String f49717c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final java.lang.String f49718d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Sa.M f49719e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f49720f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final boolean f49721g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final boolean f49722h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final int f49723i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final long f49724j;

        public b(java.lang.String r4, java.lang.String r5, java.lang.String r6, java.lang.String r7, Sa.M r8, int r9, boolean r10, int r11, long r12, int r14) {
                r3 = this;
                r0 = r14 & 4
                r1 = 0
                if (r0 == 0) goto L6
                r6 = r1
            L6:
                r0 = r14 & 16
                if (r0 == 0) goto Lb
                r8 = r1
            Lb:
                r0 = r14 & 32
                r1 = 0
                if (r0 == 0) goto L11
                r9 = r1
            L11:
                r0 = r14 & 64
                if (r0 == 0) goto L16
                r10 = r1
            L16:
                r0 = r14 & 128(0x80, float:1.8E-43)
                if (r0 == 0) goto L1c
                r0 = r1
                goto L1d
            L1c:
                r0 = 1
            L1d:
                r2 = r14 & 256(0x100, float:3.59E-43)
                if (r2 == 0) goto L22
                r11 = r1
            L22:
                r14 = r14 & 512(0x200, float:7.17E-43)
                if (r14 == 0) goto L28
                r12 = 0
            L28:
                java.lang.String r14 = "key"
                kotlin.jvm.internal.l.g(r4, r14)
                r3.<init>()
                r3.f49715a = r4
                r3.f49716b = r5
                r3.f49717c = r6
                r3.f49718d = r7
                r3.f49719e = r8
                r3.f49720f = r9
                r3.f49721g = r10
                r3.f49722h = r0
                r3.f49723i = r11
                r3.f49724j = r12
                return
        }

        public final boolean equals(java.lang.Object r6) {
                r5 = this;
                r0 = 1
                if (r5 != r6) goto L4
                return r0
            L4:
                boolean r1 = r6 instanceof com.apple.android.music.settings2.model.DownloadedMusicViewModel.b
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.android.music.settings2.model.DownloadedMusicViewModel$b r6 = (com.apple.android.music.settings2.model.DownloadedMusicViewModel.b) r6
                java.lang.String r1 = r6.f49715a
                java.lang.String r3 = r5.f49715a
                boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
                if (r1 != 0) goto L17
                return r2
            L17:
                java.lang.String r1 = r5.f49716b
                java.lang.String r3 = r6.f49716b
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L22
                return r2
            L22:
                java.lang.String r1 = r5.f49717c
                java.lang.String r3 = r6.f49717c
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L2d
                return r2
            L2d:
                java.lang.String r1 = r5.f49718d
                java.lang.String r3 = r6.f49718d
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L38
                return r2
            L38:
                Sa.M r1 = r5.f49719e
                Sa.M r3 = r6.f49719e
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L43
                return r2
            L43:
                int r1 = r5.f49720f
                int r3 = r6.f49720f
                if (r1 == r3) goto L4a
                return r2
            L4a:
                boolean r1 = r5.f49721g
                boolean r3 = r6.f49721g
                if (r1 == r3) goto L51
                return r2
            L51:
                boolean r1 = r5.f49722h
                boolean r3 = r6.f49722h
                if (r1 == r3) goto L58
                return r2
            L58:
                int r1 = r5.f49723i
                int r3 = r6.f49723i
                if (r1 == r3) goto L5f
                return r2
            L5f:
                long r3 = r5.f49724j
                long r5 = r6.f49724j
                int r5 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r5 == 0) goto L68
                return r2
            L68:
                return r0
        }

        public final int hashCode() {
                r4 = this;
                java.lang.String r0 = r4.f49715a
                int r0 = r0.hashCode()
                r1 = 31
                int r0 = r0 * r1
                java.lang.String r2 = r4.f49716b
                int r0 = J3.C.a(r0, r1, r2)
                r2 = 0
                java.lang.String r3 = r4.f49717c
                if (r3 != 0) goto L16
                r3 = r2
                goto L1a
            L16:
                int r3 = r3.hashCode()
            L1a:
                int r0 = r0 + r3
                int r0 = r0 * r1
                java.lang.String r3 = r4.f49718d
                if (r3 != 0) goto L22
                r3 = r2
                goto L26
            L22:
                int r3 = r3.hashCode()
            L26:
                int r0 = r0 + r3
                int r0 = r0 * r1
                Sa.M r3 = r4.f49719e
                if (r3 != 0) goto L2d
                goto L31
            L2d:
                int r2 = r3.hashCode()
            L31:
                int r0 = r0 + r2
                int r0 = r0 * r1
                int r2 = r4.f49720f
                int r0 = I.W.a(r2, r0, r1)
                boolean r2 = r4.f49721g
                int r0 = F9.j.b(r0, r1, r2)
                boolean r2 = r4.f49722h
                int r0 = F9.j.b(r0, r1, r2)
                int r2 = r4.f49723i
                int r0 = I.W.a(r2, r0, r1)
                long r1 = r4.f49724j
                int r4 = java.lang.Long.hashCode(r1)
                int r4 = r4 + r0
                return r4
        }

        public final java.lang.String toString() {
                r3 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "DownloadedItem(key="
                r0.<init>(r1)
                java.lang.String r1 = r3.f49715a
                r0.append(r1)
                java.lang.String r1 = ", title="
                r0.append(r1)
                java.lang.String r1 = r3.f49716b
                r0.append(r1)
                java.lang.String r1 = ", subtitle="
                r0.append(r1)
                java.lang.String r1 = r3.f49717c
                r0.append(r1)
                java.lang.String r1 = ", sizeText="
                r0.append(r1)
                java.lang.String r1 = r3.f49718d
                r0.append(r1)
                java.lang.String r1 = ", artwork="
                r0.append(r1)
                Sa.M r1 = r3.f49719e
                r0.append(r1)
                java.lang.String r1 = ", downloadCount="
                r0.append(r1)
                int r1 = r3.f49720f
                r0.append(r1)
                java.lang.String r1 = ", isContainer="
                r0.append(r1)
                boolean r1 = r3.f49721g
                r0.append(r1)
                java.lang.String r1 = ", isAllDownloads="
                r0.append(r1)
                boolean r1 = r3.f49722h
                r0.append(r1)
                java.lang.String r1 = ", childContentType="
                r0.append(r1)
                int r1 = r3.f49723i
                r0.append(r1)
                java.lang.String r1 = ", childContentId="
                r0.append(r1)
                long r1 = r3.f49724j
                java.lang.String r3 = ")"
                java.lang.String r3 = F9.k.b(r1, r3, r0)
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.util.List<com.apple.android.music.settings2.model.DownloadedMusicViewModel.e> f49725a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f49726b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.util.Set<java.lang.String> f49727c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f49728d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f49729e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final boolean f49730f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final boolean f49731g;

        public c() {
                r1 = this;
                r0 = 0
                r1.<init>(r0)
                return
        }

        public /* synthetic */ c(int r9) {
                r8 = this;
                bi.z r3 = p042bi.z.f36260a
                r7 = 0
                r1 = 0
                r2 = 0
                r4 = 0
                r5 = 0
                r6 = 0
                r0 = r8
                r0.<init>(r1, r2, r3, r4, r5, r6, r7)
                return
        }

        public c(java.util.List<com.apple.android.music.settings2.model.DownloadedMusicViewModel.e> r1, boolean r2, java.util.Set<java.lang.String> r3, boolean r4, boolean r5, boolean r6, boolean r7) {
                r0 = this;
                r0.<init>()
                r0.f49725a = r1
                r0.f49726b = r2
                r0.f49727c = r3
                r0.f49728d = r4
                r0.f49729e = r5
                r0.f49730f = r6
                r0.f49731g = r7
                return
        }

        public static com.apple.android.music.settings2.model.DownloadedMusicViewModel.c a(com.apple.android.music.settings2.model.DownloadedMusicViewModel.c r8, java.util.List r9, boolean r10, java.util.Set r11, boolean r12, boolean r13, boolean r14, boolean r15, int r16) {
                r0 = r16 & 1
                if (r0 == 0) goto L6
                java.util.List<com.apple.android.music.settings2.model.DownloadedMusicViewModel$e> r9 = r8.f49725a
            L6:
                r1 = r9
                r9 = r16 & 2
                if (r9 == 0) goto Ld
                boolean r10 = r8.f49726b
            Ld:
                r2 = r10
                r9 = r16 & 4
                if (r9 == 0) goto L14
                java.util.Set<java.lang.String> r11 = r8.f49727c
            L14:
                r3 = r11
                r9 = r16 & 8
                if (r9 == 0) goto L1b
                boolean r12 = r8.f49728d
            L1b:
                r4 = r12
                r9 = r16 & 16
                if (r9 == 0) goto L22
                boolean r13 = r8.f49729e
            L22:
                r5 = r13
                r9 = r16 & 32
                if (r9 == 0) goto L29
                boolean r14 = r8.f49730f
            L29:
                r6 = r14
                r9 = r16 & 64
                if (r9 == 0) goto L30
                boolean r15 = r8.f49731g
            L30:
                r7 = r15
                r8.getClass()
                java.lang.String r8 = "selectedKeys"
                kotlin.jvm.internal.l.g(r3, r8)
                com.apple.android.music.settings2.model.DownloadedMusicViewModel$c r0 = new com.apple.android.music.settings2.model.DownloadedMusicViewModel$c
                r0.<init>(r1, r2, r3, r4, r5, r6, r7)
                return r0
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof com.apple.android.music.settings2.model.DownloadedMusicViewModel.c
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.android.music.settings2.model.DownloadedMusicViewModel$c r5 = (com.apple.android.music.settings2.model.DownloadedMusicViewModel.c) r5
                java.util.List<com.apple.android.music.settings2.model.DownloadedMusicViewModel$e> r1 = r5.f49725a
                java.util.List<com.apple.android.music.settings2.model.DownloadedMusicViewModel$e> r3 = r4.f49725a
                boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
                if (r1 != 0) goto L17
                return r2
            L17:
                boolean r1 = r4.f49726b
                boolean r3 = r5.f49726b
                if (r1 == r3) goto L1e
                return r2
            L1e:
                java.util.Set<java.lang.String> r1 = r4.f49727c
                java.util.Set<java.lang.String> r3 = r5.f49727c
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L29
                return r2
            L29:
                boolean r1 = r4.f49728d
                boolean r3 = r5.f49728d
                if (r1 == r3) goto L30
                return r2
            L30:
                boolean r1 = r4.f49729e
                boolean r3 = r5.f49729e
                if (r1 == r3) goto L37
                return r2
            L37:
                boolean r1 = r4.f49730f
                boolean r3 = r5.f49730f
                if (r1 == r3) goto L3e
                return r2
            L3e:
                boolean r4 = r4.f49731g
                boolean r5 = r5.f49731g
                if (r4 == r5) goto L45
                return r2
            L45:
                return r0
        }

        public final int hashCode() {
                r3 = this;
                java.util.List<com.apple.android.music.settings2.model.DownloadedMusicViewModel$e> r0 = r3.f49725a
                if (r0 != 0) goto L6
                r0 = 0
                goto La
            L6:
                int r0 = r0.hashCode()
            La:
                r1 = 31
                int r0 = r0 * r1
                boolean r2 = r3.f49726b
                int r0 = F9.j.b(r0, r1, r2)
                java.util.Set<java.lang.String> r2 = r3.f49727c
                int r2 = r2.hashCode()
                int r2 = r2 + r0
                int r2 = r2 * r1
                boolean r0 = r3.f49728d
                int r0 = F9.j.b(r2, r1, r0)
                boolean r2 = r3.f49729e
                int r0 = F9.j.b(r0, r1, r2)
                boolean r2 = r3.f49730f
                int r0 = F9.j.b(r0, r1, r2)
                boolean r3 = r3.f49731g
                int r3 = java.lang.Boolean.hashCode(r3)
                int r3 = r3 + r0
                return r3
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "DownloadedMusicUiState(sections="
                r0.<init>(r1)
                java.util.List<com.apple.android.music.settings2.model.DownloadedMusicViewModel$e> r1 = r2.f49725a
                r0.append(r1)
                java.lang.String r1 = ", isEditMode="
                r0.append(r1)
                boolean r1 = r2.f49726b
                r0.append(r1)
                java.lang.String r1 = ", selectedKeys="
                r0.append(r1)
                java.util.Set<java.lang.String> r1 = r2.f49727c
                r0.append(r1)
                java.lang.String r1 = ", isSelectAll="
                r0.append(r1)
                boolean r1 = r2.f49728d
                r0.append(r1)
                java.lang.String r1 = ", isDeleting="
                r0.append(r1)
                boolean r1 = r2.f49729e
                r0.append(r1)
                java.lang.String r1 = ", isEmptyDialogShown="
                r0.append(r1)
                boolean r1 = r2.f49730f
                r0.append(r1)
                java.lang.String r1 = ", isFinished="
                r0.append(r1)
                boolean r2 = r2.f49731g
                java.lang.String r1 = ")"
                java.lang.String r2 = J3.C1340h.b(r0, r2, r1)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.util.List<com.apple.android.music.settings2.model.DownloadedMusicViewModel.e> f49732a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.util.Map<java.lang.String, com.apple.android.music.model.CollectionItemView> f49733b;

        public d() {
                r1 = this;
                r0 = 0
                r1.<init>(r0)
                return
        }

        public /* synthetic */ d(int r2) {
                r1 = this;
                bi.x r2 = p042bi.x.f36258a
                bi.y r0 = p042bi.y.f36259a
                r1.<init>(r2, r0)
                return
        }

        public d(java.util.List<com.apple.android.music.settings2.model.DownloadedMusicViewModel.e> r2, java.util.Map<java.lang.String, ? extends com.apple.android.music.model.CollectionItemView> r3) {
                r1 = this;
                java.lang.String r0 = "sections"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "libraryRows"
                kotlin.jvm.internal.l.g(r3, r0)
                r1.<init>()
                r1.f49732a = r2
                r1.f49733b = r3
                return
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof com.apple.android.music.settings2.model.DownloadedMusicViewModel.d
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.android.music.settings2.model.DownloadedMusicViewModel$d r5 = (com.apple.android.music.settings2.model.DownloadedMusicViewModel.d) r5
                java.util.List<com.apple.android.music.settings2.model.DownloadedMusicViewModel$e> r1 = r5.f49732a
                java.util.List<com.apple.android.music.settings2.model.DownloadedMusicViewModel$e> r3 = r4.f49732a
                boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
                if (r1 != 0) goto L17
                return r2
            L17:
                java.util.Map<java.lang.String, com.apple.android.music.model.CollectionItemView> r4 = r4.f49733b
                java.util.Map<java.lang.String, com.apple.android.music.model.CollectionItemView> r5 = r5.f49733b
                boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
                if (r4 != 0) goto L22
                return r2
            L22:
                return r0
        }

        public final int hashCode() {
                r1 = this;
                java.util.List<com.apple.android.music.settings2.model.DownloadedMusicViewModel$e> r0 = r1.f49732a
                int r0 = r0.hashCode()
                int r0 = r0 * 31
                java.util.Map<java.lang.String, com.apple.android.music.model.CollectionItemView> r1 = r1.f49733b
                int r1 = r1.hashCode()
                int r1 = r1 + r0
                return r1
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "QueryResult(sections="
                r0.<init>(r1)
                java.util.List<com.apple.android.music.settings2.model.DownloadedMusicViewModel$e> r1 = r2.f49732a
                r0.append(r1)
                java.lang.String r1 = ", libraryRows="
                r0.append(r1)
                java.util.Map<java.lang.String, com.apple.android.music.model.CollectionItemView> r2 = r2.f49733b
                r0.append(r2)
                java.lang.String r2 = ")"
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f49734a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.util.List<com.apple.android.music.settings2.model.DownloadedMusicViewModel.b> f49735b;

        public e(java.lang.String r2, java.util.List<com.apple.android.music.settings2.model.DownloadedMusicViewModel.b> r3) {
                r1 = this;
                java.lang.String r0 = "title"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.f49734a = r2
                r1.f49735b = r3
                return
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof com.apple.android.music.settings2.model.DownloadedMusicViewModel.e
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.android.music.settings2.model.DownloadedMusicViewModel$e r5 = (com.apple.android.music.settings2.model.DownloadedMusicViewModel.e) r5
                java.lang.String r1 = r5.f49734a
                java.lang.String r3 = r4.f49734a
                boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
                if (r1 != 0) goto L17
                return r2
            L17:
                java.util.List<com.apple.android.music.settings2.model.DownloadedMusicViewModel$b> r4 = r4.f49735b
                java.util.List<com.apple.android.music.settings2.model.DownloadedMusicViewModel$b> r5 = r5.f49735b
                boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
                if (r4 != 0) goto L22
                return r2
            L22:
                return r0
        }

        public final int hashCode() {
                r1 = this;
                java.lang.String r0 = r1.f49734a
                int r0 = r0.hashCode()
                int r0 = r0 * 31
                java.util.List<com.apple.android.music.settings2.model.DownloadedMusicViewModel$b> r1 = r1.f49735b
                int r1 = r1.hashCode()
                int r1 = r1 + r0
                return r1
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Section(title="
                r0.<init>(r1)
                java.lang.String r1 = r2.f49734a
                r0.append(r1)
                java.lang.String r1 = ", items="
                r0.append(r1)
                java.util.List<com.apple.android.music.settings2.model.DownloadedMusicViewModel$b> r2 = r2.f49735b
                r0.append(r2)
                java.lang.String r2 = ")"
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.model.DownloadedMusicViewModel", f = "DownloadedMusicViewModel.kt", l = {325}, m = "allDownloadsSection")
    public static final class f extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.apple.android.music.settings2.model.DownloadedMusicViewModel f49736a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f49737b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.settings2.model.DownloadedMusicViewModel f49738c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f49739d;

        public f(com.apple.android.music.settings2.model.DownloadedMusicViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.settings2.model.DownloadedMusicViewModel.f> r2) {
                r0 = this;
                r0.f49738c = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f49737b = r2
                int r2 = r1.f49739d
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f49739d = r2
                com.apple.android.music.settings2.model.DownloadedMusicViewModel r2 = r1.f49738c
                java.lang.Object r1 = com.apple.android.music.settings2.model.DownloadedMusicViewModel.access$allDownloadsSection(r2, r1)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.model.DownloadedMusicViewModel$deleteSelected$2", f = "DownloadedMusicViewModel.kt", l = {562}, m = "invokeSuspend")
    public static final class g extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49740a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.settings2.model.DownloadedMusicViewModel f49741b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f49742c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ boolean f49743d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ java.util.ArrayList f49744e;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.settings2.model.DownloadedMusicViewModel$deleteSelected$2$didRun$1", f = "DownloadedMusicViewModel.kt", l = {571, 574}, m = "invokeSuspend")
        public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super java.lang.Boolean>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public android.content.Context f49745a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f49746b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.settings2.model.DownloadedMusicViewModel f49747c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ boolean f49748d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final /* synthetic */ java.util.ArrayList f49749e;

            public a(com.apple.android.music.settings2.model.DownloadedMusicViewModel r1, boolean r2, java.util.ArrayList r3, kotlin.coroutines.Continuation r4) {
                    r0 = this;
                    r0.f49747c = r1
                    r0.f49748d = r2
                    r0.f49749e = r3
                    r1 = 2
                    r0.<init>(r1, r4)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                    r2 = this;
                    com.apple.android.music.settings2.model.DownloadedMusicViewModel$g$a r3 = new com.apple.android.music.settings2.model.DownloadedMusicViewModel$g$a
                    java.util.ArrayList r0 = r2.f49749e
                    com.apple.android.music.settings2.model.DownloadedMusicViewModel r1 = r2.f49747c
                    boolean r2 = r2.f49748d
                    r3.<init>(r1, r2, r0, r4)
                    return r3
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super java.lang.Boolean> r2) {
                    r0 = this;
                    Nj.G r1 = (Nj.G) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    com.apple.android.music.settings2.model.DownloadedMusicViewModel$g$a r0 = (com.apple.android.music.settings2.model.DownloadedMusicViewModel.g.a) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r12) {
                    r11 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r1 = r11.f49746b
                    java.util.ArrayList r2 = r11.f49749e
                    r3 = 2
                    r4 = 1
                    if (r1 == 0) goto L23
                    if (r1 == r4) goto L1d
                    if (r1 != r3) goto L15
                    android.content.Context r11 = r11.f49745a
                    p020ai.r.b(r12)     // Catch: java.lang.Exception -> L8d java.util.concurrent.CancellationException -> L96
                    r5 = r11
                    goto L6b
                L15:
                    java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                    java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                    r11.<init>(r12)
                    throw r11
                L1d:
                    android.content.Context r11 = r11.f49745a
                    p020ai.r.b(r12)     // Catch: java.lang.Exception -> L8d java.util.concurrent.CancellationException -> L96
                    goto L52
                L23:
                    p020ai.r.b(r12)
                    com.apple.android.medialibrary.library.MediaLibrary r12 = com.apple.android.medialibrary.library.a.d0()
                    if (r12 != 0) goto L32
                    com.apple.android.music.settings2.model.DownloadedMusicViewModel.access$getTAG$cp()
                    java.lang.Boolean r11 = java.lang.Boolean.FALSE
                    return r11
                L32:
                    com.apple.android.music.settings2.model.DownloadedMusicViewModel r1 = r11.f49747c
                    android.app.Application r1 = r1.getApplication()
                    android.content.Context r1 = r1.getApplicationContext()
                    boolean r5 = r11.f49748d     // Catch: java.lang.Exception -> L8d java.util.concurrent.CancellationException -> L96
                    if (r5 == 0) goto L59
                    com.apple.android.medialibrary.library.a r12 = (com.apple.android.medialibrary.library.a) r12     // Catch: java.lang.Exception -> L8d java.util.concurrent.CancellationException -> L96
                    zh.m r12 = r12.W()     // Catch: java.lang.Exception -> L8d java.util.concurrent.CancellationException -> L96
                    r11.f49745a = r1     // Catch: java.lang.Exception -> L8d java.util.concurrent.CancellationException -> L96
                    r11.f49746b = r4     // Catch: java.lang.Exception -> L8d java.util.concurrent.CancellationException -> L96
                    java.lang.Object r11 = com.apple.android.music.utils.P0.a(r12, r11)     // Catch: java.lang.Exception -> L8d java.util.concurrent.CancellationException -> L96
                    if (r11 != r0) goto L51
                    goto L69
                L51:
                    r11 = r1
                L52:
                    kotlin.jvm.internal.l.d(r11)     // Catch: java.lang.Exception -> L8d java.util.concurrent.CancellationException -> L96
                    p379s8.j.a(r11)     // Catch: java.lang.Exception -> L8d java.util.concurrent.CancellationException -> L96
                    goto L91
                L59:
                    com.apple.android.medialibrary.library.a r12 = (com.apple.android.medialibrary.library.a) r12     // Catch: java.lang.Exception -> L8d java.util.concurrent.CancellationException -> L96
                    zh.m r12 = r12.X(r2)     // Catch: java.lang.Exception -> L8d java.util.concurrent.CancellationException -> L96
                    r11.f49745a = r1     // Catch: java.lang.Exception -> L8d java.util.concurrent.CancellationException -> L96
                    r11.f49746b = r3     // Catch: java.lang.Exception -> L8d java.util.concurrent.CancellationException -> L96
                    java.lang.Object r11 = com.apple.android.music.utils.P0.a(r12, r11)     // Catch: java.lang.Exception -> L8d java.util.concurrent.CancellationException -> L96
                    if (r11 != r0) goto L6a
                L69:
                    return r0
                L6a:
                    r5 = r1
                L6b:
                    java.util.Iterator r11 = r2.iterator()     // Catch: java.lang.Exception -> L8d java.util.concurrent.CancellationException -> L96
                L6f:
                    boolean r12 = r11.hasNext()     // Catch: java.lang.Exception -> L8d java.util.concurrent.CancellationException -> L96
                    if (r12 == 0) goto L91
                    java.lang.Object r12 = r11.next()     // Catch: java.lang.Exception -> L8d java.util.concurrent.CancellationException -> L96
                    com.apple.android.music.model.CollectionItemView r12 = (com.apple.android.music.model.CollectionItemView) r12     // Catch: java.lang.Exception -> L8d java.util.concurrent.CancellationException -> L96
                    kotlin.jvm.internal.l.d(r5)     // Catch: java.lang.Exception -> L8d java.util.concurrent.CancellationException -> L96
                    long r6 = r12.getPersistentId()     // Catch: java.lang.Exception -> L8d java.util.concurrent.CancellationException -> L96
                    int r8 = r12.getContentType()     // Catch: java.lang.Exception -> L8d java.util.concurrent.CancellationException -> L96
                    java.lang.String r9 = "deleteLocalFilesForSelectedItems"
                    r10 = 0
                    p379s8.j.b(r5, r6, r8, r9, r10)     // Catch: java.lang.Exception -> L8d java.util.concurrent.CancellationException -> L96
                    goto L6f
                L8d:
                    com.apple.android.music.settings2.model.DownloadedMusicViewModel.access$getTAG$cp()
                    r4 = 0
                L91:
                    java.lang.Boolean r11 = java.lang.Boolean.valueOf(r4)
                    return r11
                L96:
                    r0 = move-exception
                    r11 = r0
                    throw r11
            }
        }

        public g(com.apple.android.music.settings2.model.DownloadedMusicViewModel r1, int r2, boolean r3, java.util.ArrayList r4, kotlin.coroutines.Continuation r5) {
                r0 = this;
                r0.f49741b = r1
                r0.f49742c = r2
                r0.f49743d = r3
                r0.f49744e = r4
                r1 = 2
                r0.<init>(r1, r5)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
                r6 = this;
                com.apple.android.music.settings2.model.DownloadedMusicViewModel$g r0 = new com.apple.android.music.settings2.model.DownloadedMusicViewModel$g
                java.util.ArrayList r4 = r6.f49744e
                com.apple.android.music.settings2.model.DownloadedMusicViewModel r1 = r6.f49741b
                int r2 = r6.f49742c
                boolean r3 = r6.f49743d
                r5 = r8
                r0.<init>(r1, r2, r3, r4, r5)
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.settings2.model.DownloadedMusicViewModel$g r0 = (com.apple.android.music.settings2.model.DownloadedMusicViewModel.g) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
                r12 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r12.f49740a
                com.apple.android.music.settings2.model.DownloadedMusicViewModel r2 = r12.f49741b
                r3 = 1
                if (r1 == 0) goto L17
                if (r1 != r3) goto Lf
                p020ai.r.b(r13)
                goto L31
            Lf:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r13)
                throw r12
            L17:
                p020ai.r.b(r13)
                Xj.c r13 = Nj.Y.f13596a
                Xj.b r13 = Xj.b.f26480b
                com.apple.android.music.settings2.model.DownloadedMusicViewModel$g$a r1 = new com.apple.android.music.settings2.model.DownloadedMusicViewModel$g$a
                java.util.ArrayList r4 = r12.f49744e
                r5 = 0
                boolean r6 = r12.f49743d
                r1.<init>(r2, r6, r4, r5)
                r12.f49740a = r3
                java.lang.Object r13 = Nj.C1699g.f(r13, r1, r12)
                if (r13 != r0) goto L31
                return r0
            L31:
                java.lang.Boolean r13 = (java.lang.Boolean) r13
                boolean r13 = r13.booleanValue()
                Qj.j0 r0 = com.apple.android.music.settings2.model.DownloadedMusicViewModel.access$get_state$p(r2)
            L3b:
                java.lang.Object r1 = r0.getValue()
                r3 = r1
                com.apple.android.music.settings2.model.DownloadedMusicViewModel$c r3 = (com.apple.android.music.settings2.model.DownloadedMusicViewModel.c) r3
                bi.z r6 = p042bi.z.f36260a
                r9 = 0
                r10 = 0
                r4 = 0
                r5 = 0
                r7 = 0
                r8 = 0
                r11 = 97
                com.apple.android.music.settings2.model.DownloadedMusicViewModel$c r3 = com.apple.android.music.settings2.model.DownloadedMusicViewModel.c.a(r3, r4, r5, r6, r7, r8, r9, r10, r11)
                boolean r1 = r0.compareAndSet(r1, r3)
                if (r1 == 0) goto L3b
                if (r13 == 0) goto L5d
                int r12 = r12.f49742c
                com.apple.android.music.settings2.model.DownloadedMusicViewModel.access$postRemovedSnackBar(r2, r12)
            L5d:
                r2.refresh()
                kotlin.Unit r12 = kotlin.Unit.f62964a
                return r12
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.model.DownloadedMusicViewModel", f = "DownloadedMusicViewModel.kt", l = {263, 264, 267, 270, 276, 279, 285}, m = "querySections")
    public static final class h extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public java.lang.Object f49750a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public java.lang.Object f49751b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public java.util.LinkedHashMap f49752c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public java.util.List f49753d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f49754e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.settings2.model.DownloadedMusicViewModel f49755f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f49756g;

        public h(com.apple.android.music.settings2.model.DownloadedMusicViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.settings2.model.DownloadedMusicViewModel.h> r2) {
                r0 = this;
                r0.f49755f = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f49754e = r2
                int r2 = r1.f49756g
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f49756g = r2
                com.apple.android.music.settings2.model.DownloadedMusicViewModel r2 = r1.f49755f
                java.lang.Object r1 = com.apple.android.music.settings2.model.DownloadedMusicViewModel.access$querySections(r2, r1)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.model.DownloadedMusicViewModel", f = "DownloadedMusicViewModel.kt", l = {255}, m = "querySections$addSection")
    public static final class i extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.apple.android.music.settings2.model.DownloadedMusicViewModel f49757a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public java.util.List f49758b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public java.util.LinkedHashMap f49759c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public java.lang.String f49760d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f49761e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f49762f;

        public i() {
                r0 = this;
                r0 = 0
                throw r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                r6.f49761e = r7
                int r7 = r6.f49762f
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r7 = r7 | r0
                r6.f49762f = r7
                r3 = 0
                r4 = 0
                r0 = 0
                r1 = 0
                r2 = 0
                r5 = r6
                java.lang.Object r6 = com.apple.android.music.settings2.model.DownloadedMusicViewModel.access$querySections$addSection(r0, r1, r2, r3, r4, r5)
                return r6
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.model.DownloadedMusicViewModel$refresh$1", f = "DownloadedMusicViewModel.kt", l = {195}, m = "invokeSuspend")
    public static final class j extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49763a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.settings2.model.DownloadedMusicViewModel f49764b;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.settings2.model.DownloadedMusicViewModel$refresh$1$queried$1", f = "DownloadedMusicViewModel.kt", l = {195}, m = "invokeSuspend")
        public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super com.apple.android.music.settings2.model.DownloadedMusicViewModel.d>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f49765a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.settings2.model.DownloadedMusicViewModel f49766b;

            public a(com.apple.android.music.settings2.model.DownloadedMusicViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.settings2.model.DownloadedMusicViewModel.j.a> r2) {
                    r0 = this;
                    r0.f49766b = r1
                    r1 = 2
                    r0.<init>(r1, r2)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                    r0 = this;
                    com.apple.android.music.settings2.model.DownloadedMusicViewModel$j$a r1 = new com.apple.android.music.settings2.model.DownloadedMusicViewModel$j$a
                    com.apple.android.music.settings2.model.DownloadedMusicViewModel r0 = r0.f49766b
                    r1.<init>(r0, r2)
                    return r1
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super com.apple.android.music.settings2.model.DownloadedMusicViewModel.d> r2) {
                    r0 = this;
                    Nj.G r1 = (Nj.G) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    com.apple.android.music.settings2.model.DownloadedMusicViewModel$j$a r0 = (com.apple.android.music.settings2.model.DownloadedMusicViewModel.j.a) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                    r3 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r1 = r3.f49765a
                    r2 = 1
                    if (r1 == 0) goto L15
                    if (r1 != r2) goto Ld
                    p020ai.r.b(r4)
                    return r4
                Ld:
                    java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                    java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                    r3.<init>(r4)
                    throw r3
                L15:
                    p020ai.r.b(r4)
                    r3.f49765a = r2
                    com.apple.android.music.settings2.model.DownloadedMusicViewModel r4 = r3.f49766b
                    java.lang.Object r3 = com.apple.android.music.settings2.model.DownloadedMusicViewModel.access$querySections(r4, r3)
                    if (r3 != r0) goto L23
                    return r0
                L23:
                    return r3
            }
        }

        public j(com.apple.android.music.settings2.model.DownloadedMusicViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.settings2.model.DownloadedMusicViewModel.j> r2) {
                r0 = this;
                r0.f49764b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.settings2.model.DownloadedMusicViewModel$j r1 = new com.apple.android.music.settings2.model.DownloadedMusicViewModel$j
                com.apple.android.music.settings2.model.DownloadedMusicViewModel r0 = r0.f49764b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.settings2.model.DownloadedMusicViewModel$j r0 = (com.apple.android.music.settings2.model.DownloadedMusicViewModel.j) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r6.f49763a
                com.apple.android.music.settings2.model.DownloadedMusicViewModel r2 = r6.f49764b
                r3 = 1
                r4 = 0
                if (r1 == 0) goto L1c
                if (r1 != r3) goto L14
                p020ai.r.b(r7)     // Catch: java.lang.Throwable -> L10 java.util.concurrent.CancellationException -> L12 java.lang.Exception -> L45
                goto L32
            L10:
                r6 = move-exception
                goto L52
            L12:
                r6 = move-exception
                goto L51
            L14:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L1c:
                p020ai.r.b(r7)
                Xj.c r7 = Nj.Y.f13596a     // Catch: java.lang.Throwable -> L10 java.util.concurrent.CancellationException -> L12 java.lang.Exception -> L45
                Xj.b r7 = Xj.b.f26480b     // Catch: java.lang.Throwable -> L10 java.util.concurrent.CancellationException -> L12 java.lang.Exception -> L45
                com.apple.android.music.settings2.model.DownloadedMusicViewModel$j$a r1 = new com.apple.android.music.settings2.model.DownloadedMusicViewModel$j$a     // Catch: java.lang.Throwable -> L10 java.util.concurrent.CancellationException -> L12 java.lang.Exception -> L45
                r5 = 0
                r1.<init>(r2, r5)     // Catch: java.lang.Throwable -> L10 java.util.concurrent.CancellationException -> L12 java.lang.Exception -> L45
                r6.f49763a = r3     // Catch: java.lang.Throwable -> L10 java.util.concurrent.CancellationException -> L12 java.lang.Exception -> L45
                java.lang.Object r7 = Nj.C1699g.f(r7, r1, r6)     // Catch: java.lang.Throwable -> L10 java.util.concurrent.CancellationException -> L12 java.lang.Exception -> L45
                if (r7 != r0) goto L32
                return r0
            L32:
                com.apple.android.music.settings2.model.DownloadedMusicViewModel$d r7 = (com.apple.android.music.settings2.model.DownloadedMusicViewModel.d) r7     // Catch: java.lang.Throwable -> L10 java.util.concurrent.CancellationException -> L12 java.lang.Exception -> L45
                java.util.Map<java.lang.String, com.apple.android.music.model.CollectionItemView> r6 = r7.f49733b     // Catch: java.lang.Throwable -> L10 java.util.concurrent.CancellationException -> L12 java.lang.Exception -> L45
                com.apple.android.music.settings2.model.DownloadedMusicViewModel.access$setItemsByKey$p(r2, r6)     // Catch: java.lang.Throwable -> L10 java.util.concurrent.CancellationException -> L12 java.lang.Exception -> L45
                java.util.List<com.apple.android.music.settings2.model.DownloadedMusicViewModel$e> r6 = r7.f49732a     // Catch: java.lang.Throwable -> L10 java.util.concurrent.CancellationException -> L12 java.lang.Exception -> L45
                com.apple.android.music.settings2.model.DownloadedMusicViewModel.access$onSectionsLoaded(r2, r6)     // Catch: java.lang.Throwable -> L10 java.util.concurrent.CancellationException -> L12 java.lang.Exception -> L45
                com.apple.android.music.settings2.model.DownloadedMusicViewModel.access$resolveArtwork(r2)     // Catch: java.lang.Throwable -> L10 java.util.concurrent.CancellationException -> L12 java.lang.Exception -> L45
            L41:
                com.apple.android.music.settings2.model.DownloadedMusicViewModel.access$setLoading$p(r2, r4)
                goto L4e
            L45:
                com.apple.android.music.settings2.model.DownloadedMusicViewModel.access$getTAG$cp()     // Catch: java.lang.Throwable -> L10
                bi.x r6 = p042bi.x.f36258a     // Catch: java.lang.Throwable -> L10
                com.apple.android.music.settings2.model.DownloadedMusicViewModel.access$onSectionsLoaded(r2, r6)     // Catch: java.lang.Throwable -> L10
                goto L41
            L4e:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
            L51:
                throw r6     // Catch: java.lang.Throwable -> L10
            L52:
                com.apple.android.music.settings2.model.DownloadedMusicViewModel.access$setLoading$p(r2, r4)
                throw r6
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.model.DownloadedMusicViewModel$resolveArtwork$2", f = "DownloadedMusicViewModel.kt", l = {471}, m = "invokeSuspend")
    public static final class k extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49767a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.util.Map<java.lang.String, com.apple.android.music.model.CollectionItemView> f49768b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.settings2.model.DownloadedMusicViewModel f49769c;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements Qj.InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.settings2.model.DownloadedMusicViewModel f49770a;

            public a(com.apple.android.music.settings2.model.DownloadedMusicViewModel r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f49770a = r1
                    return
            }

            @Override // Qj.InterfaceC1833h
            public final java.lang.Object emit(java.lang.Object r4, kotlin.coroutines.Continuation r5) {
                    r3 = this;
                    kotlin.Pair r4 = (kotlin.Pair) r4
                    java.lang.Object r5 = r4.component1()
                    java.lang.String r5 = (java.lang.String) r5
                    java.lang.Object r4 = r4.component2()
                    java.lang.String r4 = (java.lang.String) r4
                    com.apple.android.music.settings2.model.DownloadedMusicViewModel r3 = r3.f49770a
                    Qj.j0 r3 = com.apple.android.music.settings2.model.DownloadedMusicViewModel.access$get_artworkUrls$p(r3)
                L14:
                    java.lang.Object r0 = r3.getValue()
                    r1 = r0
                    java.util.Map r1 = (java.util.Map) r1
                    kotlin.Pair r2 = new kotlin.Pair
                    r2.<init>(r5, r4)
                    java.util.Map r1 = p042bi.H.w(r1, r2)
                    boolean r0 = r3.compareAndSet(r0, r1)
                    if (r0 == 0) goto L14
                    kotlin.Unit r3 = kotlin.Unit.f62964a
                    return r3
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class b implements Qj.InterfaceC1832g<kotlin.Pair<? extends java.lang.String, ? extends java.lang.String>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Qj.InterfaceC1832g f49771a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ java.lang.String f49772b;

            /* JADX INFO: compiled from: MusicApp */
            public static final class a<T> implements Qj.InterfaceC1833h {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ Qj.InterfaceC1833h f49773a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ java.lang.String f49774b;

                /* JADX INFO: renamed from: com.apple.android.music.settings2.model.DownloadedMusicViewModel$k$b$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: MusicApp */
                @p150gi.e(c = "com.apple.android.music.settings2.model.DownloadedMusicViewModel$resolveArtwork$2$invokeSuspend$lambda$3$$inlined$mapNotNull$1$2", f = "DownloadedMusicViewModel.kt", l = {53}, m = "emit")
                public static final class C0589a extends p150gi.c {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public /* synthetic */ java.lang.Object f49775a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public int f49776b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    public final /* synthetic */ com.apple.android.music.settings2.model.DownloadedMusicViewModel.k.b.a f49777c;

                    public C0589a(com.apple.android.music.settings2.model.DownloadedMusicViewModel.k.b.a r1, kotlin.coroutines.Continuation r2) {
                            r0 = this;
                            r0.f49777c = r1
                            r0.<init>(r2)
                            return
                    }

                    @Override // p150gi.a
                    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                            r1 = this;
                            r1.f49775a = r2
                            int r2 = r1.f49776b
                            r0 = -2147483648(0xffffffff80000000, float:-0.0)
                            r2 = r2 | r0
                            r1.f49776b = r2
                            com.apple.android.music.settings2.model.DownloadedMusicViewModel$k$b$a r2 = r1.f49777c
                            r0 = 0
                            java.lang.Object r1 = r2.emit(r0, r1)
                            return r1
                    }
                }

                public a(Qj.InterfaceC1833h r1, java.lang.String r2) {
                        r0 = this;
                        r0.<init>()
                        r0.f49773a = r1
                        r0.f49774b = r2
                        return
                }

                @Override // Qj.InterfaceC1833h
                public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                        r4 = this;
                        boolean r0 = r6 instanceof com.apple.android.music.settings2.model.DownloadedMusicViewModel.k.b.a.C0589a
                        if (r0 == 0) goto L13
                        r0 = r6
                        com.apple.android.music.settings2.model.DownloadedMusicViewModel$k$b$a$a r0 = (com.apple.android.music.settings2.model.DownloadedMusicViewModel.k.b.a.C0589a) r0
                        int r1 = r0.f49776b
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.f49776b = r1
                        goto L18
                    L13:
                        com.apple.android.music.settings2.model.DownloadedMusicViewModel$k$b$a$a r0 = new com.apple.android.music.settings2.model.DownloadedMusicViewModel$k$b$a$a
                        r0.<init>(r4, r6)
                    L18:
                        java.lang.Object r6 = r0.f49775a
                        fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                        int r2 = r0.f49776b
                        r3 = 1
                        if (r2 == 0) goto L2f
                        if (r2 != r3) goto L27
                        p020ai.r.b(r6)
                        goto L5d
                    L27:
                        java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                        java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                        r4.<init>(r5)
                        throw r4
                    L2f:
                        p020ai.r.b(r6)
                        java.lang.String[] r5 = (java.lang.String[]) r5
                        r6 = 0
                        if (r5 == 0) goto L50
                        java.lang.Object r5 = p042bi.n.S(r5)
                        java.lang.String r5 = (java.lang.String) r5
                        if (r5 == 0) goto L50
                        int r2 = r5.length()
                        if (r2 <= 0) goto L46
                        goto L47
                    L46:
                        r5 = r6
                    L47:
                        if (r5 == 0) goto L50
                        kotlin.Pair r6 = new kotlin.Pair
                        java.lang.String r2 = r4.f49774b
                        r6.<init>(r2, r5)
                    L50:
                        if (r6 == 0) goto L5d
                        r0.f49776b = r3
                        Qj.h r4 = r4.f49773a
                        java.lang.Object r4 = r4.emit(r6, r0)
                        if (r4 != r1) goto L5d
                        return r1
                    L5d:
                        kotlin.Unit r4 = kotlin.Unit.f62964a
                        return r4
                }
            }

            public b(Qj.InterfaceC1832g r1, java.lang.String r2) {
                    r0 = this;
                    r0.<init>()
                    r0.f49771a = r1
                    r0.f49772b = r2
                    return
            }

            @Override // Qj.InterfaceC1832g
            public final java.lang.Object collect(Qj.InterfaceC1833h<? super kotlin.Pair<? extends java.lang.String, ? extends java.lang.String>> r3, kotlin.coroutines.Continuation r4) {
                    r2 = this;
                    com.apple.android.music.settings2.model.DownloadedMusicViewModel$k$b$a r0 = new com.apple.android.music.settings2.model.DownloadedMusicViewModel$k$b$a
                    java.lang.String r1 = r2.f49772b
                    r0.<init>(r3, r1)
                    Qj.g r2 = r2.f49771a
                    java.lang.Object r2 = r2.collect(r0, r4)
                    fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
                    if (r2 != r3) goto L12
                    return r2
                L12:
                    kotlin.Unit r2 = kotlin.Unit.f62964a
                    return r2
            }
        }

        public k(java.util.Map<java.lang.String, ? extends com.apple.android.music.model.CollectionItemView> r1, com.apple.android.music.settings2.model.DownloadedMusicViewModel r2, kotlin.coroutines.Continuation<? super com.apple.android.music.settings2.model.DownloadedMusicViewModel.k> r3) {
                r0 = this;
                r0.f49768b = r1
                r0.f49769c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.settings2.model.DownloadedMusicViewModel$k r2 = new com.apple.android.music.settings2.model.DownloadedMusicViewModel$k
                java.util.Map<java.lang.String, com.apple.android.music.model.CollectionItemView> r0 = r1.f49768b
                com.apple.android.music.settings2.model.DownloadedMusicViewModel r1 = r1.f49769c
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.settings2.model.DownloadedMusicViewModel$k r0 = (com.apple.android.music.settings2.model.DownloadedMusicViewModel.k) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
                r8 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r8.f49767a
                r2 = 1
                if (r1 == 0) goto L16
                if (r1 != r2) goto Le
                p020ai.r.b(r9)
                goto L87
            Le:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L16:
                p020ai.r.b(r9)
                java.util.ArrayList r9 = new java.util.ArrayList
                java.util.Map<java.lang.String, com.apple.android.music.model.CollectionItemView> r1 = r8.f49768b
                int r3 = r1.size()
                r9.<init>(r3)
                java.util.Set r1 = r1.entrySet()
                java.util.Iterator r1 = r1.iterator()
            L2c:
                boolean r3 = r1.hasNext()
                com.apple.android.music.settings2.model.DownloadedMusicViewModel r4 = r8.f49769c
                if (r3 == 0) goto L6d
                java.lang.Object r3 = r1.next()
                java.util.Map$Entry r3 = (java.util.Map.Entry) r3
                java.lang.Object r5 = r3.getKey()
                java.lang.String r5 = (java.lang.String) r5
                java.lang.Object r3 = r3.getValue()
                com.apple.android.music.model.CollectionItemView r3 = (com.apple.android.music.model.CollectionItemView) r3
                com.apple.android.music.model.extensions.DelegatingCollectionItemView r6 = new com.apple.android.music.model.extensions.DelegatingCollectionItemView
                androidx.lifecycle.MutableLiveData r7 = new androidx.lifecycle.MutableLiveData
                r7.<init>()
                r6.<init>(r3, r7, r2)
                com.apple.android.music.common.N r7 = com.apple.android.music.common.N.INSTANCE
                com.apple.android.music.model.ArtworkVariantType r3 = com.apple.android.music.settings2.model.DownloadedMusicViewModel.access$artworkVariantOf(r4, r3)
                r7.x(r6, r3)
                r6.notifyInitialImageUrl()
                androidx.lifecycle.H r3 = r6.getLiveImageUrls()
                Qj.g r3 = androidx.lifecycle.C2916n.a(r3)
                com.apple.android.music.settings2.model.DownloadedMusicViewModel$k$b r4 = new com.apple.android.music.settings2.model.DownloadedMusicViewModel$k$b
                r4.<init>(r3, r5)
                r9.add(r4)
                goto L2c
            L6d:
                int r1 = Qj.O.f16010a
                Rj.l r1 = new Rj.l
                ei.f r3 = p108ei.f.f57341a
                Pj.a r5 = Pj.a.SUSPEND
                r6 = -2
                r1.<init>(r9, r3, r6, r5)
                com.apple.android.music.settings2.model.DownloadedMusicViewModel$k$a r9 = new com.apple.android.music.settings2.model.DownloadedMusicViewModel$k$a
                r9.<init>(r4)
                r8.f49767a = r2
                java.lang.Object r8 = r1.collect(r9, r8)
                if (r8 != r0) goto L87
                return r0
            L87:
                kotlin.Unit r8 = kotlin.Unit.f62964a
                return r8
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.model.DownloadedMusicViewModel", f = "DownloadedMusicViewModel.kt", l = {306}, m = "rowsOf")
    public static final class l extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.apple.android.music.settings2.model.DownloadedMusicViewModel f49778a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f49779b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.settings2.model.DownloadedMusicViewModel f49780c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f49781d;

        public l(com.apple.android.music.settings2.model.DownloadedMusicViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.settings2.model.DownloadedMusicViewModel.l> r2) {
                r0 = this;
                r0.f49780c = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f49779b = r2
                int r2 = r1.f49781d
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f49781d = r2
                com.apple.android.music.settings2.model.DownloadedMusicViewModel r2 = r1.f49780c
                r0 = 0
                java.lang.Object r1 = com.apple.android.music.settings2.model.DownloadedMusicViewModel.access$rowsOf(r2, r0, r1)
                return r1
        }
    }

    static {
            com.apple.android.music.settings2.model.DownloadedMusicViewModel$a r0 = new com.apple.android.music.settings2.model.DownloadedMusicViewModel$a
            r0.<init>()
            com.apple.android.music.settings2.model.DownloadedMusicViewModel.Companion = r0
            return
    }

    public DownloadedMusicViewModel(android.app.Application r3, androidx.lifecycle.SavedStateHandle r4) {
            r2 = this;
            java.lang.String r0 = "application"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "savedStateHandle"
            kotlin.jvm.internal.l.g(r4, r0)
            r2.<init>(r3)
            com.apple.android.music.AppleMusicApplication r3 = (com.apple.android.music.AppleMusicApplication) r3
            ja.E0 r3 = r3.e()
            r2.settingsManager = r3
            java.lang.String r3 = "medialibrary_pid"
            java.lang.Object r3 = r4.a(r3)
            java.lang.Long r3 = (java.lang.Long) r3
            if (r3 == 0) goto L24
            long r0 = r3.longValue()
            goto L26
        L24:
            r0 = 0
        L26:
            r2.pageContentId = r0
            java.lang.String r3 = "intent_key_content_type"
            java.lang.Object r3 = r4.a(r3)
            java.lang.Integer r3 = (java.lang.Integer) r3
            r0 = 0
            if (r3 == 0) goto L38
            int r3 = r3.intValue()
            goto L39
        L38:
            r3 = r0
        L39:
            r2.pageContentType = r3
            java.lang.String r3 = "titleOfPage"
            java.lang.Object r3 = r4.a(r3)
            java.lang.String r3 = (java.lang.String) r3
            r2.pageTitle = r3
            com.apple.android.music.settings2.model.DownloadedMusicViewModel$c r3 = new com.apple.android.music.settings2.model.DownloadedMusicViewModel$c
            r3.<init>(r0)
            Qj.y0 r3 = Qj.z0.a(r3)
            r2._state = r3
            Qj.l0 r3 = com.apple.android.music.library3.Q0.f(r3)
            r2.state = r3
            bi.y r3 = p042bi.y.f36259a
            Qj.y0 r4 = Qj.z0.a(r3)
            r2._artworkUrls = r4
            Qj.l0 r4 = com.apple.android.music.library3.Q0.f(r4)
            r2.artworkUrls = r4
            r2.itemsByKey = r3
            com.apple.android.music.library.model.LibraryQueryHelper r3 = new com.apple.android.music.library.model.LibraryQueryHelper
            r4 = 1
            r3.<init>(r4, r0)
            r2.libraryQueryHelper = r3
            return
    }

    public static /* synthetic */ p522zh.m a(com.apple.android.music.settings2.model.DownloadedMusicViewModel r0) {
            zh.m r0 = querySections$lambda$10(r0)
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$allDownloadsSection(com.apple.android.music.settings2.model.DownloadedMusicViewModel r0, kotlin.coroutines.Continuation r1) {
            java.lang.Object r0 = r0.allDownloadsSection(r1)
            return r0
    }

    public static final /* synthetic */ com.apple.android.music.model.ArtworkVariantType access$artworkVariantOf(com.apple.android.music.settings2.model.DownloadedMusicViewModel r0, com.apple.android.music.model.CollectionItemView r1) {
            com.apple.android.music.model.ArtworkVariantType r0 = r0.artworkVariantOf(r1)
            return r0
    }

    public static final /* synthetic */ java.lang.String access$getTAG$cp() {
            java.lang.String r0 = com.apple.android.music.settings2.model.DownloadedMusicViewModel.TAG
            return r0
    }

    public static final /* synthetic */ Qj.j0 access$get_artworkUrls$p(com.apple.android.music.settings2.model.DownloadedMusicViewModel r0) {
            Qj.j0<java.util.Map<java.lang.String, java.lang.String>> r0 = r0._artworkUrls
            return r0
    }

    public static final /* synthetic */ Qj.j0 access$get_state$p(com.apple.android.music.settings2.model.DownloadedMusicViewModel r0) {
            Qj.j0<com.apple.android.music.settings2.model.DownloadedMusicViewModel$c> r0 = r0._state
            return r0
    }

    public static final /* synthetic */ void access$onSectionsLoaded(com.apple.android.music.settings2.model.DownloadedMusicViewModel r0, java.util.List r1) {
            r0.onSectionsLoaded(r1)
            return
    }

    public static final /* synthetic */ void access$postRemovedSnackBar(com.apple.android.music.settings2.model.DownloadedMusicViewModel r0, int r1) {
            r0.postRemovedSnackBar(r1)
            return
    }

    public static final /* synthetic */ java.lang.Object access$querySections(com.apple.android.music.settings2.model.DownloadedMusicViewModel r0, kotlin.coroutines.Continuation r1) {
            java.lang.Object r0 = r0.querySections(r1)
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$querySections$addSection(com.apple.android.music.settings2.model.DownloadedMusicViewModel r0, java.util.List r1, java.util.LinkedHashMap r2, java.lang.String r3, p308oi.a r4, kotlin.coroutines.Continuation r5) {
            java.lang.Object r0 = querySections$addSection(r0, r1, r2, r3, r4, r5)
            return r0
    }

    public static final /* synthetic */ void access$resolveArtwork(com.apple.android.music.settings2.model.DownloadedMusicViewModel r0) {
            r0.resolveArtwork()
            return
    }

    public static final /* synthetic */ java.lang.Object access$rowsOf(com.apple.android.music.settings2.model.DownloadedMusicViewModel r0, p308oi.a r1, kotlin.coroutines.Continuation r2) {
            java.lang.Object r0 = r0.rowsOf(r1, r2)
            return r0
    }

    public static final /* synthetic */ void access$setItemsByKey$p(com.apple.android.music.settings2.model.DownloadedMusicViewModel r0, java.util.Map r1) {
            r0.itemsByKey = r1
            return
    }

    public static final /* synthetic */ void access$setLoading$p(com.apple.android.music.settings2.model.DownloadedMusicViewModel r0, boolean r1) {
            r0.isLoading = r1
            return
    }

    private final java.lang.Object allDownloadsSection(kotlin.coroutines.Continuation<? super com.apple.android.music.settings2.model.DownloadedMusicViewModel.e> r19) {
            r18 = this;
            r0 = r18
            r1 = r19
            boolean r2 = r1 instanceof com.apple.android.music.settings2.model.DownloadedMusicViewModel.f
            if (r2 == 0) goto L17
            r2 = r1
            com.apple.android.music.settings2.model.DownloadedMusicViewModel$f r2 = (com.apple.android.music.settings2.model.DownloadedMusicViewModel.f) r2
            int r3 = r2.f49739d
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L17
            int r3 = r3 - r4
            r2.f49739d = r3
            goto L1c
        L17:
            com.apple.android.music.settings2.model.DownloadedMusicViewModel$f r2 = new com.apple.android.music.settings2.model.DownloadedMusicViewModel$f
            r2.<init>(r0, r1)
        L1c:
            java.lang.Object r1 = r2.f49737b
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            int r4 = r2.f49739d
            r5 = 1
            if (r4 == 0) goto L35
            if (r4 != r5) goto L2d
            com.apple.android.music.settings2.model.DownloadedMusicViewModel r0 = r2.f49736a
            p020ai.r.b(r1)
            goto L49
        L2d:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L35:
            p020ai.r.b(r1)
            com.apple.android.music.library.model.LibraryQueryHelper r1 = r0.libraryQueryHelper
            zh.m r1 = r1.getAllDownloadedSongsFileSize()
            r2.f49736a = r0
            r2.f49739d = r5
            java.lang.Object r1 = com.apple.android.music.utils.P0.a(r1, r2)
            if (r1 != r3) goto L49
            return r3
        L49:
            java.lang.String r2 = "toSuspendable(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            java.lang.Number r1 = (java.lang.Number) r1
            long r1 = r1.longValue()
            r3 = 0
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r3 != 0) goto L5c
            r0 = 0
            return r0
        L5c:
            android.app.Application r0 = r0.getApplication()
            android.content.Context r0 = r0.getApplicationContext()
            com.apple.android.music.settings2.model.DownloadedMusicViewModel$e r3 = new com.apple.android.music.settings2.model.DownloadedMusicViewModel$e
            r4 = 2132018063(0x7f14038f, float:1.9674422E38)
            java.lang.String r4 = r0.getString(r4)
            java.lang.String r5 = "getString(...)"
            kotlin.jvm.internal.l.f(r4, r5)
            com.apple.android.music.settings2.model.DownloadedMusicViewModel$b r6 = new com.apple.android.music.settings2.model.DownloadedMusicViewModel$b
            r7 = 2132018312(0x7f140488, float:1.9674927E38)
            java.lang.String r8 = r0.getString(r7)
            kotlin.jvm.internal.l.f(r8, r5)
            r5 = 1024(0x400, float:1.435E-42)
            long r9 = (long) r5
            long r1 = r1 * r9
            java.lang.String r10 = android.text.format.Formatter.formatFileSize(r0, r1)
            r14 = 0
            r15 = 0
            java.lang.String r7 = "all_downloads"
            r9 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r17 = 884(0x374, float:1.239E-42)
            r6.<init>(r7, r8, r9, r10, r11, r12, r13, r14, r15, r17)
            java.util.List r0 = Bd.c.l(r6)
            r3.<init>(r4, r0)
            return r3
    }

    private final com.apple.android.music.model.ArtworkVariantType artworkVariantOf(com.apple.android.music.model.CollectionItemView r2) {
            r1 = this;
            java.util.Map r1 = r2.getAllArtworkTokens()
            if (r1 == 0) goto L10
            com.apple.android.music.model.ArtworkVariantType r2 = com.apple.android.music.model.ArtworkVariantType.DEFAULT
            boolean r1 = r1.containsKey(r2)
            r0 = 1
            if (r1 != r0) goto L10
            return r2
        L10:
            com.apple.android.music.model.ArtworkVariantType r1 = com.apple.android.music.model.ArtworkVariantType.PORTRAIT
            return r1
    }

    public static /* synthetic */ p522zh.m b(com.apple.android.music.settings2.model.DownloadedMusicViewModel r0) {
            zh.m r0 = querySections$lambda$11(r0)
            return r0
    }

    public static /* synthetic */ p522zh.m c(com.apple.android.music.settings2.model.DownloadedMusicViewModel r0) {
            zh.m r0 = querySections$lambda$7(r0)
            return r0
    }

    private final void clearSelection() {
            r10 = this;
            Qj.j0<com.apple.android.music.settings2.model.DownloadedMusicViewModel$c> r10 = r10._state
        L2:
            java.lang.Object r0 = r10.getValue()
            r1 = r0
            com.apple.android.music.settings2.model.DownloadedMusicViewModel$c r1 = (com.apple.android.music.settings2.model.DownloadedMusicViewModel.c) r1
            bi.z r4 = p042bi.z.f36260a
            r7 = 0
            r8 = 0
            r2 = 0
            r3 = 0
            r5 = 0
            r6 = 0
            r9 = 115(0x73, float:1.61E-43)
            com.apple.android.music.settings2.model.DownloadedMusicViewModel$c r1 = com.apple.android.music.settings2.model.DownloadedMusicViewModel.c.a(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            boolean r0 = r10.compareAndSet(r0, r1)
            if (r0 == 0) goto L2
            return
    }

    public static /* synthetic */ kotlin.Unit d(p308oi.l r0, com.apple.android.music.settings2.model.DownloadedMusicViewModel.b r1) {
            kotlin.Unit r0 = getPreferenceItems$lambda$27$lambda$26$lambda$24(r0, r1)
            return r0
    }

    private final int downloadCountOf(com.apple.android.music.model.CollectionItemView r4) {
            r3 = this;
            int r3 = r4.getContentType()
            if (r3 == 0) goto L3a
            r0 = 1
            if (r3 == r0) goto L39
            r1 = 2
            if (r3 == r1) goto L39
            r1 = 6
            r2 = 0
            if (r3 == r1) goto L2b
            r1 = 17
            if (r3 == r1) goto L3a
            r1 = 27
            if (r3 == r1) goto L39
            r1 = 30
            if (r3 == r1) goto L39
            boolean r3 = r4 instanceof com.apple.android.music.model.BaseContentItem
            if (r3 == 0) goto L23
            r2 = r4
            com.apple.android.music.model.BaseContentItem r2 = (com.apple.android.music.model.BaseContentItem) r2
        L23:
            if (r2 == 0) goto L2a
            int r3 = r2.getDownloadedItemCount()
            return r3
        L2a:
            return r0
        L2b:
            boolean r3 = r4 instanceof com.apple.android.music.model.BaseContentItem
            if (r3 == 0) goto L32
            r2 = r4
            com.apple.android.music.model.BaseContentItem r2 = (com.apple.android.music.model.BaseContentItem) r2
        L32:
            if (r2 == 0) goto L39
            int r3 = r2.getItemCount()
            return r3
        L39:
            return r0
        L3a:
            r3 = 0
            return r3
    }

    public static /* synthetic */ p522zh.m e(com.apple.android.music.settings2.model.DownloadedMusicViewModel r0) {
            zh.m r0 = querySections$lambda$12(r0)
            return r0
    }

    public static /* synthetic */ kotlin.Unit f(com.apple.android.music.settings2.model.DownloadedMusicViewModel r0, com.apple.android.music.settings2.model.DownloadedMusicViewModel.b r1, boolean r2) {
            kotlin.Unit r0 = getPreferenceItems$lambda$27$lambda$26$lambda$25(r0, r1, r2)
            return r0
    }

    public static /* synthetic */ p522zh.m g(com.apple.android.music.settings2.model.DownloadedMusicViewModel r0) {
            zh.m r0 = querySections$lambda$8(r0)
            return r0
    }

    private static final kotlin.Unit getPreferenceItems$lambda$27$lambda$26$lambda$24(p308oi.l r0, com.apple.android.music.settings2.model.DownloadedMusicViewModel.b r1) {
            r0.invoke(r1)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    private static final kotlin.Unit getPreferenceItems$lambda$27$lambda$26$lambda$25(com.apple.android.music.settings2.model.DownloadedMusicViewModel r0, com.apple.android.music.settings2.model.DownloadedMusicViewModel.b r1, boolean r2) {
            r0.setSelection(r1, r2)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    public static /* synthetic */ p522zh.m h(com.apple.android.music.settings2.model.DownloadedMusicViewModel r0) {
            zh.m r0 = querySections$lambda$9(r0)
            return r0
    }

    private final boolean isContainerType(int r2) {
            r1 = this;
            if (r2 == 0) goto L15
            r1 = 1
            if (r2 == r1) goto L15
            r0 = 2
            if (r2 == r0) goto L15
            r0 = 27
            if (r2 == r0) goto L15
            r0 = 30
            if (r2 == r0) goto L15
            r0 = 31
            if (r2 == r0) goto L15
            return r1
        L15:
            r1 = 0
            return r1
    }

    private final boolean isMainPage() {
            r4 = this;
            long r0 = r4.pageContentId
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto Lf
            int r4 = r4.pageContentType
            if (r4 != 0) goto Ld
            goto Lf
        Ld:
            r4 = 0
            return r4
        Lf:
            r4 = 1
            return r4
    }

    private final java.lang.String keyOf(com.apple.android.music.model.CollectionItemView r3) {
            r2 = this;
            int r2 = r3.getContentType()
            long r0 = r3.getPersistentId()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r2)
            java.lang.String r2 = ":"
            r3.append(r2)
            r3.append(r0)
            java.lang.String r2 = r3.toString()
            return r2
    }

    private final void onSectionsLoaded(java.util.List<com.apple.android.music.settings2.model.DownloadedMusicViewModel.e> r13) {
            r12 = this;
            r0 = r13
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Iterator r0 = r0.iterator()
        Lc:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L20
            java.lang.Object r2 = r0.next()
            com.apple.android.music.settings2.model.DownloadedMusicViewModel$e r2 = (com.apple.android.music.settings2.model.DownloadedMusicViewModel.e) r2
            java.util.List<com.apple.android.music.settings2.model.DownloadedMusicViewModel$b> r2 = r2.f49735b
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            p042bi.s.D(r2, r1)
            goto Lc
        L20:
            java.util.ArrayList r0 = new java.util.ArrayList
            r2 = 10
            int r2 = p042bi.p.A(r1, r2)
            r0.<init>(r2)
            java.util.Iterator r1 = r1.iterator()
        L2f:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L41
            java.lang.Object r2 = r1.next()
            com.apple.android.music.settings2.model.DownloadedMusicViewModel$b r2 = (com.apple.android.music.settings2.model.DownloadedMusicViewModel.b) r2
            java.lang.String r2 = r2.f49715a
            r0.add(r2)
            goto L2f
        L41:
            java.util.Set r0 = p042bi.v.R0(r0)
            Qj.j0<com.apple.android.music.settings2.model.DownloadedMusicViewModel$c> r1 = r12._state
        L47:
            java.lang.Object r2 = r1.getValue()
            r3 = r2
            com.apple.android.music.settings2.model.DownloadedMusicViewModel$c r3 = (com.apple.android.music.settings2.model.DownloadedMusicViewModel.c) r3
            java.util.Set<java.lang.String> r4 = r3.f49727c
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            r5 = r0
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.Set r4 = p042bi.v.f0(r4, r5)
            boolean r6 = r3.f49728d
            r7 = 0
            r8 = 1
            if (r6 == 0) goto L90
            r6 = r0
            java.util.Collection r6 = (java.util.Collection) r6
            boolean r6 = r6.isEmpty()
            if (r6 != 0) goto L90
            boolean r6 = r5 instanceof java.util.Collection
            if (r6 == 0) goto L76
            r6 = r5
            java.util.Collection r6 = (java.util.Collection) r6
            boolean r6 = r6.isEmpty()
            if (r6 == 0) goto L76
            goto L8d
        L76:
            java.util.Iterator r5 = r5.iterator()
        L7a:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L8d
            java.lang.Object r6 = r5.next()
            java.lang.String r6 = (java.lang.String) r6
            boolean r6 = r4.contains(r6)
            if (r6 != 0) goto L7a
            goto L90
        L8d:
            r5 = r7
            r7 = r8
            goto L91
        L90:
            r5 = r7
        L91:
            if (r7 == 0) goto L95
        L93:
            r6 = r4
            goto L9c
        L95:
            java.lang.String r6 = "all_downloads"
            java.util.LinkedHashSet r4 = p042bi.L.r(r4, r6)
            goto L93
        L9c:
            boolean r4 = r3.f49726b
            if (r4 == 0) goto Lac
            r4 = r13
            java.util.Collection r4 = (java.util.Collection) r4
            boolean r4 = r4.isEmpty()
            if (r4 != 0) goto Lac
            r4 = r5
            r5 = r8
            goto Lad
        Lac:
            r4 = r5
        Lad:
            boolean r9 = r13.isEmpty()
            if (r9 == 0) goto Lbb
            boolean r9 = r12.isMainPage()
            if (r9 == 0) goto Lbb
            r9 = r8
            goto Lbc
        Lbb:
            r9 = r4
        Lbc:
            boolean r10 = r13.isEmpty()
            if (r10 == 0) goto Lca
            boolean r10 = r12.isMainPage()
            if (r10 != 0) goto Lca
            r10 = r8
            goto Lcb
        Lca:
            r10 = r4
        Lcb:
            r11 = 16
            r8 = 0
            r4 = r13
            com.apple.android.music.settings2.model.DownloadedMusicViewModel$c r13 = com.apple.android.music.settings2.model.DownloadedMusicViewModel.c.a(r3, r4, r5, r6, r7, r8, r9, r10, r11)
            boolean r13 = r1.compareAndSet(r2, r13)
            if (r13 == 0) goto Lda
            return
        Lda:
            r13 = r4
            goto L47
    }

    private final void postRemovedSnackBar(int r3) {
            r2 = this;
            android.app.Application r2 = r2.getApplication()
            android.content.Context r2 = r2.getApplicationContext()
            r0 = 1
            if (r3 == r0) goto L2a
            r0 = 2
            if (r3 == r0) goto L22
            android.content.res.Resources r2 = r2.getResources()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            r1 = 2131886127(0x7f12002f, float:1.9406824E38)
            java.lang.String r2 = r2.getQuantityString(r1, r3, r0)
            goto L31
        L22:
            r3 = 2132019800(0x7f140a58, float:1.9677945E38)
            java.lang.String r2 = r2.getString(r3)
            goto L31
        L2a:
            r3 = 2132019795(0x7f140a53, float:1.9677935E38)
            java.lang.String r2 = r2.getString(r3)
        L31:
            kotlin.jvm.internal.l.d(r2)
            lh.b r3 = p248lh.b.b()
            com.apple.android.music.events.SnackBarEvent r0 = new com.apple.android.music.events.SnackBarEvent
            r0.<init>(r2)
            r3.f(r0)
            return
    }

    private final java.lang.Object querySections(kotlin.coroutines.Continuation<? super com.apple.android.music.settings2.model.DownloadedMusicViewModel.d> r13) {
            r12 = this;
            boolean r0 = r13 instanceof com.apple.android.music.settings2.model.DownloadedMusicViewModel.h
            if (r0 == 0) goto L14
            r0 = r13
            com.apple.android.music.settings2.model.DownloadedMusicViewModel$h r0 = (com.apple.android.music.settings2.model.DownloadedMusicViewModel.h) r0
            int r1 = r0.f49756g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.f49756g = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            com.apple.android.music.settings2.model.DownloadedMusicViewModel$h r0 = new com.apple.android.music.settings2.model.DownloadedMusicViewModel$h
            r0.<init>(r12, r13)
            goto L12
        L1a:
            java.lang.Object r13 = r6.f49754e
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r6.f49756g
            r7 = 6
            r8 = 3
            java.lang.String r9 = "getString(...)"
            r10 = 0
            switch(r1) {
                case 0: goto L9f;
                case 1: goto L87;
                case 2: goto L6e;
                case 3: goto L55;
                case 4: goto L48;
                case 5: goto L30;
                case 6: goto L48;
                case 7: goto L48;
                default: goto L28;
            }
        L28:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L30:
            java.util.List r12 = r6.f49753d
            java.util.List r12 = (java.util.List) r12
            java.util.LinkedHashMap r1 = r6.f49752c
            java.lang.Object r2 = r6.f49751b
            android.content.Context r2 = (android.content.Context) r2
            java.lang.Object r3 = r6.f49750a
            com.apple.android.music.settings2.model.DownloadedMusicViewModel r3 = (com.apple.android.music.settings2.model.DownloadedMusicViewModel) r3
            p020ai.r.b(r13)
            r13 = r3
            r3 = r1
            r1 = r13
            r13 = r2
            r2 = r12
            goto L186
        L48:
            java.lang.Object r12 = r6.f49751b
            java.util.List r12 = (java.util.List) r12
            java.lang.Object r0 = r6.f49750a
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
            p020ai.r.b(r13)
            goto L158
        L55:
            java.util.List r12 = r6.f49753d
            java.util.List r12 = (java.util.List) r12
            java.util.LinkedHashMap r1 = r6.f49752c
            java.lang.Object r2 = r6.f49751b
            android.content.Context r2 = (android.content.Context) r2
            java.lang.Object r3 = r6.f49750a
            com.apple.android.music.settings2.model.DownloadedMusicViewModel r3 = (com.apple.android.music.settings2.model.DownloadedMusicViewModel) r3
            p020ai.r.b(r13)
            r11 = r2
            r2 = r12
            r12 = r11
            r11 = r3
            r3 = r1
            r1 = r11
            goto L133
        L6e:
            java.util.List r12 = r6.f49753d
            java.util.List r12 = (java.util.List) r12
            java.util.LinkedHashMap r1 = r6.f49752c
            java.lang.Object r2 = r6.f49751b
            android.content.Context r2 = (android.content.Context) r2
            java.lang.Object r3 = r6.f49750a
            com.apple.android.music.settings2.model.DownloadedMusicViewModel r3 = (com.apple.android.music.settings2.model.DownloadedMusicViewModel) r3
            p020ai.r.b(r13)
            r11 = r2
            r2 = r12
            r12 = r11
            r11 = r3
            r3 = r1
            r1 = r11
            goto L10e
        L87:
            java.util.List r12 = r6.f49753d
            java.util.List r12 = (java.util.List) r12
            java.util.LinkedHashMap r1 = r6.f49752c
            java.lang.Object r2 = r6.f49751b
            android.content.Context r2 = (android.content.Context) r2
            java.lang.Object r3 = r6.f49750a
            com.apple.android.music.settings2.model.DownloadedMusicViewModel r3 = (com.apple.android.music.settings2.model.DownloadedMusicViewModel) r3
            p020ai.r.b(r13)
            r11 = r2
            r2 = r12
            r12 = r11
            r11 = r3
            r3 = r1
            r1 = r11
            goto Lde
        L9f:
            p020ai.r.b(r13)
            boolean r13 = F9.o.t()
            if (r13 != 0) goto Laf
            com.apple.android.music.settings2.model.DownloadedMusicViewModel$d r12 = new com.apple.android.music.settings2.model.DownloadedMusicViewModel$d
            r13 = 0
            r12.<init>(r13)
            return r12
        Laf:
            android.app.Application r13 = r12.getApplication()
            android.content.Context r13 = r13.getApplicationContext()
            java.util.LinkedHashMap r3 = new java.util.LinkedHashMap
            r3.<init>()
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            boolean r1 = r12.isMainPage()
            if (r1 == 0) goto L15c
            r6.f49750a = r12
            r6.f49751b = r13
            r6.f49752c = r3
            r6.f49753d = r2
            r1 = 1
            r6.f49756g = r1
            java.lang.Object r1 = r12.allDownloadsSection(r6)
            if (r1 != r0) goto Lda
            goto L1ca
        Lda:
            r11 = r1
            r1 = r12
            r12 = r13
            r13 = r11
        Lde:
            com.apple.android.music.settings2.model.DownloadedMusicViewModel$e r13 = (com.apple.android.music.settings2.model.DownloadedMusicViewModel.e) r13
            if (r13 == 0) goto Le8
            r4 = r2
            java.util.Collection r4 = (java.util.Collection) r4
            r4.add(r13)
        Le8:
            r13 = 2132019722(0x7f140a0a, float:1.9677787E38)
            java.lang.String r4 = r12.getString(r13)
            kotlin.jvm.internal.l.f(r4, r9)
            Sa.r r5 = new Sa.r
            r13 = 0
            r5.<init>(r1, r13)
            r6.f49750a = r1
            r6.f49751b = r12
            r6.f49752c = r3
            r13 = r2
            java.util.List r13 = (java.util.List) r13
            r6.f49753d = r13
            r13 = 2
            r6.f49756g = r13
            java.lang.Object r13 = querySections$addSection(r1, r2, r3, r4, r5, r6)
            if (r13 != r0) goto L10e
            goto L1ca
        L10e:
            r13 = 2132019714(0x7f140a02, float:1.967777E38)
            java.lang.String r4 = r12.getString(r13)
            kotlin.jvm.internal.l.f(r4, r9)
            Sa.s r5 = new Sa.s
            r13 = 0
            r5.<init>(r1, r13)
            r6.f49750a = r1
            r6.f49751b = r12
            r6.f49752c = r3
            r13 = r2
            java.util.List r13 = (java.util.List) r13
            r6.f49753d = r13
            r6.f49756g = r8
            java.lang.Object r13 = querySections$addSection(r1, r2, r3, r4, r5, r6)
            if (r13 != r0) goto L133
            goto L1ca
        L133:
            r13 = 2132017679(0x7f14020f, float:1.9673643E38)
            java.lang.String r4 = r12.getString(r13)
            kotlin.jvm.internal.l.f(r4, r9)
            N5.B r5 = new N5.B
            r12 = 2
            r5.<init>(r1, r12)
            r6.f49750a = r3
            r6.f49751b = r2
            r6.f49752c = r10
            r6.f49753d = r10
            r12 = 4
            r6.f49756g = r12
            java.lang.Object r12 = querySections$addSection(r1, r2, r3, r4, r5, r6)
            if (r12 != r0) goto L156
            goto L1ca
        L156:
            r12 = r2
            r0 = r3
        L158:
            r2 = r12
            r3 = r0
            goto L1cb
        L15c:
            int r1 = r12.pageContentType
            r4 = 5
            if (r1 != r7) goto L1a7
            r1 = 2132017549(0x7f14018d, float:1.967338E38)
            java.lang.String r1 = r13.getString(r1)
            kotlin.jvm.internal.l.f(r1, r9)
            Sa.t r5 = new Sa.t
            r8 = 0
            r5.<init>(r12, r8)
            r6.f49750a = r12
            r6.f49751b = r13
            r6.f49752c = r3
            r6.f49753d = r2
            r6.f49756g = r4
            r4 = r1
            r1 = r12
            java.lang.Object r12 = querySections$addSection(r1, r2, r3, r4, r5, r6)
            r5 = r1
            if (r12 != r0) goto L185
            goto L1ca
        L185:
            r1 = r5
        L186:
            r12 = 2132019972(0x7f140b04, float:1.9678294E38)
            java.lang.String r4 = r13.getString(r12)
            kotlin.jvm.internal.l.f(r4, r9)
            O.l r5 = new O.l
            r12 = 1
            r5.<init>(r1, r12)
            r6.f49750a = r3
            r6.f49751b = r2
            r6.f49752c = r10
            r6.f49753d = r10
            r6.f49756g = r7
            java.lang.Object r12 = querySections$addSection(r1, r2, r3, r4, r5, r6)
            if (r12 != r0) goto L156
            goto L1ca
        L1a7:
            r5 = r12
            if (r1 == r8) goto L1ac
            if (r1 != r4) goto L1cb
        L1ac:
            r12 = 2132019977(0x7f140b09, float:1.9678304E38)
            java.lang.String r4 = r13.getString(r12)
            kotlin.jvm.internal.l.f(r4, r9)
            r1 = r5
            Ck.d0 r5 = new Ck.d0
            r12 = 3
            r5.<init>(r1, r12)
            r6.f49750a = r3
            r6.f49751b = r2
            r12 = 7
            r6.f49756g = r12
            java.lang.Object r12 = querySections$addSection(r1, r2, r3, r4, r5, r6)
            if (r12 != r0) goto L156
        L1ca:
            return r0
        L1cb:
            com.apple.android.music.settings2.model.DownloadedMusicViewModel$d r12 = new com.apple.android.music.settings2.model.DownloadedMusicViewModel$d
            r12.<init>(r2, r3)
            return r12
    }

    private static final java.lang.Object querySections$addSection(com.apple.android.music.settings2.model.DownloadedMusicViewModel r4, java.util.List<com.apple.android.music.settings2.model.DownloadedMusicViewModel.e> r5, java.util.LinkedHashMap<java.lang.String, com.apple.android.music.model.CollectionItemView> r6, java.lang.String r7, p308oi.a<? extends p522zh.m<com.apple.android.medialibrary.results.l>> r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
            boolean r0 = r9 instanceof com.apple.android.music.settings2.model.DownloadedMusicViewModel.i
            if (r0 == 0) goto L13
            r0 = r9
            com.apple.android.music.settings2.model.DownloadedMusicViewModel$i r0 = (com.apple.android.music.settings2.model.DownloadedMusicViewModel.i) r0
            int r1 = r0.f49762f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f49762f = r1
            goto L18
        L13:
            com.apple.android.music.settings2.model.DownloadedMusicViewModel$i r0 = new com.apple.android.music.settings2.model.DownloadedMusicViewModel$i
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.f49761e
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f49762f
            r3 = 1
            if (r2 == 0) goto L3a
            if (r2 != r3) goto L32
            java.lang.String r7 = r0.f49760d
            java.util.LinkedHashMap r6 = r0.f49759c
            java.util.List r4 = r0.f49758b
            r5 = r4
            java.util.List r5 = (java.util.List) r5
            com.apple.android.music.settings2.model.DownloadedMusicViewModel r4 = r0.f49757a
            p020ai.r.b(r9)
            goto L51
        L32:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L3a:
            p020ai.r.b(r9)
            r0.f49757a = r4
            r9 = r5
            java.util.List r9 = (java.util.List) r9
            r0.f49758b = r9
            r0.f49759c = r6
            r0.f49760d = r7
            r0.f49762f = r3
            java.lang.Object r9 = r4.rowsOf(r8, r0)
            if (r9 != r1) goto L51
            return r1
        L51:
            java.util.List r9 = (java.util.List) r9
            boolean r8 = r9.isEmpty()
            if (r8 == 0) goto L5c
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L5c:
            java.lang.Iterable r9 = (java.lang.Iterable) r9
            java.util.Iterator r8 = r9.iterator()
        L62:
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto L7e
            java.lang.Object r0 = r8.next()
            kotlin.Pair r0 = (kotlin.Pair) r0
            java.lang.Object r1 = r0.component1()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r0 = r0.component2()
            com.apple.android.music.model.CollectionItemView r0 = (com.apple.android.music.model.CollectionItemView) r0
            r6.put(r1, r0)
            goto L62
        L7e:
            java.util.Collection r5 = (java.util.Collection) r5
            java.util.ArrayList r6 = new java.util.ArrayList
            r8 = 10
            int r8 = p042bi.p.A(r9, r8)
            r6.<init>(r8)
            java.util.Iterator r8 = r9.iterator()
        L8f:
            boolean r9 = r8.hasNext()
            if (r9 == 0) goto Laf
            java.lang.Object r9 = r8.next()
            kotlin.Pair r9 = (kotlin.Pair) r9
            java.lang.Object r0 = r9.component1()
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Object r9 = r9.component2()
            com.apple.android.music.model.CollectionItemView r9 = (com.apple.android.music.model.CollectionItemView) r9
            com.apple.android.music.settings2.model.DownloadedMusicViewModel$b r9 = r4.toRow(r0, r9)
            r6.add(r9)
            goto L8f
        Laf:
            com.apple.android.music.settings2.model.DownloadedMusicViewModel$e r4 = new com.apple.android.music.settings2.model.DownloadedMusicViewModel$e
            r4.<init>(r7, r6)
            r5.add(r4)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }

    private static final p522zh.m querySections$lambda$10(com.apple.android.music.settings2.model.DownloadedMusicViewModel r3) {
            com.apple.android.music.library.model.LibraryQueryHelper r0 = r3.libraryQueryHelper
            long r1 = r3.pageContentId
            zh.m r3 = r0.getArtistAlbums(r1)
            java.lang.String r0 = "getArtistAlbums(...)"
            kotlin.jvm.internal.l.f(r3, r0)
            return r3
    }

    private static final p522zh.m querySections$lambda$11(com.apple.android.music.settings2.model.DownloadedMusicViewModel r3) {
            com.apple.android.music.library.model.LibraryQueryHelper r0 = r3.libraryQueryHelper
            long r1 = r3.pageContentId
            r3 = 0
            zh.m r3 = r0.getMusicVideosForArtist(r1, r3)
            java.lang.String r0 = "getMusicVideosForArtist(...)"
            kotlin.jvm.internal.l.f(r3, r0)
            return r3
    }

    private static final p522zh.m querySections$lambda$12(com.apple.android.music.settings2.model.DownloadedMusicViewModel r3) {
            com.apple.android.music.library.model.LibraryQueryHelper r0 = r3.libraryQueryHelper
            long r1 = r3.pageContentId
            zh.m r3 = r0.getDownloadedSongsForAlbum(r1)
            java.lang.String r0 = "getDownloadedSongsForAlbum(...)"
            kotlin.jvm.internal.l.f(r3, r0)
            return r3
    }

    private static final p522zh.m querySections$lambda$7(com.apple.android.music.settings2.model.DownloadedMusicViewModel r1) {
            com.apple.android.music.library.model.LibraryQueryHelper r1 = r1.libraryQueryHelper
            zh.m r1 = r1.getAllDownloadedEpisodes()
            java.lang.String r0 = "getAllDownloadedEpisodes(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
    }

    private static final p522zh.m querySections$lambda$8(com.apple.android.music.settings2.model.DownloadedMusicViewModel r1) {
            com.apple.android.music.library.model.LibraryQueryHelper r1 = r1.libraryQueryHelper
            zh.m r1 = r1.getAllDownloadedMovies()
            java.lang.String r0 = "getAllDownloadedMovies(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
    }

    private static final p522zh.m querySections$lambda$9(com.apple.android.music.settings2.model.DownloadedMusicViewModel r1) {
            com.apple.android.music.library.model.LibraryQueryHelper r1 = r1.libraryQueryHelper
            zh.m r1 = r1.getAllDownloadedArtists()
            java.lang.String r0 = "getAllDownloadedArtists(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
    }

    private final void resolveArtwork() {
            r9 = this;
            Nj.r0 r0 = r9.artworkJob
            r1 = 0
            if (r0 == 0) goto L8
            r0.a(r1)
        L8:
            java.util.Map<java.lang.String, ? extends com.apple.android.music.model.CollectionItemView> r0 = r9.itemsByKey
            Qj.j0<java.util.Map<java.lang.String, java.lang.String>> r2 = r9._artworkUrls
        Lc:
            java.lang.Object r3 = r2.getValue()
            r4 = r3
            java.util.Map r4 = (java.util.Map) r4
            java.util.LinkedHashMap r5 = new java.util.LinkedHashMap
            r5.<init>()
            java.util.Set r4 = r4.entrySet()
            java.util.Iterator r4 = r4.iterator()
        L20:
            boolean r6 = r4.hasNext()
            if (r6 == 0) goto L48
            java.lang.Object r6 = r4.next()
            java.util.Map$Entry r6 = (java.util.Map.Entry) r6
            java.lang.Object r7 = r6.getKey()
            java.lang.String r7 = (java.lang.String) r7
            java.util.Set r8 = r0.keySet()
            boolean r7 = r8.contains(r7)
            if (r7 == 0) goto L20
            java.lang.Object r7 = r6.getKey()
            java.lang.Object r6 = r6.getValue()
            r5.put(r7, r6)
            goto L20
        L48:
            boolean r3 = r2.compareAndSet(r3, r5)
            if (r3 == 0) goto Lc
            boolean r2 = r0.isEmpty()
            if (r2 == 0) goto L55
            return
        L55:
            u3.a r2 = androidx.lifecycle.c0.a(r9)
            com.apple.android.music.settings2.model.DownloadedMusicViewModel$k r3 = new com.apple.android.music.settings2.model.DownloadedMusicViewModel$k
            r3.<init>(r0, r9, r1)
            r0 = 3
            Nj.J0 r0 = Nj.C1699g.c(r2, r1, r1, r3, r0)
            r9.artworkJob = r0
            return
    }

    private final java.lang.Object rowsOf(p308oi.a<? extends p522zh.m<com.apple.android.medialibrary.results.l>> r6, kotlin.coroutines.Continuation<? super java.util.List<? extends kotlin.Pair<java.lang.String, ? extends com.apple.android.music.model.CollectionItemView>>> r7) {
            r5 = this;
            boolean r0 = r7 instanceof com.apple.android.music.settings2.model.DownloadedMusicViewModel.l
            if (r0 == 0) goto L13
            r0 = r7
            com.apple.android.music.settings2.model.DownloadedMusicViewModel$l r0 = (com.apple.android.music.settings2.model.DownloadedMusicViewModel.l) r0
            int r1 = r0.f49781d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f49781d = r1
            goto L18
        L13:
            com.apple.android.music.settings2.model.DownloadedMusicViewModel$l r0 = new com.apple.android.music.settings2.model.DownloadedMusicViewModel$l
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.f49779b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f49781d
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            com.apple.android.music.settings2.model.DownloadedMusicViewModel r5 = r0.f49778a
            p020ai.r.b(r7)
            goto L45
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            p020ai.r.b(r7)
            java.lang.Object r6 = r6.invoke()
            zh.m r6 = (p522zh.m) r6
            r0.f49778a = r5
            r0.f49781d = r3
            java.lang.Object r7 = com.apple.android.music.utils.P0.a(r6, r0)
            if (r7 != r1) goto L45
            return r1
        L45:
            com.apple.android.medialibrary.results.l r7 = (com.apple.android.medialibrary.results.l) r7
            int r6 = r7.getItemCount()     // Catch: java.lang.Throwable -> L88
            r0 = 0
            ui.f r6 = p425ui.j.n(r0, r6)     // Catch: java.lang.Throwable -> L88
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L88
            r0.<init>()     // Catch: java.lang.Throwable -> L88
            java.util.Iterator r6 = r6.iterator()     // Catch: java.lang.Throwable -> L88
        L59:
            r1 = r6
            ui.e r1 = (p425ui.e) r1     // Catch: java.lang.Throwable -> L88
            boolean r1 = r1.f76981c     // Catch: java.lang.Throwable -> L88
            if (r1 == 0) goto L8a
            r1 = r6
            bi.D r1 = (p042bi.D) r1     // Catch: java.lang.Throwable -> L88
            int r1 = r1.a()     // Catch: java.lang.Throwable -> L88
            com.apple.android.music.model.CollectionItemView r1 = r7.getItemAtIndex(r1)     // Catch: java.lang.Throwable -> L88
            r2 = 0
            if (r1 != 0) goto L6f
            goto L82
        L6f:
            int r3 = r1.getContentType()     // Catch: java.lang.Throwable -> L88
            r4 = 17
            if (r3 != r4) goto L78
            goto L82
        L78:
            java.lang.String r2 = r5.keyOf(r1)     // Catch: java.lang.Throwable -> L88
            kotlin.Pair r3 = new kotlin.Pair     // Catch: java.lang.Throwable -> L88
            r3.<init>(r2, r1)     // Catch: java.lang.Throwable -> L88
            r2 = r3
        L82:
            if (r2 == 0) goto L59
            r0.add(r2)     // Catch: java.lang.Throwable -> L88
            goto L59
        L88:
            r5 = move-exception
            goto L8e
        L8a:
            r7.release()
            return r0
        L8e:
            r7.release()
            throw r5
    }

    private final void selectAll() {
            r10 = this;
            Qj.j0<com.apple.android.music.settings2.model.DownloadedMusicViewModel$c> r10 = r10._state
        L2:
            java.lang.Object r0 = r10.getValue()
            r1 = r0
            com.apple.android.music.settings2.model.DownloadedMusicViewModel$c r1 = (com.apple.android.music.settings2.model.DownloadedMusicViewModel.c) r1
            java.util.List<com.apple.android.music.settings2.model.DownloadedMusicViewModel$e> r2 = r1.f49725a
            if (r2 != 0) goto Lf
            bi.x r2 = p042bi.x.f36258a
        Lf:
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r2 = r2.iterator()
        L1a:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L2e
            java.lang.Object r4 = r2.next()
            com.apple.android.music.settings2.model.DownloadedMusicViewModel$e r4 = (com.apple.android.music.settings2.model.DownloadedMusicViewModel.e) r4
            java.util.List<com.apple.android.music.settings2.model.DownloadedMusicViewModel$b> r4 = r4.f49735b
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            p042bi.s.D(r4, r3)
            goto L1a
        L2e:
            java.util.ArrayList r2 = new java.util.ArrayList
            r4 = 10
            int r4 = p042bi.p.A(r3, r4)
            r2.<init>(r4)
            java.util.Iterator r3 = r3.iterator()
        L3d:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L4f
            java.lang.Object r4 = r3.next()
            com.apple.android.music.settings2.model.DownloadedMusicViewModel$b r4 = (com.apple.android.music.settings2.model.DownloadedMusicViewModel.b) r4
            java.lang.String r4 = r4.f49715a
            r2.add(r4)
            goto L3d
        L4f:
            java.util.Set r4 = p042bi.v.R0(r2)
            r7 = 0
            r8 = 0
            r2 = 0
            r3 = 0
            r5 = 1
            r6 = 0
            r9 = 115(0x73, float:1.61E-43)
            com.apple.android.music.settings2.model.DownloadedMusicViewModel$c r1 = com.apple.android.music.settings2.model.DownloadedMusicViewModel.c.a(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            boolean r0 = r10.compareAndSet(r0, r1)
            if (r0 == 0) goto L2
            return
    }

    private final java.lang.String sizeTextOf(com.apple.android.music.model.CollectionItemView r5) {
            r4 = this;
            long r0 = r5.getFileSize()
            r5 = 1000(0x3e8, float:1.401E-42)
            long r2 = (long) r5
            long r0 = r0 / r2
            r5 = 1024(0x400, float:1.435E-42)
            long r2 = (long) r5
            long r0 = r0 * r2
            r2 = 0
            int r5 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r5 > 0) goto L14
            r4 = 0
            return r4
        L14:
            android.app.Application r4 = r4.getApplication()
            android.content.Context r4 = r4.getApplicationContext()
            java.lang.String r4 = android.text.format.Formatter.formatFileSize(r4, r0)
            return r4
    }

    private final java.lang.String subtitleOf(com.apple.android.music.model.CollectionItemView r3) {
            r2 = this;
            int r0 = r3.getContentType()
            r1 = 1
            if (r0 == r1) goto L35
            r1 = 3
            if (r0 == r1) goto L15
            r1 = 5
            if (r0 == r1) goto L15
            r1 = 6
            if (r0 == r1) goto L15
            java.lang.String r2 = r3.getSubTitle()
            return r2
        L15:
            int r3 = r2.downloadCountOf(r3)
            android.app.Application r2 = r2.getApplication()
            android.content.Context r2 = r2.getApplicationContext()
            android.content.res.Resources r2 = r2.getResources()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            r1 = 2131886128(0x7f120030, float:1.9406826E38)
            java.lang.String r2 = r2.getQuantityString(r1, r3, r0)
            return r2
        L35:
            r2 = 0
            return r2
    }

    private final com.apple.android.music.settings2.model.DownloadedMusicViewModel.b toRow(java.lang.String r14, com.apple.android.music.model.CollectionItemView r15) {
            r13 = this;
            int r0 = r15.getContentType()
            boolean r8 = r13.isContainerType(r0)
            com.apple.android.music.settings2.model.DownloadedMusicViewModel$b r1 = new com.apple.android.music.settings2.model.DownloadedMusicViewModel$b
            java.lang.String r0 = r15.getTitle()
            if (r0 != 0) goto L12
            java.lang.String r0 = ""
        L12:
            r3 = r0
            java.lang.String r4 = r13.subtitleOf(r15)
            java.lang.String r5 = r13.sizeTextOf(r15)
            Sa.M r6 = new Sa.M
            float r0 = r15.getImageAspectRatio()
            int r2 = r15.getContentType()
            r7 = 6
            r9 = 0
            if (r2 != r7) goto L2b
            r2 = 1
            goto L2c
        L2b:
            r2 = r9
        L2c:
            r7 = 0
            r6.<init>(r7, r0, r2)
            int r7 = r13.downloadCountOf(r15)
            if (r8 == 0) goto L3a
            int r9 = r15.getContentType()
        L3a:
            if (r8 == 0) goto L41
            long r10 = r15.getPersistentId()
            goto L43
        L41:
            r10 = 0
        L43:
            r12 = 128(0x80, float:1.8E-43)
            r2 = r14
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r12)
            return r1
    }

    public final void deleteSelected() {
            r15 = this;
            Qj.j0<com.apple.android.music.settings2.model.DownloadedMusicViewModel$c> r0 = r15._state
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.settings2.model.DownloadedMusicViewModel$c r0 = (com.apple.android.music.settings2.model.DownloadedMusicViewModel.c) r0
            java.util.Set<java.lang.String> r2 = r0.f49727c
            boolean r2 = r2.isEmpty()
            if (r2 != 0) goto Lca
            boolean r2 = r0.f49729e
            if (r2 == 0) goto L16
            goto Lca
        L16:
            java.util.List<com.apple.android.music.settings2.model.DownloadedMusicViewModel$e> r2 = r0.f49725a
            if (r2 != 0) goto L1c
            bi.x r2 = p042bi.x.f36258a
        L1c:
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r2 = r2.iterator()
        L27:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L3b
            java.lang.Object r4 = r2.next()
            com.apple.android.music.settings2.model.DownloadedMusicViewModel$e r4 = (com.apple.android.music.settings2.model.DownloadedMusicViewModel.e) r4
            java.util.List<com.apple.android.music.settings2.model.DownloadedMusicViewModel$b> r4 = r4.f49735b
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            p042bi.s.D(r4, r3)
            goto L27
        L3b:
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r3 = r3.iterator()
        L44:
            boolean r4 = r3.hasNext()
            java.util.Set<java.lang.String> r5 = r0.f49727c
            if (r4 == 0) goto L5f
            java.lang.Object r4 = r3.next()
            r6 = r4
            com.apple.android.music.settings2.model.DownloadedMusicViewModel$b r6 = (com.apple.android.music.settings2.model.DownloadedMusicViewModel.b) r6
            java.lang.String r6 = r6.f49715a
            boolean r5 = r5.contains(r6)
            if (r5 == 0) goto L44
            r2.add(r4)
            goto L44
        L5f:
            java.util.Iterator r2 = r2.iterator()
            r3 = 0
        L64:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L74
            java.lang.Object r4 = r2.next()
            com.apple.android.music.settings2.model.DownloadedMusicViewModel$b r4 = (com.apple.android.music.settings2.model.DownloadedMusicViewModel.b) r4
            int r4 = r4.f49720f
            int r3 = r3 + r4
            goto L64
        L74:
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.Iterator r2 = r5.iterator()
        L7f:
            boolean r5 = r2.hasNext()
            if (r5 == 0) goto L99
            java.lang.Object r5 = r2.next()
            java.lang.String r5 = (java.lang.String) r5
            java.util.Map<java.lang.String, ? extends com.apple.android.music.model.CollectionItemView> r6 = r15.itemsByKey
            java.lang.Object r5 = r6.get(r5)
            com.apple.android.music.model.CollectionItemView r5 = (com.apple.android.music.model.CollectionItemView) r5
            if (r5 == 0) goto L7f
            r4.add(r5)
            goto L7f
        L99:
            Qj.j0<com.apple.android.music.settings2.model.DownloadedMusicViewModel$c> r2 = r15._state
        L9b:
            java.lang.Object r5 = r2.getValue()
            r6 = r5
            com.apple.android.music.settings2.model.DownloadedMusicViewModel$c r6 = (com.apple.android.music.settings2.model.DownloadedMusicViewModel.c) r6
            r12 = 0
            r13 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 1
            r14 = 111(0x6f, float:1.56E-43)
            com.apple.android.music.settings2.model.DownloadedMusicViewModel$c r6 = com.apple.android.music.settings2.model.DownloadedMusicViewModel.c.a(r6, r7, r8, r9, r10, r11, r12, r13, r14)
            boolean r5 = r2.compareAndSet(r5, r6)
            if (r5 == 0) goto L9b
            u3.a r6 = androidx.lifecycle.c0.a(r15)
            com.apple.android.music.settings2.model.DownloadedMusicViewModel$g r2 = new com.apple.android.music.settings2.model.DownloadedMusicViewModel$g
            r5 = 0
            r7 = r2
            r2 = r3
            boolean r3 = r0.f49728d
            r1 = r15
            r0 = r7
            r0.<init>(r1, r2, r3, r4, r5)
            r1 = 3
            r2 = 0
            Nj.C1699g.c(r6, r2, r2, r0, r1)
        Lca:
            return
    }

    public final Qj.x0<java.util.Map<java.lang.String, java.lang.String>> getArtworkUrls() {
            r0 = this;
            Qj.x0<java.util.Map<java.lang.String, java.lang.String>> r0 = r0.artworkUrls
            return r0
    }

    public final java.lang.String getPageTitle() {
            r0 = this;
            java.lang.String r0 = r0.pageTitle
            return r0
    }

    public final java.util.List<com.apple.android.music.settings2.model.b> getPreferenceItems(com.apple.android.music.settings2.model.DownloadedMusicViewModel.c r25, java.util.Map<java.lang.String, java.lang.String> r26, p308oi.l<? super com.apple.android.music.settings2.model.DownloadedMusicViewModel.b, kotlin.Unit> r27) {
            r24 = this;
            r0 = r25
            r1 = r26
            r2 = r27
            java.lang.String r3 = "currentState"
            kotlin.jvm.internal.l.g(r0, r3)
            java.lang.String r3 = "artworkUrls"
            kotlin.jvm.internal.l.g(r1, r3)
            java.lang.String r3 = "onContainerClick"
            kotlin.jvm.internal.l.g(r2, r3)
            java.util.List<com.apple.android.music.settings2.model.DownloadedMusicViewModel$e> r3 = r0.f49725a
            if (r3 != 0) goto L1b
            bi.x r3 = p042bi.x.f36258a
        L1b:
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.ArrayList r4 = new java.util.ArrayList
            r5 = 10
            int r6 = p042bi.p.A(r3, r5)
            r4.<init>(r6)
            java.util.Iterator r3 = r3.iterator()
        L2c:
            boolean r6 = r3.hasNext()
            if (r6 == 0) goto Ld1
            java.lang.Object r6 = r3.next()
            com.apple.android.music.settings2.model.DownloadedMusicViewModel$e r6 = (com.apple.android.music.settings2.model.DownloadedMusicViewModel.e) r6
            java.lang.String r7 = r6.f49734a
            java.util.List<com.apple.android.music.settings2.model.DownloadedMusicViewModel$b> r6 = r6.f49735b
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.ArrayList r8 = new java.util.ArrayList
            int r9 = p042bi.p.A(r6, r5)
            r8.<init>(r9)
            java.util.Iterator r6 = r6.iterator()
        L4b:
            boolean r9 = r6.hasNext()
            r10 = 0
            if (r9 == 0) goto Lc3
            java.lang.Object r9 = r6.next()
            com.apple.android.music.settings2.model.DownloadedMusicViewModel$b r9 = (com.apple.android.music.settings2.model.DownloadedMusicViewModel.b) r9
            Sa.M r11 = r9.f49719e
            java.lang.String r12 = r9.f49715a
            if (r11 == 0) goto L70
            java.lang.Object r10 = r1.get(r12)
            java.lang.String r10 = (java.lang.String) r10
            Sa.M r13 = new Sa.M
            float r14 = r11.f19219b
            boolean r11 = r11.f19220c
            r13.<init>(r10, r14, r11)
            r19 = r13
            goto L72
        L70:
            r19 = r10
        L72:
            java.lang.String r10 = r9.f49716b
            boolean r11 = r0.f49726b
            if (r11 != 0) goto L9c
            boolean r13 = r9.f49721g
            if (r13 == 0) goto L9c
            com.apple.android.music.settings2.model.b$b$b r15 = new com.apple.android.music.settings2.model.b$b$b
            Sa.u r11 = new Sa.u
            r12 = 0
            r11.<init>(r2, r12, r9)
            r18 = 0
            java.lang.String r12 = r9.f49718d
            java.lang.String r9 = r9.f49717c
            r22 = 330(0x14a, float:4.62E-43)
            r17 = r9
            r16 = r10
            r21 = r11
            r20 = r19
            r19 = r12
            r15.<init>(r16, r17, r18, r19, r20, r21, r22)
            r13 = r24
            goto Lbf
        L9c:
            r16 = r10
            java.util.Set<java.lang.String> r10 = r0.f49727c
            boolean r21 = r10.contains(r12)
            com.apple.android.music.settings2.model.b$b$c r15 = new com.apple.android.music.settings2.model.b$b$c
            Sa.v r10 = new Sa.v
            r12 = 0
            r13 = r24
            r10.<init>(r13, r12, r9)
            java.lang.String r12 = r9.f49717c
            java.lang.String r9 = r9.f49718d
            r23 = 2
            r18 = r9
            r22 = r10
            r20 = r11
            r17 = r12
            r15.<init>(r16, r17, r18, r19, r20, r21, r22, r23)
        Lbf:
            r8.add(r15)
            goto L4b
        Lc3:
            r13 = r24
            com.apple.android.music.settings2.model.b$a r6 = new com.apple.android.music.settings2.model.b$a
            r9 = 58
            r6.<init>(r7, r8, r10, r9)
            r4.add(r6)
            goto L2c
        Ld1:
            return r4
    }

    public final p202ja.E0 getSettingsManager() {
            r0 = this;
            ja.E0 r0 = r0.settingsManager
            return r0
    }

    public final Qj.x0<com.apple.android.music.settings2.model.DownloadedMusicViewModel.c> getState() {
            r0 = this;
            Qj.x0<com.apple.android.music.settings2.model.DownloadedMusicViewModel$c> r0 = r0.state
            return r0
    }

    public final void refresh() {
            r3 = this;
            boolean r0 = r3.isLoading
            if (r0 != 0) goto L22
            Qj.j0<com.apple.android.music.settings2.model.DownloadedMusicViewModel$c> r0 = r3._state
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.settings2.model.DownloadedMusicViewModel$c r0 = (com.apple.android.music.settings2.model.DownloadedMusicViewModel.c) r0
            boolean r0 = r0.f49729e
            if (r0 == 0) goto L11
            goto L22
        L11:
            r0 = 1
            r3.isLoading = r0
            u3.a r0 = androidx.lifecycle.c0.a(r3)
            com.apple.android.music.settings2.model.DownloadedMusicViewModel$j r1 = new com.apple.android.music.settings2.model.DownloadedMusicViewModel$j
            r2 = 0
            r1.<init>(r3, r2)
            r3 = 3
            Nj.C1699g.c(r0, r2, r2, r1, r3)
        L22:
            return
    }

    public final void setEditMode(boolean r11) {
            r10 = this;
            Qj.j0<com.apple.android.music.settings2.model.DownloadedMusicViewModel$c> r10 = r10._state
        L2:
            java.lang.Object r0 = r10.getValue()
            r1 = r0
            com.apple.android.music.settings2.model.DownloadedMusicViewModel$c r1 = (com.apple.android.music.settings2.model.DownloadedMusicViewModel.c) r1
            if (r11 == 0) goto Lf
            java.util.Set<java.lang.String> r2 = r1.f49727c
        Ld:
            r4 = r2
            goto L12
        Lf:
            bi.z r2 = p042bi.z.f36260a
            goto Ld
        L12:
            if (r11 == 0) goto L1b
            boolean r2 = r1.f49728d
            if (r2 == 0) goto L1b
            r2 = 1
        L19:
            r5 = r2
            goto L1d
        L1b:
            r2 = 0
            goto L19
        L1d:
            r7 = 0
            r8 = 0
            r2 = 0
            r6 = 0
            r9 = 113(0x71, float:1.58E-43)
            r3 = r11
            com.apple.android.music.settings2.model.DownloadedMusicViewModel$c r11 = com.apple.android.music.settings2.model.DownloadedMusicViewModel.c.a(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            boolean r11 = r10.compareAndSet(r0, r11)
            if (r11 == 0) goto L2f
            return
        L2f:
            r11 = r3
            goto L2
    }

    public final void setSelection(com.apple.android.music.settings2.model.DownloadedMusicViewModel.b r11, boolean r12) {
            r10 = this;
            java.lang.String r0 = "item"
            kotlin.jvm.internal.l.g(r11, r0)
            boolean r0 = r11.f49722h
            if (r0 == 0) goto L13
            if (r12 == 0) goto Lf
            r10.selectAll()
            return
        Lf:
            r10.clearSelection()
            return
        L13:
            Qj.j0<com.apple.android.music.settings2.model.DownloadedMusicViewModel$c> r10 = r10._state
        L15:
            java.lang.Object r0 = r10.getValue()
            r1 = r0
            com.apple.android.music.settings2.model.DownloadedMusicViewModel$c r1 = (com.apple.android.music.settings2.model.DownloadedMusicViewModel.c) r1
            java.lang.String r2 = r11.f49715a
            if (r12 == 0) goto L33
            java.util.Set<java.lang.String> r3 = r1.f49727c
            java.util.LinkedHashSet r4 = p042bi.L.v(r3, r2)
            r7 = 0
            r8 = 0
            r2 = 0
            r3 = 0
            r5 = 0
            r6 = 0
            r9 = 123(0x7b, float:1.72E-43)
            com.apple.android.music.settings2.model.DownloadedMusicViewModel$c r1 = com.apple.android.music.settings2.model.DownloadedMusicViewModel.c.a(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            goto L4b
        L33:
            java.util.Set<java.lang.String> r3 = r1.f49727c
            java.util.LinkedHashSet r2 = p042bi.L.r(r3, r2)
            java.lang.String r3 = "all_downloads"
            java.util.LinkedHashSet r4 = p042bi.L.r(r2, r3)
            r7 = 0
            r8 = 0
            r2 = 0
            r3 = 0
            r5 = 0
            r6 = 0
            r9 = 115(0x73, float:1.61E-43)
            com.apple.android.music.settings2.model.DownloadedMusicViewModel$c r1 = com.apple.android.music.settings2.model.DownloadedMusicViewModel.c.a(r1, r2, r3, r4, r5, r6, r7, r8, r9)
        L4b:
            boolean r0 = r10.compareAndSet(r0, r1)
            if (r0 == 0) goto L15
            return
    }
}
