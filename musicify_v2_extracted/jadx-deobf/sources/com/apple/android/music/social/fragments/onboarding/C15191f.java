package com.apple.android.music.social.fragments.onboarding;

import ai.C8541r;
import android.content.Context;
import bi.C10056H;
import com.apple.android.music.common.C11590T0;
import com.apple.android.music.common.EnumC11592U0;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.metrics.EnumC13331b;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: com.apple.android.music.social.fragments.onboarding.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.social.fragments.onboarding.FollowFriendsStepFragment$SheetContent$3$1", m24904f = "FollowFriendsStepFragment.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C15191f extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Context f51558a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC21222a<Unit> f51559b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC25623t0 f51560c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC25623t0<Boolean> f51561d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceC25623t0<Boolean> f51562e;

    /* JADX INFO: renamed from: com.apple.android.music.social.fragments.onboarding.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f51563a;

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
            f51563a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C15191f(Context context, InterfaceC21222a interfaceC21222a, InterfaceC25623t0 interfaceC25623t0, InterfaceC25623t0 interfaceC25623t1, InterfaceC25623t0 interfaceC25623t2, Continuation continuation) {
        super(2, continuation);
        this.f51558a = context;
        this.f51559b = interfaceC21222a;
        this.f51560c = interfaceC25623t0;
        this.f51561d = interfaceC25623t1;
        this.f51562e = interfaceC25623t2;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C15191f(this.f51558a, this.f51559b, this.f51560c, this.f51561d, this.f51562e, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C15191f) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        C11590T0 c11590t0 = (C11590T0) this.f51560c.getValue();
        EnumC11592U0 enumC11592U0 = c11590t0 != null ? c11590t0.f41890a : null;
        int i10 = enumC11592U0 == null ? -1 : a.f51563a[enumC11592U0.ordinal()];
        if (i10 != -1) {
            InterfaceC25623t0<Boolean> interfaceC25623t0 = this.f51561d;
            if (i10 == 1) {
                FollowFriendsStepFragment.m19146g1(interfaceC25623t0, true);
            } else if (i10 != 2) {
                FollowFriendsStepFragment.m19146g1(interfaceC25623t0, false);
                this.f51562e.setValue(Boolean.TRUE);
            } else {
                FollowFriendsStepFragment.m19146g1(interfaceC25623t0, false);
                EnumC13331b.m16921t(this.f51558a, ClickEvent.ClickTargetType.GridItemButton, ClickEvent.ClickActionType.NAVIGATE, "socialOnboardingFollowFriends", null, null, C10056H.m14323r(new Pair("action", "Continue")));
                this.f51559b.invoke();
            }
        }
        return Unit.f64582a;
    }
}
