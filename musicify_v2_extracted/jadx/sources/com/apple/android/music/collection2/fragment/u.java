package com.apple.android.music.collection2.fragment;

import kotlin.Unit;
import p446w0.S5;
import p506z0.InterfaceC6988n;
import p507z1.X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class u implements p308oi.p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f39810a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f39811b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ X f39812c;

    public u(String str, long j10, X x10) {
        this.f39810a = str;
        this.f39811b = j10;
        this.f39812c = x10;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            S5.b(this.f39810a, null, this.f39811b, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, this.f39812c, interfaceC6988n2, 0, 0, 131066);
        }
        return Unit.f62964a;
    }
}
