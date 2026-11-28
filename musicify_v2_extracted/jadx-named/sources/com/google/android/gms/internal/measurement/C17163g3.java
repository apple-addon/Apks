package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.nio.charset.Charset;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.g3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17163g3 implements InterfaceC16956D4 {

    /* JADX INFO: renamed from: a */
    public final AbstractC17147e3.a f55198a;

    public C17163g3(AbstractC17147e3.a aVar) {
        Charset charset = C17268v3.f55346a;
        if (aVar == null) {
            throw new NullPointerException("output");
        }
        this.f55198a = aVar;
        aVar.f55168b = this;
    }

    /* JADX INFO: renamed from: a */
    public final void m21465a(int i10, Object obj, InterfaceC17156f4 interfaceC17156f4) throws IOException {
        AbstractC17147e3.a aVar = this.f55198a;
        aVar.m21432F1(i10, 3);
        interfaceC17156f4.mo21356f((InterfaceC17066T3) obj, aVar.f55168b);
        aVar.m21432F1(i10, 4);
    }
}
