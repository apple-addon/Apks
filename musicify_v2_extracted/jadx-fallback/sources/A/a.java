package A;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<A.a> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.os.Bundle f41a;

    /* JADX INFO: renamed from: A.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public class C0000a implements android.os.Parcelable.Creator<A.a> {
        @Override // android.os.Parcelable.Creator
        public final A.a createFromParcel(android.os.Parcel r2) {
                r1 = this;
                A.a r1 = new A.a
                java.lang.Class<A.a$a> r0 = A.a.C0000a.class
                java.lang.ClassLoader r0 = r0.getClassLoader()
                android.os.Bundle r2 = r2.readBundle(r0)
                java.util.Objects.requireNonNull(r2)
                r1.<init>(r2)
                return r1
        }

        @Override // android.os.Parcelable.Creator
        public final A.a[] newArray(int r1) {
                r0 = this;
                A.a[] r0 = new A.a[r1]
                return r0
        }
    }

    static {
            A.a$a r0 = new A.a$a
            r0.<init>()
            A.a.CREATOR = r0
            return
    }

    public a(android.os.Bundle r1) {
            r0 = this;
            r0.<init>()
            r0.f41a = r1
            return
    }

    public a(java.lang.Object r6) throws A.f {
            r5 = this;
            r5.<init>()
            android.util.ArrayMap r0 = A.d.f42a
            java.lang.Class r0 = r6.getClass()
            java.lang.String r0 = A.d.i(r0)
            java.lang.String r1 = "CarApp.Bun"
            r2 = 3
            android.util.Log.isLoggable(r1, r2)
            A.d$c r1 = new A.d$c
            java.util.ArrayDeque r2 = new java.util.ArrayDeque
            r2.<init>()
            r3 = 0
            java.lang.String r4 = ""
            r1.<init>(r3, r4, r2)
            android.os.Bundle r6 = A.d.o(r6, r0, r1)
            r5.f41a = r6
            return
    }

    public final java.lang.Object a() throws A.f {
            r4 = this;
            android.util.ArrayMap r0 = A.d.f42a
            java.lang.String r0 = "CarApp.Bun"
            r1 = 3
            boolean r0 = android.util.Log.isLoggable(r0, r1)
            android.os.Bundle r4 = r4.f41a
            if (r0 == 0) goto L1f
            java.lang.String r0 = "tag_class_type"
            int r0 = r4.getInt(r0)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            android.util.ArrayMap r1 = A.d.f43b
            java.lang.Object r0 = r1.get(r0)
            java.lang.String r0 = (java.lang.String) r0
        L1f:
            A.d$c r0 = new A.d$c
            java.util.ArrayDeque r1 = new java.util.ArrayDeque
            r1.<init>()
            r2 = 0
            java.lang.String r3 = ""
            r0.<init>(r2, r3, r1)
            java.lang.Object r4 = A.d.f(r4, r0)
            return r4
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r1, int r2) {
            r0 = this;
            android.os.Bundle r0 = r0.f41a
            r1.writeBundle(r0)
            return
    }
}
