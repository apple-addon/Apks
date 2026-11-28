package com.apple.android.music.commerce.activities;

import ai.C8541r;
import android.os.Bundle;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.storeapi.model.Error;
import com.apple.android.music.utils.StoreListener;
import com.apple.android.music.viewmodel.SingleLiveEventObservable;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.Objects;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p137G7.C1573a;
import p292Nj.InterfaceC4052G;
import p355Qj.C4901y0;
import p484X6.C7680e;
import p655g7.C18684b;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.commerce.activities.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.commerce.activities.StoreBaseActivityKt$showLoginDialog$1", m24904f = "StoreBaseActivityKt.kt", m24905l = {C13449BR.loading, C13449BR.lyrics}, m24906m = "invokeSuspend")
public final class C11277o extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f41194a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C18684b.a f41195b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Bundle f41196c;

    /* JADX INFO: renamed from: com.apple.android.music.commerce.activities.o$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.commerce.activities.StoreBaseActivityKt$showLoginDialog$1$1", m24904f = "StoreBaseActivityKt.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<Error, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Object f41197a;

        public a() {
            throw null;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(2, continuation);
            aVar.f41197a = obj;
            return aVar;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(Error error, Continuation<? super Unit> continuation) {
            return ((a) create(error, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            Error error = (Error) this.f41197a;
            SingleLiveEventObservable<C1573a> singleLiveEventObservable = StoreListener.f52551a;
            Objects.toString(error);
            SingleLiveEventObservable<Error> singleLiveEventObservable2 = StoreListener.f52553c;
            if (singleLiveEventObservable2 != null) {
                singleLiveEventObservable2.postEvent(error);
            }
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11277o(C18684b.a aVar, Bundle bundle, Continuation<? super C11277o> continuation) {
        super(2, continuation);
        this.f41195b = aVar;
        this.f41196c = bundle;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C11277o(this.f41195b, this.f41196c, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C11277o) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0041, code lost:
    
        if (com.apple.android.music.library3.C12947Q0.m16681k(r5, r1, r4) == r0) goto L15;
     */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f41194a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C7680e c7680e = C7680e.f26212a;
            this.f41194a = 1;
            if (c7680e.m10214b(this.f41195b, this.f41196c, this) != enumC18475a) {
            }
            return enumC18475a;
        }
        if (i10 == 1) {
            C8541r.m11034b(obj);
        } else {
            if (i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        return Unit.f64582a;
        C7680e.f26212a.getClass();
        C4901y0 c4901y0 = C7680e.f26215d;
        a aVar = new a(2, null);
        this.f41194a = 2;
    }
}
