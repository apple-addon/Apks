package com.apple.android.music.ui.modal;

import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class V0 implements p308oi.p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f50803a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f50804b;

    public V0(String str, boolean z10) {
        this.f50803a = str;
        this.f50804b = z10;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        long j10;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            if (this.f50804b) {
                interfaceC6988n2.P(-1918268564);
                j10 = ((p036bc.a) interfaceC6988n2.y(Rb.n.f17009d)).f35651h;
                interfaceC6988n2.J();
            } else {
                interfaceC6988n2.P(-1918186352);
                j10 = ((p036bc.a) interfaceC6988n2.y(Rb.n.f17009d)).f35667z;
                interfaceC6988n2.J();
            }
            p014ac.e.a(null, this.f50803a, null, j10, 0, interfaceC6988n2, 0, 21);
        }
        return Unit.f62964a;
    }
}
