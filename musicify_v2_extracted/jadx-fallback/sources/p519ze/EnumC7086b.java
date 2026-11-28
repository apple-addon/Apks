package p519ze;

/* JADX INFO: renamed from: ze.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final enum EnumC7086b extends java.lang.Enum<p519ze.EnumC7086b> implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<p519ze.EnumC7086b> CREATOR = null;
    public static final p519ze.EnumC7086b CROSS_PLATFORM = null;
    public static final p519ze.EnumC7086b PLATFORM = null;
    private static final /* synthetic */ p519ze.EnumC7086b[] zza = null;
    private final java.lang.String zzb;

    /* JADX INFO: renamed from: ze.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends java.lang.Exception {
    }

    static {
            ze.b r0 = new ze.b
            r1 = 0
            java.lang.String r2 = "platform"
            java.lang.String r3 = "PLATFORM"
            r0.<init>(r3, r1, r2)
            p519ze.EnumC7086b.PLATFORM = r0
            ze.b r1 = new ze.b
            r2 = 1
            java.lang.String r3 = "cross-platform"
            java.lang.String r4 = "CROSS_PLATFORM"
            r1.<init>(r4, r2, r3)
            p519ze.EnumC7086b.CROSS_PLATFORM = r1
            ze.b[] r0 = new p519ze.EnumC7086b[]{r0, r1}
            p519ze.EnumC7086b.zza = r0
            ze.v r0 = new ze.v
            r0.<init>()
            p519ze.EnumC7086b.CREATOR = r0
            return
    }

    public EnumC7086b(java.lang.String r1, int r2, java.lang.String r3) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.zzb = r3
            return
    }

    public static p519ze.EnumC7086b a(java.lang.String r5) throws p519ze.EnumC7086b.a {
            ze.b[] r0 = values()
            int r1 = r0.length
            r2 = 0
        L6:
            if (r2 >= r1) goto L16
            r3 = r0[r2]
            java.lang.String r4 = r3.zzb
            boolean r4 = r5.equals(r4)
            if (r4 == 0) goto L13
            return r3
        L13:
            int r2 = r2 + 1
            goto L6
        L16:
            ze.b$a r0 = new ze.b$a
            java.lang.String r1 = "Attachment "
            java.lang.String r2 = " not supported"
            java.lang.String r5 = F9.j.c(r1, r5, r2)
            r0.<init>(r5)
            throw r0
    }

    public static p519ze.EnumC7086b valueOf(java.lang.String r1) {
            java.lang.Class<ze.b> r0 = p519ze.EnumC7086b.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            ze.b r1 = (p519ze.EnumC7086b) r1
            return r1
    }

    public static p519ze.EnumC7086b[] values() {
            ze.b[] r0 = p519ze.EnumC7086b.zza
            java.lang.Object r0 = r0.clone()
            ze.b[] r0 = (p519ze.EnumC7086b[]) r0
            return r0
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // java.lang.Enum
    public final java.lang.String toString() {
            r0 = this;
            java.lang.String r0 = r0.zzb
            return r0
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r1, int r2) {
            r0 = this;
            java.lang.String r0 = r0.zzb
            r1.writeString(r0)
            return
    }
}
