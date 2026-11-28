package com.google.android.gms.internal.cast;

import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.t7 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16877t7 extends C16913x7 {
    public C16877t7() {
        Map map = Collections.EMPTY_MAP;
        this.f54811c = map;
        this.f54814f = map;
    }

    @Override // com.google.android.gms.internal.cast.C16913x7
    /* JADX INFO: renamed from: a */
    public final void mo20705a() {
        if (!this.f54812d) {
            if (this.f54810b > 0) {
                ((InterfaceC16506B6) m20721b(0).f54769a).mo20372f();
                throw null;
            }
            Iterator it = m20722c().iterator();
            if (it.hasNext()) {
                ((InterfaceC16506B6) ((Map.Entry) it.next()).getKey()).mo20372f();
                throw null;
            }
        }
        super.mo20705a();
    }
}
