package com.google.android.gms.internal.cast;

import p038be.C3128q;
import p060ce.AbstractC3213m;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.k6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4439k6 extends AbstractC3213m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ G6 f53183a;

    public C4439k6(G6 g10) {
        this.f53183a = g10;
    }

    @Override // p060ce.AbstractC3213m
    public final void onTransferFailed(int i10, int i11) {
        C4441l0 c4441l0 = new C4441l0(11);
        c4441l0.f53185a = Integer.valueOf(i11);
        G6 g10 = this.f53183a;
        c4441l0.f53186b = Boolean.valueOf(g10.f52915b.f52899g == 2);
        g10.a(new C4449m0(c4441l0));
    }

    @Override // p060ce.AbstractC3213m
    public final void onTransferring(int i10) {
        C4441l0 c4441l0 = new C4441l0(10);
        G6 g10 = this.f53183a;
        c4441l0.f53186b = Boolean.valueOf(g10.f52915b.f52899g == 2);
        g10.a(new C4449m0(c4441l0));
        C4360b c4360bB = g10.b();
        C c10 = new C(new C4535x(i10));
        c10.f52874c = c4360bB.f53072h;
        c4360bB.f53067c.add(c10);
    }

    @Override // p060ce.AbstractC3213m
    public final void onTransferred(int i10, C3128q c3128q) {
    }
}
