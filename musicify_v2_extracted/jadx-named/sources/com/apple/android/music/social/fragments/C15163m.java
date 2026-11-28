package com.apple.android.music.social.fragments;

import ai.C8541r;
import com.apple.android.music.social.viewmodel.AbstractC15303b;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: com.apple.android.music.social.fragments.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.social.fragments.SocialProfileFollowRequestsFragment$onCreateView$2$1$1$2$1", m24904f = "SocialProfileFollowRequestsFragment.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C15163m extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ SocialProfileFollowRequestsFragment f51500a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC25623t0 f51501b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C15163m(SocialProfileFollowRequestsFragment socialProfileFollowRequestsFragment, InterfaceC25623t0 interfaceC25623t0, Continuation continuation) {
        super(2, continuation);
        this.f51500a = socialProfileFollowRequestsFragment;
        this.f51501b = interfaceC25623t0;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C15163m(this.f51500a, this.f51501b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C15163m) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        if (((AbstractC15303b) this.f51501b.getValue()) instanceof AbstractC15303b.a) {
            this.f51500a.finish();
        }
        return Unit.f64582a;
    }
}
