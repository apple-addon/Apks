package com.apple.android.music.library2;

import ai.C8541r;
import android.util.Log;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.C4060K;
import p355Qj.InterfaceC4866h;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21238q;

/* JADX INFO: renamed from: com.apple.android.music.library2.O */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.library2.LibraryTopNavigationFragment$onMediaLibraryCreated$1", m24904f = "LibraryTopNavigationFragment.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C12843O extends AbstractC18781i implements InterfaceC21238q<InterfaceC4866h<? super Boolean>, Throwable, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Throwable f45442a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC21222a<Unit> f45443b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC12784J f45444c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12843O(InterfaceC21222a<Unit> interfaceC21222a, InterfaceC12784J interfaceC12784J, Continuation<? super C12843O> continuation) {
        super(3, continuation);
        this.f45443b = interfaceC21222a;
        this.f45444c = interfaceC12784J;
    }

    @Override // p803oi.InterfaceC21238q
    public final Object invoke(InterfaceC4866h<? super Boolean> interfaceC4866h, Throwable th2, Continuation<? super Unit> continuation) {
        C12843O c12843o = new C12843O(this.f45443b, this.f45444c, continuation);
        c12843o.f45442a = th2;
        return c12843o.invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        Throwable th2 = this.f45442a;
        if (th2 == null) {
            this.f45443b.invoke();
        } else {
            C4060K.m6151c(Log.w(this.f45444c.mo16572b0(), "onMediaLibraryCreated(): canceled before MediaLibrary could be created!", th2));
        }
        return Unit.f64582a;
    }
}
