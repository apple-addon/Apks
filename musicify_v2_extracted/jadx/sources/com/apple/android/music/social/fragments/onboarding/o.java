package com.apple.android.music.social.fragments.onboarding;

import Nj.G;
import com.apple.android.music.common.T0;
import com.apple.android.music.common.U0;
import com.apple.android.music.social.viewmodel.ProfileEditViewModel;
import com.apple.android.music.storeapi.model.UserProfile;
import com.apple.android.music.storeapi.model.UserProfileImage;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.social.fragments.onboarding.ProfileSetupStepFragment$SheetContent$3$1", f = "ProfileSetupStepFragment.kt", l = {}, m = "invokeSuspend")
public final class o extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ProfileSetupStepFragment f50223a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f50224b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0<Boolean> f50225c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0<String> f50226d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0<String> f50227e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0<String> f50228f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0<String> f50229g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0<String> f50230h;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f50231a;

        static {
            int[] iArr = new int[U0.values().length];
            try {
                iArr[U0.LOADING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[U0.SUCCESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f50231a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(ProfileSetupStepFragment profileSetupStepFragment, InterfaceC7000t0 interfaceC7000t0, InterfaceC7000t0 interfaceC7000t1, InterfaceC7000t0 interfaceC7000t2, InterfaceC7000t0 interfaceC7000t3, InterfaceC7000t0 interfaceC7000t4, InterfaceC7000t0 interfaceC7000t5, InterfaceC7000t0 interfaceC7000t6, Continuation continuation) {
        super(2, continuation);
        this.f50223a = profileSetupStepFragment;
        this.f50224b = interfaceC7000t0;
        this.f50225c = interfaceC7000t1;
        this.f50226d = interfaceC7000t2;
        this.f50227e = interfaceC7000t3;
        this.f50228f = interfaceC7000t4;
        this.f50229g = interfaceC7000t5;
        this.f50230h = interfaceC7000t6;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new o(this.f50223a, this.f50224b, this.f50225c, this.f50226d, this.f50227e, this.f50228f, this.f50229g, this.f50230h, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((o) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        ProfileEditViewModel.b bVar;
        UserProfile userProfile;
        ProfileEditViewModel.b bVar2;
        String str;
        String url;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        p020ai.r.b(obj);
        InterfaceC7000t0 interfaceC7000t0 = this.f50224b;
        T0 t9 = (T0) interfaceC7000t0.getValue();
        String str2 = null;
        U0 u9 = t9 != null ? t9.f40702a : null;
        int i10 = u9 == null ? -1 : a.f50231a[u9.ordinal()];
        if (i10 != -1) {
            InterfaceC7000t0<Boolean> interfaceC7000t1 = this.f50225c;
            if (i10 == 1) {
                ProfileSetupStepFragment.g1(interfaceC7000t1, true);
            } else if (i10 != 2) {
                ProfileSetupStepFragment.g1(interfaceC7000t1, false);
            } else {
                ProfileSetupStepFragment.g1(interfaceC7000t1, false);
                ProfileSetupStepFragment profileSetupStepFragment = this.f50223a;
                profileSetupStepFragment.e1();
                T0 t10 = (T0) interfaceC7000t0.getValue();
                if (t10 == null || (bVar = (ProfileEditViewModel.b) t10.f40704c) == null || (userProfile = bVar.f50310a) == null) {
                    return Unit.f62964a;
                }
                InterfaceC7000t0<String> interfaceC7000t2 = this.f50226d;
                if (interfaceC7000t2.getValue().length() == 0) {
                    String name = userProfile.getName();
                    if (name == null) {
                        name = "";
                    }
                    interfaceC7000t2.setValue(name);
                    this.f50227e.setValue(userProfile.getName());
                }
                InterfaceC7000t0<String> interfaceC7000t3 = this.f50228f;
                if (interfaceC7000t3.getValue().length() == 0) {
                    String handle = userProfile.getHandle();
                    interfaceC7000t3.setValue(handle != null ? handle : "");
                    this.f50229g.setValue(userProfile.getHandle());
                }
                UserProfileImage profileImage = userProfile.getProfileImage();
                if (profileImage != null && (url = profileImage.getUrl()) != null && url.length() > 0) {
                    str2 = url;
                }
                InterfaceC7000t0<String> interfaceC7000t4 = this.f50230h;
                interfaceC7000t4.setValue(str2);
                profileSetupStepFragment.h1().setImageUrl(interfaceC7000t4.getValue());
                T0 t11 = (T0) interfaceC7000t0.getValue();
                if (t11 != null && (bVar2 = (ProfileEditViewModel.b) t11.f40704c) != null && (str = bVar2.f50311b) != null && interfaceC7000t3.getValue().length() == 0) {
                    interfaceC7000t3.setValue(str);
                }
            }
        }
        return Unit.f62964a;
    }
}
