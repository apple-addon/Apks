package p079db;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class a implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<p079db.a> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f56685a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f56686b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f56687c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.String f56688d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f56689e;

    /* JADX INFO: renamed from: db.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0661a implements android.os.Parcelable.Creator<p079db.a> {
        @Override // android.os.Parcelable.Creator
        public final p079db.a createFromParcel(android.os.Parcel r7) {
                r6 = this;
                java.lang.String r6 = "parcel"
                kotlin.jvm.internal.l.g(r7, r6)
                db.a r0 = new db.a
                java.lang.String r1 = r7.readString()
                java.lang.String r2 = r7.readString()
                java.lang.String r3 = r7.readString()
                java.lang.String r5 = r7.readString()
                int r6 = r7.readInt()
                if (r6 == 0) goto L20
                r6 = 1
            L1e:
                r4 = r6
                goto L22
            L20:
                r6 = 0
                goto L1e
            L22:
                r0.<init>(r1, r2, r3, r4, r5)
                return r0
        }

        @Override // android.os.Parcelable.Creator
        public final p079db.a[] newArray(int r1) {
                r0 = this;
                db.a[] r0 = new p079db.a[r1]
                return r0
        }
    }

    static {
            db.a$a r0 = new db.a$a
            r0.<init>()
            p079db.a.CREATOR = r0
            return
    }

    public a(java.lang.String r2, java.lang.String r3, java.lang.String r4, boolean r5, java.lang.String r6) {
            r1 = this;
            java.lang.String r0 = "id"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "title"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.f56685a = r2
            r1.f56686b = r3
            r1.f56687c = r4
            r1.f56688d = r6
            r1.f56689e = r5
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
            boolean r1 = r5 instanceof p079db.a
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            db.a r5 = (p079db.a) r5
            java.lang.String r1 = r5.f56685a
            java.lang.String r3 = r4.f56685a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.String r1 = r4.f56686b
            java.lang.String r3 = r5.f56686b
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            java.lang.String r1 = r4.f56687c
            java.lang.String r3 = r5.f56687c
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            java.lang.String r1 = r4.f56688d
            java.lang.String r3 = r5.f56688d
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L38
            return r2
        L38:
            boolean r4 = r4.f56689e
            boolean r5 = r5.f56689e
            if (r4 == r5) goto L3f
            return r2
        L3f:
            return r0
    }

    public final int hashCode() {
            r4 = this;
            java.lang.String r0 = r4.f56685a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            java.lang.String r2 = r4.f56686b
            int r0 = J3.C.a(r0, r1, r2)
            r2 = 0
            java.lang.String r3 = r4.f56687c
            if (r3 != 0) goto L16
            r3 = r2
            goto L1a
        L16:
            int r3 = r3.hashCode()
        L1a:
            int r0 = r0 + r3
            int r0 = r0 * r1
            java.lang.String r3 = r4.f56688d
            if (r3 != 0) goto L21
            goto L25
        L21:
            int r2 = r3.hashCode()
        L25:
            int r0 = r0 + r2
            int r0 = r0 * r1
            boolean r4 = r4.f56689e
            int r4 = java.lang.Boolean.hashCode(r4)
            int r4 = r4 + r0
            return r4
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "EditPlaylistItem(id="
            r0.<init>(r1)
            java.lang.String r1 = r2.f56685a
            r0.append(r1)
            java.lang.String r1 = ", title="
            r0.append(r1)
            java.lang.String r1 = r2.f56686b
            r0.append(r1)
            java.lang.String r1 = ", subtitle="
            r0.append(r1)
            java.lang.String r1 = r2.f56687c
            r0.append(r1)
            java.lang.String r1 = ", imageUrl="
            r0.append(r1)
            java.lang.String r1 = r2.f56688d
            r0.append(r1)
            java.lang.String r1 = ", isShared="
            r0.append(r1)
            boolean r2 = r2.f56689e
            java.lang.String r1 = ")"
            java.lang.String r2 = J3.C1340h.b(r0, r2, r1)
            return r2
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r1, int r2) {
            r0 = this;
            java.lang.String r2 = "dest"
            kotlin.jvm.internal.l.g(r1, r2)
            java.lang.String r2 = r0.f56685a
            r1.writeString(r2)
            java.lang.String r2 = r0.f56686b
            r1.writeString(r2)
            java.lang.String r2 = r0.f56687c
            r1.writeString(r2)
            java.lang.String r2 = r0.f56688d
            r1.writeString(r2)
            boolean r0 = r0.f56689e
            r1.writeInt(r0)
            return
    }
}
