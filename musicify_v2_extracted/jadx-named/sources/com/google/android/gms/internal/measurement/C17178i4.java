package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.i4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17178i4 extends C17164g4 {
    @Override // com.google.android.gms.internal.measurement.C17164g4
    /* JADX INFO: renamed from: h */
    public final void mo21471h() {
        if (!this.f55203d) {
            if (this.f55201b > 0) {
                ((InterfaceC17219o3) m21467b(0).f55233a).mo21624d();
                throw null;
            }
            Iterator it = m21470f().iterator();
            if (it.hasNext()) {
                ((InterfaceC17219o3) ((Map.Entry) it.next()).getKey()).mo21624d();
                throw null;
            }
        }
        super.mo21471h();
    }
}
