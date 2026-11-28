package p152h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@android.annotation.SuppressLint({"BanParcelableUsage"})
public final class a implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<p152h.a> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f58945a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.content.Intent f58946b;

    /* JADX INFO: renamed from: h.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0697a implements android.os.Parcelable.Creator<p152h.a> {
        @Override // android.os.Parcelable.Creator
        public final p152h.a createFromParcel(android.os.Parcel r3) {
                r2 = this;
                java.lang.String r2 = "parcel"
                kotlin.jvm.internal.l.g(r3, r2)
                h.a r2 = new h.a
                int r0 = r3.readInt()
                int r1 = r3.readInt()
                if (r1 != 0) goto L13
                r3 = 0
                goto L1b
            L13:
                android.os.Parcelable$Creator r1 = android.content.Intent.CREATOR
                java.lang.Object r3 = r1.createFromParcel(r3)
                android.content.Intent r3 = (android.content.Intent) r3
            L1b:
                r2.<init>(r0, r3)
                return r2
        }

        @Override // android.os.Parcelable.Creator
        public final p152h.a[] newArray(int r1) {
                r0 = this;
                h.a[] r0 = new p152h.a[r1]
                return r0
        }
    }

    static {
            h.a$a r0 = new h.a$a
            r0.<init>()
            p152h.a.CREATOR = r0
            return
    }

    public a(int r1, android.content.Intent r2) {
            r0 = this;
            r0.<init>()
            r0.f58945a = r1
            r0.f58946b = r2
            return
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
            r0 = this;
            r0 = 0
            return r0
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ActivityResult{resultCode="
            r0.<init>(r1)
            r1 = -1
            int r2 = r3.f58945a
            if (r2 == r1) goto L16
            if (r2 == 0) goto L13
            java.lang.String r1 = java.lang.String.valueOf(r2)
            goto L18
        L13:
            java.lang.String r1 = "RESULT_CANCELED"
            goto L18
        L16:
            java.lang.String r1 = "RESULT_OK"
        L18:
            r0.append(r1)
            java.lang.String r1 = ", data="
            r0.append(r1)
            android.content.Intent r3 = r3.f58946b
            r0.append(r3)
            r3 = 125(0x7d, float:1.75E-43)
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r2, int r3) {
            r1 = this;
            java.lang.String r0 = "dest"
            kotlin.jvm.internal.l.g(r2, r0)
            int r0 = r1.f58945a
            r2.writeInt(r0)
            android.content.Intent r1 = r1.f58946b
            if (r1 != 0) goto L10
            r0 = 0
            goto L11
        L10:
            r0 = 1
        L11:
            r2.writeInt(r0)
            if (r1 == 0) goto L19
            r1.writeToParcel(r2, r3)
        L19:
            return
    }
}
