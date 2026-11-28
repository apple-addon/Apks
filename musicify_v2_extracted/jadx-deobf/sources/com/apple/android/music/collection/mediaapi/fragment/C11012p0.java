package com.apple.android.music.collection.mediaapi.fragment;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p032Ba.C0291N;
import p048C4.C0558f;
import p292Nj.InterfaceC4052G;
import p355Qj.C4877m0;
import p355Qj.InterfaceC4866h;
import p477X.C7541d;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.p0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment$CoverContent$2$1", m24904f = "PlaylistEditCoverFragment.kt", m24905l = {404}, m24906m = "invokeSuspend")
public final class C11012p0 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f40431a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C7541d f40432b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC21233l<Integer, Unit> f40433c;

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.p0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC4866h {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC21233l<Integer, Unit> f40434a;

        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC21233l<? super Integer, Unit> interfaceC21233l) {
            this.f40434a = interfaceC21233l;
        }

        @Override // p355Qj.InterfaceC4866h
        public final Object emit(Object obj, Continuation continuation) {
            this.f40434a.invoke(new Integer(((Number) obj).intValue()));
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11012p0(C7541d c7541d, InterfaceC21233l interfaceC21233l, Continuation continuation) {
        super(2, continuation);
        this.f40432b = c7541d;
        this.f40433c = interfaceC21233l;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C11012p0(this.f40432b, this.f40433c, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C11012p0) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f40431a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C4877m0 c4877m0M1097l = C0558f.m1097l(new C0291N(this.f40432b, 4));
            a aVar = new a(this.f40433c);
            this.f40431a = 1;
            if (c4877m0M1097l.collect(aVar, this) == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        return Unit.f64582a;
    }
}
