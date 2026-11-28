package p466x0;

/* JADX INFO: renamed from: x0.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C6754x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f82727a = null;

    static {
            S1.U[] r0 = S1.U.values()
            int r0 = r0.length
            int[] r0 = new int[r0]
            S1.U r1 = S1.U.SecureOff     // Catch: java.lang.NoSuchFieldError -> L10
            int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
            r2 = 1
            r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
        L10:
            S1.U r1 = S1.U.SecureOn     // Catch: java.lang.NoSuchFieldError -> L19
            int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
            r2 = 2
            r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
        L19:
            S1.U r1 = S1.U.Inherit     // Catch: java.lang.NoSuchFieldError -> L22
            int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
            r2 = 3
            r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
        L22:
            p466x0.C6754x.f82727a = r0
            return
    }
}
