package com.apple.android.music.common;

import com.apple.mediaservices.amsfacade.AmsApi;
import com.apple.mediaservices.amsfacade.AmsApiKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: com.apple.android.music.common.a0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.common.MainActivity$showPrivacyIfNotAcknowledged$needsPrivacyAcceptance$1", f = "MainActivity.kt", l = {1065}, m = "invokeSuspend")
public final class C3408a0 extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Boolean>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f40736a;

    public C3408a0() {
        throw null;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C3408a0(2, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Boolean> continuation) {
        return ((C3408a0) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f40736a;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
            return obj;
        }
        p020ai.r.b(obj);
        AmsApi amsApi = AmsApiKt.getAmsApi();
        this.f40736a = 1;
        Object objNeedsPrivacyAcceptance = amsApi.needsPrivacyAcceptance(this);
        return objNeedsPrivacyAcceptance == aVar ? aVar : objNeedsPrivacyAcceptance;
    }
}
