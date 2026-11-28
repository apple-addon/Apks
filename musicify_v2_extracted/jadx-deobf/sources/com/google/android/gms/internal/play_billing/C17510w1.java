package com.google.android.gms.internal.play_billing;

import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.w1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17510w1 implements Map.Entry {

    /* JADX INFO: renamed from: a */
    public final Map.Entry f55621a;

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f55621a.getKey();
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        C17518y1 c17518y1 = (C17518y1) this.f55621a.getValue();
        if (c17518y1 == null) {
            return null;
        }
        return c17518y1.m22179a();
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (!(obj instanceof InterfaceC17345L1)) {
            throw new IllegalArgumentException("Lazy field only supports MessageLite values.");
        }
        Map.Entry entry = this.f55621a;
        InterfaceC17345L1 interfaceC17345L1 = ((C17518y1) entry.getValue()).f55626d;
        entry.setValue(new C17518y1((InterfaceC17345L1) obj));
        return interfaceC17345L1;
    }
}
