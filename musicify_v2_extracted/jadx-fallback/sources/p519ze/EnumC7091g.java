package p519ze;

/* JADX INFO: renamed from: ze.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final enum EnumC7091g extends java.lang.Enum<p519ze.EnumC7091g> implements p519ze.InterfaceC7085a {
    public static final p519ze.EnumC7091g ECDH_HKDF_256 = null;
    public static final p519ze.EnumC7091g ED25519 = null;
    public static final p519ze.EnumC7091g ED256 = null;
    public static final p519ze.EnumC7091g ED512 = null;
    public static final p519ze.EnumC7091g ES256 = null;
    public static final p519ze.EnumC7091g ES384 = null;
    public static final p519ze.EnumC7091g ES512 = null;
    private static final /* synthetic */ p519ze.EnumC7091g[] zza = null;
    private final int zzb;

    static {
            ze.g r0 = new ze.g
            r1 = -260(0xfffffffffffffefc, float:NaN)
            java.lang.String r2 = "ED256"
            r3 = 0
            r0.<init>(r2, r3, r1)
            p519ze.EnumC7091g.ED256 = r0
            ze.g r1 = new ze.g
            r2 = -261(0xfffffffffffffefb, float:NaN)
            java.lang.String r3 = "ED512"
            r4 = 1
            r1.<init>(r3, r4, r2)
            p519ze.EnumC7091g.ED512 = r1
            ze.g r2 = new ze.g
            r3 = -8
            java.lang.String r4 = "ED25519"
            r5 = 2
            r2.<init>(r4, r5, r3)
            p519ze.EnumC7091g.ED25519 = r2
            ze.g r3 = new ze.g
            r4 = -7
            java.lang.String r5 = "ES256"
            r6 = 3
            r3.<init>(r5, r6, r4)
            p519ze.EnumC7091g.ES256 = r3
            ze.g r4 = new ze.g
            r5 = -25
            java.lang.String r6 = "ECDH_HKDF_256"
            r7 = 4
            r4.<init>(r6, r7, r5)
            p519ze.EnumC7091g.ECDH_HKDF_256 = r4
            ze.g r5 = new ze.g
            r6 = -35
            java.lang.String r7 = "ES384"
            r8 = 5
            r5.<init>(r7, r8, r6)
            p519ze.EnumC7091g.ES384 = r5
            ze.g r6 = new ze.g
            r7 = -36
            java.lang.String r8 = "ES512"
            r9 = 6
            r6.<init>(r8, r9, r7)
            p519ze.EnumC7091g.ES512 = r6
            ze.g[] r0 = new p519ze.EnumC7091g[]{r0, r1, r2, r3, r4, r5, r6}
            p519ze.EnumC7091g.zza = r0
            return
    }

    public EnumC7091g(java.lang.String r1, int r2, int r3) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.zzb = r3
            return
    }

    public static p519ze.EnumC7091g valueOf(java.lang.String r1) {
            java.lang.Class<ze.g> r0 = p519ze.EnumC7091g.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            ze.g r1 = (p519ze.EnumC7091g) r1
            return r1
    }

    public static p519ze.EnumC7091g[] values() {
            ze.g[] r0 = p519ze.EnumC7091g.zza
            java.lang.Object r0 = r0.clone()
            ze.g[] r0 = (p519ze.EnumC7091g[]) r0
            return r0
    }

    @Override // p519ze.InterfaceC7085a
    public final int a() {
            r0 = this;
            int r0 = r0.zzb
            return r0
    }
}
