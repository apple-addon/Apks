package com.apple.android.music.social.fragments;

import ac.C8475b;
import com.apple.android.music.R;
import com.apple.android.music.p586ui.modal.C15450m1;
import com.google.android.exoplayer2.C16311C;
import kotlin.Unit;
import p151H0.C1853i;
import p295O1.C4303q;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p920w0.C23941L;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.social.fragments.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C15156f implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f51478a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC21222a f51479b;

    public /* synthetic */ C15156f(int i10, InterfaceC21222a interfaceC21222a) {
        this.f51478a = i10;
        this.f51479b = interfaceC21222a;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f51478a) {
            case 0:
                InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && interfaceC25604n.mo31820j()) {
                    interfaceC25604n.mo31803I();
                } else {
                    C8475b.m10973a(C4303q.m6520s(interfaceC25604n, R.string.ok), this.f51479b, null, 0L, null, interfaceC25604n, 0, 28);
                }
                break;
            default:
                InterfaceC25604n interfaceC25604n2 = (InterfaceC25604n) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                    interfaceC25604n2.mo31803I();
                } else {
                    C23941L.m30294c(this.f51479b, null, false, null, null, null, C1853i.m3073c(-958318425, true, new C15450m1(), interfaceC25604n2), interfaceC25604n2, C16311C.ENCODING_PCM_32BIT, 510);
                }
                break;
        }
        return Unit.f64582a;
    }
}
