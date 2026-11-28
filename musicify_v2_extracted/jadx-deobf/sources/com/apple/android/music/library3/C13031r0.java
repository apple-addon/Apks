package com.apple.android.music.library3;

import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import p420U1.C6572q;
import p803oi.InterfaceC21222a;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: com.apple.android.music.library3.r0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13031r0 extends AbstractC19983n implements InterfaceC21222a<Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC25623t0 f46000a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C6572q f46001b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13031r0(InterfaceC25623t0 interfaceC25623t0, C6572q c6572q) {
        super(0);
        this.f46000a = interfaceC25623t0;
        this.f46001b = c6572q;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21222a
    public final Unit invoke() {
        InterfaceC25623t0 interfaceC25623t0 = this.f46000a;
        interfaceC25623t0.setValue(Boolean.valueOf(!((Boolean) interfaceC25623t0.getValue()).booleanValue()));
        this.f46001b.f22097d = true;
        return Unit.f64582a;
    }
}
