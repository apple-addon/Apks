package O;

/* JADX INFO: renamed from: O.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1779v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p506z0.J f14272a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final O.C1779v.a f14273b = null;

    /* JADX INFO: renamed from: O.v$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements O.InterfaceC1775t {
        @Override // O.InterfaceC1775t
        public final float a(float r3, float r4, float r5) {
                r2 = this;
                float r4 = r4 + r3
                float r4 = r4 - r3
                float r2 = java.lang.Math.abs(r4)
                int r4 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
                if (r4 > 0) goto Lc
                r4 = 1
                goto Ld
            Lc:
                r4 = 0
            Ld:
                r0 = 1050253722(0x3e99999a, float:0.3)
                float r0 = r0 * r5
                r1 = 0
                float r1 = r1 * r2
                float r0 = r0 - r1
                float r1 = r5 - r0
                if (r4 == 0) goto L1e
                int r4 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
                if (r4 >= 0) goto L1e
                float r0 = r5 - r2
            L1e:
                float r3 = r3 - r0
                return r3
        }
    }

    static {
            O.u r0 = new O.u
            r1 = 0
            r0.<init>(r1)
            z0.J r1 = new z0.J
            r1.<init>(r0)
            O.C1779v.f14272a = r1
            O.v$a r0 = new O.v$a
            r0.<init>()
            O.C1779v.f14273b = r0
            return
    }
}
