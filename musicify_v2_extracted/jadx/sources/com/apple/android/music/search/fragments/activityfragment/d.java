package com.apple.android.music.search.fragments.activityfragment;

import Rb.n;
import kotlin.Unit;
import p308oi.p;
import p338q8.B4;
import p506z0.F;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class d implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ B4 f48860a;

    public d(B4 b10) {
        this.f48860a = b10;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            F.a(n.f17006a.b(this.f48860a.f69598X), a.f48856a, interfaceC6988n2, 56);
        }
        return Unit.f62964a;
    }
}
