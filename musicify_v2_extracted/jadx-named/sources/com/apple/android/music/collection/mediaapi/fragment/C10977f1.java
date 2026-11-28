package com.apple.android.music.collection.mediaapi.fragment;

import androidx.compose.p555ui.input.pointer.PointerInputEventHandler;
import fi.EnumC18475a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p212K.C2992a;
import p293O.C4235n1;
import p398T0.InterfaceC6251o;
import p683i1.InterfaceC19043E;
import p808p1.InterfaceC21430a1;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.f1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C10977f1 implements PointerInputEventHandler {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC21430a1 f40314a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC6251o f40315b;

    public C10977f1(InterfaceC21430a1 interfaceC21430a1, InterfaceC6251o interfaceC6251o) {
        this.f40314a = interfaceC21430a1;
        this.f40315b = interfaceC6251o;
    }

    @Override // androidx.compose.p555ui.input.pointer.PointerInputEventHandler
    public final Object invoke(InterfaceC19043E interfaceC19043E, Continuation<? super Unit> continuation) {
        Object objM6399e = C4235n1.m6399e(interfaceC19043E, null, null, new C2992a(this.f40314a, 3, this.f40315b), continuation, 7);
        return objM6399e == EnumC18475a.COROUTINE_SUSPENDED ? objM6399e : Unit.f64582a;
    }
}
