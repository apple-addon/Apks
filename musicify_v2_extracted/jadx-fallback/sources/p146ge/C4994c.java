package p146ge;

/* JADX INFO: renamed from: ge.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4994c extends p304oe.a {
    public static final android.os.Parcelable.Creator<p146ge.C4994c> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f58773a;

    static {
            ge.u r0 = new ge.u
            r0.<init>()
            p146ge.C4994c.CREATOR = r0
            return
    }

    public C4994c() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.f58773a = r0
            return
    }

    public C4994c(java.lang.String r1) {
            r0 = this;
            r0.<init>()
            r0.f58773a = r1
            return
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            if (r2 != r1) goto L4
            r1 = 1
            return r1
        L4:
            boolean r0 = r2 instanceof p146ge.C4994c
            if (r0 != 0) goto La
            r1 = 0
            return r1
        La:
            ge.c r2 = (p146ge.C4994c) r2
            java.lang.String r1 = r1.f58773a
            java.lang.String r2 = r2.f58773a
            boolean r1 = p146ge.C4992a.d(r1, r2)
            return r1
    }

    public final int hashCode() {
            r0 = this;
            java.lang.String r0 = r0.f58773a
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            int r0 = java.util.Arrays.hashCode(r0)
            return r0
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r2, int r3) {
            r1 = this;
            r3 = 20293(0x4f45, float:2.8437E-41)
            int r3 = com.google.android.gms.internal.measurement.C4609h0.x(r2, r3)
            r0 = 2
            java.lang.String r1 = r1.f58773a
            com.google.android.gms.internal.measurement.C4609h0.s(r2, r0, r1)
            com.google.android.gms.internal.measurement.C4609h0.y(r2, r3)
            return
    }
}
