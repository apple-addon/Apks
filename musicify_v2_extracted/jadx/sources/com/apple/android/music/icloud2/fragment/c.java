package com.apple.android.music.icloud2.fragment;

import S.A;
import kotlin.Unit;
import p011a9.s;
import p033b9.C;
import p033b9.C3096j;
import p308oi.q;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class c implements q<A, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0<String> f43447a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ChildAccountCreationEmailFragment f43448b;

    public c(ChildAccountCreationEmailFragment childAccountCreationEmailFragment, InterfaceC7000t0 interfaceC7000t0) {
        this.f43447a = interfaceC7000t0;
        this.f43448b = childAccountCreationEmailFragment;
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
            int i10 = ChildAccountCreationEmailFragment.f43321f;
            InterfaceC7000t0<String> interfaceC7000t0 = this.f43447a;
            String value = interfaceC7000t0.getValue();
            interfaceC6988n2.P(224971134);
            boolean zO = interfaceC6988n2.O(interfaceC7000t0);
            Object objA = interfaceC6988n2.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (zO || objA == c0912a) {
                objA = new Z.k(interfaceC7000t0, 2);
                interfaceC6988n2.t(objA);
            }
            p308oi.l lVar = (p308oi.l) objA;
            interfaceC6988n2.J();
            interfaceC6988n2.P(224979109);
            ChildAccountCreationEmailFragment childAccountCreationEmailFragment = this.f43448b;
            boolean zO2 = interfaceC6988n2.O(childAccountCreationEmailFragment) | interfaceC6988n2.O(interfaceC7000t0);
            Object objA2 = interfaceC6988n2.A();
            if (zO2 || objA2 == c0912a) {
                objA2 = new C3096j(childAccountCreationEmailFragment, interfaceC7000t0);
                interfaceC6988n2.t(objA2);
            }
            interfaceC6988n2.J();
            s.c(value, lVar, null, null, null, null, false, 6, 7, (p308oi.a) objA2, C.f35404a, interfaceC6988n2, 113246208, 6, 124);
        }
        return Unit.f62964a;
    }
}
