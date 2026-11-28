package com.apple.android.music.utils;

import ai.C8541r;
import androidx.lifecycle.AbstractC9187u;
import androidx.lifecycle.C9146P;
import com.apple.android.music.common.fragment.C11883a;
import com.apple.android.music.common.viewmodel.AbstractC12039a;
import com.apple.android.music.common.viewmodel.FamilyViewModel;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.Objects;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p355Qj.InterfaceC4864g;
import p355Qj.InterfaceC4866h;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.utils.g0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.utils.ExtensionsKt$collectFamilyErrors$1", m24904f = "Extensions.kt", m24905l = {C13449BR.horizontalPaddingOverride}, m24906m = "invokeSuspend")
public final class C15559g0 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f52649a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C11883a f52650b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ FamilyViewModel f52651c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC21233l<AbstractC12039a, Unit> f52652d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceC21233l<AbstractC12039a, Unit> f52653e;

    /* JADX INFO: renamed from: com.apple.android.music.utils.g0$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.utils.ExtensionsKt$collectFamilyErrors$1$1", m24904f = "Extensions.kt", m24905l = {C13449BR.icon}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f52654a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ FamilyViewModel f52655b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC21233l<AbstractC12039a, Unit> f52656c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ InterfaceC21233l<AbstractC12039a, Unit> f52657d;

        /* JADX INFO: renamed from: com.apple.android.music.utils.g0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C26193a<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC21233l<AbstractC12039a, Unit> f52658a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ InterfaceC21233l<AbstractC12039a, Unit> f52659b;

            /* JADX WARN: Multi-variable type inference failed */
            public C26193a(InterfaceC21233l<? super AbstractC12039a, Unit> interfaceC21233l, InterfaceC21233l<? super AbstractC12039a, Unit> interfaceC21233l2) {
                this.f52658a = interfaceC21233l;
                this.f52659b = interfaceC21233l2;
            }

            @Override // p355Qj.InterfaceC4866h
            public final Object emit(Object obj, Continuation continuation) {
                AbstractC12039a abstractC12039a = (AbstractC12039a) obj;
                Objects.toString(abstractC12039a);
                if ((abstractC12039a instanceof AbstractC12039a.h) || (abstractC12039a instanceof AbstractC12039a.a)) {
                    InterfaceC21233l<AbstractC12039a, Unit> interfaceC21233l = this.f52658a;
                    if (interfaceC21233l != null) {
                        interfaceC21233l.invoke(abstractC12039a);
                    }
                } else {
                    InterfaceC21233l<AbstractC12039a, Unit> interfaceC21233l2 = this.f52659b;
                    if (interfaceC21233l2 != null) {
                        interfaceC21233l2.invoke(abstractC12039a);
                    }
                }
                return Unit.f64582a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(FamilyViewModel familyViewModel, InterfaceC21233l<? super AbstractC12039a, Unit> interfaceC21233l, InterfaceC21233l<? super AbstractC12039a, Unit> interfaceC21233l2, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f52655b = familyViewModel;
            this.f52656c = interfaceC21233l;
            this.f52657d = interfaceC21233l2;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f52655b, this.f52656c, this.f52657d, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f52654a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4864g<AbstractC12039a> icloudUIError = this.f52655b.getIcloudUIError();
                C26193a c26193a = new C26193a(this.f52656c, this.f52657d);
                this.f52654a = 1;
                if (icloudUIError.collect(c26193a, this) == enumC18475a) {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C15559g0(C11883a c11883a, FamilyViewModel familyViewModel, InterfaceC21233l<? super AbstractC12039a, Unit> interfaceC21233l, InterfaceC21233l<? super AbstractC12039a, Unit> interfaceC21233l2, Continuation<? super C15559g0> continuation) {
        super(2, continuation);
        this.f52650b = c11883a;
        this.f52651c = familyViewModel;
        this.f52652d = interfaceC21233l;
        this.f52653e = interfaceC21233l2;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C15559g0(this.f52650b, this.f52651c, this.f52652d, this.f52653e, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C15559g0) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f52649a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            AbstractC9187u.b bVar = AbstractC9187u.b.STARTED;
            a aVar = new a(this.f52651c, this.f52652d, this.f52653e, null);
            this.f52649a = 1;
            if (C9146P.m12787b(this.f52650b, bVar, aVar, this) == enumC18475a) {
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
