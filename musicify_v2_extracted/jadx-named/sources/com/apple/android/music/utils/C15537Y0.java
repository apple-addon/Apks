package com.apple.android.music.utils;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.C4075S;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.utils.Y0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.utils.TimingUtils$Companion$createDebouncedUntilLast$1$1", m24904f = "TimingUtils.kt", m24905l = {36}, m24906m = "invokeSuspend")
public final class C15537Y0 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f52588a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ long f52589b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC21233l<Object, Unit> f52590c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f52591d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C15537Y0(long j10, InterfaceC21233l<Object, Unit> interfaceC21233l, Object obj, Continuation<? super C15537Y0> continuation) {
        super(2, continuation);
        this.f52589b = j10;
        this.f52590c = interfaceC21233l;
        this.f52591d = obj;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C15537Y0(this.f52589b, this.f52590c, this.f52591d, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C15537Y0) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f52588a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            this.f52588a = 1;
            if (C4075S.m6178b(this.f52589b, this) == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        this.f52590c.invoke(this.f52591d);
        return Unit.f64582a;
    }
}
