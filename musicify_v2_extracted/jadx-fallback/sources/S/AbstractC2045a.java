package S;

/* JADX INFO: renamed from: S.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2045a {

    /* JADX INFO: renamed from: S.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0194a extends S.AbstractC2045a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p252m1.C5461o f18711a;

        public C0194a(p252m1.C5461o r1) {
                r0 = this;
                r0.<init>()
                r0.f18711a = r1
                return
        }

        public final boolean equals(java.lang.Object r2) {
                r1 = this;
                if (r1 != r2) goto L3
                goto L16
            L3:
                boolean r0 = r2 instanceof S.AbstractC2045a.C0194a
                if (r0 != 0) goto L8
                goto L14
            L8:
                S.a$a r2 = (S.AbstractC2045a.C0194a) r2
                m1.o r1 = r1.f18711a
                m1.o r2 = r2.f18711a
                boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
                if (r1 != 0) goto L16
            L14:
                r1 = 0
                return r1
            L16:
                r1 = 1
                return r1
        }

        public final int hashCode() {
                r0 = this;
                m1.o r0 = r0.f18711a
                int r0 = r0.hashCode()
                return r0
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Value(alignmentLine="
                r0.<init>(r1)
                m1.o r2 = r2.f18711a
                r0.append(r2)
                r2 = 41
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }
}
