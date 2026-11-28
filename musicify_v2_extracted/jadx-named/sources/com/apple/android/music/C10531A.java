package com.apple.android.music;

import ai.C8541r;
import android.util.Log;
import com.apple.android.music.playback.preferences.MediaPlaybackPreferences;
import com.apple.android.music.pushnotifications.PushNotificationsHandler;
import com.apple.android.music.storeapi.model.Account;
import com.apple.android.music.utils.C15564i;
import com.apple.android.music.viewmodel.EnumC15618e;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p067D1.C0767v;
import p292Nj.C4060K;
import p292Nj.InterfaceC4052G;
import p324P9.C4589a;
import p324P9.C4594f;
import p355Qj.C4873k0;
import p355Qj.InterfaceC4866h;
import p428U9.C6675d;
import p712ja.C19404U;
import p712ja.C19418a1;
import p712ja.C19422c;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.AppleMusicApplication$onStoreApiInitialization$4", m24904f = "AppleMusicApplication.kt", m24905l = {582}, m24906m = "invokeSuspend")
public final class C10531A extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f38431a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AppleMusicApplication f38432b;

    /* JADX INFO: renamed from: com.apple.android.music.A$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC4866h {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ AppleMusicApplication f38433a;

        /* JADX INFO: renamed from: com.apple.android.music.A$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class C26138a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f38434a;

            static {
                int[] iArr = new int[EnumC15618e.values().length];
                try {
                    iArr[EnumC15618e.ACCOUNT_CHANGE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC15618e.SUBSCRIPTION_STATUS_CHANGED.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[EnumC15618e.AGE_VERIFICATION_EXPIRATION_DATE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[EnumC15618e.STORE_FRONT_UPDATE.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                f38434a = iArr;
            }
        }

        public a(AppleMusicApplication appleMusicApplication) {
            this.f38433a = appleMusicApplication;
        }

        @Override // p355Qj.InterfaceC4866h
        public final Object emit(Object obj, Continuation continuation) throws Throwable {
            Object objM15190j;
            C4589a c4589a = (C4589a) obj;
            int i10 = C26138a.f38434a[c4589a.f15516a.ordinal()];
            AppleMusicApplication appleMusicApplication = this.f38433a;
            if (i10 == 1) {
                if (C0001b.m7g()) {
                    AMApplicationObserver aMApplicationObserver = appleMusicApplication.f38484j;
                    C19981l.m26522d(aMApplicationObserver);
                    aMApplicationObserver.m15178c();
                    PushNotificationsHandler.enqueueRestoreInappNotificationsJob();
                    C6675d.m9037b();
                    C6675d.m9037b();
                    AppleMusicApplication appleMusicApplication2 = AppleMusicApplication.f38470Q;
                    PushNotificationsHandler.sendRegistrationToServer(AppleMusicApplication.C10541a.m15193a());
                    C19418a1.m25771l("cip_code_engagementCheckInProgress");
                    Account accountActiveAccount = C0767v.m1394e().m26791a().activeAccount();
                    String storeFront = accountActiveAccount != null ? accountActiveAccount.getStoreFront() : null;
                    if (!C19981l.m26521c(storeFront, appleMusicApplication.f38480e)) {
                        C4594f.m6896a(new C4589a(EnumC15618e.STORE_FRONT_UPDATE, null));
                        C19422c.f62311a.getClass();
                        C19422c.m25780f().m25683h(C19422c.f62336r, storeFront);
                    }
                    objM15190j = Unit.f64582a;
                } else {
                    AppleMusicApplication appleMusicApplication3 = AppleMusicApplication.f38470Q;
                    objM15190j = appleMusicApplication.m15190j(continuation);
                    if (objM15190j != EnumC18475a.COROUTINE_SUSPENDED) {
                        objM15190j = Unit.f64582a;
                    }
                }
                return objM15190j == EnumC18475a.COROUTINE_SUSPENDED ? objM15190j : Unit.f64582a;
            }
            if (i10 == 2) {
                Object objM15182b = AppleMusicApplication.m15182b(appleMusicApplication, c4589a, continuation);
                return objM15182b == EnumC18475a.COROUTINE_SUSPENDED ? objM15182b : Unit.f64582a;
            }
            if (i10 == 3) {
                MediaPlaybackPreferences mediaPlaybackPreferences = MediaPlaybackPreferences.getInstance();
                Object obj2 = c4589a.f15517b;
                Long l = obj2 instanceof Long ? (Long) obj2 : null;
                mediaPlaybackPreferences.setAgeVerificationExpirationDate(l != null ? l.longValue() : 0L);
                AppleMusicApplication appleMusicApplication4 = AppleMusicApplication.f38470Q;
                boolean zM25731c = C19404U.m25731c();
                boolean zM25730b = C19404U.m25730b(AppleMusicApplication.C10541a.m15193a());
                if (zM25731c != zM25730b) {
                    C15564i.m19412A(AppleMusicApplication.C10541a.m15193a(), zM25730b);
                }
            } else if (i10 != 4) {
                AppleMusicApplication appleMusicApplication5 = AppleMusicApplication.f38470Q;
                C4060K.m6151c(Log.w("AppleMusicApplication", "Unhandled filtered appEvent: " + c4589a.f15516a));
            } else {
                AppleMusicApplication appleMusicApplication6 = AppleMusicApplication.f38470Q;
                boolean zM25731c2 = C19404U.m25731c();
                boolean zM25730b2 = C19404U.m25730b(AppleMusicApplication.C10541a.m15193a());
                if (zM25731c2 != zM25730b2) {
                    C15564i.m19412A(AppleMusicApplication.C10541a.m15193a(), zM25730b2);
                }
            }
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10531A(AppleMusicApplication appleMusicApplication, Continuation<? super C10531A> continuation) {
        super(2, continuation);
        this.f38432b = appleMusicApplication;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C10531A(this.f38432b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C10531A) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f38431a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C4594f.f15522a.getClass();
            C4873k0 c4873k0 = C4594f.f15531j;
            a aVar = new a(this.f38432b);
            this.f38431a = 1;
            Object objCollect = c4873k0.f16331a.collect(new C10545B(aVar), this);
            if (objCollect != enumC18475a) {
                objCollect = Unit.f64582a;
            }
            if (objCollect == enumC18475a) {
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
