package com.apple.android.music.commerce.fragments;

import ai.C8541r;
import android.view.View;
import com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel;
import com.apple.android.music.commerce.model.FuseSkuDetailsResponse;
import com.apple.android.music.commerce.model.UpdateUnidaysStatusResponse;
import com.apple.android.music.common.views.CustomTextButton;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.metrics.EnumC13331b;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.HashMap;
import java.util.Objects;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.C4087Y;
import p292Nj.InterfaceC4052G;
import p313Oj.AbstractC4538e;
import p436Uj.C6890q;
import p496Xj.C7858c;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.commerce.fragments.GoogleWelcomeUpsellFragment$loadStudentReverifiedPage$1", m24904f = "GoogleWelcomeUpsellFragment.kt", m24905l = {85, 89}, m24906m = "invokeSuspend")
public final class C11388j extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f41431a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ GoogleWelcomeUpsellFragment f41432b;

    /* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.j$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.commerce.fragments.GoogleWelcomeUpsellFragment$loadStudentReverifiedPage$1$1", m24904f = "GoogleWelcomeUpsellFragment.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ GoogleWelcomeUpsellFragment f41433a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ UpdateUnidaysStatusResponse f41434b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(GoogleWelcomeUpsellFragment googleWelcomeUpsellFragment, UpdateUnidaysStatusResponse updateUnidaysStatusResponse, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f41433a = googleWelcomeUpsellFragment;
            this.f41434b = updateUnidaysStatusResponse;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f41433a, this.f41434b, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            final GoogleWelcomeUpsellFragment googleWelcomeUpsellFragment = this.f41433a;
            googleWelcomeUpsellFragment.showLoader(false, false);
            googleWelcomeUpsellFragment.m15722p1(new FuseSkuDetailsResponse());
            CustomTextButton customTextButton = googleWelcomeUpsellFragment.f41252Q;
            if (customTextButton != null) {
                customTextButton.setOnClickListener(new View.OnClickListener() { // from class: com.apple.android.music.commerce.fragments.i
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        EnumC13331b.m16921t(view.getContext(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.NAVIGATE, "KeepListening", null, null, null);
                        AbstractC11394p.m15728d1(googleWelcomeUpsellFragment, 3);
                    }
                });
            }
            Thread.currentThread().getName();
            Objects.toString(this.f41434b);
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11388j(GoogleWelcomeUpsellFragment googleWelcomeUpsellFragment, Continuation<? super C11388j> continuation) {
        super(2, continuation);
        this.f41432b = googleWelcomeUpsellFragment;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C11388j(this.f41432b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C11388j) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x006e, code lost:
    
        if (p292Nj.C4101g.m6224f(r1, r3, r8) == r0) goto L18;
     */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f41431a;
        GoogleWelcomeUpsellFragment googleWelcomeUpsellFragment = this.f41432b;
        if (i10 != 0) {
            if (i10 == 1) {
                C8541r.m11034b(obj);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
        C8541r.m11034b(obj);
        HashMap<String, String> map = new HashMap<>();
        map.put("x-android-apple-music-source", "GooglePlay");
        GoogleBillingViewModel googleBillingViewModelM15687q1 = googleWelcomeUpsellFragment.m15687q1();
        HashMap<String, String> params = googleWelcomeUpsellFragment.m15721n1().getParams();
        if (params != null) {
            params.put("type", "1");
        }
        Unit unit = Unit.f64582a;
        this.f41431a = 1;
        obj = googleBillingViewModelM15687q1.updateUnidaysStatus(map, params, this);
        if (obj != enumC18475a) {
        }
        return enumC18475a;
        UpdateUnidaysStatusResponse updateUnidaysStatusResponse = (UpdateUnidaysStatusResponse) obj;
        String str = googleWelcomeUpsellFragment.f41251M;
        Thread.currentThread().getName();
        Objects.toString(updateUnidaysStatusResponse);
        C7858c c7858c = C4087Y.f13770a;
        AbstractC4538e abstractC4538e = C6890q.f23247a;
        a aVar = new a(googleWelcomeUpsellFragment, updateUnidaysStatusResponse, null);
        this.f41431a = 2;
    }
}
