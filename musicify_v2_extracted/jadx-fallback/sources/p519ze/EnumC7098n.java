package p519ze;

/* JADX INFO: renamed from: ze.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final enum EnumC7098n extends java.lang.Enum<p519ze.EnumC7098n> implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<p519ze.EnumC7098n> CREATOR = null;
    public static final p519ze.EnumC7098n PUBLIC_KEY = null;
    private static final /* synthetic */ p519ze.EnumC7098n[] zza = null;
    private final java.lang.String zzb;

    /* JADX INFO: renamed from: ze.n$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends java.lang.Exception {
    }

    static {
            ze.n r0 = new ze.n
            r0.<init>()
            p519ze.EnumC7098n.PUBLIC_KEY = r0
            ze.n[] r0 = new p519ze.EnumC7098n[]{r0}
            p519ze.EnumC7098n.zza = r0
            ze.M r0 = new ze.M
            r0.<init>()
            p519ze.EnumC7098n.CREATOR = r0
            return
    }

    public EnumC7098n() {
            r2 = this;
            java.lang.String r0 = "PUBLIC_KEY"
            r1 = 0
            r2.<init>(r0, r1)
            java.lang.String r0 = "public-key"
            r2.zzb = r0
            return
    }

    public static p519ze.EnumC7098n a(java.lang.String r5) throws p519ze.EnumC7098n.a {
            ze.n[] r0 = values()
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
            ze.n$a r0 = new ze.n$a
            java.lang.String r1 = "PublicKeyCredentialType "
            java.lang.String r2 = " not supported"
            java.lang.String r5 = F9.j.c(r1, r5, r2)
            r0.<init>(r5)
            throw r0
    }

    public static p519ze.EnumC7098n valueOf(java.lang.String r1) {
            java.lang.Class<ze.n> r0 = p519ze.EnumC7098n.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            ze.n r1 = (p519ze.EnumC7098n) r1
            return r1
    }

    public static p519ze.EnumC7098n[] values() {
            ze.n[] r0 = p519ze.EnumC7098n.zza
            java.lang.Object r0 = r0.clone()
            ze.n[] r0 = (p519ze.EnumC7098n[]) r0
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
