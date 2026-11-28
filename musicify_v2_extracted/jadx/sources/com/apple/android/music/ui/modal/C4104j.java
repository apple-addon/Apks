package com.apple.android.music.ui.modal;

import T0.InterfaceC2347o;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.apple.android.music.collection.mediaapi.fragment.C3301m0;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C4104j implements PointerInputEventHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC2347o f50923a;

    public C4104j(InterfaceC2347o interfaceC2347o) {
        this.f50923a = interfaceC2347o;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(p173i1.E e10, Continuation<? super Unit> continuation) {
        Object objE = O.n1.e(e10, null, null, new C3301m0(this.f50923a, 6), continuation, 7);
        return objE == p129fi.a.COROUTINE_SUSPENDED ? objE : Unit.f62964a;
    }
}
