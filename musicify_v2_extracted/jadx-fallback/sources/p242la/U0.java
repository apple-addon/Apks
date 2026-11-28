package p242la;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class U0 implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<p242la.U0> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f63752a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f63753b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f63754c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.String f63755d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.lang.Boolean f63756e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.lang.String f63757f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final java.util.List<java.lang.String> f63758g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final java.lang.String f63759h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final java.lang.String f63760j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final java.lang.String f63761k;
    public final java.lang.String l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final java.lang.String f63762x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final java.lang.String f63763y;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements android.os.Parcelable.Creator<p242la.U0> {
        @Override // android.os.Parcelable.Creator
        public final p242la.U0 createFromParcel(android.os.Parcel r15) {
                r14 = this;
                java.lang.String r14 = "parcel"
                kotlin.jvm.internal.l.g(r15, r14)
                la.U0 r0 = new la.U0
                java.lang.String r1 = r15.readString()
                java.lang.String r2 = r15.readString()
                java.lang.String r3 = r15.readString()
                java.lang.String r4 = r15.readString()
                int r14 = r15.readInt()
                if (r14 != 0) goto L20
                r14 = 0
            L1e:
                r5 = r14
                goto L2e
            L20:
                int r14 = r15.readInt()
                if (r14 == 0) goto L28
                r14 = 1
                goto L29
            L28:
                r14 = 0
            L29:
                java.lang.Boolean r14 = java.lang.Boolean.valueOf(r14)
                goto L1e
            L2e:
                java.lang.String r6 = r15.readString()
                java.util.ArrayList r7 = r15.createStringArrayList()
                java.lang.String r8 = r15.readString()
                java.lang.String r9 = r15.readString()
                java.lang.String r10 = r15.readString()
                java.lang.String r11 = r15.readString()
                java.lang.String r12 = r15.readString()
                java.lang.String r13 = r15.readString()
                r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
                return r0
        }

        @Override // android.os.Parcelable.Creator
        public final p242la.U0[] newArray(int r1) {
                r0 = this;
                la.U0[] r0 = new p242la.U0[r1]
                return r0
        }
    }

    static {
            la.U0$a r0 = new la.U0$a
            r0.<init>()
            p242la.U0.CREATOR = r0
            return
    }

    public U0(java.lang.String r1, java.lang.String r2, java.lang.String r3, java.lang.String r4, java.lang.Boolean r5, java.lang.String r6, java.util.List<java.lang.String> r7, java.lang.String r8, java.lang.String r9, java.lang.String r10, java.lang.String r11, java.lang.String r12, java.lang.String r13) {
            r0 = this;
            r0.<init>()
            r0.f63752a = r1
            r0.f63753b = r2
            r0.f63754c = r3
            r0.f63755d = r4
            r0.f63756e = r5
            r0.f63757f = r6
            r0.f63758g = r7
            r0.f63759h = r8
            r0.f63760j = r9
            r0.f63761k = r10
            r0.l = r11
            r0.f63762x = r12
            r0.f63763y = r13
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
            boolean r1 = r5 instanceof p242la.U0
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            la.U0 r5 = (p242la.U0) r5
            java.lang.String r1 = r5.f63752a
            java.lang.String r3 = r4.f63752a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.String r1 = r4.f63753b
            java.lang.String r3 = r5.f63753b
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            java.lang.String r1 = r4.f63754c
            java.lang.String r3 = r5.f63754c
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            java.lang.String r1 = r4.f63755d
            java.lang.String r3 = r5.f63755d
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L38
            return r2
        L38:
            java.lang.Boolean r1 = r4.f63756e
            java.lang.Boolean r3 = r5.f63756e
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L43
            return r2
        L43:
            java.lang.String r1 = r4.f63757f
            java.lang.String r3 = r5.f63757f
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L4e
            return r2
        L4e:
            java.util.List<java.lang.String> r1 = r4.f63758g
            java.util.List<java.lang.String> r3 = r5.f63758g
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L59
            return r2
        L59:
            java.lang.String r1 = r4.f63759h
            java.lang.String r3 = r5.f63759h
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L64
            return r2
        L64:
            java.lang.String r1 = r4.f63760j
            java.lang.String r3 = r5.f63760j
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L6f
            return r2
        L6f:
            java.lang.String r1 = r4.f63761k
            java.lang.String r3 = r5.f63761k
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L7a
            return r2
        L7a:
            java.lang.String r1 = r4.l
            java.lang.String r3 = r5.l
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L85
            return r2
        L85:
            java.lang.String r1 = r4.f63762x
            java.lang.String r3 = r5.f63762x
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L90
            return r2
        L90:
            java.lang.String r4 = r4.f63763y
            java.lang.String r5 = r5.f63763y
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L9b
            return r2
        L9b:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            r0 = 0
            java.lang.String r1 = r3.f63752a
            if (r1 != 0) goto L7
            r1 = r0
            goto Lb
        L7:
            int r1 = r1.hashCode()
        Lb:
            int r1 = r1 * 31
            java.lang.String r2 = r3.f63753b
            if (r2 != 0) goto L13
            r2 = r0
            goto L17
        L13:
            int r2 = r2.hashCode()
        L17:
            int r1 = r1 + r2
            int r1 = r1 * 31
            java.lang.String r2 = r3.f63754c
            if (r2 != 0) goto L20
            r2 = r0
            goto L24
        L20:
            int r2 = r2.hashCode()
        L24:
            int r1 = r1 + r2
            int r1 = r1 * 31
            java.lang.String r2 = r3.f63755d
            if (r2 != 0) goto L2d
            r2 = r0
            goto L31
        L2d:
            int r2 = r2.hashCode()
        L31:
            int r1 = r1 + r2
            int r1 = r1 * 31
            java.lang.Boolean r2 = r3.f63756e
            if (r2 != 0) goto L3a
            r2 = r0
            goto L3e
        L3a:
            int r2 = r2.hashCode()
        L3e:
            int r1 = r1 + r2
            int r1 = r1 * 31
            java.lang.String r2 = r3.f63757f
            if (r2 != 0) goto L47
            r2 = r0
            goto L4b
        L47:
            int r2 = r2.hashCode()
        L4b:
            int r1 = r1 + r2
            int r1 = r1 * 31
            java.util.List<java.lang.String> r2 = r3.f63758g
            if (r2 != 0) goto L54
            r2 = r0
            goto L58
        L54:
            int r2 = r2.hashCode()
        L58:
            int r1 = r1 + r2
            int r1 = r1 * 31
            java.lang.String r2 = r3.f63759h
            if (r2 != 0) goto L61
            r2 = r0
            goto L65
        L61:
            int r2 = r2.hashCode()
        L65:
            int r1 = r1 + r2
            int r1 = r1 * 31
            java.lang.String r2 = r3.f63760j
            if (r2 != 0) goto L6e
            r2 = r0
            goto L72
        L6e:
            int r2 = r2.hashCode()
        L72:
            int r1 = r1 + r2
            int r1 = r1 * 31
            java.lang.String r2 = r3.f63761k
            if (r2 != 0) goto L7b
            r2 = r0
            goto L7f
        L7b:
            int r2 = r2.hashCode()
        L7f:
            int r1 = r1 + r2
            int r1 = r1 * 31
            java.lang.String r2 = r3.l
            if (r2 != 0) goto L88
            r2 = r0
            goto L8c
        L88:
            int r2 = r2.hashCode()
        L8c:
            int r1 = r1 + r2
            int r1 = r1 * 31
            java.lang.String r2 = r3.f63762x
            if (r2 != 0) goto L95
            r2 = r0
            goto L99
        L95:
            int r2 = r2.hashCode()
        L99:
            int r1 = r1 + r2
            int r1 = r1 * 31
            java.lang.String r3 = r3.f63763y
            if (r3 != 0) goto La1
            goto La5
        La1:
            int r0 = r3.hashCode()
        La5:
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ArtistInfoDialogData(artistId="
            r0.<init>(r1)
            java.lang.String r1 = r2.f63752a
            r0.append(r1)
            java.lang.String r1 = ", artistName="
            r0.append(r1)
            java.lang.String r1 = r2.f63753b
            r0.append(r1)
            java.lang.String r1 = ", artistImageUrl="
            r0.append(r1)
            java.lang.String r1 = r2.f63754c
            r0.append(r1)
            java.lang.String r1 = ", bornOrFormed="
            r0.append(r1)
            java.lang.String r1 = r2.f63755d
            r0.append(r1)
            java.lang.String r1 = ", isGroup="
            r0.append(r1)
            java.lang.Boolean r1 = r2.f63756e
            r0.append(r1)
            java.lang.String r1 = ", origin="
            r0.append(r1)
            java.lang.String r1 = r2.f63757f
            r0.append(r1)
            java.lang.String r1 = ", genres="
            r0.append(r1)
            java.util.List<java.lang.String> r1 = r2.f63758g
            r0.append(r1)
            java.lang.String r1 = ", bioTitle="
            r0.append(r1)
            java.lang.String r1 = r2.f63759h
            r0.append(r1)
            java.lang.String r1 = ", bioText="
            r0.append(r1)
            java.lang.String r1 = r2.f63760j
            r0.append(r1)
            java.lang.String r1 = ", topSongsBgColorHex="
            r0.append(r1)
            java.lang.String r1 = r2.f63761k
            r0.append(r1)
            java.lang.String r1 = ", topSongsArtworkUrl="
            r0.append(r1)
            java.lang.String r1 = r2.l
            r0.append(r1)
            java.lang.String r1 = ", bioBgColorHex="
            r0.append(r1)
            java.lang.String r1 = r2.f63762x
            r0.append(r1)
            java.lang.String r1 = ", keyColorHex="
            r0.append(r1)
            java.lang.String r2 = r2.f63763y
            java.lang.String r1 = ")"
            java.lang.String r2 = J3.B.a(r0, r2, r1)
            return r2
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r2, int r3) {
            r1 = this;
            java.lang.String r3 = "dest"
            kotlin.jvm.internal.l.g(r2, r3)
            java.lang.String r3 = r1.f63752a
            r2.writeString(r3)
            java.lang.String r3 = r1.f63753b
            r2.writeString(r3)
            java.lang.String r3 = r1.f63754c
            r2.writeString(r3)
            java.lang.String r3 = r1.f63755d
            r2.writeString(r3)
            java.lang.Boolean r3 = r1.f63756e
            if (r3 != 0) goto L22
            r3 = 0
        L1e:
            r2.writeInt(r3)
            goto L2b
        L22:
            r0 = 1
            r2.writeInt(r0)
            boolean r3 = r3.booleanValue()
            goto L1e
        L2b:
            java.lang.String r3 = r1.f63757f
            r2.writeString(r3)
            java.util.List<java.lang.String> r3 = r1.f63758g
            r2.writeStringList(r3)
            java.lang.String r3 = r1.f63759h
            r2.writeString(r3)
            java.lang.String r3 = r1.f63760j
            r2.writeString(r3)
            java.lang.String r3 = r1.f63761k
            r2.writeString(r3)
            java.lang.String r3 = r1.l
            r2.writeString(r3)
            java.lang.String r3 = r1.f63762x
            r2.writeString(r3)
            java.lang.String r1 = r1.f63763y
            r2.writeString(r1)
            return
    }
}
