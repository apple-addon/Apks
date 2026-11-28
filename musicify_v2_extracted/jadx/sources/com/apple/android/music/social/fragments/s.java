package com.apple.android.music.social.fragments;

import Nj.G;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.social.fragments.SocialProfileRoomFragment$PageContent$1$1$1", f = "SocialProfileRoomFragment.kt", l = {}, m = "invokeSuspend")
public final class s extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SocialProfileRoomFragment f50271a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ N8.q f50272b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f50273c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(SocialProfileRoomFragment socialProfileRoomFragment, N8.q qVar, InterfaceC7000t0 interfaceC7000t0, Continuation continuation) {
        super(2, continuation);
        this.f50271a = socialProfileRoomFragment;
        this.f50272b = qVar;
        this.f50273c = interfaceC7000t0;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new s(this.f50271a, this.f50272b, this.f50273c, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((s) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        p020ai.r.b(obj);
        InterfaceC7000t0 interfaceC7000t0 = this.f50273c;
        if ((((com.apple.android.music.social.viewmodel.c) interfaceC7000t0.getValue()) instanceof com.apple.android.music.social.viewmodel.c.e) || (((com.apple.android.music.social.viewmodel.c) interfaceC7000t0.getValue()) instanceof com.apple.android.music.social.viewmodel.c.a)) {
            int i10 = SocialProfileRoomFragment.f50080c;
            this.f50271a.t1().logPageEventOnce(this.f50272b);
        }
        return Unit.f62964a;
    }
}
