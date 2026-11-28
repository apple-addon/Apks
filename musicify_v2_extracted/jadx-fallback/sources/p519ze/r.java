package p519ze;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final enum r extends java.lang.Enum<p519ze.r> implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<p519ze.r> CREATOR = null;
    public static final p519ze.r RESIDENT_KEY_DISCOURAGED = null;
    public static final p519ze.r RESIDENT_KEY_PREFERRED = null;
    public static final p519ze.r RESIDENT_KEY_REQUIRED = null;
    private static final /* synthetic */ p519ze.r[] zza = null;
    private final java.lang.String zzb;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends java.lang.Exception {
    }

    static {
            ze.r r0 = new ze.r
            r1 = 0
            java.lang.String r2 = "discouraged"
            java.lang.String r3 = "RESIDENT_KEY_DISCOURAGED"
            r0.<init>(r3, r1, r2)
            p519ze.r.RESIDENT_KEY_DISCOURAGED = r0
            ze.r r1 = new ze.r
            r2 = 1
            java.lang.String r3 = "preferred"
            java.lang.String r4 = "RESIDENT_KEY_PREFERRED"
            r1.<init>(r4, r2, r3)
            p519ze.r.RESIDENT_KEY_PREFERRED = r1
            ze.r r2 = new ze.r
            r3 = 2
            java.lang.String r4 = "required"
            java.lang.String r5 = "RESIDENT_KEY_REQUIRED"
            r2.<init>(r5, r3, r4)
            p519ze.r.RESIDENT_KEY_REQUIRED = r2
            ze.r[] r0 = new p519ze.r[]{r0, r1, r2}
            p519ze.r.zza = r0
            ze.O r0 = new ze.O
            r0.<init>()
            p519ze.r.CREATOR = r0
            return
    }

    public r(java.lang.String r1, int r2, java.lang.String r3) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.zzb = r3
            return
    }

    public static p519ze.r a(java.lang.String r5) throws ze.r.a {
            ze.r[] r0 = values()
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
            ze.r$a r0 = new ze.r$a
            java.lang.String r1 = "Resident key requirement "
            java.lang.String r2 = " not supported"
            java.lang.String r5 = F9.j.c(r1, r5, r2)
            r0.<init>(r5)
            throw r0
    }

    public static p519ze.r valueOf(java.lang.String r1) {
            java.lang.Class<ze.r> r0 = p519ze.r.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            ze.r r1 = (p519ze.r) r1
            return r1
    }

    public static p519ze.r[] values() {
            ze.r[] r0 = p519ze.r.zza
            java.lang.Object r0 = r0.clone()
            ze.r[] r0 = (p519ze.r[]) r0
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
