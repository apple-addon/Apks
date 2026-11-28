package com.apple.android.music;

import ad.C8488h;
import ai.C8535l;
import ai.C8537n;
import ai.C8541r;
import ai.C8543t;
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
import androidx.databinding.C8878g;
import androidx.lifecycle.C9144N;
import androidx.lifecycle.C9190x;
import androidx.work.impl.utils.C9564h;
import bd.AbstractC9952k;
import bi.C10083v;
import com.airbnb.epoxy.Carousel;
import com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.PlaylistDialogJNIConnectorKotlin;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.mediaservices.javanative.callback.ErrorReporterCallback;
import com.apple.android.mediaservices.javanative.common.AndroidMediaServices;
import com.apple.android.mediaservices.javanative.utils.SVErrorReporter;
import com.apple.android.mediaservices.utils.C10529a;
import com.apple.android.music.commerce.events.ExplicitSettingsUpdateEvent;
import com.apple.android.music.common.C11497D0;
import com.apple.android.music.common.activity.PlayerActivity;
import com.apple.android.music.common.audioanalysis.AudioAnalysisRefreshWorker;
import com.apple.android.music.common.audioanalysis.AudioAnalysisSanitizerWorker;
import com.apple.android.music.common.coil.C11827e;
import com.apple.android.music.data.emoji.EmojiProvider;
import com.apple.android.music.download.C12349b;
import com.apple.android.music.download.controller.C12357a;
import com.apple.android.music.library3.C12947Q0;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.medialibrary.actions.RemoveOfflineAvailableMLAction;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.notifications.InappNotificationsDB;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.playback.SleepTimer;
import com.apple.android.music.playback.preferences.MediaPlaybackPreferences;
import com.apple.android.music.player.MediaPlaybackService;
import com.apple.android.music.pushnotifications.PushNotificationsHandler;
import com.apple.android.music.pushnotifications.controllers.PushNotificationsService;
import com.apple.android.music.storeapi.stores.StoreExtensionsKt;
import com.apple.android.music.utils.C15497H;
import com.apple.android.music.utils.C15564i;
import com.apple.android.music.utils.C15584r0;
import com.apple.android.music.utils.C15585s;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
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
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19971b;
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p006A6.C0076b;
import p017Ah.C0135a;
import p031B9.C0277h;
import p047C3.C0517c0;
import p067D1.C0748c;
import p067D1.C0767v;
import p083Dh.InterfaceC0873e;
import p087E.C0911a;
import p1000zh.AbstractC25927m;
import p105Eh.EnumC1101b;
import p116F7.C1324g;
import p118F9.C1369o;
import p126Fh.C1434a;
import p134G4.C1505A;
import p134G4.C1509E;
import p149Gj.C1725p;
import p155H4.C1894b;
import p163Hd.C1939b;
import p163Hd.C1960w;
import p167Hh.C1973f;
import p167Hh.C1976i;
import p170I.C2147s0;
import p174I3.C2186F;
import p177I6.C2282P;
import p183Ic.InterfaceC2361f;
import p195J3.C2495e;
import p195J3.C2529v;
import p196J4.C2605N0;
import p196J4.C2656X2;
import p196J4.C2663Z;
import p201J9.InterfaceC2854a;
import p230Kh.C3334o;
import p258M5.C3614B;
import p258M5.C3626e;
import p258M5.C3642u;
import p258M5.EnumC3630i;
import p258M5.EnumC3631j;
import p258M5.EnumC3640s;
import p259M6.C3651d;
import p279N5.C3865U;
import p279N5.C3870Z;
import p282N8.C3938j;
import p282N8.C3941m;
import p292Nj.C4054H;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p302O8.C4407a;
import p306Oc.C4446c;
import p311Oh.C4509f;
import p324P9.C4589a;
import p324P9.C4597i;
import p347Qb.C4777a;
import p363R6.C5033b;
import p368Rb.C5062h;
import p384S6.C5750a;
import p394Sh.AbstractC6206b;
import p428U9.C6675d;
import p464W6.C7418a;
import p475Wh.C7482a;
import p483X5.C7663b;
import p483X5.C7675n;
import p483X5.InterfaceC7668g;
import p483X5.InterfaceC7669h;
import p487Xa.C7759h;
import p494Xh.C7845a;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p546a7.C8428a;
import p598d7.C18063a;
import p598d7.InterfaceC18064b;
import p603dc.C18088c;
import p604dd.C18096d;
import p689i7.C19120e;
import p689i7.EnumC19121f;
import p689i7.EnumC19125j;
import p711j9.C19364a;
import p712ja.C19374E0;
import p712ja.C19383J;
import p712ja.C19388L0;
import p712ja.C19403T0;
import p712ja.C19404U;
import p712ja.C19412Y;
import p712ja.C19418a1;
import p712ja.C19422c;
import p712ja.C19427d1;
import p712ja.C19434g;
import p712ja.C19439h1;
import p712ja.C19463t0;
import p712ja.C19465u0;
import p753lh.C20390b;
import p765m9.C20597a;
import p765m9.C20598b;
import p766mb.C20602b;
import p803oi.InterfaceC21237p;
import p829q8.C22245W2;
import p911v6.InterfaceC23675f;
import p979yh.C25431a;
import vg.C23789h;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\nB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\t¨\u0006\u000b"}, m26487d2 = {"Lcom/apple/android/music/AppleMusicApplication;", "Landroid/app/Application;", "LX5/h;", "<init>", "()V", "Lcom/apple/android/music/commerce/events/ExplicitSettingsUpdateEvent;", "event", "", "onEventMainThread", "(Lcom/apple/android/music/commerce/events/ExplicitSettingsUpdateEvent;)V", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class AppleMusicApplication extends Application implements InterfaceC7669h {

    /* JADX INFO: renamed from: Q */
    public static AppleMusicApplication f38470Q;

    /* JADX INFO: renamed from: T */
    public static final UnsatisfiedLinkError f38471T;

    /* JADX INFO: renamed from: U */
    public static final C8543t f38472U;

    /* JADX INFO: renamed from: H */
    public InterfaceC2854a f38473H;

    /* JADX INFO: renamed from: M */
    public boolean f38475M;

    /* JADX INFO: renamed from: b */
    public volatile boolean f38477b;

    /* JADX INFO: renamed from: c */
    public String f38478c;

    /* JADX INFO: renamed from: d */
    public boolean f38479d;

    /* JADX INFO: renamed from: f */
    public C3334o f38481f;

    /* JADX INFO: renamed from: h */
    public boolean f38483h;

    /* JADX INFO: renamed from: j */
    public AMApplicationObserver f38484j;

    /* JADX INFO: renamed from: y */
    public C1976i f38488y;

    /* JADX INFO: renamed from: a */
    public boolean f38476a = true;

    /* JADX INFO: renamed from: e */
    public final String f38480e = "";

    /* JADX INFO: renamed from: g */
    public final C18063a f38482g = new C18063a();

    /* JADX INFO: renamed from: k */
    public final C8543t f38485k = C8535l.m11031b(new C2147s0(this, 4));

    /* JADX INFO: renamed from: l */
    public final C8543t f38486l = C8535l.m11031b(new C1324g(this, 2));

    /* JADX INFO: renamed from: x */
    public final C0135a f38487x = new C0135a();

    /* JADX INFO: renamed from: L */
    public final C10544d f38474L = new C10544d();

    /* JADX INFO: renamed from: com.apple.android.music.AppleMusicApplication$a */
    public static final class C10541a {
        /* JADX INFO: renamed from: a */
        public static Context m15193a() {
            Context applicationContext = m15195c().getApplicationContext();
            C19981l.m26524f(applicationContext, "getApplicationContext(...)");
            return applicationContext;
        }

        /* JADX INFO: renamed from: b */
        public static SVErrorReporter.SVErrorReporterPtr m15194b() {
            SVErrorReporter.SVErrorReporterPtr sVErrorReporterPtr = C10529a.m15173a(C10529a.b.CRASHLYTICS_ERROR_REPORTER).f38428a;
            sVErrorReporterPtr.get().setErrorReporterCallback(new ErrorReporterCallback(FirebaseCrashlytics.getInstance()));
            return sVErrorReporterPtr;
        }

        /* JADX INFO: renamed from: c */
        public static AppleMusicApplication m15195c() {
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
            if (appleMusicApplication != null) {
                return appleMusicApplication;
            }
            C19981l.m26531m("instance");
            throw null;
        }

        /* JADX INFO: renamed from: d */
        public static PlaylistDialogJNIConnectorKotlin m15196d() {
            return (PlaylistDialogJNIConnectorKotlin) AppleMusicApplication.f38472U.getValue();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.AppleMusicApplication$b */
    @InterfaceC18777e(m24903c = "com.apple.android.music.AppleMusicApplication$onCreate$1", m24904f = "AppleMusicApplication.kt", m24905l = {C13449BR.userName, C13449BR.videoAssetUrl, C13449BR.warningMessage, C13449BR.widthPercent, 469}, m24906m = "invokeSuspend")
    public static final class C10542b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f38489a;

        public C10542b() {
            throw null;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C10542b(2, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C10542b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code duplicated, block: B:27:0x004e  */
        /* JADX WARN: Code duplicated, block: B:28:0x004f A[Catch: all -> 0x0078, CancellationException -> 0x007d, TryCatch #2 {CancellationException -> 0x007d, all -> 0x0078, blocks: (B:9:0x0015, B:13:0x0021, B:37:0x006c, B:14:0x0025, B:28:0x004f, B:30:0x0059, B:31:0x005c, B:34:0x0067, B:15:0x0029, B:25:0x0046, B:16:0x002d, B:22:0x003d, B:19:0x0034), top: B:45:0x0009 }] */
        /* JADX WARN: Code duplicated, block: B:30:0x0059 A[ADDED_TO_REGION, Catch: all -> 0x0078, CancellationException -> 0x007d, REMOVE, TryCatch #2 {CancellationException -> 0x007d, all -> 0x0078, blocks: (B:9:0x0015, B:13:0x0021, B:37:0x006c, B:14:0x0025, B:28:0x004f, B:30:0x0059, B:31:0x005c, B:34:0x0067, B:15:0x0029, B:25:0x0046, B:16:0x002d, B:22:0x003d, B:19:0x0034), top: B:45:0x0009 }] */
        /* JADX WARN: Code duplicated, block: B:31:0x005c A[Catch: all -> 0x0078, CancellationException -> 0x007d, TryCatch #2 {CancellationException -> 0x007d, all -> 0x0078, blocks: (B:9:0x0015, B:13:0x0021, B:37:0x006c, B:14:0x0025, B:28:0x004f, B:30:0x0059, B:31:0x005c, B:34:0x0067, B:15:0x0029, B:25:0x0046, B:16:0x002d, B:22:0x003d, B:19:0x0034), top: B:45:0x0009 }] */
        /* JADX WARN: Code duplicated, block: B:36:0x006b  */
        /* JADX WARN: Code duplicated, block: B:37:0x006c A[Catch: all -> 0x0078, CancellationException -> 0x007d, TRY_LEAVE, TryCatch #2 {CancellationException -> 0x007d, all -> 0x0078, blocks: (B:9:0x0015, B:13:0x0021, B:37:0x006c, B:14:0x0025, B:28:0x004f, B:30:0x0059, B:31:0x005c, B:34:0x0067, B:15:0x0029, B:25:0x0046, B:16:0x002d, B:22:0x003d, B:19:0x0034), top: B:45:0x0009 }] */
        /* JADX WARN: Code restructure failed: missing block: B:38:0x0075, code lost:
        
            if (p712ja.C19412Y.m25733A(r7) == r0) goto L39;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object objM16692v;
            Object obj2 = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f38489a;
            try {
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    this.f38489a = 1;
                    if (C19463t0.m25818b(this) == obj2) {
                    }
                    return obj2;
                }
                if (i10 == 1) {
                    C8541r.m11034b(obj);
                } else {
                    if (i10 == 2) {
                        C8541r.m11034b(obj);
                        this.f38489a = 3;
                        if (C19403T0.m25728p(this) == obj2) {
                            this.f38489a = 4;
                            if (C19439h1.f62414f.get() == null) {
                                objM16692v = Unit.f64582a;
                            }
                            if (objM16692v != obj2) {
                                C19465u0.m25826h();
                                this.f38489a = 5;
                            }
                        }
                        return obj2;
                    }
                    if (i10 == 3) {
                        C8541r.m11034b(obj);
                        this.f38489a = 4;
                        if (C19439h1.f62414f.get() == null || (objM16692v = C12947Q0.m16692v(C19439h1.m25785a(), this)) != obj2) {
                            objM16692v = Unit.f64582a;
                        }
                        if (objM16692v != obj2) {
                            C19465u0.m25826h();
                            this.f38489a = 5;
                        }
                        return obj2;
                    }
                    if (i10 == 4) {
                        C8541r.m11034b(obj);
                        C19465u0.m25826h();
                        this.f38489a = 5;
                    } else {
                        if (i10 != 5) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        C8541r.m11034b(obj);
                    }
                }
                return Unit.f64582a;
                this.f38489a = 2;
                if (C19403T0.m25727o(this) != obj2) {
                    this.f38489a = 3;
                    if (C19403T0.m25728p(this) == obj2) {
                        this.f38489a = 4;
                        if (C19439h1.f62414f.get() == null) {
                            objM16692v = Unit.f64582a;
                        }
                        if (objM16692v != obj2) {
                            C19465u0.m25826h();
                            this.f38489a = 5;
                        }
                    }
                }
                return obj2;
            } catch (CancellationException e10) {
                throw e10;
            } catch (Throwable unused) {
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.AppleMusicApplication$c */
    @InterfaceC18777e(m24903c = "com.apple.android.music.AppleMusicApplication", m24904f = "AppleMusicApplication.kt", m24905l = {1278}, m24906m = "onLogout")
    public static final class C10543c extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public AppleMusicApplication f38490a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f38491b;

        /* JADX INFO: renamed from: d */
        public int f38493d;

        public C10543c(Continuation<? super C10543c> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f38491b = obj;
            this.f38493d |= Integer.MIN_VALUE;
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
            return AppleMusicApplication.this.m15190j(this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.AppleMusicApplication$d */
    public static final class C10544d implements InterfaceC23675f {

        /* JADX INFO: renamed from: com.apple.android.music.AppleMusicApplication$d$a */
        public static final class a extends AbstractC6206b {
            @Override // p1000zh.InterfaceC25929o
            public final void onError(Throwable e10) {
                C19981l.m26525g(e10, "e");
            }

            @Override // p1000zh.InterfaceC25929o, p452Ve.InterfaceC7197g
            public final void onSuccess(Object obj) {
                AbstractC10525l results = (AbstractC10525l) obj;
                C19981l.m26525g(results, "results");
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                results.getItemCount();
                int itemCount = results.getItemCount();
                for (int i10 = 0; i10 < itemCount; i10++) {
                    CollectionItemView itemAtIndex = results.getItemAtIndex(i10);
                    if (itemAtIndex instanceof BaseContentItem) {
                        AppleMusicApplication appleMusicApplication2 = AppleMusicApplication.f38470Q;
                        BaseContentItem baseContentItem = (BaseContentItem) itemAtIndex;
                        baseContentItem.getId();
                        baseContentItem.getTitle();
                        C12357a.m16308d(C10541a.m15193a(), baseContentItem, false, 28);
                    }
                }
            }
        }

        public C10544d() {
        }

        /* JADX INFO: renamed from: e */
        public static AbstractC25927m m15197e(int i10, List list) {
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(C1369o.m2311h(i10, ((Number) it.next()).longValue()));
            }
            MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
            if (mediaLibraryM15114d0 != null) {
                return ((C10503a) mediaLibraryM15114d0).mo15064D(arrayList, null).m32296l(C7482a.f25399c).m32294i(C25431a.m31570a());
            }
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
            return AbstractC25927m.m32286e(new Throwable("AppleMusicApplication : convertQueryResultsToBaseContentItems: MediaLibrary is null"));
        }

        @Override // p911v6.InterfaceC23675f
        /* JADX INFO: renamed from: a */
        public final void mo15198a(AbstractC10525l svQueryResults) {
            C19981l.m26525g(svQueryResults, "svQueryResults");
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
            svQueryResults.getItemCount();
            AbstractC25927m.m32287g(svQueryResults).m32296l(C7482a.f25399c).mo32290b(new a(0));
        }

        @Override // p911v6.InterfaceC23675f
        /* JADX INFO: renamed from: b */
        public final void mo15199b() {
            C1973f c1973fM32295j;
            MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
            if (mediaLibraryM15114d0 != null) {
                AbstractC25927m<AbstractC10525l> abstractC25927mM15130l0 = ((C10503a) mediaLibraryM15114d0).m15130l0(false);
                C1509E c1509e = new C1509E(this, 3);
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                c1973fM32295j = abstractC25927mM15130l0.m32295j(c1509e, new C11497D0().m15767a());
            } else {
                c1973fM32295j = null;
            }
            if (c1973fM32295j != null) {
                AppleMusicApplication.this.f38487x.mo316c(c1973fM32295j);
            }
        }

        @Override // p911v6.InterfaceC23675f
        /* JADX INFO: renamed from: c */
        public final void mo15200c(long j10) {
            AbstractC25927m<AbstractC10525l> abstractC25927mM32286e;
            C3651d c3651d = new C3651d(MediaLibrary.EnumC10500e.EntityTypeContainer, C3651d.b.ID_TYPE_PID, j10);
            MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
            if (mediaLibraryM15114d0 != null) {
                abstractC25927mM32286e = ((C10503a) mediaLibraryM15114d0).mo15063C(c3651d, null);
            } else {
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                abstractC25927mM32286e = AbstractC25927m.m32286e(new Throwable("AppleMusicApplication : redownloadContainerIfNeeded: MediaLibrary is null"));
            }
            AppleMusicApplication.this.f38487x.mo316c(abstractC25927mM32286e.m32294i(C25431a.m31570a()).m32295j(new C2656X2(this, j10), new C1505A(5)));
        }

        @Override // p911v6.InterfaceC23675f
        /* JADX INFO: renamed from: d */
        public final void mo15201d(List<Long> list, final MediaLibrary.EnumC10500e enumC10500e, final int i10, final long j10) {
            if (list.isEmpty()) {
                return;
            }
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
            AppleMusicApplication.this.f38487x.mo316c(m15197e(1, list).m32295j(new InterfaceC0873e() { // from class: com.apple.android.music.G
                @Override // p083Dh.InterfaceC0873e
                public final void accept(Object obj) {
                    AbstractC10525l svQueryResults = (AbstractC10525l) obj;
                    C19981l.m26525g(svQueryResults, "svQueryResults");
                    int itemCount = svQueryResults.getItemCount();
                    AppleMusicApplication appleMusicApplication2 = AppleMusicApplication.f38470Q;
                    ArrayList arrayList = new ArrayList();
                    for (int i11 = 0; i11 < itemCount; i11++) {
                        CollectionItemView itemAtIndex = svQueryResults.getItemAtIndex(i11);
                        AppleMusicApplication appleMusicApplication3 = AppleMusicApplication.f38470Q;
                        itemAtIndex.getTitle();
                        arrayList.add(itemAtIndex);
                        BaseContentItem baseContentItem = (BaseContentItem) itemAtIndex;
                        MediaLibrary.EnumC10500e enumC10500e2 = enumC10500e;
                        if (C1369o.m2321r(baseContentItem.getContentType())) {
                            new RemoveOfflineAvailableMLAction(baseContentItem, false, true, false, enumC10500e2, i10, j10).mo1470d();
                        }
                    }
                }
            }, new C11497D0().m15767a()));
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
            f38471T = e11;
        }
        f38472U = C8535l.m11031b(new C5062h(1));
    }

    public AppleMusicApplication() {
        f38470Q = this;
    }

    /* JADX WARN: Code duplicated, block: B:58:0x0166  */
    /* JADX WARN: Code duplicated, block: B:62:0x0195  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX INFO: renamed from: b */
    public static final Object m15182b(AppleMusicApplication appleMusicApplication, C4589a c4589a, Continuation continuation) {
        C10551D c10551d;
        AppleMusicApplication appleMusicApplication2;
        boolean z10;
        boolean z11;
        int i10;
        int i11;
        boolean zBooleanValue;
        Object objM25680e;
        boolean z12;
        boolean z13;
        boolean z14;
        int i12;
        boolean zBooleanValue2;
        Object objM25680e2;
        boolean z15;
        boolean z16;
        int i13;
        int i14 = 2;
        if (continuation instanceof C10551D) {
            c10551d = (C10551D) continuation;
            int i15 = c10551d.f38543j;
            if ((i15 & Integer.MIN_VALUE) != 0) {
                c10551d.f38543j = i15 - Integer.MIN_VALUE;
            } else {
                c10551d = new C10551D(appleMusicApplication, continuation);
            }
        } else {
            c10551d = new C10551D(appleMusicApplication, continuation);
        }
        Object objM25680e3 = c10551d.f38541g;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i16 = c10551d.f38543j;
        int i17 = 1;
        if (i16 == 0) {
            C8541r.m11034b(objM25680e3);
            boolean zIsLoggedIn = C0767v.m1394e().m26791a().isLoggedIn();
            boolean z17 = c4589a.f15517b instanceof C4597i;
            C4777a.f15977a.getClass();
            boolean zM7054h = C4777a.m7054h();
            C19412Y c19412y = C19412Y.f62180a;
            c10551d.f38535a = appleMusicApplication;
            c10551d.f38536b = 0;
            c10551d.f38537c = zIsLoggedIn;
            c10551d.f38538d = zM7054h;
            c10551d.f38543j = 1;
            c19412y.getClass();
            Object objM25680e4 = C19412Y.m25741j().m25680e(C19412Y.f62187h, Boolean.FALSE, c10551d);
            if (objM25680e4 != enumC18475a) {
                appleMusicApplication2 = appleMusicApplication;
                z10 = zM7054h;
                z11 = zIsLoggedIn;
                objM25680e3 = objM25680e4;
                i10 = 0;
            }
            return enumC18475a;
        }
        if (i16 == 1) {
            z10 = c10551d.f38538d;
            z11 = c10551d.f38537c;
            i10 = c10551d.f38536b;
            appleMusicApplication2 = c10551d.f38535a;
            C8541r.m11034b(objM25680e3);
        } else {
            if (i16 == 2) {
                z10 = c10551d.f38538d;
                z11 = c10551d.f38537c;
                i11 = c10551d.f38536b;
                C8541r.m11034b(objM25680e3);
                zBooleanValue = ((Boolean) objM25680e3).booleanValue();
                C19403T0 c19403t0 = C19403T0.f62133a;
                c10551d.f38536b = i11;
                c10551d.f38537c = z11;
                c10551d.f38538d = z10;
                c10551d.f38539e = zBooleanValue;
                c10551d.f38543j = 3;
                objM25680e = C19403T0.m25717e().m25680e(C19403T0.f62144l, Boolean.FALSE, c10551d);
                if (objM25680e != enumC18475a) {
                    int i18 = i11;
                    z12 = z10;
                    z13 = z11;
                    z14 = zBooleanValue;
                    objM25680e3 = objM25680e;
                    i12 = i18;
                    zBooleanValue2 = ((Boolean) objM25680e3).booleanValue();
                    C19422c c19422c = C19422c.f62311a;
                    c10551d.f38536b = i12;
                    c10551d.f38537c = z13;
                    c10551d.f38538d = z12;
                    c10551d.f38539e = z14;
                    c10551d.f38540f = zBooleanValue2;
                    c10551d.f38543j = 4;
                    c19422c.getClass();
                    objM25680e2 = C19422c.m25780f().m25680e(C19422c.f62321f, new Integer(0), c10551d);
                    if (objM25680e2 != enumC18475a) {
                        z15 = z13;
                        z16 = zBooleanValue2;
                        objM25680e3 = objM25680e2;
                        i13 = i12;
                    }
                }
                return enumC18475a;
            }
            if (i16 == 3) {
                boolean z18 = c10551d.f38539e;
                boolean z19 = c10551d.f38538d;
                boolean z20 = c10551d.f38537c;
                i12 = c10551d.f38536b;
                C8541r.m11034b(objM25680e3);
                z14 = z18;
                z13 = z20;
                z12 = z19;
                zBooleanValue2 = ((Boolean) objM25680e3).booleanValue();
                C19422c c19422c2 = C19422c.f62311a;
                c10551d.f38536b = i12;
                c10551d.f38537c = z13;
                c10551d.f38538d = z12;
                c10551d.f38539e = z14;
                c10551d.f38540f = zBooleanValue2;
                c10551d.f38543j = 4;
                c19422c2.getClass();
                objM25680e2 = C19422c.m25780f().m25680e(C19422c.f62321f, new Integer(0), c10551d);
                if (objM25680e2 != enumC18475a) {
                    z15 = z13;
                    z16 = zBooleanValue2;
                    objM25680e3 = objM25680e2;
                    i13 = i12;
                }
                return enumC18475a;
            }
            if (i16 != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z16 = c10551d.f38540f;
            z14 = c10551d.f38539e;
            z12 = c10551d.f38538d;
            z15 = c10551d.f38537c;
            i13 = c10551d.f38536b;
            C8541r.m11034b(objM25680e3);
        }
        int iIntValue = ((Number) objM25680e3).intValue();
        if (i13 == 0 && z12 && z15 && !z14 && !z16 && iIntValue == 3) {
            C7759h.a aVar = C7759h.f26473a;
            C7759h.a.m10240c();
        }
        return Unit.f64582a;
        boolean z21 = !((Boolean) objM25680e3).booleanValue() || C10503a.m15114d0() == null;
        if (z10 && z21 && z11) {
            appleMusicApplication2.m15188g();
            if (C19403T0.m25721i()) {
                C19463t0 c19463t0 = C19463t0.f62524a;
                if (!((Boolean) C19463t0.m25817a().m25679d(C19463t0.f62526c, Boolean.FALSE)).booleanValue()) {
                    PushNotificationsHandler.deleteNotificationChannelById(PushNotificationsService.NOTIFICATIONS_CHANNEL_SOCIAL);
                    appleMusicApplication2.f38487x.mo316c(PushNotificationsHandler.getNotificationSettingsFromServer().m32295j(new C2529v(i14), new C11497D0().m15767a()));
                }
            }
            C7759h.a aVar2 = C7759h.f26473a;
            C7759h.a.m10240c();
        } else {
            if (!z10) {
                C19412Y.m25754x(false);
            }
            i17 = i10;
        }
        C4777a.f15977a.getClass();
        if (C4777a.m7056j()) {
            C19418a1.m25771l(null);
        }
        if (appleMusicApplication2.f38479d != z10) {
            if (z11) {
                PushNotificationsHandler.forceInappNotificationsSyncJob();
            }
            appleMusicApplication2.f38479d = z10;
        }
        C19403T0 c19403t1 = C19403T0.f62133a;
        c10551d.f38535a = null;
        c10551d.f38536b = i17;
        c10551d.f38537c = z11;
        c10551d.f38538d = z10;
        c10551d.f38543j = 2;
        objM25680e3 = C19403T0.m25717e().m25680e(C19403T0.f62139g, Boolean.FALSE, c10551d);
        if (objM25680e3 != enumC18475a) {
            i11 = i17;
            zBooleanValue = ((Boolean) objM25680e3).booleanValue();
            C19403T0 c19403t2 = C19403T0.f62133a;
            c10551d.f38536b = i11;
            c10551d.f38537c = z11;
            c10551d.f38538d = z10;
            c10551d.f38539e = zBooleanValue;
            c10551d.f38543j = 3;
            objM25680e = C19403T0.m25717e().m25680e(C19403T0.f62144l, Boolean.FALSE, c10551d);
            if (objM25680e != enumC18475a) {
                int i19 = i11;
                z12 = z10;
                z13 = z11;
                z14 = zBooleanValue;
                objM25680e3 = objM25680e;
                i12 = i19;
                zBooleanValue2 = ((Boolean) objM25680e3).booleanValue();
                C19422c c19422c3 = C19422c.f62311a;
                c10551d.f38536b = i12;
                c10551d.f38537c = z13;
                c10551d.f38538d = z12;
                c10551d.f38539e = z14;
                c10551d.f38540f = zBooleanValue2;
                c10551d.f38543j = 4;
                c19422c3.getClass();
                objM25680e2 = C19422c.m25780f().m25680e(C19422c.f62321f, new Integer(0), c10551d);
                if (objM25680e2 != enumC18475a) {
                    z15 = z13;
                    z16 = zBooleanValue2;
                    objM25680e3 = objM25680e2;
                    i13 = i12;
                    int iIntValue2 = ((Number) objM25680e3).intValue();
                    if (i13 == 0) {
                        C7759h.a aVar3 = C7759h.f26473a;
                        C7759h.a.m10240c();
                    }
                    return Unit.f64582a;
                }
            }
        }
        return enumC18475a;
    }

    /* JADX INFO: renamed from: f */
    public static boolean m15183f() {
        return f38471T != null || m15184h();
    }

    /* JADX INFO: renamed from: h */
    public static boolean m15184h() {
        return C23789h.m30154h() || new File("/system/bin/su").exists();
    }

    @Override // p483X5.InterfaceC7669h
    /* JADX INFO: renamed from: a */
    public final C7675n mo10207a() {
        InterfaceC7668g.a aVar = new InterfaceC7668g.a(C10541a.m15193a());
        aVar.f26154c = C8535l.m11031b(new C3865U(3));
        C7663b.a aVar2 = new C7663b.a();
        aVar2.f26143a.add(C11827e.f42571a);
        aVar.f26155d = aVar2.m10203c();
        return aVar.m10206a();
    }

    /* JADX INFO: renamed from: c */
    public final void m15185c(String str) throws IOException {
        InputStream inputStreamOpen = getAssets().open("Certificates.pem");
        C19981l.m26524f(inputStreamOpen, "open(...)");
        FileOutputStream fileOutputStream = new FileOutputStream(C2495e.m3980a(str, File.separator, "Certificates.pem"));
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

    /* JADX INFO: renamed from: d */
    public final void m15186d() {
        C1976i c1976i = this.f38488y;
        if (c1976i == null || c1976i.mo318e()) {
            return;
        }
        C1976i c1976i2 = this.f38488y;
        C19981l.m26522d(c1976i2);
        EnumC1101b.m1809a(c1976i2);
        this.f38488y = null;
    }

    /* JADX INFO: renamed from: e */
    public final C19374E0 m15187e() {
        return (C19374E0) this.f38485k.getValue();
    }

    /* JADX INFO: renamed from: g */
    public final void m15188g() {
        C0135a c0135a = this.f38487x;
        try {
            if (C10503a.m15114d0() == null) {
                this.f38483h = m15189i();
                boolean zM25745o = C19412Y.m25745o();
                if (C19422c.m25781g()) {
                    C10503a.m15113Z(C10541a.m15193a(), new C12349b(), this.f38483h, C10541a.m15194b(), zM25745o, C10541a.m15195c().f38474L, new C10602X0(), new C10598V0(), new C10596U0(), new C10600W0(), C10541a.m15196d());
                } else {
                    Context contextM15193a = C10541a.m15193a();
                    C12349b c12349b = new C12349b();
                    boolean z10 = this.f38483h;
                    C10544d c10544d = C10541a.m15195c().f38474L;
                    C10602X0 c10602x0 = new C10602X0();
                    C10598V0 c10598v0 = new C10598V0();
                    C10596U0 c10596u0 = new C10596U0();
                    C10600W0 c10600w0 = new C10600W0();
                    PlaylistDialogJNIConnectorKotlin playlistDialogJNIConnectorKotlinM15196d = C10541a.m15196d();
                    synchronized (C10503a.class) {
                        C10503a.m15113Z(contextM15193a, c12349b, z10, null, zM25745o, c10544d, c10602x0, c10598v0, c10596u0, c10600w0, playlistDialogJNIConnectorKotlinM15196d);
                    }
                }
                if (this.f38481f == null) {
                    this.f38481f = C1369o.m2315l(new C10565H(this), null);
                }
                C3334o c3334o = this.f38481f;
                if (c3334o == null) {
                    C19981l.m26531m("libraryLoadObservable");
                    throw null;
                }
                c0135a.mo316c(c3334o.m32279j(new C1960w(5), new C11497D0().m15767a()));
                MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
                if (mediaLibraryM15114d0 == null) {
                    return;
                }
                c0135a.mo316c(((C10503a) mediaLibraryM15114d0).m15122c0(C10541a.m15193a()).m32295j(new C1894b(), new C0517c0()));
            }
        } catch (C0076b e10) {
            C7418a c7418a = C5033b.f17161b;
            if (c7418a == null) {
                return;
            }
            c7418a.m9859a(6, "AppleMusicApplication", "Error instantiating media library", e10, false);
        }
    }

    /* JADX INFO: renamed from: i */
    public final boolean m15189i() {
        long longVersionCode;
        C19422c.f62311a.getClass();
        long jLongValue = ((Number) C19422c.m25780f().m25679d(C19422c.f62327i, 0L)).longValue();
        try {
            longVersionCode = getPackageManager().getPackageInfo(getPackageName(), 0).getLongVersionCode();
        } catch (PackageManager.NameNotFoundException e10) {
            C5033b.m7330f("AppleMusicApplication", " needsDownloadMigration getPackageInfo error: " + e10, false);
            e10.toString();
            longVersionCode = 0L;
        }
        boolean zM25692h = C19383J.m25692h();
        C5033b.m7330f("AppleMusicApplication", "needsDownloadsMigration(): " + zM25692h + ", versions:" + jLongValue + " -> " + longVersionCode, false);
        return zM25692h || (jLongValue > 0 && longVersionCode > jLongValue);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: j */
    public final Object m15190j(Continuation<? super Unit> continuation) throws Throwable {
        C10543c c10543c;
        if (continuation instanceof C10543c) {
            c10543c = (C10543c) continuation;
            int i10 = c10543c.f38493d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c10543c.f38493d = i10 - Integer.MIN_VALUE;
            } else {
                c10543c = new C10543c(continuation);
            }
        } else {
            c10543c = new C10543c(continuation);
        }
        Object obj = c10543c.f38491b;
        Object obj2 = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c10543c.f38493d;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            PlayerActivity.f42427p1 = PlayerActivity.EnumC11784m.HIDE_PLAYER;
            EnumC13331b enumC13331b = EnumC13331b.INSTANCE;
            C3938j c3938jM6044c = C3938j.m6044c();
            c3938jM6044c.getClass();
            if (!C3941m.f13464h && !C3941m.f13463g) {
                C3938j.f13444n = true;
                c3938jM6044c.f13447a.submit(c3938jM6044c.f13452f);
            }
            C3938j c3938jM6044c2 = C3938j.m6044c();
            c3938jM6044c2.getClass();
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            c3938jM6044c2.f13447a.schedule(c3938jM6044c2.f13453g, 1000L, timeUnit);
            C6675d c6675d = new C6675d(C10541a.m15193a());
            if (c6675d.f22521c != null) {
                c6675d.f22519a.deleteDatabase("bookkeeper.db");
                c6675d.f22521c = null;
            }
            MediaPlaybackPreferences.getInstance().clear();
            C19422c c19422c = C19422c.f62311a;
            c10543c.f38490a = this;
            c10543c.f38493d = 1;
            c19422c.getClass();
            C7858c c7858c = C4087Y.f13770a;
            Object objM6224f = C4101g.m6224f(ExecutorC7857b.f26834b, new C19434g(2, null), c10543c);
            if (objM6224f != obj2) {
                objM6224f = Unit.f64582a;
            }
            if (objM6224f == obj2) {
                return obj2;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = c10543c.f38490a;
            C8541r.m11034b(obj);
        }
        SharedPreferences.Editor editorClear = C4407a.a.m6741a(C10541a.m15193a()).edit().clear();
        if (editorClear != null) {
            editorClear.apply();
        }
        this.getClass();
        C3870Z c3870zM5948e = C3870Z.m5948e();
        if (c3870zM5948e == null) {
            throw new IllegalStateException("WorkManager is not initialized properly.  The most likely cause is that you disabled WorkManagerInitializer in your manifest but forgot to call WorkManager#initialize in your Application#onCreate or a ContentProvider.");
        }
        c3870zM5948e.m5951c(PushNotificationsHandler.TAG_INAPP_NOTIF_PERIODIC_WORK_REQUEST);
        c3870zM5948e.m5951c(PushNotificationsHandler.TAG_RESTORE_WORK);
        c3870zM5948e.m5951c("single_sync_work");
        try {
            InappNotificationsDB.getInstance(C10541a.m15193a()).deleteAllNotifications();
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        C3870Z c3870zM5949f = C3870Z.m5949f(C10541a.m15193a());
        C19981l.m26524f(c3870zM5949f, "getInstance(...)");
        c3870zM5949f.m5951c("ArtworkRepairWorker");
        StoreExtensionsKt.removeCookieByName(C0767v.m1394e().m26793e(), "itfe");
        Intent intent = new Intent(C10541a.m15193a(), (Class<?>) MediaPlaybackService.class);
        intent.setAction("com.apple.android.music.playback.service.ACTION_LOGOUT");
        this.startService(intent);
        SleepTimer.INSTANCE.getInstance(this).cleanup();
        Objects.toString(C10503a.m15114d0());
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        if (mediaLibraryM15114d0 == null || ((C10503a) mediaLibraryM15114d0).f38372h == MediaLibrary.MediaLibraryState.IDLE) {
            Thread.currentThread().getName();
            C20390b c20390bM26863b = C20390b.m26863b();
            synchronized (c20390bM26863b.f66131c) {
                c20390bM26863b.f66131c.clear();
            }
            new Thread(new RunnableC15341t()).start();
        } else {
            C10503a.m15112Y(C10541a.m15193a()).m32295j(new C2282P(), C1434a.f4452e);
        }
        return Unit.f64582a;
    }

    /* JADX INFO: renamed from: k */
    public final void m15191k() {
        C19364a.a.m25672a();
        if (!C19422c.m25781g()) {
            FirebaseCrashlytics.getInstance().setCrashlyticsCollectionEnabled(false);
            return;
        }
        FirebaseCrashlytics.getInstance().setCrashlyticsCollectionEnabled(true);
        AndroidMediaServices.SVMediaServices.init();
        if (C5033b.f17161b != null) {
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(C4446c.m6770h().m26779d());
        sb2.append(" Android ");
        sb2.append(Build.VERSION.RELEASE);
        try {
            PackageInfo packageInfo = getPackageManager().getPackageInfo(getPackageName(), 0);
            sb2.append(" - Apple Music Version " + packageInfo.versionName + " / " + packageInfo.getLongVersionCode());
        } catch (PackageManager.NameNotFoundException e10) {
            e10.printStackTrace();
        }
        String string = sb2.toString();
        if (C5033b.f17161b == null) {
            C5033b.f17161b = new C7418a();
        }
        C5033b.f17162c = string;
        C5033b.f17163d = C19422c.m25782h();
        C5750a c5750a = new C5750a(C10541a.m15193a());
        C7418a c7418a = C5033b.f17161b;
        if (c7418a != null) {
            C4509f c4509f = C7482a.f25399c;
            ((C7845a) c7418a.f25121a).m32280l(c4509f).m32278i(c4509f).mo32274d(c5750a);
        }
        C5033b.m7331g();
        C5033b.m7330f("AppleMusicApplication", "onCreate: AMLog initialization", false);
    }

    /* JADX INFO: renamed from: l */
    public final void m15192l(MediaLibrary.EnumC10502g updateLibraryReason, InterfaceC0873e<SVMediaError> interfaceC0873e, final InterfaceC0873e<Throwable> interfaceC0873e2) {
        C19981l.m26525g(updateLibraryReason, "updateLibraryReason");
        updateLibraryReason.toString();
        if (((C20602b) C4446c.m6770h().m26781f()).mo27165h(C10541a.m15193a())) {
            MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
            if (mediaLibraryM15114d0 == null) {
                m15188g();
                return;
            }
            MediaLibrary.MediaLibraryState mediaLibraryState = ((C10503a) mediaLibraryM15114d0).f38372h;
            Objects.toString(mediaLibraryState);
            if (mediaLibraryState == MediaLibrary.MediaLibraryState.IDLE) {
                m15188g();
                return;
            }
            MediaLibrary mediaLibraryM15114d1 = C10503a.m15114d0();
            Objects.toString(mediaLibraryM15114d1 != null ? ((C10503a) mediaLibraryM15114d1).f38372h : null);
            if (this.f38477b) {
                return;
            }
            MediaLibrary mediaLibraryM15114d2 = C10503a.m15114d0();
            if ((mediaLibraryM15114d2 != null ? ((C10503a) mediaLibraryM15114d2).f38372h : null) != MediaLibrary.MediaLibraryState.INITIAL_IMPORT_IN_PROGRESS) {
                MediaLibrary mediaLibraryM15114d3 = C10503a.m15114d0();
                if ((mediaLibraryM15114d3 != null ? ((C10503a) mediaLibraryM15114d3).f38372h : null) == MediaLibrary.MediaLibraryState.IMPORT_IN_PROGRESS) {
                    return;
                }
                InterfaceC0873e c2186f = interfaceC0873e == null ? new C2186F(this, 4) : new C8428a(this, 1, interfaceC0873e);
                InterfaceC0873e c2605n0 = interfaceC0873e2 == null ? new C2605N0(this, 5) : new InterfaceC0873e() { // from class: com.apple.android.music.r
                    @Override // p083Dh.InterfaceC0873e
                    public final void accept(Object obj) throws Throwable {
                        AppleMusicApplication appleMusicApplication = this.f49279a;
                        InterfaceC0873e interfaceC0873e3 = interfaceC0873e2;
                        Throwable th2 = (Throwable) obj;
                        AppleMusicApplication appleMusicApplication2 = AppleMusicApplication.f38470Q;
                        C19981l.m26522d(th2);
                        th2.getMessage();
                        appleMusicApplication.f38477b = false;
                        interfaceC0873e3.accept(th2);
                        appleMusicApplication.m15186d();
                    }
                };
                this.f38477b = true;
                updateLibraryReason.toString();
                C3334o c3334o = this.f38481f;
                if (c3334o != null) {
                    this.f38488y = c3334o.m32277g(new C2663Z(updateLibraryReason, 3), com.google.android.exoplayer2.util.Log.LOG_LEVEL_OFF).m32278i(C25431a.m31570a()).m32279j(c2186f, c2605n0);
                } else {
                    C19981l.m26531m("libraryLoadObservable");
                    throw null;
                }
            }
        }
    }

    @Override // android.app.Application, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        C19981l.m26525g(newConfig, "newConfig");
        newConfig.toString();
        super.onConfigurationChanged(newConfig);
    }

    @Override // android.app.Application
    public final void onCreate() throws Exception {
        C18063a.a aVar;
        C9144N c9144n;
        super.onCreate();
        UnsatisfiedLinkError unsatisfiedLinkError = f38471T;
        if (unsatisfiedLinkError != null) {
            StringBuilder sb2 = new StringBuilder(C0001b.m5e("unsatisfiedLinkError: ", unsatisfiedLinkError.getMessage()));
            String str = getApplicationInfo().nativeLibraryDir;
            sb2.append("\n");
            sb2.append("nativeLibraryDir: " + str);
            String[] list = new File(str).list();
            if (list != null) {
                C19971b c19971bM1378s = C0748c.m1378s(list);
                while (c19971bM1378s.hasNext()) {
                    String str2 = (String) c19971bM1378s.next();
                    sb2.append("\n");
                    sb2.append(str2);
                }
            }
            FirebaseCrashlytics.getInstance().setCrashlyticsCollectionEnabled(true);
            C18088c.m24075b("AppleMusicApplication - Could not load library " + ((Object) sb2));
        }
        C19404U.m25729a();
        C9190x c9190xM1575g = C0911a.m1575g(C9144N.f31920h);
        C7858c c7858c = C4087Y.f13770a;
        C4101g.m6221c(c9190xM1575g, ExecutorC7857b.f26834b, null, new C10542b(2, null), 2);
        C18063a c18063a = this.f38482g;
        Context contextM15193a = C10541a.m15193a();
        c18063a.getClass();
        Objects.toString(c18063a.f58167a);
        synchronized (C19965G.f64588a.mo26494b(C18063a.class)) {
            try {
                int i10 = C18063a.b.f58169a[c18063a.f58167a.ordinal()];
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
                    throw new C8537n();
                }
                c18063a.f58167a = C18063a.a.Initializing;
                Unit unit = Unit.f64582a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (InterfaceC18064b<? extends Object> interfaceC18064b : c18063a.f58168b) {
                interfaceC18064b.getClass();
                Object objMo24071a = interfaceC18064b.mo24071a(contextM15193a, linkedHashMap);
                if (objMo24071a != null) {
                    linkedHashMap.put(objMo24071a.getClass().getSimpleName(), objMo24071a);
                }
                Objects.toString(objMo24071a);
                Unit unit2 = Unit.f64582a;
            }
            synchronized (C19965G.f64588a.mo26494b(C18063a.class)) {
                aVar = C18063a.a.Initialized;
                c18063a.f58167a = aVar;
                Unit unit3 = Unit.f64582a;
            }
            Objects.toString(aVar);
            C3938j.f13438h = new C1939b(5);
            C4777a.f15977a.getClass();
            C19418a1.f62237a.getClass();
            if (C19418a1.f62236I.compareAndSet(false, true)) {
                C7858c c7858c2 = C4087Y.f13770a;
                C4101g.m6221c(C4054H.m6142a(ExecutorC7857b.f26834b.plus(C1725p.m2943c())), null, null, new C19427d1(2, null), 3);
                C19418a1 c19418a1 = C19418a1.f62237a;
            }
            Context contextM15193a2 = C10541a.m15193a();
            C9144N c9144n2 = C9144N.f31920h;
            AMApplicationObserver aMApplicationObserver = new AMApplicationObserver(contextM15193a2, c9144n2);
            this.f38484j = aMApplicationObserver;
            c9144n2.f31926f.mo12769a(aMApplicationObserver);
            AMApplicationObserver aMApplicationObserver2 = this.f38484j;
            C19981l.m26522d(aMApplicationObserver2);
            registerActivityLifecycleCallbacks(aMApplicationObserver2);
            C10541a.m15193a().registerReceiver(this.f38484j, new IntentFilter("android.intent.action.LOCALE_CHANGED"));
            C8878g.f31039b = new C22245W2();
            C20390b.m26863b().m26871j(1, this, false);
            PlayerActivity.f42427p1 = PlayerActivity.EnumC11784m.HIDE_PLAYER;
            if (AbstractC9952k.f36438g) {
                throw new IllegalArgumentException("You cannot set the tag id more than once or change the tag id after the first request has been made");
            }
            AbstractC9952k.f36439h = R.id.glide_tag;
            AtomicReference<InterfaceC2361f> atomicReference = C19120e.f61258a;
            C19120e.f61262e = new C8488h().mo9564c();
            C19422c.f62311a.getClass();
            C19120e.f61258a.set(new C18096d(Integer.valueOf(((Number) C19422c.m25780f().m25679d(C19422c.f62304T, 0)).intValue())));
            C19120e.f61264g = new int[15];
            for (int i11 = 0; i11 < 15; i11++) {
                C19120e.f61264g[i11] = (i11 * 50) + 100;
            }
            C10541a.m15193a().getResources().getDimensionPixelSize(R.dimen.small_list_image_height);
            EnumC19121f.INSTANCE.m25354n();
            EnumC19125j.INSTANCE.m25366t();
            Carousel.setDefaultGlobalSnapHelperFactory(new C15657y());
            C20598b c20598b = new C20598b();
            MediaApiRepositoryHolder.INSTANCE.init(c20598b, new C18088c(), new C20597a(), new C0277h(c20598b));
            C9144N c9144n3 = C9144N.f31920h;
            C9190x c9190xM1575g2 = C0911a.m1575g(c9144n3);
            C7858c c7858c3 = C4087Y.f13770a;
            ExecutorC7857b executorC7857b = ExecutorC7857b.f26834b;
            C4101g.m6221c(c9190xM1575g2, executorC7857b, null, new C15601v(c20598b, null), 2);
            m15191k();
            if (m15189i()) {
                C3642u.a aVar2 = new C3642u.a(AudioAnalysisSanitizerWorker.class);
                aVar2.f12397c.add("AudioAnalysisSanitizer");
                C3642u c3642uM5630a = aVar2.m5630a();
                C3870Z c3870zM5949f = C3870Z.m5949f(C10541a.m15193a());
                C19981l.m26524f(c3870zM5949f, "getInstance(...)");
                c3870zM5949f.m5628a("AudioAnalysisSanitizer", EnumC3631j.REPLACE, c3642uM5630a);
            } else {
                EnumC3640s enumC3640s = EnumC3640s.NOT_REQUIRED;
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                EnumC3640s networkType = EnumC3640s.UNMETERED;
                C19981l.m26525g(networkType, "networkType");
                C9564h c9564h = new C9564h(null);
                C3614B.a aVar3 = new C3614B.a(AudioAnalysisSanitizerWorker.class, 3L, TimeUnit.DAYS);
                aVar3.f12396b.f22461j = new C3626e(c9564h, networkType, false, false, false, false, -1L, -1L, C10083v.m14433R0(linkedHashSet));
                aVar3.f12397c.add("AudioAnalysisSanitizer");
                C3614B c3614bM5630a = aVar3.m5630a();
                C3870Z c3870zM5949f2 = C3870Z.m5949f(C10541a.m15193a());
                C19981l.m26524f(c3870zM5949f2, "getInstance(...)");
                c3870zM5949f2.m5952d("AudioAnalysisSanitizer", EnumC3630i.KEEP, c3614bM5630a);
            }
            EnumC3640s enumC3640s2 = EnumC3640s.NOT_REQUIRED;
            LinkedHashSet linkedHashSet2 = new LinkedHashSet();
            EnumC3640s networkType2 = EnumC3640s.UNMETERED;
            C19981l.m26525g(networkType2, "networkType");
            C9564h c9564h2 = new C9564h(null);
            C3614B.a aVar4 = new C3614B.a(AudioAnalysisRefreshWorker.class, 15, TimeUnit.DAYS);
            aVar4.f12396b.f22461j = new C3626e(c9564h2, networkType2, true, false, false, false, -1L, -1L, C10083v.m14433R0(linkedHashSet2));
            aVar4.f12397c.add("AudioAnalysisRefresh");
            C3614B c3614bM5630a2 = aVar4.m5630a();
            C3870Z c3870zM5949f3 = C3870Z.m5949f(C10541a.m15193a());
            C19981l.m26524f(c3870zM5949f3, "getInstance(...)");
            c3870zM5949f3.m5952d("AudioAnalysisRefresh", EnumC3630i.KEEP, c3614bM5630a2);
            AMApplicationObserver aMApplicationObserver3 = this.f38484j;
            if (aMApplicationObserver3 != null && (c9144n = aMApplicationObserver3.f38456b) != null) {
                EmojiProvider.Companion.init$default(EmojiProvider.INSTANCE, C10541a.m15193a(), c9144n, null, 4, null);
            }
            C19412Y.f62180a.getClass();
            if (!((Boolean) C19412Y.m25741j().m25679d(C19412Y.f62197r, Boolean.FALSE)).booleanValue()) {
                C15585s c15585sM19476a = C15585s.f52788c.m19476a();
                C15585s.a auditSource = C15585s.a.ON_CREATE_APP;
                C19981l.m26525g(auditSource, "auditSource");
                c15585sM19476a.m19475f(auditSource, -1L, true);
            }
            C4101g.m6221c(C0911a.m1575g(c9144n3), executorC7857b, null, new C15660z(2, null), 2);
            if (C15564i.m19440w(C10541a.m15193a()) && !this.f38475M) {
                registerActivityLifecycleCallbacks(new C15622w(this));
            }
            C15564i.m19440w(C10541a.m15193a());
            if (C15564i.m19440w(C10541a.m15193a())) {
                C15497H.m19337a("AppleMusicApplication", executorC7857b, new C10556E(2, null));
            }
            C4101g.m6221c(C0911a.m1575g(c9144n3), null, null, new C10531A(this, null), 3);
            if (C0767v.m1394e().m26791a().isLoggedIn()) {
                C4777a.f15977a.getClass();
                if (C4777a.m7054h()) {
                    m15188g();
                }
                PushNotificationsHandler.sendRegistrationToServer(C10541a.m15195c());
            }
            C4101g.m6221c(C4054H.m6143b(), null, null, new C15654x(this, null), 3);
            try {
                m15185c(getFilesDir().getAbsolutePath());
            } catch (IOException e10) {
                e10.printStackTrace();
            }
            C4101g.m6221c(C0911a.m1575g(C9144N.f31920h), null, null, new C10548C(2, null), 3);
        } catch (Exception e11) {
            synchronized (C19965G.f64588a.mo26494b(C18063a.class)) {
                c18063a.f58167a = C18063a.a.Uninitialized;
                Unit unit4 = Unit.f64582a;
                throw e11;
            }
        }
    }

    public final void onEventMainThread(ExplicitSettingsUpdateEvent event) {
        C19981l.m26525g(event, "event");
        boolean z10 = event.f41220a;
        C19388L0.m25700g(z10);
        C15564i.m19412A(C10541a.m15193a(), z10);
    }

    @Override // android.app.Application, android.content.ComponentCallbacks2
    public final void onTrimMemory(int i10) {
        super.onTrimMemory(i10);
        Pair<Long, Long> pairM19469a = C15584r0.m19469a("TrimMemory");
        if (i10 != 20 && i10 != 40) {
            new StringBuilder("LEVEL_").append(i10);
        }
        Object obj = pairM19469a.first;
        Object obj2 = pairM19469a.second;
        Objects.toString(obj);
        Objects.toString(obj2);
    }
}
