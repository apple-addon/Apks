package p367rh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class c extends p367rh.g {

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f75144a = null;

        static {
                oh.h[] r0 = p307oh.h.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                rh.c.a.f75144a = r0
                oh.h r1 = p307oh.h.ES256     // Catch: java.lang.NoSuchFieldError -> L12
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L12
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L12
            L12:
                int[] r0 = rh.c.a.f75144a     // Catch: java.lang.NoSuchFieldError -> L1d
                oh.h r1 = p307oh.h.ES384     // Catch: java.lang.NoSuchFieldError -> L1d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L1d
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L1d
            L1d:
                int[] r0 = rh.c.a.f75144a     // Catch: java.lang.NoSuchFieldError -> L28
                oh.h r1 = p307oh.h.ES512     // Catch: java.lang.NoSuchFieldError -> L28
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L28
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L28
            L28:
                return
        }
    }

    static {
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            oh.h r1 = p307oh.h.ES256
            java.lang.String r2 = "secp256r1"
            r0.put(r1, r2)
            oh.h r1 = p307oh.h.ES384
            java.lang.String r2 = "secp384r1"
            r0.put(r1, r2)
            oh.h r1 = p307oh.h.ES512
            java.lang.String r2 = "secp521r1"
            r0.put(r1, r2)
            return
    }
}
