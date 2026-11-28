package Xd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@java.lang.Deprecated
public final class f extends p304oe.a {
    public static final android.os.Parcelable.Creator<Xd.f> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.app.PendingIntent f26352a;

    static {
            Xd.r r0 = new Xd.r
            r0.<init>()
            Xd.f.CREATOR = r0
            return
    }

    public f(android.app.PendingIntent r1) {
            r0 = this;
            r0.<init>()
            p283ne.C5538m.h(r1)
            r0.f26352a = r1
            return
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof Xd.f
            if (r0 != 0) goto L6
            r1 = 0
            return r1
        L6:
            Xd.f r2 = (Xd.f) r2
            android.app.PendingIntent r1 = r1.f26352a
            android.app.PendingIntent r2 = r2.f26352a
            boolean r1 = p283ne.C5537l.a(r1, r2)
            return r1
    }

    public final int hashCode() {
            r0 = this;
            android.app.PendingIntent r0 = r0.f26352a
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            int r0 = java.util.Arrays.hashCode(r0)
            return r0
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r3, int r4) {
            r2 = this;
            r0 = 20293(0x4f45, float:2.8437E-41)
            int r0 = com.google.android.gms.internal.measurement.C4609h0.x(r3, r0)
            r1 = 1
            android.app.PendingIntent r2 = r2.f26352a
            com.google.android.gms.internal.measurement.C4609h0.r(r3, r1, r2, r4)
            com.google.android.gms.internal.measurement.C4609h0.y(r3, r0)
            return
    }
}
