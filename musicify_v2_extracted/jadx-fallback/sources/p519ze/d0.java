package p519ze;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d0 extends p304oe.a {
    public static final android.os.Parcelable.Creator<p519ze.d0> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.ArrayList f87468a;

    static {
            ze.e0 r0 = new ze.e0
            r0.<init>()
            p519ze.d0.CREATOR = r0
            return
    }

    public d0(java.util.ArrayList r1) {
            r0 = this;
            r0.<init>()
            p283ne.C5538m.h(r1)
            r0.f87468a = r1
            return
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof p519ze.d0
            if (r0 != 0) goto L5
            goto L1b
        L5:
            ze.d0 r2 = (p519ze.d0) r2
            java.util.ArrayList r0 = r2.f87468a
            java.util.ArrayList r1 = r1.f87468a
            boolean r0 = r1.containsAll(r0)
            if (r0 == 0) goto L1b
            java.util.ArrayList r2 = r2.f87468a
            boolean r1 = r2.containsAll(r1)
            if (r1 == 0) goto L1b
            r1 = 1
            return r1
        L1b:
            r1 = 0
            return r1
    }

    public final int hashCode() {
            r1 = this;
            java.util.HashSet r0 = new java.util.HashSet
            java.util.ArrayList r1 = r1.f87468a
            r0.<init>(r1)
            java.lang.Object[] r1 = new java.lang.Object[]{r0}
            int r1 = java.util.Arrays.hashCode(r1)
            return r1
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r2, int r3) {
            r1 = this;
            r3 = 20293(0x4f45, float:2.8437E-41)
            int r3 = com.google.android.gms.internal.measurement.C4609h0.x(r2, r3)
            r0 = 1
            java.util.ArrayList r1 = r1.f87468a
            com.google.android.gms.internal.measurement.C4609h0.v(r2, r0, r1)
            com.google.android.gms.internal.measurement.C4609h0.y(r2, r3)
            return
    }
}
