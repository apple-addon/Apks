package com.apple.android.music.utils;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p234L0.C3408a;
import p292Nj.AbstractC4044C;
import p292Nj.C4054H;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4046D;
import p292Nj.InterfaceC4052G;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p625ei.AbstractC18306a;
import p625ei.InterfaceC18310e;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.utils.H */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C15497H {

    /* JADX INFO: renamed from: com.apple.android.music.utils.H$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC18306a implements InterfaceC4046D {
        @Override // p292Nj.InterfaceC4046D
        public final void handleException(InterfaceC18310e interfaceC18310e, Throwable th2) {
            C3408a.m5318w(th2);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.utils.H$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.utils.CoroutineUtilsKt$fireAndForgetOnIo$1", m24904f = "CoroutineUtils.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Runnable f52509a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Runnable runnable, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f52509a = runnable;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f52509a, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            this.f52509a.run();
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m19337a(String tag, AbstractC4044C dispatcher, InterfaceC21237p<? super InterfaceC4052G, ? super Continuation<? super Unit>, ? extends Object> interfaceC21237p) {
        C19981l.m26525g(tag, "tag");
        C19981l.m26525g(dispatcher, "dispatcher");
        new Throwable("fireAndForget launched here");
        C4101g.m6221c(C4054H.m6142a(dispatcher.plus(new a(InterfaceC4046D.a.f13735a))), null, null, interfaceC21237p, 3);
    }

    /* JADX INFO: renamed from: b */
    public static final void m19338b(String tag, Runnable runnable) {
        C19981l.m26525g(tag, "tag");
        C7858c c7858c = C4087Y.f13770a;
        m19337a(tag, ExecutorC7857b.f26834b, new b(runnable, null));
    }
}
