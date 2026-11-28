package com.apple.android.music.commerce.fragments;

import ai.C8541r;
import android.content.Intent;
import android.net.Uri;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.storeapi.model.responses.SubscriptionStatus;
import com.apple.android.music.storeapi.model.responses.SubscriptionStatusAccount;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p292Nj.InterfaceC4052G;
import p347Qb.C4777a;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.commerce.fragments.GoogleWelcomeUpsellFragment$unidaysReverificationFlow$1", m24904f = "GoogleWelcomeUpsellFragment.kt", m24905l = {C13449BR.isActionDisabled}, m24906m = "invokeSuspend")
public final class C11389k extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f41435a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ GoogleWelcomeUpsellFragment f41436b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11389k(GoogleWelcomeUpsellFragment googleWelcomeUpsellFragment, Continuation<? super C11389k> continuation) {
        super(2, continuation);
        this.f41436b = googleWelcomeUpsellFragment;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C11389k(this.f41436b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C11389k) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f41435a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C4777a c4777a = C4777a.f15977a;
            this.f41435a = 1;
            obj = C4777a.m7050d(c4777a, false, this, 3);
            if (obj == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        SubscriptionStatus subscriptionStatus = (SubscriptionStatus) obj;
        GoogleWelcomeUpsellFragment googleWelcomeUpsellFragment = this.f41436b;
        String studentVerificationUrl = googleWelcomeUpsellFragment.m15721n1().getStudentVerificationUrl();
        if (studentVerificationUrl != null) {
            Uri.Builder builderAppendQueryParameter = Uri.parse(studentVerificationUrl).buildUpon().appendQueryParameter("urlset", "studentReverification");
            SubscriptionStatusAccount account = subscriptionStatus.getAccount();
            Uri uriBuild = builderAppendQueryParameter.appendQueryParameter("memberId", account != null ? account.getStudentId() : null).build();
            C19981l.m26524f(uriBuild, "build(...)");
            uriBuild.toString();
            googleWelcomeUpsellFragment.requireActivity().startActivity(new Intent("android.intent.action.VIEW", uriBuild));
            AbstractC11394p.m15728d1(googleWelcomeUpsellFragment, 3);
        }
        return Unit.f64582a;
    }
}
