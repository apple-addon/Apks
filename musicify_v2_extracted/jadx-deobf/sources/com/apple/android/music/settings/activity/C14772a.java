package com.apple.android.music.settings.activity;

import ai.C8541r;
import com.apple.android.music.utils.C15500I0;
import com.apple.android.music.utils.StoreLoc;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.Objects;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p087E.C0911a;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p347Qb.C4777a;
import p377S.C5516B0;
import p712ja.C19418a1;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.settings.activity.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.settings.activity.AccountSettingsSubscriptionActivity$initContent$1", m24904f = "AccountSettingsSubscriptionActivity.kt", m24905l = {84, 89, 89}, m24906m = "invokeSuspend")
public final class C14772a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f50484a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AccountSettingsSubscriptionActivity f50485b;

    /* JADX INFO: renamed from: com.apple.android.music.settings.activity.a$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.settings.activity.AccountSettingsSubscriptionActivity$initContent$1$1", m24904f = "AccountSettingsSubscriptionActivity.kt", m24905l = {92}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f50486a;

        public a() {
            throw null;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(2, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f50486a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C4777a c4777a = C4777a.f15977a;
                this.f50486a = 1;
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C14772a(AccountSettingsSubscriptionActivity accountSettingsSubscriptionActivity, Continuation<? super C14772a> continuation) {
        super(2, continuation);
        this.f50485b = accountSettingsSubscriptionActivity;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C14772a(this.f50485b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C14772a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0061  */
    /* JADX WARN: Code duplicated, block: B:28:0x0099  */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0056, code lost:
    
        if (r7 == r0) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0074, code lost:
    
        if (r7 == r0) goto L24;
     */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f50484a;
        AccountSettingsSubscriptionActivity accountSettingsSubscriptionActivity = this.f50485b;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            this.f50484a = 1;
            obj = C15500I0.m19347l(this);
            if (obj != enumC18475a) {
            }
            return enumC18475a;
        }
        if (i10 == 1) {
            C8541r.m11034b(obj);
        } else {
            if (i10 == 2) {
                C8541r.m11034b(obj);
                if (((Boolean) obj).booleanValue()) {
                    C19418a1 c19418a1 = C19418a1.f62237a;
                    this.f50484a = 3;
                    c19418a1.getClass();
                    obj = C19418a1.m25769j().m25680e(C19418a1.f62262z, "", this);
                } else {
                    int i11 = AccountSettingsSubscriptionActivity.f50478U0;
                    accountSettingsSubscriptionActivity.m18959Z0();
                    AccountSettingsSubscriptionActivity.m18958Y0(accountSettingsSubscriptionActivity);
                }
                return Unit.f64582a;
            }
            if (i10 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        if (((CharSequence) obj).length() == 0) {
            int i12 = AccountSettingsSubscriptionActivity.f50478U0;
            C4101g.m6221c(C0911a.m1575g(accountSettingsSubscriptionActivity), null, null, new a(2, null), 3).mo6129G(new C5516B0(accountSettingsSubscriptionActivity, 6));
        } else {
            int i13 = AccountSettingsSubscriptionActivity.f50478U0;
            accountSettingsSubscriptionActivity.m18959Z0();
            AccountSettingsSubscriptionActivity.m18958Y0(accountSettingsSubscriptionActivity);
        }
        return Unit.f64582a;
        int i14 = AccountSettingsSubscriptionActivity.f50478U0;
        Objects.toString((StoreLoc) obj);
        C4777a.f15977a.getClass();
        if (C4777a.m7054h()) {
            C19418a1 c19418a2 = C19418a1.f62237a;
            this.f50484a = 3;
            c19418a2.getClass();
            obj = C19418a1.m25769j().m25680e(C19418a1.f62262z, "", this);
        } else {
            C19418a1 c19418a3 = C19418a1.f62237a;
            this.f50484a = 2;
            c19418a3.getClass();
            obj = C19418a1.m25769j().m25680e(C19418a1.f62244h, Boolean.FALSE, this);
        }
        return enumC18475a;
    }
}
