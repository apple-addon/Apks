package com.apple.android.music.common;

import ai.C8531h;
import ai.C8541r;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel;
import com.apple.android.music.download.controller.C12357a;
import com.apple.android.music.download.controller.DownloadService;
import com.apple.android.music.mli.MLIViewModel;
import com.apple.android.music.model.subscription.MusicStatus;
import com.apple.android.music.navigation.deeplink.C13394b;
import com.apple.android.music.playback.preferences.MediaPlaybackPreferences;
import com.apple.android.music.utils.C15564i;
import com.apple.android.music.viewmodel.EnumC15618e;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p067D1.C0767v;
import p087E.C0911a;
import p262M9.C3671p;
import p292Nj.C4059J0;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p324P9.C4589a;
import p324P9.C4594f;
import p347Qb.C4777a;
import p355Qj.C4873k0;
import p355Qj.InterfaceC4866h;
import p658gc.C18715d;
import p712ja.C19404U;
import p712ja.C19418a1;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.common.X */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.common.MainActivity$setupListeners$3", m24904f = "MainActivity.kt", m24905l = {539}, m24906m = "invokeSuspend")
public final class C11595X extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f41897a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ MainActivity f41898b;

    /* JADX INFO: renamed from: com.apple.android.music.common.X$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC4866h {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ MainActivity f41899a;

        /* JADX INFO: renamed from: com.apple.android.music.common.X$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class C26156a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f41900a;

            static {
                int[] iArr = new int[EnumC15618e.values().length];
                try {
                    iArr[EnumC15618e.ACCOUNT_CHANGE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC15618e.APP_FOREGROUND.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[EnumC15618e.SUBSCRIPTION_STATUS_CHANGED.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[EnumC15618e.NETWORK_AVAILABILITY_CHANGE.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[EnumC15618e.STORE_FRONT_UPDATE.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                f41900a = iArr;
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.common.X$a$b */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "com.apple.android.music.common.MainActivity$setupListeners$3$1", m24904f = "MainActivity.kt", m24905l = {567, 588}, m24906m = "emit")
        public static final class b extends AbstractC18775c {

            /* JADX INFO: renamed from: a */
            public Object f41901a;

            /* JADX INFO: renamed from: b */
            public C4589a f41902b;

            /* JADX INFO: renamed from: c */
            public /* synthetic */ Object f41903c;

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ a<T> f41904d;

            /* JADX INFO: renamed from: e */
            public int f41905e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public b(a<? super T> aVar, Continuation<? super b> continuation) {
                super(continuation);
                this.f41904d = aVar;
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                this.f41903c = obj;
                this.f41905e |= Integer.MIN_VALUE;
                return this.f41904d.emit(null, this);
            }
        }

        public a(MainActivity mainActivity) {
            this.f41899a = mainActivity;
        }

        /* JADX WARN: Code duplicated, block: B:52:0x00ec A[Catch: CancellationException -> 0x0163, Exception -> 0x0166, TryCatch #2 {CancellationException -> 0x0163, Exception -> 0x0166, blocks: (B:13:0x002b, B:18:0x003e, B:50:0x00de, B:52:0x00ec, B:53:0x00f9, B:21:0x0046, B:31:0x0060, B:35:0x006e, B:38:0x0079, B:36:0x0072, B:37:0x0076, B:39:0x007e, B:42:0x00a0, B:44:0x00af, B:45:0x00c1, B:47:0x00cf, B:54:0x0103, B:56:0x0111, B:58:0x0115, B:60:0x011f, B:67:0x0142, B:69:0x014b, B:72:0x0152, B:71:0x014f, B:61:0x0125, B:63:0x012b, B:66:0x0132), top: B:80:0x0020 }] */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Code restructure failed: missing block: B:48:0x00db, code lost:
        
            if (p347Qb.C4777a.m7050d(r9, false, r0, 3) == r1) goto L49;
         */
        @Override // p355Qj.InterfaceC4866h
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object emit(C4589a c4589a, Continuation<? super Unit> continuation) {
            b bVar;
            DownloadService downloadService;
            MainActivity mainActivity;
            if (continuation instanceof b) {
                bVar = (b) continuation;
                int i10 = bVar.f41905e;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    bVar.f41905e = i10 - Integer.MIN_VALUE;
                } else {
                    bVar = new b(this, continuation);
                }
            } else {
                bVar = new b(this, continuation);
            }
            Object obj = bVar.f41903c;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i11 = bVar.f41905e;
            try {
                if (i11 == 0) {
                    C8541r.m11034b(obj);
                    int i12 = C26156a.f41900a[c4589a.f15516a.ordinal()];
                    if (i12 != 1) {
                        if (i12 == 2) {
                            if (C0767v.m1394e().m26791a().isLoggedIn()) {
                                C4777a c4777a = C4777a.f15977a;
                                bVar.f41901a = this;
                                bVar.f41902b = c4589a;
                                bVar.f41905e = 1;
                            }
                            mainActivity = this.f41899a;
                            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                            if (C15564i.m19439v(AppleMusicApplication.C10541a.m15193a())) {
                                ((GoogleBillingViewModel) this.f41899a.f41697i1.getValue()).checkForPendingPanamaTasks(mainActivity);
                            }
                            C4777a.f15977a.getClass();
                            C4777a.m7048b();
                        } else if (i12 == 3) {
                            MediaPlaybackPreferences mediaPlaybackPreferences = MediaPlaybackPreferences.getInstance();
                            C19981l.m26524f(mediaPlaybackPreferences, "getInstance(...)");
                            if (mediaPlaybackPreferences.getSubscriptionStatus() == 0) {
                                C4777a c4777a2 = C4777a.f15977a;
                                MusicStatus musicStatusM25768i = C19418a1.m25768i();
                                c4777a2.getClass();
                                mediaPlaybackPreferences.setSubscriptionStatus(C4777a.m7051e(musicStatusM25768i));
                            }
                        } else if (i12 == 4) {
                            C18715d c18715dM24829d = C18715d.m24829d();
                            MainActivity mainActivity2 = this.f41899a;
                            c18715dM24829d.getClass();
                            boolean zM24831f = C18715d.m24831f(mainActivity2);
                            MainActivity mainActivity3 = this.f41899a;
                            int i13 = MainActivity.f41689n1;
                            MLIViewModel mLIViewModelM15796h1 = mainActivity3.m15796h1();
                            MainActivity mainActivity4 = this.f41899a;
                            bVar.f41901a = c4589a;
                            bVar.f41905e = 2;
                            if (mLIViewModelM15796h1.onNetworkStateChanged(zM24831f, mainActivity4, bVar) == enumC18475a) {
                            }
                        } else if (i12 == 5) {
                            int i14 = MainActivity.f41689n1;
                            int iM19426i = C15564i.m19426i();
                            AtomicReference<Boolean> atomicReference = C19404U.f62155a;
                            if (iM19426i == 0) {
                                C19404U.m25732d(true);
                            } else if (iM19426i == 1 || iM19426i == 2) {
                                C19404U.m25732d(false);
                            } else {
                                C19404U.m25729a();
                            }
                            C19404U.m25729a();
                        }
                        return enumC18475a;
                    }
                    boolean zIsLoggedIn = C0767v.m1394e().m26791a().isLoggedIn();
                    if (zIsLoggedIn) {
                        MainActivity mainActivity5 = this.f41899a;
                        C4059J0 c4059j0 = mainActivity5.f41699k1;
                        if (c4059j0 == null || !c4059j0.isActive()) {
                            mainActivity5.f41699k1 = C4101g.m6221c(C0911a.m1575g(mainActivity5), null, null, new C11822c0(mainActivity5, null), 3);
                        }
                    } else {
                        DownloadService.BinderC12354d binderC12354d = C12357a.f44238c;
                        if (binderC12354d != null && (downloadService = binderC12354d.f44233f.get()) != null) {
                            int i15 = DownloadService.f44213M;
                            downloadService.m16298f();
                        }
                    }
                    this.f41899a.m15801l1();
                    C3671p.f12515f.mo6950e(new C13394b(R.id.action_pop_to_root, null, zIsLoggedIn ? EnumC12179z.HOME : EnumC12179z.NEW, null, false, 26));
                } else if (i11 == 1) {
                    C4589a c4589a2 = bVar.f41902b;
                    this = (a) bVar.f41901a;
                    C8541r.m11034b(obj);
                    mainActivity = this.f41899a;
                    AppleMusicApplication appleMusicApplication2 = AppleMusicApplication.f38470Q;
                    if (C15564i.m19439v(AppleMusicApplication.C10541a.m15193a())) {
                        ((GoogleBillingViewModel) this.f41899a.f41697i1.getValue()).checkForPendingPanamaTasks(mainActivity);
                    }
                    C4777a.f15977a.getClass();
                    C4777a.m7048b();
                } else {
                    if (i11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
            } catch (CancellationException e10) {
                throw e10;
            } catch (Exception unused) {
                int i16 = MainActivity.f41689n1;
                Objects.toString(c4589a.f15516a);
            }
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11595X(MainActivity mainActivity, Continuation<? super C11595X> continuation) {
        super(2, continuation);
        this.f41898b = mainActivity;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C11595X(this.f41898b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C11595X) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f41897a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C4594f.f15522a.getClass();
            C4873k0 c4873k0 = C4594f.f15531j;
            a aVar = new a(this.f41898b);
            this.f41897a = 1;
            if (c4873k0.f16331a.collect(aVar, this) == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        throw new C8531h();
    }
}
