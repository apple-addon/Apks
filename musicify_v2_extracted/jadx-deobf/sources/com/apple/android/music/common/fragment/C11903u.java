package com.apple.android.music.common.fragment;

import ai.C8541r;
import android.content.Context;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p215K2.InterfaceC3125i;
import p292Nj.InterfaceC4052G;
import p296O2.AbstractC4310e;
import p296O2.C4306a;
import p296O2.C4315j;
import p712ja.C19368B0;
import p712ja.C19370C0;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.common.fragment.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.common.fragment.MusicContentFragment$persistLastSeenBottomTab$1", m24904f = "MusicContentFragment.kt", m24905l = {802}, m24906m = "invokeSuspend")
public final class C11903u extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f42789a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ MusicContentFragment f42790b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f42791c;

    /* JADX INFO: renamed from: com.apple.android.music.common.fragment.u$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.fragment.MusicContentFragment$persistLastSeenBottomTab$1$1", m24904f = "MusicContentFragment.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<C4306a, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Object f42792a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ String f42793b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f42793b = str;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f42793b, continuation);
            aVar.f42792a = obj;
            return aVar;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(C4306a c4306a, Continuation<? super Unit> continuation) {
            return ((a) create(c4306a, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            C4306a c4306a = (C4306a) this.f42792a;
            AbstractC4310e.a<String> aVar = C19368B0.f61973a;
            c4306a.m6537h(C19368B0.f61973a, this.f42793b);
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11903u(MusicContentFragment musicContentFragment, String str, Continuation<? super C11903u> continuation) {
        super(2, continuation);
        this.f42790b = musicContentFragment;
        this.f42791c = str;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C11903u(this.f42790b, this.f42791c, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C11903u) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f42789a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            Context context = this.f42790b.getContext();
            if (context != null) {
                InterfaceC3125i<AbstractC4310e> interfaceC3125iM25675a = C19370C0.m25675a(context);
                a aVar = new a(this.f42791c, null);
                this.f42789a = 1;
                obj = C4315j.m6551f(interfaceC3125iM25675a, aVar, this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            }
            return Unit.f64582a;
        }
        if (i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        C8541r.m11034b(obj);
        return Unit.f64582a;
    }
}
