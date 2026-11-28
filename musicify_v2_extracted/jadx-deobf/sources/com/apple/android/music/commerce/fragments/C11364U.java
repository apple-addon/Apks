package com.apple.android.music.commerce.fragments;

import ai.C8541r;
import com.apple.android.music.viewmodel.EnumC15618e;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p324P9.C4589a;
import p355Qj.InterfaceC4866h;

/* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.U */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C11364U<T> implements InterfaceC4866h {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC4866h f41359a;

    /* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.U$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.commerce.fragments.StorePageFragment$listenToAppEvents$1$1$invokeSuspend$$inlined$filter$1$2", m24904f = "StorePageFragment.kt", m24905l = {50}, m24906m = "emit")
    public static final class a extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Object f41360a;

        /* JADX INFO: renamed from: b */
        public int f41361b;

        public a(Continuation continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f41360a = obj;
            this.f41361b |= Integer.MIN_VALUE;
            return C11364U.this.emit(null, this);
        }
    }

    public C11364U(InterfaceC4866h interfaceC4866h) {
        this.f41359a = interfaceC4866h;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p355Qj.InterfaceC4866h
    public final Object emit(Object obj, Continuation continuation) {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f41361b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f41361b = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object obj2 = aVar.f41360a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = aVar.f41361b;
        if (i11 == 0) {
            C8541r.m11034b(obj2);
            EnumC15618e enumC15618e = ((C4589a) obj).f15516a;
            if (enumC15618e == EnumC15618e.ACCOUNT_CHANGE || enumC15618e == EnumC15618e.SUBSCRIPTION_STATUS_CHANGED) {
                aVar.f41361b = 1;
                if (this.f41359a.emit(obj, aVar) == enumC18475a) {
                    return enumC18475a;
                }
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj2);
        }
        return Unit.f64582a;
    }
}
