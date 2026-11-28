package com.apple.android.music.ui.modal;

import kotlin.Unit;
import p446w0.S5;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C4131x implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51049a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f51050b;

    public /* synthetic */ C4131x(String str, int i10) {
        this.f51049a = i10;
        this.f51050b = str;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f51049a) {
            case 0:
                InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && interfaceC6988n.j()) {
                    interfaceC6988n.I();
                } else {
                    String str = this.f51050b;
                    if (str != null) {
                        S5.b(str, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 2, false, 2, 0, null, ((p036bc.g) interfaceC6988n.y(Rb.n.f17010e)).f35705h.d(interfaceC6988n), interfaceC6988n, 0, 24960, 110590);
                    }
                }
                break;
            default:
                InterfaceC6988n interfaceC6988n2 = (InterfaceC6988n) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && interfaceC6988n2.j()) {
                    interfaceC6988n2.I();
                } else {
                    String str2 = this.f51050b;
                    if (str2 != null) {
                        S5.b(str2, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 2, false, 2, 0, null, ((p036bc.g) interfaceC6988n2.y(Rb.n.f17010e)).f35705h.d(interfaceC6988n2), interfaceC6988n2, 0, 24960, 110590);
                    }
                }
                break;
        }
        return Unit.f62964a;
    }
}
