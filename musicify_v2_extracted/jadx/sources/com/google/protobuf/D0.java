package com.google.protobuf;

import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class D0 extends E0<Object, Object> {
    @Override // com.google.protobuf.E0
    public final void h() {
        if (!this.f55653d) {
            for (int i10 = 0; i10 < this.f55651b.size(); i10++) {
                Map.Entry<Object, Object> entryC = c(i10);
                if (((D.c) entryC.getKey()).i()) {
                    entryC.setValue(Collections.unmodifiableList((List) entryC.getValue()));
                }
            }
            for (Map.Entry<Object, Object> entry : d()) {
                if (((D.c) entry.getKey()).i()) {
                    entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                }
            }
        }
        super.h();
    }

    @Override // com.google.protobuf.E0, java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object put(Object obj, Object obj2) {
        return put((Comparable) obj, obj2);
    }
}
