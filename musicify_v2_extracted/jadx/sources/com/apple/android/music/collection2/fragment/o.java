package com.apple.android.music.collection2.fragment;

import S.C2062f1;
import kotlin.Unit;
import p268mh.C5525w;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class o implements p308oi.q<O0.i, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C5525w f39789a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f39790b;

    public o(C5525w c5525w, long j10) {
        this.f39789a = c5525w;
        this.f39790b = j10;
    }

    @Override // p308oi.q
    public final Unit invoke(O0.i iVar, InterfaceC6988n interfaceC6988n, Integer num) {
        O0.i modifier = iVar;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        kotlin.jvm.internal.l.g(modifier, "modifier");
        if ((iIntValue & 6) == 0) {
            iIntValue |= interfaceC6988n2.O(modifier) ? 4 : 2;
        }
        if ((iIntValue & 19) == 18 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            p435v7.p.h(Gj.r.c(C2062f1.d(modifier, 1.0f), this.f39789a, p397t7.d.ExtendGradient), this.f39790b, 0.0f, interfaceC6988n2, 0);
        }
        return Unit.f62964a;
    }
}
