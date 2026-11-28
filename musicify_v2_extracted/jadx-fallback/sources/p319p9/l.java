package p319p9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class l implements p319p9.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.room.w f68193a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p9.l.a f68194b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends androidx.room.AbstractC2972f<p319p9.b> {
        @Override // androidx.room.AbstractC2972f
        public final void bind(p295o5.c r4, p319p9.b r5) {
                r3 = this;
                p9.b r5 = (p319p9.b) r5
                java.lang.String r3 = "statement"
                kotlin.jvm.internal.l.g(r4, r3)
                java.lang.String r3 = "entity"
                kotlin.jvm.internal.l.g(r5, r3)
                java.lang.String r3 = r5.f68166a
                r0 = 0
                if (r3 == 0) goto L84
                r1 = 1
                r4.J(r1, r3)
                java.lang.String r3 = r5.f68167b
                if (r3 == 0) goto L7e
                r0 = 2
                r4.J(r0, r3)
                java.lang.String r3 = r5.f68168c
                r0 = 3
                r4.J(r0, r3)
                int r3 = r5.f68169d
                long r0 = (long) r3
                r3 = 4
                r4.y(r3, r0)
                int r3 = r5.f68170e
                long r0 = (long) r3
                r3 = 5
                r4.y(r3, r0)
                java.lang.Long r3 = r5.f68171f
                r0 = 6
                if (r3 != 0) goto L3a
                r4.B(r0)
                goto L41
            L3a:
                long r1 = r3.longValue()
                r4.y(r0, r1)
            L41:
                java.lang.Long r3 = r5.f68172g
                r0 = 7
                if (r3 != 0) goto L4a
                r4.B(r0)
                goto L51
            L4a:
                long r1 = r3.longValue()
                r4.y(r0, r1)
            L51:
                java.lang.String r3 = r5.f68173h
                r0 = 8
                if (r3 != 0) goto L5b
                r4.B(r0)
                goto L5e
            L5b:
                r4.J(r0, r3)
            L5e:
                java.lang.String r3 = r5.f68174i
                r0 = 9
                if (r3 != 0) goto L68
                r4.B(r0)
                goto L6b
            L68:
                r4.J(r0, r3)
            L6b:
                java.lang.Integer r3 = r5.f68175j
                r5 = 10
                if (r3 != 0) goto L75
                r4.B(r5)
                return
            L75:
                int r3 = r3.intValue()
                long r0 = (long) r3
                r4.y(r5, r0)
                return
            L7e:
                java.lang.String r3 = "type"
                kotlin.jvm.internal.l.m(r3)
                throw r0
            L84:
                java.lang.String r3 = "id"
                kotlin.jvm.internal.l.m(r3)
                throw r0
        }

        @Override // androidx.room.AbstractC2972f
        public final java.lang.String createQuery() {
                r0 = this;
                java.lang.String r0 = "INSERT OR REPLACE INTO `cached_recommendation` (`id`,`type`,`parentId`,`index`,`urlParamsHash`,`expiration`,`parentExpiration`,`parentMeta`,`data`,`dataSize`) VALUES (?,?,?,?,?,?,?,?,?,?)"
                return r0
        }
    }

    public l(androidx.room.w r1) {
            r0 = this;
            r0.<init>()
            r0.f68193a = r1
            p9.l$a r1 = new p9.l$a
            r1.<init>()
            r0.f68194b = r1
            return
    }

    @Override // p319p9.k
    public final void a(java.lang.String r3) {
            r2 = this;
            Sb.j0 r0 = new Sb.j0
            r1 = 8
            r0.<init>(r3, r1)
            androidx.room.w r2 = r2.f68193a
            r3 = 0
            r1 = 1
            p423ue.a.j(r2, r3, r1, r0)
            return
    }

    @Override // p319p9.k
    public final java.util.List<p319p9.b> b(java.lang.String r3) {
            r2 = this;
            U5.M r0 = new U5.M
            r1 = 2
            r0.<init>(r3, r1)
            androidx.room.w r2 = r2.f68193a
            r3 = 1
            r1 = 0
            java.lang.Object r2 = p423ue.a.j(r2, r3, r1, r0)
            java.util.List r2 = (java.util.List) r2
            return r2
    }

    @Override // p319p9.k
    public final p319p9.b c(java.lang.String r3, java.lang.String r4) {
            r2 = this;
            O.z1 r0 = new O.z1
            r1 = 7
            r0.<init>(r3, r1, r4)
            androidx.room.w r2 = r2.f68193a
            r3 = 1
            r4 = 0
            java.lang.Object r2 = p423ue.a.j(r2, r3, r4, r0)
            p9.b r2 = (p319p9.b) r2
            return r2
    }

    @Override // p319p9.k
    public final void clear() {
            r3 = this;
            I.W0 r0 = new I.W0
            r1 = 9
            r0.<init>(r1)
            androidx.room.w r3 = r3.f68193a
            r1 = 0
            r2 = 1
            p423ue.a.j(r3, r1, r2, r0)
            return
    }

    @Override // p319p9.k
    public final void d(java.util.List<p319p9.b> r3) {
            r2 = this;
            java.lang.String r0 = "recommendations"
            kotlin.jvm.internal.l.g(r3, r0)
            V.z r0 = new V.z
            r1 = 5
            r0.<init>(r2, r1, r3)
            androidx.room.w r2 = r2.f68193a
            r3 = 0
            r1 = 1
            p423ue.a.j(r2, r3, r1, r0)
            return
    }

    @Override // p319p9.k
    public final void e(java.lang.String r3, java.lang.String r4) {
            r2 = this;
            java.lang.String r0 = "parentId"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "type"
            kotlin.jvm.internal.l.g(r4, r0)
            U5.L r0 = new U5.L
            r1 = 3
            r0.<init>(r3, r1, r4)
            androidx.room.w r2 = r2.f68193a
            r3 = 0
            r4 = 1
            p423ue.a.j(r2, r3, r4, r0)
            return
    }
}
