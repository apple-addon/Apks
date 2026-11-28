package com.apple.android.music.common;

import ai.C8541r;
import com.apple.mediaservices.amsfacade.AmsApi;
import com.apple.mediaservices.amsfacade.AmsApiKt;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.common.a0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.common.MainActivity$showPrivacyIfNotAcknowledged$needsPrivacyAcceptance$1", m24904f = "MainActivity.kt", m24905l = {1065}, m24906m = "invokeSuspend")
public final class C11599a0 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Boolean>, Object> {

    /* JADX INFO: renamed from: a */
    public int f41925a;

    public C11599a0() {
        throw null;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C11599a0(2, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Boolean> continuation) {
        return ((C11599a0) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f41925a;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            return obj;
        }
        C8541r.m11034b(obj);
        AmsApi amsApi = AmsApiKt.getAmsApi();
        this.f41925a = 1;
        Object objNeedsPrivacyAcceptance = amsApi.needsPrivacyAcceptance(this);
        return objNeedsPrivacyAcceptance == enumC18475a ? enumC18475a : objNeedsPrivacyAcceptance;
    }
}
