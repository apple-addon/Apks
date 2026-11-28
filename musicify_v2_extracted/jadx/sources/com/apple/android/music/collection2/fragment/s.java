package com.apple.android.music.collection2.fragment;

import Sb.P0;
import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class s implements p308oi.p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m7.d.a f39806a;

    public s(m7.d.a aVar) {
        this.f39806a = aVar;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            P0.a(null, F3.m.c(this.f39806a.f65136b), interfaceC6988n2, 0);
        }
        return Unit.f62964a;
    }
}
