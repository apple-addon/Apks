package p519ze;

/* JADX INFO: renamed from: ze.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7090f implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<p519ze.C7090f> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Enum f87473a;

    /* JADX INFO: renamed from: ze.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends java.lang.Exception {
    }

    static {
            ze.a0 r0 = new ze.a0
            r0.<init>()
            p519ze.C7090f.CREATOR = r0
            return
    }

    public C7090f(p519ze.InterfaceC7085a r1) {
            r0 = this;
            r0.<init>()
            p283ne.C5538m.h(r1)
            java.lang.Enum r1 = (java.lang.Enum) r1
            r0.f87473a = r1
            return
    }

    public static p519ze.C7090f a(int r7) throws p519ze.C7090f.a {
            ze.f r0 = new ze.f
            ze.p r1 = p519ze.EnumC7100p.LEGACY_RS1
            int r1 = r1.a()
            if (r7 != r1) goto Ld
            ze.p r7 = p519ze.EnumC7100p.RS1
            goto L33
        Ld:
            ze.p[] r1 = p519ze.EnumC7100p.values()
            int r2 = r1.length
            r3 = 0
            r4 = r3
        L14:
            if (r4 >= r2) goto L23
            r5 = r1[r4]
            int r6 = r5.a()
            if (r6 != r7) goto L20
            r7 = r5
            goto L33
        L20:
            int r4 = r4 + 1
            goto L14
        L23:
            ze.g[] r1 = p519ze.EnumC7091g.values()
            int r2 = r1.length
        L28:
            if (r3 >= r2) goto L3a
            r4 = r1[r3]
            int r5 = r4.a()
            if (r5 != r7) goto L37
            r7 = r4
        L33:
            r0.<init>(r7)
            return r0
        L37:
            int r3 = r3 + 1
            goto L28
        L3a:
            ze.f$a r0 = new ze.f$a
            java.lang.String r1 = "Algorithm with COSE value "
            java.lang.String r2 = " not supported"
            java.lang.String r7 = J3.C1358q.d(r7, r1, r2)
            r0.<init>(r7)
            throw r0
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
            r0 = this;
            r0 = 0
            return r0
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof p519ze.C7090f
            if (r0 != 0) goto L5
            goto L17
        L5:
            ze.f r2 = (p519ze.C7090f) r2
            java.lang.Enum r1 = r1.f87473a
            int r1 = r1.a()
            java.lang.Enum r2 = r2.f87473a
            int r2 = r2.a()
            if (r1 != r2) goto L17
            r1 = 1
            return r1
        L17:
            r1 = 0
            return r1
    }

    public final int hashCode() {
            r0 = this;
            java.lang.Enum r0 = r0.f87473a
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            int r0 = java.util.Arrays.hashCode(r0)
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.Enum r2 = r2.f87473a
            java.lang.String r2 = java.lang.String.valueOf(r2)
            java.lang.String r0 = "COSEAlgorithmIdentifier{algorithm="
            java.lang.String r1 = "}"
            java.lang.String r2 = F9.j.c(r0, r2, r1)
            return r2
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r1, int r2) {
            r0 = this;
            java.lang.Enum r0 = r0.f87473a
            int r0 = r0.a()
            r1.writeInt(r0)
            return
    }
}
