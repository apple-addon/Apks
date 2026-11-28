package com.apple.android.music;

import Qj.InterfaceC1833h;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class B<T> implements InterfaceC1833h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1833h f37897a;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.AppleMusicApplication$onStoreApiInitialization$4$invokeSuspend$$inlined$filter$1$2", f = "AppleMusicApplication.kt", l = {50}, m = "emit")
    public static final class a extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f37898a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f37899b;

        public a(Continuation continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f37898a = obj;
            this.f37899b |= Integer.MIN_VALUE;
            return B.this.emit(null, this);
        }
    }

    public B(InterfaceC1833h interfaceC1833h) {
        this.f37897a = interfaceC1833h;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // Qj.InterfaceC1833h
    public final Object emit(Object obj, Continuation continuation) {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f37899b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f37899b = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object obj2 = aVar.f37898a;
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = aVar.f37899b;
        if (i11 == 0) {
            p020ai.r.b(obj2);
            com.apple.android.music.viewmodel.e eVar = ((P9.a) obj).f15327a;
            if (eVar == com.apple.android.music.viewmodel.e.ACCOUNT_CHANGE || eVar == com.apple.android.music.viewmodel.e.AGE_VERIFICATION_EXPIRATION_DATE || eVar == com.apple.android.music.viewmodel.e.SUBSCRIPTION_STATUS_CHANGED || eVar == com.apple.android.music.viewmodel.e.STORE_FRONT_UPDATE) {
                aVar.f37899b = 1;
                if (this.f37897a.emit(obj, aVar) == aVar2) {
                    return aVar2;
                }
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj2);
        }
        return Unit.f62964a;
    }
}
