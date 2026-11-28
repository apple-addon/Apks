package com.apple.android.music.social.fragments.onboarding;

import ai.C8541r;
import android.content.Context;
import android.widget.Toast;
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
import p602db.C18080f;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: com.apple.android.music.social.fragments.onboarding.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.social.fragments.onboarding.ProfileSetupStepFragment$SheetContent$4$1", m24904f = "ProfileSetupStepFragment.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C15201p extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ProfileSetupStepFragment f51603a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Context f51604b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC25623t0 f51605c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC25623t0<Boolean> f51606d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceC25623t0<String> f51607e;

    /* JADX INFO: renamed from: com.apple.android.music.social.fragments.onboarding.p$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f51608a;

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
            try {
                iArr[EnumC11592U0.FAIL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC11592U0.NETWORK_FAIL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f51608a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C15201p(ProfileSetupStepFragment profileSetupStepFragment, Context context, InterfaceC25623t0 interfaceC25623t0, InterfaceC25623t0 interfaceC25623t1, InterfaceC25623t0 interfaceC25623t2, Continuation continuation) {
        super(2, continuation);
        this.f51603a = profileSetupStepFragment;
        this.f51604b = context;
        this.f51605c = interfaceC25623t0;
        this.f51606d = interfaceC25623t1;
        this.f51607e = interfaceC25623t2;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C15201p(this.f51603a, this.f51604b, this.f51605c, this.f51606d, this.f51607e, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C15201p) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        String str;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        InterfaceC25623t0 interfaceC25623t0 = this.f51605c;
        C11590T0 c11590t0 = (C11590T0) interfaceC25623t0.getValue();
        EnumC11592U0 enumC11592U0 = c11590t0 != null ? c11590t0.f41890a : null;
        int i10 = enumC11592U0 == null ? -1 : a.f51608a[enumC11592U0.ordinal()];
        if (i10 != -1) {
            InterfaceC25623t0<Boolean> interfaceC25623t1 = this.f51606d;
            if (i10 == 1) {
                ProfileSetupStepFragment.m19150g1(interfaceC25623t1, true);
            } else if (i10 == 2) {
                ProfileSetupStepFragment.m19150g1(interfaceC25623t1, false);
                ProfileSetupStepFragment profileSetupStepFragment = this.f51603a;
                C3671p.m5699p(C0953M.m1666g(profileSetupStepFragment), R.id.social_onboarding_follow_friends, AbstractC7971e.m10417f1(profileSetupStepFragment), null, null, 12);
            } else if (i10 == 3 || i10 == 4) {
                ProfileSetupStepFragment.m19150g1(interfaceC25623t1, false);
                C11590T0 c11590t1 = (C11590T0) interfaceC25623t0.getValue();
                Object obj2 = c11590t1 != null ? c11590t1.f41892c : null;
                C18080f c18080f = obj2 instanceof C18080f ? (C18080f) obj2 : null;
                Toast.makeText(this.f51604b, c18080f != null ? c18080f.f58219a : R.string.userprofile_update_common_error_onboarding_title, 0).show();
                if (c18080f != null && (str = c18080f.f58220b) != null) {
                    this.f51607e.setValue(str);
                }
            } else {
                ProfileSetupStepFragment.m19150g1(interfaceC25623t1, false);
            }
        }
        return Unit.f64582a;
    }
}
