package Xb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final H0.h f26200a = null;

    /* JADX INFO: renamed from: Xb.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0276a implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Xb.a.C0276a f26201a = null;

        static {
                Xb.a$a r0 = new Xb.a$a
                r0.<init>()
                Xb.a.C0276a.f26201a = r0
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r1, java.lang.Integer r2) {
                r0 = this;
                z0.n r1 = (p506z0.InterfaceC6988n) r1
                java.lang.Number r2 = (java.lang.Number) r2
                int r0 = r2.intValue()
                r0 = r0 & 3
                r2 = 2
                if (r0 != r2) goto L17
                boolean r0 = r1.j()
                if (r0 != 0) goto L14
                goto L17
            L14:
                r1.I()
            L17:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    static {
            Xb.a$a r0 = Xb.a.C0276a.f26201a
            H0.h r1 = new H0.h
            r2 = -716113284(0xffffffffd550fa7c, float:-1.436089E13)
            r3 = 0
            r1.<init>(r2, r0, r3)
            Xb.a.f26200a = r1
            return
    }
}
