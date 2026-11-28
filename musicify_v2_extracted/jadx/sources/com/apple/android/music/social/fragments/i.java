package com.apple.android.music.social.fragments;

import Nj.G;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.social.fragments.SocialPrivacyConsentFragment$SheetContent$1$1", f = "SocialPrivacyConsentFragment.kt", l = {}, m = "invokeSuspend")
public final class i extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SocialPrivacyConsentFragment f50120a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(SocialPrivacyConsentFragment socialPrivacyConsentFragment, Continuation<? super i> continuation) {
        super(2, continuation);
        this.f50120a = socialPrivacyConsentFragment;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new i(this.f50120a, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((i) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        p020ai.r.b(obj);
        this.f50120a.g1().loadUserProfile();
        return Unit.f62964a;
    }
}
