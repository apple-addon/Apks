package p135G5;

/* JADX INFO: renamed from: G5.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC1546b {

    /* JADX INFO: renamed from: G5.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: b */
        public static final a f5055b = new a("VERTICAL");

        /* JADX INFO: renamed from: c */
        public static final a f5056c = new a("HORIZONTAL");

        /* JADX INFO: renamed from: a */
        public final String f5057a;

        public a(String str) {
            this.f5057a = str;
        }

        public final String toString() {
            return this.f5057a;
        }
    }

    /* JADX INFO: renamed from: G5.b$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: b */
        public static final b f5058b = new b("FLAT");

        /* JADX INFO: renamed from: c */
        public static final b f5059c = new b("HALF_OPENED");

        /* JADX INFO: renamed from: a */
        public final String f5060a;

        public b(String str) {
            this.f5060a = str;
        }

        public final String toString() {
            return this.f5060a;
        }
    }

    /* JADX INFO: renamed from: a */
    a mo2658a();

    b getState();
}
