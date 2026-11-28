package com.google.android.material.datepicker;

/* JADX INFO: renamed from: com.google.android.material.datepicker.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4847e implements com.google.android.material.datepicker.C4843a.c {
    public static final android.os.Parcelable.Creator<com.google.android.material.datepicker.C4847e> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f54660a;

    /* JADX INFO: renamed from: com.google.android.material.datepicker.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements android.os.Parcelable.Creator<com.google.android.material.datepicker.C4847e> {
        @Override // android.os.Parcelable.Creator
        public final com.google.android.material.datepicker.C4847e createFromParcel(android.os.Parcel r3) {
                r2 = this;
                com.google.android.material.datepicker.e r2 = new com.google.android.material.datepicker.e
                long r0 = r3.readLong()
                r2.<init>(r0)
                return r2
        }

        @Override // android.os.Parcelable.Creator
        public final com.google.android.material.datepicker.C4847e[] newArray(int r1) {
                r0 = this;
                com.google.android.material.datepicker.e[] r0 = new com.google.android.material.datepicker.C4847e[r1]
                return r0
        }
    }

    static {
            com.google.android.material.datepicker.e$a r0 = new com.google.android.material.datepicker.e$a
            r0.<init>()
            com.google.android.material.datepicker.C4847e.CREATOR = r0
            return
    }

    public C4847e(long r1) {
            r0 = this;
            r0.<init>()
            r0.f54660a = r1
            return
    }

    @Override // com.google.android.material.datepicker.C4843a.c
    public final boolean H(long r3) {
            r2 = this;
            long r0 = r2.f54660a
            int r2 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r2 < 0) goto L8
            r2 = 1
            return r2
        L8:
            r2 = 0
            return r2
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
            r0 = this;
            r0 = 0
            return r0
    }

    public final boolean equals(java.lang.Object r6) {
            r5 = this;
            r0 = 1
            if (r5 != r6) goto L4
            return r0
        L4:
            boolean r1 = r6 instanceof com.google.android.material.datepicker.C4847e
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.google.android.material.datepicker.e r6 = (com.google.android.material.datepicker.C4847e) r6
            long r3 = r5.f54660a
            long r5 = r6.f54660a
            int r5 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r5 != 0) goto L15
            return r0
        L15:
            return r2
    }

    public final int hashCode() {
            r2 = this;
            long r0 = r2.f54660a
            java.lang.Long r2 = java.lang.Long.valueOf(r0)
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            int r2 = java.util.Arrays.hashCode(r2)
            return r2
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r3, int r4) {
            r2 = this;
            long r0 = r2.f54660a
            r3.writeLong(r0)
            return
    }
}
