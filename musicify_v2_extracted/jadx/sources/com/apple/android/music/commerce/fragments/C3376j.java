package com.apple.android.music.commerce.fragments;

import android.view.View;
import com.apple.android.music.commerce.model.FuseSkuDetailsResponse;
import com.apple.android.music.commerce.model.UpdateUnidaysStatusResponse;
import com.apple.android.music.common.views.CustomTextButton;
import com.apple.android.music.figarometrics.events.ClickEvent;
import java.util.Objects;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.commerce.fragments.GoogleWelcomeUpsellFragment$loadStudentReverifiedPage$1", f = "GoogleWelcomeUpsellFragment.kt", l = {85, 89}, m = "invokeSuspend")
public final class C3376j extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f40248a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ GoogleWelcomeUpsellFragment f40249b;

    /* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.j$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.commerce.fragments.GoogleWelcomeUpsellFragment$loadStudentReverifiedPage$1$1", f = "GoogleWelcomeUpsellFragment.kt", l = {}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ GoogleWelcomeUpsellFragment f40250a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ UpdateUnidaysStatusResponse f40251b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(GoogleWelcomeUpsellFragment googleWelcomeUpsellFragment, UpdateUnidaysStatusResponse updateUnidaysStatusResponse, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f40250a = googleWelcomeUpsellFragment;
            this.f40251b = updateUnidaysStatusResponse;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f40250a, this.f40251b, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            p020ai.r.b(obj);
            final GoogleWelcomeUpsellFragment googleWelcomeUpsellFragment = this.f40250a;
            googleWelcomeUpsellFragment.showLoader(false, false);
            googleWelcomeUpsellFragment.p1(new FuseSkuDetailsResponse());
            CustomTextButton customTextButton = googleWelcomeUpsellFragment.f40072Q;
            if (customTextButton != null) {
                customTextButton.setOnClickListener(new View.OnClickListener() { // from class: com.apple.android.music.commerce.fragments.i
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        com.apple.android.music.metrics.b.t(view.getContext(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.NAVIGATE, "KeepListening", null, null, null);
                        AbstractC3382p.d1(googleWelcomeUpsellFragment, 3);
                    }
                });
            }
            Thread.currentThread().getName();
            Objects.toString(this.f40251b);
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3376j(GoogleWelcomeUpsellFragment googleWelcomeUpsellFragment, Continuation<? super C3376j> continuation) {
        super(2, continuation);
        this.f40249b = googleWelcomeUpsellFragment;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C3376j(this.f40249b, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((C3376j) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x006e, code lost:
    
        if (Nj.C1699g.f(r1, r3, r8) == r0) goto L18;
     */
    @Override // p150gi.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r8.f40248a
            r2 = 2
            r3 = 1
            com.apple.android.music.commerce.fragments.GoogleWelcomeUpsellFragment r4 = r8.f40249b
            if (r1 == 0) goto L1e
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            p020ai.r.b(r9)
            goto L71
        L12:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L1a:
            p020ai.r.b(r9)
            goto L50
        L1e:
            p020ai.r.b(r9)
            java.util.HashMap r9 = new java.util.HashMap
            r9.<init>()
            java.lang.String r1 = "x-android-apple-music-source"
            java.lang.String r5 = "GooglePlay"
            r9.put(r1, r5)
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r1 = r4.q1()
            com.apple.android.music.commerce.billing.viewmodel.WelcomeUpsellViewModel r5 = r4.n1()
            java.util.HashMap r5 = r5.getParams()
            if (r5 == 0) goto L45
            java.lang.String r6 = "type"
            java.lang.String r7 = "1"
            java.lang.Object r6 = r5.put(r6, r7)
            java.lang.String r6 = (java.lang.String) r6
        L45:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            r8.f40248a = r3
            java.lang.Object r9 = r1.updateUnidaysStatus(r9, r5, r8)
            if (r9 != r0) goto L50
            goto L70
        L50:
            com.apple.android.music.commerce.model.UpdateUnidaysStatusResponse r9 = (com.apple.android.music.commerce.model.UpdateUnidaysStatusResponse) r9
            java.lang.String r1 = r4.f40071M
            java.lang.Thread r1 = java.lang.Thread.currentThread()
            r1.getName()
            java.util.Objects.toString(r9)
            Xj.c r1 = Nj.Y.f13596a
            Oj.e r1 = Uj.q.f22955a
            com.apple.android.music.commerce.fragments.j$a r3 = new com.apple.android.music.commerce.fragments.j$a
            r5 = 0
            r3.<init>(r4, r9, r5)
            r8.f40248a = r2
            java.lang.Object r8 = Nj.C1699g.f(r1, r3, r8)
            if (r8 != r0) goto L71
        L70:
            return r0
        L71:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.commerce.fragments.C3376j.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
