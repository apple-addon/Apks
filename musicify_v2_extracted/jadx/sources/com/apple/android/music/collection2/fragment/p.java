package com.apple.android.music.collection2.fragment;

import kotlin.Unit;
import p435v7.E;
import p435v7.F;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class p implements p308oi.q<S.A, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ F f39791a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ B7.c f39792b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ B7.f f39793c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ H0.h f39794d;

    public p(F f10, B7.c cVar, B7.f fVar, H0.h hVar) {
        this.f39791a = f10;
        this.f39792b = cVar;
        this.f39793c = fVar;
        this.f39794d = hVar;
    }

    @Override // p308oi.q
    public final Unit invoke(S.A a10, InterfaceC6988n interfaceC6988n, Integer num) {
        S.A CollectionHeader = a10;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        kotlin.jvm.internal.l.g(CollectionHeader, "$this$CollectionHeader");
        if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            E.d(this.f39791a, this.f39792b, this.f39793c, this.f39794d, interfaceC6988n2, 3120);
        }
        return Unit.f62964a;
    }
}
