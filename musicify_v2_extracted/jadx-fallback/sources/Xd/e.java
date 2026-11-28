package Xd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@java.lang.Deprecated
public final class e extends p304oe.a {
    public static final android.os.Parcelable.Creator<Xd.e> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Xd.g f26349a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f26350b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f26351c;

    static {
            Xd.q r0 = new Xd.q
            r0.<init>()
            Xd.e.CREATOR = r0
            return
    }

    public e(Xd.g r1, java.lang.String r2, int r3) {
            r0 = this;
            r0.<init>()
            p283ne.C5538m.h(r1)
            r0.f26349a = r1
            r0.f26350b = r2
            r0.f26351c = r3
            return
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            boolean r0 = r4 instanceof Xd.e
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            Xd.e r4 = (Xd.e) r4
            Xd.g r0 = r4.f26349a
            Xd.g r2 = r3.f26349a
            boolean r0 = p283ne.C5537l.a(r2, r0)
            if (r0 == 0) goto L24
            java.lang.String r0 = r3.f26350b
            java.lang.String r2 = r4.f26350b
            boolean r0 = p283ne.C5537l.a(r0, r2)
            if (r0 == 0) goto L24
            int r3 = r3.f26351c
            int r4 = r4.f26351c
            if (r3 != r4) goto L24
            r3 = 1
            return r3
        L24:
            return r1
    }

    public final int hashCode() {
            r1 = this;
            Xd.g r0 = r1.f26349a
            java.lang.String r1 = r1.f26350b
            java.lang.Object[] r1 = new java.lang.Object[]{r0, r1}
            int r1 = java.util.Arrays.hashCode(r1)
            return r1
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r4, int r5) {
            r3 = this;
            r0 = 20293(0x4f45, float:2.8437E-41)
            int r0 = com.google.android.gms.internal.measurement.C4609h0.x(r4, r0)
            r1 = 1
            Xd.g r2 = r3.f26349a
            com.google.android.gms.internal.measurement.C4609h0.r(r4, r1, r2, r5)
            r5 = 2
            java.lang.String r1 = r3.f26350b
            com.google.android.gms.internal.measurement.C4609h0.s(r4, r5, r1)
            r5 = 4
            r1 = 3
            com.google.android.gms.internal.measurement.C4609h0.w(r4, r1, r5)
            int r3 = r3.f26351c
            r4.writeInt(r3)
            com.google.android.gms.internal.measurement.C4609h0.y(r4, r0)
            return
    }
}
