package com.google.android.gms.internal.cast;

import be.C10007q;
import p582ce.AbstractC10320m;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.k6 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16795k6 extends AbstractC10320m {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C16546G6 f54622a;

    public C16795k6(C16546G6 c16546g6) {
        this.f54622a = c16546g6;
    }

    @Override // p582ce.AbstractC10320m
    public final void onTransferFailed(int i10, int i11) {
        C16798l0 c16798l0 = new C16798l0(11);
        c16798l0.f54624a = Integer.valueOf(i11);
        C16546G6 c16546g6 = this.f54622a;
        c16798l0.f54625b = Boolean.valueOf(c16546g6.f54351b.f54335g == 2);
        c16546g6.m20390a(new C16807m0(c16798l0));
    }

    @Override // p582ce.AbstractC10320m
    public final void onTransferring(int i10) {
        C16798l0 c16798l0 = new C16798l0(10);
        C16546G6 c16546g6 = this.f54622a;
        c16798l0.f54625b = Boolean.valueOf(c16546g6.f54351b.f54335g == 2);
        c16546g6.m20390a(new C16807m0(c16798l0));
        C16707b c16707bM20391b = c16546g6.m20391b();
        C16507C c16507c = new C16507C(new C16905x(i10));
        c16507c.f54310c = c16707bM20391b.f54510h;
        c16707bM20391b.f54505c.add(c16507c);
    }

    @Override // p582ce.AbstractC10320m
    public final void onTransferred(int i10, C10007q c10007q) {
    }
}
