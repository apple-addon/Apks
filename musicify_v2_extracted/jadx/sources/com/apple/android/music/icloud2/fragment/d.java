package com.apple.android.music.icloud2.fragment;

import D1.v;
import S.A;
import kotlin.Unit;
import p011a9.s;
import p308oi.q;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class d implements q<A, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ H0.h f43449a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ H0.h f43450b;

    public d(H0.h hVar, H0.h hVar2) {
        this.f43449a = hVar;
        this.f43450b = hVar2;
    }

    @Override // p308oi.q
    public final Unit invoke(A a10, InterfaceC6988n interfaceC6988n, Integer num) {
        A PreferenceCard = a10;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        kotlin.jvm.internal.l.g(PreferenceCard, "$this$PreferenceCard");
        if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            boolean zShouldSwapNameOrder = v.e().a().shouldSwapNameOrder();
            H0.h hVar = this.f43450b;
            H0.h hVar2 = this.f43449a;
            if (zShouldSwapNameOrder) {
                interfaceC6988n2.P(-797608091);
                hVar2.invoke(interfaceC6988n2, 6);
                s.b(interfaceC6988n2, 0);
                hVar.invoke(interfaceC6988n2, 6);
                interfaceC6988n2.J();
            } else {
                interfaceC6988n2.P(-797467227);
                hVar.invoke(interfaceC6988n2, 6);
                s.b(interfaceC6988n2, 0);
                hVar2.invoke(interfaceC6988n2, 6);
                interfaceC6988n2.J();
            }
        }
        return Unit.f62964a;
    }
}
