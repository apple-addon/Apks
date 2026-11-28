package com.google.android.gms.internal.cast;

import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.T6 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16649T6 implements Map.Entry {

    /* JADX INFO: renamed from: a */
    public final Map.Entry f54435a;

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f54435a.getKey();
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        if (((C16665V6) this.f54435a.getValue()) == null) {
            return null;
        }
        throw null;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (!(obj instanceof InterfaceC16778i7)) {
            throw new IllegalArgumentException("LazyField now only used for MessageSet, and the value of MessageSet must be an instance of MessageLite");
        }
        C16665V6 c16665v6 = (C16665V6) this.f54435a.getValue();
        InterfaceC16778i7 interfaceC16778i7 = c16665v6.f54461a;
        c16665v6.f54462b = null;
        c16665v6.f54461a = (InterfaceC16778i7) obj;
        return interfaceC16778i7;
    }
}
