package p997ze;

/* JADX INFO: renamed from: ze.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public enum EnumC25894p implements InterfaceC25870a {
    RS256(-257),
    RS384(-258),
    RS512(-259),
    LEGACY_RS1(-262),
    PS256(-37),
    PS384(-38),
    PS512(-39),
    RS1(-65535);

    private final int zzb;

    EnumC25894p(int i10) {
        this.zzb = i10;
    }

    @Override // p997ze.InterfaceC25870a
    /* JADX INFO: renamed from: a */
    public final int mo32245a() {
        return this.zzb;
    }
}
