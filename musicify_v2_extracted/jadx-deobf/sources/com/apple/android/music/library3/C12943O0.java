package com.apple.android.music.library3;

import com.apple.android.music.collection.mediaapi.fragment.C10938U0;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p343Q7.C4746e;
import p424U5.C6663x;
import p437V.InterfaceC6950v;
import p477X.C7544g;
import p803oi.InterfaceC21238q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.library3.O0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12943O0 implements InterfaceC21238q<InterfaceC6950v, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C4746e f45722a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C6663x f45723b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C10938U0 f45724c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C7544g f45725d;

    public C12943O0(C4746e c4746e, C6663x c6663x, C10938U0 c10938u0, C7544g c7544g) {
        this.f45722a = c4746e;
        this.f45723b = c6663x;
        this.f45724c = c10938u0;
        this.f45725d = c7544g;
    }

    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC6950v interfaceC6950v, InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC6950v item = interfaceC6950v;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        C19981l.m26525g(item, "$this$item");
        if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            C7544g c7544g = this.f45725d;
            C13039v0.m16773b(this.f45722a, this.f45723b, this.f45724c, c7544g, interfaceC25604n2, 0);
        }
        return Unit.f64582a;
    }
}
