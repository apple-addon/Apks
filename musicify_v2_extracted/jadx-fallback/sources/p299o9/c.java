package p299o9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class c implements p299o9.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.room.w f67100a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final o9.c.a f67101b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final o9.c.b f67102c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends androidx.room.AbstractC2972f<p299o9.f> {
        @Override // androidx.room.AbstractC2972f
        public final void bind(p295o5.c r3, p299o9.f r4) {
                r2 = this;
                o9.f r4 = (p299o9.f) r4
                java.lang.String r2 = "statement"
                kotlin.jvm.internal.l.g(r3, r2)
                java.lang.String r2 = "entity"
                kotlin.jvm.internal.l.g(r4, r2)
                r2 = 1
                java.lang.String r0 = r4.f67106a
                r3.J(r2, r0)
                r2 = 2
                java.lang.String r0 = r4.f67107b
                r3.J(r2, r0)
                int r2 = r4.f67108c
                long r0 = (long) r2
                r2 = 3
                r3.y(r2, r0)
                r2 = 4
                long r0 = r4.f67109d
                r3.y(r2, r0)
                int r2 = r4.f67110e
                long r0 = (long) r2
                r2 = 5
                r3.y(r2, r0)
                return
        }

        @Override // androidx.room.AbstractC2972f
        public final java.lang.String createQuery() {
                r0 = this;
                java.lang.String r0 = "INSERT OR REPLACE INTO `CachedAudioAnalysis` (`id`,`json_value`,`source`,`timestamp`,`hasFades`) VALUES (?,?,?,?,?)"
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends androidx.room.AbstractC2971e<p299o9.f> {
        @Override // androidx.room.AbstractC2971e
        public final void bind(p295o5.c r1, p299o9.f r2) {
                r0 = this;
                o9.f r2 = (p299o9.f) r2
                java.lang.String r0 = "statement"
                kotlin.jvm.internal.l.g(r1, r0)
                java.lang.String r0 = "entity"
                kotlin.jvm.internal.l.g(r2, r0)
                r0 = 1
                java.lang.String r2 = r2.f67106a
                r1.J(r0, r2)
                return
        }

        @Override // androidx.room.AbstractC2971e
        public final java.lang.String createQuery() {
                r0 = this;
                java.lang.String r0 = "DELETE FROM `CachedAudioAnalysis` WHERE `id` = ?"
                return r0
        }
    }

    public c(androidx.room.w r1) {
            r0 = this;
            r0.<init>()
            r0.f67100a = r1
            o9.c$a r1 = new o9.c$a
            r1.<init>()
            r0.f67101b = r1
            o9.c$b r1 = new o9.c$b
            r1.<init>()
            r0.f67102c = r1
            return
    }

    @Override // p299o9.a
    public final void a(p299o9.f... r3) {
            r2 = this;
            o9.b r0 = new o9.b
            r1 = 0
            r0.<init>(r2, r1, r3)
            androidx.room.w r2 = r2.f67100a
            r3 = 0
            r1 = 1
            p423ue.a.j(r2, r3, r1, r0)
            return
    }

    @Override // p299o9.a
    public final java.util.List<java.lang.String> b() {
            r3 = this;
            com.apple.android.music.data.emoji.db.dao.d r0 = new com.apple.android.music.data.emoji.db.dao.d
            r1 = 3
            r0.<init>(r1)
            androidx.room.w r3 = r3.f67100a
            r1 = 1
            r2 = 0
            java.lang.Object r3 = p423ue.a.j(r3, r1, r2, r0)
            java.util.List r3 = (java.util.List) r3
            return r3
    }

    @Override // p299o9.a
    public final void c(p299o9.f r3) {
            r2 = this;
            Q7.j r0 = new Q7.j
            r1 = 4
            r0.<init>(r2, r1, r3)
            androidx.room.w r2 = r2.f67100a
            r3 = 0
            r1 = 1
            p423ue.a.j(r2, r3, r1, r0)
            return
    }

    @Override // p299o9.a
    public final void clear() {
            r3 = this;
            K.D r0 = new K.D
            r1 = 7
            r0.<init>(r1)
            androidx.room.w r3 = r3.f67100a
            r1 = 0
            r2 = 1
            p423ue.a.j(r3, r1, r2, r0)
            return
    }

    @Override // p299o9.a
    public final p299o9.f d(java.lang.String r3) {
            r2 = this;
            java.lang.String r0 = "id"
            kotlin.jvm.internal.l.g(r3, r0)
            Ck.W r0 = new Ck.W
            r1 = 6
            r0.<init>(r3, r1)
            androidx.room.w r2 = r2.f67100a
            r3 = 1
            r1 = 0
            java.lang.Object r2 = p423ue.a.j(r2, r3, r1, r0)
            o9.f r2 = (p299o9.f) r2
            return r2
    }
}
