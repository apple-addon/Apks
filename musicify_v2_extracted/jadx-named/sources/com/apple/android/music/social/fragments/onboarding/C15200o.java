package com.apple.android.music.social.fragments.onboarding;

import ai.C8541r;
import com.apple.android.music.common.C11590T0;
import com.apple.android.music.common.EnumC11592U0;
import com.apple.android.music.social.viewmodel.ProfileEditViewModel;
import com.apple.android.music.storeapi.model.UserProfile;
import com.apple.android.music.storeapi.model.UserProfileImage;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: com.apple.android.music.social.fragments.onboarding.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.social.fragments.onboarding.ProfileSetupStepFragment$SheetContent$3$1", m24904f = "ProfileSetupStepFragment.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C15200o extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ProfileSetupStepFragment f51594a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC25623t0 f51595b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC25623t0<Boolean> f51596c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC25623t0<String> f51597d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceC25623t0<String> f51598e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ InterfaceC25623t0<String> f51599f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ InterfaceC25623t0<String> f51600g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ InterfaceC25623t0<String> f51601h;

    /* JADX INFO: renamed from: com.apple.android.music.social.fragments.onboarding.o$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f51602a;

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
            f51602a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C15200o(ProfileSetupStepFragment profileSetupStepFragment, InterfaceC25623t0 interfaceC25623t0, InterfaceC25623t0 interfaceC25623t1, InterfaceC25623t0 interfaceC25623t2, InterfaceC25623t0 interfaceC25623t3, InterfaceC25623t0 interfaceC25623t4, InterfaceC25623t0 interfaceC25623t5, InterfaceC25623t0 interfaceC25623t6, Continuation continuation) {
        super(2, continuation);
        this.f51594a = profileSetupStepFragment;
        this.f51595b = interfaceC25623t0;
        this.f51596c = interfaceC25623t1;
        this.f51597d = interfaceC25623t2;
        this.f51598e = interfaceC25623t3;
        this.f51599f = interfaceC25623t4;
        this.f51600g = interfaceC25623t5;
        this.f51601h = interfaceC25623t6;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C15200o(this.f51594a, this.f51595b, this.f51596c, this.f51597d, this.f51598e, this.f51599f, this.f51600g, this.f51601h, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C15200o) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        ProfileEditViewModel.C15223b c15223b;
        UserProfile userProfile;
        ProfileEditViewModel.C15223b c15223b2;
        String str;
        String url;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        InterfaceC25623t0 interfaceC25623t0 = this.f51595b;
        C11590T0 c11590t0 = (C11590T0) interfaceC25623t0.getValue();
        String str2 = null;
        EnumC11592U0 enumC11592U0 = c11590t0 != null ? c11590t0.f41890a : null;
        int i10 = enumC11592U0 == null ? -1 : a.f51602a[enumC11592U0.ordinal()];
        if (i10 != -1) {
            InterfaceC25623t0<Boolean> interfaceC25623t1 = this.f51596c;
            if (i10 == 1) {
                ProfileSetupStepFragment.m19150g1(interfaceC25623t1, true);
            } else if (i10 != 2) {
                ProfileSetupStepFragment.m19150g1(interfaceC25623t1, false);
            } else {
                ProfileSetupStepFragment.m19150g1(interfaceC25623t1, false);
                ProfileSetupStepFragment profileSetupStepFragment = this.f51594a;
                profileSetupStepFragment.m10419e1();
                C11590T0 c11590t1 = (C11590T0) interfaceC25623t0.getValue();
                if (c11590t1 == null || (c15223b = (ProfileEditViewModel.C15223b) c11590t1.f41892c) == null || (userProfile = c15223b.f51681a) == null) {
                    return Unit.f64582a;
                }
                InterfaceC25623t0<String> interfaceC25623t2 = this.f51597d;
                if (interfaceC25623t2.getValue().length() == 0) {
                    String name = userProfile.getName();
                    if (name == null) {
                        name = "";
                    }
                    interfaceC25623t2.setValue(name);
                    this.f51598e.setValue(userProfile.getName());
                }
                InterfaceC25623t0<String> interfaceC25623t3 = this.f51599f;
                if (interfaceC25623t3.getValue().length() == 0) {
                    String handle = userProfile.getHandle();
                    interfaceC25623t3.setValue(handle != null ? handle : "");
                    this.f51600g.setValue(userProfile.getHandle());
                }
                UserProfileImage profileImage = userProfile.getProfileImage();
                if (profileImage != null && (url = profileImage.getUrl()) != null && url.length() > 0) {
                    str2 = url;
                }
                InterfaceC25623t0<String> interfaceC25623t4 = this.f51601h;
                interfaceC25623t4.setValue(str2);
                profileSetupStepFragment.m19151h1().setImageUrl(interfaceC25623t4.getValue());
                C11590T0 c11590t2 = (C11590T0) interfaceC25623t0.getValue();
                if (c11590t2 != null && (c15223b2 = (ProfileEditViewModel.C15223b) c11590t2.f41892c) != null && (str = c15223b2.f51682b) != null && interfaceC25623t3.getValue().length() == 0) {
                    interfaceC25623t3.setValue(str);
                }
            }
        }
        return Unit.f64582a;
    }
}
