package com.apple.android.music.collection.mediaapi.fragment;

import K.C1522a;
import T0.InterfaceC2347o;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p312p1.InterfaceC5645a1;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.f1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3281f1 implements PointerInputEventHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC5645a1 f39137a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC2347o f39138b;

    public C3281f1(InterfaceC5645a1 interfaceC5645a1, InterfaceC2347o interfaceC2347o) {
        this.f39137a = interfaceC5645a1;
        this.f39138b = interfaceC2347o;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(p173i1.E e10, Continuation<? super Unit> continuation) {
        Object objE = O.n1.e(e10, null, null, new C1522a(this.f39137a, 3, this.f39138b), continuation, 7);
        return objE == p129fi.a.COROUTINE_SUSPENDED ? objE : Unit.f62964a;
    }
}
