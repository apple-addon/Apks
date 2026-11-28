package p458wc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class a implements android.os.Parcelable {
    public static final p458wc.a.C0872a CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.lang.String f82298a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f82299b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f82300c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public java.lang.String f82301d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f82302e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f82303f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f82304g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public java.lang.String f82305h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f82306j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f82307k;

    /* JADX INFO: renamed from: wc.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0872a implements android.os.Parcelable.Creator<p458wc.a> {
        @Override // android.os.Parcelable.Creator
        public final p458wc.a createFromParcel(android.os.Parcel r12) {
                r11 = this;
                java.lang.String r11 = "parcel"
                kotlin.jvm.internal.l.g(r12, r11)
                wc.a r0 = new wc.a
                r8 = 0
                r9 = 0
                r1 = 0
                r2 = 0
                r3 = 0
                r4 = 0
                r5 = 0
                r6 = 0
                r7 = 0
                r10 = 1023(0x3ff, float:1.434E-42)
                r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
                java.lang.String r11 = r12.readString()
                java.lang.String r1 = ""
                if (r11 != 0) goto L1e
                r11 = r1
            L1e:
                r0.f82298a = r11
                byte r11 = r12.readByte()
                r2 = 0
                r3 = 1
                if (r11 == 0) goto L2a
                r11 = r3
                goto L2b
            L2a:
                r11 = r2
            L2b:
                r0.f82300c = r11
                java.lang.String r11 = r12.readString()
                if (r11 != 0) goto L34
                r11 = r1
            L34:
                r0.f82301d = r11
                byte r11 = r12.readByte()
                if (r11 == 0) goto L3e
                r11 = r3
                goto L3f
            L3e:
                r11 = r2
            L3f:
                r0.f82302e = r11
                byte r11 = r12.readByte()
                if (r11 == 0) goto L49
                r11 = r3
                goto L4a
            L49:
                r11 = r2
            L4a:
                r0.f82303f = r11
                byte r11 = r12.readByte()
                if (r11 == 0) goto L53
                r2 = r3
            L53:
                r0.f82304g = r2
                java.lang.String r11 = r12.readString()
                if (r11 != 0) goto L5c
                goto L5d
            L5c:
                r1 = r11
            L5d:
                r0.f82305h = r1
                return r0
        }

        @Override // android.os.Parcelable.Creator
        public final p458wc.a[] newArray(int r1) {
                r0 = this;
                wc.a[] r0 = new p458wc.a[r1]
                return r0
        }
    }

    static {
            wc.a$a r0 = new wc.a$a
            r0.<init>()
            p458wc.a.CREATOR = r0
            return
    }

    public a() {
            r11 = this;
            r8 = 0
            r9 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r10 = 1023(0x3ff, float:1.434E-42)
            r0 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            return
    }

    public a(java.lang.String r4, java.lang.String r5, boolean r6, java.lang.String r7, boolean r8, boolean r9, boolean r10, boolean r11, boolean r12, int r13) {
            r3 = this;
            r0 = r13 & 1
            java.lang.String r1 = ""
            if (r0 == 0) goto L7
            r4 = r1
        L7:
            r0 = r13 & 2
            if (r0 == 0) goto Lc
            r5 = r1
        Lc:
            r0 = r13 & 4
            r2 = 0
            if (r0 == 0) goto L12
            r6 = r2
        L12:
            r0 = r13 & 8
            if (r0 == 0) goto L17
            r7 = r1
        L17:
            r0 = r13 & 16
            if (r0 == 0) goto L1c
            r8 = r2
        L1c:
            r0 = r13 & 32
            if (r0 == 0) goto L21
            r9 = r2
        L21:
            r0 = r13 & 64
            if (r0 == 0) goto L26
            r10 = r2
        L26:
            r0 = r13 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L2b
            r11 = 1
        L2b:
            r13 = r13 & 512(0x200, float:7.17E-43)
            if (r13 == 0) goto L30
            r12 = r2
        L30:
            r3.<init>()
            r3.f82298a = r4
            r3.f82299b = r5
            r3.f82300c = r6
            r3.f82301d = r7
            r3.f82302e = r8
            r3.f82303f = r9
            r3.f82304g = r10
            r3.f82305h = r1
            r3.f82306j = r11
            r3.f82307k = r12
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
            boolean r1 = r5 instanceof p458wc.a
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            wc.a r5 = (p458wc.a) r5
            java.lang.String r1 = r5.f82298a
            java.lang.String r3 = r4.f82298a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.String r1 = r4.f82299b
            java.lang.String r3 = r5.f82299b
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            boolean r1 = r4.f82300c
            boolean r3 = r5.f82300c
            if (r1 == r3) goto L29
            return r2
        L29:
            java.lang.String r1 = r4.f82301d
            java.lang.String r3 = r5.f82301d
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L34
            return r2
        L34:
            boolean r1 = r4.f82302e
            boolean r3 = r5.f82302e
            if (r1 == r3) goto L3b
            return r2
        L3b:
            boolean r1 = r4.f82303f
            boolean r3 = r5.f82303f
            if (r1 == r3) goto L42
            return r2
        L42:
            boolean r1 = r4.f82304g
            boolean r3 = r5.f82304g
            if (r1 == r3) goto L49
            return r2
        L49:
            java.lang.String r1 = r4.f82305h
            java.lang.String r3 = r5.f82305h
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L54
            return r2
        L54:
            boolean r1 = r4.f82306j
            boolean r3 = r5.f82306j
            if (r1 == r3) goto L5b
            return r2
        L5b:
            boolean r4 = r4.f82307k
            boolean r5 = r5.f82307k
            if (r4 == r5) goto L62
            return r2
        L62:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            java.lang.String r0 = r3.f82298a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            java.lang.String r2 = r3.f82299b
            int r0 = J3.C.a(r0, r1, r2)
            boolean r2 = r3.f82300c
            int r0 = F9.j.b(r0, r1, r2)
            java.lang.String r2 = r3.f82301d
            int r0 = J3.C.a(r0, r1, r2)
            boolean r2 = r3.f82302e
            int r0 = F9.j.b(r0, r1, r2)
            boolean r2 = r3.f82303f
            int r0 = F9.j.b(r0, r1, r2)
            boolean r2 = r3.f82304g
            int r0 = F9.j.b(r0, r1, r2)
            java.lang.String r2 = r3.f82305h
            int r0 = J3.C.a(r0, r1, r2)
            boolean r2 = r3.f82306j
            int r0 = F9.j.b(r0, r1, r2)
            boolean r3 = r3.f82307k
            int r3 = java.lang.Boolean.hashCode(r3)
            int r3 = r3 + r0
            return r3
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.String r0 = r3.f82305h
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Participant(identity="
            r1.<init>(r2)
            java.lang.String r2 = r3.f82298a
            r1.append(r2)
            java.lang.String r2 = ", uuid="
            r1.append(r2)
            java.lang.String r2 = r3.f82299b
            r1.append(r2)
            java.lang.String r2 = ", isResolvable="
            r1.append(r2)
            boolean r2 = r3.f82300c
            r1.append(r2)
            java.lang.String r2 = ", displayName="
            r1.append(r2)
            java.lang.String r2 = r3.f82301d
            r1.append(r2)
            java.lang.String r2 = ", isSessionHost="
            r1.append(r2)
            boolean r2 = r3.f82302e
            r1.append(r2)
            java.lang.String r2 = ", isConnected="
            r1.append(r2)
            boolean r2 = r3.f82303f
            r1.append(r2)
            java.lang.String r2 = ", isLocal="
            r1.append(r2)
            boolean r2 = r3.f82304g
            r1.append(r2)
            java.lang.String r2 = ", artworkUrl="
            r1.append(r2)
            r1.append(r0)
            java.lang.String r0 = ", isGuest="
            r1.append(r0)
            boolean r0 = r3.f82306j
            r1.append(r0)
            java.lang.String r0 = ", isPendingApproval="
            r1.append(r0)
            boolean r3 = r3.f82307k
            java.lang.String r0 = ")"
            java.lang.String r3 = J3.C1340h.b(r1, r3, r0)
            return r3
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r1, int r2) {
            r0 = this;
            java.lang.String r2 = "dest"
            kotlin.jvm.internal.l.g(r1, r2)
            java.lang.String r2 = r0.f82298a
            r1.writeString(r2)
            boolean r2 = r0.f82300c
            byte r2 = (byte) r2
            r1.writeByte(r2)
            java.lang.String r2 = r0.f82301d
            r1.writeString(r2)
            boolean r2 = r0.f82302e
            byte r2 = (byte) r2
            r1.writeByte(r2)
            boolean r2 = r0.f82303f
            byte r2 = (byte) r2
            r1.writeByte(r2)
            boolean r2 = r0.f82304g
            byte r2 = (byte) r2
            r1.writeByte(r2)
            java.lang.String r0 = r0.f82305h
            r1.writeString(r0)
            return
    }
}
