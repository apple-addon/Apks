package com.apple.android.music.room;

import com.airbnb.epoxy.r;
import kotlin.Unit;
import p308oi.p;
import p338q8.AbstractC6023n4;
import p506z0.E1;
import p506z0.F;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class a implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BaseMediaApiRoomFragment<Object, r> f48620a;

    public a(BaseMediaApiRoomFragment<Object, r> baseMediaApiRoomFragment) {
        this.f48620a = baseMediaApiRoomFragment;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            E1 e10 = Rb.n.f17006a;
            AbstractC6023n4 abstractC6023n4 = this.f48620a.f48554b;
            if (abstractC6023n4 == null) {
                kotlin.jvm.internal.l.m("mBinding");
                throw null;
            }
            F.a(e10.b(abstractC6023n4.f73036Y), e.f48624a, interfaceC6988n2, 56);
        }
        return Unit.f62964a;
    }
}
