package W;

import W.r.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class r<Interval extends W.r.a> {

    /* JADX INFO: compiled from: MusicApp */
    public interface a {

        /* JADX INFO: renamed from: W.r$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0256a implements p308oi.l {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final W.r.a.C0256a f24567a = null;

            static {
                    W.r$a$a r0 = new W.r$a$a
                    r0.<init>()
                    W.r.a.C0256a.f24567a = r0
                    return
            }

            @Override // p308oi.l
            public final /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object r1) {
                    r0 = this;
                    java.lang.Number r1 = (java.lang.Number) r1
                    r1.intValue()
                    r0 = 0
                    return r0
            }
        }

        default p308oi.l<java.lang.Integer, java.lang.Object> getKey() {
                r0 = this;
                r0 = 0
                return r0
        }

        default p308oi.l<java.lang.Integer, java.lang.Object> getType() {
                r0 = this;
                W.r$a$a r0 = W.r.a.C0256a.f24567a
                return r0
        }
    }

    public r() {
            r0 = this;
            r0.<init>()
            return
    }

    public abstract W.y0 i();

    public final java.lang.Object j(int r2) {
            r1 = this;
            W.y0 r1 = r1.i()
            W.g r1 = r1.b(r2)
            int r0 = r1.f24503a
            int r0 = r2 - r0
            W.r$a r1 = r1.f24505c
            oi.l r1 = r1.getKey()
            if (r1 == 0) goto L20
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object r1 = r1.invoke(r0)
            if (r1 != 0) goto L1f
            goto L20
        L1f:
            return r1
        L20:
            W.e r1 = new W.e
            r1.<init>(r2)
            return r1
    }
}
