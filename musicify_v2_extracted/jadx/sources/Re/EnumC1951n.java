package Re;

/* JADX INFO: renamed from: Re.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public enum EnumC1951n {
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

    EnumC1951n(char c10) {
        this.zzl = c10;
    }

    public static EnumC1951n e(char c10) {
        for (EnumC1951n enumC1951n : values()) {
            if (enumC1951n.zzl == c10) {
                return enumC1951n;
            }
        }
        return UNSET;
    }
}
