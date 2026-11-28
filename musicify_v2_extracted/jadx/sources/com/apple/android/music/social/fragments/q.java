package com.apple.android.music.social.fragments;

import Nj.G;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.social.fragments.SocialProfileFragment$PageContent$1$1$1", f = "SocialProfileFragment.kt", l = {}, m = "invokeSuspend")
public final class q extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SocialProfileFragment f50267a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ N8.q f50268b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f50269c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(SocialProfileFragment socialProfileFragment, N8.q qVar, InterfaceC7000t0 interfaceC7000t0, Continuation continuation) {
        super(2, continuation);
        this.f50267a = socialProfileFragment;
        this.f50268b = qVar;
        this.f50269c = interfaceC7000t0;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new q(this.f50267a, this.f50268b, this.f50269c, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((q) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        p020ai.r.b(obj);
        if (((p013ab.g) this.f50269c.getValue()) instanceof ab.g.c) {
            int i10 = SocialProfileFragment.f50066g;
            this.f50267a.t1().logPageEventOnce(this.f50268b);
        }
        return Unit.f62964a;
    }
}
