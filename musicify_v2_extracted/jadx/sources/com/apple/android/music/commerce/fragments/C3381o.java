package com.apple.android.music.commerce.fragments;

import Qj.InterfaceC1833h;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3381o<T> implements InterfaceC1833h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1833h f40264a;

    /* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.o$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.commerce.fragments.OffersBaseFragment$listenToAppEvents$1$invokeSuspend$$inlined$filter$1$2", f = "OffersBaseFragment.kt", l = {50}, m = "emit")
    public static final class a extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f40265a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f40266b;

        public a(Continuation continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f40265a = obj;
            this.f40266b |= Integer.MIN_VALUE;
            return C3381o.this.emit(null, this);
        }
    }

    public C3381o(InterfaceC1833h interfaceC1833h) {
        this.f40264a = interfaceC1833h;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // Qj.InterfaceC1833h
    public final Object emit(Object obj, Continuation continuation) {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f40266b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f40266b = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object obj2 = aVar.f40265a;
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = aVar.f40266b;
        if (i11 == 0) {
            p020ai.r.b(obj2);
            com.apple.android.music.viewmodel.e eVar = ((P9.a) obj).f15327a;
            if (eVar == com.apple.android.music.viewmodel.e.ACCOUNT_CHANGE || eVar == com.apple.android.music.viewmodel.e.AGE_VERIFICATION_EXPIRATION_DATE || eVar == com.apple.android.music.viewmodel.e.SUBSCRIPTION_STATUS_CHANGED) {
                aVar.f40266b = 1;
                if (this.f40264a.emit(obj, aVar) == aVar2) {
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
