package com.apple.android.music.social.fragments;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.social.fragments.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.social.fragments.SocialPrivacyConsentFragment$SheetContent$1$1", m24904f = "SocialPrivacyConsentFragment.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C15159i extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ SocialPrivacyConsentFragment f51491a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C15159i(SocialPrivacyConsentFragment socialPrivacyConsentFragment, Continuation<? super C15159i> continuation) {
        super(2, continuation);
        this.f51491a = socialPrivacyConsentFragment;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C15159i(this.f51491a, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C15159i) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        this.f51491a.m19139g1().loadUserProfile();
        return Unit.f64582a;
    }
}
