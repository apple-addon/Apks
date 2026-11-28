package com.apple.android.medialibrary.library;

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
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.medialibrary.results.C10516c;
import com.apple.android.medialibrary.results.C10521h;
import com.apple.android.medialibrary.results.C10523j;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.mediaservices.javanative.utils.SVErrorReporter;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.C10596U0;
import com.apple.android.music.C10598V0;
import com.apple.android.music.C10600W0;
import com.apple.android.music.C10602X0;
import com.apple.android.music.download.C12349b;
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
import kotlin.jvm.internal.C19981l;
import la.C20236f0;
import p006A6.C0076b;
import p006A6.C0079e;
import p006A6.C0080f;
import p067D1.C0767v;
import p093E5.C1000b;
import p094E6.C1002a;
import p1000zh.AbstractC25927m;
import p115F6.AbstractC1304n;
import p115F6.C1291a;
import p115F6.C1292b;
import p115F6.C1293c;
import p115F6.C1295e;
import p115F6.C1297g;
import p115F6.C1301k;
import p115F6.C1303m;
import p136G6.C1569h;
import p136G6.C1570i;
import p136G6.C1571j;
import p136G6.InterfaceC1568g;
import p177I6.AbstractC2287V;
import p177I6.C2267A;
import p177I6.C2269C;
import p177I6.C2270D;
import p177I6.C2272F;
import p177I6.C2273G;
import p177I6.C2274H;
import p177I6.C2275I;
import p177I6.C2277K;
import p177I6.C2278L;
import p177I6.C2279M;
import p177I6.C2283Q;
import p177I6.C2285T;
import p177I6.C2290c;
import p177I6.C2291d;
import p177I6.C2295h;
import p177I6.C2296i;
import p177I6.C2297j;
import p177I6.C2300m;
import p177I6.C2302o;
import p177I6.C2304q;
import p177I6.C2305r;
import p177I6.C2308u;
import p177I6.C2309v;
import p177I6.C2310w;
import p198J6.InterfaceC2836f;
import p239L6.SharedPreferencesOnSharedPreferenceChangeListenerC3477a;
import p259M6.C3648a;
import p259M6.C3651d;
import p270Mh.C3750d;
import p270Mh.C3752f;
import p270Mh.C3753g;
import p270Mh.C3761o;
import p280N6.AbstractC3920h;
import p280N6.C3913a;
import p280N6.C3914b;
import p280N6.C3918f;
import p280N6.C3921i;
import p280N6.C3924l;
import p280N6.InterfaceC3919g;
import p300O6.C4398a;
import p311Oh.C4507d;
import p311Oh.C4518o;
import p475Wh.C7482a;
import p494Xh.C7846b;
import p494Xh.C7847c;
import p893u6.C23422a;
import p911v6.C23670a;
import p947x6.C24914a;

/* JADX INFO: renamed from: com.apple.android.medialibrary.library.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C10503a implements MediaLibrary, InterfaceC1568g {

    /* JADX INFO: renamed from: E */
    public static C10503a f38359E;

    /* JADX INFO: renamed from: F */
    public static final C7847c f38360F = C7847c.m10290p();

    /* JADX INFO: renamed from: A */
    public final SSAccountJNIConnectorKotlin f38361A;

    /* JADX INFO: renamed from: B */
    public final SSLookupJNIConnectorKotlin f38362B;

    /* JADX INFO: renamed from: C */
    public final PlaylistDialogJNIConnectorKotlin f38363C;

    /* JADX INFO: renamed from: D */
    public final SVErrorReporter.SVErrorReporterPtr f38364D;

    /* JADX INFO: renamed from: a */
    public final RequestContextKotlin.RequestContextKotlinPtr f38365a;

    /* JADX INFO: renamed from: b */
    public final AppleMusicApplication.C10544d f38366b;

    /* JADX INFO: renamed from: c */
    public final Context f38367c;

    /* JADX INFO: renamed from: d */
    public final C1002a f38368d;

    /* JADX INFO: renamed from: e */
    public final C1000b f38369e;

    /* JADX INFO: renamed from: f */
    public final CloudServiceNotificationCallback f38370f;

    /* JADX INFO: renamed from: g */
    public SVMediaLibrary.SVMediaLibraryPtr f38371g;

    /* JADX INFO: renamed from: h */
    public MediaLibrary.MediaLibraryState f38372h = MediaLibrary.MediaLibraryState.IDLE;

    /* JADX INFO: renamed from: i */
    public final HashMap<Integer, InterfaceC2836f> f38373i;

    /* JADX INFO: renamed from: j */
    public final C4398a f38374j;

    /* JADX INFO: renamed from: k */
    public SVMediaError f38375k;

    /* JADX INFO: renamed from: l */
    public final AtomicLong f38376l;

    /* JADX INFO: renamed from: m */
    public final AtomicLong f38377m;

    /* JADX INFO: renamed from: n */
    public final boolean f38378n;

    /* JADX INFO: renamed from: o */
    public final C12349b f38379o;

    /* JADX INFO: renamed from: p */
    public final C7847c f38380p;

    /* JADX INFO: renamed from: q */
    public final C7847c f38381q;

    /* JADX INFO: renamed from: r */
    public final C7846b f38382r;

    /* JADX INFO: renamed from: s */
    public final C7846b f38383s;

    /* JADX INFO: renamed from: t */
    public final C7846b f38384t;

    /* JADX INFO: renamed from: u */
    public final boolean f38385u;

    /* JADX INFO: renamed from: v */
    public C10521h f38386v;

    /* JADX INFO: renamed from: w */
    public final DownloaderServiceCallback f38387w;

    /* JADX INFO: renamed from: x */
    public final LibraryEntityChangedCallback f38388x;

    /* JADX INFO: renamed from: y */
    public final SSNetworkJNIConnectorKotlin f38389y;

    /* JADX INFO: renamed from: z */
    public final SSBagJNIConnectorKotlin f38390z;

    /* JADX INFO: renamed from: com.apple.android.medialibrary.library.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f38391a;

        static {
            int[] iArr = new int[C10521h.a.values().length];
            f38391a = iArr;
            try {
                iArr[C10521h.a.InitialLoadContainersFailed.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f38391a[C10521h.a.InitialLoadLyricsFailed.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f38391a[C10521h.a.InitialLoadLikesFailed.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.medialibrary.library.a$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: a */
        public final C10503a f38392a;

        public b(C10503a c10503a) {
            this.f38392a = c10503a;
        }

        /* JADX INFO: renamed from: a */
        public final synchronized void m15142a(SVMediaError sVMediaError) {
            this.f38392a.f38375k = sVMediaError;
        }

        /* JADX INFO: renamed from: b */
        public final synchronized void m15143b(MediaLibrary.MediaLibraryState mediaLibraryState) {
            Objects.toString(mediaLibraryState);
            Objects.toString(this.f38392a.f38372h);
            C10503a c10503a = C10503a.f38359E;
            this.f38392a.f38372h = mediaLibraryState;
        }
    }

    public C10503a(Context context, C12349b c12349b, boolean z10, SVErrorReporter.SVErrorReporterPtr sVErrorReporterPtr, boolean z11, AppleMusicApplication.C10544d c10544d, C10602X0 c10602x0, C10598V0 c10598v0, C10596U0 c10596u0, C10600W0 c10600w0, PlaylistDialogJNIConnectorKotlin playlistDialogJNIConnectorKotlin) throws C0076b {
        Objects.requireNonNull(playlistDialogJNIConnectorKotlin, "playlistDialogConnector");
        this.f38363C = playlistDialogJNIConnectorKotlin;
        RequestContextKotlin.RequestContextKotlinPtr requestContextKotlinPtrCreate = RequestContextKotlin.RequestContextKotlinPtr.create();
        this.f38365a = requestContextKotlinPtrCreate;
        requestContextKotlinPtrCreate.get().setPreferredAccountDSID(C0767v.m1394e().m26791a().dsid());
        requestContextKotlinPtrCreate.get().setDeviceFPGUID(C20236f0.m26744z().m6894a().m16345a());
        requestContextKotlinPtrCreate.get().setStoreFrontIdentifier(C0767v.m1394e().m26799k());
        requestContextKotlinPtrCreate.get().setShowDuplicatesDialog(playlistDialogJNIConnectorKotlin);
        String str = context.getApplicationInfo().name;
        if (str != null) {
            str.endsWith("SVMediaLibraryApplication");
        }
        this.f38370f = (CloudServiceNotificationCallback) Objects.requireNonNullElseGet(null, new Supplier() { // from class: A6.d
            @Override // java.util.function.Supplier
            public final Object get() {
                C10503a c10503a = this.f293a;
                c10503a.getClass();
                return new CloudServiceNotificationCallback(new C0083i(c10503a, 0));
            }
        });
        this.f38388x = new LibraryEntityChangedCallback(new C0079e(this, 0));
        this.f38389y = new SSNetworkJNIConnectorKotlin(c10602x0);
        this.f38390z = new SSBagJNIConnectorKotlin(c10598v0);
        this.f38361A = new SSAccountJNIConnectorKotlin(c10596u0);
        this.f38362B = new SSLookupJNIConnectorKotlin(c10600w0);
        this.f38387w = new DownloaderServiceCallback(c10544d);
        this.f38367c = context;
        this.f38373i = new HashMap<>();
        C1002a c1002a = new C1002a();
        c1002a.f3203a = new HashSet();
        this.f38368d = c1002a;
        C1000b c1000b = new C1000b();
        c1000b.f3199a = new AtomicInteger(0);
        this.f38369e = c1000b;
        C4398a c4398a = new C4398a();
        c4398a.f14966a = new ConcurrentHashMap(7);
        this.f38374j = c4398a;
        AtomicLong atomicLong = new AtomicLong(SharedPreferencesOnSharedPreferenceChangeListenerC3477a.m5401d(context).f11758a.getLong("cloud_revision", 0L));
        this.f38376l = atomicLong;
        this.f38377m = new AtomicLong();
        this.f38379o = c12349b;
        this.f38378n = z10;
        this.f38380p = C7847c.m10290p();
        this.f38381q = C7847c.m10290p();
        this.f38382r = new C7846b();
        this.f38383s = new C7846b();
        this.f38384t = new C7846b();
        this.f38385u = z11;
        this.f38366b = c10544d;
        this.f38364D = sVErrorReporterPtr;
        Objects.toString(atomicLong);
    }

    /* JADX INFO: renamed from: Y */
    public static synchronized AbstractC25927m<SVMediaError> m15112Y(Context context) {
        C10503a c10503a;
        try {
            Objects.toString(f38359E);
            c10503a = f38359E;
        } catch (Throwable th2) {
            throw th2;
        }
        return c10503a != null ? c10503a.m15133o0(context).m32293h(new C0080f(0)) : AbstractC25927m.m32286e(new C0076b("ERROR invalid instance"));
    }

    /* JADX INFO: renamed from: Z */
    public static synchronized MediaLibrary m15113Z(Context context, C12349b c12349b, boolean z10, SVErrorReporter.SVErrorReporterPtr sVErrorReporterPtr, boolean z11, AppleMusicApplication.C10544d c10544d, C10602X0 c10602x0, C10598V0 c10598v0, C10596U0 c10596u0, C10600W0 c10600w0, PlaylistDialogJNIConnectorKotlin playlistDialogJNIConnectorKotlin) throws C0076b {
        if (f38359E == null) {
            try {
                f38359E = new C10503a(context, c12349b, z10, sVErrorReporterPtr, z11, c10544d, c10602x0, c10598v0, c10596u0, c10600w0, playlistDialogJNIConnectorKotlin);
                f38360F.mo1744c(Boolean.TRUE);
            } catch (C0076b e10) {
                f38360F.mo1744c(Boolean.FALSE);
                throw e10;
            }
        }
        Objects.toString(m15114d0());
        return f38359E;
    }

    /* JADX INFO: renamed from: d0 */
    public static synchronized MediaLibrary m15114d0() {
        return f38359E;
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    /* JADX INFO: renamed from: A */
    public final C7846b mo15061A() {
        return this.f38382r;
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    /* JADX INFO: renamed from: B */
    public final AbstractC25927m<C10516c> mo15062B(MediaLibrary.EnumC10496a enumC10496a) {
        if (!isReady()) {
            return AbstractC25927m.m32286e(new C0076b("setAddToFavoritesBehavior error, state = " + this.f38372h));
        }
        int i10 = C2273G.f7304h;
        SVMediaLibrary.SVMediaLibraryPtr library = this.f38371g;
        C19981l.m26525g(library, "library");
        C1002a operationManager = this.f38368d;
        C19981l.m26525g(operationManager, "operationManager");
        C1000b idGenerator = this.f38369e;
        C19981l.m26525g(idGenerator, "idGenerator");
        C2273G c2273g = new C2273G(library, enumC10496a, this, ((AtomicInteger) idGenerator.f3199a).getAndIncrement());
        ExecutorService executorService = AbstractC2287V.f7345e;
        C4518o c4518o = C7482a.f25397a;
        return new C3753g(new C3750d(new C3752f(c2273g.m32296l(new C4507d(executorService)), new C1570i(c2273g, operationManager)), new C1569h(c2273g, operationManager)), new C1571j(c2273g, operationManager));
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    /* JADX INFO: renamed from: C */
    public final AbstractC25927m<AbstractC10525l> mo15063C(C3651d c3651d, InterfaceC3919g interfaceC3919g) {
        LinkedList linkedList = new LinkedList();
        linkedList.add(c3651d);
        return mo15064D(linkedList, interfaceC3919g);
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    /* JADX INFO: renamed from: D */
    public final AbstractC25927m<AbstractC10525l> mo15064D(List<C3651d> list, InterfaceC3919g interfaceC3919g) {
        if (!mo15094r()) {
            return AbstractC25927m.m32286e(new C0076b("queryEntitiesMetadata error, state = " + this.f38372h));
        }
        SVMediaLibrary.SVMediaLibraryPtr sVMediaLibraryPtr = this.f38371g;
        C1301k c1301k = new C1301k(((AtomicInteger) this.f38369e.f3199a).getAndIncrement(), "k", this);
        c1301k.f3946f = sVMediaLibraryPtr;
        c1301k.f3947g = list;
        c1301k.f3948h = interfaceC3919g;
        ExecutorService executorService = AbstractC1304n.f3952e;
        C4518o c4518o = C7482a.f25397a;
        C3761o c3761oM32296l = c1301k.m32296l(new C4507d(executorService));
        C1002a c1002a = this.f38368d;
        return new C3753g(new C3750d(new C3752f(c3761oM32296l, new C1570i(c1301k, c1002a)), new C1569h(c1301k, c1002a)), new C1571j(c1301k, c1002a));
    }

    @Override // p136G6.InterfaceC1568g
    /* JADX INFO: renamed from: E */
    public final boolean mo2670E() {
        C10521h c10521h = this.f38386v;
        if (this.f38372h != MediaLibrary.MediaLibraryState.ERROR || c10521h == null) {
            return false;
        }
        int i10 = a.f38391a[c10521h.f38417a.ordinal()];
        return i10 == 1 || i10 == 2 || i10 == 3;
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    /* JADX INFO: renamed from: F */
    public final AbstractC25927m<AbstractC10525l> mo15065F(C3651d c3651d, InterfaceC3919g interfaceC3919g) {
        if (!mo15094r()) {
            return AbstractC25927m.m32286e(new C0076b("queryTVSeasonsFromShow error, state = " + this.f38372h));
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(c3651d);
        AbstractC3920h abstractC3920h = (AbstractC3920h) interfaceC3919g;
        abstractC3920h.m6012l(arrayList);
        abstractC3920h.f13341o = AbstractC3920h.b.TVSEASONS_FROM_SHOW;
        return C1297g.m2249u(this.f38371g, interfaceC3919g, this.f38368d, this, this.f38369e);
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    /* JADX INFO: renamed from: G */
    public final AbstractC25927m<AbstractC10525l> mo15066G(InterfaceC3919g interfaceC3919g) {
        if (mo15094r()) {
            ((AbstractC3920h) interfaceC3919g).f13341o = AbstractC3920h.b.TVSEASONS_FROM_LIBRARY;
            return C1297g.m2249u(this.f38371g, interfaceC3919g, this.f38368d, this, this.f38369e);
        }
        return AbstractC25927m.m32286e(new C0076b("queryTVSeasonsFromLibrary error, state = " + this.f38372h));
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    /* JADX INFO: renamed from: H */
    public final AbstractC25927m<AbstractC10525l> mo15067H(C3651d c3651d, InterfaceC3919g interfaceC3919g) {
        if (!mo15094r()) {
            return AbstractC25927m.m32286e(new C0076b("queryAlbumsFromComposer error, state = " + this.f38372h));
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(c3651d);
        AbstractC3920h abstractC3920h = (AbstractC3920h) interfaceC3919g;
        abstractC3920h.m6012l(arrayList);
        abstractC3920h.f13341o = AbstractC3920h.b.ALBUMS_FROM_COMPOSER;
        return C1297g.m2249u(this.f38371g, interfaceC3919g, this.f38368d, this, this.f38369e);
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    /* JADX INFO: renamed from: I */
    public final AbstractC25927m<C10516c> mo15068I(MediaLibrary.EnumC10497b enumC10497b) {
        if (!isReady()) {
            return AbstractC25927m.m32286e(new C0076b("setAddToPlaylistBehavior error, state = " + this.f38372h));
        }
        SVMediaLibrary.SVMediaLibraryPtr sVMediaLibraryPtr = this.f38371g;
        C2274H c2274h = new C2274H(((AtomicInteger) this.f38369e.f3199a).getAndIncrement(), "H", this);
        c2274h.f7307f = sVMediaLibraryPtr;
        c2274h.f7308g = enumC10497b;
        ExecutorService executorService = AbstractC2287V.f7345e;
        C4518o c4518o = C7482a.f25397a;
        C3761o c3761oM32296l = c2274h.m32296l(new C4507d(executorService));
        C1002a c1002a = this.f38368d;
        return new C3753g(new C3750d(new C3752f(c3761oM32296l, new C1570i(c2274h, c1002a)), new C1569h(c2274h, c1002a)), new C1571j(c2274h, c1002a));
    }

    @Override // p136G6.InterfaceC1568g
    /* JADX INFO: renamed from: J */
    public final boolean mo2671J() {
        return isReady();
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    /* JADX INFO: renamed from: K */
    public final AbstractC25927m<AbstractC10525l> mo15069K(InterfaceC3919g interfaceC3919g) {
        if (mo15094r()) {
            ((AbstractC3920h) interfaceC3919g).f13341o = AbstractC3920h.b.TVSHOWS_FROM_LIBRARY;
            return C1297g.m2249u(this.f38371g, interfaceC3919g, this.f38368d, this, this.f38369e);
        }
        return AbstractC25927m.m32286e(new C0076b("queryTVShowsFromLibrary error, state = " + this.f38372h));
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    /* JADX INFO: renamed from: L */
    public final AbstractC25927m<AbstractC10525l> mo15070L(InterfaceC3919g interfaceC3919g) {
        if (mo15094r()) {
            ((AbstractC3920h) interfaceC3919g).f13341o = AbstractC3920h.b.COMPOSERS_FROM_LIBRARY;
            return C1297g.m2249u(this.f38371g, interfaceC3919g, this.f38368d, this, this.f38369e);
        }
        return AbstractC25927m.m32286e(new C0076b("queryComposersFromLibrary error, state = " + this.f38372h));
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    /* JADX INFO: renamed from: M */
    public final AbstractC25927m<AbstractC10525l> mo15071M(C3651d c3651d, InterfaceC3919g interfaceC3919g) {
        if (!mo15094r()) {
            return AbstractC25927m.m32286e(new C0076b("queryAlbumsFromGenre error, state = " + this.f38372h));
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(c3651d);
        AbstractC3920h abstractC3920h = (AbstractC3920h) interfaceC3919g;
        abstractC3920h.m6012l(arrayList);
        abstractC3920h.f13341o = AbstractC3920h.b.ALBUMS_FROM_GENRE;
        return C1297g.m2249u(this.f38371g, interfaceC3919g, this.f38368d, this, this.f38369e);
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    /* JADX INFO: renamed from: N */
    public final AbstractC25927m<AbstractC10525l> mo15072N(C3651d c3651d, InterfaceC3919g interfaceC3919g) {
        if (!mo15094r()) {
            return AbstractC25927m.m32286e(new C0076b("queryItemsFromComposer error, state = " + this.f38372h));
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(c3651d);
        AbstractC3920h abstractC3920h = (AbstractC3920h) interfaceC3919g;
        abstractC3920h.m6012l(arrayList);
        abstractC3920h.f13341o = AbstractC3920h.b.ITEMS_FROM_COMPOSER;
        return C1297g.m2249u(this.f38371g, interfaceC3919g, this.f38368d, this, this.f38369e);
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    /* JADX INFO: renamed from: O */
    public final AbstractC25927m<AbstractC10525l> mo15073O(InterfaceC3919g interfaceC3919g) {
        if (mo15094r()) {
            ((AbstractC3920h) interfaceC3919g).f13341o = AbstractC3920h.b.GENRES_FROM_LIBRARY;
            return C1297g.m2249u(this.f38371g, interfaceC3919g, this.f38368d, this, this.f38369e);
        }
        return AbstractC25927m.m32286e(new C0076b("queryGenresFromLibrary error, state = " + this.f38372h));
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    /* JADX INFO: renamed from: P */
    public final AbstractC25927m<AbstractC10525l> mo15074P(C3651d c3651d) {
        return mo15063C(c3651d, null);
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    /* JADX INFO: renamed from: Q */
    public final AbstractC25927m<AbstractC10525l> mo15075Q(C3651d c3651d, InterfaceC3919g interfaceC3919g) {
        if (!mo15094r()) {
            return AbstractC25927m.m32286e(new C0076b("queryTVEpisodesFromSeason error, state = " + this.f38372h));
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(c3651d);
        AbstractC3920h abstractC3920h = (AbstractC3920h) interfaceC3919g;
        abstractC3920h.m6012l(arrayList);
        abstractC3920h.f13341o = AbstractC3920h.b.TVEPISODES_FROM_SEASON;
        return C1297g.m2249u(this.f38371g, interfaceC3919g, this.f38368d, this, this.f38369e);
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    /* JADX INFO: renamed from: R */
    public final AbstractC25927m<AbstractC10525l> mo15076R(InterfaceC3919g interfaceC3919g) {
        if (mo15094r()) {
            ((AbstractC3920h) interfaceC3919g).f13341o = AbstractC3920h.b.PLAYLISTS_FROM_LIBRARY;
            return C1297g.m2249u(this.f38371g, interfaceC3919g, this.f38368d, this, this.f38369e);
        }
        return AbstractC25927m.m32286e(new C0076b("queryPlaylistsFromLibrary error, state = " + this.f38372h));
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    /* JADX INFO: renamed from: S */
    public final C7846b mo15077S() {
        return this.f38384t;
    }

    /* JADX INFO: renamed from: T */
    public final AbstractC25927m<SVMediaError> m15115T(C3651d c3651d, CollectionItemView sourceCollectionItemView, String str, boolean z10) {
        if (!isReady()) {
            return AbstractC25927m.m32286e(new C0076b("addItemToPlaylist error, state = " + this.f38372h));
        }
        int i10 = C2291d.f7357k;
        SVMediaLibrary.SVMediaLibraryPtr library = this.f38371g;
        C19981l.m26525g(library, "library");
        C19981l.m26525g(sourceCollectionItemView, "sourceCollectionItemView");
        C1002a operationManager = this.f38368d;
        C19981l.m26525g(operationManager, "operationManager");
        C1000b idGenerator = this.f38369e;
        C19981l.m26525g(idGenerator, "idGenerator");
        C2291d c2291d = new C2291d(library, c3651d, z10, sourceCollectionItemView, this, ((AtomicInteger) idGenerator.f3199a).getAndIncrement(), str);
        ExecutorService executorService = AbstractC2287V.f7345e;
        C4518o c4518o = C7482a.f25397a;
        return new C3753g(new C3750d(new C3752f(c2291d.m32296l(new C4507d(executorService)), new C1570i(c2291d, operationManager)), new C1569h(c2291d, operationManager)), new C1571j(c2291d, operationManager));
    }

    /* JADX INFO: renamed from: U */
    public final AbstractC25927m<C24914a> m15116U(C3651d c3651d, Pair<String, Boolean>[] approvalActionData) {
        if (!isReady()) {
            return AbstractC25927m.m32286e(new C0076b("approveCollaboration error, state = " + this.f38372h));
        }
        SVMediaLibrary.SVMediaLibraryPtr library = this.f38371g;
        String str = C2295h.f7377i;
        C1002a operationManager = this.f38368d;
        C19981l.m26525g(operationManager, "operationManager");
        C1000b idGenerator = this.f38369e;
        C19981l.m26525g(idGenerator, "idGenerator");
        C19981l.m26525g(library, "library");
        C19981l.m26525g(approvalActionData, "approvalActionData");
        C2295h c2295h = new C2295h(((AtomicInteger) idGenerator.f3199a).getAndIncrement(), this, library, c3651d, approvalActionData);
        ExecutorService executorService = AbstractC2287V.f7345e;
        C4518o c4518o = C7482a.f25397a;
        return new C3753g(new C3750d(new C3752f(c2295h.m32296l(new C4507d(executorService)), new C1570i(c2295h, operationManager)), new C1569h(c2295h, operationManager)), new C1571j(c2295h, operationManager));
    }

    /* JADX INFO: renamed from: V */
    public final AbstractC25927m<C24914a> m15117V(C3651d c3651d, boolean z10) {
        if (!isReady()) {
            return AbstractC25927m.m32286e(new C0076b("changeCollaborationInviteType error, state = " + this.f38372h));
        }
        SVMediaLibrary.SVMediaLibraryPtr library = this.f38371g;
        String str = C2296i.f7381i;
        C1002a operationManager = this.f38368d;
        C19981l.m26525g(operationManager, "operationManager");
        C1000b idGenerator = this.f38369e;
        C19981l.m26525g(idGenerator, "idGenerator");
        C19981l.m26525g(library, "library");
        C2296i c2296i = new C2296i(((AtomicInteger) idGenerator.f3199a).getAndIncrement(), this, library, c3651d, z10);
        ExecutorService executorService = AbstractC2287V.f7345e;
        C4518o c4518o = C7482a.f25397a;
        return new C3753g(new C3750d(new C3752f(c2296i.m32296l(new C4507d(executorService)), new C1570i(c2296i, operationManager)), new C1569h(c2296i, operationManager)), new C1571j(c2296i, operationManager));
    }

    /* JADX INFO: renamed from: W */
    public final AbstractC25927m<SVMediaError> m15118W() {
        if (isReady()) {
            return C2300m.m3640v(this.f38371g, null, this, this.f38368d, this.f38369e);
        }
        return AbstractC25927m.m32286e(new C0076b("clearDownloadedItems error, state = " + this.f38372h));
    }

    /* JADX INFO: renamed from: X */
    public final AbstractC25927m m15119X(ArrayList arrayList) {
        if (isReady()) {
            return C2300m.m3640v(this.f38371g, arrayList, this, this.f38368d, this.f38369e);
        }
        return AbstractC25927m.m32286e(new C0076b("clearDownloadedItems error, state = " + this.f38372h));
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    /* JADX INFO: renamed from: a */
    public final AbstractC25927m mo15078a(ArrayList arrayList) {
        if (!isReady()) {
            return AbstractC25927m.m32286e(new C0076b("addToLibrary error, state = " + this.f38372h));
        }
        SVMediaLibrary.SVMediaLibraryPtr sVMediaLibraryPtr = this.f38371g;
        C2290c c2290c = new C2290c(((AtomicInteger) this.f38369e.f3199a).getAndIncrement(), "c", this);
        c2290c.f7354f = sVMediaLibraryPtr;
        c2290c.f7355g = arrayList;
        c2290c.f7356h = true;
        ExecutorService executorService = AbstractC2287V.f7345e;
        C4518o c4518o = C7482a.f25397a;
        C3761o c3761oM32296l = c2290c.m32296l(new C4507d(executorService));
        C1002a c1002a = this.f38368d;
        return new C3753g(new C3750d(new C3752f(c3761oM32296l, new C1570i(c2290c, c1002a)), new C1569h(c2290c, c1002a)), new C1571j(c2290c, c1002a));
    }

    /* JADX INFO: renamed from: a0 */
    public final long m15120a0() {
        if (mo15094r()) {
            return this.f38371g.get().libraryDownloadRevisionNumber();
        }
        return -1L;
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    /* JADX INFO: renamed from: b */
    public final AbstractC25927m mo15079b(List entities, List looksUps) {
        if (!isReady()) {
            return AbstractC25927m.m32286e(new C0076b("setItemLikeState error, state = " + this.f38372h));
        }
        SVMediaLibrary.SVMediaLibraryPtr library = this.f38371g;
        int i10 = C2278L.f7319j;
        C19981l.m26525g(library, "library");
        C19981l.m26525g(entities, "entities");
        C19981l.m26525g(looksUps, "looksUps");
        C1000b idGenerator = this.f38369e;
        C19981l.m26525g(idGenerator, "idGenerator");
        C2278L c2278l = new C2278L(library, entities, looksUps, this, ((AtomicInteger) idGenerator.f3199a).getAndIncrement());
        ExecutorService executorService = AbstractC2287V.f7345e;
        C4518o c4518o = C7482a.f25397a;
        C3761o c3761oM32296l = c2278l.m32296l(new C4507d(executorService));
        C1002a c1002a = this.f38368d;
        return new C3753g(new C3750d(new C3752f(c3761oM32296l, new C1570i(c2278l, c1002a)), new C1569h(c2278l, c1002a)), new C1571j(c2278l, c1002a));
    }

    /* JADX INFO: renamed from: b0 */
    public final AbstractC25927m<C24914a> m15121b0(C3651d c3651d) {
        if (!isReady()) {
            return AbstractC25927m.m32286e(new C0076b("endCollaboration error, state = " + this.f38372h));
        }
        SVMediaLibrary.SVMediaLibraryPtr library = this.f38371g;
        String str = C2305r.f7415h;
        C1002a operationManager = this.f38368d;
        C19981l.m26525g(operationManager, "operationManager");
        C1000b idGenerator = this.f38369e;
        C19981l.m26525g(idGenerator, "idGenerator");
        C19981l.m26525g(library, "library");
        C2305r c2305r = new C2305r(((AtomicInteger) idGenerator.f3199a).getAndIncrement(), c3651d, library, this);
        ExecutorService executorService = AbstractC2287V.f7345e;
        C4518o c4518o = C7482a.f25397a;
        return new C3753g(new C3750d(new C3752f(c2305r.m32296l(new C4507d(executorService)), new C1570i(c2305r, operationManager)), new C1569h(c2305r, operationManager)), new C1571j(c2305r, operationManager));
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    /* JADX INFO: renamed from: c */
    public final C10521h mo15080c() {
        return this.f38386v;
    }

    /* JADX INFO: renamed from: c0 */
    public final AbstractC25927m<SVMediaError> m15122c0(Context context) {
        C10521h c10521h;
        C10521h.a aVar;
        boolean zMo2670E = mo2670E();
        b bVar = new b(this);
        Objects.toString(this.f38372h);
        Objects.toString(this.f38386v);
        if (this.f38372h == MediaLibrary.MediaLibraryState.ERROR && (c10521h = this.f38386v) != null && (aVar = c10521h.f38417a) != null && aVar == C10521h.a.ResourcesFailed) {
            this.f38372h = MediaLibrary.MediaLibraryState.IDLE;
        }
        if (this.f38372h == MediaLibrary.MediaLibraryState.IDLE || zMo2670E) {
            C2308u c2308u = new C2308u(context, this.f38379o, this.f38378n, this.f38380p, this.f38381q, bVar, this, ((AtomicInteger) this.f38369e.f3199a).getAndIncrement(), this, this.f38385u);
            ExecutorService executorService = AbstractC2287V.f7345e;
            C4518o c4518o = C7482a.f25397a;
            C3761o c3761oM32296l = c2308u.m32296l(new C4507d(executorService));
            C1002a c1002a = this.f38368d;
            return new C3753g(new C3750d(new C3752f(c3761oM32296l, new C1570i(c2308u, c1002a)), new C1569h(c2308u, c1002a)), new C1571j(c2308u, c1002a));
        }
        String str = "ML trying to initialize in an invalid state " + this.f38372h;
        if (str != null && FirebaseCrashlytics.getInstance() != null) {
            FirebaseCrashlytics.getInstance().log(str);
        }
        return AbstractC25927m.m32286e(new C0076b("initialize error, state = " + this.f38372h, new SVMediaError(SVMediaError.EnumC10513a.InvalidState)));
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    /* JADX INFO: renamed from: d */
    public final AbstractC25927m<AbstractC10525l> mo15081d(C3651d c3651d, InterfaceC3919g interfaceC3919g) {
        if (!mo15094r()) {
            return AbstractC25927m.m32286e(new C0076b("queryItemsFromAlbum error, state = " + this.f38372h));
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(c3651d);
        AbstractC3920h abstractC3920h = (AbstractC3920h) interfaceC3919g;
        abstractC3920h.m6012l(arrayList);
        abstractC3920h.f13341o = AbstractC3920h.b.ITEMS_FROM_ALBUM;
        return C1297g.m2249u(this.f38371g, interfaceC3919g, this.f38368d, this, this.f38369e);
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    /* JADX INFO: renamed from: e */
    public final AbstractC25927m<AbstractC10525l> mo15082e(C3651d c3651d, InterfaceC3919g interfaceC3919g) {
        if (!mo15094r()) {
            return AbstractC25927m.m32286e(new C0076b("queryItemsFromPlaylist error, state = " + this.f38372h));
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(c3651d);
        AbstractC3920h abstractC3920h = (AbstractC3920h) interfaceC3919g;
        abstractC3920h.m6012l(arrayList);
        abstractC3920h.f13341o = AbstractC3920h.b.ITEMS_FROM_PLAYLIST;
        return C1297g.m2249u(this.f38371g, interfaceC3919g, this.f38368d, this, this.f38369e);
    }

    /* JADX INFO: renamed from: e0 */
    public final boolean m15123e0() {
        MediaLibrary.MediaLibraryState mediaLibraryState = this.f38372h;
        return mediaLibraryState == MediaLibrary.MediaLibraryState.IMPORT_IN_PROGRESS || mediaLibraryState == MediaLibrary.MediaLibraryState.RESET_SYNC_IMPORT_IN_PROGRESS || mediaLibraryState == MediaLibrary.MediaLibraryState.INITIAL_IMPORT_IN_PROGRESS || mediaLibraryState == MediaLibrary.MediaLibraryState.VALIDATING;
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    /* JADX INFO: renamed from: f */
    public final C7847c mo15083f() {
        return this.f38380p;
    }

    /* JADX INFO: renamed from: f0 */
    public final boolean m15124f0() {
        if (m15114d0() == null) {
            return false;
        }
        MediaLibrary.MediaLibraryState mediaLibraryState = ((C10503a) m15114d0()).f38372h;
        return mediaLibraryState == MediaLibrary.MediaLibraryState.ITEMS_INITIALIZED || mediaLibraryState == MediaLibrary.MediaLibraryState.CONTAINERS_INITIALIZED || mediaLibraryState == MediaLibrary.MediaLibraryState.LYRICS_INITIALIZED || mediaLibraryState == MediaLibrary.MediaLibraryState.TASTES_INITIALIZED;
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    /* JADX INFO: renamed from: g */
    public final AbstractC25927m<AbstractC10525l> mo15084g(InterfaceC3919g interfaceC3919g) {
        if (mo15094r()) {
            ((AbstractC3920h) interfaceC3919g).f13341o = AbstractC3920h.b.ITEMS_FROM_LIBRARY;
            return C1297g.m2249u(this.f38371g, interfaceC3919g, this.f38368d, this, this.f38369e);
        }
        return AbstractC25927m.m32286e(new C0076b("queryItemsFromLibrary error, state = " + this.f38372h));
    }

    /* JADX INFO: renamed from: g0 */
    public final AbstractC25927m<C24914a> m15125g0(String playlistGlobalId, String inviteUrl) {
        if (!isReady()) {
            return AbstractC25927m.m32286e(new C0076b("joinCollaboration error, state = " + this.f38372h));
        }
        SVMediaLibrary.SVMediaLibraryPtr library = this.f38371g;
        String str = C2309v.f7434i;
        C1002a operationManager = this.f38368d;
        C19981l.m26525g(operationManager, "operationManager");
        C1000b idGenerator = this.f38369e;
        C19981l.m26525g(idGenerator, "idGenerator");
        C19981l.m26525g(library, "library");
        C19981l.m26525g(playlistGlobalId, "playlistGlobalId");
        C19981l.m26525g(inviteUrl, "inviteUrl");
        C2309v c2309v = new C2309v(((AtomicInteger) idGenerator.f3199a).getAndIncrement(), this, library, playlistGlobalId, inviteUrl);
        ExecutorService executorService = AbstractC2287V.f7345e;
        C4518o c4518o = C7482a.f25397a;
        return new C3753g(new C3750d(new C3752f(c2309v.m32296l(new C4507d(executorService)), new C1570i(c2309v, operationManager)), new C1569h(c2309v, operationManager)), new C1571j(c2309v, operationManager));
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    /* JADX INFO: renamed from: h */
    public final AbstractC25927m<AbstractC10525l> mo15085h(InterfaceC3919g interfaceC3919g) {
        if (mo15094r()) {
            ((AbstractC3920h) interfaceC3919g).f13341o = AbstractC3920h.b.ARTISTS_FROM_LIBRARY;
            return C1297g.m2249u(this.f38371g, interfaceC3919g, this.f38368d, this, this.f38369e);
        }
        return AbstractC25927m.m32286e(new C0076b("queryArtistsFromLibrary error, state = " + this.f38372h));
    }

    /* JADX INFO: renamed from: h0 */
    public final long m15126h0() {
        if (mo15094r()) {
            return this.f38377m.get();
        }
        return -1L;
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    /* JADX INFO: renamed from: i */
    public final C7847c mo15086i() {
        return this.f38381q;
    }

    /* JADX INFO: renamed from: i0 */
    public final AbstractC25927m<C24914a> m15127i0(C3651d c3651d) {
        if (!isReady()) {
            return AbstractC25927m.m32286e(new C0076b("leaveCollaboration error, state = " + this.f38372h));
        }
        SVMediaLibrary.SVMediaLibraryPtr library = this.f38371g;
        String str = C2310w.f7438h;
        C1002a operationManager = this.f38368d;
        C19981l.m26525g(operationManager, "operationManager");
        C1000b idGenerator = this.f38369e;
        C19981l.m26525g(idGenerator, "idGenerator");
        C19981l.m26525g(library, "library");
        C2310w c2310w = new C2310w(((AtomicInteger) idGenerator.f3199a).getAndIncrement(), c3651d, library, this);
        ExecutorService executorService = AbstractC2287V.f7345e;
        C4518o c4518o = C7482a.f25397a;
        return new C3753g(new C3750d(new C3752f(c2310w.m32296l(new C4507d(executorService)), new C1570i(c2310w, operationManager)), new C1569h(c2310w, operationManager)), new C1571j(c2310w, operationManager));
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    public final boolean isReady() {
        MediaLibrary.MediaLibraryState mediaLibraryState = this.f38372h;
        return mediaLibraryState != null && mediaLibraryState == MediaLibrary.MediaLibraryState.INITIALIZED;
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    /* JADX INFO: renamed from: j */
    public final AbstractC25927m<AbstractC10525l> mo15087j(Map<MediaLibrary.EnumC10500e, InterfaceC3919g> map) {
        if (mo15094r()) {
            return C1293c.m2248u(this.f38371g, map, this.f38368d, this, this.f38369e);
        }
        return AbstractC25927m.m32286e(new C0076b("queryEntitiesFromLibrary error, state = " + this.f38372h));
    }

    /* JADX INFO: renamed from: j0 */
    public final AbstractC25927m<AbstractC10525l> m15128j0(List<C3651d> list, InterfaceC3919g interfaceC3919g) {
        if (!mo15094r()) {
            return AbstractC25927m.m32286e(new C0076b("queryItemsFromEntities error, state = " + this.f38372h));
        }
        AbstractC3920h abstractC3920h = (AbstractC3920h) interfaceC3919g;
        abstractC3920h.f13341o = AbstractC3920h.b.ITEMS_METADATA;
        abstractC3920h.m6012l(list);
        return C1297g.m2249u(this.f38371g, interfaceC3919g, this.f38368d, this, this.f38369e);
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    /* JADX INFO: renamed from: k */
    public final AbstractC25927m<AbstractC10525l> mo15088k(C3651d c3651d, InterfaceC3919g interfaceC3919g) {
        if (!mo15094r()) {
            return AbstractC25927m.m32286e(new C0076b("queryItemsFromArtist error, state = " + this.f38372h));
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(c3651d);
        AbstractC3920h abstractC3920h = (AbstractC3920h) interfaceC3919g;
        abstractC3920h.m6012l(arrayList);
        abstractC3920h.f13341o = AbstractC3920h.b.ITEMS_FROM_ARTIST;
        return C1297g.m2249u(this.f38371g, interfaceC3919g, this.f38368d, this, this.f38369e);
    }

    /* JADX INFO: renamed from: k0 */
    public final AbstractC25927m<AbstractC10525l> m15129k0() {
        if (!mo15094r()) {
            return AbstractC25927m.m32286e(new C0076b("queryItemsFromHistoryPlaylist error, state = " + this.f38372h));
        }
        SVMediaLibrary.SVMediaLibraryPtr sVMediaLibraryPtr = this.f38371g;
        C1295e c1295e = new C1295e(((AtomicInteger) this.f38369e.f3199a).getAndIncrement(), C1295e.f3933g, this);
        c1295e.f3934f = sVMediaLibraryPtr;
        ExecutorService executorService = AbstractC1304n.f3952e;
        C4518o c4518o = C7482a.f25397a;
        C3761o c3761oM32296l = c1295e.m32296l(new C4507d(executorService));
        C1002a c1002a = this.f38368d;
        return new C3753g(new C3750d(new C3752f(c3761oM32296l, new C1570i(c1295e, c1002a)), new C1569h(c1295e, c1002a)), new C1571j(c1295e, c1002a));
    }

    @Override // p136G6.InterfaceC1568g
    /* JADX INFO: renamed from: l */
    public final boolean mo2672l() {
        return mo15094r();
    }

    /* JADX INFO: renamed from: l0 */
    public final AbstractC25927m<AbstractC10525l> m15130l0(boolean z10) {
        if (!mo15094r()) {
            return AbstractC25927m.m32286e(new C0076b("queryPinsFromLibrary error, state = " + this.f38372h));
        }
        int i10 = C1303m.f3951f;
        C3913a.b bVar = new C3913a.b();
        bVar.m5991b(C3913a.a.ALBUM);
        bVar.m5991b(C3913a.a.COMPILATION);
        InterfaceC3919g.c cVar = InterfaceC3919g.c.MediaTypeSong;
        bVar.m5994e(cVar);
        InterfaceC3919g.c cVar2 = InterfaceC3919g.c.MediaTypeMusicVideo;
        bVar.m5992c(cVar2);
        bVar.m5992c(InterfaceC3919g.c.MediaTypeMovie);
        bVar.m5992c(InterfaceC3919g.c.MediaTypeTVShow);
        bVar.f13352k = true;
        C3924l.a aVar = C3924l.a.BY_PIN_POSITION;
        C3924l.b bVar2 = C3924l.b.ASCENDING_ORDER;
        bVar.f13342a = new C3924l(aVar, bVar2);
        bVar.f13303o = z10 ? InterfaceC3919g.a.Downloaded : InterfaceC3919g.a.None;
        C3921i.a aVar2 = new C3921i.a();
        aVar2.f13364p = false;
        aVar2.f13362n = true;
        aVar2.f13366r = false;
        aVar2.f13352k = true;
        aVar2.f13342a = new C3924l(aVar, bVar2);
        aVar2.f13344c = z10 ? InterfaceC3919g.a.Downloaded : InterfaceC3919g.a.None;
        C3918f.a aVar3 = new C3918f.a();
        aVar3.f13347f = true;
        aVar3.f13352k = true;
        aVar3.m5996c(cVar);
        aVar3.m5995b(cVar2);
        aVar3.f13342a = new C3924l(aVar, bVar2);
        aVar3.f13344c = z10 ? InterfaceC3919g.a.Downloaded : InterfaceC3919g.a.None;
        C3914b.a aVar4 = new C3914b.a();
        int iM6009a = cVar.m6009a();
        aVar4.f13309m = iM6009a;
        aVar4.f13309m = iM6009a | cVar2.m6009a();
        aVar4.f13310n = false;
        aVar4.f13352k = true;
        aVar4.f13342a = new C3924l(aVar, bVar2);
        aVar4.f13344c = z10 ? InterfaceC3919g.a.Downloaded : InterfaceC3919g.a.None;
        HashMap map = new HashMap();
        map.put(MediaLibrary.EnumC10500e.EntityTypeAlbum, bVar.mo5990a());
        map.put(MediaLibrary.EnumC10500e.EntityTypeContainer, aVar2.mo5990a());
        map.put(MediaLibrary.EnumC10500e.EntityTypeTrack, new C3918f(aVar3));
        map.put(MediaLibrary.EnumC10500e.EntityTypeAlbumArtist, new C3914b(aVar4));
        return C1293c.m2248u(this.f38371g, map, this.f38368d, this, this.f38369e);
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    /* JADX INFO: renamed from: m */
    public final AbstractC25927m<C10516c> mo15089m(C3651d c3651d, boolean z10) {
        if (!isReady()) {
            return AbstractC25927m.m32286e(new C0076b("deleteFromLibrary error, state = " + this.f38372h));
        }
        SVMediaLibrary.SVMediaLibraryPtr sVMediaLibraryPtr = this.f38371g;
        C2302o c2302o = new C2302o(((AtomicInteger) this.f38369e.f3199a).getAndIncrement(), "o", this);
        c2302o.f7406f = sVMediaLibraryPtr;
        c2302o.f7407g = c3651d;
        c2302o.f7408h = z10;
        ExecutorService executorService = AbstractC2287V.f7345e;
        C4518o c4518o = C7482a.f25397a;
        C3761o c3761oM32296l = c2302o.m32296l(new C4507d(executorService));
        C1002a c1002a = this.f38368d;
        return new C3753g(new C3750d(new C3752f(c3761oM32296l, new C1570i(c2302o, c1002a)), new C1569h(c2302o, c1002a)), new C1571j(c2302o, c1002a));
    }

    /* JADX INFO: renamed from: m0 */
    public final AbstractC25927m<AbstractC10525l> m15131m0(C3651d c3651d, boolean z10) {
        if (!mo15094r()) {
            return AbstractC25927m.m32286e(new C0076b("queryItemsFromPlaylist error, state = " + this.f38372h));
        }
        C3918f c3918f = new C3918f(new C3918f.a());
        ArrayList arrayList = new ArrayList();
        arrayList.add(c3651d);
        c3918f.f13332f = !z10;
        c3918f.m6012l(arrayList);
        c3918f.f13341o = AbstractC3920h.b.COLLABORATORS_FROM_PLAYLIST;
        return C1297g.m2249u(this.f38371g, c3918f, this.f38368d, this, this.f38369e);
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    /* JADX INFO: renamed from: n */
    public final SVMediaLibrary.SVMediaLibraryPtr mo15090n() {
        return this.f38371g;
    }

    /* JADX INFO: renamed from: n0 */
    public final AbstractC25927m<C24914a> m15132n0(C3651d c3651d, String socialProfileId) {
        if (!isReady()) {
            return AbstractC25927m.m32286e(new C0076b("removeCollaboration error, state = " + this.f38372h));
        }
        SVMediaLibrary.SVMediaLibraryPtr library = this.f38371g;
        String str = C2267A.f7282i;
        C1002a operationManager = this.f38368d;
        C19981l.m26525g(operationManager, "operationManager");
        C1000b idGenerator = this.f38369e;
        C19981l.m26525g(idGenerator, "idGenerator");
        C19981l.m26525g(library, "library");
        C19981l.m26525g(socialProfileId, "socialProfileId");
        C2267A c2267a = new C2267A(((AtomicInteger) idGenerator.f3199a).getAndIncrement(), c3651d, library, this, socialProfileId);
        ExecutorService executorService = AbstractC2287V.f7345e;
        C4518o c4518o = C7482a.f25397a;
        return new C3753g(new C3750d(new C3752f(c2267a.m32296l(new C4507d(executorService)), new C1570i(c2267a, operationManager)), new C1569h(c2267a, operationManager)), new C1571j(c2267a, operationManager));
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    /* JADX INFO: renamed from: o */
    public final AbstractC25927m<SVMediaError> mo15091o(boolean z10) {
        if (!isReady()) {
            return AbstractC25927m.m32286e(new C0076b("enablePrivateListening error, state = " + this.f38372h));
        }
        SVMediaLibrary.SVMediaLibraryPtr sVMediaLibraryPtr = this.f38371g;
        C2304q c2304q = new C2304q(((AtomicInteger) this.f38369e.f3199a).getAndIncrement(), C2304q.f7412h, this);
        c2304q.f7413f = sVMediaLibraryPtr;
        c2304q.f7414g = z10;
        ExecutorService executorService = AbstractC2287V.f7345e;
        C4518o c4518o = C7482a.f25397a;
        C3761o c3761oM32296l = c2304q.m32296l(new C4507d(executorService));
        C1002a c1002a = this.f38368d;
        return new C3753g(new C3750d(new C3752f(c3761oM32296l, new C1570i(c2304q, c1002a)), new C1569h(c2304q, c1002a)), new C1571j(c2304q, c1002a));
    }

    /* JADX INFO: renamed from: o0 */
    public final AbstractC25927m<SVMediaError> m15133o0(Context context) {
        this.f38386v = null;
        Objects.toString(this.f38372h);
        if (this.f38372h == MediaLibrary.MediaLibraryState.IDLE) {
            return AbstractC25927m.m32286e(new C0076b("reset error, state = " + this.f38372h));
        }
        SVMediaLibrary.SVMediaLibraryPtr sVMediaLibraryPtr = this.f38371g;
        b bVar = new b(this);
        C2270D c2270d = new C2270D(((AtomicInteger) this.f38369e.f3199a).getAndIncrement(), "D", this);
        c2270d.f7293f = context;
        c2270d.f7294g = sVMediaLibraryPtr;
        c2270d.f7295h = this.f38380p;
        c2270d.f7296i = this.f38381q;
        c2270d.f7297j = bVar;
        int i10 = C23422a.f78225b;
        c2270d.f7298k = context.getDatabasePath("MediaLibrary.sqlitedb").getAbsolutePath().replaceAll("MediaLibrary.sqlitedb", "");
        ExecutorService executorService = AbstractC2287V.f7345e;
        C4518o c4518o = C7482a.f25397a;
        C3761o c3761oM32296l = c2270d.m32296l(new C4507d(executorService));
        C1002a c1002a = this.f38368d;
        return new C3753g(new C3750d(new C3752f(c3761oM32296l, new C1570i(c2270d, c1002a)), new C1569h(c2270d, c1002a)), new C1571j(c2270d, c1002a));
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    /* JADX INFO: renamed from: p */
    public final AbstractC25927m<Boolean> mo15092p(InterfaceC3919g interfaceC3919g) {
        if (!mo15094r()) {
            return AbstractC25927m.m32286e(new C0076b("isEmpty error, state = " + this.f38372h));
        }
        SVMediaLibrary.SVMediaLibraryPtr sVMediaLibraryPtr = this.f38371g;
        C1292b c1292b = new C1292b(((AtomicInteger) this.f38369e.f3199a).getAndIncrement(), "b", this);
        c1292b.f3928g = sVMediaLibraryPtr;
        c1292b.f3927f = interfaceC3919g;
        ExecutorService executorService = AbstractC1304n.f3952e;
        C4518o c4518o = C7482a.f25397a;
        C3761o c3761oM32296l = c1292b.m32296l(new C4507d(executorService));
        C1002a c1002a = this.f38368d;
        return new C3753g(new C3750d(new C3752f(c3761oM32296l, new C1570i(c1292b, c1002a)), new C1569h(c1292b, c1002a)), new C1571j(c1292b, c1002a));
    }

    /* JADX INFO: renamed from: p0 */
    public final AbstractC25927m<C24914a> m15134p0(C3651d c3651d) {
        if (!isReady()) {
            return AbstractC25927m.m32286e(new C0076b("endCollaboration error, state = " + this.f38372h));
        }
        SVMediaLibrary.SVMediaLibraryPtr library = this.f38371g;
        String str = C2269C.f7290h;
        C1002a operationManager = this.f38368d;
        C19981l.m26525g(operationManager, "operationManager");
        C1000b idGenerator = this.f38369e;
        C19981l.m26525g(idGenerator, "idGenerator");
        C19981l.m26525g(library, "library");
        C2269C c2269c = new C2269C(((AtomicInteger) idGenerator.f3199a).getAndIncrement(), c3651d, library, this);
        ExecutorService executorService = AbstractC2287V.f7345e;
        C4518o c4518o = C7482a.f25397a;
        return new C3753g(new C3750d(new C3752f(c2269c.m32296l(new C4507d(executorService)), new C1570i(c2269c, operationManager)), new C1569h(c2269c, operationManager)), new C1571j(c2269c, operationManager));
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    /* JADX INFO: renamed from: q */
    public final AbstractC25927m<C23670a> mo15093q(List<C3651d> list) {
        return mo15099w(list, MediaLibrary.EnumC10498c.Unknown, true);
    }

    /* JADX INFO: renamed from: q0 */
    public final long m15135q0() {
        if (mo15094r()) {
            return this.f38376l.get();
        }
        return -1L;
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    /* JADX INFO: renamed from: r */
    public final boolean mo15094r() {
        C10521h c10521h;
        C10521h.a aVar;
        MediaLibrary.MediaLibraryState mediaLibraryState = this.f38372h;
        return isReady() || (mediaLibraryState == MediaLibrary.MediaLibraryState.IMPORT_IN_PROGRESS || mediaLibraryState == MediaLibrary.MediaLibraryState.RESET_SYNC_IMPORT_IN_PROGRESS) || m15124f0() || !(mediaLibraryState != MediaLibrary.MediaLibraryState.ERROR || (c10521h = this.f38386v) == null || (aVar = c10521h.f38417a) == C10521h.a.InitialLoadItemsFailed || aVar == C10521h.a.ValidationFailed || aVar == C10521h.a.ResourcesFailed);
    }

    /* JADX INFO: renamed from: r0 */
    public final C3753g m15136r0(SVPlaylistSessionNative.SVPlaylistSessionSRef playlistSessionSRef, ArrayList arrayList) {
        ArrayList arrayList2 = C2272F.f7302g;
        C19981l.m26525g(playlistSessionSRef, "playlistSessionSRef");
        C1000b idGenerator = this.f38369e;
        C19981l.m26525g(idGenerator, "idGenerator");
        C2272F c2272f = new C2272F(playlistSessionSRef, this, ((AtomicInteger) idGenerator.f3199a).getAndIncrement(), arrayList);
        ExecutorService executorService = AbstractC2287V.f7345e;
        C4518o c4518o = C7482a.f25397a;
        C3761o c3761oM32296l = c2272f.m32296l(new C4507d(executorService));
        C1002a c1002a = this.f38368d;
        return new C3753g(new C3750d(new C3752f(c3761oM32296l, new C1570i(c2272f, c1002a)), new C1569h(c2272f, c1002a)), new C1571j(c2272f, c1002a));
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    /* JADX INFO: renamed from: s */
    public final AbstractC25927m<C10516c> mo15095s(List<C3651d> entities, List<CollectionItemView> collectionItemViews) {
        if (!isReady()) {
            return AbstractC25927m.m32286e(new C0076b("setItemLikeState error, state = " + this.f38372h));
        }
        SVMediaLibrary.SVMediaLibraryPtr library = this.f38371g;
        int i10 = C2279M.f7324i;
        C19981l.m26525g(library, "library");
        C19981l.m26525g(entities, "entities");
        C19981l.m26525g(collectionItemViews, "collectionItemViews");
        C1000b idGenerator = this.f38369e;
        C19981l.m26525g(idGenerator, "idGenerator");
        C2279M c2279m = new C2279M(library, entities, collectionItemViews, this, ((AtomicInteger) idGenerator.f3199a).getAndIncrement());
        ExecutorService executorService = AbstractC2287V.f7345e;
        C4518o c4518o = C7482a.f25397a;
        C3761o c3761oM32296l = c2279m.m32296l(new C4507d(executorService));
        C1002a c1002a = this.f38368d;
        return new C3753g(new C3750d(new C3752f(c3761oM32296l, new C1570i(c2279m, c1002a)), new C1569h(c2279m, c1002a)), new C1571j(c2279m, c1002a));
    }

    /* JADX INFO: renamed from: s0 */
    public final AbstractC25927m<SVMediaError> m15137s0(C3648a c3648a) {
        if (isReady()) {
            return C2297j.m3639v(this.f38371g, c3648a, MediaLibrary.EnumC10499d.SourceLibraryPage, this, this.f38368d, this.f38369e);
        }
        return AbstractC25927m.m32286e(new C0076b("setItemDownloaded error, state = " + this.f38372h));
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary, p136G6.InterfaceC1568g
    public final MediaLibrary.MediaLibraryState state() {
        return this.f38372h;
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    /* JADX INFO: renamed from: t */
    public final AbstractC25927m<AbstractC10525l> mo15096t(C3651d c3651d, InterfaceC3919g interfaceC3919g) {
        if (!mo15094r()) {
            return AbstractC25927m.m32286e(new C0076b("queryAlbumsFromArtist error, state = " + this.f38372h));
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(c3651d);
        AbstractC3920h abstractC3920h = (AbstractC3920h) interfaceC3919g;
        abstractC3920h.m6012l(arrayList);
        abstractC3920h.f13341o = AbstractC3920h.b.ALBUMS_FROM_ARTIST;
        return C1297g.m2249u(this.f38371g, interfaceC3919g, this.f38368d, this, this.f38369e);
    }

    /* JADX INFO: renamed from: t0 */
    public final AbstractC25927m<C24914a> m15138t0(C3651d c3651d, boolean z10) {
        if (!isReady()) {
            return AbstractC25927m.m32286e(new C0076b("startCollaboration error, state = " + this.f38372h));
        }
        SVMediaLibrary.SVMediaLibraryPtr library = this.f38371g;
        String str = C2275I.f7309i;
        C1002a operationManager = this.f38368d;
        C19981l.m26525g(operationManager, "operationManager");
        C1000b idGenerator = this.f38369e;
        C19981l.m26525g(idGenerator, "idGenerator");
        C19981l.m26525g(library, "library");
        C2275I c2275i = new C2275I(((AtomicInteger) idGenerator.f3199a).getAndIncrement(), this, library, c3651d, z10);
        ExecutorService executorService = AbstractC2287V.f7345e;
        C4518o c4518o = C7482a.f25397a;
        return new C3753g(new C3750d(new C3752f(c2275i.m32296l(new C4507d(executorService)), new C1570i(c2275i, operationManager)), new C1569h(c2275i, operationManager)), new C1571j(c2275i, operationManager));
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    /* JADX INFO: renamed from: u */
    public final AbstractC25927m<SVMediaError> mo15097u(C3651d c3651d, MediaLibrary.EnumC10499d enumC10499d) {
        if (!isReady()) {
            return AbstractC25927m.m32286e(new C0076b("clearItemDownloadState error, state = " + this.f38372h));
        }
        C2297j c2297j = new C2297j(this.f38371g, c3651d, 0, enumC10499d, this, ((AtomicInteger) this.f38369e.f3199a).getAndIncrement());
        ExecutorService executorService = AbstractC2287V.f7345e;
        C4518o c4518o = C7482a.f25397a;
        C3761o c3761oM32296l = c2297j.m32296l(new C4507d(executorService));
        C1002a c1002a = this.f38368d;
        return new C3753g(new C3750d(new C3752f(c3761oM32296l, new C1570i(c2297j, c1002a)), new C1569h(c2297j, c1002a)), new C1571j(c2297j, c1002a));
    }

    /* JADX INFO: renamed from: u0 */
    public final AbstractC25927m<SVMediaError> m15139u0(C3651d albumInfo) {
        if (!isReady()) {
            return AbstractC25927m.m32286e(new C0076b("updateAlbumItemsAvailability error, state = " + this.f38372h));
        }
        SVMediaLibrary.SVMediaLibraryPtr library = this.f38371g;
        int i10 = C2277K.f7316h;
        C19981l.m26525g(library, "library");
        C19981l.m26525g(albumInfo, "albumInfo");
        C1002a operationManager = this.f38368d;
        C19981l.m26525g(operationManager, "operationManager");
        C1000b idGenerator = this.f38369e;
        C19981l.m26525g(idGenerator, "idGenerator");
        C2277K c2277k = new C2277K(((AtomicInteger) idGenerator.f3199a).getAndIncrement(), albumInfo, library, this);
        ExecutorService executorService = AbstractC2287V.f7345e;
        C4518o c4518o = C7482a.f25397a;
        return new C3753g(new C3750d(new C3752f(c2277k.m32296l(new C4507d(executorService)), new C1570i(c2277k, operationManager)), new C1569h(c2277k, operationManager)), new C1571j(c2277k, operationManager));
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    /* JADX INFO: renamed from: v */
    public final AbstractC25927m<AbstractC10525l> mo15098v(InterfaceC3919g interfaceC3919g) {
        if (mo15094r()) {
            ((AbstractC3920h) interfaceC3919g).f13341o = AbstractC3920h.b.ALBUMS_FROM_LIBRARY;
            return C1297g.m2249u(this.f38371g, interfaceC3919g, this.f38368d, this, this.f38369e);
        }
        return AbstractC25927m.m32286e(new C0076b("queryAlbumsFromLibrary error, state = " + this.f38372h));
    }

    /* JADX INFO: renamed from: v0 */
    public final AbstractC25927m<SVMediaError> m15140v0(MediaLibrary.EnumC10502g enumC10502g) {
        if (!isReady()) {
            return AbstractC25927m.m32286e(new C0076b("updateLibrary error, state = " + this.f38372h));
        }
        SVMediaLibrary.SVMediaLibraryPtr sVMediaLibraryPtr = this.f38371g;
        C2283Q c2283q = new C2283Q(((AtomicInteger) this.f38369e.f3199a).getAndIncrement(), "Q", this);
        c2283q.f7333f = this.f38367c;
        c2283q.f7334g = sVMediaLibraryPtr;
        c2283q.f7335h = enumC10502g;
        c2283q.f7336i = this.f38381q;
        ExecutorService executorService = AbstractC2287V.f7345e;
        C4518o c4518o = C7482a.f25397a;
        C3761o c3761oM32296l = c2283q.m32296l(new C4507d(executorService));
        C1002a c1002a = this.f38368d;
        return new C3753g(new C3750d(new C3752f(c3761oM32296l, new C1570i(c2283q, c1002a)), new C1569h(c2283q, c1002a)), new C1571j(c2283q, c1002a));
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    /* JADX INFO: renamed from: w */
    public final AbstractC25927m<C23670a> mo15099w(List<C3651d> list, MediaLibrary.EnumC10498c enumC10498c, boolean z10) {
        if (!mo15094r()) {
            return AbstractC25927m.m32286e(new C0076b("queryArtworkForItems error, state = " + this.f38372h));
        }
        SVMediaLibrary.SVMediaLibraryPtr sVMediaLibraryPtr = this.f38371g;
        C1291a c1291a = new C1291a(((AtomicInteger) this.f38369e.f3199a).getAndIncrement(), CarrierLinkQueryParameters.ADAM_ID, this);
        c1291a.f3922f = this.f38367c;
        c1291a.f3923g = sVMediaLibraryPtr;
        c1291a.f3924h = new ArrayList(list);
        c1291a.f3925i = enumC10498c;
        c1291a.f3926j = z10;
        ThreadPoolExecutor threadPoolExecutor = C1291a.f3921k;
        C4518o c4518o = C7482a.f25397a;
        C3761o c3761oM32296l = c1291a.m32296l(new C4507d(threadPoolExecutor));
        C1002a c1002a = this.f38368d;
        return new C3753g(new C3750d(new C3752f(c3761oM32296l, new C1570i(c1291a, c1002a)), new C1569h(c1291a, c1002a)), new C1571j(c1291a, c1002a));
    }

    /* JADX INFO: renamed from: w0 */
    public final AbstractC25927m<C10523j> m15141w0(List<C3651d> list, MediaLibrary.EnumC10502g enumC10502g) {
        if (!isReady()) {
            return AbstractC25927m.m32286e(new C0076b("updateSubscribedPlaylist error, state = " + this.f38372h));
        }
        SVMediaLibrary.SVMediaLibraryPtr sVMediaLibraryPtr = this.f38371g;
        C2285T c2285t = new C2285T(((AtomicInteger) this.f38369e.f3199a).getAndIncrement(), "T", this);
        c2285t.f7341f = this.f38367c;
        c2285t.f7342g = sVMediaLibraryPtr;
        c2285t.f7343h = list;
        c2285t.f7344i = enumC10502g;
        ExecutorService executorService = AbstractC2287V.f7345e;
        C4518o c4518o = C7482a.f25397a;
        C3761o c3761oM32296l = c2285t.m32296l(new C4507d(executorService));
        C1002a c1002a = this.f38368d;
        return new C3753g(new C3750d(new C3752f(c3761oM32296l, new C1570i(c2285t, c1002a)), new C1569h(c2285t, c1002a)), new C1571j(c2285t, c1002a));
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    /* JADX INFO: renamed from: x */
    public final AbstractC25927m<AbstractC10525l> mo15100x(C3651d c3651d) {
        if (!mo15094r()) {
            return AbstractC25927m.m32286e(new C0076b("queryPlaylistItemReactions error, state = " + this.f38372h));
        }
        C3918f c3918f = new C3918f(new C3918f.a());
        ArrayList arrayList = new ArrayList();
        arrayList.add(c3651d);
        c3918f.m6012l(arrayList);
        c3918f.f13341o = AbstractC3920h.b.REACTIONS_FROM_PLAYLIST_ITEM;
        return C1297g.m2249u(this.f38371g, c3918f, this.f38368d, this, this.f38369e);
    }

    @Override // com.apple.android.medialibrary.library.MediaLibrary
    /* JADX INFO: renamed from: y */
    public final C7846b mo15101y() {
        return this.f38383s;
    }

    @Override // p136G6.InterfaceC1568g
    /* JADX INFO: renamed from: z */
    public final boolean mo2673z() {
        MediaLibrary.MediaLibraryState mediaLibraryState = this.f38372h;
        return isReady() || (mediaLibraryState == MediaLibrary.MediaLibraryState.IMPORT_IN_PROGRESS || mediaLibraryState == MediaLibrary.MediaLibraryState.RESET_SYNC_IMPORT_IN_PROGRESS) || m15124f0();
    }
}
