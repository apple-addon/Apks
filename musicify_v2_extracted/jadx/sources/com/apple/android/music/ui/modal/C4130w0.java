package com.apple.android.music.ui.modal;

import S.C2057e;
import U.C2403c;
import com.apple.android.music.model.FcKind;
import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.w0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C4130w0 implements p308oi.q<S.A, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ H0.h f51044a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ float f51045b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ S.T0 f51046c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<U.E, Unit> f51047d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<U.E, Unit> f51048e;

    public C4130w0(H0.h hVar, float f10, S.T0 t9, p308oi.l lVar, p308oi.l lVar2) {
        this.f51044a = hVar;
        this.f51045b = f10;
        this.f51046c = t9;
        this.f51047d = lVar;
        this.f51048e = lVar2;
    }

    @Override // p308oi.q
    public final Unit invoke(S.A a10, InterfaceC6988n interfaceC6988n, Integer num) {
        S.A ModalBottomSheet = a10;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        kotlin.jvm.internal.l.g(ModalBottomSheet, "$this$ModalBottomSheet");
        if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            this.f51044a.invoke(interfaceC6988n2, 0);
            O0.i iVarJ = S.O0.j(O0.i.a.f14365a, 0.0f, 0.0f, 0.0f, H.f50680a, 7);
            C2057e.k kVar = C2057e.f18731a;
            C2057e.j jVarG = C2057e.g(this.f51045b);
            U.L lA = U.O.a(0, interfaceC6988n2, 3);
            interfaceC6988n2.P(-54210796);
            p308oi.l<U.E, Unit> lVar = this.f51047d;
            boolean zO = interfaceC6988n2.O(lVar);
            p308oi.l<U.E, Unit> lVar2 = this.f51048e;
            boolean zO2 = zO | interfaceC6988n2.O(lVar2);
            Object objA = interfaceC6988n2.A();
            if (zO2 || objA == InterfaceC6988n.a.f86081a) {
                objA = new U5.L(lVar, 2, lVar2);
                interfaceC6988n2.t(objA);
            }
            interfaceC6988n2.J();
            C2403c.a(iVarJ, lA, this.f51046c, jVarG, null, null, false, null, (p308oi.l) objA, interfaceC6988n2, 6, FcKind.MULTIPLY_RADIO_LIST);
        }
        return Unit.f62964a;
    }
}
