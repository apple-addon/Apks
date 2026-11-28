package p942x1;

/* JADX INFO: renamed from: x1.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24852b {

    /* JADX INFO: renamed from: a */
    public static final long f84594a = (((long) 1023) << 50) ^ (-1);

    /* JADX INFO: renamed from: b */
    public static final long f84595b = (-1) ^ (((long) 33554431) << 25);

    /* JADX INFO: renamed from: c */
    public static final long f84596c;

    static {
        long j10 = 33554431;
        f84596c = j10 | (((long) Math.min(0, 1023)) << 50) | (j10 << 25);
    }
}
