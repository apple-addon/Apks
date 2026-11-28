package com.apple.android.music.social.fragments;

import ai.C8541r;
import com.apple.android.music.common.C11590T0;
import com.apple.android.music.common.EnumC11592U0;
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

/* JADX INFO: renamed from: com.apple.android.music.social.fragments.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.social.fragments.SocialPrivacyConsentFragment$SheetContent$2$1", m24904f = "SocialPrivacyConsentFragment.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C15160j extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC25623t0 f51492a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC25623t0<String> f51493b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC25623t0<String> f51494c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C15160j(InterfaceC25623t0 interfaceC25623t0, InterfaceC25623t0 interfaceC25623t1, InterfaceC25623t0 interfaceC25623t2, Continuation continuation) {
        super(2, continuation);
        this.f51492a = interfaceC25623t0;
        this.f51493b = interfaceC25623t1;
        this.f51494c = interfaceC25623t2;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C15160j(this.f51492a, this.f51493b, this.f51494c, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C15160j) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        C11590T0 c11590t0;
        UserProfile userProfile;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        InterfaceC25623t0 interfaceC25623t0 = this.f51492a;
        C11590T0 c11590t1 = (C11590T0) interfaceC25623t0.getValue();
        if ((c11590t1 != null ? c11590t1.f41890a : null) == EnumC11592U0.SUCCESS && (c11590t0 = (C11590T0) interfaceC25623t0.getValue()) != null && (userProfile = (UserProfile) c11590t0.f41892c) != null) {
            this.f51493b.setValue(userProfile.getName());
            UserProfileImage profileImage = userProfile.getProfileImage();
            this.f51494c.setValue(profileImage != null ? profileImage.getUrl() : null);
        }
        return Unit.f64582a;
    }
}
