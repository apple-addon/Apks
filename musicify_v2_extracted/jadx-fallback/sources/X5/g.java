package X5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface g {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.content.Context f25803a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final p178i6.c f25804b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public p020ai.t f25805c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public X5.b f25806d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final p276n6.j f25807e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public D1.v f25808f;

        public a(android.content.Context r2) {
                r1 = this;
                r1.<init>()
                android.content.Context r2 = r2.getApplicationContext()
                r1.f25803a = r2
                i6.c r2 = p276n6.f.f65739a
                r1.f25804b = r2
                r2 = 0
                r1.f25805c = r2
                r1.f25806d = r2
                n6.j r0 = new n6.j
                r0.<init>()
                r1.f25807e = r0
                r1.f25808f = r2
                return
        }

        public final X5.n a() {
                r9 = this;
                X5.n r0 = new X5.n
                X5.d r1 = new X5.d
                r1.<init>(r9)
                ai.t r3 = p020ai.l.b(r1)
                X5.e r1 = new X5.e
                r1.<init>(r9)
                ai.t r4 = p020ai.l.b(r1)
                ai.t r1 = r9.f25805c
                if (r1 != 0) goto L1e
                X5.f r1 = X5.f.f25802a
                ai.t r1 = p020ai.l.b(r1)
            L1e:
                r5 = r1
                X5.b r1 = r9.f25806d
                if (r1 != 0) goto L28
                X5.b r1 = new X5.b
                r1.<init>()
            L28:
                r6 = r1
                n6.j r7 = r9.f25807e
                D1.v r8 = r9.f25808f
                android.content.Context r1 = r9.f25803a
                i6.c r2 = r9.f25804b
                r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
                return r0
        }
    }

    p178i6.c a();

    java.lang.Object b(p178i6.g r1, p150gi.c r2);
}
