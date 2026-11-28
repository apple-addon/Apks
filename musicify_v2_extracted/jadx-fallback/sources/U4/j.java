package U4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@android.annotation.SuppressLint({"BanParcelableUsage"})
public final class j implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<U4.j> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f22082a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements android.os.Parcelable.Creator<U4.j> {
        @Override // android.os.Parcelable.Creator
        public final U4.j createFromParcel(android.os.Parcel r1) {
                r0 = this;
                java.lang.String r0 = "parcel"
                kotlin.jvm.internal.l.g(r1, r0)
                U4.j r0 = new U4.j
                int r1 = r1.readInt()
                r0.<init>(r1)
                return r0
        }

        @Override // android.os.Parcelable.Creator
        public final U4.j[] newArray(int r1) {
                r0 = this;
                U4.j[] r0 = new U4.j[r1]
                return r0
        }
    }

    static {
            U4.j$a r0 = new U4.j$a
            r0.<init>()
            U4.j.CREATOR = r0
            return
    }

    public j(int r1) {
            r0 = this;
            r0.<init>()
            r0.f22082a = r1
            return
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
            r0 = this;
            r0 = 0
            return r0
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof U4.j
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            U4.j r4 = (U4.j) r4
            int r3 = r3.f22082a
            int r4 = r4.f22082a
            if (r3 == r4) goto L13
            return r2
        L13:
            return r0
    }

    public final int hashCode() {
            r0 = this;
            int r0 = r0.f22082a
            int r0 = java.lang.Integer.hashCode(r0)
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "PagingPlaceholderKey(index="
            r0.<init>(r1)
            int r2 = r2.f22082a
            r1 = 41
            java.lang.String r2 = J3.C1366x.d(r0, r2, r1)
            return r2
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r1, int r2) {
            r0 = this;
            java.lang.String r2 = "parcel"
            kotlin.jvm.internal.l.g(r1, r2)
            int r0 = r0.f22082a
            r1.writeInt(r0)
            return
    }
}
