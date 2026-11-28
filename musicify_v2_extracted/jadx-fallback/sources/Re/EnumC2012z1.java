package Re;

/* JADX INFO: renamed from: Re.z1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final enum EnumC2012z1 extends java.lang.Enum<Re.EnumC2012z1> {
    public static final Re.EnumC2012z1 zza = null;
    public static final Re.EnumC2012z1 zzb = null;
    private static final /* synthetic */ Re.EnumC2012z1[] zzc = null;
    private final Re.C2007y1.a[] zzd;

    static {
            Re.z1 r0 = new Re.z1
            Re.y1$a r1 = Re.C2007y1.a.zza
            Re.y1$a r2 = Re.C2007y1.a.zzb
            Re.y1$a[] r1 = new Re.C2007y1.a[]{r1, r2}
            java.lang.String r2 = "STORAGE"
            r3 = 0
            r0.<init>(r2, r3, r1)
            Re.EnumC2012z1.zza = r0
            Re.z1 r1 = new Re.z1
            Re.y1$a r2 = Re.C2007y1.a.zzc
            Re.y1$a[] r2 = new Re.C2007y1.a[]{r2}
            java.lang.String r3 = "DMA"
            r4 = 1
            r1.<init>(r3, r4, r2)
            Re.EnumC2012z1.zzb = r1
            Re.z1[] r0 = new Re.EnumC2012z1[]{r0, r1}
            Re.EnumC2012z1.zzc = r0
            return
    }

    public EnumC2012z1(java.lang.String r1, int r2, Re.C2007y1.a... r3) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.zzd = r3
            return
    }

    public static /* bridge */ /* synthetic */ Re.C2007y1.a[] e(Re.EnumC2012z1 r0) {
            Re.y1$a[] r0 = r0.zzd
            return r0
    }

    public static Re.EnumC2012z1[] values() {
            Re.z1[] r0 = Re.EnumC2012z1.zzc
            java.lang.Object r0 = r0.clone()
            Re.z1[] r0 = (Re.EnumC2012z1[]) r0
            return r0
    }

    public final Re.C2007y1.a[] a() {
            r0 = this;
            Re.y1$a[] r0 = r0.zzd
            return r0
    }
}
