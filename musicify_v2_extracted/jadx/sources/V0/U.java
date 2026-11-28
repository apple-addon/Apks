package V0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class U {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends U {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final C2545k f23205a;

        public a(C2545k c2545k) {
            this.f23205a = c2545k;
        }

        @Override // V0.U
        public final U0.d a() {
            return this.f23205a.a();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends U {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final U0.d f23206a;

        public b(U0.d dVar) {
            this.f23206a = dVar;
        }

        @Override // V0.U
        public final U0.d a() {
            return this.f23206a;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof b) {
                return kotlin.jvm.internal.l.c(this.f23206a, ((b) obj).f23206a);
            }
            return false;
        }

        public final int hashCode() {
            return this.f23206a.hashCode();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends U {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final U0.e f23207a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final C2545k f23208b;

        public c(U0.e eVar) {
            C2545k c2545kA;
            this.f23207a = eVar;
            if (Ei.N.f(eVar)) {
                c2545kA = null;
            } else {
                c2545kA = C2547m.a();
                c2545kA.A(eVar, X.a.CounterClockwise);
            }
            this.f23208b = c2545kA;
        }

        @Override // V0.U
        public final U0.d a() {
            U0.e eVar = this.f23207a;
            return new U0.d(eVar.f21749a, eVar.f21750b, eVar.f21751c, eVar.f21752d);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof c) {
                return kotlin.jvm.internal.l.c(this.f23207a, ((c) obj).f23207a);
            }
            return false;
        }

        public final int hashCode() {
            return this.f23207a.hashCode();
        }
    }

    public abstract U0.d a();
}
