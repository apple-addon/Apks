package p519ze;

/* JADX INFO: renamed from: ze.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final enum EnumC7087c extends java.lang.Enum<p519ze.EnumC7087c> implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<p519ze.EnumC7087c> CREATOR = null;
    public static final p519ze.EnumC7087c DIRECT = null;
    public static final p519ze.EnumC7087c INDIRECT = null;
    public static final p519ze.EnumC7087c NONE = null;
    private static final /* synthetic */ p519ze.EnumC7087c[] zza = null;
    private final java.lang.String zzb;

    /* JADX INFO: renamed from: ze.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends java.lang.Exception {
    }

    static {
            ze.c r0 = new ze.c
            r1 = 0
            java.lang.String r2 = "none"
            java.lang.String r3 = "NONE"
            r0.<init>(r3, r1, r2)
            p519ze.EnumC7087c.NONE = r0
            ze.c r1 = new ze.c
            r2 = 1
            java.lang.String r3 = "indirect"
            java.lang.String r4 = "INDIRECT"
            r1.<init>(r4, r2, r3)
            p519ze.EnumC7087c.INDIRECT = r1
            ze.c r2 = new ze.c
            r3 = 2
            java.lang.String r4 = "direct"
            java.lang.String r5 = "DIRECT"
            r2.<init>(r5, r3, r4)
            p519ze.EnumC7087c.DIRECT = r2
            ze.c[] r0 = new p519ze.EnumC7087c[]{r0, r1, r2}
            p519ze.EnumC7087c.zza = r0
            ze.U r0 = new ze.U
            r0.<init>()
            p519ze.EnumC7087c.CREATOR = r0
            return
    }

    public EnumC7087c(java.lang.String r1, int r2, java.lang.String r3) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.zzb = r3
            return
    }

    public static p519ze.EnumC7087c a(java.lang.String r5) throws p519ze.EnumC7087c.a {
            ze.c[] r0 = values()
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
            ze.c$a r0 = new ze.c$a
            java.lang.String r1 = "Attestation conveyance preference "
            java.lang.String r2 = " not supported"
            java.lang.String r5 = F9.j.c(r1, r5, r2)
            r0.<init>(r5)
            throw r0
    }

    public static p519ze.EnumC7087c valueOf(java.lang.String r1) {
            java.lang.Class<ze.c> r0 = p519ze.EnumC7087c.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            ze.c r1 = (p519ze.EnumC7087c) r1
            return r1
    }

    public static p519ze.EnumC7087c[] values() {
            ze.c[] r0 = p519ze.EnumC7087c.zza
            java.lang.Object r0 = r0.clone()
            ze.c[] r0 = (p519ze.EnumC7087c[]) r0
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
