package p430v2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0847c f77206a = new C0847c(null, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0847c f77207b = new C0847c(null, true);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C0847c f77208c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C0847c f77209d;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f77210a = new a();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final a f77211a;

        public b(a aVar) {
            this.f77211a = aVar;
        }

        public abstract boolean a();

        /* JADX WARN: Code duplicated, block: B:21:0x0034  */
        public final boolean b(int i10, CharSequence charSequence) {
            if (charSequence == null || i10 < 0 || charSequence.length() - i10 < 0) {
                throw new IllegalArgumentException();
            }
            if (this.f77211a == null) {
                return a();
            }
            char c10 = 0;
            c10 = 2;
            for (int i11 = 0; i11 < i10 && c10 == 2; i11++) {
                byte directionality = Character.getDirectionality(charSequence.charAt(i11));
                C0847c c0847c = c.f77206a;
                if (directionality == 0) {
                    c10 = 1;
                    continue;
                } else if (directionality != 1 && directionality != 2) {
                    switch (directionality) {
                        case 14:
                        case 15:
                            c10 = 1;
                            continue;
                        case 16:
                        case 17:
                            break;
                        default:
                            c10 = 2;
                            continue;
                    }
                }
            }
            if (c10 == 0) {
                return true;
            }
            if (c10 != 1) {
                return a();
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: v2.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static class C0847c extends b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f77212b;

        public C0847c(a aVar, boolean z10) {
            super(aVar);
            this.f77212b = z10;
        }

        @Override // v2.c.b
        public final boolean a() {
            return this.f77212b;
        }
    }

    static {
        a aVar = a.f77210a;
        f77208c = new C0847c(aVar, false);
        f77209d = new C0847c(aVar, true);
    }
}
