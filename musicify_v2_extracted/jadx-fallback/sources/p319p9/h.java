package p319p9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class h implements p319p9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.room.w f68189a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p9.h.a f68190b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends androidx.room.AbstractC2972f<p319p9.a> {
        @Override // androidx.room.AbstractC2972f
        public final void bind(p295o5.c r4, p319p9.a r5) {
                r3 = this;
                p9.a r5 = (p319p9.a) r5
                java.lang.String r3 = "statement"
                kotlin.jvm.internal.l.g(r4, r3)
                java.lang.String r3 = "entity"
                kotlin.jvm.internal.l.g(r5, r3)
                java.lang.String r3 = r5.f68159a
                if (r3 == 0) goto L5d
                r0 = 1
                r4.J(r0, r3)
                java.lang.String r3 = r5.a()
                r0 = 2
                r4.J(r0, r3)
                int r3 = r5.f68161c
                long r0 = (long) r3
                r3 = 3
                r4.y(r3, r0)
                java.lang.Long r3 = r5.f68162d
                r0 = 4
                if (r3 != 0) goto L2c
                r4.B(r0)
                goto L33
            L2c:
                long r1 = r3.longValue()
                r4.y(r0, r1)
            L33:
                java.lang.String r3 = r5.f68163e
                r0 = 5
                if (r3 != 0) goto L3c
                r4.B(r0)
                goto L3f
            L3c:
                r4.J(r0, r3)
            L3f:
                java.lang.Integer r3 = r5.f68164f
                r0 = 6
                if (r3 != 0) goto L48
                r4.B(r0)
                goto L50
            L48:
                int r3 = r3.intValue()
                long r1 = (long) r3
                r4.y(r0, r1)
            L50:
                java.lang.String r3 = r5.f68165g
                r5 = 7
                if (r3 != 0) goto L59
                r4.B(r5)
                return
            L59:
                r4.J(r5, r3)
                return
            L5d:
                java.lang.String r3 = "id"
                kotlin.jvm.internal.l.m(r3)
                r3 = 0
                throw r3
        }

        @Override // androidx.room.AbstractC2972f
        public final java.lang.String createQuery() {
                r0 = this;
                java.lang.String r0 = "INSERT OR REPLACE INTO `cached_entity` (`id`,`type`,`urlParamsHash`,`expiration`,`data`,`dataSize`,`customPath`) VALUES (?,?,?,?,?,?,?)"
                return r0
        }
    }

    public h(androidx.room.w r1) {
            r0 = this;
            r0.<init>()
            r0.f68189a = r1
            p9.h$a r1 = new p9.h$a
            r1.<init>()
            r0.f68190b = r1
            return
    }

    @Override // p319p9.c
    public final void a(p319p9.a r3) {
            r2 = this;
            java.lang.String r0 = "entity"
            kotlin.jvm.internal.l.g(r3, r0)
            com.apple.android.music.common.fragment.h r0 = new com.apple.android.music.common.fragment.h
            r1 = 2
            r0.<init>(r2, r1, r3)
            androidx.room.w r2 = r2.f68189a
            r3 = 0
            r1 = 1
            p423ue.a.j(r2, r3, r1, r0)
            return
    }

    @Override // p319p9.c
    public final java.lang.Long b() {
            r3 = this;
            com.apple.android.music.collection.mediaapi.fragment.h0 r0 = new com.apple.android.music.collection.mediaapi.fragment.h0
            r1 = 4
            r0.<init>(r1)
            androidx.room.w r3 = r3.f68189a
            r1 = 1
            r2 = 0
            java.lang.Object r3 = p423ue.a.j(r3, r1, r2, r0)
            java.lang.Long r3 = (java.lang.Long) r3
            return r3
    }

    @Override // p319p9.c
    public final void c(java.lang.String r4, java.util.List r5) {
            r3 = this;
            java.lang.String r0 = "ids"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "type"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "DELETE FROM cached_entity WHERE id IN ("
            r0.append(r1)
            int r1 = r5.size()
            D1.b.c(r1, r0)
            java.lang.String r2 = ") AND type = "
            r0.append(r2)
            java.lang.String r2 = "?"
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            java.lang.String r2 = "toString(...)"
            kotlin.jvm.internal.l.f(r0, r2)
            p9.f r2 = new p9.f
            r2.<init>(r0, r5, r1, r4)
            androidx.room.w r3 = r3.f68189a
            r4 = 0
            r5 = 1
            p423ue.a.j(r3, r4, r5, r2)
            return
    }

    @Override // p319p9.c
    public final void clear() {
            r3 = this;
            I.J0 r0 = new I.J0
            r1 = 9
            r0.<init>(r1)
            androidx.room.w r3 = r3.f68189a
            r1 = 0
            r2 = 1
            p423ue.a.j(r3, r1, r2, r0)
            return
    }

    @Override // p319p9.c
    public final java.util.List d(java.lang.String r4, java.util.List r5) {
            r3 = this;
            java.lang.String r0 = "ids"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "type"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "SELECT * FROM cached_entity WHERE id IN ("
            r0.append(r1)
            int r1 = r5.size()
            D1.b.c(r1, r0)
            java.lang.String r2 = ") AND type = "
            r0.append(r2)
            java.lang.String r2 = "?"
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            java.lang.String r2 = "toString(...)"
            kotlin.jvm.internal.l.f(r0, r2)
            p9.g r2 = new p9.g
            r2.<init>(r0, r5, r1, r4)
            androidx.room.w r3 = r3.f68189a
            r4 = 1
            r5 = 0
            java.lang.Object r3 = p423ue.a.j(r3, r4, r5, r2)
            java.util.List r3 = (java.util.List) r3
            return r3
    }

    @Override // p319p9.c
    public final p319p9.a e(int r2, java.lang.String r3, java.lang.String r4) {
            r1 = this;
            java.lang.String r0 = "id"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "type"
            kotlin.jvm.internal.l.g(r4, r0)
            p9.e r0 = new p9.e
            r0.<init>(r3, r4, r2)
            androidx.room.w r1 = r1.f68189a
            r2 = 1
            r3 = 0
            java.lang.Object r1 = p423ue.a.j(r1, r2, r3, r0)
            p9.a r1 = (p319p9.a) r1
            return r1
    }

    @Override // p319p9.c
    public final void f(java.util.List<p319p9.a> r3) {
            r2 = this;
            java.lang.String r0 = "users"
            kotlin.jvm.internal.l.g(r3, r0)
            O.X0 r0 = new O.X0
            r1 = 5
            r0.<init>(r2, r1, r3)
            androidx.room.w r2 = r2.f68189a
            r3 = 0
            r1 = 1
            p423ue.a.j(r2, r3, r1, r0)
            return
    }

    @Override // p319p9.c
    public final java.util.List<p319p9.a> g() {
            r3 = this;
            K.f1 r0 = new K.f1
            r1 = 6
            r0.<init>(r1)
            androidx.room.w r3 = r3.f68189a
            r1 = 1
            r2 = 0
            java.lang.Object r3 = p423ue.a.j(r3, r1, r2, r0)
            java.util.List r3 = (java.util.List) r3
            return r3
    }

    @Override // p319p9.c
    public final p319p9.a h(int r2, java.lang.String r3) {
            r1 = this;
            java.lang.String r0 = "customPath"
            kotlin.jvm.internal.l.g(r3, r0)
            p9.d r0 = new p9.d
            r0.<init>(r3, r2)
            androidx.room.w r1 = r1.f68189a
            r2 = 1
            r3 = 0
            java.lang.Object r1 = p423ue.a.j(r1, r2, r3, r0)
            p9.a r1 = (p319p9.a) r1
            return r1
    }
}
