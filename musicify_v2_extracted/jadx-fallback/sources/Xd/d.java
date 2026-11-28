package Xd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@java.lang.Deprecated
public final class d extends p304oe.a {
    public static final android.os.Parcelable.Creator<Xd.d> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f26343a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f26344b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f26345c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.String f26346d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f26347e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f26348f;

    static {
            Xd.l r0 = new Xd.l
            r0.<init>()
            Xd.d.CREATOR = r0
            return
    }

    public d(java.lang.String r1, java.lang.String r2, java.lang.String r3, java.lang.String r4, boolean r5, int r6) {
            r0 = this;
            r0.<init>()
            p283ne.C5538m.h(r1)
            r0.f26343a = r1
            r0.f26344b = r2
            r0.f26345c = r3
            r0.f26346d = r4
            r0.f26347e = r5
            r0.f26348f = r6
            return
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            boolean r0 = r4 instanceof Xd.d
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            Xd.d r4 = (Xd.d) r4
            java.lang.String r0 = r4.f26343a
            java.lang.String r2 = r3.f26343a
            boolean r0 = p283ne.C5537l.a(r2, r0)
            if (r0 == 0) goto L40
            java.lang.String r0 = r3.f26346d
            java.lang.String r2 = r4.f26346d
            boolean r0 = p283ne.C5537l.a(r0, r2)
            if (r0 == 0) goto L40
            java.lang.String r0 = r3.f26344b
            java.lang.String r2 = r4.f26344b
            boolean r0 = p283ne.C5537l.a(r0, r2)
            if (r0 == 0) goto L40
            boolean r0 = r3.f26347e
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            boolean r2 = r4.f26347e
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            boolean r0 = p283ne.C5537l.a(r0, r2)
            if (r0 == 0) goto L40
            int r3 = r3.f26348f
            int r4 = r4.f26348f
            if (r3 != r4) goto L40
            r3 = 1
            return r3
        L40:
            return r1
    }

    public final int hashCode() {
            r4 = this;
            boolean r0 = r4.f26347e
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            int r1 = r4.f26348f
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.String r2 = r4.f26343a
            java.lang.String r3 = r4.f26344b
            java.lang.String r4 = r4.f26346d
            java.lang.Object[] r4 = new java.lang.Object[]{r2, r3, r4, r0, r1}
            int r4 = java.util.Arrays.hashCode(r4)
            return r4
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r3, int r4) {
            r2 = this;
            r4 = 20293(0x4f45, float:2.8437E-41)
            int r4 = com.google.android.gms.internal.measurement.C4609h0.x(r3, r4)
            r0 = 1
            java.lang.String r1 = r2.f26343a
            com.google.android.gms.internal.measurement.C4609h0.s(r3, r0, r1)
            r0 = 2
            java.lang.String r1 = r2.f26344b
            com.google.android.gms.internal.measurement.C4609h0.s(r3, r0, r1)
            r0 = 3
            java.lang.String r1 = r2.f26345c
            com.google.android.gms.internal.measurement.C4609h0.s(r3, r0, r1)
            java.lang.String r0 = r2.f26346d
            r1 = 4
            com.google.android.gms.internal.measurement.C4609h0.s(r3, r1, r0)
            r0 = 5
            com.google.android.gms.internal.measurement.C4609h0.w(r3, r0, r1)
            boolean r0 = r2.f26347e
            r3.writeInt(r0)
            r0 = 6
            com.google.android.gms.internal.measurement.C4609h0.w(r3, r0, r1)
            int r2 = r2.f26348f
            r3.writeInt(r2)
            com.google.android.gms.internal.measurement.C4609h0.y(r3, r4)
            return
    }
}
