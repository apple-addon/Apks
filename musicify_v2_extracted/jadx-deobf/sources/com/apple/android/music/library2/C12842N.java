package com.apple.android.music.library2;

import ai.C8541r;
import com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19965G;
import p355Qj.InterfaceC4866h;
import p803oi.InterfaceC21238q;

/* JADX INFO: renamed from: com.apple.android.music.library2.N */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.library2.LibraryTopNavigationFragment$listenToMediaLibraryUpdateEvents$2", m24904f = "LibraryTopNavigationFragment.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C12842N extends AbstractC18781i implements InterfaceC21238q<InterfaceC4866h<? super UpdateLibraryEvent>, Throwable, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Throwable f45440a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC12784J f45441b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12842N(InterfaceC12784J interfaceC12784J, Continuation<? super C12842N> continuation) {
        super(3, continuation);
        this.f45441b = interfaceC12784J;
    }

    @Override // p803oi.InterfaceC21238q
    public final Object invoke(InterfaceC4866h<? super UpdateLibraryEvent> interfaceC4866h, Throwable th2, Continuation<? super Unit> continuation) {
        C12842N c12842n = new C12842N(this.f45441b, continuation);
        c12842n.f45440a = th2;
        return c12842n.invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        Throwable th2 = this.f45440a;
        InterfaceC12784J interfaceC12784J = this.f45441b;
        interfaceC12784J.getClass();
        if (th2 != null) {
            C19965G.f64588a.mo26494b(th2.getClass()).mo26515i();
        }
        if (th2 != null) {
            interfaceC12784J.mo16558S(null);
        }
        return Unit.f64582a;
    }
}
