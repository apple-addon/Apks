package com.apple.android.music.browse;

import eightbitlab.com.blurview.BlurTarget;
import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class p implements p308oi.p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BlurTarget f38392a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TopChartsFragment f38393b;

    public p(BlurTarget blurTarget, TopChartsFragment topChartsFragment) {
        this.f38392a = blurTarget;
        this.f38393b = topChartsFragment;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            p036bc.e.b(false, H0.i.c(-1596506746, true, new o(this.f38392a, 0, this.f38393b), interfaceC6988n2), interfaceC6988n2, 48, 1);
        }
        return Unit.f62964a;
    }
}
