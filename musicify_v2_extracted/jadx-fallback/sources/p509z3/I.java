package p509z3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class I implements java.lang.Comparable<p509z3.I>, android.os.Parcelable {
    public static final android.os.Parcelable.Creator<p509z3.I> CREATOR = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final java.lang.String f86483d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final java.lang.String f86484e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final java.lang.String f86485f = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f86486a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f86487b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f86488c;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements android.os.Parcelable.Creator<p509z3.I> {
        @Override // android.os.Parcelable.Creator
        public final p509z3.I createFromParcel(android.os.Parcel r1) {
                r0 = this;
                z3.I r0 = new z3.I
                r0.<init>(r1)
                return r0
        }

        @Override // android.os.Parcelable.Creator
        public final p509z3.I[] newArray(int r1) {
                r0 = this;
                z3.I[] r0 = new p509z3.I[r1]
                return r0
        }
    }

    static {
            z3.I$a r0 = new z3.I$a
            r0.<init>()
            p509z3.I.CREATOR = r0
            int r0 = C3.d0.f1720a
            r0 = 0
            r1 = 36
            java.lang.String r0 = java.lang.Integer.toString(r0, r1)
            p509z3.I.f86483d = r0
            r0 = 1
            java.lang.String r0 = java.lang.Integer.toString(r0, r1)
            p509z3.I.f86484e = r0
            r0 = 2
            java.lang.String r0 = java.lang.Integer.toString(r0, r1)
            p509z3.I.f86485f = r0
            return
    }

    public I(int r1, int r2, int r3) {
            r0 = this;
            r0.<init>()
            r0.f86486a = r1
            r0.f86487b = r2
            r0.f86488c = r3
            return
    }

    public I(android.os.Parcel r2) {
            r1 = this;
            r1.<init>()
            int r0 = r2.readInt()
            r1.f86486a = r0
            int r0 = r2.readInt()
            r1.f86487b = r0
            int r2 = r2.readInt()
            r1.f86488c = r2
            return
    }

    @Override // java.lang.Comparable
    public final int compareTo(p509z3.I r3) {
            r2 = this;
            z3.I r3 = (p509z3.I) r3
            int r0 = r3.f86486a
            int r1 = r2.f86486a
            int r1 = r1 - r0
            if (r1 != 0) goto L17
            int r0 = r2.f86487b
            int r1 = r3.f86487b
            int r0 = r0 - r1
            if (r0 != 0) goto L16
            int r2 = r2.f86488c
            int r3 = r3.f86488c
            int r2 = r2 - r3
            return r2
        L16:
            return r0
        L17:
            return r1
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
            r1 = 0
            if (r5 == 0) goto L25
            java.lang.Class r2 = r5.getClass()
            java.lang.Class<z3.I> r3 = p509z3.I.class
            if (r3 == r2) goto L10
            goto L25
        L10:
            z3.I r5 = (p509z3.I) r5
            int r2 = r4.f86486a
            int r3 = r5.f86486a
            if (r2 != r3) goto L25
            int r2 = r4.f86487b
            int r3 = r5.f86487b
            if (r2 != r3) goto L25
            int r4 = r4.f86488c
            int r5 = r5.f86488c
            if (r4 != r5) goto L25
            return r0
        L25:
            return r1
    }

    public final int hashCode() {
            r2 = this;
            int r0 = r2.f86486a
            int r0 = r0 * 31
            int r1 = r2.f86487b
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r2 = r2.f86488c
            int r0 = r0 + r2
            return r0
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            int r1 = r3.f86486a
            r0.append(r1)
            java.lang.String r1 = "."
            r0.append(r1)
            int r2 = r3.f86487b
            r0.append(r2)
            r0.append(r1)
            int r3 = r3.f86488c
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r1, int r2) {
            r0 = this;
            int r2 = r0.f86486a
            r1.writeInt(r2)
            int r2 = r0.f86487b
            r1.writeInt(r2)
            int r0 = r0.f86488c
            r1.writeInt(r0)
            return
    }
}
