package p519ze;

/* JADX INFO: renamed from: ze.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final enum EnumC7100p extends java.lang.Enum<p519ze.EnumC7100p> implements p519ze.InterfaceC7085a {

    @java.lang.Deprecated
    public static final p519ze.EnumC7100p LEGACY_RS1 = null;
    public static final p519ze.EnumC7100p PS256 = null;
    public static final p519ze.EnumC7100p PS384 = null;
    public static final p519ze.EnumC7100p PS512 = null;
    public static final p519ze.EnumC7100p RS1 = null;
    public static final p519ze.EnumC7100p RS256 = null;
    public static final p519ze.EnumC7100p RS384 = null;
    public static final p519ze.EnumC7100p RS512 = null;
    private static final /* synthetic */ p519ze.EnumC7100p[] zza = null;
    private final int zzb;

    static {
            ze.p r0 = new ze.p
            r1 = -257(0xfffffffffffffeff, float:NaN)
            java.lang.String r2 = "RS256"
            r3 = 0
            r0.<init>(r2, r3, r1)
            p519ze.EnumC7100p.RS256 = r0
            ze.p r1 = new ze.p
            r2 = -258(0xfffffffffffffefe, float:NaN)
            java.lang.String r3 = "RS384"
            r4 = 1
            r1.<init>(r3, r4, r2)
            p519ze.EnumC7100p.RS384 = r1
            ze.p r2 = new ze.p
            r3 = -259(0xfffffffffffffefd, float:NaN)
            java.lang.String r4 = "RS512"
            r5 = 2
            r2.<init>(r4, r5, r3)
            p519ze.EnumC7100p.RS512 = r2
            ze.p r3 = new ze.p
            r4 = -262(0xfffffffffffffefa, float:NaN)
            java.lang.String r5 = "LEGACY_RS1"
            r6 = 3
            r3.<init>(r5, r6, r4)
            p519ze.EnumC7100p.LEGACY_RS1 = r3
            ze.p r4 = new ze.p
            r5 = -37
            java.lang.String r6 = "PS256"
            r7 = 4
            r4.<init>(r6, r7, r5)
            p519ze.EnumC7100p.PS256 = r4
            ze.p r5 = new ze.p
            r6 = -38
            java.lang.String r7 = "PS384"
            r8 = 5
            r5.<init>(r7, r8, r6)
            p519ze.EnumC7100p.PS384 = r5
            ze.p r6 = new ze.p
            r7 = -39
            java.lang.String r8 = "PS512"
            r9 = 6
            r6.<init>(r8, r9, r7)
            p519ze.EnumC7100p.PS512 = r6
            ze.p r7 = new ze.p
            r8 = -65535(0xffffffffffff0001, float:NaN)
            java.lang.String r9 = "RS1"
            r10 = 7
            r7.<init>(r9, r10, r8)
            p519ze.EnumC7100p.RS1 = r7
            ze.p[] r0 = new p519ze.EnumC7100p[]{r0, r1, r2, r3, r4, r5, r6, r7}
            p519ze.EnumC7100p.zza = r0
            return
    }

    public EnumC7100p(java.lang.String r1, int r2, int r3) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.zzb = r3
            return
    }

    public static p519ze.EnumC7100p valueOf(java.lang.String r1) {
            java.lang.Class<ze.p> r0 = p519ze.EnumC7100p.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            ze.p r1 = (p519ze.EnumC7100p) r1
            return r1
    }

    public static p519ze.EnumC7100p[] values() {
            ze.p[] r0 = p519ze.EnumC7100p.zza
            java.lang.Object r0 = r0.clone()
            ze.p[] r0 = (p519ze.EnumC7100p[]) r0
            return r0
    }

    @Override // p519ze.InterfaceC7085a
    public final int a() {
            r0 = this;
            int r0 = r0.zzb
            return r0
    }
}
