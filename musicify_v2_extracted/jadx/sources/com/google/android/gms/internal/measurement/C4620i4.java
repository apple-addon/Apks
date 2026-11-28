package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.i4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4620i4 extends C4606g4 {
    @Override // com.google.android.gms.internal.measurement.C4606g4
    public final void h() {
        if (!this.f53759d) {
            if (this.f53757b > 0) {
                ((InterfaceC4661o3) b(0).f53789a).d();
                throw null;
            }
            Iterator it = f().iterator();
            if (it.hasNext()) {
                ((InterfaceC4661o3) ((Map.Entry) it.next()).getKey()).d();
                throw null;
            }
        }
        super.h();
    }
}
