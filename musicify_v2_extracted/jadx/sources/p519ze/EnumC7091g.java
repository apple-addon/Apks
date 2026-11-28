package p519ze;

/* JADX INFO: renamed from: ze.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public enum EnumC7091g implements InterfaceC7085a {
    ED256(-260),
    ED512(-261),
    ED25519(-8),
    ES256(-7),
    ECDH_HKDF_256(-25),
    ES384(-35),
    ES512(-36);

    private final int zzb;

    EnumC7091g(int i10) {
        this.zzb = i10;
    }

    @Override // p519ze.InterfaceC7085a
    public final int a() {
        return this.zzb;
    }
}
