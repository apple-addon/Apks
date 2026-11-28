package Sa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class Q implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<Sa.Q> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.io.Serializable f19232a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f19233b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f19234c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements android.os.Parcelable.Creator<Sa.Q> {
        @Override // android.os.Parcelable.Creator
        public final Sa.Q createFromParcel(android.os.Parcel r3) {
                r2 = this;
                java.lang.String r2 = "parcel"
                kotlin.jvm.internal.l.g(r3, r2)
                Sa.Q r2 = new Sa.Q
                java.io.Serializable r0 = r3.readSerializable()
                java.lang.String r1 = r3.readString()
                java.lang.String r3 = r3.readString()
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // android.os.Parcelable.Creator
        public final Sa.Q[] newArray(int r1) {
                r0 = this;
                Sa.Q[] r0 = new Sa.Q[r1]
                return r0
        }
    }

    static {
            Sa.Q$a r0 = new Sa.Q$a
            r0.<init>()
            Sa.Q.CREATOR = r0
            return
    }

    public Q(java.io.Serializable r2, java.lang.String r3, java.lang.String r4) {
            r1 = this;
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "displayValue"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.f19232a = r2
            r1.f19233b = r3
            r1.f19234c = r4
            return
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
            r0 = this;
            r0 = 0
            return r0
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof Sa.Q
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            Sa.Q r5 = (Sa.Q) r5
            java.io.Serializable r1 = r5.f19232a
            java.io.Serializable r3 = r4.f19232a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.String r1 = r4.f19233b
            java.lang.String r3 = r5.f19233b
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            java.lang.String r4 = r4.f19234c
            java.lang.String r5 = r5.f19234c
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L2d
            return r2
        L2d:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            java.io.Serializable r0 = r3.f19232a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            java.lang.String r2 = r3.f19233b
            int r0 = J3.C.a(r0, r1, r2)
            java.lang.String r3 = r3.f19234c
            if (r3 != 0) goto L15
            r3 = 0
            goto L19
        L15:
            int r3 = r3.hashCode()
        L19:
            int r0 = r0 + r3
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "SelectionItem(value="
            r0.<init>(r1)
            java.io.Serializable r1 = r2.f19232a
            r0.append(r1)
            java.lang.String r1 = ", displayValue="
            r0.append(r1)
            java.lang.String r1 = r2.f19233b
            r0.append(r1)
            java.lang.String r1 = ", secondaryValue="
            r0.append(r1)
            java.lang.String r2 = r2.f19234c
            java.lang.String r1 = ")"
            java.lang.String r2 = J3.B.a(r0, r2, r1)
            return r2
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r1, int r2) {
            r0 = this;
            java.lang.String r2 = "dest"
            kotlin.jvm.internal.l.g(r1, r2)
            java.io.Serializable r2 = r0.f19232a
            r1.writeSerializable(r2)
            java.lang.String r2 = r0.f19233b
            r1.writeString(r2)
            java.lang.String r0 = r0.f19234c
            r1.writeString(r0)
            return
    }
}
