package com.google.android.gms.common.api;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Scope extends p304oe.a implements com.google.android.gms.common.internal.ReflectedParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.common.api.Scope> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f52820a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f52821b;

    static {
            ke.r r0 = new ke.r
            r0.<init>()
            com.google.android.gms.common.api.Scope.CREATOR = r0
            return
    }

    public Scope(int r2, java.lang.String r3) {
            r1 = this;
            r1.<init>()
            java.lang.String r0 = "scopeUri must not be null or empty"
            p283ne.C5538m.f(r3, r0)
            r1.f52820a = r2
            r1.f52821b = r3
            return
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            if (r1 != r2) goto L4
            r1 = 1
            return r1
        L4:
            boolean r0 = r2 instanceof com.google.android.gms.common.api.Scope
            if (r0 != 0) goto La
            r1 = 0
            return r1
        La:
            com.google.android.gms.common.api.Scope r2 = (com.google.android.gms.common.api.Scope) r2
            java.lang.String r2 = r2.f52821b
            java.lang.String r1 = r1.f52821b
            boolean r1 = r1.equals(r2)
            return r1
    }

    public final int hashCode() {
            r0 = this;
            java.lang.String r0 = r0.f52821b
            int r0 = r0.hashCode()
            return r0
    }

    public final java.lang.String toString() {
            r0 = this;
            java.lang.String r0 = r0.f52821b
            return r0
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r3, int r4) {
            r2 = this;
            r4 = 20293(0x4f45, float:2.8437E-41)
            int r4 = com.google.android.gms.internal.measurement.C4609h0.x(r3, r4)
            r0 = 4
            r1 = 1
            com.google.android.gms.internal.measurement.C4609h0.w(r3, r1, r0)
            int r0 = r2.f52820a
            r3.writeInt(r0)
            r0 = 2
            java.lang.String r2 = r2.f52821b
            com.google.android.gms.internal.measurement.C4609h0.s(r3, r0, r2)
            com.google.android.gms.internal.measurement.C4609h0.y(r3, r4)
            return
    }
}
