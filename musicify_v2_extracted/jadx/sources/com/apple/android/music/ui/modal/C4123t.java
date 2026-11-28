package com.apple.android.music.ui.modal;

import android.content.Context;
import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C4123t implements p308oi.p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<Unit> f51019a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f51020b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f51021c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f51022d;

    public C4123t(p308oi.a<Unit> aVar, String str, Context context, boolean z10) {
        this.f51019a = aVar;
        this.f51020b = str;
        this.f51021c = context;
        this.f51022d = z10;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            interfaceC6988n2.P(-1728005896);
            p308oi.a<Unit> aVar = this.f51019a;
            boolean zO = interfaceC6988n2.O(aVar);
            Object objA = interfaceC6988n2.A();
            if (zO || objA == InterfaceC6988n.a.f86081a) {
                objA = new r(0, aVar);
                interfaceC6988n2.t(objA);
            }
            interfaceC6988n2.J();
            p446w0.L.c((p308oi.a) objA, null, false, null, null, null, H0.i.c(1287104133, true, new C4121s(this.f51021c, this.f51020b, this.f51022d), interfaceC6988n2), interfaceC6988n2, com.google.android.exoplayer2.C.ENCODING_PCM_32BIT, 510);
        }
        return Unit.f62964a;
    }
}
