package com.apple.android.music.collection.mediaapi.controller;

import kotlin.Unit;
import p308oi.p;
import p312p1.AbstractC5643a;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class c implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p277n7.a.C0776a f38582a;

    public c(p277n7.a.C0776a c0776a) {
        this.f38582a = c0776a;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            p277n7.a.C0776a c0776a = this.f38582a;
            int i10 = AbstractC5643a.f67873j;
            c0776a.f65771h.a(interfaceC6988n2, 8);
        }
        return Unit.f62964a;
    }
}
