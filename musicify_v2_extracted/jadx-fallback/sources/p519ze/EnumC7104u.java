package p519ze;

/* JADX INFO: renamed from: ze.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final enum EnumC7104u extends java.lang.Enum<p519ze.EnumC7104u> implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<p519ze.EnumC7104u> CREATOR = null;
    public static final p519ze.EnumC7104u zza = null;
    public static final p519ze.EnumC7104u zzb = null;
    public static final p519ze.EnumC7104u zzc = null;
    private static final /* synthetic */ p519ze.EnumC7104u[] zzd = null;
    private final java.lang.String zze;

    static {
            ze.u r0 = new ze.u
            r1 = 0
            java.lang.String r2 = "required"
            java.lang.String r3 = "USER_VERIFICATION_REQUIRED"
            r0.<init>(r3, r1, r2)
            p519ze.EnumC7104u.zza = r0
            ze.u r1 = new ze.u
            r2 = 1
            java.lang.String r3 = "preferred"
            java.lang.String r4 = "USER_VERIFICATION_PREFERRED"
            r1.<init>(r4, r2, r3)
            p519ze.EnumC7104u.zzb = r1
            ze.u r2 = new ze.u
            r3 = 2
            java.lang.String r4 = "discouraged"
            java.lang.String r5 = "USER_VERIFICATION_DISCOURAGED"
            r2.<init>(r5, r3, r4)
            p519ze.EnumC7104u.zzc = r2
            ze.u[] r0 = new p519ze.EnumC7104u[]{r0, r1, r2}
            p519ze.EnumC7104u.zzd = r0
            ze.W r0 = new ze.W
            r0.<init>()
            p519ze.EnumC7104u.CREATOR = r0
            return
    }

    public EnumC7104u(java.lang.String r1, int r2, java.lang.String r3) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.zze = r3
            return
    }

    public static p519ze.EnumC7104u a(java.lang.String r5) throws p519ze.X {
            ze.u[] r0 = values()
            int r1 = r0.length
            r2 = 0
        L6:
            if (r2 >= r1) goto L16
            r3 = r0[r2]
            java.lang.String r4 = r3.zze
            boolean r4 = r5.equals(r4)
            if (r4 == 0) goto L13
            return r3
        L13:
            int r2 = r2 + 1
            goto L6
        L16:
            ze.X r0 = new ze.X
            java.lang.String r1 = "User verification requirement "
            java.lang.String r2 = " not supported"
            java.lang.String r5 = F9.j.c(r1, r5, r2)
            r0.<init>(r5)
            throw r0
    }

    public static p519ze.EnumC7104u[] values() {
            ze.u[] r0 = p519ze.EnumC7104u.zzd
            java.lang.Object r0 = r0.clone()
            ze.u[] r0 = (p519ze.EnumC7104u[]) r0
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
            java.lang.String r0 = r0.zze
            return r0
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r1, int r2) {
            r0 = this;
            java.lang.String r0 = r0.zze
            r1.writeString(r0)
            return
    }
}
