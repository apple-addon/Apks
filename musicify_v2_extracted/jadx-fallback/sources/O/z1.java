package O;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class z1 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14331a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f14332b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f14333c;

    public /* synthetic */ z1(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f14331a = r2
            r0.f14332b = r1
            r0.f14333c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r13) {
            r12 = this;
            int r0 = r12.f14331a
            switch(r0) {
                case 0: goto L171;
                case 1: goto L15e;
                case 2: goto L149;
                case 3: goto L136;
                case 4: goto L11d;
                case 5: goto L108;
                case 6: goto Lf9;
                default: goto L5;
            }
        L5:
            java.lang.String r0 = "<set-?>"
            java.lang.Object r1 = r12.f14332b
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r12 = r12.f14333c
            java.lang.String r12 = (java.lang.String) r12
            o5.a r13 = (p295o5.a) r13
            java.lang.String r2 = "_connection"
            kotlin.jvm.internal.l.g(r13, r2)
            java.lang.String r2 = "SELECT * FROM cached_recommendation WHERE id = ? AND parentId = ?"
            o5.c r13 = r13.J0(r2)
            r2 = 1
            r13.J(r2, r1)     // Catch: java.lang.Throwable -> Lef
            r1 = 2
            r13.J(r1, r12)     // Catch: java.lang.Throwable -> Lef
            java.lang.String r12 = "id"
            int r12 = Bi.e.f(r13, r12)     // Catch: java.lang.Throwable -> Lef
            java.lang.String r1 = "type"
            int r1 = Bi.e.f(r13, r1)     // Catch: java.lang.Throwable -> Lef
            java.lang.String r2 = "parentId"
            int r2 = Bi.e.f(r13, r2)     // Catch: java.lang.Throwable -> Lef
            java.lang.String r3 = "index"
            int r3 = Bi.e.f(r13, r3)     // Catch: java.lang.Throwable -> Lef
            java.lang.String r4 = "urlParamsHash"
            int r4 = Bi.e.f(r13, r4)     // Catch: java.lang.Throwable -> Lef
            java.lang.String r5 = "expiration"
            int r5 = Bi.e.f(r13, r5)     // Catch: java.lang.Throwable -> Lef
            java.lang.String r6 = "parentExpiration"
            int r6 = Bi.e.f(r13, r6)     // Catch: java.lang.Throwable -> Lef
            java.lang.String r7 = "parentMeta"
            int r7 = Bi.e.f(r13, r7)     // Catch: java.lang.Throwable -> Lef
            java.lang.String r8 = "data"
            int r8 = Bi.e.f(r13, r8)     // Catch: java.lang.Throwable -> Lef
            java.lang.String r9 = "dataSize"
            int r9 = Bi.e.f(r13, r9)     // Catch: java.lang.Throwable -> Lef
            boolean r10 = r13.H0()     // Catch: java.lang.Throwable -> Lef
            r11 = 0
            if (r10 == 0) goto Lf1
            p9.b r10 = new p9.b     // Catch: java.lang.Throwable -> Lef
            r10.<init>()     // Catch: java.lang.Throwable -> Lef
            java.lang.String r12 = r13.y0(r12)     // Catch: java.lang.Throwable -> Lef
            kotlin.jvm.internal.l.g(r12, r0)     // Catch: java.lang.Throwable -> Lef
            r10.f68166a = r12     // Catch: java.lang.Throwable -> Lef
            java.lang.String r12 = r13.y0(r1)     // Catch: java.lang.Throwable -> Lef
            kotlin.jvm.internal.l.g(r12, r0)     // Catch: java.lang.Throwable -> Lef
            r10.f68167b = r12     // Catch: java.lang.Throwable -> Lef
            java.lang.String r12 = r13.y0(r2)     // Catch: java.lang.Throwable -> Lef
            kotlin.jvm.internal.l.g(r12, r0)     // Catch: java.lang.Throwable -> Lef
            r10.f68168c = r12     // Catch: java.lang.Throwable -> Lef
            long r0 = r13.n0(r3)     // Catch: java.lang.Throwable -> Lef
            int r12 = (int) r0     // Catch: java.lang.Throwable -> Lef
            r10.f68169d = r12     // Catch: java.lang.Throwable -> Lef
            long r0 = r13.n0(r4)     // Catch: java.lang.Throwable -> Lef
            int r12 = (int) r0     // Catch: java.lang.Throwable -> Lef
            r10.f68170e = r12     // Catch: java.lang.Throwable -> Lef
            boolean r12 = r13.N(r5)     // Catch: java.lang.Throwable -> Lef
            if (r12 == 0) goto L9e
            r10.f68171f = r11     // Catch: java.lang.Throwable -> Lef
            goto La8
        L9e:
            long r0 = r13.n0(r5)     // Catch: java.lang.Throwable -> Lef
            java.lang.Long r12 = java.lang.Long.valueOf(r0)     // Catch: java.lang.Throwable -> Lef
            r10.f68171f = r12     // Catch: java.lang.Throwable -> Lef
        La8:
            boolean r12 = r13.N(r6)     // Catch: java.lang.Throwable -> Lef
            if (r12 == 0) goto Lb1
            r10.f68172g = r11     // Catch: java.lang.Throwable -> Lef
            goto Lbb
        Lb1:
            long r0 = r13.n0(r6)     // Catch: java.lang.Throwable -> Lef
            java.lang.Long r12 = java.lang.Long.valueOf(r0)     // Catch: java.lang.Throwable -> Lef
            r10.f68172g = r12     // Catch: java.lang.Throwable -> Lef
        Lbb:
            boolean r12 = r13.N(r7)     // Catch: java.lang.Throwable -> Lef
            if (r12 == 0) goto Lc4
            r10.f68173h = r11     // Catch: java.lang.Throwable -> Lef
            goto Lca
        Lc4:
            java.lang.String r12 = r13.y0(r7)     // Catch: java.lang.Throwable -> Lef
            r10.f68173h = r12     // Catch: java.lang.Throwable -> Lef
        Lca:
            boolean r12 = r13.N(r8)     // Catch: java.lang.Throwable -> Lef
            if (r12 == 0) goto Ld3
            r10.f68174i = r11     // Catch: java.lang.Throwable -> Lef
            goto Ld9
        Ld3:
            java.lang.String r12 = r13.y0(r8)     // Catch: java.lang.Throwable -> Lef
            r10.f68174i = r12     // Catch: java.lang.Throwable -> Lef
        Ld9:
            boolean r12 = r13.N(r9)     // Catch: java.lang.Throwable -> Lef
            if (r12 == 0) goto Le2
            r10.f68175j = r11     // Catch: java.lang.Throwable -> Lef
            goto Led
        Le2:
            long r0 = r13.n0(r9)     // Catch: java.lang.Throwable -> Lef
            int r12 = (int) r0     // Catch: java.lang.Throwable -> Lef
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)     // Catch: java.lang.Throwable -> Lef
            r10.f68175j = r12     // Catch: java.lang.Throwable -> Lef
        Led:
            r11 = r10
            goto Lf1
        Lef:
            r12 = move-exception
            goto Lf5
        Lf1:
            r13.close()
            return r11
        Lf5:
            r13.close()
            throw r12
        Lf9:
            o5.a r13 = (p295o5.a) r13
            java.lang.Object r0 = r12.f14332b
            com.apple.android.music.data.emoji.db.dao.EmojiDao_Impl r0 = (com.apple.android.music.data.emoji.db.dao.EmojiDao_Impl) r0
            java.lang.Object r12 = r12.f14333c
            com.apple.android.music.data.emoji.db.entities.Emoji r12 = (com.apple.android.music.data.emoji.db.entities.Emoji) r12
            kotlin.Unit r12 = com.apple.android.music.data.emoji.db.dao.EmojiDao_Impl.d(r0, r12, r13)
            return r12
        L108:
            z0.S r13 = (p506z0.S) r13
            java.lang.Object r13 = r12.f14332b
            b0.T1 r13 = (p024b0.T1) r13
            M0.q<oi.l<b0.h1, kotlin.Unit>> r0 = r13.f34378c
            java.lang.Object r12 = r12.f14333c
            oi.l r12 = (p308oi.l) r12
            r0.add(r12)
            b0.T1$b r0 = new b0.T1$b
            r0.<init>(r13, r12)
            return r0
        L11d:
            z0.S r13 = (p506z0.S) r13
            java.lang.String r13 = "show_password"
            android.net.Uri r13 = android.provider.Settings.System.getUriFor(r13)
            java.lang.Object r0 = r12.f14332b
            b0.d0 r0 = (p024b0.InterfaceC2996d0) r0
            java.lang.Object r12 = r12.f14333c
            b0.u r12 = (p024b0.C3045u) r12
            r0.c(r13, r12)
            b0.t r13 = new b0.t
            r13.<init>(r0, r12)
            return r13
        L136:
            z0.S r13 = (p506z0.S) r13
            java.lang.Object r13 = r12.f14332b
            W.v0 r13 = (W.v0) r13
            F.L<java.lang.Object> r0 = r13.f24630c
            java.lang.Object r12 = r12.f14333c
            r0.i(r12)
            W.u0 r0 = new W.u0
            r0.<init>(r13, r12)
            return r0
        L149:
            F.a r13 = (F.C1093a) r13
            java.lang.String r0 = "_tmpMap"
            kotlin.jvm.internal.l.g(r13, r0)
            java.lang.Object r0 = r12.f14332b
            U5.S r0 = (U5.S) r0
            java.lang.Object r12 = r12.f14333c
            o5.a r12 = (p295o5.a) r12
            r0.C(r12, r13)
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
        L15e:
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r13 = r13.booleanValue()
            java.lang.Object r0 = r12.f14332b
            com.apple.android.music.settings2.model.RestrictionsSettingsViewModel r0 = (com.apple.android.music.settings2.model.RestrictionsSettingsViewModel) r0
            java.lang.Object r12 = r12.f14333c
            oi.a r12 = (p308oi.a) r12
            kotlin.Unit r12 = com.apple.android.music.settings2.model.RestrictionsSettingsViewModel.a(r0, r12, r13)
            return r12
        L171:
            java.lang.Long r13 = (java.lang.Long) r13
            r13.longValue()
            java.lang.Object r13 = r12.f14332b
            O.B1 r13 = (O.B1) r13
            float r0 = r13.f13711e
            r1 = 0
            r13.f13711e = r1
            java.lang.Float r13 = java.lang.Float.valueOf(r0)
            java.lang.Object r12 = r12.f14333c
            oi.l r12 = (p308oi.l) r12
            r12.invoke(r13)
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
    }
}
