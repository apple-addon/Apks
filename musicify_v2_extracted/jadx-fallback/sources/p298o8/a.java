package p298o8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a<T> {

    /* JADX INFO: renamed from: o8.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0786a<T> extends p298o8.a<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f67058a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.lang.String f67059b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final T f67060c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final p298o8.f f67061d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final java.lang.String f67062e;

        public C0786a(java.lang.String r2, java.lang.String r3, T r4, p298o8.f r5, java.lang.String r6) {
                r1 = this;
                java.lang.String r0 = "id"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "positionUUID"
                kotlin.jvm.internal.l.g(r3, r0)
                java.lang.String r0 = "position"
                kotlin.jvm.internal.l.g(r5, r0)
                r1.<init>()
                r1.f67058a = r2
                r1.f67059b = r3
                r1.f67060c = r4
                r1.f67061d = r5
                r1.f67062e = r6
                return
        }

        @Override // p298o8.a
        public final p298o8.a<T> a() {
                r4 = this;
                o8.a$d r0 = new o8.a$d
                T r1 = r4.f67060c
                java.lang.String r2 = r4.f67062e
                java.lang.String r4 = r4.f67058a
                r3 = 8
                r0.<init>(r3, r1, r4, r2)
                return r0
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof p298o8.a.C0786a
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                o8.a$a r5 = (p298o8.a.C0786a) r5
                java.lang.String r1 = r5.f67058a
                java.lang.String r3 = r4.f67058a
                boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
                if (r1 != 0) goto L17
                return r2
            L17:
                java.lang.String r1 = r4.f67059b
                java.lang.String r3 = r5.f67059b
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L22
                return r2
            L22:
                T r1 = r4.f67060c
                T r3 = r5.f67060c
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L2d
                return r2
            L2d:
                o8.f r1 = r4.f67061d
                o8.f r3 = r5.f67061d
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L38
                return r2
            L38:
                java.lang.String r4 = r4.f67062e
                java.lang.String r5 = r5.f67062e
                boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
                if (r4 != 0) goto L43
                return r2
            L43:
                return r0
        }

        public final int hashCode() {
                r4 = this;
                java.lang.String r0 = r4.f67058a
                int r0 = r0.hashCode()
                r1 = 31
                int r0 = r0 * r1
                java.lang.String r2 = r4.f67059b
                int r0 = J3.C.a(r0, r1, r2)
                r2 = 0
                T r3 = r4.f67060c
                if (r3 != 0) goto L16
                r3 = r2
                goto L1a
            L16:
                int r3 = r3.hashCode()
            L1a:
                int r0 = r0 + r3
                int r0 = r0 * r1
                o8.f r3 = r4.f67061d
                int r3 = r3.hashCode()
                int r3 = r3 + r0
                int r3 = r3 * r1
                java.lang.String r4 = r4.f67062e
                if (r4 != 0) goto L29
                goto L2d
            L29:
                int r2 = r4.hashCode()
            L2d:
                int r3 = r3 + r2
                return r3
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Add(id="
                r0.<init>(r1)
                java.lang.String r1 = r2.f67058a
                r0.append(r1)
                java.lang.String r1 = ", positionUUID="
                r0.append(r1)
                java.lang.String r1 = r2.f67059b
                r0.append(r1)
                java.lang.String r1 = ", value="
                r0.append(r1)
                T r1 = r2.f67060c
                r0.append(r1)
                java.lang.String r1 = ", position="
                r0.append(r1)
                o8.f r1 = r2.f67061d
                r0.append(r1)
                java.lang.String r1 = ", resolvedPositionUUID="
                r0.append(r1)
                java.lang.String r2 = r2.f67062e
                java.lang.String r1 = ")"
                java.lang.String r2 = J3.B.a(r0, r2, r1)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T> extends p298o8.a<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.util.List<o8.a.d<T>> f67063a;

        public b(java.util.List<o8.a.d<T>> r2) {
                r1 = this;
                java.lang.String r0 = "removedOps"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.f67063a = r2
                return
        }

        @Override // p298o8.a
        public final p298o8.a<T> a() {
                r1 = this;
                o8.a$e r0 = new o8.a$e
                java.util.List<o8.a$d<T>> r1 = r1.f67063a
                r0.<init>(r1)
                return r0
        }

        public final boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                boolean r1 = r4 instanceof o8.a.b
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                o8.a$b r4 = (o8.a.b) r4
                java.util.List<o8.a$d<T>> r3 = r3.f67063a
                java.util.List<o8.a$d<T>> r4 = r4.f67063a
                boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
                if (r3 != 0) goto L17
                return r2
            L17:
                return r0
        }

        public final int hashCode() {
                r0 = this;
                java.util.List<o8.a$d<T>> r0 = r0.f67063a
                int r0 = r0.hashCode()
                return r0
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "AddAll(removedOps="
                r0.<init>(r1)
                java.util.List<o8.a$d<T>> r2 = r2.f67063a
                java.lang.String r1 = ")"
                java.lang.String r2 = G4.I.b(r0, r2, r1)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c<T> extends p298o8.a<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f67064a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.lang.String f67065b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final p298o8.f f67066c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final java.lang.String f67067d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final java.lang.String f67068e;

        public c(java.lang.String r2, java.lang.String r3, p298o8.f r4, java.lang.String r5, java.lang.String r6) {
                r1 = this;
                java.lang.String r0 = "id"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "newPositionUUID"
                kotlin.jvm.internal.l.g(r3, r0)
                java.lang.String r0 = "position"
                kotlin.jvm.internal.l.g(r4, r0)
                r1.<init>()
                r1.f67064a = r2
                r1.f67065b = r3
                r1.f67066c = r4
                r1.f67067d = r5
                r1.f67068e = r6
                return
        }

        @Override // p298o8.a
        public final p298o8.a<T> a() {
                r8 = this;
                java.lang.String r0 = r8.f67068e
                if (r0 == 0) goto Lb
                o8.f$a r1 = new o8.f$a
                r1.<init>(r0)
            L9:
                r5 = r1
                goto Le
            Lb:
                o8.f$b r1 = o8.f.b.f67085a
                goto L9
            Le:
                o8.a$c r2 = new o8.a$c
                java.lang.String r4 = r8.f67067d
                kotlin.jvm.internal.l.d(r4)
                o8.f r0 = r8.f67066c
                boolean r1 = r0 instanceof o8.f.a
                if (r1 == 0) goto L21
                o8.f$a r0 = (o8.f.a) r0
                java.lang.String r0 = r0.f67084a
            L1f:
                r7 = r0
                goto L23
            L21:
                r0 = 0
                goto L1f
            L23:
                java.lang.String r3 = r8.f67064a
                java.lang.String r6 = r8.f67065b
                r2.<init>(r3, r4, r5, r6, r7)
                return r2
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof o8.a.c
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                o8.a$c r5 = (o8.a.c) r5
                java.lang.String r1 = r5.f67064a
                java.lang.String r3 = r4.f67064a
                boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
                if (r1 != 0) goto L17
                return r2
            L17:
                java.lang.String r1 = r4.f67065b
                java.lang.String r3 = r5.f67065b
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L22
                return r2
            L22:
                o8.f r1 = r4.f67066c
                o8.f r3 = r5.f67066c
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L2d
                return r2
            L2d:
                java.lang.String r1 = r4.f67067d
                java.lang.String r3 = r5.f67067d
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L38
                return r2
            L38:
                java.lang.String r4 = r4.f67068e
                java.lang.String r5 = r5.f67068e
                boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
                if (r4 != 0) goto L43
                return r2
            L43:
                return r0
        }

        public final int hashCode() {
                r4 = this;
                java.lang.String r0 = r4.f67064a
                int r0 = r0.hashCode()
                r1 = 31
                int r0 = r0 * r1
                java.lang.String r2 = r4.f67065b
                int r0 = J3.C.a(r0, r1, r2)
                o8.f r2 = r4.f67066c
                int r2 = r2.hashCode()
                int r2 = r2 + r0
                int r2 = r2 * r1
                r0 = 0
                java.lang.String r3 = r4.f67067d
                if (r3 != 0) goto L1e
                r3 = r0
                goto L22
            L1e:
                int r3 = r3.hashCode()
            L22:
                int r2 = r2 + r3
                int r2 = r2 * r1
                java.lang.String r4 = r4.f67068e
                if (r4 != 0) goto L29
                goto L2d
            L29:
                int r0 = r4.hashCode()
            L2d:
                int r2 = r2 + r0
                return r2
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Move(id="
                r0.<init>(r1)
                java.lang.String r1 = r2.f67064a
                r0.append(r1)
                java.lang.String r1 = ", newPositionUUID="
                r0.append(r1)
                java.lang.String r1 = r2.f67065b
                r0.append(r1)
                java.lang.String r1 = ", position="
                r0.append(r1)
                o8.f r1 = r2.f67066c
                r0.append(r1)
                java.lang.String r1 = ", previousPositionUUID="
                r0.append(r1)
                java.lang.String r1 = r2.f67067d
                r0.append(r1)
                java.lang.String r1 = ", predecessorPositionUUID="
                r0.append(r1)
                java.lang.String r2 = r2.f67068e
                java.lang.String r1 = ")"
                java.lang.String r2 = J3.B.a(r0, r2, r1)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d<T> extends p298o8.a<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f67069a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final T f67070b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.lang.String f67071c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final java.lang.String f67072d;

        public /* synthetic */ d(int r3, java.lang.Object r4, java.lang.String r5, java.lang.String r6) {
                r2 = this;
                r0 = r3 & 2
                r1 = 0
                if (r0 == 0) goto L6
                r4 = r1
            L6:
                r3 = r3 & 4
                if (r3 == 0) goto Lb
                r6 = r1
            Lb:
                r2.<init>(r5, r4, r6, r1)
                return
        }

        public d(java.lang.String r2, T r3, java.lang.String r4, java.lang.String r5) {
                r1 = this;
                java.lang.String r0 = "id"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.f67069a = r2
                r1.f67070b = r3
                r1.f67071c = r4
                r1.f67072d = r5
                return
        }

        @Override // p298o8.a
        public final p298o8.a<T> a() {
                r8 = this;
                java.lang.String r0 = r8.f67072d
                if (r0 == 0) goto Lb
                o8.f$a r1 = new o8.f$a
                r1.<init>(r0)
            L9:
                r6 = r1
                goto Le
            Lb:
                o8.f$b r1 = o8.f.b.f67085a
                goto L9
            Le:
                o8.a$a r2 = new o8.a$a
                java.lang.String r4 = r8.f67071c
                kotlin.jvm.internal.l.d(r4)
                T r5 = r8.f67070b
                kotlin.jvm.internal.l.d(r5)
                java.lang.String r7 = r8.f67071c
                java.lang.String r3 = r8.f67069a
                r2.<init>(r3, r4, r5, r6, r7)
                return r2
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof o8.a.d
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                o8.a$d r5 = (o8.a.d) r5
                java.lang.String r1 = r5.f67069a
                java.lang.String r3 = r4.f67069a
                boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
                if (r1 != 0) goto L17
                return r2
            L17:
                T r1 = r4.f67070b
                T r3 = r5.f67070b
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L22
                return r2
            L22:
                java.lang.String r1 = r4.f67071c
                java.lang.String r3 = r5.f67071c
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L2d
                return r2
            L2d:
                java.lang.String r4 = r4.f67072d
                java.lang.String r5 = r5.f67072d
                boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
                if (r4 != 0) goto L38
                return r2
            L38:
                return r0
        }

        public final int hashCode() {
                r3 = this;
                java.lang.String r0 = r3.f67069a
                int r0 = r0.hashCode()
                int r0 = r0 * 31
                r1 = 0
                T r2 = r3.f67070b
                if (r2 != 0) goto Lf
                r2 = r1
                goto L13
            Lf:
                int r2 = r2.hashCode()
            L13:
                int r0 = r0 + r2
                int r0 = r0 * 31
                java.lang.String r2 = r3.f67071c
                if (r2 != 0) goto L1c
                r2 = r1
                goto L20
            L1c:
                int r2 = r2.hashCode()
            L20:
                int r0 = r0 + r2
                int r0 = r0 * 31
                java.lang.String r3 = r3.f67072d
                if (r3 != 0) goto L28
                goto L2c
            L28:
                int r1 = r3.hashCode()
            L2c:
                int r0 = r0 + r1
                return r0
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Remove(id="
                r0.<init>(r1)
                java.lang.String r1 = r2.f67069a
                r0.append(r1)
                java.lang.String r1 = ", value="
                r0.append(r1)
                T r1 = r2.f67070b
                r0.append(r1)
                java.lang.String r1 = ", previousPositionUUID="
                r0.append(r1)
                java.lang.String r1 = r2.f67071c
                r0.append(r1)
                java.lang.String r1 = ", predecessorPositionUUID="
                r0.append(r1)
                java.lang.String r2 = r2.f67072d
                java.lang.String r1 = ")"
                java.lang.String r2 = J3.B.a(r0, r2, r1)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e<T> extends p298o8.a<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.util.List<o8.a.d<T>> f67073a;

        public e() {
                r1 = this;
                bi.x r0 = p042bi.x.f36258a
                r1.<init>(r0)
                return
        }

        public e(java.util.List<o8.a.d<T>> r2) {
                r1 = this;
                java.lang.String r0 = "removedOps"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.f67073a = r2
                return
        }

        @Override // p298o8.a
        public final p298o8.a<T> a() {
                r1 = this;
                o8.a$b r0 = new o8.a$b
                java.util.List<o8.a$d<T>> r1 = r1.f67073a
                r0.<init>(r1)
                return r0
        }

        public final boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                boolean r1 = r4 instanceof o8.a.e
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                o8.a$e r4 = (o8.a.e) r4
                java.util.List<o8.a$d<T>> r3 = r3.f67073a
                java.util.List<o8.a$d<T>> r4 = r4.f67073a
                boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
                if (r3 != 0) goto L17
                return r2
            L17:
                return r0
        }

        public final int hashCode() {
                r0 = this;
                java.util.List<o8.a$d<T>> r0 = r0.f67073a
                int r0 = r0.hashCode()
                return r0
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "RemoveAll(removedOps="
                r0.<init>(r1)
                java.util.List<o8.a$d<T>> r2 = r2.f67073a
                java.lang.String r1 = ")"
                java.lang.String r2 = G4.I.b(r0, r2, r1)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f<T> extends p298o8.a<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p064ci.c f67074a;

        public f(p064ci.c r2) {
                r1 = this;
                java.lang.String r0 = "entries"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.f67074a = r2
                return
        }

        @Override // p298o8.a
        public final p298o8.a<T> a() {
                r0 = this;
                return r0
        }

        public final boolean equals(java.lang.Object r2) {
                r1 = this;
                if (r1 != r2) goto L3
                goto L16
            L3:
                boolean r0 = r2 instanceof o8.a.f
                if (r0 != 0) goto L8
                goto L14
            L8:
                o8.a$f r2 = (o8.a.f) r2
                ci.c r1 = r1.f67074a
                ci.c r2 = r2.f67074a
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
                ci.c r0 = r0.f67074a
                int r0 = r0.hashCode()
                return r0
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "SetMetadata(entries="
                r0.<init>(r1)
                ci.c r2 = r2.f67074a
                r0.append(r2)
                java.lang.String r2 = ")"
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    public a() {
            r0 = this;
            r0.<init>()
            return
    }

    public abstract p298o8.a<T> a();
}
