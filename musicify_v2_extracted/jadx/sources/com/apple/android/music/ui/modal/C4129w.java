package com.apple.android.music.ui.modal;

import android.content.Context;
import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C4129w implements p308oi.p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f51040a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<Unit> f51041b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<Unit> f51042c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f51043d;

    public C4129w(boolean z10, p308oi.a aVar, p308oi.a aVar2, Context context) {
        this.f51040a = z10;
        this.f51041b = aVar;
        this.f51042c = aVar2;
        this.f51043d = context;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else if (this.f51040a) {
            interfaceC6988n2.P(-1727986173);
            final p308oi.a<Unit> aVar = this.f51041b;
            boolean zO = interfaceC6988n2.O(aVar);
            final p308oi.a<Unit> aVar2 = this.f51042c;
            boolean zO2 = zO | interfaceC6988n2.O(aVar2);
            Object objA = interfaceC6988n2.A();
            if (zO2 || objA == InterfaceC6988n.a.f86081a) {
                objA = new p308oi.a() { // from class: com.apple.android.music.ui.modal.u
                    @Override // p308oi.a
                    public final Object invoke() {
                        aVar.invoke();
                        aVar2.invoke();
                        return Unit.f62964a;
                    }
                };
                interfaceC6988n2.t(objA);
            }
            interfaceC6988n2.J();
            p446w0.L.c((p308oi.a) objA, null, false, null, null, null, H0.i.c(1577908040, true, new C4127v(this.f51043d), interfaceC6988n2), interfaceC6988n2, com.google.android.exoplayer2.C.ENCODING_PCM_32BIT, 510);
        }
        return Unit.f62964a;
    }
}
