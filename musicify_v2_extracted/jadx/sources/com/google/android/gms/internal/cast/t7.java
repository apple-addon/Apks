package com.google.android.gms.internal.cast;

import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class t7 extends x7 {
    public t7() {
        Map map = Collections.EMPTY_MAP;
        this.f53370c = map;
        this.f53373f = map;
    }

    @Override // com.google.android.gms.internal.cast.x7
    public final void a() {
        if (!this.f53371d) {
            if (this.f53369b > 0) {
                ((B6) b(0).f53328a).f();
                throw null;
            }
            Iterator it = c().iterator();
            if (it.hasNext()) {
                ((B6) ((Map.Entry) it.next()).getKey()).f();
                throw null;
            }
        }
        super.a();
    }
}
