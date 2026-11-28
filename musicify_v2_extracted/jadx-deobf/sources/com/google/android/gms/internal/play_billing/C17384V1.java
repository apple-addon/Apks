package com.google.android.gms.internal.play_billing;

import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.V1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17384V1 extends C17400Z1 {
    public C17384V1() {
        Map map = Collections.EMPTY_MAP;
        this.f55512c = map;
        this.f55515f = map;
    }

    @Override // com.google.android.gms.internal.play_billing.C17400Z1
    /* JADX INFO: renamed from: a */
    public final void mo21962a() {
        if (!this.f55513d) {
            if (this.f55511b > 0) {
                m22021d(0).f55497a.mo22062d();
                throw null;
            }
            Iterator it = m22019b().iterator();
            if (it.hasNext()) {
                ((InterfaceC17434g1) ((Map.Entry) it.next()).getKey()).mo22062d();
                throw null;
            }
        }
        super.mo21962a();
    }
}
