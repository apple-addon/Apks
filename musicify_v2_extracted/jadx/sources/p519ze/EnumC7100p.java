package p519ze;

/* JADX INFO: renamed from: ze.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public enum EnumC7100p implements InterfaceC7085a {
    RS256(-257),
    RS384(-258),
    RS512(-259),
    LEGACY_RS1(-262),
    PS256(-37),
    PS384(-38),
    PS512(-39),
    RS1(-65535);

    private final int zzb;

    EnumC7100p(int i10) {
        this.zzb = i10;
    }

    @Override // p519ze.InterfaceC7085a
    public final int a() {
        return this.zzb;
    }
}
