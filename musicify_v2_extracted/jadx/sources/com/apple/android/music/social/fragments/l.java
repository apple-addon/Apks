package com.apple.android.music.social.fragments;

import Nj.G;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.social.fragments.SocialProfileFollowRequestsFragment$onCreateView$2$1$1$1$1", f = "SocialProfileFollowRequestsFragment.kt", l = {}, m = "invokeSuspend")
public final class l extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SocialProfileFollowRequestsFragment f50127a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f50128b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(SocialProfileFollowRequestsFragment socialProfileFollowRequestsFragment, InterfaceC7000t0 interfaceC7000t0, Continuation continuation) {
        super(2, continuation);
        this.f50127a = socialProfileFollowRequestsFragment;
        this.f50128b = interfaceC7000t0;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new l(this.f50127a, this.f50128b, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((l) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        p020ai.r.b(obj);
        if (((com.apple.android.music.social.viewmodel.b) this.f50128b.getValue()) instanceof com.apple.android.music.social.viewmodel.b.d) {
            int i10 = SocialProfileFollowRequestsFragment.f50059b;
            SocialProfileFollowRequestsFragment socialProfileFollowRequestsFragment = this.f50127a;
            socialProfileFollowRequestsFragment.r1().logPageEventOnce(socialProfileFollowRequestsFragment);
        }
        return Unit.f62964a;
    }
}
