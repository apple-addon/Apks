package com.apple.android.music;

import F7.C1128g;
import I.C1263s0;
import J3.C1334e;
import J3.C1364v;
import J4.X2;
import M5.C1645e;
import M5.EnumC1649i;
import Nj.C1699g;
import Rb.C1879h;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.os.Build;
import android.util.Log;
import android.util.Pair;
import androidx.lifecycle.C2925x;
import com.airbnb.epoxy.Carousel;
import com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.PlaylistDialogJNIConnectorKotlin;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.mediaservices.javanative.callback.ErrorReporterCallback;
import com.apple.android.mediaservices.javanative.common.AndroidMediaServices;
import com.apple.android.mediaservices.javanative.utils.SVErrorReporter;
import com.apple.android.music.commerce.events.ExplicitSettingsUpdateEvent;
import com.apple.android.music.common.activity.PlayerActivity;
import com.apple.android.music.common.audioanalysis.AudioAnalysisRefreshWorker;
import com.apple.android.music.common.audioanalysis.AudioAnalysisSanitizerWorker;
import com.apple.android.music.data.emoji.EmojiProvider;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.medialibrary.actions.RemoveOfflineAvailableMLAction;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.notifications.InappNotificationsDB;
import com.apple.android.music.playback.BR;
import com.apple.android.music.playback.SleepTimer;
import com.apple.android.music.playback.preferences.MediaPlaybackPreferences;
import com.apple.android.music.player.MediaPlaybackService;
import com.apple.android.music.pushnotifications.PushNotificationsHandler;
import com.apple.android.music.pushnotifications.controllers.PushNotificationsService;
import com.apple.android.music.storeapi.stores.StoreExtensionsKt;
import com.apple.android.music.utils.C4153i;
import com.apple.android.music.utils.C4171r0;
import com.apple.android.music.utils.C4172s;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C5258b;
import p202ja.C5107c;
import p202ja.C5115g;
import p202ja.C5141t0;
import p338q8.W2;
import p443vg.C6353h;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\nB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/apple/android/music/AppleMusicApplication;", "Landroid/app/Application;", "LX5/h;", "<init>", "()V", "Lcom/apple/android/music/commerce/events/ExplicitSettingsUpdateEvent;", "event", "", "onEventMainThread", "(Lcom/apple/android/music/commerce/events/ExplicitSettingsUpdateEvent;)V", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AppleMusicApplication extends Application implements X5.h {

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public static AppleMusicApplication f37873Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public static final UnsatisfiedLinkError f37874T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public static final p020ai.t f37875U;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public J9.a f37876H;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public boolean f37878M;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile boolean f37880b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f37881c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f37882d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Kh.o f37884f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f37886h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public AMApplicationObserver f37887j;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Hh.i f37890y;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f37879a = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f37883e = "";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p075d7.a f37885g = new p075d7.a();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final p020ai.t f37888k = p020ai.l.b(new C1263s0(this, 4));
    public final p020ai.t l = p020ai.l.b(new C1128g(this, 2));

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final Ah.a f37889x = new Ah.a();

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final d f37877L = new d();

    public static final class a {
        public static Context a() {
            Context applicationContext = c().getApplicationContext();
            kotlin.jvm.internal.l.f(applicationContext, "getApplicationContext(...)");
            return applicationContext;
        }

        public static SVErrorReporter.SVErrorReporterPtr b() {
            SVErrorReporter.SVErrorReporterPtr sVErrorReporterPtr = com.apple.android.mediaservices.utils.a.a(com.apple.android.mediaservices.utils.a.b.CRASHLYTICS_ERROR_REPORTER).f37833a;
            sVErrorReporterPtr.get().setErrorReporterCallback(new ErrorReporterCallback(FirebaseCrashlytics.getInstance()));
            return sVErrorReporterPtr;
        }

        public static AppleMusicApplication c() {
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
            if (appleMusicApplication != null) {
                return appleMusicApplication;
            }
            kotlin.jvm.internal.l.m("instance");
            throw null;
        }

        public static PlaylistDialogJNIConnectorKotlin d() {
            return (PlaylistDialogJNIConnectorKotlin) AppleMusicApplication.f37875U.getValue();
        }
    }

    @p150gi.e(c = "com.apple.android.music.AppleMusicApplication$onCreate$1", f = "AppleMusicApplication.kt", l = {BR.userName, BR.videoAssetUrl, BR.warningMessage, BR.widthPercent, 469}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f37891a;

        public b() {
            throw null;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(2, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code duplicated, block: B:27:0x004e  */
        /* JADX WARN: Code duplicated, block: B:28:0x004f A[Catch: all -> 0x0078, CancellationException -> 0x007d, TryCatch #2 {CancellationException -> 0x007d, all -> 0x0078, blocks: (B:9:0x0015, B:13:0x0021, B:37:0x006c, B:14:0x0025, B:28:0x004f, B:30:0x0059, B:31:0x005c, B:34:0x0067, B:15:0x0029, B:25:0x0046, B:16:0x002d, B:22:0x003d, B:19:0x0034), top: B:45:0x0009 }] */
        /* JADX WARN: Code duplicated, block: B:30:0x0059 A[ADDED_TO_REGION, Catch: all -> 0x0078, CancellationException -> 0x007d, REMOVE, TryCatch #2 {CancellationException -> 0x007d, all -> 0x0078, blocks: (B:9:0x0015, B:13:0x0021, B:37:0x006c, B:14:0x0025, B:28:0x004f, B:30:0x0059, B:31:0x005c, B:34:0x0067, B:15:0x0029, B:25:0x0046, B:16:0x002d, B:22:0x003d, B:19:0x0034), top: B:45:0x0009 }] */
        /* JADX WARN: Code duplicated, block: B:31:0x005c A[Catch: all -> 0x0078, CancellationException -> 0x007d, TryCatch #2 {CancellationException -> 0x007d, all -> 0x0078, blocks: (B:9:0x0015, B:13:0x0021, B:37:0x006c, B:14:0x0025, B:28:0x004f, B:30:0x0059, B:31:0x005c, B:34:0x0067, B:15:0x0029, B:25:0x0046, B:16:0x002d, B:22:0x003d, B:19:0x0034), top: B:45:0x0009 }] */
        /* JADX WARN: Code duplicated, block: B:36:0x006b  */
        /* JADX WARN: Code duplicated, block: B:37:0x006c A[Catch: all -> 0x0078, CancellationException -> 0x007d, TRY_LEAVE, TryCatch #2 {CancellationException -> 0x007d, all -> 0x0078, blocks: (B:9:0x0015, B:13:0x0021, B:37:0x006c, B:14:0x0025, B:28:0x004f, B:30:0x0059, B:31:0x005c, B:34:0x0067, B:15:0x0029, B:25:0x0046, B:16:0x002d, B:22:0x003d, B:19:0x0034), top: B:45:0x0009 }] */
        /* JADX WARN: Code restructure failed: missing block: B:38:0x0075, code lost:
        
            if (p202ja.Y.A(r7) == r0) goto L39;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r7.f37891a
                r2 = 5
                r3 = 4
                r4 = 3
                r5 = 2
                r6 = 1
                if (r1 == 0) goto L31
                if (r1 == r6) goto L2d
                if (r1 == r5) goto L29
                if (r1 == r4) goto L25
                if (r1 == r3) goto L21
                if (r1 != r2) goto L19
                p020ai.r.b(r8)     // Catch: java.lang.Throwable -> L78 java.util.concurrent.CancellationException -> L7d
                goto L7a
            L19:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L21:
                p020ai.r.b(r8)     // Catch: java.lang.Throwable -> L78 java.util.concurrent.CancellationException -> L7d
                goto L6c
            L25:
                p020ai.r.b(r8)     // Catch: java.lang.Throwable -> L78 java.util.concurrent.CancellationException -> L7d
                goto L4f
            L29:
                p020ai.r.b(r8)     // Catch: java.lang.Throwable -> L78 java.util.concurrent.CancellationException -> L7d
                goto L46
            L2d:
                p020ai.r.b(r8)     // Catch: java.lang.Throwable -> L78 java.util.concurrent.CancellationException -> L7d
                goto L3d
            L31:
                p020ai.r.b(r8)
                r7.f37891a = r6     // Catch: java.lang.Throwable -> L78 java.util.concurrent.CancellationException -> L7d
                java.lang.Object r8 = p202ja.C5141t0.b(r7)     // Catch: java.lang.Throwable -> L78 java.util.concurrent.CancellationException -> L7d
                if (r8 != r0) goto L3d
                goto L77
            L3d:
                r7.f37891a = r5     // Catch: java.lang.Throwable -> L78 java.util.concurrent.CancellationException -> L7d
                java.lang.Object r8 = p202ja.T0.o(r7)     // Catch: java.lang.Throwable -> L78 java.util.concurrent.CancellationException -> L7d
                if (r8 != r0) goto L46
                goto L77
            L46:
                r7.f37891a = r4     // Catch: java.lang.Throwable -> L78 java.util.concurrent.CancellationException -> L7d
                java.lang.Object r8 = p202ja.T0.p(r7)     // Catch: java.lang.Throwable -> L78 java.util.concurrent.CancellationException -> L7d
                if (r8 != r0) goto L4f
                goto L77
            L4f:
                r7.f37891a = r3     // Catch: java.lang.Throwable -> L78 java.util.concurrent.CancellationException -> L7d
                java.util.concurrent.atomic.AtomicReference<java.lang.Boolean> r8 = p202ja.h1.f60831f     // Catch: java.lang.Throwable -> L78 java.util.concurrent.CancellationException -> L7d
                java.lang.Object r8 = r8.get()     // Catch: java.lang.Throwable -> L78 java.util.concurrent.CancellationException -> L7d
                if (r8 == 0) goto L5c
                kotlin.Unit r8 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L78 java.util.concurrent.CancellationException -> L7d
                goto L69
            L5c:
                Qj.b0 r8 = p202ja.h1.a()     // Catch: java.lang.Throwable -> L78 java.util.concurrent.CancellationException -> L7d
                java.lang.Object r8 = com.apple.android.music.library3.Q0.v(r8, r7)     // Catch: java.lang.Throwable -> L78 java.util.concurrent.CancellationException -> L7d
                if (r8 != r0) goto L67
                goto L69
            L67:
                kotlin.Unit r8 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L78 java.util.concurrent.CancellationException -> L7d
            L69:
                if (r8 != r0) goto L6c
                goto L77
            L6c:
                p202ja.C5143u0.h()     // Catch: java.lang.Throwable -> L78 java.util.concurrent.CancellationException -> L7d
                r7.f37891a = r2     // Catch: java.lang.Throwable -> L78 java.util.concurrent.CancellationException -> L7d
                java.lang.Object r7 = p202ja.Y.A(r7)     // Catch: java.lang.Throwable -> L78 java.util.concurrent.CancellationException -> L7d
                if (r7 != r0) goto L7a
            L77:
                return r0
            L78:
                com.apple.android.music.AppleMusicApplication r7 = com.apple.android.music.AppleMusicApplication.f37873Q
            L7a:
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
            L7d:
                r7 = move-exception
                throw r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.AppleMusicApplication.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @p150gi.e(c = "com.apple.android.music.AppleMusicApplication", f = "AppleMusicApplication.kt", l = {1278}, m = "onLogout")
    public static final class c extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public AppleMusicApplication f37892a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f37893b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f37895d;

        public c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f37893b = obj;
            this.f37895d |= Integer.MIN_VALUE;
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
            return AppleMusicApplication.this.j(this);
        }
    }

    public static final class d implements p434v6.f {

        public static final class a extends Sh.b {
            @Override // p522zh.o
            public final void onError(Throwable e10) {
                kotlin.jvm.internal.l.g(e10, "e");
            }

            @Override // p522zh.o, Ve.g
            public final void onSuccess(Object obj) {
                com.apple.android.medialibrary.results.l results = (com.apple.android.medialibrary.results.l) obj;
                kotlin.jvm.internal.l.g(results, "results");
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                results.getItemCount();
                int itemCount = results.getItemCount();
                for (int i10 = 0; i10 < itemCount; i10++) {
                    CollectionItemView itemAtIndex = results.getItemAtIndex(i10);
                    if (itemAtIndex instanceof BaseContentItem) {
                        AppleMusicApplication appleMusicApplication2 = AppleMusicApplication.f37873Q;
                        BaseContentItem baseContentItem = (BaseContentItem) itemAtIndex;
                        baseContentItem.getId();
                        baseContentItem.getTitle();
                        com.apple.android.music.download.controller.a.d(a.a(), baseContentItem, false, 28);
                    }
                }
            }
        }

        public d() {
        }

        public static p522zh.m e(int i10, List list) {
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(F9.o.h(i10, ((Number) it.next()).longValue()));
            }
            MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
            if (mediaLibraryD0 != null) {
                return ((com.apple.android.medialibrary.library.a) mediaLibraryD0).D(arrayList, null).l(Wh.a.f25062c).i(p502yh.a.a());
            }
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
            return p522zh.m.e(new Throwable("AppleMusicApplication : convertQueryResultsToBaseContentItems: MediaLibrary is null"));
        }

        @Override // p434v6.f
        public final void a(com.apple.android.medialibrary.results.l svQueryResults) {
            kotlin.jvm.internal.l.g(svQueryResults, "svQueryResults");
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
            svQueryResults.getItemCount();
            p522zh.m.g(svQueryResults).l(Wh.a.f25062c).b(new a(0));
        }

        @Override // p434v6.f
        public final void b() {
            Hh.f fVarJ;
            MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
            if (mediaLibraryD0 != null) {
                p522zh.m<com.apple.android.medialibrary.results.l> mVarL0 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).l0(false);
                G4.E e10 = new G4.E(this, 3);
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                fVarJ = mVarL0.j(e10, new com.apple.android.music.common.D0().a());
            } else {
                fVarJ = null;
            }
            if (fVarJ != null) {
                AppleMusicApplication.this.f37889x.c(fVarJ);
            }
        }

        @Override // p434v6.f
        public final void c(long j10) {
            p522zh.m<com.apple.android.medialibrary.results.l> mVarE;
            M6.d dVar = new M6.d(MediaLibrary.e.EntityTypeContainer, M6.d.b.ID_TYPE_PID, j10);
            MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
            if (mediaLibraryD0 != null) {
                mVarE = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).C(dVar, null);
            } else {
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                mVarE = p522zh.m.e(new Throwable("AppleMusicApplication : redownloadContainerIfNeeded: MediaLibrary is null"));
            }
            AppleMusicApplication.this.f37889x.c(mVarE.i(p502yh.a.a()).j(new X2(this, j10), new G4.A(5)));
        }

        @Override // p434v6.f
        public final void d(List<Long> list, final MediaLibrary.e eVar, final int i10, final long j10) {
            if (list.isEmpty()) {
                return;
            }
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
            AppleMusicApplication.this.f37889x.c(e(1, list).j(new Dh.e() { // from class: com.apple.android.music.G
                @Override // Dh.e
                public final void accept(Object obj) {
                    com.apple.android.medialibrary.results.l svQueryResults = (com.apple.android.medialibrary.results.l) obj;
                    kotlin.jvm.internal.l.g(svQueryResults, "svQueryResults");
                    int itemCount = svQueryResults.getItemCount();
                    AppleMusicApplication appleMusicApplication2 = AppleMusicApplication.f37873Q;
                    ArrayList arrayList = new ArrayList();
                    for (int i11 = 0; i11 < itemCount; i11++) {
                        CollectionItemView itemAtIndex = svQueryResults.getItemAtIndex(i11);
                        AppleMusicApplication appleMusicApplication3 = AppleMusicApplication.f37873Q;
                        itemAtIndex.getTitle();
                        arrayList.add(itemAtIndex);
                        BaseContentItem baseContentItem = (BaseContentItem) itemAtIndex;
                        MediaLibrary.e eVar2 = eVar;
                        if (F9.o.r(baseContentItem.getContentType())) {
                            new RemoveOfflineAvailableMLAction(baseContentItem, false, true, false, eVar2, i10, j10).d();
                        }
                    }
                }
            }, new com.apple.android.music.common.D0().a()));
        }
    }

    static {
        try {
            System.setProperty("org.bytedeco.javacpp.maxphysicalbytes", "0");
            System.setProperty("org.bytedeco.javacpp.maxbytes", "0");
            System.loadLibrary("c++_shared");
            System.loadLibrary("xml2");
            System.loadLibrary("icudata_sv_apple");
            System.loadLibrary("icuuc_sv_apple");
            System.loadLibrary("icui18n_sv_apple");
            System.loadLibrary("BlocksRuntime");
            System.loadLibrary("dispatch");
            System.loadLibrary("CoreFoundation");
            System.loadLibrary("mediaplatform");
            System.loadLibrary("CoreADI");
            System.loadLibrary("CoreFP");
            System.loadLibrary("CoreLSKD");
            System.loadLibrary("daapkit");
            System.loadLibrary("medialibrarycore");
            System.loadLibrary("androidappmusic");
        } catch (Exception e10) {
            Log.getStackTraceString(e10);
            throw e10;
        } catch (UnsatisfiedLinkError e11) {
            Log.getStackTraceString(e11);
            f37874T = e11;
        }
        f37875U = p020ai.l.b(new C1879h(1));
    }

    public AppleMusicApplication() {
        f37873Q = this;
    }

    /* JADX WARN: Code duplicated, block: B:58:0x0166  */
    /* JADX WARN: Code duplicated, block: B:62:0x0195  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final Object b(AppleMusicApplication appleMusicApplication, P9.a aVar, Continuation continuation) {
        D d10;
        AppleMusicApplication appleMusicApplication2;
        boolean z10;
        boolean z11;
        int i10;
        int i11;
        boolean zBooleanValue;
        Object objE;
        boolean z12;
        boolean z13;
        boolean z14;
        int i12;
        boolean zBooleanValue2;
        Object objE2;
        boolean z15;
        boolean z16;
        int i13;
        int i14 = 2;
        if (continuation instanceof D) {
            d10 = (D) continuation;
            int i15 = d10.f37942j;
            if ((i15 & Integer.MIN_VALUE) != 0) {
                d10.f37942j = i15 - Integer.MIN_VALUE;
            } else {
                d10 = new D(appleMusicApplication, continuation);
            }
        } else {
            d10 = new D(appleMusicApplication, continuation);
        }
        Object objE3 = d10.f37940g;
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        int i16 = d10.f37942j;
        int i17 = 1;
        if (i16 == 0) {
            p020ai.r.b(objE3);
            boolean zIsLoggedIn = D1.v.e().a().isLoggedIn();
            boolean z17 = aVar.f15328b instanceof P9.i;
            Qb.a.f15781a.getClass();
            boolean zH = Qb.a.h();
            p202ja.Y y10 = p202ja.Y.f60604a;
            d10.f37934a = appleMusicApplication;
            d10.f37935b = 0;
            d10.f37936c = zIsLoggedIn;
            d10.f37937d = zH;
            d10.f37942j = 1;
            y10.getClass();
            Object objE4 = p202ja.Y.j().e(p202ja.Y.f60611h, Boolean.FALSE, d10);
            if (objE4 != aVar2) {
                appleMusicApplication2 = appleMusicApplication;
                z10 = zH;
                z11 = zIsLoggedIn;
                objE3 = objE4;
                i10 = 0;
            }
            return aVar2;
        }
        if (i16 == 1) {
            z10 = d10.f37937d;
            z11 = d10.f37936c;
            i10 = d10.f37935b;
            appleMusicApplication2 = d10.f37934a;
            p020ai.r.b(objE3);
        } else {
            if (i16 == 2) {
                z10 = d10.f37937d;
                z11 = d10.f37936c;
                i11 = d10.f37935b;
                p020ai.r.b(objE3);
                zBooleanValue = ((Boolean) objE3).booleanValue();
                p202ja.T0 t9 = p202ja.T0.f60558a;
                d10.f37935b = i11;
                d10.f37936c = z11;
                d10.f37937d = z10;
                d10.f37938e = zBooleanValue;
                d10.f37942j = 3;
                objE = p202ja.T0.e().e(p202ja.T0.l, Boolean.FALSE, d10);
                if (objE != aVar2) {
                    int i18 = i11;
                    z12 = z10;
                    z13 = z11;
                    z14 = zBooleanValue;
                    objE3 = objE;
                    i12 = i18;
                    zBooleanValue2 = ((Boolean) objE3).booleanValue();
                    C5107c c5107c = C5107c.f60731a;
                    d10.f37935b = i12;
                    d10.f37936c = z13;
                    d10.f37937d = z12;
                    d10.f37938e = z14;
                    d10.f37939f = zBooleanValue2;
                    d10.f37942j = 4;
                    c5107c.getClass();
                    objE2 = C5107c.f().e(C5107c.f60741f, new Integer(0), d10);
                    if (objE2 != aVar2) {
                        z15 = z13;
                        z16 = zBooleanValue2;
                        objE3 = objE2;
                        i13 = i12;
                    }
                }
                return aVar2;
            }
            if (i16 == 3) {
                boolean z18 = d10.f37938e;
                boolean z19 = d10.f37937d;
                boolean z20 = d10.f37936c;
                i12 = d10.f37935b;
                p020ai.r.b(objE3);
                z14 = z18;
                z13 = z20;
                z12 = z19;
                zBooleanValue2 = ((Boolean) objE3).booleanValue();
                C5107c c5107c2 = C5107c.f60731a;
                d10.f37935b = i12;
                d10.f37936c = z13;
                d10.f37937d = z12;
                d10.f37938e = z14;
                d10.f37939f = zBooleanValue2;
                d10.f37942j = 4;
                c5107c2.getClass();
                objE2 = C5107c.f().e(C5107c.f60741f, new Integer(0), d10);
                if (objE2 != aVar2) {
                    z15 = z13;
                    z16 = zBooleanValue2;
                    objE3 = objE2;
                    i13 = i12;
                }
                return aVar2;
            }
            if (i16 != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z16 = d10.f37939f;
            z14 = d10.f37938e;
            z12 = d10.f37937d;
            z15 = d10.f37936c;
            i13 = d10.f37935b;
            p020ai.r.b(objE3);
        }
        int iIntValue = ((Number) objE3).intValue();
        if (i13 == 0 && z12 && z15 && !z14 && !z16 && iIntValue == 3) {
            Xa.h.a aVar3 = Xa.h.f26124a;
            Xa.h.a.c();
        }
        return Unit.f62964a;
        boolean z21 = !((Boolean) objE3).booleanValue() || com.apple.android.medialibrary.library.a.d0() == null;
        if (z10 && z21 && z11) {
            appleMusicApplication2.g();
            if (p202ja.T0.i()) {
                C5141t0 c5141t0 = C5141t0.f60939a;
                if (!((Boolean) C5141t0.a().d(C5141t0.f60941c, Boolean.FALSE)).booleanValue()) {
                    PushNotificationsHandler.deleteNotificationChannelById(PushNotificationsService.NOTIFICATIONS_CHANNEL_SOCIAL);
                    appleMusicApplication2.f37889x.c(PushNotificationsHandler.getNotificationSettingsFromServer().j(new C1364v(i14), new com.apple.android.music.common.D0().a()));
                }
            }
            Xa.h.a aVar4 = Xa.h.f26124a;
            Xa.h.a.c();
        } else {
            if (!z10) {
                p202ja.Y.x(false);
            }
            i17 = i10;
        }
        Qb.a.f15781a.getClass();
        if (Qb.a.j()) {
            p202ja.a1.l(null);
        }
        if (appleMusicApplication2.f37882d != z10) {
            if (z11) {
                PushNotificationsHandler.forceInappNotificationsSyncJob();
            }
            appleMusicApplication2.f37882d = z10;
        }
        p202ja.T0 t10 = p202ja.T0.f60558a;
        d10.f37934a = null;
        d10.f37935b = i17;
        d10.f37936c = z11;
        d10.f37937d = z10;
        d10.f37942j = 2;
        objE3 = p202ja.T0.e().e(p202ja.T0.f60564g, Boolean.FALSE, d10);
        if (objE3 != aVar2) {
            i11 = i17;
            zBooleanValue = ((Boolean) objE3).booleanValue();
            p202ja.T0 t11 = p202ja.T0.f60558a;
            d10.f37935b = i11;
            d10.f37936c = z11;
            d10.f37937d = z10;
            d10.f37938e = zBooleanValue;
            d10.f37942j = 3;
            objE = p202ja.T0.e().e(p202ja.T0.l, Boolean.FALSE, d10);
            if (objE != aVar2) {
                int i19 = i11;
                z12 = z10;
                z13 = z11;
                z14 = zBooleanValue;
                objE3 = objE;
                i12 = i19;
                zBooleanValue2 = ((Boolean) objE3).booleanValue();
                C5107c c5107c3 = C5107c.f60731a;
                d10.f37935b = i12;
                d10.f37936c = z13;
                d10.f37937d = z12;
                d10.f37938e = z14;
                d10.f37939f = zBooleanValue2;
                d10.f37942j = 4;
                c5107c3.getClass();
                objE2 = C5107c.f().e(C5107c.f60741f, new Integer(0), d10);
                if (objE2 != aVar2) {
                    z15 = z13;
                    z16 = zBooleanValue2;
                    objE3 = objE2;
                    i13 = i12;
                    int iIntValue2 = ((Number) objE3).intValue();
                    if (i13 == 0) {
                        Xa.h.a aVar5 = Xa.h.f26124a;
                        Xa.h.a.c();
                    }
                    return Unit.f62964a;
                }
            }
        }
        return aVar2;
    }

    public static boolean f() {
        return f37874T != null || h();
    }

    public static boolean h() {
        return C6353h.h() || new File("/system/bin/su").exists();
    }

    @Override // X5.h
    public final X5.n a() {
        X5.g.a aVar = new X5.g.a(a.a());
        aVar.f25805c = p020ai.l.b(new N5.U(3));
        X5.b.a aVar2 = new X5.b.a();
        aVar2.f25794a.add(com.apple.android.music.common.coil.e.f41379a);
        aVar.f25806d = aVar2.c();
        return aVar.a();
    }

    public final void c(String str) throws IOException {
        InputStream inputStreamOpen = getAssets().open("Certificates.pem");
        kotlin.jvm.internal.l.f(inputStreamOpen, "open(...)");
        FileOutputStream fileOutputStream = new FileOutputStream(C1334e.a(str, File.separator, "Certificates.pem"));
        byte[] bArr = new byte[1024];
        while (true) {
            int i10 = inputStreamOpen.read(bArr);
            if (i10 <= 0) {
                fileOutputStream.flush();
                fileOutputStream.close();
                inputStreamOpen.close();
                return;
            }
            fileOutputStream.write(bArr, 0, i10);
        }
    }

    public final void d() {
        Hh.i iVar = this.f37890y;
        if (iVar == null || iVar.e()) {
            return;
        }
        Hh.i iVar2 = this.f37890y;
        kotlin.jvm.internal.l.d(iVar2);
        Eh.b.a(iVar2);
        this.f37890y = null;
    }

    public final p202ja.E0 e() {
        return (p202ja.E0) this.f37888k.getValue();
    }

    public final void g() {
        Ah.a aVar = this.f37889x;
        try {
            if (com.apple.android.medialibrary.library.a.d0() == null) {
                this.f37886h = i();
                boolean zO = p202ja.Y.o();
                if (C5107c.g()) {
                    com.apple.android.medialibrary.library.a.Z(a.a(), new com.apple.android.music.download.b(), this.f37886h, a.b(), zO, a.c().f37877L, new X0(), new V0(), new U0(), new W0(), a.d());
                } else {
                    Context contextA = a.a();
                    com.apple.android.music.download.b bVar = new com.apple.android.music.download.b();
                    boolean z10 = this.f37886h;
                    d dVar = a.c().f37877L;
                    X0 x10 = new X0();
                    V0 v9 = new V0();
                    U0 u9 = new U0();
                    W0 w10 = new W0();
                    PlaylistDialogJNIConnectorKotlin playlistDialogJNIConnectorKotlinD = a.d();
                    synchronized (com.apple.android.medialibrary.library.a.class) {
                        com.apple.android.medialibrary.library.a.Z(contextA, bVar, z10, null, zO, dVar, x10, v9, u9, w10, playlistDialogJNIConnectorKotlinD);
                    }
                }
                if (this.f37884f == null) {
                    this.f37884f = F9.o.l(new H(this), null);
                }
                Kh.o oVar = this.f37884f;
                if (oVar == null) {
                    kotlin.jvm.internal.l.m("libraryLoadObservable");
                    throw null;
                }
                aVar.c(oVar.j(new Hd.w(5), new com.apple.android.music.common.D0().a()));
                MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                if (mediaLibraryD0 == null) {
                    return;
                }
                aVar.c(((com.apple.android.medialibrary.library.a) mediaLibraryD0).c0(a.a()).j(new H4.b(), new C3.c0()));
            }
        } catch (A6.b e10) {
            W6.a aVar2 = R6.b.f16945b;
            if (aVar2 == null) {
                return;
            }
            aVar2.a(6, "AppleMusicApplication", "Error instantiating media library", e10, false);
        }
    }

    public final boolean i() {
        long longVersionCode;
        C5107c.f60731a.getClass();
        long jLongValue = ((Number) C5107c.f().d(C5107c.f60747i, 0L)).longValue();
        try {
            longVersionCode = getPackageManager().getPackageInfo(getPackageName(), 0).getLongVersionCode();
        } catch (PackageManager.NameNotFoundException e10) {
            R6.b.f("AppleMusicApplication", " needsDownloadMigration getPackageInfo error: " + e10, false);
            e10.toString();
            longVersionCode = 0L;
        }
        boolean zH = p202ja.J.h();
        R6.b.f("AppleMusicApplication", "needsDownloadsMigration(): " + zH + ", versions:" + jLongValue + " -> " + longVersionCode, false);
        return zH || (jLongValue > 0 && longVersionCode > jLongValue);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object j(Continuation<? super Unit> continuation) throws Throwable {
        c cVar;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i10 = cVar.f37895d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cVar.f37895d = i10 - Integer.MIN_VALUE;
            } else {
                cVar = new c(continuation);
            }
        } else {
            cVar = new c(continuation);
        }
        Object obj = cVar.f37893b;
        Object obj2 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = cVar.f37895d;
        if (i11 == 0) {
            p020ai.r.b(obj);
            PlayerActivity.f41235p1 = PlayerActivity.m.HIDE_PLAYER;
            com.apple.android.music.metrics.b bVar = com.apple.android.music.metrics.b.INSTANCE;
            N8.j jVarC = N8.j.c();
            jVarC.getClass();
            if (!N8.m.f13294h && !N8.m.f13293g) {
                N8.j.f13274n = true;
                jVarC.f13277a.submit(jVarC.f13282f);
            }
            N8.j jVarC2 = N8.j.c();
            jVarC2.getClass();
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            jVarC2.f13277a.schedule(jVarC2.f13283g, 1000L, timeUnit);
            U9.d dVar = new U9.d(a.a());
            if (dVar.f22235c != null) {
                dVar.f22233a.deleteDatabase("bookkeeper.db");
                dVar.f22235c = null;
            }
            MediaPlaybackPreferences.getInstance().clear();
            C5107c c5107c = C5107c.f60731a;
            cVar.f37892a = this;
            cVar.f37895d = 1;
            c5107c.getClass();
            Xj.c cVar2 = Nj.Y.f13596a;
            Object objF = C1699g.f(Xj.b.f26480b, new C5115g(2, null), cVar);
            if (objF != obj2) {
                objF = Unit.f62964a;
            }
            if (objF == obj2) {
                return obj2;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = cVar.f37892a;
            p020ai.r.b(obj);
        }
        SharedPreferences.Editor editorClear = O8.a.C0148a.a(a.a()).edit().clear();
        if (editorClear != null) {
            editorClear.apply();
        }
        this.getClass();
        N5.Z zE = N5.Z.e();
        if (zE == null) {
            throw new IllegalStateException("WorkManager is not initialized properly.  The most likely cause is that you disabled WorkManagerInitializer in your manifest but forgot to call WorkManager#initialize in your Application#onCreate or a ContentProvider.");
        }
        zE.c(PushNotificationsHandler.TAG_INAPP_NOTIF_PERIODIC_WORK_REQUEST);
        zE.c(PushNotificationsHandler.TAG_RESTORE_WORK);
        zE.c("single_sync_work");
        try {
            InappNotificationsDB.getInstance(a.a()).deleteAllNotifications();
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        N5.Z zF = N5.Z.f(a.a());
        kotlin.jvm.internal.l.f(zF, "getInstance(...)");
        zF.c("ArtworkRepairWorker");
        StoreExtensionsKt.removeCookieByName(D1.v.e().e(), "itfe");
        Intent intent = new Intent(a.a(), (Class<?>) MediaPlaybackService.class);
        intent.setAction("com.apple.android.music.playback.service.ACTION_LOGOUT");
        this.startService(intent);
        SleepTimer.INSTANCE.getInstance(this).cleanup();
        Objects.toString(com.apple.android.medialibrary.library.a.d0());
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        if (mediaLibraryD0 == null || ((com.apple.android.medialibrary.library.a) mediaLibraryD0).f37779h == MediaLibrary.MediaLibraryState.IDLE) {
            Thread.currentThread().getName();
            p248lh.b bVarB = p248lh.b.b();
            synchronized (bVarB.f64486c) {
                bVarB.f64486c.clear();
            }
            new Thread(new RunnableC4082t()).start();
        } else {
            com.apple.android.medialibrary.library.a.Y(a.a()).j(new I6.P(), Fh.a.f4432e);
        }
        return Unit.f62964a;
    }

    public final void k() {
        p201j9.a.C0720a.a();
        if (!C5107c.g()) {
            FirebaseCrashlytics.getInstance().setCrashlyticsCollectionEnabled(false);
            return;
        }
        FirebaseCrashlytics.getInstance().setCrashlyticsCollectionEnabled(true);
        AndroidMediaServices.SVMediaServices.init();
        if (R6.b.f16945b != null) {
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(Oc.c.h().d());
        sb2.append(" Android ");
        sb2.append(Build.VERSION.RELEASE);
        try {
            PackageInfo packageInfo = getPackageManager().getPackageInfo(getPackageName(), 0);
            sb2.append(" - Apple Music Version " + packageInfo.versionName + " / " + packageInfo.getLongVersionCode());
        } catch (PackageManager.NameNotFoundException e10) {
            e10.printStackTrace();
        }
        String string = sb2.toString();
        if (R6.b.f16945b == null) {
            R6.b.f16945b = new W6.a();
        }
        R6.b.f16946c = string;
        R6.b.f16947d = C5107c.h();
        S6.a aVar = new S6.a(a.a());
        W6.a aVar2 = R6.b.f16945b;
        if (aVar2 != null) {
            Oh.f fVar = Wh.a.f25062c;
            ((Xh.a) aVar2.f24791a).l(fVar).i(fVar).d(aVar);
        }
        R6.b.g();
        R6.b.f("AppleMusicApplication", "onCreate: AMLog initialization", false);
    }

    public final void l(MediaLibrary.g updateLibraryReason, Dh.e<SVMediaError> eVar, final Dh.e<Throwable> eVar2) {
        kotlin.jvm.internal.l.g(updateLibraryReason, "updateLibraryReason");
        updateLibraryReason.toString();
        if (((p262mb.b) Oc.c.h().f()).h(a.a())) {
            MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
            if (mediaLibraryD0 == null) {
                g();
                return;
            }
            MediaLibrary.MediaLibraryState mediaLibraryState = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).f37779h;
            Objects.toString(mediaLibraryState);
            if (mediaLibraryState == MediaLibrary.MediaLibraryState.IDLE) {
                g();
                return;
            }
            MediaLibrary mediaLibraryD1 = com.apple.android.medialibrary.library.a.d0();
            Objects.toString(mediaLibraryD1 != null ? ((com.apple.android.medialibrary.library.a) mediaLibraryD1).f37779h : null);
            if (this.f37880b) {
                return;
            }
            MediaLibrary mediaLibraryD2 = com.apple.android.medialibrary.library.a.d0();
            if ((mediaLibraryD2 != null ? ((com.apple.android.medialibrary.library.a) mediaLibraryD2).f37779h : null) != MediaLibrary.MediaLibraryState.INITIAL_IMPORT_IN_PROGRESS) {
                MediaLibrary mediaLibraryD3 = com.apple.android.medialibrary.library.a.d0();
                if ((mediaLibraryD3 != null ? ((com.apple.android.medialibrary.library.a) mediaLibraryD3).f37779h : null) == MediaLibrary.MediaLibraryState.IMPORT_IN_PROGRESS) {
                    return;
                }
                Dh.e f10 = eVar == null ? new I3.F(this, 4) : new p009a7.a(this, 1, eVar);
                Dh.e n10 = eVar2 == null ? new J4.N0(this, 5) : new Dh.e() { // from class: com.apple.android.music.r
                    @Override // Dh.e
                    public final void accept(Object obj) throws Throwable {
                        AppleMusicApplication appleMusicApplication = this.f47981a;
                        Dh.e eVar3 = eVar2;
                        Throwable th2 = (Throwable) obj;
                        AppleMusicApplication appleMusicApplication2 = AppleMusicApplication.f37873Q;
                        kotlin.jvm.internal.l.d(th2);
                        th2.getMessage();
                        appleMusicApplication.f37880b = false;
                        eVar3.accept(th2);
                        appleMusicApplication.d();
                    }
                };
                this.f37880b = true;
                updateLibraryReason.toString();
                Kh.o oVar = this.f37884f;
                if (oVar != null) {
                    this.f37890y = oVar.g(new J4.Z(updateLibraryReason, 3), com.google.android.exoplayer2.util.Log.LOG_LEVEL_OFF).i(p502yh.a.a()).j(f10, n10);
                } else {
                    kotlin.jvm.internal.l.m("libraryLoadObservable");
                    throw null;
                }
            }
        }
    }

    @Override // android.app.Application, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        kotlin.jvm.internal.l.g(newConfig, "newConfig");
        newConfig.toString();
        super.onConfigurationChanged(newConfig);
    }

    @Override // android.app.Application
    public final void onCreate() throws Exception {
        p075d7.a.EnumC0660a enumC0660a;
        androidx.lifecycle.N n10;
        super.onCreate();
        UnsatisfiedLinkError unsatisfiedLinkError = f37874T;
        if (unsatisfiedLinkError != null) {
            StringBuilder sb2 = new StringBuilder(A.b.e("unsatisfiedLinkError: ", unsatisfiedLinkError.getMessage()));
            String str = getApplicationInfo().nativeLibraryDir;
            sb2.append("\n");
            sb2.append("nativeLibraryDir: " + str);
            String[] list = new File(str).list();
            if (list != null) {
                C5258b c5258bS = D1.c.s(list);
                while (c5258bS.hasNext()) {
                    String str2 = (String) c5258bS.next();
                    sb2.append("\n");
                    sb2.append(str2);
                }
            }
            FirebaseCrashlytics.getInstance().setCrashlyticsCollectionEnabled(true);
            p080dc.c.b("AppleMusicApplication - Could not load library " + ((Object) sb2));
        }
        p202ja.U.a();
        C2925x c2925xG = E.a.g(androidx.lifecycle.N.f31455h);
        Xj.c cVar = Nj.Y.f13596a;
        C1699g.c(c2925xG, Xj.b.f26480b, null, new b(2, null), 2);
        p075d7.a aVar = this.f37885g;
        Context contextA = a.a();
        aVar.getClass();
        Objects.toString(aVar.f56663a);
        synchronized (kotlin.jvm.internal.G.f62970a.b(p075d7.a.class)) {
            try {
                int i10 = d7.a.b.f56665a[aVar.f56663a.ordinal()];
                if (i10 == 1) {
                    throw new RuntimeException("Second call to init! Modules are already initializing.");
                }
                if (i10 == 2) {
                    throw new RuntimeException("Second call to init! Modules are already initialized.");
                }
                if (i10 != 3) {
                    if (i10 == 4) {
                        throw new RuntimeException("Can not start Init because Shutdown is still in progress.");
                    }
                    throw new p020ai.n();
                }
                aVar.f56663a = p075d7.a.EnumC0660a.Initializing;
                Unit unit = Unit.f62964a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (p075d7.b<? extends Object> bVar : aVar.f56664b) {
                bVar.getClass();
                Object objA = bVar.a(contextA, linkedHashMap);
                if (objA != null) {
                    linkedHashMap.put(objA.getClass().getSimpleName(), objA);
                }
                Objects.toString(objA);
                Unit unit2 = Unit.f62964a;
            }
            synchronized (kotlin.jvm.internal.G.f62970a.b(p075d7.a.class)) {
                enumC0660a = p075d7.a.EnumC0660a.Initialized;
                aVar.f56663a = enumC0660a;
                Unit unit3 = Unit.f62964a;
            }
            Objects.toString(enumC0660a);
            N8.j.f13269h = new Hd.b(5);
            Qb.a.f15781a.getClass();
            p202ja.a1.f60659a.getClass();
            if (p202ja.a1.f60658I.compareAndSet(false, true)) {
                Xj.c cVar2 = Nj.Y.f13596a;
                C1699g.c(Nj.H.a(Xj.b.f26480b.plus(Gj.p.c())), null, null, new p202ja.d1(2, null), 3);
                p202ja.a1 a1Var = p202ja.a1.f60659a;
            }
            Context contextA2 = a.a();
            androidx.lifecycle.N n11 = androidx.lifecycle.N.f31455h;
            AMApplicationObserver aMApplicationObserver = new AMApplicationObserver(contextA2, n11);
            this.f37887j = aMApplicationObserver;
            n11.f31461f.a(aMApplicationObserver);
            AMApplicationObserver aMApplicationObserver2 = this.f37887j;
            kotlin.jvm.internal.l.d(aMApplicationObserver2);
            registerActivityLifecycleCallbacks(aMApplicationObserver2);
            a.a().registerReceiver(this.f37887j, new IntentFilter("android.intent.action.LOCALE_CHANGED"));
            androidx.databinding.g.f30585b = new W2();
            p248lh.b.b().j(1, this, false);
            PlayerActivity.f41235p1 = PlayerActivity.m.HIDE_PLAYER;
            if (p037bd.k.f35883g) {
                throw new IllegalArgumentException("You cannot set the tag id more than once or change the tag id after the first request has been made");
            }
            p037bd.k.f35884h = R.id.glide_tag;
            AtomicReference<Ic.f> atomicReference = p179i7.e.f59690a;
            p179i7.e.f59694e = new p015ad.h().c();
            C5107c.f60731a.getClass();
            p179i7.e.f59690a.set(new p081dd.d(Integer.valueOf(((Number) C5107c.f().d(C5107c.f60724T, 0)).intValue())));
            p179i7.e.f59696g = new int[15];
            for (int i11 = 0; i11 < 15; i11++) {
                p179i7.e.f59696g[i11] = (i11 * 50) + 100;
            }
            a.a().getResources().getDimensionPixelSize(R.dimen.small_list_image_height);
            p179i7.f.INSTANCE.n();
            p179i7.j.INSTANCE.t();
            Carousel.setDefaultGlobalSnapHelperFactory(new C4194y());
            p260m9.b bVar2 = new p260m9.b();
            MediaApiRepositoryHolder.INSTANCE.init(bVar2, new p080dc.c(), new p260m9.a(), new B9.h(bVar2));
            androidx.lifecycle.N n12 = androidx.lifecycle.N.f31455h;
            C2925x c2925xG2 = E.a.g(n12);
            Xj.c cVar3 = Nj.Y.f13596a;
            Xj.b bVar3 = Xj.b.f26480b;
            C1699g.c(c2925xG2, bVar3, null, new C4188v(bVar2, null), 2);
            k();
            if (i()) {
                M5.u.a aVar2 = new M5.u.a(AudioAnalysisSanitizerWorker.class);
                aVar2.f12245c.add("AudioAnalysisSanitizer");
                M5.u uVarA = aVar2.a();
                N5.Z zF = N5.Z.f(a.a());
                kotlin.jvm.internal.l.f(zF, "getInstance(...)");
                zF.a("AudioAnalysisSanitizer", M5.j.REPLACE, uVarA);
            } else {
                M5.s sVar = M5.s.NOT_REQUIRED;
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                M5.s networkType = M5.s.UNMETERED;
                kotlin.jvm.internal.l.g(networkType, "networkType");
                androidx.work.impl.utils.h hVar = new androidx.work.impl.utils.h(null);
                M5.B.a aVar3 = new M5.B.a(AudioAnalysisSanitizerWorker.class, 3L, TimeUnit.DAYS);
                aVar3.f12244b.f22178j = new C1645e(hVar, networkType, false, false, false, false, -1L, -1L, p042bi.v.R0(linkedHashSet));
                aVar3.f12245c.add("AudioAnalysisSanitizer");
                M5.B bA = aVar3.a();
                N5.Z zF2 = N5.Z.f(a.a());
                kotlin.jvm.internal.l.f(zF2, "getInstance(...)");
                zF2.d("AudioAnalysisSanitizer", EnumC1649i.KEEP, bA);
            }
            M5.s sVar2 = M5.s.NOT_REQUIRED;
            LinkedHashSet linkedHashSet2 = new LinkedHashSet();
            M5.s networkType2 = M5.s.UNMETERED;
            kotlin.jvm.internal.l.g(networkType2, "networkType");
            androidx.work.impl.utils.h hVar2 = new androidx.work.impl.utils.h(null);
            M5.B.a aVar4 = new M5.B.a(AudioAnalysisRefreshWorker.class, 15, TimeUnit.DAYS);
            aVar4.f12244b.f22178j = new C1645e(hVar2, networkType2, true, false, false, false, -1L, -1L, p042bi.v.R0(linkedHashSet2));
            aVar4.f12245c.add("AudioAnalysisRefresh");
            M5.B bA2 = aVar4.a();
            N5.Z zF3 = N5.Z.f(a.a());
            kotlin.jvm.internal.l.f(zF3, "getInstance(...)");
            zF3.d("AudioAnalysisRefresh", EnumC1649i.KEEP, bA2);
            AMApplicationObserver aMApplicationObserver3 = this.f37887j;
            if (aMApplicationObserver3 != null && (n10 = aMApplicationObserver3.f37859b) != null) {
                EmojiProvider.Companion.init$default(EmojiProvider.INSTANCE, a.a(), n10, null, 4, null);
            }
            p202ja.Y.f60604a.getClass();
            if (!((Boolean) p202ja.Y.j().d(p202ja.Y.f60620r, Boolean.FALSE)).booleanValue()) {
                C4172s c4172sA = C4172s.f51405c.a();
                C4172s.a auditSource = C4172s.a.ON_CREATE_APP;
                kotlin.jvm.internal.l.g(auditSource, "auditSource");
                c4172sA.f(auditSource, -1L, true);
            }
            C1699g.c(E.a.g(n12), bVar3, null, new C4196z(2, null), 2);
            if (C4153i.w(a.a()) && !this.f37878M) {
                registerActivityLifecycleCallbacks(new C4190w(this));
            }
            C4153i.w(a.a());
            if (C4153i.w(a.a())) {
                com.apple.android.music.utils.H.a("AppleMusicApplication", bVar3, new E(2, null));
            }
            C1699g.c(E.a.g(n12), null, null, new A(this, null), 3);
            if (D1.v.e().a().isLoggedIn()) {
                Qb.a.f15781a.getClass();
                if (Qb.a.h()) {
                    g();
                }
                PushNotificationsHandler.sendRegistrationToServer(a.c());
            }
            C1699g.c(Nj.H.b(), null, null, new C4192x(this, null), 3);
            try {
                c(getFilesDir().getAbsolutePath());
            } catch (IOException e10) {
                e10.printStackTrace();
            }
            C1699g.c(E.a.g(androidx.lifecycle.N.f31455h), null, null, new C(2, null), 3);
        } catch (Exception e11) {
            synchronized (kotlin.jvm.internal.G.f62970a.b(p075d7.a.class)) {
                aVar.f56663a = p075d7.a.EnumC0660a.Uninitialized;
                Unit unit4 = Unit.f62964a;
                throw e11;
            }
        }
    }

    public final void onEventMainThread(ExplicitSettingsUpdateEvent event) {
        kotlin.jvm.internal.l.g(event, "event");
        boolean z10 = event.f40040a;
        p202ja.L0.g(z10);
        C4153i.A(a.a(), z10);
    }

    @Override // android.app.Application, android.content.ComponentCallbacks2
    public final void onTrimMemory(int i10) {
        super.onTrimMemory(i10);
        Pair<Long, Long> pairA = C4171r0.a("TrimMemory");
        if (i10 != 20 && i10 != 40) {
            new StringBuilder("LEVEL_").append(i10);
        }
        Object obj = pairA.first;
        Object obj2 = pairA.second;
        Objects.toString(obj);
        Objects.toString(obj2);
    }
}
