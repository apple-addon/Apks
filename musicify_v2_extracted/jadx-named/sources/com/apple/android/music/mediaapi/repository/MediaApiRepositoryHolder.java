package com.apple.android.music.mediaapi.repository;

import android.content.Context;
import androidx.room.AbstractC9504w;
import androidx.room.C9501t;
import com.apple.android.music.mediaapi.cache.MediaApiCache;
import fi.EnumC18475a;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p031B9.InterfaceC0270a;
import p087E.C0911a;
import p292Nj.AbstractC4106i0;
import p292Nj.C4101g;
import p292Nj.C4108j0;
import p292Nj.InterfaceC4052G;
import p306Oc.C4446c;
import p625ei.C18311f;
import p815p9.C21542i;
import p871s9.InterfaceC23130a;
import p871s9.InterfaceC23131b;
import p871s9.InterfaceC23132c;
import p929w9.InterfaceC24474a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder;", "", "<init>", "()V", "Companion", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class MediaApiRepositoryHolder {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static volatile MediaApiRepository instance;
    private static volatile InterfaceC23132c mediaApiSharedPreferences;
    private static InterfaceC0270a mediaApiTokenProvider;
    private static InterfaceC23131b resourceProvider;
    private static final AbstractC4106i0 singleThreadDispatcher;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ3\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0017\u001a\u00020\fH\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\u0011\u0010\u001a\u001a\u0004\u0018\u00010\u0010H\u0000¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u001dH\u0007¢\u0006\u0004\b \u0010\u001fJ\u0015\u0010#\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0012H\u0007¢\u0006\u0004\b%\u0010\u0003J\u0010\u0010&\u001a\u00020\u0012H\u0086@¢\u0006\u0004\b&\u0010'R\"\u0010)\u001a\u00020(8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u0017\u00100\u001a\u00020/8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u00104R\u0018\u0010\r\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u00105R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u00106¨\u00067"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;", "", "<init>", "()V", "Ls9/a;", "errorReporter", "Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;", "buildMediaApiRepositoryImpl", "(Ls9/a;)Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;", "", "isInitialized", "()Z", "Ls9/c;", "mediaApiSharedPreferences", "Ls9/b;", "resourceProvider", "LB9/a;", "mediaApiTokenProvider", "", "init", "(Ls9/c;Ls9/a;Ls9/b;LB9/a;)V", "getMediaApiSharedPreferences$SV_MediaApi_release", "()Ls9/c;", "getMediaApiSharedPreferences", "getMediaApiTokenProvider$SV_MediaApi_release", "()LB9/a;", "getMediaApiTokenProvider", "getMediaApiResourceProvider", "()Ls9/b;", "Lw9/a;", "getMediaApi", "()Lw9/a;", "getMediaApiWithHTTPCache", "LNj/G;", "scope", "clearAsync", "(LNj/G;)V", "clearBlocking", "clear", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;", "instance", "Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;", "getInstance", "()Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;", "setInstance", "(Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;)V", "LNj/i0;", "singleThreadDispatcher", "LNj/i0;", "getSingleThreadDispatcher", "()LNj/i0;", "Ls9/b;", "Ls9/c;", "LB9/a;", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        private final MediaApiRepositoryImpl buildMediaApiRepositoryImpl(InterfaceC23130a errorReporter) {
            InterfaceC24474a mediaApi = getMediaApi();
            synchronized (C19965G.f64588a.mo26494b(MediaApiCache.class)) {
                try {
                    if (C21542i.f69878a == null) {
                        AbstractC9504w.a aVarM13857a = C9501t.m13857a((Context) C4446c.m6770h().m26776a().f2300a, MediaApiCache.class, "MediaApiCache");
                        aVarM13857a.f34341p = false;
                        aVarM13857a.f34342q = true;
                        C21542i.f69878a = (MediaApiCache) aVarM13857a.m13865b();
                    }
                    Unit unit = Unit.f64582a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            MediaApiCache mediaApiCache = C21542i.f69878a;
            if (mediaApiCache == null) {
                C19981l.m26531m("INSTANCE");
                throw null;
            }
            return new MediaApiRepositoryImpl(mediaApi, mediaApiCache, 0, errorReporter, 4, null);
        }

        public final Object clear(Continuation<? super Unit> continuation) throws Throwable {
            Object objM6224f = C4101g.m6224f(getSingleThreadDispatcher(), new MediaApiRepositoryHolder$Companion$clear$2(null), continuation);
            return objM6224f == EnumC18475a.COROUTINE_SUSPENDED ? objM6224f : Unit.f64582a;
        }

        public final void clearAsync(InterfaceC4052G scope) {
            C19981l.m26525g(scope, "scope");
            C4101g.m6221c(scope, null, null, new MediaApiRepositoryHolder$Companion$clearAsync$1(null), 3);
        }

        public final void clearBlocking() {
            C4101g.m6222d(C18311f.f58862a, new MediaApiRepositoryHolder$Companion$clearBlocking$1(null));
        }

        public final MediaApiRepository getInstance() {
            MediaApiRepository mediaApiRepository = MediaApiRepositoryHolder.instance;
            if (mediaApiRepository != null) {
                return mediaApiRepository;
            }
            C19981l.m26531m("instance");
            throw null;
        }

        public final InterfaceC24474a getMediaApi() {
            return C0911a.m1576h();
        }

        public final InterfaceC23131b getMediaApiResourceProvider() {
            return MediaApiRepositoryHolder.resourceProvider;
        }

        public final InterfaceC23132c getMediaApiSharedPreferences$SV_MediaApi_release() {
            InterfaceC23132c interfaceC23132c = MediaApiRepositoryHolder.mediaApiSharedPreferences;
            if (interfaceC23132c != null) {
                return interfaceC23132c;
            }
            throw new IllegalStateException("MediaApiRepositoryHolder has not been initialized with a valid MediaApiSharedPreferences");
        }

        public final InterfaceC0270a getMediaApiTokenProvider$SV_MediaApi_release() {
            return MediaApiRepositoryHolder.mediaApiTokenProvider;
        }

        public final InterfaceC24474a getMediaApiWithHTTPCache() {
            return C0911a.m1577i();
        }

        public final AbstractC4106i0 getSingleThreadDispatcher() {
            return MediaApiRepositoryHolder.singleThreadDispatcher;
        }

        public final void init(InterfaceC23132c mediaApiSharedPreferences, InterfaceC23130a errorReporter, InterfaceC23131b resourceProvider, InterfaceC0270a mediaApiTokenProvider) {
            C19981l.m26525g(mediaApiSharedPreferences, "mediaApiSharedPreferences");
            C19981l.m26525g(errorReporter, "errorReporter");
            MediaApiRepositoryHolder.resourceProvider = resourceProvider;
            MediaApiRepositoryHolder.mediaApiSharedPreferences = mediaApiSharedPreferences;
            MediaApiRepositoryHolder.mediaApiTokenProvider = mediaApiTokenProvider;
            setInstance(buildMediaApiRepositoryImpl(errorReporter));
        }

        public final boolean isInitialized() {
            return MediaApiRepositoryHolder.mediaApiSharedPreferences != null;
        }

        public final void setInstance(MediaApiRepository mediaApiRepository) {
            C19981l.m26525g(mediaApiRepository, "<set-?>");
            MediaApiRepositoryHolder.instance = mediaApiRepository;
        }

        private Companion() {
        }
    }

    static {
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        C19981l.m26524f(executorServiceNewSingleThreadExecutor, "newSingleThreadExecutor(...)");
        singleThreadDispatcher = new C4108j0(executorServiceNewSingleThreadExecutor);
    }

    public static final void clearBlocking() {
        INSTANCE.clearBlocking();
    }

    public static final InterfaceC24474a getMediaApiWithHTTPCache() {
        return INSTANCE.getMediaApiWithHTTPCache();
    }

    public static final void init(InterfaceC23132c interfaceC23132c, InterfaceC23130a interfaceC23130a, InterfaceC23131b interfaceC23131b, InterfaceC0270a interfaceC0270a) {
        INSTANCE.init(interfaceC23132c, interfaceC23130a, interfaceC23131b, interfaceC0270a);
    }
}
