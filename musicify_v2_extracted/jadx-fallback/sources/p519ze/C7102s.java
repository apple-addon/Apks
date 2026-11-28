package p519ze;

/* JADX INFO: renamed from: ze.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7102s extends p304oe.a {
    public static final android.os.Parcelable.Creator<p519ze.C7102s> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p519ze.C7102s.a f87501a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f87502b;

    /* JADX INFO: renamed from: ze.s$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final enum a extends java.lang.Enum<p519ze.C7102s.a> implements android.os.Parcelable {
        public static final android.os.Parcelable.Creator<p519ze.C7102s.a> CREATOR = null;
        public static final p519ze.C7102s.a NOT_SUPPORTED = null;
        public static final p519ze.C7102s.a PRESENT = null;
        public static final p519ze.C7102s.a SUPPORTED = null;
        private static final /* synthetic */ p519ze.C7102s.a[] zza = null;
        private final java.lang.String zzb;

        static {
                ze.s$a r0 = new ze.s$a
                r1 = 0
                java.lang.String r2 = "present"
                java.lang.String r3 = "PRESENT"
                r0.<init>(r3, r1, r2)
                p519ze.C7102s.a.PRESENT = r0
                ze.s$a r1 = new ze.s$a
                r2 = 1
                java.lang.String r3 = "supported"
                java.lang.String r4 = "SUPPORTED"
                r1.<init>(r4, r2, r3)
                p519ze.C7102s.a.SUPPORTED = r1
                ze.s$a r2 = new ze.s$a
                r3 = 2
                java.lang.String r4 = "not-supported"
                java.lang.String r5 = "NOT_SUPPORTED"
                r2.<init>(r5, r3, r4)
                p519ze.C7102s.a.NOT_SUPPORTED = r2
                ze.s$a[] r0 = new p519ze.C7102s.a[]{r0, r1, r2}
                p519ze.C7102s.a.zza = r0
                ze.S r0 = new ze.S
                r0.<init>()
                p519ze.C7102s.a.CREATOR = r0
                return
        }

        public a(java.lang.String r1, int r2, java.lang.String r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.zzb = r3
                return
        }

        public static p519ze.C7102s.a a(java.lang.String r5) throws p519ze.C7102s.b {
                ze.s$a[] r0 = values()
                int r1 = r0.length
                r2 = 0
            L6:
                if (r2 >= r1) goto L16
                r3 = r0[r2]
                java.lang.String r4 = r3.zzb
                boolean r4 = r5.equals(r4)
                if (r4 == 0) goto L13
                return r3
            L13:
                int r2 = r2 + 1
                goto L6
            L16:
                ze.s$b r0 = new ze.s$b
                java.lang.String r1 = "TokenBindingStatus "
                java.lang.String r2 = " not supported"
                java.lang.String r5 = F9.j.c(r1, r5, r2)
                r0.<init>(r5)
                throw r0
        }

        public static p519ze.C7102s.a valueOf(java.lang.String r1) {
                java.lang.Class<ze.s$a> r0 = p519ze.C7102s.a.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                ze.s$a r1 = (p519ze.C7102s.a) r1
                return r1
        }

        public static p519ze.C7102s.a[] values() {
                ze.s$a[] r0 = p519ze.C7102s.a.zza
                java.lang.Object r0 = r0.clone()
                ze.s$a[] r0 = (p519ze.C7102s.a[]) r0
                return r0
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
                r0 = this;
                r0 = 0
                return r0
        }

        @Override // java.lang.Enum
        public final java.lang.String toString() {
                r0 = this;
                java.lang.String r0 = r0.zzb
                return r0
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(android.os.Parcel r1, int r2) {
                r0 = this;
                java.lang.String r0 = r0.zzb
                r1.writeString(r0)
                return
        }
    }

    /* JADX INFO: renamed from: ze.s$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b extends java.lang.Exception {
    }

    static {
            ze.T r0 = new ze.T
            r0.<init>()
            p519ze.C7102s.CREATOR = r0
            ze.s r0 = new ze.s
            ze.s$a r1 = p519ze.C7102s.a.SUPPORTED
            java.lang.String r1 = r1.toString()
            r2 = 0
            r0.<init>(r1, r2)
            ze.s r0 = new ze.s
            ze.s$a r1 = p519ze.C7102s.a.NOT_SUPPORTED
            java.lang.String r1 = r1.toString()
            r0.<init>(r1, r2)
            return
    }

    public C7102s(java.lang.String r1, java.lang.String r2) {
            r0 = this;
            r0.<init>()
            p283ne.C5538m.h(r1)
            ze.s$a r1 = p519ze.C7102s.a.a(r1)     // Catch: p519ze.C7102s.b -> Lf
            r0.f87501a = r1     // Catch: p519ze.C7102s.b -> Lf
            r0.f87502b = r2
            return
        Lf:
            r0 = move-exception
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            r1.<init>(r0)
            throw r1
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            boolean r0 = r4 instanceof p519ze.C7102s
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            ze.s r4 = (p519ze.C7102s) r4
            ze.s$a r0 = r4.f87501a
            ze.s$a r2 = r3.f87501a
            boolean r0 = com.apple.android.music.library3.Q0.J(r2, r0)
            if (r0 == 0) goto L1e
            java.lang.String r3 = r3.f87502b
            java.lang.String r4 = r4.f87502b
            boolean r3 = com.apple.android.music.library3.Q0.J(r3, r4)
            if (r3 == 0) goto L1e
            r3 = 1
            return r3
        L1e:
            return r1
    }

    public final int hashCode() {
            r1 = this;
            ze.s$a r0 = r1.f87501a
            java.lang.String r1 = r1.f87502b
            java.lang.Object[] r1 = new java.lang.Object[]{r0, r1}
            int r1 = java.util.Arrays.hashCode(r1)
            return r1
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r3, int r4) {
            r2 = this;
            r4 = 20293(0x4f45, float:2.8437E-41)
            int r4 = com.google.android.gms.internal.measurement.C4609h0.x(r3, r4)
            ze.s$a r0 = r2.f87501a
            java.lang.String r0 = r0.toString()
            r1 = 2
            com.google.android.gms.internal.measurement.C4609h0.s(r3, r1, r0)
            r0 = 3
            java.lang.String r2 = r2.f87502b
            com.google.android.gms.internal.measurement.C4609h0.s(r3, r0, r2)
            com.google.android.gms.internal.measurement.C4609h0.y(r3, r4)
            return
    }
}
