package com.apple.android.music.p586ui.modal;

import androidx.compose.p555ui.input.pointer.PointerInputEventHandler;
import com.apple.android.music.collection.mediaapi.fragment.C11003m0;
import fi.EnumC18475a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p293O.C4235n1;
import p398T0.InterfaceC6251o;
import p683i1.InterfaceC19043E;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C15439j implements PointerInputEventHandler {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC6251o f52299a;

    public C15439j(InterfaceC6251o interfaceC6251o) {
        this.f52299a = interfaceC6251o;
    }

    @Override // androidx.compose.p555ui.input.pointer.PointerInputEventHandler
    public final Object invoke(InterfaceC19043E interfaceC19043E, Continuation<? super Unit> continuation) {
        Object objM6399e = C4235n1.m6399e(interfaceC19043E, null, null, new C11003m0(this.f52299a, 6), continuation, 7);
        return objM6399e == EnumC18475a.COROUTINE_SUSPENDED ? objM6399e : Unit.f64582a;
    }
}
