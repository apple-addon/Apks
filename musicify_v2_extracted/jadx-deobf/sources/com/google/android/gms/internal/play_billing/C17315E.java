package com.google.android.gms.internal.play_billing;

import p006A6.C0087m;
import p118F9.C1365k;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.E */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17315E {

    /* JADX INFO: renamed from: a */
    public final Object f55389a;

    /* JADX INFO: renamed from: b */
    public final Object f55390b;

    /* JADX INFO: renamed from: c */
    public final Object f55391c;

    public C17315E(Object obj, Object obj2, Object obj3) {
        this.f55389a = obj;
        this.f55390b = obj2;
        this.f55391c = obj3;
    }

    /* JADX INFO: renamed from: a */
    public final IllegalArgumentException m21808a() {
        Object obj = this.f55389a;
        String strValueOf = String.valueOf(obj);
        String strValueOf2 = String.valueOf(this.f55390b);
        return new IllegalArgumentException(C1365k.m2299c(C0087m.m226b("Multiple entries with same key: ", strValueOf, "=", strValueOf2, " and "), String.valueOf(obj), "=", String.valueOf(this.f55391c)));
    }
}
