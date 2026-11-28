package O;

/* JADX INFO: renamed from: O.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC1775t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final O.InterfaceC1775t.a f14241a = null;

    /* JADX INFO: renamed from: O.t$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ O.InterfaceC1775t.a f14242a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final I.C1250l0 f14243b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final O.InterfaceC1775t.a.C0143a f14244c = null;

        /* JADX INFO: renamed from: O.t$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0143a implements O.InterfaceC1775t {
        }

        static {
                O.t$a r0 = new O.t$a
                r0.<init>()
                O.InterfaceC1775t.a.f14242a = r0
                r0 = 0
                r1 = 0
                r2 = 7
                I.l0 r0 = I.C1251m.e(r0, r0, r1, r2)
                O.InterfaceC1775t.a.f14243b = r0
                O.t$a$a r0 = new O.t$a$a
                r0.<init>()
                O.InterfaceC1775t.a.f14244c = r0
                return
        }
    }

    static {
            O.t$a r0 = O.InterfaceC1775t.a.f14242a
            O.InterfaceC1775t.f14241a = r0
            return
    }

    default float a(float r2, float r3, float r4) {
            r1 = this;
            O.t$a r1 = O.InterfaceC1775t.f14241a
            r1.getClass()
            float r3 = r3 + r2
            r1 = 0
            int r0 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r0 < 0) goto L10
            int r0 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r0 > 0) goto L10
            goto L18
        L10:
            int r0 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r0 >= 0) goto L19
            int r0 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r0 <= 0) goto L19
        L18:
            return r1
        L19:
            float r1 = java.lang.Math.abs(r2)
            float r3 = r3 - r4
            float r4 = java.lang.Math.abs(r3)
            int r1 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r1 >= 0) goto L27
            return r2
        L27:
            return r3
    }
}
