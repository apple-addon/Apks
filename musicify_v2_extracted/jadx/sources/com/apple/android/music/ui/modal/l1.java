package com.apple.android.music.ui.modal;

import K.C1567x;
import kotlin.Unit;
import p446w0.R1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class l1 implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f50956a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f50957b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f50958c;

    public /* synthetic */ l1(Object obj, int i10, Object obj2) {
        this.f50956a = i10;
        this.f50957b = obj;
        this.f50958c = obj2;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f50956a) {
            case 0:
                InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && interfaceC6988n.j()) {
                    interfaceC6988n.I();
                } else {
                    interfaceC6988n.P(-269046971);
                    p308oi.l lVar = (p308oi.l) this.f50957b;
                    boolean zO = interfaceC6988n.O(lVar);
                    InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) this.f50958c;
                    boolean zO2 = zO | interfaceC6988n.O(interfaceC7000t0);
                    Object objA = interfaceC6988n.A();
                    if (zO2 || objA == InterfaceC6988n.a.f86081a) {
                        objA = new C1567x(lVar, 2, interfaceC7000t0);
                        interfaceC6988n.t(objA);
                    }
                    interfaceC6988n.J();
                    p446w0.L.c((p308oi.a) objA, null, false, null, null, null, H0.i.c(1812886249, true, new k1(), interfaceC6988n), interfaceC6988n, com.google.android.exoplayer2.C.ENCODING_PCM_32BIT, 510);
                }
                break;
            default:
                InterfaceC6988n interfaceC6988n2 = (InterfaceC6988n) obj;
                int iIntValue = ((Number) obj2).intValue();
                if (interfaceC6988n2.s(iIntValue & 1, (iIntValue & 3) != 2)) {
                    R1.c((p025b1.d) this.f50957b, (String) this.f50958c, null, 0L, interfaceC6988n2, 0, 12);
                } else {
                    interfaceC6988n2.I();
                }
                break;
        }
        return Unit.f62964a;
    }
}
