package com.google.android.gms.internal.play_billing;

import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.w1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4829w1 implements Map.Entry {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map.Entry f54176a;

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f54176a.getKey();
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        C4837y1 c4837y1 = (C4837y1) this.f54176a.getValue();
        if (c4837y1 == null) {
            return null;
        }
        return c4837y1.a();
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (!(obj instanceof L1)) {
            throw new IllegalArgumentException("Lazy field only supports MessageLite values.");
        }
        Map.Entry entry = this.f54176a;
        L1 l10 = ((C4837y1) entry.getValue()).f54181d;
        entry.setValue(new C4837y1((L1) obj));
        return l10;
    }
}
