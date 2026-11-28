package com.google.android.gms.internal.play_billing;

import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class V1 extends Z1 {
    public V1() {
        Map map = Collections.EMPTY_MAP;
        this.f54067c = map;
        this.f54070f = map;
    }

    @Override // com.google.android.gms.internal.play_billing.Z1
    public final void a() {
        if (!this.f54068d) {
            if (this.f54066b > 0) {
                d(0).f54052a.d();
                throw null;
            }
            Iterator it = b().iterator();
            if (it.hasNext()) {
                ((InterfaceC4766g1) ((Map.Entry) it.next()).getKey()).d();
                throw null;
            }
        }
        super.a();
    }
}
