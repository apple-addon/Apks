package com.apple.android.music.social.fragments.onboarding;

import ai.C8541r;
import com.apple.android.music.R;
import com.apple.android.music.common.C11590T0;
import com.apple.android.music.common.EnumC11592U0;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p089E1.C0953M;
import p262M9.C3671p;
import p292Nj.InterfaceC4052G;
import p508Yb.AbstractC7971e;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: com.apple.android.music.social.fragments.onboarding.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.social.fragments.onboarding.PrivacySetupStepFragment$SheetContent$2$1", m24904f = "PrivacySetupStepFragment.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C15196k extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ PrivacySetupStepFragment f51577a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC25623t0 f51578b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC25623t0<Boolean> f51579c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC25623t0<Boolean> f51580d;

    /* JADX INFO: renamed from: com.apple.android.music.social.fragments.onboarding.k$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f51581a;

        static {
            int[] iArr = new int[EnumC11592U0.values().length];
            try {
                iArr[EnumC11592U0.LOADING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC11592U0.SUCCESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f51581a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C15196k(PrivacySetupStepFragment privacySetupStepFragment, InterfaceC25623t0 interfaceC25623t0, InterfaceC25623t0 interfaceC25623t1, InterfaceC25623t0 interfaceC25623t2, Continuation continuation) {
        super(2, continuation);
        this.f51577a = privacySetupStepFragment;
        this.f51578b = interfaceC25623t0;
        this.f51579c = interfaceC25623t1;
        this.f51580d = interfaceC25623t2;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C15196k(this.f51577a, this.f51578b, this.f51579c, this.f51580d, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C15196k) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        C11590T0 c11590t0 = (C11590T0) this.f51578b.getValue();
        EnumC11592U0 enumC11592U0 = c11590t0 != null ? c11590t0.f41890a : null;
        int i10 = enumC11592U0 == null ? -1 : a.f51581a[enumC11592U0.ordinal()];
        if (i10 != -1) {
            InterfaceC25623t0<Boolean> interfaceC25623t0 = this.f51579c;
            if (i10 == 1) {
                PrivacySetupStepFragment.m19149g1(interfaceC25623t0, true);
            } else if (i10 != 2) {
                PrivacySetupStepFragment.m19149g1(interfaceC25623t0, false);
                this.f51580d.setValue(Boolean.TRUE);
            } else {
                PrivacySetupStepFragment.m19149g1(interfaceC25623t0, false);
                PrivacySetupStepFragment privacySetupStepFragment = this.f51577a;
                C3671p.m5699p(C0953M.m1666g(privacySetupStepFragment), R.id.social_onboarding_share_playlist, AbstractC7971e.m10417f1(privacySetupStepFragment), null, null, 12);
            }
        }
        return Unit.f64582a;
    }
}
