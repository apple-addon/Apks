package com.apple.android.music.utils;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p116F7.C1335r;
import p292Nj.C4075S;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.utils.Z0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.utils.TimingUtils$Companion$createDebouncedUntilLast$2$1", m24904f = "TimingUtils.kt", m24905l = {57}, m24906m = "invokeSuspend")
public final class C15539Z0 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f52592a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ long f52593b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C1335r f52594c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f52595d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C15539Z0(long j10, C1335r c1335r, Object obj, Continuation continuation) {
        super(2, continuation);
        this.f52593b = j10;
        this.f52594c = c1335r;
        this.f52595d = obj;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C15539Z0(this.f52593b, this.f52594c, this.f52595d, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C15539Z0) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f52592a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            this.f52592a = 1;
            if (C4075S.m6178b(this.f52593b, this) == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        this.f52594c.invoke(this.f52595d);
        return Unit.f64582a;
    }
}
