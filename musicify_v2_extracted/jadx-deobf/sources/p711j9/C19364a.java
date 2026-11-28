package p711j9;

import ai.C8541r;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.util.Log;
import com.apple.android.music.AppleMusicApplication;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.Arrays;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p292Nj.C4054H;
import p292Nj.C4076S0;
import p292Nj.C4101g;
import p292Nj.C4108j0;
import p292Nj.InterfaceC4052G;
import p363R6.C5033b;
import p464W6.C7418a;
import p712ja.C19422c;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: j9.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C19364a implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ int f61930c = 0;

    /* JADX INFO: renamed from: a */
    public final Thread.UncaughtExceptionHandler f61931a = Thread.getDefaultUncaughtExceptionHandler();

    /* JADX INFO: renamed from: b */
    public final C4108j0 f61932b;

    /* JADX INFO: renamed from: j9.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static void m25672a() {
            C5033b.m7337m("AppleMusicApplicationCrash", "installHandler");
            if (Thread.getDefaultUncaughtExceptionHandler() instanceof C19364a) {
                return;
            }
            C5033b.m7337m("AppleMusicApplicationCrash", "installHandler - safe");
            Thread.setDefaultUncaughtExceptionHandler(new C19364a());
        }
    }

    /* JADX INFO: renamed from: j9.a$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.log.AppleMusicApplicationCrashHandler$uncaughtException$1", m24904f = "AppleMusicApplicationCrashHandler.kt", m24905l = {33}, m24906m = "invokeSuspend")
    public static final class b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f61933a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ Thread f61935c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ Throwable f61936d;

        /* JADX INFO: renamed from: j9.a$b$a */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "com.apple.android.music.log.AppleMusicApplicationCrashHandler$uncaughtException$1$1", m24904f = "AppleMusicApplicationCrashHandler.kt", m24905l = {36, 49}, m24906m = "invokeSuspend")
        public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Integer>, Object> {

            /* JADX INFO: renamed from: a */
            public int f61937a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ Throwable f61938b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Throwable th2, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f61938b = th2;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f61938b, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Integer> continuation) {
                return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            /* JADX WARN: Code restructure failed: missing block: B:23:0x0084, code lost:
            
                if (r8 == r0) goto L24;
             */
            @Override // gi.AbstractC18773a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i10 = this.f61937a;
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    C19422c c19422c = C19422c.f62311a;
                    this.f61937a = 1;
                    c19422c.getClass();
                    obj = C19422c.m25780f().m25681f(C19422c.f62294J, this);
                    if (obj != enumC18475a) {
                    }
                    return enumC18475a;
                }
                if (i10 == 1) {
                    C8541r.m11034b(obj);
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                C5033b.m7330f(CarrierLinkQueryParameters.ADAM_ID, "After Saving setNewestCrashTime", false);
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(AppleMusicApplication.C10541a.m15193a()).edit();
                editorEdit.putBoolean("key_reset_http_cache_on_next_context_create", true);
                editorEdit.commit();
                return new Integer(C5033b.m7330f(CarrierLinkQueryParameters.ADAM_ID, "After Saving setResetHttpCrashOnNextContextCreate", false));
                Boolean bool = (Boolean) obj;
                if (bool != null ? bool.booleanValue() : true) {
                    C5033b.f17163d = true;
                    Throwable th2 = this.f61938b;
                    C5033b.m7330f(CarrierLinkQueryParameters.ADAM_ID, String.format("Exception: %s\n%s", Arrays.copyOf(new Object[]{th2.toString(), Log.getStackTraceString(th2)}, 2)), true);
                    C5033b.m7330f(CarrierLinkQueryParameters.ADAM_ID, "After Saving setPendingSendLogFile", false);
                }
                C19422c c19422c2 = C19422c.f62311a;
                long jCurrentTimeMillis = System.currentTimeMillis();
                this.f61937a = 2;
                c19422c2.getClass();
                Object objM25682g = C19422c.m25780f().m25682g(C19422c.f62300P, new Long(jCurrentTimeMillis), this);
                if (objM25682g != enumC18475a) {
                    objM25682g = Unit.f64582a;
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Thread thread, Throwable th2, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f61935c = thread;
            this.f61936d = th2;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C19364a.this.new b(this.f61935c, this.f61936d, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            Object objM6183b;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f61933a;
            Thread thread = this.f61935c;
            C19364a c19364a = C19364a.this;
            Throwable th2 = this.f61936d;
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler = c19364a.f61931a;
            try {
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    C5033b.m7330f(CarrierLinkQueryParameters.ADAM_ID, "uncaughtException()", false);
                    a aVar = new a(th2, null);
                    this.f61933a = 1;
                    objM6183b = C4076S0.m6183b(5000L, aVar, this);
                    if (objM6183b == enumC18475a) {
                        return enumC18475a;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                    objM6183b = obj;
                }
                ((Number) objM6183b).intValue();
                C5033b.m7330f(CarrierLinkQueryParameters.ADAM_ID, "Calling UncaughtExceptionHandler.uncaughtException()", false);
                if (uncaughtExceptionHandler != null) {
                }
            } catch (Throwable th3) {
                try {
                    C7418a c7418a = C5033b.f17161b;
                    if (c7418a != null) {
                        c7418a.m9859a(6, CarrierLinkQueryParameters.ADAM_ID, "Error persisting diagnostics state during crash handling", th3, false);
                    }
                } finally {
                    C5033b.m7330f(CarrierLinkQueryParameters.ADAM_ID, "Calling UncaughtExceptionHandler.uncaughtException()", false);
                    if (uncaughtExceptionHandler != null) {
                        uncaughtExceptionHandler.uncaughtException(thread, th2);
                    }
                    C5033b.m7330f(CarrierLinkQueryParameters.ADAM_ID, "After Saving uncaughtException", false);
                }
            }
            return Unit.f64582a;
        }
    }

    public C19364a() {
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        C19981l.m26524f(executorServiceNewSingleThreadExecutor, "newSingleThreadExecutor(...)");
        this.f61932b = new C4108j0(executorServiceNewSingleThreadExecutor);
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread t9, Throwable e10) {
        C19981l.m26525g(t9, "t");
        C19981l.m26525g(e10, "e");
        C4101g.m6221c(C4054H.m6142a(this.f61932b), null, null, new b(t9, e10, null), 3);
    }
}
