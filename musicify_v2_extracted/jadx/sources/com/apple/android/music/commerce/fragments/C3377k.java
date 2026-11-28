package com.apple.android.music.commerce.fragments;

import android.content.Intent;
import android.net.Uri;
import com.apple.android.music.playback.BR;
import com.apple.android.music.storeapi.model.responses.SubscriptionStatus;
import com.apple.android.music.storeapi.model.responses.SubscriptionStatusAccount;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.commerce.fragments.GoogleWelcomeUpsellFragment$unidaysReverificationFlow$1", f = "GoogleWelcomeUpsellFragment.kt", l = {BR.isActionDisabled}, m = "invokeSuspend")
public final class C3377k extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f40252a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ GoogleWelcomeUpsellFragment f40253b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3377k(GoogleWelcomeUpsellFragment googleWelcomeUpsellFragment, Continuation<? super C3377k> continuation) {
        super(2, continuation);
        this.f40253b = googleWelcomeUpsellFragment;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C3377k(this.f40253b, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((C3377k) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f40252a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            Qb.a aVar2 = Qb.a.f15781a;
            this.f40252a = 1;
            obj = Qb.a.d(aVar2, false, this, 3);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
        }
        SubscriptionStatus subscriptionStatus = (SubscriptionStatus) obj;
        GoogleWelcomeUpsellFragment googleWelcomeUpsellFragment = this.f40253b;
        String studentVerificationUrl = googleWelcomeUpsellFragment.n1().getStudentVerificationUrl();
        if (studentVerificationUrl != null) {
            Uri.Builder builderAppendQueryParameter = Uri.parse(studentVerificationUrl).buildUpon().appendQueryParameter("urlset", "studentReverification");
            SubscriptionStatusAccount account = subscriptionStatus.getAccount();
            Uri uriBuild = builderAppendQueryParameter.appendQueryParameter("memberId", account != null ? account.getStudentId() : null).build();
            kotlin.jvm.internal.l.f(uriBuild, "build(...)");
            uriBuild.toString();
            googleWelcomeUpsellFragment.requireActivity().startActivity(new Intent("android.intent.action.VIEW", uriBuild));
            AbstractC3382p.d1(googleWelcomeUpsellFragment, 3);
        }
        return Unit.f62964a;
    }
}
