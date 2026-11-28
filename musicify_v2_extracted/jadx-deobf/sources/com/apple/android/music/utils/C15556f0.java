package com.apple.android.music.utils;

import androidx.compose.p555ui.input.pointer.PointerInputEventHandler;
import fi.EnumC18475a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p293O.C4235n1;
import p361R4.C5013j;
import p398T0.InterfaceC6251o;
import p683i1.InterfaceC19043E;

/* JADX INFO: renamed from: com.apple.android.music.utils.f0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C15556f0 implements PointerInputEventHandler {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC6251o f52644a;

    public C15556f0(InterfaceC6251o interfaceC6251o) {
        this.f52644a = interfaceC6251o;
    }

    @Override // androidx.compose.p555ui.input.pointer.PointerInputEventHandler
    public final Object invoke(InterfaceC19043E interfaceC19043E, Continuation<? super Unit> continuation) {
        Object objM6399e = C4235n1.m6399e(interfaceC19043E, null, null, new C5013j(this.f52644a, 8), continuation, 7);
        return objM6399e == EnumC18475a.COROUTINE_SUSPENDED ? objM6399e : Unit.f64582a;
    }
}
