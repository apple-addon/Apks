package com.apple.android.music.library2;

import ai.C8541r;
import com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p064Ck.C0720v;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.library2.M */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.library2.LibraryTopNavigationFragment$listenToMediaLibraryUpdateEvents$1", m24904f = "LibraryTopNavigationFragment.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C12841M extends AbstractC18781i implements InterfaceC21237p<UpdateLibraryEvent, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f45437a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC12784J f45438b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C0720v f45439c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12841M(InterfaceC12784J interfaceC12784J, C0720v c0720v, Continuation continuation) {
        super(2, continuation);
        this.f45438b = interfaceC12784J;
        this.f45439c = c0720v;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C12841M c12841m = new C12841M(this.f45438b, this.f45439c, continuation);
        c12841m.f45437a = obj;
        return c12841m;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(UpdateLibraryEvent updateLibraryEvent, Continuation<? super Unit> continuation) {
        return ((C12841M) create(updateLibraryEvent, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        UpdateLibraryEvent updateLibraryEvent = (UpdateLibraryEvent) this.f45437a;
        this.f45438b.getClass();
        int i10 = updateLibraryEvent.f38354a;
        this.f45439c.invoke(updateLibraryEvent);
        return Unit.f64582a;
    }
}
