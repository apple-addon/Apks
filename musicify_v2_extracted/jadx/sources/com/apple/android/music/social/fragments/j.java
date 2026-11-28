package com.apple.android.music.social.fragments;

import Nj.G;
import com.apple.android.music.common.T0;
import com.apple.android.music.common.U0;
import com.apple.android.music.storeapi.model.UserProfile;
import com.apple.android.music.storeapi.model.UserProfileImage;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.social.fragments.SocialPrivacyConsentFragment$SheetContent$2$1", f = "SocialPrivacyConsentFragment.kt", l = {}, m = "invokeSuspend")
public final class j extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f50121a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0<String> f50122b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0<String> f50123c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(InterfaceC7000t0 interfaceC7000t0, InterfaceC7000t0 interfaceC7000t1, InterfaceC7000t0 interfaceC7000t2, Continuation continuation) {
        super(2, continuation);
        this.f50121a = interfaceC7000t0;
        this.f50122b = interfaceC7000t1;
        this.f50123c = interfaceC7000t2;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new j(this.f50121a, this.f50122b, this.f50123c, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((j) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        T0 t9;
        UserProfile userProfile;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        p020ai.r.b(obj);
        InterfaceC7000t0 interfaceC7000t0 = this.f50121a;
        T0 t10 = (T0) interfaceC7000t0.getValue();
        if ((t10 != null ? t10.f40702a : null) == U0.SUCCESS && (t9 = (T0) interfaceC7000t0.getValue()) != null && (userProfile = (UserProfile) t9.f40704c) != null) {
            this.f50122b.setValue(userProfile.getName());
            UserProfileImage profileImage = userProfile.getProfileImage();
            this.f50123c.setValue(profileImage != null ? profileImage.getUrl() : null);
        }
        return Unit.f62964a;
    }
}
