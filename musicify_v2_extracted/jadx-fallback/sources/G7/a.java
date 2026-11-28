package G7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f5067a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f5068b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f5069c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.String f5070d;

    /* JADX INFO: renamed from: G7.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0056a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f5071a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.lang.String f5072b;

        public C0056a(java.lang.String r2, java.lang.String r3) {
                r1 = this;
                java.lang.String r0 = "url"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.f5071a = r2
                r1.f5072b = r3
                return
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof G7.a.C0056a
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                G7.a$a r5 = (G7.a.C0056a) r5
                java.lang.String r1 = r5.f5071a
                java.lang.String r3 = r4.f5071a
                boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
                if (r1 != 0) goto L17
                return r2
            L17:
                java.lang.String r4 = r4.f5072b
                java.lang.String r5 = r5.f5072b
                boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
                if (r4 != 0) goto L22
                return r2
            L22:
                return r0
        }

        public final int hashCode() {
                r1 = this;
                java.lang.String r0 = r1.f5071a
                int r0 = r0.hashCode()
                int r0 = r0 * 31
                java.lang.String r1 = r1.f5072b
                int r1 = r1.hashCode()
                int r1 = r1 + r0
                return r1
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "OpenUrlJsonResponse(url="
                r0.<init>(r1)
                java.lang.String r1 = r2.f5071a
                r0.append(r1)
                java.lang.String r1 = ", jsonBody="
                r0.append(r1)
                java.lang.String r2 = r2.f5072b
                java.lang.String r1 = ")"
                java.lang.String r2 = J3.B.a(r0, r2, r1)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public java.lang.String f5073a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public java.util.HashMap<java.lang.String, java.lang.String> f5074b;

        public b() {
                r0 = this;
                r0 = 0
                throw r0
        }
    }

    public /* synthetic */ a(int r1, java.lang.String r2, boolean r3) {
            r0 = this;
            r1 = r1 & 2
            if (r1 == 0) goto L5
            r3 = 0
        L5:
            r1 = 0
            r0.<init>(r2, r1, r1, r3)
            return
    }

    public a(java.lang.String r2, java.lang.String r3, java.lang.String r4, boolean r5) {
            r1 = this;
            java.lang.String r0 = "url"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f5069c = r2
            r1.f5068b = r5
            r1.f5070d = r3
            r1.f5067a = r4
            return
    }

    public a(java.lang.String r2, boolean r3) {
            r1 = this;
            java.lang.String r0 = "url"
            kotlin.jvm.internal.l.g(r2, r0)
            r0 = 12
            r1.<init>(r0, r2, r3)
            return
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "OpenUrlData(callback="
            r0.<init>(r1)
            java.lang.String r1 = r2.f5067a
            r0.append(r1)
            java.lang.String r1 = ", body=null, isExternal="
            r0.append(r1)
            boolean r1 = r2.f5068b
            r0.append(r1)
            java.lang.String r1 = ", url="
            r0.append(r1)
            java.lang.String r1 = r2.f5069c
            r0.append(r1)
            java.lang.String r1 = ", urlTag="
            r0.append(r1)
            java.lang.String r2 = r2.f5070d
            java.lang.String r1 = ")"
            java.lang.String r2 = J3.B.a(r0, r2, r1)
            return r2
    }
}
