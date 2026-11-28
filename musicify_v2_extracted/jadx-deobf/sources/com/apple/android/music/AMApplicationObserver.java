package com.apple.android.music;

import ai.C8541r;
import android.app.Activity;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.util.Base64;
import android.util.Log;
import android.util.Pair;
import androidx.lifecycle.AbstractC9138H;
import androidx.lifecycle.AbstractC9187u;
import androidx.lifecycle.C9134D;
import androidx.lifecycle.C9144N;
import androidx.lifecycle.C9190x;
import androidx.lifecycle.InterfaceC9129A;
import androidx.lifecycle.InterfaceC9131C;
import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.mediaservices.javanative.common.AndroidMediaServices;
import com.apple.android.music.commerce.billing.viewmodel.GoogleBillingUIInterface;
import com.apple.android.music.common.activity.PlayerActivity;
import com.apple.android.music.common.activity.TopNavigationActivity;
import com.apple.android.music.download.controller.C12357a;
import com.apple.android.music.figarometrics.events.EnterEvent;
import com.apple.android.music.figarometrics.events.ExitEvent;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.medialibrary.C13329b;
import com.apple.android.music.metrics.C13335f;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.playback.preferences.MediaPlaybackPreferences;
import com.apple.android.music.player.fragment.AbstractC13790m;
import com.apple.android.music.player.fragment.PlayerMainFragment;
import com.apple.android.music.pushnotifications.PushNotificationsHandler;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.apple.android.music.storeapi.stores.StoreExtensionsKt;
import com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface;
import com.apple.android.music.typeadapter.AppPermissionsTypeAdapter;
import com.apple.android.music.utils.C15497H;
import com.apple.android.music.utils.C15555f;
import com.apple.android.music.utils.C15564i;
import com.apple.android.music.utils.C15584r0;
import com.apple.android.music.utils.C15585s;
import com.apple.android.music.utils.RunnableC15596x0;
import com.apple.android.music.viewmodel.EnumC15618e;
import com.apple.mediaservices.amsfacade.MetricsClientId;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.google.firebase.messaging.FirebaseMessaging;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19964F;
import kotlin.jvm.internal.C19981l;
import lb.C20307b;
import mc.C20618O;
import p000A.C0001b;
import p006A6.C0076b;
import p017Ah.C0135a;
import p034Bc.C0348a;
import p035Bd.C0354c;
import p041Bj.C0433a;
import p067D1.C0767v;
import p083Dh.InterfaceC0873e;
import p087E.C0911a;
import p094E6.C1002a;
import p1000zh.AbstractC25927m;
import p105Eh.EnumC1101b;
import p112F3.C1255m;
import p118F9.C1369o;
import p136G6.C1569h;
import p136G6.C1570i;
import p136G6.C1571j;
import p149Gj.C1732w;
import p150H.C1787a;
import p167Hh.C1973f;
import p177I6.AbstractC2287V;
import p177I6.C2299l;
import p196J4.C2628S;
import p196J4.C2802w1;
import p253M0.C3586s;
import p270Mh.C3750d;
import p270Mh.C3752f;
import p270Mh.C3753g;
import p270Mh.C3761o;
import p282N8.C3930b;
import p282N8.C3938j;
import p282N8.C3941m;
import p292Nj.C4054H;
import p292Nj.C4059J0;
import p292Nj.C4060K;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4046D;
import p292Nj.InterfaceC4052G;
import p292Nj.InterfaceC4124r0;
import p306Oc.C4446c;
import p311Oh.C4507d;
import p311Oh.C4509f;
import p311Oh.C4518o;
import p324P9.C4589a;
import p324P9.C4594f;
import p347Qb.C4777a;
import p363R6.C5033b;
import p384S6.C5750a;
import p436Uj.C6890q;
import p464W6.C7418a;
import p475Wh.C7482a;
import p487Xa.C7759h;
import p494Xh.C7845a;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p603dc.C18088c;
import p625ei.AbstractC18306a;
import p625ei.InterfaceC18310e;
import p658gc.C18715d;
import p711j9.C19364a;
import p712ja.C19367B;
import p712ja.C19374E0;
import p712ja.C19383J;
import p712ja.C19390M0;
import p712ja.C19391N;
import p712ja.C19402T;
import p712ja.C19403T0;
import p712ja.C19404U;
import p712ja.C19412Y;
import p712ja.C19418a1;
import p712ja.C19422c;
import p712ja.C19439h1;
import p712ja.C19463t0;
import p712ja.C19465u0;
import p725k2.C19647g;
import p803oi.InterfaceC21237p;
import p843r2.C22905f;
import p843r2.C22907h;
import p849r8.C22923a;
import p849r8.C22928f;
import p849r8.C22929g;
import p881t8.C23304e;
import p904v.C23609a;
import p904v.C23610b;
import p911v6.C23671b;
import ua.C23435a;
import ua.C23436b;
import ua.C23437c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class AMApplicationObserver extends BroadcastReceiver implements InterfaceC9129A, Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: h */
    public static boolean f38454h;

    /* JADX INFO: renamed from: a */
    public final Context f38455a;

    /* JADX INFO: renamed from: b */
    public C9144N f38456b;

    /* JADX INFO: renamed from: c */
    public boolean f38457c;

    /* JADX INFO: renamed from: d */
    public boolean f38458d;

    /* JADX INFO: renamed from: e */
    public long f38459e;

    /* JADX INFO: renamed from: f */
    public String f38460f;

    /* JADX INFO: renamed from: g */
    public final C0135a f38461g = new C0135a();

    /* JADX INFO: renamed from: com.apple.android.music.AMApplicationObserver$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10534a extends C3930b {

        /* JADX INFO: renamed from: a */
        public static final C10534a f38462a = new C10534a();

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p282N8.C3930b, p282N8.InterfaceC3945q
        public final String getRefApp() {
            C19964F c19964f = new C19964F();
            c19964f.f64587a = "";
            return (String) c19964f.f64587a;
        }

        @Override // p282N8.C3930b, p282N8.InterfaceC3945q
        public final String getRefUrl() {
            return null;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.AMApplicationObserver$b */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C10535b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f38463a;

        static {
            int[] iArr = new int[AbstractC9187u.a.values().length];
            try {
                iArr[AbstractC9187u.a.ON_CREATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AbstractC9187u.a.ON_STOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AbstractC9187u.a.ON_START.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AbstractC9187u.a.ON_PAUSE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[AbstractC9187u.a.ON_DESTROY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f38463a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.AMApplicationObserver$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.AMApplicationObserver$initiateLoggedInState$1", m24904f = "AMApplicationObserver.kt", m24905l = {C13449BR.warningMessage}, m24906m = "invokeSuspend")
    public static final class C10536c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f38464a;

        public C10536c() {
            throw null;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C10536c(2, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C10536c) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f38464a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C4777a c4777a = C4777a.f15977a;
                this.f38464a = 1;
                c4777a.getClass();
                if (C4777a.m7050d(c4777a, true, this, 2) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.AMApplicationObserver$d */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.AMApplicationObserver$initiateLoggedInState$2", m24904f = "AMApplicationObserver.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class C10537d extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        public C10537d() {
            throw null;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C10537d(2, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C10537d) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            C19465u0.f62547a.getClass();
            if (((Boolean) C19465u0.m25828j().m25679d(C19465u0.f62551e, Boolean.TRUE)).booleanValue()) {
                new RunnableC15596x0().run();
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.AMApplicationObserver$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10538e extends AbstractC18306a implements InterfaceC4046D {
        @Override // p292Nj.InterfaceC4046D
        public final void handleException(InterfaceC18310e interfaceC18310e, Throwable th2) {
            boolean z10 = AMApplicationObserver.f38454h;
            FirebaseCrashlytics firebaseCrashlytics = FirebaseCrashlytics.getInstance();
            if (firebaseCrashlytics != null) {
                firebaseCrashlytics.recordException(th2);
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.AMApplicationObserver$f */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.AMApplicationObserver$onAppCreatedOrForegrounded$2", m24904f = "AMApplicationObserver.kt", m24905l = {C13449BR.isCollaborative, C13449BR.isDarkBackground}, m24906m = "invokeSuspend")
    public static final class C10539f extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f38465a;

        /* JADX INFO: renamed from: com.apple.android.music.AMApplicationObserver$f$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC0873e {

            /* JADX INFO: renamed from: a */
            public static final a<T> f38467a = new a<>();

            @Override // p083Dh.InterfaceC0873e
            public final void accept(Object obj) {
                C23671b contextEvent = (C23671b) obj;
                C19981l.m26525g(contextEvent, "contextEvent");
                SVMediaError sVMediaError = contextEvent.f79157a;
                byte[] bArr = contextEvent.f79158b;
                boolean z10 = AMApplicationObserver.f38454h;
                Objects.toString(sVMediaError);
                if (sVMediaError.code() != SVMediaError.EnumC10513a.NoError || bArr.length == 0) {
                    return;
                }
                int i10 = C13329b.f46653a;
                synchronized (C13329b.class) {
                    AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                    Context contextM15193a = AppleMusicApplication.C10541a.m15193a();
                    try {
                        FileOutputStream fileOutputStreamOpenFileOutput = contextM15193a.openFileOutput("context.tmp", 0);
                        try {
                            fileOutputStreamOpenFileOutput.write(Base64.encode(bArr, 0));
                            Unit unit = Unit.f64582a;
                            fileOutputStreamOpenFileOutput.close();
                            if (!new File(contextM15193a.getFilesDir(), "context.tmp").renameTo(new File(contextM15193a.getFilesDir(), "context"))) {
                                throw new IOException("Failed to rename temp file to context");
                            }
                        } catch (Throwable th2) {
                            try {
                                throw th2;
                            } catch (Throwable th3) {
                                C0354c.m563g(fileOutputStreamOpenFileOutput, th2);
                                throw th3;
                            }
                        }
                    } catch (Exception unused) {
                        contextM15193a.deleteFile("context.tmp");
                    }
                }
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.AMApplicationObserver$f$b */
        /* JADX INFO: compiled from: MusicApp */
        public static final class b<T> implements InterfaceC0873e {

            /* JADX INFO: renamed from: a */
            public static final b<T> f38468a = new b<>();

            @Override // p083Dh.InterfaceC0873e
            public final void accept(Object obj) {
                Throwable it = (Throwable) obj;
                C19981l.m26525g(it, "it");
                C1369o.m2308e();
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.AMApplicationObserver$f$c */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "com.apple.android.music.AMApplicationObserver$onAppCreatedOrForegrounded$2$foregroundCount$1", m24904f = "AMApplicationObserver.kt", m24905l = {}, m24906m = "invokeSuspend")
        public static final class c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Integer>, Object> {
            public c() {
                throw null;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new c(2, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Integer> continuation) {
                return ((c) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                C8541r.m11034b(obj);
                C19422c.f62311a.getClass();
                return new Integer(((Number) C19422c.m25780f().m25679d(C19422c.f62321f, 0)).intValue());
            }
        }

        public C10539f(Continuation<? super C10539f> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AMApplicationObserver.this.new C10539f(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C10539f) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code duplicated, block: B:23:0x0077  */
        /* JADX WARN: Code duplicated, block: B:24:0x0079  */
        /* JADX WARN: Code duplicated, block: B:42:0x00b5  */
        /* JADX WARN: Code duplicated, block: B:44:0x00c2  */
        /* JADX WARN: Code duplicated, block: B:45:0x0107  */
        /* JADX WARN: Code duplicated, block: B:51:0x0084 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0045, code lost:
        
            if (r6 == r0) goto L17;
         */
        /* JADX WARN: Instruction removed from duplicated block: B:45:0x0107, please report this as an issue */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            int i10;
            byte[] bArrDecode;
            MediaLibrary mediaLibraryM15114d0;
            C10503a c10503a;
            AbstractC25927m abstractC25927mM32286e;
            FileInputStream fileInputStreamOpenFileInput;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i11 = this.f38465a;
            if (i11 == 0) {
                C8541r.m11034b(obj);
                AMApplicationObserver aMApplicationObserver = AMApplicationObserver.this;
                this.f38465a = 1;
                if (AMApplicationObserver.m15176a(aMApplicationObserver, this) != enumC18475a) {
                }
                return enumC18475a;
            }
            if (i11 == 1) {
                C8541r.m11034b(obj);
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            int iIntValue = ((Number) obj).intValue();
            if (iIntValue < 3) {
                C19422c.f62311a.getClass();
                C19422c.m25780f().m25683h(C19422c.f62321f, Integer.valueOf(iIntValue + 1));
            }
            Handler handler = new Handler();
            RunnableC12385g runnableC12385g = new RunnableC12385g();
            if (AMApplicationObserver.this.f38455a instanceof PlayerActivity) {
                i10 = 0;
            } else {
                i10 = ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE;
            }
            handler.postDelayed(runnableC12385g, i10);
            int i12 = C13329b.f46653a;
            synchronized (C13329b.class) {
                try {
                    AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                    fileInputStreamOpenFileInput = AppleMusicApplication.C10541a.m15193a().openFileInput("context");
                    try {
                        C19981l.m26522d(fileInputStreamOpenFileInput);
                        bArrDecode = Base64.decode(C1255m.m2182G(fileInputStreamOpenFileInput), 0);
                        fileInputStreamOpenFileInput.close();
                        C19981l.m26522d(bArrDecode);
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            C0354c.m563g(fileInputStreamOpenFileInput, th2);
                            throw th3;
                        }
                    }
                } catch (Exception unused) {
                    bArrDecode = new byte[0];
                }
            }
            mediaLibraryM15114d0 = C10503a.m15114d0();
            if (mediaLibraryM15114d0 != null) {
                AMApplicationObserver.this.getClass();
                c10503a = (C10503a) mediaLibraryM15114d0;
                if (c10503a.isReady()) {
                    SVMediaLibrary.SVMediaLibraryPtr sVMediaLibraryPtr = c10503a.f38371g;
                    C2299l c2299l = new C2299l(((AtomicInteger) c10503a.f38369e.f3199a).getAndIncrement(), "l", c10503a);
                    c2299l.f7400f = sVMediaLibraryPtr;
                    c2299l.f7401g = bArrDecode;
                    ExecutorService executorService = AbstractC2287V.f7345e;
                    C4518o c4518o = C7482a.f25397a;
                    C3761o c3761oM32296l = c2299l.m32296l(new C4507d(executorService));
                    C1002a c1002a = c10503a.f38368d;
                    abstractC25927mM32286e = new C3753g(new C3750d(new C3752f(c3761oM32296l, new C1570i(c2299l, c1002a)), new C1569h(c2299l, c1002a)), new C1571j(c2299l, c1002a));
                } else {
                    abstractC25927mM32286e = AbstractC25927m.m32286e(new C0076b("checkContext error, state = " + c10503a.f38372h));
                }
                abstractC25927mM32286e.m32295j(a.f38467a, b.f38468a);
            }
            return Unit.f64582a;
            C4777a.f15977a.getClass();
            if (C4777a.m7054h()) {
                C7858c c7858c = C4087Y.f13770a;
                ExecutorC7857b executorC7857b = ExecutorC7857b.f26834b;
                c cVar = new c(2, null);
                this.f38465a = 2;
                obj = C4101g.m6224f(executorC7857b, cVar, this);
            }
            Handler handler2 = new Handler();
            RunnableC12385g runnableC12385g2 = new RunnableC12385g();
            if (AMApplicationObserver.this.f38455a instanceof PlayerActivity) {
                i10 = 0;
            } else {
                i10 = ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE;
            }
            handler2.postDelayed(runnableC12385g2, i10);
            int i13 = C13329b.f46653a;
            synchronized (C13329b.class) {
                AppleMusicApplication appleMusicApplication2 = AppleMusicApplication.f38470Q;
                fileInputStreamOpenFileInput = AppleMusicApplication.C10541a.m15193a().openFileInput("context");
                C19981l.m26522d(fileInputStreamOpenFileInput);
                bArrDecode = Base64.decode(C1255m.m2182G(fileInputStreamOpenFileInput), 0);
                fileInputStreamOpenFileInput.close();
                C19981l.m26522d(bArrDecode);
                mediaLibraryM15114d0 = C10503a.m15114d0();
                if (mediaLibraryM15114d0 != null) {
                    AMApplicationObserver.this.getClass();
                    c10503a = (C10503a) mediaLibraryM15114d0;
                    if (c10503a.isReady()) {
                        SVMediaLibrary.SVMediaLibraryPtr sVMediaLibraryPtr2 = c10503a.f38371g;
                        C2299l c2299l2 = new C2299l(((AtomicInteger) c10503a.f38369e.f3199a).getAndIncrement(), "l", c10503a);
                        c2299l2.f7400f = sVMediaLibraryPtr2;
                        c2299l2.f7401g = bArrDecode;
                        ExecutorService executorService2 = AbstractC2287V.f7345e;
                        C4518o c4518o2 = C7482a.f25397a;
                        C3761o c3761oM32296l2 = c2299l2.m32296l(new C4507d(executorService2));
                        C1002a c1002a2 = c10503a.f38368d;
                        abstractC25927mM32286e = new C3753g(new C3750d(new C3752f(c3761oM32296l2, new C1570i(c2299l2, c1002a2)), new C1569h(c2299l2, c1002a2)), new C1571j(c2299l2, c1002a2));
                    } else {
                        abstractC25927mM32286e = AbstractC25927m.m32286e(new C0076b("checkContext error, state = " + c10503a.f38372h));
                    }
                    abstractC25927mM32286e.m32295j(a.f38467a, b.f38468a);
                }
                return Unit.f64582a;
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.AMApplicationObserver$g */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.AMApplicationObserver$onReceive$1", m24904f = "AMApplicationObserver.kt", m24905l = {658}, m24906m = "invokeSuspend")
    public static final class C10540g extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f38469a;

        public C10540g() {
            throw null;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C10540g(2, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C10540g) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f38469a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                MediaApiRepositoryHolder.Companion companion = MediaApiRepositoryHolder.INSTANCE;
                this.f38469a = 1;
                if (companion.clear(this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    public AMApplicationObserver(Context context, C9144N c9144n) {
        this.f38455a = context;
        this.f38456b = c9144n;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0098  */
    /* JADX WARN: Code duplicated, block: B:46:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:48:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:51:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:52:0x0102  */
    /* JADX WARN: Code duplicated, block: B:62:0x014c  */
    /* JADX WARN: Code duplicated, block: B:65:0x01de  */
    /* JADX WARN: Code duplicated, block: B:68:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:76:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX INFO: renamed from: a */
    public static final Object m15176a(AMApplicationObserver aMApplicationObserver, AbstractC18775c abstractC18775c) throws Throwable {
        C10655c c10655c;
        boolean z10;
        Context context;
        boolean zM2973E;
        ExecutorC7857b executorC7857b;
        C9144N c9144n;
        AMApplicationObserver aMApplicationObserver2;
        C20307b c20307bM1394e;
        aMApplicationObserver.getClass();
        if (abstractC18775c instanceof C10655c) {
            c10655c = (C10655c) abstractC18775c;
            int i10 = c10655c.f39566e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c10655c.f39566e = i10 - Integer.MIN_VALUE;
            } else {
                c10655c = new C10655c(aMApplicationObserver, abstractC18775c);
            }
        } else {
            c10655c = new C10655c(aMApplicationObserver, abstractC18775c);
        }
        Object objM15179d = c10655c.f39564c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c10655c.f39566e;
        try {
            if (i11 != 0) {
                if (i11 == 1) {
                    aMApplicationObserver = c10655c.f39563b;
                    aMApplicationObserver2 = c10655c.f39562a;
                    C8541r.m11034b(objM15179d);
                } else if (i11 == 2) {
                    aMApplicationObserver = c10655c.f39562a;
                    C8541r.m11034b(objM15179d);
                    C20618O c20618o = C20618O.f66915a;
                    Context context2 = aMApplicationObserver.f38455a;
                    c20618o.getClass();
                    C20618O.m27185p(context2);
                    if (C1787a.m3016b() == null) {
                        C5033b.m7330f("AMApplicationObserver", "Initiate App: Bag Config is null - refetching the bag", false);
                        c20307bM1394e = C0767v.m1394e();
                        c10655c.f39562a = aMApplicationObserver;
                        c10655c.f39563b = null;
                        c10655c.f39566e = 3;
                        if (C20307b.m26789b(c20307bM1394e, null, c10655c, 3) == enumC18475a) {
                            return enumC18475a;
                        }
                    }
                    c10655c.f39562a = aMApplicationObserver;
                    c10655c.f39563b = null;
                    c10655c.f39566e = 4;
                    if (aMApplicationObserver.m15181f(c10655c) == enumC18475a) {
                        return enumC18475a;
                    }
                } else if (i11 == 3) {
                    aMApplicationObserver = c10655c.f39562a;
                    C8541r.m11034b(objM15179d);
                    c10655c.f39562a = aMApplicationObserver;
                    c10655c.f39563b = null;
                    c10655c.f39566e = 4;
                    if (aMApplicationObserver.m15181f(c10655c) == enumC18475a) {
                        return enumC18475a;
                    }
                } else {
                    if (i11 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    aMApplicationObserver = c10655c.f39562a;
                    C8541r.m11034b(objM15179d);
                }
                z10 = aMApplicationObserver.f38458d;
                context = aMApplicationObserver.f38455a;
                if (z10) {
                    if (FirebaseCrashlytics.getInstance().isCrashlyticsCollectionEnabled()) {
                        C4101g.m6221c(C4054H.m6142a(C4087Y.f13770a), null, null, new C12374f(aMApplicationObserver, null), 3);
                    }
                    zM2973E = C1732w.m2973E(C0767v.m1394e().m26799k(), AccountStoreInterface.StoreFrontID.STOREFRONTID_CHINA.getStoreFrontId(), false);
                    if (aMApplicationObserver.f38459e == 0) {
                        C19422c.m25784j(true);
                    } else if ((zM2973E || context.getResources().getBoolean(R.bool.show_whatsnew_china)) && context.getResources().getBoolean(R.bool.version_whats_new_show)) {
                        C19422c.m25784j(false);
                    } else {
                        C19422c.m25784j(true);
                    }
                    new C15555f(context).m19394a();
                    C19383J.f62054a.getClass();
                    C19383J.m25691g().m25683h(C19383J.f62059f, Boolean.TRUE);
                    C4777a.f15977a.getClass();
                    if (C4777a.m7056j()) {
                        FirebaseMessaging.getInstance().getToken().mo9666f(new C2628S(new C3586s(aMApplicationObserver, 3), 5));
                    }
                    C19402T.m25709f(AppPermissionsTypeAdapter.CHROMECAST_APP, null);
                    C19402T.f62131a.getClass();
                    String TAG = C19402T.f62132b;
                    C19981l.m26524f(TAG, "TAG");
                    C7858c c7858c = C4087Y.f13770a;
                    executorC7857b = ExecutorC7857b.f26834b;
                    C15497H.m19337a(TAG, executorC7857b, new C19391N("key_music_user_token", null, null));
                    long millis = TimeUnit.MINUTES.toMillis(2L) + System.currentTimeMillis();
                    long millis2 = TimeUnit.DAYS.toMillis(10L) + System.currentTimeMillis();
                    String.format("showInAppReviewDialog() upgrade, next review date debug: %s , release: %s", Arrays.copyOf(new Object[]{C0433a.m807c(millis), C0433a.m807c(millis2)}, 2));
                    C19422c.f62316c0 = Long.valueOf(millis2);
                    C19422c.f62311a.getClass();
                    C19422c.m25780f().m25683h(C19422c.f62301Q, Long.valueOf(millis2));
                    C15585s c15585sM19476a = C15585s.f52788c.m19476a();
                    C15585s.a auditSource = C15585s.a.ON_APP_UPGRADE;
                    C19981l.m26525g(auditSource, "auditSource");
                    c15585sM19476a.m19475f(auditSource, -1L, true);
                    c9144n = aMApplicationObserver.f38456b;
                    if (c9144n != null) {
                        C4101g.m6221c(C0911a.m1575g(c9144n), executorC7857b.plus(new C12440h(InterfaceC4046D.a.f13735a)), null, new C12443i(2, null), 2);
                    }
                }
                if (C0001b.m7g()) {
                    aMApplicationObserver.m15178c();
                }
                C18715d.m24829d().getClass();
                boolean zM24833h = C18715d.m24833h(context);
                C19465u0.f62572z = Boolean.valueOf(zM24833h);
                C19465u0.f62547a.getClass();
                C19465u0.m25828j().m25683h(C19465u0.f62561o, Boolean.valueOf(zM24833h));
                MediaPlaybackPreferences mediaPlaybackPreferences = MediaPlaybackPreferences.getInstance();
                C19981l.m26524f(mediaPlaybackPreferences, "getInstance(...)");
                mediaPlaybackPreferences.setCellularDataSaverEnabled(zM24833h);
                mediaPlaybackPreferences.setDebugIsBuild(false);
                aMApplicationObserver.f38457c = true;
                return Unit.f64582a;
            }
            C8541r.m11034b(objM15179d);
            c10655c.f39562a = aMApplicationObserver;
            c10655c.f39563b = aMApplicationObserver;
            c10655c.f39566e = 1;
            objM15179d = aMApplicationObserver.m15179d(c10655c);
            if (objM15179d == enumC18475a) {
                return enumC18475a;
            }
            aMApplicationObserver2 = aMApplicationObserver;
            aMApplicationObserver.f38458d = ((Boolean) objM15179d).booleanValue();
            if (aMApplicationObserver2.f38458d) {
                MediaApiRepositoryHolder.Companion companion = MediaApiRepositoryHolder.INSTANCE;
                c10655c.f39562a = aMApplicationObserver2;
                c10655c.f39563b = null;
                c10655c.f39566e = 2;
                if (companion.clear(c10655c) == enumC18475a) {
                    return enumC18475a;
                }
                aMApplicationObserver = aMApplicationObserver2;
                C20618O c20618o2 = C20618O.f66915a;
                Context context3 = aMApplicationObserver.f38455a;
                c20618o2.getClass();
                C20618O.m27185p(context3);
            } else {
                aMApplicationObserver = aMApplicationObserver2;
            }
            if (C1787a.m3016b() == null) {
                C5033b.m7330f("AMApplicationObserver", "Initiate App: Bag Config is null - refetching the bag", false);
                c20307bM1394e = C0767v.m1394e();
                c10655c.f39562a = aMApplicationObserver;
                c10655c.f39563b = null;
                c10655c.f39566e = 3;
                if (C20307b.m26789b(c20307bM1394e, null, c10655c, 3) == enumC18475a) {
                    return enumC18475a;
                }
            }
        } catch (Exception unused) {
            C4060K.m6151c(Log.e("AMApplicationObserver", "Failed to get the bag."));
        }
        c10655c.f39562a = aMApplicationObserver;
        c10655c.f39563b = null;
        c10655c.f39566e = 4;
        if (aMApplicationObserver.m15181f(c10655c) == enumC18475a) {
            return enumC18475a;
        }
        z10 = aMApplicationObserver.f38458d;
        context = aMApplicationObserver.f38455a;
        if (z10) {
            if (FirebaseCrashlytics.getInstance().isCrashlyticsCollectionEnabled()) {
                C4101g.m6221c(C4054H.m6142a(C4087Y.f13770a), null, null, new C12374f(aMApplicationObserver, null), 3);
            }
            zM2973E = C1732w.m2973E(C0767v.m1394e().m26799k(), AccountStoreInterface.StoreFrontID.STOREFRONTID_CHINA.getStoreFrontId(), false);
            if (aMApplicationObserver.f38459e == 0) {
                C19422c.m25784j(true);
            } else if (zM2973E) {
                C19422c.m25784j(false);
            } else {
                C19422c.m25784j(false);
            }
            new C15555f(context).m19394a();
            C19383J.f62054a.getClass();
            C19383J.m25691g().m25683h(C19383J.f62059f, Boolean.TRUE);
            C4777a.f15977a.getClass();
            if (C4777a.m7056j()) {
                FirebaseMessaging.getInstance().getToken().mo9666f(new C2628S(new C3586s(aMApplicationObserver, 3), 5));
            }
            C19402T.m25709f(AppPermissionsTypeAdapter.CHROMECAST_APP, null);
            C19402T.f62131a.getClass();
            String TAG2 = C19402T.f62132b;
            C19981l.m26524f(TAG2, "TAG");
            C7858c c7858c2 = C4087Y.f13770a;
            executorC7857b = ExecutorC7857b.f26834b;
            C15497H.m19337a(TAG2, executorC7857b, new C19391N("key_music_user_token", null, null));
            long millis3 = TimeUnit.MINUTES.toMillis(2L) + System.currentTimeMillis();
            long millis4 = TimeUnit.DAYS.toMillis(10L) + System.currentTimeMillis();
            String.format("showInAppReviewDialog() upgrade, next review date debug: %s , release: %s", Arrays.copyOf(new Object[]{C0433a.m807c(millis3), C0433a.m807c(millis4)}, 2));
            C19422c.f62316c0 = Long.valueOf(millis4);
            C19422c.f62311a.getClass();
            C19422c.m25780f().m25683h(C19422c.f62301Q, Long.valueOf(millis4));
            C15585s c15585sM19476a2 = C15585s.f52788c.m19476a();
            C15585s.a auditSource2 = C15585s.a.ON_APP_UPGRADE;
            C19981l.m26525g(auditSource2, "auditSource");
            c15585sM19476a2.m19475f(auditSource2, -1L, true);
            c9144n = aMApplicationObserver.f38456b;
            if (c9144n != null) {
                C4101g.m6221c(C0911a.m1575g(c9144n), executorC7857b.plus(new C12440h(InterfaceC4046D.a.f13735a)), null, new C12443i(2, null), 2);
            }
        }
        if (C0001b.m7g()) {
            aMApplicationObserver.m15178c();
        }
        C18715d.m24829d().getClass();
        boolean zM24833h2 = C18715d.m24833h(context);
        C19465u0.f62572z = Boolean.valueOf(zM24833h2);
        C19465u0.f62547a.getClass();
        C19465u0.m25828j().m25683h(C19465u0.f62561o, Boolean.valueOf(zM24833h2));
        MediaPlaybackPreferences mediaPlaybackPreferences2 = MediaPlaybackPreferences.getInstance();
        C19981l.m26524f(mediaPlaybackPreferences2, "getInstance(...)");
        mediaPlaybackPreferences2.setCellularDataSaverEnabled(zM24833h2);
        mediaPlaybackPreferences2.setDebugIsBuild(false);
        aMApplicationObserver.f38457c = true;
        return Unit.f64582a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX INFO: renamed from: b */
    public final Object m15177b(AbstractC18775c abstractC18775c) throws Throwable {
        C10607a c10607a;
        AMApplicationObserver aMApplicationObserver;
        StringBuilder sb2;
        Context context = this.f38455a;
        if (abstractC18775c instanceof C10607a) {
            c10607a = (C10607a) abstractC18775c;
            int i10 = c10607a.f39443e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c10607a.f39443e = i10 - Integer.MIN_VALUE;
            } else {
                c10607a = new C10607a(this, abstractC18775c);
            }
        } else {
            c10607a = new C10607a(this, abstractC18775c);
        }
        Object obj = c10607a.f39441c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c10607a.f39443e;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            if (C5033b.f17161b != null) {
                return Unit.f64582a;
            }
            StringBuilder sb3 = new StringBuilder();
            C4446c.m6770h();
            String str = Build.BRAND;
            String str2 = Build.MANUFACTURER;
            if (str == null) {
                C19981l.m26522d(str2);
                str = str2;
            }
            sb3.append(str);
            sb3.append(" / ");
            sb3.append(C4446c.m6770h().m26778c());
            sb3.append(" – Android ");
            sb3.append(Build.VERSION.RELEASE);
            try {
                PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
                sb3.append(" – Apple Music Version " + packageInfo.versionName + " / " + packageInfo.getLongVersionCode());
            } catch (PackageManager.NameNotFoundException e10) {
                e10.printStackTrace();
            }
            C7858c c7858c = C4087Y.f13770a;
            ExecutorC7857b executorC7857b = ExecutorC7857b.f26834b;
            C10630b c10630b = new C10630b(2, null);
            c10607a.f39439a = this;
            c10607a.f39440b = sb3;
            c10607a.f39443e = 1;
            Object objM6224f = C4101g.m6224f(executorC7857b, c10630b, c10607a);
            if (objM6224f == enumC18475a) {
                return enumC18475a;
            }
            aMApplicationObserver = this;
            sb2 = sb3;
            obj = objM6224f;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            sb2 = c10607a.f39440b;
            aMApplicationObserver = c10607a.f39439a;
            C8541r.m11034b(obj);
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        String string = sb2.toString();
        if (C5033b.f17161b == null) {
            C5033b.f17161b = new C7418a();
        }
        C5033b.f17162c = string;
        C5033b.f17163d = zBooleanValue;
        C5750a c5750a = new C5750a(aMApplicationObserver.f38455a);
        C7418a c7418a = C5033b.f17161b;
        if (c7418a != null) {
            C4509f c4509f = C7482a.f25399c;
            ((C7845a) c7418a.f25121a).m32280l(c4509f).m32278i(c4509f).mo32274d(c5750a);
        }
        C5033b.m7330f("AMApplicationObserver", "onCreate: AMLog initialization", false);
        return Unit.f64582a;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0018  */
    /* JADX INFO: renamed from: c */
    public final void m15178c() {
        Context context = this.f38455a;
        C19404U.m25730b(context);
        if (this.f38458d) {
            C15564i.m19412A(context, C19404U.m25731c());
            C7858c c7858c = C4087Y.f13770a;
            C15497H.m19337a("AMApplicationObserver", C6890q.f23247a, new C10536c(2, null));
            C19403T0.m25724l(C19403T0.m25721i());
        } else {
            C4777a.f15977a.getClass();
            if (!C4777a.m7054h()) {
                C15564i.m19412A(context, C19404U.m25731c());
                C7858c c7858c2 = C4087Y.f13770a;
                C15497H.m19337a("AMApplicationObserver", C6890q.f23247a, new C10536c(2, null));
                C19403T0.m25724l(C19403T0.m25721i());
            }
        }
        C23437c.f78255d.m29725b();
        MediaPlaybackPreferences mediaPlaybackPreferences = MediaPlaybackPreferences.getInstance();
        if (!mediaPlaybackPreferences.isEqualizerSupportChecked()) {
            AtomicInteger atomicInteger = C23435a.f78251d;
            if (new Intent("android.media.action.DISPLAY_AUDIO_EFFECT_CONTROL_PANEL").resolveActivity(((Context) C4446c.m6770h().m26776a().f2300a).getPackageManager()) == null) {
                C18088c.m24076c(new C23436b(C2802w1.m4655d("No Equalizer support for ", Build.MANUFACTURER, " Model: ", Build.MODEL)));
            }
            mediaPlaybackPreferences.setEqualizerSupportChecked(true);
        }
        PushNotificationsHandler.checkNotificationsSettingsInSync();
        C7858c c7858c3 = C4087Y.f13770a;
        C15497H.m19337a("AMApplicationObserver", ExecutorC7857b.f26834b, new C10537d(2, null));
        C12357a.m16321q(C23304e.f77909b.m29612a());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX INFO: renamed from: d */
    public final Object m15179d(AbstractC18775c abstractC18775c) throws Throwable {
        C12308d c12308d;
        AMApplicationObserver aMApplicationObserver;
        PackageInfo packageInfo;
        Context context = this.f38455a;
        if (abstractC18775c instanceof C12308d) {
            c12308d = (C12308d) abstractC18775c;
            int i10 = c12308d.f44183e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c12308d.f44183e = i10 - Integer.MIN_VALUE;
            } else {
                c12308d = new C12308d(this, abstractC18775c);
            }
        } else {
            c12308d = new C12308d(this, abstractC18775c);
        }
        Object obj = c12308d.f44181c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c12308d.f44183e;
        try {
            if (i11 == 0) {
                C8541r.m11034b(obj);
                PackageInfo packageInfo2 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
                C7858c c7858c = C4087Y.f13770a;
                ExecutorC7857b executorC7857b = ExecutorC7857b.f26834b;
                C12370e c12370e = new C12370e(2, null);
                c12308d.f44179a = this;
                c12308d.f44180b = packageInfo2;
                c12308d.f44183e = 1;
                Object objM6224f = C4101g.m6224f(executorC7857b, c12370e, c12308d);
                if (objM6224f == enumC18475a) {
                    return enumC18475a;
                }
                aMApplicationObserver = this;
                packageInfo = packageInfo2;
                obj = objM6224f;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                packageInfo = c12308d.f44180b;
                aMApplicationObserver = c12308d.f44179a;
                C8541r.m11034b(obj);
            }
            long jLongValue = ((Number) obj).longValue();
            long longVersionCode = packageInfo.getLongVersionCode();
            C5033b.m7330f("AMApplicationObserver", "IsVersionUpgrade:, currentVersion: " + jLongValue + ", incomingVersion: " + longVersionCode, false);
            aMApplicationObserver.f38459e = jLongValue;
            C19422c.f62311a.getClass();
            C19422c.m25780f().m25683h(C19422c.f62325h, Long.valueOf(jLongValue));
            C19422c.m25780f().m25683h(C19422c.f62327i, Long.valueOf(longVersionCode));
            if (longVersionCode <= jLongValue) {
                C19383J.f62054a.getClass();
                C19383J.m25691g().m25683h(C19383J.f62062i, Boolean.FALSE);
                return Boolean.FALSE;
            }
            if (jLongValue > 0) {
                C19383J.f62054a.getClass();
                C19383J.m25691g().m25683h(C19383J.f62062i, Boolean.TRUE);
            }
            return Boolean.TRUE;
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m15180e() {
        if (this.f38457c && !C19439h1.m25786b()) {
            C10534a c10534a = C10534a.f38462a;
            EnumC13331b enumC13331b = EnumC13331b.INSTANCE;
            C3938j.m6044c().m6046d(new EnterEvent(c10534a, null, EnterEvent.EnterType.taskSwitch));
        }
        Context context = (Context) C4446c.m6770h().m26776a().f2300a;
        AbstractC9138H c23609a = context.getPackageManager().hasSystemFeature("android.hardware.type.automotive") ? new C23609a() : new C23610b(context);
        C9144N c9144n = C9144N.f31920h;
        c23609a.observe(c9144n, new AMApplicationObserver$sam$androidx_lifecycle_Observer$0(new C0348a(2)));
        MetricsClientId.INSTANCE.refresh(C0911a.m1575g(c9144n));
        C7858c c7858c = C4087Y.f13770a;
        C4101g.m6221c(C4054H.m6142a(C6890q.f23247a.plus(new C10538e(InterfaceC4046D.a.f13735a))), null, null, new C10539f(null), 3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x006d, code lost:
    
        if (r6.m15177b(r0) == r1) goto L23;
     */
    /* JADX INFO: renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m15181f(AbstractC18775c abstractC18775c) throws Throwable {
        C12560j c12560j;
        if (abstractC18775c instanceof C12560j) {
            c12560j = (C12560j) abstractC18775c;
            int i10 = c12560j.f44809d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c12560j.f44809d = i10 - Integer.MIN_VALUE;
            } else {
                c12560j = new C12560j(this, abstractC18775c);
            }
        } else {
            c12560j = new C12560j(this, abstractC18775c);
        }
        Object objM6224f = c12560j.f44807b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c12560j.f44809d;
        if (i11 != 0) {
            if (i11 == 1) {
                this = c12560j.f44806a;
                C8541r.m11034b(objM6224f);
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(objM6224f);
            }
            return Unit.f64582a;
        }
        C8541r.m11034b(objM6224f);
        C19364a.a.m25672a();
        C7858c c7858c = C4087Y.f13770a;
        ExecutorC7857b executorC7857b = ExecutorC7857b.f26834b;
        C12563k c12563k = new C12563k(2, null);
        c12560j.f44806a = this;
        c12560j.f44809d = 1;
        objM6224f = C4101g.m6224f(executorC7857b, c12563k, c12560j);
        if (objM6224f != enumC18475a) {
        }
        return enumC18475a;
        if (!((Boolean) objM6224f).booleanValue()) {
            FirebaseCrashlytics.getInstance().setCrashlyticsCollectionEnabled(false);
            return Unit.f64582a;
        }
        FirebaseCrashlytics.getInstance().setCrashlyticsCollectionEnabled(true);
        AndroidMediaServices.SVMediaServices.init();
        c12560j.f44806a = null;
        c12560j.f44809d = 2;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0099  */
    @Override // androidx.lifecycle.InterfaceC9129A
    /* JADX INFO: renamed from: i */
    public final void mo205i(InterfaceC9131C interfaceC9131C, AbstractC9187u.a aVar) {
        C9134D c9134d;
        AbstractC9187u.b bVarM12823a = aVar.m12823a();
        aVar.name();
        Objects.toString(bVarM12823a);
        int i10 = C10535b.f38463a[aVar.ordinal()];
        if (i10 == 1) {
            m15180e();
            return;
        }
        if (i10 == 2) {
            C4594f.m6896a(new C4589a(EnumC15618e.APP_BACKGROUND, null));
            Pair<Long, Long> pairM19469a = C15584r0.m19469a("Background");
            Object obj = pairM19469a.first;
            Object obj2 = pairM19469a.second;
            Objects.toString(obj);
            Objects.toString(obj2);
            f38454h = true;
            C22923a.f76564a.getClass();
            InterfaceC4124r0 interfaceC4124r0 = C22923a.f76565b;
            if (interfaceC4124r0 != null) {
                interfaceC4124r0.mo6132a(null);
            }
            C20618O.f66915a.getClass();
            C20618O.m27183l();
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
            AppleMusicApplication.C10541a.m15195c().f38487x.m317d();
            C4059J0 c4059j0 = C7759h.f26475c;
            if (c4059j0 != null) {
                c4059j0.mo6132a(null);
            }
            C1973f c1973f = C7759h.f26477e;
            if (c1973f != null) {
                EnumC1101b.m1809a(c1973f);
            }
            this.f38461g.m317d();
            while (true) {
                LinkedList linkedList = AbstractC13790m.f48078Y;
                if (linkedList.isEmpty()) {
                    break;
                } else {
                    ((SurfaceTexture) linkedList.remove()).release();
                }
            }
            while (true) {
                LinkedList linkedList2 = PlayerMainFragment.f47904k0;
                if (linkedList2.isEmpty()) {
                    break;
                } else {
                    ((SurfaceTexture) linkedList2.remove()).release();
                }
            }
            if (!C19439h1.m25786b()) {
                C10534a c10534a = C10534a.f38462a;
                if (EnumC13331b.m16917p(c10534a).getF50353g0()) {
                    C3938j.m6044c().m6046d(new ExitEvent(c10534a, ExitEvent.ExitType.taskSwitch, null));
                }
            }
            AtomicReference<Boolean> atomicReference = C19439h1.f62415g;
            Boolean bool = Boolean.FALSE;
            atomicReference.set(bool);
            C19439h1.m25787c().m25683h(C19439h1.f62413e, bool);
            EnumC13331b enumC13331b = EnumC13331b.INSTANCE;
            C3938j c3938jM6044c = C3938j.m6044c();
            c3938jM6044c.getClass();
            if (!C3941m.f13464h && !C3941m.f13463g) {
                C3938j.f13444n = true;
                c3938jM6044c.f13447a.submit(c3938jM6044c.f13452f);
            }
            C3938j c3938jM6044c2 = C3938j.m6044c();
            c3938jM6044c2.getClass();
            c3938jM6044c2.f13447a.schedule(c3938jM6044c2.f13453g, 1000L, TimeUnit.MILLISECONDS);
            return;
        }
        if (i10 != 3) {
            if (i10 != 4) {
                if (i10 != 5) {
                    AbstractC9187u.b bVarM12823a2 = aVar.m12823a();
                    aVar.name();
                    Objects.toString(bVarM12823a2);
                    return;
                }
                C9144N c9144n = this.f38456b;
                if (c9144n != null && (c9134d = c9144n.f31926f) != null) {
                    c9134d.mo12772d(this);
                }
                GoogleBillingUIInterface.INSTANCE.getInstance().endConnection();
                this.f38461g.dispose();
                this.f38456b = null;
                return;
            }
            return;
        }
        Pair<Long, Long> pairM19469a2 = C15584r0.m19469a("Foreground");
        Object obj3 = pairM19469a2.first;
        Object obj4 = pairM19469a2.second;
        Objects.toString(obj3);
        Objects.toString(obj4);
        if (f38454h) {
            m15180e();
            f38454h = false;
        } else {
            C13335f.m16940f().f46666q.set(true);
            MetricsClientId metricsClientId = MetricsClientId.INSTANCE;
            if (metricsClientId.getCachedId() == null) {
                metricsClientId.refresh(C0911a.m1575g(C9144N.f31920h));
            }
            if (this.f38458d) {
                StoreExtensionsKt.removeCookieByName(C0767v.m1394e().m26793e(), "itfe");
                C19422c c19422c = C19422c.f62311a;
                C19367B c19367b = C19367B.f61946a;
                Boolean bool2 = Boolean.FALSE;
                C19367B.f61945B = bool2;
                C19367B.m25674b().m25683h(C19367B.f61948c, bool2);
                C19367B.m25674b().m25683h(C19367B.f61947b, bool2);
                C19367B.m25674b().m25683h(C19367B.f61950e, bool2);
                C19367B.m25674b().m25683h(C19367B.f61955j, bool2);
                C19367B.m25674b().m25683h(C19367B.f61971z, bool2);
                C19367B.m25674b().m25683h(C19367B.f61944A, bool2);
                C19367B.m25674b().m25683h(C19367B.f61966u, "Production");
                C19367B.m25674b().m25683h(C19367B.f61968w, bool2);
                C19367B.m25674b().m25683h(C19367B.f61969x, bool2);
                C19367B.m25674b().m25683h(C19367B.f61963r, bool2);
                C19367B.m25674b().m25683h(C19367B.f61954i, bool2);
                C19367B.m25674b().m25683h(C19367B.f61956k, bool2);
                C19367B.m25674b().m25683h(C19367B.f61957l, bool2);
                C19367B.m25674b().m25683h(C19367B.f61960o, "5");
                C19367B.m25674b().m25683h(C19367B.f61962q, bool2);
                C19367B.m25674b().m25683h(C19367B.f61961p, bool2);
                C19367B.m25674b().m25683h(C19367B.f61959n, bool2);
                C19367B.m25674b().m25683h(C19367B.f61970y, bool2);
                C19367B.m25674b().m25683h(C19367B.f61949d, null);
                C19367B.m25674b().m25683h(C19367B.f61964s, C19367B.f61965t);
                C19367B.m25674b().m25683h(C19367B.f61958m, "");
                C19418a1.f62237a.getClass();
                C19418a1.m25769j().m25683h(C19418a1.f62248l, bool2);
                C19422c.f62311a.getClass();
                C19422c.m25780f().m25683h(C19422c.f62298N, bool2);
                C19412Y.f62180a.getClass();
                C19374E0 c19374e0M25741j = C19412Y.m25741j();
                Boolean bool3 = Boolean.TRUE;
                c19374e0M25741j.m25683h(C19412Y.f62183d, bool3);
                C19390M0.f62101a.getClass();
                C19390M0.m25705c().m25683h(C19390M0.f62102b, bool2);
                C19463t0 c19463t0 = C19463t0.f62524a;
                C19463t0.m25817a().m25683h(C19463t0.f62527d, bool3);
                C19412Y.m25741j().m25683h(C19412Y.f62185f, bool2);
                MediaPlaybackPreferences.getInstance().clearDebugPreferences();
            } else {
                C19367B c19367b2 = C19367B.f61946a;
                if (((Boolean) C19367B.m25674b().m25679d(C19367B.f61956k, Boolean.FALSE)).booleanValue()) {
                    StoreExtensionsKt.removeCookieByName(C0767v.m1394e().m26793e(), "itfe");
                    C19422c c19422c2 = C19422c.f62311a;
                    C19367B c19367b3 = C19367B.f61946a;
                    Boolean bool4 = Boolean.FALSE;
                    C19367B.f61945B = bool4;
                    C19367B.m25674b().m25683h(C19367B.f61948c, bool4);
                    C19367B.m25674b().m25683h(C19367B.f61947b, bool4);
                    C19367B.m25674b().m25683h(C19367B.f61950e, bool4);
                    C19367B.m25674b().m25683h(C19367B.f61955j, bool4);
                    C19367B.m25674b().m25683h(C19367B.f61971z, bool4);
                    C19367B.m25674b().m25683h(C19367B.f61944A, bool4);
                    C19367B.m25674b().m25683h(C19367B.f61966u, "Production");
                    C19367B.m25674b().m25683h(C19367B.f61968w, bool4);
                    C19367B.m25674b().m25683h(C19367B.f61969x, bool4);
                    C19367B.m25674b().m25683h(C19367B.f61963r, bool4);
                    C19367B.m25674b().m25683h(C19367B.f61954i, bool4);
                    C19367B.m25674b().m25683h(C19367B.f61956k, bool4);
                    C19367B.m25674b().m25683h(C19367B.f61957l, bool4);
                    C19367B.m25674b().m25683h(C19367B.f61960o, "5");
                    C19367B.m25674b().m25683h(C19367B.f61962q, bool4);
                    C19367B.m25674b().m25683h(C19367B.f61961p, bool4);
                    C19367B.m25674b().m25683h(C19367B.f61959n, bool4);
                    C19367B.m25674b().m25683h(C19367B.f61970y, bool4);
                    C19367B.m25674b().m25683h(C19367B.f61949d, null);
                    C19367B.m25674b().m25683h(C19367B.f61964s, C19367B.f61965t);
                    C19367B.m25674b().m25683h(C19367B.f61958m, "");
                    C19418a1.f62237a.getClass();
                    C19418a1.m25769j().m25683h(C19418a1.f62248l, bool4);
                    C19422c.f62311a.getClass();
                    C19422c.m25780f().m25683h(C19422c.f62298N, bool4);
                    C19412Y.f62180a.getClass();
                    C19374E0 c19374e0M25741j2 = C19412Y.m25741j();
                    Boolean bool5 = Boolean.TRUE;
                    c19374e0M25741j2.m25683h(C19412Y.f62183d, bool5);
                    C19390M0.f62101a.getClass();
                    C19390M0.m25705c().m25683h(C19390M0.f62102b, bool4);
                    C19463t0 c19463t1 = C19463t0.f62524a;
                    C19463t0.m25817a().m25683h(C19463t0.f62527d, bool5);
                    C19412Y.m25741j().m25683h(C19412Y.f62185f, bool4);
                    MediaPlaybackPreferences.getInstance().clearDebugPreferences();
                }
            }
        }
        C22923a c22923a = C22923a.f76564a;
        Context context = this.f38455a;
        c22923a.getClass();
        C19981l.m26525g(context, "context");
        InterfaceC4124r0 interfaceC4124r1 = C22923a.f76565b;
        if (interfaceC4124r1 != null) {
            interfaceC4124r1.mo6132a(null);
        }
        C7858c c7858c = C4087Y.f13770a;
        C22923a.f76565b = C4101g.m6221c(C4054H.m6142a(ExecutorC7857b.f26834b.plus(new C22928f(InterfaceC4046D.a.f13735a))), null, null, new C22929g(context, null), 3);
        C4594f.m6896a(new C4589a(EnumC15618e.APP_FOREGROUND, null));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        C19981l.m26525g(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        C19981l.m26525g(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        C19981l.m26525g(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        C19981l.m26525g(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle outState) {
        C19981l.m26525g(activity, "activity");
        C19981l.m26525g(outState, "outState");
        if (activity instanceof TopNavigationActivity) {
            this.f38460f = Locale.getDefault().toLanguageTag();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        C19981l.m26525g(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        C19981l.m26525g(activity, "activity");
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String str;
        C19981l.m26525g(context, "context");
        C19981l.m26525g(intent, "intent");
        if (!C19981l.m26521c(intent.getAction(), "android.intent.action.LOCALE_CHANGED") || (str = this.f38460f) == null || str.equals(Locale.getDefault().toLanguageTag())) {
            return;
        }
        Locale.getDefault().toLanguageTag();
        C22905f c22905fM29232a = C22905f.f76386b;
        if (Build.VERSION.SDK_INT >= 33) {
            Object systemService = context.getSystemService("locale");
            if (systemService != null) {
                c22905fM29232a = new C22905f(new C22907h(C19647g.m26215a(systemService)));
            }
        } else {
            c22905fM29232a = C22905f.m29232a(Resources.getSystem().getConfiguration().getLocales().toLanguageTags());
        }
        Locale locale = c22905fM29232a.f76387a.f76389a.get(0);
        if (locale != null) {
            locale.toLanguageTag();
        }
        this.f38460f = null;
        C0767v.m1394e().m26792d().reset();
        C9144N c9144n = this.f38456b;
        if (c9144n != null) {
            C9190x c9190xM1575g = C0911a.m1575g(c9144n);
            C7858c c7858c = C4087Y.f13770a;
            C4101g.m6221c(c9190xM1575g, ExecutorC7857b.f26834b, null, new C10540g(2, null), 2);
        }
        C20618O.f66915a.getClass();
        C20618O.m27185p(context);
    }
}
