package p493y7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface F {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p493y7.F {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f84904a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final p493y7.u f84905b;

        public a(boolean r2) {
                r1 = this;
                y7.u r0 = new y7.u
                r0.<init>()
                r1.<init>()
                r1.f84904a = r2
                r1.f84905b = r0
                return
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof y7.F.a
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                y7.F$a r5 = (y7.F.a) r5
                boolean r1 = r5.f84904a
                boolean r3 = r4.f84904a
                if (r3 == r1) goto L13
                return r2
            L13:
                y7.u r4 = r4.f84905b
                y7.u r5 = r5.f84905b
                boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
                if (r4 != 0) goto L1e
                return r2
            L1e:
                return r0
        }

        public final int hashCode() {
                r1 = this;
                boolean r0 = r1.f84904a
                int r0 = java.lang.Boolean.hashCode(r0)
                int r0 = r0 * 31
                y7.u r1 = r1.f84905b
                int r1 = r1.hashCode()
                int r1 = r1 + r0
                return r1
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "AddMusic(isSelected="
                r0.<init>(r1)
                boolean r1 = r2.f84904a
                r0.append(r1)
                java.lang.String r1 = ", previewState="
                r0.append(r1)
                y7.u r2 = r2.f84905b
                r0.append(r2)
                java.lang.String r2 = ")"
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p493y7.F {
        public final boolean equals(java.lang.Object r2) {
                r1 = this;
                r0 = 1
                if (r1 != r2) goto L4
                return r0
            L4:
                boolean r1 = r2 instanceof y7.F.b
                if (r1 != 0) goto La
                r1 = 0
                return r1
            La:
                y7.F$b r2 = (y7.F.b) r2
                r2.getClass()
                return r0
        }

        public final int hashCode() {
                r1 = this;
                r1 = 0
                int r0 = java.lang.Boolean.hashCode(r1)
                int r0 = r0 * 31
                int r1 = java.lang.Boolean.hashCode(r1)
                int r1 = r1 + r0
                return r1
        }

        public final java.lang.String toString() {
                r0 = this;
                java.lang.String r0 = "EditPlaylist(isSelected=false, isDraggable=false)"
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements p493y7.F {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final y7.F.c f84906a = null;

        static {
                y7.F$c r0 = new y7.F$c
                r0.<init>()
                y7.F.c.f84906a = r0
                return
        }

        public final boolean equals(java.lang.Object r2) {
                r1 = this;
                r0 = 1
                if (r1 != r2) goto L4
                return r0
            L4:
                boolean r1 = r2 instanceof y7.F.c
                if (r1 != 0) goto La
                r1 = 0
                return r1
            La:
                return r0
        }

        public final int hashCode() {
                r0 = this;
                r0 = -1353668331(0xffffffffaf50a915, float:-1.897756E-10)
                return r0
        }

        public final java.lang.String toString() {
                r0 = this;
                java.lang.String r0 = "Normal"
                return r0
        }
    }
}
