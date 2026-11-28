package com.apple.android.music.listennow;

import ai.C8541r;
import androidx.lifecycle.AbstractC9187u;
import androidx.lifecycle.C9146P;
import androidx.lifecycle.InterfaceC9131C;
import com.apple.android.music.model.notifications.BannerTargetLocation;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p292Nj.InterfaceC4052G;
import p355Qj.InterfaceC4864g;
import p712ja.C19458r;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.listennow.L */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.listennow.ListenNowFragment$observeListenNowContent$1$9", m24904f = "ListenNowFragment.kt", m24905l = {712}, m24906m = "invokeSuspend")
public final class C13059L extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f46093a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ListenNowFragment f46094b;

    /* JADX INFO: renamed from: com.apple.android.music.listennow.L$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.listennow.ListenNowFragment$observeListenNowContent$1$9$1", m24904f = "ListenNowFragment.kt", m24905l = {713}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f46095a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ ListenNowFragment f46096b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ListenNowFragment listenNowFragment, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f46096b = listenNowFragment;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f46096b, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f46095a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C19458r.f62485a.getClass();
                InterfaceC4864g interfaceC4864gM25808b = C19458r.m25808b();
                BannerTargetLocation bannerTargetLocation = ListenNowFragment.f46303d0;
                ListenNowFragment.C13124c c13124c = (ListenNowFragment.C13124c) this.f46096b.f46316b0.getValue();
                this.f46095a = 1;
                if (interfaceC4864gM25808b.collect(c13124c, this) == enumC18475a) {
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
    public C13059L(ListenNowFragment listenNowFragment, Continuation<? super C13059L> continuation) {
        super(2, continuation);
        this.f46094b = listenNowFragment;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C13059L(this.f46094b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C13059L) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f46093a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            ListenNowFragment listenNowFragment = this.f46094b;
            InterfaceC9131C viewLifecycleOwner = listenNowFragment.getViewLifecycleOwner();
            C19981l.m26524f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            AbstractC9187u.b bVar = AbstractC9187u.b.STARTED;
            a aVar = new a(listenNowFragment, null);
            this.f46093a = 1;
            if (C9146P.m12787b(viewLifecycleOwner, bVar, aVar, this) == enumC18475a) {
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
