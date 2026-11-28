package p303od;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class s implements java.io.Serializable {

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends od.s.c {
        @Override // od.s.c
        public final java.lang.String e(java.lang.String r8) {
                r7 = this;
                if (r8 != 0) goto L3
                return r8
            L3:
                int r7 = r8.length()
                if (r7 != 0) goto La
                return r8
            La:
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                int r1 = r7 >> 1
                int r1 = r1 + r7
                r0.<init>(r1)
                r1 = 0
                r2 = r1
                r3 = r2
            L15:
                if (r2 >= r7) goto L3f
                char r4 = r8.charAt(r2)
                char r5 = java.lang.Character.toLowerCase(r4)
                r6 = 45
                if (r5 != r4) goto L30
                r4 = 1
                if (r3 <= r4) goto L2e
                int r3 = r0.length()
                int r3 = r3 - r4
                r0.insert(r3, r6)
            L2e:
                r3 = r1
                goto L39
            L30:
                if (r3 != 0) goto L37
                if (r2 <= 0) goto L37
                r0.append(r6)
            L37:
                int r3 = r3 + 1
            L39:
                r0.append(r5)
                int r2 = r2 + 1
                goto L15
            L3f:
                java.lang.String r7 = r0.toString()
                return r7
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b extends od.s.c {
        @Override // od.s.c
        public final java.lang.String e(java.lang.String r1) {
                r0 = this;
                java.lang.String r0 = r1.toLowerCase()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class c extends p303od.s {
        @Override // p303od.s
        public final java.lang.String a(java.lang.String r1) {
                r0 = this;
                java.lang.String r0 = r0.e(r1)
                return r0
        }

        @Override // p303od.s
        public final java.lang.String b(java.lang.String r1) {
                r0 = this;
                java.lang.String r0 = r0.e(r1)
                return r0
        }

        @Override // p303od.s
        public final java.lang.String c(java.lang.String r1) {
                r0 = this;
                java.lang.String r0 = r0.e(r1)
                return r0
        }

        @Override // p303od.s
        public final java.lang.String d(java.lang.String r1) {
                r0 = this;
                java.lang.String r0 = r0.e(r1)
                return r0
        }

        public abstract java.lang.String e(java.lang.String r1);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class d extends od.s.c {
        @Override // od.s.c
        public final java.lang.String e(java.lang.String r10) {
                r9 = this;
                if (r10 != 0) goto L3
                return r10
            L3:
                int r9 = r10.length()
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                int r1 = r9 * 2
                r0.<init>(r1)
                r1 = 0
                r2 = r1
                r3 = r2
                r4 = r3
            L12:
                if (r2 >= r9) goto L44
                char r5 = r10.charAt(r2)
                r6 = 95
                if (r2 > 0) goto L1e
                if (r5 == r6) goto L41
            L1e:
                boolean r7 = java.lang.Character.isUpperCase(r5)
                r8 = 1
                if (r7 == 0) goto L3c
                if (r4 != 0) goto L36
                if (r3 <= 0) goto L36
                int r4 = r3 + (-1)
                char r4 = r0.charAt(r4)
                if (r4 == r6) goto L36
                r0.append(r6)
                int r3 = r3 + 1
            L36:
                char r5 = java.lang.Character.toLowerCase(r5)
                r4 = r8
                goto L3d
            L3c:
                r4 = r1
            L3d:
                r0.append(r5)
                int r3 = r3 + r8
            L41:
                int r2 = r2 + 1
                goto L12
            L44:
                if (r3 <= 0) goto L4b
                java.lang.String r9 = r0.toString()
                return r9
            L4b:
                return r10
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class e extends od.s.c {
        @Override // od.s.c
        public final java.lang.String e(java.lang.String r3) {
                r2 = this;
                if (r3 == 0) goto L22
                int r2 = r3.length()
                if (r2 != 0) goto L9
                goto L22
            L9:
                r2 = 0
                char r0 = r3.charAt(r2)
                char r1 = java.lang.Character.toUpperCase(r0)
                if (r0 != r1) goto L15
                return r3
            L15:
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>(r3)
                r0.setCharAt(r2, r1)
                java.lang.String r2 = r0.toString()
                return r2
            L22:
                return r3
        }
    }

    static {
            od.s$d r0 = new od.s$d
            r0.<init>()
            od.s$e r0 = new od.s$e
            r0.<init>()
            od.s r0 = new od.s
            r0.<init>()
            od.s$b r0 = new od.s$b
            r0.<init>()
            od.s$a r0 = new od.s$a
            r0.<init>()
            return
    }

    public s() {
            r0 = this;
            r0.<init>()
            return
    }

    public java.lang.String a(java.lang.String r1) {
            r0 = this;
            return r1
    }

    public java.lang.String b(java.lang.String r1) {
            r0 = this;
            return r1
    }

    public java.lang.String c(java.lang.String r1) {
            r0 = this;
            return r1
    }

    public java.lang.String d(java.lang.String r1) {
            r0 = this;
            return r1
    }
}
