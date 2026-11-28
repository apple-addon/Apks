package com.apple.android.music.social.fragments;

import Nj.G;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.social.fragments.SocialEditProfileFragment$SheetContent$1$1", f = "SocialEditProfileFragment.kt", l = {}, m = "invokeSuspend")
public final class c extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SocialEditProfileFragment f50098a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(SocialEditProfileFragment socialEditProfileFragment, Continuation<? super c> continuation) {
        super(2, continuation);
        this.f50098a = socialEditProfileFragment;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new c(this.f50098a, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((c) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        p020ai.r.b(obj);
        this.f50098a.g1().loadEditProfile();
        return Unit.f62964a;
    }
}
