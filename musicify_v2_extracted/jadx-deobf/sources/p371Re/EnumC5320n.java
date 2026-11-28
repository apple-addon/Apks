package p371Re;

/* JADX INFO: renamed from: Re.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public enum EnumC5320n {
    UNSET('0'),
    REMOTE_DEFAULT('1'),
    REMOTE_DELEGATION('2'),
    MANIFEST('3'),
    INITIALIZATION('4'),
    API('5'),
    CHILD_ACCOUNT('6'),
    TCF('7'),
    REMOTE_ENFORCED_DEFAULT('8'),
    FAILSAFE('9');

    private final char zzl;

    EnumC5320n(char c10) {
        this.zzl = c10;
    }

    /* JADX INFO: renamed from: e */
    public static EnumC5320n m7800e(char c10) {
        for (EnumC5320n enumC5320n : values()) {
            if (enumC5320n.zzl == c10) {
                return enumC5320n;
            }
        }
        return UNSET;
    }
}
