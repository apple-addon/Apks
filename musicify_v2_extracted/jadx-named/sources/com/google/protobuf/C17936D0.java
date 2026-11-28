package com.google.protobuf;

import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.google.protobuf.D0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17936D0 extends C17938E0<Object, Object> {
    @Override // com.google.protobuf.C17938E0
    /* JADX INFO: renamed from: h */
    public final void mo23200h() {
        if (!this.f57130d) {
            for (int i10 = 0; i10 < this.f57128b.size(); i10++) {
                Map.Entry<Object, Object> entryM23209c = m23209c(i10);
                if (((C17935D.c) entryM23209c.getKey()).mo23196i()) {
                    entryM23209c.setValue(Collections.unmodifiableList((List) entryM23209c.getValue()));
                }
            }
            for (Map.Entry<Object, Object> entry : m23210d()) {
                if (((C17935D.c) entry.getKey()).mo23196i()) {
                    entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                }
            }
        }
        super.mo23200h();
    }

    @Override // com.google.protobuf.C17938E0, java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object put(Object obj, Object obj2) {
        return put((Comparable) obj, obj2);
    }
}
