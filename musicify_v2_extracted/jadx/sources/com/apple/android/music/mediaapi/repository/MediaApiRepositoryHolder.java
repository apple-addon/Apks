package com.apple.android.music.mediaapi.repository;

import Nj.AbstractC1704i0;
import Nj.C1699g;
import Nj.C1706j0;
import android.content.Context;
import androidx.room.C2985t;
import androidx.room.w;
import com.apple.android.music.mediaapi.cache.MediaApiCache;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C5263g;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.l;
import p108ei.f;
import p319p9.i;
import p455w9.InterfaceC6589a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder;", "", "<init>", "()V", "Companion", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MediaApiRepositoryHolder {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static volatile MediaApiRepository instance;
    private static volatile p380s9.c mediaApiSharedPreferences;
    private static B9.a mediaApiTokenProvider;
    private static p380s9.b resourceProvider;
    private static final AbstractC1704i0 singleThreadDispatcher;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ3\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0017\u001a\u00020\fH\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\u0011\u0010\u001a\u001a\u0004\u0018\u00010\u0010H\u0000¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u001dH\u0007¢\u0006\u0004\b \u0010\u001fJ\u0015\u0010#\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0012H\u0007¢\u0006\u0004\b%\u0010\u0003J\u0010\u0010&\u001a\u00020\u0012H\u0086@¢\u0006\u0004\b&\u0010'R\"\u0010)\u001a\u00020(8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u0017\u00100\u001a\u00020/8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u00104R\u0018\u0010\r\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u00105R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u00106¨\u00067"}, d2 = {"Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;", "", "<init>", "()V", "Ls9/a;", "errorReporter", "Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;", "buildMediaApiRepositoryImpl", "(Ls9/a;)Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;", "", "isInitialized", "()Z", "Ls9/c;", "mediaApiSharedPreferences", "Ls9/b;", "resourceProvider", "LB9/a;", "mediaApiTokenProvider", "", "init", "(Ls9/c;Ls9/a;Ls9/b;LB9/a;)V", "getMediaApiSharedPreferences$SV_MediaApi_release", "()Ls9/c;", "getMediaApiSharedPreferences", "getMediaApiTokenProvider$SV_MediaApi_release", "()LB9/a;", "getMediaApiTokenProvider", "getMediaApiResourceProvider", "()Ls9/b;", "Lw9/a;", "getMediaApi", "()Lw9/a;", "getMediaApiWithHTTPCache", "LNj/G;", "scope", "clearAsync", "(LNj/G;)V", "clearBlocking", "clear", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;", "instance", "Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;", "getInstance", "()Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;", "setInstance", "(Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;)V", "LNj/i0;", "singleThreadDispatcher", "LNj/i0;", "getSingleThreadDispatcher", "()LNj/i0;", "Ls9/b;", "Ls9/c;", "LB9/a;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C5263g c5263g) {
            this();
        }

        private final MediaApiRepositoryImpl buildMediaApiRepositoryImpl(p380s9.a errorReporter) {
            InterfaceC6589a mediaApi = getMediaApi();
            synchronized (G.f62970a.b(MediaApiCache.class)) {
                try {
                    if (i.f68191a == null) {
                        w.a aVarA = C2985t.a((Context) Oc.c.h().a().f2301a, MediaApiCache.class, "MediaApiCache");
                        aVarA.f33825p = false;
                        aVarA.f33826q = true;
                        i.f68191a = (MediaApiCache) aVarA.b();
                    }
                    Unit unit = Unit.f62964a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            MediaApiCache mediaApiCache = i.f68191a;
            if (mediaApiCache == null) {
                l.m("INSTANCE");
                throw null;
            }
            return new MediaApiRepositoryImpl(mediaApi, mediaApiCache, 0, errorReporter, 4, null);
        }

        public final Object clear(Continuation<? super Unit> continuation) throws Throwable {
            Object objF = C1699g.f(getSingleThreadDispatcher(), new MediaApiRepositoryHolder$Companion$clear$2(null), continuation);
            return objF == p129fi.a.COROUTINE_SUSPENDED ? objF : Unit.f62964a;
        }

        public final void clearAsync(Nj.G scope) {
            l.g(scope, "scope");
            C1699g.c(scope, null, null, new MediaApiRepositoryHolder$Companion$clearAsync$1(null), 3);
        }

        public final void clearBlocking() {
            C1699g.d(f.f57341a, new MediaApiRepositoryHolder$Companion$clearBlocking$1(null));
        }

        public final MediaApiRepository getInstance() {
            MediaApiRepository mediaApiRepository = MediaApiRepositoryHolder.instance;
            if (mediaApiRepository != null) {
                return mediaApiRepository;
            }
            l.m("instance");
            throw null;
        }

        public final InterfaceC6589a getMediaApi() {
            return E.a.h();
        }

        public final p380s9.b getMediaApiResourceProvider() {
            return MediaApiRepositoryHolder.resourceProvider;
        }

        public final p380s9.c getMediaApiSharedPreferences$SV_MediaApi_release() {
            p380s9.c cVar = MediaApiRepositoryHolder.mediaApiSharedPreferences;
            if (cVar != null) {
                return cVar;
            }
            throw new IllegalStateException("MediaApiRepositoryHolder has not been initialized with a valid MediaApiSharedPreferences");
        }

        public final B9.a getMediaApiTokenProvider$SV_MediaApi_release() {
            return MediaApiRepositoryHolder.mediaApiTokenProvider;
        }

        public final InterfaceC6589a getMediaApiWithHTTPCache() {
            return E.a.i();
        }

        public final AbstractC1704i0 getSingleThreadDispatcher() {
            return MediaApiRepositoryHolder.singleThreadDispatcher;
        }

        public final void init(p380s9.c mediaApiSharedPreferences, p380s9.a errorReporter, p380s9.b resourceProvider, B9.a mediaApiTokenProvider) {
            l.g(mediaApiSharedPreferences, "mediaApiSharedPreferences");
            l.g(errorReporter, "errorReporter");
            MediaApiRepositoryHolder.resourceProvider = resourceProvider;
            MediaApiRepositoryHolder.mediaApiSharedPreferences = mediaApiSharedPreferences;
            MediaApiRepositoryHolder.mediaApiTokenProvider = mediaApiTokenProvider;
            setInstance(buildMediaApiRepositoryImpl(errorReporter));
        }

        public final boolean isInitialized() {
            return MediaApiRepositoryHolder.mediaApiSharedPreferences != null;
        }

        public final void setInstance(MediaApiRepository mediaApiRepository) {
            l.g(mediaApiRepository, "<set-?>");
            MediaApiRepositoryHolder.instance = mediaApiRepository;
        }

        private Companion() {
        }
    }

    static {
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        l.f(executorServiceNewSingleThreadExecutor, "newSingleThreadExecutor(...)");
        singleThreadDispatcher = new C1706j0(executorServiceNewSingleThreadExecutor);
    }

    public static final void clearBlocking() {
        INSTANCE.clearBlocking();
    }

    public static final InterfaceC6589a getMediaApiWithHTTPCache() {
        return INSTANCE.getMediaApiWithHTTPCache();
    }

    public static final void init(p380s9.c cVar, p380s9.a aVar, p380s9.b bVar, B9.a aVar2) {
        INSTANCE.init(cVar, aVar, bVar, aVar2);
    }
}
