package p138g6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface b {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements android.os.Parcelable {

        @java.lang.Deprecated
        public static final android.os.Parcelable.Creator<g6.b.a> CREATOR = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f58631a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.util.Map<java.lang.String, java.lang.String> f58632b;

        /* JADX INFO: renamed from: g6.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0693a implements android.os.Parcelable.Creator<g6.b.a> {
            @Override // android.os.Parcelable.Creator
            public final g6.b.a createFromParcel(android.os.Parcel r6) {
                    r5 = this;
                    java.lang.String r5 = r6.readString()
                    kotlin.jvm.internal.l.d(r5)
                    int r0 = r6.readInt()
                    java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
                    r1.<init>(r0)
                    r2 = 0
                L11:
                    if (r2 >= r0) goto L27
                    java.lang.String r3 = r6.readString()
                    kotlin.jvm.internal.l.d(r3)
                    java.lang.String r4 = r6.readString()
                    kotlin.jvm.internal.l.d(r4)
                    r1.put(r3, r4)
                    int r2 = r2 + 1
                    goto L11
                L27:
                    g6.b$a r6 = new g6.b$a
                    r6.<init>(r5, r1)
                    return r6
            }

            @Override // android.os.Parcelable.Creator
            public final g6.b.a[] newArray(int r1) {
                    r0 = this;
                    g6.b$a[] r0 = new g6.b.a[r1]
                    return r0
            }
        }

        static {
                g6.b$a$a r0 = new g6.b$a$a
                r0.<init>()
                g6.b.a.CREATOR = r0
                return
        }

        public a(java.lang.String r1, java.util.Map<java.lang.String, java.lang.String> r2) {
                r0 = this;
                r0.<init>()
                r0.f58631a = r1
                r0.f58632b = r2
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
                boolean r1 = r4 instanceof g6.b.a
                if (r1 == 0) goto L1f
                g6.b$a r4 = (g6.b.a) r4
                java.lang.String r1 = r4.f58631a
                java.lang.String r2 = r3.f58631a
                boolean r1 = kotlin.jvm.internal.l.c(r2, r1)
                if (r1 == 0) goto L1f
                java.util.Map<java.lang.String, java.lang.String> r3 = r3.f58632b
                java.util.Map<java.lang.String, java.lang.String> r4 = r4.f58632b
                boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
                if (r3 == 0) goto L1f
                return r0
            L1f:
                r3 = 0
                return r3
        }

        public final int hashCode() {
                r1 = this;
                java.lang.String r0 = r1.f58631a
                int r0 = r0.hashCode()
                int r0 = r0 * 31
                java.util.Map<java.lang.String, java.lang.String> r1 = r1.f58632b
                int r1 = r1.hashCode()
                int r1 = r1 + r0
                return r1
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Key(key="
                r0.<init>(r1)
                java.lang.String r1 = r2.f58631a
                r0.append(r1)
                java.lang.String r1 = ", extras="
                r0.append(r1)
                java.util.Map<java.lang.String, java.lang.String> r2 = r2.f58632b
                r0.append(r2)
                r2 = 41
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(android.os.Parcel r2, int r3) {
                r1 = this;
                java.lang.String r3 = r1.f58631a
                r2.writeString(r3)
                java.util.Map<java.lang.String, java.lang.String> r1 = r1.f58632b
                int r3 = r1.size()
                r2.writeInt(r3)
                java.util.Set r1 = r1.entrySet()
                java.util.Iterator r1 = r1.iterator()
            L16:
                boolean r3 = r1.hasNext()
                if (r3 == 0) goto L35
                java.lang.Object r3 = r1.next()
                java.util.Map$Entry r3 = (java.util.Map.Entry) r3
                java.lang.Object r0 = r3.getKey()
                java.lang.String r0 = (java.lang.String) r0
                java.lang.Object r3 = r3.getValue()
                java.lang.String r3 = (java.lang.String) r3
                r2.writeString(r0)
                r2.writeString(r3)
                goto L16
            L35:
                return
        }
    }

    /* JADX INFO: renamed from: g6.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0694b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.graphics.Bitmap f58633a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.util.Map<java.lang.String, java.lang.Object> f58634b;

        public C0694b(android.graphics.Bitmap r1, java.util.Map<java.lang.String, ? extends java.lang.Object> r2) {
                r0 = this;
                r0.<init>()
                r0.f58633a = r1
                r0.f58634b = r2
                return
        }

        public final boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                boolean r1 = r4 instanceof p138g6.b.C0694b
                if (r1 == 0) goto L1f
                g6.b$b r4 = (p138g6.b.C0694b) r4
                android.graphics.Bitmap r1 = r4.f58633a
                android.graphics.Bitmap r2 = r3.f58633a
                boolean r1 = kotlin.jvm.internal.l.c(r2, r1)
                if (r1 == 0) goto L1f
                java.util.Map<java.lang.String, java.lang.Object> r3 = r3.f58634b
                java.util.Map<java.lang.String, java.lang.Object> r4 = r4.f58634b
                boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
                if (r3 == 0) goto L1f
                return r0
            L1f:
                r3 = 0
                return r3
        }

        public final int hashCode() {
                r1 = this;
                android.graphics.Bitmap r0 = r1.f58633a
                int r0 = r0.hashCode()
                int r0 = r0 * 31
                java.util.Map<java.lang.String, java.lang.Object> r1 = r1.f58634b
                int r1 = r1.hashCode()
                int r1 = r1 + r0
                return r1
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Value(bitmap="
                r0.<init>(r1)
                android.graphics.Bitmap r1 = r2.f58633a
                r0.append(r1)
                java.lang.String r1 = ", extras="
                r0.append(r1)
                java.util.Map<java.lang.String, java.lang.Object> r2 = r2.f58634b
                r0.append(r2)
                r2 = 41
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    void a(int r1);

    p138g6.b.C0694b b(g6.b.a r1);

    void c(g6.b.a r1, p138g6.b.C0694b r2);
}
