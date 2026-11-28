package W;

/* JADX INFO: renamed from: W.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@android.annotation.SuppressLint({"BanParcelableUsage"})
public final class C2637e implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<W.C2637e> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f24490a;

    /* JADX INFO: renamed from: W.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements android.os.Parcelable.Creator<W.C2637e> {
        @Override // android.os.Parcelable.Creator
        public final W.C2637e createFromParcel(android.os.Parcel r1) {
                r0 = this;
                W.e r0 = new W.e
                int r1 = r1.readInt()
                r0.<init>(r1)
                return r0
        }

        @Override // android.os.Parcelable.Creator
        public final W.C2637e[] newArray(int r1) {
                r0 = this;
                W.e[] r0 = new W.C2637e[r1]
                return r0
        }
    }

    static {
            W.e$a r0 = new W.e$a
            r0.<init>()
            W.C2637e.CREATOR = r0
            return
    }

    public C2637e(int r1) {
            r0 = this;
            r0.<init>()
            r0.f24490a = r1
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
            boolean r1 = r4 instanceof W.C2637e
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            W.e r4 = (W.C2637e) r4
            int r3 = r3.f24490a
            int r4 = r4.f24490a
            if (r3 == r4) goto L13
            return r2
        L13:
            return r0
    }

    public final int hashCode() {
            r0 = this;
            int r0 = r0.f24490a
            int r0 = java.lang.Integer.hashCode(r0)
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "DefaultLazyKey(index="
            r0.<init>(r1)
            int r2 = r2.f24490a
            r1 = 41
            java.lang.String r2 = J3.C1366x.d(r0, r2, r1)
            return r2
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r1, int r2) {
            r0 = this;
            int r0 = r0.f24490a
            r1.writeInt(r0)
            return
    }
}
