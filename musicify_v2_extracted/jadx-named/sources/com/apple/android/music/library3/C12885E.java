package com.apple.android.music.library3;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.library3.E */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.library3.LibraryComposeContentFragment$startPageRefresh$2$1$1", m24904f = "LibraryComposeContentFragment.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C12885E extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ LibraryComposeContentFragment f45552a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12885E(LibraryComposeContentFragment libraryComposeContentFragment, Continuation<? super C12885E> continuation) {
        super(2, continuation);
        this.f45552a = libraryComposeContentFragment;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C12885E(this.f45552a, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C12885E) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        this.f45552a.getLibraryViewModel().updatePullToRefreshState(false);
        return Unit.f64582a;
    }
}
