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

/* JADX INFO: renamed from: com.apple.android.music.social.fragments.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.social.fragments.SocialProfileFollowRequestsFragment$onCreateView$2$1$1$1$1", m24904f = "SocialProfileFollowRequestsFragment.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C15162l extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ SocialProfileFollowRequestsFragment f51498a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC25623t0 f51499b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C15162l(SocialProfileFollowRequestsFragment socialProfileFollowRequestsFragment, InterfaceC25623t0 interfaceC25623t0, Continuation continuation) {
        super(2, continuation);
        this.f51498a = socialProfileFollowRequestsFragment;
        this.f51499b = interfaceC25623t0;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C15162l(this.f51498a, this.f51499b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C15162l) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        if (((AbstractC15303b) this.f51499b.getValue()) instanceof AbstractC15303b.d) {
            int i10 = SocialProfileFollowRequestsFragment.f51430b;
            SocialProfileFollowRequestsFragment socialProfileFollowRequestsFragment = this.f51498a;
            socialProfileFollowRequestsFragment.m19140r1().logPageEventOnce(socialProfileFollowRequestsFragment);
        }
        return Unit.f64582a;
    }
}
