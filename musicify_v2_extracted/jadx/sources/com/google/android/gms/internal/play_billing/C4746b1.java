package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.b1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4746b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f54077a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f54078b;

    public C4746b1(Object obj, int i10) {
        this.f54077a = obj;
        this.f54078b = i10;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C4746b1)) {
            return false;
        }
        C4746b1 c4746b1 = (C4746b1) obj;
        return this.f54077a == c4746b1.f54077a && this.f54078b == c4746b1.f54078b;
    }

    public final int hashCode() {
        return (System.identityHashCode(this.f54077a) * 65535) + this.f54078b;
    }
}
