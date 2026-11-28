package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.b1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17409b1 {

    /* JADX INFO: renamed from: a */
    public final Object f55522a;

    /* JADX INFO: renamed from: b */
    public final int f55523b;

    public C17409b1(Object obj, int i10) {
        this.f55522a = obj;
        this.f55523b = i10;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C17409b1)) {
            return false;
        }
        C17409b1 c17409b1 = (C17409b1) obj;
        return this.f55522a == c17409b1.f55522a && this.f55523b == c17409b1.f55523b;
    }

    public final int hashCode() {
        return (System.identityHashCode(this.f55522a) * 65535) + this.f55523b;
    }
}
