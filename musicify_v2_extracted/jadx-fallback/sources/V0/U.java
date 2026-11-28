package V0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class U {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends V0.U {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final V0.C2545k f23205a;

        public a(V0.C2545k r1) {
                r0 = this;
                r0.<init>()
                r0.f23205a = r1
                return
        }

        @Override // V0.U
        public final U0.d a() {
                r0 = this;
                V0.k r0 = r0.f23205a
                U0.d r0 = r0.a()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends V0.U {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final U0.d f23206a;

        public b(U0.d r1) {
                r0 = this;
                r0.<init>()
                r0.f23206a = r1
                return
        }

        @Override // V0.U
        public final U0.d a() {
                r0 = this;
                U0.d r0 = r0.f23206a
                return r0
        }

        public final boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                boolean r1 = r4 instanceof V0.U.b
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                V0.U$b r4 = (V0.U.b) r4
                U0.d r4 = r4.f23206a
                U0.d r3 = r3.f23206a
                boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
                if (r3 != 0) goto L17
                return r2
            L17:
                return r0
        }

        public final int hashCode() {
                r0 = this;
                U0.d r0 = r0.f23206a
                int r0 = r0.hashCode()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends V0.U {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final U0.e f23207a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final V0.C2545k f23208b;

        public c(U0.e r2) {
                r1 = this;
                r1.<init>()
                r1.f23207a = r2
                boolean r0 = Ei.N.f(r2)
                if (r0 != 0) goto L13
                V0.k r0 = V0.C2547m.a()
                V0.X.F(r0, r2)
                goto L14
            L13:
                r0 = 0
            L14:
                r1.f23208b = r0
                return
        }

        @Override // V0.U
        public final U0.d a() {
                r4 = this;
                U0.d r0 = new U0.d
                U0.e r4 = r4.f23207a
                float r1 = r4.f21749a
                float r2 = r4.f21751c
                float r3 = r4.f21752d
                float r4 = r4.f21750b
                r0.<init>(r1, r4, r2, r3)
                return r0
        }

        public final boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                boolean r1 = r4 instanceof V0.U.c
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                V0.U$c r4 = (V0.U.c) r4
                U0.e r4 = r4.f23207a
                U0.e r3 = r3.f23207a
                boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
                if (r3 != 0) goto L17
                return r2
            L17:
                return r0
        }

        public final int hashCode() {
                r0 = this;
                U0.e r0 = r0.f23207a
                int r0 = r0.hashCode()
                return r0
        }
    }

    public U() {
            r0 = this;
            r0.<init>()
            return
    }

    public abstract U0.d a();
}
