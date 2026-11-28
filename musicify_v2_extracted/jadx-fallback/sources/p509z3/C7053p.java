package p509z3;

/* JADX INFO: renamed from: z3.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7053p implements java.util.Comparator<p509z3.C7053p.b>, android.os.Parcelable {
    public static final android.os.Parcelable.Creator<p509z3.C7053p> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p509z3.C7053p.b[] f86820a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f86821b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f86822c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f86823d;

    /* JADX INFO: renamed from: z3.p$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements android.os.Parcelable.Creator<p509z3.C7053p> {
        @Override // android.os.Parcelable.Creator
        public final p509z3.C7053p createFromParcel(android.os.Parcel r1) {
                r0 = this;
                z3.p r0 = new z3.p
                r0.<init>(r1)
                return r0
        }

        @Override // android.os.Parcelable.Creator
        public final p509z3.C7053p[] newArray(int r1) {
                r0 = this;
                z3.p[] r0 = new p509z3.C7053p[r1]
                return r0
        }
    }

    /* JADX INFO: renamed from: z3.p$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements android.os.Parcelable {
        public static final android.os.Parcelable.Creator<p509z3.C7053p.b> CREATOR = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f86824a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.util.UUID f86825b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.lang.String f86826c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final java.lang.String f86827d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final byte[] f86828e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final java.lang.String f86829f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final byte[] f86830g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final byte[] f86831h;

        /* JADX INFO: renamed from: z3.p$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a implements android.os.Parcelable.Creator<p509z3.C7053p.b> {
            @Override // android.os.Parcelable.Creator
            public final p509z3.C7053p.b createFromParcel(android.os.Parcel r1) {
                    r0 = this;
                    z3.p$b r0 = new z3.p$b
                    r0.<init>(r1)
                    return r0
            }

            @Override // android.os.Parcelable.Creator
            public final p509z3.C7053p.b[] newArray(int r1) {
                    r0 = this;
                    z3.p$b[] r0 = new p509z3.C7053p.b[r1]
                    return r0
            }
        }

        static {
                z3.p$b$a r0 = new z3.p$b$a
                r0.<init>()
                p509z3.C7053p.b.CREATOR = r0
                return
        }

        public b(android.os.Parcel r6) {
                r5 = this;
                r5.<init>()
                java.util.UUID r0 = new java.util.UUID
                long r1 = r6.readLong()
                long r3 = r6.readLong()
                r0.<init>(r1, r3)
                r5.f86825b = r0
                java.lang.String r0 = r6.readString()
                r5.f86826c = r0
                java.lang.String r0 = r6.readString()
                int r1 = C3.d0.f1720a
                r5.f86827d = r0
                byte[] r0 = r6.createByteArray()
                r5.f86828e = r0
                java.lang.String r0 = r6.readString()
                r5.f86829f = r0
                byte[] r0 = r6.createByteArray()
                r5.f86830g = r0
                byte[] r6 = r6.createByteArray()
                r5.f86831h = r6
                return
        }

        public b(java.util.UUID r1, java.lang.String r2, java.lang.String r3, byte[] r4, java.lang.String r5, byte[] r6, byte[] r7) {
                r0 = this;
                r0.<init>()
                r1.getClass()
                r0.f86825b = r1
                r0.f86826c = r2
                r3.getClass()
                java.lang.String r1 = p509z3.A.n(r3)
                r0.f86827d = r1
                r0.f86828e = r4
                r0.f86829f = r5
                r0.f86830g = r6
                r0.f86831h = r7
                return
        }

        public b(java.util.UUID r9, java.lang.String r10, byte[] r11) {
                r8 = this;
                r2 = 0
                r5 = 0
                r6 = 0
                r7 = 0
                r0 = r8
                r1 = r9
                r3 = r10
                r4 = r11
                r0.<init>(r1, r2, r3, r4, r5, r6, r7)
                return
        }

        public final boolean a(java.util.UUID r2) {
                r1 = this;
                java.util.UUID r0 = p509z3.C7048k.f86765b
                java.util.UUID r1 = r1.f86825b
                boolean r0 = r0.equals(r1)
                if (r0 != 0) goto L13
                boolean r1 = r2.equals(r1)
                if (r1 == 0) goto L11
                goto L13
            L11:
                r1 = 0
                return r1
            L13:
                r1 = 1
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
                boolean r0 = r5 instanceof p509z3.C7053p.b
                r1 = 0
                if (r0 != 0) goto L6
                return r1
            L6:
                r0 = 1
                if (r5 != r4) goto La
                return r0
            La:
                z3.p$b r5 = (p509z3.C7053p.b) r5
                java.lang.String r2 = r5.f86826c
                java.lang.String r3 = r4.f86826c
                boolean r2 = java.util.Objects.equals(r3, r2)
                if (r2 == 0) goto L53
                java.lang.String r2 = r4.f86827d
                java.lang.String r3 = r5.f86827d
                boolean r2 = java.util.Objects.equals(r2, r3)
                if (r2 == 0) goto L53
                java.util.UUID r2 = r4.f86825b
                java.util.UUID r3 = r5.f86825b
                boolean r2 = java.util.Objects.equals(r2, r3)
                if (r2 == 0) goto L53
                byte[] r2 = r4.f86828e
                byte[] r3 = r5.f86828e
                boolean r2 = java.util.Arrays.equals(r2, r3)
                if (r2 == 0) goto L53
                java.lang.String r2 = r4.f86829f
                java.lang.String r3 = r5.f86829f
                boolean r2 = java.util.Objects.equals(r2, r3)
                if (r2 == 0) goto L53
                byte[] r2 = r4.f86830g
                byte[] r3 = r5.f86830g
                boolean r2 = java.util.Arrays.equals(r2, r3)
                if (r2 == 0) goto L53
                byte[] r4 = r4.f86831h
                byte[] r5 = r5.f86831h
                boolean r4 = java.util.Arrays.equals(r4, r5)
                if (r4 == 0) goto L53
                return r0
            L53:
                return r1
        }

        public final int hashCode() {
                r4 = this;
                int r0 = r4.f86824a
                if (r0 != 0) goto L44
                java.util.UUID r0 = r4.f86825b
                int r0 = r0.hashCode()
                r1 = 31
                int r0 = r0 * r1
                r2 = 0
                java.lang.String r3 = r4.f86826c
                if (r3 != 0) goto L14
                r3 = r2
                goto L18
            L14:
                int r3 = r3.hashCode()
            L18:
                int r0 = r0 + r3
                int r0 = r0 * r1
                java.lang.String r3 = r4.f86827d
                int r0 = J3.C.a(r0, r1, r3)
                byte[] r3 = r4.f86828e
                int r3 = java.util.Arrays.hashCode(r3)
                int r3 = r3 + r0
                int r3 = r3 * r1
                java.lang.String r0 = r4.f86829f
                if (r0 != 0) goto L2d
                goto L31
            L2d:
                int r2 = r0.hashCode()
            L31:
                int r3 = r3 + r2
                int r3 = r3 * r1
                byte[] r0 = r4.f86830g
                int r0 = java.util.Arrays.hashCode(r0)
                int r0 = r0 + r3
                int r0 = r0 * r1
                byte[] r1 = r4.f86831h
                int r1 = java.util.Arrays.hashCode(r1)
                int r1 = r1 + r0
                r4.f86824a = r1
            L44:
                int r4 = r4.f86824a
                return r4
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(android.os.Parcel r3, int r4) {
                r2 = this;
                java.util.UUID r4 = r2.f86825b
                long r0 = r4.getMostSignificantBits()
                r3.writeLong(r0)
                long r0 = r4.getLeastSignificantBits()
                r3.writeLong(r0)
                java.lang.String r4 = r2.f86826c
                r3.writeString(r4)
                java.lang.String r4 = r2.f86827d
                r3.writeString(r4)
                byte[] r4 = r2.f86828e
                r3.writeByteArray(r4)
                java.lang.String r4 = r2.f86829f
                r3.writeString(r4)
                byte[] r4 = r2.f86830g
                r3.writeByteArray(r4)
                byte[] r2 = r2.f86831h
                r3.writeByteArray(r2)
                return
        }
    }

    static {
            z3.p$a r0 = new z3.p$a
            r0.<init>()
            p509z3.C7053p.CREATOR = r0
            return
    }

    public C7053p() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public C7053p(android.os.Parcel r2) {
            r1 = this;
            r1.<init>()
            java.lang.String r0 = r2.readString()
            r1.f86822c = r0
            android.os.Parcelable$Creator<z3.p$b> r0 = p509z3.C7053p.b.CREATOR
            java.lang.Object[] r2 = r2.createTypedArray(r0)
            z3.p$b[] r2 = (p509z3.C7053p.b[]) r2
            int r0 = C3.d0.f1720a
            r1.f86820a = r2
            int r2 = r2.length
            r1.f86823d = r2
            return
    }

    public C7053p(java.lang.String r1, boolean r2, p509z3.C7053p.b... r3) {
            r0 = this;
            r0.<init>()
            r0.f86822c = r1
            if (r2 == 0) goto Le
            java.lang.Object r1 = r3.clone()
            r3 = r1
            z3.p$b[] r3 = (p509z3.C7053p.b[]) r3
        Le:
            r0.f86820a = r3
            int r1 = r3.length
            r0.f86823d = r1
            java.util.Arrays.sort(r3, r0)
            return
    }

    public C7053p(java.util.List<p509z3.C7053p.b> r3) {
            r2 = this;
            r0 = 0
            z3.p$b[] r1 = new p509z3.C7053p.b[r0]
            java.lang.Object[] r3 = r3.toArray(r1)
            z3.p$b[] r3 = (p509z3.C7053p.b[]) r3
            r1 = 0
            r2.<init>(r1, r0, r3)
            return
    }

    public final p509z3.C7053p a(java.lang.String r3) {
            r2 = this;
            java.lang.String r0 = r2.f86822c
            boolean r0 = java.util.Objects.equals(r0, r3)
            if (r0 == 0) goto L9
            return r2
        L9:
            z3.p r0 = new z3.p
            r1 = 0
            z3.p$b[] r2 = r2.f86820a
            r0.<init>(r3, r1, r2)
            return r0
    }

    @Override // java.util.Comparator
    public final int compare(p509z3.C7053p.b r2, p509z3.C7053p.b r3) {
            r1 = this;
            z3.p$b r2 = (p509z3.C7053p.b) r2
            z3.p$b r3 = (p509z3.C7053p.b) r3
            java.util.UUID r1 = p509z3.C7048k.f86765b
            java.util.UUID r0 = r2.f86825b
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L1a
            java.util.UUID r2 = r3.f86825b
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L18
            r1 = 0
            return r1
        L18:
            r1 = 1
            return r1
        L1a:
            java.util.UUID r1 = r2.f86825b
            java.util.UUID r2 = r3.f86825b
            int r1 = r1.compareTo(r2)
            return r1
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // java.util.Comparator
    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            r1 = 0
            if (r5 == 0) goto L27
            java.lang.Class r2 = r5.getClass()
            java.lang.Class<z3.p> r3 = p509z3.C7053p.class
            if (r3 == r2) goto L10
            goto L27
        L10:
            z3.p r5 = (p509z3.C7053p) r5
            java.lang.String r2 = r4.f86822c
            java.lang.String r3 = r5.f86822c
            boolean r2 = java.util.Objects.equals(r2, r3)
            if (r2 == 0) goto L27
            z3.p$b[] r4 = r4.f86820a
            z3.p$b[] r5 = r5.f86820a
            boolean r4 = java.util.Arrays.equals(r4, r5)
            if (r4 == 0) goto L27
            return r0
        L27:
            return r1
    }

    public final int hashCode() {
            r2 = this;
            int r0 = r2.f86821b
            if (r0 != 0) goto L19
            java.lang.String r0 = r2.f86822c
            if (r0 != 0) goto La
            r0 = 0
            goto Le
        La:
            int r0 = r0.hashCode()
        Le:
            int r0 = r0 * 31
            z3.p$b[] r1 = r2.f86820a
            int r1 = java.util.Arrays.hashCode(r1)
            int r0 = r0 + r1
            r2.f86821b = r0
        L19:
            int r2 = r2.f86821b
            return r2
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r1, int r2) {
            r0 = this;
            java.lang.String r2 = r0.f86822c
            r1.writeString(r2)
            z3.p$b[] r0 = r0.f86820a
            r2 = 0
            r1.writeTypedArray(r0, r2)
            return
    }
}
