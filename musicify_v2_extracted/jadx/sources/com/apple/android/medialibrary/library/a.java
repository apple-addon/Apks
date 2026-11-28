package com.apple.android.medialibrary.library;

import A6.e;
import D1.v;
import F6.k;
import F6.n;
import G6.g;
import G6.i;
import G6.j;
import I6.A;
import I6.C;
import I6.C1307c;
import I6.C1308d;
import I6.C1312h;
import I6.C1313i;
import I6.C1314j;
import I6.C1317m;
import I6.C1319o;
import I6.C1321q;
import I6.C1324u;
import I6.C1325v;
import I6.D;
import I6.F;
import I6.G;
import I6.H;
import I6.I;
import I6.K;
import I6.L;
import I6.M;
import I6.Q;
import I6.T;
import I6.V;
import I6.r;
import I6.w;
import J6.f;
import Mh.d;
import Oh.o;
import Xh.c;
import android.content.Context;
import com.apple.android.medialibrary.javanative.medialibrary.callbacks.CloudServiceNotificationCallback;
import com.apple.android.medialibrary.javanative.medialibrary.callbacks.DownloaderServiceCallback;
import com.apple.android.medialibrary.javanative.medialibrary.callbacks.LibraryEntityChangedCallback;
import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistSessionNative;
import com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.PlaylistDialogJNIConnectorKotlin;
import com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.RequestContextKotlin;
import com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.SSAccountJNIConnectorKotlin;
import com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.SSBagJNIConnectorKotlin;
import com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.SSLookupJNIConnectorKotlin;
import com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.SSNetworkJNIConnectorKotlin;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.medialibrary.results.h;
import com.apple.android.mediaservices.javanative.utils.SVErrorReporter;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.U0;
import com.apple.android.music.V0;
import com.apple.android.music.W0;
import com.apple.android.music.X0;
import com.apple.android.music.model.CollectionItemView;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.Supplier;
import kotlin.Pair;
import kotlin.jvm.internal.l;
import p242la.C5335f0;
import p522zh.m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements MediaLibrary, g {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static a f37766E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public static final c f37767F = c.p();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final SSAccountJNIConnectorKotlin f37768A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final SSLookupJNIConnectorKotlin f37769B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final PlaylistDialogJNIConnectorKotlin f37770C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final SVErrorReporter.SVErrorReporterPtr f37771D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RequestContextKotlin.RequestContextKotlinPtr f37772a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AppleMusicApplication.d f37773b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f37774c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final E6.a f37775d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final E5.b f37776e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final CloudServiceNotificationCallback f37777f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public SVMediaLibrary.SVMediaLibraryPtr f37778g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public MediaLibrary.MediaLibraryState f37779h = MediaLibrary.MediaLibraryState.IDLE;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final HashMap<Integer, f> f37780i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final O6.a f37781j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public SVMediaError f37782k;
    public final AtomicLong l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final AtomicLong f37783m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f37784n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final com.apple.android.music.download.b f37785o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final c f37786p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final c f37787q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Xh.b f37788r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Xh.b f37789s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final Xh.b f37790t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final boolean f37791u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public h f37792v;
    public final DownloaderServiceCallback w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final LibraryEntityChangedCallback f37793x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final SSNetworkJNIConnectorKotlin f37794y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final SSBagJNIConnectorKotlin f37795z;

    /* JADX INFO: renamed from: com.apple.android.medialibrary.library.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class C0458a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f37796a;

        static {
            int[] iArr = new int[h.a.values().length];
            f37796a = iArr;
            try {
                iArr[h.a.InitialLoadContainersFailed.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f37796a[h.a.InitialLoadLyricsFailed.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f37796a[h.a.InitialLoadLikesFailed.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final a f37797a;

        public b(a aVar) {
            this.f37797a = aVar;
        }

        public final synchronized void a(SVMediaError sVMediaError) {
            this.f37797a.f37782k = sVMediaError;
        }

        public final synchronized void b(MediaLibrary.MediaLibraryState mediaLibraryState) {
            Objects.toString(mediaLibraryState);
            Objects.toString(this.f37797a.f37779h);
            a aVar = a.f37766E;
            this.f37797a.f37779h = mediaLibraryState;
        }
    }

    public a(Context context, com.apple.android.music.download.b bVar, boolean z10, SVErrorReporter.SVErrorReporterPtr sVErrorReporterPtr, boolean z11, AppleMusicApplication.d dVar, X0 x10, V0 v9, U0 u9, W0 w10, PlaylistDialogJNIConnectorKotlin playlistDialogJNIConnectorKotlin) throws A6.b {
        Objects.requireNonNull(playlistDialogJNIConnectorKotlin, "playlistDialogConnector");
        this.f37770C = playlistDialogJNIConnectorKotlin;
        RequestContextKotlin.RequestContextKotlinPtr requestContextKotlinPtrCreate = RequestContextKotlin.RequestContextKotlinPtr.create();
        this.f37772a = requestContextKotlinPtrCreate;
        requestContextKotlinPtrCreate.get().setPreferredAccountDSID(v.e().a().dsid());
        requestContextKotlinPtrCreate.get().setDeviceFPGUID(C5335f0.z().a().a());
        requestContextKotlinPtrCreate.get().setStoreFrontIdentifier(v.e().k());
        requestContextKotlinPtrCreate.get().setShowDuplicatesDialog(playlistDialogJNIConnectorKotlin);
        String str = context.getApplicationInfo().name;
        if (str != null) {
            str.endsWith("SVMediaLibraryApplication");
        }
        this.f37777f = (CloudServiceNotificationCallback) Objects.requireNonNullElseGet(null, new Supplier() { // from class: A6.d
            @Override // java.util.function.Supplier
            public final Object get() {
                com.apple.android.medialibrary.library.a aVar = this.f330a;
                aVar.getClass();
                return new CloudServiceNotificationCallback(new i(aVar, 0));
            }
        });
        this.f37793x = new LibraryEntityChangedCallback(new e(this, 0));
        this.f37794y = new SSNetworkJNIConnectorKotlin(x10);
        this.f37795z = new SSBagJNIConnectorKotlin(v9);
        this.f37768A = new SSAccountJNIConnectorKotlin(u9);
        this.f37769B = new SSLookupJNIConnectorKotlin(w10);
        this.w = new DownloaderServiceCallback(dVar);
        this.f37774c = context;
        this.f37780i = new HashMap<>();
        E6.a aVar = new E6.a();
        aVar.f3198a = new HashSet();
        this.f37775d = aVar;
        E5.b bVar2 = new E5.b();
        bVar2.f3194a = new AtomicInteger(0);
        this.f37776e = bVar2;
        O6.a aVar2 = new O6.a();
        aVar2.f14777a = new ConcurrentHashMap(7);
        this.f37781j = aVar2;
        AtomicLong atomicLong = new AtomicLong(L6.a.d(context).f11624a.getLong("cloud_revision", 0L));
        this.l = atomicLong;
        this.f37783m = new AtomicLong();
        this.f37785o = bVar;
        this.f37784n = z10;
        this.f37786p = c.p();
        this.f37787q = c.p();
        this.f37788r = new Xh.b();
        this.f37789s = new Xh.b();
        this.f37790t = new Xh.b();
        this.f37791u = z11;
        this.f37773b = dVar;
        this.f37771D = sVErrorReporterPtr;
        Objects.toString(atomicLong);
    }

    public static synchronized m<SVMediaError> Y(Context context) {
        a aVar;
        try {
            Objects.toString(f37766E);
            aVar = f37766E;
        } catch (Throwable th2) {
            throw th2;
        }
        return aVar != null ? aVar.o0(context).h(new A6.f(0)) : m.e(new A6.b("ERROR invalid instance"));
    }

    public static synchronized MediaLibrary Z(Context context, com.apple.android.music.download.b bVar, boolean z10, SVErrorReporter.SVErrorReporterPtr sVErrorReporterPtr, boolean z11, AppleMusicApplication.d dVar, X0 x10, V0 v9, U0 u9, W0 w10, PlaylistDialogJNIConnectorKotlin playlistDialogJNIConnectorKotlin) throws A6.b {
        if (f37766E == null) {
            try {
                f37766E = new a(context, bVar, z10, sVErrorReporterPtr, z11, dVar, x10, v9, u9, w10, playlistDialogJNIConnectorKotlin);
                f37767F.c(Boolean.TRUE);
            } catch (A6.b e10) {
                f37767F.c(Boolean.FALSE);
                throw e10;
            }
        }
        Objects.toString(d0());
        return f37766E;
    }

    public static synchronized MediaLibrary d0() {
        return f37766E;
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    public final Xh.b A() {
        return this.f37788r;
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    public final m<com.apple.android.medialibrary.results.c> B(MediaLibrary.a aVar) {
        if (!isReady()) {
            return m.e(new A6.b("setAddToFavoritesBehavior error, state = " + this.f37779h));
        }
        int i10 = G.f7230h;
        SVMediaLibrary.SVMediaLibraryPtr library = this.f37778g;
        l.g(library, "library");
        E6.a operationManager = this.f37775d;
        l.g(operationManager, "operationManager");
        E5.b idGenerator = this.f37776e;
        l.g(idGenerator, "idGenerator");
        G g10 = new G(library, aVar, this, ((AtomicInteger) idGenerator.f3194a).getAndIncrement());
        ExecutorService executorService = V.f7270e;
        o oVar = Wh.a.f25060a;
        return new Mh.g(new d(new Mh.f(g10.l(new Oh.d(executorService)), new i(g10, operationManager)), new G6.h(g10, operationManager)), new j(g10, operationManager));
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    public final m<com.apple.android.medialibrary.results.l> C(M6.d dVar, N6.g gVar) {
        LinkedList linkedList = new LinkedList();
        linkedList.add(dVar);
        return D(linkedList, gVar);
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    public final m<com.apple.android.medialibrary.results.l> D(List<M6.d> list, N6.g gVar) {
        if (!r()) {
            return m.e(new A6.b("queryEntitiesMetadata error, state = " + this.f37779h));
        }
        SVMediaLibrary.SVMediaLibraryPtr sVMediaLibraryPtr = this.f37778g;
        k kVar = new k(((AtomicInteger) this.f37776e.f3194a).getAndIncrement(), "k", this);
        kVar.f3933f = sVMediaLibraryPtr;
        kVar.f3934g = list;
        kVar.f3935h = gVar;
        ExecutorService executorService = n.f3939e;
        o oVar = Wh.a.f25060a;
        Mh.o oVarL = kVar.l(new Oh.d(executorService));
        E6.a aVar = this.f37775d;
        return new Mh.g(new d(new Mh.f(oVarL, new i(kVar, aVar)), new G6.h(kVar, aVar)), new j(kVar, aVar));
    }

    @Override // G6.g
    public final boolean E() {
        h hVar = this.f37792v;
        if (this.f37779h != MediaLibrary.MediaLibraryState.ERROR || hVar == null) {
            return false;
        }
        int i10 = C0458a.f37796a[hVar.f37822a.ordinal()];
        return i10 == 1 || i10 == 2 || i10 == 3;
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    public final m<com.apple.android.medialibrary.results.l> F(M6.d dVar, N6.g gVar) {
        if (!r()) {
            return m.e(new A6.b("queryTVSeasonsFromShow error, state = " + this.f37779h));
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(dVar);
        N6.h hVar = (N6.h) gVar;
        hVar.l(arrayList);
        hVar.f13175o = N6.h.b.TVSEASONS_FROM_SHOW;
        return F6.g.u(this.f37778g, gVar, this.f37775d, this, this.f37776e);
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    public final m<com.apple.android.medialibrary.results.l> G(N6.g gVar) {
        if (r()) {
            ((N6.h) gVar).f13175o = N6.h.b.TVSEASONS_FROM_LIBRARY;
            return F6.g.u(this.f37778g, gVar, this.f37775d, this, this.f37776e);
        }
        return m.e(new A6.b("queryTVSeasonsFromLibrary error, state = " + this.f37779h));
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    public final m<com.apple.android.medialibrary.results.l> H(M6.d dVar, N6.g gVar) {
        if (!r()) {
            return m.e(new A6.b("queryAlbumsFromComposer error, state = " + this.f37779h));
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(dVar);
        N6.h hVar = (N6.h) gVar;
        hVar.l(arrayList);
        hVar.f13175o = N6.h.b.ALBUMS_FROM_COMPOSER;
        return F6.g.u(this.f37778g, gVar, this.f37775d, this, this.f37776e);
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    public final m<com.apple.android.medialibrary.results.c> I(MediaLibrary.b bVar) {
        if (!isReady()) {
            return m.e(new A6.b("setAddToPlaylistBehavior error, state = " + this.f37779h));
        }
        SVMediaLibrary.SVMediaLibraryPtr sVMediaLibraryPtr = this.f37778g;
        H h3 = new H(((AtomicInteger) this.f37776e.f3194a).getAndIncrement(), "H", this);
        h3.f7233f = sVMediaLibraryPtr;
        h3.f7234g = bVar;
        ExecutorService executorService = V.f7270e;
        o oVar = Wh.a.f25060a;
        Mh.o oVarL = h3.l(new Oh.d(executorService));
        E6.a aVar = this.f37775d;
        return new Mh.g(new d(new Mh.f(oVarL, new i(h3, aVar)), new G6.h(h3, aVar)), new j(h3, aVar));
    }

    @Override // G6.g
    public final boolean J() {
        return isReady();
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    public final m<com.apple.android.medialibrary.results.l> K(N6.g gVar) {
        if (r()) {
            ((N6.h) gVar).f13175o = N6.h.b.TVSHOWS_FROM_LIBRARY;
            return F6.g.u(this.f37778g, gVar, this.f37775d, this, this.f37776e);
        }
        return m.e(new A6.b("queryTVShowsFromLibrary error, state = " + this.f37779h));
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    public final m<com.apple.android.medialibrary.results.l> L(N6.g gVar) {
        if (r()) {
            ((N6.h) gVar).f13175o = N6.h.b.COMPOSERS_FROM_LIBRARY;
            return F6.g.u(this.f37778g, gVar, this.f37775d, this, this.f37776e);
        }
        return m.e(new A6.b("queryComposersFromLibrary error, state = " + this.f37779h));
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    public final m<com.apple.android.medialibrary.results.l> M(M6.d dVar, N6.g gVar) {
        if (!r()) {
            return m.e(new A6.b("queryAlbumsFromGenre error, state = " + this.f37779h));
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(dVar);
        N6.h hVar = (N6.h) gVar;
        hVar.l(arrayList);
        hVar.f13175o = N6.h.b.ALBUMS_FROM_GENRE;
        return F6.g.u(this.f37778g, gVar, this.f37775d, this, this.f37776e);
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    public final m<com.apple.android.medialibrary.results.l> N(M6.d dVar, N6.g gVar) {
        if (!r()) {
            return m.e(new A6.b("queryItemsFromComposer error, state = " + this.f37779h));
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(dVar);
        N6.h hVar = (N6.h) gVar;
        hVar.l(arrayList);
        hVar.f13175o = N6.h.b.ITEMS_FROM_COMPOSER;
        return F6.g.u(this.f37778g, gVar, this.f37775d, this, this.f37776e);
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    public final m<com.apple.android.medialibrary.results.l> O(N6.g gVar) {
        if (r()) {
            ((N6.h) gVar).f13175o = N6.h.b.GENRES_FROM_LIBRARY;
            return F6.g.u(this.f37778g, gVar, this.f37775d, this, this.f37776e);
        }
        return m.e(new A6.b("queryGenresFromLibrary error, state = " + this.f37779h));
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    public final m<com.apple.android.medialibrary.results.l> P(M6.d dVar) {
        return C(dVar, null);
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    public final m<com.apple.android.medialibrary.results.l> Q(M6.d dVar, N6.g gVar) {
        if (!r()) {
            return m.e(new A6.b("queryTVEpisodesFromSeason error, state = " + this.f37779h));
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(dVar);
        N6.h hVar = (N6.h) gVar;
        hVar.l(arrayList);
        hVar.f13175o = N6.h.b.TVEPISODES_FROM_SEASON;
        return F6.g.u(this.f37778g, gVar, this.f37775d, this, this.f37776e);
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    public final m<com.apple.android.medialibrary.results.l> R(N6.g gVar) {
        if (r()) {
            ((N6.h) gVar).f13175o = N6.h.b.PLAYLISTS_FROM_LIBRARY;
            return F6.g.u(this.f37778g, gVar, this.f37775d, this, this.f37776e);
        }
        return m.e(new A6.b("queryPlaylistsFromLibrary error, state = " + this.f37779h));
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    public final Xh.b S() {
        return this.f37790t;
    }

    public final m<SVMediaError> T(M6.d dVar, CollectionItemView sourceCollectionItemView, String str, boolean z10) {
        if (!isReady()) {
            return m.e(new A6.b("addItemToPlaylist error, state = " + this.f37779h));
        }
        int i10 = C1308d.f7282k;
        SVMediaLibrary.SVMediaLibraryPtr library = this.f37778g;
        l.g(library, "library");
        l.g(sourceCollectionItemView, "sourceCollectionItemView");
        E6.a operationManager = this.f37775d;
        l.g(operationManager, "operationManager");
        E5.b idGenerator = this.f37776e;
        l.g(idGenerator, "idGenerator");
        C1308d c1308d = new C1308d(library, dVar, z10, sourceCollectionItemView, this, ((AtomicInteger) idGenerator.f3194a).getAndIncrement(), str);
        ExecutorService executorService = V.f7270e;
        o oVar = Wh.a.f25060a;
        return new Mh.g(new d(new Mh.f(c1308d.l(new Oh.d(executorService)), new i(c1308d, operationManager)), new G6.h(c1308d, operationManager)), new j(c1308d, operationManager));
    }

    public final m<p472x6.a> U(M6.d dVar, Pair<String, Boolean>[] approvalActionData) {
        if (!isReady()) {
            return m.e(new A6.b("approveCollaboration error, state = " + this.f37779h));
        }
        SVMediaLibrary.SVMediaLibraryPtr library = this.f37778g;
        String str = C1312h.f7302i;
        E6.a operationManager = this.f37775d;
        l.g(operationManager, "operationManager");
        E5.b idGenerator = this.f37776e;
        l.g(idGenerator, "idGenerator");
        l.g(library, "library");
        l.g(approvalActionData, "approvalActionData");
        C1312h c1312h = new C1312h(((AtomicInteger) idGenerator.f3194a).getAndIncrement(), this, library, dVar, approvalActionData);
        ExecutorService executorService = V.f7270e;
        o oVar = Wh.a.f25060a;
        return new Mh.g(new d(new Mh.f(c1312h.l(new Oh.d(executorService)), new i(c1312h, operationManager)), new G6.h(c1312h, operationManager)), new j(c1312h, operationManager));
    }

    public final m<p472x6.a> V(M6.d dVar, boolean z10) {
        if (!isReady()) {
            return m.e(new A6.b("changeCollaborationInviteType error, state = " + this.f37779h));
        }
        SVMediaLibrary.SVMediaLibraryPtr library = this.f37778g;
        String str = C1313i.f7306i;
        E6.a operationManager = this.f37775d;
        l.g(operationManager, "operationManager");
        E5.b idGenerator = this.f37776e;
        l.g(idGenerator, "idGenerator");
        l.g(library, "library");
        C1313i c1313i = new C1313i(((AtomicInteger) idGenerator.f3194a).getAndIncrement(), this, library, dVar, z10);
        ExecutorService executorService = V.f7270e;
        o oVar = Wh.a.f25060a;
        return new Mh.g(new d(new Mh.f(c1313i.l(new Oh.d(executorService)), new i(c1313i, operationManager)), new G6.h(c1313i, operationManager)), new j(c1313i, operationManager));
    }

    public final m<SVMediaError> W() {
        if (isReady()) {
            return C1317m.v(this.f37778g, null, this, this.f37775d, this.f37776e);
        }
        return m.e(new A6.b("clearDownloadedItems error, state = " + this.f37779h));
    }

    public final m X(ArrayList arrayList) {
        if (isReady()) {
            return C1317m.v(this.f37778g, arrayList, this, this.f37775d, this.f37776e);
        }
        return m.e(new A6.b("clearDownloadedItems error, state = " + this.f37779h));
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    public final m a(ArrayList arrayList) {
        if (!isReady()) {
            return m.e(new A6.b("addToLibrary error, state = " + this.f37779h));
        }
        SVMediaLibrary.SVMediaLibraryPtr sVMediaLibraryPtr = this.f37778g;
        C1307c c1307c = new C1307c(((AtomicInteger) this.f37776e.f3194a).getAndIncrement(), "c", this);
        c1307c.f7279f = sVMediaLibraryPtr;
        c1307c.f7280g = arrayList;
        c1307c.f7281h = true;
        ExecutorService executorService = V.f7270e;
        o oVar = Wh.a.f25060a;
        Mh.o oVarL = c1307c.l(new Oh.d(executorService));
        E6.a aVar = this.f37775d;
        return new Mh.g(new d(new Mh.f(oVarL, new i(c1307c, aVar)), new G6.h(c1307c, aVar)), new j(c1307c, aVar));
    }

    public final long a0() {
        if (r()) {
            return this.f37778g.get().libraryDownloadRevisionNumber();
        }
        return -1L;
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    public final m b(List entities, List looksUps) {
        if (!isReady()) {
            return m.e(new A6.b("setItemLikeState error, state = " + this.f37779h));
        }
        SVMediaLibrary.SVMediaLibraryPtr library = this.f37778g;
        int i10 = L.f7245j;
        l.g(library, "library");
        l.g(entities, "entities");
        l.g(looksUps, "looksUps");
        E5.b idGenerator = this.f37776e;
        l.g(idGenerator, "idGenerator");
        L l = new L(library, entities, looksUps, this, ((AtomicInteger) idGenerator.f3194a).getAndIncrement());
        ExecutorService executorService = V.f7270e;
        o oVar = Wh.a.f25060a;
        Mh.o oVarL = l.l(new Oh.d(executorService));
        E6.a aVar = this.f37775d;
        return new Mh.g(new d(new Mh.f(oVarL, new i(l, aVar)), new G6.h(l, aVar)), new j(l, aVar));
    }

    public final m<p472x6.a> b0(M6.d dVar) {
        if (!isReady()) {
            return m.e(new A6.b("endCollaboration error, state = " + this.f37779h));
        }
        SVMediaLibrary.SVMediaLibraryPtr library = this.f37778g;
        String str = r.f7339h;
        E6.a operationManager = this.f37775d;
        l.g(operationManager, "operationManager");
        E5.b idGenerator = this.f37776e;
        l.g(idGenerator, "idGenerator");
        l.g(library, "library");
        r rVar = new r(((AtomicInteger) idGenerator.f3194a).getAndIncrement(), dVar, library, this);
        ExecutorService executorService = V.f7270e;
        o oVar = Wh.a.f25060a;
        return new Mh.g(new d(new Mh.f(rVar.l(new Oh.d(executorService)), new i(rVar, operationManager)), new G6.h(rVar, operationManager)), new j(rVar, operationManager));
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    public final h c() {
        return this.f37792v;
    }

    public final m<SVMediaError> c0(Context context) {
        h hVar;
        h.a aVar;
        boolean zE = E();
        b bVar = new b(this);
        Objects.toString(this.f37779h);
        Objects.toString(this.f37792v);
        if (this.f37779h == MediaLibrary.MediaLibraryState.ERROR && (hVar = this.f37792v) != null && (aVar = hVar.f37822a) != null && aVar == h.a.ResourcesFailed) {
            this.f37779h = MediaLibrary.MediaLibraryState.IDLE;
        }
        if (this.f37779h == MediaLibrary.MediaLibraryState.IDLE || zE) {
            C1324u c1324u = new C1324u(context, this.f37785o, this.f37784n, this.f37786p, this.f37787q, bVar, this, ((AtomicInteger) this.f37776e.f3194a).getAndIncrement(), this, this.f37791u);
            ExecutorService executorService = V.f7270e;
            o oVar = Wh.a.f25060a;
            Mh.o oVarL = c1324u.l(new Oh.d(executorService));
            E6.a aVar2 = this.f37775d;
            return new Mh.g(new d(new Mh.f(oVarL, new i(c1324u, aVar2)), new G6.h(c1324u, aVar2)), new j(c1324u, aVar2));
        }
        String str = "ML trying to initialize in an invalid state " + this.f37779h;
        if (str != null && FirebaseCrashlytics.getInstance() != null) {
            FirebaseCrashlytics.getInstance().log(str);
        }
        return m.e(new A6.b("initialize error, state = " + this.f37779h, new SVMediaError(SVMediaError.a.InvalidState)));
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    public final m<com.apple.android.medialibrary.results.l> d(M6.d dVar, N6.g gVar) {
        if (!r()) {
            return m.e(new A6.b("queryItemsFromAlbum error, state = " + this.f37779h));
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(dVar);
        N6.h hVar = (N6.h) gVar;
        hVar.l(arrayList);
        hVar.f13175o = N6.h.b.ITEMS_FROM_ALBUM;
        return F6.g.u(this.f37778g, gVar, this.f37775d, this, this.f37776e);
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    public final m<com.apple.android.medialibrary.results.l> e(M6.d dVar, N6.g gVar) {
        if (!r()) {
            return m.e(new A6.b("queryItemsFromPlaylist error, state = " + this.f37779h));
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(dVar);
        N6.h hVar = (N6.h) gVar;
        hVar.l(arrayList);
        hVar.f13175o = N6.h.b.ITEMS_FROM_PLAYLIST;
        return F6.g.u(this.f37778g, gVar, this.f37775d, this, this.f37776e);
    }

    public final boolean e0() {
        MediaLibrary.MediaLibraryState mediaLibraryState = this.f37779h;
        return mediaLibraryState == MediaLibrary.MediaLibraryState.IMPORT_IN_PROGRESS || mediaLibraryState == MediaLibrary.MediaLibraryState.RESET_SYNC_IMPORT_IN_PROGRESS || mediaLibraryState == MediaLibrary.MediaLibraryState.INITIAL_IMPORT_IN_PROGRESS || mediaLibraryState == MediaLibrary.MediaLibraryState.VALIDATING;
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    public final c f() {
        return this.f37786p;
    }

    public final boolean f0() {
        if (d0() == null) {
            return false;
        }
        MediaLibrary.MediaLibraryState mediaLibraryState = ((a) d0()).f37779h;
        return mediaLibraryState == MediaLibrary.MediaLibraryState.ITEMS_INITIALIZED || mediaLibraryState == MediaLibrary.MediaLibraryState.CONTAINERS_INITIALIZED || mediaLibraryState == MediaLibrary.MediaLibraryState.LYRICS_INITIALIZED || mediaLibraryState == MediaLibrary.MediaLibraryState.TASTES_INITIALIZED;
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    public final m<com.apple.android.medialibrary.results.l> g(N6.g gVar) {
        if (r()) {
            ((N6.h) gVar).f13175o = N6.h.b.ITEMS_FROM_LIBRARY;
            return F6.g.u(this.f37778g, gVar, this.f37775d, this, this.f37776e);
        }
        return m.e(new A6.b("queryItemsFromLibrary error, state = " + this.f37779h));
    }

    public final m<p472x6.a> g0(String playlistGlobalId, String inviteUrl) {
        if (!isReady()) {
            return m.e(new A6.b("joinCollaboration error, state = " + this.f37779h));
        }
        SVMediaLibrary.SVMediaLibraryPtr library = this.f37778g;
        String str = C1325v.f7357i;
        E6.a operationManager = this.f37775d;
        l.g(operationManager, "operationManager");
        E5.b idGenerator = this.f37776e;
        l.g(idGenerator, "idGenerator");
        l.g(library, "library");
        l.g(playlistGlobalId, "playlistGlobalId");
        l.g(inviteUrl, "inviteUrl");
        C1325v c1325v = new C1325v(((AtomicInteger) idGenerator.f3194a).getAndIncrement(), this, library, playlistGlobalId, inviteUrl);
        ExecutorService executorService = V.f7270e;
        o oVar = Wh.a.f25060a;
        return new Mh.g(new d(new Mh.f(c1325v.l(new Oh.d(executorService)), new i(c1325v, operationManager)), new G6.h(c1325v, operationManager)), new j(c1325v, operationManager));
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    public final m<com.apple.android.medialibrary.results.l> h(N6.g gVar) {
        if (r()) {
            ((N6.h) gVar).f13175o = N6.h.b.ARTISTS_FROM_LIBRARY;
            return F6.g.u(this.f37778g, gVar, this.f37775d, this, this.f37776e);
        }
        return m.e(new A6.b("queryArtistsFromLibrary error, state = " + this.f37779h));
    }

    public final long h0() {
        if (r()) {
            return this.f37783m.get();
        }
        return -1L;
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    public final c i() {
        return this.f37787q;
    }

    public final m<p472x6.a> i0(M6.d dVar) {
        if (!isReady()) {
            return m.e(new A6.b("leaveCollaboration error, state = " + this.f37779h));
        }
        SVMediaLibrary.SVMediaLibraryPtr library = this.f37778g;
        String str = w.f7361h;
        E6.a operationManager = this.f37775d;
        l.g(operationManager, "operationManager");
        E5.b idGenerator = this.f37776e;
        l.g(idGenerator, "idGenerator");
        l.g(library, "library");
        w wVar = new w(((AtomicInteger) idGenerator.f3194a).getAndIncrement(), dVar, library, this);
        ExecutorService executorService = V.f7270e;
        o oVar = Wh.a.f25060a;
        return new Mh.g(new d(new Mh.f(wVar.l(new Oh.d(executorService)), new i(wVar, operationManager)), new G6.h(wVar, operationManager)), new j(wVar, operationManager));
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    public final boolean isReady() {
        MediaLibrary.MediaLibraryState mediaLibraryState = this.f37779h;
        return mediaLibraryState != null && mediaLibraryState == MediaLibrary.MediaLibraryState.INITIALIZED;
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    public final m<com.apple.android.medialibrary.results.l> j(Map<MediaLibrary.e, N6.g> map) {
        if (r()) {
            return F6.c.u(this.f37778g, map, this.f37775d, this, this.f37776e);
        }
        return m.e(new A6.b("queryEntitiesFromLibrary error, state = " + this.f37779h));
    }

    public final m<com.apple.android.medialibrary.results.l> j0(List<M6.d> list, N6.g gVar) {
        if (!r()) {
            return m.e(new A6.b("queryItemsFromEntities error, state = " + this.f37779h));
        }
        N6.h hVar = (N6.h) gVar;
        hVar.f13175o = N6.h.b.ITEMS_METADATA;
        hVar.l(list);
        return F6.g.u(this.f37778g, gVar, this.f37775d, this, this.f37776e);
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    public final m<com.apple.android.medialibrary.results.l> k(M6.d dVar, N6.g gVar) {
        if (!r()) {
            return m.e(new A6.b("queryItemsFromArtist error, state = " + this.f37779h));
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(dVar);
        N6.h hVar = (N6.h) gVar;
        hVar.l(arrayList);
        hVar.f13175o = N6.h.b.ITEMS_FROM_ARTIST;
        return F6.g.u(this.f37778g, gVar, this.f37775d, this, this.f37776e);
    }

    public final m<com.apple.android.medialibrary.results.l> k0() {
        if (!r()) {
            return m.e(new A6.b("queryItemsFromHistoryPlaylist error, state = " + this.f37779h));
        }
        SVMediaLibrary.SVMediaLibraryPtr sVMediaLibraryPtr = this.f37778g;
        F6.e eVar = new F6.e(((AtomicInteger) this.f37776e.f3194a).getAndIncrement(), F6.e.f3920g, this);
        eVar.f3921f = sVMediaLibraryPtr;
        ExecutorService executorService = n.f3939e;
        o oVar = Wh.a.f25060a;
        Mh.o oVarL = eVar.l(new Oh.d(executorService));
        E6.a aVar = this.f37775d;
        return new Mh.g(new d(new Mh.f(oVarL, new i(eVar, aVar)), new G6.h(eVar, aVar)), new j(eVar, aVar));
    }

    @Override // G6.g
    public final boolean l() {
        return r();
    }

    public final m<com.apple.android.medialibrary.results.l> l0(boolean z10) {
        if (!r()) {
            return m.e(new A6.b("queryPinsFromLibrary error, state = " + this.f37779h));
        }
        int i10 = F6.m.f3938f;
        N6.a.b bVar = new N6.a.b();
        bVar.b(N6.a.EnumC0127a.ALBUM);
        bVar.b(N6.a.EnumC0127a.COMPILATION);
        N6.g.c cVar = N6.g.c.MediaTypeSong;
        bVar.e(cVar);
        N6.g.c cVar2 = N6.g.c.MediaTypeMusicVideo;
        bVar.c(cVar2);
        bVar.c(N6.g.c.MediaTypeMovie);
        bVar.c(N6.g.c.MediaTypeTVShow);
        bVar.f13186k = true;
        N6.l.a aVar = N6.l.a.BY_PIN_POSITION;
        N6.l.b bVar2 = N6.l.b.ASCENDING_ORDER;
        bVar.f13176a = new N6.l(aVar, bVar2);
        bVar.f13138o = z10 ? N6.g.a.Downloaded : N6.g.a.None;
        N6.i.a aVar2 = new N6.i.a();
        aVar2.f13197p = false;
        aVar2.f13195n = true;
        aVar2.f13199r = false;
        aVar2.f13186k = true;
        aVar2.f13176a = new N6.l(aVar, bVar2);
        aVar2.f13178c = z10 ? N6.g.a.Downloaded : N6.g.a.None;
        N6.f.a aVar3 = new N6.f.a();
        aVar3.f13181f = true;
        aVar3.f13186k = true;
        aVar3.c(cVar);
        aVar3.b(cVar2);
        aVar3.f13176a = new N6.l(aVar, bVar2);
        aVar3.f13178c = z10 ? N6.g.a.Downloaded : N6.g.a.None;
        N6.b.a aVar4 = new N6.b.a();
        int iA = cVar.a();
        aVar4.f13144m = iA;
        aVar4.f13144m = iA | cVar2.a();
        aVar4.f13145n = false;
        aVar4.f13186k = true;
        aVar4.f13176a = new N6.l(aVar, bVar2);
        aVar4.f13178c = z10 ? N6.g.a.Downloaded : N6.g.a.None;
        HashMap map = new HashMap();
        map.put(MediaLibrary.e.EntityTypeAlbum, bVar.a());
        map.put(MediaLibrary.e.EntityTypeContainer, aVar2.a());
        map.put(MediaLibrary.e.EntityTypeTrack, new N6.f(aVar3));
        map.put(MediaLibrary.e.EntityTypeAlbumArtist, new N6.b(aVar4));
        return F6.c.u(this.f37778g, map, this.f37775d, this, this.f37776e);
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    public final m<com.apple.android.medialibrary.results.c> m(M6.d dVar, boolean z10) {
        if (!isReady()) {
            return m.e(new A6.b("deleteFromLibrary error, state = " + this.f37779h));
        }
        SVMediaLibrary.SVMediaLibraryPtr sVMediaLibraryPtr = this.f37778g;
        C1319o c1319o = new C1319o(((AtomicInteger) this.f37776e.f3194a).getAndIncrement(), "o", this);
        c1319o.f7330f = sVMediaLibraryPtr;
        c1319o.f7331g = dVar;
        c1319o.f7332h = z10;
        ExecutorService executorService = V.f7270e;
        o oVar = Wh.a.f25060a;
        Mh.o oVarL = c1319o.l(new Oh.d(executorService));
        E6.a aVar = this.f37775d;
        return new Mh.g(new d(new Mh.f(oVarL, new i(c1319o, aVar)), new G6.h(c1319o, aVar)), new j(c1319o, aVar));
    }

    public final m<com.apple.android.medialibrary.results.l> m0(M6.d dVar, boolean z10) {
        if (!r()) {
            return m.e(new A6.b("queryItemsFromPlaylist error, state = " + this.f37779h));
        }
        N6.f fVar = new N6.f(new N6.f.a());
        ArrayList arrayList = new ArrayList();
        arrayList.add(dVar);
        fVar.f13167f = !z10;
        fVar.l(arrayList);
        fVar.f13175o = N6.h.b.COLLABORATORS_FROM_PLAYLIST;
        return F6.g.u(this.f37778g, fVar, this.f37775d, this, this.f37776e);
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    public final SVMediaLibrary.SVMediaLibraryPtr n() {
        return this.f37778g;
    }

    public final m<p472x6.a> n0(M6.d dVar, String socialProfileId) {
        if (!isReady()) {
            return m.e(new A6.b("removeCollaboration error, state = " + this.f37779h));
        }
        SVMediaLibrary.SVMediaLibraryPtr library = this.f37778g;
        String str = A.f7208i;
        E6.a operationManager = this.f37775d;
        l.g(operationManager, "operationManager");
        E5.b idGenerator = this.f37776e;
        l.g(idGenerator, "idGenerator");
        l.g(library, "library");
        l.g(socialProfileId, "socialProfileId");
        A a10 = new A(((AtomicInteger) idGenerator.f3194a).getAndIncrement(), dVar, library, this, socialProfileId);
        ExecutorService executorService = V.f7270e;
        o oVar = Wh.a.f25060a;
        return new Mh.g(new d(new Mh.f(a10.l(new Oh.d(executorService)), new i(a10, operationManager)), new G6.h(a10, operationManager)), new j(a10, operationManager));
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    public final m<SVMediaError> o(boolean z10) {
        if (!isReady()) {
            return m.e(new A6.b("enablePrivateListening error, state = " + this.f37779h));
        }
        SVMediaLibrary.SVMediaLibraryPtr sVMediaLibraryPtr = this.f37778g;
        C1321q c1321q = new C1321q(((AtomicInteger) this.f37776e.f3194a).getAndIncrement(), C1321q.f7336h, this);
        c1321q.f7337f = sVMediaLibraryPtr;
        c1321q.f7338g = z10;
        ExecutorService executorService = V.f7270e;
        o oVar = Wh.a.f25060a;
        Mh.o oVarL = c1321q.l(new Oh.d(executorService));
        E6.a aVar = this.f37775d;
        return new Mh.g(new d(new Mh.f(oVarL, new i(c1321q, aVar)), new G6.h(c1321q, aVar)), new j(c1321q, aVar));
    }

    public final m<SVMediaError> o0(Context context) {
        this.f37792v = null;
        Objects.toString(this.f37779h);
        if (this.f37779h == MediaLibrary.MediaLibraryState.IDLE) {
            return m.e(new A6.b("reset error, state = " + this.f37779h));
        }
        SVMediaLibrary.SVMediaLibraryPtr sVMediaLibraryPtr = this.f37778g;
        b bVar = new b(this);
        D d10 = new D(((AtomicInteger) this.f37776e.f3194a).getAndIncrement(), "D", this);
        d10.f7219f = context;
        d10.f7220g = sVMediaLibraryPtr;
        d10.f7221h = this.f37786p;
        d10.f7222i = this.f37787q;
        d10.f7223j = bVar;
        int i10 = p416u6.a.f76477b;
        d10.f7224k = context.getDatabasePath("MediaLibrary.sqlitedb").getAbsolutePath().replaceAll("MediaLibrary.sqlitedb", "");
        ExecutorService executorService = V.f7270e;
        o oVar = Wh.a.f25060a;
        Mh.o oVarL = d10.l(new Oh.d(executorService));
        E6.a aVar = this.f37775d;
        return new Mh.g(new d(new Mh.f(oVarL, new i(d10, aVar)), new G6.h(d10, aVar)), new j(d10, aVar));
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    public final m<Boolean> p(N6.g gVar) {
        if (!r()) {
            return m.e(new A6.b("isEmpty error, state = " + this.f37779h));
        }
        SVMediaLibrary.SVMediaLibraryPtr sVMediaLibraryPtr = this.f37778g;
        F6.b bVar = new F6.b(((AtomicInteger) this.f37776e.f3194a).getAndIncrement(), "b", this);
        bVar.f3915g = sVMediaLibraryPtr;
        bVar.f3914f = gVar;
        ExecutorService executorService = n.f3939e;
        o oVar = Wh.a.f25060a;
        Mh.o oVarL = bVar.l(new Oh.d(executorService));
        E6.a aVar = this.f37775d;
        return new Mh.g(new d(new Mh.f(oVarL, new i(bVar, aVar)), new G6.h(bVar, aVar)), new j(bVar, aVar));
    }

    public final m<p472x6.a> p0(M6.d dVar) {
        if (!isReady()) {
            return m.e(new A6.b("endCollaboration error, state = " + this.f37779h));
        }
        SVMediaLibrary.SVMediaLibraryPtr library = this.f37778g;
        String str = C.f7216h;
        E6.a operationManager = this.f37775d;
        l.g(operationManager, "operationManager");
        E5.b idGenerator = this.f37776e;
        l.g(idGenerator, "idGenerator");
        l.g(library, "library");
        C c10 = new C(((AtomicInteger) idGenerator.f3194a).getAndIncrement(), dVar, library, this);
        ExecutorService executorService = V.f7270e;
        o oVar = Wh.a.f25060a;
        return new Mh.g(new d(new Mh.f(c10.l(new Oh.d(executorService)), new i(c10, operationManager)), new G6.h(c10, operationManager)), new j(c10, operationManager));
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    public final m<p434v6.a> q(List<M6.d> list) {
        return w(list, MediaLibrary.c.Unknown, true);
    }

    public final long q0() {
        if (r()) {
            return this.l.get();
        }
        return -1L;
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    public final boolean r() {
        h hVar;
        h.a aVar;
        MediaLibrary.MediaLibraryState mediaLibraryState = this.f37779h;
        return isReady() || (mediaLibraryState == MediaLibrary.MediaLibraryState.IMPORT_IN_PROGRESS || mediaLibraryState == MediaLibrary.MediaLibraryState.RESET_SYNC_IMPORT_IN_PROGRESS) || f0() || !(mediaLibraryState != MediaLibrary.MediaLibraryState.ERROR || (hVar = this.f37792v) == null || (aVar = hVar.f37822a) == h.a.InitialLoadItemsFailed || aVar == h.a.ValidationFailed || aVar == h.a.ResourcesFailed);
    }

    public final Mh.g r0(SVPlaylistSessionNative.SVPlaylistSessionSRef playlistSessionSRef, ArrayList arrayList) {
        ArrayList arrayList2 = F.f7228g;
        l.g(playlistSessionSRef, "playlistSessionSRef");
        E5.b idGenerator = this.f37776e;
        l.g(idGenerator, "idGenerator");
        F f10 = new F(playlistSessionSRef, this, ((AtomicInteger) idGenerator.f3194a).getAndIncrement(), arrayList);
        ExecutorService executorService = V.f7270e;
        o oVar = Wh.a.f25060a;
        Mh.o oVarL = f10.l(new Oh.d(executorService));
        E6.a aVar = this.f37775d;
        return new Mh.g(new d(new Mh.f(oVarL, new i(f10, aVar)), new G6.h(f10, aVar)), new j(f10, aVar));
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    public final m<com.apple.android.medialibrary.results.c> s(List<M6.d> entities, List<CollectionItemView> collectionItemViews) {
        if (!isReady()) {
            return m.e(new A6.b("setItemLikeState error, state = " + this.f37779h));
        }
        SVMediaLibrary.SVMediaLibraryPtr library = this.f37778g;
        int i10 = M.f7250i;
        l.g(library, "library");
        l.g(entities, "entities");
        l.g(collectionItemViews, "collectionItemViews");
        E5.b idGenerator = this.f37776e;
        l.g(idGenerator, "idGenerator");
        M m10 = new M(library, entities, collectionItemViews, this, ((AtomicInteger) idGenerator.f3194a).getAndIncrement());
        ExecutorService executorService = V.f7270e;
        o oVar = Wh.a.f25060a;
        Mh.o oVarL = m10.l(new Oh.d(executorService));
        E6.a aVar = this.f37775d;
        return new Mh.g(new d(new Mh.f(oVarL, new i(m10, aVar)), new G6.h(m10, aVar)), new j(m10, aVar));
    }

    public final m<SVMediaError> s0(M6.a aVar) {
        if (isReady()) {
            return C1314j.v(this.f37778g, aVar, MediaLibrary.d.SourceLibraryPage, this, this.f37775d, this.f37776e);
        }
        return m.e(new A6.b("setItemDownloaded error, state = " + this.f37779h));
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary, G6.g
    public final MediaLibrary.MediaLibraryState state() {
        return this.f37779h;
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    public final m<com.apple.android.medialibrary.results.l> t(M6.d dVar, N6.g gVar) {
        if (!r()) {
            return m.e(new A6.b("queryAlbumsFromArtist error, state = " + this.f37779h));
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(dVar);
        N6.h hVar = (N6.h) gVar;
        hVar.l(arrayList);
        hVar.f13175o = N6.h.b.ALBUMS_FROM_ARTIST;
        return F6.g.u(this.f37778g, gVar, this.f37775d, this, this.f37776e);
    }

    public final m<p472x6.a> t0(M6.d dVar, boolean z10) {
        if (!isReady()) {
            return m.e(new A6.b("startCollaboration error, state = " + this.f37779h));
        }
        SVMediaLibrary.SVMediaLibraryPtr library = this.f37778g;
        String str = I.f7235i;
        E6.a operationManager = this.f37775d;
        l.g(operationManager, "operationManager");
        E5.b idGenerator = this.f37776e;
        l.g(idGenerator, "idGenerator");
        l.g(library, "library");
        I i10 = new I(((AtomicInteger) idGenerator.f3194a).getAndIncrement(), this, library, dVar, z10);
        ExecutorService executorService = V.f7270e;
        o oVar = Wh.a.f25060a;
        return new Mh.g(new d(new Mh.f(i10.l(new Oh.d(executorService)), new i(i10, operationManager)), new G6.h(i10, operationManager)), new j(i10, operationManager));
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    public final m<SVMediaError> u(M6.d dVar, MediaLibrary.d dVar2) {
        if (!isReady()) {
            return m.e(new A6.b("clearItemDownloadState error, state = " + this.f37779h));
        }
        C1314j c1314j = new C1314j(this.f37778g, dVar, 0, dVar2, this, ((AtomicInteger) this.f37776e.f3194a).getAndIncrement());
        ExecutorService executorService = V.f7270e;
        o oVar = Wh.a.f25060a;
        Mh.o oVarL = c1314j.l(new Oh.d(executorService));
        E6.a aVar = this.f37775d;
        return new Mh.g(new d(new Mh.f(oVarL, new i(c1314j, aVar)), new G6.h(c1314j, aVar)), new j(c1314j, aVar));
    }

    public final m<SVMediaError> u0(M6.d albumInfo) {
        if (!isReady()) {
            return m.e(new A6.b("updateAlbumItemsAvailability error, state = " + this.f37779h));
        }
        SVMediaLibrary.SVMediaLibraryPtr library = this.f37778g;
        int i10 = K.f7242h;
        l.g(library, "library");
        l.g(albumInfo, "albumInfo");
        E6.a operationManager = this.f37775d;
        l.g(operationManager, "operationManager");
        E5.b idGenerator = this.f37776e;
        l.g(idGenerator, "idGenerator");
        K k10 = new K(((AtomicInteger) idGenerator.f3194a).getAndIncrement(), albumInfo, library, this);
        ExecutorService executorService = V.f7270e;
        o oVar = Wh.a.f25060a;
        return new Mh.g(new d(new Mh.f(k10.l(new Oh.d(executorService)), new i(k10, operationManager)), new G6.h(k10, operationManager)), new j(k10, operationManager));
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    public final m<com.apple.android.medialibrary.results.l> v(N6.g gVar) {
        if (r()) {
            ((N6.h) gVar).f13175o = N6.h.b.ALBUMS_FROM_LIBRARY;
            return F6.g.u(this.f37778g, gVar, this.f37775d, this, this.f37776e);
        }
        return m.e(new A6.b("queryAlbumsFromLibrary error, state = " + this.f37779h));
    }

    public final m<SVMediaError> v0(MediaLibrary.g gVar) {
        if (!isReady()) {
            return m.e(new A6.b("updateLibrary error, state = " + this.f37779h));
        }
        SVMediaLibrary.SVMediaLibraryPtr sVMediaLibraryPtr = this.f37778g;
        Q q2 = new Q(((AtomicInteger) this.f37776e.f3194a).getAndIncrement(), "Q", this);
        q2.f7258f = this.f37774c;
        q2.f7259g = sVMediaLibraryPtr;
        q2.f7260h = gVar;
        q2.f7261i = this.f37787q;
        ExecutorService executorService = V.f7270e;
        o oVar = Wh.a.f25060a;
        Mh.o oVarL = q2.l(new Oh.d(executorService));
        E6.a aVar = this.f37775d;
        return new Mh.g(new d(new Mh.f(oVarL, new i(q2, aVar)), new G6.h(q2, aVar)), new j(q2, aVar));
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    public final m<p434v6.a> w(List<M6.d> list, MediaLibrary.c cVar, boolean z10) {
        if (!r()) {
            return m.e(new A6.b("queryArtworkForItems error, state = " + this.f37779h));
        }
        SVMediaLibrary.SVMediaLibraryPtr sVMediaLibraryPtr = this.f37778g;
        F6.a aVar = new F6.a(((AtomicInteger) this.f37776e.f3194a).getAndIncrement(), CarrierLinkQueryParameters.ADAM_ID, this);
        aVar.f3909f = this.f37774c;
        aVar.f3910g = sVMediaLibraryPtr;
        aVar.f3911h = new ArrayList(list);
        aVar.f3912i = cVar;
        aVar.f3913j = z10;
        ThreadPoolExecutor threadPoolExecutor = F6.a.f3908k;
        o oVar = Wh.a.f25060a;
        Mh.o oVarL = aVar.l(new Oh.d(threadPoolExecutor));
        E6.a aVar2 = this.f37775d;
        return new Mh.g(new d(new Mh.f(oVarL, new i(aVar, aVar2)), new G6.h(aVar, aVar2)), new j(aVar, aVar2));
    }

    public final m<com.apple.android.medialibrary.results.j> w0(List<M6.d> list, MediaLibrary.g gVar) {
        if (!isReady()) {
            return m.e(new A6.b("updateSubscribedPlaylist error, state = " + this.f37779h));
        }
        SVMediaLibrary.SVMediaLibraryPtr sVMediaLibraryPtr = this.f37778g;
        T t9 = new T(((AtomicInteger) this.f37776e.f3194a).getAndIncrement(), "T", this);
        t9.f7266f = this.f37774c;
        t9.f7267g = sVMediaLibraryPtr;
        t9.f7268h = list;
        t9.f7269i = gVar;
        ExecutorService executorService = V.f7270e;
        o oVar = Wh.a.f25060a;
        Mh.o oVarL = t9.l(new Oh.d(executorService));
        E6.a aVar = this.f37775d;
        return new Mh.g(new d(new Mh.f(oVarL, new i(t9, aVar)), new G6.h(t9, aVar)), new j(t9, aVar));
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    public final m<com.apple.android.medialibrary.results.l> x(M6.d dVar) {
        if (!r()) {
            return m.e(new A6.b("queryPlaylistItemReactions error, state = " + this.f37779h));
        }
        N6.f fVar = new N6.f(new N6.f.a());
        ArrayList arrayList = new ArrayList();
        arrayList.add(dVar);
        fVar.l(arrayList);
        fVar.f13175o = N6.h.b.REACTIONS_FROM_PLAYLIST_ITEM;
        return F6.g.u(this.f37778g, fVar, this.f37775d, this, this.f37776e);
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    public final Xh.b y() {
        return this.f37789s;
    }

    @Override // G6.g
    public final boolean z() {
        MediaLibrary.MediaLibraryState mediaLibraryState = this.f37779h;
        return isReady() || (mediaLibraryState == MediaLibrary.MediaLibraryState.IMPORT_IN_PROGRESS || mediaLibraryState == MediaLibrary.MediaLibraryState.RESET_SYNC_IMPORT_IN_PROGRESS) || f0();
    }
}
