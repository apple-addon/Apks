package p471x5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c extends p471x5.b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final android.util.SparseIntArray f82992d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final android.os.Parcel f82993e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f82994f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f82995g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final java.lang.String f82996h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f82997i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f82998j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f82999k;

    public c(android.os.Parcel r9) {
            r8 = this;
            int r2 = r9.dataPosition()
            int r3 = r9.dataSize()
            F.a r5 = new F.a
            r5.<init>()
            F.a r6 = new F.a
            r6.<init>()
            F.a r7 = new F.a
            r7.<init>()
            java.lang.String r4 = ""
            r0 = r8
            r1 = r9
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return
    }

    public c(android.os.Parcel r1, int r2, int r3, java.lang.String r4, F.C1093a<java.lang.String, java.lang.reflect.Method> r5, F.C1093a<java.lang.String, java.lang.reflect.Method> r6, F.C1093a<java.lang.String, java.lang.Class> r7) {
            r0 = this;
            r0.<init>(r5, r6, r7)
            android.util.SparseIntArray r5 = new android.util.SparseIntArray
            r5.<init>()
            r0.f82992d = r5
            r5 = -1
            r0.f82997i = r5
            r0.f82999k = r5
            r0.f82993e = r1
            r0.f82994f = r2
            r0.f82995g = r3
            r0.f82998j = r2
            r0.f82996h = r4
            return
    }

    @Override // p471x5.b
    public final p471x5.c a() {
            r8 = this;
            x5.c r0 = new x5.c
            android.os.Parcel r1 = r8.f82993e
            int r2 = r1.dataPosition()
            int r3 = r8.f82998j
            int r4 = r8.f82994f
            if (r3 != r4) goto L10
            int r3 = r8.f82995g
        L10:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = r8.f82996h
            java.lang.String r6 = "  "
            java.lang.String r4 = J3.B.a(r4, r5, r6)
            F.a<java.lang.String, java.lang.reflect.Method> r6 = r8.f82990b
            F.a<java.lang.String, java.lang.Class> r7 = r8.f82991c
            F.a<java.lang.String, java.lang.reflect.Method> r5 = r8.f82989a
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return r0
    }

    @Override // p471x5.b
    public final boolean e() {
            r0 = this;
            android.os.Parcel r0 = r0.f82993e
            int r0 = r0.readInt()
            if (r0 == 0) goto La
            r0 = 1
            return r0
        La:
            r0 = 0
            return r0
    }

    @Override // p471x5.b
    public final byte[] f() {
            r1 = this;
            android.os.Parcel r1 = r1.f82993e
            int r0 = r1.readInt()
            if (r0 >= 0) goto La
            r1 = 0
            return r1
        La:
            byte[] r0 = new byte[r0]
            r1.readByteArray(r0)
            return r0
    }

    @Override // p471x5.b
    public final java.lang.CharSequence g() {
            r1 = this;
            android.os.Parcelable$Creator r0 = android.text.TextUtils.CHAR_SEQUENCE_CREATOR
            android.os.Parcel r1 = r1.f82993e
            java.lang.Object r1 = r0.createFromParcel(r1)
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            return r1
    }

    @Override // p471x5.b
    public final boolean h(int r3) {
            r2 = this;
        L0:
            int r0 = r2.f82998j
            int r1 = r2.f82995g
            if (r0 >= r1) goto L31
            int r0 = r2.f82999k
            if (r0 != r3) goto Lb
            goto L35
        Lb:
            java.lang.String r0 = java.lang.String.valueOf(r0)
            java.lang.String r1 = java.lang.String.valueOf(r3)
            int r0 = r0.compareTo(r1)
            if (r0 <= 0) goto L1a
            goto L37
        L1a:
            int r0 = r2.f82998j
            android.os.Parcel r1 = r2.f82993e
            r1.setDataPosition(r0)
            int r0 = r1.readInt()
            int r1 = r1.readInt()
            r2.f82999k = r1
            int r1 = r2.f82998j
            int r1 = r1 + r0
            r2.f82998j = r1
            goto L0
        L31:
            int r2 = r2.f82999k
            if (r2 != r3) goto L37
        L35:
            r2 = 1
            return r2
        L37:
            r2 = 0
            return r2
    }

    @Override // p471x5.b
    public final int i() {
            r0 = this;
            android.os.Parcel r0 = r0.f82993e
            int r0 = r0.readInt()
            return r0
    }

    @Override // p471x5.b
    public final <T extends android.os.Parcelable> T k() {
            r1 = this;
            java.lang.Class<x5.c> r0 = p471x5.c.class
            java.lang.ClassLoader r0 = r0.getClassLoader()
            android.os.Parcel r1 = r1.f82993e
            android.os.Parcelable r1 = r1.readParcelable(r0)
            return r1
    }

    @Override // p471x5.b
    public final java.lang.String l() {
            r0 = this;
            android.os.Parcel r0 = r0.f82993e
            java.lang.String r0 = r0.readString()
            return r0
    }

    @Override // p471x5.b
    public final void n(int r3) {
            r2 = this;
            r2.w()
            r2.f82997i = r3
            android.util.SparseIntArray r0 = r2.f82992d
            android.os.Parcel r1 = r2.f82993e
            int r1 = r1.dataPosition()
            r0.put(r3, r1)
            r0 = 0
            r2.r(r0)
            r2.r(r3)
            return
    }

    @Override // p471x5.b
    public final void o(boolean r1) {
            r0 = this;
            android.os.Parcel r0 = r0.f82993e
            r0.writeInt(r1)
            return
    }

    @Override // p471x5.b
    public final void p(byte[] r2) {
            r1 = this;
            android.os.Parcel r1 = r1.f82993e
            if (r2 == 0) goto Lc
            int r0 = r2.length
            r1.writeInt(r0)
            r1.writeByteArray(r2)
            return
        Lc:
            r2 = -1
            r1.writeInt(r2)
            return
    }

    @Override // p471x5.b
    public final void q(java.lang.CharSequence r2) {
            r1 = this;
            android.os.Parcel r1 = r1.f82993e
            r0 = 0
            android.text.TextUtils.writeToParcel(r2, r1, r0)
            return
    }

    @Override // p471x5.b
    public final void r(int r1) {
            r0 = this;
            android.os.Parcel r0 = r0.f82993e
            r0.writeInt(r1)
            return
    }

    @Override // p471x5.b
    public final void t(android.os.Parcelable r2) {
            r1 = this;
            android.os.Parcel r1 = r1.f82993e
            r0 = 0
            r1.writeParcelable(r2, r0)
            return
    }

    @Override // p471x5.b
    public final void u(java.lang.String r1) {
            r0 = this;
            android.os.Parcel r0 = r0.f82993e
            r0.writeString(r1)
            return
    }

    public final void w() {
            r3 = this;
            int r0 = r3.f82997i
            if (r0 < 0) goto L1b
            android.util.SparseIntArray r1 = r3.f82992d
            int r0 = r1.get(r0)
            android.os.Parcel r3 = r3.f82993e
            int r1 = r3.dataPosition()
            int r2 = r1 - r0
            r3.setDataPosition(r0)
            r3.writeInt(r2)
            r3.setDataPosition(r1)
        L1b:
            return
    }
}
