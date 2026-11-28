package com.apple.android.music.p586ui.modal;

import android.content.Context;
import com.google.android.exoplayer2.C16311C;
import kotlin.Unit;
import p151H0.C1853i;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p920w0.C23941L;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C15466t implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC21222a<Unit> f52396a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f52397b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Context f52398c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ boolean f52399d;

    public C15466t(InterfaceC21222a<Unit> interfaceC21222a, String str, Context context, boolean z10) {
        this.f52396a = interfaceC21222a;
        this.f52397b = str;
        this.f52398c = context;
        this.f52399d = z10;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            interfaceC25604n2.mo31810P(-1728005896);
            InterfaceC21222a<Unit> interfaceC21222a = this.f52396a;
            boolean zMo31809O = interfaceC25604n2.mo31809O(interfaceC21222a);
            Object objMo31795A = interfaceC25604n2.mo31795A();
            if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C15462r(0, interfaceC21222a);
                interfaceC25604n2.mo31830t(objMo31795A);
            }
            interfaceC25604n2.mo31804J();
            C23941L.m30294c((InterfaceC21222a) objMo31795A, null, false, null, null, null, C1853i.m3073c(1287104133, true, new C15464s(this.f52398c, this.f52397b, this.f52399d), interfaceC25604n2), interfaceC25604n2, C16311C.ENCODING_PCM_32BIT, 510);
        }
        return Unit.f64582a;
    }
}
