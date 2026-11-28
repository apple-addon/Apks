package p268mh;

/* JADX INFO: renamed from: mh.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface InterfaceC5520q {

    /* JADX INFO: renamed from: mh.q$a */
    /* JADX INFO: compiled from: MusicApp */
    @p287ni.b
    public static final class a implements p268mh.InterfaceC5520q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final V0.AbstractC2555v f65596a;

        public /* synthetic */ a(V0.AbstractC2555v r1) {
                r0 = this;
                r0.<init>()
                r0.f65596a = r1
                return
        }

        public final boolean equals(java.lang.Object r2) {
                r1 = this;
                boolean r0 = r2 instanceof p268mh.InterfaceC5520q.a
                if (r0 != 0) goto L5
                goto L11
            L5:
                mh.q$a r2 = (p268mh.InterfaceC5520q.a) r2
                V0.v r2 = r2.f65596a
                V0.v r1 = r1.f65596a
                boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
                if (r1 != 0) goto L13
            L11:
                r1 = 0
                return r1
            L13:
                r1 = 1
                return r1
        }

        public final int hashCode() {
                r0 = this;
                V0.v r0 = r0.f65596a
                int r0 = r0.hashCode()
                return r0
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Brush(brush="
                r0.<init>(r1)
                V0.v r2 = r2.f65596a
                r0.append(r2)
                java.lang.String r2 = ")"
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    /* JADX INFO: renamed from: mh.q$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p268mh.InterfaceC5520q {
        public final boolean equals(java.lang.Object r3) {
                r2 = this;
                if (r2 != r3) goto L3
                goto L2d
            L3:
                boolean r2 = r3 instanceof p268mh.InterfaceC5520q.b
                if (r2 != 0) goto L8
                goto L2b
            L8:
                mh.q$b r3 = (p268mh.InterfaceC5520q.b) r3
                r3.getClass()
                r2 = 0
                boolean r0 = U0.c.b(r2, r2)
                if (r0 != 0) goto L16
                goto L2b
            L16:
                r0 = 0
                int r1 = java.lang.Float.compare(r0, r0)
                if (r1 == 0) goto L1e
                goto L2b
            L1e:
                boolean r2 = U0.c.b(r2, r2)
                if (r2 != 0) goto L25
                goto L2b
            L25:
                int r2 = java.lang.Float.compare(r0, r0)
                if (r2 == 0) goto L2d
            L2b:
                r2 = 0
                return r2
            L2d:
                r2 = 1
                return r2
        }

        public final int hashCode() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public final java.lang.String toString() {
                r4 = this;
                r0 = 0
                java.lang.String r4 = U0.c.h(r0)
                java.lang.String r0 = U0.c.h(r0)
                java.lang.String r1 = "LinearGradient(easing=null, start="
                java.lang.String r2 = ", startIntensity=0.0, end="
                java.lang.String r3 = ", endIntensity=0.0, preferPerformance=false)"
                java.lang.String r4 = J3.C1344j.e(r1, r4, r2, r0, r3)
                return r4
        }
    }

    /* JADX INFO: renamed from: mh.q$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements p268mh.InterfaceC5520q {
        public final boolean equals(java.lang.Object r1) {
                r0 = this;
                if (r0 != r1) goto L3
                goto L2d
            L3:
                boolean r0 = r1 instanceof p268mh.InterfaceC5520q.c
                if (r0 != 0) goto L8
                goto L2b
            L8:
                mh.q$c r1 = (p268mh.InterfaceC5520q.c) r1
                r1.getClass()
                r0 = 0
                boolean r0 = U0.c.b(r0, r0)
                if (r0 != 0) goto L16
                goto L2b
            L16:
                r0 = 0
                int r1 = java.lang.Float.compare(r0, r0)
                if (r1 == 0) goto L1e
                goto L2b
            L1e:
                int r1 = java.lang.Float.compare(r0, r0)
                if (r1 == 0) goto L25
                goto L2b
            L25:
                int r0 = java.lang.Float.compare(r0, r0)
                if (r0 == 0) goto L2d
            L2b:
                r0 = 0
                return r0
            L2d:
                r0 = 1
                return r0
        }

        public final int hashCode() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public final java.lang.String toString() {
                r2 = this;
                r0 = 0
                java.lang.String r2 = U0.c.h(r0)
                java.lang.String r0 = "RadialGradient(easing=null, center="
                java.lang.String r1 = ", centerIntensity=0.0, radius=0.0, radiusIntensity=0.0)"
                java.lang.String r2 = F9.j.c(r0, r2, r1)
                return r2
        }
    }
}
