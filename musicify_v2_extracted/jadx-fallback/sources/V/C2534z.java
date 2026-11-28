package V;

/* JADX INFO: renamed from: V.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2534z implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23175a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f23176b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f23177c;

    public /* synthetic */ C2534z(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f23175a = r2
            r0.f23176b = r1
            r0.f23177c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r13) {
            r12 = this;
            int r0 = r12.f23175a
            switch(r0) {
                case 0: goto Leb;
                case 1: goto L5e;
                case 2: goto L4f;
                case 3: goto L40;
                case 4: goto L1e;
                default: goto L5;
            }
        L5:
            o5.a r13 = (p295o5.a) r13
            java.lang.String r0 = "_connection"
            kotlin.jvm.internal.l.g(r13, r0)
            java.lang.Object r0 = r12.f23176b
            p9.l r0 = (p319p9.l) r0
            p9.l$a r0 = r0.f68194b
            java.lang.Object r12 = r12.f23177c
            java.util.List r12 = (java.util.List) r12
            java.lang.Iterable r12 = (java.lang.Iterable) r12
            r0.insert(r13, r12)
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
        L1e:
            j8.C r13 = (p200j8.C) r13
            java.lang.Object r0 = r12.f23176b
            oi.l r0 = (p308oi.l) r0
            r0.invoke(r13)
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r2 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.listItem
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r3 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.SELECT
            r9 = 0
            r10 = 0
            java.lang.Object r12 = r12.f23177c
            r1 = r12
            N8.q r1 = (N8.q) r1
            java.lang.String r4 = "Location"
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r11 = 1008(0x3f0, float:1.413E-42)
            com.apple.android.music.metrics.c.h(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
        L40:
            java.lang.Object r0 = r12.f23177c
            Pe.a r0 = (Pe.C1817a) r0
            android.location.Location r13 = (android.location.Location) r13
            java.lang.Object r12 = r12.f23176b
            com.apple.android.music.concerts.ConcertHubLocationViewModel r12 = (com.apple.android.music.concerts.ConcertHubLocationViewModel) r12
            kotlin.Unit r12 = com.apple.android.music.concerts.ConcertHubLocationViewModel.d(r12, r0, r13)
            return r12
        L4f:
            o5.a r13 = (p295o5.a) r13
            java.lang.Object r0 = r12.f23176b
            com.apple.android.music.data.emoji.db.dao.EmojiDao_Impl r0 = (com.apple.android.music.data.emoji.db.dao.EmojiDao_Impl) r0
            java.lang.Object r12 = r12.f23177c
            com.apple.android.music.data.emoji.db.entities.Emoji[] r12 = (com.apple.android.music.data.emoji.db.entities.Emoji[]) r12
            kotlin.Unit r12 = com.apple.android.music.data.emoji.db.dao.EmojiDao_Impl.n(r0, r12, r13)
            return r12
        L5e:
            V0.M r13 = (V0.M) r13
            java.lang.Object r0 = r12.f23176b
            b0.T1 r0 = (p024b0.T1) r0
            z1.c r1 = r0.f34377b
            z0.C0 r0 = r0.f34376a
            java.lang.Object r2 = r0.getValue()
            z1.Q r2 = (p507z1.Q) r2
            r3 = 0
            if (r2 == 0) goto L76
            z1.P r2 = r2.f86313a
            z1.c r2 = r2.f86303a
            goto L77
        L76:
            r2 = r3
        L77:
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            r2 = 1
            if (r1 != 0) goto L80
        L7e:
            r4 = r3
            goto Ld9
        L80:
            java.lang.Object r0 = r0.getValue()
            z1.Q r0 = (p507z1.Q) r0
            if (r0 == 0) goto L7e
            java.lang.Object r12 = r12.f23177c
            z1.c$d r12 = (p507z1.C7015c.d) r12
            z1.c$d r12 = p024b0.T1.c(r12, r0)
            if (r12 != 0) goto L93
            goto L7e
        L93:
            int r1 = r12.f86358b
            int r12 = r12.f86359c
            V0.k r4 = r0.j(r1, r12)
            U0.d r5 = r0.b(r1)
            int r12 = r12 - r2
            U0.d r6 = r0.b(r12)
            z1.s r0 = r0.f86314b
            int r1 = r0.d(r1)
            int r12 = r0.d(r12)
            if (r1 != r12) goto Lb9
            float r12 = r6.f21745a
            float r0 = r5.f21745a
            float r12 = java.lang.Math.min(r12, r0)
            goto Lba
        Lb9:
            r12 = 0
        Lba:
            int r12 = java.lang.Float.floatToRawIntBits(r12)
            long r0 = (long) r12
            float r12 = r5.f21746b
            int r12 = java.lang.Float.floatToRawIntBits(r12)
            long r5 = (long) r12
            r12 = 32
            long r0 = r0 << r12
            r7 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r5 = r5 & r7
            long r0 = r0 | r5
            r5 = -9223372034707292160(0x8000000080000000, double:-1.0609978955E-314)
            long r0 = r0 ^ r5
            r4.C(r0)
        Ld9:
            if (r4 == 0) goto Le0
            b0.U1 r3 = new b0.U1
            r3.<init>(r4)
        Le0:
            if (r3 == 0) goto Le8
            r13.B1(r3)
            r13.v0(r2)
        Le8:
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
        Leb:
            java.lang.Integer r13 = (java.lang.Integer) r13
            int r13 = r13.intValue()
            java.lang.Object r0 = r12.f23176b
            V.S r0 = (V.S) r0
            V.S$c r13 = r0.b(r13)
            java.util.ArrayList r0 = new java.util.ArrayList
            java.lang.Object r1 = r13.f23066b
            int r2 = r1.size()
            r0.<init>(r2)
            r2 = r1
            java.util.Collection r2 = (java.util.Collection) r2
            int r2 = r2.size()
            r3 = 0
            int r13 = r13.f23065a
            r4 = r3
        L10f:
            if (r3 >= r2) goto L139
            java.lang.Object r5 = r1.get(r3)
            V.c r5 = (V.C2512c) r5
            long r5 = r5.f23115a
            int r5 = (int) r5
            java.lang.Integer r6 = java.lang.Integer.valueOf(r13)
            java.lang.Object r7 = r12.f23177c
            V.B r7 = (V.B) r7
            long r7 = r7.a(r4, r5)
            O1.a r9 = new O1.a
            r9.<init>(r7)
            kotlin.Pair r7 = new kotlin.Pair
            r7.<init>(r6, r9)
            r0.add(r7)
            int r13 = r13 + 1
            int r4 = r4 + r5
            int r3 = r3 + 1
            goto L10f
        L139:
            return r0
    }
}
