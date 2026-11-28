package p521Z3;

import p195J3.C2446B;

/* JADX INFO: renamed from: Z3.F */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC8176F {

    /* JADX INFO: renamed from: Z3.F$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final C8177G f28371a;

        /* JADX INFO: renamed from: b */
        public final C8177G f28372b;

        public a(C8177G c8177g, C8177G c8177g2) {
            this.f28371a = c8177g;
            this.f28372b = c8177g2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && a.class == obj.getClass()) {
                a aVar = (a) obj;
                if (this.f28371a.equals(aVar.f28371a) && this.f28372b.equals(aVar.f28372b)) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            return this.f28372b.hashCode() + (this.f28371a.hashCode() * 31);
        }

        public final String toString() {
            String str;
            StringBuilder sb2 = new StringBuilder("[");
            C8177G c8177g = this.f28371a;
            sb2.append(c8177g);
            C8177G c8177g2 = this.f28372b;
            if (c8177g.equals(c8177g2)) {
                str = "";
            } else {
                str = ", " + c8177g2;
            }
            return C2446B.m3847a(sb2, str, "]");
        }
    }

    /* JADX INFO: renamed from: Z3.F$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b implements InterfaceC8176F {

        /* JADX INFO: renamed from: a */
        public final long f28373a;

        /* JADX INFO: renamed from: b */
        public final a f28374b;

        public b(long j10) {
            this(j10, 0L);
        }

        @Override // p521Z3.InterfaceC8176F
        public final long getDurationUs() {
            return this.f28373a;
        }

        @Override // p521Z3.InterfaceC8176F
        public final a getSeekPoints(long j10) {
            return this.f28374b;
        }

        @Override // p521Z3.InterfaceC8176F
        public final boolean isSeekable() {
            return false;
        }

        public b(long j10, long j11) {
            this.f28373a = j10;
            C8177G c8177g = j11 == 0 ? C8177G.f28375c : new C8177G(0L, j11);
            this.f28374b = new a(c8177g, c8177g);
        }
    }

    /* JADX INFO: renamed from: a */
    default boolean mo10696a() {
        return false;
    }

    long getDurationUs();

    a getSeekPoints(long j10);

    boolean isSeekable();
}
