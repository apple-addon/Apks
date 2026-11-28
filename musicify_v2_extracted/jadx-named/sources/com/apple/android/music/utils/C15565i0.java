package com.apple.android.music.utils;

import ai.C8531h;
import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p324P9.C4589a;
import p324P9.C4594f;
import p355Qj.C4873k0;
import p355Qj.InterfaceC4866h;
import p389Sb.C6121p5;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.utils.i0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.utils.ExtensionsKt$observeNotification$1", m24904f = "Extensions.kt", m24905l = {C13449BR.hideEndMargin}, m24906m = "invokeSuspend")
public final class C15565i0 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f52679a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C6121p5 f52680b;

    /* JADX INFO: renamed from: com.apple.android.music.utils.i0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC4866h {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C6121p5 f52681a;

        public a(C6121p5 c6121p5) {
            this.f52681a = c6121p5;
        }

        @Override // p355Qj.InterfaceC4866h
        public final Object emit(Object obj, Continuation continuation) {
            this.f52681a.invoke((C4589a) obj);
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C15565i0(C6121p5 c6121p5, Continuation continuation) {
        super(2, continuation);
        this.f52680b = c6121p5;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C15565i0(this.f52680b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C15565i0) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f52679a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C4594f.f15522a.getClass();
            C4873k0 c4873k0 = C4594f.f15531j;
            a aVar = new a(this.f52680b);
            this.f52679a = 1;
            if (c4873k0.f16331a.collect(aVar, this) == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        throw new C8531h();
    }
}
