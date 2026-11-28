package com.apple.android.music.social.fragments;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.social.fragments.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.social.fragments.SocialEditProfileFragment$SheetContent$1$1", m24904f = "SocialEditProfileFragment.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C15153c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ SocialEditProfileFragment f51469a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C15153c(SocialEditProfileFragment socialEditProfileFragment, Continuation<? super C15153c> continuation) {
        super(2, continuation);
        this.f51469a = socialEditProfileFragment;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C15153c(this.f51469a, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C15153c) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        this.f51469a.m19136g1().loadEditProfile();
        return Unit.f64582a;
    }
}
