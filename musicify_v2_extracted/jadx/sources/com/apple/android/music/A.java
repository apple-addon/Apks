package com.apple.android.music;

import Qj.InterfaceC1833h;
import android.util.Log;
import com.apple.android.music.playback.preferences.MediaPlaybackPreferences;
import com.apple.android.music.pushnotifications.PushNotificationsHandler;
import com.apple.android.music.storeapi.model.Account;
import com.apple.android.music.utils.C4153i;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p202ja.C5107c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.AppleMusicApplication$onStoreApiInitialization$4", f = "AppleMusicApplication.kt", l = {582}, m = "invokeSuspend")
public final class A extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f37836a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AppleMusicApplication f37837b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AppleMusicApplication f37838a;

        /* JADX INFO: renamed from: com.apple.android.music.A$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class C0460a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f37839a;

            static {
                int[] iArr = new int[com.apple.android.music.viewmodel.e.values().length];
                try {
                    iArr[com.apple.android.music.viewmodel.e.ACCOUNT_CHANGE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[com.apple.android.music.viewmodel.e.SUBSCRIPTION_STATUS_CHANGED.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[com.apple.android.music.viewmodel.e.AGE_VERIFICATION_EXPIRATION_DATE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[com.apple.android.music.viewmodel.e.STORE_FRONT_UPDATE.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                f37839a = iArr;
            }
        }

        public a(AppleMusicApplication appleMusicApplication) {
            this.f37838a = appleMusicApplication;
        }

        @Override // Qj.InterfaceC1833h
        public final Object emit(Object obj, Continuation continuation) throws Throwable {
            Object objJ;
            P9.a aVar = (P9.a) obj;
            int i10 = C0460a.f37839a[aVar.f15327a.ordinal()];
            AppleMusicApplication appleMusicApplication = this.f37838a;
            if (i10 == 1) {
                if (A.b.g()) {
                    AMApplicationObserver aMApplicationObserver = appleMusicApplication.f37887j;
                    kotlin.jvm.internal.l.d(aMApplicationObserver);
                    aMApplicationObserver.c();
                    PushNotificationsHandler.enqueueRestoreInappNotificationsJob();
                    U9.d.b();
                    U9.d.b();
                    AppleMusicApplication appleMusicApplication2 = AppleMusicApplication.f37873Q;
                    PushNotificationsHandler.sendRegistrationToServer(AppleMusicApplication.a.a());
                    p202ja.a1.l("cip_code_engagementCheckInProgress");
                    Account accountActiveAccount = D1.v.e().a().activeAccount();
                    String storeFront = accountActiveAccount != null ? accountActiveAccount.getStoreFront() : null;
                    if (!kotlin.jvm.internal.l.c(storeFront, appleMusicApplication.f37883e)) {
                        P9.f.a(new P9.a(com.apple.android.music.viewmodel.e.STORE_FRONT_UPDATE, null));
                        C5107c.f60731a.getClass();
                        C5107c.f().h(C5107c.f60755r, storeFront);
                    }
                    objJ = Unit.f62964a;
                } else {
                    AppleMusicApplication appleMusicApplication3 = AppleMusicApplication.f37873Q;
                    objJ = appleMusicApplication.j(continuation);
                    if (objJ != p129fi.a.COROUTINE_SUSPENDED) {
                        objJ = Unit.f62964a;
                    }
                }
                return objJ == p129fi.a.COROUTINE_SUSPENDED ? objJ : Unit.f62964a;
            }
            if (i10 == 2) {
                Object objB = AppleMusicApplication.b(appleMusicApplication, aVar, continuation);
                return objB == p129fi.a.COROUTINE_SUSPENDED ? objB : Unit.f62964a;
            }
            if (i10 == 3) {
                MediaPlaybackPreferences mediaPlaybackPreferences = MediaPlaybackPreferences.getInstance();
                Object obj2 = aVar.f15328b;
                Long l = obj2 instanceof Long ? (Long) obj2 : null;
                mediaPlaybackPreferences.setAgeVerificationExpirationDate(l != null ? l.longValue() : 0L);
                AppleMusicApplication appleMusicApplication4 = AppleMusicApplication.f37873Q;
                boolean zC = p202ja.U.c();
                boolean zB = p202ja.U.b(AppleMusicApplication.a.a());
                if (zC != zB) {
                    C4153i.A(AppleMusicApplication.a.a(), zB);
                }
            } else if (i10 != 4) {
                AppleMusicApplication appleMusicApplication5 = AppleMusicApplication.f37873Q;
                Nj.K.c(Log.w("AppleMusicApplication", "Unhandled filtered appEvent: " + aVar.f15327a));
            } else {
                AppleMusicApplication appleMusicApplication6 = AppleMusicApplication.f37873Q;
                boolean zC2 = p202ja.U.c();
                boolean zB2 = p202ja.U.b(AppleMusicApplication.a.a());
                if (zC2 != zB2) {
                    C4153i.A(AppleMusicApplication.a.a(), zB2);
                }
            }
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A(AppleMusicApplication appleMusicApplication, Continuation<? super A> continuation) {
        super(2, continuation);
        this.f37837b = appleMusicApplication;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new A(this.f37837b, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((A) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f37836a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            P9.f.f15333a.getClass();
            Qj.k0 k0Var = P9.f.f15342j;
            a aVar2 = new a(this.f37837b);
            this.f37836a = 1;
            Object objCollect = k0Var.f16132a.collect(new B(aVar2), this);
            if (objCollect != aVar) {
                objCollect = Unit.f62964a;
            }
            if (objCollect == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
        }
        return Unit.f62964a;
    }
}
