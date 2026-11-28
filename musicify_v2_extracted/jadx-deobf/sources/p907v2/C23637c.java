package p907v2;

/* JADX INFO: renamed from: v2.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23637c {

    /* JADX INFO: renamed from: a */
    public static final c f78962a = new c(null, false);

    /* JADX INFO: renamed from: b */
    public static final c f78963b = new c(null, true);

    /* JADX INFO: renamed from: c */
    public static final c f78964c;

    /* JADX INFO: renamed from: d */
    public static final c f78965d;

    /* JADX INFO: renamed from: v2.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a */
        public static final a f78966a = new a();
    }

    /* JADX INFO: renamed from: v2.c$b */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class b {

        /* JADX INFO: renamed from: a */
        public final a f78967a;

        public b(a aVar) {
            this.f78967a = aVar;
        }

        /* JADX INFO: renamed from: a */
        public abstract boolean mo29980a();

        /* JADX WARN: Code duplicated, block: B:21:0x0034  */
        /* JADX INFO: renamed from: b */
        public final boolean m29981b(int i10, CharSequence charSequence) {
            if (charSequence == null || i10 < 0 || charSequence.length() - i10 < 0) {
                throw new IllegalArgumentException();
            }
            if (this.f78967a == null) {
                return mo29980a();
            }
            char c10 = 0;
            c10 = 2;
            for (int i11 = 0; i11 < i10 && c10 == 2; i11++) {
                byte directionality = Character.getDirectionality(charSequence.charAt(i11));
                c cVar = C23637c.f78962a;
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
                return mo29980a();
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: v2.c$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class c extends b {

        /* JADX INFO: renamed from: b */
        public final boolean f78968b;

        public c(a aVar, boolean z10) {
            super(aVar);
            this.f78968b = z10;
        }

        @Override // p907v2.C23637c.b
        /* JADX INFO: renamed from: a */
        public final boolean mo29980a() {
            return this.f78968b;
        }
    }

    static {
        a aVar = a.f78966a;
        f78964c = new c(aVar, false);
        f78965d = new c(aVar, true);
    }
}
