package com.google.crypto.tink.shaded.protobuf;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.h0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17747h0 extends C17749i0<Object, Object> {
    @Override // com.google.crypto.tink.shaded.protobuf.C17749i0
    /* JADX INFO: renamed from: h */
    public final void mo22807h() {
        if (!this.f56936d) {
            for (int i10 = 0; i10 < this.f56934b.size(); i10++) {
                ((C17768s.b) m22843c(i10).getKey()).getClass();
            }
            Iterator<Map.Entry<Object, Object>> it = m22844d().iterator();
            while (it.hasNext()) {
                ((C17768s.b) it.next().getKey()).getClass();
            }
        }
        super.mo22807h();
    }
}
