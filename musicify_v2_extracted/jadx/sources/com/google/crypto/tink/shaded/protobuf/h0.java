package com.google.crypto.tink.shaded.protobuf;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class h0 extends i0<Object, Object> {
    @Override // com.google.crypto.tink.shaded.protobuf.i0
    public final void h() {
        if (!this.f55462d) {
            for (int i10 = 0; i10 < this.f55460b.size(); i10++) {
                ((C4867s.b) c(i10).getKey()).getClass();
            }
            Iterator<Map.Entry<Object, Object>> it = d().iterator();
            while (it.hasNext()) {
                ((C4867s.b) it.next().getKey()).getClass();
            }
        }
        super.h();
    }
}
