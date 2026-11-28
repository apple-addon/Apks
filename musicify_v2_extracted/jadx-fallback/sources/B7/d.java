package B7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface d {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements B7.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f932a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.lang.String f933b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.lang.String f934c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final java.lang.String f935d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f936e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final java.lang.String f937f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final java.lang.Integer f938g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final boolean f939h;

        public a(java.lang.String r1, java.lang.String r2, java.lang.String r3, java.lang.String r4, boolean r5, java.lang.String r6, java.lang.Integer r7, boolean r8) {
                r0 = this;
                r0.<init>()
                r0.f932a = r1
                r0.f933b = r2
                r0.f934c = r3
                r0.f935d = r4
                r0.f936e = r5
                r0.f937f = r6
                r0.f938g = r7
                r0.f939h = r8
                return
        }

        @Override // B7.d
        public final java.lang.String a() {
                r0 = this;
                java.lang.String r0 = r0.f937f
                return r0
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof B7.d.a
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                B7.d$a r5 = (B7.d.a) r5
                java.lang.String r1 = r5.f932a
                java.lang.String r3 = r4.f932a
                boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
                if (r1 != 0) goto L17
                return r2
            L17:
                java.lang.String r1 = r4.f933b
                java.lang.String r3 = r5.f933b
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L22
                return r2
            L22:
                java.lang.String r1 = r4.f934c
                java.lang.String r3 = r5.f934c
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L2d
                return r2
            L2d:
                java.lang.String r1 = r4.f935d
                java.lang.String r3 = r5.f935d
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L38
                return r2
            L38:
                boolean r1 = r4.f936e
                boolean r3 = r5.f936e
                if (r1 == r3) goto L3f
                return r2
            L3f:
                java.lang.String r1 = r4.f937f
                java.lang.String r3 = r5.f937f
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L4a
                return r2
            L4a:
                java.lang.Integer r1 = r4.f938g
                java.lang.Integer r3 = r5.f938g
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L55
                return r2
            L55:
                boolean r4 = r4.f939h
                boolean r5 = r5.f939h
                if (r4 == r5) goto L5c
                return r2
            L5c:
                return r0
        }

        @Override // B7.d
        public final java.lang.Integer getAudioTraits() {
                r0 = this;
                java.lang.Integer r0 = r0.f938g
                return r0
        }

        @Override // B7.d
        public final java.lang.String getSubtitle() {
                r0 = this;
                java.lang.String r0 = r0.f933b
                return r0
        }

        @Override // B7.d
        public final java.lang.String getTitle() {
                r0 = this;
                java.lang.String r0 = r0.f932a
                return r0
        }

        public final int hashCode() {
                r4 = this;
                java.lang.String r0 = r4.f932a
                int r0 = r0.hashCode()
                r1 = 31
                int r0 = r0 * r1
                java.lang.String r2 = r4.f933b
                int r0 = J3.C.a(r0, r1, r2)
                r2 = 0
                java.lang.String r3 = r4.f934c
                if (r3 != 0) goto L16
                r3 = r2
                goto L1a
            L16:
                int r3 = r3.hashCode()
            L1a:
                int r0 = r0 + r3
                int r0 = r0 * r1
                java.lang.String r3 = r4.f935d
                if (r3 != 0) goto L22
                r3 = r2
                goto L26
            L22:
                int r3 = r3.hashCode()
            L26:
                int r0 = r0 + r3
                int r0 = r0 * r1
                boolean r3 = r4.f936e
                int r0 = F9.j.b(r0, r1, r3)
                java.lang.String r3 = r4.f937f
                if (r3 != 0) goto L34
                r3 = r2
                goto L38
            L34:
                int r3 = r3.hashCode()
            L38:
                int r0 = r0 + r3
                int r0 = r0 * r1
                java.lang.Integer r3 = r4.f938g
                if (r3 != 0) goto L3f
                goto L43
            L3f:
                int r2 = r3.hashCode()
            L43:
                int r0 = r0 + r2
                int r0 = r0 * r1
                boolean r4 = r4.f939h
                int r4 = java.lang.Boolean.hashCode(r4)
                int r4 = r4 + r0
                return r4
        }

        @Override // B7.d
        public final boolean isExplicit() {
                r0 = this;
                boolean r0 = r0.f939h
                return r0
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Album(title="
                r0.<init>(r1)
                java.lang.String r1 = r2.f932a
                r0.append(r1)
                java.lang.String r1 = ", subtitle="
                r0.append(r1)
                java.lang.String r1 = r2.f933b
                r0.append(r1)
                java.lang.String r1 = ", genre="
                r0.append(r1)
                java.lang.String r1 = r2.f934c
                r0.append(r1)
                java.lang.String r1 = ", releaseYear="
                r0.append(r1)
                java.lang.String r1 = r2.f935d
                r0.append(r1)
                java.lang.String r1 = ", isUpcoming="
                r0.append(r1)
                boolean r1 = r2.f936e
                r0.append(r1)
                java.lang.String r1 = ", editorialNotes="
                r0.append(r1)
                java.lang.String r1 = r2.f937f
                r0.append(r1)
                java.lang.String r1 = ", audioTraits="
                r0.append(r1)
                java.lang.Integer r1 = r2.f938g
                r0.append(r1)
                java.lang.String r1 = ", isExplicit="
                r0.append(r1)
                boolean r2 = r2.f939h
                java.lang.String r1 = ")"
                java.lang.String r2 = J3.C1340h.b(r0, r2, r1)
                return r2
        }
    }

    java.lang.String a();

    java.lang.Integer getAudioTraits();

    java.lang.String getSubtitle();

    java.lang.String getTitle();

    boolean isExplicit();
}
