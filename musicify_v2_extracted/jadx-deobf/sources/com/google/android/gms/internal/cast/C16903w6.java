package com.google.android.gms.internal.cast;

import java.io.IOException;
import java.nio.charset.Charset;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.w6 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16903w6 {

    /* JADX INFO: renamed from: a */
    public final C16876t6 f54798a;

    public C16903w6(C16876t6 c16876t6) {
        Charset charset = C16626Q6.f54409a;
        this.f54798a = c16876t6;
        c16876t6.f54790c = this;
    }

    /* JADX INFO: renamed from: a */
    public final void m20716a(int i10, Object obj, InterfaceC16859r7 interfaceC16859r7) throws IOException {
        AbstractC16786j6 abstractC16786j6 = (AbstractC16786j6) obj;
        C16876t6 c16876t6 = this.f54798a;
        c16876t6.m20689e(i10, 2);
        c16876t6.m20700p(abstractC16786j6.mo20419d(interfaceC16859r7));
        interfaceC16859r7.mo20608f(abstractC16786j6, this);
    }
}
