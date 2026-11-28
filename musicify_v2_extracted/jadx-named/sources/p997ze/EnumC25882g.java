package p997ze;

/* JADX INFO: renamed from: ze.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public enum EnumC25882g implements InterfaceC25870a {
    ED256(-260),
    ED512(-261),
    ED25519(-8),
    ES256(-7),
    ECDH_HKDF_256(-25),
    ES384(-35),
    ES512(-36);

    private final int zzb;

    EnumC25882g(int i10) {
        this.zzb = i10;
    }

    @Override // p997ze.InterfaceC25870a
    /* JADX INFO: renamed from: a */
    public final int mo32245a() {
        return this.zzb;
    }
}
