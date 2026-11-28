package com.apple.android.music.common.activity;

import Qj.InterfaceC1833h;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class D<T> implements InterfaceC1833h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1833h f41207a;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.activity.ConsumptionOnlyActivity$observeAppEvents$1$1$invokeSuspend$$inlined$filter$1$2", f = "ConsumptionOnlyActivity.kt", l = {50}, m = "emit")
    public static final class a extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f41208a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f41209b;

        public a(Continuation continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f41208a = obj;
            this.f41209b |= Integer.MIN_VALUE;
            return D.this.emit(null, this);
        }
    }

    public D(InterfaceC1833h interfaceC1833h) {
        this.f41207a = interfaceC1833h;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // Qj.InterfaceC1833h
    public final Object emit(Object obj, Continuation continuation) {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f41209b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f41209b = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object obj2 = aVar.f41208a;
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = aVar.f41209b;
        if (i11 == 0) {
            p020ai.r.b(obj2);
            com.apple.android.music.viewmodel.e eVar = ((P9.a) obj).f15327a;
            if (eVar == com.apple.android.music.viewmodel.e.ACCOUNT_CHANGE || eVar == com.apple.android.music.viewmodel.e.SUBSCRIPTION_STATUS_CHANGED) {
                aVar.f41209b = 1;
                if (this.f41207a.emit(obj, aVar) == aVar2) {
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
