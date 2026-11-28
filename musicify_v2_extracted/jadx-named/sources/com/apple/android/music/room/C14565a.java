package com.apple.android.music.room;

import com.airbnb.epoxy.AbstractC10449r;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p368Rb.C5068n;
import p803oi.InterfaceC21237p;
import p829q8.AbstractC22547n4;
import p984z0.C25519E1;
import p984z0.C25520F;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.room.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C14565a implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ BaseMediaApiRoomFragment<Object, AbstractC10449r> f49980a;

    public C14565a(BaseMediaApiRoomFragment<Object, AbstractC10449r> baseMediaApiRoomFragment) {
        this.f49980a = baseMediaApiRoomFragment;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            C25519E1 c25519e1 = C5068n.f17222a;
            AbstractC22547n4 abstractC22547n4 = this.f49980a.f49912b;
            if (abstractC22547n4 == null) {
                C19981l.m26531m("mBinding");
                throw null;
            }
            C25520F.m31681a(c25519e1.mo31680b(abstractC22547n4.f74744Y), C14569e.f49985a, interfaceC25604n2, 56);
        }
        return Unit.f64582a;
    }
}
